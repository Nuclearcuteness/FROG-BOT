package p038E3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p023C5.C0463a;

/* renamed from: E3.c0 */
/* loaded from: classes3.dex */
public final class C0770c0 implements Parcelable {
    public static final Parcelable.Creator<C0770c0> CREATOR = new C0463a(2);

    /* renamed from: m */
    public int f2699m;

    /* renamed from: n */
    public int f2700n;

    /* renamed from: o */
    public int[] f2701o;

    /* renamed from: p */
    public boolean f2702p;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f2699m + ", mGapDir=" + this.f2700n + ", mHasUnwantedGapAfter=" + this.f2702p + ", mGapPerSpan=" + Arrays.toString(this.f2701o) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f2699m);
        parcel.writeInt(this.f2700n);
        parcel.writeInt(this.f2702p ? 1 : 0);
        int[] iArr = this.f2701o;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f2701o);
        }
    }
}
