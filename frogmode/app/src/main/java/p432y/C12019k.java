package p432y;

import p009B0.C0292i;
import p041E6.C0907f;
import p044F0.InterfaceC1041r;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.InterfaceC1394m;
import p062H0.InterfaceC1416x;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p244c1.C6457l;
import p293h7.AbstractC7635F;
import p293h7.EnumC7633E;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10336f;

/* renamed from: y.k */
/* loaded from: classes.dex */
public final class C12019k extends AbstractC7737p implements InterfaceC1416x, InterfaceC1394m {

    /* renamed from: A */
    public final C11959K0 f50734A;

    /* renamed from: B */
    public boolean f50735B;

    /* renamed from: C */
    public InterfaceC11998d f50736C;

    /* renamed from: E */
    public InterfaceC1041r f50738E;

    /* renamed from: F */
    public C10334d f50739F;

    /* renamed from: G */
    public boolean f50740G;

    /* renamed from: I */
    public boolean f50742I;

    /* renamed from: z */
    public EnumC11999d0 f50743z;

    /* renamed from: D */
    public final C0292i f50737D = new C0292i(2);

    /* renamed from: H */
    public long f50741H = 0;

    public C12019k(EnumC11999d0 enumC11999d0, C11959K0 c11959k0, boolean z8, InterfaceC11998d interfaceC11998d) {
        this.f50743z = enumC11999d0;
        this.f50734A = c11959k0;
        this.f50735B = z8;
        this.f50736C = interfaceC11998d;
    }

    /* renamed from: y0 */
    public static final float m19212y0(C12019k c12019k, InterfaceC11998d interfaceC11998d) {
        C10334d c10334d;
        int compare;
        if (C6457l.m11147a(c12019k.f50741H, 0L)) {
            return 0.0f;
        }
        C5707d c5707d = c12019k.f50737D.f952a;
        int i8 = c5707d.f22632o;
        if (i8 > 0) {
            int i9 = i8 - 1;
            Object[] objArr = c5707d.f22630m;
            c10334d = null;
            while (true) {
                C10334d c10334d2 = (C10334d) ((C12010h) objArr[i9]).f50698a.mo15a();
                if (c10334d2 != null) {
                    long m16043J = AbstractC10102f.m16043J(c10334d2.m16543d(), c10334d2.m16542c());
                    long m6335h0 = AbstractC3487a.m6335h0(c12019k.f50741H);
                    int ordinal = c12019k.f50743z.ordinal();
                    if (ordinal == 0) {
                        compare = Float.compare(C10336f.m16552b(m16043J), C10336f.m16552b(m6335h0));
                    } else {
                        if (ordinal != 1) {
                            throw new C0907f();
                        }
                        compare = Float.compare(C10336f.m16555e(m16043J), C10336f.m16555e(m6335h0));
                    }
                    if (compare <= 0) {
                        c10334d = c10334d2;
                    } else if (c10334d == null) {
                        c10334d = c10334d2;
                    }
                }
                i9--;
                if (i9 < 0) {
                    break;
                }
            }
        } else {
            c10334d = null;
        }
        if (c10334d == null) {
            C10334d m19216z0 = c12019k.f50740G ? c12019k.m19216z0() : null;
            if (m19216z0 == null) {
                return 0.0f;
            }
            c10334d = m19216z0;
        }
        long m6335h02 = AbstractC3487a.m6335h0(c12019k.f50741H);
        int ordinal2 = c12019k.f50743z.ordinal();
        if (ordinal2 == 0) {
            float f8 = c10334d.f44138d;
            float f9 = c10334d.f44136b;
            return interfaceC11998d.mo2064a(f9, f8 - f9, C10336f.m16552b(m6335h02));
        }
        if (ordinal2 != 1) {
            throw new C0907f();
        }
        float f10 = c10334d.f44137c;
        float f11 = c10334d.f44135a;
        return interfaceC11998d.mo2064a(f11, f10 - f11, C10336f.m16555e(m6335h02));
    }

