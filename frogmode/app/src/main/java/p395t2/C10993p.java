package p395t2;

import android.os.Parcel;
import android.os.Parcelable;
import p129P.AbstractC3489c;
import p134P5.C3563z;

/* renamed from: t2.p */
/* loaded from: classes3.dex */
public final class C10993p implements Parcelable {
    public static final Parcelable.Creator<C10993p> CREATOR = new C3563z(17);

    /* renamed from: m */
    public final long f46718m;

    /* renamed from: n */
    public final long f46719n;

    public C10993p(Parcel parcel) {
        long readLong = parcel.readLong();
        long readLong2 = parcel.readLong();
        AbstractC3489c.m6489z(readLong2 >= 0 || readLong2 == -9223372036854775807L);
        this.f46718m = readLong;
        this.f46719n = readLong2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10993p)) {
            return false;
        }
        C10993p c10993p = (C10993p) obj;
        return this.f46718m == c10993p.f46718m && this.f46719n == c10993p.f46719n;
    }

    public final int hashCode() {
        return (((int) this.f46718m) * 961) + ((int) this.f46719n);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeLong(this.f46718m);
        parcel.writeLong(this.f46719n);
    }
}
