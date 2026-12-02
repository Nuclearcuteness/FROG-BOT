package p150R4;

import p008B.C0183B;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p264e5.C6946B;

/* renamed from: R4.j2 */
/* loaded from: classes3.dex */
public final class C3905j2 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14261m;

    /* renamed from: n */
    public final /* synthetic */ C6928a f14262n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f14263o;

    public /* synthetic */ C3905j2(C6928a c6928a, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f14261m = i8;
        this.f14262n = c6928a;
        this.f14263o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f14261m) {
            case 0:
                C0183B c0183b = (C0183B) obj;
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c0183b, "$this$DropdownMenu");
                if ((intValue & 6) == 0) {
                    intValue |= c5155q.m8520g(c0183b) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(5004770);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        m8497O = new C3880e2(1, this.f14263o);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    this.f14262n.mo358l(c0183b, (InterfaceC5040a) m8497O, c5155q, Integer.valueOf((intValue & 14) | 48));
                }
                break;
            default:
                C0183B c0183b2 = (C0183B) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c0183b2, "$this$DropdownMenu");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c5155q2.m8520g(c0183b2) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(5004770);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C6946B(2, this.f14263o);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    this.f14262n.mo358l(c0183b2, (InterfaceC5040a) m8497O2, c5155q2, Integer.valueOf((intValue2 & 14) | 48));
                }
                break;
        }
        return C0900B.f3255a;
    }
}
