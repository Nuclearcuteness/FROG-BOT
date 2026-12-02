package p248c5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import java.util.Map;
import java.util.WeakHashMap;
import p005A4.AbstractC0165m;
import p008B.AbstractC0200J0;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0222c;
import p009B0.AbstractC0276G;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p100L4.C2792A;
import p133P4.C3513d;
import p167T4.AbstractC4582z;
import p167T4.C4556c0;
import p184V4.C5018t1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p261e0.AbstractC6929b;
import p278g1.C7388o;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p442z0.AbstractC12295c;

/* renamed from: c5.G */
/* loaded from: classes3.dex */
public final class C6524G implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f26343m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f26344n;

    /* renamed from: o */
    public final /* synthetic */ boolean f26345o;

    /* renamed from: p */
    public final /* synthetic */ boolean f26346p;

    /* renamed from: q */
    public final /* synthetic */ C6542g f26347q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f26348r;

    /* renamed from: s */
    public final /* synthetic */ C6535S f26349s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f26350t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f26351u;

    /* renamed from: v */
    public final /* synthetic */ Map f26352v;

    public /* synthetic */ C6524G(InterfaceC5040a interfaceC5040a, boolean z8, boolean z9, C6542g c6542g, InterfaceC5042c interfaceC5042c, C6535S c6535s, InterfaceC5040a interfaceC5040a2, InterfaceC5042c interfaceC5042c2, Map map, int i8) {
        this.f26343m = i8;
        this.f26344n = interfaceC5040a;
        this.f26345o = z8;
        this.f26346p = z9;
        this.f26347q = c6542g;
        this.f26348r = interfaceC5042c;
        this.f26349s = c6535s;
        this.f26350t = interfaceC5040a2;
        this.f26351u = interfaceC5042c2;
        this.f26352v = map;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        InterfaceC7738q m10176b;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f26343m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    AbstractC4582z.m7602a(0, c5155q);
                    C4556c0 m8898K = AbstractC5427e.m8898K(c5155q);
                    C7735n c7735n = C7735n.f31624m;
                    FillElement fillElement = AbstractC6079e.f24408c;
                    c5155q.m8506Y(5004770);
                    InterfaceC5040a interfaceC5040a = this.f26344n;
                    boolean m8520g = c5155q.m8520g(interfaceC5040a);
                    Object m8497O = c5155q.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8520g || m8497O == c5112u) {
                        m8497O = new C3513d(5, interfaceC5040a);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m10269b = AbstractC6097a.m10269b(fillElement, (InterfaceC5042c) m8497O);
                    C2792A c2792a = AbstractC10513V.f44630a;
                    boolean z8 = this.f26345o;
                    if (m8898K != null) {
                        m10176b = AbstractC6065a.m10176b(AbstractC5427e.m8897J(c7735n, m8898K), C10548x.m17061c(0.75f, C10548x.f44714b), c2792a);
                    } else {
                        m10176b = AbstractC6065a.m10176b(c7735n, C10548x.m17061c(z8 ? 0.86f : 0.75f, C10548x.f44714b), c2792a);
                    }
                    InterfaceC7738q mo483j = m10269b.mo483j(m10176b);
                    c5155q.m8506Y(5004770);
                    boolean m8520g2 = c5155q.m8520g(interfaceC5040a);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g2 || m8497O2 == c5112u) {
                        m8497O2 = new C6523F(interfaceC5040a, null);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m595a = AbstractC0276G.m595a(mo483j, c0900b, (InterfaceC5044e) m8497O2);
                    WeakHashMap weakHashMap = C0194G0.f664w;
                    InterfaceC7738q mo483j2 = AbstractC0200J0.m493a(m595a, C0222c.m557f(c5155q).f675k).mo483j(z8 ? AbstractC6075a.m10198i(c7735n, 48, 27) : c7735n);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    C1386i c1386i = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
                    C1386i c1386i2 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i3);
                    }
                    C1386i c1386i4 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q, 48);
                    int i9 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, fillElement);
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
                    AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
                    }
                    AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                    boolean z9 = this.f26346p;
                    AbstractC6526I.m11459d(interfaceC5040a, z9, c5155q, 0);
                    c5155q.m8506Y(1823182014);
                    C6542g c6542g = this.f26347q;
                    int size = c6542g.f26436e.size();
                    boolean z10 = this.f26345o;
                    if (size > 1) {
                        AbstractC6526I.m11465j(c6542g.f26436e, c6542g.f26437f.f26402a, this.f26348r, z10, c5155q, 0);
                    }
                    c5155q.m8536q(false);
                    AbstractC12295c.m19524a(AbstractC6079e.m10214e(AbstractC0165m.m388K(c7735n), 1.0f), C7723b.f31603q, false, AbstractC6929b.m12224b(-1534593280, new C5018t1(c6542g, this.f26349s, this.f26350t, this.f26351u, z9, this.f26352v), c5155q), c5155q, 3120, 4);
                    AbstractC6526I.m11467l(z10, z9, c5155q, 0);
                    c5155q.m8536q(true);
                    c5155q.m8536q(true);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    C7388o c7388o = new C7388o(7, false);
                    InterfaceC5042c interfaceC5042c = this.f26351u;
                    Map map = this.f26352v;
                    InterfaceC5040a interfaceC5040a2 = this.f26344n;
                    AbstractC6463r.m11186f(interfaceC5040a2, c7388o, AbstractC6929b.m12224b(-1773790062, new C6524G(interfaceC5040a2, this.f26345o, this.f26346p, this.f26347q, this.f26348r, this.f26349s, this.f26350t, interfaceC5042c, map, 0), c5155q2), c5155q2, 432, 0);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
