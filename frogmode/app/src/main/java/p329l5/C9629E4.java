package p329l5;

import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.C5394r1;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p304j$.time.LocalDate;
import p304j$.time.format.DateTimeFormatter;
import p320k5.C9181U7;

/* renamed from: l5.E4 */
/* loaded from: classes3.dex */
public final class C9629E4 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f40607n = 1;

    /* renamed from: o */
    public final /* synthetic */ List f40608o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f40609p;

    /* renamed from: q */
    public final /* synthetic */ C9181U7 f40610q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9629E4(List list, InterfaceC5122Z interfaceC5122Z, C9181U7 c9181u7) {
        super(4);
        this.f40608o = list;
        this.f40609p = interfaceC5122Z;
        this.f40610q = c9181u7;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        int i9;
        C0900B c0900b = C0900B.f3255a;
        Object obj5 = C5145l.f20694a;
        C9181U7 c9181u7 = this.f40610q;
        InterfaceC5122Z interfaceC5122Z = this.f40609p;
        List list = this.f40608o;
        switch (this.f40607n) {
            case 0:
                C0404d c0404d = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i8 = (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2;
                } else {
                    i8 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) != 146 || !c5155q.m8487E()) {
                    int intValue3 = ((Number) list.get(intValue)).intValue();
                    c5155q.m8506Y(-1564387195);
                    List list2 = AbstractC9674J4.f40847a;
                    String format = ((LocalDate) interfaceC5122Z.getValue()).plusDays(intValue3).format(DateTimeFormatter.ofPattern("EEE d"));
                    AbstractC5444k.m9027g(format, "format(...)");
                    boolean z8 = intValue3 == c9181u7.f38633B.m8389f();
                    c5155q.m8506Y(-1633490746);
                    boolean m8520g = c5155q.m8520g(c9181u7) | c5155q.m8516e(intValue3);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == obj5) {
                        m8497O = new C9620D4(c9181u7, intValue3, 0);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC9778V1.m15941c(format, z8, (InterfaceC5040a) m8497O, null, 0, c5155q, 0, 24);
                    c5155q.m8536q(false);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                Object obj6 = (C0404d) obj;
                int intValue4 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue5 = ((Number) obj4).intValue();
                if ((intValue5 & 6) == 0) {
                    i9 = (c5155q2.m8520g(obj6) ? 4 : 2) | intValue5;
                } else {
                    i9 = intValue5;
                }
                if ((intValue5 & 48) == 0) {
                    i9 |= c5155q2.m8516e(intValue4) ? 32 : 16;
                }
                if ((i9 & 147) != 146 || !c5155q2.m8487E()) {
                    String str = (String) list.get(intValue4);
                    c5155q2.m8506Y(-758627539);
                    c5155q2.m8506Y(-1746271574);
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(str) | c5155q2.m8520g(c9181u7);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == obj5) {
                        m8497O2 = new C5394r1(str, c9181u7, interfaceC5122Z, 8);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9778V1.m15941c(str, false, (InterfaceC5040a) m8497O2, null, 0, c5155q2, 48, 24);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9629E4(List list, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z) {
        super(4);
        this.f40608o = list;
        this.f40610q = c9181u7;
        this.f40609p = interfaceC5122Z;
    }
}
