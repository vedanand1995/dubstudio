package app.dubstudio;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JobStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\tHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006-"}, d2 = {"Lapp/dubstudio/JobRecord;", "", "sourcePath", "", "voiceId", "femaleVoiceId", "sourceLang", "outputPath", "chunksDone", "", "totalChunks", "attempts", NotificationCompat.CATEGORY_STATUS, "lastError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V", "getSourcePath", "()Ljava/lang/String;", "getVoiceId", "getFemaleVoiceId", "getSourceLang", "getOutputPath", "getChunksDone", "()I", "getTotalChunks", "getAttempts", "getStatus", "getLastError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class JobRecord {
    public static final int $stable = 0;
    public static final String DONE = "done";
    public static final String FAILED = "failed";
    public static final String RUNNING = "running";
    private final int attempts;
    private final int chunksDone;
    private final String femaleVoiceId;
    private final String lastError;
    private final String outputPath;
    private final String sourceLang;
    private final String sourcePath;
    private final String status;
    private final int totalChunks;
    private final String voiceId;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSourcePath() {
        return this.sourcePath;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLastError() {
        return this.lastError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVoiceId() {
        return this.voiceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFemaleVoiceId() {
        return this.femaleVoiceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSourceLang() {
        return this.sourceLang;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOutputPath() {
        return this.outputPath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getChunksDone() {
        return this.chunksDone;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTotalChunks() {
        return this.totalChunks;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAttempts() {
        return this.attempts;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final JobRecord copy(String sourcePath, String voiceId, String femaleVoiceId, String sourceLang, String outputPath, int chunksDone, int totalChunks, int attempts, String status, String lastError) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(voiceId, "voiceId");
        Intrinsics.checkNotNullParameter(femaleVoiceId, "femaleVoiceId");
        Intrinsics.checkNotNullParameter(sourceLang, "sourceLang");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(status, "status");
        return new JobRecord(sourcePath, voiceId, femaleVoiceId, sourceLang, outputPath, chunksDone, totalChunks, attempts, status, lastError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JobRecord)) {
            return false;
        }
        JobRecord jobRecord = (JobRecord) other;
        return Intrinsics.areEqual(this.sourcePath, jobRecord.sourcePath) && Intrinsics.areEqual(this.voiceId, jobRecord.voiceId) && Intrinsics.areEqual(this.femaleVoiceId, jobRecord.femaleVoiceId) && Intrinsics.areEqual(this.sourceLang, jobRecord.sourceLang) && Intrinsics.areEqual(this.outputPath, jobRecord.outputPath) && this.chunksDone == jobRecord.chunksDone && this.totalChunks == jobRecord.totalChunks && this.attempts == jobRecord.attempts && Intrinsics.areEqual(this.status, jobRecord.status) && Intrinsics.areEqual(this.lastError, jobRecord.lastError);
    }

    public int hashCode() {
        return (((((((((((((((((this.sourcePath.hashCode() * 31) + this.voiceId.hashCode()) * 31) + this.femaleVoiceId.hashCode()) * 31) + this.sourceLang.hashCode()) * 31) + this.outputPath.hashCode()) * 31) + Integer.hashCode(this.chunksDone)) * 31) + Integer.hashCode(this.totalChunks)) * 31) + Integer.hashCode(this.attempts)) * 31) + this.status.hashCode()) * 31) + (this.lastError == null ? 0 : this.lastError.hashCode());
    }

    public String toString() {
        return "JobRecord(sourcePath=" + this.sourcePath + ", voiceId=" + this.voiceId + ", femaleVoiceId=" + this.femaleVoiceId + ", sourceLang=" + this.sourceLang + ", outputPath=" + this.outputPath + ", chunksDone=" + this.chunksDone + ", totalChunks=" + this.totalChunks + ", attempts=" + this.attempts + ", status=" + this.status + ", lastError=" + this.lastError + ")";
    }

    public JobRecord(String sourcePath, String voiceId, String femaleVoiceId, String sourceLang, String outputPath, int chunksDone, int totalChunks, int attempts, String status, String lastError) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(voiceId, "voiceId");
        Intrinsics.checkNotNullParameter(femaleVoiceId, "femaleVoiceId");
        Intrinsics.checkNotNullParameter(sourceLang, "sourceLang");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(status, "status");
        this.sourcePath = sourcePath;
        this.voiceId = voiceId;
        this.femaleVoiceId = femaleVoiceId;
        this.sourceLang = sourceLang;
        this.outputPath = outputPath;
        this.chunksDone = chunksDone;
        this.totalChunks = totalChunks;
        this.attempts = attempts;
        this.status = status;
        this.lastError = lastError;
    }

    public /* synthetic */ JobRecord(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, String str6, String str7, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i4 & 4) != 0 ? "" : str3, str4, str5, (i4 & 32) != 0 ? 0 : i, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? RUNNING : str6, (i4 & 512) != 0 ? null : str7);
    }

    public final String getSourcePath() {
        return this.sourcePath;
    }

    public final String getVoiceId() {
        return this.voiceId;
    }

    public final String getFemaleVoiceId() {
        return this.femaleVoiceId;
    }

    public final String getSourceLang() {
        return this.sourceLang;
    }

    public final String getOutputPath() {
        return this.outputPath;
    }

    public final int getChunksDone() {
        return this.chunksDone;
    }

    public final int getTotalChunks() {
        return this.totalChunks;
    }

    public final int getAttempts() {
        return this.attempts;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getLastError() {
        return this.lastError;
    }
}
