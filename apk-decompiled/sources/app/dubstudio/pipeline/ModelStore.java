package app.dubstudio.pipeline;

import android.content.Context;
import androidx.autofill.HintConstants;
import app.dubstudio.DubLog;
import app.dubstudio.DubService;
import app.dubstudio.JobRecord;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u000bJB\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dH\u0086@¢\u0006\u0002\u0010 J:\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u001a2\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dH\u0086@¢\u0006\u0002\u0010#JB\u0010$\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u00072\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dH\u0082@¢\u0006\u0002\u0010&J\u0018\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070+2\u0006\u0010,\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006-"}, d2 = {"Lapp/dubstudio/pipeline/ModelStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "root", "Ljava/io/File;", "getRoot", "()Ljava/io/File;", "manifest", "Lapp/dubstudio/pipeline/ModelManifest;", "voiceDir", DubService.EXTRA_VOICE, "Lapp/dubstudio/pipeline/VoiceOption;", "resolveAsr", "Lapp/dubstudio/pipeline/AsrFiles;", "m", "resolveTts", "Lapp/dubstudio/pipeline/TtsFiles;", "voiceReady", "", "asrReady", "ensure", "", ImagesContract.URL, "", "dirName", "onProgress", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureOpusPair", "pair", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "download", "out", "(Ljava/lang/String;Ljava/io/File;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extract", "archive", "target", "listFiles", "", "dir", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ModelStore {
    public static final int $stable = 8;
    private final Context context;
    private final File root;

    /* JADX INFO: renamed from: app.dubstudio.pipeline.ModelStore$download$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelStore.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.ModelStore", f = "ModelStore.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {165}, m = "download", n = {"onProgress", "conn", JobRecord.DONE, "input", "output", "buf", "total"}, s = {"L$0", "L$1", "L$2", "L$4", "L$6", "L$7", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelStore.this.download(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.ModelStore$ensureOpusPair$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelStore.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.ModelStore", f = "ModelStore.kt", i = {0}, l = {133}, m = "ensureOpusPair", n = {"dir"}, s = {"L$0"})
    static final class C06741 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06741(Continuation<? super C06741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelStore.this.ensureOpusPair(null, null, this);
        }
    }

    public ModelStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.root = new File(this.context.getFilesDir(), "models");
    }

    public final File getRoot() {
        return this.root;
    }

    public final ModelManifest manifest() throws JSONException, IOException {
        InputStream inputStreamOpen = this.context.getAssets().open("models.json");
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            BufferedReader it = bufferedReader;
            String text = TextStreamsKt.readText(it);
            CloseableKt.closeFinally(bufferedReader, null);
            String json = text;
            JSONObject o = new JSONObject(json);
            JSONObject asr = o.getJSONObject("asr");
            JSONArray arr = o.getJSONArray("voices");
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            int $i$f$map = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it2 = $this$map$iv.iterator();
            while (it2.hasNext()) {
                int item$iv$iv = ((IntIterator) it2).nextInt();
                String json2 = json;
                JSONObject v = arr.getJSONObject(item$iv$iv);
                JSONObject o2 = o;
                String string = v.getString(TranslateLanguage.INDONESIAN);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                JSONArray arr2 = arr;
                String string2 = v.getString("code");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Iterable $this$map$iv2 = $this$map$iv;
                String string3 = v.getString("label");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = v.getString(ImagesContract.URL);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = v.getString("dir");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                int $i$f$map2 = $i$f$map;
                String strOptString = v.optString(HintConstants.AUTOFILL_HINT_GENDER, "female");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                destination$iv$iv.add(new VoiceOption(string, string2, string3, string4, string5, strOptString));
                json = json2;
                o = o2;
                arr = arr2;
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
            }
            List voices = (List) destination$iv$iv;
            String string6 = asr.getString(ImagesContract.URL);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String string7 = asr.getString("dir");
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            return new ModelManifest(string6, string7, voices);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final File voiceDir(VoiceOption voice) {
        Intrinsics.checkNotNullParameter(voice, "voice");
        return new File(this.root, voice.getDir());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x00db  */
    public final AsrFiles resolveAsr(ModelManifest m) {
        Object obj;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(m, "m");
        List<File> $this$filter$iv = listFiles(new File(this.root, m.getAsrDir()));
        if ($this$filter$iv.isEmpty()) {
            return null;
        }
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            File it = (File) element$iv$iv;
            String name = it.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.contains$default((CharSequence) name, (CharSequence) "encoder", false, 2, (Object) null)) {
                String name2 = it.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                if (StringsKt.endsWith$default(name2, ".onnx", false, 2, (Object) null)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        File encoder = (File) CollectionsKt.firstOrNull(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: app.dubstudio.pipeline.ModelStore$resolveAsr$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it2 = (File) t2;
                String name3 = it2.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                Boolean boolValueOf = Boolean.valueOf(StringsKt.contains$default((CharSequence) name3, (CharSequence) "int8", false, 2, (Object) null));
                File it3 = (File) t;
                String name4 = it3.getName();
                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(StringsKt.contains$default((CharSequence) name4, (CharSequence) "int8", false, 2, (Object) null)));
            }
        }));
        if (encoder == null) {
            return null;
        }
        List<File> $this$filter$iv2 = $this$filter$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            File it2 = (File) element$iv$iv2;
            String name3 = it2.getName();
            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
            Iterable $this$filter$iv3 = $this$filter$iv2;
            if (StringsKt.contains$default((CharSequence) name3, (CharSequence) "decoder", false, 2, (Object) null)) {
                String name4 = it2.getName();
                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                if (StringsKt.endsWith$default(name4, ".onnx", false, 2, (Object) null)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv2.add(element$iv$iv2);
            }
            $this$filter$iv2 = $this$filter$iv3;
        }
        Iterable $this$sortedByDescending$iv2 = (List) destination$iv$iv2;
        File decoder = (File) CollectionsKt.firstOrNull(CollectionsKt.sortedWith($this$sortedByDescending$iv2, new Comparator() { // from class: app.dubstudio.pipeline.ModelStore$resolveAsr$$inlined$sortedByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it3 = (File) t2;
                String name5 = it3.getName();
                Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                Boolean boolValueOf = Boolean.valueOf(StringsKt.contains$default((CharSequence) name5, (CharSequence) "int8", false, 2, (Object) null));
                File it4 = (File) t;
                String name6 = it4.getName();
                Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(StringsKt.contains$default((CharSequence) name6, (CharSequence) "int8", false, 2, (Object) null)));
            }
        }));
        if (decoder == null) {
            return null;
        }
        List<File> $this$firstOrNull$iv = $this$filter$iv;
        Iterator it3 = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it3.hasNext()) {
                Object element$iv = it3.next();
                String name5 = ((File) element$iv).getName();
                Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                if (StringsKt.endsWith$default(name5, "tokens.txt", false, 2, (Object) null)) {
                    obj = element$iv;
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        File tokens = (File) obj;
        if (tokens == null) {
            return null;
        }
        long j = 1024;
        DubLog.INSTANCE.i("model", "asr: " + encoder.getName() + " (" + ((encoder.length() / j) / j) + " MB), " + decoder.getName() + ", " + tokens.getName());
        return new AsrFiles(encoder, decoder, tokens);
    }

    public final TtsFiles resolveTts(VoiceOption voice) {
        Object element$iv;
        String name;
        Intrinsics.checkNotNullParameter(voice, "voice");
        File dir = voiceDir(voice);
        List<File> listListFiles = listFiles(dir);
        if (listListFiles.isEmpty()) {
            return null;
        }
        List<File> $this$filter$iv = listListFiles;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            String name2 = ((File) element$iv$iv).getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            if (StringsKt.endsWith$default(name2, ".onnx", false, 2, (Object) null)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        File model = (File) CollectionsKt.firstOrNull(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: app.dubstudio.pipeline.ModelStore$resolveTts$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it2 = (File) t2;
                String name3 = it2.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                Boolean boolValueOf = Boolean.valueOf(StringsKt.contains$default((CharSequence) name3, (CharSequence) "int8", false, 2, (Object) null));
                File it3 = (File) t;
                String name4 = it3.getName();
                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(StringsKt.contains$default((CharSequence) name4, (CharSequence) "int8", false, 2, (Object) null)));
            }
        }));
        if (model == null) {
            return null;
        }
        List<File> $this$firstOrNull$iv = listListFiles;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (it2.hasNext()) {
                element$iv = it2.next();
                name = ((File) element$iv).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            } else {
                element$iv = null;
                break;
            }
        } while (!StringsKt.endsWith$default(name, "tokens.txt", false, 2, (Object) null));
        File tokens = (File) element$iv;
        if (tokens == null) {
            return null;
        }
        Object obj = null;
        Sequence $this$firstOrNull$iv2 = FilesKt.walkTopDown(dir);
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            File it3 = (File) element$iv2;
            if (it3.isDirectory() && Intrinsics.areEqual(it3.getName(), "espeak-ng-data")) {
                obj = element$iv2;
                break;
            }
        }
        File dataDir = (File) obj;
        long j = 1024;
        DubLog.INSTANCE.i("model", "voice: " + model.getName() + " (" + ((model.length() / j) / j) + " MB), dataDir=" + (dataDir != null));
        return new TtsFiles(model, tokens, dataDir);
    }

    public final boolean voiceReady(VoiceOption voice) {
        Intrinsics.checkNotNullParameter(voice, "voice");
        return resolveTts(voice) != null;
    }

    public final boolean asrReady(ModelManifest m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return resolveAsr(m) != null;
    }

    public final Object ensure(String url, String dirName, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        File target = new File(this.root, dirName);
        if (!listFiles(target).isEmpty()) {
            Object objInvoke = function2.invoke(Boxing.boxInt(100), continuation);
            return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(target, this, dirName, url, function2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.ModelStore$ensure$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.ModelStore$ensure$2", f = "ModelStore.kt", i = {0}, l = {113}, m = "invokeSuspend", n = {"archive"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $dirName;
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        final /* synthetic */ File $target;
        final /* synthetic */ String $url;
        Object L$0;
        int label;
        final /* synthetic */ ModelStore this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(File file, ModelStore modelStore, String str, String str2, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$target = file;
            this.this$0 = modelStore;
            this.$dirName = str;
            this.$url = str2;
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$target, this.this$0, this.$dirName, this.$url, this.$onProgress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws IOException {
            File archive;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.$target.mkdirs();
                    File archive2 = new File(this.this$0.context.getCacheDir(), "model-" + StringsKt.replace$default(this.$dirName, IOUtils.DIR_SEPARATOR_UNIX, Soundex.SILENT_MARKER, false, 4, (Object) null) + ".tar.bz2");
                    this.L$0 = archive2;
                    this.label = 1;
                    if (this.this$0.download(this.$url, archive2, this.$onProgress, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    archive = archive2;
                    break;
                    break;
                case 1:
                    archive = (File) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.this$0.extract(archive, this.$target);
            return Boxing.boxBoolean(archive.delete());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ensureOpusPair(String pair, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super File> continuation) throws JSONException, IOException {
        C06741 c06741;
        if (continuation instanceof C06741) {
            c06741 = (C06741) continuation;
            if ((c06741.label & Integer.MIN_VALUE) != 0) {
                c06741.label -= Integer.MIN_VALUE;
            } else {
                c06741 = new C06741(continuation);
            }
        } else {
            c06741 = new C06741(continuation);
        }
        C06741 c06742 = c06741;
        Object $result = c06742.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c06742.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                InputStream inputStreamOpen = this.context.getAssets().open("models.json");
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String json = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, null);
                    JSONObject rootObj = new JSONObject(json).getJSONObject("offlineTranslate");
                    JSONObject files = rootObj.getJSONObject("files");
                    JSONObject entry = rootObj.getJSONObject("pairs").getJSONObject(pair);
                    String repo = entry.getString("repo");
                    File $this$ensureOpusPair_u24lambda_u2412 = new File(this.root, entry.getString("dir"));
                    $this$ensureOpusPair_u24lambda_u2412.mkdirs();
                    List wanted = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("encoder.onnx", files.getString("encoder")), TuplesKt.to("decoder.onnx", files.getString("decoder")), TuplesKt.to("tokenizer.json", files.getString("tokenizer")), TuplesKt.to("config.json", files.getString("config"))});
                    CoroutineDispatcher io = Dispatchers.getIO();
                    C06752 c06752 = new C06752(wanted, $this$ensureOpusPair_u24lambda_u2412, entry, this, repo, function2, null);
                    c06742.L$0 = $this$ensureOpusPair_u24lambda_u2412;
                    c06742.label = 1;
                    return BuildersKt.withContext(io, c06752, c06742) == coroutine_suspended ? coroutine_suspended : $this$ensureOpusPair_u24lambda_u2412;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            case 1:
                File dir = (File) c06742.L$0;
                ResultKt.throwOnFailure($result);
                return dir;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: app.dubstudio.pipeline.ModelStore$ensureOpusPair$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.pipeline.ModelStore$ensureOpusPair$2", f = "ModelStore.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    static final class C06752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $dir;
        final /* synthetic */ JSONObject $entry;
        final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
        final /* synthetic */ String $repo;
        final /* synthetic */ List<Pair<String, String>> $wanted;
        Object L$0;
        int label;
        final /* synthetic */ ModelStore this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C06752(List<Pair<String, String>> list, File file, JSONObject jSONObject, ModelStore modelStore, String str, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C06752> continuation) {
            super(2, continuation);
            this.$wanted = list;
            this.$dir = file;
            this.$entry = jSONObject;
            this.this$0 = modelStore;
            this.$repo = str;
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C06752(this.$wanted, this.$dir, this.$entry, this.this$0, this.$repo, this.$onProgress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C06752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws JSONException {
            Iterator<Pair<String, String>> it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    it = this.$wanted.iterator();
                    break;
                case 1:
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (it.hasNext()) {
                Pair<String, String> next = it.next();
                String name = next.component1();
                String path = next.component2();
                File out = new File(this.$dir, name);
                if (!out.exists() || out.length() <= FileUtils.ONE_KB) {
                    DubLog.INSTANCE.i("model", "download " + this.$entry.getString("dir") + "/" + name);
                    ModelStore modelStore = this.this$0;
                    String str = this.$repo;
                    this.L$0 = it;
                    this.label = 1;
                    if (modelStore.download(str + "/resolve/main/" + path, out, this.$onProgress, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:115:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:42:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0144  */
    /* JADX WARN: Code duplicated, block: B:45:0x0163 A[LOOP:0: B:103:0x00ed->B:45:0x0163, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0144 -> B:44:0x0154). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object download(java.lang.String r22, java.io.File r23, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: app.dubstudio.pipeline.ModelStore.download(java.lang.String, java.io.File, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void extract(File archive, File target) throws IOException {
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        String rootPath = target.getCanonicalPath();
        InputStream fileInputStream = new FileInputStream(archive);
        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
        try {
            BufferedInputStream raw = bufferedInputStream;
            int i = 0;
            BZip2CompressorInputStream bZip2CompressorInputStream = new BZip2CompressorInputStream(raw, true);
            try {
                BZip2CompressorInputStream bz = bZip2CompressorInputStream;
                TarArchiveInputStream tarArchiveInputStream = new TarArchiveInputStream(bz);
                try {
                    TarArchiveInputStream tar = tarArchiveInputStream;
                    while (true) {
                        TarArchiveEntry entry = tar.getNextEntry();
                        if (entry == null) {
                            try {
                                Unit unit = Unit.INSTANCE;
                                try {
                                    CloseableKt.closeFinally(tarArchiveInputStream, null);
                                    Unit unit2 = Unit.INSTANCE;
                                    try {
                                        CloseableKt.closeFinally(bZip2CompressorInputStream, null);
                                        Unit unit3 = Unit.INSTANCE;
                                        CloseableKt.closeFinally(bufferedInputStream, null);
                                        return;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        try {
                                            throw th;
                                        } catch (Throwable th6) {
                                            CloseableKt.closeFinally(bufferedInputStream, th);
                                            throw th6;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                    try {
                                        throw th2;
                                    } catch (Throwable th8) {
                                        try {
                                            CloseableKt.closeFinally(bZip2CompressorInputStream, th2);
                                            throw th8;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th10) {
                                th3 = th10;
                                throw th3;
                            }
                        }
                        String name = entry.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        try {
                            String name2 = StringsKt.trimStart(name, IOUtils.DIR_SEPARATOR_UNIX, '.');
                            if (!(name2.length() == 0)) {
                                try {
                                    File out = new File(target, name2);
                                    String canonicalPath = out.getCanonicalPath();
                                    Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                                    Intrinsics.checkNotNull(rootPath);
                                    BufferedInputStream raw2 = raw;
                                    try {
                                        if (!StringsKt.startsWith$default(canonicalPath, rootPath, false, 2, (Object) null)) {
                                            raw = raw2;
                                        } else if (entry.isDirectory()) {
                                            try {
                                                out.mkdirs();
                                                raw = raw2;
                                            } catch (Throwable th11) {
                                                th3 = th11;
                                            }
                                        } else {
                                            File parentFile = out.getParentFile();
                                            if (parentFile != null) {
                                                parentFile.mkdirs();
                                            }
                                            FileOutputStream fileOutputStream = new FileOutputStream(out);
                                            try {
                                                FileOutputStream fos = fileOutputStream;
                                                String rootPath2 = rootPath;
                                                try {
                                                    try {
                                                        int i2 = i;
                                                        try {
                                                            Long.valueOf(ByteStreamsKt.copyTo$default(tar, fos, 0, 2, null));
                                                            try {
                                                                CloseableKt.closeFinally(fileOutputStream, null);
                                                                i = i2;
                                                                rootPath = rootPath2;
                                                                raw = raw2;
                                                            } catch (Throwable th12) {
                                                                th3 = th12;
                                                            }
                                                        } catch (Throwable th13) {
                                                            th4 = th13;
                                                            try {
                                                                throw th4;
                                                            } catch (Throwable th14) {
                                                                CloseableKt.closeFinally(fileOutputStream, th4);
                                                                throw th14;
                                                            }
                                                        }
                                                    } catch (Throwable th15) {
                                                        th4 = th15;
                                                    }
                                                } catch (Throwable th16) {
                                                    th4 = th16;
                                                }
                                            } catch (Throwable th17) {
                                                th4 = th17;
                                            }
                                        }
                                    } catch (Throwable th18) {
                                        th3 = th18;
                                    }
                                } catch (Throwable th19) {
                                    th = th19;
                                    th3 = th;
                                }
                            }
                        } catch (Throwable th20) {
                            th3 = th20;
                        }
                        try {
                            throw th3;
                        } catch (Throwable th21) {
                            try {
                                CloseableKt.closeFinally(tarArchiveInputStream, th3);
                                throw th21;
                            } catch (Throwable th22) {
                                th2 = th22;
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th23) {
                    th = th23;
                }
            } catch (Throwable th24) {
                th2 = th24;
            }
        } catch (Throwable th25) {
            th = th25;
        }
    }

    private final List<File> listFiles(File dir) {
        return !dir.isDirectory() ? CollectionsKt.emptyList() : SequencesKt.toList(SequencesKt.filter(FilesKt.walkTopDown(dir), new Function1() { // from class: app.dubstudio.pipeline.ModelStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ModelStore.listFiles$lambda$20((File) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listFiles$lambda$20(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }
}
