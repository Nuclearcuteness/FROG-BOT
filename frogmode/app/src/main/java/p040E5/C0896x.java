package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: E5.x */
/* loaded from: classes3.dex */
public final class C0896x extends AbstractC3703a {
    public static final Parcelable.Creator<C0896x> CREATOR = new C0895w(2);

    /* renamed from: m */
    public final float f3245m;

    /* renamed from: n */
    public final float f3246n;

    /* renamed from: o */
    public final float f3247o;

    public C0896x(float f8, float f9, float f10) {
        this.f3245m = f8;
        this.f3246n = f9;
        this.f3247o = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0896x)) {
            return false;
        }
        C0896x c0896x = (C0896x) obj;
        return this.f3245m == c0896x.f3245m && this.f3246n == c0896x.f3246n && this.f3247o == c0896x.f3247o;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3245m), Float.valueOf(this.f3246n), Float.valueOf(this.f3247o)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeFloat(this.f3245m);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeFloat(this.f3246n);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeFloat(this.f3247o);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
