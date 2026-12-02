package p184V4;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0254s;
import p015B6.C0377o;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p068H7.C1503m;
import p069I.AbstractC1523g;
import p100L4.EnumC2904i2;
import p109M4.C3016L;
import p119N6.InterfaceC3207a;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3979y1;
import p159S4.C4155i0;
import p162T.AbstractC4219B0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4365h0;
import p162T.C4417r2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p228a5.AbstractC6000o;
import p228a5.EnumC6012u;
import p239b5.C6412s0;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p282g5.C7503i;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.AbstractC9037E6;
import p320k5.C9132P2;
import p320k5.C9137P7;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p320k5.C9402s0;
import p320k5.C9462y6;
import p320k5.EnumC9062H4;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9802X7;
import p329l5.AbstractC9820Z7;
import p329l5.C9714O;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p377r0.C10746h;

/* renamed from: V4.V */
/* loaded from: classes3.dex */
public final class C4949V extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f19886n;

    /* renamed from: o */
    public final /* synthetic */ List f19887o;

    /* renamed from: p */
    public final /* synthetic */ Object f19888p;

    /* renamed from: q */
    public final /* synthetic */ Object f19889q;

    /* renamed from: r */
    public final /* synthetic */ Object f19890r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4949V(List list, Object obj, Object obj2, Object obj3, int i8) {
        super(4);
        this.f19886n = i8;
        this.f19887o = list;
        this.f19889q = obj;
        this.f19888p = obj2;
        this.f19890r = obj3;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f19886n) {
            case 0:
                C0404d c0404d = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                int i8 = (intValue2 & 6) == 0 ? (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2 : intValue2;
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    String str = (String) this.f19887o.get(intValue);
                    c5155q.m8506Y(-1956103189);
                    boolean m9023c = AbstractC5444k.m9023c((String) this.f19889q, str);
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f19888p;
                    boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8520g(str);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C1503m(interfaceC5042c, str);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4912E0.m8165b(str, m9023c, (InterfaceC5040a) m8497O, (C0377o) this.f19890r, c5155q, 0, 0);
                    c5155q.m8536q(false);
                }
                break;
            case 1:
                C0404d c0404d2 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                int i9 = (intValue4 & 6) == 0 ? (c5155q2.m8520g(c0404d2) ? 4 : 2) | intValue4 : intValue4;
                if ((intValue4 & 48) == 0) {
                    i9 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i9 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    EnumC6012u enumC6012u = (EnumC6012u) this.f19887o.get(intValue3);
                    c5155q2.m8506Y(1670085662);
                    boolean contains = ((List) this.f19889q).contains(enumC6012u);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                    C4417r2 m6863e = m6858c.m6863e(AbstractC4219B0.m7373b(c5155q2));
                    C6928a c6928a = contains ? AbstractC6000o.f23812e : null;
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.m3266b(8), 0.0f, c5155q2, 6, 4);
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) this.f19888p;
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5042c2) | c5155q2.m8516e(enumC6012u.ordinal());
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C4155i0(interfaceC5042c2, 7, enumC6012u);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4365h0.m7478c(contains, (InterfaceC5040a) m8497O2, AbstractC6929b.m12224b(-1530438378, new C3979y1(enumC6012u, 7, (Map) this.f19890r), c5155q2), m6856a, false, c6928a, null, null, m6863e, null, null, c5155q2, 384, 3792);
                    c5155q2.m8536q(false);
                }
                break;
            case 2:
                C0404d c0404d3 = (C0404d) obj;
                int intValue5 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue6 = ((Number) obj4).intValue();
                int i10 = (intValue6 & 6) == 0 ? (c5155q3.m8520g(c0404d3) ? 4 : 2) | intValue6 : intValue6;
                if ((intValue6 & 48) == 0) {
                    i10 |= c5155q3.m8516e(intValue5) ? 32 : 16;
                }
                if ((i10 & 147) == 146 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    EnumC2904i2 enumC2904i2 = (EnumC2904i2) ((InterfaceC3207a) this.f19887o).get(intValue5);
                    c5155q3.m8506Y(-768850790);
                    C7503i c7503i = (C7503i) ((Map) ((InterfaceC5122Z) this.f19890r).getValue()).get(enumC2904i2);
                    boolean z8 = enumC2904i2 == ((EnumC2904i2) this.f19889q);
                    c5155q3.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) this.f19888p;
                    boolean m8520g3 = c5155q3.m8520g(interfaceC5042c3) | c5155q3.m8516e(enumC2904i2.ordinal());
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8520g3 || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C4155i0(interfaceC5042c3, 14, enumC2904i2);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC6581D.m11784i(enumC2904i2, c7503i, z8, (InterfaceC5040a) m8497O3, c5155q3, 0);
                    c5155q3.m8536q(false);
                }
                break;
            case 3:
                C0404d c0404d4 = (C0404d) obj;
                int intValue7 = ((Number) obj2).intValue();
                C5155q c5155q4 = (C5155q) obj3;
                int intValue8 = ((Number) obj4).intValue();
                int i11 = (intValue8 & 6) == 0 ? (c5155q4.m8520g(c0404d4) ? 4 : 2) | intValue8 : intValue8;
                if ((intValue8 & 48) == 0) {
                    i11 |= c5155q4.m8516e(intValue7) ? 32 : 16;
                }
                if ((i11 & 147) == 146 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C9203X2 c9203x2 = (C9203X2) ((ArrayList) this.f19887o).get(intValue7);
                    c5155q4.m8506Y(1143309176);
                    c5155q4.m8506Y(-1224400529);
                    C9261d3 c9261d3 = (C9261d3) this.f19889q;
                    boolean m8524i = c5155q4.m8524i(c9261d3) | c5155q4.m8524i(c9203x2);
                    C9137P7 c9137p7 = (C9137P7) this.f19888p;
                    boolean m8520g4 = m8524i | c5155q4.m8520g(c9137p7);
                    Object m8497O4 = c5155q4.m8497O();
                    if (m8520g4 || m8497O4 == C5145l.f20694a) {
                        m8497O4 = new C6412s0(c9261d3, c9203x2, c9137p7, (InterfaceC5122Z) this.f19890r, 1);
                        c5155q4.m8525i0(m8497O4);
                    }
                    c5155q4.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O4, AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), false, null, null, null, AbstractC6929b.m12224b(-1044377483, new C3016L(c9203x2, 22, c9137p7), c5155q4), c5155q4, 805306416, 508);
                    c5155q4.m8536q(false);
                }
                break;
            case 4:
                Object obj5 = (C0404d) obj;
                int intValue9 = ((Number) obj2).intValue();
                C5155q c5155q5 = (C5155q) obj3;
                int intValue10 = ((Number) obj4).intValue();
                int i12 = (intValue10 & 6) == 0 ? (c5155q5.m8520g(obj5) ? 4 : 2) | intValue10 : intValue10;
                if ((intValue10 & 48) == 0) {
                    i12 |= c5155q5.m8516e(intValue9) ? 32 : 16;
                }
                if ((i12 & 147) == 146 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    C9462y6 c9462y6 = (C9462y6) ((ArrayList) this.f19887o).get(intValue9);
                    c5155q5.m8506Y(544389487);
                    long j8 = c9462y6.f39952f;
                    Context context = (Context) this.f19889q;
                    String format = j8 > 0 ? DateFormat.getTimeFormat(context).format(Long.valueOf(c9462y6.f39953g)) : "";
                    C9132P2 m15139h = AbstractC9037E6.m15139h(context, c9462y6);
                    List m2345h0 = AbstractC1148q.m2345h0(c9462y6.f39950d, format);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj6 : m2345h0) {
                        String str2 = (String) obj6;
                        AbstractC5444k.m9025e(str2);
                        if (!AbstractC7049p.m12354c1(str2)) {
                            arrayList.add(obj6);
                        }
                    }
                    String m2306R0 = AbstractC1147p.m2306R0(arrayList, " · ", null, null, 0, null, null, 62);
                    c5155q5.m8506Y(-1633490746);
                    Object obj7 = (C9181U7) this.f19888p;
                    boolean m8520g5 = c5155q5.m8520g(obj7) | c5155q5.m8524i(c9462y6);
                    Object m8497O5 = c5155q5.m8497O();
                    if (m8520g5 || m8497O5 == C5145l.f20694a) {
                        m8497O5 = new C4155i0(obj7, 20, c9462y6);
                        c5155q5.m8525i0(m8497O5);
                    }
                    c5155q5.m8536q(false);
                    AbstractC9802X7.m16003p(m15139h, m2306R0, (InterfaceC5040a) m8497O5, null, null, AbstractC6929b.m12224b(1559923461, new C3979y1(c9462y6, 24, (InterfaceC5122Z) this.f19890r), c5155q5), c5155q5, 196608, 24);
                    c5155q5.m8536q(false);
                }
                break;
            case 5:
                Object obj8 = (C0404d) obj;
                int intValue11 = ((Number) obj2).intValue();
                C5155q c5155q6 = (C5155q) obj3;
                int intValue12 = ((Number) obj4).intValue();
                int i13 = (intValue12 & 6) == 0 ? (c5155q6.m8520g(obj8) ? 4 : 2) | intValue12 : intValue12;
                if ((intValue12 & 48) == 0) {
                    i13 |= c5155q6.m8516e(intValue11) ? 32 : 16;
                }
                if ((i13 & 147) == 146 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    C9132P2 c9132p2 = (C9132P2) this.f19887o.get(intValue11);
                    c5155q6.m8506Y(858843508);
                    c5155q6.m8506Y(-1224400529);
                    Object obj9 = (C9402s0) this.f19889q;
                    boolean m8520g6 = c5155q6.m8520g(obj9);
                    Object obj10 = (C9181U7) this.f19888p;
                    boolean m8520g7 = m8520g6 | c5155q6.m8520g(obj10) | c5155q6.m8520g(c9132p2);
                    EnumC9062H4 enumC9062H4 = (EnumC9062H4) this.f19890r;
                    boolean m8516e = m8520g7 | c5155q6.m8516e(enumC9062H4.ordinal());
                    Object m8497O6 = c5155q6.m8497O();
                    if (m8516e || m8497O6 == C5145l.f20694a) {
                        m8497O6 = new C6412s0(c9132p2, enumC9062H4, obj9, obj10, 2);
                        c5155q6.m8525i0(m8497O6);
                    }
                    c5155q6.m8536q(false);
                    AbstractC9778V1.m15951m(c9132p2, (InterfaceC5040a) m8497O6, AbstractC6079e.m10225p(C7735n.f31624m, 126), null, null, null, null, c5155q6, 384, 504);
                    c5155q6.m8536q(false);
                }
                break;
            default:
                Object obj11 = (C0404d) obj;
                int intValue13 = ((Number) obj2).intValue();
                C5155q c5155q7 = (C5155q) obj3;
                int intValue14 = ((Number) obj4).intValue();
                int i14 = (intValue14 & 6) == 0 ? (c5155q7.m8520g(obj11) ? 4 : 2) | intValue14 : intValue14;
                if ((intValue14 & 48) == 0) {
                    i14 |= c5155q7.m8516e(intValue13) ? 32 : 16;
                }
                if ((i14 & 147) == 146 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    C9132P2 c9132p22 = (C9132P2) this.f19887o.get(intValue13);
                    c5155q7.m8506Y(-1254881072);
                    C7735n c7735n = C7735n.f31624m;
                    float f8 = intValue13 >= 9 ? 200 : 162;
                    AbstractC5148m0 abstractC5148m0 = AbstractC9778V1.f41425c;
                    InterfaceC7738q m10225p = AbstractC6079e.m10225p(c7735n, f8 - (((C9402s0) c5155q7.m8530l(abstractC5148m0)).m15632b() ? 24 : 0));
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i15 = c5155q7.f20740P;
                    InterfaceC5142j0 m8533n = c5155q7.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q7, m10225p);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q7.m8513c0();
                    if (c5155q7.f20739O) {
                        c5155q7.m8532m(interfaceC5040a);
                    } else {
                        c5155q7.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q7, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q7, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q7.f20739O || !AbstractC5444k.m9023c(c5155q7.m8497O(), Integer.valueOf(i15))) {
                        AbstractC10303E.m16437A(i15, c5155q7, i15, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q7, m13360c);
                    C6076b c6076b = C6076b.f24403a;
                    C3617M m6723a = C3617M.m6723a(AbstractC9820Z7.f41702a, 0L, AbstractC3488b.m6368I(124), null, null, AbstractC3488b.m6368I(-7), null, null, 0, AbstractC3488b.m6368I(124), null, 16646013);
                    int i16 = intValue13 + 1;
                    String valueOf = String.valueOf(i16);
                    C9180U6 c9180u6 = (C9180U6) this.f19889q;
                    long m17061c = C10548x.m17061c(0.14f, c9180u6.f38620a);
                    C7730i c7730i = C7723b.f31605s;
                    float f9 = 30;
                    AbstractC4237E3.m7395b(valueOf, AbstractC6075a.m10201l(c6076b.mo590a(c7735n, c7730i), 0.0f, 0.0f, 0.0f, f9, 7), m17061c, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, m6723a, c5155q7, 0, 3456, 53240);
                    AbstractC4237E3.m7395b(String.valueOf(i16), AbstractC6075a.m10201l(c6076b.mo590a(c7735n, c7730i), 0.0f, 0.0f, 0.0f, f9, 7), c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, C3617M.m6723a(m6723a, 0L, 0L, null, null, 0L, null, (C10746h) this.f19888p, 0, 0L, null, 16760831), c5155q7, 0, 3456, 53240);
                    c5155q7.m8506Y(-1633490746);
                    C9181U7 c9181u7 = (C9181U7) this.f19890r;
                    boolean m8520g8 = c5155q7.m8520g(c9181u7) | c5155q7.m8520g(c9132p22);
                    Object m8497O7 = c5155q7.m8497O();
                    Object obj12 = C5145l.f20694a;
                    if (m8520g8 || m8497O7 == obj12) {
                        m8497O7 = new C9714O(c9181u7, c9132p22, 13);
                        c5155q7.m8525i0(m8497O7);
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O7;
                    c5155q7.m8536q(false);
                    InterfaceC7738q m10225p2 = AbstractC6079e.m10225p(c6076b.mo590a(c7735n, C7723b.f31601o), ((C9402s0) c5155q7.m8530l(abstractC5148m0)).m15632b() ? 86 : 110);
                    c5155q7.m8506Y(-1633490746);
                    boolean m8520g9 = c5155q7.m8520g(c9181u7) | c5155q7.m8520g(c9132p22);
                    Object m8497O8 = c5155q7.m8497O();
                    if (m8520g9 || m8497O8 == obj12) {
                        m8497O8 = new C9714O(c9181u7, c9132p22, 14);
                        c5155q7.m8525i0(m8497O8);
                    }
                    c5155q7.m8536q(false);
                    AbstractC9778V1.m15951m(c9132p22, interfaceC5040a2, m10225p2, null, null, null, (InterfaceC5040a) m8497O8, c5155q7, 0, 440);
                    c5155q7.m8536q(true);
                    c5155q7.m8536q(false);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
