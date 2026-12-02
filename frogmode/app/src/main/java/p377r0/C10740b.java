package p377r0;

import android.graphics.Paint;
import p041E6.C0907f;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p244c1.C6448c;
import p244c1.EnumC6458m;
import p247c4.C6491A;
import p333m0.AbstractC10102f;
import p350o0.AbstractC10331a;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10517Z;
import p359p0.AbstractC10543s;
import p359p0.AbstractC10549y;
import p359p0.C10532h;
import p359p0.C10533i;
import p359p0.C10539o;
import p359p0.C10548x;
import p359p0.InterfaceC10511T;
import p359p0.InterfaceC10545u;

/* renamed from: r0.b */
/* loaded from: classes.dex */
public final class C10740b implements InterfaceC10742d {

    /* renamed from: m */
    public final C10739a f45700m;

    /* renamed from: n */
    public final C6491A f45701n;

    /* renamed from: o */
    public C10533i f45702o;

    /* renamed from: p */
    public C10533i f45703p;

    public C10740b() {
        C6448c c6448c = AbstractC10741c.f45704a;
        EnumC6458m enumC6458m = EnumC6458m.f25999m;
        C10744f c10744f = new C10744f();
        C10739a c10739a = new C10739a();
        c10739a.f45696a = c6448c;
        c10739a.f45697b = enumC6458m;
        c10739a.f45698c = c10744f;
        c10739a.f45699d = 0L;
        this.f45700m = c10739a;
        this.f45701n = new C6491A(this);
    }

