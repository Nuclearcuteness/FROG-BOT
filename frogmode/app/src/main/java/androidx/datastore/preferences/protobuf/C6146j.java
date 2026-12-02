package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import p008B.AbstractC0203L;

/* renamed from: androidx.datastore.preferences.protobuf.j */
/* loaded from: classes.dex */
public final class C6146j extends AbstractC6148k {

    /* renamed from: c */
    public final InputStream f24708c;

    /* renamed from: d */
    public final byte[] f24709d;

    /* renamed from: e */
    public int f24710e;

    /* renamed from: f */
    public int f24711f;

    /* renamed from: g */
    public int f24712g;

    /* renamed from: h */
    public int f24713h;

    /* renamed from: i */
    public int f24714i;

    /* renamed from: j */
    public int f24715j = Integer.MAX_VALUE;

    public C6146j(InputStream inputStream) {
        Charset charset = AbstractC6103A.f24613a;
        this.f24708c = inputStream;
        this.f24709d = new byte[4096];
        this.f24710e = 0;
        this.f24712g = 0;
        this.f24714i = 0;
    }

    /* renamed from: A */
    public final byte[] m10462A(int i8) {
        if (i8 == 0) {
            return AbstractC6103A.f24614b;
        }
        if (i8 < 0) {
            throw C6105C.m10316d();
        }
        int i9 = this.f24714i;
        int i10 = this.f24712g;
        int i11 = i9 + i10 + i8;
        if (i11 - Integer.MAX_VALUE > 0) {
            throw new C6105C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i12 = this.f24715j;
        if (i11 > i12) {
            m10471J((i12 - i9) - i10);
            throw C6105C.m10317e();
        }
        int i13 = this.f24710e - i10;
        int i14 = i8 - i13;
        InputStream inputStream = this.f24708c;
        if (i14 >= 4096) {
            try {
                if (i14 > inputStream.available()) {
                    return null;
                }
            } catch (C6105C e3) {
                e3.f24615m = true;
                throw e3;
            }
        }
        byte[] bArr = new byte[i8];
        System.arraycopy(this.f24709d, this.f24712g, bArr, 0, i13);
        this.f24714i += this.f24710e;
        this.f24712g = 0;
        this.f24710e = 0;
        while (i13 < i8) {
            try {
                int read = inputStream.read(bArr, i13, i8 - i13);
                if (read == -1) {
                    throw C6105C.m10317e();
                }
                this.f24714i += read;
                i13 += read;
            } catch (C6105C e8) {
                e8.f24615m = true;
                throw e8;
            }
        }
        return bArr;
    }

    /* renamed from: B */
    public final ArrayList m10463B(int i8) {
        ArrayList arrayList = new ArrayList();
        while (i8 > 0) {
            int min = Math.min(i8, 4096);
            byte[] bArr = new byte[min];
            int i9 = 0;
            while (i9 < min) {
                int read = this.f24708c.read(bArr, i9, min - i9);
                if (read == -1) {
                    throw C6105C.m10317e();
                }
                this.f24714i += read;
                i9 += read;
            }
            i8 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* renamed from: C */
    public final int m10464C() {
        int i8 = this.f24712g;
        if (this.f24710e - i8 < 4) {
            m10470I(4);
            i8 = this.f24712g;
        }
        this.f24712g = i8 + 4;
        byte[] bArr = this.f24709d;
        return ((bArr[i8 + 3] & 255) << 24) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16);
    }

    /* renamed from: D */
    public final long m10465D() {
        int i8 = this.f24712g;
        if (this.f24710e - i8 < 8) {
            m10470I(8);
            i8 = this.f24712g;
        }
        this.f24712g = i8 + 8;
        byte[] bArr = this.f24709d;
        return ((bArr[i8 + 7] & 255) << 56) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16) | ((bArr[i8 + 3] & 255) << 24) | ((bArr[i8 + 4] & 255) << 32) | ((bArr[i8 + 5] & 255) << 40) | ((bArr[i8 + 6] & 255) << 48);
    }

    /* renamed from: E */
    public final int m10466E() {
        int i8;
        int i9 = this.f24712g;
        int i10 = this.f24710e;
        if (i10 != i9) {
            int i11 = i9 + 1;
            byte[] bArr = this.f24709d;
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                this.f24712g = i11;
                return b8;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b8;
                if (i13 < 0) {
                    i8 = i13 ^ (-128);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        i8 = i15 ^ 16256;
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            i8 = (-2080896) ^ i17;
                        } else {
                            i14 = i9 + 5;
                            byte b9 = bArr[i16];
                            int i18 = (i17 ^ (b9 << 28)) ^ 266354560;
                            if (b9 < 0) {
                                i16 = i9 + 6;
                                if (bArr[i14] < 0) {
                                    i14 = i9 + 7;
                                    if (bArr[i16] < 0) {
                                        i16 = i9 + 8;
                                        if (bArr[i14] < 0) {
                                            i14 = i9 + 9;
                                            if (bArr[i16] < 0) {
                                                int i19 = i9 + 10;
                                                if (bArr[i14] >= 0) {
                                                    i12 = i19;
                                                    i8 = i18;
                                                }
                                            }
                                        }
                                    }
                                }
                                i8 = i18;
                            }
                            i8 = i18;
                        }
                        i12 = i16;
                    }
                    i12 = i14;
                }
                this.f24712g = i12;
                return i8;
            }
        }
        return (int) m10468G();
    }

    /* renamed from: F */
    public final long m10467F() {
        long j8;
        long j9;
        long j10;
        long j11;
        int i8 = this.f24712g;
        int i9 = this.f24710e;
        if (i9 != i8) {
            int i10 = i8 + 1;
            byte[] bArr = this.f24709d;
            byte b8 = bArr[i8];
            if (b8 >= 0) {
                this.f24712g = i10;
                return b8;
            }
            if (i9 - i10 >= 9) {
                int i11 = i8 + 2;
                int i12 = (bArr[i10] << 7) ^ b8;
                if (i12 < 0) {
                    j8 = i12 ^ (-128);
                } else {
                    int i13 = i8 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    if (i14 >= 0) {
                        j8 = i14 ^ 16256;
                        i11 = i13;
                    } else {
                        int i15 = i8 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        if (i16 < 0) {
                            j11 = (-2080896) ^ i16;
                        } else {
                            long j12 = i16;
                            i11 = i8 + 5;
                            long j13 = j12 ^ (bArr[i15] << 28);
                            if (j13 >= 0) {
                                j10 = 266354560;
                            } else {
                                i15 = i8 + 6;
                                long j14 = j13 ^ (bArr[i11] << 35);
                                if (j14 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    i11 = i8 + 7;
                                    j13 = j14 ^ (bArr[i15] << 42);
                                    if (j13 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        i15 = i8 + 8;
                                        j14 = j13 ^ (bArr[i11] << 49);
                                        if (j14 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            i11 = i8 + 9;
                                            long j15 = (j14 ^ (bArr[i15] << 56)) ^ 71499008037633920L;
                                            if (j15 < 0) {
                                                int i17 = i8 + 10;
                                                if (bArr[i11] >= 0) {
                                                    i11 = i17;
                                                }
                                            }
                                            j8 = j15;
                                        }
                                    }
                                }
                                j11 = j9 ^ j14;
                            }
                            j8 = j10 ^ j13;
                        }
                        i11 = i15;
                        j8 = j11;
                    }
                }
                this.f24712g = i11;
                return j8;
            }
        }
        return m10468G();
    }

    /* renamed from: G */
    public final long m10468G() {
        long j8 = 0;
        for (int i8 = 0; i8 < 64; i8 += 7) {
            if (this.f24712g == this.f24710e) {
                m10470I(1);
            }
            int i9 = this.f24712g;
            this.f24712g = i9 + 1;
            j8 |= (r3 & Byte.MAX_VALUE) << i8;
            if ((this.f24709d[i9] & 128) == 0) {
                return j8;
            }
        }
        throw C6105C.m10315c();
    }

    /* renamed from: H */
    public final void m10469H() {
        int i8 = this.f24710e + this.f24711f;
        this.f24710e = i8;
        int i9 = this.f24714i + i8;
        int i10 = this.f24715j;
        if (i9 <= i10) {
            this.f24711f = 0;
            return;
        }
        int i11 = i9 - i10;
        this.f24711f = i11;
        this.f24710e = i8 - i11;
    }

    /* renamed from: I */
    public final void m10470I(int i8) {
        if (m10472K(i8)) {
            return;
        }
        if (i8 <= (Integer.MAX_VALUE - this.f24714i) - this.f24712g) {
            throw C6105C.m10317e();
        }
        throw new C6105C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* renamed from: J */
    public final void m10471J(int i8) {
        int i9 = this.f24710e;
        int i10 = this.f24712g;
        if (i8 <= i9 - i10 && i8 >= 0) {
            this.f24712g = i10 + i8;
            return;
        }
        InputStream inputStream = this.f24708c;
        if (i8 < 0) {
            throw C6105C.m10316d();
        }
        int i11 = this.f24714i;
        int i12 = i11 + i10;
        int i13 = i12 + i8;
        int i14 = this.f24715j;
        if (i13 > i14) {
            m10471J((i14 - i11) - i10);
            throw C6105C.m10317e();
        }
        this.f24714i = i12;
        int i15 = i9 - i10;
        this.f24710e = 0;
        this.f24712g = 0;
        while (i15 < i8) {
            long j8 = i8 - i15;
            try {
                try {
                    long skip = inputStream.skip(j8);
                    if (skip < 0 || skip > j8) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i15 += (int) skip;
                    }
                } catch (C6105C e3) {
                    e3.f24615m = true;
                    throw e3;
                }
            } catch (Throwable th) {
                this.f24714i += i15;
                m10469H();
                throw th;
            }
        }
        this.f24714i += i15;
        m10469H();
        if (i15 >= i8) {
            return;
        }
        int i16 = this.f24710e;
        int i17 = i16 - this.f24712g;
        this.f24712g = i16;
        m10470I(1);
        while (true) {
            int i18 = i8 - i17;
            int i19 = this.f24710e;
            if (i18 <= i19) {
                this.f24712g = i18;
                return;
            } else {
                i17 += i19;
                this.f24712g = i19;
                m10470I(1);
            }
        }
    }

    /* renamed from: K */
    public final boolean m10472K(int i8) {
        int i9 = this.f24712g;
        int i10 = i9 + i8;
        int i11 = this.f24710e;
        if (i10 <= i11) {
            throw new IllegalStateException(AbstractC0203L.m513n("refillBuffer() called when ", i8, " bytes were already available in buffer"));
        }
        int i12 = this.f24714i;
        if (i8 <= (Integer.MAX_VALUE - i12) - i9 && i12 + i9 + i8 <= this.f24715j) {
            byte[] bArr = this.f24709d;
            if (i9 > 0) {
                if (i11 > i9) {
                    System.arraycopy(bArr, i9, bArr, 0, i11 - i9);
                }
                this.f24714i += i9;
                this.f24710e -= i9;
                this.f24712g = 0;
            }
            int i13 = this.f24710e;
            int min = Math.min(bArr.length - i13, (Integer.MAX_VALUE - this.f24714i) - i13);
            InputStream inputStream = this.f24708c;
            try {
                int read = inputStream.read(bArr, i13, min);
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f24710e += read;
                    m10469H();
                    if (this.f24710e >= i8) {
                        return true;
                    }
                    return m10472K(i8);
                }
            } catch (C6105C e3) {
                e3.f24615m = true;
                throw e3;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: a */
    public final void mo10435a(int i8) {
        if (this.f24713h != i8) {
            throw new C6105C("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: b */
    public final int mo10436b() {
        return this.f24714i + this.f24712g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: c */
    public final boolean mo10437c() {
        return this.f24712g == this.f24710e && !m10472K(1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: d */
    public final void mo10438d(int i8) {
        this.f24715j = i8;
        m10469H();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: e */
    public final int mo10439e(int i8) {
        if (i8 < 0) {
            throw C6105C.m10316d();
        }
        int i9 = this.f24714i + this.f24712g + i8;
        if (i9 < 0) {
            throw new C6105C("Failed to parse the message.");
        }
        int i10 = this.f24715j;
        if (i9 > i10) {
            throw C6105C.m10317e();
        }
        this.f24715j = i9;
        m10469H();
        return i10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: f */
    public final boolean mo10440f() {
        return m10467F() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: g */
    public final C6140g mo10441g() {
        int m10466E = m10466E();
        int i8 = this.f24710e;
        int i9 = this.f24712g;
        int i10 = i8 - i9;
        byte[] bArr = this.f24709d;
        if (m10466E <= i10 && m10466E > 0) {
            C6140g m10424h = C6140g.m10424h(bArr, i9, m10466E);
            this.f24712g += m10466E;
            return m10424h;
        }
        if (m10466E == 0) {
            return C6140g.f24691o;
        }
        if (m10466E < 0) {
            throw C6105C.m10316d();
        }
        byte[] m10462A = m10462A(m10466E);
        if (m10462A != null) {
            return C6140g.m10424h(m10462A, 0, m10462A.length);
        }
        int i11 = this.f24712g;
        int i12 = this.f24710e;
        int i13 = i12 - i11;
        this.f24714i += i12;
        this.f24712g = 0;
        this.f24710e = 0;
        ArrayList m10463B = m10463B(m10466E - i13);
        byte[] bArr2 = new byte[m10466E];
        System.arraycopy(bArr, i11, bArr2, 0, i13);
        int size = m10463B.size();
        int i14 = 0;
        while (i14 < size) {
            Object obj = m10463B.get(i14);
            i14++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, i13, bArr3.length);
            i13 += bArr3.length;
        }
        C6140g c6140g = C6140g.f24691o;
        return new C6140g(bArr2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: h */
    public final double mo10442h() {
        return Double.longBitsToDouble(m10465D());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: i */
    public final int mo10443i() {
        return m10466E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: j */
    public final int mo10444j() {
        return m10464C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: k */
    public final long mo10445k() {
        return m10465D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: l */
    public final float mo10446l() {
        return Float.intBitsToFloat(m10464C());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: m */
    public final int mo10447m() {
        return m10466E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: n */
    public final long mo10448n() {
        return m10467F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: o */
    public final int mo10449o() {
        return m10464C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: p */
    public final long mo10450p() {
        return m10465D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: q */
    public final int mo10451q() {
        int m10466E = m10466E();
        return (-(m10466E & 1)) ^ (m10466E >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: r */
    public final long mo10452r() {
        long m10467F = m10467F();
        return (-(m10467F & 1)) ^ (m10467F >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: s */
    public final String mo10453s() {
        int m10466E = m10466E();
        byte[] bArr = this.f24709d;
        if (m10466E > 0) {
            int i8 = this.f24710e;
            int i9 = this.f24712g;
            if (m10466E <= i8 - i9) {
                String str = new String(bArr, i9, m10466E, AbstractC6103A.f24613a);
                this.f24712g += m10466E;
                return str;
            }
        }
        if (m10466E == 0) {
            return "";
        }
        if (m10466E < 0) {
            throw C6105C.m10316d();
        }
        if (m10466E > this.f24710e) {
            return new String(m10473z(m10466E), AbstractC6103A.f24613a);
        }
        m10470I(m10466E);
        String str2 = new String(bArr, this.f24712g, m10466E, AbstractC6103A.f24613a);
        this.f24712g += m10466E;
        return str2;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: t */
    public final String mo10454t() {
        int m10466E = m10466E();
        int i8 = this.f24712g;
        int i9 = this.f24710e;
        int i10 = i9 - i8;
        byte[] bArr = this.f24709d;
        if (m10466E <= i10 && m10466E > 0) {
            this.f24712g = i8 + m10466E;
        } else {
            if (m10466E == 0) {
                return "";
            }
            if (m10466E < 0) {
                throw C6105C.m10316d();
            }
            i8 = 0;
            if (m10466E <= i9) {
                m10470I(m10466E);
                this.f24712g = m10466E;
            } else {
                bArr = m10473z(m10466E);
            }
        }
        return AbstractC6163r0.f24742a.mo6419v(bArr, i8, m10466E);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: u */
    public final int mo10455u() {
        if (mo10437c()) {
            this.f24713h = 0;
            return 0;
        }
        int m10466E = m10466E();
        this.f24713h = m10466E;
        if ((m10466E >>> 3) != 0) {
            return m10466E;
        }
        throw new C6105C("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: v */
    public final int mo10456v() {
        return m10466E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: w */
    public final long mo10457w() {
        return m10467F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: x */
    public final boolean mo10458x(int i8) {
        int i9 = i8 & 7;
        int i10 = 0;
        if (i9 != 0) {
            if (i9 == 1) {
                m10471J(8);
                return true;
            }
            if (i9 == 2) {
                m10471J(m10466E());
                return true;
            }
            if (i9 == 3) {
                m10475y();
                mo10435a(((i8 >>> 3) << 3) | 4);
                return true;
            }
            if (i9 == 4) {
                return false;
            }
            if (i9 != 5) {
                throw C6105C.m10314b();
            }
            m10471J(4);
            return true;
        }
        int i11 = this.f24710e - this.f24712g;
        byte[] bArr = this.f24709d;
        if (i11 >= 10) {
            while (i10 < 10) {
                int i12 = this.f24712g;
                this.f24712g = i12 + 1;
                if (bArr[i12] < 0) {
                    i10++;
                }
            }
            throw C6105C.m10315c();
        }
        while (i10 < 10) {
            if (this.f24712g == this.f24710e) {
                m10470I(1);
            }
            int i13 = this.f24712g;
            this.f24712g = i13 + 1;
            if (bArr[i13] < 0) {
                i10++;
            }
        }
        throw C6105C.m10315c();
        return true;
    }

    /* renamed from: z */
    public final byte[] m10473z(int i8) {
        byte[] m10462A = m10462A(i8);
        if (m10462A != null) {
            return m10462A;
        }
        int i9 = this.f24712g;
        int i10 = this.f24710e;
        int i11 = i10 - i9;
        this.f24714i += i10;
        this.f24712g = 0;
        this.f24710e = 0;
        ArrayList m10463B = m10463B(i8 - i11);
        byte[] bArr = new byte[i8];
        System.arraycopy(this.f24709d, i9, bArr, 0, i11);
        int size = m10463B.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = m10463B.get(i12);
            i12++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            i11 += bArr2.length;
        }
        return bArr;
    }
}
