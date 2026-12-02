package p184V4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import com.anilili.data.model.Media;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p015B6.C0377o;
import p017C.C0396I;
import p017C.C0404d;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p041E6.C0900B;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p100L4.C2792A;
import p129P.AbstractC3487a;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.AbstractC3902j;
import p153R7.AbstractC4002a;
import p159S4.C4094N;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;

/* renamed from: V4.U */
/* loaded from: classes3.dex */
public final class C4947U extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f19871n = 1;

    /* renamed from: o */
    public final /* synthetic */ List f19872o;

    /* renamed from: p */
    public final /* synthetic */ float f19873p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f19874q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f19875r;

    /* renamed from: s */
    public final /* synthetic */ boolean f19876s;

    /* renamed from: t */
    public final /* synthetic */ Object f19877t;

    /* renamed from: u */
    public final /* synthetic */ Object f19878u;

    /* renamed from: v */
    public final /* synthetic */ Object f19879v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4947U(List list, float f8, C3679c c3679c, C0396I c0396i, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, boolean z8) {
        super(4);
        this.f19872o = list;
        this.f19873p = f8;
        this.f19877t = c3679c;
        this.f19878u = c0396i;
        this.f19874q = interfaceC5042c;
        this.f19875r = interfaceC5042c2;
        this.f19879v = interfaceC5042c3;
        this.f19876s = z8;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0507  */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        boolean z8;
        C0377o c0377o;
        Object obj5;
        C1386i c1386i;
        boolean m8524i;
        Object m8497O;
        int i9;
        float m1834c;
        int i10;
        InterfaceC5040a interfaceC5040a;
        switch (this.f19871n) {
            case 0:
                Object obj6 = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i8 = (c5155q.m8520g(obj6) ? 4 : 2) | intValue2;
                } else {
                    i8 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C0799B c0799b = (C0799B) this.f19872o.get(intValue);
                    c5155q.m8506Y(1050982224);
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m6850c = AbstractC3682f.m6850c(AbstractC6079e.m10225p(c7735n, this.f19873p).mo483j(intValue == 0 ? AbstractC6093a.m10257b(c7735n, (C10257p) this.f19877t) : c7735n), AbstractC3682f.f13379i, 0.0f, c5155q, 48, 6);
                    String str = "Resume " + c0799b.f2862b;
                    c5155q.m8506Y(-1633490746);
                    boolean m8524i2 = c5155q.m8524i(c0799b);
                    Object m8497O2 = c5155q.m8497O();
                    Object obj7 = C5145l.f20694a;
                    if (m8524i2 || m8497O2 == obj7) {
                        m8497O2 = new C4943S(c0799b, (InterfaceC5122Z) this.f19878u, 0);
                        c5155q.m8525i0(m8497O2);
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O2;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = this.f19874q;
                    boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(c0799b);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8520g || m8497O3 == obj7) {
                        m8497O3 = new C4945T(interfaceC5042c, c0799b, 0);
                        c5155q.m8525i0(m8497O3);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m10181g = AbstractC6065a.m10181g(m6850c, str, null, "Manage Continue Watching", interfaceC5040a2, (InterfaceC5040a) m8497O3, 37);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                    int i11 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10181g);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a3 = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a3);
                    } else {
                        c5155q.m8531l0();
                    }
                    C1386i c1386i2 = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i2, c5155q, m591a);
                    C1386i c1386i3 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n);
                    C1386i c1386i4 = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q, i11, c1386i4);
                    }
                    C1386i c1386i5 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c);
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n, 1.0f), 1.7777778f), AbstractC1523g.m3266b(8));
                    AbstractC5148m0 abstractC5148m0 = AbstractC4380k0.f16860a;
                    long j8 = ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16785r;
                    C2792A c2792a = AbstractC10513V.f44630a;
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, j8, c2792a);
                    C7730i c7730i = C7723b.f31599m;
                    InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                    int i12 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10176b);
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a3);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i2, c5155q, m587e);
                    AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n2);
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q, i12, c1386i4);
                    }
                    AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c2);
                    C6076b c6076b = C6076b.f24403a;
                    c5155q.m8506Y(-454029974);
                    if (this.f19876s) {
                        c5155q.m8506Y(1849434622);
                        Object m8497O4 = c5155q.m8497O();
                        if (m8497O4 == obj7) {
                            m8497O4 = new C0377o();
                            c5155q.m8525i0(m8497O4);
                        }
                        c0377o = (C0377o) m8497O4;
                        z8 = false;
                        c5155q.m8536q(false);
                    } else {
                        z8 = false;
                        c0377o = null;
                    }
                    c5155q.m8536q(z8);
                    FillElement fillElement = AbstractC6079e.f24408c;
                    InterfaceC7738q mo483j = fillElement.mo483j(c0377o != null ? AbstractC4002a.m7181w(c7735n, c0377o) : c7735n);
                    C0377o c0377o2 = c0377o;
                    InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, z8);
                    int i13 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, mo483j);
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a3);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i2, c5155q, m587e2);
                    AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n3);
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q, i13, c1386i4);
                    }
                    AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c3);
                    StringBuilder sb = new StringBuilder("Resume ");
                    String str2 = c0799b.f2862b;
                    sb.append(str2);
                    AbstractC7585p.m13184c(c0799b.f2863c, sb.toString(), fillElement, null, C1029i.f3679a, c5155q, 1573248, 4024);
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(fillElement, C10548x.m17061c(0.3f, C10548x.f44714b), c2792a), c5155q, 6);
                    c5155q.m8536q(true);
                    C11428g m6312Q = AbstractC3487a.m6312Q();
                    long j9 = C10548x.f44717e;
                    AbstractC4239F0.m7398b(m6312Q, null, c6076b.mo590a(c7735n, C7723b.f31603q), j9, c5155q, 3120, 0);
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, c7730i), 1.0f), 5);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f812g, C7723b.f31608v, c5155q, 6);
                    int i14 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10197h);
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a3);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i2, c5155q, m589b);
                    AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n4);
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q, i14, c1386i4);
                    }
                    AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c4);
                    C11428g m8937u = AbstractC5427e.m8937u();
                    String str3 = "Details for " + str2;
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = this.f19875r;
                    boolean m8520g2 = c5155q.m8520g(interfaceC5042c2) | c5155q.m8524i(c0799b);
                    Object m8497O5 = c5155q.m8497O();
                    if (m8520g2) {
                        obj5 = obj7;
                    } else {
                        obj5 = obj7;
                        if (m8497O5 != obj5) {
                            c1386i = c1386i5;
                            c5155q.m8536q(false);
                            Object obj8 = obj5;
                            C1386i c1386i6 = c1386i;
                            AbstractC3902j.m7091c(m8937u, str3, (InterfaceC5040a) m8497O5, null, c0377o2, c5155q, 0, 8);
                            C11428g m8117w = AbstractC4881d.m8117w();
                            String str4 = "Remove " + str2 + " from Continue Watching";
                            c5155q.m8506Y(-1633490746);
                            m8524i = c5155q.m8524i(c0799b);
                            m8497O = c5155q.m8497O();
                            if (!m8524i || m8497O == obj8) {
                                m8497O = new C4943S(c0799b, (InterfaceC5122Z) this.f19879v, 1);
                                c5155q.m8525i0(m8497O);
                            }
                            c5155q.m8536q(false);
                            AbstractC3902j.m7091c(m8117w, str4, (InterfaceC5040a) m8497O, null, c0377o2, c5155q, 0, 8);
                            c5155q.m8536q(true);
                            float f8 = 4;
                            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31605s), 1.0f), f8), C10548x.m17061c(0.25f, j9), c2792a);
                            InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i, false);
                            i9 = c5155q.f20740P;
                            InterfaceC5142j0 m8533n5 = c5155q.m8533n();
                            InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q, m10176b2);
                            c5155q.m8513c0();
                            if (c5155q.f20739O) {
                                c5155q.m8531l0();
                            } else {
                                c5155q.m8532m(interfaceC5040a3);
                            }
                            AbstractC5157r.m8579d0(c1386i2, c5155q, m587e3);
                            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n5);
                            if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i4);
                            }
                            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c5);
                            m1834c = c0799b.m1834c();
                            if (m1834c < 0.03f) {
                                m1834c = 0.03f;
                            }
                            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, m1834c), f8), ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16768a, c2792a), c5155q, 0);
                            c5155q.m8536q(true);
                            c5155q.m8536q(true);
                            AbstractC5148m0 abstractC5148m02 = AbstractC4277M3.f16205a;
                            AbstractC4237E3.m7395b(c0799b.f2862b, AbstractC6075a.m10201l(c7735n, 0.0f, 6, 0.0f, 0.0f, 13), 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m02)).f16152m, c5155q, 48, 3120, 55292);
                            AbstractC4237E3.m7395b(AbstractC5147m.m8427F("Episode ", AbstractC0802E.m1836b(c0799b.f2864d)), null, ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m02)).f16154o, c5155q, 0, 0, 65530);
                            c5155q.m8536q(true);
                            c5155q.m8536q(false);
                        }
                    }
                    c1386i = c1386i5;
                    m8497O5 = new C4945T(interfaceC5042c2, c0799b, 1);
                    c5155q.m8525i0(m8497O5);
                    c5155q.m8536q(false);
                    Object obj82 = obj5;
                    C1386i c1386i62 = c1386i;
                    AbstractC3902j.m7091c(m8937u, str3, (InterfaceC5040a) m8497O5, null, c0377o2, c5155q, 0, 8);
                    C11428g m8117w2 = AbstractC4881d.m8117w();
                    String str42 = "Remove " + str2 + " from Continue Watching";
                    c5155q.m8506Y(-1633490746);
                    m8524i = c5155q.m8524i(c0799b);
                    m8497O = c5155q.m8497O();
                    if (!m8524i) {
                    }
                    m8497O = new C4943S(c0799b, (InterfaceC5122Z) this.f19879v, 1);
                    c5155q.m8525i0(m8497O);
                    c5155q.m8536q(false);
                    AbstractC3902j.m7091c(m8117w2, str42, (InterfaceC5040a) m8497O, null, c0377o2, c5155q, 0, 8);
                    c5155q.m8536q(true);
                    float f82 = 4;
                    InterfaceC7738q m10176b22 = AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31605s), 1.0f), f82), C10548x.m17061c(0.25f, j9), c2792a);
                    InterfaceC0997J m587e32 = AbstractC0254s.m587e(c7730i, false);
                    i9 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n52 = c5155q.m8533n();
                    InterfaceC7738q m13360c52 = AbstractC7739r.m13360c(c5155q, m10176b22);
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                    }
                    AbstractC5157r.m8579d0(c1386i2, c5155q, m587e32);
                    AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n52);
                    if (!c5155q.f20739O) {
                    }
                    AbstractC10303E.m16437A(i9, c5155q, i9, c1386i4);
                    AbstractC5157r.m8579d0(c1386i62, c5155q, m13360c52);
                    m1834c = c0799b.m1834c();
                    if (m1834c < 0.03f) {
                    }
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, m1834c), f82), ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16768a, c2792a), c5155q, 0);
                    c5155q.m8536q(true);
                    c5155q.m8536q(true);
                    AbstractC5148m0 abstractC5148m022 = AbstractC4277M3.f16205a;
                    AbstractC4237E3.m7395b(c0799b.f2862b, AbstractC6075a.m10201l(c7735n, 0.0f, 6, 0.0f, 0.0f, 13), 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m022)).f16152m, c5155q, 48, 3120, 55292);
                    AbstractC4237E3.m7395b(AbstractC5147m.m8427F("Episode ", AbstractC0802E.m1836b(c0799b.f2864d)), null, ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m022)).f16154o, c5155q, 0, 0, 65530);
                    c5155q.m8536q(true);
                    c5155q.m8536q(false);
                }
                break;
            default:
                Object obj9 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i10 = (c5155q2.m8520g(obj9) ? 4 : 2) | intValue4;
                } else {
                    i10 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i10 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i10 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    Media media = (Media) this.f19872o.get(intValue3);
                    c5155q2.m8506Y(-146957835);
                    InterfaceC7738q interfaceC7738q = C7735n.f31624m;
                    InterfaceC7738q m10225p = AbstractC6079e.m10225p(interfaceC7738q, this.f19873p);
                    c5155q2.m8506Y(1519287055);
                    C3679c c3679c = (C3679c) this.f19877t;
                    boolean m6847i = c3679c.m6847i();
                    Object obj10 = C5145l.f20694a;
                    if (!m6847i && !c3679c.m6845g()) {
                        c5155q2.m8506Y(-1633490746);
                        Object obj11 = (C0396I) this.f19878u;
                        boolean m8520g3 = ((((i10 & 112) ^ 48) > 32 && c5155q2.m8516e(intValue3)) || (i10 & 48) == 32) | c5155q2.m8520g(obj11);
                        Object m8497O6 = c5155q2.m8497O();
                        if (m8520g3 || m8497O6 == obj10) {
                            m8497O6 = new C4903B0(obj11, intValue3, 0);
                            c5155q2.m8525i0(m8497O6);
                        }
                        c5155q2.m8536q(false);
                        interfaceC7738q = AbstractC6096a.m10266a(interfaceC7738q, (InterfaceC5042c) m8497O6);
                    }
                    c5155q2.m8536q(false);
                    InterfaceC7738q mo483j2 = m10225p.mo483j(interfaceC7738q);
                    String str5 = (String) this.f19874q.mo350c(media);
                    int i15 = intValue3 + 1;
                    c5155q2.m8506Y(1519324633);
                    InterfaceC5042c interfaceC5042c3 = this.f19875r;
                    if (interfaceC5042c3 == null) {
                        interfaceC5040a = null;
                    } else {
                        c5155q2.m8506Y(-1633490746);
                        boolean m8520g4 = c5155q2.m8520g(interfaceC5042c3) | c5155q2.m8524i(media);
                        Object m8497O7 = c5155q2.m8497O();
                        if (m8520g4 || m8497O7 == obj10) {
                            m8497O7 = new C4094N(interfaceC5042c3, media, 4);
                            c5155q2.m8525i0(m8497O7);
                        }
                        interfaceC5040a = (InterfaceC5040a) m8497O7;
                        c5155q2.m8536q(false);
                    }
                    InterfaceC5040a interfaceC5040a4 = interfaceC5040a;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) this.f19879v;
                    boolean m8520g5 = c5155q2.m8520g(interfaceC5042c4) | c5155q2.m8524i(media);
                    Object m8497O8 = c5155q2.m8497O();
                    if (m8520g5 || m8497O8 == obj10) {
                        m8497O8 = new C4094N(interfaceC5042c4, media, 5);
                        c5155q2.m8525i0(m8497O8);
                    }
                    c5155q2.m8536q(false);
                    AbstractC3902j.m7090b(media, (InterfaceC5040a) m8497O8, mo483j2, this.f19876s, str5, interfaceC5040a4, Integer.valueOf(i15), c5155q2, 0, 0);
                    c5155q2.m8536q(false);
                }
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4947U(List list, float f8, C10257p c10257p, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, boolean z8, InterfaceC5042c interfaceC5042c2, InterfaceC5122Z interfaceC5122Z2) {
        super(4);
        this.f19872o = list;
        this.f19873p = f8;
        this.f19877t = c10257p;
        this.f19874q = interfaceC5042c;
        this.f19878u = interfaceC5122Z;
        this.f19876s = z8;
        this.f19875r = interfaceC5042c2;
        this.f19879v = interfaceC5122Z2;
    }
}
