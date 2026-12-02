package p043F;

import java.util.Collection;
import p000A.C0013n;
import p004A3.C0109A;
import p004A3.C0143q;
import p009B0.C0292i;
import p009B0.C0307x;
import p017C.C0391D;
import p035E.AbstractC0653J;
import p035E.C0666X;
import p035E.C0670a0;
import p035E.C0675d;
import p035E.C0676d0;
import p035E.InterfaceC0674c0;
import p041E6.C0900B;
import p042E7.C0932e;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p244c1.InterfaceC6447b;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p407v.C11368e0;
import p415w.EnumC11677k0;
import p432y.C12034q;
import p432y.EnumC11999d0;
import p432y.InterfaceC11945D0;

/* renamed from: F.J */
/* loaded from: classes.dex */
public abstract class AbstractC0954J implements InterfaceC11945D0 {

    /* renamed from: A */
    public final C0670a0 f3435A;

    /* renamed from: B */
    public final InterfaceC5122Z f3436B;

    /* renamed from: C */
    public final InterfaceC5122Z f3437C;

    /* renamed from: D */
    public final C5136g0 f3438D;

    /* renamed from: E */
    public final C5136g0 f3439E;

    /* renamed from: F */
    public final C5136g0 f3440F;

    /* renamed from: G */
    public final C5136g0 f3441G;

    /* renamed from: a */
    public final C5136g0 f3442a;

    /* renamed from: b */
    public final C0307x f3443b;

    /* renamed from: c */
    public final C0932e f3444c;

    /* renamed from: d */
    public int f3445d;

    /* renamed from: e */
    public int f3446e;

    /* renamed from: f */
    public long f3447f;

    /* renamed from: g */
    public long f3448g;

    /* renamed from: h */
    public float f3449h;

    /* renamed from: i */
    public float f3450i;

    /* renamed from: j */
    public final C12034q f3451j;

    /* renamed from: k */
    public final boolean f3452k;

    /* renamed from: l */
    public int f3453l;

    /* renamed from: m */
    public InterfaceC0674c0 f3454m;

    /* renamed from: n */
    public boolean f3455n;

    /* renamed from: o */
    public final C5136g0 f3456o;

    /* renamed from: p */
    public InterfaceC6447b f3457p;

    /* renamed from: q */
    public final C0013n f3458q;

    /* renamed from: r */
    public final C5130d0 f3459r;

    /* renamed from: s */
    public final C5130d0 f3460s;

    /* renamed from: t */
    public final C5083F f3461t;

    /* renamed from: u */
    public final C0676d0 f3462u;

    /* renamed from: v */
    public final C0292i f3463v;

    /* renamed from: w */
    public final C0675d f3464w;

    /* renamed from: x */
    public final C5136g0 f3465x;

    /* renamed from: y */
    public final C0391D f3466y;

    /* renamed from: z */
    public long f3467z;

