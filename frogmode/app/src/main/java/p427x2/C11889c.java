package p427x2;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import p003A2.AbstractC0057a;
import p003A2.C0039H;
import p003A2.C0047P;
import p003A2.C0096t0;
import p003A2.C0105y;
import p003A2.InterfaceC0036E;
import p003A2.InterfaceC0037F;
import p011B2.C0324h;
import p037E2.C0723e;
import p037E2.C0727i;
import p037E2.C0734p;
import p037E2.C0737s;
import p037E2.InterfaceC0728j;
import p037E2.InterfaceC0730l;
import p037E2.InterfaceC0735q;
import p037E2.InterfaceC0736r;
import p101L5.C2967i;
import p112N.C3113J;
import p129P.AbstractC3489c;
import p172U1.AbstractC4663N;
import p172U1.C4656H;
import p172U1.C4662M;
import p199X1.AbstractC5617G;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p288h2.C7557r;
import p304j$.util.Objects;
import p335m2.C10132m;
import p335m2.InterfaceC10135p;
import p335m2.RunnableC10124e;
import p435y2.C12060b;
import p435y2.C12061c;

/* renamed from: x2.c */
/* loaded from: classes3.dex */
public final class C11889c extends AbstractC0057a implements InterfaceC0728j {

    /* renamed from: A */
    public final long f50249A;

    /* renamed from: B */
    public final C0047P f50250B;

    /* renamed from: C */
    public final InterfaceC0736r f50251C;

    /* renamed from: D */
    public final ArrayList f50252D;

    /* renamed from: E */
    public InterfaceC5884h f50253E;

    /* renamed from: F */
    public C0734p f50254F;

    /* renamed from: G */
    public InterfaceC0735q f50255G;

    /* renamed from: H */
    public InterfaceC5874I f50256H;

    /* renamed from: I */
    public long f50257I;

    /* renamed from: J */
    public C12061c f50258J;

    /* renamed from: K */
    public Handler f50259K;

    /* renamed from: L */
    public C4662M f50260L;

    /* renamed from: t */
    public final boolean f50261t;

    /* renamed from: u */
    public final Uri f50262u;

    /* renamed from: v */
    public final InterfaceC5883g f50263v;

    /* renamed from: w */
    public final C3113J f50264w;

    /* renamed from: x */
    public final C2967i f50265x;

    /* renamed from: y */
    public final InterfaceC10135p f50266y;

    /* renamed from: z */
    public final C2967i f50267z;

    static {
        AbstractC4663N.m7716a("media3.exoplayer.smoothstreaming");
    }

