package p172U1;

import android.os.Parcel;
import android.os.Parcelable;
import p199X1.AbstractC5617G;

/* renamed from: U1.i0 */
/* loaded from: classes3.dex */
public final class C4692i0 implements Comparable, Parcelable {
    public static final Parcelable.Creator<C4692i0> CREATOR = new C4697l(2);

    /* renamed from: p */
    public static final String f18358p;

    /* renamed from: q */
    public static final String f18359q;

    /* renamed from: r */
    public static final String f18360r;

    /* renamed from: m */
    public final int f18361m;

    /* renamed from: n */
    public final int f18362n;

    /* renamed from: o */
    public final int f18363o;

    static {
        String str = AbstractC5617G.f22445a;
        f18358p = Integer.toString(0, 36);
        f18359q = Integer.toString(1, 36);
        f18360r = Integer.toString(2, 36);
    }

    public C4692i0(int i8, int i9, int i10) {
        this.f18361m = i8;
        this.f18362n = i9;
        this.f18363o = i10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C4692i0 c4692i0 = (C4692i0) obj;
        int i8 = this.f18361m - c4692i0.f18361m;
        if (i8 != 0) {
            return i8;
        }
        int i9 = this.f18362n - c4692i0.f18362n;
        return i9 == 0 ? this.f18363o - c4692i0.f18363o : i9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4692i0.class == obj.getClass()) {
            C4692i0 c4692i0 = (C4692i0) obj;
            if (this.f18361m == c4692i0.f18361m && this.f18362n == c4692i0.f18362n && this.f18363o == c4692i0.f18363o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f18361m * 31) + this.f18362n) * 31) + this.f18363o;
    }

    public final String toString() {
        return this.f18361m + "." + this.f18362n + "." + this.f18363o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f18361m);
        parcel.writeInt(this.f18362n);
        parcel.writeInt(this.f18363o);
    }

    public C4692i0(Parcel parcel) {
        this.f18361m = parcel.readInt();
        this.f18362n = parcel.readInt();
        this.f18363o = parcel.readInt();
    }
}
