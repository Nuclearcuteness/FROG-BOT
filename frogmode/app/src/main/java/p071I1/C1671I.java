package p071I1;

import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;

/* renamed from: I1.I */
/* loaded from: classes3.dex */
public final class C1671I implements Parcelable {
    public static final Parcelable.Creator<C1671I> CREATOR = new C0463a(13);

    /* renamed from: m */
    public String f5850m;

    /* renamed from: n */
    public int f5851n;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f5850m);
        parcel.writeInt(this.f5851n);
    }
}
