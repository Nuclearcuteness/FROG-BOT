package p279g2;

import android.util.Pair;
import java.util.ArrayList;
import p003A2.C0039H;
import p003A2.C0070g0;
import p055G2.RunnableC1237v;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4675a;
import p172U1.C4677b;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p199X1.C5614D;
import p288h2.C7547h;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8316O;

/* renamed from: g2.V */
/* loaded from: classes3.dex */
public final class C7419V {

    /* renamed from: c */
    public final C7547h f30516c;

    /* renamed from: d */
    public final C5614D f30517d;

    /* renamed from: e */
    public final C0070g0 f30518e;

    /* renamed from: f */
    public long f30519f;

    /* renamed from: g */
    public int f30520g;

    /* renamed from: h */
    public boolean f30521h;

    /* renamed from: i */
    public C7417T f30522i;

    /* renamed from: j */
    public C7417T f30523j;

    /* renamed from: k */
    public C7417T f30524k;

    /* renamed from: l */
    public C7417T f30525l;

    /* renamed from: m */
    public C7417T f30526m;

    /* renamed from: n */
    public int f30527n;

    /* renamed from: o */
    public Object f30528o;

    /* renamed from: p */
    public long f30529p;

    /* renamed from: a */
    public final C4700m0 f30514a = new C4700m0();

    /* renamed from: b */
    public final C4704o0 f30515b = new C4704o0();

    /* renamed from: q */
    public ArrayList f30530q = new ArrayList();

    public C7419V(C7547h c7547h, C5614D c5614d, C0070g0 c0070g0) {
        this.f30516c = c7547h;
        this.f30517d = c5614d;
        this.f30518e = c0070g0;
    }

    /* renamed from: p */
    public static C0039H m12904p(AbstractC4706p0 abstractC4706p0, Object obj, long j8, long j9, C4704o0 c4704o0, C4700m0 c4700m0) {
        abstractC4706p0.mo7793g(obj, c4700m0);
        abstractC4706p0.m7796n(c4700m0.f18397c, c4704o0);
        int mo37b = abstractC4706p0.mo37b(obj);
        Object obj2 = obj;
        while (true) {
            int i8 = c4700m0.f18401g.f18294a;
            if (i8 == 0) {
                break;
            }
            if ((i8 == 1 && c4700m0.m7785g(0)) || !c4700m0.m7786h(c4700m0.f18401g.f18297d)) {
                break;
            }
            long j10 = 0;
            if (c4700m0.m7781c(0L) != -1) {
                break;
            }
            if (c4700m0.f18398d != 0) {
                int i9 = i8 - (c4700m0.m7785g(i8 + (-1)) ? 2 : 1);
                for (int i10 = 0; i10 <= i9; i10++) {
                    j10 += c4700m0.f18401g.m7757a(i10).f18282i;
                }
                if (c4700m0.f18398d > j10) {
                    break;
                }
            }
            if (mo37b > c4704o0.f18440o) {
                break;
            }
            abstractC4706p0.mo38f(mo37b, c4700m0, true);
            obj2 = c4700m0.f18396b;
            obj2.getClass();
            mo37b++;
        }
        abstractC4706p0.mo7793g(obj2, c4700m0);
        int m7781c = c4700m0.m7781c(j8);
        return m7781c == -1 ? new C0039H(obj2, j9, c4700m0.m7780b(j8)) : new C0039H(obj2, m7781c, c4700m0.m7784f(m7781c), j9, -1);
    }

    /* renamed from: a */
    public final C7417T m12905a() {
        C7417T c7417t = this.f30522i;
        if (c7417t == null) {
            return null;
        }
        if (c7417t == this.f30523j) {
            this.f30523j = c7417t.f30500m;
        }
        if (c7417t == this.f30524k) {
            this.f30524k = c7417t.f30500m;
        }
        c7417t.m12899i();
        int i8 = this.f30527n - 1;
        this.f30527n = i8;
        if (i8 == 0) {
            this.f30525l = null;
            C7417T c7417t2 = this.f30522i;
            this.f30528o = c7417t2.f30489b;
            this.f30529p = c7417t2.f30494g.f30504a.f80d;
        }
        this.f30522i = this.f30522i.f30500m;
        m12917m();
        return this.f30522i;
    }

