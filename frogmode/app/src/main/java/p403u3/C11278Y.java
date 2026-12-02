package p403u3;

import android.os.Parcel;
import android.os.Parcelable;
import p134P5.C3563z;

/* renamed from: u3.Y */
/* loaded from: classes3.dex */
public final class C11278Y implements Parcelable {
    public static final Parcelable.Creator<C11278Y> CREATOR = new C3563z(24);

    /* renamed from: m */
    public int f47939m;

    /* renamed from: n */
    public int f47940n;

    /* renamed from: o */
    public int f47941o;

    /* renamed from: p */
    public int f47942p;

    /* renamed from: q */
    public int f47943q;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f47939m);
        parcel.writeInt(this.f47941o);
        parcel.writeInt(this.f47942p);
        parcel.writeInt(this.f47943q);
        parcel.writeInt(this.f47940n);
    }
}
