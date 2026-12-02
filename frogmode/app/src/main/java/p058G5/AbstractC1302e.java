package p058G5;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.style.TtsSpan;
import android.view.ViewGroup;
import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.frogmode.skeleton.R;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import p000A.C0008i;
import p000A.InterfaceC0012m;
import p002A1.C0027a;
import p003A2.C0031B0;
import p008B.AbstractC0203L;
import p029D2.C0585z;
import p029D2.InterfaceC0583x;
import p037E2.C0726h;
import p041E6.C0899A;
import p041E6.C0907f;
import p041E6.C0913l;
import p041E6.C0914m;
import p043F.C0947C;
import p044F0.InterfaceC1038o;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p062H0.AbstractC1364U;
import p062H0.C1351G;
import p069I.AbstractC1523g;
import p070I0.C1591c;
import p071I1.C1701l;
import p078J.C1860h0;
import p078J.InterfaceC1886u0;
import p091K4.C2073F9;
import p091K4.C2115I9;
import p091K4.C2157L9;
import p091K4.C2171M9;
import p091K4.C2394d2;
import p091K4.EnumC2031C9;
import p100L4.C2880c2;
import p109M4.C3011G;
import p109M4.C3057n0;
import p112N.C3116M;
import p112N.C3117N;
import p112N.C3118O;
import p112N.C3119P;
import p112N.C3132f;
import p112N.InterfaceC3138l;
import p137Q0.C3616L;
import p137Q0.C3619O;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.C3758B;
import p150R4.C3906j3;
import p150R4.C3958u0;
import p153R7.AbstractC4002a;
import p155S0.InterfaceC4038e;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p167T4.AbstractC4582z;
import p172U1.C4708q0;
import p172U1.C4720w0;
import p172U1.C4722x0;
import p174U3.AbstractC4759u;
import p184V4.C4977g;
import p184V4.C4980h;
import p184V4.C4983i;
import p184V4.C4998n;
import p184V4.C5001o;
import p184V4.EnumC5007q;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p206Y.C5704a;
import p206Y.C5707d;
import p222a.AbstractC5852a;
import p235b1.EnumC6306h;
import p247c4.AbstractC6513v;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p301i6.C8315N;
import p304j$.util.Objects;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.C10525d0;
import p359p0.C10548x;
import p407v.AbstractC11375i;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p432y.EnumC11999d0;
import p442z0.AbstractC12295c;

/* renamed from: G5.e */
/* loaded from: classes3.dex */
public abstract class AbstractC1302e implements InterfaceC4038e {

    /* renamed from: m */
    public static C11428g f4460m;

    /* renamed from: n */
    public static C11428g f4461n;

    /* renamed from: o */
    public static C11428g f4462o;

    /* renamed from: p */
    public static C11428g f4463p;

    /* renamed from: q */
    public static C11428g f4464q;

    /* renamed from: r */
    public static C11428g f4465r;

    /* renamed from: s */
    public static C11428g f4466s;

    /* renamed from: t */
    public static C11428g f4467t;

    /* renamed from: u */
    public static C11428g f4468u;

    /* renamed from: v */
    public static C11428g f4469v;

