package p395t2;

import android.os.Parcel;
import android.os.Parcelable;
import p129P.AbstractC3489c;
import p134P5.C3563z;

/* renamed from: t2.o */
/* loaded from: classes3.dex */
public final class C10992o implements Parcelable {
    public static final Parcelable.Creator<C10992o> CREATOR = new C3563z(16);

    /* renamed from: m */
    public final long f46716m;

    /* renamed from: n */
    public final long f46717n;

    public C10992o(Parcel parcel) {
        long readLong = parcel.readLong();
        long readLong2 = parcel.readLong();
        AbstractC3489c.m6489z(readLong >= 0);
        AbstractC3489c.m6489z(readLong2 >= 0 || readLong2 == -1);
        this.f46716m = readLong;
        this.f46717n = readLong2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10992o)) {
            return false;
        }
        C10992o c10992o = (C10992o) obj;
        return this.f46716m == c10992o.f46716m && this.f46717n == c10992o.f46717n;
    }

    public final int hashCode() {
        return (((int) this.f46716m) * 961) + ((int) this.f46717n);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeLong(this.f46716m);
        parcel.writeLong(this.f46717n);
    }
}
