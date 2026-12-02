package p062H0;

import java.util.LinkedHashMap;
import p001A0.C0020b;
import p004A3.C0143q;
import p044F0.AbstractC1022e0;
import p044F0.C0995H;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1148q;
import p070I0.AbstractC1577W;
import p070I0.C1660z;
import p085J7.AbstractC1957d;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p222a.AbstractC5852a;
import p244c1.C6454i;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p295i0.AbstractC7737p;
import p300i5.AbstractC7972S3;
import p333m0.AbstractC10102f;
import p350o0.C10332b;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10336f;
import p359p0.AbstractC10503K;
import p359p0.AbstractC10513V;
import p359p0.C10506N;
import p359p0.C10516Y;
import p359p0.C10529f0;
import p359p0.C10533i;
import p359p0.InterfaceC10545u;
import p385s0.C10849c;

/* renamed from: H0.g0 */
/* loaded from: classes.dex */
public abstract class AbstractC1383g0 extends AbstractC1364U implements InterfaceC0996I, InterfaceC1041r, InterfaceC1397n0 {

    /* renamed from: R */
    public static final C10516Y f4852R;

    /* renamed from: S */
    public static final C1414w f4853S;

    /* renamed from: T */
    public static final float[] f4854T;

    /* renamed from: U */
    public static final C1378e f4855U;

    /* renamed from: V */
    public static final C1378e f4856V;

    /* renamed from: A */
    public boolean f4857A;

    /* renamed from: B */
    public boolean f4858B;

    /* renamed from: C */
    public InterfaceC5042c f4859C;

    /* renamed from: D */
    public InterfaceC6447b f4860D;

    /* renamed from: E */
    public EnumC6458m f4861E;

    /* renamed from: G */
    public InterfaceC0998K f4863G;

    /* renamed from: H */
    public LinkedHashMap f4864H;

    /* renamed from: J */
    public float f4866J;

    /* renamed from: K */
    public C10332b f4867K;

    /* renamed from: L */
    public C1414w f4868L;

    /* renamed from: O */
    public boolean f4871O;

    /* renamed from: P */
    public InterfaceC1393l0 f4872P;

    /* renamed from: Q */
    public C10849c f4873Q;

    /* renamed from: x */
    public final C1351G f4874x;

    /* renamed from: y */
    public AbstractC1383g0 f4875y;

    /* renamed from: z */
    public AbstractC1383g0 f4876z;

    /* renamed from: F */
    public float f4862F = 0.8f;

    /* renamed from: I */
    public long f4865I = 0;

    /* renamed from: M */
    public final C0143q f4869M = new C0143q(5, this);

    /* renamed from: N */
    public final C0020b f4870N = new C0020b(11, this);

    static {
        C10516Y c10516y = new C10516Y();
        c10516y.f44645n = 1.0f;
        c10516y.f44646o = 1.0f;
        c10516y.f44647p = 1.0f;
        long j8 = AbstractC10503K.f44614a;
        c10516y.f44651t = j8;
        c10516y.f44652u = j8;
        c10516y.f44656y = 8.0f;
        c10516y.f44657z = C10529f0.f44683b;
        c10516y.f44636A = AbstractC10513V.f44630a;
        c10516y.f44638C = 0;
        c10516y.f44639D = 9205357640488583168L;
        c10516y.f44640E = AbstractC3487a.m6328e();
        c10516y.f44641F = EnumC6458m.f25999m;
        f4852R = c10516y;
        f4853S = new C1414w();
        f4854T = C10506N.m16871a();
        f4855U = new C1378e(1);
        f4856V = new C1378e(2);
    }

    public AbstractC1383g0(C1351G c1351g) {
        this.f4874x = c1351g;
        this.f4860D = c1351g.f4646E;
        this.f4861E = c1351g.f4647F;
    }

