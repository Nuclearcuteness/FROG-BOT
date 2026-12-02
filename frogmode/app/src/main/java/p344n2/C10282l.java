package p344n2;

import android.net.Uri;
import android.os.Looper;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p003A2.AbstractC0057a;
import p003A2.C0039H;
import p003A2.C0047P;
import p003A2.C0096t0;
import p003A2.InterfaceC0037F;
import p037E2.C0723e;
import p037E2.C0734p;
import p037E2.C0737s;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.AbstractC4663N;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4656H;
import p172U1.C4662M;
import p189W0.C5179E;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5883g;
import p288h2.C7557r;
import p301i6.AbstractC8318Q;
import p304j$.util.Objects;
import p335m2.C10132m;
import p335m2.InterfaceC10129j;
import p335m2.InterfaceC10135p;
import p361p2.C10561b;
import p361p2.C10562c;
import p361p2.C10566g;
import p361p2.C10568i;
import p361p2.C10570k;
import p361p2.C10571l;

/* renamed from: n2.l */
/* loaded from: classes3.dex */
public final class C10282l extends AbstractC0057a {

    /* renamed from: A */
    public final C10562c f43847A;

    /* renamed from: B */
    public final long f43848B;

    /* renamed from: C */
    public C4654G f43849C;

    /* renamed from: D */
    public InterfaceC5874I f43850D;

    /* renamed from: E */
    public C4662M f43851E;

    /* renamed from: t */
    public final C10273c f43852t;

    /* renamed from: u */
    public final C5179E f43853u;

    /* renamed from: v */
    public final C2967i f43854v;

    /* renamed from: w */
    public final InterfaceC10135p f43855w;

    /* renamed from: x */
    public final C2967i f43856x;

    /* renamed from: y */
    public final boolean f43857y;

    /* renamed from: z */
    public final int f43858z;

    static {
        AbstractC4663N.m7716a("media3.exoplayer.hls");
    }

    public C10282l(C4662M c4662m, C5179E c5179e, C10273c c10273c, C2967i c2967i, InterfaceC10135p interfaceC10135p, C2967i c2967i2, C10562c c10562c, long j8, boolean z8, int i8) {
        this.f43851E = c4662m;
        this.f43849C = c4662m.f18122c;
        this.f43853u = c5179e;
        this.f43852t = c10273c;
        this.f43854v = c2967i;
        this.f43855w = interfaceC10135p;
        this.f43856x = c2967i2;
        this.f43847A = c10562c;
        this.f43848B = j8;
        this.f43857y = z8;
        this.f43858z = i8;
    }

