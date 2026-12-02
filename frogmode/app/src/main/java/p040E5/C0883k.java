package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
import p083J5.C1930b;
import p085J7.AbstractC1957d;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;
import p168T5.AbstractC4583a;

/* renamed from: E5.k */
/* loaded from: classes3.dex */
public final class C0883k extends AbstractC3703a {

    /* renamed from: m */
    public final MediaInfo f3153m;

    /* renamed from: n */
    public final C0886n f3154n;

    /* renamed from: o */
    public final Boolean f3155o;

    /* renamed from: p */
    public final long f3156p;

    /* renamed from: q */
    public final double f3157q;

    /* renamed from: r */
    public final long[] f3158r;

    /* renamed from: s */
    public String f3159s;

    /* renamed from: t */
    public final JSONObject f3160t;

    /* renamed from: u */
    public final String f3161u;

    /* renamed from: v */
    public final String f3162v;

    /* renamed from: w */
    public final String f3163w;

    /* renamed from: x */
    public final String f3164x;

    /* renamed from: y */
    public final long f3165y;

    /* renamed from: z */
    public static final C1930b f3152z = new C1930b("MediaLoadRequestData", null);
    public static final Parcelable.Creator<C0883k> CREATOR = new C0895w(10);

    public C0883k(MediaInfo mediaInfo, C0886n c0886n, Boolean bool, long j8, double d8, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j9) {
        this.f3153m = mediaInfo;
        this.f3154n = c0886n;
        this.f3155o = bool;
        this.f3156p = j8;
        this.f3157q = d8;
        this.f3158r = jArr;
        this.f3160t = jSONObject;
        this.f3161u = str;
        this.f3162v = str2;
        this.f3163w = str3;
        this.f3164x = str4;
        this.f3165y = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0883k)) {
            return false;
        }
        C0883k c0883k = (C0883k) obj;
        return AbstractC4583a.m7620a(this.f3160t, c0883k.f3160t) && AbstractC3556s.m6547h(this.f3153m, c0883k.f3153m) && AbstractC3556s.m6547h(this.f3154n, c0883k.f3154n) && AbstractC3556s.m6547h(this.f3155o, c0883k.f3155o) && this.f3156p == c0883k.f3156p && this.f3157q == c0883k.f3157q && Arrays.equals(this.f3158r, c0883k.f3158r) && AbstractC3556s.m6547h(this.f3161u, c0883k.f3161u) && AbstractC3556s.m6547h(this.f3162v, c0883k.f3162v) && AbstractC3556s.m6547h(this.f3163w, c0883k.f3163w) && AbstractC3556s.m6547h(this.f3164x, c0883k.f3164x) && this.f3165y == c0883k.f3165y;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3153m, this.f3154n, this.f3155o, Long.valueOf(this.f3156p), Double.valueOf(this.f3157q), this.f3158r, String.valueOf(this.f3160t), this.f3161u, this.f3162v, this.f3163w, this.f3164x, Long.valueOf(this.f3165y)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        JSONObject jSONObject = this.f3160t;
        this.f3159s = jSONObject == null ? null : jSONObject.toString();
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4057R(parcel, 2, this.f3153m, i8);
        AbstractC1957d.m4057R(parcel, 3, this.f3154n, i8);
        AbstractC1957d.m4051L(parcel, 4, this.f3155o);
        AbstractC1957d.m4065Z(parcel, 5, 8);
        parcel.writeLong(this.f3156p);
        AbstractC1957d.m4065Z(parcel, 6, 8);
        parcel.writeDouble(this.f3157q);
        AbstractC1957d.m4056Q(parcel, 7, this.f3158r);
        AbstractC1957d.m4058S(parcel, 8, this.f3159s);
        AbstractC1957d.m4058S(parcel, 9, this.f3161u);
        AbstractC1957d.m4058S(parcel, 10, this.f3162v);
        AbstractC1957d.m4058S(parcel, 11, this.f3163w);
        AbstractC1957d.m4058S(parcel, 12, this.f3164x);
        AbstractC1957d.m4065Z(parcel, 13, 8);
        parcel.writeLong(this.f3165y);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
