package app.dubstudio.pipeline;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lapp/dubstudio/pipeline/TtsFiles;", "", "model", "Ljava/io/File;", "tokens", "dataDir", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;)V", "getModel", "()Ljava/io/File;", "getTokens", "getDataDir", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TtsFiles {
    public static final int $stable = 8;
    private final File dataDir;
    private final File model;
    private final File tokens;

    public static /* synthetic */ TtsFiles copy$default(TtsFiles ttsFiles, File file, File file2, File file3, int i, Object obj) {
        if ((i & 1) != 0) {
            file = ttsFiles.model;
        }
        if ((i & 2) != 0) {
            file2 = ttsFiles.tokens;
        }
        if ((i & 4) != 0) {
            file3 = ttsFiles.dataDir;
        }
        return ttsFiles.copy(file, file2, file3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final File getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final File getTokens() {
        return this.tokens;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final File getDataDir() {
        return this.dataDir;
    }

    public final TtsFiles copy(File model, File tokens, File dataDir) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        return new TtsFiles(model, tokens, dataDir);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TtsFiles)) {
            return false;
        }
        TtsFiles ttsFiles = (TtsFiles) other;
        return Intrinsics.areEqual(this.model, ttsFiles.model) && Intrinsics.areEqual(this.tokens, ttsFiles.tokens) && Intrinsics.areEqual(this.dataDir, ttsFiles.dataDir);
    }

    public int hashCode() {
        return (((this.model.hashCode() * 31) + this.tokens.hashCode()) * 31) + (this.dataDir == null ? 0 : this.dataDir.hashCode());
    }

    public String toString() {
        return "TtsFiles(model=" + this.model + ", tokens=" + this.tokens + ", dataDir=" + this.dataDir + ")";
    }

    public TtsFiles(File model, File tokens, File dataDir) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        this.model = model;
        this.tokens = tokens;
        this.dataDir = dataDir;
    }

    public final File getDataDir() {
        return this.dataDir;
    }

    public final File getModel() {
        return this.model;
    }

    public final File getTokens() {
        return this.tokens;
    }
}
