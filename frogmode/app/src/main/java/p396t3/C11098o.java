package p396t3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: t3.o */
/* loaded from: classes3.dex */
public final class C11098o implements InterfaceC11101p {

    /* renamed from: e */
    public IBinder f47253e;

    @Override // p396t3.InterfaceC11101p
    /* renamed from: Z */
    public final void mo18031Z(InterfaceC11089l interfaceC11089l, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSessionService");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            this.f47253e.transact(3001, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f47253e;
    }
}
