package app.dubstudio;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DubEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001e"}, d2 = {"Lapp/dubstudio/DubState;", "", JobRecord.RUNNING, "", "stage", "", "percent", "", "outputPath", "error", "<init>", "(ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getRunning", "()Z", "getStage", "()Ljava/lang/String;", "getPercent", "()I", "getOutputPath", "getError", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DubState {
    public static final int $stable = 0;
    private final String error;
    private final String outputPath;
    private final int percent;
    private final boolean running;
    private final String stage;

    public DubState() {
        this(false, null, 0, null, null, 31, null);
    }

    public static /* synthetic */ DubState copy$default(DubState dubState, boolean z, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = dubState.running;
        }
        if ((i2 & 2) != 0) {
            str = dubState.stage;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            i = dubState.percent;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str2 = dubState.outputPath;
        }
        String str5 = str2;
        if ((i2 & 16) != 0) {
            str3 = dubState.error;
        }
        return dubState.copy(z, str4, i3, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRunning() {
        return this.running;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPercent() {
        return this.percent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOutputPath() {
        return this.outputPath;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final DubState copy(boolean running, String stage, int percent, String outputPath, String error) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        return new DubState(running, stage, percent, outputPath, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DubState)) {
            return false;
        }
        DubState dubState = (DubState) other;
        return this.running == dubState.running && Intrinsics.areEqual(this.stage, dubState.stage) && this.percent == dubState.percent && Intrinsics.areEqual(this.outputPath, dubState.outputPath) && Intrinsics.areEqual(this.error, dubState.error);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.running) * 31) + this.stage.hashCode()) * 31) + Integer.hashCode(this.percent)) * 31) + (this.outputPath == null ? 0 : this.outputPath.hashCode())) * 31) + (this.error != null ? this.error.hashCode() : 0);
    }

    public String toString() {
        return "DubState(running=" + this.running + ", stage=" + this.stage + ", percent=" + this.percent + ", outputPath=" + this.outputPath + ", error=" + this.error + ")";
    }

    public DubState(boolean running, String stage, int percent, String outputPath, String error) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.running = running;
        this.stage = stage;
        this.percent = percent;
        this.outputPath = outputPath;
        this.error = error;
    }

    public /* synthetic */ DubState(boolean z, String str, int i, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "Taiyaar" : str, (i2 & 4) == 0 ? i : 0, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3);
    }

    public final boolean getRunning() {
        return this.running;
    }

    public final String getStage() {
        return this.stage;
    }

    public final int getPercent() {
        return this.percent;
    }

    public final String getOutputPath() {
        return this.outputPath;
    }

    public final String getError() {
        return this.error;
    }
}
