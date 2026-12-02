package p184V4;

import java.util.List;
import java.util.Set;
import p008B.C0183B;
import p008B.InterfaceC0251q0;
import p008B.InterfaceC0262w;
import p017C.C0396I;
import p041E6.C0900B;
import p078J.C1799C0;
import p133P4.C3531v;
import p175U4.C4770F;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p300i5.AbstractC7937O3;
import p300i5.C7946P3;
import p300i5.C8001V5;
import p359p0.C10505M;

/* renamed from: V4.p0 */
/* loaded from: classes3.dex */
public final class C5005p0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f20229m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f20230n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f20231o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f20232p;

    /* renamed from: q */
    public final /* synthetic */ Object f20233q;

    /* renamed from: r */
    public final /* synthetic */ Object f20234r;

    /* renamed from: s */
    public final /* synthetic */ Object f20235s;

    /* renamed from: t */
    public final /* synthetic */ Object f20236t;

    /* renamed from: u */
    public final /* synthetic */ Object f20237u;

    /* renamed from: v */
    public final /* synthetic */ Object f20238v;

    /* renamed from: w */
    public final /* synthetic */ Object f20239w;

    /* renamed from: x */
    public final /* synthetic */ Object f20240x;

    /* renamed from: y */
    public final /* synthetic */ Object f20241y;

    /* renamed from: z */
    public final /* synthetic */ Object f20242z;

    public C5005p0(C3531v c3531v, C4977g c4977g, InterfaceC5122Z interfaceC5122Z, C4954X0 c4954x0, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C0396I c0396i, InterfaceC0251q0 interfaceC0251q0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5) {
        this.f20233q = c3531v;
        this.f20234r = c4977g;
        this.f20235s = interfaceC5122Z;
        this.f20240x = c4954x0;
        this.f20230n = interfaceC5042c;
        this.f20231o = interfaceC5042c2;
        this.f20232p = interfaceC5042c3;
        this.f20241y = c0396i;
        this.f20242z = interfaceC0251q0;
        this.f20236t = interfaceC5122Z2;
        this.f20237u = interfaceC5122Z3;
        this.f20238v = interfaceC5122Z4;
        this.f20239w = interfaceC5122Z5;
    }

    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C0900B c0900b = C0900B.f3255a;
        Object obj4 = this.f20240x;
        Object obj5 = this.f20239w;
        Object obj6 = this.f20238v;
        Object obj7 = this.f20237u;
        Object obj8 = this.f20236t;
        Object obj9 = this.f20235s;
        Object obj10 = this.f20234r;
        Object obj11 = this.f20242z;
        Object obj12 = this.f20241y;
        switch (this.f20229m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$PullRefreshContainer");
                if ((intValue & 17) != 16 || !c5155q.m8487E()) {
                    C4974f c4974f = (C4974f) ((C3531v) this.f20233q).f12820a;
                    C10505M c10505m = AbstractC4912E0.f19679a;
                    C4956Y0 c4956y0 = (C4956Y0) ((InterfaceC5122Z) obj8).getValue();
                    c5155q.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj9;
                    boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                    Object m8497O = c5155q.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8520g || m8497O == c5112u) {
                        m8497O = new C4770F(5, interfaceC5122Z);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    C4954X0 c4954x0 = (C4954X0) obj4;
                    boolean m8524i = c5155q.m8524i(c4954x0);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8524i || m8497O2 == c5112u) {
                        m8497O2 = new C1799C0(1, c4954x0, C4954X0.class, "loadMore", "loadMore(Lcom/anilili/ui/home/HomeSection;)V", 0, 25);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    AbstractC4912E0.m8172i(c4974f, c4956y0, (C4977g) obj10, interfaceC5040a, (InterfaceC5042c) ((AbstractC5442i) m8497O2), (Set) ((InterfaceC5122Z) obj7).getValue(), (Set) ((InterfaceC5122Z) obj6).getValue(), (List) ((InterfaceC5122Z) obj5).getValue(), this.f20230n, this.f20231o, this.f20232p, (C0396I) obj12, null, (InterfaceC0251q0) obj11, c5155q, 0);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C0183B c0183b = (C0183B) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c0183b, "$this$PlayerOptionsSheet");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c5155q2.m8520g(c0183b) ? 4 : 2;
                }
                if ((intValue2 & 19) != 18 || !c5155q2.m8487E()) {
                    AbstractC7937O3.m13551a(c0183b, this.f20233q, (C7946P3) obj10, (String) obj9, (InterfaceC5040a) obj8, (Long) obj7, this.f20230n, (Boolean) obj6, this.f20231o, (InterfaceC5040a) obj5, (InterfaceC5040a) obj4, (C8001V5) obj12, (InterfaceC5040a) obj11, this.f20232p, c5155q2, intValue2 & 14);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }

    public C5005p0(List list, C7946P3 c7946p3, String str, InterfaceC5040a interfaceC5040a, Long l8, InterfaceC5042c interfaceC5042c, Boolean bool, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, C8001V5 c8001v5, InterfaceC5040a interfaceC5040a4, InterfaceC5042c interfaceC5042c3) {
        this.f20233q = list;
        this.f20234r = c7946p3;
        this.f20235s = str;
        this.f20236t = interfaceC5040a;
        this.f20237u = l8;
        this.f20230n = interfaceC5042c;
        this.f20238v = bool;
        this.f20231o = interfaceC5042c2;
        this.f20239w = interfaceC5040a2;
        this.f20240x = interfaceC5040a3;
        this.f20241y = c8001v5;
        this.f20242z = interfaceC5040a4;
        this.f20232p = interfaceC5042c3;
    }
}
