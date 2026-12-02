package p329l5;

import android.content.Context;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import p005A4.AbstractC0165m;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1120B;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p102L6.EnumC2975a;
import p109M4.C3016L;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p150R4.C3797K2;
import p159S4.AbstractC4069E1;
import p159S4.C4079I;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p175U4.C4772H;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p264e5.C6976W;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p273f5.C7295r1;
import p291h5.C7600e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C7903K8;
import p302i7.C8382d;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p304j$.time.format.DateTimeFormatter;
import p304j$.util.concurrent.ConcurrentHashMap;
import p320k5.C9132P2;
import p320k5.C9150R3;
import p320k5.C9159S3;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9342l4;
import p320k5.C9352m4;
import p320k5.C9396r3;
import p320k5.C9405s3;
import p320k5.EnumC9062H4;
import p320k5.EnumC9351m3;
import p349o.AbstractC10303E;
import p357o7.C10363e;
import p408v0.C11428g;
import p442z0.AbstractC12295c;

/* renamed from: l5.J4 */
/* loaded from: classes3.dex */
public abstract class AbstractC9674J4 {

    /* renamed from: a */
    public static final List f40847a = AbstractC1148q.m2345h0("Football", "Soccer", "Basketball", "Baseball", "Hockey", "Tennis", "Combat Sports", "Motorsport", "Cricket", "Rugby", "Golf", "Volleyball", "Darts", "Snooker & Pool", "Badminton", "Athletics", "Australian Rules", "Bowling", "Chess", "Horse Racing", "Equestrian", "Gymnastics", "Handball", "Ice Skating", "Cycling", "Winter Sports", "Other Sports");

