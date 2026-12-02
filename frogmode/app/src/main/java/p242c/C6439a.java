package p242c;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: c.a */
/* loaded from: classes3.dex */
public final class C6439a implements InterfaceC6440b {

    /* renamed from: e */
    public IBinder f25964e;

    @Override // p242c.InterfaceC6440b
    /* renamed from: K1 */
    public final void mo11052K1(int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC6440b.f25965d);
            obtain.writeInt(i8);
            if (bundle != null) {
                obtain.writeInt(1);
                bundle.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f25964e.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f25964e;
    }
}
