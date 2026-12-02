package p270f2;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.support.v4.media.session.C6062z;
import java.util.Arrays;
import java.util.concurrent.Executor;
import p003A2.C0061c;
import p003A2.RunnableC0045N;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4719w;
import p172U1.C4726z0;
import p172U1.InterfaceC4717v;
import p194W5.C5429g;
import p199X1.AbstractC5619b;
import p199X1.C5632o;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p339m6.EnumC10198w;

/* renamed from: f2.j */
/* loaded from: classes3.dex */
public final class C7132j implements InterfaceC7100L {

    /* renamed from: a */
    public final Context f28696a;

    /* renamed from: b */
    public final C4693j f28697b;

    /* renamed from: c */
    public C7136l f28698c;

    /* renamed from: d */
    public final C4689h f28699d;

    /* renamed from: i */
    public EGLDisplay f28704i;

    /* renamed from: j */
    public int f28705j = -1;

    /* renamed from: k */
    public int f28706k = -1;

    /* renamed from: e */
    public InterfaceC7098J f28700e = new C5429g(10);

    /* renamed from: f */
    public InterfaceC7099K f28701f = new C5429g(11);

    /* renamed from: g */
    public InterfaceC7097I f28702g = new C0061c(27);

    /* renamed from: h */
    public Executor f28703h = EnumC10198w.f43564m;

    public C7132j(Context context, C4693j c4693j, C4689h c4689h) {
        this.f28696a = context;
        this.f28697b = c4693j;
        this.f28699d = c4689h;
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: a */
    public final void mo12425a() {
        C7136l c7136l = this.f28698c;
        if (c7136l != null) {
            c7136l.mo12425a();
        }
        try {
            AbstractC5619b.m9331d();
        } catch (C5632o e3) {
            throw new C4726z0(e3);
        }
    }

    /* renamed from: b */
    public final void m12466b(int i8, int i9) {
        if (this.f28704i == null) {
            this.f28704i = AbstractC5619b.m9347t();
        }
        EGL14.eglGetCurrentContext();
        if (this.f28705j == -1 || this.f28706k == -1) {
            this.f28705j = i8;
            this.f28706k = i9;
        }
        this.f28697b.getClass();
        if (this.f28698c == null) {
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            C7117b0 m12456h = C7117b0.m12456h(this.f28705j, this.f28706k);
            int m13903g = AbstractC8312K.m13903g(4, 1);
            if (m13903g > 4) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[0] = m12456h;
            C8354n0 m13920n = AbstractC8318Q.m13920n(1, objArr);
            C8354n0 c8354n0 = C8354n0.f35980q;
            C4689h c4689h = this.f28699d;
            this.f28698c = C7136l.m12469l(this.f28696a, m13920n, c8354n0, c4689h, c4689h.f18349c == 1 ? 2 : 0);
        }
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: c */
    public final void mo12427c(InterfaceC7098J interfaceC7098J) {
        this.f28700e = interfaceC7098J;
        interfaceC7098J.mo810R();
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: d */
    public final void mo12428d(C4719w c4719w) {
        this.f28700e.mo808A(c4719w);
        this.f28700e.mo810R();
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: e */
    public final void mo12429e(C6062z c6062z) {
        this.f28701f = c6062z;
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: f */
    public final void mo12430f(Executor executor, C7149s c7149s) {
        this.f28702g = c7149s;
        this.f28703h = executor;
    }

    @Override // p270f2.InterfaceC7100L
    public final void flush() {
        C7136l c7136l = this.f28698c;
        if (c7136l != null) {
            c7136l.flush();
        }
        this.f28700e.mo817u();
        this.f28700e.mo810R();
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: g */
    public final void mo12431g(InterfaceC4717v interfaceC4717v, C4719w c4719w, long j8) {
        try {
            m12466b(c4719w.f18691c, c4719w.f18692d);
        } catch (C4726z0 e3) {
            e = e3;
        } catch (C5632o e8) {
            e = e8;
        }
        try {
            this.f28698c.getClass();
            throw null;
        } catch (C4726z0 e9) {
            e = e9;
            this.f28703h.execute(new RunnableC0045N(this, e, j8, 23));
        } catch (C5632o e10) {
            e = e10;
            this.f28703h.execute(new RunnableC0045N(this, e, j8, 23));
        }
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: j */
    public final void mo12434j() {
        this.f28701f.mo809D();
    }
}
