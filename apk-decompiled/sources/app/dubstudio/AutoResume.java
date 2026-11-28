package app.dubstudio;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JobStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lapp/dubstudio/AutoResume;", "", "<init>", "()V", "resume", "", "context", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutoResume {
    public static final int $stable = 0;
    public static final AutoResume INSTANCE = new AutoResume();

    private AutoResume() {
    }

    public final void resume(Context context) {
        Object objM7003constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        JobRecord record = new JobStore(context).load();
        if (record != null && Intrinsics.areEqual(record.getStatus(), JobRecord.RUNNING)) {
            File source = new File(record.getSourcePath());
            if (!source.exists()) {
                DubLog.e$default(DubLog.INSTANCE, "resume", "adhoora job mila par source file gayab hai: " + record.getSourcePath(), null, 4, null);
                return;
            }
            DubLog.INSTANCE.i("resume", "adhoora job mila - apne aap shuru kar raha hoon (" + record.getChunksDone() + "/" + record.getTotalChunks() + " lines ho chuki)");
            try {
                Result.Companion companion = Result.INSTANCE;
                AutoResume autoResume = this;
                DubService.INSTANCE.start(context, source, record.getVoiceId(), record.getSourceLang(), (112 & 16) != 0 ? "" : null, (112 & 32) != 0 ? 1.0f : 0.0f, (112 & 64) != 0 ? 0.18f : 0.0f);
                objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM7003constructorimpl = Result.m7003constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
            if (it != null) {
                DubLog.INSTANCE.e("resume", "resume start nahi ho paya", it);
            }
        }
    }
}
