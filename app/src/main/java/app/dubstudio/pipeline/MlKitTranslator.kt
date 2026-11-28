package app.dubstudio.pipeline

import android.content.Context
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator as MlKitClient
import com.google.mlkit.nl.translate.TranslatorOptions
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeout

/** On-device ML Kit translation; the model is downloaded once and then runs offline. */
class MlKitTranslator(
    context: Context,
    sourceCode: String,
    targetCode: String,
) : Translator {
    private val appContext = context.applicationContext
    private val client: MlKitClient = Translation.getClient(
        TranslatorOptions.Builder()
            .setSourceLanguage(sourceCode)
            .setTargetLanguage(targetCode)
            .build()
    )

    override suspend fun prepare() {
        var firstError: Throwable? = null
        val conditions = listOf(
            DownloadConditions.Builder().build(),
            DownloadConditions.Builder().requireWifi().build(),
        )
        for ((index, condition) in conditions.withIndex()) {
            try {
                withTimeout(MODEL_TIMEOUT_MS) { client.downloadModelIfNeeded(condition).await() }
                return
            } catch (error: Throwable) {
                if (error is kotlinx.coroutines.CancellationException && error !is TimeoutCancellationException) throw error
                if (firstError == null) firstError = error
                if (index == conditions.lastIndex) break
            }
        }
        val cause = firstError?.cause?.message ?: firstError?.message ?: "unknown download error"
        throw IllegalStateException(
            "ML Kit translation model download failed after 90s attempts (any network, then Wi-Fi). " +
                "Cause: $cause. Check internet and update Google Play services, then retry.",
            firstError,
        )
    }

    override suspend fun translate(text: String): String = client.translate(text).await()

    suspend fun selfTest(): String = withTimeout(30_000) { client.translate("hello").await() }

    override fun close() = client.close()

    companion object { private const val MODEL_TIMEOUT_MS = 90_000L }
}
