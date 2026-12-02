package p150R4;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.google.android.gms.internal.cast.AbstractC6569A;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p017C.C0404d;
import p041E6.C0900B;
import p043F.C0948D;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p091K4.C2172Ma;
import p091K4.C2492k2;
import p100L4.C2917m;
import p141Q4.C3699w;
import p141Q4.C3702z;
import p159S4.AbstractC4167m0;
import p167T4.AbstractC4582z;
import p175U4.C4793r;
import p175U4.EnumC4779d;
import p184V4.C4977g;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p241b7.AbstractC6437i;
import p244c1.AbstractC6463r;
import p247c4.AbstractC6513v;
import p248c5.AbstractC6537b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p268f0.C7066h;
import p273f5.C7272k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p320k5.C9002A7;
import p320k5.C9011B7;
import p320k5.C9020C7;
import p320k5.C9029D7;
import p320k5.C9038E7;
import p320k5.C9047F7;
import p320k5.C9056G7;
import p320k5.C9065H7;
import p320k5.C9074I7;
import p320k5.C9083J7;
import p320k5.C9092K7;
import p320k5.C9101L7;
import p320k5.C9181U7;
import p320k5.C9424u4;
import p320k5.InterfaceC9110M7;
import p329l5.AbstractC9674J4;
import p329l5.AbstractC9761T2;
import p329l5.AbstractC9778V1;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;
import p399u.C11187j;
import p420w4.C11769B;
import p420w4.C11773F;
import p420w4.C11775H;
import p420w4.C11823r;
import p420w4.C11825t;
import p445z3.C12363D;
import p445z3.C12391m;

