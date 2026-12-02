package p150R4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0254s;
import p008B.C0183B;
import p008B.InterfaceC0267y0;
import p015B6.C0367e;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p100L4.C2880c2;
import p121O0.AbstractC3225m;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4233E;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p167T4.AbstractC4582z;
import p184V4.AbstractC4965c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p193W4.AbstractC5396s;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p241b7.AbstractC6437i;
import p244c1.AbstractC6453h;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C8103g2;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p399u.InterfaceC11202y;

/* renamed from: R4.v0 */
/* loaded from: classes3.dex */
public final class C3963v0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14578m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f14579n;

    public /* synthetic */ C3963v0(int i8, InterfaceC5040a interfaceC5040a) {
        this.f14578m = i8;
        this.f14579n = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f14578m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    c5155q.m8506Y(5004770);
                    boolean m8524i = c5155q.m8524i(c2880c2);
                    Object m8497O = c5155q.m8497O();
                    if (m8524i || m8497O == C5145l.f20694a) {
                        C0367e c0367e = new C0367e(0, c2880c2, C2880c2.class, "resetCaptionStyle", "resetCaptionStyle()V", 0, 2);
                        c5155q.m8525i0(c0367e);
                        m8497O = c0367e;
                    }
                    c5155q.m8536q(false);
                    AbstractC4582z.m7606e(null, "Reset", (InterfaceC5040a) ((AbstractC5442i) m8497O), "Close", this.f14579n, false, null, null, c5155q, 3120, 225);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Close", this.f14579n, false, null, null, c5155q2, 3072, 231);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 4, 0.0f, 0.0f, 13);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                    int i8 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n = c5155q3.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10201l);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q3, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q3);
                    AbstractC4362g2.m7470e(this.f14579n, AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3265a(), 0.0f, c5155q3, 6, 4), false, null, m6858c.m6860b(AbstractC4233E.m7393h(c5155q3)), null, AbstractC4965c.f19972c, c5155q3, 805306368, 492);
                    c5155q3.m8536q(true);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4362g2.m7470e(this.f14579n, AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), false, null, null, null, AbstractC5396s.f21941c, c5155q4, 805306416, 508);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC6453h.m11082b(this.f14579n, null, c5155q5, 0);
                }
                break;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Back to titles", this.f14579n, false, null, null, c5155q6, 3072, 231);
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue7 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Close", this.f14579n, false, null, null, c5155q7, 3072, 231);
                }
                break;
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue8 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Back", this.f14579n, false, null, null, c5155q8, 3072, 231);
                }
                break;
            case 8:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue9 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Close", this.f14579n, false, null, null, c5155q9, 3072, 231);
                }
                break;
            case 9:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue10 & 17) == 16 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Done", this.f14579n, false, null, null, c5155q10, 3072, 231);
                }
                break;
            case 10:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue11 & 17) == 16 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Done", this.f14579n, false, null, null, c5155q11, 3072, 231);
                }
                break;
            case 11:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue12 & 17) == 16 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    AbstractC4582z.m7606e(null, null, null, "Cancel", this.f14579n, false, null, null, c5155q12, 3072, 231);
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$PlayerControlsScaffold");
                if ((intValue13 & 17) == 16 && c5155q13.m8487E()) {
                    c5155q13.m8500S();
                } else {
                    InterfaceC5040a interfaceC5040a = this.f14579n;
                    if (interfaceC5040a != null) {
                        AbstractC6437i.m11041q(interfaceC5040a, null, c5155q13, 0);
                    }
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                C3693q m6858c2 = AbstractC3692p.m6858c(c5155q14);
                C4224C0 m6866h = m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q14));
                InterfaceC7738q m10221l = AbstractC6079e.m10221l(C7735n.f31624m, 52);
                long m17061c = C10548x.m17061c(0.6f, C10548x.f44714b);
                C1522f c1522f = AbstractC1523g.f5359a;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(m10221l, m17061c, c1522f);
                c5155q14.m8506Y(1849434622);
                Object m8497O2 = c5155q14.m8497O();
                Object obj4 = C5145l.f20694a;
                if (m8497O2 == obj4) {
                    m8497O2 = new C8103g2(9);
                    c5155q14.m8525i0(m8497O2);
                }
                c5155q14.m8536q(false);
                InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC3225m.m5612a(m10176b, false, (InterfaceC5042c) m8497O2), m6858c2, c1522f, 0.0f, c5155q14, 0, 4);
                c5155q14.m8506Y(5004770);
                InterfaceC5040a interfaceC5040a2 = this.f14579n;
                boolean m8520g = c5155q14.m8520g(interfaceC5040a2);
                Object m8497O3 = c5155q14.m8497O();
                if (m8520g || m8497O3 == obj4) {
                    m8497O3 = new C3954t1(9, interfaceC5040a2);
                    c5155q14.m8525i0(m8497O3);
                }
                c5155q14.m8536q(false);
                AbstractC4362g2.m7468c((InterfaceC5040a) m8497O3, m6856a, false, m6866h, AbstractC6929b.m12224b(-1600211526, new C3846X0(m6858c2, 9), c5155q14), c5155q14, 196608, 20);
                break;
            default:
                C5155q c5155q15 = (C5155q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$NavigationRail");
                if ((intValue14 & 17) == 16 && c5155q15.m8487E()) {
                    c5155q15.m8500S();
                } else {
                    AbstractC3823R1.m7053a(AbstractC6075a.m10199j(C7735n.f31624m, 0.0f, 20, 1), false, this.f14579n, c5155q15, 6, 2);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
