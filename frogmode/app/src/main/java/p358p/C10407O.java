package p358p;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p134P5.C3563z;

/* renamed from: p.O */
/* loaded from: classes3.dex */
public final class C10407O extends View.BaseSavedState {
    public static final Parcelable.Creator<C10407O> CREATOR = new C3563z(14);

    /* renamed from: m */
    public boolean f44360m;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        super.writeToParcel(parcel, i8);
        parcel.writeByte(this.f44360m ? (byte) 1 : (byte) 0);
    }
}
