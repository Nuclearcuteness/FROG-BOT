package p270f2;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.support.v4.media.session.C6062z;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import p003A2.RunnableC0045N;
import p007A7.C0178b;
import p118N5.C3192l;
import p129P.AbstractC3489c;
import p172U1.C4689h;
import p172U1.C4694j0;
import p172U1.C4719w;
import p172U1.C4724y0;
import p172U1.C4726z0;
import p172U1.InterfaceC4647C0;
import p172U1.InterfaceC4717v;
import p189W0.C5197k;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5611A;
import p199X1.C5632o;
import p301i6.C8315N;
import p304j$.util.Objects;

/* renamed from: f2.F */
/* loaded from: classes3.dex */
public final class C7094F implements InterfaceC7100L, InterfaceC7101M {

    /* renamed from: B */
    public EGLSurface f28532B;

    /* renamed from: a */
    public final Context f28533a;

    /* renamed from: d */
    public final EGLDisplay f28536d;

    /* renamed from: e */
    public final EGLContext f28537e;

    /* renamed from: f */
    public final EGLSurface f28538f;

    /* renamed from: g */
    public final C4689h f28539g;

    /* renamed from: h */
    public final C7147q0 f28540h;

    /* renamed from: i */
    public final Executor f28541i;

    /* renamed from: j */
    public final InterfaceC4647C0 f28542j;

    /* renamed from: l */
    public final C3192l f28544l;

    /* renamed from: m */
    public final C5197k f28545m;

    /* renamed from: n */
    public final C5197k f28546n;

    /* renamed from: o */
    public final C7107T f28547o;

    /* renamed from: p */
    public final boolean f28548p;

    /* renamed from: q */
    public int f28549q;

    /* renamed from: r */
    public int f28550r;

    /* renamed from: s */
    public C7136l f28551s;

    /* renamed from: t */
    public boolean f28552t;

    /* renamed from: v */
    public C5611A f28554v;

    /* renamed from: w */
    public C0178b f28555w;

    /* renamed from: x */
    public boolean f28556x;

    /* renamed from: y */
    public boolean f28557y;

    /* renamed from: z */
    public C4694j0 f28558z;

    /* renamed from: b */
    public final ArrayList f28534b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f28535c = new ArrayList();

    /* renamed from: u */
    public InterfaceC7098J f28553u = new C5429g(12);

    /* renamed from: k */
    public final ConcurrentLinkedQueue f28543k = new ConcurrentLinkedQueue();

    /* renamed from: A */
    public long f28531A = -9223372036854775807L;

