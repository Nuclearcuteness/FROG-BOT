package p070I0;

import android.graphics.Canvas;
import android.os.Build;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import p001A0.C0020b;
import p004A3.C0143q;
import p008B.C0208P;
import p062H0.InterfaceC1393l0;
import p100L4.C2792A;
import p350o0.C10332b;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10526e;
import p359p0.C10506N;
import p359p0.C10516Y;
import p359p0.C10529f0;
import p359p0.C10533i;
import p359p0.C10546v;
import p359p0.InterfaceC10511T;
import p359p0.InterfaceC10545u;
import p385s0.C10849c;

/* renamed from: I0.X0 */
/* loaded from: classes3.dex */
public final class C1580X0 implements InterfaceC1393l0 {

    /* renamed from: m */
    public final C1660z f5570m;

    /* renamed from: n */
    public C0143q f5571n;

    /* renamed from: o */
    public C0020b f5572o;

    /* renamed from: p */
    public boolean f5573p;

    /* renamed from: r */
    public boolean f5575r;

    /* renamed from: s */
    public boolean f5576s;

    /* renamed from: t */
    public C10533i f5577t;

    /* renamed from: x */
    public final InterfaceC1658y0 f5581x;

    /* renamed from: y */
    public int f5582y;

    /* renamed from: q */
    public final C1563O0 f5574q = new C1563O0();

    /* renamed from: u */
    public final C1557L0 f5578u = new C1557L0(C1578W0.f5540n);

    /* renamed from: v */
    public final C10546v f5579v = new C10546v();

    /* renamed from: w */
    public long f5580w = C10529f0.f44683b;

