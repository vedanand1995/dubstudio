package app.dubstudio;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: DubService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "stage", "", "percent", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "app.dubstudio.DubService$start$2$pipeline$2", f = "DubService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DubService$start$2$pipeline$2 extends SuspendLambda implements Function3<String, Integer, Continuation<? super Unit>, Object> {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DubService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DubService$start$2$pipeline$2(DubService dubService, Continuation<? super DubService$start$2$pipeline$2> continuation) {
        super(3, continuation);
        this.this$0 = dubService;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(String str, Integer num, Continuation<? super Unit> continuation) {
        return invoke(str, num.intValue(), continuation);
    }

    public final Object invoke(String str, int i, Continuation<? super Unit> continuation) {
        DubService$start$2$pipeline$2 dubService$start$2$pipeline$2 = new DubService$start$2$pipeline$2(this.this$0, continuation);
        dubService$start$2$pipeline$2.L$0 = str;
        dubService$start$2$pipeline$2.I$0 = i;
        return dubService$start$2$pipeline$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                final String stage = (String) this.L$0;
                final int percent = this.I$0;
                DubEngine.INSTANCE.update(new Function1() { // from class: app.dubstudio.DubService$start$2$pipeline$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DubService$start$2$pipeline$2.invokeSuspend$lambda$0(stage, percent, (DubState) obj2);
                    }
                });
                this.this$0.updateNotification(stage, percent);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DubState invokeSuspend$lambda$0(String $stage, int $percent, DubState it) {
        return DubState.copy$default(it, false, $stage, $percent, null, null, 25, null);
    }
}
