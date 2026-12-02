package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p168T5.AbstractC4583a;

/* renamed from: E5.p */
/* loaded from: classes3.dex */
public final class C0888p extends AbstractC3703a {
    public static final Parcelable.Creator<C0888p> CREATOR = new C0895w(14);

    /* renamed from: m */
    public MediaInfo f3187m;

    /* renamed from: n */
    public int f3188n;

    /* renamed from: o */
    public boolean f3189o;

    /* renamed from: p */
    public double f3190p;

    /* renamed from: q */
    public double f3191q;

    /* renamed from: r */
    public double f3192r;

    /* renamed from: s */
    public long[] f3193s;

    /* renamed from: t */
    public String f3194t;

    /* renamed from: u */
    public JSONObject f3195u;

    /* renamed from: v */
    public final C0887o f3196v;

    public C0888p(MediaInfo mediaInfo, int i8, boolean z8, double d8, double d9, double d10, long[] jArr, String str) {
        this.f3196v = new C0887o(this);
        this.f3187m = mediaInfo;
        this.f3188n = i8;
        this.f3189o = z8;
        this.f3190p = d8;
        this.f3191q = d9;
        this.f3192r = d10;
        this.f3193s = jArr;
        this.f3194t = str;
        if (str == null) {
            this.f3195u = null;
            return;
        }
        try {
            this.f3195u = new JSONObject(this.f3194t);
        } catch (JSONException unused) {
            this.f3195u = null;
            this.f3194t = null;
        }
    }

    /* renamed from: b */
    public final boolean m1973b(JSONObject jSONObject) {
        boolean z8;
        long[] jArr;
        boolean z9;
        int i8;
        boolean z10 = false;
        if (jSONObject.has("media")) {
            this.f3187m = new MediaInfo(jSONObject.getJSONObject("media"));
            z8 = true;
        } else {
            z8 = false;
        }
        if (jSONObject.has("itemId") && this.f3188n != (i8 = jSONObject.getInt("itemId"))) {
            this.f3188n = i8;
            z8 = true;
        }
        if (jSONObject.has("autoplay") && this.f3189o != (z9 = jSONObject.getBoolean("autoplay"))) {
            this.f3189o = z9;
            z8 = true;
        }
        double optDouble = jSONObject.optDouble("startTime");
        if (Double.isNaN(optDouble) != Double.isNaN(this.f3190p) || (!Double.isNaN(optDouble) && Math.abs(optDouble - this.f3190p) > 1.0E-7d)) {
            this.f3190p = optDouble;
            z8 = true;
        }
        if (jSONObject.has("playbackDuration")) {
            double d8 = jSONObject.getDouble("playbackDuration");
            if (Math.abs(d8 - this.f3191q) > 1.0E-7d) {
                this.f3191q = d8;
                z8 = true;
            }
        }
        if (jSONObject.has("preloadTime")) {
            double d9 = jSONObject.getDouble("preloadTime");
            if (Math.abs(d9 - this.f3192r) > 1.0E-7d) {
                this.f3192r = d9;
                z8 = true;
            }
        }
        if (jSONObject.has("activeTrackIds")) {
            JSONArray jSONArray = jSONObject.getJSONArray("activeTrackIds");
            int length = jSONArray.length();
            jArr = new long[length];
            for (int i9 = 0; i9 < length; i9++) {
                jArr[i9] = jSONArray.getLong(i9);
            }
            long[] jArr2 = this.f3193s;
            if (jArr2 != null && jArr2.length == length) {
                for (int i10 = 0; i10 < length; i10++) {
                    if (this.f3193s[i10] == jArr[i10]) {
                    }
                }
            }
            z10 = true;
            break;
        } else {
            jArr = null;
        }
        if (z10) {
            this.f3193s = jArr;
            z8 = true;
        }
        if (!jSONObject.has("customData")) {
            return z8;
        }
        this.f3195u = jSONObject.getJSONObject("customData");
        return true;
    }

    /* renamed from: c */
    public final JSONObject m1974c() {
        JSONObject jSONObject = new JSONObject();
        try {
            MediaInfo mediaInfo = this.f3187m;
            if (mediaInfo != null) {
                jSONObject.put("media", mediaInfo.m11606c());
            }
            int i8 = this.f3188n;
            if (i8 != 0) {
                jSONObject.put("itemId", i8);
            }
            jSONObject.put("autoplay", this.f3189o);
            if (!Double.isNaN(this.f3190p)) {
                jSONObject.put("startTime", this.f3190p);
            }
            double d8 = this.f3191q;
            if (d8 != Double.POSITIVE_INFINITY) {
                jSONObject.put("playbackDuration", d8);
            }
            jSONObject.put("preloadTime", this.f3192r);
            if (this.f3193s != null) {
                JSONArray jSONArray = new JSONArray();
                for (long j8 : this.f3193s) {
                    jSONArray.put(j8);
                }
                jSONObject.put("activeTrackIds", jSONArray);
            }
            JSONObject jSONObject2 = this.f3195u;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0888p)) {
            return false;
        }
        C0888p c0888p = (C0888p) obj;
        JSONObject jSONObject = this.f3195u;
        boolean z8 = jSONObject == null;
        JSONObject jSONObject2 = c0888p.f3195u;
        if (z8 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || AbstractC4583a.m7620a(jSONObject, jSONObject2)) && AbstractC1929a.m3974e(this.f3187m, c0888p.f3187m) && this.f3188n == c0888p.f3188n && this.f3189o == c0888p.f3189o && ((Double.isNaN(this.f3190p) && Double.isNaN(c0888p.f3190p)) || this.f3190p == c0888p.f3190p) && this.f3191q == c0888p.f3191q && this.f3192r == c0888p.f3192r && Arrays.equals(this.f3193s, c0888p.f3193s);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3187m, Integer.valueOf(this.f3188n), Boolean.valueOf(this.f3189o), Double.valueOf(this.f3190p), Double.valueOf(this.f3191q), Double.valueOf(this.f3192r), Integer.valueOf(Arrays.hashCode(this.f3193s)), String.valueOf(this.f3195u)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        JSONObject jSONObject = this.f3195u;
        this.f3194t = jSONObject == null ? null : jSONObject.toString();
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4057R(parcel, 2, this.f3187m, i8);
        int i9 = this.f3188n;
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(i9);
        boolean z8 = this.f3189o;
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(z8 ? 1 : 0);
        double d8 = this.f3190p;
        AbstractC1957d.m4065Z(parcel, 5, 8);
        parcel.writeDouble(d8);
        double d9 = this.f3191q;
        AbstractC1957d.m4065Z(parcel, 6, 8);
        parcel.writeDouble(d9);
        double d10 = this.f3192r;
        AbstractC1957d.m4065Z(parcel, 7, 8);
        parcel.writeDouble(d10);
        AbstractC1957d.m4056Q(parcel, 8, this.f3193s);
        AbstractC1957d.m4058S(parcel, 9, this.f3194t);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }

    public C0888p(JSONObject jSONObject) {
        this(null, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        m1973b(jSONObject);
    }
}
