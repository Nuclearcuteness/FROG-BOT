package p246c3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p003A2.C0061c;
import p008B.AbstractC0203L;
import p029D2.C0575p;
import p072I2.AbstractC1730b;
import p072I2.C1717B;
import p072I2.C1719D;
import p072I2.C1725J;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.C1751w;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1722G;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p200X2.C5644a;
import p200X2.C5645b;
import p200X2.C5646c;
import p208Y1.AbstractC5735p;
import p208Y1.C5720a;
import p208Y1.C5722c;
import p208Y1.C5723d;
import p271f3.AbstractC7166j;
import p271f3.InterfaceC7167k;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: c3.l */
/* loaded from: classes3.dex */
public final class C6482l implements InterfaceC1743o, InterfaceC1718C {

    /* renamed from: A */
    public C6481k[] f26126A;

    /* renamed from: B */
    public long[][] f26127B;

    /* renamed from: C */
    public int f26128C;

    /* renamed from: D */
    public long f26129D;

    /* renamed from: E */
    public int f26130E;

    /* renamed from: F */
    public C5644a f26131F;

    /* renamed from: a */
    public final InterfaceC7167k f26132a;

    /* renamed from: b */
    public final int f26133b;

    /* renamed from: c */
    public final C5642y f26134c;

    /* renamed from: d */
    public final C5642y f26135d;

    /* renamed from: e */
    public final C5642y f26136e;

    /* renamed from: f */
    public final C5642y f26137f;

    /* renamed from: g */
    public final ArrayDeque f26138g;

    /* renamed from: h */
    public final C6485o f26139h;

    /* renamed from: i */
    public final ArrayList f26140i;

    /* renamed from: j */
    public C8354n0 f26141j;

    /* renamed from: k */
    public int f26142k;

    /* renamed from: l */
    public int f26143l;

    /* renamed from: m */
    public long f26144m;

    /* renamed from: n */
    public int f26145n;

    /* renamed from: o */
    public C5642y f26146o;

    /* renamed from: p */
    public int f26147p;

    /* renamed from: q */
    public int f26148q;

    /* renamed from: r */
    public int f26149r;

    /* renamed from: s */
    public int f26150s;

    /* renamed from: t */
    public boolean f26151t;

    /* renamed from: u */
    public boolean f26152u;

    /* renamed from: v */
    public boolean f26153v;

    /* renamed from: w */
    public long f26154w;

    /* renamed from: x */
    public boolean f26155x;

    /* renamed from: y */
    public long f26156y;

    /* renamed from: z */
    public InterfaceC1745q f26157z;

