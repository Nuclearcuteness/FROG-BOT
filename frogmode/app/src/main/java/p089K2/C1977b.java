package p089K2;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p029D2.C0575p;
import p055G2.C1228m;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p101L5.C2967i;
import p172U1.AbstractC4668T;
import p172U1.C4670V;
import p172U1.C4709r;
import p172U1.C4711s;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: K2.b */
/* loaded from: classes3.dex */
public final class C1977b implements InterfaceC1743o {

    /* renamed from: a */
    public final C5642y f7127a;

    /* renamed from: b */
    public final C1228m f7128b;

    /* renamed from: c */
    public final boolean f7129c;

    /* renamed from: d */
    public final C5429g f7130d;

    /* renamed from: e */
    public int f7131e;

    /* renamed from: f */
    public InterfaceC1745q f7132f;

    /* renamed from: g */
    public C1978c f7133g;

    /* renamed from: h */
    public long f7134h;

    /* renamed from: i */
    public C1980e[] f7135i;

    /* renamed from: j */
    public long f7136j;

    /* renamed from: k */
    public C1980e f7137k;

    /* renamed from: l */
    public int f7138l;

    /* renamed from: m */
    public long f7139m;

    /* renamed from: n */
    public long f7140n;

    /* renamed from: o */
    public int f7141o;

    /* renamed from: p */
    public boolean f7142p;

