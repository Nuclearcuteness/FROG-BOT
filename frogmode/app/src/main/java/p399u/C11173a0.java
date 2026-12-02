package p399u;

import androidx.compose.animation.AbstractC6064b;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p244c1.C6457l;
import p293h7.AbstractC7635F;
import p407v.AbstractC11330D0;
import p407v.C11363c;
import p407v.C11368e0;

/* renamed from: u.a0 */
/* loaded from: classes3.dex */
public final class C11173a0 extends AbstractC11166U {

    /* renamed from: C */
    public boolean f47531C;

    /* renamed from: z */
    public C11368e0 f47533z;

    /* renamed from: A */
    public long f47529A = AbstractC6064b.f24298a;

    /* renamed from: B */
    public long f47530B = AbstractC3489c.m6451c(0, 0, 0, 15);

    /* renamed from: D */
    public final C5136g0 f47532D = AbstractC5157r.m8564S(null, C5112U.f20651r);

    public C11173a0(C11368e0 c11368e0) {
        this.f47533z = c11368e0;
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        AbstractC1007U mo2100d;
        C11169X c11169x;
        long m6430J;
        C11169X c11169x2;
        if (interfaceC0999L.mo1535t()) {
            this.f47530B = j8;
            this.f47531C = true;
            mo2100d = interfaceC0996I.mo2100d(j8);
        } else {
            mo2100d = interfaceC0996I.mo2100d(this.f47531C ? this.f47530B : j8);
        }
        AbstractC1007U abstractC1007U = mo2100d;
        long m6332g = AbstractC3487a.m6332g(abstractC1007U.f3638m, abstractC1007U.f3639n);
        if (interfaceC0999L.mo1535t()) {
            this.f47529A = m6332g;
            m6430J = m6332g;
        } else {
            long j9 = !C6457l.m11147a(this.f47529A, AbstractC6064b.f24298a) ? this.f47529A : m6332g;
            C5136g0 c5136g0 = this.f47532D;
            C11169X c11169x3 = (C11169X) c5136g0.getValue();
            if (c11169x3 != null) {
                C11363c c11363c = c11169x3.f47515a;
                boolean z8 = (C6457l.m11147a(j9, ((C6457l) c11363c.m18567d()).f25998a) || ((Boolean) c11363c.f48221d.getValue()).booleanValue()) ? false : true;
                if (!C6457l.m11147a(j9, ((C6457l) c11363c.f48222e.getValue()).f25998a) || z8) {
                    c11169x3.f47516b = ((C6457l) c11363c.m18567d()).f25998a;
                    c11169x2 = c11169x3;
                    AbstractC7635F.m13243x(m13357m0(), null, null, new C11170Y(c11169x2, j9, this, null), 3);
                } else {
                    c11169x2 = c11169x3;
                }
                c11169x = c11169x2;
            } else {
                c11169x = new C11169X(new C11363c(new C6457l(j9), AbstractC11330D0.f48077h, new C6457l(AbstractC3487a.m6332g(1, 1)), 8), j9);
            }
            c5136g0.setValue(c11169x);
            m6430J = AbstractC3489c.m6430J(j8, ((C6457l) c11169x.f47515a.m18567d()).f25998a);
        }
        int i8 = (int) (m6430J >> 32);
        int i9 = (int) (m6430J & 4294967295L);
        return interfaceC0999L.mo1534l0(i8, i9, C1119A.f3913m, new C11171Z(this, m6332g, i8, i9, interfaceC0999L, abstractC1007U));
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        this.f47529A = AbstractC6064b.f24298a;
        this.f47531C = false;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: s0 */
    public final void mo891s0() {
        this.f47532D.setValue(null);
    }
}
