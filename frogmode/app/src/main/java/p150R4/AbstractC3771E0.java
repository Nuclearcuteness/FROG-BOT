package p150R4;

import android.graphics.Typeface;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6078d;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.p231ui.layout.AbstractC6101b;
import java.util.List;
import p002A1.C0027a;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p009B0.AbstractC0276G;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p070I0.AbstractC1652w0;
import p078J.C1799C0;
import p100L4.C2880c2;
import p100L4.C2917m;
import p100L4.EnumC2901i;
import p100L4.EnumC2905j;
import p100L4.EnumC2909k;
import p100L4.EnumC2913l;
import p100L4.EnumC2920n;
import p109M4.C3010F;
import p109M4.C3019O;
import p119N6.C3208b;
import p133P4.C3510a;
import p133P4.C3518i;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4582z;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p180V0.C4874w;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5179E;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p244c1.C6457l;
import p244c1.C6460o;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10505M;
import p359p0.C10519a0;
import p359p0.C10548x;
import p377r0.C10746h;

/* renamed from: R4.E0 */
/* loaded from: classes3.dex */
public abstract class AbstractC3771E0 {

    /* renamed from: a */
    public static final float f13655a = 340;

    /* renamed from: a */
    public static final void m6978a(InterfaceC5040a interfaceC5040a, String str, C5155q c5155q, int i8, int i9) {
        int i10;
        String str2;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(1642441806);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            str2 = str;
        } else {
            str2 = i11 != 0 ? null : str;
            int i12 = 0;
            AbstractC4582z.m7608g(interfaceC5040a, null, false, AbstractC6929b.m12224b(650578716, new C3958u0(interfaceC5040a, i12, AbstractC5157r.m8606z(C2880c2.f10350z0, c5155q)), c5155q), AbstractC6929b.m12224b(377945391, new C3963v0(i12, interfaceC5040a), c5155q), null, AbstractC6929b.m12224b(-166927183, new C3968w0(str2, 0), c5155q), c5155q, (i10 & 14) | 1600512, 38);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3938q0(interfaceC5040a, str2, i8, i9);
        }
    }

    /* renamed from: b */
    public static final void m6979b(C7735n c7735n, String str, boolean z8, C5155q c5155q, int i8) {
        C2880c2 c2880c2;
        C2880c2 c2880c22;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5040a interfaceC5040a;
        boolean z9;
        C2880c2 c2880c23;
        C2880c2 c2880c24;
        C7735n c7735n2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-802922828);
        int i9 = i8 | 6 | (c5155q2.m8520g(str) ? 32 : 16);
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            C2880c2 c2880c25 = C2880c2.f10210a;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10350z0, c5155q2);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            c5155q2.m8506Y(-303928727);
            if (z8) {
                m6981d(0, 2, (C2917m) m8606z.getValue(), c5155q2, null);
            }
            c5155q2.m8536q(false);
            C3208b c3208b = EnumC2913l.f10509s;
            EnumC2913l enumC2913l = ((C2917m) m8606z.getValue()).f10537i;
            C3983z0 c3983z0 = C3983z0.f14663t;
            c5155q2.m8506Y(5004770);
            boolean m8524i = c5155q2.m8524i(c2880c25);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i || m8497O == c5112u) {
                c2880c2 = c2880c25;
                m8497O = new C1799C0(1, c2880c2, C2880c2.class, "setCaptionPosition", "setCaptionPosition(Lcom/anilili/data/settings/CaptionPosition;)V", 0, 13);
                c5155q2.m8525i0(m8497O);
            } else {
                c2880c2 = c2880c25;
            }
            c5155q2.m8536q(false);
            C2880c2 c2880c26 = c2880c2;
            m6980c("Position", c3208b, enumC2913l, c3983z0, (InterfaceC5042c) ((AbstractC5442i) m8497O), true, c5155q2, 196614, 0);
            String str2 = ((C2917m) m8606z.getValue()).f10537i == EnumC2913l.f10507q ? "Top margin" : "Bottom margin";
            List list = C2917m.f10527o;
            Integer valueOf = Integer.valueOf(((C2917m) m8606z.getValue()).f10535g);
            c5155q2.m8506Y(1849434622);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3518i(15);
                c5155q2.m8525i0(m8497O2);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O2;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(5004770);
            boolean m8524i2 = c5155q2.m8524i(c2880c26);
            Object m8497O3 = c5155q2.m8497O();
            if (m8524i2 || m8497O3 == c5112u) {
                c2880c22 = c2880c26;
                m8497O3 = new C1799C0(1, c2880c22, C2880c2.class, "setCaptionEdgeMargin", "setCaptionEdgeMargin(I)V", 0, 19);
                c5155q2.m8525i0(m8497O3);
            } else {
                c2880c22 = c2880c26;
            }
            c5155q2.m8536q(false);
            m6980c(str2, list, valueOf, interfaceC5042c, (InterfaceC5042c) ((AbstractC5442i) m8497O3), false, c5155q2, 3072, 32);
            int i11 = ((C2917m) m8606z.getValue()).f10535g;
            String m511l = i11 >= 100 ? "Off" : AbstractC0203L.m511l(i11, "%");
            c5155q2.m8506Y(5004770);
            boolean m8520g = c5155q2.m8520g(m8606z);
            Object m8497O4 = c5155q2.m8497O();
            if (m8520g || m8497O4 == c5112u) {
                m8497O4 = new C3019O(20, m8606z);
                c5155q2.m8525i0(m8497O4);
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O4;
            boolean m16445I = AbstractC10303E.m16445I(c5155q2, false, 5004770, m8606z);
            Object m8497O5 = c5155q2.m8497O();
            if (m16445I || m8497O5 == c5112u) {
                m8497O5 = new C3019O(15, m8606z);
                c5155q2.m8525i0(m8497O5);
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O5;
            c5155q2.m8536q(false);
            if (((C2917m) m8606z.getValue()).f10535g > 0) {
                interfaceC5122Z = m8606z;
                interfaceC5040a = interfaceC5040a3;
                z9 = true;
            } else {
                interfaceC5122Z = m8606z;
                interfaceC5040a = interfaceC5040a3;
                z9 = false;
            }
            InterfaceC5122Z interfaceC5122Z2 = interfaceC5122Z;
            C2880c2 c2880c27 = c2880c22;
            boolean z10 = false;
            AbstractC4537L.m7589g("Fine tune margin", m511l, interfaceC5040a2, interfaceC5040a, null, "−5%", "+5%", z9, ((C2917m) interfaceC5122Z.getValue()).f10535g < 100, c5155q, 6, 16);
            List list2 = C2917m.f10528p;
            Integer valueOf2 = Integer.valueOf(((C2917m) interfaceC5122Z2.getValue()).f10536h);
            c5155q.m8506Y(1849434622);
            Object m8497O6 = c5155q.m8497O();
            if (m8497O6 == c5112u) {
                m8497O6 = new C3518i(12);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O6;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i3 = c5155q.m8524i(c2880c27);
            Object m8497O7 = c5155q.m8497O();
            if (m8524i3 || m8497O7 == c5112u) {
                c2880c23 = c2880c27;
                m8497O7 = new C1799C0(1, c2880c23, C2880c2.class, "setCaptionHorizontalAnchor", "setCaptionHorizontalAnchor(I)V", 0, 20);
                c5155q.m8525i0(m8497O7);
            } else {
                c2880c23 = c2880c27;
            }
            c5155q.m8536q(false);
            m6980c("Across the picture", list2, valueOf2, interfaceC5042c2, (InterfaceC5042c) ((AbstractC5442i) m8497O7), false, c5155q, 3078, 32);
            String str3 = ((C2917m) interfaceC5122Z2.getValue()).f10536h + "%";
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(interfaceC5122Z2);
            Object m8497O8 = c5155q.m8497O();
            if (m8520g2 || m8497O8 == c5112u) {
                m8497O8 = new C3019O(16, interfaceC5122Z2);
                c5155q.m8525i0(m8497O8);
            }
            InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O8;
            boolean m16445I2 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z2);
            Object m8497O9 = c5155q.m8497O();
            if (m16445I2 || m8497O9 == c5112u) {
                m8497O9 = new C3019O(17, interfaceC5122Z2);
                c5155q.m8525i0(m8497O9);
            }
            InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O9;
            c5155q.m8536q(false);
            C2880c2 c2880c28 = c2880c23;
            AbstractC4537L.m7589g("Fine tune across", str3, interfaceC5040a4, interfaceC5040a5, null, "◂ 5%", "5% ▸", ((C2917m) interfaceC5122Z2.getValue()).f10536h > 0, ((C2917m) interfaceC5122Z2.getValue()).f10536h < 100, c5155q, 6, 16);
            List list3 = C2917m.f10526n;
            Integer valueOf3 = Integer.valueOf(((C2917m) interfaceC5122Z2.getValue()).m5215b());
            c5155q.m8506Y(1849434622);
            Object m8497O10 = c5155q.m8497O();
            if (m8497O10 == c5112u) {
                m8497O10 = new C3518i(13);
                c5155q.m8525i0(m8497O10);
            }
            InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O10;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i4 = c5155q.m8524i(c2880c28);
            Object m8497O11 = c5155q.m8497O();
            if (m8524i4 || m8497O11 == c5112u) {
                c2880c24 = c2880c28;
                m8497O11 = new C1799C0(1, c2880c24, C2880c2.class, "setCaptionTextSize", "setCaptionTextSize(I)V", 0, 10);
                c5155q.m8525i0(m8497O11);
            } else {
                c2880c24 = c2880c28;
            }
            c5155q.m8536q(false);
            m6980c("Text size", list3, valueOf3, interfaceC5042c3, (InterfaceC5042c) ((AbstractC5442i) m8497O11), false, c5155q, 3078, 32);
            String valueOf4 = String.valueOf(((C2917m) interfaceC5122Z2.getValue()).m5215b());
            c5155q.m8506Y(5004770);
            boolean m8520g3 = c5155q.m8520g(interfaceC5122Z2);
            Object m8497O12 = c5155q.m8497O();
            if (m8520g3 || m8497O12 == c5112u) {
                m8497O12 = new C3019O(18, interfaceC5122Z2);
                c5155q.m8525i0(m8497O12);
            }
            InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O12;
            boolean m16445I3 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z2);
            Object m8497O13 = c5155q.m8497O();
            if (m16445I3 || m8497O13 == c5112u) {
                m8497O13 = new C3019O(19, interfaceC5122Z2);
                c5155q.m8525i0(m8497O13);
            }
            InterfaceC5040a interfaceC5040a7 = (InterfaceC5040a) m8497O13;
            c5155q.m8536q(false);
            C2880c2 c2880c29 = c2880c24;
            AbstractC4537L.m7589g("Fine tune size", valueOf4, interfaceC5040a6, interfaceC5040a7, null, "−5", "+5", ((C2917m) interfaceC5122Z2.getValue()).m5215b() > 0, ((C2917m) interfaceC5122Z2.getValue()).m5215b() < 100, c5155q, 6, 16);
            List list4 = C2917m.f10525m;
            Integer valueOf5 = Integer.valueOf(((C2917m) interfaceC5122Z2.getValue()).f10532d);
            c5155q.m8506Y(1849434622);
            Object m8497O14 = c5155q.m8497O();
            if (m8497O14 == c5112u) {
                m8497O14 = new C3518i(14);
                c5155q.m8525i0(m8497O14);
            }
            InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) m8497O14;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i5 = c5155q.m8524i(c2880c29);
            Object m8497O15 = c5155q.m8497O();
            if (m8524i5 || m8497O15 == c5112u) {
                m8497O15 = new C1799C0(1, c2880c29, C2880c2.class, "setCaptionTextOpacity", "setCaptionTextOpacity(I)V", 0, 11);
                c5155q.m8525i0(m8497O15);
            }
            c5155q.m8536q(false);
            m6980c("Text opacity", list4, valueOf5, interfaceC5042c4, (InterfaceC5042c) ((AbstractC5442i) m8497O15), false, c5155q, 3078, 32);
            C3208b c3208b2 = EnumC2920n.f10547s;
            EnumC2920n enumC2920n = ((C2917m) interfaceC5122Z2.getValue()).f10538j;
            C3973x0 c3973x0 = C3973x0.f14623t;
            c5155q.m8506Y(5004770);
            boolean m8524i6 = c5155q.m8524i(c2880c29);
            Object m8497O16 = c5155q.m8497O();
            if (m8524i6 || m8497O16 == c5112u) {
                m8497O16 = new C1799C0(1, c2880c29, C2880c2.class, "setCaptionTextColor", "setCaptionTextColor(Lcom/anilili/data/settings/CaptionTextColor;)V", 0, 12);
                c5155q.m8525i0(m8497O16);
            }
            c5155q.m8536q(false);
            m6980c("Text color", c3208b2, enumC2920n, c3973x0, (InterfaceC5042c) ((AbstractC5442i) m8497O16), false, c5155q, 6, 32);
            C3208b c3208b3 = EnumC2909k.f10489t;
            EnumC2909k enumC2909k = ((C2917m) interfaceC5122Z2.getValue()).f10534f;
            C3978y0 c3978y0 = C3978y0.f14642t;
            c5155q.m8506Y(5004770);
            boolean m8524i7 = c5155q.m8524i(c2880c29);
            Object m8497O17 = c5155q.m8497O();
            if (m8524i7 || m8497O17 == c5112u) {
                m8497O17 = new C1799C0(1, c2880c29, C2880c2.class, "setCaptionFont", "setCaptionFont(Lcom/anilili/data/settings/CaptionFont;)V", 0, 14);
                c5155q.m8525i0(m8497O17);
            }
            c5155q.m8536q(false);
            m6980c("Font", c3208b3, enumC2909k, c3978y0, (InterfaceC5042c) ((AbstractC5442i) m8497O17), false, c5155q, 6, 32);
            List m2345h0 = AbstractC1148q.m2345h0(Boolean.FALSE, Boolean.TRUE);
            Boolean valueOf6 = Boolean.valueOf(((C2917m) interfaceC5122Z2.getValue()).f10533e);
            c5155q.m8506Y(1849434622);
            Object m8497O18 = c5155q.m8497O();
            if (m8497O18 == c5112u) {
                m8497O18 = new C3518i(16);
                c5155q.m8525i0(m8497O18);
            }
            InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) m8497O18;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i8 = c5155q.m8524i(c2880c29);
            Object m8497O19 = c5155q.m8497O();
            if (m8524i8 || m8497O19 == c5112u) {
                m8497O19 = new C1799C0(1, c2880c29, C2880c2.class, "setCaptionBold", "setCaptionBold(Z)V", 0, 15);
                c5155q.m8525i0(m8497O19);
            }
            c5155q.m8536q(false);
            m6980c("Text weight", m2345h0, valueOf6, interfaceC5042c5, (InterfaceC5042c) ((AbstractC5442i) m8497O19), false, c5155q, 3126, 32);
            C3208b c3208b4 = EnumC2905j.f10468t;
            EnumC2905j enumC2905j = ((C2917m) interfaceC5122Z2.getValue()).f10539k;
            C3755A0 c3755a0 = C3755A0.f13573t;
            c5155q.m8506Y(5004770);
            boolean m8524i9 = c5155q.m8524i(c2880c29);
            Object m8497O20 = c5155q.m8497O();
            if (m8524i9 || m8497O20 == c5112u) {
                m8497O20 = new C1799C0(1, c2880c29, C2880c2.class, "setCaptionEdgeStyle", "setCaptionEdgeStyle(Lcom/anilili/data/settings/CaptionEdgeStyle;)V", 0, 16);
                c5155q.m8525i0(m8497O20);
            }
            c5155q.m8536q(false);
            m6980c("Edge style", c3208b4, enumC2905j, c3755a0, (InterfaceC5042c) ((AbstractC5442i) m8497O20), false, c5155q, 6, 32);
            List list5 = C2917m.f10524l;
            Integer valueOf7 = Integer.valueOf(((C2917m) interfaceC5122Z2.getValue()).f10529a);
            c5155q.m8506Y(1849434622);
            Object m8497O21 = c5155q.m8497O();
            if (m8497O21 == c5112u) {
                m8497O21 = new C3518i(17);
                c5155q.m8525i0(m8497O21);
            }
            InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) m8497O21;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i10 = c5155q.m8524i(c2880c29);
            Object m8497O22 = c5155q.m8497O();
            if (m8524i10 || m8497O22 == c5112u) {
                m8497O22 = new C1799C0(1, c2880c29, C2880c2.class, "setCaptionBackgroundOpacity", "setCaptionBackgroundOpacity(I)V", 0, 17);
                c5155q.m8525i0(m8497O22);
            }
            c5155q.m8536q(false);
            m6980c("Background opacity", list5, valueOf7, interfaceC5042c6, (InterfaceC5042c) ((AbstractC5442i) m8497O22), false, c5155q, 3078, 32);
            C3208b c3208b5 = EnumC2901i.f10447s;
            EnumC2901i enumC2901i = ((C2917m) interfaceC5122Z2.getValue()).f10530b;
            C3759B0 c3759b0 = C3759B0.f13585t;
            c5155q.m8506Y(5004770);
            boolean m8524i11 = c5155q.m8524i(c2880c29);
            Object m8497O23 = c5155q.m8497O();
            if (m8524i11 || m8497O23 == c5112u) {
                m8497O23 = new C1799C0(1, c2880c29, C2880c2.class, "setCaptionBackgroundColor", "setCaptionBackgroundColor(Lcom/anilili/data/settings/CaptionBackgroundColor;)V", 0, 18);
                c5155q.m8525i0(m8497O23);
            }
            c5155q.m8536q(false);
            m6980c("Background color", c3208b5, enumC2901i, c3759b0, (InterfaceC5042c) ((AbstractC5442i) m8497O23), false, c5155q, 6, 32);
            c5155q.m8506Y(-303726220);
            if (str != null) {
                AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n3, 0.0f, 10, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, ((i9 >> 3) & 14) | 48, 0, 65528);
                c5155q2 = c5155q;
                z10 = false;
            } else {
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(z10);
            c5155q2.m8536q(true);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3953t0(c7735n2, str, z8, i8, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6980c(String str, List list, Object obj, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, boolean z8, C5155q c5155q, int i8, int i9) {
        int i10;
        List list2;
        boolean z9;
        int i11;
        C5154p0 m8541v;
        c5155q.m8509a0(-1410154713);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            list2 = list;
            i10 |= c5155q.m8524i(list2) ? 32 : 16;
        } else {
            list2 = list;
        }
        int i12 = i10 | (c5155q.m8520g(obj) ? 256 : 128);
        if ((i8 & 3072) == 0) {
            i12 |= c5155q.m8524i(interfaceC5042c) ? 2048 : 1024;
        }
        int i13 = i12 | (c5155q.m8524i(interfaceC5042c2) ? 16384 : 8192);
        int i14 = i9 & 32;
        if (i14 != 0) {
            i13 |= 196608;
        } else if ((196608 & i8) == 0) {
            z9 = z8;
            i13 |= c5155q.m8522h(z9) ? 131072 : 65536;
            if ((74899 & i13) == 74898 || !c5155q.m8487E()) {
                if (i14 != 0) {
                    z9 = false;
                }
                InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                AbstractC4537L.m7586d(i13 & 14, 2, c5155q, null, str);
                boolean z10 = z9;
                AbstractC4537L.m7590h(list2, obj, interfaceC5042c2, interfaceC5042c, null, z10, c5155q, ((i13 >> 3) & 126) | ((i13 >> 6) & 896) | (i13 & 7168) | (i13 & 458752), 16);
                c5155q.m8536q(true);
                z9 = z10;
            } else {
                c5155q.m8500S();
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3943r0(str, list, obj, interfaceC5042c, interfaceC5042c2, z9, i8, i9);
                return;
            }
            return;
        }
        z9 = z8;
        if ((74899 & i13) == 74898) {
        }
        if (i14 != 0) {
        }
        InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
        C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
        i11 = c5155q.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10214e2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a2);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
        C1386i c1386i2 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i11, c5155q, i11, c1386i2);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
        AbstractC4537L.m7586d(i13 & 14, 2, c5155q, null, str);
        boolean z102 = z9;
        AbstractC4537L.m7590h(list2, obj, interfaceC5042c2, interfaceC5042c, null, z102, c5155q, ((i13 >> 3) & 126) | ((i13 >> 6) & 896) | (i13 & 7168) | (i13 & 458752), 16);
        c5155q.m8536q(true);
        z9 = z102;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: d */
    public static final void m6981d(int i8, int i9, C2917m c2917m, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        InterfaceC5122Z interfaceC5122Z;
        boolean z8;
        InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(-1808865407);
        int i10 = i8 | (c5155q.m8520g(c2917m) ? 4 : 2);
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q interfaceC7738q3 = i11 != 0 ? c7735n : interfaceC7738q;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            C5112U c5112u2 = C5112U.f20651r;
            InterfaceC7738q interfaceC7738q4 = interfaceC7738q3;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(new C6457l(0L), c5112u2);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8564S(new C6457l(0L), c5112u2);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == c5112u) {
                m507h2 = AbstractC5157r.m8561P(0.0f);
                c5155q.m8525i0(m507h2);
            }
            C5128c0 c5128c0 = (C5128c0) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h3 == c5112u) {
                m507h3 = AbstractC5157r.m8561P(0.0f);
                c5155q.m8525i0(m507h3);
            }
            C5128c0 c5128c02 = (C5128c0) m507h3;
            c5155q.m8536q(false);
            InterfaceC7738q m10175a = AbstractC6065a.m10175a(AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(AbstractC6079e.m10227r(c7735n, 0.0f, f13655a, 1), 1.0f), 1.7777778f), AbstractC1523g.m3266b(8)), new C10505M(AbstractC1148q.m2345h0(new C10548x(AbstractC10513V.m16895e(4282011243L)), new C10548x(AbstractC10513V.m16895e(4279111958L))), null, 0L, 9187343241974906880L));
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3010F(2, interfaceC5122Z2);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10276a = AbstractC6101b.m10276a(m10175a, (InterfaceC5042c) m8497O2);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(-1633490746);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C3767D0(c5128c0, c5128c02, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m595a = AbstractC0276G.m595a(m10276a, c0900b, (InterfaceC5044e) m8497O3);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(interfaceC7738q4, 1.0f);
            C7730i c7730i = C7723b.f31603q;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            int i13 = i10;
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m595a);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            int i15 = (int) (((C6457l) interfaceC5122Z2.getValue()).f25998a & 4294967295L);
            c5155q.m8506Y(5004770);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == c5112u) {
                interfaceC5122Z = interfaceC5122Z3;
                m8497O4 = new C3010F(3, interfaceC5122Z);
                c5155q.m8525i0(m8497O4);
            } else {
                interfaceC5122Z = interfaceC5122Z3;
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10276a2 = AbstractC6101b.m10276a(c7735n, (InterfaceC5042c) m8497O4);
            c5155q.m8506Y(-1746271574);
            int i16 = i13 & 14;
            boolean z9 = i16 == 4;
            Object m8497O5 = c5155q.m8497O();
            if (z9 || m8497O5 == c5112u) {
                m8497O5 = new C3510a(c2917m, interfaceC5122Z2, interfaceC5122Z, 1);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            m6982e(i15, i16, c2917m, c5155q, AbstractC6078d.m10207c(m10276a2, (InterfaceC5042c) m8497O5));
            c5155q.m8506Y(2019749748);
            if (c2917m.f10535g >= 100) {
                z8 = false;
                AbstractC4537L.m7584b(6, 0, c5155q, c6076b.mo590a(c7735n, c7730i), "Off the picture");
            } else {
                z8 = false;
            }
            AbstractC5147m.m8422A(c5155q, z8, true, true);
            interfaceC7738q2 = interfaceC7738q4;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3948s0(c2917m, interfaceC7738q2, i8, i9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* renamed from: e */
    public static final void m6982e(int i8, int i9, C2917m c2917m, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        int i10;
        int i11;
        boolean z8;
        EnumC2905j enumC2905j;
        ?? r02;
        C5155q c5155q2;
        C5155q c5155q3;
        C5155q c5155q4;
        C5155q c5155q5 = c5155q;
        c5155q5.m8509a0(-1412448472);
        if ((i9 & 6) == 0) {
            i10 = (c5155q5.m8520g(c2917m) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q5.m8516e(i8) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c5155q5.m8487E()) {
            c5155q5.m8500S();
            c5155q4 = c5155q5;
        } else {
            long mo616c0 = ((InterfaceC6447b) c5155q5.m8530l(AbstractC1652w0.f5726f)).mo616c0(((i8 * 0.09f) * c2917m.f10531c) / 100.0f);
            c5155q5.m8506Y(5004770);
            EnumC2909k enumC2909k = c2917m.f10534f;
            boolean m8516e = c5155q5.m8516e(enumC2909k.ordinal());
            Object m8497O = c5155q5.m8497O();
            if (m8516e || m8497O == C5145l.f20694a) {
                m8497O = new C4874w(new C5179E(2, m6983f(enumC2909k, false)));
                c5155q5.m8525i0(m8497O);
            }
            AbstractC4860i abstractC4860i = (AbstractC4860i) m8497O;
            c5155q5.m8536q(false);
            float f8 = 2;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10176b(interfaceC7738q, AbstractC10513V.m16893c(C0027a.m23b(c2917m.f10530b.f10450o, c2917m.f10529a)), AbstractC1523g.m3266b(f8)), 6, f8);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i12 = c5155q5.f20740P;
            InterfaceC5142j0 m8533n = c5155q5.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q5, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q5.m8513c0();
            if (c5155q5.f20739O) {
                c5155q5.m8532m(c1388j);
            } else {
                c5155q5.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q5, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c);
            c5155q5.m8506Y(525217905);
            if (C6460o.m11153c(mo616c0) <= 0.0f) {
                c5155q5.m8536q(false);
                c5155q3 = c5155q5;
            } else {
                c5155q5.m8506Y(1125322071);
                EnumC2905j enumC2905j2 = EnumC2905j.f10465q;
                int i13 = c2917m.f10532d;
                boolean z9 = c2917m.f10533e;
                EnumC2905j enumC2905j3 = c2917m.f10539k;
                if (enumC2905j3 == enumC2905j2) {
                    z8 = z9;
                    i11 = i13;
                    enumC2905j = enumC2905j3;
                    r02 = 0;
                    AbstractC4237E3.m7395b("The quick brown fox jumps", null, AbstractC10513V.m16893c(C0027a.m23b(0, i13)), mo616c0, z9 ? C4871t.f19475v : C4871t.f19472s, abstractC4860i, 0L, null, 0L, 0, false, 0, 0, null, new C3617M(0L, 0L, null, null, 0L, null, new C10746h(5.0f, 0.0f, 0, 0, 30), 0, 0L, 16760831), c5155q, 6, 0, 65426);
                    c5155q2 = c5155q;
                } else {
                    i11 = i13;
                    z8 = z9;
                    enumC2905j = enumC2905j3;
                    r02 = 0;
                    c5155q2 = c5155q5;
                }
                c5155q2.m8536q(r02);
                int i14 = i11;
                AbstractC4237E3.m7395b("The quick brown fox jumps", null, AbstractC10513V.m16893c(C0027a.m23b(c2917m.f10538j.f10550o, i14)), mo616c0, z8 ? C4871t.f19475v : C4871t.f19472s, abstractC4860i, 0L, null, 0L, 0, false, 0, 0, null, enumC2905j == EnumC2905j.f10466r ? new C3617M(0L, 0L, null, null, 0L, new C10519a0(AbstractC10513V.m16893c(C0027a.m23b(r02, i14)), AbstractC10102f.m16042I(2.0f, 2.0f), 4.0f), null, 0, 0L, 16769023) : C3617M.f13122d, c5155q, 6, 0, 65426);
                C5155q c5155q6 = c5155q;
                c5155q6.m8536q(r02);
                c5155q3 = c5155q6;
            }
            c5155q3.m8536q(true);
            c5155q4 = c5155q3;
        }
        C5154p0 m8541v = c5155q4.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3948s0(c2917m, i8, interfaceC7738q, i9);
        }
    }

    /* renamed from: f */
    public static final Typeface m6983f(EnumC2909k enumC2909k, boolean z8) {
        AbstractC5444k.m9028h(enumC2909k, "<this>");
        String str = enumC2909k.f10492o;
        if (str != null) {
            Typeface create = Typeface.create(str, z8 ? 1 : 0);
            AbstractC5444k.m9027g(create, "create(...)");
            return create;
        }
        if (z8) {
            Typeface typeface = Typeface.DEFAULT_BOLD;
            AbstractC5444k.m9027g(typeface, "DEFAULT_BOLD");
            return typeface;
        }
        Typeface typeface2 = Typeface.DEFAULT;
        AbstractC5444k.m9027g(typeface2, "DEFAULT");
        return typeface2;
    }
}
