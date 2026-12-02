package p062H0;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p070I0.C1660z;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: H0.L */
/* loaded from: classes3.dex */
public final class C1356L extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ C1360P f4685n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC1395m0 f4686o;

    /* renamed from: p */
    public final /* synthetic */ long f4687p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1356L(C1360P c1360p, InterfaceC1395m0 interfaceC1395m0, long j8) {
        super(0);
        this.f4685n = c1360p;
        this.f4686o = interfaceC1395m0;
        this.f4687p = j8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        AbstractC1365V mo2824I0;
        C1360P c1360p = this.f4685n;
        AbstractC1006T abstractC1006T = null;
        if (AbstractC1382g.m3012m(c1360p.f4740a)) {
            AbstractC1383g0 abstractC1383g0 = c1360p.m2933a().f4876z;
            if (abstractC1383g0 != null) {
                abstractC1006T = abstractC1383g0.f4770u;
            }
        } else {
            AbstractC1383g0 abstractC1383g02 = c1360p.m2933a().f4876z;
            if (abstractC1383g02 != null && (mo2824I0 = abstractC1383g02.mo2824I0()) != null) {
                abstractC1006T = mo2824I0.f4770u;
            }
        }
        if (abstractC1006T == null) {
            abstractC1006T = ((C1660z) this.f4686o).getPlacementScope();
        }
        AbstractC1365V mo2824I02 = c1360p.m2933a().mo2824I0();
        AbstractC5444k.m9025e(mo2824I02);
        AbstractC1006T.m2109e(abstractC1006T, mo2824I02, this.f4687p);
        return C0900B.f3255a;
    }
}
