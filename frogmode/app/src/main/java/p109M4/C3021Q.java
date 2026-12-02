package p109M4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.List;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p100L4.EnumC2807F;
import p100L4.EnumC2950x;
import p129P.AbstractC3488b;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3880e2;
import p159S4.AbstractC4167m0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4288P1;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p175U4.AbstractC4778c;
import p175U4.C4770F;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5392r;
import p193W4.AbstractC5396s;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p239b5.C6367S;
import p239b5.C6371W;
import p241b7.AbstractC6437i;
import p257d5.AbstractC6866d;
import p261e0.AbstractC6929b;
import p264e5.AbstractC6988e;
import p273f5.AbstractC7277l1;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9834b2;
import p329l5.AbstractC9844c2;
import p329l5.AbstractC9864e2;
import p329l5.AbstractC9873f2;
import p329l5.C9718O3;
import p329l5.C9935m1;
import p329l5.C9990s2;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;
import p442z0.AbstractC12295c;

/* renamed from: M4.Q */
/* loaded from: classes3.dex */
public final class C3021Q implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f10887m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f10888n;

    public /* synthetic */ C3021Q(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f10887m = i8;
        this.f10888n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = 8;
        int i9 = 21;
        int i10 = 24;
        C5112U c5112u = C5145l.f20694a;
        int i11 = 0;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f10888n;
        int i12 = 2;
        switch (this.f10887m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    AbstractC4237E3.m7395b(AbstractC0203L.m511l(((String) interfaceC5122Z.getValue()).length(), "/2000 characters"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    EnumC2807F enumC2807F = (EnumC2807F) interfaceC5122Z.getValue();
                    c5155q2.m8506Y(5004770);
                    boolean m8520g = c5155q2.m8520g(interfaceC5122Z);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == c5112u) {
                        m8497O = new C3880e2(7, interfaceC5122Z);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4167m0.m7360q(enumC2807F, (InterfaceC5040a) m8497O, c5155q2, 0);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q3);
                    C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q3));
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q3, 6, 4);
                    c5155q3.m8506Y(5004770);
                    boolean m8520g2 = c5155q3.m8520g(interfaceC5122Z);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8520g2 || m8497O2 == c5112u) {
                        m8497O2 = new C3880e2(28, interfaceC5122Z);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O2, m6856a, false, m6866h, AbstractC4778c.f18929a, c5155q3, 196608, 20);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q4.m8487E()) {
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q4);
                    C4224C0 m6866h2 = m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q4));
                    InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(C7735n.f31624m, m6858c2, AbstractC1523g.f5359a, 0.0f, c5155q4, 6, 4);
                    c5155q4.m8506Y(5004770);
                    boolean m8520g3 = c5155q4.m8520g(interfaceC5122Z);
                    Object m8497O3 = c5155q4.m8497O();
                    if (m8520g3 || m8497O3 == c5112u) {
                        m8497O3 = new C3880e2(29, interfaceC5122Z);
                        c5155q4.m8525i0(m8497O3);
                    }
                    c5155q4.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O3, m6856a2, false, m6866h2, AbstractC4778c.f18930b, c5155q4, 196608, 20);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q5.m8487E()) {
                    c5155q5.m8506Y(5004770);
                    Object m8497O4 = c5155q5.m8497O();
                    if (m8497O4 == c5112u) {
                        m8497O4 = new C4770F(i8, interfaceC5122Z);
                        c5155q5.m8525i0(m8497O4);
                    }
                    c5155q5.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O4, null, false, null, null, null, AbstractC5392r.f21921b, c5155q5, 805306374, 510);
                    break;
                } else {
                    c5155q5.m8500S();
                    break;
                }
            case 5:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q6.m8487E()) {
                    c5155q6.m8506Y(5004770);
                    Object m8497O5 = c5155q6.m8497O();
                    if (m8497O5 == c5112u) {
                        m8497O5 = new C4770F(i9, interfaceC5122Z);
                        c5155q6.m8525i0(m8497O5);
                    }
                    c5155q6.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O5, null, false, null, AbstractC5396s.f21954p, c5155q6, 196614, 30);
                    break;
                } else {
                    c5155q6.m8500S();
                    break;
                }
            case 6:
                C5155q c5155q7 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q7.m8487E()) {
                    c5155q7.m8506Y(5004770);
                    boolean m8520g4 = c5155q7.m8520g(interfaceC5122Z);
                    Object m8497O6 = c5155q7.m8497O();
                    if (m8520g4 || m8497O6 == c5112u) {
                        m8497O6 = new C6367S(19, interfaceC5122Z);
                        c5155q7.m8525i0(m8497O6);
                    }
                    c5155q7.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O6, null, false, null, null, null, AbstractC6866d.f27486d, c5155q7, 805306368, 510);
                    break;
                } else {
                    c5155q7.m8500S();
                    break;
                }
                break;
            case 7:
                C5155q c5155q8 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q8.m8487E()) {
                    c5155q8.m8506Y(5004770);
                    Object m8497O7 = c5155q8.m8497O();
                    if (m8497O7 == c5112u) {
                        m8497O7 = new C6367S(23, interfaceC5122Z);
                        c5155q8.m8525i0(m8497O7);
                    }
                    c5155q8.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O7, null, false, null, null, null, AbstractC6988e.f28132d, c5155q8, 805306374, 510);
                    break;
                } else {
                    c5155q8.m8500S();
                    break;
                }
            case 8:
                C5155q c5155q9 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q9.m8487E()) {
                    AbstractC4237E3.m7395b(AbstractC0203L.m511l(((String) interfaceC5122Z.getValue()).length(), "/32"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q9, 0, 0, 131070);
                    break;
                } else {
                    c5155q9.m8500S();
                    break;
                }
            case 9:
                C5155q c5155q10 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q10.m8487E()) {
                    String str = (String) interfaceC5122Z.getValue();
                    c5155q10.m8506Y(5004770);
                    Object m8497O8 = c5155q10.m8497O();
                    if (m8497O8 == c5112u) {
                        m8497O8 = new C6371W(4, interfaceC5122Z);
                        c5155q10.m8525i0(m8497O8);
                    }
                    c5155q10.m8536q(false);
                    AbstractC4288P1.m7427a(str, (InterfaceC5042c) m8497O8, null, false, null, AbstractC6988e.f28134f, null, null, null, AbstractC6929b.m12224b(632415242, new C3021Q(i8, interfaceC5122Z), c5155q10), false, null, null, null, true, 0, 0, null, null, c5155q10, 1572912, 12583296, 8253372);
                    break;
                } else {
                    c5155q10.m8500S();
                    break;
                }
                break;
            case 10:
                C5155q c5155q11 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q11.m8487E()) {
                    c5155q11.m8506Y(5004770);
                    Object m8497O9 = c5155q11.m8497O();
                    if (m8497O9 == c5112u) {
                        m8497O9 = new C6367S(24, interfaceC5122Z);
                        c5155q11.m8525i0(m8497O9);
                    }
                    c5155q11.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O9, null, false, null, null, null, AbstractC6988e.f28136h, c5155q11, 805306374, 510);
                    break;
                } else {
                    c5155q11.m8500S();
                    break;
                }
                break;
            case 11:
                C5155q c5155q12 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q12.m8487E()) {
                    C11428g m9601u = AbstractC5779a.m9601u();
                    List list = AbstractC7277l1.f29576a;
                    AbstractC4239F0.m7398b(m9601u, EnumC2950x.m5230b((EnumC2950x) interfaceC5122Z.getValue()) ? "Atrás" : "Back", null, 0L, c5155q12, 0, 12);
                    break;
                } else {
                    c5155q12.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q13.m8487E()) {
                    List list2 = AbstractC7277l1.f29576a;
                    AbstractC6437i.m11045u(AbstractC10513V.m16893c(((Number) interfaceC5122Z.getValue()).intValue()), null, c5155q13, 0, 2);
                    break;
                } else {
                    c5155q13.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q14.m8487E()) {
                    c5155q14.m8506Y(5004770);
                    Object m8497O10 = c5155q14.m8497O();
                    if (m8497O10 == c5112u) {
                        m8497O10 = new C9935m1(19, interfaceC5122Z);
                        c5155q14.m8525i0(m8497O10);
                    }
                    c5155q14.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O10, null, false, null, null, null, AbstractC9834b2.f41801f, c5155q14, 805306374, 510);
                    break;
                } else {
                    c5155q14.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q15.m8487E()) {
                    c5155q15.m8506Y(5004770);
                    boolean m8520g5 = c5155q15.m8520g(interfaceC5122Z);
                    Object m8497O11 = c5155q15.m8497O();
                    if (m8520g5 || m8497O11 == c5112u) {
                        m8497O11 = new C9935m1(21, interfaceC5122Z);
                        c5155q15.m8525i0(m8497O11);
                    }
                    c5155q15.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O11, null, false, null, null, null, AbstractC9834b2.f41797b, c5155q15, 805306368, 510);
                    break;
                } else {
                    c5155q15.m8500S();
                    break;
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q16.m8487E()) {
                    String str2 = (String) interfaceC5122Z.getValue();
                    c5155q16.m8506Y(5004770);
                    boolean m8520g6 = c5155q16.m8520g(interfaceC5122Z);
                    Object m8497O12 = c5155q16.m8497O();
                    if (m8520g6 || m8497O12 == c5112u) {
                        m8497O12 = new C9990s2(i12, interfaceC5122Z);
                        c5155q16.m8525i0(m8497O12);
                    }
                    c5155q16.m8536q(false);
                    AbstractC4288P1.m7427a(str2, (InterfaceC5042c) m8497O12, null, false, null, AbstractC9834b2.f41799d, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q16, 1572864, 12582912, 8257468);
                    break;
                } else {
                    c5155q16.m8500S();
                    break;
                }
            case 16:
                C5155q c5155q17 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q17.m8487E()) {
                    c5155q17.m8506Y(5004770);
                    boolean m8520g7 = c5155q17.m8520g(interfaceC5122Z);
                    Object m8497O13 = c5155q17.m8497O();
                    if (m8520g7 || m8497O13 == c5112u) {
                        m8497O13 = new C9935m1(23, interfaceC5122Z);
                        c5155q17.m8525i0(m8497O13);
                    }
                    c5155q17.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O13, null, false, null, null, null, AbstractC9834b2.f41812q, c5155q17, 805306368, 510);
                    break;
                } else {
                    c5155q17.m8500S();
                    break;
                }
            case 17:
                C5155q c5155q18 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q18.m8487E()) {
                    c5155q18.m8506Y(5004770);
                    Object m8497O14 = c5155q18.m8497O();
                    if (m8497O14 == c5112u) {
                        m8497O14 = new C9935m1(28, interfaceC5122Z);
                        c5155q18.m8525i0(m8497O14);
                    }
                    c5155q18.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O14, null, false, null, null, null, AbstractC9844c2.f41876c, c5155q18, 805306374, 510);
                    break;
                } else {
                    c5155q18.m8500S();
                    break;
                }
                break;
            case 18:
                C5155q c5155q19 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q19.m8487E()) {
                    c5155q19.m8506Y(5004770);
                    Object m8497O15 = c5155q19.m8497O();
                    if (m8497O15 == c5112u) {
                        m8497O15 = new C9935m1(29, interfaceC5122Z);
                        c5155q19.m8525i0(m8497O15);
                    }
                    c5155q19.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O15, null, false, null, null, null, AbstractC9844c2.f41879f, c5155q19, 805306374, 510);
                    break;
                } else {
                    c5155q19.m8500S();
                    break;
                }
            case 19:
                C5155q c5155q20 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q20.m8487E()) {
                    c5155q20.m8506Y(5004770);
                    Object m8497O16 = c5155q20.m8497O();
                    if (m8497O16 == c5112u) {
                        m8497O16 = new C9718O3(i11, interfaceC5122Z);
                        c5155q20.m8525i0(m8497O16);
                    }
                    c5155q20.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O16, null, false, null, null, null, AbstractC9844c2.f41882i, c5155q20, 805306374, 510);
                    break;
                } else {
                    c5155q20.m8500S();
                    break;
                }
                break;
            case 20:
                C5155q c5155q21 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q21.m8487E()) {
                    if (!((List) interfaceC5122Z.getValue()).isEmpty()) {
                        c5155q21.m8506Y(896111062);
                        InterfaceC7738q m10218i = AbstractC6079e.m10218i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 390, 1);
                        c5155q21.m8506Y(5004770);
                        Object m8497O17 = c5155q21.m8497O();
                        if (m8497O17 == c5112u) {
                            m8497O17 = new C9990s2(12, interfaceC5122Z);
                            c5155q21.m8525i0(m8497O17);
                        }
                        c5155q21.m8536q(false);
                        AbstractC12295c.m19526c(m10218i, null, null, null, null, null, false, (InterfaceC5042c) m8497O17, c5155q21, 100663302, 254);
                        c5155q21.m8536q(false);
                        break;
                    } else {
                        c5155q21.m8506Y(896108511);
                        AbstractC4237E3.m7395b("The queue is empty.", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q21, 6, 0, 131070);
                        c5155q21.m8536q(false);
                        break;
                    }
                } else {
                    c5155q21.m8500S();
                    break;
                }
            case 21:
                C5155q c5155q22 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q22.m8487E()) {
                    c5155q22.m8506Y(5004770);
                    Object m8497O18 = c5155q22.m8497O();
                    if (m8497O18 == c5112u) {
                        m8497O18 = new C9718O3(i10, interfaceC5122Z);
                        c5155q22.m8525i0(m8497O18);
                    }
                    c5155q22.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O18, null, false, null, null, null, AbstractC9864e2.f41991b, c5155q22, 805306374, 510);
                    break;
                } else {
                    c5155q22.m8500S();
                    break;
                }
            case 22:
                C5155q c5155q23 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q23.m8487E()) {
                    c5155q23.m8506Y(5004770);
                    Object m8497O19 = c5155q23.m8497O();
                    if (m8497O19 == c5112u) {
                        m8497O19 = new C9718O3(27, interfaceC5122Z);
                        c5155q23.m8525i0(m8497O19);
                    }
                    c5155q23.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O19, null, false, null, null, null, AbstractC9873f2.f42050d, c5155q23, 805306374, 510);
                    break;
                } else {
                    c5155q23.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q24 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q24.m8487E()) {
                    String str3 = (String) interfaceC5122Z.getValue();
                    AbstractC5444k.m9027g(str3, "access$AppTvTopNavigation$lambda$35(...)");
                    AbstractC4237E3.m7395b(str3, AbstractC6075a.m10201l(C7735n.f31624m, 10, 0.0f, 0.0f, 0.0f, 14), C10548x.m17061c(0.72f, C10548x.f44717e), AbstractC3488b.m6368I(14), C4871t.f19474u, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q24, 200112, 3072, 122832);
                    break;
                } else {
                    c5155q24.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
