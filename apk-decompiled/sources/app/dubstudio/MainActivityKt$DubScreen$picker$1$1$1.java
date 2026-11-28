package app.dubstudio;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "app.dubstudio.MainActivityKt$DubScreen$picker$1$1$1", f = "MainActivity.kt", i = {}, l = {TarConstants.PREFIXLEN_XSTAR}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$DubScreen$picker$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<File> $picked$delegate;
    final /* synthetic */ MutableState<Boolean> $preparing$delegate;
    final /* synthetic */ Uri $uri;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$DubScreen$picker$1$1$1(Context context, Uri uri, MutableState<Boolean> mutableState, MutableState<File> mutableState2, Continuation<? super MainActivityKt$DubScreen$picker$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$preparing$delegate = mutableState;
        this.$picked$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$DubScreen$picker$1$1$1(this.$context, this.$uri, this.$preparing$delegate, this.$picked$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$DubScreen$picker$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        MutableState<File> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MainActivityKt.DubScreen$lambda$30(this.$preparing$delegate, true);
                    mutableState = this.$picked$delegate;
                    this.L$0 = mutableState;
                    this.label = 1;
                    Object objCopyToCache = MainActivityKt.copyToCache(this.$context, this.$uri, this);
                    if (objCopyToCache == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objCopyToCache;
                    break;
                case 1:
                    MutableState<File> mutableState2 = (MutableState) this.L$0;
                    ResultKt.throwOnFailure($result);
                    mutableState = mutableState2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                mutableState.setValue((File) $result);
                MainActivityKt.DubScreen$lambda$30(this.$preparing$delegate, false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                MainActivityKt.DubScreen$lambda$30(this.$preparing$delegate, false);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
