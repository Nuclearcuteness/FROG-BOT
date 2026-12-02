package p134P5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p101L5.C2959a;
import p142Q5.AbstractC3703a;

/* renamed from: P5.o */
/* loaded from: classes3.dex */
public final class C3552o extends AbstractC3703a {
    public static final Parcelable.Creator<C3552o> CREATOR = new C0463a(27);

    /* renamed from: m */
    public final int f12900m;

    /* renamed from: n */
    public final IBinder f12901n;

    /* renamed from: o */
    public final C2959a f12902o;

    /* renamed from: p */
    public final boolean f12903p;

    /* renamed from: q */
    public final boolean f12904q;

    public C3552o(int i8, IBinder iBinder, C2959a c2959a, boolean z8, boolean z9) {
        this.f12900m = i8;
        this.f12901n = iBinder;
        this.f12902o = c2959a;
        this.f12903p = z8;
        this.f12904q = z9;
    }

    public final boolean equals(Object obj) {
        Object c3537e;
        if (obj == null) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof C3552o)) {
                return false;
            }
            C3552o c3552o = (C3552o) obj;
            if (!this.f12902o.equals(c3552o.f12902o)) {
                return false;
            }
            Object obj2 = null;
            IBinder iBinder = this.f12901n;
            if (iBinder == null) {
                c3537e = null;
            } else {
                int i8 = AbstractBinderC3538a.f12842f;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                c3537e = queryLocalInterface instanceof InterfaceC3543f ? (InterfaceC3543f) queryLocalInterface : new C3537E(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            IBinder iBinder2 = c3552o.f12901n;
            if (iBinder2 != null) {
                int i9 = AbstractBinderC3538a.f12842f;
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                obj2 = queryLocalInterface2 instanceof InterfaceC3543f ? (InterfaceC3543f) queryLocalInterface2 : new C3537E(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            if (!AbstractC3556s.m6547h(c3537e, obj2)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f12900m);
        AbstractC1957d.m4054O(parcel, 2, this.f12901n);
        AbstractC1957d.m4057R(parcel, 3, this.f12902o, i8);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f12903p ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 5, 4);
        parcel.writeInt(this.f12904q ? 1 : 0);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
