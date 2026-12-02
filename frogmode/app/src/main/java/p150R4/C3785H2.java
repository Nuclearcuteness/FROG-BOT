package p150R4;

import android.content.Context;
import android.support.v4.media.session.C6062z;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0230g;
import p008B.C0265x0;
import p008B.InterfaceC0251q0;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p129P.AbstractC3488b;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.C4272L3;
import p166T3.C4494J;
import p166T3.EnumC4493I;
import p175U4.C4787l;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p184V4.C4986j;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p273f5.AbstractC7277l1;
import p273f5.C7196E;
import p293h7.InterfaceC7631D;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p320k5.C9462y6;
import p329l5.AbstractC9778V1;
import p329l5.C9700M3;
import p329l5.C9709N3;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;
import p415w.C11633D0;
import p442z0.AbstractC12295c;

/* renamed from: R4.H2 */
/* loaded from: classes3.dex */
public final class C3785H2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f13696m;

    /* renamed from: n */
    public final /* synthetic */ Object f13697n;

    /* renamed from: o */
    public final /* synthetic */ Object f13698o;

    /* renamed from: p */
    public final /* synthetic */ Object f13699p;

    /* renamed from: q */
    public final /* synthetic */ Object f13700q;

    /* renamed from: r */
    public final /* synthetic */ Object f13701r;

    /* renamed from: s */
    public final /* synthetic */ Object f13702s;

    /* renamed from: t */
    public final /* synthetic */ Object f13703t;

    public /* synthetic */ C3785H2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i8) {
        this.f13696m = i8;
        this.f13697n = obj;
        this.f13698o = obj2;
        this.f13699p = obj3;
        this.f13700q = obj4;
        this.f13701r = obj5;
        this.f13702s = obj6;
        this.f13703t = obj7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Context context;
        C9462y6 c9462y6;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C10207e c10207e;
        Context context2;
        C9462y6 c9462y62;
        switch (this.f13696m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC6065a.m10176b(AbstractC6079e.f24408c, C10548x.m17061c(0.94f, C10548x.f44714b), AbstractC10513V.f44630a), false, "Close synopsis", null, (InterfaceC5040a) this.f13697n, 5);
                    c5155q.m8506Y(-1746271574);
                    C10207e c10207e2 = (C10207e) this.f13698o;
                    boolean m8524i = c5155q.m8524i(c10207e2);
                    C11633D0 c11633d0 = (C11633D0) this.f13699p;
                    boolean m8520g = m8524i | c5155q.m8520g(c11633d0);
                    InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) this.f13700q;
                    boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5113U0);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g2 || m8497O == C5145l.f20694a) {
                        m8497O = new C3781G2(c10207e2, c11633d0, interfaceC5113U0, 0);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10179e, (InterfaceC5042c) m8497O);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10269b);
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
                    C6076b c6076b = C6076b.f24403a;
                    InterfaceC7738q m15015T = AbstractC8970b.m15015T(AbstractC6075a.m10198i(AbstractC6079e.m10214e(AbstractC6079e.m10227r(c6076b.mo590a(c7735n, C7723b.f31603q), 0.0f, 900, 1), 1.0f), 48, 56), c11633d0);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                    int i9 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m15015T);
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
                    long j8 = C10548x.f44717e;
                    AbstractC4237E3.m7395b((String) this.f13702s, null, j8, AbstractC3488b.m6368I(26), C4871t.f19476w, null, 0L, null, AbstractC3488b.m6368I(32), 0, false, 0, 0, null, null, c5155q, 200064, 6, 130002);
                    float f8 = 16;
                    AbstractC4237E3.m7395b((String) this.f13703t, AbstractC6075a.m10201l(c7735n, 0.0f, f8, 0.0f, 0.0f, 13), C10548x.m17061c(0.88f, j8), 0L, null, null, 0L, null, AbstractC3488b.m6368I(26), 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16149j, c5155q, 432, 6, 64504);
                    c5155q.m8536q(true);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    AbstractC4362g2.m7468c((InterfaceC5040a) this.f13697n, AbstractC3692p.m6856a(AbstractC6093a.m10257b(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31601o), f8), (C10257p) this.f13701r), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 0, 4), false, m6858c.m6866h(AbstractC4362g2.m7474i(c5155q)), AbstractC6929b.m12224b(-1685667887, new C3846X0(m6858c, 2), c5155q), c5155q, 196608, 20);
                    c5155q.m8536q(true);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6079e.m10214e((InterfaceC7738q) this.f13697n, 1.0f));
                    C0230g m577h = AbstractC0240l.m577h(8);
                    c5155q2.m8506Y(-1224400529);
                    List list = (List) this.f13699p;
                    boolean m8524i2 = c5155q2.m8524i(list);
                    List list2 = (List) this.f13700q;
                    boolean m8524i3 = m8524i2 | c5155q2.m8524i(list2) | c5155q2.m8520g((InterfaceC5042c) this.f13701r) | c5155q2.m8524i((Map) this.f13702s);
                    C6062z c6062z = (C6062z) this.f13703t;
                    boolean m8524i4 = m8524i3 | c5155q2.m8524i(c6062z);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8524i4 || m8497O2 == C5145l.f20694a) {
                        C4986j c4986j = new C4986j((Object) list, (Object) c6062z, (Collection) list2, (InterfaceC5042c) this.f13701r, this.f13702s, 3);
                        c5155q2.m8525i0(c4986j);
                        m8497O2 = c4986j;
                    }
                    c5155q2.m8536q(false);
                    AbstractC12295c.m19527d(m10182a, null, (InterfaceC0251q0) this.f13698o, false, m577h, null, null, false, (InterfaceC5042c) m8497O2, c5155q2, 24576, 234);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C5136g0 c5136g0 = (C5136g0) this.f13698o;
                    if (((Boolean) c5136g0.getValue()).booleanValue()) {
                        boolean booleanValue = ((Boolean) ((InterfaceC5122Z) this.f13699p).getValue()).booleanValue();
                        String str = (String) ((InterfaceC5122Z) this.f13700q).getValue();
                        C5136g0 c5136g02 = (C5136g0) this.f13701r;
                        boolean booleanValue2 = ((Boolean) c5136g02.getValue()).booleanValue();
                        C5136g0 c5136g03 = (C5136g0) this.f13702s;
                        String str2 = (String) c5136g03.getValue();
                        c5155q3.m8506Y(-1746271574);
                        Object m8497O3 = c5155q3.m8497O();
                        C5112U c5112u = C5145l.f20694a;
                        if (m8497O3 == c5112u) {
                            m8497O3 = new C7196E(c5136g02, c5136g0, c5136g03, 1);
                            c5155q3.m8525i0(m8497O3);
                        }
                        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O3;
                        c5155q3.m8536q(false);
                        c5155q3.m8506Y(-1224400529);
                        boolean m8524i5 = c5155q3.m8524i((InterfaceC7631D) this.f13697n);
                        Object m8497O4 = c5155q3.m8497O();
                        if (m8524i5 || m8497O4 == c5112u) {
                            C4787l c4787l = new C4787l((InterfaceC7631D) this.f13697n, (C5136g0) this.f13701r, (C5136g0) this.f13702s, (C5136g0) this.f13703t, (C5136g0) this.f13698o, 5);
                            c5155q3.m8525i0(c4787l);
                            m8497O4 = c4787l;
                        }
                        InterfaceC5044e interfaceC5044e = (InterfaceC5044e) m8497O4;
                        Object m507h = AbstractC0203L.m507h(-1746271574, c5155q3, false);
                        if (m507h == c5112u) {
                            m507h = new C7196E((C5136g0) this.f13703t, c5136g03, c5136g0, 2);
                            c5155q3.m8525i0(m507h);
                        }
                        c5155q3.m8536q(false);
                        AbstractC7277l1.m12574f(booleanValue, str, booleanValue2, str2, interfaceC5040a, interfaceC5044e, (InterfaceC5040a) m507h, c5155q3, 1597440);
                    }
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C7735n c7735n2 = C7735n.f31624m;
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31608v, c5155q4, 0);
                    int i10 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q4.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q4, c7735n2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j2);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n3);
                    C1386i c1386i5 = C1390k.f4896g;
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q4, i10, c1386i5);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c3);
                    c5155q4.m8506Y(-271663972);
                    C4494J c4494j = (C4494J) this.f13697n;
                    EnumC4493I enumC4493I = EnumC4493I.f17392p;
                    C5112U c5112u2 = C5145l.f20694a;
                    C10207e c10207e3 = (C10207e) this.f13698o;
                    C9462y6 c9462y63 = (C9462y6) this.f13700q;
                    EnumC4493I enumC4493I2 = c4494j.f17397b;
                    Context context3 = (Context) this.f13699p;
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f13701r;
                    InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) this.f13702s;
                    InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) this.f13703t;
                    if (enumC4493I2 == enumC4493I) {
                        C11428g m8940x = AbstractC5427e.m8940x();
                        c5155q4.m8506Y(-1224400529);
                        boolean m8524i6 = c5155q4.m8524i(c10207e3) | c5155q4.m8524i(context3) | c5155q4.m8524i(c9462y63);
                        Object m8497O5 = c5155q4.m8497O();
                        if (m8524i6 || m8497O5 == c5112u2) {
                            interfaceC5122Z = interfaceC5122Z3;
                            interfaceC5122Z2 = interfaceC5122Z4;
                            context2 = context3;
                            c9462y62 = c9462y63;
                            m8497O5 = new C9700M3(context2, c9462y62, c10207e3, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z5);
                            c10207e = c10207e3;
                            interfaceC5122Z5 = interfaceC5122Z5;
                            c5155q4.m8525i0(m8497O5);
                        } else {
                            interfaceC5122Z = interfaceC5122Z3;
                            interfaceC5122Z2 = interfaceC5122Z4;
                            context2 = context3;
                            c9462y62 = c9462y63;
                            c10207e = c10207e3;
                        }
                        c5155q4.m8536q(false);
                        context = context2;
                        c9462y6 = c9462y62;
                        AbstractC9778V1.m15954p(m8940x, "Retry download", (InterfaceC5040a) m8497O5, null, 0L, c5155q4, 48, 24);
                    } else {
                        context = context3;
                        c9462y6 = c9462y63;
                        interfaceC5122Z = interfaceC5122Z3;
                        interfaceC5122Z2 = interfaceC5122Z4;
                        c10207e = c10207e3;
                    }
                    c5155q4.m8536q(false);
                    C11428g m8935s = enumC4493I2 == enumC4493I ? AbstractC5427e.m8935s() : AbstractC4881d.m8117w();
                    String str3 = enumC4493I2 == enumC4493I ? "Remove failed download" : "Cancel download";
                    c5155q4.m8506Y(-1224400529);
                    Context context4 = context;
                    C9462y6 c9462y64 = c9462y6;
                    boolean m8524i7 = c5155q4.m8524i(c10207e) | c5155q4.m8524i(context4) | c5155q4.m8524i(c9462y64) | c5155q4.m8524i(c4494j);
                    Object m8497O6 = c5155q4.m8497O();
                    if (m8524i7 || m8497O6 == c5112u2) {
                        C9709N3 c9709n3 = new C9709N3(context4, c9462y64, c4494j, c10207e, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z5);
                        c5155q4.m8525i0(c9709n3);
                        m8497O6 = c9709n3;
                    }
                    c5155q4.m8536q(false);
                    AbstractC9778V1.m15954p(m8935s, str3, (InterfaceC5040a) m8497O6, null, 0L, c5155q4, 0, 24);
                    c5155q4.m8536q(true);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