    public C11889c(C4662M c4662m, InterfaceC5883g interfaceC5883g, InterfaceC0736r interfaceC0736r, C3113J c3113j, C2967i c2967i, InterfaceC10135p interfaceC10135p, C2967i c2967i2, long j8) {
        this.f50260L = c4662m;
        C4656H c4656h = c4662m.f18121b;
        c4656h.getClass();
        this.f50258J = null;
        Uri uri = Uri.EMPTY;
        Uri uri2 = c4656h.f18070a;
        if (uri2.equals(uri)) {
            uri2 = null;
        } else {
            String path = uri2.getPath();
            if (path != null) {
                Matcher matcher = AbstractC5617G.f22451g.matcher(path);
                if (matcher.matches() && matcher.group(1) == null) {
                    uri2 = Uri.withAppendedPath(uri2, "Manifest");
                }
            }
        }
        this.f50262u = uri2;
        this.f50263v = interfaceC5883g;
        this.f50251C = interfaceC0736r;
        this.f50264w = c3113j;
        this.f50265x = c2967i;
        this.f50266y = interfaceC10135p;
        this.f50267z = c2967i2;
        this.f50249A = j8;
        this.f50250B = m164b(null);
        this.f50261t = false;
        this.f50252D = new ArrayList();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: a */
    public final boolean mo50a(C4662M c4662m) {
        C4656H c4656h = mo63i().f18121b;
        c4656h.getClass();
        C4656H c4656h2 = c4662m.f18121b;
        return c4656h2 != null && c4656h2.f18070a.equals(c4656h.f18070a) && c4656h2.f18074e.equals(c4656h.f18074e) && Objects.equals(c4656h2.f18072c, c4656h.f18072c);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: c */
    public final InterfaceC0037F mo51c(C0039H c0039h, C0723e c0723e, long j8) {
        C0047P m164b = m164b(c0039h);
        C10132m c10132m = new C10132m(this.f137p.f43385c, 0, c0039h);
        C12061c c12061c = this.f50258J;
        InterfaceC5874I interfaceC5874I = this.f50256H;
        C2967i c2967i = this.f50267z;
        InterfaceC0735q interfaceC0735q = this.f50255G;
        C11888b c11888b = new C11888b(c12061c, this.f50264w, interfaceC5874I, this.f50265x, this.f50266y, c10132m, c2967i, m164b, interfaceC0735q, c0723e);
        this.f50252D.add(c11888b);
        return c11888b;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: i */
    public final synchronized C4662M mo63i() {
        return this.f50260L;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: k */
    public final C0727i mo244k(InterfaceC0730l interfaceC0730l, long j8, long j9, IOException iOException, int i8) {
        C0737s c0737s = (C0737s) interfaceC0730l;
        long j10 = c0737s.f2572m;
        C5872G c5872g = c0737s.f2575p;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        long mo5258C = this.f50267z.mo5258C(new C0047P(c0105y, iOException, i8, 3));
        C0727i c0727i = mo5258C == -9223372036854775807L ? C0734p.f2568r : new C0727i(0, mo5258C, false);
        this.f50250B.m122t(c0105y, c0737s.f2574o, iOException, !c0727i.m1591a());
        return c0727i;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: l */
    public final void mo162l() {
        this.f50255G.mo1596c();
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: n */
    public final void mo245n(InterfaceC0730l interfaceC0730l, long j8, long j9) {
        C0737s c0737s = (C0737s) interfaceC0730l;
        long j10 = c0737s.f2572m;
        C5872G c5872g = c0737s.f2575p;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f50267z.getClass();
        this.f50250B.m119q(c0105y, c0737s.f2574o);
        this.f50258J = (C12061c) c0737s.f2577r;
        this.f50257I = j8 - j9;
        m19066x();
        if (this.f50258J.f50875d) {
            this.f50259K.postDelayed(new RunnableC10124e(16, this), Math.max(0L, (this.f50257I + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: o */
    public final void mo65o(InterfaceC5874I interfaceC5874I) {
        this.f50256H = interfaceC5874I;
        Looper myLooper = Looper.myLooper();
        C7557r c7557r = this.f140s;
        AbstractC3489c.m6427G(c7557r);
        InterfaceC10135p interfaceC10135p = this.f50266y;
        interfaceC10135p.mo8972S(myLooper, c7557r);
        interfaceC10135p.mo8978c();
        if (this.f50261t) {
            this.f50255G = new C2967i(9);
            m19066x();
            return;
        }
        this.f50253E = this.f50263v.mo254d();
        C0734p c0734p = new C0734p("SsMediaSource");
        this.f50254F = c0734p;
        this.f50255G = c0734p;
        this.f50259K = AbstractC5617G.m9308n(null);
        m19067z();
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
        this.f50250B.m124v(c0105y, c0737s.f2574o, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i8);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: r */
    public final void mo52r(InterfaceC0037F interfaceC0037F) {
        C11888b c11888b = (C11888b) interfaceC0037F;
        for (C0324h c0324h : c11888b.f50247y) {
            c0324h.m823D(null);
        }
        c11888b.f50245w = null;
        this.f50252D.remove(interfaceC0037F);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: t */
    public final void mo53t() {
        this.f50258J = this.f50261t ? this.f50258J : null;
        this.f50253E = null;
        this.f50257I = 0L;
        C0734p c0734p = this.f50254F;
        if (c0734p != null) {
            c0734p.m1598e(null);
            this.f50254F = null;
        }
        Handler handler = this.f50259K;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f50259K = null;
        }
        this.f50266y.mo8975a();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: w */
    public final synchronized void mo54w(C4662M c4662m) {
        this.f50260L = c4662m;
    }

    /* renamed from: x */
    public final void m19066x() {
        C0096t0 c0096t0;
        int i8;
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f50252D;
            if (i9 >= arrayList.size()) {
                break;
            }
            C11888b c11888b = (C11888b) arrayList.get(i9);
            C12061c c12061c = this.f50258J;
            c11888b.f50246x = c12061c;
            C0324h[] c0324hArr = c11888b.f50247y;
            int length = c0324hArr.length;
            int i10 = 0;
            while (i10 < length) {
                C11887a c11887a = (C11887a) c0324hArr[i10].f1063q;
                C12060b[] c12060bArr = c11887a.f50232f.f50877f;
                int i11 = c11887a.f50228b;
                C12060b c12060b = c12060bArr[i11];
                int i12 = c12060b.f50866k;
                C12060b c12060b2 = c12061c.f50877f[i11];
                if (i12 == 0 || c12060b2.f50866k == 0) {
                    i8 = i9;
                    c11887a.f50233g += i12;
                } else {
                    int i13 = i12 - 1;
                    long[] jArr = c12060b.f50870o;
                    long m19222c = c12060b.m19222c(i13) + jArr[i13];
                    i8 = i9;
                    long j8 = c12060b2.f50870o[0];
                    if (m19222c <= j8) {
                        c11887a.f50233g += i12;
                    } else {
                        c11887a.f50233g = AbstractC5617G.m9290e(jArr, j8, true) + c11887a.f50233g;
                    }
                }
                c11887a.f50232f = c12061c;
                i10++;
                i9 = i8;
            }
            InterfaceC0036E interfaceC0036E = c11888b.f50245w;
            interfaceC0036E.getClass();
            interfaceC0036E.mo161v(c11888b);
            i9++;
        }
        long j9 = Long.MIN_VALUE;
        long j10 = Long.MAX_VALUE;
        for (C12060b c12060b3 : this.f50258J.f50877f) {
            if (c12060b3.f50866k > 0) {
                long[] jArr2 = c12060b3.f50870o;
                j10 = Math.min(j10, jArr2[0]);
                int i14 = c12060b3.f50866k - 1;
                j9 = Math.max(j9, c12060b3.m19222c(i14) + jArr2[i14]);
            }
        }
        if (j10 == Long.MAX_VALUE) {
            long j11 = this.f50258J.f50875d ? -9223372036854775807L : 0L;
            C12061c c12061c2 = this.f50258J;
            boolean z8 = c12061c2.f50875d;
            c0096t0 = new C0096t0(j11, 0L, 0L, 0L, true, z8, z8, c12061c2, mo63i());
        } else {
            C12061c c12061c3 = this.f50258J;
            if (c12061c3.f50875d) {
                long j12 = c12061c3.f50879h;
                if (j12 != -9223372036854775807L && j12 > 0) {
                    j10 = Math.max(j10, j9 - j12);
                }
                long j13 = j10;
                long j14 = j9 - j13;
                long m9277V = j14 - AbstractC5617G.m9277V(this.f50249A);
                if (m9277V < 5000000) {
                    m9277V = Math.min(5000000L, j14 / 2);
                }
                c0096t0 = new C0096t0(-9223372036854775807L, j14, j13, m9277V, true, true, true, this.f50258J, mo63i());
            } else {
                long j15 = c12061c3.f50878g;
                if (j15 == -9223372036854775807L) {
                    j15 = j9 - j10;
                }
                long j16 = j15;
                c0096t0 = new C0096t0(-9223372036854775807L, -9223372036854775807L, j10 + j16, j16, j10, 0L, true, false, false, this.f50258J, mo63i(), null);
            }
        }
        m170p(c0096t0);
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: y */
    public final void mo250y(InterfaceC0730l interfaceC0730l, long j8, long j9, boolean z8) {
        C0737s c0737s = (C0737s) interfaceC0730l;
        long j10 = c0737s.f2572m;
        C5872G c5872g = c0737s.f2575p;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f50267z.getClass();
        this.f50250B.m116n(c0105y, c0737s.f2574o, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    /* renamed from: z */
    public final void m19067z() {
        if (this.f50254F.m1595b()) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = this.f50262u;
        AbstractC3489c.m6428H(uri, "The uri must be set.");
        C0737s c0737s = new C0737s(this.f50253E, new C5889m(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, this.f50251C);
        this.f50254F.m1599f(c0737s, this, this.f50267z.m5261z(c0737s.f2574o));
    }
}
