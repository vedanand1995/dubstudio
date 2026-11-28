package app.dubstudio;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import app.dubstudio.pipeline.ModelManifest;
import app.dubstudio.pipeline.ModelStore;
import app.dubstudio.pipeline.VoiceOption;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class MainActivityKt$DubScreen$4$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $asrReady$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $femaleReady$delegate;
    final /* synthetic */ MutableState<String> $femaleVoiceId$delegate;
    final /* synthetic */ MutableState<Boolean> $maleReady$delegate;
    final /* synthetic */ ModelManifest $manifest;
    final /* synthetic */ MutableState<Boolean> $modelBusy$delegate;
    final /* synthetic */ MutableState<String> $modelStatus$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $sourceLang$delegate;
    final /* synthetic */ State<DubState> $state$delegate;
    final /* synthetic */ ModelStore $store;
    final /* synthetic */ MutableState<String> $translateReady$delegate;
    final /* synthetic */ MutableState<String> $voiceId$delegate;
    final /* synthetic */ List<VoiceOption> $voices;

    MainActivityKt$DubScreen$4$3(List<VoiceOption> list, CoroutineScope coroutineScope, ModelManifest modelManifest, ModelStore modelStore, Context context, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<Boolean> mutableState9, State<DubState> state) {
        this.$voices = list;
        this.$scope = coroutineScope;
        this.$manifest = modelManifest;
        this.$store = modelStore;
        this.$context = context;
        this.$asrReady$delegate = mutableState;
        this.$voiceId$delegate = mutableState2;
        this.$femaleVoiceId$delegate = mutableState3;
        this.$maleReady$delegate = mutableState4;
        this.$femaleReady$delegate = mutableState5;
        this.$sourceLang$delegate = mutableState6;
        this.$translateReady$delegate = mutableState7;
        this.$modelStatus$delegate = mutableState8;
        this.$modelBusy$delegate = mutableState9;
        this.$state$delegate = state;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Object element$iv;
        Object element$iv2;
        String label;
        String label2;
        String code;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C225@9253L4935:MainActivity.kt#f1r52y");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1787092057, $changed, -1, "app.dubstudio.DubScreen.<anonymous>.<anonymous> (MainActivity.kt:225)");
            }
            Modifier modifier$iv = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6664constructorimpl(16));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(6));
            final List<VoiceOption> list = this.$voices;
            final CoroutineScope coroutineScope = this.$scope;
            final ModelManifest modelManifest = this.$manifest;
            final ModelStore modelStore = this.$store;
            final Context context = this.$context;
            final MutableState<Boolean> mutableState = this.$asrReady$delegate;
            final MutableState<String> mutableState2 = this.$voiceId$delegate;
            final MutableState<String> mutableState3 = this.$femaleVoiceId$delegate;
            final MutableState<Boolean> mutableState4 = this.$maleReady$delegate;
            final MutableState<Boolean> mutableState5 = this.$femaleReady$delegate;
            final MutableState<String> mutableState6 = this.$sourceLang$delegate;
            final MutableState<String> mutableState7 = this.$translateReady$delegate;
            final MutableState<String> mutableState8 = this.$modelStatus$delegate;
            final MutableState<Boolean> mutableState9 = this.$modelBusy$delegate;
            State<DubState> state = this.$state$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3676constructorimpl($composer);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1792542398, "C229@9448L10,229@9411L59,230@9487L44,233@9700L63,234@9780L67,235@9864L107,242@10154L3417,305@13707L467,241@10116L4058:MainActivity.kt#f1r52y");
            TextKt.m2716Text4IGK_g("Models", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 6, 0, 65534);
            MainActivityKt.ModelRow("Speech (Whisper)", MainActivityKt.DubScreen$lambda$39(mutableState), null, $composer, 390);
            List<VoiceOption> $this$firstOrNull$iv = list;
            Iterator it = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                if (Intrinsics.areEqual(((VoiceOption) element$iv).getId(), MainActivityKt.DubScreen$lambda$10(mutableState2))) {
                    break;
                } else {
                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                }
            }
            VoiceOption maleVoice = (VoiceOption) element$iv;
            List<VoiceOption> $this$firstOrNull$iv3 = list;
            int $i$f$firstOrNull = 0;
            Iterator it2 = $this$firstOrNull$iv3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    element$iv2 = null;
                    break;
                }
                element$iv2 = it2.next();
                Iterable $this$firstOrNull$iv4 = $this$firstOrNull$iv3;
                int $i$f$firstOrNull2 = $i$f$firstOrNull;
                if (Intrinsics.areEqual(((VoiceOption) element$iv2).getId(), MainActivityKt.DubScreen$lambda$14(mutableState3))) {
                    break;
                }
                $this$firstOrNull$iv3 = $this$firstOrNull$iv4;
                $i$f$firstOrNull = $i$f$firstOrNull2;
            }
            VoiceOption femaleVoice = (VoiceOption) element$iv2;
            if (maleVoice == null || (label = maleVoice.getLabel()) == null) {
                label = "-";
            }
            MainActivityKt.ModelRow("Purush: " + label, MainActivityKt.DubScreen$lambda$42(mutableState4), null, $composer, 384);
            if (femaleVoice == null || (label2 = femaleVoice.getLabel()) == null) {
                label2 = "-";
            }
            MainActivityKt.ModelRow("Mahila: " + label2, MainActivityKt.DubScreen$lambda$45(mutableState5), null, $composer, 384);
            String strDubScreen$lambda$6 = MainActivityKt.DubScreen$lambda$6(mutableState6);
            if (maleVoice == null || (code = maleVoice.getCode()) == null) {
                code = "?";
            }
            MainActivityKt.ModelRow("Translate " + strDubScreen$lambda$6 + " -> " + code, Intrinsics.areEqual(MainActivityKt.DubScreen$lambda$48(mutableState7), "taiyaar"), MainActivityKt.DubScreen$lambda$48(mutableState7), $composer, 0);
            String it3 = MainActivityKt.DubScreen$lambda$35(mutableState8);
            $composer.startReplaceGroup(1466210950);
            ComposerKt.sourceInformation($composer, "*238@10059L10,238@10028L52");
            if (it3 != null) {
                TextKt.m2716Text4IGK_g(it3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
            }
            $composer.endReplaceGroup();
            boolean z = (MainActivityKt.DubScreen$lambda$32(mutableState9) || MainActivityKt.DubScreen$lambda$0(state).getRunning()) ? false : true;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer.startReplaceGroup(1466219135);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(modelManifest) | $composer.changedInstance(modelStore) | $composer.changedInstance(list) | $composer.changedInstance(context);
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$DubScreen$4$3.invoke$lambda$5$lambda$4$lambda$3(coroutineScope, mutableState9, mutableState8, modelManifest, modelStore, list, context, mutableState, mutableState2, mutableState4, mutableState3, mutableState5, mutableState6, mutableState7);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            r11.endReplaceGroup();
            ButtonKt.Button((Function0) value$iv, modifierFillMaxWidth$default, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-888005759, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$3$1$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation($composer2, "C:MainActivity.kt#f1r52y");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-888005759, $changed2, -1, "app.dubstudio.DubScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:306)");
                        }
                        if (MainActivityKt.DubScreen$lambda$32(mutableState9)) {
                            $composer2.startReplaceGroup(-1418461866);
                            ComposerKt.sourceInformation($composer2, "307@13770L161,311@13956L38,312@14019L30");
                            ProgressIndicatorKt.m2390CircularProgressIndicatorLxG7B9w(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6664constructorimpl(16)), 0L, Dp.m6664constructorimpl(2), 0L, 0, $composer2, 390, 26);
                            SpacerKt.Spacer(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6664constructorimpl(8)), $composer2, 6);
                            TextKt.m2716Text4IGK_g("Ready kar raha hoon...", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 6, 0, 131070);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1418139218);
                            ComposerKt.sourceInformation($composer2, "314@14103L31");
                            TextKt.m2716Text4IGK_g("Sab model download karo", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 6, 0, 131070);
                            $composer2.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3(CoroutineScope $scope, MutableState $modelBusy$delegate, MutableState $modelStatus$delegate, ModelManifest $manifest, ModelStore $store, List $voices, Context $context, MutableState $asrReady$delegate, MutableState $voiceId$delegate, MutableState $maleReady$delegate, MutableState $femaleVoiceId$delegate, MutableState $femaleReady$delegate, MutableState $sourceLang$delegate, MutableState $translateReady$delegate) {
        MainActivityKt.DubScreen$lambda$33($modelBusy$delegate, true);
        $modelStatus$delegate.setValue("sab ready kar raha hoon...");
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$DubScreen$4$3$1$2$1$1($manifest, $store, $voices, $context, $modelStatus$delegate, $asrReady$delegate, $voiceId$delegate, $maleReady$delegate, $femaleVoiceId$delegate, $femaleReady$delegate, $sourceLang$delegate, $translateReady$delegate, $modelBusy$delegate, null), 3, null);
        return Unit.INSTANCE;
    }
}
