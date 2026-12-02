package p003A2;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p037E2.C0719a;
import p037E2.C0723e;
import p072I2.C1723H;
import p095L.C2770w;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p262e2.C6935b;
import p262e2.C6939f;

/* renamed from: A2.k0 */
/* loaded from: classes3.dex */
public final class C0078k0 {

    /* renamed from: a */
    public final C0723e f273a;

    /* renamed from: b */
    public final int f274b;

    /* renamed from: c */
    public final C5642y f275c;

    /* renamed from: d */
    public C0076j0 f276d;

    /* renamed from: e */
    public C0076j0 f277e;

    /* renamed from: f */
    public C0076j0 f278f;

    /* renamed from: g */
    public long f279g;

    public C0078k0(C0723e c0723e) {
        this.f273a = c0723e;
        int i8 = c0723e.f2520b;
        this.f274b = i8;
        this.f275c = new C5642y(32);
        C0076j0 c0076j0 = new C0076j0(i8, 0L);
        this.f276d = c0076j0;
        this.f277e = c0076j0;
        this.f278f = c0076j0;
    }

    /* renamed from: d */
    public static C0076j0 m275d(C0076j0 c0076j0, long j8, ByteBuffer byteBuffer, int i8) {
        while (j8 >= c0076j0.f266n) {
            c0076j0 = (C0076j0) c0076j0.f268p;
        }
        while (i8 > 0) {
            int min = Math.min(i8, (int) (c0076j0.f266n - j8));
            C0719a c0719a = (C0719a) c0076j0.f267o;
            byteBuffer.put(c0719a.f2509a, ((int) (j8 - c0076j0.f265m)) + c0719a.f2510b, min);
            i8 -= min;
            j8 += min;
            if (j8 == c0076j0.f266n) {
                c0076j0 = (C0076j0) c0076j0.f268p;
            }
        }
        return c0076j0;
    }

    /* renamed from: e */
    public static C0076j0 m276e(C0076j0 c0076j0, long j8, byte[] bArr, int i8) {
        while (j8 >= c0076j0.f266n) {
            c0076j0 = (C0076j0) c0076j0.f268p;
        }
        int i9 = i8;
        while (i9 > 0) {
            int min = Math.min(i9, (int) (c0076j0.f266n - j8));
            C0719a c0719a = (C0719a) c0076j0.f267o;
            System.arraycopy(c0719a.f2509a, ((int) (j8 - c0076j0.f265m)) + c0719a.f2510b, bArr, i8 - i9, min);
            i9 -= min;
            j8 += min;
            if (j8 == c0076j0.f266n) {
                c0076j0 = (C0076j0) c0076j0.f268p;
            }
        }
        return c0076j0;
    }

