package app.dubstudio.pipeline;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.mlkit.nl.translate.TranslateLanguage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lapp/dubstudio/pipeline/VoiceOption;", "", TranslateLanguage.INDONESIAN, "", "code", "label", ImagesContract.URL, "dir", HintConstants.AUTOFILL_HINT_GENDER, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getCode", "getLabel", "getUrl", "getDir", "getGender", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VoiceOption {
    public static final int $stable = 0;
    private final String code;
    private final String dir;
    private final String gender;
    private final String id;
    private final String label;
    private final String url;

    public static /* synthetic */ VoiceOption copy$default(VoiceOption voiceOption, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voiceOption.id;
        }
        if ((i & 2) != 0) {
            str2 = voiceOption.code;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = voiceOption.label;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = voiceOption.url;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = voiceOption.dir;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = voiceOption.gender;
        }
        return voiceOption.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDir() {
        return this.dir;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    public final VoiceOption copy(String id, String code, String label, String url, String dir, String gender) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(gender, "gender");
        return new VoiceOption(id, code, label, url, dir, gender);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceOption)) {
            return false;
        }
        VoiceOption voiceOption = (VoiceOption) other;
        return Intrinsics.areEqual(this.id, voiceOption.id) && Intrinsics.areEqual(this.code, voiceOption.code) && Intrinsics.areEqual(this.label, voiceOption.label) && Intrinsics.areEqual(this.url, voiceOption.url) && Intrinsics.areEqual(this.dir, voiceOption.dir) && Intrinsics.areEqual(this.gender, voiceOption.gender);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.code.hashCode()) * 31) + this.label.hashCode()) * 31) + this.url.hashCode()) * 31) + this.dir.hashCode()) * 31) + this.gender.hashCode();
    }

    public String toString() {
        return "VoiceOption(id=" + this.id + ", code=" + this.code + ", label=" + this.label + ", url=" + this.url + ", dir=" + this.dir + ", gender=" + this.gender + ")";
    }

    public VoiceOption(String id, String code, String label, String url, String dir, String gender) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(gender, "gender");
        this.id = id;
        this.code = code;
        this.label = label;
        this.url = url;
        this.dir = dir;
        this.gender = gender;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VoiceOption(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        if ((i & 32) == 0) {
            str7 = str6;
        } else {
            str7 = "female";
        }
        this(str, str2, str3, str4, str5, str7);
    }

    public final String getId() {
        return this.id;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getDir() {
        return this.dir;
    }

    public final String getGender() {
        return this.gender;
    }
}
