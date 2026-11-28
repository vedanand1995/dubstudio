package app.dubstudio;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: compiled from: DubService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", JobRecord.DONE, "", "total"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "app.dubstudio.DubService$start$2$pipeline$1", f = "DubService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DubService$start$2$pipeline$1 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<JobRecord> $record;
    final /* synthetic */ JobStore $store;
    /* synthetic */ int I$0;
    /* synthetic */ int I$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DubService$start$2$pipeline$1(Ref.ObjectRef<JobRecord> objectRef, JobStore jobStore, Continuation<? super DubService$start$2$pipeline$1> continuation) {
        super(3, continuation);
        this.$record = objectRef;
        this.$store = jobStore;
    }

    public final Object invoke(int i, int i2, Continuation<? super Unit> continuation) {
        DubService$start$2$pipeline$1 dubService$start$2$pipeline$1 = new DubService$start$2$pipeline$1(this.$record, this.$store, continuation);
        dubService$start$2$pipeline$1.I$0 = i;
        dubService$start$2$pipeline$1.I$1 = i2;
        return dubService$start$2$pipeline$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Integer num2, Continuation<? super Unit> continuation) {
        return invoke(num.intValue(), num2.intValue(), continuation);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, app.dubstudio.JobRecord] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                int done = this.I$0;
                int total = this.I$1;
                Ref.ObjectRef<JobRecord> objectRef = this.$record;
                JobRecord jobRecord = this.$record.element;
                objectRef.element = jobRecord.copy((WorkQueueKt.MASK & 1) != 0 ? jobRecord.sourcePath : null, (WorkQueueKt.MASK & 2) != 0 ? jobRecord.voiceId : null, (WorkQueueKt.MASK & 4) != 0 ? jobRecord.femaleVoiceId : null, (WorkQueueKt.MASK & 8) != 0 ? jobRecord.sourceLang : null, (WorkQueueKt.MASK & 16) != 0 ? jobRecord.outputPath : null, (WorkQueueKt.MASK & 32) != 0 ? jobRecord.chunksDone : done, (WorkQueueKt.MASK & 64) != 0 ? jobRecord.totalChunks : total, (WorkQueueKt.MASK & 128) != 0 ? jobRecord.attempts : 0, (WorkQueueKt.MASK & 256) != 0 ? jobRecord.status : null, (WorkQueueKt.MASK & 512) != 0 ? jobRecord.lastError : null);
                this.$store.save(this.$record.element);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
