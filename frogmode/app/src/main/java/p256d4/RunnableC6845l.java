package p256d4;

import p166T3.C4521v;
import p174U3.C4737J;
import p174U3.C4743e;
import p174U3.C4749k;
import p195W6.AbstractC5444k;

/* renamed from: d4.l */
/* loaded from: classes.dex */
public final class RunnableC6845l implements Runnable {

    /* renamed from: m */
    public final C4743e f27386m;

    /* renamed from: n */
    public final C4749k f27387n;

    /* renamed from: o */
    public final boolean f27388o;

    /* renamed from: p */
    public final int f27389p;

    public RunnableC6845l(C4743e c4743e, C4749k c4749k, boolean z8, int i8) {
        AbstractC5444k.m9028h(c4743e, "processor");
        AbstractC5444k.m9028h(c4749k, "token");
        this.f27386m = c4743e;
        this.f27387n = c4749k;
        this.f27388o = z8;
        this.f27389p = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean m7840i;
        C4737J m7834b;
        if (this.f27388o) {
            C4743e c4743e = this.f27386m;
            C4749k c4749k = this.f27387n;
            int i8 = this.f27389p;
            c4743e.getClass();
            String str = c4749k.f18792a.f26241a;
            synchronized (c4743e.f18780k) {
                m7834b = c4743e.m7834b(str);
            }
            m7840i = C4743e.m7832e(str, m7834b, i8);
        } else {
            m7840i = this.f27386m.m7840i(this.f27387n, this.f27389p);
        }
        C4521v.m7575e().m7577a(C4521v.m7576g("StopWorkRunnable"), "StopWorkRunnable for " + this.f27387n.f18792a.f26241a + "; Processor.stopWork = " + m7840i);
    }
}
