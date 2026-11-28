# DubStudio

A small Android app that dubs a video or audio file **on the phone**: it
transcribes the speech, translates it, re-speaks it with a Piper voice, and
writes a dubbed audio file (WAV) that keeps the original timing.

Built as a clean, minimal version of the dubbing flow in VoiceStudio, and
deliberately avoiding the three things that make long dubs die on a phone
(see "Why it is built this way" below).

---

## What it does

1. Pick a video or audio file.
2. Pick the source language (what is being spoken).
3. Pick the target voice (the language you want to dub into).
4. Press **Dub shuru karo**.

Output: a WAV file in the app's files folder, with a Play and Share button.

Everything runs on the device. Internet is used **once**, to download the
models. After that the app works offline, except that ML Kit translation
downloads its language pair the first time you use that pair.

---

## Build it

Requirements: Android Studio (Ladybug or newer), JDK 17, a phone with
Android 8.0 (API 26) or newer and at least 3 GB RAM.

```bash
# 1. Get the on-device speech runtime (about 30 MB, JNI + Kotlin API)
./scripts/fetch_runtime.sh

# 2. Open the folder in Android Studio and run, or:
./gradlew :app:assembleDebug
```

`app/libs/sherpa-onnx.aar` must exist before Gradle sync, that is what step 1
does.

---

## Models (downloaded by the app on first run)

| What | Model | Size |
|---|---|---|
| Speech to text | Whisper tiny (multilingual, int8) | ~155 MB |
| Voice | Piper hi_IN-priyamvada / hi_IN-pratham | ~65 MB each |
| Voice | Piper ml_IN-meera | ~65 MB each |
| Voice | Piper en_US-amy-low | ~65 MB each |
| Translation | ML Kit (one pair, downloaded once) | ~30 MB |

The list lives in `app/src/main/assets/models.json`. To add a voice, add an
entry there with any sherpa-onnx Piper/VITS `.tar.bz2` from
<https://github.com/k2-fsa/sherpa-onnx/releases/tag/tts-models>. The app finds
the `.onnx`, `tokens.txt` and `espeak-ng-data` inside the archive by itself, so
file names inside the pack do not matter.

Note: in that release there are Piper voices for Hindi, Malayalam and English.
Tamil, Telugu, Bengali, Gujarati, Marathi, Kannada and Punjabi have no Piper
voice yet, so they can be a *source* language but not a target until a voice
pack exists (or you add a VITS/MMS pack that supports them).

---

## Offline only

There is no cloud engine in this build: no API key, no account, no per-use cost.

| Step | Runs on | Notes |
|---|---|---|
| Speech to text | Whisper tiny, on the phone | sherpa-onnx |
| Translate | ML Kit, on the phone | language pair downloads once |
| Text to speech | Piper, on the phone | the voice you pick |

Internet is used exactly once, to download the model files. After that you can
turn on airplane mode and dub.

If you ever want cloud engines back, they were a `Translator` + `SpeechToText` +
`TextToSpeech` implementation each - the interfaces are in `pipeline/Speech.kt`
and `pipeline/Translator.kt`, so adding one is a new file plus one line in
`DubPipeline`.

---

## How the code is laid out

```
app/src/main/java/app/dubstudio/
  MainActivity.kt          Compose screen: pick file, pick languages, progress
  DubService.kt            Foreground service that owns the job
  DubEngine.kt             Shared progress state between service and UI
  pipeline/
    AudioExtractor.kt      MediaCodec -> raw mono 16 kHz PCM file (streaming)
    Asr.kt                 Whisper through sherpa-onnx
    Speech.kt              SpeechToText / TextToSpeech interfaces
    Translator.kt          Translator interface + language names
    MlKitTranslator.kt     ML Kit on-device translation
    Tts.kt                 Piper/VITS through sherpa-onnx
    WavWriter.kt           16-bit WAV written straight to disk
    ModelStore.kt          Download, unpack and locate model files
    DubPipeline.kt         extract -> transcribe -> translate -> speak -> timeline
```

### Why it is built this way

These are the failure modes that make "dubbing stuck at 35%" style bugs happen,
and each one is handled here on purpose:

- **Memory.** A two hour film as `FloatArray` is about 460 MB, plus ~2 GB of
  models loaded at once. This app keeps one 12 s window in memory and streams
  audio through temp files on disk.
- **Storage.** Before any work it checks free space for the decoded PCM plus the
  output WAV plus 200 MB margin, and refuses with a real number instead of
  failing halfway.
- **Background death.** The job runs in a foreground service with a progress
  notification, not in a screen's coroutine scope, so leaving the app or turning
  the screen off does not stop it.
- **Progress that lies.** Progress is emitted before every stage and every
  window, so the bar moves and a frozen bar really means a dead job.
- **Timing drift.** Each dubbed line is cut to its own 12 s window, so line 500
  is still in sync with the picture.

---

## Limits (read this before judging it)

- **Granularity is one 12 second window per line.** A window that contains two
  sentences is spoken as one line. For finer segments you would use Whisper's
  word timestamps to split the window into sentences — a good next step.
- **A line longer than 12 s is cut.** Speed it up with `speed` in `Tts.kt` if you
  would rather squeeze it in.
- **One voice for the whole film.** No speaker separation, so every character
  gets the same voice.
- **No video output.** It writes a WAV. Muxing the new audio back into the
  original video needs `MediaMuxer` and an AAC encode — about 100 more lines.
- **Speed.** Whisper tiny plus Piper on a mid-range phone runs roughly 2–4× the
  audio length, so a 10 minute clip takes about 20–40 minutes, a feature film
  takes hours. Keep the phone on a charger.
- **This project has not been compiled here.** The sandbox that wrote it has no
  Android SDK, so the first `./gradlew assembleDebug` is the real test. The
  sherpa-onnx and ML Kit APIs used are the published ones (sherpa-onnx
  v1.13.8 Kotlin API, `com.google.mlkit:translate:17.0.3`), but expect to fix
  small compile errors on the first build.

## Recent improvements

- Repeated ASR and translated sentences are collapsed so a Whisper loop does not repeat the same phrase over and over.
- Individual line failures are retried up to three times with a delay and recorded in the app-private `files/dubstudio.log` log.
- Translated lines are split into sentences, rendered separately, and joined with 100 ms gaps. Audio is duration-fitted within the requested 0.75–1.35× speed range, mixed with optional original audio, peak-normalized to -1 dB, and given 8 ms fades.
- The home screen separates male and female voice choices, offers an original-audio mix slider (0–50%, default 18%; this is a mix, not vocal removal), shows loading feedback, and provides a live log viewer with copy/share.
- Finished WAV files can be saved to a user-selected location using Android's Storage Access Framework.

These changes are a first implementation slice, not the full attached build spec. Automatic pitch-based speaker selection, durable per-line resume/boot recovery, all-model management and OPUS-MT fallback, MP4 muxing, partial preview, and SRT verification are still not implemented. APK decompilation in `apk-decompiled/` remains best-effort reference material, not the build source.
