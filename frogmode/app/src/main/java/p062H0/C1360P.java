package p062H0;

import p001A0.C0020b;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;

/* renamed from: H0.P */
/* loaded from: classes.dex */
public final class C1360P {

    /* renamed from: a */
    public final C1351G f4740a;

    /* renamed from: b */
    public boolean f4741b;

    /* renamed from: d */
    public boolean f4743d;

    /* renamed from: e */
    public boolean f4744e;

    /* renamed from: f */
    public boolean f4745f;

    /* renamed from: g */
    public boolean f4746g;

    /* renamed from: h */
    public boolean f4747h;

    /* renamed from: i */
    public boolean f4748i;

    /* renamed from: j */
    public int f4749j;

    /* renamed from: k */
    public int f4750k;

    /* renamed from: l */
    public boolean f4751l;

    /* renamed from: m */
    public boolean f4752m;

    /* renamed from: n */
    public int f4753n;

    /* renamed from: o */
    public boolean f4754o;

    /* renamed from: p */
    public boolean f4755p;

    /* renamed from: q */
    public int f4756q;

    /* renamed from: s */
    public C1357M f4758s;

    /* renamed from: c */
    public int f4742c = 5;

    /* renamed from: r */
    public final C1358N f4757r = new C1358N(this);

    /* renamed from: t */
    public long f4759t = AbstractC3489c.m6451c(0, 0, 0, 15);

    /* renamed from: u */
    public final C0020b f4760u = new C0020b(10, this);

    public C1360P(C1351G c1351g) {
        this.f4740a = c1351g;
    }

    /* renamed from: a */
    public final AbstractC1383g0 m2933a() {
        return (AbstractC1383g0) this.f4740a.f4651J.f4809d;
    }

    /* renamed from: b */
    public final void m2934b(int i8) {
        int i9 = this.f4753n;
        this.f4753n = i8;
        if ((i9 == 0) != (i8 == 0)) {
            C1351G m2879s = this.f4740a.m2879s();
            C1360P c1360p = m2879s != null ? m2879s.f4652K : null;
            if (c1360p != null) {
                if (i8 == 0) {
                    c1360p.m2934b(c1360p.f4753n - 1);
                } else {
                    c1360p.m2934b(c1360p.f4753n + 1);
                }
            }
        }
    }

    /* renamed from: c */
    public final void m2935c(int i8) {
        int i9 = this.f4756q;
        this.f4756q = i8;
        if ((i9 == 0) != (i8 == 0)) {
            C1351G m2879s = this.f4740a.m2879s();
            C1360P c1360p = m2879s != null ? m2879s.f4652K : null;
            if (c1360p != null) {
                if (i8 == 0) {
                    c1360p.m2935c(c1360p.f4756q - 1);
                } else {
                    c1360p.m2935c(c1360p.f4756q + 1);
                }
            }
        }
    }

    /* renamed from: d */
    public final void m2936d(boolean z8) {
        if (this.f4752m != z8) {
            this.f4752m = z8;
            if (z8 && !this.f4751l) {
                m2934b(this.f4753n + 1);
            } else {
                if (z8 || this.f4751l) {
                    return;
                }
                m2934b(this.f4753n - 1);
            }
        }
    }

    /* renamed from: e */
    public final void m2937e(boolean z8) {
        if (this.f4751l != z8) {
            this.f4751l = z8;
            if (z8 && !this.f4752m) {
                m2934b(this.f4753n + 1);
            } else {
                if (z8 || this.f4752m) {
                    return;
                }
                m2934b(this.f4753n - 1);
            }
        }
    }

    /* renamed from: f */
    public final void m2938f(boolean z8) {
        if (this.f4755p != z8) {
            this.f4755p = z8;
            if (z8 && !this.f4754o) {
                m2935c(this.f4756q + 1);
            } else {
                if (z8 || this.f4754o) {
                    return;
                }
                m2935c(this.f4756q - 1);
            }
        }
    }

    /* renamed from: g */
    public final void m2939g(boolean z8) {
        if (this.f4754o != z8) {
            this.f4754o = z8;
            if (z8 && !this.f4755p) {
                m2935c(this.f4756q + 1);
            } else {
                if (z8 || this.f4755p) {
                    return;
                }
                m2935c(this.f4756q - 1);
            }
        }
    }

    /* renamed from: h */
    public final void m2940h() {
        C1358N c1358n = this.f4757r;
        Object obj = c1358n.f4711D;
        C1351G c1351g = this.f4740a;
        C1360P c1360p = c1358n.f4727T;
        if ((obj != null || c1360p.m2933a().mo2102h() != null) && c1358n.f4710C) {
            c1358n.f4710C = false;
            c1358n.f4711D = c1360p.m2933a().mo2102h();
            C1351G m2879s = c1351g.m2879s();
            if (m2879s != null) {
                C1351G.m2839T(m2879s, false, 7);
            }
        }
        C1357M c1357m = this.f4758s;
        if (c1357m != null) {
            Object obj2 = c1357m.f4696I;
            C1360P c1360p2 = c1357m.f4698K;
            if (obj2 == null) {
                AbstractC1365V mo2824I0 = c1360p2.m2933a().mo2824I0();
                AbstractC5444k.m9025e(mo2824I0);
                if (mo2824I0.f4776x.mo2102h() == null) {
                    return;
                }
            }
            if (c1357m.f4695H) {
                c1357m.f4695H = false;
                AbstractC1365V mo2824I02 = c1360p2.m2933a().mo2824I0();
                AbstractC5444k.m9025e(mo2824I02);
                c1357m.f4696I = mo2824I02.f4776x.mo2102h();
                if (AbstractC1382g.m3012m(c1351g)) {
                    C1351G m2879s2 = c1351g.m2879s();
                    if (m2879s2 != null) {
                        C1351G.m2839T(m2879s2, false, 7);
                        return;
                    }
                    return;
                }
                C1351G m2879s3 = c1351g.m2879s();
                if (m2879s3 != null) {
                    C1351G.m2838R(m2879s3, false, 7);
                }
            }
        }
    }
}
