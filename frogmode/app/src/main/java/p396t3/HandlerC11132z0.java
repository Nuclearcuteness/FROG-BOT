package p396t3;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import p003A2.C0064d0;
import p129P.AbstractC3489c;
import p159S4.C4115U0;
import p172U1.C4676a0;
import p199X1.AbstractC5622e;
import p301i6.AbstractC8318Q;

/* renamed from: t3.z0 */
/* loaded from: classes3.dex */
public final class HandlerC11132z0 extends Handler {

    /* renamed from: a */
    public boolean f47387a;

    /* renamed from: b */
    public boolean f47388b;

    /* renamed from: c */
    public final /* synthetic */ C11008B0 f47389c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC11132z0(C11008B0 c11008b0, Looper looper) {
        super(looper);
        this.f47389c = c11008b0;
        this.f47387a = true;
        this.f47388b = true;
    }

    /* renamed from: a */
    public final void m18396a(boolean z8, boolean z9) {
        boolean z10 = false;
        this.f47387a = this.f47387a && z8;
        if (this.f47388b && z9) {
            z10 = true;
        }
        this.f47388b = z10;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C11114t0 c11114t0;
        int i8;
        C11094m1 c11094m1;
        if (message.what != 1) {
            throw new IllegalStateException("Invalid message what=" + message.what);
        }
        C11008B0 c11008b0 = this.f47389c;
        C11094m1 m18313n = c11008b0.f46806s.m18313n(c11008b0.f46807t.m18334c1(), c11008b0.f46807t.m18332a1(), c11008b0.f46806s.f47215k);
        c11008b0.f46806s = m18313n;
        boolean z8 = this.f47387a;
        boolean z9 = this.f47388b;
        BinderC11082i1 binderC11082i1 = c11008b0.f46794g;
        C11094m1 m18230D0 = binderC11082i1.m18230D0(m18313n);
        C0064d0 c0064d0 = binderC11082i1.f47109f;
        AbstractC8318Q m218n = c0064d0.m218n();
        for (int i9 = 0; i9 < m218n.size(); i9++) {
            C11114t0 c11114t02 = (C11114t0) m218n.get(i9);
            try {
                C4115U0 m223s = c0064d0.m223s(c11114t02);
                if (m223s != null) {
                    i8 = m223s.m7318u();
                } else if (!c11008b0.m18001i(c11114t02)) {
                    break;
                } else {
                    i8 = 0;
                }
                C11094m1 m222r = c0064d0.m222r(c11114t02);
                if (m222r == null) {
                    c0064d0.m221q(c11114t02);
                    C4676a0 m18295j = AbstractC11085j1.m18295j(c0064d0.m217m(c11114t02), c11008b0.f46807t.mo6092B());
                    try {
                        InterfaceC11111s0 interfaceC11111s0 = c11114t02.f47312e;
                        AbstractC3489c.m6427G(interfaceC11111s0);
                        if (m222r == null) {
                            c11114t0 = c11114t02;
                            c11094m1 = m18230D0;
                        } else {
                            c11114t0 = c11114t02;
                            c11094m1 = m222r;
                        }
                        try {
                            interfaceC11111s0.mo15109c(i8, c11094m1, m18295j, z8, z9);
                        } catch (DeadObjectException unused) {
                            binderC11082i1.f47109f.m201F(c11114t0);
                        } catch (RemoteException e3) {
                            e = e3;
                            AbstractC5622e.m9365l("MediaSessionImpl", "Exception in " + c11114t0, e);
                        }
                    } catch (DeadObjectException unused2) {
                        c11114t0 = c11114t02;
                    } catch (RemoteException e8) {
                        e = e8;
                        c11114t0 = c11114t02;
                    }
                }
            } catch (DeadObjectException unused3) {
                c11114t0 = c11114t02;
            } catch (RemoteException e9) {
                e = e9;
                c11114t0 = c11114t02;
            }
        }
        this.f47387a = true;
        this.f47388b = true;
    }
}
