package androidx.datastore.preferences.protobuf;

import java.util.logging.Level;
import java.util.logging.Logger;
import p003A2.C0052V;
import p085J7.AbstractC1965l;
import p443z1.C12338h0;

/* renamed from: androidx.datastore.preferences.protobuf.l */
/* loaded from: classes.dex */
public final class C6150l extends AbstractC1965l {

    /* renamed from: q */
    public static final Logger f24718q = Logger.getLogger(C6150l.class.getName());

    /* renamed from: r */
    public static final boolean f24719r = AbstractC6157o0.f24733e;

    /* renamed from: l */
    public C6112J f24720l;

    /* renamed from: m */
    public final byte[] f24721m;

    /* renamed from: n */
    public final int f24722n;

    /* renamed from: o */
    public int f24723o;

    /* renamed from: p */
    public final C12338h0 f24724p;

    public C6150l(C12338h0 c12338h0, int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i8, 20);
        this.f24721m = new byte[max];
        this.f24722n = max;
        this.f24724p = c12338h0;
    }

    /* renamed from: Q */
    public static int m10484Q(int i8, C6140g c6140g) {
        return m10485R(c6140g) + m10487T(i8);
    }

    /* renamed from: R */
    public static int m10485R(C6140g c6140g) {
        int size = c6140g.size();
        return m10488U(size) + size;
    }

    /* renamed from: S */
    public static int m10486S(String str) {
        int length;
        try {
            length = AbstractC6163r0.m10544a(str);
        } catch (C6161q0 unused) {
            length = str.getBytes(AbstractC6103A.f24613a).length;
        }
        return m10488U(length) + length;
    }

    /* renamed from: T */
    public static int m10487T(int i8) {
        return m10488U(i8 << 3);
    }

    /* renamed from: U */
    public static int m10488U(int i8) {
        return (352 - (Integer.numberOfLeadingZeros(i8) * 9)) >>> 6;
    }

    /* renamed from: V */
    public static int m10489V(long j8) {
        return (640 - (Long.numberOfLeadingZeros(j8) * 9)) >>> 6;
    }

    @Override // p085J7.AbstractC1965l
    /* renamed from: K */
    public final void mo4130K(byte[] bArr, int i8, int i9) {
        m10498Z(bArr, i8, i9);
    }

    /* renamed from: L */
    public final void m10490L(int i8) {
        int i9 = this.f24723o;
        int i10 = i9 + 1;
        this.f24723o = i10;
        byte[] bArr = this.f24721m;
        bArr[i9] = (byte) (i8 & 255);
        int i11 = i9 + 2;
        this.f24723o = i11;
        bArr[i10] = (byte) ((i8 >> 8) & 255);
        int i12 = i9 + 3;
        this.f24723o = i12;
        bArr[i11] = (byte) ((i8 >> 16) & 255);
        this.f24723o = i9 + 4;
        bArr[i12] = (byte) ((i8 >> 24) & 255);
    }

    /* renamed from: M */
    public final void m10491M(long j8) {
        int i8 = this.f24723o;
        int i9 = i8 + 1;
        this.f24723o = i9;
        byte[] bArr = this.f24721m;
        bArr[i8] = (byte) (j8 & 255);
        int i10 = i8 + 2;
        this.f24723o = i10;
        bArr[i9] = (byte) ((j8 >> 8) & 255);
        int i11 = i8 + 3;
        this.f24723o = i11;
        bArr[i10] = (byte) ((j8 >> 16) & 255);
        int i12 = i8 + 4;
        this.f24723o = i12;
        bArr[i11] = (byte) (255 & (j8 >> 24));
        int i13 = i8 + 5;
        this.f24723o = i13;
        bArr[i12] = (byte) (((int) (j8 >> 32)) & 255);
        int i14 = i8 + 6;
        this.f24723o = i14;
        bArr[i13] = (byte) (((int) (j8 >> 40)) & 255);
        int i15 = i8 + 7;
        this.f24723o = i15;
        bArr[i14] = (byte) (((int) (j8 >> 48)) & 255);
        this.f24723o = i8 + 8;
        bArr[i15] = (byte) (((int) (j8 >> 56)) & 255);
    }

    /* renamed from: N */
    public final void m10492N(int i8, int i9) {
        m10493O((i8 << 3) | i9);
    }

    /* renamed from: O */
    public final void m10493O(int i8) {
        boolean z8 = f24719r;
        byte[] bArr = this.f24721m;
        if (z8) {
            while ((i8 & (-128)) != 0) {
                int i9 = this.f24723o;
                this.f24723o = i9 + 1;
                AbstractC6157o0.m10536j(bArr, i9, (byte) ((i8 | 128) & 255));
                i8 >>>= 7;
            }
            int i10 = this.f24723o;
            this.f24723o = i10 + 1;
            AbstractC6157o0.m10536j(bArr, i10, (byte) i8);
            return;
        }
        while ((i8 & (-128)) != 0) {
            int i11 = this.f24723o;
            this.f24723o = i11 + 1;
            bArr[i11] = (byte) ((i8 | 128) & 255);
            i8 >>>= 7;
        }
        int i12 = this.f24723o;
        this.f24723o = i12 + 1;
        bArr[i12] = (byte) i8;
    }

    /* renamed from: P */
    public final void m10494P(long j8) {
        boolean z8 = f24719r;
        byte[] bArr = this.f24721m;
        if (z8) {
            while ((j8 & (-128)) != 0) {
                int i8 = this.f24723o;
                this.f24723o = i8 + 1;
                AbstractC6157o0.m10536j(bArr, i8, (byte) ((((int) j8) | 128) & 255));
                j8 >>>= 7;
            }
            int i9 = this.f24723o;
            this.f24723o = i9 + 1;
            AbstractC6157o0.m10536j(bArr, i9, (byte) j8);
            return;
        }
        while ((j8 & (-128)) != 0) {
            int i10 = this.f24723o;
            this.f24723o = i10 + 1;
            bArr[i10] = (byte) ((((int) j8) | 128) & 255);
            j8 >>>= 7;
        }
        int i11 = this.f24723o;
        this.f24723o = i11 + 1;
        bArr[i11] = (byte) j8;
    }

    /* renamed from: W */
    public final void m10495W() {
        this.f24724p.write(this.f24721m, 0, this.f24723o);
        this.f24723o = 0;
    }

    /* renamed from: X */
    public final void m10496X(int i8) {
        if (this.f24722n - this.f24723o < i8) {
            m10495W();
        }
    }

    /* renamed from: Y */
    public final void m10497Y(byte b8) {
        if (this.f24723o == this.f24722n) {
            m10495W();
        }
        int i8 = this.f24723o;
        this.f24723o = i8 + 1;
        this.f24721m[i8] = b8;
    }

    /* renamed from: Z */
    public final void m10498Z(byte[] bArr, int i8, int i9) {
        int i10 = this.f24723o;
        int i11 = this.f24722n;
        int i12 = i11 - i10;
        byte[] bArr2 = this.f24721m;
        if (i12 >= i9) {
            System.arraycopy(bArr, i8, bArr2, i10, i9);
            this.f24723o += i9;
            return;
        }
        System.arraycopy(bArr, i8, bArr2, i10, i12);
        int i13 = i8 + i12;
        int i14 = i9 - i12;
        this.f24723o = i11;
        m10495W();
        if (i14 > i11) {
            this.f24724p.write(bArr, i13, i14);
        } else {
            System.arraycopy(bArr, i13, bArr2, 0, i14);
            this.f24723o = i14;
        }
    }

    /* renamed from: a0 */
    public final void m10499a0(int i8, boolean z8) {
        m10496X(11);
        m10492N(i8, 0);
        byte b8 = z8 ? (byte) 1 : (byte) 0;
        int i9 = this.f24723o;
        this.f24723o = i9 + 1;
        this.f24721m[i9] = b8;
    }

    /* renamed from: b0 */
    public final void m10500b0(int i8, C6140g c6140g) {
        m10511m0(i8, 2);
        m10501c0(c6140g);
    }

    /* renamed from: c0 */
    public final void m10501c0(C6140g c6140g) {
        m10513o0(c6140g.size());
        mo4130K(c6140g.f24694n, c6140g.mo10420k(), c6140g.size());
    }

    /* renamed from: d0 */
    public final void m10502d0(int i8, int i9) {
        m10496X(14);
        m10492N(i8, 5);
        m10490L(i9);
    }

    /* renamed from: e0 */
    public final void m10503e0(int i8) {
        m10496X(4);
        m10490L(i8);
    }

    /* renamed from: f0 */
    public final void m10504f0(int i8, long j8) {
        m10496X(18);
        m10492N(i8, 1);
        m10491M(j8);
    }

    /* renamed from: g0 */
    public final void m10505g0(long j8) {
        m10496X(8);
        m10491M(j8);
    }

    /* renamed from: h0 */
    public final void m10506h0(int i8, int i9) {
        m10496X(20);
        m10492N(i8, 0);
        if (i9 >= 0) {
            m10493O(i9);
        } else {
            m10494P(i9);
        }
    }

    /* renamed from: i0 */
    public final void m10507i0(int i8) {
        if (i8 >= 0) {
            m10513o0(i8);
        } else {
            m10515q0(i8);
        }
    }

    /* renamed from: j0 */
    public final void m10508j0(int i8, AbstractC6128a abstractC6128a, InterfaceC6129a0 interfaceC6129a0) {
        m10511m0(i8, 2);
        m10513o0(abstractC6128a.mo10377a(interfaceC6129a0));
        interfaceC6129a0.mo10350b(abstractC6128a, this.f24720l);
    }

    /* renamed from: k0 */
    public final void m10509k0(int i8, String str) {
        m10511m0(i8, 2);
        m10510l0(str);
    }

    /* renamed from: l0 */
    public final void m10510l0(String str) {
        try {
            int length = str.length() * 3;
            int m10488U = m10488U(length);
            int i8 = m10488U + length;
            int i9 = this.f24722n;
            if (i8 > i9) {
                byte[] bArr = new byte[length];
                int mo6420y = AbstractC6163r0.f24742a.mo6420y(str, bArr, 0, length);
                m10513o0(mo6420y);
                m10498Z(bArr, 0, mo6420y);
                return;
            }
            if (i8 > i9 - this.f24723o) {
                m10495W();
            }
            int m10488U2 = m10488U(str.length());
            int i10 = this.f24723o;
            byte[] bArr2 = this.f24721m;
            try {
                if (m10488U2 == m10488U) {
                    int i11 = i10 + m10488U2;
                    this.f24723o = i11;
                    int mo6420y2 = AbstractC6163r0.f24742a.mo6420y(str, bArr2, i11, i9 - i11);
                    this.f24723o = i10;
                    m10493O((mo6420y2 - i10) - m10488U2);
                    this.f24723o = mo6420y2;
                } else {
                    int m10544a = AbstractC6163r0.m10544a(str);
                    m10493O(m10544a);
                    this.f24723o = AbstractC6163r0.f24742a.mo6420y(str, bArr2, this.f24723o, m10544a);
                }
            } catch (C6161q0 e3) {
                this.f24723o = i10;
                throw e3;
            } catch (ArrayIndexOutOfBoundsException e8) {
                throw new C0052V(e8);
            }
        } catch (C6161q0 e9) {
            f24718q.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e9);
            byte[] bytes = str.getBytes(AbstractC6103A.f24613a);
            try {
                m10513o0(bytes.length);
                mo4130K(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e10) {
                throw new C0052V(e10);
            }
        }
    }

    /* renamed from: m0 */
    public final void m10511m0(int i8, int i9) {
        m10513o0((i8 << 3) | i9);
    }

    /* renamed from: n0 */
    public final void m10512n0(int i8, int i9) {
        m10496X(20);
        m10492N(i8, 0);
        m10493O(i9);
    }

    /* renamed from: o0 */
    public final void m10513o0(int i8) {
        m10496X(5);
        m10493O(i8);
    }

    /* renamed from: p0 */
    public final void m10514p0(int i8, long j8) {
        m10496X(20);
        m10492N(i8, 0);
        m10494P(j8);
    }

    /* renamed from: q0 */
    public final void m10515q0(long j8) {
        m10496X(10);
        m10494P(j8);
    }
}
