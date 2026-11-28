package app.dubstudio.pipeline

import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaFormat
import android.media.MediaMuxer
import android.media.MediaExtractor
import java.io.File
import java.io.FileInputStream
import java.io.IOException
import java.io.RandomAccessFile
import java.nio.ByteBuffer

/**
 * Replaces a video's audio with a 16-bit mono PCM WAV encoded to AAC.
 * Calls are blocking; run off the main thread. The output is removed on failure.
 */
object Mp4Muxer {
    private const val MIME_AAC = "audio/mp4a-latm"
    private const val MIME_VIDEO = "video/"
    private const val TIMEOUT_US = 10_000L
    private const val MAX_WAV_CHUNK_SIZE = 64L * 1024L * 1024L
    private const val MAX_CODEC_BUFFER_SIZE = 1024 * 1024

    /** Muxes [videoFile]'s first video track and replaces all source audio with [wavFile]. */
    @JvmStatic
    @Throws(IOException::class)
    fun mux(videoFile: File, wavFile: File, outputFile: File) {
        require(videoFile.isFile && videoFile.canRead()) { "Video file is missing or unreadable: $videoFile" }
        require(wavFile.isFile && wavFile.canRead()) { "Dubbed WAV is missing or unreadable: $wavFile" }
        val sourcePath = videoFile.canonicalFile
        val outputPath = outputFile.canonicalFile
        require(sourcePath != outputPath) { "Output path must not overwrite the source video" }
        require(wavFile.canonicalFile != outputPath) { "Output path must not overwrite the input WAV" }
        val parent = outputFile.absoluteFile.parentFile
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw IOException("Could not create output directory: $parent")
        }

