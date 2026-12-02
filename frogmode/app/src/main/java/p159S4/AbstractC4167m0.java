package p159S4;

import android.content.Context;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6078d;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import com.anilili.data.model.CoverImage;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.StudioNode;
import com.anilili.data.model.Trailer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p008B.C0269z0;
import p008B.InterfaceC0251q0;
import p015B6.C0377o;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p026D.C0513u;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0814Q;
import p039E4.C0854p0;
import p039E4.C0862x;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p044F0.C1001N;
import p044F0.C1012Z;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1134c;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1519c;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p091K4.C2377c;
import p091K4.C2679x7;
import p093K6.C2715b;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2807F;
import p100L4.EnumC2938t;
import p100L4.EnumC2941u;
import p100L4.EnumC2947w;
import p106M1.C2996a;
import p109M4.C3016L;
import p109M4.C3020P;
import p109M4.C3021Q;
import p109M4.C3022S;
import p109M4.C3036d;
import p114N1.AbstractC3166b;
import p117N4.C3172c;
import p119N6.C3208b;
import p121O0.AbstractC3225m;
import p125O4.C3419n0;
import p125O4.C3466y;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3510a;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3675P;
import p141Q4.C3679c;
import p141Q4.C3684h;
import p141Q4.C3693q;
import p141Q4.C3702z;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3853Z;
import p150R4.AbstractC3902j;
import p150R4.AbstractC3918m0;
import p150R4.AbstractC3923n0;
import p150R4.AbstractC3980y2;
import p150R4.C3828S2;
import p150R4.C3844W2;
import p150R4.C3859a1;
import p150R4.C3896h3;
import p150R4.C3906j3;
import p150R4.C3922n;
import p150R4.C3929o1;
import p150R4.C3930o2;
import p150R4.C3933p0;
import p150R4.C3934p1;
import p150R4.C3947s;
import p153R7.AbstractC4002a;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4397n2;
import p162T.C4224C0;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5136g0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p222a.AbstractC5852a;
import p239b5.C6365P;
import p244c1.C6450e;
import p247c4.AbstractC6513v;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p282g5.AbstractC7501g;
import p282g5.AbstractC7508n;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.LocalDate;
import p304j$.time.format.DateTimeFormatter;
import p311j5.AbstractC8939a;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p342n0.EnumC10262u;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p433y0.InterfaceC12055b;
import p442z0.AbstractC12295c;

/* renamed from: S4.m0 */
/* loaded from: classes.dex */
public abstract class AbstractC4167m0 {

    /* renamed from: a */
    public static final C1522f f15566a = AbstractC1523g.m3265a();

    /* renamed from: b */
    public static final DateTimeFormatter f15567b;

    /* renamed from: c */
    public static final float f15568c;

    /* renamed from: d */
    public static final Set f15569d;

    static {
        DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("d MMM yyyy");
        AbstractC5444k.m9027g(ofPattern, "ofPattern(...)");
        f15567b = ofPattern;
        f15568c = 26;
        f15569d = AbstractC1130L.m2244W("TV", "ONA", "OVA");
    }

