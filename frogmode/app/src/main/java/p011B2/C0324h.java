package p011B2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p003A2.C0047P;
import p003A2.C0086o0;
import p003A2.C0105y;
import p003A2.InterfaceC0088p0;
import p003A2.InterfaceC0090q0;
import p003A2.InterfaceC0092r0;
import p037E2.C0723e;
import p037E2.C0727i;
import p037E2.C0734p;
import p037E2.InterfaceC0728j;
import p037E2.InterfaceC0730l;
import p037E2.InterfaceC0731m;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p225a2.C5872G;
import p262e2.C6939f;
import p279g2.C7415Q;
import p308j2.C8913b;
import p308j2.C8925n;
import p335m2.C10132m;
import p335m2.InterfaceC10129j;
import p335m2.InterfaceC10135p;
import p403u3.C11272S;

/* renamed from: B2.h */
/* loaded from: classes3.dex */
public final class C0324h implements InterfaceC0088p0, InterfaceC0092r0, InterfaceC0728j, InterfaceC0731m {

    /* renamed from: A */
    public final C11272S f1048A;

    /* renamed from: B */
    public AbstractC0322f f1049B;

    /* renamed from: C */
    public C4711s f1050C;

    /* renamed from: D */
    public C8913b f1051D;

    /* renamed from: E */
    public long f1052E;

    /* renamed from: F */
    public long f1053F;

    /* renamed from: G */
    public int f1054G;

    /* renamed from: H */
    public AbstractC0317a f1055H;

    /* renamed from: I */
    public boolean f1056I;

    /* renamed from: J */
    public boolean f1057J;

    /* renamed from: K */
    public boolean f1058K;

    /* renamed from: m */
    public final int f1059m;

    /* renamed from: n */
    public final int[] f1060n;

    /* renamed from: o */
    public final C4711s[] f1061o;

    /* renamed from: p */
    public final boolean[] f1062p;

    /* renamed from: q */
    public final InterfaceC0325i f1063q;

    /* renamed from: r */
    public final Object f1064r;

    /* renamed from: s */
    public final C0047P f1065s;

    /* renamed from: t */
    public final C2967i f1066t;

    /* renamed from: u */
    public final C0734p f1067u;

    /* renamed from: v */
    public final C0320d f1068v;

    /* renamed from: w */
    public final ArrayList f1069w;

    /* renamed from: x */
    public final List f1070x;

    /* renamed from: y */
    public final C0086o0 f1071y;

    /* renamed from: z */
    public final C0086o0[] f1072z;

    public C0324h(int i8, int[] iArr, C4711s[] c4711sArr, InterfaceC0325i interfaceC0325i, InterfaceC0090q0 interfaceC0090q0, C0723e c0723e, long j8, InterfaceC10135p interfaceC10135p, C10132m c10132m, C2967i c2967i, C0047P c0047p, boolean z8) {
        this.f1059m = i8;
        int i9 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f1060n = iArr;
        this.f1061o = c4711sArr == null ? new C4711s[0] : c4711sArr;
        this.f1063q = interfaceC0325i;
        this.f1064r = interfaceC0090q0;
        this.f1065s = c0047p;
        this.f1066t = c2967i;
        this.f1056I = z8;
        this.f1067u = new C0734p("ChunkSampleStream");
        this.f1068v = new C0320d(1, false);
        ArrayList arrayList = new ArrayList();
        this.f1069w = arrayList;
        this.f1070x = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f1072z = new C0086o0[length];
        this.f1062p = new boolean[length];
        int i10 = length + 1;
        int[] iArr2 = new int[i10];
        C0086o0[] c0086o0Arr = new C0086o0[i10];
        interfaceC10135p.getClass();
        C0086o0 c0086o0 = new C0086o0(c0723e, interfaceC10135p, c10132m);
        this.f1071y = c0086o0;
        iArr2[0] = i8;
        c0086o0Arr[0] = c0086o0;
        while (i9 < length) {
            C0086o0 c0086o02 = new C0086o0(c0723e, null, null);
            this.f1072z[i9] = c0086o02;
            int i11 = i9 + 1;
            c0086o0Arr[i11] = c0086o02;
            iArr2[i11] = this.f1060n[i9];
            i9 = i11;
        }
        this.f1048A = new C11272S(iArr2, 1, c0086o0Arr);
        this.f1052E = j8;
        this.f1053F = j8;
    }