    /* renamed from: a */
    public static final void m15903a(final C9181U7 c9181u7, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        int i9;
        InterfaceC5122Z interfaceC5122Z2;
        C5112U c5112u;
        Object obj;
        Integer num;
        EnumC9062H4 enumC9062H4;
        InterfaceC5122Z interfaceC5122Z3;
        InterfaceC5122Z interfaceC5122Z4;
        LocalDate localDate;
        InterfaceC5122Z interfaceC5122Z5;
        List list;
        Object c9611c4;
        InterfaceC5122Z interfaceC5122Z6;
        Object obj2;
        InterfaceC5122Z interfaceC5122Z7;
        InterfaceC5122Z interfaceC5122Z8;
        List list2;
        List list3;
        C5155q c5155q2;
        C5155q c5155q3;
        C9181U7 c9181u72;
        c5155q.m8509a0(1209408617);
        int i10 = i8 | (c5155q.m8520g(c9181u7) ? 4 : 2);
        if ((i10 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
        } else {
            final C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj3 = C5145l.f20694a;
            C5112U c5112u2 = C5112U.f20651r;
            if (m8497O == obj3) {
                m8497O = AbstractC5157r.m8564S(LocalDate.now(), c5112u2);
                c5155q.m8525i0(m8497O);
            }
            final InterfaceC5122Z interfaceC5122Z9 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            EnumC9062H4 enumC9062H42 = c9181u7.f38639a;
            boolean m8516e = c5155q.m8516e(enumC9062H42.ordinal());
            Object m8497O2 = c5155q.m8497O();
            C5130d0 c5130d0 = c9181u7.f38633B;
            if (m8516e || m8497O2 == obj3) {
                m8497O2 = AbstractC5157r.m8562Q(AbstractC3487a.m6301E(c5130d0.m8389f() - 3, -3650, 3650));
                c5155q.m8525i0(m8497O2);
            }
            final C5130d0 c5130d02 = (C5130d0) m8497O2;
            c5155q.m8536q(false);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj3) {
                m8497O3 = new C10055z4(interfaceC5122Z9, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q, c0900b);
            LocalDate plusDays = ((LocalDate) interfaceC5122Z9.getValue()).plusDays(c5130d0.m8389f());
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(plusDays) | c5155q.m8516e(enumC9062H42.ordinal());
            Object m8497O4 = c5155q.m8497O();
            Object obj4 = C1157z.f3959m;
            if (m8520g || m8497O4 == obj3) {
                m8497O4 = AbstractC5157r.m8564S(obj4, c5112u2);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z10 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(plusDays) | c5155q.m8516e(enumC9062H42.ordinal());
            Object m8497O5 = c5155q.m8497O();
            if (m8520g2 || m8497O5 == obj3) {
                m8497O5 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u2);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) m8497O5;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = c5155q.m8520g(plusDays) | c5155q.m8516e(enumC9062H42.ordinal());
            Object m8497O6 = c5155q.m8497O();
            if (m8520g3 || m8497O6 == obj3) {
                m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) m8497O6;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g4 = c5155q.m8520g(plusDays) | c5155q.m8516e(enumC9062H42.ordinal());
            Object m8497O7 = c5155q.m8497O();
            if (m8520g4 || m8497O7 == obj3) {
                m8497O7 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O7);
            }
            final C5130d0 c5130d03 = (C5130d0) m8497O7;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8516e2 = c5155q.m8516e(enumC9062H42.ordinal()) | c5155q.m8520g(plusDays);
            Object m8497O8 = c5155q.m8497O();
            if (m8516e2 || m8497O8 == obj3) {
                m8497O8 = AbstractC5157r.m8563R(Instant.now().getEpochSecond());
                c5155q.m8525i0(m8497O8);
            }
            C5132e0 c5132e0 = (C5132e0) m8497O8;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8516e3 = c5155q.m8516e(enumC9062H42.ordinal()) | c5155q.m8520g(plusDays);
            Object m8497O9 = c5155q.m8497O();
            if (m8516e3 || m8497O9 == obj3) {
                m8497O9 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u2);
                c5155q.m8525i0(m8497O9);
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) m8497O9;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            int i11 = i10 & 14;
            boolean m8520g5 = (i11 == 4) | c5155q.m8520g(c5132e0);
            Object m8497O10 = c5155q.m8497O();
            if (m8520g5 || m8497O10 == obj3) {
                interfaceC5122Z = interfaceC5122Z13;
                m8497O10 = new C9593A4(c9181u7, c5132e0, null);
                c5155q.m8525i0(m8497O10);
            } else {
                interfaceC5122Z = interfaceC5122Z13;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(plusDays, enumC9062H42, (InterfaceC5044e) m8497O10, c5155q);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d03, c5155q, -1224400529);
            boolean m8520g6 = c5155q.m8520g(interfaceC5122Z11) | c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(interfaceC5122Z12) | (i11 == 4) | c5155q.m8524i(plusDays) | c5155q.m8524i(context);
            Object m8497O11 = c5155q.m8497O();
            if (m8520g6 || m8497O11 == obj3) {
                i9 = i11;
                interfaceC5122Z2 = interfaceC5122Z11;
                c5112u = c5112u2;
                obj = obj4;
                num = m7229o;
                enumC9062H4 = enumC9062H42;
                m8497O11 = new C9602B4(c9181u7, plusDays, context, interfaceC5122Z10, interfaceC5122Z2, interfaceC5122Z12, null);
                interfaceC5122Z3 = interfaceC5122Z10;
                interfaceC5122Z4 = interfaceC5122Z12;
                localDate = plusDays;
                c5155q.m8525i0(m8497O11);
            } else {
                num = m7229o;
                interfaceC5122Z3 = interfaceC5122Z10;
                interfaceC5122Z4 = interfaceC5122Z12;
                enumC9062H4 = enumC9062H42;
                localDate = plusDays;
                interfaceC5122Z2 = interfaceC5122Z11;
                c5112u = c5112u2;
                obj = obj4;
                i9 = i11;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8588i(localDate, enumC9062H4, num, (InterfaceC5044e) m8497O11, c5155q);
            Object[] objArr = {enumC9062H4};
            c5155q.m8506Y(1849434622);
            Object m8497O12 = c5155q.m8497O();
            if (m8497O12 == obj3) {
                m8497O12 = new C9405s3(25);
                c5155q.m8525i0(m8497O12);
            }
            c5155q.m8536q(false);
            final InterfaceC5122Z interfaceC5122Z14 = interfaceC5122Z2;
            final InterfaceC5122Z interfaceC5122Z15 = interfaceC5122Z4;
            InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O12, c5155q, 3072, 6);
            Object obj5 = (List) interfaceC5122Z3.getValue();
            Object obj6 = (String) interfaceC5122Z16.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g7 = c5155q.m8520g(obj5) | c5155q.m8520g(obj6);
            Object m8497O13 = c5155q.m8497O();
            if (m8520g7 || m8497O13 == obj3) {
                m8497O13 = m15909g((String) interfaceC5122Z16.getValue(), (List) interfaceC5122Z3.getValue());
                c5155q.m8525i0(m8497O13);
            }
            List list4 = (List) m8497O13;
            boolean m8516e4 = c5155q.m8516e(enumC9062H4.ordinal()) | AbstractC4069E1.m7239y(c5155q, false, -1633490746, list4);
            Object m8497O14 = c5155q.m8497O();
            if (m8516e4 || m8497O14 == obj3) {
                if (enumC9062H4 == EnumC9062H4.f37941v) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj7 : list4) {
                        InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z16;
                        String str = ((C9765T6) obj7).f41347g;
                        if (AbstractC7049p.m12354c1(str)) {
                            str = "Other Sports";
                        }
                        Object obj8 = linkedHashMap.get(str);
                        if (obj8 == null) {
                            obj8 = AbstractC5147m.m8453x(str, linkedHashMap);
                        }
                        ((List) obj8).add(obj7);
                        interfaceC5122Z16 = interfaceC5122Z17;
                    }
                    interfaceC5122Z5 = interfaceC5122Z16;
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        arrayList.add(new C9887g7((String) entry.getKey(), (List) entry.getValue()));
                        list4 = list4;
                    }
                    list = list4;
                    m8497O14 = AbstractC1147p.m2324j1(arrayList, new C7903K8(23, new C9661I0(7)));
                } else {
                    interfaceC5122Z5 = interfaceC5122Z16;
                    list = list4;
                    m8497O14 = obj;
                }
                c5155q.m8525i0(m8497O14);
            } else {
                interfaceC5122Z5 = interfaceC5122Z16;
                list = list4;
            }
            final List list5 = (List) m8497O14;
            c5155q.m8536q(false);
            Object obj9 = (List) interfaceC5122Z3.getValue();
            long m8391f = c5132e0.m8391f();
            Object obj10 = (String) interfaceC5122Z5.getValue();
            c5155q.m8506Y(-1224400529);
            boolean m8520g8 = c5155q.m8520g(obj9) | c5155q.m8518f(m8391f) | c5155q.m8516e(enumC9062H4.ordinal()) | c5155q.m8520g(obj10);
            Object m8497O15 = c5155q.m8497O();
            if (m8520g8 || m8497O15 == obj3) {
                Object m15909g = enumC9062H4 == EnumC9062H4.f37941v ? m15909g((String) interfaceC5122Z5.getValue(), m15908f(c5132e0.m8391f(), (List) interfaceC5122Z3.getValue())) : obj;
                c5155q.m8525i0(m15909g);
                m8497O15 = m15909g;
            }
            List list6 = (List) m8497O15;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g9 = c5155q.m8520g(localDate) | c5155q.m8516e(enumC9062H4.ordinal());
            Object m8497O16 = c5155q.m8497O();
            C1120B c1120b = C1120B.f3914m;
            if (m8520g9 || m8497O16 == obj3) {
                m8497O16 = AbstractC5157r.m8564S(c1120b, c5112u);
                c5155q.m8525i0(m8497O16);
            }
            InterfaceC5122Z interfaceC5122Z18 = (InterfaceC5122Z) m8497O16;
            c5155q.m8536q(false);
            Object obj11 = (String) interfaceC5122Z5.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g10 = c5155q.m8520g(obj11) | c5155q.m8520g(localDate);
            Object m8497O17 = c5155q.m8497O();
            if (m8520g10 || m8497O17 == obj3) {
                m8497O17 = AbstractC5157r.m8564S(c1120b, c5112u);
                c5155q.m8525i0(m8497O17);
            }
            InterfaceC5122Z interfaceC5122Z19 = (InterfaceC5122Z) m8497O17;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g11 = c5155q.m8520g(localDate) | c5155q.m8516e(enumC9062H4.ordinal());
            Object m8497O18 = c5155q.m8497O();
            if (m8520g11 || m8497O18 == obj3) {
                m8497O18 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O18);
            }
            InterfaceC5122Z interfaceC5122Z20 = (InterfaceC5122Z) m8497O18;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = (i9 == 4) | c5155q.m8524i(list5) | c5155q.m8520g(interfaceC5122Z20) | c5155q.m8520g(interfaceC5122Z18);
            Object m8497O19 = c5155q.m8497O();
            if (m8524i || m8497O19 == obj3) {
                interfaceC5122Z6 = interfaceC5122Z18;
                InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z5;
                obj2 = obj3;
                interfaceC5122Z7 = interfaceC5122Z21;
                interfaceC5122Z8 = interfaceC5122Z19;
                list2 = list6;
                list3 = list;
                c5155q2 = c5155q;
                c9611c4 = new C9611C4(c9181u7, list5, interfaceC5122Z20, interfaceC5122Z6, null);
                c5155q2.m8525i0(c9611c4);
            } else {
                InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z5;
                obj2 = obj3;
                interfaceC5122Z7 = interfaceC5122Z22;
                interfaceC5122Z6 = interfaceC5122Z18;
                interfaceC5122Z8 = interfaceC5122Z19;
                c9611c4 = m8497O19;
                list2 = list6;
                list3 = list;
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8588i(localDate, enumC9062H4, list5, (InterfaceC5044e) c9611c4, c5155q2);
            FillElement fillElement = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap = C0194G0.f664w;
            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q2).f675k);
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 30, 7);
            C0230g m577h = AbstractC0240l.m577h(10);
            c5155q2.m8506Y(-1224400529);
            final List list7 = list2;
            boolean m8520g12 = (i9 == 4) | c5155q2.m8520g(c9180u6) | c5155q2.m8520g(c5130d02) | c5155q2.m8524i(localDate) | c5155q2.m8520g(interfaceC5122Z7) | c5155q2.m8520g(interfaceC5122Z14) | c5155q2.m8520g(interfaceC5122Z15) | c5155q2.m8520g(interfaceC5122Z3) | c5155q2.m8524i(list3) | c5155q2.m8520g(c5130d03) | c5155q2.m8524i(list7);
            final InterfaceC5122Z interfaceC5122Z23 = interfaceC5122Z;
            final InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z8;
            boolean m8520g13 = m8520g12 | c5155q2.m8520g(interfaceC5122Z23) | c5155q2.m8524i(list5) | c5155q2.m8520g(interfaceC5122Z6) | c5155q2.m8520g(interfaceC5122Z24);
            Object m8497O20 = c5155q2.m8497O();
            if (m8520g13 || m8497O20 == obj2) {
                final InterfaceC5122Z interfaceC5122Z25 = interfaceC5122Z7;
                final InterfaceC5122Z interfaceC5122Z26 = interfaceC5122Z6;
                final InterfaceC5122Z interfaceC5122Z27 = interfaceC5122Z3;
                final LocalDate localDate2 = localDate;
                final List list8 = list3;
                m8497O20 = new InterfaceC5042c() { // from class: l5.x4
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj12) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj12;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                        C9181U7 c9181u73 = c9181u7;
                        C9180U6 c9180u62 = c9180u6;
                        AbstractC0203L.m501b(interfaceC0425y, "title", new C6928a(new C9726P2(c9181u73, c9180u62, 1), true, 1704660733), 2);
                        InterfaceC5122Z interfaceC5122Z28 = interfaceC5122Z9;
                        AbstractC0203L.m501b(interfaceC0425y, "dates", new C6928a(new C4079I(c5130d02, c9181u73, interfaceC5122Z28, 22), true, 1549397044), 2);
                        LocalDate localDate3 = localDate2;
                        AbstractC0203L.m501b(interfaceC0425y, "date", new C6928a(new C3016L(localDate3, 25, c9180u62), true, -1797080523), 2);
                        InterfaceC5122Z interfaceC5122Z29 = interfaceC5122Z25;
                        AbstractC0203L.m501b(interfaceC0425y, "guide-search", new C6928a(new C9687L(c9181u73, interfaceC5122Z29, 1), true, -848590794), 2);
                        InterfaceC5122Z interfaceC5122Z30 = interfaceC5122Z14;
                        boolean booleanValue = ((Boolean) interfaceC5122Z30.getValue()).booleanValue();
                        InterfaceC5122Z interfaceC5122Z31 = interfaceC5122Z27;
                        List list9 = list8;
                        InterfaceC5122Z interfaceC5122Z32 = interfaceC5122Z15;
                        if (!booleanValue && !((Boolean) interfaceC5122Z32.getValue()).booleanValue() && !((List) interfaceC5122Z31.getValue()).isEmpty() && list9.isEmpty()) {
                            AbstractC0203L.m501b(interfaceC0425y, "no-matches", new C6928a(new C9669J(10, c9180u62), true, 2124156504), 2);
                        }
                        if (((Boolean) interfaceC5122Z30.getValue()).booleanValue()) {
                            AbstractC0203L.m501b(interfaceC0425y, "loading", new C6928a(new C9669J(11, c9180u62), true, 957907151), 2);
                        }
                        if (((Boolean) interfaceC5122Z32.getValue()).booleanValue()) {
                            AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C9638F4(c9180u62, c5130d03, 0), true, 1906396880), 2);
                        }
                        boolean booleanValue2 = ((Boolean) interfaceC5122Z30.getValue()).booleanValue();
                        EnumC9062H4 enumC9062H43 = c9181u73.f38639a;
                        if (!booleanValue2 && !((Boolean) interfaceC5122Z32.getValue()).booleanValue() && ((List) interfaceC5122Z31.getValue()).isEmpty() && (enumC9062H43 != EnumC9062H4.f37941v || !AbstractC5444k.m9023c(localDate3, (LocalDate) interfaceC5122Z28.getValue()))) {
                            AbstractC0203L.m501b(interfaceC0425y, "empty", new C6928a(new C9726P2(c9181u73, c9180u62, 2), true, -1440080687), 2);
                        }
                        EnumC9062H4 enumC9062H44 = EnumC9062H4.f37941v;
                        if (enumC9062H43 == enumC9062H44 && !((Boolean) interfaceC5122Z30.getValue()).booleanValue() && ((!((Boolean) interfaceC5122Z32.getValue()).booleanValue() || !((List) interfaceC5122Z31.getValue()).isEmpty()) && AbstractC5444k.m9023c(localDate3, (LocalDate) interfaceC5122Z28.getValue()))) {
                            boolean m12354c1 = AbstractC7049p.m12354c1((String) interfaceC5122Z29.getValue());
                            List list10 = list7;
                            if (m12354c1 || !list10.isEmpty()) {
                                C9887g7 c9887g7 = new C9887g7("On Now", list10);
                                InterfaceC5122Z interfaceC5122Z33 = interfaceC5122Z23;
                                AbstractC0203L.m501b(interfaceC0425y, "live-now-header", new C6928a(new C3016L(c9887g7, 26, interfaceC5122Z33), true, -491590958), 2);
                                if (((Boolean) interfaceC5122Z33.getValue()).booleanValue()) {
                                    if (list10.isEmpty()) {
                                        AbstractC0203L.m501b(interfaceC0425y, "live-now-empty", new C6928a(new C9669J(9, c9180u62), true, -402001208), 2);
                                    }
                                    interfaceC0425y.mo988c(list10.size(), new C8382d(new C6976W(27), 19, list10), new C7295r1(29, list10, false), new C6928a(new C9812Z(list10, c9181u73, 4), true, -1091073711));
                                }
                            }
                        }
                        if (enumC9062H43 == enumC9062H44) {
                            for (C9887g7 c9887g72 : list5) {
                                boolean m12354c12 = AbstractC7049p.m12354c1((String) interfaceC5122Z29.getValue());
                                InterfaceC5122Z interfaceC5122Z34 = interfaceC5122Z26;
                                InterfaceC5122Z interfaceC5122Z35 = interfaceC5122Z24;
                                boolean contains = m12354c12 ? ((Set) interfaceC5122Z34.getValue()).contains(c9887g72.f42159a) : !((Set) interfaceC5122Z35.getValue()).contains(c9887g72.f42159a);
                                AbstractC0203L.m501b(interfaceC0425y, AbstractC5147m.m8427F("sport-header|", c9887g72.f42159a), new C6928a(new C4772H(c9887g72, contains, interfaceC5122Z29, interfaceC5122Z34, interfaceC5122Z35, 6), true, -1749221887), 2);
                                if (contains) {
                                    C3797K2 c3797k2 = new C3797K2(12, c9887g72);
                                    List list11 = c9887g72.f42160b;
                                    interfaceC0425y.mo988c(list11.size(), new C8382d(c3797k2, 21, list11), new C9647G4(1, list11), new C6928a(new C9812Z(list11, c9181u73, 6), true, -1091073711));
                                }
                            }
                        } else {
                            interfaceC0425y.mo988c(list9.size(), new C8382d(new C6976W(28), 20, list9), new C9647G4(0, list9), new C6928a(new C9812Z(list9, c9181u73, 5), true, -1091073711));
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q3 = c5155q;
                c9181u72 = c9181u7;
                c5155q3.m8525i0(m8497O20);
            } else {
                c9181u72 = c9181u7;
                c5155q3 = c5155q2;
            }
            c5155q3.m8536q(false);
            AbstractC12295c.m19526c(m493a, null, m10192c, m577h, null, null, false, (InterfaceC5042c) m8497O20, c5155q3, 24960, 234);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u72, i8, 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x005c  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m15904b(final C9765T6 c9765t6, final C9181U7 c9181u7, int i8, C5155q c5155q, final int i9, final int i10) {
        int i11;
        boolean m8524i;
        Object m8497O;
        int i12;
        C1386i c1386i;
        C9132P2 m15345m;
        C1386i c1386i2;
        C1388j c1388j;
        C1386i c1386i3;
        C1386i c1386i4;
        EnumC9062H4 enumC9062H4;
        EnumC9062H4 enumC9062H42;
        C1386i c1386i5;
        int i13;
        C9180U6 c9180u6;
        ?? r02;
        C5155q c5155q2;
        final int i14;
        C5155q c5155q3;
        C5155q c5155q4 = c5155q;
        c5155q4.m8509a0(714979038);
        int i15 = (c5155q4.m8524i(c9765t6) ? 4 : 2) | i9 | (c5155q4.m8520g(c9181u7) ? 32 : 16);
        int i16 = i10 & 4;
        if (i16 != 0) {
            i15 |= 384;
        } else if ((i9 & 384) == 0) {
            i11 = i8;
            i15 |= c5155q4.m8516e(i11) ? 256 : 128;
            if ((i15 & 147) == 146 || !c5155q4.m8487E()) {
                int i17 = i16 == 0 ? 16 : i11;
                C9180U6 c9180u62 = (C9180U6) c5155q4.m8530l(AbstractC9778V1.f41423a);
                C7735n c7735n = C7735n.f31624m;
                InterfaceC7738q m15964z = AbstractC9778V1.m15964z(AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), i17, 0.0f, 2), c9180u62, 12, c9180u62.f38627h, c9180u62.f38629j, false, false, 240);
                EnumC9062H4 enumC9062H43 = EnumC9062H4.f37941v;
                EnumC9062H4 enumC9062H44 = c9181u7.f38639a;
                boolean z8 = enumC9062H44 == enumC9062H43 || c9765t6.f41345e != null;
                c5155q4.m8506Y(-1633490746);
                m8524i = ((i15 & 112) != 32) | c5155q4.m8524i(c9765t6);
                m8497O = c5155q4.m8497O();
                if (!m8524i || m8497O == C5145l.f20694a) {
                    m8497O = new C9804Y0(c9181u7, 8, c9765t6);
                    c5155q4.m8525i0(m8497O);
                }
                c5155q4.m8536q(false);
                InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10179e(m15964z, z8, null, null, (InterfaceC5040a) m8497O, 6), 10);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q4, 48);
                i12 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n = c5155q4.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10197h);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8531l0();
                } else {
                    c5155q4.m8532m(c1388j2);
                }
                C1386i c1386i6 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i6, c5155q4, m589b);
                C1386i c1386i7 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i7, c5155q4, m8533n);
                c1386i = C1390k.f4896g;
                if (!c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q4, i12, c1386i);
                }
                C1386i c1386i8 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i8, c5155q4, m13360c);
                Integer num = c9765t6.f41345e;
                m15345m = num == null ? c9181u7.f38640b.m15345m(num.intValue()) : null;
                c5155q4.m8506Y(-1997731451);
                if (m15345m == null) {
                    i13 = i17;
                    c9180u6 = c9180u62;
                    c1388j = c1388j2;
                    c1386i2 = c1386i7;
                    c1386i3 = c1386i8;
                    c1386i4 = c1386i6;
                    enumC9062H4 = enumC9062H43;
                    enumC9062H42 = enumC9062H44;
                    c1386i5 = c1386i;
                    r02 = 0;
                    AbstractC9778V1.m15939a(m15345m, AbstractC6075a.m10201l(AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n, 54), 75), 0.0f, 0.0f, 8, 0.0f, 11), 0.0f, 0, false, 0, 0, null, null, c5155q4, 24624, 492);
                } else {
                    c1386i2 = c1386i7;
                    c1388j = c1388j2;
                    c1386i3 = c1386i8;
                    c1386i4 = c1386i6;
                    enumC9062H4 = enumC9062H43;
                    enumC9062H42 = enumC9062H44;
                    c1386i5 = c1386i;
                    i13 = i17;
                    c9180u6 = c9180u62;
                    r02 = 0;
                }
                c5155q4.m8536q(r02);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q4, r02);
                int i18 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q4.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q4, layoutWeightElement);
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8532m(c1388j);
                } else {
                    c5155q4.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q4, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q4, m8533n2);
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i18))) {
                    AbstractC10303E.m16437A(i18, c5155q4, i18, c1386i5);
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q4, m13360c2);
                C9132P2 c9132p2 = m15345m;
                C9180U6 c9180u63 = c9180u6;
                int i19 = i13;
                AbstractC4237E3.m7395b(c9765t6.f41341a, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC9820Z7.f41705d, c5155q, 0, 1575984, 55290);
                C3617M c3617m = AbstractC9820Z7.f41708g;
                AbstractC4237E3.m7395b(c9765t6.f41342b, null, c9180u63.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65530);
                C5155q c5155q5 = c5155q;
                c5155q5.m8506Y(1266101705);
                Long l8 = c9765t6.f41344d;
                C5155q c5155q6 = c5155q5;
                if (l8 != null) {
                    String format = Instant.ofEpochSecond(l8.longValue()).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("h:mm a"));
                    AbstractC5444k.m9027g(format, "format(...)");
                    AbstractC4237E3.m7395b(format, null, c9180u63.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 0, 1572864, 65530);
                    c5155q6 = c5155q;
                }
                c5155q6.m8536q(false);
                String str = c9765t6.f41352l;
                EnumC9062H4 enumC9062H45 = enumC9062H4;
                EnumC9062H4 enumC9062H46 = enumC9062H42;
                if (c9132p2 != null && enumC9062H46 == enumC9062H45) {
                    c5155q6.m8506Y(594814605);
                    c5155q6.m8506Y(1266113827);
                    C5155q c5155q7 = c5155q6;
                    if (c9765t6.f41351k == null) {
                        c5155q7 = c5155q6;
                        if (!AbstractC7049p.m12354c1(str)) {
                            AbstractC4237E3.m7395b(c9765t6.f41352l, null, c9180u63.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65530);
                            c5155q7 = c5155q;
                        }
                    }
                    c5155q7.m8536q(false);
                    String upperCase = c9132p2.f38352c.toUpperCase(Locale.ROOT);
                    AbstractC4237E3.m7395b(AbstractC0165m.m378A(upperCase, "toUpperCase(...)", "OPEN ", upperCase, " IN FROGMODE  →"), null, c9180u63.f38620a, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, AbstractC9820Z7.f41710i, c5155q, 0, 1575984, 55290);
                    C5155q c5155q8 = c5155q;
                    c5155q8.m8536q(false);
                    c5155q2 = c5155q8;
                } else if (enumC9062H46 == enumC9062H45) {
                    c5155q6.m8506Y(595316557);
                    c5155q6.m8506Y(1266130206);
                    C5155q c5155q9 = c5155q6;
                    if (!AbstractC7049p.m12354c1(str)) {
                        AbstractC4237E3.m7395b(c9765t6.f41352l, null, c9180u63.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65530);
                        c5155q9 = c5155q;
                    }
                    c5155q9.m8536q(false);
                    AbstractC4237E3.m7395b("Stream not provided yet", null, c9180u63.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 6, 1572864, 65530);
                    C5155q c5155q10 = c5155q;
                    c5155q10.m8536q(false);
                    c5155q2 = c5155q10;
                } else {
                    c5155q6.m8506Y(595528938);
                    c5155q6.m8536q(false);
                    c5155q2 = c5155q6;
                }
                c5155q2.m8536q(true);
                c5155q2.m8536q(true);
                i14 = i19;
                c5155q3 = c5155q2;
            } else {
                c5155q4.m8500S();
                i14 = i11;
                c5155q3 = c5155q4;
            }
            C5154p0 m8541v = c5155q3.m8541v();
            if (m8541v != null) {
                m8541v.f20721d = new InterfaceC5044e() { // from class: l5.y4
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                        C9181U7 c9181u72 = c9181u7;
                        int i20 = i14;
                        AbstractC9674J4.m15904b(C9765T6.this, c9181u72, i20, (C5155q) obj, m8587h0, i10);
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        i11 = i8;
        if ((i15 & 147) == 146) {
        }
        if (i16 == 0) {
        }
        C9180U6 c9180u622 = (C9180U6) c5155q4.m8530l(AbstractC9778V1.f41423a);
        C7735n c7735n2 = C7735n.f31624m;
        InterfaceC7738q m15964z2 = AbstractC9778V1.m15964z(AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n2, 1.0f), i17, 0.0f, 2), c9180u622, 12, c9180u622.f38627h, c9180u622.f38629j, false, false, 240);
        EnumC9062H4 enumC9062H432 = EnumC9062H4.f37941v;
        EnumC9062H4 enumC9062H442 = c9181u7.f38639a;
        if (enumC9062H442 == enumC9062H432) {
        }
        c5155q4.m8506Y(-1633490746);
        m8524i = ((i15 & 112) != 32) | c5155q4.m8524i(c9765t6);
        m8497O = c5155q4.m8497O();
        if (!m8524i) {
        }
        m8497O = new C9804Y0(c9181u7, 8, c9765t6);
        c5155q4.m8525i0(m8497O);
        c5155q4.m8536q(false);
        InterfaceC7738q m10197h2 = AbstractC6075a.m10197h(AbstractC6065a.m10179e(m15964z2, z8, null, null, (InterfaceC5040a) m8497O, 6), 10);
        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q4, 48);
        i12 = c5155q4.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q4.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q4, m10197h2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q4.m8513c0();
        if (c5155q4.f20739O) {
        }
        C1386i c1386i62 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i62, c5155q4, m589b2);
        C1386i c1386i72 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i72, c5155q4, m8533n3);
        c1386i = C1390k.f4896g;
        if (!c5155q4.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q4, i12, c1386i);
        C1386i c1386i82 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i82, c5155q4, m13360c3);
        Integer num2 = c9765t6.f41345e;
        if (num2 == null) {
        }
        c5155q4.m8506Y(-1997731451);
        if (m15345m == null) {
        }
        c5155q4.m8536q(r02);
        if (1.0f > 0.0d) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0460  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m15905c(C9887g7 c9887g7, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8, int i9) {
        boolean z10;
        boolean z11;
        long j8;
        long j9;
        int i10;
        C1386i c1386i;
        String str;
        String str2;
        String upperCase;
        String str3;
        C5155q c5155q2;
        String str4;
        String str5;
        boolean z12;
        c5155q.m8509a0(694021275);
        int i11 = (c5155q.m8524i(c9887g7) ? 4 : 2) | i8 | (c5155q.m8522h(z8) ? 32 : 16);
        int i12 = i9 & 4;
        if (i12 != 0) {
            i11 |= 384;
        } else if ((i8 & 384) == 0) {
            z10 = z9;
            i11 |= c5155q.m8522h(z10) ? 256 : 128;
            if (((i11 | (!c5155q.m8524i(interfaceC5040a) ? 2048 : 1024)) & 1171) == 1170 || !c5155q.m8487E()) {
                z11 = i12 == 0 ? false : z10;
                C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
                long j10 = !z11 ? c9180u6.f38622c : c9180u6.f38620a;
                C7735n c7735n = C7735n.f31624m;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), 16, 2);
                float f8 = 12;
                long j11 = !z8 ? c9180u6.f38628i : c9180u6.f38627h;
                if (z8) {
                    j8 = j11;
                    j9 = c9180u6.f38629j;
                } else {
                    j8 = j11;
                    j9 = j10;
                }
                InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC6065a.m10179e(AbstractC9778V1.m15964z(m10198i, c9180u6, f8, j8, j9, false, z8, 176), false, null, null, interfaceC5040a, 7), 14, 13);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                i10 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i2);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j);
                }
                C1386i c1386i2 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i2, c5155q, m589b);
                C1386i c1386i3 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n);
                c1386i = C1390k.f4896g;
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                String str6 = c9887g7.f42159a;
                if (z11) {
                    switch (str6.hashCode()) {
                        case -2128102205:
                            if (str6.equals("Hockey")) {
                                str = "HK";
                                break;
                            }
                            str = "OT";
                            break;
                        case -1901016001:
                            if (str6.equals("Motorsport")) {
                                str = "RX";
                                break;
                            }
                            str = "OT";
                            break;
                        case -1813189239:
                            if (str6.equals("Soccer")) {
                                str = "SC";
                                break;
                            }
                            str = "OT";
                            break;
                        case -1793456901:
                            if (str6.equals("Tennis")) {
                                str = "TN";
                                break;
                            }
                            str = "OT";
                            break;
                        case -1656446864:
                            if (str6.equals("Baseball")) {
                                str = "BS";
                                break;
                            }
                            str = "OT";
                            break;
                        case -1598014511:
                            if (str6.equals("Cricket")) {
                                str = "CR";
                                break;
                            }
                            str = "OT";
                            break;
                        case -1574352667:
                            if (str6.equals("Basketball")) {
                                str = "BB";
                                break;
                            }
                            str = "OT";
                            break;
                        case -1402885117:
                            if (str6.equals("Cycling")) {
                                str = "CY";
                                break;
                            }
                            str = "OT";
                            break;
                        case -738329286:
                            if (str6.equals("Winter Sports")) {
                                str = "WS";
                                break;
                            }
                            str = "OT";
                            break;
                        case -357110459:
                            if (str6.equals("Australian Rules")) {
                                str = "AF";
                                break;
                            }
                            str = "OT";
                            break;
                        case -218001069:
                            if (str6.equals("Athletics")) {
                                str = "AT";
                                break;
                            }
                            str = "OT";
                            break;
                        case -2005530:
                            if (str6.equals("Badminton")) {
                                str = "BD";
                                break;
                            }
                            str = "OT";
                            break;
                        case 2225282:
                            if (str6.equals("Golf")) {
                                str = "GF";
                                break;
                            }
                            str = "OT";
                            break;
                        case 65074912:
                            if (str6.equals("Chess")) {
                                str = "CH";
                                break;
                            }
                            str = "OT";
                            break;
                        case 65802420:
                            if (str6.equals("Darts")) {
                                str = "DT";
                                break;
                            }
                            str = "OT";
                            break;
                        case 66411278:
                            if (str6.equals("Handball")) {
                                str = "HB";
                                break;
                            }
                            str = "OT";
                            break;
                        case 79316411:
                            if (str6.equals("Rugby")) {
                                str = "RG";
                                break;
                            }
                            str = "OT";
                            break;
                        case 459313037:
                            if (str6.equals("Football")) {
                                str = "FB";
                                break;
                            }
                            str = "OT";
                            break;
                        case 479023659:
                            if (str6.equals("Combat Sports")) {
                                str = "KO";
                                break;
                            }
                            str = "OT";
                            break;
                        case 833136652:
                            if (str6.equals("Volleyball")) {
                                str = "VB";
                                break;
                            }
                            str = "OT";
                            break;
                        case 1185104177:
                            if (str6.equals("Horse Racing")) {
                                str = "HR";
                                break;
                            }
                            str = "OT";
                            break;
                        case 1267473058:
                            if (str6.equals("Ice Skating")) {
                                str = "IS";
                                break;
                            }
                            str = "OT";
                            break;
                        case 1474689689:
                            if (str6.equals("Snooker & Pool")) {
                                str = "SP";
                                break;
                            }
                            str = "OT";
                            break;
                        case 1736757408:
                            if (str6.equals("Bowling")) {
                                str = "BW";
                                break;
                            }
                            str = "OT";
                            break;
                        case 1838464481:
                            if (str6.equals("Equestrian")) {
                                str = "EQ";
                                break;
                            }
                            str = "OT";
                            break;
                        case 1989500106:
                            if (str6.equals("Gymnastics")) {
                                str = "GY";
                                break;
                            }
                            str = "OT";
                            break;
                        default:
                            str = "OT";
                            break;
                    }
                } else {
                    str = "LIVE";
                }
                C3617M c3617m = AbstractC9820Z7.f41710i;
                AbstractC4237E3.m7395b(str, AbstractC6079e.m10225p(c7735n, !z11 ? 46 : 34), j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65528);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                int i13 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, layoutWeightElement);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q, m591a);
                AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n2);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q, i13, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                if (z11) {
                    upperCase = "ON NOW";
                    str2 = str6;
                } else {
                    str2 = str6;
                    upperCase = str2.toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                }
                String str7 = str2;
                AbstractC4237E3.m7395b(upperCase, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41704c, c5155q, 0, 1572864, 65530);
                List list = c9887g7.f42160b;
                if (!z11) {
                    str3 = list.size() + " SCHEDULED " + (list.size() == 1 ? "GAME" : "GAMES");
                } else if (list.isEmpty()) {
                    str3 = "NO LIVE GAMES";
                } else {
                    str3 = list.size() + " " + (list.size() == 1 ? "GAME" : "GAMES") + " IN PROGRESS";
                }
                AbstractC4237E3.m7395b(str3, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65530);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                C11428g m7654p = z8 ? AbstractC4587d.m7654p() : AbstractC3488b.m6364E();
                if (z8) {
                    str5 = "Collapse ";
                    str4 = str7;
                } else {
                    str4 = str7;
                    str5 = "Show ";
                }
                AbstractC4239F0.m7398b(m7654p, AbstractC5147m.m8427F(str5, str4), AbstractC6079e.m10221l(c7735n, 28), z8 ? j10 : c9180u6.f38631l, c5155q2, 384, 0);
                c5155q2.m8536q(true);
                z12 = z11;
            } else {
                c5155q.m8500S();
                c5155q2 = c5155q;
                z12 = z10;
            }
            C5154p0 m8541v = c5155q2.m8541v();
            if (m8541v != null) {
                m8541v.f20721d = new C7600e(c9887g7, z8, z12, interfaceC5040a, i8, i9, 2);
                return;
            }
            return;
        }
        z10 = z9;
        if (((i11 | (!c5155q.m8524i(interfaceC5040a) ? 2048 : 1024)) & 1171) == 1170) {
        }
        if (i12 == 0) {
        }
        C9180U6 c9180u62 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
        long j102 = !z11 ? c9180u62.f38622c : c9180u62.f38620a;
        C7735n c7735n2 = C7735n.f31624m;
        InterfaceC7738q m10198i3 = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n2, 1.0f), 16, 2);
        float f82 = 12;
        if (!z8) {
        }
        if (z8) {
        }
        InterfaceC7738q m10198i22 = AbstractC6075a.m10198i(AbstractC6065a.m10179e(AbstractC9778V1.m15964z(m10198i3, c9180u62, f82, j8, j9, false, z8, 176), false, null, null, interfaceC5040a, 7), 14, 13);
        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
        i10 = c5155q.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10198i22);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        C1386i c1386i22 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i22, c5155q, m589b2);
        C1386i c1386i32 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i32, c5155q, m8533n3);
        c1386i = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
        C1386i c1386i42 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i42, c5155q, m13360c3);
        String str62 = c9887g7.f42159a;
        if (z11) {
        }
        C3617M c3617m2 = AbstractC9820Z7.f41710i;
        AbstractC4237E3.m7395b(str, AbstractC6079e.m10225p(c7735n2, !z11 ? 46 : 34), j102, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 0, 1572864, 65528);
        if (1.0f > 0.0d) {
        }
    }

    /* renamed from: d */
    public static final List m15906d(InterfaceC5122Z interfaceC5122Z) {
        return (List) interfaceC5122Z.getValue();
    }

    /* renamed from: e */
    public static final List m15907e(List list, LocalDate localDate, Map map) {
        AbstractC5444k.m9028h(list, "events");
        AbstractC5444k.m9028h(localDate, "day");
        List<C9150R3> list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        for (C9150R3 c9150r3 : list2) {
            arrayList.add(m15910h(c9150r3, localDate, (C9132P2) map.get(c9150r3)));
        }
        return AbstractC1147p.m2324j1(arrayList, new C7903K8(22, new C9661I0(5)));
    }

    /* renamed from: f */
    public static final List m15908f(long j8, List list) {
        long m15573w;
        AbstractC5444k.m9028h(list, "releases");
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            C9765T6 c9765t6 = (C9765T6) obj;
            if (c9765t6.f41348h && c9765t6.f41344d != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            C9765T6 c9765t62 = (C9765T6) obj2;
            if (c9765t62.f41344d != null) {
                EnumC9351m3 enumC9351m3 = EnumC9351m3.f39394n;
                EnumC9351m3 enumC9351m32 = c9765t62.f41351k;
                if (enumC9351m32 != enumC9351m3 && enumC9351m32 != EnumC9351m3.f39395o && enumC9351m32 != EnumC9351m3.f39397q) {
                    arrayList2.add(obj2);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj3 = arrayList2.get(i9);
            i9++;
            C9765T6 c9765t63 = (C9765T6) obj3;
            Set<String> set = c9765t63.f41350j;
            ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(set, 10));
            for (String str : set) {
                Locale locale = Locale.ROOT;
                arrayList4.add(new C0911j(AbstractC0203L.m516q(locale, "ROOT", str, locale, "toLowerCase(...)"), c9765t63));
            }
            AbstractC1154w.m2361v0(arrayList3, arrayList4);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size2 = arrayList3.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj4 = arrayList3.get(i10);
            i10++;
            C0911j c0911j = (C0911j) obj4;
            String str2 = (String) c0911j.f3268m;
            Object obj5 = linkedHashMap.get(str2);
            if (obj5 == null) {
                obj5 = AbstractC5147m.m8453x(str2, linkedHashMap);
            }
            ((List) obj5).add((C9765T6) c0911j.f3269n);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list3 = (List) entry.getValue();
            ArrayList arrayList5 = new ArrayList();
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                Long l8 = ((C9765T6) it.next()).f41344d;
                if (l8 != null) {
                    arrayList5.add(l8);
                }
            }
            linkedHashMap2.put(key, AbstractC1125G.m2232k0(AbstractC1147p.m2340z1(AbstractC1147p.m2323i1(AbstractC1147p.m2295G0(arrayList5)))));
        }
        ArrayList arrayList6 = new ArrayList();
        int size3 = arrayList.size();
        while (i8 < size3) {
            Object obj6 = arrayList.get(i8);
            i8++;
            C9765T6 c9765t64 = (C9765T6) obj6;
            Long l9 = c9765t64.f41344d;
            if (l9 != null) {
                long longValue = l9.longValue();
                EnumC9351m3 enumC9351m33 = c9765t64.f41351k;
                if (enumC9351m33 == null || enumC9351m33 == EnumC9351m3.f39393m) {
                    if (enumC9351m33 == EnumC9351m3.f39393m) {
                        m15573w = Long.MAX_VALUE;
                    } else {
                        C9352m4 c9352m4 = C9352m4.f39410a;
                        m15573w = C9352m4.m15573w(c9765t64.f41347g) + longValue;
                    }
                    if (longValue <= j8 && j8 < m15573w) {
                        Set<String> set2 = c9765t64.f41350j;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            for (String str3 : set2) {
                                Locale locale2 = Locale.ROOT;
                                Map map = (Map) linkedHashMap2.get(AbstractC0203L.m516q(locale2, "ROOT", str3, locale2, "toLowerCase(...)"));
                                Long l10 = map != null ? (Long) map.get(l9) : null;
                                if (l10 == null || j8 < l10.longValue()) {
                                    arrayList6.add(obj6);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        return AbstractC1147p.m2324j1(arrayList6, new C9661I0(6));
    }

    /* renamed from: g */
    public static final List m15909g(String str, List list) {
        AbstractC5444k.m9028h(list, "rows");
        AbstractC5444k.m9028h(str, "search");
        if (AbstractC7049p.m12354c1(str)) {
            return list;
        }
        List m12328h = new C7047n("\\s+").m12328h(AbstractC7049p.m12333E1(str).toString(), 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C9765T6 c9765t6 = (C9765T6) obj;
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(c9765t6.f41341a, c9765t6.f41342b, c9765t6.f41347g, c9765t6.f41346f), " ", null, null, 0, null, null, 62);
            List list2 = m12328h;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!AbstractC7049p.m12340O0(m2306R0, (String) it.next(), true)) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0147, code lost:
    
        if (r22.f38460j == p320k5.EnumC9351m3.f39393m) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0163  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C9765T6 m15910h(C9150R3 c9150r3, LocalDate localDate, C9132P2 c9132p2) {
        Object m7903z;
        boolean z8;
        String str;
        String str2;
        List list = c9150r3.f38456f;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C9159S3) it.next()).f38506b);
        }
        ArrayList m2318d1 = AbstractC1147p.m2318d1(arrayList, c9150r3.f38453c);
        ArrayList arrayList2 = new ArrayList();
        int size = m2318d1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2318d1.get(i8);
            i8++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList2.get(i9);
            i9++;
            AbstractC0165m.m382E((String) obj2, arrayList3);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj3 = arrayList3.get(i10);
            i10++;
            Locale locale = Locale.ROOT;
            if (hashSet.add(AbstractC0203L.m516q(locale, "ROOT", (String) obj3, locale, "toLowerCase(...)"))) {
                arrayList4.add(obj3);
            }
        }
        String str3 = (String) AbstractC1147p.m2301M0(arrayList4);
        if (str3 == null) {
            str3 = "";
        }
        if (AbstractC7049p.m12354c1(str3)) {
            str3 = (c9132p2 == null || (str2 = c9132p2.f38352c) == null) ? null : AbstractC7049p.m12333E1(str2).toString();
            if (str3 == null) {
                str3 = "";
            }
        }
        String str4 = str3;
        try {
            C9352m4 c9352m4 = C9352m4.f39410a;
            m7903z = Long.valueOf(C9352m4.m15566o(c9150r3, localDate));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Long l8 = (Long) m7903z;
        ConcurrentHashMap concurrentHashMap = C9396r3.f39652a;
        boolean z9 = C9396r3.m15625d(c9150r3) != null;
        ArrayList m15285d = c9150r3.m15285d();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size4 = m15285d.size();
        int i11 = 0;
        while (i11 < size4) {
            Object obj4 = m15285d.get(i11);
            i11++;
            linkedHashSet.add(((C9159S3) obj4).f38505a);
        }
        String m2306R0 = AbstractC1147p.m2306R0(arrayList4, " · ", null, null, 0, null, null, 62);
        if (AbstractC7049p.m12354c1(m2306R0)) {
            m2306R0 = AbstractC7049p.m12354c1(str4) ? "Channel to be announced" : str4;
        }
        String str5 = m2306R0;
        String str6 = c9132p2 != null ? c9132p2.f38361l : null;
        String str7 = str6 == null ? "" : str6;
        Integer valueOf = c9132p2 != null ? Integer.valueOf(c9132p2.f38350a) : null;
        if (AbstractC7049p.m12354c1(str4)) {
            str4 = c9150r3.f38452b;
        }
        String str8 = str4;
        if (c9150r3.m15283b()) {
            if (z9) {
            }
            if (!AbstractC7049p.m12340O0(c9150r3.f38457g, "upcoming", true)) {
                z8 = true;
                String str9 = (String) AbstractC1147p.m2300L0(linkedHashSet);
                String str10 = str9 != null ? "" : str9;
                str = c9150r3.f38461k;
                if (AbstractC7049p.m12354c1(str)) {
                    str = z9 ? "Live status unconfirmed" : "Schedule estimate";
                }
                return new C9765T6(c9150r3.f38452b, str5, str7, l8, valueOf, str8, c9150r3.f38454d, z8, str10, linkedHashSet, c9150r3.f38460j, str);
            }
        }
        z8 = false;
        String str92 = (String) AbstractC1147p.m2300L0(linkedHashSet);
        if (str92 != null) {
        }
        str = c9150r3.f38461k;
        if (AbstractC7049p.m12354c1(str)) {
        }
        return new C9765T6(c9150r3.f38452b, str5, str7, l8, valueOf, str8, c9150r3.f38454d, z8, str10, linkedHashSet, c9150r3.f38460j, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (r7 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15911i(AbstractC3097c abstractC3097c) {
        C9656H4 c9656h4;
        int i8;
        LocalDate now;
        if (abstractC3097c instanceof C9656H4) {
            c9656h4 = (C9656H4) abstractC3097c;
            int i9 = c9656h4.f40756r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9656h4.f40756r = i9 - Integer.MIN_VALUE;
                Object obj = c9656h4.f40755q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9656h4.f40756r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    now = LocalDate.now();
                    C9352m4 c9352m4 = C9352m4.f39410a;
                    AbstractC5444k.m9025e(now);
                    c9656h4.f40754p = now;
                    c9656h4.f40756r = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9342l4(now, null), c9656h4);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    now = c9656h4.f40754p;
                    AbstractC4759u.m7881Y(obj);
                }
                C10363e c10363e = AbstractC7655P.f31475a;
                C9665I4 c9665i4 = new C9665I4((List) obj, now, null);
                c9656h4.f40754p = null;
                c9656h4.f40756r = 2;
                Object m13216H = AbstractC7635F.m13216H(c10363e, c9665i4, c9656h4);
                return m13216H != enumC2975a ? enumC2975a : m13216H;
            }
        }
        c9656h4 = new C9656H4(abstractC3097c);
        Object obj2 = c9656h4.f40755q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9656h4.f40756r;
        if (i8 != 0) {
        }
        C10363e c10363e2 = AbstractC7655P.f31475a;
        C9665I4 c9665i42 = new C9665I4((List) obj2, now, null);
        c9656h4.f40754p = null;
        c9656h4.f40756r = 2;
        Object m13216H2 = AbstractC7635F.m13216H(c10363e2, c9665i42, c9656h4);
        if (m13216H2 != enumC2975a2) {
        }
    }
}
