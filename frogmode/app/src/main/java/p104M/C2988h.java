package p104M;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p001A0.C0020b;
import p008B.C0242m;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1017c;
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
import p129P.AbstractC3489c;
import p137Q0.C3608D;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p137Q0.C3634o;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p207Y0.AbstractC5718i;
import p235b1.C6308j;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p249c7.InterfaceC6566e;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p350o0.C10334d;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.AbstractC10743e;
import p377r0.C10745g;
import p442z0.AbstractC12295c;

/* renamed from: M.h */
/* loaded from: classes.dex */
public final class C2988h extends AbstractC7737p implements InterfaceC1418y, InterfaceC1400p, InterfaceC1409t0 {

    /* renamed from: A */
    public C3617M f10787A;

    /* renamed from: B */
    public InterfaceC4859h f10788B;

    /* renamed from: C */
    public InterfaceC5042c f10789C;

    /* renamed from: D */
    public int f10790D;

    /* renamed from: E */
    public boolean f10791E;

    /* renamed from: F */
    public int f10792F;

    /* renamed from: G */
    public int f10793G;

    /* renamed from: H */
    public List f10794H;

    /* renamed from: I */
    public InterfaceC5042c f10795I;

    /* renamed from: J */
    public InterfaceC5042c f10796J;

    /* renamed from: K */
    public Map f10797K;

    /* renamed from: L */
    public C2984d f10798L;

    /* renamed from: M */
    public C2987g f10799M;

    /* renamed from: N */
    public C2986f f10800N;

