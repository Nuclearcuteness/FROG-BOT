package p257d5;

import p041E6.C0900B;
import p069I.AbstractC1523g;
import p109M4.C3020P;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3853Z;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p167T4.C4528C;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: d5.A */
/* loaded from: classes3.dex */
public final class C6855A implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f27412m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f27413n;

    /* renamed from: o */
    public final /* synthetic */ boolean f27414o;

    public /* synthetic */ C6855A(InterfaceC5042c interfaceC5042c, boolean z8, int i8) {
        this.f27412m = i8;
        this.f27413n = interfaceC5042c;
        this.f27414o = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f27412m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q));
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 6, 4);
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = this.f27413n;
                    boolean m8520g = c5155q.m8520g(interfaceC5042c);
                    boolean z8 = this.f27414o;
                    boolean m8522h = m8520g | c5155q.m8522h(z8);
                    Object m8497O = c5155q.m8497O();
                    if (m8522h || m8497O == C5145l.f20694a) {
                        m8497O = new C4528C(interfaceC5042c, z8, 2);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6866h, AbstractC6929b.m12224b(324911875, new C3020P(11, z8), c5155q), c5155q, 196608, 20);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC3780G1.m6999O("Schedule", null, null, null, AbstractC6929b.m12224b(403348070, new C6855A(this.f27413n, this.f27414o, 0), c5155q2), null, c5155q2, 24582, 46);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC3853Z.m7069b(false, AbstractC6929b.m12224b(1300179275, new C6855A(this.f27413n, this.f27414o, 1), c5155q3), c5155q3, 48, 1);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