    public C1580X0(C1660z c1660z, C0143q c0143q, C0020b c0020b) {
        this.f5570m = c1660z;
        this.f5571n = c0143q;
        this.f5572o = c0020b;
        InterfaceC1658y0 c1574u0 = Build.VERSION.SDK_INT >= 29 ? new C1574U0() : new C1572T0(c1660z);
        c1574u0.mo3420J();
        c1574u0.mo3444v(false);
        this.f5581x = c1574u0;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: a */
    public final void mo3073a(C0143q c0143q, C0020b c0020b) {
        m3496m(false);
        this.f5575r = false;
        this.f5576s = false;
        this.f5580w = C10529f0.f44683b;
        this.f5571n = c0143q;
        this.f5572o = c0020b;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: b */
    public final long mo3074b(long j8, boolean z8) {
        InterfaceC1658y0 interfaceC1658y0 = this.f5581x;
        C1557L0 c1557l0 = this.f5578u;
        if (!z8) {
            return C10506N.m16872b(j8, c1557l0.m3327b(interfaceC1658y0));
        }
        float[] m3326a = c1557l0.m3326a(interfaceC1658y0);
        if (m3326a != null) {
            return C10506N.m16872b(j8, m3326a);
        }
        return 9187343241974906880L;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: c */
    public final void mo3075c(long j8) {
        int i8 = (int) (j8 >> 32);
        int i9 = (int) (j8 & 4294967295L);
        float m17026b = C10529f0.m17026b(this.f5580w) * i8;
        InterfaceC1658y0 interfaceC1658y0 = this.f5581x;
        interfaceC1658y0.mo3443u(m17026b);
        interfaceC1658y0.mo3447y(C10529f0.m17027c(this.f5580w) * i9);
        if (interfaceC1658y0.mo3445w(interfaceC1658y0.mo3442t(), interfaceC1658y0.mo3441s(), interfaceC1658y0.mo3442t() + i8, interfaceC1658y0.mo3441s() + i9)) {
            interfaceC1658y0.mo3418H(this.f5574q.m3397b());
            if (!this.f5573p && !this.f5575r) {
                this.f5570m.invalidate();
                m3496m(true);
            }
            this.f5578u.m3328c();
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: d */
    public final void mo3076d(C10516Y c10516y) {
        C0020b c0020b;
        int i8 = c10516y.f44644m | this.f5582y;
        int i9 = i8 & 4096;
        if (i9 != 0) {
            this.f5580w = c10516y.f44657z;
        }
        InterfaceC1658y0 interfaceC1658y0 = this.f5581x;
        boolean mo3413C = interfaceC1658y0.mo3413C();
        C1563O0 c1563o0 = this.f5574q;
        boolean z8 = false;
        boolean z9 = mo3413C && c1563o0.f5511g;
        if ((i8 & 1) != 0) {
            interfaceC1658y0.mo3429g(c10516y.f44645n);
        }
        if ((i8 & 2) != 0) {
            interfaceC1658y0.mo3432j(c10516y.f44646o);
        }
        if ((i8 & 4) != 0) {
            interfaceC1658y0.mo3425c(c10516y.f44647p);
        }
        if ((i8 & 8) != 0) {
            interfaceC1658y0.mo3431i(c10516y.f44648q);
        }
        if ((i8 & 16) != 0) {
            interfaceC1658y0.mo3428f(c10516y.f44649r);
        }
        if ((i8 & 32) != 0) {
            interfaceC1658y0.mo3411A(c10516y.f44650s);
        }
        if ((i8 & 64) != 0) {
            interfaceC1658y0.mo3446x(AbstractC10513V.m16884E(c10516y.f44651t));
        }
        if ((i8 & 128) != 0) {
            interfaceC1658y0.mo3419I(AbstractC10513V.m16884E(c10516y.f44652u));
        }
        if ((i8 & 1024) != 0) {
            interfaceC1658y0.mo3427e(c10516y.f44655x);
        }
        if ((i8 & 256) != 0) {
            interfaceC1658y0.mo3436n(c10516y.f44653v);
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
            interfaceC1658y0.mo3424b(c10516y.f44654w);
        }
        if ((i8 & 2048) != 0) {
            interfaceC1658y0.mo3434l(c10516y.f44656y);
        }
        if (i9 != 0) {
            interfaceC1658y0.mo3443u(C10529f0.m17026b(this.f5580w) * interfaceC1658y0.mo3433k());
            interfaceC1658y0.mo3447y(C10529f0.m17027c(this.f5580w) * interfaceC1658y0.mo3426d());
        }
        boolean z10 = c10516y.f44637B;
        C2792A c2792a = AbstractC10513V.f44630a;
        boolean z11 = z10 && c10516y.f44636A != c2792a;
        if ((i8 & 24576) != 0) {
            interfaceC1658y0.mo3415E(z11);
            interfaceC1658y0.mo3444v(c10516y.f44637B && c10516y.f44636A == c2792a);
        }
        if ((131072 & i8) != 0) {
            interfaceC1658y0.mo3417G(c10516y.f44642G);
        }
        if ((32768 & i8) != 0) {
            interfaceC1658y0.mo3416F(c10516y.f44638C);
        }
        boolean m3402g = this.f5574q.m3402g(c10516y.f44643H, c10516y.f44647p, z11, c10516y.f44650s, c10516y.f44639D);
        if (c1563o0.f5510f) {
            interfaceC1658y0.mo3418H(c1563o0.m3397b());
        }
        if (z11 && c1563o0.f5511g) {
            z8 = true;
        }
        C1660z c1660z = this.f5570m;
        if (z9 != z8 || (z8 && m3402g)) {
            if (!this.f5573p && !this.f5575r) {
                c1660z.invalidate();
                m3496m(true);
            }
        } else if (Build.VERSION.SDK_INT >= 26) {
            C1550I1.f5450a.m3290a(c1660z);
        } else {
            c1660z.invalidate();
        }
        if (!this.f5576s && interfaceC1658y0.mo3422L() > 0.0f && (c0020b = this.f5572o) != null) {
            c0020b.mo15a();
        }
        if ((i8 & 7963) != 0) {
            this.f5578u.m3328c();
        }
        this.f5582y = c10516y.f44644m;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: e */
    public final void mo3077e(float[] fArr) {
        C10506N.m16877g(fArr, this.f5578u.m3327b(this.f5581x));
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: f */
    public final void mo3078f(InterfaceC10545u interfaceC10545u, C10849c c10849c) {
        Canvas m17021b = AbstractC10526e.m17021b(interfaceC10545u);
        boolean isHardwareAccelerated = m17021b.isHardwareAccelerated();
        InterfaceC1658y0 interfaceC1658y0 = this.f5581x;
        if (isHardwareAccelerated) {
            mo3082j();
            boolean z8 = interfaceC1658y0.mo3422L() > 0.0f;
            this.f5576s = z8;
            if (z8) {
                interfaceC10545u.mo17016r();
            }
            interfaceC1658y0.mo3440r(m17021b);
            if (this.f5576s) {
                interfaceC10545u.mo17012n();
                return;
            }
            return;
        }
        float mo3442t = interfaceC1658y0.mo3442t();
        float mo3441s = interfaceC1658y0.mo3441s();
        float mo3412B = interfaceC1658y0.mo3412B();
        float mo3438p = interfaceC1658y0.mo3438p();
        if (interfaceC1658y0.mo3423a() < 1.0f) {
            C10533i c10533i = this.f5577t;
            if (c10533i == null) {
                c10533i = AbstractC10513V.m16898h();
                this.f5577t = c10533i;
            }
            c10533i.m17033c(interfaceC1658y0.mo3423a());
            m17021b.saveLayer(mo3442t, mo3441s, mo3412B, mo3438p, c10533i.f44692a);
        } else {
            interfaceC10545u.mo17011m();
        }
        interfaceC10545u.mo17008j(mo3442t, mo3441s);
        interfaceC10545u.mo17014p(this.f5578u.m3327b(interfaceC1658y0));
        if (interfaceC1658y0.mo3413C() || interfaceC1658y0.mo3439q()) {
            this.f5574q.m3396a(interfaceC10545u);
        }
        C0143q c0143q = this.f5571n;
        if (c0143q != null) {
            c0143q.mo3i(interfaceC10545u, null);
        }
        interfaceC10545u.mo17009k();
        m3496m(false);
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: g */
    public final void mo3079g(float[] fArr) {
        float[] m3326a = this.f5578u.m3326a(this.f5581x);
        if (m3326a != null) {
            C10506N.m16877g(fArr, m3326a);
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: h */
    public final void mo3080h() {
        InterfaceC1658y0 interfaceC1658y0 = this.f5581x;
        if (interfaceC1658y0.mo3435m()) {
            interfaceC1658y0.mo3430h();
        }
        this.f5571n = null;
        this.f5572o = null;
        this.f5575r = true;
        m3496m(false);
        C1660z c1660z = this.f5570m;
        c1660z.f5777L = true;
        c1660z.m3580G(this);
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: i */
    public final void mo3081i(long j8) {
        InterfaceC1658y0 interfaceC1658y0 = this.f5581x;
        int mo3442t = interfaceC1658y0.mo3442t();
        int mo3441s = interfaceC1658y0.mo3441s();
        int i8 = (int) (j8 >> 32);
        int i9 = (int) (j8 & 4294967295L);
        if (mo3442t == i8 && mo3441s == i9) {
            return;
        }
        if (mo3442t != i8) {
            interfaceC1658y0.mo3437o(i8 - mo3442t);
        }
        if (mo3441s != i9) {
            interfaceC1658y0.mo3414D(i9 - mo3441s);
        }
        int i10 = Build.VERSION.SDK_INT;
        C1660z c1660z = this.f5570m;
        if (i10 >= 26) {
            C1550I1.f5450a.m3290a(c1660z);
        } else {
            c1660z.invalidate();
        }
        this.f5578u.m3328c();
    }

    @Override // p062H0.InterfaceC1393l0
    public final void invalidate() {
        if (this.f5573p || this.f5575r) {
            return;
        }
        this.f5570m.invalidate();
        m3496m(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    @Override // p062H0.InterfaceC1393l0
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3082j() {
        InterfaceC10511T interfaceC10511T;
        C0143q c0143q;
        boolean z8 = this.f5573p;
        InterfaceC1658y0 interfaceC1658y0 = this.f5581x;
        if (z8 || !interfaceC1658y0.mo3435m()) {
            if (interfaceC1658y0.mo3413C()) {
                C1563O0 c1563o0 = this.f5574q;
                if (c1563o0.f5511g) {
                    c1563o0.m3403h();
                    interfaceC10511T = c1563o0.f5509e;
                    c0143q = this.f5571n;
                    if (c0143q != null) {
                        interfaceC1658y0.mo3448z(this.f5579v, interfaceC10511T, new C0208P(9, c0143q));
                    }
                    m3496m(false);
                }
            }
            interfaceC10511T = null;
            c0143q = this.f5571n;
            if (c0143q != null) {
            }
            m3496m(false);
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: k */
    public final boolean mo3083k(long j8) {
        float m16533f = C10333c.m16533f(j8);
        float m16534g = C10333c.m16534g(j8);
        InterfaceC1658y0 interfaceC1658y0 = this.f5581x;
        if (interfaceC1658y0.mo3439q()) {
            return 0.0f <= m16533f && m16533f < ((float) interfaceC1658y0.mo3433k()) && 0.0f <= m16534g && m16534g < ((float) interfaceC1658y0.mo3426d());
        }
        if (interfaceC1658y0.mo3413C()) {
            return this.f5574q.m3401f(j8);
        }
        return true;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: l */
    public final void mo3084l(C10332b c10332b, boolean z8) {
        InterfaceC1658y0 interfaceC1658y0 = this.f5581x;
        C1557L0 c1557l0 = this.f5578u;
        if (!z8) {
            C10506N.m16873c(c1557l0.m3327b(interfaceC1658y0), c10332b);
            return;
        }
        float[] m3326a = c1557l0.m3326a(interfaceC1658y0);
        if (m3326a != null) {
            C10506N.m16873c(m3326a, c10332b);
            return;
        }
        c10332b.f44129a = 0.0f;
        c10332b.f44130b = 0.0f;
        c10332b.f44131c = 0.0f;
        c10332b.f44132d = 0.0f;
    }

    /* renamed from: m */
    public final void m3496m(boolean z8) {
        if (z8 != this.f5573p) {
            this.f5573p = z8;
            this.f5570m.m3595y(this, z8);
        }
    }
}
