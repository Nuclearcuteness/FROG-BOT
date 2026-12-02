package p191W2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p003A2.C0061c;
import p072I2.C1726K;
import p148R2.C3752a;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p181V1.AbstractC4881d;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: W2.h */
/* loaded from: classes3.dex */
public final class C5229h extends AbstractC4881d {

    /* renamed from: m */
    public static final C0061c f21068m = new C0061c(22);

    /* renamed from: l */
    public final C0061c f21069l;

    public C5229h(C0061c c0061c) {
        this.f21069l = c0061c;
    }

    /* renamed from: f0 */
    public static C5222a m8700f0(C5642y c5642y, int i8, int i9) {
        int m8718x0;
        String concat;
        int m9396B = c5642y.m9396B();
        Charset m8715u0 = m8715u0(m9396B);
        int i10 = i8 - 1;
        byte[] bArr = new byte[i10];
        c5642y.m9418l(bArr, 0, i10);
        if (i9 == 2) {
            concat = "image/" + AbstractC6581D.m11801z(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(concat)) {
                concat = "image/jpeg";
            }
            m8718x0 = 2;
        } else {
            m8718x0 = m8718x0(0, bArr);
            String m11801z = AbstractC6581D.m11801z(new String(bArr, 0, m8718x0, StandardCharsets.ISO_8859_1));
            concat = m11801z.indexOf(47) == -1 ? "image/".concat(m11801z) : m11801z;
        }
        int i11 = bArr[m8718x0 + 1] & 255;
        int i12 = m8718x0 + 2;
        int m8717w0 = m8717w0(bArr, i12, m9396B);
        String str = new String(bArr, i12, m8717w0 - i12, m8715u0);
        int m8714t0 = m8714t0(m9396B) + m8717w0;
        return new C5222a(concat, str, i11, i10 <= m8714t0 ? AbstractC5617G.f22446b : Arrays.copyOfRange(bArr, m8714t0, i10));
    }

    /* renamed from: g0 */
    public static C5224c m8701g0(C5642y c5642y, int i8, int i9, boolean z8, int i10, C0061c c0061c) {
        int i11 = c5642y.f22536b;
        int m8718x0 = m8718x0(i11, c5642y.f22535a);
        String str = new String(c5642y.f22535a, i11, m8718x0 - i11, StandardCharsets.ISO_8859_1);
        c5642y.m9408N(m8718x0 + 1);
        int m9420n = c5642y.m9420n();
        int m9420n2 = c5642y.m9420n();
        long m9398D = c5642y.m9398D();
        if (m9398D == 4294967295L) {
            m9398D = -1;
        }
        long m9398D2 = c5642y.m9398D();
        long j8 = m9398D2 == 4294967295L ? -1L : m9398D2;
        ArrayList arrayList = new ArrayList();
        int i12 = i11 + i8;
        while (c5642y.f22536b < i12) {
            AbstractC5230i m8704j0 = m8704j0(i9, c5642y, z8, i10, c0061c);
            if (m8704j0 != null) {
                arrayList.add(m8704j0);
            }
        }
        return new C5224c(str, m9420n, m9420n2, m9398D, j8, (AbstractC5230i[]) arrayList.toArray(new AbstractC5230i[0]));
    }

