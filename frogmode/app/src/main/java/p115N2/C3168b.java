package p115N2;

import java.util.Arrays;
import java.util.List;
import p003A2.C0047P;
import p003A2.C0070g0;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.C1749u;
import p072I2.C1753y;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p095L.C2770w;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4709r;
import p172U1.C4711s;
import p173U2.C4727a;
import p191W2.C5229h;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: N2.b */
/* loaded from: classes3.dex */
public final class C3168b implements InterfaceC1743o {

    /* renamed from: e */
    public InterfaceC1745q f11348e;

    /* renamed from: f */
    public InterfaceC1724I f11349f;

    /* renamed from: h */
    public C4667S f11351h;

    /* renamed from: i */
    public C1749u f11352i;

    /* renamed from: j */
    public int f11353j;

    /* renamed from: k */
    public int f11354k;

    /* renamed from: l */
    public C3167a f11355l;

    /* renamed from: m */
    public int f11356m;

    /* renamed from: n */
    public long f11357n;

    /* renamed from: a */
    public final byte[] f11344a = new byte[42];

    /* renamed from: b */
    public final C5642y f11345b = new C5642y(0, new byte[32768]);

    /* renamed from: c */
    public final boolean f11346c = false;

    /* renamed from: d */
    public final C1747s f11347d = new C1747s();

