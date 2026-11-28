package app.dubstudio.pipeline;

import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OnnxValue;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtException;
import ai.onnxruntime.OrtSession;
import app.dubstudio.DubLog;
import java.io.File;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: compiled from: OpusMt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lapp/dubstudio/pipeline/OpusMt;", "Lapp/dubstudio/pipeline/Translator;", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "env", "Lai/onnxruntime/OrtEnvironment;", "encoder", "Lai/onnxruntime/OrtSession;", "decoder", "tokenizer", "Lapp/dubstudio/pipeline/MtTokenizer;", "eosId", "", "startId", "prepare", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translate", "", "text", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OpusMt implements Translator {

    @Deprecated
    public static final int MAX_INPUT = 128;

    @Deprecated
    public static final int MAX_OUTPUT = 60;
    private OrtSession decoder;
    private final File dir;
    private OrtSession encoder;
    private final OrtEnvironment env;
    private long eosId;
    private long startId;
    private MtTokenizer tokenizer;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public OpusMt(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.dir = dir;
        OrtEnvironment environment = OrtEnvironment.getEnvironment();
        Intrinsics.checkNotNullExpressionValue(environment, "getEnvironment(...)");
        this.env = environment;
        this.startId = 65000L;
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.OpusMt$prepare$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpusMt.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.OpusMt$prepare$2", f = "OpusMt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = OpusMt.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OrtException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OrtSession.SessionOptions options = new OrtSession.SessionOptions();
                    options.setIntraOpNumThreads(2);
                    OpusMt.this.encoder = OpusMt.this.env.createSession(new File(OpusMt.this.dir, "encoder.onnx").getAbsolutePath(), options);
                    OpusMt.this.decoder = OpusMt.this.env.createSession(new File(OpusMt.this.dir, "decoder.onnx").getAbsolutePath(), options);
                    OpusMt.this.tokenizer = new MtTokenizer(FilesKt.readText$default(new File(OpusMt.this.dir, "tokenizer.json"), null, 1, null));
                    OpusMt opusMt = OpusMt.this;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        JSONObject config = new JSONObject(FilesKt.readText$default(new File(opusMt.dir, "config.json"), null, 1, null));
                        opusMt.eosId = config.optLong("eos_token_id", 0L);
                        opusMt.startId = config.optLong("decoder_start_token_id", config.optLong("pad_token_id", 65000L));
                        Result.m7003constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m7003constructorimpl(ResultKt.createFailure(th));
                    }
                    DubLog.INSTANCE.i("opus", "loaded " + OpusMt.this.dir.getName() + " (eos=" + OpusMt.this.eosId + " start=" + OpusMt.this.startId + ")");
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // app.dubstudio.pipeline.Translator
    public Object prepare(Continuation<? super Unit> continuation) {
        Object objWithContext;
        return (this.encoder == null && (objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.OpusMt$translate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpusMt.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.OpusMt$translate$2", f = "OpusMt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C06772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06772(String str, Continuation<? super C06772> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpusMt.this.new C06772(this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C06772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1, types: [T, long[]] */
        /* JADX WARN: Type inference failed for: r6v20, types: [T, long[]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Throwable th;
            OnnxTensor onnxTensor;
            Throwable th2;
            Throwable th3;
            OrtSession.Result result;
            Throwable th4;
            Throwable th5;
            Throwable th6;
            Throwable th7;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Object $result = obj;
                    OrtSession enc = OpusMt.this.encoder;
                    if (enc == null) {
                        throw new IllegalStateException("OPUS-MT load nahi hua");
                    }
                    OrtSession dec = OpusMt.this.decoder;
                    if (dec == null) {
                        throw new IllegalStateException("OPUS-MT load nahi hua");
                    }
                    MtTokenizer tok = OpusMt.this.tokenizer;
                    if (tok == null) {
                        throw new IllegalStateException("tokenizer load nahi hua");
                    }
                    long[] ids = CollectionsKt.toLongArray(ArraysKt.take(tok.encode(this.$text), 128));
                    if (ids.length == 0) {
                        return "";
                    }
                    int n = ids.length;
                    long[] shape = {1, n};
                    OnnxTensor onnxTensorCreateTensor = OnnxTensor.createTensor(OpusMt.this.env, LongBuffer.wrap(ids), shape);
                    OpusMt opusMt = OpusMt.this;
                    try {
                        OnnxTensor inputIds = onnxTensorCreateTensor;
                        int i = 0;
                        OrtEnvironment ortEnvironment = opusMt.env;
                        long[] jArr = new long[n];
                        for (int i2 = 0; i2 < n; i2++) {
                            try {
                                jArr[i2] = 1;
                            } catch (Throwable th8) {
                                th = th8;
                                try {
                                    throw th;
                                } catch (Throwable th9) {
                                    AutoCloseableKt.closeFinally(onnxTensorCreateTensor, th);
                                    throw th9;
                                }
                            }
                        }
                        OnnxTensor onnxTensorCreateTensor2 = OnnxTensor.createTensor(ortEnvironment, LongBuffer.wrap(jArr), shape);
                        try {
                            OnnxTensor mask = onnxTensorCreateTensor2;
                            int i3 = 0;
                            HashMap encInputs = new HashMap();
                            Iterator<String> it = enc.getInputNames().iterator();
                            while (it.hasNext()) {
                                try {
                                    String name = it.next();
                                    Intrinsics.checkNotNull(name);
                                    $result = $result;
                                    i3 = i3;
                                    it = it;
                                    try {
                                        if (StringsKt.contains$default((CharSequence) name, (CharSequence) "input_ids", false, 2, (Object) null)) {
                                            encInputs.put(name, inputIds);
                                        } else if (StringsKt.contains$default((CharSequence) name, (CharSequence) "attention", false, 2, (Object) null)) {
                                            encInputs.put(name, mask);
                                        }
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                        onnxTensor = onnxTensorCreateTensor2;
                                        try {
                                            throw th2;
                                        } catch (Throwable th11) {
                                            try {
                                                AutoCloseableKt.closeFinally(onnxTensor, th2);
                                                throw th11;
                                            } catch (Throwable th12) {
                                                th3 = th12;
                                                th = th3;
                                                throw th;
                                            }
                                        }
                                    }
                                } catch (Throwable th13) {
                                    th2 = th13;
                                    onnxTensor = onnxTensorCreateTensor2;
                                }
                            }
                            try {
                                OrtSession.Result resultRun = enc.run(encInputs);
                                try {
                                    OrtSession.Result encResult = resultRun;
                                    int i4 = 0;
                                    OnnxValue onnxValue = encResult.get(0);
                                    Intrinsics.checkNotNull(onnxValue, "null cannot be cast to non-null type ai.onnxruntime.OnnxTensor");
                                    OnnxTensor hidden = (OnnxTensor) onnxValue;
                                    Ref.ObjectRef decIds = new Ref.ObjectRef();
                                    try {
                                        decIds.element = new long[]{opusMt.startId};
                                        ArrayList produced = new ArrayList();
                                        int step = 0;
                                        while (step < 60) {
                                            try {
                                                int i5 = i;
                                                int i6 = i4;
                                                int step2 = step;
                                                try {
                                                    try {
                                                        OnnxTensor onnxTensorCreateTensor3 = OnnxTensor.createTensor(opusMt.env, LongBuffer.wrap((long[]) decIds.element), new long[]{1, ((long[]) decIds.element).length});
                                                        try {
                                                            OnnxTensor decInput = onnxTensorCreateTensor3;
                                                            int i7 = 0;
                                                            HashMap decInputs = new HashMap();
                                                            Iterator<String> it2 = dec.getInputNames().iterator();
                                                            while (it2.hasNext()) {
                                                                try {
                                                                    String name2 = it2.next();
                                                                    Intrinsics.checkNotNull(name2);
                                                                    i7 = i7;
                                                                    it2 = it2;
                                                                    resultRun = resultRun;
                                                                    onnxTensorCreateTensor2 = onnxTensorCreateTensor2;
                                                                    onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                                    try {
                                                                        if (StringsKt.contains$default((CharSequence) name2, (CharSequence) "input_ids", false, 2, (Object) null)) {
                                                                            decInputs.put(name2, decInput);
                                                                        } else if (StringsKt.contains$default((CharSequence) name2, (CharSequence) "encoder_hidden", false, 2, (Object) null)) {
                                                                            decInputs.put(name2, hidden);
                                                                        } else if (StringsKt.contains$default((CharSequence) name2, (CharSequence) "encoder_attention", false, 2, (Object) null)) {
                                                                            decInputs.put(name2, mask);
                                                                        } else if (StringsKt.contains$default((CharSequence) name2, (CharSequence) "attention_mask", false, 2, (Object) null)) {
                                                                            decInputs.put(name2, mask);
                                                                        }
                                                                    } catch (Throwable th14) {
                                                                        th = th14;
                                                                        th6 = th;
                                                                        onnxTensor = onnxTensorCreateTensor2;
                                                                        result = resultRun;
                                                                        try {
                                                                            throw th6;
                                                                        } catch (Throwable th15) {
                                                                            AutoCloseableKt.closeFinally(onnxTensorCreateTensor3, th6);
                                                                            throw th15;
                                                                        }
                                                                    }
                                                                } catch (Throwable th16) {
                                                                    th = th16;
                                                                    resultRun = resultRun;
                                                                    onnxTensorCreateTensor2 = onnxTensorCreateTensor2;
                                                                    onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                                }
                                                                break;
                                                            }
                                                            OrtSession.Result result2 = resultRun;
                                                            OnnxTensor onnxTensor2 = onnxTensorCreateTensor2;
                                                            onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                            try {
                                                                OrtSession.Result resultRun2 = dec.run(decInputs);
                                                                try {
                                                                    OrtSession.Result out = resultRun2;
                                                                    Object value = out.get(0).getValue();
                                                                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Array<kotlin.FloatArray>>");
                                                                    float[][][] logits = (float[][][]) value;
                                                                    float[] last = logits[0][((long[]) decIds.element).length - 1];
                                                                    int best = 0;
                                                                    float bestScore = Float.NEGATIVE_INFINITY;
                                                                    int length = last.length;
                                                                    for (int i8 = 0; i8 < length; i8++) {
                                                                        try {
                                                                            if (last[i8] > bestScore) {
                                                                                float bestScore2 = last[i8];
                                                                                bestScore = bestScore2;
                                                                                best = i8;
                                                                            }
                                                                        } catch (Throwable th17) {
                                                                            th7 = th17;
                                                                            onnxTensor = onnxTensor2;
                                                                            result = result2;
                                                                            try {
                                                                                throw th7;
                                                                            } catch (Throwable th18) {
                                                                                AutoCloseableKt.closeFinally(resultRun2, th7);
                                                                                throw th18;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (best == opusMt.eosId) {
                                                                        try {
                                                                            String strDecode = tok.decode(produced);
                                                                            try {
                                                                                AutoCloseableKt.closeFinally(resultRun2, null);
                                                                                try {
                                                                                    AutoCloseableKt.closeFinally(onnxTensorCreateTensor3, null);
                                                                                    try {
                                                                                        AutoCloseableKt.closeFinally(result2, null);
                                                                                        try {
                                                                                            AutoCloseableKt.closeFinally(onnxTensor2, null);
                                                                                            AutoCloseableKt.closeFinally(onnxTensorCreateTensor, null);
                                                                                            return strDecode;
                                                                                        } catch (Throwable th19) {
                                                                                            th = th19;
                                                                                            onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Throwable th20) {
                                                                                        th2 = th20;
                                                                                        onnxTensor = onnxTensor2;
                                                                                        onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                                                        throw th2;
                                                                                    }
                                                                                } catch (Throwable th21) {
                                                                                    result = result2;
                                                                                    th4 = th21;
                                                                                    onnxTensor = onnxTensor2;
                                                                                    onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                                                    try {
                                                                                        throw th4;
                                                                                    } catch (Throwable th22) {
                                                                                        try {
                                                                                            AutoCloseableKt.closeFinally(result, th4);
                                                                                            throw th22;
                                                                                        } catch (Throwable th23) {
                                                                                            th5 = th23;
                                                                                            th2 = th5;
                                                                                            throw th2;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th24) {
                                                                                result = result2;
                                                                                th6 = th24;
                                                                                onnxTensor = onnxTensor2;
                                                                                throw th6;
                                                                            }
                                                                        } catch (Throwable th25) {
                                                                            result = result2;
                                                                            th7 = th25;
                                                                            onnxTensor = onnxTensor2;
                                                                            throw th7;
                                                                        }
                                                                    }
                                                                    onnxTensor = onnxTensor2;
                                                                    result = result2;
                                                                    OnnxTensor mask2 = mask;
                                                                    try {
                                                                        produced.add(Boxing.boxLong(best));
                                                                        onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                                        try {
                                                                            decIds.element = ArraysKt.plus((long[]) decIds.element, best);
                                                                            Unit unit = Unit.INSTANCE;
                                                                            try {
                                                                                AutoCloseableKt.closeFinally(resultRun2, null);
                                                                                Unit unit2 = Unit.INSTANCE;
                                                                                try {
                                                                                    AutoCloseableKt.closeFinally(onnxTensorCreateTensor3, null);
                                                                                    step = step2 + 1;
                                                                                    resultRun = result;
                                                                                    mask = mask2;
                                                                                    onnxTensorCreateTensor2 = onnxTensor;
                                                                                    i = i5;
                                                                                    i4 = i6;
                                                                                    onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                                                } catch (Throwable th26) {
                                                                                    th = th26;
                                                                                    th4 = th;
                                                                                    onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                                                    throw th4;
                                                                                }
                                                                            } catch (Throwable th27) {
                                                                                th = th27;
                                                                                th6 = th;
                                                                                throw th6;
                                                                            }
                                                                        } catch (Throwable th28) {
                                                                            th = th28;
                                                                            th7 = th;
                                                                            throw th7;
                                                                        }
                                                                    } catch (Throwable th29) {
                                                                        th = th29;
                                                                        onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                                    }
                                                                } catch (Throwable th30) {
                                                                    th = th30;
                                                                    onnxTensor = onnxTensor2;
                                                                    result = result2;
                                                                }
                                                            } catch (Throwable th31) {
                                                                th = th31;
                                                                onnxTensor = onnxTensor2;
                                                                result = result2;
                                                            }
                                                        } catch (Throwable th32) {
                                                            th = th32;
                                                            result = resultRun;
                                                            onnxTensor = onnxTensorCreateTensor2;
                                                            onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                        }
                                                    } catch (Throwable th33) {
                                                        th = th33;
                                                        result = resultRun;
                                                        onnxTensor = onnxTensorCreateTensor2;
                                                        th4 = th;
                                                        throw th4;
                                                    }
                                                } catch (Throwable th34) {
                                                    th = th34;
                                                    result = resultRun;
                                                    onnxTensor = onnxTensorCreateTensor2;
                                                    onnxTensorCreateTensor = onnxTensorCreateTensor;
                                                }
                                            } catch (Throwable th35) {
                                                th = th35;
                                                result = resultRun;
                                                onnxTensor = onnxTensorCreateTensor2;
                                                th4 = th;
                                                throw th4;
                                            }
                                        }
                                        result = resultRun;
                                        OnnxTensor onnxTensor3 = onnxTensorCreateTensor;
                                        onnxTensor = onnxTensorCreateTensor2;
                                        try {
                                            String strDecode2 = tok.decode(produced);
                                            try {
                                                AutoCloseableKt.closeFinally(result, null);
                                                try {
                                                    AutoCloseableKt.closeFinally(onnxTensor, null);
                                                    AutoCloseableKt.closeFinally(onnxTensor3, null);
                                                    return strDecode2;
                                                } catch (Throwable th36) {
                                                    th3 = th36;
                                                    onnxTensorCreateTensor = onnxTensor3;
                                                    th = th3;
                                                    throw th;
                                                }
                                            } catch (Throwable th37) {
                                                th5 = th37;
                                                onnxTensorCreateTensor = onnxTensor3;
                                                th2 = th5;
                                                throw th2;
                                            }
                                        } catch (Throwable th38) {
                                            th = th38;
                                            onnxTensorCreateTensor = onnxTensor3;
                                            th4 = th;
                                            throw th4;
                                        }
                                    } catch (Throwable th39) {
                                        th = th39;
                                        result = resultRun;
                                        onnxTensor = onnxTensorCreateTensor2;
                                    }
                                } catch (Throwable th40) {
                                    th = th40;
                                    result = resultRun;
                                }
                            } catch (Throwable th41) {
                                onnxTensor = onnxTensorCreateTensor2;
                                th2 = th41;
                            }
                        } catch (Throwable th42) {
                            onnxTensor = onnxTensorCreateTensor2;
                            th2 = th42;
                        }
                    } catch (Throwable th43) {
                        th = th43;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // app.dubstudio.pipeline.Translator
    public Object translate(String text, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C06772(text, null), continuation);
    }

    @Override // app.dubstudio.pipeline.Translator
    public void close() {
        Unit unit;
        Unit unit2;
        try {
            Result.Companion companion = Result.INSTANCE;
            OpusMt $this$close_u24lambda_u240 = this;
            OrtSession ortSession = $this$close_u24lambda_u240.encoder;
            if (ortSession != null) {
                ortSession.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m7003constructorimpl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OpusMt $this$close_u24lambda_u241 = this;
            OrtSession ortSession2 = $this$close_u24lambda_u241.decoder;
            if (ortSession2 != null) {
                ortSession2.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m7003constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th2));
        }
        this.encoder = null;
        this.decoder = null;
    }

    /* JADX INFO: compiled from: OpusMt.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lapp/dubstudio/pipeline/OpusMt$Companion;", "", "<init>", "()V", "MAX_INPUT", "", "MAX_OUTPUT", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
