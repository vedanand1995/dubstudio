package app.dubstudio.pipeline;

import androidx.core.view.PointerIconCompat;
import com.k2fsa.sherpa.onnx.FeatureConfig;
import com.k2fsa.sherpa.onnx.OfflineModelConfig;
import com.k2fsa.sherpa.onnx.OfflineRecognizer;
import com.k2fsa.sherpa.onnx.OfflineRecognizerConfig;
import com.k2fsa.sherpa.onnx.OfflineStream;
import com.k2fsa.sherpa.onnx.OfflineWhisperModelConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Asr.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lapp/dubstudio/pipeline/WhisperAsr;", "Lapp/dubstudio/pipeline/SpeechToText;", "files", "Lapp/dubstudio/pipeline/AsrFiles;", "language", "", "threads", "", "<init>", "(Lapp/dubstudio/pipeline/AsrFiles;Ljava/lang/String;I)V", "recognizer", "Lcom/k2fsa/sherpa/onnx/OfflineRecognizer;", "transcribe", "samples", "", "([FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WhisperAsr implements SpeechToText {
    public static final int $stable = 8;
    private final OfflineRecognizer recognizer;

    public WhisperAsr(AsrFiles files, String language, int threads) {
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(language, "language");
        FeatureConfig featureConfig = new FeatureConfig(AudioExtractor.SAMPLE_RATE, 80, 0.0f, 4, null);
        String absolutePath = files.getEncoder().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String absolutePath2 = files.getDecoder().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        OfflineWhisperModelConfig offlineWhisperModelConfig = new OfflineWhisperModelConfig(absolutePath, absolutePath2, language, "transcribe", 1000, false, false, 96, null);
        String absolutePath3 = files.getTokens().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
        OfflineRecognizerConfig config = new OfflineRecognizerConfig(featureConfig, new OfflineModelConfig(null, null, offlineWhisperModelConfig, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, threads, false, "cpu", null, absolutePath3, null, null, 27525115, null), null, "greedy_search", 0, null, 0.0f, null, null, 0.0f, PointerIconCompat.TYPE_NO_DROP, null);
        this.recognizer = new OfflineRecognizer(null, config, 1, null);
    }

    public /* synthetic */ WhisperAsr(AsrFiles asrFiles, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(asrFiles, str, (i2 & 4) != 0 ? 2 : i);
    }

    @Override // app.dubstudio.pipeline.SpeechToText
    public Object transcribe(float[] samples, Continuation<? super String> continuation) {
        if (samples.length == 0) {
            return "";
        }
        OfflineStream stream = this.recognizer.createStream();
        try {
            stream.acceptWaveform(samples, AudioExtractor.SAMPLE_RATE);
            this.recognizer.decode(stream);
            return StringsKt.trim((CharSequence) this.recognizer.getResult(stream).getText()).toString();
        } finally {
            stream.release();
        }
    }

    @Override // app.dubstudio.pipeline.SpeechToText
    public void close() {
        this.recognizer.release();
    }
}
