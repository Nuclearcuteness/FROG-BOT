package p228a5;

import android.content.Context;
import android.support.v4.media.session.C6062z;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.ZIndexElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import com.anilili.data.model.CoverImage;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.MediaTitle;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.Viewer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p000A.C0013n;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0253r0;
import p008B.C0265x0;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p039E4.AbstractC0802E;
import p039E4.AbstractC0855q;
import p039E4.C0798A;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0814Q;
import p039E4.C0825b;
import p039E4.C0827c;
import p039E4.C0844k0;
import p039E4.C0853p;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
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
import p059G6.C1325c;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p071I1.C1670H;
import p085J7.AbstractC1965l;
import p100L4.C2792A;
import p100L4.EnumC2795B;
import p106M1.C2996a;
import p109M4.C3016L;
import p109M4.C3018N;
import p109M4.C3036d;
import p114N1.AbstractC3166b;
import p119N6.C3208b;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3366c2;
import p125O4.C3467y0;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3510a;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p137Q0.C3617M;
import p140Q3.AbstractC3656a;
import p141Q4.AbstractC3662C;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3689m;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3838V0;
import p150R4.AbstractC3902j;
import p150R4.C3785H2;
import p150R4.C3830T0;
import p150R4.C3844W2;
import p150R4.C3850Y0;
import p150R4.C3855Z1;
import p150R4.C3864b1;
import p150R4.C3870c2;
import p150R4.C3874d1;
import p150R4.C3927o;
import p150R4.C3933p0;
import p150R4.C3964v1;
import p150R4.C3968w0;
import p150R4.C3974x1;
import p150R4.C3979y1;
import p159S4.C4064D;
import p159S4.C4079I;
import p159S4.C4201x1;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4358f3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4397n2;
import p162T.AbstractC4425t0;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4582z;
import p174U3.AbstractC4759u;
import p175U4.C4770F;
import p175U4.C4771G;
import p175U4.C4772H;
import p175U4.C4782g;
import p175U4.C4784i;
import p175U4.C4785j;
import p175U4.C4789n;
import p175U4.C4801z;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p184V4.AbstractC4925I1;
import p184V4.C4932M;
import p184V4.C4973e1;
import p184V4.C4989k;
import p184V4.C4998n;
import p184V4.C5000n1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5267G1;
import p193W4.C5271I;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p213Y6.AbstractC5779a;
import p219Z4.C5825i;
import p222a.AbstractC5852a;
import p239b5.C6362M;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p282g5.AbstractC7501g;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.Instant;
import p304j$.time.ZoneId;
import p304j$.time.format.DateTimeFormatter;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p407v.AbstractC11371g;
import p408v0.C11428g;
import p415w.C11633D0;
import p437y4.C12201f;
import p442z0.AbstractC12295c;
import p445z3.C12387i;
import p446z4.C12438e;
import p446z4.C12447k;
import p446z4.EnumC12436d;

/* renamed from: a5.D0 */
/* loaded from: classes3.dex */
public abstract class AbstractC5927D0 {

    /* renamed from: a */
    public static final List f23408a = AbstractC1148q.m2345h0(new C3855Z1(null, "Any format"), new C3855Z1("TV", "TV"), new C3855Z1("MOVIE", "Movie"), new C3855Z1("ONA", "ONA"), new C3855Z1("OVA", "OVA"), new C3855Z1("SPECIAL", "Special"));

    /* renamed from: b */
    public static final List f23409b = AbstractC1148q.m2345h0(new C3855Z1(null, "Any airing status"), new C3855Z1("RELEASING", "Ongoing"), new C3855Z1("FINISHED", "Completed"), new C3855Z1("NOT_YET_RELEASED", "Upcoming"), new C3855Z1("HIATUS", "On hiatus"), new C3855Z1("CANCELLED", "Cancelled"));

    /* renamed from: c */
    public static final ArrayList f23410c;

    /* renamed from: d */
    public static final Set f23411d;

