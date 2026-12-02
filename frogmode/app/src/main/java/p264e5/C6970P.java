package p264e5;

import com.anilili.data.model.DiscoverFilters;
import java.util.List;
import p008B.C0183B;
import p041E6.C0900B;
import p150R4.AbstractC3780G1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p241b7.C6433e;

/* renamed from: e5.P */
/* loaded from: classes3.dex */
public final class C6970P implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ DiscoverFilters f27970m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f27971n;

    /* renamed from: o */
    public final /* synthetic */ List f27972o;

    /* renamed from: p */
    public final /* synthetic */ int f27973p;

    /* renamed from: q */
    public final /* synthetic */ C7010p f27974q;

    public C6970P(DiscoverFilters discoverFilters, C6961I0 c6961i0, List list, int i8, C7010p c7010p) {
        this.f27970m = discoverFilters;
        this.f27971n = c6961i0;
        this.f27972o = list;
        this.f27973p = i8;
        this.f27974q = c7010p;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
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
            DiscoverFilters discoverFilters = this.f27970m;
            boolean z8 = discoverFilters.getYear() == null && discoverFilters.getYearFrom() == null && discoverFilters.getYearTo() == null;
            c5155q.m8506Y(-1633490746);
            int i8 = intValue & 112;
            boolean z9 = i8 == 32;
            C6961I0 c6961i0 = this.f27971n;
            boolean m8524i = z9 | c5155q.m8524i(c6961i0);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i || m8497O == c5112u) {
                m8497O = new C6967M(interfaceC5040a, c6961i0, 0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC3780G1.m6992H(6, (InterfaceC5040a) m8497O, c5155q, "Any year", z8);
            AbstractC3780G1.m6993I("Decades", c5155q, 6);
            c5155q.m8506Y(-1547895336);
            for (C7010p c7010p : this.f27972o) {
                String str = c7010p.f28247a;
                boolean equals = c7010p.equals(this.f27974q);
                c5155q.m8506Y(-1746271574);
                boolean m8524i2 = (i8 == 32) | c5155q.m8524i(c6961i0) | c5155q.m8520g(c7010p);
                Object m8497O2 = c5155q.m8497O();
                if (m8524i2 || m8497O2 == c5112u) {
                    m8497O2 = new C6968N(interfaceC5040a, c6961i0, c7010p, 0);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O2, c5155q, str, equals);
            }
            c5155q.m8536q(false);
            AbstractC3780G1.m6993I("Years", c5155q, 6);
            int i9 = this.f27973p + 1;
            C6433e c6433e = new C6433e(i9, AbstractC5779a.m9606z(i9, 1960, -1), -1);
            while (c6433e.f25940o) {
                int mo2221a = c6433e.mo2221a();
                String valueOf = String.valueOf(mo2221a);
                Integer year = discoverFilters.getYear();
                boolean z10 = year != null && year.intValue() == mo2221a;
                c5155q.m8506Y(-1746271574);
                boolean m8524i3 = (i8 == 32) | c5155q.m8524i(c6961i0) | c5155q.m8516e(mo2221a);
                Object m8497O3 = c5155q.m8497O();
                if (m8524i3 || m8497O3 == c5112u) {
                    m8497O3 = new C6969O(interfaceC5040a, c6961i0, mo2221a, 0);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O3, c5155q, valueOf, z10);
            }
        }
        return C0900B.f3255a;
    }
}
