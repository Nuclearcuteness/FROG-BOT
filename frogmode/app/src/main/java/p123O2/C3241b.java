package p123O2;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p003A2.C0033C0;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p072I2.C1729a;
import p072I2.C1733e;
import p072I2.C1740l;
import p072I2.C1742n;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.C1754z;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p199X1.C5642y;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p349o.AbstractC10303E;

/* renamed from: O2.b */
/* loaded from: classes3.dex */
public final class C3241b implements InterfaceC1743o {

    /* renamed from: a */
    public final C5642y f11699a = new C5642y(4);

    /* renamed from: b */
    public final C5642y f11700b = new C5642y(9);

    /* renamed from: c */
    public final C5642y f11701c = new C5642y(11);

    /* renamed from: d */
    public final C5642y f11702d = new C5642y();

    /* renamed from: e */
    public final C3242c f11703e;

    /* renamed from: f */
    public InterfaceC1745q f11704f;

    /* renamed from: g */
    public int f11705g;

    /* renamed from: h */
    public boolean f11706h;

    /* renamed from: i */
    public long f11707i;

    /* renamed from: j */
    public int f11708j;

    /* renamed from: k */
    public int f11709k;

    /* renamed from: l */
    public int f11710l;

    /* renamed from: m */
    public long f11711m;

    /* renamed from: n */
    public boolean f11712n;

    /* renamed from: o */
    public C3240a f11713o;

    /* renamed from: p */
    public C3244e f11714p;

    public C3241b() {
        C3242c c3242c = new C3242c(0, new C1742n());
        c3242c.f11715o = -9223372036854775807L;
        c3242c.f11716p = new long[0];
        c3242c.f11717q = new long[0];
        this.f11703e = c3242c;
        this.f11705g = 1;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        if (j8 == 0) {
            this.f11705g = 1;
            this.f11706h = false;
        } else {
            this.f11705g = 3;
        }
        this.f11708j = 0;
    }