/* renamed from: R4.u0 */
/* loaded from: classes3.dex */
public final class C3958u0 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f14533m;

    /* renamed from: n */
    public final /* synthetic */ Object f14534n;

    /* renamed from: o */
    public final /* synthetic */ Object f14535o;

    public /* synthetic */ C3958u0(Object obj, int i8, Object obj2) {
        this.f14533m = i8;
        this.f14535o = obj;
        this.f14534n = obj2;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f14533m) {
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
                    AbstractC4582z.m7611j("Subtitles", "Caption appearance", null, booleanValue ? (InterfaceC5040a) this.f14535o : null, null, null, c5155q, 438, 48);
                    AbstractC3771E0.m6981d(48, 0, (C2917m) ((InterfaceC5122Z) this.f14534n).getValue(), c5155q, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 14, 0.0f, 0.0f, 13));
                }
                return C0900B.f3255a;
            case 1:
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj2;
                C5155q c5155q2 = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$PageSortControl");
                AbstractC5444k.m9028h(interfaceC5040a, "dismiss");
                if ((intValue2 & 48) == 0) {
                    intValue2 |= c5155q2.m8524i(interfaceC5040a) ? 32 : 16;
                }
                if ((intValue2 & 145) == 144 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC3780G1.m6993I("Sort by", c5155q2, 6);
                    Iterator it = EnumC4779d.f18944p.iterator();
                    while (it.hasNext()) {
                        EnumC4779d enumC4779d = (EnumC4779d) it.next();
                        String str = enumC4779d.f18945m;
                        boolean z8 = enumC4779d == ((EnumC4779d) this.f14535o);
                        c5155q2.m8506Y(-1746271574);
                        boolean z9 = (intValue2 & 112) == 32;
                        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14534n;
                        boolean m8520g = z9 | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8516e(enumC4779d.ordinal());
                        Object m8497O = c5155q2.m8497O();
                        if (m8520g || m8497O == C5145l.f20694a) {
                            m8497O = new C2492k2(interfaceC5040a, enumC4779d, interfaceC5122Z, 6);
                            c5155q2.m8525i0(m8497O);
                        }
                        c5155q2.m8536q(false);
                        AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O, c5155q2, str, z8);
                    }
                }
                return C0900B.f3255a;
            case 2:
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue3 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue3 & 48) == 0) {
                    intValue3 |= c5155q3.m8522h(booleanValue2) ? 32 : 16;
                }
                if ((intValue3 & 145) == 144 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C4977g c4977g = (C4977g) this.f14534n;
                    AbstractC4582z.m7611j("Home", "Arrange Home", c4977g.m8214c().size() + " of " + c4977g.f20053a.size() + " rows shown", booleanValue2 ? (InterfaceC5040a) this.f14535o : null, null, null, c5155q3, 54, 48);
                }
                return C0900B.f3255a;
            case 3:
                int intValue4 = ((Number) obj2).intValue();
                C5155q c5155q4 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0948D) obj, "$this$HorizontalPager");
                float f8 = 12;
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC8970b.m15015T(AbstractC6079e.f24408c, AbstractC8970b.m15009J(c5155q4)), 0.0f, f8, 0.0f, f8, 5);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(6), C7723b.f31611y, c5155q4, 6);
                int i8 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n = c5155q4.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10201l);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8532m(c1388j);
                } else {
                    c5155q4.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m591a);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i8))) {
                    AbstractC10303E.m16437A(i8, c5155q4, i8, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
                ((C6928a) this.f14535o).mo358l(C0183B.f648a, ((List) this.f14534n).get(intValue4), c5155q4, 390);
                c5155q4.m8536q(true);
                return C0900B.f3255a;
            case 4:
                boolean booleanValue3 = ((Boolean) obj2).booleanValue();
                C5155q c5155q5 = (C5155q) obj3;
                int intValue5 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue5 & 48) == 0) {
                    intValue5 |= c5155q5.m8522h(booleanValue3) ? 32 : 16;
                }
                if ((intValue5 & 145) == 144 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4582z.m7611j("Background from an anime", ((C7272k) this.f14534n).f29559b, null, booleanValue3 ? (InterfaceC5040a) this.f14535o : null, null, null, c5155q5, 390, 48);
                }
                return C0900B.f3255a;
            case 5:
                boolean booleanValue4 = ((Boolean) obj2).booleanValue();
                C5155q c5155q6 = (C5155q) obj3;
                int intValue6 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue6 & 48) == 0) {
                    intValue6 |= c5155q6.m8522h(booleanValue4) ? 32 : 16;
                }
                if ((intValue6 & 145) == 144 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4582z.m7611j("Your own background", ((String) this.f14534n) != null ? "Use this picture?" : "Send a photo from your phone", null, booleanValue4 ? (InterfaceC5040a) this.f14535o : null, null, null, c5155q6, 390, 48);
                }
                return C0900B.f3255a;
            case 6:
                int intValue7 = ((Number) obj2).intValue();
                C5155q c5155q7 = (C5155q) obj3;
                int intValue8 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$items");
                if ((intValue8 & 48) == 0) {
                    intValue8 |= c5155q7.m8516e(intValue7) ? 32 : 16;
                }
                if ((intValue8 & 145) == 144 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    String str2 = ((C9424u4) ((List) this.f14535o).get(intValue7)).f39791a;
                    C5130d0 c5130d0 = (C5130d0) this.f14534n;
                    boolean z10 = c5130d0.m8389f() == intValue7;
                    c5155q7.m8506Y(-1633490746);
                    boolean m8520g2 = c5155q7.m8520g(c5130d0) | ((intValue8 & 112) == 32);
                    Object m8497O2 = c5155q7.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C4793r(intValue7, c5130d0, 3);
                        c5155q7.m8525i0(m8497O2);
                    }
                    c5155q7.m8536q(false);
                    AbstractC9778V1.m15941c(str2, z10, (InterfaceC5040a) m8497O2, null, 0, c5155q7, 0, 24);
                }
                return C0900B.f3255a;
            case 7:
                InterfaceC9110M7 interfaceC9110M7 = (InterfaceC9110M7) obj2;
                C5155q c5155q8 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$AnimatedContent");
                C9181U7 c9181u7 = (C9181U7) this.f14535o;
                if (interfaceC9110M7 == null) {
                    c5155q8.m8506Y(1136470027);
                    AbstractC6569A.m11673x(c9181u7, c5155q8, 0);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7 instanceof C9002A7) {
                    c5155q8.m8506Y(1136472321);
                    ((C7066h) this.f14534n).mo1554b(Integer.valueOf(((C9002A7) interfaceC9110M7).f37690a), AbstractC6929b.m12224b(-543447266, new C3979y1(c9181u7, 27, interfaceC9110M7), c5155q8), c5155q8, 48);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7 instanceof C9101L7) {
                    c5155q8.m8506Y(1136475850);
                    C9101L7 c9101l7 = (C9101L7) interfaceC9110M7;
                    AbstractC6773z.m12084e(c9181u7, c9101l7.f38193a, c9101l7.f38194b, c5155q8, 0);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7 instanceof C9011B7) {
                    c5155q8.m8506Y(1136478819);
                    AbstractC6437i.m11029e(c9181u7, ((C9011B7) interfaceC9110M7).f37729a, null, null, c5155q8, 0, 12);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7 instanceof C9047F7) {
                    c5155q8.m8506Y(1136481699);
                    AbstractC6537b.m11507l(c9181u7, (C9047F7) interfaceC9110M7, c5155q8, 0);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7 instanceof C9020C7) {
                    c5155q8.m8506Y(1136484510);
                    C9020C7 c9020c7 = (C9020C7) interfaceC9110M7;
                    AbstractC6437i.m11029e(c9181u7, c9020c7.f37755b, c9020c7.f37754a, c9020c7.f37756c, c5155q8, 0, 0);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7 instanceof C9038E7) {
                    c5155q8.m8506Y(1136487930);
                    AbstractC6513v.m11422q(c9181u7, (C9038E7) interfaceC9110M7, c5155q8, 0);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7 instanceof C9065H7) {
                    c5155q8.m8506Y(1136490443);
                    AbstractC6537b.m11503h(c9181u7, ((C9065H7) interfaceC9110M7).f37967a, c5155q8, 0);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7 instanceof C9056G7) {
                    c5155q8.m8506Y(1136493474);
                    AbstractC6537b.m11504i(c9181u7, (C9056G7) interfaceC9110M7, c5155q8, 0);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7 instanceof C9074I7) {
                    c5155q8.m8506Y(1136496162);
                    AbstractC6463r.m11193m(c9181u7, ((C9074I7) interfaceC9110M7).f38035a, c5155q8, 0);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7.equals(C9029D7.f37777a)) {
                    c5155q8.m8506Y(1136498842);
                    AbstractC9761T2.m15921j(c9181u7, c5155q8, 0);
                    c5155q8.m8536q(false);
                } else if (interfaceC9110M7.equals(C9083J7.f38096a)) {
                    c5155q8.m8506Y(1136501113);
                    AbstractC9674J4.m15903a(c9181u7, c5155q8, 0);
                    c5155q8.m8536q(false);
                } else {
                    if (!(interfaceC9110M7 instanceof C9092K7)) {
                        throw AbstractC0165m.m411w(1136469666, c5155q8, false);
                    }
                    c5155q8.m8506Y(1136503589);
                    AbstractC9761T2.m15928q(c9181u7, ((C9092K7) interfaceC9110M7).f38148a, c5155q8, 0);
                    c5155q8.m8536q(false);
                }
                return C0900B.f3255a;
            case 8:
                C12391m c12391m = (C12391m) obj2;
                C5155q c5155q9 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$composable");
                AbstractC5444k.m9028h(c12391m, "entry");
                Bundle m19630c = c12391m.m19630c();
                if (m19630c != null) {
                    int i9 = m19630c.getInt("id");
                    Bundle m19630c2 = c12391m.m19630c();
                    String string = m19630c2 != null ? m19630c2.getString("episode") : null;
                    Integer valueOf = Integer.valueOf(i9);
                    c5155q9.m8506Y(5004770);
                    boolean m8516e = c5155q9.m8516e(i9);
                    Object m8497O3 = c5155q9.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8516e || m8497O3 == c5112u) {
                        m8497O3 = new C11769B(i9, null);
                        c5155q9.m8525i0(m8497O3);
                    }
                    c5155q9.m8536q(false);
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q9, valueOf);
                    c5155q9.m8506Y(5004770);
                    final C12363D c12363d = (C12363D) this.f14535o;
                    boolean m8524i = c5155q9.m8524i(c12363d);
                    Object m8497O4 = c5155q9.m8497O();
                    if (m8524i || m8497O4 == c5112u) {
                        m8497O4 = new C11825t(c12363d, 4);
                        c5155q9.m8525i0(m8497O4);
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O4;
                    c5155q9.m8536q(false);
                    c5155q9.m8506Y(5004770);
                    boolean m8524i2 = c5155q9.m8524i(c12363d);
                    Object m8497O5 = c5155q9.m8497O();
                    if (m8524i2 || m8497O5 == c5112u) {
                        m8497O5 = new InterfaceC5046g() { // from class: w4.A
                            @Override // p186V6.InterfaceC5046g
                            /* renamed from: l */
                            public final Object mo358l(Object obj5, Object obj6, Object obj7, Object obj8) {
                                int intValue9 = ((Integer) obj5).intValue();
                                String str3 = (String) obj6;
                                String str4 = (String) obj7;
                                String str5 = (String) obj8;
                                AbstractC5444k.m9028h(str3, "provider");
                                AbstractC5444k.m9028h(str4, "category");
                                AbstractC5444k.m9028h(str5, "episode");
                                Set set = C5664j.f22576a;
                                C12363D.m19579p(C12363D.this, C5664j.m9468d(intValue9, str3, str4, str5), null, 6);
                                return C0900B.f3255a;
                            }
                        };
                        c5155q9.m8525i0(m8497O5);
                    }
                    InterfaceC5046g interfaceC5046g = (InterfaceC5046g) m8497O5;
                    boolean m17939u = AbstractC10980c.m17939u(-1633490746, i9, c5155q9, false) | c5155q9.m8524i(c12363d);
                    Object m8497O6 = c5155q9.m8497O();
                    if (m17939u || m8497O6 == c5112u) {
                        m8497O6 = new C2172Ma(i9, c12363d, 7);
                        c5155q9.m8525i0(m8497O6);
                    }
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O6;
                    c5155q9.m8536q(false);
                    c5155q9.m8506Y(5004770);
                    boolean m8524i3 = c5155q9.m8524i(c12363d);
                    Object m8497O7 = c5155q9.m8497O();
                    if (m8524i3 || m8497O7 == c5112u) {
                        m8497O7 = new C11823r(c12363d, 4);
                        c5155q9.m8525i0(m8497O7);
                    }
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O7;
                    c5155q9.m8536q(false);
                    c5155q9.m8506Y(5004770);
                    boolean m8524i4 = c5155q9.m8524i(c12363d);
                    Object m8497O8 = c5155q9.m8497O();
                    if (m8524i4 || m8497O8 == c5112u) {
                        m8497O8 = new C11823r(c12363d, 5);
                        c5155q9.m8525i0(m8497O8);
                    }
                    c5155q9.m8536q(false);
                    AbstractC4167m0.m7349f(i9, interfaceC5040a2, interfaceC5046g, interfaceC5042c, interfaceC5042c2, (InterfaceC5042c) m8497O8, string, (C3702z) this.f14534n, null, c5155q9, 0);
                }
                return C0900B.f3255a;
            case 9:
                C12391m c12391m2 = (C12391m) obj2;
                C5155q c5155q10 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$composable");
                AbstractC5444k.m9028h(c12391m2, "entry");
                C0900B c0900b = C0900B.f3255a;
                c5155q10.m8506Y(1849434622);
                Object m8497O9 = c5155q10.m8497O();
                if (m8497O9 == C5145l.f20694a) {
                    m8497O9 = new C11773F(2, null);
                    c5155q10.m8525i0(m8497O9);
                }
                c5155q10.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O9, c5155q10, c0900b);
                AbstractC3853Z.m7070c(AbstractC6929b.m12224b(-319304806, new C3920m2((C12363D) this.f14535o, (C3699w) this.f14534n, c12391m2, 25), c5155q10), c5155q10, 6);
                return c0900b;
            default:
                C5155q c5155q11 = (C5155q) obj3;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$composable");
                AbstractC5444k.m9028h((C12391m) obj2, "it");
                C0900B c0900b2 = C0900B.f3255a;
                c5155q11.m8506Y(1849434622);
                Object m8497O10 = c5155q11.m8497O();
                if (m8497O10 == C5145l.f20694a) {
                    m8497O10 = new C11775H(2, null);
                    c5155q11.m8525i0(m8497O10);
                }
                c5155q11.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O10, c5155q11, c0900b2);
                AbstractC3853Z.m7070c(AbstractC6929b.m12224b(-1108112484, new C3979y1((C12363D) this.f14535o, 29, (Context) this.f14534n), c5155q11), c5155q11, 6);
                return c0900b2;
        }
    }

    public /* synthetic */ C3958u0(Object obj, InterfaceC5040a interfaceC5040a, int i8) {
        this.f14533m = i8;
        this.f14534n = obj;
        this.f14535o = interfaceC5040a;
    }
}
