package p062H0;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import p001A0.C0020b;
import p004A3.C0109A;
import p008B.AbstractC0203L;
import p009B0.C0273D;
import p043F.C0972k;
import p044F0.C0993F;
import p044F0.InterfaceC0997J;
import p070I0.C1660z;
import p070I0.InterfaceC1614j1;
import p095L.C2770w;
import p121O0.AbstractC3225m;
import p121O0.C3223k;
import p169T7.AbstractC4587d;
import p188W.C5167w;
import p188W.InterfaceC5141j;
import p188W.InterfaceC5169x;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p206Y.C5704a;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6494c;
import p247c4.C6496e;
import p247c4.C6505n;
import p269f1.AbstractC7080g;
import p269f1.C7075b;
import p295i0.AbstractC7737p;
import p295i0.C7732k;
import p295i0.C7735n;
import p295i0.InterfaceC7736o;
import p295i0.InterfaceC7738q;
import p333m0.C10099c;
import p359p0.C10516Y;
import p359p0.InterfaceC10545u;
import p385s0.C10849c;
import p407v.AbstractC11375i;

/* renamed from: H0.G */
/* loaded from: classes.dex */
public final class C1351G implements InterfaceC5141j, InterfaceC1397n0, InterfaceC1392l {

    /* renamed from: W */
    public static final C1348D f4639W = new C1348D("Undefined intrinsics block and it is required");

    /* renamed from: X */
    public static final C1347C f4640X = new C1347C();

    /* renamed from: Y */
    public static final C1346B f4641Y = new C1346B(0);

    /* renamed from: A */
    public final C5707d f4642A;

    /* renamed from: B */
    public boolean f4643B;

    /* renamed from: C */
    public InterfaceC0997J f4644C;

    /* renamed from: D */
    public C2770w f4645D;

    /* renamed from: E */
    public InterfaceC6447b f4646E;

    /* renamed from: F */
    public EnumC6458m f4647F;

    /* renamed from: G */
    public InterfaceC1614j1 f4648G;

    /* renamed from: H */
    public InterfaceC5169x f4649H;

    /* renamed from: I */
    public boolean f4650I;

    /* renamed from: J */
    public final C1373b0 f4651J;

    /* renamed from: K */
    public final C1360P f4652K;

    /* renamed from: L */
    public C0993F f4653L;

    /* renamed from: M */
    public AbstractC1383g0 f4654M;

    /* renamed from: N */
    public boolean f4655N;

    /* renamed from: O */
    public InterfaceC7738q f4656O;

    /* renamed from: P */
    public InterfaceC7738q f4657P;

    /* renamed from: Q */
    public C7075b f4658Q;

    /* renamed from: R */
    public C0273D f4659R;

    /* renamed from: S */
    public boolean f4660S;

    /* renamed from: T */
    public boolean f4661T;

    /* renamed from: U */
    public int f4662U;

    /* renamed from: V */
    public int f4663V;

    /* renamed from: m */
    public final boolean f4664m;

    /* renamed from: n */
    public int f4665n;

    /* renamed from: o */
    public int f4666o;

    /* renamed from: p */
    public C1351G f4667p;

    /* renamed from: q */
    public int f4668q;

    /* renamed from: r */
    public final C6494c f4669r;

    /* renamed from: s */
    public C5707d f4670s;

    /* renamed from: t */
    public boolean f4671t;

    /* renamed from: u */
    public C1351G f4672u;

    /* renamed from: v */
    public C1660z f4673v;

    /* renamed from: w */
    public AbstractC7080g f4674w;

    /* renamed from: x */
    public int f4675x;

    /* renamed from: y */
    public boolean f4676y;

    /* renamed from: z */
    public C3223k f4677z;

    public C1351G(int i8) {
        this(AbstractC3225m.f11625a.addAndGet(1), (i8 & 1) == 0);
    }

    /* renamed from: M */
    public static boolean m2837M(C1351G c1351g) {
        C1358N c1358n = c1351g.f4652K.f4757r;
        return c1351g.m2852L(c1358n.f4731u ? new C6446a(c1358n.f3641p) : null);
    }

