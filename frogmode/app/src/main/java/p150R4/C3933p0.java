package p150R4;

import android.content.Context;
import android.support.v4.media.session.C6062z;
import android.view.View;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.anilili.data.model.Category;
import com.anilili.data.model.Trailer;
import java.util.WeakHashMap;
import org.chromium.net.UrlRequest;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.InterfaceC0251q0;
import p008B.InterfaceC0267y0;
import p009B0.C0307x;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.AbstractC1022e0;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1125G;
import p057G4.C1285n;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p078J.C1883t;
import p085J7.AbstractC1965l;
import p100L4.C2804E;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p100L4.EnumC2947w;
import p109M4.C3010F;
import p117N4.C3172c;
import p117N4.EnumC3175f;
import p125O4.C3418n;
import p129P.AbstractC3487a;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p159S4.AbstractC4167m0;
import p162T.AbstractC4219B0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4365h0;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4554b0;
import p167T4.C4556c0;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5089I;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5370l1;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p228a5.AbstractC6000o;
import p241b7.AbstractC6437i;
import p244c1.C6450e;
import p247c4.C6491A;
import p248c5.C6554s;
import p264e5.C7012q;
import p273f5.AbstractC7293r;
import p273f5.C7312x0;
import p277g0.C7368u;
import p282g5.AbstractC7501g;
import p282g5.C7495a;
import p291h5.AbstractC7598c;
import p291h5.EnumC7597b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C7851F6;
import p320k5.C9132P2;
import p320k5.C9167T2;
import p322k7.InterfaceC9524k0;
import p329l5.AbstractC9778V1;
import p329l5.C9937m3;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.C10532h;
import p377r0.InterfaceC10742d;
import p400u0.C11204a;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;
import p442z0.AbstractC12295c;

