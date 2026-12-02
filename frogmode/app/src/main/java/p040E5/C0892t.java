package p040E5;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p168T5.AbstractC4583a;

/* renamed from: E5.t */
/* loaded from: classes3.dex */
public final class C0892t extends AbstractC3703a {
    public static final Parcelable.Creator<C0892t> CREATOR = new C0895w(19);

    /* renamed from: m */
    public float f3225m;

    /* renamed from: n */
    public int f3226n;

    /* renamed from: o */
    public int f3227o;

    /* renamed from: p */
    public int f3228p;

    /* renamed from: q */
    public int f3229q;

    /* renamed from: r */
    public int f3230r;

    /* renamed from: s */
    public int f3231s;

    /* renamed from: t */
    public int f3232t;

    /* renamed from: u */
    public String f3233u;

    /* renamed from: v */
    public int f3234v;

    /* renamed from: w */
    public int f3235w;

    /* renamed from: x */
    public String f3236x;

    /* renamed from: y */
    public JSONObject f3237y;

    public C0892t(float f8, int i8, int i9, int i10, int i11, int i12, int i13, int i14, String str, int i15, int i16, String str2) {
        this.f3225m = f8;
        this.f3226n = i8;
        this.f3227o = i9;
        this.f3228p = i10;
        this.f3229q = i11;
        this.f3230r = i12;
        this.f3231s = i13;
        this.f3232t = i14;
        this.f3233u = str;
        this.f3234v = i15;
        this.f3235w = i16;
        this.f3236x = str2;
        if (str2 == null) {
            this.f3237y = null;
            return;
        }
        try {
            this.f3237y = new JSONObject(this.f3236x);
        } catch (JSONException unused) {
            this.f3237y = null;
            this.f3236x = null;
        }
    }

