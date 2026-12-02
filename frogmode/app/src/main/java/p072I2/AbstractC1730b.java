package p072I2;

import android.util.Base64;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p055G2.C1228m;
import p095L.C2770w;
import p129P.AbstractC3489c;
import p172U1.C4667S;
import p172U1.C4670V;
import p173U2.C4727a;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p217Z2.C5789a;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: I2.b */
/* loaded from: classes3.dex */
public abstract class AbstractC1730b {

    /* renamed from: a */
    public static final int[] f6147a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: b */
    public static final int[] f6148b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: c */
    public static final int[] f6149c = {1, 2, 3, 6};

    /* renamed from: d */
    public static final int[] f6150d = {48000, 44100, 32000};

    /* renamed from: e */
    public static final int[] f6151e = {24000, 22050, 16000};

    /* renamed from: f */
    public static final int[] f6152f = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: g */
    public static final int[] f6153g = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, 576, 640};

    /* renamed from: h */
    public static final int[] f6154h = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: i */
    public static final int[] f6155i = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* renamed from: j */
    public static final int[] f6156j = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: k */
    public static final int[] f6157k = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: l */
    public static final int[] f6158l = {64, 112, 128, 192, 224, 256, 384, 448, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: m */
    public static final int[] f6159m = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* renamed from: n */
    public static final int[] f6160n = {5, 8, 10, 12};

    /* renamed from: o */
    public static final int[] f6161o = {6, 9, 12, 15};

    /* renamed from: p */
    public static final int[] f6162p = {2, 4, 6, 8};

    /* renamed from: q */
    public static final int[] f6163q = {9, 11, 13, 16};

    /* renamed from: r */
    public static final int[] f6164r = {5, 8, 10, 12};

    /* renamed from: s */
    public static final String[] f6165s = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: t */
    public static final int[] f6166t = {44100, 48000, 32000};

    /* renamed from: u */
    public static final int[] f6167u = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: v */
    public static final int[] f6168v = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: w */
    public static final int[] f6169w = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: x */
    public static final int[] f6170x = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: y */
    public static final int[] f6171y = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* renamed from: A */
    public static boolean m3790A(int i8, C5642y c5642y, boolean z8) {
        if (c5642y.m9410a() < 7) {
            if (z8) {
                return false;
            }
            throw C4670V.m7743a(null, "too short header: " + c5642y.m9410a());
        }
        if (c5642y.m9396B() != i8) {
            if (z8) {
                return false;
            }
            throw C4670V.m7743a(null, "expected header type " + Integer.toHexString(i8));
        }
        if (c5642y.m9396B() == 118 && c5642y.m9396B() == 111 && c5642y.m9396B() == 114 && c5642y.m9396B() == 98 && c5642y.m9396B() == 105 && c5642y.m9396B() == 115) {
            return true;
        }
        if (z8) {
            return false;
        }
        throw C4670V.m7743a(null, "expected characters 'vorbis'");
    }

    /* renamed from: a */
    public static byte[] m3791a(int i8, int i9) {
        int i10 = -1;
        for (int i11 = 0; i11 < 13; i11++) {
            if (i8 == f6147a[i11]) {
                i10 = i11;
            }
        }
        int i12 = -1;
        for (int i13 = 0; i13 < 16; i13++) {
            if (i9 == f6148b[i13]) {
                i12 = i13;
            }
        }
        if (i8 == -1 || i12 == -1) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, i9, "Invalid sample rate or number of channels: ", ", "));
        }
        return m3792b(2, i10, i12);
    }

    /* renamed from: b */
    public static byte[] m3792b(int i8, int i9, int i10) {
        return new byte[]{(byte) (((i8 << 3) & 248) | ((i9 >> 1) & 7)), (byte) (((i9 << 7) & 128) | ((i10 << 3) & 120))};
    }

    /* renamed from: c */
    public static ArrayList m3793c(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(((((bArr[11] & 255) << 8) | (bArr[10] & 255)) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        if (r4 == r20.f6247f) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0096, code lost:
    
        if ((r19.m9396B() * 1000) == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a5, code lost:
    
        if (r5 == r1) goto L52;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m3794d(C5642y c5642y, C1749u c1749u, int i8, C1747s c1747s) {
        int i9 = c5642y.f22536b;
        long m9398D = c5642y.m9398D();
        long j8 = m9398D >>> 16;
        if (j8 == i8) {
            boolean z8 = (j8 & 1) == 1;
            int i10 = (int) ((m9398D >> 12) & 15);
            int i11 = (int) ((m9398D >> 8) & 15);
            int i12 = (int) ((m9398D >> 4) & 15);
            int i13 = (int) ((m9398D >> 1) & 7);
            boolean z9 = (m9398D & 1) == 1;
            if (i12 > 7 ? !(i12 > 10 || c1749u.f6248g != 2) : i12 == c1749u.f6248g - 1) {
                if ((i13 == 0 || i13 == c1749u.f6250i) && !z9) {
                    try {
                        long m9403I = c5642y.m9403I();
                        if (!z8) {
                            m9403I *= c1749u.f6243b;
                        }
                        c1747s.f6238a = m9403I;
                        int m3813w = m3813w(i10, c5642y);
                        if (m3813w != -1 && m3813w <= c1749u.f6243b) {
                            if (i11 != 0) {
                                if (i11 > 11) {
                                    int i14 = c1749u.f6246e;
                                    if (i11 != 12) {
                                        if (i11 <= 14) {
                                            int m9402H = c5642y.m9402H();
                                            if (i11 == 14) {
                                                m9402H *= 10;
                                            }
                                        }
                                    }
                                }
                            }
                            int m9396B = c5642y.m9396B();
                            int i15 = c5642y.f22536b;
                            byte[] bArr = c5642y.f22535a;
                            int i16 = i15 - 1;
                            String str = AbstractC5617G.f22445a;
                            int i17 = 0;
                            for (int i18 = i9; i18 < i16; i18++) {
                                i17 = AbstractC5617G.f22457m[i17 ^ (bArr[i18] & 255)];
                            }
                            if (m9396B == i17) {
                                return true;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    public static void m3795e(String str, boolean z8) {
        if (!z8) {
            throw C4670V.m7743a(null, str);
        }
    }

    /* renamed from: f */
    public static void m3796f(long j8, C5642y c5642y, InterfaceC1724I[] interfaceC1724IArr) {
        int i8;
        while (true) {
            if (c5642y.m9410a() <= 1) {
                return;
            }
            int i9 = 0;
            while (true) {
                if (c5642y.m9410a() == 0) {
                    i8 = -1;
                    break;
                }
                int m9396B = c5642y.m9396B();
                i9 += m9396B;
                if (m9396B != 255) {
                    i8 = i9;
                    break;
                }
            }
            int i10 = 0;
            while (true) {
                if (c5642y.m9410a() == 0) {
                    i10 = -1;
                    break;
                }
                int m9396B2 = c5642y.m9396B();
                i10 += m9396B2;
                if (m9396B2 != 255) {
                    break;
                }
            }
            int i11 = c5642y.f22536b + i10;
            if (i10 == -1 || i10 > c5642y.m9410a()) {
                AbstractC5622e.m9364k("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i11 = c5642y.f22537c;
            } else if (i8 == 4 && i10 >= 8) {
                int m9396B3 = c5642y.m9396B();
                int m9402H = c5642y.m9402H();
                int m9420n = m9402H == 49 ? c5642y.m9420n() : 0;
                int m9396B4 = c5642y.m9396B();
                if (m9402H == 47) {
                    c5642y.m9409O(1);
                }
                boolean z8 = m9396B3 == 181 && (m9402H == 49 || m9402H == 47) && m9396B4 == 3;
                if (m9402H == 49) {
                    z8 &= m9420n == 1195456820;
                }
                if (z8) {
                    m3797g(j8, c5642y, interfaceC1724IArr);
                }
            }
            c5642y.m9408N(i11);
        }
    }

    /* renamed from: g */
    public static void m3797g(long j8, C5642y c5642y, InterfaceC1724I[] interfaceC1724IArr) {
        int m9396B = c5642y.m9396B();
        if ((m9396B & 64) != 0) {
            c5642y.m9409O(1);
            int i8 = (m9396B & 31) * 3;
            int i9 = c5642y.f22536b;
            for (InterfaceC1724I interfaceC1724I : interfaceC1724IArr) {
                c5642y.m9408N(i9);
                interfaceC1724I.mo296d(i8, c5642y);
                AbstractC3489c.m6426F(j8 != -9223372036854775807L);
                interfaceC1724I.mo294b(j8, 1, i8, 0, null);
            }
        }
    }

    /* renamed from: h */
    public static int m3798h(int i8, int i9) {
        int i10 = i9 / 2;
        if (i8 < 0 || i8 >= 3 || i9 < 0 || i10 >= 19) {
            return -1;
        }
        int i11 = f6150d[i8];
        if (i11 == 44100) {
            return ((i9 % 2) + f6154h[i10]) * 2;
        }
        int i12 = f6153g[i10];
        return i11 == 32000 ? i12 * 6 : i12 * 4;
    }

    /* renamed from: i */
    public static void m3799i(int i8, C5642y c5642y) {
        c5642y.m9405K(7);
        byte[] bArr = c5642y.f22535a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i8 >> 16) & 255);
        bArr[5] = (byte) ((i8 >> 8) & 255);
        bArr[6] = (byte) (i8 & 255);
    }

    /* renamed from: j */
    public static int m3800j(int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        if (!((i8 & (-2097152)) == -2097152) || (i9 = (i8 >>> 19) & 3) == 1 || (i10 = (i8 >>> 17) & 3) == 0 || (i11 = (i8 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i8 >>> 10) & 3) == 3) {
            return -1;
        }
        int i13 = f6166t[i12];
        if (i9 == 2) {
            i13 /= 2;
        } else if (i9 == 0) {
            i13 /= 4;
        }
        int i14 = (i8 >>> 9) & 1;
        if (i10 == 3) {
            return ((((i9 == 3 ? f6167u[i11 - 1] : f6168v[i11 - 1]) * 12) / i13) + i14) * 4;
        }
        int i15 = i9 == 3 ? i10 == 2 ? f6169w[i11 - 1] : f6170x[i11 - 1] : f6171y[i11 - 1];
        if (i9 == 3) {
            return ((i15 * 144) / i13) + i14;
        }
        return (((i10 == 1 ? 72 : 144) * i15) / i13) + i14;
    }

    /* renamed from: k */
    public static int m3801k(int i8) {
        if (i8 == 20) {
            return 63750;
        }
        if (i8 == 30) {
            return 2250000;
        }
        switch (i8) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return 7000;
            default:
                switch (i8) {
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        return 3062500;
                    case AbstractC12295c.f51960e /* 15 */:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    /* renamed from: l */
    public static C1726K m3802l(byte[] bArr) {
        byte b8 = bArr[0];
        if (b8 == Byte.MAX_VALUE || b8 == 100 || b8 == 64 || b8 == 113) {
            return new C1726K(bArr.length, bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        byte b9 = copyOf[0];
        if (b9 == -2 || b9 == -1 || b9 == 37 || b9 == -14 || b9 == -24) {
            for (int i8 = 0; i8 < copyOf.length - 1; i8 += 2) {
                byte b10 = copyOf[i8];
                int i9 = i8 + 1;
                copyOf[i8] = copyOf[i9];
                copyOf[i9] = b10;
            }
        }
        C1726K c1726k = new C1726K(copyOf.length, copyOf);
        if (copyOf[0] == 31) {
            C1726K c1726k2 = new C1726K(copyOf.length, copyOf);
            while (c1726k2.m3769b() >= 16) {
                c1726k2.m3787t(2);
                int m3776i = c1726k2.m3776i(14) & 16383;
                int min = Math.min(8 - c1726k.f6138d, 14);
                int i10 = c1726k.f6138d;
                int i11 = (8 - i10) - min;
                byte[] bArr2 = c1726k.f6136b;
                int i12 = c1726k.f6137c;
                byte b11 = (byte) (((65280 >> i10) | ((1 << i11) - 1)) & bArr2[i12]);
                bArr2[i12] = b11;
                int i13 = 14 - min;
                bArr2[i12] = (byte) (b11 | ((m3776i >>> i13) << i11));
                int i14 = i12 + 1;
                while (i13 > 8) {
                    c1726k.f6136b[i14] = (byte) (m3776i >>> (i13 - 8));
                    i13 -= 8;
                    i14++;
                }
                int i15 = 8 - i13;
                byte[] bArr3 = c1726k.f6136b;
                byte b12 = (byte) (bArr3[i14] & ((1 << i15) - 1));
                bArr3[i14] = b12;
                bArr3[i14] = (byte) (((m3776i & ((1 << i13) - 1)) << i15) | b12);
                c1726k.m3787t(14);
                c1726k.m3768a();
            }
        }
        c1726k.m3782o(copyOf.length, copyOf);
        return c1726k;
    }

    /* renamed from: m */
    public static long m3803m(byte b8, byte b9) {
        int i8;
        int i9 = b8 & 255;
        int i10 = b8 & 3;
        if (i10 != 0) {
            i8 = 2;
            if (i10 != 1 && i10 != 2) {
                i8 = b9 & 63;
            }
        } else {
            i8 = 1;
        }
        int i11 = i9 >> 3;
        return i8 * (i11 >= 16 ? 2500 << r6 : i11 >= 12 ? 10000 << (i11 & 1) : (i11 & 3) == 3 ? 60000 : 10000 << r6);
    }

    /* renamed from: n */
    public static int m3804n(C1726K c1726k) {
        int m3776i = c1726k.m3776i(4);
        if (m3776i == 15) {
            if (c1726k.m3769b() >= 24) {
                return c1726k.m3776i(24);
            }
            throw C4670V.m7743a(null, "AAC header insufficient data");
        }
        if (m3776i < 13) {
            return f6147a[m3776i];
        }
        throw C4670V.m7743a(null, "AAC header wrong Sampling Frequency Index");
    }

    /* renamed from: o */
    public static int m3805o(int i8) {
        int i9 = 0;
        while (i8 > 0) {
            i9++;
            i8 >>>= 1;
        }
        return i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ad  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1731c m3806p(C1726K c1726k) {
        int i8;
        int m3798h;
        int i9;
        int i10;
        int i11;
        String str;
        int i12;
        int m3776i;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int m3774g = c1726k.m3774g();
        c1726k.m3787t(40);
        boolean z8 = c1726k.m3776i(5) > 10;
        c1726k.m3784q(m3774g);
        int[] iArr = f6152f;
        int[] iArr2 = f6150d;
        if (z8) {
            c1726k.m3787t(16);
            int m3776i2 = c1726k.m3776i(2);
            if (m3776i2 == 0) {
                r9 = 0;
            } else if (m3776i2 == 1) {
                r9 = 1;
            } else if (m3776i2 == 2) {
                r9 = 2;
            }
            c1726k.m3787t(3);
            m3798h = (c1726k.m3776i(11) + 1) * 2;
            int m3776i3 = c1726k.m3776i(2);
            if (m3776i3 == 3) {
                i12 = f6151e[c1726k.m3776i(2)];
                i13 = 6;
                m3776i = 3;
            } else {
                m3776i = c1726k.m3776i(2);
                int i18 = f6149c[m3776i];
                i12 = iArr2[m3776i3];
                i13 = i18;
            }
            i11 = i13 * 256;
            int i19 = (m3798h * i12) / (i13 * 32);
            int m3776i4 = c1726k.m3776i(3);
            boolean m3775h = c1726k.m3775h();
            i10 = iArr[m3776i4] + (m3775h ? 1 : 0);
            c1726k.m3787t(10);
            if (c1726k.m3775h()) {
                c1726k.m3787t(8);
            }
            if (m3776i4 == 0) {
                c1726k.m3787t(5);
                if (c1726k.m3775h()) {
                    c1726k.m3787t(8);
                }
            }
            if (r9 == 1 && c1726k.m3775h()) {
                c1726k.m3787t(16);
            }
            if (c1726k.m3775h()) {
                if (m3776i4 > 2) {
                    c1726k.m3787t(2);
                }
                if ((m3776i4 & 1) == 0 || m3776i4 <= 2) {
                    i15 = 6;
                } else {
                    i15 = 6;
                    c1726k.m3787t(6);
                }
                if ((m3776i4 & 4) != 0) {
                    c1726k.m3787t(i15);
                }
                if (m3775h && c1726k.m3775h()) {
                    c1726k.m3787t(5);
                }
                if (r9 == 0) {
                    if (c1726k.m3775h()) {
                        i16 = 6;
                        c1726k.m3787t(6);
                    } else {
                        i16 = 6;
                    }
                    if (m3776i4 == 0 && c1726k.m3775h()) {
                        c1726k.m3787t(i16);
                    }
                    if (c1726k.m3775h()) {
                        c1726k.m3787t(i16);
                    }
                    int m3776i5 = c1726k.m3776i(2);
                    if (m3776i5 == 1) {
                        c1726k.m3787t(5);
                    } else if (m3776i5 == 2) {
                        c1726k.m3787t(12);
                    } else if (m3776i5 == 3) {
                        int m3776i6 = c1726k.m3776i(5);
                        if (c1726k.m3775h()) {
                            c1726k.m3787t(5);
                            if (c1726k.m3775h()) {
                                c1726k.m3787t(4);
                            }
                            if (c1726k.m3775h()) {
                                c1726k.m3787t(4);
                            }
                            if (c1726k.m3775h()) {
                                c1726k.m3787t(4);
                            }
                            if (c1726k.m3775h()) {
                                c1726k.m3787t(4);
                            }
                            if (c1726k.m3775h()) {
                                c1726k.m3787t(4);
                            }
                            if (c1726k.m3775h()) {
                                c1726k.m3787t(4);
                            }
                            if (c1726k.m3775h()) {
                                c1726k.m3787t(4);
                            }
                            if (c1726k.m3775h()) {
                                if (c1726k.m3775h()) {
                                    c1726k.m3787t(4);
                                }
                                if (c1726k.m3775h()) {
                                    c1726k.m3787t(4);
                                }
                            }
                        }
                        if (c1726k.m3775h()) {
                            c1726k.m3787t(5);
                            if (c1726k.m3775h()) {
                                c1726k.m3787t(7);
                                if (c1726k.m3775h()) {
                                    c1726k.m3787t(8);
                                }
                            }
                        }
                        i17 = 2;
                        c1726k.m3787t((m3776i6 + 2) * 8);
                        c1726k.m3770c();
                        if (m3776i4 < i17) {
                            if (c1726k.m3775h()) {
                                c1726k.m3787t(14);
                            }
                            if (m3776i4 == 0 && c1726k.m3775h()) {
                                c1726k.m3787t(14);
                            }
                        }
                        if (c1726k.m3775h()) {
                            if (m3776i == 0) {
                                c1726k.m3787t(5);
                            } else {
                                for (int i20 = 0; i20 < i13; i20++) {
                                    if (c1726k.m3775h()) {
                                        c1726k.m3787t(5);
                                    }
                                }
                            }
                        }
                    }
                    i17 = 2;
                    if (m3776i4 < i17) {
                    }
                    if (c1726k.m3775h()) {
                    }
                }
            }
            if (c1726k.m3775h()) {
                c1726k.m3787t(5);
                if (m3776i4 == 2) {
                    c1726k.m3787t(4);
                }
                if (m3776i4 >= 6) {
                    c1726k.m3787t(2);
                }
                if (c1726k.m3775h()) {
                    c1726k.m3787t(8);
                }
                if (m3776i4 == 0 && c1726k.m3775h()) {
                    c1726k.m3787t(8);
                }
                if (m3776i3 < 3) {
                    c1726k.m3786s();
                }
            }
            if (r9 == 0 && m3776i != 3) {
                c1726k.m3786s();
            }
            if (r9 == 2 && (m3776i == 3 || c1726k.m3775h())) {
                i14 = 6;
                c1726k.m3787t(6);
            } else {
                i14 = 6;
            }
            str = (c1726k.m3775h() && c1726k.m3776i(i14) == 1 && c1726k.m3776i(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i8 = i19;
        } else {
            c1726k.m3787t(32);
            int m3776i7 = c1726k.m3776i(2);
            String str2 = m3776i7 == 3 ? null : "audio/ac3";
            int m3776i8 = c1726k.m3776i(6);
            i8 = f6153g[m3776i8 / 2] * 1000;
            m3798h = m3798h(m3776i7, m3776i8);
            c1726k.m3787t(8);
            int m3776i9 = c1726k.m3776i(3);
            if ((m3776i9 & 1) == 0 || m3776i9 == 1) {
                i9 = 2;
            } else {
                i9 = 2;
                c1726k.m3787t(2);
            }
            if ((m3776i9 & 4) != 0) {
                c1726k.m3787t(i9);
            }
            if (m3776i9 == i9) {
                c1726k.m3787t(i9);
            }
            r9 = m3776i7 < 3 ? iArr2[m3776i7] : -1;
            i10 = iArr[m3776i9] + (c1726k.m3775h() ? 1 : 0);
            i11 = 1536;
            str = str2;
            i12 = r9;
        }
        C1731c c1731c = new C1731c();
        c1731c.f6177f = str;
        c1731c.f6173b = i10;
        c1731c.f6172a = i12;
        c1731c.f6174c = m3798h;
        c1731c.f6175d = i11;
        c1731c.f6176e = i8;
        return c1731c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0085, code lost:
    
        if (r9 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008c, code lost:
    
        if (r9 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0091, code lost:
    
        if (r9 != 8) goto L47;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1228m m3807q(C1726K c1726k) {
        int i8;
        int i9;
        int m3776i = c1726k.m3776i(16);
        int m3776i2 = c1726k.m3776i(16);
        if (m3776i2 == 65535) {
            m3776i2 = c1726k.m3776i(24);
            i8 = 7;
        } else {
            i8 = 4;
        }
        int i10 = m3776i2 + i8;
        if (m3776i == 44097) {
            i10 += 2;
        }
        if (c1726k.m3776i(2) == 3) {
            do {
                c1726k.m3776i(2);
            } while (c1726k.m3775h());
        }
        int m3776i3 = c1726k.m3776i(10);
        if (c1726k.m3775h() && c1726k.m3776i(3) > 0) {
            c1726k.m3787t(2);
        }
        int i11 = c1726k.m3775h() ? 48000 : 44100;
        int m3776i4 = c1726k.m3776i(4);
        int[] iArr = f6155i;
        if (i11 == 44100 && m3776i4 == 13) {
            i9 = iArr[m3776i4];
        } else if (i11 != 48000 || m3776i4 >= 14) {
            i9 = 0;
        } else {
            int i12 = iArr[m3776i4];
            int i13 = m3776i3 % 5;
            if (i13 != 1) {
                if (i13 == 2) {
                    if (m3776i4 != 8) {
                    }
                    i9 = i12 + 1;
                } else if (i13 != 3) {
                    if (i13 == 4) {
                        if (m3776i4 != 3) {
                            if (m3776i4 != 8) {
                            }
                        }
                        i9 = i12 + 1;
                    }
                    i9 = i12;
                }
            }
            if (m3776i4 != 3) {
            }
            i9 = i12 + 1;
        }
        return new C1228m(i11, i10, i9);
    }

    /* renamed from: r */
    public static C1729a m3808r(C1726K c1726k, boolean z8) {
        int m3776i = c1726k.m3776i(5);
        if (m3776i == 31) {
            m3776i = c1726k.m3776i(6) + 32;
        }
        int m3804n = m3804n(c1726k);
        int m3776i2 = c1726k.m3776i(4);
        String m16467u = AbstractC10303E.m16467u(m3776i, "mp4a.40.");
        if (m3776i == 5 || m3776i == 29) {
            m3804n = m3804n(c1726k);
            int m3776i3 = c1726k.m3776i(5);
            if (m3776i3 == 31) {
                m3776i3 = c1726k.m3776i(6) + 32;
            }
            m3776i = m3776i3;
            if (m3776i == 22) {
                m3776i2 = c1726k.m3776i(4);
            }
        }
        if (z8) {
            if (m3776i != 1 && m3776i != 2 && m3776i != 3 && m3776i != 4 && m3776i != 6 && m3776i != 7 && m3776i != 17) {
                switch (m3776i) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw C4670V.m7745c("Unsupported audio object type: " + m3776i);
                }
            }
            if (c1726k.m3775h()) {
                AbstractC5622e.m9364k("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (c1726k.m3775h()) {
                c1726k.m3787t(14);
            }
            boolean m3775h = c1726k.m3775h();
            if (m3776i2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (m3776i == 6 || m3776i == 20) {
                c1726k.m3787t(3);
            }
            if (m3775h) {
                if (m3776i == 22) {
                    c1726k.m3787t(16);
                }
                if (m3776i == 17 || m3776i == 19 || m3776i == 20 || m3776i == 23) {
                    c1726k.m3787t(3);
                }
                c1726k.m3787t(1);
            }
            switch (m3776i) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int m3776i4 = c1726k.m3776i(2);
                    if (m3776i4 == 2 || m3776i4 == 3) {
                        throw C4670V.m7745c("Unsupported epConfig: " + m3776i4);
                    }
            }
        }
        int i8 = f6148b[m3776i2];
        if (i8 != -1) {
            return new C1729a(m3804n, i8, m16467u);
        }
        throw C4670V.m7743a(null, null);
    }

    /* renamed from: s */
    public static void m3809s(C1726K c1726k, C1732d c1732d) {
        int m3776i = c1726k.m3776i(5);
        c1726k.m3787t(2);
        if (c1726k.m3775h()) {
            c1726k.m3787t(5);
        }
        if (m3776i >= 7 && m3776i <= 10) {
            c1726k.m3786s();
        }
        if (c1726k.m3775h()) {
            int m3776i2 = c1726k.m3776i(3);
            if (c1732d.f6179b == -1 && m3776i >= 0 && m3776i <= 15 && (m3776i2 == 0 || m3776i2 == 1)) {
                c1732d.f6179b = m3776i;
            }
            if (c1726k.m3775h()) {
                m3816z(c1726k);
            }
        }
    }

    /* renamed from: t */
    public static void m3810t(C1726K c1726k, C1732d c1732d) {
        c1726k.m3787t(2);
        boolean m3775h = c1726k.m3775h();
        int m3776i = c1726k.m3776i(8);
        for (int i8 = 0; i8 < m3776i; i8++) {
            c1726k.m3787t(2);
            if (c1726k.m3775h()) {
                c1726k.m3787t(5);
            }
            if (m3775h) {
                c1726k.m3787t(24);
            } else {
                if (c1726k.m3775h()) {
                    if (!c1726k.m3775h()) {
                        c1726k.m3787t(4);
                    }
                    c1732d.f6180c = c1726k.m3776i(6) + 1;
                }
                c1726k.m3787t(4);
            }
        }
        if (c1726k.m3775h()) {
            c1726k.m3787t(3);
            if (c1726k.m3775h()) {
                m3816z(c1726k);
            }
        }
    }

    /* renamed from: u */
    public static int m3811u(C1726K c1726k, int[] iArr) {
        int i8 = 0;
        for (int i9 = 0; i9 < 3 && c1726k.m3775h(); i9++) {
            i8++;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < i8; i11++) {
            i10 += 1 << iArr[i11];
        }
        return c1726k.m3776i(iArr[i8]) + i10;
    }

    /* renamed from: v */
    public static C4667S m3812v(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            String str = (String) list.get(i8);
            String str2 = AbstractC5617G.f22445a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                AbstractC5622e.m9364k("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(C4727a.m7824d(new C5642y(Base64.decode(split[1], 0))));
                } catch (RuntimeException e3) {
                    AbstractC5622e.m9365l("VorbisUtil", "Failed to parse vorbis picture", e3);
                }
            } else {
                arrayList.add(new C5789a(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C4667S(arrayList);
    }

    /* renamed from: w */
    public static int m3813w(int i8, C5642y c5642y) {
        switch (i8) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i8 - 2);
            case 6:
                return c5642y.m9396B() + 1;
            case 7:
                return c5642y.m9402H() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
            case AbstractC12295c.f51960e /* 15 */:
                return 256 << (i8 - 8);
            default:
                return -1;
        }
    }

    /* renamed from: x */
    public static C2770w m3814x(C5642y c5642y) {
        c5642y.m9409O(1);
        int m9399E = c5642y.m9399E();
        long j8 = c5642y.f22536b + m9399E;
        int i8 = m9399E / 18;
        long[] jArr = new long[i8];
        long[] jArr2 = new long[i8];
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                break;
            }
            long m9428v = c5642y.m9428v();
            if (m9428v == -1) {
                jArr = Arrays.copyOf(jArr, i9);
                jArr2 = Arrays.copyOf(jArr2, i9);
                break;
            }
            jArr[i9] = m9428v;
            jArr2[i9] = c5642y.m9428v();
            c5642y.m9409O(2);
            i9++;
        }
        c5642y.m9409O((int) (j8 - c5642y.f22536b));
        return new C2770w(jArr, 12, jArr2);
    }

    /* renamed from: y */
    public static C1727L m3815y(C5642y c5642y, boolean z8, boolean z9) {
        if (z8) {
            m3790A(3, c5642y, false);
        }
        c5642y.m9432z((int) c5642y.m9425s(), StandardCharsets.UTF_8);
        long m9425s = c5642y.m9425s();
        String[] strArr = new String[(int) m9425s];
        for (int i8 = 0; i8 < m9425s; i8++) {
            strArr[i8] = c5642y.m9432z((int) c5642y.m9425s(), StandardCharsets.UTF_8);
        }
        if (z9 && (c5642y.m9396B() & 1) == 0) {
            throw C4670V.m7743a(null, "framing bit expected to be set");
        }
        return new C1727L(strArr);
    }

    /* renamed from: z */
    public static void m3816z(C1726K c1726k) {
        int m3776i = c1726k.m3776i(6);
        if (m3776i < 2 || m3776i > 42) {
            throw C4670V.m7745c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(m3776i)));
        }
        c1726k.m3787t(m3776i * 8);
    }
}
