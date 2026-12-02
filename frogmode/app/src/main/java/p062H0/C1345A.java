package p062H0;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p044F0.AbstractC1007U;
import p044F0.C1037n;
import p070I0.C1660z;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p359p0.AbstractC10513V;
import p359p0.C10533i;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p385s0.C10849c;

/* renamed from: H0.A */
/* loaded from: classes.dex */
public final class C1345A extends AbstractC1383g0 {

    /* renamed from: Y */
    public static final C10533i f4633Y;

    /* renamed from: W */
    public InterfaceC1418y f4634W;

    /* renamed from: X */
    public C1419z f4635X;

    static {
        C10533i m16898h = AbstractC10513V.m16898h();
        m16898h.m17035e(C10548x.f44719g);
        m16898h.m17041k(1.0f);
        m16898h.m17042l(1);
        f4633Y = m16898h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1345A(C1351G c1351g, InterfaceC1418y interfaceC1418y) {
        super(c1351g);
        this.f4634W = interfaceC1418y;
        this.f4635X = c1351g.f4667p != null ? new C1419z(this) : null;
        if ((((AbstractC7737p) interfaceC1418y).f31625m.f31627o & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
            throw new ClassCastException();
        }
    }

    @Override // p062H0.AbstractC1383g0
    /* renamed from: F0 */
    public final void mo2823F0() {
        if (this.f4635X == null) {
            this.f4635X = new C1419z(this);
        }
    }

    @Override // p062H0.AbstractC1383g0
    /* renamed from: I0 */
    public final AbstractC1365V mo2824I0() {
        return this.f4635X;
    }

    @Override // p062H0.AbstractC1383g0
    /* renamed from: K0 */
    public final AbstractC7737p mo2825K0() {
        return ((AbstractC7737p) this.f4634W).f31625m;
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: O */
    public final int mo2097O(int i8) {
        InterfaceC1418y interfaceC1418y = this.f4634W;
        AbstractC1383g0 abstractC1383g0 = this.f4875y;
        AbstractC5444k.m9025e(abstractC1383g0);
        return interfaceC1418y.mo471a(this, abstractC1383g0, i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: U */
    public final int mo2098U(int i8) {
        InterfaceC1418y interfaceC1418y = this.f4634W;
        AbstractC1383g0 abstractC1383g0 = this.f4875y;
        AbstractC5444k.m9025e(abstractC1383g0);
        return interfaceC1418y.mo475h(this, abstractC1383g0, i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: W */
    public final int mo2099W(int i8) {
        InterfaceC1418y interfaceC1418y = this.f4634W;
        AbstractC1383g0 abstractC1383g0 = this.f4875y;
        AbstractC5444k.m9025e(abstractC1383g0);
        return interfaceC1418y.mo473f(this, abstractC1383g0, i8);
    }

    @Override // p062H0.AbstractC1383g0
    /* renamed from: W0 */
    public final void mo2826W0(InterfaceC10545u interfaceC10545u, C10849c c10849c) {
        AbstractC1383g0 abstractC1383g0 = this.f4875y;
        AbstractC5444k.m9025e(abstractC1383g0);
        abstractC1383g0.m3024C0(interfaceC10545u, c10849c);
        if (((C1660z) AbstractC1354J.m2908a(this.f4874x)).getShowLayoutBounds()) {
            m3025D0(interfaceC10545u, f4633Y);
        }
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: d */
    public final AbstractC1007U mo2100d(long j8) {
        m2122m0(j8);
        InterfaceC1418y interfaceC1418y = this.f4634W;
        AbstractC1383g0 abstractC1383g0 = this.f4875y;
        AbstractC5444k.m9025e(abstractC1383g0);
        m3043Z0(interfaceC1418y.mo474g(this, abstractC1383g0, j8));
        m3039U0();
        return this;
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: e */
    public final int mo2101e(int i8) {
        InterfaceC1418y interfaceC1418y = this.f4634W;
        AbstractC1383g0 abstractC1383g0 = this.f4875y;
        AbstractC5444k.m9025e(abstractC1383g0);
        return interfaceC1418y.mo472e(this, abstractC1383g0, i8);
    }

    @Override // p044F0.AbstractC1007U
    /* renamed from: e0 */
    public final void mo2119e0(long j8, float f8, InterfaceC5042c interfaceC5042c) {
        m3041X0(j8, f8, interfaceC5042c, null);
        m2827h1();
    }

    @Override // p062H0.AbstractC1383g0, p044F0.AbstractC1007U
    /* renamed from: g0 */
    public final void mo2120g0(long j8, float f8, C10849c c10849c) {
        m3041X0(j8, f8, null, c10849c);
        m2827h1();
    }

    /* renamed from: h1 */
    public final void m2827h1() {
        if (this.f4768s) {
            return;
        }
        m3040V0();
        mo2947t0().mo972m();
        AbstractC5444k.m9025e(this.f4875y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i1 */
    public final void m2828i1(InterfaceC1418y interfaceC1418y) {
        if (!interfaceC1418y.equals(this.f4634W) && (((AbstractC7737p) interfaceC1418y).f31625m.f31627o & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
            throw new ClassCastException();
        }
        this.f4634W = interfaceC1418y;
    }

    @Override // p062H0.AbstractC1364U
    /* renamed from: n0 */
    public final int mo2829n0(C1037n c1037n) {
        C1419z c1419z = this.f4635X;
        if (c1419z == null) {
            return AbstractC1382g.m3001b(this, c1037n);
        }
        Integer num = (Integer) c1419z.f4775C.get(c1037n);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
