package p104M;

import java.util.LinkedHashMap;
import java.util.Map;
import p001A0.C0020b;
import p008B.C0242m;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1017c;
import p044F0.C1037n;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p062H0.AbstractC1364U;
import p062H0.AbstractC1382g;
import p062H0.C1353I;
import p062H0.InterfaceC1400p;
import p062H0.InterfaceC1409t0;
import p062H0.InterfaceC1418y;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3223k;
import p121O0.C3231s;
import p121O0.C3235w;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3608D;
import p137Q0.C3617M;
import p137Q0.C3620a;
import p137Q0.C3625f;
import p137Q0.InterfaceC3639t;
import p146R0.C3721A;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p180V0.InterfaceC4859h;
import p195W6.AbstractC5444k;
import p235b1.C6308j;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p249c7.InterfaceC6566e;
import p295i0.AbstractC7737p;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.AbstractC10743e;
import p377r0.C10745g;
import p442z0.AbstractC12295c;

/* renamed from: M.k */
/* loaded from: classes.dex */
public final class C2991k extends AbstractC7737p implements InterfaceC1418y, InterfaceC1400p, InterfaceC1409t0 {

    /* renamed from: A */
    public C3617M f10808A;

    /* renamed from: B */
    public InterfaceC4859h f10809B;

    /* renamed from: C */
    public int f10810C;

    /* renamed from: D */
    public boolean f10811D;

    /* renamed from: E */
    public int f10812E;

    /* renamed from: F */
    public int f10813F;

    /* renamed from: G */
    public Map f10814G;

    /* renamed from: H */
    public C2985e f10815H;

    /* renamed from: I */
    public C2990j f10816I;

    /* renamed from: J */
    public C2989i f10817J;

