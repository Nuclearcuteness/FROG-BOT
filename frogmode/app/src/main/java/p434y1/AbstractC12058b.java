package p434y1;

import android.os.Parcel;
import android.os.Parcelable;
import p038E3.C0756Q;

/* renamed from: y1.b */
/* loaded from: classes3.dex */
public abstract class AbstractC12058b implements Parcelable {

    /* renamed from: m */
    public final Parcelable f50852m;

    /* renamed from: n */
    public static final C12057a f50851n = new C12057a();
    public static final Parcelable.Creator<AbstractC12058b> CREATOR = new C0756Q(2);

    public AbstractC12058b() {
        this.f50852m = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeParcelable(this.f50852m, i8);
    }

    public AbstractC12058b(Parcelable parcelable) {
        if (parcelable != null) {
            this.f50852m = parcelable == f50851n ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC12058b(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f50852m = readParcelable == null ? f50851n : readParcelable;
    }
}
