package p279g2;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackSession;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.SparseBooleanArray;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Set;
import org.chromium.net.C10375b;
import p112N.C3113J;
import p129P.AbstractC3489c;
import p159S4.C4115U0;
import p172U1.C4676a0;
import p172U1.C4707q;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p189W0.C5179E;
import p199X1.AbstractC5622e;
import p288h2.AbstractC7550k;
import p288h2.C7552m;
import p288h2.C7557r;
import p300i5.AbstractC7979T1;
import p396t3.AbstractC11085j1;
import p396t3.BinderC11082i1;
import p396t3.C11008B0;
import p396t3.C11028L0;
import p396t3.C11096n0;
import p396t3.C11100o1;
import p396t3.C11112s1;
import p396t3.C11114t0;
import p396t3.C11117u0;
import p396t3.C11120v0;
import p396t3.C11124w1;
import p396t3.InterfaceC11111s0;

/* renamed from: g2.z */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7474z implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f30781m;

    /* renamed from: n */
    public final /* synthetic */ boolean f30782n;

    /* renamed from: o */
    public final /* synthetic */ Object f30783o;

    /* renamed from: p */
    public final /* synthetic */ Object f30784p;

    /* renamed from: q */
    public final /* synthetic */ Object f30785q;

    public /* synthetic */ RunnableC7474z(C3113J c3113j, C11117u0 c11117u0, boolean z8, C11114t0 c11114t0) {
        this.f30781m = 4;
        this.f30783o = c3113j;
        this.f30784p = c11117u0;
        this.f30782n = z8;
        this.f30785q = c11114t0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlaybackSession createPlaybackSession;
        C7552m c7552m;
        LogSessionId sessionId;
        boolean equals;
        LogSessionId unused;
        int i8 = 0;
        switch (this.f30781m) {
            case 0:
                Context context = (Context) this.f30783o;
                boolean z8 = this.f30782n;
                C7402D c7402d = (C7402D) this.f30784p;
                C7557r c7557r = (C7557r) this.f30785q;
                MediaMetricsManager m13093b = AbstractC7550k.m13093b(context.getSystemService("media_metrics"));
                if (m13093b == null) {
                    c7552m = null;
                } else {
                    createPlaybackSession = m13093b.createPlaybackSession();
                    c7552m = new C7552m(context, createPlaybackSession);
                }
                if (c7552m == null) {
                    AbstractC5622e.m9364k("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z8) {
                    c7402d.m12789Z0(c7552m);
                }
                sessionId = c7552m.f31082d.getSessionId();
                synchronized (c7557r) {
                    C5179E c5179e = c7557r.f31202b;
                    c5179e.getClass();
                    LogSessionId logSessionId = (LogSessionId) c5179e.f20878n;
                    unused = LogSessionId.LOG_SESSION_ID_NONE;
                    equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
                    AbstractC3489c.m6426F(equals);
                    c5179e.f20878n = sessionId;
                }
                return;
            case 1:
                C5136g0 c5136g0 = (C5136g0) this.f30783o;
                Set set = AbstractC7979T1.f33363a;
                if (!((Boolean) c5136g0.getValue()).booleanValue()) {
                    ((InterfaceC5122Z) this.f30784p).setValue(Boolean.valueOf(this.f30782n));
                }
                c5136g0.setValue(Boolean.TRUE);
                AbstractC5147m.m8423B((C5130d0) this.f30785q, 1);
                return;
            case 2:
                ((C11096n0) this.f30783o).m18326h((C11120v0) this.f30784p, (C10375b) this.f30785q, this.f30782n);
                return;
            case 3:
                C11008B0 c11008b0 = (C11008B0) this.f30783o;
                BinderC11082i1 binderC11082i1 = c11008b0.f46794g;
                C11114t0 c11114t0 = (C11114t0) this.f30784p;
                if (this.f30782n) {
                    C11112s1 c11112s1 = new C11112s1("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY);
                    try {
                        C4115U0 m223s = binderC11082i1.f47109f.m223s(c11114t0);
                        if (m223s != null) {
                            i8 = m223s.m7310l(C11008B0.f46783E).f47283t;
                        } else if (c11008b0.m18001i(c11114t0)) {
                            AbstractC6577C.m11693F(new C11124w1(0));
                        } else {
                            AbstractC6577C.m11693F(new C11124w1(-100));
                        }
                        InterfaceC11111s0 interfaceC11111s0 = c11114t0.f47312e;
                        if (interfaceC11111s0 != null) {
                            interfaceC11111s0.mo15112g(i8, c11112s1);
                        }
                    } catch (DeadObjectException unused2) {
                        c11008b0.f46794g.f47109f.m201F(c11114t0);
                        AbstractC6577C.m11693F(new C11124w1(-100));
                    } catch (RemoteException e3) {
                        AbstractC5622e.m9365l("MediaSessionImpl", "Exception in " + c11114t0, e3);
                        AbstractC6577C.m11693F(new C11124w1(-1));
                    }
                }
                ((Runnable) this.f30785q).run();
                binderC11082i1.f47109f.m212h(c11114t0);
                return;
            default:
                C11028L0 c11028l0 = (C11028L0) ((C3113J) this.f30783o).f11146p;
                C11100o1 c11100o1 = c11028l0.f46873h.f46807t;
                AbstractC11085j1.m18297l(c11100o1, (C11117u0) this.f30784p);
                int mo5700b = c11100o1.mo5700b();
                if (mo5700b == 1) {
                    if (c11100o1.mo5680Q0(2)) {
                        c11100o1.mo5702c();
                    }
                } else if (mo5700b == 4 && c11100o1.mo5680Q0(4)) {
                    c11100o1.mo5691W();
                }
                boolean z9 = this.f30782n;
                if (z9 && c11100o1.mo5680Q0(1)) {
                    c11100o1.mo5712h();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                for (int i9 : new int[]{31, 2}) {
                    AbstractC3489c.m6426F(!false);
                    sparseBooleanArray.append(i9, true);
                }
                if (z9) {
                    AbstractC3489c.m6426F(!false);
                    sparseBooleanArray.append(1, true);
                }
                AbstractC3489c.m6426F(true);
                c11028l0.f46873h.m18009r((C11114t0) this.f30785q, new C4676a0(new C4707q(sparseBooleanArray)));
                return;
        }
    }

    public /* synthetic */ RunnableC7474z(Object obj, Object obj2, Object obj3, boolean z8, int i8) {
        this.f30781m = i8;
        this.f30783o = obj;
        this.f30782n = z8;
        this.f30784p = obj2;
        this.f30785q = obj3;
    }

    public /* synthetic */ RunnableC7474z(C11096n0 c11096n0, C11120v0 c11120v0, C10375b c10375b, boolean z8) {
        this.f30781m = 2;
        this.f30783o = c11096n0;
        this.f30784p = c11120v0;
        this.f30785q = c10375b;
        this.f30782n = z8;
    }

    public /* synthetic */ RunnableC7474z(boolean z8, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0) {
        this.f30781m = 1;
        this.f30782n = z8;
        this.f30783o = c5136g0;
        this.f30784p = interfaceC5122Z;
        this.f30785q = c5130d0;
    }
}
