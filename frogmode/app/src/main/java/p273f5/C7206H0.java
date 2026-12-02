package p273f5;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import org.chromium.net.UrlRequest;
import p008B.InterfaceC0262w;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p162T.AbstractC4237E3;
import p162T.AbstractC4288P1;
import p162T.AbstractC4362g2;
import p162T.AbstractC4454z;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p320k5.C9223Z4;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9802X7;
import p329l5.AbstractC9834b2;
import p329l5.C9718O3;
import p329l5.C9935m1;
import p329l5.C9990s2;
import p349o.AbstractC10303E;
import p408v0.C11428g;
import p420w4.AbstractC11802e0;
import p442z0.AbstractC12295c;

/* renamed from: f5.H0 */
/* loaded from: classes3.dex */
public final class C7206H0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f29016m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f29017n;

    public /* synthetic */ C7206H0(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f29016m = i8;
        this.f29017n = interfaceC5122Z;
    }

    /* JADX WARN: Type inference failed for: r1v78, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int i8 = 4;
        int i9 = 1;
        int i10 = 6;
        C7735n c7735n = C7735n.f31624m;
        int i11 = 13;
        C5112U c5112u = C5145l.f20694a;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f29017n;
        int i12 = 16;
        switch (this.f29016m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) != 16 || !c5155q.m8487E()) {
                    List list = AbstractC7277l1.f29576a;
                    boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    c5155q.m8506Y(5004770);
                    boolean m8524i = c5155q.m8524i(c2880c2);
                    Object m8497O = c5155q.m8497O();
                    if (m8524i || m8497O == c5112u) {
                        m8497O = new C7200F0(1, c2880c2, C2880c2.class, "setDiscordRichPresence", "setDiscordRichPresence(Z)V", 0, 5);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4554b0.m7599e("Show what you're watching", booleanValue, (InterfaceC5042c) ((AbstractC5442i) m8497O), null, "The title, episode and how far in you are", false, c5155q, 24582, 40);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue2 & 17) != 16 || !c5155q2.m8487E()) {
                    AbstractC4237E3.m7395b(((String) interfaceC5122Z.getValue()) == null ? "Search" : "Searching…", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 0, 0, 131070);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) != 16 || !c5155q3.m8487E()) {
                    boolean booleanValue2 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    c5155q3.m8506Y(5004770);
                    boolean m8520g = c5155q3.m8520g(interfaceC5122Z);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8520g || m8497O2 == c5112u) {
                        m8497O2 = new C9935m1(4, interfaceC5122Z);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC9778V1.m15941c("Lyrics", booleanValue2, (InterfaceC5040a) m8497O2, null, 0, c5155q3, 6, 24);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) != 16 || !c5155q4.m8487E()) {
                    String str = (String) interfaceC5122Z.getValue();
                    c5155q4.m8506Y(5004770);
                    boolean m8520g2 = c5155q4.m8520g(interfaceC5122Z);
                    Object m8497O3 = c5155q4.m8497O();
                    if (m8520g2 || m8497O3 == c5112u) {
                        m8497O3 = new C9990s2(i9, interfaceC5122Z);
                        c5155q4.m8525i0(m8497O3);
                    }
                    c5155q4.m8536q(false);
                    AbstractC4288P1.m7427a(str, (InterfaceC5042c) m8497O3, null, false, null, AbstractC9834b2.f41803h, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q4, 1572864, 12582912, 8257468);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) != 16 || !c5155q5.m8487E()) {
                    C11428g m8933q = AbstractC5427e.m8933q();
                    c5155q5.m8506Y(5004770);
                    boolean m8520g3 = c5155q5.m8520g(interfaceC5122Z);
                    Object m8497O4 = c5155q5.m8497O();
                    if (m8520g3 || m8497O4 == c5112u) {
                        m8497O4 = new C9935m1(20, interfaceC5122Z);
                        c5155q5.m8525i0(m8497O4);
                    }
                    c5155q5.m8536q(false);
                    AbstractC9778V1.m15952n("New playlist", m8933q, (InterfaceC5040a) m8497O4, null, false, false, c5155q5, 24582, 40);
                    break;
                } else {
                    c5155q5.m8500S();
                    break;
                }
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) != 16 || !c5155q6.m8487E()) {
                    String str2 = (String) interfaceC5122Z.getValue();
                    c5155q6.m8506Y(5004770);
                    boolean m8520g4 = c5155q6.m8520g(interfaceC5122Z);
                    Object m8497O5 = c5155q6.m8497O();
                    if (m8520g4 || m8497O5 == c5112u) {
                        m8497O5 = new C9990s2(i8, interfaceC5122Z);
                        c5155q6.m8525i0(m8497O5);
                    }
                    c5155q6.m8536q(false);
                    AbstractC4288P1.m7427a(str2, (InterfaceC5042c) m8497O5, null, false, null, AbstractC9834b2.f41806k, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q6, 1572864, 12582912, 8257468);
                    break;
                } else {
                    c5155q6.m8500S();
                    break;
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue7 & 17) != 16 || !c5155q7.m8487E()) {
                    c5155q7.m8506Y(5004770);
                    boolean m8520g5 = c5155q7.m8520g(interfaceC5122Z);
                    Object m8497O6 = c5155q7.m8497O();
                    if (m8520g5 || m8497O6 == c5112u) {
                        m8497O6 = new C9935m1(22, interfaceC5122Z);
                        c5155q7.m8525i0(m8497O6);
                    }
                    c5155q7.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O6, null, false, null, null, null, AbstractC9834b2.f41810o, c5155q7, 805306368, 510);
                    break;
                } else {
                    c5155q7.m8500S();
                    break;
                }
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) != 16 || !c5155q8.m8487E()) {
                    AbstractC9778V1.m15956r(AbstractC5147m.m8427F("Chapters ", ((List) interfaceC5122Z.getValue()).isEmpty() ? "" : AbstractC10303E.m16467u(((List) interfaceC5122Z.getValue()).size(), "· ")), null, null, c5155q8, 0, 14);
                    break;
                } else {
                    c5155q8.m8500S();
                    break;
                }
            case 8:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue9 & 17) != 16 || !c5155q9.m8487E()) {
                    String str3 = (String) interfaceC5122Z.getValue();
                    c5155q9.m8506Y(5004770);
                    boolean m8520g6 = c5155q9.m8520g(interfaceC5122Z);
                    Object m8497O7 = c5155q9.m8497O();
                    if (m8520g6 || m8497O7 == c5112u) {
                        m8497O7 = new C9990s2(i10, interfaceC5122Z);
                        c5155q9.m8525i0(m8497O7);
                    }
                    c5155q9.m8536q(false);
                    AbstractC9802X7.m16008u(str3, "Search downloads", (InterfaceC5042c) m8497O7, null, null, c5155q9, 48, 24);
                    break;
                } else {
                    c5155q9.m8500S();
                    break;
                }
                break;
            case 9:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue10 & 17) != 16 || !c5155q10.m8487E()) {
                    EnumC2941u enumC2941u = (EnumC2941u) interfaceC5122Z.getValue();
                    c5155q10.m8506Y(5004770);
                    boolean m8520g7 = c5155q10.m8520g(interfaceC5122Z);
                    Object m8497O8 = c5155q10.m8497O();
                    if (m8520g7 || m8497O8 == c5112u) {
                        m8497O8 = new C9718O3(5, interfaceC5122Z);
                        c5155q10.m8525i0(m8497O8);
                    }
                    c5155q10.m8536q(false);
                    AbstractC9778V1.m15943e(enumC2941u, (InterfaceC5040a) m8497O8, AbstractC6075a.m10199j(c7735n, 0.0f, 6, 1), c5155q10, 384, 0);
                    break;
                } else {
                    c5155q10.m8500S();
                    break;
                }
            case 10:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue11 & 17) != 16 || !c5155q11.m8487E()) {
                    String str4 = (String) interfaceC5122Z.getValue();
                    c5155q11.m8506Y(5004770);
                    boolean m8520g8 = c5155q11.m8520g(interfaceC5122Z);
                    Object m8497O9 = c5155q11.m8497O();
                    if (m8520g8 || m8497O9 == c5112u) {
                        m8497O9 = new C9990s2(8, interfaceC5122Z);
                        c5155q11.m8525i0(m8497O9);
                    }
                    c5155q11.m8536q(false);
                    AbstractC9802X7.m16008u(str4, "Search chapters", (InterfaceC5042c) m8497O9, AbstractC6075a.m10199j(c7735n, 12, 0.0f, 2), null, c5155q11, 3120, 16);
                    break;
                } else {
                    c5155q11.m8500S();
                    break;
                }
                break;
            case 11:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue12 & 17) != 16 || !c5155q12.m8487E()) {
                    C9223Z4 c9223z4 = (C9223Z4) interfaceC5122Z.getValue();
                    AbstractC9778V1.m15956r(AbstractC10303E.m16467u(c9223z4 != null ? c9223z4.f38874d.size() : 0, "Seasons · "), null, null, c5155q12, 0, 14);
                    break;
                } else {
                    c5155q12.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue13 & 17) != 16 || !c5155q13.m8487E()) {
                    EnumC2941u enumC2941u2 = (EnumC2941u) interfaceC5122Z.getValue();
                    c5155q13.m8506Y(5004770);
                    boolean m8520g9 = c5155q13.m8520g(interfaceC5122Z);
                    Object m8497O10 = c5155q13.m8497O();
                    if (m8520g9 || m8497O10 == c5112u) {
                        m8497O10 = new C9718O3(i11, interfaceC5122Z);
                        c5155q13.m8525i0(m8497O10);
                    }
                    c5155q13.m8536q(false);
                    AbstractC9778V1.m15943e(enumC2941u2, (InterfaceC5040a) m8497O10, null, c5155q13, 0, 4);
                    break;
                } else {
                    c5155q13.m8500S();
                    break;
                }
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue14 & 17) != 16 || !c5155q14.m8487E()) {
                    String str5 = (String) interfaceC5122Z.getValue();
                    c5155q14.m8506Y(5004770);
                    boolean m8520g10 = c5155q14.m8520g(interfaceC5122Z);
                    Object m8497O11 = c5155q14.m8497O();
                    if (m8520g10 || m8497O11 == c5112u) {
                        m8497O11 = new C9990s2(i11, interfaceC5122Z);
                        c5155q14.m8525i0(m8497O11);
                    }
                    c5155q14.m8536q(false);
                    AbstractC9802X7.m16008u(str5, "Find a release", (InterfaceC5042c) m8497O11, null, null, c5155q14, 48, 24);
                    break;
                } else {
                    c5155q14.m8500S();
                    break;
                }
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue15 & 17) != 16 || !c5155q15.m8487E()) {
                    String str6 = (String) interfaceC5122Z.getValue();
                    c5155q15.m8506Y(5004770);
                    boolean m8520g11 = c5155q15.m8520g(interfaceC5122Z);
                    Object m8497O12 = c5155q15.m8497O();
                    if (m8520g11 || m8497O12 == c5112u) {
                        m8497O12 = new C9990s2(i12, interfaceC5122Z);
                        c5155q15.m8525i0(m8497O12);
                    }
                    c5155q15.m8536q(false);
                    AbstractC9802X7.m16008u(str6, "Search library", (InterfaceC5042c) m8497O12, null, null, c5155q15, 48, 24);
                    break;
                } else {
                    c5155q15.m8500S();
                    break;
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj2;
                int intValue16 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue16 & 17) != 16 || !c5155q16.m8487E()) {
                    String str7 = (String) interfaceC5122Z.getValue();
                    c5155q16.m8506Y(5004770);
                    boolean m8520g12 = c5155q16.m8520g(interfaceC5122Z);
                    Object m8497O13 = c5155q16.m8497O();
                    if (m8520g12 || m8497O13 == c5112u) {
                        m8497O13 = new C9990s2(19, interfaceC5122Z);
                        c5155q16.m8525i0(m8497O13);
                    }
                    c5155q16.m8536q(false);
                    AbstractC9802X7.m16008u(str7, "Search library", (InterfaceC5042c) m8497O13, null, null, c5155q16, 48, 24);
                    break;
                } else {
                    c5155q16.m8500S();
                    break;
                }
            case 16:
                C5155q c5155q17 = (C5155q) obj2;
                int intValue17 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Badge");
                if ((intValue17 & 17) != 16 || !c5155q17.m8487E()) {
                    List list2 = AbstractC11802e0.f50029a;
                    AbstractC4237E3.m7395b(((Number) interfaceC5122Z.getValue()).intValue() > 99 ? "99+" : String.valueOf(((Number) interfaceC5122Z.getValue()).intValue()), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q17, 0, 0, 131070);
                    break;
                } else {
                    c5155q17.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q18 = (C5155q) obj2;
                int intValue18 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$BadgedBox");
                if ((intValue18 & 17) != 16 || !c5155q18.m8487E()) {
                    List list3 = AbstractC11802e0.f50029a;
                    if (((Number) interfaceC5122Z.getValue()).intValue() > 0) {
                        AbstractC4454z.m7520a(null, 0L, 0L, AbstractC6929b.m12224b(-1589095535, new C7206H0(i12, interfaceC5122Z), c5155q18), c5155q18, 3072);
                        break;
                    }
                } else {
                    c5155q18.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
