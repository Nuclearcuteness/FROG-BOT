package p396t3;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;
import p301i6.C8354n0;

/* renamed from: t3.k */
/* loaded from: classes3.dex */
public final class C11086k implements InterfaceC11089l {

    /* renamed from: e */
    public IBinder f47148e;

    @Override // p396t3.InterfaceC11089l
    /* renamed from: B */
    public final void mo18205B(int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18298m(obtain, bundle);
            this.f47148e.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: D1 */
    public final void mo18207D1(int i8, Bundle bundle, Bundle bundle2) {
        Bundle bundle3 = Bundle.EMPTY;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18298m(obtain, bundle);
            AbstractC11085j1.m18298m(obtain, bundle3);
            this.f47148e.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: G1 */
    public final void mo18208G1(int i8, Bundle bundle, Bundle bundle2) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18298m(obtain, bundle);
            AbstractC11085j1.m18298m(obtain, bundle2);
            this.f47148e.transact(3013, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: J1 */
    public final void mo18209J1(int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18298m(obtain, bundle);
            this.f47148e.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: K0 */
    public final void mo18210K0(int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18298m(obtain, bundle);
            this.f47148e.transact(3001, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: L1 */
    public final void mo18211L1(int i8, List list) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18289d(obtain, (C8354n0) list);
            this.f47148e.transact(3016, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: a */
    public final void mo18213a() {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(0);
            this.f47148e.transact(3006, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f47148e;
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: f */
    public final void mo18214f(int i8, PendingIntent pendingIntent) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18298m(obtain, pendingIntent);
            this.f47148e.transact(3014, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: m */
    public final void mo18216m(int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            this.f47148e.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: t1 */
    public final void mo18217t1(int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18298m(obtain, bundle);
            this.f47148e.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: u */
    public final void mo18218u(int i8, List list) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18289d(obtain, (C8354n0) list);
            this.f47148e.transact(3004, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: w0 */
    public final void mo18219w0(Bundle bundle, int i8, boolean z8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18298m(obtain, bundle);
            obtain.writeInt(z8 ? 1 : 0);
            this.f47148e.transact(3007, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: y1 */
    public final void mo18220y1(int i8, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i8);
            AbstractC11085j1.m18298m(obtain, bundle);
            this.f47148e.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
