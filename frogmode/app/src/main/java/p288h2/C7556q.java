package p288h2;

import android.util.Pair;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import p003A2.C0034D;
import p003A2.C0039H;
import p003A2.C0061c;
import p003A2.C0105y;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p109M4.C3057n0;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4672X;
import p172U1.C4682d0;
import p172U1.C4700m0;
import p172U1.C4707q;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4722x0;
import p199X1.AbstractC5617G;
import p279g2.C7402D;
import p279g2.C7436g;
import p297i2.C7761k;

/* renamed from: h2.q */
/* loaded from: classes3.dex */
public final class C7556q implements InterfaceC7542c, InterfaceC7553n {

    /* renamed from: a */
    public final C7549j f31185a;

    /* renamed from: b */
    public final HashMap f31186b;

    /* renamed from: c */
    public final HashMap f31187c;

    /* renamed from: d */
    public final C4700m0 f31188d;

    /* renamed from: e */
    public C7554o f31189e;

    /* renamed from: f */
    public String f31190f;

    /* renamed from: g */
    public long f31191g;

    /* renamed from: h */
    public int f31192h;

    /* renamed from: i */
    public int f31193i;

    /* renamed from: j */
    public Exception f31194j;

    /* renamed from: k */
    public long f31195k;

    /* renamed from: l */
    public long f31196l;

    /* renamed from: m */
    public C4711s f31197m;

    /* renamed from: n */
    public C4711s f31198n;

    /* renamed from: o */
    public C4657H0 f31199o;

