package p055G2;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import p020C2.C0445e;
import p064H2.C1426f;
import p072I2.C1731c;
import p129P.AbstractC3489c;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4726z0;
import p172U1.InterfaceC4655G0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5611A;
import p199X1.C5614D;
import p199X1.C5632o;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p339m6.EnumC10198w;

/* renamed from: G2.w */
/* loaded from: classes3.dex */
public final class C1238w implements InterfaceC1215W, InterfaceC1239x {

    /* renamed from: m */
    public final int f4291m;

    /* renamed from: n */
    public AbstractC8318Q f4292n;

    /* renamed from: o */
    public C4711s f4293o;

    /* renamed from: p */
    public int f4294p;

    /* renamed from: q */
    public long f4295q;

    /* renamed from: r */
    public long f4296r;

    /* renamed from: s */
    public InterfaceC1212T f4297s;

    /* renamed from: t */
    public Executor f4298t;

    /* renamed from: u */
    public boolean f4299u;

    /* renamed from: v */
    public final /* synthetic */ C1196C f4300v;

    public C1238w(C1196C c1196c, Context context) {
        this.f4300v = c1196c;
        this.f4291m = AbstractC5617G.m9271P(context) ? 1 : 5;
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f4292n = C8354n0.f35980q;
        this.f4296r = -9223372036854775807L;
        this.f4297s = InterfaceC1212T.f4177c;
        this.f4298t = C1196C.f4081z;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: A */
    public final boolean mo2498A(long j8, InterfaceC1213U interfaceC1213U) {
        AbstractC3489c.m6426F(this.f4299u);
        C1196C c1196c = this.f4300v;
        int i8 = c1196c.f4105x;
        if (i8 != -1 && i8 == c1196c.f4106y) {
            InterfaceC4655G0 interfaceC4655G0 = c1196c.f4095n;
            interfaceC4655G0.getClass();
            if (interfaceC4655G0.mo7701e(0) < this.f4291m) {
                InterfaceC4655G0 interfaceC4655G02 = c1196c.f4095n;
                interfaceC4655G02.getClass();
                if (interfaceC4655G02.mo7699c(0)) {
                    long j9 = j8 + this.f4295q;
                    this.f4296r = j9;
                    ((C1224i) interfaceC1213U).mo2496a(j9 * 1000);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: a */
    public final void mo2499a() {
        C1196C c1196c = this.f4300v;
        if (c1196c.f4101t == 2) {
            return;
        }
        C5614D c5614d = c1196c.f4094m;
        if (c5614d != null) {
            c5614d.f22438a.removeCallbacksAndMessages(null);
        }
        InterfaceC4655G0 interfaceC4655G0 = c1196c.f4095n;
        if (interfaceC4655G0 != null) {
            interfaceC4655G0.mo7697a();
        }
        c1196c.f4099r = null;
        c1196c.f4101t = 2;
    }

    /* renamed from: b */
    public final void m2626b(C4711s c4711s) {
        C4709r m7810a = c4711s.m7810a();
        C1196C c1196c = this.f4300v;
        C4689h c4689h = c4711s.f18538D;
        if (c4689h == null || !c4689h.m7777e()) {
            c4689h = C4689h.f18339h;
        }
        m7810a.f18456C = c4689h;
        C4711s c4711s2 = new C4711s(m7810a);
        int i8 = this.f4294p == 1 ? 1 : 2;
        InterfaceC4655G0 interfaceC4655G0 = c1196c.f4095n;
        interfaceC4655G0.getClass();
        interfaceC4655G0.mo7700d(0, i8, c4711s2, this.f4292n, 0L);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: e */
    public final void mo2500e(float f8) {
        this.f4300v.f4086e.mo2500e(f8);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: f */
    public final boolean mo2501f() {
        if (!this.f4299u) {
            return false;
        }
        C1196C c1196c = this.f4300v;
        return c1196c.f4100s == 0 && c1196c.f4104w && c1196c.f4086e.mo2501f();
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: g */
    public final Surface mo2502g() {
        AbstractC3489c.m6426F(this.f4299u);
        InterfaceC4655G0 interfaceC4655G0 = this.f4300v.f4095n;
        interfaceC4655G0.getClass();
        return interfaceC4655G0.mo7704h(0);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: h */
    public final void mo2503h(long j8, long j9) {
        this.f4300v.f4086e.mo2503h(j8 + this.f4295q, j9);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: i */
    public final void mo2504i() {
        if (this.f4299u) {
            C1196C c1196c = this.f4300v;
            long j8 = c1196c.f4102u;
            C1196C.m2432e(c1196c, false);
            InterfaceC4655G0 interfaceC4655G0 = c1196c.f4095n;
            interfaceC4655G0.getClass();
            interfaceC4655G0.mo7705i();
            c1196c.f4102u = j8;
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: j */
    public final void mo2505j() {
        long j8 = this.f4296r;
        C1196C c1196c = this.f4300v;
        c1196c.f4103v = j8;
        if (c1196c.f4102u >= j8) {
            c1196c.f4086e.mo2505j();
            c1196c.f4104w = true;
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: k */
    public final void mo2506k() {
        C1196C c1196c = this.f4300v;
        c1196c.getClass();
        C5611A c5611a = C5611A.f22432c;
        c1196c.m2438g(null, c5611a.f22433a, c5611a.f22434b);
        c1196c.f4099r = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d5  */
    @Override // p055G2.InterfaceC1215W
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo2507l(C4711s c4711s) {
        C4689h c4689h;
        Pair pair;
        AbstractC3489c.m6426F(!this.f4299u);
        C1196C c1196c = this.f4300v;
        AbstractC3489c.m6426F(c1196c.f4101t == 0);
        C4689h c4689h2 = c4711s.f18538D;
        if (c4689h2 == null || !c4689h2.m7777e()) {
            c4689h2 = C4689h.f18339h;
        }
        int i8 = c4689h2.f18349c;
        try {
            try {
                if (i8 == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && AbstractC5619b.m9351x()) {
                            C1731c m7776a = c4689h2.m7776a();
                            m7776a.f6174c = 6;
                            c4689h = new C4689h(m7776a.f6172a, m7776a.f6173b, m7776a.f6174c, m7776a.f6175d, m7776a.f6176e, (byte[]) m7776a.f6177f);
                            Looper myLooper = Looper.myLooper();
                            AbstractC3489c.m6427G(myLooper);
                            C5614D m9237a = c1196c.f4088g.m9237a(myLooper, null);
                            c1196c.f4094m = m9237a;
                            InterfaceC4655G0 mo2431a = c1196c.f4083b.mo2431a(c1196c.f4082a, c4689h, C4693j.f18364n, c1196c, new ExecutorC1233r(0, m9237a), 0L, false);
                            c1196c.f4095n = mo2431a;
                            mo2431a.mo7710n(c1196c.f4093l);
                            c1196c.f4095n.mo7711o(c1196c.f4092k);
                            c1196c.f4095n.mo7698b();
                            pair = c1196c.f4099r;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                C5611A c5611a = (C5611A) pair.second;
                                c1196c.m2438g(surface, c5611a.f22433a, c5611a.f22434b);
                            }
                            C1220e c1220e = c1196c.f4086e;
                            c1220e.getClass();
                            C0445e c0445e = new C0445e(9, c1196c);
                            C5614D c5614d = c1196c.f4094m;
                            Objects.requireNonNull(c5614d);
                            ExecutorC1233r executorC1233r = new ExecutorC1233r(0, c5614d);
                            c1220e.f4189s = c0445e;
                            c1220e.f4190t = executorC1233r;
                            c1196c.f4101t = 1;
                            InterfaceC4655G0 interfaceC4655G0 = c1196c.f4095n;
                            interfaceC4655G0.getClass();
                            interfaceC4655G0.mo7703g(0);
                            c1196c.f4106y++;
                            this.f4299u = true;
                            return true;
                        }
                    } catch (C5632o e3) {
                        throw new C1214V(e3, c4711s);
                    }
                }
                InterfaceC4655G0 interfaceC4655G02 = c1196c.f4095n;
                interfaceC4655G02.getClass();
                interfaceC4655G02.mo7703g(0);
                c1196c.f4106y++;
                this.f4299u = true;
                return true;
            } catch (C4726z0 e8) {
                throw new C1214V(e8, c4711s);
            }
            InterfaceC4655G0 mo2431a2 = c1196c.f4083b.mo2431a(c1196c.f4082a, c4689h, C4693j.f18364n, c1196c, new ExecutorC1233r(0, m9237a), 0L, false);
            c1196c.f4095n = mo2431a2;
            mo2431a2.mo7710n(c1196c.f4093l);
            c1196c.f4095n.mo7711o(c1196c.f4092k);
            c1196c.f4095n.mo7698b();
            pair = c1196c.f4099r;
            if (pair != null) {
            }
            C1220e c1220e2 = c1196c.f4086e;
            c1220e2.getClass();
            C0445e c0445e2 = new C0445e(9, c1196c);
            C5614D c5614d2 = c1196c.f4094m;
            Objects.requireNonNull(c5614d2);
            ExecutorC1233r executorC1233r2 = new ExecutorC1233r(0, c5614d2);
            c1220e2.f4189s = c0445e2;
            c1220e2.f4190t = executorC1233r2;
            c1196c.f4101t = 1;
        } catch (C4726z0 e9) {
            throw new C1214V(e9, c4711s);
        }
        if (!(i8 == 6 ? AbstractC5619b.m9351x() : i8 == 7 ? AbstractC5619b.m9353z("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            AbstractC5622e.m9364k("PlaybackVidGraphWrapper", "Color transfer " + i8 + " is not supported. Falling back to OpenGl tone mapping.");
            c4689h2 = C4689h.f18339h;
        }
        c4689h = c4689h2;
        Looper myLooper2 = Looper.myLooper();
        AbstractC3489c.m6427G(myLooper2);
        C5614D m9237a2 = c1196c.f4088g.m9237a(myLooper2, null);
        c1196c.f4094m = m9237a2;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: m */
    public final void mo2508m(InterfaceC1198E interfaceC1198E) {
        C1196C c1196c = this.f4300v;
        c1196c.f4096o = interfaceC1198E;
        c1196c.f4086e.f4191u = interfaceC1198E;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: n */
    public final void mo2509n(boolean z8) {
        boolean z9 = this.f4299u;
        C1196C c1196c = this.f4300v;
        if (z9) {
            InterfaceC4655G0 interfaceC4655G0 = c1196c.f4095n;
            interfaceC4655G0.getClass();
            interfaceC4655G0.flush();
        }
        this.f4296r = -9223372036854775807L;
        C1196C.m2432e(c1196c, z8);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: o */
    public final void mo2510o(List list) {
        AbstractC8318Q abstractC8318Q = this.f4292n;
        abstractC8318Q.getClass();
        if (AbstractC8367u.m13983l(abstractC8318Q, list)) {
            return;
        }
        this.f4292n = AbstractC8318Q.m13922p(list);
        C4711s c4711s = this.f4293o;
        if (c4711s != null) {
            m2626b(c4711s);
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: p */
    public final void mo2511p() {
        C1196C c1196c = this.f4300v;
        if (c1196c.f4085d) {
            c1196c.f4086e.mo2511p();
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: q */
    public final void mo2512q(int i8, long j8, C4711s c4711s, List list) {
        AbstractC3489c.m6426F(this.f4299u);
        this.f4292n = AbstractC8318Q.m13922p(list);
        this.f4294p = 1;
        this.f4293o = c4711s;
        C1196C c1196c = this.f4300v;
        c1196c.f4103v = -9223372036854775807L;
        c1196c.f4104w = false;
        m2626b(c4711s);
        long j9 = this.f4296r;
        boolean z8 = j9 == -9223372036854775807L;
        if (c1196c.f4085d || z8) {
            long j10 = z8 ? -4611686018427387904L : 1 + j9;
            c1196c.f4090i.m3109a(j10, new C1195B(i8, j8 + this.f4295q, j10));
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: r */
    public final void mo2513r(boolean z8) {
        C1196C c1196c = this.f4300v;
        if (c1196c.f4085d) {
            c1196c.f4086e.mo2513r(z8);
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: s */
    public final boolean mo2514s(boolean z8) {
        boolean z9 = false;
        boolean z10 = z8 && this.f4299u;
        C1196C c1196c = this.f4300v;
        if (z10 && c1196c.f4100s == 0) {
            z9 = true;
        }
        return c1196c.f4086e.f4183m.m2442b(z9);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: t */
    public final void mo2515t() {
        C1196C c1196c = this.f4300v;
        if (c1196c.f4085d) {
            c1196c.f4086e.mo2515t();
        }
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: u */
    public final void mo2516u(C0445e c0445e) {
        EnumC10198w enumC10198w = EnumC10198w.f43564m;
        this.f4297s = c0445e;
        this.f4298t = enumC10198w;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: v */
    public final void mo2517v(long j8) {
        this.f4295q = j8;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: w */
    public final boolean mo2518w() {
        return this.f4299u;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: x */
    public final void mo2519x() {
        C1196C c1196c = this.f4300v;
        int m3130w = c1196c.f4090i.m3130w();
        C1220e c1220e = c1196c.f4086e;
        if (m3130w == 0) {
            c1220e.mo2519x();
            return;
        }
        C1426f c1426f = new C1426f();
        boolean z8 = true;
        while (c1196c.f4090i.m3130w() > 0) {
            C1195B c1195b = (C1195B) c1196c.f4090i.m3124q();
            c1195b.getClass();
            if (z8) {
                int i8 = c1195b.f4079b;
                if (i8 == 0 || i8 == 1) {
                    c1195b = new C1195B(0, c1195b.f4078a, c1195b.f4080c);
                } else {
                    c1220e.mo2519x();
                }
                z8 = false;
            }
            c1426f.m3109a(c1195b.f4080c, c1195b);
        }
        c1196c.f4090i = c1426f;
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: y */
    public final void mo2520y(int i8) {
        this.f4300v.f4086e.mo2520y(i8);
    }

    @Override // p055G2.InterfaceC1215W
    /* renamed from: z */
    public final void mo2521z(Surface surface, C5611A c5611a) {
        C1196C c1196c = this.f4300v;
        Pair pair = c1196c.f4099r;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((C5611A) c1196c.f4099r.second).equals(c5611a)) {
            return;
        }
        c1196c.f4099r = Pair.create(surface, c5611a);
        c1196c.m2438g(surface, c5611a.f22433a, c5611a.f22434b);
    }
}
