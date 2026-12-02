package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: E5.b */
/* loaded from: classes3.dex */
public final class C0874b extends AbstractC3703a {
    public static final Parcelable.Creator<C0874b> CREATOR = new C0895w(4);

    /* renamed from: m */
    public final long f3114m;

    /* renamed from: n */
    public final String f3115n;

    /* renamed from: o */
    public final long f3116o;

    /* renamed from: p */
    public final boolean f3117p;

    /* renamed from: q */
    public final String[] f3118q;

    /* renamed from: r */
    public final boolean f3119r;

    /* renamed from: s */
    public final boolean f3120s;

    public C0874b(long j8, String str, long j9, boolean z8, String[] strArr, boolean z9, boolean z10) {
        this.f3114m = j8;
        this.f3115n = str;
        this.f3116o = j9;
        this.f3117p = z8;
        this.f3118q = strArr;
        this.f3119r = z9;
        this.f3120s = z10;
    }

    /* renamed from: b */
    public final JSONObject m1963b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f3115n);
            long j8 = this.f3114m;
            Pattern pattern = AbstractC1929a.f6965a;
            jSONObject.put("position", j8 / 1000.0d);
            jSONObject.put("isWatched", this.f3117p);
            jSONObject.put("isEmbedded", this.f3119r);
            jSONObject.put("duration", this.f3116o / 1000.0d);
            jSONObject.put("expanded", this.f3120s);
            String[] strArr = this.f3118q;
            if (strArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : strArr) {
                    jSONArray.put(str);
                }
                jSONObject.put("breakClipIds", jSONArray);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0874b)) {
            return false;
        }
        C0874b c0874b = (C0874b) obj;
        return AbstractC1929a.m3974e(this.f3115n, c0874b.f3115n) && this.f3114m == c0874b.f3114m && this.f3116o == c0874b.f3116o && this.f3117p == c0874b.f3117p && Arrays.equals(this.f3118q, c0874b.f3118q) && this.f3119r == c0874b.f3119r && this.f3120s == c0874b.f3120s;
    }

    public final int hashCode() {
        return this.f3115n.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 8);
        parcel.writeLong(this.f3114m);
        AbstractC1957d.m4058S(parcel, 3, this.f3115n);
        AbstractC1957d.m4065Z(parcel, 4, 8);
        parcel.writeLong(this.f3116o);
        AbstractC1957d.m4065Z(parcel, 5, 4);
        parcel.writeInt(this.f3117p ? 1 : 0);
        String[] strArr = this.f3118q;
        if (strArr != null) {
            int m4063X2 = AbstractC1957d.m4063X(parcel, 6);
            parcel.writeStringArray(strArr);
            AbstractC1957d.m4064Y(parcel, m4063X2);
        }
        AbstractC1957d.m4065Z(parcel, 7, 4);
        parcel.writeInt(this.f3119r ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 8, 4);
        parcel.writeInt(this.f3120s ? 1 : 0);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