    public AbstractC0954J(int i8, float f8) {
        double d8 = f8;
        if (-0.5d > d8 || d8 > 0.5d) {
            throw new IllegalArgumentException(AbstractC10303E.m16469w("currentPageOffsetFraction ", f8, " is not within the range -0.5 to 0.5").toString());
        }
        C10333c c10333c = new C10333c(0L);
        C5112U c5112u = C5112U.f20651r;
        this.f3442a = AbstractC5157r.m8564S(c10333c, c5112u);
        this.f3443b = new C0307x(5, this);
        this.f3444c = new C0932e(i8, f8, this);
        this.f3445d = i8;
        this.f3447f = Long.MAX_VALUE;
        this.f3451j = new C12034q(new C0109A(6, this));
        this.f3452k = true;
        this.f3453l = -1;
        this.f3456o = AbstractC5157r.m8564S(AbstractC0959O.f3478b, C5112U.f20648o);
        this.f3457p = AbstractC0959O.f3479c;
        this.f3458q = new C0013n();
        this.f3459r = AbstractC5157r.m8562Q(-1);
        this.f3460s = AbstractC5157r.m8562Q(i8);
        this.f3461t = AbstractC5157r.m8553H(new C0953I(this, 0), c5112u);
        AbstractC5157r.m8553H(new C0953I(this, 1), c5112u);
        this.f3462u = new C0676d0(null);
        this.f3463v = new C0292i(1);
        this.f3464w = new C0675d();
        this.f3465x = AbstractC5157r.m8564S(null, c5112u);
        this.f3466y = new C0391D(this, 1);
        this.f3467z = AbstractC3489c.m6451c(0, 0, 0, 15);
        this.f3435A = new C0670a0();
        this.f3436B = AbstractC0653J.m1523j();
        this.f3437C = AbstractC0653J.m1523j();
        Boolean bool = Boolean.FALSE;
        this.f3438D = AbstractC5157r.m8564S(bool, c5112u);
        this.f3439E = AbstractC5157r.m8564S(bool, c5112u);
        this.f3440F = AbstractC5157r.m8564S(bool, c5112u);
        this.f3441G = AbstractC5157r.m8564S(bool, c5112u);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
    
        if (r6.f3451j.mo961c(r7, r8, r0) != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if (r9 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m2045s(AbstractC0954J abstractC0954J, EnumC11677k0 enumC11677k0, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        C0951G c0951g;
        int i8;
        if (interfaceC2717d instanceof C0951G) {
            c0951g = (C0951G) interfaceC2717d;
            int i9 = c0951g.f3429u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0951g.f3429u = i9 - Integer.MIN_VALUE;
                Object obj = c0951g.f3427s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0951g.f3429u;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c0951g.f3424p = abstractC0954J;
                    c0951g.f3425q = enumC11677k0;
                    c0951g.f3426r = interfaceC5044e;
                    c0951g.f3429u = 1;
                    Object m1544i = abstractC0954J.f3464w.m1544i(c0951g);
                    if (m1544i != enumC2975a) {
                        m1544i = c0900b;
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC0954J = c0951g.f3424p;
                        AbstractC4759u.m7881Y(obj);
                        abstractC0954J.f3459r.m8390g(-1);
                        return c0900b;
                    }
                    interfaceC5044e = c0951g.f3426r;
                    enumC11677k0 = c0951g.f3425q;
                    abstractC0954J = c0951g.f3424p;
                    AbstractC4759u.m7881Y(obj);
                }
                if (!abstractC0954J.f3451j.mo960b()) {
                    abstractC0954J.f3460s.m8390g(abstractC0954J.m2050j());
                }
                c0951g.f3424p = abstractC0954J;
                c0951g.f3425q = null;
                c0951g.f3426r = null;
                c0951g.f3429u = 2;
            }
        }
        c0951g = new C0951G(abstractC0954J, interfaceC2717d);
        Object obj2 = c0951g.f3427s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0951g.f3429u;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        if (!abstractC0954J.f3451j.mo960b()) {
        }
        c0951g.f3424p = abstractC0954J;
        c0951g.f3425q = null;
        c0951g.f3426r = null;
        c0951g.f3429u = 2;
    }

    /* renamed from: t */
    public static Object m2046t(C0966e c0966e, int i8, AbstractC3103i abstractC3103i) {
        c0966e.getClass();
        Object mo961c = c0966e.mo961c(EnumC11677k0.f49443m, new C0952H(c0966e, i8, null), abstractC3103i);
        return mo961c == EnumC2975a.f10724m ? mo961c : C0900B.f3255a;
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: a */
    public final boolean mo959a() {
        return ((Boolean) this.f3439E.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: b */
    public final boolean mo960b() {
        return this.f3451j.mo960b();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: c */
    public final Object mo961c(EnumC11677k0 enumC11677k0, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        return m2045s(this, enumC11677k0, interfaceC5044e, interfaceC2717d);
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: d */
    public final boolean mo962d() {
        return ((Boolean) this.f3438D.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: e */
    public final float mo963e(float f8) {
        return this.f3451j.mo963e(f8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r5v5, types: [v.l] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2047f(int i8, C11368e0 c11368e0, AbstractC3097c abstractC3097c) {
        C0950F c0950f;
        int i9;
        AbstractC0954J abstractC0954J;
        C11368e0 c11368e02;
        double d8;
        int i10 = i8;
        if (abstractC3097c instanceof C0950F) {
            c0950f = (C0950F) abstractC3097c;
            int i11 = c0950f.f3423u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0950f.f3423u = i11 - Integer.MIN_VALUE;
                Object obj = c0950f.f3421s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c0950f.f3423u;
                C0900B c0900b = C0900B.f3255a;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if ((i10 != m2050j() || ((C5128c0) this.f3444c.f3312d).m8386f() != 0.0f) && mo2052l() != 0) {
                        c0950f.f3418p = this;
                        c0950f.f3419q = c11368e0;
                        c0950f.f3420r = i10;
                        c0950f.f3423u = 1;
                        Object m1544i = this.f3464w.m1544i(c0950f);
                        if (m1544i != enumC2975a) {
                            m1544i = c0900b;
                        }
                        if (m1544i != enumC2975a) {
                            abstractC0954J = this;
                            c11368e02 = c11368e0;
                        }
                    }
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                i10 = c0950f.f3420r;
                ?? r52 = c0950f.f3419q;
                abstractC0954J = c0950f.f3418p;
                AbstractC4759u.m7881Y(obj);
                c11368e02 = r52;
                d8 = 0.0f;
                if (-0.5d <= d8 || d8 > 0.5d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("pageOffsetFraction ", 0.0f, " is not within the range -0.5 to 0.5").toString());
                }
                C0143q c0143q = new C0143q(4, abstractC0954J);
                c0950f.f3418p = null;
                c0950f.f3419q = null;
                c0950f.f3423u = 2;
                float f8 = AbstractC0959O.f3477a;
                C0307x c0307x = abstractC0954J.f3443b;
                Object mo734l = c0307x.mo734l(new C0957M(c0143q, abstractC0954J.m2049i(i10), c0307x, 0.0f * abstractC0954J.m2054n(), c11368e02, null), c0950f);
                if (mo734l != enumC2975a) {
                    mo734l = c0900b;
                }
                return mo734l == enumC2975a ? enumC2975a : c0900b;
            }
        }
        c0950f = new C0950F(this, abstractC3097c);
        Object obj2 = c0950f.f3421s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c0950f.f3423u;
        C0900B c0900b2 = C0900B.f3255a;
        if (i9 != 0) {
        }
        d8 = 0.0f;
        if (-0.5d <= d8) {
        }
        throw new IllegalArgumentException(AbstractC10303E.m16469w("pageOffsetFraction ", 0.0f, " is not within the range -0.5 to 0.5").toString());
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: h */
    public final void m2048h(C0947C c0947c, boolean z8) {
        C0932e c0932e = this.f3444c;
        boolean z9 = true;
        if (z8) {
            ((C5128c0) c0932e.f3312d).m8387g(c0947c.f3409l);
        } else {
            c0932e.getClass();
            C0973l c0973l = c0947c.f3408k;
            c0932e.f3313e = c0973l != null ? c0973l.f3531e : null;
            boolean z10 = c0932e.f3309a;
            ?? r52 = c0947c.f3398a;
            if (z10 || !((Collection) r52).isEmpty()) {
                c0932e.f3309a = true;
                int i8 = c0973l != null ? c0973l.f3527a : 0;
                float f8 = c0947c.f3409l;
                ((C5130d0) c0932e.f3311c).m8390g(i8);
                ((C0666X) c0932e.f3314f).m1536a(i8);
                ((C5128c0) c0932e.f3312d).m8387g(f8);
            }
            if (this.f3453l != -1 && !((Collection) r52).isEmpty()) {
                boolean z11 = this.f3455n;
                int i9 = c0947c.f3406i;
                if (this.f3453l != (z11 ? ((C0973l) AbstractC1147p.m2307S0(r52)).f3527a + i9 + 1 : (((C0973l) AbstractC1147p.m2299K0(r52)).f3527a - i9) - 1)) {
                    this.f3453l = -1;
                    InterfaceC0674c0 interfaceC0674c0 = this.f3454m;
                    if (interfaceC0674c0 != null) {
                        interfaceC0674c0.cancel();
                    }
                    this.f3454m = null;
                }
            }
        }
        this.f3456o.setValue(c0947c);
        this.f3438D.setValue(Boolean.valueOf(c0947c.f3411n));
        C0973l c0973l2 = c0947c.f3407j;
        if ((c0973l2 != null ? c0973l2.f3527a : 0) == 0 && c0947c.f3410m == 0) {
            z9 = false;
        }
        this.f3439E.setValue(Boolean.valueOf(z9));
        if (c0973l2 != null) {
            this.f3445d = c0973l2.f3527a;
        }
        this.f3446e = c0947c.f3410m;
        AbstractC7354g m12742c = AbstractC7366s.m12742c();
        InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
        AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
        try {
            if (Math.abs(this.f3450i) > 0.5f && this.f3452k && m2057q(this.f3450i)) {
                m2058r(this.f3450i, c0947c);
            }
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
            this.f3447f = AbstractC0959O.m2059a(c0947c, mo2052l());
            mo2052l();
            EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
            EnumC11999d0 enumC11999d02 = c0947c.f3402e;
            long m2043a = c0947c.m2043a();
            int i10 = (int) (enumC11999d02 == enumC11999d0 ? m2043a >> 32 : m2043a & 4294967295L);
            c0947c.f3412o.getClass();
            this.f3448g = AbstractC3487a.m6301E(0, 0, i10);
        } catch (Throwable th) {
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
            throw th;
        }
    }

    /* renamed from: i */
    public final int m2049i(int i8) {
        if (mo2052l() > 0) {
            return AbstractC3487a.m6301E(i8, 0, mo2052l() - 1);
        }
        return 0;
    }

    /* renamed from: j */
    public final int m2050j() {
        return ((C5130d0) this.f3444c.f3311c).m8389f();
    }

    /* renamed from: k */
    public final C0947C m2051k() {
        return (C0947C) this.f3456o.getValue();
    }

    /* renamed from: l */
    public abstract int mo2052l();

    /* renamed from: m */
    public final int m2053m() {
        return ((C0947C) this.f3456o.getValue()).f3399b;
    }

    /* renamed from: n */
    public final int m2054n() {
        return ((C0947C) this.f3456o.getValue()).f3400c + m2053m();
    }

    /* renamed from: o */
    public final int m2055o() {
        return ((Number) this.f3461t.getValue()).intValue();
    }

    /* renamed from: p */
    public final long m2056p() {
        return ((C10333c) this.f3442a.getValue()).f44133a;
    }

    /* renamed from: q */
    public final boolean m2057q(float f8) {
        if (m2051k().f3402e == EnumC11999d0.f50656m) {
            if (Math.signum(f8) == Math.signum(-C10333c.m16534g(m2056p()))) {
                return true;
            }
        } else if (Math.signum(f8) == Math.signum(-C10333c.m16533f(m2056p()))) {
            return true;
        }
        return ((int) C10333c.m16533f(m2056p())) == 0 && ((int) C10333c.m16534g(m2056p())) == 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: r */
    public final void m2058r(float f8, C0947C c0947c) {
        InterfaceC0674c0 interfaceC0674c0;
        InterfaceC0674c0 interfaceC0674c02;
        InterfaceC0674c0 interfaceC0674c03;
        if (this.f3452k) {
            ?? r02 = c0947c.f3398a;
            if (((Collection) r02).isEmpty()) {
                return;
            }
            boolean z8 = f8 > 0.0f;
            int i8 = c0947c.f3406i;
            int i9 = z8 ? ((C0973l) AbstractC1147p.m2307S0(r02)).f3527a + i8 + 1 : (((C0973l) AbstractC1147p.m2299K0(r02)).f3527a - i8) - 1;
            if (i9 < 0 || i9 >= mo2052l()) {
                return;
            }
            if (i9 != this.f3453l) {
                if (this.f3455n != z8 && (interfaceC0674c03 = this.f3454m) != null) {
                    interfaceC0674c03.cancel();
                }
                this.f3455n = z8;
                this.f3453l = i9;
                this.f3454m = this.f3462u.m1545a(i9, this.f3467z);
            }
            if (z8) {
                if ((((C0973l) AbstractC1147p.m2307S0(r02)).f3539m + (c0947c.f3399b + c0947c.f3400c)) - c0947c.f3404g >= f8 || (interfaceC0674c02 = this.f3454m) == null) {
                    return;
                }
                interfaceC0674c02.mo1543a();
                return;
            }
            if (c0947c.f3403f - ((C0973l) AbstractC1147p.m2299K0(r02)).f3539m >= (-f8) || (interfaceC0674c0 = this.f3454m) == null) {
                return;
            }
            interfaceC0674c0.mo1543a();
        }
    }
}
