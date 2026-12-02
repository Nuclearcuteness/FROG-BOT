package p329l5;

import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p320k5.C9181U7;

/* renamed from: l5.R0 */
/* loaded from: classes3.dex */
public final class C9741R0 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f41177n;

    /* renamed from: o */
    public final /* synthetic */ List f41178o;

    /* renamed from: p */
    public final /* synthetic */ String f41179p;

    /* renamed from: q */
    public final /* synthetic */ C9181U7 f41180q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9741R0(List list, String str, C9181U7 c9181u7, int i8) {
        super(4);
        this.f41177n = i8;
        this.f41178o = list;
        this.f41179p = str;
        this.f41180q = c9181u7;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        int i9;
        switch (this.f41177n) {
            case 0:
                Object obj5 = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i8 = (c5155q.m8520g(obj5) ? 4 : 2) | intValue2;
                } else {
                    i8 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    String str = (String) this.f41178o.get(intValue);
                    c5155q.m8506Y(138740948);
                    boolean m9023c = AbstractC5444k.m9023c(this.f41179p, str);
                    c5155q.m8506Y(-1633490746);
                    C9181U7 c9181u7 = this.f41180q;
                    boolean m8520g = c5155q.m8520g(c9181u7) | c5155q.m8520g(str);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C9625E0(2, str, c9181u7);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC9778V1.m15941c(str, m9023c, (InterfaceC5040a) m8497O, null, 0, c5155q, 0, 24);
                    c5155q.m8536q(false);
                }
                break;
            default:
                Object obj6 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i9 = (c5155q2.m8520g(obj6) ? 4 : 2) | intValue4;
                } else {
                    i9 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i9 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i9 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String str2 = (String) this.f41178o.get(intValue3);
                    c5155q2.m8506Y(349394937);
                    boolean m9023c2 = AbstractC5444k.m9023c(this.f41179p, str2);
                    c5155q2.m8506Y(-1633490746);
                    C9181U7 c9181u72 = this.f41180q;
                    boolean m8520g2 = c5155q2.m8520g(c9181u72) | c5155q2.m8520g(str2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C9625E0(6, str2, c9181u72);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9778V1.m15941c(str2, m9023c2, (InterfaceC5040a) m8497O2, null, 0, c5155q2, 0, 24);
                    c5155q2.m8536q(false);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
