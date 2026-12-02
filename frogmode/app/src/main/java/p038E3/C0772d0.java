package p038E3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p023C5.C0463a;

/* renamed from: E3.d0 */
/* loaded from: classes3.dex */
public final class C0772d0 implements Parcelable {
    public static final Parcelable.Creator<C0772d0> CREATOR = new C0463a(3);

    /* renamed from: m */
    public int f2708m;

    /* renamed from: n */
    public int f2709n;

    /* renamed from: o */
    public int f2710o;

    /* renamed from: p */
    public int[] f2711p;

    /* renamed from: q */
    public int f2712q;

    /* renamed from: r */
    public int[] f2713r;

    /* renamed from: s */
    public ArrayList f2714s;

    /* renamed from: t */
    public boolean f2715t;

    /* renamed from: u */
    public boolean f2716u;

    /* renamed from: v */
    public boolean f2717v;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f2708m);
        parcel.writeInt(this.f2709n);
        parcel.writeInt(this.f2710o);
        if (this.f2710o > 0) {
            parcel.writeIntArray(this.f2711p);
        }
        parcel.writeInt(this.f2712q);
        if (this.f2712q > 0) {
            parcel.writeIntArray(this.f2713r);
        }
        parcel.writeInt(this.f2715t ? 1 : 0);
        parcel.writeInt(this.f2716u ? 1 : 0);
        parcel.writeInt(this.f2717v ? 1 : 0);
        parcel.writeList(this.f2714s);
    }
}