    /* renamed from: h0 */
    public static C5225d m8702h0(C5642y c5642y, int i8, int i9, boolean z8, int i10, C0061c c0061c) {
        int i11 = c5642y.f22536b;
        int m8718x0 = m8718x0(i11, c5642y.f22535a);
        String str = new String(c5642y.f22535a, i11, m8718x0 - i11, StandardCharsets.ISO_8859_1);
        c5642y.m9408N(m8718x0 + 1);
        int m9396B = c5642y.m9396B();
        boolean z9 = (m9396B & 2) != 0;
        boolean z10 = (m9396B & 1) != 0;
        int m9396B2 = c5642y.m9396B();
        String[] strArr = new String[m9396B2];
        for (int i12 = 0; i12 < m9396B2; i12++) {
            int i13 = c5642y.f22536b;
            int m8718x02 = m8718x0(i13, c5642y.f22535a);
            strArr[i12] = new String(c5642y.f22535a, i13, m8718x02 - i13, StandardCharsets.ISO_8859_1);
            c5642y.m9408N(m8718x02 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = i11 + i8;
        while (c5642y.f22536b < i14) {
            AbstractC5230i m8704j0 = m8704j0(i9, c5642y, z8, i10, c0061c);
            if (m8704j0 != null) {
                arrayList.add(m8704j0);
            }
        }
        return new C5225d(str, z9, z10, strArr, (AbstractC5230i[]) arrayList.toArray(new AbstractC5230i[0]));
    }

    /* renamed from: i0 */
    public static C5226e m8703i0(int i8, C5642y c5642y) {
        if (i8 < 4) {
            return null;
        }
        int m9396B = c5642y.m9396B();
        Charset m8715u0 = m8715u0(m9396B);
        byte[] bArr = new byte[3];
        c5642y.m9418l(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i9 = i8 - 4;
        byte[] bArr2 = new byte[i9];
        c5642y.m9418l(bArr2, 0, i9);
        int m8717w0 = m8717w0(bArr2, 0, m9396B);
        String str2 = new String(bArr2, 0, m8717w0, m8715u0);
        int m8714t0 = m8714t0(m9396B) + m8717w0;
        return new C5226e(str, str2, m8708n0(bArr2, m8714t0, m8717w0(bArr2, m8714t0, m9396B), m8715u0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x01a2, code lost:
    
        if (r10 == 67) goto L152;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0231  */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC5230i m8704j0(int i8, C5642y c5642y, boolean z8, int i9, C0061c c0061c) {
        int m9400F;
        AbstractC5230i abstractC5230i;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Throwable th;
        AbstractC5230i abstractC5230i2;
        ?? r02;
        AbstractC5230i c5223b;
        boolean z14;
        int i10 = i8;
        C5642y c5642y2 = c5642y;
        int m9396B = c5642y2.m9396B();
        int m9396B2 = c5642y2.m9396B();
        int m9396B3 = c5642y2.m9396B();
        int m9396B4 = i10 >= 3 ? c5642y2.m9396B() : 0;
        if (i10 == 4) {
            m9400F = c5642y2.m9400F();
            if (!z8) {
                m9400F = (((m9400F >> 24) & 255) << 21) | (m9400F & 255) | (((m9400F >> 8) & 255) << 7) | (((m9400F >> 16) & 255) << 14);
            }
        } else {
            m9400F = i10 == 3 ? c5642y2.m9400F() : c5642y2.m9399E();
        }
        int m9402H = i10 >= 3 ? c5642y2.m9402H() : 0;
        if (m9396B == 0 && m9396B2 == 0 && m9396B3 == 0 && m9396B4 == 0 && m9400F == 0 && m9402H == 0) {
            c5642y2.m9408N(c5642y2.f22537c);
            return null;
        }
        int i11 = c5642y2.f22536b + m9400F;
        if (i11 > c5642y2.f22537c) {
            AbstractC5622e.m9364k("Id3Decoder", "Frame size exceeds remaining tag data");
            c5642y2.m9408N(c5642y2.f22537c);
            return null;
        }
        if (c0061c != null) {
            switch (c0061c.f156m) {
                case 22:
                    abstractC5230i = null;
                    z14 = false;
                    break;
                default:
                    abstractC5230i = null;
                    if ((m9396B == 67 && m9396B2 == 79 && m9396B3 == 77 && (m9396B4 == 77 || i10 == 2)) || (m9396B == 77 && m9396B2 == 76 && m9396B3 == 76 && (m9396B4 == 84 || i10 == 2))) {
                        z14 = true;
                        break;
                    }
                    z14 = false;
                    break;
            }
            if (!z14) {
                c5642y2.m9408N(i11);
                return abstractC5230i;
            }
        } else {
            abstractC5230i = null;
        }
        if (i10 == 3) {
            z9 = (m9402H & 128) != 0;
            z12 = (m9402H & 64) != 0;
            z13 = false;
            z11 = (m9402H & 32) != 0;
            z10 = z9;
        } else if (i10 == 4) {
            boolean z15 = (m9402H & 64) != 0;
            boolean z16 = (m9402H & 8) != 0;
            z12 = (m9402H & 4) != 0;
            z13 = (m9402H & 2) != 0;
            z10 = (m9402H & 1) != 0;
            boolean z17 = z16;
            z11 = z15;
            z9 = z17;
        } else {
            z9 = false;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
        }
        if (z9 || z12) {
            AbstractC5622e.m9364k("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            c5642y2.m9408N(i11);
            return abstractC5230i;
        }
        if (z11) {
            m9400F--;
            c5642y2.m9409O(1);
        }
        if (z10) {
            m9400F -= 4;
            c5642y2.m9409O(4);
        }
        if (z13) {
            m9400F = m8719y0(m9400F, c5642y2);
        }
        int i12 = m9400F;
        try {
        } catch (Exception e3) {
            th = e3;
        } catch (OutOfMemoryError e8) {
            th = e8;
        } catch (Throwable th2) {
            th = th2;
        }
        if (m9396B == 84 && m9396B2 == 88 && m9396B3 == 88 && (i10 == 2 || m9396B4 == 88)) {
            c5223b = m8711q0(i12, c5642y2);
        } else if (m9396B == 84) {
            c5223b = m8709o0(i12, c5642y2, m8716v0(i10, m9396B, m9396B2, m9396B3, m9396B4));
        } else if (m9396B == 87 && m9396B2 == 88 && m9396B3 == 88 && (i10 == 2 || m9396B4 == 88)) {
            c5223b = m8713s0(i12, c5642y2);
        } else if (m9396B == 87) {
            c5223b = m8712r0(i12, c5642y2, m8716v0(i10, m9396B, m9396B2, m9396B3, m9396B4));
        } else if (m9396B == 80 && m9396B2 == 82 && m9396B3 == 73 && m9396B4 == 86) {
            c5223b = m8707m0(i12, c5642y2);
        } else if (m9396B == 71 && m9396B2 == 69 && m9396B3 == 79 && (m9396B4 == 66 || i10 == 2)) {
            c5223b = m8705k0(i12, c5642y2);
        } else if (i10 == 2) {
            if (m9396B == 80 && m9396B2 == 73 && m9396B3 == 67) {
                c5223b = m8700f0(c5642y2, i12, i10);
            }
            if (m9396B != 67 && m9396B2 == 79 && m9396B3 == 77 && (m9396B4 == 77 || i10 == 2)) {
                c5223b = m8703i0(i12, c5642y2);
            } else {
                if (m9396B != 67 && m9396B2 == 72 && m9396B3 == 65 && m9396B4 == 80) {
                    try {
                        c5223b = m8701g0(c5642y2, i12, i10, z8, i9, c0061c);
                        i10 = i8;
                        c5642y2 = c5642y;
                        c5642y2.m9408N(i11);
                        abstractC5230i2 = c5223b;
                        r02 = abstractC5230i;
                    } catch (Exception e9) {
                        e = e9;
                        i10 = i8;
                        c5642y2 = c5642y;
                        th = e;
                        c5642y2.m9408N(i11);
                        abstractC5230i2 = abstractC5230i;
                        r02 = th;
                        if (abstractC5230i2 == null) {
                        }
                        return abstractC5230i2;
                    } catch (OutOfMemoryError e10) {
                        e = e10;
                        i10 = i8;
                        c5642y2 = c5642y;
                        th = e;
                        c5642y2.m9408N(i11);
                        abstractC5230i2 = abstractC5230i;
                        r02 = th;
                        if (abstractC5230i2 == null) {
                        }
                        return abstractC5230i2;
                    } catch (Throwable th3) {
                        th = th3;
                        c5642y2 = c5642y;
                        c5642y2.m9408N(i11);
                        throw th;
                    }
                    if (abstractC5230i2 == null) {
                        AbstractC5622e.m9365l("Id3Decoder", "Failed to decode frame: id=" + m8716v0(i10, m9396B, m9396B2, m9396B3, m9396B4) + ", frameSize=" + i12, r02);
                    }
                    return abstractC5230i2;
                }
                if (m9396B != 67 && m9396B2 == 84 && m9396B3 == 79 && m9396B4 == 67) {
                    i10 = i8;
                    c5642y2 = c5642y;
                    c5223b = m8702h0(c5642y2, i12, i10, z8, i9, c0061c);
                } else {
                    i10 = i8;
                    c5642y2 = c5642y;
                    if (m9396B != 77 && m9396B2 == 76 && m9396B3 == 76 && m9396B4 == 84) {
                        c5223b = m8706l0(i12, c5642y2);
                    } else {
                        String m8716v0 = m8716v0(i10, m9396B, m9396B2, m9396B3, m9396B4);
                        byte[] bArr = new byte[i12];
                        c5642y2.m9418l(bArr, 0, i12);
                        c5223b = new C5223b(m8716v0, bArr);
                    }
                }
            }
        } else {
            if (m9396B == 65) {
                if (m9396B2 == 80) {
                    if (m9396B3 == 73) {
                    }
                }
            }
            if (m9396B != 67) {
            }
            if (m9396B != 67) {
            }
            if (m9396B != 67) {
            }
            i10 = i8;
            c5642y2 = c5642y;
            if (m9396B != 77) {
            }
            String m8716v02 = m8716v0(i10, m9396B, m9396B2, m9396B3, m9396B4);
            byte[] bArr2 = new byte[i12];
            c5642y2.m9418l(bArr2, 0, i12);
            c5223b = new C5223b(m8716v02, bArr2);
        }
        c5642y2.m9408N(i11);
        abstractC5230i2 = c5223b;
        r02 = abstractC5230i;
        if (abstractC5230i2 == null) {
        }
        return abstractC5230i2;
    }

    /* renamed from: k0 */
    public static C5227f m8705k0(int i8, C5642y c5642y) {
        int m9396B = c5642y.m9396B();
        Charset m8715u0 = m8715u0(m9396B);
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        c5642y.m9418l(bArr, 0, i9);
        int m8718x0 = m8718x0(0, bArr);
        String m7742q = AbstractC4668T.m7742q(new String(bArr, 0, m8718x0, StandardCharsets.ISO_8859_1));
        int i10 = m8718x0 + 1;
        int m8717w0 = m8717w0(bArr, i10, m9396B);
        String m8708n0 = m8708n0(bArr, i10, m8717w0, m8715u0);
        int m8714t0 = m8714t0(m9396B) + m8717w0;
        int m8717w02 = m8717w0(bArr, m8714t0, m9396B);
        String m8708n02 = m8708n0(bArr, m8714t0, m8717w02, m8715u0);
        int m8714t02 = m8714t0(m9396B) + m8717w02;
        return new C5227f(m7742q, m8708n0, m8708n02, i9 <= m8714t02 ? AbstractC5617G.f22446b : Arrays.copyOfRange(bArr, m8714t02, i9));
    }

    /* renamed from: l0 */
    public static C5233l m8706l0(int i8, C5642y c5642y) {
        int m9402H = c5642y.m9402H();
        int m9399E = c5642y.m9399E();
        int m9399E2 = c5642y.m9399E();
        int m9396B = c5642y.m9396B();
        int m9396B2 = c5642y.m9396B();
        C1726K c1726k = new C1726K();
        c1726k.m3783p(c5642y);
        int i9 = ((i8 - 10) * 8) / (m9396B + m9396B2);
        int[] iArr = new int[i9];
        int[] iArr2 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int m3776i = c1726k.m3776i(m9396B);
            int m3776i2 = c1726k.m3776i(m9396B2);
            iArr[i10] = m3776i;
            iArr2[i10] = m3776i2;
        }
        return new C5233l(m9402H, m9399E, m9399E2, iArr, iArr2);
    }

    /* renamed from: m0 */
    public static C5234m m8707m0(int i8, C5642y c5642y) {
        byte[] bArr = new byte[i8];
        c5642y.m9418l(bArr, 0, i8);
        int m8718x0 = m8718x0(0, bArr);
        String str = new String(bArr, 0, m8718x0, StandardCharsets.ISO_8859_1);
        int i9 = m8718x0 + 1;
        return new C5234m(str, i8 <= i9 ? AbstractC5617G.f22446b : Arrays.copyOfRange(bArr, i9, i8));
    }

    /* renamed from: n0 */
    public static String m8708n0(byte[] bArr, int i8, int i9, Charset charset) {
        return (i9 <= i8 || i9 > bArr.length) ? "" : new String(bArr, i8, i9 - i8, charset);
    }

    /* renamed from: o0 */
    public static C5235n m8709o0(int i8, C5642y c5642y, String str) {
        if (i8 < 1) {
            return null;
        }
        int m9396B = c5642y.m9396B();
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        c5642y.m9418l(bArr, 0, i9);
        return new C5235n(str, null, m8710p0(bArr, m9396B, 0));
    }

    /* renamed from: p0 */
    public static C8354n0 m8710p0(byte[] bArr, int i8, int i9) {
        if (i9 >= bArr.length) {
            return AbstractC8318Q.m13924t("");
        }
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int m8717w0 = m8717w0(bArr, i9, i8);
        int i10 = 0;
        while (i9 < m8717w0) {
            String str = new String(bArr, i9, m8717w0 - i9, m8715u0(i8));
            int i11 = i10 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i11);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i10] = str;
            i9 = m8714t0(i8) + m8717w0;
            m8717w0 = m8717w0(bArr, i9, i8);
            i10 = i11;
        }
        C8354n0 m13920n = AbstractC8318Q.m13920n(i10, objArr);
        return m13920n.isEmpty() ? AbstractC8318Q.m13924t("") : m13920n;
    }

    /* renamed from: q0 */
    public static C5235n m8711q0(int i8, C5642y c5642y) {
        if (i8 < 1) {
            return null;
        }
        int m9396B = c5642y.m9396B();
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        c5642y.m9418l(bArr, 0, i9);
        int m8717w0 = m8717w0(bArr, 0, m9396B);
        return new C5235n("TXXX", new String(bArr, 0, m8717w0, m8715u0(m9396B)), m8710p0(bArr, m9396B, m8714t0(m9396B) + m8717w0));
    }

    /* renamed from: r0 */
    public static C5236o m8712r0(int i8, C5642y c5642y, String str) {
        byte[] bArr = new byte[i8];
        c5642y.m9418l(bArr, 0, i8);
        return new C5236o(str, null, new String(bArr, 0, m8718x0(0, bArr), StandardCharsets.ISO_8859_1));
    }

    /* renamed from: s0 */
    public static C5236o m8713s0(int i8, C5642y c5642y) {
        if (i8 < 1) {
            return null;
        }
        int m9396B = c5642y.m9396B();
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        c5642y.m9418l(bArr, 0, i9);
        int m8717w0 = m8717w0(bArr, 0, m9396B);
        String str = new String(bArr, 0, m8717w0, m8715u0(m9396B));
        int m8714t0 = m8714t0(m9396B) + m8717w0;
        return new C5236o("WXXX", str, m8708n0(bArr, m8714t0, m8718x0(m8714t0, bArr), StandardCharsets.ISO_8859_1));
    }

    /* renamed from: t0 */
    public static int m8714t0(int i8) {
        return (i8 == 0 || i8 == 3) ? 1 : 2;
    }

    /* renamed from: u0 */
    public static Charset m8715u0(int i8) {
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    /* renamed from: v0 */
    public static String m8716v0(int i8, int i9, int i10, int i11, int i12) {
        return i8 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* renamed from: w0 */
    public static int m8717w0(byte[] bArr, int i8, int i9) {
        int m8718x0 = m8718x0(i8, bArr);
        if (i9 == 0 || i9 == 3) {
            return m8718x0;
        }
        while (m8718x0 < bArr.length - 1) {
            if ((m8718x0 - i8) % 2 == 0 && bArr[m8718x0 + 1] == 0) {
                return m8718x0;
            }
            m8718x0 = m8718x0(m8718x0 + 1, bArr);
        }
        return bArr.length;
    }

    /* renamed from: x0 */
    public static int m8718x0(int i8, byte[] bArr) {
        while (i8 < bArr.length) {
            if (bArr[i8] == 0) {
                return i8;
            }
            i8++;
        }
        return bArr.length;
    }

    /* renamed from: y0 */
    public static int m8719y0(int i8, C5642y c5642y) {
        byte[] bArr = c5642y.f22535a;
        int i9 = c5642y.f22536b;
        int i10 = i9;
        while (true) {
            int i11 = i10 + 1;
            if (i11 >= i9 + i8) {
                return i8;
            }
            if ((bArr[i10] & 255) == 255 && bArr[i11] == 0) {
                System.arraycopy(bArr, i10 + 2, bArr, i11, (i8 - (i10 - i9)) - 2);
                i8--;
            }
            i10 = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        if ((r10 & 1) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0085, code lost:
    
        if ((r10 & 128) != 0) goto L45;
     */
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m8720z0(C5642y c5642y, int i8, int i9, boolean z8) {
        int m9399E;
        long m9399E2;
        int i10;
        int i11;
        int i12 = c5642y.f22536b;
        while (true) {
            try {
                boolean z9 = true;
                if (c5642y.m9410a() < i9) {
                    c5642y.m9408N(i12);
                    return true;
                }
                if (i8 >= 3) {
                    m9399E = c5642y.m9420n();
                    m9399E2 = c5642y.m9398D();
                    i10 = c5642y.m9402H();
                } else {
                    m9399E = c5642y.m9399E();
                    m9399E2 = c5642y.m9399E();
                    i10 = 0;
                }
                if (m9399E == 0 && m9399E2 == 0 && i10 == 0) {
                    c5642y.m9408N(i12);
                    return true;
                }
                if (i8 == 4 && !z8) {
                    if ((8421504 & m9399E2) != 0) {
                        c5642y.m9408N(i12);
                        return false;
                    }
                    m9399E2 = (((m9399E2 >> 24) & 255) << 21) | (m9399E2 & 255) | (((m9399E2 >> 8) & 255) << 7) | (((m9399E2 >> 16) & 255) << 14);
                }
                if (i8 == 4) {
                    i11 = (i10 & 64) != 0 ? 1 : 0;
                } else {
                    if (i8 == 3) {
                        i11 = (i10 & 32) != 0 ? 1 : 0;
                    } else {
                        i11 = 0;
                    }
                    z9 = false;
                    if (z9) {
                        i11 += 4;
                    }
                    if (m9399E2 < i11) {
                        c5642y.m9408N(i12);
                        return false;
                    }
                    if (c5642y.m9410a() < m9399E2) {
                        c5642y.m9408N(i12);
                        return false;
                    }
                    c5642y.m9409O((int) m9399E2);
                }
            } catch (Throwable th) {
                c5642y.m9408N(i12);
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009c  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4667S m8721e0(int i8, byte[] bArr) {
        C5228g c5228g;
        boolean z8 = true;
        ArrayList arrayList = new ArrayList();
        C5642y c5642y = new C5642y(i8, bArr);
        if (c5642y.m9410a() < 10) {
            AbstractC5622e.m9364k("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int m9399E = c5642y.m9399E();
            if (m9399E == 4801587) {
                int m9396B = c5642y.m9396B();
                c5642y.m9409O(1);
                int m9396B2 = c5642y.m9396B();
                int m9395A = c5642y.m9395A();
                if (m9396B == 2) {
                    if ((m9396B2 & 64) != 0) {
                        AbstractC5622e.m9364k("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                    }
                    c5228g = new C5228g(m9396B, m9396B >= 4 && (m9396B2 & 128) != 0, m9395A);
                } else {
                    if (m9396B == 3) {
                        if ((m9396B2 & 64) != 0) {
                            int m9420n = c5642y.m9420n();
                            c5642y.m9409O(m9420n);
                            m9395A -= m9420n + 4;
                        }
                    } else if (m9396B == 4) {
                        if ((m9396B2 & 64) != 0) {
                            int m9395A2 = c5642y.m9395A();
                            c5642y.m9409O(m9395A2 - 4);
                            m9395A -= m9395A2;
                        }
                        if ((m9396B2 & 16) != 0) {
                            m9395A -= 10;
                        }
                    } else {
                        AbstractC4069E1.m7235u("Skipped ID3 tag with unsupported majorVersion=", m9396B, "Id3Decoder");
                    }
                    c5228g = new C5228g(m9396B, m9396B >= 4 && (m9396B2 & 128) != 0, m9395A);
                }
                if (c5228g != null) {
                    return null;
                }
                int i9 = c5642y.f22536b;
                int i10 = c5228g.f21065a;
                int i11 = i10 == 2 ? 6 : 10;
                boolean z9 = c5228g.f21067c;
                int i12 = c5228g.f21066b;
                if (z9) {
                    i12 = m8719y0(i12, c5642y);
                }
                c5642y.m9407M(i9 + i12);
                if (m8720z0(c5642y, i10, i11, false)) {
                    z8 = false;
                } else if (i10 != 4 || !m8720z0(c5642y, 4, i11, true)) {
                    AbstractC4069E1.m7235u("Failed to validate ID3 tag with majorVersion=", i10, "Id3Decoder");
                    return null;
                }
                while (c5642y.m9410a() >= i11) {
                    AbstractC5230i m8704j0 = m8704j0(i10, c5642y, z8, i11, this.f21069l);
                    if (m8704j0 != null) {
                        arrayList.add(m8704j0);
                    }
                }
                return new C4667S(arrayList);
            }
            AbstractC5622e.m9364k("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(m9399E))));
        }
        c5228g = null;
        if (c5228g != null) {
        }
    }

    @Override // p181V1.AbstractC4881d
    /* renamed from: n */
    public final C4667S mo7211n(C3752a c3752a, ByteBuffer byteBuffer) {
        return m8721e0(byteBuffer.limit(), byteBuffer.array());
    }
}