    /* renamed from: b */
    public final void m12906b() {
        if (this.f30527n == 0) {
            return;
        }
        C7417T c7417t = this.f30522i;
        AbstractC3489c.m6427G(c7417t);
        this.f30528o = c7417t.f30489b;
        this.f30529p = c7417t.f30494g.f30504a.f80d;
        while (c7417t != null) {
            c7417t.m12899i();
            c7417t = c7417t.f30500m;
        }
        this.f30522i = null;
        this.f30525l = null;
        this.f30523j = null;
        this.f30524k = null;
        this.f30527n = 0;
        m12917m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d4, code lost:
    
        if (r13 != false) goto L40;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7418U m12907c(AbstractC4706p0 abstractC4706p0, C7417T c7417t, long j8) {
        Object obj;
        long j9;
        long j10;
        long j11;
        C7418U c7418u = c7417t.f30494g;
        C0039H c0039h = c7418u.f30504a;
        int m7792d = abstractC4706p0.m7792d(abstractC4706p0.mo37b(c0039h.f77a), this.f30514a, this.f30515b, this.f30520g, this.f30521h);
        if (m7792d == -1) {
            return null;
        }
        C4700m0 c4700m0 = this.f30514a;
        boolean z8 = true;
        int i8 = abstractC4706p0.mo38f(m7792d, c4700m0, true).f18397c;
        Object obj2 = c4700m0.f18396b;
        obj2.getClass();
        long j12 = c0039h.f80d;
        long j13 = 0;
        if (abstractC4706p0.mo40m(i8, this.f30515b, 0L).f18439n == m7792d) {
            Pair m7795j = abstractC4706p0.m7795j(this.f30515b, this.f30514a, i8, -9223372036854775807L, Math.max(0L, j8));
            if (m7795j == null) {
                return null;
            }
            Object obj3 = m7795j.first;
            long longValue = ((Long) m7795j.second).longValue();
            C7417T c7417t2 = c7417t.f30500m;
            if (c7417t2 == null || !c7417t2.f30489b.equals(obj3)) {
                long m12921r = m12921r(obj3);
                if (m12921r == -1) {
                    m12921r = this.f30519f;
                    this.f30519f = 1 + m12921r;
                }
                j12 = m12921r;
            } else {
                j12 = c7417t2.f30494g.f30504a.f80d;
            }
            obj = obj3;
            j9 = longValue;
            j13 = -9223372036854775807L;
        } else {
            obj = obj2;
            j9 = 0;
        }
        C0039H m12904p = m12904p(abstractC4706p0, obj, j9, j12, this.f30515b, this.f30514a);
        if (j13 != -9223372036854775807L) {
            j10 = c7418u.f30506c;
            if (j10 != -9223372036854775807L) {
                int i9 = abstractC4706p0.mo7793g(c0039h.f77a, c4700m0).f18401g.f18294a;
                int i10 = c4700m0.f18401g.f18297d;
                if (i9 <= 0 || !c4700m0.m7786h(i10) || (i9 <= 1 && c4700m0.m7782d(i10) == Long.MIN_VALUE)) {
                    z8 = false;
                }
                if (m12904p.m85b() && z8) {
                    j10 = j9;
                    j11 = j10;
                    return m12909e(abstractC4706p0, m12904p, j11, j10);
                }
            }
        }
        j10 = j9;
        j11 = j13;
        return m12909e(abstractC4706p0, m12904p, j11, j10);
    }

    /* renamed from: d */
    public final C7418U m12908d(AbstractC4706p0 abstractC4706p0, C7417T c7417t, long j8) {
        AbstractC4706p0 abstractC4706p02;
        C7418U c7418u = c7417t.f30494g;
        long j9 = (c7417t.f30503p + c7418u.f30508e) - j8;
        if (c7418u.f30511h) {
            return m12907c(abstractC4706p0, c7417t, j9);
        }
        C0039H c0039h = c7418u.f30504a;
        Object obj = c0039h.f77a;
        C4700m0 c4700m0 = this.f30514a;
        abstractC4706p0.mo7793g(obj, c4700m0);
        boolean m85b = c0039h.m85b();
        Object obj2 = c0039h.f77a;
        boolean z8 = c7418u.f30510g;
        if (!m85b) {
            int i8 = c0039h.f81e;
            if (i8 != -1 && c4700m0.m7785g(i8)) {
                return m12907c(abstractC4706p0, c7417t, j9);
            }
            int m7784f = c4700m0.m7784f(i8);
            boolean z9 = c4700m0.m7786h(i8) && c4700m0.m7783e(i8, m7784f) == 3;
            if (m7784f != c4700m0.f18401g.m7757a(i8).f18275b && !z9) {
                return m12910f(abstractC4706p0, c0039h.f77a, c0039h.f81e, m7784f, c7418u.f30508e, c0039h.f80d, z8);
            }
            abstractC4706p0.mo7793g(obj2, c4700m0);
            long m7782d = c4700m0.m7782d(i8);
            return m12911g(abstractC4706p0, c0039h.f77a, m7782d == Long.MIN_VALUE ? c4700m0.f18398d : c4700m0.f18401g.m7757a(i8).f18282i + m7782d, c7418u.f30508e, c0039h.f80d, false);
        }
        C4677b c4677b = c4700m0.f18401g;
        int i9 = c0039h.f78b;
        int i10 = c4677b.m7757a(i9).f18275b;
        if (i10 == -1) {
            return null;
        }
        int m7753a = c4700m0.f18401g.m7757a(i9).m7753a(c0039h.f79c);
        if (m7753a < i10) {
            return m12910f(abstractC4706p0, c0039h.f77a, i9, m7753a, c7418u.f30506c, c0039h.f80d, z8);
        }
        long j10 = c7418u.f30506c;
        if (j10 == -9223372036854775807L) {
            abstractC4706p02 = abstractC4706p0;
            Pair m7795j = abstractC4706p02.m7795j(this.f30515b, c4700m0, c4700m0.f18397c, -9223372036854775807L, Math.max(0L, j9));
            if (m7795j == null) {
                return null;
            }
            j10 = ((Long) m7795j.second).longValue();
        } else {
            abstractC4706p02 = abstractC4706p0;
        }
        abstractC4706p02.mo7793g(obj2, c4700m0);
        int i11 = c0039h.f78b;
        long m7782d2 = c4700m0.m7782d(i11);
        return m12911g(abstractC4706p02, c0039h.f77a, Math.max(m7782d2 == Long.MIN_VALUE ? c4700m0.f18398d : c4700m0.f18401g.m7757a(i11).f18282i + m7782d2, j10), c7418u.f30506c, c0039h.f80d, z8);
    }

    /* renamed from: e */
    public final C7418U m12909e(AbstractC4706p0 abstractC4706p0, C0039H c0039h, long j8, long j9) {
        abstractC4706p0.mo7793g(c0039h.f77a, this.f30514a);
        if (c0039h.m85b()) {
            return m12910f(abstractC4706p0, c0039h.f77a, c0039h.f78b, c0039h.f79c, j8, c0039h.f80d, false);
        }
        return m12911g(abstractC4706p0, c0039h.f77a, j9, j8, c0039h.f80d, false);
    }

    /* renamed from: f */
    public final C7418U m12910f(AbstractC4706p0 abstractC4706p0, Object obj, int i8, int i9, long j8, long j9, boolean z8) {
        C0039H c0039h = new C0039H(obj, i8, i9, j9, -1);
        C4700m0 c4700m0 = this.f30514a;
        long m7779a = abstractC4706p0.mo7793g(obj, c4700m0).m7779a(i8, i9);
        long j10 = i9 == c4700m0.m7784f(i8) ? c4700m0.f18401g.f18295b : 0L;
        boolean m7786h = c4700m0.m7786h(i8);
        if (m7779a != -9223372036854775807L && j10 >= m7779a) {
            j10 = Math.max(0L, m7779a - 1);
        }
        return new C7418U(c0039h, j10, j8, -9223372036854775807L, m7779a, z8, m7786h, false, false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (r5.m7786h(r10.f18297d) != false) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0052  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7418U m12911g(AbstractC4706p0 abstractC4706p0, Object obj, long j8, long j9, long j10, boolean z8) {
        boolean z9;
        boolean z10;
        long j11 = j8;
        C4700m0 c4700m0 = this.f30514a;
        abstractC4706p0.mo7793g(obj, c4700m0);
        int m7780b = c4700m0.m7780b(j11);
        if (m7780b == -1) {
            C4677b c4677b = c4700m0.f18401g;
            if (c4677b.f18294a > 0) {
            }
            z10 = false;
        } else {
            if (c4700m0.m7786h(m7780b) && c4700m0.m7782d(m7780b) == c4700m0.f18398d) {
                C4675a m7757a = c4700m0.f18401g.m7757a(m7780b);
                int i8 = m7757a.f18275b;
                if (i8 != -1) {
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = m7757a.f18279f[i9];
                        if (i10 != 0 && i10 != 1) {
                        }
                    }
                    z9 = false;
                    if (!z9) {
                        m7780b = -1;
                        z10 = true;
                    }
                }
                z9 = true;
                if (!z9) {
                }
            }
            z10 = false;
        }
        C0039H c0039h = new C0039H(obj, j10, m7780b);
        boolean z11 = !c0039h.m85b() && m7780b == -1;
        boolean m12915k = m12915k(abstractC4706p0, c0039h);
        boolean m12914j = m12914j(abstractC4706p0, c0039h, z11);
        boolean z12 = (m7780b == -1 || !c4700m0.m7786h(m7780b) || c4700m0.m7785g(m7780b)) ? false : true;
        long m7782d = (m7780b == -1 || (m7780b != -1 && c4700m0.m7785g(m7780b) && c4700m0.m7786h(m7780b))) ? z10 ? c4700m0.f18398d : -9223372036854775807L : c4700m0.m7782d(m7780b);
        long j12 = (m7782d == -9223372036854775807L || m7782d == Long.MIN_VALUE) ? c4700m0.f18398d : m7782d;
        if (j12 != -9223372036854775807L && j11 >= j12) {
            j11 = Math.max(0L, j12 - ((m12914j || !z10) ? 1 : 0));
        }
        return new C7418U(c0039h, j11, j9, m7782d, j12, z8, z12, z11, m12915k, m12914j);
    }

    /* renamed from: h */
    public final C7417T m12912h() {
        return this.f30524k;
    }

    /* renamed from: i */
    public final C7418U m12913i(AbstractC4706p0 abstractC4706p0, C7418U c7418u) {
        C0039H c0039h = c7418u.f30504a;
        boolean m85b = c0039h.m85b();
        int i8 = c0039h.f81e;
        boolean z8 = !m85b && i8 == -1;
        boolean m12915k = m12915k(abstractC4706p0, c0039h);
        boolean m12914j = m12914j(abstractC4706p0, c0039h, z8);
        Object obj = c0039h.f77a;
        C4700m0 c4700m0 = this.f30514a;
        abstractC4706p0.mo7793g(obj, c4700m0);
        long m7782d = (c0039h.m85b() || i8 == -1) ? -9223372036854775807L : c4700m0.m7782d(i8);
        boolean m85b2 = c0039h.m85b();
        int i9 = c0039h.f78b;
        return new C7418U(c0039h, c7418u.f30505b, c7418u.f30506c, m7782d, m85b2 ? c4700m0.m7779a(i9, c0039h.f79c) : (m7782d == -9223372036854775807L || m7782d == Long.MIN_VALUE) ? c4700m0.f18398d : m7782d, c7418u.f30509f, c0039h.m85b() ? c4700m0.m7786h(i9) : i8 != -1 && c4700m0.m7786h(i8), z8, m12915k, m12914j);
    }

    /* renamed from: j */
    public final boolean m12914j(AbstractC4706p0 abstractC4706p0, C0039H c0039h, boolean z8) {
        int mo37b = abstractC4706p0.mo37b(c0039h.f77a);
        if (!abstractC4706p0.mo40m(abstractC4706p0.mo38f(mo37b, this.f30514a, false).f18397c, this.f30515b, 0L).f18434i) {
            if (abstractC4706p0.m7792d(mo37b, this.f30514a, this.f30515b, this.f30520g, this.f30521h) == -1 && z8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m12915k(AbstractC4706p0 abstractC4706p0, C0039H c0039h) {
        if (!c0039h.m85b() && c0039h.f81e == -1) {
            Object obj = c0039h.f77a;
            if (abstractC4706p0.mo40m(abstractC4706p0.mo7793g(obj, this.f30514a).f18397c, this.f30515b, 0L).f18440o == abstractC4706p0.mo37b(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public final void m12916l() {
        C7417T c7417t = this.f30526m;
        if (c7417t == null || c7417t.m12898h()) {
            this.f30526m = null;
            for (int i8 = 0; i8 < this.f30530q.size(); i8++) {
                C7417T c7417t2 = (C7417T) this.f30530q.get(i8);
                if (!c7417t2.m12898h()) {
                    this.f30526m = c7417t2;
                    return;
                }
            }
        }
    }

    /* renamed from: m */
    public final void m12917m() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8315N c8315n = new C8315N(4);
        for (C7417T c7417t = this.f30522i; c7417t != null; c7417t = c7417t.f30500m) {
            c8315n.m13904a(c7417t.f30494g.f30504a);
        }
        C7417T c7417t2 = this.f30523j;
        this.f30517d.m9245f(new RunnableC1237v(this, c8315n, c7417t2 == null ? null : c7417t2.f30494g.f30504a, 10));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [A2.r0, java.lang.Object] */
    /* renamed from: n */
    public final void m12918n(long j8) {
        C7417T c7417t = this.f30525l;
        if (c7417t != null) {
            AbstractC3489c.m6426F(c7417t.f30500m == null);
            if (c7417t.f30492e) {
                c7417t.f30488a.mo160u(j8 - c7417t.f30503p);
            }
        }
    }

    /* renamed from: o */
    public final int m12919o(C7417T c7417t) {
        AbstractC3489c.m6427G(c7417t);
        int i8 = 0;
        if (c7417t.equals(this.f30525l)) {
            return 0;
        }
        this.f30525l = c7417t;
        while (true) {
            c7417t = c7417t.f30500m;
            if (c7417t == null) {
                break;
            }
            if (c7417t == this.f30523j) {
                C7417T c7417t2 = this.f30522i;
                this.f30523j = c7417t2;
                this.f30524k = c7417t2;
                i8 = 3;
            }
            if (c7417t == this.f30524k) {
                this.f30524k = this.f30523j;
                i8 |= 2;
            }
            c7417t.m12899i();
            this.f30527n--;
        }
        C7417T c7417t3 = this.f30525l;
        c7417t3.getClass();
        if (c7417t3.f30500m != null) {
            c7417t3.m12892b();
            c7417t3.f30500m = null;
            c7417t3.m12893c();
        }
        m12917m();
        return i8;
    }

    /* renamed from: q */
    public final C0039H m12920q(AbstractC4706p0 abstractC4706p0, Object obj, long j8) {
        long m12921r;
        int mo37b;
        Object obj2 = obj;
        C4700m0 c4700m0 = this.f30514a;
        int i8 = abstractC4706p0.mo7793g(obj2, c4700m0).f18397c;
        Object obj3 = this.f30528o;
        if (obj3 == null || (mo37b = abstractC4706p0.mo37b(obj3)) == -1 || abstractC4706p0.mo38f(mo37b, c4700m0, false).f18397c != i8) {
            C7417T c7417t = this.f30522i;
            while (true) {
                if (c7417t == null) {
                    C7417T c7417t2 = this.f30522i;
                    while (true) {
                        if (c7417t2 != null) {
                            int mo37b2 = abstractC4706p0.mo37b(c7417t2.f30489b);
                            if (mo37b2 != -1 && abstractC4706p0.mo38f(mo37b2, c4700m0, false).f18397c == i8) {
                                m12921r = c7417t2.f30494g.f30504a.f80d;
                                break;
                            }
                            c7417t2 = c7417t2.f30500m;
                        } else {
                            m12921r = m12921r(obj2);
                            if (m12921r == -1) {
                                m12921r = this.f30519f;
                                this.f30519f = 1 + m12921r;
                                if (this.f30522i == null) {
                                    this.f30528o = obj2;
                                    this.f30529p = m12921r;
                                }
                            }
                        }
                    }
                } else {
                    if (c7417t.f30489b.equals(obj2)) {
                        m12921r = c7417t.f30494g.f30504a.f80d;
                        break;
                    }
                    c7417t = c7417t.f30500m;
                }
            }
        } else {
            m12921r = this.f30529p;
        }
        abstractC4706p0.mo7793g(obj2, c4700m0);
        int i9 = c4700m0.f18397c;
        C4704o0 c4704o0 = this.f30515b;
        abstractC4706p0.m7796n(i9, c4704o0);
        boolean z8 = false;
        for (int mo37b3 = abstractC4706p0.mo37b(obj); mo37b3 >= c4704o0.f18439n; mo37b3--) {
            abstractC4706p0.mo38f(mo37b3, c4700m0, true);
            boolean z9 = c4700m0.f18401g.f18294a > 0;
            z8 |= z9;
            if (c4700m0.m7781c(c4700m0.f18398d) != -1) {
                obj2 = c4700m0.f18396b;
                obj2.getClass();
            }
            if (z8 && (!z9 || c4700m0.f18398d != 0)) {
                break;
            }
        }
        return m12904p(abstractC4706p0, obj2, j8, m12921r, this.f30515b, this.f30514a);
    }

    /* renamed from: r */
    public final long m12921r(Object obj) {
        for (int i8 = 0; i8 < this.f30530q.size(); i8++) {
            C7417T c7417t = (C7417T) this.f30530q.get(i8);
            if (c7417t.f30489b.equals(obj)) {
                return c7417t.f30494g.f30504a.f80d;
            }
        }
        return -1L;
    }

    /* renamed from: s */
    public final int m12922s(AbstractC4706p0 abstractC4706p0) {
        AbstractC4706p0 abstractC4706p02;
        C7417T c7417t;
        C7417T c7417t2 = this.f30522i;
        if (c7417t2 == null) {
            return 0;
        }
        int mo37b = abstractC4706p0.mo37b(c7417t2.f30489b);
        while (true) {
            abstractC4706p02 = abstractC4706p0;
            mo37b = abstractC4706p02.m7792d(mo37b, this.f30514a, this.f30515b, this.f30520g, this.f30521h);
            while (true) {
                c7417t2.getClass();
                c7417t = c7417t2.f30500m;
                if (c7417t == null || c7417t2.f30494g.f30511h) {
                    break;
                }
                c7417t2 = c7417t;
            }
            if (mo37b == -1 || c7417t == null || abstractC4706p02.mo37b(c7417t.f30489b) != mo37b) {
                break;
            }
            c7417t2 = c7417t;
            abstractC4706p0 = abstractC4706p02;
        }
        int m12919o = m12919o(c7417t2);
        c7417t2.f30494g = m12913i(abstractC4706p02, c7417t2.f30494g);
        return m12919o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b4, code lost:
    
        return m12919o(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6 A[RETURN] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m12923t(AbstractC4706p0 abstractC4706p0, long j8, long j9, long j10) {
        C7418U c7418u;
        boolean z8;
        C7417T c7417t = this.f30522i;
        C7417T c7417t2 = null;
        while (true) {
            int i8 = 0;
            if (c7417t == null) {
                return 0;
            }
            C7418U c7418u2 = c7417t.f30494g;
            if (c7417t2 == null) {
                c7418u = m12913i(abstractC4706p0, c7418u2);
            } else {
                C7418U m12908d = m12908d(abstractC4706p0, c7417t2, j8);
                if (m12908d == null || c7418u2.f30505b != m12908d.f30505b || !c7418u2.f30504a.equals(m12908d.f30504a)) {
                    break;
                }
                c7418u = m12908d;
            }
            c7417t.f30494g = c7418u.m12902a(c7418u2.f30506c);
            long j11 = c7418u.f30508e;
            long j12 = c7418u2.f30508e;
            if (j12 != j11) {
                c7417t.m12901k();
                long j13 = j11 == -9223372036854775807L ? Long.MAX_VALUE : j11 + c7417t.f30503p;
                boolean z9 = c7417t == this.f30523j && !c7417t.f30494g.f30510g && (j9 == Long.MIN_VALUE || j9 >= j13);
                boolean z10 = c7417t == this.f30524k && (j10 == Long.MIN_VALUE || j10 >= j13);
                int m12919o = m12919o(c7417t);
                if (m12919o != 0) {
                    return m12919o;
                }
                if (j12 == -9223372036854775807L && c7418u2.f30507d == Long.MIN_VALUE) {
                    long j14 = c7418u.f30507d;
                    if (j14 != -9223372036854775807L && j14 != Long.MIN_VALUE) {
                        z8 = true;
                        if (z9 && (j12 != -9223372036854775807L || z8)) {
                            i8 = 1;
                        }
                        return !z10 ? i8 | 2 : i8;
                    }
                }
                z8 = false;
                if (z9) {
                    i8 = 1;
                }
                if (!z10) {
                }
            } else {
                c7417t2 = c7417t;
                c7417t = c7417t.f30500m;
            }
        }
    }
}
