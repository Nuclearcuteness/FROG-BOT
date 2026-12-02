package p273f5;

import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: f5.A0 */
/* loaded from: classes3.dex */
public final class C7185A0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f28901m;

    /* renamed from: n */
    public final /* synthetic */ String f28902n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f28903o;

    public /* synthetic */ C7185A0(String str, C5136g0 c5136g0, int i8) {
        this.f28901m = i8;
        this.f28902n = str;
        this.f28903o = c5136g0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f28903o;
        switch (this.f28901m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) != 16 || !c5155q.m8487E()) {
                    List list = AbstractC7277l1.f29576a;
                    AbstractC4582z.m7610i(this.f28902n, null, ((Boolean) c5136g0.getValue()).booleanValue() ? EnumC4526A.f17482o : EnumC4526A.f17483p, c5155q, 0, 2);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) != 16 || !c5155q2.m8487E()) {
                    List list2 = AbstractC7277l1.f29576a;
                    AbstractC4582z.m7610i(this.f28902n, null, (EnumC4526A) c5136g0.getValue(), c5155q2, 0, 2);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) != 16 || !c5155q3.m8487E()) {
                    String str = this.f28902n;
                    if (str == null) {
                        str = "Ask every time";
                    }
                    String str2 = str;
                    c5155q3.m8506Y(5004770);
                    Object m8497O = c5155q3.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        m8497O = new C7197E0(c5136g0, 2);
                        c5155q3.m8525i0(m8497O);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4554b0.m7596b("External player", null, "Which app receives an episode sent to another player", str2, (InterfaceC5040a) m8497O, false, false, false, false, null, null, null, c5155q3, 24966, 0, 8162);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
