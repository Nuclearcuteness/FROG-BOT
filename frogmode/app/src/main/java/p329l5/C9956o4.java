package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.C0404d;
import p041E6.C0900B;
import p159S4.C4180q1;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: l5.o4 */
/* loaded from: classes3.dex */
public final class C9956o4 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f42582m;

    /* renamed from: n */
    public final /* synthetic */ List f42583n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f42584o;

    public /* synthetic */ C9956o4(int i8, C5130d0 c5130d0, List list) {
        this.f42582m = i8;
        this.f42583n = list;
        this.f42584o = c5130d0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f42582m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C0253r0 m10190a = AbstractC6075a.m10190a(2, 12);
                    C0230g m577h = AbstractC0240l.m577h(8);
                    c5155q.m8506Y(-1633490746);
                    List list = this.f42583n;
                    boolean m8524i = c5155q.m8524i(list);
                    C5130d0 c5130d0 = this.f42584o;
                    boolean m8520g = m8524i | c5155q.m8520g(c5130d0);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C4180q1(7, c5130d0, list);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC12295c.m19527d(null, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24960, 235);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C0253r0 m10190a2 = AbstractC6075a.m10190a(2, 20);
                    C0230g m577h2 = AbstractC0240l.m577h(8);
                    c5155q2.m8506Y(-1633490746);
                    List list2 = this.f42583n;
                    boolean m8524i2 = c5155q2.m8524i(list2);
                    C5130d0 c5130d02 = this.f42584o;
                    boolean m8520g2 = m8524i2 | c5155q2.m8520g(c5130d02);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C4180q1(8, c5130d02, list2);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC12295c.m19527d(null, null, m10190a2, false, m577h2, null, null, false, (InterfaceC5042c) m8497O2, c5155q2, 24960, 235);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
