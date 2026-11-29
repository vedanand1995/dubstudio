# DubStudio

DubStudio is an Android offline dubbing app. It transcribes media locally, translates speech, synthesizes a selected voice, and writes a WAV plus an optional MP4 with dubbed AAC audio. The app is Kotlin/Jetpack Compose, minSdk 26, targetSdk 35. Network is used for one-time model downloads; inference and media processing run on-device after the needed models are present.

## Implemented

The pipeline decodes media into a file-backed mono 16 kHz PCM stream, checks available storage before work, and processes 12-second windows rather than loading a full recording into memory. It uses sherpa-onnx Whisper and Piper, ML Kit translation with a Hindi-directed OPUS-MT ONNX fallback, sentence-level TTS, duplicate-text cleanup, duration fitting, peak normalization, short fades, and an optional 0–50% original-audio mix (default 18%; this is not vocal removal).

The home screen has separate male/female voice pickers with automatic pitch-based selection, model status/download controls and translation self-test, progress feedback, a recent-log strip, and an incomplete-job resume card. Job state, partial WAV position, source PCM and ASR text are saved in app-private files; the foreground dataSync service supports pause/resume, retries individual lines, and preserves a WAV when MP4 muxing fails. Output can be played, shared, or saved via Android's Storage Access Framework. The UI includes a partial-audio preview and SRT verification-only import/report.

The default voice catalog uses non-int8 Piper assets: Hindi Priyamvada, Pratham and Rohan; Malayalam Meera and Arjun; English Amy medium and Lessac high. Model URLs and approximate sizes are in `app/src/main/assets/models.json`. OPUS-MT fallback is presently coded for English→Hindi and listed South Indian languages→English→Hindi; ML Kit remains the primary translator.

## Build

Use JDK 17, Android SDK platform 35 and Gradle 8.7 (AGP 8.6.1). The sherpa-onnx AAR is a local prerequisite and is intentionally not committed; run `./scripts/fetch_runtime.sh` to populate `app/libs/sherpa-onnx.aar`, then build with:

The script fetches sherpa-onnx v1.12.18's static-link-ONNX AAR. Its native inference engine has no external `libonnxruntime.so` dependency, leaving ONNX Runtime Android 1.20.0's Java and JNI libraries version-matched for OPUS-MT. Do not switch to the regular sherpa AAR without changing this runtime arrangement: the user's device log exposed an `OrtGetApiBase` symbol-version conflict between the regular AAR's ORT 1.28.2 and Maven ORT 1.20.0.

The 32-bit x86 ABI is excluded because that sherpa release still includes a dynamically linked x86 runtime at a different version. arm64-v8a, armeabi-v7a and x86_64 remain configured.

```bash
./gradlew :app:assembleDebug
```

The debug APK is signed with the Android debug key. It is for testing and not a Play Store release.

## Important limits and validation status

Build validation in this repository currently confirms Gradle compilation, APK packaging and debug-signature verification. The APK has not been exercised on a physical Android device, and successful compilation does not validate model downloads, native inference, playback, or long-running jobs. OPUS-MT tokenizer/model behavior is not yet device-tested. SRT comparison uses stored Whisper 12-second windows, not word-level timestamps, so its timing findings are coarse. The preview shows a representative video frame and an available partial WAV, not a synchronized moving playback position.

Android 15 does not allow a target-35 app to start a `dataSync` foreground service directly from `BOOT_COMPLETED`. DubStudio therefore posts a notification after reboot and resumes only after the user opens the app; it cannot silently restart the job in the background. This is a platform restriction, not an app crash.

Audio quality, translation quality, available free storage, runtime and thermal behavior depend on the device and language. Hindi and Malayalam packs currently have medium-quality non-int8 weights; the official catalog does not expose high-quality variants for all those named voices. English Lessac uses its high-quality non-int8 pack. Some source/target combinations may not be supported by the installed offline translation packs.

## Decompiled reference

`apk-decompiled/` contains best-effort decompilation of the supplied APK for reference. It is not the build source and decompiled Java/Kotlin is not guaranteed to be rebuildable. The Android Studio project in `app/` is the maintained source.
