package p026D;

import androidx.compose.foundation.lazy.layout.C6080a;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p000A.C0013n;
import p008B.C0208P;
import p009B0.C0292i;
import p020C2.C0445e;
import p035E.AbstractC0653J;
import p035E.C0670a0;
import p035E.C0675d;
import p035E.C0676d0;
import p035E.InterfaceC0674c0;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p062H0.C1351G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p206Y.C5707d;
import p244c1.C6446a;
import p247c4.C6505n;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p415w.EnumC11677k0;
import p432y.C12034q;
import p432y.EnumC11999d0;
import p432y.InterfaceC11945D0;

/* renamed from: D.K */
/* loaded from: classes3.dex */
public final class C0488K implements InterfaceC11945D0 {

    /* renamed from: t */
    public static final C6505n f1733t = AbstractC3488b.m6377R(C0503k.f1784p, C0515w.f1823q);

    /* renamed from: a */
    public final C0493a f1734a;

    /* renamed from: b */
    public final C0478A f1735b;

    /* renamed from: c */
    public final C5136g0 f1736c;

    /* renamed from: d */
    public final C0013n f1737d;

    /* renamed from: e */
    public float f1738e;

    /* renamed from: f */
    public final C12034q f1739f;

    /* renamed from: g */
    public final boolean f1740g;

    /* renamed from: h */
    public C1351G f1741h;

    /* renamed from: i */
    public final C0485H f1742i;

    /* renamed from: j */
    public final C0675d f1743j;

    /* renamed from: k */
    public final C6080a f1744k;

    /* renamed from: l */
    public final C0292i f1745l;

    /* renamed from: m */
    public final C0676d0 f1746m;

    /* renamed from: n */
    public final C0445e f1747n;

    /* renamed from: o */
    public final C0670a0 f1748o;

    /* renamed from: p */
    public final InterfaceC5122Z f1749p;

    /* renamed from: q */
    public final InterfaceC5122Z f1750q;

    /* renamed from: r */
    public final C5136g0 f1751r;

    /* renamed from: s */
    public final C5136g0 f1752s;

    public C0488K(int i8, int i9) {
        C0493a c0493a = new C0493a();
        c0493a.f1756m = -1;
        c0493a.f1758o = new C5707d(new InterfaceC0674c0[16]);
        this.f1734a = c0493a;
        this.f1735b = new C0478A(i8, i9);
        this.f1736c = AbstractC5157r.m8564S(AbstractC0491N.f1754a, C5112U.f20648o);
        this.f1737d = new C0013n();
        this.f1739f = new C12034q(new C0208P(3, this));
        this.f1740g = true;
        this.f1742i = new C0485H(this);
        this.f1743j = new C0675d();
        this.f1744k = new C6080a();
        this.f1745l = new C0292i(1);
        this.f1746m = new C0676d0(new C0484G(this, i8, 0));
        this.f1747n = new C0445e(1, this);
        this.f1748o = new C0670a0();
        this.f1749p = AbstractC0653J.m1523j();
        this.f1750q = AbstractC0653J.m1523j();
        Boolean bool = Boolean.FALSE;
        C5112U c5112u = C5112U.f20651r;
        this.f1751r = AbstractC5157r.m8564S(bool, c5112u);
        this.f1752s = AbstractC5157r.m8564S(bool, c5112u);
    }

