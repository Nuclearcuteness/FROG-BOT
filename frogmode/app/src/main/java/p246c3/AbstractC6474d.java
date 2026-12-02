package p246c3;

import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.chromium.net.UrlRequest;
import p003A2.C0064d0;
import p003A2.C0076j0;
import p028D1.C0548t;
import p038E3.C0776f0;
import p055G2.C1199F;
import p064H2.C1426f;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p072I2.C1729a;
import p072I2.C1732d;
import p072I2.C1733e;
import p072I2.C1751w;
import p072I2.C1752x;
import p078J.C1836V0;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4689h;
import p172U1.C4701n;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p188W.AbstractC5147m;
import p189W0.C5179E;
import p189W0.C5197k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.AbstractC5623f;
import p199X1.C5642y;
import p200X2.C5647d;
import p208Y1.AbstractC5724e;
import p208Y1.C5720a;
import p208Y1.C5721b;
import p208Y1.C5722c;
import p208Y1.C5723d;
import p208Y1.C5725f;
import p208Y1.C5726g;
import p241b7.AbstractC6437i;
import p292h6.InterfaceC7618d;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p442z0.AbstractC12295c;

/* renamed from: c3.d */
/* loaded from: classes3.dex */
public abstract class AbstractC6474d {

    /* renamed from: a */
    public static final byte[] f26053a;

