package app.dubstudio.pipeline;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MlKitTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "app.dubstudio.pipeline.MlKitTranslator$selfTest$out$1", f = "MlKitTranslator.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
final class MlKitTranslator$selfTest$out$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $probe;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MlKitTranslator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MlKitTranslator$selfTest$out$1(MlKitTranslator mlKitTranslator, String str, Continuation<? super MlKitTranslator$selfTest$out$1> continuation) {
        super(2, continuation);
        this.this$0 = mlKitTranslator;
        this.$probe = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MlKitTranslator$selfTest$out$1 mlKitTranslator$selfTest$out$1 = new MlKitTranslator$selfTest$out$1(this.this$0, this.$probe, continuation);
        mlKitTranslator$selfTest$out$1.L$0 = obj;
        return mlKitTranslator$selfTest$out$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((MlKitTranslator$selfTest$out$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MlKitTranslator mlKitTranslator = this.this$0;
                    String str = this.$probe;
                    Result.Companion companion = Result.INSTANCE;
                    this.label = 1;
                    Object objTranslate = mlKitTranslator.translate(str, this);
                    if (objTranslate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objTranslate;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Result.m7003constructorimpl((String) $result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                $result = Result.m7003constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (Result.m7009isFailureimpl($result)) {
            return null;
        }
        return $result;
    }
}
