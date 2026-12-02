package p083J5;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.internal.AbstractC6568a;
import com.google.android.gms.common.internal.BinderWrapper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import p040E5.C0876d;
import p040E5.C0897y;
import p049F5.C1092H;
import p101L5.C2959a;
import p118N5.C3196p;
import p134P5.AbstractC3556s;
import p134P5.C3540c;

/* renamed from: J5.v */
/* loaded from: classes3.dex */
public final class C1950v extends AbstractC6568a {

    /* renamed from: e0 */
    public static final C1930b f7028e0 = new C1930b("CastClientImpl", null);

    /* renamed from: f0 */
    public static final Object f7029f0 = new Object();

    /* renamed from: g0 */
    public static final Object f7030g0 = new Object();

    /* renamed from: L */
    public C0876d f7031L;

    /* renamed from: M */
    public final CastDevice f7032M;

    /* renamed from: N */
    public final C1092H f7033N;

    /* renamed from: O */
    public final HashMap f7034O;

    /* renamed from: P */
    public final long f7035P;

    /* renamed from: Q */
    public final Bundle f7036Q;

    /* renamed from: R */
    public BinderC1949u f7037R;

    /* renamed from: S */
    public String f7038S;

    /* renamed from: T */
    public boolean f7039T;

    /* renamed from: U */
    public boolean f7040U;

    /* renamed from: V */
    public boolean f7041V;

    /* renamed from: W */
    public double f7042W;

    /* renamed from: X */
    public C0897y f7043X;

    /* renamed from: Y */
    public int f7044Y;

    /* renamed from: Z */
    public int f7045Z;

    /* renamed from: a0 */
    public String f7046a0;

    /* renamed from: b0 */
    public String f7047b0;

    /* renamed from: c0 */
    public Bundle f7048c0;

    /* renamed from: d0 */
    public final HashMap f7049d0;

    public C1950v(Context context, Looper looper, C3540c c3540c, CastDevice castDevice, long j8, C1092H c1092h, Bundle bundle, C3196p c3196p, C3196p c3196p2) {
        super(context, looper, 10, c3540c, c3196p, c3196p2);
        this.f7032M = castDevice;
        this.f7033N = c1092h;
        this.f7035P = j8;
        this.f7036Q = bundle;
        this.f7034O = new HashMap();
        new AtomicLong(0L);
        this.f7049d0 = new HashMap();
        this.f7044Y = -1;
        this.f7045Z = -1;
        this.f7031L = null;
        this.f7038S = null;
        this.f7042W = 0.0d;
        m4029q();
        this.f7039T = false;
        this.f7043X = null;
        m4029q();
    }

    /* renamed from: o */
    public static void m4022o(C1950v c1950v, long j8) {
        synchronized (c1950v.f7049d0) {
            try {
                if (c1950v.f7049d0.remove(Long.valueOf(j8)) != null) {
                    throw new ClassCastException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a, p110M5.InterfaceC3084c
    /* renamed from: F */
    public final void mo4023F() {
        Object[] objArr = {this.f7037R, Boolean.valueOf(mo5466v())};
        C1930b c1930b = f7028e0;
        c1930b.m3977b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        BinderC1949u binderC1949u = this.f7037R;
        C1950v c1950v = null;
        this.f7037R = null;
        if (binderC1949u != null) {
            C1950v c1950v2 = (C1950v) binderC1949u.f7026f.getAndSet(null);
            if (c1950v2 != null) {
                c1950v2.f7044Y = -1;
                c1950v2.f7045Z = -1;
                c1950v2.f7031L = null;
                c1950v2.f7038S = null;
                c1950v2.f7042W = 0.0d;
                c1950v2.m4029q();
                c1950v2.f7039T = false;
                c1950v2.f7043X = null;
                c1950v = c1950v2;
            }
            if (c1950v != null) {
                m4028p();
                try {
                    try {
                        ((C1934f) m11621e()).m3981R1();
                    } finally {
                        super.mo4023F();
                    }
                } catch (RemoteException | IllegalStateException e3) {
                    c1930b.m3976a(e3, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        c1930b.m3977b("already disposed, so short-circuiting", new Object[0]);
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: a */
    public final /* synthetic */ IInterface mo4017a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return queryLocalInterface instanceof C1934f ? (C1934f) queryLocalInterface : new C1934f(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: c */
    public final Bundle mo4024c() {
        Bundle bundle = this.f7048c0;
        if (bundle == null) {
            return null;
        }
        this.f7048c0 = null;
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: d */
    public final Bundle mo4025d() {
        Bundle bundle = new Bundle();
        f7028e0.m3977b("getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s", this.f7046a0, this.f7047b0);
        CastDevice castDevice = this.f7032M;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", this.f7035P);
        Bundle bundle2 = this.f7036Q;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        BinderC1949u binderC1949u = new BinderC1949u(this);
        this.f7037R = binderC1949u;
        bundle.putParcelable("listener", new BinderWrapper(binderC1949u));
        String str = this.f7046a0;
        if (str != null) {
            bundle.putString("last_application_id", str);
            String str2 = this.f7047b0;
            if (str2 != null) {
                bundle.putString("last_session_id", str2);
            }
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: f */
    public final String mo4019f() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: g */
    public final String mo4020g() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: i */
    public final void mo4026i(C2959a c2959a) {
        super.mo4026i(c2959a);
        m4028p();
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: j */
    public final void mo4027j(int i8, IBinder iBinder, Bundle bundle, int i9) {
        f7028e0.m3977b("in onPostInitHandler; statusCode=%d", Integer.valueOf(i8));
        if (i8 == 0 || i8 == 2300) {
            this.f7040U = true;
            this.f7041V = true;
        }
        if (i8 == 2300) {
            Bundle bundle2 = new Bundle();
            this.f7048c0 = bundle2;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING", true);
            i8 = 0;
        }
        super.mo4027j(i8, iBinder, bundle, i9);
    }

    /* renamed from: p */
    public final void m4028p() {
        f7028e0.m3977b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.f7034O) {
            this.f7034O.clear();
        }
    }

    /* renamed from: q */
    public final void m4029q() {
        CastDevice castDevice = this.f7032M;
        AbstractC3556s.m6545f(castDevice, "device should not be null");
        if (castDevice.m11602c(2048) || !castDevice.m11602c(4) || castDevice.m11602c(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.f26628q);
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: z */
    public final int mo4021z() {
        return 12800000;
    }
}
