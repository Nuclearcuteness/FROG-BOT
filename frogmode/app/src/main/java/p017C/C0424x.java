package p017C;

import androidx.compose.foundation.lazy.layout.C6080a;
import java.util.List;
import p035E.C0647D;
import p035E.C0715z;
import p035E.InterfaceC0664V;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p129P.AbstractC3489c;
import p140Q3.AbstractC3656a;
import p244c1.C6454i;
import p244c1.EnumC6458m;
import p293h7.AbstractC7635F;
import p295i0.C7729h;
import p295i0.InterfaceC7724c;
import p385s0.C10849c;

/* renamed from: C.x */
/* loaded from: classes.dex */
public final class C0424x implements InterfaceC0664V {

    /* renamed from: a */
    public final int f1495a;

    /* renamed from: b */
    public final List f1496b;

    /* renamed from: c */
    public final boolean f1497c;

    /* renamed from: d */
    public final InterfaceC7724c f1498d;

    /* renamed from: e */
    public final C7729h f1499e;

    /* renamed from: f */
    public final EnumC6458m f1500f;

    /* renamed from: g */
    public final boolean f1501g;

    /* renamed from: h */
    public final int f1502h;

    /* renamed from: i */
    public final int f1503i;

    /* renamed from: j */
    public final int f1504j;

    /* renamed from: k */
    public final long f1505k;

    /* renamed from: l */
    public final Object f1506l;

    /* renamed from: m */
    public final Object f1507m;

    /* renamed from: n */
    public final C6080a f1508n;

    /* renamed from: o */
    public final long f1509o;

    /* renamed from: p */
    public int f1510p;

    /* renamed from: q */
    public final int f1511q;

    /* renamed from: r */
    public final int f1512r;

    /* renamed from: s */
    public final int f1513s;

    /* renamed from: t */
    public boolean f1514t;

    /* renamed from: u */
    public int f1515u = Integer.MIN_VALUE;

    /* renamed from: v */
    public int f1516v;

    /* renamed from: w */
    public int f1517w;

    /* renamed from: x */
    public final int[] f1518x;

