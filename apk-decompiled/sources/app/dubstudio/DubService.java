package app.dubstudio;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: compiled from: DubService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J8\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\rH\u0002J\b\u0010'\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lapp/dubstudio/DubService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "job", "Lkotlinx/coroutines/Job;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "start", "", "sourcePath", "", "voiceId", "femaleVoiceId", DubService.EXTRA_LANG, DubService.EXTRA_SPEED, "", "background", "autoRepair", "", "error", "", "startForegroundSafe", "percent", "updateNotification", "stage", "notifyDone", "file", "Ljava/io/File;", "buildNotification", "Landroid/app/Notification;", "onDestroy", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DubService extends Service {
    public static final String ACTION_CANCEL = "app.dubstudio.CANCEL";
    public static final String ACTION_START = "app.dubstudio.START";
    private static final String CHANNEL = "dubbing";
    public static final String EXTRA_BG = "bg";
    public static final String EXTRA_LANG = "lang";
    public static final String EXTRA_SOURCE = "source";
    public static final String EXTRA_SPEED = "speed";
    public static final String EXTRA_VOICE = "voice";
    public static final String EXTRA_VOICE_FEMALE = "voiceFemale";
    private static final int MAX_ATTEMPTS = 3;
    private static final int NOTIFICATION_ID = 42;
    private Job job;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1119533874:
                    if (action.equals(ACTION_START)) {
                        String sourcePath = intent.getStringExtra(EXTRA_SOURCE);
                        String stringExtra = intent.getStringExtra(EXTRA_VOICE);
                        if (stringExtra == null) {
                            stringExtra = "";
                        }
                        String voiceId = stringExtra;
                        String stringExtra2 = intent.getStringExtra(EXTRA_LANG);
                        if (stringExtra2 == null) {
                            stringExtra2 = TranslateLanguage.ENGLISH;
                        }
                        String lang = stringExtra2;
                        float speed = intent.getFloatExtra(EXTRA_SPEED, 1.0f);
                        float background = intent.getFloatExtra("bg", 0.18f);
                        String stringExtra3 = intent.getStringExtra(EXTRA_VOICE_FEMALE);
                        String femaleVoiceId = stringExtra3 == null ? "" : stringExtra3;
                        if (sourcePath != null) {
                            if (!(voiceId.length() == 0)) {
                                startForegroundSafe(0);
                                start(sourcePath, voiceId, femaleVoiceId, lang, speed, background);
                            }
                            break;
                        }
                        DubLog.e$default(DubLog.INSTANCE, NotificationCompat.CATEGORY_SERVICE, "start request adhoori thi", null, 4, null);
                        stopSelf();
                        return 2;
                    }
                    break;
                case -821052562:
                    if (action.equals(ACTION_CANCEL)) {
                        Job job = this.job;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        DubLog.INSTANCE.i(NotificationCompat.CATEGORY_SERVICE, "user ne cancel kiya");
                        new JobStore(this).update(new Function1() { // from class: app.dubstudio.DubService$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DubService.onStartCommand$lambda$0((JobRecord) obj);
                            }
                        });
                        DubEngine.INSTANCE.update(new Function1() { // from class: app.dubstudio.DubService$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DubService.onStartCommand$lambda$1((DubState) obj);
                            }
                        });
                        stopSelf();
                        return 2;
                    }
                    break;
            }
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JobRecord onStartCommand$lambda$0(JobRecord it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((WorkQueueKt.MASK & 1) != 0 ? it.sourcePath : null, (WorkQueueKt.MASK & 2) != 0 ? it.voiceId : null, (WorkQueueKt.MASK & 4) != 0 ? it.femaleVoiceId : null, (WorkQueueKt.MASK & 8) != 0 ? it.sourceLang : null, (WorkQueueKt.MASK & 16) != 0 ? it.outputPath : null, (WorkQueueKt.MASK & 32) != 0 ? it.chunksDone : 0, (WorkQueueKt.MASK & 64) != 0 ? it.totalChunks : 0, (WorkQueueKt.MASK & 128) != 0 ? it.attempts : 0, (WorkQueueKt.MASK & 256) != 0 ? it.status : JobRecord.FAILED, (WorkQueueKt.MASK & 512) != 0 ? it.lastError : "cancel");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DubState onStartCommand$lambda$1(DubState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DubState.copy$default(it, false, "Rok diya", 0, null, "Aapne rok diya", 12, null);
    }

    private final void start(String sourcePath, String voiceId, String femaleVoiceId, String lang, float speed, float background) {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        DubEngine.INSTANCE.reset();
        DubEngine.INSTANCE.update(new Function1() { // from class: app.dubstudio.DubService$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DubService.start$lambda$2((DubState) obj);
            }
        });
        this.job = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(sourcePath, voiceId, femaleVoiceId, lang, speed, background, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DubState start$lambda$2(DubState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DubState.copy$default(it, true, "Shuru", 0, null, null, 24, null);
    }

    /* JADX INFO: renamed from: app.dubstudio.DubService$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: DubService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "app.dubstudio.DubService$start$2", f = "DubService.kt", i = {0, 0, 0, 1, 1, 1}, l = {137, 171}, m = "invokeSuspend", n = {"store", "record", "attempt", "store", "record", "attempt"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $background;
        final /* synthetic */ String $femaleVoiceId;
        final /* synthetic */ String $lang;
        final /* synthetic */ String $sourcePath;
        final /* synthetic */ float $speed;
        final /* synthetic */ String $voiceId;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, String str4, float f, float f2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$sourcePath = str;
            this.$voiceId = str2;
            this.$femaleVoiceId = str3;
            this.$lang = str4;
            this.$speed = f;
            this.$background = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DubService.this.new AnonymousClass2(this.$sourcePath, this.$voiceId, this.$femaleVoiceId, this.$lang, this.$speed, this.$background, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(13:46|(13:47|(1:49)(2:97|52)|53|54|92|55|56|57|58|(1:60)|61|83|84)|53|54|92|55|56|57|58|(1:60)|61|83|84) */
        /* JADX WARN: Can't wrap try/catch for region: R(2:88|38) */
        /* JADX WARN: Can't wrap try/catch for region: R(8:12|(4:14|(1:25)(1:24)|(1:28)|(1:32)(1:31))(1:32)|33|90|35|(4:36|(2:88|38)(2:94|43)|44|(13:46|(13:47|(1:49)(2:97|52)|53|54|92|55|56|57|58|(1:60)|61|83|84)|53|54|92|55|56|57|58|(1:60)|61|83|84)(2:66|67))|44|(13:46|(13:47|(1:49)(2:97|52)|53|54|92|55|56|57|58|(1:60)|61|83|84)|53|54|92|55|56|57|58|(1:60)|61|83|84)(2:66|67)) */
        /* JADX WARN: Code duplicated, block: B:32:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:46:0x0207 A[Catch: all -> 0x031d, TryCatch #3 {all -> 0x031d, blocks: (B:35:0x0196, B:36:0x01de, B:44:0x0201, B:46:0x0207, B:47:0x0210, B:53:0x0232, B:56:0x0268), top: B:90:0x0196 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0216 A[Catch: all -> 0x01f7, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01f7, blocks: (B:38:0x01e4, B:49:0x0216), top: B:88:0x01e4 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0299 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x0301 A[Catch: all -> 0x02f7, TryCatch #1 {all -> 0x02f7, blocks: (B:58:0x0271, B:61:0x029a, B:66:0x0301, B:67:0x031c), top: B:87:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:72:0x032c  */
        /* JADX WARN: Code duplicated, block: B:75:0x0392 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:88:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x0200 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x0231 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v17, types: [T, app.dubstudio.JobRecord] */
        /* JADX WARN: Type inference failed for: r10v4, types: [T, app.dubstudio.JobRecord] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x03ce -> B:81:0x03d2). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v34 java.lang.Object, still in use, count: 2, list:
              (r4v34 java.lang.Object) from 0x0201: PHI (r4 I:??) = (r4v20 java.lang.Object), (r4v34 java.lang.Object) binds: [B:43:0x0200, B:95:0x0201] A[DONT_GENERATE, DONT_INLINE]
              (r4v34 java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x01e9: CHECK_CAST (app.dubstudio.pipeline.VoiceOption) (r4v34 java.lang.Object A[D('element$iv' java.lang.Object)])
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r31) {
            /*
                Method dump skipped, instruction units count: 1064
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: app.dubstudio.DubService.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final DubState invokeSuspend$lambda$5(Ref.ObjectRef $record, DubState it) {
            return DubState.copy$default(it, false, "Dub taiyaar", 100, ((JobRecord) $record.element).getOutputPath(), null, 16, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DubState invokeSuspend$lambda$6(String $message, DubState it) {
            return DubState.copy$default(it, false, "Fail", 0, null, $message, 12, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DubState invokeSuspend$lambda$7(Ref.IntRef $attempt, DubState it) {
            return DubState.copy$default(it, false, "Auto repair - dobara koshish (" + $attempt.element + ")", 0, null, null, 25, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean autoRepair(Throwable error) {
        String message = error.getMessage();
        if (message == null) {
            message = "";
        }
        String message2 = message.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(message2, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) message2, (CharSequence) "model adhoora", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) message2, (CharSequence) "model nahi mila", false, 2, (Object) null)) {
            DubLog.INSTANCE.i("repair", "adhoora model mila - folder saaf kar raha hoon");
            try {
                Result.Companion companion = Result.INSTANCE;
                DubService $this$autoRepair_u24lambda_u243 = this;
                FilesKt.deleteRecursively(new File($this$autoRepair_u24lambda_u243.getFilesDir(), "models"));
                Result.m7003constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(new File($this$autoRepair_u24lambda_u243.getCacheDir(), "models"))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m7003constructorimpl(ResultKt.createFailure(th));
            }
            return true;
        }
        if (StringsKt.contains$default((CharSequence) message2, (CharSequence) "translate model", false, 2, (Object) null)) {
            DubLog.INSTANCE.i("repair", "translate model fail - network se dobara try karunga");
            return true;
        }
        if (StringsKt.contains$default((CharSequence) message2, (CharSequence) "jagah kam", false, 2, (Object) null)) {
            DubLog.e$default(DubLog.INSTANCE, "repair", "storage kam hai - retry ka koi fayda nahi", null, 4, null);
            return false;
        }
        DubLog.INSTANCE.i("repair", "anjaan error - ek dobara koshish karunga");
        return true;
    }

    private final void startForegroundSafe(int percent) {
        Notification notification = buildNotification("Dub shuru ho raha hai", percent);
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(42, notification, 1);
            } else {
                startForeground(42, notification);
            }
        } catch (Exception e) {
            DubLog.INSTANCE.e(NotificationCompat.CATEGORY_SERVICE, "foreground start fail", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateNotification(String stage, int percent) {
        try {
            Result.Companion companion = Result.INSTANCE;
            DubService $this$updateNotification_u24lambda_u244 = this;
            NotificationManagerCompat.from($this$updateNotification_u24lambda_u244).notify(42, $this$updateNotification_u24lambda_u244.buildNotification(stage, percent));
            Result.m7003constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDone(File file) {
        try {
            Result.Companion companion = Result.INSTANCE;
            DubService $this$notifyDone_u24lambda_u245 = this;
            NotificationManagerCompat.from($this$notifyDone_u24lambda_u245).notify(43, $this$notifyDone_u24lambda_u245.buildNotification("Dub taiyaar: " + file.getName(), 100));
            Result.m7003constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final Notification buildNotification(String stage, int percent) {
        boolean z;
        NotificationManager manager = (NotificationManager) getSystemService(NotificationManager.class);
        manager.createNotificationChannel(new NotificationChannel(CHANNEL, "Dubbing", 2));
        PendingIntent open = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592);
        PendingIntent cancel = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) DubService.class).setAction(ACTION_CANCEL), 201326592);
        NotificationCompat.Builder contentIntent = new NotificationCompat.Builder(this, CHANNEL).setSmallIcon(android.R.drawable.stat_sys_upload).setContentTitle("DubStudio").setContentText(stage).setContentIntent(open);
        if (percent >= 100) {
            z = false;
        } else {
            z = true;
        }
        Notification notificationBuild = contentIntent.setOngoing(z).setOnlyAlertOnce(true).setProgress(100, percent, false).addAction(android.R.drawable.ic_menu_close_clear_cancel, "Cancel", cancel).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    @Override // android.app.Service
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }

    /* JADX INFO: compiled from: DubService.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lapp/dubstudio/DubService$Companion;", "", "<init>", "()V", "ACTION_START", "", "ACTION_CANCEL", "EXTRA_SOURCE", "EXTRA_VOICE", "EXTRA_LANG", "EXTRA_VOICE_FEMALE", "EXTRA_SPEED", "EXTRA_BG", "CHANNEL", "NOTIFICATION_ID", "", "MAX_ATTEMPTS", "start", "", "context", "Landroid/content/Context;", DubService.EXTRA_SOURCE, "Ljava/io/File;", "voiceId", DubService.EXTRA_LANG, "femaleVoiceId", DubService.EXTRA_SPEED, "", "background", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context context, File source, String voiceId, String lang, String femaleVoiceId, float speed, float background) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(voiceId, "voiceId");
            Intrinsics.checkNotNullParameter(lang, "lang");
            Intrinsics.checkNotNullParameter(femaleVoiceId, "femaleVoiceId");
            Intent $this$start_u24lambda_u240 = new Intent(context, (Class<?>) DubService.class);
            $this$start_u24lambda_u240.setAction(DubService.ACTION_START);
            $this$start_u24lambda_u240.putExtra(DubService.EXTRA_SOURCE, source.getAbsolutePath());
            $this$start_u24lambda_u240.putExtra(DubService.EXTRA_VOICE, voiceId);
            $this$start_u24lambda_u240.putExtra(DubService.EXTRA_LANG, lang);
            $this$start_u24lambda_u240.putExtra(DubService.EXTRA_VOICE_FEMALE, femaleVoiceId);
            $this$start_u24lambda_u240.putExtra(DubService.EXTRA_SPEED, speed);
            $this$start_u24lambda_u240.putExtra("bg", background);
            ContextCompat.startForegroundService(context, $this$start_u24lambda_u240);
        }
    }
}
