package app.dubstudio.pipeline;

import app.dubstudio.DubService;
import com.k2fsa.sherpa.onnx.OfflineTts;
import com.k2fsa.sherpa.onnx.OfflineTtsConfig;
import com.k2fsa.sherpa.onnx.OfflineTtsModelConfig;
import com.k2fsa.sherpa.onnx.OfflineTtsVitsModelConfig;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lapp/dubstudio/pipeline/PiperTts;", "Lapp/dubstudio/pipeline/TextToSpeech;", "files", "Lapp/dubstudio/pipeline/TtsFiles;", "threads", "", DubService.EXTRA_SPEED, "", "<init>", "(Lapp/dubstudio/pipeline/TtsFiles;IF)V", "tts", "Lcom/k2fsa/sherpa/onnx/OfflineTts;", "sampleRate", "getSampleRate", "()I", "speak", "", "text", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PiperTts implements TextToSpeech {
    public static final int $stable = 8;
    private final int sampleRate;
    private final float speed;
    private final OfflineTts tts;

    public PiperTts(TtsFiles files, int threads, float speed) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(files, "files");
        this.speed = speed;
        String absolutePath2 = files.getModel().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        String absolutePath3 = files.getTokens().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
        File dataDir = files.getDataDir();
        OfflineTtsConfig config = new OfflineTtsConfig(new OfflineTtsModelConfig(new OfflineTtsVitsModelConfig(absolutePath2, null, absolutePath3, (dataDir == null || (absolutePath = dataDir.getAbsolutePath()) == null) ? "" : absolutePath, null, 0.667f, 0.8f, 1.0f, 18, null), null, null, null, null, null, null, threads, false, "cpu", 126, null), null, null, 1, 0.2f, 6, null);
        this.tts = new OfflineTts(null, config, 1, null);
        this.sampleRate = this.tts.sampleRate();
    }

    public /* synthetic */ PiperTts(TtsFiles ttsFiles, int i, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(ttsFiles, (i2 & 2) != 0 ? 2 : i, (i2 & 4) != 0 ? 1.0f : f);
    }

    @Override // app.dubstudio.pipeline.TextToSpeech
    public int getSampleRate() {
        return this.sampleRate;
    }

    @Override // app.dubstudio.pipeline.TextToSpeech
    public Object speak(String text, Continuation<? super float[]> continuation) {
        return this.tts.generate(text, 0, this.speed).getSamples();
    }

    @Override // app.dubstudio.pipeline.TextToSpeech
    public void close() {
        this.tts.release();
    }
}