        var extractor: MediaExtractor? = null
        var encoder: MediaCodec? = null
        var muxer: MediaMuxer? = null
        var muxerStarted = false
        var outputSucceeded = false
        var inputStream: FileInputStream? = null
        try {
            val wav = parseWav(wavFile)
            extractor = MediaExtractor()
            try {
                extractor.setDataSource(videoFile.absolutePath)
            } catch (e: Exception) {
                throw IOException("Could not open source video: ${e.message}", e)
            }
            var videoTrack = -1
            for (i in 0 until extractor.trackCount) {
                val format = extractor.getTrackFormat(i)
                val mime = format.getString(MediaFormat.KEY_MIME) ?: continue
                if (mime.startsWith(MIME_VIDEO)) {
                    videoTrack = i
                    break
                }
            }
            if (videoTrack < 0) throw IOException("Source contains no video track: $videoFile")
            extractor.selectTrack(videoTrack)

            val inputFormat = MediaFormat.createAudioFormat(MIME_AAC, wav.sampleRate, 1)
            inputFormat.setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC)
            inputFormat.setInteger(MediaFormat.KEY_BIT_RATE, 128_000)
            inputFormat.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, minOf(wav.blockAlign * 8192, MAX_CODEC_BUFFER_SIZE))
            encoder = try {
                MediaCodec.createEncoderByType(MIME_AAC)
            } catch (e: Exception) {
                throw IOException("No AAC encoder is available: ${e.message}", e)
            }
            try {
                encoder.configure(inputFormat, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
                encoder.start()
            } catch (e: Exception) {
                throw IOException("Could not configure AAC encoder: ${e.message}", e)
            }
            inputStream = FileInputStream(wavFile)
            inputStream.channel.position(wav.dataOffset)
            var pcmBytesRemaining = wav.dataSize

            muxer = try {
                MediaMuxer(outputFile.absolutePath, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4)
            } catch (e: Exception) {
                throw IOException("Could not create MP4 output: ${e.message}", e)
            }
            val videoFormat = extractor.getTrackFormat(videoTrack)
            val muxVideoTrack = try { muxer.addTrack(videoFormat) } catch (e: Exception) {
                throw IOException("Could not add source video track to MP4: ${e.message}", e)
            }
            var audioTrack = -1
            var inputEof = false
            var encoderEof = false
            var muxerReady = false
            var audioSamples = 0L
            var encodedEndUs = 0L
            val info = MediaCodec.BufferInfo()
            val chunk = ByteArray(minOf(maxOf(wav.blockAlign, 32 * 1024), MAX_CODEC_BUFFER_SIZE))

            // Interleave video samples while feeding and draining AAC; the muxer starts only
            // after encoder output format (AAC CSD) is available.
            while (!encoderEof) {
                if (!inputEof) {
                    val inputIndex = encoder.dequeueInputBuffer(TIMEOUT_US)
                    if (inputIndex >= 0) {
                        val buffer = encoder.getInputBuffer(inputIndex)
                            ?: throw IOException("AAC encoder returned a null input buffer")
                        buffer.clear()
                        val available = minOf(buffer.remaining(), chunk.size)
                        var bytesRead = 0
                        while (bytesRead < available && pcmBytesRemaining > 0L) {
                            val request = minOf((available - bytesRead).toLong(), pcmBytesRemaining).toInt()
                            val n = inputStream.read(chunk, bytesRead, request)
                            if (n < 0) break
                            bytesRead += n
                            pcmBytesRemaining -= n.toLong()
                        }
                        val usableBytes = bytesRead - (bytesRead % wav.blockAlign)
                        if (usableBytes > 0) {
                            buffer.put(chunk, 0, usableBytes)
                            val pts = framesToUs(audioSamples, wav.sampleRate)
                            audioSamples += usableBytes / wav.blockAlign
                            encoder.queueInputBuffer(inputIndex, 0, usableBytes, pts, 0)
                        } else {
                            inputEof = true
                            val pts = framesToUs(audioSamples, wav.sampleRate)
                            encoder.queueInputBuffer(inputIndex, 0, 0, pts, MediaCodec.BUFFER_FLAG_END_OF_STREAM)
                        }
                    }
                }

                when (val outIndex = encoder.dequeueOutputBuffer(info, TIMEOUT_US)) {
                    MediaCodec.INFO_TRY_AGAIN_LATER -> Unit
                    MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> {
                        if (muxerReady) throw IOException("AAC encoder changed output format more than once")
                        audioTrack = try { muxer.addTrack(encoder.outputFormat) } catch (e: Exception) {
                            throw IOException("Could not add encoded audio track: ${e.message}", e)
                        }
                        try {
                            muxer.start()
                            muxerStarted = true
                            muxerReady = true
                        } catch (e: Exception) {
                            throw IOException("Could not start MP4 muxer: ${e.message}", e)
                        }
                    }
                    else -> if (outIndex >= 0) {
                        val encoded = encoder.getOutputBuffer(outIndex)
                            ?: throw IOException("AAC encoder returned a null output buffer")
                        if (info.size > 0 && muxerReady && (info.flags and MediaCodec.BUFFER_FLAG_CODEC_CONFIG) == 0) {
                            encoded.position(info.offset)
                            encoded.limit(info.offset + info.size)
                            // Video must be written first only insofar as the muxer accepts tracks;
                            // timestamps remain independently ordered within each track.
                            muxer.writeSampleData(audioTrack, encoded, info)
                            encodedEndUs = maxOf(encodedEndUs, info.presentationTimeUs)
                        }
                        val eos = (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0
                        encoder.releaseOutputBuffer(outIndex, false)
                        if (eos) encoderEof = true
                    }
                }
                if (muxerReady) {
                    copyAvailableVideo(extractor, muxer, muxVideoTrack, encodedEndUs, encoderEof)
                }
            }
            if (!muxerReady) throw IOException("AAC encoder ended without an output format")
            // Drain all remaining video samples (including video longer than the dub).
            copyAvailableVideo(extractor, muxer, muxVideoTrack, Long.MAX_VALUE, true)
            outputSucceeded = true
        } catch (e: IOException) {
            throw e
        } catch (e: Exception) {
            throw IOException("MP4 muxing failed: ${e.message ?: e.javaClass.simpleName}", e)
        } finally {
            try { inputStream?.close() } catch (_: Exception) { }
            try { encoder?.stop() } catch (_: Exception) { }
            try { encoder?.release() } catch (_: Exception) { }
            try { extractor?.release() } catch (_: Exception) { }
            try { if (muxerStarted) muxer?.stop() } catch (_: Exception) { }
            try { muxer?.release() } catch (_: Exception) { }
            if (!outputSucceeded && outputFile.exists() && !outputFile.delete()) {
                // Retain the original failure as primary; best-effort cleanup is intentional.
            }
        }
    }

    private data class WavInfo(val sampleRate: Int, val blockAlign: Int, val dataOffset: Long, val dataSize: Long)

    /** Supports RIFF/WAVE PCM integer mono 16-bit files, including ancillary chunks and odd padding. */
    private fun parseWav(file: File): WavInfo {
        RandomAccessFile(file, "r").use { raf ->
            if (raf.length() < 12) throw IOException("WAV header is truncated")
            if (readAscii(raf, 4) != "RIFF") throw IOException("Unsupported WAV: expected RIFF container")
            readU32(raf) // RIFF size
            if (readAscii(raf, 4) != "WAVE") throw IOException("Unsupported WAV: expected WAVE form")
            var format: Int? = null
            var channels: Int? = null
            var sampleRate: Long? = null
            var bits: Int? = null
            var blockAlign: Int? = null
            var dataOffset: Long? = null
            var dataSize: Long? = null
            while (raf.filePointer + 8 <= raf.length()) {
                val id = readAscii(raf, 4)
                val size = readU32(raf)
                val start = raf.filePointer
                if (size > MAX_WAV_CHUNK_SIZE && id != "data") throw IOException("WAV chunk '$id' is unreasonably large")
                if (start + size > raf.length()) throw IOException("WAV chunk '$id' extends beyond end of file")
                when (id) {
                    "fmt " -> {
                        if (size < 16) throw IOException("WAV fmt chunk is too short")
                        format = readU16(raf)
                        channels = readU16(raf)
                        sampleRate = readU32(raf)
                        readU32(raf) // byte rate
                        blockAlign = readU16(raf)
                        bits = readU16(raf)
                    }
                    "data" -> if (dataOffset == null) { dataOffset = start; dataSize = size }
                }
                raf.seek(start + size + (size and 1L))
            }
            if (format != 1 || channels != 1 || bits != 16) {
                throw IOException("Dubbed WAV must be uncompressed PCM, mono, 16-bit (found format=$format, channels=$channels, bits=$bits)")
            }
            val rate = sampleRate ?: throw IOException("WAV has no fmt chunk")
            if (rate !in 8_000L..192_000L) throw IOException("Unsupported WAV sample rate: $rate Hz")
            val align = blockAlign ?: throw IOException("WAV has no block alignment")
            if (align != 2) throw IOException("Unsupported WAV block alignment: $align")
            val offset = dataOffset ?: throw IOException("WAV has no data chunk")
            val bytes = dataSize ?: 0L
            if (bytes % align != 0L) throw IOException("WAV data ends with an incomplete PCM frame")
            return WavInfo(rate.toInt(), align, offset, bytes)
        }
    }

    private fun copyAvailableVideo(
        extractor: MediaExtractor,
        muxer: MediaMuxer,
        muxTrack: Int,
        audioUntilUs: Long,
        flushAll: Boolean
    ) {
        val buffer = ByteBuffer.allocateDirect(MAX_CODEC_BUFFER_SIZE)
        while (true) {
            val pts = extractor.sampleTime
            if (pts < 0L) return
            if (!flushAll && audioUntilUs > 0L && pts > audioUntilUs) return
            buffer.clear()
            val size = extractor.readSampleData(buffer, 0)
            if (size < 0) return
            if (size > buffer.capacity()) throw IOException("Video sample exceeds bounded mux buffer ($size bytes)")
            val info = MediaCodec.BufferInfo().apply {
                set(0, size, pts, extractor.sampleFlags)
            }
            muxer.writeSampleData(muxTrack, buffer, info)
            if (!extractor.advance()) return
        }
    }

    private fun framesToUs(frames: Long, sampleRate: Int): Long = frames * 1_000_000L / sampleRate
    private fun readAscii(raf: RandomAccessFile, count: Int): String {
        val bytes = ByteArray(count)
        raf.readFully(bytes)
        return String(bytes, Charsets.US_ASCII)
    }
    private fun readU16(raf: RandomAccessFile): Int {
        val a = raf.readUnsignedByte()
        val b = raf.readUnsignedByte()
        return a or (b shl 8)
    }
    private fun readU32(raf: RandomAccessFile): Long {
        val a = raf.readUnsignedByte().toLong()
        val b = raf.readUnsignedByte().toLong()
        val c = raf.readUnsignedByte().toLong()
        val d = raf.readUnsignedByte().toLong()
        return a or (b shl 8) or (c shl 16) or (d shl 24)
    }
}
