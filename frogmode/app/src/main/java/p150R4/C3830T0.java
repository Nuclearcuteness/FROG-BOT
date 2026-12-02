package p150R4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.data.model.Media;
import com.anilili.data.model.StreamItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p078J.C1856f0;
import p078J.C1858g0;
import p091K4.C2294V9;
import p109M4.C3018N;
import p141Q4.AbstractC3673N;
import p141Q4.C3679c;
import p141Q4.C3699w;
import p159S4.C4127Y0;
import p159S4.C4180q1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4288P1;
import p162T.AbstractC4352e2;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p174U3.AbstractC4759u;
import p175U4.C4785j;
import p184V4.AbstractC4925I1;
import p184V4.C4970d1;
import p184V4.C4978g0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5273I1;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p228a5.AbstractC5927D0;
import p228a5.EnumC6010t;
import p235b1.C6307i;
import p239b5.C6371W;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6971Q;
import p266e7.AbstractC7049p;
import p266e7.C7057x;
import p273f5.AbstractC7278m;
import p273f5.C7272k;
import p277g0.C7368u;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC8276x5;
import p300i5.C7874I;
import p300i5.C7993U6;
import p320k5.C9132P2;
import p320k5.C9144Q5;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.C9935m1;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p446z4.EnumC12436d;

