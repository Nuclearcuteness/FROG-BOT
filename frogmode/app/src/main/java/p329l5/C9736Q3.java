package p329l5;

import java.util.ArrayList;
import p017C.C0404d;
import p041E6.C0900B;
import p041E6.C0911j;
import p125O4.C3356a2;
import p125O4.C3384g0;
import p125O4.C3389h0;
import p150R4.C3979y1;
import p159S4.C4155i0;
import p175U4.C4797v;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.C5394r1;
import p193W4.C5399s2;
import p195W6.AbstractC5445l;
import p248c5.AbstractC6537b;
import p261e0.AbstractC6929b;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9256c8;

/* renamed from: l5.Q3 */
/* loaded from: classes3.dex */
public final class C9736Q3 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f41134n;

    /* renamed from: o */
    public final /* synthetic */ ArrayList f41135o;

    /* renamed from: p */
    public final /* synthetic */ C9181U7 f41136p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f41137q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9736Q3(ArrayList arrayList, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, int i8) {
        super(4);
        this.f41134n = i8;
        this.f41135o = arrayList;
        this.f41136p = c9181u7;
        this.f41137q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        InterfaceC5040a interfaceC5040a;
        int i9;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f41137q;
        Object obj5 = C5145l.f20694a;
        ArrayList arrayList = this.f41135o;
        switch (this.f41134n) {
            case 0:
                Object obj6 = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i8 = (c5155q.m8520g(obj6) ? 4 : 2) | intValue2;
                } else {
                    i8 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) != 146 || !c5155q.m8487E()) {
                    C0911j c0911j = (C0911j) arrayList.get(intValue);
                    c5155q.m8506Y(-1541755058);
                    C3356a2 c3356a2 = (C3356a2) c0911j.f3268m;
                    C9936m2 c9936m2 = (C9936m2) c0911j.f3269n;
                    C3389h0 m5990b = c3356a2.m5990b();
                    c5155q.m8506Y(-881015562);
                    boolean m5994f = c3356a2.m5994f();
                    C9181U7 c9181u7 = this.f41136p;
                    if (m5994f) {
                        c5155q.m8506Y(-1633490746);
                        boolean m8520g = c5155q.m8520g(c9181u7) | c5155q.m8524i(c3356a2);
                        Object m8497O = c5155q.m8497O();
                        if (m8520g || m8497O == obj5) {
                            m8497O = new C4155i0(c9181u7, 18, c3356a2);
                            c5155q.m8525i0(m8497O);
                        }
                        interfaceC5040a = (InterfaceC5040a) m8497O;
                        c5155q.m8536q(false);
                    } else {
                        interfaceC5040a = null;
                    }
                    InterfaceC5040a interfaceC5040a2 = interfaceC5040a;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1633490746);
                    boolean m8524i = c5155q.m8524i(c3356a2);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8524i || m8497O2 == obj5) {
                        m8497O2 = new C4797v(c3356a2, interfaceC5122Z, 2);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    C3384g0 c3384g0 = C3389h0.Companion;
                    AbstractC6537b.m11500e(c9181u7, m5990b, c9936m2, interfaceC5040a2, c3356a2, (InterfaceC5040a) m8497O2, c5155q, 32832, 0);
                    c5155q.m8536q(false);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            default:
                C0404d c0404d = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i9 = (c5155q2.m8520g(c0404d) ? 4 : 2) | intValue4;
                } else {
                    i9 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i9 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i9 & 147) != 146 || !c5155q2.m8487E()) {
                    C5399s2 c5399s2 = (C5399s2) arrayList.get(intValue3);
                    c5155q2.m8506Y(1493928897);
                    C9256c8 c9256c8 = C9256c8.f39014a;
                    C9132P2 m15397d = C9256c8.m15397d(c5399s2.f21973a, 1);
                    String str = c5399s2.f21975c.f22017a;
                    c5155q2.m8506Y(-1746271574);
                    C9181U7 c9181u72 = this.f41136p;
                    boolean m8520g2 = c5155q2.m8520g(c9181u72) | c5155q2.m8520g(m15397d) | c5155q2.m8524i(c5399s2);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8520g2 || m8497O3 == obj5) {
                        m8497O3 = new C5394r1(c9181u72, m15397d, c5399s2);
                        c5155q2.m8525i0(m8497O3);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9802X7.m16003p(m15397d, str, (InterfaceC5040a) m8497O3, null, null, AbstractC6929b.m12224b(811857409, new C3979y1(c5399s2, 23, interfaceC5122Z), c5155q2), c5155q2, 196608, 24);
                    c5155q2.m8536q(false);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
