package app.dubstudio;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import app.dubstudio.pipeline.VoiceOption;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\u001a\r\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a'\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0002\u0010\f\u001a\u001b\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001a\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u0017\u001a\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0012H\u0002\u001a\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0012H\u0002\" \u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020#X\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001X\u008a\u0084\u0002"}, d2 = {"SOURCE_LANGUAGES", "", "Lkotlin/Pair;", "", "DubScreen", "", "(Landroidx/compose/runtime/Composer;I)V", "ModelRow", "label", "ok", "", "note", "(Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/Composer;I)V", "DashboardScreen", "onClose", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "copyToCache", "Ljava/io/File;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playFile", "file", "shareFile", "app_debug", "state", "Lapp/dubstudio/DubState;", "sourceLang", "voiceId", "femaleVoiceId", "showLog", DubService.EXTRA_SPEED, "", "background", "picked", "preparing", "modelBusy", "modelStatus", "asrReady", "maleReady", "femaleReady", "translateReady", "logLines"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MainActivityKt {
    private static final List<Pair<String, String>> SOURCE_LANGUAGES = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(TranslateLanguage.ENGLISH, "English"), TuplesKt.to(TranslateLanguage.HINDI, "Hindi"), TuplesKt.to(TranslateLanguage.TAMIL, "Tamil"), TuplesKt.to(TranslateLanguage.TELUGU, "Telugu"), TuplesKt.to(TranslateLanguage.BENGALI, "Bengali"), TuplesKt.to(TranslateLanguage.GUJARATI, "Gujarati"), TuplesKt.to(TranslateLanguage.MARATHI, "Marathi"), TuplesKt.to(TranslateLanguage.KANNADA, "Kannada"), TuplesKt.to("ml", "Malayalam"), TuplesKt.to("pa", "Punjabi"), TuplesKt.to(TranslateLanguage.URDU, "Urdu")});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$115(Function0 function0, int i, Composer composer, int i2) {
        DashboardScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$62(int i, Composer composer, int i2) {
        DubScreen(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$94(int i, Composer composer, int i2) {
        DubScreen(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelRow$lambda$96(String str, boolean z, String str2, int i, Composer composer, int i2) {
        ModelRow(str, z, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v13 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void DubScreen(androidx.compose.runtime.Composer r148, final int r149) {
        /*
            Method dump skipped, instruction units count: 5857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: app.dubstudio.MainActivityKt.DubScreen(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DubState DubScreen$lambda$0(State<DubState> state) {
        Object thisObj$iv = state.getValue();
        return (DubState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DubScreen$lambda$6(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DubScreen$lambda$10(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DubScreen$lambda$14(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean DubScreen$lambda$17(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DubScreen$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float DubScreen$lambda$20(MutableState<Float> mutableState) {
        MutableState<Float> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float DubScreen$lambda$23(MutableState<Float> mutableState) {
        MutableState<Float> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().floatValue();
    }

    private static final void DubScreen$lambda$24(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File DubScreen$lambda$26(MutableState<File> mutableState) {
        MutableState<File> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DubScreen$lambda$29(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DubScreen$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DubScreen$lambda$32(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DubScreen$lambda$33(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DubScreen$lambda$35(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DubScreen$lambda$39(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DubScreen$lambda$40(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DubScreen$lambda$42(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DubScreen$lambda$43(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DubScreen$lambda$45(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DubScreen$lambda$46(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DubScreen$lambda$48(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$51$lambda$50(boolean it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$53$lambda$52(CoroutineScope $scope, Context $context, MutableState $preparing$delegate, MutableState $picked$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$DubScreen$picker$1$1$1($context, uri, $preparing$delegate, $picked$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> DubScreen$lambda$57(State<? extends List<String>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$61$lambda$60(MutableState $showLog$delegate) {
        DubScreen$lambda$18($showLog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$93$lambda$65$lambda$64$lambda$63(MutableState $showLog$delegate) {
        DubScreen$lambda$18($showLog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$93$lambda$69$lambda$68(final MutableState $sourceLang$delegate, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final List<Pair<String, String>> list = SOURCE_LANGUAGES;
        final Function1 contentType$iv = new Function1() { // from class: app.dubstudio.MainActivityKt$DubScreen$lambda$93$lambda$69$lambda$68$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((Pair<? extends String, ? extends String>) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Pair<? extends String, ? extends String> pair) {
                return null;
            }
        };
        LazyRow.items(list.size(), null, new Function1<Integer, Object>() { // from class: app.dubstudio.MainActivityKt$DubScreen$lambda$93$lambda$69$lambda$68$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(list.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$lambda$93$lambda$69$lambda$68$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object value$iv;
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int i = $dirty & 14;
                Pair pair = (Pair) list.get(it);
                $composer.startReplaceGroup(-1417796884);
                ComposerKt.sourceInformation($composer, "C*325@14512L21,326@14563L15,323@14419L178:MainActivity.kt#f1r52y");
                final String code = (String) pair.component1();
                final String label = (String) pair.component2();
                boolean zAreEqual = Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$6($sourceLang$delegate), code);
                $composer.startReplaceGroup(-1708300550);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                boolean invalid$iv = $composer.changed(code);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState = $sourceLang$delegate;
                    value$iv = (Function0) new Function0<Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$4$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableState.setValue(code);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ChipKt.FilterChip(zAreEqual, (Function0) value$iv, ComposableLambdaKt.rememberComposableLambda(-1798740588, true, new Function2<Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$4$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C326@14565L11:MainActivity.kt#f1r52y");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1798740588, $changed2, -1, "app.dubstudio.DubScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:326)");
                        }
                        TextKt.m2716Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), null, false, null, null, null, null, null, null, null, $composer, 384, 0, 4088);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$93$lambda$73$lambda$72(final List $maleVoices, final List $voices, final MutableState $voiceId$delegate, final MutableState $femaleVoiceId$delegate, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final Function1 contentType$iv = new Function1() { // from class: app.dubstudio.MainActivityKt$DubScreen$lambda$93$lambda$73$lambda$72$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((VoiceOption) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(VoiceOption voiceOption) {
                return null;
            }
        };
        LazyRow.items($maleVoices.size(), null, new Function1<Integer, Object>() { // from class: app.dubstudio.MainActivityKt$DubScreen$lambda$93$lambda$73$lambda$72$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke($maleVoices.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$lambda$93$lambda$73$lambda$72$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object value$iv;
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int $changed2 = $dirty & 14;
                final VoiceOption voice = (VoiceOption) $maleVoices.get(it);
                $composer.startReplaceGroup(-1417228933);
                ComposerKt.sourceInformation($composer, "C*339@15074L383,347@15487L21,337@14980L547:MainActivity.kt#f1r52y");
                boolean zAreEqual = Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$10($voiceId$delegate), voice.getId());
                $composer.startReplaceGroup(-1708282204);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                boolean invalid$iv = (((($changed2 & 112) ^ 48) > 32 && $composer.changed(voice)) || ($changed2 & 48) == 32) | $composer.changedInstance($voices);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    final List list = $voices;
                    final MutableState mutableState = $voiceId$delegate;
                    final MutableState mutableState2 = $femaleVoiceId$delegate;
                    value$iv = (Function0) new Function0<Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$5$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Object element$iv;
                            VoiceOption it2;
                            mutableState.setValue(voice.getId());
                            Iterable $this$firstOrNull$iv = list;
                            VoiceOption voiceOption = voice;
                            Iterator it3 = $this$firstOrNull$iv.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    element$iv = null;
                                    break;
                                } else {
                                    element$iv = it3.next();
                                    it2 = (VoiceOption) element$iv;
                                }
                            } while (!(Intrinsics.areEqual(it2.getGender(), "female") && Intrinsics.areEqual(it2.getCode(), voiceOption.getCode())));
                            VoiceOption sameLanguage = (VoiceOption) element$iv;
                            if (sameLanguage == null) {
                                return;
                            }
                            mutableState2.setValue(sameLanguage.getId());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ChipKt.FilterChip(zAreEqual, (Function0) value$iv, ComposableLambdaKt.rememberComposableLambda(-834065480, true, new Function2<Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$5$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed3) {
                        ComposerKt.sourceInformation($composer2, "C347@15489L17:MainActivity.kt#f1r52y");
                        if (($changed3 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-834065480, $changed3, -1, "app.dubstudio.DubScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:347)");
                        }
                        TextKt.m2716Text4IGK_g(voice.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), null, false, null, null, null, null, null, null, null, $composer, 384, 0, 4088);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$93$lambda$77$lambda$76(final List $femaleVoices, final MutableState $femaleVoiceId$delegate, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final Function1 contentType$iv = new Function1() { // from class: app.dubstudio.MainActivityKt$DubScreen$lambda$93$lambda$77$lambda$76$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((VoiceOption) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(VoiceOption voiceOption) {
                return null;
            }
        };
        LazyRow.items($femaleVoices.size(), null, new Function1<Integer, Object>() { // from class: app.dubstudio.MainActivityKt$DubScreen$lambda$93$lambda$77$lambda$76$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke($femaleVoices.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$lambda$93$lambda$77$lambda$76$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object value$iv;
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int $changed2 = $dirty & 14;
                final VoiceOption voice = (VoiceOption) $femaleVoices.get(it);
                $composer.startReplaceGroup(-1416235848);
                ComposerKt.sourceInformation($composer, "C*363@16092L28,364@16150L21,361@15992L198:MainActivity.kt#f1r52y");
                boolean zAreEqual = Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$14($femaleVoiceId$delegate), voice.getId());
                $composer.startReplaceGroup(-1708249983);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                boolean invalid$iv = ((($changed2 & 112) ^ 48) > 32 && $composer.changed(voice)) || ($changed2 & 48) == 32;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState = $femaleVoiceId$delegate;
                    value$iv = (Function0) new Function0<Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$6$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableState.setValue(voice.getId());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ChipKt.FilterChip(zAreEqual, (Function0) value$iv, ComposableLambdaKt.rememberComposableLambda(-598387305, true, new Function2<Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$6$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed3) {
                        ComposerKt.sourceInformation($composer2, "C364@16152L17:MainActivity.kt#f1r52y");
                        if (($changed3 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-598387305, $changed3, -1, "app.dubstudio.DubScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:364)");
                        }
                        TextKt.m2716Text4IGK_g(voice.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), null, false, null, null, null, null, null, null, null, $composer, 384, 0, 4088);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$93$lambda$79$lambda$78(MutableState $background$delegate, float it) {
        DubScreen$lambda$24($background$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$93$lambda$81$lambda$80(ManagedActivityResultLauncher $picker) {
        $picker.launch(new String[]{"video/*", "audio/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$93$lambda$86$lambda$85(List $voices, CoroutineScope $scope, MutableState $voiceId$delegate, MutableState $modelBusy$delegate, MutableState $modelStatus$delegate, Context $context, MutableState $sourceLang$delegate) {
        Object element$iv;
        String code;
        VoiceOption it;
        List $this$firstOrNull$iv = $voices;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (VoiceOption) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), DubScreen$lambda$10($voiceId$delegate)));
        VoiceOption voiceOption = (VoiceOption) element$iv;
        if (voiceOption == null || (code = voiceOption.getCode()) == null) {
            return Unit.INSTANCE;
        }
        DubScreen$lambda$33($modelBusy$delegate, true);
        $modelStatus$delegate.setValue("download ho raha hai...");
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$DubScreen$4$11$1$1($context, code, $sourceLang$delegate, $modelStatus$delegate, $modelBusy$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$93$lambda$89$lambda$88(ManagedActivityResultLauncher $permission, Context $context, MutableState $picked$delegate, MutableState $voiceId$delegate, MutableState $sourceLang$delegate, MutableState $femaleVoiceId$delegate, MutableState $speed$delegate, MutableState $background$delegate) {
        File file = DubScreen$lambda$26($picked$delegate);
        if (file == null) {
            return Unit.INSTANCE;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            $permission.launch("android.permission.POST_NOTIFICATIONS");
        }
        DubService.INSTANCE.start($context, file, DubScreen$lambda$10($voiceId$delegate), DubScreen$lambda$6($sourceLang$delegate), DubScreen$lambda$14($femaleVoiceId$delegate), DubScreen$lambda$20($speed$delegate), DubScreen$lambda$23($background$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DubScreen$lambda$93$lambda$91$lambda$90(JobRecord $savedJob, Context $context, MutableState $speed$delegate, MutableState $background$delegate) {
        File source = new File($savedJob.getSourcePath());
        if (source.exists()) {
            DubService.INSTANCE.start($context, source, $savedJob.getVoiceId(), $savedJob.getSourceLang(), $savedJob.getFemaleVoiceId(), DubScreen$lambda$20($speed$delegate), DubScreen$lambda$23($background$delegate));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelRow(final String label, boolean ok, String note, Composer $composer, final int $changed) {
        Composer $composer2;
        final String str;
        final boolean z;
        String str2;
        Composer $composer3 = $composer.startRestartGroup(-585906755);
        ComposerKt.sourceInformation($composer3, "C(ModelRow)P(!1,2)599@25757L453:MainActivity.kt#f1r52y");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(ok) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(note) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-585906755, $dirty2, -1, "app.dubstudio.ModelRow (MainActivity.kt:598)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3676constructorimpl($composer3);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$ModelRow_u24lambda_u2495 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1608743038, "C602@25895L10,600@25819L152,605@26014L10,605@25980L87,608@26173L10,606@26076L128:MainActivity.kt#f1r52y");
            TextKt.m2716Text4IGK_g(ok ? "OK" : "--", SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6664constructorimpl(28)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 48, 0, 65532);
            $composer2 = $composer3;
            TextKt.m2716Text4IGK_g(label, RowScope.weight$default($this$ModelRow_u24lambda_u2495, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, $dirty2 & 14, 0, 65532);
            str = note;
            if (str == null) {
                z = ok;
                str2 = z ? "installed" : "nahi hai";
            } else {
                z = ok;
                str2 = str;
            }
            TextKt.m2716Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            str = note;
            z = ok;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.ModelRow$lambda$96(label, z, str, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:102:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:106:0x0810  */
    /* JADX WARN: Code duplicated, block: B:110:0x081e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x086e  */
    /* JADX WARN: Code duplicated, block: B:118:0x087b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:124:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:128:0x08ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:52:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:53:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:56:0x030b  */
    /* JADX WARN: Code duplicated, block: B:59:0x031e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0321  */
    /* JADX WARN: Code duplicated, block: B:65:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:68:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x060a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x068b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0698 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0757  */
    /* JADX WARN: Code duplicated, block: B:94:0x0763  */
    /* JADX WARN: Code duplicated, block: B:95:0x0767  */
    /* JADX WARN: Code duplicated, block: B:98:0x0795  */
    private static final void DashboardScreen(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object value$iv;
        MainActivityKt$DashboardScreen$1$1 value$iv2;
        String str;
        MeasurePolicy measurePolicy$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv3;
        CompositionLocalMap localMap$iv$iv;
        String it;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean invalid$iv;
        Object value$iv3;
        int compositeKeyHash$iv$iv3;
        CompositionLocalMap localMap$iv$iv2;
        Function0<ComposeUiNode> constructor3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        CompositionLocalMap localMap$iv$iv3;
        boolean invalid$iv2;
        Object value$iv4;
        boolean invalid$iv3;
        Object value$iv5;
        boolean invalid$iv4;
        Object value$iv6;
        Composer $composer2 = $composer.startRestartGroup(1930788632);
        ComposerKt.sourceInformation($composer2, "C(DashboardScreen)619@26468L7,620@26509L29,621@26572L29,622@26616L67,623@26704L23,625@26763L91,625@26733L121,629@26860L4382:MainActivity.kt#f1r52y");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1930788632, $dirty2, -1, "app.dubstudio.DashboardScreen (MainActivity.kt:618)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(DubEngine.INSTANCE.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State logLines$delegate = FlowExtKt.collectAsStateWithLifecycle(DubLog.INSTANCE.getLines(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            int percent = DashboardScreen$lambda$97(state$delegate).getPercent();
            boolean running = DashboardScreen$lambda$97(state$delegate).getRunning();
            $composer2.startReplaceGroup(-738978353);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changed(percent) | $composer2.changed(running);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new JobStore(context).load();
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final JobRecord job = (JobRecord) value$iv;
            $composer2.endReplaceGroup();
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            Integer numValueOf = Integer.valueOf(DashboardScreen$lambda$98(logLines$delegate).size());
            $composer2.startReplaceGroup(-738973625);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changed(logLines$delegate) | $composer2.changed(listState);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new MainActivityKt$DashboardScreen$1$1(listState, logLines$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2, $composer2, 0);
            Modifier modifier$iv = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6664constructorimpl(16));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor4);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3676constructorimpl($composer2);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                int i2 = ((54 >> 6) & 112) | 6;
                ColumnScope $this$DashboardScreen_u24lambda_u24114 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -386858457, "C635@27027L221,640@27299L1163,640@27258L1204,670@28513L930,670@28472L971,696@29566L19,697@29628L10,697@29594L56,699@29660L1576:MainActivity.kt#f1r52y");
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3676constructorimpl($composer2);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    localMap$iv$iv = localMap$iv$iv4;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    localMap$iv$iv = localMap$iv$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i4 = ((6 >> 6) & 112) | 6;
                    RowScope $this$DashboardScreen_u24lambda_u24114_u24lambda_u24101 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 530861852, "C636@27116L10,636@27081L93,637@27187L51:MainActivity.kt#f1r52y");
                    TextKt.m2716Text4IGK_g("Live", RowScope.weight$default($this$DashboardScreen_u24lambda_u24114_u24lambda_u24101, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getHeadlineMedium(), $composer2, 6, 0, 65532);
                    String str2 = str;
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6967getLambda11$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1141094144, true, new MainActivityKt$DashboardScreen$2$2(state$delegate), $composer2, 54), $composer2, 196614, 30);
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-348019785, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DashboardScreen$2$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope Card, Composer $composer3, int $changed2) {
                            Function0<ComposeUiNode> function3;
                            String jobText;
                            Intrinsics.checkNotNullParameter(Card, "$this$Card");
                            ComposerKt.sourceInformation($composer3, "C671@28527L906:MainActivity.kt#f1r52y");
                            if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-348019785, $changed2, -1, "app.dubstudio.DashboardScreen.<anonymous>.<anonymous> (MainActivity.kt:671)");
                                }
                                Modifier modifier$iv3 = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6664constructorimpl(14));
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(4));
                                JobRecord jobRecord = job;
                                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                int $changed$iv$iv3 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    function3 = constructor5;
                                    $composer3.createNode(function3);
                                } else {
                                    function3 = constructor5;
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3676constructorimpl($composer3);
                                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash3);
                                }
                                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i6 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, 2091759964, "C675@28719L10,675@28685L56,682@29100L10,682@29064L57:MainActivity.kt#f1r52y");
                                TextKt.m2716Text4IGK_g("Job", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleSmall(), $composer3, 6, 0, 65534);
                                if (jobRecord == null) {
                                    jobText = "koi saved job nahi";
                                } else {
                                    jobText = "line " + jobRecord.getChunksDone() + "/" + jobRecord.getTotalChunks() + " | attempt " + jobRecord.getAttempts() + " | " + jobRecord.getStatus() + " | " + jobRecord.getSourceLang() + " -> " + jobRecord.getVoiceId();
                                }
                                TextKt.m2716Text4IGK_g(jobText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                                String it2 = jobRecord != null ? jobRecord.getLastError() : null;
                                $composer3.startReplaceGroup(-763793480);
                                ComposerKt.sourceInformation($composer3, "*684@29226L10,684@29180L67");
                                if (it2 != null) {
                                    TextKt.m2716Text4IGK_g("last error: " + it2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                                }
                                $composer3.endReplaceGroup();
                                String it3 = jobRecord != null ? jobRecord.getOutputPath() : null;
                                $composer3.startReplaceGroup(-763788831);
                                ComposerKt.sourceInformation($composer3, "*687@29380L10,687@29325L76");
                                if (it3 != null) {
                                    TextKt.m2716Text4IGK_g(StringsKt.substringAfterLast$default(it3, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                                }
                                $composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }, $composer2, 54), $composer2, 196614, 30);
                    it = DashboardScreen$lambda$97(state$delegate).getError();
                    $composer2.startReplaceGroup(1234520613);
                    ComposerKt.sourceInformation($composer2, "*693@29525L10,693@29484L62");
                    if (it != null) {
                        TextKt.m2716Text4IGK_g("Error: " + it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    DividerKt.m2095HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer2, 0, 7);
                    TextKt.m2716Text4IGK_g("Log", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleSmall(), $composer2, 6, 0, 65534);
                    Modifier modifier$iv3 = ColumnScope.weight$default($this$DashboardScreen_u24lambda_u24114, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function2 = constructor2;
                        $composer2.createNode(function2);
                    } else {
                        function2 = constructor2;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3676constructorimpl($composer2);
                    Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    }
                    Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i6 = ((0 >> 6) & 112) | 6;
                    RowScope $this$DashboardScreen_u24lambda_u24114_u24lambda_u24113 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 533511949, "C705@29877L290,700@29710L457,716@30239L987:MainActivity.kt#f1r52y");
                    Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$DashboardScreen_u24lambda_u24114_u24lambda_u24113, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    $composer2.startReplaceGroup(-814069812);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv = $composer2.changed(logLines$delegate);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function1() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$105$lambda$104(logLines$delegate, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    $composer2.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierFillMaxHeight$default, listState, null, false, null, null, null, false, (Function1) value$iv3, $composer2, 0, 252);
                    Modifier modifier$iv4 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6664constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, str2);
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv4 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor3);
                    } else {
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3676constructorimpl($composer2);
                    Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        localMap$iv$iv3 = localMap$iv$iv2;
                    } else {
                        localMap$iv$iv3 = localMap$iv$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i8 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093467506, "C720@30429L201,720@30404L244,724@30690L116,724@30665L160,735@31162L50:MainActivity.kt#f1r52y");
                        $composer2.startReplaceGroup(-763752590);
                        ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                        invalid$iv2 = $composer2.changedInstance(context);
                        value$iv4 = $composer2.rememberedValue();
                        if (!invalid$iv2 || value$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$107$lambda$106(context);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv4);
                        }
                        $composer2.endReplaceGroup();
                        ButtonKt.OutlinedButton((Function0) value$iv4, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6968getLambda12$app_debug(), $composer2, 805306368, 510);
                        $composer2.startReplaceGroup(-763744323);
                        ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                        invalid$iv3 = $composer2.changedInstance(context);
                        Object it$iv4 = $composer2.rememberedValue();
                        if (!invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv5 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$109$lambda$108(context);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv5);
                        } else {
                            value$iv5 = it$iv4;
                        }
                        $composer2.endReplaceGroup();
                        ButtonKt.OutlinedButton((Function0) value$iv5, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6969getLambda13$app_debug(), $composer2, 805306368, 510);
                        $composer2.startReplaceGroup(-763739272);
                        ComposerKt.sourceInformation($composer2, "729@30908L199,729@30883L244");
                        if (DashboardScreen$lambda$97(state$delegate).getRunning()) {
                            $composer2.startReplaceGroup(-763737264);
                            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                            invalid$iv4 = $composer2.changedInstance(context);
                            Object it$iv5 = $composer2.rememberedValue();
                            if (!invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                value$iv6 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110(context);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv6);
                            } else {
                                value$iv6 = it$iv5;
                            }
                            $composer2.endReplaceGroup();
                            ButtonKt.OutlinedButton((Function0) value$iv6, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6970getLambda14$app_debug(), $composer2, 805306368, 510);
                        }
                        $composer2.endReplaceGroup();
                        ButtonKt.OutlinedButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6971getLambda15$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                    Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i10 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093467506, "C720@30429L201,720@30404L244,724@30690L116,724@30665L160,735@31162L50:MainActivity.kt#f1r52y");
                    $composer2.startReplaceGroup(-763752590);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv2 = $composer2.changedInstance(context);
                    value$iv4 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    value$iv4 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$107$lambda$106(context);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv4, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6968getLambda12$app_debug(), $composer2, 805306368, 510);
                    $composer2.startReplaceGroup(-763744323);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv3 = $composer2.changedInstance(context);
                    Object it$iv6 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv5 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$109$lambda$108(context);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv5, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6969getLambda13$app_debug(), $composer2, 805306368, 510);
                    $composer2.startReplaceGroup(-763739272);
                    ComposerKt.sourceInformation($composer2, "729@30908L199,729@30883L244");
                    if (DashboardScreen$lambda$97(state$delegate).getRunning()) {
                        $composer2.startReplaceGroup(-763737264);
                        ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                        invalid$iv4 = $composer2.changedInstance(context);
                        Object it$iv7 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                        }
                        value$iv6 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110(context);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                        $composer2.endReplaceGroup();
                        ButtonKt.OutlinedButton((Function0) value$iv6, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6970getLambda14$app_debug(), $composer2, 805306368, 510);
                    }
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6971getLambda15$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i12 = ((6 >> 6) & 112) | 6;
                RowScope $this$DashboardScreen_u24lambda_u24114_u24lambda_u24102 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 530861852, "C636@27116L10,636@27081L93,637@27187L51:MainActivity.kt#f1r52y");
                TextKt.m2716Text4IGK_g("Live", RowScope.weight$default($this$DashboardScreen_u24lambda_u24114_u24lambda_u24102, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getHeadlineMedium(), $composer2, 6, 0, 65532);
                String str3 = str;
                ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6967getLambda11$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1141094144, true, new MainActivityKt$DashboardScreen$2$2(state$delegate), $composer2, 54), $composer2, 196614, 30);
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-348019785, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DashboardScreen$2$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope Card, Composer $composer3, int $changed2) {
                        Function0<ComposeUiNode> function3;
                        String jobText;
                        Intrinsics.checkNotNullParameter(Card, "$this$Card");
                        ComposerKt.sourceInformation($composer3, "C671@28527L906:MainActivity.kt#f1r52y");
                        if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-348019785, $changed2, -1, "app.dubstudio.DashboardScreen.<anonymous>.<anonymous> (MainActivity.kt:671)");
                            }
                            Modifier modifier$iv5 = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6664constructorimpl(14));
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(4));
                            JobRecord jobRecord = job;
                            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv5 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor5;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor5;
                                $composer3.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3676constructorimpl($composer3);
                            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                            }
                            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                            int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            int i14 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2091759964, "C675@28719L10,675@28685L56,682@29100L10,682@29064L57:MainActivity.kt#f1r52y");
                            TextKt.m2716Text4IGK_g("Job", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleSmall(), $composer3, 6, 0, 65534);
                            if (jobRecord == null) {
                                jobText = "koi saved job nahi";
                            } else {
                                jobText = "line " + jobRecord.getChunksDone() + "/" + jobRecord.getTotalChunks() + " | attempt " + jobRecord.getAttempts() + " | " + jobRecord.getStatus() + " | " + jobRecord.getSourceLang() + " -> " + jobRecord.getVoiceId();
                            }
                            TextKt.m2716Text4IGK_g(jobText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                            String it2 = jobRecord != null ? jobRecord.getLastError() : null;
                            $composer3.startReplaceGroup(-763793480);
                            ComposerKt.sourceInformation($composer3, "*684@29226L10,684@29180L67");
                            if (it2 != null) {
                                TextKt.m2716Text4IGK_g("last error: " + it2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                            }
                            $composer3.endReplaceGroup();
                            String it3 = jobRecord != null ? jobRecord.getOutputPath() : null;
                            $composer3.startReplaceGroup(-763788831);
                            ComposerKt.sourceInformation($composer3, "*687@29380L10,687@29325L76");
                            if (it3 != null) {
                                TextKt.m2716Text4IGK_g(StringsKt.substringAfterLast$default(it3, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, 196614, 30);
                it = DashboardScreen$lambda$97(state$delegate).getError();
                $composer2.startReplaceGroup(1234520613);
                ComposerKt.sourceInformation($composer2, "*693@29525L10,693@29484L62");
                if (it != null) {
                    TextKt.m2716Text4IGK_g("Error: " + it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                DividerKt.m2095HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer2, 0, 7);
                TextKt.m2716Text4IGK_g("Log", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleSmall(), $composer2, 6, 0, 65534);
                Modifier modifier$iv5 = ColumnScope.weight$default($this$DashboardScreen_u24lambda_u24114, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv5 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor2;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3676constructorimpl($composer2);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i14 = ((0 >> 6) & 112) | 6;
                RowScope $this$DashboardScreen_u24lambda_u24114_u24lambda_u24114 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 533511949, "C705@29877L290,700@29710L457,716@30239L987:MainActivity.kt#f1r52y");
                Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$DashboardScreen_u24lambda_u24114_u24lambda_u24114, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                $composer2.startReplaceGroup(-814069812);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv = $composer2.changed(logLines$delegate);
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv) {
                }
                value$iv3 = new Function1() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$105$lambda$104(logLines$delegate, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                $composer2.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxHeight$default2, listState, null, false, null, null, null, false, (Function1) value$iv3, $composer2, 0, 252);
                Modifier modifier$iv6 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6664constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null);
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, str3);
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv6 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor3);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3676constructorimpl($composer2);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i16 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093467506, "C720@30429L201,720@30404L244,724@30690L116,724@30665L160,735@31162L50:MainActivity.kt#f1r52y");
                    $composer2.startReplaceGroup(-763752590);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv2 = $composer2.changedInstance(context);
                    value$iv4 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    value$iv4 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$107$lambda$106(context);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv4, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6968getLambda12$app_debug(), $composer2, 805306368, 510);
                    $composer2.startReplaceGroup(-763744323);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv3 = $composer2.changedInstance(context);
                    Object it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv5 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$109$lambda$108(context);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv5, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6969getLambda13$app_debug(), $composer2, 805306368, 510);
                    $composer2.startReplaceGroup(-763739272);
                    ComposerKt.sourceInformation($composer2, "729@30908L199,729@30883L244");
                    if (DashboardScreen$lambda$97(state$delegate).getRunning()) {
                        $composer2.startReplaceGroup(-763737264);
                        ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                        invalid$iv4 = $composer2.changedInstance(context);
                        Object it$iv10 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                        }
                        value$iv6 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110(context);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                        $composer2.endReplaceGroup();
                        ButtonKt.OutlinedButton((Function0) value$iv6, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6970getLambda14$app_debug(), $composer2, 805306368, 510);
                    }
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6971getLambda15$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    localMap$iv$iv3 = localMap$iv$iv2;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash6);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i18 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093467506, "C720@30429L201,720@30404L244,724@30690L116,724@30665L160,735@31162L50:MainActivity.kt#f1r52y");
                $composer2.startReplaceGroup(-763752590);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv2 = $composer2.changedInstance(context);
                value$iv4 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                }
                value$iv4 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$107$lambda$106(context);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv4, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6968getLambda12$app_debug(), $composer2, 805306368, 510);
                $composer2.startReplaceGroup(-763744323);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv3 = $composer2.changedInstance(context);
                Object it$iv11 = $composer2.rememberedValue();
                if (invalid$iv3) {
                }
                value$iv5 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$109$lambda$108(context);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv5, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6969getLambda13$app_debug(), $composer2, 805306368, 510);
                $composer2.startReplaceGroup(-763739272);
                ComposerKt.sourceInformation($composer2, "729@30908L199,729@30883L244");
                if (DashboardScreen$lambda$97(state$delegate).getRunning()) {
                    $composer2.startReplaceGroup(-763737264);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv4 = $composer2.changedInstance(context);
                    Object it$iv12 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                    }
                    value$iv6 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110(context);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv6, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6970getLambda14$app_debug(), $composer2, 805306368, 510);
                }
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6971getLambda15$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i20 = ((54 >> 6) & 112) | 6;
            ColumnScope $this$DashboardScreen_u24lambda_u24115 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -386858457, "C635@27027L221,640@27299L1163,640@27258L1204,670@28513L930,670@28472L971,696@29566L19,697@29628L10,697@29594L56,699@29660L1576:MainActivity.kt#f1r52y");
            Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getTop();
            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv7 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m3676constructorimpl($composer2);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv3 = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i110 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i111 = ((6 >> 6) & 112) | 6;
                RowScope $this$DashboardScreen_u24lambda_u24114_u24lambda_u24103 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 530861852, "C636@27116L10,636@27081L93,637@27187L51:MainActivity.kt#f1r52y");
                TextKt.m2716Text4IGK_g("Live", RowScope.weight$default($this$DashboardScreen_u24lambda_u24114_u24lambda_u24103, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getHeadlineMedium(), $composer2, 6, 0, 65532);
                String str4 = str;
                ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6967getLambda11$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1141094144, true, new MainActivityKt$DashboardScreen$2$2(state$delegate), $composer2, 54), $composer2, 196614, 30);
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-348019785, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DashboardScreen$2$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope Card, Composer $composer3, int $changed2) {
                        Function0<ComposeUiNode> function3;
                        String jobText;
                        Intrinsics.checkNotNullParameter(Card, "$this$Card");
                        ComposerKt.sourceInformation($composer3, "C671@28527L906:MainActivity.kt#f1r52y");
                        if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-348019785, $changed2, -1, "app.dubstudio.DashboardScreen.<anonymous>.<anonymous> (MainActivity.kt:671)");
                            }
                            Modifier modifier$iv8 = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6664constructorimpl(14));
                            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(4));
                            JobRecord jobRecord = job;
                            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv8 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                            CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor5;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor5;
                                $composer3.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3676constructorimpl($composer3);
                            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash8);
                            }
                            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                            int i112 = ($changed$iv$iv$iv8 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                            int i113 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2091759964, "C675@28719L10,675@28685L56,682@29100L10,682@29064L57:MainActivity.kt#f1r52y");
                            TextKt.m2716Text4IGK_g("Job", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleSmall(), $composer3, 6, 0, 65534);
                            if (jobRecord == null) {
                                jobText = "koi saved job nahi";
                            } else {
                                jobText = "line " + jobRecord.getChunksDone() + "/" + jobRecord.getTotalChunks() + " | attempt " + jobRecord.getAttempts() + " | " + jobRecord.getStatus() + " | " + jobRecord.getSourceLang() + " -> " + jobRecord.getVoiceId();
                            }
                            TextKt.m2716Text4IGK_g(jobText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                            String it2 = jobRecord != null ? jobRecord.getLastError() : null;
                            $composer3.startReplaceGroup(-763793480);
                            ComposerKt.sourceInformation($composer3, "*684@29226L10,684@29180L67");
                            if (it2 != null) {
                                TextKt.m2716Text4IGK_g("last error: " + it2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                            }
                            $composer3.endReplaceGroup();
                            String it3 = jobRecord != null ? jobRecord.getOutputPath() : null;
                            $composer3.startReplaceGroup(-763788831);
                            ComposerKt.sourceInformation($composer3, "*687@29380L10,687@29325L76");
                            if (it3 != null) {
                                TextKt.m2716Text4IGK_g(StringsKt.substringAfterLast$default(it3, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, 196614, 30);
                it = DashboardScreen$lambda$97(state$delegate).getError();
                $composer2.startReplaceGroup(1234520613);
                ComposerKt.sourceInformation($composer2, "*693@29525L10,693@29484L62");
                if (it != null) {
                    TextKt.m2716Text4IGK_g("Error: " + it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                DividerKt.m2095HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer2, 0, 7);
                TextKt.m2716Text4IGK_g("Log", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleSmall(), $composer2, 6, 0, 65534);
                Modifier modifier$iv8 = ColumnScope.weight$default($this$DashboardScreen_u24lambda_u24115, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv8 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor2;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3676constructorimpl($composer2);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i112 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i113 = ((0 >> 6) & 112) | 6;
                RowScope $this$DashboardScreen_u24lambda_u24114_u24lambda_u24115 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 533511949, "C705@29877L290,700@29710L457,716@30239L987:MainActivity.kt#f1r52y");
                Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$DashboardScreen_u24lambda_u24114_u24lambda_u24115, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                $composer2.startReplaceGroup(-814069812);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv = $composer2.changed(logLines$delegate);
                Object it$iv13 = $composer2.rememberedValue();
                if (invalid$iv) {
                }
                value$iv3 = new Function1() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$105$lambda$104(logLines$delegate, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                $composer2.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxHeight$default3, listState, null, false, null, null, null, false, (Function1) value$iv3, $composer2, 0, 252);
                Modifier modifier$iv9 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6664constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, str4);
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv9 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor3);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3676constructorimpl($composer2);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i114 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    int i115 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093467506, "C720@30429L201,720@30404L244,724@30690L116,724@30665L160,735@31162L50:MainActivity.kt#f1r52y");
                    $composer2.startReplaceGroup(-763752590);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv2 = $composer2.changedInstance(context);
                    value$iv4 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    value$iv4 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$107$lambda$106(context);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv4, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6968getLambda12$app_debug(), $composer2, 805306368, 510);
                    $composer2.startReplaceGroup(-763744323);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv3 = $composer2.changedInstance(context);
                    Object it$iv14 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv5 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$109$lambda$108(context);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv5, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6969getLambda13$app_debug(), $composer2, 805306368, 510);
                    $composer2.startReplaceGroup(-763739272);
                    ComposerKt.sourceInformation($composer2, "729@30908L199,729@30883L244");
                    if (DashboardScreen$lambda$97(state$delegate).getRunning()) {
                        $composer2.startReplaceGroup(-763737264);
                        ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                        invalid$iv4 = $composer2.changedInstance(context);
                        Object it$iv15 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                        }
                        value$iv6 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110(context);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                        $composer2.endReplaceGroup();
                        ButtonKt.OutlinedButton((Function0) value$iv6, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6970getLambda14$app_debug(), $composer2, 805306368, 510);
                    }
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6971getLambda15$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    localMap$iv$iv3 = localMap$iv$iv2;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i116 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i117 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093467506, "C720@30429L201,720@30404L244,724@30690L116,724@30665L160,735@31162L50:MainActivity.kt#f1r52y");
                $composer2.startReplaceGroup(-763752590);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv2 = $composer2.changedInstance(context);
                value$iv4 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                }
                value$iv4 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$107$lambda$106(context);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv4, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6968getLambda12$app_debug(), $composer2, 805306368, 510);
                $composer2.startReplaceGroup(-763744323);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv3 = $composer2.changedInstance(context);
                Object it$iv16 = $composer2.rememberedValue();
                if (invalid$iv3) {
                }
                value$iv5 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$109$lambda$108(context);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv5, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6969getLambda13$app_debug(), $composer2, 805306368, 510);
                $composer2.startReplaceGroup(-763739272);
                ComposerKt.sourceInformation($composer2, "729@30908L199,729@30883L244");
                if (DashboardScreen$lambda$97(state$delegate).getRunning()) {
                    $composer2.startReplaceGroup(-763737264);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv4 = $composer2.changedInstance(context);
                    Object it$iv17 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                    }
                    value$iv6 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110(context);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv6, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6970getLambda14$app_debug(), $composer2, 805306368, 510);
                }
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6971getLambda15$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv3 = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv4;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash7);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i118 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i119 = ((6 >> 6) & 112) | 6;
            RowScope $this$DashboardScreen_u24lambda_u24114_u24lambda_u24104 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 530861852, "C636@27116L10,636@27081L93,637@27187L51:MainActivity.kt#f1r52y");
            TextKt.m2716Text4IGK_g("Live", RowScope.weight$default($this$DashboardScreen_u24lambda_u24114_u24lambda_u24104, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getHeadlineMedium(), $composer2, 6, 0, 65532);
            String str5 = str;
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6967getLambda11$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1141094144, true, new MainActivityKt$DashboardScreen$2$2(state$delegate), $composer2, 54), $composer2, 196614, 30);
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-348019785, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DashboardScreen$2$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope Card, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function3;
                    String jobText;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation($composer3, "C671@28527L906:MainActivity.kt#f1r52y");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-348019785, $changed2, -1, "app.dubstudio.DashboardScreen.<anonymous>.<anonymous> (MainActivity.kt:671)");
                        }
                        Modifier modifier$iv10 = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6664constructorimpl(14));
                        Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(4));
                        JobRecord jobRecord = job;
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv10 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor5;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor5;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3676constructorimpl($composer3);
                        Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash10);
                        }
                        Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1110 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                        int i1111 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2091759964, "C675@28719L10,675@28685L56,682@29100L10,682@29064L57:MainActivity.kt#f1r52y");
                        TextKt.m2716Text4IGK_g("Job", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleSmall(), $composer3, 6, 0, 65534);
                        if (jobRecord == null) {
                            jobText = "koi saved job nahi";
                        } else {
                            jobText = "line " + jobRecord.getChunksDone() + "/" + jobRecord.getTotalChunks() + " | attempt " + jobRecord.getAttempts() + " | " + jobRecord.getStatus() + " | " + jobRecord.getSourceLang() + " -> " + jobRecord.getVoiceId();
                        }
                        TextKt.m2716Text4IGK_g(jobText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                        String it2 = jobRecord != null ? jobRecord.getLastError() : null;
                        $composer3.startReplaceGroup(-763793480);
                        ComposerKt.sourceInformation($composer3, "*684@29226L10,684@29180L67");
                        if (it2 != null) {
                            TextKt.m2716Text4IGK_g("last error: " + it2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                        }
                        $composer3.endReplaceGroup();
                        String it3 = jobRecord != null ? jobRecord.getOutputPath() : null;
                        $composer3.startReplaceGroup(-763788831);
                        ComposerKt.sourceInformation($composer3, "*687@29380L10,687@29325L76");
                        if (it3 != null) {
                            TextKt.m2716Text4IGK_g(StringsKt.substringAfterLast$default(it3, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 196614, 30);
            it = DashboardScreen$lambda$97(state$delegate).getError();
            $composer2.startReplaceGroup(1234520613);
            ComposerKt.sourceInformation($composer2, "*693@29525L10,693@29484L62");
            if (it != null) {
                TextKt.m2716Text4IGK_g("Error: " + it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
                Unit unit7 = Unit.INSTANCE;
                Unit unit8 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            DividerKt.m2095HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer2, 0, 7);
            TextKt.m2716Text4IGK_g("Log", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleSmall(), $composer2, 6, 0, 65534);
            Modifier modifier$iv10 = ColumnScope.weight$default($this$DashboardScreen_u24lambda_u24115, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv10 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor2;
                $composer2.createNode(function2);
            } else {
                function2 = constructor2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3676constructorimpl($composer2);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
            int i1110 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i1111 = ((0 >> 6) & 112) | 6;
            RowScope $this$DashboardScreen_u24lambda_u24114_u24lambda_u24116 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 533511949, "C705@29877L290,700@29710L457,716@30239L987:MainActivity.kt#f1r52y");
            Modifier modifierFillMaxHeight$default4 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$DashboardScreen_u24lambda_u24114_u24lambda_u24116, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
            $composer2.startReplaceGroup(-814069812);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            invalid$iv = $composer2.changed(logLines$delegate);
            Object it$iv18 = $composer2.rememberedValue();
            if (invalid$iv) {
            }
            value$iv3 = new Function1() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$105$lambda$104(logLines$delegate, (LazyListScope) obj);
                }
            };
            $composer2.updateRememberedValue(value$iv3);
            $composer2.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxHeight$default4, listState, null, false, null, null, null, false, (Function1) value$iv3, $composer2, 0, 252);
            Modifier modifier$iv11 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6664constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null);
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, str5);
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv11 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor3);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3676constructorimpl($composer2);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                localMap$iv$iv3 = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                int i1112 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i1113 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093467506, "C720@30429L201,720@30404L244,724@30690L116,724@30665L160,735@31162L50:MainActivity.kt#f1r52y");
                $composer2.startReplaceGroup(-763752590);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv2 = $composer2.changedInstance(context);
                value$iv4 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                }
                value$iv4 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$107$lambda$106(context);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv4, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6968getLambda12$app_debug(), $composer2, 805306368, 510);
                $composer2.startReplaceGroup(-763744323);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv3 = $composer2.changedInstance(context);
                Object it$iv19 = $composer2.rememberedValue();
                if (invalid$iv3) {
                }
                value$iv5 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$109$lambda$108(context);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv5, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6969getLambda13$app_debug(), $composer2, 805306368, 510);
                $composer2.startReplaceGroup(-763739272);
                ComposerKt.sourceInformation($composer2, "729@30908L199,729@30883L244");
                if (DashboardScreen$lambda$97(state$delegate).getRunning()) {
                    $composer2.startReplaceGroup(-763737264);
                    ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv4 = $composer2.changedInstance(context);
                    Object it$iv110 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                    }
                    value$iv6 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110(context);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv6, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6970getLambda14$app_debug(), $composer2, 805306368, 510);
                }
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6971getLambda15$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv3 = localMap$iv$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
            int i1114 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            int i1115 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093467506, "C720@30429L201,720@30404L244,724@30690L116,724@30665L160,735@31162L50:MainActivity.kt#f1r52y");
            $composer2.startReplaceGroup(-763752590);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            invalid$iv2 = $composer2.changedInstance(context);
            value$iv4 = $composer2.rememberedValue();
            if (!invalid$iv2) {
            }
            value$iv4 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$107$lambda$106(context);
                }
            };
            $composer2.updateRememberedValue(value$iv4);
            $composer2.endReplaceGroup();
            ButtonKt.OutlinedButton((Function0) value$iv4, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6968getLambda12$app_debug(), $composer2, 805306368, 510);
            $composer2.startReplaceGroup(-763744323);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            invalid$iv3 = $composer2.changedInstance(context);
            Object it$iv111 = $composer2.rememberedValue();
            if (invalid$iv3) {
            }
            value$iv5 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$109$lambda$108(context);
                }
            };
            $composer2.updateRememberedValue(value$iv5);
            $composer2.endReplaceGroup();
            ButtonKt.OutlinedButton((Function0) value$iv5, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6969getLambda13$app_debug(), $composer2, 805306368, 510);
            $composer2.startReplaceGroup(-763739272);
            ComposerKt.sourceInformation($composer2, "729@30908L199,729@30883L244");
            if (DashboardScreen$lambda$97(state$delegate).getRunning()) {
                $composer2.startReplaceGroup(-763737264);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv4 = $composer2.changedInstance(context);
                Object it$iv112 = $composer2.rememberedValue();
                if (invalid$iv4) {
                }
                value$iv6 = new Function0() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110(context);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                $composer2.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv6, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6970getLambda14$app_debug(), $composer2, 805306368, 510);
            }
            $composer2.endReplaceGroup();
            ButtonKt.OutlinedButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6971getLambda15$app_debug(), $composer2, ($dirty2 & 14) | 805306368, 510);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: app.dubstudio.MainActivityKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.DashboardScreen$lambda$115(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DubState DashboardScreen$lambda$97(State<DubState> state) {
        Object thisObj$iv = state.getValue();
        return (DubState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> DashboardScreen$lambda$98(State<? extends List<String>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$114$lambda$113$lambda$105$lambda$104(State $logLines$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<String> listDashboardScreen$lambda$98 = DashboardScreen$lambda$98($logLines$delegate);
        LazyColumn.items(listDashboardScreen$lambda$98.size(), null, new Function1<Integer, Object>() { // from class: app.dubstudio.MainActivityKt$DashboardScreen$lambda$114$lambda$113$lambda$105$lambda$104$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                listDashboardScreen$lambda$98.get(index);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DashboardScreen$lambda$114$lambda$113$lambda$105$lambda$104$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C188@8866L26:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1091073711, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                String line = (String) listDashboardScreen$lambda$98.get(it);
                $composer.startReplaceGroup(1778433476);
                ComposerKt.sourceInformation($composer, "C*709@30033L10,707@29951L184:MainActivity.kt#f1r52y");
                TextKt.m2716Text4IGK_g(line, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, ((($dirty & 14) | ($dirty & 112)) >> 6) & 14, 0, 65470);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$107$lambda$106(Context $context) {
        ClipboardManager clip = (ClipboardManager) $context.getSystemService(ClipboardManager.class);
        if (clip != null) {
            clip.setPrimaryClip(ClipData.newPlainText("DubStudio log", DubLog.INSTANCE.dump()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$109$lambda$108(Context $context) {
        File file = DubLog.INSTANCE.file($context);
        shareFile($context, file);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DashboardScreen$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110(Context $context) {
        $context.startService(new Intent($context, (Class<?>) DubService.class).setAction(DubService.ACTION_CANCEL));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: app.dubstudio.MainActivityKt$copyToCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.MainActivityKt$copyToCache$2", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Uri uri, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    File out = new File(this.$context.getCacheDir(), "input-" + System.currentTimeMillis() + ".bin");
                    InputStream input = this.$context.getContentResolver().openInputStream(this.$uri);
                    if (input == null) {
                        throw new IllegalStateException("File padhi nahi ja saki");
                    }
                    InputStream inputStream = input;
                    try {
                        InputStream source = inputStream;
                        FileOutputStream fileOutputStream = new FileOutputStream(out);
                        try {
                            FileOutputStream target = fileOutputStream;
                            ByteStreamsKt.copyTo$default(source, target, 0, 2, null);
                            CloseableKt.closeFinally(fileOutputStream, null);
                            CloseableKt.closeFinally(inputStream, null);
                            return out;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(inputStream, th3);
                            throw th4;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object copyToCache(Context context, Uri uri, Continuation<? super File> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, uri, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playFile(File file) {
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaPlayer $this$playFile_u24lambda_u24117_u24lambda_u24116 = new MediaPlayer();
            $this$playFile_u24lambda_u24117_u24lambda_u24116.setDataSource(file.getAbsolutePath());
            $this$playFile_u24lambda_u24117_u24lambda_u24116.prepare();
            $this$playFile_u24lambda_u24117_u24lambda_u24116.start();
            Result.m7003constructorimpl($this$playFile_u24lambda_u24117_u24lambda_u24116);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shareFile(Context context, File file) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".files", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("audio/wav");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.addFlags(1);
            context.startActivity(Intent.createChooser(intent, "Dub share karo"));
            Result.m7003constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
    }
}
