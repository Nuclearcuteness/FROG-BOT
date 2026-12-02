package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: E5.y */
/* loaded from: classes3.dex */
public final class C0897y extends AbstractC3703a {
    public static final Parcelable.Creator<C0897y> CREATOR = new C0895w(3);

    /* renamed from: m */
    public final C0896x f3248m;

    /* renamed from: n */
    public final C0896x f3249n;

    public C0897y(C0896x c0896x, C0896x c0896x2) {
        this.f3248m = c0896x;
        this.f3249n = c0896x2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0897y)) {
            return false;
        }
        C0897y c0897y = (C0897y) obj;
        return AbstractC1929a.m3974e(this.f3248m, c0897y.f3248m) && AbstractC1929a.m3974e(this.f3249n, c0897y.f3249n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3248m, this.f3249n});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4057R(parcel, 2, this.f3248m, i8);
        AbstractC1957d.m4057R(parcel, 3, this.f3249n, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