    /* renamed from: a */
    public static final void m7344a(final String str, C5155q c5155q, final int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-143545952);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            if (str == null || AbstractC7049p.m12354c1(str)) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    final int i10 = 0;
                    m8541v.f20721d = new InterfaceC5044e(i8, i10, str) { // from class: S4.s

                        /* renamed from: m */
                        public final /* synthetic */ int f15648m;

                        /* renamed from: n */
                        public final /* synthetic */ String f15649n;

                        {
                            this.f15648m = i10;
                            this.f15649n = str;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i11 = this.f15648m;
                            C5155q c5155q3 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i11) {
                                case 0:
                                    AbstractC4167m0.m7344a(this.f15649n, c5155q3, AbstractC5157r.m8587h0(1));
                                    break;
                                default:
                                    AbstractC4167m0.m7344a(this.f15649n, c5155q3, AbstractC5157r.m8587h0(1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(5004770);
            boolean z8 = (i9 & 14) == 4;
            Object m8497O2 = c5155q2.m8497O();
            if (z8 || m8497O2 == c5112u) {
                m8497O2 = AbstractC7049p.m12333E1(AbstractC8939a.m14907a("<[^>]*>").m12327g(str, "")).toString();
                c5155q2.m8525i0(m8497O2);
            }
            String str2 = (String) m8497O2;
            c5155q2.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b(), 8);
            c5155q2.m8506Y(5004770);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C4160k(1, interfaceC5122Z);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m10198i, false, null, null, (InterfaceC5040a) m8497O3, 7);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i11 = c5155q2.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b("Overview", null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16147h, c5155q, 196614, 0, 65502);
            C3617M c3617m = ((C4272L3) c5155q.m8530l(c5115v0)).f16150k;
            C5115V0 c5115v02 = AbstractC4380k0.f16860a;
            AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n, 0.0f, 7, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(c5115v02)).f16786s, 0L, null, null, 0L, null, 0L, 2, false, ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? Integer.MAX_VALUE : 4, 0, null, c3617m, c5155q, 48, 48, 55288);
            AbstractC4237E3.m7395b(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? "Show less" : "More", AbstractC6075a.m10201l(c7735n, 0.0f, 5, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(c5115v02)).f16768a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16152m, c5155q, 48, 0, 65528);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            final int i12 = 1;
            m8541v2.f20721d = new InterfaceC5044e(i8, i12, str) { // from class: S4.s

                /* renamed from: m */
                public final /* synthetic */ int f15648m;

                /* renamed from: n */
                public final /* synthetic */ String f15649n;

                {
                    this.f15648m = i12;
                    this.f15649n = str;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    int i112 = this.f15648m;
                    C5155q c5155q3 = (C5155q) obj;
                    ((Integer) obj2).getClass();
                    switch (i112) {
                        case 0:
                            AbstractC4167m0.m7344a(this.f15649n, c5155q3, AbstractC5157r.m8587h0(1));
                            break;
                        default:
                            AbstractC4167m0.m7344a(this.f15649n, c5155q3, AbstractC5157r.m8587h0(1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m7345b(final boolean z8, final String str, final String str2, final String str3, final String str4, final boolean z9, final C0799B c0799b, final String str5, final int i8, final Integer num, final C0854p0 c0854p0, final InterfaceC5040a interfaceC5040a, final C10257p c10257p, final C10257p c10257p2, final InterfaceC5040a interfaceC5040a2, C5155q c5155q, final int i9) {
        int i10;
        InterfaceC5122Z interfaceC5122Z;
        int i11;
        boolean z10;
        C7735n c7735n;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1958902929);
        int i12 = i9 | (c5155q2.m8522h(z8) ? 4 : 2) | (c5155q2.m8520g(str) ? 32 : 16) | (c5155q2.m8520g(str2) ? 256 : 128) | (c5155q2.m8520g(str3) ? 2048 : 1024) | (c5155q2.m8520g(str4) ? 16384 : 8192) | (c5155q2.m8522h(z9) ? 131072 : 65536) | (c5155q2.m8524i(c0799b) ? 8388608 : 4194304) | (c5155q2.m8520g(str5) ? 67108864 : 33554432) | (c5155q2.m8516e(i8) ? 536870912 : 268435456);
        int i13 = (c5155q2.m8520g(num) ? 4 : 2) | (c5155q2.m8520g(c0854p0) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q2.m8520g(c10257p) ? 2048 : 1024) | (c5155q2.m8520g(c10257p2) ? 16384 : 8192) | (c5155q2.m8524i(interfaceC5040a2) ? 131072 : 65536);
        if ((i12 & 306783379) == 306783378 && (74899 & i13) == 74898 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            float m6840b = ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b();
            c5155q2.m8506Y(5004770);
            boolean z11 = (i12 & 1879048192) == 536870912;
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (z11 || m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            if (((Boolean) AbstractC10303E.m16465s(c5155q2, false, -1310006454, interfaceC5122Z2)).booleanValue()) {
                c5155q2.m8506Y(5004770);
                boolean m8520g = c5155q2.m8520g(interfaceC5122Z2);
                Object m8497O2 = c5155q2.m8497O();
                if (m8520g || m8497O2 == c5112u) {
                    m8497O2 = new C4160k(2, interfaceC5122Z2);
                    c5155q2.m8525i0(m8497O2);
                }
                c5155q2.m8536q(false);
                i10 = i12;
                interfaceC5122Z = interfaceC5122Z2;
                i11 = i13;
                z10 = false;
                AbstractC3780G1.m7013b(i8, str, str2, str3, (InterfaceC5040a) m8497O2, "This anime", null, c0854p0, false, null, c5155q2, (i12 & 7168) | ((i12 >> 27) & 14) | 196608 | (i12 & 112) | (i12 & 896) | ((i13 << 18) & 29360128), 832);
                c5155q2 = c5155q2;
            } else {
                i10 = i12;
                interfaceC5122Z = interfaceC5122Z2;
                i11 = i13;
                z10 = false;
            }
            c5155q2.m8536q(z10);
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n2, 1.0f), m6840b, 0.0f, m6840b, 14, 2);
            float f8 = 10;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), C7723b.f31608v, c5155q2, 6);
            int i14 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10201l);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C0269z0 c0269z0 = C0269z0.f889a;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            C4228D m6860b = m6858c.m6860b(AbstractC4233E.m7391f(c5155q2));
            C1519c m9662a = AbstractC5852a.m9662a(f8);
            InterfaceC7738q mo483j = c0269z0.mo536a(c7735n2, 1.0f, true).mo483j(!z9 ? AbstractC6093a.m10257b(c7735n2, c10257p2) : c7735n2);
            c5155q2.m8506Y(5004770);
            int i15 = i11;
            int i16 = i15 & 458752;
            boolean z12 = i16 == 131072;
            Object m8497O3 = c5155q2.m8497O();
            if (z12 || m8497O3 == c5112u) {
                c7735n = c7735n2;
                final int i17 = 0;
                m8497O3 = new InterfaceC5042c() { // from class: S4.v
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj) {
                        EnumC10262u enumC10262u = (EnumC10262u) obj;
                        switch (i17) {
                            case 0:
                                AbstractC5444k.m9028h(enumC10262u, "state");
                                if (enumC10262u.m16368b() || enumC10262u.m16367a()) {
                                    interfaceC5040a2.mo15a();
                                }
                                break;
                            default:
                                AbstractC5444k.m9028h(enumC10262u, "state");
                                if (enumC10262u.m16368b() || enumC10262u.m16367a()) {
                                    interfaceC5040a2.mo15a();
                                }
                                break;
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q2.m8525i0(m8497O3);
            } else {
                c7735n = c7735n2;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10258c = AbstractC6093a.m10258c(mo483j, (InterfaceC5042c) m8497O3);
            c5155q2.m8506Y(5004770);
            int i18 = i15 & 7168;
            boolean z13 = i18 == 2048;
            Object m8497O4 = c5155q2.m8497O();
            if (z13 || m8497O4 == c5112u) {
                m8497O4 = new C4196w(c10257p, 0);
                c5155q2.m8525i0(m8497O4);
            }
            c5155q2.m8536q(false);
            C7735n c7735n3 = c7735n;
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6093a.m10256a(m10258c, (InterfaceC5042c) m8497O4), m6858c, AbstractC5852a.m9662a(f8), 0.0f, c5155q2, 0, 4);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            InterfaceC7738q m7097a = AbstractC3918m0.m7097a(m6856a, ((C4370i0) c5155q2.m8530l(c5115v0)).f16768a);
            c5155q2.m8506Y(5004770);
            InterfaceC5122Z interfaceC5122Z3 = interfaceC5122Z;
            boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z3);
            Object m8497O5 = c5155q2.m8497O();
            if (m8520g2 || m8497O5 == c5112u) {
                m8497O5 = new C4160k(3, interfaceC5122Z3);
                c5155q2.m8525i0(m8497O5);
            }
            c5155q2.m8536q(false);
            AbstractC4362g2.m7469d((InterfaceC5040a) m8497O5, m7097a, false, m9662a, m6860b, null, null, AbstractC6929b.m12224b(1487489753, new C4070F(z8, str4), c5155q2), c5155q, 805306368, 484);
            AbstractC3487a.m6340k(0.0f, i8, ((i10 >> 27) & 14) | 384 | ((i15 << 3) & 112) | ((i15 << 12) & 458752), 0L, c0854p0, c5155q, c7735n3, num);
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
            C4228D m6860b2 = m6858c2.m6860b(AbstractC4233E.m7386a(c5155q));
            C1519c m9662a2 = AbstractC5852a.m9662a(f8);
            InterfaceC7738q mo483j2 = c0269z0.mo536a(c7735n3, 1.0f, true).mo483j(z9 ? AbstractC6093a.m10257b(c7735n3, c10257p2) : c7735n3);
            c5155q.m8506Y(5004770);
            boolean z14 = i16 == 131072;
            Object m8497O6 = c5155q.m8497O();
            if (z14 || m8497O6 == c5112u) {
                final int i19 = 1;
                m8497O6 = new InterfaceC5042c() { // from class: S4.v
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj) {
                        EnumC10262u enumC10262u = (EnumC10262u) obj;
                        switch (i19) {
                            case 0:
                                AbstractC5444k.m9028h(enumC10262u, "state");
                                if (enumC10262u.m16368b() || enumC10262u.m16367a()) {
                                    interfaceC5040a2.mo15a();
                                }
                                break;
                            default:
                                AbstractC5444k.m9028h(enumC10262u, "state");
                                if (enumC10262u.m16368b() || enumC10262u.m16367a()) {
                                    interfaceC5040a2.mo15a();
                                }
                                break;
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(m8497O6);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10258c2 = AbstractC6093a.m10258c(mo483j2, (InterfaceC5042c) m8497O6);
            c5155q.m8506Y(5004770);
            boolean z15 = i18 == 2048;
            Object m8497O7 = c5155q.m8497O();
            if (z15 || m8497O7 == c5112u) {
                m8497O7 = new C4196w(c10257p, 1);
                c5155q.m8525i0(m8497O7);
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7466a(interfaceC5040a, AbstractC3918m0.m7097a(AbstractC3692p.m6856a(AbstractC6093a.m10256a(m10258c2, (InterfaceC5042c) m8497O7), m6858c2, AbstractC5852a.m9662a(f8), 0.0f, c5155q, 0, 4), ((C4370i0) c5155q.m8530l(c5115v0)).f16768a), z9, m9662a2, m6860b2, null, null, null, AbstractC6929b.m12224b(1704728475, new C4073G(m6858c2, str5, c0799b), c5155q), c5155q, ((i15 >> 6) & 14) | 805306368 | ((i10 >> 9) & 896), 480);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(z8, str, str2, str3, str4, z9, c0799b, str5, i8, num, c0854p0, interfaceC5040a, c10257p, c10257p2, interfaceC5040a2, i9) { // from class: S4.x

                /* renamed from: A */
                public final /* synthetic */ InterfaceC5040a f15735A;

                /* renamed from: m */
                public final /* synthetic */ boolean f15736m;

                /* renamed from: n */
                public final /* synthetic */ String f15737n;

                /* renamed from: o */
                public final /* synthetic */ String f15738o;

                /* renamed from: p */
                public final /* synthetic */ String f15739p;

                /* renamed from: q */
                public final /* synthetic */ String f15740q;

                /* renamed from: r */
                public final /* synthetic */ boolean f15741r;

                /* renamed from: s */
                public final /* synthetic */ C0799B f15742s;

                /* renamed from: t */
                public final /* synthetic */ String f15743t;

                /* renamed from: u */
                public final /* synthetic */ int f15744u;

                /* renamed from: v */
                public final /* synthetic */ Integer f15745v;

                /* renamed from: w */
                public final /* synthetic */ C0854p0 f15746w;

                /* renamed from: x */
                public final /* synthetic */ InterfaceC5040a f15747x;

                /* renamed from: y */
                public final /* synthetic */ C10257p f15748y;

                /* renamed from: z */
                public final /* synthetic */ C10257p f15749z;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(18350081);
                    C0854p0 c0854p02 = this.f15746w;
                    C10257p c10257p3 = this.f15749z;
                    InterfaceC5040a interfaceC5040a3 = this.f15735A;
                    AbstractC4167m0.m7345b(this.f15736m, this.f15737n, this.f15738o, this.f15739p, this.f15740q, this.f15741r, this.f15742s, this.f15743t, this.f15744u, this.f15745v, c0854p02, this.f15747x, this.f15748y, c10257p3, interfaceC5040a3, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r89v0, types: [W.q] */
    /* renamed from: c */
    public static final void m7346c(final C4148g c4148g, final boolean z8, final String str, final C0799B c0799b, final List list, final C0854p0 c0854p0, final InterfaceC5046g interfaceC5046g, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final InterfaceC5042c interfaceC5042c3, final InterfaceC5042c interfaceC5042c4, final InterfaceC5044e interfaceC5044e, final C10257p c10257p, final C10257p c10257p2, final InterfaceC5040a interfaceC5040a, final C0396I c0396i, final InterfaceC0251q0 interfaceC0251q0, C5155q c5155q, final int i8) {
        boolean z9;
        C3679c c3679c;
        int i9;
        Media media;
        InterfaceC5122Z interfaceC5122Z;
        boolean z10;
        final InterfaceC5046g interfaceC5046g2;
        final List list2;
        Media media2;
        int i10;
        Media media3;
        InterfaceC5040a interfaceC5040a2;
        Object obj;
        InterfaceC5042c interfaceC5042c5;
        final C0799B c0799b2;
        C0799B c0799b3;
        List list3;
        InterfaceC5040a interfaceC5040a3;
        Media media4;
        List list4;
        InterfaceC5122Z interfaceC5122Z2;
        C0799B c0799b4;
        List list5;
        List list6;
        boolean z11;
        FillElement fillElement;
        C5155q c5155q2;
        final C4148g c4148g2 = c4148g;
        c5155q.m8509a0(186648775);
        int i11 = i8 | (c5155q.m8524i(c4148g2) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8520g(str) ? 256 : 128) | (c5155q.m8524i(c0799b) ? 2048 : 1024) | (c5155q.m8524i(list) ? 16384 : 8192) | (c5155q.m8520g(c0854p0) ? 131072 : 65536) | (c5155q.m8524i(interfaceC5046g) ? 1048576 : 524288) | (c5155q.m8524i(interfaceC5042c) ? 8388608 : 4194304) | (c5155q.m8524i(interfaceC5042c2) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5042c3) ? 536870912 : 268435456);
        int i12 = 3456 | (c5155q.m8524i(interfaceC5042c4) ? 4 : 2) | (c5155q.m8524i(interfaceC5044e) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q.m8520g(c0396i) ? 131072 : 65536) | (c5155q.m8520g(interfaceC0251q0) ? 1048576 : 524288);
        if ((306783379 & i11) == 306783378 && (i12 & 599187) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            final Media media5 = c4148g2.f15380a;
            Media m7335d = c4148g2.m7335d();
            C3679c c3679c2 = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            final boolean m6374O = AbstractC3488b.m6374O(media5.getFormat());
            int id = media5.getId();
            c5155q.m8506Y(5004770);
            boolean m8516e = c5155q.m8516e(id);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (m8516e || m8497O == obj2) {
                m8497O = AbstractC5157r.m8564S(EnumC4170n0.f15580n, c5112u);
                c5155q.m8525i0(m8497O);
            }
            final InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8522h = c5155q.m8522h(m6374O);
            Object m8497O2 = c5155q.m8497O();
            if (m8522h || m8497O2 == obj2) {
                C3208b c3208b = EnumC4170n0.f15583q;
                ArrayList arrayList = new ArrayList();
                c3208b.getClass();
                C1134c c1134c = new C1134c(0, c3208b);
                while (c1134c.hasNext()) {
                    Object next = c1134c.next();
                    EnumC4170n0 enumC4170n0 = (EnumC4170n0) next;
                    C1134c c1134c2 = c1134c;
                    if (!m6374O || enumC4170n0 != EnumC4170n0.f15581o) {
                        arrayList.add(next);
                    }
                    c1134c = c1134c2;
                }
                c5155q.m8525i0(arrayList);
                m8497O2 = arrayList;
            }
            List list7 = (List) m8497O2;
            c5155q.m8536q(false);
            int id2 = media5.getId();
            c5155q.m8506Y(5004770);
            boolean m8516e2 = c5155q.m8516e(id2);
            Object m8497O3 = c5155q.m8497O();
            if (m8516e2 || m8497O3 == obj2) {
                m8497O3 = AbstractC5157r.m8564S(EnumC4098O0.f15028o, c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O3;
            c5155q.m8536q(false);
            final List list8 = c4148g2.f15381b;
            List list9 = list8;
            boolean isEmpty = list9.isEmpty();
            final boolean z12 = !isEmpty;
            boolean z13 = (isEmpty && c0799b == null) ? false : true;
            c5155q.m8506Y(-1224400529);
            int i13 = i11 & 7168;
            int i14 = i11 & 3670016;
            boolean m8524i = (i13 == 2048 || c5155q.m8524i(c0799b)) | (i14 == 1048576) | c5155q.m8524i(media5) | c5155q.m8522h(z12) | c5155q.m8524i(c4148g2) | c5155q.m8524i(list8);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i || m8497O4 == obj2) {
                z9 = z13;
                c3679c = c3679c2;
                i9 = i11;
                media = m7335d;
                interfaceC5122Z = interfaceC5122Z4;
                z10 = false;
                interfaceC5046g2 = interfaceC5046g;
                m8497O4 = new InterfaceC5040a() { // from class: S4.i
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        C0799B c0799b5 = C0799B.this;
                        InterfaceC5046g interfaceC5046g3 = interfaceC5046g2;
                        if (c0799b5 != null) {
                            interfaceC5046g3.mo358l(Integer.valueOf(media5.getId()), c0799b5.f2866f, c0799b5.f2867g, AbstractC0802E.m1836b(c0799b5.f2864d));
                        } else if (z12) {
                            C4148g c4148g3 = c4148g2;
                            interfaceC5046g3.mo358l(Integer.valueOf(c4148g3.f15387h), "auto", c4148g3.f15382c.getApi(), ((EpisodeItem) AbstractC1147p.m2299K0(list8)).getDisplayNumber());
                        }
                        return C0900B.f3255a;
                    }
                };
                c4148g2 = c4148g2;
                list2 = list8;
                media2 = media5;
                c5155q.m8525i0(m8497O4);
            } else {
                z9 = z13;
                list2 = list8;
                c3679c = c3679c2;
                i9 = i11;
                media = m7335d;
                interfaceC5122Z = interfaceC5122Z4;
                z10 = false;
                media2 = media5;
                interfaceC5046g2 = interfaceC5046g;
            }
            InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O4;
            c5155q.m8536q(z10);
            c5155q.m8506Y(-1633490746);
            boolean m8524i2 = (i14 == 1048576) | c5155q.m8524i(c4148g2);
            Object m8497O5 = c5155q.m8497O();
            if (m8524i2 || m8497O5 == obj2) {
                m8497O5 = new C3828S2(interfaceC5046g2, 1, c4148g2);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) m8497O5;
            c5155q.m8536q(z10);
            Iterator it = c4148g2.m7334c().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                i10 = c4148g2.f15387h;
                if (!hasNext) {
                    media3 = 0;
                    break;
                } else {
                    media3 = it.next();
                    if (((Media) media3).getId() == i10) {
                        break;
                    }
                }
            }
            final Media media6 = media3;
            if (media6 == null) {
                media6 = media2;
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    interfaceC5040a2 = interfaceC5040a4;
                    obj = null;
                    break;
                } else {
                    obj = it2.next();
                    interfaceC5040a2 = interfaceC5040a4;
                    if (((C0799B) obj).f2861a == i10) {
                        break;
                    } else {
                        interfaceC5040a4 = interfaceC5040a2;
                    }
                }
            }
            C0799B c0799b5 = (C0799B) obj;
            c5155q.m8506Y(-1224400529);
            boolean m8524i3 = c5155q.m8524i(c4148g2) | c5155q.m8524i(c0799b5) | c5155q.m8524i(media6) | c5155q.m8524i(list2) | c5155q.m8524i(media);
            Object m8497O6 = c5155q.m8497O();
            if (m8524i3 || m8497O6 == obj2) {
                interfaceC5042c5 = interfaceC5042c6;
                c0799b2 = c0799b5;
                final Media media7 = media;
                c0799b3 = c0799b;
                list3 = list7;
                interfaceC5040a3 = interfaceC5040a2;
                media4 = media2;
                m8497O6 = new InterfaceC5042c() { // from class: S4.j
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj3) {
                        EpisodeItem episodeItem = (EpisodeItem) obj3;
                        AbstractC5444k.m9028h(episodeItem, "episode");
                        int i15 = C4148g.this.f15387h;
                        double number = episodeItem.getNumber();
                        boolean m6413z = AbstractC3488b.m6413z(c0799b2, episodeItem.getNumber());
                        Media media8 = media6;
                        String preferred = media8.getTitle().getPreferred();
                        String best = media8.getCoverImage().getBest();
                        Integer episodes = media8.getEpisodes();
                        List list10 = list2;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : list10) {
                            if (!EpisodeMetadataKt.episodeIsUnaired$default((EpisodeItem) obj4, media7, 0L, null, 12, null)) {
                                arrayList2.add(obj4);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                        int size = arrayList2.size();
                        int i16 = 0;
                        while (i16 < size) {
                            Object obj5 = arrayList2.get(i16);
                            i16++;
                            EpisodeItem episodeItem2 = (EpisodeItem) obj5;
                            arrayList3.add(new C0862x(episodeItem2.getNumber(), episodeItem2.getDistinctTitle()));
                        }
                        AbstractC3487a.m6343l0(i15, number, m6413z, preferred, best, episodes, arrayList3);
                        return C0900B.f3255a;
                    }
                };
                list4 = list2;
                c5155q.m8525i0(m8497O6);
            } else {
                list4 = list2;
                interfaceC5042c5 = interfaceC5042c6;
                c0799b2 = c0799b5;
                c0799b3 = c0799b;
                list3 = list7;
                interfaceC5040a3 = interfaceC5040a2;
                media4 = media2;
            }
            final InterfaceC5042c interfaceC5042c7 = (InterfaceC5042c) m8497O6;
            c5155q.m8536q(false);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10137L1, c5155q);
            final InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C2880c2.f10147N1, c5155q);
            final InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C2880c2.f10167R1, c5155q);
            final InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C2880c2.f10145N, c5155q);
            c5155q.m8506Y(5004770);
            boolean m8516e3 = c5155q.m8516e(i10);
            Object m8497O7 = c5155q.m8497O();
            if (m8516e3 || m8497O7 == obj2) {
                m8497O7 = AbstractC5157r.m8564S("", c5112u);
                c5155q.m8525i0(m8497O7);
            }
            final InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O7;
            c5155q.m8536q(false);
            EnumC2941u enumC2941u = (EnumC2941u) m8606z2.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8516e4 = c5155q.m8516e(i10) | c5155q.m8516e(enumC2941u.ordinal());
            Object m8497O8 = c5155q.m8497O();
            if (m8516e4 || m8497O8 == obj2) {
                m8497O8 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O8);
            }
            final InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O8;
            c5155q.m8536q(false);
            EnumC2941u enumC2941u2 = (EnumC2941u) m8606z2.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(list4) | c5155q.m8516e(enumC2941u2.ordinal());
            Object m8497O9 = c5155q.m8497O();
            if (m8520g || m8497O9 == obj2) {
                interfaceC5122Z2 = m8606z;
                m8497O9 = AbstractC3489c.m6468k0(AbstractC3489c.m6435O(list4), (EnumC2941u) m8606z2.getValue());
                c5155q.m8525i0(m8497O9);
            } else {
                interfaceC5122Z2 = m8606z;
            }
            final List list10 = (List) m8497O9;
            c5155q.m8536q(false);
            boolean z14 = ((EnumC4170n0) interfaceC5122Z3.getValue()) == EnumC4170n0.f15581o && !list9.isEmpty();
            boolean z15 = list4.size() > 12;
            c5155q.m8506Y(1849434622);
            Object m8497O10 = c5155q.m8497O();
            if (m8497O10 == obj2) {
                m8497O10 = AbstractC0203L.m520u(c5155q);
            }
            final C10257p c10257p3 = (C10257p) m8497O10;
            final boolean z16 = z14;
            c5155q.m8536q(false);
            final boolean z17 = z15;
            Double valueOf = c0799b2 != null ? Double.valueOf(c0799b2.f2864d) : null;
            c5155q.m8506Y(-1746271574);
            boolean m8520g2 = c5155q.m8520g(valueOf) | c5155q.m8520g(list4) | c5155q.m8520g(media6);
            Object m8497O11 = c5155q.m8497O();
            if (m8520g2 || m8497O11 == obj2) {
                c0799b4 = c0799b2;
                m8497O11 = AbstractC3489c.m6466j0(list4, c0799b2 != null ? Double.valueOf(c0799b2.f2864d) : null, new C2679x7(6, media6));
                c5155q.m8525i0(m8497O11);
            } else {
                c0799b4 = c0799b2;
            }
            EpisodeItem episodeItem = (EpisodeItem) m8497O11;
            c5155q.m8536q(false);
            Integer num = (Integer) interfaceC5122Z6.getValue();
            int intValue = num != null ? num.intValue() : AbstractC3489c.m6486w(list10, episodeItem);
            int size = list10.size() - 1;
            if (size < 0) {
                size = 0;
            }
            final int m6301E = AbstractC3487a.m6301E(intValue, 0, size);
            boolean m12354c1 = AbstractC7049p.m12354c1((String) interfaceC5122Z5.getValue());
            final boolean z18 = !m12354c1;
            if (m12354c1) {
                list5 = list4;
                C3934p1 c3934p1 = (C3934p1) AbstractC1147p.m2302N0(m6301E, list10);
                list6 = c3934p1 != null ? c3934p1.f14394b : null;
                if (list6 == null) {
                    list6 = C1157z.f3959m;
                }
            } else {
                list5 = list4;
                list6 = AbstractC3489c.m6470l0(AbstractC3489c.m6438R((String) interfaceC5122Z5.getValue(), list4), (EnumC2941u) m8606z2.getValue());
            }
            List m6470l0 = AbstractC3489c.m6470l0(list6, (EnumC2941u) m8606z2.getValue());
            final List list11 = list6;
            Media media8 = media6;
            Object obj3 = c4148g.m7333b().get(Integer.valueOf(i10));
            if (c4148g.m7334c().size() <= 1) {
                obj3 = null;
            }
            String str2 = (String) obj3;
            C3934p1 c3934p12 = (C3934p1) AbstractC1147p.m2302N0(m6301E, list10);
            String str3 = c3934p12 != null ? c3934p12.f14393a : null;
            if (list10.size() <= 1) {
                str3 = null;
            }
            int i15 = i9;
            final InterfaceC5122Z interfaceC5122Z7 = interfaceC5122Z2;
            final Media media9 = media;
            final C0799B c0799b6 = c0799b4;
            final List list12 = list5;
            final C4115U0 m7152C = AbstractC4002a.m7152C(c4148g, media8, m6470l0, AbstractC4112T0.m7291c(list11.size(), str2, str3, (String) interfaceC5122Z5.getValue()), interfaceC5044e, c5155q, (i15 & 14) | (Media.$stable << 3) | ((i12 << 9) & 57344), 32);
            C5155q c5155q3 = c5155q;
            int id3 = media4.getId();
            c5155q3.m8506Y(5004770);
            boolean m8516e5 = c5155q3.m8516e(id3);
            Object m8497O12 = c5155q3.m8497O();
            if (m8516e5 || m8497O12 == obj2) {
                m8497O12 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q3.m8525i0(m8497O12);
            }
            final InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) m8497O12;
            if (((Boolean) AbstractC10303E.m16465s(c5155q3, false, -1018946180, interfaceC5122Z8)).booleanValue()) {
                String best = media4.getCoverImage().getBest();
                String preferred = media4.getTitle().getPreferred();
                c5155q3.m8506Y(5004770);
                boolean m8520g3 = c5155q3.m8520g(interfaceC5122Z8);
                Object m8497O13 = c5155q3.m8497O();
                if (m8520g3 || m8497O13 == obj2) {
                    m8497O13 = new C4160k(0, interfaceC5122Z8);
                    c5155q3.m8525i0(m8497O13);
                }
                z11 = false;
                c5155q3.m8536q(false);
                AbstractC3780G1.m7035o(best, preferred, (InterfaceC5040a) m8497O13, c5155q3, 0);
            } else {
                z11 = false;
            }
            c5155q3.m8536q(z11);
            FillElement fillElement2 = AbstractC6079e.f24408c;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, z11);
            int i16 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, fillElement2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q3, i16, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, interfaceC0251q0.mo564a() + 30, 7);
            c5155q3.m8506Y(-1224400529);
            final Media media10 = media4;
            final boolean z19 = z9;
            final List list13 = list3;
            boolean m8524i4 = ((i12 & 14) == 4) | c5155q3.m8524i(media10) | c5155q3.m8524i(c4148g) | ((234881024 & i15) == 67108864) | c5155q3.m8520g(interfaceC5122Z8) | ((i12 & 3670016) == 1048576) | ((i15 & 112) == 32) | ((i15 & 896) == 256) | c5155q3.m8522h(z19) | (i13 == 2048 || c5155q3.m8524i(c0799b3)) | ((458752 & i15) == 131072) | c5155q3.m8520g(interfaceC5040a3) | ((i12 & 57344) == 16384) | c5155q3.m8524i(list12) | c5155q3.m8522h(m6374O) | c5155q3.m8520g(interfaceC5122Z3) | c5155q3.m8524i(list13) | c5155q3.m8522h(z16) | c5155q3.m8520g(interfaceC5122Z5) | c5155q3.m8520g(interfaceC5122Z7) | c5155q3.m8520g(m8606z2) | c5155q3.m8520g(c3679c) | c5155q3.m8524i(list10) | c5155q3.m8516e(m6301E) | c5155q3.m8520g(interfaceC5122Z6) | c5155q3.m8522h(z17) | c5155q3.m8524i(list11) | c5155q3.m8520g(m7152C) | c5155q3.m8524i(c0799b6) | c5155q3.m8524i(media9) | c5155q3.m8520g(interfaceC5042c5) | c5155q3.m8520g(interfaceC5042c7) | c5155q3.m8520g(m8606z4) | c5155q3.m8522h(z18) | c5155q3.m8520g(interfaceC5122Z) | c5155q3.m8520g(m8606z3) | ((i15 & 29360128) == 8388608) | ((1879048192 & i15) == 536870912);
            Object m8497O14 = c5155q3.m8497O();
            if (m8524i4 || m8497O14 == obj2) {
                final InterfaceC5040a interfaceC5040a5 = interfaceC5040a3;
                final C0799B c0799b7 = c0799b3;
                fillElement = fillElement2;
                final InterfaceC5042c interfaceC5042c8 = interfaceC5042c5;
                final InterfaceC5122Z interfaceC5122Z9 = interfaceC5122Z;
                final C3679c c3679c3 = c3679c;
                InterfaceC5042c interfaceC5042c9 = new InterfaceC5042c() { // from class: S4.l
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r12v10, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r5v41, types: [F6.z] */
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj4) {
                        C3679c c3679c4;
                        boolean z20;
                        Object obj5;
                        Object obj6;
                        Long airingAt;
                        Object obj7;
                        C3679c c3679c5;
                        String str4;
                        InterfaceC5122Z interfaceC5122Z10;
                        InterfaceC5122Z interfaceC5122Z11;
                        C10257p c10257p4;
                        Object obj8;
                        ArrayList arrayList2;
                        InterfaceC5042c interfaceC5042c10;
                        InterfaceC5042c interfaceC5042c11;
                        boolean z21;
                        ArrayList arrayList3;
                        ArrayList arrayList4;
                        String str5;
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj4;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                        Media media11 = media10;
                        InterfaceC5122Z interfaceC5122Z12 = interfaceC5122Z8;
                        InterfaceC0251q0 interfaceC0251q02 = interfaceC0251q0;
                        C4148g c4148g3 = c4148g;
                        AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3930o2((Object) media11, (Object) c4148g3, interfaceC5042c2, (Object) interfaceC5122Z12, (Object) interfaceC0251q02, 1), true, -1019998751), 3);
                        C0854p0 c0854p02 = c0854p0;
                        C10257p c10257p5 = c10257p2;
                        InterfaceC5040a interfaceC5040a6 = interfaceC5040a;
                        boolean z22 = z8;
                        String str6 = str;
                        boolean z23 = z19;
                        C0799B c0799b8 = C0799B.this;
                        C4100P c4100p = new C4100P(z22, media11, str6, z23, c0799b8, c0854p02, interfaceC5040a5, c10257p, c10257p5, interfaceC5040a6);
                        Media media12 = media11;
                        int i17 = 3;
                        AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(c4100p, true, 1856546584), 3);
                        List list14 = list12;
                        if (c0799b8 != null) {
                            C3947s c3947s = new C3947s(c0799b8, list14, media12, m6374O, 2);
                            media12 = media12;
                            AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(c3947s, true, 2052000430), 3);
                        }
                        InterfaceC5122Z interfaceC5122Z13 = interfaceC5122Z3;
                        List list15 = list13;
                        C10257p c10257p6 = c10257p3;
                        boolean z24 = z16;
                        interfaceC0425y.mo987b(null, new C6928a(new C3947s(list15, interfaceC5122Z13, c10257p6, z24, 3), true, -666883676));
                        int ordinal = ((EnumC4170n0) interfaceC5122Z13.getValue()).ordinal();
                        C3679c c3679c6 = c3679c3;
                        if (ordinal == 0) {
                            c3679c4 = c3679c6;
                            z20 = true;
                            AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C4076H(1, media12), true, -1883121392), 3);
                            NextAiringEpisode nextAiringEpisode = media12.getNextAiringEpisode();
                            if (nextAiringEpisode != null && (airingAt = nextAiringEpisode.getAiringAt()) != null) {
                                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C4103Q(airingAt.longValue(), media12), true, -778022309), 3);
                            }
                            if (media12.getGenres().isEmpty()) {
                                obj5 = null;
                            } else {
                                obj5 = null;
                                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C4076H(2, media12), true, -1327683285), 3);
                            }
                            AbstractC0203L.m501b(interfaceC0425y, obj5, new C6928a(new C4076H(3, media12), true, -1864727033), 3);
                            Trailer trailer = media12.getTrailer();
                            if (trailer != null) {
                                if (trailer.getWatchUrl() == null) {
                                    trailer = null;
                                }
                                if (trailer != null) {
                                    AbstractC0203L.m501b(interfaceC0425y, "trailer", new C6928a(new C3933p0(2, trailer), true, -1423327403), 2);
                                }
                            }
                            obj6 = null;
                            AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C4076H(0, media12), true, 1952277064), 3);
                        } else if (ordinal == 1) {
                            ArrayList m7334c = c4148g3.m7334c();
                            if (m7334c.size() > 1) {
                                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C4079I(m7334c, c4148g3, interfaceC5042c4, 0), true, 1732823444), 3);
                            }
                            int size2 = m7334c.size();
                            int i18 = 0;
                            while (true) {
                                if (i18 >= size2) {
                                    obj7 = null;
                                    break;
                                }
                                obj7 = m7334c.get(i18);
                                i18++;
                                if (((Media) obj7).getId() == c4148g3.f15387h) {
                                    break;
                                }
                            }
                            Media media13 = (Media) obj7;
                            if (media13 != null) {
                                String bannerImage = media13.getBannerImage();
                                if (bannerImage == null) {
                                    bannerImage = media13.getCoverImage().getBest();
                                }
                                c3679c5 = c3679c6;
                                str4 = bannerImage;
                            } else {
                                c3679c5 = c3679c6;
                                str4 = null;
                            }
                            InterfaceC5122Z interfaceC5122Z14 = interfaceC5122Z5;
                            InterfaceC5122Z interfaceC5122Z15 = interfaceC5122Z7;
                            if (z24) {
                                interfaceC5122Z10 = interfaceC5122Z15;
                                C4082J c4082j = new C4082J(c3679c5, list10, m6301E, interfaceC5122Z6, interfaceC5122Z14, interfaceC5122Z10, z17, c10257p6, m8606z2, list14);
                                interfaceC5122Z11 = interfaceC5122Z14;
                                c10257p4 = c10257p6;
                                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(c4082j, true, -1043191285), 3);
                            } else {
                                interfaceC5122Z10 = interfaceC5122Z15;
                                interfaceC5122Z11 = interfaceC5122Z14;
                                c10257p4 = c10257p6;
                            }
                            InterfaceC5122Z interfaceC5122Z16 = interfaceC5122Z11;
                            List list16 = list11;
                            List list17 = list16;
                            boolean isEmpty2 = list17.isEmpty();
                            C4115U0 c4115u0 = m7152C;
                            if (!isEmpty2) {
                                AbstractC0203L.m501b(interfaceC0425y, "episode-list-actions", new C6928a(new C3016L(list16, 2, c4115u0), true, -804324852), 2);
                            }
                            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
                            if (z24) {
                                interfaceC7738q = AbstractC6093a.m10256a(interfaceC7738q, new C3844W2(c10257p4, 2));
                            }
                            InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
                            boolean isEmpty3 = list17.isEmpty();
                            C0799B c0799b9 = c0799b6;
                            Media media14 = media9;
                            InterfaceC5042c interfaceC5042c12 = interfaceC5042c8;
                            InterfaceC5042c interfaceC5042c13 = interfaceC5042c7;
                            if (!isEmpty3 && ((EnumC2938t) interfaceC5122Z10.getValue()) == EnumC2938t.f10614p) {
                                ArrayList m2293E0 = AbstractC1147p.m2293E0(list16, c3679c5.m6839a());
                                interfaceC0425y.mo988c(m2293E0.size(), new C0513u(new C2715b(9), 17, m2293E0), new C1012Z(5, m2293E0, false), new C6928a(new C4111T(m2293E0, c3679c5, interfaceC7738q2, c0799b9, media14, interfaceC5042c12, interfaceC5042c13), true, -1091073711));
                                c3679c4 = c3679c5;
                                z20 = true;
                            } else if (list17.isEmpty()) {
                                c3679c4 = c3679c5;
                                z20 = true;
                                if (z18) {
                                    obj8 = null;
                                    i17 = 3;
                                    AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3022S(1, interfaceC5122Z16), true, 1901689913), 3);
                                } else {
                                    obj8 = null;
                                    i17 = 3;
                                    if (c4148g3.f15388i) {
                                        AbstractC0203L.m501b(interfaceC0425y, null, AbstractC4136c.f15307d, 3);
                                    } else {
                                        AbstractC0203L.m501b(interfaceC0425y, null, AbstractC4136c.f15308e, 3);
                                    }
                                }
                                obj6 = obj8;
                            } else {
                                c3679c4 = c3679c5;
                                z20 = true;
                                interfaceC0425y = interfaceC0425y;
                                interfaceC0425y.mo988c(list16.size(), new C0513u(new C2715b(10), 18, list16), new C4108S(1, list16, false), new C6928a(new C4114U(list16, c4115u0, c0799b9, list16, str4, media12, interfaceC7738q2, media14, interfaceC5042c12, interfaceC5042c13, m8606z4), true, -1091073711));
                            }
                            obj8 = null;
                            i17 = 3;
                            obj6 = obj8;
                        } else {
                            if (ordinal != 2) {
                                throw new C0907f();
                            }
                            ArrayList m7338g = c4148g3.m7338g();
                            if (m7338g.size() <= 1) {
                                m7338g = null;
                            }
                            ?? r52 = C1157z.f3959m;
                            if (m7338g == null) {
                                m7338g = r52;
                            }
                            ArrayList m7337f = c4148g3.m7337f();
                            C3208b c3208b2 = EnumC4122W1.f15229t;
                            int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(c3208b2, 10));
                            if (m2224c0 < 16) {
                                m2224c0 = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                            Iterator it3 = c3208b2.iterator();
                            while (it3.hasNext()) {
                                Object next2 = it3.next();
                                EnumC4122W1 enumC4122W1 = (EnumC4122W1) next2;
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj9 : m7338g) {
                                    if (((C4119V1) obj9).m7323a() == enumC4122W1) {
                                        arrayList5.add(obj9);
                                    }
                                }
                                linkedHashMap.put(next2, arrayList5);
                            }
                            C3208b c3208b3 = EnumC4098O0.f15031r;
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it4 = c3208b3.iterator();
                            while (it4.hasNext()) {
                                Object next3 = it4.next();
                                EnumC4098O0 enumC4098O0 = (EnumC4098O0) next3;
                                int ordinal2 = enumC4098O0.ordinal();
                                if (ordinal2 != 0) {
                                    if (ordinal2 != 6) {
                                        if (((List) linkedHashMap.get(enumC4098O0.f15033n)) != null && (!r11.isEmpty())) {
                                        }
                                    } else if (!m7337f.isEmpty()) {
                                    }
                                }
                                arrayList6.add(next3);
                            }
                            InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z9;
                            EnumC4098O0 enumC4098O02 = arrayList6.contains((EnumC4098O0) interfaceC5122Z17.getValue()) ? (EnumC4098O0) interfaceC5122Z17.getValue() : EnumC4098O0.f15028o;
                            if (arrayList6.size() > 2) {
                                AbstractC0203L.m501b(interfaceC0425y, "related-filters", new C6928a(new C4079I(arrayList6, enumC4098O02, interfaceC5122Z17, 1), true, -1658928013), 2);
                            }
                            InterfaceC5122Z interfaceC5122Z18 = m8606z3;
                            C6928a c6928a = new C6928a(new C3021Q(1, interfaceC5122Z18), true, 726154127);
                            boolean z25 = ((EnumC2807F) interfaceC5122Z18.getValue()) == EnumC2807F.f9914p;
                            EnumC4098O0 enumC4098O03 = EnumC4098O0.f15029p;
                            InterfaceC5042c interfaceC5042c14 = interfaceC5042c;
                            InterfaceC5042c interfaceC5042c15 = interfaceC5042c3;
                            if (enumC4098O02 != enumC4098O03) {
                                EnumC4122W1 enumC4122W12 = enumC4098O02.f15033n;
                                if (enumC4122W12 == null) {
                                    arrayList4 = m7338g;
                                } else {
                                    ?? r12 = (List) linkedHashMap.get(enumC4122W12);
                                    arrayList4 = r52;
                                    if (r12 != null) {
                                        arrayList4 = r12;
                                    }
                                }
                                if (!arrayList4.isEmpty()) {
                                    if (enumC4122W12 == null || (str5 = enumC4122W12.name()) == null) {
                                        str5 = "ALL";
                                    }
                                    arrayList2 = m7338g;
                                    AbstractC0203L.m501b(interfaceC0425y, "shelf-".concat(str5), new C6928a(new C4079I(enumC4122W12, arrayList4, c6928a, 2), true, -1730434619), 2);
                                    interfaceC5042c10 = interfaceC5042c14;
                                    interfaceC5042c11 = interfaceC5042c15;
                                    interfaceC0425y.mo988c(arrayList4.size(), new C0513u(new C3906j3(1), 15, arrayList4), new C4108S(0, arrayList4, false), new C6928a(new C3896h3(arrayList4, z25, interfaceC5042c10, interfaceC5042c11, 1), true, -632812321));
                                    z21 = true;
                                    if (m7337f.isEmpty() && (enumC4098O02 == EnumC4098O0.f15028o || enumC4098O02 == enumC4098O03)) {
                                        if (z21) {
                                            c6928a = null;
                                        }
                                        AbstractC0203L.m501b(interfaceC0425y, "suggested-header", new C6928a(new C3016L(m7337f, 3, c6928a), true, 98890987), 2);
                                        arrayList3 = m7337f;
                                        interfaceC0425y.mo988c(m7337f.size(), new C0513u(new C3906j3(2), 16, m7337f), new C1012Z(4, m7337f, false), new C6928a(new C3896h3(arrayList3, z25, interfaceC5042c10, interfaceC5042c11, 2), true, -632812321));
                                    } else {
                                        arrayList3 = m7337f;
                                    }
                                    if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
                                        AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C4097O(c4148g3, 0), true, 337757420), 3);
                                    }
                                    c3679c4 = c3679c6;
                                    z20 = true;
                                    obj6 = null;
                                    i17 = 3;
                                }
                            }
                            arrayList2 = m7338g;
                            interfaceC5042c10 = interfaceC5042c14;
                            interfaceC5042c11 = interfaceC5042c15;
                            z21 = false;
                            if (m7337f.isEmpty()) {
                            }
                            arrayList3 = m7337f;
                            if (arrayList2.isEmpty()) {
                                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C4097O(c4148g3, 0), true, 337757420), 3);
                            }
                            c3679c4 = c3679c6;
                            z20 = true;
                            obj6 = null;
                            i17 = 3;
                        }
                        AbstractC0203L.m501b(interfaceC0425y, obj6, new C6928a(new C3933p0(3, c3679c4), z20, -1000367847), i17);
                        return C0900B.f3255a;
                    }
                };
                c5155q3 = c5155q;
                c5155q3.m8525i0(interfaceC5042c9);
                m8497O14 = interfaceC5042c9;
            } else {
                fillElement = fillElement2;
            }
            c5155q3.m8536q(false);
            C5155q c5155q4 = c5155q3;
            AbstractC12295c.m19526c(fillElement, c0396i, m10192c, null, null, null, false, (InterfaceC5042c) m8497O14, c5155q4, ((i12 >> 12) & 112) | 6, 248);
            c5155q2 = c5155q4;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(z8, str, c0799b, list, c0854p0, interfaceC5046g, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC5044e, c10257p, c10257p2, interfaceC5040a, c0396i, interfaceC0251q0, i8) { // from class: S4.m

                /* renamed from: A */
                public final /* synthetic */ InterfaceC5040a f15549A;

                /* renamed from: B */
                public final /* synthetic */ C0396I f15550B;

                /* renamed from: C */
                public final /* synthetic */ InterfaceC0251q0 f15551C;

                /* renamed from: n */
                public final /* synthetic */ boolean f15553n;

                /* renamed from: o */
                public final /* synthetic */ String f15554o;

                /* renamed from: p */
                public final /* synthetic */ C0799B f15555p;

                /* renamed from: q */
                public final /* synthetic */ List f15556q;

                /* renamed from: r */
                public final /* synthetic */ C0854p0 f15557r;

                /* renamed from: s */
                public final /* synthetic */ InterfaceC5046g f15558s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5042c f15559t;

                /* renamed from: u */
                public final /* synthetic */ InterfaceC5042c f15560u;

                /* renamed from: v */
                public final /* synthetic */ InterfaceC5042c f15561v;

                /* renamed from: w */
                public final /* synthetic */ InterfaceC5042c f15562w;

                /* renamed from: x */
                public final /* synthetic */ InterfaceC5044e f15563x;

                /* renamed from: y */
                public final /* synthetic */ C10257p f15564y;

                /* renamed from: z */
                public final /* synthetic */ C10257p f15565z;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(4097);
                    C0854p0 c0854p02 = this.f15557r;
                    InterfaceC0251q0 interfaceC0251q02 = this.f15551C;
                    AbstractC4167m0.m7346c(C4148g.this, this.f15553n, this.f15554o, this.f15555p, this.f15556q, c0854p02, this.f15558s, this.f15559t, this.f15560u, this.f15561v, this.f15562w, this.f15563x, this.f15564y, this.f15565z, this.f15549A, this.f15550B, interfaceC0251q02, (C5155q) obj4, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: d */
    public static final void m7347d(final EpisodeItem episodeItem, final String str, final boolean z8, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final float f8, final boolean z9, final InterfaceC5040a interfaceC5040a3, final C3419n0 c3419n0, final boolean z10, final InterfaceC5042c interfaceC5042c, final InterfaceC7738q interfaceC7738q, final boolean z11, C5155q c5155q, final int i8) {
        InterfaceC7738q m10181g;
        boolean z12;
        C1388j c1388j;
        C1386i c1386i;
        String str2;
        C7730i c7730i;
        boolean z13;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(437484827);
        int i9 = i8 | (c5155q2.m8520g(episodeItem) ? 4 : 2) | (c5155q2.m8520g(str) ? 32 : 16) | (c5155q2.m8522h(z8) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024) | (c5155q2.m8524i(interfaceC5040a2) ? 16384 : 8192) | (c5155q2.m8514d(f8) ? 131072 : 65536) | (c5155q2.m8522h(z9) ? 1048576 : 524288) | (c5155q2.m8524i(interfaceC5040a3) ? 8388608 : 4194304) | (c5155q2.m8520g(c3419n0) ? 67108864 : 33554432) | (c5155q2.m8522h(z10) ? 536870912 : 268435456);
        int i10 = (c5155q2.m8524i(interfaceC5042c) ? (char) 4 : (char) 2) | (c5155q2.m8520g(interfaceC7738q) ? ' ' : (char) 16) | (c5155q2.m8522h(z11) ? (char) 256 : (char) 128);
        if ((306783379 & i9) == 306783378 && (i10 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            float f9 = 6;
            InterfaceC7738q m11426u = AbstractC6513v.m11426u(AbstractC6075a.m10198i(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b(), f9), z11 ? 0.38f : 1.0f);
            if (z11) {
                Object m506g = AbstractC0203L.m506g(-2114273115, 1849434622, c5155q2);
                if (m506g == C5145l.f20694a) {
                    m506g = new C3906j3(3);
                    c5155q2.m8525i0(m506g);
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m5612a = AbstractC3225m.m5612a(c7735n, false, (InterfaceC5042c) m506g);
                c5155q2.m8536q(false);
                m10181g = m5612a;
            } else {
                c5155q2.m8506Y(-2114041886);
                float f10 = 12;
                m10181g = AbstractC6065a.m10181g(AbstractC10102f.m16047N(AbstractC3682f.m6850c(c7735n, AbstractC1523g.m3266b(f10), 0.0f, c5155q2, 6, 6), AbstractC1523g.m3266b(f10)), null, null, null, interfaceC5040a2, interfaceC5040a, 47);
                c5155q2.m8536q(false);
            }
            InterfaceC7738q m10206b = AbstractC6078d.m10206b(AbstractC6075a.m10199j(m11426u.mo483j(m10181g), 0.0f, 4, 1));
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10206b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m589b);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i4);
            }
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c);
            float f11 = 10;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10225p(c7735n, 132), 1.7777778f), AbstractC1523g.m3266b(f11));
            C7730i c7730i2 = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i2, false);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m16047N);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e);
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i4);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            AbstractC3780G1.m7041u(AbstractC3780G1.m7018d0(episodeItem.getImage(), str), z8, AbstractC6079e.f24408c, null, false, c5155q, ((i9 >> 3) & 112) | 384, 24);
            c5155q.m8506Y(-259778657);
            if (episodeItem.getFiller()) {
                z12 = false;
                AbstractC3488b.m6392e(48, 0, c5155q, AbstractC6075a.m10197h(c6076b.mo590a(c7735n, c7730i2), 5), true);
            } else {
                z12 = false;
            }
            c5155q.m8536q(z12);
            String m8427F = AbstractC5147m.m8427F("EP ", episodeItem.getDisplayNumber());
            C7730i c7730i3 = C7723b.f31607u;
            C7730i c7730i4 = C7723b.f31601o;
            float f12 = 5;
            AbstractC3902j.m7094f(m8427F, AbstractC6075a.m10197h(c6076b.mo590a(c7735n, f8 > 0.01f ? c7730i4 : c7730i3), f12), null, null, 0L, 0L, false, c5155q, 0, 124);
            AbstractC3488b.m6402j(f8, (i9 >> 15) & 14, c5155q, AbstractC6075a.m10198i(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31606t), 1.0f), f9, f12));
            int i13 = i9 >> 24;
            AbstractC3780G1.m7040t(c3419n0, AbstractC10102f.m16047N(c6076b.m10202b(), AbstractC1523g.m3266b(f11)), true, c5155q, (i13 & 14) | 384);
            c5155q.m8536q(true);
            boolean z14 = (z11 || interfaceC5042c == null) ? false : true;
            boolean z15 = (z11 || interfaceC5040a3 == null) ? false : true;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10212c(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), 13, 0.0f, 0.0f, 0.0f, 14);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i2, false);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c1388j = c1388j2;
                c5155q.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m587e2);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                c1386i = c1386i4;
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i);
            } else {
                c1386i = c1386i4;
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c3);
            InterfaceC7738q mo590a = c6076b.mo590a(c7735n, C7723b.f31602p);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, mo590a);
            c5155q.m8513c0();
            boolean z16 = z14;
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n4);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c4);
            String distinctTitle = episodeItem.getDistinctTitle();
            String m8427F2 = distinctTitle == null ? AbstractC5147m.m8427F("Episode ", episodeItem.getDisplayNumber()) : distinctTitle;
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(m8427F2, AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, z15 ? f15568c : 0, 0.0f, 11), 0L, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16147h, c5155q, 0, 3120, 55292);
            if (z11) {
                LocalDate episodeAirDate = EpisodeMetadataKt.episodeAirDate(episodeItem.getAirDate());
                str2 = episodeAirDate == null ? "Not released yet" : AbstractC5147m.m8427F("Airs ", episodeAirDate.format(f15567b));
            } else if (distinctTitle != null) {
                str2 = AbstractC5147m.m8443n("Episode ", episodeItem.getDisplayNumber(), episodeItem.getDubbed() ? "  •  Dub" : "");
            } else {
                str2 = episodeItem.getDubbed() ? "Dub" : null;
            }
            c5155q.m8506Y(-1418789870);
            if (str2 != null) {
                AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n, 0.0f, 3, z16 ? 34 : 0, 0.0f, 9), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16150k, c5155q, 0, 3120, 55288);
                c5155q2 = c5155q;
            } else {
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            c5155q2.m8506Y(2044472496);
            if (z15) {
                C5155q c5155q3 = c5155q2;
                c7730i = c7730i3;
                z13 = true;
                AbstractC3487a.m6330f(z9, interfaceC5040a3, AbstractC6078d.m10208d(c6076b.mo590a(c7735n, c7730i4), 11, -11), 0.0f, c5155q3, (i9 >> 18) & 126);
                c5155q2 = c5155q3;
            } else {
                c7730i = c7730i3;
                z13 = true;
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(2044500038);
            if (z16) {
                AbstractC5444k.m9025e(interfaceC5042c);
                float f13 = 11;
                AbstractC3780G1.m7042v(c3419n0, z10, interfaceC5042c, AbstractC6078d.m10208d(c6076b.mo590a(c7735n, c7730i), f13, f13), 0.0f, c5155q2, i13 & 126);
            }
            AbstractC5147m.m8422A(c5155q2, false, z13, z13);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(str, z8, interfaceC5040a, interfaceC5040a2, f8, z9, interfaceC5040a3, c3419n0, z10, interfaceC5042c, interfaceC7738q, z11, i8) { // from class: S4.o

                /* renamed from: n */
                public final /* synthetic */ String f15589n;

                /* renamed from: o */
                public final /* synthetic */ boolean f15590o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5040a f15591p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5040a f15592q;

                /* renamed from: r */
                public final /* synthetic */ float f15593r;

                /* renamed from: s */
                public final /* synthetic */ boolean f15594s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5040a f15595t;

                /* renamed from: u */
                public final /* synthetic */ C3419n0 f15596u;

                /* renamed from: v */
                public final /* synthetic */ boolean f15597v;

                /* renamed from: w */
                public final /* synthetic */ InterfaceC5042c f15598w;

                /* renamed from: x */
                public final /* synthetic */ InterfaceC7738q f15599x;

                /* renamed from: y */
                public final /* synthetic */ boolean f15600y;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    EpisodeItem episodeItem2 = EpisodeItem.this;
                    InterfaceC7738q interfaceC7738q2 = this.f15599x;
                    boolean z17 = this.f15600y;
                    AbstractC4167m0.m7347d(episodeItem2, this.f15589n, this.f15590o, this.f15591p, this.f15592q, this.f15593r, this.f15594s, this.f15595t, this.f15596u, this.f15597v, this.f15598w, interfaceC7738q2, z17, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0631, code lost:
    
        if (r19 != null) goto L214;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0576 A[EDGE_INSN: B:126:0x0576->B:127:0x0576 BREAK  A[LOOP:0: B:113:0x0549->B:186:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[LOOP:0: B:113:0x0549->B:186:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x048e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7348e(final Media media, final String str, InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, float f8, Integer num, C5155q c5155q, final int i8, final int i9) {
        int i10;
        float f9;
        int i11;
        final Integer num2;
        String bannerImage;
        int i12;
        C1386i c1386i;
        Object m8497O;
        Object obj;
        InterfaceC7738q m13014c;
        int i13;
        C1386i c1386i2;
        int i14;
        C11428g c11428g;
        Object obj2;
        boolean z8;
        String str2;
        final float f10;
        boolean z9;
        final InterfaceC5042c interfaceC5042c2 = interfaceC5042c;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(media, "info");
        AbstractC5444k.m9028h(interfaceC5042c2, "onStudioClick");
        AbstractC5444k.m9028h(interfaceC5040a, "onCoverClick");
        c5155q2.m8509a0(1850114383);
        if ((i8 & 6) == 0) {
            i10 = ((i8 & 8) == 0 ? c5155q2.m8520g(media) : c5155q2.m8524i(media) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q2.m8520g(str) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5042c2) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        int i15 = i9 & 16;
        if (i15 != 0) {
            i10 |= 24576;
        } else if ((i8 & 24576) == 0) {
            f9 = f8;
            i10 |= c5155q2.m8514d(f9) ? 16384 : 8192;
            i11 = i9 & 32;
            if (i11 == 0) {
                i10 |= 196608;
                num2 = num;
            } else {
                num2 = num;
                if ((i8 & 196608) == 0) {
                    i10 |= c5155q2.m8520g(num2) ? 131072 : 65536;
                }
            }
            if ((i10 & 74899) == 74898 || !c5155q2.m8487E()) {
                float f11 = i15 == 0 ? 0 : f9;
                String str3 = null;
                str3 = null;
                Integer num3 = i11 == 0 ? null : num2;
                C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
                bannerImage = media.getBannerImage();
                if (bannerImage == null) {
                    bannerImage = media.getCoverImage().getBest();
                }
                float f12 = (!c3679c.m6845g() ? 230 : 190) + f11;
                C7735n c7735n = C7735n.f31624m;
                InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), (!c3679c.m6845g() ? 330 : 286) + f11);
                C7730i c7730i = C7723b.f31599m;
                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                i12 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10216g);
                InterfaceC1392l.f4899d.getClass();
                String str4 = bannerImage;
                InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(interfaceC5040a2);
                }
                C1386i c1386i3 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m587e);
                C1386i c1386i4 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m8533n);
                c1386i = C1390k.f4896g;
                float f13 = f11;
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
                }
                C1386i c1386i5 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c);
                C6076b c6076b = C6076b.f24403a;
                InterfaceC7738q m10216g2 = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), f12);
                C1001N c1001n = C1029i.f3679a;
                int i16 = i10;
                AbstractC7585p.m13184c(str4, null, m10216g2, null, c1001n, c5155q2, 1572912, 4024);
                InterfaceC7738q m10216g3 = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), f12);
                c5155q2.m8506Y(1849434622);
                m8497O = c5155q2.m8497O();
                obj = C5145l.f20694a;
                if (m8497O == obj) {
                    m8497O = C4117V.f15192m;
                    c5155q2.m8525i0(m8497O);
                }
                c5155q2.m8536q(false);
                m13014c = AbstractC7501g.m13014c(m10216g3, new C6365P(4), (InterfaceC5042c) m8497O);
                AbstractC0254s.m583a(m13014c, c5155q2, 0);
                AbstractC3780G1.m7025h(f13, null, new C6450e(78), c5155q2, ((i16 >> 12) & 14) | 384, 2);
                C7730i c7730i2 = C7723b.f31605s;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, c7730i2), 1.0f), c3679c.m6840b(), 10);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(14), C7723b.f31610x, c5155q2, 54);
                i13 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(interfaceC5040a2);
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m589b);
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m8533n2);
                if (c5155q2.f20739O && AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                    c1386i2 = c1386i;
                } else {
                    c1386i2 = c1386i;
                    AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i2);
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c2);
                int i17 = !c3679c.m6845g() ? 126 : 98;
                float f14 = 12;
                AbstractC5148m0 abstractC5148m0 = AbstractC4380k0.f16860a;
                InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC3918m0.m7099c(AbstractC10102f.m16044K(AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6075a.m10193d(AbstractC6079e.m10225p(c7735n, i17), 0.6666667f), AbstractC5852a.m9664c(f14, 0.0f, f14, 0.0f, 10), 0.0f, c5155q, 0, 6), AbstractC5852a.m9664c(f14, 0.0f, f14, 0.0f, 10)), 1, ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16745A, AbstractC5852a.m9664c(f14, 0.0f, f14, 0.0f, 10)), ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16768a), false, "View larger cover", null, interfaceC5040a, 5);
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                i14 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10179e);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(interfaceC5040a2);
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q, m587e2);
                AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n3);
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                    AbstractC10303E.m16437A(i14, c5155q, i14, c1386i2);
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c3);
                AbstractC7585p.m13184c(media.getCoverImage().getBest(), media.getTitle().getPreferred(), AbstractC6079e.f24408c, null, c1001n, c5155q, 1573248, 4024);
                c11428g = AbstractC3489c.f12671d;
                if (c11428g == null) {
                    C11427f c11427f = new C11427f("Filled.ZoomIn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i18 = AbstractC11418H.f48460a;
                    long j8 = C10548x.f44714b;
                    C10525d0 c10525d0 = new C10525d0(j8);
                    C5144k0 c5144k0 = new C5144k0(3);
                    c5144k0.m8413q(15.5f, 14.0f);
                    c5144k0.m8410n(-0.79f);
                    c5144k0.m8412p(-0.28f, -0.27f);
                    c5144k0.m8406j(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
                    c5144k0.m8406j(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
                    c5144k0.m8414r(3.0f, 5.91f, 3.0f, 9.5f);
                    c5144k0.m8414r(5.91f, 16.0f, 9.5f, 16.0f);
                    c5144k0.m8407k(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
                    c5144k0.m8412p(0.27f, 0.28f);
                    c5144k0.m8421y(0.79f);
                    c5144k0.m8412p(5.0f, 4.99f);
                    c5144k0.m8411o(20.49f, 19.0f);
                    c5144k0.m8412p(-4.99f, -5.0f);
                    c5144k0.m8405i();
                    c5144k0.m8413q(9.5f, 14.0f);
                    c5144k0.m8406j(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
                    c5144k0.m8414r(7.01f, 5.0f, 9.5f, 5.0f);
                    c5144k0.m8414r(14.0f, 7.01f, 14.0f, 9.5f);
                    c5144k0.m8414r(11.99f, 14.0f, 9.5f, 14.0f);
                    c5144k0.m8405i();
                    C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
                    C10525d0 c10525d02 = new C10525d0(j8);
                    C5144k0 c5144k02 = new C5144k0(3);
                    c5144k02.m8413q(12.0f, 10.0f);
                    c5144k02.m8410n(-2.0f);
                    c5144k02.m8421y(2.0f);
                    c5144k02.m8409m(9.0f);
                    c5144k02.m8421y(-2.0f);
                    c5144k02.m8409m(7.0f);
                    c5144k02.m8420x(9.0f);
                    c5144k02.m8410n(2.0f);
                    c5144k02.m8420x(7.0f);
                    c5144k02.m8410n(1.0f);
                    c5144k02.m8421y(2.0f);
                    c5144k02.m8410n(2.0f);
                    c5144k02.m8421y(1.0f);
                    c5144k02.m8405i();
                    C11427f.m18650a(c11427f, c5144k02.f20693a, 0, c10525d02);
                    c11428g = c11427f.m18651b();
                    AbstractC3489c.f12671d = c11428g;
                }
                float f15 = 4;
                AbstractC4239F0.m7398b(c11428g, null, AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31607u), 6), 24), AbstractC1523g.f5359a), C10548x.m17061c(0.72f, C10548x.f44714b), AbstractC10513V.f44630a), f15), C10548x.f44717e, c5155q, 3120, 0);
                c5155q.m8536q(true);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 0.0f, 0.0f, 0.0f, f15, 7);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                int i19 = c5155q.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10201l);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(interfaceC5040a2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q, m591a);
                AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n4);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i19))) {
                    AbstractC10303E.m16437A(i19, c5155q, i19, c1386i2);
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c4);
                AbstractC3488b.m6400i(str, media.getTitle().getPreferred(), AbstractC6075a.m10201l(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), c3679c.m6845g() ? 76 : 60), 0.0f, 0.0f, 0.0f, f15, 7), c7730i2, AbstractC6929b.m12224b(-442535620, new C4120W(0, media), c5155q), c5155q, ((i16 >> 3) & 14) | 27648, 0);
                Iterator<T> it = media.getStudios().getNodes().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    StudioNode studioNode = (StudioNode) obj2;
                    if (studioNode.isAnimationStudio()) {
                        String name = studioNode.getName();
                        if (!(name == null || AbstractC7049p.m12354c1(name))) {
                            z9 = true;
                            if (!z9) {
                                break;
                            }
                        }
                    }
                    z9 = false;
                    if (!z9) {
                    }
                }
                StudioNode studioNode2 = (StudioNode) obj2;
                c5155q.m8506Y(-80469909);
                if (studioNode2 == null) {
                    interfaceC5042c2 = interfaceC5042c;
                    z8 = false;
                } else {
                    String name2 = studioNode2.getName();
                    if (name2 == null) {
                        name2 = "";
                    }
                    boolean z10 = studioNode2.getId() > 0;
                    c5155q.m8506Y(-1633490746);
                    boolean m8520g = ((i16 & 896) == 256) | c5155q.m8520g(studioNode2);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g || m8497O2 == obj) {
                        interfaceC5042c2 = interfaceC5042c;
                        z8 = false;
                        m8497O2 = new C4169n(interfaceC5042c2, studioNode2, 0);
                        c5155q.m8525i0(m8497O2);
                    } else {
                        interfaceC5042c2 = interfaceC5042c;
                        z8 = false;
                    }
                    c5155q.m8536q(z8);
                    m7365v(z8 ? 1 : 0, (InterfaceC5040a) m8497O2, c5155q, name2, z10);
                }
                c5155q.m8536q(z8);
                Integer averageScore = media.getAverageScore();
                String m511l = averageScore != null ? AbstractC0203L.m511l(averageScore.intValue(), "% score") : null;
                Integer popularity = media.getPopularity();
                if (popularity != null) {
                    if (!(popularity.intValue() > 0)) {
                        popularity = null;
                    }
                    if (popularity != null) {
                        str2 = AbstractC3488b.m6409t(popularity.intValue()).concat(" members");
                        if (!AbstractC5444k.m9023c(media.getFormat(), "MANGA")) {
                            if (num3 != null) {
                                Integer num4 = num3.intValue() > 0 ? num3 : null;
                                if (num4 != null) {
                                    str3 = AbstractC0203L.m511l(num4.intValue(), " chapters");
                                }
                            }
                            str3 = "Ongoing";
                        } else if (AbstractC3488b.m6374O(media.getFormat())) {
                            Integer duration = media.getDuration();
                            if (duration != null) {
                                str3 = AbstractC0203L.m511l(duration.intValue(), " min");
                            }
                        } else {
                            Integer episodes = media.getEpisodes();
                            if (episodes != null) {
                                str3 = AbstractC0203L.m511l(episodes.intValue(), " episodes");
                            }
                        }
                        AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m511l, str2, str3}), " · ", null, null, 0, null, null, 62), AbstractC6075a.m10201l(c7735n, 0.0f, f15, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q, 48, 0, 65528);
                        c5155q2 = c5155q;
                        AbstractC5147m.m8422A(c5155q2, true, true, true);
                        num2 = num3;
                        f10 = f13;
                    }
                }
                str2 = null;
                if (!AbstractC5444k.m9023c(media.getFormat(), "MANGA")) {
                }
                AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m511l, str2, str3}), " · ", null, null, 0, null, null, 62), AbstractC6075a.m10201l(c7735n, 0.0f, f15, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q, 48, 0, 65528);
                c5155q2 = c5155q;
                AbstractC5147m.m8422A(c5155q2, true, true, true);
                num2 = num3;
                f10 = f13;
            } else {
                c5155q2.m8500S();
                f10 = f9;
            }
            C5154p0 m8541v = c5155q2.m8541v();
            if (m8541v != null) {
                m8541v.f20721d = new InterfaceC5044e() { // from class: S4.r
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                        Integer num5 = num2;
                        AbstractC4167m0.m7348e(Media.this, str, interfaceC5042c2, interfaceC5040a, f10, num5, (C5155q) obj3, m8587h0, i9);
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        f9 = f8;
        i11 = i9 & 32;
        if (i11 == 0) {
        }
        if ((i10 & 74899) == 74898) {
        }
        if (i15 == 0) {
        }
        String str32 = null;
        str32 = null;
        if (i11 == 0) {
        }
        C3679c c3679c2 = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
        bannerImage = media.getBannerImage();
        if (bannerImage == null) {
        }
        float f122 = (!c3679c2.m6845g() ? 230 : 190) + f11;
        C7735n c7735n2 = C7735n.f31624m;
        InterfaceC7738q m10216g4 = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n2, 1.0f), (!c3679c2.m6845g() ? 330 : 286) + f11);
        C7730i c7730i3 = C7723b.f31599m;
        InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i3, false);
        i12 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n5 = c5155q2.m8533n();
        InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q2, m10216g4);
        InterfaceC1392l.f4899d.getClass();
        String str42 = bannerImage;
        InterfaceC5040a interfaceC5040a22 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        C1386i c1386i32 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i32, c5155q2, m587e3);
        C1386i c1386i42 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i42, c5155q2, m8533n5);
        c1386i = C1390k.f4896g;
        float f132 = f11;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
        C1386i c1386i52 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i52, c5155q2, m13360c5);
        C6076b c6076b2 = C6076b.f24403a;
        InterfaceC7738q m10216g22 = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n2, 1.0f), f122);
        C1001N c1001n2 = C1029i.f3679a;
        int i162 = i10;
        AbstractC7585p.m13184c(str42, null, m10216g22, null, c1001n2, c5155q2, 1572912, 4024);
        InterfaceC7738q m10216g32 = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n2, 1.0f), f122);
        c5155q2.m8506Y(1849434622);
        m8497O = c5155q2.m8497O();
        obj = C5145l.f20694a;
        if (m8497O == obj) {
        }
        c5155q2.m8536q(false);
        m13014c = AbstractC7501g.m13014c(m10216g32, new C6365P(4), (InterfaceC5042c) m8497O);
        AbstractC0254s.m583a(m13014c, c5155q2, 0);
        AbstractC3780G1.m7025h(f132, null, new C6450e(78), c5155q2, ((i162 >> 12) & 14) | 384, 2);
        C7730i c7730i22 = C7723b.f31605s;
        InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c6076b2.mo590a(c7735n2, c7730i22), 1.0f), c3679c2.m6840b(), 10);
        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(14), C7723b.f31610x, c5155q2, 54);
        i13 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q2.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q2, m10198i2);
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i32, c5155q2, m589b2);
        AbstractC5157r.m8579d0(c1386i42, c5155q2, m8533n22);
        if (c5155q2.f20739O) {
        }
        c1386i2 = c1386i;
        AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i2);
        AbstractC5157r.m8579d0(c1386i52, c5155q2, m13360c22);
        if (!c3679c2.m6845g()) {
        }
        float f142 = 12;
        AbstractC5148m0 abstractC5148m02 = AbstractC4380k0.f16860a;
        InterfaceC7738q m10179e2 = AbstractC6065a.m10179e(AbstractC3918m0.m7099c(AbstractC10102f.m16044K(AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6075a.m10193d(AbstractC6079e.m10225p(c7735n2, i17), 0.6666667f), AbstractC5852a.m9664c(f142, 0.0f, f142, 0.0f, 10), 0.0f, c5155q, 0, 6), AbstractC5852a.m9664c(f142, 0.0f, f142, 0.0f, 10)), 1, ((C4370i0) c5155q.m8530l(abstractC5148m02)).f16745A, AbstractC5852a.m9664c(f142, 0.0f, f142, 0.0f, 10)), ((C4370i0) c5155q.m8530l(abstractC5148m02)).f16768a), false, "View larger cover", null, interfaceC5040a, 5);
        InterfaceC0997J m587e22 = AbstractC0254s.m587e(c7730i3, false);
        i14 = c5155q.f20740P;
        InterfaceC5142j0 m8533n32 = c5155q.m8533n();
        InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q, m10179e2);
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i32, c5155q, m587e22);
        AbstractC5157r.m8579d0(c1386i42, c5155q, m8533n32);
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i14, c5155q, i14, c1386i2);
        AbstractC5157r.m8579d0(c1386i52, c5155q, m13360c32);
        AbstractC7585p.m13184c(media.getCoverImage().getBest(), media.getTitle().getPreferred(), AbstractC6079e.f24408c, null, c1001n2, c5155q, 1573248, 4024);
        c11428g = AbstractC3489c.f12671d;
        if (c11428g == null) {
        }
        float f152 = 4;
        AbstractC4239F0.m7398b(c11428g, null, AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(AbstractC6075a.m10197h(c6076b2.mo590a(c7735n2, C7723b.f31607u), 6), 24), AbstractC1523g.f5359a), C10548x.m17061c(0.72f, C10548x.f44714b), AbstractC10513V.f44630a), f152), C10548x.f44717e, c5155q, 3120, 0);
        c5155q.m8536q(true);
        if (1.0f > 0.0d) {
        }
    }

    /* renamed from: f */
    public static final void m7349f(final int i8, final InterfaceC5040a interfaceC5040a, final InterfaceC5046g interfaceC5046g, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final InterfaceC5042c interfaceC5042c3, final String str, final C3702z c3702z, C4077H0 c4077h0, C5155q c5155q, final int i9) {
        final C4077H0 c4077h02;
        C4148g c4148g;
        CoverImage coverImage;
        AbstractC5444k.m9028h(interfaceC5040a, "onBack");
        AbstractC5444k.m9028h(interfaceC5046g, "onPlay");
        AbstractC5444k.m9028h(interfaceC5042c, "onAnimeClick");
        AbstractC5444k.m9028h(interfaceC5042c2, "onStudioClick");
        AbstractC5444k.m9028h(interfaceC5042c3, "onSeasonWatch");
        c5155q.m8509a0(-695575722);
        if (((i9 | (c5155q.m8516e(i8) ? 4 : 2) | (c5155q.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q.m8524i(interfaceC5046g) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5042c2) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5042c3) ? 131072 : 65536) | (c5155q.m8520g(str) ? 1048576 : 524288) | (c5155q.m8520g(c3702z) ? 8388608 : 4194304) | 33554432) & 38347923) == 38347922 && c5155q.m8487E()) {
            c5155q.m8500S();
            c4077h02 = c4077h0;
        } else {
            c5155q.m8502U();
            if ((i9 & 1) == 0 || c5155q.m8485C()) {
                c5155q.m8507Z(1729797275);
                InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
                if (m5542a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C4077H0.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q);
                c5155q.m8536q(false);
                c4077h02 = (C4077H0) m7883a0;
            } else {
                c5155q.m8500S();
                c4077h02 = c4077h0;
            }
            c5155q.m8537r();
            InterfaceC3532w interfaceC3532w = (InterfaceC3532w) AbstractC5157r.m8606z(c4077h02.f14940f, c5155q).getValue();
            String str2 = null;
            C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
            if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null && (coverImage = c4148g.f15380a.getCoverImage()) != null) {
                str2 = coverImage.getColor();
            }
            AbstractC7508n.m13030a(str2, AbstractC6929b.m12224b(-139437246, new C4123X(i8, interfaceC5040a, interfaceC5046g, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, str, c3702z, c4077h02), c5155q), c5155q, 48);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(i8, interfaceC5040a, interfaceC5046g, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, str, c3702z, c4077h02, i9) { // from class: S4.h

                /* renamed from: m */
                public final /* synthetic */ int f15408m;

                /* renamed from: n */
                public final /* synthetic */ InterfaceC5040a f15409n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5046g f15410o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f15411p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5042c f15412q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5042c f15413r;

                /* renamed from: s */
                public final /* synthetic */ String f15414s;

                /* renamed from: t */
                public final /* synthetic */ C3702z f15415t;

                /* renamed from: u */
                public final /* synthetic */ C4077H0 f15416u;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    C3702z c3702z2 = this.f15415t;
                    C4077H0 c4077h03 = this.f15416u;
                    AbstractC4167m0.m7349f(this.f15408m, this.f15409n, this.f15410o, this.f15411p, this.f15412q, this.f15413r, this.f15414s, c3702z2, c4077h03, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7350g(int i8, InterfaceC5040a interfaceC5040a, InterfaceC5046g interfaceC5046g, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, String str, C3702z c3702z, C4077H0 c4077h0, C5155q c5155q, int i9) {
        boolean z8;
        Object obj;
        InterfaceC5122Z interfaceC5122Z;
        boolean z9;
        C3679c c3679c;
        C10257p c10257p;
        C0377o c0377o;
        boolean z10;
        C5155q c5155q2;
        C5155q c5155q3;
        C5154p0 m8541v;
        C4148g c4148g;
        C5155q c5155q4 = c5155q;
        c5155q4.m8509a0(-375439592);
        int i10 = i9 | (c5155q4.m8516e(i8) ? 4 : 2) | (c5155q4.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q4.m8524i(interfaceC5046g) ? 256 : 128) | (c5155q4.m8524i(interfaceC5042c) ? 2048 : 1024) | (c5155q4.m8524i(interfaceC5042c2) ? 16384 : 8192) | (c5155q4.m8524i(interfaceC5042c3) ? 131072 : 65536) | (c5155q4.m8520g(str) ? 1048576 : 524288) | (c5155q4.m8520g(c3702z) ? 8388608 : 4194304) | (c5155q4.m8524i(c4077h0) ? 67108864 : 33554432);
        if ((38347923 & i10) == 38347922 && c5155q4.m8487E()) {
            c5155q4.m8500S();
        } else {
            Integer valueOf = Integer.valueOf(i8);
            c5155q4.m8506Y(-1633490746);
            int i11 = i10 & 14;
            boolean m8524i = c5155q4.m8524i(c4077h0) | (i11 == 4);
            Object m8497O = c5155q4.m8497O();
            C5112U c5112u = C5145l.f20694a;
            Object obj2 = m8497O;
            if (m8524i || m8497O == c5112u) {
                C4126Y c4126y = new C4126Y(c4077h0, i8, null);
                c5155q4.m8525i0(c4126y);
                obj2 = c4126y;
            }
            c5155q4.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) obj2, c5155q4, valueOf);
            c5155q4.m8506Y(-1633490746);
            boolean m8524i2 = c5155q4.m8524i(c4077h0) | (i11 == 4);
            Object m8497O2 = c5155q4.m8497O();
            if (m8524i2 || m8497O2 == c5112u) {
                z8 = false;
                C4205z c4205z = new C4205z(c4077h0, i8, false ? 1 : 0);
                c5155q4.m8525i0(c4205z);
                obj = c4205z;
            } else {
                z8 = false;
                obj = m8497O2;
            }
            c5155q4.m8536q(z8);
            AbstractC3489c.m6467k(c3702z, (InterfaceC5040a) obj, c5155q4, (i10 >> 21) & 14);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c4077h0.f14940f, c5155q4);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c4077h0.f14942h, c5155q4);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C0812O.f2924l, c5155q4);
            InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C0812O.f2922j, c5155q4);
            InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(C0812O.f2926n, c5155q4);
            C0814Q c0814q = C0814Q.f2940a;
            InterfaceC5122Z m8606z6 = AbstractC5157r.m8606z(C0814Q.m1869c(), c5155q4);
            c5155q4.m8506Y(1849434622);
            Object m8497O3 = c5155q4.m8497O();
            Object obj3 = m8497O3;
            if (m8497O3 == c5112u) {
                obj3 = AbstractC0203L.m520u(c5155q4);
            }
            C10257p c10257p2 = (C10257p) obj3;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q4, false);
            Object obj4 = m507h;
            if (m507h == c5112u) {
                obj4 = AbstractC0203L.m520u(c5155q4);
            }
            C10257p c10257p3 = (C10257p) obj4;
            c5155q4.m8536q(false);
            boolean z11 = ((InterfaceC3532w) m8606z.getValue()) instanceof C3531v;
            C3679c c3679c2 = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
            InterfaceC12055b interfaceC12055b = (InterfaceC12055b) c5155q4.m8530l(AbstractC1652w0.f5731k);
            boolean m6847i = c3679c2.m6847i();
            c5155q4.m8506Y(-1633490746);
            boolean m8522h = c5155q4.m8522h(m6847i) | (i11 == 4);
            Object m8497O4 = c5155q4.m8497O();
            Object obj5 = m8497O4;
            if (m8522h || m8497O4 == c5112u) {
                C5136g0 m8564S = AbstractC5157r.m8564S(Boolean.valueOf(!c3679c2.m6847i()), C5112U.f20651r);
                c5155q4.m8525i0(m8564S);
                obj5 = m8564S;
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj5;
            c5155q4.m8536q(false);
            if (str != null) {
                InterfaceC3532w interfaceC3532w = (InterfaceC3532w) m8606z.getValue();
                interfaceC5122Z = interfaceC5122Z2;
                C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
                if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null) {
                    List list = c4148g.f15381b;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5444k.m9023c(((EpisodeItem) it.next()).getDisplayNumber(), str)) {
                                z9 = true;
                                break;
                            }
                        }
                    }
                }
            } else {
                interfaceC5122Z = interfaceC5122Z2;
            }
            z9 = false;
            Boolean valueOf2 = Boolean.valueOf(z11);
            Boolean valueOf3 = Boolean.valueOf(c3679c2.m6847i());
            Boolean valueOf4 = Boolean.valueOf(z9);
            c5155q4.m8506Y(-1224400529);
            boolean m8520g = c5155q4.m8520g(c3679c2) | c5155q4.m8522h(z11) | c5155q4.m8522h(z9) | c5155q4.m8524i(interfaceC12055b);
            Object m8497O5 = c5155q4.m8497O();
            if (m8520g || m8497O5 == c5112u) {
                c3679c = c3679c2;
                m8497O5 = new C4128Z(c3679c, z11, z9, interfaceC12055b, c10257p3, null);
                c10257p = c10257p3;
                c5155q4.m8525i0(m8497O5);
            } else {
                c3679c = c3679c2;
                c10257p = c10257p3;
            }
            c5155q4.m8536q(false);
            AbstractC5157r.m8588i(valueOf2, valueOf3, valueOf4, (InterfaceC5044e) m8497O5, c5155q4);
            c5155q4.m8506Y(-20110586);
            boolean m6847i2 = c3679c.m6847i();
            C7735n c7735n = C7735n.f31624m;
            if (m6847i2) {
                InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) m8606z.getValue();
                if (interfaceC3532w2 instanceof C3530u) {
                    c5155q4.m8506Y(-20110255);
                    AbstractC3488b.m6396g(0, 2, c5155q4, AbstractC6075a.m10201l(c7735n, 0.0f, AbstractC3853Z.f14019f, 0.0f, 0.0f, 13), null);
                    c5155q4.m8536q(false);
                    c5155q2 = c5155q4;
                } else {
                    if (!(interfaceC3532w2 instanceof C3529t)) {
                        boolean z12 = true;
                        if (!(interfaceC3532w2 instanceof C3531v)) {
                            throw AbstractC0165m.m411w(-20109770, c5155q4, false);
                        }
                        c5155q4.m8506Y(-623039920);
                        Media m7335d = ((C4148g) ((C3531v) interfaceC3532w2).f12820a).m7335d();
                        List list2 = (List) m8606z3.getValue();
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (((C0854p0) it2.next()).f3045a == m7335d.getId()) {
                                    break;
                                }
                            }
                        }
                        z12 = false;
                        String m1840f = AbstractC0802E.m1840f((String) ((Map) m8606z5.getValue()).get(Integer.valueOf(m7335d.getId())));
                        if (m1840f == null) {
                            m1840f = AbstractC4881d.m8082P(m7335d.getId(), (List) m8606z6.getValue());
                        }
                        boolean booleanValue = ((Boolean) m8606z2.getValue()).booleanValue();
                        c5155q4.m8506Y(-1633490746);
                        boolean m8524i3 = c5155q4.m8524i(c4077h0) | (i11 == 4);
                        Object m8497O6 = c5155q4.m8497O();
                        Object obj6 = m8497O6;
                        if (m8524i3 || m8497O6 == c5112u) {
                            C4205z c4205z2 = new C4205z(c4077h0, i8, 2);
                            c5155q4.m8525i0(c4205z2);
                            obj6 = c4205z2;
                        }
                        c5155q4.m8536q(false);
                        z10 = false;
                        AbstractC3980y2.m7129a(booleanValue, (InterfaceC5040a) obj6, AbstractC6079e.f24408c, AbstractC3853Z.f14019f, 0.0f, null, AbstractC6929b.m12224b(173865672, new C4131a0((C3531v) interfaceC3532w2, z12, m1840f, interfaceC5046g, interfaceC5042c, interfaceC5042c2, c4077h0, c10257p, interfaceC5122Z, str, m8606z4), c5155q4), c5155q4, 1573248, 48);
                        C5155q c5155q5 = c5155q4;
                        c5155q5.m8536q(false);
                        c5155q3 = c5155q5;
                        c5155q3.m8536q(z10);
                        m8541v = c5155q3.m8541v();
                        if (m8541v == null) {
                            m8541v.f20721d = new C4064D(i8, interfaceC5040a, interfaceC5046g, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, str, c3702z, c4077h0, i9, 0);
                            return;
                        }
                        return;
                    }
                    c5155q4.m8506Y(-20107236);
                    C3172c c3172c = ((C3529t) interfaceC3532w2).f12818a;
                    c5155q4.m8506Y(-1633490746);
                    boolean m8524i4 = c5155q4.m8524i(c4077h0) | (i11 == 4);
                    Object m8497O7 = c5155q4.m8497O();
                    Object obj7 = m8497O7;
                    if (m8524i4 || m8497O7 == c5112u) {
                        C4205z c4205z3 = new C4205z(c4077h0, i8, 1);
                        c5155q4.m8525i0(c4205z3);
                        obj7 = c4205z3;
                    }
                    c5155q4.m8536q(false);
                    AbstractC3488b.m6394f(c3172c, (InterfaceC5040a) obj7, AbstractC6075a.m10201l(c7735n, 0.0f, AbstractC3853Z.f14019f, 0.0f, 0.0f, 13), c5155q4, 0, 0);
                    c5155q4.m8536q(false);
                    c5155q2 = c5155q4;
                }
                z10 = false;
                c5155q3 = c5155q2;
                c5155q3.m8536q(z10);
                m8541v = c5155q3.m8541v();
                if (m8541v == null) {
                }
            } else {
                InterfaceC5122Z interfaceC5122Z3 = interfaceC5122Z;
                int i12 = 0;
                c5155q4.m8536q(false);
                C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q4);
                c5155q4.m8506Y(-20024158);
                if (AbstractC3923n0.m7114d(EnumC2947w.f10646r, c5155q4)) {
                    c5155q4.m8506Y(1849434622);
                    Object m8497O8 = c5155q4.m8497O();
                    Object obj8 = m8497O8;
                    if (m8497O8 == c5112u) {
                        C0377o c0377o2 = new C0377o();
                        c5155q4.m8525i0(c0377o2);
                        obj8 = c0377o2;
                    }
                    c5155q4.m8536q(false);
                    c0377o = (C0377o) obj8;
                } else {
                    c0377o = null;
                }
                Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q4, false);
                Object obj9 = m507h2;
                if (m507h2 == c5112u) {
                    C5083F m8552G = AbstractC5157r.m8552G(new C4067E(m974a, i12));
                    c5155q4.m8525i0(m8552G);
                    obj9 = m8552G;
                }
                c5155q4.m8536q(false);
                C10257p c10257p4 = c10257p;
                AbstractC4397n2.m7496a(AbstractC7501g.m13013b(c7735n), AbstractC6929b.m12224b(-1688644396, new C4146f0(c0377o, (InterfaceC5113U0) obj9, c10257p2, c3679c, interfaceC5122Z3, z11, interfaceC5040a, c10257p4, i8, m8606z, 1), c5155q4), null, null, null, 0, AbstractC7501g.m13016e(c5155q4), 0L, null, AbstractC6929b.m12224b(1432578281, new C4152h0(c4077h0, i8, c0377o, m974a, m8606z, m8606z3, m8606z5, m8606z6, m8606z2, interfaceC5046g, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, c10257p2, c10257p4, interfaceC5122Z3, m8606z4), c5155q), c5155q, 805306416, 444);
            }
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C4064D(i8, interfaceC5040a, interfaceC5046g, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, str, c3702z, c4077h0, i9, 1);
        }
    }

    /* renamed from: h */
    public static final void m7351h(String str, String str2, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        C5155q c5155q2;
        InterfaceC5044e interfaceC5044e;
        InterfaceC5044e interfaceC5044e2 = c6928a;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(-1366802229);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q3.m8520g(str) ? 4 : 2);
        } else {
            i9 = i8;
        }
        int i10 = i9 | (c5155q3.m8520g(str2) ? 32 : 16) | (c5155q3.m8524i(interfaceC5044e2) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q3.m8487E()) {
            c5155q3.m8500S();
            interfaceC5044e = interfaceC5044e2;
            c5155q2 = c5155q3;
        } else {
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
            C5115V0 c5115v0 = AbstractC3682f.f13371a;
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(m10214e, ((C3679c) c5155q3.m8530l(c5115v0)).m6840b(), 14, ((C3679c) c5155q3.m8530l(c5115v0)).m6840b(), 2);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q3, 48);
            int i11 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10200k);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
            C5115V0 c5115v02 = AbstractC4277M3.f16205a;
            C3617M c3617m = ((C4272L3) c5155q3.m8530l(c5115v02)).f16147h;
            C4871t c4871t = C4871t.f19475v;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4237E3.m7395b(str, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q3, (i10 & 14) | 196608, 0, 65500);
            C5155q c5155q4 = c5155q3;
            c5155q4.m8506Y(-713082413);
            C5155q c5155q5 = c5155q4;
            if (str2 != null) {
                AbstractC4237E3.m7395b(str2, null, ((C4370i0) c5155q4.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q4.m8530l(c5115v02)).f16153n, c5155q, (i10 >> 3) & 14, 0, 65530);
                c5155q5 = c5155q;
            }
            c5155q5.m8536q(false);
            c5155q5.m8506Y(-713074793);
            InterfaceC5044e interfaceC5044e3 = c6928a;
            if (interfaceC5044e3 != null) {
                interfaceC5044e3.mo3i(c5155q5, Integer.valueOf((i10 >> 6) & 14));
            }
            c5155q5.m8536q(false);
            c5155q5.m8536q(true);
            interfaceC5044e = interfaceC5044e3;
            c5155q2 = c5155q5;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(str, str2, interfaceC5044e, i8, 5);
        }
    }

    /* renamed from: i */
    public static final void m7352i(final EnumC4170n0 enumC4170n0, final List list, final InterfaceC5042c interfaceC5042c, final C10257p c10257p, C5155q c5155q, final int i8) {
        InterfaceC7738q m10256a;
        long j8;
        long j9;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1091744743);
        int i9 = i8 | (c5155q2.m8516e(enumC4170n0.ordinal()) ? 4 : 2) | (c5155q2.m8524i(list) ? 32 : 16) | (c5155q2.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q2.m8520g(c10257p) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m13013b = AbstractC7501g.m13013b(AbstractC6079e.m10214e(c7735n, 1.0f));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m13013b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            InterfaceC7738q m15002C = AbstractC8970b.m15002C(c7735n, AbstractC8970b.m15009J(c5155q2));
            c5155q2.m8506Y(1603195069);
            C5112U c5112u = C5145l.f20694a;
            if (c10257p == null) {
                m10256a = null;
            } else {
                c5155q2.m8506Y(5004770);
                boolean m8520g = c5155q2.m8520g(c10257p);
                Object m8497O = c5155q2.m8497O();
                if (m8520g || m8497O == c5112u) {
                    m8497O = new C4196w(c10257p, 2);
                    c5155q2.m8525i0(m8497O);
                }
                c5155q2.m8536q(false);
                m10256a = AbstractC6093a.m10256a(c7735n, (InterfaceC5042c) m8497O);
            }
            c5155q2.m8536q(false);
            if (m10256a == null) {
                m10256a = c7735n;
            }
            float f8 = 8;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(m15002C.mo483j(m10256a), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b(), f8);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), C7723b.f31608v, c5155q2, 6);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            c5155q2.m8506Y(-1840846310);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EnumC4170n0 enumC4170n02 = (EnumC4170n0) it.next();
                boolean z8 = enumC4170n02 == enumC4170n0;
                C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                String str = enumC4170n02.f15584m;
                C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16152m;
                if (z8) {
                    c5155q2.m8506Y(1367838169);
                    j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16769b;
                    c5155q2.m8536q(false);
                } else {
                    c5155q2.m8506Y(1367840128);
                    j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
                    c5155q2.m8536q(false);
                }
                long m6864f = m6858c.m6864f(j8);
                C7735n c7735n2 = c7735n;
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(c7735n, m6858c, AbstractC5852a.m9662a(f8), 0.0f, c5155q2, 6, 4), AbstractC5852a.m9662a(f8));
                if (z8) {
                    c5155q2.m8506Y(1367849879);
                    j9 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
                    c5155q2.m8536q(false);
                } else {
                    c5155q2.m8506Y(1367852023);
                    j9 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16783p;
                    c5155q2.m8536q(false);
                }
                InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, m6858c.m6859a(j9), AbstractC10513V.f44630a), 1, C10548x.m17061c(z8 ? 0.85f : 0.25f, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a), AbstractC5852a.m9662a(f8));
                c5155q2.m8506Y(-1633490746);
                boolean m8516e = ((i9 & 896) == 256) | c5155q2.m8516e(enumC4170n02.ordinal());
                Object m8497O2 = c5155q2.m8497O();
                if (m8516e || m8497O2 == c5112u) {
                    m8497O2 = new C3684h(interfaceC5042c, 2, enumC4170n02);
                    c5155q2.m8525i0(m8497O2);
                }
                c5155q2.m8536q(false);
                AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(AbstractC6065a.m10179e(m16044K, false, null, null, (InterfaceC5040a) m8497O2, 7), 18, 9), m6864f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 0, 65528);
                c5155q2 = c5155q;
                c7735n = c7735n2;
                c5112u = c5112u;
                f8 = f8;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(list, interfaceC5042c, c10257p, i8) { // from class: S4.C

                /* renamed from: n */
                public final /* synthetic */ List f14865n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5042c f14866o;

                /* renamed from: p */
                public final /* synthetic */ C10257p f14867p;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    InterfaceC5042c interfaceC5042c2 = this.f14866o;
                    C10257p c10257p2 = this.f14867p;
                    AbstractC4167m0.m7352i(EnumC4170n0.this, this.f14865n, interfaceC5042c2, c10257p2, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: j */
    public static final void m7353j(int i8, int i9, boolean z8, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i10) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-964291591);
        int i11 = i10 | (c5155q2.m8516e(i8) ? 4 : 2) | (c5155q2.m8516e(i9) ? 32 : 16) | (c5155q2.m8522h(z8) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            float m6840b = ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b();
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), m6840b, 0.0f, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i12 = c5155q2.f20740P;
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
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 4, 0.0f, 0.0f, 13);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            StringBuilder sb = new StringBuilder();
            sb.append(i8 == 1 ? "1 episode" : AbstractC0203L.m511l(i8, " episodes"));
            int i14 = i8 - i9;
            if (i14 > 0) {
                sb.append(" · " + i14 + " downloaded");
            }
            String sb2 = sb.toString();
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n;
            long j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4237E3.m7395b(sb2, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 0, 65528);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            c5155q2 = c5155q;
            AbstractC4362g2.m7470e(interfaceC5040a, AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(20), 0.0f, c5155q, 6, 4), i8 > 0 && !z8, null, m6858c.m6860b(AbstractC4233E.m7393h(c5155q)), null, AbstractC6929b.m12224b(-547000254, new C3929o1(z8, m6858c, 1), c5155q), c5155q2, ((i11 >> 9) & 14) | 805306368, 488);
            c5155q2.m8536q(true);
            AbstractC3780G1.m7031k(0, 1, c5155q2, null);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4058B(i8, i9, z8, interfaceC5040a, i10);
        }
    }

    /* renamed from: k */
    public static final void m7354k(List list, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(113760918);
        if (((i8 | (c5155q2.m8524i(list) ? 4 : 2)) & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i9 = c5155q2.f20740P;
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
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC8970b.m15002C(c7735n, AbstractC8970b.m15009J(c5155q2)), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b(), 8);
            int i10 = 6;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(7), C7723b.f31608v, c5155q2, 6);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            c5155q2.m8506Y(-475091390);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC4237E3.m7395b((String) it.next(), AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC10102f.m16047N(c7735n, AbstractC1523g.m3266b(16)), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16785r, AbstractC10513V.f44630a), 11, i10), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, 0, 0, 65532);
                i10 = 6;
                c5155q2 = c5155q;
                c7735n = c7735n;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3675P(list, i8, 1);
        }
    }

    /* renamed from: l */
    public static final void m7355l(int i8, C5155q c5155q, String str, boolean z8) {
        int i9;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(2003392017);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 36);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31612z, c5155q2, 54);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10197h);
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
            c5155q2.m8506Y(-833303603);
            if (z8) {
                AbstractC3780G1.m7046z(null, 48, c5155q2, 48, 1);
            }
            c5155q2.m8536q(false);
            AbstractC4237E3.m7395b(str, null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, i9 & 14, 0, 131066);
            c5155q2 = c5155q2;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4202y(str, z8, i8);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* renamed from: m */
    public static final void m7356m(Media media, C5155q c5155q, int i8) {
        String m7369z;
        C5155q c5155q2 = c5155q;
        int i9 = 0;
        ?? r72 = 1;
        char c6 = 1;
        c5155q2.m8509a0(1053700094);
        if ((((i8 & 6) == 0 ? ((i8 & 8) == 0 ? c5155q2.m8520g(media) : c5155q2.m8524i(media) ? 4 : 2) | i8 : i8) & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            String m7368y = m7368y(media.getStartDate());
            C0911j c0911j = m7368y != null ? new C0911j("Start date", m7368y) : null;
            String m7368y2 = m7368y(media.getEndDate());
            C0911j c0911j2 = m7368y2 != null ? new C0911j("End date", m7368y2) : null;
            String season = media.getSeason();
            C0911j c0911j3 = (season == null || (m7369z = m7369z(season)) == null) ? null : new C0911j("Season", m7369z);
            Integer popularity = media.getPopularity();
            C0911j c0911j4 = popularity != null ? new C0911j("Members", String.format(Locale.US, "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(popularity.intValue())}, 1))) : null;
            Integer favourites = media.getFavourites();
            ArrayList m2276j0 = AbstractC1145n.m2276j0(new C0911j[]{c0911j, c0911j2, c0911j3, c0911j4, favourites != null ? new C0911j("Favorites", String.valueOf(favourites.intValue())) : null});
            if (m2276j0.isEmpty()) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C4178q(media, i8, c6 == true ? 1 : 0);
                    return;
                }
                return;
            }
            C7735n c7735n = C7735n.f31624m;
            float f8 = 1.0f;
            float f9 = 8;
            float f10 = 12;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b(), f9), AbstractC1523g.m3266b(f10));
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, ((C4370i0) c5155q2.m8530l(c5115v0)).f16783p, AbstractC10513V.f44630a), 1, ((C4370i0) c5155q2.m8530l(c5115v0)).f16745A, AbstractC1523g.m3266b(f10)), 14, f9);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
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
            c5155q2.m8506Y(348420685);
            int i11 = 0;
            for (int size = m2276j0.size(); i11 < size; size = size) {
                int i12 = i11 + 1;
                C0911j c0911j5 = (C0911j) m2276j0.get(i11);
                String str = (String) c0911j5.f3268m;
                String str2 = (String) c0911j5.f3269n;
                InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, f8), 0.0f, 7, r72);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31608v, c5155q2, i9);
                int i13 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10199j);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
                C1386i c1386i2 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i2);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                long j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
                if (f8 <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                float f11 = Float.MAX_VALUE;
                if (f8 <= Float.MAX_VALUE) {
                    f11 = 1.0f;
                }
                AbstractC4237E3.m7395b(str, new LayoutWeightElement(f11, r72), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131064);
                AbstractC4237E3.m7395b(str2, null, 0L, 0L, C4871t.f19474u, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 196608, 0, 131038);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                i9 = 0;
                r72 = 1;
                f8 = 1.0f;
                i11 = i12;
                m2276j0 = m2276j0;
                c7735n = c7735n;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C4178q(media, i8, 2);
        }
    }

    /* renamed from: n */
    public static final void m7357n(long j8, Integer num, C5155q c5155q, int i8) {
        long j9;
        Integer num2;
        C5155q c5155q2;
        c5155q.m8509a0(1032388627);
        int i9 = (c5155q.m8518f(j8) ? 4 : 2) | i8 | (c5155q.m8520g(num) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            j9 = j8;
            num2 = num;
            c5155q2 = c5155q;
        } else {
            j9 = j8;
            num2 = num;
            c5155q2 = c5155q;
            AbstractC3780G1.m6989E(j9, num2, AbstractC6075a.m10198i(C7735n.f31624m, ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6840b(), 8), c5155q2, i9 & 126);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4175p(j9, num2, i8);
        }
    }

    /* renamed from: o */
    public static final void m7358o(Media media, C5155q c5155q, int i8) {
        int i9;
        String num;
        String m7369z;
        String m7369z2;
        int i10 = 0;
        c5155q.m8509a0(1245955705);
        if ((i8 & 6) == 0) {
            i9 = ((i8 & 8) == 0 ? c5155q.m8520g(media) : c5155q.m8524i(media) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String status = media.getStatus();
            C0911j c0911j = (status == null || (m7369z2 = m7369z(status)) == null) ? null : new C0911j(m7369z2, "Status");
            String format = media.getFormat();
            C0911j c0911j2 = (format == null || (m7369z = m7369z(format)) == null) ? null : new C0911j(m7369z, "Format");
            Integer seasonYear = media.getSeasonYear();
            C0911j c0911j3 = (seasonYear == null || (num = seasonYear.toString()) == null) ? null : new C0911j(num, "Year");
            Integer duration = media.getDuration();
            ArrayList m2276j0 = AbstractC1145n.m2276j0(new C0911j[]{c0911j, c0911j2, c0911j3, duration != null ? new C0911j(AbstractC0203L.m511l(duration.intValue(), " min"), "Duration") : null});
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
            float m6840b = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6840b();
            float f8 = 8;
            C0253r0 c0253r0 = new C0253r0(m6840b, f8, m6840b, f8);
            C0222c c0222c = AbstractC0240l.f806a;
            C0230g m578i = AbstractC0240l.m578i(f8, C7723b.f31612z);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(m2276j0);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C2679x7(7, m2276j0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10214e, null, c0253r0, false, m578i, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24582, 234);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4178q(media, i8, i10);
        }
    }

    /* renamed from: p */
    public static final void m7359p(ArrayList arrayList, EnumC4098O0 enumC4098O0, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        EnumC4098O0 enumC4098O02;
        int i9 = 2;
        c5155q.m8509a0(-1365755878);
        int i10 = i8 | (c5155q.m8524i(arrayList) ? 4 : 2) | (c5155q.m8516e(enumC4098O0.ordinal()) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            enumC4098O02 = enumC4098O0;
        } else {
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
            float m6840b = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6840b();
            float f8 = 8;
            C0253r0 c0253r0 = new C0253r0(m6840b, f8, m6840b, f8);
            C0222c c0222c = AbstractC0240l.f806a;
            C0230g m578i = AbstractC0240l.m578i(f8, C7723b.f31612z);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = ((i10 & 112) == 32) | c5155q.m8524i(arrayList) | ((i10 & 896) == 256);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                enumC4098O02 = enumC4098O0;
                m8497O = new C3510a(arrayList, enumC4098O02, interfaceC5042c, i9);
                c5155q.m8525i0(m8497O);
            } else {
                enumC4098O02 = enumC4098O0;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10214e, null, c0253r0, false, m578i, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24582, 234);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(arrayList, enumC4098O02, interfaceC5042c, i8, 6);
        }
    }

    /* renamed from: q */
    public static final void m7360q(EnumC2807F enumC2807F, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        InterfaceC5040a interfaceC5040a2;
        C5155q c5155q2;
        c5155q.m8509a0(-375106103);
        int i9 = (c5155q.m8516e(enumC2807F.ordinal()) ? 4 : 2) | i8 | (c5155q.m8524i(interfaceC5040a) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC5040a2 = interfaceC5040a;
            c5155q2 = c5155q;
        } else {
            boolean z8 = enumC2807F == EnumC2807F.f9913o;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            interfaceC5040a2 = interfaceC5040a;
            AbstractC4362g2.m7468c(interfaceC5040a2, AbstractC3692p.m6856a(AbstractC6079e.m10221l(C7735n.f31624m, 40), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 6, 4), false, m6858c.m6866h(AbstractC4362g2.m7474i(c5155q)), AbstractC6929b.m12224b(2129120998, new C3020P(6, z8), c5155q), c5155q, ((i9 >> 3) & 14) | 196608, 20);
            c5155q2 = c5155q;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(enumC2807F, interfaceC5040a2, i8, 2);
        }
    }

    /* renamed from: r */
    public static final void m7361r(Media media, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        int i9;
        C1386i c1386i;
        C1388j c1388j;
        C1386i c1386i2;
        C7735n c7735n;
        C1386i c1386i3;
        C5155q c5155q2;
        Media media2;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(326596070);
        if ((i8 & 6) == 0) {
            i9 = ((i8 & 8) == 0 ? c5155q3.m8520g(media) : c5155q3.m8524i(media) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q3.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q3.m8524i(interfaceC5040a2) ? 256 : 128;
        }
        int i10 = i9;
        if ((i10 & 147) == 146 && c5155q3.m8487E()) {
            c5155q3.m8500S();
            media2 = media;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            float f8 = 12;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n2, 1.0f), ((C3679c) c5155q3.m8530l(AbstractC3682f.f13371a)).m6840b(), 6), AbstractC1523g.m3266b(f8), 0.0f, c5155q, 0, 6), AbstractC1523g.m3266b(f8));
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            long j8 = ((C4370i0) c5155q.m8530l(c5115v0)).f16783p;
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10179e(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, j8, c2792a), 1, ((C4370i0) c5155q.m8530l(c5115v0)).f16745A, AbstractC1523g.m3266b(f8)), false, null, null, interfaceC5040a, 7), 9);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i4 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m589b);
            C1386i c1386i5 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n);
            C1386i c1386i6 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i6);
            }
            C1386i c1386i7 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10225p(c7735n2, 58), 0.6666667f), AbstractC1523g.m3266b(8)), ((C4370i0) c5155q.m8530l(c5115v0)).f16785r, c2792a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10176b);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i6);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c2);
            String best = media.getCoverImage().getBest();
            if (best == null) {
                best = media.getBannerImage();
            }
            if (best != null) {
                c5155q.m8506Y(1104150423);
                c1388j = c1388j2;
                c1386i = c1386i5;
                c1386i2 = c1386i4;
                c7735n = c7735n2;
                c1386i3 = c1386i6;
                c5155q2 = c5155q;
                AbstractC7585p.m13184c(best, media.getTitle().getPreferred(), AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q2, 1573248, 4024);
                c5155q2.m8536q(false);
            } else {
                c1386i = c1386i5;
                c1388j = c1388j2;
                c1386i2 = c1386i4;
                c7735n = c7735n2;
                c1386i3 = c1386i6;
                c5155q2 = c5155q;
                c5155q2.m8506Y(1104424153);
                AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), null, null, C10548x.m17061c(0.5f, ((C4370i0) c5155q2.m8530l(c5115v0)).f16786s), c5155q2, 48, 4);
                c5155q2.m8536q(false);
            }
            c5155q2.m8536q(true);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), f8, 0.0f, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10199j);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i, c5155q2, m8533n3);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c3);
            String preferred = media.getTitle().getPreferred();
            C5115V0 c5115v02 = AbstractC4277M3.f16205a;
            C7735n c7735n3 = c7735n;
            AbstractC4237E3.m7395b(preferred, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, ((C4272L3) c5155q2.m8530l(c5115v02)).f16147h, c5155q, 0, 3120, 55294);
            String format = media.getFormat();
            String m7369z = format != null ? m7369z(format) : null;
            Integer seasonYear = media.getSeasonYear();
            AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m7369z, seasonYear != null ? seasonYear.toString() : null}), " · ", null, null, 0, null, null, 62), AbstractC6075a.m10201l(c7735n3, 0.0f, 4, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(c5115v0)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v02)).f16150k, c5155q, 48, 0, 65528);
            c5155q.m8536q(true);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            c5155q3 = c5155q;
            media2 = media;
            AbstractC4362g2.m7468c(interfaceC5040a2, AbstractC3692p.m6856a(c7735n3, m6858c, AbstractC1523g.m3266b(20), 0.0f, c5155q, 6, 4), false, m6858c.m6866h(AbstractC4362g2.m7474i(c5155q)), AbstractC6929b.m12224b(-62352571, new C4120W(1, media2), c5155q3), c5155q3, ((i10 >> 6) & 14) | 196608, 20);
            c5155q3.m8536q(true);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n((Object) media2, interfaceC5040a, (Object) interfaceC5040a2, i8, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* renamed from: s */
    public static final void m7362s(String str, String str2, InterfaceC5040a interfaceC5040a, Integer num, boolean z8, C5155q c5155q, int i8, int i9) {
        Integer num2;
        int i10;
        boolean z9;
        int i11;
        C5155q c5155q2;
        C7735n c7735n;
        InterfaceC7738q m10179e;
        int i12;
        C7735n c7735n2;
        C1386i c1386i;
        C1386i c1386i2;
        C1386i c1386i3;
        C1388j c1388j;
        C1386i c1386i4;
        C5155q c5155q3;
        long j8;
        ?? r12;
        String str3;
        boolean z10;
        C5155q c5155q4;
        C5155q c5155q5 = c5155q;
        c5155q5.m8509a0(-1562891325);
        int i13 = i8 | (c5155q5.m8520g(str) ? 4 : 2) | (c5155q5.m8520g(str2) ? 32 : 16) | (c5155q5.m8524i(interfaceC5040a) ? 256 : 128);
        int i14 = i9 & 8;
        if (i14 != 0) {
            i10 = i13 | 3072;
            num2 = num;
        } else {
            num2 = num;
            i10 = i13 | (c5155q5.m8520g(num2) ? 2048 : 1024);
        }
        int i15 = i9 & 16;
        if (i15 != 0) {
            i11 = i10 | 24576;
            z9 = z8;
        } else {
            z9 = z8;
            i11 = i10 | (c5155q5.m8522h(z9) ? 16384 : 8192);
        }
        if ((i11 & 9363) == 9362 && c5155q5.m8487E()) {
            c5155q5.m8500S();
            z10 = z9;
            c5155q4 = c5155q5;
        } else {
            Integer num3 = i14 != 0 ? null : num2;
            boolean z11 = i15 != 0 ? false : z9;
            float f8 = 10;
            C1522f m3266b = AbstractC1523g.m3266b(f8);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            long j9 = ((C4370i0) c5155q5.m8530l(c5115v0)).f16768a;
            C7735n c7735n3 = C7735n.f31624m;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n3, 1.0f), ((C3679c) c5155q5.m8530l(AbstractC3682f.f13371a)).m6840b(), 3), m3266b, 0.0f, c5155q5, 0, 6), m3266b);
            c5155q5.m8506Y(1300006387);
            long m17061c = z11 ? C10548x.m17061c(0.12f, j9) : ((C4370i0) c5155q5.m8530l(c5115v0)).f16783p;
            c5155q5.m8536q(false);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c, AbstractC10513V.f44630a);
            float f9 = 1;
            c5155q5.m8506Y(1300009823);
            long j10 = z11 ? j9 : ((C4370i0) c5155q5.m8530l(c5115v0)).f16745A;
            c5155q5.m8536q(false);
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(m10176b, f9, j10, m3266b);
            if (z11) {
                c5155q2 = c5155q5;
                c7735n = c7735n3;
                m10179e = c7735n;
            } else {
                c5155q2 = c5155q;
                c7735n = c7735n3;
                m10179e = AbstractC6065a.m10179e(c7735n, false, null, null, interfaceC5040a, 7);
            }
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(m16044K.mo483j(m10179e), 12, f8);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i16 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i5 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m589b);
            C1386i c1386i6 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m8533n);
            C1386i c1386i7 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q2, i16, c1386i7);
            }
            C1386i c1386i8 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i8, c5155q2, m13360c);
            c5155q2.m8506Y(1329739793);
            if (num3 != null) {
                String num4 = num3.toString();
                C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n;
                C4871t c4871t = C4871t.f19475v;
                i12 = i11;
                c5155q2.m8506Y(1329746476);
                long j11 = z11 ? j9 : ((C4370i0) c5155q2.m8530l(c5115v0)).f16786s;
                c5155q2.m8536q(false);
                j8 = j9;
                c1386i = c1386i6;
                c1386i2 = c1386i8;
                c1386i3 = c1386i7;
                c1386i4 = c1386i5;
                long j12 = j11;
                c1388j = c1388j2;
                r12 = 0;
                c7735n2 = c7735n;
                AbstractC4237E3.m7395b(num4, AbstractC6079e.m10225p(c7735n, 26), j12, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 196656, 0, 65496);
                c5155q3 = c5155q;
            } else {
                i12 = i11;
                c7735n2 = c7735n;
                c1386i = c1386i6;
                c1386i2 = c1386i8;
                c1386i3 = c1386i7;
                c1388j = c1388j2;
                c1386i4 = c1386i5;
                c5155q3 = c5155q2;
                j8 = j9;
                r12 = 0;
            }
            c5155q3.m8536q(r12);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, r12);
            int i17 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, layoutWeightElement);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m591a);
            AbstractC5157r.m8579d0(c1386i, c5155q3, m8533n2);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i17))) {
                AbstractC10303E.m16437A(i17, c5155q3, i17, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m13360c2);
            AbstractC4237E3.m7395b(str, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16148i, c5155q, i12 & 14, 3120, 55294);
            C5155q c5155q6 = c5155q;
            if (z11) {
                List m2345h0 = AbstractC1148q.m2345h0(str2, "You are here");
                ArrayList arrayList = new ArrayList();
                for (Object obj : m2345h0) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                str3 = AbstractC1147p.m2306R0(arrayList, " · ", null, null, 0, null, null, 62);
            } else {
                str3 = str2;
            }
            c5155q6.m8506Y(2102965437);
            C5155q c5155q7 = c5155q6;
            if (str3.length() > 0) {
                C3617M c3617m2 = ((C4272L3) c5155q6.m8530l(AbstractC4277M3.f16205a)).f16151l;
                c5155q6.m8506Y(2102970370);
                long j13 = z11 ? j8 : ((C4370i0) c5155q6.m8530l(AbstractC4380k0.f16860a)).f16786s;
                c5155q6.m8536q(r12);
                AbstractC4237E3.m7395b(str3, AbstractC6075a.m10201l(c7735n2, 0.0f, 2, 0.0f, 0.0f, 13), j13, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m2, c5155q, 48, 3120, 55288);
                c5155q7 = c5155q;
            }
            AbstractC5147m.m8422A(c5155q7, r12, true, true);
            num2 = num3;
            z10 = z11;
            c5155q4 = c5155q7;
        }
        C5154p0 m8541v = c5155q4.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4055A(str, str2, interfaceC5040a, num2, z10, i8, i9);
        }
    }

    /* renamed from: t */
    public static final void m7363t(ArrayList arrayList, Map map, int i8, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i9) {
        c5155q.m8509a0(-1782640086);
        int i10 = i9 | (c5155q.m8524i(arrayList) ? 4 : 2) | (c5155q.m8524i(map) ? 32 : 16) | (c5155q.m8516e(i8) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
            float m6840b = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6840b();
            float f8 = 8;
            C0253r0 c0253r0 = new C0253r0(m6840b, f8, m6840b, f8);
            C0222c c0222c = AbstractC0240l.f806a;
            C0230g m578i = AbstractC0240l.m578i(f8, C7723b.f31612z);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = ((i10 & 896) == 256) | c5155q.m8524i(arrayList) | ((i10 & 7168) == 2048) | c5155q.m8524i(map);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                C2377c c2377c = new C2377c(arrayList, i8, interfaceC5042c, map, 2);
                c5155q.m8525i0(c2377c);
                m8497O = c2377c;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10214e, null, c0253r0, false, m578i, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24582, 234);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(arrayList, map, i8, interfaceC5042c, i9);
        }
    }

    /* renamed from: u */
    public static final void m7364u(C0799B c0799b, int i8, boolean z8, C5155q c5155q, int i9) {
        String str;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1666954627);
        if (((i9 | (c5155q2.m8524i(c0799b) ? 4 : 2) | (c5155q2.m8516e(i8) ? 32 : 16) | (c5155q2.m8522h(z8) ? 256 : 128)) & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            if (i8 <= 0) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C4202y(c0799b, i8, z8, i9, 0);
                    return;
                }
                return;
            }
            double d8 = c0799b.f2864d - 1;
            if (d8 < 0.0d) {
                d8 = 0.0d;
            }
            float m6300D = AbstractC3487a.m6300D(((float) (d8 + c0799b.m1834c())) / i8, 0.0f, 1.0f);
            float m6840b = ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b();
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), m6840b, 0.0f, m6840b, 12, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f812g, C7723b.f31609w, c5155q2, 54);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10214e);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            if (z8) {
                str = "Movie progress";
            } else {
                str = "Episode " + AbstractC0802E.m1836b(c0799b.f2864d) + " of " + i8;
            }
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(c5115v0)).f16153n;
            C5115V0 c5115v02 = AbstractC4380k0.f16860a;
            AbstractC4237E3.m7395b(str, null, ((C4370i0) c5155q2.m8530l(c5115v02)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 0, 65530);
            AbstractC4237E3.m7395b(AbstractC0203L.m511l((int) (m6300D * 100), "%"), null, ((C4370i0) c5155q.m8530l(c5115v02)).f16768a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16153n, c5155q, 0, 0, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            AbstractC3488b.m6402j(m6300D, 48, c5155q2, AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 6, 0.0f, 0.0f, 13));
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C4202y(c0799b, i8, z8, i9, 1);
        }
    }

    /* renamed from: v */
    public static final void m7365v(final int i8, final InterfaceC5040a interfaceC5040a, C5155q c5155q, String str, final boolean z8) {
        long j8;
        int i9;
        C7735n c7735n;
        boolean z9;
        InterfaceC7738q interfaceC7738q;
        int i10;
        float f8;
        C5155q c5155q2 = c5155q;
        final String str2 = str;
        c5155q2.m8509a0(-2033033993);
        int i11 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i11 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            if (z8) {
                c5155q2.m8506Y(1513242298);
                j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
                c5155q2.m8536q(false);
            } else {
                c5155q2.m8506Y(1513297137);
                j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
                c5155q2.m8536q(false);
            }
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n2, 0.0f, 5, 0.0f, 0.0f, 13);
            long j9 = j8;
            C1522f c1522f = f15566a;
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3692p.m6856a(m10201l, m6858c, c1522f, 0.0f, c5155q, 390, 4), c1522f), m6858c.m6859a(C10548x.m17061c(0.16f, j9)), AbstractC10513V.f44630a), 1, C10548x.m17061c(0.55f, j9), c1522f);
            if (z8) {
                i9 = i11;
                c7735n = c7735n2;
                z9 = false;
                interfaceC7738q = AbstractC6065a.m10179e(c7735n, false, AbstractC5147m.m8443n("Browse ", str2, " titles"), null, interfaceC5040a, 5);
            } else {
                i9 = i11;
                c7735n = c7735n2;
                z9 = false;
                interfaceC7738q = c7735n;
            }
            InterfaceC7738q mo483j = m16044K.mo483j(interfaceC7738q);
            float f9 = 10;
            if (z8) {
                i10 = 4;
                f8 = 4;
            } else {
                i10 = 4;
                f8 = f9;
            }
            float f10 = i10;
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(mo483j, f9, f10, f8, f10);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10200k);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m;
            C4871t c4871t = C4871t.f19474u;
            long m6864f = m6858c.m6864f(j9);
            int i13 = i9;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            C7735n c7735n3 = c7735n;
            AbstractC4237E3.m7395b(str, new LayoutWeightElement(1.0f, z9), m6864f, 0L, c4871t, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q, (i13 & 14) | 196608, 3120, 55256);
            str2 = str;
            c5155q2 = c5155q;
            c5155q2.m8506Y(1979631798);
            if (z8) {
                AbstractC4239F0.m7398b(AbstractC12295c.m19545v(), null, AbstractC6079e.m10221l(c7735n3, 16), m6858c.m6864f(j9), c5155q2, 432, 0);
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(i8, interfaceC5040a, str2, z8) { // from class: S4.u

                /* renamed from: m */
                public final /* synthetic */ String f15695m;

                /* renamed from: n */
                public final /* synthetic */ boolean f15696n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5040a f15697o;

                {
                    this.f15695m = str2;
                    this.f15696n = z8;
                    this.f15697o = interfaceC5040a;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    String str3 = this.f15695m;
                    boolean z10 = this.f15696n;
                    AbstractC4167m0.m7365v(m8587h0, this.f15697o, (C5155q) obj, str3, z10);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: w */
    public static final void m7366w(final Trailer trailer, C5155q c5155q, final int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1716467339);
        if ((((c5155q2.m8520g(trailer) ? 4 : 2) | i8) & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            String watchUrl = trailer.getWatchUrl();
            if (watchUrl == null) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    final int i9 = 0;
                    m8541v.f20721d = new InterfaceC5044e(trailer, i8, i9) { // from class: S4.t

                        /* renamed from: m */
                        public final /* synthetic */ int f15684m;

                        /* renamed from: n */
                        public final /* synthetic */ Trailer f15685n;

                        {
                            this.f15684m = i9;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i10 = this.f15684m;
                            C5155q c5155q3 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i10) {
                                case 0:
                                    AbstractC4167m0.m7366w(this.f15685n, c5155q3, AbstractC5157r.m8587h0(1));
                                    break;
                                default:
                                    AbstractC4167m0.m7366w(this.f15685n, c5155q3, AbstractC5157r.m8587h0(1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C7735n c7735n = C7735n.f31624m;
            float f8 = 8;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b(), f8);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(interfaceC5040a);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            AbstractC4237E3.m7395b("Trailer", null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16147h, c5155q, 196614, 0, 65502);
            float f9 = 12;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(AbstractC6075a.m10201l(c7735n, 0.0f, f8, 0.0f, 0.0f, 13), 1.0f), 1.7777778f), AbstractC1523g.m3266b(f9));
            long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16785r;
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, j8, c2792a);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = c5155q.m8524i(context) | c5155q.m8520g(watchUrl);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C3466y(1, context, watchUrl);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m10176b, false, null, null, (InterfaceC5040a) m8497O, 7);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10179e);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            c5155q.m8506Y(-716551011);
            if (trailer.getThumbnail() != null) {
                c5155q2 = c5155q;
                AbstractC7585p.m13184c(trailer.getThumbnail(), "Trailer", AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q2, 1573296, 4024);
            } else {
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), null, AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 56), AbstractC1523g.f5359a), C10548x.m17061c(0.55f, C10548x.f44714b), c2792a), f9), C10548x.f44717e, c5155q2, 3120, 0);
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            final int i12 = 1;
            m8541v2.f20721d = new InterfaceC5044e(trailer, i8, i12) { // from class: S4.t

                /* renamed from: m */
                public final /* synthetic */ int f15684m;

                /* renamed from: n */
                public final /* synthetic */ Trailer f15685n;

                {
                    this.f15684m = i12;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    int i102 = this.f15684m;
                    C5155q c5155q3 = (C5155q) obj;
                    ((Integer) obj2).getClass();
                    switch (i102) {
                        case 0:
                            AbstractC4167m0.m7366w(this.f15685n, c5155q3, AbstractC5157r.m8587h0(1));
                            break;
                        default:
                            AbstractC4167m0.m7366w(this.f15685n, c5155q3, AbstractC5157r.m8587h0(1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [i0.q] */
    /* renamed from: x */
    public static final void m7367x(C4119V1 c4119v1, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        Media media;
        long j8;
        C7735n c7735n;
        String str;
        C3617M c3617m;
        long j9;
        C1388j c1388j;
        C1386i c1386i;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1147470971);
        int i9 = i8 | (c5155q2.m8524i(c4119v1) ? 4 : 2) | (c5155q2.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a2) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            Media m7324b = c4119v1.m7324b();
            C1522f m3266b = AbstractC1523g.m3266b(12);
            long j10 = AbstractC4362g2.m7472g(c5155q2).f16768a;
            String m7330d = AbstractC4125X1.m7330d(c4119v1);
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n2, 1.0f), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b(), 5), m3266b, 0.0f, c5155q, 0, 6), m3266b);
            c5155q.m8506Y(1087008603);
            long m17061c = c4119v1.m7326d() ? C10548x.m17061c(0.12f, j10) : AbstractC4362g2.m7472g(c5155q).f16783p;
            c5155q.m8536q(false);
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c, c2792a);
            float f8 = 1;
            c5155q.m8506Y(1087012679);
            long j11 = c4119v1.m7326d() ? j10 : AbstractC4362g2.m7472g(c5155q).f16745A;
            c5155q.m8536q(false);
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(m10176b, f8, j11, m3266b);
            if (c4119v1.m7326d()) {
                c7735n = c7735n2;
                j8 = j10;
                media = m7324b;
            } else {
                media = m7324b;
                j8 = j10;
                c7735n = c7735n2;
                c7735n2 = AbstractC6065a.m10179e(c7735n2, false, null, null, interfaceC5040a, 7);
            }
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(m16044K.mo483j(c7735n2), 9);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m589b);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i4);
            }
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c);
            InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 26), AbstractC1523g.f5359a);
            c5155q.m8506Y(121665362);
            long j12 = c4119v1.m7326d() ? j8 : AbstractC4362g2.m7472g(c5155q).f16785r;
            c5155q.m8536q(false);
            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(m16047N2, j12, c2792a);
            C7730i c7730i = C7723b.f31603q;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10176b2);
            c5155q.m8513c0();
            Media media2 = media;
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i4);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c2);
            String valueOf = String.valueOf(c4119v1.m7325c());
            C3617M c3617m2 = AbstractC4362g2.m7473h(c5155q).f16153n;
            C4871t c4871t = C4871t.f19475v;
            if (c4119v1.m7326d()) {
                c5155q.m8506Y(968085976);
                str = valueOf;
                c3617m = c3617m2;
                j9 = AbstractC4362g2.m7472g(c5155q).f16769b;
                c5155q.m8536q(false);
            } else {
                str = valueOf;
                c3617m = c3617m2;
                c5155q.m8506Y(968087807);
                j9 = AbstractC4362g2.m7472g(c5155q).f16786s;
                c5155q.m8536q(false);
            }
            long j13 = j9;
            C7735n c7735n3 = c7735n;
            AbstractC4237E3.m7395b(str, null, j13, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 196608, 0, 65498);
            c5155q.m8536q(true);
            float f9 = 10;
            InterfaceC7738q m10176b3 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10225p(AbstractC6075a.m10201l(c7735n3, f9, 0.0f, 0.0f, 0.0f, 14), 48), 0.6666667f), AbstractC1523g.m3266b(8)), AbstractC4362g2.m7472g(c5155q).f16785r, c2792a);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10176b3);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c1388j = c1388j2;
                c5155q.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m587e2);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                c1386i = c1386i4;
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
            } else {
                c1386i = c1386i4;
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c3);
            String best = media2.getCoverImage().getBest();
            if (best == null) {
                best = media2.getBannerImage();
            }
            if (best != null) {
                c5155q.m8506Y(-1283060051);
                AbstractC7585p.m13184c(best, media2.getTitle().getPreferred(), AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573248, 4024);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-1282786321);
                AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), null, null, C10548x.m17061c(0.5f, AbstractC4362g2.m7472g(c5155q).f16786s), c5155q, 48, 4);
                c5155q.m8536q(false);
            }
            c5155q.m8536q(true);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f9, 0.0f, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i13 = c5155q.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10199j);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n4);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q, i13, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c4);
            AbstractC4237E3.m7395b(media2.getTitle().getPreferred(), null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC4362g2.m7473h(c5155q).f16148i, c5155q, 0, 3120, 55294);
            C5155q c5155q3 = c5155q;
            c5155q3.m8506Y(-1280877428);
            if (m7330d.length() > 0) {
                AbstractC4237E3.m7395b(m7330d, AbstractC6075a.m10201l(c7735n3, 0.0f, 3, 0.0f, 0.0f, 13), AbstractC4362g2.m7472g(c5155q3).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q3).f16151l, c5155q, 48, 0, 65528);
                c5155q3 = c5155q;
            }
            boolean z8 = false;
            c5155q3.m8536q(false);
            c5155q3.m8506Y(-1280867357);
            if (c4119v1.m7326d()) {
                AbstractC4237E3.m7395b("You are here", AbstractC6075a.m10201l(c7735n3, 0.0f, 3, 0.0f, 0.0f, 13), j8, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q3).f16154o, c5155q, 196662, 0, 65496);
                c5155q3 = c5155q;
                z8 = false;
            }
            c5155q3.m8536q(z8);
            c5155q3.m8536q(true);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q3);
            C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q3));
            c5155q2 = c5155q;
            AbstractC4362g2.m7468c(interfaceC5040a2, AbstractC3692p.m6856a(c7735n3, m6858c, AbstractC1523g.m3266b(20), 0.0f, c5155q, 6, 4), false, m6866h, AbstractC6929b.m12224b(1603195014, new C4120W(2, media2), c5155q2), c5155q2, ((i9 >> 6) & 14) | 196608, 20);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(c4119v1, interfaceC5040a, interfaceC5040a2, i8, 5);
        }
    }

    /* renamed from: y */
    public static final String m7368y(FuzzyDate fuzzyDate) {
        if (fuzzyDate != null) {
            Integer month = fuzzyDate.getMonth();
            String num = month != null ? month.toString() : null;
            Integer day = fuzzyDate.getDay();
            String num2 = day != null ? day.toString() : null;
            Integer year = fuzzyDate.getYear();
            ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{num, num2, year != null ? year.toString() : null});
            ArrayList arrayList = !m2276j0.isEmpty() ? m2276j0 : null;
            if (arrayList != null) {
                return AbstractC1147p.m2306R0(arrayList, "/", null, null, 0, null, null, 62);
            }
        }
        return null;
    }

    /* renamed from: z */
    public static final String m7369z(String str) {
        String lowerCase;
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{'_'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12369r1, 10));
        int i8 = 0;
        for (Object obj : m12369r1) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            String str2 = (String) obj;
            Locale locale = Locale.ROOT;
            String upperCase = str2.toUpperCase(locale);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            if (f15569d.contains(upperCase)) {
                lowerCase = str2.toUpperCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toUpperCase(...)");
            } else if (i8 == 0) {
                lowerCase = str2.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String valueOf = String.valueOf(lowerCase.charAt(0));
                    AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase2 = valueOf.toUpperCase(locale);
                    AbstractC5444k.m9027g(upperCase2, "toUpperCase(...)");
                    sb.append((Object) upperCase2);
                    String substring = lowerCase.substring(1);
                    AbstractC5444k.m9027g(substring, "substring(...)");
                    sb.append(substring);
                    lowerCase = sb.toString();
                }
            } else {
                lowerCase = str2.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            }
            arrayList.add(lowerCase);
            i8 = i9;
        }
        return AbstractC1147p.m2306R0(arrayList, " ", null, null, 0, null, null, 62);
    }
}
