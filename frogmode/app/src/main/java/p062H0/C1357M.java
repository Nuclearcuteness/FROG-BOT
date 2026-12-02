package p062H0;

import p004A3.C0109A;
import p008B.AbstractC0203L;
import p044F0.AbstractC1007U;
import p044F0.C1037n;
import p044F0.InterfaceC0996I;
import p070I0.C1660z;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p244c1.C6454i;
import p385s0.C10849c;
import p407v.AbstractC11375i;

/* renamed from: H0.M */
/* loaded from: classes.dex */
public final class C1357M extends AbstractC1007U implements InterfaceC0996I, InterfaceC1372b, InterfaceC1369Z {

    /* renamed from: A */
    public InterfaceC5042c f4688A;

    /* renamed from: B */
    public C10849c f4689B;

    /* renamed from: C */
    public boolean f4690C;

    /* renamed from: G */
    public boolean f4694G;

    /* renamed from: I */
    public Object f4696I;

    /* renamed from: J */
    public boolean f4697J;

    /* renamed from: K */
    public final /* synthetic */ C1360P f4698K;

    /* renamed from: r */
    public boolean f4699r;

    /* renamed from: v */
    public boolean f4703v;

    /* renamed from: w */
    public boolean f4704w;

    /* renamed from: x */
    public boolean f4705x;

    /* renamed from: y */
    public C6446a f4706y;

    /* renamed from: s */
    public int f4700s = Integer.MAX_VALUE;

    /* renamed from: t */
    public int f4701t = Integer.MAX_VALUE;

    /* renamed from: u */
    public int f4702u = 3;

    /* renamed from: z */
    public long f4707z = 0;

    /* renamed from: D */
    public final C1361Q f4691D = new C1361Q(this);

    /* renamed from: E */
    public final C5707d f4692E = new C5707d(new C1357M[16]);

    /* renamed from: F */
    public boolean f4693F = true;

    /* renamed from: H */
    public boolean f4695H = true;

    public C1357M(C1360P c1360p) {
        this.f4698K = c1360p;
        this.f4696I = c1360p.f4757r.f4711D;
    }

