package p403u3;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import p134P5.C3563z;

/* renamed from: u3.P */
/* loaded from: classes3.dex */
public final class C11270P implements Parcelable {
    public static final Parcelable.Creator<C11270P> CREATOR = new C3563z(22);

    /* renamed from: m */
    public ResultReceiver f47920m;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        this.f47920m.writeToParcel(parcel, i8);
    }
}