    /* renamed from: A */
    public static final ArrayList m2693A(InterfaceC1038o interfaceC1038o) {
        AbstractC5444k.m9026f(interfaceC1038o, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        C1351G mo2946s0 = ((AbstractC1364U) interfaceC1038o).mo2946s0();
        boolean m2703K = m2703K(mo2946s0);
        C5704a c5704a = (C5704a) mo2946s0.m2876p();
        C5707d c5707d = c5704a.f22624m;
        ArrayList arrayList = new ArrayList(c5707d.f22632o);
        int i8 = c5707d.f22632o;
        for (int i9 = 0; i9 < i8; i9++) {
            C1351G c1351g = (C1351G) c5704a.get(i9);
            arrayList.add(m2703K ? c1351g.m2872l() : c1351g.m2873m());
        }
        return arrayList;
    }

    /* renamed from: B */
    public static C1591c m2694B() {
        if (C1591c.f5613g == null) {
            C1591c.f5613g = new C1591c(2);
        }
        C1591c c1591c = C1591c.f5613g;
        AbstractC5444k.m9026f(c1591c, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
        return c1591c;
    }

    /* renamed from: C */
    public static final int m2695C(C0947C c0947c) {
        return (int) (c0947c.f3402e == EnumC11999d0.f50656m ? c0947c.m2043a() & 4294967295L : c0947c.m2043a() >> 32);
    }

    /* renamed from: D */
    public static final C11428g m2696D() {
        C11428g c11428g = f4466s;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.MusicNote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(12.0f, 3.0f);
        c5144k0.m8421y(10.55f);
        c5144k0.m8407k(-0.59f, -0.34f, -1.27f, -0.55f, -2.0f, -0.55f);
        c5144k0.m8407k(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        c5144k0.m8415s(1.79f, 4.0f, 4.0f, 4.0f);
        c5144k0.m8415s(4.0f, -1.79f, 4.0f, -4.0f);
        c5144k0.m8420x(7.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8420x(3.0f);
        c5144k0.m8410n(-6.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f4466s = m18651b;
        return m18651b;
    }

    /* renamed from: E */
    public static C1701l m2697E(ViewGroup viewGroup, C0027a c0027a) {
        AbstractC5444k.m9028h(viewGroup, "container");
        AbstractC5444k.m9028h(c0027a, "factory");
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C1701l) {
            return (C1701l) tag;
        }
        C1701l c1701l = new C1701l(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, c1701l);
        return c1701l;
    }

    /* renamed from: F */
    public static final C11428g m2698F() {
        C11428g c11428g = f4467t;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Replay", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(12.0f, 5.0f);
        c5144k0.m8420x(1.0f);
        c5144k0.m8411o(7.0f, 6.0f);
        c5144k0.m8412p(5.0f, 5.0f);
        c5144k0.m8420x(7.0f);
        c5144k0.m8407k(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        c5144k0.m8415s(-2.69f, 6.0f, -6.0f, 6.0f);
        c5144k0.m8415s(-6.0f, -2.69f, -6.0f, -6.0f);
        c5144k0.m8409m(4.0f);
        c5144k0.m8407k(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        c5144k0.m8415s(8.0f, -3.58f, 8.0f, -8.0f);
        c5144k0.m8415s(-3.58f, -8.0f, -8.0f, -8.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f4467t = m18651b;
        return m18651b;
    }

    /* renamed from: G */
    public static final C11428g m2699G() {
        C11428g c11428g = f4469v;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.StarOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(22.0f, 9.24f);
        c5144k0.m8412p(-7.19f, -0.62f);
        c5144k0.m8411o(12.0f, 2.0f);
        c5144k0.m8411o(9.19f, 8.63f);
        c5144k0.m8411o(2.0f, 9.24f);
        c5144k0.m8412p(5.46f, 4.73f);
        c5144k0.m8411o(5.82f, 21.0f);
        c5144k0.m8411o(12.0f, 17.27f);
        c5144k0.m8411o(18.18f, 21.0f);
        c5144k0.m8412p(-1.63f, -7.03f);
        c5144k0.m8411o(22.0f, 9.24f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 15.4f);
        c5144k0.m8412p(-3.76f, 2.27f);
        c5144k0.m8412p(1.0f, -4.28f);
        c5144k0.m8412p(-3.32f, -2.88f);
        c5144k0.m8412p(4.38f, -0.38f);
        c5144k0.m8411o(12.0f, 6.1f);
        c5144k0.m8412p(1.71f, 4.04f);
        c5144k0.m8412p(4.38f, 0.38f);
        c5144k0.m8412p(-3.32f, 2.88f);
        c5144k0.m8412p(1.0f, 4.28f);
        c5144k0.m8411o(12.0f, 15.4f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f4469v = m18651b;
        return m18651b;
    }

    /* renamed from: H */
    public static final String m2700H(int i8, C5155q c5155q) {
        c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a);
        return ((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b)).getResources().getString(i8);
    }

    /* renamed from: I */
    public static final C11428g m2701I() {
        C11428g c11428g = f4468u;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.SwapVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(16.0f, 17.01f);
        c5144k0.m8420x(10.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(7.01f);
        c5144k0.m8410n(-3.0f);
        c5144k0.m8411o(15.0f, 21.0f);
        c5144k0.m8412p(4.0f, -3.99f);
        c5144k0.m8410n(-3.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(9.0f, 3.0f);
        c5144k0.m8411o(5.0f, 6.99f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8420x(14.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8420x(6.99f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8411o(9.0f, 3.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f4468u = m18651b;
        return m18651b;
    }

    /* renamed from: J */
    public static C2157L9 m2702J(C2073F9 c2073f9, EnumC2031C9 enumC2031C9) {
        boolean z8;
        int i8 = 0;
        AbstractC5444k.m9028h(c2073f9, "episode");
        List list = c2073f9.f7538i;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C2157L9 c2157l9 = (C2157L9) obj;
            int ordinal = enumC2031C9.ordinal();
            if (ordinal == 0) {
                String str = c2157l9.f7835b;
                z8 = str == null || str.equals("ja");
            } else {
                if (ordinal != 1) {
                    throw new C0907f();
                }
                z8 = AbstractC5444k.m9023c(c2157l9.f7835b, "en");
            }
            if (z8) {
                arrayList.add(obj);
            }
        }
        return (C2157L9) AbstractC1147p.m2301M0(AbstractC1147p.m2324j1(arrayList, AbstractC12295c.m19534k(new C2394d2(29), new C2171M9(i8))));
    }

    /* renamed from: K */
    public static final boolean m2703K(C1351G c1351g) {
        int m18602c = AbstractC11375i.m18602c(c1351g.f4652K.f4742c);
        if (m18602c == 0) {
            return false;
        }
        if (m18602c != 1) {
            if (m18602c == 2) {
                return false;
            }
            if (m18602c != 3) {
                if (m18602c != 4) {
                    throw new C0907f();
                }
                C1351G m2879s = c1351g.m2879s();
                if (m2879s != null) {
                    return m2703K(m2879s);
                }
                throw new IllegalArgumentException("no parent for idle node");
            }
        }
        return true;
    }

    /* renamed from: L */
    public static boolean m2704L(String str) {
        AbstractC5444k.m9028h(str, "hostname");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String m12336H1 = AbstractC7049p.m12336H1(lowerCase, '.');
        return !AbstractC7049p.m12341P0(m12336H1, '.') || m12336H1.equals("localhost") || AbstractC7056w.m12383A0(m12336H1, ".localhost", false) || AbstractC7056w.m12383A0(m12336H1, ".local", false) || AbstractC7056w.m12383A0(m12336H1, ".lan", false) || AbstractC7056w.m12383A0(m12336H1, ".home", false) || AbstractC7056w.m12383A0(m12336H1, ".internal", false) || AbstractC7056w.m12383A0(m12336H1, ".home.arpa", false);
    }

    /* renamed from: M */
    public static final boolean m2705M(C3117N c3117n, boolean z8) {
        InterfaceC1041r m3920c;
        C1860h0 c1860h0 = c3117n.f11163d;
        if (c1860h0 == null || (m3920c = c1860h0.m3920c()) == null) {
            return false;
        }
        C10334d m9661X = AbstractC5852a.m9661X(m3920c);
        long m5519i = c3117n.m5519i(z8);
        float m16533f = C10333c.m16533f(m5519i);
        if (m9661X.f44135a > m16533f || m16533f > m9661X.f44137c) {
            return false;
        }
        float m16534g = C10333c.m16534g(m5519i);
        return m9661X.f44136b <= m16534g && m16534g <= m9661X.f44138d;
    }

    /* renamed from: N */
    public static boolean m2706N(List list) {
        if (!list.isEmpty()) {
            List<InetAddress> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (InetAddress inetAddress : list2) {
                    if (!inetAddress.isAnyLocalAddress() && !inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isSiteLocalAddress()) {
                        byte[] address = inetAddress.getAddress();
                        if (inetAddress instanceof Inet4Address) {
                            byte b8 = address[0];
                            if (b8 == 0) {
                                continue;
                            } else if (b8 == 100 && (address[1] & 192) == 64) {
                            }
                        } else if ((inetAddress instanceof Inet6Address) && (address[0] & 254) == 252) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: P */
    public static ArrayList m2707P(String str, C11862s c11862s) {
        int i8;
        char charAt;
        int m12352a1;
        Object m7903z;
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (i9 < str.length()) {
            int m12351Z0 = AbstractC7049p.m12351Z0(str, '\n', i9, 4);
            if (m12351Z0 < 0) {
                m12351Z0 = str.length();
            }
            int m12351Z02 = AbstractC7049p.m12351Z0(str, ':', i9, 4);
            if (i9 <= m12351Z02 && m12351Z02 < m12351Z0 - 1 && (((charAt = str.charAt((i8 = m12351Z02 + 1))) == '[' || charAt == '{') && m12351Z02 <= (m12352a1 = AbstractC7049p.m12352a1(str, "\"fileGroups\"", m12351Z02, false, 4)) && m12352a1 < m12351Z0)) {
                try {
                    String substring = str.substring(i8, m12351Z0);
                    AbstractC5444k.m9027g(substring, "substring(...)");
                    m7903z = c11862s.m19040d(substring);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("One Pace flight row unparseable", m1988a);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                AbstractC11857n abstractC11857n = (AbstractC11857n) m7903z;
                if (abstractC11857n != null) {
                    m2731k(abstractC11857n, arrayList);
                }
            }
            i9 = m12351Z0 + 1;
        }
        return arrayList;
    }

    /* renamed from: R */
    public static boolean m2708R(Parcel parcel, int i8) {
        m2726f0(parcel, i8, 4);
        return parcel.readInt() != 0;
    }

    /* renamed from: S */
    public static Boolean m2709S(Parcel parcel, int i8) {
        int m2714X = m2714X(parcel, i8);
        if (m2714X == 0) {
            return null;
        }
        m2724e0(parcel, m2714X);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    /* renamed from: T */
    public static double m2710T(Parcel parcel, int i8) {
        m2726f0(parcel, i8, 8);
        return parcel.readDouble();
    }

    /* renamed from: U */
    public static IBinder m2711U(Parcel parcel, int i8) {
        int m2714X = m2714X(parcel, i8);
        int dataPosition = parcel.dataPosition();
        if (m2714X == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + m2714X);
        return readStrongBinder;
    }

    /* renamed from: V */
    public static int m2712V(Parcel parcel, int i8) {
        m2726f0(parcel, i8, 4);
        return parcel.readInt();
    }

    /* renamed from: W */
    public static long m2713W(Parcel parcel, int i8) {
        m2726f0(parcel, i8, 8);
        return parcel.readLong();
    }

    /* renamed from: X */
    public static int m2714X(Parcel parcel, int i8) {
        return (i8 & (-65536)) != -65536 ? (char) (i8 >> 16) : parcel.readInt();
    }

    /* renamed from: Y */
    public static final void m2715Y(Throwable th) {
        if (th instanceof CancellationException) {
            throw th;
        }
    }

    /* renamed from: Z */
    public static String m2716Z(byte[] bArr) {
        if (bArr.length >= 3 && bArr[0] == -1 && bArr[1] == -40 && bArr[2] == -1) {
            return "image/jpeg";
        }
        if (bArr.length >= 8 && Arrays.equals(AbstractC1145n.m2271e0(bArr, 0, 8), new byte[]{-119, 80, 78, 71, 13, 10, 26, 10})) {
            return "image/png";
        }
        if (bArr.length < 12) {
            return null;
        }
        byte[] m2271e0 = AbstractC1145n.m2271e0(bArr, 0, 4);
        Charset charset = AbstractC7034a.f28352a;
        byte[] bytes = "RIFF".getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        if (!Arrays.equals(m2271e0, bytes)) {
            return null;
        }
        byte[] m2271e02 = AbstractC1145n.m2271e0(bArr, 8, 12);
        byte[] bytes2 = "WEBP".getBytes(charset);
        AbstractC5444k.m9027g(bytes2, "getBytes(...)");
        if (Arrays.equals(m2271e02, bytes2)) {
            return "image/webp";
        }
        return null;
    }

    /* renamed from: a */
    public static final void m2717a(InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        int i10 = 3;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(1345598114);
        int i11 = 2;
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10273k2, c5155q);
            String str = (String) m8606z.getValue();
            boolean m6847i = c3679c.m6847i();
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(str) | c5155q.m8522h(m6847i);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8520g || m8497O == c5112u) {
                List list = C4977g.f20051c;
                m8497O = AbstractC7972S3.m13600o((String) m8606z.getValue(), c3679c.m6847i());
                c5155q.m8525i0(m8497O);
            }
            C4977g c4977g = (C4977g) m8497O;
            c5155q.m8536q(false);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(c4977g, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u2 = C5112U.f20651r;
            if (m8497O2 == c5112u) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            C4977g c4977g2 = (C4977g) interfaceC5122Z.getValue();
            if (c4977g2 != null) {
                c4977g = c4977g2;
            }
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C3906j3(15);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O3;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = (EnumC5007q) AbstractC1147p.m2299K0(c4977g.f20053a);
                c5155q.m8525i0(m507h);
            }
            EnumC5007q enumC5007q = (EnumC5007q) m507h;
            c5155q.m8536q(false);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == c5112u) {
                m8497O4 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O4).f20858m;
            c5155q.m8506Y(1849434622);
            Object m8497O5 = c5155q.m8497O();
            if (m8497O5 == c5112u) {
                m8497O5 = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O5;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == c5112u) {
                m507h2 = AbstractC5157r.m8561P(0.0f);
                c5155q.m8525i0(m507h2);
            }
            C5128c0 c5128c0 = (C5128c0) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h3 == c5112u) {
                m507h3 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m507h3);
            }
            c5155q.m8536q(false);
            AbstractC4582z.m7608g(interfaceC5040a, null, false, AbstractC6929b.m12224b(-1707249900, new C3958u0(c4977g, interfaceC5040a, i11), c5155q), AbstractC6929b.m12224b(701298465, new C3758B(interfaceC5040a, m8606z, i10), c5155q), null, AbstractC6929b.m12224b(-1430052257, new C4998n(c3679c, c4977g, c10207e, interfaceC5122Z2, interfaceC5042c, (C5130d0) m507h3, c5128c0, m8571Z, enumC5007q, interfaceC5122Z), c5155q), c5155q, (i9 & 14) | 1600512, 38);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4980h(i8, interfaceC5040a);
        }
    }

    /* renamed from: a0 */
    public static void m2718a0(Parcel parcel, int i8) {
        parcel.setDataPosition(parcel.dataPosition() + m2714X(parcel, i8));
    }

    /* renamed from: b0 */
    public static String m2719b0(String str, C11869z c11869z) {
        String m19048e;
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            if (!abstractC11841E.mo19036h()) {
                abstractC11841E = null;
            }
            if (abstractC11841E != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E)) != null) {
                if (AbstractC7056w.m12391I0(m19048e, "$$", false)) {
                    String substring = m19048e.substring(1);
                    AbstractC5444k.m9027g(substring, "substring(...)");
                    return substring;
                }
                if (!AbstractC7056w.m12391I0(m19048e, "$", false) && !AbstractC7049p.m12354c1(m19048e)) {
                    return m19048e;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public static final void m2720c(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, String str, boolean z8, boolean z9) {
        String str2;
        boolean z10;
        c5155q.m8509a0(1040701391);
        int i9 = (c5155q.m8522h(z9) ? 32 : 16) | i8 | (c5155q.m8520g(str) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            str2 = str;
            z10 = z8;
        } else {
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q));
            InterfaceC7738q m11426u = AbstractC6513v.m11426u(AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 6, 4), z9 ? 1.0f : 0.3f);
            c5155q.m8506Y(-1633490746);
            boolean z11 = ((i9 & 112) == 32) | ((i9 & 7168) == 2048);
            Object m8497O = c5155q.m8497O();
            if (z11 || m8497O == C5145l.f20694a) {
                m8497O = new C3011G(z9, interfaceC5040a, 5);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            str2 = str;
            z10 = z8;
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m11426u, false, m6866h, AbstractC6929b.m12224b(-1873707604, new C5001o(z10, str2, 0), c5155q), c5155q, 196608, 20);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4983i(z10, z9, str2, interfaceC5040a, i8);
        }
    }

    /* renamed from: c0 */
    public static final TtsSpan m2721c0(C3619O c3619o) {
        if (c3619o instanceof C3619O) {
            return new TtsSpan.VerbatimBuilder(c3619o.f13127a).build();
        }
        throw new C0907f();
    }

    /* renamed from: d */
    public static final void m2722d(boolean z8, EnumC6306h enumC6306h, C3117N c3117n, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-1344558920);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(enumC6306h) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(c3117n) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i10 = i9 & 14;
            boolean m8520g = (i10 == 4) | c5155q.m8520g(c3117n);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = new C3116M(c3117n, z8);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC1886u0 interfaceC1886u0 = (InterfaceC1886u0) m8497O;
            boolean m8524i = c5155q.m8524i(c3117n) | (i10 == 4);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C3118O(c3117n, z8);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC3138l interfaceC3138l = (InterfaceC3138l) m8497O2;
            boolean m6721f = C3616L.m6721f(c3117n.m5520j().f20868b);
            boolean m8524i2 = c5155q.m8524i(interfaceC1886u0);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i2 || m8497O3 == obj) {
                m8497O3 = new C3119P(interfaceC1886u0, null);
                c5155q.m8525i0(m8497O3);
            }
            AbstractC4002a.m7160b(interfaceC3138l, z8, enumC6306h, m6721f, 0L, new SuspendPointerInputElement(interfaceC1886u0, null, null, (InterfaceC5044e) m8497O3, 6), c5155q, (i9 << 3) & 1008);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3132f(z8, enumC6306h, c3117n, i8);
        }
    }

    /* renamed from: d0 */
    public static int m2723d0(Parcel parcel) {
        int readInt = parcel.readInt();
        int m2714X = m2714X(parcel, readInt);
        char c6 = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c6 != 20293) {
            throw new C0899A("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
        }
        int i8 = m2714X + dataPosition;
        if (i8 < dataPosition || i8 > parcel.dataSize()) {
            throw new C0899A(AbstractC0203L.m509j(dataPosition, i8, "Size read is invalid start=", " end="), parcel);
        }
        return i8;
    }

    /* renamed from: e0 */
    public static void m2724e0(Parcel parcel, int i8) {
        if (i8 == 4) {
            return;
        }
        throw new C0899A("Expected size 4 got " + i8 + " (0x" + Integer.toHexString(i8) + ")", parcel);
    }

    /* renamed from: f */
    public static Object m2725f(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* renamed from: f0 */
    public static void m2726f0(Parcel parcel, int i8, int i9) {
        int m2714X = m2714X(parcel, i8);
        if (m2714X == i9) {
            return;
        }
        throw new C0899A(AbstractC5147m.m8448s(AbstractC0203L.m517r(i9, m2714X, "Expected size ", " got ", " (0x"), Integer.toHexString(m2714X), ")"), parcel);
    }

    /* renamed from: g */
    public static void m2727g(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    /* renamed from: h */
    public static final void m2728h(C5128c0 c5128c0, float f8) {
        c5128c0.m8387g(f8);
    }

    /* renamed from: i */
    public static void m2729i(SpannableStringBuilder spannableStringBuilder, Object obj, int i8, int i9) {
        for (Object obj2 : spannableStringBuilder.getSpans(i8, i9, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i8 && spannableStringBuilder.getSpanEnd(obj2) == i9 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i8, i9, 33);
    }

    /* renamed from: j */
    public static C4722x0 m2730j(C0585z c0585z, List[] listArr) {
        int[][][] iArr;
        int i8;
        boolean z8;
        int i9 = 4;
        C8315N c8315n = new C8315N(4);
        int i10 = 0;
        while (i10 < c0585z.f2095a) {
            C0031B0[] c0031b0Arr = (C0031B0[]) c0585z.f2098d;
            C0031B0 c0031b0 = c0031b0Arr[i10];
            List list = listArr[i10];
            int i11 = 0;
            while (i11 < c0031b0.f58a) {
                C4708q0 m43a = c0031b0.m43a(i11);
                int i12 = c0031b0Arr[i10].m43a(i11).f18449a;
                int[] iArr2 = new int[i12];
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    iArr = (int[][][]) c0585z.f2099e;
                    if (i13 >= i12) {
                        break;
                    }
                    if ((iArr[i10][i11][i13] & 7) == i9) {
                        iArr2[i14] = i13;
                        i14++;
                    }
                    i13++;
                }
                int[] copyOf = Arrays.copyOf(iArr2, i14);
                int i15 = 16;
                String str = null;
                int i16 = 0;
                boolean z9 = false;
                int i17 = 0;
                while (i16 < copyOf.length) {
                    String str2 = c0031b0Arr[i10].m43a(i11).f18452d[copyOf[i16]].f18564n;
                    int i18 = i17 + 1;
                    if (i17 == 0) {
                        str = str2;
                    } else {
                        z9 |= !Objects.equals(str, str2);
                    }
                    i15 = Math.min(i15, iArr[i10][i11][i16] & 24);
                    i16++;
                    i17 = i18;
                }
                if (z9) {
                    i15 = Math.min(i15, ((int[]) c0585z.f2097c)[i10]);
                }
                boolean z10 = i15 != 0;
                int i19 = m43a.f18449a;
                int[] iArr3 = new int[i19];
                boolean[] zArr = new boolean[i19];
                int i20 = 0;
                while (i20 < i19) {
                    iArr3[i20] = iArr[i10][i11][i20] & 7;
                    int i21 = 0;
                    while (true) {
                        if (i21 >= list.size()) {
                            i8 = i19;
                            z8 = false;
                            break;
                        }
                        InterfaceC0583x interfaceC0583x = (InterfaceC0583x) list.get(i21);
                        i8 = i19;
                        if (interfaceC0583x.mo145l().equals(m43a) && interfaceC0583x.mo155v(i20) != -1) {
                            z8 = true;
                            break;
                        }
                        i21++;
                        i19 = i8;
                    }
                    zArr[i20] = z8;
                    i20++;
                    i19 = i8;
                }
                c8315n.m13904a(new C4720w0(m43a, z10, iArr3, zArr));
                i11++;
                i9 = 4;
            }
            i10++;
            i9 = 4;
        }
        int i22 = 0;
        while (true) {
            C0031B0 c0031b02 = (C0031B0) c0585z.f2100f;
            if (i22 >= c0031b02.f58a) {
                return new C4722x0(c8315n.m13918i());
            }
            C4708q0 m43a2 = c0031b02.m43a(i22);
            int i23 = m43a2.f18449a;
            int[] iArr4 = new int[i23];
            Arrays.fill(iArr4, 0);
            c8315n.m13904a(new C4720w0(m43a2, false, iArr4, new boolean[i23]));
            i22++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a5 A[SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m2731k(AbstractC11857n abstractC11857n, ArrayList arrayList) {
        Iterator it;
        String str;
        String str2;
        List list;
        C2073F9 c2073f9;
        Integer m19051h;
        Iterator it2;
        String str3;
        C2157L9 c2157l9;
        String m2719b0;
        Iterator it3;
        C2115I9 c2115i9;
        String str4;
        String str5;
        if (!(abstractC11857n instanceof C11869z)) {
            if (abstractC11857n instanceof C11849f) {
                Iterator it4 = ((Iterable) abstractC11857n).iterator();
                while (it4.hasNext()) {
                    m2731k((AbstractC11857n) it4.next(), arrayList);
                }
                return;
            }
            return;
        }
        C11869z c11869z = (C11869z) abstractC11857n;
        Object obj = c11869z.get("parts");
        C11849f c11849f = obj instanceof C11849f ? (C11849f) obj : null;
        String str6 = "slug";
        String m2719b02 = m2719b0("slug", c11869z);
        if (c11849f == null || m2719b02 == null) {
            Iterator it5 = c11869z.f50184m.values().iterator();
            while (it5.hasNext()) {
                m2731k((AbstractC11857n) it5.next(), arrayList);
            }
            return;
        }
        String m2719b03 = m2719b0("title", c11869z);
        String str7 = m2719b03 == null ? m2719b02 : m2719b03;
        Object obj2 = c11869z.get("special");
        AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
        boolean z8 = false;
        boolean m9023c = abstractC11841E != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E), Boolean.TRUE) : false;
        Iterator it6 = c11849f.f50146m.iterator();
        while (it6.hasNext()) {
            AbstractC11857n abstractC11857n2 = (AbstractC11857n) it6.next();
            C11869z c11869z2 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
            if (c11869z2 != null) {
                String m2719b04 = m2719b0(str6, c11869z2);
                if (m2719b04 == null) {
                    it = it6;
                    str = str6;
                    c2073f9 = null;
                } else {
                    Object obj3 = c11869z2.get("stills");
                    C11849f c11849f2 = obj3 instanceof C11849f ? (C11849f) obj3 : null;
                    if (c11849f2 != null) {
                        Iterator it7 = c11849f2.f50146m.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                str5 = null;
                                break;
                            }
                            AbstractC11857n abstractC11857n3 = (AbstractC11857n) it7.next();
                            C11869z c11869z3 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
                            str5 = c11869z3 != null ? m2719b0("src", c11869z3) : null;
                            if (str5 != null) {
                                break;
                            }
                        }
                        if (str5 != null) {
                            if (AbstractC7056w.m12391I0(str5, "/", z8)) {
                                str5 = "https://onepace.net".concat(str5);
                            }
                            str2 = str5;
                            Object obj4 = c11869z2.get("fileGroups");
                            list = !(obj4 instanceof C11849f) ? (C11849f) obj4 : null;
                            List list2 = C1157z.f3959m;
                            if (list == null) {
                                list = list2;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (AbstractC11857n abstractC11857n4 : list) {
                                if ((abstractC11857n4 instanceof C11869z ? (C11869z) abstractC11857n4 : null) == null) {
                                    it2 = it6;
                                    str3 = str6;
                                } else {
                                    C11869z c11869z4 = (C11869z) abstractC11857n4;
                                    Object obj5 = c11869z4.get("items");
                                    List list3 = obj5 instanceof C11849f ? (C11849f) obj5 : null;
                                    if (list3 == null) {
                                        list3 = list2;
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    for (AbstractC11857n abstractC11857n5 : list3) {
                                        C11869z c11869z5 = abstractC11857n5 instanceof C11869z ? (C11869z) abstractC11857n5 : null;
                                        if (c11869z5 == null || (m2719b0 = m2719b0("id", c11869z5)) == null) {
                                            it3 = it6;
                                            str4 = str6;
                                            c2115i9 = null;
                                        } else {
                                            it3 = it6;
                                            str4 = str6;
                                            Object obj6 = c11869z5.get("resolution");
                                            AbstractC11841E abstractC11841E2 = obj6 instanceof AbstractC11841E ? (AbstractC11841E) obj6 : null;
                                            c2115i9 = new C2115I9(m2719b0, abstractC11841E2 != null ? AbstractC11858o.m19051h(abstractC11841E2) : null);
                                        }
                                        if (c2115i9 != null) {
                                            arrayList3.add(c2115i9);
                                        }
                                        it6 = it3;
                                        str6 = str4;
                                    }
                                    it2 = it6;
                                    str3 = str6;
                                    if (!arrayList3.isEmpty()) {
                                        c2157l9 = new C2157L9(m2719b0("sub", c11869z4), m2719b0("dub", c11869z4), m2719b0("sub_accessibility", c11869z4) != null, m2719b0("variant", c11869z4), arrayList3);
                                        if (c2157l9 == null) {
                                            arrayList2.add(c2157l9);
                                        }
                                        it6 = it2;
                                        str6 = str3;
                                    }
                                }
                                c2157l9 = null;
                                if (c2157l9 == null) {
                                }
                                it6 = it2;
                                str6 = str3;
                            }
                            it = it6;
                            str = str6;
                            Object obj7 = c11869z2.get("part");
                            AbstractC11841E abstractC11841E3 = !(obj7 instanceof AbstractC11841E) ? (AbstractC11841E) obj7 : null;
                            c2073f9 = new C2073F9(m2719b04, str7, (abstractC11841E3 != null || (m19051h = AbstractC11858o.m19051h(abstractC11841E3)) == null) ? 1 : m19051h.intValue(), m2719b0("title", c11869z2), m2719b0("description", c11869z2), m2719b0("duration", c11869z2), str2, m9023c, arrayList2);
                        }
                    }
                    str2 = null;
                    Object obj42 = c11869z2.get("fileGroups");
                    if (!(obj42 instanceof C11849f)) {
                    }
                    List list22 = C1157z.f3959m;
                    if (list == null) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    while (r7.hasNext()) {
                    }
                    it = it6;
                    str = str6;
                    Object obj72 = c11869z2.get("part");
                    if (!(obj72 instanceof AbstractC11841E)) {
                    }
                    c2073f9 = new C2073F9(m2719b04, str7, (abstractC11841E3 != null || (m19051h = AbstractC11858o.m19051h(abstractC11841E3)) == null) ? 1 : m19051h.intValue(), m2719b0("title", c11869z2), m2719b0("description", c11869z2), m2719b0("duration", c11869z2), str2, m9023c, arrayList22);
                }
                if (c2073f9 != null) {
                    arrayList.add(c2073f9);
                }
            } else {
                it = it6;
                str = str6;
            }
            it6 = it;
            str6 = str;
            z8 = false;
        }
    }

    /* renamed from: l */
    public static final InterfaceC5122Z m2732l(InterfaceC0012m interfaceC0012m, C5155q c5155q, int i8) {
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        boolean z8 = (((i8 & 14) ^ 6) > 4 && c5155q.m8520g(interfaceC0012m)) || (i8 & 6) == 4;
        Object m8497O2 = c5155q.m8497O();
        if (z8 || m8497O2 == c5112u) {
            m8497O2 = new C0008i(interfaceC0012m, interfaceC5122Z, null);
            c5155q.m8525i0(m8497O2);
        }
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, interfaceC0012m);
        return interfaceC5122Z;
    }

    /* renamed from: m */
    public static final boolean m2733m(C10334d c10334d, float f8, float f9) {
        return f8 <= c10334d.f44137c && c10334d.f44135a <= f8 && f9 <= c10334d.f44138d && c10334d.f44136b <= f9;
    }

    /* renamed from: p */
    public static Bundle m2734p(Parcel parcel, int i8) {
        int m2714X = m2714X(parcel, i8);
        int dataPosition = parcel.dataPosition();
        if (m2714X == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + m2714X);
        return readBundle;
    }

    /* renamed from: q */
    public static C0726h m2735q(InterfaceC0583x interfaceC0583x) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int length = interfaceC0583x.length();
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (interfaceC0583x.mo137d(i9, elapsedRealtime)) {
                i8++;
            }
        }
        return new C0726h(1, 0, length, i8);
    }

    /* renamed from: r */
    public static int[] m2736r(Parcel parcel, int i8) {
        int m2714X = m2714X(parcel, i8);
        int dataPosition = parcel.dataPosition();
        if (m2714X == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + m2714X);
        return createIntArray;
    }

    /* renamed from: s */
    public static long[] m2737s(Parcel parcel, int i8) {
        int m2714X = m2714X(parcel, i8);
        int dataPosition = parcel.dataPosition();
        if (m2714X == 0) {
            return null;
        }
        long[] createLongArray = parcel.createLongArray();
        parcel.setDataPosition(dataPosition + m2714X);
        return createLongArray;
    }

    /* renamed from: t */
    public static Parcelable m2738t(Parcel parcel, int i8, Parcelable.Creator creator) {
        int m2714X = m2714X(parcel, i8);
        int dataPosition = parcel.dataPosition();
        if (m2714X == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + m2714X);
        return parcelable;
    }

    /* renamed from: u */
    public static String m2739u(Parcel parcel, int i8) {
        int m2714X = m2714X(parcel, i8);
        int dataPosition = parcel.dataPosition();
        if (m2714X == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + m2714X);
        return readString;
    }

    /* renamed from: v */
    public static ArrayList m2740v(Parcel parcel, int i8) {
        int m2714X = m2714X(parcel, i8);
        int dataPosition = parcel.dataPosition();
        if (m2714X == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + m2714X);
        return createStringArrayList;
    }

    /* renamed from: w */
    public static Object[] m2741w(Parcel parcel, int i8, Parcelable.Creator creator) {
        int m2714X = m2714X(parcel, i8);
        int dataPosition = parcel.dataPosition();
        if (m2714X == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + m2714X);
        return createTypedArray;
    }

    /* renamed from: x */
    public static ArrayList m2742x(Parcel parcel, int i8, Parcelable.Creator creator) {
        int m2714X = m2714X(parcel, i8);
        int dataPosition = parcel.dataPosition();
        if (m2714X == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + m2714X);
        return createTypedArrayList;
    }

    /* renamed from: y */
    public static void m2743y(Parcel parcel, int i8) {
        if (parcel.dataPosition() != i8) {
            throw new C0899A(AbstractC10303E.m16467u(i8, "Overread allowed size end="), parcel);
        }
    }

    /* renamed from: z */
    public static final C11428g m2744z() {
        C11428g c11428g = f4462o;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 2.0f);
        m504e.m8406j(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        m504e.m8415s(4.48f, 10.0f, 10.0f, 10.0f);
        m504e.m8415s(10.0f, -4.48f, 10.0f, -10.0f);
        m504e.m8414r(17.52f, 2.0f, 12.0f, 2.0f);
        m504e.m8405i();
        m504e.m8413q(10.0f, 17.0f);
        m504e.m8412p(-5.0f, -5.0f);
        m504e.m8412p(1.41f, -1.41f);
        m504e.m8411o(10.0f, 14.17f);
        m504e.m8412p(7.59f, -7.59f);
        m504e.m8411o(19.0f, 8.0f);
        m504e.m8412p(-9.0f, 9.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f4462o = m18651b;
        return m18651b;
    }

    /* renamed from: O */
    public abstract int mo2745O(int i8);

    /* renamed from: Q */
    public abstract int mo2746Q(int i8);

    @Override // p155S0.InterfaceC4038e
    /* renamed from: b */
    public int mo2747b(int i8) {
        return mo2746Q(i8);
    }

    @Override // p155S0.InterfaceC4038e
    /* renamed from: e */
    public int mo2748e(int i8) {
        return mo2745O(i8);
    }

    @Override // p155S0.InterfaceC4038e
    /* renamed from: n */
    public int mo2749n(int i8) {
        int mo2745O = mo2745O(i8);
        if (mo2745O == -1 || mo2745O(mo2745O) == -1) {
            return -1;
        }
        return mo2745O;
    }

    @Override // p155S0.InterfaceC4038e
    /* renamed from: o */
    public int mo2750o(int i8) {
        int mo2746Q = mo2746Q(i8);
        if (mo2746Q == -1 || mo2746Q(mo2746Q) == -1) {
            return -1;
        }
        return mo2746Q;
    }
}
