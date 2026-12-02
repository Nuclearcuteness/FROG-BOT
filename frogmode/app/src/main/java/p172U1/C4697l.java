package p172U1;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: U1.l */
/* loaded from: classes3.dex */
public final class C4697l implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f18384a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f18384a) {
            case 0:
                return new C4701n(parcel);
            case 1:
                return new C4699m(parcel);
            default:
                return new C4692i0(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i8) {
        switch (this.f18384a) {
            case 0:
                return new C4701n[i8];
            case 1:
                return new C4699m[i8];
            default:
                return new C4692i0[i8];
        }
    }
}
