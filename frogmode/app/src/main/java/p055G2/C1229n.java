package p055G2;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import p172U1.C4657H0;
import p199X1.AbstractC5617G;
import p279g2.C7452o;
import p379r2.InterfaceC10759k;
import p403u3.C11272S;

/* renamed from: G2.n */
/* loaded from: classes3.dex */
public final class C1229n implements Handler.Callback {

    /* renamed from: m */
    public final Handler f4219m;

    /* renamed from: n */
    public final /* synthetic */ C1230o f4220n;

    public C1229n(C1230o c1230o, InterfaceC10759k interfaceC10759k) {
        this.f4220n = c1230o;
        Handler m9308n = AbstractC5617G.m9308n(this);
        this.f4219m = m9308n;
        interfaceC10759k.mo7311m(this, m9308n);
    }

    /* renamed from: a */
    public final void m2571a(long j8) {
        Surface surface;
        C1230o c1230o = this.f4220n;
        if (this != c1230o.f4227D1 || c1230o.f45814Y == null) {
            return;
        }
        if (j8 == Long.MAX_VALUE) {
            c1230o.f45789I0 = true;
            return;
        }
        try {
            c1230o.m17284N0(j8);
            C4657H0 c4657h0 = c1230o.f4264y1;
            boolean equals = c4657h0.equals(C4657H0.f18078d);
            C11272S c11272s = c1230o.f4235V0;
            if (!equals && !c4657h0.equals(c1230o.f4265z1)) {
                c1230o.f4265z1 = c4657h0;
                c11272s.m18516W(c4657h0);
            }
            c1230o.f45793K0.f30611e++;
            C1200G c1200g = c1230o.f4238Y0;
            boolean z8 = c1200g.f4113e != 3;
            c1200g.f4113e = 3;
            c1200g.f4120l.getClass();
            c1200g.f4115g = AbstractC5617G.m9277V(SystemClock.elapsedRealtime());
            if (z8 && (surface = c1230o.f4249j1) != null) {
                Handler handler = (Handler) c11272s.f47926n;
                if (handler != null) {
                    handler.post(new RunnableC1208O(c11272s, surface, SystemClock.elapsedRealtime()));
                }
                c1230o.f4252m1 = true;
            }
            c1230o.mo2615s0(j8);
        } catch (C7452o e3) {
            c1230o.f45791J0 = e3;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i8 = message.arg1;
        int i9 = message.arg2;
        String str = AbstractC5617G.f22445a;
        m2571a(((i8 & 4294967295L) << 32) | (4294967295L & i9));
        return true;
    }
}
