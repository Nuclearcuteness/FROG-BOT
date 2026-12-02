package p237b3;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.EOFException;
import java.math.RoundingMode;
import java.util.List;
import p072I2.AbstractC1730b;
import p072I2.C1716A;
import p072I2.C1740l;
import p072I2.C1742n;
import p072I2.C1747s;
import p072I2.C1751w;
import p072I2.C1753y;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4709r;
import p172U1.InterfaceC4666Q;
import p188W.AbstractC5147m;
import p191W2.C5233l;
import p191W2.C5235n;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p241b7.AbstractC6437i;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: b3.d */
/* loaded from: classes3.dex */
public final class C6341d implements InterfaceC1743o {

    /* renamed from: a */
    public final long f25609a;

    /* renamed from: b */
    public final C5642y f25610b;

    /* renamed from: c */
    public final C1716A f25611c;

    /* renamed from: d */
    public final C1751w f25612d;

    /* renamed from: e */
    public final C1753y f25613e;

    /* renamed from: f */
    public final C1742n f25614f;

    /* renamed from: g */
    public InterfaceC1745q f25615g;

    /* renamed from: h */
    public InterfaceC1724I f25616h;

    /* renamed from: i */
    public InterfaceC1724I f25617i;

    /* renamed from: j */
    public int f25618j;

    /* renamed from: k */
    public C4667S f25619k;

    /* renamed from: l */
    public long f25620l;

    /* renamed from: m */
    public long f25621m;

    /* renamed from: n */
    public long f25622n;

    /* renamed from: o */
    public long f25623o;

    /* renamed from: p */
    public int f25624p;

    /* renamed from: q */
    public InterfaceC6343f f25625q;

    /* renamed from: r */
    public boolean f25626r;

    /* renamed from: s */
    public boolean f25627s;

    /* renamed from: t */
    public long f25628t;

    public C6341d() {
        this(-9223372036854775807L);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        this.f25618j = 0;
        this.f25620l = -9223372036854775807L;
        this.f25621m = 0L;
        this.f25624p = 0;
        this.f25628t = j9;
        InterfaceC6343f interfaceC6343f = this.f25625q;
        if (interfaceC6343f instanceof AbstractC6339b) {
            ((AbstractC6339b) interfaceC6343f).getClass();
            throw null;
        }
    }