    /* renamed from: A0 */
    public final boolean m19213A0(C10334d c10334d, long j8) {
        long m19215C0 = m19215C0(c10334d, j8);
        return Math.abs(C10333c.m16533f(m19215C0)) <= 0.5f && Math.abs(C10333c.m16534g(m19215C0)) <= 0.5f;
    }

    /* renamed from: B0 */
    public final void m19214B0() {
        InterfaceC11998d interfaceC11998d = this.f50736C;
        if (interfaceC11998d == null) {
            interfaceC11998d = (InterfaceC11998d) AbstractC1382g.m3005f(this, AbstractC12007g.f50680a);
        }
        if (this.f50742I) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        AbstractC7635F.m13243x(m13357m0(), null, EnumC7633E.f31446p, new C12016j(this, new C12027m1(interfaceC11998d.mo2065b()), interfaceC11998d, null), 1);
    }

    /* renamed from: C0 */
    public final long m19215C0(C10334d c10334d, long j8) {
        long m6335h0 = AbstractC3487a.m6335h0(j8);
        int ordinal = this.f50743z.ordinal();
        if (ordinal == 0) {
            InterfaceC11998d interfaceC11998d = this.f50736C;
            if (interfaceC11998d == null) {
                interfaceC11998d = (InterfaceC11998d) AbstractC1382g.m3005f(this, AbstractC12007g.f50680a);
            }
            float f8 = c10334d.f44138d;
            float f9 = c10334d.f44136b;
            return AbstractC10102f.m16042I(0.0f, interfaceC11998d.mo2064a(f9, f8 - f9, C10336f.m16552b(m6335h0)));
        }
        if (ordinal != 1) {
            throw new C0907f();
        }
        InterfaceC11998d interfaceC11998d2 = this.f50736C;
        if (interfaceC11998d2 == null) {
            interfaceC11998d2 = (InterfaceC11998d) AbstractC1382g.m3005f(this, AbstractC12007g.f50680a);
        }
        float f10 = c10334d.f44137c;
        float f11 = c10334d.f44135a;
        return AbstractC10102f.m16042I(interfaceC11998d2.mo2064a(f11, f10 - f11, C10336f.m16555e(m6335h0)), 0.0f);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: r */
    public final /* synthetic */ void mo882r(InterfaceC1041r interfaceC1041r) {
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: s */
    public final void mo883s(long j8) {
        int m9029i;
        C10334d m19216z0;
        long j9 = this.f50741H;
        this.f50741H = j8;
        int ordinal = this.f50743z.ordinal();
        if (ordinal == 0) {
            m9029i = AbstractC5444k.m9029i((int) (j8 & 4294967295L), (int) (4294967295L & j9));
        } else {
            if (ordinal != 1) {
                throw new C0907f();
            }
            m9029i = AbstractC5444k.m9029i((int) (j8 >> 32), (int) (j9 >> 32));
        }
        if (m9029i < 0 && (m19216z0 = m19216z0()) != null) {
            C10334d c10334d = this.f50739F;
            if (c10334d == null) {
                c10334d = m19216z0;
            }
            if (!this.f50742I && !this.f50740G && m19213A0(c10334d, j9) && !m19213A0(m19216z0, j8)) {
                this.f50740G = true;
                m19214B0();
            }
            this.f50739F = m19216z0;
        }
    }

    /* renamed from: z0 */
    public final C10334d m19216z0() {
        if (this.f31637y) {
            AbstractC1383g0 m3015p = AbstractC1382g.m3015p(this);
            InterfaceC1041r interfaceC1041r = this.f50738E;
            if (interfaceC1041r != null) {
                if (!interfaceC1041r.mo2095u()) {
                    interfaceC1041r = null;
                }
                if (interfaceC1041r != null) {
                    return m3015p.mo2082A(interfaceC1041r, false);
                }
            }
        }
        return null;
    }
}
