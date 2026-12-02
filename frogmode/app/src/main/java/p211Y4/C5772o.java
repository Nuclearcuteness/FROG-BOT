package p211Y4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.data.model.AppNotification;
import com.anilili.data.model.StreamItem;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0265x0;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p044F0.C1029i;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p091K4.C2492k2;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.C3844W2;
import p162T.AbstractC4219B0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4365h0;
import p162T.C4272L3;
import p162T.C4417r2;
import p167T4.AbstractC4582z;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p247c4.AbstractC6513v;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C8103g2;
import p316k1.AbstractC8970b;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9142Q3;
import p320k5.C9153R6;
import p320k5.C9162S6;
import p320k5.C9181U7;
import p320k5.EnumC9348m0;
import p329l5.AbstractC9802X7;
import p329l5.C9758T;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p399u.InterfaceC11202y;

/* renamed from: Y4.o */
/* loaded from: classes3.dex */
public final class C5772o implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f22865m = 1;

    /* renamed from: n */
    public final /* synthetic */ Object f22866n;

    /* renamed from: o */
    public final /* synthetic */ Object f22867o;

    /* renamed from: p */
    public final /* synthetic */ int f22868p;

    /* renamed from: q */
    public final /* synthetic */ Object f22869q;

    /* renamed from: r */
    public final /* synthetic */ Object f22870r;

    public C5772o(InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, Set set, List list, int i8) {
        this.f22869q = interfaceC5040a;
        this.f22866n = interfaceC5042c;
        this.f22870r = set;
        this.f22867o = list;
        this.f22868p = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [W.q] */
    /* JADX WARN: Type inference failed for: r13v1, types: [W.q] */
    /* JADX WARN: Type inference failed for: r1v40, types: [i0.q] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int i8;
        ?? m10257b;
        String str;
        switch (this.f22865m) {
            case 0:
                ?? r13 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue & 17) == 16 && r13.m8487E()) {
                    r13.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6070f.m10182a(AbstractC6079e.m10214e(c7735n, 1.0f)), 0.0f, 0.0f, 0.0f, 4, 7);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31609w, r13, 54);
                    int i9 = r13.f20740P;
                    InterfaceC5142j0 m8533n = r13.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(r13, m10201l);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    r13.m8513c0();
                    if (r13.f20739O) {
                        r13.m8532m(c1388j);
                    } else {
                        r13.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, r13, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, r13, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (r13.f20739O || !AbstractC5444k.m9023c(r13.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, r13, i9, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, r13, m13360c);
                    r13.m8506Y(-45002612);
                    Iterator it = EnumC5776s.f22883p.iterator();
                    while (it.hasNext()) {
                        EnumC5776s enumC5776s = (EnumC5776s) it.next();
                        List<AppNotification> list = (List) this.f22867o;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            i8 = 0;
                        } else {
                            int i10 = 0;
                            for (AppNotification appNotification : list) {
                                if (appNotification.getUnread() && enumC5776s.m9559a(appNotification) && (i10 = i10 + 1) < 0) {
                                    AbstractC1148q.m2352o0();
                                    throw null;
                                }
                            }
                            i8 = i10;
                        }
                        C3693q m6858c = AbstractC3692p.m6858c(r13);
                        C4417r2 m6863e = m6858c.m6863e(AbstractC4219B0.m7373b(r13));
                        boolean z8 = ((EnumC5776s) this.f22869q) == enumC5776s;
                        r13.m8506Y(5004770);
                        C10257p c10257p = (C10257p) this.f22870r;
                        boolean m8520g = r13.m8520g(c10257p);
                        Object m8497O = r13.m8497O();
                        Object obj4 = C5145l.f20694a;
                        if (m8520g || m8497O == obj4) {
                            m8497O = new C3844W2(c10257p, 4);
                            r13.m8525i0(m8497O);
                        }
                        r13.m8536q(false);
                        InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6093a.m10256a(c7735n, (InterfaceC5042c) m8497O), m6858c, AbstractC1523g.m3266b(8), 0.0f, r13, 0, 4);
                        r13.m8506Y(-1633490746);
                        InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f22866n;
                        boolean m8520g2 = r13.m8520g(interfaceC5042c) | r13.m8516e(enumC5776s.ordinal());
                        Object m8497O2 = r13.m8497O();
                        if (m8520g2 || m8497O2 == obj4) {
                            m8497O2 = new C5766i(interfaceC5042c, enumC5776s, 1);
                            r13.m8525i0(m8497O2);
                        }
                        r13.m8536q(false);
                        AbstractC4365h0.m7478c(z8, (InterfaceC5040a) m8497O2, AbstractC6929b.m12224b(-1021086689, new C5767j(this.f22868p, enumC5776s, i8, 1), r13), m6856a, false, null, null, null, m6863e, null, null, r13, 384, 3824);
                    }
                    r13.m8536q(false);
                    r13.m8536q(true);
                }
                return C0900B.f3255a;
            case 1:
                ?? r10 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue2 & 17) == 16 && r10.m8487E()) {
                    r10.m8500S();
                } else {
                    List list2 = (List) this.f22867o;
                    String str2 = this.f22868p < list2.size() ? "Turn all on" : null;
                    r10.m8506Y(-1746271574);
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) this.f22866n;
                    boolean m8520g3 = r10.m8520g(interfaceC5042c2);
                    Set set = (Set) this.f22870r;
                    boolean m8524i = m8520g3 | r10.m8524i(set) | r10.m8524i(list2);
                    Object m8497O3 = r10.m8497O();
                    if (m8524i || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C2492k2(interfaceC5042c2, set, list2, 26);
                        r10.m8525i0(m8497O3);
                    }
                    r10.m8536q(false);
                    AbstractC4582z.m7606e(null, null, null, "Done", (InterfaceC5040a) this.f22869q, false, str2, (InterfaceC5040a) m8497O3, r10, 3072, 39);
                }
                return C0900B.f3255a;
            case 2:
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                C7735n c7735n2 = C7735n.f31624m;
                float f8 = 16;
                long j8 = C10548x.f44717e;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10227r(c7735n2, 0.0f, 340, 1), AbstractC1523g.m3266b(f8)), C10548x.m17061c(0.86f, C10548x.f44714b), AbstractC10513V.f44630a), 1, C10548x.m17061c(0.16f, j8), AbstractC1523g.m3266b(f8)), f8, 14);
                float f9 = 10;
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(f9), C7723b.f31611y, c5155q, 6);
                int i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10198i);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j2);
                } else {
                    c5155q.m8531l0();
                }
                C1386i c1386i2 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i2, c5155q, m591a);
                C1386i c1386i3 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n2);
                C1386i c1386i4 = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i4);
                }
                C1386i c1386i5 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c2);
                C5115V0 c5115v0 = AbstractC4277M3.f16205a;
                AbstractC4237E3.m7395b("Up next", null, C10548x.m17061c(0.62f, j8), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16153n, c5155q, 390, 0, 65530);
                AbstractC4237E3.m7395b((String) this.f22867o, null, j8, 0L, C4871t.f19474u, null, 0L, null, 0L, 2, false, 2, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16148i, c5155q, 196992, 3120, 55258);
                c5155q.m8506Y(1849434622);
                Object m8497O4 = c5155q.m8497O();
                if (m8497O4 == C5145l.f20694a) {
                    m8497O4 = new C8103g2(3);
                    c5155q.m8525i0(m8497O4);
                }
                c5155q.m8536q(false);
                InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6093a.m10256a(c7735n2, (InterfaceC5042c) m8497O4));
                C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f9), C7723b.f31609w, c5155q, 54);
                int i12 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10182a);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q, m589b2);
                AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n3);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q, i12, c1386i4);
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c3);
                int i13 = this.f22868p;
                String m513n = i13 > 0 ? AbstractC0203L.m513n("Play now · ", i13, "s") : "Play now";
                C10257p c10257p2 = (C10257p) this.f22870r;
                AbstractC6513v.m11419n(48, 0, (InterfaceC5040a) this.f22869q, c5155q, (c10257p2 == null || (m10257b = AbstractC6093a.m10257b(c7735n2, c10257p2)) == 0) ? c7735n2 : m10257b, m513n, true);
                AbstractC6513v.m11419n(54, 8, (InterfaceC5040a) this.f22866n, c5155q, null, "Stay", false);
                c5155q.m8536q(true);
                c5155q.m8536q(true);
                return C0900B.f3255a;
            case 3:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC7738q, "pane");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= c5155q2.m8520g(interfaceC7738q) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC8970b.m15015T(interfaceC7738q, AbstractC8970b.m15009J(c5155q2)), 16);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
                    int i14 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j3);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n4);
                    C1386i c1386i6 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i6);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c4);
                    C9132P2 c9132p2 = (C9132P2) this.f22867o;
                    String str3 = c9132p2.f38353d;
                    if (AbstractC7049p.m12354c1(str3)) {
                        str3 = null;
                    }
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f22870r;
                    C9142Q3 c9142q3 = (C9142Q3) interfaceC5122Z.getValue();
                    if (c9142q3 == null || (str = c9142q3.f38412f) == null || AbstractC7049p.m12354c1(str)) {
                        str = null;
                    }
                    List m2295G0 = AbstractC1147p.m2295G0(AbstractC1145n.m2276j0(new String[]{str3, str}));
                    C9142Q3 c9142q32 = (C9142Q3) interfaceC5122Z.getValue();
                    String str4 = c9142q32 != null ? c9142q32.f38417k : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = str4;
                    C9181U7 c9181u7 = (C9181U7) this.f22869q;
                    C9071I4 c9071i4 = c9181u7.f38641c;
                    int i15 = this.f22868p;
                    Boolean valueOf = Boolean.valueOf(c9071i4.m15208g(i15));
                    c5155q2.m8506Y(-1633490746);
                    boolean m8520g4 = c5155q2.m8520g(c9181u7) | c5155q2.m8516e(i15);
                    Object m8497O5 = c5155q2.m8497O();
                    if (m8520g4 || m8497O5 == C5145l.f20694a) {
                        m8497O5 = new C9758T(c9181u7, i15, 7);
                        c5155q2.m8525i0(m8497O5);
                    }
                    c5155q2.m8536q(false);
                    AbstractC6689e.m11935D(c9132p2, null, m2295G0, str5, valueOf, (InterfaceC5040a) m8497O5, null, C1029i.f3680b, c5155q2, 12582912, 66);
                    StreamItem streamItem = (StreamItem) ((InterfaceC5122Z) this.f22866n).getValue();
                    c5155q2.m8506Y(-363467896);
                    if (streamItem != null) {
                        C9162S6.Companion.getClass();
                        AbstractC6463r.m11191k(c9181u7, c9132p2, 1, c9132p2.f38352c, AbstractC4759u.m7871M(C9153R6.m15288c(streamItem)), 300000L, null, c5155q2, 196992, 64);
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(true);
                }
                return C0900B.f3255a;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC9802X7.m16007t(this.f22868p, 0, c5155q3, ((EnumC9348m0) this.f22870r) == EnumC9348m0.f39380p ? "Explore posts" : "More " + ((String) this.f22866n), (List) this.f22867o, (C9181U7) this.f22869q);
                }
                return C0900B.f3255a;
        }
    }

    public C5772o(String str, int i8, InterfaceC5040a interfaceC5040a, C10257p c10257p, InterfaceC5040a interfaceC5040a2) {
        this.f22867o = str;
        this.f22868p = i8;
        this.f22869q = interfaceC5040a;
        this.f22870r = c10257p;
        this.f22866n = interfaceC5040a2;
    }

    public C5772o(List list, EnumC5776s enumC5776s, C10257p c10257p, InterfaceC5042c interfaceC5042c, int i8) {
        this.f22867o = list;
        this.f22869q = enumC5776s;
        this.f22870r = c10257p;
        this.f22866n = interfaceC5042c;
        this.f22868p = i8;
    }

    public C5772o(C9132P2 c9132p2, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f22867o = c9132p2;
        this.f22869q = c9181u7;
        this.f22868p = i8;
        this.f22870r = interfaceC5122Z;
        this.f22866n = interfaceC5122Z2;
    }

    public C5772o(C9181U7 c9181u7, EnumC9348m0 enumC9348m0, String str, List list, int i8) {
        this.f22869q = c9181u7;
        this.f22870r = enumC9348m0;
        this.f22866n = str;
        this.f22867o = list;
        this.f22868p = i8;
    }
}
