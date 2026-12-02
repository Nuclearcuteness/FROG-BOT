package p175U4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p008B.C0183B;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3959u1;
import p162T.AbstractC4219B0;
import p162T.AbstractC4365h0;
import p162T.C4417r2;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9243b5;
import p329l5.AbstractC9778V1;

/* renamed from: U4.t */
/* loaded from: classes3.dex */
public final class C4795t implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f19012m;

    /* renamed from: n */
    public final /* synthetic */ int f19013n;

    /* renamed from: o */
    public final /* synthetic */ Object f19014o;

    /* renamed from: p */
    public final /* synthetic */ Object f19015p;

    public C4795t(int i8, C5130d0 c5130d0, List list) {
        this.f19012m = 3;
        this.f19015p = list;
        this.f19013n = i8;
        this.f19014o = c5130d0;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        switch (this.f19012m) {
            case 0:
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$items");
                if ((intValue2 & 48) == 0) {
                    intValue2 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                int i8 = intValue2;
                if ((i8 & 145) == 144 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    C4417r2 m6863e = m6858c.m6863e(AbstractC4219B0.m7373b(c5155q));
                    boolean z8 = this.f19013n == intValue;
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.m3266b(8), 0.0f, c5155q, 6, 4);
                    c5155q.m8506Y(-1633490746);
                    C5130d0 c5130d0 = (C5130d0) this.f19014o;
                    boolean m8520g = c5155q.m8520g(c5130d0) | ((i8 & 112) == 32);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C4793r(intValue, c5130d0, 0);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4365h0.m7478c(z8, (InterfaceC5040a) m8497O, AbstractC6929b.m12224b(-845058153, new C4794s((ArrayList) this.f19015p, intValue, 0), c5155q), m6856a, false, null, null, null, m6863e, null, null, c5155q, 384, 3824);
                }
                return C0900B.f3255a;
            case 1:
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue3 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue3 & 48) == 0) {
                    intValue3 |= c5155q2.m8522h(booleanValue) ? 32 : 16;
                }
                if ((intValue3 & 145) == 144 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4582z.m7611j("Servers", "Enabled servers", this.f19013n + " of " + ((List) this.f19014o).size() + " on", booleanValue ? (InterfaceC5040a) this.f19015p : null, null, null, c5155q2, 54, 48);
                }
                return C0900B.f3255a;
            case 2:
                int intValue4 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue5 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$items");
                if ((intValue5 & 48) == 0) {
                    intValue5 |= c5155q3.m8516e(intValue4) ? 32 : 16;
                }
                if ((intValue5 & 145) == 144 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    String valueOf = String.valueOf(intValue4 + 1);
                    boolean z9 = intValue4 == this.f19013n;
                    c5155q3.m8506Y(-1746271574);
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f19014o;
                    boolean m8520g2 = c5155q3.m8520g(interfaceC5042c) | ((intValue5 & 112) == 32);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C3959u1(intValue4, 1, interfaceC5042c, (InterfaceC5122Z) this.f19015p);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC9778V1.m15941c(valueOf, z9, (InterfaceC5040a) m8497O2, null, 0, c5155q3, 0, 24);
                }
                return C0900B.f3255a;
            default:
                int intValue6 = ((Number) obj2).intValue();
                C5155q c5155q4 = (C5155q) obj3;
                int intValue7 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$items");
                if ((intValue7 & 48) == 0) {
                    intValue7 |= c5155q4.m8516e(intValue6) ? 32 : 16;
                }
                if ((intValue7 & 145) == 144 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    List list = (List) ((List) this.f19015p).get(intValue6);
                    Iterator it = list.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i9 = ((C9243b5) it.next()).f38964a;
                    while (it.hasNext()) {
                        int i10 = ((C9243b5) it.next()).f38964a;
                        if (i9 > i10) {
                            i9 = i10;
                        }
                    }
                    Iterator it2 = list.iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i11 = ((C9243b5) it2.next()).f38964a;
                    while (it2.hasNext()) {
                        int i12 = ((C9243b5) it2.next()).f38964a;
                        if (i11 < i12) {
                            i11 = i12;
                        }
                    }
                    if (i9 == i11) {
                        str = String.valueOf(i9);
                    } else {
                        str = i9 + " – " + i11;
                    }
                    boolean z10 = intValue6 == this.f19013n;
                    c5155q4.m8506Y(-1633490746);
                    C5130d0 c5130d02 = (C5130d0) this.f19014o;
                    boolean m8520g3 = c5155q4.m8520g(c5130d02) | ((intValue7 & 112) == 32);
                    Object m8497O3 = c5155q4.m8497O();
                    if (m8520g3 || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C4793r(intValue6, c5130d02, 4);
                        c5155q4.m8525i0(m8497O3);
                    }
                    c5155q4.m8536q(false);
                    AbstractC9778V1.m15941c(str, z10, (InterfaceC5040a) m8497O3, null, 0, c5155q4, 0, 24);
                }
                return C0900B.f3255a;
        }
    }

    public /* synthetic */ C4795t(Object obj, int i8, Object obj2, int i9) {
        this.f19012m = i9;
        this.f19013n = i8;
        this.f19014o = obj;
        this.f19015p = obj2;
    }
}