    /* renamed from: b1 */
    public static AbstractC1383g0 m3021b1(InterfaceC1041r interfaceC1041r) {
        AbstractC1383g0 abstractC1383g0;
        C0995H c0995h = interfaceC1041r instanceof C0995H ? (C0995H) interfaceC1041r : null;
        if (c0995h != null && (abstractC1383g0 = c0995h.f3629m.f4776x) != null) {
            return abstractC1383g0;
        }
        AbstractC5444k.m9026f(interfaceC1041r, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (AbstractC1383g0) interfaceC1041r;
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: A */
    public final C10334d mo2082A(InterfaceC1041r interfaceC1041r, boolean z8) {
        if (!mo2825K0().f31637y) {
            AbstractC5779a.m9577U("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!interfaceC1041r.mo2095u()) {
            AbstractC5779a.m9577U("LayoutCoordinates " + interfaceC1041r + " is not attached!");
            throw null;
        }
        AbstractC1383g0 m3021b1 = m3021b1(interfaceC1041r);
        m3021b1.m3038T0();
        AbstractC1383g0 m3027G0 = m3027G0(m3021b1);
        C10332b c10332b = this.f4867K;
        if (c10332b == null) {
            c10332b = new C10332b();
            c10332b.f44129a = 0.0f;
            c10332b.f44130b = 0.0f;
            c10332b.f44131c = 0.0f;
            c10332b.f44132d = 0.0f;
            this.f4867K = c10332b;
        }
        c10332b.f44129a = 0.0f;
        c10332b.f44130b = 0.0f;
        c10332b.f44131c = (int) (interfaceC1041r.mo2084K() >> 32);
        c10332b.f44132d = (int) (interfaceC1041r.mo2084K() & 4294967295L);
        while (m3021b1 != m3027G0) {
            m3021b1.m3042Y0(c10332b, z8, false);
            if (c10332b.m16527b()) {
                return C10334d.f44134e;
            }
            m3021b1 = m3021b1.f4876z;
            AbstractC5444k.m9025e(m3021b1);
        }
        m3050y0(m3027G0, c10332b, z8);
        return new C10334d(c10332b.f44129a, c10332b.f44130b, c10332b.f44131c, c10332b.f44132d);
    }

    /* renamed from: A0 */
    public final long m3022A0(long j8) {
        return AbstractC10102f.m16043J(Math.max(0.0f, (C10336f.m16555e(j8) - mo2117a0()) / 2.0f), Math.max(0.0f, (C10336f.m16552b(j8) - mo2116Z()) / 2.0f));
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: B */
    public final long mo2083B(InterfaceC1041r interfaceC1041r, long j8) {
        return m3037S0(interfaceC1041r, j8);
    }

    /* renamed from: B0 */
    public final float m3023B0(long j8, long j9) {
        if (mo2117a0() >= C10336f.m16555e(j9) && mo2116Z() >= C10336f.m16552b(j9)) {
            return Float.POSITIVE_INFINITY;
        }
        long m3022A0 = m3022A0(j9);
        float m16555e = C10336f.m16555e(m3022A0);
        float m16552b = C10336f.m16552b(m3022A0);
        float m16533f = C10333c.m16533f(j8);
        float max = Math.max(0.0f, m16533f < 0.0f ? -m16533f : m16533f - mo2117a0());
        float m16534g = C10333c.m16534g(j8);
        long m16042I = AbstractC10102f.m16042I(max, Math.max(0.0f, m16534g < 0.0f ? -m16534g : m16534g - mo2116Z()));
        if ((m16555e > 0.0f || m16552b > 0.0f) && C10333c.m16533f(m16042I) <= m16555e && C10333c.m16534g(m16042I) <= m16552b) {
            return C10333c.m16532e(m16042I);
        }
        return Float.POSITIVE_INFINITY;
    }

    /* renamed from: C0 */
    public final void m3024C0(InterfaceC10545u interfaceC10545u, C10849c c10849c) {
        InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
        if (interfaceC1393l0 != null) {
            interfaceC1393l0.mo3078f(interfaceC10545u, c10849c);
            return;
        }
        long j8 = this.f4865I;
        float f8 = (int) (j8 >> 32);
        float f9 = (int) (j8 & 4294967295L);
        interfaceC10545u.mo17008j(f8, f9);
        m3026E0(interfaceC10545u, c10849c);
        interfaceC10545u.mo17008j(-f8, -f9);
    }

    /* renamed from: D0 */
    public final void m3025D0(InterfaceC10545u interfaceC10545u, C10533i c10533i) {
        long j8 = this.f3640o;
        interfaceC10545u.mo17004f(new C10334d(0.5f, 0.5f, ((int) (j8 >> 32)) - 0.5f, ((int) (j8 & 4294967295L)) - 0.5f), c10533i);
    }

    /* renamed from: E0 */
    public final void m3026E0(InterfaceC10545u interfaceC10545u, C10849c c10849c) {
        InterfaceC10545u interfaceC10545u2;
        C10849c c10849c2;
        AbstractC7737p m3030L0 = m3030L0(4);
        if (m3030L0 == null) {
            mo2826W0(interfaceC10545u, c10849c);
            return;
        }
        C1351G c1351g = this.f4874x;
        c1351g.getClass();
        C1353I sharedDrawScope = ((C1660z) AbstractC1354J.m2908a(c1351g)).getSharedDrawScope();
        long m6335h0 = AbstractC3487a.m6335h0(this.f3640o);
        sharedDrawScope.getClass();
        C5707d c5707d = null;
        while (m3030L0 != null) {
            if (m3030L0 instanceof InterfaceC1400p) {
                interfaceC10545u2 = interfaceC10545u;
                c10849c2 = c10849c;
                sharedDrawScope.m2903d(interfaceC10545u2, m6335h0, this, (InterfaceC1400p) m3030L0, c10849c2);
            } else {
                interfaceC10545u2 = interfaceC10545u;
                c10849c2 = c10849c;
                if ((m3030L0.f31627o & 4) != 0 && (m3030L0 instanceof AbstractC1398o)) {
                    int i8 = 0;
                    for (AbstractC7737p abstractC7737p = ((AbstractC1398o) m3030L0).f4900A; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
                        if ((abstractC7737p.f31627o & 4) != 0) {
                            i8++;
                            if (i8 == 1) {
                                m3030L0 = abstractC7737p;
                            } else {
                                if (c5707d == null) {
                                    c5707d = new C5707d(new AbstractC7737p[16]);
                                }
                                if (m3030L0 != null) {
                                    c5707d.m9502b(m3030L0);
                                    m3030L0 = null;
                                }
                                c5707d.m9502b(abstractC7737p);
                            }
                        }
                    }
                    if (i8 == 1) {
                        interfaceC10545u = interfaceC10545u2;
                        c10849c = c10849c2;
                    }
                }
            }
            m3030L0 = AbstractC1382g.m3003d(c5707d);
            interfaceC10545u = interfaceC10545u2;
            c10849c = c10849c2;
        }
    }

    /* renamed from: F0 */
    public abstract void mo2823F0();

    /* renamed from: G0 */
    public final AbstractC1383g0 m3027G0(AbstractC1383g0 abstractC1383g0) {
        C1351G c1351g = abstractC1383g0.f4874x;
        C1351G c1351g2 = this.f4874x;
        if (c1351g == c1351g2) {
            AbstractC7737p mo2825K0 = abstractC1383g0.mo2825K0();
            AbstractC7737p abstractC7737p = mo2825K0().f31625m;
            if (!abstractC7737p.f31637y) {
                AbstractC5779a.m9577U("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (AbstractC7737p abstractC7737p2 = abstractC7737p.f31629q; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31629q) {
                if ((abstractC7737p2.f31627o & 2) != 0 && abstractC7737p2 == mo2825K0) {
                    return abstractC1383g0;
                }
            }
            return this;
        }
        while (c1351g.f4675x > c1351g2.f4675x) {
            c1351g = c1351g.m2879s();
            AbstractC5444k.m9025e(c1351g);
        }
        C1351G c1351g3 = c1351g2;
        while (c1351g3.f4675x > c1351g.f4675x) {
            c1351g3 = c1351g3.m2879s();
            AbstractC5444k.m9025e(c1351g3);
        }
        while (c1351g != c1351g3) {
            c1351g = c1351g.m2879s();
            c1351g3 = c1351g3.m2879s();
            if (c1351g == null || c1351g3 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (c1351g3 != c1351g2) {
            if (c1351g != abstractC1383g0.f4874x) {
                return (C1410u) c1351g.f4651J.f4808c;
            }
            return abstractC1383g0;
        }
        return this;
    }

    /* renamed from: H0 */
    public final long m3028H0(long j8) {
        long j9 = this.f4865I;
        long m16042I = AbstractC10102f.m16042I(C10333c.m16533f(j8) - ((int) (j9 >> 32)), C10333c.m16534g(j8) - ((int) (j9 & 4294967295L)));
        InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
        return interfaceC1393l0 != null ? interfaceC1393l0.mo3074b(m16042I, true) : m16042I;
    }

    /* renamed from: I0 */
    public abstract AbstractC1365V mo2824I0();

    /* renamed from: J0 */
    public final long m3029J0() {
        return this.f4860D.mo612T(this.f4874x.f4648G.mo2836g());
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: K */
    public final long mo2084K() {
        return this.f3640o;
    }

    /* renamed from: K0 */
    public abstract AbstractC7737p mo2825K0();

    @Override // p044F0.InterfaceC1041r
    /* renamed from: L */
    public final long mo2085L(long j8) {
        if (!mo2825K0().f31637y) {
            AbstractC5779a.m9577U("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        m3038T0();
        for (AbstractC1383g0 abstractC1383g0 = this; abstractC1383g0 != null; abstractC1383g0 = abstractC1383g0.f4876z) {
            j8 = abstractC1383g0.m3045c1(j8);
        }
        return j8;
    }

    /* renamed from: L0 */
    public final AbstractC7737p m3030L0(int i8) {
        boolean m3067h = AbstractC1385h0.m3067h(i8);
        AbstractC7737p mo2825K0 = mo2825K0();
        if (!m3067h && (mo2825K0 = mo2825K0.f31629q) == null) {
            return null;
        }
        for (AbstractC7737p m3031M0 = m3031M0(m3067h); m3031M0 != null && (m3031M0.f31628p & i8) != 0; m3031M0 = m3031M0.f31630r) {
            if ((m3031M0.f31627o & i8) != 0) {
                return m3031M0;
            }
            if (m3031M0 == mo2825K0) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: M0 */
    public final AbstractC7737p m3031M0(boolean z8) {
        AbstractC7737p mo2825K0;
        C1373b0 c1373b0 = this.f4874x.f4651J;
        if (((AbstractC1383g0) c1373b0.f4809d) == this) {
            return (AbstractC7737p) c1373b0.f4811f;
        }
        if (!z8) {
            AbstractC1383g0 abstractC1383g0 = this.f4876z;
            if (abstractC1383g0 != null) {
                return abstractC1383g0.mo2825K0();
            }
            return null;
        }
        AbstractC1383g0 abstractC1383g02 = this.f4876z;
        if (abstractC1383g02 == null || (mo2825K0 = abstractC1383g02.mo2825K0()) == null) {
            return null;
        }
        return mo2825K0.f31630r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* renamed from: N0 */
    public final void m3032N0(AbstractC7737p abstractC7737p, C1378e c1378e, long j8, C1406s c1406s, boolean z8, boolean z9) {
        if (abstractC7737p == null) {
            mo3034P0(c1378e, j8, c1406s, z8, z9);
            return;
        }
        c1406s.m3097h(abstractC7737p, -1.0f, z9, new C1379e0(this, abstractC7737p, c1378e, j8, c1406s, z8, z9));
        AbstractC1383g0 abstractC1383g0 = abstractC7737p.f31632t;
        if (abstractC1383g0 != null) {
            AbstractC7737p m3031M0 = abstractC1383g0.m3031M0(AbstractC1385h0.m3067h(16));
            if (m3031M0 != null && m3031M0.f31637y) {
                AbstractC7737p abstractC7737p2 = m3031M0.f31625m;
                if (!abstractC7737p2.f31637y) {
                    AbstractC5779a.m9577U("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((abstractC7737p2.f31628p & 16) != 0) {
                    while (abstractC7737p2 != null) {
                        if ((abstractC7737p2.f31627o & 16) != 0) {
                            AbstractC1398o abstractC1398o = abstractC7737p2;
                            ?? r12 = 0;
                            while (abstractC1398o != 0) {
                                if (abstractC1398o instanceof InterfaceC1405r0) {
                                    if (((InterfaceC1405r0) abstractC1398o).mo630S()) {
                                        return;
                                    }
                                } else if ((abstractC1398o.f31627o & 16) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                    AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                    int i8 = 0;
                                    r12 = r12;
                                    abstractC1398o = abstractC1398o;
                                    while (abstractC7737p3 != null) {
                                        if ((abstractC7737p3.f31627o & 16) != 0) {
                                            i8++;
                                            r12 = r12;
                                            if (i8 == 1) {
                                                abstractC1398o = abstractC7737p3;
                                            } else {
                                                if (r12 == 0) {
                                                    r12 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC1398o != 0) {
                                                    r12.m9502b(abstractC1398o);
                                                    abstractC1398o = 0;
                                                }
                                                r12.m9502b(abstractC7737p3);
                                            }
                                        }
                                        abstractC7737p3 = abstractC7737p3.f31630r;
                                        r12 = r12;
                                        abstractC1398o = abstractC1398o;
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                                abstractC1398o = AbstractC1382g.m3003d(r12);
                            }
                        }
                        abstractC7737p2 = abstractC7737p2.f31630r;
                    }
                }
            }
            c1406s.f4919q = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00df, code lost:
    
        if (p222a.AbstractC5852a.m9682u(r18.m3096a(), p300i5.AbstractC7972S3.m13592g(r9, r20)) > 0) goto L54;
     */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3033O0(C1378e c1378e, long j8, C1406s c1406s, boolean z8, boolean z9) {
        InterfaceC1393l0 interfaceC1393l0;
        AbstractC7737p m3030L0 = m3030L0(c1378e.m2999a());
        if (!AbstractC10102f.m16062j0(j8) || ((interfaceC1393l0 = this.f4872P) != null && this.f4858B && !interfaceC1393l0.mo3083k(j8))) {
            if (z8) {
                float m3023B0 = m3023B0(j8, m3029J0());
                if (Float.isInfinite(m3023B0) || Float.isNaN(m3023B0)) {
                    return;
                }
                if (c1406s.f4917o != AbstractC1148q.m2344g0(c1406s)) {
                    if (AbstractC5852a.m9682u(c1406s.m3096a(), AbstractC7972S3.m13592g(m3023B0, false)) <= 0) {
                        return;
                    }
                }
                if (m3030L0 == null) {
                    mo3034P0(c1378e, j8, c1406s, z8, false);
                    return;
                } else {
                    c1406s.m3097h(m3030L0, m3023B0, false, new C1381f0(this, m3030L0, c1378e, j8, c1406s, z8, false, m3023B0, 0));
                    return;
                }
            }
            return;
        }
        if (m3030L0 == null) {
            mo3034P0(c1378e, j8, c1406s, z8, z9);
            return;
        }
        float m16533f = C10333c.m16533f(j8);
        float m16534g = C10333c.m16534g(j8);
        if (m16533f >= 0.0f && m16534g >= 0.0f && m16533f < mo2117a0() && m16534g < mo2116Z()) {
            m3032N0(m3030L0, c1378e, j8, c1406s, z8, z9);
            return;
        }
        float m3023B02 = !z8 ? Float.POSITIVE_INFINITY : m3023B0(j8, m3029J0());
        if (!Float.isInfinite(m3023B02) && !Float.isNaN(m3023B02)) {
            if (c1406s.f4917o != AbstractC1148q.m2344g0(c1406s)) {
            }
            c1406s.m3097h(m3030L0, m3023B02, z9, new C1381f0(this, m3030L0, c1378e, j8, c1406s, z8, z9, m3023B02, 0));
            return;
        }
        m3044a1(m3030L0, c1378e, j8, c1406s, z8, z9, m3023B02);
    }

    /* renamed from: P0 */
    public void mo3034P0(C1378e c1378e, long j8, C1406s c1406s, boolean z8, boolean z9) {
        AbstractC1383g0 abstractC1383g0 = this.f4875y;
        if (abstractC1383g0 != null) {
            abstractC1383g0.m3033O0(c1378e, abstractC1383g0.m3028H0(j8), c1406s, z8, z9);
        }
    }

    /* renamed from: Q0 */
    public final void m3035Q0() {
        InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
        if (interfaceC1393l0 != null) {
            interfaceC1393l0.invalidate();
            return;
        }
        AbstractC1383g0 abstractC1383g0 = this.f4876z;
        if (abstractC1383g0 != null) {
            abstractC1383g0.m3035Q0();
        }
    }

    /* renamed from: R0 */
    public final boolean m3036R0() {
        if (this.f4872P != null && this.f4862F <= 0.0f) {
            return true;
        }
        AbstractC1383g0 abstractC1383g0 = this.f4876z;
        if (abstractC1383g0 != null) {
            return abstractC1383g0.m3036R0();
        }
        return false;
    }

    /* renamed from: S0 */
    public final long m3037S0(InterfaceC1041r interfaceC1041r, long j8) {
        if (interfaceC1041r instanceof C0995H) {
            ((C0995H) interfaceC1041r).f3629m.f4776x.m3038T0();
            return ((C0995H) interfaceC1041r).m2088c(this, j8 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        AbstractC1383g0 m3021b1 = m3021b1(interfaceC1041r);
        m3021b1.m3038T0();
        AbstractC1383g0 m3027G0 = m3027G0(m3021b1);
        while (m3021b1 != m3027G0) {
            j8 = m3021b1.m3045c1(j8);
            m3021b1 = m3021b1.f4876z;
            AbstractC5444k.m9025e(m3021b1);
        }
        return m3051z0(m3027G0, j8);
    }

    /* renamed from: T0 */
    public final void m3038T0() {
        C1360P c1360p = this.f4874x.f4652K;
        int i8 = c1360p.f4740a.f4652K.f4742c;
        if (i8 == 3 || i8 == 4) {
            if (c1360p.f4757r.f4717J) {
                c1360p.m2937e(true);
            } else {
                c1360p.m2936d(true);
            }
        }
        if (i8 == 4) {
            C1357M c1357m = c1360p.f4758s;
            if (c1357m == null || !c1357m.f4694G) {
                c1360p.m2938f(true);
            } else {
                c1360p.m2939g(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v7, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: U0 */
    public final void m3039U0() {
        AbstractC7737p abstractC7737p;
        AbstractC7737p m3031M0 = m3031M0(AbstractC1385h0.m3067h(128));
        if (m3031M0 == null || (m3031M0.f31625m.f31628p & 128) == 0) {
            return;
        }
        AbstractC7354g m12742c = AbstractC7366s.m12742c();
        InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
        AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
        try {
            boolean m3067h = AbstractC1385h0.m3067h(128);
            if (m3067h) {
                abstractC7737p = mo2825K0();
            } else {
                abstractC7737p = mo2825K0().f31629q;
                if (abstractC7737p == null) {
                }
            }
            for (AbstractC7737p m3031M02 = m3031M0(m3067h); m3031M02 != null; m3031M02 = m3031M02.f31630r) {
                if ((m3031M02.f31628p & 128) == 0) {
                    break;
                }
                if ((m3031M02.f31627o & 128) != 0) {
                    ?? r8 = 0;
                    AbstractC1398o abstractC1398o = m3031M02;
                    while (abstractC1398o != 0) {
                        if (abstractC1398o instanceof InterfaceC1416x) {
                            ((InterfaceC1416x) abstractC1398o).mo883s(this.f3640o);
                        } else if ((abstractC1398o.f31627o & 128) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                            AbstractC7737p abstractC7737p2 = abstractC1398o.f4900A;
                            int i8 = 0;
                            abstractC1398o = abstractC1398o;
                            r8 = r8;
                            while (abstractC7737p2 != null) {
                                if ((abstractC7737p2.f31627o & 128) != 0) {
                                    i8++;
                                    r8 = r8;
                                    if (i8 == 1) {
                                        abstractC1398o = abstractC7737p2;
                                    } else {
                                        if (r8 == 0) {
                                            r8 = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC1398o != 0) {
                                            r8.m9502b(abstractC1398o);
                                            abstractC1398o = 0;
                                        }
                                        r8.m9502b(abstractC7737p2);
                                    }
                                }
                                abstractC7737p2 = abstractC7737p2.f31630r;
                                abstractC1398o = abstractC1398o;
                                r8 = r8;
                            }
                            if (i8 == 1) {
                            }
                        }
                        abstractC1398o = AbstractC1382g.m3003d(r8);
                    }
                }
                if (m3031M02 == abstractC7737p) {
                    break;
                }
            }
        } finally {
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* renamed from: V0 */
    public final void m3040V0() {
        boolean m3067h = AbstractC1385h0.m3067h(128);
        AbstractC7737p mo2825K0 = mo2825K0();
        if (!m3067h && (mo2825K0 = mo2825K0.f31629q) == null) {
            return;
        }
        for (AbstractC7737p m3031M0 = m3031M0(m3067h); m3031M0 != null && (m3031M0.f31628p & 128) != 0; m3031M0 = m3031M0.f31630r) {
            if ((m3031M0.f31627o & 128) != 0) {
                AbstractC1398o abstractC1398o = m3031M0;
                ?? r52 = 0;
                while (abstractC1398o != 0) {
                    if (abstractC1398o instanceof InterfaceC1416x) {
                        ((InterfaceC1416x) abstractC1398o).mo882r(this);
                    } else if ((abstractC1398o.f31627o & 128) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                        AbstractC7737p abstractC7737p = abstractC1398o.f4900A;
                        int i8 = 0;
                        abstractC1398o = abstractC1398o;
                        r52 = r52;
                        while (abstractC7737p != null) {
                            if ((abstractC7737p.f31627o & 128) != 0) {
                                i8++;
                                r52 = r52;
                                if (i8 == 1) {
                                    abstractC1398o = abstractC7737p;
                                } else {
                                    if (r52 == 0) {
                                        r52 = new C5707d(new AbstractC7737p[16]);
                                    }
                                    if (abstractC1398o != 0) {
                                        r52.m9502b(abstractC1398o);
                                        abstractC1398o = 0;
                                    }
                                    r52.m9502b(abstractC7737p);
                                }
                            }
                            abstractC7737p = abstractC7737p.f31630r;
                            abstractC1398o = abstractC1398o;
                            r52 = r52;
                        }
                        if (i8 == 1) {
                        }
                    }
                    abstractC1398o = AbstractC1382g.m3003d(r52);
                }
            }
            if (m3031M0 == mo2825K0) {
                return;
            }
        }
    }

    /* renamed from: W0 */
    public abstract void mo2826W0(InterfaceC10545u interfaceC10545u, C10849c c10849c);

    /* renamed from: X0 */
    public final void m3041X0(long j8, float f8, InterfaceC5042c interfaceC5042c, C10849c c10849c) {
        C1351G c1351g = this.f4874x;
        if (c10849c == null) {
            if (this.f4873Q != null) {
                this.f4873Q = null;
                m3048f1(null, false);
            }
            m3048f1(interfaceC5042c, false);
        } else {
            if (interfaceC5042c != null) {
                AbstractC5779a.m9576T("both ways to create layers shouldn't be used together");
                throw null;
            }
            if (this.f4873Q != c10849c) {
                this.f4873Q = null;
                m3048f1(null, false);
                this.f4873Q = c10849c;
            }
            if (this.f4872P == null) {
                C1660z c1660z = (C1660z) AbstractC1354J.m2908a(c1351g);
                C0143q c0143q = this.f4869M;
                C0020b c0020b = this.f4870N;
                InterfaceC1393l0 m3587k = c1660z.m3587k(c0143q, c0020b, c10849c);
                m3587k.mo3075c(this.f3640o);
                m3587k.mo3081i(j8);
                this.f4872P = m3587k;
                c1351g.f4655N = true;
                c0020b.mo15a();
            }
        }
        if (!C6454i.m11108b(this.f4865I, j8)) {
            this.f4865I = j8;
            c1351g.f4652K.f4757r.m2927q0();
            InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
            if (interfaceC1393l0 != null) {
                interfaceC1393l0.mo3081i(j8);
            } else {
                AbstractC1383g0 abstractC1383g0 = this.f4876z;
                if (abstractC1383g0 != null) {
                    abstractC1383g0.m3035Q0();
                }
            }
            AbstractC1364U.m2941w0(this);
            C1660z c1660z2 = c1351g.f4673v;
            if (c1660z2 != null) {
                c1660z2.m3575B(c1351g);
            }
        }
        this.f4866J = f8;
        if (this.f4769t) {
            return;
        }
        m2942o0(new C1403q0(mo2947t0(), this));
    }

    /* renamed from: Y0 */
    public final void m3042Y0(C10332b c10332b, boolean z8, boolean z9) {
        InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
        if (interfaceC1393l0 != null) {
            if (this.f4858B) {
                if (z9) {
                    long m3029J0 = m3029J0();
                    float m16555e = C10336f.m16555e(m3029J0) / 2.0f;
                    float m16552b = C10336f.m16552b(m3029J0) / 2.0f;
                    long j8 = this.f3640o;
                    c10332b.m16526a(-m16555e, -m16552b, ((int) (j8 >> 32)) + m16555e, ((int) (j8 & 4294967295L)) + m16552b);
                } else if (z8) {
                    long j9 = this.f3640o;
                    c10332b.m16526a(0.0f, 0.0f, (int) (j9 >> 32), (int) (j9 & 4294967295L));
                }
                if (c10332b.m16527b()) {
                    return;
                }
            }
            interfaceC1393l0.mo3084l(c10332b, false);
        }
        long j10 = this.f4865I;
        float f8 = (int) (j10 >> 32);
        c10332b.f44129a += f8;
        c10332b.f44131c += f8;
        float f9 = (int) (j10 & 4294967295L);
        c10332b.f44130b += f9;
        c10332b.f44132d += f9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* renamed from: Z0 */
    public final void m3043Z0(InterfaceC0998K interfaceC0998K) {
        AbstractC1383g0 abstractC1383g0;
        InterfaceC0998K interfaceC0998K2 = this.f4863G;
        if (interfaceC0998K != interfaceC0998K2) {
            this.f4863G = interfaceC0998K;
            C1351G c1351g = this.f4874x;
            if (interfaceC0998K2 == null || interfaceC0998K.mo970k() != interfaceC0998K2.mo970k() || interfaceC0998K.mo969d() != interfaceC0998K2.mo969d()) {
                int mo970k = interfaceC0998K.mo970k();
                int mo969d = interfaceC0998K.mo969d();
                InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
                if (interfaceC1393l0 != null) {
                    interfaceC1393l0.mo3075c(AbstractC3487a.m6332g(mo970k, mo969d));
                } else if (c1351g.m2846F() && (abstractC1383g0 = this.f4876z) != null) {
                    abstractC1383g0.m3035Q0();
                }
                m2121h0(AbstractC3487a.m6332g(mo970k, mo969d));
                if (this.f4859C != null) {
                    m3049g1(false);
                }
                boolean m3067h = AbstractC1385h0.m3067h(4);
                AbstractC7737p mo2825K0 = mo2825K0();
                if (m3067h || (mo2825K0 = mo2825K0.f31629q) != null) {
                    for (AbstractC7737p m3031M0 = m3031M0(m3067h); m3031M0 != null && (m3031M0.f31628p & 4) != 0; m3031M0 = m3031M0.f31630r) {
                        if ((m3031M0.f31627o & 4) != 0) {
                            AbstractC1398o abstractC1398o = m3031M0;
                            ?? r72 = 0;
                            while (abstractC1398o != 0) {
                                if (abstractC1398o instanceof InterfaceC1400p) {
                                    ((InterfaceC1400p) abstractC1398o).mo878e0();
                                } else if ((abstractC1398o.f31627o & 4) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                    AbstractC7737p abstractC7737p = abstractC1398o.f4900A;
                                    int i8 = 0;
                                    abstractC1398o = abstractC1398o;
                                    r72 = r72;
                                    while (abstractC7737p != null) {
                                        if ((abstractC7737p.f31627o & 4) != 0) {
                                            i8++;
                                            r72 = r72;
                                            if (i8 == 1) {
                                                abstractC1398o = abstractC7737p;
                                            } else {
                                                if (r72 == 0) {
                                                    r72 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC1398o != 0) {
                                                    r72.m9502b(abstractC1398o);
                                                    abstractC1398o = 0;
                                                }
                                                r72.m9502b(abstractC7737p);
                                            }
                                        }
                                        abstractC7737p = abstractC7737p.f31630r;
                                        abstractC1398o = abstractC1398o;
                                        r72 = r72;
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                                abstractC1398o = AbstractC1382g.m3003d(r72);
                            }
                        }
                        if (m3031M0 == mo2825K0) {
                            break;
                        }
                    }
                }
                C1660z c1660z = c1351g.f4673v;
                if (c1660z != null) {
                    c1660z.m3575B(c1351g);
                }
            }
            LinkedHashMap linkedHashMap = this.f4864H;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && interfaceC0998K.mo971l().isEmpty()) || AbstractC5444k.m9023c(interfaceC0998K.mo971l(), this.f4864H)) {
                return;
            }
            c1351g.f4652K.f4757r.f4714G.m2976g();
            LinkedHashMap linkedHashMap2 = this.f4864H;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.f4864H = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC0998K.mo971l());
        }
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: a */
    public final long mo2086a(long j8) {
        if (mo2825K0().f31637y) {
            return ((C1660z) AbstractC1354J.m2908a(this.f4874x)).m3592v(mo2085L(j8));
        }
        AbstractC5779a.m9577U("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [Y.d] */
    /* renamed from: a1 */
    public final void m3044a1(AbstractC7737p abstractC7737p, C1378e c1378e, long j8, C1406s c1406s, boolean z8, boolean z9, float f8) {
        if (abstractC7737p == null) {
            mo3034P0(c1378e, j8, c1406s, z8, z9);
            return;
        }
        switch (c1378e.f4821m) {
            case 1:
                AbstractC1398o abstractC1398o = abstractC7737p;
                ?? r3 = 0;
                while (true) {
                    int i8 = 0;
                    if (abstractC1398o == 0) {
                        break;
                    } else {
                        if (abstractC1398o instanceof InterfaceC1405r0) {
                            ((InterfaceC1405r0) abstractC1398o).mo633g0();
                        } else if ((abstractC1398o.f31627o & 16) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                            AbstractC7737p abstractC7737p2 = abstractC1398o.f4900A;
                            abstractC1398o = abstractC1398o;
                            r3 = r3;
                            while (abstractC7737p2 != null) {
                                if ((abstractC7737p2.f31627o & 16) != 0) {
                                    i8++;
                                    r3 = r3;
                                    if (i8 == 1) {
                                        abstractC1398o = abstractC7737p2;
                                    } else {
                                        if (r3 == 0) {
                                            r3 = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC1398o != 0) {
                                            r3.m9502b(abstractC1398o);
                                            abstractC1398o = 0;
                                        }
                                        r3.m9502b(abstractC7737p2);
                                    }
                                }
                                abstractC7737p2 = abstractC7737p2.f31630r;
                                abstractC1398o = abstractC1398o;
                                r3 = r3;
                            }
                            if (i8 == 1) {
                            }
                        }
                        abstractC1398o = AbstractC1382g.m3003d(r3);
                    }
                }
                break;
        }
        if (0 == 0) {
            m3044a1(AbstractC1957d.m4070e(abstractC7737p, c1378e.m2999a()), c1378e, j8, c1406s, z8, z9, f8);
            return;
        }
        C1381f0 c1381f0 = new C1381f0(this, abstractC7737p, c1378e, j8, c1406s, z8, z9, f8, 1);
        if (c1406s.f4917o == AbstractC1148q.m2344g0(c1406s)) {
            c1406s.m3097h(abstractC7737p, f8, z9, c1381f0);
            if (c1406s.f4917o + 1 == AbstractC1148q.m2344g0(c1406s)) {
                c1406s.m3098j();
                return;
            }
            return;
        }
        long m3096a = c1406s.m3096a();
        int i9 = c1406s.f4917o;
        c1406s.f4917o = AbstractC1148q.m2344g0(c1406s);
        c1406s.m3097h(abstractC7737p, f8, z9, c1381f0);
        if (c1406s.f4917o + 1 < AbstractC1148q.m2344g0(c1406s) && AbstractC5852a.m9682u(m3096a, c1406s.m3096a()) > 0) {
            int i10 = c1406s.f4917o + 1;
            int i11 = i9 + 1;
            Object[] objArr = c1406s.f4915m;
            AbstractC1145n.m2266Z(i11, i10, c1406s.f4918p, objArr, objArr);
            long[] jArr = c1406s.f4916n;
            System.arraycopy(jArr, i10, jArr, i11, c1406s.f4918p - i10);
            c1406s.f4917o = ((c1406s.f4918p + i9) - c1406s.f4917o) - 1;
        }
        c1406s.m3098j();
        c1406s.f4917o = i9;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f4874x.f4646E.mo615b();
    }

    /* renamed from: c1 */
    public final long m3045c1(long j8) {
        InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
        if (interfaceC1393l0 != null) {
            j8 = interfaceC1393l0.mo3074b(j8, false);
        }
        long j9 = this.f4865I;
        return AbstractC10102f.m16042I(C10333c.m16533f(j8) + ((int) (j9 >> 32)), C10333c.m16534g(j8) + ((int) (j9 & 4294967295L)));
    }

    /* renamed from: d1 */
    public final void m3046d1(AbstractC1383g0 abstractC1383g0, float[] fArr) {
        if (AbstractC5444k.m9023c(abstractC1383g0, this)) {
            return;
        }
        AbstractC1383g0 abstractC1383g02 = this.f4876z;
        AbstractC5444k.m9025e(abstractC1383g02);
        abstractC1383g02.m3046d1(abstractC1383g0, fArr);
        if (!C6454i.m11108b(this.f4865I, 0L)) {
            float[] fArr2 = f4854T;
            C10506N.m16874d(fArr2);
            long j8 = this.f4865I;
            C10506N.m16878h(fArr2, -((int) (j8 >> 32)), -((int) (j8 & 4294967295L)));
            C10506N.m16877g(fArr, fArr2);
        }
        InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
        if (interfaceC1393l0 != null) {
            interfaceC1393l0.mo3079g(fArr);
        }
    }

    /* renamed from: e1 */
    public final void m3047e1(AbstractC1383g0 abstractC1383g0, float[] fArr) {
        AbstractC1383g0 abstractC1383g02 = this;
        while (!abstractC1383g02.equals(abstractC1383g0)) {
            InterfaceC1393l0 interfaceC1393l0 = abstractC1383g02.f4872P;
            if (interfaceC1393l0 != null) {
                interfaceC1393l0.mo3077e(fArr);
            }
            if (!C6454i.m11108b(abstractC1383g02.f4865I, 0L)) {
                float[] fArr2 = f4854T;
                C10506N.m16874d(fArr2);
                C10506N.m16878h(fArr2, (int) (r1 >> 32), (int) (r1 & 4294967295L));
                C10506N.m16877g(fArr, fArr2);
            }
            abstractC1383g02 = abstractC1383g02.f4876z;
            AbstractC5444k.m9025e(abstractC1383g02);
        }
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: f */
    public final long mo2089f(long j8) {
        if (!mo2825K0().f31637y) {
            AbstractC5779a.m9577U("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        InterfaceC1041r m2128f = AbstractC1022e0.m2128f(this);
        C1660z c1660z = (C1660z) AbstractC1354J.m2908a(this.f4874x);
        c1660z.m3579F();
        return m3037S0(m2128f, C10333c.m16536i(C10506N.m16872b(j8, c1660z.f5791c0), m2128f.mo2085L(0L)));
    }

    /* renamed from: f1 */
    public final void m3048f1(InterfaceC5042c interfaceC5042c, boolean z8) {
        C1660z c1660z;
        if (!(interfaceC5042c == null || this.f4873Q == null)) {
            AbstractC5779a.m9576T("layerBlock can't be provided when explicitLayer is provided");
            throw null;
        }
        C1351G c1351g = this.f4874x;
        boolean z9 = (!z8 && this.f4859C == interfaceC5042c && AbstractC5444k.m9023c(this.f4860D, c1351g.f4646E) && this.f4861E == c1351g.f4647F) ? false : true;
        this.f4860D = c1351g.f4646E;
        this.f4861E = c1351g.f4647F;
        boolean m2845E = c1351g.m2845E();
        C0020b c0020b = this.f4870N;
        if (!m2845E || interfaceC5042c == null) {
            this.f4859C = null;
            InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
            if (interfaceC1393l0 != null) {
                interfaceC1393l0.mo3080h();
                c1351g.f4655N = true;
                c0020b.mo15a();
                if (mo2825K0().f31637y && (c1660z = c1351g.f4673v) != null) {
                    c1660z.m3575B(c1351g);
                }
            }
            this.f4872P = null;
            this.f4871O = false;
            return;
        }
        this.f4859C = interfaceC5042c;
        if (this.f4872P != null) {
            if (z9) {
                m3049g1(true);
                return;
            }
            return;
        }
        InterfaceC1393l0 m3587k = ((C1660z) AbstractC1354J.m2908a(c1351g)).m3587k(this.f4869M, c0020b, null);
        m3587k.mo3075c(this.f3640o);
        m3587k.mo3081i(this.f4865I);
        this.f4872P = m3587k;
        m3049g1(true);
        c1351g.f4655N = true;
        c0020b.mo15a();
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: g */
    public final long mo2090g(long j8) {
        long mo2085L = mo2085L(j8);
        C1660z c1660z = (C1660z) AbstractC1354J.m2908a(this.f4874x);
        c1660z.m3579F();
        return C10506N.m16872b(mo2085L, c1660z.f5790b0);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: g0 */
    public abstract void mo2120g0(long j8, float f8, C10849c c10849c);

    /* renamed from: g1 */
    public final void m3049g1(boolean z8) {
        C1660z c1660z;
        if (this.f4873Q != null) {
            return;
        }
        InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
        if (interfaceC1393l0 == null) {
            if (this.f4859C == null) {
                return;
            }
            AbstractC5779a.m9577U("null layer with a non-null layerBlock");
            throw null;
        }
        InterfaceC5042c interfaceC5042c = this.f4859C;
        if (interfaceC5042c == null) {
            AbstractC5779a.m9578V("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        C10516Y c10516y = f4852R;
        c10516y.m16930l(1.0f);
        c10516y.m16931m(1.0f);
        c10516y.m16921a(1.0f);
        c10516y.m16936s(0.0f);
        c10516y.m16937u(0.0f);
        c10516y.m16932n(0.0f);
        long j8 = AbstractC10503K.f44614a;
        c10516y.m16922d(j8);
        c10516y.m16934q(j8);
        c10516y.m16927i(0.0f);
        c10516y.m16928j(0.0f);
        c10516y.m16929k(0.0f);
        c10516y.m16923e(8.0f);
        c10516y.m16935r(C10529f0.f44683b);
        c10516y.m16933o(AbstractC10513V.f44630a);
        c10516y.m16924f(false);
        c10516y.m16926h(null);
        c10516y.m16925g(0);
        c10516y.f44639D = 9205357640488583168L;
        c10516y.f44643H = null;
        c10516y.f44644m = 0;
        C1351G c1351g = this.f4874x;
        c10516y.f44640E = c1351g.f4646E;
        c10516y.f44641F = c1351g.f4647F;
        c10516y.f44639D = AbstractC3487a.m6335h0(this.f3640o);
        ((C1660z) AbstractC1354J.m2908a(c1351g)).getSnapshotObserver().m3095a(this, C1380f.f4832r, new C0020b(12, interfaceC5042c));
        C1414w c1414w = this.f4868L;
        if (c1414w == null) {
            c1414w = new C1414w();
            this.f4868L = c1414w;
        }
        c1414w.f4930a = c10516y.f44645n;
        c1414w.f4931b = c10516y.f44646o;
        c1414w.f4932c = c10516y.f44648q;
        c1414w.f4933d = c10516y.f44649r;
        c1414w.f4934e = c10516y.f44653v;
        c1414w.f4935f = c10516y.f44654w;
        c1414w.f4936g = c10516y.f44655x;
        c1414w.f4937h = c10516y.f44656y;
        c1414w.f4938i = c10516y.f44657z;
        interfaceC1393l0.mo3076d(c10516y);
        this.f4858B = c10516y.f44637B;
        this.f4862F = c10516y.f44647p;
        if (!z8 || (c1660z = c1351g.f4673v) == null) {
            return;
        }
        c1660z.m3575B(c1351g);
    }

    @Override // p044F0.InterfaceC1038o
    public final EnumC6458m getLayoutDirection() {
        return this.f4874x.f4647F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // p044F0.AbstractC1007U, p044F0.InterfaceC0996I
    /* renamed from: h */
    public final Object mo2102h() {
        C1351G c1351g = this.f4874x;
        if (!c1351g.f4651J.m2986f(64)) {
            return null;
        }
        mo2825K0();
        Object obj = null;
        for (AbstractC7737p abstractC7737p = (C1411u0) c1351g.f4651J.f4810e; abstractC7737p != null; abstractC7737p = abstractC7737p.f31629q) {
            if ((abstractC7737p.f31627o & 64) != 0) {
                AbstractC1398o abstractC1398o = abstractC7737p;
                ?? r62 = 0;
                while (abstractC1398o != 0) {
                    if (abstractC1398o instanceof InterfaceC1401p0) {
                        obj = ((InterfaceC1401p0) abstractC1398o).mo489k(c1351g.f4646E, obj);
                    } else if ((abstractC1398o.f31627o & 64) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                        AbstractC7737p abstractC7737p2 = abstractC1398o.f4900A;
                        int i8 = 0;
                        abstractC1398o = abstractC1398o;
                        r62 = r62;
                        while (abstractC7737p2 != null) {
                            if ((abstractC7737p2.f31627o & 64) != 0) {
                                i8++;
                                r62 = r62;
                                if (i8 == 1) {
                                    abstractC1398o = abstractC7737p2;
                                } else {
                                    if (r62 == 0) {
                                        r62 = new C5707d(new AbstractC7737p[16]);
                                    }
                                    if (abstractC1398o != 0) {
                                        r62.m9502b(abstractC1398o);
                                        abstractC1398o = 0;
                                    }
                                    r62.m9502b(abstractC7737p2);
                                }
                            }
                            abstractC7737p2 = abstractC7737p2.f31630r;
                            abstractC1398o = abstractC1398o;
                            r62 = r62;
                        }
                        if (i8 == 1) {
                        }
                    }
                    abstractC1398o = AbstractC1382g.m3003d(r62);
                }
            }
        }
        return obj;
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: i */
    public final InterfaceC1041r mo2091i() {
        if (mo2825K0().f31637y) {
            m3038T0();
            return ((AbstractC1383g0) this.f4874x.f4651J.f4809d).f4876z;
        }
        AbstractC5779a.m9577U("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: j */
    public final void mo2092j(InterfaceC1041r interfaceC1041r, float[] fArr) {
        AbstractC1383g0 m3021b1 = m3021b1(interfaceC1041r);
        m3021b1.m3038T0();
        AbstractC1383g0 m3027G0 = m3027G0(m3021b1);
        C10506N.m16874d(fArr);
        m3021b1.m3047e1(m3027G0, fArr);
        m3046d1(m3027G0, fArr);
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: m */
    public final InterfaceC1041r mo2093m() {
        if (mo2825K0().f31637y) {
            m3038T0();
            return this.f4876z;
        }
        AbstractC5779a.m9577U("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f4874x.f4646E.mo625p();
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: p0 */
    public final AbstractC1364U mo2943p0() {
        return this.f4875y;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: r0 */
    public final boolean mo2945r0() {
        return this.f4863G != null;
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: s */
    public final long mo2094s(long j8) {
        if (mo2825K0().f31637y) {
            return m3037S0(AbstractC1022e0.m2128f(this), ((C1660z) AbstractC1354J.m2908a(this.f4874x)).m3582I(j8));
        }
        AbstractC5779a.m9577U("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: s0 */
    public final C1351G mo2946s0() {
        return this.f4874x;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: t0 */
    public final InterfaceC0998K mo2947t0() {
        InterfaceC0998K interfaceC0998K = this.f4863G;
        if (interfaceC0998K != null) {
            return interfaceC0998K;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: u */
    public final boolean mo2095u() {
        return mo2825K0().f31637y;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: u0 */
    public final AbstractC1364U mo2948u0() {
        return this.f4876z;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: v0 */
    public final long mo2949v0() {
        return this.f4865I;
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: x */
    public final void mo2096x(float[] fArr) {
        InterfaceC1395m0 m2908a = AbstractC1354J.m2908a(this.f4874x);
        m3047e1(m3021b1(AbstractC1022e0.m2128f(this)), fArr);
        C1660z c1660z = (C1660z) m2908a;
        c1660z.m3579F();
        C10506N.m16877g(fArr, c1660z.f5790b0);
        float m16533f = C10333c.m16533f(c1660z.f5794f0);
        float m16534g = C10333c.m16534g(c1660z.f5794f0);
        float[] fArr2 = c1660z.f5789a0;
        C10506N.m16874d(fArr2);
        C10506N.m16878h(fArr2, m16533f, m16534g);
        AbstractC1577W.m3494y(fArr, fArr2);
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: x0 */
    public final void mo2950x0() {
        C10849c c10849c = this.f4873Q;
        if (c10849c != null) {
            mo2120g0(this.f4865I, this.f4866J, c10849c);
        } else {
            mo2119e0(this.f4865I, this.f4866J, this.f4859C);
        }
    }

    /* renamed from: y0 */
    public final void m3050y0(AbstractC1383g0 abstractC1383g0, C10332b c10332b, boolean z8) {
        if (abstractC1383g0 == this) {
            return;
        }
        AbstractC1383g0 abstractC1383g02 = this.f4876z;
        if (abstractC1383g02 != null) {
            abstractC1383g02.m3050y0(abstractC1383g0, c10332b, z8);
        }
        long j8 = this.f4865I;
        float f8 = (int) (j8 >> 32);
        c10332b.f44129a -= f8;
        c10332b.f44131c -= f8;
        float f9 = (int) (j8 & 4294967295L);
        c10332b.f44130b -= f9;
        c10332b.f44132d -= f9;
        InterfaceC1393l0 interfaceC1393l0 = this.f4872P;
        if (interfaceC1393l0 != null) {
            interfaceC1393l0.mo3084l(c10332b, true);
            if (this.f4858B && z8) {
                long j9 = this.f3640o;
                c10332b.m16526a(0.0f, 0.0f, (int) (j9 >> 32), (int) (j9 & 4294967295L));
            }
        }
    }

    @Override // p062H0.InterfaceC1397n0
    /* renamed from: z */
    public final boolean mo2886z() {
        return (this.f4872P == null || this.f4857A || !this.f4874x.m2845E()) ? false : true;
    }

    /* renamed from: z0 */
    public final long m3051z0(AbstractC1383g0 abstractC1383g0, long j8) {
        if (abstractC1383g0 == this) {
            return j8;
        }
        AbstractC1383g0 abstractC1383g02 = this.f4876z;
        return (abstractC1383g02 == null || AbstractC5444k.m9023c(abstractC1383g0, abstractC1383g02)) ? m3028H0(j8) : m3028H0(abstractC1383g02.m3051z0(abstractC1383g0, j8));
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: q0 */
    public final InterfaceC1041r mo2944q0() {
        return this;
    }
}
