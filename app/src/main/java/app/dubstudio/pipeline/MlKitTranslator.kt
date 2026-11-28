package app.dubstudio.pipeline

import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator as MlKitClient
import com.google.mlkit.nl.translate.TranslatorOptions
import kotlinx.coroutines.tasks.await

/**
 * On-device translation with ML Kit.
 *
 * The language model is downloaded once (needs internet the first time), after
 * that every translation runs on the phone with no network and no cost.
 */
class MlKitTranslator(sourceCode: String, targetCode: String) : Translator {

    private val client: MlKitClient = Translation.getClient(
        TranslatorOptions.Builder()
            .setSourceLanguage(sourceCode)
            .setTargetLanguage(targetCode)
            .build()
    )

    override suspend fun prepare() {
        client.downloadModelIfNeeded(DownloadConditions.Builder().build()).await()
    }

    override suspend fun translate(text: String): String = client.translate(text).await()

    override fun close() = client.close()
}