    /* renamed from: R */
    public static void m2838R(C1351G c1351g, boolean z8, int i8) {
        C1351G m2879s;
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        boolean z9 = (i8 & 2) != 0;
        boolean z10 = (i8 & 4) != 0;
        if (c1351g.f4667p == null) {
            AbstractC5779a.m9577U("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        C1660z c1660z = c1351g.f4673v;
        if (c1660z == null || c1351g.f4676y || c1351g.f4664m) {
            return;
        }
        c1660z.m3576C(c1351g, true, z8, z9);
        if (z10) {
            C1357M c1357m = c1351g.f4652K.f4758s;
            AbstractC5444k.m9025e(c1357m);
            C1360P c1360p = c1357m.f4698K;
            C1351G m2879s2 = c1360p.f4740a.m2879s();
            int i9 = c1360p.f4740a.f4662U;
            if (m2879s2 == null || i9 == 3) {
                return;
            }
            while (m2879s2.f4662U == i9 && (m2879s = m2879s2.m2879s()) != null) {
                m2879s2 = m2879s;
            }
            int m18602c = AbstractC11375i.m18602c(i9);
            if (m18602c == 0) {
                if (m2879s2.f4667p != null) {
                    m2838R(m2879s2, z8, 6);
                    return;
                } else {
                    m2839T(m2879s2, z8, 6);
                    return;
                }
            }
            if (m18602c != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (m2879s2.f4667p != null) {
                m2879s2.m2856Q(z8);
            } else {
                m2879s2.m2857S(z8);
            }
        }
    }

    /* renamed from: T */
    public static void m2839T(C1351G c1351g, boolean z8, int i8) {
        C1660z c1660z;
        C1351G m2879s;
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        boolean z9 = (i8 & 2) != 0;
        boolean z10 = (i8 & 4) != 0;
        if (c1351g.f4676y || c1351g.f4664m || (c1660z = c1351g.f4673v) == null) {
            return;
        }
        c1660z.m3576C(c1351g, false, z8, z9);
        if (z10) {
            C1360P c1360p = c1351g.f4652K.f4757r.f4727T;
            C1351G m2879s2 = c1360p.f4740a.m2879s();
            int i9 = c1360p.f4740a.f4662U;
            if (m2879s2 == null || i9 == 3) {
                return;
            }
            while (m2879s2.f4662U == i9 && (m2879s = m2879s2.m2879s()) != null) {
                m2879s2 = m2879s;
            }
            int m18602c = AbstractC11375i.m18602c(i9);
            if (m18602c == 0) {
                m2839T(m2879s2, z8, 6);
            } else {
                if (m18602c != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                m2879s2.m2857S(z8);
            }
        }
    }

    /* renamed from: U */
    public static void m2840U(C1351G c1351g) {
        int i8 = AbstractC1350F.f4638a[AbstractC11375i.m18602c(c1351g.f4652K.f4742c)];
        C1360P c1360p = c1351g.f4652K;
        if (i8 != 1) {
            throw new IllegalStateException("Unexpected state ".concat(AbstractC0203L.m497B(c1360p.f4742c)));
        }
        if (c1360p.f4746g) {
            m2838R(c1351g, true, 6);
            return;
        }
        if (c1360p.f4747h) {
            c1351g.m2856Q(true);
        }
        if (c1360p.f4743d) {
            m2839T(c1351g, true, 6);
        } else if (c1360p.f4744e) {
            c1351g.m2857S(true);
        }
    }

    /* renamed from: A */
    public final void m2841A() {
        C1373b0 c1373b0 = this.f4651J;
        AbstractC1383g0 abstractC1383g0 = (AbstractC1383g0) c1373b0.f4809d;
        C1410u c1410u = (C1410u) c1373b0.f4808c;
        while (abstractC1383g0 != c1410u) {
            AbstractC5444k.m9026f(abstractC1383g0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C1345A c1345a = (C1345A) abstractC1383g0;
            InterfaceC1393l0 interfaceC1393l0 = c1345a.f4872P;
            if (interfaceC1393l0 != null) {
                interfaceC1393l0.invalidate();
            }
            abstractC1383g0 = c1345a.f4875y;
        }
        InterfaceC1393l0 interfaceC1393l02 = ((C1410u) c1373b0.f4808c).f4872P;
        if (interfaceC1393l02 != null) {
            interfaceC1393l02.invalidate();
        }
    }

    /* renamed from: B */
    public final void m2842B() {
        if (this.f4667p != null) {
            m2838R(this, false, 7);
        } else {
            m2839T(this, false, 7);
        }
    }

    /* renamed from: C */
    public final void m2843C() {
        this.f4677z = null;
        ((C1660z) AbstractC1354J.m2908a(this)).m3578E();
    }

    /* renamed from: D */
    public final void m2844D() {
        C1351G c1351g;
        if (this.f4668q > 0) {
            this.f4671t = true;
        }
        if (!this.f4664m || (c1351g = this.f4672u) == null) {
            return;
        }
        c1351g.m2844D();
    }

    /* renamed from: E */
    public final boolean m2845E() {
        return this.f4673v != null;
    }

    /* renamed from: F */
    public final boolean m2846F() {
        return this.f4652K.f4757r.f4712E;
    }

    /* renamed from: G */
    public final Boolean m2847G() {
        C1357M c1357m = this.f4652K.f4758s;
        if (c1357m != null) {
            return Boolean.valueOf(c1357m.f4690C);
        }
        return null;
    }

    /* renamed from: H */
    public final void m2848H() {
        C1351G m2879s;
        if (this.f4662U == 3) {
            m2867f();
        }
        C1357M c1357m = this.f4652K.f4758s;
        AbstractC5444k.m9025e(c1357m);
        try {
            c1357m.f4699r = true;
            if (!c1357m.f4704w) {
                AbstractC5779a.m9577U("replace() called on item that was not placed");
                throw null;
            }
            c1357m.f4697J = false;
            boolean z8 = c1357m.f4690C;
            c1357m.m2922s0(c1357m.f4707z, c1357m.f4688A, c1357m.f4689B);
            if (z8 && !c1357m.f4697J && (m2879s = c1357m.f4698K.f4740a.m2879s()) != null) {
                m2879s.m2856Q(false);
            }
        } finally {
            c1357m.f4699r = false;
        }
    }

    /* renamed from: I */
    public final void m2849I(int i8, int i9, int i10) {
        if (i8 == i9) {
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = i8 > i9 ? i8 + i11 : i8;
            int i13 = i8 > i9 ? i9 + i11 : (i9 + i10) - 2;
            C6494c c6494c = this.f4669r;
            Object m9514n = ((C5707d) c6494c.f26220m).m9514n(i12);
            C0020b c0020b = (C0020b) c6494c.f26221n;
            c0020b.mo15a();
            ((C5707d) c6494c.f26220m).m9501a(i13, (C1351G) m9514n);
            c0020b.mo15a();
        }
        m2851K();
        m2844D();
        m2842B();
    }

    /* renamed from: J */
    public final void m2850J(C1351G c1351g) {
        if (c1351g.f4652K.f4753n > 0) {
            this.f4652K.m2934b(r0.f4753n - 1);
        }
        if (this.f4673v != null) {
            c1351g.m2869i();
        }
        c1351g.f4672u = null;
        ((AbstractC1383g0) c1351g.f4651J.f4809d).f4876z = null;
        if (c1351g.f4664m) {
            this.f4668q--;
            C5707d c5707d = (C5707d) c1351g.f4669r.f26220m;
            int i8 = c5707d.f22632o;
            if (i8 > 0) {
                Object[] objArr = c5707d.f22630m;
                int i9 = 0;
                do {
                    ((AbstractC1383g0) ((C1351G) objArr[i9]).f4651J.f4809d).f4876z = null;
                    i9++;
                } while (i9 < i8);
            }
        }
        m2844D();
        m2851K();
    }

    /* renamed from: K */
    public final void m2851K() {
        if (!this.f4664m) {
            this.f4643B = true;
            return;
        }
        C1351G m2879s = m2879s();
        if (m2879s != null) {
            m2879s.m2851K();
        }
    }

    /* renamed from: L */
    public final boolean m2852L(C6446a c6446a) {
        if (c6446a == null) {
            return false;
        }
        if (this.f4662U == 3) {
            m2866c();
        }
        return this.f4652K.f4757r.m2932v0(c6446a.f25979a);
    }

    /* renamed from: N */
    public final void m2853N() {
        C6494c c6494c = this.f4669r;
        int i8 = ((C5707d) c6494c.f26220m).f22632o;
        while (true) {
            i8--;
            C5707d c5707d = (C5707d) c6494c.f26220m;
            if (-1 >= i8) {
                c5707d.m9507g();
                ((C0020b) c6494c.f26221n).mo15a();
                return;
            }
            m2850J((C1351G) c5707d.f22630m[i8]);
        }
    }

    /* renamed from: O */
    public final void m2854O(int i8, int i9) {
        if (i9 < 0) {
            AbstractC5779a.m9576T("count (" + i9 + ") must be greater than 0");
            throw null;
        }
        int i10 = (i9 + i8) - 1;
        if (i8 > i10) {
            return;
        }
        while (true) {
            C6494c c6494c = this.f4669r;
            m2850J((C1351G) ((C5707d) c6494c.f26220m).f22630m[i10]);
            Object m9514n = ((C5707d) c6494c.f26220m).m9514n(i10);
            ((C0020b) c6494c.f26221n).mo15a();
            if (i10 == i8) {
                return;
            } else {
                i10--;
            }
        }
    }

    /* renamed from: P */
    public final void m2855P() {
        C1351G m2879s;
        if (this.f4662U == 3) {
            m2867f();
        }
        C1358N c1358n = this.f4652K.f4757r;
        c1358n.getClass();
        try {
            c1358n.f4728r = true;
            if (!c1358n.f4732v) {
                AbstractC5779a.m9577U("replace called on unplaced item");
                throw null;
            }
            boolean z8 = c1358n.f4712E;
            c1358n.m2930t0(c1358n.f4735y, c1358n.f4709B, c1358n.f4736z, c1358n.f4708A);
            if (z8 && !c1358n.f4720M && (m2879s = c1358n.f4727T.f4740a.m2879s()) != null) {
                m2879s.m2857S(false);
            }
        } finally {
            c1358n.f4728r = false;
        }
    }

    /* renamed from: Q */
    public final void m2856Q(boolean z8) {
        C1660z c1660z;
        if (this.f4664m || (c1660z = this.f4673v) == null) {
            return;
        }
        c1660z.m3577D(this, true, z8);
    }

    /* renamed from: S */
    public final void m2857S(boolean z8) {
        C1660z c1660z;
        if (this.f4664m || (c1660z = this.f4673v) == null) {
            return;
        }
        c1660z.m3577D(this, false, z8);
    }

    /* renamed from: V */
    public final void m2858V() {
        C5707d m2882v = m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g = (C1351G) objArr[i9];
                int i10 = c1351g.f4663V;
                c1351g.f4662U = i10;
                if (i10 != 3) {
                    c1351g.m2858V();
                }
                i9++;
            } while (i9 < i8);
        }
    }

    /* renamed from: W */
    public final void m2859W(InterfaceC6447b interfaceC6447b) {
        if (AbstractC5444k.m9023c(this.f4646E, interfaceC6447b)) {
            return;
        }
        this.f4646E = interfaceC6447b;
        m2842B();
        C1351G m2879s = m2879s();
        if (m2879s != null) {
            m2879s.m2885y();
        }
        m2841A();
        for (AbstractC7737p abstractC7737p = (AbstractC7737p) this.f4651J.f4811f; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
            if ((abstractC7737p.f31627o & 16) != 0) {
                ((InterfaceC1405r0) abstractC7737p).mo634l();
            } else if (abstractC7737p instanceof C10099c) {
                ((C10099c) abstractC7737p).m16031y0();
            }
        }
    }

    /* renamed from: X */
    public final void m2860X(C1351G c1351g) {
        if (AbstractC5444k.m9023c(c1351g, this.f4667p)) {
            return;
        }
        this.f4667p = c1351g;
        if (c1351g != null) {
            C1360P c1360p = this.f4652K;
            if (c1360p.f4758s == null) {
                c1360p.f4758s = new C1357M(c1360p);
            }
            C1373b0 c1373b0 = this.f4651J;
            AbstractC1383g0 abstractC1383g0 = ((C1410u) c1373b0.f4808c).f4875y;
            for (AbstractC1383g0 abstractC1383g02 = (AbstractC1383g0) c1373b0.f4809d; !AbstractC5444k.m9023c(abstractC1383g02, abstractC1383g0) && abstractC1383g02 != null; abstractC1383g02 = abstractC1383g02.f4875y) {
                abstractC1383g02.mo2823F0();
            }
        }
        m2842B();
    }

    /* renamed from: Y */
    public final void m2861Y(InterfaceC0997J interfaceC0997J) {
        if (AbstractC5444k.m9023c(this.f4644C, interfaceC0997J)) {
            return;
        }
        this.f4644C = interfaceC0997J;
        C2770w c2770w = this.f4645D;
        if (c2770w != null) {
            c2770w.m5044K(interfaceC0997J);
        }
        m2842B();
    }

    /* renamed from: Z */
    public final void m2862Z(InterfaceC7738q interfaceC7738q) {
        if (!(!this.f4664m || this.f4656O == C7735n.f31624m)) {
            AbstractC5779a.m9576T("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (this.f4661T) {
            AbstractC5779a.m9576T("modifier is updated when deactivated");
            throw null;
        }
        if (m2845E()) {
            m2863a(interfaceC7738q);
        } else {
            this.f4657P = interfaceC7738q;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [i0.p] */
    /* renamed from: a */
    public final void m2863a(InterfaceC7738q interfaceC7738q) {
        boolean z8;
        C5707d c5707d;
        C1373b0 c1373b0;
        this.f4656O = interfaceC7738q;
        C1373b0 c1373b02 = this.f4651J;
        AbstractC7737p abstractC7737p = (AbstractC7737p) c1373b02.f4811f;
        AbstractC7737p abstractC7737p2 = AbstractC1377d0.f4820a;
        if (abstractC7737p == abstractC7737p2) {
            AbstractC5779a.m9577U("padChain called on already padded chain");
            throw null;
        }
        abstractC7737p.f31629q = abstractC7737p2;
        abstractC7737p2.f31630r = abstractC7737p;
        C5707d c5707d2 = (C5707d) c1373b02.f4812g;
        int i8 = c5707d2 != null ? c5707d2.f22632o : 0;
        C5707d c5707d3 = (C5707d) c1373b02.f4813h;
        if (c5707d3 == null) {
            c5707d3 = new C5707d(new InterfaceC7736o[16]);
        }
        int i9 = c5707d3.f22632o;
        if (i9 < 16) {
            i9 = 16;
        }
        C5707d c5707d4 = new C5707d(new InterfaceC7738q[i9]);
        c5707d4.m9502b(interfaceC7738q);
        C0109A c0109a = null;
        while (true) {
            z8 = true;
            if (!c5707d4.m9512l()) {
                break;
            }
            InterfaceC7738q interfaceC7738q2 = (InterfaceC7738q) c5707d4.m9514n(c5707d4.f22632o - 1);
            if (interfaceC7738q2 instanceof C7732k) {
                C7732k c7732k = (C7732k) interfaceC7738q2;
                c5707d4.m9502b(c7732k.f31621n);
                c5707d4.m9502b(c7732k.f31620m);
            } else if (interfaceC7738q2 instanceof InterfaceC7736o) {
                c5707d3.m9502b(interfaceC7738q2);
            } else {
                if (c0109a == null) {
                    c0109a = new C0109A(8, c5707d3);
                }
                interfaceC7738q2.mo485l(c0109a);
                c0109a = c0109a;
            }
        }
        int i10 = c5707d3.f22632o;
        C1411u0 c1411u0 = (C1411u0) c1373b02.f4810e;
        C1351G c1351g = (C1351G) c1373b02.f4807b;
        if (i10 == i8) {
            AbstractC7737p abstractC7737p3 = abstractC7737p2.f31630r;
            int i11 = 0;
            while (true) {
                if (abstractC7737p3 == null || i11 >= i8) {
                    break;
                }
                if (c5707d2 == null) {
                    AbstractC5779a.m9578V("expected prior modifier list to be non-empty");
                    throw null;
                }
                InterfaceC7736o interfaceC7736o = (InterfaceC7736o) c5707d2.f22630m[i11];
                InterfaceC7736o interfaceC7736o2 = (InterfaceC7736o) c5707d3.f22630m[i11];
                char c6 = AbstractC5444k.m9023c(interfaceC7736o, interfaceC7736o2) ? (char) 2 : interfaceC7736o.getClass() == interfaceC7736o2.getClass() ? (char) 1 : (char) 0;
                if (c6 == 0) {
                    abstractC7737p3 = abstractC7737p3.f31629q;
                    break;
                }
                if (c6 == 1) {
                    C1373b0.m2983l(interfaceC7736o, interfaceC7736o2, abstractC7737p3);
                }
                abstractC7737p3 = abstractC7737p3.f31630r;
                i11++;
            }
            if (i11 >= i8) {
                c1373b02 = c1373b02;
                c5707d = c5707d3;
                c1373b0 = c1373b02;
                z8 = false;
            } else {
                if (c5707d2 == null) {
                    AbstractC5779a.m9578V("expected prior modifier list to be non-empty");
                    throw null;
                }
                if (abstractC7737p3 == null) {
                    AbstractC5779a.m9578V("structuralUpdate requires a non-null tail");
                    throw null;
                }
                AbstractC7737p abstractC7737p4 = abstractC7737p3;
                c1373b0 = c1373b02;
                c5707d = c5707d3;
                c1373b0.m2990j(i11, c5707d2, c5707d, abstractC7737p4, !(c1351g.f4657P != null));
            }
        } else {
            c5707d = c5707d3;
            InterfaceC7738q interfaceC7738q3 = c1351g.f4657P;
            if (interfaceC7738q3 != null && i8 == 0) {
                for (int i12 = 0; i12 < c5707d.f22632o; i12++) {
                    abstractC7737p2 = C1373b0.m2981b((InterfaceC7736o) c5707d.f22630m[i12], abstractC7737p2);
                }
                AbstractC7737p abstractC7737p5 = c1411u0.f31629q;
                int i13 = 0;
                while (abstractC7737p5 != null && abstractC7737p5 != AbstractC1377d0.f4820a) {
                    int i14 = i13 | abstractC7737p5.f31627o;
                    abstractC7737p5.f31628p = i14;
                    abstractC7737p5 = abstractC7737p5.f31629q;
                    i13 = i14;
                }
                c1373b0 = c1373b02;
            } else if (i10 != 0) {
                if (c5707d2 == null) {
                    c5707d2 = new C5707d(new InterfaceC7736o[16]);
                }
                c1373b0 = c1373b02;
                c1373b0.m2990j(0, c5707d2, c5707d, abstractC7737p2, !(interfaceC7738q3 != null));
            } else {
                if (c5707d2 == null) {
                    AbstractC5779a.m9578V("expected prior modifier list to be non-empty");
                    throw null;
                }
                AbstractC7737p abstractC7737p6 = abstractC7737p2.f31630r;
                for (int i15 = 0; abstractC7737p6 != null && i15 < c5707d2.f22632o; i15++) {
                    abstractC7737p6 = C1373b0.m2982c(abstractC7737p6).f31630r;
                }
                C1351G m2879s = c1351g.m2879s();
                C1410u c1410u = m2879s != null ? (C1410u) m2879s.f4651J.f4808c : null;
                C1410u c1410u2 = (C1410u) c1373b02.f4808c;
                c1410u2.f4876z = c1410u;
                c1373b02.f4809d = c1410u2;
                c1373b0 = c1373b02;
                z8 = false;
            }
        }
        c1373b0.f4812g = c5707d;
        if (c5707d2 != null) {
            c5707d2.m9507g();
        } else {
            c5707d2 = null;
        }
        c1373b0.f4813h = c5707d2;
        C1375c0 c1375c0 = AbstractC1377d0.f4820a;
        ?? r3 = c1375c0.f31630r;
        if (r3 != 0) {
            c1411u0 = r3;
        }
        c1411u0.f31629q = null;
        c1375c0.f31630r = null;
        c1375c0.f31628p = -1;
        c1375c0.f31632t = null;
        if (c1411u0 == c1375c0) {
            AbstractC5779a.m9577U("trimChain did not update the head");
            throw null;
        }
        c1373b0.f4811f = c1411u0;
        if (z8) {
            c1373b0.m2991k();
        }
        this.f4652K.m2940h();
        if (this.f4667p == null && c1373b0.m2986f(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN)) {
            m2860X(this);
        }
    }

    /* renamed from: a0 */
    public final void m2864a0() {
        if (this.f4668q <= 0 || !this.f4671t) {
            return;
        }
        int i8 = 0;
        this.f4671t = false;
        C5707d c5707d = this.f4670s;
        if (c5707d == null) {
            c5707d = new C5707d(new C1351G[16]);
            this.f4670s = c5707d;
        }
        c5707d.m9507g();
        C5707d c5707d2 = (C5707d) this.f4669r.f26220m;
        int i9 = c5707d2.f22632o;
        if (i9 > 0) {
            Object[] objArr = c5707d2.f22630m;
            do {
                C1351G c1351g = (C1351G) objArr[i8];
                if (c1351g.f4664m) {
                    c5707d.m9503c(c5707d.f22632o, c1351g.m2882v());
                } else {
                    c5707d.m9502b(c1351g);
                }
                i8++;
            } while (i8 < i9);
        }
        C1360P c1360p = this.f4652K;
        c1360p.f4757r.f4716I = true;
        C1357M c1357m = c1360p.f4758s;
        if (c1357m != null) {
            c1357m.f4693F = true;
        }
    }

    /* renamed from: b */
    public final void m2865b(C1660z c1660z) {
        C1351G c1351g;
        if (!(this.f4673v == null)) {
            AbstractC5779a.m9577U("Cannot attach " + this + " as it already is attached.  Tree: " + m2868h(0));
            throw null;
        }
        C1351G c1351g2 = this.f4672u;
        if (c1351g2 != null && !AbstractC5444k.m9023c(c1351g2.f4673v, c1660z)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(c1660z);
            sb.append(") than the parent's owner(");
            C1351G m2879s = m2879s();
            sb.append(m2879s != null ? m2879s.f4673v : null);
            sb.append("). This tree: ");
            sb.append(m2868h(0));
            sb.append(" Parent tree: ");
            C1351G c1351g3 = this.f4672u;
            sb.append(c1351g3 != null ? c1351g3.m2868h(0) : null);
            AbstractC5779a.m9577U(sb.toString());
            throw null;
        }
        C1351G m2879s2 = m2879s();
        C1360P c1360p = this.f4652K;
        if (m2879s2 == null) {
            c1360p.f4757r.f4712E = true;
            C1357M c1357m = c1360p.f4758s;
            if (c1357m != null) {
                c1357m.f4690C = true;
            }
        }
        C1373b0 c1373b0 = this.f4651J;
        ((AbstractC1383g0) c1373b0.f4809d).f4876z = m2879s2 != null ? (C1410u) m2879s2.f4651J.f4808c : null;
        this.f4673v = c1660z;
        this.f4675x = (m2879s2 != null ? m2879s2.f4675x : -1) + 1;
        InterfaceC7738q interfaceC7738q = this.f4657P;
        if (interfaceC7738q != null) {
            m2863a(interfaceC7738q);
        }
        this.f4657P = null;
        if (c1373b0.m2986f(8)) {
            m2843C();
        }
        c1660z.getClass();
        C1351G c1351g4 = this.f4672u;
        if (c1351g4 == null || (c1351g = c1351g4.f4667p) == null) {
            c1351g = this.f4667p;
        }
        m2860X(c1351g);
        if (this.f4667p == null && c1373b0.m2986f(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN)) {
            m2860X(this);
        }
        if (!this.f4661T) {
            for (AbstractC7737p abstractC7737p = (AbstractC7737p) c1373b0.f4811f; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
                abstractC7737p.mo3086o0();
            }
        }
        C5707d c5707d = (C5707d) this.f4669r.f26220m;
        int i8 = c5707d.f22632o;
        if (i8 > 0) {
            Object[] objArr = c5707d.f22630m;
            int i9 = 0;
            do {
                ((C1351G) objArr[i9]).m2865b(c1660z);
                i9++;
            } while (i9 < i8);
        }
        if (!this.f4661T) {
            c1373b0.m2989i();
        }
        m2842B();
        if (m2879s2 != null) {
            m2879s2.m2842B();
        }
        AbstractC1383g0 abstractC1383g0 = ((C1410u) c1373b0.f4808c).f4875y;
        for (AbstractC1383g0 abstractC1383g02 = (AbstractC1383g0) c1373b0.f4809d; !AbstractC5444k.m9023c(abstractC1383g02, abstractC1383g0) && abstractC1383g02 != null; abstractC1383g02 = abstractC1383g02.f4875y) {
            abstractC1383g02.m3048f1(abstractC1383g02.f4859C, true);
            InterfaceC1393l0 interfaceC1393l0 = abstractC1383g02.f4872P;
            if (interfaceC1393l0 != null) {
                interfaceC1393l0.invalidate();
            }
        }
        C7075b c7075b = this.f4658Q;
        if (c7075b != null) {
            c7075b.mo350c(c1660z);
        }
        c1360p.m2940h();
        if (this.f4661T) {
            return;
        }
        AbstractC7737p abstractC7737p2 = (AbstractC7737p) c1373b0.f4811f;
        if ((abstractC7737p2.f31628p & 7168) != 0) {
            while (abstractC7737p2 != null) {
                int i10 = abstractC7737p2.f31627o;
                if (((i10 & 4096) != 0) | ((i10 & 1024) != 0) | ((i10 & 2048) != 0)) {
                    AbstractC1385h0.m3060a(abstractC7737p2);
                }
                abstractC7737p2 = abstractC7737p2.f31630r;
            }
        }
    }

    /* renamed from: c */
    public final void m2866c() {
        this.f4663V = this.f4662U;
        this.f4662U = 3;
        C5707d m2882v = m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g = (C1351G) objArr[i9];
                if (c1351g.f4662U != 3) {
                    c1351g.m2866c();
                }
                i9++;
            } while (i9 < i8);
        }
    }

    @Override // p188W.InterfaceC5141j
    /* renamed from: d */
    public final void mo2074d() {
        if (!m2845E()) {
            AbstractC5779a.m9576T("onReuse is only expected on attached node");
            throw null;
        }
        AbstractC7080g abstractC7080g = this.f4674w;
        if (abstractC7080g != null) {
            abstractC7080g.mo2074d();
        }
        C0993F c0993f = this.f4653L;
        if (c0993f != null) {
            c0993f.m2073c(false);
        }
        boolean z8 = this.f4661T;
        C1373b0 c1373b0 = this.f4651J;
        if (z8) {
            this.f4661T = false;
            m2843C();
        } else {
            for (AbstractC7737p abstractC7737p = (C1411u0) c1373b0.f4810e; abstractC7737p != null; abstractC7737p = abstractC7737p.f31629q) {
                if (abstractC7737p.f31637y) {
                    abstractC7737p.mo3088t0();
                }
            }
            AbstractC7737p abstractC7737p2 = (C1411u0) c1373b0.f4810e;
            for (AbstractC7737p abstractC7737p3 = abstractC7737p2; abstractC7737p3 != null; abstractC7737p3 = abstractC7737p3.f31629q) {
                if (abstractC7737p3.f31637y) {
                    abstractC7737p3.mo3090v0();
                }
            }
            while (abstractC7737p2 != null) {
                if (abstractC7737p2.f31637y) {
                    abstractC7737p2.mo3087p0();
                }
                abstractC7737p2 = abstractC7737p2.f31629q;
            }
        }
        this.f4665n = AbstractC3225m.f11625a.addAndGet(1);
        for (AbstractC7737p abstractC7737p4 = (AbstractC7737p) c1373b0.f4811f; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
            abstractC7737p4.mo3086o0();
        }
        c1373b0.m2989i();
        m2840U(this);
    }

    @Override // p188W.InterfaceC5141j
    /* renamed from: e */
    public final void mo2075e() {
        AbstractC7080g abstractC7080g = this.f4674w;
        if (abstractC7080g != null) {
            abstractC7080g.mo2075e();
        }
        C0993F c0993f = this.f4653L;
        if (c0993f != null) {
            c0993f.mo2075e();
        }
        C1373b0 c1373b0 = this.f4651J;
        AbstractC1383g0 abstractC1383g0 = ((C1410u) c1373b0.f4808c).f4875y;
        for (AbstractC1383g0 abstractC1383g02 = (AbstractC1383g0) c1373b0.f4809d; !AbstractC5444k.m9023c(abstractC1383g02, abstractC1383g0) && abstractC1383g02 != null; abstractC1383g02 = abstractC1383g02.f4875y) {
            abstractC1383g02.f4857A = true;
            abstractC1383g02.f4870N.mo15a();
            if (abstractC1383g02.f4872P != null) {
                if (abstractC1383g02.f4873Q != null) {
                    abstractC1383g02.f4873Q = null;
                }
                abstractC1383g02.m3048f1(null, false);
                abstractC1383g02.f4874x.m2857S(false);
            }
        }
    }

    /* renamed from: f */
    public final void m2867f() {
        this.f4663V = this.f4662U;
        this.f4662U = 3;
        C5707d m2882v = m2882v();
        int i8 = m2882v.f22632o;
        if (i8 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i9 = 0;
            do {
                C1351G c1351g = (C1351G) objArr[i9];
                if (c1351g.f4662U == 2) {
                    c1351g.m2867f();
                }
                i9++;
            } while (i9 < i8);
        }
    }

    @Override // p188W.InterfaceC5141j
    /* renamed from: g */
    public final void mo2077g() {
        AbstractC7080g abstractC7080g = this.f4674w;
        if (abstractC7080g != null) {
            abstractC7080g.mo2077g();
        }
        C0993F c0993f = this.f4653L;
        if (c0993f != null) {
            c0993f.m2073c(true);
        }
        this.f4661T = true;
        C1373b0 c1373b0 = this.f4651J;
        for (AbstractC7737p abstractC7737p = (C1411u0) c1373b0.f4810e; abstractC7737p != null; abstractC7737p = abstractC7737p.f31629q) {
            if (abstractC7737p.f31637y) {
                abstractC7737p.mo3088t0();
            }
        }
        AbstractC7737p abstractC7737p2 = (C1411u0) c1373b0.f4810e;
        for (AbstractC7737p abstractC7737p3 = abstractC7737p2; abstractC7737p3 != null; abstractC7737p3 = abstractC7737p3.f31629q) {
            if (abstractC7737p3.f31637y) {
                abstractC7737p3.mo3090v0();
            }
        }
        while (abstractC7737p2 != null) {
            if (abstractC7737p2.f31637y) {
                abstractC7737p2.mo3087p0();
            }
            abstractC7737p2 = abstractC7737p2.f31629q;
        }
        if (m2845E()) {
            m2843C();
        }
    }

    /* renamed from: h */
    public final String m2868h(int i8) {
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < i8; i9++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        C5707d m2882v = m2882v();
        int i10 = m2882v.f22632o;
        if (i10 > 0) {
            Object[] objArr = m2882v.f22630m;
            int i11 = 0;
            do {
                sb.append(((C1351G) objArr[i11]).m2868h(i8 + 1));
                i11++;
            } while (i11 < i10);
        }
        String sb2 = sb.toString();
        if (i8 != 0) {
            return sb2;
        }
        String substring = sb2.substring(0, sb2.length() - 1);
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: i */
    public final void m2869i() {
        C1361Q c1361q;
        C1660z c1660z = this.f4673v;
        if (c1660z == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            C1351G m2879s = m2879s();
            sb.append(m2879s != null ? m2879s.m2868h(0) : null);
            AbstractC5779a.m9578V(sb.toString());
            throw null;
        }
        C1351G m2879s2 = m2879s();
        C1360P c1360p = this.f4652K;
        if (m2879s2 != null) {
            m2879s2.m2885y();
            m2879s2.m2842B();
            c1360p.f4757r.f4733w = 3;
            C1357M c1357m = c1360p.f4758s;
            if (c1357m != null) {
                c1357m.f4702u = 3;
            }
        }
        C1352H c1352h = c1360p.f4757r.f4714G;
        c1352h.f4792b = true;
        c1352h.f4793c = false;
        c1352h.f4795e = false;
        c1352h.f4794d = false;
        c1352h.f4796f = false;
        c1352h.f4797g = false;
        c1352h.f4798h = null;
        C1357M c1357m2 = c1360p.f4758s;
        if (c1357m2 != null && (c1361q = c1357m2.f4691D) != null) {
            c1361q.f4792b = true;
            c1361q.f4793c = false;
            c1361q.f4795e = false;
            c1361q.f4794d = false;
            c1361q.f4796f = false;
            c1361q.f4797g = false;
            c1361q.f4798h = null;
        }
        C0273D c0273d = this.f4659R;
        if (c0273d != null) {
            c0273d.mo350c(c1660z);
        }
        C1373b0 c1373b0 = this.f4651J;
        if (c1373b0.m2986f(8)) {
            m2843C();
        }
        AbstractC7737p abstractC7737p = (C1411u0) c1373b0.f4810e;
        for (AbstractC7737p abstractC7737p2 = abstractC7737p; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31629q) {
            if (abstractC7737p2.f31637y) {
                abstractC7737p2.mo3090v0();
            }
        }
        this.f4676y = true;
        C5707d c5707d = (C5707d) this.f4669r.f26220m;
        int i8 = c5707d.f22632o;
        if (i8 > 0) {
            Object[] objArr = c5707d.f22630m;
            int i9 = 0;
            do {
                ((C1351G) objArr[i9]).m2869i();
                i9++;
            } while (i9 < i8);
        }
        this.f4676y = false;
        while (abstractC7737p != null) {
            if (abstractC7737p.f31637y) {
                abstractC7737p.mo3087p0();
            }
            abstractC7737p = abstractC7737p.f31629q;
        }
        C1367X c1367x = c1660z.f5785T;
        C6505n c6505n = c1367x.f4783b;
        ((C6496e) c6505n.f26245m).m11344t(this);
        ((C6496e) c6505n.f26246n).m11344t(this);
        ((C5707d) c1367x.f4786e.f26225n).m9513m(this);
        c1660z.f5777L = true;
        this.f4673v = null;
        m2860X(null);
        this.f4675x = 0;
        C1358N c1358n = c1360p.f4757r;
        c1358n.f4730t = Integer.MAX_VALUE;
        c1358n.f4729s = Integer.MAX_VALUE;
        c1358n.f4712E = false;
        C1357M c1357m3 = c1360p.f4758s;
        if (c1357m3 != null) {
            c1357m3.f4701t = Integer.MAX_VALUE;
            c1357m3.f4700s = Integer.MAX_VALUE;
            c1357m3.f4690C = false;
        }
    }

    /* renamed from: j */
    public final void m2870j(InterfaceC10545u interfaceC10545u, C10849c c10849c) {
        ((AbstractC1383g0) this.f4651J.f4809d).m3024C0(interfaceC10545u, c10849c);
    }

    /* renamed from: k */
    public final void m2871k() {
        if (this.f4667p != null) {
            m2838R(this, false, 5);
        } else {
            m2839T(this, false, 5);
        }
        C1358N c1358n = this.f4652K.f4757r;
        C6446a c6446a = c1358n.f4731u ? new C6446a(c1358n.f3641p) : null;
        if (c6446a != null) {
            C1660z c1660z = this.f4673v;
            if (c1660z != null) {
                c1660z.m3594x(this, c6446a.f25979a);
                return;
            }
            return;
        }
        C1660z c1660z2 = this.f4673v;
        if (c1660z2 != null) {
            c1660z2.m3593w(true);
        }
    }

    /* renamed from: l */
    public final List m2872l() {
        C1357M c1357m = this.f4652K.f4758s;
        AbstractC5444k.m9025e(c1357m);
        C1360P c1360p = c1357m.f4698K;
        c1360p.f4740a.m2874n();
        boolean z8 = c1357m.f4693F;
        C5707d c5707d = c1357m.f4692E;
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
                    C1357M c1357m2 = c1351g2.f4652K.f4758s;
                    AbstractC5444k.m9025e(c1357m2);
                    c5707d.m9502b(c1357m2);
                } else {
                    C1357M c1357m3 = c1351g2.f4652K.f4758s;
                    AbstractC5444k.m9025e(c1357m3);
                    Object[] objArr2 = c5707d.f22630m;
                    Object obj = objArr2[i9];
                    objArr2[i9] = c1357m3;
                }
                i9++;
            } while (i9 < i8);
        }
        c5707d.m9515o(((C5704a) c1351g.m2874n()).f22624m.f22632o, c5707d.f22632o);
        c1357m.f4693F = false;
        return c5707d.m9506f();
    }

    /* renamed from: m */
    public final List m2873m() {
        return this.f4652K.f4757r.m2924n0();
    }

    /* renamed from: n */
    public final List m2874n() {
        return m2882v().m9506f();
    }

    /* renamed from: o */
    public final C3223k m2875o() {
        if (!m2845E() || this.f4661T) {
            return null;
        }
        if (!this.f4651J.m2986f(8) || this.f4677z != null) {
            return this.f4677z;
        }
        C5457x c5457x = new C5457x();
        c5457x.f22113m = new C3223k();
        C1399o0 snapshotObserver = ((C1660z) AbstractC1354J.m2908a(this)).getSnapshotObserver();
        snapshotObserver.m3095a(this, snapshotObserver.f4905d, new C0972k(this, 2, c5457x));
        C3223k c3223k = (C3223k) c5457x.f22113m;
        this.f4677z = c3223k;
        return c3223k;
    }

    /* renamed from: p */
    public final List m2876p() {
        return ((C5707d) this.f4669r.f26220m).m9506f();
    }

    /* renamed from: q */
    public final int m2877q() {
        int i8;
        C1357M c1357m = this.f4652K.f4758s;
        if (c1357m == null || (i8 = c1357m.f4702u) == 0) {
            return 3;
        }
        return i8;
    }

    /* renamed from: r */
    public final C2770w m2878r() {
        C2770w c2770w = this.f4645D;
        if (c2770w != null) {
            return c2770w;
        }
        C2770w c2770w2 = new C2770w(this, this.f4644C);
        this.f4645D = c2770w2;
        return c2770w2;
    }

    /* renamed from: s */
    public final C1351G m2879s() {
        C1351G c1351g = this.f4672u;
        while (c1351g != null && c1351g.f4664m) {
            c1351g = c1351g.f4672u;
        }
        return c1351g;
    }

    /* renamed from: t */
    public final int m2880t() {
        return this.f4652K.f4757r.f4730t;
    }

    public final String toString() {
        return AbstractC4587d.m7637O(this) + " children: " + ((C5704a) m2874n()).f22624m.f22632o + " measurePolicy: " + this.f4644C;
    }

    /* renamed from: u */
    public final C5707d m2881u() {
        boolean z8 = this.f4643B;
        C5707d c5707d = this.f4642A;
        if (z8) {
            c5707d.m9507g();
            c5707d.m9503c(c5707d.f22632o, m2882v());
            c5707d.m9516p(f4641Y);
            this.f4643B = false;
        }
        return c5707d;
    }

    /* renamed from: v */
    public final C5707d m2882v() {
        m2864a0();
        if (this.f4668q == 0) {
            return (C5707d) this.f4669r.f26220m;
        }
        C5707d c5707d = this.f4670s;
        AbstractC5444k.m9025e(c5707d);
        return c5707d;
    }

    /* renamed from: w */
    public final void m2883w(long j8, C1406s c1406s, boolean z8, boolean z9) {
        C1373b0 c1373b0 = this.f4651J;
        AbstractC1383g0 abstractC1383g0 = (AbstractC1383g0) c1373b0.f4809d;
        C10516Y c10516y = AbstractC1383g0.f4852R;
        ((AbstractC1383g0) c1373b0.f4809d).m3033O0(AbstractC1383g0.f4855U, abstractC1383g0.m3028H0(j8), c1406s, z8, z9);
    }

    /* renamed from: x */
    public final void m2884x(int i8, C1351G c1351g) {
        if (!(c1351g.f4672u == null)) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(c1351g);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(m2868h(0));
            sb.append(" Other tree: ");
            C1351G c1351g2 = c1351g.f4672u;
            sb.append(c1351g2 != null ? c1351g2.m2868h(0) : null);
            AbstractC5779a.m9577U(sb.toString());
            throw null;
        }
        if (c1351g.f4673v != null) {
            AbstractC5779a.m9577U("Cannot insert " + c1351g + " because it already has an owner. This tree: " + m2868h(0) + " Other tree: " + c1351g.m2868h(0));
            throw null;
        }
        c1351g.f4672u = this;
        C6494c c6494c = this.f4669r;
        ((C5707d) c6494c.f26220m).m9501a(i8, c1351g);
        ((C0020b) c6494c.f26221n).mo15a();
        m2851K();
        if (c1351g.f4664m) {
            this.f4668q++;
        }
        m2844D();
        C1660z c1660z = this.f4673v;
        if (c1660z != null) {
            c1351g.m2865b(c1660z);
        }
        if (c1351g.f4652K.f4753n > 0) {
            C1360P c1360p = this.f4652K;
            c1360p.m2934b(c1360p.f4753n + 1);
        }
    }

    /* renamed from: y */
    public final void m2885y() {
        if (this.f4655N) {
            C1373b0 c1373b0 = this.f4651J;
            AbstractC1383g0 abstractC1383g0 = (C1410u) c1373b0.f4808c;
            AbstractC1383g0 abstractC1383g02 = ((AbstractC1383g0) c1373b0.f4809d).f4876z;
            this.f4654M = null;
            while (true) {
                if (AbstractC5444k.m9023c(abstractC1383g0, abstractC1383g02)) {
                    break;
                }
                if ((abstractC1383g0 != null ? abstractC1383g0.f4872P : null) != null) {
                    this.f4654M = abstractC1383g0;
                    break;
                }
                abstractC1383g0 = abstractC1383g0 != null ? abstractC1383g0.f4876z : null;
            }
        }
        AbstractC1383g0 abstractC1383g03 = this.f4654M;
        if (abstractC1383g03 != null && abstractC1383g03.f4872P == null) {
            AbstractC5779a.m9578V("layer was not set");
            throw null;
        }
        if (abstractC1383g03 != null) {
            abstractC1383g03.m3035Q0();
            return;
        }
        C1351G m2879s = m2879s();
        if (m2879s != null) {
            m2879s.m2885y();
        }
    }

    @Override // p062H0.InterfaceC1397n0
    /* renamed from: z */
    public final boolean mo2886z() {
        return m2845E();
    }

    public C1351G(int i8, boolean z8) {
        this.f4664m = z8;
        this.f4665n = i8;
        this.f4669r = new C6494c(new C5707d(new C1351G[16]), new C0020b(8, this));
        this.f4642A = new C5707d(new C1351G[16]);
        this.f4643B = true;
        this.f4644C = f4639W;
        this.f4646E = AbstractC1354J.f4680a;
        this.f4647F = EnumC6458m.f25999m;
        this.f4648G = f4640X;
        InterfaceC5169x.f20857g.getClass();
        this.f4649H = C5167w.f20833b;
        this.f4662U = 3;
        this.f4663V = 3;
        this.f4651J = new C1373b0(this);
        this.f4652K = new C1360P(this);
        this.f4655N = true;
        this.f4656O = C7735n.f31624m;
    }
}