    /* renamed from: c */
    public final void m10941c() {
        InterfaceC6343f interfaceC6343f = this.f25625q;
        if ((interfaceC6343f instanceof C6338a) && ((C6338a) interfaceC6343f).mo3763g()) {
            long j8 = this.f25623o;
            if (j8 == -1 || j8 == this.f25625q.mo10938e()) {
                return;
            }
            C6338a c6338a = (C6338a) this.f25625q;
            long j9 = this.f25623o;
            int i8 = c6338a.f25603j;
            this.f25625q = new C6338a(j9, c6338a.f25601h, c6338a.f25602i, i8, c6338a.f25604k);
            InterfaceC1745q interfaceC1745q = this.f25615g;
            interfaceC1745q.getClass();
            interfaceC1745q.mo239K(this.f25625q);
            this.f25616h.getClass();
            this.f25625q.mo163l();
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.mo1737H() > (r2 - 4)) goto L12;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10942e(C1740l c1740l) {
        InterfaceC6343f interfaceC6343f = this.f25625q;
        if (interfaceC6343f != null) {
            long mo10938e = interfaceC6343f.mo10938e();
            if (mo10938e != -1) {
            }
        }
        try {
            return !c1740l.mo1735F(this.f25610b.f22535a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    /* renamed from: g */
    public final boolean m10943g(C1740l c1740l, boolean z8) {
        int i8;
        int i9;
        int m3800j;
        int i10 = z8 ? 32768 : 131072;
        c1740l.f6226r = 0;
        if (c1740l.f6224p == 0) {
            C4667S m3837a = this.f25613e.m3837a(c1740l, null);
            this.f25619k = m3837a;
            if (m3837a != null) {
                this.f25612d.m3835b(m3837a);
            }
            i9 = (int) c1740l.mo1737H();
            if (!z8) {
                c1740l.m3824f(i9, false);
            }
            i8 = 0;
        } else {
            i8 = 0;
            i9 = 0;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!m10942e(c1740l)) {
                C5642y c5642y = this.f25610b;
                c5642y.m9408N(0);
                int m9420n = c5642y.m9420n();
                if ((i8 == 0 || ((-128000) & m9420n) == (i8 & (-128000))) && (m3800j = AbstractC1730b.m3800j(m9420n)) != -1) {
                    i11++;
                    if (i11 != 1) {
                        if (i11 == 4) {
                            break;
                        }
                    } else {
                        this.f25611c.m3762a(m9420n);
                        i8 = m9420n;
                    }
                    c1740l.m3819a(m3800j - 4, false);
                } else {
                    int i13 = i12 + 1;
                    if (i12 == i10) {
                        if (z8) {
                            return false;
                        }
                        m10941c();
                        throw new EOFException();
                    }
                    if (z8) {
                        c1740l.f6226r = 0;
                        c1740l.m3819a(i9 + i13, false);
                    } else {
                        c1740l.m3824f(1, false);
                    }
                    i12 = i13;
                    i8 = 0;
                    i11 = 0;
                }
            } else if (i11 <= 0) {
                m10941c();
                throw new EOFException();
            }
        }
        if (z8) {
            c1740l.m3824f(i9 + i12, false);
        } else {
            c1740l.f6226r = 0;
        }
        this.f25618j = i8;
        return true;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        return m10943g((C1740l) interfaceC1744p, true);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f25615g = interfaceC1745q;
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(0, 1);
        this.f25616h = mo233B;
        this.f25617i = mo233B;
        this.f25615g.mo243i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007a, code lost:
    
        if (r3 != 1231971951) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0383  */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        Throwable th;
        int i8;
        int i9;
        long j8;
        long j9;
        int i10;
        int mo293a;
        int i11;
        int i12;
        C1751w c1751w;
        int m9420n;
        long[] jArr;
        int i13;
        int i14;
        int i15;
        long j10;
        int i16;
        C1751w c1751w2;
        long j11;
        InterfaceC6343f c6338a;
        C4667S c4667s;
        C6340c c6340c;
        InterfaceC6343f c6338a2;
        long j12;
        C1740l c1740l;
        int m9396B;
        AbstractC3489c.m6427G(this.f25616h);
        String str = AbstractC5617G.f22445a;
        int i17 = this.f25618j;
        C1716A c1716a = this.f25611c;
        if (i17 == 0) {
            try {
                m10943g((C1740l) interfaceC1744p, false);
            } catch (EOFException unused) {
                th = null;
                i8 = -1;
                i9 = -1;
                j8 = 1000000;
            }
        }
        InterfaceC6343f interfaceC6343f = this.f25625q;
        C5642y c5642y = this.f25610b;
        if (interfaceC6343f == null) {
            th = null;
            C5642y c5642y2 = new C5642y(c1716a.f6106b);
            j8 = 1000000;
            j9 = 0;
            ((C1740l) interfaceC1744p).mo1735F(c5642y2.f22535a, 0, c1716a.f6106b, false);
            if ((c1716a.f6105a & 1) != 0) {
                if (c1716a.f6108d != 1) {
                    i11 = 36;
                    if (c5642y2.f22537c >= i11 + 4) {
                        c5642y2.m9408N(i11);
                        i12 = c5642y2.m9420n();
                        if (i12 != 1483304551) {
                        }
                        c1751w = this.f25612d;
                        if (i12 != 1231971951) {
                            if (i12 == 1447187017) {
                                C1740l c1740l2 = (C1740l) interfaceC1744p;
                                long j13 = c1740l2.f6224p;
                                c5642y2.m9409O(6);
                                long j14 = j13 + c1716a.f6106b;
                                long m9420n2 = j14 + c5642y2.m9420n();
                                int m9420n3 = c5642y2.m9420n();
                                if (m9420n3 <= 0) {
                                    c6338a = null;
                                    c1740l = c1740l2;
                                } else {
                                    long m9289d0 = AbstractC5617G.m9289d0(c1716a.f6107c, (m9420n3 * c1716a.f6110f) - 1);
                                    int m9402H = c5642y2.m9402H();
                                    int m9402H2 = c5642y2.m9402H();
                                    int m9402H3 = c5642y2.m9402H();
                                    c5642y2.m9409O(2);
                                    long j15 = j13 + c1716a.f6106b;
                                    long[] jArr2 = new long[m9402H];
                                    long[] jArr3 = new long[m9402H];
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 < m9402H) {
                                            long[] jArr4 = jArr2;
                                            long[] jArr5 = jArr3;
                                            jArr4[i18] = (i18 * m9289d0) / m9402H;
                                            jArr5[i18] = j15;
                                            if (m9402H3 == 1) {
                                                m9396B = c5642y2.m9396B();
                                            } else if (m9402H3 == 2) {
                                                m9396B = c5642y2.m9402H();
                                            } else if (m9402H3 == 3) {
                                                m9396B = c5642y2.m9399E();
                                            } else {
                                                if (m9402H3 != 4) {
                                                    c6338a = null;
                                                    c1740l = c1740l2;
                                                    break;
                                                }
                                                m9396B = c5642y2.m9400F();
                                            }
                                            j15 += m9396B * m9402H2;
                                            i18++;
                                            m9402H3 = m9402H3;
                                            jArr2 = jArr4;
                                            jArr3 = jArr5;
                                        } else {
                                            long[] jArr6 = jArr2;
                                            long[] jArr7 = jArr3;
                                            c1740l = c1740l2;
                                            long j16 = c1740l.f6223o;
                                            if (j16 != -1 && j16 != m9420n2) {
                                                StringBuilder m8449t = AbstractC5147m.m8449t(j16, "VBRI data size mismatch: ", ", ");
                                                m8449t.append(m9420n2);
                                                AbstractC5622e.m9364k("VbriSeeker", m8449t.toString());
                                            }
                                            if (m9420n2 != j15) {
                                                StringBuilder m8449t2 = AbstractC5147m.m8449t(m9420n2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                                m8449t2.append(j15);
                                                m8449t2.append("\nSeeking will be inaccurate.");
                                                AbstractC5622e.m9364k("VbriSeeker", m8449t2.toString());
                                                m9420n2 = Math.max(m9420n2, j15);
                                            }
                                            c6338a = new C6344g(jArr6, jArr7, m9289d0, j14, m9420n2, c1716a.f6109e);
                                        }
                                    }
                                }
                                c1740l.m3824f(c1716a.f6106b, false);
                                c1751w2 = c1751w;
                            } else if (i12 != 1483304551) {
                                ((C1740l) interfaceC1744p).f6226r = 0;
                                c6338a = null;
                                c1751w2 = c1751w;
                            }
                            c4667s = this.f25619k;
                            C1740l c1740l3 = (C1740l) interfaceC1744p;
                            long j17 = c1740l3.f6224p;
                            if (c4667s != null) {
                                for (InterfaceC4666Q interfaceC4666Q : c4667s.f18235a) {
                                    if (interfaceC4666Q instanceof C5233l) {
                                        C5233l c5233l = (C5233l) interfaceC4666Q;
                                        if (c4667s != null) {
                                            for (InterfaceC4666Q interfaceC4666Q2 : c4667s.f18235a) {
                                                if (interfaceC4666Q2 instanceof C5235n) {
                                                    C5235n c5235n = (C5235n) interfaceC4666Q2;
                                                    if (c5235n.f21070a.equals("TLEN")) {
                                                        j12 = AbstractC5617G.m9277V(Long.parseLong((String) c5235n.f21083c.get(0)));
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        j12 = -9223372036854775807L;
                                        int length = c5233l.f21078e.length;
                                        int i19 = length + 1;
                                        long[] jArr8 = new long[i19];
                                        long[] jArr9 = new long[i19];
                                        jArr8[0] = j17;
                                        jArr9[0] = 0;
                                        long j18 = 0;
                                        int i20 = 1;
                                        while (i20 <= length) {
                                            int i21 = i20 - 1;
                                            long j19 = j17 + c5233l.f21076c + c5233l.f21078e[i21];
                                            j18 += c5233l.f21077d + c5233l.f21079f[i21];
                                            jArr8[i20] = j19;
                                            jArr9[i20] = j18;
                                            i20++;
                                            length = length;
                                            j17 = j19;
                                        }
                                        c6340c = new C6340c(j12, jArr8, jArr9);
                                        if (this.f25626r) {
                                            if (c6340c != null) {
                                                c6338a = c6340c;
                                            } else if (c6338a == null) {
                                                c6338a = null;
                                            }
                                            if (c6338a != null) {
                                                c6338a.mo3763g();
                                            }
                                            if (c6338a != null) {
                                                c6338a.mo3763g();
                                                c6338a2 = c6338a;
                                            } else {
                                                c1740l3.mo1735F(c5642y.f22535a, 0, 4, false);
                                                c5642y.m9408N(0);
                                                c1716a.m3762a(c5642y.m9420n());
                                                c6338a2 = new C6338a(c1740l3.f6223o, c1740l3.f6224p, c1716a.f6109e, c1716a.f6106b, false);
                                            }
                                            InterfaceC1724I interfaceC1724I = this.f25616h;
                                            c6338a2.mo163l();
                                            interfaceC1724I.getClass();
                                        } else {
                                            c6338a2 = new C6342e(-9223372036854775807L);
                                        }
                                        this.f25625q = c6338a2;
                                        this.f25615g.mo239K(c6338a2);
                                        C4709r c4709r = new C4709r();
                                        c4709r.f18479l = AbstractC4668T.m7742q("audio/mpeg");
                                        c4709r.f18480m = AbstractC4668T.m7742q((String) c1716a.f6111g);
                                        c4709r.f18481n = 4096;
                                        c4709r.f18458E = c1716a.f6108d;
                                        c4709r.f18459F = c1716a.f6107c;
                                        C1751w c1751w3 = c1751w2;
                                        c4709r.f18461H = c1751w3.f6256a;
                                        c4709r.f18462I = c1751w3.f6257b;
                                        c4709r.f18478k = this.f25619k;
                                        if (this.f25625q.mo10939k() != -2147483647) {
                                            c4709r.f18475h = this.f25625q.mo10939k();
                                        }
                                        AbstractC7166j.m12523q(c4709r, this.f25617i);
                                        this.f25622n = c1740l3.f6224p;
                                    }
                                }
                            }
                            c6340c = null;
                            if (this.f25626r) {
                            }
                            this.f25625q = c6338a2;
                            this.f25615g.mo239K(c6338a2);
                            C4709r c4709r2 = new C4709r();
                            c4709r2.f18479l = AbstractC4668T.m7742q("audio/mpeg");
                            c4709r2.f18480m = AbstractC4668T.m7742q((String) c1716a.f6111g);
                            c4709r2.f18481n = 4096;
                            c4709r2.f18458E = c1716a.f6108d;
                            c4709r2.f18459F = c1716a.f6107c;
                            C1751w c1751w32 = c1751w2;
                            c4709r2.f18461H = c1751w32.f6256a;
                            c4709r2.f18462I = c1751w32.f6257b;
                            c4709r2.f18478k = this.f25619k;
                            if (this.f25625q.mo10939k() != -2147483647) {
                            }
                            AbstractC7166j.m12523q(c4709r2, this.f25617i);
                            this.f25622n = c1740l3.f6224p;
                        }
                        m9420n = c5642y2.m9420n();
                        int m9400F = (m9420n & 1) == 0 ? c5642y2.m9400F() : -1;
                        long m9398D = (m9420n & 2) == 0 ? c5642y2.m9398D() : -1L;
                        if ((m9420n & 4) != 4) {
                            long[] jArr10 = new long[100];
                            for (int i22 = 0; i22 < 100; i22++) {
                                jArr10[i22] = c5642y2.m9396B();
                            }
                            jArr = jArr10;
                        } else {
                            jArr = null;
                        }
                        if ((m9420n & 8) != 0) {
                            c5642y2.m9409O(4);
                        }
                        if (c5642y2.m9410a() < 24) {
                            c5642y2.m9409O(21);
                            int m9399E = c5642y2.m9399E();
                            i14 = (16773120 & m9399E) >> 12;
                            i13 = m9399E & 4095;
                        } else {
                            i13 = -1;
                            i14 = -1;
                        }
                        long j20 = m9400F;
                        int i23 = c1716a.f6106b;
                        int i24 = c1716a.f6107c;
                        i15 = c1716a.f6109e;
                        int i25 = c1716a.f6110f;
                        if ((c1751w.f6256a != -1 || c1751w.f6257b == -1) && i14 != -1 && i13 != -1) {
                            c1751w.f6256a = i14;
                            c1751w.f6257b = i13;
                        }
                        C1740l c1740l4 = (C1740l) interfaceC1744p;
                        long j21 = c1740l4.f6224p;
                        j10 = c1740l4.f6223o;
                        if (j10 != -1 || m9398D == -1) {
                            i16 = i15;
                            c1751w2 = c1751w;
                        } else {
                            c1751w2 = c1751w;
                            long j22 = j21 + m9398D;
                            if (j10 != j22) {
                                i16 = i15;
                                StringBuilder m8449t3 = AbstractC5147m.m8449t(j10, "Data size mismatch between stream (", ") and Xing frame (");
                                m8449t3.append(j22);
                                m8449t3.append("), using Xing value.");
                                AbstractC5622e.m9360g("Mp3Extractor", m8449t3.toString());
                            } else {
                                i16 = i15;
                            }
                        }
                        c1740l4.m3824f(c1716a.f6106b, false);
                        if (i12 != 1483304551) {
                            long m9289d02 = (j20 == -1 || j20 == 0) ? -9223372036854775807L : AbstractC5617G.m9289d0(i24, (j20 * i25) - 1);
                            if (m9289d02 != -9223372036854775807L) {
                                c6338a = new C6345h(j21, i23, m9289d02, i16, m9398D, jArr);
                                c4667s = this.f25619k;
                                C1740l c1740l32 = (C1740l) interfaceC1744p;
                                long j172 = c1740l32.f6224p;
                                if (c4667s != null) {
                                }
                                c6340c = null;
                                if (this.f25626r) {
                                }
                                this.f25625q = c6338a2;
                                this.f25615g.mo239K(c6338a2);
                                C4709r c4709r22 = new C4709r();
                                c4709r22.f18479l = AbstractC4668T.m7742q("audio/mpeg");
                                c4709r22.f18480m = AbstractC4668T.m7742q((String) c1716a.f6111g);
                                c4709r22.f18481n = 4096;
                                c4709r22.f18458E = c1716a.f6108d;
                                c4709r22.f18459F = c1716a.f6107c;
                                C1751w c1751w322 = c1751w2;
                                c4709r22.f18461H = c1751w322.f6256a;
                                c4709r22.f18462I = c1751w322.f6257b;
                                c4709r22.f18478k = this.f25619k;
                                if (this.f25625q.mo10939k() != -2147483647) {
                                }
                                AbstractC7166j.m12523q(c4709r22, this.f25617i);
                                this.f25622n = c1740l32.f6224p;
                            }
                            c6338a = null;
                            c4667s = this.f25619k;
                            C1740l c1740l322 = (C1740l) interfaceC1744p;
                            long j1722 = c1740l322.f6224p;
                            if (c4667s != null) {
                            }
                            c6340c = null;
                            if (this.f25626r) {
                            }
                            this.f25625q = c6338a2;
                            this.f25615g.mo239K(c6338a2);
                            C4709r c4709r222 = new C4709r();
                            c4709r222.f18479l = AbstractC4668T.m7742q("audio/mpeg");
                            c4709r222.f18480m = AbstractC4668T.m7742q((String) c1716a.f6111g);
                            c4709r222.f18481n = 4096;
                            c4709r222.f18458E = c1716a.f6108d;
                            c4709r222.f18459F = c1716a.f6107c;
                            C1751w c1751w3222 = c1751w2;
                            c4709r222.f18461H = c1751w3222.f6256a;
                            c4709r222.f18462I = c1751w3222.f6257b;
                            c4709r222.f18478k = this.f25619k;
                            if (this.f25625q.mo10939k() != -2147483647) {
                            }
                            AbstractC7166j.m12523q(c4709r222, this.f25617i);
                            this.f25622n = c1740l322.f6224p;
                        } else {
                            long m9289d03 = (j20 == -1 || j20 == 0) ? -9223372036854775807L : AbstractC5617G.m9289d0(i24, (i25 * j20) - 1);
                            if (m9289d03 != -9223372036854775807L) {
                                if (m9398D != -1) {
                                    j10 = j21 + m9398D;
                                    j11 = m9398D - i23;
                                } else if (j10 != -1) {
                                    j11 = (j10 - j21) - i23;
                                }
                                long j23 = j10;
                                long j24 = j11;
                                RoundingMode roundingMode = RoundingMode.HALF_UP;
                                c6338a = new C6338a(j23, j21 + i23, AbstractC6437i.m11050z(AbstractC5617G.m9293f0(j24, 8000000L, m9289d03, roundingMode)), AbstractC6437i.m11050z(AbstractC6581D.m11791p(j24, j20, roundingMode)), false);
                                c4667s = this.f25619k;
                                C1740l c1740l3222 = (C1740l) interfaceC1744p;
                                long j17222 = c1740l3222.f6224p;
                                if (c4667s != null) {
                                }
                                c6340c = null;
                                if (this.f25626r) {
                                }
                                this.f25625q = c6338a2;
                                this.f25615g.mo239K(c6338a2);
                                C4709r c4709r2222 = new C4709r();
                                c4709r2222.f18479l = AbstractC4668T.m7742q("audio/mpeg");
                                c4709r2222.f18480m = AbstractC4668T.m7742q((String) c1716a.f6111g);
                                c4709r2222.f18481n = 4096;
                                c4709r2222.f18458E = c1716a.f6108d;
                                c4709r2222.f18459F = c1716a.f6107c;
                                C1751w c1751w32222 = c1751w2;
                                c4709r2222.f18461H = c1751w32222.f6256a;
                                c4709r2222.f18462I = c1751w32222.f6257b;
                                c4709r2222.f18478k = this.f25619k;
                                if (this.f25625q.mo10939k() != -2147483647) {
                                }
                                AbstractC7166j.m12523q(c4709r2222, this.f25617i);
                                this.f25622n = c1740l3222.f6224p;
                            }
                            c6338a = null;
                            c4667s = this.f25619k;
                            C1740l c1740l32222 = (C1740l) interfaceC1744p;
                            long j172222 = c1740l32222.f6224p;
                            if (c4667s != null) {
                            }
                            c6340c = null;
                            if (this.f25626r) {
                            }
                            this.f25625q = c6338a2;
                            this.f25615g.mo239K(c6338a2);
                            C4709r c4709r22222 = new C4709r();
                            c4709r22222.f18479l = AbstractC4668T.m7742q("audio/mpeg");
                            c4709r22222.f18480m = AbstractC4668T.m7742q((String) c1716a.f6111g);
                            c4709r22222.f18481n = 4096;
                            c4709r22222.f18458E = c1716a.f6108d;
                            c4709r22222.f18459F = c1716a.f6107c;
                            C1751w c1751w322222 = c1751w2;
                            c4709r22222.f18461H = c1751w322222.f6256a;
                            c4709r22222.f18462I = c1751w322222.f6257b;
                            c4709r22222.f18478k = this.f25619k;
                            if (this.f25625q.mo10939k() != -2147483647) {
                            }
                            AbstractC7166j.m12523q(c4709r22222, this.f25617i);
                            this.f25622n = c1740l32222.f6224p;
                        }
                    }
                    if (c5642y2.f22537c >= 40) {
                        c5642y2.m9408N(36);
                        if (c5642y2.m9420n() == 1447187017) {
                            i12 = 1447187017;
                            c1751w = this.f25612d;
                            if (i12 != 1231971951) {
                            }
                            m9420n = c5642y2.m9420n();
                            if ((m9420n & 1) == 0) {
                            }
                            if ((m9420n & 2) == 0) {
                            }
                            if ((m9420n & 4) != 4) {
                            }
                            if ((m9420n & 8) != 0) {
                            }
                            if (c5642y2.m9410a() < 24) {
                            }
                            long j202 = m9400F;
                            int i232 = c1716a.f6106b;
                            int i242 = c1716a.f6107c;
                            i15 = c1716a.f6109e;
                            int i252 = c1716a.f6110f;
                            if (c1751w.f6256a != -1) {
                            }
                            c1751w.f6256a = i14;
                            c1751w.f6257b = i13;
                            C1740l c1740l42 = (C1740l) interfaceC1744p;
                            long j212 = c1740l42.f6224p;
                            j10 = c1740l42.f6223o;
                            if (j10 != -1) {
                            }
                            i16 = i15;
                            c1751w2 = c1751w;
                            c1740l42.m3824f(c1716a.f6106b, false);
                            if (i12 != 1483304551) {
                            }
                        }
                    }
                    i12 = 0;
                    c1751w = this.f25612d;
                    if (i12 != 1231971951) {
                    }
                    m9420n = c5642y2.m9420n();
                    if ((m9420n & 1) == 0) {
                    }
                    if ((m9420n & 2) == 0) {
                    }
                    if ((m9420n & 4) != 4) {
                    }
                    if ((m9420n & 8) != 0) {
                    }
                    if (c5642y2.m9410a() < 24) {
                    }
                    long j2022 = m9400F;
                    int i2322 = c1716a.f6106b;
                    int i2422 = c1716a.f6107c;
                    i15 = c1716a.f6109e;
                    int i2522 = c1716a.f6110f;
                    if (c1751w.f6256a != -1) {
                    }
                    c1751w.f6256a = i14;
                    c1751w.f6257b = i13;
                    C1740l c1740l422 = (C1740l) interfaceC1744p;
                    long j2122 = c1740l422.f6224p;
                    j10 = c1740l422.f6223o;
                    if (j10 != -1) {
                    }
                    i16 = i15;
                    c1751w2 = c1751w;
                    c1740l422.m3824f(c1716a.f6106b, false);
                    if (i12 != 1483304551) {
                    }
                }
                i11 = 21;
                if (c5642y2.f22537c >= i11 + 4) {
                }
                if (c5642y2.f22537c >= 40) {
                }
                i12 = 0;
                c1751w = this.f25612d;
                if (i12 != 1231971951) {
                }
                m9420n = c5642y2.m9420n();
                if ((m9420n & 1) == 0) {
                }
                if ((m9420n & 2) == 0) {
                }
                if ((m9420n & 4) != 4) {
                }
                if ((m9420n & 8) != 0) {
                }
                if (c5642y2.m9410a() < 24) {
                }
                long j20222 = m9400F;
                int i23222 = c1716a.f6106b;
                int i24222 = c1716a.f6107c;
                i15 = c1716a.f6109e;
                int i25222 = c1716a.f6110f;
                if (c1751w.f6256a != -1) {
                }
                c1751w.f6256a = i14;
                c1751w.f6257b = i13;
                C1740l c1740l4222 = (C1740l) interfaceC1744p;
                long j21222 = c1740l4222.f6224p;
                j10 = c1740l4222.f6223o;
                if (j10 != -1) {
                }
                i16 = i15;
                c1751w2 = c1751w;
                c1740l4222.m3824f(c1716a.f6106b, false);
                if (i12 != 1483304551) {
                }
            } else {
                if (c1716a.f6108d == 1) {
                    i11 = 13;
                    if (c5642y2.f22537c >= i11 + 4) {
                    }
                    if (c5642y2.f22537c >= 40) {
                    }
                    i12 = 0;
                    c1751w = this.f25612d;
                    if (i12 != 1231971951) {
                    }
                    m9420n = c5642y2.m9420n();
                    if ((m9420n & 1) == 0) {
                    }
                    if ((m9420n & 2) == 0) {
                    }
                    if ((m9420n & 4) != 4) {
                    }
                    if ((m9420n & 8) != 0) {
                    }
                    if (c5642y2.m9410a() < 24) {
                    }
                    long j202222 = m9400F;
                    int i232222 = c1716a.f6106b;
                    int i242222 = c1716a.f6107c;
                    i15 = c1716a.f6109e;
                    int i252222 = c1716a.f6110f;
                    if (c1751w.f6256a != -1) {
                    }
                    c1751w.f6256a = i14;
                    c1751w.f6257b = i13;
                    C1740l c1740l42222 = (C1740l) interfaceC1744p;
                    long j212222 = c1740l42222.f6224p;
                    j10 = c1740l42222.f6223o;
                    if (j10 != -1) {
                    }
                    i16 = i15;
                    c1751w2 = c1751w;
                    c1740l42222.m3824f(c1716a.f6106b, false);
                    if (i12 != 1483304551) {
                    }
                }
                i11 = 21;
                if (c5642y2.f22537c >= i11 + 4) {
                }
                if (c5642y2.f22537c >= 40) {
                }
                i12 = 0;
                c1751w = this.f25612d;
                if (i12 != 1231971951) {
                }
                m9420n = c5642y2.m9420n();
                if ((m9420n & 1) == 0) {
                }
                if ((m9420n & 2) == 0) {
                }
                if ((m9420n & 4) != 4) {
                }
                if ((m9420n & 8) != 0) {
                }
                if (c5642y2.m9410a() < 24) {
                }
                long j2022222 = m9400F;
                int i2322222 = c1716a.f6106b;
                int i2422222 = c1716a.f6107c;
                i15 = c1716a.f6109e;
                int i2522222 = c1716a.f6110f;
                if (c1751w.f6256a != -1) {
                }
                c1751w.f6256a = i14;
                c1751w.f6257b = i13;
                C1740l c1740l422222 = (C1740l) interfaceC1744p;
                long j2122222 = c1740l422222.f6224p;
                j10 = c1740l422222.f6223o;
                if (j10 != -1) {
                }
                i16 = i15;
                c1751w2 = c1751w;
                c1740l422222.m3824f(c1716a.f6106b, false);
                if (i12 != 1483304551) {
                }
            }
            if (this.f25624p == 0) {
                ((C1740l) interfaceC1744p).f6226r = i10;
                C1740l c1740l5 = (C1740l) interfaceC1744p;
                if (!m10942e(c1740l5)) {
                    c5642y.m9408N(i10);
                    int m9420n4 = c5642y.m9420n();
                    if (((-128000) & m9420n4) != (this.f25618j & (-128000)) || AbstractC1730b.m3800j(m9420n4) == -1) {
                        c1740l5.m3824f(1, false);
                        this.f25618j = 0;
                        i8 = 0;
                        i9 = -1;
                        if (i8 == i9) {
                            InterfaceC6343f interfaceC6343f2 = this.f25625q;
                            if (interfaceC6343f2 instanceof AbstractC6339b) {
                                if (interfaceC6343f2.mo163l() != ((this.f25621m * j8) / c1716a.f6107c) + this.f25620l) {
                                    ((AbstractC6339b) this.f25625q).getClass();
                                    throw th;
                                }
                            }
                        }
                        return i8;
                    }
                    c1716a.m3762a(m9420n4);
                    if (this.f25620l == -9223372036854775807L) {
                        this.f25620l = this.f25625q.mo10937c(c1740l5.f6224p);
                        long j25 = this.f25609a;
                        if (j25 != -9223372036854775807L) {
                            this.f25620l = (j25 - this.f25625q.mo10937c(j9)) + this.f25620l;
                        }
                    }
                    int i26 = c1716a.f6106b;
                    this.f25624p = i26;
                    this.f25623o = c1740l5.f6224p + i26;
                    InterfaceC6343f interfaceC6343f3 = this.f25625q;
                    if (interfaceC6343f3 instanceof AbstractC6339b) {
                        long j26 = ((this.f25621m + c1716a.f6110f) * j8) / c1716a.f6107c;
                        ((AbstractC6339b) interfaceC6343f3).getClass();
                        throw th;
                    }
                }
                i8 = -1;
                i9 = -1;
                if (i8 == i9) {
                }
                return i8;
            }
            mo293a = this.f25617i.mo293a(interfaceC1744p, this.f25624p, true);
            if (mo293a != -1) {
                int i27 = this.f25624p - mo293a;
                this.f25624p = i27;
                if (i27 <= 0) {
                    this.f25617i.mo294b(this.f25620l + ((this.f25621m * j8) / c1716a.f6107c), 1, c1716a.f6106b, 0, null);
                    this.f25621m += c1716a.f6110f;
                    this.f25624p = 0;
                }
                i8 = 0;
                i9 = -1;
                if (i8 == i9) {
                }
                return i8;
            }
            i8 = -1;
            i9 = -1;
            if (i8 == i9) {
            }
            return i8;
        }
        j8 = 1000000;
        th = null;
        j9 = 0;
        long j27 = this.f25622n;
        if (j27 != 0) {
            long j28 = ((C1740l) interfaceC1744p).f6224p;
            if (j28 < j27) {
                i10 = 0;
                ((C1740l) interfaceC1744p).m3824f((int) (j27 - j28), false);
                if (this.f25624p == 0) {
                }
                mo293a = this.f25617i.mo293a(interfaceC1744p, this.f25624p, true);
                if (mo293a != -1) {
                }
                i8 = -1;
                i9 = -1;
                if (i8 == i9) {
                }
                return i8;
            }
        }
        i10 = 0;
        if (this.f25624p == 0) {
        }
        mo293a = this.f25617i.mo293a(interfaceC1744p, this.f25624p, true);
        if (mo293a != -1) {
        }
        i8 = -1;
        i9 = -1;
        if (i8 == i9) {
        }
        return i8;
    }

    public C6341d(long j8) {
        this.f25609a = j8;
        this.f25610b = new C5642y(10);
        this.f25611c = new C1716A();
        this.f25612d = new C1751w();
        this.f25620l = -9223372036854775807L;
        this.f25613e = new C1753y(0);
        C1742n c1742n = new C1742n();
        this.f25614f = c1742n;
        this.f25617i = c1742n;
        this.f25623o = -1L;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
