package app.dubstudio;

import androidx.compose.runtime.MutableState;
import app.dubstudio.pipeline.ModelStore;
import app.dubstudio.pipeline.VoiceOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "app.dubstudio.MainActivityKt$DubScreen$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$DubScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $femaleReady$delegate;
    final /* synthetic */ MutableState<String> $femaleVoiceId$delegate;
    final /* synthetic */ MutableState<Boolean> $maleReady$delegate;
    final /* synthetic */ ModelStore $store;
    final /* synthetic */ MutableState<String> $voiceId$delegate;
    final /* synthetic */ List<VoiceOption> $voices;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$DubScreen$1$1(List<VoiceOption> list, MutableState<String> mutableState, ModelStore modelStore, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super MainActivityKt$DubScreen$1$1> continuation) {
        super(2, continuation);
        this.$voices = list;
        this.$voiceId$delegate = mutableState;
        this.$store = modelStore;
        this.$maleReady$delegate = mutableState2;
        this.$femaleVoiceId$delegate = mutableState3;
        this.$femaleReady$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$DubScreen$1$1(this.$voices, this.$voiceId$delegate, this.$store, this.$maleReady$delegate, this.$femaleVoiceId$delegate, this.$femaleReady$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$DubScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:1: B:18:0x005d->B:34:?, LOOP_END, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v14 'element$iv'  java.lang.Object, still in use, count: 2, list:
          (r1v14 'element$iv' java.lang.Object) from 0x003f: PHI (r1 I:??) = (r1v3 'element$iv' java.lang.Object), (r1v14 'element$iv' java.lang.Object) binds: [B:12:0x003e, B:30:0x003f] A[DONT_GENERATE, DONT_INLINE]
          (r1v14 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x002c: CHECK_CAST (app.dubstudio.pipeline.VoiceOption) (r1v14 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            switch(r0) {
                case 0: goto L10;
                default: goto L8;
            }
        L8:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L10:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r11.$maleReady$delegate
            java.util.List<app.dubstudio.pipeline.VoiceOption> r1 = r11.$voices
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            androidx.compose.runtime.MutableState<java.lang.String> r2 = r11.$voiceId$delegate
            r3 = 0
            java.util.Iterator r4 = r1.iterator()
        L20:
            boolean r1 = r4.hasNext()
            r5 = 0
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r4.next()
            r6 = r1
            app.dubstudio.pipeline.VoiceOption r6 = (app.dubstudio.pipeline.VoiceOption) r6
            r7 = 0
            java.lang.String r8 = r6.getId()
            java.lang.String r9 = app.dubstudio.MainActivityKt.access$DubScreen$lambda$10(r2)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r6 == 0) goto L20
            goto L3f
        L3e:
            r1 = r5
        L3f:
            app.dubstudio.pipeline.VoiceOption r1 = (app.dubstudio.pipeline.VoiceOption) r1
            r2 = 0
            if (r1 == 0) goto L4c
            app.dubstudio.pipeline.ModelStore r3 = r11.$store
            r4 = 0
            boolean r1 = r3.voiceReady(r1)
            goto L4d
        L4c:
            r1 = r2
        L4d:
            app.dubstudio.MainActivityKt.access$DubScreen$lambda$43(r0, r1)
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r11.$femaleReady$delegate
            java.util.List<app.dubstudio.pipeline.VoiceOption> r1 = r11.$voices
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            androidx.compose.runtime.MutableState<java.lang.String> r3 = r11.$femaleVoiceId$delegate
            r4 = 0
            java.util.Iterator r6 = r1.iterator()
        L5d:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L7b
            java.lang.Object r1 = r6.next()
            r7 = r1
            app.dubstudio.pipeline.VoiceOption r7 = (app.dubstudio.pipeline.VoiceOption) r7
            r8 = 0
            java.lang.String r9 = r7.getId()
            java.lang.String r10 = app.dubstudio.MainActivityKt.access$DubScreen$lambda$14(r3)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)
            if (r7 == 0) goto L5d
            r5 = r1
            goto L7c
        L7b:
        L7c:
            app.dubstudio.pipeline.VoiceOption r5 = (app.dubstudio.pipeline.VoiceOption) r5
            if (r5 == 0) goto L88
            app.dubstudio.pipeline.ModelStore r1 = r11.$store
            r2 = r5
            r3 = 0
            boolean r2 = r1.voiceReady(r2)
        L88:
            app.dubstudio.MainActivityKt.access$DubScreen$lambda$46(r0, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: app.dubstudio.MainActivityKt$DubScreen$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
