package app.dubstudio.pipeline

import org.json.JSONObject
import java.util.Locale

/** Minimal greedy SentencePiece tokenizer for HF tokenizer.json files with a unigram vocab. */
internal class MtTokenizer(jsonText: String) {
    private val tokens: List<String>
    private val tokenIds: Map<String, Int>
    private val unknownId: Int
    private val eosId: Int?

    init {
        val root = JSONObject(jsonText)
        val model = root.optJSONObject("model")
            ?: throw IllegalArgumentException("Unsupported tokenizer.json: missing model object")
        val type = model.optString("type", "")
        if (type.isNotEmpty() && type != "Unigram") {
            throw IllegalArgumentException("Unsupported tokenizer model '$type'; only Unigram SentencePiece vocabularies are supported")
        }
        val vocab = model.optJSONArray("vocab")
            ?: throw IllegalArgumentException("Unsupported tokenizer.json: model.vocab array is required")
        val list = ArrayList<String>(vocab.length())
        val map = HashMap<String, Int>(vocab.length())
        for (i in 0 until vocab.length()) {
            val entry = vocab.optJSONArray(i)
                ?: throw IllegalArgumentException("Unsupported tokenizer.json: vocab[$i] is not a [piece, score] entry")
            val piece = entry.optString(0, "")
            if (piece.isEmpty()) throw IllegalArgumentException("Unsupported tokenizer.json: empty piece at $i")
            list += piece
            map[piece] = i
        }
        tokens = list
        tokenIds = map
        unknownId = model.optInt("unk_id", map["<unk>"] ?: 1)
        if (unknownId !in tokens.indices) throw IllegalArgumentException("Invalid tokenizer unk_id=$unknownId")
        eosId = root.optJSONObject("added_tokens")?.optInt("eos_token_id")
            ?: model.optInt("eos_token_id", -1).takeIf { it >= 0 }
    }

    fun encode(text: String): LongArray {
        val normalized = text.lowercase(Locale.ROOT).replace(Regex("\\s+"), " ").trim()
        if (normalized.isEmpty()) return longArrayOf()
        val out = ArrayList<Long>()
        for (word in normalized.split(' ')) {
            val input = "▁$word"
            var at = 0
            while (at < input.length) {
                var end = input.length
                var match: Int? = null
                while (end > at) {
                    match = tokenIds[input.substring(at, end)]
                    if (match != null) break
                    end--
                }
                if (match != null) {
                    out += match.toLong()
                    at = end
                } else {
                    val cp = input.codePointAt(at)
                    out += unknownId.toLong()
                    at += Character.charCount(cp)
                }
            }
        }
        return out.toLongArray()
    }

    fun decode(ids: List<Long>): String = ids.asSequence()
        .filter { it >= 0 && it < tokens.size.toLong() && it.toInt() != eosId }
        .map { tokens[it.toInt()] }
        .filterNot { it.startsWith("<") && it.endsWith(">") }
        .joinToString("")
        .replace('▁', ' ')
        .trim()
}
