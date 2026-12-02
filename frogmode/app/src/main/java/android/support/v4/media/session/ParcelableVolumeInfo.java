package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C6061y(3);

    /* renamed from: m */
    public int f24060m;

    /* renamed from: n */
    public int f24061n;

    /* renamed from: o */
    public int f24062o;

    /* renamed from: p */
    public int f24063p;

    /* renamed from: q */
    public int f24064q;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f24060m);
        parcel.writeInt(this.f24062o);
        parcel.writeInt(this.f24063p);
        parcel.writeInt(this.f24064q);
        parcel.writeInt(this.f24061n);
    }
}
