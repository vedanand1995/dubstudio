package app.dubstudio.pipeline;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AudioExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0003\u000f\u0010\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lapp/dubstudio/pipeline/AudioExtractor;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "probe", "Lapp/dubstudio/pipeline/AudioExtractor$Info;", "decodeToPcm", "", "out", "audioTrack", "", "ex", "Landroid/media/MediaExtractor;", "Info", "Resampler", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AudioExtractor {
    public static final int SAMPLE_RATE = 16000;
    private final File file;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public AudioExtractor(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
    }

    /* JADX INFO: compiled from: AudioExtractor.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lapp/dubstudio/pipeline/AudioExtractor$Info;", "", "sampleRate", "", "channels", "durationUs", "", "<init>", "(IIJ)V", "getSampleRate", "()I", "getChannels", "getDurationUs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Info {
        public static final int $stable = 0;
        private final int channels;
        private final long durationUs;
        private final int sampleRate;

        public static /* synthetic */ Info copy$default(Info info, int i, int i2, long j, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = info.sampleRate;
            }
            if ((i3 & 2) != 0) {
                i2 = info.channels;
            }
            if ((i3 & 4) != 0) {
                j = info.durationUs;
            }
            return info.copy(i, i2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSampleRate() {
            return this.sampleRate;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getChannels() {
            return this.channels;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDurationUs() {
            return this.durationUs;
        }

        public final Info copy(int sampleRate, int channels, long durationUs) {
            return new Info(sampleRate, channels, durationUs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info)) {
                return false;
            }
            Info info = (Info) other;
            return this.sampleRate == info.sampleRate && this.channels == info.channels && this.durationUs == info.durationUs;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.sampleRate) * 31) + Integer.hashCode(this.channels)) * 31) + Long.hashCode(this.durationUs);
        }

        public String toString() {
            return "Info(sampleRate=" + this.sampleRate + ", channels=" + this.channels + ", durationUs=" + this.durationUs + ")";
        }

        public Info(int sampleRate, int channels, long durationUs) {
            this.sampleRate = sampleRate;
            this.channels = channels;
            this.durationUs = durationUs;
        }

        public final int getChannels() {
            return this.channels;
        }

        public final long getDurationUs() {
            return this.durationUs;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }
    }

    public final Info probe() {
        MediaExtractor ex = new MediaExtractor();
        try {
            ex.setDataSource(this.file.getAbsolutePath());
            int track = audioTrack(ex);
            MediaFormat f = ex.getTrackFormat(track);
            Intrinsics.checkNotNullExpressionValue(f, "getTrackFormat(...)");
            return new Info(f.getInteger("sample-rate"), f.getInteger("channel-count"), f.getLong("durationUs"));
        } finally {
            ex.release();
        }
    }

    public final long decodeToPcm(File out) throws Throwable {
        Throwable th;
        int sampleData;
        String mime;
        Intrinsics.checkNotNullParameter(out, "out");
        MediaExtractor extractor = new MediaExtractor();
        extractor.setDataSource(this.file.getAbsolutePath());
        int track = audioTrack(extractor);
        extractor.selectTrack(track);
        MediaFormat trackFormat = extractor.getTrackFormat(track);
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        MediaFormat format = trackFormat;
        String string = format.getString("mime");
        if (string == null) {
            throw new IllegalStateException("Audio track ka MIME type nahi mila");
        }
        String mime2 = string;
        int inRate = format.getInteger("sample-rate");
        int channels = format.getInteger("channel-count");
        final BufferedOutputStream output = new BufferedOutputStream(new FileOutputStream(out), 262144);
        final Ref.LongRef written = new Ref.LongRef();
        Resampler resampler = new Resampler(inRate, SAMPLE_RATE, new Function2() { // from class: app.dubstudio.pipeline.AudioExtractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AudioExtractor.decodeToPcm$lambda$0(output, written, (float[]) obj, ((Integer) obj2).intValue());
            }
        });
        MediaCodec codec = MediaCodec.createDecoderByType(mime2);
        Intrinsics.checkNotNullExpressionValue(codec, "createDecoderByType(...)");
        int i = 0;
        codec.configure(format, (Surface) null, (MediaCrypto) null, 0);
        codec.start();
        MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
        boolean inputDone = false;
        boolean outputDone = false;
        while (!outputDone) {
            track = track;
            format = format;
            if (!inputDone) {
                try {
                    int inIndex = codec.dequeueInputBuffer(10000L);
                    if (inIndex >= 0) {
                        ByteBuffer buffer = codec.getInputBuffer(inIndex);
                        if (buffer != null) {
                            try {
                                sampleData = extractor.readSampleData(buffer, i);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    codec.stop();
                                    Result.m7003constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th3) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m7003constructorimpl(ResultKt.createFailure(th3));
                                }
                                codec.release();
                                extractor.release();
                                output.flush();
                                output.close();
                                throw th;
                            }
                        } else {
                            sampleData = -1;
                        }
                        int size = sampleData;
                        if (size < 0) {
                            try {
                                codec.queueInputBuffer(inIndex, 0, 0, 0L, 4);
                                inputDone = true;
                            } catch (Throwable th4) {
                                th = th4;
                                Result.Companion companion3 = Result.INSTANCE;
                                codec.stop();
                                Result.m7003constructorimpl(Unit.INSTANCE);
                                codec.release();
                                extractor.release();
                                output.flush();
                                output.close();
                                throw th;
                            }
                        } else {
                            codec.queueInputBuffer(inIndex, 0, size, extractor.getSampleTime(), 0);
                            extractor.advance();
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            try {
                int outIndex = codec.dequeueOutputBuffer(info, 10000L);
                while (true) {
                    if (outIndex < 0) {
                        i = 0;
                        break;
                    }
                    ByteBuffer buffer2 = codec.getOutputBuffer(outIndex);
                    if (buffer2 == null || info.size <= 0) {
                        mime = mime2;
                    } else {
                        buffer2.position(info.offset);
                        buffer2.limit(info.offset + info.size);
                        ShortBuffer shorts = buffer2.asShortBuffer();
                        int total = shorts.remaining();
                        float[] mono = new float[(total / channels) + 1];
                        int n = 0;
                        while (shorts.hasRemaining()) {
                            float sum = 0.0f;
                            ByteBuffer buffer3 = buffer2;
                            int c = 0;
                            while (c < channels) {
                                if (shorts.hasRemaining()) {
                                    try {
                                        sum += shorts.get() / 32768.0f;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        Result.Companion companion4 = Result.INSTANCE;
                                        codec.stop();
                                        Result.m7003constructorimpl(Unit.INSTANCE);
                                        codec.release();
                                        extractor.release();
                                        output.flush();
                                        output.close();
                                        throw th;
                                    }
                                }
                                c++;
                                mime2 = mime2;
                            }
                            int c2 = n + 1;
                            mono[n] = sum / channels;
                            n = c2;
                            buffer2 = buffer3;
                            mime2 = mime2;
                        }
                        mime = mime2;
                        resampler.feed(mono, n);
                    }
                    codec.releaseOutputBuffer(outIndex, false);
                    if ((info.flags & 4) != 0) {
                        outputDone = true;
                        i = 0;
                        mime2 = mime;
                        break;
                    }
                    outIndex = codec.dequeueOutputBuffer(info, 0L);
                    mime2 = mime;
                }
            } catch (Throwable th7) {
                th = th7;
                Result.Companion companion5 = Result.INSTANCE;
                codec.stop();
                Result.m7003constructorimpl(Unit.INSTANCE);
                codec.release();
                extractor.release();
                output.flush();
                output.close();
                throw th;
            }
        }
        resampler.flush();
        try {
            Result.Companion companion6 = Result.INSTANCE;
            AudioExtractor audioExtractor = this;
            codec.stop();
            Result.m7003constructorimpl(Unit.INSTANCE);
        } catch (Throwable th8) {
            Result.Companion companion7 = Result.INSTANCE;
            Result.m7003constructorimpl(ResultKt.createFailure(th8));
        }
        codec.release();
        extractor.release();
        output.flush();
        output.close();
        return written.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit decodeToPcm$lambda$0(BufferedOutputStream $output, Ref.LongRef $written, float[] samples, int count) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        byte[] bytes = new byte[count * 2];
        for (int i = 0; i < count; i++) {
            int v = (int) (RangesKt.coerceIn(samples[i], -1.0f, 1.0f) * 32767.0f);
            bytes[i * 2] = (byte) (v & 255);
            bytes[(i * 2) + 1] = (byte) ((v >> 8) & 255);
        }
        $output.write(bytes);
        $written.element += (long) count;
        return Unit.INSTANCE;
    }

    private final int audioTrack(MediaExtractor ex) {
        int trackCount = ex.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String mime = ex.getTrackFormat(i).getString("mime");
            if (mime != null && StringsKt.startsWith$default(mime, "audio/", false, 2, (Object) null)) {
                return i;
            }
        }
        throw new IllegalStateException("Is file me audio track nahi hai");
    }

    /* JADX INFO: compiled from: AudioExtractor.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0003J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J\u0006\u0010\u0019\u001a\u00020\bR \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lapp/dubstudio/pipeline/AudioExtractor$Resampler;", "", "inRate", "", "outRate", "sink", "Lkotlin/Function2;", "", "", "<init>", "(IILkotlin/jvm/functions/Function2;)V", "step", "", "position", "previous", "", "hasPrevious", "", "buffer", "filled", "feed", "samples", "count", "push", "value", "flush", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Resampler {
        private float[] buffer;
        private int filled;
        private boolean hasPrevious;
        private double position;
        private float previous;
        private final Function2<float[], Integer, Unit> sink;
        private final double step;

        /* JADX WARN: Multi-variable type inference failed */
        public Resampler(int inRate, int outRate, Function2<? super float[], ? super Integer, Unit> sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            this.sink = sink;
            this.step = ((double) inRate) / ((double) outRate);
            this.buffer = new float[8192];
        }

        public final void feed(float[] samples, int count) {
            float a;
            Intrinsics.checkNotNullParameter(samples, "samples");
            if (count <= 0) {
                return;
            }
            double pos = this.position;
            while (pos < count) {
                int i = (int) pos;
                float frac = (float) (pos - ((double) i));
                if (i == 0) {
                    a = this.hasPrevious ? this.previous : samples[0];
                } else {
                    a = samples[i - 1];
                }
                float b = samples[i < count ? i : count - 1];
                push(((b - a) * frac) + a);
                pos += this.step;
            }
            this.position = pos - ((double) count);
            this.previous = samples[count - 1];
            this.hasPrevious = true;
        }

        private final void push(float value) {
            if (this.filled == this.buffer.length) {
                this.sink.invoke(this.buffer, Integer.valueOf(this.filled));
                this.buffer = new float[8192];
                this.filled = 0;
            }
            float[] fArr = this.buffer;
            int i = this.filled;
            this.filled = i + 1;
            fArr[i] = value;
        }

        public final void flush() {
            if (this.filled > 0) {
                this.sink.invoke(this.buffer, Integer.valueOf(this.filled));
                this.filled = 0;
            }
        }
    }

    /* JADX INFO: compiled from: AudioExtractor.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lapp/dubstudio/pipeline/AudioExtractor$Companion;", "", "<init>", "()V", "SAMPLE_RATE", "", "readChunk", "", "raf", "Ljava/io/RandomAccessFile;", "index", "chunkSamples", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final float[] readChunk(RandomAccessFile raf, int index, int chunkSamples) throws IOException {
            Intrinsics.checkNotNullParameter(raf, "raf");
            long j = 2;
            long offset = ((long) index) * ((long) chunkSamples) * j;
            raf.seek(offset);
            long available = RangesKt.coerceAtLeast(raf.length() - offset, 0L);
            int frames = (int) RangesKt.coerceAtMost(available / j, chunkSamples);
            if (frames <= 0) {
                return new float[0];
            }
            byte[] bytes = new byte[frames * 2];
            raf.readFully(bytes);
            float[] out = new float[frames];
            for (int i = 0; i < frames; i++) {
                int lo = bytes[i * 2] & UByte.MAX_VALUE;
                int hi = bytes[(i * 2) + 1];
                out[i] = ((short) ((hi << 8) | lo)) / 32768.0f;
            }
            return out;
        }
    }
}
