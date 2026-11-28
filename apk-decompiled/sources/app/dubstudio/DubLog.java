package app.dubstudio;

import android.content.Context;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: DubLog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0011J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0011H\u0002J\u0016\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u0016\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007J\"\u0010 \u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010#\u001a\u00020\u0007J\u000e\u0010$\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0011J\u000e\u0010%\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lapp/dubstudio/DubLog;", "", "<init>", "()V", "MAX_LINES", "", "FILE_NAME", "", "MAX_FILE_BYTES", "buffer", "Lkotlin/collections/ArrayDeque;", "stamp", "Ljava/text/SimpleDateFormat;", "_lines", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "appContext", "Landroid/content/Context;", "lines", "Lkotlinx/coroutines/flow/StateFlow;", "getLines", "()Lkotlinx/coroutines/flow/StateFlow;", "attach", "", "context", "load", "add", "tag", "message", "appendToFile", "line", "i", "e", "error", "", ArchiveStreamFactory.DUMP, "writeToFile", "file", "Ljava/io/File;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DubLog {
    private static final String FILE_NAME = "dubstudio.log";
    private static final int MAX_FILE_BYTES = 1048576;
    private static final int MAX_LINES = 800;
    private static Context appContext;
    public static final DubLog INSTANCE = new DubLog();
    private static final ArrayDeque<String> buffer = new ArrayDeque<>();
    private static final SimpleDateFormat stamp = new SimpleDateFormat("HH:mm:ss", Locale.US);
    private static final MutableStateFlow<List<String>> _lines = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final StateFlow<List<String>> lines = _lines;
    public static final int $stable = 8;

    private DubLog() {
    }

    public final StateFlow<List<String>> getLines() {
        return lines;
    }

    public final void attach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
        load(context);
    }

    private final void load(Context context) {
        try {
            Result.Companion companion = Result.INSTANCE;
            DubLog $this$load_u24lambda_u242 = this;
            File file = new File(context.getFilesDir(), FILE_NAME);
            if (file.exists()) {
                Iterable old = CollectionsKt.takeLast(FilesKt.readLines$default(file, null, 1, null), MAX_LINES);
                synchronized ($this$load_u24lambda_u242) {
                    buffer.clear();
                    Iterable $this$forEach$iv = old;
                    for (Object element$iv : $this$forEach$iv) {
                        String it = (String) element$iv;
                        buffer.addLast(it);
                    }
                    _lines.setValue(CollectionsKt.toList(buffer));
                    Unit unit = Unit.INSTANCE;
                }
                Result.m7003constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized void add(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        String line = stamp.format(new Date()) + " [" + tag + "] " + message;
        buffer.addLast(line);
        while (buffer.size() > MAX_LINES) {
            buffer.removeFirst();
        }
        _lines.setValue(CollectionsKt.toList(buffer));
        appendToFile(line);
    }

    private final void appendToFile(String line) {
        Context context = appContext;
        if (context == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            DubLog dubLog = this;
            File file = new File(context.getFilesDir(), FILE_NAME);
            if (file.exists() && file.length() > FileUtils.ONE_MB) {
                file.delete();
            }
            FilesKt.appendText$default(file, line + StringUtils.LF, null, 2, null);
            Result.m7003constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void i(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        add(tag, message);
    }

    public static /* synthetic */ void e$default(DubLog dubLog, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        dubLog.e(str, str2, th);
    }

    public final void e(String tag, String message, Throwable error) {
        String detail;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (error != null) {
            detail = ": " + error.getClass().getSimpleName() + ": " + error.getMessage();
        } else {
            detail = null;
        }
        if (detail == null) {
            detail = "";
        }
        add(tag, "ERROR " + message + detail);
    }

    public final synchronized String dump() {
        return CollectionsKt.joinToString$default(buffer, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    public final void writeToFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            DubLog $this$writeToFile_u24lambda_u245 = this;
            FilesKt.appendText$default(new File(context.getFilesDir(), FILE_NAME), $this$writeToFile_u24lambda_u245.dump() + StringUtils.LF, null, 2, null);
            Result.m7003constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final File file(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), FILE_NAME);
    }
}
