package p184V4;

import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p039E4.C0799B;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p093K6.C2715b;
import p159S4.C4108S;
import p159S4.C4180q1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: V4.p1 */
/* loaded from: classes3.dex */
public final class C5006p1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ String f20243m;

    /* renamed from: n */
    public final /* synthetic */ List f20244n;

    /* renamed from: o */
    public final /* synthetic */ List f20245o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f20246p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f20247q;

    /* renamed from: r */
    public final /* synthetic */ List f20248r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f20249s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f20250t;

    /* renamed from: u */
    public final /* synthetic */ boolean f20251u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f20252v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f20253w;

    public C5006p1(String str, List list, List list2, C5130d0 c5130d0, InterfaceC5040a interfaceC5040a, List list3, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f20243m = str;
        this.f20244n = list;
        this.f20245o = list2;
        this.f20246p = c5130d0;
        this.f20247q = interfaceC5040a;
        this.f20248r = list3;
        this.f20249s = interfaceC5042c;
        this.f20250t = interfaceC5042c2;
        this.f20251u = z8;
        this.f20252v = interfaceC5122Z;
        this.f20253w = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0253r0 c0253r0;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(1276603195);
            String str = this.f20243m;
            if (str != null) {
                AbstractC4925I1.m8192l(str, c5155q, 0);
            }
            c5155q.m8536q(false);
            final List list = this.f20244n;
            C0799B c0799b = (C0799B) AbstractC1147p.m2301M0(list);
            C0396I m8179p = AbstractC4912E0.m8179p(c0799b != null ? Integer.valueOf(c0799b.f2861a) : null, AbstractC4925I1.m8193m(c5155q), c5155q, 0);
            c5155q.m8506Y(-1224400529);
            final List list2 = this.f20245o;
            boolean m8524i = c5155q.m8524i(list2);
            final C5130d0 c5130d0 = this.f20246p;
            boolean m8520g = m8524i | c5155q.m8520g(c5130d0);
            InterfaceC5040a interfaceC5040a = this.f20247q;
            boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5040a);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            final InterfaceC5122Z interfaceC5122Z = this.f20252v;
            if (m8520g2 || m8497O == c5112u) {
                m8497O = new C4991k1(interfaceC5040a, interfaceC5122Z, list2, c5130d0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(c7735n, (InterfaceC5042c) m8497O);
            c5155q.m8506Y(-1633490746);
            final List list3 = this.f20248r;
            boolean m8524i2 = c5155q.m8524i(list3) | c5155q.m8520g(c5130d0);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == c5112u) {
                m8497O2 = new C4180q1(2, c5130d0, list3);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6093a.m10256a(m10269b, (InterfaceC5042c) m8497O2));
            float f8 = AbstractC4925I1.f19757a;
            float f9 = 10;
            C0253r0 c0253r02 = new C0253r0(f8, f9, f8, f9);
            C0230g m577h = AbstractC0240l.m577h(18);
            c5155q.m8506Y(-1224400529);
            boolean m8524i3 = c5155q.m8524i(list);
            final InterfaceC5042c interfaceC5042c = this.f20249s;
            boolean m8520g3 = m8524i3 | c5155q.m8520g(interfaceC5042c);
            final InterfaceC5042c interfaceC5042c2 = this.f20250t;
            boolean m8520g4 = m8520g3 | c5155q.m8520g(interfaceC5042c2) | c5155q.m8524i(list2) | c5155q.m8524i(list3) | c5155q.m8520g(c5130d0);
            final boolean z8 = this.f20251u;
            boolean m8522h = m8520g4 | c5155q.m8522h(z8);
            Object m8497O3 = c5155q.m8497O();
            if (m8522h || m8497O3 == c5112u) {
                final InterfaceC5122Z interfaceC5122Z2 = this.f20253w;
                c0253r0 = c0253r02;
                InterfaceC5042c interfaceC5042c3 = new InterfaceC5042c() { // from class: V4.j1
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj3) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj3;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                        C2715b c2715b = new C2715b(19);
                        List list4 = list;
                        interfaceC0425y.mo988c(list4.size(), new C5000n1(c2715b, 0, list4), new C4108S(8, list4, false), new C6928a(new C5003o1(list4, interfaceC5042c, interfaceC5042c2, list2, list3, c5130d0, z8, interfaceC5122Z2, interfaceC5122Z), true, -1091073711));
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(interfaceC5042c3);
                m8497O3 = interfaceC5042c3;
            } else {
                c0253r0 = c0253r02;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10182a, m8179p, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O3, c5155q, 24960, 232);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
