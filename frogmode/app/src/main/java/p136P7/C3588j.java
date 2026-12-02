package p136P7;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p008B.AbstractC0203L;
import p050F6.AbstractC1145n;
import p144Q7.AbstractC3705a;
import p144Q7.AbstractC3706b;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p349o.AbstractC10303E;

/* renamed from: P7.j */
/* loaded from: classes.dex */
public final class C3588j implements InterfaceC3590l, InterfaceC3589k, Cloneable, ByteChannel, AutoCloseable {

    /* renamed from: m */
    public C3570F f12990m;

    /* renamed from: n */
    public long f12991n;

    /* renamed from: A */
    public final byte[] m6640A(long j8) {
        if (j8 < 0 || j8 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount: ").toString());
        }
        if (this.f12991n < j8) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j8];
        m6643F(bArr);
        return bArr;
    }

    /* renamed from: B */
    public final C3591m m6641B(long j8) {
        if (j8 < 0 || j8 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount: ").toString());
        }
        if (this.f12991n < j8) {
            throw new EOFException();
        }
        if (j8 < 4096) {
            return new C3591m(m6640A(j8));
        }
        C3591m m6651T = m6651T((int) j8);
        m6650S(j8);
        return m6651T;
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: D */
    public final long mo6563D(C3567C c3567c) {
        long j8 = this.f12991n;
        if (j8 > 0) {
            c3567c.mo1208x(this, j8);
        }
        return j8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        r2 = r22.f12991n - r11;
        r22.f12991n = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a8, code lost:
    
        if (r12 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00aa, code lost:
    
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ad, code lost:
    
        if (r11 >= r4) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
    
        if (r2 == r19) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b3, code lost:
    
        if (r12 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b5, code lost:
    
        r2 = "Expected a digit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ba, code lost:
    
        r2 = p008B.AbstractC0203L.m518s(r2, " but was 0x");
        r4 = m6669l(r19);
        r5 = p144Q7.AbstractC3706b.f13432a;
        r6 = r5[(r4 >> 4) & 15];
        r4 = r5[r4 & 15];
        r1 = new char[2];
        r1[0] = r6;
        r1[r17] = r4;
        r2.append(new java.lang.String(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e9, code lost:
    
        throw new java.lang.NumberFormatException(r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b8, code lost:
    
        r2 = "Expected a digit or '-'";
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ef, code lost:
    
        throw new java.io.EOFException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f0, code lost:
    
        if (r12 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f2, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f4, code lost:
    
        return -r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ac, code lost:
    
        r4 = 1;
     */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m6642E() {
        long j8;
        char c6;
        byte b8;
        byte b9 = 48;
        long j9 = 0;
        if (this.f12991n == 0) {
            throw new EOFException();
        }
        long j10 = -7;
        long j11 = 0;
        int i8 = 0;
        boolean z8 = false;
        boolean z9 = false;
        loop0: while (true) {
            C3570F c3570f = this.f12990m;
            AbstractC5444k.m9025e(c3570f);
            int i9 = c3570f.f12945b;
            int i10 = c3570f.f12946c;
            while (i9 < i10) {
                c6 = 1;
                b8 = c3570f.f12944a[i9];
                if (b8 >= b9 && b8 <= 57) {
                    int i11 = 48 - b8;
                    if (j11 < -922337203685477580L) {
                        break loop0;
                    }
                    j8 = j9;
                    if (j11 == -922337203685477580L && i11 < j10) {
                        break loop0;
                    }
                    j11 = (j11 * 10) + i11;
                } else {
                    j8 = j9;
                    if (b8 != 45 || i8 != 0) {
                        z9 = true;
                        break;
                    }
                    j10--;
                    z8 = true;
                }
                i9++;
                i8++;
                j9 = j8;
                b9 = 48;
            }
            j8 = j9;
            c6 = 1;
            if (i9 == i10) {
                this.f12990m = c3570f.m6585a();
                AbstractC3571G.m6589a(c3570f);
            } else {
                c3570f.f12945b = i9;
            }
            if (z9 || this.f12990m == null) {
                break;
            }
            j9 = j8;
            b9 = 48;
        }
        C3588j c3588j = new C3588j();
        c3588j.m6658a0(j11);
        c3588j.m6657Z(b8);
        if (!z8) {
            c3588j.m6674z();
        }
        throw new NumberFormatException("Number too large: ".concat(c3588j.mo6583v()));
    }

    /* renamed from: F */
    public final void m6643F(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "sink");
        int i8 = 0;
        while (i8 < bArr.length) {
            int m6672t = m6672t(bArr, i8, bArr.length - i8);
            if (m6672t == -1) {
                throw new EOFException();
            }
            i8 += m6672t;
        }
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: G */
    public final C3569E mo6566G() {
        return AbstractC3580b.m6625c(new C3566B(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4 A[EDGE_INSN: B:40:0x00a4->B:37:0x00a4 BREAK  A[LOOP:0: B:4:0x0012->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m6644H() {
        int i8;
        if (this.f12991n == 0) {
            throw new EOFException();
        }
        long j8 = 0;
        int i9 = 0;
        boolean z8 = false;
        do {
            C3570F c3570f = this.f12990m;
            AbstractC5444k.m9025e(c3570f);
            int i10 = c3570f.f12945b;
            int i11 = c3570f.f12946c;
            while (i10 < i11) {
                byte b8 = c3570f.f12944a[i10];
                if (b8 >= 48 && b8 <= 57) {
                    i8 = b8 - 48;
                } else if (b8 >= 97 && b8 <= 102) {
                    i8 = b8 - 87;
                } else if (b8 >= 65 && b8 <= 70) {
                    i8 = b8 - 55;
                } else {
                    if (i9 == 0) {
                        char[] cArr = AbstractC3706b.f13432a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b8 >> 4) & 15], cArr[b8 & 15]})));
                    }
                    z8 = true;
                    if (i10 != i11) {
                        this.f12990m = c3570f.m6585a();
                        AbstractC3571G.m6589a(c3570f);
                    } else {
                        c3570f.f12945b = i10;
                    }
                    if (!z8) {
                        break;
                    }
                }
                if ((j8 & (-1152921504606846976L)) != 0) {
                    C3588j c3588j = new C3588j();
                    c3588j.m6660b0(j8);
                    c3588j.m6657Z(b8);
                    throw new NumberFormatException("Number too large: ".concat(c3588j.mo6583v()));
                }
                j8 = (j8 << 4) | i8;
                i10++;
                i9++;
            }
            if (i10 != i11) {
            }
            if (!z8) {
            }
        } while (this.f12990m != null);
        this.f12991n -= i9;
        return j8;
    }

    /* renamed from: J */
    public final int m6645J() {
        if (this.f12991n < 4) {
            throw new EOFException();
        }
        C3570F c3570f = this.f12990m;
        AbstractC5444k.m9025e(c3570f);
        int i8 = c3570f.f12945b;
        int i9 = c3570f.f12946c;
        if (i9 - i8 < 4) {
            return ((m6674z() & 255) << 24) | ((m6674z() & 255) << 16) | ((m6674z() & 255) << 8) | (m6674z() & 255);
        }
        byte[] bArr = c3570f.f12944a;
        int i10 = i8 + 3;
        int i11 = ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 2] & 255) << 8);
        int i12 = i8 + 4;
        int i13 = i11 | (bArr[i10] & 255);
        this.f12991n -= 4;
        if (i12 != i9) {
            c3570f.f12945b = i12;
            return i13;
        }
        this.f12990m = c3570f.m6585a();
        AbstractC3571G.m6589a(c3570f);
        return i13;
    }

    @Override // p136P7.InterfaceC3589k
    /* renamed from: K */
    public final /* bridge */ /* synthetic */ InterfaceC3589k mo6556K(String str) {
        m6666f0(str);
        return this;
    }

    @Override // p136P7.InterfaceC3589k
    /* renamed from: L */
    public final /* bridge */ /* synthetic */ InterfaceC3589k mo6557L(long j8) {
        m6658a0(j8);
        return this;
    }

    /* renamed from: M */
    public final long m6646M() {
        if (this.f12991n < 8) {
            throw new EOFException();
        }
        C3570F c3570f = this.f12990m;
        AbstractC5444k.m9025e(c3570f);
        int i8 = c3570f.f12945b;
        int i9 = c3570f.f12946c;
        if (i9 - i8 < 8) {
            return ((m6645J() & 4294967295L) << 32) | (4294967295L & m6645J());
        }
        byte[] bArr = c3570f.f12944a;
        int i10 = i8 + 7;
        long j8 = ((bArr[i8] & 255) << 56) | ((bArr[i8 + 1] & 255) << 48) | ((bArr[i8 + 2] & 255) << 40) | ((bArr[i8 + 3] & 255) << 32) | ((bArr[i8 + 4] & 255) << 24) | ((bArr[i8 + 5] & 255) << 16) | ((bArr[i8 + 6] & 255) << 8);
        int i11 = i8 + 8;
        long j9 = (bArr[i10] & 255) | j8;
        this.f12991n -= 8;
        if (i11 != i9) {
            c3570f.f12945b = i11;
            return j9;
        }
        this.f12990m = c3570f.m6585a();
        AbstractC3571G.m6589a(c3570f);
        return j9;
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: N */
    public final String mo6567N(Charset charset) {
        return m6649R(this.f12991n, charset);
    }

    /* renamed from: O */
    public final short m6647O() {
        if (this.f12991n < 2) {
            throw new EOFException();
        }
        C3570F c3570f = this.f12990m;
        AbstractC5444k.m9025e(c3570f);
        int i8 = c3570f.f12945b;
        int i9 = c3570f.f12946c;
        if (i9 - i8 < 2) {
            return (short) (((m6674z() & 255) << 8) | (m6674z() & 255));
        }
        int i10 = i8 + 1;
        byte[] bArr = c3570f.f12944a;
        int i11 = (bArr[i8] & 255) << 8;
        int i12 = i8 + 2;
        int i13 = (bArr[i10] & 255) | i11;
        this.f12991n -= 2;
        if (i12 == i9) {
            this.f12990m = c3570f.m6585a();
            AbstractC3571G.m6589a(c3570f);
        } else {
            c3570f.f12945b = i12;
        }
        return (short) i13;
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: P */
    public final InputStream mo6568P() {
        return new C3587i(this);
    }

    /* renamed from: Q */
    public final short m6648Q() {
        short m6647O = m6647O();
        return (short) (((m6647O & 255) << 8) | ((65280 & m6647O) >>> 8));
    }

    /* renamed from: R */
    public final String m6649R(long j8, Charset charset) {
        AbstractC5444k.m9028h(charset, "charset");
        if (j8 < 0 || j8 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount: ").toString());
        }
        if (this.f12991n < j8) {
            throw new EOFException();
        }
        if (j8 == 0) {
            return "";
        }
        C3570F c3570f = this.f12990m;
        AbstractC5444k.m9025e(c3570f);
        int i8 = c3570f.f12945b;
        if (i8 + j8 > c3570f.f12946c) {
            return new String(m6640A(j8), charset);
        }
        int i9 = (int) j8;
        String str = new String(c3570f.f12944a, i8, i9, charset);
        int i10 = c3570f.f12945b + i9;
        c3570f.f12945b = i10;
        this.f12991n -= j8;
        if (i10 == c3570f.f12946c) {
            this.f12990m = c3570f.m6585a();
            AbstractC3571G.m6589a(c3570f);
        }
        return str;
    }

    /* renamed from: S */
    public final void m6650S(long j8) {
        while (j8 > 0) {
            C3570F c3570f = this.f12990m;
            if (c3570f == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j8, c3570f.f12946c - c3570f.f12945b);
            long j9 = min;
            this.f12991n -= j9;
            j8 -= j9;
            int i8 = c3570f.f12945b + min;
            c3570f.f12945b = i8;
            if (i8 == c3570f.f12946c) {
                this.f12990m = c3570f.m6585a();
                AbstractC3571G.m6589a(c3570f);
            }
        }
    }

    /* renamed from: T */
    public final C3591m m6651T(int i8) {
        if (i8 == 0) {
            return C3591m.f12992p;
        }
        AbstractC3580b.m6627e(this.f12991n, 0L, i8);
        C3570F c3570f = this.f12990m;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i8) {
            AbstractC5444k.m9025e(c3570f);
            int i12 = c3570f.f12946c;
            int i13 = c3570f.f12945b;
            if (i12 == i13) {
                throw new AssertionError("s.limit == s.pos");
            }
            i10 += i12 - i13;
            i11++;
            c3570f = c3570f.f12949f;
        }
        byte[][] bArr = new byte[i11][];
        int[] iArr = new int[i11 * 2];
        C3570F c3570f2 = this.f12990m;
        int i14 = 0;
        while (i9 < i8) {
            AbstractC5444k.m9025e(c3570f2);
            bArr[i14] = c3570f2.f12944a;
            i9 += c3570f2.f12946c - c3570f2.f12945b;
            iArr[i14] = Math.min(i9, i8);
            iArr[i14 + i11] = c3570f2.f12945b;
            c3570f2.f12947d = true;
            i14++;
            c3570f2 = c3570f2.f12949f;
        }
        return new C3572H(bArr, iArr);
    }

    /* renamed from: U */
    public final C3570F m6652U(int i8) {
        if (i8 < 1 || i8 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C3570F c3570f = this.f12990m;
        if (c3570f == null) {
            C3570F m6590b = AbstractC3571G.m6590b();
            this.f12990m = m6590b;
            m6590b.f12950g = m6590b;
            m6590b.f12949f = m6590b;
            return m6590b;
        }
        C3570F c3570f2 = c3570f.f12950g;
        AbstractC5444k.m9025e(c3570f2);
        if (c3570f2.f12946c + i8 <= 8192 && c3570f2.f12948e) {
            return c3570f2;
        }
        C3570F m6590b2 = AbstractC3571G.m6590b();
        c3570f2.m6586b(m6590b2);
        return m6590b2;
    }

    /* renamed from: V */
    public final void m6653V(int i8, byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "source");
        int i9 = 0;
        long j8 = i8;
        AbstractC3580b.m6627e(bArr.length, 0, j8);
        while (i9 < i8) {
            C3570F m6652U = m6652U(1);
            int min = Math.min(i8 - i9, 8192 - m6652U.f12946c);
            int i10 = i9 + min;
            AbstractC1145n.m2264X(m6652U.f12946c, i9, i10, bArr, m6652U.f12944a);
            m6652U.f12946c += min;
            i9 = i10;
        }
        this.f12991n += j8;
    }

    /* renamed from: W */
    public final void m6654W(C3591m c3591m) {
        AbstractC5444k.m9028h(c3591m, "byteString");
        c3591m.mo6605t(this, c3591m.mo6594e());
    }

    /* renamed from: X */
    public final void m6655X(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "source");
        m6653V(bArr.length, bArr);
    }

    /* renamed from: Y */
    public final void m6656Y(InterfaceC3575K interfaceC3575K) {
        AbstractC5444k.m9028h(interfaceC3575K, "source");
        while (interfaceC3575K.mo1177d(this, 8192L) != -1) {
        }
    }

    /* renamed from: Z */
    public final void m6657Z(int i8) {
        C3570F m6652U = m6652U(1);
        int i9 = m6652U.f12946c;
        m6652U.f12946c = i9 + 1;
        m6652U.f12944a[i9] = (byte) i8;
        this.f12991n++;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return C3577M.f12957d;
    }

    /* renamed from: a0 */
    public final void m6658a0(long j8) {
        boolean z8;
        byte[] bArr;
        if (j8 == 0) {
            m6657Z(48);
            return;
        }
        int i8 = 1;
        if (j8 < 0) {
            j8 = -j8;
            if (j8 < 0) {
                m6666f0("-9223372036854775808");
                return;
            }
            z8 = true;
        } else {
            z8 = false;
        }
        if (j8 >= 100000000) {
            i8 = j8 < 1000000000000L ? j8 < 10000000000L ? j8 < 1000000000 ? 9 : 10 : j8 < 100000000000L ? 11 : 12 : j8 < 1000000000000000L ? j8 < 10000000000000L ? 13 : j8 < 100000000000000L ? 14 : 15 : j8 < 100000000000000000L ? j8 < 10000000000000000L ? 16 : 17 : j8 < 1000000000000000000L ? 18 : 19;
        } else if (j8 >= 10000) {
            i8 = j8 < 1000000 ? j8 < 100000 ? 5 : 6 : j8 < 10000000 ? 7 : 8;
        } else if (j8 >= 100) {
            i8 = j8 < 1000 ? 3 : 4;
        } else if (j8 >= 10) {
            i8 = 2;
        }
        if (z8) {
            i8++;
        }
        C3570F m6652U = m6652U(i8);
        int i9 = m6652U.f12946c + i8;
        while (true) {
            bArr = m6652U.f12944a;
            if (j8 == 0) {
                break;
            }
            long j9 = 10;
            i9--;
            bArr[i9] = AbstractC3705a.f13431a[(int) (j8 % j9)];
            j8 /= j9;
        }
        if (z8) {
            bArr[i9 - 1] = 45;
        }
        m6652U.f12946c += i8;
        this.f12991n += i8;
    }

    /* renamed from: b */
    public final void m6659b() {
        m6650S(this.f12991n);
    }

    /* renamed from: b0 */
    public final void m6660b0(long j8) {
        if (j8 == 0) {
            m6657Z(48);
            return;
        }
        long j9 = (j8 >>> 1) | j8;
        long j10 = j9 | (j9 >>> 2);
        long j11 = j10 | (j10 >>> 4);
        long j12 = j11 | (j11 >>> 8);
        long j13 = j12 | (j12 >>> 16);
        long j14 = j13 | (j13 >>> 32);
        long j15 = j14 - ((j14 >>> 1) & 6148914691236517205L);
        long j16 = ((j15 >>> 2) & 3689348814741910323L) + (j15 & 3689348814741910323L);
        long j17 = ((j16 >>> 4) + j16) & 1085102592571150095L;
        long j18 = j17 + (j17 >>> 8);
        long j19 = j18 + (j18 >>> 16);
        int i8 = (int) ((((j19 & 63) + ((j19 >>> 32) & 63)) + 3) / 4);
        C3570F m6652U = m6652U(i8);
        int i9 = m6652U.f12946c;
        for (int i10 = (i9 + i8) - 1; i10 >= i9; i10--) {
            m6652U.f12944a[i10] = AbstractC3705a.f13431a[(int) (15 & j8)];
            j8 >>>= 4;
        }
        m6652U.f12946c += i8;
        this.f12991n += i8;
    }

    /* renamed from: c */
    public final long m6661c() {
        long j8 = this.f12991n;
        if (j8 == 0) {
            return 0L;
        }
        C3570F c3570f = this.f12990m;
        AbstractC5444k.m9025e(c3570f);
        C3570F c3570f2 = c3570f.f12950g;
        AbstractC5444k.m9025e(c3570f2);
        return (c3570f2.f12946c >= 8192 || !c3570f2.f12948e) ? j8 : j8 - (r3 - c3570f2.f12945b);
    }

    /* renamed from: c0 */
    public final void m6662c0(int i8) {
        C3570F m6652U = m6652U(4);
        int i9 = m6652U.f12946c;
        byte[] bArr = m6652U.f12944a;
        bArr[i9] = (byte) ((i8 >>> 24) & 255);
        bArr[i9 + 1] = (byte) ((i8 >>> 16) & 255);
        bArr[i9 + 2] = (byte) ((i8 >>> 8) & 255);
        bArr[i9 + 3] = (byte) (i8 & 255);
        m6652U.f12946c = i9 + 4;
        this.f12991n += 4;
    }

    public final Object clone() {
        C3588j c3588j = new C3588j();
        if (this.f12991n == 0) {
            return c3588j;
        }
        C3570F c3570f = this.f12990m;
        AbstractC5444k.m9025e(c3570f);
        C3570F m6587c = c3570f.m6587c();
        c3588j.f12990m = m6587c;
        m6587c.f12950g = m6587c;
        m6587c.f12949f = m6587c;
        for (C3570F c3570f2 = c3570f.f12949f; c3570f2 != c3570f; c3570f2 = c3570f2.f12949f) {
            C3570F c3570f3 = m6587c.f12950g;
            AbstractC5444k.m9025e(c3570f3);
            AbstractC5444k.m9025e(c3570f2);
            c3570f3.m6586b(c3570f2.m6587c());
        }
        c3588j.f12991n = this.f12991n;
        return c3588j;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        long j9 = this.f12991n;
        if (j9 == 0) {
            return -1L;
        }
        if (j8 > j9) {
            j8 = j9;
        }
        c3588j.mo1208x(this, j8);
        return j8;
    }

    /* renamed from: d0 */
    public final void m6663d0(int i8) {
        C3570F m6652U = m6652U(2);
        int i9 = m6652U.f12946c;
        byte[] bArr = m6652U.f12944a;
        bArr[i9] = (byte) ((i8 >>> 8) & 255);
        bArr[i9 + 1] = (byte) (i8 & 255);
        m6652U.f12946c = i9 + 2;
        this.f12991n += 2;
    }

    /* renamed from: e */
    public final void m6664e(C3588j c3588j, long j8, long j9) {
        AbstractC5444k.m9028h(c3588j, "out");
        long j10 = j8;
        AbstractC3580b.m6627e(this.f12991n, j10, j9);
        if (j9 == 0) {
            return;
        }
        c3588j.f12991n += j9;
        C3570F c3570f = this.f12990m;
        while (true) {
            AbstractC5444k.m9025e(c3570f);
            long j11 = c3570f.f12946c - c3570f.f12945b;
            if (j10 < j11) {
                break;
            }
            j10 -= j11;
            c3570f = c3570f.f12949f;
        }
        C3570F c3570f2 = c3570f;
        long j12 = j9;
        while (j12 > 0) {
            AbstractC5444k.m9025e(c3570f2);
            C3570F m6587c = c3570f2.m6587c();
            int i8 = m6587c.f12945b + ((int) j10);
            m6587c.f12945b = i8;
            m6587c.f12946c = Math.min(i8 + ((int) j12), m6587c.f12946c);
            C3570F c3570f3 = c3588j.f12990m;
            if (c3570f3 == null) {
                m6587c.f12950g = m6587c;
                m6587c.f12949f = m6587c;
                c3588j.f12990m = m6587c;
            } else {
                C3570F c3570f4 = c3570f3.f12950g;
                AbstractC5444k.m9025e(c3570f4);
                c3570f4.m6586b(m6587c);
            }
            j12 -= m6587c.f12946c - m6587c.f12945b;
            c3570f2 = c3570f2.f12949f;
            j10 = 0;
        }
    }

    /* renamed from: e0 */
    public final void m6665e0(int i8, int i9, String str) {
        char charAt;
        AbstractC5444k.m9028h(str, "string");
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "beginIndex < 0: ").toString());
        }
        if (i9 < i8) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i9, i8, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i9 > str.length()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("endIndex > string.length: ", i9, " > ");
            m16470x.append(str.length());
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
        while (i8 < i9) {
            char charAt2 = str.charAt(i8);
            if (charAt2 < 128) {
                C3570F m6652U = m6652U(1);
                int i10 = m6652U.f12946c - i8;
                int min = Math.min(i9, 8192 - i10);
                int i11 = i8 + 1;
                byte[] bArr = m6652U.f12944a;
                bArr[i8 + i10] = (byte) charAt2;
                while (true) {
                    i8 = i11;
                    if (i8 >= min || (charAt = str.charAt(i8)) >= 128) {
                        break;
                    }
                    i11 = i8 + 1;
                    bArr[i8 + i10] = (byte) charAt;
                }
                int i12 = m6652U.f12946c;
                int i13 = (i10 + i8) - i12;
                m6652U.f12946c = i12 + i13;
                this.f12991n += i13;
            } else {
                if (charAt2 < 2048) {
                    C3570F m6652U2 = m6652U(2);
                    int i14 = m6652U2.f12946c;
                    byte[] bArr2 = m6652U2.f12944a;
                    bArr2[i14] = (byte) ((charAt2 >> 6) | 192);
                    bArr2[i14 + 1] = (byte) ((charAt2 & '?') | 128);
                    m6652U2.f12946c = i14 + 2;
                    this.f12991n += 2;
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    C3570F m6652U3 = m6652U(3);
                    int i15 = m6652U3.f12946c;
                    byte[] bArr3 = m6652U3.f12944a;
                    bArr3[i15] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i15 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i15 + 2] = (byte) ((charAt2 & '?') | 128);
                    m6652U3.f12946c = i15 + 3;
                    this.f12991n += 3;
                } else {
                    int i16 = i8 + 1;
                    char charAt3 = i16 < i9 ? str.charAt(i16) : (char) 0;
                    if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                        m6657Z(63);
                        i8 = i16;
                    } else {
                        int i17 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                        C3570F m6652U4 = m6652U(4);
                        int i18 = m6652U4.f12946c;
                        byte[] bArr4 = m6652U4.f12944a;
                        bArr4[i18] = (byte) ((i17 >> 18) | 240);
                        bArr4[i18 + 1] = (byte) (((i17 >> 12) & 63) | 128);
                        bArr4[i18 + 2] = (byte) (((i17 >> 6) & 63) | 128);
                        bArr4[i18 + 3] = (byte) ((i17 & 63) | 128);
                        m6652U4.f12946c = i18 + 4;
                        this.f12991n += 4;
                        i8 += 2;
                    }
                }
                i8++;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3588j)) {
            return false;
        }
        long j8 = this.f12991n;
        C3588j c3588j = (C3588j) obj;
        if (j8 != c3588j.f12991n) {
            return false;
        }
        if (j8 == 0) {
            return true;
        }
        C3570F c3570f = this.f12990m;
        AbstractC5444k.m9025e(c3570f);
        C3570F c3570f2 = c3588j.f12990m;
        AbstractC5444k.m9025e(c3570f2);
        int i8 = c3570f.f12945b;
        int i9 = c3570f2.f12945b;
        long j9 = 0;
        while (j9 < this.f12991n) {
            long min = Math.min(c3570f.f12946c - i8, c3570f2.f12946c - i9);
            long j10 = 0;
            while (j10 < min) {
                int i10 = i8 + 1;
                byte b8 = c3570f.f12944a[i8];
                int i11 = i9 + 1;
                if (b8 != c3570f2.f12944a[i9]) {
                    return false;
                }
                j10++;
                i9 = i11;
                i8 = i10;
            }
            if (i8 == c3570f.f12946c) {
                C3570F c3570f3 = c3570f.f12949f;
                AbstractC5444k.m9025e(c3570f3);
                i8 = c3570f3.f12945b;
                c3570f = c3570f3;
            }
            if (i9 == c3570f2.f12946c) {
                c3570f2 = c3570f2.f12949f;
                AbstractC5444k.m9025e(c3570f2);
                i9 = c3570f2.f12945b;
            }
            j9 += min;
        }
        return true;
    }

    /* renamed from: f0 */
    public final void m6666f0(String str) {
        AbstractC5444k.m9028h(str, "string");
        m6665e0(0, str.length(), str);
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: g */
    public final C3591m mo6572g() {
        return m6641B(this.f12991n);
    }

    /* renamed from: g0 */
    public final void m6667g0(int i8) {
        if (i8 < 128) {
            m6657Z(i8);
            return;
        }
        if (i8 < 2048) {
            C3570F m6652U = m6652U(2);
            int i9 = m6652U.f12946c;
            byte[] bArr = m6652U.f12944a;
            bArr[i9] = (byte) ((i8 >> 6) | 192);
            bArr[i9 + 1] = (byte) ((i8 & 63) | 128);
            m6652U.f12946c = i9 + 2;
            this.f12991n += 2;
            return;
        }
        if (55296 <= i8 && i8 < 57344) {
            m6657Z(63);
            return;
        }
        if (i8 < 65536) {
            C3570F m6652U2 = m6652U(3);
            int i10 = m6652U2.f12946c;
            byte[] bArr2 = m6652U2.f12944a;
            bArr2[i10] = (byte) ((i8 >> 12) | 224);
            bArr2[i10 + 1] = (byte) (((i8 >> 6) & 63) | 128);
            bArr2[i10 + 2] = (byte) ((i8 & 63) | 128);
            m6652U2.f12946c = i10 + 3;
            this.f12991n += 3;
            return;
        }
        if (i8 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(AbstractC3580b.m6635m(i8)));
        }
        C3570F m6652U3 = m6652U(4);
        int i11 = m6652U3.f12946c;
        byte[] bArr3 = m6652U3.f12944a;
        bArr3[i11] = (byte) ((i8 >> 18) | 240);
        bArr3[i11 + 1] = (byte) (((i8 >> 12) & 63) | 128);
        bArr3[i11 + 2] = (byte) (((i8 >> 6) & 63) | 128);
        bArr3[i11 + 3] = (byte) ((i8 & 63) | 128);
        m6652U3.f12946c = i11 + 4;
        this.f12991n += 4;
    }

    public final int hashCode() {
        C3570F c3570f = this.f12990m;
        if (c3570f == null) {
            return 0;
        }
        int i8 = 1;
        do {
            int i9 = c3570f.f12946c;
            for (int i10 = c3570f.f12945b; i10 < i9; i10++) {
                i8 = (i8 * 31) + c3570f.f12944a[i10];
            }
            c3570f = c3570f.f12949f;
            AbstractC5444k.m9025e(c3570f);
        } while (c3570f != this.f12990m);
        return i8;
    }

    /* renamed from: i */
    public final boolean m6668i() {
        return this.f12991n == 0;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: j */
    public final boolean mo6574j(long j8) {
        return this.f12991n >= j8;
    }

    /* renamed from: l */
    public final byte m6669l(long j8) {
        AbstractC3580b.m6627e(this.f12991n, j8, 1L);
        C3570F c3570f = this.f12990m;
        if (c3570f == null) {
            AbstractC5444k.m9025e(null);
            throw null;
        }
        long j9 = this.f12991n;
        if (j9 - j8 < j8) {
            while (j9 > j8) {
                c3570f = c3570f.f12950g;
                AbstractC5444k.m9025e(c3570f);
                j9 -= c3570f.f12946c - c3570f.f12945b;
            }
            return c3570f.f12944a[(int) ((c3570f.f12945b + j8) - j9)];
        }
        long j10 = 0;
        while (true) {
            int i8 = c3570f.f12946c;
            int i9 = c3570f.f12945b;
            long j11 = (i8 - i9) + j10;
            if (j11 > j8) {
                return c3570f.f12944a[(int) ((i9 + j8) - j10)];
            }
            c3570f = c3570f.f12949f;
            AbstractC5444k.m9025e(c3570f);
            j10 = j11;
        }
    }

    /* renamed from: m */
    public final long m6670m(C3591m c3591m) {
        int i8;
        int i9;
        AbstractC5444k.m9028h(c3591m, "targetBytes");
        C3570F c3570f = this.f12990m;
        if (c3570f == null) {
            return -1L;
        }
        long j8 = this.f12991n;
        byte[] bArr = c3591m.f12993m;
        long j9 = 0;
        if (j8 < 0) {
            while (j8 > 0) {
                c3570f = c3570f.f12950g;
                AbstractC5444k.m9025e(c3570f);
                j8 -= c3570f.f12946c - c3570f.f12945b;
            }
            if (bArr.length == 2) {
                byte b8 = bArr[0];
                byte b9 = bArr[1];
                while (j8 < this.f12991n) {
                    i8 = (int) ((c3570f.f12945b + j9) - j8);
                    int i10 = c3570f.f12946c;
                    while (i8 < i10) {
                        byte b10 = c3570f.f12944a[i8];
                        if (b10 != b8 && b10 != b9) {
                            i8++;
                        }
                        i9 = c3570f.f12945b;
                    }
                    j8 += c3570f.f12946c - c3570f.f12945b;
                    c3570f = c3570f.f12949f;
                    AbstractC5444k.m9025e(c3570f);
                    j9 = j8;
                }
                return -1L;
            }
            while (j8 < this.f12991n) {
                i8 = (int) ((c3570f.f12945b + j9) - j8);
                int i11 = c3570f.f12946c;
                while (i8 < i11) {
                    byte b11 = c3570f.f12944a[i8];
                    for (byte b12 : bArr) {
                        if (b11 == b12) {
                            i9 = c3570f.f12945b;
                        }
                    }
                    i8++;
                }
                j8 += c3570f.f12946c - c3570f.f12945b;
                c3570f = c3570f.f12949f;
                AbstractC5444k.m9025e(c3570f);
                j9 = j8;
            }
            return -1L;
        }
        j8 = 0;
        while (true) {
            long j10 = (c3570f.f12946c - c3570f.f12945b) + j8;
            if (j10 > 0) {
                break;
            }
            c3570f = c3570f.f12949f;
            AbstractC5444k.m9025e(c3570f);
            j8 = j10;
        }
        if (bArr.length == 2) {
            byte b13 = bArr[0];
            byte b14 = bArr[1];
            while (j8 < this.f12991n) {
                i8 = (int) ((c3570f.f12945b + j9) - j8);
                int i12 = c3570f.f12946c;
                while (i8 < i12) {
                    byte b15 = c3570f.f12944a[i8];
                    if (b15 != b13 && b15 != b14) {
                        i8++;
                    }
                    i9 = c3570f.f12945b;
                }
                j8 += c3570f.f12946c - c3570f.f12945b;
                c3570f = c3570f.f12949f;
                AbstractC5444k.m9025e(c3570f);
                j9 = j8;
            }
            return -1L;
        }
        while (j8 < this.f12991n) {
            i8 = (int) ((c3570f.f12945b + j9) - j8);
            int i13 = c3570f.f12946c;
            while (i8 < i13) {
                byte b16 = c3570f.f12944a[i8];
                for (byte b17 : bArr) {
                    if (b16 == b17) {
                        i9 = c3570f.f12945b;
                    }
                }
                i8++;
            }
            j8 += c3570f.f12946c - c3570f.f12945b;
            c3570f = c3570f.f12949f;
            AbstractC5444k.m9025e(c3570f);
            j9 = j8;
        }
        return -1L;
        return (i8 - i9) + j8;
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: o */
    public final byte[] mo6577o() {
        return m6640A(this.f12991n);
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: p */
    public final int mo6578p(C3604z c3604z) {
        AbstractC5444k.m9028h(c3604z, "options");
        int m6871b = AbstractC3705a.m6871b(this, c3604z, false);
        if (m6871b == -1) {
            return -1;
        }
        m6650S(c3604z.f13025m[m6871b].mo6594e());
        return m6871b;
    }

    /* renamed from: q */
    public final boolean m6671q(long j8, C3591m c3591m) {
        AbstractC5444k.m9028h(c3591m, "bytes");
        byte[] bArr = c3591m.f12993m;
        int length = bArr.length;
        if (j8 >= 0 && length >= 0 && this.f12991n - j8 >= length && bArr.length >= length) {
            for (int i8 = 0; i8 < length; i8++) {
                if (m6669l(i8 + j8) == bArr[i8]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        AbstractC5444k.m9028h(byteBuffer, "sink");
        C3570F c3570f = this.f12990m;
        if (c3570f == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), c3570f.f12946c - c3570f.f12945b);
        byteBuffer.put(c3570f.f12944a, c3570f.f12945b, min);
        int i8 = c3570f.f12945b + min;
        c3570f.f12945b = i8;
        this.f12991n -= min;
        if (i8 == c3570f.f12946c) {
            this.f12990m = c3570f.m6585a();
            AbstractC3571G.m6589a(c3570f);
        }
        return min;
    }

    @Override // p136P7.InterfaceC3589k
    /* renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC3589k mo6560s(int i8) {
        m6657Z(i8);
        return this;
    }

    /* renamed from: t */
    public final int m6672t(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "sink");
        AbstractC3580b.m6627e(bArr.length, i8, i9);
        C3570F c3570f = this.f12990m;
        if (c3570f == null) {
            return -1;
        }
        int min = Math.min(i9, c3570f.f12946c - c3570f.f12945b);
        int i10 = c3570f.f12945b;
        AbstractC1145n.m2264X(i8, i10, i10 + min, c3570f.f12944a, bArr);
        int i11 = c3570f.f12945b + min;
        c3570f.f12945b = i11;
        this.f12991n -= min;
        if (i11 == c3570f.f12946c) {
            this.f12990m = c3570f.m6585a();
            AbstractC3571G.m6589a(c3570f);
        }
        return min;
    }

    public final String toString() {
        long j8 = this.f12991n;
        if (j8 <= 2147483647L) {
            return m6651T((int) j8).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f12991n).toString());
    }

    /* renamed from: u */
    public final C3586h m6673u(C3586h c3586h) {
        AbstractC5444k.m9028h(c3586h, "unsafeCursor");
        byte[] bArr = AbstractC3705a.f13431a;
        if (c3586h == AbstractC3580b.f12967a) {
            c3586h = new C3586h();
        }
        if (c3586h.f12982m != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        c3586h.f12982m = this;
        c3586h.f12983n = true;
        return c3586h;
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: v */
    public final String mo6583v() {
        return m6649R(this.f12991n, AbstractC7034a.f28352a);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        AbstractC5444k.m9028h(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i8 = remaining;
        while (i8 > 0) {
            C3570F m6652U = m6652U(1);
            int min = Math.min(i8, 8192 - m6652U.f12946c);
            byteBuffer.get(m6652U.f12944a, m6652U.f12946c, min);
            i8 -= min;
            m6652U.f12946c += min;
        }
        this.f12991n += remaining;
        return remaining;
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: x */
    public final void mo1208x(C3588j c3588j, long j8) {
        C3570F m6590b;
        AbstractC5444k.m9028h(c3588j, "source");
        if (c3588j == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC3580b.m6627e(c3588j.f12991n, 0L, j8);
        while (j8 > 0) {
            C3570F c3570f = c3588j.f12990m;
            AbstractC5444k.m9025e(c3570f);
            int i8 = c3570f.f12946c;
            AbstractC5444k.m9025e(c3588j.f12990m);
            int i9 = 0;
            if (j8 < i8 - r1.f12945b) {
                C3570F c3570f2 = this.f12990m;
                C3570F c3570f3 = c3570f2 != null ? c3570f2.f12950g : null;
                if (c3570f3 != null && c3570f3.f12948e) {
                    if ((c3570f3.f12946c + j8) - (c3570f3.f12947d ? 0 : c3570f3.f12945b) <= 8192) {
                        C3570F c3570f4 = c3588j.f12990m;
                        AbstractC5444k.m9025e(c3570f4);
                        c3570f4.m6588d(c3570f3, (int) j8);
                        c3588j.f12991n -= j8;
                        this.f12991n += j8;
                        return;
                    }
                }
                C3570F c3570f5 = c3588j.f12990m;
                AbstractC5444k.m9025e(c3570f5);
                int i10 = (int) j8;
                if (i10 <= 0 || i10 > c3570f5.f12946c - c3570f5.f12945b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i10 >= 1024) {
                    m6590b = c3570f5.m6587c();
                } else {
                    m6590b = AbstractC3571G.m6590b();
                    int i11 = c3570f5.f12945b;
                    AbstractC1145n.m2270d0(c3570f5.f12944a, m6590b.f12944a, 0, i11, i11 + i10, 2);
                }
                m6590b.f12946c = m6590b.f12945b + i10;
                c3570f5.f12945b += i10;
                C3570F c3570f6 = c3570f5.f12950g;
                AbstractC5444k.m9025e(c3570f6);
                c3570f6.m6586b(m6590b);
                c3588j.f12990m = m6590b;
            }
            C3570F c3570f7 = c3588j.f12990m;
            AbstractC5444k.m9025e(c3570f7);
            long j9 = c3570f7.f12946c - c3570f7.f12945b;
            c3588j.f12990m = c3570f7.m6585a();
            C3570F c3570f8 = this.f12990m;
            if (c3570f8 == null) {
                this.f12990m = c3570f7;
                c3570f7.f12950g = c3570f7;
                c3570f7.f12949f = c3570f7;
            } else {
                C3570F c3570f9 = c3570f8.f12950g;
                AbstractC5444k.m9025e(c3570f9);
                c3570f9.m6586b(c3570f7);
                C3570F c3570f10 = c3570f7.f12950g;
                if (c3570f10 == c3570f7) {
                    throw new IllegalStateException("cannot compact");
                }
                AbstractC5444k.m9025e(c3570f10);
                if (c3570f10.f12948e) {
                    int i12 = c3570f7.f12946c - c3570f7.f12945b;
                    C3570F c3570f11 = c3570f7.f12950g;
                    AbstractC5444k.m9025e(c3570f11);
                    int i13 = 8192 - c3570f11.f12946c;
                    C3570F c3570f12 = c3570f7.f12950g;
                    AbstractC5444k.m9025e(c3570f12);
                    if (!c3570f12.f12947d) {
                        C3570F c3570f13 = c3570f7.f12950g;
                        AbstractC5444k.m9025e(c3570f13);
                        i9 = c3570f13.f12945b;
                    }
                    if (i12 <= i13 + i9) {
                        C3570F c3570f14 = c3570f7.f12950g;
                        AbstractC5444k.m9025e(c3570f14);
                        c3570f7.m6588d(c3570f14, i12);
                        c3570f7.m6585a();
                        AbstractC3571G.m6589a(c3570f7);
                    }
                }
            }
            c3588j.f12991n -= j9;
            this.f12991n += j9;
            j8 -= j9;
        }
    }

    /* renamed from: z */
    public final byte m6674z() {
        if (this.f12991n == 0) {
            throw new EOFException();
        }
        C3570F c3570f = this.f12990m;
        AbstractC5444k.m9025e(c3570f);
        int i8 = c3570f.f12945b;
        int i9 = c3570f.f12946c;
        int i10 = i8 + 1;
        byte b8 = c3570f.f12944a[i8];
        this.f12991n--;
        if (i10 != i9) {
            c3570f.f12945b = i10;
            return b8;
        }
        this.f12990m = c3570f.m6585a();
        AbstractC3571G.m6589a(c3570f);
        return b8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p136P7.InterfaceC3573I
    public final void close() {
    }

    @Override // p136P7.InterfaceC3573I, java.io.Flushable
    public final void flush() {
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: r */
    public final C3588j mo6580r() {
        return this;
    }
}
