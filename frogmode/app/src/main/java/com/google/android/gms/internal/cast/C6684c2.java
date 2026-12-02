package com.google.android.gms.internal.cast;

import java.util.logging.Level;
import java.util.logging.Logger;
import p003A2.C0052V;

/* renamed from: com.google.android.gms.internal.cast.c2 */
/* loaded from: classes3.dex */
public final class C6684c2 extends AbstractC6773z {

    /* renamed from: f */
    public static final Logger f26970f = Logger.getLogger(C6684c2.class.getName());

    /* renamed from: g */
    public static final boolean f26971g = AbstractC6659W2.f26919e;

    /* renamed from: b */
    public C6768x2 f26972b;

    /* renamed from: c */
    public final byte[] f26973c;

    /* renamed from: d */
    public final int f26974d;

    /* renamed from: e */
    public int f26975e;

    public C6684c2(int i8, byte[] bArr) {
        int length = bArr.length;
        if (((length - i8) | i8) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i8)));
        }
        this.f26973c = bArr;
        this.f26975e = 0;
        this.f26974d = i8;
    }

    /* renamed from: R */
    public static int m11913R(int i8) {
        if (i8 >= 0) {
            return m11915T(i8);
        }
        return 10;
    }

    /* renamed from: S */
    public static int m11914S(String str) {
        int length;
        try {
            length = AbstractC6667Y2.m11906c(str);
        } catch (C6663X2 unused) {
            length = str.getBytes(AbstractC6732o2.f27140a).length;
        }
        return m11915T(length) + length;
    }

    /* renamed from: T */
    public static int m11915T(int i8) {
        if ((i8 & (-128)) == 0) {
            return 1;
        }
        if ((i8 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i8) == 0) {
            return 3;
        }
        return (i8 & (-268435456)) == 0 ? 4 : 5;
    }

    /* renamed from: U */
    public static int m11916U(long j8) {
        int i8;
        if (((-128) & j8) == 0) {
            return 1;
        }
        if (j8 < 0) {
            return 10;
        }
        if (((-34359738368L) & j8) != 0) {
            j8 >>>= 28;
            i8 = 6;
        } else {
            i8 = 2;
        }
        if (((-2097152) & j8) != 0) {
            j8 >>>= 14;
            i8 += 2;
        }
        return (j8 & (-16384)) != 0 ? i8 + 1 : i8;
    }

    /* renamed from: F */
    public final void m11917F(byte b8) {
        try {
            byte[] bArr = this.f26973c;
            int i8 = this.f26975e;
            this.f26975e = i8 + 1;
            bArr[i8] = b8;
        } catch (IndexOutOfBoundsException e3) {
            throw new C0052V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26975e), Integer.valueOf(this.f26974d), 1), e3);
        }
    }

    /* renamed from: G */
    public final void m11918G(int i8, byte[] bArr) {
        try {
            System.arraycopy(bArr, 0, this.f26973c, this.f26975e, i8);
            this.f26975e += i8;
        } catch (IndexOutOfBoundsException e3) {
            throw new C0052V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26975e), Integer.valueOf(this.f26974d), Integer.valueOf(i8)), e3);
        }
    }

    /* renamed from: H */
    public final void m11919H(int i8, C6680b2 c6680b2) {
        m11926O((i8 << 3) | 2);
        m11926O(c6680b2.mo11911h());
        m11918G(c6680b2.mo11911h(), c6680b2.f26965n);
    }

    /* renamed from: I */
    public final void m11920I(int i8, int i9) {
        m11926O((i8 << 3) | 5);
        m11921J(i9);
    }

    /* renamed from: J */
    public final void m11921J(int i8) {
        try {
            byte[] bArr = this.f26973c;
            int i9 = this.f26975e;
            int i10 = i9 + 1;
            this.f26975e = i10;
            bArr[i9] = (byte) (i8 & 255);
            int i11 = i9 + 2;
            this.f26975e = i11;
            bArr[i10] = (byte) ((i8 >> 8) & 255);
            int i12 = i9 + 3;
            this.f26975e = i12;
            bArr[i11] = (byte) ((i8 >> 16) & 255);
            this.f26975e = i9 + 4;
            bArr[i12] = (byte) ((i8 >> 24) & 255);
        } catch (IndexOutOfBoundsException e3) {
            throw new C0052V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26975e), Integer.valueOf(this.f26974d), 1), e3);
        }
    }

    /* renamed from: K */
    public final void m11922K(int i8, long j8) {
        m11926O((i8 << 3) | 1);
        m11923L(j8);
    }

    /* renamed from: L */
    public final void m11923L(long j8) {
        try {
            byte[] bArr = this.f26973c;
            int i8 = this.f26975e;
            int i9 = i8 + 1;
            this.f26975e = i9;
            bArr[i8] = (byte) (((int) j8) & 255);
            int i10 = i8 + 2;
            this.f26975e = i10;
            bArr[i9] = (byte) (((int) (j8 >> 8)) & 255);
            int i11 = i8 + 3;
            this.f26975e = i11;
            bArr[i10] = (byte) (((int) (j8 >> 16)) & 255);
            int i12 = i8 + 4;
            this.f26975e = i12;
            bArr[i11] = (byte) (((int) (j8 >> 24)) & 255);
            int i13 = i8 + 5;
            this.f26975e = i13;
            bArr[i12] = (byte) (((int) (j8 >> 32)) & 255);
            int i14 = i8 + 6;
            this.f26975e = i14;
            bArr[i13] = (byte) (((int) (j8 >> 40)) & 255);
            int i15 = i8 + 7;
            this.f26975e = i15;
            bArr[i14] = (byte) (((int) (j8 >> 48)) & 255);
            this.f26975e = i8 + 8;
            bArr[i15] = (byte) (((int) (j8 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e3) {
            throw new C0052V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26975e), Integer.valueOf(this.f26974d), 1), e3);
        }
    }

    /* renamed from: M */
    public final void m11924M(int i8, String str) {
        m11926O((i8 << 3) | 2);
        int i9 = this.f26975e;
        try {
            int m11915T = m11915T(str.length() * 3);
            int m11915T2 = m11915T(str.length());
            byte[] bArr = this.f26973c;
            int i10 = this.f26974d;
            if (m11915T2 != m11915T) {
                m11926O(AbstractC6667Y2.m11906c(str));
                int i11 = this.f26975e;
                this.f26975e = AbstractC6667Y2.m11905b(str, bArr, i11, i10 - i11);
            } else {
                int i12 = i9 + m11915T2;
                this.f26975e = i12;
                int m11905b = AbstractC6667Y2.m11905b(str, bArr, i12, i10 - i12);
                this.f26975e = i9;
                m11926O((m11905b - i9) - m11915T2);
                this.f26975e = m11905b;
            }
        } catch (C6663X2 e3) {
            this.f26975e = i9;
            f26970f.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(AbstractC6732o2.f27140a);
            try {
                int length = bytes.length;
                m11926O(length);
                m11918G(length, bytes);
            } catch (IndexOutOfBoundsException e8) {
                throw new C0052V(e8);
            }
        } catch (IndexOutOfBoundsException e9) {
            throw new C0052V(e9);
        }
    }

    /* renamed from: N */
    public final void m11925N(int i8, int i9) {
        m11926O((i8 << 3) | i9);
    }

    /* renamed from: O */
    public final void m11926O(int i8) {
        while (true) {
            int i9 = i8 & (-128);
            byte[] bArr = this.f26973c;
            if (i9 == 0) {
                int i10 = this.f26975e;
                this.f26975e = i10 + 1;
                bArr[i10] = (byte) i8;
                return;
            } else {
                try {
                    int i11 = this.f26975e;
                    this.f26975e = i11 + 1;
                    bArr[i11] = (byte) ((i8 & 127) | 128);
                    i8 >>>= 7;
                } catch (IndexOutOfBoundsException e3) {
                    throw new C0052V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26975e), Integer.valueOf(this.f26974d), 1), e3);
                }
            }
            throw new C0052V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26975e), Integer.valueOf(this.f26974d), 1), e3);
        }
    }

    /* renamed from: P */
    public final void m11927P(int i8, long j8) {
        m11926O(i8 << 3);
        m11928Q(j8);
    }

    /* renamed from: Q */
    public final void m11928Q(long j8) {
        byte[] bArr = this.f26973c;
        boolean z8 = f26971g;
        int i8 = this.f26974d;
        if (!z8 || i8 - this.f26975e < 10) {
            while ((j8 & (-128)) != 0) {
                try {
                    int i9 = this.f26975e;
                    this.f26975e = i9 + 1;
                    bArr[i9] = (byte) ((((int) j8) & 127) | 128);
                    j8 >>>= 7;
                } catch (IndexOutOfBoundsException e3) {
                    throw new C0052V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26975e), Integer.valueOf(i8), 1), e3);
                }
            }
            int i10 = this.f26975e;
            this.f26975e = i10 + 1;
            bArr[i10] = (byte) j8;
            return;
        }
        while (true) {
            int i11 = (int) j8;
            if ((j8 & (-128)) == 0) {
                int i12 = this.f26975e;
                this.f26975e = 1 + i12;
                AbstractC6659W2.f26917c.mo11881d(bArr, AbstractC6659W2.f26920f + i12, (byte) i11);
                return;
            }
            int i13 = this.f26975e;
            this.f26975e = i13 + 1;
            AbstractC6659W2.f26917c.mo11881d(bArr, AbstractC6659W2.f26920f + i13, (byte) ((i11 & 127) | 128));
            j8 >>>= 7;
        }
    }
}
