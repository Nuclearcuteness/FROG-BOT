package p403u3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: u3.e */
/* loaded from: classes3.dex */
public final class C11286e implements InterfaceC11287f {

    /* renamed from: e */
    public IBinder f47967e;

    @Override // p403u3.InterfaceC11287f
    /* renamed from: I1 */
    public final void mo18472I1(String str, Bundle bundle) {
        Bundle bundle2 = Bundle.EMPTY;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeString(str);
            if (bundle2 != null) {
                obtain.writeInt(1);
                bundle2.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            if (!this.f47967e.transact(1, obtain, null, 1)) {
                int i8 = BinderC11255A.f47877f;
            }
            obtain.recycle();
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // p403u3.InterfaceC11287f
    /* renamed from: L0 */
    public final void mo18473L0(C11281a0 c11281a0) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeInt(1);
            c11281a0.writeToParcel(obtain, 0);
            if (!this.f47967e.transact(3, obtain, null, 1)) {
                int i8 = BinderC11255A.f47877f;
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f47967e;
    }

    @Override // p403u3.InterfaceC11287f
    /* renamed from: k */
    public final void mo18474k(int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeInt(i8);
            if (!this.f47967e.transact(9, obtain, null, 1)) {
                int i9 = BinderC11255A.f47877f;
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // p403u3.InterfaceC11287f
    /* renamed from: s0 */
    public final void mo18475s0(int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeInt(i8);
            if (!this.f47967e.transact(12, obtain, null, 1)) {
                int i9 = BinderC11255A.f47877f;
            }
        } finally {
            obtain.recycle();
        }
    }
}
