package p279g2;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import org.chromium.net.UrlRequest;
import p003A2.AbstractC0057a;
import p003A2.C0029A0;
import p003A2.C0031B0;
import p003A2.C0039H;
import p003A2.C0059b;
import p003A2.C0070g0;
import p003A2.C0094s0;
import p003A2.InterfaceC0036E;
import p003A2.InterfaceC0037F;
import p003A2.InterfaceC0088p0;
import p003A2.InterfaceC0092r0;
import p008B.AbstractC0203L;
import p029D2.AbstractC0558D;
import p029D2.C0559E;
import p029D2.C0580u;
import p029D2.InterfaceC0557C;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p037E2.InterfaceC0722d;
import p038E3.C0790s;
import p055G2.C1235t;
import p055G2.InterfaceC1198E;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.AbstractC4706p0;
import p172U1.C4654G;
import p172U1.C4662M;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4673Y;
import p172U1.C4681d;
import p172U1.C4698l0;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5612B;
import p199X1.C5613C;
import p199X1.C5614D;
import p199X1.C5625h;
import p225a2.C5886j;
import p225a2.InterfaceC5874I;
import p246c3.C6483m;
import p270f2.RunnableC7125f0;
import p288h2.C7540a;
import p288h2.C7547h;
import p288h2.C7557r;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p335m2.C10128i;
import p442z0.AbstractC12295c;

/* renamed from: g2.L */
/* loaded from: classes3.dex */
public final class C7410L implements Handler.Callback, InterfaceC0036E, InterfaceC0557C, InterfaceC7453o0, InterfaceC1198E {

    /* renamed from: r0 */
    public static final long f30418r0 = AbstractC5617G.m9307m0(10000);

    /* renamed from: A */
    public final C1235t f30419A;

    /* renamed from: B */
    public final ArrayList f30420B;

    /* renamed from: C */
    public final C5612B f30421C;

    /* renamed from: D */
    public final C7464u f30422D;

    /* renamed from: E */
    public final C7419V f30423E;

    /* renamed from: F */
    public final C7435f0 f30424F;

    /* renamed from: G */
    public final C7440i f30425G;

    /* renamed from: H */
    public final long f30426H;

    /* renamed from: I */
    public final C7557r f30427I;

    /* renamed from: J */
    public final C7547h f30428J;

    /* renamed from: K */
    public final C5614D f30429K;

    /* renamed from: L */
    public final boolean f30430L;

    /* renamed from: M */
    public final C7432e f30431M;

    /* renamed from: N */
    public C7398A0 f30432N;

    /* renamed from: O */
    public C7475z0 f30433O;

    /* renamed from: P */
    public boolean f30434P;

    /* renamed from: Q */
    public boolean f30435Q;

    /* renamed from: R */
    public C7409K f30436R;

    /* renamed from: S */
    public C7451n0 f30437S;

    /* renamed from: T */
    public C0790s f30438T;

    /* renamed from: U */
    public boolean f30439U;

    /* renamed from: V */
    public boolean f30440V;

    /* renamed from: W */
    public boolean f30441W;

    /* renamed from: X */
    public boolean f30442X;

    /* renamed from: Y */
    public long f30443Y;

    /* renamed from: Z */
    public boolean f30444Z;

    /* renamed from: a0 */
    public int f30445a0;

    /* renamed from: b0 */
    public boolean f30446b0;

    /* renamed from: c0 */
    public boolean f30447c0;

    /* renamed from: d0 */
    public boolean f30448d0;

    /* renamed from: e0 */
    public boolean f30449e0;

    /* renamed from: f0 */
    public int f30450f0;

    /* renamed from: g0 */
    public C7409K f30451g0;

    /* renamed from: h0 */
    public long f30452h0;

    /* renamed from: i0 */
    public long f30453i0;

    /* renamed from: j0 */
    public int f30454j0;

    /* renamed from: k0 */
    public boolean f30455k0;

    /* renamed from: l0 */
    public C7452o f30456l0;

    /* renamed from: m */
    public final C7471x0[] f30457m;

    /* renamed from: m0 */
    public long f30458m0;

    /* renamed from: n */
    public final InterfaceC7465u0[] f30459n;

    /* renamed from: n0 */
    public C7458r f30460n0;

    /* renamed from: o */
    public final boolean[] f30461o;

    /* renamed from: o0 */
    public long f30462o0;

    /* renamed from: p */
    public final AbstractC0558D f30463p;

    /* renamed from: p0 */
    public boolean f30464p0;

    /* renamed from: q */
    public final C0559E f30465q;

    /* renamed from: q0 */
    public float f30466q0;

    /* renamed from: r */
    public final InterfaceC7413O f30467r;

    /* renamed from: s */
    public final InterfaceC0722d f30468s;

    /* renamed from: t */
    public final C5614D f30469t;

    /* renamed from: u */
    public final C6483m f30470u;

    /* renamed from: v */
    public final Looper f30471v;

    /* renamed from: w */
    public final C4704o0 f30472w;

    /* renamed from: x */
    public final C4700m0 f30473x;

    /* renamed from: y */
    public final long f30474y;

    /* renamed from: z */
    public final boolean f30475z;

