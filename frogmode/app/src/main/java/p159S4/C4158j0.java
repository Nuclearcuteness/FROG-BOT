package p159S4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.ArrayList;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p057G4.C1285n;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p109M4.C3018N;
import p121O0.C3220h;
import p137Q0.C3617M;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3891g3;
import p150R4.C3933p0;
import p150R4.C3935p2;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4283O0;
import p162T.AbstractC4362g2;
import p162T.AbstractC4365h0;
import p162T.AbstractC4380k0;
import p162T.AbstractC4439w;
import p162T.C4272L3;
import p162T.C4290Q;
import p162T.C4370i0;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.AbstractC5343e2;
import p193W4.C5359i2;
import p193W4.C5394r1;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p219Z4.C5841y;
import p239b5.C6412s0;
import p247c4.AbstractC6513v;
import p261e0.AbstractC6929b;
import p264e5.AbstractC6990f;
import p266e7.AbstractC7049p;
import p273f5.C7283n1;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9047F7;
import p320k5.C9132P2;
import p320k5.C9137P7;
import p320k5.C9141Q2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9203X2;
import p320k5.C9214Y4;
import p320k5.C9261d3;
import p320k5.C9466z1;
import p320k5.EnumC9062H4;
import p320k5.EnumC9176U2;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9802X7;
import p329l5.AbstractC9820Z7;
import p329l5.AbstractC9834b2;
import p329l5.C9654H2;
import p329l5.C9776V;
import p329l5.C9982r3;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;

