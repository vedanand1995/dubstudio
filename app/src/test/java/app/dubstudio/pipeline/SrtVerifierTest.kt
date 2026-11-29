package app.dubstudio.pipeline

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SrtVerifierTest {
    @Test
    fun cueInsideAsrWindowMatchesEvenWhenNotAlignedToWindowEdges() {
        val result = SrtVerifier.verifyCue(
            cue = SrtCue(1, 2_000L, 5_000L, "namaste duniya"),
            asrText = "namaste duniya",
            sourceWindowStartMs = 0L,
            sourceWindowEndMs = 12_000L,
            timingThresholdMs = 750L,
            minimumTextSimilarity = 0.25,
        )

        assertTrue(result.textMatches)
        assertTrue(result.timingMatches)
    }

    @Test
    fun smallBoundaryOverrunIsAcceptedWithinTolerance() {
        val result = SrtVerifier.verifyCue(
            cue = SrtCue(1, 11_500L, 12_500L, "namaste"),
            asrText = "namaste",
            sourceWindowStartMs = 0L,
            sourceWindowEndMs = 12_000L,
            timingThresholdMs = 750L,
            minimumTextSimilarity = 0.25,
        )

        assertTrue(result.timingMatches)
    }

    @Test
    fun cueOutsideAsrWindowDoesNotMatchTiming() {
        val result = SrtVerifier.verifyCue(
            cue = SrtCue(1, 12_800L, 13_500L, "namaste"),
            asrText = "namaste",
            sourceWindowStartMs = 0L,
            sourceWindowEndMs = 12_000L,
            timingThresholdMs = 750L,
            minimumTextSimilarity = 0.25,
        )

        assertFalse(result.timingMatches)
    }
}
