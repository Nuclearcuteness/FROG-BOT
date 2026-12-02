package p329l5;

import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;

/* renamed from: l5.L */
/* loaded from: classes3.dex */
public final class C9687L implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40923m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f40924n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f40925o;

    public /* synthetic */ C9687L(C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f40923m = i8;
        this.f40924n = c9181u7;
        this.f40925o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40923m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC9761T2.m15922k(this.f40924n, (String) this.f40925o.getValue(), null, c5155q, 0, 4);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z = this.f40925o;
                    String str = (String) interfaceC5122Z.getValue();
                    String str2 = this.f40924n.f38639a == EnumC9062H4.f37941v ? "Search team, sport or channel" : "Search this day";
                    c5155q2.m8506Y(5004770);
                    boolean m8520g = c5155q2.m8520g(interfaceC5122Z);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C9990s2(9, interfaceC5122Z);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9802X7.m16008u(str, str2, (InterfaceC5042c) m8497O, null, null, c5155q2, 0, 24);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
