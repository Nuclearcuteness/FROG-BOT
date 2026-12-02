package p008B;

import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3489c;
import p244c1.C6446a;
import p244c1.C6450e;
import p295i0.AbstractC7737p;

/* renamed from: B.A0 */
/* loaded from: classes.dex */
public final class C0182A0 extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: A */
    public float f643A;

    /* renamed from: B */
    public float f644B;

    /* renamed from: C */
    public float f645C;

    /* renamed from: D */
    public boolean f646D;

    /* renamed from: z */
    public float f647z;

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        long m476y0 = m476y0(abstractC1364U);
        return C6446a.m11059f(m476y0) ? C6446a.m11061h(m476y0) : AbstractC3489c.m6433M(interfaceC0996I.mo2097O(i8), m476y0);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        long m476y0 = m476y0(abstractC1364U);
        return C6446a.m11058e(m476y0) ? C6446a.m11060g(m476y0) : AbstractC3489c.m6432L(interfaceC0996I.mo2101e(i8), m476y0);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        long m476y0 = m476y0(abstractC1364U);
        return C6446a.m11058e(m476y0) ? C6446a.m11060g(m476y0) : AbstractC3489c.m6432L(interfaceC0996I.mo2099W(i8), m476y0);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        int m11063j;
        int m11061h;
        int m11062i;
        int m11060g;
        long m6449b;
        long m476y0 = m476y0(interfaceC0999L);
        if (this.f646D) {
            m6449b = AbstractC3489c.m6431K(j8, m476y0);
        } else {
            if (C6450e.m11067b(this.f647z, Float.NaN)) {
                m11063j = C6446a.m11063j(j8);
                int m11061h2 = C6446a.m11061h(m476y0);
                if (m11063j > m11061h2) {
                    m11063j = m11061h2;
                }
            } else {
                m11063j = C6446a.m11063j(m476y0);
            }
            if (C6450e.m11067b(this.f644B, Float.NaN)) {
                m11061h = C6446a.m11061h(j8);
                int m11063j2 = C6446a.m11063j(m476y0);
                if (m11061h < m11063j2) {
                    m11061h = m11063j2;
                }
            } else {
                m11061h = C6446a.m11061h(m476y0);
            }
            if (C6450e.m11067b(this.f643A, Float.NaN)) {
                m11062i = C6446a.m11062i(j8);
                int m11060g2 = C6446a.m11060g(m476y0);
                if (m11062i > m11060g2) {
                    m11062i = m11060g2;
                }
            } else {
                m11062i = C6446a.m11062i(m476y0);
            }
            if (C6450e.m11067b(this.f645C, Float.NaN)) {
                m11060g = C6446a.m11060g(j8);
                int m11062i2 = C6446a.m11062i(m476y0);
                if (m11060g < m11062i2) {
                    m11060g = m11062i2;
                }
            } else {
                m11060g = C6446a.m11060g(m476y0);
            }
            m6449b = AbstractC3489c.m6449b(m11063j, m11061h, m11062i, m11060g);
        }
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(m6449b);
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0242m(mo2100d, 2));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        long m476y0 = m476y0(abstractC1364U);
        return C6446a.m11059f(m476y0) ? C6446a.m11061h(m476y0) : AbstractC3489c.m6433M(interfaceC0996I.mo2098U(i8), m476y0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r5 != Integer.MAX_VALUE) goto L24;
     */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m476y0(InterfaceC1038o interfaceC1038o) {
        int i8;
        int i9;
        int i10;
        int i11 = 0;
        if (C6450e.m11067b(this.f644B, Float.NaN)) {
            i8 = Integer.MAX_VALUE;
        } else {
            i8 = interfaceC1038o.mo611N(this.f644B);
            if (i8 < 0) {
                i8 = 0;
            }
        }
        if (C6450e.m11067b(this.f645C, Float.NaN)) {
            i9 = Integer.MAX_VALUE;
        } else {
            i9 = interfaceC1038o.mo611N(this.f645C);
            if (i9 < 0) {
                i9 = 0;
            }
        }
        if (!C6450e.m11067b(this.f647z, Float.NaN)) {
            i10 = interfaceC1038o.mo611N(this.f647z);
            if (i10 > i8) {
                i10 = i8;
            }
            if (i10 < 0) {
                i10 = 0;
            }
        }
        i10 = 0;
        if (!C6450e.m11067b(this.f643A, Float.NaN)) {
            int mo611N = interfaceC1038o.mo611N(this.f643A);
            if (mo611N > i9) {
                mo611N = i9;
            }
            if (mo611N < 0) {
                mo611N = 0;
            }
            if (mo611N != Integer.MAX_VALUE) {
                i11 = mo611N;
            }
        }
        return AbstractC3489c.m6449b(i10, i8, i11, i9);
    }
}