    /* renamed from: z */
    public String f10818z;

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: Y */
    public final /* synthetic */ boolean mo1546Y() {
        return false;
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC12295c.m19532i(m5279z0(abstractC1364U).m5275d(abstractC1364U.getLayoutDirection()).mo6763a());
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: a0 */
    public final /* synthetic */ boolean mo1547a0() {
        return false;
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        if (this.f31637y) {
            C2985e m5279z0 = m5279z0(c1353i);
            C3620a c3620a = m5279z0.f10772j;
            if (c3620a == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.f10815H + ", textSubstitution=" + this.f10817J + ')').toString());
            }
            InterfaceC10545u m11306w = c1353i.f4678m.f45701n.m11306w();
            boolean z8 = m5279z0.f10773k;
            if (z8) {
                long j8 = m5279z0.f10774l;
                m11306w.mo17011m();
                m11306w.mo17007i(0.0f, 0.0f, (int) (j8 >> 32), (int) (j8 & 4294967295L), 1);
            }
            try {
                C3608D c3608d = this.f10808A.f13123a;
                C6308j c6308j = c3608d.f13084m;
                if (c6308j == null) {
                    c6308j = C6308j.f25491b;
                }
                C6308j c6308j2 = c6308j;
                C10519a0 c10519a0 = c3608d.f13085n;
                if (c10519a0 == null) {
                    c10519a0 = C10519a0.f44660d;
                }
                C10519a0 c10519a02 = c10519a0;
                AbstractC10743e abstractC10743e = c3608d.f13087p;
                if (abstractC10743e == null) {
                    abstractC10743e = C10745g.f45705a;
                }
                AbstractC10743e abstractC10743e2 = abstractC10743e;
                AbstractC10543s mo10875e = c3608d.f13072a.mo10875e();
                if (mo10875e != null) {
                    c3620a.m6736g(m11306w, mo10875e, this.f10808A.f13123a.f13072a.mo10871a(), c10519a02, c6308j2, abstractC10743e2);
                } else {
                    long j9 = C10548x.f44721i;
                    if (j9 == 16) {
                        j9 = this.f10808A.m6725b() != 16 ? this.f10808A.m6725b() : C10548x.f44714b;
                    }
                    c3620a.m6735f(m11306w, j9, c10519a02, c6308j2, abstractC10743e2);
                }
                if (z8) {
                    m11306w.mo17009k();
                }
            } catch (Throwable th) {
                if (z8) {
                    m11306w.mo17009k();
                }
                throw th;
            }
        }
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return m5279z0(abstractC1364U).m5272a(i8, abstractC1364U.getLayoutDirection());
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return m5279z0(abstractC1364U).m5272a(i8, abstractC1364U.getLayoutDirection());
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        long j9;
        boolean z8;
        InterfaceC3639t interfaceC3639t;
        C2985e m5279z0 = m5279z0(interfaceC0999L);
        EnumC6458m layoutDirection = interfaceC0999L.getLayoutDirection();
        if (m5279z0.f10769g > 1) {
            C2982b c2982b = m5279z0.f10775m;
            C3617M c3617m = m5279z0.f10764b;
            InterfaceC6447b interfaceC6447b = m5279z0.f10771i;
            AbstractC5444k.m9025e(interfaceC6447b);
            C2982b m7171m = AbstractC4002a.m7171m(c2982b, layoutDirection, c3617m, interfaceC6447b, m5279z0.f10765c);
            m5279z0.f10775m = m7171m;
            j9 = m7171m.m5266a(m5279z0.f10769g, j8);
        } else {
            j9 = j8;
        }
        C3620a c3620a = m5279z0.f10772j;
        if (c3620a == null || (interfaceC3639t = m5279z0.f10776n) == null || interfaceC3639t.mo6764b() || layoutDirection != m5279z0.f10777o || (!C6446a.m11055b(j9, m5279z0.f10778p) && (C6446a.m11061h(j9) != C6446a.m11061h(m5279z0.f10778p) || C6446a.m11060g(j9) < c3620a.m6731b() || c3620a.f13131d.f13504c))) {
            C3620a m5273b = m5279z0.m5273b(j9, layoutDirection);
            m5279z0.f10778p = j9;
            long m6430J = AbstractC3489c.m6430J(j9, AbstractC3487a.m6332g(AbstractC12295c.m19532i(m5273b.m6733d()), AbstractC12295c.m19532i(m5273b.m6731b())));
            m5279z0.f10774l = m6430J;
            m5279z0.f10773k = m5279z0.f10766d != 3 && (((float) ((int) (m6430J >> 32))) < m5273b.m6733d() || ((float) ((int) (m6430J & 4294967295L))) < m5273b.m6731b());
            m5279z0.f10772j = m5273b;
            z8 = true;
        } else {
            if (!C6446a.m11055b(j9, m5279z0.f10778p)) {
                C3620a c3620a2 = m5279z0.f10772j;
                AbstractC5444k.m9025e(c3620a2);
                long m6430J2 = AbstractC3489c.m6430J(j9, AbstractC3487a.m6332g(AbstractC12295c.m19532i(Math.min(c3620a2.f13128a.f22653i.m6930b(), c3620a2.m6733d())), AbstractC12295c.m19532i(c3620a2.m6731b())));
                m5279z0.f10774l = m6430J2;
                m5279z0.f10773k = m5279z0.f10766d != 3 && (((float) ((int) (m6430J2 >> 32))) < c3620a2.m6733d() || ((float) ((int) (m6430J2 & 4294967295L))) < c3620a2.m6731b());
                m5279z0.f10778p = j9;
            }
            z8 = false;
        }
        InterfaceC3639t interfaceC3639t2 = m5279z0.f10776n;
        if (interfaceC3639t2 != null) {
            interfaceC3639t2.mo6764b();
        }
        C3620a c3620a3 = m5279z0.f10772j;
        AbstractC5444k.m9025e(c3620a3);
        long j10 = m5279z0.f10774l;
        if (z8) {
            AbstractC1382g.m3014o(this, 2).m3035Q0();
            Map map = this.f10814G;
            if (map == null) {
                map = new LinkedHashMap(2);
            }
            C1037n c1037n = AbstractC1017c.f3654a;
            C3721A c3721a = c3620a3.f13131d;
            map.put(c1037n, Integer.valueOf(Math.round(c3721a.m6884d(0))));
            map.put(AbstractC1017c.f3655b, Integer.valueOf(Math.round(c3721a.m6884d(c3721a.f13507f - 1))));
            this.f10814G = map;
        }
        int i8 = (int) (j10 >> 32);
        int i9 = (int) (j10 & 4294967295L);
        int min = Math.min(i8, 262142);
        int min2 = i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i8, 262142);
        int m6475o = AbstractC3489c.m6475o(min2 == Integer.MAX_VALUE ? min : min2);
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6449b(min, min2, Math.min(m6475o, i9), i9 != Integer.MAX_VALUE ? Math.min(m6475o, i9) : Integer.MAX_VALUE));
        Map map2 = this.f10814G;
        AbstractC5444k.m9025e(map2);
        return interfaceC0999L.mo1534l0(i8, i9, map2, new C0242m(mo2100d, 6));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC12295c.m19532i(m5279z0(abstractC1364U).m5275d(abstractC1364U.getLayoutDirection()).mo6765c());
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: i */
    public final void mo1548i(C3223k c3223k) {
        C2990j c2990j = this.f10816I;
        if (c2990j == null) {
            c2990j = new C2990j(this, 0);
            this.f10816I = c2990j;
        }
        C3625f c3625f = new C3625f(this.f10818z, null, 6);
        InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
        c3223k.m5610h(C3231s.f11676u, AbstractC4759u.m7871M(c3625f));
        C2989i c2989i = this.f10817J;
        if (c2989i != null) {
            boolean z8 = c2989i.f10804c;
            C3235w c3235w = C3231s.f11678w;
            InterfaceC6566e[] interfaceC6566eArr2 = AbstractC3234v.f11684a;
            InterfaceC6566e interfaceC6566e = interfaceC6566eArr2[15];
            c3235w.m5642a(c3223k, Boolean.valueOf(z8));
            C3625f c3625f2 = new C3625f(c2989i.f10803b, null, 6);
            C3235w c3235w2 = C3231s.f11677v;
            InterfaceC6566e interfaceC6566e2 = interfaceC6566eArr2[14];
            c3235w2.m5642a(c3223k, c3625f2);
        }
        c3223k.m5610h(AbstractC3222j.f11605j, new C3213a(null, new C2990j(this, 1)));
        c3223k.m5610h(AbstractC3222j.f11606k, new C3213a(null, new C2990j(this, 2)));
        c3223k.m5610h(AbstractC3222j.f11607l, new C3213a(null, new C0020b(16, this)));
        AbstractC3234v.m5633d(c3223k, c2990j);
    }

    /* renamed from: y0 */
    public final C2985e m5278y0() {
        if (this.f10815H == null) {
            this.f10815H = new C2985e(this.f10818z, this.f10808A, this.f10809B, this.f10810C, this.f10811D, this.f10812E, this.f10813F);
        }
        C2985e c2985e = this.f10815H;
        AbstractC5444k.m9025e(c2985e);
        return c2985e;
    }

    /* renamed from: z0 */
    public final C2985e m5279z0(InterfaceC6447b interfaceC6447b) {
        C2985e c2985e;
        C2989i c2989i = this.f10817J;
        if (c2989i != null && c2989i.f10804c && (c2985e = c2989i.f10805d) != null) {
            c2985e.m5274c(interfaceC6447b);
            return c2985e;
        }
        C2985e m5278y0 = m5278y0();
        m5278y0.m5274c(interfaceC6447b);
        return m5278y0;
    }
}
