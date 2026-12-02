package p228a5;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p100L4.C2880c2;
import p141Q4.C3679c;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p273f5.AbstractC7277l1;
import p273f5.C7270j0;
import p295i0.C7735n;

/* renamed from: a5.q0 */
/* loaded from: classes3.dex */
public final class C6005q0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f23858m;

    /* renamed from: n */
    public final /* synthetic */ C3679c f23859n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f23860o;

    public /* synthetic */ C6005q0(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f23858m = i8;
        this.f23859n = c3679c;
        this.f23860o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5112U c5112u = C5145l.f20694a;
        C0900B c0900b = C0900B.f3255a;
        C3679c c3679c = this.f23859n;
        InterfaceC5122Z interfaceC5122Z = this.f23860o;
        switch (this.f23858m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) != 16 || !c5155q.m8487E()) {
                    String str = c3679c.m6847i() ? "Hold Select on a title to remove it or move it on your anime list" : "Long-press a title to remove it or move it on your anime list";
                    List list = AbstractC5927D0.f23408a;
                    Boolean bool = (Boolean) interfaceC5122Z.getValue();
                    bool.booleanValue();
                    c5155q.m8506Y(5004770);
                    boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == c5112u) {
                        m8497O = new C5959U(16, interfaceC5122Z);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC5927D0.m9835y("Continue Watching", str, bool, (InterfaceC5040a) m8497O, null, c5155q, 6, 16);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) != 16 || !c5155q2.m8487E()) {
                    String str2 = c3679c.m6847i() ? "Stop the top menu fading out while you browse" : "Stop the top bar and bottom menu tucking away as you scroll";
                    List list2 = AbstractC7277l1.f29576a;
                    boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    c5155q2.m8506Y(5004770);
                    boolean m8524i = c5155q2.m8524i(c2880c2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8524i || m8497O2 == c5112u) {
                        C7270j0 c7270j0 = new C7270j0(1, c2880c2, C2880c2.class, "setStaticAppChrome", "setStaticAppChrome(Z)V", 0, 13);
                        c5155q2.m8525i0(c7270j0);
                        m8497O2 = c7270j0;
                    }
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7599e("Keep the bars on screen", booleanValue, (InterfaceC5042c) ((AbstractC5442i) m8497O2), null, str2, false, c5155q2, 6, 40);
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
                    AbstractC4237E3.m7395b(AbstractC5147m.m8443n("No episode matches “", (String) interfaceC5122Z.getValue(), "”."), AbstractC6075a.m10198i(C7735n.f31624m, c3679c.m6840b(), 12), ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q3, 0, 0, 65528);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
