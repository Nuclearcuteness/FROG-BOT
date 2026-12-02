package p141Q4;

import p008B.C0253r0;
import p162T.AbstractC4233E;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p162T.C4228D;
import p162T.C4290Q;
import p162T.C4417r2;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5155q;
import p359p0.C10548x;

/* renamed from: Q4.q */
/* loaded from: classes.dex */
public final class C3693q {

    /* renamed from: a */
    public final C5136g0 f13405a = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);

    /* renamed from: b */
    public long f13406b = C10548x.f44717e;

    /* renamed from: c */
    public long f13407c = C10548x.f44714b;

    /* renamed from: d */
    public boolean f13408d;

    /* renamed from: a */
    public final long m6859a(long j8) {
        return (!m6865g() || this.f13408d) ? j8 : this.f13406b;
    }

    /* renamed from: b */
    public final C4228D m6860b(C4228D c4228d) {
        return c4228d.m7384a(m6859a(c4228d.f15852a), m6864f(c4228d.f15853b), c4228d.f15854c, c4228d.f15855d);
    }

    /* renamed from: c */
    public final C4228D m6861c(long j8, long j9, C5155q c5155q, int i8) {
        c5155q.m8506Y(-998185046);
        if ((i8 & 1) != 0) {
            j8 = AbstractC3692p.f13404a;
        }
        long j10 = (i8 & 2) != 0 ? C10548x.f44717e : j9;
        C0253r0 c0253r0 = AbstractC4233E.f15900a;
        long m6859a = m6859a(j8);
        long m6864f = m6864f(j10);
        long j11 = C10548x.f44717e;
        C4228D m7387b = AbstractC4233E.m7387b(m6859a, m6864f, C10548x.m17061c(0.07f, j11), C10548x.m17061c(0.38f, j11), c5155q, 0);
        c5155q.m8536q(false);
        return m7387b;
    }

    /* renamed from: d */
    public final C4290Q m6862d(C4290Q c4290q) {
        return C4290Q.m7432a(c4290q, m6859a(c4290q.m7433b()), m6864f(c4290q.m7434c()), m6864f(c4290q.m7435d()), m6864f(c4290q.m7436e()));
    }

    /* renamed from: e */
    public final C4417r2 m6863e(C4417r2 c4417r2) {
        C4417r2 m7509a;
        if (!m6865g() || this.f13408d) {
            return c4417r2;
        }
        long j8 = this.f13406b;
        long j9 = this.f13407c;
        m7509a = c4417r2.m7509a(j8, j9, j9, j9, c4417r2.f17039e, c4417r2.f17040f, c4417r2.f17041g, c4417r2.f17042h, j8, c4417r2.f17044j, j9, j9, j9);
        return m7509a;
    }

    /* renamed from: f */
    public final long m6864f(long j8) {
        return (!m6865g() || this.f13408d) ? j8 : this.f13407c;
    }

    /* renamed from: g */
    public final boolean m6865g() {
        return ((Boolean) this.f13405a.getValue()).booleanValue();
    }

    /* renamed from: h */
    public final C4224C0 m6866h(C4224C0 c4224c0) {
        return C4224C0.m7382b(c4224c0, m6859a(c4224c0.f15818a), m6864f(c4224c0.f15819b), 0L, 12);
    }

    /* renamed from: i */
    public final C4224C0 m6867i(C5155q c5155q) {
        c5155q.m8506Y(833664394);
        long j8 = C10548x.f44720h;
        long j9 = C10548x.f44717e;
        C4224C0 m7475j = AbstractC4362g2.m7475j(m6859a(j8), m6864f(j9), C10548x.m17061c(0.38f, j9), c5155q, 4);
        c5155q.m8536q(false);
        return m7475j;
    }
}
