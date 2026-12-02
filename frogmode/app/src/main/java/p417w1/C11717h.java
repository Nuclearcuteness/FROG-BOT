package p417w1;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p008B.AbstractC0203L;
import p134P5.C3563z;

/* renamed from: w1.h */
/* loaded from: classes3.dex */
public final class C11717h extends View.BaseSavedState {
    public static final Parcelable.Creator<C11717h> CREATOR = new C3563z(28);

    /* renamed from: m */
    public int f49579m;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return AbstractC0203L.m514o(sb, this.f49579m, "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        super.writeToParcel(parcel, i8);
        parcel.writeInt(this.f49579m);
    }
}
