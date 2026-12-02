package p139Q2;

import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import p038E3.C0767b;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4709r;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p200X2.C5644a;
import p246c3.C6482l;
import p271f3.AbstractC7166j;
import p271f3.InterfaceC7167k;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: Q2.a */
/* loaded from: classes3.dex */
public final class C3652a implements InterfaceC1743o {

    /* renamed from: b */
    public InterfaceC1745q f13243b;

    /* renamed from: c */
    public int f13244c;

    /* renamed from: d */
    public int f13245d;

    /* renamed from: e */
    public int f13246e;

    /* renamed from: g */
    public C5644a f13248g;

    /* renamed from: h */
    public C1740l f13249h;

    /* renamed from: i */
    public C0767b f13250i;

    /* renamed from: j */
    public C6482l f13251j;

    /* renamed from: a */
    public final C5642y f13242a = new C5642y(2);

    /* renamed from: f */
    public long f13247f = -1;

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
        C6482l c6482l = this.f13251j;
        if (c6482l != null) {
            c6482l.getClass();
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        if (j8 == 0) {
            this.f13244c = 0;
            this.f13251j = null;
        } else if (this.f13244c == 5) {
            C6482l c6482l = this.f13251j;
            c6482l.getClass();
            c6482l.mo328b(j8, j9);
        }
    }

