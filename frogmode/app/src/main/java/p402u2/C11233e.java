package p402u2;

import android.os.Handler;
import p037E2.InterfaceC0730l;
import p055G2.RunnableC1237v;
import p072I2.C1740l;
import p072I2.C1747s;
import p181V1.AbstractC4881d;
import p199X1.AbstractC5617G;
import p317k2.C8991t;
import p358p.C10463l;
import p396t3.C11053Y0;

/* renamed from: u2.e */
/* loaded from: classes3.dex */
public final class C11233e implements InterfaceC0730l {

    /* renamed from: m */
    public final int f47734m;

    /* renamed from: n */
    public final C11248t f47735n;

    /* renamed from: o */
    public final C11053Y0 f47736o;

    /* renamed from: p */
    public final C8991t f47737p;

    /* renamed from: r */
    public final C10463l f47739r;

    /* renamed from: s */
    public InterfaceC11232d f47740s;

    /* renamed from: t */
    public C11234f f47741t;

    /* renamed from: u */
    public C1740l f47742u;

    /* renamed from: v */
    public volatile boolean f47743v;

    /* renamed from: x */
    public volatile long f47745x;

    /* renamed from: q */
    public final Handler f47738q = AbstractC5617G.m9308n(null);

    /* renamed from: w */
    public volatile long f47744w = -9223372036854775807L;

    public C11233e(int i8, C11248t c11248t, C11053Y0 c11053y0, C8991t c8991t, C10463l c10463l) {
        this.f47734m = i8;
        this.f47735n = c11248t;
        this.f47736o = c11053y0;
        this.f47737p = c8991t;
        this.f47739r = c10463l;
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        if (this.f47743v) {
            this.f47743v = false;
        }
        try {
            if (this.f47740s == null) {
                InterfaceC11232d m16765L = this.f47739r.m16765L(this.f47734m);
                this.f47740s = m16765L;
                this.f47738q.post(new RunnableC1237v(this, m16765L.mo18441h(), this.f47740s, 17));
                InterfaceC11232d interfaceC11232d = this.f47740s;
                interfaceC11232d.getClass();
                this.f47742u = new C1740l(interfaceC11232d, 0L, -1L);
                C11234f c11234f = new C11234f(this.f47735n.f47846a, this.f47734m);
                this.f47741t = c11234f;
                c11234f.mo332i(this.f47737p);
            }
            while (!this.f47743v) {
                if (this.f47744w != -9223372036854775807L) {
                    C11234f c11234f2 = this.f47741t;
                    c11234f2.getClass();
                    c11234f2.mo328b(this.f47745x, this.f47744w);
                    this.f47744w = -9223372036854775807L;
                }
                C11234f c11234f3 = this.f47741t;
                c11234f3.getClass();
                C1740l c1740l = this.f47742u;
                c1740l.getClass();
                if (c11234f3.mo333m(c1740l, new C1747s()) == -1) {
                    break;
                }
            }
            this.f47743v = false;
            InterfaceC11232d interfaceC11232d2 = this.f47740s;
            interfaceC11232d2.getClass();
            if (interfaceC11232d2.mo18439A()) {
                AbstractC4881d.m8105i(this.f47740s);
                this.f47740s = null;
            }
        } catch (Throwable th) {
            InterfaceC11232d interfaceC11232d3 = this.f47740s;
            interfaceC11232d3.getClass();
            if (interfaceC11232d3.mo18439A()) {
                AbstractC4881d.m8105i(this.f47740s);
                this.f47740s = null;
            }
            throw th;
        }
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
        this.f47743v = true;
    }
}
