package p062H0;

import java.util.List;
import p001A0.C0020b;
import p004A3.C0109A;
import p008B.AbstractC0203L;
import p043F.C0972k;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.C1037n;
import p044F0.InterfaceC0996I;
import p070I0.C1660z;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p206Y.C5704a;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p244c1.C6454i;
import p244c1.C6457l;
import p385s0.C10849c;
import p407v.AbstractC11375i;

/* renamed from: H0.N */
/* loaded from: classes.dex */
public final class C1358N extends AbstractC1007U implements InterfaceC0996I, InterfaceC1372b, InterfaceC1369Z {

    /* renamed from: A */
    public C10849c f4708A;

    /* renamed from: B */
    public float f4709B;

    /* renamed from: D */
    public Object f4711D;

    /* renamed from: E */
    public boolean f4712E;

    /* renamed from: F */
    public boolean f4713F;

    /* renamed from: J */
    public boolean f4717J;

    /* renamed from: L */
    public float f4719L;

    /* renamed from: M */
    public boolean f4720M;

    /* renamed from: N */
    public InterfaceC5042c f4721N;

    /* renamed from: O */
    public C10849c f4722O;

    /* renamed from: Q */
    public float f4724Q;

    /* renamed from: R */
    public final C0972k f4725R;

    /* renamed from: S */
    public boolean f4726S;

    /* renamed from: T */
    public final /* synthetic */ C1360P f4727T;

    /* renamed from: r */
    public boolean f4728r;

    /* renamed from: u */
    public boolean f4731u;

    /* renamed from: v */
    public boolean f4732v;

    /* renamed from: x */
    public boolean f4734x;

    /* renamed from: z */
    public InterfaceC5042c f4736z;

    /* renamed from: s */
    public int f4729s = Integer.MAX_VALUE;

    /* renamed from: t */
    public int f4730t = Integer.MAX_VALUE;

    /* renamed from: w */
    public int f4733w = 3;

    /* renamed from: y */
    public long f4735y = 0;

    /* renamed from: C */
    public boolean f4710C = true;

    /* renamed from: G */
    public final C1352H f4714G = new C1352H(this);

    /* renamed from: H */
    public final C5707d f4715H = new C5707d(new C1358N[16]);

    /* renamed from: I */
    public boolean f4716I = true;

    /* renamed from: K */
    public final C0020b f4718K = new C0020b(9, this);

    /* renamed from: P */
    public long f4723P = 0;

    public C1358N(C1360P c1360p) {
        this.f4727T = c1360p;
        this.f4725R = new C0972k(c1360p, 3, this);
    }

