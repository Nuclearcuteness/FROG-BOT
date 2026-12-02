package p150R4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.anilili.data.model.DiscoverFilters;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p091K4.C2492k2;
import p137Q0.C3617M;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p159S4.C4174o1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p257d5.AbstractC6858D;
import p257d5.C6868f;
import p264e5.C6961I0;
import p264e5.C6967M;
import p264e5.C6968N;
import p264e5.C6982b;
import p264e5.C7010p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.LocalDate;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: R4.Q0 */
/* loaded from: classes3.dex */
public final class C3819Q0 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f13864m;

    /* renamed from: n */
    public final /* synthetic */ Object f13865n;

    /* renamed from: o */
    public final /* synthetic */ Object f13866o;

    /* renamed from: p */
    public final /* synthetic */ Object f13867p;

    public /* synthetic */ C3819Q0(Object obj, Object obj2, Object obj3, int i8) {
        this.f13864m = i8;
        this.f13866o = obj;
        this.f13865n = obj2;
        this.f13867p = obj3;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        long j8;
        long j9;
        long j10;
        long j11;
        switch (this.f13864m) {
            case 0:
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 48) == 0) {
                    intValue |= c5155q.m8522h(booleanValue) ? 32 : 16;
                }
                if ((intValue & 145) == 144 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C0799B c0799b = (C0799B) this.f13866o;
                    String str = c0799b.f2862b;
                    double d8 = c0799b.f2864d;
                    AbstractC4582z.m7611j("Continue watching", str, AbstractC5147m.m8427F("Episode ", d8 % 1.0d == 0.0d ? String.valueOf((int) d8) : String.valueOf(d8)), (booleanValue && ((String) ((InterfaceC5122Z) this.f13867p).getValue()) == null) ? (InterfaceC5040a) this.f13865n : null, null, c0799b.f2863c, c5155q, 6, 16);
                }
                break;
            case 1:
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue2 & 48) == 0) {
                    intValue2 |= c5155q2.m8522h(booleanValue2) ? 32 : 16;
                }
                if ((intValue2 & 145) == 144 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4582z.m7611j((String) this.f13866o, (String) this.f13867p, null, booleanValue2 ? (InterfaceC5040a) this.f13865n : null, null, null, c5155q2, 384, 48);
                }
                break;
            case 2:
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$items");
                if ((intValue4 & 48) == 0) {
                    intValue4 |= c5155q3.m8516e(intValue3) ? 32 : 16;
                }
                if ((intValue4 & 145) == 144 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    LocalDate localDate = (LocalDate) this.f13866o;
                    LocalDate plusDays = localDate.plusDays(intValue3 - 2);
                    boolean m9023c = AbstractC5444k.m9023c(plusDays, (LocalDate) this.f13865n);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q3);
                    float f8 = 14;
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(AbstractC6079e.m10216g(AbstractC6079e.m10225p(C7735n.f31624m, 88), 68), m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q3, 6, 4), AbstractC1523g.m3266b(f8));
                    if (m9023c) {
                        c5155q3.m8506Y(-439963588);
                        j8 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16768a;
                        c5155q3.m8536q(false);
                    } else {
                        c5155q3.m8506Y(-439961572);
                        j8 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16783p;
                        c5155q3.m8536q(false);
                    }
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m6858c.m6859a(j8), AbstractC10513V.f44630a);
                    float f9 = 1;
                    if (m9023c) {
                        c5155q3.m8506Y(-439955556);
                        j9 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16768a;
                        c5155q3.m8536q(false);
                    } else {
                        c5155q3.m8506Y(-439953540);
                        j9 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16745A;
                        c5155q3.m8536q(false);
                    }
                    InterfaceC7738q m16044K = AbstractC10102f.m16044K(m10176b, f9, m6858c.m6864f(j9), AbstractC1523g.m3266b(f8));
                    c5155q3.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f13867p;
                    boolean m8520g = c5155q3.m8520g(interfaceC5042c) | c5155q3.m8524i(plusDays);
                    Object m8497O = c5155q3.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C6868f(interfaceC5042c, plusDays, 4);
                        c5155q3.m8525i0(m8497O);
                    }
                    c5155q3.m8536q(false);
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6065a.m10179e(m16044K, false, null, null, (InterfaceC5040a) m8497O, 7), 0.0f, 10, 1);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f810e, C7723b.f31612z, c5155q3, 54);
                    int i8 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n = c5155q3.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10199j);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(interfaceC5040a);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q3, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
                    AbstractC5444k.m9025e(plusDays);
                    String m12179l = AbstractC6858D.m12179l(plusDays, localDate);
                    if (m12179l == null) {
                        m12179l = plusDays.format(AbstractC6858D.f27441b);
                    }
                    AbstractC5444k.m9025e(m12179l);
                    AbstractC5148m0 abstractC5148m0 = AbstractC4277M3.f16205a;
                    C3617M c3617m = ((C4272L3) c5155q3.m8530l(abstractC5148m0)).f16152m;
                    if (m9023c) {
                        c5155q3.m8506Y(-570262264);
                        j10 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16769b;
                        c5155q3.m8536q(false);
                    } else {
                        c5155q3.m8506Y(-570260312);
                        j10 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16784q;
                        c5155q3.m8536q(false);
                    }
                    AbstractC4237E3.m7395b(m12179l, null, m6858c.m6864f(j10), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q3, 0, 3072, 57338);
                    String format = plusDays.format(AbstractC6858D.f27442c);
                    AbstractC5444k.m9027g(format, "format(...)");
                    C3617M c3617m2 = ((C4272L3) c5155q3.m8530l(abstractC5148m0)).f16154o;
                    if (m9023c) {
                        c5155q3.m8506Y(-570250702);
                        j11 = C10548x.m17061c(0.72f, ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16769b);
                        c5155q3.m8536q(false);
                    } else {
                        c5155q3.m8506Y(-570248433);
                        j11 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16786s;
                        c5155q3.m8536q(false);
                    }
                    AbstractC4237E3.m7395b(format, null, m6858c.m6864f(j11), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q3, 0, 0, 65530);
                    c5155q3.m8536q(true);
                }
                break;
            case 3:
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj2;
                C5155q c5155q4 = (C5155q) obj3;
                int intValue5 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$FilterMenuRow");
                AbstractC5444k.m9028h(interfaceC5040a2, "dismiss");
                if ((intValue5 & 48) == 0) {
                    intValue5 |= c5155q4.m8524i(interfaceC5040a2) ? 32 : 16;
                }
                if ((intValue5 & 145) == 144 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    String str2 = (String) this.f13866o;
                    boolean z8 = str2 == null;
                    c5155q4.m8506Y(-1633490746);
                    int i9 = intValue5 & 112;
                    boolean z9 = i9 == 32;
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) this.f13865n;
                    boolean m8520g2 = z9 | c5155q4.m8520g(interfaceC5042c2);
                    Object m8497O2 = c5155q4.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8520g2 || m8497O2 == c5112u) {
                        m8497O2 = new C4174o1(interfaceC5040a2, interfaceC5042c2);
                        c5155q4.m8525i0(m8497O2);
                    }
                    c5155q4.m8536q(false);
                    AbstractC3780G1.m6992H(6, (InterfaceC5040a) m8497O2, c5155q4, "Any", z8);
                    for (C6982b c6982b : (List) this.f13867p) {
                        String str3 = c6982b.f28046b;
                        boolean equals = c6982b.f28045a.equals(str2);
                        c5155q4.m8506Y(-1746271574);
                        boolean m8520g3 = (i9 == 32) | c5155q4.m8520g(interfaceC5042c2) | c5155q4.m8520g(c6982b);
                        Object m8497O3 = c5155q4.m8497O();
                        if (m8520g3 || m8497O3 == c5112u) {
                            m8497O3 = new C2492k2(interfaceC5040a2, interfaceC5042c2, c6982b, 19);
                            c5155q4.m8525i0(m8497O3);
                        }
                        c5155q4.m8536q(false);
                        AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O3, c5155q4, str3, equals);
                    }
                }
                break;
            case 4:
                InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) obj2;
                C5155q c5155q5 = (C5155q) obj3;
                int intValue6 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$FilterMenuRow");
                AbstractC5444k.m9028h(interfaceC5040a3, "dismiss");
                if ((intValue6 & 48) == 0) {
                    intValue6 |= c5155q5.m8524i(interfaceC5040a3) ? 32 : 16;
                }
                if ((intValue6 & 145) == 144 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    for (C6982b c6982b2 : (List) this.f13866o) {
                        String str4 = c6982b2.f28046b;
                        boolean equals2 = c6982b2.f28045a.equals(((DiscoverFilters) this.f13865n).getSort());
                        c5155q5.m8506Y(-1746271574);
                        boolean z10 = (intValue6 & 112) == 32;
                        C6961I0 c6961i0 = (C6961I0) this.f13867p;
                        boolean m8524i = z10 | c5155q5.m8524i(c6961i0) | c5155q5.m8520g(c6982b2);
                        Object m8497O4 = c5155q5.m8497O();
                        if (m8524i || m8497O4 == C5145l.f20694a) {
                            m8497O4 = new C2492k2(interfaceC5040a3, c6961i0, c6982b2, 20);
                            c5155q5.m8525i0(m8497O4);
                        }
                        c5155q5.m8536q(false);
                        AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O4, c5155q5, str4, equals2);
                    }
                }
                break;
            default:
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) obj2;
                C5155q c5155q6 = (C5155q) obj3;
                int intValue7 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$FilterMenuRow");
                AbstractC5444k.m9028h(interfaceC5040a4, "dismiss");
                if ((intValue7 & 48) == 0) {
                    intValue7 |= c5155q6.m8524i(interfaceC5040a4) ? 32 : 16;
                }
                if ((intValue7 & 145) == 144 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    DiscoverFilters discoverFilters = (DiscoverFilters) this.f13866o;
                    boolean z11 = discoverFilters.getEpisodesMin() == null && discoverFilters.getEpisodesMax() == null;
                    c5155q6.m8506Y(-1633490746);
                    int i10 = intValue7 & 112;
                    boolean z12 = i10 == 32;
                    C6961I0 c6961i02 = (C6961I0) this.f13865n;
                    boolean m8524i2 = z12 | c5155q6.m8524i(c6961i02);
                    Object m8497O5 = c5155q6.m8497O();
                    C5112U c5112u2 = C5145l.f20694a;
                    if (m8524i2 || m8497O5 == c5112u2) {
                        m8497O5 = new C6967M(interfaceC5040a4, c6961i02, 1);
                        c5155q6.m8525i0(m8497O5);
                    }
                    c5155q6.m8536q(false);
                    AbstractC3780G1.m6992H(6, (InterfaceC5040a) m8497O5, c5155q6, "Any", z11);
                    for (C7010p c7010p : C6961I0.f27908X) {
                        String str5 = c7010p.f28247a;
                        boolean equals3 = c7010p.equals((C7010p) this.f13867p);
                        c5155q6.m8506Y(-1746271574);
                        boolean m8524i3 = (i10 == 32) | c5155q6.m8524i(c6961i02) | c5155q6.m8520g(c7010p);
                        Object m8497O6 = c5155q6.m8497O();
                        if (m8524i3 || m8497O6 == c5112u2) {
                            m8497O6 = new C6968N(interfaceC5040a4, c6961i02, c7010p, 1);
                            c5155q6.m8525i0(m8497O6);
                        }
                        c5155q6.m8536q(false);
                        AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O6, c5155q6, str5, equals3);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C3819Q0(String str, String str2, InterfaceC5040a interfaceC5040a) {
        this.f13864m = 1;
        this.f13866o = str;
        this.f13867p = str2;
        this.f13865n = interfaceC5040a;
    }
}
