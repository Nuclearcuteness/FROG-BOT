package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: E5.u */
/* loaded from: classes3.dex */
public final class C0893u extends AbstractC3703a {
    public static final Parcelable.Creator<C0893u> CREATOR = new C0895w(20);

    /* renamed from: m */
    public final String f3238m;

    /* renamed from: n */
    public final String f3239n;

    public C0893u(String str, String str2) {
        this.f3238m = str;
        this.f3239n = str2;
    }

    /* renamed from: b */
    public final JSONObject m1981b() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f3238m;
            if (str != null) {
                jSONObject.put("adTagUrl", str);
            }
            String str2 = this.f3239n;
            if (str2 != null) {
                jSONObject.put("adsResponse", str2);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0893u)) {
            return false;
        }
        C0893u c0893u = (C0893u) obj;
        return AbstractC1929a.m3974e(this.f3238m, c0893u.f3238m) && AbstractC1929a.m3974e(this.f3239n, c0893u.f3239n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3238m, this.f3239n});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f3238m);
        AbstractC1957d.m4058S(parcel, 3, this.f3239n);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
