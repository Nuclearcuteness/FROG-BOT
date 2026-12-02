package p150R4;

import java.util.List;
import p008B.C0183B;
import p041E6.C0900B;
import p162T.AbstractC4389m;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;

/* renamed from: R4.i2 */
/* loaded from: classes3.dex */
public final class C3900i2 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14239m;

    /* renamed from: n */
    public final /* synthetic */ List f14240n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f14241o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f14242p;

    public /* synthetic */ C3900i2(List list, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f14239m = i8;
        this.f14240n = list;
        this.f14241o = interfaceC5042c;
        this.f14242p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f14239m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    for (final C3855Z1 c3855z1 : this.f14240n) {
                        C6928a m12224b = AbstractC6929b.m12224b(-1683185762, new C3895h2(c3855z1, 0), c5155q);
                        c5155q.m8506Y(-1746271574);
                        final InterfaceC5042c interfaceC5042c = this.f14241o;
                        boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8520g(c3855z1);
                        Object m8497O = c5155q.m8497O();
                        if (m8520g || m8497O == C5145l.f20694a) {
                            final InterfaceC5122Z interfaceC5122Z = this.f14242p;
                            final int i8 = 0;
                            m8497O = new InterfaceC5040a() { // from class: R4.g2
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    switch (i8) {
                                        case 0:
                                            interfaceC5122Z.setValue(Boolean.FALSE);
                                            interfaceC5042c.mo350c(c3855z1.f14023a);
                                            break;
                                        default:
                                            interfaceC5122Z.setValue(Boolean.FALSE);
                                            interfaceC5042c.mo350c(c3855z1.f14023a);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        AbstractC4389m.m7495b(m12224b, (InterfaceC5040a) m8497O, null, null, null, false, null, null, c5155q, 6, 508);
                    }
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    for (final C3855Z1 c3855z12 : this.f14240n) {
                        C6928a m12224b2 = AbstractC6929b.m12224b(1527887682, new C3895h2(c3855z12, 1), c5155q2);
                        c5155q2.m8506Y(-1746271574);
                        final InterfaceC5042c interfaceC5042c2 = this.f14241o;
                        boolean m8520g2 = c5155q2.m8520g(interfaceC5042c2) | c5155q2.m8520g(c3855z12);
                        Object m8497O2 = c5155q2.m8497O();
                        if (m8520g2 || m8497O2 == C5145l.f20694a) {
                            final InterfaceC5122Z interfaceC5122Z2 = this.f14242p;
                            final int i9 = 1;
                            m8497O2 = new InterfaceC5040a() { // from class: R4.g2
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    switch (i9) {
                                        case 0:
                                            interfaceC5122Z2.setValue(Boolean.FALSE);
                                            interfaceC5042c2.mo350c(c3855z12.f14023a);
                                            break;
                                        default:
                                            interfaceC5122Z2.setValue(Boolean.FALSE);
                                            interfaceC5042c2.mo350c(c3855z12.f14023a);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q2.m8525i0(m8497O2);
                        }
                        c5155q2.m8536q(false);
                        AbstractC4389m.m7495b(m12224b2, (InterfaceC5040a) m8497O2, null, null, null, false, null, null, c5155q2, 6, 508);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
