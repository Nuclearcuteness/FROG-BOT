package p264e5;

import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.WatchedFilter;
import java.util.Iterator;
import p008B.AbstractC0203L;
import p008B.C0183B;
import p041E6.C0900B;
import p091K4.C2492k2;
import p150R4.AbstractC3780G1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: e5.S */
/* loaded from: classes3.dex */
public final class C6972S implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f27978m;

    /* renamed from: n */
    public final /* synthetic */ DiscoverFilters f27979n;

    /* renamed from: o */
    public final /* synthetic */ C6961I0 f27980o;

    public /* synthetic */ C6972S(DiscoverFilters discoverFilters, C6961I0 c6961i0, int i8) {
        this.f27978m = i8;
        this.f27979n = discoverFilters;
        this.f27980o = c6961i0;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f27978m) {
            case 0:
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj2;
                C5155q c5155q = (C5155q) obj3;
                int intValue = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$FilterMenuRow");
                AbstractC5444k.m9028h(interfaceC5040a, "dismiss");
                if ((intValue & 48) == 0) {
                    intValue |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
                }
                if ((intValue & 145) == 144 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    DiscoverFilters discoverFilters = this.f27979n;
                    boolean z8 = discoverFilters.getMinimumScore() == null;
                    c5155q.m8506Y(-1633490746);
                    int i8 = intValue & 112;
                    boolean z9 = i8 == 32;
                    C6961I0 c6961i0 = this.f27980o;
                    boolean m8524i = z9 | c5155q.m8524i(c6961i0);
                    Object m8497O = c5155q.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8524i || m8497O == c5112u) {
                        m8497O = new C6967M(interfaceC5040a, c6961i0, 2);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC3780G1.m6992H(6, (InterfaceC5040a) m8497O, c5155q, "Any", z8);
                    Iterator it = C6961I0.f27905U.iterator();
                    while (it.hasNext()) {
                        int intValue2 = ((Number) it.next()).intValue();
                        String m511l = AbstractC0203L.m511l(intValue2, "%+");
                        Integer minimumScore = discoverFilters.getMinimumScore();
                        boolean z10 = minimumScore != null && minimumScore.intValue() == intValue2;
                        c5155q.m8506Y(-1746271574);
                        boolean m8524i2 = (i8 == 32) | c5155q.m8524i(c6961i0) | c5155q.m8516e(intValue2);
                        Object m8497O2 = c5155q.m8497O();
                        if (m8524i2 || m8497O2 == c5112u) {
                            m8497O2 = new C6969O(interfaceC5040a, c6961i0, intValue2, 1);
                            c5155q.m8525i0(m8497O2);
                        }
                        c5155q.m8536q(false);
                        AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O2, c5155q, m511l, z10);
                    }
                }
                break;
            default:
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj2;
                C5155q c5155q2 = (C5155q) obj3;
                int intValue3 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$FilterMenuRow");
                AbstractC5444k.m9028h(interfaceC5040a2, "dismiss");
                if ((intValue3 & 48) == 0) {
                    intValue3 |= c5155q2.m8524i(interfaceC5040a2) ? 32 : 16;
                }
                if ((intValue3 & 145) == 144 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    for (WatchedFilter watchedFilter : WatchedFilter.getEntries()) {
                        String label = watchedFilter.getLabel();
                        boolean z11 = watchedFilter == this.f27979n.getHideWatched();
                        c5155q2.m8506Y(-1746271574);
                        boolean z12 = (intValue3 & 112) == 32;
                        C6961I0 c6961i02 = this.f27980o;
                        boolean m8524i3 = z12 | c5155q2.m8524i(c6961i02) | c5155q2.m8516e(watchedFilter.ordinal());
                        Object m8497O3 = c5155q2.m8497O();
                        if (m8524i3 || m8497O3 == C5145l.f20694a) {
                            m8497O3 = new C2492k2(interfaceC5040a2, c6961i02, watchedFilter, 21);
                            c5155q2.m8525i0(m8497O3);
                        }
                        c5155q2.m8536q(false);
                        AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O3, c5155q2, label, z11);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