/* renamed from: S4.j0 */
/* loaded from: classes3.dex */
public final class C4158j0 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f15457n;

    /* renamed from: o */
    public final /* synthetic */ Object f15458o;

    /* renamed from: p */
    public final /* synthetic */ List f15459p;

    /* renamed from: q */
    public final /* synthetic */ Object f15460q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4158j0(List list, InterfaceC5042c interfaceC5042c, Object obj, int i8) {
        super(4);
        this.f15457n = i8;
        this.f15459p = list;
        this.f15458o = interfaceC5042c;
        this.f15460q = obj;
    }

    /* renamed from: f */
    private final Object m7343f(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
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
            C9214Y4 c9214y4 = (C9214Y4) this.f15459p.get(intValue);
            c5155q.m8506Y(-102965416);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m15938B = AbstractC9778V1.m15938B(0, 2, c5155q, AbstractC6079e.m10225p(c7735n, 112));
            String m8427F = AbstractC5147m.m8427F("Open ", c9214y4.f38838b);
            C3220h m412x = AbstractC0165m.m412x(0, -1633490746, c5155q);
            Object obj6 = (C9181U7) this.f15460q;
            boolean m8520g = c5155q.m8520g(obj6) | c5155q.m8520g(c9214y4);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C4155i0(obj6, 23, c9214y4);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m15938B, false, m8427F, m412x, (InterfaceC5040a) m8497O, 1);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10179e);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC6513v.m11421p(c9214y4.f38840d, c9214y4.f38838b, AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), 142), c5155q, 384);
            C3617M c3617m = AbstractC9820Z7.f41707f;
            C9180U6 c9180u6 = (C9180U6) this.f15458o;
            AbstractC4237E3.m7395b(c9214y4.f38838b, AbstractC6075a.m10201l(c7735n, 0.0f, 5, 0.0f, 0.0f, 13), c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, c3617m, c5155q, 48, 1575984, 55288);
            C5155q c5155q2 = c5155q;
            c5155q2.m8506Y(-505760182);
            String str = c9214y4.f38839c;
            if (!AbstractC7049p.m12354c1(str)) {
                AbstractC4237E3.m7395b(str, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC9820Z7.f41708g, c5155q2, 0, 1575984, 55290);
                c5155q2 = c5155q2;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, false);
        }
        return C0900B.f3255a;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        long j8;
        C3617M c3617m;
        long j9;
        long j10;
        boolean z8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z9;
        Object obj5;
        int i14;
        int i15;
        int i16;
        boolean z10;
        Object obj6;
        int i17;
        Integer seasonYear;
        int i18;
        int i19;
        String str;
        C9132P2 c9132p2;
        C7735n c7735n = C7735n.f31624m;
        int i20 = 1;
        C0900B c0900b = C0900B.f3255a;
        C5112U c5112u = C5145l.f20694a;
        Object obj7 = this.f15458o;
        Object obj8 = this.f15460q;
        List list = this.f15459p;
        int i21 = 6;
        switch (this.f15457n) {
            case 0:
                C0404d c0404d = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i8 = intValue2 | (c5155q.m8520g(c0404d) ? 4 : 2);
                } else {
                    i8 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    EnumC4098O0 enumC4098O0 = (EnumC4098O0) ((ArrayList) list).get(intValue);
                    c5155q.m8506Y(-483873901);
                    boolean z11 = enumC4098O0 == ((EnumC4098O0) obj8);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    String str2 = enumC4098O0.f15032m;
                    C3617M c3617m2 = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n;
                    C4871t c4871t = z11 ? C4871t.f19475v : C4871t.f19472s;
                    if (z11) {
                        c5155q.m8506Y(-431240508);
                        j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16769b;
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-431238677);
                        j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s;
                        c5155q.m8536q(false);
                    }
                    long m6864f = m6858c.m6864f(j8);
                    float f8 = 16;
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 6, 4), AbstractC1523g.m3266b(f8));
                    if (z11) {
                        c5155q.m8506Y(-431229246);
                        c3617m = c3617m2;
                        j9 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                        c5155q.m8536q(false);
                    } else {
                        c3617m = c3617m2;
                        c5155q.m8506Y(-431227230);
                        j9 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p;
                        c5155q.m8536q(false);
                    }
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m6858c.m6859a(j9), AbstractC10513V.f44630a);
                    float f9 = 1;
                    if (z11) {
                        c5155q.m8506Y(-431222334);
                        j10 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-431220318);
                        j10 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16745A;
                        c5155q.m8536q(false);
                    }
                    InterfaceC7738q m16044K = AbstractC10102f.m16044K(m10176b, f9, j10, AbstractC1523g.m3266b(f8));
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj7;
                    boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8516e(enumC4098O0.ordinal());
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == c5112u) {
                        z8 = false;
                        m8497O = new C4155i0(interfaceC5042c, false ? 1 : 0, enumC4098O0);
                        c5155q.m8525i0(m8497O);
                    } else {
                        z8 = false;
                    }
                    c5155q.m8536q(z8);
                    AbstractC4237E3.m7395b(str2, AbstractC6075a.m10198i(AbstractC6065a.m10179e(m16044K, false, null, null, (InterfaceC5040a) m8497O, 7), 14, 7), m6864f, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 0, 65496);
                    c5155q.m8536q(false);
                }
                return c0900b;
            case 1:
                C0404d c0404d2 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i9 = intValue4 | (c5155q2.m8520g(c0404d2) ? 4 : 2);
                } else {
                    i9 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i9 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i9 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C5359i2 c5359i2 = (C5359i2) list.get(intValue3);
                    c5155q2.m8506Y(-1600321630);
                    String m8442m = AbstractC5147m.m8442m(c5359i2.f21755a, AbstractC5444k.m9023c(c5359i2.f21757c, "web") ? " ↗" : "");
                    boolean equals = c5359i2.equals((C5359i2) obj8);
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj7;
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5042c2) | c5155q2.m8520g(c5359i2);
                    Object m8497O2 = c5155q2.m8497O();
                    Object obj9 = m8497O2;
                    if (m8520g2 || m8497O2 == c5112u) {
                        C4155i0 c4155i0 = new C4155i0(interfaceC5042c2, 2, c5359i2);
                        c5155q2.m8525i0(c4155i0);
                        obj9 = c4155i0;
                    }
                    c5155q2.m8536q(false);
                    AbstractC5343e2.m8819d(0, (InterfaceC5040a) obj9, c5155q2, m8442m, equals);
                    c5155q2.m8536q(false);
                }
                return c0900b;
            case 2:
                C0404d c0404d3 = (C0404d) obj;
                int intValue5 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue6 = ((Number) obj4).intValue();
                if ((intValue6 & 6) == 0) {
                    i10 = intValue6 | (c5155q3.m8520g(c0404d3) ? 4 : 2);
                } else {
                    i10 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    i10 |= c5155q3.m8516e(intValue5) ? 32 : 16;
                }
                if ((i10 & 147) == 146 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C1285n c1285n = (C1285n) list.get(intValue5);
                    c5155q3.m8506Y(1289669948);
                    InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                    c5155q3.m8506Y(-1746271574);
                    C5841y c5841y = (C5841y) obj8;
                    String str3 = (String) obj7;
                    boolean m8524i = c5155q3.m8524i(c5841y) | c5155q3.m8520g(c1285n) | c5155q3.m8520g(str3);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8524i || m8497O3 == c5112u) {
                        m8497O3 = new C5394r1(c5841y, c1285n, str3, i20);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4283O0.m7420b(AbstractC6065a.m10179e(m10214e, false, null, null, (InterfaceC5040a) m8497O3, 7), null, null, null, AbstractC6929b.m12224b(939134743, new C3933p0(5, c1285n), c5155q3), c5155q3, 196608, 30);
                    c5155q3.m8536q(false);
                }
                return c0900b;
            case 3:
                C0404d c0404d4 = (C0404d) obj;
                int intValue7 = ((Number) obj2).intValue();
                C5155q c5155q4 = (C5155q) obj3;
                int intValue8 = ((Number) obj4).intValue();
                if ((intValue8 & 6) == 0) {
                    i11 = intValue8 | (c5155q4.m8520g(c0404d4) ? 4 : 2);
                } else {
                    i11 = intValue8;
                }
                if ((intValue8 & 48) == 0) {
                    i11 |= c5155q4.m8516e(intValue7) ? 32 : 16;
                }
                if ((i11 & 147) == 146 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    String str4 = (String) list.get(intValue7);
                    c5155q4.m8506Y(-1499941740);
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q4);
                    C4290Q m6862d = m6858c2.m6862d(AbstractC4439w.m7515a(c5155q4));
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c2, AbstractC1523g.m3266b(8), 0.0f, c5155q4, 6, 4);
                    c5155q4.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) obj7;
                    boolean m8520g3 = c5155q4.m8520g(interfaceC5042c3) | c5155q4.m8520g(str4);
                    Object m8497O4 = c5155q4.m8497O();
                    Object obj10 = m8497O4;
                    if (m8520g3 || m8497O4 == c5112u) {
                        C3891g3 c3891g3 = new C3891g3(2, str4, interfaceC5042c3);
                        c5155q4.m8525i0(c3891g3);
                        obj10 = c3891g3;
                    }
                    c5155q4.m8536q(false);
                    AbstractC4365h0.m7476a((InterfaceC5040a) obj10, AbstractC6929b.m12224b(1447675116, new C3018N(str4, 11), c5155q4), m6856a, false, AbstractC6990f.f28150l, AbstractC6929b.m12224b(1777289456, new C3935p2(str4, (InterfaceC5042c) obj8), c5155q4), null, m6862d, null, null, c5155q4, 221232, 1864);
                    c5155q4.m8536q(false);
                }
                return c0900b;
            case 4:
                C0404d c0404d5 = (C0404d) obj;
                int intValue9 = ((Number) obj2).intValue();
                C5155q c5155q5 = (C5155q) obj3;
                int intValue10 = ((Number) obj4).intValue();
                if ((intValue10 & 6) == 0) {
                    i12 = intValue10 | (c5155q5.m8520g(c0404d5) ? 4 : 2);
                } else {
                    i12 = intValue10;
                }
                if ((intValue10 & 48) == 0) {
                    i12 |= c5155q5.m8516e(intValue9) ? 32 : 16;
                }
                if ((i12 & 147) == 146 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    C7283n1 c7283n1 = (C7283n1) list.get(intValue9);
                    c5155q5.m8506Y(-2135546231);
                    String str5 = c7283n1.f29687c;
                    c5155q5.m8506Y(-1746271574);
                    InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) obj7;
                    boolean m8520g4 = c5155q5.m8520g(interfaceC5042c4) | c5155q5.m8524i(c7283n1);
                    Object m8497O5 = c5155q5.m8497O();
                    Object obj11 = m8497O5;
                    if (m8520g4 || m8497O5 == c5112u) {
                        C5394r1 c5394r1 = new C5394r1(interfaceC5042c4, c7283n1, (InterfaceC5122Z) obj8, 3);
                        c5155q5.m8525i0(c5394r1);
                        obj11 = c5394r1;
                    }
                    c5155q5.m8536q(false);
                    AbstractC6569A.m11668s(str5, c7283n1.f29686b, (InterfaceC5040a) obj11, null, null, c5155q5, 0, 24);
                    c5155q5.m8536q(false);
                }
                return c0900b;
            case 5:
                C0404d c0404d6 = (C0404d) obj;
                int intValue11 = ((Number) obj2).intValue();
                C5155q c5155q6 = (C5155q) obj3;
                int intValue12 = ((Number) obj4).intValue();
                if ((intValue12 & 6) == 0) {
                    i13 = intValue12 | (c5155q6.m8520g(c0404d6) ? 4 : 2);
                } else {
                    i13 = intValue12;
                }
                if ((intValue12 & 48) == 0) {
                    i13 |= c5155q6.m8516e(intValue11) ? 32 : 16;
                }
                if ((i13 & 147) == 146 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    int intValue13 = ((Number) list.get(intValue11)).intValue();
                    c5155q6.m8506Y(1555854695);
                    int i22 = intValue13 * 100;
                    String str6 = (i22 + 1) + "–" + Math.min(((C9132P2) obj8).f38357h, i22 + 100);
                    C5130d0 c5130d0 = (C5130d0) obj7;
                    boolean z12 = c5130d0.m8389f() == intValue13;
                    c5155q6.m8506Y(-1633490746);
                    boolean m8520g5 = c5155q6.m8520g(c5130d0) | c5155q6.m8516e(intValue13);
                    Object m8497O6 = c5155q6.m8497O();
                    if (m8520g5 || m8497O6 == c5112u) {
                        z9 = false;
                        C9776V c9776v = new C9776V(intValue13, c5130d0, 0);
                        c5155q6.m8525i0(c9776v);
                        obj5 = c9776v;
                    } else {
                        z9 = false;
                        obj5 = m8497O6;
                    }
                    c5155q6.m8536q(z9);
                    AbstractC9778V1.m15941c(str6, z12, (InterfaceC5040a) obj5, null, 0, c5155q6, 0, 24);
                    c5155q6.m8536q(z9);
                }
                return c0900b;
            case 6:
                C0511s c0511s = (C0511s) obj;
                int intValue14 = ((Number) obj2).intValue();
                C5155q c5155q7 = (C5155q) obj3;
                int intValue15 = ((Number) obj4).intValue();
                if ((intValue15 & 6) == 0) {
                    i14 = intValue15 | (c5155q7.m8520g(c0511s) ? 4 : 2);
                } else {
                    i14 = intValue15;
                }
                if ((intValue15 & 48) == 0) {
                    i14 |= c5155q7.m8516e(intValue14) ? 32 : 16;
                }
                if ((i14 & 147) == 146 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    C9132P2 c9132p22 = (C9132P2) list.get(intValue14);
                    c5155q7.m8506Y(1958427415);
                    c5155q7.m8506Y(-1746271574);
                    C9193W1 c9193w1 = (C9193W1) obj8;
                    C9181U7 c9181u7 = (C9181U7) obj7;
                    boolean m8520g6 = c5155q7.m8520g(c9193w1) | c5155q7.m8520g(c9132p22) | c5155q7.m8520g(c9181u7);
                    Object m8497O7 = c5155q7.m8497O();
                    Object obj12 = m8497O7;
                    if (m8520g6 || m8497O7 == c5112u) {
                        C5394r1 c5394r12 = new C5394r1(c9193w1, c9132p22, c9181u7, 4);
                        c5155q7.m8525i0(c5394r12);
                        obj12 = c5394r12;
                    }
                    c5155q7.m8536q(false);
                    AbstractC9778V1.m15951m(c9132p22, (InterfaceC5040a) obj12, AbstractC6079e.m10214e(c7735n, 1.0f), null, null, null, null, c5155q7, 384, 504);
                    c5155q7.m8536q(false);
                }
                return c0900b;
            case 7:
                C0404d c0404d7 = (C0404d) obj;
                int intValue16 = ((Number) obj2).intValue();
                C5155q c5155q8 = (C5155q) obj3;
                int intValue17 = ((Number) obj4).intValue();
                if ((intValue17 & 6) == 0) {
                    i15 = intValue17 | (c5155q8.m8520g(c0404d7) ? 4 : 2);
                } else {
                    i15 = intValue17;
                }
                if ((intValue17 & 48) == 0) {
                    i15 |= c5155q8.m8516e(intValue16) ? 32 : 16;
                }
                if ((i15 & 147) == 146 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    EnumC9062H4 enumC9062H4 = (EnumC9062H4) ((ArrayList) list).get(intValue16);
                    c5155q8.m8506Y(85696062);
                    String m15198a = enumC9062H4.m15198a();
                    boolean z13 = enumC9062H4 == ((EnumC9062H4) obj8);
                    c5155q8.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) obj7;
                    boolean m8520g7 = c5155q8.m8520g(interfaceC5042c5) | c5155q8.m8516e(enumC9062H4.ordinal());
                    Object m8497O8 = c5155q8.m8497O();
                    if (m8520g7 || m8497O8 == c5112u) {
                        m8497O8 = new C4155i0(interfaceC5042c5, 16, enumC9062H4);
                        c5155q8.m8525i0(m8497O8);
                    }
                    c5155q8.m8536q(false);
                    AbstractC9778V1.m15941c(m15198a, z13, (InterfaceC5040a) m8497O8, null, 0, c5155q8, 0, 24);
                    c5155q8.m8536q(false);
                }
                return c0900b;
            case 8:
                C0404d c0404d8 = (C0404d) obj;
                int intValue18 = ((Number) obj2).intValue();
                C5155q c5155q9 = (C5155q) obj3;
                int intValue19 = ((Number) obj4).intValue();
                if ((intValue19 & 6) == 0) {
                    i16 = intValue19 | (c5155q9.m8520g(c0404d8) ? 4 : 2);
                } else {
                    i16 = intValue19;
                }
                if ((intValue19 & 48) == 0) {
                    i16 |= c5155q9.m8516e(intValue18) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    C9137P7 c9137p7 = (C9137P7) list.get(intValue18);
                    c5155q9.m8506Y(-1447213792);
                    InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(c7735n, 1.0f);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q9, 48);
                    int i23 = c5155q9.f20740P;
                    InterfaceC5142j0 m8533n = c5155q9.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q9, m10214e2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q9.m8513c0();
                    if (c5155q9.f20739O) {
                        c5155q9.m8532m(c1388j);
                    } else {
                        c5155q9.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q9, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q9, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q9.f20739O || !AbstractC5444k.m9023c(c5155q9.m8497O(), Integer.valueOf(i23))) {
                        AbstractC10303E.m16437A(i23, c5155q9, i23, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q9, m13360c);
                    String str7 = c9137p7.f38386c;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    AbstractC4237E3.m7395b(str7, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, null, c5155q9, 0, 3120, 120828);
                    c5155q9.m8506Y(-1746271574);
                    C9261d3 c9261d3 = (C9261d3) obj8;
                    C9203X2 c9203x2 = (C9203X2) obj7;
                    boolean m8524i2 = c5155q9.m8524i(c9261d3) | c5155q9.m8524i(c9203x2) | c5155q9.m8520g(c9137p7);
                    Object m8497O9 = c5155q9.m8497O();
                    if (m8524i2 || m8497O9 == c5112u) {
                        z10 = false;
                        C9982r3 c9982r3 = new C9982r3(c9261d3, c9203x2, c9137p7, 0);
                        c5155q9.m8525i0(c9982r3);
                        obj6 = c9982r3;
                    } else {
                        z10 = false;
                        obj6 = m8497O9;
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj6;
                    c5155q9.m8536q(z10);
                    AbstractC4362g2.m7468c(interfaceC5040a, null, intValue18 > 0, null, AbstractC9834b2.f41807l, c5155q9, 196608, 26);
                    c5155q9.m8506Y(-1746271574);
                    boolean m8524i3 = c5155q9.m8524i(c9261d3) | c5155q9.m8524i(c9203x2) | c5155q9.m8520g(c9137p7);
                    Object m8497O10 = c5155q9.m8497O();
                    Object obj13 = m8497O10;
                    if (m8524i3 || m8497O10 == c5112u) {
                        C9982r3 c9982r32 = new C9982r3(c9261d3, c9203x2, c9137p7, 1);
                        c5155q9.m8525i0(c9982r32);
                        obj13 = c9982r32;
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj13;
                    c5155q9.m8536q(false);
                    AbstractC4362g2.m7468c(interfaceC5040a2, null, intValue18 < AbstractC1148q.m2344g0(c9203x2.f38790c), null, AbstractC9834b2.f41808m, c5155q9, 196608, 26);
                    c5155q9.m8506Y(-1746271574);
                    boolean m8524i4 = c5155q9.m8524i(c9261d3) | c5155q9.m8524i(c9203x2) | c5155q9.m8520g(c9137p7);
                    Object m8497O11 = c5155q9.m8497O();
                    Object obj14 = m8497O11;
                    if (m8524i4 || m8497O11 == c5112u) {
                        C9982r3 c9982r33 = new C9982r3(c9261d3, c9203x2, c9137p7, 2);
                        c5155q9.m8525i0(c9982r33);
                        obj14 = c9982r33;
                    }
                    c5155q9.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) obj14, null, false, null, AbstractC9834b2.f41809n, c5155q9, 196608, 30);
                    c5155q9.m8536q(true);
                    c5155q9.m8536q(false);
                }
                return c0900b;
            case 9:
                C0404d c0404d9 = (C0404d) obj;
                int intValue20 = ((Number) obj2).intValue();
                C5155q c5155q10 = (C5155q) obj3;
                int intValue21 = ((Number) obj4).intValue();
                if ((6 & intValue21) == 0) {
                    i17 = intValue21 | (c5155q10.m8520g(c0404d9) ? 4 : 2);
                } else {
                    i17 = intValue21;
                }
                if ((intValue21 & 48) == 0) {
                    i17 |= c5155q10.m8516e(intValue20) ? 32 : 16;
                }
                if ((i17 & 147) == 146 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    Media media = (Media) list.get(intValue20);
                    c5155q10.m8506Y(1694463894);
                    C4148g c4148g = (C4148g) obj8;
                    String str8 = (String) c4148g.m7333b().get(Integer.valueOf(media.getId()));
                    if (str8 == null) {
                        str8 = media.getTitle().getPreferred();
                    }
                    FuzzyDate startDate = media.getStartDate();
                    if (startDate == null || (seasonYear = startDate.getYear()) == null) {
                        seasonYear = media.getSeasonYear();
                    }
                    int i24 = c4148g.f15387h;
                    boolean m7270i = AbstractC4092M0.m7270i(i24, media);
                    boolean z14 = !m7270i;
                    String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str8, seasonYear != null ? seasonYear.toString() : null, !m7270i ? "SOON" : null}), " · ", null, null, 0, null, null, 62);
                    boolean z15 = media.getId() == i24;
                    c5155q10.m8506Y(-1746271574);
                    C4077H0 c4077h0 = (C4077H0) obj7;
                    boolean m8522h = c5155q10.m8522h(z14) | c5155q10.m8524i(c4077h0) | c5155q10.m8524i(media);
                    Object m8497O12 = c5155q10.m8497O();
                    Object obj15 = m8497O12;
                    if (m8522h || m8497O12 == c5112u) {
                        C9654H2 c9654h2 = new C9654H2(z14, c4077h0, media, i20);
                        c5155q10.m8525i0(c9654h2);
                        obj15 = c9654h2;
                    }
                    c5155q10.m8536q(false);
                    AbstractC9778V1.m15941c(m2306R0, z15, (InterfaceC5040a) obj15, null, 0, c5155q10, 0, 24);
                    c5155q10.m8536q(false);
                }
                return c0900b;
            case 10:
                return m7343f(obj, obj2, obj3, obj4);
            case 11:
                C0404d c0404d10 = (C0404d) obj;
                int intValue22 = ((Number) obj2).intValue();
                C5155q c5155q11 = (C5155q) obj3;
                int intValue23 = ((Number) obj4).intValue();
                if ((intValue23 & 6) == 0) {
                    i18 = intValue23 | (c5155q11.m8520g(c0404d10) ? 4 : 2);
                } else {
                    i18 = intValue23;
                }
                if ((intValue23 & 48) == 0) {
                    i18 |= c5155q11.m8516e(intValue22) ? 32 : 16;
                }
                if ((i18 & 147) == 146 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    EnumC9176U2 enumC9176U2 = (EnumC9176U2) list.get(intValue22);
                    c5155q11.m8506Y(-344378817);
                    String str9 = enumC9176U2.f38600m;
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj8;
                    boolean z16 = enumC9176U2 == ((EnumC9176U2) interfaceC5122Z.getValue());
                    c5155q11.m8506Y(-1746271574);
                    boolean m8520g8 = c5155q11.m8520g(interfaceC5122Z) | c5155q11.m8516e(enumC9176U2.ordinal());
                    Object m8497O13 = c5155q11.m8497O();
                    Object obj16 = m8497O13;
                    if (m8520g8 || m8497O13 == c5112u) {
                        C5394r1 c5394r13 = new C5394r1(enumC9176U2, (InterfaceC5122Z) obj7, interfaceC5122Z, i21);
                        c5155q11.m8525i0(c5394r13);
                        obj16 = c5394r13;
                    }
                    c5155q11.m8536q(false);
                    AbstractC9778V1.m15941c(str9, z16, (InterfaceC5040a) obj16, null, 0, c5155q11, 0, 24);
                    c5155q11.m8536q(false);
                }
                return c0900b;
            default:
                C0404d c0404d11 = (C0404d) obj;
                int intValue24 = ((Number) obj2).intValue();
                C5155q c5155q12 = (C5155q) obj3;
                int intValue25 = ((Number) obj4).intValue();
                if ((intValue25 & 6) == 0) {
                    i19 = intValue25 | (c5155q12.m8520g(c0404d11) ? 4 : 2);
                } else {
                    i19 = intValue25;
                }
                if ((intValue25 & 48) == 0) {
                    i19 |= c5155q12.m8516e(intValue24) ? 32 : 16;
                }
                if ((i19 & 147) == 146 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    C9141Q2 c9141q2 = (C9141Q2) list.get(intValue24);
                    c5155q12.m8506Y(131781763);
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    C9047F7 c9047f7 = (C9047F7) obj8;
                    String m8444o = AbstractC5147m.m8444o("server:", c9047f7.f37878a, ":", c9141q2.f38400a);
                    String str10 = c9141q2.f38403d ? "FOLDER" : "AUDIO";
                    String str11 = c9141q2.f38405f;
                    if (str11.length() <= 0) {
                        str11 = null;
                    }
                    if (str11 != null) {
                        StringBuilder m518s = AbstractC0203L.m518s(str11, "#frog-library=");
                        m518s.append(c9047f7.f37878a);
                        str = m518s.toString();
                    } else {
                        str = null;
                    }
                    String str12 = str == null ? "" : str;
                    String str13 = c9141q2.f38401b;
                    String str14 = c9141q2.f38402c;
                    C9132P2 m15708h = C9466z1.m15708h(m8444o, str13, str10, str14, str12, c9141q2.f38404e, c9047f7.f37880c, 0, 0, null, 896);
                    String str15 = AbstractC7049p.m12354c1(str14) ? c9141q2.f38406g : str14;
                    c5155q12.m8506Y(-1224400529);
                    C9181U7 c9181u72 = (C9181U7) obj7;
                    boolean m8520g9 = c5155q12.m8520g(c9141q2) | c5155q12.m8520g(c9181u72) | c5155q12.m8520g(c9047f7) | c5155q12.m8520g(m15708h);
                    Object m8497O14 = c5155q12.m8497O();
                    if (m8520g9 || m8497O14 == c5112u) {
                        c9132p2 = m15708h;
                        m8497O14 = new C6412s0(c9141q2, c9181u72, c9047f7, c9132p2, 3);
                        c5155q12.m8525i0(m8497O14);
                    } else {
                        c9132p2 = m15708h;
                    }
                    c5155q12.m8536q(false);
                    AbstractC9802X7.m16003p(c9132p2, str15, (InterfaceC5040a) m8497O14, null, null, null, c5155q12, 0, 56);
                    c5155q12.m8536q(false);
                }
                return c0900b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4158j0(List list, Object obj, Object obj2, int i8) {
        super(4);
        this.f15457n = i8;
        this.f15459p = list;
        this.f15460q = obj;
        this.f15458o = obj2;
    }
}
