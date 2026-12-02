package p193W4;

import p017C.C0404d;
import p041E6.C0900B;
import p150R4.C3974x1;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: W4.c2 */
/* loaded from: classes3.dex */
public final class C5335c2 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f21615m;

    /* renamed from: n */
    public final /* synthetic */ C5274J f21616n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f21617o;

    public /* synthetic */ C5335c2(C5274J c5274j, InterfaceC5042c interfaceC5042c, int i8) {
        this.f21615m = i8;
        this.f21616n = c5274j;
        this.f21617o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f21615m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    String valueOf = String.valueOf(this.f21616n.m8791c().size());
                    c5155q.m8506Y(5004770);
                    InterfaceC5042c interfaceC5042c = this.f21617o;
                    boolean m8520g = c5155q.m8520g(interfaceC5042c);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C3974x1(interfaceC5042c, 5);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4554b0.m7596b("Saved chapters", null, "Read offline on this device", valueOf, (InterfaceC5040a) m8497O, false, false, false, false, null, null, null, c5155q, 390, 0, 8162);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String valueOf2 = String.valueOf(this.f21616n.m8797k().size());
                    c5155q2.m8506Y(5004770);
                    InterfaceC5042c interfaceC5042c2 = this.f21617o;
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5042c2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C3974x1(interfaceC5042c2, 6);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7596b("Saved manga", null, "Your manga list and reading progress", valueOf2, (InterfaceC5040a) m8497O2, false, false, false, false, null, null, null, c5155q2, 390, 0, 8162);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
