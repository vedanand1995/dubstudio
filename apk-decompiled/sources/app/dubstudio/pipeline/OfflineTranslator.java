package app.dubstudio.pipeline;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import app.dubstudio.DubLog;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: compiled from: OfflineTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lapp/dubstudio/pipeline/OfflineTranslator;", "Lapp/dubstudio/pipeline/Translator;", "context", "Landroid/content/Context;", "sourceCode", "", "targetCode", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "store", "Lapp/dubstudio/pipeline/ModelStore;", "direct", "Lapp/dubstudio/pipeline/OpusMt;", "toEnglish", "prepare", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translate", "text", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OfflineTranslator implements Translator {
    public static final int $stable = 8;
    private final Context context;
    private OpusMt direct;
    private final String sourceCode;
    private final ModelStore store;
    private final String targetCode;
    private OpusMt toEnglish;

    /* JADX INFO: renamed from: app.dubstudio.pipeline.OfflineTranslator$prepare$1, reason: invalid class name */
    /* JADX INFO: compiled from: OfflineTranslator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.OfflineTranslator", f = "OfflineTranslator.kt", i = {0, 1, 2, 3, 4, 5}, l = {30, 31, 33, 34, MotionEventCompat.AXIS_GENERIC_4, 36}, m = "prepare", n = {"this", "this", "this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return OfflineTranslator.this.prepare(this);
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.OfflineTranslator$translate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OfflineTranslator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.OfflineTranslator", f = "OfflineTranslator.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_13}, m = "translate", n = {"this"}, s = {"L$0"})
    static final class C06761 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06761(Continuation<? super C06761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OfflineTranslator.this.translate(null, this);
        }
    }

    public OfflineTranslator(Context context, String sourceCode, String targetCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceCode, "sourceCode");
        Intrinsics.checkNotNullParameter(targetCode, "targetCode");
        this.context = context;
        this.sourceCode = sourceCode;
        this.targetCode = targetCode;
        this.store = new ModelStore(this.context);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:35:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0102  */
    /* JADX WARN: Code duplicated, block: B:39:0x0120 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // app.dubstudio.pipeline.Translator
    public Object prepare(Continuation<? super Unit> continuation) throws JSONException, IOException {
        AnonymousClass1 anonymousClass1;
        OfflineTranslator offlineTranslator;
        Object objEnsureOpusPair;
        Object objEnsureOpusPair2;
        OpusMt it;
        OpusMt opusMt;
        OfflineTranslator offlineTranslator2;
        OpusMt it2;
        OfflineTranslator offlineTranslator3;
        OfflineTranslator offlineTranslator4;
        Object objEnsureOpusPair3;
        OpusMt it3;
        OfflineTranslator offlineTranslator5;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                offlineTranslator = this;
                if (!Intrinsics.areEqual(offlineTranslator.targetCode, TranslateLanguage.HINDI)) {
                    throw new IllegalStateException("Offline translator abhi sirf Hindi target ke liye hai (target=" + offlineTranslator.targetCode + ")");
                }
                if (Intrinsics.areEqual(offlineTranslator.sourceCode, TranslateLanguage.ENGLISH)) {
                    ModelStore modelStore = offlineTranslator.store;
                    OfflineTranslator$prepare$dir$1 offlineTranslator$prepare$dir$1 = new OfflineTranslator$prepare$dir$1(null);
                    anonymousClass1.L$0 = offlineTranslator;
                    anonymousClass1.label = 1;
                    objEnsureOpusPair2 = modelStore.ensureOpusPair("en-hi", offlineTranslator$prepare$dir$1, anonymousClass1);
                    if (objEnsureOpusPair2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    File dir = (File) objEnsureOpusPair2;
                    it = new OpusMt(dir);
                    anonymousClass1.L$0 = offlineTranslator;
                    anonymousClass1.L$1 = it;
                    anonymousClass1.L$2 = offlineTranslator;
                    anonymousClass1.label = 2;
                    if (it.prepare(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    opusMt = it;
                    offlineTranslator2 = offlineTranslator;
                    offlineTranslator.direct = opusMt;
                    DubLog.INSTANCE.i("translate", "offline OPUS-MT ready (" + offlineTranslator2.sourceCode + "->" + offlineTranslator2.targetCode + ")");
                    return Unit.INSTANCE;
                }
                ModelStore modelStore2 = offlineTranslator.store;
                OfflineTranslator$prepare$first$1 offlineTranslator$prepare$first$1 = new OfflineTranslator$prepare$first$1(null);
                anonymousClass1.L$0 = offlineTranslator;
                anonymousClass1.label = 3;
                objEnsureOpusPair = modelStore2.ensureOpusPair("mul-en", offlineTranslator$prepare$first$1, anonymousClass1);
                if (objEnsureOpusPair == coroutine_suspended) {
                    return coroutine_suspended;
                }
                File first = (File) objEnsureOpusPair;
                it2 = new OpusMt(first);
                anonymousClass1.L$0 = offlineTranslator;
                anonymousClass1.L$1 = it2;
                anonymousClass1.L$2 = offlineTranslator;
                anonymousClass1.label = 4;
                if (it2.prepare(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                offlineTranslator3 = offlineTranslator;
                offlineTranslator4 = offlineTranslator3;
                offlineTranslator3.toEnglish = it2;
                ModelStore modelStore3 = offlineTranslator4.store;
                OfflineTranslator$prepare$second$1 offlineTranslator$prepare$second$1 = new OfflineTranslator$prepare$second$1(null);
                anonymousClass1.L$0 = offlineTranslator4;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 5;
                objEnsureOpusPair3 = modelStore3.ensureOpusPair("en-hi", offlineTranslator$prepare$second$1, anonymousClass1);
                if (objEnsureOpusPair3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                File second = (File) objEnsureOpusPair3;
                it3 = new OpusMt(second);
                anonymousClass1.L$0 = offlineTranslator4;
                anonymousClass1.L$1 = it3;
                anonymousClass1.L$2 = offlineTranslator4;
                anonymousClass1.label = 6;
                if (it3.prepare(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                offlineTranslator5 = offlineTranslator4;
                offlineTranslator2 = offlineTranslator5;
                offlineTranslator5.direct = it3;
                DubLog.INSTANCE.i("translate", "offline OPUS-MT ready (" + offlineTranslator2.sourceCode + "->" + offlineTranslator2.targetCode + ")");
                return Unit.INSTANCE;
            case 1:
                offlineTranslator = (OfflineTranslator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objEnsureOpusPair2 = $result;
                File dir2 = (File) objEnsureOpusPair2;
                it = new OpusMt(dir2);
                anonymousClass1.L$0 = offlineTranslator;
                anonymousClass1.L$1 = it;
                anonymousClass1.L$2 = offlineTranslator;
                anonymousClass1.label = 2;
                if (it.prepare(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                opusMt = it;
                offlineTranslator2 = offlineTranslator;
                offlineTranslator.direct = opusMt;
                DubLog.INSTANCE.i("translate", "offline OPUS-MT ready (" + offlineTranslator2.sourceCode + "->" + offlineTranslator2.targetCode + ")");
                return Unit.INSTANCE;
            case 2:
                offlineTranslator = (OfflineTranslator) anonymousClass1.L$2;
                opusMt = (OpusMt) anonymousClass1.L$1;
                offlineTranslator2 = (OfflineTranslator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                offlineTranslator.direct = opusMt;
                DubLog.INSTANCE.i("translate", "offline OPUS-MT ready (" + offlineTranslator2.sourceCode + "->" + offlineTranslator2.targetCode + ")");
                return Unit.INSTANCE;
            case 3:
                offlineTranslator = (OfflineTranslator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objEnsureOpusPair = $result;
                File first2 = (File) objEnsureOpusPair;
                it2 = new OpusMt(first2);
                anonymousClass1.L$0 = offlineTranslator;
                anonymousClass1.L$1 = it2;
                anonymousClass1.L$2 = offlineTranslator;
                anonymousClass1.label = 4;
                if (it2.prepare(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                offlineTranslator3 = offlineTranslator;
                offlineTranslator4 = offlineTranslator3;
                offlineTranslator3.toEnglish = it2;
                ModelStore modelStore4 = offlineTranslator4.store;
                OfflineTranslator$prepare$second$1 offlineTranslator$prepare$second$2 = new OfflineTranslator$prepare$second$1(null);
                anonymousClass1.L$0 = offlineTranslator4;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 5;
                objEnsureOpusPair3 = modelStore4.ensureOpusPair("en-hi", offlineTranslator$prepare$second$2, anonymousClass1);
                if (objEnsureOpusPair3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                File second2 = (File) objEnsureOpusPair3;
                it3 = new OpusMt(second2);
                anonymousClass1.L$0 = offlineTranslator4;
                anonymousClass1.L$1 = it3;
                anonymousClass1.L$2 = offlineTranslator4;
                anonymousClass1.label = 6;
                if (it3.prepare(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                offlineTranslator5 = offlineTranslator4;
                offlineTranslator2 = offlineTranslator5;
                offlineTranslator5.direct = it3;
                DubLog.INSTANCE.i("translate", "offline OPUS-MT ready (" + offlineTranslator2.sourceCode + "->" + offlineTranslator2.targetCode + ")");
                return Unit.INSTANCE;
            case 4:
                offlineTranslator3 = (OfflineTranslator) anonymousClass1.L$2;
                it2 = (OpusMt) anonymousClass1.L$1;
                offlineTranslator4 = (OfflineTranslator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                offlineTranslator3.toEnglish = it2;
                ModelStore modelStore5 = offlineTranslator4.store;
                OfflineTranslator$prepare$second$1 offlineTranslator$prepare$second$3 = new OfflineTranslator$prepare$second$1(null);
                anonymousClass1.L$0 = offlineTranslator4;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 5;
                objEnsureOpusPair3 = modelStore5.ensureOpusPair("en-hi", offlineTranslator$prepare$second$3, anonymousClass1);
                if (objEnsureOpusPair3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                File second3 = (File) objEnsureOpusPair3;
                it3 = new OpusMt(second3);
                anonymousClass1.L$0 = offlineTranslator4;
                anonymousClass1.L$1 = it3;
                anonymousClass1.L$2 = offlineTranslator4;
                anonymousClass1.label = 6;
                if (it3.prepare(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                offlineTranslator5 = offlineTranslator4;
                offlineTranslator2 = offlineTranslator5;
                offlineTranslator5.direct = it3;
                DubLog.INSTANCE.i("translate", "offline OPUS-MT ready (" + offlineTranslator2.sourceCode + "->" + offlineTranslator2.targetCode + ")");
                return Unit.INSTANCE;
            case 5:
                OfflineTranslator offlineTranslator6 = (OfflineTranslator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                offlineTranslator4 = offlineTranslator6;
                objEnsureOpusPair3 = $result;
                File second4 = (File) objEnsureOpusPair3;
                it3 = new OpusMt(second4);
                anonymousClass1.L$0 = offlineTranslator4;
                anonymousClass1.L$1 = it3;
                anonymousClass1.L$2 = offlineTranslator4;
                anonymousClass1.label = 6;
                if (it3.prepare(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                offlineTranslator5 = offlineTranslator4;
                offlineTranslator2 = offlineTranslator5;
                offlineTranslator5.direct = it3;
                DubLog.INSTANCE.i("translate", "offline OPUS-MT ready (" + offlineTranslator2.sourceCode + "->" + offlineTranslator2.targetCode + ")");
                return Unit.INSTANCE;
            case 6:
                offlineTranslator5 = (OfflineTranslator) anonymousClass1.L$2;
                it3 = (OpusMt) anonymousClass1.L$1;
                offlineTranslator2 = (OfflineTranslator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                offlineTranslator5.direct = it3;
                DubLog.INSTANCE.i("translate", "offline OPUS-MT ready (" + offlineTranslator2.sourceCode + "->" + offlineTranslator2.targetCode + ")");
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // app.dubstudio.pipeline.Translator
    public Object translate(String text, Continuation<? super String> continuation) {
        C06761 c06761;
        OfflineTranslator offlineTranslator;
        Object objTranslate;
        OpusMt opusMt;
        Object objTranslate2;
        if (continuation instanceof C06761) {
            c06761 = (C06761) continuation;
            if ((c06761.label & Integer.MIN_VALUE) != 0) {
                c06761.label -= Integer.MIN_VALUE;
            } else {
                c06761 = new C06761(continuation);
            }
        } else {
            c06761 = new C06761(continuation);
        }
        Object $result = c06761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str = null;
        switch (c06761.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                offlineTranslator = this;
                if (!Intrinsics.areEqual(offlineTranslator.sourceCode, TranslateLanguage.ENGLISH)) {
                    OpusMt opusMt2 = offlineTranslator.toEnglish;
                    if (opusMt2 != null) {
                        c06761.L$0 = offlineTranslator;
                        c06761.label = 1;
                        objTranslate = opusMt2.translate(text, c06761);
                        if (objTranslate == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        text = (String) objTranslate;
                    } else {
                        text = null;
                    }
                    if (text == null) {
                        text = "";
                    }
                    if (StringsKt.isBlank(text)) {
                        return "";
                    }
                    opusMt = offlineTranslator.direct;
                    if (opusMt != null) {
                        c06761.L$0 = null;
                        c06761.label = 2;
                        objTranslate2 = opusMt.translate(text, c06761);
                        if (objTranslate2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = (String) objTranslate2;
                    }
                } else {
                    if (StringsKt.isBlank(text)) {
                        return "";
                    }
                    opusMt = offlineTranslator.direct;
                    if (opusMt != null) {
                        c06761.L$0 = null;
                        c06761.label = 2;
                        objTranslate2 = opusMt.translate(text, c06761);
                        if (objTranslate2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = (String) objTranslate2;
                    }
                }
                if (str == null) {
                    return "";
                }
                return str;
            case 1:
                OfflineTranslator offlineTranslator2 = (OfflineTranslator) c06761.L$0;
                ResultKt.throwOnFailure($result);
                offlineTranslator = offlineTranslator2;
                objTranslate = $result;
                text = (String) objTranslate;
                if (text == null) {
                    text = "";
                }
                if (StringsKt.isBlank(text)) {
                    return "";
                }
                opusMt = offlineTranslator.direct;
                if (opusMt != null) {
                    c06761.L$0 = null;
                    c06761.label = 2;
                    objTranslate2 = opusMt.translate(text, c06761);
                    if (objTranslate2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) objTranslate2;
                }
                if (str == null) {
                    return "";
                }
                return str;
            case 2:
                ResultKt.throwOnFailure($result);
                objTranslate2 = $result;
                str = (String) objTranslate2;
                if (str == null) {
                    return "";
                }
                return str;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // app.dubstudio.pipeline.Translator
    public void close() {
        Unit unit;
        Unit unit2;
        try {
            Result.Companion companion = Result.INSTANCE;
            OfflineTranslator $this$close_u24lambda_u243 = this;
            OpusMt opusMt = $this$close_u24lambda_u243.direct;
            if (opusMt != null) {
                opusMt.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m7003constructorimpl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OfflineTranslator $this$close_u24lambda_u244 = this;
            OpusMt opusMt2 = $this$close_u24lambda_u244.toEnglish;
            if (opusMt2 != null) {
                opusMt2.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m7003constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th2));
        }
        this.direct = null;
        this.toEnglish = null;
    }
}
