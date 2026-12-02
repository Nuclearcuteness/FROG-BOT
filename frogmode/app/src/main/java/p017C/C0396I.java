package p017C;

import androidx.compose.foundation.lazy.layout.C6080a;
import java.util.Collection;
import p000A.C0013n;
import p004A3.C0109A;
import p009B0.C0292i;
import p009B0.C0309z;
import p035E.AbstractC0653J;
import p035E.AbstractC0693m;
import p035E.C0666X;
import p035E.C0670a0;
import p035E.C0675d;
import p035E.C0676d0;
import p035E.InterfaceC0674c0;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p062H0.C1351G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p247c4.C6505n;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p293h7.AbstractC7635F;
import p340m7.C10207e;
import p407v.AbstractC11330D0;
import p407v.AbstractC11365d;
import p407v.C11383m;
import p407v.C11385n;
import p415w.EnumC11677k0;
import p432y.C12034q;
import p432y.InterfaceC11945D0;

/* renamed from: C.I */
/* loaded from: classes.dex */
public final class C0396I implements InterfaceC11945D0 {

    /* renamed from: x */
    public static final C6505n f1340x = AbstractC3488b.m6377R(C0426z.f1519n, C0388A.f1321n);

    /* renamed from: a */
    public final C0401a f1341a;

    /* renamed from: b */
    public boolean f1342b;

    /* renamed from: c */
    public C0423w f1343c;

    /* renamed from: d */
    public final C0309z f1344d;

    /* renamed from: e */
    public final C0406f f1345e;

    /* renamed from: f */
    public final C5136g0 f1346f;

    /* renamed from: g */
    public final C0013n f1347g;

    /* renamed from: h */
    public float f1348h;

    /* renamed from: i */
    public final C12034q f1349i;

    /* renamed from: j */
    public final boolean f1350j;

    /* renamed from: k */
    public C1351G f1351k;

    /* renamed from: l */
    public final C0391D f1352l;

    /* renamed from: m */
    public final C0675d f1353m;

    /* renamed from: n */
    public final C6080a f1354n;

    /* renamed from: o */
    public final C0292i f1355o;

    /* renamed from: p */
    public final C0676d0 f1356p;

    /* renamed from: q */
    public final C0406f f1357q;

    /* renamed from: r */
    public final C0670a0 f1358r;

    /* renamed from: s */
    public final InterfaceC5122Z f1359s;

    /* renamed from: t */
    public final C5136g0 f1360t;

    /* renamed from: u */
    public final C5136g0 f1361u;

    /* renamed from: v */
    public final InterfaceC5122Z f1362v;

    /* renamed from: w */
    public C11383m f1363w;

    public C0396I(int i8, int i9) {
        this(i8, i9, new C0401a(2));
    }

