package app.dubstudio.pipeline

import java.io.Closeable
import java.io.File
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder

/** 16-bit mono PCM WAV written straight to disk, so long dubs never sit in RAM. */
class WavWriter(
    file: File,
    private val sampleRate: Int,
    resumeFrames: Long = 0L,
) : Closeable {

    private val raf = RandomAccessFile(file, "rw")
    private var frames = 0L

    init {
        require(sampleRate > 0) { "Invalid WAV sample rate: $sampleRate" }
        if (resumeFrames <= 0L) {
            raf.setLength(0)
            raf.write(header(0))
        } else {
            val expectedLength = HEADER_SIZE + resumeFrames * 2L
            require(file.exists() && file.length() >= expectedLength) {
                "Partial WAV is shorter than its checkpoint (${file.length()} < $expectedLength bytes)"
            }
            frames = resumeFrames
            // Drop audio beyond the last durable job.json checkpoint.
            raf.setLength(expectedLength)
            raf.seek(0)
            raf.write(header(frames * 2L))
            raf.seek(expectedLength)
        }
    }

    fun write(samples: FloatArray, count: Int = samples.size) {
        if (count <= 0) return
        require(count <= samples.size) { "WAV write count exceeds the sample buffer" }
        val bb = ByteBuffer.allocate(count * 2).order(ByteOrder.LITTLE_ENDIAN)
        for (i in 0 until count) {
            val v = (samples[i].coerceIn(-1f, 1f) * 32767f).toInt()
            bb.putShort(v.toShort())
        }
        raf.seek(HEADER_SIZE + frames * 2)
        raf.write(bb.array())
        frames += count
    }

    /** Writes silence up to [totalFrames] so the dub keeps the source duration. */
    fun padTo(totalFrames: Long) {
        val silence = FloatArray(8192)
        while (frames < totalFrames) {
            val n = minOf(8192L, totalFrames - frames).toInt()
            write(silence, n)
        }
    }

    /** Commit the WAV header and PCM bytes before atomically advancing job.json. */
    fun checkpoint() {
        raf.seek(0)
        raf.write(header(frames * 2L))
        raf.fd.sync()
        raf.seek(HEADER_SIZE + frames * 2L)
    }

    override fun close() {
        try {
            raf.seek(0)
            raf.write(header(frames * 2))
            raf.fd.sync()
        } finally {
            raf.close()
        }
    }

    private fun header(dataBytes: Long): ByteArray {
        val bb = ByteBuffer.allocate(HEADER_SIZE.toInt()).order(ByteOrder.LITTLE_ENDIAN)
        val byteRate = sampleRate * 2
        bb.put("RIFF".toByteArray())
        bb.putInt((36 + dataBytes).toInt())
        bb.put("WAVE".toByteArray())
        bb.put("fmt ".toByteArray())
        bb.putInt(16)
        bb.putShort(1)               // PCM
        bb.putShort(1)               // mono
        bb.putInt(sampleRate)
        bb.putInt(byteRate)
        bb.putShort(2)               // block align
        bb.putShort(16)              // bits per sample
        bb.put("data".toByteArray())
        bb.putInt(dataBytes.toInt())
        return bb.array()
    }

    private companion object {
        const val HEADER_SIZE = 44L
    }
}
