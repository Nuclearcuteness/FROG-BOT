package p199X1;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p241b7.AbstractC6437i;
import p244c1.AbstractC6456k;
import p301i6.AbstractC8323W;
import p349o.AbstractC10303E;

/* renamed from: X1.y */
/* loaded from: classes3.dex */
public final class C5642y {

    /* renamed from: d */
    public static final char[] f22532d = {'\r', '\n'};

    /* renamed from: e */
    public static final char[] f22533e = {'\n'};

    /* renamed from: f */
    public static final AbstractC8323W f22534f = AbstractC8323W.m13941o(5, StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* renamed from: a */
    public byte[] f22535a;

    /* renamed from: b */
    public int f22536b;

    /* renamed from: c */
    public int f22537c;

    public C5642y() {
        this.f22535a = AbstractC5617G.f22446b;
    }

    /* renamed from: c */
    public static int m9392c(int i8, int i9, int i10, int i11) {
        byte b8 = (byte) i10;
        return AbstractC6437i.m11014D((byte) 0, AbstractC6456k.m11127j(((i8 & 7) << 2) | ((i9 & 48) >> 4)), AbstractC6456k.m11127j(((((byte) i9) & 15) << 4) | ((b8 & 60) >> 2)), AbstractC6456k.m11127j(((b8 & 3) << 6) | (((byte) i11) & 63)));
    }

    /* renamed from: g */
    public static int m9393g(Charset charset) {
        AbstractC3489c.m6488y("Unsupported charset: " + charset, f22534f.contains(charset));
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    /* renamed from: h */
    public static boolean m9394h(byte b8) {
        return (b8 & 192) == 128;
    }

    /* renamed from: A */
    public final int m9395A() {
        return (m9396B() << 21) | (m9396B() << 14) | (m9396B() << 7) | m9396B();
    }

    /* renamed from: B */
    public final int m9396B() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        this.f22536b = i8 + 1;
        return bArr[i8] & 255;
    }

    /* renamed from: C */
    public final int m9397C() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        int i9 = i8 + 1;
        this.f22536b = i9;
        int i10 = (bArr[i8] & 255) << 8;
        this.f22536b = i8 + 2;
        int i11 = (bArr[i9] & 255) | i10;
        this.f22536b = i8 + 4;
        return i11;
    }