    /* renamed from: i */
    public static Object m1259i(C0488K c0488k, int i8, AbstractC3097c abstractC3097c) {
        c0488k.getClass();
        Object mo961c = c0488k.mo961c(EnumC11677k0.f49443m, new C0487J(c0488k, i8, null), abstractC3097c);
        return mo961c == EnumC2975a.f10724m ? mo961c : C0900B.f3255a;
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: a */
    public final boolean mo959a() {
        return ((Boolean) this.f1752s.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: b */
    public final boolean mo960b() {
        return this.f1739f.mo960b();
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
        C0486I c0486i;
        int i8;
        C0488K c0488k;
        if (interfaceC2717d instanceof C0486I) {
            c0486i = (C0486I) interfaceC2717d;
            int i9 = c0486i.f1730u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0486i.f1730u = i9 - Integer.MIN_VALUE;
                Object obj = c0486i.f1728s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0486i.f1730u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c0486i.f1725p = this;
                    c0486i.f1726q = enumC11677k0;
                    c0486i.f1727r = interfaceC5044e;
                    c0486i.f1730u = 1;
                    if (this.f1743j.m1544i(c0486i) != enumC2975a) {
                        c0488k = this;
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
                interfaceC5044e = c0486i.f1727r;
                enumC11677k0 = c0486i.f1726q;
                c0488k = c0486i.f1725p;
                AbstractC4759u.m7881Y(obj);
                C12034q c12034q = c0488k.f1739f;
                c0486i.f1725p = null;
                c0486i.f1726q = null;
                c0486i.f1727r = null;
                c0486i.f1730u = 2;
            }
        }
        c0486i = new C0486I(this, interfaceC2717d);
        Object obj2 = c0486i.f1728s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0486i.f1730u;
        if (i8 != 0) {
        }
        C12034q c12034q2 = c0488k.f1739f;
        c0486i.f1725p = null;
        c0486i.f1726q = null;
        c0486i.f1727r = null;
        c0486i.f1730u = 2;
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: d */
    public final boolean mo962d() {
        return ((Boolean) this.f1751r.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: e */
    public final float mo963e(float f8) {
        return this.f1739f.mo963e(f8);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fd  */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1260f(C0516x c0516x, boolean z8) {
        Object obj;
        int i8;
        int i9;
        int i10;
        this.f1738e -= c0516x.f1829d;
        this.f1736c.setValue(c0516x);
        int i11 = 0;
        C0518z c0518z = c0516x.f1826a;
        this.f1752s.setValue(Boolean.valueOf(((c0518z != null ? c0518z.f1863a : 0) == 0 && c0516x.f1827b == 0) ? false : true));
        this.f1751r.setValue(Boolean.valueOf(c0516x.f1828c));
        C0478A c0478a = this.f1735b;
        if (z8) {
            int i12 = c0516x.f1827b;
            if (i12 >= 0.0f) {
                ((C5130d0) c0478a.f1701d).m8390g(i12);
                return;
            }
            c0478a.getClass();
            throw new IllegalStateException(("scrollOffset should be non-negative (" + i12 + ')').toString());
        }
        c0478a.getClass();
        if (c0518z != null) {
            C0517y[] c0517yArr = c0518z.f1864b;
            C0517y c0517y = c0517yArr.length == 0 ? null : c0517yArr[0];
            if (c0517y != null) {
                obj = c0517y.f1841b;
                c0478a.f1698a = obj;
                if (!c0478a.f1699b || c0516x.f1835j > 0) {
                    c0478a.f1699b = true;
                    i8 = c0516x.f1827b;
                    if (i8 >= 0.0f) {
                        throw new IllegalStateException(("scrollOffset should be non-negative (" + i8 + ')').toString());
                    }
                    if (c0518z != null) {
                        C0517y[] c0517yArr2 = c0518z.f1864b;
                        C0517y c0517y2 = c0517yArr2.length != 0 ? c0517yArr2[0] : null;
                        if (c0517y2 != null) {
                            i9 = c0517y2.f1840a;
                            c0478a.m1214f(i9, i8);
                        }
                    }
                    i9 = 0;
                    c0478a.m1214f(i9, i8);
                }
                if (this.f1740g) {
                    C0493a c0493a = this.f1734a;
                    if (c0493a.f1756m != -1) {
                        ?? r12 = c0516x.f1832g;
                        if (((Collection) r12).isEmpty()) {
                            return;
                        }
                        boolean z9 = c0493a.f1757n;
                        EnumC11999d0 enumC11999d0 = EnumC11999d0.f50656m;
                        EnumC11999d0 enumC11999d02 = c0516x.f1836k;
                        if (z9) {
                            C0517y c0517y3 = (C0517y) AbstractC1147p.m2307S0(r12);
                            i10 = (enumC11999d02 == enumC11999d0 ? c0517y3.f1860u : c0517y3.f1861v) + 1;
                        } else {
                            C0517y c0517y4 = (C0517y) AbstractC1147p.m2299K0(r12);
                            i10 = (enumC11999d02 == enumC11999d0 ? c0517y4.f1860u : c0517y4.f1861v) - 1;
                        }
                        if (c0493a.f1756m != i10) {
                            c0493a.f1756m = -1;
                            C5707d c5707d = (C5707d) c0493a.f1758o;
                            int i13 = c5707d.f22632o;
                            if (i13 > 0) {
                                Object[] objArr = c5707d.f22630m;
                                do {
                                    ((InterfaceC0674c0) objArr[i11]).cancel();
                                    i11++;
                                } while (i11 < i13);
                            }
                            c5707d.m9507g();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        obj = null;
        c0478a.f1698a = obj;
        if (!c0478a.f1699b) {
        }
        c0478a.f1699b = true;
        i8 = c0516x.f1827b;
        if (i8 >= 0.0f) {
        }
    }

    /* renamed from: g */
    public final C0516x m1261g() {
        return (C0516x) this.f1736c.getValue();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: h */
    public final void m1262h(float f8, C0516x c0516x) {
        int i8;
        int i9;
        boolean z8;
        int i10;
        int i11;
        int i12;
        if (this.f1740g) {
            C0493a c0493a = this.f1734a;
            c0493a.getClass();
            if (((Collection) c0516x.f1832g).isEmpty()) {
                return;
            }
            boolean z9 = f8 < 0.0f;
            EnumC11999d0 enumC11999d0 = EnumC11999d0.f50656m;
            EnumC11999d0 enumC11999d02 = c0516x.f1836k;
            ?? r9 = c0516x.f1832g;
            if (z9) {
                C0517y c0517y = (C0517y) AbstractC1147p.m2307S0(r9);
                i8 = (enumC11999d02 == enumC11999d0 ? c0517y.f1860u : c0517y.f1861v) + 1;
                i9 = ((C0517y) AbstractC1147p.m2307S0(r9)).f1840a + 1;
            } else {
                C0517y c0517y2 = (C0517y) AbstractC1147p.m2299K0(r9);
                i8 = (enumC11999d02 == enumC11999d0 ? c0517y2.f1860u : c0517y2.f1861v) - 1;
                i9 = ((C0517y) AbstractC1147p.m2299K0(r9)).f1840a - 1;
            }
            if (i9 < 0 || i9 >= c0516x.f1835j) {
                return;
            }
            int i13 = c0493a.f1756m;
            C5707d c5707d = (C5707d) c0493a.f1758o;
            if (i8 == i13 || i8 < 0) {
                z8 = z9;
            } else {
                if (c0493a.f1757n != z9 && (i12 = c5707d.f22632o) > 0) {
                    Object[] objArr = c5707d.f22630m;
                    int i14 = 0;
                    do {
                        ((InterfaceC0674c0) objArr[i14]).cancel();
                        i14++;
                    } while (i14 < i12);
                }
                c0493a.f1757n = z9;
                c0493a.f1756m = i8;
                c5707d.m9507g();
                C0445e c0445e = this.f1747n;
                c0445e.getClass();
                ArrayList arrayList = new ArrayList();
                C0488K c0488k = (C0488K) c0445e.f1553n;
                AbstractC7354g m12742c = AbstractC7366s.m12742c();
                InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
                AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
                try {
                    List list = (List) ((C0516x) c0488k.f1736c.getValue()).f1831f.mo350c(Integer.valueOf(i8));
                    int size = list.size();
                    int i15 = 0;
                    while (i15 < size) {
                        C0911j c0911j = (C0911j) list.get(i15);
                        List list2 = list;
                        C0488K c0488k2 = c0488k;
                        boolean z10 = z9;
                        int i16 = i15;
                        arrayList.add(c0488k.f1746m.m1545a(((Number) c0911j.f3268m).intValue(), ((C6446a) c0911j.f3269n).f25979a));
                        i15 = i16 + 1;
                        list = list2;
                        c0488k = c0488k2;
                        z9 = z10;
                    }
                    z8 = z9;
                    AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                    c5707d.m9504d(c5707d.f22632o, arrayList);
                } catch (Throwable th) {
                    AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                    throw th;
                }
            }
            if (!z8) {
                if (c0516x.f1833h - AbstractC6773z.m12092r((C0517y) AbstractC1147p.m2299K0(r9), enumC11999d02) >= f8 || (i10 = c5707d.f22632o) <= 0) {
                    return;
                }
                Object[] objArr2 = c5707d.f22630m;
                int i17 = 0;
                do {
                    ((InterfaceC0674c0) objArr2[i17]).mo1543a();
                    i17++;
                } while (i17 < i10);
                return;
            }
            C0517y c0517y3 = (C0517y) AbstractC1147p.m2307S0(r9);
            if (((AbstractC6773z.m12092r(c0517y3, enumC11999d02) + ((int) (enumC11999d02 == enumC11999d0 ? c0517y3.f1858s & 4294967295L : c0517y3.f1858s >> 32))) + c0516x.f1838m) - c0516x.f1834i >= (-f8) || (i11 = c5707d.f22632o) <= 0) {
                return;
            }
            Object[] objArr3 = c5707d.f22630m;
            int i18 = 0;
            do {
                ((InterfaceC0674c0) objArr3[i18]).mo1543a();
                i18++;
            } while (i18 < i11);
        }
    }
}
