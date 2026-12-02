package p126O5;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;

/* renamed from: O5.a */
/* loaded from: classes3.dex */
public final class C3474a extends AbstractC3703a {
    public static final Parcelable.Creator<C3474a> CREATOR = new C0463a(23);

    /* renamed from: m */
    public final int f12585m;

    /* renamed from: n */
    public final Uri f12586n;

    /* renamed from: o */
    public final int f12587o;

    /* renamed from: p */
    public final int f12588p;

    public C3474a(int i8, Uri uri, int i9, int i10) {
        this.f12585m = i8;
        this.f12586n = uri;
        this.f12587o = i9;
        this.f12588p = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C3474a)) {
            C3474a c3474a = (C3474a) obj;
            if (AbstractC3556s.m6547h(this.f12586n, c3474a.f12586n) && this.f12587o == c3474a.f12587o && this.f12588p == c3474a.f12588p) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12586n, Integer.valueOf(this.f12587o), Integer.valueOf(this.f12588p)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "Image " + this.f12587o + "x" + this.f12588p + " " + this.f12586n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f12585m);
        AbstractC1957d.m4057R(parcel, 2, this.f12586n, i8);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f12587o);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f12588p);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }

    public C3474a(Uri uri, int i8, int i9) {
        this(1, uri, i8, i9);
        if (uri == null) {
            throw new IllegalArgumentException("url cannot be null");
        }
        if (i8 < 0 || i9 < 0) {
            throw new IllegalArgumentException("width and height must not be negative");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3474a(JSONObject jSONObject) {
        this(r0, jSONObject.optInt("width", 0), jSONObject.optInt("height", 0));
        Uri uri = Uri.EMPTY;
        if (jSONObject.has("url")) {
            try {
                uri = Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
    }
}
