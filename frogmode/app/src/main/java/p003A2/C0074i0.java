package p003A2;

import android.os.Looper;
import android.support.v4.media.session.C6062z;
import p037E2.C0723e;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1746r;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4656H;
import p172U1.C4662M;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p288h2.C7557r;
import p304j$.util.Objects;
import p335m2.C10132m;
import p335m2.InterfaceC10129j;
import p335m2.InterfaceC10135p;
import p395t2.C10982e;

/* renamed from: A2.i0 */
/* loaded from: classes3.dex */
public final class C0074i0 extends AbstractC0057a {

    /* renamed from: B */
    public boolean f251B;

    /* renamed from: C */
    public boolean f252C;

    /* renamed from: D */
    public InterfaceC5874I f253D;

    /* renamed from: E */
    public C4662M f254E;

    /* renamed from: F */
    public C10982e f255F;

    /* renamed from: t */
    public final InterfaceC5883g f256t;

    /* renamed from: u */
    public final C0070g0 f257u;

    /* renamed from: v */
    public final InterfaceC10135p f258v;

    /* renamed from: w */
    public final C2967i f259w;

    /* renamed from: x */
    public final int f260x;

    /* renamed from: y */
    public final C4711s f261y;

    /* renamed from: z */
    public boolean f262z = true;

    /* renamed from: A */
    public long f250A = -9223372036854775807L;

    public C0074i0(C4662M c4662m, InterfaceC5883g interfaceC5883g, C0070g0 c0070g0, InterfaceC10135p interfaceC10135p, C2967i c2967i, int i8, C4711s c4711s) {
        this.f254E = c4662m;
        this.f256t = interfaceC5883g;
        this.f257u = c0070g0;
        this.f258v = interfaceC10135p;
        this.f259w = c2967i;
        this.f260x = i8;
        this.f261y = c4711s;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: a */
    public final boolean mo50a(C4662M c4662m) {
        C4656H c4656h = mo63i().f18121b;
        c4656h.getClass();
        C4656H c4656h2 = c4662m.f18121b;
        return c4656h2 != null && c4656h2.f18070a.equals(c4656h.f18070a) && c4656h2.f18077h == c4656h.f18077h && Objects.equals(c4656h2.f18075f, c4656h.f18075f);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: c */
    public final InterfaceC0037F mo51c(C0039H c0039h, C0723e c0723e, long j8) {
        InterfaceC5884h mo254d = this.f256t.mo254d();
        InterfaceC5874I interfaceC5874I = this.f253D;
        if (interfaceC5874I != null) {
            mo254d.mo345s(interfaceC5874I);
        }
        C4656H c4656h = mo63i().f18121b;
        c4656h.getClass();
        AbstractC3489c.m6427G(this.f140s);
        C6062z c6062z = new C6062z((InterfaceC1746r) this.f257u.f232n);
        C10132m c10132m = new C10132m(this.f137p.f43385c, 0, c0039h);
        C0047P m164b = m164b(c0039h);
        long m9277V = AbstractC5617G.m9277V(c4656h.f18077h);
        return new C0066e0(c4656h.f18070a, mo254d, c6062z, this.f258v, c10132m, this.f259w, m164b, this, c0723e, c4656h.f18075f, this.f260x, this.f261y, m9277V, null);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: i */
    public final synchronized C4662M mo63i() {
        return this.f254E;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: o */
    public final void mo65o(InterfaceC5874I interfaceC5874I) {
        this.f253D = interfaceC5874I;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        C7557r c7557r = this.f140s;
        AbstractC3489c.m6427G(c7557r);
        InterfaceC10135p interfaceC10135p = this.f258v;
        interfaceC10135p.mo8972S(myLooper, c7557r);
        interfaceC10135p.mo8978c();
        m263x();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: r */
    public final void mo52r(InterfaceC0037F interfaceC0037F) {
        C0066e0 c0066e0 = (C0066e0) interfaceC0037F;
        if (c0066e0.f185J) {
            for (C0086o0 c0086o0 : c0066e0.f182G) {
                c0086o0.m303k();
                InterfaceC10129j interfaceC10129j = c0086o0.f309h;
                if (interfaceC10129j != null) {
                    interfaceC10129j.mo16198e(c0086o0.f306e);
                    c0086o0.f309h = null;
                    c0086o0.f308g = null;
                }
            }
        }
        c0066e0.f216y.m1598e(c0066e0);
        c0066e0.f179D.removeCallbacksAndMessages(null);
        c0066e0.f180E = null;
        c0066e0.f203b0 = true;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: t */
    public final void mo53t() {
        this.f258v.mo8975a();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: w */
    public final synchronized void mo54w(C4662M c4662m) {
        this.f254E = c4662m;
    }

    /* renamed from: x */
    public final void m263x() {
        AbstractC4706p0 c0096t0 = new C0096t0(this.f250A, this.f251B, this.f252C, mo63i());
        if (this.f262z) {
            c0096t0 = new C0068f0(c0096t0, 0);
        }
        m170p(c0096t0);
    }

    /* renamed from: z */
    public final void m264z(long j8, InterfaceC1718C interfaceC1718C, boolean z8) {
        if (j8 == -9223372036854775807L) {
            j8 = this.f250A;
        }
        boolean mo3763g = interfaceC1718C.mo3763g();
        if (!this.f262z && this.f250A == j8 && this.f251B == mo3763g && this.f252C == z8) {
            return;
        }
        this.f250A = j8;
        this.f251B = mo3763g;
        this.f252C = z8;
        this.f262z = false;
        m263x();
        C10982e c10982e = this.f255F;
        if (c10982e != null) {
            c10982e.f46653u = interfaceC1718C;
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: l */
    public final void mo162l() {
    }
}
