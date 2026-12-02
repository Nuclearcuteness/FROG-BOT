package p184V4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6077c;
import androidx.compose.foundation.layout.FillElement;
import com.anilili.data.model.Media;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.InterfaceC0251q0;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p074I4.C1767e;
import p076I6.AbstractC1790a;
import p085J7.AbstractC1957d;
import p085J7.AbstractC1965l;
import p119N6.C3208b;
import p141Q4.C3679c;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3853Z;
import p150R4.C3963v0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: V4.k0 */
/* loaded from: classes.dex */
public final class C4990k0 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5042c f20139A;

    /* renamed from: B */
    public final /* synthetic */ Set f20140B;

    /* renamed from: C */
    public final /* synthetic */ float f20141C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5040a f20142D;

    /* renamed from: E */
    public final /* synthetic */ C10257p f20143E;

    /* renamed from: m */
    public final /* synthetic */ C3679c f20144m;

    /* renamed from: n */
    public final /* synthetic */ C4974f f20145n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC0251q0 f20146o;

    /* renamed from: p */
    public final /* synthetic */ C4977g f20147p;

    /* renamed from: q */
    public final /* synthetic */ boolean f20148q;

    /* renamed from: r */
    public final /* synthetic */ C4956Y0 f20149r;

    /* renamed from: s */
    public final /* synthetic */ C0396I f20150s;

    /* renamed from: t */
    public final /* synthetic */ float f20151t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f20152u;

    /* renamed from: v */
    public final /* synthetic */ List f20153v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f20154w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5042c f20155x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f20156y;

    /* renamed from: z */
    public final /* synthetic */ Set f20157z;

    public C4990k0(C3679c c3679c, C4974f c4974f, InterfaceC0251q0 interfaceC0251q0, C4977g c4977g, boolean z8, C4956Y0 c4956y0, C0396I c0396i, float f8, InterfaceC5042c interfaceC5042c, List list, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5122Z interfaceC5122Z, Set set, InterfaceC5042c interfaceC5042c4, Set set2, float f9, InterfaceC5040a interfaceC5040a, C10257p c10257p) {
        this.f20144m = c3679c;
        this.f20145n = c4974f;
        this.f20146o = interfaceC0251q0;
        this.f20147p = c4977g;
        this.f20148q = z8;
        this.f20149r = c4956y0;
        this.f20150s = c0396i;
        this.f20151t = f8;
        this.f20152u = interfaceC5042c;
        this.f20153v = list;
        this.f20154w = interfaceC5042c2;
        this.f20155x = interfaceC5042c3;
        this.f20156y = interfaceC5122Z;
        this.f20157z = set;
        this.f20139A = interfaceC5042c4;
        this.f20140B = set2;
        this.f20141C = f9;
        this.f20142D = interfaceC5040a;
        this.f20143E = c10257p;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        Iterator it;
        String str;
        Media m3845a;
        C6077c c6077c = (C6077c) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float m10204c = c6077c.m10204c();
            C3679c c3679c = this.f20144m;
            float m6840b = m10204c - (c3679c.m6840b() * 2.0f);
            int m6841c = c3679c.m6847i() ? 7 : c3679c.m6841c();
            float m6842d = c3679c.m6847i() ? c3679c.m6842d() : ((C6450e) AbstractC1790a.m3865S(new C6450e(c3679c.m6842d()), new C6450e(m6840b / 2.2f))).f25985m;
            C4974f c4974f = this.f20145n;
            final List m2326l1 = AbstractC1147p.m2326l1(c4974f.f20030a, 6);
            InterfaceC0251q0 interfaceC0251q0 = this.f20146o;
            final float mo566c = interfaceC0251q0.mo566c();
            c5155q.m8506Y(-1224400529);
            C4977g c4977g = this.f20147p;
            boolean m8520g = c5155q.m8520g(c4977g);
            boolean z8 = this.f20148q;
            boolean m8522h = m8520g | c5155q.m8522h(z8);
            C4956Y0 c4956y0 = this.f20149r;
            boolean m8520g2 = m8522h | c5155q.m8520g(c4956y0) | c5155q.m8520g(c4974f);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            C4977g c4977g2 = c4977g;
            Object obj4 = m8497O;
            if (m8520g2 || m8497O == c5112u) {
                C3208b m8217a = EnumC5007q.m8217a();
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m8217a, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                Iterator it2 = m8217a.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    EnumC5007q enumC5007q = (EnumC5007q) next;
                    int ordinal = enumC5007q.ordinal();
                    if (ordinal != 0) {
                        it = it2;
                        if (ordinal == 1) {
                            if (!c4956y0.m8208b().isEmpty()) {
                                str = "for-you";
                            }
                            str = null;
                        } else if (ordinal != 2) {
                            EnumC4915F0 m4079n = AbstractC1957d.m4079n(enumC5007q);
                            if (m4079n != null) {
                                if (c4974f.m8210b(m4079n).isEmpty()) {
                                    m4079n = null;
                                }
                                if (m4079n != null) {
                                    str = m4079n.name();
                                }
                            }
                            str = null;
                        } else {
                            C1767e m8207a = c4956y0.m8207a();
                            if (m8207a != null && (m3845a = m8207a.m3845a()) != null) {
                                str = AbstractC10303E.m16467u(m3845a.getId(), "because-");
                            }
                            str = null;
                        }
                    } else {
                        it = it2;
                        if (z8) {
                            str = "continue";
                        }
                        str = null;
                    }
                    linkedHashMap.put(next, str);
                    it2 = it;
                }
                c5155q.m8525i0(linkedHashMap);
                obj4 = linkedHashMap;
            }
            final Map map = (Map) obj4;
            int i8 = 0;
            c5155q.m8536q(false);
            Set<Map.Entry> entrySet = map.entrySet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : entrySet) {
                EnumC5007q enumC5007q2 = (EnumC5007q) entry.getKey();
                String str2 = (String) entry.getValue();
                C0911j c0911j = str2 != null ? new C0911j(str2, enumC5007q2) : null;
                if (c0911j != null) {
                    arrayList.add(c0911j);
                }
            }
            Map m2232k0 = AbstractC1125G.m2232k0(arrayList);
            float mo564a = interfaceC0251q0.mo564a();
            float f8 = this.f20151t;
            C0396I c0396i = this.f20150s;
            final C4902B m4105G = AbstractC1965l.m4105G(c0396i, m2232k0, mo566c, mo564a + f8, c5155q);
            C4977g m8160c = m4105G.m8160c();
            if (m8160c != null) {
                c4977g2 = m8160c;
            }
            ArrayList m8214c = c4977g2.m8214c();
            final ArrayList arrayList2 = new ArrayList();
            int size = m8214c.size();
            while (i8 < size) {
                InterfaceC0251q0 interfaceC0251q02 = interfaceC0251q0;
                Object obj5 = m8214c.get(i8);
                int i9 = i8 + 1;
                if (map.get((EnumC5007q) obj5) != null) {
                    arrayList2.add(obj5);
                }
                interfaceC0251q0 = interfaceC0251q02;
                i8 = i9;
            }
            InterfaceC0251q0 interfaceC0251q03 = interfaceC0251q0;
            AbstractC6577C.m11731s(0, c5155q);
            int mo611N = ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo611N(12 + mo566c);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = c5155q.m8524i(arrayList2) | c5155q.m8520g(c0396i) | c5155q.m8516e(mo611N);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == c5112u) {
                m8497O2 = new C4975f0(arrayList2, c0396i, mo611N, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC6577C.m11727o((InterfaceC5044e) m8497O2, c5155q, 0);
            FillElement fillElement = AbstractC6079e.f24408c;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, fillElement);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC3780G1.m7023g(0, 3, c5155q, null, false);
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, m2326l1.isEmpty() ? mo566c : 0, 0.0f, interfaceC0251q03.mo564a() + f8 + AbstractC3853Z.f14018e, 5);
            C0230g m577h = AbstractC0240l.m577h(14);
            c5155q.m8506Y(-1224400529);
            final boolean z9 = this.f20148q;
            boolean m8522h2 = c5155q.m8522h(z9) | c5155q.m8524i(m2326l1);
            final InterfaceC5042c interfaceC5042c = this.f20152u;
            boolean m8520g3 = m8522h2 | c5155q.m8520g(interfaceC5042c) | c5155q.m8514d(mo566c) | c5155q.m8524i(arrayList2) | c5155q.m8524i(map) | c5155q.m8520g(m4105G);
            final C4977g c4977g3 = this.f20147p;
            boolean m8524i2 = m8520g3 | c5155q.m8524i(c4977g3);
            final List list = this.f20153v;
            boolean m8524i3 = m8524i2 | c5155q.m8524i(list);
            final InterfaceC5042c interfaceC5042c2 = this.f20154w;
            boolean m8520g4 = m8524i3 | c5155q.m8520g(interfaceC5042c2);
            final InterfaceC5042c interfaceC5042c3 = this.f20155x;
            boolean m8520g5 = m8520g4 | c5155q.m8520g(interfaceC5042c3);
            final C4956Y0 c4956y02 = this.f20149r;
            boolean m8524i4 = m8520g5 | c5155q.m8524i(c4956y02) | c5155q.m8514d(m6842d);
            final float f9 = m6842d;
            final C4974f c4974f2 = this.f20145n;
            boolean m8524i5 = m8524i4 | c5155q.m8524i(c4974f2);
            final InterfaceC5122Z interfaceC5122Z = this.f20156y;
            boolean m8520g6 = m8524i5 | c5155q.m8520g(interfaceC5122Z);
            final Set set = this.f20157z;
            boolean m8524i6 = m8520g6 | c5155q.m8524i(set);
            final InterfaceC5042c interfaceC5042c4 = this.f20139A;
            boolean m8520g7 = m8524i6 | c5155q.m8520g(interfaceC5042c4);
            final Set set2 = this.f20140B;
            boolean m8524i7 = m8520g7 | c5155q.m8524i(set2) | c5155q.m8516e(m6841c);
            final float f10 = this.f20141C;
            boolean m8514d = m8524i7 | c5155q.m8514d(f10);
            final InterfaceC5040a interfaceC5040a = this.f20142D;
            boolean m8520g8 = m8514d | c5155q.m8520g(interfaceC5040a);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g8 || m8497O3 == c5112u) {
                final C10257p c10257p = this.f20143E;
                final int i11 = m6841c;
                InterfaceC5042c interfaceC5042c5 = new InterfaceC5042c() { // from class: V4.e0
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj6) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj6;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                        List list2 = m2326l1;
                        boolean z10 = z9;
                        InterfaceC5042c interfaceC5042c6 = interfaceC5042c;
                        float f11 = mo566c;
                        C10257p c10257p2 = c10257p;
                        C4981h0 c4981h0 = new C4981h0(z10, list2, interfaceC5042c6, f11, c10257p2);
                        boolean z11 = true;
                        AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(c4981h0, true, 401813321), 3);
                        ArrayList arrayList3 = arrayList2;
                        int i12 = 0;
                        for (int size2 = arrayList3.size(); i12 < size2; size2 = size2) {
                            Object obj7 = arrayList3.get(i12);
                            i12++;
                            EnumC5007q enumC5007q3 = (EnumC5007q) obj7;
                            Object m2222a0 = AbstractC1125G.m2222a0(enumC5007q3, map);
                            AbstractC5444k.m9025e(m2222a0);
                            String str3 = (String) m2222a0;
                            z11 = true;
                            AbstractC0203L.m501b(interfaceC0425y, str3, new C6928a(new C4987j0(m4105G, enumC5007q3, str3, c4977g3, arrayList3, list, interfaceC5042c2, interfaceC5042c3, c10257p2, c4956y02, interfaceC5042c6, f9, c4974f2, interfaceC5122Z, set, interfaceC5042c4, i11, f10, set2), true, 1199909541), 2);
                        }
                        AbstractC0203L.m501b(interfaceC0425y, "arrange-home", new C6928a(new C3963v0(2, interfaceC5040a), z11, 1868694514), 2);
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(interfaceC5042c5);
                m8497O3 = interfaceC5042c5;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19526c(fillElement, this.f20150s, m10192c, m577h, null, null, false, (InterfaceC5042c) m8497O3, c5155q, 24582, 232);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