    /* renamed from: c */
    public final C5642y m5644c(C1740l c1740l) {
        int i8 = this.f11710l;
        C5642y c5642y = this.f11702d;
        byte[] bArr = c5642y.f22535a;
        if (i8 > bArr.length) {
            c5642y.m9406L(0, new byte[Math.max(bArr.length * 2, i8)]);
        } else {
            c5642y.m9408N(0);
        }
        c5642y.m9407M(this.f11710l);
        c1740l.mo1759m(c5642y.f22535a, 0, this.f11710l, false);
        return c5642y;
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
        C5642y c5642y = this.f11699a;
        C1740l c1740l = (C1740l) interfaceC1744p;
        c1740l.mo1735F(c5642y.f22535a, 0, 3, false);
        c5642y.m9408N(0);
        if (c5642y.m9399E() == 4607062) {
            c1740l.mo1735F(c5642y.f22535a, 0, 2, false);
            c5642y.m9408N(0);
            if ((c5642y.m9402H() & 250) == 0) {
                c1740l.mo1735F(c5642y.f22535a, 0, 4, false);
                c5642y.m9408N(0);
                int m9420n = c5642y.m9420n();
                c1740l.f6226r = 0;
                c1740l.m3819a(m9420n, false);
                c1740l.mo1735F(c5642y.f22535a, 0, 4, false);
                c5642y.m9408N(0);
                if (c5642y.m9420n() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f11704f = interfaceC1745q;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0007 A[SYNTHETIC] */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        long j8;
        long j9;
        int i8;
        long j10;
        boolean z8;
        boolean z9;
        AbstractC3489c.m6427G(this.f11704f);
        while (true) {
            int i9 = this.f11705g;
            if (i9 == 1) {
                C5642y c5642y = this.f11700b;
                if (!((C1740l) interfaceC1744p).mo1759m(c5642y.f22535a, 0, 9, true)) {
                    return -1;
                }
                c5642y.m9408N(0);
                c5642y.m9409O(4);
                int m9396B = c5642y.m9396B();
                boolean z10 = (m9396B & 4) != 0;
                boolean z11 = (m9396B & 1) != 0;
                if (z10 && this.f11713o == null) {
                    this.f11713o = new C3240a(0, this.f11704f.mo233B(8, 1));
                }
                if (z11 && this.f11714p == null) {
                    this.f11714p = new C3244e(this.f11704f.mo233B(9, 2));
                }
                this.f11704f.mo243i();
                this.f11708j = c5642y.m9420n() - 5;
                this.f11705g = 2;
            } else if (i9 == 2) {
                ((C1740l) interfaceC1744p).m3824f(this.f11708j, false);
                this.f11708j = 0;
                this.f11705g = 3;
            } else if (i9 == 3) {
                C5642y c5642y2 = this.f11701c;
                if (!((C1740l) interfaceC1744p).mo1759m(c5642y2.f22535a, 0, 11, true)) {
                    return -1;
                }
                c5642y2.m9408N(0);
                this.f11709k = c5642y2.m9396B();
                this.f11710l = c5642y2.m9399E();
                this.f11711m = c5642y2.m9399E();
                this.f11711m = ((c5642y2.m9396B() << 24) | this.f11711m) * 1000;
                c5642y2.m9409O(3);
                this.f11705g = 4;
            } else {
                if (i9 != 4) {
                    throw new IllegalStateException();
                }
                boolean z12 = this.f11706h;
                long j11 = -9223372036854775807L;
                C3242c c3242c = this.f11703e;
                if (z12) {
                    j8 = this.f11707i + this.f11711m;
                } else if (c3242c.f11715o == -9223372036854775807L) {
                    j9 = 0;
                    i8 = this.f11709k;
                    if (i8 != 8 && this.f11713o != null) {
                        if (!this.f11712n) {
                            this.f11704f.mo239K(new C1748t(-9223372036854775807L));
                            this.f11712n = true;
                        }
                        C3240a c3240a = this.f11713o;
                        C5642y m5644c = m5644c((C1740l) interfaceC1744p);
                        if (c3240a.f11696o) {
                            m5644c.m9409O(1);
                        } else {
                            int m9396B2 = m5644c.m9396B();
                            int i10 = (m9396B2 >> 4) & 15;
                            c3240a.f11698q = i10;
                            InterfaceC1724I interfaceC1724I = (InterfaceC1724I) c3240a.f11719n;
                            if (i10 == 2) {
                                int i11 = C3240a.f11695r[(m9396B2 >> 2) & 3];
                                C4709r c4709r = new C4709r();
                                c4709r.f18479l = AbstractC4668T.m7742q("video/x-flv");
                                c4709r.f18480m = AbstractC4668T.m7742q("audio/mpeg");
                                c4709r.f18458E = 1;
                                c4709r.f18459F = i11;
                                AbstractC7166j.m12523q(c4709r, interfaceC1724I);
                                c3240a.f11697p = true;
                            } else if (i10 == 7 || i10 == 8) {
                                String str = i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                C4709r c4709r2 = new C4709r();
                                c4709r2.f18479l = AbstractC4668T.m7742q("video/x-flv");
                                c4709r2.f18480m = AbstractC4668T.m7742q(str);
                                c4709r2.f18458E = 1;
                                c4709r2.f18459F = 8000;
                                AbstractC7166j.m12523q(c4709r2, interfaceC1724I);
                                c3240a.f11697p = true;
                            } else if (i10 != 10) {
                                throw new C0033C0("Audio format not supported: " + c3240a.f11698q, 1);
                            }
                            c3240a.f11696o = true;
                        }
                        int i12 = c3240a.f11698q;
                        InterfaceC1724I interfaceC1724I2 = (InterfaceC1724I) c3240a.f11719n;
                        z9 = true;
                        if (i12 == 2) {
                            int m9410a = m5644c.m9410a();
                            interfaceC1724I2.mo296d(m9410a, m5644c);
                            ((InterfaceC1724I) c3240a.f11719n).mo294b(j9, 1, m9410a, 0, null);
                        } else {
                            int m9396B3 = m5644c.m9396B();
                            if (m9396B3 == 0 && !c3240a.f11697p) {
                                int m9410a2 = m5644c.m9410a();
                                byte[] bArr = new byte[m9410a2];
                                m5644c.m9418l(bArr, 0, m9410a2);
                                C1729a m3808r = AbstractC1730b.m3808r(new C1726K(m9410a2, bArr), false);
                                C4709r c4709r3 = new C4709r();
                                c4709r3.f18479l = AbstractC4668T.m7742q("video/x-flv");
                                c4709r3.f18480m = AbstractC4668T.m7742q("audio/mp4a-latm");
                                c4709r3.f18477j = m3808r.f6144a;
                                c4709r3.f18458E = m3808r.f6146c;
                                c4709r3.f18459F = m3808r.f6145b;
                                c4709r3.f18483p = Collections.singletonList(bArr);
                                AbstractC7166j.m12523q(c4709r3, interfaceC1724I2);
                                c3240a.f11697p = true;
                            } else if (c3240a.f11698q != 10 || m9396B3 == 1) {
                                int m9410a3 = m5644c.m9410a();
                                interfaceC1724I2.mo296d(m9410a3, m5644c);
                                ((InterfaceC1724I) c3240a.f11719n).mo294b(j9, 1, m9410a3, 0, null);
                            }
                            z9 = false;
                        }
                        j10 = -9223372036854775807L;
                    } else if (i8 == 9 || this.f11714p == null) {
                        j10 = -9223372036854775807L;
                        if (i8 == 18 || this.f11712n) {
                            ((C1740l) interfaceC1744p).m3824f(this.f11710l, false);
                            z8 = false;
                        } else {
                            C5642y m5644c2 = m5644c((C1740l) interfaceC1744p);
                            c3242c.getClass();
                            c3242c.getClass();
                            if (m5644c2.m9396B() == 2 && "onMetaData".equals(C3242c.m5647b1(m5644c2)) && m5644c2.m9410a() != 0 && m5644c2.m9396B() == 8) {
                                HashMap m5646a1 = C3242c.m5646a1(m5644c2);
                                Object obj = m5646a1.get("duration");
                                double d8 = 1000000.0d;
                                if (obj instanceof Double) {
                                    double doubleValue = ((Double) obj).doubleValue();
                                    if (doubleValue > 0.0d) {
                                        c3242c.f11715o = (long) (doubleValue * 1000000.0d);
                                    }
                                }
                                Object obj2 = m5646a1.get("keyframes");
                                if (obj2 instanceof Map) {
                                    Map map = (Map) obj2;
                                    Object obj3 = map.get("filepositions");
                                    Object obj4 = map.get("times");
                                    if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                        List list = (List) obj3;
                                        List list2 = (List) obj4;
                                        int size = list2.size();
                                        c3242c.f11716p = new long[size];
                                        c3242c.f11717q = new long[size];
                                        int i13 = 0;
                                        while (i13 < size) {
                                            Object obj5 = list.get(i13);
                                            Object obj6 = list2.get(i13);
                                            if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                c3242c.f11716p = new long[0];
                                                c3242c.f11717q = new long[0];
                                                break;
                                            }
                                            double d9 = d8;
                                            c3242c.f11716p[i13] = (long) (((Double) obj6).doubleValue() * d9);
                                            c3242c.f11717q[i13] = ((Double) obj5).longValue();
                                            i13++;
                                            d8 = d9;
                                        }
                                    }
                                }
                            }
                            long j12 = c3242c.f11715o;
                            if (j12 != -9223372036854775807L) {
                                this.f11704f.mo239K(new C1754z(j12, c3242c.f11717q, c3242c.f11716p));
                                this.f11712n = true;
                            }
                            z8 = true;
                        }
                        z9 = false;
                        if (!this.f11706h && z9) {
                            this.f11706h = true;
                            this.f11707i = c3242c.f11715o != j10 ? -this.f11711m : 0L;
                        }
                        this.f11708j = 4;
                        this.f11705g = 2;
                        if (z8) {
                            return 0;
                        }
                    } else {
                        if (!this.f11712n) {
                            this.f11704f.mo239K(new C1748t(-9223372036854775807L));
                            this.f11712n = true;
                        }
                        C3244e c3244e = this.f11714p;
                        C5642y m5644c3 = m5644c((C1740l) interfaceC1744p);
                        c3244e.getClass();
                        int m9396B4 = m5644c3.m9396B();
                        int i14 = (m9396B4 >> 4) & 15;
                        int i15 = m9396B4 & 15;
                        if (i15 != 7) {
                            throw new C0033C0(AbstractC10303E.m16467u(i15, "Video format not supported: "), 1);
                        }
                        c3244e.f11725t = i14;
                        if (i14 != 5) {
                            int m9396B5 = m5644c3.m9396B();
                            byte[] bArr2 = m5644c3.f22535a;
                            int i16 = m5644c3.f22536b;
                            int i17 = i16 + 1;
                            m5644c3.f22536b = i17;
                            int i18 = ((bArr2[i16] & 255) << 24) >> 8;
                            m5644c3.f22536b = i16 + 2;
                            int i19 = ((bArr2[i17] & 255) << 8) | i18;
                            m5644c3.f22536b = i16 + 3;
                            long j13 = (((bArr2[r15] & 255) | i19) * 1000) + j9;
                            boolean z13 = true;
                            InterfaceC1724I interfaceC1724I3 = (InterfaceC1724I) c3244e.f11719n;
                            if (m9396B5 == 0 && !c3244e.f11723r) {
                                byte[] bArr3 = new byte[m5644c3.m9410a()];
                                C5642y c5642y3 = new C5642y(bArr3);
                                m5644c3.m9418l(bArr3, 0, m5644c3.m9410a());
                                C1733e m3817a = C1733e.m3817a(c5642y3);
                                c3244e.f11722q = m3817a.f6186b;
                                C4709r c4709r4 = new C4709r();
                                c4709r4.f18479l = AbstractC4668T.m7742q("video/x-flv");
                                c4709r4.f18480m = AbstractC4668T.m7742q("video/avc");
                                c4709r4.f18477j = m3817a.f6196l;
                                c4709r4.f18487t = m3817a.f6187c;
                                c4709r4.f18488u = m3817a.f6188d;
                                c4709r4.f18493z = m3817a.f6195k;
                                c4709r4.f18483p = m3817a.f6185a;
                                AbstractC7166j.m12523q(c4709r4, interfaceC1724I3);
                                c3244e.f11723r = true;
                            } else if (m9396B5 == 1 && c3244e.f11723r) {
                                int i20 = c3244e.f11725t == 1 ? 1 : 0;
                                if (c3244e.f11724s || i20 != 0) {
                                    C5642y c5642y4 = c3244e.f11721p;
                                    byte[] bArr4 = c5642y4.f22535a;
                                    bArr4[0] = 0;
                                    bArr4[1] = 0;
                                    bArr4[2] = 0;
                                    int i21 = 4 - c3244e.f11722q;
                                    int i22 = 0;
                                    while (m5644c3.m9410a() > 0) {
                                        long j14 = j11;
                                        m5644c3.m9418l(c5642y4.f22535a, i21, c3244e.f11722q);
                                        c5642y4.m9408N(0);
                                        int m9400F = c5642y4.m9400F();
                                        C5642y c5642y5 = c3244e.f11720o;
                                        c5642y5.m9408N(0);
                                        interfaceC1724I3.mo296d(4, c5642y5);
                                        interfaceC1724I3.mo296d(m9400F, m5644c3);
                                        i22 = i22 + 4 + m9400F;
                                        j11 = j14;
                                    }
                                    j10 = j11;
                                    ((InterfaceC1724I) c3244e.f11719n).mo294b(j13, i20, i22, 0, null);
                                    c3244e.f11724s = true;
                                    if (z13) {
                                        z9 = true;
                                    }
                                }
                            }
                            j10 = -9223372036854775807L;
                            z13 = false;
                            if (z13) {
                            }
                        } else {
                            j10 = -9223372036854775807L;
                        }
                        z9 = false;
                    }
                    z8 = true;
                    if (!this.f11706h) {
                        this.f11706h = true;
                        this.f11707i = c3242c.f11715o != j10 ? -this.f11711m : 0L;
                    }
                    this.f11708j = 4;
                    this.f11705g = 2;
                    if (z8) {
                    }
                } else {
                    j8 = this.f11711m;
                }
                j9 = j8;
                i8 = this.f11709k;
                if (i8 != 8) {
                }
                if (i8 == 9) {
                }
                j10 = -9223372036854775807L;
                if (i8 == 18) {
                }
                ((C1740l) interfaceC1744p).m3824f(this.f11710l, false);
                z8 = false;
                z9 = false;
                if (!this.f11706h) {
                }
                this.f11708j = 4;
                this.f11705g = 2;
                if (z8) {
                }
            }
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
