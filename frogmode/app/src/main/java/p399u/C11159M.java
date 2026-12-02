package p399u;

import androidx.compose.animation.AbstractC6064b;
import p004A3.C0139m;
import p008B.C0233h0;
import p008B.C0247o0;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p244c1.C6454i;
import p244c1.C6457l;
import p244c1.EnumC6458m;
import p295i0.C7723b;
import p295i0.InterfaceC7725d;
import p359p0.C10529f0;
import p407v.C11386n0;
import p407v.C11388o0;
import p407v.C11400u0;

/* renamed from: u.M */
/* loaded from: classes.dex */
public final class C11159M extends AbstractC11166U {

    /* renamed from: A */
    public C11388o0 f47488A;

    /* renamed from: B */
    public C11388o0 f47489B;

    /* renamed from: C */
    public C11388o0 f47490C;

    /* renamed from: D */
    public C11160N f47491D;

    /* renamed from: E */
    public C11161O f47492E;

    /* renamed from: F */
    public InterfaceC5040a f47493F;

    /* renamed from: G */
    public C11150D f47494G;

    /* renamed from: H */
    public long f47495H = AbstractC6064b.f24298a;

    /* renamed from: I */
    public InterfaceC7725d f47496I;

    /* renamed from: J */
    public final C11158L f47497J;

    /* renamed from: K */
    public final C11158L f47498K;

    /* renamed from: z */
    public C11400u0 f47499z;

