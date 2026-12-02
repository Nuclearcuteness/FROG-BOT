package p124O3;

import android.content.ContentValues;
import android.os.Build;
import p181V1.AbstractC4881d;

/* renamed from: O3.b */
/* loaded from: classes3.dex */
public abstract class AbstractC3246b {

    /* renamed from: b */
    public static final String[] f11727b;

    /* renamed from: a */
    public ContentValues f11728a;

    static {
        int i8 = Build.VERSION.SDK_INT;
        String[] strArr = {"_id", "package_name", "title", "episode_title", i8 >= 24 ? "season_display_number" : "season_number", i8 >= 24 ? "episode_display_number" : "episode_number", "short_description", "long_description", "poster_art_uri", "thumbnail_uri", "audio_language", "canonical_genre", "content_rating", "video_width", "video_height", "internal_provider_data"};
        String[] strArr2 = {"searchable", "internal_provider_flag1", "internal_provider_flag2", "internal_provider_flag3", "internal_provider_flag4"};
        String[] strArr3 = {"season_title"};
        if (i8 >= 26) {
            strArr = (String[]) AbstractC4881d.m8106j(strArr, strArr2, strArr3, new String[]{"review_rating", "review_rating_style"});
        } else if (i8 >= 24) {
            strArr = (String[]) AbstractC4881d.m8106j(strArr, strArr2, strArr3);
        } else if (i8 >= 23) {
            strArr = (String[]) AbstractC4881d.m8106j(strArr, strArr2);
        }
        f11727b = strArr;
    }

    public final int hashCode() {
        return this.f11728a.hashCode();
    }
}
