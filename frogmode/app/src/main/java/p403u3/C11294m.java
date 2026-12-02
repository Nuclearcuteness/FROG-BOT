package p403u3;

import android.os.Parcel;
import android.os.Parcelable;
import p134P5.C3563z;

/* renamed from: u3.m */
/* loaded from: classes3.dex */
public final class C11294m implements Parcelable {
    public static final Parcelable.Creator<C11294m> CREATOR = new C3563z(18);

    /* renamed from: m */
    public final int f47978m;

    /* renamed from: n */
    public final C11262H f47979n;

    public C11294m(Parcel parcel) {
        this.f47978m = parcel.readInt();
        this.f47979n = C11262H.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f47978m + ", mDescription=" + this.f47979n + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f47978m);
        this.f47979n.writeToParcel(parcel, i8);
    }
}
