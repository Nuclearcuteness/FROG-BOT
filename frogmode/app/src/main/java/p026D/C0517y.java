package p026D;

import androidx.compose.foundation.lazy.layout.C6080a;
import java.util.List;
import p035E.InterfaceC0664V;
import p044F0.AbstractC1007U;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p244c1.EnumC6458m;

/* renamed from: D.y */
/* loaded from: classes3.dex */
public final class C0517y implements InterfaceC0664V {

    /* renamed from: a */
    public final int f1840a;

    /* renamed from: b */
    public final Object f1841b;

    /* renamed from: c */
    public final int f1842c;

    /* renamed from: d */
    public final EnumC6458m f1843d;

    /* renamed from: e */
    public final int f1844e;

    /* renamed from: f */
    public final int f1845f;

    /* renamed from: g */
    public final List f1846g;

    /* renamed from: h */
    public final long f1847h;

    /* renamed from: i */
    public final Object f1848i;

    /* renamed from: j */
    public final C6080a f1849j;

    /* renamed from: k */
    public final long f1850k;

    /* renamed from: l */
    public final int f1851l;

    /* renamed from: m */
    public final int f1852m;

    /* renamed from: n */
    public final int f1853n;

    /* renamed from: o */
    public final int f1854o;

    /* renamed from: p */
    public int f1855p = Integer.MIN_VALUE;

    /* renamed from: q */
    public int f1856q;

    /* renamed from: r */
    public int f1857r;

    /* renamed from: s */
    public final long f1858s;

    /* renamed from: t */
    public long f1859t;

    /* renamed from: u */
    public int f1860u;

    /* renamed from: v */
    public int f1861v;

    /* renamed from: w */
    public boolean f1862w;

    public C0517y(int i8, Object obj, int i9, int i10, EnumC6458m enumC6458m, int i11, int i12, List list, long j8, Object obj2, C6080a c6080a, long j9, int i13, int i14) {
        this.f1840a = i8;
        this.f1841b = obj;
        this.f1842c = i9;
        this.f1843d = enumC6458m;
        this.f1844e = i11;
        this.f1845f = i12;
        this.f1846g = list;
        this.f1847h = j8;
        this.f1848i = obj2;
        this.f1849j = c6080a;
        this.f1850k = j9;
        this.f1851l = i13;
        this.f1852m = i14;
        int size = list.size();
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            i15 = Math.max(i15, ((AbstractC1007U) list.get(i16)).f3639n);
        }
        this.f1853n = i15;
        int i17 = i10 + i15;
        this.f1854o = i17 >= 0 ? i17 : 0;
        this.f1858s = AbstractC3487a.m6332g(this.f1842c, i15);
        this.f1859t = 0L;
        this.f1860u = -1;
        this.f1861v = -1;
    }

    /* renamed from: a */
    public final void m1271a(int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f1855p = i11;
        if (this.f1843d == EnumC6458m.f26000n) {
            i9 = (i10 - i9) - this.f1842c;
        }
        this.f1859t = AbstractC3489c.m6465j(i9, i8);
        this.f1860u = i12;
        this.f1861v = i13;
        this.f1856q = -this.f1844e;
        this.f1857r = this.f1855p + this.f1845f;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: b */
    public final int mo999b() {
        return this.f1846g.size();
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: c */
    public final boolean mo1000c() {
        return true;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: d */
    public final void mo1001d() {
        this.f1862w = true;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: e */
    public final int mo1002e() {
        return this.f1854o;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: f */
    public final long mo1003f(int i8) {
        return this.f1859t;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: g */
    public final int mo1004g() {
        return this.f1852m;
    }

    @Override // p035E.InterfaceC0664V
    public final int getIndex() {
        return this.f1840a;
    }

    @Override // p035E.InterfaceC0664V
    public final Object getKey() {
        return this.f1841b;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: h */
    public final Object mo1005h(int i8) {
        return ((AbstractC1007U) this.f1846g.get(i8)).mo2102h();
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: i */
    public final int mo1006i() {
        return this.f1851l;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: j */
    public final long mo1007j() {
        return this.f1850k;
    }

    @Override // p035E.InterfaceC0664V
    /* renamed from: k */
    public final void mo1008k(int i8, int i9, int i10, int i11) {
        m1271a(i8, i9, i10, i11, -1, -1);
    }
}
