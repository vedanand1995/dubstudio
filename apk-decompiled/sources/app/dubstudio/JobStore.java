package app.dubstudio;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: JobStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\u001a\u0010\r\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000fJ\u0006\u0010\u0010\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lapp/dubstudio/JobStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "file", "Ljava/io/File;", "load", "Lapp/dubstudio/JobRecord;", "save", "", "record", "update", "block", "Lkotlin/Function1;", "clear", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JobStore {
    public static final int $stable = 8;
    private final Context context;
    private final File file;

    public JobStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.file = new File(this.context.getFilesDir(), "job.json");
    }

    public final JobRecord load() {
        Object objM7003constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JobStore $this$load_u24lambda_u241 = this;
            if (!$this$load_u24lambda_u241.file.exists()) {
                return null;
            }
            JSONObject o = new JSONObject(FilesKt.readText$default($this$load_u24lambda_u241.file, null, 1, null));
            String string = o.getString("sourcePath");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = o.getString("voiceId");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strOptString = o.optString("femaleVoiceId", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String string3 = o.getString("sourceLang");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = o.getString("outputPath");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            int iOptInt = o.optInt("chunksDone", 0);
            int iOptInt2 = o.optInt("totalChunks", 0);
            int iOptInt3 = o.optInt("attempts", 0);
            String strOptString2 = o.optString(NotificationCompat.CATEGORY_STATUS, JobRecord.RUNNING);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String it = o.optString("lastError");
            Intrinsics.checkNotNull(it);
            objM7003constructorimpl = Result.m7003constructorimpl(new JobRecord(string, string2, strOptString, string3, string4, iOptInt, iOptInt2, iOptInt3, strOptString2, !StringsKt.isBlank(it) ? it : null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7003constructorimpl = Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
        return (JobRecord) (Result.m7009isFailureimpl(objM7003constructorimpl) ? null : objM7003constructorimpl);
    }

    public final void save(JobRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        try {
            Result.Companion companion = Result.INSTANCE;
            JobStore $this$save_u24lambda_u242 = this;
            JSONObject jSONObjectPut = new JSONObject().put("sourcePath", record.getSourcePath()).put("voiceId", record.getVoiceId()).put("femaleVoiceId", record.getFemaleVoiceId()).put("sourceLang", record.getSourceLang()).put("outputPath", record.getOutputPath()).put("chunksDone", record.getChunksDone()).put("totalChunks", record.getTotalChunks()).put("attempts", record.getAttempts()).put(NotificationCompat.CATEGORY_STATUS, record.getStatus());
            String lastError = record.getLastError();
            if (lastError == null) {
                lastError = "";
            }
            JSONObject o = jSONObjectPut.put("lastError", lastError);
            File file = $this$save_u24lambda_u242.file;
            String string = o.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(file, string, null, 2, null);
            Result.m7003constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void update(Function1<? super JobRecord, JobRecord> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        JobRecord it = load();
        if (it != null) {
            save(block.invoke(it));
        }
    }

    public final void clear() {
        this.file.delete();
    }
}
