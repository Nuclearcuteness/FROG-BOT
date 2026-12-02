package p003A2;

import android.util.SparseArray;
import java.io.EOFException;
import p005A4.AbstractC0165m;
import p037E2.C0719a;
import p037E2.C0723e;
import p072I2.C1723H;
import p072I2.InterfaceC1724I;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4701n;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4691i;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p262e2.C6939f;
import p304j$.util.Objects;
import p335m2.C10128i;
import p335m2.C10132m;
import p335m2.InterfaceC10129j;
import p335m2.InterfaceC10134o;
import p335m2.InterfaceC10135p;
import p403u3.C11272S;

/* renamed from: A2.o0 */
/* loaded from: classes3.dex */
public class C0086o0 implements InterfaceC1724I {

    /* renamed from: A */
    public C4711s f295A;

    /* renamed from: B */
    public C4711s f296B;

    /* renamed from: C */
    public long f297C;

    /* renamed from: E */
    public boolean f299E;

    /* renamed from: F */
    public long f300F;

    /* renamed from: G */
    public boolean f301G;

    /* renamed from: a */
    public final C0078k0 f302a;

    /* renamed from: d */
    public final InterfaceC10135p f305d;

    /* renamed from: e */
    public final C10132m f306e;

    /* renamed from: f */
    public InterfaceC0084n0 f307f;

    /* renamed from: g */
    public C4711s f308g;

    /* renamed from: h */
    public InterfaceC10129j f309h;

    /* renamed from: p */
    public int f317p;

    /* renamed from: q */
    public int f318q;

    /* renamed from: r */
    public int f319r;

    /* renamed from: s */
    public int f320s;

    /* renamed from: w */
    public boolean f324w;

    /* renamed from: z */
    public boolean f327z;

    /* renamed from: b */
    public final C0080l0 f303b = new C0080l0();

    /* renamed from: i */
    public int f310i = 1000;

    /* renamed from: j */
    public long[] f311j = new long[1000];

    /* renamed from: k */
    public long[] f312k = new long[1000];

    /* renamed from: n */
    public long[] f315n = new long[1000];

    /* renamed from: m */
    public int[] f314m = new int[1000];

    /* renamed from: l */
    public int[] f313l = new int[1000];

    /* renamed from: o */
    public C1723H[] f316o = new C1723H[1000];

    /* renamed from: c */
    public final C0047P f304c = new C0047P(new C0061c(2));

    /* renamed from: t */
    public long f321t = Long.MIN_VALUE;

    /* renamed from: u */
    public long f322u = Long.MIN_VALUE;

    /* renamed from: v */
    public long f323v = Long.MIN_VALUE;

    /* renamed from: y */
    public boolean f326y = true;

    /* renamed from: x */
    public boolean f325x = true;

    /* renamed from: D */
    public boolean f298D = true;

    public C0086o0(C0723e c0723e, InterfaceC10135p interfaceC10135p, C10132m c10132m) {
        this.f305d = interfaceC10135p;
        this.f306e = c10132m;
        this.f302a = new C0078k0(c0723e);
    }

    /* renamed from: A */
    public final void m284A(C4711s c4711s, C11272S c11272s) {
        C4711s c4711s2;
        C4711s c4711s3 = this.f308g;
        boolean z8 = c4711s3 == null;
        C4701n c4701n = c4711s3 == null ? null : c4711s3.f18568r;
        this.f308g = c4711s;
        C4701n c4701n2 = c4711s.f18568r;
        InterfaceC10135p interfaceC10135p = this.f305d;
        if (interfaceC10135p != null) {
            int mo8963F = interfaceC10135p.mo8963F(c4711s);
            C4709r m7810a = c4711s.m7810a();
            m7810a.f18467N = mo8963F;
            c4711s2 = new C4711s(m7810a);
        } else {
            c4711s2 = c4711s;
        }
        c11272s.f47927o = c4711s2;
        c11272s.f47926n = this.f309h;
        if (interfaceC10135p == null) {
            return;
        }
        if (z8 || !Objects.equals(c4701n, c4701n2)) {
            InterfaceC10129j interfaceC10129j = this.f309h;
            C10132m c10132m = this.f306e;
            InterfaceC10129j mo8981d0 = interfaceC10135p.mo8981d0(c10132m, c4711s);
            this.f309h = mo8981d0;
            c11272s.f47926n = mo8981d0;
            if (interfaceC10129j != null) {
                interfaceC10129j.mo16198e(c10132m);
            }
        }
    }