/* renamed from: R4.p0 */
/* loaded from: classes3.dex */
public final class C3933p0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14391m;

    /* renamed from: n */
    public final /* synthetic */ Object f14392n;

    public /* synthetic */ C3933p0(int i8, Object obj) {
        this.f14391m = i8;
        this.f14392n = obj;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C7735n c7735n = C7735n.f31624m;
        final int i8 = 1;
        Object obj4 = C5145l.f20694a;
        final int i9 = 0;
        C0900B c0900b = C0900B.f3255a;
        Object obj5 = this.f14392n;
        switch (this.f14391m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue & 17) != 16 || !c5155q.m8487E()) {
                    AbstractC4237E3.m7395b(((C3418n) obj5).m6105g() ? "Stop" : "Dismiss", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue2 & 17) != 16 || !c5155q2.m8487E()) {
                    EnumC3175f enumC3175f = ((C3172c) obj5).f11449a.f11447p;
                    AbstractC4237E3.m7395b(enumC3175f != null ? enumC3175f.f11466m : "Try again", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 0, 0, 131070);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) != 16 || !c5155q3.m8487E()) {
                    AbstractC4167m0.m7366w((Trailer) obj5, c5155q3, 0);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) != 16 || !c5155q4.m8487E()) {
                    AbstractC4759u.m7893n(c5155q4, AbstractC6079e.m10216g(c7735n, ((C3679c) obj5).m6840b()));
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
            case 4:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q5 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC7738q, "$this$composed");
                Object m506g = AbstractC0203L.m506g(1990415536, 1849434622, c5155q5);
                if (m506g == obj4) {
                    m506g = AbstractC5157r.m8564S(new C10333c(0L), C5112U.f20651r);
                    c5155q5.m8525i0(m506g);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m506g;
                Object m507h = AbstractC0203L.m507h(5004770, c5155q5, false);
                if (m507h == obj4) {
                    m507h = new C3010F(29, interfaceC5122Z);
                    c5155q5.m8525i0(m507h);
                }
                c5155q5.m8536q(false);
                InterfaceC7738q m10275d = AbstractC6100a.m10275d(interfaceC7738q, (InterfaceC5042c) m507h);
                c5155q5.m8506Y(-1633490746);
                C4556c0 c4556c0 = (C4556c0) obj5;
                boolean m8524i = c5155q5.m8524i(c4556c0);
                Object m8497O = c5155q5.m8497O();
                if (m8524i || m8497O == obj4) {
                    m8497O = new C0163k(c4556c0, 21, interfaceC5122Z);
                    c5155q5.m8525i0(m8497O);
                }
                c5155q5.m8536q(false);
                InterfaceC7738q m10252a = AbstractC6092a.m10252a(m10275d, (InterfaceC5042c) m8497O);
                c5155q5.m8536q(false);
                break;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$Card");
                if ((intValue5 & 17) != 16 || !c5155q6.m8487E()) {
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(c7735n, 16);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q6, 0);
                    int i10 = c5155q6.f20740P;
                    InterfaceC5142j0 m8533n = c5155q6.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q6, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q6.m8513c0();
                    if (c5155q6.f20739O) {
                        c5155q6.m8532m(c1388j);
                    } else {
                        c5155q6.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q6, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q6, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q6, i10, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q6, m13360c);
                    C1285n c1285n = (C1285n) obj5;
                    AbstractC4237E3.m7395b(c1285n.f4404a, null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q6, 196608, 0, 131038);
                    AbstractC4237E3.m7395b(c1285n.f4405b + ":" + c1285n.f4406c, null, ((C4370i0) c5155q6.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q6.m8530l(AbstractC4277M3.f16205a)).f16151l, c5155q6, 0, 0, 65530);
                    c5155q6.m8536q(true);
                    break;
                } else {
                    c5155q6.m8500S();
                    break;
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) != 16 || !c5155q7.m8487E()) {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q7);
                    AbstractC4365h0.m7478c(false, (InterfaceC5040a) ((C6062z) obj5).f24122o, AbstractC6000o.f23814g, AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.m3266b(8), 0.0f, c5155q7, 6, 4), false, AbstractC6000o.f23815h, null, null, m6858c.m6863e(AbstractC4219B0.m7373b(c5155q7)), null, null, c5155q7, 196998, 3792);
                    break;
                } else {
                    c5155q7.m8500S();
                    break;
                }
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue7 & 17) != 16 || !c5155q8.m8487E()) {
                    Boolean bool = (Boolean) obj5;
                    AbstractC4239F0.m7398b(bool.booleanValue() ? AbstractC1965l.m4100B() : AbstractC3487a.m6311P(), null, AbstractC6079e.m10221l(c7735n, 18), 0L, c5155q8, 432, 8);
                    AbstractC4759u.m7893n(c5155q8, AbstractC6079e.m10225p(c7735n, 6));
                    AbstractC4237E3.m7395b(bool.booleanValue() ? "Carousel" : "Expand", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q8, 0, 0, 131070);
                    break;
                } else {
                    c5155q8.m8500S();
                    break;
                }
            case 8:
                C2804E c2804e = (C2804E) obj;
                C5155q c5155q9 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                if ((intValue8 & 6) == 0) {
                    intValue8 |= c5155q9.m8520g(c2804e) ? 4 : 2;
                }
                if ((intValue8 & 19) != 18 || !c5155q9.m8487E()) {
                    C10532h c10532h = c2804e != null ? (C10532h) ((C7368u) obj5).get(c2804e) : null;
                    Object obj6 = c2804e != null ? c2804e.f9903a : null;
                    if (c10532h == null) {
                        if (obj6 == null) {
                            c5155q9.m8506Y(229931632);
                            AbstractC0254s.m583a(AbstractC6079e.f24408c, c5155q9, 6);
                            c5155q9.m8536q(false);
                            break;
                        } else {
                            c5155q9.m8506Y(229914286);
                            FillElement fillElement = AbstractC6079e.f24408c;
                            c5155q9.m8506Y(5004770);
                            boolean m8520g = c5155q9.m8520g(obj6);
                            Object m8497O2 = c5155q9.m8497O();
                            if (m8520g || m8497O2 == obj4) {
                                m8497O2 = new C5370l1(3, obj6);
                                c5155q9.m8525i0(m8497O2);
                            }
                            c5155q9.m8536q(false);
                            AbstractC0254s.m583a(AbstractC6092a.m10252a(fillElement, (InterfaceC5042c) m8497O2), c5155q9, 0);
                            c5155q9.m8536q(false);
                            break;
                        }
                    } else {
                        c5155q9.m8506Y(-1462984153);
                        C1001N c1001n = C1029i.f3679a;
                        FillElement fillElement2 = AbstractC6079e.f24408c;
                        C7730i c7730i = C7723b.f31603q;
                        boolean m8520g2 = c5155q9.m8520g(c10532h);
                        Object m8497O3 = c5155q9.m8497O();
                        if (m8520g2 || m8497O3 == obj4) {
                            m8497O3 = AbstractC10108l.m16104G(c10532h, 1);
                            c5155q9.m8525i0(m8497O3);
                        }
                        AbstractC10108l.m16106I((C11204a) m8497O3, null, fillElement2, c7730i, c1001n, 1.0f, null, c5155q9, 25008, 0);
                        c5155q9.m8536q(false);
                        break;
                    }
                } else {
                    c5155q9.m8500S();
                    break;
                }
                break;
            case 9:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue9 & 17) != 16 || !c5155q10.m8487E()) {
                    C7012q c7012q = (C7012q) obj5;
                    AbstractC4237E3.m7395b(c7012q.f28254c ? c7012q.f28252a : AbstractC5147m.m8448s(new StringBuilder(), c7012q.f28253b, "?"), null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q10.m8530l(AbstractC4277M3.f16205a)).f16151l, c5155q10, 196608, 3120, 55262);
                    break;
                } else {
                    c5155q10.m8500S();
                    break;
                }
                break;
            case 10:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue10 & 17) != 16 || !c5155q11.m8487E()) {
                    EnumC2947w enumC2947w = (EnumC2947w) obj5;
                    boolean booleanValue = ((Boolean) AbstractC5157r.m8606z((InterfaceC9524k0) AbstractC1125G.m2222a0(enumC2947w, C2880c2.f10300p0), c5155q11).getValue()).booleanValue();
                    c5155q11.m8506Y(5004770);
                    boolean m8516e = c5155q11.m8516e(enumC2947w.ordinal());
                    Object m8497O4 = c5155q11.m8497O();
                    if (m8516e || m8497O4 == obj4) {
                        m8497O4 = new C5370l1(10, enumC2947w);
                        c5155q11.m8525i0(m8497O4);
                    }
                    c5155q11.m8536q(false);
                    AbstractC4554b0.m7599e(enumC2947w.f10652m, booleanValue, (InterfaceC5042c) m8497O4, null, enumC2947w.f10653n, false, c5155q11, 0, 40);
                    break;
                } else {
                    c5155q11.m8500S();
                    break;
                }
            case 11:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$stickyHeader");
                if ((intValue11 & 17) != 16 || !c5155q12.m8487E()) {
                    boolean booleanValue2 = ((Boolean) c5155q12.m8530l(AbstractC3853Z.f14014a)).booleanValue();
                    WeakHashMap weakHashMap = C0194G0.f664w;
                    float mo566c = AbstractC5779a.m9591i(C0222c.m557f(c5155q12).f670f, c5155q12).mo566c();
                    if (booleanValue2) {
                        mo566c = ((InterfaceC0251q0) obj5).mo566c();
                    }
                    final InterfaceC5113U0 m18590a = AbstractC11371g.m18590a(mo566c, AbstractC11365d.m18587r(220, 0, null, 6), "previewClearance", c5155q12, 432, 8);
                    c5155q12.m8506Y(1849434622);
                    Object m8497O5 = c5155q12.m8497O();
                    if (m8497O5 == obj4) {
                        m8497O5 = AbstractC5157r.m8561P(Float.MAX_VALUE);
                        c5155q12.m8525i0(m8497O5);
                    }
                    final C5128c0 c5128c0 = (C5128c0) m8497O5;
                    Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q12, false);
                    if (m507h2 == obj4) {
                        m507h2 = AbstractC5157r.m8561P(0.0f);
                        c5155q12.m8525i0(m507h2);
                    }
                    final C5128c0 c5128c02 = (C5128c0) m507h2;
                    c5155q12.m8536q(false);
                    final long j8 = ((C4370i0) c5155q12.m8530l(AbstractC4380k0.f16860a)).f16781n;
                    final C7495a c7495a = (C7495a) c5155q12.m8530l(AbstractC7501g.f30946a);
                    final View rootView = ((View) c5155q12.m8530l(AndroidCompositionLocals_androidKt.f24552f)).getRootView();
                    InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                    c5155q12.m8506Y(-1633490746);
                    Object m8497O6 = c5155q12.m8497O();
                    if (m8497O6 == obj4) {
                        m8497O6 = new C3763C0(c5128c0, c5128c02, i8);
                        c5155q12.m8525i0(m8497O6);
                    }
                    c5155q12.m8536q(false);
                    InterfaceC7738q m10275d2 = AbstractC6100a.m10275d(m10214e, (InterfaceC5042c) m8497O6);
                    c5155q12.m8506Y(-1633490746);
                    boolean m8520g3 = c5155q12.m8520g(m18590a);
                    Object m8497O7 = c5155q12.m8497O();
                    if (m8520g3 || m8497O7 == obj4) {
                        m8497O7 = new C6554s(m18590a, 9, c5128c0);
                        c5155q12.m8525i0(m8497O7);
                    }
                    c5155q12.m8536q(false);
                    InterfaceC7738q m10266a = AbstractC6096a.m10266a(m10275d2, (InterfaceC5042c) m8497O7);
                    c5155q12.m8506Y(-1224400529);
                    boolean m8520g4 = c5155q12.m8520g(m18590a) | c5155q12.m8520g(c7495a) | c5155q12.m8518f(j8) | c5155q12.m8524i(rootView);
                    Object m8497O8 = c5155q12.m8497O();
                    if (m8520g4 || m8497O8 == obj4) {
                        m8497O8 = new InterfaceC5042c() { // from class: f5.t0
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj7) {
                                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj7;
                                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                                float mo627y = interfaceC10742d.mo627y(((C6450e) m18590a.getValue()).f25985m);
                                C5128c0 c5128c03 = c5128c0;
                                float m8386f = mo627y - c5128c03.m8386f();
                                if (m8386f < 0.0f) {
                                    m8386f = 0.0f;
                                }
                                long m16042I = AbstractC10102f.m16042I(c5128c02.m8386f(), c5128c03.m8386f() + m8386f);
                                View view = rootView;
                                long m6332g = AbstractC3487a.m6332g(view.getWidth(), view.getHeight());
                                long m16042I2 = AbstractC10102f.m16042I(0.0f, -m8386f);
                                long m16043J = AbstractC10102f.m16043J(C10336f.m16555e(interfaceC10742d.mo2902c()), C10336f.m16552b(interfaceC10742d.mo2902c()) + m8386f);
                                C5115V0 c5115v0 = AbstractC7501g.f30946a;
                                AbstractC10303E.m16458l(interfaceC10742d, j8, m16042I2, m16043J, 0.0f, null, 0, 120);
                                C7495a c7495a2 = C7495a.this;
                                if (c7495a2 != null) {
                                    float m16533f = C10333c.m16533f(m16042I2);
                                    float m16534g = C10333c.m16534g(m16042I2);
                                    float m16555e = C10336f.m16555e(m16043J) + C10333c.m16533f(m16042I2);
                                    float m16552b = C10336f.m16552b(m16043J) + C10333c.m16534g(m16042I2);
                                    C6491A mo2890C = interfaceC10742d.mo2890C();
                                    long m11270B = mo2890C.m11270B();
                                    mo2890C.m11306w().mo17011m();
                                    try {
                                        ((C0307x) mo2890C.f26214n).m739r(m16533f, m16534g, m16555e, m16552b, 1);
                                        AbstractC7501g.m13017f(interfaceC10742d, c7495a2, m16042I, m6332g);
                                    } finally {
                                        AbstractC10303E.m16438B(mo2890C, m11270B);
                                    }
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q12.m8525i0(m8497O8);
                    }
                    c5155q12.m8536q(false);
                    InterfaceC7738q m10252a2 = AbstractC6092a.m10252a(m10266a, (InterfaceC5042c) m8497O8);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i11 = c5155q12.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q12.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q12, m10252a2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q12.m8513c0();
                    if (c5155q12.f20739O) {
                        c5155q12.m8532m(c1388j2);
                    } else {
                        c5155q12.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q12, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q12, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q12.f20739O || !AbstractC5444k.m9023c(c5155q12.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q12, i11, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q12, m13360c2);
                    AbstractC6437i.m11044t(null, c5155q12, 0);
                    c5155q12.m8536q(true);
                    break;
                } else {
                    c5155q12.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue12 & 17) != 16 || !c5155q13.m8487E()) {
                    c5155q13.m8506Y(5004770);
                    Context context = (Context) obj5;
                    boolean m8524i2 = c5155q13.m8524i(context);
                    Object m8497O9 = c5155q13.m8497O();
                    if (m8524i2 || m8497O9 == obj4) {
                        m8497O9 = new C7312x0(context, i8);
                        c5155q13.m8525i0(m8497O9);
                    }
                    c5155q13.m8536q(false);
                    AbstractC4554b0.m7596b("Original project", null, "Frog Anime is an independent copy of Anilili", null, (InterfaceC5040a) m8497O9, false, false, false, false, null, null, AbstractC7293r.f29899l, c5155q13, 390, 384, 4074);
                    break;
                } else {
                    c5155q13.m8500S();
                    break;
                }
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                InterfaceC7738q interfaceC7738q2 = (InterfaceC7738q) obj;
                C5155q c5155q14 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC7738q2, "$this$composed");
                c5155q14.m8506Y(1807508534);
                if (!AbstractC7598c.m13195b()) {
                    c5155q14.m8536q(false);
                    break;
                } else {
                    c5155q14.m8506Y(5004770);
                    final EnumC7597b enumC7597b = (EnumC7597b) obj5;
                    boolean m8516e2 = c5155q14.m8516e(enumC7597b.ordinal());
                    Object m8497O10 = c5155q14.m8497O();
                    if (m8516e2 || m8497O10 == obj4) {
                        m8497O10 = new InterfaceC5042c() { // from class: h5.s
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj7) {
                                switch (i9) {
                                    case 0:
                                        AbstractC5444k.m9028h((C5089I) obj7, "$this$DisposableEffect");
                                        return new C1883t(7, enumC7597b);
                                    default:
                                        InterfaceC1041r interfaceC1041r = (InterfaceC1041r) obj7;
                                        AbstractC5444k.m9028h(interfaceC1041r, "it");
                                        AbstractC7598c.f31366c.put(enumC7597b, AbstractC1022e0.m2127e(interfaceC1041r));
                                        return C0900B.f3255a;
                                }
                            }
                        };
                        c5155q14.m8525i0(m8497O10);
                    }
                    c5155q14.m8536q(false);
                    AbstractC5157r.m8576c(enumC7597b, (InterfaceC5042c) m8497O10, c5155q14);
                    c5155q14.m8506Y(5004770);
                    boolean m8516e3 = c5155q14.m8516e(enumC7597b.ordinal());
                    Object m8497O11 = c5155q14.m8497O();
                    if (m8516e3 || m8497O11 == obj4) {
                        m8497O11 = new InterfaceC5042c() { // from class: h5.s
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj7) {
                                switch (i8) {
                                    case 0:
                                        AbstractC5444k.m9028h((C5089I) obj7, "$this$DisposableEffect");
                                        return new C1883t(7, enumC7597b);
                                    default:
                                        InterfaceC1041r interfaceC1041r = (InterfaceC1041r) obj7;
                                        AbstractC5444k.m9028h(interfaceC1041r, "it");
                                        AbstractC7598c.f31366c.put(enumC7597b, AbstractC1022e0.m2127e(interfaceC1041r));
                                        return C0900B.f3255a;
                                }
                            }
                        };
                        c5155q14.m8525i0(m8497O11);
                    }
                    c5155q14.m8536q(false);
                    InterfaceC7738q m10275d3 = AbstractC6100a.m10275d(interfaceC7738q2, (InterfaceC5042c) m8497O11);
                    c5155q14.m8536q(false);
                    break;
                }
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue13 & 17) != 16 || !c5155q15.m8487E()) {
                    AbstractC4237E3.m7395b(((C7851F6) obj5).f32287y ? "Retrying Miruro…" : "Retry Miruro servers", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q15, 0, 0, 131070);
                    break;
                } else {
                    c5155q15.m8500S();
                    break;
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue14 & 17) != 16 || !c5155q16.m8487E()) {
                    AbstractC4237E3.m7395b(((Category) obj5) == Category.DUB ? "Dubbed audio" : "Original audio", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q16, 0, 0, 131070);
                    break;
                } else {
                    c5155q16.m8500S();
                    break;
                }
            case 16:
                C5155q c5155q17 = (C5155q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue15 & 17) != 16 || !c5155q17.m8487E()) {
                    c5155q17.m8506Y(5004770);
                    EnumC2941u enumC2941u = (EnumC2941u) obj5;
                    boolean m8516e4 = c5155q17.m8516e(enumC2941u.ordinal());
                    Object m8497O12 = c5155q17.m8497O();
                    if (m8516e4 || m8497O12 == obj4) {
                        m8497O12 = new C9937m3(i8, enumC2941u);
                        c5155q17.m8525i0(m8497O12);
                    }
                    c5155q17.m8536q(false);
                    AbstractC9778V1.m15943e((EnumC2941u) obj5, (InterfaceC5040a) m8497O12, null, c5155q17, 0, 4);
                    break;
                } else {
                    c5155q17.m8500S();
                    break;
                }
            case 17:
                C5155q c5155q18 = (C5155q) obj2;
                int intValue16 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue16 & 17) != 16 || !c5155q18.m8487E()) {
                    AbstractC9778V1.m15956r("More " + ((C9132P2) obj5).f38353d, null, null, c5155q18, 0, 14);
                    break;
                } else {
                    c5155q18.m8500S();
                    break;
                }
            case 18:
                C5155q c5155q19 = (C5155q) obj2;
                int intValue17 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue17 & 17) != 16 || !c5155q19.m8487E()) {
                    AbstractC9778V1.m15956r(AbstractC0203L.m513n("Season ", ((C5130d0) obj5).m8389f(), " Episodes"), null, null, c5155q19, 0, 14);
                    break;
                } else {
                    c5155q19.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q20 = (C5155q) obj2;
                int intValue18 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue18 & 17) != 16 || !c5155q20.m8487E()) {
                    AbstractC4237E3.m7395b("Disconnect " + ((C9167T2) obj5).f38557d, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q20, 0, 0, 131070);
                    break;
                } else {
                    c5155q20.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