    public C7556q(C0061c c0061c) {
        C7549j c7549j = new C7549j();
        this.f31185a = c7549j;
        this.f31186b = new HashMap();
        this.f31187c = new HashMap();
        this.f31189e = C7554o.f31105I;
        this.f31188d = new C4700m0();
        this.f31199o = C4657H0.f18078d;
        c7549j.f31073d = this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p288h2.InterfaceC7542c
    /* renamed from: a */
    public final void mo6041a(C7402D c7402d, C7541b c7541b) {
        C7549j c7549j;
        C7549j c7549j2;
        boolean z8;
        boolean z9;
        int i8;
        C0039H c0039h;
        HashMap hashMap;
        int i9;
        C4707q c4707q = (C4707q) c7541b.f31039m;
        if (c4707q.f18446a.size() == 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int size = c4707q.f18446a.size();
            c7549j = this.f31185a;
            if (i10 >= size) {
                break;
            }
            int m7799b = c4707q.m7799b(i10);
            C7540a m13058j = c7541b.m13058j(m7799b);
            if (m7799b == 0) {
                c7549j.m13087i(m13058j);
            } else if (m7799b == 11) {
                c7549j.m13086h(this.f31192h, m13058j);
            } else {
                c7549j.m13085g(m13058j);
            }
            i10++;
        }
        HashMap hashMap2 = this.f31186b;
        Iterator it = hashMap2.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            int i11 = 0;
            C7540a c7540a = null;
            boolean z10 = false;
            while (i11 < c4707q.f18446a.size()) {
                C7540a m13058j2 = c7541b.m13058j(c4707q.m7799b(i11));
                boolean m13079a = c7549j.m13079a(m13058j2, str);
                if (c7540a == null || (m13079a && !z10)) {
                    hashMap = hashMap2;
                    i9 = i11;
                } else {
                    if (m13079a == z10) {
                        i9 = i11;
                        hashMap = hashMap2;
                        if (m13058j2.f31029a <= c7540a.f31029a) {
                        }
                    } else {
                        hashMap = hashMap2;
                        i9 = i11;
                    }
                    i11 = i9 + 1;
                    hashMap2 = hashMap;
                }
                c7540a = m13058j2;
                z10 = m13079a;
                i11 = i9 + 1;
                hashMap2 = hashMap;
            }
            HashMap hashMap3 = hashMap2;
            c7540a.getClass();
            if (z10 || (c0039h = c7540a.f31032d) == null || !c0039h.m85b()) {
                c7549j2 = c7549j;
            } else {
                AbstractC4706p0 abstractC4706p0 = c7540a.f31030b;
                Object obj = c0039h.f77a;
                C4700m0 c4700m0 = this.f31188d;
                C4700m0 mo7793g = abstractC4706p0.mo7793g(obj, c4700m0);
                int i12 = c0039h.f78b;
                long m7782d = mo7793g.m7782d(i12);
                C7549j c7549j3 = c7549j;
                if (m7782d == Long.MIN_VALUE) {
                    m7782d = c4700m0.f18398d;
                }
                C7540a c7540a2 = new C7540a(c7540a.f31029a, abstractC4706p0, c7540a.f31031c, new C0039H(obj, c0039h.f80d, i12), AbstractC5617G.m9307m0(m7782d + c4700m0.f18399e), abstractC4706p0, c7540a.f31035g, c7540a.f31036h, c7540a.f31037i, c7540a.f31038j);
                c7549j2 = c7549j3;
                c7540a = c7540a2;
                z10 = c7549j2.m13079a(c7540a, str);
            }
            Pair create = Pair.create(c7540a, Boolean.valueOf(z10));
            C7555p c7555p = (C7555p) hashMap3.get(str);
            boolean m13163t = m13163t(c7541b, str, 11);
            boolean m13163t2 = m13163t(c7541b, str, 1018);
            boolean m13163t3 = m13163t(c7541b, str, 1011);
            boolean m13163t4 = m13163t(c7541b, str, 1000);
            boolean m13163t5 = m13163t(c7541b, str, 10);
            boolean z11 = m13163t(c7541b, str, 1003) || m13163t(c7541b, str, 1024);
            boolean m13163t6 = m13163t(c7541b, str, 1006);
            C4707q c4707q2 = c4707q;
            boolean m13163t7 = m13163t(c7541b, str, 1004);
            boolean m13163t8 = m13163t(c7541b, str, 25);
            C7540a c7540a3 = (C7540a) create.first;
            ((Boolean) create.second).booleanValue();
            boolean equals = str.equals(this.f31190f);
            Iterator it2 = it;
            long j8 = equals ? this.f31191g : -9223372036854775807L;
            int i13 = m13163t2 ? this.f31193i : 0;
            C4672X mo5724n = m13163t5 ? c7402d.mo5724n() : null;
            Exception exc = z11 ? this.f31194j : null;
            long j9 = j8;
            long j10 = m13163t6 ? this.f31195k : 0L;
            long j11 = m13163t6 ? this.f31196l : 0L;
            C4711s c4711s = m13163t7 ? this.f31197m : null;
            C4711s c4711s2 = m13163t7 ? this.f31198n : null;
            C4657H0 c4657h0 = m13163t8 ? this.f31199o : null;
            c7555p.getClass();
            if (j9 != -9223372036854775807L) {
                z8 = m13163t;
                long j12 = c7540a3.f31029a;
                c7555p.f31148I = true;
            } else {
                z8 = m13163t;
            }
            if (c7402d.mo5700b() != 2) {
                c7555p.f31148I = false;
            }
            int mo5700b = c7402d.mo5700b();
            if (mo5700b == 1 || mo5700b == 4 || z8) {
                z9 = false;
                c7555p.f31150K = false;
            } else {
                z9 = false;
            }
            if (mo5724n != null) {
                c7555p.f31151L = true;
                c7555p.f31144E++;
            } else if (c7402d.mo5724n() == null) {
                c7555p.f31151L = z9;
            }
            if (c7555p.f31149J && !c7555p.f31150K) {
                C4722x0 mo5663I = c7402d.mo5663I();
                if (!mo5663I.m7822a(2)) {
                    c7555p.m13161e(c7540a3, null);
                }
                if (!mo5663I.m7822a(1)) {
                    c7555p.m13160d(c7540a3, null);
                }
            }
            if (c4711s != null) {
                c7555p.m13161e(c7540a3, c4711s);
            }
            if (c4711s2 != null) {
                c7555p.m13160d(c7540a3, c4711s2);
            }
            C4711s c4711s3 = c7555p.f31154O;
            if (c4711s3 != null && c4711s3.f18572v == -1 && c4657h0 != null) {
                C4709r m7810a = c4711s3.m7810a();
                m7810a.f18487t = c4657h0.f18082a;
                m7810a.f18488u = c4657h0.f18083b;
                c7555p.m13161e(c7540a3, new C4711s(m7810a));
            }
            if (m13163t4) {
                c7555p.f31152M = true;
            }
            if (m13163t3) {
                c7555p.f31143D++;
            }
            c7555p.f31142C += i13;
            c7555p.f31140A += j10;
            c7555p.f31141B += j11;
            if (exc != null) {
                c7555p.f31145F++;
            }
            int mo5700b2 = c7402d.mo5700b();
            if (c7555p.f31148I && c7555p.f31149J) {
                i8 = 5;
            } else if (c7555p.f31151L) {
                i8 = 13;
            } else if (!c7555p.f31149J) {
                i8 = c7555p.f31152M;
            } else if (c7555p.f31150K) {
                i8 = 14;
            } else if (mo5700b2 == 4) {
                i8 = 11;
            } else if (mo5700b2 == 2) {
                int i14 = c7555p.f31146G;
                i8 = (i14 == 0 || i14 == 1 || i14 == 2 || i14 == 14) ? 2 : !c7402d.mo5653D() ? 7 : c7402d.mo5723m0() != 0 ? 10 : 6;
            } else {
                i8 = mo5700b2 == 3 ? !c7402d.mo5653D() ? 4 : c7402d.mo5723m0() != 0 ? 9 : 3 : (mo5700b2 != 1 || c7555p.f31146G == 0) ? c7555p.f31146G : 12;
            }
            float f8 = c7402d.mo5718k().f18258a;
            if (c7555p.f31146G != i8 || c7555p.f31158S != f8) {
                long j13 = c7540a3.f31029a;
                c7555p.m13159c(j13);
                c7555p.m13158b(j13);
            }
            c7555p.f31158S = f8;
            if (c7555p.f31146G != i8) {
                c7555p.m13162f(i8, c7540a3);
            }
            c7549j = c7549j2;
            c4707q = c4707q2;
            it = it2;
            hashMap2 = hashMap3;
        }
        C7549j c7549j4 = c7549j;
        this.f31197m = null;
        this.f31198n = null;
        this.f31190f = null;
        if (c7541b.m13054e(1028)) {
            c7549j4.m13081c(c7541b.m13058j(1028));
        }
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: b */
    public final void mo6042b(C7540a c7540a, C0034D c0034d) {
        int i8 = c0034d.f71o;
        C4711s c4711s = (C4711s) c0034d.f74r;
        if (i8 == 2 || i8 == 0) {
            this.f31197m = c4711s;
        } else if (i8 == 1) {
            this.f31198n = c4711s;
        }
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: c */
    public final void mo6043c(int i8, long j8, C7540a c7540a) {
        this.f31193i = i8;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: d */
    public final void mo6044d(int i8, long j8, C7540a c7540a) {
        this.f31195k = i8;
        this.f31196l = j8;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: e */
    public final /* synthetic */ void mo6045e(C7436g c7436g) {
    }

    @Override // p288h2.InterfaceC7553n
    /* renamed from: f */
    public final void mo13148f(C7540a c7540a, String str, boolean z8) {
        C0911j c0911j;
        int i8;
        C7555p c7555p = (C7555p) this.f31186b.remove(str);
        c7555p.getClass();
        ((C7540a) this.f31187c.remove(str)).getClass();
        str.equals(this.f31190f);
        int i9 = (c7555p.f31146G == 11 || z8) ? 11 : 15;
        long j8 = c7540a.f31029a;
        c7555p.m13159c(j8);
        c7555p.m13158b(j8);
        c7555p.m13162f(i9, c7540a);
        int i10 = (c7555p.f31170l || !c7555p.f31168j) ? 1 : 0;
        long[] jArr = c7555p.f31159a;
        long j9 = i10 != 0 ? -9223372036854775807L : jArr[2];
        int i11 = jArr[1] > 0 ? 1 : 0;
        long j10 = c7555p.f31167i;
        boolean z9 = c7555p.f31149J;
        int i12 = !c7555p.f31168j ? 1 : 0;
        boolean z10 = c7555p.f31169k;
        int i13 = i10 ^ 1;
        int i14 = c7555p.f31171m;
        int i15 = c7555p.f31172n;
        int i16 = c7555p.f31173o;
        int i17 = c7555p.f31174p;
        long j11 = c7555p.f31175q;
        long j12 = c7555p.f31179u;
        long j13 = c7555p.f31180v;
        long j14 = c7555p.f31181w;
        long j15 = c7555p.f31182x;
        long j16 = c7555p.f31183y;
        long j17 = c7555p.f31184z;
        int i18 = c7555p.f31176r;
        int i19 = i18 == -1 ? 0 : 1;
        long j18 = c7555p.f31177s;
        int i20 = j18 == -1 ? 0 : 1;
        long j19 = c7555p.f31178t;
        int i21 = j19 == -1 ? 0 : 1;
        long j20 = c7555p.f31140A;
        long j21 = c7555p.f31141B;
        long j22 = c7555p.f31142C;
        long j23 = c7555p.f31143D;
        int i22 = c7555p.f31144E;
        int i23 = i22 > 0 ? 1 : 0;
        C7554o c7554o = new C7554o(1, jArr, c7555p.f31160b, c7555p.f31161c, j10, z9 ? 1 : 0, i12, z10 ? 1 : 0, i11, j9, i13, i14, i15, i16, i17, j11, c7555p.f31166h ? 1 : 0, c7555p.f31162d, c7555p.f31163e, j12, j13, j14, j15, j16, j17, i19, i20, i18, j18, i21, j19, j20, j21, j22, j23, i23, i22, c7555p.f31145F, c7555p.f31164f, c7555p.f31165g);
        this.f31189e = C7554o.m13156a(this.f31189e, c7554o);
        C3057n0 c3057n0 = C3057n0.f11008a;
        C0911j c0911j2 = new C0911j("playMs", Long.valueOf(jArr[3]));
        C0911j c0911j3 = new C0911j("waitMs", Long.valueOf(jArr[2] + jArr[6] + jArr[5]));
        C0911j c0911j4 = new C0911j("joinMs", Long.valueOf(jArr[2]));
        C0911j c0911j5 = new C0911j("rebufferCount", Integer.valueOf(c7554o.f31125l));
        C0911j c0911j6 = new C0911j("rebufferMs", Long.valueOf(jArr[6]));
        C0911j c0911j7 = new C0911j("seekCount", Integer.valueOf(c7554o.f31124k));
        C0911j c0911j8 = new C0911j("droppedFrames", Long.valueOf(c7554o.f31108C));
        C0911j c0911j9 = new C0911j("audioUnderruns", Long.valueOf(c7554o.f31109D));
        C0911j c0911j10 = new C0911j("networkBytes", Long.valueOf(c7554o.f31107B));
        C0911j c0911j11 = new C0911j("networkTimeMs", Long.valueOf(c7554o.f31106A));
        long j24 = c7554o.f31128o;
        if (j24 == 0) {
            c0911j = c0911j2;
            i8 = -1;
        } else {
            c0911j = c0911j2;
            i8 = (int) (c7554o.f31129p / j24);
        }
        C0911j c0911j12 = new C0911j("meanVideoHeight", Integer.valueOf(i8));
        long j25 = c7554o.f31130q;
        C3057n0.m5402f(c3057n0, "playback", "session.summary", AbstractC1125G.m2226e0(c0911j, c0911j3, c0911j4, c0911j5, c0911j6, c0911j7, c0911j8, c0911j9, c0911j10, c0911j11, c0911j12, new C0911j("meanVideoBitrate", Integer.valueOf(j25 == 0 ? -1 : (int) (c7554o.f31131r / j25))), new C0911j("fatalErrors", Integer.valueOf(c7554o.f31111F)), new C0911j("nonFatalErrors", Integer.valueOf(c7554o.f31112G))), 8);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: g */
    public final /* synthetic */ void mo6046g(C7540a c7540a, C7436g c7436g) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: h */
    public final /* synthetic */ void mo6047h(C7540a c7540a, String str, long j8) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: i */
    public final void mo6048i(C7540a c7540a, C4657H0 c4657h0) {
        this.f31199o = c4657h0;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: j */
    public final /* synthetic */ void mo6049j(C7540a c7540a, String str, long j8) {
    }

    @Override // p288h2.InterfaceC7553n
    /* renamed from: k */
    public final void mo13149k(String str) {
        C7555p c7555p = (C7555p) this.f31186b.get(str);
        c7555p.getClass();
        c7555p.f31150K = true;
        c7555p.f31148I = false;
    }

    @Override // p288h2.InterfaceC7553n
    /* renamed from: l */
    public final void mo13150l(C7540a c7540a, String str) {
        C7555p c7555p = (C7555p) this.f31186b.get(str);
        c7555p.getClass();
        c7555p.f31149J = true;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: m */
    public final /* synthetic */ void mo6050m(C7540a c7540a, C4711s c4711s) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: n */
    public final /* synthetic */ void mo6051n(C4672X c4672x) {
    }

    @Override // p288h2.InterfaceC7553n
    /* renamed from: o */
    public final void mo13151o(C7540a c7540a, String str) {
        this.f31186b.put(str, new C7555p(c7540a));
        this.f31187c.put(str, c7540a);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: p */
    public final /* synthetic */ void mo6052p(C7540a c7540a, C7761k c7761k) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: q */
    public final void mo6053q(Exception exc) {
        this.f31194j = exc;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: r */
    public final void mo6054r(C7540a c7540a, C0105y c0105y, C0034D c0034d, IOException iOException, boolean z8) {
        this.f31194j = iOException;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: s */
    public final void mo6055s(C4682d0 c4682d0, int i8) {
        String str;
        if (this.f31190f == null) {
            C7549j c7549j = this.f31185a;
            synchronized (c7549j) {
                str = c7549j.f31075f;
            }
            this.f31190f = str;
            this.f31191g = c4682d0.f18327f;
        }
        this.f31192h = i8;
    }

    /* renamed from: t */
    public final boolean m13163t(C7541b c7541b, String str, int i8) {
        if (c7541b.m13054e(i8)) {
            return this.f31185a.m13079a(c7541b.m13058j(i8), str);
        }
        return false;
    }
}