    /* renamed from: a */
    public static C10533i m17210a(C10740b c10740b, long j8, AbstractC10743e abstractC10743e, float f8, int i8) {
        C10533i m17213f = c10740b.m17213f(abstractC10743e);
        if (f8 != 1.0f) {
            j8 = C10548x.m17061c(C10548x.m17063e(j8) * f8, j8);
        }
        if (!C10548x.m17062d(AbstractC10513V.m16893c(m17213f.f44692a.getColor()), j8)) {
            m17213f.m17035e(j8);
        }
        if (m17213f.f44694c != null) {
            m17213f.m17038h(null);
        }
        if (!AbstractC5444k.m9023c(m17213f.f44695d, null)) {
            m17213f.m17036f(null);
        }
        if (m17213f.f44693b != i8) {
            m17213f.m17034d(i8);
        }
        if (m17213f.f44692a.isFilterBitmap()) {
            return m17213f;
        }
        m17213f.m17037g(1);
        return m17213f;
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: C */
    public final C6491A mo2890C() {
        return this.f45701n;
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: D */
    public final void mo2891D(InterfaceC10511T interfaceC10511T, long j8, AbstractC10743e abstractC10743e) {
        this.f45700m.f45698c.mo17018t(interfaceC10511T, m17210a(this, j8, abstractC10743e, 1.0f, 3));
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: E */
    public final void mo2892E(AbstractC10543s abstractC10543s, long j8, long j9, float f8, float f9) {
        InterfaceC10545u interfaceC10545u = this.f45700m.f45698c;
        C10533i c10533i = this.f45703p;
        if (c10533i == null) {
            c10533i = AbstractC10513V.m16898h();
            c10533i.m17042l(1);
            this.f45703p = c10533i;
        }
        abstractC10543s.mo16938a(f9, this.f45701n.m11270B(), c10533i);
        if (!AbstractC5444k.m9023c(c10533i.f44695d, null)) {
            c10533i.m17036f(null);
        }
        if (c10533i.f44693b != 3) {
            c10533i.m17034d(3);
        }
        Paint paint = c10533i.f44692a;
        if (paint.getStrokeWidth() != f8) {
            c10533i.m17041k(f8);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            c10533i.f44692a.setStrokeMiter(4.0f);
        }
        if (c10533i.m17031a() != 0) {
            c10533i.m17039i(0);
        }
        if (c10533i.m17032b() != 0) {
            c10533i.m17040j(0);
        }
        if (!paint.isFilterBitmap()) {
            c10533i.m17037g(1);
        }
        interfaceC10545u.mo17002d(j8, j9, c10533i);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return Math.round(mo613V(j8));
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: G */
    public final void mo2893G(AbstractC10543s abstractC10543s, long j8, long j9, float f8, AbstractC10743e abstractC10743e, AbstractC10549y abstractC10549y, int i8) {
        this.f45700m.f45698c.mo17013o(C10333c.m16533f(j8), C10333c.m16534g(j8), C10336f.m16555e(j9) + C10333c.m16533f(j8), C10336f.m16552b(j9) + C10333c.m16534g(j8), m17211d(abstractC10543s, abstractC10743e, f8, abstractC10549y, i8, 1));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final /* synthetic */ float mo610H(long j8) {
        return AbstractC5147m.m8435f(j8, this);
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: J */
    public final void mo2894J(AbstractC10517Z abstractC10517Z, float f8, long j8) {
        this.f45700m.f45698c.mo17015q(f8, j8, m17211d(abstractC10517Z, C10745g.f45705a, 1.0f, null, 3, 1));
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: M */
    public final void mo2895M(long j8, float f8, float f9, long j9, long j10, C10746h c10746h) {
        this.f45700m.f45698c.mo17006h(C10333c.m16533f(j9), C10333c.m16534g(j9), C10336f.m16555e(j10) + C10333c.m16533f(j9), C10336f.m16552b(j10) + C10333c.m16534g(j9), f8, f9, m17210a(this, j8, c10746h, 1.0f, 3));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final /* synthetic */ int mo611N(float f8) {
        return AbstractC5147m.m8433d(f8, this);
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: P */
    public final void mo2896P(long j8, long j9, long j10, long j11, AbstractC10743e abstractC10743e, int i8) {
        this.f45700m.f45698c.mo17000b(C10333c.m16533f(j9), C10333c.m16534g(j9), C10336f.m16555e(j10) + C10333c.m16533f(j9), C10336f.m16552b(j10) + C10333c.m16534g(j9), AbstractC10331a.m16523b(j11), AbstractC10331a.m16524c(j11), m17210a(this, j8, abstractC10743e, 1.0f, i8));
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: Q */
    public final void mo2897Q(long j8, long j9, long j10, float f8, int i8) {
        InterfaceC10545u interfaceC10545u = this.f45700m.f45698c;
        C10533i c10533i = this.f45703p;
        if (c10533i == null) {
            c10533i = AbstractC10513V.m16898h();
            c10533i.m17042l(1);
            this.f45703p = c10533i;
        }
        if (!C10548x.m17062d(AbstractC10513V.m16893c(c10533i.f44692a.getColor()), j8)) {
            c10533i.m17035e(j8);
        }
        if (c10533i.f44694c != null) {
            c10533i.m17038h(null);
        }
        if (!AbstractC5444k.m9023c(c10533i.f44695d, null)) {
            c10533i.m17036f(null);
        }
        if (c10533i.f44693b != 3) {
            c10533i.m17034d(3);
        }
        Paint paint = c10533i.f44692a;
        if (paint.getStrokeWidth() != f8) {
            c10533i.m17041k(f8);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            c10533i.f44692a.setStrokeMiter(4.0f);
        }
        if (c10533i.m17031a() != i8) {
            c10533i.m17039i(i8);
        }
        if (c10533i.m17032b() != 0) {
            c10533i.m17040j(0);
        }
        if (!paint.isFilterBitmap()) {
            c10533i.m17037g(1);
        }
        interfaceC10545u.mo17002d(j9, j10, c10533i);
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: R */
    public final long mo2898R() {
        return AbstractC10102f.m16054b0(this.f45701n.m11270B());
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

    @Override // p377r0.InterfaceC10742d
    /* renamed from: X */
    public final void mo2899X(long j8, long j9, long j10, float f8, AbstractC10743e abstractC10743e, int i8) {
        this.f45700m.f45698c.mo17013o(C10333c.m16533f(j9), C10333c.m16534g(j9), C10336f.m16555e(j10) + C10333c.m16533f(j9), C10336f.m16552b(j10) + C10333c.m16534g(j9), m17210a(this, j8, abstractC10743e, f8, i8));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f45700m.f45696a.mo615b();
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: b0 */
    public final void mo2901b0(InterfaceC10511T interfaceC10511T, AbstractC10543s abstractC10543s, float f8, AbstractC10743e abstractC10743e, int i8) {
        this.f45700m.f45698c.mo17018t(interfaceC10511T, m17211d(abstractC10543s, abstractC10743e, f8, null, i8, 1));
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: c */
    public final long mo2902c() {
        return this.f45701n.m11270B();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return AbstractC5147m.m8439j(mo624k0(f8), this);
    }

    /* renamed from: d */
    public final C10533i m17211d(AbstractC10543s abstractC10543s, AbstractC10743e abstractC10743e, float f8, AbstractC10549y abstractC10549y, int i8, int i9) {
        C10533i m17213f = m17213f(abstractC10743e);
        if (abstractC10543s != null) {
            abstractC10543s.mo16938a(f8, this.f45701n.m11270B(), m17213f);
        } else {
            if (m17213f.f44694c != null) {
                m17213f.m17038h(null);
            }
            long m16893c = AbstractC10513V.m16893c(m17213f.f44692a.getColor());
            long j8 = C10548x.f44714b;
            if (!C10548x.m17062d(m16893c, j8)) {
                m17213f.m17035e(j8);
            }
            if (m17213f.f44692a.getAlpha() / 255.0f != f8) {
                m17213f.m17033c(f8);
            }
        }
        if (!AbstractC5444k.m9023c(m17213f.f44695d, abstractC10549y)) {
            m17213f.m17036f(abstractC10549y);
        }
        if (m17213f.f44693b != i8) {
            m17213f.m17034d(i8);
        }
        if (m17213f.f44692a.isFilterBitmap() == i9) {
            return m17213f;
        }
        m17213f.m17037g(i9);
        return m17213f;
    }

    /* renamed from: e */
    public final void m17212e(C10532h c10532h, C10539o c10539o) {
        this.f45700m.f45698c.mo17019u(c10532h, m17211d(null, C10745g.f45705a, 1.0f, c10539o, 3, 1));
    }

    /* renamed from: f */
    public final C10533i m17213f(AbstractC10743e abstractC10743e) {
        if (AbstractC5444k.m9023c(abstractC10743e, C10745g.f45705a)) {
            C10533i c10533i = this.f45702o;
            if (c10533i != null) {
                return c10533i;
            }
            C10533i m16898h = AbstractC10513V.m16898h();
            m16898h.m17042l(0);
            this.f45702o = m16898h;
            return m16898h;
        }
        if (!(abstractC10743e instanceof C10746h)) {
            throw new C0907f();
        }
        C10533i c10533i2 = this.f45703p;
        if (c10533i2 == null) {
            c10533i2 = AbstractC10513V.m16898h();
            c10533i2.m17042l(1);
            this.f45703p = c10533i2;
        }
        Paint paint = c10533i2.f44692a;
        float strokeWidth = paint.getStrokeWidth();
        C10746h c10746h = (C10746h) abstractC10743e;
        float f8 = c10746h.f45706a;
        if (strokeWidth != f8) {
            c10533i2.m17041k(f8);
        }
        int m17031a = c10533i2.m17031a();
        int i8 = c10746h.f45708c;
        if (m17031a != i8) {
            c10533i2.m17039i(i8);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f9 = c10746h.f45707b;
        if (strokeMiter != f9) {
            c10533i2.f44692a.setStrokeMiter(f9);
        }
        int m17032b = c10533i2.m17032b();
        int i9 = c10746h.f45709d;
        if (m17032b == i9) {
            return c10533i2;
        }
        c10533i2.m17040j(i9);
        return c10533i2;
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: f0 */
    public final void mo2906f0(C10532h c10532h, long j8, long j9, long j10, long j11, float f8, AbstractC10549y abstractC10549y, int i8) {
        this.f45700m.f45698c.mo17010l(c10532h, j8, j9, j10, j11, m17211d(null, C10745g.f45705a, f8, abstractC10549y, 3, i8));
    }

    @Override // p377r0.InterfaceC10742d
    public final EnumC6458m getLayoutDirection() {
        return this.f45700m.f45697b;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return i8 / mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return f8 / mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f45700m.f45696a.mo625p();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final /* synthetic */ long mo626v(long j8) {
        return AbstractC5147m.m8436g(j8, this);
    }

    @Override // p377r0.InterfaceC10742d
    /* renamed from: w */
    public final void mo2907w(long j8, float f8, long j9, AbstractC10743e abstractC10743e) {
        this.f45700m.f45698c.mo17015q(f8, j9, m17210a(this, j8, abstractC10743e, 1.0f, 3));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return mo615b() * f8;
    }
}
