package p078J;

import java.util.List;
import p005A4.AbstractC0165m;
import p041E6.C0911j;
import p044F0.AbstractC1017c;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.AbstractC1125G;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3634o;
import p137Q0.C3636q;
import p186V6.InterfaceC5042c;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6446a;
import p244c1.C6450e;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p442z0.AbstractC12295c;

/* renamed from: J.x */
/* loaded from: classes3.dex */
public final class C1891x implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ C1860h0 f6812a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC5445l f6813b;

    /* renamed from: c */
    public final /* synthetic */ C5176B f6814c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC5207u f6815d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC6447b f6816e;

    /* renamed from: f */
    public final /* synthetic */ int f6817f;

    /* JADX WARN: Multi-variable type inference failed */
    public C1891x(C1860h0 c1860h0, InterfaceC5042c interfaceC5042c, C5176B c5176b, InterfaceC5207u interfaceC5207u, InterfaceC6447b interfaceC6447b, int i8) {
        this.f6812a = c1860h0;
        this.f6813b = (AbstractC5445l) interfaceC5042c;
        this.f6814c = c5176b;
        this.f6815d = interfaceC5207u;
        this.f6816e = interfaceC6447b;
        this.f6817f = i8;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        C1860h0 c1860h0 = this.f6812a;
        c1860h0.f6642a.m3926a(interfaceC1038o.getLayoutDirection());
        C3636q c3636q = c1860h0.f6642a.f6795j;
        if (c3636q != null) {
            return AbstractC12295c.m19532i(c3636q.mo6765c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0206  */
    /* JADX WARN: Type inference failed for: r3v27, types: [V6.c, W6.l] */
    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        C3613I c3613i;
        C1860h0 c1860h0;
        C1825P0 c1825p0;
        C3613I c3613i2;
        C1891x c1891x;
        C1860h0 c1860h02;
        C1860h0 c1860h03 = this.f6812a;
        AbstractC7354g m12742c = AbstractC7366s.m12742c();
        InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
        AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
        try {
            C1825P0 m3921d = c1860h03.m3921d();
            C3613I c3613i3 = m3921d != null ? m3921d.f6542a : null;
            C1884t0 c1884t0 = c1860h03.f6642a;
            EnumC6458m layoutDirection = interfaceC0999L.getLayoutDirection();
            int i8 = c1884t0.f6791f;
            boolean z8 = c1884t0.f6790e;
            int i9 = c1884t0.f6788c;
            if (c3613i3 != null) {
                C3634o c3634o = c3613i3.f13106b;
                if (!c3634o.f13170a.mo6764b()) {
                    C3612H c3612h = c3613i3.f13105a;
                    if (AbstractC5444k.m9023c(c3612h.f13095a, c1884t0.f6786a) && c3612h.f13096b.m6726c(c1884t0.f6787b) && AbstractC5444k.m9023c(c3612h.f13097c, c1884t0.f6794i) && c3612h.f13098d == i9 && c3612h.f13099e == z8 && c3612h.f13100f == i8 && AbstractC5444k.m9023c(c3612h.f13101g, c1884t0.f6792g) && c3612h.f13102h == layoutDirection && AbstractC5444k.m9023c(c3612h.f13103i, c1884t0.f6793h)) {
                        int m11063j = C6446a.m11063j(j8);
                        long j9 = c3612h.f13104j;
                        if (m11063j == C6446a.m11063j(j9) && ((!z8 && i8 != 2) || (C6446a.m11061h(j8) == C6446a.m11061h(j9) && C6446a.m11060g(j8) == C6446a.m11060g(j9)))) {
                            c3613i = c3613i3;
                            c3613i2 = new C3613I(new C3612H(c3612h.f13095a, c1884t0.f6787b, c3612h.f13097c, c3612h.f13098d, c3612h.f13099e, c3612h.f13100f, c3612h.f13101g, c3612h.f13102h, c3612h.f13103i, j8), c3634o, AbstractC3489c.m6430J(j8, AbstractC3487a.m6332g(AbstractC12295c.m19532i(c3634o.f13173d), AbstractC12295c.m19532i(c3634o.f13174e))));
                            c1860h0 = c1860h03;
                            c1825p0 = m3921d;
                            long j10 = c3613i2.f13107c;
                            Integer valueOf = Integer.valueOf((int) (j10 >> 32));
                            Integer valueOf2 = Integer.valueOf((int) (j10 & 4294967295L));
                            int intValue = valueOf.intValue();
                            int intValue2 = valueOf2.intValue();
                            if (AbstractC5444k.m9023c(c3613i, c3613i2)) {
                                c1860h02 = c1860h0;
                                c1860h02.f6650i.setValue(new C1825P0(c3613i2, c1825p0 != null ? c1825p0.f6544c : null));
                                c1860h02.f6657p = false;
                                c1891x = this;
                                c1891x.f6813b.mo350c(c3613i2);
                                AbstractC1852d0.m3911n(c1860h02, c1891x.f6814c, c1891x.f6815d);
                            } else {
                                c1891x = this;
                                c1860h02 = c1860h0;
                            }
                            c1860h02.f6648g.setValue(new C6450e(c1891x.f6816e.mo622i0(c1891x.f6817f != 1 ? AbstractC12295c.m19532i(c3613i2.f13106b.m6755b(0)) : 0)));
                            return interfaceC0999L.mo1534l0(intValue, intValue2, AbstractC1125G.m2226e0(new C0911j(AbstractC1017c.f3654a, Integer.valueOf(Math.round(c3613i2.f13108d))), new C0911j(AbstractC1017c.f3655b, Integer.valueOf(Math.round(c3613i2.f13109e)))), C1859h.f6631p);
                        }
                    }
                }
            }
            c3613i = c3613i3;
            c1884t0.m3926a(layoutDirection);
            int m11063j2 = C6446a.m11063j(j8);
            int m11061h = ((z8 || i8 == 2) && C6446a.m11057d(j8)) ? C6446a.m11061h(j8) : Integer.MAX_VALUE;
            int i10 = (z8 || i8 != 2) ? i9 : 1;
            if (m11063j2 != m11061h) {
                C3636q c3636q = c1884t0.f6795j;
                if (c3636q == null) {
                    throw new IllegalStateException("layoutIntrinsics must be called first");
                }
                m11061h = AbstractC3487a.m6301E(AbstractC12295c.m19532i(c3636q.mo6765c()), m11063j2, m11061h);
            }
            C3636q c3636q2 = c1884t0.f6795j;
            if (c3636q2 == null) {
                throw new IllegalStateException("layoutIntrinsics must be called first");
            }
            int m11060g = C6446a.m11060g(j8);
            int min = Math.min(0, 262142);
            int min2 = m11061h == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m11061h, 262142);
            int m6475o = AbstractC3489c.m6475o(min2 == Integer.MAX_VALUE ? min : min2);
            C3634o c3634o2 = new C3634o(c3636q2, AbstractC3489c.m6449b(min, min2, Math.min(m6475o, 0), m11060g != Integer.MAX_VALUE ? Math.min(m6475o, m11060g) : Integer.MAX_VALUE), i10, i8 == 2);
            c1860h0 = c1860h03;
            c1825p0 = m3921d;
            c3613i2 = new C3613I(new C3612H(c1884t0.f6786a, c1884t0.f6787b, c1884t0.f6794i, c1884t0.f6788c, c1884t0.f6790e, c1884t0.f6791f, c1884t0.f6792g, layoutDirection, c1884t0.f6793h, j8), c3634o2, AbstractC3489c.m6430J(j8, AbstractC3487a.m6332g(AbstractC12295c.m19532i(c3634o2.f13173d), AbstractC12295c.m19532i(c3634o2.f13174e))));
            long j102 = c3613i2.f13107c;
            Integer valueOf3 = Integer.valueOf((int) (j102 >> 32));
            Integer valueOf22 = Integer.valueOf((int) (j102 & 4294967295L));
            int intValue3 = valueOf3.intValue();
            int intValue22 = valueOf22.intValue();
            if (AbstractC5444k.m9023c(c3613i, c3613i2)) {
            }
            c1860h02.f6648g.setValue(new C6450e(c1891x.f6816e.mo622i0(c1891x.f6817f != 1 ? AbstractC12295c.m19532i(c3613i2.f13106b.m6755b(0)) : 0)));
            return interfaceC0999L.mo1534l0(intValue3, intValue22, AbstractC1125G.m2226e0(new C0911j(AbstractC1017c.f3654a, Integer.valueOf(Math.round(c3613i2.f13108d))), new C0911j(AbstractC1017c.f3655b, Integer.valueOf(Math.round(c3613i2.f13109e)))), C1859h.f6631p);
        } finally {
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
        }
    }
}
