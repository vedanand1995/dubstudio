package app.dubstudio.pipeline;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: Translator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u001d\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LANGUAGE_NAMES", "", "", "getLANGUAGE_NAMES", "()Ljava/util/Map;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TranslatorKt {
    private static final Map<String, String> LANGUAGE_NAMES = MapsKt.mapOf(TuplesKt.to(TranslateLanguage.ENGLISH, "English"), TuplesKt.to(TranslateLanguage.HINDI, "Hindi"), TuplesKt.to(TranslateLanguage.TAMIL, "Tamil"), TuplesKt.to(TranslateLanguage.TELUGU, "Telugu"), TuplesKt.to(TranslateLanguage.BENGALI, "Bengali"), TuplesKt.to(TranslateLanguage.GUJARATI, "Gujarati"), TuplesKt.to(TranslateLanguage.MARATHI, "Marathi"), TuplesKt.to(TranslateLanguage.KANNADA, "Kannada"), TuplesKt.to("ml", "Malayalam"), TuplesKt.to("pa", "Punjabi"), TuplesKt.to(TranslateLanguage.URDU, "Urdu"));

    public static final Map<String, String> getLANGUAGE_NAMES() {
        return LANGUAGE_NAMES;
    }
}
