package p411v3;

import p003A2.C0039H;
import p038E3.C0767b;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p244c1.AbstractC6453h;
import p262e2.C6939f;
import p271f3.AbstractC7166j;
import p279g2.AbstractC7434f;
import p279g2.InterfaceC7416S;
import p403u3.C11272S;

/* renamed from: v3.K */
/* loaded from: classes3.dex */
public abstract class AbstractC11475K extends AbstractC7434f {

    /* renamed from: E */
    public long f48728E;

    /* renamed from: F */
    public InterfaceC11489Z f48729F;

    /* renamed from: G */
    public C11520p f48730G;

    /* renamed from: H */
    public boolean f48731H;

    /* renamed from: I */
    public C4711s f48732I;

    /* renamed from: J */
    public C4711s f48733J;

    /* renamed from: K */
    public final C0767b f48734K;

    /* renamed from: L */
    public final InterfaceC11494c f48735L;

    /* renamed from: M */
    public final C6939f f48736M;

    /* renamed from: N */
    public boolean f48737N;

    /* renamed from: O */
    public boolean f48738O;

    /* renamed from: P */
    public boolean f48739P;

    public AbstractC11475K(int i8, C0767b c0767b, InterfaceC11494c interfaceC11494c) {
        super(i8);
        this.f48734K = c0767b;
        this.f48735L = interfaceC11494c;
        this.f48736M = new C6939f(0);
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: B */
    public final InterfaceC7416S mo5911B() {
        return this.f48734K;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: I */
    public final void mo2581I(boolean z8, boolean z9) {
        this.f48734K.m1753a0(this.f30582n, 0L);
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: L */
    public final void mo2585L() {
        C11520p c11520p = this.f48730G;
        if (c11520p != null) {
            c11520p.m18800i();
        }
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: M */
    public final void mo2586M() {
        this.f48737N = true;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: N */
    public final void mo2587N() {
        this.f48737N = false;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: O */
    public final void mo1088O(C4711s[] c4711sArr, long j8, long j9, C0039H c0039h) {
        this.f48728E = j8;
    }

    /* renamed from: R */
    public final boolean m18725R() {
        if (this.f48729F != null) {
            return true;
        }
        if (this.f48733J == null) {
            if (this.f48730G != null && AbstractC6453h.m11102v(this.f48732I.f18564n) == 1) {
                C11520p c11520p = this.f48730G;
                c11520p.m18798g(false);
                C4711s c4711s = c11520p.f49056j;
                if (c4711s != null) {
                    this.f48733J = mo18729X(c4711s);
                }
                return false;
            }
            this.f48733J = mo18729X(this.f48732I);
        }
        InterfaceC11489Z mo10092c = this.f48735L.mo10092c(this.f48733J);
        if (mo10092c != null) {
            this.f48729F = mo10092c;
            return true;
        }
        return false;
    }

    /* renamed from: S */
    public abstract boolean mo18722S();

    /* renamed from: T */
    public abstract void mo18723T(C4711s c4711s);

    /* renamed from: Y */
    public final boolean m18730Y(C6939f c6939f) {
        C11272S c11272s = this.f30583o;
        c11272s.m18497B();
        int m12930Q = m12930Q(c11272s, c6939f, 0);
        if (m12930Q == -5) {
            throw new IllegalStateException("Format changes are not supported.");
        }
        if (m12930Q != -4) {
            return false;
        }
        c6939f.m12237i();
        if (c6939f.m9532d(4)) {
            return true;
        }
        this.f48734K.m1753a0(this.f30582n, c6939f.f27788s);
        return true;
    }

    /* renamed from: Z */
    public final boolean m18731Z() {
        C4711s c4711s = this.f48732I;
        if (c4711s == null || this.f48738O) {
            if (c4711s == null) {
                C11272S c11272s = this.f30583o;
                c11272s.m18497B();
                if (m12930Q(c11272s, this.f48736M, 2) == -5) {
                    C4711s c4711s2 = (C4711s) c11272s.f47927o;
                    c4711s2.getClass();
                    C4711s mo18728W = mo18728W(c4711s2);
                    this.f48732I = mo18728W;
                    mo18727V(mo18728W);
                    this.f48738O = this.f48735L.mo10091b(3, this.f48732I);
                }
                return false;
            }
            if (this.f48738O) {
                if (AbstractC6453h.m11102v(this.f48732I.f18564n) != 2 || m18725R()) {
                    mo18723T(this.f48732I);
                    this.f48738O = false;
                }
                return false;
            }
        }
        return true;
    }

    /* renamed from: a0 */
    public abstract boolean mo18724a0(C6939f c6939f);

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: e */
    public final boolean mo1094e() {
        return true;
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: f */
    public final boolean mo1095f() {
        return this.f48731H;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: h */
    public final void mo1096h(long j8, long j9) {
        boolean z8;
        boolean mo18722S;
        boolean z9;
        try {
            if (this.f48737N && !this.f48731H && m18731Z()) {
                if (this.f48730G != null) {
                    do {
                        mo18722S = m18725R() ? mo18722S() : false;
                        C11520p c11520p = this.f48730G;
                        C6939f c6939f = this.f48736M;
                        if (c11520p.m18797f(c6939f) && m18730Y(c6939f)) {
                            if (!mo18724a0(c6939f)) {
                                mo18726U(c6939f);
                                this.f48730G.m18799h(c6939f);
                            }
                            z9 = true;
                        }
                        z9 = false;
                    } while (mo18722S | z9);
                    return;
                }
                if (m18725R()) {
                    do {
                        C6939f mo18703f = this.f48729F.mo18703f();
                        if (mo18703f != null) {
                            if (!this.f48739P) {
                                if (m18730Y(mo18703f)) {
                                    if (mo18724a0(mo18703f)) {
                                        z8 = true;
                                    } else {
                                        this.f48739P = true;
                                    }
                                }
                            }
                            boolean m9532d = mo18703f.m9532d(4);
                            if (this.f48729F.mo18698a()) {
                                this.f48739P = false;
                                this.f48731H = m9532d;
                                z8 = !m9532d;
                            }
                        }
                        z8 = false;
                    } while (z8);
                }
            }
        } catch (C11478N e3) {
            this.f48737N = false;
            this.f48735L.mo10100i(e3);
        }
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: j */
    public final int mo1097j(C4711s c4711s) {
        return AbstractC7166j.m12515i(AbstractC4668T.m7734i(c4711s.f18564n) == this.f30582n ? 4 : 0, 0, 0, 0);
    }

    /* renamed from: U */
    public void mo18726U(C6939f c6939f) {
    }

    /* renamed from: V */
    public void mo18727V(C4711s c4711s) {
    }

    /* renamed from: W */
    public C4711s mo18728W(C4711s c4711s) {
        return c4711s;
    }

    /* renamed from: X */
    public C4711s mo18729X(C4711s c4711s) {
        return c4711s;
    }
}
