package p070I0;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import p041E6.C0916o;
import p050F6.C1144m;
import p093K6.InterfaceC2723j;
import p293h7.AbstractC7719z;
import p442z0.AbstractC12295c;

/* renamed from: I0.h0 */
/* loaded from: classes.dex */
public final class C1607h0 extends AbstractC7719z {

    /* renamed from: y */
    public static final C0916o f5637y = AbstractC12295c.m19507B(C1579X.f5563u);

    /* renamed from: z */
    public static final C1601f0 f5638z = new C1601f0(0);

    /* renamed from: o */
    public final Choreographer f5639o;

    /* renamed from: p */
    public final Handler f5640p;

    /* renamed from: u */
    public boolean f5645u;

    /* renamed from: v */
    public boolean f5646v;

    /* renamed from: x */
    public final C1613j0 f5648x;

    /* renamed from: q */
    public final Object f5641q = new Object();

    /* renamed from: r */
    public final C1144m f5642r = new C1144m();

    /* renamed from: s */
    public ArrayList f5643s = new ArrayList();

    /* renamed from: t */
    public ArrayList f5644t = new ArrayList();

    /* renamed from: w */
    public final ChoreographerFrameCallbackC1604g0 f5647w = new ChoreographerFrameCallbackC1604g0(this);

    public C1607h0(Choreographer choreographer, Handler handler) {
        this.f5639o = choreographer;
        this.f5640p = handler;
        this.f5648x = new C1613j0(choreographer, this);
    }

    /* renamed from: U */
    public static final void m3538U(C1607h0 c1607h0) {
        boolean z8;
        do {
            Runnable m3540V = c1607h0.m3540V();
            while (m3540V != null) {
                m3540V.run();
                m3540V = c1607h0.m3540V();
            }
            synchronized (c1607h0.f5641q) {
                if (c1607h0.f5642r.isEmpty()) {
                    z8 = false;
                    c1607h0.f5645u = false;
                } else {
                    z8 = true;
                }
            }
        } while (z8);
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: Q */
    public final void mo3539Q(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        synchronized (this.f5641q) {
            this.f5642r.addLast(runnable);
            if (!this.f5645u) {
                this.f5645u = true;
                this.f5640p.post(this.f5647w);
                if (!this.f5646v) {
                    this.f5646v = true;
                    this.f5639o.postFrameCallback(this.f5647w);
                }
            }
        }
    }

    /* renamed from: V */
    public final Runnable m3540V() {
        Runnable runnable;
        synchronized (this.f5641q) {
            runnable = (Runnable) this.f5642r.m2258t();
        }
        return runnable;
    }
}
