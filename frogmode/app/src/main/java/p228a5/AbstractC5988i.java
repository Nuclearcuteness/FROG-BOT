package p228a5;

import android.net.Uri;
import android.text.format.DateUtils;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.anilili.data.model.AnimeStat;
import com.anilili.data.model.CoverImage;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.MediaTitle;
import com.anilili.data.model.StudioNode;
import com.anilili.data.model.UserAvatar;
import com.anilili.data.model.Viewer;
import com.anilili.data.model.ViewerStatistics;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0265x0;
import p008B.C0269z0;
import p020C2.C0444d;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0834f0;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1134c;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p070I0.C1554K;
import p070I0.C1616k0;
import p085J7.AbstractC1965l;
import p093K6.C2715b;
import p100L4.C2792A;
import p109M4.C3036d;
import p119N6.C3208b;
import p129P.AbstractC3487a;
import p137Q0.C3617M;
import p140Q3.AbstractC3656a;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.AbstractC3902j;
import p150R4.C3797K2;
import p150R4.C3859a1;
import p150R4.C3862b;
import p150R4.C3872d;
import p150R4.C3909k1;
import p150R4.C3922n;
import p150R4.C3939q1;
import p150R4.C3943r0;
import p150R4.C3974x1;
import p150R4.C3979y1;
import p159S4.C4198w1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4358f3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.C4566j;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p175U4.C4787l;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p184V4.C4932M;
import p184V4.C5001o;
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
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p222a.AbstractC5852a;
import p235b1.C6307i;
import p241b7.C6432d;
import p241b7.C6433e;
import p241b7.C6434f;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p282g5.AbstractC7504j;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.LocalDate;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.format.TextStyle;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p400u0.AbstractC11205b;
import p408v0.C11428g;
import p415w.C11700w;
import p446z4.EnumC12436d;

/* renamed from: a5.i */
/* loaded from: classes3.dex */
public abstract class AbstractC5988i {

    /* renamed from: a */
    public static final long f23753a = AbstractC10513V.m16895e(4281960421L);

    /* renamed from: b */
    public static final long f23754b = AbstractC10513V.m16895e(4293967196L);

    /* renamed from: c */
    public static final float[] f23755c = {0.0f, 0.3f, 0.5f, 0.75f, 1.0f};

