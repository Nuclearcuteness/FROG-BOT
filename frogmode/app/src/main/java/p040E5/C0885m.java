package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p085J7.AbstractC1957d;
import p092K5.AbstractC2713a;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;

/* renamed from: E5.m */
/* loaded from: classes3.dex */
public final class C0885m extends AbstractC3703a {
    public static final Parcelable.Creator<C0885m> CREATOR = new C0895w(12);

    /* renamed from: m */
    public int f3171m;

    /* renamed from: n */
    public String f3172n;

    /* renamed from: o */
    public ArrayList f3173o;

    /* renamed from: p */
    public ArrayList f3174p;

    /* renamed from: q */
    public double f3175q;

    /* renamed from: b */
    public final JSONObject m1970b() {
        JSONObject jSONObject = new JSONObject();
        try {
            int i8 = this.f3171m;
            if (i8 == 0) {
                jSONObject.put("containerType", "GENERIC_CONTAINER");
            } else if (i8 == 1) {
                jSONObject.put("containerType", "AUDIOBOOK_CONTAINER");
            }
            if (!TextUtils.isEmpty(this.f3172n)) {
                jSONObject.put("title", this.f3172n);
            }
            ArrayList arrayList = this.f3173o;
            if (arrayList != null && !arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList2 = this.f3173o;
                int size = arrayList2.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList2.get(i9);
                    i9++;
                    jSONArray.put(((C0884l) obj).m1968e());
                }
                jSONObject.put("sections", jSONArray);
            }
            ArrayList arrayList3 = this.f3174p;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                jSONObject.put("containerImages", AbstractC2713a.m4912b(this.f3174p));
            }
            jSONObject.put("containerDuration", this.f3175q);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0885m)) {
            return false;
        }
        C0885m c0885m = (C0885m) obj;
        return this.f3171m == c0885m.f3171m && TextUtils.equals(this.f3172n, c0885m.f3172n) && AbstractC3556s.m6547h(this.f3173o, c0885m.f3173o) && AbstractC3556s.m6547h(this.f3174p, c0885m.f3174p) && this.f3175q == c0885m.f3175q;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3171m), this.f3172n, this.f3173o, this.f3174p, Double.valueOf(this.f3175q)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        int i9 = this.f3171m;
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(i9);
        AbstractC1957d.m4058S(parcel, 3, this.f3172n);
        ArrayList arrayList = this.f3173o;
        AbstractC1957d.m4061V(parcel, 4, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        ArrayList arrayList2 = this.f3174p;
        AbstractC1957d.m4061V(parcel, 5, arrayList2 != null ? Collections.unmodifiableList(arrayList2) : null);
        double d8 = this.f3175q;
        AbstractC1957d.m4065Z(parcel, 6, 8);
        parcel.writeDouble(d8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
