package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p295i0.C7735n;
import p320k5.C9132P2;

/* renamed from: l5.M4 */
/* loaded from: classes3.dex */
public final class C9701M4 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40984m;

    /* renamed from: n */
    public final /* synthetic */ C9132P2 f40985n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f40986o;

    public /* synthetic */ C9701M4(C9132P2 c9132p2, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f40984m = i8;
        this.f40985n = c9132p2;
        this.f40986o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40984m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C9132P2 c9132p2 = this.f40985n;
                    String str = c9132p2.f38363n;
                    if (AbstractC7049p.m12354c1(str)) {
                        str = AbstractC5147m.m8448s(new StringBuilder("Watch "), c9132p2.f38352c, " live in FrogMode's native player.");
                    }
                    String str2 = str;
                    InterfaceC5122Z interfaceC5122Z = this.f40986o;
                    boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    c5155q.m8506Y(5004770);
                    boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C9718O3(7, interfaceC5122Z);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC9778V1.m15942d(3072, 0, (InterfaceC5040a) m8497O, c5155q, AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2), str2, booleanValue);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C9132P2 c9132p22 = this.f40985n;
                    InterfaceC5122Z interfaceC5122Z2 = this.f40986o;
                    boolean booleanValue2 = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
                    c5155q2.m8506Y(5004770);
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C9718O3(12, interfaceC5122Z2);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9778V1.m15942d(3072, 0, (InterfaceC5040a) m8497O2, c5155q2, AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2), c9132p22.f38363n, booleanValue2);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