    public C1977b(int i8, C5429g c5429g) {
        this.f7130d = c5429g;
        this.f7129c = (i8 & 1) == 0;
        this.f7127a = new C5642y(12);
        this.f7128b = new C1228m();
        this.f7132f = new C2967i(16);
        this.f7135i = new C1980e[0];
        this.f7139m = -1L;
        this.f7140n = -1L;
        this.f7138l = -1;
        this.f7134h = -9223372036854775807L;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        this.f7136j = -1L;
        this.f7137k = null;
        for (C1980e c1980e : this.f7135i) {
            if (c1980e.f7162k == 0) {
                c1980e.f7160i = 0;
            } else {
                c1980e.f7160i = c1980e.f7165n[AbstractC5617G.m9290e(c1980e.f7164m, j8, true)];
            }
        }
        if (j8 != 0) {
            this.f7131e = 6;
        } else if (this.f7135i.length == 0) {
            this.f7131e = 0;
        } else {
            this.f7131e = 3;
        }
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
        C5642y c5642y = this.f7127a;
        ((C1740l) interfaceC1744p).mo1735F(c5642y.f22535a, 0, 12, false);
        c5642y.m9408N(0);
        if (c5642y.m9422p() == 1179011410) {
            c5642y.m9409O(4);
            if (c5642y.m9422p() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f7131e = 0;
        if (this.f7129c) {
            interfaceC1745q = new C0575p(interfaceC1745q, this.f7130d);
        }
        this.f7132f = interfaceC1745q;
        this.f7136j = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010d  */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        boolean z8;
        C1980e c1980e;
        long j8;
        int i8;
        int i9;
        C1980e c1980e2;
        long j9 = this.f7136j;
        if (j9 != -1) {
            long j10 = ((C1740l) interfaceC1744p).f6224p;
            if (j9 < j10 || j9 > 262144 + j10) {
                c1747s.f6238a = j9;
                z8 = true;
                this.f7136j = -1L;
                if (!z8) {
                    return 1;
                }
                int i10 = this.f7131e;
                C1980e c1980e3 = null;
                int i11 = 4;
                C1228m c1228m = this.f7128b;
                C5642y c5642y = this.f7127a;
                switch (i10) {
                    case 0:
                        if (!mo331h(interfaceC1744p)) {
                            throw C4670V.m7743a(null, "AVI Header List not found");
                        }
                        ((C1740l) interfaceC1744p).m3824f(12, false);
                        this.f7131e = 1;
                        return 0;
                    case 1:
                        ((C1740l) interfaceC1744p).mo1759m(c5642y.f22535a, 0, 12, false);
                        c5642y.m9408N(0);
                        c1228m.getClass();
                        c1228m.f4216a = c5642y.m9422p();
                        c1228m.f4217b = c5642y.m9422p();
                        c1228m.f4218c = 0;
                        if (c1228m.f4216a != 1414744396) {
                            throw C4670V.m7743a(null, "LIST expected, found: " + c1228m.f4216a);
                        }
                        int m9422p = c5642y.m9422p();
                        c1228m.f4218c = m9422p;
                        if (m9422p == 1819436136) {
                            this.f7138l = c1228m.f4217b;
                            this.f7131e = 2;
                            return 0;
                        }
                        throw C4670V.m7743a(null, "hdrl expected, found: " + c1228m.f4218c);
                    case 2:
                        int i12 = this.f7138l - 4;
                        C5642y c5642y2 = new C5642y(i12);
                        ((C1740l) interfaceC1744p).mo1759m(c5642y2.f22535a, 0, i12, false);
                        C1981f m4136b = C1981f.m4136b(1819436136, c5642y2);
                        int i13 = m4136b.f7167b;
                        if (i13 != 1819436136) {
                            throw C4670V.m7743a(null, "Unexpected header list type " + i13);
                        }
                        C1978c c1978c = (C1978c) m4136b.m4137a(C1978c.class);
                        if (c1978c == null) {
                            throw C4670V.m7743a(null, "AviHeader not found");
                        }
                        this.f7133g = c1978c;
                        this.f7134h = c1978c.f7145c * c1978c.f7143a;
                        ArrayList arrayList = new ArrayList();
                        C8316O listIterator = m4136b.f7166a.listIterator(0);
                        int i14 = 0;
                        while (listIterator.hasNext()) {
                            InterfaceC1976a interfaceC1976a = (InterfaceC1976a) listIterator.next();
                            if (interfaceC1976a.getType() == 1819440243) {
                                C1981f c1981f = (C1981f) interfaceC1976a;
                                int i15 = i14 + 1;
                                C1979d c1979d = (C1979d) c1981f.m4137a(C1979d.class);
                                C1982g c1982g = (C1982g) c1981f.m4137a(C1982g.class);
                                if (c1979d == null) {
                                    AbstractC5622e.m9364k("AviExtractor", "Missing Stream Header");
                                } else if (c1982g == null) {
                                    AbstractC5622e.m9364k("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j11 = c1979d.f7148c;
                                    String str = AbstractC5617G.f22445a;
                                    long m9293f0 = AbstractC5617G.m9293f0(c1979d.f7149d, 1000000 * c1979d.f7147b, j11, RoundingMode.DOWN);
                                    C4711s c4711s = c1982g.f7168a;
                                    C4709r m7810a = c4711s.m7810a();
                                    m7810a.f18468a = Integer.toString(i14);
                                    int i16 = c1979d.f7150e;
                                    if (i16 != 0) {
                                        m7810a.f18481n = i16;
                                    }
                                    C1983h c1983h = (C1983h) c1981f.m4137a(C1983h.class);
                                    if (c1983h != null) {
                                        m7810a.f18469b = c1983h.f7169a;
                                    }
                                    int m7734i = AbstractC4668T.m7734i(c4711s.f18564n);
                                    if (m7734i == 1 || m7734i == 2) {
                                        InterfaceC1724I mo233B = this.f7132f.mo233B(i14, m7734i);
                                        AbstractC7166j.m12523q(m7810a, mo233B);
                                        this.f7134h = Math.max(this.f7134h, m9293f0);
                                        c1980e = new C1980e(i14, c1979d, mo233B);
                                        if (c1980e != null) {
                                            arrayList.add(c1980e);
                                        }
                                        i14 = i15;
                                    }
                                }
                                c1980e = null;
                                if (c1980e != null) {
                                }
                                i14 = i15;
                            }
                        }
                        this.f7135i = (C1980e[]) arrayList.toArray(new C1980e[0]);
                        this.f7132f.mo243i();
                        this.f7131e = 3;
                        return 0;
                    case 3:
                        long j12 = this.f7139m;
                        if (j12 != -1 && ((C1740l) interfaceC1744p).f6224p != j12) {
                            this.f7136j = j12;
                            return 0;
                        }
                        ((C1740l) interfaceC1744p).mo1735F(c5642y.f22535a, 0, 12, false);
                        C1740l c1740l = (C1740l) interfaceC1744p;
                        c1740l.f6226r = 0;
                        c5642y.m9408N(0);
                        c1228m.getClass();
                        c1228m.f4216a = c5642y.m9422p();
                        c1228m.f4217b = c5642y.m9422p();
                        c1228m.f4218c = 0;
                        int m9422p2 = c5642y.m9422p();
                        int i17 = c1228m.f4216a;
                        if (i17 == 1179011410) {
                            c1740l.m3824f(12, false);
                            return 0;
                        }
                        if (i17 != 1414744396 || m9422p2 != 1769369453) {
                            this.f7136j = c1740l.f6224p + c1228m.f4217b + 8;
                            return 0;
                        }
                        long j13 = c1740l.f6224p;
                        this.f7139m = j13;
                        this.f7140n = j13 + c1228m.f4217b + 8;
                        if (!this.f7142p) {
                            C1978c c1978c2 = this.f7133g;
                            c1978c2.getClass();
                            if ((c1978c2.f7144b & 16) == 16) {
                                this.f7131e = 4;
                                this.f7136j = this.f7140n;
                                return 0;
                            }
                            this.f7132f.mo239K(new C1748t(this.f7134h));
                            this.f7142p = true;
                        }
                        this.f7136j = c1740l.f6224p + 12;
                        this.f7131e = 6;
                        return 0;
                    case 4:
                        ((C1740l) interfaceC1744p).mo1759m(c5642y.f22535a, 0, 8, false);
                        c5642y.m9408N(0);
                        int m9422p3 = c5642y.m9422p();
                        int m9422p4 = c5642y.m9422p();
                        if (m9422p3 != 829973609) {
                            this.f7136j = ((C1740l) interfaceC1744p).f6224p + m9422p4;
                            return 0;
                        }
                        this.f7131e = 5;
                        this.f7141o = m9422p4;
                        return 0;
                    case 5:
                        C5642y c5642y3 = new C5642y(this.f7141o);
                        ((C1740l) interfaceC1744p).mo1759m(c5642y3.f22535a, 0, this.f7141o, false);
                        if (c5642y3.m9410a() < 16) {
                            j8 = 0;
                        } else {
                            int i18 = c5642y3.f22536b;
                            c5642y3.m9409O(8);
                            long m9422p5 = c5642y3.m9422p();
                            long j14 = this.f7139m;
                            j8 = m9422p5 > j14 ? 0L : j14 + 8;
                            c5642y3.m9408N(i18);
                        }
                        while (c5642y3.m9410a() >= 16) {
                            int m9422p6 = c5642y3.m9422p();
                            int m9422p7 = c5642y3.m9422p();
                            long m9422p8 = c5642y3.m9422p() + j8;
                            c5642y3.m9409O(i11);
                            C1980e[] c1980eArr = this.f7135i;
                            int length = c1980eArr.length;
                            while (true) {
                                if (i9 < length) {
                                    c1980e2 = c1980eArr[i9];
                                    i9 = (c1980e2.f7154c == m9422p6 || c1980e2.f7155d == m9422p6) ? 0 : i9 + 1;
                                } else {
                                    c1980e2 = null;
                                }
                            }
                            if (c1980e2 != null) {
                                boolean z9 = (m9422p7 & 16) == 16;
                                if (c1980e2.f7163l == -1) {
                                    c1980e2.f7163l = m9422p8;
                                }
                                if (z9) {
                                    if (c1980e2.f7162k == c1980e2.f7165n.length) {
                                        long[] jArr = c1980e2.f7164m;
                                        c1980e2.f7164m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr = c1980e2.f7165n;
                                        c1980e2.f7165n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                                    }
                                    long[] jArr2 = c1980e2.f7164m;
                                    int i19 = c1980e2.f7162k;
                                    jArr2[i19] = m9422p8;
                                    c1980e2.f7165n[i19] = c1980e2.f7161j;
                                    c1980e2.f7162k = i19 + 1;
                                }
                                c1980e2.f7161j++;
                            }
                            i11 = 4;
                        }
                        for (C1980e c1980e4 : this.f7135i) {
                            c1980e4.f7164m = Arrays.copyOf(c1980e4.f7164m, c1980e4.f7162k);
                            c1980e4.f7165n = Arrays.copyOf(c1980e4.f7165n, c1980e4.f7162k);
                            if ((c1980e4.f7154c & 1651965952) == 1651965952 && c1980e4.f7152a.f7151f != 0 && (i8 = c1980e4.f7162k) > 0) {
                                c1980e4.f7157f = i8;
                            }
                        }
                        this.f7142p = true;
                        if (this.f7135i.length == 0) {
                            this.f7132f.mo239K(new C1748t(this.f7134h));
                        } else {
                            this.f7132f.mo239K(new C1748t(this, this.f7134h, 2));
                        }
                        this.f7131e = 6;
                        this.f7136j = this.f7139m;
                        return 0;
                    case 6:
                        if (((C1740l) interfaceC1744p).f6224p >= this.f7140n) {
                            return -1;
                        }
                        C1980e c1980e5 = this.f7137k;
                        if (c1980e5 != null) {
                            int i20 = c1980e5.f7159h;
                            int mo293a = i20 - c1980e5.f7153b.mo293a(interfaceC1744p, i20, false);
                            c1980e5.f7159h = mo293a;
                            boolean z10 = mo293a == 0;
                            if (z10) {
                                if (c1980e5.f7158g > 0) {
                                    int i21 = c1980e5.f7160i;
                                    c1980e5.f7153b.mo294b((c1980e5.f7156e * i21) / c1980e5.f7157f, Arrays.binarySearch(c1980e5.f7165n, i21) >= 0 ? 1 : 0, c1980e5.f7158g, 0, null);
                                }
                                c1980e5.f7160i++;
                            }
                            if (z10) {
                                this.f7137k = null;
                            }
                            return 0;
                        }
                        C1740l c1740l2 = (C1740l) interfaceC1744p;
                        if ((c1740l2.f6224p & 1) == 1) {
                            c1740l2.m3824f(1, false);
                        }
                        c1740l2.mo1735F(c5642y.f22535a, 0, 12, false);
                        c5642y.m9408N(0);
                        int m9422p9 = c5642y.m9422p();
                        if (m9422p9 == 1414744396) {
                            c5642y.m9408N(8);
                            c1740l2.m3824f(c5642y.m9422p() == 1769369453 ? 12 : 8, false);
                            c1740l2.f6226r = 0;
                            return 0;
                        }
                        int m9422p10 = c5642y.m9422p();
                        if (m9422p9 == 1263424842) {
                            this.f7136j = c1740l2.f6224p + m9422p10 + 8;
                            return 0;
                        }
                        c1740l2.m3824f(8, false);
                        c1740l2.f6226r = 0;
                        for (C1980e c1980e6 : this.f7135i) {
                            if (c1980e6.f7154c == m9422p9 || c1980e6.f7155d == m9422p9) {
                                c1980e3 = c1980e6;
                                if (c1980e3 != null) {
                                    this.f7136j = c1740l2.f6224p + m9422p10;
                                    return 0;
                                }
                                c1980e3.f7158g = m9422p10;
                                c1980e3.f7159h = m9422p10;
                                this.f7137k = c1980e3;
                                return 0;
                            }
                        }
                        if (c1980e3 != null) {
                        }
                        break;
                    default:
                        throw new AssertionError();
                }
            } else {
                ((C1740l) interfaceC1744p).m3824f((int) (j9 - j10), false);
            }
        }
        z8 = false;
        this.f7136j = -1L;
        if (!z8) {
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
