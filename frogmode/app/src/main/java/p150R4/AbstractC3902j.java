package p150R4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.p231ui.semantics.ClearAndSetSemanticsElement;
import com.anilili.data.model.Media;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0253r0;
import p008B.C0265x0;
import p015B6.C0377o;
import p041E6.C0900B;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p091K4.C1995A1;
import p100L4.C2792A;
import p100L4.EnumC2795B;
import p109M4.C3019O;
import p121O0.AbstractC3225m;
import p121O0.C3220h;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3689m;
import p141Q4.C3679c;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p180V0.C4873v;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p244c1.InterfaceC6447b;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;
import p437y4.C12201f;

/* renamed from: R4.j */
/* loaded from: classes.dex */
public abstract class AbstractC3902j {
    static {
        float f8 = 16;
        new C0253r0(f8, f8, f8, f8);
    }

    /* renamed from: a */
    public static final void m7089a(InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        c5155q.m8509a0(815209301);
        int i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            m7094f("18+", interfaceC7738q, null, "Adult content", ((C4370i0) c5155q.m8530l(c5115v0)).f16790w, ((C4370i0) c5155q.m8530l(c5115v0)).f16791x, false, c5155q, ((i9 << 3) & 112) | 1575942, 4);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3857a(interfaceC7738q, i8, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x045c, code lost:
    
        if (r13.contains(p100L4.EnumC2795B.f9860q) == false) goto L182;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a7  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7090b(Media media, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, String str, InterfaceC5040a interfaceC5040a2, Integer num, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        int i11;
        int i12;
        Integer num2;
        C7735n c7735n;
        Integer num3;
        C3679c c3679c;
        Set m6319Z;
        C3617M c3617m;
        float f8;
        boolean m8516e;
        Object m8497O;
        InterfaceC5122Z interfaceC5122Z;
        C5155q c5155q2;
        InterfaceC7738q interfaceC7738q3;
        C3617M c3617m2;
        Set set;
        float f9;
        int i13;
        int i14;
        EnumC2795B enumC2795B;
        boolean z9;
        InterfaceC7738q m5612a;
        boolean m8520g;
        Object m8497O2;
        boolean z10;
        boolean m8520g2;
        Object m8497O3;
        int i15;
        C7730i c7730i;
        int i16;
        C6076b c6076b;
        String large;
        C5155q c5155q3;
        Integer averageScore;
        Set set2;
        C7735n c7735n2;
        Set set3;
        int i17;
        InterfaceC7738q interfaceC7738q4;
        Integer num4;
        InterfaceC7738q interfaceC7738q5;
        String str2;
        String str3;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(media, "media");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q.m8509a0(-901808014);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(media) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        int i18 = i9 & 4;
        if (i18 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 |= c5155q.m8520g(interfaceC7738q2) ? 256 : 128;
            int i19 = i10;
            if ((i8 & 3072) != 0) {
                i11 = i19 | (c5155q.m8522h(z8) ? 2048 : 1024);
            } else {
                i11 = i19;
            }
            if ((i8 & 24576) == 0) {
                i11 |= c5155q.m8520g(str) ? 16384 : 8192;
            }
            if ((196608 & i8) == 0) {
                i11 |= c5155q.m8524i(interfaceC5040a2) ? 131072 : 65536;
            }
            i12 = i9 & 64;
            if (i12 == 0) {
                i11 |= 1572864;
                num2 = num;
            } else {
                num2 = num;
                if ((i8 & 1572864) == 0) {
                    i11 |= c5155q.m8520g(num2) ? 1048576 : 524288;
                }
            }
            if ((i11 & 599187) == 599186 || !c5155q.m8487E()) {
                c7735n = C7735n.f31624m;
                if (i18 != 0) {
                    interfaceC7738q2 = c7735n;
                }
                num3 = i12 == 0 ? null : num2;
                c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
                m6319Z = AbstractC3487a.m6319Z(c5155q);
                if (c3679c.m6847i()) {
                    c5155q.m8506Y(945907836);
                    c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m;
                } else {
                    c5155q.m8506Y(945906524);
                    c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16150k;
                }
                c5155q.m8536q(false);
                f8 = 2;
                float mo610H = (((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo610H(c3617m.f13124b.f13197c) * f8) + 4;
                int id = media.getId();
                c5155q.m8506Y(5004770);
                m8516e = c5155q.m8516e(id);
                m8497O = c5155q.m8497O();
                Object obj = C5145l.f20694a;
                if (!m8516e || m8497O == obj) {
                    m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q.m8525i0(m8497O);
                }
                interfaceC5122Z = (InterfaceC5122Z) m8497O;
                if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 945930132, interfaceC5122Z)).booleanValue() || z8) {
                    InterfaceC7738q interfaceC7738q6 = interfaceC7738q2;
                    c5155q2 = c5155q;
                    interfaceC7738q3 = interfaceC7738q6;
                    c3617m2 = c3617m;
                    set = m6319Z;
                    f9 = f8;
                    i13 = i11;
                    i14 = 5004770;
                } else {
                    int id2 = media.getId();
                    String preferred = media.getTitle().getPreferred();
                    String best = media.getCoverImage().getBest();
                    String format = media.getFormat();
                    String m12389G0 = format != null ? AbstractC7056w.m12389G0(format, '_', ' ') : null;
                    Integer seasonYear = media.getSeasonYear();
                    String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m12389G0, seasonYear != null ? seasonYear.toString() : null}), " · ", null, null, 0, null, null, 62);
                    if (AbstractC7049p.m12354c1(m2306R0)) {
                        m2306R0 = null;
                    }
                    c5155q.m8506Y(5004770);
                    boolean m8520g3 = c5155q.m8520g(interfaceC5122Z);
                    Object m8497O4 = c5155q.m8497O();
                    if (m8520g3 || m8497O4 == obj) {
                        str3 = m2306R0;
                        m8497O4 = new C3019O(1, interfaceC5122Z);
                        c5155q.m8525i0(m8497O4);
                    } else {
                        str3 = m2306R0;
                    }
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O4;
                    c5155q.m8536q(false);
                    interfaceC7738q3 = interfaceC7738q2;
                    c3617m2 = c3617m;
                    i13 = i11;
                    f9 = f8;
                    set = m6319Z;
                    i14 = 5004770;
                    AbstractC3780G1.m7013b(id2, preferred, best, str3, interfaceC5040a3, "My list", null, null, false, null, c5155q, 196608, 960);
                    c5155q2 = c5155q;
                }
                c5155q2.m8536q(false);
                c5155q2.m8506Y(945956728);
                enumC2795B = EnumC2795B.f9865v;
                if (set.contains(enumC2795B)) {
                    m5612a = c7735n;
                    z9 = false;
                } else {
                    c5155q2.m8506Y(i14);
                    boolean m8524i = c5155q2.m8524i(media);
                    Object m8497O5 = c5155q2.m8497O();
                    if (m8524i || m8497O5 == obj) {
                        z9 = false;
                        m8497O5 = new C3877e(0, media);
                        c5155q2.m8525i0(m8497O5);
                    } else {
                        z9 = false;
                    }
                    c5155q2.m8536q(z9);
                    m5612a = AbstractC3225m.m5612a(c7735n, z9, (InterfaceC5042c) m8497O5);
                }
                c5155q2.m8536q(z9);
                InterfaceC7738q m6850c = AbstractC3682f.m6850c(interfaceC7738q3.mo483j(m5612a), (set.contains(enumC2795B) || !set.contains(EnumC2795B.f9866w)) ? AbstractC3682f.f13379i : AbstractC1523g.m3266b(12), 0.0f, c5155q2, 0, 6);
                c5155q2.m8506Y(-1746271574);
                int i20 = i13 & 7168;
                int i21 = i13 & 458752;
                m8520g = (i20 != 2048) | (i21 != 131072) | c5155q2.m8520g(interfaceC5122Z);
                m8497O2 = c5155q2.m8497O();
                if (!m8520g || m8497O2 == obj) {
                    z10 = false;
                    m8497O2 = new C3882f(z8, interfaceC5040a2, interfaceC5122Z, 0);
                    c5155q2.m8525i0(m8497O2);
                } else {
                    z10 = false;
                }
                c5155q2.m8536q(z10);
                Set set4 = set;
                InterfaceC7738q interfaceC7738q7 = interfaceC7738q3;
                C5155q c5155q4 = c5155q2;
                C3617M c3617m3 = c3617m2;
                InterfaceC7738q m6855a = AbstractC3689m.m6855a(m6850c, interfaceC5040a, (InterfaceC5040a) m8497O2, false, c5155q4, i13 & 112, 4);
                String m8443n = !z8 ? AbstractC5147m.m8443n("Save ", media.getTitle().getPreferred(), " to My Manga") : AbstractC5147m.m8443n("Move ", media.getTitle().getPreferred(), " on your anime list");
                C3220h m412x = AbstractC0165m.m412x(0, -1746271574, c5155q4);
                m8520g2 = (i20 != 2048) | (i21 != 131072) | c5155q4.m8520g(interfaceC5122Z);
                m8497O3 = c5155q4.m8497O();
                if (!m8520g2 || m8497O3 == obj) {
                    m8497O3 = new C3882f(z8, interfaceC5040a2, interfaceC5122Z, 1);
                    c5155q4.m8525i0(m8497O3);
                }
                c5155q4.m8536q(false);
                InterfaceC7738q m10181g = AbstractC6065a.m10181g(m6855a, "Open details", m412x, m8443n, (InterfaceC5040a) m8497O3, interfaceC5040a, 33);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                i15 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10181g);
                InterfaceC1392l.f4899d.getClass();
                InterfaceC5040a interfaceC5040a4 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(interfaceC5040a4);
                }
                C1386i c1386i = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
                C1386i c1386i2 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
                C1386i c1386i3 = C1390k.f4896g;
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                    AbstractC10303E.m16437A(i15, c5155q, i15, c1386i3);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                float f10 = 11;
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n, 1.0f), 0.6666667f), AbstractC5852a.m9664c(f10, 0.0f, f10, 0.0f, 10));
                AbstractC5148m0 abstractC5148m0 = AbstractC4380k0.f16860a;
                long j8 = ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16785r;
                C2792A c2792a = AbstractC10513V.f44630a;
                InterfaceC7738q m7099c = AbstractC3918m0.m7099c(AbstractC6065a.m10176b(m16047N, j8, c2792a), ((C4370i0) c5155q.m8530l(abstractC5148m0)).f16768a);
                c7730i = C7723b.f31599m;
                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                i16 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m7099c);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(interfaceC5040a4);
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i16))) {
                    AbstractC10303E.m16437A(i16, c5155q, i16, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                c6076b = C6076b.f24403a;
                large = media.getCoverImage().getLarge();
                if (large == null) {
                    large = media.getCoverImage().getExtraLarge();
                }
                AbstractC7585p.m13184c(large, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573296, 4024);
                c5155q3 = c5155q;
                averageScore = media.getAverageScore();
                if (averageScore == null) {
                    set2 = set4;
                } else {
                    set2 = set4;
                }
                averageScore = null;
                c5155q3.m8506Y(-1285635387);
                if (averageScore != null) {
                    m7095g(averageScore.intValue(), 0, c5155q3, AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31601o), 5));
                }
                c5155q3.m8536q(false);
                c5155q3.m8506Y(-1285631382);
                if (media.isAdult() && !set2.contains(EnumC2795B.f9864u)) {
                    m7089a(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, c7730i), 5), c5155q3, 0);
                }
                c5155q3.m8536q(false);
                c5155q3.m8506Y(-1285617085);
                if (!z8 && !set2.contains(EnumC2795B.f9861r)) {
                    C12201f c12201f = C12201f.f51503a;
                    if (C12201f.m19383c(media.getId())) {
                        m7092d(0, 0, c5155q3, AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31605s), 5));
                    }
                }
                c5155q3.m8536q(false);
                c5155q3.m8506Y(-1285610430);
                if (num3 == null) {
                    String m12361j1 = AbstractC7049p.m12361j1(2, num3.toString());
                    C3617M c3617m4 = ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16154o;
                    C4873v c4873v = AbstractC4860i.f19449o;
                    C4871t c4871t = C4871t.f19476w;
                    long j9 = ((C4370i0) c5155q3.m8530l(abstractC5148m0)).f16768a;
                    float f11 = 5;
                    c7735n2 = c7735n;
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31607u), f11), AbstractC5852a.m9664c(f11, 0.0f, f11, 0.0f, 10)), C10548x.m17061c(0.86f, C10548x.f44714b), c2792a), 1, C10548x.m17061c(0.8f, ((C4370i0) c5155q3.m8530l(abstractC5148m0)).f16768a), AbstractC5852a.m9664c(f11, 0.0f, f11, 0.0f, 10)), f11, f9);
                    i17 = 5;
                    set3 = set2;
                    AbstractC4237E3.m7395b(m12361j1, m10198i, j9, 0L, c4871t, c4873v, 0L, null, 0L, 0, false, 0, 0, null, c3617m4, c5155q3, 196608, 0, 65432);
                    c5155q3 = c5155q3;
                } else {
                    c7735n2 = c7735n;
                    set3 = set2;
                    i17 = 5;
                }
                c5155q3.m8536q(false);
                c5155q3.m8536q(true);
                c5155q3.m8506Y(1873709315);
                if (set3.contains(enumC2795B)) {
                    C7735n c7735n3 = c7735n2;
                    interfaceC7738q4 = c7735n3;
                    AbstractC4237E3.m7395b(media.getTitle().getPreferred(), AbstractC6079e.m10218i(AbstractC6075a.m10201l(c7735n3, 0.0f, i17, 0.0f, 0.0f, 13), mo610H, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, c3617m3, c5155q, 0, 3120, 55292);
                    c5155q3 = c5155q;
                } else {
                    interfaceC7738q4 = c7735n2;
                }
                c5155q3.m8536q(false);
                c5155q3.m8506Y(1873722539);
                if (!set3.contains(EnumC2795B.f9866w)) {
                    if (str == null) {
                        String format2 = media.getFormat();
                        String m12389G02 = format2 != null ? AbstractC7056w.m12389G0(format2, '_', ' ') : null;
                        Integer seasonYear2 = media.getSeasonYear();
                        String num5 = seasonYear2 != null ? seasonYear2.toString() : null;
                        Integer episodes = media.getEpisodes();
                        str2 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m12389G02, num5, episodes != null ? AbstractC0203L.m511l(episodes.intValue(), " EP") : null}), "  ·  ", null, null, 0, null, null, 62);
                    } else {
                        str2 = str;
                    }
                    C3617M c3617m5 = ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16154o;
                    long j10 = ((C4370i0) c5155q3.m8530l(abstractC5148m0)).f16786s;
                    if (set3.contains(enumC2795B)) {
                        interfaceC7738q4 = AbstractC6075a.m10201l(interfaceC7738q4, 0.0f, i17, 0.0f, 0.0f, 13);
                    }
                    C5155q c5155q5 = c5155q3;
                    AbstractC4237E3.m7395b(str2, interfaceC7738q4, j10, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m5, c5155q5, 0, 3120, 55288);
                    c5155q3 = c5155q5;
                }
                c5155q3.m8536q(false);
                c5155q3.m8536q(true);
                num4 = num3;
                interfaceC7738q5 = interfaceC7738q7;
            } else {
                c5155q.m8500S();
                num4 = num2;
                interfaceC7738q5 = interfaceC7738q2;
                c5155q3 = c5155q;
            }
            m8541v = c5155q3.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3887g(media, interfaceC5040a, interfaceC7738q5, z8, str, interfaceC5040a2, num4, i8, i9);
                return;
            }
            return;
        }
        interfaceC7738q2 = interfaceC7738q;
        int i192 = i10;
        if ((i8 & 3072) != 0) {
        }
        if ((i8 & 24576) == 0) {
        }
        if ((196608 & i8) == 0) {
        }
        i12 = i9 & 64;
        if (i12 == 0) {
        }
        if ((i11 & 599187) == 599186) {
        }
        c7735n = C7735n.f31624m;
        if (i18 != 0) {
        }
        if (i12 == 0) {
        }
        c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
        m6319Z = AbstractC3487a.m6319Z(c5155q);
        if (c3679c.m6847i()) {
        }
        c5155q.m8536q(false);
        f8 = 2;
        float mo610H2 = (((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo610H(c3617m.f13124b.f13197c) * f8) + 4;
        int id3 = media.getId();
        c5155q.m8506Y(5004770);
        m8516e = c5155q.m8516e(id3);
        m8497O = c5155q.m8497O();
        Object obj2 = C5145l.f20694a;
        if (!m8516e) {
        }
        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
        c5155q.m8525i0(m8497O);
        interfaceC5122Z = (InterfaceC5122Z) m8497O;
        if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 945930132, interfaceC5122Z)).booleanValue()) {
        }
        InterfaceC7738q interfaceC7738q62 = interfaceC7738q2;
        c5155q2 = c5155q;
        interfaceC7738q3 = interfaceC7738q62;
        c3617m2 = c3617m;
        set = m6319Z;
        f9 = f8;
        i13 = i11;
        i14 = 5004770;
        c5155q2.m8536q(false);
        c5155q2.m8506Y(945956728);
        enumC2795B = EnumC2795B.f9865v;
        if (set.contains(enumC2795B)) {
        }
        c5155q2.m8536q(z9);
        InterfaceC7738q m6850c2 = AbstractC3682f.m6850c(interfaceC7738q3.mo483j(m5612a), (set.contains(enumC2795B) || !set.contains(EnumC2795B.f9866w)) ? AbstractC3682f.f13379i : AbstractC1523g.m3266b(12), 0.0f, c5155q2, 0, 6);
        c5155q2.m8506Y(-1746271574);
        int i202 = i13 & 7168;
        int i212 = i13 & 458752;
        m8520g = (i202 != 2048) | (i212 != 131072) | c5155q2.m8520g(interfaceC5122Z);
        m8497O2 = c5155q2.m8497O();
        if (m8520g) {
        }
        z10 = false;
        m8497O2 = new C3882f(z8, interfaceC5040a2, interfaceC5122Z, 0);
        c5155q2.m8525i0(m8497O2);
        c5155q2.m8536q(z10);
        Set set42 = set;
        InterfaceC7738q interfaceC7738q72 = interfaceC7738q3;
        C5155q c5155q42 = c5155q2;
        C3617M c3617m32 = c3617m2;
        InterfaceC7738q m6855a2 = AbstractC3689m.m6855a(m6850c2, interfaceC5040a, (InterfaceC5040a) m8497O2, false, c5155q42, i13 & 112, 4);
        String m8443n2 = !z8 ? AbstractC5147m.m8443n("Save ", media.getTitle().getPreferred(), " to My Manga") : AbstractC5147m.m8443n("Move ", media.getTitle().getPreferred(), " on your anime list");
        C3220h m412x2 = AbstractC0165m.m412x(0, -1746271574, c5155q42);
        m8520g2 = (i202 != 2048) | (i212 != 131072) | c5155q42.m8520g(interfaceC5122Z);
        m8497O3 = c5155q42.m8497O();
        if (!m8520g2) {
        }
        m8497O3 = new C3882f(z8, interfaceC5040a2, interfaceC5122Z, 1);
        c5155q42.m8525i0(m8497O3);
        c5155q42.m8536q(false);
        InterfaceC7738q m10181g2 = AbstractC6065a.m10181g(m6855a2, "Open details", m412x2, m8443n2, (InterfaceC5040a) m8497O3, interfaceC5040a, 33);
        C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
        i15 = c5155q.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10181g2);
        InterfaceC1392l.f4899d.getClass();
        InterfaceC5040a interfaceC5040a42 = C1390k.f4891b;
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
        AbstractC10303E.m16437A(i15, c5155q, i15, c1386i32);
        C1386i c1386i42 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i42, c5155q, m13360c3);
        float f102 = 11;
        InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n, 1.0f), 0.6666667f), AbstractC5852a.m9664c(f102, 0.0f, f102, 0.0f, 10));
        AbstractC5148m0 abstractC5148m02 = AbstractC4380k0.f16860a;
        long j82 = ((C4370i0) c5155q.m8530l(abstractC5148m02)).f16785r;
        C2792A c2792a2 = AbstractC10513V.f44630a;
        InterfaceC7738q m7099c2 = AbstractC3918m0.m7099c(AbstractC6065a.m10176b(m16047N2, j82, c2792a2), ((C4370i0) c5155q.m8530l(abstractC5148m02)).f16768a);
        c7730i = C7723b.f31599m;
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
        i16 = c5155q.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m7099c2);
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i5, c5155q, m587e2);
        AbstractC5157r.m8579d0(c1386i22, c5155q, m8533n22);
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i16, c5155q, i16, c1386i32);
        AbstractC5157r.m8579d0(c1386i42, c5155q, m13360c22);
        c6076b = C6076b.f24403a;
        large = media.getCoverImage().getLarge();
        if (large == null) {
        }
        AbstractC7585p.m13184c(large, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573296, 4024);
        c5155q3 = c5155q;
        averageScore = media.getAverageScore();
        if (averageScore == null) {
        }
        averageScore = null;
        c5155q3.m8506Y(-1285635387);
        if (averageScore != null) {
        }
        c5155q3.m8536q(false);
        c5155q3.m8506Y(-1285631382);
        if (media.isAdult()) {
            m7089a(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, c7730i), 5), c5155q3, 0);
        }
        c5155q3.m8536q(false);
        c5155q3.m8506Y(-1285617085);
        if (!z8) {
            C12201f c12201f2 = C12201f.f51503a;
            if (C12201f.m19383c(media.getId())) {
            }
        }
        c5155q3.m8536q(false);
        c5155q3.m8506Y(-1285610430);
        if (num3 == null) {
        }
        c5155q3.m8536q(false);
        c5155q3.m8536q(true);
        c5155q3.m8506Y(1873709315);
        if (set3.contains(enumC2795B)) {
        }
        c5155q3.m8536q(false);
        c5155q3.m8506Y(1873722539);
        if (!set3.contains(EnumC2795B.f9866w)) {
        }
        c5155q3.m8536q(false);
        c5155q3.m8536q(true);
        num4 = num3;
        interfaceC7738q5 = interfaceC7738q72;
        m8541v = c5155q3.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: c */
    public static final void m7091c(C11428g c11428g, String str, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C0377o c0377o, C5155q c5155q, int i8, int i9) {
        InterfaceC7738q interfaceC7738q2;
        int i10;
        C0377o c0377o2;
        int i11;
        InterfaceC7738q interfaceC7738q3;
        C0377o c0377o3;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "contentDescription");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q2.m8509a0(2114762243);
        int i12 = i8 | (c5155q2.m8520g(c11428g) ? 4 : 2) | (c5155q2.m8520g(str) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128);
        int i13 = i9 & 8;
        if (i13 != 0) {
            i10 = i12 | 3072;
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i10 = i12 | (c5155q2.m8520g(interfaceC7738q2) ? 2048 : 1024);
        }
        int i14 = i9 & 16;
        if (i14 != 0) {
            i11 = i10 | 24576;
            c0377o2 = c0377o;
        } else {
            c0377o2 = c0377o;
            i11 = i10 | (c5155q2.m8520g(c0377o2) ? 16384 : 8192);
        }
        int i15 = i11;
        if ((i15 & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC7738q3 = interfaceC7738q2;
            c0377o3 = c0377o2;
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q interfaceC7738q4 = i13 != 0 ? c7735n : interfaceC7738q2;
            C0377o c0377o4 = i14 != 0 ? null : c0377o2;
            boolean z8 = c0377o4 != null && AbstractC3923n0.m7113c();
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10221l(interfaceC7738q4, 30), AbstractC1523g.f5359a);
            long j8 = C10548x.f44714b;
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC6065a.m10176b(AbstractC3923n0.m7111a(m16047N, c0377o4, C10548x.m17061c(0.3f, j8), 10), C10548x.m17061c(z8 ? 0.0f : 0.55f, j8), AbstractC10513V.f44630a), false, null, new C3220h(0), interfaceC5040a, 3);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i16 = c5155q2.f20740P;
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q2, i16, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC4239F0.m7398b(c11428g, str, AbstractC6079e.m10221l(c7735n, 17), C10548x.f44717e, c5155q2, (i15 & 112) | (i15 & 14) | 3456, 0);
            c5155q2 = c5155q2;
            c5155q2.m8536q(true);
            interfaceC7738q3 = interfaceC7738q4;
            c0377o3 = c0377o4;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3867c(c11428g, str, interfaceC5040a, interfaceC7738q3, c0377o3, i8, i9);
        }
    }

    /* renamed from: d */
    public static final void m7092d(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(377537342);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        }
        if ((i10 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            int i12 = ((i10 << 3) & 112) | 3078;
            interfaceC7738q2 = i11 != 0 ? C7735n.f31624m : interfaceC7738q;
            m7094f("DUB", interfaceC7738q2, null, "English dub available", 0L, 0L, false, c5155q, i12, 116);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3892h(interfaceC7738q2, i8, i9);
        }
    }

    /* renamed from: e */
    public static final void m7093e(int i8, C7735n c7735n, C5155q c5155q, int i9) {
        C7735n c7735n2;
        c5155q.m8509a0(-958329702);
        if ((((c5155q.m8516e(i8) ? 4 : 2) | i9 | 48) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            c7735n2 = C7735n.f31624m;
            String m511l = i8 > 99 ? "99+ NEW" : AbstractC0203L.m511l(i8, " NEW");
            String m511l2 = i8 == 1 ? "1 new episode" : AbstractC0203L.m511l(i8, " new episodes");
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            m7094f(m511l, c7735n2, null, m511l2, ((C4370i0) c5155q.m8530l(c5115v0)).f16768a, ((C4370i0) c5155q.m8530l(c5115v0)).f16769b, false, c5155q, 1572912, 4);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3872d(i8, i9, 0, c7735n2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0090  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7094f(final String str, final InterfaceC7738q interfaceC7738q, C11428g c11428g, String str2, long j8, long j9, boolean z8, C5155q c5155q, final int i8, final int i9) {
        int i10;
        C11428g c11428g2;
        int i11;
        String str3;
        int i12;
        long j10;
        int i13;
        int i14;
        long j11;
        int i15;
        boolean z9;
        int i16;
        String str4;
        boolean z10;
        C11428g c11428g3;
        int i17;
        InterfaceC7738q interfaceC7738q2;
        String str5;
        InterfaceC7738q interfaceC7738q3;
        int i18;
        C11428g c11428g4;
        String str6;
        boolean z11;
        final long j12;
        final boolean z12;
        final String str7;
        final C11428g c11428g5;
        final long j13;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(str, "text");
        c5155q.m8509a0(345793937);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        int i19 = i9 & 4;
        if (i19 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            c11428g2 = c11428g;
            i10 |= c5155q.m8520g(c11428g2) ? 256 : 128;
            i11 = i9 & 8;
            if (i11 == 0) {
                i10 |= 3072;
            } else if ((i8 & 3072) == 0) {
                str3 = str2;
                i10 |= c5155q.m8520g(str3) ? 2048 : 1024;
                i12 = i9 & 16;
                if (i12 != 0) {
                    i10 |= 24576;
                } else if ((i8 & 24576) == 0) {
                    j10 = j8;
                    i10 |= c5155q.m8518f(j10) ? 16384 : 8192;
                    i13 = i9 & 32;
                    if (i13 == 0) {
                        i10 |= 196608;
                        i14 = i19;
                        j11 = j9;
                    } else {
                        i14 = i19;
                        j11 = j9;
                        if ((i8 & 196608) == 0) {
                            i10 |= c5155q.m8518f(j11) ? 131072 : 65536;
                        }
                    }
                    i15 = i9 & 64;
                    if (i15 == 0) {
                        i10 |= 1572864;
                        z9 = z8;
                    } else {
                        z9 = z8;
                        if ((i8 & 1572864) == 0) {
                            i16 = 196608;
                            i10 |= c5155q.m8522h(z9) ? 1048576 : 524288;
                            if ((i10 & 599187) == 599186 || !c5155q.m8487E()) {
                                C7735n c7735n = C7735n.f31624m;
                                if (i14 != 0) {
                                    c11428g2 = null;
                                }
                                str4 = i11 != 0 ? null : str3;
                                long m17061c = i12 != 0 ? C10548x.m17061c(0.78f, C10548x.f44714b) : j10;
                                if (i13 != 0) {
                                    j11 = C10548x.f44717e;
                                }
                                long j14 = j11;
                                z10 = i15 != 0 ? true : z9;
                                C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o;
                                long j15 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                                float f8 = 5;
                                C1522f m3266b = AbstractC1523g.m3266b(f8);
                                c11428g3 = c11428g2;
                                c5155q.m8506Y(1595506330);
                                if (str4 != null) {
                                    c5155q.m8506Y(5004770);
                                    i17 = i10;
                                    boolean z13 = (i10 & 7168) == 2048;
                                    Object m8497O = c5155q.m8497O();
                                    if (z13 || m8497O == C5145l.f20694a) {
                                        m8497O = new C1995A1(str4, 11);
                                        c5155q.m8525i0(m8497O);
                                    }
                                    c5155q.m8536q(false);
                                    interfaceC7738q2 = new ClearAndSetSemanticsElement((InterfaceC5042c) m8497O);
                                } else {
                                    i17 = i10;
                                    interfaceC7738q2 = c7735n;
                                }
                                c5155q.m8536q(false);
                                InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q.mo483j(interfaceC7738q2), m3266b), m17061c, AbstractC10513V.f44630a);
                                if (z10) {
                                    str5 = str4;
                                    interfaceC7738q3 = AbstractC10102f.m16044K(c7735n, 1, C10548x.m17061c(0.6f, j15), m3266b);
                                } else {
                                    str5 = str4;
                                    interfaceC7738q3 = c7735n;
                                }
                                InterfaceC7738q mo483j = m10176b.mo483j(interfaceC7738q3);
                                float f9 = 2;
                                InterfaceC7738q m10198i = AbstractC6075a.m10198i(mo483j, f8, f9);
                                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                                i18 = c5155q.f20740P;
                                InterfaceC5142j0 m8533n = c5155q.m8533n();
                                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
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
                                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i18))) {
                                    AbstractC10303E.m16437A(i18, c5155q, i18, c1386i);
                                }
                                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                                c5155q.m8506Y(2057058304);
                                if (c11428g3 != null) {
                                    str6 = str5;
                                    z11 = false;
                                    AbstractC4239F0.m7398b(c11428g3, null, AbstractC6079e.m10221l(AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, f9, 0.0f, 11), ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo610H(c3617m.f13123a.f13073b)), j15, c5155q, ((i17 >> 6) & 14) | 48, 0);
                                    c11428g4 = c11428g3;
                                } else {
                                    c11428g4 = c11428g3;
                                    str6 = str5;
                                    z11 = false;
                                }
                                c5155q.m8536q(z11);
                                AbstractC4237E3.m7395b(str, null, j14, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, (i17 & 14) | i16 | ((i17 >> 9) & 896), 0, 65498);
                                c5155q.m8536q(true);
                                j12 = j14;
                                z12 = z10;
                                str7 = str6;
                                c11428g5 = c11428g4;
                                j13 = m17061c;
                            } else {
                                c5155q.m8500S();
                                j12 = j11;
                                c11428g5 = c11428g2;
                                str7 = str3;
                                j13 = j10;
                                z12 = z9;
                            }
                            m8541v = c5155q.m8541v();
                            if (m8541v != null) {
                                m8541v.f20721d = new InterfaceC5044e() { // from class: R4.i
                                    @Override // p186V6.InterfaceC5044e
                                    /* renamed from: i */
                                    public final Object mo3i(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                        boolean z14 = z12;
                                        AbstractC3902j.m7094f(str, interfaceC7738q, c11428g5, str7, j13, j12, z14, (C5155q) obj, m8587h0, i9);
                                        return C0900B.f3255a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                    }
                    i16 = 196608;
                    if ((i10 & 599187) == 599186) {
                    }
                    C7735n c7735n2 = C7735n.f31624m;
                    if (i14 != 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i13 != 0) {
                    }
                    long j142 = j11;
                    if (i15 != 0) {
                    }
                    C3617M c3617m2 = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o;
                    long j152 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                    float f82 = 5;
                    C1522f m3266b2 = AbstractC1523g.m3266b(f82);
                    c11428g3 = c11428g2;
                    c5155q.m8506Y(1595506330);
                    if (str4 != null) {
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q.mo483j(interfaceC7738q2), m3266b2), m17061c, AbstractC10513V.f44630a);
                    if (z10) {
                    }
                    InterfaceC7738q mo483j2 = m10176b2.mo483j(interfaceC7738q3);
                    float f92 = 2;
                    InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(mo483j2, f82, f92);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                    i18 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10198i2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (!c5155q.f20739O) {
                    }
                    AbstractC10303E.m16437A(i18, c5155q, i18, c1386i2);
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
                    c5155q.m8506Y(2057058304);
                    if (c11428g3 != null) {
                    }
                    c5155q.m8536q(z11);
                    AbstractC4237E3.m7395b(str, null, j142, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, (i17 & 14) | i16 | ((i17 >> 9) & 896), 0, 65498);
                    c5155q.m8536q(true);
                    j12 = j142;
                    z12 = z10;
                    str7 = str6;
                    c11428g5 = c11428g4;
                    j13 = m17061c;
                    m8541v = c5155q.m8541v();
                    if (m8541v != null) {
                    }
                }
                j10 = j8;
                i13 = i9 & 32;
                if (i13 == 0) {
                }
                i15 = i9 & 64;
                if (i15 == 0) {
                }
                i16 = 196608;
                if ((i10 & 599187) == 599186) {
                }
                C7735n c7735n22 = C7735n.f31624m;
                if (i14 != 0) {
                }
                if (i11 != 0) {
                }
                if (i12 != 0) {
                }
                if (i13 != 0) {
                }
                long j1422 = j11;
                if (i15 != 0) {
                }
                C3617M c3617m22 = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o;
                long j1522 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                float f822 = 5;
                C1522f m3266b22 = AbstractC1523g.m3266b(f822);
                c11428g3 = c11428g2;
                c5155q.m8506Y(1595506330);
                if (str4 != null) {
                }
                c5155q.m8536q(false);
                InterfaceC7738q m10176b22 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q.mo483j(interfaceC7738q2), m3266b22), m17061c, AbstractC10513V.f44630a);
                if (z10) {
                }
                InterfaceC7738q mo483j22 = m10176b22.mo483j(interfaceC7738q3);
                float f922 = 2;
                InterfaceC7738q m10198i22 = AbstractC6075a.m10198i(mo483j22, f822, f922);
                C0265x0 m589b22 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                i18 = c5155q.f20740P;
                InterfaceC5142j0 m8533n22 = c5155q.m8533n();
                InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m10198i22);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j22 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b22);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n22);
                C1386i c1386i22 = C1390k.f4896g;
                if (!c5155q.f20739O) {
                }
                AbstractC10303E.m16437A(i18, c5155q, i18, c1386i22);
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c22);
                c5155q.m8506Y(2057058304);
                if (c11428g3 != null) {
                }
                c5155q.m8536q(z11);
                AbstractC4237E3.m7395b(str, null, j1422, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m22, c5155q, (i17 & 14) | i16 | ((i17 >> 9) & 896), 0, 65498);
                c5155q.m8536q(true);
                j12 = j1422;
                z12 = z10;
                str7 = str6;
                c11428g5 = c11428g4;
                j13 = m17061c;
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                }
            }
            str3 = str2;
            i12 = i9 & 16;
            if (i12 != 0) {
            }
            j10 = j8;
            i13 = i9 & 32;
            if (i13 == 0) {
            }
            i15 = i9 & 64;
            if (i15 == 0) {
            }
            i16 = 196608;
            if ((i10 & 599187) == 599186) {
            }
            C7735n c7735n222 = C7735n.f31624m;
            if (i14 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (i13 != 0) {
            }
            long j14222 = j11;
            if (i15 != 0) {
            }
            C3617M c3617m222 = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o;
            long j15222 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
            float f8222 = 5;
            C1522f m3266b222 = AbstractC1523g.m3266b(f8222);
            c11428g3 = c11428g2;
            c5155q.m8506Y(1595506330);
            if (str4 != null) {
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10176b222 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q.mo483j(interfaceC7738q2), m3266b222), m17061c, AbstractC10513V.f44630a);
            if (z10) {
            }
            InterfaceC7738q mo483j222 = m10176b222.mo483j(interfaceC7738q3);
            float f9222 = 2;
            InterfaceC7738q m10198i222 = AbstractC6075a.m10198i(mo483j222, f8222, f9222);
            C0265x0 m589b222 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            i18 = c5155q.f20740P;
            InterfaceC5142j0 m8533n222 = c5155q.m8533n();
            InterfaceC7738q m13360c222 = AbstractC7739r.m13360c(c5155q, m10198i222);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j222 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b222);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n222);
            C1386i c1386i222 = C1390k.f4896g;
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i18, c5155q, i18, c1386i222);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c222);
            c5155q.m8506Y(2057058304);
            if (c11428g3 != null) {
            }
            c5155q.m8536q(z11);
            AbstractC4237E3.m7395b(str, null, j14222, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m222, c5155q, (i17 & 14) | i16 | ((i17 >> 9) & 896), 0, 65498);
            c5155q.m8536q(true);
            j12 = j14222;
            z12 = z10;
            str7 = str6;
            c11428g5 = c11428g4;
            j13 = m17061c;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        c11428g2 = c11428g;
        i11 = i9 & 8;
        if (i11 == 0) {
        }
        str3 = str2;
        i12 = i9 & 16;
        if (i12 != 0) {
        }
        j10 = j8;
        i13 = i9 & 32;
        if (i13 == 0) {
        }
        i15 = i9 & 64;
        if (i15 == 0) {
        }
        i16 = 196608;
        if ((i10 & 599187) == 599186) {
        }
        C7735n c7735n2222 = C7735n.f31624m;
        if (i14 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        if (i13 != 0) {
        }
        long j142222 = j11;
        if (i15 != 0) {
        }
        C3617M c3617m2222 = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o;
        long j152222 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
        float f82222 = 5;
        C1522f m3266b2222 = AbstractC1523g.m3266b(f82222);
        c11428g3 = c11428g2;
        c5155q.m8506Y(1595506330);
        if (str4 != null) {
        }
        c5155q.m8536q(false);
        InterfaceC7738q m10176b2222 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q.mo483j(interfaceC7738q2), m3266b2222), m17061c, AbstractC10513V.f44630a);
        if (z10) {
        }
        InterfaceC7738q mo483j2222 = m10176b2222.mo483j(interfaceC7738q3);
        float f92222 = 2;
        InterfaceC7738q m10198i2222 = AbstractC6075a.m10198i(mo483j2222, f82222, f92222);
        C0265x0 m589b2222 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
        i18 = c5155q.f20740P;
        InterfaceC5142j0 m8533n2222 = c5155q.m8533n();
        InterfaceC7738q m13360c2222 = AbstractC7739r.m13360c(c5155q, m10198i2222);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2222 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b2222);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2222);
        C1386i c1386i2222 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i18, c5155q, i18, c1386i2222);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2222);
        c5155q.m8506Y(2057058304);
        if (c11428g3 != null) {
        }
        c5155q.m8536q(z11);
        AbstractC4237E3.m7395b(str, null, j142222, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2222, c5155q, (i17 & 14) | i16 | ((i17 >> 9) & 896), 0, 65498);
        c5155q.m8536q(true);
        j12 = j142222;
        z12 = z10;
        str7 = str6;
        c11428g5 = c11428g4;
        j13 = m17061c;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: g */
    public static final void m7095g(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        c5155q.m8509a0(-803045415);
        int i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16);
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            m7096h(AbstractC0203L.m511l(i8, "%"), AbstractC0203L.m513n("Rated ", i8, " percent"), interfaceC7738q, c5155q, (i10 << 3) & 896);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3892h(i8, interfaceC7738q, i9);
        }
    }

    /* renamed from: h */
    public static final void m7096h(String str, String str2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        AbstractC5444k.m9028h(str, "score");
        AbstractC5444k.m9028h(str2, "description");
        c5155q.m8509a0(1580846100);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            m7094f(str, interfaceC7738q, AbstractC3488b.m6369J(), str2, 0L, 0L, false, c5155q, (i9 & 14) | 1572864 | ((i9 >> 3) & 112) | ((i9 << 6) & 7168), 48);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3862b(str, str2, interfaceC7738q, i8, 0);
        }
    }
}
