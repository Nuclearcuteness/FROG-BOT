package p085J7;

import android.content.Context;
import android.os.Looper;
import android.text.InputFilter;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.data.model.CoverImage;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaRelationConnection;
import com.anilili.data.model.MediaTitle;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.StudioConnection;
import com.anilili.data.model.Trailer;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0230g;
import p008B.C0265x0;
import p015B6.C0367e;
import p015B6.C0374l;
import p017C.C0396I;
import p034D7.AbstractC0640a;
import p034D7.C0641b;
import p034D7.C0643d;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p057G4.C1285n;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p062H0.InterfaceC1405r0;
import p069I.AbstractC1523g;
import p070I0.AbstractC1652w0;
import p070I0.C1597e;
import p085J7.AbstractC1965l;
import p091K4.C2492k2;
import p093K6.C2724k;
import p097L1.AbstractC2789f;
import p097L1.C2787d;
import p106M1.AbstractC2997b;
import p106M1.C2996a;
import p109M4.C3036d;
import p110M5.InterfaceC3084c;
import p110M5.InterfaceC3088g;
import p110M5.InterfaceC3089h;
import p114N1.AbstractC3166b;
import p117N4.C3171b;
import p117N4.C3172c;
import p117N4.C3173d;
import p117N4.C3174e;
import p117N4.EnumC3170a;
import p118N5.C3196p;
import p129P.AbstractC3489c;
import p133P4.C3510a;
import p134P5.C3540c;
import p136P7.C3572H;
import p137Q0.C3617M;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p141Q4.C3695s;
import p150R4.C3974x1;
import p159S4.AbstractC4069E1;
import p159S4.C4201x1;
import p162T.AbstractC4219B0;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4288P1;
import p162T.AbstractC4352e2;
import p162T.AbstractC4358f3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4365h0;
import p162T.AbstractC4380k0;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p162T.C4417r2;
import p174U3.AbstractC4759u;
import p175U4.C4785j;
import p180V0.C4871t;
import p184V4.C4902B;
import p184V4.C5025w;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5104P0;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5271I;
import p193W4.C5379n2;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p219Z4.AbstractC5819c;
import p219Z4.C5823g;
import p219Z4.C5825i;
import p219Z4.C5826j;
import p219Z4.C5841y;
import p219Z4.InterfaceC5833q;
import p228a5.AbstractC5944M;
import p235b1.C6307i;
import p244c1.InterfaceC6447b;
import p259d7.AbstractC6904o;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p322k7.C9497U;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p359p0.C10525d0;
import p359p0.C10548x;
import p395t2.AbstractC10980c;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11443v;
import p408v0.C11444w;
import p425x0.InterfaceC11884a;
import p442z0.AbstractC12295c;

/* renamed from: J7.l */
/* loaded from: classes3.dex */
public abstract class AbstractC1965l {

    /* renamed from: a */
    public static C11428g f7091a;

    /* renamed from: b */
    public static C11428g f7092b;

    /* renamed from: c */
    public static C11428g f7093c;

    /* renamed from: d */
    public static C11428g f7094d;

    /* renamed from: e */
    public static C11428g f7095e;

    /* renamed from: f */
    public static C11428g f7096f;

    /* renamed from: g */
    public static C11428g f7097g;

    /* renamed from: h */
    public static C11428g f7098h;

    /* renamed from: i */
    public static C11428g f7099i;

    /* renamed from: j */
    public static C11428g f7100j;

    /* renamed from: k */
    public static C11428g f7101k;

