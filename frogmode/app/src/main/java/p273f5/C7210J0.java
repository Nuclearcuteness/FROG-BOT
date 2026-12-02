package p273f5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.ArrayList;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p121O0.C3220h;
import p129P.AbstractC3487a;
import p137Q0.C3617M;
import p159S4.C4155i0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5394r1;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9388q4;
import p320k5.C9424u4;
import p320k5.EnumC9062H4;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.C9646G3;
import p329l5.C9714O;
import p329l5.C9785W;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;

/* renamed from: f5.J0 */
/* loaded from: classes3.dex */
public final class C7210J0 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f29031n;

    /* renamed from: o */
    public final /* synthetic */ int f29032o;

    /* renamed from: p */
    public final /* synthetic */ Object f29033p;

    /* renamed from: q */
    public final /* synthetic */ Object f29034q;

    /* renamed from: r */
    public final /* synthetic */ Object f29035r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7210J0(List list, int i8, Object obj, Object obj2, int i9) {
        super(4);
        this.f29031n = i9;
        this.f29033p = list;
        this.f29032o = i8;
        this.f29034q = obj;
        this.f29035r = obj2;
    }

    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f29031n) {
            case 0:
                C0404d c0404d = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                int i8 = (intValue2 & 6) == 0 ? (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2 : intValue2;
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    List<C7301t1> list = (List) ((ArrayList) this.f29033p).get(intValue);
                    c5155q.m8506Y(576099336);
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 5, 1);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31608v, c5155q, 6);
                    int i9 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10199j);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    C0269z0 c0269z0 = C0269z0.f889a;
                    c5155q.m8506Y(731007910);
                    for (C7301t1 c7301t1 : list) {
                        String str = c7301t1.f29986a;
                        InterfaceC7738q mo536a = c0269z0.mo536a(c7735n, 1.0f, true);
                        c5155q.m8506Y(-1746271574);
                        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f29034q;
                        boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                        InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f29035r;
                        boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(c7301t1);
                        Object m8497O = c5155q.m8497O();
                        if (m8520g2 || m8497O == C5145l.f20694a) {
                            m8497O = new C5394r1(c7301t1, interfaceC5122Z, interfaceC5122Z2, 2);
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        AbstractC7277l1.m12538A(c7301t1, (InterfaceC5040a) m8497O, mo536a, false, c5155q, 0, 0);
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(731020145);
                    int size = this.f29032o - list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n, 1.0f, true));
                    }
                    AbstractC5147m.m8422A(c5155q, false, true, false);
                }
                return C0900B.f3255a;
            case 1:
                Object obj5 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                int i11 = (intValue4 & 6) == 0 ? (c5155q2.m8520g(obj5) ? 4 : 2) | intValue4 : intValue4;
                if ((intValue4 & 48) == 0) {
                    i11 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i11 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    int intValue5 = ((Number) ((List) this.f29033p).get(intValue3)).intValue();
                    c5155q2.m8506Y(-1823250505);
                    C7735n c7735n2 = C7735n.f31624m;
                    float f8 = 20;
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n2, 1.0f), f8, 5);
                    float f9 = 9;
                    C9180U6 c9180u6 = (C9180U6) this.f29034q;
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC9778V1.m15964z(m10198i, c9180u6, f9, c9180u6.f38627h, c9180u6.f38629j, false, false, 224), AbstractC9778V1.m15937A(f9));
                    c5155q2.m8506Y(-1746271574);
                    C9181U7 c9181u7 = (C9181U7) this.f29035r;
                    boolean m8520g3 = c5155q2.m8520g(c9181u7);
                    int i12 = this.f29032o;
                    boolean m8516e = m8520g3 | c5155q2.m8516e(i12) | c5155q2.m8516e(intValue5);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8516e || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C9785W(c9181u7, i12, intValue5);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m16047N, false, null, null, (InterfaceC5040a) m8497O2, 7), 16, 15);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
                    int i13 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i2);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(interfaceC5040a);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                    String str2 = "Episode " + intValue5;
                    C3617M c3617m = AbstractC9820Z7.f41707f;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    AbstractC4237E3.m7395b(str2, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q2, 0, 1572864, 65528);
                    AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), null, AbstractC6079e.m10221l(c7735n2, f8), c9180u6.f38620a, c5155q2, 432, 0);
                    c5155q2.m8536q(true);
                    c5155q2.m8536q(false);
                }
                return C0900B.f3255a;
            case 2:
                Object obj6 = (C0404d) obj;
                int intValue6 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue7 = ((Number) obj4).intValue();
                int i14 = (intValue7 & 6) == 0 ? (c5155q3.m8520g(obj6) ? 4 : 2) | intValue7 : intValue7;
                if ((intValue7 & 48) == 0) {
                    i14 |= c5155q3.m8516e(intValue6) ? 32 : 16;
                }
                if ((i14 & 147) == 146 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C9388q4 c9388q4 = (C9388q4) this.f29033p.get(intValue6);
                    c5155q3.m8506Y(-1693646341);
                    String str3 = c9388q4.f39622b;
                    if (AbstractC7049p.m12354c1(str3)) {
                        str3 = "♪";
                    }
                    C3617M c3617m2 = AbstractC9820Z7.f41706e;
                    int i15 = this.f29032o;
                    C9180U6 c9180u62 = (C9180U6) this.f29034q;
                    long j8 = intValue6 == i15 ? c9180u62.f38620a : c9180u62.f38631l;
                    InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
                    c5155q3.m8506Y(-1633490746);
                    Object obj7 = (InterfaceC5042c) this.f29035r;
                    boolean m8520g4 = c5155q3.m8520g(obj7) | c5155q3.m8520g(c9388q4);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8520g4 || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C4155i0(obj7, 15, c9388q4);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4237E3.m7395b(str3, AbstractC6075a.m10199j(AbstractC6065a.m10179e(m10214e, false, null, null, (InterfaceC5040a) m8497O3, 7), 0.0f, 8, 1), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q3, 0, 1572864, 65528);
                    c5155q3.m8536q(false);
                }
                return C0900B.f3255a;
            case 3:
                C0404d c0404d2 = (C0404d) obj;
                int intValue8 = ((Number) obj2).intValue();
                C5155q c5155q4 = (C5155q) obj3;
                int intValue9 = ((Number) obj4).intValue();
                int i16 = (intValue9 & 6) == 0 ? (c5155q4.m8520g(c0404d2) ? 4 : 2) | intValue9 : intValue9;
                if ((intValue9 & 48) == 0) {
                    i16 |= c5155q4.m8516e(intValue8) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C9424u4 c9424u4 = (C9424u4) ((List) this.f29033p).get(intValue8);
                    c5155q4.m8506Y(-1523261772);
                    String str4 = c9424u4.f39791a;
                    boolean z8 = true;
                    boolean z9 = intValue8 == this.f29032o;
                    c5155q4.m8506Y(-1746271574);
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f29034q;
                    boolean m8520g5 = c5155q4.m8520g(interfaceC5122Z3);
                    C5130d0 c5130d0 = (C5130d0) this.f29035r;
                    boolean m8520g6 = m8520g5 | c5155q4.m8520g(c5130d0);
                    if ((((i16 & 112) ^ 48) <= 32 || !c5155q4.m8516e(intValue8)) && (i16 & 48) != 32) {
                        z8 = false;
                    }
                    boolean z10 = m8520g6 | z8;
                    Object m8497O4 = c5155q4.m8497O();
                    if (z10 || m8497O4 == C5145l.f20694a) {
                        m8497O4 = new C9646G3(interfaceC5122Z3, intValue8, c5130d0, 1);
                        c5155q4.m8525i0(m8497O4);
                    }
                    c5155q4.m8536q(false);
                    AbstractC9778V1.m15941c(str4, z9, (InterfaceC5040a) m8497O4, null, 0, c5155q4, 0, 24);
                    c5155q4.m8536q(false);
                }
                return C0900B.f3255a;
            default:
                C0404d c0404d3 = (C0404d) obj;
                int intValue10 = ((Number) obj2).intValue();
                C5155q c5155q5 = (C5155q) obj3;
                int intValue11 = ((Number) obj4).intValue();
                int i17 = 2;
                int i18 = 4;
                int i19 = (intValue11 & 6) == 0 ? (c5155q5.m8520g(c0404d3) ? 4 : 2) | intValue11 : intValue11;
                if ((intValue11 & 48) == 0) {
                    i19 |= c5155q5.m8516e(intValue10) ? 32 : 16;
                }
                if ((i19 & 147) == 146 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    List<C9132P2> list2 = (List) ((ArrayList) this.f29033p).get(intValue10);
                    c5155q5.m8506Y(1277190513);
                    C7735n c7735n3 = C7735n.f31624m;
                    float f10 = 1.0f;
                    InterfaceC7738q m10199j2 = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n3, 1.0f), 18, 0.0f, 2);
                    int i20 = 6;
                    C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.m577h(12), C7723b.f31608v, c5155q5, 6);
                    int i21 = c5155q5.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q5.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q5, m10199j2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q5.m8513c0();
                    if (c5155q5.f20739O) {
                        c5155q5.m8532m(c1388j2);
                    } else {
                        c5155q5.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m589b3);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i21))) {
                        AbstractC10303E.m16437A(i21, c5155q5, i21, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c3);
                    C0269z0 c0269z02 = C0269z0.f889a;
                    c5155q5.m8506Y(1985892107);
                    for (C9132P2 c9132p2 : list2) {
                        InterfaceC7738q m15938B = AbstractC9778V1.m15938B(i20, i17, c5155q5, c0269z02.mo536a(c7735n3, f10, true));
                        C3220h m412x = AbstractC0165m.m412x(0, -1633490746, c5155q5);
                        C9181U7 c9181u72 = (C9181U7) this.f29034q;
                        boolean m8520g7 = c5155q5.m8520g(c9181u72) | c5155q5.m8520g(c9132p2);
                        Object m8497O5 = c5155q5.m8497O();
                        if (m8520g7 || m8497O5 == C5145l.f20694a) {
                            m8497O5 = new C9714O(c9132p2, c9181u72, 6);
                            c5155q5.m8525i0(m8497O5);
                        }
                        c5155q5.m8536q(false);
                        InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10179e(m15938B, false, null, m412x, (InterfaceC5040a) m8497O5, 3), 3);
                        C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(i18), C7723b.f31611y, c5155q5, i20);
                        int i22 = c5155q5.f20740P;
                        InterfaceC5142j0 m8533n4 = c5155q5.m8533n();
                        InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q5, m10197h);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j3 = C1390k.f4891b;
                        c5155q5.m8513c0();
                        if (c5155q5.f20739O) {
                            c5155q5.m8532m(c1388j3);
                        } else {
                            c5155q5.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m591a);
                        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n4);
                        C1386i c1386i4 = C1390k.f4896g;
                        if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i22))) {
                            AbstractC10303E.m16437A(i22, c5155q5, i22, c1386i4);
                        }
                        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c4);
                        AbstractC6569A.m11648a(c9132p2.f38361l, EnumC9062H4.f37943x, AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n3, f10), f10), c9132p2, c5155q5, 432, 0);
                        C5155q c5155q6 = c5155q5;
                        C3617M c3617m3 = AbstractC9820Z7.f41707f;
                        C9180U6 c9180u63 = (C9180U6) this.f29035r;
                        C0269z0 c0269z03 = c0269z02;
                        List list3 = list2;
                        C7735n c7735n4 = c7735n3;
                        AbstractC4237E3.m7395b(c9132p2.f38352c, null, c9180u63.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, c3617m3, c5155q6, 0, 1575984, 55290);
                        c5155q5 = c5155q6;
                        c5155q5.m8506Y(1329819471);
                        int i23 = c9132p2.f38355f;
                        if (i23 > 0) {
                            AbstractC4237E3.m7395b(String.valueOf(i23), null, c9180u63.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q5, 0, 1572864, 65530);
                            c5155q5 = c5155q5;
                        }
                        c5155q5.m8536q(false);
                        c5155q5.m8536q(true);
                        list2 = list3;
                        c7735n3 = c7735n4;
                        c0269z02 = c0269z03;
                        i17 = 2;
                        i18 = 4;
                        f10 = 1.0f;
                        i20 = 6;
                    }
                    C7735n c7735n5 = c7735n3;
                    C0269z0 c0269z04 = c0269z02;
                    c5155q5.m8536q(false);
                    c5155q5.m8506Y(1985914608);
                    int size2 = this.f29032o - list2.size();
                    int i24 = 0;
                    while (i24 < size2) {
                        C7735n c7735n6 = c7735n5;
                        C0269z0 c0269z05 = c0269z04;
                        AbstractC4759u.m7893n(c5155q5, c0269z05.mo536a(c7735n6, 1.0f, true));
                        i24++;
                        c7735n5 = c7735n6;
                        c0269z04 = c0269z05;
                    }
                    AbstractC5147m.m8422A(c5155q5, false, true, false);
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7210J0(List list, C9180U6 c9180u6, C9181U7 c9181u7, int i8) {
        super(4);
        this.f29031n = 1;
        this.f29033p = list;
        this.f29034q = c9180u6;
        this.f29035r = c9181u7;
        this.f29032o = i8;
    }
}