    /* renamed from: c */
    public static final int m1978c(String str) {
        if (str != null && str.length() == 9 && str.charAt(0) == '#') {
            try {
                return Color.argb(Integer.parseInt(str.substring(7, 9), 16), Integer.parseInt(str.substring(1, 3), 16), Integer.parseInt(str.substring(3, 5), 16), Integer.parseInt(str.substring(5, 7), 16));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    /* renamed from: d */
    public static final String m1979d(int i8) {
        return String.format("#%02X%02X%02X%02X", Integer.valueOf(Color.red(i8)), Integer.valueOf(Color.green(i8)), Integer.valueOf(Color.blue(i8)), Integer.valueOf(Color.alpha(i8)));
    }

    /* renamed from: b */
    public final JSONObject m1980b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fontScale", this.f3225m);
            int i8 = this.f3226n;
            if (i8 != 0) {
                jSONObject.put("foregroundColor", m1979d(i8));
            }
            int i9 = this.f3227o;
            if (i9 != 0) {
                jSONObject.put("backgroundColor", m1979d(i9));
            }
            int i10 = this.f3228p;
            if (i10 == 0) {
                jSONObject.put("edgeType", "NONE");
            } else if (i10 == 1) {
                jSONObject.put("edgeType", "OUTLINE");
            } else if (i10 == 2) {
                jSONObject.put("edgeType", "DROP_SHADOW");
            } else if (i10 == 3) {
                jSONObject.put("edgeType", "RAISED");
            } else if (i10 == 4) {
                jSONObject.put("edgeType", "DEPRESSED");
            }
            int i11 = this.f3229q;
            if (i11 != 0) {
                jSONObject.put("edgeColor", m1979d(i11));
            }
            int i12 = this.f3230r;
            if (i12 == 0) {
                jSONObject.put("windowType", "NONE");
            } else if (i12 == 1) {
                jSONObject.put("windowType", "NORMAL");
            } else if (i12 == 2) {
                jSONObject.put("windowType", "ROUNDED_CORNERS");
            }
            int i13 = this.f3231s;
            if (i13 != 0) {
                jSONObject.put("windowColor", m1979d(i13));
            }
            if (this.f3230r == 2) {
                jSONObject.put("windowRoundedCornerRadius", this.f3232t);
            }
            String str = this.f3233u;
            if (str != null) {
                jSONObject.put("fontFamily", str);
            }
            switch (this.f3234v) {
                case 0:
                    jSONObject.put("fontGenericFamily", "SANS_SERIF");
                    break;
                case 1:
                    jSONObject.put("fontGenericFamily", "MONOSPACED_SANS_SERIF");
                    break;
                case 2:
                    jSONObject.put("fontGenericFamily", "SERIF");
                    break;
                case 3:
                    jSONObject.put("fontGenericFamily", "MONOSPACED_SERIF");
                    break;
                case 4:
                    jSONObject.put("fontGenericFamily", "CASUAL");
                    break;
                case 5:
                    jSONObject.put("fontGenericFamily", "CURSIVE");
                    break;
                case 6:
                    jSONObject.put("fontGenericFamily", "SMALL_CAPITALS");
                    break;
            }
            int i14 = this.f3235w;
            if (i14 == 0) {
                jSONObject.put("fontStyle", "NORMAL");
            } else if (i14 == 1) {
                jSONObject.put("fontStyle", "BOLD");
            } else if (i14 == 2) {
                jSONObject.put("fontStyle", "ITALIC");
            } else if (i14 == 3) {
                jSONObject.put("fontStyle", "BOLD_ITALIC");
            }
            JSONObject jSONObject2 = this.f3237y;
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
        if (!(obj instanceof C0892t)) {
            return false;
        }
        C0892t c0892t = (C0892t) obj;
        JSONObject jSONObject = this.f3237y;
        boolean z8 = jSONObject == null;
        JSONObject jSONObject2 = c0892t.f3237y;
        if (z8 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || AbstractC4583a.m7620a(jSONObject, jSONObject2)) && this.f3225m == c0892t.f3225m && this.f3226n == c0892t.f3226n && this.f3227o == c0892t.f3227o && this.f3228p == c0892t.f3228p && this.f3229q == c0892t.f3229q && this.f3230r == c0892t.f3230r && this.f3231s == c0892t.f3231s && this.f3232t == c0892t.f3232t && AbstractC1929a.m3974e(this.f3233u, c0892t.f3233u) && this.f3234v == c0892t.f3234v && this.f3235w == c0892t.f3235w;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3225m), Integer.valueOf(this.f3226n), Integer.valueOf(this.f3227o), Integer.valueOf(this.f3228p), Integer.valueOf(this.f3229q), Integer.valueOf(this.f3230r), Integer.valueOf(this.f3231s), Integer.valueOf(this.f3232t), this.f3233u, Integer.valueOf(this.f3234v), Integer.valueOf(this.f3235w), String.valueOf(this.f3237y)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        JSONObject jSONObject = this.f3237y;
        this.f3236x = jSONObject == null ? null : jSONObject.toString();
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        float f8 = this.f3225m;
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeFloat(f8);
        int i9 = this.f3226n;
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(i9);
        int i10 = this.f3227o;
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(i10);
        int i11 = this.f3228p;
        AbstractC1957d.m4065Z(parcel, 5, 4);
        parcel.writeInt(i11);
        int i12 = this.f3229q;
        AbstractC1957d.m4065Z(parcel, 6, 4);
        parcel.writeInt(i12);
        int i13 = this.f3230r;
        AbstractC1957d.m4065Z(parcel, 7, 4);
        parcel.writeInt(i13);
        int i14 = this.f3231s;
        AbstractC1957d.m4065Z(parcel, 8, 4);
        parcel.writeInt(i14);
        int i15 = this.f3232t;
        AbstractC1957d.m4065Z(parcel, 9, 4);
        parcel.writeInt(i15);
        AbstractC1957d.m4058S(parcel, 10, this.f3233u);
        int i16 = this.f3234v;
        AbstractC1957d.m4065Z(parcel, 11, 4);
        parcel.writeInt(i16);
        int i17 = this.f3235w;
        AbstractC1957d.m4065Z(parcel, 12, 4);
        parcel.writeInt(i17);
        AbstractC1957d.m4058S(parcel, 13, this.f3236x);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
