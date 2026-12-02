package p124O3;

import android.content.ContentValues;
import android.os.Build;

/* renamed from: O3.e */
/* loaded from: classes3.dex */
public final class C3249e extends AbstractC3245a {
    static {
    }

    /* renamed from: a */
    public final ContentValues m5750a() {
        ContentValues contentValues = new ContentValues(this.f11728a);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 23) {
            contentValues.remove("searchable");
            contentValues.remove("internal_provider_flag1");
            contentValues.remove("internal_provider_flag2");
            contentValues.remove("internal_provider_flag3");
            contentValues.remove("internal_provider_flag4");
        }
        if (i8 < 24) {
            contentValues.remove("season_title");
        }
        if (i8 < 26) {
            contentValues.remove("review_rating_style");
            contentValues.remove("review_rating");
        }
        if (i8 < 26) {
            contentValues.remove("internal_provider_id");
            contentValues.remove("preview_video_uri");
            contentValues.remove("last_playback_position_millis");
            contentValues.remove("duration_millis");
            contentValues.remove("intent_uri");
            contentValues.remove("transient");
            contentValues.remove("type");
            contentValues.remove("poster_art_aspect_ratio");
            contentValues.remove("poster_thumbnail_aspect_ratio");
            contentValues.remove("logo_uri");
            contentValues.remove("availability");
            contentValues.remove("starting_price");
            contentValues.remove("offer_price");
            contentValues.remove("release_date");
            contentValues.remove("item_count");
            contentValues.remove("live");
            contentValues.remove("interaction_count");
            contentValues.remove("author");
            contentValues.remove("content_id");
            contentValues.remove("logo_content_description");
            contentValues.remove("genre");
            contentValues.remove("start_time_utc_millis");
            contentValues.remove("end_time_utc_millis");
            contentValues.remove("preview_audio_uri");
            contentValues.remove("tv_series_item_type");
        }
        contentValues.remove("browsable");
        if (i8 < 26) {
            contentValues.remove("watch_next_type");
            contentValues.remove("last_engagement_time_utc_millis");
        }
        return contentValues;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3249e)) {
            return false;
        }
        return this.f11728a.equals(((C3249e) obj).f11728a);
    }

    public final String toString() {
        return "WatchNextProgram{" + this.f11728a.toString() + "}";
    }
}
