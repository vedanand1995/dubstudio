package app.dubstudio.pipeline

import android.media.MediaCodec
import android.media.MediaExtractor
import android.media.MediaFormat
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileOutputStream

/**
 * Decodes any audio/video file the phone can play into a raw mono 16 kHz
 * 16-bit PCM file on disk.
 *
 * It streams: one codec buffer is in memory at a time, never the whole film.
 * (Holding a two hour film as FloatArray needs about 460 MB and gets the app
 * killed on most phones.)
 */
class AudioExtractor(private val file: File) {

    data class Info(val sampleRate: Int, val channels: Int, val durationUs: Long)

    fun probe(): Info {
        val ex = MediaExtractor()
        try {
            ex.setDataSource(file.absolutePath)
            val track = audioTrack(ex)
            val f = ex.getTrackFormat(track)
            return Info(
                sampleRate = f.getInteger(MediaFormat.KEY_SAMPLE_RATE),
                channels = f.getInteger(MediaFormat.KEY_CHANNEL_COUNT),
                durationUs = f.getLong(MediaFormat.KEY_DURATION),
            )
        } finally {
            ex.release()
        }
    }

    /** Writes raw little-endian 16-bit mono 16 kHz samples to [out]; returns the frame count. */
    fun decodeToPcm(out: File): Long {
        val extractor = MediaExtractor()
        extractor.setDataSource(file.absolutePath)
        val track = audioTrack(extractor)
        extractor.selectTrack(track)
        val format = extractor.getTrackFormat(track)
        val mime = format.getString(MediaFormat.KEY_MIME)
            ?: throw IllegalStateException("Audio track ka MIME type nahi mila")
        val inRate = format.getInteger(MediaFormat.KEY_SAMPLE_RATE)
        val channels = format.getInteger(MediaFormat.KEY_CHANNEL_COUNT)

        val output = BufferedOutputStream(FileOutputStream(out), 256 * 1024)
        var written = 0L
        val resampler = Resampler(inRate, SAMPLE_RATE) { samples, count ->
            val bytes = ByteArray(count * 2)
            for (i in 0 until count) {
                val v = (samples[i].coerceIn(-1f, 1f) * 32767f).toInt()
                bytes[i * 2] = (v and 0xFF).toByte()
                bytes[i * 2 + 1] = ((v shr 8) and 0xFF).toByte()
            }
            output.write(bytes)
            written += count
        }

        val codec = MediaCodec.createDecoderByType(mime)
        codec.configure(format, null, null, 0)
        codec.start()

        val info = MediaCodec.BufferInfo()
        var inputDone = false
        var outputDone = false

        try {
            while (!outputDone) {
                if (!inputDone) {
                    val inIndex = codec.dequeueInputBuffer(10_000)
                    if (inIndex >= 0) {
                        val buffer = codec.getInputBuffer(inIndex)
                        val size = if (buffer != null) extractor.readSampleData(buffer, 0) else -1
                        if (size < 0) {
                            codec.queueInputBuffer(
                                inIndex, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM
                            )
                            inputDone = true
                        } else {
                            codec.queueInputBuffer(inIndex, 0, size, extractor.sampleTime, 0)
                            extractor.advance()
                        }
                    }
                }

                var outIndex = codec.dequeueOutputBuffer(info, 10_000)
                while (outIndex >= 0) {
                    val buffer = codec.getOutputBuffer(outIndex)
                    if (buffer != null && info.size > 0) {
                        buffer.position(info.offset)
                        buffer.limit(info.offset + info.size)
                        val shorts = buffer.asShortBuffer()
                        val total = shorts.remaining()
                        val mono = FloatArray(total / channels + 1)
                        var n = 0
                        while (shorts.hasRemaining()) {
                            var sum = 0f
                            for (c in 0 until channels) {
                                if (shorts.hasRemaining()) sum += shorts.get() / 32768f
                            }
                            mono[n++] = sum / channels
                        }
                        resampler.feed(mono, n)
                    }
                    codec.releaseOutputBuffer(outIndex, false)
                    if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) {
                        outputDone = true
                        break
                    }
                    outIndex = codec.dequeueOutputBuffer(info, 0)
                }
            }
            resampler.flush()
        } finally {
            runCatching { codec.stop() }
            codec.release()
            extractor.release()
            output.flush()
            output.close()
        }
        return written
    }

    private fun audioTrack(ex: MediaExtractor): Int {
        for (i in 0 until ex.trackCount) {
            val mime = ex.getTrackFormat(i).getString(MediaFormat.KEY_MIME) ?: continue
            if (mime.startsWith("audio/")) return i
        }
        throw IllegalStateException("Is file me audio track nahi hai")
    }

    /** Linear interpolation resampler; emits whatever it has, no fixed chunk size. */
    private class Resampler(
        inRate: Int,
        outRate: Int,
        private val sink: (FloatArray, Int) -> Unit,
    ) {
        private val step = inRate.toDouble() / outRate.toDouble()
        private var position = 0.0
        private var previous = 0f
        private var hasPrevious = false
        private var buffer = FloatArray(8192)
        private var filled = 0

        fun feed(samples: FloatArray, count: Int) {
            if (count <= 0) return
            var pos = position
            while (pos < count) {
                val i = pos.toInt()
                val frac = (pos - i).toFloat()
                val a = if (i == 0) (if (hasPrevious) previous else samples[0]) else samples[i - 1]
                val b = samples[if (i < count) i else count - 1]
                push(a + (b - a) * frac)
                pos += step
            }
            position = pos - count
            previous = samples[count - 1]
            hasPrevious = true
        }

        private fun push(value: Float) {
            if (filled == buffer.size) {
                sink(buffer, filled)
                buffer = FloatArray(8192)
                filled = 0
            }
            buffer[filled++] = value
        }

        fun flush() {
            if (filled > 0) {
                sink(buffer, filled)
                filled = 0
            }
        }
    }

    companion object {
        const val SAMPLE_RATE = 16000

        /** Reads chunk [index] of [chunkSamples] frames from a raw PCM file as floats. */
        fun readChunk(raf: java.io.RandomAccessFile, index: Int, chunkSamples: Int): FloatArray {
            val offset = index.toLong() * chunkSamples * 2
            raf.seek(offset)
            val available = (raf.length() - offset).coerceAtLeast(0)
            val frames = (available / 2).coerceAtMost(chunkSamples.toLong()).toInt()
            if (frames <= 0) return FloatArray(0)
            val bytes = ByteArray(frames * 2)
            raf.readFully(bytes)
            val out = FloatArray(frames)
            for (i in 0 until frames) {
                val lo = bytes[i * 2].toInt() and 0xFF
                val hi = bytes[i * 2 + 1].toInt()
                out[i] = ((hi shl 8) or lo).toShort() / 32768f
            }
            return out
        }
    }
}
