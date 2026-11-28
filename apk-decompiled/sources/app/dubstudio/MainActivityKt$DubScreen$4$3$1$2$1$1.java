package app.dubstudio;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import app.dubstudio.pipeline.MlKitTranslator;
import app.dubstudio.pipeline.ModelManifest;
import app.dubstudio.pipeline.ModelStore;
import app.dubstudio.pipeline.VoiceOption;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "app.dubstudio.MainActivityKt$DubScreen$4$3$1$2$1$1", f = "MainActivity.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 4, 4}, l = {250, BZip2Constants.MAX_ALPHA_SIZE, 267, 277, 278, 285, 289}, m = "invokeSuspend", n = {"$this$launch", "m", "$this$launch", "male", "$this$launch", "male", "female", "$this$launch", "translator", "$this$launch", "translator"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
final class MainActivityKt$DubScreen$4$3$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $asrReady$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $femaleReady$delegate;
    final /* synthetic */ MutableState<String> $femaleVoiceId$delegate;
    final /* synthetic */ MutableState<Boolean> $maleReady$delegate;
    final /* synthetic */ ModelManifest $manifest;
    final /* synthetic */ MutableState<Boolean> $modelBusy$delegate;
    final /* synthetic */ MutableState<String> $modelStatus$delegate;
    final /* synthetic */ MutableState<String> $sourceLang$delegate;
    final /* synthetic */ ModelStore $store;
    final /* synthetic */ MutableState<String> $translateReady$delegate;
    final /* synthetic */ MutableState<String> $voiceId$delegate;
    final /* synthetic */ List<VoiceOption> $voices;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$DubScreen$4$3$1$2$1$1(ModelManifest modelManifest, ModelStore modelStore, List<VoiceOption> list, Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<Boolean> mutableState9, Continuation<? super MainActivityKt$DubScreen$4$3$1$2$1$1> continuation) {
        super(2, continuation);
        this.$manifest = modelManifest;
        this.$store = modelStore;
        this.$voices = list;
        this.$context = context;
        this.$modelStatus$delegate = mutableState;
        this.$asrReady$delegate = mutableState2;
        this.$voiceId$delegate = mutableState3;
        this.$maleReady$delegate = mutableState4;
        this.$femaleVoiceId$delegate = mutableState5;
        this.$femaleReady$delegate = mutableState6;
        this.$sourceLang$delegate = mutableState7;
        this.$translateReady$delegate = mutableState8;
        this.$modelBusy$delegate = mutableState9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$DubScreen$4$3$1$2$1$1 mainActivityKt$DubScreen$4$3$1$2$1$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1(this.$manifest, this.$store, this.$voices, this.$context, this.$modelStatus$delegate, this.$asrReady$delegate, this.$voiceId$delegate, this.$maleReady$delegate, this.$femaleVoiceId$delegate, this.$femaleReady$delegate, this.$sourceLang$delegate, this.$translateReady$delegate, this.$modelBusy$delegate, continuation);
        mainActivityKt$DubScreen$4$3$1$2$1$1.L$0 = obj;
        return mainActivityKt$DubScreen$4$3$1$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$DubScreen$4$3$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b4 A[Catch: all -> 0x02e1, TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1 A[Catch: all -> 0x02e1, TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd A[Catch: all -> 0x02e1, TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x013a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0146 A[Catch: all -> 0x02e1, PHI: r2 r6 r7
      0x0146: PHI (r2v4 '$result' java.lang.Object) = (r2v2 '$result' java.lang.Object), (r2v5 '$result' java.lang.Object) binds: [B:44:0x00fb, B:48:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r6v18 'male' app.dubstudio.pipeline.VoiceOption) = (r6v14 'male' app.dubstudio.pipeline.VoiceOption), (r6v19 'male' app.dubstudio.pipeline.VoiceOption) binds: [B:44:0x00fb, B:48:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r7v8 '$this$launch' kotlinx.coroutines.CoroutineScope) = (r7v5 '$this$launch' kotlinx.coroutines.CoroutineScope), (r7v9 '$this$launch' kotlinx.coroutines.CoroutineScope) binds: [B:44:0x00fb, B:48:0x013b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0157 A[Catch: all -> 0x02e1, TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0173 A[Catch: all -> 0x02e1, TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0179 A[Catch: all -> 0x02e1, TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x017e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0185 A[Catch: all -> 0x02e1, TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d3 A[Catch: all -> 0x02e1, TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01db A[Catch: all -> 0x02e1, TryCatch #0 {all -> 0x02e1, blocks: (B:100:0x02ac, B:102:0x02b4, B:103:0x02d0, B:99:0x02a2, B:15:0x0040, B:85:0x0246, B:18:0x0052, B:77:0x0204, B:21:0x0065, B:68:0x01c6, B:70:0x01d3, B:73:0x01db, B:24:0x0074, B:48:0x013b, B:49:0x0146, B:50:0x0151, B:52:0x0157, B:56:0x016f, B:58:0x0173, B:60:0x0179, B:62:0x017f, B:64:0x0185, B:27:0x0083, B:36:0x00c5, B:37:0x00db, B:39:0x00e1, B:43:0x00f9, B:45:0x00fd, B:30:0x0091, B:32:0x0095, B:104:0x02d9, B:105:0x02e0, B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0202 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0203  */
    /* JADX WARN: Code duplicated, block: B:79:0x0214 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x0215  */
    /* JADX WARN: Code duplicated, block: B:88:0x026e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x026f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0280 A[Catch: all -> 0x0033, TryCatch #2 {all -> 0x0033, blocks: (B:7:0x001a, B:97:0x029b, B:10:0x002e, B:90:0x0274, B:92:0x0280, B:86:0x0253), top: B:113:0x000c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0298 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x0299  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objM7003constructorimpl;
        MutableState<String> mutableState;
        Throwable it;
        Object $result2;
        CoroutineScope $this$launch;
        ModelManifest m;
        MutableState<String> mutableState2;
        Iterator it2;
        Object element$iv;
        VoiceOption male;
        MutableState<String> mutableState3;
        Iterator it3;
        Object element$iv2;
        VoiceOption female;
        String id;
        String id2;
        VoiceOption female2;
        String code;
        MlKitTranslator translator;
        CoroutineScope $this$launch2;
        Object objSelfTest;
        Object $result3;
        Object $result4;
        MlKitTranslator translator2;
        ModelStore modelStore;
        MutableState<String> mutableState4;
        MutableState<String> mutableState5;
        MainActivityKt$DubScreen$4$3$1$2$1$1$4$1 mainActivityKt$DubScreen$4$3$1$2$1$1$4$1;
        MutableState<String> mutableState6;
        int i;
        MainActivityKt$DubScreen$4$3$1$2$1$1$4$2 mainActivityKt$DubScreen$4$3$1$2$1$1$4$2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $result2 = $result;
                        CoroutineScope $this$launch3 = (CoroutineScope) this.L$0;
                        ModelManifest m2 = this.$manifest;
                        if (m2 == null) {
                            throw new IllegalStateException("models.json nahi mila");
                        }
                        this.$modelStatus$delegate.setValue("speech model...");
                        this.L$0 = $this$launch3;
                        this.L$1 = m2;
                        this.label = 1;
                        if (this.$store.ensure(m2.getAsrUrl(), m2.getAsrDir(), new AnonymousClass1(this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$launch = $this$launch3;
                        m = m2;
                        MainActivityKt.DubScreen$lambda$40(this.$asrReady$delegate, this.$store.asrReady(m));
                        Iterable $this$firstOrNull$iv = this.$voices;
                        mutableState2 = this.$voiceId$delegate;
                        it2 = $this$firstOrNull$iv.iterator();
                        do {
                            if (it2.hasNext()) {
                                element$iv = it2.next();
                            } else {
                                element$iv = null;
                            }
                            male = (VoiceOption) element$iv;
                            if (male != null) {
                                this.$modelStatus$delegate.setValue("voice: " + male.getLabel());
                                this.L$0 = $this$launch;
                                this.L$1 = male;
                                this.label = 2;
                                if (this.$store.ensure(male.getUrl(), male.getDir(), new AnonymousClass2(male, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                MainActivityKt.DubScreen$lambda$43(this.$maleReady$delegate, this.$store.voiceReady(male));
                                Iterable $this$firstOrNull$iv2 = this.$voices;
                                mutableState3 = this.$femaleVoiceId$delegate;
                                it3 = $this$firstOrNull$iv2.iterator();
                                do {
                                    if (it3.hasNext()) {
                                        element$iv2 = it3.next();
                                    } else {
                                        element$iv2 = null;
                                    }
                                    female = (VoiceOption) element$iv2;
                                    if (female != null) {
                                        id = female.getId();
                                        if (male != null) {
                                            id2 = male.getId();
                                        } else {
                                            id2 = null;
                                        }
                                        if (!Intrinsics.areEqual(id, id2)) {
                                            this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                            this.L$0 = $this$launch;
                                            this.L$1 = male;
                                            this.L$2 = female;
                                            this.label = 3;
                                            if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            female2 = female;
                                            MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                        }
                                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                        modelStore = this.$store;
                                        mutableState4 = this.$modelStatus$delegate;
                                        mutableState5 = this.$sourceLang$delegate;
                                        Result.Companion companion = Result.INSTANCE;
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                        this.L$0 = modelStore;
                                        this.L$1 = mutableState4;
                                        this.L$2 = mutableState5;
                                        this.label = 6;
                                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        mutableState6 = mutableState4;
                                        i = 0;
                                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 7;
                                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                        mutableState = this.$modelStatus$delegate;
                                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                        if (it != null) {
                                            mutableState.setValue("offline translator fail: " + it.getMessage());
                                        }
                                        this.$modelStatus$delegate.setValue("sab ready");
                                        return Unit.INSTANCE;
                                    }
                                } while (!Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3)));
                                female = (VoiceOption) element$iv2;
                                if (female != null) {
                                    id = female.getId();
                                    if (male != null) {
                                        id2 = male.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    if (!Intrinsics.areEqual(id, id2)) {
                                        this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                        this.L$0 = $this$launch;
                                        this.L$1 = male;
                                        this.L$2 = female;
                                        this.label = 3;
                                        if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        female2 = female;
                                        MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                    }
                                    this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                    modelStore = this.$store;
                                    mutableState4 = this.$modelStatus$delegate;
                                    mutableState5 = this.$sourceLang$delegate;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                    this.L$0 = modelStore;
                                    this.L$1 = mutableState4;
                                    this.L$2 = mutableState5;
                                    this.label = 6;
                                    if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableState6 = mutableState4;
                                    i = 0;
                                    if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 7;
                                        if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                    mutableState = this.$modelStatus$delegate;
                                    it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                    if (it != null) {
                                        mutableState.setValue("offline translator fail: " + it.getMessage());
                                    }
                                    this.$modelStatus$delegate.setValue("sab ready");
                                    return Unit.INSTANCE;
                                }
                            } else {
                                Iterable $this$firstOrNull$iv3 = this.$voices;
                                mutableState3 = this.$femaleVoiceId$delegate;
                                it3 = $this$firstOrNull$iv3.iterator();
                                do {
                                    if (it3.hasNext()) {
                                        element$iv2 = it3.next();
                                    } else {
                                        element$iv2 = null;
                                    }
                                    female = (VoiceOption) element$iv2;
                                    if (female != null) {
                                        id = female.getId();
                                        if (male != null) {
                                            id2 = male.getId();
                                        } else {
                                            id2 = null;
                                        }
                                        if (!Intrinsics.areEqual(id, id2)) {
                                            this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                            this.L$0 = $this$launch;
                                            this.L$1 = male;
                                            this.L$2 = female;
                                            this.label = 3;
                                            if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            female2 = female;
                                            MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                        }
                                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                        modelStore = this.$store;
                                        mutableState4 = this.$modelStatus$delegate;
                                        mutableState5 = this.$sourceLang$delegate;
                                        Result.Companion companion3 = Result.INSTANCE;
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                        this.L$0 = modelStore;
                                        this.L$1 = mutableState4;
                                        this.L$2 = mutableState5;
                                        this.label = 6;
                                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        mutableState6 = mutableState4;
                                        i = 0;
                                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 7;
                                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                        mutableState = this.$modelStatus$delegate;
                                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                        if (it != null) {
                                            mutableState.setValue("offline translator fail: " + it.getMessage());
                                        }
                                        this.$modelStatus$delegate.setValue("sab ready");
                                        return Unit.INSTANCE;
                                    }
                                } while (!Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3)));
                                female = (VoiceOption) element$iv2;
                                if (female != null) {
                                    id = female.getId();
                                    if (male != null) {
                                        id2 = male.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    if (!Intrinsics.areEqual(id, id2)) {
                                        this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                        this.L$0 = $this$launch;
                                        this.L$1 = male;
                                        this.L$2 = female;
                                        this.label = 3;
                                        if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        female2 = female;
                                        MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                    }
                                    this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                    modelStore = this.$store;
                                    mutableState4 = this.$modelStatus$delegate;
                                    mutableState5 = this.$sourceLang$delegate;
                                    Result.Companion companion4 = Result.INSTANCE;
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                    this.L$0 = modelStore;
                                    this.L$1 = mutableState4;
                                    this.L$2 = mutableState5;
                                    this.label = 6;
                                    if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableState6 = mutableState4;
                                    i = 0;
                                    if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 7;
                                        if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                    mutableState = this.$modelStatus$delegate;
                                    it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                    if (it != null) {
                                        mutableState.setValue("offline translator fail: " + it.getMessage());
                                    }
                                    this.$modelStatus$delegate.setValue("sab ready");
                                    return Unit.INSTANCE;
                                }
                            }
                            if (male != null) {
                                code = male.getCode();
                            } else {
                                code = null;
                            }
                            if (code != null) {
                                this.$modelStatus$delegate.setValue("translate model...");
                                translator = new MlKitTranslator(this.$context, MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate), code);
                                this.L$0 = $this$launch;
                                this.L$1 = translator;
                                this.L$2 = null;
                                this.label = 4;
                                if (translator.prepare(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $this$launch2 = $this$launch;
                                this.L$0 = $this$launch2;
                                this.L$1 = translator;
                                this.label = 5;
                                objSelfTest = translator.selfTest(this);
                                if (objSelfTest == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                MlKitTranslator mlKitTranslator = translator;
                                $result3 = $result2;
                                $result4 = objSelfTest;
                                translator2 = mlKitTranslator;
                                try {
                                    String test = (String) $result4;
                                    translator2.close();
                                    this.$translateReady$delegate.setValue("taiyaar");
                                    this.$modelStatus$delegate.setValue("translate test: " + test);
                                } catch (Throwable th) {
                                    e = th;
                                    try {
                                        this.$modelStatus$delegate.setValue("fail: " + e.getMessage());
                                    } finally {
                                        MainActivityKt.DubScreen$lambda$33(this.$modelBusy$delegate, false);
                                    }
                                }
                                break;
                            }
                            this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                            modelStore = this.$store;
                            mutableState4 = this.$modelStatus$delegate;
                            mutableState5 = this.$sourceLang$delegate;
                            Result.Companion companion5 = Result.INSTANCE;
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                            this.L$0 = modelStore;
                            this.L$1 = mutableState4;
                            this.L$2 = mutableState5;
                            this.label = 6;
                            if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutableState6 = mutableState4;
                            i = 0;
                            if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 7;
                                if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                            mutableState = this.$modelStatus$delegate;
                            it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                            if (it != null) {
                                mutableState.setValue("offline translator fail: " + it.getMessage());
                            }
                            this.$modelStatus$delegate.setValue("sab ready");
                            return Unit.INSTANCE;
                        } while (!Intrinsics.areEqual(((VoiceOption) element$iv).getId(), MainActivityKt.DubScreen$lambda$10(mutableState2)));
                        male = (VoiceOption) element$iv;
                        if (male != null) {
                            this.$modelStatus$delegate.setValue("voice: " + male.getLabel());
                            this.L$0 = $this$launch;
                            this.L$1 = male;
                            this.label = 2;
                            if (this.$store.ensure(male.getUrl(), male.getDir(), new AnonymousClass2(male, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MainActivityKt.DubScreen$lambda$43(this.$maleReady$delegate, this.$store.voiceReady(male));
                            Iterable $this$firstOrNull$iv4 = this.$voices;
                            mutableState3 = this.$femaleVoiceId$delegate;
                            it3 = $this$firstOrNull$iv4.iterator();
                            do {
                                if (it3.hasNext()) {
                                    element$iv2 = it3.next();
                                } else {
                                    element$iv2 = null;
                                }
                                female = (VoiceOption) element$iv2;
                                if (female != null) {
                                    id = female.getId();
                                    if (male != null) {
                                        id2 = male.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    if (!Intrinsics.areEqual(id, id2)) {
                                        this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                        this.L$0 = $this$launch;
                                        this.L$1 = male;
                                        this.L$2 = female;
                                        this.label = 3;
                                        if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        female2 = female;
                                        MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                    }
                                    this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                    modelStore = this.$store;
                                    mutableState4 = this.$modelStatus$delegate;
                                    mutableState5 = this.$sourceLang$delegate;
                                    Result.Companion companion6 = Result.INSTANCE;
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                    this.L$0 = modelStore;
                                    this.L$1 = mutableState4;
                                    this.L$2 = mutableState5;
                                    this.label = 6;
                                    if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableState6 = mutableState4;
                                    i = 0;
                                    if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 7;
                                        if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                    mutableState = this.$modelStatus$delegate;
                                    it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                    if (it != null) {
                                        mutableState.setValue("offline translator fail: " + it.getMessage());
                                    }
                                    this.$modelStatus$delegate.setValue("sab ready");
                                    return Unit.INSTANCE;
                                }
                            } while (!Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3)));
                            female = (VoiceOption) element$iv2;
                            if (female != null) {
                                id = female.getId();
                                if (male != null) {
                                    id2 = male.getId();
                                } else {
                                    id2 = null;
                                }
                                if (!Intrinsics.areEqual(id, id2)) {
                                    this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                    this.L$0 = $this$launch;
                                    this.L$1 = male;
                                    this.L$2 = female;
                                    this.label = 3;
                                    if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    female2 = female;
                                    MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                }
                                this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                modelStore = this.$store;
                                mutableState4 = this.$modelStatus$delegate;
                                mutableState5 = this.$sourceLang$delegate;
                                Result.Companion companion7 = Result.INSTANCE;
                                mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                this.L$0 = modelStore;
                                this.L$1 = mutableState4;
                                this.L$2 = mutableState5;
                                this.label = 6;
                                if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableState6 = mutableState4;
                                i = 0;
                                if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 7;
                                    if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                mutableState = this.$modelStatus$delegate;
                                it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                if (it != null) {
                                    mutableState.setValue("offline translator fail: " + it.getMessage());
                                }
                                this.$modelStatus$delegate.setValue("sab ready");
                                return Unit.INSTANCE;
                            }
                        } else {
                            Iterable $this$firstOrNull$iv5 = this.$voices;
                            mutableState3 = this.$femaleVoiceId$delegate;
                            it3 = $this$firstOrNull$iv5.iterator();
                            do {
                                if (it3.hasNext()) {
                                    element$iv2 = it3.next();
                                } else {
                                    element$iv2 = null;
                                }
                                female = (VoiceOption) element$iv2;
                                if (female != null) {
                                    id = female.getId();
                                    if (male != null) {
                                        id2 = male.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    if (!Intrinsics.areEqual(id, id2)) {
                                        this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                        this.L$0 = $this$launch;
                                        this.L$1 = male;
                                        this.L$2 = female;
                                        this.label = 3;
                                        if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        female2 = female;
                                        MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                    }
                                    this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                    modelStore = this.$store;
                                    mutableState4 = this.$modelStatus$delegate;
                                    mutableState5 = this.$sourceLang$delegate;
                                    Result.Companion companion8 = Result.INSTANCE;
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                    this.L$0 = modelStore;
                                    this.L$1 = mutableState4;
                                    this.L$2 = mutableState5;
                                    this.label = 6;
                                    if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableState6 = mutableState4;
                                    i = 0;
                                    if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 7;
                                        if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                    mutableState = this.$modelStatus$delegate;
                                    it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                    if (it != null) {
                                        mutableState.setValue("offline translator fail: " + it.getMessage());
                                    }
                                    this.$modelStatus$delegate.setValue("sab ready");
                                    return Unit.INSTANCE;
                                }
                            } while (!Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3)));
                            female = (VoiceOption) element$iv2;
                            if (female != null) {
                                id = female.getId();
                                if (male != null) {
                                    id2 = male.getId();
                                } else {
                                    id2 = null;
                                }
                                if (!Intrinsics.areEqual(id, id2)) {
                                    this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                    this.L$0 = $this$launch;
                                    this.L$1 = male;
                                    this.L$2 = female;
                                    this.label = 3;
                                    if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    female2 = female;
                                    MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                }
                                this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                modelStore = this.$store;
                                mutableState4 = this.$modelStatus$delegate;
                                mutableState5 = this.$sourceLang$delegate;
                                Result.Companion companion9 = Result.INSTANCE;
                                mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                this.L$0 = modelStore;
                                this.L$1 = mutableState4;
                                this.L$2 = mutableState5;
                                this.label = 6;
                                if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableState6 = mutableState4;
                                i = 0;
                                if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 7;
                                    if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                mutableState = this.$modelStatus$delegate;
                                it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                if (it != null) {
                                    mutableState.setValue("offline translator fail: " + it.getMessage());
                                }
                                this.$modelStatus$delegate.setValue("sab ready");
                                return Unit.INSTANCE;
                            }
                        }
                        if (male != null) {
                            code = male.getCode();
                        } else {
                            code = null;
                        }
                        if (code != null) {
                            this.$modelStatus$delegate.setValue("translate model...");
                            translator = new MlKitTranslator(this.$context, MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate), code);
                            this.L$0 = $this$launch;
                            this.L$1 = translator;
                            this.L$2 = null;
                            this.label = 4;
                            if (translator.prepare(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$launch2 = $this$launch;
                            this.L$0 = $this$launch2;
                            this.L$1 = translator;
                            this.label = 5;
                            objSelfTest = translator.selfTest(this);
                            if (objSelfTest == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MlKitTranslator mlKitTranslator2 = translator;
                            $result3 = $result2;
                            $result4 = objSelfTest;
                            translator2 = mlKitTranslator2;
                            String test2 = (String) $result4;
                            translator2.close();
                            this.$translateReady$delegate.setValue("taiyaar");
                            this.$modelStatus$delegate.setValue("translate test: " + test2);
                        }
                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                        modelStore = this.$store;
                        mutableState4 = this.$modelStatus$delegate;
                        mutableState5 = this.$sourceLang$delegate;
                        Result.Companion companion10 = Result.INSTANCE;
                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                        this.L$0 = modelStore;
                        this.L$1 = mutableState4;
                        this.L$2 = mutableState5;
                        this.label = 6;
                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState6 = mutableState4;
                        i = 0;
                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 7;
                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                        mutableState = this.$modelStatus$delegate;
                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                        if (it != null) {
                            mutableState.setValue("offline translator fail: " + it.getMessage());
                        }
                        this.$modelStatus$delegate.setValue("sab ready");
                        return Unit.INSTANCE;
                    case 1:
                        $result2 = $result;
                        m = (ModelManifest) this.L$1;
                        $this$launch = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure($result2);
                        MainActivityKt.DubScreen$lambda$40(this.$asrReady$delegate, this.$store.asrReady(m));
                        Iterable $this$firstOrNull$iv6 = this.$voices;
                        mutableState2 = this.$voiceId$delegate;
                        it2 = $this$firstOrNull$iv6.iterator();
                        do {
                            if (it2.hasNext()) {
                                element$iv = it2.next();
                            } else {
                                element$iv = null;
                            }
                            male = (VoiceOption) element$iv;
                            if (male != null) {
                                this.$modelStatus$delegate.setValue("voice: " + male.getLabel());
                                this.L$0 = $this$launch;
                                this.L$1 = male;
                                this.label = 2;
                                if (this.$store.ensure(male.getUrl(), male.getDir(), new AnonymousClass2(male, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                MainActivityKt.DubScreen$lambda$43(this.$maleReady$delegate, this.$store.voiceReady(male));
                                Iterable $this$firstOrNull$iv7 = this.$voices;
                                mutableState3 = this.$femaleVoiceId$delegate;
                                it3 = $this$firstOrNull$iv7.iterator();
                                do {
                                    if (it3.hasNext()) {
                                        element$iv2 = it3.next();
                                    } else {
                                        element$iv2 = null;
                                    }
                                    female = (VoiceOption) element$iv2;
                                    if (female != null) {
                                        id = female.getId();
                                        if (male != null) {
                                            id2 = male.getId();
                                        } else {
                                            id2 = null;
                                        }
                                        if (!Intrinsics.areEqual(id, id2)) {
                                            this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                            this.L$0 = $this$launch;
                                            this.L$1 = male;
                                            this.L$2 = female;
                                            this.label = 3;
                                            if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            female2 = female;
                                            MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                        }
                                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                        modelStore = this.$store;
                                        mutableState4 = this.$modelStatus$delegate;
                                        mutableState5 = this.$sourceLang$delegate;
                                        Result.Companion companion11 = Result.INSTANCE;
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                        this.L$0 = modelStore;
                                        this.L$1 = mutableState4;
                                        this.L$2 = mutableState5;
                                        this.label = 6;
                                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        mutableState6 = mutableState4;
                                        i = 0;
                                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 7;
                                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                        mutableState = this.$modelStatus$delegate;
                                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                        if (it != null) {
                                            mutableState.setValue("offline translator fail: " + it.getMessage());
                                        }
                                        this.$modelStatus$delegate.setValue("sab ready");
                                        return Unit.INSTANCE;
                                    }
                                } while (!Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3)));
                                female = (VoiceOption) element$iv2;
                                if (female != null) {
                                    id = female.getId();
                                    if (male != null) {
                                        id2 = male.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    if (!Intrinsics.areEqual(id, id2)) {
                                        this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                        this.L$0 = $this$launch;
                                        this.L$1 = male;
                                        this.L$2 = female;
                                        this.label = 3;
                                        if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        female2 = female;
                                        MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                    }
                                    this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                    modelStore = this.$store;
                                    mutableState4 = this.$modelStatus$delegate;
                                    mutableState5 = this.$sourceLang$delegate;
                                    Result.Companion companion12 = Result.INSTANCE;
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                    this.L$0 = modelStore;
                                    this.L$1 = mutableState4;
                                    this.L$2 = mutableState5;
                                    this.label = 6;
                                    if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableState6 = mutableState4;
                                    i = 0;
                                    if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 7;
                                        if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                    mutableState = this.$modelStatus$delegate;
                                    it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                    if (it != null) {
                                        mutableState.setValue("offline translator fail: " + it.getMessage());
                                    }
                                    this.$modelStatus$delegate.setValue("sab ready");
                                    return Unit.INSTANCE;
                                }
                            } else {
                                Iterable $this$firstOrNull$iv8 = this.$voices;
                                mutableState3 = this.$femaleVoiceId$delegate;
                                it3 = $this$firstOrNull$iv8.iterator();
                                do {
                                    if (it3.hasNext()) {
                                        element$iv2 = it3.next();
                                    } else {
                                        element$iv2 = null;
                                    }
                                    female = (VoiceOption) element$iv2;
                                    if (female != null) {
                                        id = female.getId();
                                        if (male != null) {
                                            id2 = male.getId();
                                        } else {
                                            id2 = null;
                                        }
                                        if (!Intrinsics.areEqual(id, id2)) {
                                            this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                            this.L$0 = $this$launch;
                                            this.L$1 = male;
                                            this.L$2 = female;
                                            this.label = 3;
                                            if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            female2 = female;
                                            MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                        }
                                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                        modelStore = this.$store;
                                        mutableState4 = this.$modelStatus$delegate;
                                        mutableState5 = this.$sourceLang$delegate;
                                        Result.Companion companion13 = Result.INSTANCE;
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                        this.L$0 = modelStore;
                                        this.L$1 = mutableState4;
                                        this.L$2 = mutableState5;
                                        this.label = 6;
                                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        mutableState6 = mutableState4;
                                        i = 0;
                                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 7;
                                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                        mutableState = this.$modelStatus$delegate;
                                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                        if (it != null) {
                                            mutableState.setValue("offline translator fail: " + it.getMessage());
                                        }
                                        this.$modelStatus$delegate.setValue("sab ready");
                                        return Unit.INSTANCE;
                                    }
                                } while (!Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3)));
                                female = (VoiceOption) element$iv2;
                                if (female != null) {
                                    id = female.getId();
                                    if (male != null) {
                                        id2 = male.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    if (!Intrinsics.areEqual(id, id2)) {
                                        this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                        this.L$0 = $this$launch;
                                        this.L$1 = male;
                                        this.L$2 = female;
                                        this.label = 3;
                                        if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        female2 = female;
                                        MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                    }
                                    this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                    modelStore = this.$store;
                                    mutableState4 = this.$modelStatus$delegate;
                                    mutableState5 = this.$sourceLang$delegate;
                                    Result.Companion companion14 = Result.INSTANCE;
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                    this.L$0 = modelStore;
                                    this.L$1 = mutableState4;
                                    this.L$2 = mutableState5;
                                    this.label = 6;
                                    if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableState6 = mutableState4;
                                    i = 0;
                                    if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 7;
                                        if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                    mutableState = this.$modelStatus$delegate;
                                    it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                    if (it != null) {
                                        mutableState.setValue("offline translator fail: " + it.getMessage());
                                    }
                                    this.$modelStatus$delegate.setValue("sab ready");
                                    return Unit.INSTANCE;
                                }
                            }
                            if (male != null) {
                                code = male.getCode();
                            } else {
                                code = null;
                            }
                            if (code != null) {
                                this.$modelStatus$delegate.setValue("translate model...");
                                translator = new MlKitTranslator(this.$context, MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate), code);
                                this.L$0 = $this$launch;
                                this.L$1 = translator;
                                this.L$2 = null;
                                this.label = 4;
                                if (translator.prepare(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $this$launch2 = $this$launch;
                                this.L$0 = $this$launch2;
                                this.L$1 = translator;
                                this.label = 5;
                                objSelfTest = translator.selfTest(this);
                                if (objSelfTest == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                MlKitTranslator mlKitTranslator3 = translator;
                                $result3 = $result2;
                                $result4 = objSelfTest;
                                translator2 = mlKitTranslator3;
                                String test3 = (String) $result4;
                                translator2.close();
                                this.$translateReady$delegate.setValue("taiyaar");
                                this.$modelStatus$delegate.setValue("translate test: " + test3);
                            }
                            this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                            modelStore = this.$store;
                            mutableState4 = this.$modelStatus$delegate;
                            mutableState5 = this.$sourceLang$delegate;
                            Result.Companion companion15 = Result.INSTANCE;
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                            this.L$0 = modelStore;
                            this.L$1 = mutableState4;
                            this.L$2 = mutableState5;
                            this.label = 6;
                            if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutableState6 = mutableState4;
                            i = 0;
                            if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 7;
                                if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                            mutableState = this.$modelStatus$delegate;
                            it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                            if (it != null) {
                                mutableState.setValue("offline translator fail: " + it.getMessage());
                            }
                            this.$modelStatus$delegate.setValue("sab ready");
                            return Unit.INSTANCE;
                        } while (!Intrinsics.areEqual(((VoiceOption) element$iv).getId(), MainActivityKt.DubScreen$lambda$10(mutableState2)));
                        male = (VoiceOption) element$iv;
                        if (male != null) {
                            this.$modelStatus$delegate.setValue("voice: " + male.getLabel());
                            this.L$0 = $this$launch;
                            this.L$1 = male;
                            this.label = 2;
                            if (this.$store.ensure(male.getUrl(), male.getDir(), new AnonymousClass2(male, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MainActivityKt.DubScreen$lambda$43(this.$maleReady$delegate, this.$store.voiceReady(male));
                            Iterable $this$firstOrNull$iv9 = this.$voices;
                            mutableState3 = this.$femaleVoiceId$delegate;
                            it3 = $this$firstOrNull$iv9.iterator();
                            do {
                                if (it3.hasNext()) {
                                    element$iv2 = it3.next();
                                } else {
                                    element$iv2 = null;
                                }
                                female = (VoiceOption) element$iv2;
                                if (female != null) {
                                    id = female.getId();
                                    if (male != null) {
                                        id2 = male.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    if (!Intrinsics.areEqual(id, id2)) {
                                        this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                        this.L$0 = $this$launch;
                                        this.L$1 = male;
                                        this.L$2 = female;
                                        this.label = 3;
                                        if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        female2 = female;
                                        MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                    }
                                    this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                    modelStore = this.$store;
                                    mutableState4 = this.$modelStatus$delegate;
                                    mutableState5 = this.$sourceLang$delegate;
                                    Result.Companion companion16 = Result.INSTANCE;
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                    this.L$0 = modelStore;
                                    this.L$1 = mutableState4;
                                    this.L$2 = mutableState5;
                                    this.label = 6;
                                    if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableState6 = mutableState4;
                                    i = 0;
                                    if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 7;
                                        if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                    mutableState = this.$modelStatus$delegate;
                                    it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                    if (it != null) {
                                        mutableState.setValue("offline translator fail: " + it.getMessage());
                                    }
                                    this.$modelStatus$delegate.setValue("sab ready");
                                    return Unit.INSTANCE;
                                }
                            } while (!Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3)));
                            female = (VoiceOption) element$iv2;
                            if (female != null) {
                                id = female.getId();
                                if (male != null) {
                                    id2 = male.getId();
                                } else {
                                    id2 = null;
                                }
                                if (!Intrinsics.areEqual(id, id2)) {
                                    this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                    this.L$0 = $this$launch;
                                    this.L$1 = male;
                                    this.L$2 = female;
                                    this.label = 3;
                                    if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    female2 = female;
                                    MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                }
                                this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                modelStore = this.$store;
                                mutableState4 = this.$modelStatus$delegate;
                                mutableState5 = this.$sourceLang$delegate;
                                Result.Companion companion17 = Result.INSTANCE;
                                mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                this.L$0 = modelStore;
                                this.L$1 = mutableState4;
                                this.L$2 = mutableState5;
                                this.label = 6;
                                if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableState6 = mutableState4;
                                i = 0;
                                if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 7;
                                    if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                mutableState = this.$modelStatus$delegate;
                                it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                if (it != null) {
                                    mutableState.setValue("offline translator fail: " + it.getMessage());
                                }
                                this.$modelStatus$delegate.setValue("sab ready");
                                return Unit.INSTANCE;
                            }
                        } else {
                            Iterable $this$firstOrNull$iv10 = this.$voices;
                            mutableState3 = this.$femaleVoiceId$delegate;
                            it3 = $this$firstOrNull$iv10.iterator();
                            do {
                                if (it3.hasNext()) {
                                    element$iv2 = it3.next();
                                } else {
                                    element$iv2 = null;
                                }
                                female = (VoiceOption) element$iv2;
                                if (female != null) {
                                    id = female.getId();
                                    if (male != null) {
                                        id2 = male.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    if (!Intrinsics.areEqual(id, id2)) {
                                        this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                        this.L$0 = $this$launch;
                                        this.L$1 = male;
                                        this.L$2 = female;
                                        this.label = 3;
                                        if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        female2 = female;
                                        MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                    }
                                    this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                    modelStore = this.$store;
                                    mutableState4 = this.$modelStatus$delegate;
                                    mutableState5 = this.$sourceLang$delegate;
                                    Result.Companion companion18 = Result.INSTANCE;
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                    this.L$0 = modelStore;
                                    this.L$1 = mutableState4;
                                    this.L$2 = mutableState5;
                                    this.label = 6;
                                    if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableState6 = mutableState4;
                                    i = 0;
                                    if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 7;
                                        if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                    mutableState = this.$modelStatus$delegate;
                                    it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                    if (it != null) {
                                        mutableState.setValue("offline translator fail: " + it.getMessage());
                                    }
                                    this.$modelStatus$delegate.setValue("sab ready");
                                    return Unit.INSTANCE;
                                }
                            } while (!Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3)));
                            female = (VoiceOption) element$iv2;
                            if (female != null) {
                                id = female.getId();
                                if (male != null) {
                                    id2 = male.getId();
                                } else {
                                    id2 = null;
                                }
                                if (!Intrinsics.areEqual(id, id2)) {
                                    this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                    this.L$0 = $this$launch;
                                    this.L$1 = male;
                                    this.L$2 = female;
                                    this.label = 3;
                                    if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    female2 = female;
                                    MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                }
                                this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                modelStore = this.$store;
                                mutableState4 = this.$modelStatus$delegate;
                                mutableState5 = this.$sourceLang$delegate;
                                Result.Companion companion19 = Result.INSTANCE;
                                mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                this.L$0 = modelStore;
                                this.L$1 = mutableState4;
                                this.L$2 = mutableState5;
                                this.label = 6;
                                if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableState6 = mutableState4;
                                i = 0;
                                if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 7;
                                    if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                mutableState = this.$modelStatus$delegate;
                                it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                if (it != null) {
                                    mutableState.setValue("offline translator fail: " + it.getMessage());
                                }
                                this.$modelStatus$delegate.setValue("sab ready");
                                return Unit.INSTANCE;
                            }
                        }
                        if (male != null) {
                            code = male.getCode();
                        } else {
                            code = null;
                        }
                        if (code != null) {
                            this.$modelStatus$delegate.setValue("translate model...");
                            translator = new MlKitTranslator(this.$context, MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate), code);
                            this.L$0 = $this$launch;
                            this.L$1 = translator;
                            this.L$2 = null;
                            this.label = 4;
                            if (translator.prepare(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$launch2 = $this$launch;
                            this.L$0 = $this$launch2;
                            this.L$1 = translator;
                            this.label = 5;
                            objSelfTest = translator.selfTest(this);
                            if (objSelfTest == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MlKitTranslator mlKitTranslator4 = translator;
                            $result3 = $result2;
                            $result4 = objSelfTest;
                            translator2 = mlKitTranslator4;
                            String test4 = (String) $result4;
                            translator2.close();
                            this.$translateReady$delegate.setValue("taiyaar");
                            this.$modelStatus$delegate.setValue("translate test: " + test4);
                        }
                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                        modelStore = this.$store;
                        mutableState4 = this.$modelStatus$delegate;
                        mutableState5 = this.$sourceLang$delegate;
                        Result.Companion companion110 = Result.INSTANCE;
                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                        this.L$0 = modelStore;
                        this.L$1 = mutableState4;
                        this.L$2 = mutableState5;
                        this.label = 6;
                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState6 = mutableState4;
                        i = 0;
                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 7;
                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                        mutableState = this.$modelStatus$delegate;
                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                        if (it != null) {
                            mutableState.setValue("offline translator fail: " + it.getMessage());
                        }
                        this.$modelStatus$delegate.setValue("sab ready");
                        return Unit.INSTANCE;
                    case 2:
                        $result2 = $result;
                        male = (VoiceOption) this.L$1;
                        $this$launch = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure($result2);
                        MainActivityKt.DubScreen$lambda$43(this.$maleReady$delegate, this.$store.voiceReady(male));
                        Iterable $this$firstOrNull$iv11 = this.$voices;
                        mutableState3 = this.$femaleVoiceId$delegate;
                        it3 = $this$firstOrNull$iv11.iterator();
                        do {
                            if (it3.hasNext()) {
                                element$iv2 = it3.next();
                            } else {
                                element$iv2 = null;
                            }
                            female = (VoiceOption) element$iv2;
                            if (female != null) {
                                id = female.getId();
                                if (male != null) {
                                    id2 = male.getId();
                                } else {
                                    id2 = null;
                                }
                                if (!Intrinsics.areEqual(id, id2)) {
                                    this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                    this.L$0 = $this$launch;
                                    this.L$1 = male;
                                    this.L$2 = female;
                                    this.label = 3;
                                    if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    female2 = female;
                                    MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                                }
                                this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                                modelStore = this.$store;
                                mutableState4 = this.$modelStatus$delegate;
                                mutableState5 = this.$sourceLang$delegate;
                                Result.Companion companion111 = Result.INSTANCE;
                                mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                                this.L$0 = modelStore;
                                this.L$1 = mutableState4;
                                this.L$2 = mutableState5;
                                this.label = 6;
                                if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableState6 = mutableState4;
                                i = 0;
                                if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                    mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 7;
                                    if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                                mutableState = this.$modelStatus$delegate;
                                it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                                if (it != null) {
                                    mutableState.setValue("offline translator fail: " + it.getMessage());
                                }
                                this.$modelStatus$delegate.setValue("sab ready");
                                return Unit.INSTANCE;
                            }
                            if (male != null) {
                                code = male.getCode();
                            } else {
                                code = null;
                            }
                            if (code != null) {
                                this.$modelStatus$delegate.setValue("translate model...");
                                translator = new MlKitTranslator(this.$context, MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate), code);
                                this.L$0 = $this$launch;
                                this.L$1 = translator;
                                this.L$2 = null;
                                this.label = 4;
                                if (translator.prepare(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $this$launch2 = $this$launch;
                                this.L$0 = $this$launch2;
                                this.L$1 = translator;
                                this.label = 5;
                                objSelfTest = translator.selfTest(this);
                                if (objSelfTest == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                MlKitTranslator mlKitTranslator5 = translator;
                                $result3 = $result2;
                                $result4 = objSelfTest;
                                translator2 = mlKitTranslator5;
                                String test5 = (String) $result4;
                                translator2.close();
                                this.$translateReady$delegate.setValue("taiyaar");
                                this.$modelStatus$delegate.setValue("translate test: " + test5);
                            }
                            this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                            modelStore = this.$store;
                            mutableState4 = this.$modelStatus$delegate;
                            mutableState5 = this.$sourceLang$delegate;
                            Result.Companion companion112 = Result.INSTANCE;
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                            this.L$0 = modelStore;
                            this.L$1 = mutableState4;
                            this.L$2 = mutableState5;
                            this.label = 6;
                            if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutableState6 = mutableState4;
                            i = 0;
                            if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 7;
                                if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                            mutableState = this.$modelStatus$delegate;
                            it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                            if (it != null) {
                                mutableState.setValue("offline translator fail: " + it.getMessage());
                            }
                            this.$modelStatus$delegate.setValue("sab ready");
                            return Unit.INSTANCE;
                        } while (!Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3)));
                        female = (VoiceOption) element$iv2;
                        if (female != null) {
                            id = female.getId();
                            if (male != null) {
                                id2 = male.getId();
                            } else {
                                id2 = null;
                            }
                            if (!Intrinsics.areEqual(id, id2)) {
                                this.$modelStatus$delegate.setValue("voice: " + female.getLabel());
                                this.L$0 = $this$launch;
                                this.L$1 = male;
                                this.L$2 = female;
                                this.label = 3;
                                if (this.$store.ensure(female.getUrl(), female.getDir(), new AnonymousClass3(female, this.$modelStatus$delegate, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                female2 = female;
                                MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                            }
                            this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                            modelStore = this.$store;
                            mutableState4 = this.$modelStatus$delegate;
                            mutableState5 = this.$sourceLang$delegate;
                            Result.Companion companion113 = Result.INSTANCE;
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                            this.L$0 = modelStore;
                            this.L$1 = mutableState4;
                            this.L$2 = mutableState5;
                            this.label = 6;
                            if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutableState6 = mutableState4;
                            i = 0;
                            if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                                mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 7;
                                if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                            mutableState = this.$modelStatus$delegate;
                            it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                            if (it != null) {
                                mutableState.setValue("offline translator fail: " + it.getMessage());
                            }
                            this.$modelStatus$delegate.setValue("sab ready");
                            return Unit.INSTANCE;
                        }
                        if (male != null) {
                            code = male.getCode();
                        } else {
                            code = null;
                        }
                        if (code != null) {
                            this.$modelStatus$delegate.setValue("translate model...");
                            translator = new MlKitTranslator(this.$context, MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate), code);
                            this.L$0 = $this$launch;
                            this.L$1 = translator;
                            this.L$2 = null;
                            this.label = 4;
                            if (translator.prepare(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$launch2 = $this$launch;
                            this.L$0 = $this$launch2;
                            this.L$1 = translator;
                            this.label = 5;
                            objSelfTest = translator.selfTest(this);
                            if (objSelfTest == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MlKitTranslator mlKitTranslator6 = translator;
                            $result3 = $result2;
                            $result4 = objSelfTest;
                            translator2 = mlKitTranslator6;
                            String test6 = (String) $result4;
                            translator2.close();
                            this.$translateReady$delegate.setValue("taiyaar");
                            this.$modelStatus$delegate.setValue("translate test: " + test6);
                        }
                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                        modelStore = this.$store;
                        mutableState4 = this.$modelStatus$delegate;
                        mutableState5 = this.$sourceLang$delegate;
                        Result.Companion companion114 = Result.INSTANCE;
                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                        this.L$0 = modelStore;
                        this.L$1 = mutableState4;
                        this.L$2 = mutableState5;
                        this.label = 6;
                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState6 = mutableState4;
                        i = 0;
                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 7;
                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                        mutableState = this.$modelStatus$delegate;
                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                        if (it != null) {
                            mutableState.setValue("offline translator fail: " + it.getMessage());
                        }
                        this.$modelStatus$delegate.setValue("sab ready");
                        return Unit.INSTANCE;
                    case 3:
                        $result2 = $result;
                        female2 = (VoiceOption) this.L$2;
                        male = (VoiceOption) this.L$1;
                        $this$launch = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure($result2);
                        MainActivityKt.DubScreen$lambda$46(this.$femaleReady$delegate, this.$store.voiceReady(female2));
                        if (male != null) {
                            code = male.getCode();
                        } else {
                            code = null;
                        }
                        if (code != null) {
                            this.$modelStatus$delegate.setValue("translate model...");
                            translator = new MlKitTranslator(this.$context, MainActivityKt.DubScreen$lambda$6(this.$sourceLang$delegate), code);
                            this.L$0 = $this$launch;
                            this.L$1 = translator;
                            this.L$2 = null;
                            this.label = 4;
                            if (translator.prepare(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$launch2 = $this$launch;
                            this.L$0 = $this$launch2;
                            this.L$1 = translator;
                            this.label = 5;
                            objSelfTest = translator.selfTest(this);
                            if (objSelfTest == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            MlKitTranslator mlKitTranslator7 = translator;
                            $result3 = $result2;
                            $result4 = objSelfTest;
                            translator2 = mlKitTranslator7;
                            String test7 = (String) $result4;
                            translator2.close();
                            this.$translateReady$delegate.setValue("taiyaar");
                            this.$modelStatus$delegate.setValue("translate test: " + test7);
                        }
                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                        modelStore = this.$store;
                        mutableState4 = this.$modelStatus$delegate;
                        mutableState5 = this.$sourceLang$delegate;
                        Result.Companion companion115 = Result.INSTANCE;
                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                        this.L$0 = modelStore;
                        this.L$1 = mutableState4;
                        this.L$2 = mutableState5;
                        this.label = 6;
                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState6 = mutableState4;
                        i = 0;
                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 7;
                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                        mutableState = this.$modelStatus$delegate;
                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                        if (it != null) {
                            mutableState.setValue("offline translator fail: " + it.getMessage());
                        }
                        this.$modelStatus$delegate.setValue("sab ready");
                        return Unit.INSTANCE;
                    case 4:
                        $result2 = $result;
                        translator = (MlKitTranslator) this.L$1;
                        $this$launch2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure($result2);
                        this.L$0 = $this$launch2;
                        this.L$1 = translator;
                        this.label = 5;
                        objSelfTest = translator.selfTest(this);
                        if (objSelfTest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        MlKitTranslator mlKitTranslator8 = translator;
                        $result3 = $result2;
                        $result4 = objSelfTest;
                        translator2 = mlKitTranslator8;
                        String test8 = (String) $result4;
                        translator2.close();
                        this.$translateReady$delegate.setValue("taiyaar");
                        this.$modelStatus$delegate.setValue("translate test: " + test8);
                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                        modelStore = this.$store;
                        mutableState4 = this.$modelStatus$delegate;
                        mutableState5 = this.$sourceLang$delegate;
                        Result.Companion companion116 = Result.INSTANCE;
                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                        this.L$0 = modelStore;
                        this.L$1 = mutableState4;
                        this.L$2 = mutableState5;
                        this.label = 6;
                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState6 = mutableState4;
                        i = 0;
                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 7;
                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                        mutableState = this.$modelStatus$delegate;
                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                        if (it != null) {
                            mutableState.setValue("offline translator fail: " + it.getMessage());
                        }
                        this.$modelStatus$delegate.setValue("sab ready");
                        return Unit.INSTANCE;
                    case 5:
                        $result4 = $result;
                        MlKitTranslator translator3 = (MlKitTranslator) this.L$1;
                        ResultKt.throwOnFailure($result4);
                        translator2 = translator3;
                        $result3 = $result4;
                        String test9 = (String) $result4;
                        translator2.close();
                        this.$translateReady$delegate.setValue("taiyaar");
                        this.$modelStatus$delegate.setValue("translate test: " + test9);
                        this.$modelStatus$delegate.setValue("offline translator (110 MB)...");
                        modelStore = this.$store;
                        mutableState4 = this.$modelStatus$delegate;
                        mutableState5 = this.$sourceLang$delegate;
                        Result.Companion companion117 = Result.INSTANCE;
                        mainActivityKt$DubScreen$4$3$1$2$1$1$4$1 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$1(mutableState4, null);
                        this.L$0 = modelStore;
                        this.L$1 = mutableState4;
                        this.L$2 = mutableState5;
                        this.label = 6;
                        if (modelStore.ensureOpusPair("en-hi", mainActivityKt$DubScreen$4$3$1$2$1$1$4$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState6 = mutableState4;
                        i = 0;
                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 7;
                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                        mutableState = this.$modelStatus$delegate;
                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                        if (it != null) {
                            mutableState.setValue("offline translator fail: " + it.getMessage());
                        }
                        this.$modelStatus$delegate.setValue("sab ready");
                        return Unit.INSTANCE;
                    case 6:
                        i = 0;
                        mutableState5 = (MutableState) this.L$2;
                        mutableState6 = (MutableState) this.L$1;
                        modelStore = (ModelStore) this.L$0;
                        ResultKt.throwOnFailure($result);
                        if (!Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6(mutableState5), TranslateLanguage.ENGLISH)) {
                            mainActivityKt$DubScreen$4$3$1$2$1$1$4$2 = new MainActivityKt$DubScreen$4$3$1$2$1$1$4$2(mutableState6, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 7;
                            if (modelStore.ensureOpusPair("mul-en", mainActivityKt$DubScreen$4$3$1$2$1$1$4$2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                        mutableState = this.$modelStatus$delegate;
                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                        if (it != null) {
                            mutableState.setValue("offline translator fail: " + it.getMessage());
                        }
                        this.$modelStatus$delegate.setValue("sab ready");
                        return Unit.INSTANCE;
                    case 7:
                        ResultKt.throwOnFailure($result);
                        objM7003constructorimpl = Result.m7003constructorimpl(Unit.INSTANCE);
                        mutableState = this.$modelStatus$delegate;
                        it = Result.m7006exceptionOrNullimpl(objM7003constructorimpl);
                        if (it != null) {
                            mutableState.setValue("offline translator fail: " + it.getMessage());
                        }
                        this.$modelStatus$delegate.setValue("sab ready");
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                e = th2;
            }
        } catch (Throwable th3) {
            Result.Companion companion20 = Result.INSTANCE;
            objM7003constructorimpl = Result.m7003constructorimpl(ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.MainActivityKt$DubScreen$4$3$1$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "p", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.MainActivityKt$DubScreen$4$3$1$2$1$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<String> $modelStatus$delegate;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MutableState<String> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$modelStatus$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$modelStatus$delegate, continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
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
                    this.$modelStatus$delegate.setValue("speech model " + p + "%");
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.MainActivityKt$DubScreen$4$3$1$2$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "p", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.MainActivityKt$DubScreen$4$3$1$2$1$1$2", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        final /* synthetic */ VoiceOption $male;
        final /* synthetic */ MutableState<String> $modelStatus$delegate;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(VoiceOption voiceOption, MutableState<String> mutableState, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$male = voiceOption;
            this.$modelStatus$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$male, this.$modelStatus$delegate, continuation);
            anonymousClass2.I$0 = ((Number) obj).intValue();
            return anonymousClass2;
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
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
                    this.$modelStatus$delegate.setValue("voice " + this.$male.getLabel() + StringUtils.SPACE + p + "%");
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.MainActivityKt$DubScreen$4$3$1$2$1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "p", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.MainActivityKt$DubScreen$4$3$1$2$1$1$3", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        final /* synthetic */ VoiceOption $female;
        final /* synthetic */ MutableState<String> $modelStatus$delegate;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(VoiceOption voiceOption, MutableState<String> mutableState, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$female = voiceOption;
            this.$modelStatus$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$female, this.$modelStatus$delegate, continuation);
            anonymousClass3.I$0 = ((Number) obj).intValue();
            return anonymousClass3;
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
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
                    this.$modelStatus$delegate.setValue("voice " + this.$female.getLabel() + StringUtils.SPACE + p + "%");
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
