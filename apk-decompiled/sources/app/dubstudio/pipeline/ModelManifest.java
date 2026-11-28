package app.dubstudio.pipeline;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lapp/dubstudio/pipeline/ModelManifest;", "", "asrUrl", "", "asrDir", "voices", "", "Lapp/dubstudio/pipeline/VoiceOption;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAsrUrl", "()Ljava/lang/String;", "getAsrDir", "getVoices", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ModelManifest {
    public static final int $stable = 8;
    private final String asrDir;
    private final String asrUrl;
    private final List<VoiceOption> voices;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelManifest copy$default(ModelManifest modelManifest, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modelManifest.asrUrl;
        }
        if ((i & 2) != 0) {
            str2 = modelManifest.asrDir;
        }
        if ((i & 4) != 0) {
            list = modelManifest.voices;
        }
        return modelManifest.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAsrUrl() {
        return this.asrUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAsrDir() {
        return this.asrDir;
    }

    public final List<VoiceOption> component3() {
        return this.voices;
    }

    public final ModelManifest copy(String asrUrl, String asrDir, List<VoiceOption> voices) {
        Intrinsics.checkNotNullParameter(asrUrl, "asrUrl");
        Intrinsics.checkNotNullParameter(asrDir, "asrDir");
        Intrinsics.checkNotNullParameter(voices, "voices");
        return new ModelManifest(asrUrl, asrDir, voices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelManifest)) {
            return false;
        }
        ModelManifest modelManifest = (ModelManifest) other;
        return Intrinsics.areEqual(this.asrUrl, modelManifest.asrUrl) && Intrinsics.areEqual(this.asrDir, modelManifest.asrDir) && Intrinsics.areEqual(this.voices, modelManifest.voices);
    }

    public int hashCode() {
        return (((this.asrUrl.hashCode() * 31) + this.asrDir.hashCode()) * 31) + this.voices.hashCode();
    }

    public String toString() {
        return "ModelManifest(asrUrl=" + this.asrUrl + ", asrDir=" + this.asrDir + ", voices=" + this.voices + ")";
    }

    public ModelManifest(String asrUrl, String asrDir, List<VoiceOption> voices) {
        Intrinsics.checkNotNullParameter(asrUrl, "asrUrl");
        Intrinsics.checkNotNullParameter(asrDir, "asrDir");
        Intrinsics.checkNotNullParameter(voices, "voices");
        this.asrUrl = asrUrl;
        this.asrDir = asrDir;
        this.voices = voices;
    }

    public final String getAsrUrl() {
        return this.asrUrl;
    }

    public final String getAsrDir() {
        return this.asrDir;
    }

    public final List<VoiceOption> getVoices() {
        return this.voices;
    }
}
