package app.dubstudio;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class MainActivityKt$DubScreen$4$18 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Float> $background$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $femaleVoiceId$delegate;
    final /* synthetic */ MutableState<File> $picked$delegate;
    final /* synthetic */ MutableState<String> $sourceLang$delegate;
    final /* synthetic */ MutableState<Float> $speed$delegate;
    final /* synthetic */ State<DubState> $state$delegate;
    final /* synthetic */ MutableState<String> $voiceId$delegate;

    MainActivityKt$DubScreen$4$18(State<DubState> state, Context context, MutableState<File> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Float> mutableState5, MutableState<Float> mutableState6) {
        this.$state$delegate = state;
        this.$context = context;
        this.$picked$delegate = mutableState;
        this.$voiceId$delegate = mutableState2;
        this.$sourceLang$delegate = mutableState3;
        this.$femaleVoiceId$delegate = mutableState4;
        this.$speed$delegate = mutableState5;
        this.$background$delegate = mutableState6;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:31:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:32:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:47:0x0366  */
    /* JADX WARN: Code duplicated, block: B:51:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x0489  */
    /* JADX WARN: Code duplicated, block: B:69:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:75:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x051b  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public final void invoke(ColumnScope Card, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        boolean invalid$iv;
        Object value$iv;
        String it;
        Composer $composer2;
        Composer $composer3;
        boolean invalid$iv2;
        Object value$iv2;
        Object value$iv3;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C492@21106L2247:MainActivity.kt#f1r52y");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(966242449, $changed, -1, "app.dubstudio.DubScreen.<anonymous>.<anonymous> (MainActivity.kt:492)");
            }
            Modifier modifier$iv = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6664constructorimpl(16));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6664constructorimpl(8));
            final State<DubState> state = this.$state$delegate;
            final Context context = this.$context;
            final MutableState<File> mutableState = this.$picked$delegate;
            final MutableState<String> mutableState2 = this.$voiceId$delegate;
            final MutableState<String> mutableState3 = this.$sourceLang$delegate;
            final MutableState<String> mutableState4 = this.$femaleVoiceId$delegate;
            final MutableState<Float> mutableState5 = this.$speed$delegate;
            final MutableState<Float> mutableState6 = this.$background$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor2;
                $composer.createNode(function0);
            } else {
                function0 = constructor2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3676constructorimpl($composer);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1780852298, "C496@21280L388,505@21749L24,504@21689L167:MainActivity.kt#f1r52y");
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3676constructorimpl($composer);
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i4 = ((6 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u249_u24lambda_u240 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1410921518, "C499@21443L10,497@21346L205,502@21624L10,502@21576L70:MainActivity.kt#f1r52y");
                TextKt.m2716Text4IGK_g(MainActivityKt.DubScreen$lambda$0(state).getStage(), RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 65532);
                TextKt.m2716Text4IGK_g(MainActivityKt.DubScreen$lambda$0(state).getPercent() + "%", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(1466586782);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv = $composer.changed(state);
                Object it$iv = $composer.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$18$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(MainActivityKt$DubScreen$4$18.invoke$lambda$9$lambda$2$lambda$1(state));
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ProgressIndicatorKt.m2394LinearProgressIndicatorGJbTh5U((Function0) value$iv, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, $composer, 48, 124);
                it = MainActivityKt.DubScreen$lambda$0(state).getError();
                $composer.startReplaceGroup(1466591384);
                ComposerKt.sourceInformation($composer, "*509@21961L10,509@21920L62");
                if (it != null) {
                    TextKt.m2716Text4IGK_g("Error: " + it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1466596441);
                ComposerKt.sourceInformation($composer, "513@22166L634,512@22112L742");
                if (MainActivityKt.DubScreen$lambda$0(state).getError() != null || MainActivityKt.DubScreen$lambda$26(mutableState) == null || MainActivityKt.DubScreen$lambda$0(state).getRunning()) {
                    $composer2 = $composer;
                } else {
                    $composer.startReplaceGroup(1466600736);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv3 = $composer.changedInstance(context);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        $composer2 = $composer;
                        value$iv3 = new Function0() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$18$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$DubScreen$4$18.invoke$lambda$9$lambda$6$lambda$5(mutableState, context, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                    } else {
                        $composer2 = $composer;
                        value$iv3 = it$iv2;
                    }
                    $composer2.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv3, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6976getLambda6$app_debug(), $composer2, 805306368, 510);
                }
                $composer2.endReplaceGroup();
                $composer3 = $composer2;
                $composer3.startReplaceGroup(1466623932);
                ComposerKt.sourceInformation($composer3, "530@22996L272,529@22942L371");
                if (MainActivityKt.DubScreen$lambda$0(state).getRunning()) {
                    $composer3.startReplaceGroup(1466626934);
                    ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
                    invalid$iv2 = $composer3.changedInstance(context);
                    Object it$iv3 = $composer3.rememberedValue();
                    if (!invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function0() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$18$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$DubScreen$4$18.invoke$lambda$9$lambda$8$lambda$7(context);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv3;
                    }
                    $composer3.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv2, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6977getLambda7$app_debug(), $composer3, 805306368, 510);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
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
            measurePolicy$iv = measurePolicy$iv2;
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1780852298, "C496@21280L388,505@21749L24,504@21689L167:MainActivity.kt#f1r52y");
            Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv3 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor;
                $composer.createNode(function1);
            } else {
                function1 = constructor;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m3676constructorimpl($composer);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m3683setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i8 = ((6 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u249_u24lambda_u241 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1410921518, "C499@21443L10,497@21346L205,502@21624L10,502@21576L70:MainActivity.kt#f1r52y");
            TextKt.m2716Text4IGK_g(MainActivityKt.DubScreen$lambda$0(state).getStage(), RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 65532);
            TextKt.m2716Text4IGK_g(MainActivityKt.DubScreen$lambda$0(state).getPercent() + "%", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(1466586782);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            invalid$iv = $composer.changed(state);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new Function0() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$18$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(MainActivityKt$DubScreen$4$18.invoke$lambda$9$lambda$2$lambda$1(state));
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new Function0() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$18$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(MainActivityKt$DubScreen$4$18.invoke$lambda$9$lambda$2$lambda$1(state));
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            ProgressIndicatorKt.m2394LinearProgressIndicatorGJbTh5U((Function0) value$iv, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, $composer, 48, 124);
            it = MainActivityKt.DubScreen$lambda$0(state).getError();
            $composer.startReplaceGroup(1466591384);
            ComposerKt.sourceInformation($composer, "*509@21961L10,509@21920L62");
            if (it != null) {
                TextKt.m2716Text4IGK_g("Error: " + it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1466596441);
            ComposerKt.sourceInformation($composer, "513@22166L634,512@22112L742");
            if (MainActivityKt.DubScreen$lambda$0(state).getError() != null) {
                $composer2 = $composer;
            } else {
                $composer2 = $composer;
            }
            $composer2.endReplaceGroup();
            $composer3 = $composer2;
            $composer3.startReplaceGroup(1466623932);
            ComposerKt.sourceInformation($composer3, "530@22996L272,529@22942L371");
            if (MainActivityKt.DubScreen$lambda$0(state).getRunning()) {
                $composer3.startReplaceGroup(1466626934);
                ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
                invalid$iv2 = $composer3.changedInstance(context);
                Object it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv2) {
                    value$iv2 = new Function0() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$18$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$DubScreen$4$18.invoke$lambda$9$lambda$8$lambda$7(context);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = new Function0() { // from class: app.dubstudio.MainActivityKt$DubScreen$4$18$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$DubScreen$4$18.invoke$lambda$9$lambda$8$lambda$7(context);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                }
                $composer3.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv2, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6977getLambda7$app_debug(), $composer3, 805306368, 510);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
    public static final float invoke$lambda$9$lambda$2$lambda$1(State $state$delegate) {
        return MainActivityKt.DubScreen$lambda$0($state$delegate).getPercent() / 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$6$lambda$5(MutableState $picked$delegate, Context $context, MutableState $voiceId$delegate, MutableState $sourceLang$delegate, MutableState $femaleVoiceId$delegate, MutableState $speed$delegate, MutableState $background$delegate) {
        File file = MainActivityKt.DubScreen$lambda$26($picked$delegate);
        if (file != null) {
            DubService.INSTANCE.start($context, file, MainActivityKt.DubScreen$lambda$10($voiceId$delegate), MainActivityKt.DubScreen$lambda$6($sourceLang$delegate), MainActivityKt.DubScreen$lambda$14($femaleVoiceId$delegate), MainActivityKt.DubScreen$lambda$20($speed$delegate), MainActivityKt.DubScreen$lambda$23($background$delegate));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$7(Context $context) {
        $context.startService(new Intent($context, (Class<?>) DubService.class).setAction(DubService.ACTION_CANCEL));
        return Unit.INSTANCE;
    }
}