    public C7410L(Context context, InterfaceC7461s0[] interfaceC7461s0Arr, InterfaceC7461s0[] interfaceC7461s0Arr2, AbstractC0558D abstractC0558D, C0559E c0559e, InterfaceC7413O interfaceC7413O, InterfaceC0722d interfaceC0722d, int i8, boolean z8, C7547h c7547h, C7398A0 c7398a0, C7440i c7440i, long j8, boolean z9, Looper looper, C5612B c5612b, C7464u c7464u, C7557r c7557r, final InterfaceC1198E interfaceC1198E) {
        Looper looper2;
        C7458r c7458r = C7458r.f30744a;
        this.f30462o0 = -9223372036854775807L;
        this.f30422D = c7464u;
        this.f30463p = abstractC0558D;
        this.f30465q = c0559e;
        this.f30467r = interfaceC7413O;
        this.f30468s = interfaceC0722d;
        this.f30445a0 = i8;
        this.f30446b0 = z8;
        this.f30432N = c7398a0;
        this.f30425G = c7440i;
        this.f30426H = j8;
        this.f30440V = z9;
        this.f30421C = c5612b;
        this.f30427I = c7557r;
        this.f30460n0 = c7458r;
        this.f30428J = c7547h;
        this.f30466q0 = 1.0f;
        this.f30433O = C7475z0.f30786b;
        this.f30458m0 = -9223372036854775807L;
        this.f30443Y = -9223372036854775807L;
        this.f30474y = interfaceC7413O.mo5957b(c7557r);
        this.f30475z = interfaceC7413O.mo5964i(c7557r);
        C4698l0 c4698l0 = AbstractC4706p0.f18442a;
        C7451n0 m12949k = C7451n0.m12949k(c0559e);
        this.f30437S = m12949k;
        this.f30438T = new C0790s(m12949k);
        this.f30459n = new InterfaceC7465u0[interfaceC7461s0Arr.length];
        this.f30461o = new boolean[interfaceC7461s0Arr.length];
        C0580u mo1375b = abstractC0558D.mo1375b();
        this.f30457m = new C7471x0[interfaceC7461s0Arr.length];
        boolean z10 = false;
        boolean z11 = false;
        for (int i9 = 0; i9 < interfaceC7461s0Arr.length; i9++) {
            interfaceC7461s0Arr[i9].mo5922r(i9, c7557r, c5612b);
            this.f30459n[i9] = interfaceC7461s0Arr[i9].mo5913E();
            this.f30459n[i9].mo5967D(mo1375b);
            InterfaceC7461s0 interfaceC7461s0 = interfaceC7461s0Arr2[i9];
            if (interfaceC7461s0 != null) {
                interfaceC7461s0.mo5922r(i9, c7557r, c5612b);
                z11 = true;
            }
            this.f30457m[i9] = new C7471x0(interfaceC7461s0Arr[i9], interfaceC7461s0Arr2[i9], i9);
        }
        this.f30430L = z11;
        this.f30419A = new C1235t(this, c5612b);
        this.f30420B = new ArrayList();
        this.f30472w = new C4704o0();
        this.f30473x = new C4700m0();
        abstractC0558D.mo1376c(this, interfaceC0722d);
        this.f30455k0 = true;
        C5614D m9237a = c5612b.m9237a(looper, null);
        this.f30429K = m9237a;
        this.f30423E = new C7419V(c7547h, m9237a, new C0070g0(14, this));
        this.f30424F = new C7435f0(this, c7547h, m9237a, c7557r);
        C6483m c6483m = new C6483m();
        this.f30470u = c6483m;
        synchronized (c6483m.f26160o) {
            try {
                if (((Looper) c6483m.f26161p) == null) {
                    if (c6483m.f26159n == 0 && ((HandlerThread) c6483m.f26162q) == null) {
                        z10 = true;
                    }
                    AbstractC3489c.m6426F(z10);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    c6483m.f26162q = handlerThread;
                    handlerThread.start();
                    c6483m.f26161p = ((HandlerThread) c6483m.f26162q).getLooper();
                }
                c6483m.f26159n++;
                looper2 = (Looper) c6483m.f26161p;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f30471v = looper2;
        C5614D m9237a2 = c5612b.m9237a(looper2, this);
        this.f30469t = m9237a2;
        this.f30431M = new C7432e(context, looper2, this);
        m9237a2.m9243c(35, new InterfaceC1198E() { // from class: g2.F
            @Override // p055G2.InterfaceC1198E
            /* renamed from: j */
            public final void mo2440j(long j9, long j10, C4711s c4711s, MediaFormat mediaFormat) {
                C7410L c7410l = C7410L.this;
                c7410l.getClass();
                interfaceC1198E.mo2440j(j9, j10, c4711s, mediaFormat);
                c7410l.mo2440j(j9, j10, c4711s, mediaFormat);
            }
        }).m9239b();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [A2.F, A2.r0, java.lang.Object] */
    /* renamed from: A */
    public static boolean m12815A(C7417T c7417t) {
        if (c7417t != null) {
            try {
                ?? r12 = c7417t.f30488a;
                if (c7417t.f30492e) {
                    for (InterfaceC0088p0 interfaceC0088p0 : c7417t.f30490c) {
                        if (interfaceC0088p0 != null) {
                            interfaceC0088p0.mo177c();
                        }
                    }
                } else {
                    r12.mo75r();
                }
                if ((!c7417t.f30492e ? 0L : r12.mo158l()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    /* renamed from: S */
    public static Pair m12816S(AbstractC4706p0 abstractC4706p0, C7409K c7409k, boolean z8, int i8, boolean z9, C4704o0 c4704o0, C4700m0 c4700m0) {
        int m12817T;
        AbstractC4706p0 abstractC4706p02 = c7409k.f30415a;
        if (abstractC4706p0.m7797p()) {
            return null;
        }
        AbstractC4706p0 abstractC4706p03 = abstractC4706p02.m7797p() ? abstractC4706p0 : abstractC4706p02;
        try {
            Pair m7794i = abstractC4706p03.m7794i(c4704o0, c4700m0, c7409k.f30416b, c7409k.f30417c);
            if (!abstractC4706p0.equals(abstractC4706p03)) {
                if (abstractC4706p0.mo37b(m7794i.first) == -1) {
                    if (!z8 || (m12817T = m12817T(c4704o0, c4700m0, i8, z9, m7794i.first, abstractC4706p03, abstractC4706p0)) == -1) {
                        return null;
                    }
                    return abstractC4706p0.m7794i(c4704o0, c4700m0, m12817T, -9223372036854775807L);
                }
                if (abstractC4706p03.mo7793g(m7794i.first, c4700m0).f18400f && abstractC4706p03.mo40m(c4700m0.f18397c, c4704o0, 0L).f18439n == abstractC4706p03.mo37b(m7794i.first)) {
                    return abstractC4706p0.m7794i(c4704o0, c4700m0, abstractC4706p0.mo7793g(m7794i.first, c4700m0).f18397c, c7409k.f30417c);
                }
            }
            return m7794i;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* renamed from: T */
    public static int m12817T(C4704o0 c4704o0, C4700m0 c4700m0, int i8, boolean z8, Object obj, AbstractC4706p0 abstractC4706p0, AbstractC4706p0 abstractC4706p02) {
        C4704o0 c4704o02 = c4704o0;
        AbstractC4706p0 abstractC4706p03 = abstractC4706p0;
        Object obj2 = abstractC4706p03.mo40m(abstractC4706p03.mo7793g(obj, c4700m0).f18397c, c4704o0, 0L).f18426a;
        for (int i9 = 0; i9 < abstractC4706p02.mo42o(); i9++) {
            if (abstractC4706p02.mo40m(i9, c4704o0, 0L).f18426a.equals(obj2)) {
                return i9;
            }
        }
        int mo37b = abstractC4706p03.mo37b(obj);
        int mo41h = abstractC4706p03.mo41h();
        int i10 = 0;
        int i11 = -1;
        while (i10 < mo41h && i11 == -1) {
            AbstractC4706p0 abstractC4706p04 = abstractC4706p03;
            int m7792d = abstractC4706p04.m7792d(mo37b, c4700m0, c4704o02, i8, z8);
            if (m7792d == -1) {
                break;
            }
            i11 = abstractC4706p02.mo37b(abstractC4706p04.mo39l(m7792d));
            i10++;
            abstractC4706p03 = abstractC4706p04;
            mo37b = m7792d;
            c4704o02 = c4704o0;
        }
        if (i11 == -1) {
            return -1;
        }
        return abstractC4706p02.mo38f(i11, c4700m0, false).f18397c;
    }

    /* renamed from: A0 */
    public final void m12818A0(AbstractC4706p0 abstractC4706p0, C0039H c0039h, AbstractC4706p0 abstractC4706p02, C0039H c0039h2, long j8, boolean z8) {
        if (!m12875r0(abstractC4706p0, c0039h)) {
            C4673Y c4673y = c0039h.m85b() ? C4673Y.f18255d : this.f30437S.f30697o;
            C1235t c1235t = this.f30419A;
            if (c1235t.mo1758k().equals(c4673y)) {
                return;
            }
            this.f30469t.m9246g(16);
            c1235t.mo1756g(c4673y);
            m12887y(this.f30437S.f30697o, c4673y.f18258a, false, false);
            return;
        }
        Object obj = c0039h.f77a;
        C4700m0 c4700m0 = this.f30473x;
        int i8 = abstractC4706p0.mo7793g(obj, c4700m0).f18397c;
        C4704o0 c4704o0 = this.f30472w;
        abstractC4706p0.m7796n(i8, c4704o0);
        C4654G c4654g = c4704o0.f18435j;
        C7440i c7440i = this.f30425G;
        c7440i.getClass();
        c7440i.f30628c = AbstractC5617G.m9277V(c4654g.f18057a);
        c7440i.f30631f = AbstractC5617G.m9277V(c4654g.f18058b);
        c7440i.f30632g = AbstractC5617G.m9277V(c4654g.f18059c);
        float f8 = c4654g.f18060d;
        if (f8 == -3.4028235E38f) {
            f8 = 0.97f;
        }
        c7440i.f30635j = f8;
        float f9 = c4654g.f18061e;
        if (f9 == -3.4028235E38f) {
            f9 = 1.03f;
        }
        c7440i.f30634i = f9;
        if (f8 == 1.0f && f9 == 1.0f) {
            c7440i.f30628c = -9223372036854775807L;
        }
        c7440i.m12939a();
        if (j8 != -9223372036854775807L) {
            c7440i.f30629d = m12864m(abstractC4706p0, obj, j8);
            c7440i.m12939a();
            return;
        }
        if (!Objects.equals(!abstractC4706p02.m7797p() ? abstractC4706p02.mo40m(abstractC4706p02.mo7793g(c0039h2.f77a, c4700m0).f18397c, c4704o0, 0L).f18426a : null, c4704o0.f18426a) || z8) {
            c7440i.f30629d = -9223372036854775807L;
            c7440i.m12939a();
        }
    }

    /* renamed from: B */
    public final boolean m12819B(int i8, C0039H c0039h) {
        C7419V c7419v = this.f30423E;
        C7417T c7417t = c7419v.f30524k;
        if (c7417t != null && c7417t.f30494g.f30504a.equals(c0039h)) {
            C7471x0 c7471x0 = this.f30457m[i8];
            C7417T c7417t2 = c7419v.f30524k;
            int i9 = c7471x0.f30774d;
            boolean z8 = (i9 == 2 || i9 == 4) && c7471x0.m12978c(c7417t2) == c7471x0.f30771a;
            boolean z9 = c7471x0.f30774d == 3 && c7471x0.m12978c(c7417t2) == c7471x0.f30773c;
            if (z8 || z9) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B0 */
    public final void m12820B0(boolean z8, boolean z9) {
        long j8;
        this.f30442X = z8;
        if (!z8 || z9) {
            j8 = -9223372036854775807L;
        } else {
            this.f30421C.getClass();
            j8 = SystemClock.elapsedRealtime();
        }
        this.f30443Y = j8;
    }

    /* renamed from: C */
    public final boolean m12821C() {
        C7417T c7417t = this.f30423E.f30522i;
        long j8 = c7417t.f30494g.f30508e;
        if (c7417t.f30492e) {
            return j8 == -9223372036854775807L || this.f30437S.f30701s < j8 || !m12873q0();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [A2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23, types: [A2.r0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [A2.r0, java.lang.Object] */
    /* renamed from: D */
    public final void m12822D() {
        boolean mo5958c;
        if (m12815A(this.f30423E.f30525l)) {
            C7417T c7417t = this.f30423E.f30525l;
            long m12870p = m12870p(!c7417t.f30492e ? 0L : c7417t.f30488a.mo158l());
            C7417T c7417t2 = this.f30423E.f30522i;
            long j8 = m12875r0(this.f30437S.f30683a, c7417t.f30494g.f30504a) ? this.f30425G.f30633h : -9223372036854775807L;
            C7557r c7557r = this.f30427I;
            AbstractC4706p0 abstractC4706p0 = this.f30437S.f30683a;
            float f8 = this.f30419A.mo1758k().f18258a;
            boolean z8 = this.f30437S.f30694l;
            C7412N c7412n = new C7412N(c7557r, m12870p, f8, this.f30442X, j8);
            mo5958c = this.f30467r.mo5958c(c7412n);
            C7417T c7417t3 = this.f30423E.f30522i;
            if (!mo5958c && c7417t3.f30492e && m12870p < 500000 && (this.f30474y > 0 || this.f30475z)) {
                c7417t3.f30488a.mo76s(this.f30437S.f30701s, false);
                mo5958c = this.f30467r.mo5958c(c7412n);
            }
        } else {
            mo5958c = false;
        }
        this.f30444Z = mo5958c;
        if (mo5958c) {
            C7417T c7417t4 = this.f30423E.f30525l;
            c7417t4.getClass();
            C7414P c7414p = new C7414P();
            c7414p.f30482a = this.f30452h0 - c7417t4.f30503p;
            float f9 = this.f30419A.mo1758k().f18258a;
            AbstractC3489c.m6489z(f9 > 0.0f || f9 == -3.4028235E38f);
            c7414p.f30483b = f9;
            long j9 = this.f30443Y;
            AbstractC3489c.m6489z(j9 >= 0 || j9 == -9223372036854775807L);
            c7414p.f30484c = j9;
            C7415Q c7415q = new C7415Q(c7414p);
            AbstractC3489c.m6426F(c7417t4.f30500m == null);
            c7417t4.f30488a.mo157j(c7415q);
        }
        m12882v0();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [A2.F, A2.r0, java.lang.Object] */
    /* renamed from: E */
    public final void m12823E() {
        C7419V c7419v = this.f30423E;
        c7419v.m12916l();
        C7417T c7417t = c7419v.f30526m;
        if (c7417t != null) {
            if (!c7417t.f30491d || c7417t.f30492e) {
                ?? r12 = c7417t.f30488a;
                if (r12.mo156f()) {
                    return;
                }
                if (this.f30467r.mo5961f(this.f30437S.f30683a, c7417t.f30494g.f30504a, c7417t.f30492e ? r12.mo159p() : 0L)) {
                    if (!c7417t.f30491d) {
                        C7418U c7418u = c7417t.f30494g;
                        c7417t.f30491d = true;
                        r12.mo70d(this, c7418u.f30505b);
                        return;
                    }
                    C7414P c7414p = new C7414P();
                    c7414p.f30482a = this.f30452h0 - c7417t.f30503p;
                    float f8 = this.f30419A.mo1758k().f18258a;
                    AbstractC3489c.m6489z(f8 > 0.0f || f8 == -3.4028235E38f);
                    c7414p.f30483b = f8;
                    long j8 = this.f30443Y;
                    AbstractC3489c.m6489z(j8 >= 0 || j8 == -9223372036854775807L);
                    c7414p.f30484c = j8;
                    C7415Q c7415q = new C7415Q(c7414p);
                    AbstractC3489c.m6426F(c7417t.f30500m == null);
                    r12.mo157j(c7415q);
                }
            }
        }
    }

    /* renamed from: F */
    public final void m12824F() {
        C0790s c0790s = this.f30438T;
        C7451n0 c7451n0 = this.f30437S;
        boolean z8 = c0790s.f2829b | (((C7451n0) c0790s.f2833f) != c7451n0);
        c0790s.f2829b = z8;
        c0790s.f2833f = c7451n0;
        if (z8) {
            C7402D c7402d = this.f30422D.f30760n;
            c7402d.getClass();
            c7402d.f30387w.m9245f(new RunnableC7125f0(c7402d, 2, c0790s));
            this.f30438T = new C0790s(this.f30437S);
        }
    }

    /* renamed from: G */
    public final void m12825G(int i8) {
        C7471x0 c7471x0 = this.f30457m[i8];
        try {
            C7417T c7417t = this.f30423E.f30522i;
            c7417t.getClass();
            InterfaceC7461s0 m12978c = c7471x0.m12978c(c7417t);
            m12978c.getClass();
            m12978c.mo5925w();
        } catch (IOException | RuntimeException e3) {
            int mo5918i = c7471x0.f30771a.mo5918i();
            if (mo5918i != 3 && mo5918i != 5) {
                throw e3;
            }
            C0559E c0559e = this.f30423E.f30522i.f30502o;
            AbstractC5622e.m9358e("ExoPlayerImplInternal", "Disabling track due to error: " + C4711s.m7809d(c0559e.f1947c[i8].mo146m()), e3);
            C0559E c0559e2 = new C0559E((C7469w0[]) c0559e.f1946b.clone(), (InterfaceC0583x[]) c0559e.f1947c.clone(), c0559e.f1948d, c0559e.f1949e);
            c0559e2.f1946b[i8] = null;
            c0559e2.f1947c[i8] = null;
            m12854g(i8);
            C7417T c7417t2 = this.f30423E.f30522i;
            c7417t2.m12891a(c0559e2, this.f30437S.f30701s, false, new boolean[c7417t2.f30497j.length]);
        }
    }

    /* renamed from: H */
    public final void m12826H(final int i8, final boolean z8) {
        boolean[] zArr = this.f30461o;
        if (zArr[i8] != z8) {
            zArr[i8] = z8;
            this.f30429K.m9245f(new Runnable() { // from class: g2.E
                @Override // java.lang.Runnable
                public final void run() {
                    C7410L c7410l = C7410L.this;
                    C7471x0[] c7471x0Arr = c7410l.f30457m;
                    int i9 = i8;
                    int mo5918i = c7471x0Arr[i9].f30771a.mo5918i();
                    C7547h c7547h = c7410l.f30428J;
                    C7540a m13072a0 = c7547h.m13072a0();
                    c7547h.m13073b0(m13072a0, 1033, new C7446l(m13072a0, i9, mo5918i, z8));
                }
            });
        }
    }

    /* renamed from: I */
    public final void m12827I() {
        m12883w(this.f30424F.m12932b(), true);
    }

    /* renamed from: J */
    public final void m12828J(C7407I c7407i) {
        AbstractC4706p0 m12932b;
        this.f30438T.m1800f(1);
        int i8 = c7407i.f30405a;
        C7435f0 c7435f0 = this.f30424F;
        c7435f0.getClass();
        ArrayList arrayList = c7435f0.f30596b;
        int i9 = c7407i.f30406b;
        int i10 = c7407i.f30407c;
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9 && i9 <= arrayList.size() && i10 >= 0);
        c7435f0.f30604j = c7407i.f30408d;
        if (i8 == i9 || i8 == i10) {
            m12932b = c7435f0.m12932b();
        } else {
            int min = Math.min(i8, i10);
            int max = Math.max(((i9 - i8) + i10) - 1, i9 - 1);
            int i11 = ((C7433e0) arrayList.get(min)).f30575d;
            AbstractC5617G.m9276U(arrayList, i8, i9, i10);
            while (min <= max) {
                C7433e0 c7433e0 = (C7433e0) arrayList.get(min);
                c7433e0.f30575d = i11;
                i11 += c7433e0.f30572a.f61A.f377e.mo42o();
                min++;
            }
            m12932b = c7435f0.m12932b();
        }
        m12883w(m12932b, false);
    }

    /* renamed from: K */
    public final void m12829K() {
        this.f30438T.m1800f(1);
        int i8 = 0;
        m12833O(false, false, false, true);
        this.f30467r.mo5963h(this.f30427I);
        m12865m0(this.f30437S.f30683a.m7797p() ? 4 : 2);
        C7451n0 c7451n0 = this.f30437S;
        boolean z8 = c7451n0.f30694l;
        m12888y0(this.f30431M.m12928d(c7451n0.f30687e, z8), c7451n0.f30696n, c7451n0.f30695m, z8);
        InterfaceC5874I mo1581a = this.f30468s.mo1581a();
        C7435f0 c7435f0 = this.f30424F;
        AbstractC3489c.m6426F(!c7435f0.f30605k);
        c7435f0.f30606l = mo1581a;
        while (true) {
            ArrayList arrayList = c7435f0.f30596b;
            if (i8 >= arrayList.size()) {
                c7435f0.f30605k = true;
                this.f30469t.m9247h(2);
                return;
            } else {
                C7433e0 c7433e0 = (C7433e0) arrayList.get(i8);
                c7435f0.m12935e(c7433e0);
                c7435f0.f30601g.add(c7433e0);
                i8++;
            }
        }
    }

    /* renamed from: L */
    public final void m12830L(C5625h c5625h) {
        C6483m c6483m = this.f30470u;
        C5614D c5614d = this.f30469t;
        try {
            m12833O(true, false, true, false);
            int i8 = 0;
            while (true) {
                C7471x0[] c7471x0Arr = this.f30457m;
                if (i8 >= c7471x0Arr.length) {
                    this.f30467r.mo5956a(this.f30427I);
                    C7432e c7432e = this.f30431M;
                    c7432e.f30566c = null;
                    c7432e.m12925a();
                    c7432e.m12927c(0);
                    this.f30463p.mo1378f();
                    m12865m0(1);
                    return;
                }
                this.f30459n[i8].mo5969l();
                C7471x0 c7471x0 = c7471x0Arr[i8];
                c7471x0.f30771a.mo5914a();
                c7471x0.f30775e = false;
                InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30773c;
                if (interfaceC7461s0 != null) {
                    interfaceC7461s0.mo5914a();
                    c7471x0.f30776f = false;
                }
                i8++;
            }
        } finally {
            c5614d.f22438a.removeCallbacksAndMessages(null);
            c6483m.m11240c();
            c5625h.m9377g();
        }
    }

    /* renamed from: M */
    public final void m12831M(int i8, int i9, C0094s0 c0094s0) {
        this.f30438T.m1800f(1);
        C7435f0 c7435f0 = this.f30424F;
        c7435f0.getClass();
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9 && i9 <= c7435f0.f30596b.size());
        c7435f0.f30604j = c0094s0;
        c7435f0.m12937g(i8, i9);
        m12883w(c7435f0.m12932b(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12832N() {
        int i8;
        float f8 = this.f30419A.mo1758k().f18258a;
        C7419V c7419v = this.f30423E;
        C7417T c7417t = c7419v.f30522i;
        C7417T c7417t2 = c7419v.f30523j;
        C0559E c0559e = null;
        C7417T c7417t3 = c7417t;
        boolean z8 = true;
        while (c7417t3 != null && c7417t3.f30492e) {
            C7451n0 c7451n0 = this.f30437S;
            C0559E m12900j = c7417t3.m12900j(f8, c7451n0.f30683a, c7451n0.f30694l);
            C0559E c0559e2 = c7417t3 == this.f30423E.f30522i ? m12900j : c0559e;
            C0559E c0559e3 = c7417t3.f30502o;
            if (c0559e3 != null) {
                int length = c0559e3.f1947c.length;
                InterfaceC0583x[] interfaceC0583xArr = m12900j.f1947c;
                if (length == interfaceC0583xArr.length) {
                    for (int i9 = 0; i9 < interfaceC0583xArr.length; i9++) {
                        if (m12900j.m1381a(c0559e3, i9)) {
                        }
                    }
                    if (c7417t3 == c7417t2) {
                        z8 = false;
                    }
                    c7417t3 = c7417t3.f30500m;
                    c0559e = c0559e2;
                }
            }
            if (z8) {
                C7419V c7419v2 = this.f30423E;
                C7417T c7417t4 = c7419v2.f30522i;
                boolean z9 = (c7419v2.m12919o(c7417t4) & 1) != 0;
                boolean[] zArr = new boolean[this.f30457m.length];
                c0559e2.getClass();
                long m12891a = c7417t4.m12891a(c0559e2, this.f30437S.f30701s, z9, zArr);
                C7451n0 c7451n02 = this.f30437S;
                boolean z10 = (c7451n02.f30687e == 4 || m12891a == c7451n02.f30701s) ? false : true;
                C7451n0 c7451n03 = this.f30437S;
                this.f30437S = m12889z(c7451n03.f30684b, m12891a, c7451n03.f30685c, c7451n03.f30686d, z10, 5);
                if (z10) {
                    m12835Q(m12891a);
                }
                m12852f();
                boolean[] zArr2 = new boolean[this.f30457m.length];
                int i10 = 0;
                while (true) {
                    C7471x0[] c7471x0Arr = this.f30457m;
                    if (i10 >= c7471x0Arr.length) {
                        break;
                    }
                    int m12977b = c7471x0Arr[i10].m12977b();
                    zArr2[i10] = this.f30457m[i10].m12981f();
                    C7471x0 c7471x0 = this.f30457m[i10];
                    InterfaceC0088p0 interfaceC0088p0 = c7417t4.f30490c[i10];
                    C1235t c1235t = this.f30419A;
                    long j8 = this.f30452h0;
                    boolean z11 = zArr[i10];
                    InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30771a;
                    if (C7471x0.m12974g(interfaceC7461s0)) {
                        if (interfaceC0088p0 != interfaceC7461s0.mo5923t()) {
                            c7471x0.m12976a(interfaceC7461s0, c1235t);
                        } else if (z11) {
                            interfaceC7461s0.mo5928z(j8);
                        }
                    }
                    InterfaceC7461s0 interfaceC7461s02 = c7471x0.f30773c;
                    if (interfaceC7461s02 != null && C7471x0.m12974g(interfaceC7461s02)) {
                        if (interfaceC0088p0 != interfaceC7461s02.mo5923t()) {
                            c7471x0.m12976a(interfaceC7461s02, c1235t);
                        } else if (z11) {
                            interfaceC7461s02.mo5928z(j8);
                        }
                    }
                    if (m12977b - this.f30457m[i10].m12977b() > 0) {
                        m12826H(i10, false);
                    }
                    this.f30450f0 -= m12977b - this.f30457m[i10].m12977b();
                    i10++;
                }
                m12862l(zArr2, this.f30452h0);
                c7417t4.f30495h = true;
            } else {
                this.f30423E.m12919o(c7417t3);
                if (c7417t3.f30492e) {
                    long max = Math.max(c7417t3.f30494g.f30505b, this.f30452h0 - c7417t3.f30503p);
                    if (this.f30430L && m12847c() && this.f30423E.f30524k == c7417t3) {
                        m12852f();
                    }
                    i8 = 4;
                    c7417t3.m12891a(m12900j, max, false, new boolean[c7417t3.f30497j.length]);
                    m12880u(true);
                    if (this.f30437S.f30687e == i8) {
                        m12822D();
                        m12890z0();
                        this.f30469t.m9247h(2);
                        return;
                    }
                    return;
                }
            }
            i8 = 4;
            m12880u(true);
            if (this.f30437S.f30687e == i8) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00bf  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12833O(boolean z8, boolean z9, boolean z10, boolean z11) {
        long j8;
        long j9;
        long j10;
        boolean z12;
        AbstractC4706p0 abstractC4706p0;
        C0039H c0039h;
        AbstractC4706p0 abstractC4706p02;
        List list;
        this.f30469t.m9246g(2);
        this.f30435Q = false;
        this.f30436R = null;
        this.f30456l0 = null;
        m12820B0(false, true);
        C1235t c1235t = this.f30419A;
        c1235t.f4280n = false;
        C7400B0 c7400b0 = (C7400B0) c1235t.f4281o;
        if (c7400b0.f30324o) {
            c7400b0.m12777a(c7400b0.mo1742P());
            c7400b0.f30324o = false;
        }
        this.f30452h0 = 1000000000000L;
        for (int i8 = 0; i8 < this.f30457m.length; i8++) {
            try {
                m12854g(i8);
            } catch (C7452o | RuntimeException e3) {
                AbstractC5622e.m9358e("ExoPlayerImplInternal", "Disable failed.", e3);
            }
        }
        this.f30462o0 = -9223372036854775807L;
        if (z8) {
            for (C7471x0 c7471x0 : this.f30457m) {
                try {
                    c7471x0.m12984j();
                } catch (RuntimeException e8) {
                    AbstractC5622e.m9358e("ExoPlayerImplInternal", "Reset failed.", e8);
                }
            }
        }
        this.f30450f0 = 0;
        C7451n0 c7451n0 = this.f30437S;
        C0039H c0039h2 = c7451n0.f30684b;
        long j11 = c7451n0.f30701s;
        if (!this.f30437S.f30684b.m85b()) {
            C7451n0 c7451n02 = this.f30437S;
            C4700m0 c4700m0 = this.f30473x;
            C0039H c0039h3 = c7451n02.f30684b;
            AbstractC4706p0 abstractC4706p03 = c7451n02.f30683a;
            if (!abstractC4706p03.m7797p() && !abstractC4706p03.mo7793g(c0039h3.f77a, c4700m0).f18400f) {
                j8 = this.f30437S.f30701s;
                if (z9) {
                    j9 = j11;
                    j10 = j8;
                    z12 = false;
                } else {
                    this.f30451g0 = null;
                    Pair m12868o = m12868o(this.f30437S.f30683a);
                    c0039h2 = (C0039H) m12868o.first;
                    j9 = ((Long) m12868o.second).longValue();
                    z12 = !c0039h2.equals(this.f30437S.f30684b);
                    j10 = -9223372036854775807L;
                }
                this.f30423E.m12906b();
                this.f30444Z = false;
                abstractC4706p0 = this.f30437S.f30683a;
                if (z10 || !(abstractC4706p0 instanceof C7459r0)) {
                    c0039h = c0039h2;
                    abstractC4706p02 = abstractC4706p0;
                } else {
                    C7459r0 c7459r0 = (C7459r0) abstractC4706p0;
                    C0094s0 c0094s0 = this.f30424F.f30604j;
                    AbstractC4706p0[] abstractC4706p0Arr = c7459r0.f30752k;
                    AbstractC4706p0[] abstractC4706p0Arr2 = new AbstractC4706p0[abstractC4706p0Arr.length];
                    for (int i9 = 0; i9 < abstractC4706p0Arr.length; i9++) {
                        abstractC4706p0Arr2[i9] = new C0029A0(abstractC4706p0Arr[i9]);
                    }
                    C7459r0 c7459r02 = new C7459r0(abstractC4706p0Arr2, c7459r0.f30753l, c0094s0);
                    if (c0039h2.f78b != -1) {
                        c7459r02.mo7793g(c0039h2.f77a, this.f30473x);
                        int i10 = this.f30473x.f18397c;
                        C4704o0 c4704o0 = this.f30472w;
                        c7459r02.mo40m(i10, c4704o0, 0L);
                        if (c4704o0.m7790a()) {
                            abstractC4706p02 = c7459r02;
                            c0039h = new C0039H(c0039h2.f80d, c0039h2.f77a);
                        }
                    }
                    c0039h = c0039h2;
                    abstractC4706p02 = c7459r02;
                }
                C7451n0 c7451n03 = this.f30437S;
                int i11 = c7451n03.f30687e;
                C7452o c7452o = !z11 ? null : c7451n03.f30688f;
                C0031B0 c0031b0 = !z12 ? C0031B0.f56d : c7451n03.f30690h;
                C0559E c0559e = !z12 ? this.f30465q : c7451n03.f30691i;
                if (z12) {
                    list = c7451n03.f30692j;
                } else {
                    C8316O c8316o = AbstractC8318Q.f35904n;
                    list = C8354n0.f35980q;
                }
                this.f30437S = new C7451n0(abstractC4706p02, c0039h, j10, j9, i11, c7452o, false, c0031b0, c0559e, list, c0039h, c7451n03.f30694l, c7451n03.f30695m, c7451n03.f30696n, c7451n03.f30697o, j9, 0L, j9, 0L, false);
                if (z10) {
                    return;
                }
                C7419V c7419v = this.f30423E;
                if (!c7419v.f30530q.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (int i12 = 0; i12 < c7419v.f30530q.size(); i12++) {
                        ((C7417T) c7419v.f30530q.get(i12)).m12899i();
                    }
                    c7419v.f30530q = arrayList;
                    c7419v.f30526m = null;
                    c7419v.m12916l();
                }
                C7435f0 c7435f0 = this.f30424F;
                HashMap hashMap = c7435f0.f30600f;
                for (C7431d0 c7431d0 : hashMap.values()) {
                    try {
                        c7431d0.f30561a.m171s(c7431d0.f30562b);
                    } catch (RuntimeException e9) {
                        AbstractC5622e.m9358e("MediaSourceList", "Failed to release child source.", e9);
                    }
                    AbstractC0057a abstractC0057a = c7431d0.f30561a;
                    C7429c0 c7429c0 = c7431d0.f30563c;
                    abstractC0057a.m173v(c7429c0);
                    c7431d0.f30561a.m172u(c7429c0);
                }
                hashMap.clear();
                c7435f0.f30601g.clear();
                c7435f0.f30605k = false;
                return;
            }
        }
        j8 = this.f30437S.f30685c;
        if (z9) {
        }
        this.f30423E.m12906b();
        this.f30444Z = false;
        abstractC4706p0 = this.f30437S.f30683a;
        if (z10) {
        }
        c0039h = c0039h2;
        abstractC4706p02 = abstractC4706p0;
        C7451n0 c7451n032 = this.f30437S;
        int i112 = c7451n032.f30687e;
        if (!z11) {
        }
        C0031B0 c0031b02 = !z12 ? C0031B0.f56d : c7451n032.f30690h;
        C0559E c0559e2 = !z12 ? this.f30465q : c7451n032.f30691i;
        if (z12) {
        }
        this.f30437S = new C7451n0(abstractC4706p02, c0039h, j10, j9, i112, c7452o, false, c0031b02, c0559e2, list, c0039h, c7451n032.f30694l, c7451n032.f30695m, c7451n032.f30696n, c7451n032.f30697o, j9, 0L, j9, 0L, false);
        if (z10) {
        }
    }

    /* renamed from: P */
    public final void m12834P() {
        C7417T c7417t = this.f30423E.f30522i;
        this.f30441W = c7417t != null && c7417t.f30494g.f30512i && this.f30440V;
    }

    /* renamed from: Q */
    public final void m12835Q(long j8) {
        C7417T c7417t = this.f30423E.f30522i;
        long j9 = j8 + (c7417t == null ? 1000000000000L : c7417t.f30503p);
        this.f30452h0 = j9;
        ((C7400B0) this.f30419A.f4281o).m12777a(j9);
        for (C7471x0 c7471x0 : this.f30457m) {
            long j10 = this.f30452h0;
            InterfaceC7461s0 m12978c = c7471x0.m12978c(c7417t);
            if (m12978c != null) {
                m12978c.mo5928z(j10);
            }
        }
        for (C7417T c7417t2 = r0.f30522i; c7417t2 != null; c7417t2 = c7417t2.f30500m) {
            for (InterfaceC0583x interfaceC0583x : c7417t2.f30502o.f1947c) {
                if (interfaceC0583x != null) {
                    interfaceC0583x.mo152s();
                }
            }
        }
    }

    /* renamed from: R */
    public final void m12836R(AbstractC4706p0 abstractC4706p0, AbstractC4706p0 abstractC4706p02) {
        if (abstractC4706p0.m7797p() && abstractC4706p02.m7797p()) {
            return;
        }
        ArrayList arrayList = this.f30420B;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            AbstractC0203L.m524y(arrayList.get(size));
            throw null;
        }
    }

    /* renamed from: U */
    public final void m12837U(long j8) {
        boolean z8;
        if (this.f30434P) {
            this.f30433O.getClass();
            z8 = true;
        } else {
            z8 = false;
        }
        long j9 = f30418r0;
        if (z8) {
            r3 = this.f30437S.f30687e != 3 ? j9 : 1000L;
            for (C7471x0 c7471x0 : this.f30457m) {
                long j10 = this.f30452h0;
                long j11 = this.f30453i0;
                InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30771a;
                long mo5921o = C7471x0.m12974g(interfaceC7461s0) ? interfaceC7461s0.mo5921o(j10, j11) : Long.MAX_VALUE;
                InterfaceC7461s0 interfaceC7461s02 = c7471x0.f30773c;
                if (interfaceC7461s02 != null && interfaceC7461s02.mo5917d() != 0) {
                    mo5921o = Math.min(mo5921o, interfaceC7461s02.mo5921o(j10, j11));
                }
                r3 = Math.min(r3, AbstractC5617G.m9307m0(mo5921o));
            }
            if (this.f30437S.m12961m()) {
                C7417T c7417t = this.f30423E.f30522i;
                if ((c7417t != null ? c7417t.f30500m : null) != null) {
                    if ((AbstractC5617G.m9277V(r3) * this.f30437S.f30697o.f18258a) + this.f30452h0 >= r1.m12895e()) {
                        r3 = Math.min(r3, j9);
                    }
                }
            }
        } else if (this.f30437S.f30687e != 3 || m12873q0()) {
            r3 = j9;
        }
        this.f30469t.f22438a.sendEmptyMessageAtTime(2, j8 + r3);
    }

    /* renamed from: V */
    public final void m12838V(boolean z8) {
        C0039H c0039h = this.f30423E.f30522i.f30494g.f30504a;
        long m12840X = m12840X(c0039h, this.f30437S.f30701s, true, false);
        if (m12840X != this.f30437S.f30701s) {
            C7451n0 c7451n0 = this.f30437S;
            this.f30437S = m12889z(c0039h, m12840X, c7451n0.f30685c, c7451n0.f30686d, z8, 5);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:25|(10:(10:27|28|29|(1:94)(3:35|(1:39)|40)|41|(1:50)|48|49|17|18)(1:98)|67|68|69|70|71|72|16|17|18)|51|52|(1:54)(1:91)|55|56|(1:58)(1:87)|59|60|(1:62)(1:85)|63|64|65|66) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0170, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0172, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0177, code lost:
    
        r5 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0174, code lost:
    
        r3 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0176, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a7 A[Catch: all -> 0x00aa, TRY_ENTER, TryCatch #6 {all -> 0x00aa, blocks: (B:14:0x00a7, B:21:0x00b4, B:23:0x00ba, B:24:0x00bd, B:27:0x00d0, B:31:0x00d6, B:35:0x00de, B:39:0x00ec, B:40:0x00f1, B:41:0x00f9, B:43:0x0109, B:48:0x0117), top: B:12:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b1  */
    /* JADX WARN: Type inference failed for: r0v32, types: [A2.F, java.lang.Object] */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12839W(C7409K c7409k, boolean z8) {
        long longValue;
        long j8;
        C0039H m12920q;
        long j9;
        boolean z9;
        boolean z10;
        C0039H c0039h;
        long j10;
        long j11;
        long j12;
        long j13;
        boolean z11;
        long m12840X;
        C7451n0 c7451n0;
        C0039H c0039h2;
        AbstractC4706p0 abstractC4706p0;
        long j14;
        C0039H c0039h3;
        long j15;
        long j16;
        C7451n0 c7451n02;
        int i8;
        int i9;
        long j17;
        C7410L c7410l = this;
        c7410l.f30438T.m1800f(z8 ? 1 : 0);
        if (c7410l.f30435Q) {
            c7410l.f30436R = c7409k;
            return;
        }
        Pair m12816S = m12816S(c7410l.f30437S.f30683a, c7409k, true, c7410l.f30445a0, c7410l.f30446b0, c7410l.f30472w, c7410l.f30473x);
        try {
            try {
                if (m12816S == null) {
                    Pair m12868o = c7410l.m12868o(c7410l.f30437S.f30683a);
                    m12920q = (C0039H) m12868o.first;
                    longValue = ((Long) m12868o.second).longValue();
                    z9 = !c7410l.f30437S.f30683a.m7797p();
                    j8 = -9223372036854775807L;
                } else {
                    Object obj = m12816S.first;
                    longValue = ((Long) m12816S.second).longValue();
                    j8 = c7409k.f30417c == -9223372036854775807L ? -9223372036854775807L : longValue;
                    m12920q = c7410l.f30423E.m12920q(c7410l.f30437S.f30683a, obj, longValue);
                    if (!m12920q.m85b()) {
                        j9 = 0;
                        z9 = c7409k.f30417c == -9223372036854775807L;
                        if (!c7410l.f30437S.f30683a.m7797p()) {
                            c7410l.f30451g0 = c7409k;
                        } else if (m12816S == null) {
                            if (c7410l.f30437S.f30687e != 1) {
                                c7410l.m12865m0(4);
                            }
                            c7410l.m12833O(false, true, false, true);
                        } else {
                            try {
                                try {
                                    if (m12920q.equals(c7410l.f30437S.f30684b)) {
                                        try {
                                            C7417T c7417t = c7410l.f30423E.f30522i;
                                            if (c7417t == null || !c7417t.f30492e || longValue == j9) {
                                                j12 = longValue;
                                            } else {
                                                ?? r02 = c7417t.f30488a;
                                                long j18 = c7410l.f30472w.f18438m;
                                                if (c7410l.f30434P && j18 != -9223372036854775807L) {
                                                    c7410l.f30433O.getClass();
                                                }
                                                j12 = r02.mo69b(longValue, c7410l.f30432N);
                                            }
                                            if (AbstractC5617G.m9307m0(j12) != AbstractC5617G.m9307m0(c7410l.f30437S.f30701s) || ((i8 = (c7451n02 = c7410l.f30437S).f30687e) != 2 && i8 != 3)) {
                                                z10 = z9;
                                                c0039h = m12920q;
                                            }
                                            j16 = c7451n02.f30701s;
                                            i9 = 2;
                                            j17 = j16;
                                            z10 = z9;
                                            c0039h3 = m12920q;
                                            j15 = j8;
                                            c7410l.f30437S = c7410l.m12889z(c0039h3, j16, j15, j17, z10, i9);
                                            return;
                                        } catch (Throwable th) {
                                            th = th;
                                            z10 = z9;
                                            c0039h = m12920q;
                                            j11 = longValue;
                                            j10 = j8;
                                            c7410l.f30437S = c7410l.m12889z(c0039h, j11, j10, j11, z10, 2);
                                            throw th;
                                        }
                                    }
                                    z10 = z9;
                                    c0039h = m12920q;
                                    j12 = longValue;
                                    c7410l.m12818A0(abstractC4706p0, c0039h2, abstractC4706p0, c7451n0.f30684b, j14, true);
                                    c0039h3 = c0039h2;
                                    j15 = j14;
                                    j16 = m12840X;
                                    i9 = 2;
                                    j17 = j16;
                                    c7410l = this;
                                    c7410l.f30437S = c7410l.m12889z(c0039h3, j16, j15, j17, z10, i9);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    c0039h = c0039h2;
                                    j10 = j14;
                                    j11 = m12840X;
                                    c7410l.f30437S = c7410l.m12889z(c0039h, j11, j10, j11, z10, 2);
                                    throw th;
                                }
                                abstractC4706p0 = c7451n0.f30683a;
                                j14 = j8;
                            } catch (Throwable th3) {
                                th = th3;
                                c0039h = c0039h2;
                                j10 = j8;
                                j11 = m12840X;
                                c7410l.f30437S = c7410l.m12889z(c0039h, j11, j10, j11, z10, 2);
                                throw th;
                            }
                            c7410l.f30435Q = c7410l.f30434P;
                            boolean z12 = c7410l.f30437S.f30687e == 4;
                            C7419V c7419v = c7410l.f30423E;
                            if (c7419v.f30522i != c7419v.f30523j) {
                                j13 = j12;
                                z11 = true;
                            } else {
                                j13 = j12;
                                z11 = false;
                            }
                            m12840X = c7410l.m12840X(c0039h, j13, z11, z12);
                            z10 |= longValue != m12840X;
                            c7451n0 = c7410l.f30437S;
                            c0039h2 = c0039h;
                        }
                        z10 = z9;
                        c0039h3 = m12920q;
                        j16 = longValue;
                        j15 = j8;
                        i9 = 2;
                        j17 = j16;
                        c7410l = this;
                        c7410l.f30437S = c7410l.m12889z(c0039h3, j16, j15, j17, z10, i9);
                        return;
                    }
                    c7410l.f30437S.f30683a.mo7793g(m12920q.f77a, c7410l.f30473x);
                    longValue = c7410l.f30473x.m7784f(m12920q.f78b) == m12920q.f79c ? c7410l.f30473x.f18401g.f18295b : 0L;
                    z9 = true;
                }
                if (!c7410l.f30437S.f30683a.m7797p()) {
                }
                z10 = z9;
                c0039h3 = m12920q;
                j16 = longValue;
                j15 = j8;
                i9 = 2;
                j17 = j16;
                c7410l = this;
                c7410l.f30437S = c7410l.m12889z(c0039h3, j16, j15, j17, z10, i9);
                return;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            z10 = z9;
            c0039h = m12920q;
        }
        j9 = 0;
    }

    /* JADX WARN: Type inference failed for: r10v10, types: [A2.F, java.lang.Object] */
    /* renamed from: X */
    public final long m12840X(C0039H c0039h, long j8, boolean z8, boolean z9) {
        C7471x0[] c7471x0Arr;
        m12881u0();
        m12820B0(false, true);
        if (z9 || this.f30437S.f30687e == 3) {
            m12865m0(2);
        }
        C7419V c7419v = this.f30423E;
        C7417T c7417t = c7419v.f30522i;
        C7417T c7417t2 = c7417t;
        while (c7417t2 != null && !c0039h.equals(c7417t2.f30494g.f30504a)) {
            c7417t2 = c7417t2.f30500m;
        }
        if (z8 || c7417t != c7417t2 || (c7417t2 != null && c7417t2.f30503p + j8 < 0)) {
            int i8 = 0;
            while (true) {
                c7471x0Arr = this.f30457m;
                if (i8 >= c7471x0Arr.length) {
                    break;
                }
                m12854g(i8);
                i8++;
            }
            this.f30462o0 = -9223372036854775807L;
            if (c7417t2 != null) {
                while (c7419v.f30522i != c7417t2) {
                    c7419v.m12905a();
                }
                c7419v.m12919o(c7417t2);
                c7417t2.f30503p = 1000000000000L;
                m12862l(new boolean[c7471x0Arr.length], c7419v.f30523j.m12895e());
                c7417t2.f30495h = true;
            }
        }
        m12852f();
        if (c7417t2 != null) {
            c7419v.m12919o(c7417t2);
            if (!c7417t2.f30492e) {
                c7417t2.f30494g = c7417t2.f30494g.m12903b(j8);
            } else if (c7417t2.f30493f) {
                ?? r10 = c7417t2.f30488a;
                j8 = r10.mo77t(j8);
                r10.mo76s(j8 - this.f30474y, this.f30475z);
            }
            m12835Q(j8);
            m12822D();
        } else {
            c7419v.m12906b();
            m12835Q(j8);
        }
        m12880u(false);
        this.f30469t.m9247h(2);
        return j8;
    }

    /* renamed from: Y */
    public final void m12841Y(C7457q0 c7457q0) {
        c7457q0.getClass();
        Looper looper = c7457q0.f30742e;
        Looper looper2 = this.f30471v;
        C5614D c5614d = this.f30469t;
        if (looper != looper2) {
            c5614d.m9243c(15, c7457q0).m9239b();
            return;
        }
        synchronized (c7457q0) {
        }
        try {
            c7457q0.f30738a.mo2614s(c7457q0.f30740c, c7457q0.f30741d);
            c7457q0.m12970a(true);
            int i8 = this.f30437S.f30687e;
            if (i8 == 3 || i8 == 2) {
                c5614d.m9247h(2);
            }
        } catch (Throwable th) {
            c7457q0.m12970a(true);
            throw th;
        }
    }

    /* renamed from: Z */
    public final void m12842Z(C7457q0 c7457q0) {
        Looper looper = c7457q0.f30742e;
        if (looper.getThread().isAlive()) {
            this.f30421C.m9237a(looper, null).m9245f(new RunnableC7125f0(this, 3, c7457q0));
        } else {
            AbstractC5622e.m9364k("TAG", "Trying to send message on a dead thread.");
            c7457q0.m12970a(false);
        }
    }

    /* renamed from: a */
    public final void m12843a(C7406H c7406h, int i8) {
        this.f30438T.m1800f(1);
        C7435f0 c7435f0 = this.f30424F;
        if (i8 == -1) {
            i8 = c7435f0.f30596b.size();
        }
        m12883w(c7435f0.m12931a(i8, c7406h.f30401a, c7406h.f30402b), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
    
        if (r7.f18308a == 1) goto L17;
     */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12844a0(C4681d c4681d, boolean z8) {
        int i8;
        this.f30463p.mo1379h(c4681d);
        if (!z8) {
            c4681d = null;
        }
        C7432e c7432e = this.f30431M;
        if (!Objects.equals(c7432e.f30567d, c4681d)) {
            c7432e.f30567d = c4681d;
            if (c4681d != null) {
                i8 = 3;
                int i9 = c4681d.f18310c;
                switch (i9) {
                    case 0:
                        AbstractC5622e.m9364k("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        i8 = 1;
                        break;
                    case 1:
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        i8 = 1;
                        break;
                    case 2:
                    case 4:
                        i8 = 2;
                        break;
                    case 3:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        break;
                    case 11:
                        break;
                    case AbstractC12295c.f51960e /* 15 */:
                    default:
                        AbstractC4069E1.m7235u("Unidentified audio usage: ", i9, "AudioFocusManager");
                        break;
                    case 16:
                        i8 = 4;
                        break;
                }
                c7432e.f30569f = i8;
                AbstractC3489c.m6488y("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i8 != 1 || i8 == 0);
            }
            i8 = 0;
            c7432e.f30569f = i8;
            AbstractC3489c.m6488y("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i8 != 1 || i8 == 0);
        }
        C7451n0 c7451n0 = this.f30437S;
        boolean z9 = c7451n0.f30694l;
        m12888y0(c7432e.m12928d(c7451n0.f30687e, z9), c7451n0.f30696n, c7451n0.f30695m, z9);
    }

    /* renamed from: b */
    public final void m12845b() {
        for (C7471x0 c7471x0 : this.f30457m) {
            C7475z0 c7475z0 = this.f30434P ? this.f30433O : null;
            c7471x0.f30771a.mo2614s(18, c7475z0);
            InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30773c;
            if (interfaceC7461s0 != null) {
                interfaceC7461s0.mo2614s(18, c7475z0);
            }
        }
    }

    /* renamed from: b0 */
    public final void m12846b0(boolean z8, C5625h c5625h) {
        if (this.f30447c0 != z8) {
            this.f30447c0 = z8;
            if (!z8) {
                for (C7471x0 c7471x0 : this.f30457m) {
                    c7471x0.m12984j();
                }
            }
        }
        if (c5625h != null) {
            c5625h.m9377g();
        }
    }

    /* renamed from: c */
    public final boolean m12847c() {
        if (!this.f30430L) {
            return false;
        }
        for (C7471x0 c7471x0 : this.f30457m) {
            if (c7471x0.m12980e()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c0 */
    public final void m12848c0(C7406H c7406h) {
        this.f30438T.m1800f(1);
        int i8 = c7406h.f30403c;
        ArrayList arrayList = c7406h.f30401a;
        C0094s0 c0094s0 = c7406h.f30402b;
        if (i8 != -1) {
            this.f30451g0 = new C7409K(new C7459r0(arrayList, c0094s0), c7406h.f30403c, c7406h.f30404d);
        }
        C7435f0 c7435f0 = this.f30424F;
        ArrayList arrayList2 = c7435f0.f30596b;
        c7435f0.m12937g(0, arrayList2.size());
        m12883w(c7435f0.m12931a(arrayList2.size(), arrayList, c0094s0), false);
    }

    @Override // p029D2.InterfaceC0557C
    /* renamed from: d */
    public final void mo1373d() {
        this.f30469t.m9247h(10);
    }

    /* renamed from: d0 */
    public final void m12849d0(boolean z8) {
        this.f30440V = z8;
        m12834P();
        if (this.f30441W) {
            C7419V c7419v = this.f30423E;
            if (c7419v.f30523j != c7419v.f30522i) {
                m12838V(true);
                m12880u(false);
            }
        }
    }

    /* renamed from: e */
    public final void m12850e() {
        m12832N();
        m12838V(true);
    }

    /* renamed from: e0 */
    public final void m12851e0(C4673Y c4673y) {
        this.f30469t.m9246g(16);
        C1235t c1235t = this.f30419A;
        c1235t.mo1756g(c4673y);
        C4673Y mo1758k = c1235t.mo1758k();
        m12887y(mo1758k, mo1758k.f18258a, true, true);
    }

    /* renamed from: f */
    public final void m12852f() {
        InterfaceC7461s0 interfaceC7461s0;
        if (this.f30430L && m12847c()) {
            for (C7471x0 c7471x0 : this.f30457m) {
                int m12977b = c7471x0.m12977b();
                if (c7471x0.m12980e()) {
                    int i8 = c7471x0.f30774d;
                    boolean z8 = i8 == 4 || i8 == 2;
                    int i9 = i8 != 4 ? 0 : 1;
                    if (z8) {
                        interfaceC7461s0 = c7471x0.f30771a;
                    } else {
                        interfaceC7461s0 = c7471x0.f30773c;
                        interfaceC7461s0.getClass();
                    }
                    c7471x0.m12976a(interfaceC7461s0, this.f30419A);
                    c7471x0.m12982h(z8);
                    c7471x0.f30774d = i9;
                }
                this.f30450f0 -= m12977b - c7471x0.m12977b();
            }
            this.f30462o0 = -9223372036854775807L;
        }
    }

    /* renamed from: f0 */
    public final void m12853f0(C7458r c7458r) {
        this.f30460n0 = c7458r;
        AbstractC4706p0 abstractC4706p0 = this.f30437S.f30683a;
        C7419V c7419v = this.f30423E;
        c7419v.getClass();
        c7458r.getClass();
        if (c7419v.f30530q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < c7419v.f30530q.size(); i8++) {
            ((C7417T) c7419v.f30530q.get(i8)).m12899i();
        }
        c7419v.f30530q = arrayList;
        c7419v.f30526m = null;
        c7419v.m12916l();
    }

    /* renamed from: g */
    public final void m12854g(int i8) {
        C7471x0[] c7471x0Arr = this.f30457m;
        int m12977b = c7471x0Arr[i8].m12977b();
        C7471x0 c7471x0 = c7471x0Arr[i8];
        InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30771a;
        C1235t c1235t = this.f30419A;
        c7471x0.m12976a(interfaceC7461s0, c1235t);
        InterfaceC7461s0 interfaceC7461s02 = c7471x0.f30773c;
        if (interfaceC7461s02 != null) {
            boolean z8 = (interfaceC7461s02.mo5917d() != 0) && c7471x0.f30774d != 3;
            c7471x0.m12976a(interfaceC7461s02, c1235t);
            c7471x0.m12982h(false);
            if (z8) {
                interfaceC7461s02.getClass();
                interfaceC7461s02.mo2614s(17, c7471x0.f30771a);
            }
        }
        c7471x0.f30774d = 0;
        m12826H(i8, false);
        this.f30450f0 -= m12977b;
    }

    /* renamed from: g0 */
    public final void m12855g0(int i8) {
        this.f30445a0 = i8;
        AbstractC4706p0 abstractC4706p0 = this.f30437S.f30683a;
        C7419V c7419v = this.f30423E;
        c7419v.f30520g = i8;
        int m12922s = c7419v.m12922s(abstractC4706p0);
        if ((m12922s & 1) != 0) {
            m12838V(true);
        } else if ((m12922s & 2) != 0) {
            m12852f();
        }
        m12880u(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x0389, code lost:
    
        if (p279g2.C7471x0.m12974g(r15) == false) goto L212;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0220  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r2v106, types: [A2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [A2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v32, types: [A2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v49, types: [A2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v105, types: [A2.F, java.lang.Object] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12856h() {
        int i8;
        ?? r15;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean mo5959d;
        boolean z11;
        C7451n0 c7451n0;
        int i9;
        boolean z12;
        boolean z13;
        long j8;
        C7417T c7417t;
        C7417T c7417t2;
        C7417T c7417t3;
        boolean z14;
        C7419V c7419v;
        C7417T c7417t4;
        C7417T c7417t5;
        C7417T m12905a;
        boolean z15;
        boolean m12847c;
        C7471x0[] c7471x0Arr;
        int i10;
        C7471x0[] c7471x0Arr2;
        boolean z16;
        int i11;
        boolean z17;
        int i12;
        C7419V c7419v2;
        C7417T c7417t6;
        C7417T c7417t7;
        C7417T c7417t8;
        int i13;
        this.f30421C.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.f30469t.m9246g(2);
        long j9 = -9223372036854775807L;
        if (this.f30437S.f30683a.m7797p() || !this.f30424F.f30605k) {
            i8 = 3;
            r15 = 0;
        } else {
            this.f30423E.m12918n(this.f30452h0);
            C7419V c7419v3 = this.f30423E;
            C7417T c7417t9 = c7419v3.f30525l;
            if (c7417t9 == null || (!c7417t9.f30494g.f30513j && c7417t9.m12897g() && c7419v3.f30525l.f30494g.f30508e != -9223372036854775807L && c7419v3.f30527n < 100)) {
                C7419V c7419v4 = this.f30423E;
                long j10 = this.f30452h0;
                C7451n0 c7451n02 = this.f30437S;
                C7417T c7417t10 = c7419v4.f30525l;
                C7418U m12909e = c7417t10 == null ? c7419v4.m12909e(c7451n02.f30683a, c7451n02.f30684b, c7451n02.f30685c, c7451n02.f30701s) : c7419v4.m12908d(c7451n02.f30683a, c7417t10, j10);
                if (m12909e != null) {
                    C7419V c7419v5 = this.f30423E;
                    C7417T c7417t11 = c7419v5.f30525l;
                    long j11 = c7417t11 == null ? 1000000000000L : (c7417t11.f30503p + c7417t11.f30494g.f30508e) - m12909e.f30505b;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= c7419v5.f30530q.size()) {
                            j8 = j9;
                            c7417t = null;
                            break;
                        }
                        C7418U c7418u = ((C7417T) c7419v5.f30530q.get(i14)).f30494g;
                        long j12 = c7418u.f30508e;
                        j8 = j9;
                        if ((j12 == j9 || j12 == m12909e.f30508e) && c7418u.f30505b == m12909e.f30505b && c7418u.f30504a.equals(m12909e.f30504a)) {
                            c7417t = (C7417T) c7419v5.f30530q.remove(i14);
                            break;
                        } else {
                            i14++;
                            j9 = j8;
                        }
                    }
                    if (c7417t == null) {
                        C7410L c7410l = (C7410L) c7419v5.f30518e.f232n;
                        C0723e mo5962g = c7410l.f30467r.mo5962g();
                        c7410l.f30460n0.getClass();
                        c7417t = new C7417T(c7410l.f30459n, j11, c7410l.f30463p, mo5962g, c7410l.f30424F, m12909e, c7410l.f30465q);
                    } else {
                        c7417t.f30494g = m12909e;
                        c7417t.f30503p = j11;
                    }
                    C7417T c7417t12 = c7419v5.f30525l;
                    if (c7417t12 == null) {
                        c7419v5.f30522i = c7417t;
                        c7419v5.f30523j = c7417t;
                        c7419v5.f30524k = c7417t;
                    } else if (c7417t != c7417t12.f30500m) {
                        c7417t12.m12892b();
                        c7417t12.f30500m = c7417t;
                        c7417t12.m12893c();
                    }
                    c7419v5.f30528o = null;
                    c7419v5.f30525l = c7417t;
                    c7419v5.f30527n++;
                    c7419v5.m12917m();
                    if (!c7417t.f30491d) {
                        long j13 = m12909e.f30505b;
                        c7417t.f30491d = true;
                        c7417t.f30488a.mo70d(this, j13);
                    } else if (c7417t.f30492e) {
                        this.f30469t.m9243c(8, c7417t.f30488a).m9239b();
                    }
                    if (this.f30423E.f30522i == c7417t) {
                        m12835Q(m12909e.f30505b);
                    }
                    m12880u(false);
                    if (this.f30444Z) {
                        m12822D();
                    } else {
                        this.f30444Z = m12815A(this.f30423E.f30525l);
                        m12882v0();
                    }
                    if (!this.f30441W && this.f30430L && !this.f30464p0 && !m12847c() && (c7417t6 = (c7419v2 = this.f30423E).f30524k) != null && c7417t6 == c7419v2.f30523j && (c7417t7 = c7417t6.f30500m) != null && c7417t7.f30492e) {
                        c7419v2.f30524k = c7417t7;
                        c7419v2.m12917m();
                        AbstractC3489c.m6427G(c7419v2.f30524k);
                        c7417t8 = c7419v2.f30524k;
                        if (c7417t8 != null) {
                            C0559E c0559e = c7417t8.f30502o;
                            int i15 = 0;
                            while (true) {
                                C7471x0[] c7471x0Arr3 = this.f30457m;
                                if (i15 >= c7471x0Arr3.length) {
                                    break;
                                }
                                if (c0559e.m1382b(i15)) {
                                    C7471x0 c7471x0 = c7471x0Arr3[i15];
                                    if (c7471x0.f30773c != null && !c7471x0.m12980e()) {
                                        C7471x0 c7471x02 = c7471x0Arr3[i15];
                                        AbstractC3489c.m6426F(!c7471x02.m12980e());
                                        if (C7471x0.m12974g(c7471x02.f30771a)) {
                                            i13 = 3;
                                        } else {
                                            InterfaceC7461s0 interfaceC7461s0 = c7471x02.f30773c;
                                            i13 = (interfaceC7461s0 == null || interfaceC7461s0.mo5917d() == 0) ? 2 : 4;
                                        }
                                        c7471x02.f30774d = i13;
                                        m12858i(c7417t8, i15, false, c7417t8.m12895e());
                                    }
                                }
                                i15++;
                            }
                            if (m12847c()) {
                                this.f30462o0 = c7417t8.f30488a.mo73m();
                                if (!c7417t8.m12897g()) {
                                    c7419v2.m12919o(c7417t8);
                                    m12880u(false);
                                    m12822D();
                                }
                            }
                        }
                    }
                    C7419V c7419v6 = this.f30423E;
                    c7417t2 = c7419v6.f30523j;
                    if (c7417t2 != null) {
                        C7417T c7417t13 = c7417t2.f30500m;
                        C7471x0[] c7471x0Arr4 = this.f30457m;
                        if (c7417t13 == null || this.f30441W) {
                            if (c7417t2.f30494g.f30513j || this.f30441W) {
                                for (C7471x0 c7471x03 : c7471x0Arr4) {
                                    if (c7471x03.m12978c(c7417t2) != null) {
                                        InterfaceC7461s0 m12978c = c7471x03.m12978c(c7417t2);
                                        m12978c.getClass();
                                        if (m12978c.mo5920n()) {
                                            long j14 = c7417t2.f30494g.f30508e;
                                            long j15 = (j14 == -9223372036854775807L || j14 == Long.MIN_VALUE) ? -9223372036854775807L : j14 + c7417t2.f30503p;
                                            InterfaceC7461s0 m12978c2 = c7471x03.m12978c(c7417t2);
                                            m12978c2.getClass();
                                            C7471x0.m12975k(m12978c2, j15);
                                        }
                                    }
                                }
                            }
                        } else if (c7417t2.f30492e) {
                            int i16 = 0;
                            while (true) {
                                if (i16 < c7471x0Arr4.length) {
                                    C7471x0 c7471x04 = c7471x0Arr4[i16];
                                    if (!c7471x04.m12979d(c7417t2, c7471x04.f30771a) || !c7471x04.m12979d(c7417t2, c7471x04.f30773c)) {
                                        break;
                                    } else {
                                        i16++;
                                    }
                                } else if (!m12847c() || c7419v6.f30524k != c7419v6.f30523j) {
                                    C7417T c7417t14 = c7417t2.f30500m;
                                    if (c7417t14.f30492e || this.f30452h0 >= c7417t14.m12895e()) {
                                        C0559E c0559e2 = c7417t2.f30502o;
                                        C7417T c7417t15 = c7419v6.f30524k;
                                        C7417T c7417t16 = c7419v6.f30523j;
                                        if (c7417t15 == c7417t16) {
                                            AbstractC3489c.m6427G(c7417t16);
                                            c7419v6.f30524k = c7417t16.f30500m;
                                        }
                                        C7417T c7417t17 = c7419v6.f30523j;
                                        AbstractC3489c.m6427G(c7417t17);
                                        c7419v6.f30523j = c7417t17.f30500m;
                                        c7419v6.m12917m();
                                        C7417T c7417t18 = c7419v6.f30523j;
                                        AbstractC3489c.m6427G(c7417t18);
                                        C0559E c0559e3 = c7417t18.f30502o;
                                        AbstractC4706p0 abstractC4706p0 = this.f30437S.f30683a;
                                        m12818A0(abstractC4706p0, c7417t18.f30494g.f30504a, abstractC4706p0, c7417t2.f30494g.f30504a, -9223372036854775807L, false);
                                        if (c7417t18.f30492e && (((z17 = this.f30430L) && this.f30462o0 != j8) || c7417t18.f30488a.mo73m() != j8)) {
                                            this.f30462o0 = j8;
                                            boolean z18 = z17 && !this.f30464p0;
                                            if (z18) {
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= c7471x0Arr4.length) {
                                                        break;
                                                    }
                                                    if (c0559e3.m1382b(i17) && c7471x0Arr4[i17].f30771a.mo5918i() != -2) {
                                                        InterfaceC0583x[] interfaceC0583xArr = c0559e3.f1947c;
                                                        if (!AbstractC4668T.m7726a(interfaceC0583xArr[i17].mo146m().f18564n, interfaceC0583xArr[i17].mo146m().f18561k) && !c7471x0Arr4[i17].m12980e()) {
                                                            z18 = false;
                                                            break;
                                                        }
                                                    }
                                                    i17++;
                                                }
                                            }
                                            if (!z18) {
                                                long m12895e = c7417t18.m12895e();
                                                for (C7471x0 c7471x05 : c7471x0Arr4) {
                                                    InterfaceC7461s0 interfaceC7461s02 = c7471x05.f30771a;
                                                    if (C7471x0.m12974g(interfaceC7461s02) && (i12 = c7471x05.f30774d) != 4 && i12 != 2) {
                                                        C7471x0.m12975k(interfaceC7461s02, m12895e);
                                                    }
                                                    InterfaceC7461s0 interfaceC7461s03 = c7471x05.f30773c;
                                                    if (interfaceC7461s03 != null) {
                                                        if ((interfaceC7461s03.mo5917d() != 0) && c7471x05.f30774d != 3) {
                                                            C7471x0.m12975k(interfaceC7461s03, m12895e);
                                                        }
                                                    }
                                                }
                                                if (!c7417t18.m12897g()) {
                                                    c7419v6.m12919o(c7417t18);
                                                    m12880u(false);
                                                    m12822D();
                                                }
                                            }
                                        }
                                        int length = c7471x0Arr4.length;
                                        int i18 = 0;
                                        while (i18 < length) {
                                            C7471x0 c7471x06 = c7471x0Arr4[i18];
                                            long m12895e2 = c7417t18.m12895e();
                                            int i19 = c7471x06.f30772b;
                                            boolean m1382b = c0559e2.m1382b(i19);
                                            boolean m1382b2 = c0559e3.m1382b(i19);
                                            InterfaceC7461s0 interfaceC7461s04 = c7471x06.f30771a;
                                            InterfaceC7461s0 interfaceC7461s05 = c7471x06.f30773c;
                                            int i20 = length;
                                            if (interfaceC7461s05 != null) {
                                                int i21 = c7471x06.f30774d;
                                                i11 = i18;
                                                if (i21 != 3) {
                                                    if (i21 == 0) {
                                                    }
                                                    if (!m1382b && !interfaceC7461s05.mo5910A()) {
                                                        boolean z19 = interfaceC7461s04.mo5918i() == -2;
                                                        C7469w0 c7469w0 = c0559e2.f1946b[i19];
                                                        C7469w0 c7469w02 = c0559e3.f1946b[i19];
                                                        if (!m1382b2 || !Objects.equals(c7469w02, c7469w0) || z19 || c7471x06.m12980e()) {
                                                            C7471x0.m12975k(interfaceC7461s05, m12895e2);
                                                        }
                                                    }
                                                    i18 = i11 + 1;
                                                    length = i20;
                                                }
                                            } else {
                                                i11 = i18;
                                            }
                                            interfaceC7461s05 = interfaceC7461s04;
                                            if (!m1382b) {
                                            }
                                            i18 = i11 + 1;
                                            length = i20;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C7419V c7419v7 = this.f30423E;
                    c7417t3 = c7419v7.f30523j;
                    if (c7417t3 == null && c7419v7.f30522i != c7417t3 && !c7417t3.f30495h) {
                        C0559E c0559e4 = c7417t3.f30502o;
                        int i22 = 0;
                        boolean z20 = true;
                        while (true) {
                            c7471x0Arr2 = this.f30457m;
                            if (i22 >= c7471x0Arr2.length) {
                                break;
                            }
                            int m12977b = c7471x0Arr2[i22].m12977b();
                            C7471x0 c7471x07 = c7471x0Arr2[i22];
                            InterfaceC7461s0 interfaceC7461s06 = c7471x07.f30771a;
                            C1235t c1235t = this.f30419A;
                            int m12983i = c7471x07.m12983i(interfaceC7461s06, c7417t3, c0559e4, c1235t);
                            int m12983i2 = c7471x07.m12983i(c7471x07.f30773c, c7417t3, c0559e4, c1235t);
                            if (m12983i == 1) {
                                m12983i = m12983i2;
                            }
                            if ((m12983i & 2) != 0 && (z16 = this.f30449e0) && z16) {
                                this.f30449e0 = false;
                                if (this.f30437S.f30698p) {
                                    this.f30469t.m9247h(2);
                                }
                            }
                            this.f30450f0 -= m12977b - c7471x0Arr2[i22].m12977b();
                            z20 &= (m12983i & 1) != 0;
                            i22++;
                        }
                        if (z20) {
                            for (int i23 = 0; i23 < c7471x0Arr2.length; i23++) {
                                if (c0559e4.m1382b(i23)) {
                                    if (!(c7471x0Arr2[i23].m12978c(c7417t3) != null)) {
                                        m12858i(c7417t3, i23, false, c7417t3.m12895e());
                                    }
                                }
                            }
                        }
                        if (z20) {
                            c7419v7.f30523j.f30495h = true;
                        }
                    }
                    z14 = false;
                    while (m12873q0() && !this.f30441W && (c7417t4 = (c7419v = this.f30423E).f30522i) != null && (c7417t5 = c7417t4.f30500m) != null && this.f30452h0 >= c7417t5.m12895e() && c7417t5.f30495h) {
                        if (z14) {
                            m12824F();
                        }
                        this.f30464p0 = false;
                        m12905a = c7419v.m12905a();
                        m12905a.getClass();
                        if (this.f30437S.f30684b.f77a.equals(m12905a.f30494g.f30504a.f77a)) {
                            C0039H c0039h = this.f30437S.f30684b;
                            if (c0039h.f78b == -1) {
                                C0039H c0039h2 = m12905a.f30494g.f30504a;
                                if (c0039h2.f78b == -1 && c0039h.f81e != c0039h2.f81e) {
                                    z15 = true;
                                    C7418U c7418u2 = m12905a.f30494g;
                                    C0039H c0039h3 = c7418u2.f30504a;
                                    long j16 = c7418u2.f30505b;
                                    this.f30437S = m12889z(c0039h3, j16, c7418u2.f30506c, j16, !z15, 0);
                                    m12834P();
                                    m12890z0();
                                    m12847c = m12847c();
                                    c7471x0Arr = this.f30457m;
                                    if (m12847c && m12905a == c7419v.f30524k) {
                                        for (C7471x0 c7471x08 : c7471x0Arr) {
                                            int i24 = c7471x08.f30774d;
                                            if (i24 == 3 || i24 == 4) {
                                                boolean z21 = i24 == 4;
                                                InterfaceC7461s0 interfaceC7461s07 = c7471x08.f30771a;
                                                InterfaceC7461s0 interfaceC7461s08 = c7471x08.f30773c;
                                                if (z21) {
                                                    interfaceC7461s08.getClass();
                                                    interfaceC7461s08.mo2614s(17, interfaceC7461s07);
                                                } else {
                                                    interfaceC7461s08.getClass();
                                                    interfaceC7461s07.mo2614s(17, interfaceC7461s08);
                                                }
                                                c7471x08.f30774d = c7471x08.f30774d == 4 ? 0 : 1;
                                            } else if (i24 == 2) {
                                                c7471x08.f30774d = 0;
                                            }
                                        }
                                    }
                                    if (this.f30437S.f30687e == 3) {
                                        m12877s0();
                                    }
                                    C0559E c0559e5 = c7419v.f30522i.f30502o;
                                    for (i10 = 0; i10 < c7471x0Arr.length; i10++) {
                                        if (c0559e5.m1382b(i10)) {
                                            C7471x0 c7471x09 = c7471x0Arr[i10];
                                            InterfaceC7461s0 interfaceC7461s09 = c7471x09.f30771a;
                                            if (C7471x0.m12974g(interfaceC7461s09)) {
                                                interfaceC7461s09.mo2617u();
                                            } else {
                                                InterfaceC7461s0 interfaceC7461s010 = c7471x09.f30773c;
                                                if (interfaceC7461s010 != null) {
                                                    if (interfaceC7461s010.mo5917d() != 0) {
                                                        interfaceC7461s010.mo2617u();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    z14 = true;
                                }
                            }
                        }
                        z15 = false;
                        C7418U c7418u22 = m12905a.f30494g;
                        C0039H c0039h32 = c7418u22.f30504a;
                        long j162 = c7418u22.f30505b;
                        this.f30437S = m12889z(c0039h32, j162, c7418u22.f30506c, j162, !z15, 0);
                        m12834P();
                        m12890z0();
                        m12847c = m12847c();
                        c7471x0Arr = this.f30457m;
                        if (m12847c) {
                            while (r8 < r1) {
                            }
                        }
                        if (this.f30437S.f30687e == 3) {
                        }
                        C0559E c0559e52 = c7419v.f30522i.f30502o;
                        while (i10 < c7471x0Arr.length) {
                        }
                        z14 = true;
                    }
                    i8 = 3;
                    r15 = 0;
                    this.f30460n0.getClass();
                }
            }
            j8 = -9223372036854775807L;
            if (this.f30444Z) {
            }
            if (!this.f30441W) {
                c7419v2.f30524k = c7417t7;
                c7419v2.m12917m();
                AbstractC3489c.m6427G(c7419v2.f30524k);
                c7417t8 = c7419v2.f30524k;
                if (c7417t8 != null) {
                }
            }
            C7419V c7419v62 = this.f30423E;
            c7417t2 = c7419v62.f30523j;
            if (c7417t2 != null) {
            }
            C7419V c7419v72 = this.f30423E;
            c7417t3 = c7419v72.f30523j;
            if (c7417t3 == null) {
            }
            z14 = false;
            while (m12873q0()) {
                if (z14) {
                }
                this.f30464p0 = false;
                m12905a = c7419v.m12905a();
                m12905a.getClass();
                if (this.f30437S.f30684b.f77a.equals(m12905a.f30494g.f30504a.f77a)) {
                }
                z15 = false;
                C7418U c7418u222 = m12905a.f30494g;
                C0039H c0039h322 = c7418u222.f30504a;
                long j1622 = c7418u222.f30505b;
                this.f30437S = m12889z(c0039h322, j1622, c7418u222.f30506c, j1622, !z15, 0);
                m12834P();
                m12890z0();
                m12847c = m12847c();
                c7471x0Arr = this.f30457m;
                if (m12847c) {
                }
                if (this.f30437S.f30687e == 3) {
                }
                C0559E c0559e522 = c7419v.f30522i.f30502o;
                while (i10 < c7471x0Arr.length) {
                }
                z14 = true;
            }
            i8 = 3;
            r15 = 0;
            this.f30460n0.getClass();
        }
        int i25 = this.f30437S.f30687e;
        if (i25 == 1 || i25 == 4) {
            return;
        }
        C7417T c7417t19 = this.f30423E.f30522i;
        if (c7417t19 == null) {
            m12837U(uptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        m12890z0();
        if (c7417t19.f30492e) {
            this.f30421C.getClass();
            this.f30453i0 = AbstractC5617G.m9277V(SystemClock.elapsedRealtime());
            c7417t19.f30488a.mo76s(this.f30437S.f30701s - this.f30474y, this.f30475z);
            z8 = true;
            int i26 = 0;
            z9 = true;
            while (true) {
                C7471x0[] c7471x0Arr5 = this.f30457m;
                if (i26 >= c7471x0Arr5.length) {
                    break;
                }
                C7471x0 c7471x010 = c7471x0Arr5[i26];
                if (c7471x010.m12977b() == 0) {
                    m12826H(i26, r15);
                } else {
                    long j17 = this.f30452h0;
                    long j18 = this.f30453i0;
                    InterfaceC7461s0 interfaceC7461s011 = c7471x010.f30771a;
                    if (C7471x0.m12974g(interfaceC7461s011)) {
                        interfaceC7461s011.mo1096h(j17, j18);
                    }
                    InterfaceC7461s0 interfaceC7461s012 = c7471x010.f30773c;
                    if (interfaceC7461s012 != null) {
                        if (interfaceC7461s012.mo5917d() != 0) {
                            interfaceC7461s012.mo1096h(j17, j18);
                        }
                    }
                    if (z9) {
                        InterfaceC7461s0 interfaceC7461s013 = c7471x010.f30771a;
                        boolean mo1095f = C7471x0.m12974g(interfaceC7461s013) ? interfaceC7461s013.mo1095f() : true;
                        InterfaceC7461s0 interfaceC7461s014 = c7471x010.f30773c;
                        if (interfaceC7461s014 != null) {
                            if (interfaceC7461s014.mo5917d() != 0) {
                                mo1095f &= interfaceC7461s014.mo1095f();
                            }
                        }
                        if (mo1095f) {
                            z12 = true;
                            InterfaceC7461s0 m12978c3 = c7471x010.m12978c(c7417t19);
                            z13 = m12978c3 != null || m12978c3.mo5920n() || m12978c3.mo1094e() || m12978c3.mo1095f();
                            m12826H(i26, z13);
                            z8 = !z8 && z13;
                            if (!z13) {
                                m12825G(i26);
                            }
                            z9 = z12;
                        }
                    }
                    z12 = false;
                    InterfaceC7461s0 m12978c32 = c7471x010.m12978c(c7417t19);
                    if (m12978c32 != null) {
                    }
                    m12826H(i26, z13);
                    if (z8) {
                    }
                    if (!z13) {
                    }
                    z9 = z12;
                }
                i26++;
            }
        } else {
            c7417t19.f30488a.mo75r();
            z8 = true;
            z9 = true;
        }
        long j19 = c7417t19.f30494g.f30508e;
        boolean z22 = z9 && c7417t19.f30492e && (j19 == -9223372036854775807L || j19 <= this.f30437S.f30701s);
        if (z22 && this.f30441W) {
            this.f30441W = r15;
            int i27 = this.f30437S.f30696n;
            this.f30438T.m1800f(r15);
            m12888y0(this.f30431M.m12928d(this.f30437S.f30687e, r15), i27, 5, r15);
        }
        if (!z22 || !c7417t19.f30494g.f30513j) {
            C7451n0 c7451n03 = this.f30437S;
            if (c7451n03.f30687e == 2) {
                if (this.f30450f0 == 0) {
                    mo5959d = m12821C();
                } else if (z8) {
                    if (c7451n03.f30689g) {
                        C7419V c7419v8 = this.f30423E;
                        long j20 = m12875r0(c7451n03.f30683a, c7419v8.f30522i.f30494g.f30504a) ? this.f30425G.f30633h : -9223372036854775807L;
                        C7417T c7417t20 = c7419v8.f30525l;
                        boolean z23 = c7417t20.m12897g() && c7417t20.f30494g.f30513j;
                        boolean z24 = c7417t20.f30494g.f30504a.m85b() && !c7417t20.f30492e;
                        if (!z23 && !z24) {
                            long m12870p = m12870p(c7417t20.m12894d());
                            AbstractC4706p0 abstractC4706p02 = this.f30437S.f30683a;
                            float f8 = this.f30419A.mo1758k().f18258a;
                            boolean z25 = this.f30437S.f30694l;
                            mo5959d = this.f30467r.mo5959d(new C7412N(this.f30427I, m12870p, f8, this.f30442X, j20));
                        }
                    }
                    mo5959d = true;
                } else {
                    mo5959d = false;
                }
                if (mo5959d) {
                    m12865m0(i8);
                    this.f30456l0 = null;
                    if (m12873q0()) {
                        m12820B0(r15, r15);
                        C1235t c1235t2 = this.f30419A;
                        z10 = true;
                        c1235t2.f4280n = true;
                        ((C7400B0) c1235t2.f4281o).m12778b();
                        m12877s0();
                        if (this.f30437S.f30687e == 2) {
                            int i28 = 0;
                            while (true) {
                                C7471x0[] c7471x0Arr6 = this.f30457m;
                                if (i28 >= c7471x0Arr6.length) {
                                    break;
                                }
                                if (c7471x0Arr6[i28].m12978c(c7417t19) != null) {
                                    m12825G(i28);
                                }
                                i28++;
                            }
                            C7451n0 c7451n04 = this.f30437S;
                            if (!c7451n04.f30689g && c7451n04.f30700r < 500000 && m12815A(this.f30423E.f30525l) && m12873q0()) {
                                z11 = true;
                                if (z11) {
                                    this.f30458m0 = -9223372036854775807L;
                                } else if (this.f30458m0 == -9223372036854775807L) {
                                    this.f30421C.getClass();
                                    this.f30458m0 = SystemClock.elapsedRealtime();
                                } else {
                                    this.f30421C.getClass();
                                    if (SystemClock.elapsedRealtime() - this.f30458m0 >= 4000) {
                                        throw new IllegalStateException("Playback stuck buffering and not loading");
                                    }
                                }
                                boolean z26 = !m12873q0() && this.f30437S.f30687e == i8;
                                if (this.f30449e0 || !this.f30448d0 || !z26) {
                                    z10 = false;
                                }
                                c7451n0 = this.f30437S;
                                if (c7451n0.f30698p != z10) {
                                    this.f30437S = c7451n0.m12958i(z10);
                                }
                                this.f30448d0 = r15;
                                if (!z10 && (i9 = this.f30437S.f30687e) != 4 && (z26 || i9 == 2 || (i9 == i8 && this.f30450f0 != 0))) {
                                    m12837U(uptimeMillis);
                                }
                                Trace.endSection();
                            }
                        }
                        z11 = false;
                        if (z11) {
                        }
                        if (m12873q0()) {
                        }
                        if (this.f30449e0) {
                        }
                        z10 = false;
                        c7451n0 = this.f30437S;
                        if (c7451n0.f30698p != z10) {
                        }
                        this.f30448d0 = r15;
                        if (!z10) {
                            m12837U(uptimeMillis);
                        }
                        Trace.endSection();
                    }
                }
            }
            z10 = true;
            if (this.f30437S.f30687e == i8 && (this.f30450f0 != 0 ? !z8 : !m12821C())) {
                m12820B0(m12873q0(), r15);
                m12865m0(2);
                if (this.f30442X) {
                    for (C7417T c7417t21 = this.f30423E.f30522i; c7417t21 != null; c7417t21 = c7417t21.f30500m) {
                        for (InterfaceC0583x interfaceC0583x : c7417t21.f30502o.f1947c) {
                            if (interfaceC0583x != null) {
                                interfaceC0583x.mo154u();
                            }
                        }
                    }
                    C7440i c7440i = this.f30425G;
                    long j21 = c7440i.f30633h;
                    if (j21 != -9223372036854775807L) {
                        long j22 = j21 + c7440i.f30627b;
                        c7440i.f30633h = j22;
                        long j23 = c7440i.f30632g;
                        if (j23 != -9223372036854775807L && j22 > j23) {
                            c7440i.f30633h = j23;
                        }
                        c7440i.f30637l = -9223372036854775807L;
                    }
                }
                m12881u0();
            }
            if (this.f30437S.f30687e == 2) {
            }
            z11 = false;
            if (z11) {
            }
            if (m12873q0()) {
            }
            if (this.f30449e0) {
            }
            z10 = false;
            c7451n0 = this.f30437S;
            if (c7451n0.f30698p != z10) {
            }
            this.f30448d0 = r15;
            if (!z10) {
            }
            Trace.endSection();
        }
        m12865m0(4);
        m12881u0();
        z10 = true;
        if (this.f30437S.f30687e == 2) {
        }
        z11 = false;
        if (z11) {
        }
        if (m12873q0()) {
        }
        if (this.f30449e0) {
        }
        z10 = false;
        c7451n0 = this.f30437S;
        if (c7451n0.f30698p != z10) {
        }
        this.f30448d0 = r15;
        if (!z10) {
        }
        Trace.endSection();
    }

    /* renamed from: h0 */
    public final void m12857h0(boolean z8) {
        if (!z8) {
            this.f30435Q = false;
            this.f30469t.m9246g(37);
            C7409K c7409k = this.f30436R;
            if (c7409k != null) {
                m12839W(c7409k, false);
                this.f30436R = null;
            }
        }
        this.f30434P = z8;
        m12845b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8;
        C7417T c7417t;
        C0039H c0039h;
        C7417T c7417t2;
        try {
            switch (message.what) {
                case 1:
                    boolean z8 = message.arg1 != 0;
                    int i9 = message.arg2;
                    this.f30438T.m1800f(1);
                    m12888y0(this.f30431M.m12928d(this.f30437S.f30687e, z8), i9 >> 4, i9 & 15, z8);
                    break;
                case 2:
                    m12856h();
                    break;
                case 3:
                    m12839W((C7409K) message.obj, true);
                    break;
                case 4:
                    m12851e0((C4673Y) message.obj);
                    break;
                case 5:
                    m12860j0((C7398A0) message.obj);
                    break;
                case 6:
                    m12879t0(false, true);
                    break;
                case 7:
                    m12830L((C5625h) message.obj);
                    return true;
                case 8:
                    m12885x((InterfaceC0037F) message.obj);
                    break;
                case 9:
                    m12876s((InterfaceC0037F) message.obj);
                    break;
                case 10:
                    m12832N();
                    break;
                case 11:
                    m12855g0(message.arg1);
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    m12861k0(message.arg1 != 0);
                    break;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    m12846b0(message.arg1 != 0, (C5625h) message.obj);
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    m12841Y((C7457q0) message.obj);
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                    m12842Z((C7457q0) message.obj);
                    break;
                case 16:
                    C4673Y c4673y = (C4673Y) message.obj;
                    m12887y(c4673y, c4673y.f18258a, true, false);
                    break;
                case 17:
                    m12848c0((C7406H) message.obj);
                    break;
                case 18:
                    m12843a((C7406H) message.obj, message.arg1);
                    break;
                case 19:
                    m12828J((C7407I) message.obj);
                    break;
                case 20:
                    m12831M(message.arg1, message.arg2, (C0094s0) message.obj);
                    break;
                case 21:
                    m12863l0((C0094s0) message.obj);
                    break;
                case 22:
                    m12827I();
                    break;
                case 23:
                    m12849d0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    m12850e();
                    break;
                case 26:
                    m12832N();
                    m12838V(true);
                    break;
                case 27:
                    m12886x0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    m12853f0((C7458r) message.obj);
                    break;
                case 29:
                    m12829K();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    m12869o0(pair.first, (C5625h) pair.second);
                    break;
                case 31:
                    m12844a0((C4681d) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    m12871p0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    m12872q(message.arg1);
                    break;
                case 34:
                    m12874r();
                    break;
                case 35:
                    m12867n0((InterfaceC1198E) message.obj);
                    break;
                case 36:
                    m12857h0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.f30435Q = false;
                    C7409K c7409k = this.f30436R;
                    if (c7409k != null) {
                        m12839W(c7409k, false);
                        this.f30436R = null;
                        break;
                    }
                    break;
                case 38:
                    m12859i0((C7475z0) message.obj);
                    break;
            }
        } catch (C0059b e3) {
            m12878t(1002, e3);
        } catch (C4670V e8) {
            boolean z9 = e8.f18242m;
            int i10 = e8.f18243n;
            if (i10 == 1) {
                r4 = z9 ? 3001 : 3003;
            } else if (i10 == 4) {
                r4 = z9 ? 3002 : 3004;
            }
            m12878t(r4, e8);
        } catch (C5886j e9) {
            m12878t(e9.f23164m, e9);
        } catch (C7452o e10) {
            e = e10;
            int i11 = e.f30705v;
            C7419V c7419v = this.f30423E;
            if (i11 == 1 && (c7417t2 = c7419v.f30523j) != null && e.f30703A == null) {
                e = e.m12962c(c7417t2.f30494g.f30504a);
            }
            int i12 = e.f30705v;
            C5614D c5614d = this.f30469t;
            if (i12 == 1 && (c0039h = e.f30703A) != null && m12819B(e.f30707x, c0039h)) {
                this.f30464p0 = true;
                m12852f();
                C7417T m12912h = c7419v.m12912h();
                C7417T c7417t3 = c7419v.f30522i;
                if (c7417t3 != m12912h) {
                    while (c7417t3 != null) {
                        C7417T c7417t4 = c7417t3.f30500m;
                        if (c7417t4 == m12912h) {
                            break;
                        }
                        c7417t3 = c7417t4;
                    }
                }
                c7419v.m12919o(c7417t3);
                if (this.f30437S.f30687e != 4) {
                    m12822D();
                    c5614d.m9247h(2);
                }
            } else {
                C7452o c7452o = this.f30456l0;
                if (c7452o != null) {
                    c7452o.addSuppressed(e);
                    e = this.f30456l0;
                }
                if (e.f30705v == 1 && c7419v.f30522i != c7419v.f30523j) {
                    while (true) {
                        c7417t = c7419v.f30522i;
                        if (c7417t == c7419v.f30523j) {
                            break;
                        }
                        c7419v.m12905a();
                    }
                    AbstractC3489c.m6423C(c7417t);
                    m12824F();
                    C7418U c7418u = c7417t.f30494g;
                    C0039H c0039h2 = c7418u.f30504a;
                    long j8 = c7418u.f30505b;
                    this.f30437S = m12889z(c0039h2, j8, c7418u.f30506c, j8, true, 0);
                }
                if (e.f30704B && (this.f30456l0 == null || (i8 = e.f18252m) == 5004 || i8 == 5003)) {
                    AbstractC5622e.m9365l("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.f30456l0 == null) {
                        this.f30456l0 = e;
                    }
                    C5613C m9243c = c5614d.m9243c(25, e);
                    c5614d.getClass();
                    Message message2 = m9243c.f22436a;
                    message2.getClass();
                    c5614d.f22438a.sendMessageAtFrontOfQueue(message2);
                    m9243c.m9238a();
                } else {
                    AbstractC5622e.m9358e("ExoPlayerImplInternal", "Playback error", e);
                    m12879t0(true, false);
                    this.f30437S = this.f30437S.m12955f(e);
                }
            }
        } catch (C10128i e11) {
            m12878t(e11.f43377m, e11);
        } catch (IOException e12) {
            m12878t(2000, e12);
        } catch (RuntimeException e13) {
            C7452o c7452o2 = new C7452o(2, e13, ((e13 instanceof IllegalStateException) || (e13 instanceof IllegalArgumentException)) ? 1004 : 1000);
            AbstractC5622e.m9358e("ExoPlayerImplInternal", "Playback error", c7452o2);
            m12879t0(true, false);
            this.f30437S = this.f30437S.m12955f(c7452o2);
        }
        m12824F();
        return true;
    }

    /* renamed from: i */
    public final void m12858i(C7417T c7417t, int i8, boolean z8, long j8) {
        C7471x0 c7471x0 = this.f30457m[i8];
        if (c7471x0.m12981f()) {
            return;
        }
        boolean z9 = c7417t == this.f30423E.f30522i;
        C0559E c0559e = c7417t.f30502o;
        C7469w0 c7469w0 = c0559e.f1946b[i8];
        InterfaceC0583x interfaceC0583x = c0559e.f1947c[i8];
        boolean z10 = m12873q0() && this.f30437S.f30687e == 3;
        boolean z11 = !z8 && z10;
        this.f30450f0++;
        InterfaceC0088p0 interfaceC0088p0 = c7417t.f30490c[i8];
        long j9 = this.f30452h0;
        long j10 = c7417t.f30503p;
        C7418U c7418u = c7417t.f30494g;
        int length = interfaceC0583x != null ? interfaceC0583x.length() : 0;
        C4711s[] c4711sArr = new C4711s[length];
        for (int i9 = 0; i9 < length; i9++) {
            interfaceC0583x.getClass();
            c4711sArr[i9] = interfaceC0583x.mo138e(i9);
        }
        int i10 = c7471x0.f30774d;
        C0039H c0039h = c7418u.f30504a;
        C1235t c1235t = this.f30419A;
        if (i10 == 0 || i10 == 2 || i10 == 4) {
            c7471x0.f30775e = true;
            c7471x0.f30771a.mo5927y(c7469w0, c4711sArr, interfaceC0088p0, j9, z11, z9, j8, j10, c0039h);
            c1235t.m2625a(c7471x0.f30771a);
        } else {
            c7471x0.f30776f = true;
            InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30773c;
            interfaceC7461s0.getClass();
            interfaceC7461s0.mo5927y(c7469w0, c4711sArr, interfaceC0088p0, j9, z11, z9, j8, j10, c0039h);
            c1235t.m2625a(interfaceC7461s0);
        }
        C7405G c7405g = new C7405G(this);
        InterfaceC7461s0 m12978c = c7471x0.m12978c(c7417t);
        m12978c.getClass();
        m12978c.mo2614s(11, c7405g);
        if (z10 && z9) {
            c7471x0.m12985l();
        }
    }

    /* renamed from: i0 */
    public final void m12859i0(C7475z0 c7475z0) {
        this.f30433O = c7475z0;
        m12845b();
    }

    @Override // p055G2.InterfaceC1198E
    /* renamed from: j */
    public final void mo2440j(long j8, long j9, C4711s c4711s, MediaFormat mediaFormat) {
        if (this.f30435Q) {
            this.f30469t.m9241a(37).m9239b();
        }
    }

    /* renamed from: j0 */
    public final void m12860j0(C7398A0 c7398a0) {
        this.f30432N = c7398a0;
    }

    @Override // p003A2.InterfaceC0036E
    /* renamed from: k */
    public final void mo68k(InterfaceC0037F interfaceC0037F) {
        this.f30469t.m9243c(8, interfaceC0037F).m9239b();
    }

    /* renamed from: k0 */
    public final void m12861k0(boolean z8) {
        this.f30446b0 = z8;
        AbstractC4706p0 abstractC4706p0 = this.f30437S.f30683a;
        C7419V c7419v = this.f30423E;
        c7419v.f30521h = z8;
        int m12922s = c7419v.m12922s(abstractC4706p0);
        if ((m12922s & 1) != 0) {
            m12838V(true);
        } else if ((m12922s & 2) != 0) {
            m12852f();
        }
        m12880u(false);
    }

    /* renamed from: l */
    public final void m12862l(boolean[] zArr, long j8) {
        C7471x0[] c7471x0Arr;
        long j9;
        C7417T c7417t = this.f30423E.f30523j;
        C0559E c0559e = c7417t.f30502o;
        int i8 = 0;
        while (true) {
            c7471x0Arr = this.f30457m;
            if (i8 >= c7471x0Arr.length) {
                break;
            }
            if (!c0559e.m1382b(i8)) {
                c7471x0Arr[i8].m12984j();
            }
            i8++;
        }
        int i9 = 0;
        while (i9 < c7471x0Arr.length) {
            if (c0559e.m1382b(i9) && c7471x0Arr[i9].m12978c(c7417t) == null) {
                j9 = j8;
                m12858i(c7417t, i9, zArr[i9], j9);
            } else {
                j9 = j8;
            }
            i9++;
            j8 = j9;
        }
    }

    /* renamed from: l0 */
    public final void m12863l0(C0094s0 c0094s0) {
        this.f30438T.m1800f(1);
        C7435f0 c7435f0 = this.f30424F;
        int size = c7435f0.f30596b.size();
        if (c0094s0.f344b.length != size) {
            c0094s0 = new C0094s0(new Random(c0094s0.f343a.nextLong())).m324a(0, size);
        }
        c7435f0.f30604j = c0094s0;
        m12883w(c7435f0.m12932b(), false);
    }

    /* renamed from: m */
    public final long m12864m(AbstractC4706p0 abstractC4706p0, Object obj, long j8) {
        C4700m0 c4700m0 = this.f30473x;
        int i8 = abstractC4706p0.mo7793g(obj, c4700m0).f18397c;
        C4704o0 c4704o0 = this.f30472w;
        abstractC4706p0.m7796n(i8, c4704o0);
        if (c4704o0.f18431f != -9223372036854775807L && c4704o0.m7790a() && c4704o0.f18434i) {
            return AbstractC5617G.m9277V(AbstractC5617G.m9261F(c4704o0.f18432g) - c4704o0.f18431f) - (j8 + c4700m0.f18399e);
        }
        return -9223372036854775807L;
    }

    /* renamed from: m0 */
    public final void m12865m0(int i8) {
        C7451n0 c7451n0 = this.f30437S;
        if (c7451n0.f30687e != i8) {
            if (i8 != 2) {
                this.f30458m0 = -9223372036854775807L;
            }
            if (i8 != 3 && c7451n0.f30698p) {
                this.f30437S = c7451n0.m12958i(false);
            }
            this.f30437S = this.f30437S.m12957h(i8);
        }
    }

    /* renamed from: n */
    public final long m12866n(C7417T c7417t) {
        if (c7417t == null) {
            return 0L;
        }
        long j8 = c7417t.f30503p;
        if (!c7417t.f30492e) {
            return j8;
        }
        int i8 = 0;
        while (true) {
            C7471x0[] c7471x0Arr = this.f30457m;
            if (i8 >= c7471x0Arr.length) {
                return j8;
            }
            if (c7471x0Arr[i8].m12978c(c7417t) != null) {
                InterfaceC7461s0 m12978c = c7471x0Arr[i8].m12978c(c7417t);
                Objects.requireNonNull(m12978c);
                long mo5926x = m12978c.mo5926x();
                if (mo5926x == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                j8 = Math.max(mo5926x, j8);
            }
            i8++;
        }
    }

    /* renamed from: n0 */
    public final void m12867n0(InterfaceC1198E interfaceC1198E) {
        for (C7471x0 c7471x0 : this.f30457m) {
            InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30771a;
            if (interfaceC7461s0.mo5918i() == 2) {
                interfaceC7461s0.mo2614s(7, interfaceC1198E);
                InterfaceC7461s0 interfaceC7461s02 = c7471x0.f30773c;
                if (interfaceC7461s02 != null) {
                    interfaceC7461s02.mo2614s(7, interfaceC1198E);
                }
            }
        }
    }

    /* renamed from: o */
    public final Pair m12868o(AbstractC4706p0 abstractC4706p0) {
        if (abstractC4706p0.m7797p()) {
            return Pair.create(C7451n0.f30682u, 0L);
        }
        Pair m7794i = abstractC4706p0.m7794i(this.f30472w, this.f30473x, abstractC4706p0.mo338a(this.f30446b0), -9223372036854775807L);
        C0039H m12920q = this.f30423E.m12920q(abstractC4706p0, m7794i.first, 0L);
        long longValue = ((Long) m7794i.second).longValue();
        if (m12920q.m85b()) {
            Object obj = m12920q.f77a;
            C4700m0 c4700m0 = this.f30473x;
            abstractC4706p0.mo7793g(obj, c4700m0);
            longValue = m12920q.f79c == c4700m0.m7784f(m12920q.f78b) ? c4700m0.f18401g.f18295b : 0L;
        }
        return Pair.create(m12920q, Long.valueOf(longValue));
    }

    /* renamed from: o0 */
    public final void m12869o0(Object obj, C5625h c5625h) {
        for (C7471x0 c7471x0 : this.f30457m) {
            InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30771a;
            if (interfaceC7461s0.mo5918i() == 2) {
                int i8 = c7471x0.f30774d;
                if (i8 == 4 || i8 == 1) {
                    InterfaceC7461s0 interfaceC7461s02 = c7471x0.f30773c;
                    interfaceC7461s02.getClass();
                    interfaceC7461s02.mo2614s(1, obj);
                } else {
                    interfaceC7461s0.mo2614s(1, obj);
                }
            }
        }
        int i9 = this.f30437S.f30687e;
        if (i9 == 3 || i9 == 2) {
            this.f30469t.m9247h(2);
        }
        if (c5625h != null) {
            c5625h.m9377g();
        }
    }

    /* renamed from: p */
    public final long m12870p(long j8) {
        C7417T c7417t = this.f30423E.f30525l;
        if (c7417t == null) {
            return 0L;
        }
        return Math.max(0L, j8 - (this.f30452h0 - c7417t.f30503p));
    }

    /* renamed from: p0 */
    public final void m12871p0(float f8) {
        this.f30466q0 = f8;
        float f9 = f8 * this.f30431M.f30570g;
        for (C7471x0 c7471x0 : this.f30457m) {
            InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30771a;
            if (interfaceC7461s0.mo5918i() == 1) {
                interfaceC7461s0.mo2614s(2, Float.valueOf(f9));
                InterfaceC7461s0 interfaceC7461s02 = c7471x0.f30773c;
                if (interfaceC7461s02 != null) {
                    interfaceC7461s02.mo2614s(2, Float.valueOf(f9));
                }
            }
        }
    }

    /* renamed from: q */
    public final void m12872q(int i8) {
        C7451n0 c7451n0 = this.f30437S;
        m12888y0(i8, c7451n0.f30696n, c7451n0.f30695m, c7451n0.f30694l);
    }

    /* renamed from: q0 */
    public final boolean m12873q0() {
        C7451n0 c7451n0 = this.f30437S;
        return c7451n0.f30694l && c7451n0.f30696n == 0;
    }

    /* renamed from: r */
    public final void m12874r() {
        m12871p0(this.f30466q0);
    }

    /* renamed from: r0 */
    public final boolean m12875r0(AbstractC4706p0 abstractC4706p0, C0039H c0039h) {
        if (c0039h.m85b() || abstractC4706p0.m7797p()) {
            return false;
        }
        int i8 = abstractC4706p0.mo7793g(c0039h.f77a, this.f30473x).f18397c;
        C4704o0 c4704o0 = this.f30472w;
        abstractC4706p0.m7796n(i8, c4704o0);
        return c4704o0.m7790a() && c4704o0.f18434i && c4704o0.f18431f != -9223372036854775807L;
    }

    /* renamed from: s */
    public final void m12876s(InterfaceC0037F interfaceC0037F) {
        C7419V c7419v = this.f30423E;
        C7417T c7417t = c7419v.f30525l;
        if (c7417t != null && c7417t.f30488a == interfaceC0037F) {
            c7419v.m12918n(this.f30452h0);
            m12822D();
            return;
        }
        C7417T c7417t2 = c7419v.f30526m;
        if (c7417t2 == null || c7417t2.f30488a != interfaceC0037F) {
            return;
        }
        m12823E();
    }

    /* renamed from: s0 */
    public final void m12877s0() {
        C7417T c7417t = this.f30423E.f30522i;
        if (c7417t == null) {
            return;
        }
        C0559E c0559e = c7417t.f30502o;
        int i8 = 0;
        while (true) {
            C7471x0[] c7471x0Arr = this.f30457m;
            if (i8 >= c7471x0Arr.length) {
                return;
            }
            if (c0559e.m1382b(i8)) {
                c7471x0Arr[i8].m12985l();
            }
            i8++;
        }
    }

    /* renamed from: t */
    public final void m12878t(int i8, IOException iOException) {
        C7452o c7452o = new C7452o(0, iOException, i8);
        C7417T c7417t = this.f30423E.f30522i;
        if (c7417t != null) {
            c7452o = c7452o.m12962c(c7417t.f30494g.f30504a);
        }
        AbstractC5622e.m9358e("ExoPlayerImplInternal", "Playback error", c7452o);
        m12879t0(false, false);
        this.f30437S = this.f30437S.m12955f(c7452o);
    }

    /* renamed from: t0 */
    public final void m12879t0(boolean z8, boolean z9) {
        m12833O(z8 || !this.f30447c0, false, true, false);
        this.f30438T.m1800f(z9 ? 1 : 0);
        this.f30467r.mo5965j(this.f30427I);
        this.f30431M.m12928d(1, this.f30437S.f30694l);
        m12865m0(1);
    }

    /* renamed from: u */
    public final void m12880u(boolean z8) {
        C7417T c7417t = this.f30423E.f30525l;
        C0039H c0039h = c7417t == null ? this.f30437S.f30684b : c7417t.f30494g.f30504a;
        boolean equals = this.f30437S.f30693k.equals(c0039h);
        if (!equals) {
            this.f30437S = this.f30437S.m12952c(c0039h);
        }
        C7451n0 c7451n0 = this.f30437S;
        c7451n0.f30699q = c7417t == null ? c7451n0.f30701s : c7417t.m12894d();
        C7451n0 c7451n02 = this.f30437S;
        c7451n02.f30700r = m12870p(c7451n02.f30699q);
        if ((!equals || z8) && c7417t != null && c7417t.f30492e) {
            m12884w0(c7417t.f30501n, c7417t.f30502o);
        }
    }

    /* renamed from: u0 */
    public final void m12881u0() {
        C1235t c1235t = this.f30419A;
        c1235t.f4280n = false;
        C7400B0 c7400b0 = (C7400B0) c1235t.f4281o;
        if (c7400b0.f30324o) {
            c7400b0.m12777a(c7400b0.mo1742P());
            c7400b0.f30324o = false;
        }
        for (C7471x0 c7471x0 : this.f30457m) {
            InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30771a;
            if (C7471x0.m12974g(interfaceC7461s0) && interfaceC7461s0.mo5917d() == 2) {
                interfaceC7461s0.stop();
            }
            InterfaceC7461s0 interfaceC7461s02 = c7471x0.f30773c;
            if (interfaceC7461s02 != null && interfaceC7461s02.mo5917d() != 0 && interfaceC7461s02.mo5917d() == 2) {
                interfaceC7461s02.stop();
            }
        }
    }

    @Override // p003A2.InterfaceC0090q0
    /* renamed from: v */
    public final void mo161v(InterfaceC0092r0 interfaceC0092r0) {
        this.f30469t.m9243c(9, (InterfaceC0037F) interfaceC0092r0).m9239b();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [A2.r0, java.lang.Object] */
    /* renamed from: v0 */
    public final void m12882v0() {
        C7417T c7417t = this.f30423E.f30525l;
        boolean z8 = this.f30444Z || (c7417t != null && c7417t.f30488a.mo156f());
        C7451n0 c7451n0 = this.f30437S;
        if (z8 != c7451n0.f30689g) {
            this.f30437S = c7451n0.m12951b(z8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:207:0x020d, code lost:
    
        if (r3.m7783e(r9, r10) != 2) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x020f, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x021f, code lost:
    
        if (r3.m7786h(r5.f78b) != false) goto L96;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f6 A[Catch: all -> 0x02f2, TryCatch #1 {all -> 0x02f2, blocks: (B:127:0x02ee, B:128:0x02f6, B:130:0x02fc, B:24:0x0319, B:56:0x0325, B:58:0x032b, B:60:0x0335, B:62:0x0342, B:65:0x0345), top: B:22:0x02b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0406 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0426  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12883w(AbstractC4706p0 abstractC4706p0, boolean z8) {
        AbstractC4706p0 abstractC4706p02;
        C4704o0 c4704o0;
        C0039H c0039h;
        long j8;
        long j9;
        int i8;
        int i9;
        long m9300j;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        C0039H c0039h2;
        C0039H c0039h3;
        C4700m0 c4700m0;
        int i10;
        long j10;
        C7408J c7408j;
        int i11;
        long longValue;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        long j11;
        long j12;
        C0039H c0039h4;
        AbstractC4706p0 abstractC4706p03;
        long j13;
        int m12923t;
        C7417T c7417t;
        long j14;
        long j15;
        C7451n0 c7451n0 = this.f30437S;
        C7409K c7409k = this.f30451g0;
        C7419V c7419v = this.f30423E;
        int i12 = this.f30445a0;
        boolean z17 = this.f30446b0;
        C4704o0 c4704o02 = this.f30472w;
        C4700m0 c4700m02 = this.f30473x;
        if (abstractC4706p0.m7797p()) {
            abstractC4706p02 = abstractC4706p0;
            c7408j = new C7408J(C7451n0.f30682u, 0L, -9223372036854775807L, false, true, false);
        } else {
            C0039H c0039h5 = c7451n0.f30684b;
            Object obj = c0039h5.f77a;
            AbstractC4706p0 abstractC4706p04 = c7451n0.f30683a;
            boolean z18 = abstractC4706p04.m7797p() || abstractC4706p04.mo7793g(c0039h5.f77a, c4700m02).f18400f;
            long j16 = (c7451n0.f30684b.m85b() || z18) ? c7451n0.f30685c : c7451n0.f30701s;
            if (c7409k != null) {
                abstractC4706p02 = abstractC4706p0;
                Pair m12816S = m12816S(abstractC4706p02, c7409k, true, i12, z17, c4704o02, c4700m02);
                if (m12816S == null) {
                    i9 = abstractC4706p02.mo338a(z17);
                    longValue = j16;
                    z16 = true;
                    z14 = false;
                    z15 = false;
                } else {
                    if (c7409k.f30417c == -9223372036854775807L) {
                        i9 = abstractC4706p02.mo7793g(m12816S.first, c4700m02).f18397c;
                        longValue = j16;
                        z13 = false;
                    } else {
                        obj = m12816S.first;
                        longValue = ((Long) m12816S.second).longValue();
                        i9 = -1;
                        z13 = true;
                    }
                    z14 = c7451n0.f30687e == 4;
                    z15 = z13;
                    z16 = false;
                }
                z10 = z16;
                z9 = z14;
                z11 = z15;
                c0039h3 = c0039h5;
                j8 = 0;
                long j17 = longValue;
                c4704o0 = c4704o02;
                j9 = j17;
                i8 = -1;
            } else {
                abstractC4706p02 = abstractC4706p0;
                if (c7451n0.f30683a.m7797p()) {
                    i9 = abstractC4706p02.mo338a(z17);
                    c4704o0 = c4704o02;
                } else if (abstractC4706p02.mo37b(obj) == -1) {
                    int m12817T = m12817T(c4704o02, c4700m02, i12, z17, obj, c7451n0.f30683a, abstractC4706p02);
                    c4704o0 = c4704o02;
                    abstractC4706p02 = abstractC4706p02;
                    c4700m02 = c4700m02;
                    if (m12817T == -1) {
                        i9 = abstractC4706p02.mo338a(z17);
                        z12 = true;
                    } else {
                        i9 = m12817T;
                        z12 = false;
                    }
                    z10 = z12;
                    obj = obj;
                    c0039h2 = c0039h5;
                    j9 = j16;
                    i8 = -1;
                    j8 = 0;
                    z9 = false;
                    z11 = false;
                    c0039h3 = c0039h2;
                } else {
                    c4704o0 = c4704o02;
                    Object obj2 = obj;
                    if (j16 == -9223372036854775807L) {
                        i9 = abstractC4706p02.mo7793g(obj2, c4700m02).f18397c;
                        obj = obj2;
                    } else if (z18) {
                        c7451n0.f30683a.mo7793g(c0039h5.f77a, c4700m02);
                        C0039H c0039h6 = c0039h5;
                        j8 = 0;
                        if (c7451n0.f30683a.mo40m(c4700m02.f18397c, c4704o0, 0L).f18439n == c7451n0.f30683a.mo37b(c0039h6.f77a)) {
                            Pair m7794i = abstractC4706p02.m7794i(c4704o0, c4700m02, abstractC4706p02.mo7793g(obj2, c4700m02).f18397c, j16 + c4700m02.f18399e);
                            obj2 = m7794i.first;
                            m9300j = ((Long) m7794i.second).longValue();
                        } else {
                            m9300j = abstractC4706p02.mo7793g(obj2, c4700m02).f18398d != -9223372036854775807L ? AbstractC5617G.m9300j(j16, 0L, c4700m02.f18398d - 1) : j16;
                        }
                        obj = obj2;
                        z9 = false;
                        z10 = false;
                        z11 = true;
                        j9 = m9300j;
                        i8 = -1;
                        i9 = -1;
                        c0039h3 = c0039h6;
                    } else {
                        c0039h = c0039h5;
                        j8 = 0;
                        obj = obj2;
                        j9 = j16;
                        i8 = -1;
                        i9 = -1;
                        z9 = false;
                        z10 = false;
                        c0039h2 = c0039h;
                        z11 = false;
                        c0039h3 = c0039h2;
                    }
                }
                c0039h = c0039h5;
                j9 = j16;
                i8 = -1;
                j8 = 0;
                z9 = false;
                z10 = false;
                c0039h2 = c0039h;
                z11 = false;
                c0039h3 = c0039h2;
            }
            if (i9 != i8) {
                c4700m0 = c4700m02;
                i10 = -1;
                Pair m7794i2 = abstractC4706p02.m7794i(c4704o0, c4700m0, i9, -9223372036854775807L);
                obj = m7794i2.first;
                j9 = ((Long) m7794i2.second).longValue();
                j10 = -9223372036854775807L;
            } else {
                c4700m0 = c4700m02;
                i10 = -1;
                j10 = j9;
            }
            Object obj3 = obj;
            C0039H m12920q = c7419v.m12920q(abstractC4706p02, obj3, j9);
            int i13 = m12920q.f81e;
            boolean z19 = c0039h3.f77a.equals(obj3) && !c0039h3.m85b() && !m12920q.m85b() && (i13 == i10 || ((i11 = c0039h3.f81e) != i10 && i13 >= i11));
            C4700m0 mo7793g = abstractC4706p02.mo7793g(obj3, c4700m0);
            if (!z18 && j16 == j10 && c0039h3.f77a.equals(m12920q.f77a)) {
                if (c0039h3.m85b()) {
                    int i14 = c0039h3.f78b;
                    if (mo7793g.m7786h(i14)) {
                        int i15 = c0039h3.f79c;
                        if (mo7793g.m7783e(i14, i15) != 4) {
                        }
                    }
                }
                if (m12920q.m85b()) {
                }
            }
            boolean z20 = false;
            if (z19 || z20) {
                m12920q = c0039h3;
            }
            if (m12920q.m85b()) {
                if (m12920q.equals(c0039h3)) {
                    j9 = c7451n0.f30701s;
                } else {
                    abstractC4706p02.mo7793g(m12920q.f77a, c4700m0);
                    j9 = m12920q.f79c == c4700m0.m7784f(m12920q.f78b) ? c4700m0.f18401g.f18295b : j8;
                }
            }
            c7408j = new C7408J(m12920q, j9, j10, z9, z10, z11);
        }
        C0039H c0039h7 = c7408j.f30409a;
        long j18 = c7408j.f30411c;
        boolean z21 = c7408j.f30412d;
        long j19 = c7408j.f30410b;
        boolean z22 = (this.f30437S.f30684b.equals(c0039h7) && j19 == this.f30437S.f30701s) ? false : true;
        try {
            if (c7408j.f30413e) {
                try {
                    if (this.f30437S.f30687e != 1) {
                        m12865m0(4);
                    }
                    m12833O(false, false, false, true);
                } catch (Throwable th) {
                    th = th;
                    j11 = j18;
                    j12 = j19;
                    c0039h4 = c0039h7;
                    C7451n0 c7451n02 = this.f30437S;
                    AbstractC4706p0 abstractC4706p05 = c7451n02.f30683a;
                    C0039H c0039h8 = c7451n02.f30684b;
                    C0039H c0039h9 = c0039h4;
                    m12818A0(abstractC4706p0, c0039h9, abstractC4706p05, c0039h8, !c7408j.f30414f ? j12 : -9223372036854775807L, false);
                    if (z22) {
                    }
                    C7451n0 c7451n03 = this.f30437S;
                    Object obj4 = c7451n03.f30684b.f77a;
                    AbstractC4706p0 abstractC4706p06 = c7451n03.f30683a;
                    if (z22) {
                    }
                    abstractC4706p03 = abstractC4706p0;
                    this.f30437S = m12889z(c0039h9, j12, j11, this.f30437S.f30686d, (z22 || !z8 || abstractC4706p06.m7797p() || abstractC4706p06.mo7793g(obj4, this.f30473x).f18400f) ? false : true, abstractC4706p0.mo37b(obj4) != -1 ? 4 : 3);
                    m12834P();
                    m12836R(abstractC4706p03, this.f30437S.f30683a);
                    this.f30437S = this.f30437S.m12959j(abstractC4706p03);
                    if (!abstractC4706p03.m7797p()) {
                    }
                    m12880u(false);
                    this.f30469t.m9247h(2);
                    throw th;
                }
            }
            C7471x0[] c7471x0Arr = this.f30457m;
            int length = c7471x0Arr.length;
            int i16 = 0;
            long j20 = c0039h3;
            while (i16 < length) {
                C7471x0 c7471x0 = c7471x0Arr[i16];
                c7471x0.f30771a.mo5912C(abstractC4706p02);
                InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30773c;
                if (interfaceC7461s0 != 0) {
                    interfaceC7461s0.mo5912C(abstractC4706p02);
                }
                i16++;
                j20 = interfaceC7461s0;
            }
            try {
                if (z22) {
                    j11 = j18;
                    long j21 = j19;
                    AbstractC4706p0 abstractC4706p07 = abstractC4706p02;
                    j15 = j21;
                    if (!abstractC4706p07.m7797p()) {
                        for (C7417T c7417t2 = this.f30423E.f30522i; c7417t2 != null; c7417t2 = c7417t2.f30500m) {
                            if (c7417t2.f30494g.f30504a.equals(c0039h7)) {
                                c7417t2.f30494g = this.f30423E.m12913i(abstractC4706p07, c7417t2.f30494g);
                                c7417t2.m12901k();
                            }
                        }
                        C7419V c7419v2 = this.f30423E;
                        c0039h4 = c0039h7;
                        try {
                            j14 = m12840X(c0039h4, j21, c7419v2.f30522i != c7419v2.f30523j, z21);
                            C7451n0 c7451n04 = this.f30437S;
                            C0039H c0039h10 = c0039h4;
                            m12818A0(abstractC4706p0, c0039h10, c7451n04.f30683a, c7451n04.f30684b, !c7408j.f30414f ? j14 : -9223372036854775807L, false);
                            if (!z22 || j11 != this.f30437S.f30685c) {
                                C7451n0 c7451n05 = this.f30437S;
                                Object obj5 = c7451n05.f30684b.f77a;
                                AbstractC4706p0 abstractC4706p08 = c7451n05.f30683a;
                                this.f30437S = m12889z(c0039h10, j14, j11, this.f30437S.f30686d, (z22 || !z8 || abstractC4706p08.m7797p() || abstractC4706p08.mo7793g(obj5, this.f30473x).f18400f) ? false : true, abstractC4706p0.mo37b(obj5) != -1 ? 4 : 3);
                            }
                            m12834P();
                            m12836R(abstractC4706p0, this.f30437S.f30683a);
                            this.f30437S = this.f30437S.m12959j(abstractC4706p0);
                            if (!abstractC4706p0.m7797p()) {
                                this.f30451g0 = null;
                            }
                            m12880u(false);
                            this.f30469t.m9247h(2);
                        } catch (Throwable th2) {
                            th = th2;
                            j12 = j21;
                            C7451n0 c7451n022 = this.f30437S;
                            AbstractC4706p0 abstractC4706p052 = c7451n022.f30683a;
                            C0039H c0039h82 = c7451n022.f30684b;
                            C0039H c0039h92 = c0039h4;
                            m12818A0(abstractC4706p0, c0039h92, abstractC4706p052, c0039h82, !c7408j.f30414f ? j12 : -9223372036854775807L, false);
                            if (z22) {
                            }
                            C7451n0 c7451n032 = this.f30437S;
                            Object obj42 = c7451n032.f30684b.f77a;
                            AbstractC4706p0 abstractC4706p062 = c7451n032.f30683a;
                            if (z22) {
                            }
                            abstractC4706p03 = abstractC4706p0;
                            this.f30437S = m12889z(c0039h92, j12, j11, this.f30437S.f30686d, (z22 || !z8 || abstractC4706p062.m7797p() || abstractC4706p062.mo7793g(obj42, this.f30473x).f18400f) ? false : true, abstractC4706p0.mo37b(obj42) != -1 ? 4 : 3);
                            m12834P();
                            m12836R(abstractC4706p03, this.f30437S.f30683a);
                            this.f30437S = this.f30437S.m12959j(abstractC4706p03);
                            if (!abstractC4706p03.m7797p()) {
                            }
                            m12880u(false);
                            this.f30469t.m9247h(2);
                            throw th;
                        }
                    }
                } else {
                    try {
                        C7417T c7417t3 = this.f30423E.f30523j;
                        long m12866n = c7417t3 == null ? 0L : m12866n(c7417t3);
                        try {
                            try {
                                try {
                                    if (m12847c() && (c7417t = this.f30423E.f30524k) != null) {
                                        j13 = m12866n(c7417t);
                                        j11 = j18;
                                        long j22 = j13;
                                        j20 = j19;
                                        m12923t = this.f30423E.m12923t(abstractC4706p0, this.f30452h0, m12866n, j22);
                                        if ((m12923t & 1) == 0) {
                                            m12838V(false);
                                            j15 = j20;
                                        } else {
                                            j15 = j20;
                                            if ((m12923t & 2) != 0) {
                                                m12852f();
                                                j15 = j20;
                                            }
                                        }
                                    }
                                    m12923t = this.f30423E.m12923t(abstractC4706p0, this.f30452h0, m12866n, j22);
                                    if ((m12923t & 1) == 0) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    c0039h4 = c0039h7;
                                    j12 = j20;
                                    C7451n0 c7451n0222 = this.f30437S;
                                    AbstractC4706p0 abstractC4706p0522 = c7451n0222.f30683a;
                                    C0039H c0039h822 = c7451n0222.f30684b;
                                    C0039H c0039h922 = c0039h4;
                                    m12818A0(abstractC4706p0, c0039h922, abstractC4706p0522, c0039h822, !c7408j.f30414f ? j12 : -9223372036854775807L, false);
                                    if (z22 && j11 == this.f30437S.f30685c) {
                                        abstractC4706p03 = abstractC4706p0;
                                    } else {
                                        C7451n0 c7451n0322 = this.f30437S;
                                        Object obj422 = c7451n0322.f30684b.f77a;
                                        AbstractC4706p0 abstractC4706p0622 = c7451n0322.f30683a;
                                        abstractC4706p03 = abstractC4706p0;
                                        this.f30437S = m12889z(c0039h922, j12, j11, this.f30437S.f30686d, (z22 || !z8 || abstractC4706p0622.m7797p() || abstractC4706p0622.mo7793g(obj422, this.f30473x).f18400f) ? false : true, abstractC4706p0.mo37b(obj422) != -1 ? 4 : 3);
                                    }
                                    m12834P();
                                    m12836R(abstractC4706p03, this.f30437S.f30683a);
                                    this.f30437S = this.f30437S.m12959j(abstractC4706p03);
                                    if (!abstractC4706p03.m7797p()) {
                                        this.f30451g0 = null;
                                    }
                                    m12880u(false);
                                    this.f30469t.m9247h(2);
                                    throw th;
                                }
                                long j222 = j13;
                                j20 = j19;
                            } catch (Throwable th4) {
                                th = th4;
                                j20 = j19;
                                c0039h4 = c0039h7;
                                j12 = j20;
                                C7451n0 c7451n02222 = this.f30437S;
                                AbstractC4706p0 abstractC4706p05222 = c7451n02222.f30683a;
                                C0039H c0039h8222 = c7451n02222.f30684b;
                                C0039H c0039h9222 = c0039h4;
                                m12818A0(abstractC4706p0, c0039h9222, abstractC4706p05222, c0039h8222, !c7408j.f30414f ? j12 : -9223372036854775807L, false);
                                if (z22) {
                                }
                                C7451n0 c7451n03222 = this.f30437S;
                                Object obj4222 = c7451n03222.f30684b.f77a;
                                AbstractC4706p0 abstractC4706p06222 = c7451n03222.f30683a;
                                if (z22) {
                                }
                                abstractC4706p03 = abstractC4706p0;
                                this.f30437S = m12889z(c0039h9222, j12, j11, this.f30437S.f30686d, (z22 || !z8 || abstractC4706p06222.m7797p() || abstractC4706p06222.mo7793g(obj4222, this.f30473x).f18400f) ? false : true, abstractC4706p0.mo37b(obj4222) != -1 ? 4 : 3);
                                m12834P();
                                m12836R(abstractC4706p03, this.f30437S.f30683a);
                                this.f30437S = this.f30437S.m12959j(abstractC4706p03);
                                if (!abstractC4706p03.m7797p()) {
                                }
                                m12880u(false);
                                this.f30469t.m9247h(2);
                                throw th;
                            }
                            j11 = j18;
                        } catch (Throwable th5) {
                            th = th5;
                            j11 = j18;
                            j20 = j19;
                        }
                        j13 = 0;
                    } catch (Throwable th6) {
                        th = th6;
                        j11 = j18;
                        j20 = j19;
                    }
                }
                c0039h4 = c0039h7;
                j14 = j15;
                C7451n0 c7451n042 = this.f30437S;
                C0039H c0039h102 = c0039h4;
                m12818A0(abstractC4706p0, c0039h102, c7451n042.f30683a, c7451n042.f30684b, !c7408j.f30414f ? j14 : -9223372036854775807L, false);
                if (!z22) {
                }
                C7451n0 c7451n052 = this.f30437S;
                Object obj52 = c7451n052.f30684b.f77a;
                AbstractC4706p0 abstractC4706p082 = c7451n052.f30683a;
                if (z22) {
                }
                this.f30437S = m12889z(c0039h102, j14, j11, this.f30437S.f30686d, (z22 || !z8 || abstractC4706p082.m7797p() || abstractC4706p082.mo7793g(obj52, this.f30473x).f18400f) ? false : true, abstractC4706p0.mo37b(obj52) != -1 ? 4 : 3);
                m12834P();
                m12836R(abstractC4706p0, this.f30437S.f30683a);
                this.f30437S = this.f30437S.m12959j(abstractC4706p0);
                if (!abstractC4706p0.m7797p()) {
                }
                m12880u(false);
                this.f30469t.m9247h(2);
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* renamed from: w0 */
    public final void m12884w0(C0031B0 c0031b0, C0559E c0559e) {
        C7417T c7417t = this.f30423E.f30525l;
        c7417t.getClass();
        long m12870p = m12870p(c7417t.m12894d());
        long j8 = m12875r0(this.f30437S.f30683a, c7417t.f30494g.f30504a) ? this.f30425G.f30633h : -9223372036854775807L;
        AbstractC4706p0 abstractC4706p0 = this.f30437S.f30683a;
        float f8 = this.f30419A.mo1758k().f18258a;
        boolean z8 = this.f30437S.f30694l;
        this.f30467r.mo5960e(new C7412N(this.f30427I, m12870p, f8, this.f30442X, j8), c0031b0, c0559e.f1947c);
    }

    /* renamed from: x */
    public final void m12885x(InterfaceC0037F interfaceC0037F) {
        C7417T c7417t;
        C7419V c7419v = this.f30423E;
        C7417T c7417t2 = c7419v.f30525l;
        int i8 = 0;
        boolean z8 = c7417t2 != null && c7417t2.f30488a == interfaceC0037F;
        C1235t c1235t = this.f30419A;
        if (z8) {
            c7417t2.getClass();
            if (!c7417t2.f30492e) {
                float f8 = c1235t.mo1758k().f18258a;
                C7451n0 c7451n0 = this.f30437S;
                c7417t2.m12896f(f8, c7451n0.f30683a, c7451n0.f30694l);
            }
            m12884w0(c7417t2.f30501n, c7417t2.f30502o);
            if (c7417t2 == c7419v.f30522i) {
                m12835Q(c7417t2.f30494g.f30505b);
                m12862l(new boolean[this.f30457m.length], c7419v.f30523j.m12895e());
                c7417t2.f30495h = true;
                C7451n0 c7451n02 = this.f30437S;
                C0039H c0039h = c7451n02.f30684b;
                C7418U c7418u = c7417t2.f30494g;
                long j8 = c7451n02.f30685c;
                long j9 = c7418u.f30505b;
                this.f30437S = m12889z(c0039h, j9, j8, j9, false, 5);
            }
            m12822D();
            return;
        }
        while (true) {
            if (i8 >= c7419v.f30530q.size()) {
                c7417t = null;
                break;
            }
            c7417t = (C7417T) c7419v.f30530q.get(i8);
            if (c7417t.f30488a == interfaceC0037F) {
                break;
            } else {
                i8++;
            }
        }
        if (c7417t != null) {
            AbstractC3489c.m6426F(!c7417t.f30492e);
            float f9 = c1235t.mo1758k().f18258a;
            C7451n0 c7451n03 = this.f30437S;
            c7417t.m12896f(f9, c7451n03.f30683a, c7451n03.f30694l);
            C7417T c7417t3 = c7419v.f30526m;
            if (c7417t3 == null || c7417t3.f30488a != interfaceC0037F) {
                return;
            }
            m12823E();
        }
    }

    /* renamed from: x0 */
    public final void m12886x0(int i8, int i9, List list) {
        this.f30438T.m1800f(1);
        C7435f0 c7435f0 = this.f30424F;
        c7435f0.getClass();
        ArrayList arrayList = c7435f0.f30596b;
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9 && i9 <= arrayList.size());
        AbstractC3489c.m6489z(list.size() == i9 - i8);
        for (int i10 = i8; i10 < i9; i10++) {
            ((C7433e0) arrayList.get(i10)).f30572a.mo54w((C4662M) list.get(i10 - i8));
        }
        m12883w(c7435f0.m12932b(), false);
    }

    /* renamed from: y */
    public final void m12887y(C4673Y c4673y, float f8, boolean z8, boolean z9) {
        int i8;
        if (z8) {
            if (z9) {
                this.f30438T.m1800f(1);
            }
            this.f30437S = this.f30437S.m12956g(c4673y);
        }
        float f9 = c4673y.f18258a;
        C7417T c7417t = this.f30423E.f30522i;
        while (true) {
            i8 = 0;
            if (c7417t == null) {
                break;
            }
            InterfaceC0583x[] interfaceC0583xArr = c7417t.f30502o.f1947c;
            int length = interfaceC0583xArr.length;
            while (i8 < length) {
                InterfaceC0583x interfaceC0583x = interfaceC0583xArr[i8];
                if (interfaceC0583x != null) {
                    interfaceC0583x.mo150q(f9);
                }
                i8++;
            }
            c7417t = c7417t.f30500m;
        }
        C7471x0[] c7471x0Arr = this.f30457m;
        int length2 = c7471x0Arr.length;
        while (i8 < length2) {
            C7471x0 c7471x0 = c7471x0Arr[i8];
            InterfaceC7461s0 interfaceC7461s0 = c7471x0.f30771a;
            float f10 = c4673y.f18258a;
            interfaceC7461s0.mo2577F(f8, f10);
            InterfaceC7461s0 interfaceC7461s02 = c7471x0.f30773c;
            if (interfaceC7461s02 != null) {
                interfaceC7461s02.mo2577F(f8, f10);
            }
            i8++;
        }
    }

    /* renamed from: y0 */
    public final void m12888y0(int i8, int i9, int i10, boolean z8) {
        boolean z9 = z8 && i8 != -1;
        if (i8 == -1) {
            i10 = 2;
        } else if (i10 == 2) {
            i10 = 1;
        }
        if (i8 == 0) {
            i9 = 1;
        } else if (i9 == 1) {
            i9 = 0;
        }
        C7451n0 c7451n0 = this.f30437S;
        if (c7451n0.f30694l == z9 && c7451n0.f30696n == i9 && c7451n0.f30695m == i10) {
            return;
        }
        this.f30437S = c7451n0.m12954e(i10, i9, z9);
        m12820B0(false, false);
        C7419V c7419v = this.f30423E;
        for (C7417T c7417t = c7419v.f30522i; c7417t != null; c7417t = c7417t.f30500m) {
            for (InterfaceC0583x interfaceC0583x : c7417t.f30502o.f1947c) {
                if (interfaceC0583x != null) {
                    interfaceC0583x.mo136c(z9);
                }
            }
        }
        if (!m12873q0()) {
            m12881u0();
            m12890z0();
            C7451n0 c7451n02 = this.f30437S;
            if (c7451n02.f30698p) {
                this.f30437S = c7451n02.m12958i(false);
            }
            c7419v.m12918n(this.f30452h0);
            return;
        }
        int i11 = this.f30437S.f30687e;
        C5614D c5614d = this.f30469t;
        if (i11 != 3) {
            if (i11 == 2) {
                c5614d.m9247h(2);
            }
        } else {
            C1235t c1235t = this.f30419A;
            c1235t.f4280n = true;
            ((C7400B0) c1235t.f4281o).m12778b();
            m12877s0();
            c5614d.m9247h(2);
        }
    }

    /* renamed from: z */
    public final C7451n0 m12889z(C0039H c0039h, long j8, long j9, long j10, boolean z8, int i8) {
        C8354n0 c8354n0;
        boolean z9;
        int i9;
        this.f30455k0 = (!this.f30455k0 && j8 == this.f30437S.f30701s && c0039h.equals(this.f30437S.f30684b)) ? false : true;
        m12834P();
        C7451n0 c7451n0 = this.f30437S;
        C0031B0 c0031b0 = c7451n0.f30690h;
        C0559E c0559e = c7451n0.f30691i;
        List list = c7451n0.f30692j;
        if (this.f30424F.f30605k) {
            C7417T c7417t = this.f30423E.f30522i;
            c0031b0 = c7417t == null ? C0031B0.f56d : c7417t.f30501n;
            c0559e = c7417t == null ? this.f30465q : c7417t.f30502o;
            InterfaceC0583x[] interfaceC0583xArr = c0559e.f1947c;
            C8315N c8315n = new C8315N(4);
            boolean z10 = false;
            for (InterfaceC0583x interfaceC0583x : interfaceC0583xArr) {
                if (interfaceC0583x != null) {
                    C4667S c4667s = interfaceC0583x.mo138e(0).f18562l;
                    if (c4667s == null) {
                        c8315n.m13904a(new C4667S(new InterfaceC4666Q[0]));
                    } else {
                        c8315n.m13904a(c4667s);
                        z10 = true;
                    }
                }
            }
            if (z10) {
                c8354n0 = c8315n.m13918i();
            } else {
                C8316O c8316o = AbstractC8318Q.f35904n;
                c8354n0 = C8354n0.f35980q;
            }
            list = c8354n0;
            if (c7417t != null) {
                C7418U c7418u = c7417t.f30494g;
                if (c7418u.f30506c != j9) {
                    c7417t.f30494g = c7418u.m12902a(j9);
                }
            }
            C7419V c7419v = this.f30423E;
            C7417T c7417t2 = c7419v.f30522i;
            if (c7417t2 == c7419v.f30523j && c7417t2 != null) {
                C0559E c0559e2 = c7417t2.f30502o;
                int i10 = 0;
                boolean z11 = false;
                while (true) {
                    C7471x0[] c7471x0Arr = this.f30457m;
                    if (i10 >= c7471x0Arr.length) {
                        z9 = true;
                        break;
                    }
                    if (c0559e2.m1382b(i10)) {
                        i9 = 1;
                        if (c7471x0Arr[i10].f30771a.mo5918i() != 1) {
                            z9 = false;
                            break;
                        }
                        if (c0559e2.f1946b[i10].f30767a != 0) {
                            z11 = true;
                        }
                    } else {
                        i9 = 1;
                    }
                    i10 += i9;
                }
                boolean z12 = z11 && z9;
                if (z12 != this.f30449e0) {
                    this.f30449e0 = z12;
                    if (!z12 && this.f30437S.f30698p) {
                        this.f30469t.m9247h(2);
                    }
                }
            }
        } else if (!c0039h.equals(c7451n0.f30684b)) {
            c0031b0 = C0031B0.f56d;
            c0559e = this.f30465q;
            list = C8354n0.f35980q;
        }
        C0031B0 c0031b02 = c0031b0;
        C0559E c0559e3 = c0559e;
        List list2 = list;
        if (z8) {
            C0790s c0790s = this.f30438T;
            if (!c0790s.f2831d || c0790s.f2832e == 5) {
                c0790s.f2829b = true;
                c0790s.f2831d = true;
                c0790s.f2832e = i8;
            } else {
                AbstractC3489c.m6489z(i8 == 5);
            }
        }
        C7451n0 c7451n02 = this.f30437S;
        return c7451n02.m12953d(c0039h, j8, j9, j10, m12870p(c7451n02.f30699q), c0031b02, c0559e3, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v21, types: [A2.F, java.lang.Object] */
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12890z0() {
        long j8;
        int i8;
        long j9;
        float f8;
        C7417T c7417t = this.f30423E.f30522i;
        if (c7417t == null) {
            return;
        }
        long mo73m = c7417t.f30492e ? c7417t.f30488a.mo73m() : -9223372036854775807L;
        if (mo73m != -9223372036854775807L) {
            if (!c7417t.m12897g()) {
                this.f30423E.m12919o(c7417t);
                m12880u(false);
                m12822D();
            }
            m12835Q(mo73m);
            if (mo73m != this.f30437S.f30701s) {
                C7451n0 c7451n0 = this.f30437S;
                j8 = -9223372036854775807L;
                i8 = 16;
                this.f30437S = m12889z(c7451n0.f30684b, mo73m, c7451n0.f30685c, mo73m, true, 5);
            } else {
                j8 = -9223372036854775807L;
                i8 = 16;
            }
        } else {
            j8 = -9223372036854775807L;
            i8 = 16;
            C1235t c1235t = this.f30419A;
            boolean z8 = c7417t != this.f30423E.f30523j;
            InterfaceC7461s0 interfaceC7461s0 = (InterfaceC7461s0) c1235t.f4283q;
            C7400B0 c7400b0 = (C7400B0) c1235t.f4281o;
            if (interfaceC7461s0 == null || interfaceC7461s0.mo1095f() || ((z8 && ((InterfaceC7461s0) c1235t.f4283q).mo5917d() != 2) || (!((InterfaceC7461s0) c1235t.f4283q).mo1094e() && (z8 || ((InterfaceC7461s0) c1235t.f4283q).mo5920n())))) {
                c1235t.f4279m = true;
                if (c1235t.f4280n) {
                    c7400b0.m12778b();
                }
            } else {
                InterfaceC7416S interfaceC7416S = (InterfaceC7416S) c1235t.f4284r;
                interfaceC7416S.getClass();
                long mo1742P = interfaceC7416S.mo1742P();
                if (c1235t.f4279m) {
                    if (mo1742P >= c7400b0.mo1742P()) {
                        c1235t.f4279m = false;
                        if (c1235t.f4280n) {
                            c7400b0.m12778b();
                        }
                    } else if (c7400b0.f30324o) {
                        c7400b0.m12777a(c7400b0.mo1742P());
                        c7400b0.f30324o = false;
                    }
                }
                c7400b0.m12777a(mo1742P);
                C4673Y mo1758k = interfaceC7416S.mo1758k();
                if (!mo1758k.equals((C4673Y) c7400b0.f30326q)) {
                    c7400b0.mo1756g(mo1758k);
                    ((C7410L) c1235t.f4282p).f30469t.m9243c(16, mo1758k).m9239b();
                }
            }
            long mo1742P2 = c1235t.mo1742P();
            this.f30452h0 = mo1742P2;
            long j10 = mo1742P2 - c7417t.f30503p;
            long j11 = this.f30437S.f30701s;
            if (!this.f30420B.isEmpty() && !this.f30437S.f30684b.m85b()) {
                if (this.f30455k0) {
                    this.f30455k0 = false;
                }
                C7451n0 c7451n02 = this.f30437S;
                c7451n02.f30683a.mo37b(c7451n02.f30684b.f77a);
                int min = Math.min(this.f30454j0, this.f30420B.size());
                if (min > 0 && this.f30420B.get(min - 1) != null) {
                    throw new ClassCastException();
                }
                if (min < this.f30420B.size() && this.f30420B.get(min) != null) {
                    throw new ClassCastException();
                }
                this.f30454j0 = min;
            }
            if (this.f30419A.mo1761p()) {
                boolean z9 = !this.f30438T.f2831d;
                C7451n0 c7451n03 = this.f30437S;
                this.f30437S = m12889z(c7451n03.f30684b, j10, c7451n03.f30685c, j10, z9, 6);
            } else {
                C7451n0 c7451n04 = this.f30437S;
                c7451n04.f30701s = j10;
                c7451n04.f30702t = SystemClock.elapsedRealtime();
            }
        }
        this.f30437S.f30699q = this.f30423E.f30525l.m12894d();
        C7451n0 c7451n05 = this.f30437S;
        c7451n05.f30700r = m12870p(c7451n05.f30699q);
        C7451n0 c7451n06 = this.f30437S;
        if (!c7451n06.f30694l || c7451n06.f30687e != 3 || !m12875r0(c7451n06.f30683a, c7451n06.f30684b)) {
            return;
        }
        C7451n0 c7451n07 = this.f30437S;
        if (c7451n07.f30697o.f18258a != 1.0f) {
            return;
        }
        C7440i c7440i = this.f30425G;
        long m12864m = m12864m(c7451n07.f30683a, c7451n07.f30684b.f77a, c7451n07.f30701s);
        long j12 = this.f30437S.f30700r;
        if (c7440i.f30628c != j8) {
            long j13 = m12864m - j12;
            long j14 = c7440i.f30638m;
            if (j14 == j8) {
                c7440i.f30638m = j13;
                c7440i.f30639n = 0L;
            } else {
                c7440i.f30638m = Math.max(j13, (long) ((j13 * 9.999871E-4f) + (j14 * 0.999f)));
                c7440i.f30639n = (long) ((9.999871E-4f * Math.abs(j13 - r8)) + (c7440i.f30639n * 0.999f));
            }
            if (c7440i.f30637l != j8) {
                j9 = 1000;
                f8 = SystemClock.elapsedRealtime() - c7440i.f30637l < 1000 ? c7440i.f30636k : 1.0f;
            } else {
                j9 = 1000;
            }
            c7440i.f30637l = SystemClock.elapsedRealtime();
            long j15 = (c7440i.f30639n * 3) + c7440i.f30638m;
            if (c7440i.f30633h > j15) {
                float m9277V = AbstractC5617G.m9277V(j9);
                long[] jArr = {j15, c7440i.f30630e, c7440i.f30633h - (((long) ((c7440i.f30636k - 1.0f) * m9277V)) + ((long) ((c7440i.f30634i - 1.0f) * m9277V)))};
                long j16 = jArr[0];
                for (int i9 = 1; i9 < 3; i9++) {
                    long j17 = jArr[i9];
                    if (j17 > j16) {
                        j16 = j17;
                    }
                }
                c7440i.f30633h = j16;
            } else {
                long m9300j = AbstractC5617G.m9300j(m12864m - ((long) (Math.max(0.0f, c7440i.f30636k - 1.0f) / 1.0E-7f)), c7440i.f30633h, j15);
                c7440i.f30633h = m9300j;
                long j18 = c7440i.f30632g;
                if (j18 != j8 && m9300j > j18) {
                    c7440i.f30633h = j18;
                }
            }
            long j19 = m12864m - c7440i.f30633h;
            if (Math.abs(j19) < c7440i.f30626a) {
                c7440i.f30636k = 1.0f;
            } else {
                c7440i.f30636k = AbstractC5617G.m9296h((1.0E-7f * j19) + 1.0f, c7440i.f30635j, c7440i.f30634i);
            }
            f8 = c7440i.f30636k;
            if (this.f30419A.mo1758k().f18258a == f8) {
                C4673Y c4673y = new C4673Y(f8, this.f30437S.f30697o.f18259b);
                this.f30469t.m9246g(i8);
                this.f30419A.mo1756g(c4673y);
                m12887y(this.f30437S.f30697o, this.f30419A.mo1758k().f18258a, false, false);
                return;
            }
            return;
        }
        if (this.f30419A.mo1758k().f18258a == f8) {
        }
    }
}
