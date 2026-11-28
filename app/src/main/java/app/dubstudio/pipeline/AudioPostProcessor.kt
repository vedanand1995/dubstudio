package app.dubstudio.pipeline

import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/** Small deterministic helpers shared by the offline dubbing pipeline. */
object TextCleanup {
    data class Result(val text: String, val repeatedFraction: Double)

    /** Collapses exact repeated sentences while preserving their first occurrence. */
    fun collapseRepeatedSentences(input: String): Result {
        val parts = input.trim()
            .split(Regex("(?<=[.!?।])\\s+|\\n+"))
            .map { it.trim() }
            .filter { it.isNotEmpty() }
        if (parts.isEmpty()) return Result("", 0.0)

        val seen = HashSet<String>()
        val unique = ArrayList<String>(parts.size)
        for (part in parts) {
            val key = part.lowercase().replace(Regex("[^\\p{L}\\p{N}]+"), " ").trim()
            if (key.isNotEmpty() && seen.add(key)) unique += part
        }
        val repeated = (parts.size - unique.size).toDouble() / parts.size
        return Result(unique.joinToString(" "), repeated)
    }

    /** Splits translated text into utterances suitable for single-sentence TTS. */
    fun sentences(input: String): List<String> = input.trim()
        .split(Regex("(?<=[.!?।])\\s+|\\n+"))
        .map { it.trim() }
        .filter { it.isNotEmpty() }
}

object AudioPostProcessor {
    /** Linear resampling used as a duration fit; speed is clamped to 0.75x..1.35x. */
    fun fitDuration(samples: FloatArray, targetFrames: Int): FloatArray {
        if (samples.isEmpty() || targetFrames <= 0) return FloatArray(0)
        val maximumSourceFrames = (targetFrames * 1.35).roundToInt().coerceAtLeast(1)
        val source = if (samples.size > maximumSourceFrames) samples.copyOf(maximumSourceFrames) else samples
        val requestedSpeed = source.size.toDouble() / targetFrames
        val speed = requestedSpeed.coerceIn(0.75, 1.35)
        val outputLength = (source.size / speed).roundToInt().coerceIn(1, targetFrames)
        if (outputLength == source.size) return source.copyOf()
        if (outputLength == 1) return floatArrayOf(source[0])
        val result = FloatArray(outputLength)
        val step = (source.size - 1).toDouble() / (outputLength - 1)
        for (i in result.indices) {
            val position = i * step
            val left = position.toInt().coerceIn(0, source.lastIndex)
            val right = min(left + 1, source.lastIndex)
            val fraction = (position - left).toFloat()
            result[i] = source[left] + (source[right] - source[left]) * fraction
        }
        return result
    }

    /** Resamples a mono signal to a new sample rate using linear interpolation. */
    fun resample(samples: FloatArray, sourceRate: Int, targetRate: Int): FloatArray {
        if (samples.isEmpty() || sourceRate <= 0 || targetRate <= 0) return FloatArray(0)
        if (sourceRate == targetRate) return samples.copyOf()
        val size = (samples.size.toDouble() * targetRate / sourceRate).roundToInt().coerceAtLeast(1)
        val result = FloatArray(size)
        val step = sourceRate.toDouble() / targetRate
        for (i in result.indices) {
            val position = i * step
            val left = position.toInt().coerceIn(0, samples.lastIndex)
            val right = min(left + 1, samples.lastIndex)
            val fraction = (position - left).toFloat()
            result[i] = samples[left] + (samples[right] - samples[left]) * fraction
        }
        return result
    }

    /** Mixes source audio under narration, peak-normalizes to -1 dB, then applies 8 ms fades. */
    fun mixNormalizeAndFade(
        narration: FloatArray,
        background: FloatArray,
        backgroundPercent: Int,
        sampleRate: Int,
        frameCount: Int,
    ): FloatArray {
        if (frameCount <= 0) return FloatArray(0)
        val output = FloatArray(frameCount)
        val copyCount = min(narration.size, frameCount)
        if (copyCount > 0) System.arraycopy(narration, 0, output, 0, copyCount)
        val lineFadeFrames = min(copyCount / 2, (sampleRate * 0.008).roundToInt().coerceAtLeast(1))
        for (i in 0 until lineFadeFrames) {
            output[i] *= (i + 1f) / lineFadeFrames
            output[copyCount - 1 - i] *= i.toFloat() / lineFadeFrames
        }
        val gain = backgroundPercent.coerceIn(0, 50) / 100f
        if (gain > 0f) {
            val bgCount = min(background.size, frameCount)
            for (i in 0 until bgCount) output[i] += background[i] * gain
        }

        var peak = 0f
        for (value in output) peak = max(peak, abs(value))
        if (peak > 0f) {
            val scale = 0.8912509f / peak
            for (i in output.indices) output[i] = (output[i] * scale).coerceIn(-0.8912509f, 0.8912509f)
        }

        val fadeFrames = min(frameCount / 2, (sampleRate * 0.008).roundToInt().coerceAtLeast(1))
        for (i in 0 until fadeFrames) {
            val gainIn = (i + 1f) / fadeFrames
            val gainOut = i.toFloat() / fadeFrames
            output[i] *= gainIn
            output[frameCount - 1 - i] *= gainOut
        }
        return output
    }
}
