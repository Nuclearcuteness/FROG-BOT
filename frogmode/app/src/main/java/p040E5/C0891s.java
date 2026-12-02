package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
import p085J7.AbstractC1957d;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;
import p168T5.AbstractC4583a;

/* renamed from: E5.s */
/* loaded from: classes3.dex */
public final class C0891s extends AbstractC3703a {
    public static final Parcelable.Creator<C0891s> CREATOR = new C0895w(18);

    /* renamed from: m */
    public final C0883k f3222m;

    /* renamed from: n */
    public String f3223n;

    /* renamed from: o */
    public final JSONObject f3224o;

    public C0891s(C0883k c0883k, JSONObject jSONObject) {
        this.f3222m = c0883k;
        this.f3224o = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0891s)) {
            return false;
        }
        C0891s c0891s = (C0891s) obj;
        if (AbstractC4583a.m7620a(this.f3224o, c0891s.f3224o)) {
            return AbstractC3556s.m6547h(this.f3222m, c0891s.f3222m);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3222m, String.valueOf(this.f3224o)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        JSONObject jSONObject = this.f3224o;
        this.f3223n = jSONObject == null ? null : jSONObject.toString();
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4057R(parcel, 2, this.f3222m, i8);
        AbstractC1957d.m4058S(parcel, 3, this.f3223n);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
