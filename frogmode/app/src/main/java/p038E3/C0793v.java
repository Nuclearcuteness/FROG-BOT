package p038E3;

import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;

/* renamed from: E3.v */
/* loaded from: classes3.dex */
public final class C0793v implements Parcelable {
    public static final Parcelable.Creator<C0793v> CREATOR = new C0463a(1);

    /* renamed from: m */
    public int f2850m;

    /* renamed from: n */
    public int f2851n;

    /* renamed from: o */
    public boolean f2852o;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f2850m);
        parcel.writeInt(this.f2851n);
        parcel.writeInt(this.f2852o ? 1 : 0);
    }
}
