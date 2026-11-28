package app.dubstudio.pipeline

import java.text.Normalizer
import java.util.Locale

/** A parsed SRT cue. Times are milliseconds from the start of the media. */
data class SrtCue(
    val index: Int,
    val startMs: Long,
    val endMs: Long,
    val text: String
)

data class SrtParseError(val blockNumber: Int, val message: String, val source: String)

data class SrtParseResult(val cues: List<SrtCue>, val errors: List<SrtParseError>)

/**
 * Verifier-only outcome. This type intentionally has no transcript/replacement field: SRT text is
 * only ever exposed as expectedText for comparison with recognizedText.
 */
data class SrtCueVerification(
    val cueIndex: Int,
    val expectedText: String,
    val recognizedText: String,
    val textSimilarity: Double,
    val textMatches: Boolean,
    val startOffsetMs: Long,
    val endOffsetMs: Long,
    val timingMatches: Boolean
)

data class SrtVerificationResult(
    val verifications: List<SrtCueVerification>,
    val errors: List<SrtParseError>
)

/** Pure Kotlin SRT parser and ASR-cue verifier; it never produces or substitutes a transcript. */
object SrtVerifier {
    const val ASR_WINDOW_DURATION_MS: Long = 12_000L

    private val timestampPattern = Regex("^(\\d{2,}):(\\d{2}):(\\d{2}),(\\d{3})$")
    private val timingLinePattern = Regex("^\\s*(\\d{2,}:\\d{2}:\\d{2},\\d{3})\\s*-->\\s*(\\d{2,}:\\d{2}:\\d{2},\\d{3})(?:\\s+.*)?$")

    /** Parse standard SRT blocks, allowing an optional numeric index and multiline cue text. */
    fun parse(srt: String): SrtParseResult {
        val cues = mutableListOf<SrtCue>()
        val errors = mutableListOf<SrtParseError>()
        val blocks = srt.trim().split(Regex("\\r?\\n[ \\t]*\\r?\\n"))
        var implicitIndex = 1

        for ((blockOffset, rawBlock) in blocks.withIndex()) {
            val lines = rawBlock.trim().lines().map { it.trimEnd('\r') }
            if (lines.all { it.isBlank() }) continue
            var cursor = 0
            var cueIndex = implicitIndex
            if (lines[cursor].trim().matches(Regex("\\d+"))) {
                val parsedIndex = lines[cursor].trim().toIntOrNull()
                if (parsedIndex == null) {
                    errors += SrtParseError(blockOffset + 1, "Cue index is out of range", rawBlock)
                    continue
                }
                cueIndex = parsedIndex
                cursor++
            }
            if (cursor >= lines.size) {
                errors += SrtParseError(blockOffset + 1, "Missing cue timing line", rawBlock)
                continue
            }
            val timing = timingLinePattern.matchEntire(lines[cursor].trim())
            if (timing == null) {
                errors += SrtParseError(blockOffset + 1, "Malformed or missing timing line", rawBlock)
                continue
            }
            val start = parseTimestamp(timing.groupValues[1])
            val end = parseTimestamp(timing.groupValues[2])
            if (start == null || end == null || end < start) {
                errors += SrtParseError(blockOffset + 1, "Invalid timestamp or cue end precedes cue start", rawBlock)
                continue
            }
            val textLines = lines.drop(cursor + 1).map { it.trim() }.filter { it.isNotEmpty() }
            if (textLines.isEmpty()) {
                errors += SrtParseError(blockOffset + 1, "Cue has no text", rawBlock)
                continue
            }
            cues += SrtCue(cueIndex, start, end, textLines.joinToString("\n"))
            implicitIndex = maxOf(implicitIndex + 1, cueIndex + 1)
        }
        return SrtParseResult(cues, errors)
    }

