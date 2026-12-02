package p226a3;

import android.util.Pair;
import android.util.SparseArray;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.chromium.net.UrlRequest;
import p018C0.C0428b;
import p026D.C0482E;
import p028D1.C0548t;
import p029D2.C0575p;
import p072I2.AbstractC1730b;
import p072I2.C1723H;
import p072I2.C1725J;
import p072I2.C1726K;
import p072I2.C1729a;
import p072I2.C1733e;
import p072I2.C1739k;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.C1752x;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.AbstractC4687g;
import p172U1.C4670V;
import p172U1.C4689h;
import p172U1.C4699m;
import p172U1.C4701n;
import p172U1.C4709r;
import p172U1.C4711s;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;
import p271f3.InterfaceC7167k;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p442z0.AbstractC12295c;

/* renamed from: a3.d */
/* loaded from: classes3.dex */
public final class C5906d implements InterfaceC1743o {

    /* renamed from: f0 */
    public static final byte[] f23288f0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: g0 */
    public static final byte[] f23289g0;

    /* renamed from: h0 */
    public static final byte[] f23290h0;

    /* renamed from: i0 */
    public static final byte[] f23291i0;

    /* renamed from: j0 */
    public static final UUID f23292j0;

    /* renamed from: k0 */
    public static final Map f23293k0;

    /* renamed from: A */
    public long f23294A;

    /* renamed from: B */
    public boolean f23295B;

    /* renamed from: C */
    public long f23296C;

    /* renamed from: D */
    public long f23297D;

    /* renamed from: E */
    public long f23298E;

    /* renamed from: F */
    public C0428b f23299F;

    /* renamed from: G */
    public C0428b f23300G;

    /* renamed from: H */
    public boolean f23301H;

    /* renamed from: I */
    public boolean f23302I;

    /* renamed from: J */
    public int f23303J;

    /* renamed from: K */
    public long f23304K;

    /* renamed from: L */
    public long f23305L;

    /* renamed from: M */
    public int f23306M;

    /* renamed from: N */
    public int f23307N;

    /* renamed from: O */
    public int[] f23308O;

    /* renamed from: P */
    public int f23309P;

    /* renamed from: Q */
    public int f23310Q;

    /* renamed from: R */
    public int f23311R;

    /* renamed from: S */
    public int f23312S;

    /* renamed from: T */
    public boolean f23313T;

    /* renamed from: U */
    public long f23314U;

    /* renamed from: V */
    public int f23315V;

    /* renamed from: W */
    public int f23316W;

    /* renamed from: X */
    public int f23317X;

    /* renamed from: Y */
    public boolean f23318Y;

    /* renamed from: Z */
    public boolean f23319Z;

    /* renamed from: a */
    public final C5904b f23320a;

    /* renamed from: a0 */
    public boolean f23321a0;

    /* renamed from: b */
    public final C5907e f23322b;

    /* renamed from: b0 */
    public int f23323b0;

    /* renamed from: c */
    public final SparseArray f23324c;

    /* renamed from: c0 */
    public byte f23325c0;

    /* renamed from: d */
    public final boolean f23326d;

    /* renamed from: d0 */
    public boolean f23327d0;

    /* renamed from: e */
    public final boolean f23328e;

    /* renamed from: e0 */
    public InterfaceC1745q f23329e0;

    /* renamed from: f */
    public final InterfaceC7167k f23330f;

    /* renamed from: g */
    public final C5642y f23331g;

    /* renamed from: h */
    public final C5642y f23332h;

    /* renamed from: i */
    public final C5642y f23333i;

    /* renamed from: j */
    public final C5642y f23334j;

    /* renamed from: k */
    public final C5642y f23335k;

    /* renamed from: l */
    public final C5642y f23336l;

    /* renamed from: m */
    public final C5642y f23337m;

    /* renamed from: n */
    public final C5642y f23338n;

    /* renamed from: o */
    public final C5642y f23339o;

    /* renamed from: p */
    public final C5642y f23340p;

    /* renamed from: q */
    public ByteBuffer f23341q;

    /* renamed from: r */
    public long f23342r;

    /* renamed from: s */
    public long f23343s;

    /* renamed from: t */
    public long f23344t;

    /* renamed from: u */
    public long f23345u;

    /* renamed from: v */
    public long f23346v;

    /* renamed from: w */
    public boolean f23347w;

    /* renamed from: x */
    public C5905c f23348x;

    /* renamed from: y */
    public boolean f23349y;

    /* renamed from: z */
    public int f23350z;

