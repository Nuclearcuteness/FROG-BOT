package p055G2;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import p020C2.C0445e;
import p064H2.C1426f;
import p095L.C2770w;
import p129P.AbstractC3489c;
import p172U1.C4657H0;
import p172U1.C4709r;
import p172U1.C4711s;
import p189W0.C5197k;
import p199X1.C5611A;
import p199X1.C5612B;
import p279g2.C7452o;
import p339m6.EnumC10198w;

/* renamed from: G2.e */
/* loaded from: classes3.dex */
public final class C1220e implements InterfaceC1215W {

    /* renamed from: m */
    public final C1200G f4183m;

    /* renamed from: n */
    public final C1206M f4184n;

    /* renamed from: o */
    public final ArrayDeque f4185o;

    /* renamed from: p */
    public Surface f4186p;

    /* renamed from: q */
    public C4711s f4187q;

    /* renamed from: r */
    public long f4188r;

    /* renamed from: s */
    public InterfaceC1212T f4189s;

    /* renamed from: t */
    public Executor f4190t;

    /* renamed from: u */
    public InterfaceC1198E f4191u;

    public C1220e(C1200G c1200g, C5612B c5612b) {
        this.f4183m = c1200g;
        c1200g.f4120l = c5612b;
        this.f4184n = new C1206M(new C2770w(6, this), c1200g);
        this.f4185o = new ArrayDeque();
        this.f4187q = new C4711s(new C4709r());
        this.f4188r = -9223372036854775807L;
        this.f4189s = InterfaceC1212T.f4177c;
        this.f4190t = new ExecutorC1216a();
        this.f4191u = new C1217b();
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: A */
    public final boolean mo2498A(long j8, InterfaceC1213U interfaceC1213U) {
        this.f4185o.add(interfaceC1213U);
        C1206M c1206m = this.f4184n;
        c1206m.f4156f.m8676d(j8);
        c1206m.f4157g = j8;
        c1206m.f4159i = -9223372036854775807L;
        this.f4190t.execute(new RunnableC1218c(0, this));
        return true;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: e */
    public final void mo2500e(float f8) {
        this.f4183m.m2449i(f8);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: f */
    public final boolean mo2501f() {
        C1206M c1206m = this.f4184n;
        long j8 = c1206m.f4159i;
        return j8 != -9223372036854775807L && c1206m.f4158h == j8;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: g */
    public final Surface mo2502g() {
        Surface surface = this.f4186p;
        AbstractC3489c.m6427G(surface);
        return surface;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: h */
    public final void mo2503h(long j8, long j9) {
        try {
            this.f4184n.m2485a(j8, j9);
        } catch (C7452o e3) {
            throw new C1214V(e3, this.f4187q);
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: i */
    public final void mo2504i() {
        throw new UnsupportedOperationException();
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: j */
    public final void mo2505j() {
        C1206M c1206m = this.f4184n;
        if (c1206m.f4157g == -9223372036854775807L) {
            c1206m.f4157g = Long.MIN_VALUE;
            c1206m.f4158h = Long.MIN_VALUE;
        }
        c1206m.f4159i = c1206m.f4157g;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: k */
    public final void mo2506k() {
        this.f4186p = null;
        this.f4183m.m2448h(null);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: l */
    public final boolean mo2507l(C4711s c4711s) {
        return true;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: m */
    public final void mo2508m(InterfaceC1198E interfaceC1198E) {
        this.f4191u = interfaceC1198E;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: n */
    public final void mo2509n(boolean z8) {
        if (z8) {
            C1200G c1200g = this.f4183m;
            C1205L c1205l = c1200g.f4110b;
            c1205l.f4146m = 0L;
            c1205l.f4149p = -1L;
            c1205l.f4147n = -1L;
            c1200g.f4116h = -9223372036854775807L;
            c1200g.f4114f = -9223372036854775807L;
            c1200g.f4113e = Math.min(c1200g.f4113e, 1);
            c1200g.f4117i = -9223372036854775807L;
        }
        C1206M c1206m = this.f4184n;
        C5197k c5197k = c1206m.f4156f;
        c5197k.f20934b = 0;
        c5197k.f20935c = -1;
        c5197k.f20936d = 0;
        c1206m.f4157g = -9223372036854775807L;
        c1206m.f4158h = -9223372036854775807L;
        c1206m.f4159i = -9223372036854775807L;
        C1426f c1426f = c1206m.f4155e;
        if (c1426f.m3130w() > 0) {
            AbstractC3489c.m6489z(c1426f.m3130w() > 0);
            while (c1426f.m3130w() > 1) {
                c1426f.m3124q();
            }
            Object m3124q = c1426f.m3124q();
            m3124q.getClass();
            c1206m.f4161k = ((Long) m3124q).longValue();
        }
        C1426f c1426f2 = c1206m.f4154d;
        if (c1426f2.m3130w() > 0) {
            AbstractC3489c.m6489z(c1426f2.m3130w() > 0);
            while (c1426f2.m3130w() > 1) {
                c1426f2.m3124q();
            }
            Object m3124q2 = c1426f2.m3124q();
            m3124q2.getClass();
            c1426f2.m3109a(0L, (C4657H0) m3124q2);
        }
        this.f4185o.clear();
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: o */
    public final void mo2510o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: p */
    public final void mo2511p() {
        this.f4183m.m2445e();
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: q */
    public final void mo2512q(int i8, long j8, C4711s c4711s, List list) {
        AbstractC3489c.m6426F(list.isEmpty());
        int i9 = c4711s.f18571u;
        C4711s c4711s2 = this.f4187q;
        int i10 = c4711s2.f18571u;
        C1206M c1206m = this.f4184n;
        int i11 = c4711s.f18572v;
        if (i9 != i10 || i11 != c4711s2.f18572v) {
            long j9 = c1206m.f4157g;
            c1206m.f4154d.m3109a(j9 == -9223372036854775807L ? 0L : j9 + 1, new C4657H0(i9, i11));
        }
        float f8 = this.f4187q.f18575y;
        float f9 = c4711s.f18575y;
        if (f9 != f8) {
            this.f4183m.m2447g(f9);
        }
        this.f4187q = c4711s;
        if (j8 != this.f4188r) {
            if (c1206m.f4156f.f20936d == 0) {
                c1206m.f4152b.m2446f(i8);
                c1206m.f4161k = j8;
            } else {
                long j10 = c1206m.f4157g;
                c1206m.f4155e.m3109a(j10 == -9223372036854775807L ? -4611686018427387904L : j10 + 1, Long.valueOf(j8));
            }
            this.f4188r = j8;
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: r */
    public final void mo2513r(boolean z8) {
        this.f4183m.m2443c(z8);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: s */
    public final boolean mo2514s(boolean z8) {
        return this.f4183m.m2442b(z8);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: t */
    public final void mo2515t() {
        this.f4183m.m2444d();
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: u */
    public final void mo2516u(C0445e c0445e) {
        EnumC10198w enumC10198w = EnumC10198w.f43564m;
        this.f4189s = c0445e;
        this.f4190t = enumC10198w;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: v */
    public final void mo2517v(long j8) {
        throw new UnsupportedOperationException();
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: w */
    public final boolean mo2518w() {
        return true;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: x */
    public final void mo2519x() {
        C1200G c1200g = this.f4183m;
        if (c1200g.f4113e == 0) {
            c1200g.f4113e = 1;
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: y */
    public final void mo2520y(int i8) {
        C1205L c1205l = this.f4183m.f4110b;
        if (c1205l.f4143j == i8) {
            return;
        }
        c1205l.f4143j = i8;
        c1205l.m2484d(true);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: z */
    public final void mo2521z(Surface surface, C5611A c5611a) {
        this.f4186p = surface;
        this.f4183m.m2448h(surface);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: a */
    public final void mo2499a() {
    }
}