    static {
        C3208b c3208b = EnumC6010t.f23889p;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c3208b, 10));
        C1134c c1134c = new C1134c(0, c3208b);
        while (c1134c.hasNext()) {
            EnumC6010t enumC6010t = (EnumC6010t) c1134c.next();
            arrayList.add(new C3855Z1(enumC6010t.name(), "Sort: ".concat(enumC6010t.f23890m)));
        }
        f23410c = arrayList;
        f23411d = AbstractC1130L.m2244W("CURRENT", "REPEATING", "PAUSED");
    }

    /* JADX WARN: Code restructure failed: missing block: B:287:0x01aa, code lost:
    
        if (r0 > 0) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0242  */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean, int] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9794A(final C5949O0 c5949o0, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8, final int i9) {
        int i10;
        final InterfaceC7738q interfaceC7738q2;
        String str;
        String str2;
        Integer num;
        String str3;
        Integer num2;
        InterfaceC5122Z interfaceC5122Z;
        int i11;
        int i12;
        InterfaceC5122Z interfaceC5122Z2;
        int i13;
        C5155q c5155q2;
        C10207e c10207e;
        Object obj;
        Integer num3;
        InterfaceC5122Z interfaceC5122Z3;
        EnumC12436d enumC12436d;
        String str4;
        C7735n c7735n;
        Set set;
        InterfaceC7738q interfaceC7738q3;
        final ?? r42;
        char c6;
        InterfaceC5122Z interfaceC5122Z4;
        int i14;
        C5155q c5155q3;
        String str5;
        final C5949O0 c5949o02;
        InterfaceC7738q interfaceC7738q4;
        int i15;
        InterfaceC7738q mo483j;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String str6;
        EnumC2795B enumC2795B;
        EnumC2795B enumC2795B2;
        String str7;
        InterfaceC7738q interfaceC7738q5;
        float f8;
        Set set2;
        C5115V0 c5115v0;
        String str8;
        Set set3;
        boolean m8520g;
        Object m8497O;
        final InterfaceC5042c interfaceC5042c2;
        Object c5979d0;
        Object obj2;
        boolean z12;
        InterfaceC5122Z interfaceC5122Z5;
        EnumC12436d enumC12436d2;
        int i16;
        int i17;
        int i18;
        String str9;
        String str10;
        Object m8497O2;
        final C5949O0 c5949o03 = c5949o0;
        C5155q c5155q4 = c5155q;
        c5155q4.m8509a0(-1460348415);
        if ((i8 & 6) == 0) {
            i10 = (c5155q4.m8520g(c5949o03) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q4.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q4.m8524i(interfaceC5040a) ? 256 : 128;
        }
        int i19 = i9 & 8;
        if (i19 != 0) {
            i10 |= 3072;
            interfaceC7738q2 = interfaceC7738q;
        } else if ((i8 & 3072) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 |= c5155q4.m8520g(interfaceC7738q2) ? 2048 : 1024;
        } else {
            interfaceC7738q2 = interfaceC7738q;
        }
        if ((i10 & 1171) == 1170 && c5155q4.m8487E()) {
            c5155q4.m8500S();
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            if (i19 != 0) {
                interfaceC7738q2 = c7735n2;
            }
            C3679c c3679c = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
            Context context = (Context) c5155q4.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Set m6319Z = AbstractC3487a.m6319Z(c5155q4);
            Object m8497O3 = c5155q4.m8497O();
            Object obj3 = C5145l.f20694a;
            if (m8497O3 == obj3) {
                m8497O3 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q4), c5155q4);
            }
            C10207e c10207e2 = ((C5171y) m8497O3).f20858m;
            EnumC12436d.f52427n.getClass();
            EnumC12436d m19628b = C12387i.m19628b();
            c5155q4.m8506Y(1849434622);
            Object m8497O4 = c5155q4.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8497O4 == obj3) {
                m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q4.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O4;
            c5155q4.m8536q(false);
            int i20 = c5949o03.f23535a;
            c5155q4.m8506Y(5004770);
            boolean m8516e = c5155q4.m8516e(i20);
            Object m8497O5 = c5155q4.m8497O();
            if (m8516e || m8497O5 == obj3) {
                m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q4.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) m8497O5;
            c5155q4.m8536q(false);
            c5155q4.m8506Y(5004770);
            int i21 = c5949o03.f23535a;
            boolean m8516e2 = c5155q4.m8516e(i21);
            Object m8497O6 = c5155q4.m8497O();
            if (m8516e2 || m8497O6 == obj3) {
                m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q4.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) m8497O6;
            c5155q4.m8536q(false);
            c5155q4.m8506Y(5004770);
            int i22 = i10 & 14;
            boolean z13 = i22 == 4;
            Object m8497O7 = c5155q4.m8497O();
            String str11 = c5949o03.f23540f;
            InterfaceC7738q interfaceC7738q6 = interfaceC7738q2;
            Integer num4 = c5949o03.f23543i;
            if (z13 || m8497O7 == obj3) {
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                int intValue = num4 != null ? num4.intValue() : 0;
                if (str11 != null) {
                    str2 = str11.toUpperCase(Locale.ROOT);
                    str = str11;
                    AbstractC5444k.m9027g(str2, "toUpperCase(...)");
                } else {
                    str = str11;
                    str2 = null;
                }
                if (str2 != null ? f23411d.contains(str2) : intValue > 0) {
                    Integer num5 = c5949o03.f23546l;
                    if (num5 != null) {
                        if (num5.intValue() <= 0) {
                            num5 = null;
                        }
                        if (num5 != null) {
                            int intValue2 = num5.intValue();
                            Long l8 = c5949o03.f23547m;
                            if (l8 == null || l8.longValue() <= 0) {
                                l8 = null;
                            }
                            if (l8 == null || currentTimeMillis < l8.longValue() + 5400) {
                                intValue2--;
                            }
                            num = Integer.valueOf(intValue2);
                        }
                    }
                    num = null;
                    if (num != null) {
                        int intValue3 = num.intValue() - intValue;
                        Integer valueOf = Integer.valueOf(intValue3);
                        if (intValue3 > 0) {
                            m8497O7 = valueOf;
                            c5155q4.m8525i0(m8497O7);
                        }
                    }
                }
                m8497O7 = null;
                c5155q4.m8525i0(m8497O7);
            } else {
                str = str11;
            }
            Integer num6 = (Integer) m8497O7;
            boolean booleanValue = ((Boolean) AbstractC10303E.m16465s(c5155q4, false, 1059507796, interfaceC5122Z6)).booleanValue();
            Integer num7 = c5949o03.f23544j;
            Integer num8 = num6;
            String str12 = c5949o03.f23538d;
            if (booleanValue) {
                if (num4 == null || num4.intValue() <= 0) {
                    i16 = i22;
                    i17 = i10;
                    if (num7 != null) {
                        str10 = num7 + " episodes";
                    } else {
                        if (str12 != null) {
                            str9 = AbstractC7056w.m12389G0(str12, '_', ' ');
                            i18 = 5004770;
                        } else {
                            i18 = 5004770;
                            str9 = null;
                        }
                        c5155q4.m8506Y(i18);
                        m8497O2 = c5155q4.m8497O();
                        if (m8497O2 == obj3) {
                            m8497O2 = new C5959U(7, interfaceC5122Z6);
                            c5155q4.m8525i0(m8497O2);
                        }
                        c5155q4.m8536q(false);
                        num2 = num7;
                        interfaceC5122Z2 = interfaceC5122Z7;
                        int i23 = i16;
                        str3 = str12;
                        i11 = i23;
                        i13 = i21;
                        i12 = i17;
                        interfaceC5122Z = interfaceC5122Z6;
                        c10207e = c10207e2;
                        AbstractC3780G1.m7013b(c5949o03.f23535a, c5949o03.f23536b, c5949o03.f23537c, str9, (InterfaceC5040a) m8497O2, "My library", interfaceC5040a, null, false, null, c5155q4, ((i17 << 12) & 3670016) | 221184, 896);
                        c5155q2 = c5155q4;
                    }
                } else {
                    i16 = i22;
                    i17 = i10;
                    str10 = "Episode " + num4 + " of " + (num7 == null ? "?" : num7);
                }
                str9 = str10;
                i18 = 5004770;
                c5155q4.m8506Y(i18);
                m8497O2 = c5155q4.m8497O();
                if (m8497O2 == obj3) {
                }
                c5155q4.m8536q(false);
                num2 = num7;
                interfaceC5122Z2 = interfaceC5122Z7;
                int i232 = i16;
                str3 = str12;
                i11 = i232;
                i13 = i21;
                i12 = i17;
                interfaceC5122Z = interfaceC5122Z6;
                c10207e = c10207e2;
                AbstractC3780G1.m7013b(c5949o03.f23535a, c5949o03.f23536b, c5949o03.f23537c, str9, (InterfaceC5040a) m8497O2, "My library", interfaceC5040a, null, false, null, c5155q4, ((i17 << 12) & 3670016) | 221184, 896);
                c5155q2 = c5155q4;
            } else {
                str3 = str12;
                num2 = num7;
                interfaceC5122Z = interfaceC5122Z6;
                i11 = i22;
                i12 = i10;
                interfaceC5122Z2 = interfaceC5122Z7;
                i13 = i21;
                c5155q2 = c5155q4;
                c10207e = c10207e2;
            }
            boolean booleanValue2 = ((Boolean) AbstractC10303E.m16465s(c5155q2, false, 1059520940, interfaceC5122Z2)).booleanValue();
            String str13 = c5949o03.f23536b;
            if (!booleanValue2 || m19628b == null) {
                obj = obj3;
                num3 = num4;
                interfaceC5122Z3 = interfaceC5122Z8;
                enumC12436d = m19628b;
                str4 = str13;
                c7735n = c7735n2;
                set = m6319Z;
                interfaceC7738q3 = interfaceC7738q6;
                r42 = 0;
                c6 = ' ';
                interfaceC5122Z4 = interfaceC5122Z2;
                i14 = 4;
                c5155q3 = c5155q2;
            } else {
                String str14 = m19628b.f52431m;
                String concat = "Remove from ".concat(str14);
                String str15 = str13 + " comes off your " + str14 + " list completely — its status, episode count and score with it, and there is no undo on either service. It leaves this device's watchlist and Continue Watching too. Downloaded episodes stay.";
                boolean z14 = !((Boolean) interfaceC5122Z8.getValue()).booleanValue();
                c5155q2.m8506Y(-1224400529);
                int i24 = i12;
                InterfaceC5122Z interfaceC5122Z9 = interfaceC5122Z2;
                boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z2) | c5155q2.m8520g(interfaceC5122Z8) | c5155q2.m8524i(c10207e) | (i11 == 4) | ((i24 & 896) == 256) | c5155q2.m8516e(m19628b.ordinal()) | c5155q2.m8524i(context);
                Object m8497O8 = c5155q2.m8497O();
                if (m8520g2 || m8497O8 == obj3) {
                    obj2 = obj3;
                    num3 = num4;
                    interfaceC5122Z4 = interfaceC5122Z9;
                    z12 = false;
                    C10207e c10207e3 = c10207e;
                    interfaceC5122Z5 = interfaceC5122Z8;
                    c5979d0 = new C5979d0(c10207e3, interfaceC5122Z4, interfaceC5122Z5, c5949o03, interfaceC5040a, m19628b, context);
                    c5949o03 = c5949o03;
                    enumC12436d2 = m19628b;
                    c5155q2.m8525i0(c5979d0);
                } else {
                    obj2 = obj3;
                    num3 = num4;
                    interfaceC5122Z5 = interfaceC5122Z8;
                    enumC12436d2 = m19628b;
                    c5979d0 = m8497O8;
                    interfaceC5122Z4 = interfaceC5122Z9;
                    z12 = false;
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) c5979d0;
                boolean m16445I = AbstractC10303E.m16445I(c5155q2, z12, 5004770, interfaceC5122Z4);
                Object m8497O9 = c5155q2.m8497O();
                if (m16445I || m8497O9 == obj2) {
                    m8497O9 = new C5959U(8, interfaceC5122Z4);
                    c5155q2.m8525i0(m8497O9);
                }
                InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O9;
                c5155q2.m8536q(z12);
                c6 = ' ';
                i12 = i24;
                interfaceC5122Z3 = interfaceC5122Z5;
                enumC12436d = enumC12436d2;
                obj = obj2;
                str4 = str13;
                set = m6319Z;
                interfaceC7738q3 = interfaceC7738q6;
                r42 = 0;
                C5155q c5155q5 = c5155q2;
                c7735n = c7735n2;
                i14 = 4;
                AbstractC4582z.m7604c(concat, "Delete this from your list?", str15, "Delete", interfaceC5040a2, interfaceC5040a3, null, null, false, z14, null, c5155q5, 3120, 1472);
                c5155q3 = c5155q5;
            }
            c5155q3.m8536q(r42);
            c5155q3.m8506Y(1059599748);
            if (c3679c.m6847i()) {
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str != null ? m9808O(str) : null, str3 != null ? AbstractC7056w.m12389G0(str3, '_', c6) : null}), "  •  ", null, null, 0, null, null, 62);
                c5155q3.m8506Y(-1633490746);
                boolean z15 = ((i12 & 112) == c6) | (i11 == i14);
                Object m8497O10 = c5155q3.m8497O();
                if (z15 || m8497O10 == obj) {
                    interfaceC5042c2 = interfaceC5042c;
                    m8497O10 = new InterfaceC5040a() { // from class: a5.e0
                        @Override // p186V6.InterfaceC5040a
                        /* renamed from: a */
                        public final Object mo15a() {
                            switch (r42) {
                                case 0:
                                    interfaceC5042c2.mo350c(Integer.valueOf(c5949o03.f23535a));
                                    break;
                                case 1:
                                    interfaceC5042c2.mo350c(Integer.valueOf(c5949o03.f23535a));
                                    break;
                                default:
                                    interfaceC5042c2.mo350c(Integer.valueOf(c5949o03.f23535a));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    c5155q3.m8525i0(m8497O10);
                } else {
                    interfaceC5042c2 = interfaceC5042c;
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O10;
                Object m507h = AbstractC0203L.m507h(5004770, c5155q3, r42);
                if (m507h == obj) {
                    m507h = new C5959U(9, interfaceC5122Z);
                    c5155q3.m8525i0(m507h);
                }
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m507h;
                c5155q3.m8536q(r42);
                StringBuilder sb = new StringBuilder("Open ");
                String str16 = str4;
                sb.append(str16);
                String sb2 = sb.toString();
                final InterfaceC7738q interfaceC7738q7 = interfaceC7738q3;
                m9798E(c5949o03.f23536b, m2306R0, interfaceC5040a4, interfaceC5040a5, sb2, AbstractC5147m.m8443n("Move ", str16, " on your anime list"), !AbstractC5444k.m9023c(interfaceC7738q7, c7735n) ? interfaceC7738q7 : AbstractC6079e.m10225p(c7735n, AbstractC4925I1.f19758b), AbstractC6929b.m12224b(782560964, new C4079I(c5949o03, set, num8, 3), c5155q3), c5155q, 12585984);
                c5155q.m8536q(r42);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i25 = 1;
                    final InterfaceC5042c interfaceC5042c3 = interfaceC5042c2;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: a5.c0
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj4, Object obj5) {
                            switch (i25) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                    InterfaceC7738q interfaceC7738q8 = interfaceC7738q7;
                                    AbstractC5927D0.m9794A(c5949o03, interfaceC5042c3, interfaceC5040a, interfaceC7738q8, (C5155q) obj4, m8587h0, i9);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                    InterfaceC7738q interfaceC7738q9 = interfaceC7738q7;
                                    AbstractC5927D0.m9794A(c5949o03, interfaceC5042c3, interfaceC5040a, interfaceC7738q9, (C5155q) obj4, m8587h02, i9);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            C7735n c7735n3 = c7735n;
            Set set4 = set;
            String str17 = str3;
            InterfaceC5122Z interfaceC5122Z10 = interfaceC5122Z;
            InterfaceC7738q interfaceC7738q8 = interfaceC7738q3;
            String str18 = str4;
            c5155q3.m8536q(r42);
            c5155q3.m8506Y(-1633490746);
            int i26 = i12 & 112;
            boolean z16 = (i26 == c6) | (i11 == i14);
            Object m8497O11 = c5155q3.m8497O();
            if (z16 || m8497O11 == obj) {
                str5 = str17;
                final int i27 = 1;
                m8497O11 = new InterfaceC5040a() { // from class: a5.e0
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        switch (i27) {
                            case 0:
                                interfaceC5042c.mo350c(Integer.valueOf(c5949o03.f23535a));
                                break;
                            case 1:
                                interfaceC5042c.mo350c(Integer.valueOf(c5949o03.f23535a));
                                break;
                            default:
                                interfaceC5042c.mo350c(Integer.valueOf(c5949o03.f23535a));
                                break;
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q3.m8525i0(m8497O11);
            } else {
                str5 = str17;
            }
            InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O11;
            Object m507h2 = AbstractC0203L.m507h(5004770, c5155q3, r42);
            if (m507h2 == obj) {
                m507h2 = new C5959U(10, interfaceC5122Z10);
                c5155q3.m8525i0(m507h2);
            }
            c5155q3.m8536q(r42);
            Object obj4 = obj;
            InterfaceC5122Z interfaceC5122Z11 = interfaceC5122Z4;
            C5155q c5155q6 = c5155q3;
            InterfaceC5122Z interfaceC5122Z12 = interfaceC5122Z3;
            InterfaceC7738q m6855a = AbstractC3689m.m6855a(c7735n3, interfaceC5040a6, (InterfaceC5040a) m507h2, false, c5155q6, 390, 4);
            String m8427F = AbstractC5147m.m8427F("Open ", str18);
            String str19 = "Move " + str18 + " on your anime list";
            c5155q6.m8506Y(5004770);
            Object m8497O12 = c5155q6.m8497O();
            if (m8497O12 == obj4) {
                m8497O12 = new C5959U(12, interfaceC5122Z10);
                c5155q6.m8525i0(m8497O12);
            }
            InterfaceC5040a interfaceC5040a7 = (InterfaceC5040a) m8497O12;
            c5155q6.m8536q(false);
            c5155q6.m8506Y(-1633490746);
            boolean z17 = (i11 == 4) | (i26 == 32);
            Object m8497O13 = c5155q6.m8497O();
            if (z17 || m8497O13 == obj4) {
                final int i28 = 2;
                c5949o02 = c5949o0;
                m8497O13 = new InterfaceC5040a() { // from class: a5.e0
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        switch (i28) {
                            case 0:
                                interfaceC5042c.mo350c(Integer.valueOf(c5949o02.f23535a));
                                break;
                            case 1:
                                interfaceC5042c.mo350c(Integer.valueOf(c5949o02.f23535a));
                                break;
                            default:
                                interfaceC5042c.mo350c(Integer.valueOf(c5949o02.f23535a));
                                break;
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q6.m8525i0(m8497O13);
            } else {
                c5949o02 = c5949o0;
            }
            c5155q6.m8536q(false);
            InterfaceC7738q m10181g = AbstractC6065a.m10181g(m6855a, m8427F, null, str19, interfaceC5040a7, (InterfaceC5040a) m8497O13, 37);
            if (AbstractC5444k.m9023c(interfaceC7738q8, c7735n3)) {
                interfaceC7738q4 = interfaceC7738q8;
                i15 = 9;
                c5155q6.m8506Y(-1509554888);
                mo483j = AbstractC3682f.m6850c(AbstractC6079e.m10225p(c7735n3, c3679c.m6842d()), AbstractC3682f.f13379i, 0.0f, c5155q6, 0, 6).mo483j(m10181g);
                c5155q6.m8536q(false);
            } else {
                c5155q6.m8506Y(-1509640014);
                i15 = 9;
                interfaceC7738q4 = interfaceC7738q8;
                mo483j = AbstractC3682f.m6850c(interfaceC7738q8, AbstractC3682f.f13379i, 0.0f, c5155q6, (i12 >> 9) & 14, 6).mo483j(m10181g);
                c5155q6.m8536q(false);
            }
            C0222c c0222c = AbstractC0240l.f808c;
            C7728g c7728g = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, c5155q6, 0);
            int i29 = c5155q6.f20740P;
            InterfaceC5142j0 m8533n = c5155q6.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q6, mo483j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q6.m8513c0();
            if (c5155q6.f20739O) {
                c5155q6.m8532m(c1388j);
            } else {
                c5155q6.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q6, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q6, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i29))) {
                AbstractC10303E.m16437A(i29, c5155q6, i29, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q6, m13360c);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n3, 1.0f), 0.6666667f), AbstractC1523g.m3266b(i15));
            C5115V0 c5115v02 = AbstractC4380k0.f16860a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, ((C4370i0) c5155q6.m8530l(c5115v02)).f16785r, AbstractC10513V.f44630a);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i30 = c5155q6.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q6.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q6, m10176b);
            c5155q6.m8513c0();
            if (c5155q6.f20739O) {
                c5155q6.m8532m(c1388j);
            } else {
                c5155q6.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q6, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q6, m8533n2);
            if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i30))) {
                AbstractC10303E.m16437A(i30, c5155q6, i30, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q6, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            EnumC12436d enumC12436d3 = enumC12436d;
            AbstractC7585p.m13184c(c5949o02.f23537c, c5949o02.f23536b, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573248, 4024);
            c5155q4 = c5155q;
            if (set4.contains(EnumC2795B.f9860q)) {
                c5155q4.m8506Y(-1172069239);
                c5155q4.m8536q(false);
            } else {
                Double d8 = c5949o02.f23541g;
                if (d8 != null) {
                    c5155q4.m8506Y(-1172061420);
                    m9799F(d8.doubleValue(), AbstractC6075a.m10197h(c6076b.mo590a(c7735n3, c7730i), 5), c5155q4, 0);
                    c5155q4.m8536q(false);
                } else {
                    Integer num9 = c5949o02.f23542h;
                    if (num9 != null) {
                        c5155q4.m8506Y(-1172057386);
                        AbstractC3902j.m7095g(num9.intValue(), 0, c5155q4, AbstractC6075a.m10197h(c6076b.mo590a(c7735n3, c7730i), 5));
                        c5155q4.m8536q(false);
                    } else {
                        c5155q4.m8506Y(-1973948867);
                        c5155q4.m8536q(false);
                    }
                }
            }
            if (num3 == null || set4.contains(EnumC2795B.f9863t)) {
                num3 = null;
            }
            c5155q4.m8506Y(-1172051704);
            if (num3 == null) {
                z8 = false;
            } else {
                z8 = false;
                AbstractC3780G1.m7033m(num3.intValue() + "/" + (num2 == null ? "?" : num2), AbstractC6075a.m10197h(c6076b.mo590a(c7735n3, C7723b.f31601o), 5), c5155q4, 0);
            }
            c5155q4.m8536q(z8);
            float f9 = 5;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(c6076b.mo590a(c7735n3, C7723b.f31605s), f9);
            int i31 = 3;
            C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(3), c7728g, c5155q4, 6);
            int i32 = c5155q4.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q4.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q4, m10197h);
            c5155q4.m8513c0();
            if (c5155q4.f20739O) {
                c5155q4.m8532m(c1388j);
            } else {
                c5155q4.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q4, m591a2);
            AbstractC5157r.m8579d0(c1386i2, c5155q4, m8533n3);
            if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i32))) {
                AbstractC10303E.m16437A(i32, c5155q4, i32, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q4, m13360c3);
            if (num8 == null || set4.contains(EnumC2795B.f9862s)) {
                num8 = null;
            }
            c5155q4.m8506Y(1906079179);
            if (num8 == null) {
                z9 = false;
            } else {
                z9 = false;
                AbstractC3902j.m7093e(num8.intValue(), null, c5155q4, 0);
            }
            c5155q4.m8536q(z9);
            c5155q4.m8506Y(1906080667);
            if (!set4.contains(EnumC2795B.f9861r)) {
                C12201f c12201f = C12201f.f51503a;
                if (C12201f.m19383c(i13)) {
                    z10 = true;
                    z11 = false;
                    str6 = null;
                    AbstractC3902j.m7092d(0, 1, c5155q4, null);
                    c5155q4.m8536q(z11);
                    c5155q4.m8536q(z10);
                    c5155q4.m8506Y(-1172004535);
                    if (enumC12436d3 != null && str != null && !c3679c.m6847i()) {
                        C11428g m8117w = AbstractC4881d.m8117w();
                        String m8444o = AbstractC5147m.m8444o("Delete ", str18, " from ", enumC12436d3.f52431m);
                        c5155q4.m8506Y(-1633490746);
                        m8520g = c5155q4.m8520g(interfaceC5122Z12) | c5155q4.m8520g(interfaceC5122Z11);
                        m8497O = c5155q4.m8497O();
                        if (!m8520g || m8497O == obj4) {
                            m8497O = new C6022z(interfaceC5122Z12, interfaceC5122Z11, i31);
                            c5155q4.m8525i0(m8497O);
                        }
                        c5155q4.m8536q(false);
                        AbstractC3902j.m7091c(m8117w, m8444o, (InterfaceC5040a) m8497O, AbstractC6075a.m10197h(c6076b.mo590a(c7735n3, C7723b.f31607u), f9), null, c5155q, 0, 16);
                        c5155q4 = c5155q;
                    }
                    c5155q4.m8536q(false);
                    c5155q4.m8536q(true);
                    c5155q4.m8506Y(1987295758);
                    enumC2795B = EnumC2795B.f9865v;
                    if (set4.contains(enumC2795B)) {
                        interfaceC7738q5 = c7735n3;
                        f8 = f9;
                        str7 = str6;
                        enumC2795B2 = enumC2795B;
                        c5115v0 = c5115v02;
                        set2 = set4;
                        str8 = str5;
                        AbstractC4237E3.m7395b(c5949o02.f23536b, AbstractC6075a.m10201l(interfaceC7738q5, 0.0f, f8, 0.0f, 0.0f, 13), 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q4.m8530l(AbstractC4277M3.f16205a)).f16152m, c5155q, 196656, 3120, 55260);
                        c5155q4 = c5155q;
                    } else {
                        enumC2795B2 = enumC2795B;
                        str7 = str6;
                        interfaceC7738q5 = c7735n3;
                        f8 = f9;
                        set2 = set4;
                        c5115v0 = c5115v02;
                        str8 = str5;
                    }
                    c5155q4.m8536q(false);
                    c5155q4.m8506Y(1987307572);
                    set3 = set2;
                    if (!set3.contains(EnumC2795B.f9866w)) {
                        String str20 = str8;
                        String m2306R02 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str != null ? m9808O(str) : str7, str20 != null ? AbstractC7056w.m12389G0(str20, '_', ' ') : str7}), "  ·  ", null, null, 0, null, null, 62);
                        C3617M c3617m = ((C4272L3) c5155q4.m8530l(AbstractC4277M3.f16205a)).f16154o;
                        long j8 = ((C4370i0) c5155q4.m8530l(c5115v0)).f16786s;
                        if (set3.contains(enumC2795B2)) {
                            interfaceC7738q5 = AbstractC6075a.m10201l(interfaceC7738q5, 0.0f, f8, 0.0f, 0.0f, 13);
                        }
                        AbstractC4237E3.m7395b(m2306R02, interfaceC7738q5, j8, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q, 0, 3120, 55288);
                        c5155q4 = c5155q;
                    }
                    c5155q4.m8536q(false);
                    c5155q4.m8536q(true);
                    interfaceC7738q2 = interfaceC7738q4;
                }
            }
            z10 = true;
            z11 = false;
            str6 = null;
            c5155q4.m8536q(z11);
            c5155q4.m8536q(z10);
            c5155q4.m8506Y(-1172004535);
            if (enumC12436d3 != null) {
                C11428g m8117w2 = AbstractC4881d.m8117w();
                String m8444o2 = AbstractC5147m.m8444o("Delete ", str18, " from ", enumC12436d3.f52431m);
                c5155q4.m8506Y(-1633490746);
                m8520g = c5155q4.m8520g(interfaceC5122Z12) | c5155q4.m8520g(interfaceC5122Z11);
                m8497O = c5155q4.m8497O();
                if (!m8520g) {
                }
                m8497O = new C6022z(interfaceC5122Z12, interfaceC5122Z11, i31);
                c5155q4.m8525i0(m8497O);
                c5155q4.m8536q(false);
                AbstractC3902j.m7091c(m8117w2, m8444o2, (InterfaceC5040a) m8497O, AbstractC6075a.m10197h(c6076b.mo590a(c7735n3, C7723b.f31607u), f9), null, c5155q, 0, 16);
                c5155q4 = c5155q;
            }
            c5155q4.m8536q(false);
            c5155q4.m8536q(true);
            c5155q4.m8506Y(1987295758);
            enumC2795B = EnumC2795B.f9865v;
            if (set4.contains(enumC2795B)) {
            }
            c5155q4.m8536q(false);
            c5155q4.m8506Y(1987307572);
            set3 = set2;
            if (!set3.contains(EnumC2795B.f9866w)) {
            }
            c5155q4.m8536q(false);
            c5155q4.m8536q(true);
            interfaceC7738q2 = interfaceC7738q4;
        }
        C5154p0 m8541v2 = c5155q4.m8541v();
        if (m8541v2 != null) {
            final int i33 = 0;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: a5.c0
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj42, Object obj5) {
                    switch (i33) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            InterfaceC7738q interfaceC7738q82 = interfaceC7738q2;
                            AbstractC5927D0.m9794A(c5949o0, interfaceC5042c, interfaceC5040a, interfaceC7738q82, (C5155q) obj42, m8587h0, i9);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                            InterfaceC7738q interfaceC7738q9 = interfaceC7738q2;
                            AbstractC5927D0.m9794A(c5949o0, interfaceC5042c, interfaceC5040a, interfaceC7738q9, (C5155q) obj42, m8587h02, i9);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: B */
    public static final void m9795B(int i8, int i9, C5155q c5155q) {
        C5155q c5155q2;
        c5155q.m8509a0(1682915476);
        int i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9;
        if ((i10 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            c5155q2 = c5155q;
            AbstractC10108l.m16106I(AbstractC4759u.m7873Q(i8, i10 & 14, c5155q), null, AbstractC10102f.m16047N(AbstractC6079e.m10221l(C7735n.f31624m, 40), AbstractC1523g.m3266b(10)), null, null, 0.0f, null, c5155q2, 48, 120);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5965X(i8, i9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0086  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9796C(String str, String str2, InterfaceC5040a interfaceC5040a, C6928a c6928a, boolean z8, C5155q c5155q, int i8, int i9) {
        int i10;
        boolean z9;
        boolean z10;
        C5154p0 m8541v;
        c5155q.m8509a0(1561090683);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
        }
        int i11 = i9 & 16;
        if (i11 != 0) {
            i10 |= 24576;
        } else if ((i8 & 24576) == 0) {
            z9 = z8;
            i10 |= c5155q.m8522h(z9) ? 16384 : 8192;
            if ((i10 & 9363) == 9362 || !c5155q.m8487E()) {
                boolean z11 = i11 == 0 ? false : z9;
                C1522f m3266b = AbstractC1523g.m3266b(12);
                C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                c5155q.m8506Y(1264569049);
                long m17061c = !z11 ? C10548x.m17061c(0.1f, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16784q) : C10548x.f44720h;
                c5155q.m8536q(false);
                long m6859a = m6858c.m6859a(m17061c);
                C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                AbstractC4358f3.m7463b(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), m6858c, m3266b, 0.0f, c5155q, 6, 4), false, m3266b, m6859a, m6858c.m6864f(((C4370i0) c5155q.m8530l(c5115v0)).f16784q), 0.0f, AbstractC10108l.m16105H(1, C10548x.m17061c(!z11 ? 0.9f : 0.6f, ((C4370i0) c5155q.m8530l(c5115v0)).f16745A)), null, AbstractC6929b.m12224b(-1785290810, new C3850Y0(c6928a, m6858c, str, str2), c5155q), c5155q, (i10 >> 6) & 14, 708);
                z10 = z11;
            } else {
                c5155q.m8500S();
                z10 = z9;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C6362M(str, str2, interfaceC5040a, c6928a, z10, i8, i9, 2);
                return;
            }
            return;
        }
        z9 = z8;
        if ((i10 & 9363) == 9362) {
        }
        if (i11 == 0) {
        }
        C1522f m3266b2 = AbstractC1523g.m3266b(12);
        C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
        c5155q.m8506Y(1264569049);
        if (!z11) {
        }
        c5155q.m8536q(false);
        long m6859a2 = m6858c2.m6859a(m17061c);
        C5115V0 c5115v02 = AbstractC4380k0.f16860a;
        AbstractC4358f3.m7463b(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), m6858c2, m3266b2, 0.0f, c5155q, 6, 4), false, m3266b2, m6859a2, m6858c2.m6864f(((C4370i0) c5155q.m8530l(c5115v02)).f16784q), 0.0f, AbstractC10108l.m16105H(1, C10548x.m17061c(!z11 ? 0.9f : 0.6f, ((C4370i0) c5155q.m8530l(c5115v02)).f16745A)), null, AbstractC6929b.m12224b(-1785290810, new C3850Y0(c6928a, m6858c2, str, str2), c5155q), c5155q, (i10 >> 6) & 14, 708);
        z10 = z11;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: D */
    public static final void m9797D(final List list, final List list2, final Map map, final InterfaceC5042c interfaceC5042c, final String str, final InterfaceC5042c interfaceC5042c2, final String str2, final InterfaceC5042c interfaceC5042c3, final EnumC6010t enumC6010t, final InterfaceC5042c interfaceC5042c4, final String str3, final InterfaceC5042c interfaceC5042c5, final int i8, final C6062z c6062z, final C10257p c10257p, C7735n c7735n, C5155q c5155q, final int i9) {
        final C7735n c7735n2;
        c5155q.m8509a0(1504491804);
        int i10 = i9 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8524i(list2) ? 32 : 16) | (c5155q.m8524i(map) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024) | (c5155q.m8520g(str) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5042c2) ? 131072 : 65536) | (c5155q.m8520g(str2) ? 1048576 : 524288) | (c5155q.m8524i(interfaceC5042c3) ? 8388608 : 4194304) | (c5155q.m8516e(enumC6010t.ordinal()) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5042c4) ? 536870912 : 268435456);
        int i11 = 24576 | (c5155q.m8520g(str3) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c5) ? 32 : 16) | (c5155q.m8516e(i8) ? 256 : 128) | (c5155q.m8524i(c6062z) ? 2048 : 1024) | 196608;
        if ((i10 & 306783379) == 306783378 && (74899 & i11) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            float m6840b = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6840b();
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31611y, c5155q, 6);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            m9817g(list, list2, map, interfaceC5042c, c6062z, AbstractC6093a.m10257b(c7735n3, c10257p), AbstractC6075a.m10190a(2, m6840b), c5155q, (i10 & 8190) | ((i11 << 3) & 57344), 0);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(c7735n3, m6840b, 0.0f, 2);
            c5155q.m8506Y(5004770);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = new C3844W2(c10257p, 5);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC3780G1.m6991G(AbstractC6093a.m10256a(m10199j, (InterfaceC5042c) m8497O), AbstractC6929b.m12224b(-1069039983, new C3830T0(interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, str3, interfaceC5042c5, str, str2, enumC6010t), c5155q), c5155q, 48, 0);
            AbstractC4237E3.m7395b(AbstractC0203L.m514o(new StringBuilder(), i8, " anime · Hold Select on a title to move it on your anime list"), AbstractC6075a.m10199j(c7735n3, m6840b, 0.0f, 2), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, 0, 0, 65528);
            c5155q.m8536q(true);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(list, list2, map, interfaceC5042c, str, interfaceC5042c2, str2, interfaceC5042c3, enumC6010t, interfaceC5042c4, str3, interfaceC5042c5, i8, c6062z, c10257p, c7735n2, i9) { // from class: a5.Z

                /* renamed from: A */
                public final /* synthetic */ C10257p f23655A;

                /* renamed from: B */
                public final /* synthetic */ C7735n f23656B;

                /* renamed from: m */
                public final /* synthetic */ List f23657m;

                /* renamed from: n */
                public final /* synthetic */ List f23658n;

                /* renamed from: o */
                public final /* synthetic */ Map f23659o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f23660p;

                /* renamed from: q */
                public final /* synthetic */ String f23661q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5042c f23662r;

                /* renamed from: s */
                public final /* synthetic */ String f23663s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5042c f23664t;

                /* renamed from: u */
                public final /* synthetic */ EnumC6010t f23665u;

                /* renamed from: v */
                public final /* synthetic */ InterfaceC5042c f23666v;

                /* renamed from: w */
                public final /* synthetic */ String f23667w;

                /* renamed from: x */
                public final /* synthetic */ InterfaceC5042c f23668x;

                /* renamed from: y */
                public final /* synthetic */ int f23669y;

                /* renamed from: z */
                public final /* synthetic */ C6062z f23670z;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    List list3 = this.f23657m;
                    List list4 = this.f23658n;
                    EnumC6010t enumC6010t2 = this.f23665u;
                    C6062z c6062z2 = this.f23670z;
                    C10257p c10257p2 = this.f23655A;
                    C7735n c7735n4 = this.f23656B;
                    AbstractC5927D0.m9797D(list3, list4, this.f23659o, this.f23660p, this.f23661q, this.f23662r, this.f23663s, this.f23664t, enumC6010t2, this.f23666v, this.f23667w, this.f23668x, this.f23669y, c6062z2, c10257p2, c7735n4, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* renamed from: E */
    public static final void m9798E(String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, String str3, String str4, InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        ?? r9;
        C5155q c5155q2;
        InterfaceC7738q m16142u0;
        InterfaceC5122Z interfaceC5122Z2;
        EnumC2795B enumC2795B;
        long j8;
        C5155q c5155q3;
        Set set;
        C7735n c7735n;
        boolean z8;
        int i9;
        int i10;
        int i11;
        C5155q c5155q4;
        C5155q c5155q5;
        C5155q c5155q6 = c5155q;
        c5155q6.m8509a0(-1685784139);
        int i12 = i8 | (c5155q6.m8520g(str) ? 4 : 2) | (c5155q6.m8520g(str2) ? 32 : 16) | (c5155q6.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q6.m8520g(str3) ? 16384 : 8192);
        if ((i8 & 196608) == 0) {
            i12 |= c5155q6.m8520g(str4) ? 131072 : 65536;
        }
        int i13 = i12 | (c5155q6.m8520g(interfaceC7738q) ? 1048576 : 524288);
        if ((i13 & 4793491) == 4793490 && c5155q6.m8487E()) {
            c5155q6.m8500S();
            c5155q5 = c5155q6;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            c5155q6.m8506Y(1849434622);
            Object m8497O = c5155q6.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q6.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O;
            c5155q6.m8536q(false);
            boolean m6843e = ((C3679c) c5155q6.m8530l(AbstractC3682f.f13371a)).m6843e();
            c5155q6.m8506Y(-835872178);
            float f8 = 1.0f;
            if (m6843e) {
                interfaceC5122Z = interfaceC5122Z3;
                r9 = 0;
                c5155q2 = c5155q6;
            } else {
                interfaceC5122Z = interfaceC5122Z3;
                r9 = 0;
                c5155q2 = c5155q;
                f8 = ((Number) AbstractC11371g.m18591b(((Boolean) interfaceC5122Z3.getValue()).booleanValue() ? 1.045f : 1.0f, null, "tv-poster-card-scale", c5155q, 3072, 22).getValue()).floatValue();
            }
            c5155q2.m8536q(r9);
            Set m6319Z = AbstractC3487a.m6319Z(c5155q2);
            C1522f c1522f = AbstractC3662C.f13289a;
            if (m6843e) {
                m16142u0 = c7735n2;
            } else {
                m16142u0 = AbstractC10108l.m16142u0(new ZIndexElement(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.0f : 0.0f), f8);
            }
            InterfaceC7738q mo483j = interfaceC7738q.mo483j(m16142u0);
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                interfaceC5122Z2 = interfaceC5122Z;
                m8497O2 = new C4785j(22, interfaceC5122Z2);
                c5155q2.m8525i0(m8497O2);
            } else {
                interfaceC5122Z2 = interfaceC5122Z;
            }
            c5155q2.m8536q(r9);
            InterfaceC7738q m10258c = AbstractC6093a.m10258c(mo483j, (InterfaceC5042c) m8497O2);
            int i14 = i13 >> 3;
            InterfaceC5122Z interfaceC5122Z4 = interfaceC5122Z2;
            InterfaceC7738q m6855a = AbstractC3689m.m6855a(m10258c, interfaceC5040a, interfaceC5040a2, false, c5155q2, i14 & 1008, 4);
            c5155q2.m8506Y(1849434622);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = AbstractC10303E.m16463q(c5155q2);
            }
            c5155q2.m8536q(r9);
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6065a.m10180f(m6855a, (C0013n) m8497O3, str3, str4, interfaceC5040a2, interfaceC5040a, 148), 0.0f, 0.0f, 0.0f, 12, 7);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, r9);
            int i15 = c5155q2.f20740P;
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            InterfaceC7738q m6848a = AbstractC3682f.m6848a(AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n2, 1.0f), 0.6666667f), ((Boolean) interfaceC5122Z4.getValue()).booleanValue(), c1522f, 0.0f, c5155q2, 6, 4);
            C5155q c5155q7 = c5155q2;
            long j9 = C10548x.f44717e;
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(m6848a, c1522f), ((C4370i0) c5155q7.m8530l(AbstractC4380k0.f16860a)).f16785r, AbstractC10513V.f44630a), 1, C10548x.m17061c(0.08f, j9), c1522f);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i16 = c5155q7.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q7.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q7, m16044K);
            c5155q7.m8513c0();
            if (c5155q7.f20739O) {
                c5155q7.m8532m(c1388j);
            } else {
                c5155q7.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q7, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q7, m8533n2);
            if (c5155q7.f20739O || !AbstractC5444k.m9023c(c5155q7.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q7, i16, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q7, m13360c2);
            c6928a.mo360e(C6076b.f24403a, c5155q7, 54);
            c5155q7.m8536q(true);
            c5155q7.m8506Y(-1867016648);
            EnumC2795B enumC2795B2 = EnumC2795B.f9865v;
            if (m6319Z.contains(enumC2795B2)) {
                enumC2795B = enumC2795B2;
                j8 = j9;
                c5155q3 = c5155q7;
                set = m6319Z;
                c7735n = c7735n2;
                z8 = false;
                i9 = 8;
                i10 = 2;
                i11 = 12;
            } else {
                c7735n = c7735n2;
                j8 = j9;
                i10 = 2;
                enumC2795B = enumC2795B2;
                set = m6319Z;
                z8 = false;
                i9 = 8;
                i11 = 12;
                AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 0.0f, 8, 0.0f, 0.0f, 13), j8, AbstractC3488b.m6368I(15), C4871t.f19474u, null, 0L, null, AbstractC3488b.m6368I(18), 2, false, 2, 2, null, null, c5155q, (i13 & 14) | 200112, 27702, 103376);
                c5155q3 = c5155q;
            }
            c5155q3.m8536q(z8);
            c5155q3.m8506Y(-1867002660);
            if (set.contains(EnumC2795B.f9866w) || AbstractC7049p.m12354c1(str2)) {
                c5155q4 = c5155q3;
            } else {
                int i17 = (i14 & 14) | 3456;
                C5155q c5155q8 = c5155q3;
                z8 = false;
                AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n, 0.0f, !set.contains(enumC2795B) ? i10 : i9, 0.0f, 0.0f, 13), C10548x.m17061c(0.52f, j8), AbstractC3488b.m6368I(i11), null, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q8, i17, 3120, 120816);
                c5155q4 = c5155q8;
            }
            c5155q4.m8536q(z8);
            c5155q4.m8536q(true);
            c5155q5 = c5155q4;
        }
        C5154p0 m8541v = c5155q5.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4064D(str, str2, interfaceC5040a, interfaceC5040a2, str3, str4, interfaceC7738q, c6928a, i8);
        }
    }

    /* renamed from: F */
    public static final void m9799F(final double d8, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        c5155q.m8509a0(811818054);
        int i9 = (c5155q.m8512c(d8) ? 4 : 2) | i8 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String format = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d8)}, 1));
            AbstractC3902j.m7096h(format, "Your score ".concat(format), interfaceC7738q, c5155q, (i9 << 3) & 896);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(d8, interfaceC7738q, i8) { // from class: a5.g0

                /* renamed from: m */
                public final /* synthetic */ double f23747m;

                /* renamed from: n */
                public final /* synthetic */ InterfaceC7738q f23748n;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    AbstractC5927D0.m9799F(this.f23747m, this.f23748n, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [a5.O0] */
    /* renamed from: G */
    public static final ArrayList m9800G(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaListEntry mediaListEntry = (MediaListEntry) it.next();
            Media media = mediaListEntry.getMedia();
            if (media != null) {
                int id = media.getId();
                String preferred = media.getTitle().getPreferred();
                String best = media.getCoverImage().getBest();
                String format = media.getFormat();
                String status = media.getStatus();
                String status2 = mediaListEntry.getStatus();
                double score = mediaListEntry.getScore();
                Double valueOf = score > 0.0d ? Double.valueOf(score) : null;
                Integer averageScore = media.getAverageScore();
                Integer valueOf2 = Integer.valueOf(mediaListEntry.getProgress());
                Integer episodes = media.getEpisodes();
                long updatedAt = mediaListEntry.getUpdatedAt();
                NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
                Integer episode = nextAiringEpisode != null ? nextAiringEpisode.getEpisode() : null;
                NextAiringEpisode nextAiringEpisode2 = media.getNextAiringEpisode();
                r4 = new C5949O0(id, preferred, best, format, status, status2, valueOf, averageScore, valueOf2, episodes, updatedAt, episode, nextAiringEpisode2 != null ? nextAiringEpisode2.getAiringAt() : null);
            }
            if (r4 != null) {
                arrayList.add(r4);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (hashSet.add(Integer.valueOf(((C5949O0) obj).f23535a))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ac  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList m9801H(C5990j c5990j, List list, List list2) {
        String str;
        String str2;
        String str3;
        Double d8;
        Integer num;
        int i8;
        int i9;
        long j8;
        NextAiringEpisode nextAiringEpisode;
        NextAiringEpisode nextAiringEpisode2;
        CoverImage coverImage;
        MediaTitle title;
        AbstractC5444k.m9028h(list, "local");
        AbstractC5444k.m9028h(list2, "history");
        List list3 = c5990j != null ? c5990j.f23763d : null;
        if (list3 == null) {
            list3 = C1157z.f3959m;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            Media media = ((MediaListEntry) obj).getMedia();
            if (hashSet.add(media != null ? Integer.valueOf(media.getId()) : null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            MediaListEntry mediaListEntry = (MediaListEntry) obj2;
            Media media2 = mediaListEntry.getMedia();
            C0911j c0911j = media2 != null ? new C0911j(Integer.valueOf(media2.getId()), mediaListEntry) : null;
            if (c0911j != null) {
                arrayList2.add(c0911j);
            }
        }
        Map m2232k0 = AbstractC1125G.m2232k0(arrayList2);
        List list4 = list2;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list4, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj3 : list4) {
            linkedHashMap.put(Integer.valueOf(((C0799B) obj3).f2861a), obj3);
        }
        C1326d m7859A = AbstractC4759u.m7859A();
        List list5 = list;
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : list5) {
            if (hashSet2.add(Integer.valueOf(((C0854p0) obj4).f3045a))) {
                arrayList3.add(obj4);
            }
        }
        int i11 = 0;
        for (int size2 = arrayList3.size(); i11 < size2; size2 = i9) {
            Object obj5 = arrayList3.get(i11);
            i11++;
            C0854p0 c0854p0 = (C0854p0) obj5;
            MediaListEntry mediaListEntry2 = (MediaListEntry) m2232k0.get(Integer.valueOf(c0854p0.f3045a));
            Media media3 = mediaListEntry2 != null ? mediaListEntry2.getMedia() : null;
            if (media3 == null || (title = media3.getTitle()) == null || (str = title.getPreferred()) == null) {
                str = c0854p0.f3046b;
            }
            String str4 = str;
            if (media3 == null || (coverImage = media3.getCoverImage()) == null || (str2 = coverImage.getBest()) == null) {
                str2 = c0854p0.f3047c;
            }
            String str5 = str2;
            if (media3 == null || (str3 = media3.getFormat()) == null) {
                str3 = c0854p0.f3048d;
            }
            String str6 = str3;
            String status = media3 != null ? media3.getStatus() : null;
            String status2 = mediaListEntry2 != null ? mediaListEntry2.getStatus() : null;
            if (mediaListEntry2 != null) {
                double score = mediaListEntry2.getScore();
                Double valueOf = Double.valueOf(score);
                if (score > 0.0d) {
                    d8 = valueOf;
                    if (media3 != null || (r10 = media3.getAverageScore()) == null) {
                        Integer num2 = c0854p0.f3049e;
                    }
                    Integer num3 = num2;
                    if (mediaListEntry2 == null) {
                        i8 = mediaListEntry2.getProgress();
                    } else {
                        C0799B c0799b = (C0799B) linkedHashMap.get(Integer.valueOf(c0854p0.f3045a));
                        if (c0799b != null) {
                            i8 = (int) c0799b.f2864d;
                        } else {
                            num = null;
                            Integer episodes = media3 != null ? media3.getEpisodes() : null;
                            if (mediaListEntry2 != null) {
                                long updatedAt = mediaListEntry2.getUpdatedAt();
                                Long valueOf2 = Long.valueOf(updatedAt);
                                if (updatedAt <= 0) {
                                    valueOf2 = null;
                                }
                                if (valueOf2 != null) {
                                    j8 = valueOf2.longValue();
                                    i9 = size2;
                                    m7859A.add(new C5949O0(c0854p0.f3045a, str4, str5, str6, status, status2, d8, num3, num, episodes, j8, (media3 != null || (nextAiringEpisode2 = media3.getNextAiringEpisode()) == null) ? null : nextAiringEpisode2.getEpisode(), (media3 != null || (nextAiringEpisode = media3.getNextAiringEpisode()) == null) ? null : nextAiringEpisode.getAiringAt()));
                                }
                            }
                            i9 = size2;
                            j8 = c0854p0.f3050f / 1000;
                            m7859A.add(new C5949O0(c0854p0.f3045a, str4, str5, str6, status, status2, d8, num3, num, episodes, j8, (media3 != null || (nextAiringEpisode2 = media3.getNextAiringEpisode()) == null) ? null : nextAiringEpisode2.getEpisode(), (media3 != null || (nextAiringEpisode = media3.getNextAiringEpisode()) == null) ? null : nextAiringEpisode.getAiringAt()));
                        }
                    }
                    num = Integer.valueOf(i8);
                    if (media3 != null) {
                    }
                    if (mediaListEntry2 != null) {
                    }
                    i9 = size2;
                    j8 = c0854p0.f3050f / 1000;
                    m7859A.add(new C5949O0(c0854p0.f3045a, str4, str5, str6, status, status2, d8, num3, num, episodes, j8, (media3 != null || (nextAiringEpisode2 = media3.getNextAiringEpisode()) == null) ? null : nextAiringEpisode2.getEpisode(), (media3 != null || (nextAiringEpisode = media3.getNextAiringEpisode()) == null) ? null : nextAiringEpisode.getAiringAt()));
                }
            }
            d8 = null;
            if (media3 != null) {
            }
            Integer num22 = c0854p0.f3049e;
            Integer num32 = num22;
            if (mediaListEntry2 == null) {
            }
            num = Integer.valueOf(i8);
            if (media3 != null) {
            }
            if (mediaListEntry2 != null) {
            }
            i9 = size2;
            j8 = c0854p0.f3050f / 1000;
            m7859A.add(new C5949O0(c0854p0.f3045a, str4, str5, str6, status, status2, d8, num32, num, episodes, j8, (media3 != null || (nextAiringEpisode2 = media3.getNextAiringEpisode()) == null) ? null : nextAiringEpisode2.getEpisode(), (media3 != null || (nextAiringEpisode = media3.getNextAiringEpisode()) == null) ? null : nextAiringEpisode.getAiringAt()));
        }
        int size3 = arrayList.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj6 = arrayList.get(i12);
            i12++;
            MediaListEntry mediaListEntry3 = (MediaListEntry) obj6;
            Media media4 = mediaListEntry3.getMedia();
            if (media4 != null) {
                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                    Iterator it = list5.iterator();
                    while (it.hasNext()) {
                        if (((C0854p0) it.next()).f3045a == media4.getId()) {
                            break;
                        }
                    }
                }
                int id = media4.getId();
                String preferred = media4.getTitle().getPreferred();
                String best = media4.getCoverImage().getBest();
                String format = media4.getFormat();
                String status3 = media4.getStatus();
                String status4 = mediaListEntry3.getStatus();
                double score2 = mediaListEntry3.getScore();
                Double valueOf3 = score2 > 0.0d ? Double.valueOf(score2) : null;
                Integer averageScore = media4.getAverageScore();
                Integer valueOf4 = Integer.valueOf(mediaListEntry3.getProgress());
                Integer episodes2 = media4.getEpisodes();
                long updatedAt2 = mediaListEntry3.getUpdatedAt();
                NextAiringEpisode nextAiringEpisode3 = media4.getNextAiringEpisode();
                Integer episode = nextAiringEpisode3 != null ? nextAiringEpisode3.getEpisode() : null;
                NextAiringEpisode nextAiringEpisode4 = media4.getNextAiringEpisode();
                m7859A.add(new C5949O0(id, preferred, best, format, status3, status4, valueOf3, averageScore, valueOf4, episodes2, updatedAt2, episode, nextAiringEpisode4 != null ? nextAiringEpisode4.getAiringAt() : null));
            }
        }
        C1326d m7898t = AbstractC4759u.m7898t(m7859A);
        HashSet hashSet3 = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        ListIterator listIterator = m7898t.listIterator(0);
        while (true) {
            C1325c c1325c = (C1325c) listIterator;
            if (!c1325c.hasNext()) {
                return arrayList4;
            }
            Object next = c1325c.next();
            if (hashSet3.add(Integer.valueOf(((C5949O0) next).f23535a))) {
                arrayList4.add(next);
            }
        }
    }

    /* renamed from: I */
    public static final ArrayList m9802I(C5990j c5990j, List list) {
        AbstractC5444k.m9028h(list, "marked");
        List list2 = c5990j != null ? c5990j.f23765f : null;
        if (list2 == null) {
            list2 = C1157z.f3959m;
        }
        ArrayList m9800G = m9800G(list2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = m9800G.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m9800G.get(i9);
            i9++;
            linkedHashSet.add(Integer.valueOf(((C5949O0) obj).f23535a));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (hashSet.add(Integer.valueOf(((C0844k0) obj2).f3009a))) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = arrayList.get(i10);
            i10++;
            if (!linkedHashSet.contains(Integer.valueOf(((C0844k0) obj3).f3009a))) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size3 = arrayList2.size();
        while (i8 < size3) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            C0844k0 c0844k0 = (C0844k0) obj4;
            int i11 = c0844k0.f3009a;
            long j8 = c0844k0.f3015g / 1000;
            String str = c0844k0.f3010b;
            String str2 = c0844k0.f3011c;
            String str3 = c0844k0.f3012d;
            Integer num = c0844k0.f3013e;
            Integer num2 = c0844k0.f3014f;
            arrayList3.add(new C5949O0(i11, str, str2, str3, null, "COMPLETED", null, num, num2, num2, j8, null, null));
        }
        return AbstractC1147p.m2317c1(m9800G, arrayList3);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01de  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList m9803J(C0827c c0827c, C5990j c5990j, List list) {
        String str;
        String str2;
        String str3;
        Double d8;
        Integer num;
        int i8;
        NextAiringEpisode nextAiringEpisode;
        NextAiringEpisode nextAiringEpisode2;
        CoverImage coverImage;
        MediaTitle title;
        int i9 = 0;
        int i10 = 1;
        AbstractC5444k.m9028h(list, "history");
        ArrayList m2355r0 = AbstractC1149r.m2355r0(AbstractC1145n.m2276j0(new List[]{c5990j != null ? c5990j.f23761b : null, c5990j != null ? c5990j.f23762c : null, c5990j != null ? c5990j.f23763d : null, c5990j != null ? c5990j.f23764e : null, c5990j != null ? c5990j.f23765f : null, c5990j != null ? c5990j.f23766g : null}));
        ArrayList arrayList = new ArrayList();
        int size = m2355r0.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = m2355r0.get(i11);
            i11++;
            if (((MediaListEntry) obj).getMedia() != null) {
                arrayList.add(obj);
            }
        }
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        int size2 = arrayList.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList.get(i12);
            i12++;
            Media media = ((MediaListEntry) obj2).getMedia();
            AbstractC5444k.m9025e(media);
            linkedHashMap.put(Integer.valueOf(media.getId()), obj2);
        }
        List list2 = list;
        int m2224c02 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c02 >= 16 ? m2224c02 : 16);
        for (Object obj3 : list2) {
            linkedHashMap2.put(Integer.valueOf(((C0799B) obj3).f2861a), obj3);
        }
        List list3 = c0827c.f2972b;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : list3) {
            if (hashSet.add(Integer.valueOf(((C0854p0) obj4).f3045a))) {
                arrayList2.add(obj4);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size3 = arrayList2.size();
        while (i9 < size3) {
            Object obj5 = arrayList2.get(i9);
            i9 += i10;
            C0854p0 c0854p0 = (C0854p0) obj5;
            MediaListEntry mediaListEntry = (MediaListEntry) linkedHashMap.get(Integer.valueOf(c0854p0.f3045a));
            Media media2 = mediaListEntry != null ? mediaListEntry.getMedia() : null;
            if (media2 == null || (title = media2.getTitle()) == null || (str = title.getPreferred()) == null) {
                str = c0854p0.f3046b;
            }
            String str4 = str;
            if (media2 == null || (coverImage = media2.getCoverImage()) == null || (str2 = coverImage.getBest()) == null) {
                str2 = c0854p0.f3047c;
            }
            String str5 = str2;
            if (media2 == null || (str3 = media2.getFormat()) == null) {
                str3 = c0854p0.f3048d;
            }
            String str6 = str3;
            String status = media2 != null ? media2.getStatus() : null;
            String status2 = mediaListEntry != null ? mediaListEntry.getStatus() : null;
            if (mediaListEntry != null) {
                double score = mediaListEntry.getScore();
                Double valueOf = Double.valueOf(score);
                if (score > 0.0d) {
                    d8 = valueOf;
                    if (media2 != null || (r11 = media2.getAverageScore()) == null) {
                        Integer num2 = c0854p0.f3049e;
                    }
                    Integer num3 = num2;
                    if (mediaListEntry == null) {
                        i8 = mediaListEntry.getProgress();
                    } else {
                        C0799B c0799b = (C0799B) linkedHashMap2.get(Integer.valueOf(c0854p0.f3045a));
                        if (c0799b != null) {
                            i8 = (int) c0799b.f2864d;
                        } else {
                            num = null;
                            arrayList3.add(new C5949O0(c0854p0.f3045a, str4, str5, str6, status, status2, d8, num3, num, media2 != null ? media2.getEpisodes() : null, c0854p0.f3050f / 1000, (media2 != null || (nextAiringEpisode2 = media2.getNextAiringEpisode()) == null) ? null : nextAiringEpisode2.getEpisode(), (media2 != null || (nextAiringEpisode = media2.getNextAiringEpisode()) == null) ? null : nextAiringEpisode.getAiringAt()));
                            i10 = 1;
                        }
                    }
                    num = Integer.valueOf(i8);
                    arrayList3.add(new C5949O0(c0854p0.f3045a, str4, str5, str6, status, status2, d8, num3, num, media2 != null ? media2.getEpisodes() : null, c0854p0.f3050f / 1000, (media2 != null || (nextAiringEpisode2 = media2.getNextAiringEpisode()) == null) ? null : nextAiringEpisode2.getEpisode(), (media2 != null || (nextAiringEpisode = media2.getNextAiringEpisode()) == null) ? null : nextAiringEpisode.getAiringAt()));
                    i10 = 1;
                }
            }
            d8 = null;
            if (media2 != null) {
            }
            Integer num22 = c0854p0.f3049e;
            Integer num32 = num22;
            if (mediaListEntry == null) {
            }
            num = Integer.valueOf(i8);
            arrayList3.add(new C5949O0(c0854p0.f3045a, str4, str5, str6, status, status2, d8, num32, num, media2 != null ? media2.getEpisodes() : null, c0854p0.f3050f / 1000, (media2 != null || (nextAiringEpisode2 = media2.getNextAiringEpisode()) == null) ? null : nextAiringEpisode2.getEpisode(), (media2 != null || (nextAiringEpisode = media2.getNextAiringEpisode()) == null) ? null : nextAiringEpisode.getAiringAt()));
            i10 = 1;
        }
        return arrayList3;
    }

    /* renamed from: K */
    public static final String m9804K(Long l8) {
        Object m7903z;
        if (l8 == null || l8.longValue() <= 0) {
            return null;
        }
        try {
            m7903z = "Joined " + Instant.ofEpochSecond(l8.longValue()).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("MMM yyyy"));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (String) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: L */
    public static final List m9805L(List list, String str, String str2, String str3, EnumC6010t enumC6010t) {
        AbstractC5444k.m9028h(list, "source");
        AbstractC5444k.m9028h(str3, "titleFilter");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C5949O0 c5949o0 = (C5949O0) obj;
            if (str == null || AbstractC5444k.m9023c(c5949o0.f23538d, str)) {
                if (str2 == null || AbstractC5444k.m9023c(c5949o0.f23539e, str2)) {
                    if (AbstractC7049p.m12354c1(str3) || AbstractC7049p.m12340O0(c5949o0.f23536b, str3, true)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        int ordinal = enumC6010t.ordinal();
        if (ordinal == 0) {
            return AbstractC1147p.m2324j1(arrayList, new C5984g(4));
        }
        if (ordinal == 1) {
            return AbstractC1147p.m2324j1(arrayList, new C5984g(3));
        }
        if (ordinal == 2) {
            return AbstractC1147p.m2324j1(arrayList, new C5984g(5));
        }
        if (ordinal == 3) {
            return AbstractC1147p.m2324j1(arrayList, new C5984g(6));
        }
        if (ordinal == 4) {
            return arrayList;
        }
        throw new C0907f();
    }

    /* renamed from: M */
    public static final void m9806M(InterfaceC0425y interfaceC0425y, String str, String str2, List list, String str3, String str4, boolean z8, InterfaceC5040a interfaceC5040a, int i8, float f8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a2, C1471x c1471x) {
        AbstractC0203L.m501b(interfaceC0425y, AbstractC5147m.m8427F("lib_title_", str), new C6928a(new C4772H(str2, str3, z8, interfaceC5040a, c1471x), true, 220798476), 2);
        if (list.isEmpty()) {
            AbstractC0203L.m501b(interfaceC0425y, AbstractC5147m.m8427F("lib_empty_", str), new C6928a(new C3968w0(str4, 9), true, -1614231343), 2);
        } else {
            if (!z8) {
                AbstractC0203L.m501b(interfaceC0425y, AbstractC5147m.m8427F("lib_carousel_", str), new C6928a(new C4079I(list, interfaceC5042c, interfaceC5040a2), true, -2125081263), 2);
                return;
            }
            ArrayList m2293E0 = AbstractC1147p.m2293E0(list, i8);
            interfaceC0425y.mo988c(m2293E0.size(), new C5000n1(new C3870c2(str), 14, m2293E0), new C1012Z(12, m2293E0, false), new C6928a(new C5925C0(m2293E0, f8, interfaceC5042c, interfaceC5040a2, i8), true, -1091073711));
        }
    }

    /* renamed from: N */
    public static final List m9807N(String str, List list) {
        AbstractC5444k.m9028h(str, "names");
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{','}, 0, 6);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : m12369r1) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                linkedHashSet.add(obj);
            }
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (linkedHashSet.contains(((EnumC6012u) obj2).name())) {
                arrayList.add(obj2);
            }
        }
        return (!arrayList.isEmpty() || linkedHashSet.isEmpty()) ? arrayList : AbstractC1147p.m2326l1(list2, 1);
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
    /* renamed from: O */
    public static final String m9808O(String str) {
        switch (str.hashCode()) {
            case -1941992146:
                if (str.equals("PAUSED")) {
                    return "Paused";
                }
                break;
            case -1642965155:
                if (str.equals("PLANNING")) {
                    return "Planning";
                }
                break;
            case 1844922713:
                if (str.equals("CURRENT")) {
                    return "Watching";
                }
                break;
            case 2131284039:
                if (str.equals("REPEATING")) {
                    return "Re-watching";
                }
                break;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String m12389G0 = AbstractC7056w.m12389G0(lowerCase, '_', ' ');
        if (m12389G0.length() <= 0) {
            return m12389G0;
        }
        StringBuilder sb = new StringBuilder();
        char charAt = m12389G0.charAt(0);
        Locale locale = Locale.getDefault();
        AbstractC5444k.m9027g(locale, "getDefault(...)");
        sb.append((Object) AbstractC3487a.m6333g0(charAt, locale));
        String substring = m12389G0.substring(1);
        AbstractC5444k.m9027g(substring, "substring(...)");
        sb.append(substring);
        return sb.toString();
    }

    /* renamed from: P */
    public static final String m9809P(String str, String str2) {
        AbstractC5444k.m9028h(str, "keys");
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{','}, 0, 6);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : m12369r1) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                linkedHashSet.add(obj);
            }
        }
        if (!linkedHashSet.add(str2)) {
            linkedHashSet.remove(str2);
        }
        return AbstractC1147p.m2306R0(linkedHashSet, ",", null, null, 0, null, null, 62);
    }

    /* renamed from: Q */
    public static final String m9810Q(String str, EnumC6012u enumC6012u) {
        AbstractC5444k.m9028h(str, "names");
        AbstractC5444k.m9028h(enumC6012u, "view");
        int i8 = 0;
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{','}, 0, 6);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : m12369r1) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                linkedHashSet.add(obj);
            }
        }
        if (!linkedHashSet.add(enumC6012u.name())) {
            linkedHashSet.remove(enumC6012u.name());
        }
        C3208b c3208b = EnumC6012u.f23897s;
        ArrayList arrayList = new ArrayList();
        c3208b.getClass();
        C1134c c1134c = new C1134c(0, c3208b);
        while (c1134c.hasNext()) {
            Object next = c1134c.next();
            if (linkedHashSet.contains(((EnumC6012u) next).name())) {
                arrayList.add(next);
            }
        }
        return AbstractC1147p.m2306R0(arrayList, ",", null, null, 0, null, new C5963W(i8), 30);
    }

    /* renamed from: a */
    public static final void m9811a(String str, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(1024891631);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            m9818h(AbstractC6075a.m10199j(C7735n.f31624m, ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6840b(), 0.0f, 2), AbstractC6929b.m12224b(1147157543, new C3018N(str, 7), c5155q), c5155q, 48);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4201x1(i8, 4, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01cf  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9812b(final C0799B c0799b, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8, final int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        C3679c c3679c;
        Object m8497O;
        C5112U c5112u;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC7738q interfaceC7738q3;
        C5155q c5155q2;
        InterfaceC7738q mo483j;
        C1386i c1386i;
        boolean z8;
        int i11;
        float m1834c;
        EnumC2795B enumC2795B;
        C5115V0 c5115v0;
        EnumC2795B enumC2795B2;
        Set set;
        C7735n c7735n;
        Set set2;
        final InterfaceC7738q interfaceC7738q4;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(-282264588);
        if ((i8 & 6) == 0) {
            i10 = ((i8 & 8) == 0 ? c5155q3.m8520g(c0799b) : c5155q3.m8524i(c0799b) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q3.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q3.m8524i(interfaceC5042c2) ? 256 : 128;
        }
        int i12 = i9 & 8;
        if (i12 != 0) {
            i10 |= 3072;
        } else if ((i8 & 3072) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 |= c5155q3.m8520g(interfaceC7738q2) ? 2048 : 1024;
            if ((i10 & 1171) == 1170 || !c5155q3.m8487E()) {
                C7735n c7735n2 = C7735n.f31624m;
                if (i12 != 0) {
                    interfaceC7738q2 = c7735n2;
                }
                c3679c = (C3679c) c5155q3.m8530l(AbstractC3682f.f13371a);
                Set m6319Z = AbstractC3487a.m6319Z(c5155q3);
                c5155q3.m8506Y(1849434622);
                m8497O = c5155q3.m8497O();
                c5112u = C5145l.f20694a;
                if (m8497O == c5112u) {
                    m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q3.m8525i0(m8497O);
                }
                interfaceC5122Z = (InterfaceC5122Z) m8497O;
                if (((Boolean) AbstractC10303E.m16465s(c5155q3, false, -673317147, interfaceC5122Z)).booleanValue()) {
                    c5155q3.m8506Y(5004770);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C5959U(2, interfaceC5122Z);
                        c5155q3.m8525i0(m8497O2);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
                    c5155q3.m8536q(false);
                    c5155q3.m8506Y(-1633490746);
                    int i13 = i10 & 14;
                    boolean z9 = ((i10 & 896) == 256) | (i13 == 4 || ((i10 & 8) != 0 && c5155q3.m8524i(c0799b)));
                    Object m8497O3 = c5155q3.m8497O();
                    if (z9 || m8497O3 == c5112u) {
                        m8497O3 = new C4932M(interfaceC5042c2, c0799b, 3);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    C0798A c0798a = C0799B.Companion;
                    AbstractC3838V0.m7059a(c0799b, interfaceC5040a, (InterfaceC5040a) m8497O3, c5155q3, 56 | i13);
                }
                c5155q3.m8536q(false);
                c5155q3.m8506Y(-673309440);
                if (!c3679c.m6847i()) {
                    String str = c0799b.f2862b;
                    String m1835a = AbstractC0802E.m1835a(c0799b);
                    c5155q3.m8506Y(-1633490746);
                    boolean z10 = ((i10 & 112) == 32) | ((i10 & 14) == 4 || ((i10 & 8) != 0 && c5155q3.m8524i(c0799b)));
                    Object m8497O4 = c5155q3.m8497O();
                    if (z10 || m8497O4 == c5112u) {
                        m8497O4 = new C4932M(interfaceC5042c, c0799b, 4);
                        c5155q3.m8525i0(m8497O4);
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O4;
                    Object m507h = AbstractC0203L.m507h(5004770, c5155q3, false);
                    if (m507h == c5112u) {
                        m507h = new C5959U(3, interfaceC5122Z);
                        c5155q3.m8525i0(m507h);
                    }
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m507h;
                    c5155q3.m8536q(false);
                    m9798E(str, m1835a, interfaceC5040a2, interfaceC5040a3, "Resume " + c0799b.f2862b, "Manage Continue Watching", !AbstractC5444k.m9023c(interfaceC7738q2, c7735n2) ? interfaceC7738q2 : AbstractC6079e.m10225p(c7735n2, AbstractC4925I1.f19758b), AbstractC6929b.m12224b(-1783898672, new C3016L(c0799b, 8, m6319Z), c5155q3), c5155q3, 12782592);
                    c5155q3.m8536q(false);
                    C5154p0 m8541v = c5155q3.m8541v();
                    if (m8541v != null) {
                        final int i14 = 0;
                        final InterfaceC7738q interfaceC7738q5 = interfaceC7738q2;
                        m8541v.f20721d = new InterfaceC5044e() { // from class: a5.a0
                            @Override // p186V6.InterfaceC5044e
                            /* renamed from: i */
                            public final Object mo3i(Object obj, Object obj2) {
                                switch (i14) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                        InterfaceC7738q interfaceC7738q6 = interfaceC7738q5;
                                        AbstractC5927D0.m9812b(c0799b, interfaceC5042c, interfaceC5042c2, interfaceC7738q6, (C5155q) obj, m8587h0, i9);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                        InterfaceC7738q interfaceC7738q7 = interfaceC7738q5;
                                        AbstractC5927D0.m9812b(c0799b, interfaceC5042c, interfaceC5042c2, interfaceC7738q7, (C5155q) obj, m8587h02, i9);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        return;
                    }
                    return;
                }
                InterfaceC7738q interfaceC7738q6 = interfaceC7738q2;
                c5155q3.m8536q(false);
                c5155q3.m8506Y(-1633490746);
                int i15 = i10 & 112;
                int i16 = i10 & 14;
                boolean z11 = (i15 == 32) | (i16 == 4 || ((i10 & 8) != 0 && c5155q3.m8524i(c0799b)));
                Object m8497O5 = c5155q3.m8497O();
                if (z11 || m8497O5 == c5112u) {
                    m8497O5 = new C4932M(interfaceC5042c, c0799b, 5);
                    c5155q3.m8525i0(m8497O5);
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O5;
                Object m507h2 = AbstractC0203L.m507h(5004770, c5155q3, false);
                if (m507h2 == c5112u) {
                    m507h2 = new C5959U(4, interfaceC5122Z);
                    c5155q3.m8525i0(m507h2);
                }
                c5155q3.m8536q(false);
                InterfaceC7738q m6855a = AbstractC3689m.m6855a(c7735n2, interfaceC5040a4, (InterfaceC5040a) m507h2, false, c5155q, 390, 4);
                String str2 = "Resume " + c0799b.f2862b;
                c5155q.m8506Y(5004770);
                Object m8497O6 = c5155q.m8497O();
                if (m8497O6 == c5112u) {
                    m8497O6 = new C5959U(5, interfaceC5122Z);
                    c5155q.m8525i0(m8497O6);
                }
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O6;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1633490746);
                boolean z12 = (i15 == 32) | (i16 == 4 || ((i10 & 8) != 0 && c5155q.m8524i(c0799b)));
                Object m8497O7 = c5155q.m8497O();
                if (z12 || m8497O7 == c5112u) {
                    m8497O7 = new C4932M(interfaceC5042c, c0799b, 6);
                    c5155q.m8525i0(m8497O7);
                }
                c5155q.m8536q(false);
                InterfaceC7738q m10181g = AbstractC6065a.m10181g(m6855a, str2, null, "Manage Continue Watching", interfaceC5040a5, (InterfaceC5040a) m8497O7, 37);
                if (AbstractC5444k.m9023c(interfaceC7738q6, c7735n2)) {
                    interfaceC7738q3 = interfaceC7738q6;
                    c5155q.m8506Y(603987685);
                    c5155q2 = c5155q;
                    mo483j = AbstractC3682f.m6850c(AbstractC6079e.m10225p(c7735n2, c3679c.m6842d()), AbstractC3682f.f13379i, 0.0f, c5155q, 0, 6).mo483j(m10181g);
                    c5155q2.m8536q(false);
                } else {
                    c5155q.m8506Y(603902559);
                    interfaceC7738q3 = interfaceC7738q6;
                    c5155q2 = c5155q;
                    mo483j = AbstractC3682f.m6850c(interfaceC7738q6, AbstractC3682f.f13379i, 0.0f, c5155q, (i10 >> 9) & 14, 6).mo483j(m10181g);
                    c5155q2.m8536q(false);
                }
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
                int i17 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, mo483j);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                C1386i c1386i2 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m591a);
                C1386i c1386i3 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
                C1386i c1386i4 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i17))) {
                    AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i4);
                }
                C1386i c1386i5 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c);
                float f8 = 9;
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n2, 1.0f), 0.6666667f), AbstractC1523g.m3266b(f8));
                C5115V0 c5115v02 = AbstractC4380k0.f16860a;
                long j8 = ((C4370i0) c5155q2.m8530l(c5115v02)).f16785r;
                C2792A c2792a = AbstractC10513V.f44630a;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, j8, c2792a);
                C7730i c7730i = C7723b.f31599m;
                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                int i18 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10176b);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e);
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i18))) {
                    c1386i = c1386i4;
                    AbstractC10303E.m16437A(i18, c5155q2, i18, c1386i);
                } else {
                    c1386i = c1386i4;
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c2);
                C6076b c6076b = C6076b.f24403a;
                C1386i c1386i6 = c1386i;
                AbstractC7585p.m13184c(c0799b.f2863c, c0799b.f2862b, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q2, 1573248, 4024);
                c5155q3 = c5155q;
                AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), "Resume", c6076b.mo590a(c7735n2, C7723b.f31603q), C10548x.f44717e, c5155q3, 3120, 0);
                c5155q3.m8506Y(1295903780);
                boolean contains = m6319Z.contains(EnumC2795B.f9861r);
                C7730i c7730i2 = C7723b.f31605s;
                if (!contains) {
                    C12201f c12201f = C12201f.f51503a;
                    if (C12201f.m19383c(c0799b.f2861a)) {
                        z8 = false;
                        AbstractC3902j.m7092d(0, 0, c5155q3, AbstractC6075a.m10201l(c6076b.mo590a(c7735n2, c7730i2), 5, 0.0f, 0.0f, f8, 6));
                        c5155q3.m8536q(z8);
                        InterfaceC7738q m10214e = AbstractC6079e.m10214e(c6076b.mo590a(c7735n2, c7730i2), 1.0f);
                        float f9 = 4;
                        InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC6079e.m10216g(m10214e, f9), C10548x.m17061c(0.4f, C10548x.f44714b), c2792a);
                        InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                        i11 = c5155q3.f20740P;
                        InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
                        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, m10176b2);
                        c5155q3.m8513c0();
                        if (c5155q3.f20739O) {
                            c5155q3.m8531l0();
                        } else {
                            c5155q3.m8532m(c1388j);
                        }
                        AbstractC5157r.m8579d0(c1386i2, c5155q3, m587e2);
                        AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n3);
                        if (!c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                            AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i6);
                        }
                        AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c3);
                        m1834c = c0799b.m1834c();
                        if (m1834c < 0.02f) {
                            m1834c = 0.02f;
                        }
                        AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n2, m1834c), f9), ((C4370i0) c5155q3.m8530l(c5115v02)).f16768a, c2792a), c5155q3, 0);
                        c5155q3.m8536q(true);
                        c5155q3.m8536q(true);
                        c5155q3.m8506Y(793009472);
                        enumC2795B = EnumC2795B.f9865v;
                        if (m6319Z.contains(enumC2795B)) {
                            c7735n = c7735n2;
                            c5115v0 = c5115v02;
                            enumC2795B2 = enumC2795B;
                            set = m6319Z;
                            AbstractC4237E3.m7395b(c0799b.f2862b, AbstractC6075a.m10201l(c7735n2, 0.0f, 5, 0.0f, 0.0f, 13), 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16152m, c5155q, 48, 3120, 55292);
                            c5155q3 = c5155q;
                        } else {
                            c5115v0 = c5115v02;
                            enumC2795B2 = enumC2795B;
                            set = m6319Z;
                            c7735n = c7735n2;
                        }
                        c5155q3.m8536q(false);
                        c5155q3.m8506Y(793016766);
                        set2 = set;
                        if (!set2.contains(EnumC2795B.f9866w)) {
                            AbstractC4237E3.m7395b(AbstractC0802E.m1835a(c0799b), !set2.contains(enumC2795B2) ? c7735n : AbstractC6075a.m10201l(c7735n, 0.0f, 5, 0.0f, 0.0f, 13), ((C4370i0) c5155q3.m8530l(c5115v0)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 0, 0, 65528);
                            c5155q3 = c5155q;
                        }
                        c5155q3.m8536q(false);
                        c5155q3.m8536q(true);
                        interfaceC7738q4 = interfaceC7738q3;
                    }
                }
                z8 = false;
                c5155q3.m8536q(z8);
                InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(c6076b.mo590a(c7735n2, c7730i2), 1.0f);
                float f92 = 4;
                InterfaceC7738q m10176b22 = AbstractC6065a.m10176b(AbstractC6079e.m10216g(m10214e2, f92), C10548x.m17061c(0.4f, C10548x.f44714b), c2792a);
                InterfaceC0997J m587e22 = AbstractC0254s.m587e(c7730i, false);
                i11 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n32 = c5155q3.m8533n();
                InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q3, m10176b22);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q3, m587e22);
                AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n32);
                if (!c5155q3.f20739O) {
                }
                AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i6);
                AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c32);
                m1834c = c0799b.m1834c();
                if (m1834c < 0.02f) {
                }
                AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n2, m1834c), f92), ((C4370i0) c5155q3.m8530l(c5115v02)).f16768a, c2792a), c5155q3, 0);
                c5155q3.m8536q(true);
                c5155q3.m8536q(true);
                c5155q3.m8506Y(793009472);
                enumC2795B = EnumC2795B.f9865v;
                if (m6319Z.contains(enumC2795B)) {
                }
                c5155q3.m8536q(false);
                c5155q3.m8506Y(793016766);
                set2 = set;
                if (!set2.contains(EnumC2795B.f9866w)) {
                }
                c5155q3.m8536q(false);
                c5155q3.m8536q(true);
                interfaceC7738q4 = interfaceC7738q3;
            } else {
                c5155q3.m8500S();
                interfaceC7738q4 = interfaceC7738q2;
            }
            C5154p0 m8541v2 = c5155q3.m8541v();
            if (m8541v2 != null) {
                final int i19 = 1;
                m8541v2.f20721d = new InterfaceC5044e() { // from class: a5.a0
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj, Object obj2) {
                        switch (i19) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                InterfaceC7738q interfaceC7738q62 = interfaceC7738q4;
                                AbstractC5927D0.m9812b(c0799b, interfaceC5042c, interfaceC5042c2, interfaceC7738q62, (C5155q) obj, m8587h0, i9);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                InterfaceC7738q interfaceC7738q7 = interfaceC7738q4;
                                AbstractC5927D0.m9812b(c0799b, interfaceC5042c, interfaceC5042c2, interfaceC7738q7, (C5155q) obj, m8587h02, i9);
                                break;
                        }
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        interfaceC7738q2 = interfaceC7738q;
        if ((i10 & 1171) == 1170) {
        }
        C7735n c7735n22 = C7735n.f31624m;
        if (i12 != 0) {
        }
        c3679c = (C3679c) c5155q3.m8530l(AbstractC3682f.f13371a);
        Set m6319Z2 = AbstractC3487a.m6319Z(c5155q3);
        c5155q3.m8506Y(1849434622);
        m8497O = c5155q3.m8497O();
        c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
        }
        interfaceC5122Z = (InterfaceC5122Z) m8497O;
        if (((Boolean) AbstractC10303E.m16465s(c5155q3, false, -673317147, interfaceC5122Z)).booleanValue()) {
        }
        c5155q3.m8536q(false);
        c5155q3.m8506Y(-673309440);
        if (!c3679c.m6847i()) {
        }
    }

    /* renamed from: c */
    public static final void m9813c(C11428g c11428g, C5155q c5155q, int i8) {
        C11428g c11428g2;
        C5155q c5155q2;
        c5155q.m8509a0(1981014669);
        int i9 = (c5155q.m8520g(c11428g) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c11428g2 = c11428g;
            c5155q2 = c5155q;
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 40), AbstractC1523g.m3266b(10)), C10548x.m17061c(0.12f, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16784q), AbstractC10513V.f44630a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c11428g2 = c11428g;
            c5155q2 = c5155q;
            AbstractC4239F0.m7398b(c11428g2, null, AbstractC6079e.m10221l(c7735n, 22), 0L, c5155q2, (i9 & 14) | 432, 8);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5983f0(c11428g2, i8, 0);
        }
    }

    /* renamed from: d */
    public static final void m9814d(List list, InterfaceC5042c interfaceC5042c, C7735n c7735n, C6928a c6928a, C5155q c5155q, int i8) {
        C5155q c5155q2;
        C7735n c7735n2;
        c5155q.m8509a0(613937208);
        if (((i8 | (c5155q.m8524i(list) ? 4 : 2) | 384) & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
            c5155q2 = c5155q;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q);
            Object[] objArr = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C4782g(25);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            c5155q2 = c5155q;
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O, c5155q, 3072, 6);
            c5155q2.m8506Y(1849434622);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1633490746);
            boolean m8520g = c5155q2.m8520g(m974a) | c5155q2.m8520g(interfaceC5122Z);
            Object m8497O3 = c5155q2.m8497O();
            if (m8520g || m8497O3 == c5112u) {
                m8497O3 = new C5987h0(m974a, interfaceC5122Z, null);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q2, m974a);
            Object m2301M0 = AbstractC1147p.m2301M0(list);
            Object mo350c = m2301M0 != null ? interfaceC5042c.mo350c(m2301M0) : null;
            c5155q2.m8506Y(-1746271574);
            boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(m974a);
            Object m8497O4 = c5155q2.m8497O();
            if (m8520g2 || m8497O4 == c5112u) {
                m8497O4 = new C5989i0(m974a, interfaceC5122Z, interfaceC5122Z2, null);
                c5155q2.m8525i0(m8497O4);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q2, mo350c);
            C6928a m12224b = AbstractC6929b.m12224b(-645299622, new C5825i(c3679c, m974a, list, interfaceC5042c, c6928a, interfaceC5122Z2), c5155q2);
            if (c3679c.m6847i()) {
                c5155q2.m8506Y(1583195245);
                AbstractC4925I1.m8191k(m12224b, c5155q2, 6);
            } else {
                c5155q2.m8506Y(1583196093);
                m12224b.mo3i(c5155q2, 6);
            }
            c5155q2.m8536q(false);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4989k(list, interfaceC5042c, c7735n2, c6928a, i8, 4);
        }
    }

    /* renamed from: e */
    public static final void m9815e(List list, List list2, Map map, InterfaceC5042c interfaceC5042c, String str, InterfaceC5042c interfaceC5042c2, EnumC6010t enumC6010t, InterfaceC5042c interfaceC5042c3, String str2, InterfaceC5042c interfaceC5042c4, String str3, InterfaceC5042c interfaceC5042c5, int i8, C6062z c6062z, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i9) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-839010874);
        int i10 = i9 | (c5155q2.m8524i(list) ? 4 : 2) | (c5155q2.m8524i(list2) ? 32 : 16) | (c5155q2.m8524i(map) ? 256 : 128) | (c5155q2.m8524i(interfaceC5042c) ? 2048 : 1024) | (c5155q2.m8520g(str) ? 16384 : 8192) | (c5155q2.m8524i(interfaceC5042c2) ? 131072 : 65536) | (c5155q2.m8516e(enumC6010t.ordinal()) ? 1048576 : 524288) | (c5155q2.m8524i(interfaceC5042c3) ? 8388608 : 4194304) | (c5155q2.m8520g(str2) ? 67108864 : 33554432) | (c5155q2.m8524i(interfaceC5042c4) ? 536870912 : 268435456);
        int i11 = (c5155q2.m8520g(str3) ? 4 : 2) | (c5155q2.m8524i(interfaceC5042c5) ? 32 : 16) | (c5155q2.m8516e(i8) ? 256 : 128) | (c5155q2.m8524i(c6062z) ? 2048 : 1024) | (c5155q2.m8520g(interfaceC7738q) ? 16384 : 8192);
        if ((306783379 & i10) == 306783378 && (i11 & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(interfaceC7738q, 1.0f);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31611y, c5155q2, 6);
            int i12 = c5155q2.f20740P;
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC3780G1.m6994J((i11 & 14) | 3456 | (i11 & 112), 16, interfaceC5042c5, c5155q2, null, str3, "Search library", i8 + " anime");
            m9817g(list, list2, map, interfaceC5042c, c6062z, null, null, c5155q, (i10 & 8190) | ((i11 << 3) & 57344), 96);
            c5155q2 = c5155q;
            AbstractC3780G1.m6991G(null, AbstractC6929b.m12224b(1540071035, new C4801z(interfaceC5042c2, enumC6010t, str, interfaceC5042c3, str2, interfaceC5042c4, 1), c5155q2), c5155q2, 48, 1);
            AbstractC4237E3.m7395b(AbstractC0203L.m514o(new StringBuilder(), i8, " anime · Long-press a title to move it on your anime list"), null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q2, 0, 0, 65530);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5967Y(list, list2, map, interfaceC5042c, str, interfaceC5042c2, enumC6010t, interfaceC5042c3, str2, interfaceC5042c4, str3, interfaceC5042c5, i8, c6062z, interfaceC7738q, i9);
        }
    }

    /* renamed from: f */
    public static final void m9816f(InterfaceC3532w interfaceC3532w, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        InterfaceC7738q interfaceC7738q2;
        C5990j c5990j;
        c5155q.m8509a0(-796601560);
        if (((i8 | (c5155q.m8520g(interfaceC3532w) ? 4 : 2) | 384) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            C7735n c7735n = C7735n.f31624m;
            Viewer viewer = null;
            C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
            if (c3531v != null && (c5990j = (C5990j) c3531v.f12820a) != null) {
                viewer = c5990j.f23760a;
            }
            Viewer viewer2 = viewer;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            AbstractC4358f3.m7462a(AbstractC6065a.m10179e(AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3265a(), 0.0f, c5155q, 6, 4), false, "Open account", null, interfaceC5040a, 5), AbstractC1523g.m3265a(), m6858c.m6859a(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p), m6858c.m6864f(((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1746071293, new C3979y1(viewer2, false, m6858c, 6), c5155q), c5155q, 12582912, 112);
            interfaceC7738q2 = c7735n;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(interfaceC3532w, interfaceC5040a, interfaceC7738q2, i8, 14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0089  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9817g(List list, List list2, Map map, InterfaceC5042c interfaceC5042c, C6062z c6062z, InterfaceC7738q interfaceC7738q, C0253r0 c0253r0, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        int i11;
        C0253r0 c0253r02;
        C0253r0 c0253r03;
        InterfaceC7738q interfaceC7738q3;
        C0253r0 c0253r04;
        C5154p0 m8541v;
        c5155q.m8509a0(-843716349);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(list) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(list2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(map) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8524i(interfaceC5042c) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8524i(c6062z) ? 16384 : 8192;
        }
        int i12 = i9 & 32;
        if (i12 != 0) {
            i10 |= 196608;
        } else if ((196608 & i8) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 |= c5155q.m8520g(interfaceC7738q2) ? 131072 : 65536;
            i11 = i9 & 64;
            if (i11 == 0) {
                i10 |= 1572864;
            } else if ((1572864 & i8) == 0) {
                c0253r02 = c0253r0;
                i10 |= c5155q.m8520g(c0253r02) ? 1048576 : 524288;
                if ((i10 & 599187) == 599186 || !c5155q.m8487E()) {
                    InterfaceC7738q interfaceC7738q4 = i12 != 0 ? C7735n.f31624m : interfaceC7738q2;
                    if (i11 != 0) {
                        float f8 = 0;
                        c0253r03 = new C0253r0(f8, f8, f8, f8);
                    } else {
                        c0253r03 = c0253r02;
                    }
                    C6928a m12224b = AbstractC6929b.m12224b(-2005199323, new C3785H2(interfaceC7738q4, c0253r03, list, list2, interfaceC5042c, map, c6062z, 1), c5155q);
                    if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
                        c5155q.m8506Y(937513656);
                        AbstractC4925I1.m8191k(m12224b, c5155q, 6);
                    } else {
                        c5155q.m8506Y(937514504);
                        m12224b.mo3i(c5155q, 6);
                    }
                    c5155q.m8536q(false);
                    interfaceC7738q3 = interfaceC7738q4;
                    c0253r04 = c0253r03;
                } else {
                    c5155q.m8500S();
                    c0253r04 = c0253r02;
                    interfaceC7738q3 = interfaceC7738q2;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C4973e1(list, list2, map, interfaceC5042c, c6062z, interfaceC7738q3, c0253r04, i8, i9);
                    return;
                }
                return;
            }
            c0253r02 = c0253r0;
            if ((i10 & 599187) == 599186) {
            }
            if (i12 != 0) {
            }
            if (i11 != 0) {
            }
            C6928a m12224b2 = AbstractC6929b.m12224b(-2005199323, new C3785H2(interfaceC7738q4, c0253r03, list, list2, interfaceC5042c, map, c6062z, 1), c5155q);
            if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
            }
            c5155q.m8536q(false);
            interfaceC7738q3 = interfaceC7738q4;
            c0253r04 = c0253r03;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        interfaceC7738q2 = interfaceC7738q;
        i11 = i9 & 64;
        if (i11 == 0) {
        }
        c0253r02 = c0253r0;
        if ((i10 & 599187) == 599186) {
        }
        if (i12 != 0) {
        }
        if (i11 != 0) {
        }
        C6928a m12224b22 = AbstractC6929b.m12224b(-2005199323, new C3785H2(interfaceC7738q4, c0253r03, list, list2, interfaceC5042c, map, c6062z, 1), c5155q);
        if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
        }
        c5155q.m8536q(false);
        interfaceC7738q3 = interfaceC7738q4;
        c0253r04 = c0253r03;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: h */
    public static final void m9818h(InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(107442531);
        if ((((c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C1522f m3266b = AbstractC1523g.m3266b(10);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(interfaceC7738q, 1.0f);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            AbstractC4358f3.m7462a(m10214e, m3266b, ((C4370i0) c5155q.m8530l(c5115v0)).f16783p, 0L, 0.0f, 0.0f, AbstractC10108l.m16105H(1, ((C4370i0) c5155q.m8530l(c5115v0)).f16745A), c6928a, c5155q, 12582912, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5975b0(interfaceC7738q, c6928a, i8, 0);
        }
    }

    /* renamed from: i */
    public static final void m9819i(InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        InterfaceC5042c interfaceC5042c2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-736123636);
        if (((i8 | (c5155q2.m8520g(interfaceC7738q) ? 256 : 128)) & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC5042c2 = interfaceC5042c;
        } else {
            C7735n c7735n = C7735n.f31624m;
            C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
            C1522f m3266b = AbstractC1523g.m3266b(12);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), m3266b);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, ((C4370i0) c5155q2.m8530l(c5115v0)).f16783p, AbstractC10513V.f44630a), 1, ((C4370i0) c5155q2.m8530l(c5115v0)).f16745A, m3266b);
            C0222c c0222c = AbstractC0240l.f808c;
            C7728g c7728g = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, c5155q2, 0);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m16044K);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.m10214e(c7735n, 1.0f), 20);
            C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10197h);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a2);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            C5115V0 c5115v02 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b("Your anime, in one place", null, 0L, 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v02)).f16146g, c5155q, 196614, 0, 65502);
            AbstractC4237E3.m7395b("Connect AniList or MyAnimeList to browse every list, score, and episode progress from Frog Anime.", AbstractC6075a.m10201l(c7735n, 0.0f, 5, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(c5115v0)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v02)).f16150k, c5155q, 54, 0, 65528);
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n, 0.0f, 16, 0.0f, 0.0f, 13);
            C0181A m591a3 = AbstractC0266y.m591a(AbstractC0240l.m577h(10), c7728g, c5155q, 6);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a3);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            c5155q.m8506Y(5004770);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                interfaceC5042c2 = interfaceC5042c;
                m8497O = new C3974x1(interfaceC5042c2, 11);
                c5155q.m8525i0(m8497O);
            } else {
                interfaceC5042c2 = interfaceC5042c;
            }
            c5155q.m8536q(false);
            c5155q2 = c5155q;
            m9796C("Continue with AniList", "Sync with anilist.co", (InterfaceC5040a) m8497O, AbstractC6000o.f23810c, true, c5155q2, 27702, 0);
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3974x1(interfaceC5042c2, 12);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            m9796C("Continue with MyAnimeList", "Sync with myanimelist.net", (InterfaceC5040a) m8497O2, AbstractC6000o.f23811d, false, c5155q2, 3126, 16);
            m9796C(c3679c.m6847i() ? "Sign in from my phone" : "Link a TV", c3679c.m6847i() ? "Skip typing with the remote" : "Sign your TV in from this phone", interfaceC5040a, AbstractC6929b.m12224b(57457629, new C3964v1(7, c3679c), c5155q2), false, c5155q2, 3456, 16);
            AbstractC5147m.m8422A(c5155q2, true, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(interfaceC5042c2, interfaceC5040a, interfaceC7738q, i8, 15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0fc7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x01d8 A[LOOP:11: B:617:0x01d2->B:619:0x01d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:623:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x046d  */
    /* JADX WARN: Type inference failed for: r5v104, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v66, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v69, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v72, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v75, types: [java.util.List] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9820j(final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final InterfaceC5042c interfaceC5042c3, final InterfaceC5042c interfaceC5042c4, InterfaceC7738q interfaceC7738q, C5945M0 c5945m0, C5155q c5155q, final int i8, final int i9) {
        int i10;
        final InterfaceC7738q interfaceC7738q2;
        int i11;
        InterfaceC7738q interfaceC7738q3;
        int i12;
        int i13;
        int i14;
        C5945M0 c5945m02;
        C5155q c5155q2;
        Context context;
        InterfaceC5122Z m8606z;
        boolean m8520g;
        Object m8497O;
        C5112U c5112u;
        Object m8497O2;
        final C5945M0 c5945m03;
        Object m8497O3;
        Object m8497O4;
        Object m413y;
        boolean m8520g2;
        Object m8497O5;
        List list;
        boolean m8520g3;
        Object m8497O6;
        Object m8497O7;
        Object m413y2;
        Object m413y3;
        Object m413y4;
        Object m413y5;
        Object m8497O8;
        InterfaceC5122Z interfaceC5122Z;
        Object m8497O9;
        Object m8497O10;
        Object m8497O11;
        Object m8497O12;
        Object m8497O13;
        boolean m8524i;
        Object m8497O14;
        boolean m8524i2;
        Object m8497O15;
        boolean z8;
        boolean z9;
        Object m8497O16;
        int i15;
        Object obj;
        List list2;
        int i16;
        Object obj2;
        C3356a2 c3356a2;
        Object obj3;
        Map map;
        InterfaceC5122Z interfaceC5122Z2;
        C5155q c5155q3;
        Object obj4;
        InterfaceC5122Z interfaceC5122Z3;
        int i17;
        C5112U c5112u2;
        InterfaceC5122Z interfaceC5122Z4;
        List list3;
        EnumC6010t enumC6010t;
        InterfaceC5122Z interfaceC5122Z5;
        C3356a2 c3356a22;
        Context context2;
        boolean z10;
        InterfaceC5122Z interfaceC5122Z6;
        C5112U c5112u3;
        Object obj5;
        InterfaceC5122Z interfaceC5122Z7;
        InterfaceC5122Z interfaceC5122Z8;
        final C5945M0 c5945m04;
        InterfaceC5122Z interfaceC5122Z9;
        final InterfaceC5122Z interfaceC5122Z10;
        InterfaceC5042c interfaceC5042c5;
        InterfaceC5122Z interfaceC5122Z11;
        C5112U c5112u4;
        InterfaceC5122Z interfaceC5122Z12;
        Object m413y6;
        Context context3;
        InterfaceC5122Z interfaceC5122Z13;
        final InterfaceC5122Z interfaceC5122Z14;
        C5945M0 c5945m05;
        InterfaceC5122Z interfaceC5122Z15;
        InterfaceC5122Z interfaceC5122Z16;
        int i18;
        C5155q c5155q4 = c5155q;
        AbstractC5444k.m9028h(interfaceC5042c, "onAnimeClick");
        AbstractC5444k.m9028h(interfaceC5042c2, "onResume");
        AbstractC5444k.m9028h(interfaceC5042c3, "onOpenDetails");
        AbstractC5444k.m9028h(interfaceC5042c4, "onPlayDownload");
        c5155q4.m8509a0(-230788802);
        if ((i9 & 1) != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = i8 | (c5155q4.m8524i(interfaceC5042c) ? 4 : 2);
        } else {
            i10 = i8;
        }
        if ((i9 & 2) != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q4.m8524i(interfaceC5042c2) ? 32 : 16;
        }
        int i19 = i10;
        if ((i9 & 4) != 0) {
            i19 |= 384;
        } else if ((i8 & 384) == 0) {
            i19 |= c5155q4.m8524i(interfaceC5042c3) ? 256 : 128;
        }
        int i20 = i9 & 16;
        if (i20 != 0) {
            i19 |= 24576;
        } else if ((i8 & 24576) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i19 |= c5155q4.m8520g(interfaceC7738q2) ? 16384 : 8192;
            if ((i8 & 196608) == 0) {
                if ((i9 & 32) == 0) {
                    if ((i8 & 262144) == 0 ? c5155q4.m8520g(c5945m0) : c5155q4.m8524i(c5945m0)) {
                        i18 = 131072;
                        i19 |= i18;
                    }
                }
                i18 = 65536;
                i19 |= i18;
            }
            i11 = i19;
            if ((i11 & 73875) == 73874 || !c5155q4.m8487E()) {
                c5155q4.m8502U();
                if ((i8 & 1) != 0 || c5155q4.m8485C()) {
                    interfaceC7738q3 = i20 == 0 ? C7735n.f31624m : interfaceC7738q2;
                    if ((i9 & 32) == 0) {
                        c5155q4.m8507Z(1729797275);
                        InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q4);
                        if (m5542a == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        }
                        i12 = 13;
                        i14 = 14;
                        AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C5945M0.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q);
                        C5155q c5155q5 = c5155q;
                        c5155q5.m8540u();
                        i11 &= -458753;
                        c5945m02 = (C5945M0) m7883a0;
                        i13 = 10;
                        c5155q2 = c5155q5;
                    } else {
                        i12 = 13;
                        i13 = 10;
                        i14 = 14;
                        c5945m02 = c5945m0;
                        c5155q2 = c5155q4;
                    }
                } else {
                    c5155q4.m8500S();
                    if ((i9 & 32) != 0) {
                        i11 &= -458753;
                    }
                    interfaceC7738q3 = interfaceC7738q2;
                    i13 = 10;
                    i14 = 14;
                    c5945m02 = c5945m0;
                    i12 = 13;
                    c5155q2 = c5155q4;
                }
                c5155q2.m8537r();
                context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.m10279c());
                C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.m6851d());
                C12438e c12438e = C12438e.f52436a;
                InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C12438e.f52441f, c5155q2);
                C12447k c12447k = C12447k.f52458a;
                InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C12447k.f52466i, c5155q2);
                InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(c5945m02.f23521d, c5155q2);
                C0812O c0812o = C0812O.f2913a;
                m8606z = AbstractC5157r.m8606z(C0812O.f2922j, c5155q2);
                List m9832v = m9832v(m8606z);
                c5155q2.m8506Y(5004770);
                m8520g = c5155q2.m8520g(m9832v);
                m8497O = c5155q2.m8497O();
                c5112u = C5145l.f20694a;
                if (!m8520g || m8497O == c5112u) {
                    List m9832v2 = m9832v(m8606z);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC3487a.m6297A(AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m9832v2, i13)), 16));
                    for (Object obj6 : m9832v2) {
                        linkedHashMap.put(Integer.valueOf(((C0799B) obj6).m1833b()), obj6);
                    }
                    c5155q2.m8525i0(linkedHashMap);
                    m8497O = linkedHashMap;
                }
                c5155q2.m8539t();
                C0812O c0812o2 = C0812O.f2913a;
                InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(C0812O.f2924l, c5155q2);
                C0853p c0853p = C0853p.f3034a;
                InterfaceC5122Z m8606z6 = AbstractC5157r.m8606z(C0853p.m1907e(), c5155q2);
                C0814Q c0814q = C0814Q.f2940a;
                InterfaceC5122Z m8606z7 = AbstractC5157r.m8606z(C0814Q.m1869c(), c5155q2);
                Object[] objArr = new Object[0];
                c5155q2.m8506Y(1849434622);
                m8497O2 = c5155q2.m8497O();
                if (m8497O2 == c5112u) {
                    m8497O2 = new C4782g(i12);
                    c5155q2.m8525i0(m8497O2);
                }
                c5155q2.m8539t();
                c5945m03 = c5945m02;
                int i21 = i11;
                InterfaceC5122Z interfaceC5122Z17 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O2, c5155q2, 3072, 6);
                Object[] objArr2 = new Object[0];
                c5155q2.m8506Y(1849434622);
                m8497O3 = c5155q2.m8497O();
                if (m8497O3 == c5112u) {
                    m8497O3 = new C4782g(i14);
                    c5155q2.m8525i0(m8497O3);
                }
                c5155q2.m8539t();
                InterfaceC5122Z interfaceC5122Z18 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr2, null, (InterfaceC5040a) m8497O3, c5155q2, 3072, 6);
                c5155q2.m8506Y(1849434622);
                m8497O4 = c5155q2.m8497O();
                if (m8497O4 == c5112u) {
                    m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q2.m8525i0(m8497O4);
                }
                InterfaceC5122Z interfaceC5122Z19 = (InterfaceC5122Z) m8497O4;
                m413y = AbstractC0165m.m413y(1849434622, c5155q2);
                if (m413y == c5112u) {
                    m413y = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q2.m8525i0(m413y);
                }
                InterfaceC5122Z interfaceC5122Z20 = (InterfaceC5122Z) m413y;
                c5155q2.m8539t();
                InterfaceC5122Z m8606z8 = AbstractC5157r.m8606z(C3467y0.f12539a.m6270k(context), c5155q2);
                C3355a1 c3355a1 = C3355a1.f12085a;
                InterfaceC5122Z m8606z9 = AbstractC5157r.m8606z(c3355a1.m5982d(context), c5155q2);
                AbstractC5157r.m8606z(c3355a1.m5988q(context), c5155q2);
                List list4 = (List) m8606z8.getValue();
                List list5 = (List) m8606z9.getValue();
                c5155q2.m8506Y(-1633490746);
                m8520g2 = c5155q2.m8520g(list4) | c5155q2.m8520g(list5);
                m8497O5 = c5155q2.m8497O();
                if (!m8520g2 || m8497O5 == c5112u) {
                    m8497O5 = AbstractC12295c.m19510E((List) m8606z8.getValue(), (List) m8606z9.getValue());
                    c5155q2.m8525i0(m8497O5);
                }
                list = (List) m8497O5;
                c5155q2.m8539t();
                c5155q2.m8506Y(5004770);
                m8520g3 = c5155q2.m8520g(list);
                m8497O6 = c5155q2.m8497O();
                if (!m8520g3 || m8497O6 == c5112u) {
                    m8497O6 = AbstractC12295c.m19512G(list);
                    c5155q2.m8525i0(m8497O6);
                }
                List list6 = (List) m8497O6;
                c5155q2.m8539t();
                InterfaceC5122Z m8606z10 = AbstractC5157r.m8606z(c5945m03.m9849e(), c5155q2);
                c5155q2.m8506Y(1849434622);
                m8497O7 = c5155q2.m8497O();
                if (m8497O7 == c5112u) {
                    m8497O7 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q2.m8525i0(m8497O7);
                }
                InterfaceC5122Z interfaceC5122Z21 = (InterfaceC5122Z) m8497O7;
                m413y2 = AbstractC0165m.m413y(1849434622, c5155q2);
                if (m413y2 == c5112u) {
                    m413y2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q2.m8525i0(m413y2);
                }
                InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) m413y2;
                m413y3 = AbstractC0165m.m413y(1849434622, c5155q2);
                if (m413y3 == c5112u) {
                    m413y3 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q2.m8525i0(m413y3);
                }
                final InterfaceC5122Z interfaceC5122Z23 = (InterfaceC5122Z) m413y3;
                m413y4 = AbstractC0165m.m413y(1849434622, c5155q2);
                if (m413y4 == c5112u) {
                    m413y4 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q2.m8525i0(m413y4);
                }
                InterfaceC5122Z interfaceC5122Z24 = (InterfaceC5122Z) m413y4;
                m413y5 = AbstractC0165m.m413y(1849434622, c5155q2);
                if (m413y5 == c5112u) {
                    m413y5 = AbstractC0203L.m520u(c5155q2);
                }
                C10257p c10257p = (C10257p) m413y5;
                c5155q2.m8539t();
                Object[] objArr3 = new Object[0];
                c5155q2.m8506Y(1849434622);
                m8497O8 = c5155q2.m8497O();
                if (m8497O8 == c5112u) {
                    m8497O8 = new C4782g(19);
                    c5155q2.m8525i0(m8497O8);
                }
                c5155q2.m8539t();
                interfaceC5122Z = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr3, null, (InterfaceC5040a) m8497O8, c5155q2, 3072, 6);
                Object[] objArr4 = new Object[0];
                c5155q2.m8506Y(1849434622);
                m8497O9 = c5155q2.m8497O();
                if (m8497O9 == c5112u) {
                    m8497O9 = new C4782g(20);
                    c5155q2.m8525i0(m8497O9);
                }
                c5155q2.m8539t();
                InterfaceC5122Z interfaceC5122Z25 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr4, null, (InterfaceC5040a) m8497O9, c5155q2, 3072, 6);
                Object[] objArr5 = new Object[0];
                c5155q2.m8506Y(1849434622);
                m8497O10 = c5155q2.m8497O();
                if (m8497O10 == c5112u) {
                    m8497O10 = new C4782g(21);
                    c5155q2.m8525i0(m8497O10);
                }
                c5155q2.m8539t();
                InterfaceC5122Z interfaceC5122Z26 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr5, null, (InterfaceC5040a) m8497O10, c5155q2, 3072, 6);
                Object[] objArr6 = new Object[0];
                c5155q2.m8506Y(1849434622);
                m8497O11 = c5155q2.m8497O();
                if (m8497O11 == c5112u) {
                    m8497O11 = new C4782g(22);
                    c5155q2.m8525i0(m8497O11);
                }
                c5155q2.m8539t();
                InterfaceC5122Z interfaceC5122Z27 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr6, null, (InterfaceC5040a) m8497O11, c5155q2, 3072, 6);
                Object[] objArr7 = new Object[0];
                c5155q2.m8506Y(1849434622);
                m8497O12 = c5155q2.m8497O();
                if (m8497O12 == c5112u) {
                    m8497O12 = new C4782g(23);
                    c5155q2.m8525i0(m8497O12);
                }
                c5155q2.m8539t();
                InterfaceC5122Z interfaceC5122Z28 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr7, null, (InterfaceC5040a) m8497O12, c5155q2, 3072, 6);
                c5155q2.m8506Y(1849434622);
                m8497O13 = c5155q2.m8497O();
                if (m8497O13 == c5112u) {
                    m8497O13 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q2.m8525i0(m8497O13);
                }
                InterfaceC5122Z interfaceC5122Z29 = (InterfaceC5122Z) m8497O13;
                c5155q2.m8539t();
                C1670H c1670h = new C1670H(2);
                c5155q2.m8506Y(-1633490746);
                m8524i = c5155q2.m8524i(context);
                m8497O14 = c5155q2.m8497O();
                if (!m8524i || m8497O14 == c5112u) {
                    m8497O14 = new C5267G1(context, interfaceC5122Z29, 1);
                    c5155q2.m8525i0(m8497O14);
                }
                c5155q2.m8539t();
                C6922j m6382Y = AbstractC3488b.m6382Y(c1670h, (InterfaceC5042c) m8497O14, c5155q2, 0);
                c5155q2.m8506Y(-1746271574);
                m8524i2 = c5155q2.m8524i(context) | c5155q2.m8524i(m6382Y);
                m8497O15 = c5155q2.m8497O();
                if (!m8524i2 || m8497O15 == c5112u) {
                    m8497O15 = new C5957T(context, m6382Y, interfaceC5122Z29, 0);
                    c5155q2.m8525i0(m8497O15);
                }
                c5155q2.m8539t();
                z8 = m9821k(m8606z2) == null || m9825o(m8606z3);
                Boolean valueOf = Boolean.valueOf(z8);
                c5155q2.m8506Y(-1746271574);
                boolean m8522h = c5155q2.m8522h(z8) | c5155q2.m8520g(interfaceC5122Z);
                int i22 = (458752 & i21) ^ 196608;
                z9 = m8522h | ((i22 <= 131072 && c5155q2.m8524i(c5945m03)) || (i21 & 196608) == 131072);
                m8497O16 = c5155q2.m8497O();
                if (!z9 || m8497O16 == c5112u) {
                    m8497O16 = new C5993k0(z8, c5945m03, interfaceC5122Z, null);
                    c5155q2.m8525i0(m8497O16);
                }
                c5155q2.m8539t();
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O16, c5155q2, valueOf);
                EnumC12436d m9828r = m9828r(interfaceC5122Z21);
                i15 = m9828r != null ? -1 : AbstractC5923B0.f23385a[m9828r.ordinal()];
                if (i15 == -1) {
                    if (i15 == 1) {
                        Object m506g = AbstractC0203L.m506g(817721275, 1849434622, c5155q2);
                        if (m506g == c5112u) {
                            C12438e c12438e2 = C12438e.f52436a;
                            m506g = C12438e.m19666a();
                            c5155q2.m8525i0(m506g);
                        }
                        String str = (String) m506g;
                        c5155q2.m8539t();
                        C12438e c12438e3 = C12438e.f52436a;
                        c5155q2.m8506Y(5004770);
                        boolean m8524i3 = c5155q2.m8524i(c12438e3);
                        Object m8497O17 = c5155q2.m8497O();
                        if (m8524i3 || m8497O17 == c5112u) {
                            m8497O17 = new C5271I(9);
                            c5155q2.m8525i0(m8497O17);
                        }
                        c5155q2.m8539t();
                        InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) ((AbstractC5442i) m8497O17);
                        c5155q2.m8506Y(5004770);
                        boolean m8524i4 = c5155q2.m8524i(c12438e3);
                        Object m8497O18 = c5155q2.m8497O();
                        if (m8524i4 || m8497O18 == c5112u) {
                            m8497O18 = new C5271I(10);
                            c5155q2.m8525i0(m8497O18);
                        }
                        c5155q2.m8539t();
                        InterfaceC5042c interfaceC5042c7 = (InterfaceC5042c) ((AbstractC5442i) m8497O18);
                        c5155q2.m8506Y(-1746271574);
                        boolean m8524i5 = c5155q2.m8524i(context) | ((i22 > 131072 && c5155q2.m8524i(c5945m03)) || (i21 & 196608) == 131072);
                        Object m8497O19 = c5155q2.m8497O();
                        if (m8524i5 || m8497O19 == c5112u) {
                            m8497O19 = new C3510a(c5945m03, context, interfaceC5122Z21, false, 13);
                            c5945m05 = c5945m03;
                            interfaceC5122Z15 = interfaceC5122Z21;
                            c5155q2.m8525i0(m8497O19);
                        } else {
                            c5945m05 = c5945m03;
                            interfaceC5122Z15 = interfaceC5122Z21;
                        }
                        InterfaceC5042c interfaceC5042c8 = (InterfaceC5042c) m8497O19;
                        Object m413y7 = AbstractC0165m.m413y(5004770, c5155q2);
                        if (m413y7 == c5112u) {
                            m413y7 = new C4770F(25, interfaceC5122Z15);
                            c5155q2.m8525i0(m413y7);
                        }
                        c5155q2.m8539t();
                        AbstractC5944M.m9842c(str, interfaceC5042c6, interfaceC5042c7, interfaceC5042c8, (InterfaceC5040a) m413y7, c5155q2, 24582);
                        c5155q2.m8539t();
                        C5154p0 m8541v = c5155q2.m8541v();
                        if (m8541v != null) {
                            final int i23 = 1;
                            final InterfaceC7738q interfaceC7738q4 = interfaceC7738q3;
                            final C5945M0 c5945m06 = c5945m05;
                            m8541v.m8481f(new InterfaceC5044e() { // from class: a5.P
                                @Override // p186V6.InterfaceC5044e
                                /* renamed from: i */
                                public final Object mo3i(Object obj7, Object obj8) {
                                    switch (i23) {
                                        case 0:
                                            ((Integer) obj8).intValue();
                                            AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q4, c5945m06, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                            break;
                                        case 1:
                                            ((Integer) obj8).intValue();
                                            AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q4, c5945m06, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                            break;
                                        case 2:
                                            ((Integer) obj8).intValue();
                                            AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q4, c5945m06, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                            break;
                                        case 3:
                                            ((Integer) obj8).intValue();
                                            AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q4, c5945m06, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                            break;
                                        default:
                                            ((Integer) obj8).intValue();
                                            AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q4, c5945m06, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (i15 != 2) {
                        c5155q2.m8506Y(1550397466);
                        c5155q2.m8539t();
                        throw new C0907f();
                    }
                    Object m506g2 = AbstractC0203L.m506g(818233891, 1849434622, c5155q2);
                    if (m506g2 == c5112u) {
                        C12447k c12447k2 = C12447k.f52458a;
                        m506g2 = C12447k.m19680c();
                        c5155q2.m8525i0(m506g2);
                    }
                    String str2 = (String) m506g2;
                    c5155q2.m8539t();
                    C12447k c12447k3 = C12447k.f52458a;
                    c5155q2.m8506Y(5004770);
                    boolean m8524i6 = c5155q2.m8524i(c12447k3);
                    Object m8497O20 = c5155q2.m8497O();
                    if (m8524i6 || m8497O20 == c5112u) {
                        m8497O20 = new C5271I(11);
                        c5155q2.m8525i0(m8497O20);
                    }
                    c5155q2.m8539t();
                    InterfaceC5042c interfaceC5042c9 = (InterfaceC5042c) ((AbstractC5442i) m8497O20);
                    c5155q2.m8506Y(5004770);
                    boolean m8524i7 = c5155q2.m8524i(c12447k3);
                    Object m8497O21 = c5155q2.m8497O();
                    if (m8524i7 || m8497O21 == c5112u) {
                        m8497O21 = new C5271I(8);
                        c5155q2.m8525i0(m8497O21);
                    }
                    c5155q2.m8539t();
                    InterfaceC5042c interfaceC5042c10 = (InterfaceC5042c) ((AbstractC5442i) m8497O21);
                    c5155q2.m8506Y(-1633490746);
                    boolean z11 = (i22 > 131072 && c5155q2.m8524i(c5945m03)) || (i21 & 196608) == 131072;
                    Object m8497O22 = c5155q2.m8497O();
                    if (z11 || m8497O22 == c5112u) {
                        interfaceC5122Z16 = interfaceC5122Z21;
                        m8497O22 = new C0163k(c5945m03, 28, interfaceC5122Z16);
                        c5155q2.m8525i0(m8497O22);
                    } else {
                        interfaceC5122Z16 = interfaceC5122Z21;
                    }
                    InterfaceC5042c interfaceC5042c11 = (InterfaceC5042c) m8497O22;
                    Object m413y8 = AbstractC0165m.m413y(5004770, c5155q2);
                    if (m413y8 == c5112u) {
                        m413y8 = new C5959U(1, interfaceC5122Z16);
                        c5155q2.m8525i0(m413y8);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m413y8;
                    c5155q2.m8539t();
                    C5155q c5155q6 = c5155q2;
                    AbstractC5944M.m9842c(str2, interfaceC5042c9, interfaceC5042c10, interfaceC5042c11, interfaceC5040a, c5155q6, 24582);
                    c5155q6.m8539t();
                    C5154p0 m8541v2 = c5155q6.m8541v();
                    if (m8541v2 != null) {
                        final int i24 = 4;
                        final InterfaceC7738q interfaceC7738q5 = interfaceC7738q3;
                        m8541v2.m8481f(new InterfaceC5044e() { // from class: a5.P
                            @Override // p186V6.InterfaceC5044e
                            /* renamed from: i */
                            public final Object mo3i(Object obj7, Object obj8) {
                                switch (i24) {
                                    case 0:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q5, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    case 1:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q5, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    case 2:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q5, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    case 3:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q5, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    default:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q5, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        });
                        return;
                    }
                    return;
                }
                final InterfaceC7738q interfaceC7738q6 = interfaceC7738q3;
                c5155q2.m8506Y(1550427778);
                c5155q2.m8539t();
                c5155q2.m8506Y(1550434868);
                if (m9829s(interfaceC5122Z22)) {
                    if (c3679c.m6847i()) {
                        c5155q2.m8506Y(818877048);
                        c5155q2.m8506Y(-1633490746);
                        boolean z12 = (i22 > 131072 && c5155q2.m8524i(c5945m03)) || (i21 & 196608) == 131072;
                        Object m8497O23 = c5155q2.m8497O();
                        if (z12 || m8497O23 == c5112u) {
                            interfaceC5122Z14 = interfaceC5122Z22;
                            final int i25 = 2;
                            m8497O23 = new InterfaceC5040a() { // from class: a5.S
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    switch (i25) {
                                        case 0:
                                            AbstractC5927D0.m9831u(interfaceC5122Z14, false);
                                            c5945m03.m9851g();
                                            break;
                                        case 1:
                                            AbstractC5927D0.m9831u(interfaceC5122Z14, false);
                                            c5945m03.m9851g();
                                            break;
                                        default:
                                            interfaceC5122Z14.setValue(Boolean.FALSE);
                                            c5945m03.m9850f(false);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q2.m8525i0(m8497O23);
                        } else {
                            interfaceC5122Z14 = interfaceC5122Z22;
                        }
                        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O23;
                        Object m413y9 = AbstractC0165m.m413y(5004770, c5155q2);
                        if (m413y9 == c5112u) {
                            m413y9 = new C5959U(6, interfaceC5122Z14);
                            c5155q2.m8525i0(m413y9);
                        }
                        c5155q2.m8539t();
                        AbstractC3656a.m6799f(interfaceC5040a2, (InterfaceC5040a) m413y9, null, c5155q2, 48);
                        c5155q2.m8539t();
                    } else {
                        Object m506g3 = AbstractC0203L.m506g(819114849, 5004770, c5155q2);
                        if (m506g3 == c5112u) {
                            m506g3 = new C5959U(11, interfaceC5122Z22);
                            c5155q2.m8525i0(m506g3);
                        }
                        InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m506g3;
                        Object m413y10 = AbstractC0165m.m413y(5004770, c5155q2);
                        if (m413y10 == c5112u) {
                            m413y10 = new C5959U(13, interfaceC5122Z22);
                            c5155q2.m8525i0(m413y10);
                        }
                        c5155q2.m8539t();
                        AbstractC1965l.m4110d(interfaceC5040a3, (InterfaceC5040a) m413y10, null, c5155q2, 54);
                        c5155q2.m8539t();
                    }
                    c5155q2.m8539t();
                    C5154p0 m8541v3 = c5155q2.m8541v();
                    if (m8541v3 != null) {
                        final int i26 = 0;
                        m8541v3.m8481f(new InterfaceC5044e() { // from class: a5.P
                            @Override // p186V6.InterfaceC5044e
                            /* renamed from: i */
                            public final Object mo3i(Object obj7, Object obj8) {
                                switch (i26) {
                                    case 0:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    case 1:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    case 2:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    case 3:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    default:
                                        ((Integer) obj8).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj7, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        });
                        return;
                    }
                    return;
                }
                c5155q2.m8539t();
                InterfaceC3532w interfaceC3532w = (InterfaceC3532w) m8606z4.getValue();
                C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
                C5990j c5990j = c3531v != null ? (C5990j) c3531v.m6510a() : null;
                List list7 = (List) m8606z5.getValue();
                List m9832v3 = m9832v(m8606z);
                c5155q2.m8506Y(-1746271574);
                boolean m8520g4 = c5155q2.m8520g(m9832v3) | c5155q2.m8520g(c5990j) | c5155q2.m8520g(list7);
                Object m8497O24 = c5155q2.m8497O();
                if (m8520g4 || m8497O24 == c5112u) {
                    m8497O24 = m9801H(c5990j, (List) m8606z5.getValue(), m9832v(m8606z));
                    c5155q2.m8525i0(m8497O24);
                }
                List list8 = (List) m8497O24;
                c5155q2.m8539t();
                List m2332r1 = c5990j != null ? AbstractC1147p.m2332r1(EnumC6012u.f23897s) : !((List) m8606z7.getValue()).isEmpty() ? AbstractC1148q.m2345h0(EnumC6012u.f23893o, EnumC6012u.f23895q) : AbstractC4759u.m7871M(EnumC6012u.f23893o);
                List m9807N = m9807N(m9833w(interfaceC5122Z), m2332r1);
                Iterator it = EnumC6010t.m9884a().iterator();
                while (true) {
                    C1134c c1134c = (C1134c) it;
                    if (c1134c.hasNext()) {
                        obj = c1134c.next();
                        if (AbstractC5444k.m9023c(((EnumC6010t) obj).name(), m9834x(interfaceC5122Z27))) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                EnumC6010t enumC6010t2 = (EnumC6010t) obj;
                if (enumC6010t2 == null) {
                    enumC6010t2 = EnumC6010t.f23887n;
                }
                EnumC6010t enumC6010t3 = enumC6010t2;
                List list9 = (List) m8606z7.getValue();
                String str3 = (String) interfaceC5122Z25.getValue();
                String str4 = (String) interfaceC5122Z26.getValue();
                String str5 = (String) interfaceC5122Z28.getValue();
                c5155q2.m8506Y(-1224400529);
                boolean m8520g5 = c5155q2.m8520g(str4) | c5155q2.m8520g(c5990j) | c5155q2.m8520g(list8) | c5155q2.m8520g(list9) | c5155q2.m8520g(str3) | c5155q2.m8516e(enumC6010t3.ordinal()) | c5155q2.m8520g(str5);
                Object m8497O25 = c5155q2.m8497O();
                Object obj7 = m8497O25;
                if (m8520g5 || m8497O25 == c5112u) {
                    C3208b c3208b = EnumC6012u.f23897s;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC3487a.m6297A(AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(c3208b, 10)), 16));
                    Iterator it2 = c3208b.iterator();
                    while (true) {
                        C1134c c1134c2 = (C1134c) it2;
                        if (!c1134c2.hasNext()) {
                            c5155q2.m8525i0(linkedHashMap2);
                            obj7 = linkedHashMap2;
                            break;
                        }
                        Object next = c1134c2.next();
                        int ordinal = ((EnumC6012u) next).ordinal();
                        if (ordinal != 0) {
                            C1157z c1157z = C1157z.f3959m;
                            if (ordinal == 1) {
                                C1157z c1157z2 = c5990j != null ? c5990j.f23761b : null;
                                if (c1157z2 != null) {
                                    c1157z = c1157z2;
                                }
                                list2 = m9800G(c1157z);
                            } else if (ordinal == 2) {
                                C1157z c1157z3 = c5990j != null ? c5990j.f23762c : null;
                                if (c1157z3 != null) {
                                    c1157z = c1157z3;
                                }
                                list2 = m9800G(c1157z);
                            } else if (ordinal == 3) {
                                C1157z c1157z4 = c5990j != null ? c5990j.f23764e : null;
                                if (c1157z4 != null) {
                                    c1157z = c1157z4;
                                }
                                list2 = m9800G(c1157z);
                            } else if (ordinal == 4) {
                                list2 = m9802I(c5990j, (List) m8606z7.getValue());
                            } else {
                                if (ordinal != 5) {
                                    throw new C0907f();
                                }
                                C1157z c1157z5 = c5990j != null ? c5990j.f23766g : null;
                                if (c1157z5 != null) {
                                    c1157z = c1157z5;
                                }
                                list2 = m9800G(c1157z);
                            }
                        } else {
                            list2 = list8;
                        }
                        linkedHashMap2.put(next, m9805L(list2, (String) interfaceC5122Z25.getValue(), (String) interfaceC5122Z26.getValue(), (String) interfaceC5122Z28.getValue(), enumC6010t3));
                        it2 = it2;
                        list8 = list8;
                    }
                }
                Map map2 = (Map) obj7;
                c5155q2.m8539t();
                c5155q2.m8506Y(5004770);
                boolean m8520g6 = c5155q2.m8520g(map2);
                Object m8497O26 = c5155q2.m8497O();
                Object obj8 = m8497O26;
                if (m8520g6 || m8497O26 == c5112u) {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(AbstractC1125G.m2224c0(map2.size()));
                    for (Map.Entry entry : map2.entrySet()) {
                        linkedHashMap3.put(entry.getKey(), Integer.valueOf(((List) entry.getValue()).size()));
                    }
                    c5155q2.m8525i0(linkedHashMap3);
                    obj8 = linkedHashMap3;
                }
                Map map3 = (Map) obj8;
                c5155q2.m8539t();
                List list10 = (List) m8606z6.getValue();
                List m9832v4 = m9832v(m8606z);
                String str6 = (String) interfaceC5122Z25.getValue();
                String str7 = (String) interfaceC5122Z26.getValue();
                String str8 = (String) interfaceC5122Z28.getValue();
                boolean z13 = z8;
                c5155q2.m8506Y(-1224400529);
                boolean m8520g7 = c5155q2.m8520g(list10) | c5155q2.m8520g(c5990j) | c5155q2.m8520g(m9832v4) | c5155q2.m8520g(str6) | c5155q2.m8520g(str7) | c5155q2.m8516e(enumC6010t3.ordinal()) | c5155q2.m8520g(str8);
                Object m8497O27 = c5155q2.m8497O();
                if (m8520g7 || m8497O27 == c5112u) {
                    List list11 = (List) m8606z6.getValue();
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(AbstractC3487a.m6297A(AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list11, 10)), 16));
                    Iterator it3 = list11.iterator();
                    while (it3.hasNext()) {
                        C0827c c0827c = (C0827c) it3.next();
                        Iterator it4 = it3;
                        C0911j m9579W = AbstractC5779a.m9579W(AbstractC0855q.m1921b(c0827c.m1884b()), m9805L(m9803J(c0827c, c5990j, m9832v(m8606z)), (String) interfaceC5122Z25.getValue(), (String) interfaceC5122Z26.getValue(), (String) interfaceC5122Z28.getValue(), enumC6010t3));
                        linkedHashMap4.put(m9579W.m1986a(), m9579W.m1987b());
                        it3 = it4;
                    }
                    c5155q2.m8525i0(linkedHashMap4);
                    m8497O27 = linkedHashMap4;
                }
                Map map4 = (Map) m8497O27;
                c5155q2.m8539t();
                String str9 = (String) interfaceC5122Z17.getValue();
                c5155q2.m8506Y(5004770);
                boolean m8520g8 = c5155q2.m8520g(str9);
                Object m8497O28 = c5155q2.m8497O();
                if (m8520g8 || m8497O28 == c5112u) {
                    m8497O28 = AbstractC1147p.m2337w1(AbstractC7049p.m12369r1((String) interfaceC5122Z17.getValue(), new char[]{','}, 0, 6));
                    c5155q2.m8525i0(m8497O28);
                }
                Set set = (Set) m8497O28;
                c5155q2.m8539t();
                List list12 = (List) m8606z6.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj9 : list12) {
                    if (!set.contains(AbstractC0855q.m1921b(((C0827c) obj9).m1884b()))) {
                        arrayList.add(obj9);
                    }
                }
                Iterator it5 = m9807N.iterator();
                int i27 = 0;
                while (it5.hasNext()) {
                    Integer num = (Integer) map3.get((EnumC6012u) it5.next());
                    i27 += num != null ? num.intValue() : 0;
                }
                int size = arrayList.size();
                int i28 = 0;
                int i29 = 0;
                while (i28 < size) {
                    Object obj10 = arrayList.get(i28);
                    int i30 = i28 + 1;
                    List list13 = (List) map4.get(AbstractC0855q.m1921b(((C0827c) obj10).m1884b()));
                    i29 += list13 != null ? list13.size() : 0;
                    i28 = i30;
                }
                int i31 = i27 + i29;
                List list14 = (List) m8606z6.getValue();
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list14, 10));
                Iterator it6 = list14.iterator();
                while (it6.hasNext()) {
                    C0827c c0827c2 = (C0827c) it6.next();
                    Iterator it7 = it6;
                    String m1884b = c0827c2.m1884b();
                    C5990j c5990j2 = c5990j;
                    List list15 = (List) map4.get(AbstractC0855q.m1921b(c0827c2.m1884b()));
                    arrayList2.add(new C6006r(list15 != null ? list15.size() : 0, m1884b, !set.contains(AbstractC0855q.m1921b(c0827c2.m1884b()))));
                    it6 = it7;
                    c5990j = c5990j2;
                }
                C5990j c5990j3 = c5990j;
                c5155q2.m8506Y(5004770);
                boolean m8520g9 = c5155q2.m8520g(interfaceC5122Z17);
                Object m8497O29 = c5155q2.m8497O();
                if (m8520g9 || m8497O29 == c5112u) {
                    m8497O29 = new C4785j(21, interfaceC5122Z17);
                    c5155q2.m8525i0(m8497O29);
                }
                InterfaceC5042c interfaceC5042c12 = (InterfaceC5042c) m8497O29;
                Object m413y11 = AbstractC0165m.m413y(5004770, c5155q2);
                if (m413y11 == c5112u) {
                    m413y11 = new C4770F(23, interfaceC5122Z19);
                    c5155q2.m8525i0(m413y11);
                }
                c5155q2.m8539t();
                C6062z c6062z = new C6062z(arrayList2, interfaceC5042c12, (InterfaceC5040a) m413y11);
                Object[] objArr8 = new Object[0];
                c5155q2.m8506Y(1849434622);
                Object m8497O30 = c5155q2.m8497O();
                if (m8497O30 == c5112u) {
                    m8497O30 = new C4782g(15);
                    c5155q2.m8525i0(m8497O30);
                }
                c5155q2.m8539t();
                C5155q c5155q7 = c5155q2;
                InterfaceC5122Z interfaceC5122Z30 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr8, null, (InterfaceC5040a) m8497O30, c5155q7, 3072, 6);
                String str10 = (String) interfaceC5122Z30.getValue();
                c5155q7.m8506Y(5004770);
                boolean m8520g10 = c5155q7.m8520g(str10);
                Object m8497O31 = c5155q7.m8497O();
                if (m8520g10 || m8497O31 == c5112u) {
                    i16 = 0;
                    m8497O31 = AbstractC1147p.m2337w1(AbstractC7049p.m12369r1((String) interfaceC5122Z30.getValue(), new char[]{','}, 0, 6));
                    c5155q7.m8525i0(m8497O31);
                } else {
                    i16 = 0;
                }
                Set set2 = (Set) m8497O31;
                c5155q7.m8539t();
                Object[] objArr9 = new Object[i16];
                c5155q7.m8506Y(1849434622);
                Object m8497O32 = c5155q7.m8497O();
                if (m8497O32 == c5112u) {
                    m8497O32 = new C4782g(16);
                    c5155q7.m8525i0(m8497O32);
                }
                c5155q7.m8539t();
                InterfaceC5122Z interfaceC5122Z31 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr9, null, (InterfaceC5040a) m8497O32, c5155q7, 3072, 6);
                Object[] objArr10 = new Object[0];
                c5155q7.m8506Y(1849434622);
                Object m8497O33 = c5155q7.m8497O();
                if (m8497O33 == c5112u) {
                    m8497O33 = new C4782g(17);
                    c5155q7.m8525i0(m8497O33);
                }
                c5155q7.m8539t();
                Object[] objArr11 = new Object[0];
                c5155q7.m8506Y(1849434622);
                Object m8497O34 = c5155q7.m8497O();
                if (m8497O34 == c5112u) {
                    m8497O34 = new C4782g(18);
                    c5155q7.m8525i0(m8497O34);
                }
                c5155q7.m8539t();
                InterfaceC5122Z interfaceC5122Z32 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr11, null, (InterfaceC5040a) m8497O34, c5155q7, 3072, 6);
                c5155q7.m8506Y(1849434622);
                Object m8497O35 = c5155q7.m8497O();
                if (m8497O35 == c5112u) {
                    m8497O35 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q7.m8525i0(m8497O35);
                }
                InterfaceC5122Z interfaceC5122Z33 = (InterfaceC5122Z) m8497O35;
                Object m413y12 = AbstractC0165m.m413y(1849434622, c5155q7);
                if (m413y12 == c5112u) {
                    m413y12 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q7.m8525i0(m413y12);
                }
                InterfaceC5122Z interfaceC5122Z34 = (InterfaceC5122Z) m413y12;
                c5155q7.m8539t();
                Iterator it8 = list6.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it8.next();
                    int i32 = ((C3366c2) obj2).f12134a;
                    Integer num2 = (Integer) interfaceC5122Z32.getValue();
                    if (num2 != null && i32 == num2.intValue()) {
                        break;
                    }
                }
                C3366c2 c3366c2 = (C3366c2) obj2;
                Iterator it9 = list.iterator();
                while (true) {
                    if (!it9.hasNext()) {
                        c3356a2 = null;
                        break;
                    }
                    ?? next2 = it9.next();
                    if (AbstractC5444k.m9023c(((C3356a2) next2).m5989a(), (String) interfaceC5122Z34.getValue())) {
                        c3356a2 = next2;
                        break;
                    }
                }
                C3356a2 c3356a23 = c3356a2;
                Integer num3 = (Integer) interfaceC5122Z32.getValue();
                c5155q7.m8506Y(5004770);
                boolean m8520g11 = c5155q7.m8520g(num3);
                Object m8497O36 = c5155q7.m8497O();
                if (m8520g11 || m8497O36 == c5112u) {
                    m8497O36 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q7.m8525i0(m8497O36);
                }
                c5155q7.m8539t();
                Integer num4 = (Integer) interfaceC5122Z32.getValue();
                String m9823m = m9823m((InterfaceC5122Z) m8497O36);
                c5155q7.m8506Y(-1633490746);
                boolean m8520g12 = c5155q7.m8520g(num4) | c5155q7.m8520g(m9823m);
                Object m8497O37 = c5155q7.m8497O();
                if (m8520g12 || m8497O37 == c5112u) {
                    m8497O37 = AbstractC5157r.m8562Q(0);
                    c5155q7.m8525i0(m8497O37);
                }
                c5155q7.m8539t();
                Integer num5 = (Integer) interfaceC5122Z32.getValue();
                c5155q7.m8506Y(-1633490746);
                boolean m8520g13 = c5155q7.m8520g(interfaceC5122Z32) | c5155q7.m8524i(c3366c2);
                Object m8497O38 = c5155q7.m8497O();
                if (m8520g13 || m8497O38 == c5112u) {
                    m8497O38 = new C5995l0(c3366c2, interfaceC5122Z32, null);
                    c5155q7.m8525i0(m8497O38);
                }
                c5155q7.m8539t();
                AbstractC5157r.m8586h(num5, c3366c2, (InterfaceC5044e) m8497O38, c5155q7);
                String str11 = (String) interfaceC5122Z34.getValue();
                c5155q7.m8506Y(-1633490746);
                boolean m8524i8 = c5155q7.m8524i(c3356a23);
                Object m8497O39 = c5155q7.m8497O();
                if (m8524i8 || m8497O39 == c5112u) {
                    obj3 = null;
                    m8497O39 = new C5997m0(c3356a23, interfaceC5122Z34, null);
                    c5155q7.m8525i0(m8497O39);
                } else {
                    obj3 = null;
                }
                c5155q7.m8539t();
                AbstractC5157r.m8586h(str11, c3356a23, (InterfaceC5044e) m8497O39, c5155q7);
                C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q7);
                c5155q7.m8506Y(1550615621);
                if (!m9822l(interfaceC5122Z33) || c3366c2 == null) {
                    map = map4;
                    interfaceC5122Z2 = interfaceC5122Z34;
                    c5155q3 = c5155q7;
                    obj4 = obj3;
                    interfaceC5122Z3 = interfaceC5122Z17;
                    i17 = i22;
                    c5112u2 = c5112u;
                    interfaceC5122Z4 = interfaceC5122Z19;
                    list3 = m2332r1;
                    enumC6010t = enumC6010t3;
                    interfaceC5122Z5 = interfaceC5122Z21;
                    c3356a22 = c3356a23;
                    context2 = context;
                    z10 = z13;
                    interfaceC5122Z6 = interfaceC5122Z;
                } else {
                    String str12 = "Every saved episode of " + c3366c2.f12135b + " goes from this device, along with any MP4 copies in the Downloads folder. Your watch progress is untouched.";
                    c5155q7.m8506Y(-1224400529);
                    boolean m8524i9 = c5155q7.m8524i(c3366c2) | c5155q7.m8524i(context) | c5155q7.m8520g(interfaceC5122Z32);
                    Object m8497O40 = c5155q7.m8497O();
                    if (m8524i9 || m8497O40 == c5112u) {
                        context3 = context;
                        m8497O40 = new C4789n(c3366c2, context3, interfaceC5122Z33, interfaceC5122Z32, 1);
                        interfaceC5122Z13 = interfaceC5122Z33;
                        c5155q7.m8525i0(m8497O40);
                    } else {
                        context3 = context;
                        interfaceC5122Z13 = interfaceC5122Z33;
                    }
                    InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O40;
                    Object m413y13 = AbstractC0165m.m413y(5004770, c5155q7);
                    if (m413y13 == c5112u) {
                        m413y13 = new C4770F(24, interfaceC5122Z13);
                        c5155q7.m8525i0(m413y13);
                    }
                    c5155q7.m8539t();
                    c5112u2 = c5112u;
                    interfaceC5122Z4 = interfaceC5122Z19;
                    map = map4;
                    list3 = m2332r1;
                    enumC6010t = enumC6010t3;
                    interfaceC5122Z5 = interfaceC5122Z21;
                    interfaceC5122Z2 = interfaceC5122Z34;
                    c3356a22 = c3356a23;
                    context2 = context3;
                    interfaceC5122Z3 = interfaceC5122Z17;
                    i17 = i22;
                    obj4 = null;
                    z10 = z13;
                    interfaceC5122Z6 = interfaceC5122Z;
                    AbstractC4582z.m7604c("Remove downloads", "Remove all episodes?", str12, "Remove all", interfaceC5040a4, (InterfaceC5040a) m413y13, null, null, false, false, null, c5155q, 199734, 1984);
                    c5155q3 = c5155q;
                }
                c5155q3.m8539t();
                c5155q3.m8506Y(1550639587);
                if (c3356a22 != null) {
                    String str13 = c3356a22.m5990b().m6086n() + " · Episode " + c3356a22.m5990b().m6078f() + " goes from this device, along with its MP4 copy in Downloads when one exists. Your watch progress is untouched.";
                    c5155q3.m8506Y(-1746271574);
                    boolean m8524i10 = c5155q3.m8524i(context2) | c5155q3.m8524i(c3356a22);
                    Object m8497O41 = c5155q3.m8497O();
                    if (m8524i10) {
                        c5112u4 = c5112u2;
                    } else {
                        c5112u4 = c5112u2;
                        if (m8497O41 != c5112u4) {
                            interfaceC5122Z12 = interfaceC5122Z2;
                            InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O41;
                            m413y6 = AbstractC0165m.m413y(5004770, c5155q3);
                            if (m413y6 == c5112u4) {
                                m413y6 = new C4770F(26, interfaceC5122Z12);
                                c5155q3.m8525i0(m413y6);
                            }
                            c5155q3.m8539t();
                            c5112u3 = c5112u4;
                            AbstractC4582z.m7604c("Remove download", "Remove this episode?", str13, "Remove episode", interfaceC5040a5, (InterfaceC5040a) m413y6, null, null, false, false, null, c5155q, 199734, 1984);
                            c5155q3 = c5155q;
                        }
                    }
                    interfaceC5122Z12 = interfaceC5122Z2;
                    m8497O41 = new C4784i(context2, c3356a22, interfaceC5122Z12, 1);
                    c5155q3.m8525i0(m8497O41);
                    InterfaceC5040a interfaceC5040a52 = (InterfaceC5040a) m8497O41;
                    m413y6 = AbstractC0165m.m413y(5004770, c5155q3);
                    if (m413y6 == c5112u4) {
                    }
                    c5155q3.m8539t();
                    c5112u3 = c5112u4;
                    AbstractC4582z.m7604c("Remove download", "Remove this episode?", str13, "Remove episode", interfaceC5040a52, (InterfaceC5040a) m413y6, null, null, false, false, null, c5155q, 199734, 1984);
                    c5155q3 = c5155q;
                } else {
                    c5112u3 = c5112u2;
                }
                c5155q3.m8539t();
                c5155q3.m8506Y(1550663218);
                if (m9824n(interfaceC5122Z4)) {
                    c5155q3.m8506Y(-1633490746);
                    InterfaceC5122Z interfaceC5122Z35 = interfaceC5122Z3;
                    boolean m8520g14 = c5155q3.m8520g(interfaceC5122Z35);
                    Object m8497O42 = c5155q3.m8497O();
                    if (m8520g14 || m8497O42 == c5112u3) {
                        interfaceC5122Z11 = interfaceC5122Z4;
                        m8497O42 = new C3874d1(interfaceC5122Z35, interfaceC5122Z11, 7);
                        c5155q3.m8525i0(m8497O42);
                    } else {
                        interfaceC5122Z11 = interfaceC5122Z4;
                    }
                    InterfaceC5042c interfaceC5042c13 = (InterfaceC5042c) m8497O42;
                    Object m413y14 = AbstractC0165m.m413y(5004770, c5155q3);
                    if (m413y14 == c5112u3) {
                        m413y14 = new C4770F(27, interfaceC5122Z11);
                        c5155q3.m8525i0(m413y14);
                    }
                    c5155q3.m8539t();
                    AbstractC3780G1.m7037q(3126, 16, (InterfaceC5040a) m413y14, interfaceC5042c13, c5155q, "New list", "Create", null);
                    c5155q3 = c5155q;
                }
                c5155q3.m8539t();
                String m9826p = m9826p(interfaceC5122Z20);
                c5155q3.m8506Y(1550678742);
                if (m9826p == null) {
                    interfaceC5122Z7 = interfaceC5122Z20;
                } else {
                    Iterator it10 = ((List) m8606z6.getValue()).iterator();
                    while (true) {
                        if (it10.hasNext()) {
                            obj5 = it10.next();
                            if (AbstractC5444k.m9023c(AbstractC0855q.m1921b(((C0827c) obj5).m1884b()), AbstractC0855q.m1921b(m9826p))) {
                                break;
                            }
                        } else {
                            obj5 = obj4;
                            break;
                        }
                    }
                    C0827c c0827c3 = (C0827c) obj5;
                    c5155q3.m8506Y(1550681929);
                    if (c0827c3 == null) {
                        m9827q(interfaceC5122Z20);
                        interfaceC5122Z7 = interfaceC5122Z20;
                    } else {
                        c5155q3.m8506Y(5004770);
                        Object m8497O43 = c5155q3.m8497O();
                        if (m8497O43 == c5112u3) {
                            interfaceC5122Z7 = interfaceC5122Z20;
                            m8497O43 = new C4770F(28, interfaceC5122Z7);
                            c5155q3.m8525i0(m8497O43);
                        } else {
                            interfaceC5122Z7 = interfaceC5122Z20;
                        }
                        c5155q3.m8539t();
                        C0825b c0825b = C0827c.Companion;
                        AbstractC3780G1.m7036p(c0827c3, (InterfaceC5040a) m8497O43, c5155q3, 56);
                    }
                    c5155q3.m8539t();
                }
                c5155q3.m8539t();
                c5155q3.m8506Y(1550693828);
                if (((Boolean) interfaceC5122Z23.getValue()).booleanValue() && c3679c.m6847i()) {
                    InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) m8606z4.getValue();
                    List m9832v5 = m9832v(m8606z);
                    c5155q3.m8506Y(-1633490746);
                    boolean z14 = (i21 & 112) == 32;
                    Object m8497O44 = c5155q3.m8497O();
                    if (z14 || m8497O44 == c5112u3) {
                        interfaceC5122Z10 = interfaceC5122Z23;
                        m8497O44 = new C3927o(7, interfaceC5042c2, interfaceC5122Z10);
                        c5155q3.m8525i0(m8497O44);
                    } else {
                        interfaceC5122Z10 = interfaceC5122Z23;
                    }
                    InterfaceC5042c interfaceC5042c14 = (InterfaceC5042c) m8497O44;
                    c5155q3.m8539t();
                    c5155q3.m8506Y(-1633490746);
                    boolean z15 = (i21 & 896) == 256;
                    Object m8497O45 = c5155q3.m8497O();
                    if (z15 || m8497O45 == c5112u3) {
                        interfaceC5042c5 = interfaceC5042c3;
                        m8497O45 = new C3927o(8, interfaceC5042c5, interfaceC5122Z10);
                        c5155q3.m8525i0(m8497O45);
                    } else {
                        interfaceC5042c5 = interfaceC5042c3;
                    }
                    InterfaceC5042c interfaceC5042c15 = (InterfaceC5042c) m8497O45;
                    c5155q3.m8539t();
                    c5155q3.m8506Y(5004770);
                    int i33 = i17;
                    boolean z16 = (i33 > 131072 && c5155q3.m8524i(c5945m03)) || (i21 & 196608) == 131072;
                    Object m8497O46 = c5155q3.m8497O();
                    if (z16 || m8497O46 == c5112u3) {
                        m8497O46 = new C5952Q(c5945m03, 0);
                        c5155q3.m8525i0(m8497O46);
                    }
                    InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O46;
                    c5155q3.m8539t();
                    c5155q3.m8506Y(-1633490746);
                    boolean z17 = (i33 > 131072 && c5155q3.m8524i(c5945m03)) || (i21 & 196608) == 131072;
                    Object m8497O47 = c5155q3.m8497O();
                    if (z17 || m8497O47 == c5112u3) {
                        final int i34 = 0;
                        m8497O47 = new InterfaceC5040a() { // from class: a5.S
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i34) {
                                    case 0:
                                        AbstractC5927D0.m9831u(interfaceC5122Z10, false);
                                        c5945m03.m9851g();
                                        break;
                                    case 1:
                                        AbstractC5927D0.m9831u(interfaceC5122Z10, false);
                                        c5945m03.m9851g();
                                        break;
                                    default:
                                        interfaceC5122Z10.setValue(Boolean.FALSE);
                                        c5945m03.m9850f(false);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q3.m8525i0(m8497O47);
                    }
                    InterfaceC5040a interfaceC5040a7 = (InterfaceC5040a) m8497O47;
                    Object m413y15 = AbstractC0165m.m413y(-1633490746, c5155q3);
                    if (m413y15 == c5112u3) {
                        m413y15 = new C6022z(interfaceC5122Z10, interfaceC5122Z24, 1);
                        c5155q3.m8525i0(m413y15);
                    }
                    c5155q3.m8539t();
                    AbstractC5852a.m9677p(interfaceC3532w2, m9832v5, interfaceC5042c14, interfaceC5042c15, interfaceC5040a6, interfaceC5040a7, (InterfaceC5040a) m413y15, c5155q3, 1572864);
                    c5155q3.m8539t();
                    C5154p0 m8541v4 = c5155q3.m8541v();
                    if (m8541v4 != null) {
                        final int i35 = 2;
                        final InterfaceC5042c interfaceC5042c16 = interfaceC5042c5;
                        m8541v4.m8481f(new InterfaceC5044e() { // from class: a5.P
                            @Override // p186V6.InterfaceC5044e
                            /* renamed from: i */
                            public final Object mo3i(Object obj72, Object obj82) {
                                switch (i35) {
                                    case 0:
                                        ((Integer) obj82).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c16, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    case 1:
                                        ((Integer) obj82).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c16, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    case 2:
                                        ((Integer) obj82).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c16, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    case 3:
                                        ((Integer) obj82).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c16, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                    default:
                                        ((Integer) obj82).intValue();
                                        AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c16, interfaceC5042c4, interfaceC7738q6, c5945m03, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        });
                        return;
                    }
                    return;
                }
                int i36 = i17;
                c5155q3.m8539t();
                c5155q3.m8506Y(1550710532);
                if (((Boolean) interfaceC5122Z23.getValue()).booleanValue()) {
                    InterfaceC3532w interfaceC3532w3 = (InterfaceC3532w) m8606z4.getValue();
                    List m9832v6 = m9832v(m8606z);
                    c5155q3.m8506Y(-1633490746);
                    boolean z18 = (i21 & 112) == 32;
                    Object m8497O48 = c5155q3.m8497O();
                    if (z18 || m8497O48 == c5112u3) {
                        m8497O48 = new C3927o(9, interfaceC5042c2, interfaceC5122Z23);
                        c5155q3.m8525i0(m8497O48);
                    }
                    InterfaceC5042c interfaceC5042c17 = (InterfaceC5042c) m8497O48;
                    Object m413y16 = AbstractC0165m.m413y(-1633490746, c5155q3);
                    if (m413y16 == c5112u3) {
                        interfaceC5122Z9 = interfaceC5122Z22;
                        m413y16 = new C6022z(interfaceC5122Z23, interfaceC5122Z9, 2);
                        c5155q3.m8525i0(m413y16);
                    } else {
                        interfaceC5122Z9 = interfaceC5122Z22;
                    }
                    InterfaceC5040a interfaceC5040a8 = (InterfaceC5040a) m413y16;
                    c5155q3.m8539t();
                    c5155q3.m8506Y(5004770);
                    boolean z19 = (i36 > 131072 && c5155q3.m8524i(c5945m03)) || (i21 & 196608) == 131072;
                    Object m8497O49 = c5155q3.m8497O();
                    if (z19 || m8497O49 == c5112u3) {
                        m8497O49 = new C5952Q(c5945m03, 1);
                        c5155q3.m8525i0(m8497O49);
                    }
                    InterfaceC5040a interfaceC5040a9 = (InterfaceC5040a) m8497O49;
                    c5155q3.m8539t();
                    c5155q3.m8506Y(-1633490746);
                    boolean z20 = (i36 > 131072 && c5155q3.m8524i(c5945m03)) || (i21 & 196608) == 131072;
                    Object m8497O50 = c5155q3.m8497O();
                    if (z20 || m8497O50 == c5112u3) {
                        final int i37 = 1;
                        m8497O50 = new InterfaceC5040a() { // from class: a5.S
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i37) {
                                    case 0:
                                        AbstractC5927D0.m9831u(interfaceC5122Z23, false);
                                        c5945m03.m9851g();
                                        break;
                                    case 1:
                                        AbstractC5927D0.m9831u(interfaceC5122Z23, false);
                                        c5945m03.m9851g();
                                        break;
                                    default:
                                        interfaceC5122Z23.setValue(Boolean.FALSE);
                                        c5945m03.m9850f(false);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q3.m8525i0(m8497O50);
                    }
                    InterfaceC5040a interfaceC5040a10 = (InterfaceC5040a) m8497O50;
                    Object m413y17 = AbstractC0165m.m413y(5004770, c5155q3);
                    if (m413y17 == c5112u3) {
                        m413y17 = new C4770F(29, interfaceC5122Z23);
                        c5155q3.m8525i0(m413y17);
                    }
                    c5155q3.m8539t();
                    interfaceC5122Z8 = interfaceC5122Z9;
                    m9836z(interfaceC3532w3, m9832v6, interfaceC5042c17, interfaceC5040a8, interfaceC5040a9, interfaceC5040a10, (InterfaceC5040a) m413y17, c5155q3, 1575936);
                } else {
                    interfaceC5122Z8 = interfaceC5122Z22;
                }
                C5155q c5155q8 = c5155q3;
                c5155q8.m8539t();
                boolean z21 = z10;
                AbstractC4397n2.m7496a(interfaceC7738q6, AbstractC6929b.m12224b(540656130, new C6001o0(c3679c, z21, m8606z4, interfaceC5122Z23, 1), c5155q8), null, null, null, 0, AbstractC7501g.m13016e(c5155q8), 0L, null, AbstractC6929b.m12224b(-448092723, new C6021y0(c5945m03, m8606z10, m974a, c3679c, z21, list3, m9807N, map3, interfaceC5122Z6, interfaceC5122Z25, interfaceC5122Z26, enumC6010t, interfaceC5122Z27, interfaceC5122Z28, i31, c6062z, m8606z4, m8606z, arrayList, c5990j3, map2, set2, interfaceC5122Z30, interfaceC5042c, map, interfaceC5122Z18, interfaceC5122Z31, interfaceC5042c2, interfaceC5042c3, interfaceC5122Z5, interfaceC5122Z8, c10257p, interfaceC5122Z23, interfaceC5122Z24, interfaceC5122Z7), c5155q), c5155q, ((i21 >> 12) & 14) | 805306416, 444);
                interfaceC7738q2 = interfaceC7738q6;
                c5945m04 = c5945m03;
            } else {
                c5155q4.m8500S();
                c5945m04 = c5945m0;
            }
            C5154p0 m8541v5 = c5155q.m8541v();
            if (m8541v5 != null) {
                final int i38 = 3;
                m8541v5.m8481f(new InterfaceC5044e() { // from class: a5.P
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj72, Object obj82) {
                        switch (i38) {
                            case 0:
                                ((Integer) obj82).intValue();
                                AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q2, c5945m04, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                break;
                            case 1:
                                ((Integer) obj82).intValue();
                                AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q2, c5945m04, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                break;
                            case 2:
                                ((Integer) obj82).intValue();
                                AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q2, c5945m04, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                break;
                            case 3:
                                ((Integer) obj82).intValue();
                                AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q2, c5945m04, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                break;
                            default:
                                ((Integer) obj82).intValue();
                                AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC7738q2, c5945m04, (C5155q) obj72, AbstractC5157r.m8587h0(i8 | 1), i9);
                                break;
                        }
                        return C0900B.f3255a;
                    }
                });
                return;
            }
            return;
        }
        interfaceC7738q2 = interfaceC7738q;
        if ((i8 & 196608) == 0) {
        }
        i11 = i19;
        if ((i11 & 73875) == 73874) {
        }
        c5155q4.m8502U();
        if ((i8 & 1) != 0) {
        }
        if (i20 == 0) {
        }
        if ((i9 & 32) == 0) {
        }
        c5155q2.m8537r();
        context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.m10279c());
        C3679c c3679c2 = (C3679c) c5155q2.m8530l(AbstractC3682f.m6851d());
        C12438e c12438e4 = C12438e.f52436a;
        InterfaceC5122Z m8606z22 = AbstractC5157r.m8606z(C12438e.f52441f, c5155q2);
        C12447k c12447k4 = C12447k.f52458a;
        InterfaceC5122Z m8606z32 = AbstractC5157r.m8606z(C12447k.f52466i, c5155q2);
        InterfaceC5122Z m8606z42 = AbstractC5157r.m8606z(c5945m02.f23521d, c5155q2);
        C0812O c0812o3 = C0812O.f2913a;
        m8606z = AbstractC5157r.m8606z(C0812O.f2922j, c5155q2);
        List m9832v7 = m9832v(m8606z);
        c5155q2.m8506Y(5004770);
        m8520g = c5155q2.m8520g(m9832v7);
        m8497O = c5155q2.m8497O();
        c5112u = C5145l.f20694a;
        if (!m8520g) {
        }
        List m9832v22 = m9832v(m8606z);
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(AbstractC3487a.m6297A(AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m9832v22, i13)), 16));
        while (r6.hasNext()) {
        }
        c5155q2.m8525i0(linkedHashMap5);
        m8497O = linkedHashMap5;
        c5155q2.m8539t();
        C0812O c0812o22 = C0812O.f2913a;
        InterfaceC5122Z m8606z52 = AbstractC5157r.m8606z(C0812O.f2924l, c5155q2);
        C0853p c0853p2 = C0853p.f3034a;
        InterfaceC5122Z m8606z62 = AbstractC5157r.m8606z(C0853p.m1907e(), c5155q2);
        C0814Q c0814q2 = C0814Q.f2940a;
        InterfaceC5122Z m8606z72 = AbstractC5157r.m8606z(C0814Q.m1869c(), c5155q2);
        Object[] objArr12 = new Object[0];
        c5155q2.m8506Y(1849434622);
        m8497O2 = c5155q2.m8497O();
        if (m8497O2 == c5112u) {
        }
        c5155q2.m8539t();
        c5945m03 = c5945m02;
        int i212 = i11;
        InterfaceC5122Z interfaceC5122Z172 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr12, null, (InterfaceC5040a) m8497O2, c5155q2, 3072, 6);
        Object[] objArr22 = new Object[0];
        c5155q2.m8506Y(1849434622);
        m8497O3 = c5155q2.m8497O();
        if (m8497O3 == c5112u) {
        }
        c5155q2.m8539t();
        InterfaceC5122Z interfaceC5122Z182 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr22, null, (InterfaceC5040a) m8497O3, c5155q2, 3072, 6);
        c5155q2.m8506Y(1849434622);
        m8497O4 = c5155q2.m8497O();
        if (m8497O4 == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z192 = (InterfaceC5122Z) m8497O4;
        m413y = AbstractC0165m.m413y(1849434622, c5155q2);
        if (m413y == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z202 = (InterfaceC5122Z) m413y;
        c5155q2.m8539t();
        InterfaceC5122Z m8606z82 = AbstractC5157r.m8606z(C3467y0.f12539a.m6270k(context), c5155q2);
        C3355a1 c3355a12 = C3355a1.f12085a;
        InterfaceC5122Z m8606z92 = AbstractC5157r.m8606z(c3355a12.m5982d(context), c5155q2);
        AbstractC5157r.m8606z(c3355a12.m5988q(context), c5155q2);
        List list42 = (List) m8606z82.getValue();
        List list52 = (List) m8606z92.getValue();
        c5155q2.m8506Y(-1633490746);
        m8520g2 = c5155q2.m8520g(list42) | c5155q2.m8520g(list52);
        m8497O5 = c5155q2.m8497O();
        if (!m8520g2) {
        }
        m8497O5 = AbstractC12295c.m19510E((List) m8606z82.getValue(), (List) m8606z92.getValue());
        c5155q2.m8525i0(m8497O5);
        list = (List) m8497O5;
        c5155q2.m8539t();
        c5155q2.m8506Y(5004770);
        m8520g3 = c5155q2.m8520g(list);
        m8497O6 = c5155q2.m8497O();
        if (!m8520g3) {
        }
        m8497O6 = AbstractC12295c.m19512G(list);
        c5155q2.m8525i0(m8497O6);
        List list62 = (List) m8497O6;
        c5155q2.m8539t();
        InterfaceC5122Z m8606z102 = AbstractC5157r.m8606z(c5945m03.m9849e(), c5155q2);
        c5155q2.m8506Y(1849434622);
        m8497O7 = c5155q2.m8497O();
        if (m8497O7 == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z212 = (InterfaceC5122Z) m8497O7;
        m413y2 = AbstractC0165m.m413y(1849434622, c5155q2);
        if (m413y2 == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z222 = (InterfaceC5122Z) m413y2;
        m413y3 = AbstractC0165m.m413y(1849434622, c5155q2);
        if (m413y3 == c5112u) {
        }
        final InterfaceC5122Z interfaceC5122Z232 = (InterfaceC5122Z) m413y3;
        m413y4 = AbstractC0165m.m413y(1849434622, c5155q2);
        if (m413y4 == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z242 = (InterfaceC5122Z) m413y4;
        m413y5 = AbstractC0165m.m413y(1849434622, c5155q2);
        if (m413y5 == c5112u) {
        }
        C10257p c10257p2 = (C10257p) m413y5;
        c5155q2.m8539t();
        Object[] objArr32 = new Object[0];
        c5155q2.m8506Y(1849434622);
        m8497O8 = c5155q2.m8497O();
        if (m8497O8 == c5112u) {
        }
        c5155q2.m8539t();
        interfaceC5122Z = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr32, null, (InterfaceC5040a) m8497O8, c5155q2, 3072, 6);
        Object[] objArr42 = new Object[0];
        c5155q2.m8506Y(1849434622);
        m8497O9 = c5155q2.m8497O();
        if (m8497O9 == c5112u) {
        }
        c5155q2.m8539t();
        InterfaceC5122Z interfaceC5122Z252 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr42, null, (InterfaceC5040a) m8497O9, c5155q2, 3072, 6);
        Object[] objArr52 = new Object[0];
        c5155q2.m8506Y(1849434622);
        m8497O10 = c5155q2.m8497O();
        if (m8497O10 == c5112u) {
        }
        c5155q2.m8539t();
        InterfaceC5122Z interfaceC5122Z262 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr52, null, (InterfaceC5040a) m8497O10, c5155q2, 3072, 6);
        Object[] objArr62 = new Object[0];
        c5155q2.m8506Y(1849434622);
        m8497O11 = c5155q2.m8497O();
        if (m8497O11 == c5112u) {
        }
        c5155q2.m8539t();
        InterfaceC5122Z interfaceC5122Z272 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr62, null, (InterfaceC5040a) m8497O11, c5155q2, 3072, 6);
        Object[] objArr72 = new Object[0];
        c5155q2.m8506Y(1849434622);
        m8497O12 = c5155q2.m8497O();
        if (m8497O12 == c5112u) {
        }
        c5155q2.m8539t();
        InterfaceC5122Z interfaceC5122Z282 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr72, null, (InterfaceC5040a) m8497O12, c5155q2, 3072, 6);
        c5155q2.m8506Y(1849434622);
        m8497O13 = c5155q2.m8497O();
        if (m8497O13 == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z292 = (InterfaceC5122Z) m8497O13;
        c5155q2.m8539t();
        C1670H c1670h2 = new C1670H(2);
        c5155q2.m8506Y(-1633490746);
        m8524i = c5155q2.m8524i(context);
        m8497O14 = c5155q2.m8497O();
        if (!m8524i) {
        }
        m8497O14 = new C5267G1(context, interfaceC5122Z292, 1);
        c5155q2.m8525i0(m8497O14);
        c5155q2.m8539t();
        C6922j m6382Y2 = AbstractC3488b.m6382Y(c1670h2, (InterfaceC5042c) m8497O14, c5155q2, 0);
        c5155q2.m8506Y(-1746271574);
        m8524i2 = c5155q2.m8524i(context) | c5155q2.m8524i(m6382Y2);
        m8497O15 = c5155q2.m8497O();
        if (!m8524i2) {
        }
        m8497O15 = new C5957T(context, m6382Y2, interfaceC5122Z292, 0);
        c5155q2.m8525i0(m8497O15);
        c5155q2.m8539t();
        if (m9821k(m8606z22) == null) {
        }
        Boolean valueOf2 = Boolean.valueOf(z8);
        c5155q2.m8506Y(-1746271574);
        boolean m8522h2 = c5155q2.m8522h(z8) | c5155q2.m8520g(interfaceC5122Z);
        int i222 = (458752 & i212) ^ 196608;
        z9 = m8522h2 | ((i222 <= 131072 && c5155q2.m8524i(c5945m03)) || (i212 & 196608) == 131072);
        m8497O16 = c5155q2.m8497O();
        if (!z9) {
        }
        m8497O16 = new C5993k0(z8, c5945m03, interfaceC5122Z, null);
        c5155q2.m8525i0(m8497O16);
        c5155q2.m8539t();
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O16, c5155q2, valueOf2);
        EnumC12436d m9828r2 = m9828r(interfaceC5122Z212);
        if (m9828r2 != null) {
        }
        if (i15 == -1) {
        }
    }

    /* renamed from: k */
    public static final String m9821k(InterfaceC5122Z interfaceC5122Z) {
        return (String) interfaceC5122Z.getValue();
    }

    /* renamed from: l */
    public static final boolean m9822l(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: m */
    public static final String m9823m(InterfaceC5122Z interfaceC5122Z) {
        return (String) interfaceC5122Z.getValue();
    }

    /* renamed from: n */
    public static final boolean m9824n(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: o */
    public static final boolean m9825o(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: p */
    public static final String m9826p(InterfaceC5122Z interfaceC5122Z) {
        return (String) interfaceC5122Z.getValue();
    }

    /* renamed from: q */
    public static final void m9827q(InterfaceC5122Z interfaceC5122Z) {
        interfaceC5122Z.setValue(null);
    }

    /* renamed from: r */
    public static final EnumC12436d m9828r(InterfaceC5122Z interfaceC5122Z) {
        return (EnumC12436d) interfaceC5122Z.getValue();
    }

    /* renamed from: s */
    public static final boolean m9829s(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: t */
    public static final void m9830t(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        interfaceC5122Z.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: u */
    public static final void m9831u(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        interfaceC5122Z.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: v */
    public static final List m9832v(InterfaceC5122Z interfaceC5122Z) {
        return (List) interfaceC5122Z.getValue();
    }

    /* renamed from: w */
    public static final String m9833w(InterfaceC5122Z interfaceC5122Z) {
        return (String) interfaceC5122Z.getValue();
    }

    /* renamed from: x */
    public static final String m9834x(InterfaceC5122Z interfaceC5122Z) {
        return (String) interfaceC5122Z.getValue();
    }

    /* renamed from: y */
    public static final void m9835y(String str, String str2, Boolean bool, InterfaceC5040a interfaceC5040a, C1471x c1471x, C5155q c5155q, int i8, int i9) {
        int i10;
        C1471x c1471x2;
        int i11;
        C1471x c1471x3;
        C1471x c1471x4;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(999110593);
        if ((i8 & 6) == 0) {
            i10 = i8 | (c5155q2.m8520g(str) ? 4 : 2);
        } else {
            i10 = i8;
        }
        int i12 = i10 | (c5155q2.m8520g(str2) ? 32 : 16) | (c5155q2.m8520g(bool) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024);
        int i13 = i9 & 16;
        if (i13 != 0) {
            i11 = i12 | 24576;
            c1471x2 = c1471x;
        } else {
            c1471x2 = c1471x;
            i11 = i12 | (c5155q2.m8524i(c1471x2) ? 16384 : 8192);
        }
        if ((i11 & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c1471x4 = c1471x2;
        } else {
            C1471x c1471x5 = i13 != 0 ? null : c1471x2;
            C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), c3679c.m6840b(), 4);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f812g, C7723b.f31609w, c5155q2, 54);
            int i14 = c5155q2.f20740P;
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
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i15 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, layoutWeightElement);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            int i16 = i11;
            AbstractC4237E3.m7395b(str, null, 0L, 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16146g, c5155q, (i11 & 14) | 196608, 0, 65502);
            AbstractC4237E3.m7395b(str2, null, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16154o, c5155q, (i16 >> 3) & 14, 0, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8506Y(178121003);
            if (c1471x5 != null) {
                C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                C1471x c1471x6 = c1471x5;
                AbstractC4362g2.m7470e(c1471x6, AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3265a(), 0.0f, c5155q2, 6, 4), false, null, m6858c.m6860b(AbstractC4233E.m7393h(c5155q2)), null, AbstractC6000o.f23816i, c5155q, ((i16 >> 12) & 14) | 805306368, 492);
                c1471x3 = c1471x6;
                c5155q2 = c5155q;
            } else {
                c1471x3 = c1471x5;
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(178138083);
            if (interfaceC5040a != null && bool != null) {
                C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
                AbstractC4362g2.m7470e(interfaceC5040a, AbstractC3692p.m6856a(c7735n, m6858c2, AbstractC1523g.m3265a(), 0.0f, c5155q2, 6, 4), false, null, m6858c2.m6860b(AbstractC4233E.m7393h(c5155q2)), null, AbstractC6929b.m12224b(-556793164, new C3933p0(7, bool), c5155q2), c5155q, 805306368 | ((i16 >> 9) & 14), 492);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            c1471x4 = c1471x3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3864b1(str, str2, bool, interfaceC5040a, c1471x4, i8, i9);
        }
    }

    /* renamed from: z */
    public static final void m9836z(final InterfaceC3532w interfaceC3532w, final List list, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, C5155q c5155q, final int i8) {
        EnumC12436d m19628b;
        InterfaceC5122Z interfaceC5122Z;
        C5990j c5990j;
        C5990j c5990j2;
        c5155q.m8509a0(1996920489);
        int i9 = i8 | (c5155q.m8520g(interfaceC3532w) ? 4 : 2) | (c5155q.m8524i(list) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a2) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5040a3) ? 131072 : 65536);
        if ((599187 & i9) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Viewer viewer = null;
            C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
            if (c3531v != null && (c5990j2 = (C5990j) c3531v.f12820a) != null) {
                viewer = c5990j2.f23760a;
            }
            Viewer viewer2 = viewer;
            if (c3531v == null || (c5990j = (C5990j) c3531v.f12820a) == null) {
                EnumC12436d.f52427n.getClass();
                m19628b = C12387i.m19628b();
            } else {
                m19628b = c5990j.f23767h;
            }
            String str = m19628b != null ? m19628b.f52431m : "your account";
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            Object[] objArr = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C4782g(24);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O2, c5155q, 3072, 6);
            C11633D0 m15009J = AbstractC8970b.m15009J(c5155q);
            c5155q.m8506Y(-809760237);
            if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                String m8443n = AbstractC5147m.m8443n("Log out of ", str, "?");
                String str2 = "This device stops syncing with " + str + ", and the lists and progress it brought here leave with it. Your watchlist, custom lists and downloads made on this device stay. Sign in again any time to bring the rest back.";
                c5155q.m8506Y(-1633490746);
                boolean z8 = (i9 & 458752) == 131072;
                Object m8497O3 = c5155q.m8497O();
                if (z8 || m8497O3 == c5112u) {
                    interfaceC5122Z = interfaceC5122Z2;
                    m8497O3 = new C4771G(interfaceC5040a3, interfaceC5122Z, 3);
                    c5155q.m8525i0(m8497O3);
                } else {
                    interfaceC5122Z = interfaceC5122Z2;
                }
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O3;
                Object m507h = AbstractC0203L.m507h(5004770, c5155q, false);
                if (m507h == c5112u) {
                    m507h = new C5959U(0, interfaceC5122Z);
                    c5155q.m8525i0(m507h);
                }
                c5155q.m8536q(false);
                AbstractC4582z.m7604c("Log out", m8443n, str2, "Log out", interfaceC5040a5, (InterfaceC5040a) m507h, null, null, false, false, null, c5155q, 199686, 1984);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i10 = 0;
                    m8541v.f20721d = new InterfaceC5044e(interfaceC3532w, list, interfaceC5042c, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, i8, i10) { // from class: a5.V

                        /* renamed from: m */
                        public final /* synthetic */ int f23598m;

                        /* renamed from: n */
                        public final /* synthetic */ InterfaceC3532w f23599n;

                        /* renamed from: o */
                        public final /* synthetic */ List f23600o;

                        /* renamed from: p */
                        public final /* synthetic */ InterfaceC5042c f23601p;

                        /* renamed from: q */
                        public final /* synthetic */ InterfaceC5040a f23602q;

                        /* renamed from: r */
                        public final /* synthetic */ InterfaceC5040a f23603r;

                        /* renamed from: s */
                        public final /* synthetic */ InterfaceC5040a f23604s;

                        /* renamed from: t */
                        public final /* synthetic */ InterfaceC5040a f23605t;

                        {
                            this.f23598m = i10;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            switch (this.f23598m) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(1575937);
                                    InterfaceC5040a interfaceC5040a6 = this.f23604s;
                                    InterfaceC5040a interfaceC5040a7 = this.f23605t;
                                    AbstractC5927D0.m9836z(this.f23599n, this.f23600o, this.f23601p, this.f23602q, this.f23603r, interfaceC5040a6, interfaceC5040a7, (C5155q) obj, m8587h0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(1575937);
                                    InterfaceC5040a interfaceC5040a8 = this.f23604s;
                                    InterfaceC5040a interfaceC5040a9 = this.f23605t;
                                    AbstractC5927D0.m9836z(this.f23599n, this.f23600o, this.f23601p, this.f23602q, this.f23603r, interfaceC5040a8, interfaceC5040a9, (C5155q) obj, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            AbstractC4582z.m7608g(interfaceC5040a4, null, false, null, null, m15009J, AbstractC6929b.m12224b(1318005900, new C4998n(viewer2, m19628b, list, interfaceC5040a2, interfaceC5040a4, interfaceC3532w, interfaceC5042c, interfaceC5040a, interfaceC5122Z3, interfaceC5122Z2), c5155q), c5155q, 1572870, 30);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i11 = 1;
            m8541v2.f20721d = new InterfaceC5044e(interfaceC3532w, list, interfaceC5042c, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, i8, i11) { // from class: a5.V

                /* renamed from: m */
                public final /* synthetic */ int f23598m;

                /* renamed from: n */
                public final /* synthetic */ InterfaceC3532w f23599n;

                /* renamed from: o */
                public final /* synthetic */ List f23600o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f23601p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5040a f23602q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5040a f23603r;

                /* renamed from: s */
                public final /* synthetic */ InterfaceC5040a f23604s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5040a f23605t;

                {
                    this.f23598m = i11;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    switch (this.f23598m) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(1575937);
                            InterfaceC5040a interfaceC5040a6 = this.f23604s;
                            InterfaceC5040a interfaceC5040a7 = this.f23605t;
                            AbstractC5927D0.m9836z(this.f23599n, this.f23600o, this.f23601p, this.f23602q, this.f23603r, interfaceC5040a6, interfaceC5040a7, (C5155q) obj, m8587h0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(1575937);
                            InterfaceC5040a interfaceC5040a8 = this.f23604s;
                            InterfaceC5040a interfaceC5040a9 = this.f23605t;
                            AbstractC5927D0.m9836z(this.f23599n, this.f23600o, this.f23601p, this.f23602q, this.f23603r, interfaceC5040a8, interfaceC5040a9, (C5155q) obj, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }
}
