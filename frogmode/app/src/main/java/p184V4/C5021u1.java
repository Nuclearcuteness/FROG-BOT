package p184V4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1149r;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p085J7.AbstractC1957d;
import p100L4.C2792A;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p162T.AbstractC4389m;
import p174U3.AbstractC4759u;
import p175U4.C4785j;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6463r;
import p257d5.AbstractC6858D;
import p257d5.AbstractC6870h;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C7829D4;
import p300i5.C7993U6;
import p304j$.time.DayOfWeek;
import p304j$.time.LocalDate;
import p304j$.time.YearMonth;
import p320k5.C9132P2;
import p320k5.C9153R6;
import p320k5.C9162S6;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9402s0;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.C9871f0;
import p329l5.C9897i;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p399u.InterfaceC11202y;
import p408v0.C11428g;

/* renamed from: V4.u1 */
/* loaded from: classes3.dex */
public final class C5021u1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f20358m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f20359n;

    /* renamed from: o */
    public final /* synthetic */ Object f20360o;

    /* renamed from: p */
    public final /* synthetic */ Object f20361p;

    /* renamed from: q */
    public final /* synthetic */ Object f20362q;

    /* renamed from: r */
    public final /* synthetic */ Object f20363r;

    /* renamed from: s */
    public final /* synthetic */ Object f20364s;

    /* renamed from: t */
    public final /* synthetic */ Object f20365t;

    /* renamed from: u */
    public final /* synthetic */ Object f20366u;

    /* renamed from: v */
    public final /* synthetic */ Object f20367v;

    public C5021u1(EnumC5007q enumC5007q, C4974f c4974f, EnumC4915F0 enumC4915F0, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, boolean z8, Set set, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a) {
        this.f20362q = enumC5007q;
        this.f20363r = c4974f;
        this.f20364s = enumC4915F0;
        this.f20360o = interfaceC5042c;
        this.f20365t = interfaceC5122Z;
        this.f20359n = z8;
        this.f20366u = set;
        this.f20361p = interfaceC5042c2;
        this.f20367v = interfaceC5040a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0259, code lost:
    
        if (r10 == r9) goto L44;
     */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C1386i c1386i;
        Object obj4;
        Object obj5;
        boolean z8;
        C5155q c5155q;
        switch (this.f20358m) {
            case 0:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    EnumC5007q enumC5007q = (EnumC5007q) this.f20362q;
                    EnumC4915F0 enumC4915F0 = (EnumC4915F0) this.f20364s;
                    List m8210b = ((C4974f) this.f20363r).m8210b(enumC4915F0);
                    c5155q2.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f20365t;
                    boolean m8520g = c5155q2.m8520g(interfaceC5122Z);
                    Object m8497O = c5155q2.m8497O();
                    Object obj6 = C5145l.f20694a;
                    if (m8520g || m8497O == obj6) {
                        m8497O = new C4785j(9, interfaceC5122Z);
                        c5155q2.m8525i0(m8497O);
                    }
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
                    c5155q2.m8536q(false);
                    boolean contains = ((Set) this.f20366u).contains(enumC4915F0);
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) this.f20361p;
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5042c2) | c5155q2.m8516e(enumC4915F0.ordinal());
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == obj6) {
                        m8497O2 = new C4984i0(interfaceC5042c2, enumC4915F0, 1);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4925I1.m8190j(enumC5007q.f20268o, m8210b, (InterfaceC5042c) this.f20360o, interfaceC5042c, this.f20359n, contains, (InterfaceC5040a) m8497O2, (InterfaceC5040a) this.f20367v, c5155q2, 0, 0);
                }
                break;
            case 1:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
                    int i8 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n = c5155q3.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q3, i8, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
                    YearMonth yearMonth = (YearMonth) this.f20362q;
                    LocalDate localDate = (LocalDate) this.f20364s;
                    AbstractC6870h.m12185b(yearMonth, (List) this.f20363r, localDate, (LocalDate) this.f20365t, (Map) this.f20366u, this.f20359n, (DayOfWeek) this.f20367v, (InterfaceC5042c) this.f20360o, (InterfaceC5042c) this.f20361p, null, c5155q3, 0);
                    AbstractC6858D.m12177j(localDate, c5155q3, 0);
                    c5155q3.m8536q(true);
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                C7735n c7735n2 = C7735n.f31624m;
                C0222c c0222c = AbstractC0240l.f808c;
                C7728g c7728g = C7723b.f31611y;
                C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q4, 0);
                int i9 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q4.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q4, c7735n2);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8532m(c1388j2);
                } else {
                    c5155q4.m8531l0();
                }
                C1386i c1386i3 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i3, c5155q4, m591a2);
                C1386i c1386i4 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i4, c5155q4, m8533n2);
                C1386i c1386i5 = C1390k.f4896g;
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i9))) {
                    AbstractC10303E.m16437A(i9, c5155q4, i9, c1386i5);
                }
                C1386i c1386i6 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i6, c5155q4, m13360c2);
                InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n2, 1.0f);
                C9180U6 c9180u6 = (C9180U6) this.f20362q;
                long j8 = c9180u6.f38627h;
                C2792A c2792a = AbstractC10513V.f44630a;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(m10214e, j8, c2792a);
                float f8 = 12;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(m10176b, f8, 8);
                C7729h c7729h = C7723b.f31609w;
                C0222c c0222c2 = AbstractC0240l.f806a;
                C0265x0 m589b = AbstractC0261v0.m589b(c0222c2, c7729h, c5155q4, 48);
                int i10 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q4.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q4, m10198i);
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8532m(c1388j2);
                } else {
                    c5155q4.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q4, m589b);
                AbstractC5157r.m8579d0(c1386i4, c5155q4, m8533n3);
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q4, i10, c1386i5);
                }
                AbstractC5157r.m8579d0(c1386i6, c5155q4, m13360c3);
                C0269z0 c0269z0 = C0269z0.f889a;
                C11428g m9601u = AbstractC5779a.m9601u();
                c5155q4.m8506Y(5004770);
                C9181U7 c9181u7 = (C9181U7) this.f20363r;
                boolean m8520g3 = c5155q4.m8520g(c9181u7);
                Object m8497O3 = c5155q4.m8497O();
                Object obj7 = C5145l.f20694a;
                if (m8520g3 || m8497O3 == obj7) {
                    m8497O3 = new C9897i(2, c9181u7);
                    c5155q4.m8525i0(m8497O3);
                }
                c5155q4.m8536q(false);
                AbstractC9778V1.m15954p(m9601u, "Back", (InterfaceC5040a) m8497O3, null, 0L, c5155q4, 48, 24);
                AbstractC4759u.m7893n(c5155q4, AbstractC6079e.m10225p(c7735n2, 10));
                InterfaceC7738q mo536a = c0269z0.mo536a(c7735n2, 1.0f, true);
                C0181A m591a3 = AbstractC0266y.m591a(c0222c, c7728g, c5155q4, 0);
                int i11 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q4.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q4, mo536a);
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8532m(c1388j2);
                } else {
                    c5155q4.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q4, m591a3);
                AbstractC5157r.m8579d0(c1386i4, c5155q4, m8533n4);
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i11))) {
                    c1386i = c1386i5;
                    AbstractC10303E.m16437A(i11, c5155q4, i11, c1386i);
                } else {
                    c1386i = c1386i5;
                }
                AbstractC5157r.m8579d0(c1386i6, c5155q4, m13360c4);
                C9132P2 c9132p2 = (C9132P2) this.f20360o;
                C1386i c1386i7 = c1386i;
                AbstractC4237E3.m7395b(c9132p2.f38352c, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, AbstractC9820Z7.f41705d, c5155q4, 0, 1575984, 55290);
                C9402s0 c9402s0 = (C9402s0) this.f20361p;
                String concat = "Frog-Source  ·  ".concat(c9402s0.m15634d().f37681m);
                C3617M c3617m = AbstractC9820Z7.f41710i;
                AbstractC4237E3.m7395b(concat, null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q4, 0, 1575984, 55290);
                c5155q4.m8536q(true);
                int m8389f = ((C5130d0) this.f20366u).m8389f();
                List list = (List) this.f20364s;
                int size = list.size();
                c5155q4.m8506Y(5004770);
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f20365t;
                boolean m8520g4 = c5155q4.m8520g(interfaceC5122Z2);
                Object m8497O4 = c5155q4.m8497O();
                if (!m8520g4) {
                    obj4 = obj7;
                    break;
                } else {
                    obj4 = obj7;
                }
                m8497O4 = new C7993U6(20, interfaceC5122Z2);
                c5155q4.m8525i0(m8497O4);
                c5155q4.m8536q(false);
                AbstractC6577C.m11726n(m8389f, size, (InterfaceC5042c) m8497O4, c5155q4, 0);
                c5155q4.m8536q(true);
                InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC6079e.m10214e(c7735n2, 1.0f), c9180u6.f38626g, c2792a), f8, 5);
                C0265x0 m589b2 = AbstractC0261v0.m589b(c0222c2, c7729h, c5155q4, 48);
                int i12 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n5 = c5155q4.m8533n();
                InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q4, m10198i2);
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8532m(c1388j2);
                } else {
                    c5155q4.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q4, m589b2);
                AbstractC5157r.m8579d0(c1386i4, c5155q4, m8533n5);
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q4, i12, c1386i7);
                }
                AbstractC5157r.m8579d0(c1386i6, c5155q4, m13360c5);
                Object obj8 = obj4;
                AbstractC4237E3.m7395b(AbstractC0203L.m511l(list.size(), " PAGES"), c0269z0.mo536a(c7735n2, 1.0f, true), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q4, 0, 1572864, 65528);
                C5155q c5155q5 = c5155q4;
                c5155q5.m8506Y(505521506);
                if (this.f20359n) {
                    obj5 = obj8;
                    z8 = false;
                    c5155q = c5155q5;
                } else {
                    c5155q5.m8506Y(5004770);
                    boolean m8520g5 = c5155q5.m8520g(list);
                    Object m8497O5 = c5155q5.m8497O();
                    obj5 = obj8;
                    Object obj9 = m8497O5;
                    if (m8520g5 || m8497O5 == obj5) {
                        List<String> list2 = list;
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                        for (String str : list2) {
                            C9162S6.Companion.getClass();
                            arrayList.add(C9153R6.m15286a(str, "https://hentaifox.com/"));
                        }
                        c5155q5.m8525i0(arrayList);
                        obj9 = arrayList;
                    }
                    z8 = false;
                    c5155q5.m8536q(false);
                    AbstractC6463r.m11191k(c9181u7, c9132p2, 1, c9132p2.f38352c, (List) obj9, 0L, null, c5155q5, 384, 96);
                    c5155q = c5155q5;
                }
                c5155q.m8536q(z8);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, z8);
                int i13 = c5155q.f20740P;
                InterfaceC5142j0 m8533n6 = c5155q.m8533n();
                InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q, c7735n2);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j3 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j3);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n6);
                C1386i c1386i8 = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q, i13, c1386i8);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c6);
                C11428g m4089x = AbstractC1957d.m4089x();
                String concat2 = "Reading direction: ".concat(c9402s0.m15634d().f37681m);
                c5155q.m8506Y(5004770);
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f20367v;
                boolean m8520g6 = c5155q.m8520g(interfaceC5122Z3);
                Object m8497O6 = c5155q.m8497O();
                if (m8520g6 || m8497O6 == obj5) {
                    m8497O6 = new C7829D4(22, interfaceC5122Z3);
                    c5155q.m8525i0(m8497O6);
                }
                c5155q.m8536q(false);
                AbstractC9778V1.m15954p(m4089x, concat2, (InterfaceC5040a) m8497O6, null, 0L, c5155q, 0, 24);
                boolean booleanValue = ((Boolean) interfaceC5122Z3.getValue()).booleanValue();
                c5155q.m8506Y(5004770);
                boolean m8520g7 = c5155q.m8520g(interfaceC5122Z3);
                Object m8497O7 = c5155q.m8497O();
                if (m8520g7 || m8497O7 == obj5) {
                    m8497O7 = new C7829D4(23, interfaceC5122Z3);
                    c5155q.m8525i0(m8497O7);
                }
                c5155q.m8536q(false);
                C5155q c5155q6 = c5155q;
                AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O7, AbstractC6065a.m10176b(c7735n2, c9180u6.f38628i, c2792a), 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(-1398905553, new C9871f0(c9402s0, interfaceC5122Z3, c9180u6, 0), c5155q), c5155q6, 0, 2040);
                AbstractC5147m.m8422A(c5155q6, true, true, true);
                break;
        }
        return C0900B.f3255a;
    }

    public C5021u1(YearMonth yearMonth, List list, LocalDate localDate, LocalDate localDate2, Map map, boolean z8, DayOfWeek dayOfWeek, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        this.f20362q = yearMonth;
        this.f20363r = list;
        this.f20364s = localDate;
        this.f20365t = localDate2;
        this.f20366u = map;
        this.f20359n = z8;
        this.f20367v = dayOfWeek;
        this.f20360o = interfaceC5042c;
        this.f20361p = interfaceC5042c2;
    }

    public C5021u1(C9180U6 c9180u6, C9181U7 c9181u7, List list, InterfaceC5122Z interfaceC5122Z, C9132P2 c9132p2, C9402s0 c9402s0, C5130d0 c5130d0, boolean z8, InterfaceC5122Z interfaceC5122Z2) {
        this.f20362q = c9180u6;
        this.f20363r = c9181u7;
        this.f20364s = list;
        this.f20365t = interfaceC5122Z;
        this.f20360o = c9132p2;
        this.f20361p = c9402s0;
        this.f20366u = c5130d0;
        this.f20359n = z8;
        this.f20367v = interfaceC5122Z2;
    }
}
