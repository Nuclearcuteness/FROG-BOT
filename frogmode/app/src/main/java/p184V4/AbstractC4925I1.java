package p184V4;

import android.content.Context;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6073h;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.ZIndexElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import p000A.C0013n;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0208P;
import p008B.C0265x0;
import p017C.AbstractC0400M;
import p017C.C0389B;
import p017C.C0396I;
import p017C.C0399L;
import p017C.C0401a;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1519c;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p074I4.C1767e;
import p091K4.C2492k2;
import p091K4.C2657w;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2795B;
import p121O0.C3220h;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3689m;
import p141Q4.C3679c;
import p141Q4.C3695s;
import p141Q4.C3699w;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3838V0;
import p150R4.AbstractC3853Z;
import p150R4.AbstractC3902j;
import p150R4.AbstractC3918m0;
import p150R4.C3775F0;
import p150R4.C3781G2;
import p150R4.C3870c2;
import p150R4.C3927o;
import p150R4.C3943r0;
import p159S4.C4067E;
import p159S4.C4120W;
import p159S4.C4161k0;
import p159S4.C4179q0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p175U4.C4770F;
import p175U4.C4785j;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p239b5.C6365P;
import p244c1.InterfaceC6447b;
import p247c4.AbstractC6513v;
import p247c4.C6505n;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p277g0.C7368u;
import p282g5.AbstractC7501g;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p311j5.AbstractC8939a;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p407v.AbstractC11371g;
import p408v0.C11428g;
import p415w.InterfaceC11657a0;
import p432y.AbstractC12007g;
import p437y4.C12201f;

/* renamed from: V4.I1 */
/* loaded from: classes3.dex */
public abstract class AbstractC4925I1 {

    /* renamed from: a */
    public static final float f19757a = 48;

    /* renamed from: b */
    public static final float f19758b = 134;

    /* renamed from: c */
    public static final float f19759c = 300;

    /* renamed from: d */
    public static final float f19760d = 118;

    /* renamed from: e */
    public static final C1519c f19761e;

    static {
        float f8 = 8;
        f19761e = AbstractC5852a.m9664c(f8, 0.0f, f8, 0.0f, 10);
    }

