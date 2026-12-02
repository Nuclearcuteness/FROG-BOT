package p300i5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.data.model.Category;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0265x0;
import p008B.C0269z0;
import p029D2.C0562c;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.C1554K;
import p085J7.AbstractC1965l;
import p091K4.C1995A1;
import p100L4.C2880c2;
import p100L4.C2917m;
import p100L4.EnumC2956z;
import p117N4.EnumC3170a;
import p119N6.C3208b;
import p121O0.AbstractC3225m;
import p121O0.C3220h;
import p125O4.C3332U2;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p141Q4.C3695s;
import p150R4.C3760B1;
import p150R4.C3872d;
import p150R4.C3885f2;
import p150R4.C3915l2;
import p150R4.C3974x1;
import p159S4.AbstractC4069E1;
import p159S4.C4079I;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4416r1;
import p162T.C4231D2;
import p162T.C4266K2;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p180V0.C4871t;
import p184V4.C4989k;
import p184V4.C5005p0;
import p184V4.C5018t1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5128c0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5354h1;
import p193W4.C5370l1;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p228a5.C5967Y;
import p228a5.C5983f0;
import p235b1.C6307i;
import p239b5.C6365P;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6946B;
import p264e5.C6971Q;
import p273f5.C7201F1;
import p273f5.C7217N;
import p282g5.AbstractC7504j;
import p290h4.C7566A;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.AbstractC9300h2;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11411A;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11434m;
import p408v0.C11436o;
import p408v0.C11442u;
import p442z0.AbstractC12295c;

/* renamed from: i5.O3 */
/* loaded from: classes3.dex */
public abstract class AbstractC7937O3 {

    /* renamed from: b */
    public static final float f33127b;

    /* renamed from: d */
    public static final float f33129d;

    /* renamed from: e */
    public static final C1522f f33130e;

    /* renamed from: i */
    public static final float f33134i;

    /* renamed from: a */
    public static final float f33126a = 600;

    /* renamed from: c */
    public static final float f33128c = 300;

    /* renamed from: f */
    public static final float f33131f = 84;

    /* renamed from: g */
    public static final long f33132g = C10548x.m17061c(0.13f, C10548x.f44717e);

    /* renamed from: h */
    public static final float f33133h = 40;

    /* renamed from: j */
    public static final float f33135j = 56;

