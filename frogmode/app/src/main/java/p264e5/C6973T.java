package p264e5;

import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.focus.C6094b;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.DiscoverOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0209Q;
import p008B.AbstractC0240l;
import p008B.C0183B;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p069I.AbstractC1523g;
import p070I0.InterfaceC1599e1;
import p078J.C1856f0;
import p078J.C1858g0;
import p129P.AbstractC3487a;
import p141Q4.AbstractC3673N;
import p141Q4.C3679c;
import p150R4.C3819Q0;
import p150R4.C3964v1;
import p150R4.C3979y1;
import p159S4.C4079I;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4288P1;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.C5271I;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p239b5.C6371W;
import p241b7.C6433e;
import p241b7.C6434f;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.InterfaceC10248g;

/* renamed from: e5.T */
/* loaded from: classes3.dex */
public final class C6973T implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ C6961I0 f27981m;

    /* renamed from: n */
    public final /* synthetic */ DiscoverFilters f27982n;

    /* renamed from: o */
    public final /* synthetic */ List f27983o;

    /* renamed from: p */
    public final /* synthetic */ C3679c f27984p;

    /* renamed from: q */
    public final /* synthetic */ DiscoverOptions f27985q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC10248g f27986r;

    /* renamed from: s */
    public final /* synthetic */ List f27987s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC1599e1 f27988t;

    /* renamed from: u */
    public final /* synthetic */ int f27989u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f27990v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f27991w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f27992x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f27993y;

    public C6973T(C6961I0 c6961i0, DiscoverFilters discoverFilters, List list, C3679c c3679c, DiscoverOptions discoverOptions, InterfaceC10248g interfaceC10248g, List list2, InterfaceC1599e1 interfaceC1599e1, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4) {
        this.f27981m = c6961i0;
        this.f27982n = discoverFilters;
        this.f27983o = list;
        this.f27984p = c3679c;
        this.f27985q = discoverOptions;
        this.f27986r = interfaceC10248g;
        this.f27987s = list2;
        this.f27988t = interfaceC1599e1;
        this.f27989u = i8;
        this.f27990v = interfaceC5122Z;
        this.f27991w = interfaceC5122Z2;
        this.f27992x = interfaceC5122Z3;
        this.f27993y = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5;
        String m511l;
        Object obj6;
        String str;
        Object obj7;
        String str2;
        boolean z8;
        InterfaceC5122Z interfaceC5122Z;
        int i8;
        C5155q c5155q;
        boolean z9;
        boolean z10;
        Object obj8;
        C6961I0 c6961i0;
        DiscoverFilters discoverFilters;
        Object c5271i;
        InterfaceC5042c interfaceC5042c;
        C5155q c5155q2;
        String studioName;
        int i9 = 4;
        EnumC7008o enumC7008o = (EnumC7008o) obj2;
        C5155q c5155q3 = (C5155q) obj3;
        int intValue = ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "<this>");
        AbstractC5444k.m9028h(enumC7008o, "tab");
        if ((intValue & 48) == 0) {
            intValue |= c5155q3.m8516e(enumC7008o.ordinal()) ? 32 : 16;
        }
        if ((intValue & 145) == 144 && c5155q3.m8487E()) {
            c5155q3.m8500S();
        } else {
            int ordinal = enumC7008o.ordinal();
            C5112U c5112u = C5145l.f20694a;
            C6961I0 c6961i02 = this.f27981m;
            DiscoverFilters discoverFilters2 = this.f27982n;
            boolean z11 = c6961i02.f27922b;
            if (ordinal == 0) {
                c5155q3.m8506Y(-1402130858);
                List list = z11 ? C6961I0.f27899O : C6961I0.f27901Q;
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj5 = null;
                        break;
                    }
                    obj5 = it.next();
                    if (((C6982b) obj5).f28045a.equals(discoverFilters2.getSort())) {
                        break;
                    }
                }
                C6982b c6982b = (C6982b) obj5;
                AbstractC7027x0.m12293d("Sort by", c6982b != null ? c6982b.f28046b : "Trending", AbstractC6929b.m12224b(352865001, new C3819Q0(list, discoverFilters2, c6961i02, i9), c5155q3), c5155q3, 390);
                c5155q3.m8506Y(-322311855);
                String str3 = "Any";
                if (!z11) {
                    List list2 = C6961I0.f27904T;
                    String format = discoverFilters2.getFormat();
                    c5155q3.m8506Y(5004770);
                    boolean m8524i = c5155q3.m8524i(c6961i02);
                    Object m8497O = c5155q3.m8497O();
                    if (m8524i || m8497O == c5112u) {
                        C5271I c5271i2 = new C5271I(1, c6961i02, C6961I0.class, "setFormat", "setFormat(Ljava/lang/String;)V", 0, 24);
                        c5155q3.m8525i0(c5271i2);
                        m8497O = c5271i2;
                    }
                    c5155q3.m8536q(false);
                    AbstractC7027x0.m12291b(6, (InterfaceC5042c) ((AbstractC5442i) m8497O), c5155q3, "Format", format, list2);
                    Iterator it2 = C6961I0.f27908X.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj6 = null;
                            break;
                        }
                        obj6 = it2.next();
                        C7010p c7010p = (C7010p) obj6;
                        if (AbstractC5444k.m9023c(c7010p.f28248b, discoverFilters2.getEpisodesMin())) {
                            if (AbstractC5444k.m9023c(c7010p.f28249c, discoverFilters2.getEpisodesMax())) {
                                break;
                            }
                        }
                    }
                    C7010p c7010p2 = (C7010p) obj6;
                    if (c7010p2 == null || (str = c7010p2.f28247a) == null) {
                        str = "Any";
                    }
                    AbstractC7027x0.m12293d("Episodes", str, AbstractC6929b.m12224b(12532804, new C3819Q0(discoverFilters2, c6961i02, c7010p2, 5), c5155q3), c5155q3, 390);
                }
                c5155q3.m8536q(false);
                List list3 = C6961I0.f27903S;
                String status = discoverFilters2.getStatus();
                c5155q3.m8506Y(5004770);
                boolean m8524i2 = c5155q3.m8524i(c6961i02);
                Object m8497O2 = c5155q3.m8497O();
                if (m8524i2 || m8497O2 == c5112u) {
                    C5271I c5271i3 = new C5271I(1, c6961i02, C6961I0.class, "setStatus", "setStatus(Ljava/lang/String;)V", 0, 25);
                    c5155q3.m8525i0(c5271i3);
                    m8497O2 = c5271i3;
                }
                c5155q3.m8536q(false);
                AbstractC7027x0.m12291b(6, (InterfaceC5042c) ((AbstractC5442i) m8497O2), c5155q3, "Status", status, list3);
                Integer minimumScore = discoverFilters2.getMinimumScore();
                if (minimumScore != null && (m511l = AbstractC0203L.m511l(minimumScore.intValue(), "%+")) != null) {
                    str3 = m511l;
                }
                AbstractC7027x0.m12293d("Minimum rating", str3, AbstractC6929b.m12224b(1916348448, new C6972S(discoverFilters2, c6961i02, 0), c5155q3), c5155q3, 390);
                c5155q3.m8506Y(-322253303);
                C5155q c5155q4 = c5155q3;
                if (!z11) {
                    boolean dubbedOnly = discoverFilters2.getDubbedOnly();
                    c5155q3.m8506Y(5004770);
                    boolean m8524i3 = c5155q3.m8524i(c6961i02);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8524i3 || m8497O3 == c5112u) {
                        C5271I c5271i4 = new C5271I(1, c6961i02, C6961I0.class, "setDubbedOnly", "setDubbedOnly(Z)V", 0, 26);
                        c5155q3.m8525i0(c5271i4);
                        m8497O3 = c5271i4;
                    }
                    c5155q3.m8536q(false);
                    AbstractC4554b0.m7599e("Dubbed only", dubbedOnly, (InterfaceC5042c) ((AbstractC5442i) m8497O3), null, "Titles a dub has been found for — the DUB badge's list, not exhaustive", false, c5155q3, 24582, 40);
                    c5155q4 = c5155q3;
                }
                c5155q4.m8536q(false);
                if (!z11) {
                    AbstractC7027x0.m12293d("Already watched", discoverFilters2.getHideWatched().getLabel(), AbstractC6929b.m12224b(1284392188, new C6972S(discoverFilters2, c6961i02, 1), c5155q4), c5155q4, 390);
                }
                c5155q4.m8536q(false);
            } else if (ordinal != 1) {
                DiscoverOptions discoverOptions = this.f27985q;
                if (ordinal != 2) {
                    C7735n c7735n = C7735n.f31624m;
                    C3679c c3679c = this.f27984p;
                    InterfaceC5122Z interfaceC5122Z2 = this.f27991w;
                    final InterfaceC10248g interfaceC10248g = this.f27986r;
                    if (ordinal == 3) {
                        c5155q3.m8506Y(-1396422611);
                        boolean m6847i = c3679c.m6847i();
                        InterfaceC5122Z interfaceC5122Z3 = this.f27990v;
                        if (m6847i) {
                            c5155q3.m8506Y(-1396438266);
                            String str4 = (String) interfaceC5122Z3.getValue();
                            c5155q3.m8506Y(5004770);
                            Object m8497O4 = c5155q3.m8497O();
                            Object obj9 = m8497O4;
                            if (m8497O4 == c5112u) {
                                C6371W c6371w = new C6371W(5, interfaceC5122Z3);
                                c5155q3.m8525i0(c6371w);
                                obj9 = c6371w;
                            }
                            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj9;
                            c5155q3.m8536q(false);
                            String m513n = AbstractC0203L.m513n("Search all ", discoverOptions.getTags().size(), " AniList tags");
                            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                            c5155q3.m8506Y(5004770);
                            boolean m8524i4 = c5155q3.m8524i(interfaceC10248g);
                            Object m8497O5 = c5155q3.m8497O();
                            if (m8524i4 || m8497O5 == c5112u) {
                                z10 = false;
                                final boolean z12 = false ? 1 : 0;
                                InterfaceC5040a interfaceC5040a = new InterfaceC5040a() { // from class: e5.J
                                    @Override // p186V6.InterfaceC5040a
                                    /* renamed from: a */
                                    public final Object mo15a() {
                                        switch (z12) {
                                            case 0:
                                                ((C6094b) interfaceC10248g).m10262d(6);
                                                break;
                                            default:
                                                ((C6094b) interfaceC10248g).m10262d(6);
                                                break;
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                c5155q3.m8525i0(interfaceC5040a);
                                obj8 = interfaceC5040a;
                            } else {
                                z10 = false;
                                obj8 = m8497O5;
                            }
                            c5155q3.m8536q(z10);
                            interfaceC5122Z = interfaceC5122Z3;
                            i8 = 2;
                            AbstractC3673N.m6832a(str4, interfaceC5042c2, m513n, m10214e, null, 0, null, (InterfaceC5040a) obj8, null, null, null, ((Boolean) interfaceC5122Z2.getValue()).booleanValue(), false, null, 0.0f, null, c5155q3, 3120, 0, 63344);
                            c5155q = c5155q3;
                            c5155q.m8536q(false);
                        } else {
                            interfaceC5122Z = interfaceC5122Z3;
                            i8 = 2;
                            c5155q3.m8506Y(-1395966849);
                            String str5 = (String) interfaceC5122Z.getValue();
                            c5155q3.m8506Y(5004770);
                            Object m8497O6 = c5155q3.m8497O();
                            Object obj10 = m8497O6;
                            if (m8497O6 == c5112u) {
                                C6371W c6371w2 = new C6371W(6, interfaceC5122Z);
                                c5155q3.m8525i0(c6371w2);
                                obj10 = c6371w2;
                            }
                            c5155q3.m8536q(false);
                            AbstractC4288P1.m7427a(str5, (InterfaceC5042c) obj10, AbstractC6079e.m10214e(c7735n, 1.0f), false, null, null, AbstractC6929b.m12224b(1504722373, new C3964v1(10, discoverOptions), c5155q3), AbstractC6990f.f28156r, null, null, false, null, null, null, true, 0, 0, AbstractC1523g.m3266b(10), null, c5155q3, 113246640, 12582912, 6159992);
                            c5155q = c5155q3;
                            c5155q.m8536q(false);
                        }
                        List list4 = this.f27987s;
                        if (list4.isEmpty()) {
                            c5155q.m8506Y(-1395398650);
                            AbstractC7027x0.m12292c(AbstractC7049p.m12354c1((String) interfaceC5122Z.getValue()) ? "Type to find a tag, then tap it to include or exclude it." : AbstractC5147m.m8443n("No tag matches “", (String) interfaceC5122Z.getValue(), "”."), c5155q, 0);
                            c5155q.m8536q(false);
                            z9 = false;
                        } else {
                            c5155q.m8506Y(-1395136266);
                            C5155q c5155q5 = c5155q;
                            AbstractC0209Q.m529a(null, AbstractC0240l.m577h(7), AbstractC0240l.m577h(i8), 0, 0, null, AbstractC6929b.m12224b(2133186984, new C4079I(list4, discoverFilters2, c6961i02, 6), c5155q), c5155q5, 1573296, 57);
                            c5155q = c5155q5;
                            AbstractC7027x0.m12292c("Tap once to include, again to exclude.", c5155q, 6);
                            z9 = false;
                            c5155q.m8536q(false);
                        }
                        c5155q.m8536q(z9);
                    } else {
                        if (ordinal != 4) {
                            throw AbstractC0165m.m411w(-322317429, c5155q3, false);
                        }
                        c5155q3.m8506Y(-1394256455);
                        boolean m6847i2 = c3679c.m6847i();
                        C5136g0 c5136g0 = c6961i02.f27910B;
                        if (m6847i2) {
                            c5155q3.m8506Y(-1394322082);
                            String str6 = (String) c5136g0.getValue();
                            c5155q3.m8506Y(5004770);
                            boolean m8524i5 = c5155q3.m8524i(c6961i02);
                            Object m8497O7 = c5155q3.m8497O();
                            if (m8524i5 || m8497O7 == c5112u) {
                                C5271I c5271i5 = new C5271I(1, c6961i02, C6961I0.class, "onStudioQueryChange", "onStudioQueryChange(Ljava/lang/String;)V", 0, 22);
                                c6961i0 = c6961i02;
                                c5155q3.m8525i0(c5271i5);
                                m8497O7 = c5271i5;
                            } else {
                                c6961i0 = c6961i02;
                            }
                            c5155q3.m8536q(false);
                            InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) ((AbstractC5442i) m8497O7);
                            InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(c7735n, 1.0f);
                            c5155q3.m8506Y(-1633490746);
                            boolean m8524i6 = c5155q3.m8524i(c6961i0) | c5155q3.m8524i(interfaceC10248g);
                            Object m8497O8 = c5155q3.m8497O();
                            Object obj11 = m8497O8;
                            if (m8524i6 || m8497O8 == c5112u) {
                                C6964K c6964k = new C6964K(c6961i0, interfaceC10248g, 0);
                                c5155q3.m8525i0(c6964k);
                                obj11 = c6964k;
                            }
                            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj11;
                            c5155q3.m8536q(false);
                            c5155q3.m8506Y(5004770);
                            boolean m8524i7 = c5155q3.m8524i(interfaceC10248g);
                            Object m8497O9 = c5155q3.m8497O();
                            Object obj12 = m8497O9;
                            if (m8524i7 || m8497O9 == c5112u) {
                                final int i10 = 1;
                                InterfaceC5040a interfaceC5040a3 = new InterfaceC5040a() { // from class: e5.J
                                    @Override // p186V6.InterfaceC5040a
                                    /* renamed from: a */
                                    public final Object mo15a() {
                                        switch (i10) {
                                            case 0:
                                                ((C6094b) interfaceC10248g).m10262d(6);
                                                break;
                                            default:
                                                ((C6094b) interfaceC10248g).m10262d(6);
                                                break;
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                c5155q3.m8525i0(interfaceC5040a3);
                                obj12 = interfaceC5040a3;
                            }
                            c5155q3.m8536q(false);
                            discoverFilters = discoverFilters2;
                            AbstractC3673N.m6832a(str6, interfaceC5042c3, "Find a studio, for example MAPPA", m10214e2, null, 3, interfaceC5040a2, (InterfaceC5040a) obj12, null, null, null, ((Boolean) interfaceC5122Z2.getValue()).booleanValue(), false, null, 0.0f, null, c5155q3, 200064, 0, 63248);
                            c5155q2 = c5155q3;
                            c5155q2.m8536q(false);
                        } else {
                            c6961i0 = c6961i02;
                            discoverFilters = discoverFilters2;
                            c5155q3.m8506Y(-1393552848);
                            String str7 = (String) c5136g0.getValue();
                            c5155q3.m8506Y(5004770);
                            boolean m8524i8 = c5155q3.m8524i(c6961i0);
                            Object m8497O10 = c5155q3.m8497O();
                            if (m8524i8 || m8497O10 == c5112u) {
                                interfaceC5042c = null;
                                c5271i = new C5271I(1, c6961i0, C6961I0.class, "onStudioQueryChange", "onStudioQueryChange(Ljava/lang/String;)V", 0, 23);
                                c5155q3.m8525i0(c5271i);
                            } else {
                                c5271i = m8497O10;
                                interfaceC5042c = null;
                            }
                            c5155q3.m8536q(false);
                            InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) ((AbstractC5442i) c5271i);
                            InterfaceC7738q m10214e3 = AbstractC6079e.m10214e(c7735n, 1.0f);
                            C6928a c6928a = AbstractC6990f.f28157s;
                            C6928a c6928a2 = AbstractC6990f.f28158t;
                            C6928a m12224b = AbstractC6929b.m12224b(286141026, new C3979y1(c6961i0, 9, this.f27992x), c5155q3);
                            C1858g0 c1858g0 = new C1858g0(3, 119);
                            c5155q3.m8506Y(-1746271574);
                            boolean m8524i9 = c5155q3.m8524i(c6961i0);
                            InterfaceC1599e1 interfaceC1599e1 = this.f27988t;
                            boolean m8520g = m8524i9 | c5155q3.m8520g(interfaceC1599e1) | c5155q3.m8524i(interfaceC10248g);
                            Object m8497O11 = c5155q3.m8497O();
                            Object obj13 = m8497O11;
                            if (m8520g || m8497O11 == c5112u) {
                                C6966L c6966l = new C6966L(c6961i0, interfaceC1599e1, interfaceC10248g, 0);
                                c5155q3.m8525i0(c6966l);
                                obj13 = c6966l;
                            }
                            c5155q3.m8536q(false);
                            AbstractC4288P1.m7427a(str7, interfaceC5042c4, m10214e3, false, null, null, c6928a, c6928a2, m12224b, null, false, null, c1858g0, new C1856f0(interfaceC5042c, (InterfaceC5042c) obj13, 47), true, 0, 0, AbstractC1523g.m3266b(10), null, c5155q3, 918552960, 12779520, 6061176);
                            c5155q2 = c5155q3;
                            c5155q2.m8536q(false);
                        }
                        InterfaceC5122Z interfaceC5122Z4 = this.f27993y;
                        if (!((List) interfaceC5122Z4.getValue()).isEmpty()) {
                            c5155q2.m8506Y(-1391590052);
                            C5155q c5155q6 = c5155q2;
                            AbstractC0209Q.m529a(null, AbstractC0240l.m577h(7), null, 0, 0, null, AbstractC6929b.m12224b(-1066869634, new C4079I(interfaceC5122Z4, discoverFilters, c6961i0, 7), c5155q2), c5155q6, 1572912, 61);
                            c5155q2 = c5155q6;
                            c5155q2.m8536q(false);
                        } else if (discoverFilters.getStudioId() == null || (studioName = discoverFilters.getStudioName()) == null || AbstractC7049p.m12354c1(studioName)) {
                            c5155q2.m8506Y(-1390457095);
                            c5155q2.m8536q(false);
                        } else {
                            c5155q2.m8506Y(-1390710799);
                            C5155q c5155q7 = c5155q2;
                            AbstractC4237E3.m7395b(AbstractC5147m.m8427F("Filtering by ", discoverFilters.getStudioName()), null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16151l, c5155q7, 0, 0, 65530);
                            c5155q2 = c5155q7;
                            c5155q2.m8536q(false);
                        }
                        c5155q2.m8536q(false);
                    }
                } else {
                    c5155q3.m8506Y(-1397169773);
                    AbstractC0209Q.m529a(null, AbstractC0240l.m577h(7), AbstractC0240l.m577h(2), 0, 0, null, AbstractC6929b.m12224b(1763464942, new C4079I(discoverOptions, discoverFilters2, c6961i02, 5), c5155q3), c5155q3, 1573296, 57);
                    AbstractC7027x0.m12292c("Tap once to include, again to exclude.", c5155q3, 6);
                    c5155q3.m8536q(false);
                }
            } else {
                Object m506g = AbstractC0203L.m506g(-1398962937, 5004770, c5155q3);
                Object obj14 = m506g;
                if (m506g == c5112u) {
                    List list5 = AbstractC6963J0.f27949a;
                    int i11 = (this.f27989u / 10) * 10;
                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, 5);
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
                    C6433e it3 = m6345m0.iterator();
                    while (it3.f25940o) {
                        int mo2221a = i11 - (it3.mo2221a() * 10);
                        arrayList.add(new C7010p(AbstractC0203L.m511l(mo2221a, "s"), Integer.valueOf(mo2221a), Integer.valueOf(mo2221a + 9)));
                    }
                    AbstractC5444k.m9025e(((C7010p) AbstractC1147p.m2307S0(arrayList)).f28248b);
                    ArrayList m2318d1 = AbstractC1147p.m2318d1(arrayList, new C7010p("Earlier", null, Integer.valueOf(r4.intValue() - 1)));
                    c5155q3.m8525i0(m2318d1);
                    obj14 = m2318d1;
                }
                List list6 = (List) obj14;
                c5155q3.m8536q(false);
                Iterator it4 = list6.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj7 = null;
                        break;
                    }
                    obj7 = it4.next();
                    C7010p c7010p3 = (C7010p) obj7;
                    if (AbstractC5444k.m9023c(c7010p3.f28248b, discoverFilters2.getYearFrom())) {
                        if (AbstractC5444k.m9023c(c7010p3.f28249c, discoverFilters2.getYearTo())) {
                            break;
                        }
                    }
                }
                C7010p c7010p4 = (C7010p) obj7;
                Integer year = discoverFilters2.getYear();
                if (year == null || (str2 = year.toString()) == null) {
                    str2 = c7010p4 != null ? c7010p4.f28247a : "Any year";
                }
                AbstractC7027x0.m12293d("Year", str2, AbstractC6929b.m12224b(-1860826542, new C6970P(discoverFilters2, c6961i02, list6, this.f27989u, c7010p4), c5155q3), c5155q3, 390);
                if (z11) {
                    z8 = false;
                } else {
                    String season = discoverFilters2.getSeason();
                    c5155q3.m8506Y(5004770);
                    boolean m8524i10 = c5155q3.m8524i(c6961i02);
                    Object m8497O12 = c5155q3.m8497O();
                    if (m8524i10 || m8497O12 == c5112u) {
                        C5271I c5271i6 = new C5271I(1, c6961i02, C6961I0.class, "setSeason", "setSeason(Ljava/lang/String;)V", 0, 19);
                        c5155q3.m8525i0(c5271i6);
                        m8497O12 = c5271i6;
                    }
                    c5155q3.m8536q(false);
                    AbstractC7027x0.m12291b(6, (InterfaceC5042c) ((AbstractC5442i) m8497O12), c5155q3, "Season", season, this.f27983o);
                    List list7 = C6961I0.f27907W;
                    String source = discoverFilters2.getSource();
                    c5155q3.m8506Y(5004770);
                    boolean m8524i11 = c5155q3.m8524i(c6961i02);
                    Object m8497O13 = c5155q3.m8497O();
                    if (m8524i11 || m8497O13 == c5112u) {
                        C5271I c5271i7 = new C5271I(1, c6961i02, C6961I0.class, "setSource", "setSource(Ljava/lang/String;)V", 0, 20);
                        c5155q3.m8525i0(c5271i7);
                        m8497O13 = c5271i7;
                    }
                    c5155q3.m8536q(false);
                    AbstractC7027x0.m12291b(6, (InterfaceC5042c) ((AbstractC5442i) m8497O13), c5155q3, "Source material", source, list7);
                    List list8 = C6961I0.f27906V;
                    String country = discoverFilters2.getCountry();
                    c5155q3.m8506Y(5004770);
                    boolean m8524i12 = c5155q3.m8524i(c6961i02);
                    Object m8497O14 = c5155q3.m8497O();
                    if (m8524i12 || m8497O14 == c5112u) {
                        C5271I c5271i8 = new C5271I(1, c6961i02, C6961I0.class, "setCountry", "setCountry(Ljava/lang/String;)V", 0, 21);
                        c5155q3.m8525i0(c5271i8);
                        m8497O14 = c5271i8;
                    }
                    z8 = false;
                    c5155q3.m8536q(false);
                    AbstractC7027x0.m12291b(6, (InterfaceC5042c) ((AbstractC5442i) m8497O14), c5155q3, "Country of origin", country, list8);
                }
                c5155q3.m8536q(z8);
            }
        }
        return C0900B.f3255a;
    }
}