    /* renamed from: D */
    public final long m9398D() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        this.f22536b = i8 + 1;
        this.f22536b = i8 + 2;
        long j8 = ((bArr[i8] & 255) << 24) | ((bArr[r2] & 255) << 16);
        this.f22536b = i8 + 3;
        long j9 = j8 | ((bArr[r7] & 255) << 8);
        this.f22536b = i8 + 4;
        return (bArr[r2] & 255) | j9;
    }

    /* renamed from: E */
    public final int m9399E() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        int i9 = i8 + 1;
        this.f22536b = i9;
        int i10 = (bArr[i8] & 255) << 16;
        int i11 = i8 + 2;
        this.f22536b = i11;
        int i12 = ((bArr[i9] & 255) << 8) | i10;
        this.f22536b = i8 + 3;
        return (bArr[i11] & 255) | i12;
    }

    /* renamed from: F */
    public final int m9400F() {
        int m9420n = m9420n();
        if (m9420n >= 0) {
            return m9420n;
        }
        throw new IllegalStateException(AbstractC10303E.m16467u(m9420n, "Top bit not zero: "));
    }

    /* renamed from: G */
    public final long m9401G() {
        long m9428v = m9428v();
        if (m9428v >= 0) {
            return m9428v;
        }
        throw new IllegalStateException(AbstractC10303E.m16468v(m9428v, "Top bit not zero: "));
    }

    /* renamed from: H */
    public final int m9402H() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        int i9 = i8 + 1;
        this.f22536b = i9;
        int i10 = (bArr[i8] & 255) << 8;
        this.f22536b = i8 + 2;
        return (bArr[i9] & 255) | i10;
    }

    /* renamed from: I */
    public final long m9403I() {
        int i8;
        int i9;
        long j8 = this.f22535a[this.f22536b];
        int i10 = 7;
        while (true) {
            if (i10 < 0) {
                break;
            }
            if (((1 << i10) & j8) != 0) {
                i10--;
            } else if (i10 < 6) {
                j8 &= r6 - 1;
                i9 = 7 - i10;
            } else if (i10 == 7) {
                i9 = 1;
            }
        }
        i9 = 0;
        if (i9 == 0) {
            throw new NumberFormatException(AbstractC10303E.m16468v(j8, "Invalid UTF-8 sequence first byte: "));
        }
        for (i8 = 1; i8 < i9; i8++) {
            if ((this.f22535a[this.f22536b + i8] & 192) != 128) {
                throw new NumberFormatException(AbstractC10303E.m16468v(j8, "Invalid UTF-8 sequence continuation byte: "));
            }
            j8 = (j8 << 6) | (r3 & 63);
        }
        this.f22536b += i9;
        return j8;
    }

    /* renamed from: J */
    public final Charset m9404J() {
        if (m9410a() >= 3) {
            byte[] bArr = this.f22535a;
            int i8 = this.f22536b;
            if (bArr[i8] == -17 && bArr[i8 + 1] == -69 && bArr[i8 + 2] == -65) {
                this.f22536b = i8 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (m9410a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f22535a;
        int i9 = this.f22536b;
        byte b8 = bArr2[i9];
        if (b8 == -2 && bArr2[i9 + 1] == -1) {
            this.f22536b = i9 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b8 != -1 || bArr2[i9 + 1] != -2) {
            return null;
        }
        this.f22536b = i9 + 2;
        return StandardCharsets.UTF_16LE;
    }

    /* renamed from: K */
    public final void m9405K(int i8) {
        byte[] bArr = this.f22535a;
        if (bArr.length < i8) {
            bArr = new byte[i8];
        }
        m9406L(i8, bArr);
    }

    /* renamed from: L */
    public final void m9406L(int i8, byte[] bArr) {
        this.f22535a = bArr;
        this.f22537c = i8;
        this.f22536b = 0;
    }

    /* renamed from: M */
    public final void m9407M(int i8) {
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= this.f22535a.length);
        this.f22537c = i8;
    }

    /* renamed from: N */
    public final void m9408N(int i8) {
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= this.f22537c);
        this.f22536b = i8;
    }

    /* renamed from: O */
    public final void m9409O(int i8) {
        m9408N(this.f22536b + i8);
    }

    /* renamed from: a */
    public final int m9410a() {
        return Math.max(this.f22537c - this.f22536b, 0);
    }

    /* renamed from: b */
    public final int m9411b() {
        return this.f22535a.length;
    }

    /* renamed from: d */
    public final void m9412d(int i8) {
        byte[] bArr = this.f22535a;
        if (i8 > bArr.length) {
            this.f22535a = Arrays.copyOf(bArr, i8);
        }
    }

    /* renamed from: e */
    public final byte[] m9413e() {
        return this.f22535a;
    }

    /* renamed from: f */
    public final int m9414f() {
        return this.f22536b;
    }

    /* renamed from: i */
    public final char m9415i(int i8, ByteOrder byteOrder) {
        byte b8;
        byte b9;
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f22535a;
            int i9 = this.f22536b + i8;
            b8 = bArr[i9];
            b9 = bArr[i9 + 1];
        } else {
            byte[] bArr2 = this.f22535a;
            int i10 = this.f22536b + i8;
            b8 = bArr2[i10 + 1];
            b9 = bArr2[i10];
        }
        return (char) ((b8 << 8) | (b9 & 255));
    }

    /* renamed from: j */
    public final int m9416j(Charset charset) {
        int i8;
        int i9;
        AbstractC3489c.m6488y("Unsupported charset: " + charset, f22534f.contains(charset));
        if (m9410a() < m9393g(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f22536b + ", limit=" + this.f22537c);
        }
        int i10 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b8 = this.f22535a[this.f22536b];
            if ((b8 & 128) != 0) {
                return 0;
            }
            i8 = b8 & 255;
        } else if (charset.equals(StandardCharsets.UTF_8)) {
            byte b9 = this.f22535a[this.f22536b];
            int i11 = (b9 & 128) == 0 ? 1 : ((b9 & 224) == 192 && m9410a() >= 2 && m9394h(this.f22535a[this.f22536b + 1])) ? 2 : ((this.f22535a[this.f22536b] & 240) == 224 && m9410a() >= 3 && m9394h(this.f22535a[this.f22536b + 1]) && m9394h(this.f22535a[this.f22536b + 2])) ? 3 : ((this.f22535a[this.f22536b] & 248) == 240 && m9410a() >= 4 && m9394h(this.f22535a[this.f22536b + 1]) && m9394h(this.f22535a[this.f22536b + 2]) && m9394h(this.f22535a[this.f22536b + 3])) ? 4 : 0;
            if (i11 == 1) {
                i9 = this.f22535a[this.f22536b] & 255;
            } else if (i11 == 2) {
                byte[] bArr = this.f22535a;
                int i12 = this.f22536b;
                i9 = m9392c(0, 0, bArr[i12], bArr[i12 + 1]);
            } else if (i11 == 3) {
                byte[] bArr2 = this.f22535a;
                int i13 = this.f22536b;
                i9 = m9392c(0, bArr2[i13] & 15, bArr2[i13 + 1], bArr2[i13 + 2]);
            } else {
                if (i11 != 4) {
                    return 0;
                }
                byte[] bArr3 = this.f22535a;
                int i14 = this.f22536b;
                i9 = m9392c(bArr3[i14], bArr3[i14 + 1], bArr3[i14 + 2], bArr3[i14 + 3]);
            }
            i10 = i11;
            i8 = i9;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char m9415i = m9415i(0, byteOrder);
            if (!Character.isHighSurrogate(m9415i) || m9410a() < 4) {
                i8 = m9415i;
                i10 = 2;
            } else {
                i8 = Character.toCodePoint(m9415i, m9415i(2, byteOrder));
                i10 = 4;
            }
        }
        return (i8 << 8) | i10;
    }

    /* renamed from: k */
    public final int m9417k() {
        return this.f22535a[this.f22536b] & 255;
    }

    /* renamed from: l */
    public final void m9418l(byte[] bArr, int i8, int i9) {
        System.arraycopy(this.f22535a, this.f22536b, bArr, i8, i9);
        this.f22536b += i9;
    }

    /* renamed from: m */
    public final char m9419m(Charset charset, char[] cArr) {
        int m9416j;
        if (m9410a() >= m9393g(charset) && (m9416j = m9416j(charset)) != 0) {
            long j8 = m9416j >>> 8;
            AbstractC3487a.m6349p(j8, "out of range: %s", (j8 >> 32) == 0);
            int i8 = (int) j8;
            if (!Character.isSupplementaryCodePoint(i8)) {
                long j9 = i8;
                char c6 = (char) j9;
                AbstractC3487a.m6349p(j9, "Out of range: %s", ((long) c6) == j9);
                for (char c8 : cArr) {
                    if (c8 == c6) {
                        this.f22536b = AbstractC6437i.m11050z(m9416j & 255) + this.f22536b;
                        return c6;
                    }
                }
            }
        }
        return (char) 0;
    }

    /* renamed from: n */
    public final int m9420n() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        int i9 = i8 + 1;
        this.f22536b = i9;
        int i10 = (bArr[i8] & 255) << 24;
        int i11 = i8 + 2;
        this.f22536b = i11;
        int i12 = ((bArr[i9] & 255) << 16) | i10;
        int i13 = i8 + 3;
        this.f22536b = i13;
        int i14 = i12 | ((bArr[i11] & 255) << 8);
        this.f22536b = i8 + 4;
        return (bArr[i13] & 255) | i14;
    }

    /* renamed from: o */
    public final String m9421o(Charset charset) {
        int i8;
        AbstractC3489c.m6488y("Unsupported charset: " + charset, f22534f.contains(charset));
        if (m9410a() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            m9404J();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i8 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i8 = 2;
        }
        int i9 = this.f22536b;
        while (true) {
            int i10 = this.f22537c;
            if (i9 >= i10 - (i8 - 1)) {
                i9 = i10;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && AbstractC5617G.m9272Q(this.f22535a[i9])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.f22535a;
                if (bArr[i9] == 0 && AbstractC5617G.m9272Q(bArr[i9 + 1])) {
                    break;
                }
            }
            if (charset.equals(StandardCharsets.UTF_16LE)) {
                byte[] bArr2 = this.f22535a;
                if (bArr2[i9 + 1] == 0 && AbstractC5617G.m9272Q(bArr2[i9])) {
                    break;
                }
            }
            i9 += i8;
        }
        String m9432z = m9432z(i9 - this.f22536b, charset);
        if (this.f22536b != this.f22537c && m9419m(charset, f22532d) == '\r') {
            m9419m(charset, f22533e);
        }
        return m9432z;
    }

    /* renamed from: p */
    public final int m9422p() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        int i9 = i8 + 1;
        this.f22536b = i9;
        int i10 = bArr[i8] & 255;
        int i11 = i8 + 2;
        this.f22536b = i11;
        int i12 = ((bArr[i9] & 255) << 8) | i10;
        int i13 = i8 + 3;
        this.f22536b = i13;
        int i14 = i12 | ((bArr[i11] & 255) << 16);
        this.f22536b = i8 + 4;
        return ((bArr[i13] & 255) << 24) | i14;
    }

    /* renamed from: q */
    public final long m9423q() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        this.f22536b = i8 + 1;
        this.f22536b = i8 + 2;
        this.f22536b = i8 + 3;
        long j8 = (bArr[i8] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f22536b = i8 + 4;
        long j9 = j8 | ((bArr[r8] & 255) << 24);
        this.f22536b = i8 + 5;
        long j10 = j9 | ((bArr[r7] & 255) << 32);
        this.f22536b = i8 + 6;
        long j11 = j10 | ((bArr[r8] & 255) << 40);
        this.f22536b = i8 + 7;
        long j12 = j11 | ((bArr[r7] & 255) << 48);
        this.f22536b = i8 + 8;
        return ((bArr[r8] & 255) << 56) | j12;
    }

    /* renamed from: r */
    public final short m9424r() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        int i9 = i8 + 1;
        this.f22536b = i9;
        int i10 = bArr[i8] & 255;
        this.f22536b = i8 + 2;
        return (short) (((bArr[i9] & 255) << 8) | i10);
    }

    /* renamed from: s */
    public final long m9425s() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        this.f22536b = i8 + 1;
        this.f22536b = i8 + 2;
        long j8 = (bArr[i8] & 255) | ((bArr[r2] & 255) << 8);
        this.f22536b = i8 + 3;
        long j9 = j8 | ((bArr[r7] & 255) << 16);
        this.f22536b = i8 + 4;
        return ((bArr[r2] & 255) << 24) | j9;
    }

    /* renamed from: t */
    public final int m9426t() {
        int m9422p = m9422p();
        if (m9422p >= 0) {
            return m9422p;
        }
        throw new IllegalStateException(AbstractC10303E.m16467u(m9422p, "Top bit not zero: "));
    }

    /* renamed from: u */
    public final int m9427u() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        int i9 = i8 + 1;
        this.f22536b = i9;
        int i10 = bArr[i8] & 255;
        this.f22536b = i8 + 2;
        return ((bArr[i9] & 255) << 8) | i10;
    }

    /* renamed from: v */
    public final long m9428v() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        this.f22536b = i8 + 1;
        this.f22536b = i8 + 2;
        long j8 = ((bArr[i8] & 255) << 56) | ((bArr[r2] & 255) << 48);
        this.f22536b = i8 + 3;
        long j9 = j8 | ((bArr[r7] & 255) << 40);
        this.f22536b = i8 + 4;
        long j10 = j9 | ((bArr[r2] & 255) << 32);
        this.f22536b = i8 + 5;
        long j11 = j10 | ((bArr[r7] & 255) << 24);
        this.f22536b = i8 + 6;
        long j12 = j11 | ((bArr[r2] & 255) << 16);
        this.f22536b = i8 + 7;
        long j13 = j12 | ((bArr[r7] & 255) << 8);
        this.f22536b = i8 + 8;
        return (bArr[r2] & 255) | j13;
    }

    /* renamed from: w */
    public final String m9429w() {
        if (m9410a() == 0) {
            return null;
        }
        int i8 = this.f22536b;
        while (i8 < this.f22537c && this.f22535a[i8] != 0) {
            i8++;
        }
        byte[] bArr = this.f22535a;
        int i9 = this.f22536b;
        String str = AbstractC5617G.f22445a;
        String str2 = new String(bArr, i9, i8 - i9, StandardCharsets.UTF_8);
        this.f22536b = i8;
        if (i8 < this.f22537c) {
            this.f22536b = i8 + 1;
        }
        return str2;
    }

    /* renamed from: x */
    public final String m9430x(int i8) {
        if (i8 == 0) {
            return "";
        }
        int i9 = this.f22536b;
        int i10 = (i9 + i8) - 1;
        int i11 = (i10 >= this.f22537c || this.f22535a[i10] != 0) ? i8 : i8 - 1;
        byte[] bArr = this.f22535a;
        String str = AbstractC5617G.f22445a;
        String str2 = new String(bArr, i9, i11, StandardCharsets.UTF_8);
        this.f22536b += i8;
        return str2;
    }

    /* renamed from: y */
    public final short m9431y() {
        byte[] bArr = this.f22535a;
        int i8 = this.f22536b;
        int i9 = i8 + 1;
        this.f22536b = i9;
        int i10 = (bArr[i8] & 255) << 8;
        this.f22536b = i8 + 2;
        return (short) ((bArr[i9] & 255) | i10);
    }

    /* renamed from: z */
    public final String m9432z(int i8, Charset charset) {
        String str = new String(this.f22535a, this.f22536b, i8, charset);
        this.f22536b += i8;
        return str;
    }

    public C5642y(int i8) {
        this.f22535a = new byte[i8];
        this.f22537c = i8;
    }

    public C5642y(byte[] bArr) {
        this.f22535a = bArr;
        this.f22537c = bArr.length;
    }

    public C5642y(int i8, byte[] bArr) {
        this.f22535a = bArr;
        this.f22537c = i8;
    }
}
