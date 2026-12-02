package p396t3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.view.Surface;

/* renamed from: t3.m */
/* loaded from: classes3.dex */
public final class C11092m implements InterfaceC11095n {

    /* renamed from: e */
    public IBinder f47163e;

    @Override // p396t3.InterfaceC11095n
    /* renamed from: A0 */
    public final void mo18227A0(InterfaceC11089l interfaceC11089l, int i8, int i9, int i10, int i11) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            obtain.writeInt(i10);
            obtain.writeInt(i11);
            this.f47163e.transact(3023, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: B1 */
    public final void mo18228B1(InterfaceC11089l interfaceC11089l, int i8, int i9, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            AbstractC11085j1.m18288c(obtain, bundle);
            this.f47163e.transact(3030, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: C1 */
    public final void mo18229C1(InterfaceC11089l interfaceC11089l, int i8, long j8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeLong(j8);
            this.f47163e.transact(3038, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: E */
    public final void mo18231E(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            this.f47163e.transact(3017, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: F1 */
    public final void mo18232F1(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            this.f47163e.transact(3037, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: H */
    public final void mo18233H(InterfaceC11089l interfaceC11089l) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            this.f47163e.transact(3045, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: H0 */
    public final void mo18234H0(InterfaceC11089l interfaceC11089l, int i8, Surface surface) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, surface);
            this.f47163e.transact(3044, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: I0 */
    public final void mo18235I0(InterfaceC11089l interfaceC11089l, int i8, boolean z8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(z8 ? 1 : 0);
            this.f47163e.transact(3013, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: K */
    public final void mo18236K(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3047, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: M0 */
    public final void mo18237M0(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3041, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: N0 */
    public final void mo18238N0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, bundle);
            this.f47163e.transact(3027, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: O */
    public final void mo18239O(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3046, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: O1 */
    public final void mo18240O1(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3043, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: Q */
    public final void mo18241Q(InterfaceC11089l interfaceC11089l, int i8, IBinder iBinder, boolean z8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeStrongBinder(iBinder);
            obtain.writeInt(1);
            this.f47163e.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: Q0 */
    public final void mo18242Q0(InterfaceC11089l interfaceC11089l, int i8, boolean z8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(z8 ? 1 : 0);
            this.f47163e.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: R */
    public final void mo18244R(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3004, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: T */
    public final void mo18247T(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle, boolean z8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, bundle);
            obtain.writeInt(z8 ? 1 : 0);
            this.f47163e.transact(3057, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: T0 */
    public final void mo18248T0(InterfaceC11089l interfaceC11089l, int i8, int i9, int i10) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            obtain.writeInt(i10);
            this.f47163e.transact(3051, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: U */
    public final void mo18249U(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, bundle);
            this.f47163e.transact(3014, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: U0 */
    public final void mo18250U0(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3026, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: W0 */
    public final void mo18252W0(InterfaceC11089l interfaceC11089l, int i8, float f8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeFloat(f8);
            this.f47163e.transact(3028, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: X0 */
    public final void mo18253X0(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3024, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: Y0 */
    public final void mo18254Y0(InterfaceC11089l interfaceC11089l, int i8, float f8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeFloat(f8);
            this.f47163e.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: Z0 */
    public final void mo18255Z0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle, boolean z8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, bundle);
            obtain.writeInt(1);
            this.f47163e.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: a0 */
    public final void mo18256a0(InterfaceC11089l interfaceC11089l, int i8, int i9, long j8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            obtain.writeLong(j8);
            this.f47163e.transact(3039, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f47163e;
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: b0 */
    public final void mo18257b0(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            this.f47163e.transact(3019, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: b1 */
    public final void mo18258b1(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, bundle);
            this.f47163e.transact(3015, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: c1 */
    public final void mo18259c1(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3036, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: d0 */
    public final void mo18260d0(InterfaceC11089l interfaceC11089l, int i8, int i9, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            AbstractC11085j1.m18288c(obtain, bundle);
            this.f47163e.transact(3055, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: g1 */
    public final void mo18261g1(InterfaceC11089l interfaceC11089l, int i8, int i9, int i10) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            obtain.writeInt(i10);
            this.f47163e.transact(3020, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: j0 */
    public final void mo18262j0(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            this.f47163e.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: l0 */
    public final void mo18264l0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle, Bundle bundle2) {
        Bundle bundle3 = Bundle.EMPTY;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, bundle);
            AbstractC11085j1.m18288c(obtain, bundle3);
            this.f47163e.transact(3016, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: l1 */
    public final void mo18265l1(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: m1 */
    public final void mo18266m1(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3040, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: n0 */
    public final void mo18267n0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, bundle);
            this.f47163e.transact(3048, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: o0 */
    public final void mo18268o0(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3025, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: o1 */
    public final void mo18269o1(InterfaceC11089l interfaceC11089l, int i8, int i9, int i10) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            obtain.writeInt(i10);
            this.f47163e.transact(3022, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: p0 */
    public final void mo18270p0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, bundle);
            this.f47163e.transact(3033, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: q0 */
    public final void mo18271q0(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3034, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: r0 */
    public final void mo18272r0(InterfaceC11089l interfaceC11089l, int i8, int i9, int i10, IBinder iBinder) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            obtain.writeInt(i10);
            obtain.writeStrongBinder(iBinder);
            this.f47163e.transact(3056, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: r1 */
    public final void mo18273r1(InterfaceC11089l interfaceC11089l, int i8, boolean z8, int i9) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(z8 ? 1 : 0);
            obtain.writeInt(i9);
            this.f47163e.transact(3054, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: s1 */
    public final void mo18274s1(InterfaceC11089l interfaceC11089l, int i8, IBinder iBinder, int i9, long j8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeStrongBinder(iBinder);
            obtain.writeInt(i9);
            obtain.writeLong(j8);
            this.f47163e.transact(3012, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: u0 */
    public final void mo18275u0(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            this.f47163e.transact(3053, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: v */
    public final void mo18276v(InterfaceC11089l interfaceC11089l, int i8, int i9, IBinder iBinder) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            obtain.writeStrongBinder(iBinder);
            this.f47163e.transact(3032, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: v0 */
    public final void mo18277v0(InterfaceC11089l interfaceC11089l, int i8, boolean z8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(z8 ? 1 : 0);
            this.f47163e.transact(3006, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: w */
    public final void mo18278w(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3021, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: x0 */
    public final void mo18279x0(InterfaceC11089l interfaceC11089l, int i8, Bundle bundle, long j8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            AbstractC11085j1.m18288c(obtain, bundle);
            obtain.writeLong(j8);
            this.f47163e.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: x1 */
    public final void mo18280x1(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3035, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: y0 */
    public final void mo18281y0(InterfaceC11089l interfaceC11089l, int i8, int i9) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeInt(i9);
            this.f47163e.transact(3052, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: z */
    public final void mo18282z(InterfaceC11089l interfaceC11089l, int i8, IBinder iBinder) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            obtain.writeStrongBinder(iBinder);
            this.f47163e.transact(3031, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11095n
    /* renamed from: z1 */
    public final void mo18283z1(InterfaceC11089l interfaceC11089l, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC11089l);
            obtain.writeInt(i8);
            this.f47163e.transact(3042, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
