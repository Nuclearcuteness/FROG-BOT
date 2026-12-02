package p035E;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: E.e */
/* loaded from: classes.dex */
public final class C0677e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new C0679f(parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i8) {
        return new C0679f[i8];
    }
}
