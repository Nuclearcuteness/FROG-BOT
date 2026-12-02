package p150R4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0213V;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0999L;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p085J7.AbstractC1965l;
import p091K4.C2377c;
import p100L4.C2792A;
import p100L4.EnumC2941u;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p133P4.C3510a;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p162T.AbstractC4389m;
import p167T4.AbstractC4537L;
import p167T4.C4556c0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p211Y4.EnumC5776s;
import p244c1.C6446a;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p282g5.AbstractC7504j;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C7829D4;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9802X7;
import p329l5.AbstractC9820Z7;
import p329l5.C9692L4;
import p329l5.C9758T;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: R4.w1 */
/* loaded from: classes3.dex */
public final class C3969w1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14598m;

    /* renamed from: n */
    public final /* synthetic */ int f14599n;

    /* renamed from: o */
    public final /* synthetic */ Object f14600o;

    /* renamed from: p */
    public final /* synthetic */ Object f14601p;

    /* renamed from: q */
    public final /* synthetic */ Object f14602q;

    public /* synthetic */ C3969w1(Object obj, int i8, Object obj2, Object obj3, int i9) {
        this.f14598m = i9;
        this.f14600o = obj;
        this.f14599n = i8;
        this.f14601p = obj2;
        this.f14602q = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        Object obj4;
        boolean z9;
        InterfaceC7738q interfaceC7738q;
        boolean z10;
        Object obj5;
        C7735n c7735n = C7735n.f31624m;
        final int i8 = this.f14599n;
        Object obj6 = C5145l.f20694a;
        C0900B c0900b = C0900B.f3255a;
        Object obj7 = this.f14602q;
        Object obj8 = this.f14601p;
        Object obj9 = this.f14600o;
        final int i9 = 1;
        switch (this.f14598m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    int i10 = 0;
                    for (Object obj10 : (List) obj9) {
                        int i11 = i10 + 1;
                        C6928a c6928a = null;
                        if (i10 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        C6928a m12224b = AbstractC6929b.m12224b(-1087616066, new C3964v1(0, (C3934p1) obj10), c5155q);
                        c5155q.m8506Y(-1746271574);
                        InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj8;
                        boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8516e(i10);
                        Object m8497O = c5155q.m8497O();
                        if (m8520g || m8497O == obj6) {
                            z8 = false;
                            Object c3959u1 = new C3959u1(i10, 0, interfaceC5042c, (InterfaceC5122Z) obj7);
                            c5155q.m8525i0(c3959u1);
                            obj4 = c3959u1;
                        } else {
                            z8 = false;
                            obj4 = m8497O;
                        }
                        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj4;
                        c5155q.m8536q(z8);
                        if (i10 == i8) {
                            c6928a = AbstractC3811O0.f13814a;
                        }
                        AbstractC4389m.m7495b(m12224b, interfaceC5040a, null, null, c6928a, false, null, null, c5155q, 6, 492);
                        i10 = i11;
                    }
                }
                return c0900b;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$ModalBottomSheet");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC7738q m10214e = AbstractC6079e.m10214e((InterfaceC7738q) obj9, 1.0f);
                    c5155q2.m8506Y(-1217959082);
                    C7735n c7735n2 = C7735n.f31624m;
                    C4556c0 c4556c0 = (C4556c0) obj8;
                    if (c4556c0 != null) {
                        c5155q2.m8506Y(5004770);
                        boolean m8516e = c5155q2.m8516e(i8);
                        Object m8497O2 = c5155q2.m8497O();
                        if (m8516e || m8497O2 == obj6) {
                            m8497O2 = new InterfaceC5045f() { // from class: T4.y
                                @Override // p186V6.InterfaceC5045f
                                /* renamed from: e */
                                public final Object mo360e(Object obj11, Object obj12, Object obj13) {
                                    InterfaceC0999L interfaceC0999L = (InterfaceC0999L) obj11;
                                    InterfaceC0996I interfaceC0996I = (InterfaceC0996I) obj12;
                                    C6446a c6446a = (C6446a) obj13;
                                    AbstractC5444k.m9028h(interfaceC0999L, "$this$layout");
                                    AbstractC5444k.m9028h(interfaceC0996I, "measurable");
                                    boolean m11056c = C6446a.m11056c(c6446a.f25979a);
                                    long j8 = c6446a.f25979a;
                                    if (m11056c) {
                                        int m11060g = C6446a.m11060g(j8) - i8;
                                        int m11062i = C6446a.m11062i(j8);
                                        j8 = C6446a.m11054a(j8, 0, 0, 0, m11060g < m11062i ? m11062i : m11060g, 7);
                                    }
                                    AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
                                    return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0158f(24, mo2100d));
                                }
                            };
                            c5155q2.m8525i0(m8497O2);
                        }
                        z9 = false;
                        c5155q2.m8536q(false);
                        interfaceC7738q = AbstractC6100a.m10273b(c7735n2, (InterfaceC5045f) m8497O2);
                    } else {
                        z9 = false;
                        interfaceC7738q = c7735n2;
                    }
                    c5155q2.m8536q(z9);
                    InterfaceC7738q mo483j = m10214e.mo483j(interfaceC7738q);
                    c5155q2.m8506Y(-1217931822);
                    C2792A c2792a = AbstractC10513V.f44630a;
                    InterfaceC7738q m10176b = c4556c0 != null ? AbstractC6065a.m10176b(AbstractC5427e.m8897J(c7735n2, c4556c0), C10548x.m17061c(0.72f, AbstractC7504j.m13027e(c5155q2)), c2792a) : c7735n2;
                    c5155q2.m8536q(false);
                    InterfaceC7738q m13358a = AbstractC7739r.m13358a(mo483j.mo483j(m10176b), new C0213V(3, 5));
                    float f8 = 18;
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(m13358a, f8, 0.0f, f8, f8, 2);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
                    int i12 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10201l);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    C0183B c0183b = C0183B.f648a;
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10222m(c0183b.m477a(AbstractC6075a.m10201l(c7735n2, 0.0f, 9, 0.0f, 12, 5), C7723b.f31612z), 30, 3), AbstractC1523g.m3266b(99)), AbstractC7504j.m13023a(c5155q2).f30952e, c2792a), c5155q2, 0);
                    ((C6928a) obj7).mo360e(c0183b, c5155q2, 6);
                    c5155q2.m8536q(true);
                }
                return c0900b;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C0230g m577h = AbstractC0240l.m577h(8);
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(c7735n, 0.0f, 6, 1);
                    c5155q3.m8506Y(-1224400529);
                    List list = (List) obj9;
                    EnumC5776s enumC5776s = (EnumC5776s) obj7;
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj8;
                    boolean m8524i = c5155q3.m8524i(list) | c5155q3.m8516e(enumC5776s.ordinal()) | c5155q3.m8520g(interfaceC5042c2);
                    int i13 = this.f14599n;
                    boolean m8516e2 = m8524i | c5155q3.m8516e(i13);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8516e2 || m8497O3 == obj6) {
                        m8497O3 = new C2377c(list, enumC5776s, interfaceC5042c2, i13, 5);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC12295c.m19527d(m10199j, null, null, false, m577h, null, null, false, (InterfaceC5042c) m8497O3, c5155q3, 24582, 238);
                }
                return c0900b;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4537L.m7584b(0, 2, c5155q4, null, "A server that is off is never asked for episodes and never offered in the player. At least one has to stay on.");
                    List<String> list2 = (List) obj9;
                    for (String str : list2) {
                        Set set = (Set) obj7;
                        boolean contains = set.contains(str);
                        boolean z11 = !contains;
                        C12263z1 c12263z1 = C12263z1.f51811a;
                        String m19477e = C12263z1.m19477e(str);
                        String str2 = C12263z1.f51824n.contains(str) ? "Fast" : null;
                        boolean z12 = contains || i8 > 1;
                        boolean equals = str.equals(AbstractC1147p.m2301M0(list2));
                        c5155q4.m8506Y(-1746271574);
                        InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) obj8;
                        boolean m8520g2 = c5155q4.m8520g(interfaceC5042c3) | c5155q4.m8524i(set) | c5155q4.m8520g(str);
                        Object m8497O4 = c5155q4.m8497O();
                        if (m8520g2 || m8497O4 == obj6) {
                            m8497O4 = new C3510a(interfaceC5042c3, set, str);
                            c5155q4.m8525i0(m8497O4);
                        }
                        c5155q4.m8536q(false);
                        AbstractC4537L.m7587e(m19477e, z11, (InterfaceC5042c) m8497O4, null, null, str2, z12, equals, c5155q4, 0, 24);
                    }
                }
                return c0900b;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    C9132P2 c9132p2 = (C9132P2) obj9;
                    AbstractC9778V1.m15956r("Episodes · " + c9132p2.f38357h, null, null, c5155q5, 0, 14);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj7;
                    EnumC2941u enumC2941u = (EnumC2941u) interfaceC5122Z.getValue();
                    c5155q5.m8506Y(5004770);
                    boolean m8520g3 = c5155q5.m8520g(interfaceC5122Z);
                    Object m8497O5 = c5155q5.m8497O();
                    Object obj11 = m8497O5;
                    if (m8520g3 || m8497O5 == obj6) {
                        Object c7829d4 = new C7829D4(21, interfaceC5122Z);
                        c5155q5.m8525i0(c7829d4);
                        obj11 = c7829d4;
                    }
                    c5155q5.m8536q(false);
                    AbstractC9778V1.m15943e(enumC2941u, (InterfaceC5040a) obj11, null, c5155q5, 0, 4);
                    int i14 = this.f14599n;
                    if (i14 > 1) {
                        float f9 = 18;
                        float f10 = 10;
                        C0253r0 c0253r0 = new C0253r0(f9, f10, f9, f10);
                        C0230g m577h2 = AbstractC0240l.m577h(8);
                        c5155q5.m8506Y(-1224400529);
                        C5130d0 c5130d0 = (C5130d0) obj8;
                        boolean m8520g4 = c5155q5.m8520g(interfaceC5122Z) | c5155q5.m8516e(i14) | c5155q5.m8520g(c9132p2) | c5155q5.m8520g(c5130d0);
                        Object m8497O6 = c5155q5.m8497O();
                        if (m8520g4 || m8497O6 == obj6) {
                            m8497O6 = new C2377c(i14, interfaceC5122Z, c9132p2, c5130d0, 9);
                            c5155q5.m8525i0(m8497O6);
                        }
                        c5155q5.m8536q(false);
                        AbstractC12295c.m19527d(null, null, c0253r0, false, m577h2, null, null, false, (InterfaceC5042c) m8497O6, c5155q5, 24960, 235);
                    }
                }
                return c0900b;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), 20, 8);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q6, 48);
                    int i15 = c5155q6.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q6.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q6, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q6.m8513c0();
                    if (c5155q6.f20739O) {
                        c5155q6.m8532m(c1388j2);
                    } else {
                        c5155q6.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q6, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q6, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i15))) {
                        AbstractC10303E.m16437A(i15, c5155q6, i15, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q6, m13360c2);
                    List list3 = (List) obj9;
                    final ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((C9132P2) it.next()).f38350a));
                    }
                    String m514o = AbstractC0203L.m514o(new StringBuilder(), i8, " UNREAD");
                    C3617M m6723a = C3617M.m6723a(AbstractC9820Z7.f41710i, 0L, AbstractC3488b.m6368I(11), null, null, 0L, null, null, 0, 0L, null, 16777213);
                    long j8 = ((C9180U6) obj8).f38631l;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    AbstractC4237E3.m7395b(m514o, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, m6723a, c5155q6, 0, 0, 65528);
                    final C9181U7 c9181u7 = (C9181U7) obj7;
                    if (i8 > 0) {
                        c5155q6.m8506Y(1272568648);
                        c5155q6.m8506Y(-1633490746);
                        boolean m8520g5 = c5155q6.m8520g(c9181u7) | c5155q6.m8524i(arrayList);
                        Object m8497O7 = c5155q6.m8497O();
                        if (m8520g5 || m8497O7 == obj6) {
                            z10 = false;
                            final boolean z13 = false ? 1 : 0;
                            Object obj12 = new InterfaceC5040a() { // from class: l5.F2
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    switch (z13) {
                                        case 0:
                                            C9181U7 c9181u72 = c9181u7;
                                            c9181u72.f38641c.m15209h(arrayList);
                                            break;
                                        default:
                                            C9181U7 c9181u73 = c9181u7;
                                            ArrayList arrayList2 = arrayList;
                                            C9071I4 c9071i4 = c9181u73.f38641c;
                                            c9071i4.m15210i(AbstractC1130L.m2241T((Set) c9071i4.f38005m.getValue(), AbstractC1147p.m2337w1(arrayList2)));
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q6.m8525i0(obj12);
                            obj5 = obj12;
                        } else {
                            z10 = false;
                            obj5 = m8497O7;
                        }
                        c5155q6.m8536q(z10);
                        AbstractC9778V1.m15941c("Mark all read", false, (InterfaceC5040a) obj5, null, 0, c5155q6, 54, 24);
                        c5155q6.m8536q(z10);
                    } else {
                        c5155q6.m8506Y(1272571660);
                        c5155q6.m8506Y(-1633490746);
                        boolean m8520g6 = c5155q6.m8520g(c9181u7) | c5155q6.m8524i(arrayList);
                        Object m8497O8 = c5155q6.m8497O();
                        Object obj13 = m8497O8;
                        if (m8520g6 || m8497O8 == obj6) {
                            Object obj14 = new InterfaceC5040a() { // from class: l5.F2
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    switch (i9) {
                                        case 0:
                                            C9181U7 c9181u72 = c9181u7;
                                            c9181u72.f38641c.m15209h(arrayList);
                                            break;
                                        default:
                                            C9181U7 c9181u73 = c9181u7;
                                            ArrayList arrayList2 = arrayList;
                                            C9071I4 c9071i4 = c9181u73.f38641c;
                                            c9071i4.m15210i(AbstractC1130L.m2241T((Set) c9071i4.f38005m.getValue(), AbstractC1147p.m2337w1(arrayList2)));
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q6.m8525i0(obj14);
                            obj13 = obj14;
                        }
                        c5155q6.m8536q(false);
                        AbstractC9778V1.m15941c("Mark all unread", false, (InterfaceC5040a) obj13, null, 0, c5155q6, 54, 24);
                        c5155q6.m8536q(false);
                    }
                    c5155q6.m8536q(true);
                }
                return c0900b;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue7 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    InterfaceC7738q m10199j2 = AbstractC6075a.m10199j(c7735n, 20, 0.0f, 2);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q7, 0);
                    int i16 = c5155q7.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q7.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q7, m10199j2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q7.m8513c0();
                    if (c5155q7.f20739O) {
                        c5155q7.m8532m(c1388j3);
                    } else {
                        c5155q7.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q7, m591a2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q7, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q7.f20739O || !AbstractC5444k.m9023c(c5155q7.m8497O(), Integer.valueOf(i16))) {
                        AbstractC10303E.m16437A(i16, c5155q7, i16, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q7, m13360c3);
                    C9132P2 c9132p22 = (C9132P2) obj9;
                    ArrayList m2297I0 = AbstractC1147p.m2297I0(AbstractC1148q.m2345h0(c9132p22.f38354e, c9132p22.f38353d, AbstractC1147p.m2302N0(1, c9132p22.f38364o)));
                    ArrayList arrayList2 = new ArrayList();
                    int size = m2297I0.size();
                    int i17 = 0;
                    while (i17 < size) {
                        Object obj15 = m2297I0.get(i17);
                        i17++;
                        if (!AbstractC7049p.m12354c1((String) obj15)) {
                            arrayList2.add(obj15);
                        }
                    }
                    AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(arrayList2), "  ·  ", null, null, 0, null, null, 62), null, ((C9180U6) obj8).f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41707f, c5155q7, 0, 1572864, 65530);
                    AbstractC4759u.m7893n(c5155q7, AbstractC6079e.m10216g(c7735n, 15));
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31608v, c5155q7, 6);
                    int i18 = c5155q7.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q7.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q7, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j4 = C1390k.f4891b;
                    c5155q7.m8513c0();
                    if (c5155q7.f20739O) {
                        c5155q7.m8532m(c1388j4);
                    } else {
                        c5155q7.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q7, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q7, m8533n4);
                    C1386i c1386i4 = C1390k.f4896g;
                    if (c5155q7.f20739O || !AbstractC5444k.m9023c(c5155q7.m8497O(), Integer.valueOf(i18))) {
                        AbstractC10303E.m16437A(i18, c5155q7, i18, c1386i4);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q7, m13360c4);
                    C11428g m6312Q = AbstractC3487a.m6312Q();
                    c5155q7.m8506Y(-1633490746);
                    C9181U7 c9181u72 = (C9181U7) obj7;
                    boolean m8520g7 = c5155q7.m8520g(c9181u72) | c5155q7.m8516e(i8);
                    Object m8497O9 = c5155q7.m8497O();
                    Object obj16 = m8497O9;
                    if (m8520g7 || m8497O9 == obj6) {
                        Object c9692l4 = new C9692L4(i8, c9181u72);
                        c5155q7.m8525i0(c9692l4);
                        obj16 = c9692l4;
                    }
                    c5155q7.m8536q(false);
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) ((AbstractC5442i) obj16);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    AbstractC9778V1.m15952n("Watch Live", m6312Q, interfaceC5040a2, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), false, false, c5155q7, 6, 48);
                    boolean m15208g = c9181u72.f38641c.m15208g(i8);
                    String str3 = m15208g ? "Saved" : "Save";
                    C11428g m4121q = m15208g ? AbstractC1965l.m4121q() : AbstractC5427e.m8933q();
                    c5155q7.m8506Y(-1633490746);
                    boolean m8520g8 = c5155q7.m8520g(c9181u72) | c5155q7.m8516e(i8);
                    Object m8497O10 = c5155q7.m8497O();
                    Object obj17 = m8497O10;
                    if (m8520g8 || m8497O10 == obj6) {
                        Object c9758t = new C9758T(c9181u72, i8, 6);
                        c5155q7.m8525i0(c9758t);
                        obj17 = c9758t;
                    }
                    c5155q7.m8536q(false);
                    AbstractC9778V1.m15952n(str3, m4121q, (InterfaceC5040a) obj17, null, false, false, c5155q7, 24576, 40);
                    c5155q7.m8536q(true);
                    c5155q7.m8536q(true);
                }
                return c0900b;
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    AbstractC9802X7.m15996i(this.f14599n, 0, c5155q8, (String) obj8, (List) ((InterfaceC5113U0) obj7).getValue(), (C9181U7) obj9);
                }
                return c0900b;
            default:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue9 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    C0253r0 m10190a = AbstractC6075a.m10190a(2, 16);
                    float f11 = 8;
                    C0230g m577h3 = AbstractC0240l.m577h(f11);
                    InterfaceC7738q m10199j3 = AbstractC6075a.m10199j(c7735n, 0.0f, f11, 1);
                    c5155q9.m8506Y(-1224400529);
                    C9071I4 c9071i4 = (C9071I4) obj9;
                    C9193W1 c9193w1 = (C9193W1) obj8;
                    boolean m8520g9 = c5155q9.m8520g(c9071i4) | c5155q9.m8520g(c9193w1);
                    int i19 = this.f14599n;
                    C9181U7 c9181u73 = (C9181U7) obj7;
                    boolean m8516e3 = m8520g9 | c5155q9.m8516e(i19) | c5155q9.m8520g(c9181u73);
                    Object m8497O11 = c5155q9.m8497O();
                    if (m8516e3 || m8497O11 == obj6) {
                        m8497O11 = new C2377c(c9071i4, i19, c9181u73, c9193w1, 13);
                        c5155q9.m8525i0(m8497O11);
                    }
                    c5155q9.m8536q(false);
                    AbstractC12295c.m19527d(m10199j3, null, m10190a, false, m577h3, null, null, false, (InterfaceC5042c) m8497O11, c5155q9, 24966, 234);
                }
                return c0900b;
        }
    }

    public /* synthetic */ C3969w1(Object obj, Object obj2, int i8, Object obj3, int i9) {
        this.f14598m = i9;
        this.f14600o = obj;
        this.f14601p = obj2;
        this.f14599n = i8;
        this.f14602q = obj3;
    }

    public /* synthetic */ C3969w1(Object obj, Object obj2, int i8, Object obj3, int i9, boolean z8) {
        this.f14598m = i9;
        this.f14600o = obj;
        this.f14602q = obj2;
        this.f14599n = i8;
        this.f14601p = obj3;
    }

    public C3969w1(List list, EnumC5776s enumC5776s, InterfaceC5042c interfaceC5042c, int i8) {
        this.f14598m = 2;
        this.f14600o = list;
        this.f14602q = enumC5776s;
        this.f14601p = interfaceC5042c;
        this.f14599n = i8;
    }

    public C3969w1(C9132P2 c9132p2, C9180U6 c9180u6, C9181U7 c9181u7, int i8) {
        this.f14598m = 6;
        this.f14600o = c9132p2;
        this.f14601p = c9180u6;
        this.f14602q = c9181u7;
        this.f14599n = i8;
    }
}
