package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p134P5.C3563z;
import p140Q3.C3658c;
import p140Q3.InterfaceC3659d;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C3563z(3);

    /* renamed from: m */
    public final InterfaceC3659d f25385m;

    public ParcelImpl(InterfaceC3659d interfaceC3659d) {
        this.f25385m = interfaceC3659d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        new C3658c(parcel).m6831l(this.f25385m);
    }

    public ParcelImpl(Parcel parcel) {
        this.f25385m = new C3658c(parcel).m6827h();
    }
}
