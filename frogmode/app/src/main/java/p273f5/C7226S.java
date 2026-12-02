package p273f5;

import java.util.Iterator;
import java.util.Set;
import p008B.C0183B;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p100L4.EnumC2795B;
import p100L4.EnumC2884d2;
import p133P4.C3510a;
import p159S4.C4165l1;
import p167T4.AbstractC4537L;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p264e5.C7005m0;

/* renamed from: f5.S */
/* loaded from: classes3.dex */
public final class C7226S implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f29358m;

    /* renamed from: n */
    public final /* synthetic */ Set f29359n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f29360o;

    public /* synthetic */ C7226S(Set set, InterfaceC5042c interfaceC5042c, int i8) {
        this.f29358m = i8;
        this.f29359n = set;
        this.f29360o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        switch (this.f29358m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4537L.m7584b(0, 2, c5155q, null, "Applies to every poster in the app — Home, Search, Browse, My library and Continue Watching. The artwork itself always stays.");
                    Iterator it = EnumC2795B.f9868y.iterator();
                    while (it.hasNext()) {
                        EnumC2795B enumC2795B = (EnumC2795B) it.next();
                        String str = enumC2795B.f9870n;
                        Set set = this.f29359n;
                        boolean z9 = !set.contains(enumC2795B);
                        boolean z10 = enumC2795B == AbstractC1147p.m2299K0(EnumC2795B.f9868y);
                        c5155q.m8506Y(-1746271574);
                        InterfaceC5042c interfaceC5042c = this.f29360o;
                        boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(set) | c5155q.m8516e(enumC2795B.ordinal());
                        Object m8497O = c5155q.m8497O();
                        if (m8520g || m8497O == C5145l.f20694a) {
                            m8497O = new C3510a(interfaceC5042c, (Object) set, (Enum) enumC2795B, 29);
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        AbstractC4537L.m7587e(str, z9, (InterfaceC5042c) m8497O, null, enumC2795B.f9871o, null, false, z10, c5155q, 0, 104);
                    }
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(1849434622);
                    Object m8497O2 = c5155q2.m8497O();
                    Object obj4 = C5145l.f20694a;
                    if (m8497O2 == obj4) {
                        m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                        c5155q2.m8525i0(m8497O2);
                    }
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
                    c5155q2.m8536q(false);
                    AbstractC4537L.m7584b(0, 2, c5155q2, null, "Only selected languages appear as server tags and filter choices. Select all languages to keep every language a server reports.");
                    Set set2 = this.f29359n;
                    boolean isEmpty = set2.isEmpty();
                    boolean z11 = !((Boolean) interfaceC5122Z.getValue()).booleanValue() && set2.isEmpty();
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = this.f29360o;
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5042c2);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8520g2 || m8497O3 == obj4) {
                        m8497O3 = new C4165l1(1, interfaceC5042c2, interfaceC5122Z);
                        c5155q2.m8525i0(m8497O3);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4537L.m7583a("All languages", isEmpty, (InterfaceC5040a) m8497O3, null, "Show every language discovered for this episode", null, false, z11, null, c5155q2, 24582, 744);
                    Iterator it2 = EnumC2884d2.f10364r.iterator();
                    while (it2.hasNext()) {
                        EnumC2884d2 enumC2884d2 = (EnumC2884d2) it2.next();
                        boolean contains = set2.contains(enumC2884d2);
                        String str2 = enumC2884d2.f10366n;
                        boolean z12 = !((Boolean) interfaceC5122Z.getValue()).booleanValue() && AbstractC1147p.m2300L0(set2) == enumC2884d2;
                        c5155q2.m8506Y(-1224400529);
                        InterfaceC5042c interfaceC5042c3 = this.f29360o;
                        boolean m8520g3 = c5155q2.m8520g(interfaceC5042c3) | c5155q2.m8522h(contains) | c5155q2.m8524i(set2) | c5155q2.m8516e(enumC2884d2.ordinal());
                        Object m8497O4 = c5155q2.m8497O();
                        if (m8520g3 || m8497O4 == obj4) {
                            z8 = contains;
                            Object c7005m0 = new C7005m0(interfaceC5042c3, z8, set2, enumC2884d2, interfaceC5122Z);
                            c5155q2.m8525i0(c7005m0);
                            m8497O4 = c7005m0;
                        } else {
                            z8 = contains;
                        }
                        c5155q2.m8536q(false);
                        AbstractC4537L.m7583a(str2, z8, (InterfaceC5040a) m8497O4, null, null, enumC2884d2.f10367o, false, z12, null, c5155q2, 0, 728);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
