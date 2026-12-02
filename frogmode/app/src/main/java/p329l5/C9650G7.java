package p329l5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p041E6.C0900B;
import p043F.C0948D;
import p043F.C0966e;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p106M1.AbstractC2997b;
import p121O0.C3220h;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6456k;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9402s0;
import p349o.AbstractC10303E;
import p359p0.C10516Y;

/* renamed from: l5.G7 */
/* loaded from: classes3.dex */
public final class C9650G7 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ List f40712m;

    /* renamed from: n */
    public final /* synthetic */ C0966e f40713n;

    /* renamed from: o */
    public final /* synthetic */ boolean f40714o;

    /* renamed from: p */
    public final /* synthetic */ C9402s0 f40715p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC2997b f40716q;

    /* renamed from: r */
    public final /* synthetic */ C9811Y7 f40717r;

    /* renamed from: s */
    public final /* synthetic */ float f40718s;

    /* renamed from: t */
    public final /* synthetic */ C9180U6 f40719t;

    /* renamed from: u */
    public final /* synthetic */ C9181U7 f40720u;

    /* renamed from: v */
    public final /* synthetic */ String f40721v;

    public C9650G7(List list, C0966e c0966e, boolean z8, C9402s0 c9402s0, AbstractC2997b abstractC2997b, C9811Y7 c9811y7, float f8, C9180U6 c9180u6, C9181U7 c9181u7, String str) {
        this.f40712m = list;
        this.f40713n = c0966e;
        this.f40714o = z8;
        this.f40715p = c9402s0;
        this.f40716q = abstractC2997b;
        this.f40717r = c9811y7;
        this.f40718s = f8;
        this.f40719t = c9180u6;
        this.f40720u = c9181u7;
        this.f40721v = str;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5 = this.f40716q;
        final int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0948D) obj, "$this$HorizontalPager");
        List list = this.f40712m;
        C9132P2 c9132p2 = (C9132P2) list.get(intValue);
        final C0966e c0966e = this.f40713n;
        boolean z8 = c0966e.m2055o() == intValue && !c0966e.f3451j.mo960b();
        int i8 = c9132p2.f38350a;
        c5155q.m8506Y(-1633490746);
        boolean m8516e = c5155q.m8516e(i8) | c5155q.m8522h(this.f40714o);
        Object m8497O = c5155q.m8497O();
        Object obj6 = C5145l.f20694a;
        C5112U c5112u = C5112U.f20651r;
        if (m8516e || m8497O == obj6) {
            m8497O = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        c5155q.m8536q(false);
        c5155q.m8506Y(5004770);
        int i9 = c9132p2.f38350a;
        boolean m8516e2 = c5155q.m8516e(i9);
        Object m8497O2 = c5155q.m8497O();
        if (m8516e2 || m8497O2 == obj6) {
            m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
            c5155q.m8525i0(m8497O2);
        }
        InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
        c5155q.m8536q(false);
        boolean m15637g = this.f40715p.m15637g();
        boolean z9 = !m15637g;
        Boolean valueOf = Boolean.valueOf(z8);
        Boolean bool = (Boolean) interfaceC5122Z2.getValue();
        bool.getClass();
        Boolean bool2 = (Boolean) interfaceC5122Z.getValue();
        bool2.getClass();
        Object[] objArr = {valueOf, bool, bool2, Boolean.valueOf(z9), Integer.valueOf(i9), Integer.valueOf(list.size()), obj5};
        c5155q.m8506Y(-1224400529);
        boolean m8524i = c5155q.m8524i(obj5) | c5155q.m8522h(z8) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8522h(z9) | c5155q.m8524i(list) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(c0966e);
        Object m8497O3 = c5155q.m8497O();
        if (m8524i || m8497O3 == obj6) {
            m8497O3 = new C9623D7(z8, z9, this.f40712m, this.f40716q, interfaceC5122Z2, this.f40713n, interfaceC5122Z, null);
            c5155q.m8525i0(m8497O3);
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O3, c5155q);
        InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 3, 1);
        c5155q.m8506Y(-1224400529);
        boolean m8520g = c5155q.m8520g(c0966e) | ((((intValue2 & 112) ^ 48) > 32 && c5155q.m8516e(intValue)) || (intValue2 & 48) == 32);
        final C9811Y7 c9811y7 = this.f40717r;
        boolean m8520g2 = m8520g | c5155q.m8520g(c9811y7);
        final float f8 = this.f40718s;
        boolean m8514d = m8520g2 | c5155q.m8514d(f8);
        Object m8497O4 = c5155q.m8497O();
        if (m8514d || m8497O4 == obj6) {
            m8497O4 = new InterfaceC5042c() { // from class: l5.B7
                @Override // p186V6.InterfaceC5042c
                /* renamed from: c */
                public final Object mo350c(Object obj7) {
                    C10516Y c10516y = (C10516Y) obj7;
                    AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                    float m6300D = AbstractC3487a.m6300D(((C5128c0) C0966e.this.f3444c.f3312d).m8386f() + (r0.m2050j() - intValue), -1.0f, 1.0f);
                    C9811Y7 c9811y72 = c9811y7;
                    float mo615b = (c10516y.f44640E.mo615b() * 6 * m6300D) + (c10516y.f44640E.mo615b() * 8 * c9811y72.f41651a.m8386f());
                    float f9 = f8;
                    c10516y.m16936s(mo615b * f9);
                    c10516y.m16937u(c10516y.f44640E.mo615b() * 3 * c9811y72.f41652b.m8386f() * f9);
                    return C0900B.f3255a;
                }
            };
            c5155q.m8525i0(m8497O4);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m15938B = AbstractC9778V1.m15938B(0, 2, c5155q, AbstractC9778V1.m15959u(AbstractC6096a.m10266a(m10199j, (InterfaceC5042c) m8497O4), this.f40719t, 0L, 0L, false, 30));
        c5155q.m8506Y(5004770);
        boolean m8520g3 = c5155q.m8520g(interfaceC5122Z2);
        Object m8497O5 = c5155q.m8497O();
        if (m8520g3 || m8497O5 == obj6) {
            m8497O5 = new C9990s2(17, interfaceC5122Z2);
            c5155q.m8525i0(m8497O5);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m10258c = AbstractC6093a.m10258c(m15938B, (InterfaceC5042c) m8497O5);
        String str = "Open " + c9132p2.f38352c;
        C3220h m412x = AbstractC0165m.m412x(0, -1633490746, c5155q);
        C9181U7 c9181u7 = this.f40720u;
        boolean m8520g4 = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9132p2);
        Object m8497O6 = c5155q.m8497O();
        if (m8520g4 || m8497O6 == obj6) {
            m8497O6 = new C9996t(c9181u7, c9132p2, 15);
            c5155q.m8525i0(m8497O6);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10179e(m10258c, false, str, m412x, (InterfaceC5040a) m8497O6, 1), 2);
        C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
        int i10 = c5155q.f20740P;
        InterfaceC5142j0 m8533n = c5155q.m8533n();
        InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
        InterfaceC1392l.f4899d.getClass();
        InterfaceC5040a interfaceC5040a = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
            c5155q.m8532m(interfaceC5040a);
        } else {
            c5155q.m8531l0();
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
        C1386i c1386i = C1390k.f4896g;
        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
            AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
        }
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
        boolean z10 = this.f40714o;
        Boolean valueOf2 = Boolean.valueOf(z10);
        boolean z11 = c0966e.m2055o() == intValue && !m15637g;
        c5155q.m8506Y(5004770);
        boolean m8520g5 = c5155q.m8520g(interfaceC5122Z);
        Object m8497O7 = c5155q.m8497O();
        if (m8520g5 || m8497O7 == obj6) {
            m8497O7 = new C9990s2(18, interfaceC5122Z);
            c5155q.m8525i0(m8497O7);
        }
        c5155q.m8536q(false);
        AbstractC6456k.m11122d(c9132p2, valueOf2, null, true, z11, (InterfaceC5042c) m8497O7, AbstractC6929b.m12224b(-1137151145, new C9641F7(c9132p2, z10, this.f40719t, this.f40717r, this.f40718s, this.f40720u, intValue, this.f40712m, this.f40721v), c5155q), c5155q, 1575936, 4);
        c5155q.m8536q(true);
        return C0900B.f3255a;
    }
}