    /* renamed from: B */
    public final synchronized long m285B() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.f320s != this.f317p ? this.f311j[m313u(this.f320s)] : this.f297C;
    }

    /* renamed from: C */
    public final int m286C(C11272S c11272s, C6939f c6939f, int i8, boolean z8) {
        int i9;
        boolean z9 = (i8 & 2) != 0;
        C0080l0 c0080l0 = this.f303b;
        synchronized (this) {
            try {
                c6939f.f27787r = false;
                i9 = -3;
                if (this.f320s != this.f317p) {
                    C4711s c4711s = ((C0082m0) this.f304c.m112j(m312t())).f289a;
                    if (!z9 && c4711s == this.f308g) {
                        int m313u = m313u(this.f320s);
                        if (m317y(m313u)) {
                            c6939f.f22682n = this.f314m[m313u];
                            if (this.f320s == this.f317p - 1 && (z8 || this.f324w)) {
                                c6939f.m9531b(536870912);
                            }
                            c6939f.f27788s = this.f315n[m313u];
                            c0080l0.f283a = this.f313l[m313u];
                            c0080l0.f284b = this.f312k[m313u];
                            c0080l0.f285c = this.f316o[m313u];
                            i9 = -4;
                        } else {
                            c6939f.f27787r = true;
                        }
                    }
                    m284A(c4711s, c11272s);
                    i9 = -5;
                } else {
                    if (!z8 && !this.f324w) {
                        C4711s c4711s2 = this.f296B;
                        if (c4711s2 == null || (!z9 && c4711s2 == this.f308g)) {
                        }
                        m284A(c4711s2, c11272s);
                        i9 = -5;
                    }
                    c6939f.f22682n = 4;
                    c6939f.f27788s = Long.MIN_VALUE;
                    i9 = -4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i9 == -4 && !c6939f.m9532d(4)) {
            boolean z10 = (i8 & 1) != 0;
            if ((i8 & 4) == 0) {
                if (z10) {
                    C0078k0 c0078k0 = this.f302a;
                    C0078k0.m277f(c0078k0.f277e, c6939f, this.f303b, c0078k0.f275c);
                } else {
                    C0078k0 c0078k02 = this.f302a;
                    c0078k02.f277e = C0078k0.m277f(c0078k02.f277e, c6939f, this.f303b, c0078k02.f275c);
                }
            }
            if (!z10) {
                this.f320s++;
            }
        }
        return i9;
    }

    /* renamed from: D */
    public final void m287D() {
        m288E(true);
        InterfaceC10129j interfaceC10129j = this.f309h;
        if (interfaceC10129j != null) {
            interfaceC10129j.mo16198e(this.f306e);
            this.f309h = null;
            this.f308g = null;
        }
    }

    /* renamed from: E */
    public final void m288E(boolean z8) {
        C0047P c0047p;
        SparseArray sparseArray;
        C0078k0 c0078k0 = this.f302a;
        c0078k0.m278a(c0078k0.f276d);
        C0076j0 c0076j0 = c0078k0.f276d;
        int i8 = 0;
        AbstractC3489c.m6426F(((C0719a) c0076j0.f267o) == null);
        c0076j0.f265m = 0L;
        c0076j0.f266n = c0078k0.f274b;
        C0076j0 c0076j02 = c0078k0.f276d;
        c0078k0.f277e = c0076j02;
        c0078k0.f278f = c0076j02;
        c0078k0.f279g = 0L;
        c0078k0.f273a.m1586b();
        this.f317p = 0;
        this.f318q = 0;
        this.f319r = 0;
        this.f320s = 0;
        this.f325x = true;
        this.f321t = Long.MIN_VALUE;
        this.f322u = Long.MIN_VALUE;
        this.f323v = Long.MIN_VALUE;
        this.f324w = false;
        while (true) {
            c0047p = this.f304c;
            sparseArray = (SparseArray) c0047p.f106o;
            if (i8 >= sparseArray.size()) {
                break;
            }
            ((C0061c) c0047p.f107p).accept(sparseArray.valueAt(i8));
            i8++;
        }
        c0047p.f105n = -1;
        sparseArray.clear();
        if (z8) {
            this.f295A = null;
            this.f296B = null;
            this.f326y = true;
            this.f298D = true;
        }
    }

    /* renamed from: F */
    public final synchronized void m289F() {
        this.f320s = 0;
        C0078k0 c0078k0 = this.f302a;
        c0078k0.f277e = c0078k0.f276d;
    }

    /* renamed from: G */
    public final synchronized boolean m290G(int i8) {
        m289F();
        int i9 = this.f318q;
        if (i8 >= i9 && i8 <= this.f317p + i9) {
            this.f321t = Long.MIN_VALUE;
            this.f320s = i8 - i9;
            return true;
        }
        return false;
    }

    /* renamed from: H */
    public final synchronized boolean m291H(long j8, boolean z8) {
        Throwable th;
        C0086o0 c0086o0;
        long j9;
        int m307o;
        try {
            try {
                m289F();
                int m313u = m313u(this.f320s);
                int i8 = this.f320s;
                int i9 = this.f317p;
                if (!(i8 != i9) || j8 < this.f315n[m313u] || (j8 > this.f323v && !z8)) {
                    return false;
                }
                if (this.f298D) {
                    int i10 = i9 - i8;
                    int i11 = 0;
                    while (true) {
                        if (i11 < i10) {
                            try {
                                if (this.f315n[m313u] >= j8) {
                                    i10 = i11;
                                    break;
                                }
                                m313u++;
                                if (m313u == this.f310i) {
                                    m313u = 0;
                                }
                                i11++;
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        } else if (!z8) {
                            i10 = -1;
                        }
                    }
                    j9 = j8;
                    m307o = i10;
                    c0086o0 = this;
                } else {
                    int i12 = i9 - i8;
                    c0086o0 = this;
                    j9 = j8;
                    m307o = c0086o0.m307o(m313u, i12, j9, true);
                }
                if (m307o == -1) {
                    return false;
                }
                c0086o0.f321t = j9;
                c0086o0.f320s += m307o;
                return true;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    /* renamed from: I */
    public final synchronized void m292I(int i8) {
        boolean z8;
        if (i8 >= 0) {
            try {
                if (this.f320s + i8 <= this.f317p) {
                    z8 = true;
                    AbstractC3489c.m6489z(z8);
                    this.f320s += i8;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z8 = false;
        AbstractC3489c.m6489z(z8);
        this.f320s += i8;
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: a */
    public final int mo293a(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        return mo297e(interfaceC4691i, i8, z8);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    @Override // p072I2.InterfaceC1724I
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo294b(long j8, int i8, int i9, int i10, C1723H c1723h) {
        int i11;
        if (this.f327z) {
            C4711s c4711s = this.f295A;
            AbstractC3489c.m6427G(c4711s);
            mo298f(c4711s);
        }
        int i12 = i8 & 1;
        boolean z8 = i12 != 0;
        if (this.f325x) {
            if (!z8) {
                return;
            } else {
                this.f325x = false;
            }
        }
        long j9 = this.f300F + j8;
        if (this.f298D) {
            if (j9 < this.f321t) {
                return;
            }
            if (i12 == 0) {
                if (!this.f299E) {
                    AbstractC5622e.m9364k("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f296B);
                    this.f299E = true;
                }
                i11 = i8 | 1;
                if (this.f301G) {
                    if (!z8) {
                        return;
                    }
                    synchronized (this) {
                        if (this.f317p == 0) {
                            r2 = j9 > this.f322u;
                        } else if (m310r() >= j9) {
                            r2 = false;
                        } else {
                            m305m(this.f318q + m300h(j9));
                        }
                    }
                    if (!r2) {
                        return;
                    } else {
                        this.f301G = false;
                    }
                }
                m299g(j9, i11, (this.f302a.f279g - i9) - i10, i9, c1723h);
            }
        }
        i11 = i8;
        if (this.f301G) {
        }
        m299g(j9, i11, (this.f302a.f279g - i9) - i10, i9, c1723h);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: c */
    public final void mo295c(C5642y c5642y, int i8, int i9) {
        while (true) {
            C0078k0 c0078k0 = this.f302a;
            if (i8 <= 0) {
                c0078k0.getClass();
                return;
            }
            int m280c = c0078k0.m280c(i8);
            C0076j0 c0076j0 = c0078k0.f278f;
            C0719a c0719a = (C0719a) c0076j0.f267o;
            c5642y.m9418l(c0719a.f2509a, ((int) (c0078k0.f279g - c0076j0.f265m)) + c0719a.f2510b, m280c);
            i8 -= m280c;
            long j8 = c0078k0.f279g + m280c;
            c0078k0.f279g = j8;
            C0076j0 c0076j02 = c0078k0.f278f;
            if (j8 == c0076j02.f266n) {
                c0078k0.f278f = (C0076j0) c0076j02.f268p;
            }
        }
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: d */
    public final /* synthetic */ void mo296d(int i8, C5642y c5642y) {
        AbstractC0165m.m403o(this, c5642y, i8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: e */
    public final int mo297e(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        C0078k0 c0078k0 = this.f302a;
        int m280c = c0078k0.m280c(i8);
        C0076j0 c0076j0 = c0078k0.f278f;
        C0719a c0719a = (C0719a) c0076j0.f267o;
        int mo343N = interfaceC4691i.mo343N(c0719a.f2509a, ((int) (c0078k0.f279g - c0076j0.f265m)) + c0719a.f2510b, m280c);
        if (mo343N == -1) {
            if (z8) {
                return -1;
            }
            throw new EOFException();
        }
        long j8 = c0078k0.f279g + mo343N;
        c0078k0.f279g = j8;
        C0076j0 c0076j02 = c0078k0.f278f;
        if (j8 == c0076j02.f266n) {
            c0078k0.f278f = (C0076j0) c0076j02.f268p;
        }
        return mo343N;
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: f */
    public final void mo298f(C4711s c4711s) {
        C4711s mo308p = mo308p(c4711s);
        boolean z8 = false;
        this.f327z = false;
        this.f295A = c4711s;
        synchronized (this) {
            try {
                this.f326y = false;
                if (!Objects.equals(mo308p, this.f296B)) {
                    if (!(((SparseArray) this.f304c.f106o).size() == 0)) {
                        SparseArray sparseArray = (SparseArray) this.f304c.f106o;
                        if (((C0082m0) sparseArray.valueAt(sparseArray.size() - 1)).f289a.equals(mo308p)) {
                            SparseArray sparseArray2 = (SparseArray) this.f304c.f106o;
                            this.f296B = ((C0082m0) sparseArray2.valueAt(sparseArray2.size() - 1)).f289a;
                            boolean z9 = this.f298D;
                            C4711s c4711s2 = this.f296B;
                            this.f298D = z9 & AbstractC4668T.m7726a(c4711s2.f18564n, c4711s2.f18561k);
                            this.f299E = false;
                            z8 = true;
                        }
                    }
                    this.f296B = mo308p;
                    boolean z92 = this.f298D;
                    C4711s c4711s22 = this.f296B;
                    this.f298D = z92 & AbstractC4668T.m7726a(c4711s22.f18564n, c4711s22.f18561k);
                    this.f299E = false;
                    z8 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC0084n0 interfaceC0084n0 = this.f307f;
        if (interfaceC0084n0 == null || !z8) {
            return;
        }
        interfaceC0084n0.mo248w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0080, code lost:
    
        if (((p003A2.C0082m0) r9.valueAt(r9.size() - 1)).f289a.equals(r8.f296B) == false) goto L23;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m299g(long j8, int i8, long j9, int i9, C1723H c1723h) {
        try {
            int i10 = this.f317p;
            if (i10 > 0) {
                int m313u = m313u(i10 - 1);
                AbstractC3489c.m6489z(this.f312k[m313u] + ((long) this.f313l[m313u]) <= j9);
            }
            this.f324w = (536870912 & i8) != 0;
            this.f323v = Math.max(this.f323v, j8);
            int m313u2 = m313u(this.f317p);
            this.f315n[m313u2] = j8;
            this.f312k[m313u2] = j9;
            this.f313l[m313u2] = i9;
            this.f314m[m313u2] = i8;
            this.f316o[m313u2] = c1723h;
            this.f311j[m313u2] = this.f297C;
            if (!(((SparseArray) this.f304c.f106o).size() == 0)) {
                SparseArray sparseArray = (SparseArray) this.f304c.f106o;
            }
            C4711s c4711s = this.f296B;
            c4711s.getClass();
            InterfaceC10135p interfaceC10135p = this.f305d;
            InterfaceC10134o mo8984g = interfaceC10135p != null ? interfaceC10135p.mo8984g(this.f306e, c4711s) : InterfaceC10134o.f43386j;
            C0047P c0047p = this.f304c;
            int i11 = this.f318q + this.f317p;
            C0082m0 c0082m0 = new C0082m0(c4711s, mo8984g);
            int i12 = c0047p.f105n;
            SparseArray sparseArray2 = (SparseArray) c0047p.f106o;
            if (i12 == -1) {
                AbstractC3489c.m6426F(sparseArray2.size() == 0);
                c0047p.f105n = 0;
            }
            if (sparseArray2.size() > 0) {
                int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
                AbstractC3489c.m6489z(i11 >= keyAt);
                if (keyAt == i11) {
                    ((C0061c) c0047p.f107p).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
                }
            }
            sparseArray2.append(i11, c0082m0);
            int i13 = this.f317p + 1;
            this.f317p = i13;
            int i14 = this.f310i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                C1723H[] c1723hArr = new C1723H[i15];
                int i16 = this.f319r;
                int i17 = i14 - i16;
                System.arraycopy(this.f312k, i16, jArr2, 0, i17);
                System.arraycopy(this.f315n, this.f319r, jArr3, 0, i17);
                System.arraycopy(this.f314m, this.f319r, iArr, 0, i17);
                System.arraycopy(this.f313l, this.f319r, iArr2, 0, i17);
                System.arraycopy(this.f316o, this.f319r, c1723hArr, 0, i17);
                System.arraycopy(this.f311j, this.f319r, jArr, 0, i17);
                int i18 = this.f319r;
                System.arraycopy(this.f312k, 0, jArr2, i17, i18);
                System.arraycopy(this.f315n, 0, jArr3, i17, i18);
                System.arraycopy(this.f314m, 0, iArr, i17, i18);
                System.arraycopy(this.f313l, 0, iArr2, i17, i18);
                System.arraycopy(this.f316o, 0, c1723hArr, i17, i18);
                System.arraycopy(this.f311j, 0, jArr, i17, i18);
                this.f312k = jArr2;
                this.f315n = jArr3;
                this.f314m = iArr;
                this.f313l = iArr2;
                this.f316o = c1723hArr;
                this.f311j = jArr;
                this.f319r = 0;
                this.f310i = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: h */
    public final int m300h(long j8) {
        int i8 = this.f317p;
        int m313u = m313u(i8 - 1);
        while (i8 > this.f320s && this.f315n[m313u] >= j8) {
            i8--;
            m313u--;
            if (m313u == -1) {
                m313u = this.f310i - 1;
            }
        }
        return i8;
    }

    /* renamed from: i */
    public final long m301i(int i8) {
        this.f322u = Math.max(this.f322u, m311s(i8));
        this.f317p -= i8;
        int i9 = this.f318q + i8;
        this.f318q = i9;
        int i10 = this.f319r + i8;
        this.f319r = i10;
        int i11 = this.f310i;
        if (i10 >= i11) {
            this.f319r = i10 - i11;
        }
        int i12 = this.f320s - i8;
        this.f320s = i12;
        int i13 = 0;
        if (i12 < 0) {
            this.f320s = 0;
        }
        while (true) {
            C0047P c0047p = this.f304c;
            SparseArray sparseArray = (SparseArray) c0047p.f106o;
            if (i13 >= sparseArray.size() - 1) {
                break;
            }
            int i14 = i13 + 1;
            if (i9 < sparseArray.keyAt(i14)) {
                break;
            }
            ((C0061c) c0047p.f107p).accept(sparseArray.valueAt(i13));
            sparseArray.removeAt(i13);
            int i15 = c0047p.f105n;
            if (i15 > 0) {
                c0047p.f105n = i15 - 1;
            }
            i13 = i14;
        }
        if (this.f317p != 0) {
            return this.f312k[this.f319r];
        }
        int i16 = this.f319r;
        if (i16 == 0) {
            i16 = this.f310i;
        }
        return this.f312k[i16 - 1] + this.f313l[r7];
    }

    /* renamed from: j */
    public final void m302j(long j8, boolean z8, boolean z9) {
        Throwable th;
        C0078k0 c0078k0 = this.f302a;
        synchronized (this) {
            try {
                try {
                    int i8 = this.f317p;
                    long j9 = -1;
                    if (i8 != 0) {
                        long[] jArr = this.f315n;
                        int i9 = this.f319r;
                        if (j8 >= jArr[i9]) {
                            if (z9) {
                                try {
                                    int i10 = this.f320s;
                                    if (i10 != i8) {
                                        i8 = i10 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            int m307o = m307o(i9, i8, j8, z8);
                            if (m307o != -1) {
                                j9 = m301i(m307o);
                            }
                            c0078k0.m279b(j9);
                        }
                    }
                    c0078k0.m279b(j9);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    /* renamed from: k */
    public final void m303k() {
        long m301i;
        C0078k0 c0078k0 = this.f302a;
        synchronized (this) {
            int i8 = this.f317p;
            m301i = i8 == 0 ? -1L : m301i(i8);
        }
        c0078k0.m279b(m301i);
    }

    /* renamed from: l */
    public final void m304l(long j8) {
        if (this.f317p == 0) {
            return;
        }
        AbstractC3489c.m6489z(j8 > m310r());
        m306n(this.f318q + m300h(j8));
    }

    /* renamed from: m */
    public final long m305m(int i8) {
        int i9 = this.f318q;
        int i10 = this.f317p;
        int i11 = (i9 + i10) - i8;
        boolean z8 = false;
        AbstractC3489c.m6489z(i11 >= 0 && i11 <= i10 - this.f320s);
        int i12 = this.f317p - i11;
        this.f317p = i12;
        this.f323v = Math.max(this.f322u, m311s(i12));
        if (i11 == 0 && this.f324w) {
            z8 = true;
        }
        this.f324w = z8;
        C0047P c0047p = this.f304c;
        SparseArray sparseArray = (SparseArray) c0047p.f106o;
        for (int size = sparseArray.size() - 1; size >= 0 && i8 < sparseArray.keyAt(size); size--) {
            ((C0061c) c0047p.f107p).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        c0047p.f105n = sparseArray.size() > 0 ? Math.min(c0047p.f105n, sparseArray.size() - 1) : -1;
        int i13 = this.f317p;
        if (i13 == 0) {
            return 0L;
        }
        return this.f312k[m313u(i13 - 1)] + this.f313l[r9];
    }

    /* renamed from: n */
    public final void m306n(int i8) {
        long m305m = m305m(i8);
        C0078k0 c0078k0 = this.f302a;
        AbstractC3489c.m6489z(m305m <= c0078k0.f279g);
        c0078k0.f279g = m305m;
        int i9 = c0078k0.f274b;
        if (m305m != 0) {
            C0076j0 c0076j0 = c0078k0.f276d;
            if (m305m != c0076j0.f265m) {
                while (c0078k0.f279g > c0076j0.f266n) {
                    c0076j0 = (C0076j0) c0076j0.f268p;
                }
                C0076j0 c0076j02 = (C0076j0) c0076j0.f268p;
                c0076j02.getClass();
                c0078k0.m278a(c0076j02);
                C0076j0 c0076j03 = new C0076j0(i9, c0076j0.f266n);
                c0076j0.f268p = c0076j03;
                if (c0078k0.f279g == c0076j0.f266n) {
                    c0076j0 = c0076j03;
                }
                c0078k0.f278f = c0076j0;
                if (c0078k0.f277e == c0076j02) {
                    c0078k0.f277e = c0076j03;
                    return;
                }
                return;
            }
        }
        c0078k0.m278a(c0078k0.f276d);
        C0076j0 c0076j04 = new C0076j0(i9, c0078k0.f279g);
        c0078k0.f276d = c0076j04;
        c0078k0.f277e = c0076j04;
        c0078k0.f278f = c0076j04;
    }

    /* renamed from: o */
    public final int m307o(int i8, int i9, long j8, boolean z8) {
        int i10 = -1;
        for (int i11 = 0; i11 < i9; i11++) {
            long j9 = this.f315n[i8];
            if (j9 > j8) {
                break;
            }
            if (!z8 || (this.f314m[i8] & 1) != 0) {
                if (j9 == j8) {
                    return i11;
                }
                i10 = i11;
            }
            i8++;
            if (i8 == this.f310i) {
                i8 = 0;
            }
        }
        return i10;
    }

    /* renamed from: p */
    public C4711s mo308p(C4711s c4711s) {
        if (this.f300F == 0 || c4711s.f18569s == Long.MAX_VALUE) {
            return c4711s;
        }
        C4709r m7810a = c4711s.m7810a();
        m7810a.f18485r = c4711s.f18569s + this.f300F;
        return new C4711s(m7810a);
    }

    /* renamed from: q */
    public final synchronized long m309q() {
        return this.f323v;
    }

    /* renamed from: r */
    public final synchronized long m310r() {
        return Math.max(this.f322u, m311s(this.f320s));
    }

    /* renamed from: s */
    public final long m311s(int i8) {
        long j8 = Long.MIN_VALUE;
        if (i8 == 0) {
            return Long.MIN_VALUE;
        }
        int m313u = m313u(i8 - 1);
        for (int i9 = 0; i9 < i8; i9++) {
            j8 = Math.max(j8, this.f315n[m313u]);
            if ((this.f314m[m313u] & 1) != 0) {
                return j8;
            }
            m313u--;
            if (m313u == -1) {
                m313u = this.f310i - 1;
            }
        }
        return j8;
    }

    /* renamed from: t */
    public final int m312t() {
        return this.f318q + this.f320s;
    }

    /* renamed from: u */
    public final int m313u(int i8) {
        int i9 = this.f319r + i8;
        int i10 = this.f310i;
        return i9 < i10 ? i9 : i9 - i10;
    }

    /* renamed from: v */
    public final synchronized int m314v(long j8, boolean z8) {
        try {
            try {
                int m313u = m313u(this.f320s);
                int i8 = this.f320s;
                int i9 = this.f317p;
                if (!(i8 != i9) || j8 < this.f315n[m313u]) {
                    return 0;
                }
                if (j8 > this.f323v && z8) {
                    return i9 - i8;
                }
                int m307o = m307o(m313u, i9 - i8, j8, true);
                if (m307o == -1) {
                    return 0;
                }
                return m307o;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* renamed from: w */
    public final synchronized C4711s m315w() {
        return this.f326y ? null : this.f296B;
    }

    /* renamed from: x */
    public final synchronized boolean m316x(boolean z8) {
        C4711s c4711s;
        boolean z9 = false;
        if (this.f320s != this.f317p) {
            if (((C0082m0) this.f304c.m112j(m312t())).f289a != this.f308g) {
                return true;
            }
            return m317y(m313u(this.f320s));
        }
        if (z8 || this.f324w || ((c4711s = this.f296B) != null && c4711s != this.f308g)) {
            z9 = true;
        }
        return z9;
    }

    /* renamed from: y */
    public final boolean m317y(int i8) {
        InterfaceC10129j interfaceC10129j = this.f309h;
        if (interfaceC10129j == null || interfaceC10129j.mo16197d() == 4) {
            return true;
        }
        return (this.f314m[i8] & 1073741824) == 0 && this.f309h.mo16195b();
    }

    /* renamed from: z */
    public final void m318z() {
        InterfaceC10129j interfaceC10129j = this.f309h;
        if (interfaceC10129j == null || interfaceC10129j.mo16197d() != 1) {
            return;
        }
        C10128i mo16200g = this.f309h.mo16200g();
        mo16200g.getClass();
        throw mo16200g;
    }
}
