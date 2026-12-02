package p188W;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: W.b0 */
/* loaded from: classes.dex */
public final class C5126b0 implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f20661a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f20661a) {
            case 0:
                return new C5128c0(parcel.readFloat());
            case 1:
                return new C5130d0(parcel.readInt());
            default:
                return new C5132e0(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i8) {
        switch (this.f20661a) {
            case 0:
                return new C5128c0[i8];
            case 1:
                return new C5130d0[i8];
            default:
                return new C5132e0[i8];
        }
    }
}
