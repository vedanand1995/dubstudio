package app.dubstudio.pipeline;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import app.dubstudio.DubService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DubPipeline.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012*\b\u0002\u0010\u0011\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012\u0012(\u0010\u0015\u001a$\b\u0001\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001aJb\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0.2\u0006\u0010/\u001a\u00020\nH\u0002J\u0018\u00100\u001a\u00020\u00142\u0006\u0010(\u001a\u00020 2\u0006\u00101\u001a\u00020\rH\u0002J \u00102\u001a\u00020\u00142\u0006\u0010(\u001a\u00020 2\u0006\u00101\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rH\u0002J \u00103\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 2\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\rH\u0002J\u0016\u00106\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u00107R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0011\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R2\u0010\u0015\u001a$\b\u0001\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018¨\u00068"}, d2 = {"Lapp/dubstudio/pipeline/DubPipeline;", "", "context", "Landroid/content/Context;", DubService.EXTRA_SOURCE, "Ljava/io/File;", DubService.EXTRA_VOICE, "Lapp/dubstudio/pipeline/VoiceOption;", "femaleVoice", "sourceLang", "", "output", "startChunk", "", DubService.EXTRA_SPEED, "", "background", "onChunkDone", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "<init>", "(Landroid/content/Context;Ljava/io/File;Lapp/dubstudio/pipeline/VoiceOption;Lapp/dubstudio/pipeline/VoiceOption;Ljava/lang/String;Ljava/io/File;IFFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function3;", "run", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processChunk", "", "index", "totalChunks", "samples", "", "asr", "Lapp/dubstudio/pipeline/SpeechToText;", "translator", "Lapp/dubstudio/pipeline/Translator;", "ttsFor", "Lkotlin/Function1;", "Lapp/dubstudio/pipeline/TextToSpeech;", "buffer", "chunkFrames", "fadeFrames", "(II[FLapp/dubstudio/pipeline/SpeechToText;Lapp/dubstudio/pipeline/Translator;Lkotlin/jvm/functions/Function1;[FIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "looksFemale", "splitSentences", "", "text", "normalise", "frames", "applyFades", "resampleTo", "from", "to", "prepareWithRetry", "(Lapp/dubstudio/pipeline/Translator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DubPipeline {
    public static final int $stable = 8;
    private final float background;
    private final Context context;
    private final VoiceOption femaleVoice;
    private final Function3<Integer, Integer, Continuation<? super Unit>, Object> onChunkDone;
    private final Function3<String, Integer, Continuation<? super Unit>, Object> onProgress;
    private final File output;
    private final File source;
    private final String sourceLang;
    private final float speed;
    private final int startChunk;
    private final VoiceOption voice;

    /* JADX INFO: renamed from: app.dubstudio.pipeline.DubPipeline$prepareWithRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DubPipeline.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.DubPipeline", f = "DubPipeline.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {354, 360}, m = "prepareWithRetry", n = {"translator", "lastError", "heartbeat", "attempt", "translator", "lastError", "heartbeat"}, s = {"L$0", "L$1", "L$2", "I$2", "L$0", "L$1", "L$2"})
    static final class C06701 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C06701(Continuation<? super C06701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DubPipeline.this.prepareWithRetry(null, this);
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.DubPipeline$processChunk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DubPipeline.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.DubPipeline", f = "DubPipeline.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {198, 206, 225}, m = "processChunk", n = {"this", "samples", "translator", "ttsFor", "buffer", "label", "chunkFrames", "fadeFrames", "t0", "this", "samples", "ttsFor", "buffer", "label", "chunkFrames", "fadeFrames", "t1", "this", "buffer", "label", "tts", "sentences", "chunkFrames", "fadeFrames", "t2", "cursor", "gap"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "I$2", "I$3"})
    static final class C06711 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C06711(Continuation<? super C06711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DubPipeline.this.processChunk(0, 0, null, null, null, null, null, 0, 0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DubPipeline(Context context, File source, VoiceOption voice, VoiceOption femaleVoice, String sourceLang, File output, int startChunk, float speed, float background, Function3<? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> onChunkDone, Function3<? super String, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> onProgress) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(voice, "voice");
        Intrinsics.checkNotNullParameter(sourceLang, "sourceLang");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(onChunkDone, "onChunkDone");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        this.context = context;
        this.source = source;
        this.voice = voice;
        this.femaleVoice = femaleVoice;
        this.sourceLang = sourceLang;
        this.output = output;
        this.startChunk = startChunk;
        this.speed = speed;
        this.background = background;
        this.onChunkDone = onChunkDone;
        this.onProgress = onProgress;
    }

    public /* synthetic */ DubPipeline(Context context, File file, VoiceOption voiceOption, VoiceOption voiceOption2, String str, File file2, int i, float f, float f2, Function3 function3, Function3 function4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, file, voiceOption, (i2 & 8) != 0 ? null : voiceOption2, str, file2, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? 1.0f : f, (i2 & 256) != 0 ? 0.0f : f2, (i2 & 512) != 0 ? new AnonymousClass1(null) : function3, function4);
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.DubPipeline$1, reason: invalid class name */
    /* JADX INFO: compiled from: DubPipeline.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "<unused var>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.DubPipeline$1", f = "DubPipeline.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        public final Object invoke(int i, int i2, Continuation<? super Unit> continuation) {
            return new AnonymousClass1(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Integer num2, Continuation<? super Unit> continuation) {
            return invoke(num.intValue(), num2.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.DubPipeline$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: DubPipeline.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.DubPipeline$run$2", f = "DubPipeline.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11}, l = {MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_16, 51, 53, 56, 84, 86, 130, 158, 160, 166}, m = "invokeSuspend", n = {"$this$withContext", "store", "manifest", "$this$withContext", "store", "manifest", "$this$withContext", "store", "manifest", "$this$withContext", "store", "manifest", "$this$withContext", "store", "manifest", "translator", "$this$withContext", "store", "manifest", "translator", "$this$withContext", "store", "translator", "pcm", "asrFiles", "ttsFiles", "durationSec", "frames", "$this$withContext", "store", "translator", "pcm", "ttsFiles", "asr", "durationSec", "frames", "$this$withContext", "translator", "pcm", "asr", "tts", "femaleTts", "ttsFor", "writer", "wav", "raf", "samples", "buffer", "durationSec", "outRate", "chunkSamples", "chunkFrames", "fadeFrames", "totalChunks", "index", "skipped", "$this$withContext", "translator", "pcm", "asr", "tts", "femaleTts", "ttsFor", "writer", "wav", "raf", "durationSec", "outRate", "chunkSamples", "chunkFrames", "fadeFrames", "totalChunks", "index", "skipped", "$this$withContext", "translator", "pcm", "asr", "tts", "femaleTts", "ttsFor", "writer", "wav", "raf", "durationSec", "outRate", "chunkSamples", "chunkFrames", "fadeFrames", "totalChunks", "index", "skipped", "$this$withContext", "translator", "pcm", "asr", "tts", "femaleTts", "writer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "D$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "D$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$11", "L$12", "L$13", "D$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$11", "D$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$11", "D$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
        double D$0;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DubPipeline.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:121:0x083f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:122:0x0840  */
        /* JADX WARN: Code duplicated, block: B:154:0x0b39  */
        /* JADX WARN: Code duplicated, block: B:159:0x0b71  */
        /* JADX WARN: Code duplicated, block: B:165:0x0bda  */
        /* JADX WARN: Code duplicated, block: B:169:0x0c36  */
        /* JADX WARN: Code duplicated, block: B:172:0x0c3b  */
        /* JADX WARN: Code duplicated, block: B:173:0x0c3d  */
        /* JADX WARN: Code duplicated, block: B:175:0x0c40 A[Catch: all -> 0x0c86, TryCatch #42 {all -> 0x0c86, blocks: (B:170:0x0c38, B:175:0x0c40, B:177:0x0c55), top: B:453:0x0c38 }] */
        /* JADX WARN: Code duplicated, block: B:177:0x0c55 A[Catch: all -> 0x0c86, TRY_LEAVE, TryCatch #42 {all -> 0x0c86, blocks: (B:170:0x0c38, B:175:0x0c40, B:177:0x0c55), top: B:453:0x0c38 }] */
        /* JADX WARN: Code duplicated, block: B:180:0x0c81  */
        /* JADX WARN: Code duplicated, block: B:183:0x0c97  */
        /* JADX WARN: Code duplicated, block: B:194:0x0d10 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:195:0x0d11  */
        /* JADX WARN: Code duplicated, block: B:206:0x0dcd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:207:0x0dce  */
        /* JADX WARN: Code duplicated, block: B:373:0x07c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:477:0x07a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x07bd  */
        /* JADX WARN: Code duplicated, block: B:98:0x07bf  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v100 */
        /* JADX WARN: Type inference failed for: r10v103 */
        /* JADX WARN: Type inference failed for: r10v38 */
        /* JADX WARN: Type inference failed for: r10v55 */
        /* JADX WARN: Type inference failed for: r10v63, types: [app.dubstudio.pipeline.WavWriter, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v97 */
        /* JADX WARN: Type inference failed for: r11v39, types: [T, app.dubstudio.pipeline.WavWriter] */
        /* JADX WARN: Type inference failed for: r11v63, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r23v10 */
        /* JADX WARN: Type inference failed for: r23v11 */
        /* JADX WARN: Type inference failed for: r23v13 */
        /* JADX WARN: Type inference failed for: r23v18 */
        /* JADX WARN: Type inference failed for: r23v19 */
        /* JADX WARN: Type inference failed for: r23v20 */
        /* JADX WARN: Type inference failed for: r23v21 */
        /* JADX WARN: Type inference failed for: r23v22 */
        /* JADX WARN: Type inference failed for: r23v23 */
        /* JADX WARN: Type inference failed for: r23v24 */
        /* JADX WARN: Type inference failed for: r23v25 */
        /* JADX WARN: Type inference failed for: r23v26 */
        /* JADX WARN: Type inference failed for: r23v27 */
        /* JADX WARN: Type inference failed for: r23v29 */
        /* JADX WARN: Type inference failed for: r23v31 */
        /* JADX WARN: Type inference failed for: r23v32 */
        /* JADX WARN: Type inference failed for: r23v33 */
        /* JADX WARN: Type inference failed for: r23v34 */
        /* JADX WARN: Type inference failed for: r23v35 */
        /* JADX WARN: Type inference failed for: r6v118 */
        /* JADX WARN: Type inference failed for: r6v52 */
        /* JADX WARN: Type inference failed for: r6v55 */
        /* JADX WARN: Type inference failed for: r6v60 */
        /* JADX WARN: Type inference failed for: r6v70, types: [app.dubstudio.pipeline.WavWriter, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v91 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:207:0x0dce -> B:208:0x0df7). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r53) {
            /*
                Method dump skipped, instruction units count: 4626
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: app.dubstudio.pipeline.DubPipeline.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: app.dubstudio.pipeline.DubPipeline$run$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DubPipeline.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "p", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "app.dubstudio.pipeline.DubPipeline$run$2$1", f = "DubPipeline.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ DubPipeline this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(DubPipeline dubPipeline, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = dubPipeline;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        int p = this.I$0;
                        Function3 function3 = this.this$0.onProgress;
                        Integer numBoxInt = Boxing.boxInt((p / 5) + 1);
                        this.label = 1;
                        if (function3.invoke("Speech model download", numBoxInt, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: app.dubstudio.pipeline.DubPipeline$run$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DubPipeline.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "p", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "app.dubstudio.pipeline.DubPipeline$run$2$2", f = "DubPipeline.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
        static final class C01562 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ DubPipeline this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01562(DubPipeline dubPipeline, Continuation<? super C01562> continuation) {
                super(2, continuation);
                this.this$0 = dubPipeline;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01562 c01562 = new C01562(this.this$0, continuation);
                c01562.I$0 = ((Number) obj).intValue();
                return c01562;
            }

            public final Object invoke(int i, Continuation<? super Unit> continuation) {
                return ((C01562) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
                return invoke(num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        int p = this.I$0;
                        Function3 function3 = this.this$0.onProgress;
                        Integer numBoxInt = Boxing.boxInt((p / 5) + 21);
                        this.label = 1;
                        if (function3.invoke("Voice model download", numBoxInt, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, app.dubstudio.pipeline.PiperTts] */
        public static final TextToSpeech invokeSuspend$lambda$1(TtsFiles $femaleFiles, PiperTts $tts, Ref.ObjectRef $femaleTts, DubPipeline this$0, boolean female) {
            if (!female || $femaleFiles == null) {
                return $tts;
            }
            TextToSpeech textToSpeech = (TextToSpeech) $femaleTts.element;
            if (textToSpeech == null) {
                ?? piperTts = new PiperTts($femaleFiles, 0, this$0.speed, 2, null);
                $femaleTts.element = piperTts;
                return (TextToSpeech) piperTts;
            }
            return textToSpeech;
        }
    }

    public final Object run(Continuation<? super File> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:51:0x030e  */
    /* JADX WARN: Code duplicated, block: B:57:0x033f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0340  */
    /* JADX WARN: Code duplicated, block: B:71:0x0384  */
    /* JADX WARN: Code duplicated, block: B:74:0x0389  */
    /* JADX WARN: Code duplicated, block: B:75:0x038e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0393  */
    /* JADX WARN: Code duplicated, block: B:78:0x0395  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0398  */
    /* JADX WARN: Code duplicated, block: B:88:0x0316 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0340 -> B:92:0x0350). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x036f -> B:69:0x037e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object processChunk(int r26, int r27, float[] r28, app.dubstudio.pipeline.SpeechToText r29, app.dubstudio.pipeline.Translator r30, kotlin.jvm.functions.Function1<? super java.lang.Boolean, ? extends app.dubstudio.pipeline.TextToSpeech> r31, float[] r32, int r33, int r34, kotlin.coroutines.Continuation<? super java.lang.Boolean> r35) {
        /*
            Method dump skipped, instruction units count: 1068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: app.dubstudio.pipeline.DubPipeline.processChunk(int, int, float[], app.dubstudio.pipeline.SpeechToText, app.dubstudio.pipeline.Translator, kotlin.jvm.functions.Function1, float[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean looksFemale(float[] samples) {
        int win = (int) (((double) AudioExtractor.SAMPLE_RATE) * 0.04d);
        if (samples.length < win * 2) {
            return true;
        }
        int bestStart = 0;
        float bestEnergy = 0.0f;
        for (int i = 0; i + win <= samples.length; i += win) {
            float energy = 0.0f;
            for (int j = 0; j < win; j++) {
                energy += Math.abs(samples[i + j]);
            }
            if (energy > bestEnergy) {
                bestEnergy = energy;
                bestStart = i;
            }
        }
        if (bestEnergy < 1.0f) {
            return true;
        }
        float[] seg = new float[win];
        for (int i2 = 0; i2 < win; i2++) {
            seg[i2] = samples[bestStart + i2];
        }
        int minLag = AudioExtractor.SAMPLE_RATE / 350;
        int maxLag = AudioExtractor.SAMPLE_RATE / 70;
        int bestLag = 0;
        float bestCorr = 0.0f;
        int lag = minLag;
        if (lag <= maxLag) {
            while (true) {
                float corr = 0.0f;
                int i3 = win - lag;
                for (int j2 = 0; j2 < i3; j2++) {
                    corr += seg[j2] * seg[j2 + lag];
                }
                if (corr > bestCorr) {
                    float bestCorr2 = corr;
                    bestLag = lag;
                    bestCorr = bestCorr2;
                }
                if (lag == maxLag) {
                    break;
                }
                lag++;
            }
        }
        if (bestLag == 0) {
            return true;
        }
        float f0 = AudioExtractor.SAMPLE_RATE / bestLag;
        return f0 >= 165.0f;
    }

    private final List<String> splitSentences(String text) {
        Iterable<String> $this$flatMap$iv = new Regex("(?<=[.!?।॥])\\s+").split(text, 0);
        Collection destination$iv$iv = new ArrayList();
        for (String it : $this$flatMap$iv) {
            Iterable list$iv$iv = new Regex("(?<=[,;])\\s+").split(it, 0);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it2 = (String) item$iv$iv;
            destination$iv$iv2.add(StringsKt.trim((CharSequence) it2).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (it3.length() > 0) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        List parts = (List) destination$iv$iv3;
        return parts.isEmpty() ? CollectionsKt.listOf(StringsKt.trim((CharSequence) text).toString()) : parts;
    }

    private final void normalise(float[] buffer, int frames) {
        float peak = 0.0f;
        for (int i = 0; i < frames; i++) {
            float v = Math.abs(buffer[i]);
            if (v > peak) {
                peak = v;
            }
        }
        if (peak <= 1.0E-4f) {
            return;
        }
        float gain = 0.89f / peak;
        boolean z = false;
        if (0.9f <= gain && gain <= 1.6f) {
            z = true;
        }
        if (z) {
            for (int i2 = 0; i2 < frames; i2++) {
                buffer[i2] = buffer[i2] * gain;
            }
        }
    }

    private final void applyFades(float[] buffer, int frames, int fadeFrames) {
        int fadeIn = Math.min(RangesKt.coerceAtLeast(176, 1), frames);
        for (int i = 0; i < fadeIn; i++) {
            buffer[i] = buffer[i] * (i / fadeIn);
        }
        int last = frames - 1;
        while (last > 0 && Math.abs(buffer[last]) < 5.0E-4f) {
            last--;
        }
        int fade = Math.min(fadeFrames, last);
        for (int i2 = 0; i2 < fade; i2++) {
            int idx = last - i2;
            if (idx >= 0) {
                buffer[idx] = buffer[idx] * (i2 / fade);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float[] resampleTo(float[] samples, int from, int to) {
        if (from != to) {
            if (!(samples.length == 0)) {
                int count = RangesKt.coerceAtLeast((int) ((((double) samples.length) * ((double) to)) / ((double) from)), 1);
                float[] out = new float[count];
                double step = ((double) from) / ((double) to);
                for (int i = 0; i < count; i++) {
                    double src = ((double) i) * step;
                    int i0 = RangesKt.coerceIn((int) src, 0, samples.length - 1);
                    int i1 = RangesKt.coerceAtMost(i0 + 1, samples.length - 1);
                    float frac = (float) (src - ((double) i0));
                    out[i] = samples[i0] + ((samples[i1] - samples[i0]) * frac);
                }
                return out;
            }
        }
        return samples;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(5:30|77|31|32|33) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:24|65|25|26|73|27|(1:29)(5:30|77|31|32|33)) */
    /* JADX WARN: Code duplicated, block: B:24:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x0146 A[Catch: all -> 0x017d, TRY_LEAVE, TryCatch #6 {all -> 0x017d, blocks: (B:42:0x012a, B:44:0x0146), top: B:75:0x012a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x015b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x015c  */
    /* JADX WARN: Code duplicated, block: B:49:0x016b  */
    /* JADX WARN: Code duplicated, block: B:57:0x018b A[Catch: all -> 0x0195, TryCatch #3 {all -> 0x0195, blocks: (B:55:0x0185, B:57:0x018b, B:58:0x0194), top: B:69:0x0185 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00fe, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ff, code lost:
    
        r9 = r0;
        r0 = r11;
        r11 = r13;
        r13 = r15;
        r15 = r7;
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0107, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0108, code lost:
    
        r9 = r0;
        r0 = null;
        r19 = r12;
        r12 = r22;
        r7 = r11;
        r11 = r13;
        r13 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0113, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0114, code lost:
    
        r9 = r0;
        r0 = null;
        r19 = r12;
        r12 = r22;
        r7 = r11;
        r11 = r13;
        r13 = r19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x015c -> B:48:0x0165). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x016b -> B:50:0x0174). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object prepareWithRetry(app.dubstudio.pipeline.Translator r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: app.dubstudio.pipeline.DubPipeline.prepareWithRetry(app.dubstudio.pipeline.Translator, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
