package p228a5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p039E4.C0798A;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p059G6.C1325c;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p141Q4.C3679c;
import p150R4.C3920m2;
import p159S4.AbstractC4069E1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5142j0;
import p193W4.C5274J;
import p193W4.C5399s2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p277g0.C7362o;
import p277g0.C7365r;
import p277g0.C7373z;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p304j$.time.format.DateTimeFormatter;
import p304j$.time.format.FormatStyle;
import p320k5.AbstractC9460y4;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9295g7;
import p320k5.C9443w5;
import p320k5.EnumC9062H4;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9802X7;
import p329l5.C9620D4;
import p329l5.C9714O;
import p349o.AbstractC10303E;

/* renamed from: a5.w0 */
/* loaded from: classes3.dex */
public final class C6017w0 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f23927n;

    /* renamed from: o */
    public final /* synthetic */ int f23928o;

    /* renamed from: p */
    public final /* synthetic */ List f23929p;

    /* renamed from: q */
    public final /* synthetic */ Object f23930q;

    /* renamed from: r */
    public final /* synthetic */ Object f23931r;

    /* renamed from: s */
    public final /* synthetic */ Object f23932s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6017w0(ArrayList arrayList, C3679c c3679c, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, int i8) {
        super(4);
        this.f23927n = 0;
        this.f23929p = arrayList;
        this.f23930q = c3679c;
        this.f23931r = interfaceC5042c;
        this.f23932s = interfaceC5042c2;
        this.f23928o = i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x01df, code lost:
    
        if (r5 == null) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x031b  */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        Integer valueOf;
        String m7231q;
        int i9;
        int i10;
        int i11;
        C0900B c0900b;
        C5155q c5155q;
        C9181U7 c9181u7;
        EnumC9062H4 enumC9062H4;
        String str;
        String m515p;
        boolean m8520g;
        Object m8497O;
        Object obj5;
        String str2;
        BigDecimal m15694a;
        Long l8;
        Object obj6 = C5145l.f20694a;
        C7735n c7735n = C7735n.f31624m;
        C0900B c0900b2 = C0900B.f3255a;
        Object obj7 = this.f23931r;
        Object obj8 = this.f23932s;
        int i12 = this.f23928o;
        Object obj9 = this.f23930q;
        List list = this.f23929p;
        switch (this.f23927n) {
            case 0:
                C0404d c0404d = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                int i13 = (intValue2 & 6) == 0 ? intValue2 | (c5155q2.m8520g(c0404d) ? 4 : 2) : intValue2;
                if ((intValue2 & 48) == 0) {
                    i13 |= c5155q2.m8516e(intValue) ? 32 : 16;
                }
                if ((i13 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    List<C0799B> list2 = (List) ((ArrayList) list).get(intValue);
                    c5155q2.m8506Y(1018988803);
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), ((C3679c) obj9).m6840b(), 4);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(12), C7723b.f31608v, c5155q2, 6);
                    int i14 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    C0269z0 c0269z0 = C0269z0.f889a;
                    c5155q2.m8506Y(299752213);
                    for (C0799B c0799b : list2) {
                        InterfaceC7738q mo536a = c0269z0.mo536a(c7735n, 1.0f, true);
                        C0798A c0798a = C0799B.Companion;
                        AbstractC5927D0.m9812b(c0799b, (InterfaceC5042c) obj7, (InterfaceC5042c) obj8, mo536a, c5155q2, 8, 0);
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(299766799);
                    int size = i12 - list2.size();
                    for (int i15 = 0; i15 < size; i15++) {
                        AbstractC4759u.m7893n(c5155q2, c0269z0.mo536a(c7735n, 1.0f, true));
                    }
                    AbstractC5147m.m8422A(c5155q2, false, true, false);
                }
                return c0900b2;
            case 1:
                Object obj10 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                int i16 = (intValue4 & 6) == 0 ? intValue4 | (c5155q3.m8520g(obj10) ? 4 : 2) : intValue4;
                if ((intValue4 & 48) == 0) {
                    i16 |= c5155q3.m8516e(intValue3) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    String str3 = (String) list.get(intValue3);
                    c5155q3.m8506Y(1921082654);
                    C9193W1 c9193w1 = (C9193W1) obj8;
                    C9071I4 c9071i4 = (C9071I4) obj9;
                    if (intValue3 == 0) {
                        C7362o c7362o = c9071i4.f37998f.f30206o;
                        if (c7362o == null || !c7362o.f30195m.isEmpty()) {
                            Iterator it = c7362o.iterator();
                            i8 = 0;
                            while (((C7373z) it).hasNext()) {
                                int intValue5 = ((Number) ((C7373z) it).next()).intValue();
                                if (!c9071i4.f38000h.contains(Integer.valueOf(intValue5)) && c9193w1.m15345m(intValue5) != null && (i8 = i8 + 1) < 0) {
                                    AbstractC1148q.m2352o0();
                                    throw null;
                                }
                            }
                        } else {
                            i8 = 0;
                        }
                        valueOf = Integer.valueOf(i8);
                    } else if (intValue3 == 1) {
                        C7365r c7365r = c9071i4.f37997e;
                        if (c7365r == null || !c7365r.isEmpty()) {
                            ListIterator listIterator = c7365r.listIterator();
                            i9 = 0;
                            while (true) {
                                C1325c c1325c = (C1325c) listIterator;
                                if (c1325c.hasNext()) {
                                    if (c9193w1.m15345m(((Number) c1325c.next()).intValue()) != null && (i9 = i9 + 1) < 0) {
                                        AbstractC1148q.m2352o0();
                                        throw null;
                                    }
                                }
                            }
                        } else {
                            i9 = 0;
                        }
                        valueOf = Integer.valueOf(i9);
                    } else if (intValue3 == 2) {
                        C7365r c7365r2 = c9071i4.f38000h;
                        if (c7365r2 == null || !c7365r2.isEmpty()) {
                            ListIterator listIterator2 = c7365r2.listIterator();
                            i10 = 0;
                            while (true) {
                                C1325c c1325c2 = (C1325c) listIterator2;
                                if (c1325c2.hasNext()) {
                                    if (c9193w1.m15345m(((Number) c1325c2.next()).intValue()) != null && (i10 = i10 + 1) < 0) {
                                        AbstractC1148q.m2352o0();
                                        throw null;
                                    }
                                }
                            }
                        } else {
                            i10 = 0;
                        }
                        valueOf = Integer.valueOf(i10);
                    } else if (intValue3 != 3) {
                        valueOf = null;
                    } else {
                        C7362o c7362o2 = c9071i4.f37998f.f30206o;
                        if (c7362o2 == null || !c7362o2.f30195m.isEmpty()) {
                            Iterator it2 = c7362o2.iterator();
                            i11 = 0;
                            while (((C7373z) it2).hasNext()) {
                                if (c9193w1.m15345m(((Number) ((C7373z) it2).next()).intValue()) != null && (i11 = i11 + 1) < 0) {
                                    AbstractC1148q.m2352o0();
                                    throw null;
                                }
                            }
                        } else {
                            i11 = 0;
                        }
                        valueOf = Integer.valueOf(i11);
                    }
                    String str4 = (valueOf == null || (m7231q = AbstractC4069E1.m7231q(str3, valueOf.intValue(), "  ")) == null) ? str3 : m7231q;
                    boolean z8 = i12 == intValue3;
                    c5155q3.m8506Y(-1633490746);
                    C9181U7 c9181u72 = (C9181U7) obj7;
                    boolean m8520g2 = ((((i16 & 112) ^ 48) > 32 && c5155q3.m8516e(intValue3)) || (i16 & 48) == 32) | c5155q3.m8520g(c9181u72);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8520g2 || m8497O2 == obj6) {
                        m8497O2 = new C9620D4(c9181u72, intValue3, 1);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC9778V1.m15941c(str4, z8, (InterfaceC5040a) m8497O2, null, 0, c5155q3, 0, 24);
                    c5155q3.m8536q(false);
                }
                return c0900b2;
            default:
                C0404d c0404d2 = (C0404d) obj;
                int intValue6 = ((Number) obj2).intValue();
                C5155q c5155q4 = (C5155q) obj3;
                int intValue7 = ((Number) obj4).intValue();
                int i17 = (intValue7 & 6) == 0 ? intValue7 | (c5155q4.m8520g(c0404d2) ? 4 : 2) : intValue7;
                if ((intValue7 & 48) == 0) {
                    i17 |= c5155q4.m8516e(intValue6) ? 32 : 16;
                }
                if ((i17 & 147) == 146 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                    return c0900b2;
                }
                C9132P2 c9132p2 = (C9132P2) list.get(intValue6);
                c5155q4.m8506Y(872904389);
                C9071I4 c9071i42 = (C9071I4) obj9;
                C9295g7 c9295g7 = (C9295g7) c9071i42.f37998f.get(Integer.valueOf(c9132p2.f38350a));
                c5155q4.m8506Y(28157835);
                if (i12 == 3 && !((Boolean) c9071i42.f38003k.getValue()).booleanValue() && c9295g7 != null) {
                    c0900b = c0900b2;
                    LocalDate mo14199c = Instant.ofEpochMilli(c9295g7.f39194c).atZone(ZoneId.systemDefault()).mo14199c();
                    C9132P2 c9132p22 = (C9132P2) AbstractC1147p.m2302N0(intValue6 - 1, (List) ((InterfaceC5113U0) obj8).getValue());
                    if (c9132p22 != null) {
                        C9295g7 c9295g72 = (C9295g7) c9071i42.f37998f.get(Integer.valueOf(c9132p22.f38350a));
                        if (c9295g72 != null) {
                            l8 = Long.valueOf(c9295g72.f39194c);
                            if (l8 != null || !AbstractC5444k.m9023c(Instant.ofEpochMilli(l8.longValue()).atZone(ZoneId.systemDefault()).mo14199c(), mo14199c)) {
                                LocalDate now = LocalDate.now();
                                String format = !AbstractC5444k.m9023c(mo14199c, now) ? "Today" : AbstractC5444k.m9023c(mo14199c, now.minusDays(1L)) ? "Yesterday" : mo14199c.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                                AbstractC5444k.m9025e(format);
                                AbstractC9778V1.m15956r(format, AbstractC6075a.m10199j(c7735n, 16, 0.0f, 2), null, c5155q4, 48, 12);
                                c5155q = c5155q4;
                                c5155q.m8536q(false);
                                c5155q.m8506Y(28186108);
                                c9181u7 = (C9181U7) obj7;
                                enumC9062H4 = c9181u7.f38639a;
                                str = c9132p2.f38354e;
                                if (c9295g7 != null || i12 == 1) {
                                    if (enumC9062H4 == EnumC9062H4.f37942w) {
                                        str = AbstractC6689e.m11940I(str);
                                    }
                                    m515p = AbstractC0203L.m515p(new StringBuilder(), c9132p2.f38353d, "  ·  ", str);
                                } else {
                                    EnumC9062H4 enumC9062H42 = EnumC9062H4.f37938s;
                                    int i18 = c9132p2.f38350a;
                                    float f8 = c9295g7.f39193b;
                                    if (enumC9062H4 == enumC9062H42) {
                                        c5155q.m8506Y(-1633490746);
                                        boolean m8516e = c5155q.m8516e(i18) | c5155q.m8518f(c9295g7.f39194c);
                                        Object m8497O3 = c5155q.m8497O();
                                        if (m8516e || m8497O3 == obj6) {
                                            C5274J c5274j = c9071i42.f37996d;
                                            if (c5274j != null) {
                                                Iterator it3 = c5274j.m8792f().iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        obj5 = it3.next();
                                                        if (((C5399s2) obj5).f21973a.f21844a == i18) {
                                                        }
                                                    } else {
                                                        obj5 = null;
                                                    }
                                                }
                                                C5399s2 c5399s2 = (C5399s2) obj5;
                                                if (c5399s2 != null) {
                                                    m8497O3 = c5399s2.f21975c;
                                                    c5155q.m8525i0(m8497O3);
                                                }
                                            }
                                            m8497O3 = null;
                                            c5155q.m8525i0(m8497O3);
                                        }
                                        C5411w c5411w = (C5411w) m8497O3;
                                        c5155q.m8536q(false);
                                        if (c5411w != null && (m15694a = AbstractC9460y4.m15694a(c5411w)) != null) {
                                            str2 = AbstractC5147m.m8427F("Chapter ", (m15694a.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : m15694a.stripTrailingZeros()).toPlainString());
                                            break;
                                        }
                                        if (c5411w == null || (str2 = c5411w.f22017a) == null || AbstractC7049p.m12354c1(str2)) {
                                            str2 = null;
                                        }
                                        if (str2 == null) {
                                            str2 = "Reading";
                                        }
                                        m515p = str2 + "  ·  " + ((int) (f8 * 100)) + "%";
                                    } else if (enumC9062H4 == EnumC9062H4.f37939t) {
                                        m515p = c9071i42.f38000h.contains(Integer.valueOf(i18)) ? "Watched" : AbstractC0203L.m511l((int) (f8 * 100), "% watched");
                                    } else {
                                        EnumC9062H4 enumC9062H43 = EnumC9062H4.f37940u;
                                        int i19 = c9295g7.f39192a;
                                        if (enumC9062H4 == enumC9062H43) {
                                            C9443w5 c9443w5 = C9443w5.f39873a;
                                            C0911j m15665g = C9443w5.m15665g(i19);
                                            m515p = AbstractC0203L.m509j(((Number) m15665g.f3268m).intValue(), ((Number) m15665g.f3269n).intValue(), "Season ", " · Episode ");
                                        } else if (enumC9062H4 == EnumC9062H4.f37941v) {
                                            m515p = "Live channel  ·  ready to watch";
                                        } else if (enumC9062H4 == EnumC9062H4.f37937r) {
                                            m515p = AbstractC0203L.m510k(i19, (int) (f8 * 100), "Episode ", "  ·  ", "%");
                                        } else if (enumC9062H4 == EnumC9062H4.f37944y) {
                                            m515p = AbstractC0203L.m510k(i19, (int) (f8 * 100), "Chapter ", "  ·  ", "%");
                                        } else if (enumC9062H4 == EnumC9062H4.f37943x) {
                                            m515p = AbstractC0203L.m510k(i19, (int) (f8 * 100), "Track ", "  ·  ", "%");
                                        } else {
                                            if (enumC9062H4 != EnumC9062H4.f37942w) {
                                                throw new C0907f();
                                            }
                                            String m11940I = AbstractC6689e.m11940I(str);
                                            String str5 = c9132p2.f38367r;
                                            if (AbstractC7049p.m12354c1(str5)) {
                                                str5 = null;
                                            }
                                            m515p = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m11940I, str5, AbstractC0203L.m511l((int) (f8 * 100), "%")}), "  ·  ", null, null, 0, null, null, 62);
                                        }
                                    }
                                }
                                String str6 = m515p;
                                c5155q.m8536q(false);
                                c5155q.m8506Y(-1633490746);
                                m8520g = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9132p2);
                                m8497O = c5155q.m8497O();
                                if (!m8520g || m8497O == obj6) {
                                    m8497O = new C9714O(c9181u7, c9132p2, 8);
                                    c5155q.m8525i0(m8497O);
                                }
                                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                                c5155q.m8536q(false);
                                c5155q.m8506Y(28233876);
                                C6928a m12224b = ((i12 != 0 || i12 == 3) && c9295g7 != null) ? AbstractC6929b.m12224b(933006615, new C3920m2(c9132p2, c9181u7, c9295g7, 23), c5155q) : null;
                                c5155q.m8536q(false);
                                AbstractC9802X7.m16003p(c9132p2, str6, interfaceC5040a, null, null, m12224b, c5155q, 0, 24);
                                c5155q.m8536q(false);
                                return c0900b;
                            }
                        }
                    }
                    l8 = null;
                    if (l8 != null) {
                    }
                    LocalDate now2 = LocalDate.now();
                    String format2 = !AbstractC5444k.m9023c(mo14199c, now2) ? "Today" : AbstractC5444k.m9023c(mo14199c, now2.minusDays(1L)) ? "Yesterday" : mo14199c.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                    AbstractC5444k.m9025e(format2);
                    AbstractC9778V1.m15956r(format2, AbstractC6075a.m10199j(c7735n, 16, 0.0f, 2), null, c5155q4, 48, 12);
                    c5155q = c5155q4;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(28186108);
                    c9181u7 = (C9181U7) obj7;
                    enumC9062H4 = c9181u7.f38639a;
                    str = c9132p2.f38354e;
                    if (c9295g7 != null) {
                    }
                    if (enumC9062H4 == EnumC9062H4.f37942w) {
                    }
                    m515p = AbstractC0203L.m515p(new StringBuilder(), c9132p2.f38353d, "  ·  ", str);
                    String str62 = m515p;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1633490746);
                    m8520g = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9132p2);
                    m8497O = c5155q.m8497O();
                    if (!m8520g) {
                    }
                    m8497O = new C9714O(c9181u7, c9132p2, 8);
                    c5155q.m8525i0(m8497O);
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(28233876);
                    if (i12 != 0) {
                    }
                    c5155q.m8536q(false);
                    AbstractC9802X7.m16003p(c9132p2, str62, interfaceC5040a2, null, null, m12224b, c5155q, 0, 24);
                    c5155q.m8536q(false);
                    return c0900b;
                }
                c0900b = c0900b2;
                c5155q = c5155q4;
                c5155q.m8536q(false);
                c5155q.m8506Y(28186108);
                c9181u7 = (C9181U7) obj7;
                enumC9062H4 = c9181u7.f38639a;
                str = c9132p2.f38354e;
                if (c9295g7 != null) {
                }
                if (enumC9062H4 == EnumC9062H4.f37942w) {
                }
                m515p = AbstractC0203L.m515p(new StringBuilder(), c9132p2.f38353d, "  ·  ", str);
                String str622 = m515p;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1633490746);
                m8520g = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9132p2);
                m8497O = c5155q.m8497O();
                if (!m8520g) {
                }
                m8497O = new C9714O(c9181u7, c9132p2, 8);
                c5155q.m8525i0(m8497O);
                InterfaceC5040a interfaceC5040a22 = (InterfaceC5040a) m8497O;
                c5155q.m8536q(false);
                c5155q.m8506Y(28233876);
                if (i12 != 0) {
                }
                c5155q.m8536q(false);
                AbstractC9802X7.m16003p(c9132p2, str622, interfaceC5040a22, null, null, m12224b, c5155q, 0, 24);
                c5155q.m8536q(false);
                return c0900b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6017w0(List list, C9071I4 c9071i4, int i8, C9181U7 c9181u7, Object obj, int i9) {
        super(4);
        this.f23927n = i9;
        this.f23929p = list;
        this.f23930q = c9071i4;
        this.f23928o = i8;
        this.f23931r = c9181u7;
        this.f23932s = obj;
    }
}
