package p359p0;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: p0.Y */
/* loaded from: classes.dex */
public final class C10516Y implements InterfaceC6447b {

    /* renamed from: A */
    public InterfaceC10521b0 f44636A;

    /* renamed from: B */
    public boolean f44637B;

    /* renamed from: C */
    public int f44638C;

    /* renamed from: D */
    public long f44639D;

    /* renamed from: E */
    public InterfaceC6447b f44640E;

    /* renamed from: F */
    public EnumC6458m f44641F;

    /* renamed from: G */
    public C10542r f44642G;

    /* renamed from: H */
    public AbstractC10510S f44643H;

    /* renamed from: m */
    public int f44644m;

    /* renamed from: n */
    public float f44645n;

    /* renamed from: o */
    public float f44646o;

    /* renamed from: p */
    public float f44647p;

    /* renamed from: q */
    public float f44648q;

    /* renamed from: r */
    public float f44649r;

    /* renamed from: s */
    public float f44650s;

    /* renamed from: t */
    public long f44651t;

    /* renamed from: u */
    public long f44652u;

    /* renamed from: v */
    public float f44653v;

    /* renamed from: w */
    public float f44654w;

    /* renamed from: x */
    public float f44655x;

    /* renamed from: y */
    public float f44656y;

    /* renamed from: z */
    public long f44657z;

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return Math.round(mo613V(j8));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final /* synthetic */ float mo610H(long j8) {
        return AbstractC5147m.m8435f(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final /* synthetic */ int mo611N(float f8) {
        return AbstractC5147m.m8433d(f8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final /* synthetic */ long mo612T(long j8) {
        return AbstractC5147m.m8438i(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final /* synthetic */ float mo613V(long j8) {
        return AbstractC5147m.m8437h(j8, this);
    }

    /* renamed from: a */
    public final void m16921a(float f8) {
        if (this.f44647p == f8) {
            return;
        }
        this.f44644m |= 4;
        this.f44647p = f8;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f44640E.mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return AbstractC5147m.m8439j(mo624k0(f8), this);
    }

    /* renamed from: d */
    public final void m16922d(long j8) {
        if (C10548x.m17062d(this.f44651t, j8)) {
            return;
        }
        this.f44644m |= 64;
        this.f44651t = j8;
    }

    /* renamed from: e */
    public final void m16923e(float f8) {
        if (this.f44656y == f8) {
            return;
        }
        this.f44644m |= 2048;
        this.f44656y = f8;
    }

    /* renamed from: f */
    public final void m16924f(boolean z8) {
        if (this.f44637B != z8) {
            this.f44644m |= 16384;
            this.f44637B = z8;
        }
    }

    /* renamed from: g */
    public final void m16925g(int i8) {
        if (this.f44638C == i8) {
            return;
        }
        this.f44644m |= 32768;
        this.f44638C = i8;
    }

    /* renamed from: h */
    public final void m16926h(AbstractC10514W abstractC10514W) {
        if (AbstractC5444k.m9023c(this.f44642G, abstractC10514W)) {
            return;
        }
        this.f44644m |= 131072;
        this.f44642G = (C10542r) abstractC10514W;
    }

    /* renamed from: i */
    public final void m16927i(float f8) {
        if (this.f44653v == f8) {
            return;
        }
        this.f44644m |= 256;
        this.f44653v = f8;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return i8 / mo615b();
    }

    /* renamed from: j */
    public final void m16928j(float f8) {
        if (this.f44654w == f8) {
            return;
        }
        this.f44644m |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        this.f44654w = f8;
    }

    /* renamed from: k */
    public final void m16929k(float f8) {
        if (this.f44655x == f8) {
            return;
        }
        this.f44644m |= 1024;
        this.f44655x = f8;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return f8 / mo615b();
    }

    /* renamed from: l */
    public final void m16930l(float f8) {
        if (this.f44645n == f8) {
            return;
        }
        this.f44644m |= 1;
        this.f44645n = f8;
    }

    /* renamed from: m */
    public final void m16931m(float f8) {
        if (this.f44646o == f8) {
            return;
        }
        this.f44644m |= 2;
        this.f44646o = f8;
    }

    /* renamed from: n */
    public final void m16932n(float f8) {
        if (this.f44650s == f8) {
            return;
        }
        this.f44644m |= 32;
        this.f44650s = f8;
    }

    /* renamed from: o */
    public final void m16933o(InterfaceC10521b0 interfaceC10521b0) {
        if (AbstractC5444k.m9023c(this.f44636A, interfaceC10521b0)) {
            return;
        }
        this.f44644m |= 8192;
        this.f44636A = interfaceC10521b0;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f44640E.mo625p();
    }

    /* renamed from: q */
    public final void m16934q(long j8) {
        if (C10548x.m17062d(this.f44652u, j8)) {
            return;
        }
        this.f44644m |= 128;
        this.f44652u = j8;
    }

    /* renamed from: r */
    public final void m16935r(long j8) {
        if (C10529f0.m17025a(this.f44657z, j8)) {
            return;
        }
        this.f44644m |= 4096;
        this.f44657z = j8;
    }

    /* renamed from: s */
    public final void m16936s(float f8) {
        if (this.f44648q == f8) {
            return;
        }
        this.f44644m |= 8;
        this.f44648q = f8;
    }

    /* renamed from: u */
    public final void m16937u(float f8) {
        if (this.f44649r == f8) {
            return;
        }
        this.f44644m |= 16;
        this.f44649r = f8;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final /* synthetic */ long mo626v(long j8) {
        return AbstractC5147m.m8436g(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return mo615b() * f8;
    }
}
