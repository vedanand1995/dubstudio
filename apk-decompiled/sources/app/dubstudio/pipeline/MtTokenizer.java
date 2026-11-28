package app.dubstudio.pipeline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MtTokenizer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003J\u0014\u0010\u0013\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0007j\b\u0012\u0004\u0012\u00020\u0003`\bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lapp/dubstudio/pipeline/MtTokenizer;", "", "jsonText", "", "<init>", "(Ljava/lang/String;)V", "pieces", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "ids", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "unkId", "space", "maxPiece", "encode", "", "text", "decode", "", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MtTokenizer {
    public static final int $stable = 8;
    private final HashMap<String, Integer> ids;
    private final int maxPiece;
    private final ArrayList<String> pieces;
    private final String space;
    private int unkId;

    public MtTokenizer(String jsonText) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonText, "jsonText");
        this.pieces = new ArrayList<>();
        this.ids = new HashMap<>();
        this.unkId = 1;
        this.space = "▁";
        this.maxPiece = 16;
        JSONObject root = new JSONObject(jsonText);
        JSONObject model = root.getJSONObject("model");
        JSONArray vocab = model.getJSONArray("vocab");
        int length = vocab.length();
        for (int i = 0; i < length; i++) {
            JSONArray entry = vocab.getJSONArray(i);
            String piece = entry.getString(0);
            this.pieces.add(piece);
            this.ids.put(piece, Integer.valueOf(i));
        }
        this.unkId = model.optInt("unk_id", 1);
    }

    public final long[] encode(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList out = new ArrayList();
        String lowerCase = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String cleaned = StringsKt.trim((CharSequence) new Regex("\\s+").replace(lowerCase, StringUtils.SPACE)).toString();
        if (cleaned.length() == 0) {
            return new long[0];
        }
        for (String word : StringsKt.split$default((CharSequence) cleaned, new String[]{StringUtils.SPACE}, false, 0, 6, (Object) null)) {
            String token = this.space + word;
            int i = 0;
            while (i < token.length()) {
                int length = Math.min(this.maxPiece, token.length() - i);
                int found = -1;
                while (length > 0) {
                    HashMap<String, Integer> map = this.ids;
                    String strSubstring = token.substring(i, i + length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Integer id = map.get(strSubstring);
                    if (id != null) {
                        found = id.intValue();
                        break;
                    }
                    length--;
                }
                if (found >= 0) {
                    out.add(Long.valueOf(found));
                    i += length;
                } else {
                    out.add(Long.valueOf(this.unkId));
                    i++;
                }
            }
        }
        return CollectionsKt.toLongArray(out);
    }

    public final String decode(List<Long> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        StringBuilder sb = new StringBuilder();
        Iterator<Long> it = ids.iterator();
        while (it.hasNext()) {
            long id = it.next().longValue();
            String piece = (String) CollectionsKt.getOrNull(this.pieces, (int) id);
            if (piece != null && (!StringsKt.startsWith$default(piece, "<", false, 2, (Object) null) || !StringsKt.endsWith$default(piece, ">", false, 2, (Object) null))) {
                sb.append(piece);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) StringsKt.replace$default(string, this.space, StringUtils.SPACE, false, 4, (Object) null)).toString();
    }
}