    /* renamed from: g */
    public int f11350g = 0;

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        if (j8 == 0) {
            this.f11350g = 0;
        } else {
            C3167a c3167a = this.f11355l;
            if (c3167a != null) {
                c3167a.m5546d(j9);
            }
        }
        this.f11357n = j9 != 0 ? -1L : 0L;
        this.f11356m = 0;
        this.f11345b.m9405K(0);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        C1740l c1740l = (C1740l) interfaceC1744p;
        C4667S m3837a = new C1753y(0).m3837a(c1740l, C5229h.f21068m);
        if (m3837a != null) {
            int length = m3837a.f18235a.length;
        }
        C5642y c5642y = new C5642y(4);
        c1740l.mo1735F(c5642y.f22535a, 0, 4, false);
        return c5642y.m9398D() == 1716281667;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f11348e = interfaceC1745q;
        this.f11349f = interfaceC1745q.mo233B(0, 1);
        interfaceC1745q.mo243i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v27 */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        C1749u c1749u;
        int i8;
        InterfaceC1718C c1748t;
        C0047P c0047p;
        long j8;
        boolean z8;
        long j9;
        boolean z9;
        boolean z10 = true;
        int i9 = this.f11350g;
        C4667S c4667s = null;
        if (i9 == 0) {
            ((C1740l) interfaceC1744p).f6226r = 0;
            C1740l c1740l = (C1740l) interfaceC1744p;
            long mo1737H = c1740l.mo1737H();
            C4667S m3837a = new C1753y(0).m3837a(c1740l, !this.f11346c ? null : C5229h.f21068m);
            if (m3837a != null && m3837a.f18235a.length != 0) {
                c4667s = m3837a;
            }
            c1740l.m3824f((int) (c1740l.mo1737H() - mo1737H), false);
            this.f11351h = c4667s;
            this.f11350g = 1;
            return 0;
        }
        byte[] bArr = this.f11344a;
        if (i9 == 1) {
            ((C1740l) interfaceC1744p).mo1735F(bArr, 0, bArr.length, false);
            ((C1740l) interfaceC1744p).f6226r = 0;
            this.f11350g = 2;
            return 0;
        }
        int i10 = 3;
        if (i9 == 2) {
            C5642y c5642y = new C5642y(4);
            ((C1740l) interfaceC1744p).mo1759m(c5642y.f22535a, 0, 4, false);
            if (c5642y.m9398D() != 1716281667) {
                throw C4670V.m7743a(null, "Failed to read FLAC stream marker.");
            }
            this.f11350g = 3;
            return 0;
        }
        if (i9 == 3) {
            ?? r12 = 0;
            C1749u c1749u2 = this.f11352i;
            boolean z11 = false;
            while (!z11) {
                ((C1740l) interfaceC1744p).f6226r = r12;
                byte[] bArr2 = new byte[4];
                C1726K c1726k = new C1726K(4, bArr2);
                C1740l c1740l2 = (C1740l) interfaceC1744p;
                c1740l2.mo1735F(bArr2, r12, 4, r12);
                boolean m3775h = c1726k.m3775h();
                int m3776i = c1726k.m3776i(r9);
                int m3776i2 = c1726k.m3776i(24) + 4;
                if (m3776i == 0) {
                    byte[] bArr3 = new byte[38];
                    c1740l2.mo1759m(bArr3, r12, 38, r12);
                    c1749u2 = new C1749u(4, bArr3);
                } else {
                    if (c1749u2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (m3776i == i10) {
                        C5642y c5642y2 = new C5642y(m3776i2);
                        c1740l2.mo1759m(c5642y2.f22535a, 0, m3776i2, false);
                        c1749u2 = new C1749u(c1749u2.f6242a, c1749u2.f6243b, c1749u2.f6244c, c1749u2.f6245d, c1749u2.f6246e, c1749u2.f6248g, c1749u2.f6249h, c1749u2.f6251j, AbstractC1730b.m3814x(c5642y2), c1749u2.f6253l);
                    } else {
                        C4667S c4667s2 = c1749u2.f6253l;
                        if (m3776i == 4) {
                            C5642y c5642y3 = new C5642y(m3776i2);
                            c1740l2.mo1759m(c5642y3.f22535a, 0, m3776i2, false);
                            c5642y3.m9409O(4);
                            C4667S m3812v = AbstractC1730b.m3812v(Arrays.asList(AbstractC1730b.m3815y(c5642y3, false, false).f6141n));
                            if (c4667s2 != null) {
                                m3812v = c4667s2.m7725b(m3812v);
                            }
                            c1749u = new C1749u(c1749u2.f6242a, c1749u2.f6243b, c1749u2.f6244c, c1749u2.f6245d, c1749u2.f6246e, c1749u2.f6248g, c1749u2.f6249h, c1749u2.f6251j, c1749u2.f6252k, m3812v);
                        } else if (m3776i == 6) {
                            C5642y c5642y4 = new C5642y(m3776i2);
                            c1740l2.mo1759m(c5642y4.f22535a, 0, m3776i2, false);
                            c5642y4.m9409O(4);
                            C4667S c4667s3 = new C4667S(AbstractC8318Q.m13924t(C4727a.m7824d(c5642y4)));
                            if (c4667s2 != null) {
                                c4667s3 = c4667s2.m7725b(c4667s3);
                            }
                            c1749u = new C1749u(c1749u2.f6242a, c1749u2.f6243b, c1749u2.f6244c, c1749u2.f6245d, c1749u2.f6246e, c1749u2.f6248g, c1749u2.f6249h, c1749u2.f6251j, c1749u2.f6252k, c4667s3);
                        } else {
                            c1740l2.m3824f(m3776i2, false);
                        }
                        c1749u2 = c1749u;
                    }
                }
                String str = AbstractC5617G.f22445a;
                this.f11352i = c1749u2;
                z11 = m3775h;
                r12 = 0;
                i10 = 3;
                r9 = 7;
            }
            this.f11352i.getClass();
            this.f11353j = Math.max(this.f11352i.f6244c, 6);
            C4711s m3833c = this.f11352i.m3833c(bArr, this.f11351h);
            InterfaceC1724I interfaceC1724I = this.f11349f;
            C4709r m7810a = m3833c.m7810a();
            m7810a.f18479l = AbstractC4668T.m7742q("audio/flac");
            AbstractC7166j.m12523q(m7810a, interfaceC1724I);
            InterfaceC1724I interfaceC1724I2 = this.f11349f;
            this.f11352i.m3832b();
            interfaceC1724I2.getClass();
            this.f11350g = 4;
            return 0;
        }
        long j10 = 0;
        if (i9 == 4) {
            ((C1740l) interfaceC1744p).f6226r = 0;
            C5642y c5642y5 = new C5642y(2);
            C1740l c1740l3 = (C1740l) interfaceC1744p;
            c1740l3.mo1735F(c5642y5.f22535a, 0, 2, false);
            int m9402H = c5642y5.m9402H();
            if ((m9402H >> 2) != 16382) {
                c1740l3.f6226r = 0;
                throw C4670V.m7743a(null, "First frame does not start with sync code.");
            }
            c1740l3.f6226r = 0;
            this.f11354k = m9402H;
            InterfaceC1745q interfaceC1745q = this.f11348e;
            String str2 = AbstractC5617G.f22445a;
            long j11 = c1740l3.f6224p;
            this.f11352i.getClass();
            C1749u c1749u3 = this.f11352i;
            C2770w c2770w = c1749u3.f6252k;
            if (c2770w == null || ((long[]) c2770w.f9798n).length <= 0) {
                long j12 = c1740l3.f6223o;
                if (j12 == -1 || c1749u3.f6251j <= 0) {
                    i8 = 0;
                    c1748t = new C1748t(c1749u3.m3832b());
                } else {
                    int i11 = this.f11354k;
                    C0070g0 c0070g0 = new C0070g0(1, c1749u3);
                    C0047P c0047p2 = new C0047P(c1749u3, i11);
                    long m3832b = c1749u3.m3832b();
                    int i12 = c1749u3.f6244c;
                    int i13 = c1749u3.f6245d;
                    if (i13 > 0) {
                        c0047p = c0047p2;
                        i8 = 0;
                        j8 = ((i13 + i12) / 2) + 1;
                    } else {
                        c0047p = c0047p2;
                        i8 = 0;
                        int i14 = c1749u3.f6243b;
                        int i15 = c1749u3.f6242a;
                        j8 = 64 + (((((i15 != i14 || i15 <= 0) ? 4096L : i15) * c1749u3.f6248g) * c1749u3.f6249h) / 8);
                    }
                    C3167a c3167a = new C3167a(c0070g0, c0047p, m3832b, c1749u3.f6251j, j11, j12, j8, Math.max(6, i12));
                    this.f11355l = c3167a;
                    c1748t = c3167a.f11340a;
                }
            } else {
                c1748t = new C1748t(c1749u3, j11, 0);
                i8 = 0;
            }
            interfaceC1745q.mo239K(c1748t);
            this.f11350g = 5;
            return i8;
        }
        if (i9 != 5) {
            throw new IllegalStateException();
        }
        this.f11349f.getClass();
        this.f11352i.getClass();
        C3167a c3167a2 = this.f11355l;
        if (c3167a2 != null && c3167a2.f11342c != null) {
            return c3167a2.m5545b((C1740l) interfaceC1744p, c1747s);
        }
        if (this.f11357n == -1) {
            C1749u c1749u4 = this.f11352i;
            ((C1740l) interfaceC1744p).f6226r = 0;
            C1740l c1740l4 = (C1740l) interfaceC1744p;
            c1740l4.m3819a(1, false);
            byte[] bArr4 = new byte[1];
            c1740l4.mo1735F(bArr4, 0, 1, false);
            boolean z12 = (bArr4[0] & 1) == 1;
            c1740l4.m3819a(2, false);
            r9 = z12 ? 7 : 6;
            C5642y c5642y6 = new C5642y(r9);
            byte[] bArr5 = c5642y6.f22535a;
            int i16 = 0;
            while (i16 < r9) {
                int m3821c = c1740l4.m3821c(bArr5, i16, r9 - i16);
                if (m3821c == -1) {
                    break;
                }
                i16 += m3821c;
            }
            c5642y6.m9407M(i16);
            c1740l4.f6226r = 0;
            try {
                long m9403I = c5642y6.m9403I();
                if (!z12) {
                    m9403I *= c1749u4.f6243b;
                }
                j10 = m9403I;
            } catch (NumberFormatException unused) {
                z10 = false;
            }
            if (!z10) {
                throw C4670V.m7743a(null, null);
            }
            this.f11357n = j10;
        } else {
            C5642y c5642y7 = this.f11345b;
            int i17 = c5642y7.f22537c;
            if (i17 < 32768) {
                int mo343N = ((C1740l) interfaceC1744p).mo343N(c5642y7.f22535a, i17, 32768 - i17);
                z8 = mo343N == -1;
                if (!z8) {
                    c5642y7.m9407M(i17 + mo343N);
                } else if (c5642y7.m9410a() == 0) {
                    long j13 = this.f11357n * 1000000;
                    C1749u c1749u5 = this.f11352i;
                    String str3 = AbstractC5617G.f22445a;
                    this.f11349f.mo294b(j13 / c1749u5.f6246e, 1, this.f11356m, 0, null);
                    return -1;
                }
            } else {
                z8 = false;
            }
            int i18 = c5642y7.f22536b;
            int i19 = this.f11356m;
            int i20 = this.f11353j;
            if (i19 < i20) {
                c5642y7.m9409O(Math.min(i20 - i19, c5642y7.m9410a()));
            }
            this.f11352i.getClass();
            int i21 = c5642y7.f22536b;
            while (true) {
                int i22 = c5642y7.f22537c - 16;
                C1747s c1747s2 = this.f11347d;
                if (i21 <= i22) {
                    c5642y7.m9408N(i21);
                    if (AbstractC1730b.m3794d(c5642y7, this.f11352i, this.f11354k, c1747s2)) {
                        c5642y7.m9408N(i21);
                        j9 = c1747s2.f6238a;
                        break;
                    }
                    i21++;
                } else {
                    if (z8) {
                        while (true) {
                            int i23 = c5642y7.f22537c;
                            if (i21 > i23 - this.f11353j) {
                                c5642y7.m9408N(i23);
                                break;
                            }
                            c5642y7.m9408N(i21);
                            try {
                                z9 = AbstractC1730b.m3794d(c5642y7, this.f11352i, this.f11354k, c1747s2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z9 = false;
                            }
                            if (c5642y7.f22536b > c5642y7.f22537c) {
                                z9 = false;
                            }
                            if (z9) {
                                c5642y7.m9408N(i21);
                                j9 = c1747s2.f6238a;
                                break;
                            }
                            i21++;
                        }
                    } else {
                        c5642y7.m9408N(i21);
                    }
                    j9 = -1;
                }
            }
            int i24 = c5642y7.f22536b - i18;
            c5642y7.m9408N(i18);
            this.f11349f.mo296d(i24, c5642y7);
            int i25 = this.f11356m + i24;
            this.f11356m = i25;
            if (j9 != -1) {
                long j14 = this.f11357n * 1000000;
                C1749u c1749u6 = this.f11352i;
                String str4 = AbstractC5617G.f22445a;
                this.f11349f.mo294b(j14 / c1749u6.f6246e, 1, i25, 0, null);
                this.f11356m = 0;
                this.f11357n = j9;
            }
            int length = c5642y7.f22535a.length - c5642y7.f22537c;
            if (c5642y7.m9410a() < 16 && length < 16) {
                int m9410a = c5642y7.m9410a();
                byte[] bArr6 = c5642y7.f22535a;
                System.arraycopy(bArr6, c5642y7.f22536b, bArr6, 0, m9410a);
                c5642y7.m9408N(0);
                c5642y7.m9407M(m9410a);
            }
        }
        return 0;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
