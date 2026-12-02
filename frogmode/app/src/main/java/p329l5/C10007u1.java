package p329l5;

import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p247c4.AbstractC6513v;
import p300i5.C7993U6;

/* renamed from: l5.u1 */
/* loaded from: classes3.dex */
public final class C10007u1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f42898m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f42899n;

    /* renamed from: o */
    public final /* synthetic */ List f42900o;

    public /* synthetic */ C10007u1(int i8, InterfaceC5122Z interfaceC5122Z, List list) {
        this.f42898m = i8;
        this.f42899n = interfaceC5122Z;
        this.f42900o = list;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f42898m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z = this.f42899n;
                    String str = (String) interfaceC5122Z.getValue();
                    c5155q.m8506Y(5004770);
                    boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C7993U6(22, interfaceC5122Z);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC6513v.m11413h(str, (InterfaceC5042c) m8497O, this.f42900o.size(), "chapter", c5155q, 3072, 0);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z2 = this.f42899n;
                    String str2 = (String) interfaceC5122Z2.getValue();
                    c5155q2.m8506Y(5004770);
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C9990s2(5, interfaceC5122Z2);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC6513v.m11413h(str2, (InterfaceC5042c) m8497O2, this.f42900o.size(), null, c5155q2, 0, 8);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z3 = this.f42899n;
                    String str3 = (String) interfaceC5122Z3.getValue();
                    c5155q3.m8506Y(5004770);
                    boolean m8520g3 = c5155q3.m8520g(interfaceC5122Z3);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8520g3 || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C9990s2(10, interfaceC5122Z3);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC6513v.m11413h(str3, (InterfaceC5042c) m8497O3, this.f42900o.size(), null, c5155q3, 0, 8);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
