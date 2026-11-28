package app.dubstudio.pipeline;

import app.dubstudio.DubLog;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.DownloadConditions;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: MlKitTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "app.dubstudio.pipeline.MlKitTranslator$prepare$done$1", f = "MlKitTranslator.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
final class MlKitTranslator$prepare$done$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ DownloadConditions $condition;
    final /* synthetic */ Ref.ObjectRef<Throwable> $last;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MlKitTranslator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MlKitTranslator$prepare$done$1(MlKitTranslator mlKitTranslator, DownloadConditions downloadConditions, Ref.ObjectRef<Throwable> objectRef, Continuation<? super MlKitTranslator$prepare$done$1> continuation) {
        super(2, continuation);
        this.this$0 = mlKitTranslator;
        this.$condition = downloadConditions;
        this.$last = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MlKitTranslator$prepare$done$1 mlKitTranslator$prepare$done$1 = new MlKitTranslator$prepare$done$1(this.this$0, this.$condition, this.$last, continuation);
        mlKitTranslator$prepare$done$1.L$0 = obj;
        return mlKitTranslator$prepare$done$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((MlKitTranslator$prepare$done$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MlKitTranslator mlKitTranslator = this.this$0;
                    DownloadConditions downloadConditions = this.$condition;
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskDownloadModelIfNeeded = mlKitTranslator.client.downloadModelIfNeeded(downloadConditions);
                    Intrinsics.checkNotNullExpressionValue(taskDownloadModelIfNeeded, "downloadModelIfNeeded(...)");
                    this.label = 1;
                    Object objAwait = TasksKt.await(taskDownloadModelIfNeeded, this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAwait;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Result.m7003constructorimpl((Void) $result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                $result = Result.m7003constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Ref.ObjectRef<Throwable> objectRef = this.$last;
        ?? M7006exceptionOrNullimpl = Result.m7006exceptionOrNullimpl($result);
        if (M7006exceptionOrNullimpl != 0) {
            objectRef.element = M7006exceptionOrNullimpl;
            DubLog.INSTANCE.e("translate", "download fail", M7006exceptionOrNullimpl);
        }
        return Boxing.boxBoolean(Result.m7010isSuccessimpl($result));
    }
}