    public C6482l(InterfaceC7167k interfaceC7167k, int i8) {
        this.f26132a = interfaceC7167k;
        this.f26133b = i8;
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f26141j = C8354n0.f35980q;
        this.f26142k = (i8 & 4) != 0 ? 3 : 0;
        this.f26139h = new C6485o();
        this.f26140i = new ArrayList();
        this.f26137f = new C5642y(16);
        this.f26138g = new ArrayDeque();
        this.f26134c = new C5642y(AbstractC5735p.f22740a);
        this.f26135d = new C5642y(6);
        this.f26136e = new C5642y();
        this.f26147p = -1;
        this.f26157z = InterfaceC1745q.f6236e;
        this.f26126A = new C6481k[0];
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        this.f26138g.clear();
        this.f26145n = 0;
        this.f26147p = -1;
        this.f26148q = 0;
        this.f26149r = 0;
        this.f26150s = 0;
        this.f26151t = false;
        if (j8 == 0) {
            if (this.f26142k != 3) {
                this.f26142k = 0;
                this.f26145n = 0;
                return;
            } else {
                C6485o c6485o = this.f26139h;
                c6485o.f26167a.clear();
                c6485o.f26168b = 0;
                this.f26140i.clear();
                return;
            }
        }
        for (C6481k c6481k : this.f26126A) {
            C6490t c6490t = c6481k.f26122b;
            int m9290e = AbstractC5617G.m9290e(c6490t.f26210f, j9, false);
            while (true) {
                if (m9290e < 0) {
                    m9290e = -1;
                    break;
                } else if ((c6490t.f26211g[m9290e] & 1) != 0) {
                    break;
                } else {
                    m9290e--;
                }
            }
            if (m9290e == -1) {
                m9290e = c6490t.m11257a(j9);
            }
            c6481k.f26125e = m9290e;
            C1725J c1725j = c6481k.f26124d;
            if (c1725j != null) {
                c1725j.f6129b = false;
                c1725j.f6130c = 0;
            }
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
        return this.f26141j;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return true;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        C8354n0 c8354n0;
        InterfaceC1722G m11255n = AbstractC6486p.m11255n(interfaceC1744p, false, (this.f26133b & 2) != 0);
        if (m11255n != null) {
            c8354n0 = AbstractC8318Q.m13924t(m11255n);
        } else {
            C8316O c8316o = AbstractC8318Q.f35904n;
            c8354n0 = C8354n0.f35980q;
        }
        this.f26141j = c8354n0;
        return m11255n == null;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        if ((this.f26133b & 16) == 0) {
            interfaceC1745q = new C0575p(interfaceC1745q, this.f26132a);
        }
        this.f26157z = interfaceC1745q;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1 A[EDGE_INSN: B:67:0x00e1->B:68:0x00e1 BREAK  A[LOOP:1: B:28:0x0079->B:57:0x00db], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f0  */
    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1717B mo3764j(long j8) {
        long j9;
        long j10;
        long j11;
        long j12;
        int i8;
        C6481k[] c6481kArr;
        int i9;
        int[] iArr;
        int m11257a;
        C6482l c6482l = this;
        C6481k[] c6481kArr2 = c6482l.f26126A;
        int length = c6481kArr2.length;
        C1719D c1719d = C1719D.f6114c;
        if (length == 0) {
            return new C1717B(c1719d, c1719d);
        }
        int i10 = c6482l.f26128C;
        boolean z8 = false;
        long j13 = -1;
        if (i10 != -1) {
            C6490t c6490t = c6481kArr2[i10].f26122b;
            long[] jArr = c6490t.f26210f;
            int m9290e = AbstractC5617G.m9290e(jArr, j8, false);
            while (true) {
                if (m9290e < 0) {
                    m9290e = -1;
                    break;
                }
                if ((c6490t.f26211g[m9290e] & 1) != 0) {
                    break;
                }
                m9290e--;
            }
            if (m9290e == -1) {
                m9290e = c6490t.m11257a(j8);
            }
            if (m9290e == -1) {
                return new C1717B(c1719d, c1719d);
            }
            j11 = jArr[m9290e];
            long[] jArr2 = c6490t.f26207c;
            j10 = jArr2[m9290e];
            if (j11 < j8) {
                j9 = -9223372036854775807L;
                if (m9290e < c6490t.f26206b - 1 && (m11257a = c6490t.m11257a(j8)) != -1 && m11257a != m9290e) {
                    j12 = jArr[m11257a];
                    j13 = jArr2[m11257a];
                    long j14 = j10;
                    i8 = 0;
                    while (true) {
                        c6481kArr = c6482l.f26126A;
                        if (i8 < c6481kArr.length) {
                            break;
                        }
                        if (i8 != c6482l.f26128C) {
                            C6490t c6490t2 = c6481kArr[i8].f26122b;
                            long[] jArr3 = c6490t2.f26210f;
                            int m9290e2 = AbstractC5617G.m9290e(jArr3, j11, z8);
                            while (true) {
                                iArr = c6490t2.f26211g;
                                if (m9290e2 < 0) {
                                    m9290e2 = -1;
                                    break;
                                }
                                if ((iArr[m9290e2] & 1) != 0) {
                                    break;
                                }
                                m9290e2--;
                            }
                            if (m9290e2 == -1) {
                                m9290e2 = c6490t2.m11257a(j11);
                            }
                            long[] jArr4 = c6490t2.f26207c;
                            if (m9290e2 == -1) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                                j14 = Math.min(jArr4[m9290e2], j14);
                            }
                            if (j12 != j9) {
                                int m9290e3 = AbstractC5617G.m9290e(jArr3, j12, false);
                                while (true) {
                                    if (m9290e3 < 0) {
                                        m9290e3 = -1;
                                        break;
                                    }
                                    if ((iArr[m9290e3] & 1) != 0) {
                                        break;
                                    }
                                    m9290e3--;
                                }
                                if (m9290e3 == -1) {
                                    m9290e3 = c6490t2.m11257a(j12);
                                }
                                if (m9290e3 != -1) {
                                    j13 = Math.min(jArr4[m9290e3], j13);
                                }
                                i8 = i9 + 1;
                                c6482l = this;
                                z8 = false;
                            }
                        } else {
                            i9 = i8;
                        }
                        i8 = i9 + 1;
                        c6482l = this;
                        z8 = false;
                    }
                    C1719D c1719d2 = new C1719D(j11, j14);
                    return j12 != j9 ? new C1717B(c1719d2, c1719d2) : new C1717B(c1719d2, new C1719D(j12, j13));
                }
            } else {
                j9 = -9223372036854775807L;
            }
        } else {
            j9 = -9223372036854775807L;
            j10 = Long.MAX_VALUE;
            j11 = j8;
        }
        j12 = j9;
        long j142 = j10;
        i8 = 0;
        while (true) {
            c6481kArr = c6482l.f26126A;
            if (i8 < c6481kArr.length) {
            }
            i8 = i9 + 1;
            c6482l = this;
            z8 = false;
        }
        C1719D c1719d22 = new C1719D(j11, j142);
        if (j12 != j9) {
        }
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return this.f26129D;
    }

    /* JADX WARN: Removed duplicated region for block: B:240:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0501  */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        C5722c c5722c;
        boolean z8;
        char c6;
        int i8;
        int i9;
        int i10;
        int i11;
        int m9420n;
        int i12;
        long j8;
        char c8;
        char c9;
        boolean z9;
        do {
            do {
                int i13 = 4;
                int i14 = this.f26142k;
                ArrayDeque arrayDeque = this.f26138g;
                C5642y c5642y = this.f26136e;
                int i15 = this.f26133b;
                if (i14 == 0) {
                    int i16 = this.f26145n;
                    C5642y c5642y2 = this.f26137f;
                    if (i16 == 0) {
                        if (interfaceC1744p.mo1759m(c5642y2.f22535a, 0, 8, true)) {
                            this.f26145n = 8;
                            c5642y2.m9408N(0);
                            this.f26144m = c5642y2.m9398D();
                            this.f26143l = c5642y2.m9420n();
                        } else {
                            if (this.f26130E == 2 && (i15 & 2) != 0) {
                                InterfaceC1724I mo233B = this.f26157z.mo233B(0, 4);
                                C5644a c5644a = this.f26131F;
                                C4667S c4667s = c5644a == null ? null : new C4667S(c5644a);
                                C4709r c4709r = new C4709r();
                                c4709r.f18478k = c4667s;
                                AbstractC7166j.m12523q(c4709r, mo233B);
                                this.f26157z.mo243i();
                                this.f26157z.mo239K(new C1748t(-9223372036854775807L));
                            }
                            z8 = false;
                        }
                    }
                    long j9 = this.f26144m;
                    if (j9 == 1) {
                        interfaceC1744p.readFully(c5642y2.f22535a, 8, 8);
                        this.f26145n += 8;
                        this.f26144m = c5642y2.m9401G();
                    } else if (j9 == 0) {
                        long mo1760o = interfaceC1744p.mo1760o();
                        if (mo1760o == -1 && (c5722c = (C5722c) arrayDeque.peek()) != null) {
                            mo1760o = c5722c.f22677o;
                        }
                        if (mo1760o != -1) {
                            this.f26144m = (mo1760o - interfaceC1744p.mo1741O()) + this.f26145n;
                        }
                    }
                    long j10 = this.f26144m;
                    int i17 = this.f26145n;
                    if (j10 < i17) {
                        throw C4670V.m7745c("Atom size less than header length (unsupported).");
                    }
                    int i18 = this.f26143l;
                    if (i18 == 1836019574 || i18 == 1953653099 || i18 == 1835297121 || i18 == 1835626086 || i18 == 1937007212 || i18 == 1701082227 || i18 == 1835365473 || i18 == 1635284069) {
                        long mo1741O = interfaceC1744p.mo1741O();
                        long j11 = this.f26144m;
                        long j12 = this.f26145n;
                        long j13 = (mo1741O + j11) - j12;
                        if (j11 != j12 && this.f26143l == 1835365473) {
                            c5642y.m9405K(8);
                            interfaceC1744p.mo1739L(c5642y.f22535a, 0, 8);
                            AbstractC6474d.m11215a(c5642y);
                            interfaceC1744p.mo1766y(c5642y.f22536b);
                            interfaceC1744p.mo1765x();
                        }
                        arrayDeque.push(new C5722c(this.f26143l, j13));
                        if (this.f26144m == this.f26145n) {
                            m11236n(j13);
                        } else {
                            this.f26142k = 0;
                            this.f26145n = 0;
                            z8 = true;
                        }
                    } else if (i18 == 1835296868 || i18 == 1836476516 || i18 == 1751411826 || i18 == 1937011556 || i18 == 1937011827 || i18 == 1937011571 || i18 == 1668576371 || i18 == 1701606260 || i18 == 1937011555 || i18 == 1937011578 || i18 == 1937013298 || i18 == 1937007471 || i18 == 1668232756 || i18 == 1953196132 || i18 == 1718909296 || i18 == 1969517665 || i18 == 1801812339 || i18 == 1768715124) {
                        AbstractC3489c.m6426F(i17 == 8);
                        AbstractC3489c.m6426F(this.f26144m <= 2147483647L);
                        C5642y c5642y3 = new C5642y((int) this.f26144m);
                        System.arraycopy(c5642y2.f22535a, 0, c5642y3.f22535a, 0, 8);
                        this.f26146o = c5642y3;
                        this.f26142k = 1;
                    } else {
                        long mo1741O2 = interfaceC1744p.mo1741O();
                        long j14 = this.f26145n;
                        long j15 = mo1741O2 - j14;
                        if (this.f26143l == 1836086884) {
                            this.f26131F = new C5644a(0L, j15, -9223372036854775807L, j15 + j14, this.f26144m - j14);
                        }
                        this.f26146o = null;
                        this.f26142k = 1;
                    }
                    z8 = true;
                } else {
                    if (i14 != 1) {
                        if (i14 != 2) {
                            if (i14 != 3) {
                                throw new IllegalStateException();
                            }
                            ArrayList arrayList = this.f26140i;
                            C6485o c6485o = this.f26139h;
                            int i19 = c6485o.f26168b;
                            if (i19 != 0) {
                                if (i19 != 1) {
                                    ArrayList arrayList2 = c6485o.f26167a;
                                    short s7 = 2192;
                                    if (i19 == 2) {
                                        long mo1760o2 = interfaceC1744p.mo1760o();
                                        int i20 = c6485o.f26169c - 20;
                                        C5642y c5642y4 = new C5642y(i20);
                                        interfaceC1744p.readFully(c5642y4.f22535a, 0, i20);
                                        int i21 = 0;
                                        while (i21 < i20 / 12) {
                                            c5642y4.m9409O(2);
                                            short m9424r = c5642y4.m9424r();
                                            if (m9424r != s7 && m9424r != 2816 && m9424r != 2817 && m9424r != 2819) {
                                                if (m9424r != 2820) {
                                                    c5642y4.m9409O(8);
                                                    j8 = mo1760o2;
                                                    i21++;
                                                    mo1760o2 = j8;
                                                    s7 = 2192;
                                                }
                                            }
                                            j8 = mo1760o2;
                                            arrayList2.add(new C6484n(c5642y4.m9422p(), (j8 - c6485o.f26169c) - c5642y4.m9422p()));
                                            i21++;
                                            mo1760o2 = j8;
                                            s7 = 2192;
                                        }
                                        if (arrayList2.isEmpty()) {
                                            c1747s.f6238a = 0L;
                                        } else {
                                            c6485o.f26168b = 3;
                                            c1747s.f6238a = ((C6484n) arrayList2.get(0)).f26163a;
                                        }
                                    } else {
                                        if (i19 != 3) {
                                            throw new IllegalStateException();
                                        }
                                        long mo1741O3 = interfaceC1744p.mo1741O();
                                        int mo1760o3 = (int) ((interfaceC1744p.mo1760o() - interfaceC1744p.mo1741O()) - c6485o.f26169c);
                                        C5642y c5642y5 = new C5642y(mo1760o3);
                                        interfaceC1744p.readFully(c5642y5.f22535a, 0, mo1760o3);
                                        int i22 = 0;
                                        while (i22 < arrayList2.size()) {
                                            C6484n c6484n = (C6484n) arrayList2.get(i22);
                                            c5642y5.m9408N((int) (c6484n.f26163a - mo1741O3));
                                            c5642y5.m9409O(i13);
                                            int m9422p = c5642y5.m9422p();
                                            Charset charset = StandardCharsets.UTF_8;
                                            String m9432z = c5642y5.m9432z(m9422p, charset);
                                            switch (m9432z.hashCode()) {
                                                case -1711564334:
                                                    if (m9432z.equals("SlowMotion_Data")) {
                                                        c8 = 0;
                                                        break;
                                                    }
                                                    c8 = 65535;
                                                    break;
                                                case -1332107749:
                                                    if (m9432z.equals("Super_SlowMotion_Edit_Data")) {
                                                        c8 = 1;
                                                        break;
                                                    }
                                                    c8 = 65535;
                                                    break;
                                                case -1251387154:
                                                    if (m9432z.equals("Super_SlowMotion_Data")) {
                                                        c8 = 2;
                                                        break;
                                                    }
                                                    c8 = 65535;
                                                    break;
                                                case -830665521:
                                                    if (m9432z.equals("Super_SlowMotion_Deflickering_On")) {
                                                        c8 = 3;
                                                        break;
                                                    }
                                                    c8 = 65535;
                                                    break;
                                                case 1760745220:
                                                    if (m9432z.equals("Super_SlowMotion_BGM")) {
                                                        c8 = 4;
                                                        break;
                                                    }
                                                    c8 = 65535;
                                                    break;
                                                default:
                                                    c8 = 65535;
                                                    break;
                                            }
                                            switch (c8) {
                                                case 0:
                                                    c9 = 2192;
                                                    break;
                                                case 1:
                                                    c9 = 2819;
                                                    break;
                                                case 2:
                                                    c9 = 2816;
                                                    break;
                                                case 3:
                                                    c9 = 2820;
                                                    break;
                                                case 4:
                                                    c9 = 2817;
                                                    break;
                                                default:
                                                    throw C4670V.m7743a(null, "Invalid SEF name");
                                            }
                                            int i23 = c6484n.f26164b - (m9422p + 8);
                                            if (c9 == 2192) {
                                                ArrayList arrayList3 = new ArrayList();
                                                List m101H = C6485o.f26166e.m101H(c5642y5.m9432z(i23, charset));
                                                for (int i24 = 0; i24 < m101H.size(); i24++) {
                                                    List m101H2 = C6485o.f26165d.m101H((CharSequence) m101H.get(i24));
                                                    if (m101H2.size() != 3) {
                                                        throw C4670V.m7743a(null, null);
                                                    }
                                                    try {
                                                        arrayList3.add(new C5645b(1 << (Integer.parseInt((String) m101H2.get(2)) - 1), Long.parseLong((String) m101H2.get(0)), Long.parseLong((String) m101H2.get(1))));
                                                    } catch (NumberFormatException e3) {
                                                        throw C4670V.m7743a(e3, null);
                                                    }
                                                }
                                                arrayList.add(new C5646c(arrayList3));
                                            } else if (c9 != 2816 && c9 != 2817 && c9 != 2819 && c9 != 2820) {
                                                throw new IllegalStateException();
                                            }
                                            i22++;
                                            i13 = 4;
                                        }
                                        c1747s.f6238a = 0L;
                                    }
                                } else {
                                    C5642y c5642y6 = new C5642y(8);
                                    interfaceC1744p.readFully(c5642y6.f22535a, 0, 8);
                                    c6485o.f26169c = c5642y6.m9422p() + 8;
                                    if (c5642y6.m9420n() != 1397048916) {
                                        c1747s.f6238a = 0L;
                                    } else {
                                        c1747s.f6238a = interfaceC1744p.mo1741O() - (c6485o.f26169c - 12);
                                        c6485o.f26168b = 2;
                                    }
                                }
                                i12 = 1;
                            } else {
                                long mo1760o4 = interfaceC1744p.mo1760o();
                                c1747s.f6238a = (mo1760o4 == -1 || mo1760o4 < 8) ? 0L : mo1760o4 - 8;
                                i12 = 1;
                                c6485o.f26168b = 1;
                            }
                            if (c1747s.f6238a != 0) {
                                return 1;
                            }
                            this.f26142k = 0;
                            this.f26145n = 0;
                            return i12;
                        }
                        long mo1741O4 = interfaceC1744p.mo1741O();
                        if (this.f26147p == -1) {
                            int i25 = -1;
                            int i26 = -1;
                            boolean z10 = true;
                            boolean z11 = true;
                            int i27 = 0;
                            long j16 = Long.MAX_VALUE;
                            long j17 = Long.MAX_VALUE;
                            long j18 = Long.MAX_VALUE;
                            while (true) {
                                C6481k[] c6481kArr = this.f26126A;
                                if (i27 >= c6481kArr.length) {
                                    break;
                                }
                                C6481k c6481k = c6481kArr[i27];
                                int i28 = c6481k.f26125e;
                                C6490t c6490t = c6481k.f26122b;
                                if (i28 != c6490t.f26206b) {
                                    long j19 = c6490t.f26207c[i28];
                                    long[][] jArr = this.f26127B;
                                    String str = AbstractC5617G.f22445a;
                                    long j20 = jArr[i27][i28];
                                    long j21 = j19 - mo1741O4;
                                    boolean z12 = j21 < 0 || j21 >= 262144;
                                    if ((!z12 && z11) || (z12 == z11 && j21 < j18)) {
                                        z11 = z12;
                                        j17 = j20;
                                        i26 = i27;
                                        j18 = j21;
                                    }
                                    if (j20 < j16) {
                                        z10 = z12;
                                        j16 = j20;
                                        i25 = i27;
                                    }
                                }
                                i27++;
                            }
                            if (j16 == Long.MAX_VALUE || !z10 || j17 < j16 + 10485760) {
                                i25 = i26;
                            }
                            this.f26147p = i25;
                            if (i25 == -1) {
                                return -1;
                            }
                        }
                        C6481k c6481k2 = this.f26126A[this.f26147p];
                        InterfaceC1724I interfaceC1724I = c6481k2.f26123c;
                        int i29 = c6481k2.f26125e;
                        C6490t c6490t2 = c6481k2.f26122b;
                        long j22 = c6490t2.f26207c[i29] + this.f26156y;
                        int[] iArr = c6490t2.f26208d;
                        int i30 = iArr[i29];
                        long j23 = (j22 - mo1741O4) + this.f26148q;
                        if (j23 < 0 || j23 >= 262144) {
                            c1747s.f6238a = j22;
                            return 1;
                        }
                        C6487q c6487q = c6481k2.f26121a;
                        if (c6487q.f26178h == 1) {
                            j23 += 8;
                            i30 -= 8;
                        }
                        interfaceC1744p.mo1766y((int) j23);
                        C4711s c4711s = c6487q.f26177g;
                        boolean equals = Objects.equals(c4711s.f18564n, "video/avc");
                        String str2 = c4711s.f18564n;
                        if (!equals ? !Objects.equals(str2, "video/hevc") || (i15 & 128) == 0 : (i15 & 32) == 0) {
                            c6 = 1;
                            this.f26151t = true;
                        } else {
                            c6 = 1;
                        }
                        int i31 = c6487q.f26181k;
                        C1725J c1725j = c6481k2.f26124d;
                        if (i31 == 0) {
                            if ("audio/ac4".equals(str2)) {
                                if (this.f26149r == 0) {
                                    AbstractC1730b.m3799i(i30, c5642y);
                                    i8 = 7;
                                    interfaceC1724I.mo296d(7, c5642y);
                                    this.f26149r += 7;
                                } else {
                                    i8 = 7;
                                }
                                i30 += i8;
                            } else if (c1725j != null) {
                                c1725j.m3767c(interfaceC1744p);
                            }
                            while (true) {
                                int i32 = this.f26149r;
                                if (i32 >= i30) {
                                    break;
                                }
                                int mo293a = interfaceC1724I.mo293a(interfaceC1744p, i30 - i32, false);
                                this.f26148q += mo293a;
                                this.f26149r += mo293a;
                                this.f26150s -= mo293a;
                            }
                        } else {
                            C5642y c5642y7 = this.f26135d;
                            byte[] bArr = c5642y7.f22535a;
                            bArr[0] = 0;
                            bArr[c6] = 0;
                            bArr[2] = 0;
                            int i33 = 4 - i31;
                            i30 += i33;
                            while (this.f26149r < i30) {
                                int i34 = this.f26150s;
                                if (i34 == 0) {
                                    if (this.f26151t) {
                                        i9 = i31;
                                    } else {
                                        i9 = i31;
                                        if (AbstractC5735p.m9536d(c4711s) + i31 <= iArr[i29] - this.f26148q) {
                                            i11 = AbstractC5735p.m9536d(c4711s);
                                            i10 = i9 + i11;
                                            interfaceC1744p.readFully(bArr, i33, i10);
                                            this.f26148q += i10;
                                            c5642y7.m9408N(0);
                                            m9420n = c5642y7.m9420n();
                                            if (m9420n >= 0) {
                                                throw C4670V.m7743a(null, "Invalid NAL length");
                                            }
                                            this.f26150s = m9420n - i11;
                                            C5642y c5642y8 = this.f26134c;
                                            c5642y8.m9408N(0);
                                            interfaceC1724I.mo296d(4, c5642y8);
                                            this.f26149r += 4;
                                            if (i11 > 0) {
                                                interfaceC1724I.mo296d(i11, c5642y7);
                                                this.f26149r += i11;
                                                if (AbstractC5735p.m9535c(bArr, i11, c4711s)) {
                                                    this.f26151t = true;
                                                }
                                            }
                                        }
                                    }
                                    i10 = i9;
                                    i11 = 0;
                                    interfaceC1744p.readFully(bArr, i33, i10);
                                    this.f26148q += i10;
                                    c5642y7.m9408N(0);
                                    m9420n = c5642y7.m9420n();
                                    if (m9420n >= 0) {
                                    }
                                } else {
                                    i9 = i31;
                                    int mo293a2 = interfaceC1724I.mo293a(interfaceC1744p, i34, false);
                                    this.f26148q += mo293a2;
                                    this.f26149r += mo293a2;
                                    this.f26150s -= mo293a2;
                                }
                                i31 = i9;
                            }
                        }
                        int i35 = i30;
                        long j24 = c6490t2.f26210f[i29];
                        int i36 = c6490t2.f26211g[i29];
                        if (!this.f26151t) {
                            i36 |= 67108864;
                        }
                        int i37 = i36;
                        if (c1725j != null) {
                            c1725j.m3766b(interfaceC1724I, j24, i37, i35, 0, null);
                            if (i29 + 1 == c6490t2.f26206b) {
                                c1725j.m3765a(interfaceC1724I, null);
                            }
                        } else {
                            interfaceC1724I.mo294b(j24, i37, i35, 0, null);
                        }
                        c6481k2.f26125e++;
                        this.f26147p = -1;
                        this.f26148q = 0;
                        this.f26149r = 0;
                        this.f26150s = 0;
                        this.f26151t = false;
                        return 0;
                    }
                    long j25 = this.f26144m - this.f26145n;
                    long mo1741O5 = interfaceC1744p.mo1741O() + j25;
                    C5642y c5642y9 = this.f26146o;
                    if (c5642y9 != null) {
                        interfaceC1744p.readFully(c5642y9.f22535a, this.f26145n, (int) j25);
                        if (this.f26143l == 1718909296) {
                            this.f26152u = true;
                            c5642y9.m9408N(8);
                            int m9420n2 = c5642y9.m9420n();
                            int i38 = m9420n2 != 1751476579 ? m9420n2 != 1903435808 ? 0 : 1 : 2;
                            if (i38 == 0) {
                                c5642y9.m9409O(4);
                                while (true) {
                                    if (c5642y9.m9410a() <= 0) {
                                        i38 = 0;
                                        break;
                                    }
                                    int m9420n3 = c5642y9.m9420n();
                                    i38 = m9420n3 != 1751476579 ? m9420n3 != 1903435808 ? 0 : 1 : 2;
                                    if (i38 != 0) {
                                        break;
                                    }
                                }
                            }
                            this.f26130E = i38;
                        } else if (!arrayDeque.isEmpty()) {
                            ((C5722c) arrayDeque.peek()).f22678p.add(new C5723d(this.f26143l, c5642y9));
                        }
                    } else {
                        if (!this.f26152u && this.f26143l == 1835295092) {
                            this.f26130E = 1;
                        }
                        if (j25 < 262144) {
                            interfaceC1744p.mo1766y((int) j25);
                        } else {
                            c1747s.f6238a = interfaceC1744p.mo1741O() + j25;
                            z9 = true;
                            m11236n(mo1741O5);
                            if (this.f26153v) {
                                this.f26155x = true;
                                c1747s.f6238a = this.f26154w;
                                this.f26153v = false;
                                z9 = true;
                            }
                        }
                    }
                    z9 = false;
                    m11236n(mo1741O5);
                    if (this.f26153v) {
                    }
                }
            } while (!((z9 || this.f26142k == 2) ? false : true));
            return 1;
        } while (z8);
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0002 A[SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11236n(long j8) {
        C4667S c4667s;
        ArrayDeque arrayDeque;
        C4667S c4667s2;
        C4667S c4667s3;
        boolean z8;
        int i8;
        int i9;
        String str;
        ArrayList arrayList;
        int i10;
        int i11;
        C5720a m11243b;
        while (true) {
            ArrayDeque arrayDeque2 = this.f26138g;
            if (arrayDeque2.isEmpty() || ((C5722c) arrayDeque2.peek()).f22677o != j8) {
                break;
            }
            C5722c c5722c = (C5722c) arrayDeque2.pop();
            if (c5722c.f22682n == 1836019574) {
                C5722c m9528f = c5722c.m9528f(1835365473);
                ArrayList arrayList2 = new ArrayList();
                int i12 = this.f26133b;
                if (m9528f != null) {
                    c4667s = AbstractC6474d.m11220f(m9528f);
                    if (this.f26155x) {
                        AbstractC3489c.m6427G(c4667s);
                        C5720a m11243b2 = AbstractC6486p.m11243b(c4667s, "auxiliary.tracks.interleaved");
                        if (m11243b2 != null && m11243b2.f22673b[0] == 0) {
                            this.f26156y = this.f26154w + 16;
                        }
                        C5720a m11243b3 = AbstractC6486p.m11243b(c4667s, "auxiliary.tracks.map");
                        AbstractC3489c.m6427G(m11243b3);
                        ArrayList m9527d = m11243b3.m9527d();
                        ArrayList arrayList3 = new ArrayList(m9527d.size());
                        for (int i13 = 0; i13 < m9527d.size(); i13++) {
                            int intValue = ((Integer) m9527d.get(i13)).intValue();
                            arrayList3.add(Integer.valueOf(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1));
                        }
                        arrayList2 = arrayList3;
                    } else if (c4667s != null && (i12 & 64) != 0 && (m11243b = AbstractC6486p.m11243b(c4667s, "auxiliary.tracks.offset")) != null) {
                        long m9401G = new C5642y(m11243b.f22673b).m9401G();
                        if (m9401G > 0) {
                            this.f26154w = m9401G;
                            this.f26153v = true;
                            arrayDeque = arrayDeque2;
                            arrayDeque.clear();
                            if (this.f26153v) {
                                this.f26142k = 2;
                            }
                        }
                    }
                } else {
                    c4667s = null;
                }
                ArrayList arrayList4 = new ArrayList();
                boolean z9 = this.f26130E == 1;
                ArrayList arrayList5 = arrayList2;
                C1751w c1751w = new C1751w();
                C5723d m9529g = c5722c.m9529g(1969517665);
                if (m9529g != null) {
                    C4667S m11225k = AbstractC6474d.m11225k(m9529g);
                    c1751w.m3835b(m11225k);
                    c4667s2 = m11225k;
                } else {
                    c4667s2 = null;
                }
                C5723d m9529g2 = c5722c.m9529g(1836476516);
                m9529g2.getClass();
                C4667S c4667s4 = new C4667S(AbstractC6474d.m11221g(m9529g2.f22680o));
                if ((i12 & 1) != 0) {
                    c4667s3 = c4667s4;
                    z8 = true;
                } else {
                    c4667s3 = c4667s4;
                    z8 = false;
                }
                int i14 = i12;
                ArrayList arrayList6 = arrayList4;
                C4667S c4667s5 = c4667s3;
                ArrayList m11224j = AbstractC6474d.m11224j(c5722c, c1751w, -9223372036854775807L, null, z8, z9, new C0061c(25));
                if (this.f26155x) {
                    boolean z10 = arrayList5.size() == m11224j.size();
                    Locale locale = Locale.US;
                    AbstractC3489c.m6425E(AbstractC0203L.m510k(arrayList5.size(), m11224j.size(), "The number of auxiliary track types from metadata (", ") is not same as the number of auxiliary tracks (", ")"), z10);
                }
                String m11244c = AbstractC6486p.m11244c(m11224j);
                arrayDeque = arrayDeque2;
                long j9 = -9223372036854775807L;
                int i15 = -1;
                int i16 = 0;
                int i17 = 0;
                while (i16 < m11224j.size()) {
                    C6490t c6490t = (C6490t) m11224j.get(i16);
                    if (c6490t.f26206b == 0) {
                        i9 = i14;
                        i8 = i17;
                        arrayList = arrayList6;
                        str = m11244c;
                    } else {
                        InterfaceC1745q interfaceC1745q = this.f26157z;
                        i8 = i17 + 1;
                        C6487q c6487q = c6490t.f26205a;
                        i9 = i14;
                        InterfaceC1724I mo233B = interfaceC1745q.mo233B(i17, c6487q.f26172b);
                        C6481k c6481k = new C6481k(c6487q, c6490t, mo233B);
                        str = m11244c;
                        long j10 = c6487q.f26175e;
                        if (j10 == -9223372036854775807L) {
                            j10 = c6490t.f26212h;
                        }
                        mo233B.getClass();
                        long max = Math.max(j9, j10);
                        C4711s c4711s = c6487q.f26177g;
                        boolean equals = "audio/true-hd".equals(c4711s.f18564n);
                        int i18 = c6490t.f26209e;
                        int i19 = equals ? i18 * 16 : i18 + 30;
                        C4709r m7810a = c4711s.m7810a();
                        m7810a.f18481n = i19;
                        int i20 = c6487q.f26172b;
                        if (i20 == 2) {
                            int i21 = i9 & 8;
                            int i22 = c4711s.f18556f;
                            if (i21 != 0) {
                                i22 |= i15 == -1 ? 1 : 2;
                            }
                            if (this.f26155x) {
                                i22 |= 32768;
                                m7810a.f18474g = ((Integer) arrayList5.get(i16)).intValue();
                            }
                            m7810a.f18473f = i22;
                        }
                        if (i20 == 1 && (i10 = c1751w.f6256a) != -1 && (i11 = c1751w.f6257b) != -1) {
                            m7810a.f18461H = i10;
                            m7810a.f18462I = i11;
                        }
                        ArrayList arrayList7 = this.f26140i;
                        AbstractC6486p.m11254m(i20, c4667s, m7810a, c4711s.f18562l, arrayList7.isEmpty() ? null : new C4667S(arrayList7), c4667s2, c4667s5);
                        m7810a.f18479l = AbstractC4668T.m7742q(str);
                        AbstractC7166j.m12523q(m7810a, mo233B);
                        if (i20 == 2 && i15 == -1) {
                            i15 = arrayList6.size();
                        }
                        arrayList = arrayList6;
                        arrayList.add(c6481k);
                        j9 = max;
                    }
                    i16++;
                    arrayList6 = arrayList;
                    m11244c = str;
                    i17 = i8;
                    i14 = i9;
                }
                this.f26128C = i15;
                this.f26129D = j9;
                C6481k[] c6481kArr = (C6481k[]) arrayList6.toArray(new C6481k[0]);
                this.f26126A = c6481kArr;
                long[][] jArr = new long[c6481kArr.length][];
                int[] iArr = new int[c6481kArr.length];
                long[] jArr2 = new long[c6481kArr.length];
                boolean[] zArr = new boolean[c6481kArr.length];
                for (int i23 = 0; i23 < c6481kArr.length; i23++) {
                    jArr[i23] = new long[c6481kArr[i23].f26122b.f26206b];
                    jArr2[i23] = c6481kArr[i23].f26122b.f26210f[0];
                }
                int i24 = 0;
                long j11 = 0;
                while (i24 < c6481kArr.length) {
                    long j12 = Long.MAX_VALUE;
                    int i25 = -1;
                    for (int i26 = 0; i26 < c6481kArr.length; i26++) {
                        if (!zArr[i26]) {
                            long j13 = jArr2[i26];
                            if (j13 <= j12) {
                                i25 = i26;
                                j12 = j13;
                            }
                        }
                    }
                    int i27 = iArr[i25];
                    long[] jArr3 = jArr[i25];
                    jArr3[i27] = j11;
                    C6490t c6490t2 = c6481kArr[i25].f26122b;
                    j11 += c6490t2.f26208d[i27];
                    int i28 = i27 + 1;
                    iArr[i25] = i28;
                    if (i28 < jArr3.length) {
                        jArr2[i25] = c6490t2.f26210f[i28];
                    } else {
                        zArr[i25] = true;
                        i24++;
                    }
                }
                this.f26127B = jArr;
                this.f26157z.mo243i();
                this.f26157z.mo239K(this);
                arrayDeque.clear();
                if (this.f26153v) {
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((C5722c) arrayDeque2.peek()).f22679q.add(c5722c);
            }
        }
        if (this.f26142k != 2) {
            this.f26142k = 0;
            this.f26145n = 0;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