    /* renamed from: z */
    public C3625f f10801z;

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: Y */
    public final /* synthetic */ boolean mo1546Y() {
        return false;
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC12295c.m19532i(m5277z0(abstractC1364U).m5270d(abstractC1364U.getLayoutDirection()).mo6763a());
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: a0 */
    public final /* synthetic */ boolean mo1547a0() {
        return false;
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        if (!this.f31637y) {
            return;
        }
        InterfaceC10545u m11306w = c1353i.f4678m.f45701n.m11306w();
        C3613I c3613i = m5277z0(c1353i).f10760n;
        if (c3613i == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        boolean z8 = true;
        boolean z9 = c3613i.m6701d() && this.f10790D != 3;
        if (z9) {
            long j8 = c3613i.f13107c;
            C10334d m16111N = AbstractC10108l.m16111N(0L, AbstractC10102f.m16043J((int) (j8 >> 32), (int) (j8 & 4294967295L)));
            m11306w.mo17011m();
            m11306w.mo16999a(m16111N);
        }
        try {
            C3608D c3608d = this.f10787A.f13123a;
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
            C3634o c3634o = c3613i.f13106b;
            if (mo10875e != null) {
                AbstractC5718i.m9524a(c3634o, m11306w, mo10875e, this.f10787A.f13123a.f13072a.mo10871a(), c10519a02, c6308j2, abstractC10743e2);
            } else {
                long j9 = C10548x.f44721i;
                if (j9 == 16) {
                    j9 = this.f10787A.m6725b() != 16 ? this.f10787A.m6725b() : C10548x.f44714b;
                }
                C3634o.m6753g(c3634o, m11306w, j9, c10519a02, c6308j2, abstractC10743e2);
            }
            if (z9) {
                m11306w.mo17009k();
            }
            C2986f c2986f = this.f10800N;
            if (!((c2986f == null || !c2986f.f10783c) ? AbstractC12295c.m19548y(this.f10801z) : false)) {
                List list = this.f10794H;
                if (list != null && !list.isEmpty()) {
                    z8 = false;
                }
                if (z8) {
                    return;
                }
            }
            c1353i.m2900a();
        } finally {
        }
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return m5277z0(abstractC1364U).m5267a(i8, abstractC1364U.getLayoutDirection());
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return m5277z0(abstractC1364U).m5267a(i8, abstractC1364U.getLayoutDirection());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0124  */
    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        C3613I c3613i;
        C2984d m5277z0 = m5277z0(interfaceC0999L);
        EnumC6458m layoutDirection = interfaceC0999L.getLayoutDirection();
        boolean z8 = true;
        if (m5277z0.f10753g > 1) {
            C2982b c2982b = m5277z0.f10755i;
            C3617M c3617m = m5277z0.f10748b;
            InterfaceC6447b interfaceC6447b = m5277z0.f10757k;
            AbstractC5444k.m9025e(interfaceC6447b);
            C2982b m7171m = AbstractC4002a.m7171m(c2982b, layoutDirection, c3617m, interfaceC6447b, m5277z0.f10749c);
            m5277z0.f10755i = m7171m;
            j8 = m7171m.m5266a(m5277z0.f10753g, j8);
        }
        C3613I c3613i2 = m5277z0.f10760n;
        if (c3613i2 != null) {
            C3634o c3634o = c3613i2.f13106b;
            if (!c3634o.f13170a.mo6764b()) {
                C3612H c3612h = c3613i2.f13105a;
                if (layoutDirection == c3612h.f13102h) {
                    long j9 = c3612h.f13104j;
                    if (C6446a.m11055b(j8, j9) || (C6446a.m11061h(j8) == C6446a.m11061h(j9) && C6446a.m11060g(j8) >= c3634o.f13174e && !c3634o.f13172c)) {
                        C3613I c3613i3 = m5277z0.f10760n;
                        AbstractC5444k.m9025e(c3613i3);
                        if (C6446a.m11055b(j8, c3613i3.f13105a.f13104j)) {
                            z8 = false;
                        } else {
                            C3613I c3613i4 = m5277z0.f10760n;
                            AbstractC5444k.m9025e(c3613i4);
                            m5277z0.f10760n = m5277z0.m5271e(layoutDirection, j8, c3613i4.f13106b);
                        }
                        c3613i = m5277z0.f10760n;
                        if (c3613i != null) {
                            throw new IllegalStateException("You must call layoutWithConstraints first");
                        }
                        c3613i.f13106b.f13170a.mo6764b();
                        if (z8) {
                            AbstractC1382g.m3014o(this, 2).m3035Q0();
                            InterfaceC5042c interfaceC5042c = this.f10789C;
                            if (interfaceC5042c != null) {
                                interfaceC5042c.mo350c(c3613i);
                            }
                            Map map = this.f10797K;
                            if (map == null) {
                                map = new LinkedHashMap(2);
                            }
                            map.put(AbstractC1017c.f3654a, Integer.valueOf(Math.round(c3613i.f13108d)));
                            map.put(AbstractC1017c.f3655b, Integer.valueOf(Math.round(c3613i.f13109e)));
                            this.f10797K = map;
                        }
                        InterfaceC5042c interfaceC5042c2 = this.f10795I;
                        if (interfaceC5042c2 != null) {
                            interfaceC5042c2.mo350c(c3613i.f13110f);
                        }
                        long j10 = c3613i.f13107c;
                        int i8 = (int) (j10 >> 32);
                        int i9 = (int) (j10 & 4294967295L);
                        int min = Math.min(i8, 262142);
                        int min2 = i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i8, 262142);
                        int m6475o = AbstractC3489c.m6475o(min2 == Integer.MAX_VALUE ? min : min2);
                        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6449b(min, min2, Math.min(m6475o, i9), i9 != Integer.MAX_VALUE ? Math.min(m6475o, i9) : Integer.MAX_VALUE));
                        Map map2 = this.f10797K;
                        AbstractC5444k.m9025e(map2);
                        return interfaceC0999L.mo1534l0(i8, i9, map2, new C0242m(mo2100d, 5));
                    }
                }
            }
        }
        m5277z0.f10760n = m5277z0.m5271e(layoutDirection, j8, m5277z0.m5268b(j8, layoutDirection));
        c3613i = m5277z0.f10760n;
        if (c3613i != null) {
        }
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC12295c.m19532i(m5277z0(abstractC1364U).m5270d(abstractC1364U.getLayoutDirection()).mo6765c());
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: i */
    public final void mo1548i(C3223k c3223k) {
        C2987g c2987g = this.f10799M;
        if (c2987g == null) {
            c2987g = new C2987g(this, 0);
            this.f10799M = c2987g;
        }
        C3625f c3625f = this.f10801z;
        InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
        c3223k.m5610h(C3231s.f11676u, AbstractC4759u.m7871M(c3625f));
        C2986f c2986f = this.f10800N;
        if (c2986f != null) {
            C3625f c3625f2 = c2986f.f10782b;
            C3235w c3235w = C3231s.f11677v;
            InterfaceC6566e[] interfaceC6566eArr2 = AbstractC3234v.f11684a;
            InterfaceC6566e interfaceC6566e = interfaceC6566eArr2[14];
            c3235w.m5642a(c3223k, c3625f2);
            boolean z8 = c2986f.f10783c;
            C3235w c3235w2 = C3231s.f11678w;
            InterfaceC6566e interfaceC6566e2 = interfaceC6566eArr2[15];
            c3235w2.m5642a(c3223k, Boolean.valueOf(z8));
        }
        c3223k.m5610h(AbstractC3222j.f11605j, new C3213a(null, new C2987g(this, 1)));
        c3223k.m5610h(AbstractC3222j.f11606k, new C3213a(null, new C2987g(this, 2)));
        c3223k.m5610h(AbstractC3222j.f11607l, new C3213a(null, new C0020b(15, this)));
        AbstractC3234v.m5633d(c3223k, c2987g);
    }

    /* renamed from: y0 */
    public final C2984d m5276y0() {
        if (this.f10798L == null) {
            this.f10798L = new C2984d(this.f10801z, this.f10787A, this.f10788B, this.f10790D, this.f10791E, this.f10792F, this.f10793G, this.f10794H);
        }
        C2984d c2984d = this.f10798L;
        AbstractC5444k.m9025e(c2984d);
        return c2984d;
    }

    /* renamed from: z0 */
    public final C2984d m5277z0(InterfaceC6447b interfaceC6447b) {
        C2984d c2984d;
        C2986f c2986f = this.f10800N;
        if (c2986f != null && c2986f.f10783c && (c2984d = c2986f.f10784d) != null) {
            c2984d.m5269c(interfaceC6447b);
            return c2984d;
        }
        C2984d m5276y0 = m5276y0();
        m5276y0.m5269c(interfaceC6447b);
        return m5276y0;
    }
}
