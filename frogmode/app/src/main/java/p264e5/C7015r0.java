package p264e5;

import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4219B0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4365h0;
import p162T.C4417r2;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: e5.r0 */
/* loaded from: classes3.dex */
public final class C7015r0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f28268m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f28269n;

    public /* synthetic */ C7015r0(C6961I0 c6961i0, int i8) {
        this.f28268m = i8;
        this.f28269n = c6961i0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f28268m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC5852a.m9639B(), "Open filters", null, 0L, c5155q, 48, 12);
                    C6961I0 c6961i0 = this.f28269n;
                    if (c6961i0.m12260k().getActiveCount() > 0) {
                        AbstractC4237E3.m7395b(AbstractC10303E.m16467u(c6961i0.m12260k().getActiveCount(), " "), null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 196608, 0, 131038);
                    }
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                    C4417r2 m6863e = m6858c.m6863e(AbstractC4219B0.m7373b(c5155q2));
                    C6961I0 c6961i02 = this.f28269n;
                    boolean z8 = c6961i02.m12260k().getSeason() != null;
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.m3266b(8), 0.0f, c5155q2, 6, 4);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i = c5155q2.m8524i(c6961i02);
                    Object m8497O = c5155q2.m8497O();
                    if (m8524i || m8497O == C5145l.f20694a) {
                        m8497O = new C7028y(c6961i02, 14);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4365h0.m7478c(z8, (InterfaceC5040a) m8497O, AbstractC6990f.f28143e, m6856a, false, AbstractC6990f.f28144f, null, null, m6863e, null, null, c5155q2, 196992, 3792);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q3);
                    C4417r2 m6863e2 = m6858c2.m6863e(AbstractC4219B0.m7373b(c5155q3));
                    C6961I0 c6961i03 = this.f28269n;
                    boolean m9023c = AbstractC5444k.m9023c(c6961i03.m12260k().getFormat(), "MOVIE");
                    InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(C7735n.f31624m, m6858c2, AbstractC1523g.m3266b(8), 0.0f, c5155q3, 6, 4);
                    c5155q3.m8506Y(5004770);
                    boolean m8524i2 = c5155q3.m8524i(c6961i03);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8524i2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C7028y(c6961i03, 15);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4365h0.m7478c(m9023c, (InterfaceC5040a) m8497O2, AbstractC6990f.f28145g, m6856a2, false, null, null, null, m6863e2, null, null, c5155q3, 384, 3824);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