    /* renamed from: a */
    public static final void m8181a(float f8, final C6928a c6928a, C5155q c5155q, final int i8, final int i9) {
        int i10;
        C6928a c6928a2;
        int i11;
        int i12;
        c5155q.m8509a0(-1189615703);
        int i13 = i9 & 1;
        if (i13 != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = (c5155q.m8514d(f8) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6928a2 = c6928a;
            i11 = i8;
            i12 = i9;
        } else {
            if (i13 != 0) {
                f8 = 0;
            }
            final float f9 = f8;
            c5155q.m8506Y(-759385094);
            if (!((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
                c6928a.mo3i(c5155q, 6);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i14 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: V4.i1
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i15 = i14;
                            C5155q c5155q2 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i15) {
                                case 0:
                                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                    AbstractC4925I1.m8181a(f9, c6928a, c5155q2, m8587h0, i9);
                                    break;
                                default:
                                    int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                    AbstractC4925I1.m8181a(f9, c6928a, c5155q2, m8587h02, i9);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c6928a2 = c6928a;
            i11 = i8;
            i12 = i9;
            c5155q.m8536q(false);
            float mo627y = ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo627y(f9);
            c5155q.m8506Y(5004770);
            boolean m8514d = c5155q.m8514d(mo627y);
            Object m8497O = c5155q.m8497O();
            if (m8514d || m8497O == C5145l.f20694a) {
                m8497O = new C4958Z0(mo627y);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8572a(AbstractC12007g.f50680a.mo8381a((C4958Z0) m8497O), c6928a2, c5155q, 56);
            f8 = f9;
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i15 = 1;
            final int i16 = i12;
            final int i17 = i11;
            final C6928a c6928a3 = c6928a2;
            final float f10 = f8;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: V4.i1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    int i152 = i15;
                    C5155q c5155q2 = (C5155q) obj;
                    ((Integer) obj2).getClass();
                    switch (i152) {
                        case 0:
                            int m8587h0 = AbstractC5157r.m8587h0(i17 | 1);
                            AbstractC4925I1.m8181a(f10, c6928a3, c5155q2, m8587h0, i16);
                            break;
                        default:
                            int m8587h02 = AbstractC5157r.m8587h0(i17 | 1);
                            AbstractC4925I1.m8181a(f10, c6928a3, c5155q2, m8587h02, i16);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0319, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r80.m8497O(), java.lang.Integer.valueOf(r11)) == false) goto L124;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x041e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8182b(final C0799B c0799b, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, final C10257p c10257p, final C10257p c10257p2, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        C5155q c5155q2;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5113U0 m18591b;
        double d8;
        String str;
        long j8;
        String str2;
        String str3;
        boolean z8;
        InterfaceC7738q m10266a;
        boolean z9;
        Object m8497O;
        InterfaceC5122Z interfaceC5122Z2;
        C1386i c1386i;
        String str4;
        int i10;
        Object m8497O2;
        String str5;
        InterfaceC5122Z interfaceC5122Z3;
        C5155q c5155q3;
        int i11;
        Set set;
        String str6;
        float f8;
        Object m8497O3;
        C2792A c2792a;
        long j9;
        int i12;
        float m1834c;
        String str7;
        String obj;
        C5155q c5155q4 = c5155q;
        c5155q4.m8509a0(948699473);
        int i13 = i8 | (c5155q4.m8524i(c0799b) ? 4 : 2) | (c5155q4.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q4.m8524i(interfaceC5040a2) ? 256 : 128) | (c5155q4.m8524i(interfaceC5040a3) ? 2048 : 1024) | (c5155q4.m8524i(interfaceC5040a4) ? 16384 : 8192) | (c5155q4.m8520g(c10257p) ? 131072 : 65536) | (c5155q4.m8520g(c10257p2) ? 1048576 : 524288) | (c5155q4.m8524i(interfaceC5042c2) ? 67108864 : 33554432) | (c5155q4.m8520g(interfaceC7738q) ? 536870912 : 268435456);
        if ((i13 & 306783379) == 306783378 && c5155q4.m8487E()) {
            c5155q4.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            c5155q4.m8506Y(1849434622);
            Object m8497O4 = c5155q4.m8497O();
            C5112U c5112u = C5145l.f20694a;
            C5112U c5112u2 = C5112U.f20651r;
            if (m8497O4 == c5112u) {
                m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q4.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O4;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q4, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q4.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q4, false);
            if (m507h2 == c5112u) {
                m507h2 = AbstractC0203L.m520u(c5155q4);
            }
            C10257p c10257p3 = (C10257p) m507h2;
            c5155q4.m8536q(false);
            boolean m6843e = ((C3679c) c5155q4.m8530l(AbstractC3682f.f13371a)).m6843e();
            c5155q4.m8506Y(1167148540);
            if (m6843e) {
                i9 = i13;
                c5155q2 = c5155q4;
                m18591b = null;
                interfaceC5122Z = interfaceC5122Z4;
            } else {
                i9 = i13;
                c5155q2 = c5155q4;
                interfaceC5122Z = interfaceC5122Z4;
                m18591b = AbstractC11371g.m18591b((m8183c(interfaceC5122Z4) || ((Boolean) interfaceC5122Z5.getValue()).booleanValue()) ? 1.045f : 1.0f, null, "tv-continue-card-scale", c5155q2, 3072, 22);
            }
            c5155q2.m8536q(false);
            Set m6319Z = AbstractC3487a.m6319Z(c5155q2);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            long j10 = ((C4370i0) c5155q2.m8530l(c5115v0)).f16768a;
            String str8 = c0799b.f2865e;
            double d9 = c0799b.f2864d;
            if (str8 == null || (obj = AbstractC7049p.m12333E1(str8).toString()) == null || obj.length() <= 0) {
                d8 = d9;
            } else {
                d8 = d9;
                if (!obj.equalsIgnoreCase("Episode " + AbstractC0802E.m1836b(d9))) {
                    str = obj;
                    j8 = c0799b.f2869i;
                    if (j8 > 0) {
                        long j11 = c0799b.f2868h;
                        if (j11 > 0) {
                            long j12 = j8 - j11;
                            if (j12 < 0) {
                                j12 = 0;
                            }
                            long j13 = (j12 + 59999) / 60000;
                            if (j13 <= 1) {
                                str7 = "Almost done";
                            } else {
                                str7 = j13 + " min left";
                            }
                            str2 = str7;
                            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10225p(interfaceC7738q, f19759c), f19760d);
                            c5155q2.m8506Y(1167171228);
                            if (m18591b == null) {
                                str3 = str;
                                m10266a = c7735n;
                                z8 = false;
                            } else {
                                ZIndexElement zIndexElement = new ZIndexElement(m8183c(interfaceC5122Z) ? 1.0f : 0.0f);
                                c5155q2.m8506Y(5004770);
                                boolean m8520g = c5155q2.m8520g(m18591b);
                                str3 = str;
                                Object m8497O5 = c5155q2.m8497O();
                                if (m8520g || m8497O5 == c5112u) {
                                    m8497O5 = new C3775F0(m18591b, 4);
                                    c5155q2.m8525i0(m8497O5);
                                }
                                z8 = false;
                                c5155q2.m8536q(false);
                                m10266a = AbstractC6096a.m10266a(zIndexElement, (InterfaceC5042c) m8497O5);
                            }
                            c5155q2.m8536q(z8);
                            InterfaceC7738q mo483j = m10216g.mo483j(m10266a);
                            c5155q2.m8506Y(-1633490746);
                            z9 = (i9 & 234881024) == 67108864;
                            m8497O = c5155q2.m8497O();
                            if (!z9 || m8497O == c5112u) {
                                m8497O = new C3927o(3, interfaceC5042c2, interfaceC5122Z);
                                c5155q2.m8525i0(m8497O);
                            }
                            c5155q2.m8536q(false);
                            InterfaceC7738q m10258c = AbstractC6093a.m10258c(mo483j, (InterfaceC5042c) m8497O);
                            boolean m8183c = m8183c(interfaceC5122Z);
                            C1519c c1519c = f19761e;
                            interfaceC5122Z2 = interfaceC5122Z;
                            double d10 = d8;
                            C5155q c5155q5 = c5155q2;
                            int i14 = i9;
                            InterfaceC7738q m6855a = AbstractC3689m.m6855a(AbstractC10102f.m16047N(AbstractC3682f.m6848a(m10258c, m8183c, c1519c, 0.0f, c5155q5, 384, 4), c1519c), interfaceC5040a, interfaceC5040a2, !((Boolean) interfaceC5122Z5.getValue()).booleanValue(), c5155q, i14 & 1008, 0);
                            StringBuilder sb = new StringBuilder("Resume ");
                            String str9 = c0799b.f2862b;
                            sb.append(str9);
                            InterfaceC7738q m10181g = AbstractC6065a.m10181g(m6855a, sb.toString(), null, "Manage Continue Watching", interfaceC5040a2, interfaceC5040a, 37);
                            long j14 = ((C4370i0) c5155q.m8530l(c5115v0)).f16785r;
                            C2792A c2792a2 = AbstractC10513V.f44630a;
                            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m10181g, j14, c2792a2);
                            C7730i c7730i = C7723b.f31599m;
                            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                            int i15 = c5155q.f20740P;
                            InterfaceC5142j0 m8533n = c5155q.m8533n();
                            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10176b);
                            InterfaceC1392l.f4899d.getClass();
                            C1388j c1388j = C1390k.f4891b;
                            c5155q.m8513c0();
                            if (c5155q.f20739O) {
                                c5155q.m8532m(c1388j);
                            } else {
                                c5155q.m8531l0();
                            }
                            C1386i c1386i2 = C1390k.f4895f;
                            AbstractC5157r.m8579d0(c1386i2, c5155q, m587e);
                            C1386i c1386i3 = C1390k.f4894e;
                            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n);
                            c1386i = C1390k.f4896g;
                            if (c5155q.f20739O) {
                                str4 = str9;
                            } else {
                                str4 = str9;
                            }
                            AbstractC10303E.m16437A(i15, c5155q, i15, c1386i);
                            C1386i c1386i4 = C1390k.f4893d;
                            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                            C6076b c6076b = C6076b.f24403a;
                            FillElement fillElement = AbstractC6079e.f24408c;
                            String str10 = str4;
                            AbstractC7585p.m13184c(c0799b.f2863c, null, fillElement, new C7730i(0.0f, -0.45f), C1029i.f3679a, c5155q, 1573296, 3992);
                            Float valueOf = Float.valueOf(0.0f);
                            long j15 = C10548x.f44714b;
                            AbstractC0254s.m583a(AbstractC6065a.m10175a(fillElement, C2792A.m5114t(new C0911j[]{new C0911j(valueOf, new C10548x(C10548x.m17061c(0.94f, j15))), new C0911j(Float.valueOf(0.5f), new C10548x(C10548x.m17061c(((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? 0.68f : 0.78f, j15))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? 0.1f : 0.35f, j15)))}, 0.0f, 0.0f, 14)), c5155q, 0);
                            float f9 = 18;
                            float f10 = 72;
                            float f11 = 12;
                            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n, f9, f11, f10, 0.0f, 8);
                            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                            i10 = c5155q.f20740P;
                            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
                            c5155q.m8513c0();
                            if (c5155q.f20739O) {
                                c5155q.m8532m(c1388j);
                            } else {
                                c5155q.m8531l0();
                            }
                            AbstractC5157r.m8579d0(c1386i2, c5155q, m589b);
                            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n2);
                            if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
                            }
                            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                            C11428g m7655q = AbstractC4587d.m7655q();
                            String str11 = "Details for " + str10;
                            c5155q.m8506Y(-1633490746);
                            m8497O2 = c5155q.m8497O();
                            if (m8497O2 == c5112u) {
                                str5 = str11;
                                interfaceC5122Z3 = interfaceC5122Z5;
                                m8497O2 = new C3927o(4, interfaceC5042c, interfaceC5122Z3);
                                c5155q.m8525i0(m8497O2);
                            } else {
                                str5 = str11;
                                interfaceC5122Z3 = interfaceC5122Z5;
                            }
                            c5155q.m8536q(false);
                            int i16 = i14 >> 3;
                            int i17 = (i16 & 896) | 100884480;
                            int i18 = i14 >> 6;
                            int i19 = i14 & 3670016;
                            int i20 = i17 | (i18 & 7168) | i19;
                            InterfaceC5122Z interfaceC5122Z6 = interfaceC5122Z3;
                            m8184d(m7655q, str5, interfaceC5040a3, c10257p, null, c10257p3, c10257p2, (InterfaceC5042c) m8497O2, AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, 8, 0.0f, 11), c5155q, i20);
                            c5155q3 = c5155q;
                            c5155q3.m8506Y(-244262170);
                            if (str2 != null) {
                                AbstractC4237E3.m7395b(str2, null, C10548x.m17061c(0.75f, C10548x.f44717e), AbstractC3488b.m6368I(12), null, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q, 3456, 3120, 120818);
                                c5155q3 = c5155q;
                            }
                            c5155q3.m8536q(false);
                            c5155q3.m8536q(true);
                            float f12 = 42;
                            float f13 = 14;
                            InterfaceC7738q m10200k = AbstractC6075a.m10200k(fillElement, f9, f12, f10, f13);
                            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f809d, C7723b.f31611y, c5155q3, 6);
                            i11 = c5155q3.f20740P;
                            InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
                            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, m10200k);
                            c5155q3.m8513c0();
                            if (c5155q3.f20739O) {
                                c5155q3.m8532m(c1388j);
                            } else {
                                c5155q3.m8531l0();
                            }
                            AbstractC5157r.m8579d0(c1386i2, c5155q3, m591a);
                            AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n3);
                            if (!c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                                AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i);
                            }
                            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c3);
                            if (str3 != null) {
                                set = m6319Z;
                                if (!set.contains(EnumC2795B.f9866w)) {
                                    str6 = str3;
                                    c5155q3.m8506Y(1671916662);
                                    if (set.contains(EnumC2795B.f9865v)) {
                                        long j16 = C10548x.f44717e;
                                        C4871t c4871t = C4871t.f19475v;
                                        long m6368I = AbstractC3488b.m6368I(17);
                                        long m6368I2 = AbstractC3488b.m6368I(20);
                                        int i21 = str6 != null ? 1 : 2;
                                        if (1.0f <= 0.0d) {
                                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                                        }
                                        f8 = f12;
                                        AbstractC4237E3.m7395b(c0799b.f2862b, new LayoutWeightElement(1.0f, false), j16, m6368I, c4871t, null, 0L, null, m6368I2, 2, false, i21, 0, null, null, c5155q, 200064, 54, 119760);
                                        c5155q3 = c5155q;
                                    } else {
                                        f8 = f12;
                                    }
                                    c5155q3.m8536q(false);
                                    String m8444o = str6 == null ? AbstractC5147m.m8444o("Ep ", AbstractC0802E.m1836b(d10), " · ", str6) : AbstractC5147m.m8427F("Ep ", AbstractC0802E.m1836b(d10));
                                    long j17 = C10548x.f44717e;
                                    AbstractC4237E3.m7395b(m8444o, AbstractC6075a.m10201l(c7735n, 0.0f, 2, 0.0f, 0.0f, 13), C10548x.m17061c(0.72f, j17), AbstractC3488b.m6368I(13), null, null, 0L, null, AbstractC3488b.m6368I(16), 2, false, 1, 0, null, null, c5155q, 3504, 3126, 119792);
                                    c5155q.m8536q(true);
                                    C11428g m8117w = AbstractC4881d.m8117w();
                                    String str12 = "Remove " + str10 + " from Continue watching";
                                    c5155q.m8506Y(-1633490746);
                                    m8497O3 = c5155q.m8497O();
                                    if (m8497O3 == c5112u) {
                                        m8497O3 = new C3927o(5, interfaceC5042c, interfaceC5122Z6);
                                        c5155q.m8525i0(m8497O3);
                                    }
                                    c5155q.m8536q(false);
                                    m8184d(m8117w, str12, interfaceC5040a4, c10257p3, c10257p, null, c10257p2, (InterfaceC5042c) m8497O3, AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31601o), 0.0f, 10, f11, 0.0f, 9), c5155q, (i18 & 896) | 199680 | (i16 & 57344) | i19);
                                    c5155q.m8506Y(1605029069);
                                    if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                                        c5155q4 = c5155q;
                                        c2792a = c2792a2;
                                        j9 = j10;
                                    } else {
                                        InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10221l(AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31607u), 0.0f, 0.0f, f13, 16, 3), f8), AbstractC1523g.f5359a);
                                        c2792a = c2792a2;
                                        InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(m16047N, j10, c2792a);
                                        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
                                        int i22 = c5155q.f20740P;
                                        InterfaceC5142j0 m8533n4 = c5155q.m8533n();
                                        InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10176b2);
                                        c5155q.m8513c0();
                                        if (c5155q.f20739O) {
                                            c5155q.m8532m(c1388j);
                                        } else {
                                            c5155q.m8531l0();
                                        }
                                        AbstractC5157r.m8579d0(c1386i2, c5155q, m587e2);
                                        AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n4);
                                        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i22))) {
                                            AbstractC10303E.m16437A(i22, c5155q, i22, c1386i);
                                        }
                                        AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c4);
                                        j9 = j10;
                                        AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), null, AbstractC6079e.m10221l(c7735n, 28), ((C4370i0) c5155q.m8530l(c5115v0)).f16769b, c5155q, 432, 0);
                                        c5155q4 = c5155q;
                                        c5155q4.m8536q(true);
                                    }
                                    c5155q4.m8536q(false);
                                    InterfaceC7738q m10176b3 = AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31605s), 1.0f), 5), C10548x.m17061c(0.2f, j17), c2792a);
                                    InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i, false);
                                    i12 = c5155q4.f20740P;
                                    InterfaceC5142j0 m8533n5 = c5155q4.m8533n();
                                    InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q4, m10176b3);
                                    c5155q4.m8513c0();
                                    if (c5155q4.f20739O) {
                                        c5155q4.m8531l0();
                                    } else {
                                        c5155q4.m8532m(c1388j);
                                    }
                                    AbstractC5157r.m8579d0(c1386i2, c5155q4, m587e3);
                                    AbstractC5157r.m8579d0(c1386i3, c5155q4, m8533n5);
                                    if (!c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i12))) {
                                        AbstractC10303E.m16437A(i12, c5155q4, i12, c1386i);
                                    }
                                    AbstractC5157r.m8579d0(c1386i4, c5155q4, m13360c5);
                                    m1834c = c0799b.m1834c();
                                    if (m1834c < 0.04f) {
                                        m1834c = 0.04f;
                                    }
                                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c7735n, m1834c), 1.0f), j9, c2792a), c5155q4, 0);
                                    c5155q4.m8536q(true);
                                    AbstractC0254s.m583a(AbstractC10102f.m16044K(c6076b.m10202b(), 1, C10548x.m17061c(0.08f, j17), c1519c), c5155q4, 0);
                                    c5155q4.m8536q(true);
                                }
                            } else {
                                set = m6319Z;
                            }
                            str6 = null;
                            c5155q3.m8506Y(1671916662);
                            if (set.contains(EnumC2795B.f9865v)) {
                            }
                            c5155q3.m8536q(false);
                            String m8444o2 = str6 == null ? AbstractC5147m.m8444o("Ep ", AbstractC0802E.m1836b(d10), " · ", str6) : AbstractC5147m.m8427F("Ep ", AbstractC0802E.m1836b(d10));
                            long j172 = C10548x.f44717e;
                            AbstractC4237E3.m7395b(m8444o2, AbstractC6075a.m10201l(c7735n, 0.0f, 2, 0.0f, 0.0f, 13), C10548x.m17061c(0.72f, j172), AbstractC3488b.m6368I(13), null, null, 0L, null, AbstractC3488b.m6368I(16), 2, false, 1, 0, null, null, c5155q, 3504, 3126, 119792);
                            c5155q.m8536q(true);
                            C11428g m8117w2 = AbstractC4881d.m8117w();
                            String str122 = "Remove " + str10 + " from Continue watching";
                            c5155q.m8506Y(-1633490746);
                            m8497O3 = c5155q.m8497O();
                            if (m8497O3 == c5112u) {
                            }
                            c5155q.m8536q(false);
                            m8184d(m8117w2, str122, interfaceC5040a4, c10257p3, c10257p, null, c10257p2, (InterfaceC5042c) m8497O3, AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31601o), 0.0f, 10, f11, 0.0f, 9), c5155q, (i18 & 896) | 199680 | (i16 & 57344) | i19);
                            c5155q.m8506Y(1605029069);
                            if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                            }
                            c5155q4.m8536q(false);
                            InterfaceC7738q m10176b32 = AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31605s), 1.0f), 5), C10548x.m17061c(0.2f, j172), c2792a);
                            InterfaceC0997J m587e32 = AbstractC0254s.m587e(c7730i, false);
                            i12 = c5155q4.f20740P;
                            InterfaceC5142j0 m8533n52 = c5155q4.m8533n();
                            InterfaceC7738q m13360c52 = AbstractC7739r.m13360c(c5155q4, m10176b32);
                            c5155q4.m8513c0();
                            if (c5155q4.f20739O) {
                            }
                            AbstractC5157r.m8579d0(c1386i2, c5155q4, m587e32);
                            AbstractC5157r.m8579d0(c1386i3, c5155q4, m8533n52);
                            if (!c5155q4.f20739O) {
                            }
                            AbstractC10303E.m16437A(i12, c5155q4, i12, c1386i);
                            AbstractC5157r.m8579d0(c1386i4, c5155q4, m13360c52);
                            m1834c = c0799b.m1834c();
                            if (m1834c < 0.04f) {
                            }
                            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c7735n, m1834c), 1.0f), j9, c2792a), c5155q4, 0);
                            c5155q4.m8536q(true);
                            AbstractC0254s.m583a(AbstractC10102f.m16044K(c6076b.m10202b(), 1, C10548x.m17061c(0.08f, j172), c1519c), c5155q4, 0);
                            c5155q4.m8536q(true);
                        }
                    }
                    str2 = null;
                    InterfaceC7738q m10216g2 = AbstractC6079e.m10216g(AbstractC6079e.m10225p(interfaceC7738q, f19759c), f19760d);
                    c5155q2.m8506Y(1167171228);
                    if (m18591b == null) {
                    }
                    c5155q2.m8536q(z8);
                    InterfaceC7738q mo483j2 = m10216g2.mo483j(m10266a);
                    c5155q2.m8506Y(-1633490746);
                    if ((i9 & 234881024) == 67108864) {
                    }
                    m8497O = c5155q2.m8497O();
                    if (!z9) {
                    }
                    m8497O = new C3927o(3, interfaceC5042c2, interfaceC5122Z);
                    c5155q2.m8525i0(m8497O);
                    c5155q2.m8536q(false);
                    InterfaceC7738q m10258c2 = AbstractC6093a.m10258c(mo483j2, (InterfaceC5042c) m8497O);
                    boolean m8183c2 = m8183c(interfaceC5122Z);
                    C1519c c1519c2 = f19761e;
                    interfaceC5122Z2 = interfaceC5122Z;
                    double d102 = d8;
                    C5155q c5155q52 = c5155q2;
                    int i142 = i9;
                    InterfaceC7738q m6855a2 = AbstractC3689m.m6855a(AbstractC10102f.m16047N(AbstractC3682f.m6848a(m10258c2, m8183c2, c1519c2, 0.0f, c5155q52, 384, 4), c1519c2), interfaceC5040a, interfaceC5040a2, !((Boolean) interfaceC5122Z5.getValue()).booleanValue(), c5155q, i142 & 1008, 0);
                    StringBuilder sb2 = new StringBuilder("Resume ");
                    String str92 = c0799b.f2862b;
                    sb2.append(str92);
                    InterfaceC7738q m10181g2 = AbstractC6065a.m10181g(m6855a2, sb2.toString(), null, "Manage Continue Watching", interfaceC5040a2, interfaceC5040a, 37);
                    long j142 = ((C4370i0) c5155q.m8530l(c5115v0)).f16785r;
                    C2792A c2792a22 = AbstractC10513V.f44630a;
                    InterfaceC7738q m10176b4 = AbstractC6065a.m10176b(m10181g2, j142, c2792a22);
                    C7730i c7730i2 = C7723b.f31599m;
                    InterfaceC0997J m587e4 = AbstractC0254s.m587e(c7730i2, false);
                    int i152 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n6 = c5155q.m8533n();
                    InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q, m10176b4);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                    }
                    C1386i c1386i22 = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i22, c5155q, m587e4);
                    C1386i c1386i32 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i32, c5155q, m8533n6);
                    c1386i = C1390k.f4896g;
                    if (c5155q.f20739O) {
                    }
                    AbstractC10303E.m16437A(i152, c5155q, i152, c1386i);
                    C1386i c1386i42 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i42, c5155q, m13360c6);
                    C6076b c6076b2 = C6076b.f24403a;
                    FillElement fillElement2 = AbstractC6079e.f24408c;
                    String str102 = str4;
                    AbstractC7585p.m13184c(c0799b.f2863c, null, fillElement2, new C7730i(0.0f, -0.45f), C1029i.f3679a, c5155q, 1573296, 3992);
                    Float valueOf2 = Float.valueOf(0.0f);
                    long j152 = C10548x.f44714b;
                    AbstractC0254s.m583a(AbstractC6065a.m10175a(fillElement2, C2792A.m5114t(new C0911j[]{new C0911j(valueOf2, new C10548x(C10548x.m17061c(0.94f, j152))), new C0911j(Float.valueOf(0.5f), new C10548x(C10548x.m17061c(((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? 0.68f : 0.78f, j152))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? 0.1f : 0.35f, j152)))}, 0.0f, 0.0f, 14)), c5155q, 0);
                    float f92 = 18;
                    float f102 = 72;
                    float f112 = 12;
                    InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n, f92, f112, f102, 0.0f, 8);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                    i10 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n22 = c5155q.m8533n();
                    InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m10201l2);
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                    }
                    AbstractC5157r.m8579d0(c1386i22, c5155q, m589b2);
                    AbstractC5157r.m8579d0(c1386i32, c5155q, m8533n22);
                    if (!c5155q.f20739O) {
                    }
                    AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
                    AbstractC5157r.m8579d0(c1386i42, c5155q, m13360c22);
                    C11428g m7655q2 = AbstractC4587d.m7655q();
                    String str112 = "Details for " + str102;
                    c5155q.m8506Y(-1633490746);
                    m8497O2 = c5155q.m8497O();
                    if (m8497O2 == c5112u) {
                    }
                    c5155q.m8536q(false);
                    int i162 = i142 >> 3;
                    int i172 = (i162 & 896) | 100884480;
                    int i182 = i142 >> 6;
                    int i192 = i142 & 3670016;
                    int i202 = i172 | (i182 & 7168) | i192;
                    InterfaceC5122Z interfaceC5122Z62 = interfaceC5122Z3;
                    m8184d(m7655q2, str5, interfaceC5040a3, c10257p, null, c10257p3, c10257p2, (InterfaceC5042c) m8497O2, AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, 8, 0.0f, 11), c5155q, i202);
                    c5155q3 = c5155q;
                    c5155q3.m8506Y(-244262170);
                    if (str2 != null) {
                    }
                    c5155q3.m8536q(false);
                    c5155q3.m8536q(true);
                    float f122 = 42;
                    float f132 = 14;
                    InterfaceC7738q m10200k2 = AbstractC6075a.m10200k(fillElement2, f92, f122, f102, f132);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f809d, C7723b.f31611y, c5155q3, 6);
                    i11 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n32 = c5155q3.m8533n();
                    InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q3, m10200k2);
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                    }
                    AbstractC5157r.m8579d0(c1386i22, c5155q3, m591a2);
                    AbstractC5157r.m8579d0(c1386i32, c5155q3, m8533n32);
                    if (!c5155q3.f20739O) {
                    }
                    AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i);
                    AbstractC5157r.m8579d0(c1386i42, c5155q3, m13360c32);
                    if (str3 != null) {
                    }
                    str6 = null;
                    c5155q3.m8506Y(1671916662);
                    if (set.contains(EnumC2795B.f9865v)) {
                    }
                    c5155q3.m8536q(false);
                    String m8444o22 = str6 == null ? AbstractC5147m.m8444o("Ep ", AbstractC0802E.m1836b(d102), " · ", str6) : AbstractC5147m.m8427F("Ep ", AbstractC0802E.m1836b(d102));
                    long j1722 = C10548x.f44717e;
                    AbstractC4237E3.m7395b(m8444o22, AbstractC6075a.m10201l(c7735n, 0.0f, 2, 0.0f, 0.0f, 13), C10548x.m17061c(0.72f, j1722), AbstractC3488b.m6368I(13), null, null, 0L, null, AbstractC3488b.m6368I(16), 2, false, 1, 0, null, null, c5155q, 3504, 3126, 119792);
                    c5155q.m8536q(true);
                    C11428g m8117w22 = AbstractC4881d.m8117w();
                    String str1222 = "Remove " + str102 + " from Continue watching";
                    c5155q.m8506Y(-1633490746);
                    m8497O3 = c5155q.m8497O();
                    if (m8497O3 == c5112u) {
                    }
                    c5155q.m8536q(false);
                    m8184d(m8117w22, str1222, interfaceC5040a4, c10257p3, c10257p, null, c10257p2, (InterfaceC5042c) m8497O3, AbstractC6075a.m10201l(c6076b2.mo590a(c7735n, C7723b.f31601o), 0.0f, 10, f112, 0.0f, 9), c5155q, (i182 & 896) | 199680 | (i162 & 57344) | i192);
                    c5155q.m8506Y(1605029069);
                    if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    }
                    c5155q4.m8536q(false);
                    InterfaceC7738q m10176b322 = AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c6076b2.mo590a(c7735n, C7723b.f31605s), 1.0f), 5), C10548x.m17061c(0.2f, j1722), c2792a);
                    InterfaceC0997J m587e322 = AbstractC0254s.m587e(c7730i2, false);
                    i12 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n522 = c5155q4.m8533n();
                    InterfaceC7738q m13360c522 = AbstractC7739r.m13360c(c5155q4, m10176b322);
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                    }
                    AbstractC5157r.m8579d0(c1386i22, c5155q4, m587e322);
                    AbstractC5157r.m8579d0(c1386i32, c5155q4, m8533n522);
                    if (!c5155q4.f20739O) {
                    }
                    AbstractC10303E.m16437A(i12, c5155q4, i12, c1386i);
                    AbstractC5157r.m8579d0(c1386i42, c5155q4, m13360c522);
                    m1834c = c0799b.m1834c();
                    if (m1834c < 0.04f) {
                    }
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c7735n, m1834c), 1.0f), j9, c2792a), c5155q4, 0);
                    c5155q4.m8536q(true);
                    AbstractC0254s.m583a(AbstractC10102f.m16044K(c6076b2.m10202b(), 1, C10548x.m17061c(0.08f, j1722), c1519c2), c5155q4, 0);
                    c5155q4.m8536q(true);
                }
            }
            str = null;
            j8 = c0799b.f2869i;
            if (j8 > 0) {
            }
            str2 = null;
            InterfaceC7738q m10216g22 = AbstractC6079e.m10216g(AbstractC6079e.m10225p(interfaceC7738q, f19759c), f19760d);
            c5155q2.m8506Y(1167171228);
            if (m18591b == null) {
            }
            c5155q2.m8536q(z8);
            InterfaceC7738q mo483j22 = m10216g22.mo483j(m10266a);
            c5155q2.m8506Y(-1633490746);
            if ((i9 & 234881024) == 67108864) {
            }
            m8497O = c5155q2.m8497O();
            if (!z9) {
            }
            m8497O = new C3927o(3, interfaceC5042c2, interfaceC5122Z);
            c5155q2.m8525i0(m8497O);
            c5155q2.m8536q(false);
            InterfaceC7738q m10258c22 = AbstractC6093a.m10258c(mo483j22, (InterfaceC5042c) m8497O);
            boolean m8183c22 = m8183c(interfaceC5122Z);
            C1519c c1519c22 = f19761e;
            interfaceC5122Z2 = interfaceC5122Z;
            double d1022 = d8;
            C5155q c5155q522 = c5155q2;
            int i1422 = i9;
            InterfaceC7738q m6855a22 = AbstractC3689m.m6855a(AbstractC10102f.m16047N(AbstractC3682f.m6848a(m10258c22, m8183c22, c1519c22, 0.0f, c5155q522, 384, 4), c1519c22), interfaceC5040a, interfaceC5040a2, !((Boolean) interfaceC5122Z5.getValue()).booleanValue(), c5155q, i1422 & 1008, 0);
            StringBuilder sb22 = new StringBuilder("Resume ");
            String str922 = c0799b.f2862b;
            sb22.append(str922);
            InterfaceC7738q m10181g22 = AbstractC6065a.m10181g(m6855a22, sb22.toString(), null, "Manage Continue Watching", interfaceC5040a2, interfaceC5040a, 37);
            long j1422 = ((C4370i0) c5155q.m8530l(c5115v0)).f16785r;
            C2792A c2792a222 = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b42 = AbstractC6065a.m10176b(m10181g22, j1422, c2792a222);
            C7730i c7730i22 = C7723b.f31599m;
            InterfaceC0997J m587e42 = AbstractC0254s.m587e(c7730i22, false);
            int i1522 = c5155q.f20740P;
            InterfaceC5142j0 m8533n62 = c5155q.m8533n();
            InterfaceC7738q m13360c62 = AbstractC7739r.m13360c(c5155q, m10176b42);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j22 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            C1386i c1386i222 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i222, c5155q, m587e42);
            C1386i c1386i322 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i322, c5155q, m8533n62);
            c1386i = C1390k.f4896g;
            if (c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i1522, c5155q, i1522, c1386i);
            C1386i c1386i422 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i422, c5155q, m13360c62);
            C6076b c6076b22 = C6076b.f24403a;
            FillElement fillElement22 = AbstractC6079e.f24408c;
            String str1022 = str4;
            AbstractC7585p.m13184c(c0799b.f2863c, null, fillElement22, new C7730i(0.0f, -0.45f), C1029i.f3679a, c5155q, 1573296, 3992);
            Float valueOf22 = Float.valueOf(0.0f);
            long j1522 = C10548x.f44714b;
            AbstractC0254s.m583a(AbstractC6065a.m10175a(fillElement22, C2792A.m5114t(new C0911j[]{new C0911j(valueOf22, new C10548x(C10548x.m17061c(0.94f, j1522))), new C0911j(Float.valueOf(0.5f), new C10548x(C10548x.m17061c(((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? 0.68f : 0.78f, j1522))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? 0.1f : 0.35f, j1522)))}, 0.0f, 0.0f, 14)), c5155q, 0);
            float f922 = 18;
            float f1022 = 72;
            float f1122 = 12;
            InterfaceC7738q m10201l22 = AbstractC6075a.m10201l(c7735n, f922, f1122, f1022, 0.0f, 8);
            C0265x0 m589b22 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n222 = c5155q.m8533n();
            InterfaceC7738q m13360c222 = AbstractC7739r.m13360c(c5155q, m10201l22);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            AbstractC5157r.m8579d0(c1386i222, c5155q, m589b22);
            AbstractC5157r.m8579d0(c1386i322, c5155q, m8533n222);
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            AbstractC5157r.m8579d0(c1386i422, c5155q, m13360c222);
            C11428g m7655q22 = AbstractC4587d.m7655q();
            String str1122 = "Details for " + str1022;
            c5155q.m8506Y(-1633490746);
            m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
            }
            c5155q.m8536q(false);
            int i1622 = i1422 >> 3;
            int i1722 = (i1622 & 896) | 100884480;
            int i1822 = i1422 >> 6;
            int i1922 = i1422 & 3670016;
            int i2022 = i1722 | (i1822 & 7168) | i1922;
            InterfaceC5122Z interfaceC5122Z622 = interfaceC5122Z3;
            m8184d(m7655q22, str5, interfaceC5040a3, c10257p, null, c10257p3, c10257p2, (InterfaceC5042c) m8497O2, AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, 8, 0.0f, 11), c5155q, i2022);
            c5155q3 = c5155q;
            c5155q3.m8506Y(-244262170);
            if (str2 != null) {
            }
            c5155q3.m8536q(false);
            c5155q3.m8536q(true);
            float f1222 = 42;
            float f1322 = 14;
            InterfaceC7738q m10200k22 = AbstractC6075a.m10200k(fillElement22, f922, f1222, f1022, f1322);
            C0181A m591a22 = AbstractC0266y.m591a(AbstractC0240l.f809d, C7723b.f31611y, c5155q3, 6);
            i11 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n322 = c5155q3.m8533n();
            InterfaceC7738q m13360c322 = AbstractC7739r.m13360c(c5155q3, m10200k22);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
            }
            AbstractC5157r.m8579d0(c1386i222, c5155q3, m591a22);
            AbstractC5157r.m8579d0(c1386i322, c5155q3, m8533n322);
            if (!c5155q3.f20739O) {
            }
            AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i);
            AbstractC5157r.m8579d0(c1386i422, c5155q3, m13360c322);
            if (str3 != null) {
            }
            str6 = null;
            c5155q3.m8506Y(1671916662);
            if (set.contains(EnumC2795B.f9865v)) {
            }
            c5155q3.m8536q(false);
            String m8444o222 = str6 == null ? AbstractC5147m.m8444o("Ep ", AbstractC0802E.m1836b(d1022), " · ", str6) : AbstractC5147m.m8427F("Ep ", AbstractC0802E.m1836b(d1022));
            long j17222 = C10548x.f44717e;
            AbstractC4237E3.m7395b(m8444o222, AbstractC6075a.m10201l(c7735n, 0.0f, 2, 0.0f, 0.0f, 13), C10548x.m17061c(0.72f, j17222), AbstractC3488b.m6368I(13), null, null, 0L, null, AbstractC3488b.m6368I(16), 2, false, 1, 0, null, null, c5155q, 3504, 3126, 119792);
            c5155q.m8536q(true);
            C11428g m8117w222 = AbstractC4881d.m8117w();
            String str12222 = "Remove " + str1022 + " from Continue watching";
            c5155q.m8506Y(-1633490746);
            m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
            }
            c5155q.m8536q(false);
            m8184d(m8117w222, str12222, interfaceC5040a4, c10257p3, c10257p, null, c10257p2, (InterfaceC5042c) m8497O3, AbstractC6075a.m10201l(c6076b22.mo590a(c7735n, C7723b.f31601o), 0.0f, 10, f1122, 0.0f, 9), c5155q, (i1822 & 896) | 199680 | (i1622 & 57344) | i1922);
            c5155q.m8506Y(1605029069);
            if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
            }
            c5155q4.m8536q(false);
            InterfaceC7738q m10176b3222 = AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c6076b22.mo590a(c7735n, C7723b.f31605s), 1.0f), 5), C10548x.m17061c(0.2f, j17222), c2792a);
            InterfaceC0997J m587e3222 = AbstractC0254s.m587e(c7730i22, false);
            i12 = c5155q4.f20740P;
            InterfaceC5142j0 m8533n5222 = c5155q4.m8533n();
            InterfaceC7738q m13360c5222 = AbstractC7739r.m13360c(c5155q4, m10176b3222);
            c5155q4.m8513c0();
            if (c5155q4.f20739O) {
            }
            AbstractC5157r.m8579d0(c1386i222, c5155q4, m587e3222);
            AbstractC5157r.m8579d0(c1386i322, c5155q4, m8533n5222);
            if (!c5155q4.f20739O) {
            }
            AbstractC10303E.m16437A(i12, c5155q4, i12, c1386i);
            AbstractC5157r.m8579d0(c1386i422, c5155q4, m13360c5222);
            m1834c = c0799b.m1834c();
            if (m1834c < 0.04f) {
            }
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c7735n, m1834c), 1.0f), j9, c2792a), c5155q4, 0);
            c5155q4.m8536q(true);
            AbstractC0254s.m583a(AbstractC10102f.m16044K(c6076b22.m10202b(), 1, C10548x.m17061c(0.08f, j17222), c1519c22), c5155q4, 0);
            c5155q4.m8536q(true);
        }
        C5154p0 m8541v = c5155q4.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, c10257p, c10257p2, interfaceC5042c, interfaceC5042c2, interfaceC7738q, i8) { // from class: V4.f1

                /* renamed from: n */
                public final /* synthetic */ InterfaceC5040a f20042n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5040a f20043o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5040a f20044p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5040a f20045q;

                /* renamed from: r */
                public final /* synthetic */ C10257p f20046r;

                /* renamed from: s */
                public final /* synthetic */ C10257p f20047s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5042c f20048t;

                /* renamed from: u */
                public final /* synthetic */ InterfaceC5042c f20049u;

                /* renamed from: v */
                public final /* synthetic */ InterfaceC7738q f20050v;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(12582913);
                    InterfaceC5042c interfaceC5042c3 = this.f20049u;
                    InterfaceC7738q interfaceC7738q2 = this.f20050v;
                    AbstractC4925I1.m8182b(C0799B.this, this.f20042n, this.f20043o, this.f20044p, this.f20045q, this.f20046r, this.f20047s, this.f20048t, interfaceC5042c3, interfaceC7738q2, (C5155q) obj2, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: c */
    public static final boolean m8183c(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: d */
    public static final void m8184d(final C11428g c11428g, final String str, final InterfaceC5040a interfaceC5040a, final C10257p c10257p, final C10257p c10257p2, final C10257p c10257p3, final C10257p c10257p4, final InterfaceC5042c interfaceC5042c, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        String str2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1711392247);
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8520g(c11428g) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            str2 = str;
            i9 |= c5155q2.m8520g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q2.m8520g(c10257p) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q2.m8520g(c10257p2) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q2.m8520g(c10257p3) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i9 |= c5155q2.m8520g(c10257p4) ? 1048576 : 524288;
        }
        if ((12582912 & i8) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5042c) ? 8388608 : 4194304;
        }
        if ((100663296 & i8) == 0) {
            i9 |= c5155q2.m8520g(interfaceC7738q) ? 67108864 : 33554432;
        }
        if ((38347923 & i9) == 38347922 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            InterfaceC7738q m10257b = AbstractC6093a.m10257b(AbstractC6079e.m10221l(interfaceC7738q, 30), c10257p);
            c5155q2.m8506Y(-1633490746);
            boolean z8 = (29360128 & i9) == 8388608;
            Object m8497O2 = c5155q2.m8497O();
            if (z8 || m8497O2 == c5112u) {
                m8497O2 = new C3927o(6, interfaceC5042c, interfaceC5122Z);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10258c = AbstractC6093a.m10258c(m10257b, (InterfaceC5042c) m8497O2);
            c5155q2.m8506Y(-1746271574);
            boolean z9 = ((458752 & i9) == 131072) | ((57344 & i9) == 16384) | ((3670016 & i9) == 1048576);
            Object m8497O3 = c5155q2.m8497O();
            if (z9 || m8497O3 == c5112u) {
                m8497O3 = new C3781G2(c10257p2, c10257p3, c10257p4, 1);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10258c, (InterfaceC5042c) m8497O3);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            C1522f c1522f = AbstractC1523g.f5359a;
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6848a(m10269b, booleanValue, c1522f, AbstractC3682f.f13376f, c5155q2, 3072, 0), c1522f), C10548x.m17061c(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 0.75f : 0.55f, C10548x.f44714b), AbstractC10513V.f44630a), false, null, new C3220h(0), interfaceC5040a, 3);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10179e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC4239F0.m7398b(c11428g, str2, AbstractC6079e.m10221l(C7735n.f31624m, 17), C10548x.f44717e, c5155q2, (i9 & 14) | 3456 | (i9 & 112), 0);
            c5155q2 = c5155q2;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: V4.g1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    C11428g c11428g2 = C11428g.this;
                    InterfaceC5042c interfaceC5042c2 = interfaceC5042c;
                    InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
                    AbstractC4925I1.m8184d(c11428g2, str, interfaceC5040a, c10257p, c10257p2, c10257p3, c10257p4, interfaceC5042c2, interfaceC7738q2, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0135 A[LOOP:0: B:58:0x012f->B:60:0x0135, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b6 A[LOOP:1: B:76:0x01b4->B:77:0x01b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0180 A[LOOP:2: B:81:0x017e->B:82:0x0180, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a4  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8185e(List list, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, boolean z8, InterfaceC5040a interfaceC5040a, String str, C5155q c5155q, int i8, int i9) {
        InterfaceC5040a interfaceC5040a2;
        int i10;
        String str2;
        Object m8497O;
        Object obj;
        int i11;
        C0799B c0799b;
        Iterator it;
        boolean m8520g;
        Object m8497O2;
        boolean m8520g2;
        int size;
        boolean m8520g3;
        int size2;
        int i12;
        Object m507h;
        InterfaceC5040a interfaceC5040a3;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(list, "history");
        AbstractC5444k.m9028h(interfaceC5042c, "onResume");
        AbstractC5444k.m9028h(interfaceC5042c2, "onOpenDetails");
        c5155q.m8509a0(949073205);
        int i13 = (c5155q.m8524i(list) ? 4 : 2) | i8 | (c5155q.m8524i(interfaceC5042c) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c2) ? 256 : 128);
        if ((i8 & 3072) == 0) {
            i13 |= c5155q.m8522h(z8) ? 2048 : 1024;
        }
        int i14 = i9 & 16;
        if (i14 != 0) {
            i10 = i13 | 24576;
            interfaceC5040a2 = interfaceC5040a;
        } else {
            interfaceC5040a2 = interfaceC5040a;
            i10 = i13 | (c5155q.m8524i(interfaceC5040a2) ? 16384 : 8192);
        }
        int i15 = i9 & 32;
        if (i15 != 0) {
            i10 |= 196608;
        } else if ((196608 & i8) == 0) {
            str2 = str;
            i10 |= c5155q.m8520g(str2) ? 131072 : 65536;
            if ((74899 & i10) == 74898 || !c5155q.m8487E()) {
                if (i14 != 0) {
                    interfaceC5040a2 = null;
                }
                String str3 = i15 == 0 ? "Continue watching" : str2;
                c5155q.m8506Y(1849434622);
                m8497O = c5155q.m8497O();
                obj = C5145l.f20694a;
                C5112U c5112u = C5112U.f20651r;
                if (m8497O == obj) {
                    m8497O = AbstractC5157r.m8564S(null, c5112u);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                i11 = 0;
                c5155q.m8536q(false);
                c0799b = (C0799B) interfaceC5122Z.getValue();
                c5155q.m8506Y(1526299356);
                if (c0799b != null) {
                    c5155q.m8506Y(5004770);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8497O3 == obj) {
                        m8497O3 = new C4770F(6, interfaceC5122Z);
                        c5155q.m8525i0(m8497O3);
                    }
                    InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O3;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1633490746);
                    boolean m8524i = ((i10 & 896) == 256) | c5155q.m8524i(c0799b);
                    Object m8497O4 = c5155q.m8497O();
                    if (m8524i || m8497O4 == obj) {
                        m8497O4 = new C4932M(interfaceC5042c2, c0799b, 1);
                        c5155q.m8525i0(m8497O4);
                    }
                    c5155q.m8536q(false);
                    AbstractC3838V0.m7059a(c0799b, interfaceC5040a4, (InterfaceC5040a) m8497O4, c5155q, 48);
                }
                c5155q.m8536q(false);
                List list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((C0799B) it.next()).f2861a));
                }
                c5155q.m8506Y(5004770);
                m8520g = c5155q.m8520g(arrayList);
                m8497O2 = c5155q.m8497O();
                if (!m8520g || m8497O2 == obj) {
                    m8497O2 = AbstractC5157r.m8562Q(0);
                    c5155q.m8525i0(m8497O2);
                }
                C5130d0 c5130d0 = (C5130d0) m8497O2;
                c5155q.m8536q(false);
                c5155q.m8506Y(5004770);
                m8520g2 = c5155q.m8520g(arrayList);
                Object m8497O5 = c5155q.m8497O();
                Object obj2 = m8497O5;
                if (!m8520g2 || m8497O5 == obj) {
                    size = list.size();
                    ArrayList arrayList2 = new ArrayList(size);
                    while (i11 < size) {
                        arrayList2.add(new C3699w());
                        i11++;
                        size = size;
                    }
                    c5155q.m8525i0(arrayList2);
                    obj2 = arrayList2;
                }
                List list3 = (List) obj2;
                c5155q.m8536q(false);
                c5155q.m8506Y(5004770);
                m8520g3 = c5155q.m8520g(arrayList);
                Object m8497O6 = c5155q.m8497O();
                Object obj3 = m8497O6;
                if (!m8520g3 || m8497O6 == obj) {
                    size2 = list.size();
                    ArrayList arrayList3 = new ArrayList(size2);
                    i12 = 0;
                    while (i12 < size2) {
                        arrayList3.add(new C10257p());
                        i12++;
                        size2 = size2;
                    }
                    c5155q.m8525i0(arrayList3);
                    obj3 = arrayList3;
                }
                List list4 = (List) obj3;
                m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
                if (m507h == obj) {
                    m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                    c5155q.m8525i0(m507h);
                }
                c5155q.m8536q(false);
                String str4 = str3;
                interfaceC5040a3 = interfaceC5040a2;
                m8191k(AbstractC6929b.m12224b(-683312372, new C5006p1(str4, list, list4, c5130d0, interfaceC5040a3, list3, interfaceC5042c, interfaceC5042c2, z8, (InterfaceC5122Z) m507h, interfaceC5122Z), c5155q), c5155q, 6);
                str2 = str4;
            } else {
                c5155q.m8500S();
                interfaceC5040a3 = interfaceC5040a2;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3943r0(list, interfaceC5042c, interfaceC5042c2, z8, interfaceC5040a3, str2, i8, i9);
                return;
            }
            return;
        }
        str2 = str;
        if ((74899 & i10) == 74898) {
        }
        if (i14 != 0) {
        }
        if (i15 == 0) {
        }
        c5155q.m8506Y(1849434622);
        m8497O = c5155q.m8497O();
        obj = C5145l.f20694a;
        C5112U c5112u2 = C5112U.f20651r;
        if (m8497O == obj) {
        }
        InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
        i11 = 0;
        c5155q.m8536q(false);
        c0799b = (C0799B) interfaceC5122Z2.getValue();
        c5155q.m8506Y(1526299356);
        if (c0799b != null) {
        }
        c5155q.m8536q(false);
        List list22 = list;
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list22, 10));
        it = list22.iterator();
        while (it.hasNext()) {
        }
        c5155q.m8506Y(5004770);
        m8520g = c5155q.m8520g(arrayList4);
        m8497O2 = c5155q.m8497O();
        if (!m8520g) {
        }
        m8497O2 = AbstractC5157r.m8562Q(0);
        c5155q.m8525i0(m8497O2);
        C5130d0 c5130d02 = (C5130d0) m8497O2;
        c5155q.m8536q(false);
        c5155q.m8506Y(5004770);
        m8520g2 = c5155q.m8520g(arrayList4);
        Object m8497O52 = c5155q.m8497O();
        Object obj22 = m8497O52;
        if (!m8520g2) {
        }
        size = list.size();
        ArrayList arrayList22 = new ArrayList(size);
        while (i11 < size) {
        }
        c5155q.m8525i0(arrayList22);
        obj22 = arrayList22;
        List list32 = (List) obj22;
        c5155q.m8536q(false);
        c5155q.m8506Y(5004770);
        m8520g3 = c5155q.m8520g(arrayList4);
        Object m8497O62 = c5155q.m8497O();
        Object obj32 = m8497O62;
        if (!m8520g3) {
        }
        size2 = list.size();
        ArrayList arrayList32 = new ArrayList(size2);
        i12 = 0;
        while (i12 < size2) {
        }
        c5155q.m8525i0(arrayList32);
        obj32 = arrayList32;
        List list42 = (List) obj32;
        m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h == obj) {
        }
        c5155q.m8536q(false);
        String str42 = str3;
        interfaceC5040a3 = interfaceC5040a2;
        m8191k(AbstractC6929b.m12224b(-683312372, new C5006p1(str42, list, list42, c5130d02, interfaceC5040a3, list32, interfaceC5042c, interfaceC5042c2, z8, (InterfaceC5122Z) m507h, interfaceC5122Z2), c5155q), c5155q, 6);
        str2 = str42;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x01d9, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r5.m8497O(), java.lang.Integer.valueOf(r12)) == false) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8186f(Media media, String str, String str2, int i8, int i9, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C10257p c10257p, C5155q c5155q, int i10) {
        C0799B c0799b;
        float f8;
        C0799B c0799b2;
        C5155q c5155q2;
        float f9;
        C1388j c1388j;
        boolean z8;
        ?? r3;
        boolean z9;
        C1388j c1388j2;
        C1386i c1386i;
        String str3;
        C5155q c5155q3;
        int i11;
        boolean z10;
        boolean z11;
        int i12 = i8;
        C5155q c5155q4 = c5155q;
        c5155q4.m8509a0(279593812);
        int i13 = i10 | (c5155q4.m8524i(media) ? 4 : 2) | (c5155q4.m8520g(str) ? 32 : 16) | (c5155q4.m8520g(str2) ? 256 : 128) | (c5155q4.m8516e(i12) ? 2048 : 1024) | (c5155q4.m8516e(i9) ? 16384 : 8192) | (c5155q4.m8524i(interfaceC5042c) ? 131072 : 65536) | (c5155q4.m8524i(interfaceC5042c2) ? 1048576 : 524288);
        if ((i13 & 38347923) == 38347922 && c5155q4.m8487E()) {
            c5155q4.m8500S();
            c5155q3 = c5155q4;
            i11 = i9;
        } else {
            C0812O c0812o = C0812O.f2913a;
            C0799B m1853i = C0812O.m1853i(media.getId());
            String description = media.getDescription();
            c5155q4.m8506Y(5004770);
            boolean m8520g = c5155q4.m8520g(description);
            Object m8497O = c5155q4.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8520g || m8497O == c5112u) {
                String description2 = media.getDescription();
                m8497O = description2 != null ? AbstractC7049p.m12333E1(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC8939a.m14907a("<[^>]*>").m12327g(description2, ""), "&amp;", "&", false), "&quot;", "\"", false)).toString() : null;
                if (m8497O == null) {
                    m8497O = "";
                }
                c5155q4.m8525i0(m8497O);
            }
            String str4 = (String) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q4, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q4.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h;
            c5155q4.m8536q(false);
            boolean m6843e = ((C3679c) c5155q4.m8530l(AbstractC3682f.f13371a)).m6843e();
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c0799b = m1853i;
                f8 = 0.0f;
            } else {
                c0799b = m1853i;
                f8 = 0.26f;
            }
            c5155q4.m8506Y(-1893234665);
            if (m6843e) {
                c0799b2 = c0799b;
                c5155q2 = c5155q4;
            } else {
                c0799b2 = c0799b;
                c5155q2 = c5155q;
                f8 = ((Number) AbstractC11371g.m18591b(f8, null, "tv-hero-dim", c5155q, 3072, 22).getValue()).floatValue();
            }
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q2, false);
            if (m507h2 == c5112u) {
                m507h2 = AbstractC10303E.m16463q(c5155q2);
            }
            C0013n c0013n = (C0013n) m507h2;
            c5155q2.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10218i = AbstractC6079e.m10218i(AbstractC6079e.m10214e(c7735n, 1.0f), 284, 0.0f, 2);
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C4785j(5, interfaceC5122Z);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10189a = AbstractC6073h.m10189a(AbstractC6093a.m10258c(m10218i, (InterfaceC5042c) m8497O2), c0013n, (InterfaceC11657a0) c5155q2.m8530l(AbstractC6073h.f24371a));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i14 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10189a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j3 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j3);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q2.f20739O) {
                f9 = f8;
            } else {
                f9 = f8;
            }
            AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i4);
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c);
            C6076b c6076b = C6076b.f24403a;
            int i15 = i13 & 14;
            C0799B c0799b3 = c0799b2;
            float f10 = f9;
            AbstractC3780G1.m7004T(media, c6076b.m10202b(), 0, 62, str, c5155q2, i15 | 3072 | ((i13 << 9) & 57344));
            boolean z12 = c5155q2.m8530l(AbstractC7501g.f30946a) != null;
            c5155q2.m8506Y(1385165978);
            C2792A c2792a = AbstractC10513V.f44630a;
            if (f10 <= 0.0f || !z12) {
                c1388j = c1388j3;
                z8 = false;
            } else {
                c1388j = c1388j3;
                z8 = false;
                AbstractC0254s.m583a(AbstractC6065a.m10176b(c6076b.m10202b(), C10548x.m17061c(f10, C10548x.f44714b), c2792a), c5155q2, 0);
            }
            c5155q2.m8536q(z8);
            InterfaceC7738q m10202b = c6076b.m10202b();
            c5155q2.m8506Y(1849434622);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = C5035z0.f20439p;
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            boolean z13 = z12;
            AbstractC0254s.m583a(AbstractC7501g.m13014c(m10202b, new C6365P(4), (InterfaceC5042c) m8497O3), c5155q2, 0);
            InterfaceC7738q m10202b2 = c6076b.m10202b();
            c5155q2.m8506Y(1849434622);
            Object m8497O4 = c5155q2.m8497O();
            if (m8497O4 == c5112u) {
                m8497O4 = C5035z0.f20440q;
                c5155q2.m8525i0(m8497O4);
            }
            c5155q2.m8536q(false);
            AbstractC0254s.m583a(AbstractC7501g.m13014c(m10202b2, new C6365P(4), (InterfaceC5042c) m8497O4), c5155q2, 0);
            C7730i c7730i = C7723b.f31605s;
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10225p(c6076b.mo590a(c7735n, c7730i), 300), 104);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            C1388j c1388j4 = c1388j;
            AbstractC0254s.m583a(AbstractC6065a.m10175a(m10216g, C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.13f, ((C4370i0) c5155q2.m8530l(c5115v0)).f16768a)), new C10548x(C10548x.f44720h)), 0L, 0.0f, 14)), c5155q2, 0);
            c5155q2.m8506Y(1385223835);
            if (f10 <= 0.0f || z13) {
                r3 = 0;
            } else {
                r3 = 0;
                AbstractC0254s.m583a(AbstractC6065a.m10176b(c6076b.m10202b(), C10548x.m17061c(f10, C10548x.f44714b), c2792a), c5155q2, 0);
            }
            c5155q2.m8536q(r3);
            AbstractC3780G1.m7029j(c6076b.m10202b(), c5155q2, r3);
            InterfaceC7738q m10257b = AbstractC6093a.m10257b(AbstractC6075a.m10201l(c6076b.m10202b(), 0.0f, 66, 0.0f, 0.0f, 13), c10257p);
            c5155q2.m8506Y(5004770);
            Object m8497O5 = c5155q2.m8497O();
            if (m8497O5 == c5112u) {
                z9 = false;
                m8497O5 = new C4970d1(interfaceC5042c3, false ? 1 : 0);
                c5155q2.m8525i0(m8497O5);
            } else {
                z9 = false;
            }
            c5155q2.m8536q(z9);
            InterfaceC7738q m10258c = AbstractC6093a.m10258c(m10257b, (InterfaceC5042c) m8497O5);
            c5155q2.m8506Y(-1633490746);
            boolean z14 = ((i13 & 3670016) == 1048576) | ((i13 & 57344) == 16384);
            Object m8497O6 = c5155q2.m8497O();
            if (z14 || m8497O6 == c5112u) {
                m8497O6 = new C4903B0(i9, interfaceC5042c2, 2);
                c5155q2.m8525i0(m8497O6);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10258c, (InterfaceC5042c) m8497O6);
            String str5 = "Open " + media.getTitle().getPreferred();
            c5155q2.m8506Y(-1633490746);
            boolean m8524i = ((i13 & 458752) == 131072) | c5155q2.m8524i(media);
            Object m8497O7 = c5155q2.m8497O();
            if (m8524i || m8497O7 == c5112u) {
                m8497O7 = new C4161k0(interfaceC5042c, media, 5);
                c5155q2.m8525i0(m8497O7);
            }
            c5155q2.m8536q(false);
            AbstractC0254s.m583a(AbstractC6065a.m10178d(m10269b, c0013n, null, false, str5, null, (InterfaceC5040a) m8497O7, 20), c5155q2, 0);
            float f11 = f19757a;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10225p(c6076b.mo590a(c7735n, C7723b.f31602p), 430), f11, 58, 0.0f, 0.0f, 12);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i16 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c1388j2 = c1388j4;
                c5155q2.m8532m(c1388j2);
            } else {
                c1388j2 = c1388j4;
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i16))) {
                c1386i = c1386i4;
                AbstractC10303E.m16437A(i16, c5155q2, i16, c1386i);
            } else {
                c1386i = c1386i4;
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c2);
            C7729h c7729h = C7723b.f31609w;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(9), c7729h, c5155q2, 54);
            int i17 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, c7735n);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n3);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i17))) {
                AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c3);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n, 3), 18), AbstractC1523g.f5359a), ((C4370i0) c5155q2.m8530l(c5115v0)).f16768a, c2792a), c5155q2, 0);
            c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24547a);
            String m8442m = AbstractC5147m.m8442m(((Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b)).getResources().getString(R.string.brand_name), " Featured");
            long j8 = C10548x.f44717e;
            C1388j c1388j5 = c1388j2;
            C5155q c5155q5 = c5155q2;
            AbstractC4237E3.m7395b(m8442m, null, C10548x.m17061c(0.78f, j8), AbstractC3488b.m6368I(11), C4871t.f19475v, null, AbstractC3488b.m6367H(1.2d), null, 0L, 0, false, 0, 0, null, null, c5155q5, 12782976, 0, 130898);
            c5155q5.m8536q(true);
            AbstractC3488b.m6400i(str2, media.getTitle().getPreferred(), AbstractC6079e.m10216g(AbstractC6079e.m10225p(AbstractC6075a.m10201l(c7735n, 0.0f, 8, 0.0f, 0.0f, 13), 340), 76), c7730i, AbstractC6929b.m12224b(1993763747, new C4120W(4, media), c5155q5), c5155q5, ((i13 >> 6) & 14) | 28032, 0);
            C5155q c5155q6 = c5155q5;
            m8187g(media, c5155q6, i15);
            c5155q6.m8506Y(-847572930);
            if (!AbstractC7049p.m12354c1(str4)) {
                AbstractC4237E3.m7395b(str4, AbstractC6075a.m10201l(AbstractC6079e.m10225p(c7735n, 352), 0.0f, 6, 0.0f, 0.0f, 13), C10548x.m17061c(0.78f, j8), 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, ((C4272L3) c5155q6.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q6, 432, 3120, 55288);
                c5155q6 = c5155q6;
            }
            c5155q6.m8536q(false);
            InterfaceC7738q m11426u = AbstractC6513v.m11426u(AbstractC6075a.m10201l(c7735n, 0.0f, 14, 0.0f, 0.0f, 13), 1.0f - ((f10 / 0.26f) * 0.39999998f));
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(7), c7729h, c5155q6, 54);
            int i18 = c5155q6.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q6.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q6, m11426u);
            c5155q6.m8513c0();
            if (c5155q6.f20739O) {
                c5155q6.m8532m(c1388j5);
            } else {
                c5155q6.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q6, m589b2);
            AbstractC5157r.m8579d0(c1386i3, c5155q6, m8533n4);
            if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i18))) {
                AbstractC10303E.m16437A(i18, c5155q6, i18, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q6, m13360c4);
            C5155q c5155q7 = c5155q6;
            AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), null, AbstractC6079e.m10221l(c7735n, 17), ((C4370i0) c5155q6.m8530l(c5115v0)).f16768a, c5155q7, 432, 0);
            if (c0799b3 == null || (str3 = AbstractC5147m.m8427F("Continue Episode ", AbstractC0802E.m1836b(c0799b3.f2864d))) == null) {
                str3 = "Open to watch";
            }
            AbstractC4237E3.m7395b(str3, null, ((C4370i0) c5155q7.m8530l(c5115v0)).f16768a, AbstractC3488b.m6368I(13), C4871t.f19474u, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 199680, 0, 131026);
            c5155q3 = c5155q;
            c5155q3.m8506Y(-272228743);
            i11 = i9;
            if (i11 > 1) {
                AbstractC4237E3.m7395b("· Left and Right to browse", null, C10548x.m17061c(0.42f, j8), AbstractC3488b.m6368I(12), null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 3462, 0, 131058);
                c5155q3 = c5155q;
            }
            c5155q3.m8536q(false);
            c5155q3.m8536q(true);
            c5155q3.m8536q(true);
            c5155q3.m8506Y(1385413691);
            if (i11 > 1) {
                InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31607u), 0.0f, 0.0f, f11, 30, 3);
                float f12 = 5;
                C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f12), c7729h, c5155q3, 54);
                int i19 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n5 = c5155q3.m8533n();
                InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q3, m10201l2);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8532m(c1388j5);
                } else {
                    c5155q3.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q3, m589b3);
                AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n5);
                if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i19))) {
                    AbstractC10303E.m16437A(i19, c5155q3, i19, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c5);
                c5155q3.m8506Y(86224131);
                int i20 = 0;
                while (i20 < i11) {
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10225p(AbstractC6079e.m10216g(c7735n, 4), i20 == i8 ? 20 : f12), AbstractC1523g.f5359a);
                    c5155q3.m8506Y(86234134);
                    long m17061c = i20 == i8 ? ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16768a : C10548x.m17061c(0.32f, C10548x.f44717e);
                    c5155q3.m8536q(false);
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N, m17061c, c2792a), c5155q3, 0);
                    i20++;
                }
                i12 = i8;
                z10 = true;
                z11 = false;
                c5155q3.m8536q(false);
                c5155q3.m8536q(true);
            } else {
                i12 = i8;
                z10 = true;
                z11 = false;
            }
            c5155q3.m8536q(z11);
            c5155q3.m8536q(z10);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4973e1(media, str, str2, i12, i11, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, c10257p, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* renamed from: g */
    public static final void m8187g(Media media, C5155q c5155q, int i8) {
        String str;
        C7735n c7735n;
        C7729h c7729h;
        C5155q c5155q2;
        C5155q c5155q3;
        C5155q c5155q4 = c5155q;
        c5155q4.m8509a0(-1012433844);
        int i9 = 3;
        if (((i8 | (c5155q4.m8524i(media) ? 4 : 2)) & 3) != 2 || !c5155q4.m8487E()) {
            C1326d m7859A = AbstractC4759u.m7859A();
            Integer averageScore = media.getAverageScore();
            String str2 = "score";
            if (averageScore != null) {
                if (averageScore.intValue() <= 0) {
                    averageScore = null;
                }
                if (averageScore != null) {
                    m7859A.add(new C0911j("score", AbstractC0203L.m511l(averageScore.intValue(), "%")));
                }
            }
            String format = media.getFormat();
            if (format != null) {
                m7859A.add(new C0911j("text", m8195o(format)));
            }
            Integer seasonYear = media.getSeasonYear();
            if (seasonYear == null) {
                FuzzyDate startDate = media.getStartDate();
                seasonYear = startDate != null ? startDate.getYear() : null;
            }
            if (seasonYear != null) {
                m7859A.add(new C0911j("text", String.valueOf(seasonYear.intValue())));
            }
            Integer duration = media.getDuration();
            if (duration != null) {
                if (duration.intValue() <= 0) {
                    duration = null;
                }
                if (duration != null) {
                    m7859A.add(new C0911j("text", AbstractC0203L.m511l(duration.intValue(), "m")));
                }
            }
            Iterator it = AbstractC1147p.m2326l1(media.getGenres(), 2).iterator();
            while (it.hasNext()) {
                m7859A.add(new C0911j("text", (String) it.next()));
            }
            C1326d m7898t = AbstractC4759u.m7898t(m7859A);
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n2, 0.0f, 10, 0.0f, 0.0f, 13);
            C7729h c7729h2 = C7723b.f31609w;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(9), c7729h2, c5155q4, 54);
            int i10 = c5155q4.f20740P;
            InterfaceC5142j0 m8533n = c5155q4.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q4.m8513c0();
            if (c5155q4.f20739O) {
                c5155q4.m8532m(c1388j);
            } else {
                c5155q4.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q4, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
            c5155q4.m8506Y(-1102723491);
            ?? r13 = 0;
            ListIterator listIterator = m7898t.listIterator(0);
            int i11 = 0;
            C5155q c5155q5 = c5155q4;
            while (true) {
                C1325c c1325c = (C1325c) listIterator;
                if (!c1325c.hasNext()) {
                    c5155q5.m8536q(false);
                    c5155q5.m8536q(true);
                    c5155q3 = c5155q5;
                    break;
                }
                Object next = c1325c.next();
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                C0911j c0911j = (C0911j) next;
                String str3 = (String) c0911j.f3268m;
                String str4 = (String) c0911j.f3269n;
                c5155q5.m8506Y(-1102723196);
                if (i11 > 0) {
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n2, i9), AbstractC1523g.f5359a), C10548x.m17061c(0.38f, C10548x.f44717e), AbstractC10513V.f44630a), c5155q5, r13);
                }
                c5155q5.m8536q(r13);
                if (AbstractC5444k.m9023c(str3, str2)) {
                    c5155q5.m8506Y(-1999618297);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h2, c5155q5, 48);
                    int i13 = c5155q5.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q5.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q5, c7735n2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q5.m8513c0();
                    if (c5155q5.f20739O) {
                        c5155q5.m8532m(c1388j2);
                    } else {
                        c5155q5.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q5, i13, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c2);
                    AbstractC4239F0.m7398b(AbstractC3488b.m6369J(), null, AbstractC6079e.m10221l(c7735n2, 15), ((C4370i0) c5155q5.m8530l(AbstractC4380k0.f16860a)).f16768a, c5155q5, 432, 0);
                    C7735n c7735n3 = c7735n2;
                    c7735n = c7735n3;
                    str = str2;
                    c7729h = c7729h2;
                    AbstractC4237E3.m7395b(str4, AbstractC6075a.m10201l(c7735n3, i9, 0.0f, 0.0f, 0.0f, 14), C10548x.f44717e, AbstractC3488b.m6368I(13), C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 200112, 0, 131024);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(true);
                    c5155q2.m8536q(false);
                } else {
                    str = str2;
                    c7735n = c7735n2;
                    c7729h = c7729h2;
                    c5155q5.m8506Y(-1998962027);
                    AbstractC4237E3.m7395b(str4, null, C10548x.m17061c(0.76f, C10548x.f44717e), AbstractC3488b.m6368I(13), C4871t.f19473t, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q, 200064, 3504, 116690);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(false);
                }
                i9 = 3;
                r13 = 0;
                i11 = i12;
                c7735n2 = c7735n;
                str2 = str;
                c7729h2 = c7729h;
                c5155q5 = c5155q2;
            }
        } else {
            c5155q4.m8500S();
            c5155q3 = c5155q4;
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4179q0(i8, media);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static final void m8188h(C4974f c4974f, List list, C4956Y0 c4956y0, C4977g c4977g, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, Set set, InterfaceC5042c interfaceC5042c4, C3699w c3699w, C7735n c7735n, C5155q c5155q, int i8) {
        C7735n c7735n2;
        List list2;
        C1767e c1767e;
        C10257p c10257p;
        C0396I c0396i;
        InterfaceC5040a interfaceC5040a;
        List list3;
        List list4;
        InterfaceC5113U0 interfaceC5113U0;
        InterfaceC5122Z interfaceC5122Z;
        Media media;
        C5130d0 c5130d0;
        Media media2;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        List list5;
        C7735n c7735n3;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(c4974f, "data");
        AbstractC5444k.m9028h(list, "history");
        AbstractC5444k.m9028h(interfaceC5042c, "onAnimeClick");
        AbstractC5444k.m9028h(interfaceC5042c2, "onResume");
        AbstractC5444k.m9028h(interfaceC5042c3, "onOpenDetails");
        c5155q2.m8509a0(-253642206);
        if (((i8 | (c5155q2.m8524i(c4974f) ? 4 : 2) | (c5155q2.m8524i(list) ? 32 : 16) | (c5155q2.m8524i(c4956y0) ? 256 : 128) | (c5155q2.m8524i(c4977g) ? 2048 : 1024) | (c5155q2.m8524i(interfaceC5042c) ? 16384 : 8192) | (c5155q2.m8524i(interfaceC5042c2) ? 131072 : 65536) | (c5155q2.m8524i(interfaceC5042c3) ? 1048576 : 524288) | (c5155q2.m8524i(set) ? 8388608 : 4194304) | (c5155q2.m8524i(interfaceC5042c4) ? 67108864 : 33554432) | (c5155q2.m8520g(c3699w) ? 536870912 : 268435456)) & 306783379) == 306783378 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n3 = c7735n;
        } else {
            c5155q2.m8502U();
            int i9 = i8 & 1;
            Object obj = C5145l.f20694a;
            if (i9 == 0 || c5155q2.m8485C()) {
                c7735n2 = C7735n.f31624m;
            } else {
                c5155q2.m8500S();
                c7735n2 = c7735n;
            }
            c5155q2.m8537r();
            List m2326l1 = AbstractC1147p.m2326l1(c4974f.f20030a, 7);
            List list6 = m2326l1;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list6, 10));
            Iterator it = list6.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Media) it.next()).getId()));
            }
            c5155q2.m8506Y(5004770);
            boolean m8520g = c5155q2.m8520g(arrayList);
            Object m8497O = c5155q2.m8497O();
            if (m8520g || m8497O == obj) {
                m8497O = AbstractC5157r.m8562Q(0);
                c5155q2.m8525i0(m8497O);
            }
            C5130d0 c5130d02 = (C5130d0) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
            C5112U c5112u = C5112U.f20651r;
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q2.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m507h;
            c5155q2.m8536q(false);
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list6, 10));
            Iterator it2 = list6.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(((Media) it2.next()).getId()));
            }
            c5155q2.m8506Y(5004770);
            boolean m8520g2 = c5155q2.m8520g(arrayList2);
            Object m8497O2 = c5155q2.m8497O();
            if (m8520g2 || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q2.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O2;
            c5155q2.m8536q(false);
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list6, 10));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Integer.valueOf(((Media) it3.next()).getId()));
            }
            c5155q2.m8506Y(5004770);
            boolean m8520g3 = c5155q2.m8520g(arrayList3);
            Object m8497O3 = c5155q2.m8497O();
            if (m8520g3 || m8497O3 == obj) {
                m8497O3 = AbstractC5157r.m8564S(null, c5112u);
                c5155q2.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O3;
            c5155q2.m8536q(false);
            int m8389f = c5130d02.m8389f();
            int size = m2326l1.size() - 1;
            Media media3 = (Media) AbstractC1147p.m2302N0(AbstractC3487a.m6301E(m8389f, 0, size < 0 ? 0 : size), m2326l1);
            Media media4 = (Media) interfaceC5122Z5.getValue();
            Media media5 = media4 == null ? media3 : media4;
            if (m2326l1.isEmpty()) {
                list2 = C1157z.f3959m;
            } else {
                int m6301E = AbstractC3487a.m6301E(c5130d02.m8389f(), 0, AbstractC1148q.m2344g0(m2326l1));
                List m2345h0 = AbstractC1148q.m2345h0(m2326l1.get(m6301E), m2326l1.get(AbstractC4912E0.m8178o(m6301E, m2326l1.size())));
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = m2345h0.iterator();
                while (it4.hasNext()) {
                    List list7 = list6;
                    Object next = it4.next();
                    Iterator it5 = it4;
                    if (hashSet.add(Integer.valueOf(((Media) next).getId()))) {
                        arrayList4.add(next);
                    }
                    list6 = list7;
                    it4 = it5;
                }
                list2 = arrayList4;
            }
            List list8 = list6;
            C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q2);
            c5155q2.m8506Y(5004770);
            boolean m8520g4 = c5155q2.m8520g(m974a);
            Object m8497O4 = c5155q2.m8497O();
            if (m8520g4 || m8497O4 == obj) {
                m8497O4 = AbstractC5157r.m8552G(new C4067E(m974a, 2));
                c5155q2.m8525i0(m8497O4);
            }
            InterfaceC5113U0 interfaceC5113U02 = (InterfaceC5113U0) m8497O4;
            c5155q2.m8536q(false);
            Object m8497O5 = c5155q2.m8497O();
            if (m8497O5 == obj) {
                m8497O5 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q2), c5155q2);
            }
            C10207e c10207e = ((C5171y) m8497O5).f20858m;
            c5155q2.m8506Y(1849434622);
            Object m8497O6 = c5155q2.m8497O();
            if (m8497O6 == obj) {
                m8497O6 = AbstractC0203L.m520u(c5155q2);
            }
            C10257p c10257p2 = (C10257p) m8497O6;
            List list9 = list2;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1746271574);
            boolean m8524i = c5155q2.m8524i(c10207e) | c5155q2.m8520g(m974a);
            Object m8497O7 = c5155q2.m8497O();
            if (m8524i || m8497O7 == obj) {
                m8497O7 = new C2492k2(c10207e, m974a, c10257p2, 8);
                c5155q2.m8525i0(m8497O7);
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O7;
            c5155q2.m8536q(false);
            C1767e c1767e2 = c4956y0.f19935b;
            if (c1767e2 == null || c1767e2.f6309b == null || c1767e2.f6308a.isEmpty()) {
                c1767e2 = null;
            }
            c5155q2.m8506Y(-1224400529);
            boolean m8524i2 = c5155q2.m8524i(list) | c5155q2.m8524i(c4956y0) | c5155q2.m8524i(c1767e2) | c5155q2.m8524i(c4974f);
            Object m8497O8 = c5155q2.m8497O();
            if (m8524i2 || m8497O8 == obj) {
                c1767e = c1767e2;
                c10257p = c10257p2;
                c0396i = m974a;
                interfaceC5040a = interfaceC5040a2;
                list3 = list9;
                list4 = list8;
                interfaceC5113U0 = interfaceC5113U02;
                interfaceC5122Z = interfaceC5122Z5;
                media = media5;
                c5130d0 = c5130d02;
                C2657w c2657w = new C2657w(list, c4956y0, c1767e, c4974f, 5);
                c5155q2.m8525i0(c2657w);
                m8497O8 = c2657w;
            } else {
                c1767e = c1767e2;
                c0396i = m974a;
                c10257p = c10257p2;
                interfaceC5040a = interfaceC5040a2;
                list3 = list9;
                list4 = list8;
                interfaceC5113U0 = interfaceC5113U02;
                interfaceC5122Z = interfaceC5122Z5;
                media = media5;
                c5130d0 = c5130d02;
            }
            InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) m8497O8;
            c5155q2.m8536q(false);
            c4977g.getClass();
            AbstractC5444k.m9028h(interfaceC5042c5, "hasContent");
            ArrayList m8214c = c4977g.m8214c();
            ArrayList arrayList5 = new ArrayList();
            int size2 = m8214c.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = m8214c.get(i10);
                i10++;
                if (((Boolean) interfaceC5042c5.mo350c(obj2)).booleanValue()) {
                    arrayList5.add(obj2);
                }
            }
            EnumC5007q enumC5007q = (EnumC5007q) AbstractC1147p.m2301M0(arrayList5);
            EnumC5007q enumC5007q2 = (EnumC5007q) AbstractC1147p.m2308T0(arrayList5);
            AbstractC6577C.m11731s(0, c5155q2);
            int mo611N = ((InterfaceC6447b) c5155q2.m8530l(AbstractC1652w0.f5726f)).mo611N(AbstractC3853Z.f14019f + 12);
            c5155q2.m8506Y(-1224400529);
            boolean m8520g5 = c5155q2.m8520g(c0396i) | c5155q2.m8524i(arrayList5) | c5155q2.m8524i(media) | c5155q2.m8516e(mo611N);
            Object m8497O9 = c5155q2.m8497O();
            if (m8520g5 || m8497O9 == obj) {
                Media media6 = media;
                m8497O9 = new C5027w1(c0396i, arrayList5, media6, mo611N, null);
                media2 = media6;
                c5155q2.m8525i0(m8497O9);
            } else {
                media2 = media;
            }
            c5155q2.m8536q(false);
            AbstractC6577C.m11727o((InterfaceC5044e) m8497O9, c5155q2, 0);
            Boolean bool = (Boolean) interfaceC5122Z4.getValue();
            bool.getClass();
            c5155q2.m8506Y(-1224400529);
            boolean m8520g6 = c5155q2.m8520g(interfaceC5122Z6) | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(c0396i);
            Object m8497O10 = c5155q2.m8497O();
            if (m8520g6 || m8497O10 == obj) {
                m8497O10 = new C5030x1(c0396i, interfaceC5122Z4, interfaceC5122Z6, interfaceC5122Z, null);
                interfaceC5122Z2 = interfaceC5122Z6;
                c5155q2.m8525i0(m8497O10);
            } else {
                interfaceC5122Z2 = interfaceC5122Z6;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O10, c5155q2, bool);
            Media media7 = (Media) interfaceC5122Z2.getValue();
            Integer valueOf = media7 != null ? Integer.valueOf(media7.getId()) : null;
            Boolean bool2 = (Boolean) interfaceC5122Z4.getValue();
            bool2.getClass();
            Boolean bool3 = (Boolean) interfaceC5113U0.getValue();
            bool3.getClass();
            c5155q2.m8506Y(-1224400529);
            InterfaceC5113U0 interfaceC5113U03 = interfaceC5113U0;
            boolean m8520g7 = c5155q2.m8520g(interfaceC5113U03) | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(interfaceC5122Z2);
            Object m8497O11 = c5155q2.m8497O();
            if (m8520g7 || m8497O11 == obj) {
                interfaceC5122Z3 = interfaceC5122Z2;
                m8497O11 = new C5033y1(interfaceC5113U03, interfaceC5122Z, interfaceC5122Z3, interfaceC5122Z4, null);
                c5155q2.m8525i0(m8497O11);
            } else {
                interfaceC5122Z3 = interfaceC5122Z2;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8588i(valueOf, bool2, bool3, (InterfaceC5044e) m8497O11, c5155q2);
            c5155q2.m8506Y(1849434622);
            Object m8497O12 = c5155q2.m8497O();
            if (m8497O12 == obj) {
                m8497O12 = new C7368u();
                c5155q2.m8525i0(m8497O12);
            }
            C7368u c7368u = (C7368u) m8497O12;
            c5155q2.m8536q(false);
            List list10 = list3;
            ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(list10, 10));
            Iterator it6 = list10.iterator();
            while (it6.hasNext()) {
                arrayList6.add(Integer.valueOf(((Media) it6.next()).getId()));
            }
            c5155q2.m8506Y(-1633490746);
            boolean m8524i3 = c5155q2.m8524i(list3);
            Object m8497O13 = c5155q2.m8497O();
            if (m8524i3 || m8497O13 == obj) {
                m8497O13 = new C5036z1(list3, c7368u, null);
                c5155q2.m8525i0(m8497O13);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O13, c5155q2, arrayList6);
            Media media8 = (Media) interfaceC5122Z.getValue();
            Integer valueOf2 = media8 != null ? Integer.valueOf(media8.getId()) : null;
            c5155q2.m8506Y(-1633490746);
            boolean m8520g8 = c5155q2.m8520g(interfaceC5122Z);
            Object m8497O14 = c5155q2.m8497O();
            if (m8520g8 || m8497O14 == obj) {
                m8497O14 = new C4901A1(c7368u, interfaceC5122Z, null);
                c5155q2.m8525i0(m8497O14);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O14, c5155q2, valueOf2);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10165R, c5155q2);
            c5155q2.m8506Y(1849434622);
            Object m8497O15 = c5155q2.m8497O();
            if (m8497O15 == obj) {
                m8497O15 = new C7368u();
                c5155q2.m8525i0(m8497O15);
            }
            C7368u c7368u2 = (C7368u) m8497O15;
            c5155q2.m8536q(false);
            ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(list10, 10));
            Iterator it7 = list10.iterator();
            while (it7.hasNext()) {
                arrayList7.add(Integer.valueOf(((Media) it7.next()).getId()));
            }
            Boolean bool4 = (Boolean) m8606z.getValue();
            bool4.getClass();
            c5155q2.m8506Y(-1746271574);
            boolean m8520g9 = c5155q2.m8520g(m8606z) | c5155q2.m8524i(list3);
            Object m8497O16 = c5155q2.m8497O();
            if (m8520g9 || m8497O16 == obj) {
                m8497O16 = new C4904B1(list3, m8606z, c7368u2, null);
                c5155q2.m8525i0(m8497O16);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(arrayList7, bool4, (InterfaceC5044e) m8497O16, c5155q2);
            Media media9 = (Media) interfaceC5122Z.getValue();
            Integer valueOf3 = media9 != null ? Integer.valueOf(media9.getId()) : null;
            Boolean bool5 = (Boolean) m8606z.getValue();
            bool5.getClass();
            c5155q2.m8506Y(-1746271574);
            boolean m8520g10 = c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(m8606z);
            Object m8497O17 = c5155q2.m8497O();
            if (m8520g10 || m8497O17 == obj) {
                m8497O17 = new C5009q1(c7368u2, interfaceC5122Z, m8606z, null);
                c5155q2.m8525i0(m8497O17);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(valueOf3, bool5, (InterfaceC5044e) m8497O17, c5155q2);
            ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
            Iterator it8 = list4.iterator();
            while (it8.hasNext()) {
                arrayList8.add(Integer.valueOf(((Media) it8.next()).getId()));
            }
            Integer valueOf4 = Integer.valueOf(c5130d0.m8389f());
            Boolean bool6 = (Boolean) interfaceC5122Z4.getValue();
            bool6.getClass();
            Object[] objArr = {arrayList8, valueOf4, bool6, (Media) interfaceC5122Z.getValue()};
            c5155q2.m8506Y(-1224400529);
            C5130d0 c5130d03 = c5130d0;
            boolean m8524i4 = c5155q2.m8524i(m2326l1) | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(c5130d03);
            Object m8497O18 = c5155q2.m8497O();
            if (m8524i4 || m8497O18 == obj) {
                list5 = m2326l1;
                m8497O18 = new C5012r1(list5, interfaceC5122Z4, interfaceC5122Z, c5130d03, null);
                c5155q2.m8525i0(m8497O18);
            } else {
                list5 = m2326l1;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O18, c5155q2);
            C7735n c7735n4 = c7735n2;
            c5155q2 = c5155q;
            m8181a(AbstractC3853Z.f14019f, AbstractC6929b.m12224b(-1946123137, new C5024v1(c7735n4, c3699w, c0396i, media2, c5130d03, list5, interfaceC5042c, arrayList5, interfaceC5040a, enumC5007q, enumC5007q2, list, interfaceC5042c2, interfaceC5042c3, c4956y0, interfaceC5122Z3, c1767e, c4974f, set, interfaceC5042c4, c7368u, c7368u2, c10257p, interfaceC5122Z4), c5155q2), c5155q2, 54, 0);
            c7735n3 = c7735n4;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4982h1(c4974f, list, c4956y0, c4977g, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, set, interfaceC5042c4, c3699w, c7735n3, i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x041b  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8189i(final Media media, final InterfaceC5040a interfaceC5040a, final InterfaceC5042c interfaceC5042c, final InterfaceC7738q interfaceC7738q, float f8, C5155q c5155q, final int i8, final int i9) {
        float f9;
        int i10;
        Object m8497O;
        C5112U c5112u;
        boolean m6843e;
        InterfaceC5122Z interfaceC5122Z;
        C7735n c7735n;
        C5112U c5112u2;
        float f10;
        InterfaceC5113U0 m18591b;
        Set m6319Z;
        InterfaceC7738q m10266a;
        boolean z8;
        Object m8497O2;
        InterfaceC5122Z interfaceC5122Z2;
        Object m8497O3;
        int i11;
        int i12;
        boolean z9;
        Integer averageScore;
        boolean z10;
        EnumC2795B enumC2795B;
        float f11;
        C7735n c7735n2;
        long j8;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(media, "media");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        AbstractC5444k.m9028h(interfaceC5042c, "onFocused");
        c5155q2.m8509a0(-1228732827);
        int i13 = (c5155q2.m8524i(media) ? 4 : 2) | i8 | (c5155q2.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q2.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q2.m8520g(interfaceC7738q) ? 2048 : 1024);
        int i14 = i9 & 16;
        if (i14 != 0) {
            i13 |= 24576;
        } else if ((i8 & 24576) == 0) {
            f9 = f8;
            i13 |= c5155q2.m8514d(f9) ? 16384 : 8192;
            i10 = i13;
            if ((i10 & 9363) == 9362 || !c5155q2.m8487E()) {
                C7735n c7735n3 = C7735n.f31624m;
                float f12 = i14 == 0 ? f19758b : f9;
                c5155q2.m8506Y(1849434622);
                m8497O = c5155q2.m8497O();
                c5112u = C5145l.f20694a;
                if (m8497O == c5112u) {
                    m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q2.m8525i0(m8497O);
                }
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O;
                c5155q2.m8536q(false);
                m6843e = ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6843e();
                c5155q2.m8506Y(303770876);
                Integer num = null;
                if (m6843e) {
                    interfaceC5122Z = interfaceC5122Z3;
                    c7735n = c7735n3;
                    c5112u2 = c5112u;
                    f10 = f12;
                    m18591b = AbstractC11371g.m18591b(((Boolean) interfaceC5122Z3.getValue()).booleanValue() ? 1.045f : 1.0f, null, "tv-media-card-scale", c5155q2, 3072, 22);
                } else {
                    f10 = f12;
                    interfaceC5122Z = interfaceC5122Z3;
                    c5112u2 = c5112u;
                    c7735n = c7735n3;
                    m18591b = null;
                }
                c5155q2.m8536q(false);
                m6319Z = AbstractC3487a.m6319Z(c5155q2);
                String best = media.getCoverImage().getBest();
                InterfaceC7738q m10225p = AbstractC6079e.m10225p(interfaceC7738q, f10);
                c5155q2.m8506Y(303780944);
                if (m18591b != null) {
                    m10266a = c7735n;
                } else {
                    ZIndexElement zIndexElement = new ZIndexElement(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.0f : 0.0f);
                    c5155q2.m8506Y(5004770);
                    boolean m8520g = c5155q2.m8520g(m18591b);
                    Object m8497O4 = c5155q2.m8497O();
                    if (m8520g || m8497O4 == c5112u2) {
                        m8497O4 = new C3775F0(m18591b, 3);
                        c5155q2.m8525i0(m8497O4);
                    }
                    c5155q2.m8536q(false);
                    m10266a = AbstractC6096a.m10266a(zIndexElement, (InterfaceC5042c) m8497O4);
                }
                c5155q2.m8536q(false);
                InterfaceC7738q mo483j = m10225p.mo483j(m10266a);
                c5155q2.m8506Y(-1633490746);
                z8 = (i10 & 896) != 256;
                m8497O2 = c5155q2.m8497O();
                if (!z8 || m8497O2 == c5112u2) {
                    interfaceC5122Z2 = interfaceC5122Z;
                    m8497O2 = new C3927o(2, interfaceC5042c, interfaceC5122Z2);
                    c5155q2.m8525i0(m8497O2);
                } else {
                    interfaceC5122Z2 = interfaceC5122Z;
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m10258c = AbstractC6093a.m10258c(mo483j, (InterfaceC5042c) m8497O2);
                c5155q2.m8506Y(1849434622);
                m8497O3 = c5155q2.m8497O();
                if (m8497O3 == c5112u2) {
                    m8497O3 = AbstractC10303E.m16463q(c5155q2);
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6065a.m10178d(m10258c, (C0013n) m8497O3, null, false, AbstractC5147m.m8427F("Open ", media.getTitle().getPreferred()), null, interfaceC5040a, 20), 0.0f, 0.0f, 0.0f, 12, 7);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j);
                }
                C1386i c1386i = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
                C1386i c1386i2 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
                C1386i c1386i3 = C1390k.f4896g;
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                C7735n c7735n4 = c7735n;
                InterfaceC7738q m10193d = AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n4, 1.0f), 0.6666667f);
                boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
                C1519c c1519c = f19761e;
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3682f.m6848a(m10193d, booleanValue, c1519c, 0.0f, c5155q, 390, 4), c1519c);
                C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                long j9 = C10548x.f44717e;
                InterfaceC7738q m7099c = AbstractC3918m0.m7099c(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, ((C4370i0) c5155q.m8530l(c5115v0)).f16785r, AbstractC10513V.f44630a), 1, C10548x.m17061c(0.08f, j9), c1519c), ((C4370i0) c5155q.m8530l(c5115v0)).f16768a);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                i12 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m7099c);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                C6076b c6076b = C6076b.f24403a;
                AbstractC7585p.m13184c(best, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573296, 4024);
                c5155q2 = c5155q;
                AbstractC0254s.m583a(AbstractC6065a.m10175a(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c6076b.mo590a(c7735n4, C7723b.f31606t), 1.0f), 0.35f), C2792A.m5119z(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(C10548x.f44720h)), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.34f, C10548x.f44714b)))}, 0.0f, 0.0f, 14)), c5155q2, 0);
                c5155q2.m8506Y(-209939168);
                if (!m6319Z.contains(EnumC2795B.f9861r)) {
                    C12201f c12201f = C12201f.f51503a;
                    if (C12201f.m19383c(media.getId())) {
                        z9 = false;
                        AbstractC3902j.m7092d(0, 0, c5155q2, AbstractC6075a.m10197h(c6076b.mo590a(c7735n4, C7723b.f31605s), 7));
                        c5155q2.m8536q(z9);
                        averageScore = media.getAverageScore();
                        if (averageScore != null || averageScore.intValue() <= 0 || m6319Z.contains(EnumC2795B.f9860q)) {
                            averageScore = null;
                        }
                        c5155q2.m8506Y(-209931280);
                        if (averageScore == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                            AbstractC3902j.m7095g(averageScore.intValue(), 0, c5155q2, AbstractC6075a.m10197h(c6076b.mo590a(c7735n4, C7723b.f31601o), 7));
                        }
                        c5155q2.m8536q(z10);
                        c5155q2.m8536q(true);
                        c5155q2.m8506Y(-182214059);
                        enumC2795B = EnumC2795B.f9865v;
                        if (m6319Z.contains(enumC2795B)) {
                            f11 = f10;
                            c7735n2 = c7735n4;
                            j8 = j9;
                        } else {
                            String preferred = media.getTitle().getPreferred();
                            C4871t c4871t = C4871t.f19474u;
                            long m6368I = AbstractC3488b.m6368I(15);
                            long m6368I2 = AbstractC3488b.m6368I(18);
                            InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n4, 0.0f, 8, 0.0f, 0.0f, 13);
                            c7735n2 = c7735n4;
                            j8 = j9;
                            f11 = f10;
                            AbstractC4237E3.m7395b(preferred, m10201l2, j8, m6368I, c4871t, null, 0L, null, m6368I2, 2, false, 2, 2, null, null, c5155q2, 200112, 27702, 103376);
                        }
                        c5155q2.m8536q(z10);
                        c5155q2.m8506Y(-182187538);
                        if (!m6319Z.contains(EnumC2795B.f9866w)) {
                            C1326d m7859A = AbstractC4759u.m7859A();
                            String format = media.getFormat();
                            if (format != null) {
                                m7859A.add(m8195o(format));
                            }
                            Integer seasonYear = media.getSeasonYear();
                            if (seasonYear == null) {
                                FuzzyDate startDate = media.getStartDate();
                                if (startDate != null) {
                                    num = startDate.getYear();
                                }
                            } else {
                                num = seasonYear;
                            }
                            if (num != null) {
                                m7859A.add(String.valueOf(num.intValue()));
                            }
                            String m2306R0 = AbstractC1147p.m2306R0(AbstractC4759u.m7898t(m7859A), "  •  ", null, null, 0, null, null, 62);
                            if (AbstractC7049p.m12354c1(m2306R0) && (m2306R0 = (String) AbstractC1147p.m2301M0(media.getGenres())) == null) {
                                m2306R0 = "";
                            }
                            AbstractC4237E3.m7395b(m2306R0, AbstractC6075a.m10201l(c7735n2, 0.0f, !m6319Z.contains(enumC2795B) ? 2 : 8, 0.0f, 0.0f, 13), C10548x.m17061c(0.52f, j8), AbstractC3488b.m6368I(12), null, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q2, 3456, 3120, 120816);
                        }
                        c5155q2.m8536q(z10);
                        c5155q2.m8536q(true);
                    }
                }
                z9 = false;
                c5155q2.m8536q(z9);
                averageScore = media.getAverageScore();
                if (averageScore != null) {
                }
                averageScore = null;
                c5155q2.m8506Y(-209931280);
                if (averageScore == null) {
                }
                c5155q2.m8536q(z10);
                c5155q2.m8536q(true);
                c5155q2.m8506Y(-182214059);
                enumC2795B = EnumC2795B.f9865v;
                if (m6319Z.contains(enumC2795B)) {
                }
                c5155q2.m8536q(z10);
                c5155q2.m8506Y(-182187538);
                if (!m6319Z.contains(EnumC2795B.f9866w)) {
                }
                c5155q2.m8536q(z10);
                c5155q2.m8536q(true);
            } else {
                c5155q2.m8500S();
                f11 = f9;
            }
            m8541v = c5155q2.m8541v();
            if (m8541v == null) {
                final float f13 = f11;
                m8541v.f20721d = new InterfaceC5044e() { // from class: V4.b1
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                        float f14 = f13;
                        AbstractC4925I1.m8189i(Media.this, interfaceC5040a, interfaceC5042c, interfaceC7738q, f14, (C5155q) obj, m8587h0, i9);
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        f9 = f8;
        i10 = i13;
        if ((i10 & 9363) == 9362) {
        }
        C7735n c7735n32 = C7735n.f31624m;
        if (i14 == 0) {
        }
        c5155q2.m8506Y(1849434622);
        m8497O = c5155q2.m8497O();
        c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z32 = (InterfaceC5122Z) m8497O;
        c5155q2.m8536q(false);
        m6843e = ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6843e();
        c5155q2.m8506Y(303770876);
        Integer num2 = null;
        if (m6843e) {
        }
        c5155q2.m8536q(false);
        m6319Z = AbstractC3487a.m6319Z(c5155q2);
        String best2 = media.getCoverImage().getBest();
        InterfaceC7738q m10225p2 = AbstractC6079e.m10225p(interfaceC7738q, f10);
        c5155q2.m8506Y(303780944);
        if (m18591b != null) {
        }
        c5155q2.m8536q(false);
        InterfaceC7738q mo483j2 = m10225p2.mo483j(m10266a);
        c5155q2.m8506Y(-1633490746);
        if ((i10 & 896) != 256) {
        }
        m8497O2 = c5155q2.m8497O();
        if (z8) {
        }
        interfaceC5122Z2 = interfaceC5122Z;
        m8497O2 = new C3927o(2, interfaceC5042c, interfaceC5122Z2);
        c5155q2.m8525i0(m8497O2);
        c5155q2.m8536q(false);
        InterfaceC7738q m10258c2 = AbstractC6093a.m10258c(mo483j2, (InterfaceC5042c) m8497O2);
        c5155q2.m8506Y(1849434622);
        m8497O3 = c5155q2.m8497O();
        if (m8497O3 == c5112u2) {
        }
        c5155q2.m8536q(false);
        InterfaceC7738q m10201l3 = AbstractC6075a.m10201l(AbstractC6065a.m10178d(m10258c2, (C0013n) m8497O3, null, false, AbstractC5147m.m8427F("Open ", media.getTitle().getPreferred()), null, interfaceC5040a, 20), 0.0f, 0.0f, 0.0f, 12, 7);
        C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
        i11 = c5155q.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10201l3);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        C1386i c1386i5 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i5, c5155q, m591a2);
        C1386i c1386i22 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i22, c5155q, m8533n3);
        C1386i c1386i32 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i11, c5155q, i11, c1386i32);
        C1386i c1386i42 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i42, c5155q, m13360c3);
        C7735n c7735n42 = c7735n;
        InterfaceC7738q m10193d2 = AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n42, 1.0f), 0.6666667f);
        boolean booleanValue2 = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
        C1519c c1519c2 = f19761e;
        InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC3682f.m6848a(m10193d2, booleanValue2, c1519c2, 0.0f, c5155q, 390, 4), c1519c2);
        C5115V0 c5115v02 = AbstractC4380k0.f16860a;
        long j92 = C10548x.f44717e;
        InterfaceC7738q m7099c2 = AbstractC3918m0.m7099c(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N2, ((C4370i0) c5155q.m8530l(c5115v02)).f16785r, AbstractC10513V.f44630a), 1, C10548x.m17061c(0.08f, j92), c1519c2), ((C4370i0) c5155q.m8530l(c5115v02)).f16768a);
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
        i12 = c5155q.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m7099c2);
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i5, c5155q, m587e2);
        AbstractC5157r.m8579d0(c1386i22, c5155q, m8533n22);
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q, i12, c1386i32);
        AbstractC5157r.m8579d0(c1386i42, c5155q, m13360c22);
        C6076b c6076b2 = C6076b.f24403a;
        AbstractC7585p.m13184c(best2, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573296, 4024);
        c5155q2 = c5155q;
        AbstractC0254s.m583a(AbstractC6065a.m10175a(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c6076b2.mo590a(c7735n42, C7723b.f31606t), 1.0f), 0.35f), C2792A.m5119z(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(C10548x.f44720h)), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.34f, C10548x.f44714b)))}, 0.0f, 0.0f, 14)), c5155q2, 0);
        c5155q2.m8506Y(-209939168);
        if (!m6319Z.contains(EnumC2795B.f9861r)) {
        }
        z9 = false;
        c5155q2.m8536q(z9);
        averageScore = media.getAverageScore();
        if (averageScore != null) {
        }
        averageScore = null;
        c5155q2.m8506Y(-209931280);
        if (averageScore == null) {
        }
        c5155q2.m8536q(z10);
        c5155q2.m8536q(true);
        c5155q2.m8506Y(-182214059);
        enumC2795B = EnumC2795B.f9865v;
        if (m6319Z.contains(enumC2795B)) {
        }
        c5155q2.m8536q(z10);
        c5155q2.m8506Y(-182187538);
        if (!m6319Z.contains(EnumC2795B.f9866w)) {
        }
        c5155q2.m8536q(z10);
        c5155q2.m8536q(true);
        m8541v = c5155q2.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: j */
    public static final void m8190j(final String str, final List list, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, C5155q c5155q, final int i8, final int i9) {
        boolean z10;
        int i10;
        InterfaceC5040a interfaceC5040a3;
        int i11;
        boolean z11;
        final boolean z12;
        final InterfaceC5040a interfaceC5040a4;
        c5155q.m8509a0(1828027128);
        int i12 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8524i(list) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024) | (c5155q.m8522h(z8) ? 16384 : 8192);
        int i13 = i9 & 32;
        if (i13 != 0) {
            i10 = i12 | 196608;
            z10 = z9;
        } else {
            z10 = z9;
            i10 = i12 | (c5155q.m8522h(z10) ? 131072 : 65536);
        }
        int i14 = i9 & 64;
        if (i14 != 0) {
            i11 = i10 | 1572864;
            interfaceC5040a3 = interfaceC5040a;
        } else {
            interfaceC5040a3 = interfaceC5040a;
            i11 = i10 | (c5155q.m8524i(interfaceC5040a3) ? 1048576 : 524288);
        }
        if (((i11 | (c5155q.m8524i(interfaceC5040a2) ? 8388608 : 4194304)) & 4793491) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
            z12 = z10;
            interfaceC5040a4 = interfaceC5040a3;
        } else {
            boolean z13 = i13 != 0 ? false : z10;
            InterfaceC5040a interfaceC5040a5 = i14 != 0 ? null : interfaceC5040a3;
            Media media = (Media) AbstractC1147p.m2301M0(list);
            Object valueOf = media != null ? Integer.valueOf(media.getId()) : null;
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(valueOf);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O);
            }
            C5130d0 c5130d0 = (C5130d0) m8497O;
            c5155q.m8536q(false);
            int size = list.size();
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(valueOf) | c5155q.m8516e(size);
            Object m8497O2 = c5155q.m8497O();
            Object obj2 = m8497O2;
            if (m8520g2 || m8497O2 == obj) {
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i15 = 0; i15 < size2; i15++) {
                    arrayList.add(new C3699w());
                }
                c5155q.m8525i0(arrayList);
                obj2 = arrayList;
            }
            List list2 = (List) obj2;
            c5155q.m8536q(false);
            C0396I m8193m = m8193m(c5155q);
            c5155q.m8506Y(92481142);
            if (interfaceC5040a5 != null) {
                InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5040a5, c5155q);
                Integer valueOf2 = Integer.valueOf(list.size());
                c5155q.m8506Y(-1746271574);
                boolean m8520g3 = c5155q.m8520g(m8193m) | c5155q.m8524i(list) | c5155q.m8520g(m8571Z);
                Object m8497O3 = c5155q.m8497O();
                if (m8520g3 || m8497O3 == obj) {
                    m8497O3 = new C4910D1(m8193m, list, m8571Z, null);
                    c5155q.m8525i0(m8497O3);
                }
                z11 = false;
                c5155q.m8536q(false);
                AbstractC5157r.m8586h(m8193m, valueOf2, (InterfaceC5044e) m8497O3, c5155q);
            } else {
                z11 = false;
            }
            c5155q.m8536q(z11);
            m8191k(AbstractC6929b.m12224b(-484414399, new C4922H1(str, interfaceC5040a2, list2, c5130d0, m8193m, list, interfaceC5042c, interfaceC5042c2, z8, z13), c5155q), c5155q, 6);
            z12 = z13;
            interfaceC5040a4 = interfaceC5040a5;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(str, list, interfaceC5042c, interfaceC5042c2, z8, z12, interfaceC5040a4, interfaceC5040a2, i8, i9) { // from class: V4.c1

                /* renamed from: m */
                public final /* synthetic */ String f19981m;

                /* renamed from: n */
                public final /* synthetic */ List f19982n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5042c f19983o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f19984p;

                /* renamed from: q */
                public final /* synthetic */ boolean f19985q;

                /* renamed from: r */
                public final /* synthetic */ boolean f19986r;

                /* renamed from: s */
                public final /* synthetic */ InterfaceC5040a f19987s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5040a f19988t;

                /* renamed from: u */
                public final /* synthetic */ int f19989u;

                {
                    this.f19989u = i9;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    InterfaceC5040a interfaceC5040a6 = this.f19988t;
                    int i16 = this.f19989u;
                    AbstractC4925I1.m8190j(this.f19981m, this.f19982n, this.f19983o, this.f19984p, this.f19985q, this.f19986r, this.f19987s, interfaceC5040a6, (C5155q) obj3, m8587h0, i16);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: k */
    public static final void m8191k(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-296137980);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float mo627y = ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo627y(f19757a);
            c5155q.m8506Y(5004770);
            boolean m8514d = c5155q.m8514d(mo627y);
            Object m8497O = c5155q.m8497O();
            if (m8514d || m8497O == C5145l.f20694a) {
                m8497O = new C4961a1(mo627y);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8572a(AbstractC12007g.f50680a.mo8381a((C4961a1) m8497O), c6928a, c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 5);
        }
    }

    /* renamed from: l */
    public static final void m8192l(String str, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1058829478);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), f19757a, 0.0f, 2);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10199j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC4237E3.m7395b(str, null, C10548x.f44717e, 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16146g, c5155q, (i9 & 14) | 196992, 0, 65498);
            c5155q2 = c5155q;
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n, 12));
            AbstractC3780G1.m6985A(null, c5155q2, 0);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3870c2(i8, 1, str);
        }
    }

    /* renamed from: m */
    public static final C0396I m8193m(C5155q c5155q) {
        Object m506g = AbstractC0203L.m506g(-2037200856, 1849434622, c5155q);
        C5112U c5112u = C5145l.f20694a;
        if (m506g == c5112u) {
            m506g = new C0401a(7);
            c5155q.m8525i0(m506g);
        }
        C0401a c0401a = (C0401a) m506g;
        c5155q.m8536q(false);
        float f8 = AbstractC0400M.f1367a;
        Object[] objArr = {c0401a};
        C6505n c6505n = C0396I.f1340x;
        C6505n m6377R = AbstractC3488b.m6377R(C0389B.f1322n, new C0208P(2, c0401a));
        boolean m8516e = c5155q.m8516e(0) | c5155q.m8516e(0) | c5155q.m8524i(c0401a);
        Object m8497O = c5155q.m8497O();
        if (m8516e || m8497O == c5112u) {
            m8497O = new C0399L(0, c0401a);
            c5155q.m8525i0(m8497O);
        }
        C0396I c0396i = (C0396I) AbstractC3489c.m6472m0(objArr, m6377R, (InterfaceC5040a) m8497O, c5155q, 0, 4);
        c5155q.m8536q(false);
        return c0396i;
    }

    /* renamed from: n */
    public static final C10257p m8194n(int i8, List list) {
        C10257p c10257p;
        AbstractC5444k.m9028h(list, "targets");
        C3699w c3699w = (C3699w) AbstractC1147p.m2302N0(i8, list);
        if (c3699w != null) {
            if (!c3699w.m6868a()) {
                c3699w = null;
            }
            if (c3699w != null && (c10257p = c3699w.f13422a) != null) {
                return c10257p;
            }
        }
        C10257p c10257p2 = C10257p.f43720b;
        return C10257p.f43720b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: o */
    public static final String m8195o(String str) {
        switch (str.hashCode()) {
            case -2113236897:
                if (str.equals("TV_SHORT")) {
                    return "TV Short";
                }
                break;
            case -1290482535:
                if (str.equals("SPECIAL")) {
                    return "Special";
                }
                break;
            case 2690:
                if (str.equals("TV")) {
                    return "TV";
                }
                break;
            case 78402:
                if (str.equals("ONA")) {
                    return "ONA";
                }
                break;
            case 78650:
                if (str.equals("OVA")) {
                    return "OVA";
                }
                break;
            case 73549584:
                if (str.equals("MOVIE")) {
                    return "Movie";
                }
                break;
            case 73725445:
                if (str.equals("MUSIC")) {
                    return "Music";
                }
                break;
        }
        String m12389G0 = AbstractC7056w.m12389G0(str, '_', ' ');
        Locale locale = Locale.ROOT;
        String lowerCase = m12389G0.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            return lowerCase;
        }
        StringBuilder sb = new StringBuilder();
        String valueOf = String.valueOf(lowerCase.charAt(0));
        AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = valueOf.toUpperCase(locale);
        AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
        sb.append((Object) upperCase);
        String substring = lowerCase.substring(1);
        AbstractC5444k.m9027g(substring, "substring(...)");
        sb.append(substring);
        return sb.toString();
    }
}
