package p047F3;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: F3.g */
/* loaded from: classes3.dex */
public final class C1068g implements InterfaceC1069h {

    /* renamed from: e */
    public IBinder f3779e;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3779e;
    }

    @Override // p047F3.InterfaceC1069h
    /* renamed from: h0 */
    public final void mo2147h0(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1069h.f3780a);
            obtain.writeStringArray(strArr);
            this.f3779e.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
