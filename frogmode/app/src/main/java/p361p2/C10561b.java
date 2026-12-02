package p361p2;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import p003A2.C0047P;
import p003A2.C0052V;
import p003A2.C0105y;
import p037E2.C0727i;
import p037E2.C0734p;
import p037E2.C0737s;
import p037E2.InterfaceC0728j;
import p037E2.InterfaceC0730l;
import p037E2.InterfaceC0736r;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p199X1.AbstractC5617G;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.C5901y;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p270f2.RunnableC7125f0;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;

/* renamed from: p2.b */
/* loaded from: classes3.dex */
public final class C10561b implements InterfaceC0728j {

    /* renamed from: m */
    public final Uri f44737m;

    /* renamed from: n */
    public final C0734p f44738n = new C0734p("DefaultHlsPlaylistTracker:MediaPlaylist");

    /* renamed from: o */
    public final InterfaceC5884h f44739o;

    /* renamed from: p */
    public C10571l f44740p;

    /* renamed from: q */
    public long f44741q;

    /* renamed from: r */
    public long f44742r;

    /* renamed from: s */
    public long f44743s;

    /* renamed from: t */
    public long f44744t;

    /* renamed from: u */
    public boolean f44745u;

    /* renamed from: v */
    public IOException f44746v;

    /* renamed from: w */
    public boolean f44747w;

    /* renamed from: x */
    public final /* synthetic */ C10562c f44748x;

    public C10561b(C10562c c10562c, Uri uri) {
        this.f44748x = c10562c;
        this.f44737m = uri;
        this.f44739o = ((InterfaceC5883g) c10562c.f44750m.f20878n).mo254d();
    }

