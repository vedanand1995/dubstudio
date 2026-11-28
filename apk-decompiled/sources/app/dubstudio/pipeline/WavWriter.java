package app.dubstudio.pipeline;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: WavWriter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0007J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lapp/dubstudio/pipeline/WavWriter;", "Ljava/io/Closeable;", "file", "Ljava/io/File;", "sampleRate", "", "startFrames", "", "<init>", "(Ljava/io/File;IJ)V", "raf", "Ljava/io/RandomAccessFile;", "frames", "write", "", "samples", "", "count", "padTo", "totalFrames", "close", "header", "", "dataBytes", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WavWriter implements Closeable {

    @Deprecated
    public static final long HEADER_SIZE = 44;
    private long frames;
    private final RandomAccessFile raf;
    private final int sampleRate;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public WavWriter(File file, int sampleRate, long startFrames) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        this.sampleRate = sampleRate;
        this.raf = new RandomAccessFile(file, "rw");
        this.frames = startFrames;
        if (startFrames != 0) {
            return;
        }
        this.raf.setLength(0L);
        this.raf.write(header(0L));
    }

    public /* synthetic */ WavWriter(File file, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, i, (i2 & 4) != 0 ? 0L : j);
    }

    public static /* synthetic */ void write$default(WavWriter wavWriter, float[] fArr, int i, int i2, Object obj) throws IOException {
        if ((i2 & 2) != 0) {
            i = fArr.length;
        }
        wavWriter.write(fArr, i);
    }

    public final void write(float[] samples, int count) throws IOException {
        Intrinsics.checkNotNullParameter(samples, "samples");
        if (count <= 0) {
            return;
        }
        ByteBuffer bb = ByteBuffer.allocate(count * 2).order(ByteOrder.LITTLE_ENDIAN);
        for (int i = 0; i < count; i++) {
            int v = (int) (RangesKt.coerceIn(samples[i], -1.0f, 1.0f) * 32767.0f);
            bb.putShort((short) v);
        }
        this.raf.seek((this.frames * ((long) 2)) + 44);
        this.raf.write(bb.array());
        this.frames += (long) count;
    }

    public final void padTo(long totalFrames) throws IOException {
        float[] silence = new float[8192];
        while (this.frames < totalFrames) {
            int n = (int) Math.min(8192L, totalFrames - this.frames);
            write(silence, n);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.raf.seek(0L);
            this.raf.write(header(this.frames * ((long) 2)));
        } finally {
            this.raf.close();
        }
    }

    private final byte[] header(long dataBytes) {
        ByteBuffer bb = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
        int byteRate = this.sampleRate * 2;
        byte[] bytes = "RIFF".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        bb.put(bytes);
        bb.putInt((int) (((long) 36) + dataBytes));
        byte[] bytes2 = "WAVE".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        bb.put(bytes2);
        byte[] bytes3 = "fmt ".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        bb.put(bytes3);
        bb.putInt(16);
        bb.putShort((short) 1);
        bb.putShort((short) 1);
        bb.putInt(this.sampleRate);
        bb.putInt(byteRate);
        bb.putShort((short) 2);
        bb.putShort((short) 16);
        byte[] bytes4 = "data".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
        bb.put(bytes4);
        bb.putInt((int) dataBytes);
        byte[] bArrArray = bb.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    /* JADX INFO: compiled from: WavWriter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lapp/dubstudio/pipeline/WavWriter$Companion;", "", "<init>", "()V", "HEADER_SIZE", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