    /**
     * Verify one cue against ASR output for its corresponding 12-second window. The cue's times
     * are compared with [sourceWindowStartMs, sourceWindowEndMs]; offsets are cue minus window.
     */
    fun verifyCue(
        cue: SrtCue,
        asrText: String,
        sourceWindowStartMs: Long,
        sourceWindowEndMs: Long,
        timingThresholdMs: Long = 500L,
        minimumTextSimilarity: Double = 0.75
    ): SrtCueVerification {
        require(sourceWindowEndMs - sourceWindowStartMs == ASR_WINDOW_DURATION_MS) {
            "ASR source window must be exactly $ASR_WINDOW_DURATION_MS ms"
        }
        require(timingThresholdMs >= 0) { "timingThresholdMs must be non-negative" }
        require(minimumTextSimilarity in 0.0..1.0) { "minimumTextSimilarity must be between 0 and 1" }

        val startOffset = cue.startMs - sourceWindowStartMs
        val endOffset = cue.endMs - sourceWindowEndMs
        val similarity = tokenF1(normalizeText(cue.text), normalizeText(asrText))
        return SrtCueVerification(
            cueIndex = cue.index,
            expectedText = cue.text,
            recognizedText = asrText,
            textSimilarity = similarity,
            textMatches = similarity >= minimumTextSimilarity,
            startOffsetMs = startOffset,
            endOffsetMs = endOffset,
            timingMatches = absLong(startOffset) <= timingThresholdMs && absLong(endOffset) <= timingThresholdMs
        )
    }

    /** Parse and verify each cue using a callback that supplies its recognized ASR text. */
    fun verify(
        srt: String,
        sourceWindowStartMs: Long,
        sourceWindowEndMs: Long,
        recognizedTextForCue: (SrtCue) -> String,
        timingThresholdMs: Long = 500L,
        minimumTextSimilarity: Double = 0.75
    ): SrtVerificationResult {
        val parsed = parse(srt)
        val results = parsed.cues.map { cue ->
            verifyCue(cue, recognizedTextForCue(cue), sourceWindowStartMs, sourceWindowEndMs,
                timingThresholdMs, minimumTextSimilarity)
        }
        return SrtVerificationResult(results, parsed.errors)
    }

    /** Unicode NFC, case-folding, and punctuation/whitespace-insensitive token normalization. */
    fun normalizeText(text: String): String {
        val canonical = Normalizer.normalize(text, Normalizer.Form.NFC).lowercase(Locale.ROOT)
        return canonical.split(Regex("[^\\p{L}\\p{N}]+"))
            .filter { it.isNotEmpty() }
            .joinToString(" ")
    }

    private fun tokenF1(expected: String, recognized: String): Double {
        val left = expected.split(' ').filter { it.isNotEmpty() }.groupingBy { it }.eachCount().toMutableMap()
        val right = recognized.split(' ').filter { it.isNotEmpty() }.groupingBy { it }.eachCount().toMutableMap()
        val leftCount = left.values.sum()
        val rightCount = right.values.sum()
        if (leftCount == 0 && rightCount == 0) return 1.0
        if (leftCount == 0 || rightCount == 0) return 0.0
        var overlap = 0
        for ((token, count) in left) overlap += minOf(count, right[token] ?: 0)
        val precision = overlap.toDouble() / rightCount
        val recall = overlap.toDouble() / leftCount
        return if (precision + recall == 0.0) 0.0 else 2.0 * precision * recall / (precision + recall)
    }

    private fun parseTimestamp(value: String): Long? {
        val m = timestampPattern.matchEntire(value) ?: return null
        val hours = m.groupValues[1].toLongOrNull() ?: return null
        val minutes = m.groupValues[2].toLongOrNull() ?: return null
        val seconds = m.groupValues[3].toLongOrNull() ?: return null
        val millis = m.groupValues[4].toLongOrNull() ?: return null
        if (minutes > 59 || seconds > 59) return null
        return try {
            Math.addExact(Math.addExact(Math.multiplyExact(hours, 3_600_000L), minutes * 60_000L), seconds * 1_000L + millis)
        } catch (_: ArithmeticException) {
            null
        }
    }

    private fun absLong(value: Long): Long = if (value == Long.MIN_VALUE) Long.MAX_VALUE else kotlin.math.abs(value)
}
