package p358p;

import android.os.Parcel;
import android.os.Parcelable;
import p038E3.C0756Q;
import p434y1.AbstractC12058b;

/* renamed from: p.a1 */
/* loaded from: classes3.dex */
public final class C10432a1 extends AbstractC12058b {
    public static final Parcelable.Creator<C10432a1> CREATOR = new C0756Q(1);

    /* renamed from: o */
    public int f44410o;

    /* renamed from: p */
    public boolean f44411p;

    public C10432a1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f44410o = parcel.readInt();
        this.f44411p = parcel.readInt() != 0;
    }

    @Override // p434y1.AbstractC12058b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        super.writeToParcel(parcel, i8);
        parcel.writeInt(this.f44410o);
        parcel.writeInt(this.f44411p ? 1 : 0);
    }
}