    /* renamed from: a */
    public static boolean m17076a(C10561b c10561b, long j8) {
        c10561b.f44744t = SystemClock.elapsedRealtime() + j8;
        C10562c c10562c = c10561b.f44748x;
        if (!c10561b.f44737m.equals(c10562c.f44760w)) {
            return false;
        }
        List list = c10562c.f44759v.f44857e;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i8 = 0; i8 < size; i8++) {
            C10561b c10561b2 = (C10561b) c10562c.f44753p.get(((C10573n) list.get(i8)).f44849a);
            c10561b2.getClass();
            if (elapsedRealtime > c10561b2.f44744t) {
                Uri uri = c10561b2.f44737m;
                c10562c.f44760w = uri;
                c10561b2.m17080e(c10562c.m17083b(uri));
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final Uri m17077b() {
        C10571l c10571l = this.f44740p;
        Uri uri = this.f44737m;
        if (c10571l != null) {
            C10570k c10570k = c10571l.f44843v;
            if (c10570k.f44820a != -9223372036854775807L || c10570k.f44824e) {
                Uri.Builder buildUpon = uri.buildUpon();
                C10571l c10571l2 = this.f44740p;
                if (c10571l2.f44843v.f44824e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c10571l2.f44832k + c10571l2.f44839r.size()));
                    C10571l c10571l3 = this.f44740p;
                    if (c10571l3.f44835n != -9223372036854775807L) {
                        AbstractC8318Q abstractC8318Q = c10571l3.f44840s;
                        int size = abstractC8318Q.size();
                        if (!abstractC8318Q.isEmpty() && ((C10566g) AbstractC8367u.m13987p(abstractC8318Q)).f44803y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                C10570k c10570k2 = this.f44740p.f44843v;
                if (c10570k2.f44820a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", c10570k2.f44821b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    /* renamed from: c */
    public final void m17078c(boolean z8) {
        m17080e(z8 ? m17077b() : this.f44737m);
    }

    /* renamed from: d */
    public final void m17079d(Uri uri) {
        C10562c c10562c = this.f44748x;
        InterfaceC0736r mo13052D = c10562c.f44751n.mo13052D(c10562c.f44759v, this.f44740p);
        Map map = Collections.EMPTY_MAP;
        AbstractC3489c.m6428H(uri, "The uri must be set.");
        C0737s c0737s = new C0737s(this.f44739o, new C5889m(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, mo13052D);
        this.f44738n.m1599f(c0737s, this, c10562c.f44752o.m5261z(c0737s.f2574o));
    }

    /* renamed from: e */
    public final void m17080e(Uri uri) {
        this.f44744t = 0L;
        if (this.f44745u) {
            return;
        }
        C0734p c0734p = this.f44738n;
        if (c0734p.m1597d() || c0734p.m1595b()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j8 = this.f44743s;
        if (elapsedRealtime >= j8) {
            m17079d(uri);
        } else {
            this.f44745u = true;
            this.f44748x.f44757t.postDelayed(new RunnableC7125f0(this, 17, uri), j8 - elapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0104  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17081f(C10571l c10571l, C0105y c0105y) {
        long j8;
        long j9;
        boolean z8;
        int i8;
        C10571l c10571l2;
        boolean z9;
        C0052V c0052v;
        boolean z10;
        int size;
        int size2;
        int size3;
        C10571l c10571l3 = this.f44740p;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f44741q = elapsedRealtime;
        C10562c c10562c = this.f44748x;
        c10562c.getClass();
        if (c10571l3 != null) {
            long j10 = c10571l.f44832k;
            long j11 = c10571l3.f44832k;
            if (j10 <= j11) {
                boolean z11 = c10571l3.f44836o;
                AbstractC8318Q abstractC8318Q = c10571l3.f44840s;
                AbstractC8318Q abstractC8318Q2 = c10571l3.f44839r;
                boolean z12 = c10571l.f44836o;
                if (j10 < j11 || ((size = c10571l.f44839r.size() - abstractC8318Q2.size()) == 0 ? !((size2 = c10571l.f44840s.size()) > (size3 = abstractC8318Q.size()) || (size2 == size3 && z12 && !z11)) : size <= 0)) {
                    c10571l2 = (!z12 || z11) ? c10571l3 : new C10571l(c10571l3.f44825d, c10571l3.f44864a, c10571l3.f44865b, c10571l3.f44826e, c10571l3.f44828g, c10571l3.f44829h, c10571l3.f44830i, c10571l3.f44831j, c10571l3.f44832k, c10571l3.f44833l, c10571l3.f44834m, c10571l3.f44835n, c10571l3.f44866c, true, c10571l3.f44837p, c10571l3.f44838q, abstractC8318Q2, abstractC8318Q, c10571l3.f44843v, c10571l3.f44841t, c10571l3.f44844w);
                    this.f44740p = c10571l2;
                    CopyOnWriteArrayList copyOnWriteArrayList = c10562c.f44754q;
                    Uri uri = this.f44737m;
                    boolean z13 = c10571l2.f44836o;
                    if (c10571l2 != c10571l3) {
                        this.f44746v = null;
                        this.f44742r = elapsedRealtime;
                        if (uri.equals(c10562c.f44760w)) {
                            if (c10562c.f44761x == null) {
                                c10562c.f44762y = !z13;
                                c10562c.f44763z = c10571l2.f44829h;
                            }
                            c10562c.f44761x = c10571l2;
                            c10562c.f44758u.m16399z(c10571l2);
                        }
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC10579t) it.next()).mo16395a();
                        }
                    } else if (!z13) {
                        if (c10571l.f44832k + c10571l.f44839r.size() < this.f44740p.f44832k) {
                            c0052v = new C0052V();
                            z9 = true;
                        } else if (elapsedRealtime - this.f44742r > AbstractC5617G.m9307m0(r1.f44834m) * 3.5d) {
                            c0052v = new C0052V();
                            z9 = false;
                        } else {
                            z9 = false;
                            c0052v = null;
                        }
                        if (c0052v != null) {
                            this.f44746v = c0052v;
                            C0047P c0047p = new C0047P(c0105y, c0052v, 1, 3);
                            Iterator it2 = copyOnWriteArrayList.iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC10579t) it2.next()).mo16396c(uri, c0047p, z9);
                            }
                        }
                    }
                    C10571l c10571l4 = this.f44740p;
                    z10 = c10571l4.f44843v.f44824e;
                    long j12 = c10571l4.f44834m;
                    if (z10) {
                        if (c10571l4 == c10571l3) {
                            long j13 = c10571l4.f44835n;
                            j12 = j13 != -9223372036854775807L ? j13 / 2 : j12 / 2;
                        } else {
                            j12 = 0;
                        }
                    } else if (c10571l4 == c10571l3) {
                        j12 /= 2;
                    }
                    this.f44743s = (AbstractC5617G.m9307m0(j12) + elapsedRealtime) - c0105y.f408b;
                    if (this.f44740p.f44836o) {
                        return;
                    }
                    if (uri.equals(c10562c.f44760w) || this.f44747w) {
                        m17080e(m17077b());
                        return;
                    }
                    return;
                }
            }
        } else {
            c10571l.getClass();
        }
        boolean z14 = c10571l.f44837p;
        long j14 = c10571l.f44832k;
        if (z14) {
            j8 = c10571l.f44829h;
        } else {
            C10571l c10571l5 = c10562c.f44761x;
            j8 = c10571l5 != null ? c10571l5.f44829h : 0L;
            if (c10571l3 != null) {
                AbstractC8318Q abstractC8318Q3 = c10571l3.f44839r;
                int size4 = abstractC8318Q3.size();
                long j15 = c10571l3.f44832k;
                j9 = j14;
                int i9 = (int) (j9 - j15);
                C10568i c10568i = i9 < abstractC8318Q3.size() ? (C10568i) abstractC8318Q3.get(i9) : null;
                long j16 = c10571l3.f44829h;
                if (c10568i != null) {
                    j8 = c10568i.f44813q + j16;
                } else if (size4 == j9 - j15) {
                    j8 = j16 + c10571l3.f44842u;
                }
                long j17 = j8;
                z8 = c10571l.f44830i;
                AbstractC8318Q abstractC8318Q4 = c10571l.f44839r;
                if (z8) {
                    C10571l c10571l6 = c10562c.f44761x;
                    int i10 = c10571l6 != null ? c10571l6.f44831j : 0;
                    if (c10571l3 != null) {
                        int i11 = (int) (j9 - c10571l3.f44832k);
                        AbstractC8318Q abstractC8318Q5 = c10571l3.f44839r;
                        C10568i c10568i2 = i11 < abstractC8318Q5.size() ? (C10568i) abstractC8318Q5.get(i11) : null;
                        if (c10568i2 != null) {
                            i10 = (c10571l3.f44831j + c10568i2.f44812p) - ((C10568i) abstractC8318Q4.get(0)).f44812p;
                            i8 = i10;
                        }
                    }
                    i8 = i10;
                } else {
                    i8 = c10571l.f44831j;
                }
                c10571l2 = new C10571l(c10571l.f44825d, c10571l.f44864a, c10571l.f44865b, c10571l.f44826e, c10571l.f44828g, j17, true, i8, c10571l.f44832k, c10571l.f44833l, c10571l.f44834m, c10571l.f44835n, c10571l.f44866c, c10571l.f44836o, c10571l.f44837p, c10571l.f44838q, abstractC8318Q4, c10571l.f44840s, c10571l.f44843v, c10571l.f44841t, c10571l.f44844w);
                this.f44740p = c10571l2;
                CopyOnWriteArrayList copyOnWriteArrayList2 = c10562c.f44754q;
                Uri uri2 = this.f44737m;
                boolean z132 = c10571l2.f44836o;
                if (c10571l2 != c10571l3) {
                }
                C10571l c10571l42 = this.f44740p;
                z10 = c10571l42.f44843v.f44824e;
                long j122 = c10571l42.f44834m;
                if (z10) {
                }
                this.f44743s = (AbstractC5617G.m9307m0(j122) + elapsedRealtime) - c0105y.f408b;
                if (this.f44740p.f44836o) {
                }
            }
        }
        j9 = j14;
        long j172 = j8;
        z8 = c10571l.f44830i;
        AbstractC8318Q abstractC8318Q42 = c10571l.f44839r;
        if (z8) {
        }
        c10571l2 = new C10571l(c10571l.f44825d, c10571l.f44864a, c10571l.f44865b, c10571l.f44826e, c10571l.f44828g, j172, true, i8, c10571l.f44832k, c10571l.f44833l, c10571l.f44834m, c10571l.f44835n, c10571l.f44866c, c10571l.f44836o, c10571l.f44837p, c10571l.f44838q, abstractC8318Q42, c10571l.f44840s, c10571l.f44843v, c10571l.f44841t, c10571l.f44844w);
        this.f44740p = c10571l2;
        CopyOnWriteArrayList copyOnWriteArrayList22 = c10562c.f44754q;
        Uri uri22 = this.f44737m;
        boolean z1322 = c10571l2.f44836o;
        if (c10571l2 != c10571l3) {
        }
        C10571l c10571l422 = this.f44740p;
        z10 = c10571l422.f44843v.f44824e;
        long j1222 = c10571l422.f44834m;
        if (z10) {
        }
        this.f44743s = (AbstractC5617G.m9307m0(j1222) + elapsedRealtime) - c0105y.f408b;
        if (this.f44740p.f44836o) {
        }
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: k */
    public final C0727i mo244k(InterfaceC0730l interfaceC0730l, long j8, long j9, IOException iOException, int i8) {
        C0737s c0737s = (C0737s) interfaceC0730l;
        long j10 = c0737s.f2572m;
        C5872G c5872g = c0737s.f2575p;
        Uri uri = c5872g.f23125o;
        C0105y c0105y = new C0105y(uri, j9, c5872g.f23124n);
        boolean z8 = uri.getQueryParameter("_HLS_msn") != null;
        boolean z9 = iOException instanceof C10576q;
        C0727i c0727i = C0734p.f2567q;
        C10562c c10562c = this.f44748x;
        int i9 = c0737s.f2574o;
        if (z8 || z9) {
            int i10 = iOException instanceof C5901y ? ((C5901y) iOException).f23223q : Integer.MAX_VALUE;
            if (z9 || i10 == 400 || i10 == 503) {
                this.f44743s = SystemClock.elapsedRealtime();
                m17078c(false);
                C0047P c0047p = c10562c.f44755r;
                String str = AbstractC5617G.f22445a;
                c0047p.m122t(c0105y, i9, iOException, true);
                return c0727i;
            }
        }
        C0047P c0047p2 = new C0047P(c0105y, iOException, i8, 3);
        Iterator it = c10562c.f44754q.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 |= !((InterfaceC10579t) it.next()).mo16396c(this.f44737m, c0047p2, false);
        }
        C2967i c2967i = c10562c.f44752o;
        if (z10) {
            long mo5258C = c2967i.mo5258C(c0047p2);
            c0727i = mo5258C != -9223372036854775807L ? new C0727i(0, mo5258C, false) : C0734p.f2568r;
        }
        boolean m1591a = c0727i.m1591a();
        c10562c.f44755r.m122t(c0105y, i9, iOException, true ^ m1591a);
        if (!m1591a) {
            c2967i.getClass();
        }
        return c0727i;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: n */
    public final void mo245n(InterfaceC0730l interfaceC0730l, long j8, long j9) {
        C0737s c0737s = (C0737s) interfaceC0730l;
        AbstractC10575p abstractC10575p = (AbstractC10575p) c0737s.f2577r;
        C5872G c5872g = c0737s.f2575p;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        if (abstractC10575p instanceof C10571l) {
            m17081f((C10571l) abstractC10575p, c0105y);
            this.f44748x.f44755r.m119q(c0105y, 4);
        } else {
            C4670V m7744b = C4670V.m7744b("Loaded playlist has unexpected type.", null);
            this.f44746v = m7744b;
            this.f44748x.f44755r.m122t(c0105y, 4, m7744b, true);
        }
        this.f44748x.f44752o.getClass();
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: q */
    public final void mo246q(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
        C0105y c0105y;
        C0737s c0737s = (C0737s) interfaceC0730l;
        if (i8 == 0) {
            long j10 = c0737s.f2572m;
            c0105y = new C0105y(c0737s.f2573n);
        } else {
            long j11 = c0737s.f2572m;
            C5872G c5872g = c0737s.f2575p;
            c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        }
        this.f44748x.f44755r.m124v(c0105y, c0737s.f2574o, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i8);
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: y */
    public final void mo250y(InterfaceC0730l interfaceC0730l, long j8, long j9, boolean z8) {
        C0737s c0737s = (C0737s) interfaceC0730l;
        long j10 = c0737s.f2572m;
        C5872G c5872g = c0737s.f2575p;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        C10562c c10562c = this.f44748x;
        c10562c.f44752o.getClass();
        c10562c.f44755r.m116n(c0105y, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