    @Override // p062H0.InterfaceC1369Z
    /* renamed from: I */
    public final void mo2909I(boolean z8) {
        AbstractC1365V mo2824I0;
        C1360P c1360p = this.f4698K;
        AbstractC1365V mo2824I02 = c1360p.m2933a().mo2824I0();
        if (Boolean.valueOf(z8).equals(mo2824I02 != null ? Boolean.valueOf(mo2824I02.f4767r) : null) || (mo2824I0 = c1360p.m2933a().mo2824I0()) == null) {
            return;
        }
        mo2824I0.f4767r = z8;
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: O */
    public final int mo2097O(int i8) {
        m2919q0();
        AbstractC1365V mo2824I0 = this.f4698K.m2933a().mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        return mo2824I0.mo2097O(i8);
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: S */
    public final void mo2910S() {
        C1351G.m2838R(this.f4698K.f4740a, false, 7);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: U */
    public final int mo2098U(int i8) {
        m2919q0();
        AbstractC1365V mo2824I0 = this.f4698K.m2933a().mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        return mo2824I0.mo2098U(i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: W */
    public final int mo2099W(int i8) {
        m2919q0();
        AbstractC1365V mo2824I0 = this.f4698K.m2933a().mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        return mo2824I0.mo2099W(i8);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: Y */
    public final int mo2115Y(C1037n c1037n) {
        C1360P c1360p = this.f4698K;
        C1351G m2879s = c1360p.f4740a.m2879s();
        int i8 = m2879s != null ? m2879s.f4652K.f4742c : 0;
        C1361Q c1361q = this.f4691D;
        if (i8 == 2) {
            c1361q.f4793c = true;
        } else {
            C1351G m2879s2 = c1360p.f4740a.m2879s();
            if ((m2879s2 != null ? m2879s2.f4652K.f4742c : 0) == 4) {
                c1361q.f4794d = true;
            }
        }
        this.f4703v = true;
        AbstractC1365V mo2824I0 = c1360p.m2933a().mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        int mo2115Y = mo2824I0.mo2115Y(c1037n);
        this.f4703v = false;
        return mo2115Y;
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: Z */
    public final int mo2116Z() {
        AbstractC1365V mo2824I0 = this.f4698K.m2933a().mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        return mo2824I0.mo2116Z();
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: a0 */
    public final int mo2117a0() {
        AbstractC1365V mo2824I0 = this.f4698K.m2933a().mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        return mo2824I0.mo2117a0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r1 != null ? r1.f4652K.f4742c : 0) == 4) goto L14;
     */
    @Override // p044F0.InterfaceC0996I
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1007U mo2100d(long j8) {
        C1360P c1360p = this.f4698K;
        C1351G m2879s = c1360p.f4740a.m2879s();
        int i8 = m2879s != null ? m2879s.f4652K.f4742c : 0;
        int i9 = 2;
        C1351G c1351g = c1360p.f4740a;
        if (i8 != 2) {
            C1351G m2879s2 = c1351g.m2879s();
        }
        c1360p.f4741b = false;
        C1351G m2879s3 = c1351g.m2879s();
        if (m2879s3 == null) {
            this.f4702u = 3;
        } else {
            if (this.f4702u != 3 && !c1351g.f4650I) {
                AbstractC5779a.m9577U("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            C1360P c1360p2 = m2879s3.f4652K;
            int m18602c = AbstractC11375i.m18602c(c1360p2.f4742c);
            if (m18602c == 0 || m18602c == 1) {
                i9 = 1;
            } else if (m18602c != 2 && m18602c != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0203L.m497B(c1360p2.f4742c)));
            }
            this.f4702u = i9;
        }
        if (c1351g.f4662U == 3) {
            c1351g.m2866c();
        }
        m2923t0(j8);
        return this;
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: e */
    public final int mo2101e(int i8) {
        m2919q0();
        AbstractC1365V mo2824I0 = this.f4698K.m2933a().mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        return mo2824I0.mo2101e(i8);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: e0 */
    public final void mo2119e0(long j8, float f8, InterfaceC5042c interfaceC5042c) {
        m2922s0(j8, interfaceC5042c, null);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: g0 */
    public final void mo2120g0(long j8, float f8, C10849c c10849c) {
        m2922s0(j8, null, c10849c);
    }

    @Override // p044F0.AbstractC1007U, p044F0.InterfaceC0996I
    /* renamed from: h */
    public final Object mo2102h() {
        return this.f4696I;
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: k */
    public final C1410u mo2911k() {
        return (C1410u) this.f4698K.f4740a.f4651J.f4808c;
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: l */
    public final AbstractC1370a mo2912l() {
        return this.f4691D;
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: n */
    public final void mo2913n(C0109A c0109a) {
        C5707d m2882v = this.f4698K.f4740a.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1357M c1357m = ((C1351G) objArr[i9]).f4652K.f4758s;
                AbstractC5444k.m9025e(c1357m);
                c0109a.mo350c(c1357m);
                i9++;
            } while (i9 < i8);
        }
    }

    /* renamed from: n0 */
    public final void m2914n0() {
        boolean z8 = this.f4690C;
        this.f4690C = true;
        C1360P c1360p = this.f4698K;
        if (!z8 && c1360p.f4746g) {
            C1351G.m2838R(c1360p.f4740a, true, 6);
        }
        C5707d m2882v = c1360p.f4740a.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g = (C1351G) objArr[i9];
                C1357M c1357m = c1351g.f4652K.f4758s;
                if (c1357m == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                }
                if (c1357m.f4701t != Integer.MAX_VALUE) {
                    c1357m.m2914n0();
                    C1351G.m2840U(c1351g);
                }
                i9++;
            } while (i9 < i8);
        }
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: o */
    public final InterfaceC1372b mo2915o() {
        C1360P c1360p;
        C1351G m2879s = this.f4698K.f4740a.m2879s();
        if (m2879s == null || (c1360p = m2879s.f4652K) == null) {
            return null;
        }
        return c1360p.f4758s;
    }

    /* renamed from: o0 */
    public final void m2916o0() {
        if (this.f4690C) {
            int i8 = 0;
            this.f4690C = false;
            C5707d m2882v = this.f4698K.f4740a.m2882v();
            int i9 = m2882v.f22632o;
            if (i9 > 0) {
                Object[] objArr = m2882v.f22630m;
                do {
                    C1357M c1357m = ((C1351G) objArr[i8]).f4652K.f4758s;
                    AbstractC5444k.m9025e(c1357m);
                    c1357m.m2916o0();
                    i8++;
                } while (i8 < i9);
            }
        }
    }

    /* renamed from: p0 */
    public final void m2917p0() {
        C5707d m2882v;
        int i8;
        C1360P c1360p = this.f4698K;
        if (c1360p.f4756q <= 0 || (i8 = (m2882v = c1360p.f4740a.m2882v()).f22632o) <= 0) {
            return;
        }
        Object[] objArr = m2882v.f22630m;
        int i9 = 0;
        do {
            C1351G c1351g = (C1351G) objArr[i9];
            C1360P c1360p2 = c1351g.f4652K;
            if ((c1360p2.f4754o || c1360p2.f4755p) && !c1360p2.f4747h) {
                c1351g.m2856Q(false);
            }
            C1357M c1357m = c1360p2.f4758s;
            if (c1357m != null) {
                c1357m.m2917p0();
            }
            i9++;
        } while (i9 < i8);
    }

    @Override // p062H0.InterfaceC1372b
    /* renamed from: q */
    public final void mo2918q() {
        C5707d m2882v;
        int i8;
        this.f4694G = true;
        C1361Q c1361q = this.f4691D;
        c1361q.m2978i();
        C1360P c1360p = this.f4698K;
        boolean z8 = c1360p.f4747h;
        C1351G c1351g = c1360p.f4740a;
        if (z8 && (i8 = (m2882v = c1351g.m2882v()).f22632o) > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g2 = (C1351G) objArr[i9];
                if (c1351g2.f4652K.f4746g && c1351g2.m2877q() == 1) {
                    C1360P c1360p2 = c1351g2.f4652K;
                    C1357M c1357m = c1360p2.f4758s;
                    AbstractC5444k.m9025e(c1357m);
                    C1357M c1357m2 = c1360p2.f4758s;
                    C6446a c6446a = c1357m2 != null ? c1357m2.f4706y : null;
                    AbstractC5444k.m9025e(c6446a);
                    if (c1357m.m2923t0(c6446a.f25979a)) {
                        C1351G.m2838R(c1351g, false, 7);
                    }
                }
                i9++;
            } while (i9 < i8);
        }
        C1408t c1408t = mo2911k().f4922X;
        AbstractC5444k.m9025e(c1408t);
        if (c1360p.f4748i || (!this.f4703v && !c1408t.f4769t && c1360p.f4747h)) {
            c1360p.f4747h = false;
            int i10 = c1360p.f4742c;
            c1360p.f4742c = 4;
            InterfaceC1395m0 m2908a = AbstractC1354J.m2908a(c1351g);
            c1360p.m2939g(false);
            C1399o0 snapshotObserver = ((C1660z) m2908a).getSnapshotObserver();
            C1355K c1355k = new C1355K(this, c1408t, c1360p, 0);
            snapshotObserver.getClass();
            if (c1351g.f4667p != null) {
                snapshotObserver.m3095a(c1351g, snapshotObserver.f4909h, c1355k);
            } else {
                snapshotObserver.m3095a(c1351g, snapshotObserver.f4906e, c1355k);
            }
            c1360p.f4742c = i10;
            if (c1360p.f4754o && c1408t.f4769t) {
                requestLayout();
            }
            c1360p.f4748i = false;
        }
        if (c1361q.f4794d) {
            c1361q.f4795e = true;
        }
        if (c1361q.f4792b && c1361q.m2975f()) {
            c1361q.m2977h();
        }
        this.f4694G = false;
    }

    /* renamed from: q0 */
    public final void m2919q0() {
        int i8;
        C1360P c1360p = this.f4698K;
        C1351G.m2838R(c1360p.f4740a, false, 7);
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
    /* renamed from: r */
    public final boolean mo2920r() {
        return this.f4690C;
    }

    /* renamed from: r0 */
    public final void m2921r0() {
        C1360P c1360p;
        int i8;
        this.f4697J = true;
        C1351G m2879s = this.f4698K.f4740a.m2879s();
        if (!this.f4690C) {
            m2914n0();
            if (this.f4699r && m2879s != null) {
                m2879s.m2856Q(false);
            }
        }
        if (m2879s == null) {
            this.f4701t = 0;
        } else if (!this.f4699r && ((i8 = (c1360p = m2879s.f4652K).f4742c) == 3 || i8 == 4)) {
            if (this.f4701t != Integer.MAX_VALUE) {
                AbstractC5779a.m9577U("Place was called on a node which was placed already");
                throw null;
            }
            int i9 = c1360p.f4749j;
            this.f4701t = i9;
            c1360p.f4749j = i9 + 1;
        }
        mo2918q();
    }

    @Override // p062H0.InterfaceC1372b
    public final void requestLayout() {
        this.f4698K.f4740a.m2856Q(false);
    }

    /* renamed from: s0 */
    public final void m2922s0(long j8, InterfaceC5042c interfaceC5042c, C10849c c10849c) {
        C1360P c1360p = this.f4698K;
        if (c1360p.f4740a.f4661T) {
            AbstractC5779a.m9576T("place is called on a deactivated node");
            throw null;
        }
        c1360p.f4742c = 4;
        this.f4704w = true;
        this.f4697J = false;
        if (!C6454i.m11108b(j8, this.f4707z)) {
            if (c1360p.f4755p || c1360p.f4754o) {
                c1360p.f4747h = true;
            }
            m2917p0();
        }
        C1351G c1351g = c1360p.f4740a;
        InterfaceC1395m0 m2908a = AbstractC1354J.m2908a(c1351g);
        if (c1360p.f4747h || !this.f4690C) {
            c1360p.m2938f(false);
            this.f4691D.f4797g = false;
            C1399o0 snapshotObserver = ((C1660z) m2908a).getSnapshotObserver();
            C1356L c1356l = new C1356L(c1360p, m2908a, j8);
            snapshotObserver.getClass();
            if (c1351g.f4667p != null) {
                snapshotObserver.m3095a(c1351g, snapshotObserver.f4908g, c1356l);
            } else {
                snapshotObserver.m3095a(c1351g, snapshotObserver.f4907f, c1356l);
            }
        } else {
            AbstractC1365V mo2824I0 = c1360p.m2933a().mo2824I0();
            AbstractC5444k.m9025e(mo2824I0);
            mo2824I0.m2952A0(C6454i.m11110d(j8, mo2824I0.f3642q));
            m2921r0();
        }
        this.f4707z = j8;
        this.f4688A = interfaceC5042c;
        this.f4689B = c10849c;
        c1360p.f4742c = 5;
    }

    /* renamed from: t0 */
    public final boolean m2923t0(long j8) {
        C1360P c1360p = this.f4698K;
        C1351G c1351g = c1360p.f4740a;
        if (c1351g.f4661T) {
            AbstractC5779a.m9576T("measure is called on a deactivated node");
            throw null;
        }
        C1351G m2879s = c1351g.m2879s();
        C1351G c1351g2 = c1360p.f4740a;
        c1351g2.f4650I = c1351g2.f4650I || (m2879s != null && m2879s.f4650I);
        if (!c1351g2.f4652K.f4746g) {
            C6446a c6446a = this.f4706y;
            if (c6446a == null ? false : C6446a.m11055b(c6446a.f25979a, j8)) {
                C1660z c1660z = c1351g2.f4673v;
                if (c1660z != null) {
                    c1660z.f5785T.m2961f(c1351g2, true);
                }
                c1351g2.m2858V();
                return false;
            }
        }
        this.f4706y = new C6446a(j8);
        m2122m0(j8);
        this.f4691D.f4796f = false;
        C5707d m2882v = c1351g2.m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1357M c1357m = ((C1351G) objArr[i9]).f4652K.f4758s;
                AbstractC5444k.m9025e(c1357m);
                c1357m.f4691D.f4793c = false;
                i9++;
            } while (i9 < i8);
        }
        long m6332g = this.f4705x ? this.f3640o : AbstractC3487a.m6332g(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f4705x = true;
        AbstractC1365V mo2824I0 = c1360p.m2933a().mo2824I0();
        if (!(mo2824I0 != null)) {
            AbstractC5779a.m9577U("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        c1360p.f4742c = 2;
        c1360p.f4746g = false;
        C1399o0 snapshotObserver = ((C1660z) AbstractC1354J.m2908a(c1351g2)).getSnapshotObserver();
        C1359O c1359o = new C1359O(c1360p, j8, 0);
        snapshotObserver.getClass();
        if (c1351g2.f4667p != null) {
            snapshotObserver.m3095a(c1351g2, snapshotObserver.f4903b, c1359o);
        } else {
            snapshotObserver.m3095a(c1351g2, snapshotObserver.f4904c, c1359o);
        }
        c1360p.f4747h = true;
        c1360p.f4748i = true;
        if (AbstractC1382g.m3012m(c1351g2)) {
            c1360p.f4744e = true;
            c1360p.f4745f = true;
        } else {
            c1360p.f4743d = true;
        }
        c1360p.f4742c = 5;
        m2121h0(AbstractC3487a.m6332g(mo2824I0.f3638m, mo2824I0.f3639n));
        return (((int) (m6332g >> 32)) == mo2824I0.f3638m && ((int) (4294967295L & m6332g)) == mo2824I0.f3639n) ? false : true;
    }
}
