package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p247c4.AbstractC6513v;
import p320k5.C9181U7;
import p442z0.AbstractC12295c;

/* renamed from: l5.N4 */
/* loaded from: classes3.dex */
public final class C9710N4 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f41024m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f41025n;

    /* renamed from: o */
    public final /* synthetic */ List f41026o;

    public /* synthetic */ C9710N4(List list, int i8, C9181U7 c9181u7) {
        this.f41024m = i8;
        this.f41025n = c9181u7;
        this.f41026o = list;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f41024m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C0253r0 m10190a = AbstractC6075a.m10190a(2, 20);
                    C0230g m577h = AbstractC0240l.m577h(12);
                    c5155q.m8506Y(-1633490746);
                    List list = this.f41026o;
                    boolean m8524i = c5155q.m8524i(list);
                    C9181U7 c9181u7 = this.f41025n;
                    boolean m8520g = m8524i | c5155q.m8520g(c9181u7);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C9794X(list, c9181u7, 2);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC12295c.m19527d(null, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24960, 235);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC6513v.m11412g(this.f41025n, this.f41026o, c5155q2, 0);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC9802X7.m15989b(this.f41025n, this.f41026o, c5155q3, 0);
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC9802X7.m15989b(this.f41025n, this.f41026o, c5155q4, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C9710N4(List list, C9181U7 c9181u7) {
        this.f41024m = 0;
        this.f41026o = list;
        this.f41025n = c9181u7;
    }
}
