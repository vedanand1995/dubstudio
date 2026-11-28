package app.dubstudio.pipeline;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lapp/dubstudio/pipeline/AsrFiles;", "", "encoder", "Ljava/io/File;", "decoder", "tokens", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;)V", "getEncoder", "()Ljava/io/File;", "getDecoder", "getTokens", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AsrFiles {
    public static final int $stable = 8;
    private final File decoder;
    private final File encoder;
    private final File tokens;

    public static /* synthetic */ AsrFiles copy$default(AsrFiles asrFiles, File file, File file2, File file3, int i, Object obj) {
        if ((i & 1) != 0) {
            file = asrFiles.encoder;
        }
        if ((i & 2) != 0) {
            file2 = asrFiles.decoder;
        }
        if ((i & 4) != 0) {
            file3 = asrFiles.tokens;
        }
        return asrFiles.copy(file, file2, file3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final File getEncoder() {
        return this.encoder;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final File getDecoder() {
        return this.decoder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final File getTokens() {
        return this.tokens;
    }

    public final AsrFiles copy(File encoder, File decoder, File tokens) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        return new AsrFiles(encoder, decoder, tokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AsrFiles)) {
            return false;
        }
        AsrFiles asrFiles = (AsrFiles) other;
        return Intrinsics.areEqual(this.encoder, asrFiles.encoder) && Intrinsics.areEqual(this.decoder, asrFiles.decoder) && Intrinsics.areEqual(this.tokens, asrFiles.tokens);
    }

    public int hashCode() {
        return (((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + this.tokens.hashCode();
    }

    public String toString() {
        return "AsrFiles(encoder=" + this.encoder + ", decoder=" + this.decoder + ", tokens=" + this.tokens + ")";
    }

    public AsrFiles(File encoder, File decoder, File tokens) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        this.encoder = encoder;
        this.decoder = decoder;
        this.tokens = tokens;
    }

    public final File getDecoder() {
        return this.decoder;
    }

    public final File getEncoder() {
        return this.encoder;
    }

    public final File getTokens() {
        return this.tokens;
    }
}