    /* renamed from: A */
    public final boolean m820A() {
        return this.f1052E != -9223372036854775807L;
    }

    /* renamed from: B */
    public final void m821B() {
        int m822C = m822C(this.f1071y.m312t(), this.f1054G - 1);
        while (true) {
            int i8 = this.f1054G;
            if (i8 > m822C) {
                return;
            }
            this.f1054G = i8 + 1;
            AbstractC0317a abstractC0317a = (AbstractC0317a) this.f1069w.get(i8);
            C4711s c4711s = abstractC0317a.f1037p;
            if (!c4711s.equals(this.f1050C)) {
                this.f1065s.m110h(this.f1059m, c4711s, abstractC0317a.f1038q, abstractC0317a.f1039r, abstractC0317a.f1040s);
            }
            this.f1050C = c4711s;
        }
    }

    /* renamed from: C */
    public final int m822C(int i8, int i9) {
        ArrayList arrayList;
        do {
            i9++;
            arrayList = this.f1069w;
            if (i9 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((AbstractC0317a) arrayList.get(i9)).m805c(0) <= i8);
        return i9 - 1;
    }

    /* renamed from: D */
    public final void m823D(C8913b c8913b) {
        this.f1051D = c8913b;
        C0086o0 c0086o0 = this.f1071y;
        c0086o0.m303k();
        InterfaceC10129j interfaceC10129j = c0086o0.f309h;
        if (interfaceC10129j != null) {
            interfaceC10129j.mo16198e(c0086o0.f306e);
            c0086o0.f309h = null;
            c0086o0.f308g = null;
        }
        for (C0086o0 c0086o02 : this.f1072z) {
            c0086o02.m303k();
            InterfaceC10129j interfaceC10129j2 = c0086o02.f309h;
            if (interfaceC10129j2 != null) {
                interfaceC10129j2.mo16198e(c0086o02.f306e);
                c0086o02.f309h = null;
                c0086o02.f308g = null;
            }
        }
        this.f1067u.m1598e(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0036, code lost:
    
        r3 = null;
     */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m824E(long j8) {
        ArrayList arrayList;
        AbstractC0317a abstractC0317a;
        boolean m291H;
        this.f1053F = j8;
        int i8 = 0;
        this.f1056I = false;
        if (m820A()) {
            this.f1052E = j8;
            return;
        }
        int i9 = 0;
        while (true) {
            arrayList = this.f1069w;
            if (i9 >= arrayList.size()) {
                break;
            }
            abstractC0317a = (AbstractC0317a) arrayList.get(i9);
            long j9 = abstractC0317a.f1040s;
            if (j9 == j8 && abstractC0317a.f1008w == -9223372036854775807L) {
                break;
            } else if (j9 > j8) {
                break;
            } else {
                i9++;
            }
        }
        C0086o0 c0086o0 = this.f1071y;
        if (abstractC0317a != null) {
            m291H = c0086o0.m290G(abstractC0317a.m805c(0));
        } else {
            long mo158l = mo158l();
            m291H = c0086o0.m291H(j8, mo158l == Long.MIN_VALUE || j8 < mo158l);
        }
        C0086o0[] c0086o0Arr = this.f1072z;
        if (m291H) {
            this.f1054G = m822C(c0086o0.m312t(), 0);
            int length = c0086o0Arr.length;
            while (i8 < length) {
                c0086o0Arr[i8].m291H(j8, true);
                i8++;
            }
            return;
        }
        this.f1052E = j8;
        this.f1058K = false;
        arrayList.clear();
        this.f1054G = 0;
        C0734p c0734p = this.f1067u;
        if (c0734p.m1597d()) {
            c0086o0.m303k();
            int length2 = c0086o0Arr.length;
            while (i8 < length2) {
                c0086o0Arr[i8].m303k();
                i8++;
            }
            c0734p.m1594a();
            return;
        }
        c0734p.f2571o = null;
        c0086o0.m288E(false);
        for (C0086o0 c0086o02 : c0086o0Arr) {
            c0086o02.m288E(false);
        }
    }

    @Override // p037E2.InterfaceC0731m
    /* renamed from: a */
    public final void mo240a() {
        this.f1071y.m287D();
        for (C0086o0 c0086o0 : this.f1072z) {
            c0086o0.m287D();
        }
        this.f1063q.mo829a();
        C8913b c8913b = this.f1051D;
        if (c8913b != null) {
            synchronized (c8913b) {
                C8925n c8925n = (C8925n) c8913b.f37294z.remove(this);
                if (c8925n != null) {
                    c8925n.f37377a.m287D();
                }
            }
        }
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: c */
    public final void mo177c() {
        C0734p c0734p = this.f1067u;
        c0734p.mo1596c();
        this.f1071y.m318z();
        if (c0734p.m1597d()) {
            return;
        }
        this.f1063q.mo831c();
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: e */
    public final boolean mo178e() {
        return !m820A() && this.f1071y.m316x(this.f1058K);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f1067u.m1597d();
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: i */
    public final int mo179i(C11272S c11272s, C6939f c6939f, int i8) {
        if (m820A()) {
            return -3;
        }
        AbstractC0317a abstractC0317a = this.f1055H;
        C0086o0 c0086o0 = this.f1071y;
        if (abstractC0317a != null && abstractC0317a.m805c(0) <= c0086o0.m312t()) {
            return -3;
        }
        m821B();
        return c0086o0.m286C(c11272s, c6939f, i8, this.f1058K);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        long j8;
        List list;
        if (!this.f1058K) {
            C0734p c0734p = this.f1067u;
            if (!c0734p.m1597d() && !c0734p.m1595b()) {
                boolean m820A = m820A();
                if (m820A) {
                    list = Collections.EMPTY_LIST;
                    j8 = this.f1052E;
                } else {
                    j8 = m827x().f1041t;
                    list = this.f1070x;
                }
                this.f1063q.mo834f(c7415q, j8, list, this.f1068v);
                C0320d c0320d = this.f1068v;
                boolean z8 = c0320d.f1022n;
                AbstractC0322f abstractC0322f = (AbstractC0322f) c0320d.f1023o;
                c0320d.f1023o = null;
                c0320d.f1022n = false;
                if (z8) {
                    this.f1052E = -9223372036854775807L;
                    this.f1058K = true;
                    return true;
                }
                if (abstractC0322f != null) {
                    this.f1049B = abstractC0322f;
                    boolean z9 = abstractC0322f instanceof AbstractC0317a;
                    C11272S c11272s = this.f1048A;
                    if (z9) {
                        AbstractC0317a abstractC0317a = (AbstractC0317a) abstractC0322f;
                        if (m820A) {
                            long j9 = this.f1052E;
                            if (abstractC0317a.f1040s < j9) {
                                this.f1071y.f321t = j9;
                                for (C0086o0 c0086o0 : this.f1072z) {
                                    c0086o0.f321t = this.f1052E;
                                }
                                if (this.f1056I) {
                                    C4711s c4711s = abstractC0317a.f1037p;
                                    this.f1057J = !AbstractC4668T.m7726a(c4711s.f18564n, c4711s.f18561k);
                                }
                            }
                            this.f1056I = false;
                            this.f1052E = -9223372036854775807L;
                        }
                        abstractC0317a.f1010y = c11272s;
                        C0086o0[] c0086o0Arr = (C0086o0[]) c11272s.f47927o;
                        int[] iArr = new int[c0086o0Arr.length];
                        for (int i8 = 0; i8 < c0086o0Arr.length; i8++) {
                            C0086o0 c0086o02 = c0086o0Arr[i8];
                            iArr[i8] = c0086o02.f318q + c0086o02.f317p;
                        }
                        abstractC0317a.f1011z = iArr;
                        this.f1069w.add(abstractC0317a);
                    } else if (abstractC0322f instanceof C0327k) {
                        ((C0327k) abstractC0322f).f1080w = c11272s;
                    }
                    c0734p.m1599f(abstractC0322f, this, this.f1066t.m5261z(abstractC0322f.f1036o));
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARN: Type inference failed for: r1v4, types: [A2.q0, java.lang.Object] */
    @Override // p037E2.InterfaceC0728j
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0727i mo244k(InterfaceC0730l interfaceC0730l, long j8, long j9, IOException iOException, int i8) {
        C0727i c0727i;
        boolean m1591a;
        AbstractC0322f abstractC0322f = (AbstractC0322f) interfaceC0730l;
        long j10 = abstractC0322f.f1042u.f23124n;
        boolean z8 = abstractC0322f instanceof AbstractC0317a;
        ArrayList arrayList = this.f1069w;
        int size = arrayList.size() - 1;
        boolean z9 = (j10 != 0 && z8 && m828z(size)) ? false : true;
        C0105y c0105y = new C0105y(abstractC0322f.f1042u.f23125o, j9, j10);
        AbstractC5617G.m9307m0(abstractC0322f.f1040s);
        AbstractC5617G.m9307m0(abstractC0322f.f1041t);
        C0047P c0047p = new C0047P(c0105y, iOException, i8, 3);
        InterfaceC0325i interfaceC0325i = this.f1063q;
        C2967i c2967i = this.f1066t;
        if (interfaceC0325i.mo836h(abstractC0322f, z9, c0047p, c2967i)) {
            if (z9) {
                if (z8) {
                    AbstractC3489c.m6426F(m826v(size) == abstractC0322f);
                    if (arrayList.isEmpty()) {
                        this.f1052E = this.f1053F;
                    }
                }
                c0727i = C0734p.f2567q;
                if (c0727i == null) {
                    long mo5258C = c2967i.mo5258C(c0047p);
                    c0727i = mo5258C != -9223372036854775807L ? new C0727i(0, mo5258C, false) : C0734p.f2568r;
                }
                m1591a = c0727i.m1591a();
                this.f1065s.m121s(c0105y, abstractC0322f.f1036o, this.f1059m, abstractC0322f.f1037p, abstractC0322f.f1038q, abstractC0322f.f1039r, abstractC0322f.f1040s, abstractC0322f.f1041t, iOException, !m1591a);
                if (!m1591a) {
                    this.f1049B = null;
                    c2967i.getClass();
                    this.f1064r.mo161v(this);
                }
                return c0727i;
            }
            AbstractC5622e.m9364k("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
        }
        c0727i = null;
        if (c0727i == null) {
        }
        m1591a = c0727i.m1591a();
        this.f1065s.m121s(c0105y, abstractC0322f.f1036o, this.f1059m, abstractC0322f.f1037p, abstractC0322f.f1038q, abstractC0322f.f1039r, abstractC0322f.f1040s, abstractC0322f.f1041t, iOException, !m1591a);
        if (!m1591a) {
        }
        return c0727i;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        if (m820A()) {
            return this.f1052E;
        }
        if (this.f1058K) {
            return Long.MIN_VALUE;
        }
        return m827x().f1041t;
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [A2.q0, java.lang.Object] */
    @Override // p037E2.InterfaceC0728j
    /* renamed from: n */
    public final void mo245n(InterfaceC0730l interfaceC0730l, long j8, long j9) {
        AbstractC0322f abstractC0322f = (AbstractC0322f) interfaceC0730l;
        this.f1049B = null;
        this.f1063q.mo833e(abstractC0322f);
        long j10 = abstractC0322f.f1034m;
        C5872G c5872g = abstractC0322f.f1042u;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f1066t.getClass();
        this.f1065s.m120r(c0105y, abstractC0322f.f1036o, this.f1059m, abstractC0322f.f1037p, abstractC0322f.f1038q, abstractC0322f.f1039r, abstractC0322f.f1040s, abstractC0322f.f1041t);
        this.f1064r.mo161v(this);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        if (this.f1058K) {
            return Long.MIN_VALUE;
        }
        if (m820A()) {
            return this.f1052E;
        }
        long j8 = this.f1053F;
        AbstractC0317a m827x = m827x();
        if (!m827x.mo838b()) {
            ArrayList arrayList = this.f1069w;
            m827x = arrayList.size() > 1 ? (AbstractC0317a) AbstractC5147m.m8441l(2, arrayList) : null;
        }
        if (m827x != null) {
            j8 = Math.max(j8, m827x.f1041t);
        }
        return Math.max(j8, this.f1071y.m309q());
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: q */
    public final void mo246q(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
        C0105y c0105y;
        AbstractC0322f abstractC0322f = (AbstractC0322f) interfaceC0730l;
        if (i8 == 0) {
            long j10 = abstractC0322f.f1034m;
            c0105y = new C0105y(abstractC0322f.f1035n);
        } else {
            long j11 = abstractC0322f.f1034m;
            C5872G c5872g = abstractC0322f.f1042u;
            c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        }
        int i9 = abstractC0322f.f1036o;
        this.f1065s.m124v(c0105y, i9, this.f1059m, abstractC0322f.f1037p, abstractC0322f.f1038q, abstractC0322f.f1039r, abstractC0322f.f1040s, abstractC0322f.f1041t, i8);
    }

    /* renamed from: s */
    public final void m825s(long j8, boolean z8) {
        long j9;
        if (m820A()) {
            return;
        }
        C0086o0 c0086o0 = this.f1071y;
        int i8 = c0086o0.f318q;
        c0086o0.m302j(j8, z8, true);
        C0086o0 c0086o02 = this.f1071y;
        int i9 = c0086o02.f318q;
        if (i9 > i8) {
            synchronized (c0086o02) {
                j9 = c0086o02.f317p == 0 ? Long.MIN_VALUE : c0086o02.f315n[c0086o02.f319r];
            }
            int i10 = 0;
            while (true) {
                C0086o0[] c0086o0Arr = this.f1072z;
                if (i10 >= c0086o0Arr.length) {
                    break;
                }
                c0086o0Arr[i10].m302j(j9, z8, this.f1062p[i10]);
                i10++;
            }
        }
        int min = Math.min(m822C(i9, 0), this.f1054G);
        if (min > 0) {
            AbstractC5617G.m9287c0(0, min, this.f1069w);
            this.f1054G -= min;
        }
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        C0734p c0734p = this.f1067u;
        if (c0734p.m1595b() || m820A()) {
            return;
        }
        boolean m1597d = c0734p.m1597d();
        InterfaceC0325i interfaceC0325i = this.f1063q;
        ArrayList arrayList = this.f1069w;
        List list = this.f1070x;
        if (m1597d) {
            AbstractC0322f abstractC0322f = this.f1049B;
            abstractC0322f.getClass();
            boolean z8 = abstractC0322f instanceof AbstractC0317a;
            if (!(z8 && m828z(arrayList.size() - 1)) && interfaceC0325i.mo832d(j8, abstractC0322f, list)) {
                c0734p.m1594a();
                if (z8) {
                    this.f1055H = (AbstractC0317a) abstractC0322f;
                    return;
                }
                return;
            }
            return;
        }
        int mo835g = interfaceC0325i.mo835g(j8, list);
        if (mo835g < arrayList.size()) {
            AbstractC3489c.m6426F(!c0734p.m1597d());
            int size = arrayList.size();
            while (true) {
                if (mo835g >= size) {
                    mo835g = -1;
                    break;
                } else if (!m828z(mo835g)) {
                    break;
                } else {
                    mo835g++;
                }
            }
            if (mo835g == -1) {
                return;
            }
            long j9 = m827x().f1041t;
            AbstractC0317a m826v = m826v(mo835g);
            if (arrayList.isEmpty()) {
                this.f1052E = this.f1053F;
            }
            this.f1058K = false;
            this.f1065s.m102I(this.f1059m, m826v.f1040s, j9);
        }
    }

    /* renamed from: v */
    public final AbstractC0317a m826v(int i8) {
        ArrayList arrayList = this.f1069w;
        AbstractC0317a abstractC0317a = (AbstractC0317a) arrayList.get(i8);
        AbstractC5617G.m9287c0(i8, arrayList.size(), arrayList);
        this.f1054G = Math.max(this.f1054G, arrayList.size());
        int i9 = 0;
        this.f1071y.m306n(abstractC0317a.m805c(0));
        while (true) {
            C0086o0[] c0086o0Arr = this.f1072z;
            if (i9 >= c0086o0Arr.length) {
                return abstractC0317a;
            }
            C0086o0 c0086o0 = c0086o0Arr[i9];
            i9++;
            c0086o0.m306n(abstractC0317a.m805c(i9));
        }
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: w */
    public final int mo180w(long j8) {
        if (m820A()) {
            return 0;
        }
        C0086o0 c0086o0 = this.f1071y;
        int m314v = c0086o0.m314v(j8, this.f1058K);
        AbstractC0317a abstractC0317a = this.f1055H;
        if (abstractC0317a != null) {
            m314v = Math.min(m314v, abstractC0317a.m805c(0) - c0086o0.m312t());
        }
        c0086o0.m292I(m314v);
        m821B();
        return m314v;
    }

    /* renamed from: x */
    public final AbstractC0317a m827x() {
        return (AbstractC0317a) AbstractC5147m.m8441l(1, this.f1069w);
    }

    /* JADX WARN: Type inference failed for: r13v5, types: [A2.q0, java.lang.Object] */
    @Override // p037E2.InterfaceC0728j
    /* renamed from: y */
    public final void mo250y(InterfaceC0730l interfaceC0730l, long j8, long j9, boolean z8) {
        AbstractC0322f abstractC0322f = (AbstractC0322f) interfaceC0730l;
        this.f1049B = null;
        this.f1055H = null;
        long j10 = abstractC0322f.f1034m;
        C5872G c5872g = abstractC0322f.f1042u;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f1066t.getClass();
        this.f1065s.m116n(c0105y, abstractC0322f.f1036o, this.f1059m, abstractC0322f.f1037p, abstractC0322f.f1038q, abstractC0322f.f1039r, abstractC0322f.f1040s, abstractC0322f.f1041t);
        if (z8) {
            return;
        }
        if (m820A()) {
            this.f1071y.m288E(false);
            for (C0086o0 c0086o0 : this.f1072z) {
                c0086o0.m288E(false);
            }
        } else if (abstractC0322f instanceof AbstractC0317a) {
            ArrayList arrayList = this.f1069w;
            m826v(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.f1052E = this.f1053F;
            }
        }
        this.f1064r.mo161v(this);
    }

    /* renamed from: z */
    public final boolean m828z(int i8) {
        int m312t;
        AbstractC0317a abstractC0317a = (AbstractC0317a) this.f1069w.get(i8);
        if (this.f1071y.m312t() > abstractC0317a.m805c(0)) {
            return true;
        }
        int i9 = 0;
        do {
            C0086o0[] c0086o0Arr = this.f1072z;
            if (i9 >= c0086o0Arr.length) {
                return false;
            }
            m312t = c0086o0Arr[i9].m312t();
            i9++;
        } while (m312t <= abstractC0317a.m805c(i9));
        return true;
    }
}
