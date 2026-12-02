package p134P5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: P5.r */
/* loaded from: classes3.dex */
public final class C3555r implements IInterface {

    /* renamed from: e */
    public final IBinder f12911e;

    public C3555r(IBinder iBinder) {
        this.f12911e = iBinder;
    }

    /* renamed from: W */
    public final void m6539W(BinderC3558u binderC3558u, C3542e c3542e) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(binderC3558u);
            obtain.writeInt(1);
            C3563z.m6548a(c3542e, obtain, 0);
            this.f12911e.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f12911e;
    }
}
