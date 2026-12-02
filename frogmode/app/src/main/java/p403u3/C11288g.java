package p403u3;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: u3.g */
/* loaded from: classes3.dex */
public final class C11288g implements InterfaceC11289h {

    /* renamed from: e */
    public IBinder f47968e;

    @Override // p403u3.InterfaceC11289h
    /* renamed from: S */
    public final void mo18481S(InterfaceC11287f interfaceC11287f) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            obtain.writeStrongBinder((BinderC11255A) interfaceC11287f);
            if (!this.f47968e.transact(4, obtain, obtain2, 0)) {
                int i8 = BinderC11265K.f47902f;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f47968e;
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: b */
    public final C11281a0 mo18482b() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.f47968e.transact(28, obtain, obtain2, 0)) {
                int i8 = BinderC11265K.f47902f;
            }
            obtain2.readException();
            return obtain2.readInt() != 0 ? C11281a0.CREATOR.createFromParcel(obtain2) : null;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: d */
    public final int mo18483d() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.f47968e.transact(37, obtain, obtain2, 0)) {
                int i8 = BinderC11265K.f47902f;
            }
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: n */
    public final int mo18484n() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.f47968e.transact(47, obtain, obtain2, 0)) {
                int i8 = BinderC11265K.f47902f;
            }
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: o */
    public final boolean mo18485o() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.f47968e.transact(45, obtain, obtain2, 0)) {
                int i8 = BinderC11265K.f47902f;
            }
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: p1 */
    public final void mo18486p1(InterfaceC11287f interfaceC11287f) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            obtain.writeStrongBinder((BinderC11255A) interfaceC11287f);
            if (!this.f47968e.transact(3, obtain, obtain2, 0)) {
                int i8 = BinderC11265K.f47902f;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