    /* renamed from: A */
    public static final String m9856A(long j8) {
        return j8 >= 600 ? String.format(Locale.US, "%,d h", Arrays.copyOf(new Object[]{Long.valueOf(j8 / 60)}, 1)) : AbstractC5427e.m8911X(j8);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0086  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9857a(C11428g c11428g, String str, String str2, InterfaceC5040a interfaceC5040a, boolean z8, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8, int i9) {
        int i10;
        String str3;
        boolean z9;
        int i11;
        InterfaceC7738q interfaceC7738q2;
        int i12;
        InterfaceC7738q interfaceC7738q3;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(str2, "subtitle");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q.m8509a0(-2032638420);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(c11428g) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            str3 = str;
            i10 |= c5155q.m8520g(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(str2) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        int i13 = i9 & 16;
        if (i13 != 0) {
            i10 |= 24576;
        } else if ((i8 & 24576) == 0) {
            z9 = z8;
            i10 |= c5155q.m8522h(z9) ? 16384 : 8192;
            i11 = i9 & 32;
            if (i11 == 0) {
                i10 |= 196608;
            } else if ((196608 & i8) == 0) {
                interfaceC7738q2 = interfaceC7738q;
                i10 |= c5155q.m8520g(interfaceC7738q2) ? 131072 : 65536;
                i12 = i10;
                if ((i12 & 74899) == 74898 || !c5155q.m8487E()) {
                    boolean z10 = i13 != 0 ? false : z9;
                    InterfaceC7738q interfaceC7738q4 = i11 != 0 ? C7735n.f31624m : interfaceC7738q2;
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    C1522f m3266b = AbstractC1523g.m3266b(12);
                    c5155q.m8506Y(844607447);
                    long m13028f = z10 ? AbstractC7504j.f30960a : AbstractC7504j.m13028f(c5155q);
                    c5155q.m8536q(false);
                    AbstractC4358f3.m7463b(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6079e.m10214e(interfaceC7738q4, 1.0f), m6858c, m3266b, 0.0f, c5155q, 0, 4), false, m3266b, m6858c.m6859a(C10548x.m17061c(0.05f, AbstractC7504j.m13028f(c5155q))), m6858c.m6864f(m13028f), 0.0f, null, null, AbstractC6929b.m12224b(1603717697, new C5982f(m6858c, m13028f, c11428g, str3, str2), c5155q), c5155q, (i12 >> 9) & 14, 964);
                    z9 = z10;
                    interfaceC7738q3 = interfaceC7738q4;
                } else {
                    c5155q.m8500S();
                    interfaceC7738q3 = interfaceC7738q2;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3943r0(c11428g, str, str2, interfaceC5040a, z9, interfaceC7738q3, i8, i9);
                    return;
                }
                return;
            }
            interfaceC7738q2 = interfaceC7738q;
            i12 = i10;
            if ((i12 & 74899) == 74898) {
            }
            if (i13 != 0) {
            }
            if (i11 != 0) {
            }
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
            C1522f m3266b2 = AbstractC1523g.m3266b(12);
            c5155q.m8506Y(844607447);
            if (z10) {
            }
            c5155q.m8536q(false);
            AbstractC4358f3.m7463b(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6079e.m10214e(interfaceC7738q4, 1.0f), m6858c2, m3266b2, 0.0f, c5155q, 0, 4), false, m3266b2, m6858c2.m6859a(C10548x.m17061c(0.05f, AbstractC7504j.m13028f(c5155q))), m6858c2.m6864f(m13028f), 0.0f, null, null, AbstractC6929b.m12224b(1603717697, new C5982f(m6858c2, m13028f, c11428g, str3, str2), c5155q), c5155q, (i12 >> 9) & 14, 964);
            z9 = z10;
            interfaceC7738q3 = interfaceC7738q4;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        z9 = z8;
        i11 = i9 & 32;
        if (i11 == 0) {
        }
        interfaceC7738q2 = interfaceC7738q;
        i12 = i10;
        if ((i12 & 74899) == 74898) {
        }
        if (i13 != 0) {
        }
        if (i11 != 0) {
        }
        C3693q m6858c22 = AbstractC3692p.m6858c(c5155q);
        C1522f m3266b22 = AbstractC1523g.m3266b(12);
        c5155q.m8506Y(844607447);
        if (z10) {
        }
        c5155q.m8536q(false);
        AbstractC4358f3.m7463b(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6079e.m10214e(interfaceC7738q4, 1.0f), m6858c22, m3266b22, 0.0f, c5155q, 0, 4), false, m3266b22, m6858c22.m6859a(C10548x.m17061c(0.05f, AbstractC7504j.m13028f(c5155q))), m6858c22.m6864f(m13028f), 0.0f, null, null, AbstractC6929b.m12224b(1603717697, new C5982f(m6858c22, m13028f, c11428g, str3, str2), c5155q), c5155q, (i12 >> 9) & 14, 964);
        z9 = z10;
        interfaceC7738q3 = interfaceC7738q4;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: b */
    public static final void m9858b(EnumC12436d enumC12436d, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, C5155q c5155q, int i8) {
        int i9;
        String str;
        AbstractC5444k.m9028h(interfaceC5040a, "onSync");
        AbstractC5444k.m9028h(interfaceC5040a3, "onLogout");
        c5155q.m8509a0(93265526);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8516e(enumC12436d == null ? -1 : enumC12436d.ordinal()) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a2) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a3) ? 2048 : 1024;
        }
        int i10 = i9;
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String str2 = enumC12436d != null ? enumC12436d.f52431m : "your account";
            C0230g m577h = AbstractC0240l.m577h(8);
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(m577h, C7723b.f31611y, c5155q, 6);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            if (enumC12436d == null || (str = "Signed in with ".concat(enumC12436d.f52431m)) == null) {
                str = "Your account";
            }
            m9873q("Account", str, c5155q, 6);
            m9857a(AbstractC5427e.m8940x(), "Sync now", AbstractC5147m.m8443n("Pull your lists from ", str2, " again"), interfaceC5040a, false, null, c5155q, ((i10 << 6) & 7168) | 48, 48);
            c5155q.m8506Y(-236739034);
            if (interfaceC5040a2 != null) {
                m9857a(AbstractC1965l.m4099A(), "Link a TV", "Sign your TV in from this phone", interfaceC5040a2, false, null, c5155q, ((i10 << 3) & 7168) | 432, 48);
            }
            c5155q.m8536q(false);
            m9857a(AbstractC5427e.m8938v(), "Log out", "Sign this device out of ".concat(str2), interfaceC5040a3, true, null, c5155q, (i10 & 7168) | 24624, 32);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4198w1(enumC12436d, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, i8, 4);
        }
    }

    /* renamed from: c */
    public static final void m9859c(String str, InterfaceC7738q interfaceC7738q, C1522f c1522f, C5155q c5155q, int i8) {
        c5155q.m8509a0(457023509);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if (((i9 | (c5155q.m8520g(c1522f) ? 256 : 128)) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8502U();
            if ((i8 & 1) != 0 && !c5155q.m8485C()) {
                c5155q.m8500S();
            }
            c5155q.m8537r();
            AbstractC11205b m7873Q = AbstractC4759u.m7873Q(R.drawable.ic_default_avatar, 0, c5155q);
            String str2 = null;
            if (str != null && !AbstractC7049p.m12354c1(str)) {
                str2 = str;
            }
            AbstractC7585p.m13183b(str2, null, AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q, c1522f), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16785r, AbstractC10513V.f44630a), m7873Q, m7873Q, m7873Q, null, null, null, null, C1029i.f3679a, c5155q, 48, 6, 64448);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(str, interfaceC7738q, c1522f, i8, 13);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0565, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r14.m8497O(), java.lang.Integer.valueOf(r5)) == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01c5, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r8.m8497O(), java.lang.Integer.valueOf(r15)) == false) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9860d(final C5971a c5971a, final C5990j c5990j, final List list, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final EnumC6008s enumC6008s, final InterfaceC5042c interfaceC5042c2, C5155q c5155q, final int i8) {
        C7728g c7728g;
        EnumC12436d enumC12436d;
        List list2;
        C5112U c5112u;
        C5155q c5155q2;
        ?? r22;
        boolean z8;
        C5112U c5112u2;
        C5155q c5155q3;
        boolean z9;
        boolean z10;
        C5155q c5155q4;
        C5155q c5155q5 = c5155q;
        AbstractC5444k.m9028h(c5971a, "insights");
        AbstractC5444k.m9028h(c5990j, "profile");
        AbstractC5444k.m9028h(list, "continueWatching");
        AbstractC5444k.m9028h(interfaceC5042c, "onResume");
        AbstractC5444k.m9028h(interfaceC5040a, "onSync");
        AbstractC5444k.m9028h(interfaceC5040a3, "onLogout");
        AbstractC5444k.m9028h(enumC6008s, "tab");
        AbstractC5444k.m9028h(interfaceC5042c2, "onTabChange");
        c5155q5.m8509a0(1692253671);
        int i9 = i8 | (c5155q5.m8524i(c5971a) ? 4 : 2) | (c5155q5.m8524i(c5990j) ? 32 : 16) | (c5155q5.m8524i(list) ? 256 : 128) | (c5155q5.m8524i(interfaceC5042c) ? 2048 : 1024) | (c5155q5.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q5.m8524i(interfaceC5040a2) ? 131072 : 65536) | (c5155q5.m8516e(enumC6008s.ordinal()) ? 8388608 : 4194304) | (c5155q5.m8524i(interfaceC5042c2) ? 67108864 : 33554432);
        if ((i9 & 38347923) == 38347922 && c5155q5.m8487E()) {
            c5155q5.m8500S();
            c5155q4 = c5155q5;
        } else {
            C0834f0 c0834f0 = C0834f0.f2988a;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C0834f0.f2993f, c5155q5);
            c5155q5.m8506Y(5004770);
            boolean m8520g = c5155q5.m8520g(c5990j);
            Object m8497O = c5155q5.m8497O();
            C5112U c5112u3 = C5145l.f20694a;
            Object obj = m8497O;
            if (m8520g || m8497O == c5112u3) {
                ArrayList m2355r0 = AbstractC1149r.m2355r0(AbstractC1148q.m2345h0(c5990j.f23761b, c5990j.f23762c, c5990j.f23763d, c5990j.f23764e, c5990j.f23765f, c5990j.f23766g));
                ArrayList arrayList = new ArrayList();
                int size = m2355r0.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = m2355r0.get(i10);
                    i10++;
                    if (((MediaListEntry) obj2).getMedia() != null) {
                        arrayList.add(obj2);
                    }
                }
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0 < 16 ? 16 : m2224c0);
                int size2 = arrayList.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    Media media = ((MediaListEntry) obj3).getMedia();
                    AbstractC5444k.m9025e(media);
                    linkedHashMap.put(Integer.valueOf(media.getId()), obj3);
                }
                c5155q5.m8525i0(linkedHashMap);
                obj = linkedHashMap;
            }
            Map map = (Map) obj;
            c5155q5.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            C0230g m577h = AbstractC0240l.m577h(18);
            C7728g c7728g2 = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(m577h, c7728g2, c5155q5, 6);
            int i12 = c5155q5.f20740P;
            InterfaceC5142j0 m8533n = c5155q5.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q5, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q5.m8513c0();
            if (c5155q5.f20739O) {
                c5155q5.m8532m(c1388j);
            } else {
                c5155q5.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q5, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q5, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q5.f20739O) {
                c7728g = c7728g2;
            } else {
                c7728g = c7728g2;
            }
            AbstractC10303E.m16437A(i12, c5155q5, i12, c1386i3);
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q5, m13360c);
            int i13 = i9 & 14;
            m9868l(c5971a, c5155q5, i13);
            C0230g m577h2 = AbstractC0240l.m577h(8);
            C7729h c7729h = C7723b.f31608v;
            Map map2 = map;
            C0265x0 m589b = AbstractC0261v0.m589b(m577h2, c7729h, c5155q5, 6);
            int i14 = c5155q5.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q5.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q5, c7735n);
            c5155q5.m8513c0();
            if (c5155q5.f20739O) {
                c5155q5.m8532m(c1388j);
            } else {
                c5155q5.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q5, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q5, m8533n2);
            if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q5, i14, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q5, m13360c2);
            C0269z0 c0269z0 = C0269z0.f889a;
            c5155q5.m8506Y(-585754227);
            C3208b c3208b = EnumC6008s.f23872r;
            C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
            C5155q c5155q6 = c5155q5;
            while (m16464r.hasNext()) {
                EnumC6008s enumC6008s2 = (EnumC6008s) m16464r.next();
                String str = enumC6008s2.f23873m;
                boolean z11 = enumC6008s2 == enumC6008s;
                c5155q6.m8506Y(-1633490746);
                boolean m8516e = ((i9 & 234881024) == 67108864) | c5155q6.m8516e(enumC6008s2.ordinal());
                Object m8497O2 = c5155q6.m8497O();
                if (m8516e || m8497O2 == c5112u3) {
                    m8497O2 = new C1471x(interfaceC5042c2, 20, enumC6008s2);
                    c5155q6.m8525i0(m8497O2);
                }
                c5155q6.m8536q(false);
                C5155q c5155q7 = c5155q6;
                m9877u(0, (InterfaceC5040a) m8497O2, c5155q7, c0269z0.mo536a(c7735n, 1.0f, true), str, z11);
                c7728g = c7728g;
                c5112u3 = c5112u3;
                c5155q6 = c5155q7;
            }
            C5155q c5155q8 = c5155q6;
            C5112U c5112u4 = c5112u3;
            C7728g c7728g3 = c7728g;
            c5155q8.m8536q(false);
            c5155q8.m8536q(true);
            int ordinal = enumC6008s.ordinal();
            LinkedHashMap linkedHashMap2 = c5971a.f23678e;
            List list3 = c5971a.f23680g;
            EnumC12436d enumC12436d2 = c5990j.f23767h;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    c5155q8.m8506Y(-501683965);
                    Map map3 = (Map) m8606z.getValue();
                    Map map4 = c5990j.f23768i;
                    c5155q8.m8506Y(-1633490746);
                    boolean m8520g2 = c5155q8.m8520g(map3) | c5155q8.m8520g(map4);
                    Object m8497O3 = c5155q8.m8497O();
                    if (m8520g2 || m8497O3 == c5112u4) {
                        m8497O3 = AbstractC5852a.m9648K((Map) m8606z.getValue(), map4);
                        c5155q8.m8525i0(m8497O3);
                    }
                    Map map5 = (Map) m8497O3;
                    c5155q8.m8536q(false);
                    m9862f(map5, enumC12436d2 == EnumC12436d.f52428o, c5155q8, 0);
                    m9870n(c5971a, c5155q8, i13);
                    m9876t(linkedHashMap2, c5155q8, 0);
                    c5155q8.m8506Y(815111524);
                    ArrayList arrayList2 = c5971a.f23681h;
                    if (!arrayList2.isEmpty()) {
                        m9871o("Formats", "What your list is made of", arrayList2, c5155q8, 54);
                    }
                    c5155q8.m8536q(false);
                    c5155q8.m8506Y(815117069);
                    ArrayList arrayList3 = c5971a.f23679f;
                    if (!arrayList3.isEmpty()) {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        for (Map.Entry entry : linkedHashMap2.entrySet()) {
                            if (((EnumC6014v) entry.getKey()) != EnumC6014v.f23915q) {
                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                            }
                        }
                        m9871o("Top genres", AbstractC1147p.m2325k1(linkedHashMap3.values()) == 0 ? "Across the titles you plan to watch" : "Across the titles you have started", arrayList3, c5155q8, 6);
                    }
                    c5155q8.m8536q(false);
                    c5155q8.m8506Y(815131533);
                    ArrayList arrayList4 = c5971a.f23682i;
                    if (!arrayList4.isEmpty()) {
                        m9871o("Top studios", "Who made what you have started", arrayList4, c5155q8, 54);
                    }
                    c5155q8.m8536q(false);
                    c5155q8.m8506Y(815137085);
                    if (!c5971a.m9854a().isEmpty()) {
                        m9865i("Release years", "When the titles on your list came out", c5971a.m9854a(), c5155q8, 54);
                    }
                    c5155q8.m8536q(false);
                    if (c5971a.m9855b().isEmpty()) {
                        z9 = false;
                        c5155q8.m8506Y(-500199654);
                        m9873q("Your scores", "Score a few titles and your spread shows up here", c5155q8, 54);
                        c5155q8.m8536q(false);
                    } else {
                        c5155q8.m8506Y(-500329420);
                        m9865i("Your scores", "How you rate what you have scored", c5971a.m9855b(), c5155q8, 54);
                        z9 = false;
                        c5155q8.m8536q(false);
                    }
                    c5155q8.m8536q(z9);
                } else {
                    if (ordinal != 2) {
                        throw AbstractC0165m.m411w(815063150, c5155q8, false);
                    }
                    c5155q8.m8506Y(-500022055);
                    if (list3.isEmpty()) {
                        c5155q8.m8506Y(-499981724);
                        AbstractC4237E3.m7395b("Nothing on your list has changed yet.", null, AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131066);
                        c5155q8 = c5155q;
                        c5155q8.m8536q(false);
                        z10 = false;
                    } else {
                        c5155q8.m8506Y(-499864885);
                        C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(10), c7728g3, c5155q8, 6);
                        int i15 = c5155q8.f20740P;
                        InterfaceC5142j0 m8533n3 = c5155q8.m8533n();
                        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q8, c7735n);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j2 = C1390k.f4891b;
                        c5155q8.m8513c0();
                        if (c5155q8.f20739O) {
                            c5155q8.m8532m(c1388j2);
                        } else {
                            c5155q8.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q8, m591a2);
                        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q8, m8533n3);
                        C1386i c1386i5 = C1390k.f4896g;
                        if (c5155q8.f20739O || !AbstractC5444k.m9023c(c5155q8.m8497O(), Integer.valueOf(i15))) {
                            AbstractC10303E.m16437A(i15, c5155q8, i15, c1386i5);
                        }
                        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q8, m13360c3);
                        c5155q8.m8506Y(-540483118);
                        Iterator it = AbstractC1147p.m2326l1(list3, 20).iterator();
                        while (it.hasNext()) {
                            m9863g((MediaListEntry) it.next(), c5155q8, 0);
                        }
                        z10 = false;
                        AbstractC5147m.m8422A(c5155q8, false, true, false);
                    }
                    c5155q8.m8536q(z10);
                }
                enumC12436d = enumC12436d2;
                c5155q3 = c5155q8;
                z8 = true;
            } else {
                c5155q8.m8506Y(-502864321);
                c5155q8.m8506Y(5004770);
                int i16 = i9 & 234881024;
                boolean z12 = i16 == 67108864;
                Object m8497O4 = c5155q8.m8497O();
                if (z12 || m8497O4 == c5112u4) {
                    m8497O4 = new C3974x1(interfaceC5042c2, 9);
                    c5155q8.m8525i0(m8497O4);
                }
                c5155q8.m8536q(false);
                m9878v(linkedHashMap2, (InterfaceC5040a) m8497O4, c5155q8, 0);
                List<C0799B> m2326l1 = AbstractC1147p.m2326l1(list, 2);
                c5155q8.m8506Y(815067512);
                if (m2326l1.isEmpty()) {
                    enumC12436d = enumC12436d2;
                    list2 = list3;
                    c5112u = c5112u4;
                    c5155q2 = c5155q8;
                    r22 = 0;
                    z8 = true;
                } else {
                    C0181A m591a3 = AbstractC0266y.m591a(AbstractC0240l.m577h(10), c7728g3, c5155q8, 6);
                    int i17 = c5155q8.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q8.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q8, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q8.m8513c0();
                    if (c5155q8.f20739O) {
                        c5155q8.m8532m(c1388j3);
                    } else {
                        c5155q8.m8531l0();
                    }
                    C1386i c1386i6 = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i6, c5155q8, m591a3);
                    C1386i c1386i7 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i7, c5155q8, m8533n4);
                    C1386i c1386i8 = C1390k.f4896g;
                    list2 = list3;
                    if (c5155q8.f20739O) {
                        c5112u2 = c5112u4;
                    } else {
                        c5112u2 = c5112u4;
                    }
                    AbstractC10303E.m16437A(i17, c5155q8, i17, c1386i8);
                    C1386i c1386i9 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i9, c5155q8, m13360c4);
                    m9872p("Continue watching", null, c5155q8, 6, 2);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(12), c7729h, c5155q8, 6);
                    int i18 = c5155q8.f20740P;
                    InterfaceC5142j0 m8533n5 = c5155q8.m8533n();
                    InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q8, c7735n);
                    c5155q8.m8513c0();
                    if (c5155q8.f20739O) {
                        c5155q8.m8532m(c1388j3);
                    } else {
                        c5155q8.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i6, c5155q8, m589b2);
                    AbstractC5157r.m8579d0(c1386i7, c5155q8, m8533n5);
                    if (c5155q8.f20739O || !AbstractC5444k.m9023c(c5155q8.m8497O(), Integer.valueOf(i18))) {
                        AbstractC10303E.m16437A(i18, c5155q8, i18, c1386i8);
                    }
                    AbstractC5157r.m8579d0(c1386i9, c5155q8, m13360c5);
                    c5155q8.m8506Y(-1629281791);
                    for (C0799B c0799b : m2326l1) {
                        Map map6 = map2;
                        C5155q c5155q9 = c5155q8;
                        m9866j(c0799b, (MediaListEntry) map6.get(Integer.valueOf(c0799b.f2861a)), interfaceC5042c, c0269z0.mo536a(c7735n, 1.0f, true), c5155q9, (i9 >> 3) & 896);
                        c5155q8 = c5155q9;
                        map2 = map6;
                    }
                    C5155q c5155q10 = c5155q8;
                    enumC12436d = enumC12436d2;
                    c5112u = c5112u2;
                    r22 = 0;
                    z8 = true;
                    c5155q10.m8536q(false);
                    c5155q10.m8506Y(-1629275948);
                    if (m2326l1.size() == 1) {
                        AbstractC4759u.m7893n(c5155q10, c0269z0.mo536a(c7735n, 1.0f, true));
                    }
                    AbstractC5147m.m8422A(c5155q10, false, true, true);
                    c5155q2 = c5155q10;
                }
                c5155q2.m8536q(r22);
                if (!list2.isEmpty()) {
                    int i19 = 10;
                    C0181A m591a4 = AbstractC0266y.m591a(AbstractC0240l.m577h(10), c7728g3, c5155q2, 6);
                    int i20 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n6 = c5155q2.m8533n();
                    InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q2, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j4 = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j4);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a4);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n6);
                    C1386i c1386i10 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i20))) {
                        AbstractC10303E.m16437A(i20, c5155q2, i20, c1386i10);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c6);
                    c5155q2.m8506Y(5004770);
                    boolean z13 = i16 == 67108864;
                    Object m8497O5 = c5155q2.m8497O();
                    if (z13 || m8497O5 == c5112u) {
                        m8497O5 = new C3974x1(interfaceC5042c2, i19);
                        c5155q2.m8525i0(m8497O5);
                    }
                    c5155q2.m8536q(r22);
                    m9872p("Recent activity", new C0911j("View all", (InterfaceC5040a) m8497O5), c5155q2, 6, r22);
                    c5155q2.m8506Y(-2110083796);
                    Iterator it2 = AbstractC1147p.m2326l1(list2, 3).iterator();
                    while (it2.hasNext()) {
                        m9863g((MediaListEntry) it2.next(), c5155q2, r22);
                    }
                    c5155q2.m8536q(r22);
                    c5155q2.m8536q(z8);
                }
                c5155q2.m8536q(r22);
                c5155q3 = c5155q2;
            }
            m9858b(enumC12436d, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, c5155q3, (i9 >> 9) & 8176);
            c5155q3.m8536q(z8);
            c5155q4 = c5155q3;
        }
        C5154p0 m8541v = c5155q4.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(c5990j, list, interfaceC5042c, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, enumC6008s, interfaceC5042c2, i8) { // from class: a5.e

                /* renamed from: n */
                public final /* synthetic */ C5990j f23728n;

                /* renamed from: o */
                public final /* synthetic */ List f23729o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5042c f23730p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5040a f23731q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5040a f23732r;

                /* renamed from: s */
                public final /* synthetic */ InterfaceC5040a f23733s;

                /* renamed from: t */
                public final /* synthetic */ EnumC6008s f23734t;

                /* renamed from: u */
                public final /* synthetic */ InterfaceC5042c f23735u;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1572937);
                    EnumC6008s enumC6008s3 = this.f23734t;
                    InterfaceC5042c interfaceC5042c3 = this.f23735u;
                    AbstractC5988i.m9860d(C5971a.this, this.f23728n, this.f23729o, this.f23730p, this.f23731q, this.f23732r, this.f23733s, enumC6008s3, interfaceC5042c3, (C5155q) obj4, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r10.m8497O(), java.lang.Integer.valueOf(r15)) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0133, code lost:
    
        if (r8 == null) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9861e(Viewer viewer, EnumC12436d enumC12436d, String str, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        C1616k0 c1616k0;
        String str2;
        C1386i c1386i;
        C1388j c1388j;
        C1386i c1386i2;
        C7735n c7735n;
        int i9;
        C1616k0 c1616k02;
        boolean z8;
        C1388j c1388j2;
        C1386i c1386i3;
        String str3;
        EnumC12436d enumC12436d2;
        C7735n c7735n2;
        boolean z9;
        boolean z10;
        UserAvatar avatar;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(interfaceC5040a, "onSync");
        c5155q2.m8509a0(1592403901);
        int i10 = i8 | (c5155q2.m8520g(viewer) ? 4 : 2) | (c5155q2.m8516e(enumC12436d == null ? -1 : enumC12436d.ordinal()) ? 32 : 16) | (c5155q2.m8520g(str) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024) | (c5155q2.m8524i(interfaceC5040a2) ? 16384 : 8192);
        if ((i10 & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            enumC12436d2 = enumC12436d;
        } else {
            C1616k0 c1616k03 = (C1616k0) c5155q2.m8530l(AbstractC1652w0.f5736p);
            C7735n c7735n3 = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
            C0222c c0222c = AbstractC0240l.f808c;
            C7728g c7728g = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, c5155q2, 0);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j3 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j3);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i4 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m591a);
            C1386i c1386i5 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n);
            C1386i c1386i6 = C1390k.f4896g;
            if (c5155q2.f20739O) {
                c1616k0 = c1616k03;
            } else {
                c1616k0 = c1616k03;
            }
            AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i6);
            C1386i c1386i7 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c);
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n3, 1.0f), 132);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10216g);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j3);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m587e);
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i6);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            if (viewer != null && (str2 = viewer.getBannerImage()) != null) {
                if (AbstractC7049p.m12354c1(str2)) {
                    str2 = null;
                }
            }
            str2 = str;
            String str4 = str2;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n3, 1.0f), 104), AbstractC1523g.m3266b(14)), C10548x.m17061c(0.06f, AbstractC7504j.m13028f(c5155q2)), AbstractC10513V.f44630a);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10176b);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j3);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m587e2);
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n3);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i6);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c3);
            c5155q2.m8506Y(2144264940);
            if (str4 != null) {
                c7735n = c7735n3;
                c1386i2 = c1386i5;
                c1386i = c1386i6;
                c1388j = c1388j3;
                i9 = i10;
                c1616k02 = c1616k0;
                z8 = false;
                AbstractC7585p.m13184c(str4, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573296, 4024);
                c5155q2 = c5155q;
            } else {
                c1386i = c1386i6;
                c1388j = c1388j3;
                c1386i2 = c1386i5;
                c7735n = c7735n3;
                i9 = i10;
                c1616k02 = c1616k0;
                z8 = false;
            }
            c5155q2.m8536q(z8);
            FillElement fillElement = AbstractC6079e.f24408c;
            Float valueOf = Float.valueOf(0.0f);
            long j8 = C10548x.f44714b;
            AbstractC0254s.m583a(AbstractC6065a.m10175a(fillElement, C2792A.m5119z(new C0911j[]{new C0911j(valueOf, new C10548x(C10548x.m17061c(0.15f, j8))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.65f, j8)))}, 0.0f, 0.0f, 14)), c5155q2, 6);
            float f8 = 4;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31601o), f8);
            C0222c c0222c2 = AbstractC0240l.f806a;
            C0265x0 m589b = AbstractC0261v0.m589b(c0222c2, C7723b.f31608v, c5155q2, 0);
            int i14 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m10197h);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c1388j2 = c1388j;
                c5155q2.m8532m(c1388j2);
            } else {
                c1388j2 = c1388j;
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m589b);
            C1386i c1386i8 = c1386i2;
            AbstractC5157r.m8579d0(c1386i8, c5155q2, m8533n4);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                c1386i3 = c1386i;
                AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i3);
            } else {
                c1386i3 = c1386i;
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c4);
            m9864h(AbstractC5427e.m8940x(), "Sync now", interfaceC5040a, c5155q2, ((i9 >> 3) & 896) | 48);
            c5155q2.m8506Y(1699667187);
            if (interfaceC5040a2 != null) {
                m9864h(AbstractC4881d.m8117w(), "Close", interfaceC5040a2, c5155q2, ((i9 >> 6) & 896) | 48);
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
            String large = (viewer == null || (avatar = viewer.getAvatar()) == null) ? null : avatar.getLarge();
            C4370i0 c4370i0 = AbstractC7504j.m13023a(c5155q2).f30948a;
            C1522f c1522f = AbstractC1523g.f5359a;
            m9859c(large, AbstractC10102f.m16044K(AbstractC6079e.m10221l(AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31605s), 12, 0.0f, 0.0f, 0.0f, 14), 76), 3, c4370i0.f16781n, c1522f), c1522f, c5155q2, 0);
            c5155q2.m8536q(true);
            C7735n c7735n4 = c7735n;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n4, 0.0f, 8, 0.0f, 0.0f, 13);
            C7729h c7729h = C7723b.f31609w;
            C0265x0 m589b2 = AbstractC0261v0.m589b(c0222c2, c7729h, c5155q2, 48);
            int i15 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n5 = c5155q2.m8533n();
            InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q2, m10201l);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m589b2);
            AbstractC5157r.m8579d0(c1386i8, c5155q2, m8533n5);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c5);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q2, 0);
            int i16 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n6 = c5155q2.m8533n();
            InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q2, layoutWeightElement);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m591a2);
            AbstractC5157r.m8579d0(c1386i8, c5155q2, m8533n6);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q2, i16, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c6);
            if (viewer == null || (str3 = viewer.getName()) == null) {
                str3 = "Your account";
            }
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C1386i c1386i9 = c1386i3;
            C1388j c1388j4 = c1388j2;
            AbstractC4237E3.m7395b(str3, null, AbstractC7504j.m13028f(c5155q2), 0L, C4871t.f19476w, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16145f, c5155q, 196608, 3120, 55258);
            c5155q2 = c5155q;
            c5155q2.m8506Y(387318042);
            if (enumC12436d != null) {
                InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n4, 0.0f, f8, 0.0f, 0.0f, 13);
                C0265x0 m589b3 = AbstractC0261v0.m589b(c0222c2, c7729h, c5155q2, 48);
                int i17 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n7 = c5155q2.m8533n();
                InterfaceC7738q m13360c7 = AbstractC7739r.m13360c(c5155q2, m10201l2);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j4);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m589b3);
                AbstractC5157r.m8579d0(c1386i8, c5155q2, m8533n7);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i17))) {
                    AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i9);
                }
                AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c7);
                enumC12436d2 = enumC12436d;
                AbstractC10108l.m16106I(AbstractC4759u.m7873Q(enumC12436d2 == EnumC12436d.f52428o ? R.drawable.ic_brand_anilist : R.drawable.ic_brand_mal, 0, c5155q2), null, AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n4, 16), AbstractC1523g.m3266b(f8)), null, null, 0.0f, null, c5155q, 48, 120);
                c7735n2 = c7735n4;
                AbstractC4237E3.m7395b(enumC12436d2.f52431m.concat(" connected"), AbstractC6075a.m10201l(c7735n4, 6, 0.0f, 0.0f, 0.0f, 14), AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16153n, c5155q, 48, 0, 65528);
                c5155q2 = c5155q;
                z9 = true;
                c5155q2.m8536q(true);
            } else {
                enumC12436d2 = enumC12436d;
                c7735n2 = c7735n4;
                z9 = true;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(z9);
            String name = viewer != null ? viewer.getName() : null;
            c5155q2.m8506Y(-820320942);
            if (enumC12436d2 != null && name != null && !AbstractC7049p.m12354c1(name)) {
                C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                C1522f m3265a = AbstractC1523g.m3265a();
                long m6859a = m6858c.m6859a(C10548x.f44720h);
                long m6864f = m6858c.m6864f(AbstractC7504j.m13028f(c5155q2));
                C11700w m16105H = AbstractC10108l.m16105H(1, C10548x.m17061c(0.5f, AbstractC7504j.m13028f(c5155q2)));
                InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n2, m6858c, m3265a, 0.0f, c5155q2, 6, 4);
                c5155q2.m8506Y(-1224400529);
                C1616k0 c1616k04 = c1616k02;
                boolean m8524i = c5155q2.m8524i(c1616k04) | ((i9 & 112) == 32) | c5155q2.m8520g(name);
                Object m8497O = c5155q2.m8497O();
                if (m8524i || m8497O == C5145l.f20694a) {
                    z10 = false;
                    m8497O = new C5978d(c1616k04, enumC12436d2, name, 0 == true ? 1 : 0);
                    c5155q2.m8525i0(m8497O);
                } else {
                    z10 = false;
                }
                c5155q2.m8536q(z10);
                C5155q c5155q3 = c5155q2;
                AbstractC4358f3.m7463b((InterfaceC5040a) m8497O, m6856a, false, m3265a, m6859a, m6864f, 0.0f, m16105H, null, AbstractC5994l.f23787a, c5155q3, 0, 708);
                c5155q2 = c5155q3;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4787l(viewer, enumC12436d2, str, interfaceC5040a, interfaceC5040a2, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0497, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r7.m8497O(), java.lang.Integer.valueOf(r12)) == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01b6, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r7.m8497O(), java.lang.Integer.valueOf(r10)) == false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0347  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9862f(Map map, boolean z8, C5155q c5155q, int i8) {
        int i9;
        boolean z9;
        String str;
        C7729h c7729h;
        C2792A c2792a;
        long j8;
        float[] fArr;
        String str2;
        long j9;
        long m17061c;
        C6433e c6433e;
        int i10;
        int m6301E;
        C0269z0 c0269z0;
        long j10;
        long m17061c2;
        boolean z10;
        int i11;
        C0269z0 c0269z02;
        C6433e c6433e2;
        C7728g c7728g;
        LocalDate localDate;
        C7735n c7735n;
        int i12;
        ChronoLocalDate chronoLocalDate;
        float f8;
        int i13;
        int i14;
        boolean z11;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(map, "days");
        c5155q2.m8509a0(153339501);
        if (((i8 | (c5155q2.m8524i(map) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16)) & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            LocalDate now = LocalDate.now();
            LocalDate minusWeeks = now.minusDays(now.getDayOfWeek().getValue() - 1).minusWeeks(19L);
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, 140);
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                arrayList.add(minusWeeks.plusDays(it.mo2221a()));
            }
            Iterator it2 = arrayList.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Integer num = (Integer) map.get(Long.valueOf(((LocalDate) it2.next()).toEpochDay()));
            int intValue = num != null ? num.intValue() : 0;
            while (it2.hasNext()) {
                Integer num2 = (Integer) map.get(Long.valueOf(((LocalDate) it2.next()).toEpochDay()));
                int intValue2 = num2 != null ? num2.intValue() : 0;
                if (intValue < intValue2) {
                    intValue = intValue2;
                }
            }
            if (intValue < 1) {
                intValue = 1;
            }
            if (arrayList.isEmpty()) {
                i9 = 0;
            } else {
                int size = arrayList.size();
                i9 = 0;
                int i15 = 0;
                while (i15 < size) {
                    Object obj = arrayList.get(i15);
                    i15++;
                    LocalDate localDate2 = (LocalDate) obj;
                    if (!localDate2.isAfter(now)) {
                        Integer num3 = (Integer) map.get(Long.valueOf(localDate2.toEpochDay()));
                        if ((num3 != null ? num3.intValue() : 0) > 0) {
                            z9 = true;
                            if (!z9 && (i9 = i9 + 1) < 0) {
                                AbstractC1148q.m2352o0();
                                throw null;
                            }
                        }
                    }
                    z9 = false;
                    if (!z9) {
                    }
                }
            }
            long epochDay = now.toEpochDay();
            Integer num4 = (Integer) map.get(Long.valueOf(epochDay));
            if ((num4 != null ? num4.intValue() : 0) <= 0) {
                epochDay--;
            }
            int i16 = 0;
            while (true) {
                Integer num5 = (Integer) map.get(Long.valueOf(epochDay));
                if ((num5 != null ? num5.intValue() : 0) <= 0) {
                    break;
                }
                i16++;
                epochDay--;
            }
            int i17 = i9;
            long m17061c3 = C10548x.m17061c(0.07f, AbstractC7504j.m13028f(c5155q2));
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m9882z = m9882z(c5155q2, AbstractC6079e.m10214e(c7735n2, 1.0f));
            C0230g m577h = AbstractC0240l.m577h(8);
            float f9 = 32;
            C7728g c7728g2 = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(m577h, c7728g2, c5155q2, 6);
            int i18 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m9882z);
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
            if (c5155q2.f20739O) {
                str = "days";
            } else {
                str = "days";
            }
            AbstractC10303E.m16437A(i18, c5155q2, i18, c1386i3);
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            m9873q("Your activity", z8 ? "Last 20 weeks · AniList activity and episodes watched here" : "Last 20 weeks · episodes finished on this device", c5155q2, 6);
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n2, f9, 0.0f, 0.0f, 0.0f, 14);
            C7735n c7735n3 = c7735n2;
            C0222c c0222c = AbstractC0240l.f806a;
            C7729h c7729h2 = C7723b.f31608v;
            ChronoLocalDate chronoLocalDate2 = now;
            C0265x0 m589b = AbstractC0261v0.m589b(c0222c, c7729h2, c5155q2, 0);
            int i19 = c5155q2.f20740P;
            int i20 = i16;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
            c5155q2.m8513c0();
            int i21 = intValue;
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i19))) {
                AbstractC10303E.m16437A(i19, c5155q2, i19, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            C0269z0 c0269z03 = C0269z0.f889a;
            c5155q2.m8506Y(-1143628429);
            C6433e it3 = AbstractC3487a.m6345m0(0, 20).iterator();
            while (it3.f25940o) {
                int mo2221a = it3.mo2221a();
                LocalDate plusWeeks = minusWeeks.plusWeeks(mo2221a);
                if (mo2221a != 0 && plusWeeks.getMonth() == plusWeeks.minusWeeks(1L).getMonth()) {
                    z10 = false;
                    InterfaceC7738q mo536a = c0269z03.mo536a(c7735n3, 1.0f, true);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    i11 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, mo536a);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8531l0();
                    } else {
                        c5155q2.m8532m(c1388j2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n3);
                    C1386i c1386i5 = C1390k.f4896g;
                    if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i5);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c3);
                    c5155q2.m8506Y(-53488757);
                    if (z10) {
                        c0269z02 = c0269z03;
                        c6433e2 = it3;
                        c7728g = c7728g2;
                        localDate = minusWeeks;
                        c7735n = c7735n3;
                        i12 = i17;
                        chronoLocalDate = chronoLocalDate2;
                        f8 = f9;
                        i13 = i20;
                        i14 = i21;
                        z11 = false;
                    } else {
                        String displayName = plusWeeks.getMonth().getDisplayName(TextStyle.SHORT, Locale.getDefault());
                        AbstractC5444k.m9027g(displayName, "getDisplayName(...)");
                        String upperCase = displayName.toUpperCase(Locale.ROOT);
                        AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                        c6433e2 = it3;
                        c7728g = c7728g2;
                        chronoLocalDate = chronoLocalDate2;
                        f8 = f9;
                        i13 = i20;
                        i14 = i21;
                        localDate = minusWeeks;
                        c7735n = c7735n3;
                        c0269z02 = c0269z03;
                        i12 = i17;
                        z11 = false;
                        AbstractC4237E3.m7395b(upperCase, AbstractC6079e.m10230u(c7735n3, c7728g2, true), AbstractC7504j.m13029g(c5155q2), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 48, 3456, 53240);
                        c5155q2 = c5155q;
                    }
                    c5155q2.m8536q(z11);
                    c5155q2.m8536q(true);
                    it3 = c6433e2;
                    chronoLocalDate2 = chronoLocalDate;
                    minusWeeks = localDate;
                    i21 = i14;
                    i17 = i12;
                    i20 = i13;
                    f9 = f8;
                    c7735n3 = c7735n;
                    c7728g2 = c7728g;
                    c0269z03 = c0269z02;
                }
                z10 = true;
                InterfaceC7738q mo536a2 = c0269z03.mo536a(c7735n3, 1.0f, true);
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
                i11 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n32 = c5155q2.m8533n();
                InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q2, mo536a2);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j22 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n32);
                C1386i c1386i52 = C1390k.f4896g;
                if (!c5155q2.f20739O) {
                }
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i52);
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c32);
                c5155q2.m8506Y(-53488757);
                if (z10) {
                }
                c5155q2.m8536q(z11);
                c5155q2.m8536q(true);
                it3 = c6433e2;
                chronoLocalDate2 = chronoLocalDate;
                minusWeeks = localDate;
                i21 = i14;
                i17 = i12;
                i20 = i13;
                f9 = f8;
                c7735n3 = c7735n;
                c7728g2 = c7728g;
                c0269z03 = c0269z02;
            }
            C0269z0 c0269z04 = c0269z03;
            C7728g c7728g3 = c7728g2;
            LocalDate localDate3 = minusWeeks;
            int i22 = i17;
            ChronoLocalDate chronoLocalDate3 = chronoLocalDate2;
            float f10 = f9;
            int i23 = i20;
            int i24 = i21;
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h2, c5155q2, 0);
            int i25 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
            C7735n c7735n4 = c7735n3;
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, c7735n4);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j3 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j3);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i6 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m589b2);
            C1386i c1386i7 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n4);
            C1386i c1386i8 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i25))) {
                AbstractC10303E.m16437A(i25, c5155q2, i25, c1386i8);
            }
            C1386i c1386i9 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i9, c5155q2, m13360c4);
            C0269z0 c0269z05 = c0269z04;
            InterfaceC7738q mo536a3 = c0269z05.mo536a(c7735n4, 1.0f, true);
            float f11 = 2;
            C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(f11), c7728g3, c5155q2, 6);
            int i26 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n5 = c5155q2.m8533n();
            InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q2, mo536a3);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j3);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m591a2);
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m8533n5);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i26))) {
                AbstractC10303E.m16437A(i26, c5155q2, i26, c1386i8);
            }
            AbstractC5157r.m8579d0(c1386i9, c5155q2, m13360c5);
            c5155q2.m8506Y(1119807032);
            C6433e it4 = AbstractC3487a.m6345m0(0, 7).iterator();
            while (true) {
                boolean z12 = it4.f25940o;
                c7729h = C7723b.f31609w;
                c2792a = AbstractC10513V.f44630a;
                j8 = f23754b;
                fArr = f23755c;
                if (!z12) {
                    break;
                }
                int mo2221a2 = it4.mo2221a();
                C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q2, 48);
                int i27 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n6 = c5155q2.m8533n();
                InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q2, c7735n4);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j4 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j4);
                } else {
                    c5155q2.m8531l0();
                }
                C1386i c1386i10 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i10, c5155q2, m589b3);
                C1386i c1386i11 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i11, c5155q2, m8533n6);
                C1386i c1386i12 = C1390k.f4896g;
                if (c5155q2.f20739O) {
                    c6433e = it4;
                } else {
                    c6433e = it4;
                }
                AbstractC10303E.m16437A(i27, c5155q2, i27, c1386i12);
                C1386i c1386i13 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i13, c5155q2, m13360c6);
                String str3 = (String) AbstractC1148q.m2345h0("Mon", "", "Wed", "", "Fri", "", "Sun").get(mo2221a2);
                C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o;
                long m13029g = AbstractC7504j.m13029g(c5155q2);
                float f12 = f10;
                C7735n c7735n5 = c7735n4;
                float f13 = f11;
                C6433e c6433e3 = c6433e;
                long j11 = j8;
                C2792A c2792a2 = c2792a;
                C7729h c7729h3 = c7729h2;
                AbstractC4237E3.m7395b(str3, AbstractC6079e.m10225p(c7735n4, f12), m13029g, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q, 48, 3072, 57336);
                c5155q2 = c5155q;
                C0269z0 c0269z06 = c0269z05;
                float f14 = 1.0f;
                InterfaceC7738q mo536a4 = c0269z06.mo536a(c7735n5, 1.0f, true);
                C0265x0 m589b4 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f13), c7729h3, c5155q2, 6);
                int i28 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n7 = c5155q2.m8533n();
                InterfaceC7738q m13360c7 = AbstractC7739r.m13360c(c5155q2, mo536a4);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j4);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i10, c5155q2, m589b4);
                AbstractC5157r.m8579d0(c1386i11, c5155q2, m8533n7);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i28))) {
                    AbstractC10303E.m16437A(i28, c5155q2, i28, c1386i12);
                }
                AbstractC5157r.m8579d0(c1386i13, c5155q2, m13360c7);
                c5155q2.m8506Y(426309029);
                C6433e it5 = AbstractC3487a.m6345m0(0, 20).iterator();
                while (it5.f25940o) {
                    LocalDate localDate4 = localDate3;
                    LocalDate plusDays = localDate4.plusDays((it5.mo2221a() * 7) + mo2221a2);
                    Integer num6 = (Integer) map.get(Long.valueOf(plusDays.toEpochDay()));
                    int intValue3 = num6 != null ? num6.intValue() : 0;
                    if (intValue3 <= 0) {
                        i10 = i24;
                        m6301E = 0;
                    } else {
                        i10 = i24;
                        m6301E = AbstractC3487a.m6301E((int) Math.ceil((intValue3 * 4.0d) / i10), 1, 4);
                    }
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(c0269z06.mo536a(c7735n5, f14, true), f14), AbstractC1523g.m3266b(f13));
                    ChronoLocalDate chronoLocalDate4 = chronoLocalDate3;
                    if (plusDays.isAfter(chronoLocalDate4)) {
                        c0269z0 = c0269z06;
                        m17061c2 = C10548x.f44720h;
                    } else if (m6301E == 0) {
                        c0269z0 = c0269z06;
                        m17061c2 = m17061c3;
                    } else {
                        c0269z0 = c0269z06;
                        j10 = j11;
                        m17061c2 = C10548x.m17061c(fArr[m6301E], j10);
                        C2792A c2792a3 = c2792a2;
                        AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N, m17061c2, c2792a3), c5155q2, 0);
                        localDate3 = localDate4;
                        c2792a2 = c2792a3;
                        i24 = i10;
                        chronoLocalDate3 = chronoLocalDate4;
                        j11 = j10;
                        c0269z06 = c0269z0;
                        f14 = 1.0f;
                    }
                    j10 = j11;
                    C2792A c2792a32 = c2792a2;
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N, m17061c2, c2792a32), c5155q2, 0);
                    localDate3 = localDate4;
                    c2792a2 = c2792a32;
                    i24 = i10;
                    chronoLocalDate3 = chronoLocalDate4;
                    j11 = j10;
                    c0269z06 = c0269z0;
                    f14 = 1.0f;
                }
                AbstractC5147m.m8422A(c5155q2, false, true, true);
                localDate3 = localDate3;
                i24 = i24;
                chronoLocalDate3 = chronoLocalDate3;
                f10 = f12;
                f11 = f13;
                it4 = c6433e3;
                c0269z05 = c0269z06;
                c7735n4 = c7735n5;
                c7729h2 = c7729h3;
            }
            C7735n c7735n6 = c7735n4;
            C0269z0 c0269z07 = c0269z05;
            float f15 = f11;
            AbstractC5147m.m8422A(c5155q2, false, true, true);
            C0265x0 m589b5 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q2, 48);
            int i29 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n8 = c5155q2.m8533n();
            InterfaceC7738q m13360c8 = AbstractC7739r.m13360c(c5155q2, c7735n6);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j5 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j5);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b5);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n8);
            C1386i c1386i14 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i29))) {
                AbstractC10303E.m16437A(i29, c5155q2, i29, c1386i14);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c8);
            C11428g m6777B = AbstractC3656a.m6777B();
            c5155q2.m8506Y(-1128336024);
            long j12 = i23 > 0 ? j8 : AbstractC7504j.m13023a(c5155q2).f30949b;
            c5155q2.m8536q(false);
            AbstractC4239F0.m7398b(m6777B, null, AbstractC6079e.m10221l(c7735n6, 18), j12, c5155q2, 432, 0);
            String m511l = i23 != 0 ? i23 != 1 ? AbstractC0203L.m511l(i23, "-day streak") : "1-day streak" : "No streak yet";
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M c3617m2 = ((C4272L3) c5155q2.m8530l(c5115v0)).f16152m;
            C4871t c4871t = C4871t.f19475v;
            c5155q2.m8506Y(-1128321944);
            long m13029g2 = i23 > 0 ? j8 : AbstractC7504j.m13029g(c5155q2);
            c5155q2.m8536q(false);
            long j13 = j8;
            C2792A c2792a4 = c2792a;
            C7735n c7735n7 = c7735n6;
            AbstractC4237E3.m7395b(m511l, AbstractC6075a.m10201l(c7735n6, 6, 0.0f, 0.0f, 0.0f, 14), m13029g2, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 196656, 0, 65496);
            AbstractC4759u.m7893n(c5155q, c0269z07.mo536a(c7735n7, 1.0f, true));
            AbstractC4237E3.m7395b("Less", null, AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16154o, c5155q, 6, 0, 65530);
            c5155q.m8506Y(-1128312912);
            C6433e it6 = new C6434f(4).iterator();
            while (it6.f25940o) {
                int mo2221a3 = it6.mo2221a();
                C7735n c7735n8 = c7735n7;
                InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6079e.m10221l(AbstractC6075a.m10201l(c7735n8, 3, 0.0f, 0.0f, 0.0f, 14), 10), AbstractC1523g.m3266b(f15));
                if (mo2221a3 == 0) {
                    m17061c = m17061c3;
                    j9 = j13;
                } else {
                    j9 = j13;
                    m17061c = C10548x.m17061c(fArr[mo2221a3], j9);
                }
                C2792A c2792a5 = c2792a4;
                AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N2, m17061c, c2792a5), c5155q, 0);
                c2792a4 = c2792a5;
                j13 = j9;
                c7735n7 = c7735n8;
            }
            C7735n c7735n9 = c7735n7;
            c5155q.m8536q(false);
            C5115V0 c5115v02 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b("More", AbstractC6075a.m10201l(c7735n9, 4, 0.0f, 0.0f, 0.0f, 14), AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v02)).f16154o, c5155q, 54, 0, 65528);
            c5155q.m8536q(true);
            if (i22 != 0 || z8) {
                str2 = i22 + " active " + (i22 == 1 ? "day" : str) + " in the last 20 weeks";
            } else {
                str2 = "Watch an episode here to start your activity history.";
            }
            AbstractC4237E3.m7395b(str2, null, AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v02)).f16151l, c5155q, 0, 0, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3909k1(map, z8, i8, 1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b8  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9863g(final MediaListEntry mediaListEntry, C5155q c5155q, final int i8) {
        C0911j c0911j;
        double score;
        Double valueOf;
        int i9;
        C1386i c1386i;
        int i10;
        String m8427F;
        C5155q c5155q2 = c5155q;
        final int i11 = 1;
        final int i12 = 0;
        AbstractC5444k.m9028h(mediaListEntry, "entry");
        c5155q2.m8509a0(2037239825);
        if ((((c5155q2.m8524i(mediaListEntry) ? 4 : 2) | i8) & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            Media media = mediaListEntry.getMedia();
            if (media == null) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new InterfaceC5044e(mediaListEntry, i8, i12) { // from class: a5.c

                        /* renamed from: m */
                        public final /* synthetic */ int f23706m;

                        /* renamed from: n */
                        public final /* synthetic */ MediaListEntry f23707n;

                        {
                            this.f23706m = i12;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i13 = this.f23706m;
                            C5155q c5155q3 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i13) {
                                case 0:
                                    AbstractC5988i.m9863g(this.f23707n, c5155q3, AbstractC5157r.m8587h0(1));
                                    break;
                                default:
                                    AbstractC5988i.m9863g(this.f23707n, c5155q3, AbstractC5157r.m8587h0(1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            String preferred = media.getTitle().getPreferred();
            String status = mediaListEntry.getStatus();
            if (status != null) {
                switch (status.hashCode()) {
                    case -1941992146:
                        if (status.equals("PAUSED")) {
                            c0911j = new C0911j(AbstractC1965l.m4128y(), AbstractC5147m.m8427F("Paused ", preferred));
                            break;
                        }
                        break;
                    case -1651248224:
                        if (status.equals("DROPPED")) {
                            c0911j = new C0911j(AbstractC5852a.m9643F(), AbstractC5147m.m8427F("Dropped ", preferred));
                            break;
                        }
                        break;
                    case 1383663147:
                        if (status.equals("COMPLETED")) {
                            c0911j = new C0911j(AbstractC1965l.m4121q(), AbstractC5147m.m8427F("Completed ", preferred));
                            break;
                        }
                        break;
                    case 1844922713:
                        if (status.equals("CURRENT")) {
                            C11428g m6312Q = AbstractC3487a.m6312Q();
                            if (mediaListEntry.getProgress() > 0) {
                                m8427F = "Watched episode " + mediaListEntry.getProgress() + " of " + preferred;
                            } else {
                                m8427F = AbstractC5147m.m8427F("Started ", preferred);
                            }
                            c0911j = new C0911j(m6312Q, m8427F);
                            break;
                        }
                        break;
                    case 2131284039:
                        if (status.equals("REPEATING")) {
                            c0911j = new C0911j(AbstractC1302e.m2698F(), AbstractC5147m.m8427F("Rewatching ", preferred));
                            break;
                        }
                        break;
                }
                C11428g c11428g = (C11428g) c0911j.f3268m;
                String str = (String) c0911j.f3269n;
                String obj = DateUtils.getRelativeTimeSpanString(mediaListEntry.getUpdatedAt() * 1000, System.currentTimeMillis(), 60000L).toString();
                score = mediaListEntry.getScore();
                valueOf = Double.valueOf(score);
                String str2 = null;
                if (score <= 0.0d) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    double doubleValue = valueOf.doubleValue();
                    str2 = AbstractC5147m.m8443n("Rated ", doubleValue % 1.0d == 0.0d ? String.valueOf((int) doubleValue) : String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue)}, 1)), "/10");
                }
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{obj, str2}), " · ", null, null, 0, null, null, 62);
                C7735n c7735n = C7735n.f31624m;
                InterfaceC7738q m9882z = m9882z(c5155q2, AbstractC6079e.m10214e(c7735n, 1.0f));
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
                i9 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m9882z);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                C1386i c1386i2 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m589b);
                C1386i c1386i3 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
                c1386i = C1390k.f4896g;
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                    AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 40), AbstractC1523g.f5359a);
                long m17061c = C10548x.m17061c(0.08f, AbstractC7504j.m13028f(c5155q2));
                C2792A c2792a = AbstractC10513V.f44630a;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c, c2792a);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                i10 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10176b);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e);
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                AbstractC4239F0.m7398b(c11428g, null, AbstractC6079e.m10221l(c7735n, 20), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, c5155q2, 432, 0);
                c5155q2.m8536q(true);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                InterfaceC7738q m10199j = AbstractC6075a.m10199j(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 12, 0.0f, 2);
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
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n3);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c3);
                C5115V0 c5115v0 = AbstractC4277M3.f16205a;
                AbstractC4237E3.m7395b(str, null, AbstractC7504j.m13028f(c5155q2), 0L, C4871t.f19474u, null, 0L, null, 0L, 2, false, 2, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16150k, c5155q, 196608, 3120, 55258);
                AbstractC4237E3.m7395b(m2306R0, null, AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16151l, c5155q, 0, 3072, 57338);
                c5155q2 = c5155q;
                i11 = 1;
                c5155q2.m8536q(true);
                AbstractC7585p.m13184c(media.getCoverImage().getBest(), null, AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10222m(c7735n, 44, 60), AbstractC1523g.m3266b(8)), C10548x.m17061c(0.06f, AbstractC7504j.m13028f(c5155q2)), c2792a), null, C1029i.f3679a, c5155q2, 1572912, 4024);
                c5155q2.m8536q(true);
            }
            c0911j = new C0911j(AbstractC4587d.m7652n(), AbstractC5147m.m8427F("Planned ", preferred));
            C11428g c11428g2 = (C11428g) c0911j.f3268m;
            String str3 = (String) c0911j.f3269n;
            String obj2 = DateUtils.getRelativeTimeSpanString(mediaListEntry.getUpdatedAt() * 1000, System.currentTimeMillis(), 60000L).toString();
            score = mediaListEntry.getScore();
            valueOf = Double.valueOf(score);
            String str22 = null;
            if (score <= 0.0d) {
            }
            if (valueOf != null) {
            }
            String m2306R02 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{obj2, str22}), " · ", null, null, 0, null, null, 62);
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m9882z2 = m9882z(c5155q2, AbstractC6079e.m10214e(c7735n2, 1.0f));
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m9882z2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
            }
            C1386i c1386i22 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i22, c5155q2, m589b2);
            C1386i c1386i32 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i32, c5155q2, m8533n4);
            c1386i = C1390k.f4896g;
            if (!c5155q2.f20739O) {
            }
            AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i);
            C1386i c1386i42 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i42, c5155q2, m13360c4);
            InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n2, 40), AbstractC1523g.f5359a);
            long m17061c2 = C10548x.m17061c(0.08f, AbstractC7504j.m13028f(c5155q2));
            C2792A c2792a2 = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(m16047N2, m17061c2, c2792a2);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
            i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n22 = c5155q2.m8533n();
            InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q2, m10176b2);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
            }
            AbstractC5157r.m8579d0(c1386i22, c5155q2, m587e2);
            AbstractC5157r.m8579d0(c1386i32, c5155q2, m8533n22);
            if (!c5155q2.f20739O) {
            }
            AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            AbstractC5157r.m8579d0(c1386i42, c5155q2, m13360c22);
            AbstractC4239F0.m7398b(c11428g2, null, AbstractC6079e.m10221l(c7735n2, 20), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, c5155q2, 432, 0);
            c5155q2.m8536q(true);
            if (1.0f > 0.0d) {
            }
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new InterfaceC5044e(mediaListEntry, i8, i11) { // from class: a5.c

                /* renamed from: m */
                public final /* synthetic */ int f23706m;

                /* renamed from: n */
                public final /* synthetic */ MediaListEntry f23707n;

                {
                    this.f23706m = i11;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj22) {
                    int i132 = this.f23706m;
                    C5155q c5155q3 = (C5155q) obj3;
                    ((Integer) obj22).getClass();
                    switch (i132) {
                        case 0:
                            AbstractC5988i.m9863g(this.f23707n, c5155q3, AbstractC5157r.m8587h0(1));
                            break;
                        default:
                            AbstractC5988i.m9863g(this.f23707n, c5155q3, AbstractC5157r.m8587h0(1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: h */
    public static final void m9864h(C11428g c11428g, String str, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(1968514398);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c11428g) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(str) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 256 : 128;
        }
        int i10 = i9;
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            AbstractC4362g2.m7468c(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6079e.m10221l(C7735n.f31624m, 40), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 6, 4), false, m6858c.m6866h(AbstractC4362g2.m7475j(C10548x.m17061c(0.35f, C10548x.f44714b), C10548x.f44717e, 0L, c5155q, 12)), AbstractC6929b.m12224b(1816148769, new C3979y1(c11428g, 4, str), c5155q), c5155q, ((i10 >> 6) & 14) | 196608, 20);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(c11428g, str, interfaceC5040a, i8, 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, int] */
    /* renamed from: i */
    public static final void m9865i(String str, String str2, List list, C5155q c5155q, int i8) {
        int i9;
        C5155q c5155q2;
        int i10;
        int i11;
        C7735n c7735n;
        float f8;
        ?? r3;
        C5155q c5155q3;
        int i12;
        float f9;
        C5155q c5155q4 = c5155q;
        AbstractC5444k.m9028h(list, "items");
        c5155q4.m8509a0(1335340512);
        if (((i8 | (c5155q4.m8524i(list) ? 256 : 128)) & 147) == 146 && c5155q4.m8487E()) {
            c5155q4.m8500S();
            c5155q2 = c5155q4;
        } else {
            List list2 = list;
            Iterator it = list2.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            int intValue = ((Number) ((C0911j) it.next()).f3269n).intValue();
            while (it.hasNext()) {
                int intValue2 = ((Number) ((C0911j) it.next()).f3269n).intValue();
                if (intValue < intValue2) {
                    intValue = intValue2;
                }
            }
            if (intValue < 1) {
                intValue = 1;
            }
            Iterator it2 = list.iterator();
            int i13 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i9 = -1;
                    break;
                } else {
                    if (((Number) ((C0911j) it2.next()).f3269n).intValue() == intValue) {
                        i9 = i13;
                        break;
                    }
                    i13++;
                }
            }
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m9882z = m9882z(c5155q4, AbstractC6079e.m10214e(c7735n2, 1.0f));
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(10), C7723b.f31611y, c5155q4, 6);
            int i14 = c5155q4.f20740P;
            InterfaceC5142j0 m8533n = c5155q4.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m9882z);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q4.m8513c0();
            if (c5155q4.f20739O) {
                c5155q4.m8532m(c1388j);
            } else {
                c5155q4.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q4, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q4, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q4, i14, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q4, m13360c);
            m9873q(str, str2, c5155q4, 54);
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n2, 1.0f), 120);
            float f10 = 4;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f10), C7723b.f31610x, c5155q4, 54);
            int i15 = c5155q4.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q4.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q4, m10216g);
            c5155q4.m8513c0();
            int i16 = intValue;
            if (c5155q4.f20739O) {
                c5155q4.m8532m(c1388j);
            } else {
                c5155q4.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q4, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q4, m8533n2);
            if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q4, i15, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q4, m13360c2);
            C0269z0 c0269z0 = C0269z0.f889a;
            c5155q4.m8506Y(1982112602);
            int i17 = 0;
            for (Object obj : list2) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                int intValue3 = ((Number) ((C0911j) obj).f3269n).intValue();
                InterfaceC7738q mo536a = c0269z0.mo536a(c7735n2, 1.0f, true);
                C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q4, 48);
                int i19 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q4.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q4, mo536a);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8532m(c1388j2);
                } else {
                    c5155q4.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m591a2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n3);
                C1386i c1386i5 = C1390k.f4896g;
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i19))) {
                    AbstractC10303E.m16437A(i19, c5155q4, i19, c1386i5);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c3);
                c5155q4.m8506Y(-308165464);
                if (i17 == i9) {
                    String valueOf = String.valueOf(intValue3);
                    C3617M c3617m = ((C4272L3) c5155q4.m8530l(AbstractC4277M3.f16205a)).f16154o;
                    C4871t c4871t = C4871t.f19475v;
                    long m13028f = AbstractC7504j.m13028f(c5155q4);
                    i11 = i9;
                    i10 = intValue3;
                    c7735n = c7735n2;
                    f8 = f10;
                    r3 = 0;
                    C5155q c5155q5 = c5155q4;
                    i12 = i16;
                    AbstractC4237E3.m7395b(valueOf, null, m13028f, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q5, 196608, 0, 65498);
                    c5155q3 = c5155q5;
                } else {
                    i10 = intValue3;
                    i11 = i9;
                    c7735n = c7735n2;
                    f8 = f10;
                    r3 = 0;
                    c5155q3 = c5155q4;
                    i12 = i16;
                }
                c5155q3.m8536q(r3);
                C7735n c7735n3 = c7735n;
                InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
                int i20 = i10;
                if (i20 == 0) {
                    f9 = 2;
                } else {
                    float f11 = (i20 * 96.0f) / i12;
                    f9 = 4.0f;
                    if (f11 >= 4.0f) {
                        f9 = f11;
                    }
                }
                float f12 = f8;
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10216g(m10214e, f9), AbstractC1523g.m3267c(f12, f12, 0.0f, 12));
                c5155q3.m8506Y(-308148943);
                long m17061c = i20 == 0 ? C10548x.m17061c(0.12f, AbstractC7504j.m13028f(c5155q3)) : f23753a;
                c5155q3.m8536q(r3);
                AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N, m17061c, AbstractC10513V.f44630a), c5155q3, r3);
                c5155q3.m8536q(true);
                i16 = i12;
                c5155q4 = c5155q3;
                c7735n2 = c7735n3;
                f10 = f12;
                i17 = i18;
                i9 = i11;
            }
            c5155q2 = c5155q4;
            C7735n c7735n4 = c7735n2;
            float f13 = 1.0f;
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f10), C7723b.f31608v, c5155q2, 6);
            int i21 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, c7735n4);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j3 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j3);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n4);
            C1386i c1386i6 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i21))) {
                AbstractC10303E.m16437A(i21, c5155q2, i21, c1386i6);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c4);
            c5155q2.m8506Y(-141030450);
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                C7735n c7735n5 = c7735n4;
                C5155q c5155q6 = c5155q2;
                AbstractC4237E3.m7395b((String) ((C0911j) it3.next()).f3268m, c0269z0.mo536a(c7735n5, f13, true), AbstractC7504j.m13029g(c5155q2), 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q6, 0, 3072, 56824);
                c5155q2 = c5155q6;
                c7735n4 = c7735n5;
                f13 = 1.0f;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(str, str2, list, i8, 12);
        }
    }

    /* renamed from: j */
    public static final void m9866j(C0799B c0799b, MediaListEntry mediaListEntry, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        InterfaceC7738q interfaceC7738q2;
        Integer num;
        String str;
        C1386i c1386i;
        String str2;
        String m8427F;
        C1386i c1386i2;
        MediaTitle title;
        Integer averageScore;
        CoverImage coverImage;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(interfaceC5042c, "onResume");
        c5155q2.m8509a0(57645809);
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8524i(c0799b) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8524i(mediaListEntry) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5042c) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i9 |= c5155q2.m8520g(interfaceC7738q2) ? 2048 : 1024;
        } else {
            interfaceC7738q2 = interfaceC7738q;
        }
        int i10 = i9;
        if ((i10 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            boolean m6847i = ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6847i();
            C1522f m3266b = AbstractC1523g.m3266b(12);
            Integer num2 = null;
            Media media = mediaListEntry != null ? mediaListEntry.getMedia() : null;
            if (media == null || (num = media.getEpisodes()) == null || num.intValue() <= 0) {
                num = null;
            }
            double d8 = c0799b.f2864d;
            int i11 = (int) d8;
            float m6300D = num != null ? AbstractC3487a.m6300D((c0799b.m1834c() + (i11 - 1)) / num.intValue(), 0.0f, 1.0f) : c0799b.m1834c();
            Integer num3 = num;
            InterfaceC7738q m6850c = AbstractC3682f.m6850c(interfaceC7738q2, m3266b, 1.025f, c5155q, ((i10 >> 9) & 14) | 384, 4);
            c5155q.m8506Y(-1633490746);
            boolean m8524i = ((i10 & 896) == 256) | c5155q.m8524i(c0799b);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C4932M(interfaceC5042c, c0799b, 2);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m6850c, false, null, null, (InterfaceC5040a) m8497O, 7);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10179e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i3 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i3, c5155q, m591a);
            C1386i c1386i4 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n);
            C1386i c1386i5 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i5);
            }
            C1386i c1386i6 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n, 1.0f), m6847i ? 1.7777778f : 0.72f), m3266b);
            long m17061c = C10548x.m17061c(0.06f, AbstractC7504j.m13028f(c5155q));
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c, c2792a);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i13 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10176b);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q, i13, c1386i5);
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            if (media == null || (coverImage = media.getCoverImage()) == null || (str = coverImage.getBest()) == null) {
                str = c0799b.f2863c;
            }
            AbstractC7585p.m13184c(str, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573296, 4024);
            if (media != null && (averageScore = media.getAverageScore()) != null && averageScore.intValue() > 0) {
                num2 = averageScore;
            }
            c5155q.m8506Y(401775268);
            if (num2 != null) {
                AbstractC3902j.m7095g(num2.intValue(), 0, c5155q, AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31601o), 8));
            }
            c5155q.m8536q(false);
            float f8 = 8;
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31607u), f8), 38);
            C1522f c1522f = AbstractC1523g.f5359a;
            long j8 = C10548x.f44717e;
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(m10221l, c1522f), C10548x.m17061c(0.6f, C10548x.f44714b), c2792a), (float) 1.5d, C10548x.m17061c(0.85f, j8), c1522f);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m16044K);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q, m587e2);
            AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                c1386i = c1386i5;
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i);
            } else {
                c1386i = c1386i5;
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c3);
            AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), "Resume", AbstractC6079e.m10221l(c7735n, 22), j8, c5155q, 3504, 0);
            c5155q.m8536q(true);
            c5155q.m8536q(true);
            if (media == null || (title = media.getTitle()) == null || (str2 = title.getPreferred()) == null) {
                str2 = c0799b.f2862b;
            }
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C1386i c1386i7 = c1386i;
            AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n, 0.0f, f8, 0.0f, 0.0f, 13), AbstractC7504j.m13028f(c5155q), 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16148i, c5155q, 196656, 3120, 55256);
            if (num3 != null) {
                m8427F = "Episode " + i11 + " of " + num3;
            } else {
                m8427F = AbstractC5147m.m8427F("Episode ", AbstractC0802E.m1836b(d8));
            }
            AbstractC4237E3.m7395b(m8427F, null, AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16151l, c5155q, 0, 3072, 57338);
            C7729h c7729h = C7723b.f31609w;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n, 0.0f, 6, 0.0f, 0.0f, 13);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q, 48);
            int i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n4);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                c1386i2 = c1386i7;
                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i2);
            } else {
                c1386i2 = c1386i7;
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c4);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10216g(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 4), AbstractC1523g.m3266b(2)), C10548x.m17061c(0.12f, AbstractC7504j.m13028f(c5155q)), c2792a);
            InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i, false);
            int i16 = c5155q.f20740P;
            InterfaceC5142j0 m8533n5 = c5155q.m8533n();
            InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q, m10176b2);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q, m587e3);
            AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n5);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q, i16, c1386i2);
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c5);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c7735n, m6300D), 1.0f), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a, c2792a), c5155q, 0);
            c5155q.m8536q(true);
            AbstractC4237E3.m7395b(AbstractC0203L.m511l(AbstractC5779a.m9570M(m6300D * 100), "%"), AbstractC6075a.m10201l(c7735n, f8, 0.0f, 0.0f, 0.0f, 14), AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16154o, c5155q, 48, 0, 65528);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4198w1(c0799b, mediaListEntry, interfaceC5042c, interfaceC7738q, i8, 3);
        }
    }

    /* renamed from: k */
    public static final void m9867k(String str, String str2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(279711619);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2);
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8520g(str2) ? 32 : 16;
        }
        int i10 = i9 | (c5155q2.m8520g(interfaceC7738q) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, interfaceC7738q);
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
            AbstractC4237E3.m7395b(str, null, AbstractC7504j.m13028f(c5155q2), 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16146g, c5155q2, (i10 & 14) | 196608, 3072, 57306);
            AbstractC4237E3.m7395b(str2, null, AbstractC7504j.m13029g(c5155q2), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16153n, c5155q2, (i10 >> 3) & 14, 3072, 57338);
            c5155q2 = c5155q2;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3862b(str, str2, interfaceC7738q, i8, 1);
        }
    }

    /* renamed from: l */
    public static final void m9868l(C5971a c5971a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-972340497);
        if ((((c5155q.m8524i(c5971a) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C7729h c7729h = C7723b.f31609w;
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(c7735n, 52);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q, 48);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10216g);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C0269z0 c0269z0 = C0269z0.f889a;
            Locale locale = Locale.US;
            m9867k(String.format(locale, "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(c5971a.f23674a)}, 1)), "Anime", c0269z0.mo536a(c7735n, 1.0f, true), c5155q, 48);
            m9875s(0, c5155q);
            m9867k(m9856A(c5971a.f23676c), "Watch time", c0269z0.mo536a(c7735n, 1.0f, true), c5155q, 48);
            m9875s(0, c5155q);
            Double d8 = c5971a.f23677d;
            m9867k(d8 != null ? String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d8.doubleValue())}, 1)) : "—", d8 == null ? "No scores yet" : "Mean score", c0269z0.mo536a(c7735n, 1.0f, true), c5155q, 0);
            c5155q.m8536q(true);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(AbstractC6075a.m10201l(c7735n, 0.0f, 14, 0.0f, 0.0f, 13), 1.0f), 1), AbstractC7504j.m13023a(c5155q).f30950c, AbstractC10513V.f44630a), c5155q, 0);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3797K2(c5971a, i8, 4);
        }
    }

    /* renamed from: m */
    public static final void m9869m(String str, String str2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C5155q c5155q2;
        c5155q.m8509a0(712151073);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        int i10 = i9 | (c5155q.m8520g(interfaceC7738q) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            float f8 = 12;
            C1522f m3266b = AbstractC1523g.m3266b(f8);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC10102f.m16047N(interfaceC7738q, m3266b), 1, AbstractC7504j.m13023a(c5155q).f30950c, m3266b), 14, f8);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i11 = c5155q.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(str, null, AbstractC7504j.m13028f(c5155q), 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16145f, c5155q, (i10 & 14) | 196608, 3072, 57306);
            AbstractC4237E3.m7395b(str2, null, AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16153n, c5155q, (i10 >> 3) & 14, 0, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3862b(str, str2, interfaceC7738q, i8, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r21.m8497O(), java.lang.Integer.valueOf(r10)) == false) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9870n(C5971a c5971a, C5155q c5155q, int i8) {
        char c6;
        int i9;
        String m8911X;
        String str;
        int i10;
        AbstractC5444k.m9028h(c5971a, "insights");
        c5155q.m8509a0(1416499725);
        if (((i8 | (c5155q.m8524i(c5971a) ? 4 : 2)) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            i10 = 1;
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m9882z = m9882z(c5155q, AbstractC6079e.m10214e(c7735n, 1.0f));
            float f8 = 10;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(f8), C7723b.f31611y, c5155q, 6);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m9882z);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O) {
                c6 = 0;
            } else {
                c6 = 0;
            }
            AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C0230g m577h = AbstractC0240l.m577h(f8);
            C7729h c7729h = C7723b.f31608v;
            C0265x0 m589b = AbstractC0261v0.m589b(m577h, c7729h, c5155q, 6);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, c7735n);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C0269z0 c0269z0 = C0269z0.f889a;
            long j8 = c5971a.f23676c;
            boolean z8 = j8 >= 1440;
            if (z8) {
                Locale locale = Locale.US;
                Double valueOf = Double.valueOf(j8 / 1440.0d);
                Object[] objArr = new Object[1];
                objArr[c6] = valueOf;
                m8911X = String.format(locale, "%.1f", Arrays.copyOf(objArr, 1));
                i9 = 1;
            } else {
                i9 = 1;
                m8911X = AbstractC5427e.m8911X(j8);
            }
            m9869m(m8911X, z8 ? "Days watched" : "Watch time", c0269z0.mo536a(c7735n, 1.0f, i9), c5155q, 0);
            Locale locale2 = Locale.US;
            Object[] objArr2 = new Object[i9];
            objArr2[0] = Integer.valueOf(c5971a.f23675b);
            m9869m(String.format(locale2, "%,d", Arrays.copyOf(objArr2, i9)), "Episodes", c0269z0.mo536a(c7735n, 1.0f, i9), c5155q, 48);
            c5155q.m8536q(true);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), c7729h, c5155q, 6);
            int i13 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, c7735n);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b2);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q, i13, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            Integer num = c5971a.f23685l;
            if (num == null || (str = AbstractC0203L.m511l(num.intValue(), "%")) == null) {
                str = "—";
            }
            i10 = 1;
            m9869m(str, "Completion rate", c0269z0.mo536a(c7735n, 1.0f, true), c5155q, 48);
            m9869m(String.format(locale2, "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(c5971a.f23686m)}, 1)), "Episodes to go", c0269z0.mo536a(c7735n, 1.0f, true), c5155q, 48);
            c5155q.m8536q(true);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3872d(c5971a, i8, i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0149, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r3.m8497O(), java.lang.Integer.valueOf(r12)) == false) goto L53;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9871o(String str, String str2, List list, C5155q c5155q, int i8) {
        int i9;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(list, "items");
        c5155q2.m8509a0(-1996624296);
        int i10 = ((i8 & 48) == 0 ? i8 | (c5155q2.m8520g(str2) ? 32 : 16) : i8) | (c5155q2.m8524i(list) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            List<C0911j> list2 = list;
            Iterator it = list2.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            int intValue = ((Number) ((C0911j) it.next()).f3269n).intValue();
            while (it.hasNext()) {
                int intValue2 = ((Number) ((C0911j) it.next()).f3269n).intValue();
                if (intValue < intValue2) {
                    intValue = intValue2;
                }
            }
            if (intValue < 1) {
                intValue = 1;
            }
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m9882z = m9882z(c5155q2, AbstractC6079e.m10214e(c7735n, 1.0f));
            float f8 = 10;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(f8), C7723b.f31611y, c5155q2, 6);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m9882z);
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
            m9873q(str, str2, c5155q2, i10 & 126);
            c5155q2.m8506Y(900415255);
            for (C0911j c0911j : list2) {
                String str3 = (String) c0911j.f3268m;
                int intValue3 = ((Number) c0911j.f3269n).intValue();
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
                int i12 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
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
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
                C1386i c1386i4 = C1390k.f4896g;
                if (c5155q2.f20739O) {
                    i9 = intValue3;
                } else {
                    i9 = intValue3;
                }
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i4);
                C1386i c1386i5 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c2);
                C5115V0 c5115v0 = AbstractC4277M3.f16205a;
                int i13 = intValue;
                C7735n c7735n2 = c7735n;
                float f9 = f8;
                int i14 = i9;
                AbstractC4237E3.m7395b(str3, AbstractC6079e.m10225p(c7735n, 104), AbstractC7504j.m13028f(c5155q), 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16150k, c5155q, 48, 3120, 55288);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10216g(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 8), AbstractC1523g.m3266b(4));
                long m17061c = C10548x.m17061c(0.08f, AbstractC7504j.m13028f(c5155q));
                C2792A c2792a = AbstractC10513V.f44630a;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c, c2792a);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                int i15 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10176b);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q, m587e);
                AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n3);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                    AbstractC10303E.m16437A(i15, c5155q, i15, c1386i4);
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c3);
                AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c7735n2, i14 / i13), 1.0f), f23753a, c2792a), c5155q, 0);
                c5155q.m8536q(true);
                AbstractC4237E3.m7395b(String.valueOf(i14), AbstractC6075a.m10201l(AbstractC6079e.m10225p(c7735n2, 36), f9, 0.0f, 0.0f, 0.0f, 14), AbstractC7504j.m13028f(c5155q), 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16151l, c5155q, 196656, 0, 65496);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                f8 = f9;
                c7735n = c7735n2;
                intValue = i13;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(i8, str, str2, list);
        }
    }

    /* renamed from: p */
    public static final void m9872p(String str, C0911j c0911j, C5155q c5155q, int i8, int i9) {
        C0911j c0911j2;
        int i10;
        C0911j c0911j3;
        C0911j c0911j4;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1390304396);
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 = i8 | 48;
            c0911j2 = c0911j;
        } else {
            c0911j2 = c0911j;
            i10 = i8 | (c5155q2.m8520g(c0911j2) ? 32 : 16);
        }
        if ((i10 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c0911j4 = c0911j2;
        } else {
            C0911j c0911j5 = i11 != 0 ? null : c0911j2;
            C7729h c7729h = C7723b.f31609w;
            C7735n c7735n = C7735n.f31624m;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q2, 48);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(c5115v0)).f16146g;
            C4871t c4871t = C4871t.f19476w;
            long m13028f = AbstractC7504j.m13028f(c5155q2);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            C0911j c0911j6 = c0911j5;
            AbstractC4237E3.m7395b(str, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), m13028f, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 196614, 0, 65496);
            c5155q2 = c5155q;
            c5155q2.m8506Y(-1751347212);
            if (c0911j6 != null) {
                C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                String str2 = (String) c0911j6.f3268m;
                C3617M c3617m2 = ((C4272L3) c5155q2.m8530l(c5115v0)).f16152m;
                C4871t c4871t2 = C4871t.f19475v;
                long m6864f = m6858c.m6864f(((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a);
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(8), 0.0f, c5155q2, 6, 4), false, null, null, (InterfaceC5040a) c0911j6.f3269n, 7), 6, 4);
                c0911j3 = c0911j6;
                AbstractC4237E3.m7395b(str2, m10198i, m6864f, 0L, c4871t2, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 196608, 0, 65496);
                c5155q2 = c5155q;
            } else {
                c0911j3 = c0911j6;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            c0911j4 = c0911j3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(i8, i9, 7, str, c0911j4);
        }
    }

    /* renamed from: q */
    public static final void m9873q(String str, String str2, C5155q c5155q, int i8) {
        int i9;
        C3617M c3617m;
        C3617M c3617m2;
        String str3 = str2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str3, "subtitle");
        c5155q2.m8509a0(-402085945);
        if ((i8 & 48) == 0) {
            i9 = i8 | (c5155q2.m8520g(str3) ? 32 : 16);
        } else {
            i9 = i8;
        }
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            boolean m6847i = ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6847i();
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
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
            if (m6847i) {
                c5155q2.m8506Y(-1805218136);
                c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16147h;
            } else {
                c5155q2.m8506Y(-1805216793);
                c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16148i;
            }
            c5155q2.m8536q(false);
            AbstractC4237E3.m7395b(str, null, AbstractC7504j.m13028f(c5155q2), 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q2, 196614, 0, 65498);
            if (m6847i) {
                c5155q2.m8506Y(-1805212601);
                c3617m2 = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k;
            } else {
                c5155q2.m8506Y(-1805211289);
                c3617m2 = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o;
            }
            c5155q2.m8536q(false);
            str3 = str2;
            AbstractC4237E3.m7395b(str3, null, AbstractC7504j.m13029g(c5155q2), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, (i9 >> 3) & 14, 0, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5974b(i8, 0, str, str3);
        }
    }

    /* renamed from: r */
    public static final void m9874r(Map map, int i8, C5155q c5155q, int i9) {
        AbstractC5444k.m9028h(map, "counts");
        c5155q.m8509a0(-776226035);
        if ((((c5155q.m8524i(map) ? 4 : 2) | i9 | (c5155q.m8516e(i8) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10216g(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 12), AbstractC1523g.m3266b(6));
            long m17061c = C10548x.m17061c(0.08f, AbstractC7504j.m13028f(c5155q));
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c, c2792a);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(2), C7723b.f31608v, c5155q, 6);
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(-1110814288);
            if (i8 > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((Number) entry.getValue()).intValue() > 0) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    EnumC6014v enumC6014v = (EnumC6014v) entry2.getKey();
                    float intValue = ((Number) entry2.getValue()).intValue();
                    if (intValue <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", intValue, "; must be greater than zero").toString());
                    }
                    if (intValue > Float.MAX_VALUE) {
                        intValue = Float.MAX_VALUE;
                    }
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10212c(new LayoutWeightElement(intValue, true), 1.0f), enumC6014v.f23920n, c2792a), c5155q, 0);
                }
            }
            c5155q.m8536q(false);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3872d(i8, i9, map);
        }
    }

    /* renamed from: s */
    public static final void m9875s(int i8, C5155q c5155q) {
        c5155q.m8509a0(-1612774341);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10212c(AbstractC6079e.m10225p(C7735n.f31624m, 1), 0.7f), AbstractC7504j.m13023a(c5155q).f30950c, AbstractC10513V.f44630a), c5155q, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2715b(i8, 21);
        }
    }

    /* renamed from: t */
    public static final void m9876t(Map map, C5155q c5155q, int i8) {
        int i9;
        String str;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(map, "counts");
        c5155q2.m8509a0(-1722959465);
        int i10 = i8 | (c5155q2.m8524i(map) ? 4 : 2);
        if ((i10 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            int m2325k1 = AbstractC1147p.m2325k1(map.values());
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m9882z = m9882z(c5155q2, AbstractC6079e.m10214e(c7735n, 1.0f));
            float f8 = 10;
            C0230g m577h = AbstractC0240l.m577h(f8);
            C7728g c7728g = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(m577h, c7728g, c5155q2, 6);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m9882z);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            m9873q("Your list", m2325k1 + " titles by status", c5155q2, 6);
            m9874r(map, m2325k1, c5155q2, i10 & 14);
            C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h((float) 6), c7728g, c5155q2, 6);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a2);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            c5155q2.m8506Y(-537489591);
            for (Map.Entry entry : map.entrySet()) {
                EnumC6014v enumC6014v = (EnumC6014v) entry.getKey();
                int intValue = ((Number) entry.getValue()).intValue();
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
                int i13 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, c7735n);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n3);
                C1386i c1386i5 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i5);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c3);
                AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, f8), AbstractC1523g.f5359a), enumC6014v.f23920n, AbstractC10513V.f44630a), c5155q2, 0);
                C5115V0 c5115v0 = AbstractC4277M3.f16205a;
                C3617M c3617m = ((C4272L3) c5155q2.m8530l(c5115v0)).f16150k;
                int i14 = m2325k1;
                C7735n c7735n2 = c7735n;
                long m13028f = AbstractC7504j.m13028f(c5155q2);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                float f9 = f8;
                AbstractC4237E3.m7395b(enumC6014v.f23919m, AbstractC6075a.m10201l(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), f8, 0.0f, 0.0f, 0.0f, 14), m13028f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 0, 65528);
                AbstractC4237E3.m7395b(String.valueOf(intValue), null, AbstractC7504j.m13028f(c5155q), 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16150k, c5155q, 196608, 0, 65498);
                if (i14 > 0) {
                    i9 = i14;
                    str = AbstractC0203L.m511l(AbstractC5779a.m9570M((intValue * 100.0f) / i9), "%");
                } else {
                    i9 = i14;
                    str = "—";
                }
                AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(AbstractC6079e.m10225p(c7735n2, 44), 8, 0.0f, 0.0f, 0.0f, 14), AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16151l, c5155q, 48, 0, 65528);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                f8 = f9;
                m2325k1 = i9;
                c7735n = c7735n2;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3797K2(map, i8, 3);
        }
    }

    /* renamed from: u */
    public static final void m9877u(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, boolean z8) {
        long m13028f;
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q.m8509a0(-844528918);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q.m8520g(interfaceC7738q) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C1522f m3265a = AbstractC1523g.m3265a();
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            long j8 = ((C4370i0) c5155q.m8530l(c5115v0)).f16768a;
            if (!z8) {
                j8 = C10548x.f44720h;
            }
            long m6859a = m6858c.m6859a(j8);
            if (z8) {
                c5155q.m8506Y(156543667);
                m13028f = ((C4370i0) c5155q.m8530l(c5115v0)).f16769b;
            } else {
                c5155q.m8506Y(156544430);
                m13028f = AbstractC7504j.m13028f(c5155q);
            }
            c5155q.m8536q(false);
            long m6864f = m6858c.m6864f(m13028f);
            c5155q.m8506Y(156545298);
            C11700w m16105H = z8 ? null : AbstractC10108l.m16105H(1, C10548x.m17061c(0.3f, AbstractC7504j.m13028f(c5155q)));
            c5155q.m8536q(false);
            AbstractC4358f3.m7463b(interfaceC5040a, AbstractC3692p.m6856a(interfaceC7738q, m6858c, m3265a, 0.0f, c5155q, (i9 >> 9) & 14, 4), false, m3265a, m6859a, m6864f, 0.0f, m16105H, null, AbstractC6929b.m12224b(2080467071, new C5001o(z8, str, 1), c5155q), c5155q, (i9 >> 6) & 14, 708);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4566j(str, z8, interfaceC5040a, interfaceC7738q, i8, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0099, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r2.m8497O(), java.lang.Integer.valueOf(r11)) == false) goto L26;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9878v(Map map, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        char c6;
        Map map2 = map;
        C5155q c5155q2 = c5155q;
        int i9 = 0;
        AbstractC5444k.m9028h(map2, "counts");
        AbstractC5444k.m9028h(interfaceC5040a, "onViewAll");
        c5155q2.m8509a0(-1673297332);
        int i10 = i8 | (c5155q2.m8524i(map2) ? 4 : 2) | (c5155q2.m8524i(interfaceC5040a) ? 32 : 16);
        if ((i10 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            int m2325k1 = AbstractC1147p.m2325k1(map2.values());
            C0230g m577h = AbstractC0240l.m577h(10);
            C7735n c7735n = C7735n.f31624m;
            int i11 = 6;
            C0181A m591a = AbstractC0266y.m591a(m577h, C7723b.f31611y, c5155q2, 6);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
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
            if (c5155q2.f20739O) {
                c6 = 1;
            } else {
                c6 = 1;
            }
            AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i3);
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            m9872p("Your anime", new C0911j("View all", interfaceC5040a), c5155q2, 6, 0);
            m9874r(map2, m2325k1, c5155q2, i10 & 14);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31608v, c5155q2, 0);
            int i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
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
            c5155q2.m8506Y(-415296122);
            EnumC6014v[] enumC6014vArr = new EnumC6014v[3];
            enumC6014vArr[0] = EnumC6014v.f23913o;
            enumC6014vArr[c6] = EnumC6014v.f23914p;
            enumC6014vArr[2] = EnumC6014v.f23915q;
            int i14 = 0;
            for (Object obj : AbstractC1148q.m2345h0(enumC6014vArr)) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                EnumC6014v enumC6014v = (EnumC6014v) obj;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                C0265x0 m589b2 = AbstractC0261v0.m589b(i14 != 0 ? i14 != 1 ? AbstractC0240l.f807b : AbstractC0240l.f810e : AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
                int i16 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, layoutWeightElement);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n3);
                C1386i c1386i5 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i16))) {
                    AbstractC10303E.m16437A(i16, c5155q2, i16, c1386i5);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c3);
                AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 8), AbstractC1523g.f5359a), enumC6014v.f23920n, AbstractC10513V.f44630a), c5155q2, i9);
                Integer num = (Integer) map2.get(enumC6014v);
                String valueOf = String.valueOf(num != null ? num.intValue() : 0);
                C5115V0 c5115v0 = AbstractC4277M3.f16205a;
                AbstractC4237E3.m7395b(valueOf, AbstractC6075a.m10201l(c7735n, i11, 0.0f, 0.0f, 0.0f, 14), AbstractC7504j.m13028f(c5155q2), 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16150k, c5155q, 196656, 0, 65496);
                AbstractC4237E3.m7395b(" ".concat(enumC6014v.f23919m), null, AbstractC7504j.m13029g(c5155q), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16150k, c5155q, 0, 3072, 57338);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                i9 = 0;
                i11 = 6;
                map2 = map;
                i14 = i15;
                c7735n = c7735n;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(map, interfaceC5040a, i8, 8);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0499, code lost:
    
        if (r28 > r23) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0558, code lost:
    
        if (r7.equals("OVA") == false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x055b, code lost:
    
        r17 = r2;
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0566, code lost:
    
        if (r7.equals("ONA") == false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x056f, code lost:
    
        if (r7.equals("TV") == false) goto L200;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0470  */
    /* JADX WARN: Type inference failed for: r8v12, types: [F6.z] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C5971a m9879w(C5990j c5990j) {
        List list;
        ArrayList arrayList;
        int i8;
        ArrayList arrayList2;
        List list2;
        int i9;
        double d8;
        int m2325k1;
        int size;
        int i10;
        int i11;
        Double d9;
        int size2;
        int i12;
        int size3;
        int i13;
        int size4;
        int i14;
        int size5;
        int i15;
        int i16;
        int size6;
        int i17;
        int i18;
        Integer episodes;
        int i19;
        String str;
        String str2;
        int i20 = 3;
        AbstractC5444k.m9028h(c5990j, "profile");
        ViewerStatistics statistics = c5990j.f23760a.getStatistics();
        AnimeStat anime = statistics != null ? statistics.getAnime() : null;
        EnumC6014v enumC6014v = EnumC6014v.f23913o;
        List list3 = c5990j.f23761b;
        int size7 = list3.size();
        List list4 = c5990j.f23762c;
        C0911j c0911j = new C0911j(enumC6014v, Integer.valueOf(list4.size() + size7));
        EnumC6014v enumC6014v2 = EnumC6014v.f23914p;
        List list5 = c5990j.f23765f;
        C0911j c0911j2 = new C0911j(enumC6014v2, Integer.valueOf(list5.size()));
        EnumC6014v enumC6014v3 = EnumC6014v.f23915q;
        List list6 = c5990j.f23763d;
        C0911j c0911j3 = new C0911j(enumC6014v3, Integer.valueOf(list6.size()));
        EnumC6014v enumC6014v4 = EnumC6014v.f23916r;
        List list7 = c5990j.f23764e;
        C0911j c0911j4 = new C0911j(enumC6014v4, Integer.valueOf(list7.size()));
        EnumC6014v enumC6014v5 = EnumC6014v.f23917s;
        List list8 = c5990j.f23766g;
        LinkedHashMap m2223b0 = AbstractC1125G.m2223b0(c0911j, c0911j2, c0911j3, c0911j4, new C0911j(enumC6014v5, Integer.valueOf(list8.size())));
        ArrayList m2355r0 = AbstractC1149r.m2355r0(AbstractC1148q.m2345h0(list3, list4, list5, list7, list8));
        List list9 = m2355r0.isEmpty() ? list6 : m2355r0;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list9.iterator();
        while (it.hasNext()) {
            Media media = ((MediaListEntry) it.next()).getMedia();
            if (media != null) {
                arrayList3.add(media);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size8 = arrayList3.size();
        int i21 = 0;
        while (i21 < size8) {
            Object obj = arrayList3.get(i21);
            i21++;
            if (hashSet.add(Integer.valueOf(((Media) obj).getId()))) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size9 = arrayList4.size();
        int i22 = 0;
        while (i22 < size9) {
            Object obj2 = arrayList4.get(i22);
            i22++;
            AbstractC1154w.m2361v0(arrayList5, ((Media) obj2).getGenres());
        }
        List<Map.Entry> m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(AbstractC3656a.m6814u(new C0444d(i20, arrayList5)).entrySet(), new C1554K(24, new C5984g(0))), 5);
        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
        for (Map.Entry entry : m2326l1) {
            arrayList6.add(new C0911j(entry.getKey(), entry.getValue()));
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(m2355r0, list6);
        ArrayList arrayList7 = new ArrayList();
        int size10 = m2317c1.size();
        int i23 = 0;
        while (i23 < size10) {
            Object obj3 = m2317c1.get(i23);
            i23++;
            Media media2 = ((MediaListEntry) obj3).getMedia();
            if (media2 != null) {
                arrayList7.add(media2);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList8 = new ArrayList();
        int size11 = arrayList7.size();
        int i24 = 0;
        while (i24 < size11) {
            Object obj4 = arrayList7.get(i24);
            i24++;
            if (hashSet2.add(Integer.valueOf(((Media) obj4).getId()))) {
                arrayList8.add(obj4);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        int size12 = m2355r0.size();
        int i25 = 0;
        while (i25 < size12) {
            Object obj5 = m2355r0.get(i25);
            i25++;
            Media media3 = ((MediaListEntry) obj5).getMedia();
            if (media3 != null) {
                arrayList9.add(media3);
            }
        }
        HashSet hashSet3 = new HashSet();
        ArrayList arrayList10 = new ArrayList();
        int size13 = arrayList9.size();
        int i26 = 0;
        while (i26 < size13) {
            Object obj6 = arrayList9.get(i26);
            i26++;
            if (hashSet3.add(Integer.valueOf(((Media) obj6).getId()))) {
                arrayList10.add(obj6);
            }
        }
        ArrayList arrayList11 = new ArrayList();
        int size14 = arrayList8.size();
        int i27 = 0;
        while (i27 < size14) {
            Object obj7 = arrayList8.get(i27);
            i27++;
            Media media4 = (Media) obj7;
            Integer seasonYear = media4.getSeasonYear();
            if (seasonYear == null) {
                FuzzyDate startDate = media4.getStartDate();
                seasonYear = startDate != null ? startDate.getYear() : null;
            }
            if (seasonYear != null) {
                arrayList11.add(seasonYear);
            }
        }
        ArrayList arrayList12 = new ArrayList();
        int size15 = arrayList11.size();
        int i28 = 0;
        while (i28 < size15) {
            Object obj8 = arrayList11.get(i28);
            i28++;
            if (((Number) obj8).intValue() > 0) {
                arrayList12.add(obj8);
            }
        }
        boolean isEmpty = arrayList12.isEmpty();
        ?? r8 = C1157z.f3959m;
        if (isEmpty) {
            list = list8;
            arrayList2 = r8;
        } else {
            if (((Number) AbstractC1147p.m2311W0(arrayList12)).intValue() - ((Number) AbstractC1147p.m2314Z0(arrayList12)).intValue() <= 11) {
                C6434f c6434f = new C6434f(((Number) AbstractC1147p.m2314Z0(arrayList12)).intValue(), ((Number) AbstractC1147p.m2311W0(arrayList12)).intValue(), 1);
                arrayList = new ArrayList(AbstractC1149r.m2354q0(c6434f, 10));
                C6433e it2 = c6434f.iterator();
                while (it2.f25940o) {
                    int mo2221a = it2.mo2221a();
                    String m8427F = AbstractC5147m.m8427F("’", AbstractC7049p.m12361j1(2, String.valueOf(mo2221a % 100)));
                    if (arrayList12.isEmpty()) {
                        list2 = list8;
                        i9 = 0;
                    } else {
                        int size16 = arrayList12.size();
                        list2 = list8;
                        int i29 = 0;
                        i9 = 0;
                        while (i29 < size16) {
                            Object obj9 = arrayList12.get(i29);
                            int i30 = i29 + 1;
                            if (((Number) obj9).intValue() == mo2221a && (i9 = i9 + 1) < 0) {
                                AbstractC1148q.m2352o0();
                                throw null;
                            }
                            i29 = i30;
                        }
                    }
                    arrayList.add(new C0911j(m8427F, Integer.valueOf(i9)));
                    list8 = list2;
                }
                list = list8;
            } else {
                list = list8;
                int i31 = 10;
                ArrayList arrayList13 = new ArrayList(AbstractC1149r.m2354q0(arrayList12, 10));
                int size17 = arrayList12.size();
                int i32 = 0;
                while (i32 < size17) {
                    Object obj10 = arrayList12.get(i32);
                    i32++;
                    arrayList13.add(Integer.valueOf((((Number) obj10).intValue() / i31) * 10));
                    i31 = 10;
                }
                C6432d m6331f0 = AbstractC3487a.m6331f0(10, new C6434f(((Number) AbstractC1147p.m2314Z0(arrayList13)).intValue(), ((Number) AbstractC1147p.m2311W0(arrayList13)).intValue(), 1));
                arrayList = new ArrayList(AbstractC1149r.m2354q0(m6331f0, 10));
                C6433e it3 = m6331f0.iterator();
                while (it3.f25940o) {
                    int mo2221a2 = it3.mo2221a();
                    String m8442m = AbstractC5147m.m8442m(AbstractC7049p.m12361j1(2, String.valueOf(mo2221a2 % 100)), "s");
                    if (arrayList13.isEmpty()) {
                        i8 = 0;
                    } else {
                        int size18 = arrayList13.size();
                        int i33 = 0;
                        i8 = 0;
                        while (i33 < size18) {
                            Object obj11 = arrayList13.get(i33);
                            i33++;
                            ArrayList arrayList14 = arrayList13;
                            if (((Number) obj11).intValue() == mo2221a2 && (i8 = i8 + 1) < 0) {
                                AbstractC1148q.m2352o0();
                                throw null;
                            }
                            arrayList13 = arrayList14;
                        }
                    }
                    ArrayList arrayList15 = arrayList13;
                    arrayList.add(new C0911j(m8442m, Integer.valueOf(i8)));
                    arrayList13 = arrayList15;
                }
            }
            arrayList2 = arrayList;
        }
        ArrayList arrayList16 = new ArrayList();
        int size19 = m2317c1.size();
        int i34 = 0;
        while (true) {
            d8 = 0.0d;
            if (i34 >= size19) {
                break;
            }
            Object obj12 = m2317c1.get(i34);
            i34++;
            if (((MediaListEntry) obj12).getScore() > 0.0d) {
                arrayList16.add(obj12);
            }
        }
        HashSet hashSet4 = new HashSet();
        ArrayList arrayList17 = new ArrayList();
        int size20 = arrayList16.size();
        int i35 = 0;
        while (i35 < size20) {
            double d10 = d8;
            Object obj13 = arrayList16.get(i35);
            i35++;
            MediaListEntry mediaListEntry = (MediaListEntry) obj13;
            Media media5 = mediaListEntry.getMedia();
            if (hashSet4.add(Integer.valueOf(media5 != null ? media5.getId() : mediaListEntry.getId()))) {
                arrayList17.add(obj13);
            }
            d8 = d10;
        }
        double d11 = d8;
        int size21 = list.size() + list5.size();
        if (anime != null) {
            int count = anime.getCount();
            Integer valueOf = Integer.valueOf(count);
            if (count <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                m2325k1 = valueOf.intValue();
                int i36 = m2325k1;
                if (anime != null) {
                    int episodesWatched = anime.getEpisodesWatched();
                    Integer valueOf2 = Integer.valueOf(episodesWatched);
                    if (episodesWatched <= 0) {
                        valueOf2 = null;
                    }
                    if (valueOf2 != null) {
                        i11 = valueOf2.intValue();
                        long minutesWatched = anime != null ? anime.getMinutesWatched() : 0L;
                        if (anime != null) {
                            double meanScore = anime.getMeanScore();
                            d9 = Double.valueOf(meanScore);
                        }
                        d9 = null;
                        ArrayList arrayList18 = new ArrayList();
                        size2 = m2317c1.size();
                        i12 = 0;
                        while (i12 < size2) {
                            Object obj14 = m2317c1.get(i12);
                            i12++;
                            MediaListEntry mediaListEntry2 = (MediaListEntry) obj14;
                            if (mediaListEntry2.getMedia() != null && mediaListEntry2.getUpdatedAt() > 0) {
                                arrayList18.add(obj14);
                            }
                        }
                        HashSet hashSet5 = new HashSet();
                        ArrayList arrayList19 = new ArrayList();
                        size3 = arrayList18.size();
                        i13 = 0;
                        while (i13 < size3) {
                            int i37 = i11;
                            Object obj15 = arrayList18.get(i13);
                            i13++;
                            Media media6 = ((MediaListEntry) obj15).getMedia();
                            AbstractC5444k.m9025e(media6);
                            ArrayList arrayList20 = arrayList6;
                            if (hashSet5.add(Integer.valueOf(media6.getId()))) {
                                arrayList19.add(obj15);
                            }
                            i11 = i37;
                            arrayList6 = arrayList20;
                        }
                        int i38 = i11;
                        ArrayList arrayList21 = arrayList6;
                        int i39 = 1;
                        List m2324j1 = AbstractC1147p.m2324j1(arrayList19, new C5984g(i39));
                        ArrayList arrayList22 = new ArrayList();
                        size4 = arrayList8.size();
                        i14 = 0;
                        while (i14 < size4) {
                            Object obj16 = arrayList8.get(i14);
                            i14 += i39;
                            String format = ((Media) obj16).getFormat();
                            if (format != null) {
                                switch (format.hashCode()) {
                                    case -2113236897:
                                        if (format.equals("TV_SHORT")) {
                                            i19 = size4;
                                            str = "TV short";
                                            break;
                                        }
                                        Locale locale = Locale.ROOT;
                                        str = format.toLowerCase(locale);
                                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                                        if (str.length() > 0) {
                                            StringBuilder sb = new StringBuilder();
                                            String valueOf3 = String.valueOf(str.charAt(0));
                                            i19 = size4;
                                            AbstractC5444k.m9026f(valueOf3, "null cannot be cast to non-null type java.lang.String");
                                            String upperCase = valueOf3.toUpperCase(locale);
                                            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                                            sb.append((Object) upperCase);
                                            String substring = str.substring(1);
                                            AbstractC5444k.m9027g(substring, "substring(...)");
                                            sb.append(substring);
                                            str = sb.toString();
                                            break;
                                        }
                                        i19 = size4;
                                        break;
                                    case -1290482535:
                                        if (format.equals("SPECIAL")) {
                                            str = "Special";
                                            i19 = size4;
                                            break;
                                        }
                                        Locale locale2 = Locale.ROOT;
                                        str = format.toLowerCase(locale2);
                                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                                        if (str.length() > 0) {
                                        }
                                        i19 = size4;
                                        break;
                                    case 2690:
                                        str2 = "TV";
                                        break;
                                    case 78402:
                                        str2 = "ONA";
                                        break;
                                    case 78650:
                                        str2 = "OVA";
                                        break;
                                    case 73549584:
                                        if (format.equals("MOVIE")) {
                                            str = "Movie";
                                            i19 = size4;
                                            break;
                                        }
                                        Locale locale22 = Locale.ROOT;
                                        str = format.toLowerCase(locale22);
                                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                                        if (str.length() > 0) {
                                        }
                                        i19 = size4;
                                        break;
                                    case 73725445:
                                        if (format.equals("MUSIC")) {
                                            str = "Music";
                                            i19 = size4;
                                            break;
                                        }
                                        Locale locale222 = Locale.ROOT;
                                        str = format.toLowerCase(locale222);
                                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                                        if (str.length() > 0) {
                                        }
                                        i19 = size4;
                                        break;
                                    default:
                                        Locale locale2222 = Locale.ROOT;
                                        str = format.toLowerCase(locale2222);
                                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                                        if (str.length() > 0) {
                                        }
                                        i19 = size4;
                                        break;
                                }
                            } else {
                                i19 = size4;
                                str = null;
                            }
                            if (str != null) {
                                arrayList22.add(str);
                            }
                            size4 = i19;
                            i39 = 1;
                        }
                        ArrayList m9880x = m9880x(Integer.MAX_VALUE, arrayList22);
                        ArrayList arrayList23 = new ArrayList();
                        size5 = arrayList10.size();
                        i15 = 0;
                        while (i15 < size5) {
                            Object obj17 = arrayList10.get(i15);
                            i15++;
                            List<StudioNode> nodes = ((Media) obj17).getStudios().getNodes();
                            ArrayList arrayList24 = new ArrayList();
                            for (Object obj18 : nodes) {
                                if (((StudioNode) obj18).isAnimationStudio()) {
                                    arrayList24.add(obj18);
                                }
                            }
                            ArrayList arrayList25 = new ArrayList();
                            int size22 = arrayList24.size();
                            int i40 = 0;
                            while (i40 < size22) {
                                Object obj19 = arrayList24.get(i40);
                                i40++;
                                String name = ((StudioNode) obj19).getName();
                                if (name != null) {
                                    arrayList25.add(name);
                                }
                            }
                            AbstractC1154w.m2361v0(arrayList23, arrayList25);
                        }
                        ArrayList m9880x2 = m9880x(5, arrayList23);
                        if (!arrayList17.isEmpty()) {
                            C6434f c6434f2 = new C6434f(1, 10, 1);
                            r8 = new ArrayList(AbstractC1149r.m2354q0(c6434f2, 10));
                            C6433e it4 = c6434f2.iterator();
                            while (it4.f25940o) {
                                int mo2221a3 = it4.mo2221a();
                                String valueOf4 = String.valueOf(mo2221a3);
                                if (arrayList17.isEmpty()) {
                                    i16 = 0;
                                } else {
                                    int size23 = arrayList17.size();
                                    i16 = 0;
                                    int i41 = 0;
                                    while (i41 < size23) {
                                        Object obj20 = arrayList17.get(i41);
                                        i41++;
                                        if (AbstractC3487a.m6301E(AbstractC5779a.m9569L(((MediaListEntry) obj20).getScore()), 1, 10) == mo2221a3 && (i16 = i16 + 1) < 0) {
                                            AbstractC1148q.m2352o0();
                                            throw null;
                                        }
                                    }
                                }
                                r8.add(new C0911j(valueOf4, Integer.valueOf(i16)));
                            }
                        }
                        List list10 = r8;
                        Integer valueOf5 = size21 == 0 ? null : Integer.valueOf(AbstractC5779a.m9570M((list5.size() * 100.0f) / size21));
                        ArrayList m2317c12 = AbstractC1147p.m2317c1(list3, list4);
                        size6 = m2317c12.size();
                        i17 = 0;
                        int i42 = 0;
                        while (i17 < size6) {
                            Object obj21 = m2317c12.get(i17);
                            i17++;
                            MediaListEntry mediaListEntry3 = (MediaListEntry) obj21;
                            Media media7 = mediaListEntry3.getMedia();
                            if (media7 == null || (episodes = media7.getEpisodes()) == null || (i18 = episodes.intValue() - mediaListEntry3.getProgress()) < 0) {
                                i18 = 0;
                            }
                            i42 += i18;
                        }
                        return new C5971a(i36, i38, minutesWatched, d9, m2223b0, arrayList21, m2324j1, m9880x, m9880x2, arrayList2, list10, valueOf5, i42);
                    }
                }
                size = m2317c1.size();
                int i43 = 0;
                i10 = 0;
                while (i10 < size) {
                    Object obj22 = m2317c1.get(i10);
                    i10++;
                    int progress = ((MediaListEntry) obj22).getProgress();
                    if (progress < 0) {
                        progress = 0;
                    }
                    i43 += progress;
                }
                i11 = i43;
                if (anime != null) {
                }
                if (anime != null) {
                }
                d9 = null;
                ArrayList arrayList182 = new ArrayList();
                size2 = m2317c1.size();
                i12 = 0;
                while (i12 < size2) {
                }
                HashSet hashSet52 = new HashSet();
                ArrayList arrayList192 = new ArrayList();
                size3 = arrayList182.size();
                i13 = 0;
                while (i13 < size3) {
                }
                int i382 = i11;
                ArrayList arrayList212 = arrayList6;
                int i392 = 1;
                List m2324j12 = AbstractC1147p.m2324j1(arrayList192, new C5984g(i392));
                ArrayList arrayList222 = new ArrayList();
                size4 = arrayList8.size();
                i14 = 0;
                while (i14 < size4) {
                }
                ArrayList m9880x3 = m9880x(Integer.MAX_VALUE, arrayList222);
                ArrayList arrayList232 = new ArrayList();
                size5 = arrayList10.size();
                i15 = 0;
                while (i15 < size5) {
                }
                ArrayList m9880x22 = m9880x(5, arrayList232);
                if (!arrayList17.isEmpty()) {
                }
                List list102 = r8;
                if (size21 == 0) {
                }
                ArrayList m2317c122 = AbstractC1147p.m2317c1(list3, list4);
                size6 = m2317c122.size();
                i17 = 0;
                int i422 = 0;
                while (i17 < size6) {
                }
                return new C5971a(i36, i382, minutesWatched, d9, m2223b0, arrayList212, m2324j12, m9880x3, m9880x22, arrayList2, list102, valueOf5, i422);
            }
        }
        Collection values = m2223b0.values();
        AbstractC5444k.m9027g(values, "<get-values>(...)");
        m2325k1 = AbstractC1147p.m2325k1(values);
        int i362 = m2325k1;
        if (anime != null) {
        }
        size = m2317c1.size();
        int i432 = 0;
        i10 = 0;
        while (i10 < size) {
        }
        i11 = i432;
        if (anime != null) {
        }
        if (anime != null) {
        }
        d9 = null;
        ArrayList arrayList1822 = new ArrayList();
        size2 = m2317c1.size();
        i12 = 0;
        while (i12 < size2) {
        }
        HashSet hashSet522 = new HashSet();
        ArrayList arrayList1922 = new ArrayList();
        size3 = arrayList1822.size();
        i13 = 0;
        while (i13 < size3) {
        }
        int i3822 = i11;
        ArrayList arrayList2122 = arrayList6;
        int i3922 = 1;
        List m2324j122 = AbstractC1147p.m2324j1(arrayList1922, new C5984g(i3922));
        ArrayList arrayList2222 = new ArrayList();
        size4 = arrayList8.size();
        i14 = 0;
        while (i14 < size4) {
        }
        ArrayList m9880x32 = m9880x(Integer.MAX_VALUE, arrayList2222);
        ArrayList arrayList2322 = new ArrayList();
        size5 = arrayList10.size();
        i15 = 0;
        while (i15 < size5) {
        }
        ArrayList m9880x222 = m9880x(5, arrayList2322);
        if (!arrayList17.isEmpty()) {
        }
        List list1022 = r8;
        if (size21 == 0) {
        }
        ArrayList m2317c1222 = AbstractC1147p.m2317c1(list3, list4);
        size6 = m2317c1222.size();
        i17 = 0;
        int i4222 = 0;
        while (i17 < size6) {
        }
        return new C5971a(i362, i3822, minutesWatched, d9, m2223b0, arrayList2122, m2324j122, m9880x32, m9880x222, arrayList2, list1022, valueOf5, i4222);
    }

    /* renamed from: x */
    public static final ArrayList m9880x(int i8, ArrayList arrayList) {
        List<Map.Entry> m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(AbstractC3656a.m6814u(new C5986h(0, arrayList)).entrySet(), new C1554K(25, new C5984g(2))), i8);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
        for (Map.Entry entry : m2326l1) {
            arrayList2.add(new C0911j(entry.getKey(), entry.getValue()));
        }
        return arrayList2;
    }

    /* renamed from: y */
    public static final String m9881y(EnumC12436d enumC12436d, String str) {
        AbstractC5444k.m9028h(enumC12436d, "service");
        AbstractC5444k.m9028h(str, "name");
        int ordinal = enumC12436d.ordinal();
        if (ordinal == 0) {
            return AbstractC5147m.m8443n("https://anilist.co/user/", Uri.encode(str), "/");
        }
        if (ordinal == 1) {
            return AbstractC5147m.m8427F("https://myanimelist.net/profile/", Uri.encode(str));
        }
        throw new C0907f();
    }

    /* renamed from: z */
    public static final InterfaceC7738q m9882z(C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        C5155q c5155q2;
        c5155q.m8506Y(256025804);
        if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
            c5155q2 = c5155q;
            interfaceC7738q = AbstractC6075a.m10197h(AbstractC6070f.m10184c(AbstractC3682f.m6850c(interfaceC7738q, null, 1.0f, c5155q2, 390, 5), false, 3), 10);
        } else {
            c5155q2 = c5155q;
        }
        c5155q2.m8536q(false);
        return interfaceC7738q;
    }
}
