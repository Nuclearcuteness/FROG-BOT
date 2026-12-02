package p083J5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: J5.x */
/* loaded from: classes3.dex */
public final class C1952x extends AbstractC3703a {
    public static final Parcelable.Creator<C1952x> CREATOR = new C0463a(16);

    /* renamed from: m */
    public final int f7055m;

    /* renamed from: n */
    public final boolean f7056n;

    /* renamed from: o */
    public final boolean f7057o;

    public C1952x(int i8, boolean z8, boolean z9) {
        this.f7055m = i8;
        this.f7056n = z8;
        this.f7057o = z9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1952x)) {
            return false;
        }
        C1952x c1952x = (C1952x) obj;
        return this.f7055m == c1952x.f7055m && this.f7056n == c1952x.f7056n && this.f7057o == c1952x.f7057o;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7055m), Boolean.valueOf(this.f7056n), Boolean.valueOf(this.f7057o)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f7055m);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f7056n ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f7057o ? 1 : 0);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
