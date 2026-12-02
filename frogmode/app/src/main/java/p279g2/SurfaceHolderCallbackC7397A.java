package p279g2;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.List;
import p003A2.C0039H;
import p003A2.C0070g0;
import p003A2.C0087p;
import p003A2.RunnableC0045N;
import p020C2.InterfaceC0447g;
import p029D2.C0585z;
import p055G2.InterfaceC1211S;
import p129P.AbstractC3489c;
import p164T1.C4476f;
import p164T1.C4478h;
import p172U1.C4657H0;
import p172U1.C4664O;
import p172U1.C4665P;
import p172U1.C4667S;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p190W1.C5215c;
import p199X1.C5614D;
import p199X1.C5637t;
import p288h2.C7540a;
import p288h2.C7543d;
import p288h2.C7545f;
import p288h2.C7546g;
import p288h2.C7547h;
import p297i2.C7761k;
import p297i2.InterfaceC7760j;
import p387s2.InterfaceC10874b;

/* renamed from: g2.A */
/* loaded from: classes3.dex */
public final class SurfaceHolderCallbackC7397A implements InterfaceC1211S, InterfaceC7760j, InterfaceC0447g, InterfaceC10874b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {

    /* renamed from: m */
    public final /* synthetic */ C7402D f30314m;

    public SurfaceHolderCallbackC7397A(C7402D c7402d) {
        this.f30314m = c7402d;
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: B */
    public final void mo8960B(C7436g c7436g) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13069X = c7547h.m13069X((C0039H) c7547h.f31055p.f12847q);
        c7547h.m13073b0(m13069X, 1013, new C0087p(m13069X, 8, c7436g));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: C */
    public final void mo8961C(long j8) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1010, new C7446l(m13072a0, j8));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: G */
    public final void mo8964G(Exception exc) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1029, new C7446l(m13072a0, exc, 23));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: H */
    public final void mo2486H(Exception exc) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1030, new C7446l(m13072a0, exc, 5));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: J */
    public final void mo8966J(C7761k c7761k) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1031, new C0087p(m13072a0, 11, c7761k));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: L */
    public final void mo2487L(C7436g c7436g) {
        C7402D c7402d = this.f30314m;
        c7402d.getClass();
        C7547h c7547h = c7402d.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1015, new C7546g(m13072a0, c7436g, 8));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: N */
    public final void mo2488N(long j8, Object obj) {
        C7402D c7402d = this.f30314m;
        C7547h c7547h = c7402d.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 26, new C0070g0(m13072a0, obj, j8));
        if (c7402d.f30362f0 == obj) {
            c7402d.f30393z.m9387f(26, new C7446l(3));
        }
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: P */
    public final void mo8970P(String str) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1012, new C7546g(m13072a0, str, 14));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: T */
    public final void mo2489T(long j8, long j9, String str) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1016, new C7543d(m13072a0, str, j9, j8, 1));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: U */
    public final void mo8973U(int i8, long j8, long j9) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1011, new C7546g(m13072a0, i8, j8, j9));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: V */
    public final void mo2490V(int i8, long j8) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13069X = c7547h.m13069X((C0039H) c7547h.f31055p.f12847q);
        c7547h.m13073b0(m13069X, 1018, new C7545f(i8, j8, m13069X));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: b */
    public final void mo2491b(C4657H0 c4657h0) {
        C7402D c7402d = this.f30314m;
        c7402d.f30388w0 = c4657h0;
        c7402d.f30393z.m9387f(25, new C0070g0(13, c4657h0));
    }

    @Override // p020C2.InterfaceC0447g
    /* renamed from: c */
    public final void mo183c(C5215c c5215c) {
        C7402D c7402d = this.f30314m;
        c7402d.f30376q0 = c5215c;
        c7402d.f30393z.m9387f(27, new C0070g0(9, c5215c));
    }

    @Override // p020C2.InterfaceC0447g
    /* renamed from: d */
    public final void mo184d(List list) {
        this.f30314m.f30393z.m9387f(27, new C0070g0(12, list));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: e */
    public final void mo2492e(C7436g c7436g) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13069X = c7547h.m13069X((C0039H) c7547h.f31055p.f12847q);
        c7547h.m13073b0(m13069X, 1020, new C0070g0(m13069X, (Object) c7436g, 16));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: e0 */
    public final void mo8982e0(long j8, long j9, String str) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1008, new C7543d(m13072a0, str, j9, j8, 0));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: f */
    public final void mo8983f(C7761k c7761k) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1032, new C7546g(m13072a0, c7761k, 22));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: h */
    public final void mo2493h(String str) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1019, new C7446l(m13072a0, str, 11));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: l */
    public final void mo8990l(boolean z8) {
        C7402D c7402d = this.f30314m;
        if (c7402d.f30374p0 == z8) {
            return;
        }
        c7402d.f30374p0 = z8;
        c7402d.f30393z.m9387f(23, new C4478h(2, z8));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: m */
    public final void mo8991m(int i8) {
        C0585z c0585z = this.f30314m.f30348R;
        C4476f c4476f = new C4476f(i8, 4);
        c0585z.getClass();
        AbstractC3489c.m6426F(Looper.myLooper() == ((C5614D) c0585z.f2097c).f22438a.getLooper());
        c0585z.f2095a++;
        c0585z.m1443j(new RunnableC0045N(c0585z, 16, c4476f));
        c0585z.m1448o(Integer.valueOf(i8));
    }

    @Override // p387s2.InterfaceC10874b
    /* renamed from: o */
    public final void mo12775o(C4667S c4667s) {
        C7402D c7402d = this.f30314m;
        C4664O m7722a = c7402d.f30390x0.m7722a();
        int i8 = 0;
        while (true) {
            InterfaceC4666Q[] interfaceC4666QArr = c4667s.f18235a;
            if (i8 >= interfaceC4666QArr.length) {
                break;
            }
            interfaceC4666QArr[i8].mo7207a(m7722a);
            i8++;
        }
        c7402d.f30390x0 = new C4665P(m7722a);
        C4665P m12792c1 = c7402d.m12792c1();
        boolean equals = m12792c1.equals(c7402d.f30360d0);
        C5637t c5637t = c7402d.f30393z;
        if (!equals) {
            c7402d.f30360d0 = m12792c1;
            c5637t.m9384c(14, new C0070g0(10, this));
        }
        c5637t.m9384c(28, new C0070g0(11, c4667s));
        c5637t.m9383b();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i8, int i9) {
        C7402D c7402d = this.f30314m;
        c7402d.getClass();
        Surface surface = new Surface(surfaceTexture);
        c7402d.m12813z1(surface);
        c7402d.f30363g0 = surface;
        c7402d.m12803p1(i8, i9);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C7402D c7402d = this.f30314m;
        c7402d.m12813z1(null);
        c7402d.m12803p1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i8, int i9) {
        this.f30314m.m12803p1(i8, i9);
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: p */
    public final void mo2494p(int i8, long j8) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13069X = c7547h.m13069X((C0039H) c7547h.f31055p.f12847q);
        c7547h.m13073b0(m13069X, 1021, new C7546g(i8, j8, m13069X));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: r */
    public final void mo8994r(C4711s c4711s, C7438h c7438h) {
        C7402D c7402d = this.f30314m;
        c7402d.getClass();
        C7547h c7547h = c7402d.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1009, new C0087p(m13072a0, c4711s, c7438h));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i8, int i9, int i10) {
        this.f30314m.m12803p1(i9, i10);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C7402D c7402d = this.f30314m;
        if (c7402d.f30366j0) {
            c7402d.m12813z1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C7402D c7402d = this.f30314m;
        if (c7402d.f30366j0) {
            c7402d.m12813z1(null);
        }
        c7402d.m12803p1(0, 0);
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: t */
    public final void mo8995t(C7436g c7436g) {
        C7402D c7402d = this.f30314m;
        c7402d.getClass();
        C7547h c7547h = c7402d.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1007, new C7446l(m13072a0, c7436g, 27));
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: x */
    public final void mo8998x(Exception exc) {
        C7547h c7547h = this.f30314m.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1014, new C7546g(m13072a0, exc, 12));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: y */
    public final void mo2495y(C4711s c4711s, C7438h c7438h) {
        C7402D c7402d = this.f30314m;
        c7402d.getClass();
        C7547h c7547h = c7402d.f30336F;
        C7540a m13072a0 = c7547h.m13072a0();
        c7547h.m13073b0(m13072a0, 1017, new C7546g(m13072a0, c4711s, c7438h, 4));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