    public C0424x(int i8, List list, boolean z8, InterfaceC7724c interfaceC7724c, C7729h c7729h, EnumC6458m enumC6458m, boolean z9, int i9, int i10, int i11, long j8, Object obj, Object obj2, C6080a c6080a, long j9) {
        this.f1495a = i8;
        this.f1496b = list;
        this.f1497c = z8;
        this.f1498d = interfaceC7724c;
        this.f1499e = c7729h;
        this.f1500f = enumC6458m;
        this.f1501g = z9;
        this.f1502h = i9;
        this.f1503i = i10;
        this.f1504j = i11;
        this.f1505k = j8;
        this.f1506l = obj;
        this.f1507m = obj2;
        this.f1508n = c6080a;
        this.f1509o = j9;
        int size = list.size();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC1007U abstractC1007U = (AbstractC1007U) list.get(i14);
            boolean z10 = this.f1497c;
            i12 += z10 ? abstractC1007U.f3639n : abstractC1007U.f3638m;
            i13 = Math.max(i13, !z10 ? abstractC1007U.f3639n : abstractC1007U.f3638m);
        }
        this.f1511q = i12;
        int i15 = i12 + this.f1504j;
        this.f1512r = i15 >= 0 ? i15 : 0;
        this.f1513s = i13;
        this.f1518x = new int[this.f1496b.size() * 2];
    }

    /* renamed from: a */
    public final int m998a(long j8) {
        return (int) (this.f1497c ? j8 & 4294967295L : j8 >> 32);
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: b */
    public final int mo999b() {
        return this.f1496b.size();
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: c */
    public final boolean mo1000c() {
        return this.f1497c;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: d */
    public final void mo1001d() {
        this.f1514t = true;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: e */
    public final int mo1002e() {
        return this.f1512r;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: f */
    public final long mo1003f(int i8) {
        int i9 = i8 * 2;
        int[] iArr = this.f1518x;
        return AbstractC3489c.m6465j(iArr[i9], iArr[i9 + 1]);
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: g */
    public final int mo1004g() {
        return 1;
    }

    @Override // p035E.InterfaceC0664V
    public final int getIndex() {
        return this.f1495a;
    }

    @Override // p035E.InterfaceC0664V
    public final Object getKey() {
        return this.f1506l;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: h */
    public final Object mo1005h(int i8) {
        return ((AbstractC1007U) this.f1496b.get(i8)).mo2102h();
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: i */
    public final int mo1006i() {
        return 0;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: j */
    public final long mo1007j() {
        return this.f1509o;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: k */
    public final void mo1008k(int i8, int i9, int i10, int i11) {
        m1010m(i8, i10, i11);
    }

    /* renamed from: l */
    public final void m1009l(AbstractC1006T abstractC1006T, boolean z8) {
        C0647D c0647d;
        List list;
        char c6;
        int i8;
        int i9;
        if (this.f1515u == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list2 = this.f1496b;
        int size = list2.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC1007U abstractC1007U = (AbstractC1007U) list2.get(i10);
            int i11 = this.f1516v;
            boolean z9 = this.f1497c;
            int i12 = i11 - (z9 ? abstractC1007U.f3639n : abstractC1007U.f3638m);
            int i13 = this.f1517w;
            long mo1003f = mo1003f(i10);
            C0647D m10233a = this.f1508n.m10233a(i10, this.f1506l);
            C10849c c10849c = null;
            if (m10233a != null) {
                if (z8) {
                    m10233a.f2307p = mo1003f;
                    c0647d = m10233a;
                    list = list2;
                    c6 = ' ';
                } else {
                    list = list2;
                    c6 = ' ';
                    long j8 = m10233a.f2307p;
                    int i14 = C0647D.f2291r;
                    if (C6454i.m11108b(j8, AbstractC3656a.m6778C())) {
                        c0647d = m10233a;
                    } else {
                        c0647d = m10233a;
                        mo1003f = c0647d.f2307p;
                    }
                    long m11110d = C6454i.m11110d(mo1003f, ((C6454i) c0647d.f2306o.getValue()).f25992a);
                    if (((m998a(mo1003f) <= i12 && m998a(m11110d) <= i12) || (m998a(mo1003f) >= i13 && m998a(m11110d) >= i13)) && ((Boolean) c0647d.f2297f.getValue()).booleanValue()) {
                        AbstractC7635F.m13243x(c0647d.f2292a, null, null, new C0715z(c0647d, null), 3);
                    }
                    mo1003f = m11110d;
                }
                c10849c = c0647d.f2303l;
            } else {
                c0647d = m10233a;
                list = list2;
                c6 = ' ';
            }
            if (this.f1501g) {
                if (z9) {
                    i8 = (int) (mo1003f >> c6);
                } else {
                    i8 = (this.f1515u - ((int) (mo1003f >> c6))) - (z9 ? abstractC1007U.f3639n : abstractC1007U.f3638m);
                }
                if (z9) {
                    i9 = (this.f1515u - ((int) (mo1003f & 4294967295L))) - (z9 ? abstractC1007U.f3639n : abstractC1007U.f3638m);
                } else {
                    i9 = (int) (mo1003f & 4294967295L);
                }
                mo1003f = AbstractC3489c.m6465j(i8, i9);
            }
            long m11110d2 = C6454i.m11110d(mo1003f, this.f1505k);
            if (!z8 && c0647d != null) {
                c0647d.f2302k = m11110d2;
            }
            if (z9) {
                if (c10849c != null) {
                    abstractC1006T.getClass();
                    AbstractC1006T.m2107a(abstractC1006T, abstractC1007U);
                    abstractC1007U.mo2120g0(C6454i.m11110d(m11110d2, abstractC1007U.f3642q), 0.0f, c10849c);
                } else {
                    AbstractC1006T.m2114j(abstractC1006T, abstractC1007U, m11110d2);
                }
            } else if (c10849c == null) {
                AbstractC1006T.m2112h(abstractC1006T, abstractC1007U, m11110d2);
            } else if (abstractC1006T.mo2080b() == EnumC6458m.f25999m || abstractC1006T.mo2081c() == 0) {
                AbstractC1006T.m2107a(abstractC1006T, abstractC1007U);
                abstractC1007U.mo2120g0(C6454i.m11110d(m11110d2, abstractC1007U.f3642q), 0.0f, c10849c);
            } else {
                long m6465j = AbstractC3489c.m6465j((abstractC1006T.mo2081c() - abstractC1007U.f3638m) - ((int) (m11110d2 >> c6)), (int) (m11110d2 & 4294967295L));
                AbstractC1006T.m2107a(abstractC1006T, abstractC1007U);
                abstractC1007U.mo2120g0(C6454i.m11110d(m6465j, abstractC1007U.f3642q), 0.0f, c10849c);
            }
            i10++;
            list2 = list;
        }
    }

    /* renamed from: m */
    public final void m1010m(int i8, int i9, int i10) {
        int i11;
        this.f1510p = i8;
        boolean z8 = this.f1497c;
        this.f1515u = z8 ? i10 : i9;
        List list = this.f1496b;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            AbstractC1007U abstractC1007U = (AbstractC1007U) list.get(i12);
            int i13 = i12 * 2;
            int[] iArr = this.f1518x;
            if (z8) {
                InterfaceC7724c interfaceC7724c = this.f1498d;
                if (interfaceC7724c == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i13] = interfaceC7724c.mo13354a(abstractC1007U.f3638m, i9, this.f1500f);
                iArr[i13 + 1] = i8;
                i11 = abstractC1007U.f3639n;
            } else {
                iArr[i13] = i8;
                int i14 = i13 + 1;
                C7729h c7729h = this.f1499e;
                if (c7729h == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr[i14] = c7729h.m13356a(abstractC1007U.f3639n, i10);
                i11 = abstractC1007U.f3638m;
            }
            i8 += i11;
        }
        this.f1516v = -this.f1502h;
        this.f1517w = this.f1515u + this.f1503i;
    }
}
