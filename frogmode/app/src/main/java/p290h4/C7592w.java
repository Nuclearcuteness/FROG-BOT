package p290h4;

import android.os.SystemClock;
import p009B0.C0307x;
import p044F0.AbstractC1022e0;
import p044F0.InterfaceC1031j;
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5136g0;
import p333m0.AbstractC10102f;
import p350o0.C10336f;
import p359p0.AbstractC10549y;
import p377r0.InterfaceC10742d;
import p400u0.AbstractC11205b;

/* renamed from: h4.w */
/* loaded from: classes.dex */
public final class C7592w extends AbstractC11205b {

    /* renamed from: q */
    public AbstractC11205b f31339q;

    /* renamed from: r */
    public final AbstractC11205b f31340r;

    /* renamed from: s */
    public final InterfaceC1031j f31341s;

    /* renamed from: t */
    public final int f31342t;

    /* renamed from: u */
    public final boolean f31343u;

    /* renamed from: x */
    public boolean f31346x;

    /* renamed from: v */
    public final C5130d0 f31344v = AbstractC5157r.m8562Q(0);

    /* renamed from: w */
    public long f31345w = -1;

    /* renamed from: y */
    public final C5128c0 f31347y = AbstractC5157r.m8561P(1.0f);

    /* renamed from: z */
    public final C5136g0 f31348z = AbstractC5157r.m8564S(null, C5112U.f20651r);

    public C7592w(AbstractC11205b abstractC11205b, AbstractC11205b abstractC11205b2, InterfaceC1031j interfaceC1031j, int i8, boolean z8) {
        this.f31339q = abstractC11205b;
        this.f31340r = abstractC11205b2;
        this.f31341s = interfaceC1031j;
        this.f31342t = i8;
        this.f31343u = z8;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: a */
    public final void mo13176a(float f8) {
        this.f31347y.m8387g(f8);
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: e */
    public final void mo13177e(AbstractC10549y abstractC10549y) {
        this.f31348z.setValue(abstractC10549y);
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: i */
    public final long mo13178i() {
        AbstractC11205b abstractC11205b = this.f31339q;
        long mo13178i = abstractC11205b != null ? abstractC11205b.mo13178i() : 0L;
        AbstractC11205b abstractC11205b2 = this.f31340r;
        long mo13178i2 = abstractC11205b2 != null ? abstractC11205b2.mo13178i() : 0L;
        boolean z8 = mo13178i != 9205357640488583168L;
        boolean z9 = mo13178i2 != 9205357640488583168L;
        if (z8 && z9) {
            return AbstractC10102f.m16043J(Math.max(C10336f.m16555e(mo13178i), C10336f.m16555e(mo13178i2)), Math.max(C10336f.m16552b(mo13178i), C10336f.m16552b(mo13178i2)));
        }
        return 9205357640488583168L;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: j */
    public final void mo13179j(InterfaceC10742d interfaceC10742d) {
        boolean z8 = this.f31346x;
        C5128c0 c5128c0 = this.f31347y;
        AbstractC11205b abstractC11205b = this.f31340r;
        if (z8) {
            m13193k(interfaceC10742d, abstractC11205b, c5128c0.m8386f());
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f31345w == -1) {
            this.f31345w = uptimeMillis;
        }
        float f8 = (uptimeMillis - this.f31345w) / this.f31342t;
        float m8386f = c5128c0.m8386f() * AbstractC3487a.m6300D(f8, 0.0f, 1.0f);
        float m8386f2 = this.f31343u ? c5128c0.m8386f() - m8386f : c5128c0.m8386f();
        this.f31346x = f8 >= 1.0f;
        m13193k(interfaceC10742d, this.f31339q, m8386f2);
        m13193k(interfaceC10742d, abstractC11205b, m8386f);
        if (this.f31346x) {
            this.f31339q = null;
        } else {
            AbstractC5147m.m8423B(this.f31344v, 1);
        }
    }

    /* renamed from: k */
    public final void m13193k(InterfaceC10742d interfaceC10742d, AbstractC11205b abstractC11205b, float f8) {
        if (abstractC11205b == null || f8 <= 0.0f) {
            return;
        }
        long mo2902c = interfaceC10742d.mo2902c();
        long mo13178i = abstractC11205b.mo13178i();
        long m2129g = (mo13178i == 9205357640488583168L || C10336f.m16556f(mo13178i) || mo2902c == 9205357640488583168L || C10336f.m16556f(mo2902c)) ? mo2902c : AbstractC1022e0.m2129g(mo13178i, this.f31341s.mo2103a(mo13178i, mo2902c));
        C5136g0 c5136g0 = this.f31348z;
        if (mo2902c == 9205357640488583168L || C10336f.m16556f(mo2902c)) {
            abstractC11205b.m18416g(interfaceC10742d, m2129g, f8, (AbstractC10549y) c5136g0.getValue());
            return;
        }
        float f9 = 2;
        float m16555e = (C10336f.m16555e(mo2902c) - C10336f.m16555e(m2129g)) / f9;
        float m16552b = (C10336f.m16552b(mo2902c) - C10336f.m16552b(m2129g)) / f9;
        ((C0307x) interfaceC10742d.mo2890C().f26214n).m713D(m16555e, m16552b, m16555e, m16552b);
        abstractC11205b.m18416g(interfaceC10742d, m2129g, f8, (AbstractC10549y) c5136g0.getValue());
        C0307x c0307x = (C0307x) interfaceC10742d.mo2890C().f26214n;
        float f10 = -m16555e;
        float f11 = -m16552b;
        c0307x.m713D(f10, f11, f10, f11);
    }
}