/* renamed from: R4.T0 */
/* loaded from: classes3.dex */
public final class C3830T0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f13907m = 3;

    /* renamed from: n */
    public final /* synthetic */ Object f13908n;

    /* renamed from: o */
    public final /* synthetic */ Object f13909o;

    /* renamed from: p */
    public final /* synthetic */ Object f13910p;

    /* renamed from: q */
    public final /* synthetic */ Object f13911q;

    /* renamed from: r */
    public final /* synthetic */ Object f13912r;

    /* renamed from: s */
    public final /* synthetic */ Object f13913s;

    /* renamed from: t */
    public final /* synthetic */ Object f13914t;

    /* renamed from: u */
    public final /* synthetic */ Object f13915u;

    public C3830T0(C3679c c3679c, C3699w c3699w, List list, InterfaceC5122Z interfaceC5122Z, C10257p c10257p, InterfaceC5122Z interfaceC5122Z2, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z3) {
        this.f13909o = c3679c;
        this.f13910p = c3699w;
        this.f13911q = list;
        this.f13908n = interfaceC5122Z;
        this.f13912r = c10257p;
        this.f13913s = interfaceC5122Z2;
        this.f13914t = interfaceC5042c;
        this.f13915u = interfaceC5122Z3;
    }

    /* renamed from: f */
    public static final void m7057f(C10257p c10257p, InterfaceC5042c interfaceC5042c, List list, boolean z8, C5155q c5155q) {
        Object obj = interfaceC5042c;
        c5155q.m8506Y(-1941298018);
        boolean z9 = false;
        int i8 = 0;
        for (Object obj2 : list) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C7272k c7272k = (C7272k) obj2;
            boolean z10 = z8 && i8 == 0;
            String str = c7272k.f29559b;
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            if (z10) {
                interfaceC7738q = AbstractC4537L.m7594l(AbstractC6093a.m10257b(interfaceC7738q, c10257p), true);
            }
            c5155q.m8506Y(-1571574100);
            String str2 = c7272k.f29560c;
            C6928a m12224b = str2 != null ? AbstractC6929b.m12224b(1664717211, new C3018N(str2, 12), c5155q) : null;
            c5155q.m8536q(z9);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(obj) | c5155q.m8520g(c7272k);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C6971Q(obj, 6, c7272k);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(z9);
            AbstractC4554b0.m7596b(str, interfaceC7738q, null, null, (InterfaceC5040a) m8497O, false, false, false, false, null, null, m12224b, c5155q, 0, 0, 4076);
            obj = interfaceC5042c;
            i8 = i9;
            z9 = false;
        }
        c5155q.m8536q(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ac, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r3.m8497O(), java.lang.Integer.valueOf(r5)) == false) goto L27;
     */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        String str;
        C5155q c5155q;
        C7735n c7735n;
        boolean z9;
        C7735n c7735n2;
        boolean z10;
        boolean z11;
        Object obj4;
        boolean z12;
        boolean z13;
        C7735n c7735n3 = C7735n.f31624m;
        C0900B c0900b = C0900B.f3255a;
        Object obj5 = this.f13915u;
        Object obj6 = this.f13914t;
        Object obj7 = this.f13909o;
        Object obj8 = this.f13908n;
        Object obj9 = C5145l.f20694a;
        Object obj10 = this.f13911q;
        Object obj11 = this.f13913s;
        Object obj12 = this.f13910p;
        Object obj13 = this.f13912r;
        switch (this.f13907m) {
            case 0:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4537L.m7586d(6, 2, c5155q2, null, "This title");
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj8;
                    boolean z14 = ((String) interfaceC5122Z.getValue()) == null;
                    InterfaceC7738q m7594l = AbstractC4537L.m7594l(c7735n3, true);
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj7;
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj12;
                    boolean m8520g = c5155q2.m8520g(interfaceC5040a) | c5155q2.m8520g(interfaceC5040a2);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == obj9) {
                        z8 = false;
                        m8497O = new C3822R0(interfaceC5040a, interfaceC5040a2, 0);
                        c5155q2.m8525i0(m8497O);
                    } else {
                        z8 = false;
                    }
                    c5155q2.m8536q(z8);
                    AbstractC4554b0.m7596b("Details", m7594l, "Synopsis, seasons and every episode", null, (InterfaceC5040a) m8497O, z14, false, false, false, null, null, null, c5155q2, 390, 0, 8136);
                    EnumC12436d enumC12436d = (EnumC12436d) obj10;
                    if (enumC12436d == null || (str = AbstractC5147m.m8448s(new StringBuilder("Only from this row. Your "), enumC12436d.f52431m, " list stays as it is")) == null) {
                        str = "Only from this row";
                    }
                    String str2 = str;
                    boolean z15 = ((String) interfaceC5122Z.getValue()) == null;
                    c5155q2.m8506Y(-1633490746);
                    Object obj14 = (C0799B) obj13;
                    boolean m8524i = c5155q2.m8524i(obj14) | c5155q2.m8520g(interfaceC5040a2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8524i || m8497O2 == obj9) {
                        m8497O2 = new C1471x(obj14, 4, interfaceC5040a2);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7596b("Remove from Continue watching", null, str2, null, (InterfaceC5040a) m8497O2, z15, true, false, false, null, null, null, c5155q2, 1572870, 0, 8074);
                    c5155q2.m8506Y(-1399527716);
                    if (enumC12436d == null) {
                        AbstractC4537L.m7586d(6, 2, c5155q2, null, "Your list");
                        AbstractC4582z.m7610i("Sign in to AniList or MyAnimeList to move this title between lists.", null, null, c5155q2, 6, 6);
                        c5155q2.m8536q(false);
                    } else {
                        c5155q2.m8536q(false);
                        AbstractC4537L.m7586d(0, 2, c5155q2, null, "Move on ".concat(enumC12436d.f52431m));
                        c5155q2.m8506Y(-1399517700);
                        Iterator it = AbstractC3838V0.f13944a.iterator();
                        while (it.hasNext()) {
                            C3831T1 c3831t1 = (C3831T1) it.next();
                            String str3 = c3831t1.f13917b;
                            String str4 = c3831t1.f13916a;
                            Object obj15 = (String) obj6;
                            boolean equals = str4.equals(obj15);
                            boolean equals2 = str4.equals((String) interfaceC5122Z.getValue());
                            boolean z16 = ((String) interfaceC5122Z.getValue()) == null;
                            boolean equals3 = str4.equals("DROPPED");
                            c5155q2.m8506Y(-1224400529);
                            C10207e c10207e = (C10207e) obj5;
                            Iterator it2 = it;
                            Object obj16 = (C0799B) obj13;
                            boolean m8520g2 = c5155q2.m8520g(obj15) | c5155q2.m8524i(c10207e) | c5155q2.m8524i(obj16);
                            Object obj17 = (InterfaceC5040a) obj12;
                            boolean m8520g3 = m8520g2 | c5155q2.m8520g(obj17) | c5155q2.m8520g(c3831t1);
                            Object m8497O3 = c5155q2.m8497O();
                            if (m8520g3 || m8497O3 == obj9) {
                                m8497O3 = new C3826S0(c3831t1, obj15, c10207e, interfaceC5122Z, (InterfaceC5122Z) obj11, obj16, obj17, (EnumC12436d) obj10, 0);
                                c5155q2.m8525i0(m8497O3);
                            }
                            c5155q2.m8536q(false);
                            AbstractC4537L.m7588f(str3, equals, (InterfaceC5040a) m8497O3, null, c3831t1.f13919d, z16, equals2, equals3, false, c3831t1.f13918c, c5155q2, 100663296, 8);
                            it = it2;
                        }
                        c5155q2.m8536q(false);
                        String str5 = (String) ((InterfaceC5122Z) obj11).getValue();
                        if (str5 != null) {
                            AbstractC4582z.m7610i(str5, null, EnumC4526A.f17482o, c5155q2, 384, 2);
                        }
                    }
                }
                return c0900b;
            case 1:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    Media media = (Media) obj7;
                    String m7030j0 = AbstractC3780G1.m7030j0(media);
                    if (m7030j0 == null) {
                        m7030j0 = (String) ((C7368u) obj12).get(Integer.valueOf(media.getId()));
                    }
                    String str6 = m7030j0;
                    String str7 = (String) ((C7368u) obj10).get(Integer.valueOf(media.getId()));
                    float f8 = AbstractC4925I1.f19757a;
                    C5130d0 c5130d0 = (C5130d0) obj6;
                    int m8389f = c5130d0.m8389f();
                    List list = (List) obj13;
                    int size = list.size();
                    c5155q3.m8506Y(-1633490746);
                    boolean m8520g4 = c5155q3.m8520g(c5130d0) | c5155q3.m8524i(list);
                    Object m8497O4 = c5155q3.m8497O();
                    if (m8520g4 || m8497O4 == obj9) {
                        m8497O4 = new C4180q1(4, c5130d0, list);
                        c5155q3.m8525i0(m8497O4);
                    }
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O4;
                    Object m507h = AbstractC0203L.m507h(5004770, c5155q3, false);
                    if (m507h == obj9) {
                        m507h = new C4785j(6, (InterfaceC5122Z) obj8);
                        c5155q3.m8525i0(m507h);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4925I1.m8186f(media, str6, str7, m8389f, size, (InterfaceC5042c) obj11, interfaceC5042c, (InterfaceC5042c) m507h, (C10257p) obj5, c5155q3, 113246208);
                }
                return c0900b;
            case 2:
                InterfaceC0267y0 interfaceC0267y0 = (InterfaceC0267y0) obj;
                C5155q c5155q4 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC0267y0, "$this$PageFilterRow");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= c5155q4.m8520g(interfaceC0267y0) ? 4 : 2;
                }
                if ((intValue3 & 19) != 18 || !c5155q4.m8487E()) {
                    for (C3855Z1 c3855z1 : AbstractC5927D0.f23408a) {
                        if (AbstractC5444k.m9023c(c3855z1.f14023a, (String) obj8)) {
                            AbstractC5852a.m9671j(c3855z1.f14024b, AbstractC5927D0.f23408a, (InterfaceC5042c) obj7, AbstractC6079e.m10225p(c7735n3, 150), c5155q4, 3072);
                            for (C3855Z1 c3855z12 : AbstractC5927D0.f23409b) {
                                if (AbstractC5444k.m9023c(c3855z12.f14023a, (String) obj11)) {
                                    AbstractC5852a.m9671j(c3855z12.f14024b, AbstractC5927D0.f23409b, (InterfaceC5042c) obj12, AbstractC6079e.m10225p(c7735n3, 196), c5155q4, 3072);
                                    ArrayList arrayList = AbstractC5927D0.f23410c;
                                    int size2 = arrayList.size();
                                    int i8 = 0;
                                    while (i8 < size2) {
                                        Object obj18 = arrayList.get(i8);
                                        i8++;
                                        C3855Z1 c3855z13 = (C3855Z1) obj18;
                                        if (AbstractC5444k.m9023c(c3855z13.f14023a, ((EnumC6010t) obj5).name())) {
                                            ArrayList arrayList2 = AbstractC5927D0.f23410c;
                                            c5155q4.m8506Y(5004770);
                                            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj10;
                                            boolean m8520g5 = c5155q4.m8520g(interfaceC5042c2);
                                            Object m8497O5 = c5155q4.m8497O();
                                            if (m8520g5 || m8497O5 == obj9) {
                                                m8497O5 = new C4970d1(interfaceC5042c2, 2);
                                                c5155q4.m8525i0(m8497O5);
                                            }
                                            c5155q4.m8536q(false);
                                            AbstractC5852a.m9671j(c3855z13.f14024b, arrayList2, (InterfaceC5042c) m8497O5, AbstractC6079e.m10225p(c7735n3, 210), c5155q4, 3072);
                                            AbstractC3673N.m6832a((String) obj6, (InterfaceC5042c) obj13, "Filter by title", interfaceC0267y0.mo536a(c7735n3, 1.0f, true), null, 0, null, null, null, null, null, false, false, null, 40, AbstractC1523g.m3265a(), c5155q4, 384, 24576, 16368);
                                        }
                                    }
                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                c5155q4.m8500S();
                return c0900b;
            case 3:
                C0183B c0183b = (C0183B) obj;
                C5155q c5155q5 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c0183b, "$this$MidnightDialogHost");
                if ((intValue4 & 6) == 0) {
                    intValue4 |= c5155q5.m8520g(c0183b) ? 4 : 2;
                }
                if ((intValue4 & 19) == 18 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4537L.m7584b(0, 2, c5155q5, null, "Choose a title, then one of its wide pictures. It fills the app's background, darkened so posters and text stay readable.");
                    C7735n c7735n4 = C7735n.f31624m;
                    float f9 = 10;
                    AbstractC4759u.m7893n(c5155q5, AbstractC6079e.m10216g(c7735n4, f9));
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj8;
                    C10257p c10257p = (C10257p) obj13;
                    if (((C3679c) obj7).m6847i()) {
                        c5155q5.m8506Y(-1095174051);
                        String str8 = (String) interfaceC5122Z2.getValue();
                        c5155q5.m8506Y(5004770);
                        Object m8497O6 = c5155q5.m8497O();
                        if (m8497O6 == obj9) {
                            m8497O6 = new C6371W(8, interfaceC5122Z2);
                            c5155q5.m8525i0(m8497O6);
                        }
                        InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O6;
                        c5155q5.m8536q(false);
                        c5155q5.m8506Y(-1633490746);
                        boolean z17 = (intValue4 & 14) == 4;
                        Object m8497O7 = c5155q5.m8497O();
                        if (z17 || m8497O7 == obj9) {
                            m8497O7 = new C4978g0(c0183b, c10257p, 5);
                            c5155q5.m8525i0(m8497O7);
                        }
                        c5155q5.m8536q(false);
                        AbstractC3673N.m6832a(str8, interfaceC5042c3, "Search for a title", null, null, 3, null, (InterfaceC5040a) m8497O7, null, null, (C3699w) obj12, false, false, null, 0.0f, null, c5155q5, 197040, 0, 64344);
                        c5155q = c5155q5;
                        c5155q.m8536q(false);
                    } else {
                        c5155q = c5155q5;
                        c5155q.m8506Y(-1094811072);
                        String str9 = (String) interfaceC5122Z2.getValue();
                        InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n4, 1.0f);
                        C1522f m3266b = AbstractC1523g.m3266b(9);
                        C1858g0 c1858g0 = new C1858g0(3, 119);
                        c5155q.m8506Y(1849434622);
                        Object m8497O8 = c5155q.m8497O();
                        if (m8497O8 == obj9) {
                            m8497O8 = new C7057x(1);
                            c5155q.m8525i0(m8497O8);
                        }
                        c5155q.m8536q(false);
                        C1856f0 c1856f0 = new C1856f0(null, (InterfaceC5042c) m8497O8, 47);
                        c5155q.m8506Y(5004770);
                        Object m8497O9 = c5155q.m8497O();
                        if (m8497O9 == obj9) {
                            m8497O9 = new C6371W(9, interfaceC5122Z2);
                            c5155q.m8525i0(m8497O9);
                        }
                        c5155q.m8536q(false);
                        AbstractC4288P1.m7427a(str9, (InterfaceC5042c) m8497O9, m10214e, false, null, null, AbstractC7278m.f29578a, null, null, null, false, null, c1858g0, c1856f0, true, 0, 0, m3266b, null, c5155q, 12583344, 12779520, 6061944);
                        c5155q.m8536q(false);
                    }
                    AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n4, 8));
                    InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) obj6;
                    if (AbstractC7049p.m12354c1((String) interfaceC5122Z2.getValue())) {
                        c5155q.m8506Y(-1093458294);
                        c5155q.m8506Y(241821754);
                        List list2 = (List) obj10;
                        if (list2.isEmpty()) {
                            c7735n = c7735n4;
                            z9 = false;
                        } else {
                            c7735n = c7735n4;
                            z9 = false;
                            AbstractC4537L.m7586d(54, 0, c5155q, AbstractC6075a.m10201l(c7735n, 0.0f, 6, 0.0f, 4, 5), "Recently watched");
                            m7057f(c10257p, interfaceC5042c4, list2, true, c5155q);
                        }
                        c5155q.m8536q(z9);
                        c5155q.m8506Y(241828099);
                        InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) obj5;
                        if (((List) interfaceC5122Z3.getValue()).isEmpty()) {
                            c7735n2 = c7735n;
                            z10 = false;
                        } else {
                            c7735n2 = c7735n;
                            z10 = false;
                            AbstractC4537L.m7586d(54, 0, c5155q, AbstractC6075a.m10201l(c7735n, 0.0f, f9, 0.0f, 4, 5), "Trending");
                            m7057f(c10257p, interfaceC5042c4, (List) interfaceC5122Z3.getValue(), list2.isEmpty(), c5155q);
                        }
                        c5155q.m8536q(z10);
                        if (list2.isEmpty() && ((List) interfaceC5122Z3.getValue()).isEmpty()) {
                            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.m10214e(c7735n2, 1.0f), 24);
                            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                            int i9 = c5155q.f20740P;
                            InterfaceC5142j0 m8533n = c5155q.m8533n();
                            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
                            InterfaceC1392l.f4899d.getClass();
                            C1388j c1388j = C1390k.f4891b;
                            c5155q.m8513c0();
                            if (c5155q.f20739O) {
                                c5155q.m8532m(c1388j);
                            } else {
                                c5155q.m8531l0();
                            }
                            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                            C1386i c1386i = C1390k.f4896g;
                            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
                            }
                            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                            AbstractC4352e2.m7457b((float) 2.5d, 0, 390, 26, 0L, 0L, c5155q, AbstractC6079e.m10221l(c7735n2, 28));
                            c5155q.m8536q(true);
                        }
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-1093716431);
                        InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) obj11;
                        if (((List) interfaceC5122Z4.getValue()).isEmpty()) {
                            c5155q.m8506Y(-1093679479);
                            AbstractC4537L.m7584b(6, 2, c5155q, null, "No titles match yet. Keep typing, or try the English or Japanese name.");
                            z11 = false;
                            c5155q.m8536q(false);
                        } else {
                            z11 = false;
                            c5155q.m8506Y(-1093556254);
                            m7057f(c10257p, interfaceC5042c4, (List) interfaceC5122Z4.getValue(), true, c5155q);
                            c5155q.m8536q(false);
                        }
                        c5155q.m8536q(z11);
                    }
                }
                return c0900b;
            default:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q6 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC7738q, "frame");
                if ((intValue5 & 6) == 0) {
                    intValue5 |= c5155q6.m8520g(interfaceC7738q) ? 4 : 2;
                }
                if ((intValue5 & 19) == 18 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                    return c0900b;
                }
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(interfaceC7738q, C10548x.f44714b, AbstractC10513V.f44630a);
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
                int i10 = c5155q6.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q6.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q6, m10176b);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q6.m8513c0();
                if (c5155q6.f20739O) {
                    c5155q6.m8532m(c1388j2);
                } else {
                    c5155q6.m8531l0();
                }
                C1386i c1386i2 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i2, c5155q6, m587e2);
                C1386i c1386i3 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i3, c5155q6, m8533n2);
                C1386i c1386i4 = C1390k.f4896g;
                if (!c5155q6.f20739O) {
                    obj4 = obj6;
                    break;
                } else {
                    obj4 = obj6;
                }
                AbstractC10303E.m16437A(i10, c5155q6, i10, c1386i4);
                C1386i c1386i5 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i5, c5155q6, m13360c2);
                C9144Q5 c9144q5 = (C9144Q5) ((InterfaceC5122Z) obj13).getValue();
                c5155q6.m8506Y(732161162);
                InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) obj8;
                if (c9144q5 != null && ((String) interfaceC5122Z5.getValue()) == null) {
                    StreamItem m15279c = c9144q5.m15279c();
                    C9132P2 c9132p2 = (C9132P2) obj7;
                    String str10 = c9132p2.f38352c;
                    int ordinal = ((C9181U7) obj12).f38639a.ordinal();
                    String str11 = ordinal != 0 ? ordinal != 5 ? "movie" : "adult" : "sub";
                    FillElement fillElement = AbstractC6079e.f24408c;
                    InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) obj11;
                    boolean booleanValue = ((Boolean) interfaceC5122Z6.getValue()).booleanValue();
                    c5155q6.m8506Y(1849434622);
                    Object m8497O10 = c5155q6.m8497O();
                    if (m8497O10 == obj9) {
                        m8497O10 = new C2294V9(24);
                        c5155q6.m8525i0(m8497O10);
                    }
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O10;
                    boolean m16445I = AbstractC10303E.m16445I(c5155q6, false, 5004770, interfaceC5122Z5);
                    Object m8497O11 = c5155q6.m8497O();
                    if (m16445I || m8497O11 == obj9) {
                        m8497O11 = new C7874I(1, interfaceC5122Z5);
                        c5155q6.m8525i0(m8497O11);
                    }
                    InterfaceC5045f interfaceC5045f = (InterfaceC5045f) m8497O11;
                    boolean m16445I2 = AbstractC10303E.m16445I(c5155q6, false, 5004770, interfaceC5122Z5);
                    Object m8497O12 = c5155q6.m8497O();
                    if (m16445I2 || m8497O12 == obj9) {
                        m8497O12 = new C4127Y0(1, interfaceC5122Z5);
                        c5155q6.m8525i0(m8497O12);
                    }
                    InterfaceC5044e interfaceC5044e = (InterfaceC5044e) m8497O12;
                    boolean m16445I3 = AbstractC10303E.m16445I(c5155q6, false, 5004770, interfaceC5122Z6);
                    Object m8497O13 = c5155q6.m8497O();
                    if (m16445I3 || m8497O13 == obj9) {
                        m8497O13 = new C9935m1(5, interfaceC5122Z6);
                        c5155q6.m8525i0(m8497O13);
                    }
                    InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O13;
                    c5155q6.m8536q(false);
                    c5155q6.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) obj10;
                    boolean m8520g6 = c5155q6.m8520g(interfaceC5122Z7);
                    Object m8497O14 = c5155q6.m8497O();
                    if (m8520g6 || m8497O14 == obj9) {
                        m8497O14 = new C7993U6(27, interfaceC5122Z7);
                        c5155q6.m8525i0(m8497O14);
                    }
                    c5155q6.m8536q(false);
                    AbstractC8276x5.m13819a(m15279c, false, null, null, c9144q5.f38433b, c9144q5.f38434c, null, null, null, null, str10, "", null, null, c9132p2.f38350a, "Frog-Source", str11, false, "1", true, interfaceC5040a3, null, null, interfaceC5045f, interfaceC5044e, fillElement, interfaceC5040a4, 0L, null, null, null, null, (InterfaceC5042c) m8497O14, null, false, null, false, false, booleanValue, 0L, null, null, 0, null, null, null, false, false, false, null, false, null, null, null, null, null, c5155q6, StreamItem.$stable | 1572864, 906169392, 196614, 1597440, 1572864, 0, 2019693454, 33521493);
                }
                c5155q6.m8536q(false);
                c5155q6.m8506Y(732201704);
                if (c9144q5 == null || ((String) interfaceC5122Z5.getValue()) != null) {
                    InterfaceC7738q m10197h2 = AbstractC6075a.m10197h(c7735n3, 16);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(8), C7723b.f31612z, c5155q6, 54);
                    int i11 = c5155q6.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q6.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q6, m10197h2);
                    c5155q6.m8513c0();
                    if (c5155q6.f20739O) {
                        c5155q6.m8532m(c1388j2);
                    } else {
                        c5155q6.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i2, c5155q6, m591a);
                    AbstractC5157r.m8579d0(c1386i3, c5155q6, m8533n3);
                    if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q6, i11, c1386i4);
                    }
                    AbstractC5157r.m8579d0(c1386i5, c5155q6, m13360c3);
                    String str12 = (String) interfaceC5122Z5.getValue();
                    if (str12 == null) {
                        str12 = "Starting playback…";
                    }
                    AbstractC4237E3.m7395b(str12, null, ((C9180U6) obj4).f38630k, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q6, 0, 1572864, 65018);
                    c5155q6.m8506Y(-1160197507);
                    if (((String) interfaceC5122Z5.getValue()) != null) {
                        c5155q6.m8506Y(5004770);
                        C5130d0 c5130d02 = (C5130d0) obj5;
                        boolean m8520g7 = c5155q6.m8520g(c5130d02);
                        Object m8497O15 = c5155q6.m8497O();
                        if (m8520g7 || m8497O15 == obj9) {
                            m8497O15 = new C5273I1(c5130d02, 13);
                            c5155q6.m8525i0(m8497O15);
                        }
                        c5155q6.m8536q(false);
                        AbstractC9778V1.m15952n("Try again", null, (InterfaceC5040a) m8497O15, null, false, false, c5155q6, 24630, 40);
                    }
                    z12 = false;
                    c5155q6.m8536q(false);
                    z13 = true;
                    c5155q6.m8536q(true);
                } else {
                    z12 = false;
                    z13 = true;
                }
                c5155q6.m8536q(z12);
                c5155q6.m8536q(z13);
                return c0900b;
        }
    }

    public C3830T0(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, EnumC12436d enumC12436d, C0799B c0799b, InterfaceC5122Z interfaceC5122Z, String str, C10207e c10207e, InterfaceC5122Z interfaceC5122Z2) {
        this.f13909o = interfaceC5040a;
        this.f13910p = interfaceC5040a2;
        this.f13911q = enumC12436d;
        this.f13912r = c0799b;
        this.f13908n = interfaceC5122Z;
        this.f13914t = str;
        this.f13915u = c10207e;
        this.f13913s = interfaceC5122Z2;
    }

    public C3830T0(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, String str, InterfaceC5042c interfaceC5042c4, String str2, String str3, EnumC6010t enumC6010t) {
        this.f13909o = interfaceC5042c;
        this.f13910p = interfaceC5042c2;
        this.f13911q = interfaceC5042c3;
        this.f13914t = str;
        this.f13912r = interfaceC5042c4;
        this.f13908n = str2;
        this.f13913s = str3;
        this.f13915u = enumC6010t;
    }

    public C3830T0(Media media, C7368u c7368u, C7368u c7368u2, List list, InterfaceC5042c interfaceC5042c, C5130d0 c5130d0, C10257p c10257p, InterfaceC5122Z interfaceC5122Z) {
        this.f13909o = media;
        this.f13910p = c7368u;
        this.f13911q = c7368u2;
        this.f13912r = list;
        this.f13913s = interfaceC5042c;
        this.f13914t = c5130d0;
        this.f13915u = c10257p;
        this.f13908n = interfaceC5122Z;
    }

    public C3830T0(C9132P2 c9132p2, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C9180U6 c9180u6, C5130d0 c5130d0) {
        this.f13909o = c9132p2;
        this.f13910p = c9181u7;
        this.f13908n = interfaceC5122Z;
        this.f13913s = interfaceC5122Z2;
        this.f13911q = interfaceC5122Z3;
        this.f13912r = interfaceC5122Z4;
        this.f13914t = c9180u6;
        this.f13915u = c5130d0;
    }
}