    /* renamed from: x */
    public static C10566g m16398x(long j8, AbstractC8318Q abstractC8318Q) {
        C10566g c10566g = null;
        for (int i8 = 0; i8 < abstractC8318Q.size(); i8++) {
            C10566g c10566g2 = (C10566g) abstractC8318Q.get(i8);
            long j9 = c10566g2.f44813q;
            if (j9 > j8 || !c10566g2.f44802x) {
                if (j9 > j8) {
                    break;
                }
            } else {
                c10566g = c10566g2;
            }
        }
        return c10566g;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: a */
    public final boolean mo50a(C4662M c4662m) {
        C4662M mo63i = mo63i();
        C4656H c4656h = mo63i.f18121b;
        c4656h.getClass();
        C4656H c4656h2 = c4662m.f18121b;
        return c4656h2 != null && c4656h2.f18070a.equals(c4656h.f18070a) && c4656h2.f18074e.equals(c4656h.f18074e) && Objects.equals(c4656h2.f18072c, c4656h.f18072c) && mo63i.f18122c.equals(c4662m.f18122c);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: c */
    public final InterfaceC0037F mo51c(C0039H c0039h, C0723e c0723e, long j8) {
        C0047P m164b = m164b(c0039h);
        C10132m c10132m = new C10132m(this.f137p.f43385c, 0, c0039h);
        InterfaceC5874I interfaceC5874I = this.f43850D;
        C7557r c7557r = this.f140s;
        AbstractC3489c.m6427G(c7557r);
        return new C10281k(this.f43852t, this.f43847A, this.f43853u, interfaceC5874I, this.f43855w, c10132m, this.f43856x, m164b, c0723e, this.f43854v, this.f43857y, this.f43858z, c7557r);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: i */
    public final synchronized C4662M mo63i() {
        return this.f43851E;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: l */
    public final void mo162l() {
        C10562c c10562c = this.f43847A;
        C0734p c0734p = c10562c.f44756s;
        if (c0734p != null) {
            c0734p.mo1596c();
        }
        Uri uri = c10562c.f44760w;
        if (uri != null) {
            C10561b c10561b = (C10561b) c10562c.f44753p.get(uri);
            c10561b.f44738n.mo1596c();
            IOException iOException = c10561b.f44746v;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: o */
    public final void mo65o(InterfaceC5874I interfaceC5874I) {
        this.f43850D = interfaceC5874I;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        C7557r c7557r = this.f140s;
        AbstractC3489c.m6427G(c7557r);
        InterfaceC10135p interfaceC10135p = this.f43855w;
        interfaceC10135p.mo8972S(myLooper, c7557r);
        interfaceC10135p.mo8978c();
        C0047P m164b = m164b(null);
        C4656H c4656h = mo63i().f18121b;
        c4656h.getClass();
        C10562c c10562c = this.f43847A;
        c10562c.getClass();
        c10562c.f44757t = AbstractC5617G.m9308n(null);
        c10562c.f44755r = m164b;
        c10562c.f44758u = this;
        Map map = Collections.EMPTY_MAP;
        Uri uri = c4656h.f18070a;
        AbstractC3489c.m6428H(uri, "The uri must be set.");
        C0737s c0737s = new C0737s(((InterfaceC5883g) c10562c.f44750m.f20878n).mo254d(), new C5889m(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, c10562c.f44751n.mo13067z());
        AbstractC3489c.m6426F(c10562c.f44756s == null);
        C0734p c0734p = new C0734p("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        c10562c.f44756s = c0734p;
        c0734p.m1599f(c0737s, c10562c, c10562c.f44752o.m5261z(c0737s.f2574o));
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: r */
    public final void mo52r(InterfaceC0037F interfaceC0037F) {
        C10281k c10281k = (C10281k) interfaceC0037F;
        c10281k.f43834n.f44754q.remove(c10281k);
        for (C10287q c10287q : c10281k.f43828F) {
            if (c10287q.f43889P) {
                for (C10286p c10286p : c10287q.f43881H) {
                    c10286p.m303k();
                    InterfaceC10129j interfaceC10129j = c10286p.f309h;
                    if (interfaceC10129j != null) {
                        interfaceC10129j.mo16198e(c10286p.f306e);
                        c10286p.f309h = null;
                        c10286p.f308g = null;
                    }
                }
            }
            C10279i c10279i = c10287q.f43913p;
            C10561b c10561b = (C10561b) c10279i.f43781g.f44753p.get(c10279i.f43779e[c10279i.f43792r.mo144k()]);
            if (c10561b != null) {
                c10561b.f44747w = false;
            }
            c10279i.f43788n = null;
            c10287q.f43919v.m1598e(c10287q);
            c10287q.f43877D.removeCallbacksAndMessages(null);
            c10287q.f43893T = true;
            c10287q.f43878E.clear();
        }
        c10281k.f43825C = null;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: t */
    public final void mo53t() {
        C10562c c10562c = this.f43847A;
        c10562c.f44760w = null;
        c10562c.f44761x = null;
        c10562c.f44759v = null;
        c10562c.f44763z = -9223372036854775807L;
        c10562c.f44756s.m1598e(null);
        c10562c.f44756s = null;
        HashMap hashMap = c10562c.f44753p;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((C10561b) it.next()).f44738n.m1598e(null);
        }
        c10562c.f44757t.removeCallbacksAndMessages(null);
        c10562c.f44757t = null;
        hashMap.clear();
        this.f43855w.mo8975a();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: w */
    public final synchronized void mo54w(C4662M c4662m) {
        this.f43851E = c4662m;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m16399z(C10571l c10571l) {
        C0096t0 c0096t0;
        long j8;
        long j9;
        boolean z8;
        boolean z9;
        long j10;
        boolean z10 = c10571l.f44837p;
        long j11 = c10571l.f44829h;
        long m9307m0 = z10 ? AbstractC5617G.m9307m0(j11) : -9223372036854775807L;
        int i8 = c10571l.f44825d;
        long j12 = (i8 == 2 || i8 == 1) ? m9307m0 : -9223372036854775807L;
        C10562c c10562c = this.f43847A;
        c10562c.f44759v.getClass();
        C5429g c5429g = new C5429g(29);
        boolean z11 = c10562c.f44762y;
        long j13 = c10571l.f44842u;
        long j14 = 0;
        AbstractC8318Q abstractC8318Q = c10571l.f44839r;
        boolean z12 = c10571l.f44828g;
        long j15 = c10571l.f44826e;
        if (z11) {
            long j16 = j11 - c10562c.f44763z;
            boolean z13 = c10571l.f44836o;
            long j17 = z13 ? j16 + j13 : -9223372036854775807L;
            long m9277V = c10571l.f44837p ? AbstractC5617G.m9277V(AbstractC5617G.m9261F(this.f43848B)) - (j11 + j13) : 0L;
            long j18 = this.f43849C.f18057a;
            C10570k c10570k = c10571l.f44843v;
            if (j18 != -9223372036854775807L) {
                j9 = AbstractC5617G.m9277V(j18);
            } else {
                if (j15 != -9223372036854775807L) {
                    j8 = j13 - j15;
                } else {
                    long j19 = c10570k.f44823d;
                    if (j19 == -9223372036854775807L || c10571l.f44835n == -9223372036854775807L) {
                        j8 = c10570k.f44822c;
                        if (j8 == -9223372036854775807L) {
                            j8 = c10571l.f44834m * 3;
                        }
                    } else {
                        j8 = j19;
                    }
                }
                j9 = j8 + m9277V;
            }
            long j20 = j13 + m9277V;
            long m9300j = AbstractC5617G.m9300j(j9, m9277V, j20);
            C4654G c4654g = mo63i().f18122c;
            if (c4654g.f18060d == -3.4028235E38f && c4654g.f18061e == -3.4028235E38f) {
                z8 = z12;
                if (c10570k.f44822c == -9223372036854775807L && c10570k.f44823d == -9223372036854775807L) {
                    z9 = true;
                    C4652F c4652f = new C4652F();
                    c4652f.f18046a = AbstractC5617G.m9307m0(m9300j);
                    c4652f.f18049d = !z9 ? 1.0f : this.f43849C.f18060d;
                    c4652f.f18050e = z9 ? 1.0f : this.f43849C.f18061e;
                    C4654G c4654g2 = new C4654G(c4652f);
                    this.f43849C = c4654g2;
                    long m9277V2 = j15 == -9223372036854775807L ? j15 : j20 - AbstractC5617G.m9277V(c4654g2.f18057a);
                    if (z8) {
                        C10566g m16398x = m16398x(m9277V2, c10571l.f44840s);
                        if (m16398x != null) {
                            j10 = m16398x.f44813q;
                        } else if (!abstractC8318Q.isEmpty()) {
                            C10568i c10568i = (C10568i) abstractC8318Q.get(AbstractC5617G.m9286c(abstractC8318Q, Long.valueOf(m9277V2), true));
                            C10566g m16398x2 = m16398x(m9277V2, c10568i.f44808y);
                            j10 = m16398x2 != null ? m16398x2.f44813q : c10568i.f44813q;
                        }
                        j14 = j10;
                    } else {
                        j14 = m9277V2;
                    }
                    c0096t0 = new C0096t0(j12, m9307m0, j17, c10571l.f44842u, j16, j14, true, !z13, i8 != 2 && c10571l.f44827f, c5429g, mo63i(), this.f43849C);
                }
            } else {
                z8 = z12;
            }
            z9 = false;
            C4652F c4652f2 = new C4652F();
            c4652f2.f18046a = AbstractC5617G.m9307m0(m9300j);
            c4652f2.f18049d = !z9 ? 1.0f : this.f43849C.f18060d;
            c4652f2.f18050e = z9 ? 1.0f : this.f43849C.f18061e;
            C4654G c4654g22 = new C4654G(c4652f2);
            this.f43849C = c4654g22;
            if (j15 == -9223372036854775807L) {
            }
            if (z8) {
            }
            c0096t0 = new C0096t0(j12, m9307m0, j17, c10571l.f44842u, j16, j14, true, !z13, i8 != 2 && c10571l.f44827f, c5429g, mo63i(), this.f43849C);
        } else {
            long j21 = (j15 == -9223372036854775807L || abstractC8318Q.isEmpty()) ? 0L : (z12 || j15 == j13) ? j15 : ((C10568i) abstractC8318Q.get(AbstractC5617G.m9286c(abstractC8318Q, Long.valueOf(j15), true))).f44813q;
            C4662M mo63i = mo63i();
            long j22 = c10571l.f44842u;
            c0096t0 = new C0096t0(j12, m9307m0, j22, j22, 0L, j21, true, false, true, c5429g, mo63i, null);
        }
        m170p(c0096t0);
    }
}
