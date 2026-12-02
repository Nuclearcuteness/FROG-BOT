package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import p017C.C0404d;
import p041E6.C0900B;
import p175U4.C4781f;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p295i0.C7735n;

/* renamed from: l5.q1 */
/* loaded from: classes3.dex */
public final class C9971q1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f42646m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f42647n;

    /* renamed from: o */
    public final /* synthetic */ String f42648o;

    public C9971q1(InterfaceC5122Z interfaceC5122Z, String str) {
        this.f42646m = 2;
        this.f42648o = str;
        this.f42647n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f42646m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5122Z interfaceC5122Z = this.f42647n;
                    boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                    String str = this.f42648o;
                    boolean m8520g2 = m8520g | c5155q.m8520g(str);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g2 || m8497O == C5145l.f20694a) {
                        m8497O = new C4781f(interfaceC5122Z, str, 6);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC9778V1.m15941c("Back 15s", false, (InterfaceC5040a) m8497O, null, 0, c5155q, 54, 24);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5122Z interfaceC5122Z2 = this.f42647n;
                    boolean m8520g3 = c5155q2.m8520g(interfaceC5122Z2);
                    String str2 = this.f42648o;
                    boolean m8520g4 = m8520g3 | c5155q2.m8520g(str2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g4 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C4781f(interfaceC5122Z2, str2, 7);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9778V1.m15941c("Forward 30s", false, (InterfaceC5040a) m8497O2, null, 0, c5155q2, 54, 24);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z3 = this.f42647n;
                    boolean booleanValue = ((Boolean) interfaceC5122Z3.getValue()).booleanValue();
                    c5155q3.m8506Y(5004770);
                    boolean m8520g5 = c5155q3.m8520g(interfaceC5122Z3);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8520g5 || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C9718O3(25, interfaceC5122Z3);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC9778V1.m15942d(3072, 0, (InterfaceC5040a) m8497O3, c5155q3, AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2), this.f42648o, booleanValue);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C9971q1(InterfaceC5122Z interfaceC5122Z, String str, int i8) {
        this.f42646m = i8;
        this.f42647n = interfaceC5122Z;
        this.f42648o = str;
    }
}
