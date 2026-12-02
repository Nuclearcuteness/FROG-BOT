package p242c;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: c.c */
/* loaded from: classes3.dex */
public final class BinderC6441c extends Binder implements InterfaceC6440b {

    /* renamed from: f */
    public static final /* synthetic */ int f25966f = 0;

    /* renamed from: e */
    public final /* synthetic */ C6442d f25967e;

    public BinderC6441c(C6442d c6442d) {
        this.f25967e = c6442d;
        attachInterface(this, InterfaceC6440b.f25965d);
    }

    @Override // p242c.InterfaceC6440b
    /* renamed from: K1 */
    public final void mo11052K1(int i8, Bundle bundle) {
        this.f25967e.mo9888a(i8, bundle);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        String str = InterfaceC6440b.f25965d;
        if (i8 >= 1 && i8 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i8 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i8 != 1) {
            return super.onTransact(i8, parcel, parcel2, i9);
        }
        mo11052K1(parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
