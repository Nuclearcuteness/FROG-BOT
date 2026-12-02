package p279g2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import p003A2.AbstractC0057a;
import p003A2.C0029A0;
import p003A2.C0031B0;
import p003A2.C0039H;
import p003A2.C0094s0;
import p003A2.InterfaceC0038G;
import p029D2.AbstractC0558D;
import p029D2.C0559E;
import p029D2.C0571l;
import p029D2.C0572m;
import p029D2.C0575p;
import p029D2.C0585z;
import p029D2.InterfaceC0583x;
import p037E2.InterfaceC0722d;
import p038E3.C0790s;
import p055G2.InterfaceC1197D;
import p055G2.RunnableC1218c;
import p064H2.C1432l;
import p072I2.C1728M;
import p123O2.AbstractC3243d;
import p129P.AbstractC3489c;
import p164T1.C4475e;
import p164T1.C4476f;
import p164T1.C4478h;
import p172U1.AbstractC4663N;
import p172U1.AbstractC4686f0;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4664O;
import p172U1.C4665P;
import p172U1.C4667S;
import p172U1.C4672X;
import p172U1.C4673Y;
import p172U1.C4676a0;
import p172U1.C4681d;
import p172U1.C4682d0;
import p172U1.C4695k;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p172U1.C4707q;
import p172U1.C4716u0;
import p172U1.C4718v0;
import p172U1.C4722x0;
import p172U1.C4723y;
import p172U1.InterfaceC4666Q;
import p172U1.InterfaceC4680c0;
import p188W.AbstractC5147m;
import p190W1.C5215c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5611A;
import p199X1.C5612B;
import p199X1.C5614D;
import p199X1.C5625h;
import p199X1.C5637t;
import p199X1.InterfaceC5634q;
import p270f2.C7107T;
import p270f2.RunnableC7125f0;
import p288h2.C7540a;
import p288h2.C7547h;
import p288h2.C7557r;
import p288h2.InterfaceC7542c;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8323W;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: g2.D */
/* loaded from: classes3.dex */
public final class C7402D extends AbstractC3243d implements ExoPlayer {

    /* renamed from: A */
    public final CopyOnWriteArraySet f30330A;

    /* renamed from: A0 */
    public long f30331A0;

    /* renamed from: B */
    public final C4700m0 f30332B;

    /* renamed from: C */
    public final ArrayList f30333C;

    /* renamed from: D */
    public final boolean f30334D;

    /* renamed from: E */
    public final InterfaceC0038G f30335E;

    /* renamed from: F */
    public final C7547h f30336F;

    /* renamed from: G */
    public final Looper f30337G;

    /* renamed from: H */
    public final InterfaceC0722d f30338H;

    /* renamed from: I */
    public final long f30339I;

    /* renamed from: J */
    public final long f30340J;

    /* renamed from: K */
    public final long f30341K;

    /* renamed from: L */
    public final SurfaceHolderCallbackC7397A f30342L;

    /* renamed from: M */
    public final C7399B f30343M;

    /* renamed from: N */
    public final C0575p f30344N;

    /* renamed from: O */
    public final C1728M f30345O;

    /* renamed from: P */
    public final C1728M f30346P;

    /* renamed from: Q */
    public final long f30347Q;

    /* renamed from: R */
    public final C0585z f30348R;

    /* renamed from: S */
    public int f30349S;

    /* renamed from: T */
    public boolean f30350T;

    /* renamed from: U */
    public int f30351U;

    /* renamed from: V */
    public int f30352V;

    /* renamed from: W */
    public boolean f30353W;

    /* renamed from: X */
    public boolean f30354X;

    /* renamed from: Y */
    public AbstractC8323W f30355Y;

    /* renamed from: Z */
    public final C7475z0 f30356Z;

    /* renamed from: a0 */
    public C0094s0 f30357a0;

    /* renamed from: b0 */
    public boolean f30358b0;

    /* renamed from: c0 */
    public C4676a0 f30359c0;

    /* renamed from: d0 */
    public C4665P f30360d0;

    /* renamed from: e0 */
    public C4665P f30361e0;

    /* renamed from: f0 */
    public Object f30362f0;

    /* renamed from: g0 */
    public Surface f30363g0;

    /* renamed from: h0 */
    public SurfaceHolder f30364h0;

    /* renamed from: i0 */
    public C1432l f30365i0;

    /* renamed from: j0 */
    public boolean f30366j0;

    /* renamed from: k0 */
    public TextureView f30367k0;

    /* renamed from: l0 */
    public final int f30368l0;

    /* renamed from: m0 */
    public C5611A f30369m0;

    /* renamed from: n0 */
    public C4681d f30370n0;

    /* renamed from: o */
    public final C0559E f30371o;

    /* renamed from: o0 */
    public float f30372o0;

    /* renamed from: p */
    public final C4676a0 f30373p;

    /* renamed from: p0 */
    public boolean f30374p0;

    /* renamed from: q */
    public final C5625h f30375q;

    /* renamed from: q0 */
    public C5215c f30376q0;

    /* renamed from: r */
    public final Context f30377r;

    /* renamed from: r0 */
    public final boolean f30378r0;

    /* renamed from: s */
    public final C7402D f30379s;

    /* renamed from: s0 */
    public boolean f30380s0;

    /* renamed from: t */
    public final InterfaceC7461s0[] f30381t;

    /* renamed from: t0 */
    public final int f30382t0;

    /* renamed from: u */
    public final InterfaceC7461s0[] f30383u;

    /* renamed from: u0 */
    public boolean f30384u0;

    /* renamed from: v */
    public final AbstractC0558D f30385v;

    /* renamed from: v0 */
    public final C4695k f30386v0;

    /* renamed from: w */
    public final C5614D f30387w;

    /* renamed from: w0 */
    public C4657H0 f30388w0;

    /* renamed from: x */
    public final C7464u f30389x;

    /* renamed from: x0 */
    public C4665P f30390x0;

    /* renamed from: y */
    public final C7410L f30391y;

    /* renamed from: y0 */
    public C7451n0 f30392y0;

    /* renamed from: z */
    public final C5637t f30393z;

    /* renamed from: z0 */
    public int f30394z0;

