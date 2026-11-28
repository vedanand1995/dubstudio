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

/** Autocorrelation-based F0 estimate for a short source-audio window. */
object SpeechPitchEstimator {
    fun estimateHz(samples: FloatArray, sampleRate: Int = AudioExtractor.SAMPLE_RATE): Float? {
        val win = (sampleRate * 0.04f).toInt().coerceAtLeast(1)
        if (samples.size < win * 2 || sampleRate <= 0) return null
        var bestStart = 0
        var bestEnergy = 0f
        for (start in 0..samples.size - win step win) {
            var energy = 0f
            for (i in start until start + win) energy += kotlin.math.abs(samples[i])
            if (energy > bestEnergy) { bestEnergy = energy; bestStart = start }
        }
        if (bestEnergy < win * 0.002f) return null
        val minLag = (sampleRate / 350).coerceAtLeast(1)
        val maxLag = minOf(sampleRate / 70, win - 1)
        var bestLag = 0
        var bestCorr = 0f
        var energyA = 0f
        var energyB = 0f
        for (lag in minLag..maxLag) {
            var corr = 0f
            energyA = 0f
            energyB = 0f
            for (i in 0 until win - lag) {
                val a = samples[bestStart + i]
                val b = samples[bestStart + i + lag]
                corr += a * b
                energyA += a * a
                energyB += b * b
            }
            val normalized = if (energyA <= 0f || energyB <= 0f) 0f else corr / kotlin.math.sqrt(energyA * energyB)
            if (normalized > bestCorr) { bestCorr = normalized; bestLag = lag }
        }
        if (bestLag == 0 || bestCorr < 0.12f) return null
        return sampleRate.toFloat() / bestLag
    }

    /** Unknown/unvoiced lines default to the female voice rather than skipping speech. */
    fun isFemale(samples: FloatArray, thresholdHz: Float = 165f): Boolean =
        (estimateHz(samples) ?: thresholdHz) >= thresholdHz
}
