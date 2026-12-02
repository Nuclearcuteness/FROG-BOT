package p329l5;

import com.google.android.gms.internal.cast.AbstractC6569A;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p320k5.C9181U7;

/* renamed from: l5.Q0 */
/* loaded from: classes3.dex */
public final class C9733Q0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f41122m;

    /* renamed from: n */
    public final /* synthetic */ String f41123n;

    /* renamed from: o */
    public final /* synthetic */ C9181U7 f41124o;

    public /* synthetic */ C9733Q0(int i8, String str, C9181U7 c9181u7) {
        this.f41122m = i8;
        this.f41123n = str;
        this.f41124o = c9181u7;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f41122m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    boolean z8 = this.f41123n == null;
                    c5155q.m8506Y(5004770);
                    C9181U7 c9181u7 = this.f41124o;
                    boolean m8520g = c5155q.m8520g(c9181u7);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C9897i(6, c9181u7);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC9778V1.m15941c("All", z8, (InterfaceC5040a) m8497O, null, 0, c5155q, 6, 24);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(5004770);
                    C9181U7 c9181u72 = this.f41124o;
                    boolean m8520g2 = c5155q2.m8520g(c9181u72);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C9888h(1, c9181u72);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC6569A.m11665p(this.f41123n, (InterfaceC5042c) m8497O2, c5155q2, 0);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    c5155q3.m8506Y(-1633490746);
                    C9181U7 c9181u73 = this.f41124o;
                    boolean m8520g3 = c5155q3.m8520g(c9181u73);
                    String str = this.f41123n;
                    boolean m8520g4 = m8520g3 | c5155q3.m8520g(str);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8520g4 || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C9896h7(4, str, c9181u73);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC9778V1.m15941c("Clear recent", false, (InterfaceC5040a) m8497O3, null, 0, c5155q3, 54, 24);
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    boolean z9 = this.f41123n == null;
                    c5155q4.m8506Y(5004770);
                    C9181U7 c9181u74 = this.f41124o;
                    boolean m8520g5 = c5155q4.m8520g(c9181u74);
                    Object m8497O4 = c5155q4.m8497O();
                    if (m8520g5 || m8497O4 == C5145l.f20694a) {
                        m8497O4 = new C9704M7(2, c9181u74);
                        c5155q4.m8525i0(m8497O4);
                    }
                    c5155q4.m8536q(false);
                    AbstractC9778V1.m15941c("All", z9, (InterfaceC5040a) m8497O4, null, 0, c5155q4, 6, 24);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C9733Q0(C9181U7 c9181u7, String str) {
        this.f41122m = 2;
        this.f41124o = c9181u7;
        this.f41123n = str;
    }
}
