package p040E5;

import com.google.android.gms.cast.MediaInfo;
import org.json.JSONObject;

/* renamed from: E5.o */
/* loaded from: classes3.dex */
public final class C0887o {

    /* renamed from: a */
    public final C0888p f3186a;

    public C0887o(C0888p c0888p) {
        this.f3186a = c0888p;
    }

    /* renamed from: a */
    public C0888p m1972a() {
        C0888p c0888p = this.f3186a;
        if (c0888p.f3187m == null) {
            throw new IllegalArgumentException("media cannot be null.");
        }
        if (!Double.isNaN(c0888p.f3190p) && c0888p.f3190p < 0.0d) {
            throw new IllegalArgumentException("startTime cannot be negative or NaN.");
        }
        if (Double.isNaN(c0888p.f3191q)) {
            throw new IllegalArgumentException("playbackDuration cannot be NaN.");
        }
        if (Double.isNaN(c0888p.f3192r) || c0888p.f3192r < 0.0d) {
            throw new IllegalArgumentException("preloadTime cannot be negative or Nan.");
        }
        return c0888p;
    }

    public C0887o(MediaInfo mediaInfo) {
        C0888p c0888p = new C0888p(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo == null) {
            throw new IllegalArgumentException("media cannot be null.");
        }
        this.f3186a = c0888p;
    }

    public C0887o(JSONObject jSONObject) {
        this.f3186a = new C0888p(jSONObject);
    }
}
