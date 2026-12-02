package p078J;

import p044F0.InterfaceC1041r;
import p070I0.InterfaceC1599e1;
import p095L.C2770w;
import p137Q0.AbstractC3626g;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5154p0;
import p189W0.C5176B;
import p189W0.C5183I;
import p189W0.C5197k;
import p244c1.C6450e;
import p359p0.AbstractC10513V;
import p359p0.C10533i;
import p359p0.C10548x;

/* renamed from: J.h0 */
/* loaded from: classes3.dex */
public final class C1860h0 {

    /* renamed from: a */
    public C1884t0 f6642a;

    /* renamed from: b */
    public final C5154p0 f6643b;

    /* renamed from: c */
    public final InterfaceC1599e1 f6644c;

    /* renamed from: d */
    public final C2770w f6645d;

    /* renamed from: e */
    public C5183I f6646e;

    /* renamed from: f */
    public final C5136g0 f6647f;

    /* renamed from: g */
    public final C5136g0 f6648g;

    /* renamed from: h */
    public InterfaceC1041r f6649h;

    /* renamed from: i */
    public final C5136g0 f6650i;

    /* renamed from: j */
    public C3625f f6651j;

    /* renamed from: k */
    public final C5136g0 f6652k;

    /* renamed from: l */
    public final C5136g0 f6653l;

    /* renamed from: m */
    public final C5136g0 f6654m;

    /* renamed from: n */
    public final C5136g0 f6655n;

    /* renamed from: o */
    public final C5136g0 f6656o;

    /* renamed from: p */
    public boolean f6657p;

    /* renamed from: q */
    public final C5136g0 f6658q;

    /* renamed from: r */
    public final C1854e0 f6659r;

    /* renamed from: s */
    public InterfaceC5042c f6660s;

    /* renamed from: t */
    public final C1798C f6661t;

    /* renamed from: u */
    public final C1798C f6662u;

    /* renamed from: v */
    public final C10533i f6663v;

    /* renamed from: w */
    public long f6664w;

    /* renamed from: x */
    public final C5136g0 f6665x;

    /* renamed from: y */
    public final C5136g0 f6666y;

    public C1860h0(C1884t0 c1884t0, C5154p0 c5154p0, InterfaceC1599e1 interfaceC1599e1) {
        this.f6642a = c1884t0;
        this.f6643b = c5154p0;
        this.f6644c = interfaceC1599e1;
        C2770w c2770w = new C2770w(24);
        C3625f c3625f = AbstractC3626g.f13151a;
        long j8 = C3616L.f13119b;
        C5176B c5176b = new C5176B(c3625f, j8, (C3616L) null);
        c2770w.f9798n = c5176b;
        c2770w.f9799o = new C5197k(c3625f, c5176b.f20868b);
        this.f6645d = c2770w;
        Boolean bool = Boolean.FALSE;
        C5112U c5112u = C5112U.f20651r;
        this.f6647f = AbstractC5157r.m8564S(bool, c5112u);
        this.f6648g = AbstractC5157r.m8564S(new C6450e(0), c5112u);
        this.f6650i = AbstractC5157r.m8564S(null, c5112u);
        this.f6652k = AbstractC5157r.m8564S(EnumC1837W.f6573m, c5112u);
        this.f6653l = AbstractC5157r.m8564S(bool, c5112u);
        this.f6654m = AbstractC5157r.m8564S(bool, c5112u);
        this.f6655n = AbstractC5157r.m8564S(bool, c5112u);
        this.f6656o = AbstractC5157r.m8564S(bool, c5112u);
        this.f6657p = true;
        this.f6658q = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
        this.f6659r = new C1854e0(interfaceC1599e1);
        this.f6660s = C1859h.f6632q;
        this.f6661t = new C1798C(this, 5);
        this.f6662u = new C1798C(this, 4);
        this.f6663v = AbstractC10513V.m16898h();
        this.f6664w = C10548x.f44721i;
        this.f6665x = AbstractC5157r.m8564S(new C3616L(j8), c5112u);
        this.f6666y = AbstractC5157r.m8564S(new C3616L(j8), c5112u);
    }

    /* renamed from: a */
    public final EnumC1837W m3918a() {
        return (EnumC1837W) this.f6652k.getValue();
    }

    /* renamed from: b */
    public final boolean m3919b() {
        return ((Boolean) this.f6647f.getValue()).booleanValue();
    }

    /* renamed from: c */
    public final InterfaceC1041r m3920c() {
        InterfaceC1041r interfaceC1041r = this.f6649h;
        if (interfaceC1041r == null || !interfaceC1041r.mo2095u()) {
            return null;
        }
        return interfaceC1041r;
    }

    /* renamed from: d */
    public final C1825P0 m3921d() {
        return (C1825P0) this.f6650i.getValue();
    }

    /* renamed from: e */
    public final void m3922e(long j8) {
        this.f6666y.setValue(new C3616L(j8));
    }

    /* renamed from: f */
    public final void m3923f(long j8) {
        this.f6665x.setValue(new C3616L(j8));
    }
}
