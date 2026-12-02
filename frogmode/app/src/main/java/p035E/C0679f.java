package p035E;

import android.os.Parcel;
import android.os.Parcelable;
import p188W.AbstractC5147m;

/* renamed from: E.f */
/* loaded from: classes.dex */
public final class C0679f implements Parcelable {
    public static final Parcelable.Creator<C0679f> CREATOR = new C0677e();

    /* renamed from: m */
    public final int f2391m;

    public C0679f(int i8) {
        this.f2391m = i8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0679f) && this.f2391m == ((C0679f) obj).f2391m;
    }

    public final int hashCode() {
        return this.f2391m;
    }

    public final String toString() {
        return AbstractC5147m.m8446q(new StringBuilder("DefaultLazyKey(index="), this.f2391m, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f2391m);
    }
}
