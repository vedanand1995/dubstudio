package app.dubstudio;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import app.dubstudio.pipeline.MlKitTranslator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "app.dubstudio.MainActivityKt$DubScreen$4$11$1$1", f = "MainActivity.kt", i = {0, 1}, l = {416, 417}, m = "invokeSuspend", n = {"translator", "translator"}, s = {"L$0", "L$0"})
final class MainActivityKt$DubScreen$4$11$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $modelBusy$delegate;
    final /* synthetic */ MutableState<String> $modelStatus$delegate;
    final /* synthetic */ MutableState<String> $sourceLang$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$DubScreen$4$11$1$1(Context context, String str, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super MainActivityKt$DubScreen$4$11$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$code = str;
        this.$sourceLang$delegate = mutableState;
        this.$modelStatus$delegate = mutableState2;
        this.$modelBusy$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$DubScreen$4$11$1$1(this.$context, this.$code, this.$sourceLang$delegate, this.$modelStatus$delegate, this.$modelBusy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$DubScreen$4$11$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MlKitTranslator translator;
        Object objSelfTest;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    translator = new MlKitTranslator(this.$context, MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate), this.$code);
                    this.L$0 = translator;
                    this.label = 1;
                    if (translator.prepare(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = translator;
                    this.label = 2;
                    objSelfTest = translator.selfTest(this);
                    if (objSelfTest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objSelfTest;
                    try {
                        String test = (String) $result;
                        translator.close();
                        this.$modelStatus$delegate.setValue("translate taiyaar (" + MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate) + "->" + this.$code + "): " + test);
                        MainActivityKt.DubScreen$lambda$33(this.$modelBusy$delegate, false);
                    } catch (Throwable th) {
                        e = th;
                        $result = $result;
                        try {
                            this.$modelStatus$delegate.setValue("fail: " + e.getMessage());
                            MainActivityKt.DubScreen$lambda$33(this.$modelBusy$delegate, false);
                        } catch (Throwable th2) {
                            MainActivityKt.DubScreen$lambda$33(this.$modelBusy$delegate, false);
                            throw th2;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    translator = (MlKitTranslator) this.L$0;
                    ResultKt.throwOnFailure($result);
                    this.L$0 = translator;
                    this.label = 2;
                    objSelfTest = translator.selfTest(this);
                    if (objSelfTest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objSelfTest;
                    String test2 = (String) $result;
                    translator.close();
                    this.$modelStatus$delegate.setValue("translate taiyaar (" + MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate) + "->" + this.$code + "): " + test2);
                    MainActivityKt.DubScreen$lambda$33(this.$modelBusy$delegate, false);
                    return Unit.INSTANCE;
                case 2:
                    MlKitTranslator translator2 = (MlKitTranslator) this.L$0;
                    ResultKt.throwOnFailure($result);
                    translator = translator2;
                    String test3 = (String) $result;
                    translator.close();
                    this.$modelStatus$delegate.setValue("translate taiyaar (" + MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate) + "->" + this.$code + "): " + test3);
                    MainActivityKt.DubScreen$lambda$33(this.$modelBusy$delegate, false);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th3) {
            e = th3;
        }
    }
}