    static {
        String str = AbstractC5617G.f22445a;
        f23289g0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        f23290h0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f23291i0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f23292j0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        AbstractC4069E1.m7232r(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        AbstractC4069E1.m7232r(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f23293k0 = Collections.unmodifiableMap(hashMap);
    }

    public C5906d(InterfaceC7167k interfaceC7167k, int i8) {
        C5904b c5904b = new C5904b();
        this.f23343s = -1L;
        this.f23344t = -9223372036854775807L;
        this.f23345u = -9223372036854775807L;
        this.f23346v = -9223372036854775807L;
        this.f23296C = -1L;
        this.f23297D = -1L;
        this.f23298E = -9223372036854775807L;
        this.f23320a = c5904b;
        c5904b.f23231d = new C5179E(3, this);
        this.f23330f = interfaceC7167k;
        this.f23326d = (i8 & 1) == 0;
        this.f23328e = (i8 & 2) == 0;
        this.f23322b = new C5907e();
        this.f23324c = new SparseArray();
        this.f23333i = new C5642y(4);
        this.f23334j = new C5642y(ByteBuffer.allocate(4).putInt(-1).array());
        this.f23335k = new C5642y(4);
        this.f23331g = new C5642y(AbstractC5735p.f22740a);
        this.f23332h = new C5642y(4);
        this.f23336l = new C5642y();
        this.f23337m = new C5642y();
        this.f23338n = new C5642y(8);
        this.f23339o = new C5642y();
        this.f23340p = new C5642y();
        this.f23308O = new int[1];
    }

    /* renamed from: j */
    public static byte[] m9771j(long j8, long j9, String str) {
        AbstractC3489c.m6489z(j8 != -9223372036854775807L);
        int i8 = (int) (j8 / 3600000000L);
        long j10 = j8 - (i8 * 3600000000L);
        int i9 = (int) (j10 / 60000000);
        long j11 = j10 - (i9 * 60000000);
        int i10 = (int) (j11 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf((int) ((j11 - (i10 * 1000000)) / j9)));
        String str2 = AbstractC5617G.f22445a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        this.f23298E = -9223372036854775807L;
        this.f23303J = 0;
        C5904b c5904b = this.f23320a;
        c5904b.f23232e = 0;
        c5904b.f23229b.clear();
        C5907e c5907e = c5904b.f23230c;
        c5907e.f23353b = 0;
        c5907e.f23354c = 0;
        C5907e c5907e2 = this.f23322b;
        c5907e2.f23353b = 0;
        c5907e2.f23354c = 0;
        m9776l();
        int i8 = 0;
        while (true) {
            SparseArray sparseArray = this.f23324c;
            if (i8 >= sparseArray.size()) {
                return;
            }
            C1725J c1725j = ((C5905c) sparseArray.valueAt(i8)).f23256V;
            if (c1725j != null) {
                c1725j.f6129b = false;
                c1725j.f6130c = 0;
            }
            i8++;
        }
    }

    /* renamed from: c */
    public final void m9772c(int i8) {
        if (this.f23299F == null || this.f23300G == null) {
            throw C4670V.m7743a(null, "Element " + i8 + " must be in a Cues");
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    /* renamed from: e */
    public final void m9773e(int i8) {
        if (this.f23348x != null) {
            return;
        }
        throw C4670V.m7743a(null, "Element " + i8 + " must be in a TrackEntry");
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00f1  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9774g(C5905c c5905c, long j8, int i8, int i9, int i10) {
        boolean z8;
        byte[] m9771j;
        int i11;
        int i12;
        C1725J c1725j = c5905c.f23256V;
        if (c1725j != null) {
            c1725j.m3766b(c5905c.f23260Z, j8, i8, i9, i10, c5905c.f23272k);
            z8 = true;
        } else {
            z8 = true;
            if ("S_TEXT/UTF8".equals(c5905c.f23264c) || "S_TEXT/ASS".equals(c5905c.f23264c) || "S_TEXT/SSA".equals(c5905c.f23264c) || "S_TEXT/WEBVTT".equals(c5905c.f23264c)) {
                if (this.f23307N > 1) {
                    AbstractC5622e.m9364k("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j9 = this.f23305L;
                    if (j9 == -9223372036854775807L) {
                        AbstractC5622e.m9364k("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = c5905c.f23264c;
                        C5642y c5642y = this.f23337m;
                        byte[] bArr = c5642y.f22535a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                m9771j = m9771j(j9, 10000L, "%01d:%02d:%02d:%02d");
                                i11 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                m9771j = m9771j(j9, 1000L, "%02d:%02d:%02d.%03d");
                                i11 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                m9771j = m9771j(j9, 1000L, "%02d:%02d:%02d,%03d");
                                i11 = 19;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        System.arraycopy(m9771j, 0, bArr, i11, m9771j.length);
                        int i13 = c5642y.f22536b;
                        while (true) {
                            if (i13 < c5642y.f22537c) {
                                if (c5642y.f22535a[i13] == 0) {
                                    c5642y.m9407M(i13);
                                } else {
                                    i13++;
                                }
                            }
                        }
                        c5905c.f23260Z.mo296d(c5642y.f22537c, c5642y);
                        i12 = i9 + c5642y.f22537c;
                        if ((i8 & 268435456) != 0) {
                            int i14 = this.f23307N;
                            C5642y c5642y2 = this.f23340p;
                            if (i14 > 1) {
                                c5642y2.m9405K(0);
                            } else {
                                int i15 = c5642y2.f22537c;
                                c5905c.f23260Z.mo295c(c5642y2, i15, 2);
                                i12 += i15;
                            }
                        }
                        c5905c.f23260Z.mo294b(j8, i8, i12, i10, c5905c.f23272k);
                    }
                }
            }
            i12 = i9;
            if ((i8 & 268435456) != 0) {
            }
            c5905c.f23260Z.mo294b(j8, i8, i12, i10, c5905c.f23272k);
        }
        this.f23302I = z8;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        C0482E c0482e = new C0482E(5, (byte) 0);
        C1740l c1740l = (C1740l) interfaceC1744p;
        long j8 = c1740l.f6223o;
        long j9 = 1024;
        if (j8 != -1 && j8 <= 1024) {
            j9 = j8;
        }
        int i8 = (int) j9;
        C5642y c5642y = (C5642y) c0482e.f1711o;
        c1740l.mo1735F(c5642y.f22535a, 0, 4, false);
        long m9398D = c5642y.m9398D();
        c0482e.f1710n = 4;
        while (true) {
            if (m9398D != 440786851) {
                int i9 = c0482e.f1710n + 1;
                c0482e.f1710n = i9;
                if (i9 == i8) {
                    break;
                }
                c1740l.mo1735F(c5642y.f22535a, 0, 1, false);
                m9398D = ((m9398D << 8) & (-256)) | (c5642y.f22535a[0] & 255);
            } else {
                long m1229J = c0482e.m1229J(c1740l);
                long j10 = c0482e.f1710n;
                if (m1229J != Long.MIN_VALUE && (j8 == -1 || j10 + m1229J < j8)) {
                    while (true) {
                        long j11 = c0482e.f1710n;
                        long j12 = j10 + m1229J;
                        if (j11 < j12) {
                            if (c0482e.m1229J(c1740l) != Long.MIN_VALUE) {
                                long m1229J2 = c0482e.m1229J(c1740l);
                                if (m1229J2 < 0 || m1229J2 > 2147483647L) {
                                    break;
                                }
                                if (m1229J2 != 0) {
                                    int i10 = (int) m1229J2;
                                    c1740l.m3819a(i10, false);
                                    c0482e.f1710n += i10;
                                }
                            } else {
                                break;
                            }
                        } else if (j11 == j12) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        if (this.f23328e) {
            interfaceC1745q = new C0575p(interfaceC1745q, this.f23330f);
        }
        this.f23329e0 = interfaceC1745q;
    }

    /* renamed from: k */
    public final void m9775k(C1740l c1740l, int i8) {
        C5642y c5642y = this.f23333i;
        if (c5642y.f22537c >= i8) {
            return;
        }
        byte[] bArr = c5642y.f22535a;
        if (bArr.length < i8) {
            c5642y.m9412d(Math.max(bArr.length * 2, i8));
        }
        byte[] bArr2 = c5642y.f22535a;
        int i9 = c5642y.f22537c;
        c1740l.mo1759m(bArr2, i9, i8 - i9, false);
        c5642y.m9407M(i8);
    }

    /* renamed from: l */
    public final void m9776l() {
        this.f23315V = 0;
        this.f23316W = 0;
        this.f23317X = 0;
        this.f23318Y = false;
        this.f23319Z = false;
        this.f23321a0 = false;
        this.f23323b0 = 0;
        this.f23325c0 = (byte) 0;
        this.f23327d0 = false;
        this.f23336l.m9405K(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:561:0x0ba3, code lost:
    
        if (r1.m9428v() == r8.getLeastSignificantBits()) goto L531;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0bfe  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0c15  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0c28  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0e16  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0e2a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0e2d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0c37  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0c17  */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r4v26, types: [I2.l] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v40 */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z8;
        String str5;
        String str6;
        String str7;
        C5906d c5906d;
        int i8;
        String str8;
        ?? r42;
        int m9781b;
        int m9780a;
        String str9;
        int i9;
        String str10;
        char c6;
        char c8;
        String str11;
        List singletonList;
        int i10;
        int i11;
        String str12;
        ?? r8;
        RuntimeException runtimeException;
        Pair pair;
        String str13;
        RuntimeException runtimeException2;
        List m13924t;
        boolean m7737l;
        int i12;
        int i13;
        C4689h c4689h;
        byte[] bArr;
        int i14;
        String str14;
        C5906d c5906d2;
        C0548t m1359e;
        String str15;
        String str16;
        String str17;
        InterfaceC1718C c1748t;
        int i15;
        C5906d c5906d3 = this;
        String str18 = "A_MPEG/L2";
        String str19 = "A_VORBIS";
        String str20 = "A_TRUEHD";
        String str21 = "A_MS/ACM";
        String str22 = "V_MPEG4/ISO/SP";
        String str23 = "V_MPEG4/ISO/AP";
        String str24 = "A_OPUS";
        c5906d3.f23302I = false;
        boolean z9 = true;
        while (z9 && !c5906d3.f23302I) {
            C5904b c5904b = c5906d3.f23320a;
            AbstractC3489c.m6427G(c5904b.f23231d);
            while (true) {
                ArrayDeque arrayDeque = c5904b.f23229b;
                C5903a c5903a = (C5903a) arrayDeque.peek();
                if (c5903a != null) {
                    String str25 = str24;
                    z8 = true;
                    if (((C1740l) interfaceC1744p).f6224p >= c5903a.f23227b) {
                        C5179E c5179e = c5904b.f23231d;
                        int i16 = ((C5903a) arrayDeque.pop()).f23226a;
                        C5906d c5906d4 = (C5906d) c5179e.f20878n;
                        AbstractC3489c.m6427G(c5906d4.f23329e0);
                        SparseArray sparseArray = c5906d4.f23324c;
                        if (i16 != 160) {
                            if (i16 == 174) {
                                String str26 = str21;
                                String str27 = str22;
                                String str28 = str23;
                                C5905c c5905c = c5906d4.f23348x;
                                AbstractC3489c.m6427G(c5905c);
                                String str29 = c5905c.f23264c;
                                if (str29 == null) {
                                    throw C4670V.m7743a(null, "CodecId is missing in TrackEntry element");
                                }
                                switch (str29.hashCode()) {
                                    case -2095576542:
                                        str10 = str25;
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        if (str29.equals(str3)) {
                                            c6 = 0;
                                            break;
                                        }
                                        c6 = 65535;
                                        break;
                                    case -2095575984:
                                        str10 = str25;
                                        str = str26;
                                        str4 = str27;
                                        if (str29.equals(str4)) {
                                            str3 = str28;
                                            c6 = 1;
                                            break;
                                        } else {
                                            str3 = str28;
                                            c6 = 65535;
                                            break;
                                        }
                                    case -1985379776:
                                        str10 = str25;
                                        str = str26;
                                        str3 = str28;
                                        if (str29.equals(str)) {
                                            str4 = str27;
                                            c6 = 2;
                                            break;
                                        }
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -1784763192:
                                        str10 = str25;
                                        if (str29.equals(str20)) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 3;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -1730367663:
                                        str10 = str25;
                                        if (str29.equals(str19)) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 4;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -1482641358:
                                        str10 = str25;
                                        if (str29.equals(str18)) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 5;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -1482641357:
                                        str10 = str25;
                                        if (str29.equals("A_MPEG/L3")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 6;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -1373388978:
                                        str10 = str25;
                                        if (str29.equals("V_MS/VFW/FOURCC")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 7;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -933872740:
                                        str10 = str25;
                                        if (str29.equals("S_DVBSUB")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = '\b';
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -538363189:
                                        str10 = str25;
                                        if (str29.equals("V_MPEG4/ISO/ASP")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = '\t';
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -538363109:
                                        str10 = str25;
                                        if (str29.equals("V_MPEG4/ISO/AVC")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = '\n';
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -425012669:
                                        str10 = str25;
                                        if (str29.equals("S_VOBSUB")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 11;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case -356037306:
                                        str10 = str25;
                                        if (str29.equals("A_DTS/LOSSLESS")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = '\f';
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 62923557:
                                        str10 = str25;
                                        if (str29.equals("A_AAC")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = '\r';
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 62923603:
                                        str10 = str25;
                                        if (str29.equals("A_AC3")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 14;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 62927045:
                                        str10 = str25;
                                        if (str29.equals("A_DTS")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 15;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 82318131:
                                        str10 = str25;
                                        if (str29.equals("V_AV1")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 16;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 82338133:
                                        str10 = str25;
                                        if (str29.equals("V_VP8")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 17;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 82338134:
                                        str10 = str25;
                                        if (str29.equals("V_VP9")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 18;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 99146302:
                                        str10 = str25;
                                        if (str29.equals("S_HDMV/PGS")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 19;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 444813526:
                                        str10 = str25;
                                        if (str29.equals("V_THEORA")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 20;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 542569478:
                                        str10 = str25;
                                        if (str29.equals("A_DTS/EXPRESS")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 21;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 635596514:
                                        str10 = str25;
                                        if (str29.equals("A_PCM/FLOAT/IEEE")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 22;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 725948237:
                                        str10 = str25;
                                        if (str29.equals("A_PCM/INT/BIG")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 23;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 725957860:
                                        str10 = str25;
                                        if (str29.equals("A_PCM/INT/LIT")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 24;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 738597099:
                                        str10 = str25;
                                        if (str29.equals("S_TEXT/ASS")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 25;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 738614379:
                                        str10 = str25;
                                        if (str29.equals("S_TEXT/SSA")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 26;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 855502857:
                                        str10 = str25;
                                        if (str29.equals("V_MPEGH/ISO/HEVC")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 1045209816:
                                        str10 = str25;
                                        if (str29.equals("S_TEXT/WEBVTT")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 28;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 1422270023:
                                        str10 = str25;
                                        if (str29.equals("S_TEXT/UTF8")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 29;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 1809237540:
                                        str10 = str25;
                                        if (str29.equals("V_MPEG2")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 30;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 1950749482:
                                        str10 = str25;
                                        if (str29.equals("A_EAC3")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = 31;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 1950789798:
                                        str10 = str25;
                                        if (str29.equals("A_FLAC")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = ' ';
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    case 1951062397:
                                        str10 = str25;
                                        if (str29.equals(str10)) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c6 = '!';
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                    default:
                                        str10 = str25;
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c6 = 65535;
                                        break;
                                }
                                switch (c6) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case '\b':
                                    case '\t':
                                    case '\n':
                                    case 11:
                                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                    case AbstractC12295c.f51960e /* 15 */:
                                    case 16:
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                    case 30:
                                    case 31:
                                    case ' ':
                                    case '!':
                                        InterfaceC1745q interfaceC1745q = c5906d4.f23329e0;
                                        int i17 = c5905c.f23265d;
                                        String str30 = "video/x-unknown";
                                        switch (str29.hashCode()) {
                                            case -2095576542:
                                                str9 = str10;
                                                if (str29.equals(str3)) {
                                                    c8 = 0;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -2095575984:
                                                str9 = str10;
                                                if (str29.equals(str4)) {
                                                    c8 = 1;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -1985379776:
                                                str9 = str10;
                                                if (str29.equals(str)) {
                                                    c8 = 2;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -1784763192:
                                                str9 = str10;
                                                if (str29.equals(str20)) {
                                                    c8 = 3;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -1730367663:
                                                str9 = str10;
                                                if (str29.equals(str19)) {
                                                    c8 = 4;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -1482641358:
                                                str9 = str10;
                                                if (str29.equals(str18)) {
                                                    c8 = 5;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -1482641357:
                                                str9 = str10;
                                                if (str29.equals("A_MPEG/L3")) {
                                                    c8 = 6;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -1373388978:
                                                str9 = str10;
                                                if (str29.equals("V_MS/VFW/FOURCC")) {
                                                    c8 = 7;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -933872740:
                                                str9 = str10;
                                                if (str29.equals("S_DVBSUB")) {
                                                    c8 = '\b';
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -538363189:
                                                str9 = str10;
                                                if (str29.equals("V_MPEG4/ISO/ASP")) {
                                                    c8 = '\t';
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -538363109:
                                                str9 = str10;
                                                if (str29.equals("V_MPEG4/ISO/AVC")) {
                                                    c8 = '\n';
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -425012669:
                                                str9 = str10;
                                                if (str29.equals("S_VOBSUB")) {
                                                    c8 = 11;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case -356037306:
                                                str9 = str10;
                                                if (str29.equals("A_DTS/LOSSLESS")) {
                                                    c8 = '\f';
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 62923557:
                                                str9 = str10;
                                                if (str29.equals("A_AAC")) {
                                                    c8 = '\r';
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 62923603:
                                                str9 = str10;
                                                if (str29.equals("A_AC3")) {
                                                    c8 = 14;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 62927045:
                                                str9 = str10;
                                                if (str29.equals("A_DTS")) {
                                                    c8 = 15;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 82318131:
                                                str9 = str10;
                                                if (str29.equals("V_AV1")) {
                                                    c8 = 16;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 82338133:
                                                str9 = str10;
                                                if (str29.equals("V_VP8")) {
                                                    c8 = 17;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 82338134:
                                                str9 = str10;
                                                if (str29.equals("V_VP9")) {
                                                    c8 = 18;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 99146302:
                                                str9 = str10;
                                                if (str29.equals("S_HDMV/PGS")) {
                                                    c8 = 19;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 444813526:
                                                str9 = str10;
                                                if (str29.equals("V_THEORA")) {
                                                    c8 = 20;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 542569478:
                                                str9 = str10;
                                                if (str29.equals("A_DTS/EXPRESS")) {
                                                    c8 = 21;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 635596514:
                                                str9 = str10;
                                                if (str29.equals("A_PCM/FLOAT/IEEE")) {
                                                    c8 = 22;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 725948237:
                                                str9 = str10;
                                                if (str29.equals("A_PCM/INT/BIG")) {
                                                    c8 = 23;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 725957860:
                                                str9 = str10;
                                                if (str29.equals("A_PCM/INT/LIT")) {
                                                    c8 = 24;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 738597099:
                                                str9 = str10;
                                                if (str29.equals("S_TEXT/ASS")) {
                                                    c8 = 25;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 738614379:
                                                str9 = str10;
                                                if (str29.equals("S_TEXT/SSA")) {
                                                    c8 = 26;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 855502857:
                                                str9 = str10;
                                                if (str29.equals("V_MPEGH/ISO/HEVC")) {
                                                    c8 = 27;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 1045209816:
                                                str9 = str10;
                                                if (str29.equals("S_TEXT/WEBVTT")) {
                                                    c8 = 28;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 1422270023:
                                                str9 = str10;
                                                if (str29.equals("S_TEXT/UTF8")) {
                                                    c8 = 29;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 1809237540:
                                                str9 = str10;
                                                if (str29.equals("V_MPEG2")) {
                                                    c8 = 30;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 1950749482:
                                                str9 = str10;
                                                if (str29.equals("A_EAC3")) {
                                                    c8 = 31;
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 1950789798:
                                                str9 = str10;
                                                if (str29.equals("A_FLAC")) {
                                                    c8 = ' ';
                                                    break;
                                                }
                                                c8 = 65535;
                                                break;
                                            case 1951062397:
                                                if (str29.equals(str10)) {
                                                    str9 = str10;
                                                    c8 = '!';
                                                    break;
                                                }
                                            default:
                                                str9 = str10;
                                                c8 = 65535;
                                                break;
                                        }
                                        switch (c8) {
                                            case 0:
                                            case 1:
                                            case '\t':
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] bArr2 = c5905c.f23273l;
                                                str30 = "video/mp4v-es";
                                                singletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                                                i10 = -1;
                                                i11 = -1;
                                                str12 = null;
                                                if (c5905c.f23250P != null && (m1359e = C0548t.m1359e(new C5642y(c5905c.f23250P))) != null) {
                                                    str12 = m1359e.f1918m;
                                                    str30 = "video/dolby-vision";
                                                }
                                                int i18 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map = f23293k0;
                                                if (m7737l) {
                                                    if (!AbstractC4668T.m7741p(str30)) {
                                                        if (!"application/x-subrip".equals(str30) && !"text/x-ssa".equals(str30) && !"text/vtt".equals(str30) && !"application/vobsub".equals(str30) && !"application/pgs".equals(str30) && !"application/dvbsubs".equals(str30)) {
                                                            throw C4670V.m7743a(null, "Unexpected MIME type.");
                                                        }
                                                        i12 = 3;
                                                        str14 = c5905c.f23263b;
                                                        if (str14 != null && !map.containsKey(str14)) {
                                                            c4709r.f18469b = c5905c.f23263b;
                                                        }
                                                        c4709r.f18468a = Integer.toString(i17);
                                                        c4709r.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                        c4709r.f18480m = AbstractC4668T.m7742q(str30);
                                                        c4709r.f18481n = i11;
                                                        c4709r.f18471d = c5905c.f23259Y;
                                                        c4709r.f18472e = i18;
                                                        c4709r.f18483p = singletonList;
                                                        c4709r.f18477j = str12;
                                                        c4709r.f18484q = c5905c.f23274m;
                                                        C4711s c4711s = new C4711s(c4709r);
                                                        InterfaceC1724I mo233B = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                        c5905c.f23260Z = mo233B;
                                                        mo233B.mo298f(c4711s);
                                                        sparseArray.put(c5905c.f23265d, c5905c);
                                                        c5906d2 = c5906d4;
                                                        break;
                                                    } else {
                                                        if (c5905c.f23280s == 0) {
                                                            int i19 = c5905c.f23278q;
                                                            i13 = -1;
                                                            if (i19 == -1) {
                                                                i19 = c5905c.f23275n;
                                                            }
                                                            c5905c.f23278q = i19;
                                                            int i20 = c5905c.f23279r;
                                                            if (i20 == -1) {
                                                                i20 = c5905c.f23276o;
                                                            }
                                                            c5905c.f23279r = i20;
                                                        } else {
                                                            i13 = -1;
                                                        }
                                                        float f8 = (c5905c.f23278q == i13 || (i14 = c5905c.f23279r) == i13) ? -1.0f : (c5905c.f23276o * r1) / (c5905c.f23275n * i14);
                                                        if (c5905c.f23287z) {
                                                            if (c5905c.f23240F == -1.0f || c5905c.f23241G == -1.0f || c5905c.f23242H == -1.0f || c5905c.f23243I == -1.0f || c5905c.f23244J == -1.0f || c5905c.f23245K == -1.0f || c5905c.f23246L == -1.0f || c5905c.f23247M == -1.0f || c5905c.f23248N == -1.0f || c5905c.f23249O == -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                byte[] bArr3 = new byte[25];
                                                                ByteBuffer order = ByteBuffer.wrap(bArr3).order(ByteOrder.LITTLE_ENDIAN);
                                                                order.put((byte) 0);
                                                                order.putShort((short) ((c5905c.f23240F * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c5905c.f23241G * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c5905c.f23242H * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c5905c.f23243I * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c5905c.f23244J * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c5905c.f23245K * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c5905c.f23246L * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c5905c.f23247M * 50000.0f) + 0.5f));
                                                                order.putShort((short) (c5905c.f23248N + 0.5f));
                                                                order.putShort((short) (c5905c.f23249O + 0.5f));
                                                                order.putShort((short) c5905c.f23238D);
                                                                order.putShort((short) c5905c.f23239E);
                                                                bArr = bArr3;
                                                            }
                                                            int i21 = c5905c.f23235A;
                                                            int i22 = c5905c.f23237C;
                                                            int i23 = c5905c.f23236B;
                                                            int i24 = c5905c.f23277p;
                                                            c4689h = new C4689h(i21, i22, i23, i24, i24, bArr);
                                                        } else {
                                                            c4689h = null;
                                                        }
                                                        String str31 = c5905c.f23263b;
                                                        int intValue = (str31 == null || !map.containsKey(str31)) ? -1 : ((Integer) map.get(c5905c.f23263b)).intValue();
                                                        if (c5905c.f23281t == 0 && Float.compare(c5905c.f23282u, 0.0f) == 0 && Float.compare(c5905c.f23283v, 0.0f) == 0) {
                                                            if (Float.compare(c5905c.f23284w, 0.0f) == 0) {
                                                                intValue = 0;
                                                            } else if (Float.compare(c5905c.f23284w, 90.0f) == 0) {
                                                                intValue = 90;
                                                            } else if (Float.compare(c5905c.f23284w, -180.0f) == 0 || Float.compare(c5905c.f23284w, 180.0f) == 0) {
                                                                intValue = 180;
                                                            } else if (Float.compare(c5905c.f23284w, -90.0f) == 0) {
                                                                intValue = 270;
                                                            }
                                                        }
                                                        c4709r.f18487t = c5905c.f23275n;
                                                        c4709r.f18488u = c5905c.f23276o;
                                                        c4709r.f18493z = f8;
                                                        c4709r.f18492y = intValue;
                                                        c4709r.f18454A = c5905c.f23285x;
                                                        c4709r.f18455B = c5905c.f23286y;
                                                        c4709r.f18456C = c4689h;
                                                        i12 = 2;
                                                    }
                                                } else {
                                                    c4709r.f18458E = c5905c.f23251Q;
                                                    c4709r.f18459F = c5905c.f23253S;
                                                    c4709r.f18460G = i10;
                                                    i12 = 1;
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                    c4709r.f18469b = c5905c.f23263b;
                                                }
                                                c4709r.f18468a = Integer.toString(i17);
                                                c4709r.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r.f18481n = i11;
                                                c4709r.f18471d = c5905c.f23259Y;
                                                c4709r.f18472e = i18;
                                                c4709r.f18483p = singletonList;
                                                c4709r.f18477j = str12;
                                                c4709r.f18484q = c5905c.f23274m;
                                                C4711s c4711s2 = new C4711s(c4709r);
                                                InterfaceC1724I mo233B2 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B2;
                                                mo233B2.mo298f(c4711s2);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 2:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                C5642y c5642y = new C5642y(c5905c.m9770a(c5905c.f23264c));
                                                try {
                                                    int m9427u = c5642y.m9427u();
                                                    if (m9427u != 1) {
                                                        if (m9427u == 65534) {
                                                            c5642y.m9408N(24);
                                                            long m9428v = c5642y.m9428v();
                                                            UUID uuid = f23292j0;
                                                            if (m9428v == uuid.getMostSignificantBits()) {
                                                                break;
                                                            }
                                                        }
                                                        AbstractC5622e.m9364k("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                        str30 = "audio/x-unknown";
                                                        i10 = -1;
                                                        i11 = -1;
                                                        singletonList = null;
                                                        str12 = null;
                                                        if (c5905c.f23250P != null) {
                                                            str12 = m1359e.f1918m;
                                                            str30 = "video/dolby-vision";
                                                            break;
                                                        }
                                                        int i182 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                        C4709r c4709r2 = new C4709r();
                                                        m7737l = AbstractC4668T.m7737l(str30);
                                                        str7 = str11;
                                                        Map map2 = f23293k0;
                                                        if (m7737l) {
                                                        }
                                                        str14 = c5905c.f23263b;
                                                        if (str14 != null) {
                                                        }
                                                        c4709r2.f18468a = Integer.toString(i17);
                                                        c4709r2.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                        c4709r2.f18480m = AbstractC4668T.m7742q(str30);
                                                        c4709r2.f18481n = i11;
                                                        c4709r2.f18471d = c5905c.f23259Y;
                                                        c4709r2.f18472e = i182;
                                                        c4709r2.f18483p = singletonList;
                                                        c4709r2.f18477j = str12;
                                                        c4709r2.f18484q = c5905c.f23274m;
                                                        C4711s c4711s22 = new C4711s(c4709r2);
                                                        InterfaceC1724I mo233B22 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                        c5905c.f23260Z = mo233B22;
                                                        mo233B22.mo298f(c4711s22);
                                                        sparseArray.put(c5905c.f23265d, c5905c);
                                                        c5906d2 = c5906d4;
                                                        break;
                                                    }
                                                    int i25 = c5905c.f23252R;
                                                    String str32 = AbstractC5617G.f22445a;
                                                    i10 = AbstractC5617G.m9262G(i25, ByteOrder.LITTLE_ENDIAN);
                                                    if (i10 == 0) {
                                                        AbstractC5622e.m9364k("MatroskaExtractor", "Unsupported PCM bit depth: " + c5905c.f23252R + ". Setting mimeType to audio/x-unknown");
                                                        str30 = "audio/x-unknown";
                                                        i10 = -1;
                                                        i11 = -1;
                                                        singletonList = null;
                                                        str12 = null;
                                                        if (c5905c.f23250P != null) {
                                                        }
                                                        int i1822 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                        C4709r c4709r22 = new C4709r();
                                                        m7737l = AbstractC4668T.m7737l(str30);
                                                        str7 = str11;
                                                        Map map22 = f23293k0;
                                                        if (m7737l) {
                                                        }
                                                        str14 = c5905c.f23263b;
                                                        if (str14 != null) {
                                                        }
                                                        c4709r22.f18468a = Integer.toString(i17);
                                                        c4709r22.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                        c4709r22.f18480m = AbstractC4668T.m7742q(str30);
                                                        c4709r22.f18481n = i11;
                                                        c4709r22.f18471d = c5905c.f23259Y;
                                                        c4709r22.f18472e = i1822;
                                                        c4709r22.f18483p = singletonList;
                                                        c4709r22.f18477j = str12;
                                                        c4709r22.f18484q = c5905c.f23274m;
                                                        C4711s c4711s222 = new C4711s(c4709r22);
                                                        InterfaceC1724I mo233B222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                        c5905c.f23260Z = mo233B222;
                                                        mo233B222.mo298f(c4711s222);
                                                        sparseArray.put(c5905c.f23265d, c5905c);
                                                        c5906d2 = c5906d4;
                                                    } else {
                                                        str30 = "audio/raw";
                                                        i11 = -1;
                                                        singletonList = null;
                                                        str12 = null;
                                                        if (c5905c.f23250P != null) {
                                                        }
                                                        int i18222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                        C4709r c4709r222 = new C4709r();
                                                        m7737l = AbstractC4668T.m7737l(str30);
                                                        str7 = str11;
                                                        Map map222 = f23293k0;
                                                        if (m7737l) {
                                                        }
                                                        str14 = c5905c.f23263b;
                                                        if (str14 != null) {
                                                        }
                                                        c4709r222.f18468a = Integer.toString(i17);
                                                        c4709r222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                        c4709r222.f18480m = AbstractC4668T.m7742q(str30);
                                                        c4709r222.f18481n = i11;
                                                        c4709r222.f18471d = c5905c.f23259Y;
                                                        c4709r222.f18472e = i18222;
                                                        c4709r222.f18483p = singletonList;
                                                        c4709r222.f18477j = str12;
                                                        c4709r222.f18484q = c5905c.f23274m;
                                                        C4711s c4711s2222 = new C4711s(c4709r222);
                                                        InterfaceC1724I mo233B2222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                        c5905c.f23260Z = mo233B2222;
                                                        mo233B2222.mo298f(c4711s2222);
                                                        sparseArray.put(c5905c.f23265d, c5905c);
                                                        c5906d2 = c5906d4;
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                    throw C4670V.m7743a(null, "Error parsing MS/ACM codec private");
                                                }
                                                break;
                                            case 3:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                c5905c.f23256V = new C1725J();
                                                str30 = "audio/true-hd";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i182222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r2222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map2222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r2222.f18468a = Integer.toString(i17);
                                                c4709r2222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r2222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r2222.f18481n = i11;
                                                c4709r2222.f18471d = c5905c.f23259Y;
                                                c4709r2222.f18472e = i182222;
                                                c4709r2222.f18483p = singletonList;
                                                c4709r2222.f18477j = str12;
                                                c4709r2222.f18484q = c5905c.f23274m;
                                                C4711s c4711s22222 = new C4711s(c4709r2222);
                                                InterfaceC1724I mo233B22222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B22222;
                                                mo233B22222.mo298f(c4711s22222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 4:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] m9770a = c5905c.m9770a(str29);
                                                try {
                                                    r8 = m9770a[0];
                                                    try {
                                                        if (r8 != 2) {
                                                            throw C4670V.m7743a(null, "Error parsing vorbis codec private");
                                                        }
                                                        int i26 = 0;
                                                        int i27 = 1;
                                                        while (true) {
                                                            int i28 = m9770a[i27] & 255;
                                                            if (i28 != 255) {
                                                                int i29 = i27 + 1;
                                                                int i30 = i26 + i28;
                                                                int i31 = 0;
                                                                while (true) {
                                                                    int i32 = m9770a[i29] & 255;
                                                                    if (i32 != 255) {
                                                                        int i33 = i29 + 1;
                                                                        int i34 = i31 + i32;
                                                                        if (m9770a[i33] != 1) {
                                                                            throw C4670V.m7743a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr4 = new byte[i30];
                                                                        System.arraycopy(m9770a, i33, bArr4, 0, i30);
                                                                        int i35 = i33 + i30;
                                                                        if (m9770a[i35] != 3) {
                                                                            throw C4670V.m7743a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        int i36 = i35 + i34;
                                                                        if (m9770a[i36] != 5) {
                                                                            throw C4670V.m7743a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr5 = new byte[m9770a.length - i36];
                                                                        System.arraycopy(m9770a, i36, bArr5, 0, m9770a.length - i36);
                                                                        ArrayList arrayList = new ArrayList(2);
                                                                        arrayList.add(bArr4);
                                                                        arrayList.add(bArr5);
                                                                        str30 = "audio/vorbis";
                                                                        singletonList = arrayList;
                                                                        i10 = -1;
                                                                        i11 = 8192;
                                                                        str12 = null;
                                                                        if (c5905c.f23250P != null) {
                                                                        }
                                                                        int i1822222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                                        C4709r c4709r22222 = new C4709r();
                                                                        m7737l = AbstractC4668T.m7737l(str30);
                                                                        str7 = str11;
                                                                        Map map22222 = f23293k0;
                                                                        if (m7737l) {
                                                                        }
                                                                        str14 = c5905c.f23263b;
                                                                        if (str14 != null) {
                                                                        }
                                                                        c4709r22222.f18468a = Integer.toString(i17);
                                                                        c4709r22222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                                        c4709r22222.f18480m = AbstractC4668T.m7742q(str30);
                                                                        c4709r22222.f18481n = i11;
                                                                        c4709r22222.f18471d = c5905c.f23259Y;
                                                                        c4709r22222.f18472e = i1822222;
                                                                        c4709r22222.f18483p = singletonList;
                                                                        c4709r22222.f18477j = str12;
                                                                        c4709r22222.f18484q = c5905c.f23274m;
                                                                        C4711s c4711s222222 = new C4711s(c4709r22222);
                                                                        InterfaceC1724I mo233B222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                                        c5905c.f23260Z = mo233B222222;
                                                                        mo233B222222.mo298f(c4711s222222);
                                                                        sparseArray.put(c5905c.f23265d, c5905c);
                                                                        c5906d2 = c5906d4;
                                                                        break;
                                                                    } else {
                                                                        i31 += 255;
                                                                        i29++;
                                                                    }
                                                                }
                                                            } else {
                                                                i26 += 255;
                                                                i27++;
                                                            }
                                                        }
                                                    } catch (ArrayIndexOutOfBoundsException unused2) {
                                                        throw C4670V.m7743a(r8, "Error parsing vorbis codec private");
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                                    r8 = 0;
                                                }
                                                break;
                                            case 5:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/mpeg-L2";
                                                i10 = -1;
                                                i11 = 4096;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i18222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r222222.f18468a = Integer.toString(i17);
                                                c4709r222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r222222.f18481n = i11;
                                                c4709r222222.f18471d = c5905c.f23259Y;
                                                c4709r222222.f18472e = i18222222;
                                                c4709r222222.f18483p = singletonList;
                                                c4709r222222.f18477j = str12;
                                                c4709r222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s2222222 = new C4711s(c4709r222222);
                                                InterfaceC1724I mo233B2222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B2222222;
                                                mo233B2222222.mo298f(c4711s2222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 6:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/mpeg";
                                                i10 = -1;
                                                i11 = 4096;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i182222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r2222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map2222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r2222222.f18468a = Integer.toString(i17);
                                                c4709r2222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r2222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r2222222.f18481n = i11;
                                                c4709r2222222.f18471d = c5905c.f23259Y;
                                                c4709r2222222.f18472e = i182222222;
                                                c4709r2222222.f18483p = singletonList;
                                                c4709r2222222.f18477j = str12;
                                                c4709r2222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s22222222 = new C4711s(c4709r2222222);
                                                InterfaceC1724I mo233B22222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B22222222;
                                                mo233B22222222.mo298f(c4711s22222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 7:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                C5642y c5642y2 = new C5642y(c5905c.m9770a(c5905c.f23264c));
                                                try {
                                                    c5642y2.m9409O(16);
                                                    long m9425s = c5642y2.m9425s();
                                                    if (m9425s == 1482049860) {
                                                        runtimeException2 = null;
                                                        try {
                                                            pair = new Pair("video/divx", null);
                                                            str13 = null;
                                                        } catch (ArrayIndexOutOfBoundsException unused4) {
                                                            runtimeException = runtimeException2;
                                                            throw C4670V.m7743a(runtimeException, "Error parsing FourCC private data");
                                                        }
                                                    } else if (m9425s == 859189832) {
                                                        pair = new Pair("video/3gpp", null);
                                                        str13 = null;
                                                    } else {
                                                        if (m9425s == 826496599) {
                                                            byte[] bArr6 = c5642y2.f22535a;
                                                            for (int i37 = c5642y2.f22536b + 20; i37 < bArr6.length - 4; i37++) {
                                                                if (bArr6[i37] == 0 && bArr6[i37 + 1] == 0 && bArr6[i37 + 2] == 1) {
                                                                    if (bArr6[i37 + 3] == 15) {
                                                                        pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr6, i37, bArr6.length)));
                                                                        str13 = null;
                                                                    }
                                                                }
                                                            }
                                                            runtimeException2 = null;
                                                            throw C4670V.m7743a(null, "Failed to find FourCC VC1 initialization data");
                                                        }
                                                        AbstractC5622e.m9364k("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str13 = null;
                                                        pair = new Pair("video/x-unknown", null);
                                                    }
                                                    str30 = (String) pair.first;
                                                    str12 = str13;
                                                    singletonList = (List) pair.second;
                                                    i10 = -1;
                                                    i11 = -1;
                                                    if (c5905c.f23250P != null) {
                                                    }
                                                    int i1822222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                    C4709r c4709r22222222 = new C4709r();
                                                    m7737l = AbstractC4668T.m7737l(str30);
                                                    str7 = str11;
                                                    Map map22222222 = f23293k0;
                                                    if (m7737l) {
                                                    }
                                                    str14 = c5905c.f23263b;
                                                    if (str14 != null) {
                                                    }
                                                    c4709r22222222.f18468a = Integer.toString(i17);
                                                    c4709r22222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                    c4709r22222222.f18480m = AbstractC4668T.m7742q(str30);
                                                    c4709r22222222.f18481n = i11;
                                                    c4709r22222222.f18471d = c5905c.f23259Y;
                                                    c4709r22222222.f18472e = i1822222222;
                                                    c4709r22222222.f18483p = singletonList;
                                                    c4709r22222222.f18477j = str12;
                                                    c4709r22222222.f18484q = c5905c.f23274m;
                                                    C4711s c4711s222222222 = new C4711s(c4709r22222222);
                                                    InterfaceC1724I mo233B222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                    c5905c.f23260Z = mo233B222222222;
                                                    mo233B222222222.mo298f(c4711s222222222);
                                                    sparseArray.put(c5905c.f23265d, c5905c);
                                                    c5906d2 = c5906d4;
                                                    break;
                                                } catch (ArrayIndexOutOfBoundsException unused5) {
                                                    runtimeException = null;
                                                }
                                                break;
                                            case '\b':
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] bArr7 = new byte[4];
                                                System.arraycopy(c5905c.m9770a(str29), 0, bArr7, 0, 4);
                                                singletonList = AbstractC8318Q.m13924t(bArr7);
                                                str30 = "application/dvbsubs";
                                                i10 = -1;
                                                i11 = -1;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i18222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r222222222.f18468a = Integer.toString(i17);
                                                c4709r222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r222222222.f18481n = i11;
                                                c4709r222222222.f18471d = c5905c.f23259Y;
                                                c4709r222222222.f18472e = i18222222222;
                                                c4709r222222222.f18483p = singletonList;
                                                c4709r222222222.f18477j = str12;
                                                c4709r222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s2222222222 = new C4711s(c4709r222222222);
                                                InterfaceC1724I mo233B2222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B2222222222;
                                                mo233B2222222222.mo298f(c4711s2222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case '\n':
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                C1733e m3817a = C1733e.m3817a(new C5642y(c5905c.m9770a(c5905c.f23264c)));
                                                c5905c.f23262a0 = m3817a.f6186b;
                                                ArrayList arrayList2 = m3817a.f6185a;
                                                str30 = "video/avc";
                                                str12 = m3817a.f6196l;
                                                singletonList = arrayList2;
                                                i10 = -1;
                                                i11 = -1;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i182222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r2222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map2222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r2222222222.f18468a = Integer.toString(i17);
                                                c4709r2222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r2222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r2222222222.f18481n = i11;
                                                c4709r2222222222.f18471d = c5905c.f23259Y;
                                                c4709r2222222222.f18472e = i182222222222;
                                                c4709r2222222222.f18483p = singletonList;
                                                c4709r2222222222.f18477j = str12;
                                                c4709r2222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s22222222222 = new C4711s(c4709r2222222222);
                                                InterfaceC1724I mo233B22222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B22222222222;
                                                mo233B22222222222.mo298f(c4711s22222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 11:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                singletonList = AbstractC8318Q.m13924t(c5905c.m9770a(str29));
                                                str30 = "application/vobsub";
                                                i10 = -1;
                                                i11 = -1;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i1822222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r22222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map22222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r22222222222.f18468a = Integer.toString(i17);
                                                c4709r22222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r22222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r22222222222.f18481n = i11;
                                                c4709r22222222222.f18471d = c5905c.f23259Y;
                                                c4709r22222222222.f18472e = i1822222222222;
                                                c4709r22222222222.f18483p = singletonList;
                                                c4709r22222222222.f18477j = str12;
                                                c4709r22222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s222222222222 = new C4711s(c4709r22222222222);
                                                InterfaceC1724I mo233B222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B222222222222;
                                                mo233B222222222222.mo298f(c4711s222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/vnd.dts.hd";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i18222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r222222222222.f18468a = Integer.toString(i17);
                                                c4709r222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r222222222222.f18481n = i11;
                                                c4709r222222222222.f18471d = c5905c.f23259Y;
                                                c4709r222222222222.f18472e = i18222222222222;
                                                c4709r222222222222.f18483p = singletonList;
                                                c4709r222222222222.f18477j = str12;
                                                c4709r222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s2222222222222 = new C4711s(c4709r222222222222);
                                                InterfaceC1724I mo233B2222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B2222222222222;
                                                mo233B2222222222222.mo298f(c4711s2222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                List singletonList2 = Collections.singletonList(c5905c.m9770a(str29));
                                                byte[] bArr8 = c5905c.f23273l;
                                                C1729a m3808r = AbstractC1730b.m3808r(new C1726K(bArr8.length, bArr8), false);
                                                c5905c.f23253S = m3808r.f6145b;
                                                c5905c.f23251Q = m3808r.f6146c;
                                                str30 = "audio/mp4a-latm";
                                                String str33 = m3808r.f6144a;
                                                singletonList = singletonList2;
                                                str12 = str33;
                                                i10 = -1;
                                                i11 = -1;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i182222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r2222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map2222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r2222222222222.f18468a = Integer.toString(i17);
                                                c4709r2222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r2222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r2222222222222.f18481n = i11;
                                                c4709r2222222222222.f18471d = c5905c.f23259Y;
                                                c4709r2222222222222.f18472e = i182222222222222;
                                                c4709r2222222222222.f18483p = singletonList;
                                                c4709r2222222222222.f18477j = str12;
                                                c4709r2222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s22222222222222 = new C4711s(c4709r2222222222222);
                                                InterfaceC1724I mo233B22222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B22222222222222;
                                                mo233B22222222222222.mo298f(c4711s22222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/ac3";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i1822222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r22222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map22222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r22222222222222.f18468a = Integer.toString(i17);
                                                c4709r22222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r22222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r22222222222222.f18481n = i11;
                                                c4709r22222222222222.f18471d = c5905c.f23259Y;
                                                c4709r22222222222222.f18472e = i1822222222222222;
                                                c4709r22222222222222.f18483p = singletonList;
                                                c4709r22222222222222.f18477j = str12;
                                                c4709r22222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s222222222222222 = new C4711s(c4709r22222222222222);
                                                InterfaceC1724I mo233B222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B222222222222222;
                                                mo233B222222222222222.mo298f(c4711s222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case AbstractC12295c.f51960e /* 15 */:
                                            case 21:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/vnd.dts";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i18222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r222222222222222.f18468a = Integer.toString(i17);
                                                c4709r222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r222222222222222.f18481n = i11;
                                                c4709r222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r222222222222222.f18472e = i18222222222222222;
                                                c4709r222222222222222.f18483p = singletonList;
                                                c4709r222222222222222.f18477j = str12;
                                                c4709r222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s2222222222222222 = new C4711s(c4709r222222222222222);
                                                InterfaceC1724I mo233B2222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B2222222222222222;
                                                mo233B2222222222222222.mo298f(c4711s2222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 16:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] bArr9 = c5905c.f23273l;
                                                m13924t = bArr9 == null ? null : AbstractC8318Q.m13924t(bArr9);
                                                str30 = "video/av01";
                                                singletonList = m13924t;
                                                i10 = -1;
                                                i11 = -1;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i182222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r2222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map2222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r2222222222222222.f18468a = Integer.toString(i17);
                                                c4709r2222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r2222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r2222222222222222.f18481n = i11;
                                                c4709r2222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r2222222222222222.f18472e = i182222222222222222;
                                                c4709r2222222222222222.f18483p = singletonList;
                                                c4709r2222222222222222.f18477j = str12;
                                                c4709r2222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s22222222222222222 = new C4711s(c4709r2222222222222222);
                                                InterfaceC1724I mo233B22222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B22222222222222222;
                                                mo233B22222222222222222.mo298f(c4711s22222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 17:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "video/x-vnd.on2.vp8";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i1822222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r22222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map22222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r22222222222222222.f18468a = Integer.toString(i17);
                                                c4709r22222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r22222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r22222222222222222.f18481n = i11;
                                                c4709r22222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r22222222222222222.f18472e = i1822222222222222222;
                                                c4709r22222222222222222.f18483p = singletonList;
                                                c4709r22222222222222222.f18477j = str12;
                                                c4709r22222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s222222222222222222 = new C4711s(c4709r22222222222222222);
                                                InterfaceC1724I mo233B222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B222222222222222222;
                                                mo233B222222222222222222.mo298f(c4711s222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 18:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] bArr10 = c5905c.f23273l;
                                                m13924t = bArr10 == null ? null : AbstractC8318Q.m13924t(bArr10);
                                                str30 = "video/x-vnd.on2.vp9";
                                                singletonList = m13924t;
                                                i10 = -1;
                                                i11 = -1;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i18222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r222222222222222222.f18481n = i11;
                                                c4709r222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r222222222222222222.f18472e = i18222222222222222222;
                                                c4709r222222222222222222.f18483p = singletonList;
                                                c4709r222222222222222222.f18477j = str12;
                                                c4709r222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s2222222222222222222 = new C4711s(c4709r222222222222222222);
                                                InterfaceC1724I mo233B2222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B2222222222222222222;
                                                mo233B2222222222222222222.mo298f(c4711s2222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 19:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "application/pgs";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i182222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r2222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map2222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r2222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r2222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r2222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r2222222222222222222.f18481n = i11;
                                                c4709r2222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r2222222222222222222.f18472e = i182222222222222222222;
                                                c4709r2222222222222222222.f18483p = singletonList;
                                                c4709r2222222222222222222.f18477j = str12;
                                                c4709r2222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s22222222222222222222 = new C4711s(c4709r2222222222222222222);
                                                InterfaceC1724I mo233B22222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B22222222222222222222;
                                                mo233B22222222222222222222.mo298f(c4711s22222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 20:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i1822222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r22222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map22222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r22222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r22222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r22222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r22222222222222222222.f18481n = i11;
                                                c4709r22222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r22222222222222222222.f18472e = i1822222222222222222222;
                                                c4709r22222222222222222222.f18483p = singletonList;
                                                c4709r22222222222222222222.f18477j = str12;
                                                c4709r22222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s222222222222222222222 = new C4711s(c4709r22222222222222222222);
                                                InterfaceC1724I mo233B222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B222222222222222222222;
                                                mo233B222222222222222222222.mo298f(c4711s222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 22:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                if (c5905c.f23252R == 32) {
                                                    str30 = "audio/raw";
                                                    i10 = 4;
                                                    i11 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c5905c.f23250P != null) {
                                                    }
                                                    int i18222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                    C4709r c4709r222222222222222222222 = new C4709r();
                                                    m7737l = AbstractC4668T.m7737l(str30);
                                                    str7 = str11;
                                                    Map map222222222222222222222 = f23293k0;
                                                    if (m7737l) {
                                                    }
                                                    str14 = c5905c.f23263b;
                                                    if (str14 != null) {
                                                    }
                                                    c4709r222222222222222222222.f18468a = Integer.toString(i17);
                                                    c4709r222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                    c4709r222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                    c4709r222222222222222222222.f18481n = i11;
                                                    c4709r222222222222222222222.f18471d = c5905c.f23259Y;
                                                    c4709r222222222222222222222.f18472e = i18222222222222222222222;
                                                    c4709r222222222222222222222.f18483p = singletonList;
                                                    c4709r222222222222222222222.f18477j = str12;
                                                    c4709r222222222222222222222.f18484q = c5905c.f23274m;
                                                    C4711s c4711s2222222222222222222222 = new C4711s(c4709r222222222222222222222);
                                                    InterfaceC1724I mo233B2222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                    c5905c.f23260Z = mo233B2222222222222222222222;
                                                    mo233B2222222222222222222222.mo298f(c4711s2222222222222222222222);
                                                    sparseArray.put(c5905c.f23265d, c5905c);
                                                    c5906d2 = c5906d4;
                                                    break;
                                                } else {
                                                    AbstractC5622e.m9364k("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + c5905c.f23252R + ". Setting mimeType to audio/x-unknown");
                                                    str30 = "audio/x-unknown";
                                                    i10 = -1;
                                                    i11 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c5905c.f23250P != null) {
                                                    }
                                                    int i182222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                    C4709r c4709r2222222222222222222222 = new C4709r();
                                                    m7737l = AbstractC4668T.m7737l(str30);
                                                    str7 = str11;
                                                    Map map2222222222222222222222 = f23293k0;
                                                    if (m7737l) {
                                                    }
                                                    str14 = c5905c.f23263b;
                                                    if (str14 != null) {
                                                    }
                                                    c4709r2222222222222222222222.f18468a = Integer.toString(i17);
                                                    c4709r2222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                    c4709r2222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                    c4709r2222222222222222222222.f18481n = i11;
                                                    c4709r2222222222222222222222.f18471d = c5905c.f23259Y;
                                                    c4709r2222222222222222222222.f18472e = i182222222222222222222222;
                                                    c4709r2222222222222222222222.f18483p = singletonList;
                                                    c4709r2222222222222222222222.f18477j = str12;
                                                    c4709r2222222222222222222222.f18484q = c5905c.f23274m;
                                                    C4711s c4711s22222222222222222222222 = new C4711s(c4709r2222222222222222222222);
                                                    InterfaceC1724I mo233B22222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                    c5905c.f23260Z = mo233B22222222222222222222222;
                                                    mo233B22222222222222222222222.mo298f(c4711s22222222222222222222222);
                                                    sparseArray.put(c5905c.f23265d, c5905c);
                                                    c5906d2 = c5906d4;
                                                }
                                                break;
                                            case 23:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                int i38 = c5905c.f23252R;
                                                if (i38 == 8) {
                                                    str30 = "audio/raw";
                                                    i10 = 3;
                                                    i11 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c5905c.f23250P != null) {
                                                    }
                                                    int i1822222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                    C4709r c4709r22222222222222222222222 = new C4709r();
                                                    m7737l = AbstractC4668T.m7737l(str30);
                                                    str7 = str11;
                                                    Map map22222222222222222222222 = f23293k0;
                                                    if (m7737l) {
                                                    }
                                                    str14 = c5905c.f23263b;
                                                    if (str14 != null) {
                                                    }
                                                    c4709r22222222222222222222222.f18468a = Integer.toString(i17);
                                                    c4709r22222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                    c4709r22222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                    c4709r22222222222222222222222.f18481n = i11;
                                                    c4709r22222222222222222222222.f18471d = c5905c.f23259Y;
                                                    c4709r22222222222222222222222.f18472e = i1822222222222222222222222;
                                                    c4709r22222222222222222222222.f18483p = singletonList;
                                                    c4709r22222222222222222222222.f18477j = str12;
                                                    c4709r22222222222222222222222.f18484q = c5905c.f23274m;
                                                    C4711s c4711s222222222222222222222222 = new C4711s(c4709r22222222222222222222222);
                                                    InterfaceC1724I mo233B222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                    c5905c.f23260Z = mo233B222222222222222222222222;
                                                    mo233B222222222222222222222222.mo298f(c4711s222222222222222222222222);
                                                    sparseArray.put(c5905c.f23265d, c5905c);
                                                    c5906d2 = c5906d4;
                                                    break;
                                                } else {
                                                    if (i38 == 16) {
                                                        i10 = 268435456;
                                                    } else if (i38 == 24) {
                                                        i10 = 1342177280;
                                                    } else if (i38 == 32) {
                                                        i10 = 1610612736;
                                                    } else {
                                                        AbstractC5622e.m9364k("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + c5905c.f23252R + ". Setting mimeType to audio/x-unknown");
                                                        str30 = "audio/x-unknown";
                                                        i10 = -1;
                                                        i11 = -1;
                                                        singletonList = null;
                                                        str12 = null;
                                                        if (c5905c.f23250P != null) {
                                                        }
                                                        int i18222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                        C4709r c4709r222222222222222222222222 = new C4709r();
                                                        m7737l = AbstractC4668T.m7737l(str30);
                                                        str7 = str11;
                                                        Map map222222222222222222222222 = f23293k0;
                                                        if (m7737l) {
                                                        }
                                                        str14 = c5905c.f23263b;
                                                        if (str14 != null) {
                                                        }
                                                        c4709r222222222222222222222222.f18468a = Integer.toString(i17);
                                                        c4709r222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                        c4709r222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                        c4709r222222222222222222222222.f18481n = i11;
                                                        c4709r222222222222222222222222.f18471d = c5905c.f23259Y;
                                                        c4709r222222222222222222222222.f18472e = i18222222222222222222222222;
                                                        c4709r222222222222222222222222.f18483p = singletonList;
                                                        c4709r222222222222222222222222.f18477j = str12;
                                                        c4709r222222222222222222222222.f18484q = c5905c.f23274m;
                                                        C4711s c4711s2222222222222222222222222 = new C4711s(c4709r222222222222222222222222);
                                                        InterfaceC1724I mo233B2222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                        c5905c.f23260Z = mo233B2222222222222222222222222;
                                                        mo233B2222222222222222222222222.mo298f(c4711s2222222222222222222222222);
                                                        sparseArray.put(c5905c.f23265d, c5905c);
                                                        c5906d2 = c5906d4;
                                                    }
                                                    str30 = "audio/raw";
                                                    i11 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c5905c.f23250P != null) {
                                                    }
                                                    int i182222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                    C4709r c4709r2222222222222222222222222 = new C4709r();
                                                    m7737l = AbstractC4668T.m7737l(str30);
                                                    str7 = str11;
                                                    Map map2222222222222222222222222 = f23293k0;
                                                    if (m7737l) {
                                                    }
                                                    str14 = c5905c.f23263b;
                                                    if (str14 != null) {
                                                    }
                                                    c4709r2222222222222222222222222.f18468a = Integer.toString(i17);
                                                    c4709r2222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                    c4709r2222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                    c4709r2222222222222222222222222.f18481n = i11;
                                                    c4709r2222222222222222222222222.f18471d = c5905c.f23259Y;
                                                    c4709r2222222222222222222222222.f18472e = i182222222222222222222222222;
                                                    c4709r2222222222222222222222222.f18483p = singletonList;
                                                    c4709r2222222222222222222222222.f18477j = str12;
                                                    c4709r2222222222222222222222222.f18484q = c5905c.f23274m;
                                                    C4711s c4711s22222222222222222222222222 = new C4711s(c4709r2222222222222222222222222);
                                                    InterfaceC1724I mo233B22222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                    c5905c.f23260Z = mo233B22222222222222222222222222;
                                                    mo233B22222222222222222222222222.mo298f(c4711s22222222222222222222222222);
                                                    sparseArray.put(c5905c.f23265d, c5905c);
                                                    c5906d2 = c5906d4;
                                                }
                                                break;
                                            case 24:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                int i39 = c5905c.f23252R;
                                                String str34 = AbstractC5617G.f22445a;
                                                i10 = AbstractC5617G.m9262G(i39, ByteOrder.LITTLE_ENDIAN);
                                                if (i10 == 0) {
                                                    AbstractC5622e.m9364k("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + c5905c.f23252R + ". Setting mimeType to audio/x-unknown");
                                                    str30 = "audio/x-unknown";
                                                    i10 = -1;
                                                    i11 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c5905c.f23250P != null) {
                                                    }
                                                    int i1822222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                    C4709r c4709r22222222222222222222222222 = new C4709r();
                                                    m7737l = AbstractC4668T.m7737l(str30);
                                                    str7 = str11;
                                                    Map map22222222222222222222222222 = f23293k0;
                                                    if (m7737l) {
                                                    }
                                                    str14 = c5905c.f23263b;
                                                    if (str14 != null) {
                                                    }
                                                    c4709r22222222222222222222222222.f18468a = Integer.toString(i17);
                                                    c4709r22222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                    c4709r22222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                    c4709r22222222222222222222222222.f18481n = i11;
                                                    c4709r22222222222222222222222222.f18471d = c5905c.f23259Y;
                                                    c4709r22222222222222222222222222.f18472e = i1822222222222222222222222222;
                                                    c4709r22222222222222222222222222.f18483p = singletonList;
                                                    c4709r22222222222222222222222222.f18477j = str12;
                                                    c4709r22222222222222222222222222.f18484q = c5905c.f23274m;
                                                    C4711s c4711s222222222222222222222222222 = new C4711s(c4709r22222222222222222222222222);
                                                    InterfaceC1724I mo233B222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                    c5905c.f23260Z = mo233B222222222222222222222222222;
                                                    mo233B222222222222222222222222222.mo298f(c4711s222222222222222222222222222);
                                                    sparseArray.put(c5905c.f23265d, c5905c);
                                                    c5906d2 = c5906d4;
                                                    break;
                                                }
                                                str30 = "audio/raw";
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i18222222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r222222222222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map222222222222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r222222222222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r222222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r222222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r222222222222222222222222222.f18481n = i11;
                                                c4709r222222222222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r222222222222222222222222222.f18472e = i18222222222222222222222222222;
                                                c4709r222222222222222222222222222.f18483p = singletonList;
                                                c4709r222222222222222222222222222.f18477j = str12;
                                                c4709r222222222222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s2222222222222222222222222222 = new C4711s(c4709r222222222222222222222222222);
                                                InterfaceC1724I mo233B2222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B2222222222222222222222222222;
                                                mo233B2222222222222222222222222222.mo298f(c4711s2222222222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 25:
                                            case 26:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                singletonList = AbstractC8318Q.m13925u(f23289g0, c5905c.m9770a(str29));
                                                str30 = "text/x-ssa";
                                                i10 = -1;
                                                i11 = -1;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i182222222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r2222222222222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map2222222222222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r2222222222222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r2222222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r2222222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r2222222222222222222222222222.f18481n = i11;
                                                c4709r2222222222222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r2222222222222222222222222222.f18472e = i182222222222222222222222222222;
                                                c4709r2222222222222222222222222222.f18483p = singletonList;
                                                c4709r2222222222222222222222222222.f18477j = str12;
                                                c4709r2222222222222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s22222222222222222222222222222 = new C4711s(c4709r2222222222222222222222222222);
                                                InterfaceC1724I mo233B22222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B22222222222222222222222222222;
                                                mo233B22222222222222222222222222222.mo298f(c4711s22222222222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 27:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                C1752x m3836a = C1752x.m3836a(new C5642y(c5905c.m9770a(c5905c.f23264c)), false, null);
                                                c5905c.f23262a0 = m3836a.f6259b;
                                                str30 = "video/hevc";
                                                List list = m3836a.f6258a;
                                                str12 = m3836a.f6271n;
                                                singletonList = list;
                                                i10 = -1;
                                                i11 = -1;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i1822222222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r22222222222222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map22222222222222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r22222222222222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r22222222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r22222222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r22222222222222222222222222222.f18481n = i11;
                                                c4709r22222222222222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r22222222222222222222222222222.f18472e = i1822222222222222222222222222222;
                                                c4709r22222222222222222222222222222.f18483p = singletonList;
                                                c4709r22222222222222222222222222222.f18477j = str12;
                                                c4709r22222222222222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s222222222222222222222222222222 = new C4711s(c4709r22222222222222222222222222222);
                                                InterfaceC1724I mo233B222222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B222222222222222222222222222222;
                                                mo233B222222222222222222222222222222.mo298f(c4711s222222222222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 28:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "text/vtt";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i18222222222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r222222222222222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map222222222222222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r222222222222222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r222222222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r222222222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r222222222222222222222222222222.f18481n = i11;
                                                c4709r222222222222222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r222222222222222222222222222222.f18472e = i18222222222222222222222222222222;
                                                c4709r222222222222222222222222222222.f18483p = singletonList;
                                                c4709r222222222222222222222222222222.f18477j = str12;
                                                c4709r222222222222222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s2222222222222222222222222222222 = new C4711s(c4709r222222222222222222222222222222);
                                                InterfaceC1724I mo233B2222222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B2222222222222222222222222222222;
                                                mo233B2222222222222222222222222222222.mo298f(c4711s2222222222222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 29:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "application/x-subrip";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i182222222222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r2222222222222222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map2222222222222222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r2222222222222222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r2222222222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r2222222222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r2222222222222222222222222222222.f18481n = i11;
                                                c4709r2222222222222222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r2222222222222222222222222222222.f18472e = i182222222222222222222222222222222;
                                                c4709r2222222222222222222222222222222.f18483p = singletonList;
                                                c4709r2222222222222222222222222222222.f18477j = str12;
                                                c4709r2222222222222222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s22222222222222222222222222222222 = new C4711s(c4709r2222222222222222222222222222222);
                                                InterfaceC1724I mo233B22222222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B22222222222222222222222222222222;
                                                mo233B22222222222222222222222222222222.mo298f(c4711s22222222222222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 30:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "video/mpeg2";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i1822222222222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r22222222222222222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map22222222222222222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r22222222222222222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r22222222222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r22222222222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r22222222222222222222222222222222.f18481n = i11;
                                                c4709r22222222222222222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r22222222222222222222222222222222.f18472e = i1822222222222222222222222222222222;
                                                c4709r22222222222222222222222222222222.f18483p = singletonList;
                                                c4709r22222222222222222222222222222222.f18477j = str12;
                                                c4709r22222222222222222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s222222222222222222222222222222222 = new C4711s(c4709r22222222222222222222222222222222);
                                                InterfaceC1724I mo233B222222222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B222222222222222222222222222222222;
                                                mo233B222222222222222222222222222222222.mo298f(c4711s222222222222222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case 31:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/eac3";
                                                i10 = -1;
                                                i11 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i18222222222222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r222222222222222222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map222222222222222222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r222222222222222222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r222222222222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r222222222222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r222222222222222222222222222222222.f18481n = i11;
                                                c4709r222222222222222222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r222222222222222222222222222222222.f18472e = i18222222222222222222222222222222222;
                                                c4709r222222222222222222222222222222222.f18483p = singletonList;
                                                c4709r222222222222222222222222222222222.f18477j = str12;
                                                c4709r222222222222222222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s2222222222222222222222222222222222 = new C4711s(c4709r222222222222222222222222222222222);
                                                InterfaceC1724I mo233B2222222222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B2222222222222222222222222222222222;
                                                mo233B2222222222222222222222222222222222.mo298f(c4711s2222222222222222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case ' ':
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                m13924t = Collections.singletonList(c5905c.m9770a(str29));
                                                str30 = "audio/flac";
                                                singletonList = m13924t;
                                                i10 = -1;
                                                i11 = -1;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i182222222222222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r2222222222222222222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map2222222222222222222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r2222222222222222222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r2222222222222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r2222222222222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r2222222222222222222222222222222222.f18481n = i11;
                                                c4709r2222222222222222222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r2222222222222222222222222222222222.f18472e = i182222222222222222222222222222222222;
                                                c4709r2222222222222222222222222222222222.f18483p = singletonList;
                                                c4709r2222222222222222222222222222222222.f18477j = str12;
                                                c4709r2222222222222222222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s22222222222222222222222222222222222 = new C4711s(c4709r2222222222222222222222222222222222);
                                                InterfaceC1724I mo233B22222222222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B22222222222222222222222222222222222;
                                                mo233B22222222222222222222222222222222222.mo298f(c4711s22222222222222222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            case '!':
                                                ArrayList arrayList3 = new ArrayList(3);
                                                arrayList3.add(c5905c.m9770a(c5905c.f23264c));
                                                ByteBuffer allocate = ByteBuffer.allocate(8);
                                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                                str6 = str18;
                                                str5 = str19;
                                                arrayList3.add(allocate.order(byteOrder).putLong(c5905c.f23254T).array());
                                                str11 = str20;
                                                arrayList3.add(ByteBuffer.allocate(8).order(byteOrder).putLong(c5905c.f23255U).array());
                                                str30 = "audio/opus";
                                                singletonList = arrayList3;
                                                i10 = -1;
                                                i11 = 5760;
                                                str12 = null;
                                                if (c5905c.f23250P != null) {
                                                }
                                                int i1822222222222222222222222222222222222 = (c5905c.f23258X ? 1 : 0) | (!c5905c.f23257W ? 2 : 0);
                                                C4709r c4709r22222222222222222222222222222222222 = new C4709r();
                                                m7737l = AbstractC4668T.m7737l(str30);
                                                str7 = str11;
                                                Map map22222222222222222222222222222222222 = f23293k0;
                                                if (m7737l) {
                                                }
                                                str14 = c5905c.f23263b;
                                                if (str14 != null) {
                                                }
                                                c4709r22222222222222222222222222222222222.f18468a = Integer.toString(i17);
                                                c4709r22222222222222222222222222222222222.f18479l = AbstractC4668T.m7742q(c5905c.f23261a ? "video/webm" : "video/x-matroska");
                                                c4709r22222222222222222222222222222222222.f18480m = AbstractC4668T.m7742q(str30);
                                                c4709r22222222222222222222222222222222222.f18481n = i11;
                                                c4709r22222222222222222222222222222222222.f18471d = c5905c.f23259Y;
                                                c4709r22222222222222222222222222222222222.f18472e = i1822222222222222222222222222222222222;
                                                c4709r22222222222222222222222222222222222.f18483p = singletonList;
                                                c4709r22222222222222222222222222222222222.f18477j = str12;
                                                c4709r22222222222222222222222222222222222.f18484q = c5905c.f23274m;
                                                C4711s c4711s222222222222222222222222222222222222 = new C4711s(c4709r22222222222222222222222222222222222);
                                                InterfaceC1724I mo233B222222222222222222222222222222222222 = interfaceC1745q.mo233B(c5905c.f23265d, i12);
                                                c5905c.f23260Z = mo233B222222222222222222222222222222222222;
                                                mo233B222222222222222222222222222222222222.mo298f(c4711s222222222222222222222222222222222222);
                                                sparseArray.put(c5905c.f23265d, c5905c);
                                                c5906d2 = c5906d4;
                                                break;
                                            default:
                                                throw C4670V.m7743a(null, "Unrecognized codec identifier.");
                                        }
                                    default:
                                        str6 = str18;
                                        str5 = str19;
                                        str7 = str20;
                                        str9 = str10;
                                        c5906d2 = c5906d4;
                                        break;
                                }
                                c5906d2.f23348x = null;
                            } else {
                                if (i16 == 19899) {
                                    str15 = str21;
                                    str16 = str22;
                                    str17 = str23;
                                    int i40 = c5906d4.f23350z;
                                    if (i40 != -1) {
                                        long j8 = c5906d4.f23294A;
                                        if (j8 != -1) {
                                            if (i40 == 475249515) {
                                                c5906d4.f23296C = j8;
                                                str5 = str19;
                                                str2 = str25;
                                                str3 = str17;
                                                str = str15;
                                                str4 = str16;
                                                str6 = str18;
                                                str7 = str20;
                                            }
                                            str5 = str19;
                                            str3 = str17;
                                            str = str15;
                                            str4 = str16;
                                            str6 = str18;
                                            str7 = str20;
                                            str9 = str25;
                                        }
                                    }
                                    throw C4670V.m7743a(null, "Mandatory element SeekID or SeekPosition not found");
                                }
                                if (i16 != 25152) {
                                    if (i16 != 28032) {
                                        if (i16 == 357149030) {
                                            str15 = str21;
                                            str16 = str22;
                                            str17 = str23;
                                            if (c5906d4.f23344t == -9223372036854775807L) {
                                                c5906d4.f23344t = 1000000L;
                                            }
                                            long j9 = c5906d4.f23345u;
                                            if (j9 != -9223372036854775807L) {
                                                c5906d4.f23346v = c5906d4.m9777n(j9);
                                            }
                                        } else if (i16 == 374648427) {
                                            str15 = str21;
                                            str16 = str22;
                                            str17 = str23;
                                            if (sparseArray.size() == 0) {
                                                throw C4670V.m7743a(null, "No valid tracks were found");
                                            }
                                            c5906d4.f23329e0.mo243i();
                                        } else if (i16 != 475249515) {
                                            str6 = str18;
                                            str5 = str19;
                                            str7 = str20;
                                            str3 = str23;
                                            str9 = str25;
                                            str4 = str22;
                                            str = str21;
                                        } else {
                                            if (c5906d4.f23349y) {
                                                str15 = str21;
                                                str16 = str22;
                                                str17 = str23;
                                            } else {
                                                InterfaceC1745q interfaceC1745q2 = c5906d4.f23329e0;
                                                C0428b c0428b = c5906d4.f23299F;
                                                C0428b c0428b2 = c5906d4.f23300G;
                                                if (c5906d4.f23343s == -1 || c5906d4.f23346v == -9223372036854775807L || c0428b == null || (i15 = c0428b.f1522a) == 0 || c0428b2 == null || c0428b2.f1522a != i15) {
                                                    str15 = str21;
                                                    str16 = str22;
                                                    str17 = str23;
                                                    c1748t = new C1748t(c5906d4.f23346v);
                                                } else {
                                                    int[] iArr = new int[i15];
                                                    long[] jArr = new long[i15];
                                                    long[] jArr2 = new long[i15];
                                                    long[] jArr3 = new long[i15];
                                                    str17 = str23;
                                                    int i41 = 0;
                                                    while (i41 < i15) {
                                                        jArr3[i41] = c0428b.m1016f(i41);
                                                        jArr[i41] = c0428b2.m1016f(i41) + c5906d4.f23343s;
                                                        i41++;
                                                        c0428b = c0428b;
                                                        i15 = i15;
                                                    }
                                                    int i42 = i15;
                                                    int i43 = 0;
                                                    while (true) {
                                                        int i44 = i42 - 1;
                                                        if (i43 < i44) {
                                                            int i45 = i43 + 1;
                                                            iArr[i43] = (int) (jArr[i45] - jArr[i43]);
                                                            jArr2[i43] = jArr3[i45] - jArr3[i43];
                                                            i43 = i45;
                                                        } else {
                                                            int i46 = i44;
                                                            while (true) {
                                                                if (i46 > 0) {
                                                                    str15 = str21;
                                                                    str16 = str22;
                                                                    if (jArr3[i46] > c5906d4.f23346v) {
                                                                        i46--;
                                                                        str21 = str15;
                                                                        str22 = str16;
                                                                    }
                                                                } else {
                                                                    str15 = str21;
                                                                    str16 = str22;
                                                                }
                                                            }
                                                            iArr[i46] = (int) ((c5906d4.f23343s + c5906d4.f23342r) - jArr[i46]);
                                                            jArr2[i46] = c5906d4.f23346v - jArr3[i46];
                                                            if (i46 < i44) {
                                                                AbstractC5622e.m9364k("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
                                                                int i47 = i46 + 1;
                                                                iArr = Arrays.copyOf(iArr, i47);
                                                                jArr = Arrays.copyOf(jArr, i47);
                                                                jArr2 = Arrays.copyOf(jArr2, i47);
                                                                jArr3 = Arrays.copyOf(jArr3, i47);
                                                            }
                                                            c1748t = new C1739k(iArr, jArr, jArr2, jArr3);
                                                        }
                                                    }
                                                }
                                                interfaceC1745q2.mo239K(c1748t);
                                                c5906d4.f23349y = true;
                                            }
                                            c5906d4.f23299F = null;
                                            c5906d4.f23300G = null;
                                        }
                                        str5 = str19;
                                        str2 = str25;
                                        str3 = str17;
                                        str = str15;
                                        str4 = str16;
                                        str6 = str18;
                                        str7 = str20;
                                    } else {
                                        str15 = str21;
                                        str16 = str22;
                                        str17 = str23;
                                        c5906d4.m9773e(i16);
                                        C5905c c5905c2 = c5906d4.f23348x;
                                        if (c5905c2.f23270i && c5905c2.f23271j != null) {
                                            throw C4670V.m7743a(null, "Combining encryption and compression is not supported");
                                        }
                                    }
                                    str5 = str19;
                                    str3 = str17;
                                    str = str15;
                                    str4 = str16;
                                    str6 = str18;
                                    str7 = str20;
                                    str9 = str25;
                                } else {
                                    str15 = str21;
                                    str16 = str22;
                                    str17 = str23;
                                    c5906d4.m9773e(i16);
                                    C5905c c5905c3 = c5906d4.f23348x;
                                    if (c5905c3.f23270i) {
                                        C1723H c1723h = c5905c3.f23272k;
                                        if (c1723h == null) {
                                            throw C4670V.m7743a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                        }
                                        c5905c3.f23274m = new C4701n(new C4699m(AbstractC4687g.f18334a, null, "video/webm", c1723h.f6125b));
                                        str5 = str19;
                                        str2 = str25;
                                        str3 = str17;
                                        str = str15;
                                        str4 = str16;
                                        str6 = str18;
                                        str7 = str20;
                                    }
                                    str5 = str19;
                                    str3 = str17;
                                    str = str15;
                                    str4 = str16;
                                    str6 = str18;
                                    str7 = str20;
                                    str9 = str25;
                                }
                            }
                            str2 = str9;
                        } else {
                            str6 = str18;
                            str5 = str19;
                            str7 = str20;
                            str3 = str23;
                            str9 = str25;
                            str4 = str22;
                            str = str21;
                            if (c5906d4.f23303J == 2) {
                                C5905c c5905c4 = (C5905c) sparseArray.get(c5906d4.f23309P);
                                c5905c4.f23260Z.getClass();
                                if (c5906d4.f23314U > 0) {
                                    str2 = str9;
                                    if (str2.equals(c5905c4.f23264c)) {
                                        byte[] array = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(c5906d4.f23314U).array();
                                        C5642y c5642y3 = c5906d4.f23340p;
                                        c5642y3.getClass();
                                        c5642y3.m9406L(array.length, array);
                                    }
                                } else {
                                    str2 = str9;
                                }
                                int i48 = 0;
                                for (int i49 = 0; i49 < c5906d4.f23307N; i49++) {
                                    i48 += c5906d4.f23308O[i49];
                                }
                                int i50 = 0;
                                while (i50 < c5906d4.f23307N) {
                                    long j10 = c5906d4.f23304K + ((c5905c4.f23267f * i50) / 1000);
                                    int i51 = c5906d4.f23311R;
                                    if (i50 != 0 || c5906d4.f23313T) {
                                        i9 = 1;
                                    } else {
                                        i9 = 1;
                                        i51 |= 1;
                                    }
                                    int i52 = i51;
                                    int i53 = c5906d4.f23308O[i50];
                                    int i54 = i48 - i53;
                                    c5906d4.m9774g(c5905c4, j10, i52, i53, i54);
                                    i50 += i9;
                                    i48 = i54;
                                }
                                c5906d4.f23303J = 0;
                            }
                            str2 = str9;
                        }
                    } else {
                        str3 = str23;
                        str4 = str22;
                        str = str21;
                        str2 = str25;
                    }
                } else {
                    String str35 = str22;
                    str = str21;
                    str2 = str24;
                    str3 = str23;
                    str4 = str35;
                    z8 = true;
                }
                str6 = str18;
                str5 = str19;
                str7 = str20;
                ?? r22 = 0;
                int i55 = c5904b.f23232e;
                C5907e c5907e = c5904b.f23230c;
                if (i55 == 0) {
                    C1740l c1740l = (C1740l) interfaceC1744p;
                    int i56 = 4;
                    long m9782c = c5907e.m9782c(c1740l, z8, false, 4);
                    if (m9782c == -2) {
                        c1740l.f6226r = 0;
                        while (true) {
                            byte[] bArr11 = c5904b.f23228a;
                            r42 = (C1740l) interfaceC1744p;
                            r42.mo1735F(bArr11, r22, i56, r22);
                            m9781b = C5907e.m9781b(bArr11[r22]);
                            if (m9781b != -1 && m9781b <= i56) {
                                m9780a = (int) C5907e.m9780a(m9781b, r22, bArr11);
                                ((C5906d) c5904b.f23231d.f20878n).getClass();
                                if (m9780a == 357149030 || m9780a == 524531317 || m9780a == 475249515 || m9780a == 374648427) {
                                }
                            }
                            r42.m3824f(1, false);
                            r22 = 0;
                            i56 = 4;
                        }
                        r42.m3824f(m9781b, false);
                        m9782c = m9780a;
                    }
                    z8 = true;
                    if (m9782c == -1) {
                        z9 = false;
                    } else {
                        c5904b.f23233f = (int) m9782c;
                        c5904b.f23232e = 1;
                    }
                }
                if (c5904b.f23232e == z8) {
                    c5904b.f23234g = c5907e.m9782c((C1740l) interfaceC1744p, false, z8, 8);
                    c5904b.f23232e = 2;
                }
                C5179E c5179e2 = c5904b.f23231d;
                int i57 = c5904b.f23233f;
                ((C5906d) c5179e2.f20878n).getClass();
                switch (i57) {
                    case 131:
                    case 136:
                    case 155:
                    case 159:
                    case 176:
                    case 179:
                    case 186:
                    case 215:
                    case 231:
                    case 238:
                    case 241:
                    case 251:
                    case 16871:
                    case 16980:
                    case 17029:
                    case 17143:
                    case 18401:
                    case 18408:
                    case 20529:
                    case 20530:
                    case 21420:
                    case 21432:
                    case 21680:
                    case 21682:
                    case 21690:
                    case 21930:
                    case 21938:
                    case 21945:
                    case 21946:
                    case 21947:
                    case 21948:
                    case 21949:
                    case 21998:
                    case 22186:
                    case 22203:
                    case 25188:
                    case 30114:
                    case 30321:
                    case 2352003:
                    case 2807729:
                        i8 = 2;
                        break;
                    case 134:
                    case 17026:
                    case 21358:
                    case 2274716:
                        i8 = 3;
                        break;
                    case 160:
                    case 166:
                    case 174:
                    case 183:
                    case 187:
                    case 224:
                    case 225:
                    case 16868:
                    case 18407:
                    case 19899:
                    case 20532:
                    case 20533:
                    case 21936:
                    case 21968:
                    case 25152:
                    case 28032:
                    case 30113:
                    case 30320:
                    case 290298740:
                    case 357149030:
                    case 374648427:
                    case 408125543:
                    case 440786851:
                    case 475249515:
                    case 524531317:
                        i8 = 1;
                        break;
                    case 161:
                    case 163:
                    case 165:
                    case 16877:
                    case 16981:
                    case 18402:
                    case 21419:
                    case 25506:
                    case 30322:
                        i8 = 4;
                        break;
                    case 181:
                    case 17545:
                    case 21969:
                    case 21970:
                    case 21971:
                    case 21972:
                    case 21973:
                    case 21974:
                    case 21975:
                    case 21976:
                    case 21977:
                    case 21978:
                    case 30323:
                    case 30324:
                    case 30325:
                        i8 = 5;
                        break;
                    default:
                        i8 = 0;
                        break;
                }
                if (i8 == 0) {
                    ((C1740l) interfaceC1744p).m3824f((int) c5904b.f23234g, false);
                    c5904b.f23232e = 0;
                    String str36 = str3;
                    str24 = str2;
                    str21 = str;
                    str22 = str4;
                    str23 = str36;
                    str20 = str7;
                    str18 = str6;
                    str19 = str5;
                } else if (i8 == 1) {
                    long j11 = ((C1740l) interfaceC1744p).f6224p;
                    arrayDeque.push(new C5903a(c5904b.f23233f, c5904b.f23234g + j11));
                    c5904b.f23231d.m8670y(c5904b.f23233f, j11, c5904b.f23234g);
                    c5904b.f23232e = 0;
                } else if (i8 == 2) {
                    long j12 = c5904b.f23234g;
                    if (j12 > 8) {
                        throw C4670V.m7743a(null, "Invalid integer size: " + c5904b.f23234g);
                    }
                    c5904b.f23231d.m8666r(c5904b.f23233f, c5904b.m9769a((C1740l) interfaceC1744p, (int) j12));
                    c5904b.f23232e = 0;
                } else if (i8 == 3) {
                    long j13 = c5904b.f23234g;
                    if (j13 > 2147483647L) {
                        throw C4670V.m7743a(null, "String element size: " + c5904b.f23234g);
                    }
                    C5179E c5179e3 = c5904b.f23231d;
                    int i58 = c5904b.f23233f;
                    int i59 = (int) j13;
                    if (i59 == 0) {
                        str8 = "";
                    } else {
                        byte[] bArr12 = new byte[i59];
                        ((C1740l) interfaceC1744p).mo1759m(bArr12, 0, i59, false);
                        while (i59 > 0 && bArr12[i59 - 1] == 0) {
                            i59--;
                        }
                        str8 = new String(bArr12, 0, i59);
                    }
                    C5906d c5906d5 = (C5906d) c5179e3.f20878n;
                    c5906d5.getClass();
                    if (i58 == 134) {
                        c5906d5.m9773e(i58);
                        c5906d5.f23348x.f23264c = str8;
                    } else if (i58 == 17026) {
                        if (!"webm".equals(str8) && !"matroska".equals(str8)) {
                            throw C4670V.m7743a(null, "DocType " + str8 + " not supported");
                        }
                        c5906d5.f23347w = str8.equals("webm");
                    } else if (i58 == 21358) {
                        c5906d5.m9773e(i58);
                        c5906d5.f23348x.f23263b = str8;
                    } else if (i58 == 2274716) {
                        c5906d5.m9773e(i58);
                        c5906d5.f23348x.f23259Y = str8;
                    }
                    c5904b.f23232e = 0;
                } else if (i8 == 4) {
                    c5904b.f23231d.m8660h(c5904b.f23233f, (int) c5904b.f23234g, (C1740l) interfaceC1744p);
                    c5904b.f23232e = 0;
                } else {
                    if (i8 != 5) {
                        throw C4670V.m7743a(null, "Invalid element type " + i8);
                    }
                    long j14 = c5904b.f23234g;
                    if (j14 != 4 && j14 != 8) {
                        throw C4670V.m7743a(null, "Invalid float size: " + c5904b.f23234g);
                    }
                    C5179E c5179e4 = c5904b.f23231d;
                    int i60 = c5904b.f23233f;
                    int i61 = (int) j14;
                    double intBitsToFloat = i61 == 4 ? Float.intBitsToFloat((int) r10) : Double.longBitsToDouble(c5904b.m9769a((C1740l) interfaceC1744p, i61));
                    C5906d c5906d6 = (C5906d) c5179e4.f20878n;
                    if (i60 == 181) {
                        c5906d6.m9773e(i60);
                        c5906d6.f23348x.f23253S = (int) intBitsToFloat;
                    } else if (i60 != 17545) {
                        switch (i60) {
                            case 21969:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23240F = (float) intBitsToFloat;
                                break;
                            case 21970:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23241G = (float) intBitsToFloat;
                                break;
                            case 21971:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23242H = (float) intBitsToFloat;
                                break;
                            case 21972:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23243I = (float) intBitsToFloat;
                                break;
                            case 21973:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23244J = (float) intBitsToFloat;
                                break;
                            case 21974:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23245K = (float) intBitsToFloat;
                                break;
                            case 21975:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23246L = (float) intBitsToFloat;
                                break;
                            case 21976:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23247M = (float) intBitsToFloat;
                                break;
                            case 21977:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23248N = (float) intBitsToFloat;
                                break;
                            case 21978:
                                c5906d6.m9773e(i60);
                                c5906d6.f23348x.f23249O = (float) intBitsToFloat;
                                break;
                            default:
                                switch (i60) {
                                    case 30323:
                                        c5906d6.m9773e(i60);
                                        c5906d6.f23348x.f23282u = (float) intBitsToFloat;
                                        break;
                                    case 30324:
                                        c5906d6.m9773e(i60);
                                        c5906d6.f23348x.f23283v = (float) intBitsToFloat;
                                        break;
                                    case 30325:
                                        c5906d6.m9773e(i60);
                                        c5906d6.f23348x.f23284w = (float) intBitsToFloat;
                                        break;
                                    default:
                                        c5906d6.getClass();
                                        break;
                                }
                        }
                    } else {
                        c5906d6.f23345u = (long) intBitsToFloat;
                    }
                    c5904b.f23232e = 0;
                }
            }
            z9 = true;
            if (z9) {
                long j15 = ((C1740l) interfaceC1744p).f6224p;
                c5906d = this;
                if (c5906d.f23295B) {
                    c5906d.f23297D = j15;
                    c1747s.f6238a = c5906d.f23296C;
                    c5906d.f23295B = false;
                    return 1;
                }
                if (c5906d.f23349y) {
                    long j16 = c5906d.f23297D;
                    if (j16 != -1) {
                        c1747s.f6238a = j16;
                        c5906d.f23297D = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            } else {
                c5906d = this;
            }
            String str37 = str3;
            str24 = str2;
            str21 = str;
            str22 = str4;
            str23 = str37;
            c5906d3 = c5906d;
            str20 = str7;
            str18 = str6;
            str19 = str5;
        }
        C5906d c5906d7 = c5906d3;
        if (z9) {
            return 0;
        }
        int i62 = 0;
        while (true) {
            SparseArray sparseArray2 = c5906d7.f23324c;
            if (i62 >= sparseArray2.size()) {
                return -1;
            }
            C5905c c5905c5 = (C5905c) sparseArray2.valueAt(i62);
            c5905c5.f23260Z.getClass();
            C1725J c1725j = c5905c5.f23256V;
            if (c1725j != null) {
                c1725j.m3765a(c5905c5.f23260Z, c5905c5.f23272k);
            }
            i62++;
        }
    }

    /* renamed from: n */
    public final long m9777n(long j8) {
        long j9 = this.f23344t;
        if (j9 == -9223372036854775807L) {
            throw C4670V.m7743a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        String str = AbstractC5617G.f22445a;
        return AbstractC5617G.m9293f0(j8, j9, 1000L, RoundingMode.DOWN);
    }

    /* renamed from: o */
    public final int m9778o(C1740l c1740l, C5905c c5905c, int i8, boolean z8) {
        int mo293a;
        int mo293a2;
        int i9;
        if ("S_TEXT/UTF8".equals(c5905c.f23264c)) {
            m9779p(c1740l, f23288f0, i8);
            int i10 = this.f23316W;
            m9776l();
            return i10;
        }
        if ("S_TEXT/ASS".equals(c5905c.f23264c) || "S_TEXT/SSA".equals(c5905c.f23264c)) {
            m9779p(c1740l, f23290h0, i8);
            int i11 = this.f23316W;
            m9776l();
            return i11;
        }
        if ("S_TEXT/WEBVTT".equals(c5905c.f23264c)) {
            m9779p(c1740l, f23291i0, i8);
            int i12 = this.f23316W;
            m9776l();
            return i12;
        }
        InterfaceC1724I interfaceC1724I = c5905c.f23260Z;
        boolean z9 = this.f23318Y;
        C5642y c5642y = this.f23336l;
        if (!z9) {
            boolean z10 = c5905c.f23270i;
            C5642y c5642y2 = this.f23333i;
            if (z10) {
                this.f23311R &= -1073741825;
                if (!this.f23319Z) {
                    c1740l.mo1759m(c5642y2.f22535a, 0, 1, false);
                    this.f23315V++;
                    byte b8 = c5642y2.f22535a[0];
                    if ((b8 & 128) == 128) {
                        throw C4670V.m7743a(null, "Extension bit is set in signal byte");
                    }
                    this.f23325c0 = b8;
                    this.f23319Z = true;
                }
                byte b9 = this.f23325c0;
                if ((b9 & 1) == 1) {
                    boolean z11 = (b9 & 2) == 2;
                    this.f23311R |= 1073741824;
                    if (!this.f23327d0) {
                        C5642y c5642y3 = this.f23338n;
                        c1740l.mo1759m(c5642y3.f22535a, 0, 8, false);
                        this.f23315V += 8;
                        this.f23327d0 = true;
                        c5642y2.f22535a[0] = (byte) ((z11 ? 128 : 0) | 8);
                        c5642y2.m9408N(0);
                        interfaceC1724I.mo295c(c5642y2, 1, 1);
                        this.f23316W++;
                        c5642y3.m9408N(0);
                        interfaceC1724I.mo295c(c5642y3, 8, 1);
                        this.f23316W += 8;
                    }
                    if (z11) {
                        if (!this.f23321a0) {
                            c1740l.mo1759m(c5642y2.f22535a, 0, 1, false);
                            this.f23315V++;
                            c5642y2.m9408N(0);
                            this.f23323b0 = c5642y2.m9396B();
                            this.f23321a0 = true;
                        }
                        int i13 = this.f23323b0 * 4;
                        c5642y2.m9405K(i13);
                        c1740l.mo1759m(c5642y2.f22535a, 0, i13, false);
                        this.f23315V += i13;
                        short s7 = (short) ((this.f23323b0 / 2) + 1);
                        int i14 = (s7 * 6) + 2;
                        ByteBuffer byteBuffer = this.f23341q;
                        if (byteBuffer == null || byteBuffer.capacity() < i14) {
                            this.f23341q = ByteBuffer.allocate(i14);
                        }
                        this.f23341q.position(0);
                        this.f23341q.putShort(s7);
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            i9 = this.f23323b0;
                            if (i15 >= i9) {
                                break;
                            }
                            int m9400F = c5642y2.m9400F();
                            if (i15 % 2 == 0) {
                                this.f23341q.putShort((short) (m9400F - i16));
                            } else {
                                this.f23341q.putInt(m9400F - i16);
                            }
                            i15++;
                            i16 = m9400F;
                        }
                        int i17 = (i8 - this.f23315V) - i16;
                        if (i9 % 2 == 1) {
                            this.f23341q.putInt(i17);
                        } else {
                            this.f23341q.putShort((short) i17);
                            this.f23341q.putInt(0);
                        }
                        byte[] array = this.f23341q.array();
                        C5642y c5642y4 = this.f23339o;
                        c5642y4.m9406L(i14, array);
                        interfaceC1724I.mo295c(c5642y4, i14, 1);
                        this.f23316W += i14;
                    }
                }
            } else {
                byte[] bArr = c5905c.f23271j;
                if (bArr != null) {
                    c5642y.m9406L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(c5905c.f23264c) ? z8 : c5905c.f23268g > 0) {
                this.f23311R |= 268435456;
                this.f23340p.m9405K(0);
                int i18 = (c5642y.f22537c + i8) - this.f23315V;
                c5642y2.m9405K(4);
                byte[] bArr2 = c5642y2.f22535a;
                bArr2[0] = (byte) ((i18 >> 24) & 255);
                bArr2[1] = (byte) ((i18 >> 16) & 255);
                bArr2[2] = (byte) ((i18 >> 8) & 255);
                bArr2[3] = (byte) (i18 & 255);
                interfaceC1724I.mo295c(c5642y2, 4, 2);
                this.f23316W += 4;
            }
            this.f23318Y = true;
        }
        int i19 = i8 + c5642y.f22537c;
        if (!"V_MPEG4/ISO/AVC".equals(c5905c.f23264c) && !"V_MPEGH/ISO/HEVC".equals(c5905c.f23264c)) {
            if (c5905c.f23256V != null) {
                AbstractC3489c.m6426F(c5642y.f22537c == 0);
                c5905c.f23256V.m3767c(c1740l);
            }
            while (true) {
                int i20 = this.f23315V;
                if (i20 >= i19) {
                    break;
                }
                int i21 = i19 - i20;
                int m9410a = c5642y.m9410a();
                if (m9410a > 0) {
                    mo293a2 = Math.min(i21, m9410a);
                    interfaceC1724I.mo296d(mo293a2, c5642y);
                } else {
                    mo293a2 = interfaceC1724I.mo293a(c1740l, i21, false);
                }
                this.f23315V += mo293a2;
                this.f23316W += mo293a2;
            }
        } else {
            C5642y c5642y5 = this.f23332h;
            byte[] bArr3 = c5642y5.f22535a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i22 = c5905c.f23262a0;
            int i23 = 4 - i22;
            while (this.f23315V < i19) {
                int i24 = this.f23317X;
                if (i24 == 0) {
                    int min = Math.min(i22, c5642y.m9410a());
                    c1740l.mo1759m(bArr3, i23 + min, i22 - min, false);
                    if (min > 0) {
                        c5642y.m9418l(bArr3, i23, min);
                    }
                    this.f23315V += i22;
                    c5642y5.m9408N(0);
                    this.f23317X = c5642y5.m9400F();
                    C5642y c5642y6 = this.f23331g;
                    c5642y6.m9408N(0);
                    interfaceC1724I.mo296d(4, c5642y6);
                    this.f23316W += 4;
                } else {
                    int m9410a2 = c5642y.m9410a();
                    if (m9410a2 > 0) {
                        mo293a = Math.min(i24, m9410a2);
                        interfaceC1724I.mo296d(mo293a, c5642y);
                    } else {
                        mo293a = interfaceC1724I.mo293a(c1740l, i24, false);
                    }
                    this.f23315V += mo293a;
                    this.f23316W += mo293a;
                    this.f23317X -= mo293a;
                }
            }
        }
        if ("A_VORBIS".equals(c5905c.f23264c)) {
            C5642y c5642y7 = this.f23334j;
            c5642y7.m9408N(0);
            interfaceC1724I.mo296d(4, c5642y7);
            this.f23316W += 4;
        }
        int i25 = this.f23316W;
        m9776l();
        return i25;
    }

    /* renamed from: p */
    public final void m9779p(C1740l c1740l, byte[] bArr, int i8) {
        int length = bArr.length + i8;
        C5642y c5642y = this.f23337m;
        byte[] bArr2 = c5642y.f22535a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i8);
            c5642y.m9406L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        c1740l.mo1759m(c5642y.f22535a, bArr.length, i8, false);
        c5642y.m9408N(0);
        c5642y.m9407M(length);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
