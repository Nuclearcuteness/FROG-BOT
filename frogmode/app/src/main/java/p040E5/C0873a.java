package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: E5.a */
/* loaded from: classes3.dex */
public final class C0873a extends AbstractC3703a {
    public static final Parcelable.Creator<C0873a> CREATOR = new C0895w(0);

    /* renamed from: m */
    public final String f3101m;

    /* renamed from: n */
    public final String f3102n;

    /* renamed from: o */
    public final long f3103o;

    /* renamed from: p */
    public final String f3104p;

    /* renamed from: q */
    public final String f3105q;

    /* renamed from: r */
    public final String f3106r;

    /* renamed from: s */
    public final String f3107s;

    /* renamed from: t */
    public final String f3108t;

    /* renamed from: u */
    public final String f3109u;

    /* renamed from: v */
    public final long f3110v;

    /* renamed from: w */
    public final String f3111w;

    /* renamed from: x */
    public final C0893u f3112x;

    /* renamed from: y */
    public final JSONObject f3113y;

    public C0873a(String str, String str2, long j8, String str3, String str4, String str5, String str6, String str7, String str8, long j9, String str9, C0893u c0893u) {
        this.f3101m = str;
        this.f3102n = str2;
        this.f3103o = j8;
        this.f3104p = str3;
        this.f3105q = str4;
        this.f3106r = str5;
        this.f3107s = str6;
        this.f3108t = str7;
        this.f3109u = str8;
        this.f3110v = j9;
        this.f3111w = str9;
        this.f3112x = c0893u;
        if (TextUtils.isEmpty(str6)) {
            this.f3113y = new JSONObject();
            return;
        }
        try {
            this.f3113y = new JSONObject(str6);
        } catch (JSONException e3) {
            Locale locale = Locale.ROOT;
            Log.w("AdBreakClipInfo", "Error creating AdBreakClipInfo: " + e3.getMessage());
            this.f3107s = null;
            this.f3113y = new JSONObject();
        }
    }

    /* renamed from: b */
    public final JSONObject m1962b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f3101m);
            long j8 = this.f3103o;
            Pattern pattern = AbstractC1929a.f6965a;
            jSONObject.put("duration", j8 / 1000.0d);
            long j9 = this.f3110v;
            if (j9 != -1) {
                jSONObject.put("whenSkippable", j9 / 1000.0d);
            }
            String str = this.f3108t;
            if (str != null) {
                jSONObject.put("contentId", str);
            }
            String str2 = this.f3105q;
            if (str2 != null) {
                jSONObject.put("contentType", str2);
            }
            String str3 = this.f3102n;
            if (str3 != null) {
                jSONObject.put("title", str3);
            }
            String str4 = this.f3104p;
            if (str4 != null) {
                jSONObject.put("contentUrl", str4);
            }
            String str5 = this.f3106r;
            if (str5 != null) {
                jSONObject.put("clickThroughUrl", str5);
            }
            JSONObject jSONObject2 = this.f3113y;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str6 = this.f3109u;
            if (str6 != null) {
                jSONObject.put("posterUrl", str6);
            }
            String str7 = this.f3111w;
            if (str7 != null) {
                jSONObject.put("hlsSegmentFormat", str7);
            }
            C0893u c0893u = this.f3112x;
            if (c0893u != null) {
                jSONObject.put("vastAdsRequest", c0893u.m1981b());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0873a)) {
            return false;
        }
        C0873a c0873a = (C0873a) obj;
        return AbstractC1929a.m3974e(this.f3101m, c0873a.f3101m) && AbstractC1929a.m3974e(this.f3102n, c0873a.f3102n) && this.f3103o == c0873a.f3103o && AbstractC1929a.m3974e(this.f3104p, c0873a.f3104p) && AbstractC1929a.m3974e(this.f3105q, c0873a.f3105q) && AbstractC1929a.m3974e(this.f3106r, c0873a.f3106r) && AbstractC1929a.m3974e(this.f3107s, c0873a.f3107s) && AbstractC1929a.m3974e(this.f3108t, c0873a.f3108t) && AbstractC1929a.m3974e(this.f3109u, c0873a.f3109u) && this.f3110v == c0873a.f3110v && AbstractC1929a.m3974e(this.f3111w, c0873a.f3111w) && AbstractC1929a.m3974e(this.f3112x, c0873a.f3112x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3101m, this.f3102n, Long.valueOf(this.f3103o), this.f3104p, this.f3105q, this.f3106r, this.f3107s, this.f3108t, this.f3109u, Long.valueOf(this.f3110v), this.f3111w, this.f3112x});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f3101m);
        AbstractC1957d.m4058S(parcel, 3, this.f3102n);
        AbstractC1957d.m4065Z(parcel, 4, 8);
        parcel.writeLong(this.f3103o);
        AbstractC1957d.m4058S(parcel, 5, this.f3104p);
        AbstractC1957d.m4058S(parcel, 6, this.f3105q);
        AbstractC1957d.m4058S(parcel, 7, this.f3106r);
        AbstractC1957d.m4058S(parcel, 8, this.f3107s);
        AbstractC1957d.m4058S(parcel, 9, this.f3108t);
        AbstractC1957d.m4058S(parcel, 10, this.f3109u);
        AbstractC1957d.m4065Z(parcel, 11, 8);
        parcel.writeLong(this.f3110v);
        AbstractC1957d.m4058S(parcel, 12, this.f3111w);
        AbstractC1957d.m4057R(parcel, 13, this.f3112x, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