    static {
        AbstractC4663N.m7716a("media3.exoplayer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7402D(C7456q c7456q) {
        super(1);
        int i8 = 0;
        int i9 = 1;
        this.f30375q = new C5625h();
        try {
            AbstractC5622e.m9360g("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.1] [" + AbstractC5617G.f22445a + "]");
            Context context = c7456q.f30712a;
            this.f30377r = context.getApplicationContext();
            C7446l c7446l = c7456q.f30719h;
            C5612B c5612b = c7456q.f30713b;
            c7446l.getClass();
            this.f30336F = new C7547h(c5612b);
            this.f30382t0 = c7456q.f30721j;
            this.f30370n0 = c7456q.f30722k;
            this.f30368l0 = c7456q.f30725n;
            this.f30374p0 = false;
            this.f30347Q = c7456q.f30734w;
            SurfaceHolderCallbackC7397A surfaceHolderCallbackC7397A = new SurfaceHolderCallbackC7397A(this);
            this.f30342L = surfaceHolderCallbackC7397A;
            this.f30343M = new C7399B();
            Handler handler = new Handler(c7456q.f30720i);
            InterfaceC7473y0 interfaceC7473y0 = (InterfaceC7473y0) c7456q.f30714c.get();
            InterfaceC7461s0[] mo12944a = interfaceC7473y0.mo12944a(handler, surfaceHolderCallbackC7397A, surfaceHolderCallbackC7397A, surfaceHolderCallbackC7397A, surfaceHolderCallbackC7397A);
            this.f30381t = mo12944a;
            AbstractC3489c.m6426F(mo12944a.length > 0);
            this.f30383u = new InterfaceC7461s0[mo12944a.length];
            int i10 = 0;
            while (true) {
                InterfaceC7461s0[] interfaceC7461s0Arr = this.f30383u;
                if (i10 >= interfaceC7461s0Arr.length) {
                    break;
                }
                interfaceC7473y0.mo12945b(this.f30381t[i10]);
                interfaceC7461s0Arr[i10] = null;
                i10++;
            }
            AbstractC0558D abstractC0558D = (AbstractC0558D) c7456q.f30716e.get();
            this.f30385v = abstractC0558D;
            this.f30335E = (InterfaceC0038G) c7456q.f30715d.get();
            InterfaceC0722d interfaceC0722d = (InterfaceC0722d) c7456q.f30718g.get();
            this.f30338H = interfaceC0722d;
            this.f30334D = c7456q.f30726o;
            C7398A0 c7398a0 = c7456q.f30727p;
            this.f30339I = c7456q.f30729r;
            this.f30340J = c7456q.f30730s;
            this.f30341K = c7456q.f30731t;
            this.f30356Z = c7456q.f30728q;
            this.f30358b0 = false;
            Looper looper = c7456q.f30720i;
            this.f30337G = looper;
            C5612B c5612b2 = c7456q.f30713b;
            this.f30379s = this;
            this.f30393z = new C5637t(looper, c5612b2, new C7464u(this, i8));
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.f30330A = copyOnWriteArraySet;
            this.f30333C = new ArrayList();
            this.f30357a0 = new C0094s0();
            InterfaceC7461s0[] interfaceC7461s0Arr2 = this.f30381t;
            C0559E c0559e = new C0559E(new C7469w0[interfaceC7461s0Arr2.length], new InterfaceC0583x[interfaceC7461s0Arr2.length], C4722x0.f18706b, null);
            this.f30371o = c0559e;
            this.f30332B = new C4700m0();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i11 : new int[]{1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32}) {
                AbstractC3489c.m6426F(!false);
                sparseBooleanArray.append(i11, true);
            }
            abstractC0558D.mo1377d();
            AbstractC3489c.m6426F(!false);
            sparseBooleanArray.append(29, true);
            AbstractC3489c.m6426F(!false);
            C4707q c4707q = new C4707q(sparseBooleanArray);
            this.f30373p = new C4676a0(c4707q);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i12 = 0; i12 < c4707q.f18446a.size(); i12++) {
                int m7799b = c4707q.m7799b(i12);
                AbstractC3489c.m6426F(!false);
                sparseBooleanArray2.append(m7799b, true);
            }
            AbstractC3489c.m6426F(!false);
            sparseBooleanArray2.append(4, true);
            AbstractC3489c.m6426F(!false);
            sparseBooleanArray2.append(10, true);
            AbstractC3489c.m6426F(!false);
            this.f30359c0 = new C4676a0(new C4707q(sparseBooleanArray2));
            this.f30387w = c5612b2.m9237a(looper, null);
            C7464u c7464u = new C7464u(this, i9);
            this.f30389x = c7464u;
            this.f30392y0 = C7451n0.m12949k(c0559e);
            this.f30336F.m13074c0(this, looper);
            C7557r c7557r = new C7557r(c7456q.f30737z);
            C7410L c7410l = new C7410L(this.f30377r, this.f30381t, this.f30383u, abstractC0558D, c0559e, (InterfaceC7413O) c7456q.f30717f.get(), interfaceC0722d, this.f30349S, this.f30350T, this.f30336F, c7398a0, c7456q.f30732u, c7456q.f30733v, this.f30358b0, looper, c5612b2, c7464u, c7557r, this.f30343M);
            C5614D c5614d = c7410l.f30469t;
            this.f30391y = c7410l;
            Looper looper2 = c7410l.f30471v;
            this.f30372o0 = 1.0f;
            this.f30349S = 0;
            C4665P c4665p = C4665P.f18163K;
            this.f30360d0 = c4665p;
            this.f30361e0 = c4665p;
            this.f30390x0 = c4665p;
            this.f30394z0 = -1;
            this.f30376q0 = C5215c.f21020d;
            this.f30378r0 = true;
            mo5656E0(this.f30336F);
            interfaceC0722d.mo1584d(new Handler(looper), this.f30336F);
            copyOnWriteArraySet.add(this.f30342L);
            if (Build.VERSION.SDK_INT >= 31) {
                c5612b2.m9237a(c7410l.f30471v, null).m9245f(new RunnableC7474z(this.f30377r, this, c7557r, c7456q.f30735x, 0));
            }
            C0585z c0585z = new C0585z((Object) 0, looper2, looper, c5612b2, new C7464u(this, 2));
            this.f30348R = c0585z;
            c0585z.m1443j(new RunnableC1218c(23, this));
            C0575p c0575p = new C0575p(c7456q.f30712a, looper2, c7456q.f30720i, this.f30342L, c5612b2);
            this.f30344N = c0575p;
            c0575p.m1419e(c7456q.f30724m);
            this.f30345O = new C1728M(context, looper2, c5612b2, 2);
            this.f30346P = new C1728M(context, looper2, c5612b2, 3);
            this.f30386v0 = C4695k.f18371e;
            this.f30388w0 = C4657H0.f18078d;
            this.f30369m0 = C5611A.f22432c;
            c5614d.m9243c(38, this.f30356Z).m9239b();
            c5614d.m9244d(this.f30370n0, 31, c7456q.f30723l ? 1 : 0, 0).m9239b();
            m12808u1(1, this.f30370n0, 3);
            m12808u1(2, Integer.valueOf(this.f30368l0), 4);
            m12808u1(2, 0, 5);
            m12808u1(1, Boolean.valueOf(this.f30374p0), 9);
            m12808u1(6, this.f30343M, 8);
            m12808u1(-1, Integer.valueOf(this.f30382t0), 16);
            this.f30375q.m9377g();
        } catch (Throwable th) {
            this.f30375q.m9377g();
            throw th;
        }
    }

    /* renamed from: l1 */
    public static long m12781l1(C7451n0 c7451n0) {
        C4704o0 c4704o0 = new C4704o0();
        C4700m0 c4700m0 = new C4700m0();
        c7451n0.f30683a.mo7793g(c7451n0.f30684b.f77a, c4700m0);
        long j8 = c7451n0.f30685c;
        if (j8 != -9223372036854775807L) {
            return c4700m0.f18399e + j8;
        }
        return c7451n0.f30683a.mo40m(c4700m0.f18397c, c4704o0, 0L).f18437l;
    }

    /* renamed from: m1 */
    public static C7451n0 m12782m1(C7451n0 c7451n0, int i8) {
        C7451n0 m12957h = c7451n0.m12957h(i8);
        return (i8 == 1 || i8 == 4) ? m12957h.m12951b(false) : m12957h;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: A */
    public final void mo5648A(int i8, List list) {
        m12788F1();
        ArrayList m12795f1 = m12795f1(list);
        m12788F1();
        AbstractC3489c.m6489z(i8 >= 0);
        ArrayList arrayList = this.f30333C;
        int min = Math.min(i8, arrayList.size());
        if (!arrayList.isEmpty()) {
            m12786D1(m12791b1(this.f30392y0, min, m12795f1), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z8 = this.f30394z0 == -1;
        m12788F1();
        m12810w1(m12795f1, -1, -9223372036854775807L, z8);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: A0 */
    public final void mo5649A0(int i8, int i9) {
        m12788F1();
        AbstractC3489c.m6489z(i8 >= 0 && i9 >= i8);
        int size = this.f30333C.size();
        int min = Math.min(i9, size);
        if (i8 >= size || i8 == min) {
            return;
        }
        C7451n0 m12805r1 = m12805r1(this.f30392y0, i8, min);
        m12786D1(m12805r1, 0, !m12805r1.f30684b.f77a.equals(this.f30392y0.f30684b.f77a), 4, m12798i1(m12805r1), -1, false);
    }

    /* renamed from: A1 */
    public final void m12783A1(C7452o c7452o) {
        C7451n0 c7451n0 = this.f30392y0;
        C7451n0 m12952c = c7451n0.m12952c(c7451n0.f30684b);
        m12952c.f30699q = m12952c.f30701s;
        m12952c.f30700r = 0L;
        C7451n0 m12782m1 = m12782m1(m12952c, 1);
        if (c7452o != null) {
            m12782m1 = m12782m1.m12955f(c7452o);
        }
        this.f30351U++;
        this.f30391y.f30469t.m9241a(6).m9239b();
        m12786D1(m12782m1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: B */
    public final C4676a0 mo6092B() {
        m12788F1();
        return this.f30359c0;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: B0 */
    public final void mo5650B0(int i8) {
        m12788F1();
    }

    /* renamed from: B1 */
    public final void m12784B1() {
        C4676a0 c4676a0 = this.f30359c0;
        C4676a0 m9315u = AbstractC5617G.m9315u(this.f30379s, this.f30373p);
        this.f30359c0 = m9315u;
        if (m9315u.equals(c4676a0)) {
            return;
        }
        this.f30393z.m9384c(13, new C7464u(this, 3));
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: C */
    public final long mo5651C() {
        m12788F1();
        if (!mo5732r()) {
            return mo5749z0();
        }
        C7451n0 c7451n0 = this.f30392y0;
        return c7451n0.f30693k.equals(c7451n0.f30684b) ? AbstractC5617G.m9307m0(this.f30392y0.f30699q) : mo5731q0();
    }

    /* renamed from: C1 */
    public final void m12785C1(int i8, boolean z8) {
        int i9 = this.f30354X ? 4 : (this.f30392y0.f30696n != 1 || z8) ? 0 : 1;
        C7451n0 c7451n0 = this.f30392y0;
        if (c7451n0.f30694l == z8 && c7451n0.f30696n == i9 && c7451n0.f30695m == i8) {
            return;
        }
        this.f30351U++;
        if (c7451n0.f30698p) {
            c7451n0 = c7451n0.m12950a();
        }
        C7451n0 m12954e = c7451n0.m12954e(i8, i9, z8);
        this.f30391y.f30469t.m9242b(1, z8 ? 1 : 0, i8 | (i9 << 4)).m9239b();
        m12786D1(m12954e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: D */
    public final boolean mo5653D() {
        m12788F1();
        return this.f30392y0.f30694l;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03c8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00e6  */
    /* renamed from: D1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12786D1(final C7451n0 c7451n0, int i8, boolean z8, int i9, long j8, int i10, boolean z9) {
        Pair pair;
        int i11;
        boolean booleanValue;
        C4662M c4662m;
        List list;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        C0559E c0559e;
        C0559E c0559e2;
        int i13;
        Object obj;
        C4662M c4662m2;
        Object obj2;
        int i14;
        long j9;
        long j10;
        long j11;
        long m12781l1;
        Object obj3;
        C4662M c4662m3;
        Object obj4;
        int i15;
        C7451n0 c7451n02 = this.f30392y0;
        this.f30392y0 = c7451n0;
        boolean equals = c7451n02.f30683a.equals(c7451n0.f30683a);
        AbstractC4706p0 abstractC4706p0 = c7451n02.f30683a;
        AbstractC4706p0 abstractC4706p02 = c7451n0.f30683a;
        if (abstractC4706p02.m7797p() && abstractC4706p0.m7797p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else {
            if (abstractC4706p02.m7797p() == abstractC4706p0.m7797p()) {
                C0039H c0039h = c7451n02.f30684b;
                Object obj5 = c0039h.f77a;
                C4700m0 c4700m0 = this.f30332B;
                int i16 = abstractC4706p0.mo7793g(obj5, c4700m0).f18397c;
                C4704o0 c4704o0 = (C4704o0) this.f11719n;
                Object obj6 = abstractC4706p0.mo40m(i16, c4704o0, 0L).f18426a;
                C0039H c0039h2 = c7451n0.f30684b;
                if (obj6.equals(abstractC4706p02.mo40m(abstractC4706p02.mo7793g(c0039h2.f77a, c4700m0).f18397c, c4704o0, 0L).f18426a)) {
                    pair = (z8 && i9 == 0 && c0039h.f80d < c0039h2.f80d) ? new Pair(Boolean.TRUE, 0) : (z8 && i9 == 1 && z9) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
                } else {
                    if (z8 && i9 == 0) {
                        i11 = 1;
                    } else if (z8 && i9 == 1) {
                        i11 = 2;
                    } else {
                        if (equals) {
                            throw new IllegalStateException();
                        }
                        i11 = 3;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i11));
                }
                booleanValue = ((Boolean) pair.first).booleanValue();
                int intValue = ((Integer) pair.second).intValue();
                if (booleanValue) {
                    c4662m = null;
                } else {
                    c4662m = !c7451n0.f30683a.m7797p() ? c7451n0.f30683a.mo40m(c7451n0.f30683a.mo7793g(c7451n0.f30684b.f77a, this.f30332B).f18397c, (C4704o0) this.f11719n, 0L).f18428c : null;
                    this.f30390x0 = C4665P.f18163K;
                }
                if (!booleanValue || !c7451n02.f30692j.equals(c7451n0.f30692j)) {
                    C4664O m7722a = this.f30390x0.m7722a();
                    list = c7451n0.f30692j;
                    for (i12 = 0; i12 < list.size(); i12++) {
                        C4667S c4667s = (C4667S) list.get(i12);
                        int i17 = 0;
                        while (true) {
                            InterfaceC4666Q[] interfaceC4666QArr = c4667s.f18235a;
                            if (i17 < interfaceC4666QArr.length) {
                                interfaceC4666QArr[i17].mo7207a(m7722a);
                                i17++;
                            }
                        }
                    }
                    this.f30390x0 = new C4665P(m7722a);
                }
                C4665P m12792c1 = m12792c1();
                boolean equals2 = m12792c1.equals(this.f30360d0);
                this.f30360d0 = m12792c1;
                z10 = c7451n02.f30694l == c7451n0.f30694l;
                z11 = c7451n02.f30687e == c7451n0.f30687e;
                if (!z11 || z10) {
                    m12787E1();
                }
                z12 = c7451n02.f30689g == c7451n0.f30689g;
                if (!equals) {
                    this.f30393z.m9384c(0, new C7107T(c7451n0, i8, 1));
                }
                if (z8) {
                    z13 = booleanValue;
                    z14 = equals2;
                    z15 = z11;
                } else {
                    C4700m0 c4700m02 = new C4700m0();
                    if (c7451n02.f30683a.m7797p()) {
                        z13 = booleanValue;
                        z14 = equals2;
                        z15 = z11;
                        i13 = i10;
                        obj = null;
                        c4662m2 = null;
                        obj2 = null;
                        i14 = -1;
                    } else {
                        Object obj7 = c7451n02.f30684b.f77a;
                        c7451n02.f30683a.mo7793g(obj7, c4700m02);
                        int i18 = c4700m02.f18397c;
                        int mo37b = c7451n02.f30683a.mo37b(obj7);
                        z13 = booleanValue;
                        z14 = equals2;
                        z15 = z11;
                        obj = c7451n02.f30683a.mo40m(i18, (C4704o0) this.f11719n, 0L).f18426a;
                        c4662m2 = ((C4704o0) this.f11719n).f18428c;
                        obj2 = obj7;
                        i13 = i18;
                        i14 = mo37b;
                    }
                    if (i9 == 0) {
                        if (c7451n02.f30684b.m85b()) {
                            C0039H c0039h3 = c7451n02.f30684b;
                            j11 = c4700m02.m7779a(c0039h3.f78b, c0039h3.f79c);
                            m12781l1 = m12781l1(c7451n02);
                        } else if (c7451n02.f30684b.f81e != -1) {
                            j11 = m12781l1(this.f30392y0);
                            m12781l1 = j11;
                        } else {
                            j9 = c4700m02.f18399e;
                            j10 = c4700m02.f18398d;
                            j11 = j9 + j10;
                            m12781l1 = j11;
                        }
                    } else if (c7451n02.f30684b.m85b()) {
                        j11 = c7451n02.f30701s;
                        m12781l1 = m12781l1(c7451n02);
                    } else {
                        j9 = c4700m02.f18399e;
                        j10 = c7451n02.f30701s;
                        j11 = j9 + j10;
                        m12781l1 = j11;
                    }
                    long m9307m0 = AbstractC5617G.m9307m0(j11);
                    long m9307m02 = AbstractC5617G.m9307m0(m12781l1);
                    C0039H c0039h4 = c7451n02.f30684b;
                    C4682d0 c4682d0 = new C4682d0(obj, i13, c4662m2, obj2, i14, m9307m0, m9307m02, c0039h4.f78b, c0039h4.f79c);
                    int mo5699a0 = mo5699a0();
                    if (this.f30392y0.f30683a.m7797p()) {
                        obj3 = null;
                        c4662m3 = null;
                        obj4 = null;
                        i15 = -1;
                    } else {
                        C7451n0 c7451n03 = this.f30392y0;
                        Object obj8 = c7451n03.f30684b.f77a;
                        c7451n03.f30683a.mo7793g(obj8, this.f30332B);
                        int mo37b2 = this.f30392y0.f30683a.mo37b(obj8);
                        AbstractC4706p0 abstractC4706p03 = this.f30392y0.f30683a;
                        C4704o0 c4704o02 = (C4704o0) this.f11719n;
                        i15 = mo37b2;
                        obj4 = obj8;
                        obj3 = abstractC4706p03.mo40m(mo5699a0, c4704o02, 0L).f18426a;
                        c4662m3 = c4704o02.f18428c;
                    }
                    long m9307m03 = AbstractC5617G.m9307m0(j8);
                    long m9307m04 = this.f30392y0.f30684b.m85b() ? AbstractC5617G.m9307m0(m12781l1(this.f30392y0)) : m9307m03;
                    C0039H c0039h5 = this.f30392y0.f30684b;
                    this.f30393z.m9384c(11, new C7472y(i9, c4682d0, new C4682d0(obj3, mo5699a0, c4662m3, obj4, i15, m9307m03, m9307m04, c0039h5.f78b, c0039h5.f79c)));
                }
                if (z13) {
                    this.f30393z.m9384c(1, new C7107T(c4662m, intValue, 2));
                }
                if (c7451n02.f30688f != c7451n0.f30688f) {
                    final int i19 = 8;
                    this.f30393z.m9384c(10, new InterfaceC5634q() { // from class: g2.s
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj9) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                            switch (i19) {
                                case 0:
                                    interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                    break;
                                case 1:
                                    C7451n0 c7451n04 = c7451n0;
                                    interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                    interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                    break;
                                case 2:
                                    C7451n0 c7451n05 = c7451n0;
                                    interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                    break;
                                case 4:
                                    C7451n0 c7451n06 = c7451n0;
                                    interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                    break;
                                default:
                                    interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                    break;
                            }
                        }
                    });
                    if (c7451n0.f30688f != null) {
                        final int i20 = 9;
                        this.f30393z.m9384c(10, new InterfaceC5634q() { // from class: g2.s
                            @Override // p199X1.InterfaceC5634q
                            /* renamed from: c */
                            public final void mo87c(Object obj9) {
                                InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                                switch (i20) {
                                    case 0:
                                        interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                        break;
                                    case 1:
                                        C7451n0 c7451n04 = c7451n0;
                                        interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                        interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                        break;
                                    case 2:
                                        C7451n0 c7451n05 = c7451n0;
                                        interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                        break;
                                    case 3:
                                        interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                        break;
                                    case 4:
                                        C7451n0 c7451n06 = c7451n0;
                                        interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                        break;
                                    case 5:
                                        interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                        break;
                                    case 6:
                                        interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                        break;
                                    case 7:
                                        interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                        break;
                                    case 8:
                                        interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                        break;
                                    default:
                                        interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                        break;
                                }
                            }
                        });
                    }
                }
                c0559e = c7451n02.f30691i;
                c0559e2 = c7451n0.f30691i;
                if (c0559e != c0559e2) {
                    this.f30385v.mo1370e(c0559e2.f1949e);
                    final int i21 = 0;
                    this.f30393z.m9384c(2, new InterfaceC5634q() { // from class: g2.s
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj9) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                            switch (i21) {
                                case 0:
                                    interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                    break;
                                case 1:
                                    C7451n0 c7451n04 = c7451n0;
                                    interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                    interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                    break;
                                case 2:
                                    C7451n0 c7451n05 = c7451n0;
                                    interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                    break;
                                case 4:
                                    C7451n0 c7451n06 = c7451n0;
                                    interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                    break;
                                default:
                                    interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                    break;
                            }
                        }
                    });
                }
                if (!z14) {
                    this.f30393z.m9384c(14, new C7462t(this.f30360d0, 0));
                }
                if (z12) {
                    final int i22 = 1;
                    this.f30393z.m9384c(3, new InterfaceC5634q() { // from class: g2.s
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj9) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                            switch (i22) {
                                case 0:
                                    interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                    break;
                                case 1:
                                    C7451n0 c7451n04 = c7451n0;
                                    interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                    interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                    break;
                                case 2:
                                    C7451n0 c7451n05 = c7451n0;
                                    interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                    break;
                                case 4:
                                    C7451n0 c7451n06 = c7451n0;
                                    interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                    break;
                                default:
                                    interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                    break;
                            }
                        }
                    });
                }
                if (!z15 || z10) {
                    final int i23 = 2;
                    this.f30393z.m9384c(-1, new InterfaceC5634q() { // from class: g2.s
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj9) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                            switch (i23) {
                                case 0:
                                    interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                    break;
                                case 1:
                                    C7451n0 c7451n04 = c7451n0;
                                    interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                    interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                    break;
                                case 2:
                                    C7451n0 c7451n05 = c7451n0;
                                    interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                    break;
                                case 4:
                                    C7451n0 c7451n06 = c7451n0;
                                    interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                    break;
                                default:
                                    interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                    break;
                            }
                        }
                    });
                }
                if (z15) {
                    final int i24 = 3;
                    this.f30393z.m9384c(4, new InterfaceC5634q() { // from class: g2.s
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj9) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                            switch (i24) {
                                case 0:
                                    interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                    break;
                                case 1:
                                    C7451n0 c7451n04 = c7451n0;
                                    interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                    interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                    break;
                                case 2:
                                    C7451n0 c7451n05 = c7451n0;
                                    interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                    break;
                                case 4:
                                    C7451n0 c7451n06 = c7451n0;
                                    interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                    break;
                                default:
                                    interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                    break;
                            }
                        }
                    });
                }
                if (!z10 || c7451n02.f30695m != c7451n0.f30695m) {
                    final int i25 = 4;
                    this.f30393z.m9384c(5, new InterfaceC5634q() { // from class: g2.s
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj9) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                            switch (i25) {
                                case 0:
                                    interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                    break;
                                case 1:
                                    C7451n0 c7451n04 = c7451n0;
                                    interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                    interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                    break;
                                case 2:
                                    C7451n0 c7451n05 = c7451n0;
                                    interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                    break;
                                case 4:
                                    C7451n0 c7451n06 = c7451n0;
                                    interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                    break;
                                default:
                                    interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                    break;
                            }
                        }
                    });
                }
                if (c7451n02.f30696n != c7451n0.f30696n) {
                    final int i26 = 5;
                    this.f30393z.m9384c(6, new InterfaceC5634q() { // from class: g2.s
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj9) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                            switch (i26) {
                                case 0:
                                    interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                    break;
                                case 1:
                                    C7451n0 c7451n04 = c7451n0;
                                    interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                    interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                    break;
                                case 2:
                                    C7451n0 c7451n05 = c7451n0;
                                    interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                    break;
                                case 4:
                                    C7451n0 c7451n06 = c7451n0;
                                    interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                    break;
                                default:
                                    interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                    break;
                            }
                        }
                    });
                }
                if (c7451n02.m12961m() != c7451n0.m12961m()) {
                    final int i27 = 6;
                    this.f30393z.m9384c(7, new InterfaceC5634q() { // from class: g2.s
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj9) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                            switch (i27) {
                                case 0:
                                    interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                    break;
                                case 1:
                                    C7451n0 c7451n04 = c7451n0;
                                    interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                    interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                    break;
                                case 2:
                                    C7451n0 c7451n05 = c7451n0;
                                    interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                    break;
                                case 4:
                                    C7451n0 c7451n06 = c7451n0;
                                    interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                    break;
                                default:
                                    interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                    break;
                            }
                        }
                    });
                }
                if (!c7451n02.f30697o.equals(c7451n0.f30697o)) {
                    final int i28 = 7;
                    this.f30393z.m9384c(12, new InterfaceC5634q() { // from class: g2.s
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj9) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                            switch (i28) {
                                case 0:
                                    interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                                    break;
                                case 1:
                                    C7451n0 c7451n04 = c7451n0;
                                    interfaceC4680c0.mo6220s(c7451n04.f30689g);
                                    interfaceC4680c0.mo6189A(c7451n04.f30689g);
                                    break;
                                case 2:
                                    C7451n0 c7451n05 = c7451n0;
                                    interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6197K(c7451n0.f30687e);
                                    break;
                                case 4:
                                    C7451n0 c7451n06 = c7451n0;
                                    interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6217p(c7451n0.f30696n);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6207V(c7451n0.m12961m());
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6200O(c7451n0.f30697o);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6205T(c7451n0.f30688f);
                                    break;
                                default:
                                    interfaceC4680c0.mo6215n(c7451n0.f30688f);
                                    break;
                            }
                        }
                    });
                }
                m12784B1();
                this.f30393z.m9383b();
                if (c7451n02.f30698p == c7451n0.f30698p) {
                    Iterator it = this.f30330A.iterator();
                    while (it.hasNext()) {
                        ((SurfaceHolderCallbackC7397A) it.next()).f30314m.m12787E1();
                    }
                    return;
                }
                return;
            }
            pair = new Pair(Boolean.TRUE, 3);
        }
        booleanValue = ((Boolean) pair.first).booleanValue();
        int intValue2 = ((Integer) pair.second).intValue();
        if (booleanValue) {
        }
        if (!booleanValue) {
        }
        C4664O m7722a2 = this.f30390x0.m7722a();
        list = c7451n0.f30692j;
        while (i12 < list.size()) {
        }
        this.f30390x0 = new C4665P(m7722a2);
        C4665P m12792c12 = m12792c1();
        boolean equals22 = m12792c12.equals(this.f30360d0);
        this.f30360d0 = m12792c12;
        if (c7451n02.f30694l == c7451n0.f30694l) {
        }
        if (c7451n02.f30687e == c7451n0.f30687e) {
        }
        if (!z11) {
        }
        m12787E1();
        if (c7451n02.f30689g == c7451n0.f30689g) {
        }
        if (!equals) {
        }
        if (z8) {
        }
        if (z13) {
        }
        if (c7451n02.f30688f != c7451n0.f30688f) {
        }
        c0559e = c7451n02.f30691i;
        c0559e2 = c7451n0.f30691i;
        if (c0559e != c0559e2) {
        }
        if (!z14) {
        }
        if (z12) {
        }
        if (!z15) {
        }
        final int i232 = 2;
        this.f30393z.m9384c(-1, new InterfaceC5634q() { // from class: g2.s
            @Override // p199X1.InterfaceC5634q
            /* renamed from: c */
            public final void mo87c(Object obj9) {
                InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                switch (i232) {
                    case 0:
                        interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                        break;
                    case 1:
                        C7451n0 c7451n04 = c7451n0;
                        interfaceC4680c0.mo6220s(c7451n04.f30689g);
                        interfaceC4680c0.mo6189A(c7451n04.f30689g);
                        break;
                    case 2:
                        C7451n0 c7451n05 = c7451n0;
                        interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                        break;
                    case 3:
                        interfaceC4680c0.mo6197K(c7451n0.f30687e);
                        break;
                    case 4:
                        C7451n0 c7451n06 = c7451n0;
                        interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                        break;
                    case 5:
                        interfaceC4680c0.mo6217p(c7451n0.f30696n);
                        break;
                    case 6:
                        interfaceC4680c0.mo6207V(c7451n0.m12961m());
                        break;
                    case 7:
                        interfaceC4680c0.mo6200O(c7451n0.f30697o);
                        break;
                    case 8:
                        interfaceC4680c0.mo6205T(c7451n0.f30688f);
                        break;
                    default:
                        interfaceC4680c0.mo6215n(c7451n0.f30688f);
                        break;
                }
            }
        });
        if (z15) {
        }
        if (!z10) {
        }
        final int i252 = 4;
        this.f30393z.m9384c(5, new InterfaceC5634q() { // from class: g2.s
            @Override // p199X1.InterfaceC5634q
            /* renamed from: c */
            public final void mo87c(Object obj9) {
                InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj9;
                switch (i252) {
                    case 0:
                        interfaceC4680c0.mo6192D(c7451n0.f30691i.f1948d);
                        break;
                    case 1:
                        C7451n0 c7451n04 = c7451n0;
                        interfaceC4680c0.mo6220s(c7451n04.f30689g);
                        interfaceC4680c0.mo6189A(c7451n04.f30689g);
                        break;
                    case 2:
                        C7451n0 c7451n05 = c7451n0;
                        interfaceC4680c0.mo6194G(c7451n05.f30687e, c7451n05.f30694l);
                        break;
                    case 3:
                        interfaceC4680c0.mo6197K(c7451n0.f30687e);
                        break;
                    case 4:
                        C7451n0 c7451n06 = c7451n0;
                        interfaceC4680c0.mo6195H(c7451n06.f30695m, c7451n06.f30694l);
                        break;
                    case 5:
                        interfaceC4680c0.mo6217p(c7451n0.f30696n);
                        break;
                    case 6:
                        interfaceC4680c0.mo6207V(c7451n0.m12961m());
                        break;
                    case 7:
                        interfaceC4680c0.mo6200O(c7451n0.f30697o);
                        break;
                    case 8:
                        interfaceC4680c0.mo6205T(c7451n0.f30688f);
                        break;
                    default:
                        interfaceC4680c0.mo6215n(c7451n0.f30688f);
                        break;
                }
            }
        });
        if (c7451n02.f30696n != c7451n0.f30696n) {
        }
        if (c7451n02.m12961m() != c7451n0.m12961m()) {
        }
        if (!c7451n02.f30697o.equals(c7451n0.f30697o)) {
        }
        m12784B1();
        this.f30393z.m9383b();
        if (c7451n02.f30698p == c7451n0.f30698p) {
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: E0 */
    public final void mo5656E0(InterfaceC4680c0 interfaceC4680c0) {
        interfaceC4680c0.getClass();
        this.f30393z.m9382a(interfaceC4680c0);
    }

    /* renamed from: E1 */
    public final void m12787E1() {
        int mo5700b = mo5700b();
        C1728M c1728m = this.f30346P;
        C1728M c1728m2 = this.f30345O;
        if (mo5700b != 1) {
            if (mo5700b == 2 || mo5700b == 3) {
                m12788F1();
                c1728m2.m3789a(mo5653D() && !this.f30392y0.f30698p);
                c1728m.m3789a(mo5653D());
                return;
            } else if (mo5700b != 4) {
                throw new IllegalStateException();
            }
        }
        c1728m2.m3789a(false);
        c1728m.m3789a(false);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: F */
    public final void mo5657F(boolean z8) {
        m12788F1();
        if (this.f30350T != z8) {
            this.f30350T = z8;
            this.f30391y.f30469t.m9242b(12, z8 ? 1 : 0, 0).m9239b();
            C4478h c4478h = new C4478h(1, z8);
            C5637t c5637t = this.f30393z;
            c5637t.m9384c(9, c4478h);
            m12784B1();
            c5637t.m9383b();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: F0 */
    public final void mo5658F0(TextureView textureView) {
        m12788F1();
        if (textureView == null) {
            m12793d1();
            return;
        }
        m12807t1();
        this.f30367k0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            AbstractC5622e.m9364k("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f30342L);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m12813z1(null);
            m12803p1(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            m12813z1(surface);
            this.f30363g0 = surface;
            m12803p1(textureView.getWidth(), textureView.getHeight());
        }
    }

    /* renamed from: F1 */
    public final void m12788F1() {
        this.f30375q.m9373c();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f30337G;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = AbstractC5617G.f22445a;
            Locale locale = Locale.US;
            String m8445p = AbstractC5147m.m8445p("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f30378r0) {
                throw new IllegalStateException(m8445p);
            }
            AbstractC5622e.m9365l("ExoPlayerImpl", m8445p, this.f30380s0 ? null : new IllegalStateException());
            this.f30380s0 = true;
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: H */
    public final void mo5661H(int i8) {
        m12788F1();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: H0 */
    public final void mo5662H0(float f8) {
        m12788F1();
        float m9296h = AbstractC5617G.m9296h(f8, 0.0f, 1.0f);
        if (this.f30372o0 == m9296h) {
            return;
        }
        this.f30372o0 = m9296h;
        this.f30391y.f30469t.m9243c(32, Float.valueOf(m9296h)).m9239b();
        this.f30393z.m9387f(22, new C4475e(1, m9296h));
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: I */
    public final C4722x0 mo5663I() {
        m12788F1();
        return this.f30392y0.f30691i.f1948d;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: I0 */
    public final C4665P mo5664I0() {
        m12788F1();
        return this.f30360d0;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: J0 */
    public final void mo5666J0(List list) {
        m12788F1();
        ArrayList m12795f1 = m12795f1(list);
        m12788F1();
        m12810w1(m12795f1, -1, -9223372036854775807L, true);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: L */
    public final long mo5669L() {
        m12788F1();
        return this.f30341K;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: L0 */
    public final long mo5670L0() {
        m12788F1();
        return AbstractC5617G.m9307m0(m12798i1(this.f30392y0));
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: M */
    public final C4665P mo5671M() {
        m12788F1();
        return this.f30361e0;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: M0 */
    public final long mo5672M0() {
        m12788F1();
        return this.f30339I;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: Q */
    public final int mo5679Q() {
        m12788F1();
        if (this.f30392y0.f30683a.m7797p()) {
            return 0;
        }
        C7451n0 c7451n0 = this.f30392y0;
        return c7451n0.f30683a.mo37b(c7451n0.f30684b.f77a);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: R */
    public final C5215c mo5681R() {
        m12788F1();
        return this.f30376q0;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: S */
    public final void mo5683S(TextureView textureView) {
        m12788F1();
        if (textureView == null || textureView != this.f30367k0) {
            return;
        }
        m12793d1();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: S0 */
    public final Looper mo5684S0() {
        return this.f30337G;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: T */
    public final C4657H0 mo5685T() {
        m12788F1();
        return this.f30388w0;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: V */
    public final float mo5689V() {
        m12788F1();
        return this.f30372o0;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: X */
    public final C4681d mo5693X() {
        m12788F1();
        return this.f30370n0;
    }

    @Override // p123O2.AbstractC3243d
    /* renamed from: X0 */
    public final void mo5694X0(int i8, long j8, boolean z8) {
        m12788F1();
        if (i8 == -1) {
            return;
        }
        AbstractC3489c.m6489z(i8 >= 0);
        AbstractC4706p0 abstractC4706p0 = this.f30392y0.f30683a;
        if (abstractC4706p0.m7797p() || i8 < abstractC4706p0.mo42o()) {
            C7547h c7547h = this.f30336F;
            if (!c7547h.f31060u) {
                C7540a m13068W = c7547h.m13068W();
                c7547h.f31060u = true;
                c7547h.m13073b0(m13068W, -1, new C7446l(21, m13068W));
            }
            this.f30351U++;
            if (mo5732r()) {
                AbstractC5622e.m9364k("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                C0790s c0790s = new C0790s(this.f30392y0);
                c0790s.m1800f(1);
                C7402D c7402d = this.f30389x.f30760n;
                c7402d.getClass();
                c7402d.f30387w.m9245f(new RunnableC7125f0(c7402d, 2, c0790s));
                return;
            }
            C7451n0 c7451n0 = this.f30392y0;
            int i9 = c7451n0.f30687e;
            if (i9 == 3 || (i9 == 4 && !abstractC4706p0.m7797p())) {
                c7451n0 = this.f30392y0.m12957h(2);
            }
            int mo5699a0 = mo5699a0();
            C7451n0 m12801n1 = m12801n1(c7451n0, abstractC4706p0, m12802o1(abstractC4706p0, i8, j8));
            this.f30391y.f30469t.m9243c(3, new C7409K(abstractC4706p0, i8, AbstractC5617G.m9277V(j8))).m9239b();
            m12786D1(m12801n1, 0, true, 1, m12798i1(m12801n1), mo5699a0, z8);
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: Y */
    public final void mo5695Y(C4681d c4681d, boolean z8) {
        m12788F1();
        if (this.f30384u0) {
            return;
        }
        boolean equals = Objects.equals(this.f30370n0, c4681d);
        C5637t c5637t = this.f30393z;
        if (!equals) {
            this.f30370n0 = c4681d;
            m12808u1(1, c4681d, 3);
            c5637t.m9384c(20, new C7466v(c4681d, 0));
        }
        this.f30391y.f30469t.m9244d(this.f30370n0, 31, z8 ? 1 : 0, 0).m9239b();
        c5637t.m9383b();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: Z */
    public final int mo5697Z() {
        m12788F1();
        if (mo5732r()) {
            return this.f30392y0.f30684b.f78b;
        }
        return -1;
    }

    /* renamed from: Z0 */
    public final void m12789Z0(InterfaceC7542c interfaceC7542c) {
        C7547h c7547h = this.f30336F;
        c7547h.getClass();
        c7547h.f31057r.m9382a(interfaceC7542c);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: a0 */
    public final int mo5699a0() {
        m12788F1();
        int m12799j1 = m12799j1(this.f30392y0);
        if (m12799j1 == -1) {
            return 0;
        }
        return m12799j1;
    }

    /* renamed from: a1 */
    public final ArrayList m12790a1(int i8, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            C7433e0 c7433e0 = new C7433e0((AbstractC0057a) arrayList.get(i9), this.f30334D);
            arrayList2.add(c7433e0);
            this.f30333C.add(i9 + i8, new C7401C(c7433e0.f30573b, c7433e0.f30572a));
        }
        this.f30357a0 = this.f30357a0.m324a(i8, arrayList2.size());
        return arrayList2;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: b */
    public final int mo5700b() {
        m12788F1();
        return this.f30392y0.f30687e;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: b0 */
    public final void mo5701b0(int i8, boolean z8) {
        m12788F1();
    }

    /* renamed from: b1 */
    public final C7451n0 m12791b1(C7451n0 c7451n0, int i8, ArrayList arrayList) {
        AbstractC4706p0 abstractC4706p0 = c7451n0.f30683a;
        this.f30351U++;
        ArrayList m12790a1 = m12790a1(i8, arrayList);
        C7459r0 m12794e1 = m12794e1();
        C7451n0 m12801n1 = m12801n1(c7451n0, m12794e1, m12800k1(abstractC4706p0, m12794e1, m12799j1(c7451n0), m12797h1(c7451n0)));
        this.f30391y.f30469t.m9244d(new C7406H(m12790a1, this.f30357a0, -1, -9223372036854775807L), 18, i8, 0).m9239b();
        return m12801n1;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: c */
    public final void mo5702c() {
        m12788F1();
        C7451n0 c7451n0 = this.f30392y0;
        if (c7451n0.f30687e != 1) {
            return;
        }
        C7451n0 m12955f = c7451n0.m12955f(null);
        C7451n0 m12782m1 = m12782m1(m12955f, m12955f.f30683a.m7797p() ? 4 : 2);
        this.f30351U++;
        this.f30391y.f30469t.m9241a(29).m9239b();
        m12786D1(m12782m1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: c0 */
    public final C4695k mo5703c0() {
        m12788F1();
        return this.f30386v0;
    }

    /* renamed from: c1 */
    public final C4665P m12792c1() {
        AbstractC4706p0 mo5733r0 = mo5733r0();
        if (mo5733r0.m7797p()) {
            return this.f30390x0;
        }
        C4662M c4662m = mo5733r0.mo40m(mo5699a0(), (C4704o0) this.f11719n, 0L).f18428c;
        C4664O m7722a = this.f30390x0.m7722a();
        C4665P c4665p = c4662m.f18123d;
        if (c4665p != null) {
            CharSequence charSequence = c4665p.f18209a;
            if (charSequence != null) {
                m7722a.f18137a = charSequence;
            }
            CharSequence charSequence2 = c4665p.f18210b;
            if (charSequence2 != null) {
                m7722a.f18138b = charSequence2;
            }
            CharSequence charSequence3 = c4665p.f18211c;
            if (charSequence3 != null) {
                m7722a.f18139c = charSequence3;
            }
            CharSequence charSequence4 = c4665p.f18212d;
            if (charSequence4 != null) {
                m7722a.f18140d = charSequence4;
            }
            CharSequence charSequence5 = c4665p.f18213e;
            if (charSequence5 != null) {
                m7722a.f18141e = charSequence5;
            }
            CharSequence charSequence6 = c4665p.f18214f;
            if (charSequence6 != null) {
                m7722a.f18142f = charSequence6;
            }
            CharSequence charSequence7 = c4665p.f18215g;
            if (charSequence7 != null) {
                m7722a.f18143g = charSequence7;
            }
            Long l8 = c4665p.f18216h;
            if (l8 != null) {
                m7722a.m7720c(l8);
            }
            AbstractC4686f0 abstractC4686f0 = c4665p.f18217i;
            if (abstractC4686f0 != null) {
                m7722a.f18145i = abstractC4686f0;
            }
            AbstractC4686f0 abstractC4686f02 = c4665p.f18218j;
            if (abstractC4686f02 != null) {
                m7722a.f18146j = abstractC4686f02;
            }
            byte[] bArr = c4665p.f18219k;
            Uri uri = c4665p.f18221m;
            if (uri != null || bArr != null) {
                m7722a.f18149m = uri;
                m7722a.m7719b(bArr, c4665p.f18220l);
            }
            Integer num = c4665p.f18222n;
            if (num != null) {
                m7722a.f18150n = num;
            }
            Integer num2 = c4665p.f18223o;
            if (num2 != null) {
                m7722a.f18151o = num2;
            }
            Integer num3 = c4665p.f18224p;
            if (num3 != null) {
                m7722a.f18152p = num3;
            }
            Boolean bool = c4665p.f18225q;
            if (bool != null) {
                m7722a.f18153q = bool;
            }
            Boolean bool2 = c4665p.f18226r;
            if (bool2 != null) {
                m7722a.f18154r = bool2;
            }
            Integer num4 = c4665p.f18227s;
            if (num4 != null) {
                m7722a.f18155s = num4;
            }
            Integer num5 = c4665p.f18228t;
            if (num5 != null) {
                m7722a.f18155s = num5;
            }
            Integer num6 = c4665p.f18229u;
            if (num6 != null) {
                m7722a.f18156t = num6;
            }
            Integer num7 = c4665p.f18230v;
            if (num7 != null) {
                m7722a.f18157u = num7;
            }
            Integer num8 = c4665p.f18231w;
            if (num8 != null) {
                m7722a.f18158v = num8;
            }
            Integer num9 = c4665p.f18232x;
            if (num9 != null) {
                m7722a.f18159w = num9;
            }
            Integer num10 = c4665p.f18233y;
            if (num10 != null) {
                m7722a.f18160x = num10;
            }
            CharSequence charSequence8 = c4665p.f18234z;
            if (charSequence8 != null) {
                m7722a.f18161y = charSequence8;
            }
            CharSequence charSequence9 = c4665p.f18199A;
            if (charSequence9 != null) {
                m7722a.f18162z = charSequence9;
            }
            CharSequence charSequence10 = c4665p.f18200B;
            if (charSequence10 != null) {
                m7722a.f18128A = charSequence10;
            }
            Integer num11 = c4665p.f18201C;
            if (num11 != null) {
                m7722a.f18129B = num11;
            }
            Integer num12 = c4665p.f18202D;
            if (num12 != null) {
                m7722a.f18130C = num12;
            }
            CharSequence charSequence11 = c4665p.f18203E;
            if (charSequence11 != null) {
                m7722a.f18131D = charSequence11;
            }
            CharSequence charSequence12 = c4665p.f18204F;
            if (charSequence12 != null) {
                m7722a.f18132E = charSequence12;
            }
            CharSequence charSequence13 = c4665p.f18205G;
            if (charSequence13 != null) {
                m7722a.f18133F = charSequence13;
            }
            Integer num13 = c4665p.f18206H;
            if (num13 != null) {
                m7722a.f18134G = num13;
            }
            Bundle bundle = c4665p.f18207I;
            if (bundle != null) {
                m7722a.f18135H = bundle;
            }
            AbstractC8318Q abstractC8318Q = c4665p.f18208J;
            if (!abstractC8318Q.isEmpty()) {
                m7722a.f18136I = AbstractC8318Q.m13922p(abstractC8318Q);
            }
        }
        return new C4665P(m7722a);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: d */
    public final int mo5704d() {
        m12788F1();
        return this.f30349S;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: d0 */
    public final void mo5705d0() {
        m12788F1();
    }

    /* renamed from: d1 */
    public final void m12793d1() {
        m12788F1();
        m12807t1();
        m12813z1(null);
        m12803p1(0, 0);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: e0 */
    public final void mo5707e0(int i8, int i9) {
        m12788F1();
    }

    /* renamed from: e1 */
    public final C7459r0 m12794e1() {
        return new C7459r0(this.f30333C, this.f30357a0);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: f */
    public final boolean mo5708f() {
        m12788F1();
        return this.f30392y0.f30689g;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: f0 */
    public final void mo5709f0(boolean z8) {
        m12788F1();
    }

    /* renamed from: f1 */
    public final ArrayList m12795f1(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            arrayList.add(this.f30335E.mo82h((C4662M) list.get(i8)));
        }
        return arrayList;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: g */
    public final void mo5710g(C4673Y c4673y) {
        m12788F1();
        if (this.f30392y0.f30697o.equals(c4673y)) {
            return;
        }
        C7451n0 m12956g = this.f30392y0.m12956g(c4673y);
        this.f30351U++;
        this.f30391y.f30469t.m9243c(4, c4673y).m9239b();
        m12786D1(m12956g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: g0 */
    public final void mo5711g0(int i8) {
        m12788F1();
    }

    /* renamed from: g1 */
    public final C7457q0 m12796g1(InterfaceC7455p0 interfaceC7455p0) {
        int m12799j1 = m12799j1(this.f30392y0);
        AbstractC4706p0 abstractC4706p0 = this.f30392y0.f30683a;
        int i8 = m12799j1 == -1 ? 0 : m12799j1;
        C7410L c7410l = this.f30391y;
        return new C7457q0(c7410l, interfaceC7455p0, abstractC4706p0, i8, c7410l.f30471v);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: h0 */
    public final int mo5713h0() {
        m12788F1();
        if (mo5732r()) {
            return this.f30392y0.f30684b.f79c;
        }
        return -1;
    }

    /* renamed from: h1 */
    public final long m12797h1(C7451n0 c7451n0) {
        if (!c7451n0.f30684b.m85b()) {
            return AbstractC5617G.m9307m0(m12798i1(c7451n0));
        }
        Object obj = c7451n0.f30684b.f77a;
        AbstractC4706p0 abstractC4706p0 = c7451n0.f30683a;
        C4700m0 c4700m0 = this.f30332B;
        abstractC4706p0.mo7793g(obj, c4700m0);
        long j8 = c7451n0.f30685c;
        if (j8 == -9223372036854775807L) {
            return AbstractC5617G.m9307m0(abstractC4706p0.mo40m(m12799j1(c7451n0), (C4704o0) this.f11719n, 0L).f18437l);
        }
        return AbstractC5617G.m9307m0(j8) + AbstractC5617G.m9307m0(c4700m0.f18399e);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: i */
    public final void mo5714i(int i8) {
        m12788F1();
        if (this.f30349S != i8) {
            this.f30349S = i8;
            this.f30391y.f30469t.m9242b(11, i8, 0).m9239b();
            C4476f c4476f = new C4476f(i8, 3);
            C5637t c5637t = this.f30393z;
            c5637t.m9384c(8, c4476f);
            m12784B1();
            c5637t.m9383b();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: i0 */
    public final void mo5715i0(SurfaceView surfaceView) {
        m12788F1();
        if (surfaceView instanceof InterfaceC1197D) {
            m12807t1();
            m12813z1(surfaceView);
            m12811x1(surfaceView.getHolder());
            return;
        }
        boolean z8 = surfaceView instanceof C1432l;
        SurfaceHolderCallbackC7397A surfaceHolderCallbackC7397A = this.f30342L;
        if (z8) {
            m12807t1();
            this.f30365i0 = (C1432l) surfaceView;
            C7457q0 m12796g1 = m12796g1(this.f30343M);
            AbstractC3489c.m6426F(!m12796g1.f30743f);
            m12796g1.f30740c = 10000;
            C1432l c1432l = this.f30365i0;
            AbstractC3489c.m6426F(true ^ m12796g1.f30743f);
            m12796g1.f30741d = c1432l;
            m12796g1.m12971b();
            this.f30365i0.f4999m.add(surfaceHolderCallbackC7397A);
            m12813z1(this.f30365i0.getVideoSurface());
            m12811x1(surfaceView.getHolder());
            return;
        }
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        m12788F1();
        if (holder == null) {
            m12793d1();
            return;
        }
        m12807t1();
        this.f30366j0 = true;
        this.f30364h0 = holder;
        holder.addCallback(surfaceHolderCallbackC7397A);
        Surface surface = holder.getSurface();
        if (surface == null || !surface.isValid()) {
            m12813z1(null);
            m12803p1(0, 0);
        } else {
            m12813z1(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            m12803p1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* renamed from: i1 */
    public final long m12798i1(C7451n0 c7451n0) {
        if (c7451n0.f30683a.m7797p()) {
            return AbstractC5617G.m9277V(this.f30331A0);
        }
        long m12960l = c7451n0.f30698p ? c7451n0.m12960l() : c7451n0.f30701s;
        if (c7451n0.f30684b.m85b()) {
            return m12960l;
        }
        AbstractC4706p0 abstractC4706p0 = c7451n0.f30683a;
        Object obj = c7451n0.f30684b.f77a;
        C4700m0 c4700m0 = this.f30332B;
        abstractC4706p0.mo7793g(obj, c4700m0);
        return m12960l + c4700m0.f18399e;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isScrubbingModeEnabled() {
        m12788F1();
        return this.f30354X;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: j0 */
    public final void mo5717j0(SurfaceView surfaceView) {
        m12788F1();
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        m12788F1();
        if (holder == null || holder != this.f30364h0) {
            return;
        }
        m12793d1();
    }

    /* renamed from: j1 */
    public final int m12799j1(C7451n0 c7451n0) {
        if (c7451n0.f30683a.m7797p()) {
            return this.f30394z0;
        }
        return c7451n0.f30683a.mo7793g(c7451n0.f30684b.f77a, this.f30332B).f18397c;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: k */
    public final C4673Y mo5718k() {
        m12788F1();
        return this.f30392y0.f30697o;
    }

    /* renamed from: k1 */
    public final Pair m12800k1(AbstractC4706p0 abstractC4706p0, C7459r0 c7459r0, int i8, long j8) {
        if (abstractC4706p0.m7797p() || c7459r0.m7797p()) {
            boolean z8 = !abstractC4706p0.m7797p() && c7459r0.m7797p();
            return m12802o1(c7459r0, z8 ? -1 : i8, z8 ? -9223372036854775807L : j8);
        }
        Pair m7794i = abstractC4706p0.m7794i((C4704o0) this.f11719n, this.f30332B, i8, AbstractC5617G.m9277V(j8));
        Object obj = m7794i.first;
        if (c7459r0.mo37b(obj) != -1) {
            return m7794i;
        }
        int m12817T = C7410L.m12817T((C4704o0) this.f11719n, this.f30332B, this.f30349S, this.f30350T, obj, abstractC4706p0, c7459r0);
        if (m12817T == -1) {
            return m12802o1(c7459r0, -1, -9223372036854775807L);
        }
        C4704o0 c4704o0 = (C4704o0) this.f11719n;
        c7459r0.mo40m(m12817T, c4704o0, 0L);
        return m12802o1(c7459r0, m12817T, AbstractC5617G.m9307m0(c4704o0.f18437l));
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: l0 */
    public final void mo5721l0(int i8, int i9, int i10) {
        m12788F1();
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9 && i10 >= 0);
        ArrayList arrayList = this.f30333C;
        int size = arrayList.size();
        int min = Math.min(i9, size);
        int min2 = Math.min(i10, size - (min - i8));
        if (i8 >= size || i8 == min || i8 == min2) {
            return;
        }
        AbstractC4706p0 mo5733r0 = mo5733r0();
        this.f30351U++;
        AbstractC5617G.m9276U(arrayList, i8, min, min2);
        C0094s0 c0094s0 = this.f30357a0;
        c0094s0.getClass();
        this.f30357a0 = c0094s0;
        C7459r0 m12794e1 = m12794e1();
        C7451n0 c7451n0 = this.f30392y0;
        C7451n0 m12801n1 = m12801n1(c7451n0, m12794e1, m12800k1(mo5733r0, m12794e1, m12799j1(c7451n0), m12797h1(this.f30392y0)));
        C0094s0 c0094s02 = this.f30357a0;
        C7410L c7410l = this.f30391y;
        c7410l.getClass();
        c7410l.f30469t.m9243c(19, new C7407I(i8, min, min2, c0094s02)).m9239b();
        m12786D1(m12801n1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: m */
    public final void mo5722m(List list, int i8, long j8) {
        m12788F1();
        ArrayList m12795f1 = m12795f1(list);
        m12788F1();
        m12810w1(m12795f1, i8, j8, false);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: m0 */
    public final int mo5723m0() {
        m12788F1();
        return this.f30392y0.f30696n;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: n */
    public final C4672X mo5724n() {
        m12788F1();
        return this.f30392y0.f30688f;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: n0 */
    public final void mo5725n0(int i8, int i9, List list) {
        m12788F1();
        AbstractC3489c.m6489z(i8 >= 0 && i9 >= i8);
        ArrayList arrayList = this.f30333C;
        int size = arrayList.size();
        if (i8 > size) {
            return;
        }
        int min = Math.min(i9, size);
        if (min - i8 == list.size()) {
            for (int i10 = i8; i10 < min; i10++) {
                if (((C7401C) arrayList.get(i10)).f30328b.f76w.mo50a((C4662M) list.get(i10 - i8))) {
                }
            }
            this.f30351U++;
            this.f30391y.f30469t.m9244d(list, 27, i8, min).m9239b();
            for (int i11 = i8; i11 < min; i11++) {
                C7401C c7401c = (C7401C) arrayList.get(i11);
                c7401c.f30329c = new C0029A0(c7401c.f30329c, (C4662M) list.get(i11 - i8));
            }
            m12786D1(this.f30392y0.m12959j(m12794e1()), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList m12795f1 = m12795f1(list);
        if (!arrayList.isEmpty()) {
            C7451n0 m12805r1 = m12805r1(m12791b1(this.f30392y0, min, m12795f1), i8, min);
            m12786D1(m12805r1, 0, !m12805r1.f30684b.f77a.equals(this.f30392y0.f30684b.f77a), 4, m12798i1(m12805r1), -1, false);
        } else {
            boolean z8 = this.f30394z0 == -1;
            m12788F1();
            m12810w1(m12795f1, -1, -9223372036854775807L, z8);
        }
    }

    /* renamed from: n1 */
    public final C7451n0 m12801n1(C7451n0 c7451n0, AbstractC4706p0 abstractC4706p0, Pair pair) {
        List list;
        AbstractC3489c.m6489z(abstractC4706p0.m7797p() || pair != null);
        AbstractC4706p0 abstractC4706p02 = c7451n0.f30683a;
        long m12797h1 = m12797h1(c7451n0);
        C7451n0 m12959j = c7451n0.m12959j(abstractC4706p0);
        if (abstractC4706p0.m7797p()) {
            C0039H c0039h = C7451n0.f30682u;
            long m9277V = AbstractC5617G.m9277V(this.f30331A0);
            C7451n0 m12952c = m12959j.m12953d(c0039h, m9277V, m9277V, m9277V, 0L, C0031B0.f56d, this.f30371o, C8354n0.f35980q).m12952c(c0039h);
            m12952c.f30699q = m12952c.f30701s;
            return m12952c;
        }
        Object obj = m12959j.f30684b.f77a;
        String str = AbstractC5617G.f22445a;
        boolean equals = obj.equals(pair.first);
        C0039H c0039h2 = !equals ? new C0039H(pair.first) : m12959j.f30684b;
        long longValue = ((Long) pair.second).longValue();
        long m9277V2 = AbstractC5617G.m9277V(m12797h1);
        if (!abstractC4706p02.m7797p()) {
            m9277V2 -= abstractC4706p02.mo7793g(obj, this.f30332B).f18399e;
        }
        if (!equals || longValue < m9277V2) {
            C0039H c0039h3 = c0039h2;
            AbstractC3489c.m6426F(!c0039h3.m85b());
            C0031B0 c0031b0 = !equals ? C0031B0.f56d : m12959j.f30690h;
            C0559E c0559e = !equals ? this.f30371o : m12959j.f30691i;
            if (equals) {
                list = m12959j.f30692j;
            } else {
                C8316O c8316o = AbstractC8318Q.f35904n;
                list = C8354n0.f35980q;
            }
            C7451n0 m12952c2 = m12959j.m12953d(c0039h3, longValue, longValue, longValue, 0L, c0031b0, c0559e, list).m12952c(c0039h3);
            m12952c2.f30699q = longValue;
            return m12952c2;
        }
        if (longValue != m9277V2) {
            C0039H c0039h4 = c0039h2;
            AbstractC3489c.m6426F(!c0039h4.m85b());
            long max = Math.max(0L, m12959j.f30700r - (longValue - m9277V2));
            long j8 = m12959j.f30699q;
            if (m12959j.f30693k.equals(m12959j.f30684b)) {
                j8 = longValue + max;
            }
            C7451n0 m12953d = m12959j.m12953d(c0039h4, longValue, longValue, longValue, max, m12959j.f30690h, m12959j.f30691i, m12959j.f30692j);
            m12953d.f30699q = j8;
            return m12953d;
        }
        int mo37b = abstractC4706p0.mo37b(m12959j.f30693k.f77a);
        if (mo37b != -1 && abstractC4706p0.mo38f(mo37b, this.f30332B, false).f18397c == abstractC4706p0.mo7793g(c0039h2.f77a, this.f30332B).f18397c) {
            return m12959j;
        }
        abstractC4706p0.mo7793g(c0039h2.f77a, this.f30332B);
        long m7779a = c0039h2.m85b() ? this.f30332B.m7779a(c0039h2.f78b, c0039h2.f79c) : this.f30332B.f18398d;
        C0039H c0039h5 = c0039h2;
        C7451n0 m12952c3 = m12959j.m12953d(c0039h5, m12959j.f30701s, m12959j.f30701s, m12959j.f30686d, m7779a - m12959j.f30701s, m12959j.f30690h, m12959j.f30691i, m12959j.f30692j).m12952c(c0039h5);
        m12952c3.f30699q = m7779a;
        return m12952c3;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: o */
    public final int mo5726o() {
        m12788F1();
        return 0;
    }

    /* renamed from: o1 */
    public final Pair m12802o1(AbstractC4706p0 abstractC4706p0, int i8, long j8) {
        if (abstractC4706p0.m7797p()) {
            this.f30394z0 = i8;
            if (j8 == -9223372036854775807L) {
                j8 = 0;
            }
            this.f30331A0 = j8;
            return null;
        }
        if (i8 == -1 || i8 >= abstractC4706p0.mo42o()) {
            i8 = abstractC4706p0.mo338a(this.f30350T);
            j8 = AbstractC5617G.m9307m0(abstractC4706p0.mo40m(i8, (C4704o0) this.f11719n, 0L).f18437l);
        }
        return abstractC4706p0.m7794i((C4704o0) this.f11719n, this.f30332B, i8, AbstractC5617G.m9277V(j8));
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: p */
    public final void mo5728p(boolean z8) {
        m12788F1();
        m12785C1(1, z8);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: p0 */
    public final void mo5729p0(C4718v0 c4718v0) {
        C4718v0 c4718v02;
        m12788F1();
        AbstractC0558D abstractC0558D = this.f30385v;
        abstractC0558D.mo1377d();
        C4718v0 mo5747y0 = mo5747y0();
        if (this.f30354X) {
            this.f30355Y = c4718v0.f18661E;
            AbstractC8323W abstractC8323W = this.f30356Z.f30787a;
            C4716u0 mo1404a = c4718v0.mo1404a();
            AbstractC8303B0 it = abstractC8323W.iterator();
            while (it.hasNext()) {
                mo1404a.mo1403p(((Integer) it.next()).intValue(), true);
            }
            c4718v02 = mo1404a.mo1391b();
        } else {
            c4718v02 = c4718v0;
        }
        if (!c4718v02.equals(abstractC0558D.mo1374a())) {
            abstractC0558D.mo1380i(c4718v02);
        }
        if (mo5747y0.equals(c4718v0)) {
            return;
        }
        this.f30393z.m9387f(19, new C7470x(0, c4718v0));
    }

    /* renamed from: p1 */
    public final void m12803p1(int i8, int i9) {
        C5611A c5611a = this.f30369m0;
        if (i8 == c5611a.f22433a && i9 == c5611a.f22434b) {
            return;
        }
        this.f30369m0 = new C5611A(i8, i9);
        this.f30393z.m9387f(24, new C7468w(i8, i9, 0));
        m12808u1(2, new C5611A(i8, i9), 14);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: q */
    public final void mo5730q(Surface surface) {
        m12788F1();
        m12807t1();
        m12813z1(surface);
        int i8 = surface == null ? 0 : -1;
        m12803p1(i8, i8);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: q0 */
    public final long mo5731q0() {
        m12788F1();
        if (!mo5732r()) {
            return mo5677P();
        }
        C7451n0 c7451n0 = this.f30392y0;
        C0039H c0039h = c7451n0.f30684b;
        AbstractC4706p0 abstractC4706p0 = c7451n0.f30683a;
        Object obj = c0039h.f77a;
        C4700m0 c4700m0 = this.f30332B;
        abstractC4706p0.mo7793g(obj, c4700m0);
        return AbstractC5617G.m9307m0(c4700m0.m7779a(c0039h.f78b, c0039h.f79c));
    }

    /* renamed from: q1 */
    public final void m12804q1() {
        boolean z8;
        AbstractC5622e.m9360g("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.1] [" + AbstractC5617G.f22445a + "] [" + AbstractC4663N.m7717b() + "]");
        m12788F1();
        this.f30344N.m1419e(false);
        this.f30345O.m3789a(false);
        this.f30346P.m3789a(false);
        C7410L c7410l = this.f30391y;
        if (c7410l.f30439U || !c7410l.f30471v.getThread().isAlive()) {
            z8 = true;
        } else {
            c7410l.f30439U = true;
            C5625h c5625h = new C5625h(c7410l.f30421C);
            c7410l.f30469t.m9243c(7, c5625h).m9239b();
            z8 = c5625h.m9374d(c7410l.f30426H);
        }
        if (!z8) {
            this.f30393z.m9387f(10, new C7446l(2));
        }
        this.f30393z.m9385d();
        this.f30387w.f22438a.removeCallbacksAndMessages(null);
        this.f30338H.mo1582b(this.f30336F);
        C7451n0 c7451n0 = this.f30392y0;
        if (c7451n0.f30698p) {
            this.f30392y0 = c7451n0.m12950a();
        }
        C7451n0 m12782m1 = m12782m1(this.f30392y0, 1);
        this.f30392y0 = m12782m1;
        C7451n0 m12952c = m12782m1.m12952c(m12782m1.f30684b);
        this.f30392y0 = m12952c;
        m12952c.f30699q = m12952c.f30701s;
        this.f30392y0.f30700r = 0L;
        C7547h c7547h = this.f30336F;
        C5614D c5614d = c7547h.f31059t;
        AbstractC3489c.m6427G(c5614d);
        c5614d.m9245f(new RunnableC1218c(25, c7547h));
        m12807t1();
        Surface surface = this.f30363g0;
        if (surface != null) {
            surface.release();
            this.f30363g0 = null;
        }
        this.f30376q0 = C5215c.f21020d;
        this.f30384u0 = true;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: r */
    public final boolean mo5732r() {
        m12788F1();
        return this.f30392y0.f30684b.m85b();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: r0 */
    public final AbstractC4706p0 mo5733r0() {
        m12788F1();
        return this.f30392y0.f30683a;
    }

    /* renamed from: r1 */
    public final C7451n0 m12805r1(C7451n0 c7451n0, int i8, int i9) {
        int m12799j1 = m12799j1(c7451n0);
        long m12797h1 = m12797h1(c7451n0);
        int size = this.f30333C.size();
        this.f30351U++;
        m12806s1(i8, i9);
        C7459r0 m12794e1 = m12794e1();
        C7451n0 m12801n1 = m12801n1(c7451n0, m12794e1, m12800k1(c7451n0.f30683a, m12794e1, m12799j1, m12797h1));
        int i10 = m12801n1.f30687e;
        if (i10 != 1 && i10 != 4 && i8 < i9 && i9 == size && m12799j1 >= m12801n1.f30683a.mo42o()) {
            m12801n1 = m12782m1(m12801n1, 4);
        }
        this.f30391y.f30469t.m9244d(this.f30357a0, 20, i8, i9).m9239b();
        return m12801n1;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: s0 */
    public final boolean mo5735s0() {
        m12788F1();
        return false;
    }

    /* renamed from: s1 */
    public final void m12806s1(int i8, int i9) {
        for (int i10 = i9 - 1; i10 >= i8; i10--) {
            this.f30333C.remove(i10);
        }
        C0094s0 c0094s0 = this.f30357a0;
        int i11 = i9 - i8;
        int[] iArr = c0094s0.f344b;
        int[] iArr2 = new int[iArr.length - i11];
        int i12 = 0;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            if (i14 < i8 || i14 >= i9) {
                int i15 = i13 - i12;
                if (i14 >= i8) {
                    i14 -= i11;
                }
                iArr2[i15] = i14;
            } else {
                i12++;
            }
        }
        this.f30357a0 = new C0094s0(iArr2, new Random(c0094s0.f343a.nextLong()));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        m12788F1();
        m12808u1(4, imageOutput, 15);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setScrubbingModeEnabled(boolean z8) {
        C4718v0 mo1391b;
        m12788F1();
        if (z8 == this.f30354X) {
            return;
        }
        this.f30354X = z8;
        C7475z0 c7475z0 = this.f30356Z;
        if (!c7475z0.f30787a.isEmpty()) {
            AbstractC0558D abstractC0558D = this.f30385v;
            abstractC0558D.mo1377d();
            C0572m mo1374a = abstractC0558D.mo1374a();
            if (z8) {
                this.f30355Y = mo1374a.f18661E;
                C4716u0 mo1404a = mo1374a.mo1404a();
                AbstractC8303B0 it = c7475z0.f30787a.iterator();
                while (it.hasNext()) {
                    mo1404a.mo1403p(((Integer) it.next()).intValue(), true);
                }
                mo1391b = mo1404a.mo1391b();
            } else {
                mo1374a.getClass();
                C0571l c0571l = new C0571l(mo1374a);
                c0571l.mo1395h(this.f30355Y);
                mo1391b = c0571l.mo1391b();
                this.f30355Y = null;
            }
            if (!mo1391b.equals(mo1374a)) {
                abstractC0558D.mo1380i(mo1391b);
            }
        }
        this.f30391y.f30469t.m9243c(36, Boolean.valueOf(z8)).m9239b();
        C7451n0 c7451n0 = this.f30392y0;
        m12785C1(c7451n0.f30695m, c7451n0.f30694l);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    public final void stop() {
        m12788F1();
        m12783A1(null);
        this.f30376q0 = new C5215c(this.f30392y0.f30701s, C8354n0.f35980q);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: t */
    public final long mo5736t() {
        m12788F1();
        return this.f30340J;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: t0 */
    public final void mo5737t0(C4665P c4665p) {
        m12788F1();
        if (c4665p.equals(this.f30361e0)) {
            return;
        }
        this.f30361e0 = c4665p;
        this.f30393z.m9387f(15, new C7464u(this, 4));
    }

    /* renamed from: t1 */
    public final void m12807t1() {
        C1432l c1432l = this.f30365i0;
        SurfaceHolderCallbackC7397A surfaceHolderCallbackC7397A = this.f30342L;
        if (c1432l != null) {
            C7457q0 m12796g1 = m12796g1(this.f30343M);
            AbstractC3489c.m6426F(!m12796g1.f30743f);
            m12796g1.f30740c = 10000;
            AbstractC3489c.m6426F(!m12796g1.f30743f);
            m12796g1.f30741d = null;
            m12796g1.m12971b();
            this.f30365i0.f4999m.remove(surfaceHolderCallbackC7397A);
            this.f30365i0 = null;
        }
        TextureView textureView = this.f30367k0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != surfaceHolderCallbackC7397A) {
                AbstractC5622e.m9364k("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f30367k0.setSurfaceTextureListener(null);
            }
            this.f30367k0 = null;
        }
        SurfaceHolder surfaceHolder = this.f30364h0;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(surfaceHolderCallbackC7397A);
            this.f30364h0 = null;
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: u */
    public final void mo5738u(InterfaceC4680c0 interfaceC4680c0) {
        m12788F1();
        interfaceC4680c0.getClass();
        this.f30393z.m9386e(interfaceC4680c0);
    }

    /* renamed from: u1 */
    public final void m12808u1(int i8, Object obj, int i9) {
        for (InterfaceC7461s0 interfaceC7461s0 : this.f30381t) {
            if (i8 == -1 || interfaceC7461s0.mo5918i() == i8) {
                C7457q0 m12796g1 = m12796g1(interfaceC7461s0);
                AbstractC3489c.m6426F(!m12796g1.f30743f);
                m12796g1.f30740c = i9;
                AbstractC3489c.m6426F(!m12796g1.f30743f);
                m12796g1.f30741d = obj;
                m12796g1.m12971b();
            }
        }
        for (InterfaceC7461s0 interfaceC7461s02 : this.f30383u) {
            if (interfaceC7461s02 != null && (i8 == -1 || interfaceC7461s02.mo5918i() == i8)) {
                C7457q0 m12796g12 = m12796g1(interfaceC7461s02);
                AbstractC3489c.m6426F(!m12796g12.f30743f);
                m12796g12.f30740c = i9;
                AbstractC3489c.m6426F(!m12796g12.f30743f);
                m12796g12.f30741d = obj;
                m12796g12.m12971b();
            }
        }
    }

    /* renamed from: v1 */
    public final void m12809v1() {
        m12788F1();
        if (this.f30384u0) {
            return;
        }
        this.f30344N.m1419e(true);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: w0 */
    public final void mo5743w0() {
        m12788F1();
    }

    /* renamed from: w1 */
    public final void m12810w1(ArrayList arrayList, int i8, long j8, boolean z8) {
        long j9;
        int i9;
        int i10;
        int i11 = i8;
        int m12799j1 = m12799j1(this.f30392y0);
        long mo5670L0 = mo5670L0();
        this.f30351U++;
        ArrayList arrayList2 = this.f30333C;
        if (!arrayList2.isEmpty()) {
            m12806s1(0, arrayList2.size());
        }
        ArrayList m12790a1 = m12790a1(0, arrayList);
        C7459r0 m12794e1 = m12794e1();
        boolean m7797p = m12794e1.m7797p();
        int i12 = m12794e1.f30748g;
        if (!m7797p && i11 >= i12) {
            throw new C4723y();
        }
        if (z8) {
            i11 = m12794e1.mo338a(this.f30350T);
            j9 = -9223372036854775807L;
        } else {
            if (i11 == -1) {
                i9 = m12799j1;
                j9 = mo5670L0;
                C7451n0 m12801n1 = m12801n1(this.f30392y0, m12794e1, m12802o1(m12794e1, i9, j9));
                i10 = m12801n1.f30687e;
                if (i9 != -1 && i10 != 1) {
                    i10 = (!m12794e1.m7797p() || i9 >= i12) ? 4 : 2;
                }
                C7451n0 m12782m1 = m12782m1(m12801n1, i10);
                this.f30391y.f30469t.m9243c(17, new C7406H(m12790a1, this.f30357a0, i9, AbstractC5617G.m9277V(j9))).m9239b();
                m12786D1(m12782m1, 0, this.f30392y0.f30684b.f77a.equals(m12782m1.f30684b.f77a) && !this.f30392y0.f30683a.m7797p(), 4, m12798i1(m12782m1), -1, false);
            }
            j9 = j8;
        }
        i9 = i11;
        C7451n0 m12801n12 = m12801n1(this.f30392y0, m12794e1, m12802o1(m12794e1, i9, j9));
        i10 = m12801n12.f30687e;
        if (i9 != -1) {
            if (m12794e1.m7797p()) {
            }
        }
        C7451n0 m12782m12 = m12782m1(m12801n12, i10);
        this.f30391y.f30469t.m9243c(17, new C7406H(m12790a1, this.f30357a0, i9, AbstractC5617G.m9277V(j9))).m9239b();
        m12786D1(m12782m12, 0, this.f30392y0.f30684b.f77a.equals(m12782m12.f30684b.f77a) && !this.f30392y0.f30683a.m7797p(), 4, m12798i1(m12782m12), -1, false);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: x */
    public final long mo5744x() {
        m12788F1();
        return m12797h1(this.f30392y0);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: x0 */
    public final boolean mo5745x0() {
        m12788F1();
        return this.f30350T;
    }

    /* renamed from: x1 */
    public final void m12811x1(SurfaceHolder surfaceHolder) {
        this.f30366j0 = false;
        this.f30364h0 = surfaceHolder;
        surfaceHolder.addCallback(this.f30342L);
        Surface surface = this.f30364h0.getSurface();
        if (surface == null || !surface.isValid()) {
            m12803p1(0, 0);
        } else {
            Rect surfaceFrame = this.f30364h0.getSurfaceFrame();
            m12803p1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: y */
    public final long mo5746y() {
        m12788F1();
        return AbstractC5617G.m9307m0(this.f30392y0.f30700r);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: y0 */
    public final C4718v0 mo5747y0() {
        m12788F1();
        C0572m mo1374a = this.f30385v.mo1374a();
        if (!this.f30354X) {
            return mo1374a;
        }
        mo1374a.getClass();
        C0571l c0571l = new C0571l(mo1374a);
        c0571l.mo1395h(this.f30355Y);
        return c0571l.mo1391b();
    }

    /* renamed from: y1 */
    public final void m12812y1(C0094s0 c0094s0) {
        m12788F1();
        AbstractC3489c.m6489z(c0094s0.f344b.length == this.f30333C.size());
        this.f30357a0 = c0094s0;
        C7459r0 m12794e1 = m12794e1();
        C7451n0 m12801n1 = m12801n1(this.f30392y0, m12794e1, m12802o1(m12794e1, mo5699a0(), mo5670L0()));
        this.f30351U++;
        this.f30391y.f30469t.m9243c(21, c0094s0).m9239b();
        m12786D1(m12801n1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: z0 */
    public final long mo5749z0() {
        m12788F1();
        if (this.f30392y0.f30683a.m7797p()) {
            return this.f30331A0;
        }
        C7451n0 c7451n0 = this.f30392y0;
        if (c7451n0.f30693k.f80d != c7451n0.f30684b.f80d) {
            return AbstractC5617G.m9307m0(c7451n0.f30683a.mo40m(mo5699a0(), (C4704o0) this.f11719n, 0L).f18438m);
        }
        long j8 = c7451n0.f30699q;
        if (this.f30392y0.f30693k.m85b()) {
            C7451n0 c7451n02 = this.f30392y0;
            C4700m0 mo7793g = c7451n02.f30683a.mo7793g(c7451n02.f30693k.f77a, this.f30332B);
            long m7782d = mo7793g.m7782d(this.f30392y0.f30693k.f78b);
            j8 = m7782d == Long.MIN_VALUE ? mo7793g.f18398d : m7782d;
        }
        C7451n0 c7451n03 = this.f30392y0;
        AbstractC4706p0 abstractC4706p0 = c7451n03.f30683a;
        Object obj = c7451n03.f30693k.f77a;
        C4700m0 c4700m0 = this.f30332B;
        abstractC4706p0.mo7793g(obj, c4700m0);
        return AbstractC5617G.m9307m0(j8 + c4700m0.f18399e);
    }

    /* renamed from: z1 */
    public final void m12813z1(Object obj) {
        Object obj2 = this.f30362f0;
        boolean z8 = true;
        boolean z9 = (obj2 == null || obj2 == obj) ? false : true;
        long j8 = z9 ? this.f30347Q : -9223372036854775807L;
        C7410L c7410l = this.f30391y;
        if (!c7410l.f30439U && c7410l.f30471v.getThread().isAlive()) {
            C5625h c5625h = new C5625h(c7410l.f30421C);
            c7410l.f30469t.m9243c(30, new Pair(obj, c5625h)).m9239b();
            if (j8 != -9223372036854775807L) {
                z8 = c5625h.m9374d(j8);
            }
        }
        if (z9) {
            Object obj3 = this.f30362f0;
            Surface surface = this.f30363g0;
            if (obj3 == surface) {
                surface.release();
                this.f30363g0 = null;
            }
        }
        this.f30362f0 = obj;
        if (z8) {
            return;
        }
        m12783A1(new C7452o(2, new C7411M(3), 1003));
    }
}