    public C11159M(C11400u0 c11400u0, C11388o0 c11388o0, C11388o0 c11388o02, C11388o0 c11388o03, C11160N c11160n, C11161O c11161o, InterfaceC5040a interfaceC5040a, C11150D c11150d) {
        this.f47499z = c11400u0;
        this.f47488A = c11388o0;
        this.f47489B = c11388o02;
        this.f47490C = c11388o03;
        this.f47491D = c11160n;
        this.f47492E = c11161o;
        this.f47493F = interfaceC5040a;
        this.f47494G = c11150d;
        AbstractC3489c.m6451c(0, 0, 0, 15);
        this.f47497J = new C11158L(this, 0);
        this.f47498K = new C11158L(this, 1);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        C10529f0 c10529f0;
        char c6;
        long j9;
        if (this.f47499z.f48374a.mo5284c() == this.f47499z.f48377d.getValue()) {
            this.f47496I = null;
        } else if (this.f47496I == null) {
            InterfaceC7725d m18404y0 = m18404y0();
            if (m18404y0 == null) {
                m18404y0 = C7723b.f31599m;
            }
            this.f47496I = m18404y0;
        }
        boolean mo1535t = interfaceC0999L.mo1535t();
        C1119A c1119a = C1119A.f3913m;
        if (mo1535t) {
            AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
            long m6332g = AbstractC3487a.m6332g(mo2100d.f3638m, mo2100d.f3639n);
            this.f47495H = m6332g;
            return interfaceC0999L.mo1534l0((int) (m6332g >> 32), (int) (4294967295L & m6332g), c1119a, new C0233h0(mo2100d, 3));
        }
        if (!((Boolean) this.f47493F.mo15a()).booleanValue()) {
            AbstractC1007U mo2100d2 = interfaceC0996I.mo2100d(j8);
            return interfaceC0999L.mo1534l0(mo2100d2.f3638m, mo2100d2.f3639n, c1119a, new C0233h0(mo2100d2, 4));
        }
        C11150D c11150d = this.f47494G;
        C11388o0 c11388o0 = c11150d.f47460a;
        C11160N c11160n = c11150d.f47463d;
        C11161O c11161o = c11150d.f47464e;
        C11386n0 m18614a = c11388o0 != null ? c11388o0.m18614a(new C11151E(c11160n, c11161o, 0), new C11151E(c11160n, c11161o, 1)) : null;
        C11388o0 c11388o02 = c11150d.f47461b;
        C11386n0 m18614a2 = c11388o02 != null ? c11388o02.m18614a(new C11152F(c11160n, c11161o, 0), new C11152F(c11160n, c11161o, 1)) : null;
        if (c11150d.f47462c.f48374a.mo5284c() == EnumC11149C.f47456m) {
            C11167V c11167v = c11160n.f47501a.f47571d;
            if (c11167v != null) {
                c10529f0 = new C10529f0(c11167v.f47513b);
            } else {
                C11167V c11167v2 = c11161o.f47504a.f47571d;
                if (c11167v2 != null) {
                    c10529f0 = new C10529f0(c11167v2.f47513b);
                }
                c10529f0 = null;
            }
        } else {
            C11167V c11167v3 = c11161o.f47504a.f47571d;
            if (c11167v3 != null) {
                c10529f0 = new C10529f0(c11167v3.f47513b);
            } else {
                C11167V c11167v4 = c11160n.f47501a.f47571d;
                if (c11167v4 != null) {
                    c10529f0 = new C10529f0(c11167v4.f47513b);
                }
                c10529f0 = null;
            }
        }
        C11388o0 c11388o03 = c11150d.f47465f;
        C0247o0 c0247o0 = new C0247o0(m18614a, m18614a2, c11388o03 != null ? c11388o03.m18614a(C11176c.f47539s, new C0139m(c10529f0, c11160n, c11161o, 11)) : null, 7);
        AbstractC1007U mo2100d3 = interfaceC0996I.mo2100d(j8);
        long m6332g2 = AbstractC3487a.m6332g(mo2100d3.f3638m, mo2100d3.f3639n);
        long j10 = !C6457l.m11147a(this.f47495H, AbstractC6064b.f24298a) ? this.f47495H : m6332g2;
        C11388o0 c11388o04 = this.f47488A;
        C11386n0 m18614a3 = c11388o04 != null ? c11388o04.m18614a(this.f47497J, new C11157K(this, j10, 0)) : null;
        if (m18614a3 != null) {
            m6332g2 = ((C6457l) m18614a3.getValue()).f25998a;
        }
        long m6430J = AbstractC3489c.m6430J(j8, m6332g2);
        C11388o0 c11388o05 = this.f47489B;
        long j11 = c11388o05 != null ? ((C6454i) c11388o05.m18614a(C11176c.f47543w, new C11157K(this, j10, 1)).getValue()).f25992a : 0L;
        C11388o0 c11388o06 = this.f47490C;
        if (c11388o06 != null) {
            c6 = ' ';
            j9 = ((C6454i) c11388o06.m18614a(this.f47498K, new C11157K(this, j10, 2)).getValue()).f25992a;
        } else {
            c6 = ' ';
            j9 = 0;
        }
        InterfaceC7725d interfaceC7725d = this.f47496I;
        return interfaceC0999L.mo1534l0((int) (m6430J >> c6), (int) (m6430J & 4294967295L), c1119a, new C11156J(mo2100d3, C6454i.m11110d(interfaceC7725d != null ? interfaceC7725d.mo13355a(j10, m6430J, EnumC6458m.f25999m) : 0L, j9), j11, c0247o0));
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        this.f47495H = AbstractC6064b.f24298a;
    }

    /* renamed from: y0 */
    public final InterfaceC7725d m18404y0() {
        if (this.f47499z.m18630f().mo18413b(EnumC11149C.f47456m, EnumC11149C.f47457n)) {
            C11147A c11147a = this.f47491D.f47501a.f47570c;
            if (c11147a != null) {
                return c11147a.f47449a;
            }
            C11147A c11147a2 = this.f47492E.f47504a.f47570c;
            if (c11147a2 != null) {
                return c11147a2.f47449a;
            }
            return null;
        }
        C11147A c11147a3 = this.f47492E.f47504a.f47570c;
        if (c11147a3 != null) {
            return c11147a3.f47449a;
        }
        C11147A c11147a4 = this.f47491D.f47501a.f47570c;
        if (c11147a4 != null) {
            return c11147a4.f47449a;
        }
        return null;
    }
}
