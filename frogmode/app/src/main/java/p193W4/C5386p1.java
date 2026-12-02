package p193W4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p100L4.C2792A;
import p129P.AbstractC3488b;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3891g3;
import p150R4.C3964v1;
import p159S4.C4155i0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4365h0;
import p162T.AbstractC4439w;
import p162T.C4290Q;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p222a.AbstractC5852a;
import p261e0.AbstractC6929b;
import p264e5.AbstractC6990f;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9778V1;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p437y4.C12173T1;

/* renamed from: W4.p1 */
/* loaded from: classes3.dex */
public final class C5386p1 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f21898n;

    /* renamed from: o */
    public final /* synthetic */ List f21899o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f21900p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5386p1(int i8, InterfaceC5042c interfaceC5042c, List list) {
        super(4);
        this.f21898n = i8;
        this.f21899o = list;
        this.f21900p = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        switch (this.f21898n) {
            case 0:
                Object obj5 = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i8 = (c5155q.m8520g(obj5) ? 4 : 2) | intValue2;
                } else {
                    i8 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C5411w c5411w = (C5411w) this.f21899o.get(intValue);
                    c5155q.m8506Y(-1490985363);
                    C7735n c7735n = C7735n.f31624m;
                    float f8 = 12;
                    float f9 = 3;
                    float f10 = 8;
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), f8, f9), AbstractC5852a.m9662a(f10));
                    long m17061c = C10548x.m17061c(0.7f, AbstractC5343e2.f21675b);
                    C2792A c2792a = AbstractC10513V.f44630a;
                    long j8 = AbstractC5343e2.f21674a;
                    InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, m17061c, c2792a), 1, C10548x.m17061c(0.22f, j8), AbstractC5852a.m9662a(f10));
                    c5155q.m8506Y(-1633490746);
                    Object obj6 = this.f21900p;
                    boolean m8520g = c5155q.m8520g(obj6) | c5155q.m8520g(c5411w);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C4155i0(obj6, 3, c5411w);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m16044K, false, null, null, (InterfaceC5040a) m8497O, 7), f8, 13);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                    int i14 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q, i14, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n, f9), 20), j8, c2792a), c5155q, 6);
                    AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10225p(c7735n, f8));
                    String str = c5411w.f22017a;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    AbstractC4237E3.m7395b(str, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), C10548x.f44717e, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q, 384, 3120, 120824);
                    AbstractC4237E3.m7395b("READ ↗", null, j8, AbstractC3488b.m6368I(11), C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 200070, 0, 131026);
                    c5155q.m8536q(true);
                    c5155q.m8536q(false);
                }
                return C0900B.f3255a;
            case 1:
                C0404d c0404d = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i9 = (c5155q2.m8520g(c0404d) ? 4 : 2) | intValue4;
                } else {
                    i9 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i9 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i9 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C5399s2 c5399s2 = (C5399s2) this.f21899o.get(intValue3);
                    c5155q2.m8506Y(-1641498968);
                    C5379n2 c5379n2 = c5399s2.f21973a;
                    String str2 = c5399s2.f21975c.f22017a + "  •  " + c5399s2.f21974b.f21755a;
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = this.f21900p;
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5042c) | c5155q2.m8524i(c5399s2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C5390q1(interfaceC5042c, c5399s2, 0);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC5343e2.m8823h(c5379n2, str2, (InterfaceC5040a) m8497O2, c5155q2, 0);
                    c5155q2.m8536q(false);
                }
                return C0900B.f3255a;
            case 2:
                C0404d c0404d2 = (C0404d) obj;
                int intValue5 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue6 = ((Number) obj4).intValue();
                if ((intValue6 & 6) == 0) {
                    i10 = (c5155q3.m8520g(c0404d2) ? 4 : 2) | intValue6;
                } else {
                    i10 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    i10 |= c5155q3.m8516e(intValue5) ? 32 : 16;
                }
                if ((i10 & 147) == 146 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C5399s2 c5399s22 = (C5399s2) this.f21899o.get(intValue5);
                    c5155q3.m8506Y(1826956541);
                    C5379n2 c5379n22 = c5399s22.f21973a;
                    String str3 = c5399s22.f21975c.f22017a + "  •  " + c5399s22.f21974b.f21755a;
                    c5155q3.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = this.f21900p;
                    boolean m8520g3 = c5155q3.m8520g(interfaceC5042c2) | c5155q3.m8524i(c5399s22);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8520g3 || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C5390q1(interfaceC5042c2, c5399s22, 1);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC5343e2.m8823h(c5379n22, str3, (InterfaceC5040a) m8497O3, c5155q3, 0);
                    c5155q3.m8536q(false);
                }
                return C0900B.f3255a;
            case 3:
                C0404d c0404d3 = (C0404d) obj;
                int intValue7 = ((Number) obj2).intValue();
                C5155q c5155q4 = (C5155q) obj3;
                int intValue8 = ((Number) obj4).intValue();
                if ((intValue8 & 6) == 0) {
                    i11 = (c5155q4.m8520g(c0404d3) ? 4 : 2) | intValue8;
                } else {
                    i11 = intValue8;
                }
                if ((intValue8 & 48) == 0) {
                    i11 |= c5155q4.m8516e(intValue7) ? 32 : 16;
                }
                if ((i11 & 147) == 146 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C5379n2 c5379n23 = (C5379n2) this.f21899o.get(intValue7);
                    c5155q4.m8506Y(1452965314);
                    String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2326l1(c5379n23.f21850g, 2), " / ", null, null, 0, null, null, 62);
                    c5155q4.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c3 = this.f21900p;
                    boolean m8520g4 = c5155q4.m8520g(interfaceC5042c3) | c5155q4.m8524i(c5379n23);
                    Object m8497O4 = c5155q4.m8497O();
                    if (m8520g4 || m8497O4 == C5145l.f20694a) {
                        m8497O4 = new C4155i0(interfaceC5042c3, 4, c5379n23);
                        c5155q4.m8525i0(m8497O4);
                    }
                    c5155q4.m8536q(false);
                    AbstractC5343e2.m8823h(c5379n23, m2306R0, (InterfaceC5040a) m8497O4, c5155q4, 0);
                    c5155q4.m8536q(false);
                }
                return C0900B.f3255a;
            case 4:
                C0404d c0404d4 = (C0404d) obj;
                int intValue9 = ((Number) obj2).intValue();
                C5155q c5155q5 = (C5155q) obj3;
                int intValue10 = ((Number) obj4).intValue();
                if ((intValue10 & 6) == 0) {
                    i12 = (c5155q5.m8520g(c0404d4) ? 4 : 2) | intValue10;
                } else {
                    i12 = intValue10;
                }
                if ((intValue10 & 48) == 0) {
                    i12 |= c5155q5.m8516e(intValue9) ? 32 : 16;
                }
                if ((i12 & 147) == 146 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    C12173T1 c12173t1 = (C12173T1) this.f21899o.get(intValue9);
                    c5155q5.m8506Y(650463111);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q5);
                    C4290Q m6862d = m6858c.m6862d(AbstractC4439w.m7515a(c5155q5));
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.m3266b(8), 0.0f, c5155q5, 6, 4);
                    c5155q5.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c4 = this.f21900p;
                    boolean m8520g5 = c5155q5.m8520g(interfaceC5042c4) | c5155q5.m8520g(c12173t1);
                    Object m8497O5 = c5155q5.m8497O();
                    if (m8520g5 || m8497O5 == C5145l.f20694a) {
                        m8497O5 = new C4155i0(interfaceC5042c4, 12, c12173t1);
                        c5155q5.m8525i0(m8497O5);
                    }
                    c5155q5.m8536q(false);
                    AbstractC4365h0.m7476a((InterfaceC5040a) m8497O5, AbstractC6929b.m12224b(1117844476, new C3964v1(11, c12173t1), c5155q5), m6856a, false, AbstractC6990f.f28149k, null, null, m6862d, null, null, c5155q5, 24624, 1896);
                    c5155q5.m8536q(false);
                }
                return C0900B.f3255a;
            default:
                Object obj7 = (C0404d) obj;
                int intValue11 = ((Number) obj2).intValue();
                C5155q c5155q6 = (C5155q) obj3;
                int intValue12 = ((Number) obj4).intValue();
                if ((intValue12 & 6) == 0) {
                    i13 = (c5155q6.m8520g(obj7) ? 4 : 2) | intValue12;
                } else {
                    i13 = intValue12;
                }
                if ((intValue12 & 48) == 0) {
                    i13 |= c5155q6.m8516e(intValue11) ? 32 : 16;
                }
                if ((i13 & 147) == 146 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    String str4 = (String) this.f21899o.get(intValue11);
                    c5155q6.m8506Y(771341126);
                    c5155q6.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c5 = this.f21900p;
                    boolean m8520g6 = c5155q6.m8520g(interfaceC5042c5) | c5155q6.m8520g(str4);
                    Object m8497O6 = c5155q6.m8497O();
                    if (m8520g6 || m8497O6 == C5145l.f20694a) {
                        m8497O6 = new C3891g3(4, str4, interfaceC5042c5);
                        c5155q6.m8525i0(m8497O6);
                    }
                    c5155q6.m8536q(false);
                    AbstractC9778V1.m15941c(str4, false, (InterfaceC5040a) m8497O6, null, 0, c5155q6, 48, 24);
                    c5155q6.m8536q(false);
                }
                return C0900B.f3255a;
        }
    }
}
