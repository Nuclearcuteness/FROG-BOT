package p052G;

import p002A1.C0027a;
import p017C.C0417q;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.InterfaceC1415w0;
import p062H0.InterfaceC1416x;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p186V6.InterfaceC5040a;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10102f;
import p350o0.C10334d;
import p432y.C12019k;

/* renamed from: G.i */
/* loaded from: classes.dex */
public final class C1174i extends AbstractC7737p implements InterfaceC1166a, InterfaceC1416x, InterfaceC1415w0 {

    /* renamed from: B */
    public static final C0027a f4004B = new C0027a(10);

    /* renamed from: A */
    public boolean f4005A;

    /* renamed from: z */
    public C12019k f4006z;

    /* renamed from: y0 */
    public static final C10334d m2387y0(C1174i c1174i, AbstractC1383g0 abstractC1383g0, InterfaceC5040a interfaceC5040a) {
        C10334d c10334d;
        if (c1174i.f31637y && c1174i.f4005A) {
            AbstractC1383g0 m3015p = AbstractC1382g.m3015p(c1174i);
            if (!abstractC1383g0.mo2825K0().f31637y) {
                abstractC1383g0 = null;
            }
            if (abstractC1383g0 != null && (c10334d = (C10334d) interfaceC5040a.mo15a()) != null) {
                C10334d mo2082A = m3015p.mo2082A(abstractC1383g0, false);
                return c10334d.m16548i(AbstractC10102f.m16042I(mo2082A.f44135a, mo2082A.f44136b));
            }
        }
        return null;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    @Override // p062H0.InterfaceC1415w0
    /* renamed from: q */
    public final Object mo19q() {
        return f4004B;
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: r */
    public final void mo882r(InterfaceC1041r interfaceC1041r) {
        this.f4005A = true;
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: s */
    public final /* synthetic */ void mo883s(long j8) {
    }

    @Override // p052G.InterfaceC1166a
    /* renamed from: u */
    public final Object mo2385u(AbstractC1383g0 abstractC1383g0, InterfaceC5040a interfaceC5040a, AbstractC3097c abstractC3097c) {
        Object m13230k = AbstractC7635F.m13230k(new C1173h(this, abstractC1383g0, interfaceC5040a, new C0417q(this, abstractC1383g0, interfaceC5040a), null), abstractC3097c);
        return m13230k == EnumC2975a.f10724m ? m13230k : C0900B.f3255a;
    }
}