    /* renamed from: f */
    public static C0076j0 m277f(C0076j0 c0076j0, C6939f c6939f, C0080l0 c0080l0, C5642y c5642y) {
        int i8;
        if (c6939f.m9532d(1073741824)) {
            long j8 = c0080l0.f284b;
            c5642y.m9405K(1);
            C0076j0 m276e = m276e(c0076j0, j8, c5642y.f22535a, 1);
            long j9 = j8 + 1;
            byte b8 = c5642y.f22535a[0];
            boolean z8 = (b8 & 128) != 0;
            int i9 = b8 & Byte.MAX_VALUE;
            C6935b c6935b = c6939f.f27785p;
            byte[] bArr = c6935b.f27774a;
            if (bArr == null) {
                c6935b.f27774a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            c0076j0 = m276e(m276e, j9, c6935b.f27774a, i9);
            long j10 = j9 + i9;
            if (z8) {
                c5642y.m9405K(2);
                c0076j0 = m276e(c0076j0, j10, c5642y.f22535a, 2);
                j10 += 2;
                i8 = c5642y.m9402H();
            } else {
                i8 = 1;
            }
            int[] iArr = c6935b.f27777d;
            if (iArr == null || iArr.length < i8) {
                iArr = new int[i8];
            }
            int[] iArr2 = c6935b.f27778e;
            if (iArr2 == null || iArr2.length < i8) {
                iArr2 = new int[i8];
            }
            if (z8) {
                int i10 = i8 * 6;
                c5642y.m9405K(i10);
                c0076j0 = m276e(c0076j0, j10, c5642y.f22535a, i10);
                j10 += i10;
                c5642y.m9408N(0);
                for (int i11 = 0; i11 < i8; i11++) {
                    iArr[i11] = c5642y.m9402H();
                    iArr2[i11] = c5642y.m9400F();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = c0080l0.f283a - ((int) (j10 - c0080l0.f284b));
            }
            C1723H c1723h = (C1723H) c0080l0.f285c;
            String str = AbstractC5617G.f22445a;
            byte[] bArr2 = c1723h.f6125b;
            byte[] bArr3 = c6935b.f27774a;
            c6935b.f27779f = i8;
            c6935b.f27777d = iArr;
            c6935b.f27778e = iArr2;
            c6935b.f27775b = bArr2;
            c6935b.f27774a = bArr3;
            int i12 = c1723h.f6124a;
            c6935b.f27776c = i12;
            int i13 = c1723h.f6126c;
            c6935b.f27780g = i13;
            int i14 = c1723h.f6127d;
            c6935b.f27781h = i14;
            MediaCodec.CryptoInfo cryptoInfo = c6935b.f27782i;
            cryptoInfo.numSubSamples = i8;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i12;
            if (Build.VERSION.SDK_INT >= 24) {
                C2770w c2770w = c6935b.f27783j;
                c2770w.getClass();
                ((MediaCodec.CryptoInfo.Pattern) c2770w.f9799o).set(i13, i14);
                ((MediaCodec.CryptoInfo) c2770w.f9798n).setPattern((MediaCodec.CryptoInfo.Pattern) c2770w.f9799o);
            }
            long j11 = c0080l0.f284b;
            int i15 = (int) (j10 - j11);
            c0080l0.f284b = j11 + i15;
            c0080l0.f283a -= i15;
        }
        if (!c6939f.m9532d(268435456)) {
            c6939f.m12236h(c0080l0.f283a);
            return m275d(c0076j0, c0080l0.f284b, c6939f.f27786q, c0080l0.f283a);
        }
        c5642y.m9405K(4);
        C0076j0 m276e2 = m276e(c0076j0, c0080l0.f284b, c5642y.f22535a, 4);
        int m9400F = c5642y.m9400F();
        c0080l0.f284b += 4;
        c0080l0.f283a -= 4;
        c6939f.m12236h(m9400F);
        C0076j0 m275d = m275d(m276e2, c0080l0.f284b, c6939f.f27786q, m9400F);
        c0080l0.f284b += m9400F;
        int i16 = c0080l0.f283a - m9400F;
        c0080l0.f283a = i16;
        ByteBuffer byteBuffer = c6939f.f27789t;
        if (byteBuffer == null || byteBuffer.capacity() < i16) {
            c6939f.f27789t = ByteBuffer.allocate(i16);
        } else {
            c6939f.f27789t.clear();
        }
        return m275d(m275d, c0080l0.f284b, c6939f.f27789t, c0080l0.f283a);
    }

    /* renamed from: a */
    public final void m278a(C0076j0 c0076j0) {
        if (((C0719a) c0076j0.f267o) == null) {
            return;
        }
        C0723e c0723e = this.f273a;
        synchronized (c0723e) {
            C0076j0 c0076j02 = c0076j0;
            while (c0076j02 != null) {
                try {
                    C0719a[] c0719aArr = c0723e.f2524f;
                    int i8 = c0723e.f2523e;
                    c0723e.f2523e = i8 + 1;
                    C0719a c0719a = (C0719a) c0076j02.f267o;
                    c0719a.getClass();
                    c0719aArr[i8] = c0719a;
                    c0723e.f2522d--;
                    c0076j02 = (C0076j0) c0076j02.f268p;
                    if (c0076j02 == null || ((C0719a) c0076j02.f267o) == null) {
                        c0076j02 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c0723e.notifyAll();
        }
        c0076j0.f267o = null;
        c0076j0.f268p = null;
    }

    /* renamed from: b */
    public final void m279b(long j8) {
        C0076j0 c0076j0;
        if (j8 == -1) {
            return;
        }
        while (true) {
            c0076j0 = this.f276d;
            if (j8 < c0076j0.f266n) {
                break;
            }
            C0723e c0723e = this.f273a;
            C0719a c0719a = (C0719a) c0076j0.f267o;
            synchronized (c0723e) {
                C0719a[] c0719aArr = c0723e.f2524f;
                int i8 = c0723e.f2523e;
                c0723e.f2523e = i8 + 1;
                c0719aArr[i8] = c0719a;
                c0723e.f2522d--;
                c0723e.notifyAll();
            }
            C0076j0 c0076j02 = this.f276d;
            c0076j02.f267o = null;
            C0076j0 c0076j03 = (C0076j0) c0076j02.f268p;
            c0076j02.f268p = null;
            this.f276d = c0076j03;
        }
        if (this.f277e.f265m < c0076j0.f265m) {
            this.f277e = c0076j0;
        }
    }

    /* renamed from: c */
    public final int m280c(int i8) {
        C0719a c0719a;
        C0076j0 c0076j0 = this.f278f;
        if (((C0719a) c0076j0.f267o) == null) {
            C0723e c0723e = this.f273a;
            synchronized (c0723e) {
                try {
                    int i9 = c0723e.f2522d + 1;
                    c0723e.f2522d = i9;
                    int i10 = c0723e.f2523e;
                    if (i10 > 0) {
                        C0719a[] c0719aArr = c0723e.f2524f;
                        int i11 = i10 - 1;
                        c0723e.f2523e = i11;
                        c0719a = c0719aArr[i11];
                        c0719a.getClass();
                        c0723e.f2524f[c0723e.f2523e] = null;
                    } else {
                        C0719a c0719a2 = new C0719a(0, new byte[c0723e.f2520b]);
                        C0719a[] c0719aArr2 = c0723e.f2524f;
                        if (i9 > c0719aArr2.length) {
                            c0723e.f2524f = (C0719a[]) Arrays.copyOf(c0719aArr2, c0719aArr2.length * 2);
                        }
                        c0719a = c0719a2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0076j0 c0076j02 = new C0076j0(this.f274b, this.f278f.f266n);
            c0076j0.f267o = c0719a;
            c0076j0.f268p = c0076j02;
        }
        return Math.min(i8, (int) (this.f278f.f266n - this.f279g));
    }
}