    @Override // p062H0.InterfaceC1369Z
    /* renamed from: I */
    public final void mo2909I(boolean z8) {
        C1360P c1360p = this.f4727T;
        boolean z9 = c1360p.m2933a().f4767r;
        if (z8 != z9) {
            c1360p.m2933a().f4767r = z9;
            this.f4726S = true;
        }
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: O */
    public final int mo2097O(int i8) {
        m2928r0();
        return this.f4727T.m2933a().mo2097O(i8);
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: S */
    public final void mo2910S() {
        C1351G.m2839T(this.f4727T.f4740a, false, 7);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: U */
    public final int mo2098U(int i8) {
        m2928r0();
        return this.f4727T.m2933a().mo2098U(i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: W */
    public final int mo2099W(int i8) {
        m2928r0();
        return this.f4727T.m2933a().mo2099W(i8);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: Y */
    public final int mo2115Y(C1037n c1037n) {
        C1360P c1360p = this.f4727T;
        C1351G m2879s = c1360p.f4740a.m2879s();
        int i8 = m2879s != null ? m2879s.f4652K.f4742c : 0;
        C1352H c1352h = this.f4714G;
        if (i8 == 1) {
            c1352h.f4793c = true;
        } else {
            C1351G m2879s2 = c1360p.f4740a.m2879s();
            if ((m2879s2 != null ? m2879s2.f4652K.f4742c : 0) == 3) {
                c1352h.f4794d = true;
            }
        }
        this.f4734x = true;
        int mo2115Y = c1360p.m2933a().mo2115Y(c1037n);
        this.f4734x = false;
        return mo2115Y;
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: Z */
    public final int mo2116Z() {
        return this.f4727T.m2933a().mo2116Z();
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: a0 */
    public final int mo2117a0() {
        return this.f4727T.m2933a().mo2117a0();
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: d */
    public final AbstractC1007U mo2100d(long j8) {
        int i8;
        C1360P c1360p = this.f4727T;
        C1351G c1351g = c1360p.f4740a;
        if (c1351g.f4662U == 3) {
            c1351g.m2866c();
        }
        C1351G c1351g2 = c1360p.f4740a;
        if (AbstractC1382g.m3012m(c1351g2)) {
            C1357M c1357m = c1360p.f4758s;
            AbstractC5444k.m9025e(c1357m);
            c1357m.f4702u = 3;
            c1357m.mo2100d(j8);
        }
        C1351G m2879s = c1351g2.m2879s();
        if (m2879s == null) {
            this.f4733w = 3;
        } else {
            if (this.f4733w != 3 && !c1351g2.f4650I) {
                AbstractC5779a.m9577U("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            C1360P c1360p2 = m2879s.f4652K;
            int m18602c = AbstractC11375i.m18602c(c1360p2.f4742c);
            if (m18602c != 0) {
                i8 = 2;
                if (m18602c != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0203L.m497B(c1360p2.f4742c)));
                }
            } else {
                i8 = 1;
            }
            this.f4733w = i8;
        }
        m2932v0(j8);
        return this;
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: e */
    public final int mo2101e(int i8) {
        m2928r0();
        return this.f4727T.m2933a().mo2101e(i8);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: e0 */
    public final void mo2119e0(long j8, float f8, InterfaceC5042c interfaceC5042c) {
        m2931u0(j8, f8, interfaceC5042c, null);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: g0 */
    public final void mo2120g0(long j8, float f8, C10849c c10849c) {
        m2931u0(j8, f8, null, c10849c);
    }

    @Override // p044F0.AbstractC1007U, p044F0.InterfaceC0996I
    /* renamed from: h */
    public final Object mo2102h() {
        return this.f4711D;
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: k */
    public final C1410u mo2911k() {
        return (C1410u) this.f4727T.f4740a.f4651J.f4808c;
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: l */
    public final AbstractC1370a mo2912l() {
        return this.f4714G;
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: n */
    public final void mo2913n(C0109A c0109a) {
        C5707d m2882v = this.f4727T.f4740a.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                c0109a.mo350c(((C1351G) objArr[i9]).f4652K.f4757r);
                i9++;
            } while (i9 < i8);
        }
    }

    /* renamed from: n0 */
    public final List m2924n0() {
        C1360P c1360p = this.f4727T;
        c1360p.f4740a.m2864a0();
        boolean z8 = this.f4716I;
        C5707d c5707d = this.f4715H;
        if (!z8) {
            return c5707d.m9506f();
        }
        C1351G c1351g = c1360p.f4740a;
        C5707d m2882v = c1351g.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g2 = (C1351G) objArr[i9];
                if (c5707d.f22632o <= i9) {
                    c5707d.m9502b(c1351g2.f4652K.f4757r);
                } else {
                    C1358N c1358n = c1351g2.f4652K.f4757r;
                    Object[] objArr2 = c5707d.f22630m;
                    Object obj = objArr2[i9];
                    objArr2[i9] = c1358n;
                }
                i9++;
            } while (i9 < i8);
        }
        c5707d.m9515o(((C5704a) c1351g.m2874n()).f22624m.f22632o, c5707d.f22632o);
        this.f4716I = false;
        return c5707d.m9506f();
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: o */
    public final InterfaceC1372b mo2915o() {
        C1360P c1360p;
        C1351G m2879s = this.f4727T.f4740a.m2879s();
        if (m2879s == null || (c1360p = m2879s.f4652K) == null) {
            return null;
        }
        return c1360p.f4757r;
    }

    /* renamed from: o0 */
    public final void m2925o0() {
        boolean z8 = this.f4712E;
        this.f4712E = true;
        C1351G c1351g = this.f4727T.f4740a;
        if (!z8) {
            C1360P c1360p = c1351g.f4652K;
            if (c1360p.f4743d) {
                C1351G.m2839T(c1351g, true, 6);
            } else if (c1360p.f4746g) {
                C1351G.m2838R(c1351g, true, 6);
            }
        }
        C1373b0 c1373b0 = c1351g.f4651J;
        AbstractC1383g0 abstractC1383g0 = ((C1410u) c1373b0.f4808c).f4875y;
        for (AbstractC1383g0 abstractC1383g02 = (AbstractC1383g0) c1373b0.f4809d; !AbstractC5444k.m9023c(abstractC1383g02, abstractC1383g0) && abstractC1383g02 != null; abstractC1383g02 = abstractC1383g02.f4875y) {
            if (abstractC1383g02.f4871O) {
                abstractC1383g02.m3035Q0();
            }
        }
        C5707d m2882v = c1351g.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g2 = (C1351G) objArr[i9];
                if (c1351g2.m2880t() != Integer.MAX_VALUE) {
                    c1351g2.f4652K.f4757r.m2925o0();
                    C1351G.m2840U(c1351g2);
                }
                i9++;
            } while (i9 < i8);
        }
    }

    /* renamed from: p0 */
    public final void m2926p0() {
        if (this.f4712E) {
            int i8 = 0;
            this.f4712E = false;
            C1360P c1360p = this.f4727T;
            C1373b0 c1373b0 = c1360p.f4740a.f4651J;
            AbstractC1383g0 abstractC1383g0 = ((C1410u) c1373b0.f4808c).f4875y;
            for (AbstractC1383g0 abstractC1383g02 = (AbstractC1383g0) c1373b0.f4809d; !AbstractC5444k.m9023c(abstractC1383g02, abstractC1383g0) && abstractC1383g02 != null; abstractC1383g02 = abstractC1383g02.f4875y) {
                if (abstractC1383g02.f4872P != null) {
                    if (abstractC1383g02.f4873Q != null) {
                        abstractC1383g02.f4873Q = null;
                    }
                    abstractC1383g02.m3048f1(null, false);
                    abstractC1383g02.f4874x.m2857S(false);
                }
            }
            C5707d m2882v = c1360p.f4740a.m2882v();
            int i9 = m2882v.f22632o;
            if (i9 > 0) {
                Object[] objArr = m2882v.f22630m;
                do {
                    ((C1351G) objArr[i8]).f4652K.f4757r.m2926p0();
                    i8++;
                } while (i8 < i9);
            }
        }
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: q */
    public final void mo2918q() {
        C5707d m2882v;
        int i8;
        this.f4717J = true;
        C1352H c1352h = this.f4714G;
        c1352h.m2978i();
        C1360P c1360p = this.f4727T;
        boolean z8 = c1360p.f4744e;
        C1351G c1351g = c1360p.f4740a;
        if (z8 && (i8 = (m2882v = c1351g.m2882v()).f22632o) > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g2 = (C1351G) objArr[i9];
                C1360P c1360p2 = c1351g2.f4652K;
                if (c1360p2.f4743d && c1360p2.f4757r.f4733w == 1 && C1351G.m2837M(c1351g2)) {
                    C1351G.m2839T(c1351g, false, 7);
                }
                i9++;
            } while (i9 < i8);
        }
        if (c1360p.f4745f || (!this.f4734x && !mo2911k().f4769t && c1360p.f4744e)) {
            c1360p.f4744e = false;
            int i10 = c1360p.f4742c;
            c1360p.f4742c = 3;
            c1360p.m2937e(false);
            C1399o0 snapshotObserver = ((C1660z) AbstractC1354J.m2908a(c1351g)).getSnapshotObserver();
            snapshotObserver.m3095a(c1351g, snapshotObserver.f4906e, this.f4718K);
            c1360p.f4742c = i10;
            if (mo2911k().f4769t && c1360p.f4751l) {
                requestLayout();
            }
            c1360p.f4745f = false;
        }
        if (c1352h.f4794d) {
            c1352h.f4795e = true;
        }
        if (c1352h.f4792b && c1352h.m2975f()) {
            c1352h.m2977h();
        }
        this.f4717J = false;
    }

    /* renamed from: q0 */
    public final void m2927q0() {
        C5707d m2882v;
        int i8;
        C1360P c1360p = this.f4727T;
        if (c1360p.f4753n <= 0 || (i8 = (m2882v = c1360p.f4740a.m2882v()).f22632o) <= 0) {
            return;
        }
        Object[] objArr = m2882v.f22630m;
        int i9 = 0;
        do {
            C1351G c1351g = (C1351G) objArr[i9];
            C1360P c1360p2 = c1351g.f4652K;
            if ((c1360p2.f4751l || c1360p2.f4752m) && !c1360p2.f4744e) {
                c1351g.m2857S(false);
            }
            c1360p2.f4757r.m2927q0();
            i9++;
        } while (i9 < i8);
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: r */
    public final boolean mo2920r() {
        return this.f4712E;
    }

    /* renamed from: r0 */
    public final void m2928r0() {
        int i8;
        C1360P c1360p = this.f4727T;
        C1351G.m2839T(c1360p.f4740a, false, 7);
        C1351G c1351g = c1360p.f4740a;
        C1351G m2879s = c1351g.m2879s();
        if (m2879s == null || c1351g.f4662U != 3) {
            return;
        }
        int m18602c = AbstractC11375i.m18602c(m2879s.f4652K.f4742c);
        if (m18602c != 0) {
            i8 = 2;
            if (m18602c != 2) {
                i8 = m2879s.f4662U;
            }
        } else {
            i8 = 1;
        }
        c1351g.f4662U = i8;
    }

    @Override // p062H0.InterfaceC1372b
    public final void requestLayout() {
        this.f4727T.f4740a.m2857S(false);
    }

    /* renamed from: s0 */
    public final void m2929s0() {
        this.f4720M = true;
        C1360P c1360p = this.f4727T;
        C1351G m2879s = c1360p.f4740a.m2879s();
        float f8 = mo2911k().f4866J;
        C1373b0 c1373b0 = c1360p.f4740a.f4651J;
        AbstractC1383g0 abstractC1383g0 = (AbstractC1383g0) c1373b0.f4809d;
        while (abstractC1383g0 != ((C1410u) c1373b0.f4808c)) {
            AbstractC5444k.m9026f(abstractC1383g0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C1345A c1345a = (C1345A) abstractC1383g0;
            f8 += c1345a.f4866J;
            abstractC1383g0 = c1345a.f4875y;
        }
        if (f8 != this.f4719L) {
            this.f4719L = f8;
            if (m2879s != null) {
                m2879s.m2851K();
            }
            if (m2879s != null) {
                m2879s.m2885y();
            }
        }
        if (!this.f4712E) {
            if (m2879s != null) {
                m2879s.m2885y();
            }
            m2925o0();
            if (this.f4728r && m2879s != null) {
                m2879s.m2857S(false);
            }
        }
        if (m2879s == null) {
            this.f4730t = 0;
        } else if (!this.f4728r) {
            C1360P c1360p2 = m2879s.f4652K;
            if (c1360p2.f4742c == 3) {
                if (this.f4730t != Integer.MAX_VALUE) {
                    AbstractC5779a.m9577U("Place was called on a node which was placed already");
                    throw null;
                }
                int i8 = c1360p2.f4750k;
                this.f4730t = i8;
                c1360p2.f4750k = i8 + 1;
            }
        }
        mo2918q();
    }

    /* renamed from: t0 */
    public final void m2930t0(long j8, float f8, InterfaceC5042c interfaceC5042c, C10849c c10849c) {
        C1360P c1360p = this.f4727T;
        C1351G c1351g = c1360p.f4740a;
        if (c1351g.f4661T) {
            AbstractC5779a.m9576T("place is called on a deactivated node");
            throw null;
        }
        c1360p.f4742c = 3;
        this.f4735y = j8;
        this.f4709B = f8;
        this.f4736z = interfaceC5042c;
        this.f4708A = c10849c;
        this.f4732v = true;
        this.f4720M = false;
        InterfaceC1395m0 m2908a = AbstractC1354J.m2908a(c1351g);
        if (c1360p.f4744e || !this.f4712E) {
            this.f4714G.f4797g = false;
            c1360p.m2936d(false);
            this.f4721N = interfaceC5042c;
            this.f4723P = j8;
            this.f4724Q = f8;
            this.f4722O = c10849c;
            C1399o0 snapshotObserver = ((C1660z) m2908a).getSnapshotObserver();
            snapshotObserver.m3095a(c1360p.f4740a, snapshotObserver.f4907f, this.f4725R);
        } else {
            AbstractC1383g0 m2933a = c1360p.m2933a();
            m2933a.m3041X0(C6454i.m11110d(j8, m2933a.f3642q), f8, interfaceC5042c, c10849c);
            m2929s0();
        }
        c1360p.f4742c = 5;
    }

    /* renamed from: u0 */
    public final void m2931u0(long j8, float f8, InterfaceC5042c interfaceC5042c, C10849c c10849c) {
        AbstractC1006T placementScope;
        this.f4713F = true;
        boolean m11108b = C6454i.m11108b(j8, this.f4735y);
        C1360P c1360p = this.f4727T;
        if (!m11108b || this.f4726S) {
            if (c1360p.f4752m || c1360p.f4751l || this.f4726S) {
                c1360p.f4744e = true;
                this.f4726S = false;
            }
            m2927q0();
        }
        if (AbstractC1382g.m3012m(c1360p.f4740a)) {
            AbstractC1383g0 abstractC1383g0 = c1360p.m2933a().f4876z;
            C1351G c1351g = c1360p.f4740a;
            if (abstractC1383g0 == null || (placementScope = abstractC1383g0.f4770u) == null) {
                placementScope = ((C1660z) AbstractC1354J.m2908a(c1351g)).getPlacementScope();
            }
            C1357M c1357m = c1360p.f4758s;
            AbstractC5444k.m9025e(c1357m);
            C1351G m2879s = c1351g.m2879s();
            if (m2879s != null) {
                m2879s.f4652K.f4749j = 0;
            }
            c1357m.f4701t = Integer.MAX_VALUE;
            AbstractC1006T.m2108d((int) (j8 >> 32), (int) (4294967295L & j8), placementScope, c1357m);
        }
        C1357M c1357m2 = c1360p.f4758s;
        if (c1357m2 == null || c1357m2.f4704w) {
            m2930t0(j8, f8, interfaceC5042c, c10849c);
        } else {
            AbstractC5779a.m9577U("Error: Placement happened before lookahead.");
            throw null;
        }
    }

    /* renamed from: v0 */
    public final boolean m2932v0(long j8) {
        C1360P c1360p = this.f4727T;
        C1351G c1351g = c1360p.f4740a;
        if (c1351g.f4661T) {
            AbstractC5779a.m9576T("measure is called on a deactivated node");
            throw null;
        }
        InterfaceC1395m0 m2908a = AbstractC1354J.m2908a(c1351g);
        C1351G c1351g2 = c1360p.f4740a;
        C1351G m2879s = c1351g2.m2879s();
        boolean z8 = true;
        c1351g2.f4650I = c1351g2.f4650I || (m2879s != null && m2879s.f4650I);
        if (!c1351g2.f4652K.f4743d && C6446a.m11055b(this.f3641p, j8)) {
            ((C1660z) m2908a).f5785T.m2961f(c1351g2, false);
            c1351g2.m2858V();
            return false;
        }
        this.f4714G.f4796f = false;
        C5707d m2882v = c1351g2.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                ((C1351G) objArr[i9]).f4652K.f4757r.f4714G.f4793c = false;
                i9++;
            } while (i9 < i8);
        }
        this.f4731u = true;
        long j9 = c1360p.m2933a().f3640o;
        m2122m0(j8);
        if (c1360p.f4742c != 5) {
            AbstractC5779a.m9577U("layout state is not idle before measure starts");
            throw null;
        }
        c1360p.f4742c = 1;
        c1360p.f4743d = false;
        c1360p.f4759t = j8;
        C1399o0 snapshotObserver = ((C1660z) AbstractC1354J.m2908a(c1351g2)).getSnapshotObserver();
        snapshotObserver.m3095a(c1351g2, snapshotObserver.f4904c, c1360p.f4760u);
        if (c1360p.f4742c == 1) {
            c1360p.f4744e = true;
            c1360p.f4745f = true;
            c1360p.f4742c = 5;
        }
        if (C6457l.m11147a(c1360p.m2933a().f3640o, j9) && c1360p.m2933a().f3638m == this.f3638m && c1360p.m2933a().f3639n == this.f3639n) {
            z8 = false;
        }
        m2121h0(AbstractC3487a.m6332g(c1360p.m2933a().f3638m, c1360p.m2933a().f3639n));
        return z8;
    }
}
