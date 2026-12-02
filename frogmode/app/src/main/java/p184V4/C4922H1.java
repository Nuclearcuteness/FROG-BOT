package p184V4;

import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import java.util.List;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p093K6.C2715b;
import p133P4.C3513d;
import p159S4.C4108S;
import p159S4.C4180q1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: V4.H1 */
/* loaded from: classes3.dex */
public final class C4922H1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ String f19743m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f19744n;

    /* renamed from: o */
    public final /* synthetic */ List f19745o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f19746p;

    /* renamed from: q */
    public final /* synthetic */ C0396I f19747q;

    /* renamed from: r */
    public final /* synthetic */ List f19748r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f19749s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f19750t;

    /* renamed from: u */
    public final /* synthetic */ boolean f19751u;

    /* renamed from: v */
    public final /* synthetic */ boolean f19752v;

    public C4922H1(String str, InterfaceC5040a interfaceC5040a, List list, C5130d0 c5130d0, C0396I c0396i, List list2, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, boolean z8, boolean z9) {
        this.f19743m = str;
        this.f19744n = interfaceC5040a;
        this.f19745o = list;
        this.f19746p = c5130d0;
        this.f19747q = c0396i;
        this.f19748r = list2;
        this.f19749s = interfaceC5042c;
        this.f19750t = interfaceC5042c2;
        this.f19751u = z8;
        this.f19752v = z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC4925I1.m8192l(this.f19743m, c5155q, 0);
            c5155q.m8506Y(5004770);
            InterfaceC5040a interfaceC5040a2 = this.f19744n;
            boolean m8520g = c5155q.m8520g(interfaceC5040a2);
            Object m8497O = c5155q.m8497O();
            Object obj3 = C5145l.f20694a;
            if (m8520g || m8497O == obj3) {
                m8497O = new C3513d(3, interfaceC5040a2);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(c7735n, (InterfaceC5042c) m8497O);
            c5155q.m8506Y(-1633490746);
            final List list = this.f19745o;
            boolean m8524i = c5155q.m8524i(list);
            final C5130d0 c5130d0 = this.f19746p;
            boolean m8520g2 = m8524i | c5155q.m8520g(c5130d0);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj3) {
                m8497O2 = new C4180q1(5, c5130d0, list);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6093a.m10256a(m10269b, (InterfaceC5042c) m8497O2));
            float f8 = AbstractC4925I1.f19757a;
            float f9 = 10;
            C0253r0 c0253r0 = new C0253r0(f8, f9, f8, f9);
            C0230g m577h = AbstractC0240l.m577h(18);
            c5155q.m8506Y(-1224400529);
            final List list2 = this.f19748r;
            boolean m8524i2 = c5155q.m8524i(list2);
            final InterfaceC5042c interfaceC5042c = this.f19749s;
            boolean m8520g3 = m8524i2 | c5155q.m8520g(interfaceC5042c) | c5155q.m8520g(c5130d0);
            final InterfaceC5042c interfaceC5042c2 = this.f19750t;
            boolean m8520g4 = m8520g3 | c5155q.m8520g(interfaceC5042c2) | c5155q.m8524i(list);
            final boolean z8 = this.f19751u;
            boolean m8522h = m8520g4 | c5155q.m8522h(z8);
            final boolean z9 = this.f19752v;
            boolean m8522h2 = m8522h | c5155q.m8522h(z9);
            Object m8497O3 = c5155q.m8497O();
            if (m8522h2 || m8497O3 == obj3) {
                m8497O3 = new InterfaceC5042c() { // from class: V4.E1
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj4) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj4;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                        C2715b c2715b = new C2715b(20);
                        List list3 = list2;
                        interfaceC0425y.mo988c(list3.size(), new C5000n1(c2715b, 1, list3), new C4108S(9, list3, false), new C6928a(new C4919G1(list3, interfaceC5042c, c5130d0, interfaceC5042c2, list, z8), true, -1091073711));
                        if (z9) {
                            AbstractC0203L.m501b(interfaceC0425y, "loading-more", AbstractC4968d.f19990a, 2);
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10182a, this.f19747q, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O3, c5155q, 24960, 232);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
