package app.dubstudio;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DubEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u001a\u0010\u000b\u001a\u00020\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lapp/dubstudio/DubEngine;", "", "<init>", "()V", "state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lapp/dubstudio/DubState;", "getState", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "reset", "", "update", "block", "Lkotlin/Function1;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DubEngine {
    public static final DubEngine INSTANCE = new DubEngine();
    private static final MutableStateFlow<DubState> state = StateFlowKt.MutableStateFlow(new DubState(false, null, 0, null, null, 31, null));
    public static final int $stable = 8;

    private DubEngine() {
    }

    public final MutableStateFlow<DubState> getState() {
        return state;
    }

    public final void reset() {
        state.setValue(new DubState(false, null, 0, null, null, 31, null));
    }

    public final void update(Function1<? super DubState, DubState> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        state.setValue(block.invoke(state.getValue()));
    }
}