    /* renamed from: c */
    public final void m6773c() {
        InterfaceC1745q interfaceC1745q = this.f13243b;
        interfaceC1745q.getClass();
        interfaceC1745q.mo243i();
        this.f13243b.mo239K(new C1748t(-9223372036854775807L));
        this.f13244c = 6;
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
        C5642y c5642y = this.f13242a;
        c5642y.m9405K(2);
        c1740l.mo1735F(c5642y.f22535a, 0, 2, false);
        if (c5642y.m9402H() == 65496) {
            c5642y.m9405K(2);
            c1740l.mo1735F(c5642y.f22535a, 0, 2, false);
            int m9402H = c5642y.m9402H();
            this.f13245d = m9402H;
            if (m9402H == 65504) {
                c5642y.m9405K(2);
                c1740l.mo1735F(c5642y.f22535a, 0, 2, false);
                c1740l.m3819a(c5642y.m9402H() - 2, false);
                c5642y.m9405K(2);
                c1740l.mo1735F(c5642y.f22535a, 0, 2, false);
                this.f13245d = c5642y.m9402H();
            }
            if (this.f13245d == 65505) {
                return true;
            }
        }
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f13243b = interfaceC1745q;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x018c  */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        String m9429w;
        C0767b c0767b;
        C8354n0 c8354n0;
        int i8;
        C5644a c5644a;
        long j8;
        long j9;
        int i9 = this.f13244c;
        long j10 = -1;
        C5642y c5642y = this.f13242a;
        if (i9 == 0) {
            c5642y.m9405K(2);
            ((C1740l) interfaceC1744p).mo1759m(c5642y.f22535a, 0, 2, false);
            int m9402H = c5642y.m9402H();
            this.f13245d = m9402H;
            if (m9402H == 65498) {
                if (this.f13247f != -1) {
                    this.f13244c = 4;
                    return 0;
                }
                m6773c();
                return 0;
            }
            if ((m9402H < 65488 || m9402H > 65497) && m9402H != 65281) {
                this.f13244c = 1;
            }
        } else {
            if (i9 == 1) {
                c5642y.m9405K(2);
                ((C1740l) interfaceC1744p).mo1759m(c5642y.f22535a, 0, 2, false);
                this.f13246e = c5642y.m9402H() - 2;
                this.f13244c = 2;
                return 0;
            }
            if (i9 != 2) {
                if (i9 != 4) {
                    if (i9 != 5) {
                        if (i9 == 6) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    if (this.f13250i == null || interfaceC1744p != this.f13249h) {
                        C1740l c1740l = (C1740l) interfaceC1744p;
                        this.f13249h = c1740l;
                        this.f13250i = new C0767b(c1740l, this.f13247f);
                    }
                    C6482l c6482l = this.f13251j;
                    c6482l.getClass();
                    int mo333m = c6482l.mo333m(this.f13250i, c1747s);
                    if (mo333m == 1) {
                        c1747s.f6238a += this.f13247f;
                    }
                    return mo333m;
                }
                long j11 = ((C1740l) interfaceC1744p).f6224p;
                long j12 = this.f13247f;
                if (j11 != j12) {
                    c1747s.f6238a = j12;
                    return 1;
                }
                C1740l c1740l2 = (C1740l) interfaceC1744p;
                if (!c1740l2.mo1735F(c5642y.f22535a, 0, 1, true)) {
                    m6773c();
                    return 0;
                }
                c1740l2.f6226r = 0;
                if (this.f13251j == null) {
                    this.f13251j = new C6482l(InterfaceC7167k.f28844h, 8);
                }
                C0767b c0767b2 = new C0767b(c1740l2, this.f13247f);
                this.f13250i = c0767b2;
                if (!this.f13251j.mo331h(c0767b2)) {
                    m6773c();
                    return 0;
                }
                C6482l c6482l2 = this.f13251j;
                long j13 = this.f13247f;
                InterfaceC1745q interfaceC1745q = this.f13243b;
                interfaceC1745q.getClass();
                c6482l2.mo332i(new C0767b(j13, interfaceC1745q, 5));
                C5644a c5644a2 = this.f13248g;
                c5644a2.getClass();
                InterfaceC1745q interfaceC1745q2 = this.f13243b;
                interfaceC1745q2.getClass();
                InterfaceC1724I mo233B = interfaceC1745q2.mo233B(1024, 4);
                C4709r c4709r = new C4709r();
                c4709r.f18479l = AbstractC4668T.m7742q("image/jpeg");
                c4709r.f18478k = new C4667S(c5644a2);
                AbstractC7166j.m12523q(c4709r, mo233B);
                this.f13244c = 5;
                return 0;
            }
            if (this.f13245d == 65505) {
                C5642y c5642y2 = new C5642y(this.f13246e);
                ((C1740l) interfaceC1744p).mo1759m(c5642y2.f22535a, 0, this.f13246e, false);
                if (this.f13248g == null && "http://ns.adobe.com/xap/1.0/".equals(c5642y2.m9429w()) && (m9429w = c5642y2.m9429w()) != null) {
                    long j14 = ((C1740l) interfaceC1744p).f6223o;
                    if (j14 != -1) {
                        try {
                            c0767b = AbstractC3655d.m6774a(m9429w);
                        } catch (C4670V | NumberFormatException | XmlPullParserException unused) {
                            AbstractC5622e.m9364k("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                            c0767b = null;
                        }
                        if (c0767b != null && (i8 = (c8354n0 = (C8354n0) c0767b.f2694o).f35982p) >= 2) {
                            int i10 = i8 - 1;
                            long j15 = -1;
                            long j16 = -1;
                            long j17 = -1;
                            long j18 = -1;
                            boolean z8 = false;
                            while (i10 >= 0) {
                                C3653b c3653b = (C3653b) c8354n0.get(i10);
                                boolean equals = "video/mp4".equals(c3653b.f13252a) | z8;
                                if (i10 == 0) {
                                    j8 = j10;
                                    j14 -= c3653b.f13254c;
                                    j9 = 0;
                                } else {
                                    j8 = j10;
                                    j9 = j14 - c3653b.f13253b;
                                }
                                long j19 = j14;
                                j14 = j9;
                                if (!equals || j14 == j19) {
                                    z8 = equals;
                                } else {
                                    j18 = j19 - j14;
                                    j17 = j14;
                                    z8 = false;
                                }
                                if (i10 == 0) {
                                    j16 = j19;
                                    j15 = j14;
                                }
                                i10--;
                                j10 = j8;
                            }
                            long j20 = j10;
                            if (j17 != j20 && j18 != j20 && j15 != j20 && j16 != j20) {
                                c5644a = new C5644a(j15, j16, c0767b.f2693n, j17, j18);
                                this.f13248g = c5644a;
                                if (c5644a != null) {
                                    this.f13247f = c5644a.f22548d;
                                }
                            }
                        }
                    }
                    c5644a = null;
                    this.f13248g = c5644a;
                    if (c5644a != null) {
                    }
                }
            } else {
                ((C1740l) interfaceC1744p).m3824f(this.f13246e, false);
            }
            this.f13244c = 0;
        }
        return 0;
    }
}
