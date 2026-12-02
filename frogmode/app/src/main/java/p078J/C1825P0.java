package p078J;

import p044F0.InterfaceC1041r;
import p137Q0.C3613I;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p350o0.C10334d;

/* renamed from: J.P0 */
/* loaded from: classes3.dex */
public final class C1825P0 {

    /* renamed from: a */
    public final C3613I f6542a;

    /* renamed from: b */
    public InterfaceC1041r f6543b = null;

    /* renamed from: c */
    public InterfaceC1041r f6544c;

    public C1825P0(C3613I c3613i, InterfaceC1041r interfaceC1041r) {
        this.f6542a = c3613i;
        this.f6544c = interfaceC1041r;
    }

    /* renamed from: a */
    public final long m3873a(long j8) {
        C10334d c10334d;
        InterfaceC1041r interfaceC1041r = this.f6543b;
        C10334d c10334d2 = C10334d.f44134e;
        if (interfaceC1041r != null) {
            if (interfaceC1041r.mo2095u()) {
                InterfaceC1041r interfaceC1041r2 = this.f6544c;
                c10334d = interfaceC1041r2 != null ? interfaceC1041r2.mo2082A(interfaceC1041r, true) : null;
            } else {
                c10334d = c10334d2;
            }
            if (c10334d != null) {
                c10334d2 = c10334d;
            }
        }
        float m16533f = C10333c.m16533f(j8);
        float f8 = c10334d2.f44135a;
        if (m16533f >= f8) {
            float m16533f2 = C10333c.m16533f(j8);
            f8 = c10334d2.f44137c;
            if (m16533f2 <= f8) {
                f8 = C10333c.m16533f(j8);
            }
        }
        float m16534g = C10333c.m16534g(j8);
        float f9 = c10334d2.f44136b;
        if (m16534g >= f9) {
            float m16534g2 = C10333c.m16534g(j8);
            f9 = c10334d2.f44138d;
            if (m16534g2 <= f9) {
                f9 = C10333c.m16534g(j8);
            }
        }
        return AbstractC10102f.m16042I(f8, f9);
    }

    /* renamed from: b */
    public final int m3874b(long j8, boolean z8) {
        if (z8) {
            j8 = m3873a(j8);
        }
        return this.f6542a.f13106b.m6758e(m3876d(j8));
    }

    /* renamed from: c */
    public final boolean m3875c(long j8) {
        long m3876d = m3876d(m3873a(j8));
        float m16534g = C10333c.m16534g(m3876d);
        C3613I c3613i = this.f6542a;
        int m6756c = c3613i.f13106b.m6756c(m16534g);
        return C10333c.m16533f(m3876d) >= c3613i.m6704g(m6756c) && C10333c.m16533f(m3876d) <= c3613i.m6705h(m6756c);
    }

    /* renamed from: d */
    public final long m3876d(long j8) {
        InterfaceC1041r interfaceC1041r;
        InterfaceC1041r interfaceC1041r2 = this.f6543b;
        if (interfaceC1041r2 == null) {
            return j8;
        }
        if (!interfaceC1041r2.mo2095u()) {
            interfaceC1041r2 = null;
        }
        if (interfaceC1041r2 == null || (interfaceC1041r = this.f6544c) == null) {
            return j8;
        }
        InterfaceC1041r interfaceC1041r3 = interfaceC1041r.mo2095u() ? interfaceC1041r : null;
        return interfaceC1041r3 == null ? j8 : interfaceC1041r2.mo2083B(interfaceC1041r3, j8);
    }

    /* renamed from: e */
    public final long m3877e(long j8) {
        InterfaceC1041r interfaceC1041r;
        InterfaceC1041r interfaceC1041r2 = this.f6543b;
        if (interfaceC1041r2 == null) {
            return j8;
        }
        if (!interfaceC1041r2.mo2095u()) {
            interfaceC1041r2 = null;
        }
        if (interfaceC1041r2 == null || (interfaceC1041r = this.f6544c) == null) {
            return j8;
        }
        InterfaceC1041r interfaceC1041r3 = interfaceC1041r.mo2095u() ? interfaceC1041r : null;
        return interfaceC1041r3 == null ? j8 : interfaceC1041r3.mo2083B(interfaceC1041r2, j8);
    }
}
