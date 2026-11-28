package app.dubstudio;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "p", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "app.dubstudio.MainActivityKt$DubScreen$4$3$1$2$1$1$4$2", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$DubScreen$4$3$1$2$1$1$4$2 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $modelStatus$delegate;
    /* synthetic */ int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(MutableState<String> mutableState, Continuation<? super MainActivityKt$DubScreen$4$3$1$2$1$1$4$2> continuation) {
        super(2, continuation);
        this.$modelStatus$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$DubScreen$4$3$1$2$1$1$4$2 mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(this.$modelStatus$delegate, continuation);
        mainActivityKt$DubScreen$4$3$1$2$1$1$4$2.I$0 = ((Number) obj).intValue();
        return mainActivityKt$DubScreen$4$3$1$2$1$1$4$2;
    }

    public final Object invoke(int i, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$DubScreen$4$3$1$2$1$1$4$2) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return invoke(num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                int p = this.I$0;
                this.$modelStatus$delegate.setValue("offline translator (2/2) " + p + "%");
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