    static {
        String str = AbstractC5617G.f22445a;
        f26053a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    /* renamed from: a */
    public static void m11215a(C5642y c5642y) {
        int i8 = c5642y.f22536b;
        c5642y.m9409O(4);
        if (c5642y.m9420n() != 1751411826) {
            i8 += 4;
        }
        c5642y.m9408N(i8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:269:0x05bb, code lost:
    
        if (r13 == 2) goto L273;
     */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x085c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0a37 A[LOOP:15: B:409:0x0a37->B:418:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:420:? A[LOOP:14: B:404:0x0a20->B:420:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:421:? A[LOOP:13: B:401:0x0a18->B:421:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:422:? A[LOOP:12: B:397:0x09fe->B:422:?, LOOP_END, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m11216b(C5642y c5642y, int i8, int i9, int i10, int i11, String str, boolean z8, C4701n c4701n, C1426f c1426f, int i12) {
        int i13;
        int m9402H;
        int m9420n;
        int i14;
        int i15;
        C4701n c4701n2;
        String str2;
        int i16;
        String str3;
        int i17;
        int i18;
        int i19;
        int i20;
        String str4;
        int i21;
        String str5;
        C0076j0 c0076j0;
        int i22;
        List list;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        C5642y c5642y2;
        String m9432z;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        boolean m3775h;
        int m3776i;
        int m3776i2;
        int i35;
        boolean z9;
        int i36;
        int i37;
        boolean m3775h2;
        int i38;
        int i39;
        boolean z10;
        String str6;
        String format;
        C5642y c5642y3 = c5642y;
        int i40 = i8;
        int i41 = i10;
        c5642y3.m9408N(i9 + 16);
        if (z8) {
            int m9402H2 = c5642y3.m9402H();
            c5642y3.m9409O(6);
            i13 = m9402H2;
        } else {
            c5642y3.m9409O(8);
            i13 = 0;
        }
        char c6 = 0;
        if (i13 == 0 || i13 == 1) {
            m9402H = c5642y3.m9402H();
            c5642y3.m9409O(6);
            int m9397C = c5642y3.m9397C();
            c5642y3.m9408N(c5642y3.f22536b - 4);
            m9420n = c5642y3.m9420n();
            if (i13 == 1) {
                c5642y3.m9409O(16);
            }
            i14 = m9397C;
            i15 = -1;
        } else {
            if (i13 != 2) {
                return;
            }
            c5642y3.m9409O(16);
            i14 = (int) Math.round(Double.longBitsToDouble(c5642y3.m9428v()));
            m9402H = c5642y3.m9400F();
            c5642y3.m9409O(4);
            int m9400F = c5642y3.m9400F();
            int m9400F2 = c5642y3.m9400F();
            boolean z11 = (m9400F2 & 1) != 0;
            boolean z12 = (m9400F2 & 2) != 0;
            if (z11) {
                if (m9400F == 32) {
                    i15 = 4;
                    c5642y3.m9409O(8);
                    m9420n = 0;
                }
                i15 = -1;
                c5642y3.m9409O(8);
                m9420n = 0;
            } else {
                if (m9400F == 8) {
                    i15 = 3;
                } else if (m9400F == 16) {
                    i15 = z12 ? 268435456 : 2;
                } else if (m9400F == 24) {
                    i15 = z12 ? 1342177280 : 21;
                } else {
                    if (m9400F == 32) {
                        i15 = z12 ? 1610612736 : 22;
                    }
                    i15 = -1;
                }
                c5642y3.m9409O(8);
                m9420n = 0;
            }
        }
        if (i40 == 1767992678) {
            i14 = -1;
            m9402H = -1;
        } else {
            if (i40 != 1935764850) {
                i14 = i40 == 1935767394 ? 16000 : 8000;
            }
            m9402H = 1;
        }
        int i42 = c5642y3.f22536b;
        if (i40 == 1701733217) {
            Pair m11222h = m11222h(c5642y3, i9, i41);
            if (m11222h != null) {
                i40 = ((Integer) m11222h.first).intValue();
                c4701n2 = c4701n == null ? null : c4701n.m7789a(((C6488r) m11222h.second).f26184b);
                ((C6488r[]) c1426f.f4957d)[i12] = (C6488r) m11222h.second;
            } else {
                c4701n2 = c4701n;
            }
            c5642y3.m9408N(i42);
        } else {
            c4701n2 = c4701n;
        }
        String str7 = "audio/mhm1";
        if (i40 == 1633889587) {
            i16 = i15;
            str2 = "audio/ac3";
        } else if (i40 == 1700998451) {
            i16 = i15;
            str2 = "audio/eac3";
        } else if (i40 == 1633889588) {
            i16 = i15;
            str2 = "audio/ac4";
        } else {
            if (i40 == 1685353315) {
                str2 = "audio/vnd.dts";
            } else if (i40 == 1685353320 || i40 == 1685353324) {
                str2 = "audio/vnd.dts.hd";
            } else if (i40 == 1685353317) {
                str2 = "audio/vnd.dts.hd;profile=lbr";
            } else if (i40 == 1685353336) {
                str2 = "audio/vnd.dts.uhd;profile=p2";
            } else if (i40 == 1935764850) {
                str2 = "audio/3gpp";
            } else if (i40 == 1935767394) {
                str2 = "audio/amr-wb";
            } else {
                if (i40 != 1936684916) {
                    if (i40 != 1953984371) {
                        if (i40 == 1819304813) {
                            i16 = i15 != -1 ? i15 : 268435456;
                        } else if (i40 == 778924082 || i40 == 778924083) {
                            str2 = "audio/mpeg";
                        } else if (i40 == 1835557169) {
                            str2 = "audio/mha1";
                        } else if (i40 == 1835560241) {
                            str2 = "audio/mhm1";
                        } else if (i40 == 1634492771) {
                            str2 = "audio/alac";
                        } else if (i40 == 1634492791) {
                            str2 = "audio/g711-alaw";
                        } else if (i40 == 1970037111) {
                            str2 = "audio/g711-mlaw";
                        } else if (i40 == 1332770163) {
                            str2 = "audio/opus";
                        } else if (i40 == 1716281667) {
                            str2 = "audio/flac";
                        } else if (i40 == 1835823201) {
                            str2 = "audio/true-hd";
                        } else if (i40 == 1767992678) {
                            str2 = "audio/iamf";
                        } else {
                            i16 = i15;
                            str2 = null;
                        }
                    }
                    str2 = "audio/raw";
                }
                str2 = "audio/raw";
                i16 = 2;
            }
            i16 = i15;
        }
        C0076j0 c0076j02 = null;
        String str8 = null;
        List list2 = null;
        C1199F c1199f = null;
        while (true) {
            int i43 = i16;
            if (i42 - i9 >= i41) {
                String str9 = str2;
                int i44 = i14;
                String str10 = str8;
                int i45 = m9402H;
                List list3 = list2;
                if (((C4711s) c1426f.f4958e) != null || str9 == null) {
                    return;
                }
                C4709r c4709r = new C4709r();
                c4709r.f18468a = Integer.toString(i11);
                c4709r.f18480m = AbstractC4668T.m7742q(str9);
                c4709r.f18477j = str10;
                c4709r.f18458E = i45;
                c4709r.f18459F = i44;
                c4709r.f18460G = i43;
                c4709r.f18483p = list3;
                c4709r.f18484q = c4701n2;
                c4709r.f18471d = str;
                if (c0076j02 != null) {
                    C0076j0 c0076j03 = c0076j02;
                    c4709r.f18475h = AbstractC6437i.m11021K(c0076j03.f265m);
                    c4709r.f18476i = AbstractC6437i.m11021K(c0076j03.f266n);
                } else {
                    C1199F c1199f2 = c1199f;
                    if (c1199f2 != null) {
                        c4709r.f18475h = AbstractC6437i.m11021K(c1199f2.f4107a);
                        c4709r.f18476i = AbstractC6437i.m11021K(c1199f2.f4108b);
                    }
                }
                c1426f.f4958e = new C4711s(c4709r);
                return;
            }
            c5642y3.m9408N(i42);
            int m9420n2 = c5642y3.m9420n();
            i16 = i43;
            AbstractC1730b.m3795e("childAtomSize must be positive", m9420n2 > 0);
            int m9420n3 = c5642y3.m9420n();
            String str11 = str8;
            if (m9420n3 == 1835557187) {
                c5642y3.m9408N(i42 + 8);
                c5642y3.m9409O(1);
                int m9396B = c5642y3.m9396B();
                c5642y3.m9409O(1);
                if (Objects.equals(str2, str7)) {
                    Object[] objArr = new Object[1];
                    objArr[c6] = Integer.valueOf(m9396B);
                    format = String.format("mhm1.%02X", objArr);
                } else {
                    Object[] objArr2 = new Object[1];
                    objArr2[c6] = Integer.valueOf(m9396B);
                    format = String.format("mha1.%02X", objArr2);
                }
                String str12 = format;
                int m9402H3 = c5642y3.m9402H();
                byte[] bArr = new byte[m9402H3];
                String str13 = str2;
                c5642y3.m9418l(bArr, 0, m9402H3);
                list2 = list2 == null ? AbstractC8318Q.m13924t(bArr) : AbstractC8318Q.m13925u(bArr, (byte[]) list2.get(0));
                str4 = str13;
                str3 = str7;
                i18 = i42;
                str11 = str12;
                i17 = i40;
                i19 = m9420n2;
            } else {
                String str14 = str2;
                if (m9420n3 == 1835557200) {
                    c5642y3.m9408N(i42 + 8);
                    int m9396B2 = c5642y3.m9396B();
                    if (m9396B2 > 0) {
                        byte[] bArr2 = new byte[m9396B2];
                        c5642y3.m9418l(bArr2, 0, m9396B2);
                        list2 = list2 == null ? AbstractC8318Q.m13924t(bArr2) : AbstractC8318Q.m13925u((byte[]) list2.get(0), bArr2);
                    }
                    str4 = str14;
                    i19 = m9420n2;
                    str3 = str7;
                    i18 = i42;
                    c0076j0 = c0076j02;
                } else if (m9420n3 == 1702061171 || (z8 && m9420n3 == 2002876005)) {
                    int i46 = m9420n2;
                    str3 = str7;
                    int i47 = i42;
                    int i48 = i14;
                    List list4 = list2;
                    i17 = i40;
                    int i49 = m9402H;
                    if (m9420n3 == 1702061171) {
                        i19 = i46;
                        i20 = i47;
                        i18 = i20;
                    } else {
                        int i50 = c5642y3.f22536b;
                        i18 = i47;
                        AbstractC1730b.m3795e(null, i50 >= i18);
                        while (true) {
                            i19 = i46;
                            if (i50 - i18 < i19) {
                                c5642y3.m9408N(i50);
                                int m9420n4 = c5642y3.m9420n();
                                AbstractC1730b.m3795e("childAtomSize must be positive", m9420n4 > 0);
                                if (c5642y3.m9420n() == 1702061171) {
                                    i20 = i50;
                                } else {
                                    i50 += m9420n4;
                                    i46 = i19;
                                }
                            } else {
                                i20 = -1;
                            }
                        }
                    }
                    if (i20 != -1) {
                        C0076j0 m11217c = m11217c(i20, c5642y3);
                        str4 = (String) m11217c.f267o;
                        byte[] bArr3 = (byte[]) m11217c.f268p;
                        if (bArr3 == null) {
                            c0076j02 = m11217c;
                        } else if ("audio/vorbis".equals(str4)) {
                            C5642y c5642y4 = new C5642y(bArr3);
                            c5642y4.m9409O(1);
                            int i51 = 0;
                            while (true) {
                                if (c5642y4.m9410a() > 0) {
                                    i22 = 255;
                                    if (c5642y4.m9417k() == 255) {
                                        i51 += 255;
                                        c5642y4.m9409O(1);
                                    }
                                } else {
                                    i22 = 255;
                                }
                            }
                            int m9396B3 = c5642y4.m9396B() + i51;
                            int i52 = 0;
                            while (true) {
                                c0076j02 = m11217c;
                                if (c5642y4.m9410a() > 0 && c5642y4.m9417k() == i22) {
                                    i52 += i22;
                                    c5642y4.m9409O(1);
                                    m11217c = c0076j02;
                                }
                            }
                            int m9396B4 = c5642y4.m9396B() + i52;
                            byte[] bArr4 = new byte[m9396B3];
                            int i53 = c5642y4.f22536b;
                            System.arraycopy(bArr3, i53, bArr4, 0, m9396B3);
                            int i54 = i53 + m9396B3 + m9396B4;
                            int length = bArr3.length - i54;
                            byte[] bArr5 = new byte[length];
                            System.arraycopy(bArr3, i54, bArr5, 0, length);
                            list2 = AbstractC8318Q.m13925u(bArr4, bArr5);
                            m9402H = i49;
                            i14 = i48;
                        } else {
                            if ("audio/mp4a-latm".equals(str4)) {
                                C1729a m3808r = AbstractC1730b.m3808r(new C1726K(bArr3.length, bArr3), false);
                                i21 = m3808r.f6145b;
                                m9402H = m3808r.f6146c;
                                str5 = m3808r.f6144a;
                            } else {
                                m9402H = i49;
                                i21 = i48;
                                str5 = str11;
                            }
                            list2 = AbstractC8318Q.m13924t(bArr3);
                            c0076j0 = m11217c;
                            str11 = str5;
                            i14 = i21;
                            int i55 = i18 + i19;
                            i41 = i10;
                            c0076j02 = c0076j0;
                            str2 = str4;
                            i40 = i17;
                            str8 = str11;
                            str7 = str3;
                            c6 = 0;
                            i42 = i55;
                            c5642y3 = c5642y;
                        }
                    } else {
                        str4 = str14;
                    }
                    m9402H = i49;
                    i14 = i48;
                    list2 = list4;
                } else if (m9420n3 == 1651798644) {
                    c5642y3.m9408N(i42 + 8);
                    c5642y3.m9409O(4);
                    String str15 = str7;
                    c0076j0 = c0076j02;
                    str4 = str14;
                    c1199f = new C1199F(c5642y3.m9398D(), c5642y3.m9398D());
                    i18 = i42;
                    str3 = str15;
                    i19 = m9420n2;
                } else {
                    String str16 = str7;
                    int[] iArr = AbstractC1730b.f6152f;
                    int[] iArr2 = AbstractC1730b.f6150d;
                    if (m9420n3 == 1684103987) {
                        c5642y3.m9408N(i42 + 8);
                        String num = Integer.toString(i11);
                        C1726K c1726k = new C1726K();
                        c1726k.m3783p(c5642y3);
                        int i56 = iArr2[c1726k.m3776i(2)];
                        c1726k.m3787t(8);
                        int i57 = iArr[c1726k.m3776i(3)];
                        if (c1726k.m3776i(1) != 0) {
                            i57++;
                        }
                        int i58 = AbstractC1730b.f6153g[c1726k.m3776i(5)] * 1000;
                        c1726k.m3770c();
                        c5642y3.m9408N(c1726k.m3773f());
                        C4709r c4709r2 = new C4709r();
                        c4709r2.f18468a = num;
                        c4709r2.f18480m = AbstractC4668T.m7742q("audio/ac3");
                        c4709r2.f18458E = i57;
                        c4709r2.f18459F = i56;
                        c4709r2.f18484q = c4701n2;
                        c4709r2.f18471d = str;
                        c4709r2.f18475h = i58;
                        c4709r2.f18476i = i58;
                        c1426f.f4958e = new C4711s(c4709r2);
                        i23 = i42;
                        i25 = i14;
                        str3 = str16;
                        i24 = m9402H;
                        list = list2;
                    } else if (m9420n3 == 1684366131) {
                        c5642y3.m9408N(i42 + 8);
                        String num2 = Integer.toString(i11);
                        C1726K c1726k2 = new C1726K();
                        c1726k2.m3783p(c5642y3);
                        int m3776i3 = c1726k2.m3776i(13) * 1000;
                        c1726k2.m3787t(3);
                        int i59 = iArr2[c1726k2.m3776i(2)];
                        c1726k2.m3787t(10);
                        int i60 = iArr[c1726k2.m3776i(3)];
                        if (c1726k2.m3776i(1) != 0) {
                            i60++;
                        }
                        int i61 = i60;
                        c1726k2.m3787t(3);
                        int m3776i4 = c1726k2.m3776i(4);
                        c1726k2.m3787t(1);
                        if (m3776i4 > 0) {
                            str3 = str16;
                            c1726k2.m3787t(6);
                            if (c1726k2.m3776i(1) != 0) {
                                i61 += 2;
                            }
                            c1726k2.m3787t(1);
                        } else {
                            str3 = str16;
                        }
                        int i62 = i61;
                        list = list2;
                        if (c1726k2.m3769b() > 7) {
                            c1726k2.m3787t(7);
                            if (c1726k2.m3776i(1) != 0) {
                                str6 = "audio/eac3-joc";
                                c1726k2.m3770c();
                                c5642y3.m9408N(c1726k2.m3773f());
                                C4709r c4709r3 = new C4709r();
                                c4709r3.f18468a = num2;
                                c4709r3.f18480m = AbstractC4668T.m7742q(str6);
                                c4709r3.f18458E = i62;
                                c4709r3.f18459F = i59;
                                c4709r3.f18484q = c4701n2;
                                c4709r3.f18471d = str;
                                c4709r3.f18476i = m3776i3;
                                c1426f.f4958e = new C4711s(c4709r3);
                                i23 = i42;
                                i25 = i14;
                                i24 = m9402H;
                            }
                        }
                        str6 = "audio/eac3";
                        c1726k2.m3770c();
                        c5642y3.m9408N(c1726k2.m3773f());
                        C4709r c4709r32 = new C4709r();
                        c4709r32.f18468a = num2;
                        c4709r32.f18480m = AbstractC4668T.m7742q(str6);
                        c4709r32.f18458E = i62;
                        c4709r32.f18459F = i59;
                        c4709r32.f18484q = c4701n2;
                        c4709r32.f18471d = str;
                        c4709r32.f18476i = m3776i3;
                        c1426f.f4958e = new C4711s(c4709r32);
                        i23 = i42;
                        i25 = i14;
                        i24 = m9402H;
                    } else {
                        str3 = str16;
                        list = list2;
                        if (m9420n3 == 1684103988) {
                            c5642y3.m9408N(i42 + 8);
                            String num3 = Integer.toString(i11);
                            C1726K c1726k3 = new C1726K();
                            c1726k3.m3783p(c5642y3);
                            int m3769b = c1726k3.m3769b();
                            int m3776i5 = c1726k3.m3776i(3);
                            if (m3776i5 > 1) {
                                throw C4670V.m7745c("Unsupported AC-4 DSI version: " + m3776i5);
                            }
                            int m3776i6 = c1726k3.m3776i(7);
                            int i63 = c1726k3.m3775h() ? 48000 : 44100;
                            c1726k3.m3787t(4);
                            int m3776i7 = c1726k3.m3776i(9);
                            int i64 = 1;
                            if (m3776i6 > 1) {
                                if (m3776i5 == 0) {
                                    throw C4670V.m7745c("Invalid AC-4 DSI version: " + m3776i5);
                                }
                                if (c1726k3.m3775h()) {
                                    c1726k3.m3787t(16);
                                    if (c1726k3.m3775h()) {
                                        c1726k3.m3787t(128);
                                    }
                                }
                                i64 = 1;
                            }
                            if (m3776i5 == i64) {
                                i28 = m3776i6;
                                if (c1726k3.m3769b() < 66) {
                                    throw C4670V.m7745c("Invalid AC-4 DSI bitrate.");
                                }
                                c1726k3.m3787t(66);
                                c1726k3.m3770c();
                            } else {
                                i28 = m3776i6;
                            }
                            C1732d c1732d = new C1732d();
                            c1732d.f6178a = true;
                            c1732d.f6179b = -1;
                            c1732d.f6180c = -1;
                            c1732d.f6181d = true;
                            i23 = i42;
                            c1732d.f6182e = 2;
                            c1732d.f6183f = 1;
                            c1732d.f6184g = 0;
                            int i65 = 0;
                            while (i65 < m3776i7) {
                                if (m3776i5 == 0) {
                                    m3775h = c1726k3.m3775h();
                                    m3776i = c1726k3.m3776i(5);
                                    m3776i2 = c1726k3.m3776i(5);
                                    i35 = 0;
                                    z9 = false;
                                    i30 = i14;
                                    i36 = 0;
                                } else {
                                    int i66 = m3776i7;
                                    int m3776i8 = c1726k3.m3776i(8);
                                    i30 = i14;
                                    int m3776i9 = c1726k3.m3776i(8);
                                    int m3776i10 = m3776i9 == 255 ? c1726k3.m3776i(16) + m3776i9 : m3776i9;
                                    if (m3776i8 > 2) {
                                        c1726k3.m3787t(m3776i10 * 8);
                                        i65++;
                                        m3776i7 = i66;
                                        i14 = i30;
                                    } else {
                                        int m3769b2 = (m3769b - c1726k3.m3769b()) / 8;
                                        m3776i = c1726k3.m3776i(5);
                                        z9 = m3776i == 31;
                                        m3776i2 = m3776i8;
                                        i35 = m3769b2;
                                        i36 = m3776i10;
                                        m3775h = false;
                                    }
                                }
                                c1732d.f6183f = m3776i2;
                                i31 = m9402H;
                                if (m3775h || z9 || m3776i != 6) {
                                    i29 = i40;
                                    c1732d.f6184g = c1726k3.m3776i(3);
                                    if (c1726k3.m3775h()) {
                                        c1726k3.m3787t(5);
                                    }
                                    c1726k3.m3787t(2);
                                    if (m3776i5 == 1 && (m3776i2 == 1 || m3776i2 == 2)) {
                                        c1726k3.m3787t(2);
                                    }
                                    c1726k3.m3787t(5);
                                    c1726k3.m3787t(10);
                                    if (m3776i5 == 1) {
                                        if (m3776i2 > 0) {
                                            c1732d.f6178a = c1726k3.m3775h();
                                        }
                                        if (c1732d.f6178a) {
                                            if (m3776i2 != 1) {
                                                i38 = 2;
                                            }
                                            int m3776i11 = c1726k3.m3776i(5);
                                            if (m3776i11 >= 0 && m3776i11 <= 15) {
                                                c1732d.f6179b = m3776i11;
                                            }
                                            if (m3776i11 < 11 || m3776i11 > 14) {
                                                i38 = 2;
                                            } else {
                                                c1732d.f6181d = c1726k3.m3775h();
                                                i38 = 2;
                                                c1732d.f6182e = c1726k3.m3776i(2);
                                            }
                                            c1726k3.m3787t(24);
                                        } else {
                                            i38 = 2;
                                        }
                                        if (m3776i2 == 1 || m3776i2 == i38) {
                                            if (c1726k3.m3775h() && c1726k3.m3775h()) {
                                                c1726k3.m3787t(i38);
                                            }
                                            if (c1726k3.m3775h()) {
                                                c1726k3.m3786s();
                                                int i67 = 8;
                                                int m3776i12 = c1726k3.m3776i(8);
                                                i37 = m3776i2;
                                                int i68 = 0;
                                                while (i68 < m3776i12) {
                                                    c1726k3.m3787t(i67);
                                                    i68++;
                                                    i67 = 8;
                                                }
                                                if (m3775h && !z9) {
                                                    c1726k3.m3786s();
                                                    if (m3776i == 0 || m3776i == 1 || m3776i == 2) {
                                                        if (i37 == 0) {
                                                            for (int i69 = 0; i69 < 2; i69++) {
                                                                AbstractC1730b.m3809s(c1726k3, c1732d);
                                                            }
                                                        } else {
                                                            for (int i70 = 0; i70 < 2; i70++) {
                                                                AbstractC1730b.m3810t(c1726k3, c1732d);
                                                            }
                                                        }
                                                    } else if (m3776i == 3 || m3776i == 4) {
                                                        if (i37 == 0) {
                                                            for (int i71 = 0; i71 < 3; i71++) {
                                                                AbstractC1730b.m3809s(c1726k3, c1732d);
                                                            }
                                                        } else {
                                                            for (int i72 = 0; i72 < 3; i72++) {
                                                                AbstractC1730b.m3810t(c1726k3, c1732d);
                                                            }
                                                        }
                                                    } else if (m3776i != 5) {
                                                        int m3776i13 = c1726k3.m3776i(7);
                                                        for (int i73 = 0; i73 < m3776i13; i73++) {
                                                            c1726k3.m3787t(8);
                                                        }
                                                    } else if (i37 == 0) {
                                                        AbstractC1730b.m3809s(c1726k3, c1732d);
                                                    } else {
                                                        int m3776i14 = c1726k3.m3776i(3);
                                                        for (int i74 = 0; i74 < m3776i14 + 2; i74++) {
                                                            AbstractC1730b.m3810t(c1726k3, c1732d);
                                                        }
                                                    }
                                                } else if (i37 != 0) {
                                                    AbstractC1730b.m3809s(c1726k3, c1732d);
                                                } else {
                                                    AbstractC1730b.m3810t(c1726k3, c1732d);
                                                }
                                                c1726k3.m3786s();
                                                m3775h2 = c1726k3.m3775h();
                                            }
                                        }
                                    }
                                    i37 = m3776i2;
                                    if (m3775h) {
                                    }
                                    if (i37 != 0) {
                                    }
                                    c1726k3.m3786s();
                                    m3775h2 = c1726k3.m3775h();
                                } else {
                                    i29 = i40;
                                    i37 = m3776i2;
                                    m3775h2 = true;
                                }
                                if (m3775h2) {
                                    int m3776i15 = c1726k3.m3776i(7);
                                    for (int i75 = 0; i75 < m3776i15; i75++) {
                                        c1726k3.m3787t(15);
                                    }
                                }
                                if (i37 > 0) {
                                    if (c1726k3.m3775h()) {
                                        if (c1726k3.m3769b() < 66) {
                                            z10 = false;
                                        } else {
                                            c1726k3.m3787t(66);
                                            z10 = true;
                                        }
                                        if (!z10) {
                                            throw C4670V.m7745c("Can't parse bitrate DSI.");
                                        }
                                    }
                                    if (c1726k3.m3775h()) {
                                        c1726k3.m3770c();
                                        c1726k3.m3788u(c1726k3.m3776i(16));
                                        int m3776i16 = c1726k3.m3776i(5);
                                        for (int i76 = 0; i76 < m3776i16; i76++) {
                                            c1726k3.m3787t(3);
                                            c1726k3.m3787t(8);
                                        }
                                    }
                                    i39 = 1;
                                } else {
                                    i39 = 1;
                                }
                                c1726k3.m3770c();
                                if (m3776i5 == i39) {
                                    int m3769b3 = ((m3769b - c1726k3.m3769b()) / 8) - i35;
                                    if (i36 < m3769b3) {
                                        throw C4670V.m7745c("pres_bytes is smaller than presentation bytes read.");
                                    }
                                    c1726k3.m3788u(i36 - m3769b3);
                                }
                                if (c1732d.f6178a && c1732d.f6179b == -1) {
                                    throw C4670V.m7745c("Can't determine channel mode of presentation " + i65);
                                }
                                if (c1732d.f6178a) {
                                    int i77 = c1732d.f6180c;
                                    if (i77 > 0) {
                                        i32 = i77 + 1;
                                        if (c1732d.f6184g == 4 && i32 == 17) {
                                            i32 = 21;
                                        }
                                    } else {
                                        int i78 = c1732d.f6184g;
                                        if (i78 != 0) {
                                            if (i78 == 1) {
                                                i32 = 6;
                                            } else if (i78 == 2) {
                                                i32 = 8;
                                            } else if (i78 == 3) {
                                                i32 = 10;
                                            } else if (i78 != 4) {
                                                AbstractC5622e.m9364k("Ac4Util", "AC-4 level " + c1732d.f6184g + " has not been defined.");
                                            } else {
                                                i32 = 12;
                                            }
                                        }
                                        i32 = 2;
                                    }
                                } else {
                                    int i79 = c1732d.f6179b;
                                    boolean z13 = c1732d.f6181d;
                                    int i80 = c1732d.f6182e;
                                    switch (i79) {
                                        case 0:
                                            i33 = 11;
                                            i34 = 1;
                                            break;
                                        case 1:
                                            i33 = 11;
                                            i34 = 2;
                                            break;
                                        case 2:
                                            i33 = 11;
                                            i34 = 3;
                                            break;
                                        case 3:
                                            i33 = 11;
                                            i34 = 5;
                                            break;
                                        case 4:
                                            i33 = 11;
                                            i34 = 6;
                                            break;
                                        case 5:
                                        case 7:
                                        case 9:
                                            i33 = 11;
                                            i34 = 7;
                                            break;
                                        case 6:
                                        case 8:
                                        case 10:
                                            i33 = 11;
                                            i34 = 8;
                                            break;
                                        case 11:
                                            i33 = 11;
                                            i34 = 11;
                                            break;
                                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                            i33 = 11;
                                            i34 = 12;
                                            break;
                                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                            i33 = 11;
                                            i34 = 13;
                                            break;
                                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                            i33 = 11;
                                            i34 = 14;
                                            break;
                                        case AbstractC12295c.f51960e /* 15 */:
                                            i33 = 11;
                                            i34 = 24;
                                            break;
                                        default:
                                            i33 = 11;
                                            i34 = -1;
                                            break;
                                    }
                                    if (i79 == i33 || i79 == 12 || i79 == 13 || i79 == 14) {
                                        if (!z13) {
                                            i34 -= 2;
                                        }
                                        if (i80 == 0) {
                                            i34 -= 4;
                                        } else if (i80 == 1) {
                                            i34 -= 2;
                                        }
                                    }
                                    i32 = i34;
                                }
                                if (i32 > 0) {
                                    throw C4670V.m7745c("Cannot determine channel count of presentation.");
                                }
                                Object[] objArr3 = {Integer.valueOf(i28), Integer.valueOf(c1732d.f6183f), Integer.valueOf(c1732d.f6184g)};
                                String str17 = AbstractC5617G.f22445a;
                                String format2 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr3);
                                C4709r c4709r4 = new C4709r();
                                c4709r4.f18468a = num3;
                                c4709r4.f18480m = AbstractC4668T.m7742q("audio/ac4");
                                c4709r4.f18458E = i32;
                                c4709r4.f18459F = i63;
                                c4709r4.f18484q = c4701n2;
                                c4709r4.f18471d = str;
                                c4709r4.f18477j = format2;
                                c1426f.f4958e = new C4711s(c4709r4);
                                i25 = i30;
                                i24 = i31;
                                i17 = i29;
                            }
                            i29 = i40;
                            i30 = i14;
                            i31 = m9402H;
                            if (c1732d.f6178a) {
                            }
                            if (i32 > 0) {
                            }
                        } else {
                            int i81 = i40;
                            i23 = i42;
                            int i82 = i14;
                            int i83 = m9402H;
                            if (m9420n3 == 1684892784) {
                                if (m9420n <= 0) {
                                    throw C4670V.m7743a(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + m9420n);
                                }
                                c0076j0 = c0076j02;
                                str4 = str14;
                                i14 = m9420n;
                                i19 = m9420n2;
                                list2 = list;
                                i18 = i23;
                                i17 = i81;
                                m9402H = 2;
                            } else if (m9420n3 == 1684305011 || m9420n3 == 1969517683) {
                                i17 = i81;
                                C4709r c4709r5 = new C4709r();
                                c4709r5.f18468a = Integer.toString(i11);
                                c4709r5.f18480m = AbstractC4668T.m7742q(str14);
                                i24 = i83;
                                c4709r5.f18458E = i24;
                                i25 = i82;
                                c4709r5.f18459F = i25;
                                c4709r5.f18484q = c4701n2;
                                c4709r5.f18471d = str;
                                c1426f.f4958e = new C4711s(c4709r5);
                            } else if (m9420n3 == 1682927731) {
                                int i84 = m9420n2 - 8;
                                byte[] bArr6 = f26053a;
                                byte[] copyOf = Arrays.copyOf(bArr6, bArr6.length + i84);
                                c5642y3.m9408N(i23 + 8);
                                c5642y3.m9418l(copyOf, bArr6.length, i84);
                                list2 = AbstractC1730b.m3793c(copyOf);
                                c0076j0 = c0076j02;
                                str4 = str14;
                                i19 = m9420n2;
                                i18 = i23;
                                i14 = i82;
                                m9402H = i83;
                                i17 = i81;
                            } else if (m9420n3 == 1684425825) {
                                byte[] bArr7 = new byte[m9420n2 - 8];
                                bArr7[0] = 102;
                                bArr7[1] = 76;
                                bArr7[2] = 97;
                                bArr7[3] = 67;
                                c5642y3.m9408N(i23 + 12);
                                c5642y3.m9418l(bArr7, 4, m9420n2 - 12);
                                list2 = AbstractC8318Q.m13924t(bArr7);
                                c0076j0 = c0076j02;
                                str4 = str14;
                                i19 = m9420n2;
                                i18 = i23;
                                i14 = i82;
                                m9402H = i83;
                                i17 = i81;
                            } else if (m9420n3 == 1634492771) {
                                int i85 = m9420n2 - 12;
                                byte[] bArr8 = new byte[i85];
                                c5642y3.m9408N(i23 + 12);
                                c5642y3.m9418l(bArr8, 0, i85);
                                byte[] bArr9 = AbstractC5623f.f22470a;
                                C5642y c5642y5 = new C5642y(bArr8);
                                c5642y5.m9408N(9);
                                int m9396B5 = c5642y5.m9396B();
                                c5642y5.m9408N(20);
                                Pair create = Pair.create(Integer.valueOf(c5642y5.m9400F()), Integer.valueOf(m9396B5));
                                int intValue = ((Integer) create.first).intValue();
                                int intValue2 = ((Integer) create.second).intValue();
                                list2 = AbstractC8318Q.m13924t(bArr8);
                                str4 = str14;
                                m9402H = intValue2;
                                i14 = intValue;
                                i19 = m9420n2;
                                i18 = i23;
                                i17 = i81;
                            } else if (m9420n3 == 1767990114) {
                                c5642y3.m9408N(i23 + 9);
                                long j8 = 0;
                                for (int i86 = 0; i86 < 9; i86++) {
                                    if (c5642y3.f22536b == c5642y3.f22537c) {
                                        throw new IllegalStateException("Attempting to read a byte over the limit.");
                                    }
                                    long m9396B6 = c5642y3.m9396B();
                                    j8 |= (m9396B6 & 127) << (i86 * 7);
                                    if ((m9396B6 & 128) == 0) {
                                        int m11050z = AbstractC6437i.m11050z(j8);
                                        byte[] bArr10 = new byte[m11050z];
                                        c5642y3.m9418l(bArr10, 0, m11050z);
                                        byte[] bArr11 = AbstractC5623f.f22470a;
                                        c5642y2 = new C5642y(bArr10);
                                        while ((c5642y2.m9396B() & 128) != 0) {
                                        }
                                        c5642y2.m9409O(4);
                                        int m9396B7 = c5642y2.m9396B();
                                        int m9396B8 = c5642y2.m9396B();
                                        c5642y2.m9409O(1);
                                        while ((c5642y2.m9396B() & 128) != 0) {
                                        }
                                        while ((c5642y2.m9396B() & 128) != 0) {
                                        }
                                        m9432z = c5642y2.m9432z(4, StandardCharsets.UTF_8);
                                        if (!m9432z.equals("mp4a")) {
                                            while ((c5642y2.m9396B() & 128) != 0) {
                                            }
                                            c5642y2.m9409O(2);
                                            C1726K c1726k4 = new C1726K();
                                            c1726k4.m3783p(c5642y2);
                                            int m3776i17 = c1726k4.m3776i(5);
                                            if (m3776i17 == 31) {
                                                m3776i17 = c1726k4.m3776i(6) + 32;
                                            }
                                            m9432z = AbstractC4069E1.m7231q(m9432z, m3776i17, ".40.");
                                        }
                                        Object[] objArr4 = {Integer.valueOf(m9396B7), Integer.valueOf(m9396B8), m9432z};
                                        String str18 = AbstractC5617G.f22445a;
                                        c0076j0 = c0076j02;
                                        str4 = str14;
                                        str11 = String.format(Locale.US, "iamf.%03X.%03X.%s", objArr4);
                                        list2 = AbstractC8318Q.m13924t(bArr10);
                                        i19 = m9420n2;
                                        i18 = i23;
                                        i14 = i82;
                                        m9402H = i83;
                                        i17 = i81;
                                    }
                                }
                                int m11050z2 = AbstractC6437i.m11050z(j8);
                                byte[] bArr102 = new byte[m11050z2];
                                c5642y3.m9418l(bArr102, 0, m11050z2);
                                byte[] bArr112 = AbstractC5623f.f22470a;
                                c5642y2 = new C5642y(bArr102);
                                while ((c5642y2.m9396B() & 128) != 0) {
                                }
                                c5642y2.m9409O(4);
                                int m9396B72 = c5642y2.m9396B();
                                int m9396B82 = c5642y2.m9396B();
                                c5642y2.m9409O(1);
                                while ((c5642y2.m9396B() & 128) != 0) {
                                }
                                while ((c5642y2.m9396B() & 128) != 0) {
                                }
                                m9432z = c5642y2.m9432z(4, StandardCharsets.UTF_8);
                                if (!m9432z.equals("mp4a")) {
                                }
                                Object[] objArr42 = {Integer.valueOf(m9396B72), Integer.valueOf(m9396B82), m9432z};
                                String str182 = AbstractC5617G.f22445a;
                                c0076j0 = c0076j02;
                                str4 = str14;
                                str11 = String.format(Locale.US, "iamf.%03X.%03X.%s", objArr42);
                                list2 = AbstractC8318Q.m13924t(bArr102);
                                i19 = m9420n2;
                                i18 = i23;
                                i14 = i82;
                                m9402H = i83;
                                i17 = i81;
                            } else if (m9420n3 == 1885564227) {
                                c5642y3.m9408N(i23 + 12);
                                ByteOrder byteOrder = (c5642y3.m9396B() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                int m9396B9 = c5642y3.m9396B();
                                i17 = i81;
                                if (i17 == 1768973165) {
                                    i26 = AbstractC5617G.m9262G(m9396B9, byteOrder);
                                    i27 = -1;
                                } else if (i17 == 1718641517 && m9396B9 == 32 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) {
                                    i27 = -1;
                                    i26 = 4;
                                } else {
                                    i26 = i16;
                                    i27 = -1;
                                }
                                c0076j0 = c0076j02;
                                i16 = i26;
                                if (i26 != i27) {
                                    str4 = "audio/raw";
                                    i19 = m9420n2;
                                    list2 = list;
                                    i18 = i23;
                                    i14 = i82;
                                    m9402H = i83;
                                } else {
                                    i19 = m9420n2;
                                    list2 = list;
                                    i18 = i23;
                                    i14 = i82;
                                    m9402H = i83;
                                    str4 = str14;
                                }
                            } else {
                                i17 = i81;
                                i25 = i82;
                                i24 = i83;
                            }
                            int i552 = i18 + i19;
                            i41 = i10;
                            c0076j02 = c0076j0;
                            str2 = str4;
                            i40 = i17;
                            str8 = str11;
                            str7 = str3;
                            c6 = 0;
                            i42 = i552;
                            c5642y3 = c5642y;
                        }
                        c0076j0 = c0076j02;
                        m9402H = i24;
                        i14 = i25;
                        i19 = m9420n2;
                        list2 = list;
                        i18 = i23;
                        str4 = str14;
                        int i5522 = i18 + i19;
                        i41 = i10;
                        c0076j02 = c0076j0;
                        str2 = str4;
                        i40 = i17;
                        str8 = str11;
                        str7 = str3;
                        c6 = 0;
                        i42 = i5522;
                        c5642y3 = c5642y;
                    }
                    i17 = i40;
                    c0076j0 = c0076j02;
                    m9402H = i24;
                    i14 = i25;
                    i19 = m9420n2;
                    list2 = list;
                    i18 = i23;
                    str4 = str14;
                    int i55222 = i18 + i19;
                    i41 = i10;
                    c0076j02 = c0076j0;
                    str2 = str4;
                    i40 = i17;
                    str8 = str11;
                    str7 = str3;
                    c6 = 0;
                    i42 = i55222;
                    c5642y3 = c5642y;
                }
                i17 = i40;
                int i552222 = i18 + i19;
                i41 = i10;
                c0076j02 = c0076j0;
                str2 = str4;
                i40 = i17;
                str8 = str11;
                str7 = str3;
                c6 = 0;
                i42 = i552222;
                c5642y3 = c5642y;
            }
            c0076j0 = c0076j02;
            int i5522222 = i18 + i19;
            i41 = i10;
            c0076j02 = c0076j0;
            str2 = str4;
            i40 = i17;
            str8 = str11;
            str7 = str3;
            c6 = 0;
            i42 = i5522222;
            c5642y3 = c5642y;
        }
    }

    /* renamed from: c */
    public static C0076j0 m11217c(int i8, C5642y c5642y) {
        c5642y.m9408N(i8 + 12);
        c5642y.m9409O(1);
        m11218d(c5642y);
        c5642y.m9409O(2);
        int m9396B = c5642y.m9396B();
        if ((m9396B & 128) != 0) {
            c5642y.m9409O(2);
        }
        if ((m9396B & 64) != 0) {
            c5642y.m9409O(c5642y.m9396B());
        }
        if ((m9396B & 32) != 0) {
            c5642y.m9409O(2);
        }
        c5642y.m9409O(1);
        m11218d(c5642y);
        String m7731f = AbstractC4668T.m7731f(c5642y.m9396B());
        if ("audio/mpeg".equals(m7731f) || "audio/vnd.dts".equals(m7731f) || "audio/vnd.dts.hd".equals(m7731f)) {
            return new C0076j0(-1L, -1L, m7731f, null);
        }
        c5642y.m9409O(4);
        long m9398D = c5642y.m9398D();
        long m9398D2 = c5642y.m9398D();
        c5642y.m9409O(1);
        int m11218d = m11218d(c5642y);
        byte[] bArr = new byte[m11218d];
        c5642y.m9418l(bArr, 0, m11218d);
        if (m9398D2 <= 0) {
            m9398D2 = -1;
        }
        return new C0076j0(m9398D2, m9398D > 0 ? m9398D : -1L, m7731f, bArr);
    }

    /* renamed from: d */
    public static int m11218d(C5642y c5642y) {
        int m9396B = c5642y.m9396B();
        int i8 = m9396B & 127;
        while ((m9396B & 128) == 128) {
            m9396B = c5642y.m9396B();
            i8 = (i8 << 7) | (m9396B & 127);
        }
        return i8;
    }

    /* renamed from: e */
    public static int m11219e(int i8) {
        return (i8 >> 24) & 255;
    }

    /* renamed from: f */
    public static C4667S m11220f(C5722c c5722c) {
        C5720a c5720a;
        C5723d m9529g = c5722c.m9529g(1751411826);
        C5723d m9529g2 = c5722c.m9529g(1801812339);
        C5723d m9529g3 = c5722c.m9529g(1768715124);
        if (m9529g != null && m9529g2 != null && m9529g3 != null) {
            C5642y c5642y = m9529g.f22680o;
            c5642y.m9408N(16);
            if (c5642y.m9420n() == 1835299937) {
                C5642y c5642y2 = m9529g2.f22680o;
                c5642y2.m9408N(12);
                int m9420n = c5642y2.m9420n();
                String[] strArr = new String[m9420n];
                for (int i8 = 0; i8 < m9420n; i8++) {
                    int m9420n2 = c5642y2.m9420n();
                    c5642y2.m9409O(4);
                    strArr[i8] = c5642y2.m9432z(m9420n2 - 8, StandardCharsets.UTF_8);
                }
                C5642y c5642y3 = m9529g3.f22680o;
                c5642y3.m9408N(8);
                ArrayList arrayList = new ArrayList();
                while (c5642y3.m9410a() > 8) {
                    int i9 = c5642y3.f22536b;
                    int m9420n3 = c5642y3.m9420n();
                    int m9420n4 = c5642y3.m9420n() - 1;
                    if (m9420n4 < 0 || m9420n4 >= m9420n) {
                        AbstractC4069E1.m7235u("Skipped metadata with unknown key index: ", m9420n4, "BoxParsers");
                    } else {
                        String str = strArr[m9420n4];
                        int i10 = i9 + m9420n3;
                        while (true) {
                            int i11 = c5642y3.f22536b;
                            if (i11 >= i10) {
                                c5720a = null;
                                break;
                            }
                            int m9420n5 = c5642y3.m9420n();
                            if (c5642y3.m9420n() == 1684108385) {
                                int m9420n6 = c5642y3.m9420n();
                                int m9420n7 = c5642y3.m9420n();
                                int i12 = m9420n5 - 16;
                                byte[] bArr = new byte[i12];
                                c5642y3.m9418l(bArr, 0, i12);
                                c5720a = new C5720a(str, bArr, m9420n7, m9420n6);
                                break;
                            }
                            c5642y3.m9408N(i11 + m9420n5);
                        }
                        if (c5720a != null) {
                            arrayList.add(c5720a);
                        }
                    }
                    c5642y3.m9408N(i9 + m9420n3);
                }
                if (!arrayList.isEmpty()) {
                    return new C4667S(arrayList);
                }
            }
        }
        return null;
    }

    /* renamed from: g */
    public static C5726g m11221g(C5642y c5642y) {
        long m9428v;
        long m9428v2;
        c5642y.m9408N(8);
        if (m11219e(c5642y.m9420n()) == 0) {
            m9428v = c5642y.m9398D();
            m9428v2 = c5642y.m9398D();
        } else {
            m9428v = c5642y.m9428v();
            m9428v2 = c5642y.m9428v();
        }
        return new C5726g(m9428v, m9428v2, c5642y.m9398D());
    }

    /* renamed from: h */
    public static Pair m11222h(C5642y c5642y, int i8, int i9) {
        Integer num;
        C6488r c6488r;
        Pair create;
        int i10;
        int i11;
        Integer num2;
        boolean z8;
        int i12 = c5642y.f22536b;
        while (i12 - i8 < i9) {
            c5642y.m9408N(i12);
            int m9420n = c5642y.m9420n();
            AbstractC1730b.m3795e("childAtomSize must be positive", m9420n > 0);
            if (c5642y.m9420n() == 1936289382) {
                int i13 = i12 + 8;
                int i14 = -1;
                Integer num3 = null;
                String str = null;
                int i15 = 0;
                while (i13 - i12 < m9420n) {
                    c5642y.m9408N(i13);
                    int m9420n2 = c5642y.m9420n();
                    int m9420n3 = c5642y.m9420n();
                    if (m9420n3 == 1718775137) {
                        num3 = Integer.valueOf(c5642y.m9420n());
                    } else if (m9420n3 == 1935894637) {
                        c5642y.m9409O(4);
                        str = c5642y.m9432z(4, StandardCharsets.UTF_8);
                    } else if (m9420n3 == 1935894633) {
                        i14 = i13;
                        i15 = m9420n2;
                    }
                    i13 += m9420n2;
                }
                byte[] bArr = null;
                if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
                    AbstractC1730b.m3795e("frma atom is mandatory", num3 != null);
                    AbstractC1730b.m3795e("schi atom is mandatory", i14 != -1);
                    int i16 = i14 + 8;
                    while (true) {
                        if (i16 - i14 >= i15) {
                            num = num3;
                            c6488r = null;
                            break;
                        }
                        c5642y.m9408N(i16);
                        int m9420n4 = c5642y.m9420n();
                        if (c5642y.m9420n() == 1952804451) {
                            int m11219e = m11219e(c5642y.m9420n());
                            c5642y.m9409O(1);
                            if (m11219e == 0) {
                                c5642y.m9409O(1);
                                i11 = 0;
                                i10 = 0;
                            } else {
                                int m9396B = c5642y.m9396B();
                                i10 = m9396B & 15;
                                i11 = (m9396B & 240) >> 4;
                            }
                            if (c5642y.m9396B() == 1) {
                                num2 = num3;
                                z8 = true;
                            } else {
                                num2 = num3;
                                z8 = false;
                            }
                            int m9396B2 = c5642y.m9396B();
                            byte[] bArr2 = new byte[16];
                            c5642y.m9418l(bArr2, 0, 16);
                            if (z8 && m9396B2 == 0) {
                                int m9396B3 = c5642y.m9396B();
                                byte[] bArr3 = new byte[m9396B3];
                                c5642y.m9418l(bArr3, 0, m9396B3);
                                bArr = bArr3;
                            }
                            num = num2;
                            c6488r = new C6488r(z8, str, m9396B2, bArr2, i11, i10, bArr);
                        } else {
                            i16 += m9420n4;
                        }
                    }
                    AbstractC1730b.m3795e("tenc atom is mandatory", c6488r != null);
                    String str2 = AbstractC5617G.f22445a;
                    create = Pair.create(num, c6488r);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            i12 += m9420n;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:561:0x02e8  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1426f m11223i(C5642y c5642y, C0776f0 c0776f0, String str, C4701n c4701n, boolean z8) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        C5642y c5642y2;
        C1426f c1426f;
        C4701n c4701n2;
        String str2;
        String str3;
        String str4;
        String str5;
        int i15;
        int i16;
        String str6;
        C0064d0 c0064d0;
        C1426f c1426f2;
        int i17;
        int i18;
        int i19;
        C0064d0 c0064d02;
        int i20;
        byte[] bArr;
        int i21;
        int i22;
        int i23;
        int m3776i;
        int i24;
        int i25;
        int i26;
        int i27;
        C4689h c4689h;
        C4689h c4689h2;
        int i28;
        int i29;
        String str7;
        C5179E c5179e;
        C8354n0 c8354n0;
        String str8;
        long j8;
        C5642y c5642y3 = c5642y;
        C0776f0 c0776f02 = c0776f0;
        String str9 = str;
        c5642y3.m9408N(12);
        int m9420n = c5642y3.m9420n();
        C1426f c1426f3 = new C1426f(m9420n);
        int i30 = 0;
        int i31 = 0;
        while (i31 < m9420n) {
            int i32 = c5642y3.f22536b;
            int m9420n2 = c5642y3.m9420n();
            char c6 = 11;
            String str10 = "childAtomSize must be positive";
            AbstractC1730b.m3795e("childAtomSize must be positive", m9420n2 > 0);
            int i33 = m9420n;
            int i34 = i31;
            int m9420n3 = c5642y3.m9420n();
            char c8 = 7;
            int i35 = c0776f02.f2735a;
            if (m9420n3 == 1635148593 || m9420n3 == 1635148595 || m9420n3 == 1701733238 || m9420n3 == 1831958048 || m9420n3 == 1836070006 || m9420n3 == 1752589105 || m9420n3 == 1751479857 || m9420n3 == 1932670515 || m9420n3 == 1211250227 || m9420n3 == 1748121139 || m9420n3 == 1987063864 || m9420n3 == 1987063865 || m9420n3 == 1635135537 || m9420n3 == 1685479798 || m9420n3 == 1685479729 || m9420n3 == 1685481573 || m9420n3 == 1685481521) {
                i8 = m9420n3;
                i9 = i33;
                i10 = m9420n2;
                i11 = 16;
            } else if (m9420n3 == 1634760241) {
                i8 = m9420n3;
                i9 = i33;
                i10 = m9420n2;
                i11 = 16;
            } else {
                if (m9420n3 == 1836069985 || m9420n3 == 1701733217 || m9420n3 == 1633889587 || m9420n3 == 1700998451 || m9420n3 == 1633889588 || m9420n3 == 1835823201 || m9420n3 == 1685353315 || m9420n3 == 1685353317 || m9420n3 == 1685353320 || m9420n3 == 1685353324 || m9420n3 == 1685353336 || m9420n3 == 1935764850 || m9420n3 == 1935767394 || m9420n3 == 1819304813 || m9420n3 == 1936684916 || m9420n3 == 1953984371 || m9420n3 == 778924082 || m9420n3 == 778924083 || m9420n3 == 1835557169 || m9420n3 == 1835560241 || m9420n3 == 1634492771 || m9420n3 == 1634492791 || m9420n3 == 1970037111 || m9420n3 == 1332770163 || m9420n3 == 1716281667 || m9420n3 == 1767992678 || m9420n3 == 1768973165 || m9420n3 == 1718641517) {
                    i9 = i33;
                    m11216b(c5642y3, m9420n3, i32, m9420n2, c0776f02.f2735a, str9, z8, c4701n, c1426f3, i34);
                    c5642y2 = c5642y3;
                    str9 = str;
                    i14 = i32;
                    i12 = m9420n2;
                    c1426f = c1426f3;
                    i13 = i34;
                } else {
                    if (m9420n3 == 1414810956 || m9420n3 == 1954034535 || m9420n3 == 2004251764 || m9420n3 == 1937010800 || m9420n3 == 1664495672 || m9420n3 == 1836070003) {
                        c5642y3.m9408N(i32 + 16);
                        String str11 = "application/ttml+xml";
                        long j9 = Long.MAX_VALUE;
                        if (m9420n3 != 1414810956) {
                            if (m9420n3 == 1954034535) {
                                int i36 = m9420n2 - 16;
                                byte[] bArr2 = new byte[i36];
                                c5642y3.m9418l(bArr2, i30, i36);
                                c8354n0 = AbstractC8318Q.m13924t(bArr2);
                                str11 = "application/x-quicktime-tx3g";
                                j8 = Long.MAX_VALUE;
                                if (str11 != null) {
                                    C4709r c4709r = new C4709r();
                                    c4709r.f18468a = Integer.toString(i35);
                                    c4709r.f18480m = AbstractC4668T.m7742q(str11);
                                    c4709r.f18471d = str9;
                                    c4709r.f18485r = j8;
                                    c4709r.f18483p = c8354n0;
                                    c1426f3.f4958e = new C4711s(c4709r);
                                }
                            } else if (m9420n3 == 2004251764) {
                                str11 = "application/x-mp4-vtt";
                            } else if (m9420n3 == 1937010800) {
                                j9 = 0;
                            } else if (m9420n3 == 1664495672) {
                                c1426f3.f4956c = 1;
                                str11 = "application/x-mp4-cea-608";
                            } else {
                                if (m9420n3 != 1836070003) {
                                    throw new IllegalStateException();
                                }
                                int i37 = c5642y3.f22536b;
                                c5642y3.m9409O(4);
                                if (c5642y3.m9420n() == 1702061171) {
                                    byte[] bArr3 = (byte[]) m11217c(i37, c5642y3).f268p;
                                    if (bArr3 != null && bArr3.length == 64) {
                                        AbstractC3489c.m6426F(bArr3.length == 64);
                                        ArrayList arrayList = new ArrayList(16);
                                        for (int i38 = 0; i38 < bArr3.length - 3; i38 += 4) {
                                            int m11014D = AbstractC6437i.m11014D(bArr3[i38], bArr3[i38 + 1], bArr3[i38 + 2], bArr3[i38 + 3]);
                                            int i39 = (m11014D >> 16) & 255;
                                            int i40 = ((m11014D >> 8) & 255) - 128;
                                            int i41 = (m11014D & 255) - 128;
                                            arrayList.add(String.format("%06x", Integer.valueOf(AbstractC5617G.m9298i(((i41 * 17790) / 10000) + i39, 0, 255) | (AbstractC5617G.m9298i(((i40 * 14075) / 10000) + i39, 0, 255) << 16) | (AbstractC5617G.m9298i((i39 - ((i41 * 3455) / 10000)) - ((i40 * 7169) / 10000), 0, 255) << 8))));
                                        }
                                        String str12 = "size: " + c0776f02.f2738d + "x" + c0776f02.f2739e + "\npalette: " + new C0548t(", ").m1361c(arrayList) + "\n";
                                        String str13 = AbstractC5617G.f22445a;
                                        c8354n0 = AbstractC8318Q.m13924t(str12.getBytes(StandardCharsets.UTF_8));
                                        str8 = "application/vobsub";
                                    }
                                } else {
                                    c8354n0 = null;
                                    str8 = null;
                                }
                                str11 = str8;
                                j8 = Long.MAX_VALUE;
                                if (str11 != null) {
                                }
                            }
                        }
                        j8 = j9;
                        c8354n0 = null;
                        if (str11 != null) {
                        }
                    } else if (m9420n3 == 1835365492) {
                        c5642y3.m9408N(i32 + 16);
                        if (m9420n3 == 1835365492) {
                            c5642y3.m9429w();
                            String m9429w = c5642y3.m9429w();
                            if (m9429w != null) {
                                C4709r c4709r2 = new C4709r();
                                c4709r2.f18468a = Integer.toString(i35);
                                c4709r2.f18480m = AbstractC4668T.m7742q(m9429w);
                                c1426f3.f4958e = new C4711s(c4709r2);
                            }
                        }
                    } else if (m9420n3 == 1667329389) {
                        C4709r c4709r3 = new C4709r();
                        c4709r3.f18468a = Integer.toString(i35);
                        c4709r3.f18480m = AbstractC4668T.m7742q("application/x-camera-motion");
                        c1426f3.f4958e = new C4711s(c4709r3);
                    }
                    c5642y2 = c5642y3;
                    i14 = i32;
                    i9 = i33;
                    c1426f = c1426f3;
                    i13 = i34;
                    i12 = m9420n2;
                }
                c5642y2.m9408N(i14 + i12);
                c1426f3 = c1426f;
                c5642y3 = c5642y2;
                i31 = i13 + 1;
                m9420n = i9;
                i30 = 0;
            }
            byte b8 = 3;
            c5642y2 = c5642y3;
            c5642y2.m9408N(i32 + 16);
            c5642y2.m9409O(i11);
            int m9402H = c5642y2.m9402H();
            int m9402H2 = c5642y2.m9402H();
            c5642y2.m9409O(50);
            int i42 = c5642y2.f22536b;
            if (i8 == 1701733238) {
                Pair m11222h = m11222h(c5642y2, i32, i10);
                if (m11222h != null) {
                    i8 = ((Integer) m11222h.first).intValue();
                    c4701n2 = c4701n == null ? null : c4701n.m7789a(((C6488r) m11222h.second).f26184b);
                    ((C6488r[]) c1426f3.f4957d)[i34] = (C6488r) m11222h.second;
                } else {
                    c4701n2 = c4701n;
                }
                c5642y2.m9408N(i42);
            } else {
                c4701n2 = c4701n;
            }
            if (i8 == 1831958048) {
                str3 = "video/mpeg";
                str2 = "video/3gpp";
            } else if (i8 == 1211250227) {
                str3 = "video/3gpp";
                str2 = str3;
            } else {
                str2 = "video/3gpp";
                str3 = null;
            }
            i14 = i32;
            C4701n c4701n3 = c4701n2;
            String str14 = str3;
            i13 = i34;
            int i43 = i42;
            int i44 = -1;
            C0064d0 c0064d03 = null;
            String str15 = null;
            int i45 = -1;
            int i46 = -1;
            int i47 = -1;
            int i48 = 8;
            List list = null;
            boolean z9 = false;
            ByteBuffer byteBuffer = null;
            byte[] bArr4 = null;
            float f8 = 1.0f;
            int i49 = -1;
            int i50 = -1;
            int i51 = 8;
            int i52 = -1;
            int i53 = -1;
            C1199F c1199f = null;
            C0076j0 c0076j0 = null;
            while (true) {
                if (i43 - i14 >= i10) {
                    str4 = str15;
                    break;
                }
                c5642y2.m9408N(i43);
                int i54 = c5642y2.f22536b;
                int i55 = i43;
                int m9420n4 = c5642y2.m9420n();
                str4 = str15;
                if (m9420n4 == 0 && c5642y2.f22536b - i14 == i10) {
                    break;
                }
                AbstractC1730b.m3795e(str10, m9420n4 > 0);
                int m9420n5 = c5642y2.m9420n();
                int i56 = i10;
                if (m9420n5 == 1635148611) {
                    AbstractC1730b.m3795e(null, str14 == null);
                    c5642y2.m9408N(i54 + 8);
                    C1733e m3817a = C1733e.m3817a(c5642y2);
                    c1426f3.f4955b = m3817a.f6186b;
                    float f9 = !z9 ? m3817a.f6195k : f8;
                    list = m3817a.f6185a;
                    str15 = m3817a.f6196l;
                    int i57 = m3817a.f6194j;
                    int i58 = m3817a.f6191g;
                    int i59 = m3817a.f6192h;
                    int i60 = m3817a.f6193i;
                    int i61 = m3817a.f6189e;
                    i15 = m3817a.f6190f;
                    i52 = i57;
                    c1426f2 = c1426f3;
                    str6 = str10;
                    i17 = i8;
                    str5 = "video/avc";
                    f8 = f9;
                    i46 = i58;
                    i47 = i59;
                    i48 = i61;
                    i44 = i60;
                } else if (m9420n5 == 1752589123) {
                    AbstractC1730b.m3795e(null, str14 == null);
                    c5642y2.m9408N(i54 + 8);
                    C1752x m3836a = C1752x.m3836a(c5642y2, false, null);
                    c1426f3.f4955b = m3836a.f6259b;
                    float f10 = !z9 ? m3836a.f6269l : f8;
                    int i62 = m3836a.f6268k;
                    if (i62 != -1) {
                        i45 = i62;
                    }
                    list = m3836a.f6258a;
                    int i63 = m3836a.f6270m;
                    int i64 = m3836a.f6260c;
                    str15 = m3836a.f6271n;
                    int i65 = m3836a.f6261d;
                    int i66 = m3836a.f6262e;
                    int i67 = m3836a.f6265h;
                    int i68 = m3836a.f6266i;
                    int i69 = m3836a.f6267j;
                    int i70 = m3836a.f6263f;
                    int i71 = m3836a.f6264g;
                    c0064d03 = m3836a.f6272o;
                    i49 = i66;
                    i47 = i68;
                    i15 = i71;
                    i53 = i64;
                    c1426f2 = c1426f3;
                    str6 = str10;
                    i17 = i8;
                    i52 = i63;
                    i44 = i69;
                    i50 = i65;
                    f8 = f10;
                    i46 = i67;
                    i48 = i70;
                    str5 = "video/hevc";
                } else {
                    if (m9420n5 == 1818785347) {
                        AbstractC1730b.m3795e("lhvC must follow hvcC atom", "video/hevc".equals(str14));
                        AbstractC1730b.m3795e("must have at least two layers", c0064d03 != null && ((AbstractC8318Q) c0064d03.f163n).size() >= 2);
                        c5642y2.m9408N(i54 + 8);
                        c0064d03.getClass();
                        C1752x m3836a2 = C1752x.m3836a(c5642y2, true, c0064d03);
                        AbstractC1730b.m3795e("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", c1426f3.f4955b == m3836a2.f6259b);
                        int i72 = m3836a2.f6265h;
                        if (i72 != -1) {
                            AbstractC1730b.m3795e("colorSpace must be the same for both views", i46 == i72);
                        }
                        int i73 = m3836a2.f6266i;
                        if (i73 != -1) {
                            AbstractC1730b.m3795e("colorRange must be the same for both views", i47 == i73);
                        }
                        int i74 = m3836a2.f6267j;
                        if (i74 != -1) {
                            AbstractC1730b.m3795e("colorTransfer must be the same for both views", i44 == i74);
                        }
                        AbstractC1730b.m3795e("bitdepthLuma must be the same for both views", i48 == m3836a2.f6263f);
                        int i75 = i51;
                        AbstractC1730b.m3795e("bitdepthChroma must be the same for both views", i75 == m3836a2.f6264g);
                        if (list != null) {
                            C8316O c8316o = AbstractC8318Q.f35904n;
                            C8315N c8315n = new C8315N(4);
                            c8315n.m13908e(list);
                            c8315n.m13908e(m3836a2.f6258a);
                            list = c8315n.m13918i();
                        } else {
                            AbstractC1730b.m3795e("initializationData must be already set from hvcC atom", false);
                        }
                        str15 = m3836a2.f6271n;
                        str5 = "video/mv-hevc";
                        i15 = i75;
                        c1426f2 = c1426f3;
                        str6 = str10;
                        i17 = i8;
                    } else {
                        int i76 = i51;
                        if (m9420n5 == 1986361461) {
                            c5642y2.m9408N(i54 + 8);
                            int i77 = c5642y2.f22536b;
                            str5 = str14;
                            C5179E c5179e2 = null;
                            while (i77 - i54 < m9420n4) {
                                c5642y2.m9408N(i77);
                                int m9420n6 = c5642y2.m9420n();
                                int i78 = i77;
                                AbstractC1730b.m3795e(str10, m9420n6 > 0);
                                int i79 = i76;
                                if (c5642y2.m9420n() == 1702454643) {
                                    c5642y2.m9408N(i78 + 8);
                                    int i80 = c5642y2.f22536b;
                                    while (true) {
                                        if (i80 - i78 >= m9420n6) {
                                            i28 = m9420n6;
                                            i29 = i47;
                                            str7 = str10;
                                            c5179e = null;
                                            break;
                                        }
                                        c5642y2.m9408N(i80);
                                        int m9420n7 = c5642y2.m9420n();
                                        AbstractC1730b.m3795e(str10, m9420n7 > 0);
                                        i28 = m9420n6;
                                        if (c5642y2.m9420n() == 1937011305) {
                                            c5642y2.m9409O(4);
                                            int m9396B = c5642y2.m9396B();
                                            boolean z10 = (m9396B & 1) == 1;
                                            i29 = i47;
                                            boolean z11 = (m9396B & 2) == 2;
                                            str7 = str10;
                                            boolean z12 = (m9396B & 8) == 8;
                                            C6473c c6473c = new C6473c();
                                            c6473c.f26050a = z10;
                                            c6473c.f26051b = z11;
                                            c6473c.f26052c = z12;
                                            c5179e = new C5179E(5, c6473c);
                                        } else {
                                            i80 += m9420n7;
                                            m9420n6 = i28;
                                        }
                                    }
                                    c5179e2 = c5179e;
                                } else {
                                    i28 = m9420n6;
                                    i29 = i47;
                                    str7 = str10;
                                }
                                i77 = i78 + i28;
                                i76 = i79;
                                str10 = str7;
                                i47 = i29;
                            }
                            i15 = i76;
                            i16 = i47;
                            str6 = str10;
                            C5179E c5179e3 = c5179e2 == null ? null : new C5179E(6, c5179e2);
                            if (c5179e3 != null) {
                                C6473c c6473c2 = (C6473c) ((C5179E) c5179e3.f20878n).f20878n;
                                boolean z13 = c6473c2.f26052c;
                                if (c0064d03 != null && ((AbstractC8318Q) c0064d03.f163n).size() >= 2) {
                                    AbstractC1730b.m3795e("both eye views must be marked as available", c6473c2.f26050a && c6473c2.f26051b);
                                    AbstractC1730b.m3795e("for MV-HEVC, eye_views_reversed must be set to false", !z13);
                                } else if (i45 == -1) {
                                    i45 = z13 ? 5 : 4;
                                }
                            }
                        } else {
                            str5 = str14;
                            i15 = i76;
                            i16 = i47;
                            str6 = str10;
                            if (m9420n5 == 1685480259 || m9420n5 == 1685485123) {
                                c0064d0 = c0064d03;
                                c1426f2 = c1426f3;
                                i17 = i8;
                                i18 = i48;
                                i19 = i54;
                            } else if (m9420n5 == 1685485379) {
                                c0064d0 = c0064d03;
                                c1426f2 = c1426f3;
                                i17 = i8;
                                i18 = i48;
                                i19 = i54;
                            } else {
                                if (m9420n5 == 1987076931) {
                                    AbstractC1730b.m3795e(null, str5 == null);
                                    String str16 = i8 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                    c5642y2.m9408N(i54 + 12);
                                    byte m9396B2 = (byte) c5642y2.m9396B();
                                    byte m9396B3 = (byte) c5642y2.m9396B();
                                    int m9396B4 = c5642y2.m9396B();
                                    i48 = m9396B4 >> 4;
                                    byte b9 = (byte) ((m9396B4 >> 1) & 7);
                                    if (str16.equals("video/x-vnd.on2.vp9")) {
                                        byte[] bArr5 = AbstractC5623f.f22470a;
                                        byte[] bArr6 = new byte[12];
                                        bArr6[0] = 1;
                                        bArr6[1] = 1;
                                        bArr6[2] = m9396B2;
                                        bArr6[b8] = 2;
                                        bArr6[4] = 1;
                                        bArr6[5] = m9396B3;
                                        bArr6[6] = b8;
                                        bArr6[c8] = 1;
                                        bArr6[8] = (byte) i48;
                                        bArr6[9] = 4;
                                        bArr6[10] = 1;
                                        bArr6[c6] = b9;
                                        list = AbstractC8318Q.m13924t(bArr6);
                                    }
                                    boolean z14 = (m9396B4 & 1) != 0;
                                    int m9396B5 = c5642y2.m9396B();
                                    int m9396B6 = c5642y2.m9396B();
                                    int m7774h = C4689h.m7774h(m9396B5);
                                    i47 = z14 ? 1 : 2;
                                    str5 = str16;
                                    c1426f2 = c1426f3;
                                    i44 = C4689h.m7775i(m9396B6);
                                    i17 = i8;
                                    i15 = i48;
                                    i46 = m7774h;
                                    str15 = str4;
                                } else if (m9420n5 == 1635135811) {
                                    int i81 = m9420n4 - 8;
                                    byte[] bArr7 = new byte[i81];
                                    c5642y2.m9418l(bArr7, 0, i81);
                                    list = AbstractC8318Q.m13924t(bArr7);
                                    c5642y2.m9408N(i54 + 8);
                                    byte[] bArr8 = c5642y2.f22535a;
                                    C1726K c1726k = new C1726K(bArr8.length, bArr8);
                                    c1726k.m3784q(c5642y2.f22536b * 8);
                                    c1726k.m3788u(1);
                                    int m3776i2 = c1726k.m3776i(3);
                                    c1726k.m3787t(6);
                                    boolean m3775h = c1726k.m3775h();
                                    boolean m3775h2 = c1726k.m3775h();
                                    int i82 = -1;
                                    if (m3776i2 == 2 && m3775h) {
                                        i21 = m3775h2 ? 12 : 10;
                                        i22 = m3775h2 ? 12 : 10;
                                    } else if (m3776i2 <= 2) {
                                        int i83 = m3775h ? 10 : 8;
                                        i22 = m3775h ? 10 : 8;
                                        i21 = i83;
                                    } else {
                                        i21 = -1;
                                        i22 = -1;
                                    }
                                    c1726k.m3787t(13);
                                    c1726k.m3786s();
                                    int m3776i3 = c1726k.m3776i(4);
                                    if (m3776i3 != 1) {
                                        AbstractC5622e.m9360g("BoxParsers", "Unsupported obu_type: " + m3776i3);
                                        c4689h2 = new C4689h(-1, -1, -1, i21, i22, null);
                                    } else if (c1726k.m3775h()) {
                                        AbstractC5622e.m9360g("BoxParsers", "Unsupported obu_extension_flag");
                                        c4689h2 = new C4689h(-1, -1, -1, i21, i22, null);
                                    } else {
                                        boolean m3775h3 = c1726k.m3775h();
                                        c1726k.m3786s();
                                        if (!m3775h3 || c1726k.m3776i(8) <= 127) {
                                            int m3776i4 = c1726k.m3776i(3);
                                            c1726k.m3786s();
                                            if (c1726k.m3775h()) {
                                                AbstractC5622e.m9360g("BoxParsers", "Unsupported reduced_still_picture_header");
                                                c4689h2 = new C4689h(-1, -1, -1, i21, i22, null);
                                            } else if (c1726k.m3775h()) {
                                                AbstractC5622e.m9360g("BoxParsers", "Unsupported timing_info_present_flag");
                                                c4689h2 = new C4689h(-1, -1, -1, i21, i22, null);
                                            } else if (c1726k.m3775h()) {
                                                AbstractC5622e.m9360g("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                c4689h2 = new C4689h(-1, -1, -1, i21, i22, null);
                                            } else {
                                                int m3776i5 = c1726k.m3776i(5);
                                                for (int i84 = 0; i84 <= m3776i5; i84++) {
                                                    c1726k.m3787t(12);
                                                    if (c1726k.m3776i(5) > 7) {
                                                        c1726k.m3786s();
                                                    }
                                                }
                                                int m3776i6 = c1726k.m3776i(4);
                                                int m3776i7 = c1726k.m3776i(4);
                                                c1726k.m3787t(m3776i6 + 1);
                                                c1726k.m3787t(m3776i7 + 1);
                                                if (c1726k.m3775h()) {
                                                    c1726k.m3787t(7);
                                                }
                                                c1726k.m3787t(7);
                                                boolean m3775h4 = c1726k.m3775h();
                                                if (m3775h4) {
                                                    c1726k.m3787t(2);
                                                }
                                                if (c1726k.m3775h()) {
                                                    i23 = 1;
                                                    m3776i = 2;
                                                } else {
                                                    i23 = 1;
                                                    m3776i = c1726k.m3776i(1);
                                                }
                                                if (m3776i > 0 && !c1726k.m3775h()) {
                                                    c1726k.m3787t(i23);
                                                }
                                                if (m3775h4) {
                                                    i24 = 3;
                                                    c1726k.m3787t(3);
                                                } else {
                                                    i24 = 3;
                                                }
                                                c1726k.m3787t(i24);
                                                boolean m3775h5 = c1726k.m3775h();
                                                if (m3776i4 == 2 && m3775h5) {
                                                    c1726k.m3786s();
                                                }
                                                boolean z15 = m3776i4 != 1 && c1726k.m3775h();
                                                if (c1726k.m3775h()) {
                                                    int m3776i8 = c1726k.m3776i(8);
                                                    int m3776i9 = c1726k.m3776i(8);
                                                    int m3776i10 = (!z15 && m3776i8 == 1 && m3776i9 == 13 && c1726k.m3776i(8) == 0) ? 1 : c1726k.m3776i(1);
                                                    i26 = C4689h.m7774h(m3776i8);
                                                    i25 = i22;
                                                    i82 = m3776i10 == 1 ? 1 : 2;
                                                    i27 = C4689h.m7775i(m3776i9);
                                                } else {
                                                    i25 = i22;
                                                    i26 = -1;
                                                    i27 = -1;
                                                }
                                                c4689h = new C4689h(i26, i82, i27, i21, i25, null);
                                                int i85 = c4689h.f18351e;
                                                str5 = "video/av01";
                                                c1426f2 = c1426f3;
                                                i15 = c4689h.f18352f;
                                                i46 = c4689h.f18347a;
                                                i17 = i8;
                                                i47 = c4689h.f18348b;
                                                i44 = c4689h.f18349c;
                                                i48 = i85;
                                                str15 = str4;
                                            }
                                        } else {
                                            AbstractC5622e.m9360g("BoxParsers", "Excessive obu_size");
                                            c4689h2 = new C4689h(-1, -1, -1, i21, i22, null);
                                        }
                                    }
                                    c4689h = c4689h2;
                                    int i852 = c4689h.f18351e;
                                    str5 = "video/av01";
                                    c1426f2 = c1426f3;
                                    i15 = c4689h.f18352f;
                                    i46 = c4689h.f18347a;
                                    i17 = i8;
                                    i47 = c4689h.f18348b;
                                    i44 = c4689h.f18349c;
                                    i48 = i852;
                                    str15 = str4;
                                } else if (m9420n5 == 1668050025) {
                                    if (byteBuffer == null) {
                                        byteBuffer = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                    }
                                    ByteBuffer byteBuffer2 = byteBuffer;
                                    byteBuffer2.position(21);
                                    byteBuffer2.putShort(c5642y2.m9431y());
                                    byteBuffer2.putShort(c5642y2.m9431y());
                                    byteBuffer = byteBuffer2;
                                } else {
                                    if (m9420n5 == 1835295606) {
                                        if (byteBuffer == null) {
                                            byteBuffer = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                        }
                                        ByteBuffer byteBuffer3 = byteBuffer;
                                        short m9431y = c5642y2.m9431y();
                                        short m9431y2 = c5642y2.m9431y();
                                        short m9431y3 = c5642y2.m9431y();
                                        short m9431y4 = c5642y2.m9431y();
                                        short m9431y5 = c5642y2.m9431y();
                                        c0064d02 = c0064d03;
                                        short m9431y6 = c5642y2.m9431y();
                                        i17 = i8;
                                        short m9431y7 = c5642y2.m9431y();
                                        i20 = i48;
                                        short m9431y8 = c5642y2.m9431y();
                                        long m9398D = c5642y2.m9398D();
                                        long m9398D2 = c5642y2.m9398D();
                                        c1426f2 = c1426f3;
                                        byteBuffer3.position(1);
                                        byteBuffer3.putShort(m9431y5);
                                        byteBuffer3.putShort(m9431y6);
                                        byteBuffer3.putShort(m9431y);
                                        byteBuffer3.putShort(m9431y2);
                                        byteBuffer3.putShort(m9431y3);
                                        byteBuffer3.putShort(m9431y4);
                                        byteBuffer3.putShort(m9431y7);
                                        byteBuffer3.putShort(m9431y8);
                                        byteBuffer3.putShort((short) (m9398D / 10000));
                                        byteBuffer3.putShort((short) (m9398D2 / 10000));
                                        byteBuffer = byteBuffer3;
                                    } else {
                                        c0064d02 = c0064d03;
                                        c1426f2 = c1426f3;
                                        i17 = i8;
                                        i20 = i48;
                                        if (m9420n5 == 1681012275) {
                                            AbstractC1730b.m3795e(null, str5 == null);
                                            str5 = str2;
                                        } else if (m9420n5 == 1702061171) {
                                            AbstractC1730b.m3795e(null, str5 == null);
                                            C0076j0 m11217c = m11217c(i54, c5642y2);
                                            byte[] bArr9 = (byte[]) m11217c.f268p;
                                            if (bArr9 != null) {
                                                list = AbstractC8318Q.m13924t(bArr9);
                                            }
                                            c0076j0 = m11217c;
                                            str5 = (String) m11217c.f267o;
                                        } else if (m9420n5 == 1651798644) {
                                            c5642y2.m9408N(i54 + 8);
                                            c5642y2.m9409O(4);
                                            c1199f = new C1199F(c5642y2.m9398D(), c5642y2.m9398D());
                                            str15 = str4;
                                            c0064d03 = c0064d02;
                                            i47 = i16;
                                            i48 = i20;
                                        } else if (m9420n5 == 1885434736) {
                                            c5642y2.m9408N(i54 + 8);
                                            f8 = c5642y2.m9400F() / c5642y2.m9400F();
                                            str15 = str4;
                                            c0064d03 = c0064d02;
                                            i47 = i16;
                                            i48 = i20;
                                            z9 = true;
                                        } else if (m9420n5 == 1937126244) {
                                            int i86 = i54 + 8;
                                            while (true) {
                                                if (i86 - i54 >= m9420n4) {
                                                    bArr = null;
                                                    break;
                                                }
                                                c5642y2.m9408N(i86);
                                                int m9420n8 = c5642y2.m9420n();
                                                if (c5642y2.m9420n() == 1886547818) {
                                                    bArr = Arrays.copyOfRange(c5642y2.f22535a, i86, m9420n8 + i86);
                                                    break;
                                                }
                                                i86 += m9420n8;
                                            }
                                            bArr4 = bArr;
                                        } else if (m9420n5 == 1936995172) {
                                            int m9396B7 = c5642y2.m9396B();
                                            c5642y2.m9409O(3);
                                            if (m9396B7 == 0) {
                                                int m9396B8 = c5642y2.m9396B();
                                                if (m9396B8 == 0) {
                                                    i45 = 0;
                                                } else if (m9396B8 == 1) {
                                                    i45 = 1;
                                                } else if (m9396B8 == 2) {
                                                    i45 = 2;
                                                } else if (m9396B8 == 3) {
                                                    i45 = 3;
                                                }
                                            }
                                        } else if (m9420n5 == 1634760259) {
                                            int i87 = m9420n4 - 12;
                                            byte[] bArr10 = new byte[i87];
                                            c5642y2.m9408N(i54 + 12);
                                            c5642y2.m9418l(bArr10, 0, i87);
                                            list = AbstractC8318Q.m13924t(bArr10);
                                            C5642y c5642y4 = new C5642y(bArr10);
                                            C1726K c1726k2 = new C1726K(i87, bArr10);
                                            int i88 = 8;
                                            c1726k2.m3784q(c5642y4.f22536b * 8);
                                            int i89 = 1;
                                            c1726k2.m3788u(1);
                                            int m3776i11 = c1726k2.m3776i(8);
                                            int i90 = 0;
                                            int i91 = -1;
                                            int i92 = -1;
                                            int i93 = -1;
                                            int i94 = -1;
                                            int i95 = -1;
                                            while (i90 < m3776i11) {
                                                c1726k2.m3788u(i89);
                                                int m3776i12 = c1726k2.m3776i(i88);
                                                int i96 = 0;
                                                while (i96 < m3776i12) {
                                                    c1726k2.m3787t(6);
                                                    boolean m3775h6 = c1726k2.m3775h();
                                                    c1726k2.m3786s();
                                                    c1726k2.m3788u(11);
                                                    c1726k2.m3787t(4);
                                                    i93 = c1726k2.m3776i(4) + 8;
                                                    c1726k2.m3788u(1);
                                                    if (m3775h6) {
                                                        int m3776i13 = c1726k2.m3776i(i88);
                                                        int m3776i14 = c1726k2.m3776i(i88);
                                                        c1726k2.m3788u(1);
                                                        boolean m3775h7 = c1726k2.m3775h();
                                                        int m7774h2 = C4689h.m7774h(m3776i13);
                                                        i95 = m3775h7 ? 1 : 2;
                                                        i94 = m7774h2;
                                                        i91 = C4689h.m7775i(m3776i14);
                                                    }
                                                    i96++;
                                                    i92 = i93;
                                                    i88 = 8;
                                                    c6 = 11;
                                                }
                                                i90++;
                                                i88 = 8;
                                                i89 = 1;
                                            }
                                            str5 = "video/apv";
                                            i44 = i91;
                                            i15 = i93;
                                            i46 = i94;
                                            i47 = i95;
                                            str15 = str4;
                                            c0064d03 = c0064d02;
                                            i48 = i92;
                                        } else {
                                            if (m9420n5 == 1668246642 && i46 == -1 && i44 == -1) {
                                                int m9420n9 = c5642y2.m9420n();
                                                if (m9420n9 == 1852009592 || m9420n9 == 1852009571) {
                                                    int m9402H3 = c5642y2.m9402H();
                                                    int m9402H4 = c5642y2.m9402H();
                                                    c5642y2.m9409O(2);
                                                    boolean z16 = m9420n4 == 19 && (c5642y2.m9396B() & 128) != 0;
                                                    i46 = C4689h.m7774h(m9402H3);
                                                    i47 = z16 ? 1 : 2;
                                                    i44 = C4689h.m7775i(m9402H4);
                                                    str15 = str4;
                                                    c0064d03 = c0064d02;
                                                    i48 = i20;
                                                } else {
                                                    AbstractC5622e.m9364k("BoxParsers", "Unsupported color type: " + AbstractC5724e.m9530c(m9420n9));
                                                }
                                            }
                                            str15 = str4;
                                            c0064d03 = c0064d02;
                                            i47 = i16;
                                            i48 = i20;
                                        }
                                    }
                                    str15 = str4;
                                    c0064d03 = c0064d02;
                                    i47 = i16;
                                    i48 = i20;
                                }
                                i43 = i55 + m9420n4;
                                str14 = str5;
                                i10 = i56;
                                i51 = i15;
                                i8 = i17;
                                str10 = str6;
                                c1426f3 = c1426f2;
                                b8 = 3;
                                c8 = 7;
                            }
                            int i97 = m9420n4 - 8;
                            byte[] bArr11 = new byte[i97];
                            c5642y2.m9418l(bArr11, 0, i97);
                            if (list != null) {
                                C8316O c8316o2 = AbstractC8318Q.f35904n;
                                C8315N c8315n2 = new C8315N(4);
                                c8315n2.m13908e(list);
                                c8315n2.m13904a(bArr11);
                                list = c8315n2.m13918i();
                            } else {
                                AbstractC1730b.m3795e("initializationData must already be set from hvcC or avcC atom", false);
                            }
                            c5642y2.m9408N(i19 + 8);
                            C0548t m1359e = C0548t.m1359e(c5642y2);
                            if (m1359e != null) {
                                str15 = m1359e.f1918m;
                                str5 = "video/dolby-vision";
                            } else {
                                str15 = str4;
                            }
                            c0064d03 = c0064d0;
                            i47 = i16;
                            i48 = i18;
                            i43 = i55 + m9420n4;
                            str14 = str5;
                            i10 = i56;
                            i51 = i15;
                            i8 = i17;
                            str10 = str6;
                            c1426f3 = c1426f2;
                            b8 = 3;
                            c8 = 7;
                        }
                        c1426f2 = c1426f3;
                        i17 = i8;
                        str15 = str4;
                        i47 = i16;
                    }
                    i43 = i55 + m9420n4;
                    str14 = str5;
                    i10 = i56;
                    i51 = i15;
                    i8 = i17;
                    str10 = str6;
                    c1426f3 = c1426f2;
                    b8 = 3;
                    c8 = 7;
                }
                i43 = i55 + m9420n4;
                str14 = str5;
                i10 = i56;
                i51 = i15;
                i8 = i17;
                str10 = str6;
                c1426f3 = c1426f2;
                b8 = 3;
                c8 = 7;
            }
            i12 = i10;
            C1426f c1426f4 = c1426f3;
            int i98 = i47;
            int i99 = i48;
            int i100 = i51;
            String str17 = str14;
            if (str17 == null) {
                c0776f02 = c0776f0;
                str9 = str;
                c1426f = c1426f4;
            } else {
                C4709r c4709r4 = new C4709r();
                c4709r4.f18468a = Integer.toString(i35);
                c4709r4.f18480m = AbstractC4668T.m7742q(str17);
                c4709r4.f18477j = str4;
                c4709r4.f18487t = m9402H;
                c4709r4.f18488u = m9402H2;
                c4709r4.f18489v = i50;
                c4709r4.f18490w = i49;
                c4709r4.f18493z = f8;
                c0776f02 = c0776f0;
                c4709r4.f18492y = c0776f02.f2737c;
                c4709r4.f18454A = bArr4;
                c4709r4.f18455B = i45;
                c4709r4.f18483p = list;
                c4709r4.f18482o = i52;
                c4709r4.f18457D = i53;
                c4709r4.f18484q = c4701n3;
                str9 = str;
                c4709r4.f18471d = str9;
                c4709r4.f18456C = new C4689h(i46, i98, i44, i99, i100, byteBuffer != null ? byteBuffer.array() : null);
                C1199F c1199f2 = c1199f;
                if (c1199f2 != null) {
                    c4709r4.f18475h = AbstractC6437i.m11021K(c1199f2.f4107a);
                    c4709r4.f18476i = AbstractC6437i.m11021K(c1199f2.f4108b);
                } else {
                    C0076j0 c0076j02 = c0076j0;
                    if (c0076j02 != null) {
                        c4709r4.f18475h = AbstractC6437i.m11021K(c0076j02.f265m);
                        c4709r4.f18476i = AbstractC6437i.m11021K(c0076j02.f266n);
                    }
                }
                C4711s c4711s = new C4711s(c4709r4);
                c1426f = c1426f4;
                c1426f.f4958e = c4711s;
            }
            c5642y2.m9408N(i14 + i12);
            c1426f3 = c1426f;
            c5642y3 = c5642y2;
            i31 = i13 + 1;
            m9420n = i9;
            i30 = 0;
        }
        return c1426f3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:317:0x00e9, code lost:
    
        if (r23 == 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x00eb, code lost:
    
        r23 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0951  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0622 A[ADDED_TO_REGION, LOOP:15: B:263:0x0622->B:266:0x062e, LOOP_START, PHI: r23
      0x0622: PHI (r23v9 int) = (r23v8 int), (r23v10 int) binds: [B:262:0x0620, B:266:0x062e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0613 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x06ea  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m11224j(C5722c c5722c, C1751w c1751w, long j8, C4701n c4701n, boolean z8, boolean z9, InterfaceC7618d interfaceC7618d) {
        long j9;
        long j10;
        long j11;
        long m9293f0;
        String str;
        long[] jArr;
        long[] jArr2;
        C4711s c4711s;
        InterfaceC7618d interfaceC7618d2;
        C6487q c6487q;
        C5722c m9528f;
        Pair create;
        InterfaceC6472b c5197k;
        boolean z10;
        int i8;
        int i9;
        int i10;
        int mo3882a;
        C5642y c5642y;
        int[] iArr;
        int i11;
        int[] iArr2;
        ArrayList arrayList;
        int i12;
        long j12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long[] jArr3;
        int[] iArr3;
        int[] iArr4;
        int i18;
        boolean z11;
        long[] jArr4;
        int[] iArr5;
        int i19;
        long j13;
        int i20;
        long[] jArr5;
        long[] jArr6;
        int[] iArr6;
        long j14;
        int i21;
        int[] iArr7;
        int i22;
        int i23;
        long j15;
        long[] jArr7;
        C4711s c4711s2;
        int i24;
        boolean z12;
        int i25;
        boolean z13;
        ArrayList arrayList2;
        C6490t c6490t;
        boolean z14;
        int[] iArr8;
        int i26;
        int[] iArr9;
        int i27;
        int i28;
        C5722c c5722c2 = c5722c;
        int i29 = 10;
        byte b8 = -1;
        ArrayList arrayList3 = new ArrayList();
        int i30 = 0;
        while (true) {
            ArrayList arrayList4 = c5722c2.f22679q;
            if (i30 >= arrayList4.size()) {
                return arrayList3;
            }
            C5722c c5722c3 = (C5722c) arrayList4.get(i30);
            if (c5722c3.f22682n != 1953653099) {
                arrayList2 = arrayList3;
                i11 = i30;
            } else {
                C5723d m9529g = c5722c2.m9529g(1836476516);
                m9529g.getClass();
                C5722c m9528f2 = c5722c3.m9528f(1835297121);
                m9528f2.getClass();
                C5723d m9529g2 = m9528f2.m9529g(1751411826);
                m9529g2.getClass();
                C5642y c5642y2 = m9529g2.f22680o;
                c5642y2.m9408N(16);
                int m9420n = c5642y2.m9420n();
                byte b9 = m9420n == 1936684398 ? (byte) 1 : m9420n == 1986618469 ? (byte) 2 : (m9420n == 1952807028 || m9420n == 1935832172 || m9420n == 1937072756 || m9420n == 1668047728 || m9420n == 1937072752) ? (byte) 3 : m9420n == 1835365473 ? (byte) 5 : (byte) -1;
                if (b9 == b8) {
                    interfaceC7618d2 = interfaceC7618d;
                    c6487q = null;
                } else {
                    C5723d m9529g3 = c5722c3.m9529g(1953196132);
                    m9529g3.getClass();
                    C5642y c5642y3 = m9529g3.f22680o;
                    c5642y3.m9408N(8);
                    int m11219e = m11219e(c5642y3.m9420n());
                    c5642y3.m9409O(m11219e != 0 ? 16 : 8);
                    int m9420n2 = c5642y3.m9420n();
                    c5642y3.m9409O(4);
                    int i31 = c5642y3.f22536b;
                    int i32 = m11219e == 0 ? 4 : 8;
                    int i33 = 0;
                    while (true) {
                        j9 = -9223372036854775807L;
                        if (i33 >= i32) {
                            c5642y3.m9409O(i32);
                            break;
                        }
                        if (c5642y3.f22535a[i31 + i33] != b8) {
                            j10 = m11219e == 0 ? c5642y3.m9398D() : c5642y3.m9401G();
                        } else {
                            i33++;
                        }
                    }
                    c5642y3.m9409O(i29);
                    int m9402H = c5642y3.m9402H();
                    c5642y3.m9409O(4);
                    int m9420n3 = c5642y3.m9420n();
                    int m9420n4 = c5642y3.m9420n();
                    c5642y3.m9409O(4);
                    int m9420n5 = c5642y3.m9420n();
                    int m9420n6 = c5642y3.m9420n();
                    int i34 = (m9420n3 == 0 && m9420n4 == 65536 && (m9420n5 == -65536 || m9420n5 == 65536) && m9420n6 == 0) ? 90 : (m9420n3 == 0 && m9420n4 == -65536 && (m9420n5 == 65536 || m9420n5 == -65536) && m9420n6 == 0) ? 270 : ((m9420n3 == -65536 || m9420n3 == 65536) && m9420n4 == 0 && m9420n5 == 0 && m9420n6 == -65536) ? 180 : 0;
                    c5642y3.m9409O(16);
                    short m9431y = c5642y3.m9431y();
                    c5642y3.m9409O(2);
                    short m9431y2 = c5642y3.m9431y();
                    C0776f0 c0776f0 = new C0776f0();
                    c0776f0.f2735a = m9420n2;
                    c0776f0.f2736b = m9402H;
                    c0776f0.f2737c = i34;
                    c0776f0.f2738d = m9431y;
                    c0776f0.f2739e = m9431y2;
                    long j16 = j8 == -9223372036854775807L ? j10 : j8;
                    long j17 = m11221g(m9529g.f22680o).f22687c;
                    if (j16 == -9223372036854775807L) {
                        j11 = j17;
                        m9293f0 = -9223372036854775807L;
                    } else {
                        String str2 = AbstractC5617G.f22445a;
                        j11 = j17;
                        m9293f0 = AbstractC5617G.m9293f0(j16, 1000000L, j11, RoundingMode.DOWN);
                    }
                    C5722c m9528f3 = m9528f2.m9528f(1835626086);
                    m9528f3.getClass();
                    C5722c m9528f4 = m9528f3.m9528f(1937007212);
                    m9528f4.getClass();
                    C5723d m9529g4 = m9528f2.m9529g(1835296868);
                    m9529g4.getClass();
                    C5642y c5642y4 = m9529g4.f22680o;
                    c5642y4.m9408N(8);
                    int m11219e2 = m11219e(c5642y4.m9420n());
                    c5642y4.m9409O(m11219e2 == 0 ? 8 : 16);
                    long m9398D = c5642y4.m9398D();
                    int i35 = c5642y4.f22536b;
                    int i36 = m11219e2 == 0 ? 4 : 8;
                    int i37 = 0;
                    while (true) {
                        if (i37 >= i36) {
                            c5642y4.m9409O(i36);
                            break;
                        }
                        if (c5642y4.f22535a[i35 + i37] != -1) {
                            long m9398D2 = m11219e2 == 0 ? c5642y4.m9398D() : c5642y4.m9401G();
                            if (m9398D2 != 0) {
                                String str3 = AbstractC5617G.f22445a;
                                j9 = AbstractC5617G.m9293f0(m9398D2, 1000000L, m9398D, RoundingMode.DOWN);
                            }
                        } else {
                            i37++;
                        }
                    }
                    long j18 = j9;
                    int m9402H2 = c5642y4.m9402H();
                    char[] cArr = {(char) (((m9402H2 >> 10) & 31) + 96), (char) (((m9402H2 >> 5) & 31) + 96), (char) ((m9402H2 & 31) + 96)};
                    for (int i38 = 0; i38 < 3; i38++) {
                        char c6 = cArr[i38];
                        if (c6 < 'a' || c6 > 'z') {
                            str = null;
                            break;
                        }
                    }
                    str = new String(cArr);
                    C5723d m9529g5 = m9528f4.m9529g(1937011556);
                    if (m9529g5 == null) {
                        throw C4670V.m7743a(null, "Malformed sample table (stbl) missing sample description (stsd)");
                    }
                    C1426f m11223i = m11223i(m9529g5.f22680o, c0776f0, str, c4701n, z9);
                    if (!z8 && (m9528f = c5722c3.m9528f(1701082227)) != null) {
                        C5723d m9529g6 = m9528f.m9529g(1701606260);
                        if (m9529g6 == null) {
                            create = null;
                        } else {
                            C5642y c5642y5 = m9529g6.f22680o;
                            c5642y5.m9408N(8);
                            int m11219e3 = m11219e(c5642y5.m9420n());
                            int m9400F = c5642y5.m9400F();
                            long[] jArr8 = new long[m9400F];
                            long[] jArr9 = new long[m9400F];
                            for (int i39 = 0; i39 < m9400F; i39++) {
                                jArr8[i39] = m11219e3 == 1 ? c5642y5.m9401G() : c5642y5.m9398D();
                                jArr9[i39] = m11219e3 == 1 ? c5642y5.m9428v() : c5642y5.m9420n();
                                if (c5642y5.m9431y() != 1) {
                                    throw new IllegalArgumentException("Unsupported media rate.");
                                }
                                c5642y5.m9409O(2);
                            }
                            create = Pair.create(jArr8, jArr9);
                        }
                        if (create != null) {
                            long[] jArr10 = (long[]) create.first;
                            jArr2 = (long[]) create.second;
                            jArr = jArr10;
                            c4711s = (C4711s) m11223i.f4958e;
                            if (c4711s != null) {
                                interfaceC7618d2 = interfaceC7618d;
                                c6487q = null;
                            } else {
                                int i40 = c0776f0.f2736b;
                                if (i40 != 0) {
                                    C5721b c5721b = new C5721b(i40);
                                    C4709r m7810a = c4711s.m7810a();
                                    C4667S c4667s = ((C4711s) m11223i.f4958e).f18562l;
                                    m7810a.f18478k = c4667s != null ? c4667s.m7724a(c5721b) : new C4667S(c5721b);
                                    c4711s = new C4711s(m7810a);
                                }
                                C6487q c6487q2 = new C6487q(c0776f0.f2735a, b9, m9398D, j11, m9293f0, j18, c4711s, m11223i.f4956c, (C6488r[]) m11223i.f4957d, m11223i.f4955b, jArr, jArr2);
                                interfaceC7618d2 = interfaceC7618d;
                                c6487q = c6487q2;
                            }
                        }
                    }
                    jArr = null;
                    jArr2 = null;
                    c4711s = (C4711s) m11223i.f4958e;
                    if (c4711s != null) {
                    }
                }
                C6487q c6487q3 = (C6487q) interfaceC7618d2.apply(c6487q);
                if (c6487q3 == null) {
                    arrayList2 = arrayList3;
                    i11 = i30;
                } else {
                    C5722c m9528f5 = c5722c3.m9528f(1835297121);
                    m9528f5.getClass();
                    C5722c m9528f6 = m9528f5.m9528f(1835626086);
                    m9528f6.getClass();
                    C5722c m9528f7 = m9528f6.m9528f(1937007212);
                    m9528f7.getClass();
                    C5723d m9529g7 = m9528f7.m9529g(1937011578);
                    C4711s c4711s3 = c6487q3.f26177g;
                    if (m9529g7 != null) {
                        c5197k = new C1836V0(m9529g7, c4711s3);
                    } else {
                        C5723d m9529g8 = m9528f7.m9529g(1937013298);
                        if (m9529g8 == null) {
                            throw C4670V.m7743a(null, "Track has no sample table size information");
                        }
                        c5197k = new C5197k(m9529g8);
                    }
                    int mo3883b = c5197k.mo3883b();
                    if (mo3883b == 0) {
                        arrayList2 = arrayList3;
                        i11 = i30;
                        c6490t = new C6490t(c6487q3, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                    } else {
                        if (c6487q3.f26172b == 2) {
                            long j19 = c6487q3.f26176f;
                            if (j19 > 0) {
                                C4709r m7810a2 = c4711s3.m7810a();
                                m7810a2.f18491x = mo3883b / (j19 / 1000000.0f);
                                c6487q3 = c6487q3.m11256a(new C4711s(m7810a2));
                            }
                        }
                        C5723d m9529g9 = m9528f7.m9529g(1937007471);
                        if (m9529g9 == null) {
                            m9529g9 = m9528f7.m9529g(1668232756);
                            m9529g9.getClass();
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        C5723d m9529g10 = m9528f7.m9529g(1937011555);
                        m9529g10.getClass();
                        C5723d m9529g11 = m9528f7.m9529g(1937011827);
                        m9529g11.getClass();
                        C5723d m9529g12 = m9528f7.m9529g(1937011571);
                        C5642y c5642y6 = m9529g12 != null ? m9529g12.f22680o : null;
                        C5723d m9529g13 = m9528f7.m9529g(1668576371);
                        C5642y c5642y7 = m9529g13 != null ? m9529g13.f22680o : null;
                        C6471a c6471a = new C6471a(m9529g10.f22680o, m9529g9.f22680o, z10);
                        C5642y c5642y8 = m9529g11.f22680o;
                        c5642y8.m9408N(12);
                        int m9400F2 = c5642y8.m9400F() - 1;
                        int m9400F3 = c5642y8.m9400F();
                        int m9400F4 = c5642y8.m9400F();
                        if (c5642y7 != null) {
                            c5642y7.m9408N(12);
                            i8 = c5642y7.m9400F();
                        } else {
                            i8 = 0;
                        }
                        if (c5642y6 != null) {
                            c5642y6.m9408N(12);
                            i9 = c5642y6.m9400F();
                            if (i9 > 0) {
                                i10 = c5642y6.m9400F() - 1;
                                mo3882a = c5197k.mo3882a();
                                c5642y = c5642y7;
                                C4711s c4711s4 = c6487q3.f26177g;
                                String str4 = c4711s4.f18564n;
                                if (mo3882a == -1 && (("audio/raw".equals(str4) || "audio/g711-mlaw".equals(str4) || "audio/g711-alaw".equals(str4)) && m9400F2 == 0 && i8 == 0 && i9 == 0)) {
                                    int i41 = c6471a.f26041a;
                                    long[] jArr11 = new long[i41];
                                    int[] iArr10 = new int[i41];
                                    while (c6471a.m11213a()) {
                                        int i42 = c6471a.f26042b;
                                        jArr11[i42] = c6471a.f26044d;
                                        iArr10[i42] = c6471a.f26043c;
                                    }
                                    long j20 = m9400F4;
                                    int i43 = 8192 / mo3882a;
                                    int i44 = 0;
                                    for (int i45 = 0; i45 < i41; i45++) {
                                        i44 += AbstractC5617G.m9292f(iArr10[i45], i43);
                                    }
                                    long[] jArr12 = new long[i44];
                                    int[] iArr11 = new int[i44];
                                    long[] jArr13 = new long[i44];
                                    iArr4 = new int[i44];
                                    int i46 = 0;
                                    int i47 = 0;
                                    int i48 = 0;
                                    int i49 = 0;
                                    int i50 = 0;
                                    while (i46 < i41) {
                                        int i51 = iArr10[i46];
                                        long j21 = jArr11[i46];
                                        int i52 = i50;
                                        int i53 = i46;
                                        int i54 = i49;
                                        int i55 = i52;
                                        int i56 = i41;
                                        int i57 = i51;
                                        while (i57 > 0) {
                                            int min = Math.min(i43, i57);
                                            jArr12[i55] = j21;
                                            int i58 = i57;
                                            int i59 = mo3882a * min;
                                            iArr11[i55] = i59;
                                            int i60 = i48 + i59;
                                            i54 = Math.max(i54, i59);
                                            jArr13[i55] = i47 * j20;
                                            iArr4[i55] = 1;
                                            j21 += iArr11[i55];
                                            i47 += min;
                                            i55++;
                                            i43 = i43;
                                            i57 = i58 - min;
                                            i48 = i60;
                                        }
                                        int i61 = i43;
                                        int i62 = i53 + 1;
                                        i50 = i55;
                                        i49 = i54;
                                        i46 = i62;
                                        i43 = i61;
                                        i41 = i56;
                                    }
                                    long j22 = j20 * i47;
                                    j14 = i48;
                                    i11 = i30;
                                    jArr6 = jArr12;
                                    arrayList = arrayList3;
                                    j13 = j22;
                                    iArr6 = iArr11;
                                    jArr5 = jArr13;
                                    i20 = i49;
                                } else {
                                    int i63 = i30;
                                    long[] jArr14 = new long[mo3883b];
                                    iArr = new int[mo3883b];
                                    long[] jArr15 = new long[mo3883b];
                                    i11 = i63;
                                    iArr2 = new int[mo3883b];
                                    arrayList = arrayList3;
                                    C5642y c5642y9 = c5642y6;
                                    int i64 = i8;
                                    i12 = i10;
                                    long j23 = 0;
                                    long j24 = 0;
                                    j12 = 0;
                                    int i65 = 0;
                                    i13 = 0;
                                    i14 = 0;
                                    i15 = 0;
                                    InterfaceC6472b interfaceC6472b = c5197k;
                                    i16 = m9400F4;
                                    int i66 = 0;
                                    while (true) {
                                        if (i13 < mo3883b) {
                                            i17 = i9;
                                            jArr3 = jArr14;
                                            iArr3 = iArr;
                                            iArr4 = iArr2;
                                            break;
                                        }
                                        boolean z15 = true;
                                        while (i14 == 0) {
                                            z15 = c6471a.m11213a();
                                            if (!z15) {
                                                break;
                                            }
                                            int i67 = i16;
                                            long j25 = c6471a.f26044d;
                                            i14 = c6471a.f26043c;
                                            j12 = j25;
                                            i9 = i9;
                                            i16 = i67;
                                            mo3883b = mo3883b;
                                        }
                                        i21 = mo3883b;
                                        int i68 = i16;
                                        i17 = i9;
                                        if (!z15) {
                                            AbstractC5622e.m9364k("BoxParsers", "Unexpected end of chunk data");
                                            jArr3 = Arrays.copyOf(jArr14, i13);
                                            iArr3 = Arrays.copyOf(iArr, i13);
                                            long[] copyOf = Arrays.copyOf(jArr15, i13);
                                            iArr4 = Arrays.copyOf(iArr2, i13);
                                            jArr15 = copyOf;
                                            mo3883b = i13;
                                            break;
                                        }
                                        if (c5642y != null) {
                                            int i69 = i15;
                                            while (i69 == 0 && i64 > 0) {
                                                i69 = c5642y.m9400F();
                                                i66 = c5642y.m9420n();
                                                i64--;
                                            }
                                            i15 = i69 - 1;
                                        }
                                        jArr14[i13] = j12;
                                        int mo3884c = interfaceC6472b.mo3884c();
                                        iArr[i13] = mo3884c;
                                        j23 += mo3884c;
                                        if (mo3884c > i65) {
                                            i65 = mo3884c;
                                        }
                                        jArr15[i13] = j24 + i66;
                                        iArr2[i13] = c5642y9 == null ? 1 : 0;
                                        if (i13 == i12) {
                                            iArr2[i13] = 1;
                                            i9 = i17 - 1;
                                            if (i9 > 0) {
                                                c5642y9.getClass();
                                                i12 = c5642y9.m9400F() - 1;
                                            }
                                            iArr7 = iArr2;
                                            i22 = i12;
                                        } else {
                                            iArr7 = iArr2;
                                            i22 = i12;
                                            i9 = i17;
                                        }
                                        j24 += i68;
                                        m9400F3--;
                                        if (m9400F3 != 0 || m9400F2 <= 0) {
                                            i23 = i68;
                                        } else {
                                            int m9400F5 = c5642y8.m9400F();
                                            i23 = c5642y8.m9420n();
                                            m9400F2--;
                                            m9400F3 = m9400F5;
                                        }
                                        int i70 = i23;
                                        j12 += iArr[i13];
                                        i14--;
                                        i13++;
                                        iArr2 = iArr7;
                                        i12 = i22;
                                        i16 = i70;
                                        mo3883b = i21;
                                    }
                                    i18 = i14;
                                    long j26 = j24 + i66;
                                    if (c5642y != null) {
                                        while (i64 > 0) {
                                            if (c5642y.m9400F() != 0) {
                                                z11 = false;
                                                break;
                                            }
                                            c5642y.m9420n();
                                            i64--;
                                        }
                                    }
                                    z11 = true;
                                    if (i17 != 0 && m9400F3 == 0 && i18 == 0 && m9400F2 == 0 && i15 == 0 && z11) {
                                        jArr4 = jArr3;
                                        iArr5 = iArr3;
                                        i19 = mo3883b;
                                    } else {
                                        StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                        jArr4 = jArr3;
                                        iArr5 = iArr3;
                                        i19 = mo3883b;
                                        AbstractC5147m.m8424C(sb, c6487q3.f26171a, ": remainingSynchronizationSamples ", i17, ", remainingSamplesAtTimestampDelta ");
                                        AbstractC5147m.m8424C(sb, m9400F3, ", remainingSamplesInChunk ", i18, ", remainingTimestampDeltaChanges ");
                                        sb.append(m9400F2);
                                        sb.append(", remainingSamplesAtTimestampOffset ");
                                        sb.append(i15);
                                        sb.append(z11 ? ", ctts invalid" : "");
                                        AbstractC5622e.m9364k("BoxParsers", sb.toString());
                                    }
                                    j13 = j26;
                                    i20 = i65;
                                    jArr5 = jArr15;
                                    jArr6 = jArr4;
                                    iArr6 = iArr5;
                                    mo3883b = i19;
                                    j14 = j23;
                                }
                                j15 = c6487q3.f26176f;
                                if (j15 > 0) {
                                    long m9293f02 = AbstractC5617G.m9293f0(j14 * 8, 1000000L, j15, RoundingMode.HALF_DOWN);
                                    if (m9293f02 > 0 && m9293f02 < 2147483647L) {
                                        C4709r m7810a3 = c4711s4.m7810a();
                                        m7810a3.f18475h = (int) m9293f02;
                                        c6487q3 = c6487q3.m11256a(new C4711s(m7810a3));
                                    }
                                }
                                C6487q c6487q4 = c6487q3;
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long m9293f03 = AbstractC5617G.m9293f0(j13, 1000000L, c6487q4.f26173c, roundingMode);
                                long j27 = c6487q4.f26173c;
                                jArr7 = c6487q4.f26179i;
                                if (jArr7 != null) {
                                    AbstractC5617G.m9291e0(jArr5, j27);
                                    c6490t = new C6490t(c6487q4, jArr6, iArr6, i20, jArr5, iArr4, m9293f03);
                                } else {
                                    int length = jArr7.length;
                                    C4711s c4711s5 = c6487q4.f26177g;
                                    int i71 = c6487q4.f26172b;
                                    long[] jArr16 = c6487q4.f26180j;
                                    if (length == 1 && i71 == 1 && jArr5.length >= 2) {
                                        jArr16.getClass();
                                        long j28 = jArr16[0];
                                        long m9293f04 = j28 + AbstractC5617G.m9293f0(jArr7[0], c6487q4.f26173c, c6487q4.f26174d, roundingMode);
                                        int length2 = jArr5.length - 1;
                                        int m9298i = AbstractC5617G.m9298i(4, 0, length2);
                                        int m9298i2 = AbstractC5617G.m9298i(jArr5.length - 4, 0, length2);
                                        long j29 = jArr5[0];
                                        if (j29 <= j28 && j28 < jArr5[m9298i] && jArr5[m9298i2] < m9293f04 && m9293f04 <= j13) {
                                            long j30 = j13 - m9293f04;
                                            long m9293f05 = AbstractC5617G.m9293f0(j28 - j29, c4711s5.f18541G, c6487q4.f26173c, roundingMode);
                                            c4711s2 = c4711s5;
                                            long m9293f06 = AbstractC5617G.m9293f0(j30, c4711s5.f18541G, c6487q4.f26173c, roundingMode);
                                            if (!(m9293f05 == 0 && m9293f06 == 0) && m9293f05 <= 2147483647L && m9293f06 <= 2147483647L) {
                                                c1751w.f6256a = (int) m9293f05;
                                                c1751w.f6257b = (int) m9293f06;
                                                AbstractC5617G.m9291e0(jArr5, j27);
                                                c6490t = new C6490t(c6487q4, jArr6, iArr6, i20, jArr5, iArr4, AbstractC5617G.m9293f0(jArr7[0], 1000000L, c6487q4.f26174d, roundingMode));
                                            } else {
                                                int i72 = 1;
                                                if (jArr7.length == 1) {
                                                    if (jArr7[0] == 0) {
                                                        jArr16.getClass();
                                                        long j31 = jArr16[0];
                                                        for (int i73 = 0; i73 < jArr5.length; i73++) {
                                                            jArr5[i73] = AbstractC5617G.m9293f0(jArr5[i73] - j31, 1000000L, c6487q4.f26173c, RoundingMode.DOWN);
                                                        }
                                                        c6490t = new C6490t(c6487q4, jArr6, iArr6, i20, jArr5, iArr4, AbstractC5617G.m9293f0(j13 - j31, 1000000L, c6487q4.f26173c, RoundingMode.DOWN));
                                                        arrayList2 = arrayList;
                                                    } else {
                                                        i72 = 1;
                                                    }
                                                }
                                                boolean z16 = i71 != i72;
                                                int[] iArr12 = new int[jArr7.length];
                                                int[] iArr13 = new int[jArr7.length];
                                                jArr16.getClass();
                                                int i74 = 0;
                                                int i75 = 0;
                                                i24 = 0;
                                                boolean z17 = false;
                                                while (i24 < jArr7.length) {
                                                    int i76 = i24;
                                                    boolean z18 = z17;
                                                    long j32 = jArr16[i76];
                                                    if (j32 != -1) {
                                                        iArr9 = iArr6;
                                                        i27 = i20;
                                                        long m9293f07 = AbstractC5617G.m9293f0(jArr7[i76], c6487q4.f26173c, c6487q4.f26174d, RoundingMode.DOWN);
                                                        i26 = i76;
                                                        int i77 = 1;
                                                        iArr12[i26] = AbstractC5617G.m9290e(jArr5, j32, true);
                                                        long j33 = j32 + m9293f07;
                                                        iArr13[i26] = AbstractC5617G.m9282a(jArr5, j33, z16);
                                                        int i78 = iArr12[i26];
                                                        while (true) {
                                                            i28 = iArr12[i26];
                                                            if (i28 < 0 || (iArr4[i28] & 1) != 0) {
                                                                break;
                                                            }
                                                            iArr12[i26] = i28 - i77;
                                                            i77 = 1;
                                                        }
                                                        if (i28 < 0) {
                                                            iArr12[i26] = i78;
                                                            while (true) {
                                                                int i79 = iArr12[i26];
                                                                if (i79 >= iArr13[i26] || (iArr4[i79] & 1) != 0) {
                                                                    break;
                                                                }
                                                                iArr12[i26] = i79 + 1;
                                                            }
                                                        }
                                                        if (i71 == 2 && iArr12[i26] != iArr13[i26]) {
                                                            while (true) {
                                                                int i80 = iArr13[i26];
                                                                if (i80 >= jArr5.length - 1) {
                                                                    break;
                                                                }
                                                                int i81 = i80 + 1;
                                                                if (jArr5[i81] > j33) {
                                                                    break;
                                                                }
                                                                iArr13[i26] = i81;
                                                            }
                                                        }
                                                        int i82 = iArr13[i26];
                                                        int i83 = iArr12[i26];
                                                        int i84 = (i82 - i83) + i74;
                                                        z17 = z18 | (i75 != i83);
                                                        i75 = i82;
                                                        i74 = i84;
                                                    } else {
                                                        i26 = i76;
                                                        iArr9 = iArr6;
                                                        i27 = i20;
                                                        z17 = z18;
                                                    }
                                                    i24 = i26 + 1;
                                                    i20 = i27;
                                                    iArr6 = iArr9;
                                                }
                                                int[] iArr14 = iArr6;
                                                int i85 = i20;
                                                z12 = z17 | (i74 == mo3883b);
                                                long[] jArr17 = !z12 ? new long[i74] : jArr6;
                                                int[] iArr15 = !z12 ? new int[i74] : iArr14;
                                                if (z12) {
                                                    i85 = 0;
                                                }
                                                int[] iArr16 = !z12 ? new int[i74] : iArr4;
                                                long[] jArr18 = new long[i74];
                                                int i86 = i85;
                                                long j34 = 0;
                                                i25 = 0;
                                                z13 = false;
                                                int i87 = 0;
                                                while (i25 < jArr7.length) {
                                                    long j35 = jArr16[i25];
                                                    int i88 = iArr12[i25];
                                                    int i89 = iArr13[i25];
                                                    long[] jArr19 = jArr18;
                                                    if (z12) {
                                                        int i90 = i89 - i88;
                                                        System.arraycopy(jArr6, i88, jArr17, i87, i90);
                                                        z14 = z12;
                                                        iArr8 = iArr14;
                                                        System.arraycopy(iArr8, i88, iArr15, i87, i90);
                                                        System.arraycopy(iArr4, i88, iArr16, i87, i90);
                                                    } else {
                                                        z14 = z12;
                                                        iArr8 = iArr14;
                                                    }
                                                    int i91 = i86;
                                                    while (i88 < i89) {
                                                        RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                        int[] iArr17 = iArr8;
                                                        long[] jArr20 = jArr17;
                                                        long m9293f08 = AbstractC5617G.m9293f0(j34, 1000000L, c6487q4.f26174d, roundingMode2);
                                                        long m9293f09 = AbstractC5617G.m9293f0(jArr5[i88] - j35, 1000000L, c6487q4.f26173c, roundingMode2);
                                                        if (m9293f09 < 0) {
                                                            z13 = true;
                                                        }
                                                        jArr19[i87] = m9293f08 + m9293f09;
                                                        if (z14 && iArr15[i87] > i91) {
                                                            i91 = iArr17[i88];
                                                        }
                                                        i87++;
                                                        i88++;
                                                        iArr8 = iArr17;
                                                        jArr17 = jArr20;
                                                    }
                                                    iArr14 = iArr8;
                                                    j34 += jArr7[i25];
                                                    i25++;
                                                    i86 = i91;
                                                    z12 = z14;
                                                    jArr17 = jArr17;
                                                    jArr18 = jArr19;
                                                }
                                                long[] jArr21 = jArr18;
                                                long[] jArr22 = jArr17;
                                                long m9293f010 = AbstractC5617G.m9293f0(j34, 1000000L, c6487q4.f26174d, RoundingMode.DOWN);
                                                if (z13) {
                                                    C4709r m7810a4 = c4711s2.m7810a();
                                                    m7810a4.f18486s = true;
                                                    c6487q4 = c6487q4.m11256a(new C4711s(m7810a4));
                                                }
                                                arrayList2 = arrayList;
                                                c6490t = new C6490t(c6487q4, jArr22, iArr15, i86, jArr21, iArr16, m9293f010);
                                            }
                                        }
                                    }
                                    c4711s2 = c4711s5;
                                    int i722 = 1;
                                    if (jArr7.length == 1) {
                                    }
                                    if (i71 != i722) {
                                    }
                                    int[] iArr122 = new int[jArr7.length];
                                    int[] iArr132 = new int[jArr7.length];
                                    jArr16.getClass();
                                    int i742 = 0;
                                    int i752 = 0;
                                    i24 = 0;
                                    boolean z172 = false;
                                    while (i24 < jArr7.length) {
                                    }
                                    int[] iArr142 = iArr6;
                                    int i852 = i20;
                                    z12 = z172 | (i742 == mo3883b);
                                    if (!z12) {
                                    }
                                    if (!z12) {
                                    }
                                    if (z12) {
                                    }
                                    if (!z12) {
                                    }
                                    long[] jArr182 = new long[i742];
                                    int i862 = i852;
                                    long j342 = 0;
                                    i25 = 0;
                                    z13 = false;
                                    int i872 = 0;
                                    while (i25 < jArr7.length) {
                                    }
                                    long[] jArr212 = jArr182;
                                    long[] jArr222 = jArr17;
                                    long m9293f0102 = AbstractC5617G.m9293f0(j342, 1000000L, c6487q4.f26174d, RoundingMode.DOWN);
                                    if (z13) {
                                    }
                                    arrayList2 = arrayList;
                                    c6490t = new C6490t(c6487q4, jArr222, iArr15, i862, jArr212, iArr16, m9293f0102);
                                }
                                arrayList2 = arrayList;
                            } else {
                                c5642y6 = null;
                            }
                        } else {
                            i9 = 0;
                        }
                        i10 = -1;
                        mo3882a = c5197k.mo3882a();
                        c5642y = c5642y7;
                        C4711s c4711s42 = c6487q3.f26177g;
                        String str42 = c4711s42.f18564n;
                        if (mo3882a == -1) {
                        }
                        int i632 = i30;
                        long[] jArr142 = new long[mo3883b];
                        iArr = new int[mo3883b];
                        long[] jArr152 = new long[mo3883b];
                        i11 = i632;
                        iArr2 = new int[mo3883b];
                        arrayList = arrayList3;
                        C5642y c5642y92 = c5642y6;
                        int i642 = i8;
                        i12 = i10;
                        long j232 = 0;
                        long j242 = 0;
                        j12 = 0;
                        int i652 = 0;
                        i13 = 0;
                        i14 = 0;
                        i15 = 0;
                        InterfaceC6472b interfaceC6472b2 = c5197k;
                        i16 = m9400F4;
                        int i662 = 0;
                        while (true) {
                            if (i13 < mo3883b) {
                            }
                            int i702 = i23;
                            j12 += iArr[i13];
                            i14--;
                            i13++;
                            iArr2 = iArr7;
                            i12 = i22;
                            i16 = i702;
                            mo3883b = i21;
                        }
                        i18 = i14;
                        long j262 = j242 + i662;
                        if (c5642y != null) {
                        }
                        z11 = true;
                        if (i17 != 0) {
                        }
                        StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                        jArr4 = jArr3;
                        iArr5 = iArr3;
                        i19 = mo3883b;
                        AbstractC5147m.m8424C(sb2, c6487q3.f26171a, ": remainingSynchronizationSamples ", i17, ", remainingSamplesAtTimestampDelta ");
                        AbstractC5147m.m8424C(sb2, m9400F3, ", remainingSamplesInChunk ", i18, ", remainingTimestampDeltaChanges ");
                        sb2.append(m9400F2);
                        sb2.append(", remainingSamplesAtTimestampOffset ");
                        sb2.append(i15);
                        sb2.append(z11 ? ", ctts invalid" : "");
                        AbstractC5622e.m9364k("BoxParsers", sb2.toString());
                        j13 = j262;
                        i20 = i652;
                        jArr5 = jArr152;
                        jArr6 = jArr4;
                        iArr6 = iArr5;
                        mo3883b = i19;
                        j14 = j232;
                        j15 = c6487q3.f26176f;
                        if (j15 > 0) {
                        }
                        C6487q c6487q42 = c6487q3;
                        RoundingMode roundingMode3 = RoundingMode.DOWN;
                        long m9293f032 = AbstractC5617G.m9293f0(j13, 1000000L, c6487q42.f26173c, roundingMode3);
                        long j272 = c6487q42.f26173c;
                        jArr7 = c6487q42.f26179i;
                        if (jArr7 != null) {
                        }
                        arrayList2 = arrayList;
                    }
                    arrayList2.add(c6490t);
                    i30 = i11 + 1;
                    arrayList3 = arrayList2;
                    i29 = 10;
                    b8 = -1;
                    c5722c2 = c5722c;
                }
            }
            i30 = i11 + 1;
            arrayList3 = arrayList2;
            i29 = 10;
            b8 = -1;
            c5722c2 = c5722c;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01bb, code lost:
    
        r3.m9408N(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a5, code lost:
    
        r3.m9408N(r9);
        r3.m9409O(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b7, code lost:
    
        r4 = new p191W2.C5232k(r0, r4, r3.m9430x(r11 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x023e, code lost:
    
        p199X1.AbstractC5622e.m9355b("MetadataUtil", "Skipped unknown metadata entry: " + p208Y1.AbstractC5724e.m9530c(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0251, code lost:
    
        r3.m9408N(r15);
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x007b, code lost:
    
        r0 = p191W2.AbstractC5231j.m8722a(p246c3.AbstractC6486p.m11249h(r3) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0084, code lost:
    
        if (r0 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0086, code lost:
    
        r4 = new p191W2.C5235n("TCON", r13, p301i6.AbstractC8318Q.m13924t(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0090, code lost:
    
        p199X1.AbstractC5622e.m9364k("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0095, code lost:
    
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x00aa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0271, code lost:
    
        r3.m9408N(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0274, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01c5, code lost:
    
        r0 = 16777215 & r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01cc, code lost:
    
        if (r0 != 6516084) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01ce, code lost:
    
        r4 = p246c3.AbstractC6486p.m11246e(r9, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01d6, code lost:
    
        if (r0 == 7233901) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01db, code lost:
    
        if (r0 != 7631467) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01e2, code lost:
    
        if (r0 == 6516589) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01e7, code lost:
    
        if (r0 != 7828084) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01ee, code lost:
    
        if (r0 != 6578553) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01f0, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01fa, code lost:
    
        if (r0 != 4280916) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01fc, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        r3.m9408N(r10);
        r10 = r10 + r14;
        r3.m9409O(r4);
        r1 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0206, code lost:
    
        if (r0 != 7630703) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0208, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0212, code lost:
    
        if (r0 != 6384738) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0214, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x021e, code lost:
    
        if (r0 != 7108978) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0220, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x022a, code lost:
    
        if (r0 != 6776174) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        r9 = r3.f22536b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x022c, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0234, code lost:
    
        if (r0 != 6779504) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0236, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0256, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x025e, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x027b, code lost:
    
        if (r1.isEmpty() == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        if (r9 >= r10) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x027f, code lost:
    
        r13 = new p172U1.C4667S(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        r15 = r3.m9420n() + r9;
        r9 = r3.m9420n();
        r4 = (r9 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (r4 == 169) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (r4 != 253) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
    
        if (r9 != 1735291493) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a1, code lost:
    
        if (r9 != 1684632427) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
    
        r4 = p246c3.AbstractC6486p.m11248g(r9, r3, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0096, code lost:
    
        r3.m9408N(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0266, code lost:
    
        if (r4 == null) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0268, code lost:
    
        r1.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x026b, code lost:
    
        r6 = false;
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b0, code lost:
    
        if (r9 != 1953655662) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
    
        r4 = p246c3.AbstractC6486p.m11248g(r9, r3, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
    
        if (r9 != 1953329263) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00be, code lost:
    
        r4 = p246c3.AbstractC6486p.m11250i(r9, "TBPM", r3, true, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c8, code lost:
    
        if (r9 != 1668311404) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ca, code lost:
    
        r4 = p246c3.AbstractC6486p.m11250i(r9, "TCMP", r3, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d4, code lost:
    
        if (r9 != 1668249202) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d6, code lost:
    
        r4 = p246c3.AbstractC6486p.m11247f(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00de, code lost:
    
        if (r9 != 1631670868) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e0, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ea, code lost:
    
        if (r9 != 1936682605) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ec, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f6, code lost:
    
        if (r9 != 1936679276) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f8, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0102, code lost:
    
        if (r9 != 1936679282) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0104, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010e, code lost:
    
        if (r9 != 1936679265) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0110, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011b, code lost:
    
        if (r9 != 1936679791) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011d, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0128, code lost:
    
        if (r9 != 1920233063) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x012a, code lost:
    
        r4 = p246c3.AbstractC6486p.m11250i(r9, "ITUNESADVISORY", r3, r6, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0135, code lost:
    
        if (r9 != 1885823344) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0137, code lost:
    
        r4 = p246c3.AbstractC6486p.m11250i(r9, "ITUNESGAPLESS", r3, r6, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0142, code lost:
    
        if (r9 != 1936683886) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0144, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x014f, code lost:
    
        if (r9 != 1953919848) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0151, code lost:
    
        r4 = p246c3.AbstractC6486p.m11253l(r9, r3, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015c, code lost:
    
        if (r9 != 757935405) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015e, code lost:
    
        r0 = r13;
        r4 = r0;
        r9 = -1;
        r11 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0162, code lost:
    
        r12 = r3.f22536b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0164, code lost:
    
        if (r12 >= r15) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0166, code lost:
    
        r14 = r3.m9420n();
        r13 = r3.m9420n();
        r3.m9409O(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0177, code lost:
    
        if (r13 != 1835360622) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0179, code lost:
    
        r0 = r3.m9430x(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0183, code lost:
    
        if (r13 != 1851878757) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0185, code lost:
    
        r4 = r3.m9430x(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x018f, code lost:
    
        if (r13 != 1684108385) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0191, code lost:
    
        r9 = r12;
        r11 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0193, code lost:
    
        r3.m9409O(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x019d, code lost:
    
        if (r0 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x019f, code lost:
    
        if (r4 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01a2, code lost:
    
        if (r9 != (-1)) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ba, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:199:0x033a  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4667S m11225k(C5723d c5723d) {
        C4667S c4667s;
        C4667S m7725b;
        C5725f c5725f;
        InterfaceC4666Q[] interfaceC4666QArr;
        C4667S c4667s2;
        int i8;
        C5642y c5642y = c5723d.f22680o;
        int i9 = 8;
        c5642y.m9408N(8);
        boolean z8 = false;
        C4667S c4667s3 = new C4667S(new InterfaceC4666Q[0]);
        while (c5642y.m9410a() >= i9) {
            int i10 = c5642y.f22536b;
            int m9420n = c5642y.m9420n();
            int m9420n2 = c5642y.m9420n();
            String str = null;
            if (m9420n2 == 1835365473) {
                c5642y.m9408N(i10);
                int i11 = i10 + m9420n;
                c5642y.m9409O(i9);
                m11215a(c5642y);
                while (true) {
                    int i12 = c5642y.f22536b;
                    if (i12 >= i11) {
                        break;
                    }
                    int m9420n3 = c5642y.m9420n();
                    if (c5642y.m9420n() == 1768715124) {
                        break;
                    }
                    c5642y.m9408N(i12 + m9420n3);
                    i9 = 8;
                    z8 = false;
                    str = null;
                }
                C4667S c4667s4 = null;
                c4667s3 = c4667s3.m7725b(c4667s4);
            } else {
                if (m9420n2 == 1936553057) {
                    c5642y.m9408N(i10);
                    int i13 = i10 + m9420n;
                    c5642y.m9409O(12);
                    while (true) {
                        int i14 = c5642y.f22536b;
                        if (i14 >= i13) {
                            break;
                        }
                        int m9420n4 = c5642y.m9420n();
                        if (c5642y.m9420n() != 1935766900) {
                            c5642y.m9408N(i14 + m9420n4);
                        } else if (m9420n4 < 16) {
                            c4667s2 = null;
                        } else {
                            c5642y.m9409O(4);
                            int i15 = 0;
                            int i16 = -1;
                            for (int i17 = 0; i17 < 2; i17++) {
                                int m9396B = c5642y.m9396B();
                                int m9396B2 = c5642y.m9396B();
                                if (m9396B == 0) {
                                    i16 = m9396B2;
                                } else if (m9396B == 1) {
                                    i15 = m9396B2;
                                }
                            }
                            if (i16 == 12) {
                                i8 = 240;
                            } else if (i16 == 13) {
                                i8 = 120;
                            } else if (i16 != 21) {
                                i8 = -2147483647;
                            } else {
                                if (c5642y.m9410a() >= 8 && c5642y.f22536b + 8 <= i13) {
                                    int m9420n5 = c5642y.m9420n();
                                    int m9420n6 = c5642y.m9420n();
                                    if (m9420n5 >= 12 && m9420n6 == 1936877170) {
                                        i8 = c5642y.m9397C();
                                        if (i8 != -2147483647) {
                                            c4667s2 = new C4667S(new C5647d(i15, i8));
                                        }
                                    }
                                }
                                i8 = -2147483647;
                                if (i8 != -2147483647) {
                                }
                            }
                            if (i8 != -2147483647) {
                            }
                        }
                    }
                    c4667s2 = null;
                    m7725b = c4667s3.m7725b(c4667s2);
                } else if (m9420n2 == -1451722374) {
                    short m9431y = c5642y.m9431y();
                    c5642y.m9409O(2);
                    String m9432z = c5642y.m9432z(m9431y, StandardCharsets.UTF_8);
                    int max = Math.max(m9432z.lastIndexOf(43), m9432z.lastIndexOf(45));
                    try {
                        c5725f = new C5725f(Float.parseFloat(m9432z.substring(0, max)), Float.parseFloat(m9432z.substring(max, m9432z.length() - 1)));
                        interfaceC4666QArr = new InterfaceC4666Q[1];
                    } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                    }
                    try {
                        interfaceC4666QArr[0] = c5725f;
                        c4667s = new C4667S(interfaceC4666QArr);
                    } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                        c4667s = null;
                        m7725b = c4667s3.m7725b(c4667s);
                        c4667s3 = m7725b;
                        c5642y.m9408N(i10 + m9420n);
                        i9 = 8;
                        z8 = false;
                    }
                    m7725b = c4667s3.m7725b(c4667s);
                }
                c4667s3 = m7725b;
            }
            c5642y.m9408N(i10 + m9420n);
            i9 = 8;
            z8 = false;
        }
        return c4667s3;
    }
}