    /* renamed from: A */
    public static final C11428g m4099A() {
        C11428g c11428g = f7099i;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Tv", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(21.0f, 3.0f);
        c5144k0.m8411o(3.0f, 3.0f);
        c5144k0.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c5144k0.m8421y(12.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(5.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(5.0f);
        c5144k0.m8407k(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
        c5144k0.m8411o(23.0f, 5.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(21.0f, 17.0f);
        c5144k0.m8411o(3.0f, 17.0f);
        c5144k0.m8411o(3.0f, 5.0f);
        c5144k0.m8410n(18.0f);
        c5144k0.m8421y(12.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7099i = m18651b;
        return m18651b;
    }

    /* renamed from: B */
    public static final C11428g m4100B() {
        C11428g c11428g = f7091a;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("AutoMirrored.Filled.ViewList", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(3.0f, 14.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(-4.0f);
        c5144k0.m8409m(3.0f);
        c5144k0.m8420x(14.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.0f, 19.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(-4.0f);
        c5144k0.m8409m(3.0f);
        c5144k0.m8420x(19.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.0f, 9.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8420x(5.0f);
        c5144k0.m8409m(3.0f);
        c5144k0.m8420x(9.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(8.0f, 14.0f);
        c5144k0.m8410n(13.0f);
        c5144k0.m8421y(-4.0f);
        c5144k0.m8409m(8.0f);
        c5144k0.m8420x(14.0f);
        c5144k0.m8405i();
        AbstractC0203L.m522w(c5144k0, 8.0f, 19.0f, 13.0f, -4.0f);
        c5144k0.m8409m(8.0f);
        c5144k0.m8420x(19.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(8.0f, 5.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8410n(13.0f);
        c5144k0.m8420x(5.0f);
        c5144k0.m8409m(8.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7091a = m18651b;
        return m18651b;
    }

    /* renamed from: C */
    public static boolean m4101C(int i8) {
        int type = Character.getType(i8);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    /* renamed from: D */
    public static boolean m4102D() {
        return C1956c.f7063e;
    }

    /* renamed from: E */
    public static final String m4103E(String str) {
        AbstractC5444k.m9028h(str, "value");
        int i8 = 0;
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{',', ' ', ';'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12369r1, 10));
        Iterator it = m12369r1.iterator();
        while (it.hasNext()) {
            AbstractC0165m.m382E((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            arrayList3.add(lowerCase);
        }
        return AbstractC1147p.m2306R0(AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(arrayList3), 3), ",", null, null, 0, null, null, 62);
    }

    /* renamed from: F */
    public static final C1285n m4104F(String str) {
        String m17932n = AbstractC10980c.m17932n(str, "value", str);
        int m12357f1 = AbstractC7049p.m12357f1(m17932n, ':', 0, 6);
        if (m12357f1 <= 0 || m12357f1 == m17932n.length() - 1) {
            return null;
        }
        String substring = m17932n.substring(0, m12357f1);
        AbstractC5444k.m9027g(substring, "substring(...)");
        String obj = AbstractC7049p.m12333E1(substring).toString();
        String substring2 = m17932n.substring(m12357f1 + 1);
        AbstractC5444k.m9027g(substring2, "substring(...)");
        Integer m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12333E1(substring2).toString());
        if (m12394L0 == null) {
            return null;
        }
        int intValue = m12394L0.intValue();
        if (obj.length() != 0 && 1 <= intValue && intValue < 65536) {
            return new C1285n(obj, intValue, obj);
        }
        return null;
    }

    /* renamed from: G */
    public static final C4902B m4105G(C0396I c0396i, Map map, float f8, float f9, C5155q c5155q) {
        AbstractC5444k.m9028h(c0396i, "listState");
        c5155q.m8506Y(-1953667051);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8497O == obj) {
            m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
        }
        C10207e c10207e = ((C5171y) m8497O).f20858m;
        Object obj2 = (InterfaceC11884a) c5155q.m8530l(AbstractC1652w0.f5730j);
        c5155q.m8506Y(5004770);
        boolean m8520g = c5155q.m8520g(c0396i);
        Object m8497O2 = c5155q.m8497O();
        if (m8520g || m8497O2 == obj) {
            m8497O2 = new C4902B(c0396i, c10207e);
            c5155q.m8525i0(m8497O2);
        }
        C4902B c4902b = (C4902B) m8497O2;
        c5155q.m8536q(false);
        InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        c4902b.getClass();
        c4902b.f19629j = map;
        c4902b.f19630k = interfaceC6447b.mo627y(f8);
        c4902b.f19631l = interfaceC6447b.mo627y(f9);
        c4902b.f19632m = interfaceC6447b.mo627y(72);
        c5155q.m8506Y(5004770);
        boolean m8524i = c5155q.m8524i(obj2);
        Object m8497O3 = c5155q.m8497O();
        if (m8524i || m8497O3 == obj) {
            m8497O3 = new C0374l(14, obj2);
            c5155q.m8525i0(m8497O3);
        }
        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O3;
        c5155q.m8536q(false);
        AbstractC5444k.m9028h(interfaceC5040a, "<set-?>");
        c4902b.f19633n = interfaceC5040a;
        boolean z8 = c4902b.m8160c() != null;
        Boolean valueOf = Boolean.valueOf(z8);
        c5155q.m8506Y(-1633490746);
        boolean m8522h = c5155q.m8522h(z8) | c5155q.m8520g(c4902b);
        Object m8497O4 = c5155q.m8497O();
        if (m8522h || m8497O4 == obj) {
            m8497O4 = new C5025w(z8, c4902b, null);
            c5155q.m8525i0(m8497O4);
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8586h(c4902b, valueOf, (InterfaceC5044e) m8497O4, c5155q);
        c5155q.m8536q(false);
        return c4902b;
    }

    /* renamed from: H */
    public static final int m4106H(C3572H c3572h, int i8) {
        int i9;
        AbstractC5444k.m9028h(c3572h, "<this>");
        int i10 = i8 + 1;
        int length = c3572h.f12954q.length;
        int[] iArr = c3572h.f12955r;
        AbstractC5444k.m9028h(iArr, "<this>");
        int i11 = length - 1;
        int i12 = 0;
        while (true) {
            if (i12 <= i11) {
                i9 = (i12 + i11) >>> 1;
                int i13 = iArr[i9];
                if (i13 >= i10) {
                    if (i13 <= i10) {
                        break;
                    }
                    i11 = i9 - 1;
                } else {
                    i12 = i9 + 1;
                }
            } else {
                i9 = (-i12) - 1;
                break;
            }
        }
        return i9 >= 0 ? i9 : ~i9;
    }

    /* renamed from: a */
    public static final void m4107a(String str, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(247419312);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 12, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q, (i9 & 14) | 48, 0, 65016);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4201x1(i8, 1, str);
        }
    }

    /* renamed from: b */
    public static final void m4108b(C5841y c5841y, String str, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        C7729h c7729h;
        AbstractC5148m0 abstractC5148m0;
        AbstractC5148m0 abstractC5148m02;
        InterfaceC5040a interfaceC5040a;
        C1386i c1386i;
        C1386i c1386i2;
        C1386i c1386i3;
        C1386i c1386i4;
        C5155q c5155q2;
        InterfaceC5122Z interfaceC5122Z;
        C5841y c5841y2;
        C5155q c5155q3;
        InterfaceC5040a interfaceC5040a2;
        C1386i c1386i5;
        String str2 = str;
        c5155q.m8509a0(252402069);
        int i9 = i8 | (c5155q.m8524i(c5841y) ? 4 : 2) | (c5155q.m8520g(str2) ? 32 : 16);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5841y2 = c5841y;
            c5155q3 = c5155q;
        } else {
            InterfaceC5122Z m4118n = m4118n(c5841y.f23044k, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S("", C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            AbstractC5148m0 abstractC5148m03 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b("Link a TV", null, 0L, 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m03)).f16145f, c5155q, 196614, 0, 65502);
            C3617M c3617m = ((C4272L3) c5155q.m8530l(abstractC5148m03)).f16150k;
            AbstractC5148m0 abstractC5148m04 = AbstractC4380k0.f16860a;
            long j8 = ((C4370i0) c5155q.m8530l(abstractC5148m04)).f16786s;
            C7735n c7735n = C7735n.f31624m;
            float f8 = 16;
            AbstractC4237E3.m7395b("Sign a television into your account from here. Both devices need to be on the same network.", AbstractC6075a.m10201l(c7735n, 0.0f, 6, 0.0f, f8, 5), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 48, 0, 65528);
            float f9 = 8;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f9), C7723b.f31608v, c5155q, 6);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a3 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a3);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i6 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i6, c5155q, m589b);
            C1386i c1386i7 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i7, c5155q, m8533n);
            C1386i c1386i8 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i8);
            }
            C1386i c1386i9 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i9, c5155q, m13360c);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C4417r2 m6863e = m6858c.m6863e(AbstractC4219B0.m7373b(c5155q));
            boolean m9023c = AbstractC5444k.m9023c(str2, "anilist");
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(f9), 0.0f, c5155q, 6, 4);
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj) {
                m8497O2 = new C3974x1(interfaceC5042c, 7);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC4365h0.m7478c(m9023c, (InterfaceC5040a) m8497O2, AbstractC5819c.f22978g, m6856a, false, null, null, null, m6863e, null, null, c5155q, 384, 3824);
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
            C4417r2 m6863e2 = m6858c2.m6863e(AbstractC4219B0.m7373b(c5155q));
            boolean m9023c2 = AbstractC5444k.m9023c(str2, "mal");
            InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(c7735n, m6858c2, AbstractC1523g.m3266b(f9), 0.0f, c5155q, 6, 4);
            c5155q.m8506Y(5004770);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj) {
                m8497O3 = new C3974x1(interfaceC5042c, 8);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC4365h0.m7478c(m9023c2, (InterfaceC5040a) m8497O3, AbstractC5819c.f22979h, m6856a2, false, null, null, null, m6863e2, null, null, c5155q, 384, 3824);
            c5155q.m8536q(true);
            boolean isEmpty = ((List) m4118n.getValue()).isEmpty();
            C7729h c7729h2 = C7723b.f31609w;
            if (isEmpty) {
                c5155q.m8506Y(-1176073501);
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 20, 0.0f, 0.0f, 13);
                C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(12), c7729h2, c5155q, 54);
                int i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    interfaceC5040a2 = interfaceC5040a3;
                    c5155q.m8532m(interfaceC5040a2);
                } else {
                    interfaceC5040a2 = interfaceC5040a3;
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i6, c5155q, m589b2);
                AbstractC5157r.m8579d0(c1386i7, c5155q, m8533n2);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    c1386i5 = c1386i8;
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i5);
                } else {
                    c1386i5 = c1386i8;
                }
                AbstractC5157r.m8579d0(c1386i9, c5155q, m13360c2);
                c1386i = c1386i6;
                c1386i2 = c1386i7;
                interfaceC5040a = interfaceC5040a2;
                c1386i3 = c1386i5;
                c1386i4 = c1386i9;
                AbstractC4352e2.m7457b(0.0f, 0, 6, 30, 0L, 0L, c5155q, AbstractC6075a.m10197h(c7735n, 4));
                abstractC5148m0 = abstractC5148m03;
                c7729h = c7729h2;
                abstractC5148m02 = abstractC5148m04;
                AbstractC4237E3.m7395b("Looking for televisions running Frog Anime…", null, ((C4370i0) c5155q.m8530l(abstractC5148m04)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m03)).f16150k, c5155q, 6, 0, 65530);
                c5155q.m8536q(true);
                c5155q.m8536q(false);
                c5155q2 = c5155q;
            } else {
                c7729h = c7729h2;
                abstractC5148m0 = abstractC5148m03;
                abstractC5148m02 = abstractC5148m04;
                interfaceC5040a = interfaceC5040a3;
                c1386i = c1386i6;
                c1386i2 = c1386i7;
                c1386i3 = c1386i8;
                c1386i4 = c1386i9;
                c5155q.m8506Y(-1175540766);
                InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, f8, 0.0f, 0.0f, 13);
                C0230g m577h = AbstractC0240l.m577h(f9);
                c5155q.m8506Y(-1746271574);
                boolean m8520g = c5155q.m8520g(m4118n) | c5155q.m8524i(c5841y) | ((i9 & 112) == 32);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g || m8497O4 == obj) {
                    m8497O4 = new C3510a(m4118n, c5841y, str);
                    c5155q.m8525i0(m8497O4);
                }
                c5155q.m8536q(false);
                AbstractC12295c.m19526c(m10201l2, null, null, m577h, null, null, false, (InterfaceC5042c) m8497O4, c5155q, 24582, 238);
                c5155q2 = c5155q;
                c5155q2.m8536q(false);
            }
            float f10 = 24;
            AbstractC4237E3.m7395b("Not listed? Enter the address shown on the television.", AbstractC6075a.m10201l(c7735n, 0.0f, f10, 0.0f, f9, 5), ((C4370i0) c5155q2.m8530l(abstractC5148m02)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(abstractC5148m0)).f16151l, c5155q, 54, 0, 65528);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f9), c7729h, c5155q, 54);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10214e);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b3);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            String str3 = (String) interfaceC5122Z2.getValue();
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            c5155q.m8506Y(5004770);
            Object m8497O5 = c5155q.m8497O();
            if (m8497O5 == obj) {
                interfaceC5122Z = interfaceC5122Z2;
                m8497O5 = new C4785j(18, interfaceC5122Z);
                c5155q.m8525i0(m8497O5);
            } else {
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z3 = interfaceC5122Z;
            AbstractC4288P1.m7427a(str3, (InterfaceC5042c) m8497O5, layoutWeightElement, false, null, null, AbstractC5819c.f22980i, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q, 12582960, 12582912, 8257400);
            C3693q m6858c3 = AbstractC3692p.m6858c(c5155q);
            C4228D m6860b = m6858c3.m6860b(AbstractC4233E.m7386a(c5155q));
            boolean z8 = m4104F((String) interfaceC5122Z3.getValue()) != null;
            InterfaceC7738q m6856a3 = AbstractC3692p.m6856a(c7735n, m6858c3, AbstractC1523g.m3266b(f10), 0.0f, c5155q, 6, 4);
            c5155q.m8506Y(-1746271574);
            c5841y2 = c5841y;
            boolean m8524i = c5155q.m8524i(c5841y2) | ((i9 & 112) == 32);
            Object m8497O6 = c5155q.m8497O();
            if (m8524i || m8497O6 == obj) {
                str2 = str;
                m8497O6 = new C2492k2(interfaceC5122Z3, c5841y2, str2, 11);
                c5155q.m8525i0(m8497O6);
            } else {
                str2 = str;
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7466a((InterfaceC5040a) m8497O6, m6856a3, z8, null, m6860b, null, null, null, AbstractC5819c.f22981j, c5155q, 805306368, 488);
            c5155q3 = c5155q;
            c5155q3.m8536q(true);
            AbstractC1957d.m4067b(6, 2, c5155q3, AbstractC6075a.m10201l(c7735n, 0.0f, f8, 0.0f, 0.0f, 13), false);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(c5841y2, str2, interfaceC5042c, i8);
        }
    }

    /* renamed from: c */
    public static final void m4109c(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(1677087828);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            FillElement fillElement = AbstractC6079e.f24408c;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f810e, C7723b.f31612z, c5155q, 54);
            int i9 = c5155q.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC0203L.m521v(6, c5155q, c6928a, true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 6);
        }
    }

    /* renamed from: d */
    public static final void m4110d(final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, C5841y c5841y, C5155q c5155q, final int i8) {
        C5155q c5155q2;
        C5841y c5841y2;
        C5841y c5841y3;
        C5841y c5841y4;
        C5155q c5155q3;
        final C5841y c5841y5;
        AbstractC5444k.m9028h(interfaceC5040a, "onFinished");
        AbstractC5444k.m9028h(interfaceC5040a2, "onCancel");
        c5155q.m8509a0(422480619);
        if (((i8 | 128) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5841y5 = c5841y;
            c5155q3 = c5155q;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                c5155q.m8507Z(1729797275);
                InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
                if (m5542a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                c5155q2 = c5155q;
                AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C5841y.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q2);
                c5155q2.m8536q(false);
                c5841y2 = (C5841y) m7883a0;
            } else {
                c5155q.m8500S();
                c5841y2 = c5841y;
                c5155q2 = c5155q;
            }
            c5155q2.m8537r();
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            InterfaceC5122Z m4118n = m4118n(c5841y2.f23036c, c5155q2);
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S("anilist", C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            C0900B c0900b = C0900B.f3255a;
            c5155q2.m8506Y(-1633490746);
            boolean m8524i = c5155q2.m8524i(c5841y2) | c5155q2.m8524i(context);
            Object m8497O2 = c5155q2.m8497O();
            if (m8524i || m8497O2 == c5112u) {
                m8497O2 = new C0163k(c5841y2, 27, context);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O2, c5155q2);
            c5155q2.m8506Y(-1633490746);
            boolean m8524i2 = c5155q2.m8524i(c5841y2);
            Object m8497O3 = c5155q2.m8497O();
            if (m8524i2 || m8497O3 == c5112u) {
                m8497O3 = new C5823g(c5841y2, interfaceC5040a2, 0);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            AbstractC3489c.m6447a(false, (InterfaceC5040a) m8497O3, c5155q2, 0, 1);
            InterfaceC5833q interfaceC5833q = (InterfaceC5833q) m4118n.getValue();
            C5826j c5826j = interfaceC5833q instanceof C5826j ? (C5826j) interfaceC5833q : null;
            c5155q2.m8506Y(-2017998319);
            if (c5826j != null) {
                C5841y c5841y6 = c5841y2;
                C5155q c5155q4 = c5155q2;
                c5155q4.m8506Y(5004770);
                boolean m8524i3 = c5155q4.m8524i(c5841y6);
                Object m8497O4 = c5155q4.m8497O();
                if (m8524i3 || m8497O4 == c5112u) {
                    c5841y3 = c5841y6;
                    C5271I c5271i = new C5271I(1, c5841y3, C5841y.class, "isPairingRedirect", "isPairingRedirect(Ljava/lang/String;)Z", 0, 3);
                    c5155q4.m8525i0(c5271i);
                    m8497O4 = c5271i;
                } else {
                    c5841y3 = c5841y6;
                }
                c5155q4.m8536q(false);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) ((AbstractC5442i) m8497O4);
                c5155q4.m8506Y(5004770);
                boolean m8524i4 = c5155q4.m8524i(c5841y3);
                Object m8497O5 = c5155q4.m8497O();
                if (m8524i4 || m8497O5 == c5112u) {
                    C5271I c5271i2 = new C5271I(1, c5841y3, C5841y.class, "extractPairingResult", "extractPairingResult(Ljava/lang/String;)Ljava/lang/String;", 0, 4);
                    c5155q4.m8525i0(c5271i2);
                    m8497O5 = c5271i2;
                }
                c5155q4.m8536q(false);
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) ((AbstractC5442i) m8497O5);
                c5155q4.m8506Y(5004770);
                boolean m8524i5 = c5155q4.m8524i(c5841y3);
                Object m8497O6 = c5155q4.m8497O();
                if (m8524i5 || m8497O6 == c5112u) {
                    C5271I c5271i3 = new C5271I(1, c5841y3, C5841y.class, "onAuthorizationResult", "onAuthorizationResult(Ljava/lang/String;)V", 0, 5);
                    c5155q4.m8525i0(c5271i3);
                    m8497O6 = c5271i3;
                }
                c5155q4.m8536q(false);
                InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) ((AbstractC5442i) m8497O6);
                c5155q4.m8506Y(5004770);
                boolean m8524i6 = c5155q4.m8524i(c5841y3);
                Object m8497O7 = c5155q4.m8497O();
                if (m8524i6 || m8497O7 == c5112u) {
                    C0367e c0367e = new C0367e(0, c5841y3, C5841y.class, "cancelAuthorization", "cancelAuthorization()V", 0, 8);
                    c5841y4 = c5841y3;
                    c5155q4.m8525i0(c0367e);
                    m8497O7 = c0367e;
                } else {
                    c5841y4 = c5841y3;
                }
                c5155q4.m8536q(false);
                AbstractC5944M.m9842c(c5826j.f23004a, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, (InterfaceC5040a) ((AbstractC5442i) m8497O7), c5155q4, 0);
                c5155q4.m8536q(false);
                C5154p0 m8541v = c5155q4.m8541v();
                if (m8541v != null) {
                    final int i9 = 0;
                    final C5841y c5841y7 = c5841y4;
                    m8541v.f20721d = new InterfaceC5044e(interfaceC5040a, interfaceC5040a2, c5841y7, i8, i9) { // from class: Z4.h

                        /* renamed from: m */
                        public final /* synthetic */ int f22993m;

                        /* renamed from: n */
                        public final /* synthetic */ InterfaceC5040a f22994n;

                        /* renamed from: o */
                        public final /* synthetic */ InterfaceC5040a f22995o;

                        /* renamed from: p */
                        public final /* synthetic */ C5841y f22996p;

                        {
                            this.f22993m = i9;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i10 = this.f22993m;
                            C5155q c5155q5 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i10) {
                                case 0:
                                    int m8587h0 = AbstractC5157r.m8587h0(55);
                                    AbstractC1965l.m4110d(this.f22994n, this.f22995o, this.f22996p, c5155q5, m8587h0);
                                    break;
                                default:
                                    int m8587h02 = AbstractC5157r.m8587h0(55);
                                    AbstractC1965l.m4110d(this.f22994n, this.f22995o, this.f22996p, c5155q5, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c5155q2.m8536q(false);
            C5841y c5841y8 = c5841y2;
            AbstractC4358f3.m7462a(AbstractC6079e.f24408c, null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16781n, 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(1441811782, new C5825i(c5841y8, m4118n, interfaceC5122Z, interfaceC5040a2, interfaceC5040a, context), c5155q2), c5155q, 12582918, 122);
            c5155q3 = c5155q;
            c5841y5 = c5841y8;
        }
        C5154p0 m8541v2 = c5155q3.m8541v();
        if (m8541v2 != null) {
            final int i10 = 1;
            m8541v2.f20721d = new InterfaceC5044e(interfaceC5040a, interfaceC5040a2, c5841y5, i8, i10) { // from class: Z4.h

                /* renamed from: m */
                public final /* synthetic */ int f22993m;

                /* renamed from: n */
                public final /* synthetic */ InterfaceC5040a f22994n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5040a f22995o;

                /* renamed from: p */
                public final /* synthetic */ C5841y f22996p;

                {
                    this.f22993m = i10;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    int i102 = this.f22993m;
                    C5155q c5155q5 = (C5155q) obj;
                    ((Integer) obj2).getClass();
                    switch (i102) {
                        case 0:
                            int m8587h0 = AbstractC5157r.m8587h0(55);
                            AbstractC1965l.m4110d(this.f22994n, this.f22995o, this.f22996p, c5155q5, m8587h0);
                            break;
                        default:
                            int m8587h02 = AbstractC5157r.m8587h0(55);
                            AbstractC1965l.m4110d(this.f22994n, this.f22995o, this.f22996p, c5155q5, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: e */
    public static final void m4111e(AbstractC0640a abstractC0640a, C0641b c0641b, String str) {
        C0643d.f2276i.fine(c0641b.f2268b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + abstractC0640a.f2263a);
    }

    /* renamed from: f */
    public static final C3172c m4112f(Throwable th) {
        C3171b c3171b = (C3171b) AbstractC6904o.m12206s0(AbstractC6904o.m12205r0(AbstractC6904o.m12198A0(AbstractC6904o.m12207t0(th, new C3173d(0)), 8), C3174e.f11454n));
        if (c3171b != null) {
            return c3171b.f11448m;
        }
        return null;
    }

    /* renamed from: g */
    public static C3172c m4113g(EnumC3170a enumC3170a, Object[] objArr, String str, int i8) {
        if ((i8 & 2) != 0) {
            str = null;
        }
        AbstractC5444k.m9028h(enumC3170a, "<this>");
        AbstractC5444k.m9028h(objArr, "args");
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC5444k.m9028h(copyOf, "args");
        int length = copyOf.length;
        String str2 = enumC3170a.f11446o;
        if (length != 0) {
            Object[] copyOf2 = Arrays.copyOf(copyOf, copyOf.length);
            str2 = String.format(str2, Arrays.copyOf(copyOf2, copyOf2.length));
        }
        return new C3172c(enumC3170a, str2, str, null);
    }

    /* renamed from: h */
    public static final Media m4114h(C5379n2 c5379n2) {
        AbstractC5444k.m9028h(c5379n2, "<this>");
        MediaTitle mediaTitle = new MediaTitle(c5379n2.f21846c, c5379n2.f21845b, (String) null, (String) null, 12, (AbstractC5439f) null);
        String str = c5379n2.f21855l;
        if (AbstractC7049p.m12354c1(str)) {
            str = c5379n2.f21847d;
        }
        CoverImage coverImage = new CoverImage(str, c5379n2.f21847d, (String) null, 4, (AbstractC5439f) null);
        String str2 = c5379n2.f21848e;
        String str3 = !AbstractC7049p.m12354c1(str2) ? str2 : null;
        Integer valueOf = Integer.valueOf(c5379n2.f21851h);
        return new Media(c5379n2.f21844a, (Integer) null, mediaTitle, c5379n2.f21849f, coverImage, str3, "MANGA", (String) null, (Integer) null, (Integer) null, (Integer) null, (String) null, valueOf.intValue() > 0 ? valueOf : null, (Integer) null, (Integer) null, (Integer) null, false, (String) null, c5379n2.f21850g, (List) null, (StudioConnection) null, (NextAiringEpisode) null, (FuzzyDate) null, (FuzzyDate) null, (Trailer) null, (MediaRelationConnection) null, (List) null, 133951362, (AbstractC5439f) null);
    }

    /* renamed from: k */
    public static C1956c m4115k() {
        if (C1956c.f7063e) {
            return new C1956c();
        }
        return null;
    }

    /* renamed from: l */
    public static C1966m m4116l() {
        if (C1966m.f7102d) {
            return new C1966m();
        }
        return null;
    }

    /* renamed from: m */
    public static final boolean m4117m(int i8, long j8, int i9) {
        return 1 <= i8 && i8 < 513 && 1 <= i9 && i9 < 9 && ((long) i8) * ((long) Math.pow(16.0d, (double) i9)) <= j8;
    }

    /* renamed from: n */
    public static final InterfaceC5122Z m4118n(C9497U c9497u, C5155q c5155q) {
        InterfaceC6230w interfaceC6230w = (InterfaceC6230w) c5155q.m8530l(AbstractC2789f.f9844a);
        EnumC6223p enumC6223p = EnumC6223p.f24879p;
        C2724k c2724k = C2724k.f9706m;
        Object value = c9497u.getValue();
        AbstractC2997b mo3697h = interfaceC6230w.mo3697h();
        Object[] objArr = {c9497u, mo3697h, enumC6223p, c2724k};
        boolean m8524i = c5155q.m8524i(mo3697h) | c5155q.m8520g(enumC6223p) | c5155q.m8524i(c2724k) | c5155q.m8524i(c9497u);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8524i || m8497O == obj) {
            Object c2787d = new C2787d(mo3697h, enumC6223p, c2724k, c9497u, null);
            c5155q.m8525i0(c2787d);
            m8497O = c2787d;
        }
        InterfaceC5044e interfaceC5044e = (InterfaceC5044e) m8497O;
        Object m8497O2 = c5155q.m8497O();
        if (m8497O2 == obj) {
            m8497O2 = AbstractC5157r.m8564S(value, C5112U.f20651r);
            c5155q.m8525i0(m8497O2);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
        Object[] copyOf = Arrays.copyOf(objArr, 4);
        boolean m8524i2 = c5155q.m8524i(interfaceC5044e);
        Object m8497O3 = c5155q.m8497O();
        if (m8524i2 || m8497O3 == obj) {
            m8497O3 = new C5104P0(interfaceC5044e, interfaceC5122Z, null);
            c5155q.m8525i0(m8497O3);
        }
        AbstractC5157r.m8590j(copyOf, (InterfaceC5044e) m8497O3, c5155q);
        return interfaceC5122Z;
    }

    /* renamed from: o */
    public static byte[] m4119o(int i8, String str, byte[] bArr) {
        AbstractC5444k.m9028h(str, "passphrase");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("A passphrase is needed to read these logins.");
        }
        if (i8 <= 0) {
            throw new IllegalArgumentException("The logins in that backup are damaged.");
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        int macLength = mac.getMacLength();
        int i9 = (macLength + 31) / macLength;
        byte[] bArr2 = new byte[i9 * macLength];
        if (1 <= i9) {
            int i10 = 1;
            while (true) {
                byte[] doFinal = mac.doFinal(AbstractC1145n.m2282p0(bArr, new byte[]{(byte) (i10 >>> 24), (byte) (i10 >>> 16), (byte) (i10 >>> 8), (byte) i10}));
                AbstractC5444k.m9027g(doFinal, "element");
                byte[] copyOf = Arrays.copyOf(doFinal, doFinal.length);
                AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                int i11 = i8 - 1;
                for (int i12 = 0; i12 < i11; i12++) {
                    doFinal = mac.doFinal(doFinal);
                    int length = copyOf.length;
                    for (int i13 = 0; i13 < length; i13++) {
                        copyOf[i13] = (byte) (copyOf[i13] ^ doFinal[i13]);
                    }
                }
                AbstractC1145n.m2270d0(copyOf, bArr2, (i10 - 1) * macLength, 0, 0, 12);
                if (i10 == i9) {
                    break;
                }
                i10++;
            }
        }
        byte[] copyOf2 = Arrays.copyOf(bArr2, 32);
        AbstractC5444k.m9027g(copyOf2, "copyOf(...)");
        return copyOf2;
    }

    /* renamed from: p */
    public static final String m4120p(long j8) {
        return String.format("%6s", Arrays.copyOf(new Object[]{j8 <= -999500000 ? AbstractC4069E1.m7230p((j8 - 500000000) / 1000000000, " s ", new StringBuilder()) : j8 <= -999500 ? AbstractC4069E1.m7230p((j8 - 500000) / 1000000, " ms", new StringBuilder()) : j8 <= 0 ? AbstractC4069E1.m7230p((j8 - 500) / 1000, " µs", new StringBuilder()) : j8 < 999500 ? AbstractC4069E1.m7230p((j8 + 500) / 1000, " µs", new StringBuilder()) : j8 < 999500000 ? AbstractC4069E1.m7230p((j8 + 500000) / 1000000, " ms", new StringBuilder()) : AbstractC4069E1.m7230p((j8 + 500000000) / 1000000000, " s ", new StringBuilder())}, 1));
    }

    /* renamed from: q */
    public static final C11428g m4121q() {
        C11428g c11428g = f7093c;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(9.0f, 16.17f));
        arrayList.add(new C11435n(4.83f, 12.0f));
        arrayList.add(new C11443v(-1.42f, 1.41f));
        arrayList.add(new C11435n(9.0f, 19.0f));
        arrayList.add(new C11435n(21.0f, 7.0f));
        arrayList.add(new C11443v(-1.41f, -1.41f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7093c = m18651b;
        return m18651b;
    }

    /* renamed from: r */
    public static final C11428g m4122r() {
        C11428g c11428g = f7100j;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.Dns", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(19.0f, 15.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8409m(5.0f);
        c5144k0.m8421y(-4.0f);
        c5144k0.m8410n(14.0f);
        ArrayList arrayList = c5144k0.f20693a;
        arrayList.add(new C11444w(1.0f, -2.0f));
        c5144k0.m8409m(4.0f);
        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8407k(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c5144k0.m8410n(16.0f);
        c5144k0.m8407k(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c5144k0.m8421y(-6.0f);
        c5144k0.m8407k(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(7.0f, 18.5f);
        c5144k0.m8407k(-0.82f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        c5144k0.m8415s(0.68f, -1.5f, 1.5f, -1.5f);
        c5144k0.m8415s(1.5f, 0.67f, 1.5f, 1.5f);
        c5144k0.m8415s(-0.67f, 1.5f, -1.5f, 1.5f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 5.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8409m(5.0f);
        c5144k0.m8420x(5.0f);
        c5144k0.m8410n(14.0f);
        arrayList.add(new C11444w(1.0f, -2.0f));
        c5144k0.m8409m(4.0f);
        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8407k(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c5144k0.m8410n(16.0f);
        c5144k0.m8407k(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c5144k0.m8420x(4.0f);
        c5144k0.m8407k(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(7.0f, 8.5f);
        c5144k0.m8407k(-0.82f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        c5144k0.m8414r(6.18f, 5.5f, 7.0f, 5.5f);
        c5144k0.m8415s(1.5f, 0.68f, 1.5f, 1.5f);
        c5144k0.m8414r(7.83f, 8.5f, 7.0f, 8.5f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7100j = m18651b;
        return m18651b;
    }

    /* renamed from: s */
    public static final C11428g m4123s() {
        C11428g c11428g = f7094d;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.DragHandle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(20.0f, 9.0f);
        c5144k0.m8409m(4.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(16.0f);
        c5144k0.m8420x(9.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(4.0f, 15.0f);
        c5144k0.m8410n(16.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8409m(4.0f);
        c5144k0.m8420x(15.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7094d = m18651b;
        return m18651b;
    }

    /* renamed from: u */
    public static final C11428g m4124u() {
        C11428g c11428g = f7095e;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Fullscreen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(7.0f, 14.0f);
        c5144k0.m8411o(5.0f, 14.0f);
        c5144k0.m8421y(5.0f);
        c5144k0.m8410n(5.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8411o(7.0f, 17.0f);
        c5144k0.m8421y(-3.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(5.0f, 10.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(7.0f, 7.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8411o(10.0f, 5.0f);
        AbstractC0165m.m380C(c5144k0, 5.0f, 5.0f, 5.0f);
        AbstractC0203L.m522w(c5144k0, 17.0f, 17.0f, -3.0f, 2.0f);
        c5144k0.m8410n(5.0f);
        c5144k0.m8421y(-5.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(3.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(14.0f, 5.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8421y(3.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(19.0f, 5.0f);
        c5144k0.m8410n(-5.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7095e = m18651b;
        return m18651b;
    }

    /* renamed from: v */
    public static C1597e m4125v() {
        if (C1597e.f5631c == null) {
            C1597e.f5631c = new C1597e();
        }
        C1597e c1597e = C1597e.f5631c;
        AbstractC5444k.m9026f(c1597e, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
        return c1597e;
    }

    /* renamed from: w */
    public static final AbstractC1383g0 m4126w(InterfaceC1405r0 interfaceC1405r0) {
        return AbstractC1382g.m3014o(interfaceC1405r0, 16);
    }

    /* renamed from: x */
    public static File m4127x(Context context) {
        AbstractC5444k.m9028h(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        AbstractC5444k.m9027g(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }

    /* renamed from: y */
    public static final C11428g m4128y() {
        C11428g c11428g = f7097g;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(6.0f, 19.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8411o(10.0f, 5.0f);
        AbstractC0165m.m380C(c5144k0, 6.0f, 5.0f, 14.0f);
        c5144k0.m8413q(14.0f, 5.0f);
        c5144k0.m8421y(14.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8411o(18.0f, 5.0f);
        c5144k0.m8410n(-4.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7097g = m18651b;
        return m18651b;
    }

    /* renamed from: z */
    public static final C11428g m4129z() {
        C11428g c11428g = f7101k;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.SyncAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        long j8 = C10548x.f44714b;
        C10525d0 c10525d0 = new C10525d0(j8);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(7.41f, 13.41f);
        c5144k0.m8412p(-1.41f, -1.41f);
        c5144k0.m8412p(-4.0f, 4.0f);
        c5144k0.m8412p(4.0f, 4.0f);
        c5144k0.m8412p(1.41f, -1.41f);
        c5144k0.m8412p(-1.58f, -1.59f);
        c5144k0.m8412p(15.17f, 0.0f);
        c5144k0.m8412p(0.0f, -2.0f);
        c5144k0.m8412p(-15.17f, 0.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C10525d0 c10525d02 = new C10525d0(j8);
        C5144k0 c5144k02 = new C5144k0(3);
        c5144k02.m8413q(16.59f, 10.59f);
        c5144k02.m8412p(1.41f, 1.41f);
        c5144k02.m8412p(4.0f, -4.0f);
        c5144k02.m8412p(-4.0f, -4.0f);
        c5144k02.m8412p(-1.41f, 1.41f);
        c5144k02.m8412p(1.58f, 1.59f);
        c5144k02.m8412p(-15.17f, 0.0f);
        c5144k02.m8412p(0.0f, 2.0f);
        c5144k02.m8412p(15.17f, 0.0f);
        c5144k02.m8405i();
        C11427f.m18650a(c11427f, c5144k02.f20693a, 0, c10525d02);
        C11428g m18651b = c11427f.m18651b();
        f7101k = m18651b;
        return m18651b;
    }

    /* renamed from: I */
    public abstract void mo2136I(boolean z8);

    /* renamed from: J */
    public abstract void mo2137J(boolean z8);

    /* renamed from: K */
    public abstract void mo4130K(byte[] bArr, int i8, int i9);

    /* renamed from: i */
    public InterfaceC3084c mo1933i(Context context, Looper looper, C3540c c3540c, Object obj, InterfaceC3088g interfaceC3088g, InterfaceC3089h interfaceC3089h) {
        return mo1934j(context, looper, c3540c, obj, (C3196p) interfaceC3088g, (C3196p) interfaceC3089h);
    }

    /* renamed from: j */
    public InterfaceC3084c mo1934j(Context context, Looper looper, C3540c c3540c, Object obj, C3196p c3196p, C3196p c3196p2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    /* renamed from: t */
    public abstract InputFilter[] mo2139t(InputFilter[] inputFilterArr);
}
