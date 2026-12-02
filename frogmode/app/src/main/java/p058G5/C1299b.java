package p058G5;

import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: G5.b */
/* loaded from: classes3.dex */
public final class C1299b extends AbstractC3703a {
    public static final Parcelable.Creator<C1299b> CREATOR = new C0463a(9);

    /* renamed from: m */
    public final int f4441m;

    /* renamed from: n */
    public final int f4442n;

    /* renamed from: o */
    public final int f4443o;

    public C1299b(int i8, int i9, int i10) {
        this.f4441m = i8;
        this.f4442n = i9;
        this.f4443o = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f4441m);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f4442n);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f4443o);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