    /* renamed from: j */
    public static Object m958j(int i8, C0396I c0396i, InterfaceC2717d interfaceC2717d) {
        c0396i.getClass();
        Object mo961c = c0396i.mo961c(EnumC11677k0.f49443m, new C0393F(c0396i, i8, 0, null), interfaceC2717d);
        return mo961c == EnumC2975a.f10724m ? mo961c : C0900B.f3255a;
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: a */
    public final boolean mo959a() {
        return ((Boolean) this.f1361u.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: b */
    public final boolean mo960b() {
        return this.f1349i.mo960b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (r8.mo961c(r6, r7, r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // p432y.InterfaceC11945D0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo961c(EnumC11677k0 enumC11677k0, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        C0392E c0392e;
        int i8;
        C0396I c0396i;
        if (interfaceC2717d instanceof C0392E) {
            c0392e = (C0392E) interfaceC2717d;
            int i9 = c0392e.f1332u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0392e.f1332u = i9 - Integer.MIN_VALUE;
                Object obj = c0392e.f1330s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0392e.f1332u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c0392e.f1327p = this;
                    c0392e.f1328q = enumC11677k0;
                    c0392e.f1329r = interfaceC5044e;
                    c0392e.f1332u = 1;
                    if (this.f1353m.m1544i(c0392e) != enumC2975a) {
                        c0396i = this;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return C0900B.f3255a;
                }
                interfaceC5044e = c0392e.f1329r;
                enumC11677k0 = c0392e.f1328q;
                c0396i = c0392e.f1327p;
                AbstractC4759u.m7881Y(obj);
                C12034q c12034q = c0396i.f1349i;
                c0392e.f1327p = null;
                c0392e.f1328q = null;
                c0392e.f1329r = null;
                c0392e.f1332u = 2;
            }
        }
        c0392e = new C0392E(this, interfaceC2717d);
        Object obj2 = c0392e.f1330s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0392e.f1332u;
        if (i8 != 0) {
        }
        C12034q c12034q2 = c0396i.f1349i;
        c0392e.f1327p = null;
        c0392e.f1328q = null;
        c0392e.f1329r = null;
        c0392e.f1332u = 2;
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: d */
    public final boolean mo962d() {
        return ((Boolean) this.f1360t.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: e */
    public final float mo963e(float f8) {
        return this.f1349i.mo963e(f8);
    }

    /* renamed from: f */
    public final Object m964f(int i8, int i9, AbstractC3103i abstractC3103i) {
        Object m1551a = AbstractC0693m.m1551a(this.f1345e, i8, i9, ((C0423w) this.f1346f.getValue()).f1485h, abstractC3103i);
        return m1551a == EnumC2975a.f10724m ? m1551a : C0900B.f3255a;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    /* renamed from: g */
    public final void m965g(C0423w c0423w, boolean z8, boolean z9) {
        if (!z8 && this.f1342b) {
            this.f1343c = c0423w;
            return;
        }
        if (z8) {
            this.f1342b = true;
        }
        C0424x c0424x = c0423w.f1478a;
        this.f1361u.setValue(Boolean.valueOf(((c0424x != null ? c0424x.f1495a : 0) == 0 && c0423w.f1479b == 0) ? false : true));
        this.f1360t.setValue(Boolean.valueOf(c0423w.f1480c));
        this.f1348h -= c0423w.f1481d;
        this.f1346f.setValue(c0423w);
        C0309z c0309z = this.f1344d;
        if (z9) {
            int i8 = c0423w.f1479b;
            if (i8 < 0.0f) {
                c0309z.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i8 + ')').toString());
            }
            ((C5130d0) c0309z.f1004c).m8390g(i8);
        } else {
            c0309z.getClass();
            c0309z.f1005d = c0424x != null ? c0424x.f1506l : null;
            if (c0309z.f1002a || c0423w.f1490m > 0) {
                c0309z.f1002a = true;
                int i9 = c0423w.f1479b;
                if (i9 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i9 + ')').toString());
                }
                c0309z.m774p(c0424x != null ? c0424x.f1495a : 0, i9);
            }
            if (this.f1350j) {
                C0401a c0401a = this.f1341a;
                if (c0401a.f1370b != -1) {
                    ?? r12 = c0423w.f1487j;
                    if (!((Collection) r12).isEmpty()) {
                        if (c0401a.f1370b != (c0401a.f1372d ? ((C0424x) AbstractC1147p.m2307S0(r12)).f1495a + 1 : ((C0424x) AbstractC1147p.m2299K0(r12)).f1495a - 1)) {
                            c0401a.f1370b = -1;
                            InterfaceC0674c0 interfaceC0674c0 = c0401a.f1371c;
                            if (interfaceC0674c0 != null) {
                                interfaceC0674c0.cancel();
                            }
                            c0401a.f1371c = null;
                        }
                    }
                }
            }
        }
        if (z8) {
            float mo627y = c0423w.f1485h.mo627y(AbstractC0400M.f1367a);
            float f8 = c0423w.f1482e;
            if (f8 <= mo627y) {
                return;
            }
            AbstractC7354g m12742c = AbstractC7366s.m12742c();
            InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
            AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
            try {
                float floatValue = ((Number) this.f1363w.f48299n.getValue()).floatValue();
                C11383m c11383m = this.f1363w;
                boolean z10 = c11383m.f48303r;
                C10207e c10207e = c0423w.f1484g;
                if (z10) {
                    this.f1363w = AbstractC11365d.m18581l(c11383m, floatValue - f8, 0.0f, 30);
                    AbstractC7635F.m13243x(c10207e, null, null, new C0394G(this, null), 3);
                } else {
                    this.f1363w = new C11383m(AbstractC11330D0.f48070a, Float.valueOf(-f8), null, 60);
                    AbstractC7635F.m13243x(c10207e, null, null, new C0395H(this, null), 3);
                }
                AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
            } catch (Throwable th) {
                AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                throw th;
            }
        }
    }

    /* renamed from: h */
    public final C0423w m966h() {
        return (C0423w) this.f1346f.getValue();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: i */
    public final void m967i(float f8, C0423w c0423w) {
        InterfaceC0674c0 interfaceC0674c0;
        InterfaceC0674c0 interfaceC0674c02;
        InterfaceC0674c0 interfaceC0674c03;
        if (this.f1350j) {
            C0401a c0401a = this.f1341a;
            c0401a.getClass();
            if (((Collection) c0423w.f1487j).isEmpty()) {
                return;
            }
            boolean z8 = f8 < 0.0f;
            ?? r3 = c0423w.f1487j;
            int i8 = z8 ? ((C0424x) AbstractC1147p.m2307S0(r3)).f1495a + 1 : ((C0424x) AbstractC1147p.m2299K0(r3)).f1495a - 1;
            if (i8 < 0 || i8 >= c0423w.f1490m) {
                return;
            }
            if (i8 != c0401a.f1370b) {
                if (c0401a.f1372d != z8 && (interfaceC0674c03 = c0401a.f1371c) != null) {
                    interfaceC0674c03.cancel();
                }
                c0401a.f1372d = z8;
                c0401a.f1370b = i8;
                C0396I c0396i = this.f1357q.f1400m;
                AbstractC7354g m12742c = AbstractC7366s.m12742c();
                InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
                AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
                try {
                    long j8 = ((C0423w) c0396i.f1346f.getValue()).f1486i;
                    AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                    c0401a.f1371c = c0396i.f1356p.m1545a(i8, j8);
                } catch (Throwable th) {
                    AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                    throw th;
                }
            }
            if (!z8) {
                if (c0423w.f1488k - ((C0424x) AbstractC1147p.m2299K0(r3)).f1510p >= f8 || (interfaceC0674c0 = c0401a.f1371c) == null) {
                    return;
                }
                interfaceC0674c0.mo1543a();
                return;
            }
            C0424x c0424x = (C0424x) AbstractC1147p.m2307S0(r3);
            if (((c0424x.f1510p + c0424x.f1511q) + c0423w.f1493p) - c0423w.f1489l >= (-f8) || (interfaceC0674c02 = c0401a.f1371c) == null) {
                return;
            }
            interfaceC0674c02.mo1543a();
        }
    }

    /* renamed from: k */
    public final void m968k(int i8, int i9) {
        C0309z c0309z = this.f1344d;
        if (((C5130d0) c0309z.f1003b).m8389f() != i8 || ((C5130d0) c0309z.f1004c).m8389f() != i9) {
            this.f1354n.m10237f();
        }
        c0309z.m774p(i8, i9);
        c0309z.f1005d = null;
        C1351G c1351g = this.f1351k;
        if (c1351g != null) {
            c1351g.m2871k();
        }
    }

    public C0396I(int i8, int i9, C0401a c0401a) {
        this.f1341a = c0401a;
        C0309z c0309z = new C0309z();
        c0309z.f1003b = AbstractC5157r.m8562Q(i8);
        c0309z.f1004c = AbstractC5157r.m8562Q(i9);
        c0309z.f1006e = new C0666X(i8, 30, 100);
        this.f1344d = c0309z;
        this.f1345e = new C0406f(this);
        this.f1346f = AbstractC5157r.m8564S(AbstractC0400M.f1368b, C5112U.f20648o);
        this.f1347g = new C0013n();
        this.f1349i = new C12034q(new C0109A(1, this));
        this.f1350j = true;
        this.f1352l = new C0391D(this, 0);
        this.f1353m = new C0675d();
        this.f1354n = new C6080a();
        this.f1355o = new C0292i(1);
        c0401a.getClass();
        this.f1356p = new C0676d0(new C0390C(this, i8));
        this.f1357q = new C0406f(this);
        this.f1358r = new C0670a0();
        this.f1359s = AbstractC0653J.m1523j();
        Boolean bool = Boolean.FALSE;
        C5112U c5112u = C5112U.f20651r;
        this.f1360t = AbstractC5157r.m8564S(bool, c5112u);
        this.f1361u = AbstractC5157r.m8564S(bool, c5112u);
        this.f1362v = AbstractC0653J.m1523j();
        this.f1363w = new C11383m(AbstractC11330D0.f48070a, Float.valueOf(0.0f), new C11385n(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
