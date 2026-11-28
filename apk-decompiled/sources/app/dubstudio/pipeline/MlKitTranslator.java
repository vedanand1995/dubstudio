package app.dubstudio.pipeline;

import android.content.Context;
import app.dubstudio.DubLog;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.google.mlkit.nl.translate.Translation;
import com.google.mlkit.nl.translate.TranslatorOptions;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: MlKitTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lapp/dubstudio/pipeline/MlKitTranslator;", "Lapp/dubstudio/pipeline/Translator;", "context", "Landroid/content/Context;", "sourceCode", "", "targetCode", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "client", "Lcom/google/mlkit/nl/translate/Translator;", "prepare", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selfTest", "translate", "text", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "playServicesState", "describe", "e", "", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MlKitTranslator implements Translator {

    @Deprecated
    public static final long TIMEOUT_MS = 90000;
    private final com.google.mlkit.nl.translate.Translator client;
    private final Context context;
    private final String sourceCode;
    private final String targetCode;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: app.dubstudio.pipeline.MlKitTranslator$prepare$1, reason: invalid class name */
    /* JADX INFO: compiled from: MlKitTranslator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.MlKitTranslator", f = "MlKitTranslator.kt", i = {0, 0}, l = {57}, m = "prepare", n = {"this", "last"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MlKitTranslator.this.prepare(this);
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.MlKitTranslator$selfTest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MlKitTranslator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.MlKitTranslator", f = "MlKitTranslator.kt", i = {0}, l = {83}, m = "selfTest", n = {"probe"}, s = {"L$0"})
    static final class C06721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06721(Continuation<? super C06721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MlKitTranslator.this.selfTest(this);
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.MlKitTranslator$translate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MlKitTranslator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.MlKitTranslator", f = "MlKitTranslator.kt", i = {}, l = {89}, m = "translate", n = {}, s = {})
    static final class C06731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C06731(Continuation<? super C06731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MlKitTranslator.this.translate(null, this);
        }
    }

    public MlKitTranslator(Context context, String sourceCode, String targetCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceCode, "sourceCode");
        Intrinsics.checkNotNullParameter(targetCode, "targetCode");
        this.context = context;
        this.sourceCode = sourceCode;
        this.targetCode = targetCode;
        com.google.mlkit.nl.translate.Translator client = Translation.getClient(new TranslatorOptions.Builder().setSourceLanguage(this.sourceCode).setTargetLanguage(this.targetCode).build());
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        this.client = client;
    }

    /* JADX INFO: compiled from: MlKitTranslator.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lapp/dubstudio/pipeline/MlKitTranslator$Companion;", "", "<init>", "()V", "TIMEOUT_MS", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x008c  */
    /* JADX WARN: Code duplicated, block: B:18:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:24:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x012d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00f0 -> B:20:0x00f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // app.dubstudio.pipeline.Translator
    public java.lang.Object prepare(kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: app.dubstudio.pipeline.MlKitTranslator.prepare(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object selfTest(Continuation<? super String> continuation) {
        C06721 c06721;
        Object objWithTimeoutOrNull;
        String probe;
        if (continuation instanceof C06721) {
            c06721 = (C06721) continuation;
            if ((c06721.label & Integer.MIN_VALUE) != 0) {
                c06721.label -= Integer.MIN_VALUE;
            } else {
                c06721 = new C06721(continuation);
            }
        } else {
            c06721 = new C06721(continuation);
        }
        Object $result = c06721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch (c06721.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Intrinsics.areEqual(this.sourceCode, TranslateLanguage.ENGLISH);
                MlKitTranslator$selfTest$out$1 mlKitTranslator$selfTest$out$1 = new MlKitTranslator$selfTest$out$1(this, "hello", null);
                c06721.L$0 = "hello";
                c06721.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(30000L, mlKitTranslator$selfTest$out$1, c06721);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                probe = "hello";
                break;
                break;
            case 1:
                probe = (String) c06721.L$0;
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String out = (String) objWithTimeoutOrNull;
        String str = out;
        if (str != null && !StringsKt.isBlank(str)) {
            z = false;
        }
        if (z) {
            throw new IllegalStateException("translate test fail");
        }
        DubLog.INSTANCE.i("translate", "test: '" + probe + "' -> '" + out + "'");
        return out;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // app.dubstudio.pipeline.Translator
    public Object translate(String text, Continuation<? super String> continuation) {
        C06731 c06731;
        Object objAwait;
        if (continuation instanceof C06731) {
            c06731 = (C06731) continuation;
            if ((c06731.label & Integer.MIN_VALUE) != 0) {
                c06731.label -= Integer.MIN_VALUE;
            } else {
                c06731 = new C06731(continuation);
            }
        } else {
            c06731 = new C06731(continuation);
        }
        Object $result = c06731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c06731.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Task<String> taskTranslate = this.client.translate(text);
                Intrinsics.checkNotNullExpressionValue(taskTranslate, "translate(...)");
                c06731.label = 1;
                objAwait = TasksKt.await(taskTranslate, c06731);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objAwait = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objAwait, "await(...)");
        return objAwait;
    }

    @Override // app.dubstudio.pipeline.Translator
    public void close() {
        this.client.close();
    }

    private final String playServicesState() {
        Object objM7003constructorimpl;
        String str;
        try {
            Result.Companion companion = Result.INSTANCE;
            MlKitTranslator $this$playServicesState_u24lambda_u240 = this;
            int code = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable($this$playServicesState_u24lambda_u240.context);
            switch (code) {
                case 0:
                    str = "thik hai";
                    break;
                case 1:
                    str = "phone me nahi hai (GMS missing)";
                    break;
                case 2:
                    str = "purana hai, update chahiye";
                    break;
                case 3:
                    str = "band hai";
                    break;
                default:
                    str = "error code " + code;
                    break;
            }
            objM7003constructorimpl = Result.m7003constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7003constructorimpl = Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m7009isFailureimpl(objM7003constructorimpl)) {
            objM7003constructorimpl = "check nahi ho paya";
        }
        return (String) objM7003constructorimpl;
    }

    private final String describe(Throwable e) {
        List parts = new ArrayList();
        Throwable t = e;
        for (int depth = 0; t != null && depth < 4; depth++) {
            List list = parts;
            String simpleName = t.getClass().getSimpleName();
            String message = t.getMessage();
            if (message == null) {
                message = "no message";
            }
            list.add(simpleName + ": " + message);
            t = t.getCause();
        }
        return CollectionsKt.joinToString$default(parts, " | ", null, null, 0, null, null, 62, null);
    }
}