    public C7094F(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, C4689h c4689h, C7147q0 c7147q0, Executor executor, InterfaceC4647C0 interfaceC4647C0, C7107T c7107t, int i8, boolean z8) {
        this.f28533a = context;
        this.f28536d = eGLDisplay;
        this.f28537e = eGLContext;
        this.f28538f = eGLSurface;
        this.f28539g = c4689h;
        this.f28540h = c7147q0;
        this.f28541i = executor;
        this.f28542j = interfaceC4647C0;
        this.f28547o = c7107t;
        this.f28548p = z8;
        this.f28544l = new C3192l(i8, C4689h.m7773g(c4689h));
        this.f28545m = new C5197k(i8);
        this.f28546n = new C5197k(i8);
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: a */
    public final void mo12425a() {
        this.f28540h.m12482h();
        C7136l c7136l = this.f28551s;
        if (c7136l != null) {
            c7136l.mo12425a();
        }
        try {
            this.f28544l.m5580d();
            AbstractC5619b.m9341n(this.f28536d, this.f28532B);
            AbstractC5619b.m9331d();
        } catch (C5632o e3) {
            throw new C4726z0(e3);
        }
    }

    @Override // p270f2.InterfaceC7101M
    /* renamed from: b */
    public final void mo12426b(long j8) {
        this.f28540h.m12480f(new C7138m(this, j8, 2), true);
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: c */
    public final void mo12427c(InterfaceC7098J interfaceC7098J) {
        this.f28540h.m12482h();
        this.f28553u = interfaceC7098J;
        int i8 = 0;
        while (true) {
            if (i8 >= (this.f28547o == null ? 1 : this.f28544l.m5582f())) {
                return;
            }
            interfaceC7098J.mo810R();
            i8++;
        }
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: d */
    public final void mo12428d(C4719w c4719w) {
        throw new UnsupportedOperationException();
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: e */
    public final void mo12429e(C6062z c6062z) {
        throw new UnsupportedOperationException();
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: f */
    public final void mo12430f(Executor executor, C7149s c7149s) {
        throw new UnsupportedOperationException();
    }

    @Override // p270f2.InterfaceC7100L
    public final void flush() {
        this.f28540h.m12482h();
        C3192l c3192l = this.f28544l;
        int i8 = 0;
        C7107T c7107t = this.f28547o;
        if (c7107t != null) {
            ArrayDeque arrayDeque = (ArrayDeque) c3192l.f11531d;
            ArrayDeque arrayDeque2 = (ArrayDeque) c3192l.f11528a;
            arrayDeque.addAll(arrayDeque2);
            arrayDeque2.clear();
            C5197k c5197k = this.f28545m;
            c5197k.f20934b = 0;
            c5197k.f20935c = -1;
            c5197k.f20936d = 0;
            C5197k c5197k2 = this.f28546n;
            c5197k2.f20934b = 0;
            c5197k2.f20935c = -1;
            c5197k2.f20936d = 0;
        }
        this.f28543k.clear();
        this.f28552t = false;
        C7136l c7136l = this.f28551s;
        if (c7136l != null) {
            c7136l.flush();
        }
        this.f28553u.mo817u();
        while (true) {
            if (i8 >= (c7107t == null ? 1 : c3192l.m5582f())) {
                return;
            }
            this.f28553u.mo810R();
            i8++;
        }
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: g */
    public final void mo12431g(InterfaceC4717v interfaceC4717v, C4719w c4719w, long j8) {
        this.f28540h.m12482h();
        boolean z8 = this.f28531A != -9223372036854775807L;
        Executor executor = this.f28541i;
        if (!z8) {
            executor.execute(new RunnableC7093E(this, j8, 0));
        }
        if (this.f28547o != null) {
            AbstractC3489c.m6426F(this.f28544l.m5582f() > 0);
            m12433i(interfaceC4717v, c4719w, j8, j8 * 1000);
            return;
        }
        if (this.f28548p) {
            m12433i(interfaceC4717v, c4719w, j8, j8 * 1000);
        } else {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.f28543k;
            concurrentLinkedQueue.add(new C7135k0(c4719w, j8));
            long j9 = this.f28531A;
            if (j9 != -9223372036854775807L) {
                if (j8 == j9) {
                    this.f28531A = -9223372036854775807L;
                    executor.execute(new RunnableC7093E(this, j8, 1));
                    m12433i(interfaceC4717v, c4719w, j8, System.nanoTime());
                    concurrentLinkedQueue.clear();
                } else {
                    this.f28553u.mo808A(c4719w);
                }
            }
        }
        this.f28553u.mo810R();
    }

    /* renamed from: h */
    public final boolean m12432h(InterfaceC4717v interfaceC4717v, int i8, int i9) {
        boolean z8 = (this.f28549q == i8 && this.f28550r == i9 && this.f28554v != null) ? false : true;
        ArrayList arrayList = this.f28534b;
        if (z8) {
            this.f28549q = i8;
            this.f28550r = i9;
            C5611A m12448c = AbstractC7105Q.m12448c(i8, i9, arrayList);
            if (!Objects.equals(this.f28554v, m12448c)) {
                this.f28554v = m12448c;
                this.f28541i.execute(new RunnableC0045N(this, 25, m12448c));
            }
        }
        this.f28554v.getClass();
        C4694j0 c4694j0 = this.f28558z;
        C7107T c7107t = this.f28547o;
        if (c4694j0 == null && c7107t == null) {
            AbstractC3489c.m6426F(this.f28532B == null);
            C7136l c7136l = this.f28551s;
            if (c7136l != null) {
                c7136l.mo12425a();
                this.f28551s = null;
            }
            AbstractC5622e.m9364k("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
            return false;
        }
        int i10 = c4694j0 == null ? this.f28554v.f22433a : c4694j0.f18367b;
        int i11 = c4694j0 == null ? this.f28554v.f22434b : c4694j0.f18368c;
        C4689h c4689h = this.f28539g;
        if (c4694j0 != null && this.f28532B == null) {
            this.f28532B = interfaceC4717v.mo5045a(this.f28536d, c4694j0.f18366a, c4689h.f18349c, c4694j0.f18370e);
        }
        if (c7107t != null) {
            this.f28544l.m5581e(interfaceC4717v, i10, i11);
        }
        C7136l c7136l2 = this.f28551s;
        if (c7136l2 != null && (this.f28557y || z8 || this.f28556x)) {
            c7136l2.mo12425a();
            this.f28551s = null;
            this.f28557y = false;
            this.f28556x = false;
        }
        if (this.f28551s == null) {
            C4694j0 c4694j02 = this.f28558z;
            int i12 = c4694j02 == null ? 0 : c4694j02.f18369d;
            C8315N c8315n = new C8315N(4);
            c8315n.m13908e(arrayList);
            if (i12 != 0) {
                float f8 = i12 % 360.0f;
                if (f8 < 0.0f) {
                    f8 += 360.0f;
                }
                c8315n.m13904a(new C7123e0(f8));
            }
            c8315n.m13904a(C7117b0.m12456h(i10, i11));
            C7136l m12469l = C7136l.m12469l(this.f28533a, c8315n.m13918i(), this.f28535c, c4689h, 0);
            C5611A m12448c2 = AbstractC7105Q.m12448c(this.f28549q, this.f28550r, m12469l.f28716i);
            C4694j0 c4694j03 = this.f28558z;
            if (c4694j03 != null) {
                AbstractC3489c.m6426F(m12448c2.f22433a == c4694j03.f18367b);
                AbstractC3489c.m6426F(m12448c2.f22434b == c4694j03.f18368c);
            }
            this.f28551s = m12469l;
            this.f28557y = false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15, types: [U1.w] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* renamed from: i */
    public final void m12433i(InterfaceC4717v interfaceC4717v, C4719w c4719w, long j8, long j9) {
        C4719w c4719w2;
        C7094F c7094f;
        long j10;
        long j11;
        try {
        } catch (C4726z0 e3) {
            e = e3;
        } catch (C5632o e8) {
            e = e8;
        }
        if (j9 != -2) {
            try {
            } catch (C4726z0 e9) {
                e = e9;
                c7094f = this;
                interfaceC4717v = c4719w;
                j10 = j8;
                c7094f.f28541i.execute(new RunnableC0045N(c7094f, e, j10, 27));
                c4719w2 = interfaceC4717v;
                c7094f.f28553u.mo808A(c4719w2);
            } catch (C5632o e10) {
                e = e10;
                c7094f = this;
                interfaceC4717v = c4719w;
                j10 = j8;
                c7094f.f28541i.execute(new RunnableC0045N(c7094f, e, j10, 27));
                c4719w2 = interfaceC4717v;
                c7094f.f28553u.mo808A(c4719w2);
            }
            if (m12432h(interfaceC4717v, c4719w.f18691c, c4719w.f18692d)) {
                try {
                    j11 = this.f28531A;
                } catch (C4726z0 e11) {
                    e = e11;
                    c7094f = this;
                    interfaceC4717v = c4719w;
                    j10 = j8;
                    c7094f.f28541i.execute(new RunnableC0045N(c7094f, e, j10, 27));
                    c4719w2 = interfaceC4717v;
                    c7094f.f28553u.mo808A(c4719w2);
                } catch (C5632o e12) {
                    e = e12;
                    c7094f = this;
                    interfaceC4717v = c4719w;
                    j10 = j8;
                    c7094f.f28541i.execute(new RunnableC0045N(c7094f, e, j10, 27));
                    c4719w2 = interfaceC4717v;
                    c7094f.f28553u.mo808A(c4719w2);
                }
                if (!(j11 != -9223372036854775807L) || j8 == j11) {
                    if (this.f28558z != null) {
                        c7094f = this;
                        j10 = j8;
                        try {
                            c7094f.m12435k(c4719w, j10, j9);
                            c4719w2 = c4719w;
                        } catch (C4726z0 | C5632o e13) {
                            e = e13;
                            interfaceC4717v = c4719w;
                            c7094f.f28541i.execute(new RunnableC0045N(c7094f, e, j10, 27));
                            c4719w2 = interfaceC4717v;
                            c7094f.f28553u.mo808A(c4719w2);
                        }
                    } else {
                        c7094f = this;
                        C4719w c4719w3 = c4719w;
                        c4719w2 = c4719w3;
                        if (c7094f.f28547o != null) {
                            m12436l(c4719w3, j8);
                            c4719w2 = c4719w3;
                        }
                    }
                    c7094f.f28553u.mo808A(c4719w2);
                }
            }
        }
        c7094f = this;
        interfaceC4717v = c4719w;
        j10 = j8;
        c7094f.f28553u.mo808A(interfaceC4717v);
        if (j9 == -2) {
            C0178b c0178b = c7094f.f28555w;
            try {
                c0178b.getClass();
                C7121d0 c7121d0 = (C7121d0) c0178b.f635p;
                if (c7121d0 == null) {
                    return;
                }
                c7121d0.m12457k(j10);
            } catch (C4726z0 e14) {
                e = e14;
                c7094f.f28541i.execute(new RunnableC0045N(c7094f, e, j10, 27));
                c4719w2 = interfaceC4717v;
                c7094f.f28553u.mo808A(c4719w2);
            } catch (C5632o e15) {
                e = e15;
                c7094f.f28541i.execute(new RunnableC0045N(c7094f, e, j10, 27));
                c4719w2 = interfaceC4717v;
                c7094f.f28553u.mo808A(c4719w2);
            }
        }
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: j */
    public final void mo12434j() {
        this.f28540h.m12482h();
        if (!this.f28543k.isEmpty()) {
            AbstractC3489c.m6426F(!this.f28548p);
            this.f28552t = true;
        } else {
            C0178b c0178b = this.f28555w;
            c0178b.getClass();
            c0178b.m450u();
            this.f28552t = false;
        }
    }

    /* renamed from: k */
    public final void m12435k(C4719w c4719w, long j8, long j9) {
        EGLSurface eGLSurface = this.f28532B;
        eGLSurface.getClass();
        C4694j0 c4694j0 = this.f28558z;
        c4694j0.getClass();
        C7136l c7136l = this.f28551s;
        c7136l.getClass();
        EGLContext eGLContext = this.f28537e;
        EGLDisplay eGLDisplay = this.f28536d;
        AbstractC5619b.m9342o(eGLDisplay, eGLContext, eGLSurface, c4694j0.f18367b, c4694j0.f18368c);
        AbstractC5619b.m9333f();
        c7136l.mo12454h(c4719w.f18689a, j8);
        if (j9 == -3) {
            AbstractC3489c.m6426F(j8 != -9223372036854775807L);
            j9 = 1000 * j8;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j9);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        C0178b c0178b = this.f28555w;
        c0178b.getClass();
        C7121d0 c7121d0 = (C7121d0) c0178b.f635p;
        if (c7121d0 != null) {
            c7121d0.m12457k(j8);
        }
        AbstractC7128h.m12463c();
    }

    /* renamed from: l */
    public final void m12436l(C4719w c4719w, long j8) {
        int i8 = 1;
        C4719w m5584h = this.f28544l.m5584h();
        this.f28545m.m8676d(j8);
        AbstractC5619b.m9343p(m5584h.f18690b, m5584h.f18691c, m5584h.f18692d);
        AbstractC5619b.m9333f();
        C7136l c7136l = this.f28551s;
        c7136l.getClass();
        c7136l.mo12454h(c4719w.f18689a, j8);
        this.f28546n.m8676d(AbstractC5619b.m9338k());
        C7107T c7107t = this.f28547o;
        c7107t.getClass();
        C7113Z c7113z = (C7113Z) c7107t.f28580o;
        int i9 = c7107t.f28579n;
        c7113z.getClass();
        AbstractC7128h.m12463c();
        C7148r c7148r = c7113z.f28611p;
        c7148r.getClass();
        C4689h c4689h = c7113z.f28597b;
        synchronized (c7148r) {
            try {
                AbstractC3489c.m6426F(AbstractC5617G.m9302k((SparseArray) c7148r.f28757h, i9));
                C7146q c7146q = (C7146q) ((SparseArray) c7148r.f28757h).get(i9);
                AbstractC3489c.m6426F(!c7146q.f28742b);
                C4689h c4689h2 = C4689h.f18339h;
                if (((C4689h) c7148r.f28762m) == null) {
                    c7148r.f28762m = c4689h;
                }
                AbstractC3489c.m6425E("Mixing different ColorInfos is not supported.", ((C4689h) c7148r.f28762m).equals(c4689h));
                C7135k0 c7135k0 = new C7135k0(m5584h, j8);
                ((C4724y0) c7148r.f28761l).getClass();
                c7146q.f28741a.add(new C7144p(this, c7135k0, new C4724y0()));
                if (i9 == c7148r.f28751b) {
                    c7148r.m12485d();
                } else {
                    c7148r.m12486e(c7146q);
                }
                ((C7147q0) c7148r.f28756g).m12480f(new C7140n(c7148r, i8), true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