    static {
        float f8 = 420;
        f33127b = f8;
        f33129d = f8;
        float f9 = 10;
        f33130e = AbstractC1523g.m3266b(f9);
        f33134i = f9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x05a7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13551a(C0183B c0183b, List list, C7946P3 c7946p3, String str, InterfaceC5040a interfaceC5040a, Long l8, InterfaceC5042c interfaceC5042c, Boolean bool, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, C8001V5 c8001v5, InterfaceC5040a interfaceC5040a4, InterfaceC5042c interfaceC5042c3, C5155q c5155q, int i8) {
        String str2;
        int i9;
        boolean z8;
        C5112U c5112u;
        boolean z9;
        String str3;
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        C5155q c5155q2;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(1766413216);
        int i11 = (i8 & 48) == 0 ? i8 | (c5155q3.m8524i(list) ? 32 : 16) : i8;
        if ((i8 & 384) == 0) {
            i11 |= c5155q3.m8520g(c7946p3) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            str2 = str;
            i11 |= c5155q3.m8520g(str2) ? 2048 : 1024;
        } else {
            str2 = str;
        }
        if ((i8 & 24576) == 0) {
            i11 |= c5155q3.m8524i(interfaceC5040a) ? 16384 : 8192;
        }
        if ((i8 & 196608) == 0) {
            i11 |= c5155q3.m8520g(l8) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i11 |= c5155q3.m8524i(interfaceC5042c) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i11 |= c5155q3.m8520g(bool) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i11 |= c5155q3.m8524i(interfaceC5042c2) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i11 |= c5155q3.m8524i(interfaceC5040a2) ? 536870912 : 268435456;
        }
        int i12 = i11;
        int i13 = (c5155q3.m8524i(interfaceC5040a3) ? 4 : 2) | (c5155q3.m8524i(c8001v5) ? 32 : 16) | (c5155q3.m8524i(interfaceC5040a4) ? 256 : 128) | (c5155q3.m8524i(interfaceC5042c3) ? 2048 : 1024);
        if ((i12 & 306783377) == 306783376 && (i13 & 1171) == 1170 && c5155q3.m8487E()) {
            c5155q3.m8500S();
        } else {
            AbstractC4537L.m7586d(6, 2, c5155q3, null, "Subtitle track");
            if (list.isEmpty()) {
                c5155q3.m8506Y(1277471627);
                i9 = i13;
                AbstractC4582z.m7610i(str2, null, null, c5155q3, (i12 >> 9) & 14, 6);
                c5155q3.m8536q(false);
            } else {
                i9 = i13;
                c5155q3.m8506Y(1277538959);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C8184o3 c8184o3 = (C8184o3) it.next();
                    AbstractC4537L.m7583a(c8184o3.f34925a, c8184o3.f34926b, c8184o3.f34928d, null, null, null, false, false, null, c5155q, 100663296, 760);
                    c5155q3 = c5155q;
                }
                c5155q3.m8536q(false);
            }
            c5155q3.m8506Y(1011051927);
            C5112U c5112u2 = C5145l.f20694a;
            if (c7946p3 == null) {
                c5112u = c5112u2;
                z8 = false;
            } else {
                String m8428G = c7946p3.f33178d ? "Fetching both tracks…" : AbstractC5147m.m8428G(c7946p3.f33176b, " on top of ", c7946p3.f33177c);
                boolean z13 = c7946p3.f33175a;
                c5155q3.m8506Y(5004770);
                boolean m8520g = c5155q3.m8520g(c7946p3);
                Object m8497O = c5155q3.m8497O();
                if (m8520g || m8497O == c5112u2) {
                    m8497O = new C5370l1(13, c7946p3);
                    c5155q3.m8525i0(m8497O);
                }
                z8 = false;
                c5155q3.m8536q(false);
                c5112u = c5112u2;
                AbstractC4554b0.m7599e("Show signs too", z13, (InterfaceC5042c) m8497O, null, m8428G, false, c5155q, 6, 40);
                c5155q3 = c5155q;
            }
            c5155q3.m8536q(z8);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10350z0, c5155q3);
            AbstractC4537L.m7586d(6, 2, c5155q3, null, "Timing and size");
            c5155q3.m8506Y(1011085079);
            if (l8 == null) {
                i10 = 5004770;
                z11 = false;
            } else {
                long longValue = l8.longValue();
                String m13566p = m13566p(longValue);
                c5155q3.m8506Y(-1633490746);
                int i14 = i12 & 3670016;
                boolean m8518f = (i14 == 1048576) | c5155q3.m8518f(longValue);
                Object m8497O2 = c5155q3.m8497O();
                if (m8518f || m8497O2 == c5112u) {
                    z9 = false;
                    m8497O2 = new C7858G3(interfaceC5042c, longValue, 0 == true ? 1 : 0);
                    c5155q3.m8525i0(m8497O2);
                } else {
                    z9 = false;
                }
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O2;
                c5155q3.m8536q(z9);
                c5155q3.m8506Y(-1633490746);
                boolean m8518f2 = (i14 == 1048576) | c5155q3.m8518f(longValue);
                Object m8497O3 = c5155q3.m8497O();
                if (m8518f2 || m8497O3 == c5112u) {
                    m8497O3 = new C7858G3(interfaceC5042c, longValue, 1);
                    c5155q3.m8525i0(m8497O3);
                }
                InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O3;
                c5155q3.m8536q(false);
                m13554d("Delay", m13566p, "Show subtitles 0.25 seconds earlier", "Show subtitles 0.25 seconds later", interfaceC5040a5, interfaceC5040a6, longValue > -30000, longValue < 30000, c5155q, 3462);
                c5155q3 = c5155q;
                C7729h c7729h = C7723b.f31609w;
                C7735n c7735n = C7735n.f31624m;
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q3, 48);
                int i15 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n = c5155q3.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, c7735n);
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
                if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i15))) {
                    AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
                if (longValue == 0) {
                    str3 = "Subtitles play as the provider timed them.";
                } else {
                    C9528m0 c9528m0 = C3332U2.f11977a;
                    str3 = C3332U2.f11980d ? "Measured for this stream — its subtitles were cut for a different encode." : longValue > 0 ? "Subtitles are held back." : "Subtitles run ahead.";
                }
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                AbstractC4537L.m7584b(0, 0, c5155q3, AbstractC6075a.m10201l(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 0.0f, 7, 7), str3);
                c5155q3.m8506Y(-1939510881);
                if (longValue != 0) {
                    i10 = 5004770;
                    c5155q3.m8506Y(5004770);
                    boolean z14 = i14 == 1048576;
                    Object m8497O4 = c5155q3.m8497O();
                    if (z14 || m8497O4 == c5112u) {
                        m8497O4 = new C3974x1(interfaceC5042c, 22);
                        c5155q3.m8525i0(m8497O4);
                    }
                    InterfaceC5040a interfaceC5040a7 = (InterfaceC5040a) m8497O4;
                    z10 = false;
                    c5155q3.m8536q(false);
                    AbstractC4582z.m7615n(6, 28, interfaceC5040a7, c5155q3, null, "Reset", false, false);
                } else {
                    z10 = false;
                    i10 = 5004770;
                }
                c5155q3.m8536q(z10);
                c5155q3.m8536q(true);
                c5155q3.m8506Y(1011130333);
                if (bool != null) {
                    boolean booleanValue = bool.booleanValue();
                    AbstractC4554b0.m7599e("Keep across episodes", booleanValue, interfaceC5042c2, null, booleanValue ? "Saved for every episode in this season" : "Each episode uses its own provider timing", false, c5155q, ((i12 >> 18) & 896) | 6, 40);
                    c5155q3 = c5155q;
                }
                z11 = false;
                c5155q3.m8536q(false);
            }
            c5155q3.m8536q(z11);
            String valueOf = String.valueOf(((C2917m) m8606z.getValue()).m5215b());
            c5155q3.m8506Y(i10);
            boolean m8520g2 = c5155q3.m8520g(m8606z);
            Object m8497O5 = c5155q3.m8497O();
            if (m8520g2 || m8497O5 == c5112u) {
                m8497O5 = new C6946B(25, m8606z);
                c5155q3.m8525i0(m8497O5);
            }
            InterfaceC5040a interfaceC5040a8 = (InterfaceC5040a) m8497O5;
            boolean m16445I = AbstractC10303E.m16445I(c5155q3, false, i10, m8606z);
            Object m8497O6 = c5155q3.m8497O();
            if (m16445I || m8497O6 == c5112u) {
                m8497O6 = new C6946B(26, m8606z);
                c5155q3.m8525i0(m8497O6);
            }
            InterfaceC5040a interfaceC5040a9 = (InterfaceC5040a) m8497O6;
            c5155q3.m8536q(false);
            m13554d("Text size", valueOf, "Smaller subtitles", "Larger subtitles", interfaceC5040a8, interfaceC5040a9, ((C2917m) m8606z.getValue()).m5215b() > 0, ((C2917m) m8606z.getValue()).m5215b() < 100, c5155q, 3462);
            C5155q c5155q4 = c5155q;
            c5155q4.m8506Y(1011176113);
            if (c8001v5.f33551a) {
                AbstractC4537L.m7586d(6, 2, c5155q4, null, "Sync to a line");
                AbstractC4554b0.m7596b("Capture line", null, "Press as a line should appear, then pick which one it was", null, interfaceC5040a4, false, false, false, false, null, null, null, c5155q, ((i9 << 6) & 57344) | 390, 0, 8170);
                c5155q4 = c5155q;
                if (c8001v5.f33552b) {
                    c5155q4.m8506Y(1011185516);
                    AbstractC4537L.m7584b(6, 2, c5155q4, null, "Reading the subtitle file…");
                    c5155q4.m8536q(false);
                } else if (c8001v5.f33553c != null) {
                    c5155q4.m8506Y(1011188428);
                    AbstractC4582z.m7610i(c8001v5.f33553c, null, null, c5155q4, 0, 6);
                    c5155q4.m8536q(false);
                } else if (c8001v5.f33554d == null || !c8001v5.f33555e.isEmpty()) {
                    if (c8001v5.f33555e.isEmpty()) {
                        z12 = false;
                        c5155q4.m8506Y(1282836642);
                        c5155q4.m8536q(false);
                    } else {
                        c5155q4.m8506Y(1282347183);
                        AbstractC4537L.m7584b(6, 2, c5155q4, null, "Which line should have been showing?");
                        for (C7992U5 c7992u5 : c8001v5.f33555e) {
                            String str4 = c7992u5.f33515b;
                            String m13566p2 = m13566p(c7992u5.f33516c);
                            c5155q4.m8506Y(-1633490746);
                            boolean m8520g3 = ((i9 & 7168) == 2048) | c5155q4.m8520g(c7992u5);
                            Object m8497O7 = c5155q4.m8497O();
                            if (m8520g3 || m8497O7 == c5112u) {
                                m8497O7 = new C6971Q(interfaceC5042c3, 13, c7992u5);
                                c5155q4.m8525i0(m8497O7);
                            }
                            c5155q4.m8536q(false);
                            AbstractC4537L.m7583a(str4, false, (InterfaceC5040a) m8497O7, null, m13566p2, null, false, false, null, c5155q, 100663344, 744);
                            c5155q4 = c5155q;
                        }
                        z12 = false;
                        c5155q4.m8536q(false);
                    }
                    c5155q4.m8536q(z12);
                    AbstractC4537L.m7586d(6, 2, c5155q4, null, "Appearance");
                    AbstractC4554b0.m7596b("Caption appearance", null, "Font, colour, background and position", null, interfaceC5040a, false, false, false, false, null, null, null, c5155q, (i12 & 57344) | 390, 0, 8170);
                    c5155q2 = c5155q;
                    if (interfaceC5040a2 == null || interfaceC5040a3 != null) {
                        AbstractC4537L.m7586d(6, 2, c5155q2, null, "Add subtitles");
                        c5155q2.m8506Y(1011225006);
                        if (interfaceC5040a3 != null) {
                            AbstractC4554b0.m7596b("Search OpenSubtitles", null, "Uses a free OpenSubtitles account", null, interfaceC5040a3, false, false, false, false, null, null, null, c5155q2, 390, 0, 8170);
                            c5155q2 = c5155q2;
                        }
                        c5155q2.m8536q(false);
                        if (interfaceC5040a2 != null) {
                            AbstractC4554b0.m7596b("Import subtitle file", null, "SRT, VTT, ASS, SSA and TTML from this device", null, interfaceC5040a2, false, false, false, false, null, null, null, c5155q, 390, 0, 8170);
                        }
                    }
                } else {
                    c5155q4.m8506Y(1011193066);
                    AbstractC4537L.m7584b(0, 2, c5155q4, null, AbstractC1965l.m4113g(EnumC3170a.f11410c0, new Object[0], null, 6).m5556e(null));
                    c5155q4.m8536q(false);
                }
            }
            z12 = false;
            c5155q4.m8536q(z12);
            AbstractC4537L.m7586d(6, 2, c5155q4, null, "Appearance");
            AbstractC4554b0.m7596b("Caption appearance", null, "Font, colour, background and position", null, interfaceC5040a, false, false, false, false, null, null, null, c5155q, (i12 & 57344) | 390, 0, 8170);
            c5155q2 = c5155q;
            if (interfaceC5040a2 == null) {
            }
            AbstractC4537L.m7586d(6, 2, c5155q2, null, "Add subtitles");
            c5155q2.m8506Y(1011225006);
            if (interfaceC5040a3 != null) {
            }
            c5155q2.m8536q(false);
            if (interfaceC5040a2 != null) {
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5967Y(c0183b, list, c7946p3, str, interfaceC5040a, l8, interfaceC5042c, bool, interfaceC5042c2, interfaceC5040a2, interfaceC5040a3, c8001v5, interfaceC5040a4, interfaceC5042c3, i8);
        }
    }

    /* renamed from: b */
    public static final void m13552b(String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8, int i9) {
        InterfaceC7738q interfaceC7738q2;
        int i10;
        String str3;
        InterfaceC7738q interfaceC7738q3;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(999564523);
        int i11 = i8 | (c5155q2.m8520g(str) ? 4 : 2) | (c5155q2.m8520g(str2) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128);
        int i12 = i9 & 8;
        if (i12 != 0) {
            i10 = i11 | 3072;
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i10 = i11 | (c5155q2.m8520g(interfaceC7738q2) ? 2048 : 1024);
        }
        if ((i10 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            str3 = str2;
            interfaceC7738q3 = interfaceC7738q2;
        } else {
            C7735n c7735n = C7735n.f31624m;
            if (i12 != 0) {
                interfaceC7738q2 = c7735n;
            }
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i13 = c5155q2.f20740P;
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
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i14 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, layoutWeightElement);
            c5155q2.m8513c0();
            int i15 = i10;
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M m6723a = C3617M.m6723a(((C4272L3) c5155q2.m8530l(c5115v0)).f16154o, 0L, 0L, null, null, AbstractC3488b.m6367H(1.8d), null, null, 0, 0L, null, 16777087);
            C4871t c4871t = C4871t.f19471r;
            InterfaceC7738q interfaceC7738q4 = interfaceC7738q2;
            AbstractC4237E3.m7395b("NOW PLAYING", null, AbstractC8164m3.f34811e, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, m6723a, c5155q, 196614, 0, 65498);
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 0.0f, 3, 0.0f, 0.0f, 13), AbstractC7504j.m13028f(c5155q), 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16147h, c5155q, (i15 & 14) | 196656, 0, 65496);
            c5155q.m8536q(true);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            str3 = str2;
            AbstractC4362g2.m7468c(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6079e.m10221l(interfaceC7738q4, 40), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 0, 4), false, m6858c.m6866h(AbstractC4362g2.m7474i(c5155q)), AbstractC6929b.m12224b(370864138, new C3885f2(m6858c, str3, 1), c5155q), c5155q, ((i15 >> 6) & 14) | 196608, 20);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            AbstractC4582z.m7616o(0, 3, c5155q2, null);
            interfaceC7738q3 = interfaceC7738q4;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3915l2(str, str3, interfaceC5040a, interfaceC7738q3, i8, i9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r7v6, types: [i0.q] */
    /* JADX WARN: Type inference failed for: r9v0, types: [W.q] */
    /* renamed from: c */
    public static final void m13553c(C11428g c11428g, String str, InterfaceC5040a interfaceC5040a, boolean z8, float f8, C5155q c5155q, int i8) {
        int i9;
        InterfaceC7738q interfaceC7738q;
        InterfaceC7738q interfaceC7738q2;
        ?? r3;
        C7735n c7735n;
        long j8;
        C5155q c5155q2;
        ?? r9 = c5155q;
        r9.m8509a0(-1668087276);
        if ((i8 & 6) == 0) {
            i9 = (r9.m8520g(c11428g) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= r9.m8520g(str) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= r9.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= r9.m8522h(z8) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= r9.m8514d(f8) ? 16384 : 8192;
        }
        int i10 = i9;
        if ((i10 & 9363) == 9362 && r9.m8487E()) {
            r9.m8500S();
            c5155q2 = r9;
        } else {
            boolean m6847i = ((C3679c) r9.m8530l(AbstractC3682f.f13371a)).m6847i();
            C3693q m6858c = AbstractC3692p.m6858c(r9);
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n2, f8);
            r9.m8506Y(-1009056267);
            if (m6847i) {
                interfaceC7738q = m10221l;
                interfaceC7738q2 = AbstractC3692p.m6856a(c7735n2, m6858c, f33130e, 0.0f, r9, 390, 4);
            } else {
                interfaceC7738q = m10221l;
                interfaceC7738q2 = c7735n2;
            }
            r9.m8536q(false);
            InterfaceC7738q mo483j = interfaceC7738q.mo483j(interfaceC7738q2);
            C1522f c1522f = f33130e;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(mo483j, c1522f);
            r9.m8506Y(-1009052363);
            if (m6847i) {
                c7735n = c7735n2;
                r3 = 0;
            } else {
                r3 = 0;
                c7735n = c7735n2;
                c7735n2 = AbstractC3692p.m6856a(c7735n2, m6858c, c1522f, 0.0f, r9, 390, 4);
            }
            r9.m8536q(r3);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC6065a.m10176b(m16047N.mo483j(c7735n2), m6858c.m6859a(AbstractC3692p.f13404a), AbstractC10513V.f44630a), z8, null, new C3220h(r3), interfaceC5040a, 2);
            r9.m8506Y(5004770);
            boolean z9 = (i10 & 112) == 32;
            Object m8497O = r9.m8497O();
            if (z9 || m8497O == C5145l.f20694a) {
                m8497O = new C1995A1(str, 22);
                r9.m8525i0(m8497O);
            }
            r9.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10179e, false, (InterfaceC5042c) m8497O);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i11 = r9.f20740P;
            InterfaceC5142j0 m8533n = r9.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(r9, m5612a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            r9.m8513c0();
            if (r9.f20739O) {
                r9.m8532m(c1388j);
            } else {
                r9.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, r9, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, r9, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (r9.f20739O || !AbstractC5444k.m9023c(r9.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, r9, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, r9, m13360c);
            if (z8) {
                r9.m8506Y(650025586);
                j8 = AbstractC7504j.m13028f(r9);
            } else {
                r9.m8506Y(650026205);
                j8 = AbstractC7504j.m13023a(r9).f30955h;
            }
            r9.m8536q(false);
            AbstractC4239F0.m7398b(c11428g, null, AbstractC6079e.m10221l(c7735n, 20), m6858c.m6864f(j8), r9, (i10 & 14) | 432, 0);
            C5155q c5155q3 = r9;
            c5155q3.m8536q(true);
            c5155q2 = c5155q3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3760B1(c11428g, str, interfaceC5040a, z8, f8, i8);
        }
    }

    /* renamed from: d */
    public static final void m13554d(String str, String str2, String str3, String str4, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, boolean z8, boolean z9, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1158366123);
        int i9 = i8 | (c5155q2.m8520g(str2) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q2.m8524i(interfaceC5040a2) ? 131072 : 65536) | (c5155q2.m8522h(z8) ? 1048576 : 524288) | (c5155q2.m8522h(z9) ? 8388608 : 4194304);
        if ((i9 & 4793491) == 4793490 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            float f8 = ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6847i() ? 44 : 40;
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 4, 1);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(6), C7723b.f31609w, c5155q2, 54);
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
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(c5115v0)).f16150k;
            C4871t c4871t = C4871t.f19469p;
            long m13028f = AbstractC7504j.m13028f(c5155q2);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4237E3.m7395b(str, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), m13028f, 0L, c4871t, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q, 196614, 3072, 57304);
            C11428g c11428g = AbstractC7972S3.f33320h;
            if (c11428g == null) {
                C11427f c11427f = new C11427f("Filled.Remove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i11 = AbstractC11418H.f48460a;
                C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new C11436o(19.0f, 13.0f));
                arrayList.add(new C11434m(5.0f));
                arrayList.add(new C11411A(-2.0f));
                arrayList.add(new C11442u(14.0f));
                arrayList.add(new C11411A(2.0f));
                arrayList.add(C11432k.f48571c);
                C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
                c11428g = c11427f.m18651b();
                AbstractC7972S3.f33320h = c11428g;
            }
            int i12 = i9 >> 3;
            int i13 = i9 >> 9;
            m13553c(c11428g, str3, interfaceC5040a, z8, f8, c5155q, 48 | ((i9 >> 6) & 896) | (i13 & 7168));
            InterfaceC7738q m10199j2 = AbstractC6075a.m10199j(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10227r(AbstractC6079e.m10216g(c7735n, f8), f33131f, 0.0f, 2), f33130e), C10548x.m17061c(0.06f, C10548x.f44717e), AbstractC10513V.f44630a), 8, 0.0f, 2);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10199j2);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            AbstractC4237E3.m7395b(str2, null, AbstractC7504j.m13028f(c5155q), 0L, C4871t.f19470q, null, 0L, null, 0L, 0, false, 1, 0, null, C3617M.m6723a(((C4272L3) c5155q.m8530l(c5115v0)).f16152m, 0L, 0L, null, null, 0L, null, null, 0, 0L, null, 16777151), c5155q, (i12 & 14) | 196608, 3072, 57306);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            m13553c(AbstractC5427e.m8933q(), str4, interfaceC5040a2, z9, f8, c5155q2, 48 | (i13 & 896) | ((i9 >> 12) & 7168));
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7217N(str, str2, str3, str4, interfaceC5040a, interfaceC5040a2, z8, z9, i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0229  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13555e(final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final boolean z8, final List list, C7946P3 c7946p3, String str, Long l8, InterfaceC5042c interfaceC5042c, Boolean bool, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a3, InterfaceC5040a interfaceC5040a4, C8001V5 c8001v5, InterfaceC5040a interfaceC5040a5, InterfaceC5042c interfaceC5042c3, C5155q c5155q, final int i8, final int i9, final int i10) {
        final C7946P3 c7946p32;
        int i11;
        int i12;
        final InterfaceC5042c interfaceC5042c4;
        int i13;
        Boolean bool2;
        int i14;
        InterfaceC5042c interfaceC5042c5;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        String m5556e;
        InterfaceC5042c interfaceC5042c6;
        InterfaceC5040a interfaceC5040a6;
        C7946P3 c7946p33;
        final InterfaceC5042c interfaceC5042c7;
        int i24;
        final InterfaceC5042c interfaceC5042c8;
        final Long l9;
        final InterfaceC5040a interfaceC5040a7;
        final C8001V5 c8001v52;
        final InterfaceC5040a interfaceC5040a8;
        final Boolean bool3;
        final InterfaceC5040a interfaceC5040a9;
        final String str2;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        AbstractC5444k.m9028h(interfaceC5040a2, "onCaptionAppearance");
        c5155q.m8509a0(1703630123);
        int i25 = i8 | (c5155q.m8524i(interfaceC5040a) ? 4 : 2);
        if ((i8 & 48) == 0) {
            i25 |= c5155q.m8524i(interfaceC5040a2) ? 32 : 16;
        }
        int i26 = i25 | (c5155q.m8522h(z8) ? 256 : 128) | (c5155q.m8524i(list) ? 2048 : 1024);
        int i27 = i10 & 16;
        if (i27 != 0) {
            i11 = i26 | 24576;
            c7946p32 = c7946p3;
        } else {
            c7946p32 = c7946p3;
            i11 = i26 | (c5155q.m8520g(c7946p32) ? 16384 : 8192);
        }
        int i28 = i11 | 65536;
        int i29 = i10 & 64;
        if (i29 != 0) {
            i12 = i11 | 1638400;
        } else {
            i12 = i28 | (c5155q.m8520g(l8) ? 1048576 : 524288);
        }
        int i30 = i10 & 128;
        if (i30 != 0) {
            i13 = i12 | 12582912;
            interfaceC5042c4 = interfaceC5042c;
        } else {
            interfaceC5042c4 = interfaceC5042c;
            i13 = i12 | (c5155q.m8524i(interfaceC5042c4) ? 8388608 : 4194304);
        }
        int i31 = i10 & 256;
        if (i31 != 0) {
            i14 = i13 | 100663296;
            bool2 = bool;
        } else {
            bool2 = bool;
            i14 = i13 | (c5155q.m8520g(bool2) ? 67108864 : 33554432);
        }
        int i32 = i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i32 != 0) {
            i15 = i14 | 805306368;
            interfaceC5042c5 = interfaceC5042c2;
        } else {
            interfaceC5042c5 = interfaceC5042c2;
            i15 = i14 | (c5155q.m8524i(interfaceC5042c5) ? 536870912 : 268435456);
        }
        int i33 = i10 & 1024;
        if (i33 != 0) {
            i16 = i9 | 6;
        } else {
            i16 = i9 | (c5155q.m8524i(interfaceC5040a3) ? 4 : 2);
        }
        int i34 = i10 & 2048;
        if (i34 != 0) {
            i18 = i16 | 48;
            i17 = i34;
        } else {
            i17 = i34;
            i18 = i16 | (c5155q.m8524i(interfaceC5040a4) ? 32 : 16);
        }
        if ((i10 & 4096) == 0 && c5155q.m8524i(c8001v5)) {
            i19 = 256;
            int i35 = i18 | i19;
            i20 = i10 & 8192;
            if (i20 == 0) {
                i21 = i35 | 3072;
            } else {
                i21 = i35 | (c5155q.m8524i(interfaceC5040a5) ? 2048 : 1024);
            }
            i22 = i10 & 16384;
            if (i22 == 0) {
                i23 = i21 | 24576;
            } else {
                i23 = i21 | (c5155q.m8524i(interfaceC5042c3) ? 16384 : 8192);
            }
            if ((i15 & 306783379) != 306783378 && (i23 & 9363) == 9362 && c5155q.m8487E()) {
                c5155q.m8500S();
                str2 = str;
                l9 = l8;
                interfaceC5040a8 = interfaceC5040a4;
                c8001v52 = c8001v5;
                interfaceC5042c7 = interfaceC5042c3;
                bool3 = bool2;
                interfaceC5042c8 = interfaceC5042c5;
                interfaceC5040a9 = interfaceC5040a3;
                interfaceC5040a7 = interfaceC5040a5;
            } else {
                c5155q.m8502U();
                if ((i8 & 1) != 0 || c5155q.m8485C()) {
                    if (i27 != 0) {
                        c7946p32 = null;
                    }
                    C7946P3 c7946p34 = c7946p32;
                    m5556e = AbstractC1965l.m4113g(EnumC3170a.f11400V, new Object[0], null, 6).m5556e(null);
                    int i36 = i15 & (-458753);
                    Long l10 = i29 == 0 ? null : l8;
                    C5112U c5112u = C5145l.f20694a;
                    if (i30 == 0) {
                        c5155q.m8506Y(1849434622);
                        Object m8497O = c5155q.m8497O();
                        if (m8497O == c5112u) {
                            m8497O = new C8103g2(11);
                            c5155q.m8525i0(m8497O);
                        }
                        interfaceC5042c6 = (InterfaceC5042c) m8497O;
                        c5155q.m8536q(false);
                    } else {
                        interfaceC5042c6 = interfaceC5042c4;
                    }
                    if (i31 != 0) {
                        bool2 = null;
                    }
                    if (i32 != 0) {
                        c5155q.m8506Y(1849434622);
                        Object m8497O2 = c5155q.m8497O();
                        if (m8497O2 == c5112u) {
                            m8497O2 = new C8103g2(13);
                            c5155q.m8525i0(m8497O2);
                        }
                        c5155q.m8536q(false);
                        interfaceC5042c5 = (InterfaceC5042c) m8497O2;
                    }
                    InterfaceC5040a interfaceC5040a10 = i33 == 0 ? null : interfaceC5040a3;
                    InterfaceC5040a interfaceC5040a11 = i17 == 0 ? null : interfaceC5040a4;
                    C8001V5 c8001v53 = (i10 & 4096) == 0 ? new C8001V5(null, null, null, 31) : c8001v5;
                    if (i20 == 0) {
                        c5155q.m8506Y(1849434622);
                        Object m8497O3 = c5155q.m8497O();
                        if (m8497O3 == c5112u) {
                            m8497O3 = new C6365P(15);
                            c5155q.m8525i0(m8497O3);
                        }
                        interfaceC5040a6 = (InterfaceC5040a) m8497O3;
                        c5155q.m8536q(false);
                    } else {
                        interfaceC5040a6 = interfaceC5040a5;
                    }
                    if (i22 == 0) {
                        c5155q.m8506Y(1849434622);
                        Object m8497O4 = c5155q.m8497O();
                        if (m8497O4 == c5112u) {
                            m8497O4 = new C8103g2(14);
                            c5155q.m8525i0(m8497O4);
                        }
                        c5155q.m8536q(false);
                        c7946p33 = c7946p34;
                        interfaceC5042c7 = (InterfaceC5042c) m8497O4;
                    } else {
                        c7946p33 = c7946p34;
                        interfaceC5042c7 = interfaceC5042c3;
                    }
                    i24 = i36;
                    interfaceC5042c8 = interfaceC5042c5;
                    l9 = l10;
                    interfaceC5040a7 = interfaceC5040a6;
                    c8001v52 = c8001v53;
                    interfaceC5040a8 = interfaceC5040a11;
                    bool3 = bool2;
                    interfaceC5040a9 = interfaceC5040a10;
                    interfaceC5042c4 = interfaceC5042c6;
                } else {
                    c5155q.m8500S();
                    i24 = i15 & (-458753);
                    l9 = l8;
                    interfaceC5040a8 = interfaceC5040a4;
                    c8001v52 = c8001v5;
                    interfaceC5042c7 = interfaceC5042c3;
                    c7946p33 = c7946p32;
                    bool3 = bool2;
                    interfaceC5042c8 = interfaceC5042c5;
                    m5556e = str;
                    interfaceC5040a9 = interfaceC5040a3;
                    interfaceC5040a7 = interfaceC5040a5;
                }
                c5155q.m8537r();
                m13557g("Captions", "Caption settings", "Close captions", interfaceC5040a, z8, AbstractC6929b.m12224b(-567369561, new C5005p0(list, c7946p33, m5556e, interfaceC5040a2, l9, interfaceC5042c4, bool3, interfaceC5042c8, interfaceC5040a9, interfaceC5040a8, c8001v52, interfaceC5040a7, interfaceC5042c7), c5155q), c5155q, ((i24 << 6) & 57344) | ((i24 << 9) & 7168) | 197046);
                str2 = m5556e;
                c7946p32 = c7946p33;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new InterfaceC5044e() { // from class: i5.E3
                    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.List] */
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                        int m8587h02 = AbstractC5157r.m8587h0(i9);
                        ?? r42 = list;
                        InterfaceC5042c interfaceC5042c9 = interfaceC5042c7;
                        int i37 = i10;
                        AbstractC7937O3.m13555e(InterfaceC5040a.this, interfaceC5040a2, z8, r42, c7946p32, str2, l9, interfaceC5042c4, bool3, interfaceC5042c8, interfaceC5040a9, interfaceC5040a8, c8001v52, interfaceC5040a7, interfaceC5042c9, (C5155q) obj, m8587h0, m8587h02, i37);
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        i19 = 128;
        int i352 = i18 | i19;
        i20 = i10 & 8192;
        if (i20 == 0) {
        }
        i22 = i10 & 16384;
        if (i22 == 0) {
        }
        if ((i15 & 306783379) != 306783378) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        if (i27 != 0) {
        }
        C7946P3 c7946p342 = c7946p32;
        m5556e = AbstractC1965l.m4113g(EnumC3170a.f11400V, new Object[0], null, 6).m5556e(null);
        int i362 = i15 & (-458753);
        if (i29 == 0) {
        }
        C5112U c5112u2 = C5145l.f20694a;
        if (i30 == 0) {
        }
        if (i31 != 0) {
        }
        if (i32 != 0) {
        }
        if (i33 == 0) {
        }
        if (i17 == 0) {
        }
        if ((i10 & 4096) == 0) {
        }
        if (i20 == 0) {
        }
        if (i22 == 0) {
        }
        i24 = i362;
        interfaceC5042c8 = interfaceC5042c5;
        l9 = l10;
        interfaceC5040a7 = interfaceC5040a6;
        c8001v52 = c8001v53;
        interfaceC5040a8 = interfaceC5040a11;
        bool3 = bool2;
        interfaceC5040a9 = interfaceC5040a10;
        interfaceC5042c4 = interfaceC5042c6;
        c5155q.m8537r();
        m13557g("Captions", "Caption settings", "Close captions", interfaceC5040a, z8, AbstractC6929b.m12224b(-567369561, new C5005p0(list, c7946p33, m5556e, interfaceC5040a2, l9, interfaceC5042c4, bool3, interfaceC5042c8, interfaceC5040a9, interfaceC5040a8, c8001v52, interfaceC5040a7, interfaceC5042c7), c5155q), c5155q, ((i24 << 6) & 57344) | ((i24 << 9) & 7168) | 197046);
        str2 = m5556e;
        c7946p32 = c7946p33;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: f */
    public static final void m13556f(String str, String str2, InterfaceC5040a interfaceC5040a, C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(2128517612);
        if ((((c5155q.m8520g(str) ? 4 : 2) | i8 | (c5155q.m8520g(str2) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q.m8524i(c6928a) ? 2048 : 1024)) & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC8164m3.m13776b(AbstractC6929b.m12224b(-1192894823, new C5354h1(interfaceC5040a, AbstractC4416r1.m7507f(6, 2, c5155q), str, str2, c6928a), c5155q), c5155q, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4989k(str, str2, interfaceC5040a, c6928a, i8, 9);
        }
    }

    /* renamed from: g */
    public static final void m13557g(final String str, final String str2, final String str3, final InterfaceC5040a interfaceC5040a, final boolean z8, final C6928a c6928a, C5155q c5155q, final int i8) {
        int i9;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(1753212396);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(str3) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8522h(z8) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 131072 : 65536;
        }
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1209940560);
            if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
                m13559i(str, str2, str3, interfaceC5040a, true, f33129d, c6928a, c5155q, (i9 & 14) | 221184 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | ((i9 << 3) & 3670016));
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i10 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: i5.C3
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            switch (i10) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                    String str4 = str;
                                    String str5 = str2;
                                    String str6 = str3;
                                    C6928a c6928a2 = c6928a;
                                    AbstractC7937O3.m13557g(str4, str5, str6, interfaceC5040a, z8, c6928a2, (C5155q) obj, m8587h0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                    String str7 = str;
                                    String str8 = str2;
                                    String str9 = str3;
                                    C6928a c6928a3 = c6928a;
                                    AbstractC7937O3.m13557g(str7, str8, str9, interfaceC5040a, z8, c6928a3, (C5155q) obj, m8587h02);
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
            AbstractC12295c.m19524a(AbstractC7739r.m13361d(AbstractC6079e.f24408c, 10.0f), null, false, AbstractC6929b.m12224b(-1438354494, new C5018t1(z8, str, str2, str3, interfaceC5040a, c6928a), c5155q), c5155q, 3078, 6);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i11 = 1;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: i5.C3
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    switch (i11) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            String str4 = str;
                            String str5 = str2;
                            String str6 = str3;
                            C6928a c6928a2 = c6928a;
                            AbstractC7937O3.m13557g(str4, str5, str6, interfaceC5040a, z8, c6928a2, (C5155q) obj, m8587h0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                            String str7 = str;
                            String str8 = str2;
                            String str9 = str3;
                            C6928a c6928a3 = c6928a;
                            AbstractC7937O3.m13557g(str7, str8, str9, interfaceC5040a, z8, c6928a3, (C5155q) obj, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: h */
    public static final void m13558h(final InterfaceC5040a interfaceC5040a, final boolean z8, final InterfaceC5042c interfaceC5042c, final boolean z9, final Float f8, final InterfaceC5042c interfaceC5042c2, final List list, final String str, List list2, String str2, final C7847F2 c7847f2, final InterfaceC5042c interfaceC5042c3, List list3, String str3, EnumC2956z enumC2956z, InterfaceC5042c interfaceC5042c4, final Boolean bool, final InterfaceC5042c interfaceC5042c5, final Boolean bool2, final InterfaceC5042c interfaceC5042c6, final EnumC7890J5 enumC7890J5, final EnumC7880I5 enumC7880I5, final InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, C5155q c5155q, final int i8, final int i9, final int i10) {
        int i11;
        String str4;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int ordinal;
        int i17;
        int i18;
        int i19;
        InterfaceC5042c interfaceC5042c7;
        final InterfaceC5040a interfaceC5040a4;
        final List list4;
        final InterfaceC5042c interfaceC5042c8;
        final String str5;
        final List list5;
        final String str6;
        final EnumC2956z enumC2956z2;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        AbstractC5444k.m9028h(interfaceC5042c, "onAutoplayChange");
        c5155q.m8509a0(687037341);
        int i20 = i8 | (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8522h(z9) ? 2048 : 1024) | (c5155q.m8520g(f8) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5042c2) ? 131072 : 65536) | (c5155q.m8524i(list) ? 1048576 : 524288) | (c5155q.m8520g(str) ? 8388608 : 4194304);
        int i21 = i10 & 256;
        if (i21 != 0) {
            i11 = i20 | 100663296;
        } else {
            i11 = i20 | (c5155q.m8524i(list2) ? 67108864 : 33554432);
        }
        int i22 = i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i22 != 0) {
            i11 |= 805306368;
            str4 = str2;
        } else {
            str4 = str2;
            if ((i8 & 805306368) == 0) {
                i11 |= c5155q.m8520g(str4) ? 536870912 : 268435456;
            }
        }
        int i23 = i11;
        int i24 = i9 | (c5155q.m8524i(c7847f2) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c3) ? 32 : 16);
        int i25 = i10 & 4096;
        if (i25 != 0) {
            i13 = i24 | 384;
            i12 = i25;
        } else {
            i12 = i25;
            i13 = i24 | (c5155q.m8524i(list3) ? 256 : 128);
        }
        int i26 = i10 & 8192;
        if (i26 != 0) {
            i15 = i13 | 3072;
            i14 = i26;
        } else {
            i14 = i26;
            i15 = i13 | (c5155q.m8520g(str3) ? 2048 : 1024);
        }
        int i27 = i10 & 16384;
        if (i27 != 0) {
            i17 = i15 | 24576;
            i16 = i27;
        } else {
            if (enumC2956z == null) {
                i16 = i27;
                ordinal = -1;
            } else {
                i16 = i27;
                ordinal = enumC2956z.ordinal();
            }
            i17 = i15 | (c5155q.m8516e(ordinal) ? 16384 : 8192);
        }
        int i28 = 32768 & i10;
        if (i28 != 0) {
            i17 |= 196608;
            i18 = i28;
        } else if ((i9 & 196608) == 0) {
            i18 = i28;
            i17 |= c5155q.m8524i(interfaceC5042c4) ? 131072 : 65536;
        } else {
            i18 = i28;
        }
        int i29 = i17 | (c5155q.m8520g(bool) ? 1048576 : 524288) | (c5155q.m8524i(interfaceC5042c5) ? 8388608 : 4194304) | (c5155q.m8520g(bool2) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5042c6) ? 536870912 : 268435456);
        int i30 = (c5155q.m8516e(enumC7890J5 == null ? -1 : enumC7890J5.ordinal()) ? (char) 4 : (char) 2) | (c5155q.m8516e(enumC7880I5 == null ? -1 : enumC7880I5.ordinal()) ? ' ' : (char) 16) | (c5155q.m8524i(interfaceC5040a2) ? 256 : 128);
        int i31 = i30 | 3072;
        int i32 = i10 & 16777216;
        if (i32 != 0) {
            i19 = i30 | 27648;
        } else {
            i19 = i31 | (c5155q.m8524i(interfaceC5040a3) ? (char) 16384 : (char) 8192);
        }
        if ((i23 & 306783379) == 306783378 && (i29 & 306783379) == 306783378 && (i19 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            list5 = list2;
            list4 = list3;
            enumC2956z2 = enumC2956z;
            interfaceC5042c8 = interfaceC5042c4;
            interfaceC5040a4 = interfaceC5040a3;
            str5 = str4;
            str6 = str3;
        } else {
            C5112U c5112u = C5145l.f20694a;
            List list6 = C1157z.f3959m;
            List list7 = i21 != 0 ? list6 : list2;
            if (i22 != 0) {
                str4 = null;
            }
            if (i12 == 0) {
                list6 = list3;
            }
            String str7 = i14 != 0 ? null : str3;
            EnumC2956z enumC2956z3 = i16 != 0 ? null : enumC2956z;
            if (i18 != 0) {
                c5155q.m8506Y(1849434622);
                Object m8497O = c5155q.m8497O();
                if (m8497O == c5112u) {
                    m8497O = new C8103g2(15);
                    c5155q.m8525i0(m8497O);
                }
                interfaceC5042c7 = (InterfaceC5042c) m8497O;
                c5155q.m8536q(false);
            } else {
                interfaceC5042c7 = interfaceC5042c4;
            }
            interfaceC5040a4 = i32 != 0 ? null : interfaceC5040a3;
            list4 = list6;
            interfaceC5042c8 = interfaceC5042c7;
            str5 = str4;
            list5 = list7;
            str6 = str7;
            enumC2956z2 = enumC2956z3;
            m13557g("Settings", "Player settings", "Close settings", interfaceC5040a, z9, AbstractC6929b.m12224b(-1201962847, new C7868H3(z8, interfaceC5042c, f8, interfaceC5042c2, list, str, list5, str5, c7847f2, interfaceC5042c3, list4, str6, enumC2956z2, interfaceC5042c8, bool, interfaceC5042c5, bool2, interfaceC5042c6, enumC7890J5, enumC7880I5, interfaceC5040a2, interfaceC5040a4), c5155q), c5155q, ((i23 << 9) & 7168) | 197046 | ((i23 << 3) & 57344));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: i5.F3
                /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, java.util.List] */
                /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.List] */
                /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i9);
                    ?? r72 = list;
                    ?? r9 = list5;
                    ?? r13 = list4;
                    InterfaceC5040a interfaceC5040a5 = interfaceC5040a4;
                    int i33 = i10;
                    AbstractC7937O3.m13558h(InterfaceC5040a.this, z8, interfaceC5042c, z9, f8, interfaceC5042c2, r72, str, r9, str5, c7847f2, interfaceC5042c3, r13, str6, enumC2956z2, interfaceC5042c8, bool, interfaceC5042c5, bool2, interfaceC5042c6, enumC7890J5, enumC7880I5, interfaceC5040a2, interfaceC5040a5, (C5155q) obj, m8587h0, m8587h02, i33);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: i */
    public static final void m13559i(String str, String str2, String str3, InterfaceC5040a interfaceC5040a, boolean z8, float f8, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        String str4;
        String str5;
        float f9;
        C6928a c6928a2;
        c5155q.m8509a0(-1331396848);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            str4 = str2;
            i9 |= c5155q.m8520g(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i8 & 384) == 0) {
            str5 = str3;
            i9 |= c5155q.m8520g(str5) ? 256 : 128;
        } else {
            str5 = str3;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8522h(z8) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            f9 = f8;
            i9 |= c5155q.m8514d(f9) ? 131072 : 65536;
        } else {
            f9 = f8;
        }
        if ((1572864 & i8) == 0) {
            c6928a2 = c6928a;
            i9 |= c5155q.m8524i(c6928a2) ? 1048576 : 524288;
        } else {
            c6928a2 = c6928a;
        }
        if ((599187 & i9) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC3489c.m6447a(false, interfaceC5040a, c5155q, (i9 >> 6) & 112, 1);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p = (C10257p) m8497O;
            c5155q.m8536q(false);
            Boolean valueOf = Boolean.valueOf(z8);
            c5155q.m8506Y(-1633490746);
            boolean z9 = (i9 & 57344) == 16384;
            Object m8497O2 = c5155q.m8497O();
            if (z9 || m8497O2 == c5112u) {
                m8497O2 = new C7878I3(z8, c10257p, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, valueOf);
            AbstractC8164m3.m13776b(AbstractC6929b.m12224b(2082703875, new C7908L3(interfaceC5040a, f9, str4, z8, str, str5, c10257p, c6928a2), c5155q), c5155q, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7566A(str, str2, str3, interfaceC5040a, z8, f8, c6928a, i8);
        }
    }

    /* renamed from: j */
    public static final void m13560j(C11428g c11428g, C5155q c5155q, int i8) {
        C11428g c11428g2;
        C5155q c5155q2;
        c5155q.m8509a0(1812675706);
        int i9 = (c5155q.m8520g(c11428g) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c11428g2 = c11428g;
            c5155q2 = c5155q;
        } else {
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(C7735n.f31624m, f33133h);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10221l);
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
            AbstractC4239F0.m7398b(c11428g2, null, null, AbstractC7504j.m13023a(c5155q).f30949b, c5155q2, (i9 & 14) | 48, 4);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5983f0(c11428g2, i8, 1);
        }
    }

    /* renamed from: k */
    public static final void m13561k(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1734872055);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            C1522f m3266b = AbstractC1523g.m3266b(12);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C8083e2(10, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6093a.m10258c(m10214e, (InterfaceC5042c) m8497O2), m3266b), ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? f33132g : C10548x.f44720h, m3266b), 10, 6);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i9 = c5155q.f20740P;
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c6928a.mo360e(C0269z0.f889a, c5155q, 54);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        if ((r30 & 2) != 0) goto L30;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13562l(String str, long j8, C5155q c5155q, int i8, int i9) {
        long j9;
        int i10;
        AbstractC5444k.m9028h(str, "text");
        c5155q.m8509a0(-1446068054);
        int i11 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        if ((i8 & 48) == 0) {
            if ((i9 & 2) == 0) {
                j9 = j8;
                if (c5155q.m8518f(j9)) {
                    i10 = 32;
                    i11 |= i10;
                }
            } else {
                j9 = j8;
            }
            i10 = 16;
            i11 |= i10;
        } else {
            j9 = j8;
        }
        if ((i11 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                if ((i9 & 2) != 0) {
                    j9 = AbstractC7504j.m13028f(c5155q);
                    i11 &= -113;
                }
                long j10 = j9;
                int i12 = i11;
                c5155q.m8537r();
                AbstractC4237E3.m7395b(str, AbstractC6079e.m10225p(C7735n.f31624m, f33135j), j10, 0L, C4871t.f19470q, null, 0L, new C6307i(6), 0L, 0, false, 1, 0, null, C3617M.m6723a(((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m, 0L, 0L, null, null, 0L, null, null, 0, 0L, null, 16777151), c5155q, (i12 & 14) | 196656 | ((i12 << 3) & 896), 3072, 56792);
                j9 = j10;
            } else {
                c5155q.m8500S();
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7201F1(i8, i9, j9, str);
        }
    }

    /* renamed from: m */
    public static final void m13563m(List list, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(458471535);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(list) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(list);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8520g || m8497O == c5112u) {
                m8497O = AbstractC1147p.m2324j1(list, new C1554K(26, new C0562c(11)));
                c5155q.m8525i0(m8497O);
            }
            List list2 = (List) m8497O;
            boolean m7239y = AbstractC4069E1.m7239y(c5155q, false, 5004770, list2);
            Object m8497O2 = c5155q.m8497O();
            if (m7239y || m8497O2 == c5112u) {
                Iterator it = list2.iterator();
                int i10 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i10 = -1;
                        break;
                    } else if (((C8184o3) it.next()).f34926b) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    i10 = 0;
                }
                m8497O2 = Integer.valueOf(i10);
                c5155q.m8525i0(m8497O2);
            }
            int intValue = ((Number) m8497O2).intValue();
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8516e = c5155q.m8516e(intValue);
            Object m8497O3 = c5155q.m8497O();
            if (m8516e || m8497O3 == c5112u) {
                m8497O3 = AbstractC5157r.m8561P(intValue);
                c5155q.m8525i0(m8497O3);
            }
            C5128c0 c5128c0 = (C5128c0) m8497O3;
            c5155q.m8536q(false);
            m13561k(AbstractC6929b.m12224b(-2024775286, new C4079I(list2, c5128c0, (C8184o3) list2.get(AbstractC3487a.m6302F(AbstractC5779a.m9570M(c5128c0.m8386f()), AbstractC1148q.m2343f0(list2))), 16), c5155q), c5155q, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3872d(list, i8, 4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:227:0x03a2, code lost:
    
        if (r4 == false) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x033c  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13564n(final C0183B c0183b, final boolean z8, final InterfaceC5042c interfaceC5042c, final Float f8, final InterfaceC5042c interfaceC5042c2, final List list, final String str, final List list2, final String str2, final C7847F2 c7847f2, final InterfaceC5042c interfaceC5042c3, final List list3, final String str3, final EnumC2956z enumC2956z, final InterfaceC5042c interfaceC5042c4, final Boolean bool, final InterfaceC5042c interfaceC5042c5, final Boolean bool2, final InterfaceC5042c interfaceC5042c6, final EnumC7890J5 enumC7890J5, EnumC7880I5 enumC7880I5, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, C5155q c5155q, final int i8) {
        int i9;
        InterfaceC7738q interfaceC7738q;
        int i10;
        C7837E2 c7837e2;
        Object obj;
        boolean z9;
        int i11;
        InterfaceC7738q interfaceC7738q2;
        int i12;
        EnumC7890J5 enumC7890J52;
        Object obj2;
        EnumC7880I5 enumC7880I52;
        c5155q.m8509a0(-1713840617);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q.m8520g(c0183b) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(f8) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c2) ? 16384 : 8192;
        }
        if ((i8 & 196608) == 0) {
            i9 |= c5155q.m8524i(list) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i9 |= c5155q.m8520g(str) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i9 |= c5155q.m8524i(list2) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i9 |= c5155q.m8520g(str2) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i9 |= (i8 & 1073741824) == 0 ? c5155q.m8520g(c7847f2) : c5155q.m8524i(c7847f2) ? 536870912 : 268435456;
        }
        int i13 = i9;
        int i14 = (c5155q.m8524i(interfaceC5042c3) ? 4 : 2) | (c5155q.m8524i(list3) ? 32 : 16) | (c5155q.m8520g(str3) ? 256 : 128) | (c5155q.m8516e(enumC2956z == null ? -1 : enumC2956z.ordinal()) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5042c4) ? 16384 : 8192) | (c5155q.m8520g(bool) ? 131072 : 65536) | (c5155q.m8524i(interfaceC5042c5) ? 1048576 : 524288) | (c5155q.m8520g(bool2) ? 8388608 : 4194304) | (c5155q.m8524i(interfaceC5042c6) ? 67108864 : 33554432) | (c5155q.m8516e(enumC7890J5 == null ? -1 : enumC7890J5.ordinal()) ? 536870912 : 268435456);
        int i15 = (c5155q.m8516e(enumC7880I5.ordinal()) ? (char) 4 : (char) 2) | (c5155q.m8524i(interfaceC5040a) ? ' ' : (char) 16) | (c5155q.m8524i(null) ? (char) 256 : (char) 128) | (c5155q.m8524i(interfaceC5040a2) ? (char) 2048 : (char) 1024);
        if ((i13 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i15 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            enumC7880I52 = enumC7880I5;
        } else {
            AbstractC4537L.m7586d(6, 2, c5155q, null, "Volume");
            m13561k(AbstractC8240u.f35385a, c5155q, 6);
            c5155q.m8506Y(-2028324856);
            if (f8 != null) {
                float floatValue = f8.floatValue();
                AbstractC4537L.m7586d(6, 2, c5155q, null, "Playback speed");
                m13565o(floatValue, interfaceC5042c2, c5155q, (i13 >> 9) & 112);
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-2028308129);
            if (!list.isEmpty() || str != null) {
                AbstractC4537L.m7586d(6, 2, c5155q, null, "Quality");
                if (list.isEmpty()) {
                    c5155q.m8506Y(-2028303867);
                    AbstractC4582z.m7610i(str == null ? "" : str, null, null, c5155q, 0, 6);
                    c5155q.m8536q(false);
                } else if (list.size() > 1) {
                    c5155q.m8506Y(-2028301132);
                    m13563m(list, c5155q, (i13 >> 15) & 14);
                    c5155q.m8536q(false);
                } else {
                    c5155q.m8506Y(1547249370);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C8184o3 c8184o3 = (C8184o3) it.next();
                        AbstractC4537L.m7583a(c8184o3.f34925a, c8184o3.f34926b, c8184o3.f34928d, null, null, null, false, false, null, c5155q, 100663296, 760);
                    }
                    c5155q.m8536q(false);
                }
                if (!list.isEmpty() && str != null) {
                    interfaceC7738q = null;
                    i10 = 2;
                    AbstractC4537L.m7584b(0, 2, c5155q, null, str);
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-2028272253);
                    if (list2.size() > 1) {
                        AbstractC4537L.m7586d(6, i10, c5155q, interfaceC7738q, "Video server");
                        c5155q.m8506Y(-2028269302);
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            C8184o3 c8184o32 = (C8184o3) it2.next();
                            AbstractC4537L.m7583a(c8184o32.f34925a, c8184o32.f34926b, c8184o32.f34928d, null, null, null, false, false, null, c5155q, 100663296, 760);
                        }
                        c5155q.m8536q(false);
                        if (str2 != null) {
                            AbstractC4537L.m7584b(0, 2, c5155q, null, str2);
                        }
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-2028258604);
                    if (c7847f2 != null) {
                        z9 = false;
                    } else {
                        AbstractC4537L.m7586d(6, 2, c5155q, null, "Audio");
                        ArrayList arrayList = c7847f2.f32227a;
                        AbstractC4537L.m7590h(arrayList, c7847f2.f32228b, interfaceC5042c3, C7918M3.f32863t, null, false, c5155q, ((i14 << 6) & 896) | 196608, 16);
                        boolean z10 = c5155q.m8530l(AbstractC9300h2.f39203a) != null;
                        int size = arrayList.size();
                        int i16 = 0;
                        while (true) {
                            c7837e2 = c7847f2.f32228b;
                            if (i16 >= size) {
                                obj = null;
                                break;
                            }
                            obj = arrayList.get(i16);
                            i16++;
                            ArrayList arrayList2 = arrayList;
                            if (!AbstractC5444k.m9023c((C7837E2) obj, c7837e2)) {
                                break;
                            } else {
                                arrayList = arrayList2;
                            }
                        }
                        C7837E2 c7837e22 = (C7837E2) obj;
                        if (c7837e22 != null) {
                            if (!z10) {
                                boolean z11 = AbstractC5444k.m9023c(c7837e22.f32143b, c7837e2.f32143b) ? false : true;
                            }
                        }
                        c7837e22 = null;
                        c5155q.m8506Y(-2028237685);
                        if (c7837e22 == null) {
                            z9 = false;
                        } else {
                            String m8448s = AbstractC5147m.m8448s(AbstractC0203L.m518s(c7837e22.f32142a == Category.DUB ? "Dub" : "Sub", " plays from "), c7837e22.f32143b, ".");
                            z9 = false;
                            AbstractC4537L.m7584b(0, 2, c5155q, null, m8448s);
                        }
                        c5155q.m8536q(z9);
                    }
                    c5155q.m8536q(z9);
                    c5155q.m8506Y(-2028234074);
                    if (list3.size() > 1) {
                        AbstractC4537L.m7586d(6, 2, c5155q, null, "Audio track");
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            C8184o3 c8184o33 = (C8184o3) it3.next();
                            AbstractC4537L.m7583a(c8184o33.f34925a, c8184o33.f34926b, c8184o33.f34928d, null, null, null, false, false, null, c5155q, 100663296, 760);
                        }
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-2028207862);
                    if (str3 != null) {
                        i11 = 6;
                        interfaceC7738q2 = null;
                        i12 = 2;
                    } else {
                        i11 = 6;
                        interfaceC7738q2 = null;
                        i12 = 2;
                        AbstractC4537L.m7586d(6, 2, c5155q, null, "Audio format");
                        AbstractC4537L.m7584b(0, 2, c5155q, null, str3);
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-2028204335);
                    C5112U c5112u = C5145l.f20694a;
                    if (enumC2956z != null) {
                        AbstractC4537L.m7586d(i11, i12, c5155q, interfaceC7738q2, "Screen size");
                        C3208b c3208b = EnumC2956z.f10683r;
                        c5155q.m8506Y(1849434622);
                        Object m8497O = c5155q.m8497O();
                        if (m8497O == c5112u) {
                            m8497O = new C8103g2(12);
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        AbstractC4537L.m7590h(c3208b, enumC2956z, interfaceC5042c4, (InterfaceC5042c) m8497O, null, false, c5155q, ((i14 >> 6) & 896) | 199680, 16);
                    }
                    c5155q.m8536q(false);
                    AbstractC4537L.m7586d(6, 2, c5155q, null, "Playback");
                    AbstractC4554b0.m7599e("Auto-play next episode", z8, interfaceC5042c, null, null, false, c5155q, (i13 & 112) | 6 | (i13 & 896), 56);
                    c5155q.m8506Y(-2028187861);
                    if (bool != null) {
                        enumC7890J52 = enumC7890J5;
                    } else {
                        enumC7890J52 = enumC7890J5;
                        AbstractC4554b0.m7599e("Auto-skip intro, recap and outro", bool.booleanValue(), interfaceC5042c5, null, enumC7890J5 != null ? enumC7890J52.f32546m : null, false, c5155q, ((i14 >> 12) & 896) | 6, 40);
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-2028179357);
                    if (bool2 != null) {
                        AbstractC4554b0.m7599e("Skip filler episodes", bool2.booleanValue(), interfaceC5042c6, null, "Next and auto-play go to the next episode that isn't filler", false, c5155q, ((i14 >> 18) & 896) | 24582, 40);
                    }
                    c5155q.m8536q(false);
                    if (interfaceC5040a != null) {
                        if (enumC7890J52 == EnumC7890J5.f32542q) {
                            obj2 = interfaceC5040a;
                            c5155q.m8506Y(-2028163236);
                            if (obj2 == null) {
                                enumC7880I52 = enumC7880I5;
                            } else {
                                enumC7880I52 = enumC7880I5;
                                String str4 = enumC7880I52.f32465m;
                                c5155q.m8506Y(-1633490746);
                                boolean m8520g = ((i15 & 14) == 4) | c5155q.m8520g(obj2);
                                Object m8497O2 = c5155q.m8497O();
                                if (m8520g || m8497O2 == c5112u) {
                                    m8497O2 = new C6971Q(enumC7880I52, 14, obj2);
                                    c5155q.m8525i0(m8497O2);
                                }
                                c5155q.m8536q(false);
                                AbstractC4554b0.m7596b(str4, null, enumC7880I52.f32466n, null, (InterfaceC5040a) m8497O2, false, false, false, false, null, null, null, c5155q, 0, 0, 8170);
                            }
                            c5155q.m8536q(false);
                            c5155q.m8506Y(-2028155511);
                            c5155q.m8536q(false);
                            AbstractC7972S3.m13589d(c0183b, c5155q, i13 & 14);
                            if (interfaceC5040a2 != null) {
                                AbstractC4537L.m7586d(6, 2, c5155q, null, "Trouble playing?");
                                AbstractC4554b0.m7596b("Open in another player", null, "Hands this episode to VLC, mpv or MX Player, which carry their own decoders", null, interfaceC5040a2, false, false, false, false, null, null, null, c5155q, 390, 0, 8170);
                            }
                        }
                    }
                    obj2 = null;
                    c5155q.m8506Y(-2028163236);
                    if (obj2 == null) {
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-2028155511);
                    c5155q.m8536q(false);
                    AbstractC7972S3.m13589d(c0183b, c5155q, i13 & 14);
                    if (interfaceC5040a2 != null) {
                    }
                }
            }
            interfaceC7738q = null;
            i10 = 2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-2028272253);
            if (list2.size() > 1) {
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-2028258604);
            if (c7847f2 != null) {
            }
            c5155q.m8536q(z9);
            c5155q.m8506Y(-2028234074);
            if (list3.size() > 1) {
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-2028207862);
            if (str3 != null) {
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-2028204335);
            C5112U c5112u2 = C5145l.f20694a;
            if (enumC2956z != null) {
            }
            c5155q.m8536q(false);
            AbstractC4537L.m7586d(6, 2, c5155q, null, "Playback");
            AbstractC4554b0.m7599e("Auto-play next episode", z8, interfaceC5042c, null, null, false, c5155q, (i13 & 112) | 6 | (i13 & 896), 56);
            c5155q.m8506Y(-2028187861);
            if (bool != null) {
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-2028179357);
            if (bool2 != null) {
            }
            c5155q.m8536q(false);
            if (interfaceC5040a != null) {
            }
            obj2 = null;
            c5155q.m8506Y(-2028163236);
            if (obj2 == null) {
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-2028155511);
            c5155q.m8536q(false);
            AbstractC7972S3.m13589d(c0183b, c5155q, i13 & 14);
            if (interfaceC5040a2 != null) {
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            final EnumC7880I5 enumC7880I53 = enumC7880I52;
            m8541v.f20721d = new InterfaceC5044e() { // from class: i5.D3
                /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.util.List] */
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    ?? r62 = list;
                    InterfaceC5040a interfaceC5040a3 = interfaceC5040a;
                    InterfaceC5040a interfaceC5040a4 = interfaceC5040a2;
                    AbstractC7937O3.m13564n(C0183B.this, z8, interfaceC5042c, f8, interfaceC5042c2, r62, str, list2, str2, c7847f2, interfaceC5042c3, list3, str3, enumC2956z, interfaceC5042c4, bool, interfaceC5042c5, bool2, interfaceC5042c6, enumC7890J5, enumC7880I53, interfaceC5040a3, interfaceC5040a4, (C5155q) obj3, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: o */
    public static final void m13565o(float f8, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        int i9;
        int i10;
        int i11;
        c5155q.m8509a0(474644374);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8514d(f8) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = AbstractC8276x5.f35673a;
            c5155q.m8506Y(5004770);
            boolean z8 = (i9 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                Iterator it = list.iterator();
                int i12 = 0;
                while (true) {
                    i10 = -1;
                    if (!it.hasNext()) {
                        i12 = -1;
                        break;
                    } else if (Math.abs(((Number) it.next()).floatValue() - f8) < 0.001f) {
                        break;
                    } else {
                        i12++;
                    }
                }
                Integer valueOf = Integer.valueOf(i12);
                if (i12 < 0) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    i11 = valueOf.intValue();
                } else {
                    Iterator it2 = list.iterator();
                    int i13 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (((Number) it2.next()).floatValue() == 1.0f) {
                            i10 = i13;
                            break;
                        }
                        i13++;
                    }
                    i11 = i10 < 0 ? 0 : i10;
                }
                m8497O = Integer.valueOf(i11);
                c5155q.m8525i0(m8497O);
            }
            int intValue = ((Number) m8497O).intValue();
            c5155q.m8536q(false);
            m13561k(AbstractC6929b.m12224b(-1422203685, new C7928N3(intValue, list, interfaceC5042c, f8), c5155q), c5155q, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7917M2(f8, interfaceC5042c, i8, 2);
        }
    }

    /* renamed from: p */
    public static final String m13566p(long j8) {
        return j8 == 0 ? "0.00 s" : String.format(Locale.US, "%+.2f s", Arrays.copyOf(new Object[]{Double.valueOf(j8 / 1000.0d)}, 1));
    }

    /* renamed from: q */
    public static final C4231D2 m13567q(C5155q c5155q) {
        c5155q.m8506Y(1126372007);
        C4266K2 c4266k2 = C4266K2.f16088a;
        long m16895e = AbstractC10513V.m16895e(4288585374L);
        long j8 = C10548x.f44717e;
        long m17061c = C10548x.m17061c(0.22f, j8);
        long j9 = C10548x.f44721i;
        C4231D2 m7409e = C4266K2.m7409e((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
        if (m16895e == 16) {
            m16895e = m7409e.f15872a;
        }
        long j10 = m16895e;
        if (j8 == 16) {
            j8 = m7409e.f15873b;
        }
        long j11 = j8;
        long j12 = j9 != 16 ? j9 : m7409e.f15874c;
        if (m17061c == 16) {
            m17061c = m7409e.f15875d;
        }
        long j13 = m17061c;
        long j14 = j9 != 16 ? j9 : m7409e.f15876e;
        long j15 = j9 != 16 ? j9 : m7409e.f15877f;
        long j16 = j9 != 16 ? j9 : m7409e.f15878g;
        long j17 = j9 != 16 ? j9 : m7409e.f15879h;
        long j18 = j9 != 16 ? j9 : m7409e.f15880i;
        if (j9 == 16) {
            j9 = m7409e.f15881j;
        }
        C4231D2 c4231d2 = new C4231D2(j10, j11, j12, j13, j14, j15, j16, j17, j18, j9);
        c5155q.m8536q(false);
        return c4231d2;
    }
}
