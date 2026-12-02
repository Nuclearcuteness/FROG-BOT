package p270f2;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.os.Build;
import android.support.v4.media.session.C6062z;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import p003A2.RunnableC0045N;
import p007A7.C0178b;
import p011B2.C0320d;
import p055G2.RunnableC1218c;
import p129P.AbstractC3489c;
import p159S4.C4115U0;
import p172U1.AbstractC4663N;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4694j0;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4715u;
import p172U1.C4726z0;
import p172U1.InterfaceC4647C0;
import p172U1.InterfaceC4649D0;
import p172U1.InterfaceC4703o;
import p172U1.InterfaceC4717v;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.C5625h;
import p199X1.C5626i;
import p199X1.C5632o;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p349o.AbstractC10303E;

/* renamed from: f2.z */
/* loaded from: classes3.dex */
public final class C7156z implements InterfaceC4649D0 {

    /* renamed from: y */
    public static final /* synthetic */ int f28796y = 0;

    /* renamed from: b */
    public final Context f28797b;

    /* renamed from: c */
    public final InterfaceC4717v f28798c;

    /* renamed from: d */
    public final boolean f28799d;

    /* renamed from: e */
    public final EGLDisplay f28800e;

    /* renamed from: f */
    public final C7103O f28801f;

    /* renamed from: g */
    public final C7147q0 f28802g;

    /* renamed from: h */
    public final InterfaceC4647C0 f28803h;

    /* renamed from: i */
    public final Executor f28804i;

    /* renamed from: j */
    public final boolean f28805j;

    /* renamed from: k */
    public final C7094F f28806k;

    /* renamed from: m */
    public final C5625h f28808m;

    /* renamed from: n */
    public C7155y f28809n;

    /* renamed from: o */
    public C7155y f28810o;

    /* renamed from: p */
    public boolean f28811p;

    /* renamed from: s */
    public final C4689h f28814s;

    /* renamed from: t */
    public final C4693j f28815t;

    /* renamed from: u */
    public final C7121d0 f28816u;

    /* renamed from: v */
    public volatile C4715u f28817v;

    /* renamed from: w */
    public volatile boolean f28818w;

    /* renamed from: x */
    public volatile boolean f28819x;

    /* renamed from: q */
    public final ArrayList f28812q = new ArrayList();

    /* renamed from: r */
    public final Object f28813r = new Object();

    /* renamed from: l */
    public final ArrayList f28807l = new ArrayList();

    static {
        AbstractC4663N.m7716a("media3.effect");
    }

    public C7156z(Context context, InterfaceC4717v interfaceC4717v, boolean z8, EGLDisplay eGLDisplay, C7103O c7103o, C7147q0 c7147q0, InterfaceC4647C0 interfaceC4647C0, Executor executor, C7094F c7094f, boolean z9, C4689h c4689h, C4693j c4693j, C7121d0 c7121d0) {
        this.f28797b = context;
        this.f28798c = interfaceC4717v;
        this.f28799d = z8;
        this.f28800e = eGLDisplay;
        this.f28801f = c7103o;
        this.f28802g = c7147q0;
        this.f28803h = interfaceC4647C0;
        this.f28804i = executor;
        this.f28805j = z9;
        this.f28814s = c4689h;
        this.f28816u = c7121d0;
        this.f28815t = c4693j;
        this.f28806k = c7094f;
        C5625h c5625h = new C5625h();
        this.f28808m = c5625h;
        c5625h.m9377g();
        C0178b c0178b = new C0178b(this, executor, interfaceC4647C0, c7147q0, c7121d0);
        c7094f.f28540h.m12482h();
        c7094f.f28555w = c0178b;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0389  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12490a(C7155y c7155y, boolean z8) {
        String str;
        String glGetString;
        C7136l c7136l;
        C7136l c7136l2;
        C0320d c0320d;
        boolean z9;
        boolean z10;
        C4689h c4689h = c7155y.f28793b.f18538D;
        c4689h.getClass();
        C4689h c4689h2 = this.f28814s;
        if (C4689h.m7773g(c4689h)) {
            AbstractC3489c.m6489z(c4689h.f18347a == 6);
        }
        if (C4689h.m7773g(c4689h) || C4689h.m7773g(c4689h2)) {
            try {
                if (AbstractC5619b.m9346s() != 3) {
                    throw new C4726z0("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (C5632o e3) {
                throw C4726z0.m7823a(e3);
            }
        }
        AbstractC3489c.m6489z(c4689h.m7777e());
        AbstractC3489c.m6489z(c4689h.f18349c != 1);
        AbstractC3489c.m6489z(c4689h2.m7777e());
        int i8 = c4689h2.f18349c;
        AbstractC3489c.m6489z(i8 != 1);
        if (C4689h.m7773g(c4689h) != C4689h.m7773g(c4689h2)) {
            int i9 = c4689h.f18347a;
            int i10 = c4689h2.f18347a;
            AbstractC3489c.m6489z((i9 == 6 && i10 != 6 && C4689h.m7773g(c4689h) && (i8 == 10 || i8 == 3)) || (c4689h.equals(C4689h.f18340i) && i10 == 6 && C4689h.m7773g(c4689h2)));
        }
        if (z8 || !this.f28812q.equals(c7155y.f28794c)) {
            if (!this.f28807l.isEmpty()) {
                for (int i11 = this.f28816u == null ? 0 : 1; i11 < this.f28807l.size(); i11++) {
                    ((InterfaceC7100L) this.f28807l.get(i11)).mo12425a();
                }
                this.f28807l.clear();
            }
            C7121d0 c7121d0 = this.f28816u;
            if (c7121d0 != null) {
                this.f28807l.add(c7121d0);
            }
            C8315N c8315n = new C8315N(4);
            c8315n.m13908e(c7155y.f28794c);
            C4693j c4693j = this.f28815t;
            if (c4693j != C4693j.f18364n) {
                c8315n.m13904a(new C7130i(c4693j, this.f28814s));
            }
            ArrayList arrayList = this.f28807l;
            Context context = this.f28797b;
            C8354n0 m13918i = c8315n.m13918i();
            C4689h c4689h3 = this.f28814s;
            C7094F c7094f = this.f28806k;
            C8315N c8315n2 = new C8315N(4);
            C8315N c8315n3 = new C8315N(4);
            C8315N c8315n4 = new C8315N(4);
            for (int i12 = 0; i12 < m13918i.f35982p; i12++) {
                InterfaceC4703o interfaceC4703o = (InterfaceC4703o) m13918i.get(i12);
                AbstractC3489c.m6488y("DefaultVideoFrameProcessor only supports GlEffects", interfaceC4703o instanceof InterfaceC7096H);
                InterfaceC7096H interfaceC7096H = (InterfaceC7096H) interfaceC4703o;
                if (interfaceC7096H instanceof InterfaceC7104P) {
                    c8315n3.m13904a((InterfaceC7104P) interfaceC7096H);
                } else {
                    boolean m7773g = C4689h.m7773g(c4689h3);
                    C8354n0 m13918i2 = c8315n3.m13918i();
                    C8354n0 m13918i3 = c8315n4.m13918i();
                    if (!m13918i2.isEmpty() || !m13918i3.isEmpty()) {
                        c8315n2.m13904a(C7136l.m12468k(context, m13918i2, m13918i3, m7773g));
                        c8315n3 = new C8315N(4);
                        c8315n4 = new C8315N(4);
                    }
                    c8315n2.m13904a(interfaceC7096H.mo12437a(context, m7773g));
                }
            }
            C8354n0 m13918i4 = c8315n3.m13918i();
            C8354n0 m13918i5 = c8315n4.m13918i();
            c7094f.f28540h.m12482h();
            ArrayList arrayList2 = c7094f.f28534b;
            arrayList2.clear();
            arrayList2.addAll(m13918i4);
            ArrayList arrayList3 = c7094f.f28535c;
            arrayList3.clear();
            arrayList3.addAll(m13918i5);
            c7094f.f28556x = true;
            arrayList.addAll(c8315n2.m13918i());
            this.f28801f.f28574i = (InterfaceC7100L) AbstractC8367u.m13986o(this.f28807l, this.f28806k);
            InterfaceC4717v interfaceC4717v = this.f28798c;
            ArrayList arrayList4 = this.f28807l;
            C7094F c7094f2 = this.f28806k;
            C7147q0 c7147q0 = this.f28802g;
            InterfaceC4647C0 interfaceC4647C0 = this.f28803h;
            Executor executor = this.f28804i;
            ArrayList arrayList5 = new ArrayList(arrayList4);
            arrayList5.add(c7094f2);
            int i13 = 0;
            while (i13 < arrayList5.size() - 1) {
                InterfaceC7100L interfaceC7100L = (InterfaceC7100L) arrayList5.get(i13);
                i13++;
                InterfaceC7100L interfaceC7100L2 = (InterfaceC7100L) arrayList5.get(i13);
                C6062z c6062z = new C6062z(interfaceC4717v, interfaceC7100L, interfaceC7100L2, c7147q0);
                interfaceC7100L.mo12429e(c6062z);
                interfaceC7100L.mo12430f(executor, new C7149s(interfaceC4647C0, 0));
                interfaceC7100L2.mo12427c(c6062z);
            }
            this.f28812q.clear();
            this.f28812q.addAll(c7155y.f28794c);
        }
        C7103O c7103o = this.f28801f;
        int i14 = c7155y.f28792a;
        C4715u c4715u = new C4715u(c7155y.f28793b, c7155y.f28795d);
        AbstractC3489c.m6427G((InterfaceC7100L) c7103o.f28574i);
        SparseArray sparseArray = (SparseArray) c7103o.f28573h;
        AbstractC3489c.m6425E("Input type not registered: " + i14, AbstractC5617G.m9302k(sparseArray, i14));
        for (int i15 = 0; i15 < sparseArray.size(); i15++) {
            C0320d c0320d2 = ((C7102N) sparseArray.get(sparseArray.keyAt(i15))).f28564c;
            if (c0320d2 != null) {
                c0320d2.f1022n = false;
            }
        }
        C7102N c7102n = (C7102N) sparseArray.get(i14);
        C4689h c4689h4 = c4715u.f18589a.f18538D;
        c4689h4.getClass();
        int i16 = c4689h4.f18349c;
        str = "shaders/vertex_shader_transformation_es3.glsl";
        C4689h c4689h5 = (C4689h) c7103o.f28568c;
        Context context2 = c7103o.f28566a;
        if (i14 != 1) {
            if (i14 == 2 || i14 == 3) {
                C8354n0 c8354n0 = C7136l.f28712w;
                AbstractC3489c.m6426F(i16 != 2 || i14 == 2);
                boolean m7773g2 = C4689h.m7773g(c4689h4);
                if (i14 == 2) {
                    z9 = m7773g2;
                    if (c4689h5.f18347a == 6) {
                        z10 = true;
                        if (!z9 && !z10) {
                            str = "shaders/vertex_shader_transformation_es2.glsl";
                        }
                        C4115U0 m12470m = C7136l.m12470m(context2, str, !z10 ? "shaders/fragment_shader_transformation_ultra_hdr_es3.glsl" : z9 ? "shaders/fragment_shader_transformation_hdr_internal_es3.glsl" : "shaders/fragment_shader_transformation_sdr_internal_es2.glsl");
                        if (!z10) {
                            AbstractC3489c.m6489z(z9 || i16 == 2 || i16 == 3);
                            m12470m.m7299C(i16, "uInputColorTransfer");
                        }
                        if (z9) {
                            m12470m.m7299C(c4689h5.f18347a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                        }
                        C8354n0 c8354n02 = C8354n0.f35980q;
                        if (i14 == 2) {
                            c8354n02 = AbstractC8318Q.m13924t(new C7134k());
                        }
                        c7136l = C7136l.m12471n(m12470m, c4689h4, c4689h5, c8354n02);
                        c7136l.f28621e = (Executor) c7103o.f28572g;
                        c7136l.f28620d = (C7149s) c7103o.f28571f;
                        c7136l2 = c7102n.f28563b;
                        if (c7136l2 != null) {
                            c7136l2.mo12425a();
                        }
                        c7102n.f28563b = c7136l;
                        AbstractC7133j0 abstractC7133j0 = c7102n.f28562a;
                        abstractC7133j0.mo12421m(c7136l);
                        c7136l.mo12427c(abstractC7133j0);
                        C7136l c7136l3 = c7102n.f28563b;
                        c7136l3.getClass();
                        C0320d c0320d3 = new C0320d((InterfaceC4717v) c7103o.f28569d, c7136l3, (InterfaceC7100L) c7103o.f28574i, (C7147q0) c7103o.f28570e);
                        c7102n.f28564c = c0320d3;
                        C7136l c7136l4 = c7102n.f28563b;
                        c7136l4.getClass();
                        c7136l4.f28619c = c0320d3;
                        c0320d = c7102n.f28564c;
                        if (c0320d != null) {
                            c0320d.f1022n = true;
                        }
                        InterfaceC7100L interfaceC7100L3 = (InterfaceC7100L) c7103o.f28574i;
                        c0320d.getClass();
                        interfaceC7100L3.mo12427c(c0320d);
                        c7103o.f28575j = abstractC7133j0;
                        abstractC7133j0.mo12420j(c4715u, i14 == 4);
                        this.f28808m.m9377g();
                        synchronized (this.f28813r) {
                        }
                        this.f28804i.execute(new RunnableC1218c(this, 15, c7155y));
                        C7155y c7155y2 = this.f28809n;
                        if (c7155y2 == null || c7155y.f28793b.f18575y != c7155y2.f28793b.f18575y) {
                            this.f28804i.execute(new RunnableC0045N(this, 24, c7155y));
                        }
                        this.f28809n = c7155y;
                        return;
                    }
                } else {
                    z9 = m7773g2;
                }
                z10 = false;
                if (!z9) {
                    str = "shaders/vertex_shader_transformation_es2.glsl";
                }
                C4115U0 m12470m2 = C7136l.m12470m(context2, str, !z10 ? "shaders/fragment_shader_transformation_ultra_hdr_es3.glsl" : z9 ? "shaders/fragment_shader_transformation_hdr_internal_es3.glsl" : "shaders/fragment_shader_transformation_sdr_internal_es2.glsl");
                if (!z10) {
                }
                if (z9) {
                }
                C8354n0 c8354n022 = C8354n0.f35980q;
                if (i14 == 2) {
                }
                c7136l = C7136l.m12471n(m12470m2, c4689h4, c4689h5, c8354n022);
                c7136l.f28621e = (Executor) c7103o.f28572g;
                c7136l.f28620d = (C7149s) c7103o.f28571f;
                c7136l2 = c7102n.f28563b;
                if (c7136l2 != null) {
                }
                c7102n.f28563b = c7136l;
                AbstractC7133j0 abstractC7133j02 = c7102n.f28562a;
                abstractC7133j02.mo12421m(c7136l);
                c7136l.mo12427c(abstractC7133j02);
                C7136l c7136l32 = c7102n.f28563b;
                c7136l32.getClass();
                C0320d c0320d32 = new C0320d((InterfaceC4717v) c7103o.f28569d, c7136l32, (InterfaceC7100L) c7103o.f28574i, (C7147q0) c7103o.f28570e);
                c7102n.f28564c = c0320d32;
                C7136l c7136l42 = c7102n.f28563b;
                c7136l42.getClass();
                c7136l42.f28619c = c0320d32;
                c0320d = c7102n.f28564c;
                if (c0320d != null) {
                }
                InterfaceC7100L interfaceC7100L32 = (InterfaceC7100L) c7103o.f28574i;
                c0320d.getClass();
                interfaceC7100L32.mo12427c(c0320d);
                c7103o.f28575j = abstractC7133j02;
                abstractC7133j02.mo12420j(c4715u, i14 == 4);
                this.f28808m.m9377g();
                synchronized (this.f28813r) {
                }
            } else if (i14 != 4) {
                throw new C4726z0(AbstractC10303E.m16467u(i14, "Unsupported input type "));
            }
        }
        C8354n0 c8354n03 = C7136l.f28712w;
        boolean m7773g3 = C4689h.m7773g(c4689h4);
        C4115U0 m12470m3 = C7136l.m12470m(context2, m7773g3 ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl", m7773g3 ? "shaders/fragment_shader_transformation_external_yuv_es3.glsl" : "shaders/fragment_shader_transformation_sdr_external_es2.glsl");
        if (m7773g3) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay m9347t = AbstractC5619b.m9347t();
                    EGLContext m9336i = AbstractC5619b.m9336i(EGL14.EGL_NO_CONTEXT, m9347t, 2, AbstractC5619b.f22461b);
                    AbstractC5619b.m9337j(m9336i, m9347t);
                    glGetString = GLES20.glGetString(7939);
                    AbstractC5619b.m9340m(m9336i, m9347t);
                } catch (C5632o unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                m12470m3.m7297A("uYuvToRgbColorTransform", c4689h4.f18348b == 1 ? C7136l.f28713x : C7136l.f28714y);
                m12470m3.m7299C(i16, "uInputColorTransfer");
                m12470m3.m7299C(c4689h5.f18347a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new C4726z0("The EXT_YUV_target extension is required for HDR editing input.");
        }
        m12470m3.f15183o = c7103o.f28567b;
        c7136l = C7136l.m12471n(m12470m3, c4689h4, c4689h5, C8354n0.f35980q);
        c7136l.f28621e = (Executor) c7103o.f28572g;
        c7136l.f28620d = (C7149s) c7103o.f28571f;
        c7136l2 = c7102n.f28563b;
        if (c7136l2 != null) {
        }
        c7102n.f28563b = c7136l;
        AbstractC7133j0 abstractC7133j022 = c7102n.f28562a;
        abstractC7133j022.mo12421m(c7136l);
        c7136l.mo12427c(abstractC7133j022);
        C7136l c7136l322 = c7102n.f28563b;
        c7136l322.getClass();
        C0320d c0320d322 = new C0320d((InterfaceC4717v) c7103o.f28569d, c7136l322, (InterfaceC7100L) c7103o.f28574i, (C7147q0) c7103o.f28570e);
        c7102n.f28564c = c0320d322;
        C7136l c7136l422 = c7102n.f28563b;
        c7136l422.getClass();
        c7136l422.f28619c = c0320d322;
        c0320d = c7102n.f28564c;
        if (c0320d != null) {
        }
        InterfaceC7100L interfaceC7100L322 = (InterfaceC7100L) c7103o.f28574i;
        c0320d.getClass();
        interfaceC7100L322.mo12427c(c0320d);
        c7103o.f28575j = abstractC7133j022;
        abstractC7133j022.mo12420j(c4715u, i14 == 4);
        this.f28808m.m9377g();
        synchronized (this.f28813r) {
        }
    }

    /* renamed from: b */
    public final void m12491b() {
        C7155y c7155y;
        this.f28802g.m12482h();
        synchronized (this.f28813r) {
            try {
                c7155y = this.f28810o;
                if (c7155y != null) {
                    this.f28810o = null;
                } else {
                    c7155y = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c7155y != null) {
            m12490a(c7155y, false);
        }
    }

    /* renamed from: c */
    public final void m12492c() {
        if (((AbstractC7133j0) this.f28801f.f28575j) != null) {
            this.f28818w = false;
            try {
                AbstractC7133j0 abstractC7133j0 = (AbstractC7133j0) this.f28801f.f28575j;
                AbstractC3489c.m6427G(abstractC7133j0);
                abstractC7133j0.mo12413a();
                this.f28802g.m12475a();
                abstractC7133j0.mo12419i();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                C7151u c7151u = new C7151u(0, countDownLatch);
                synchronized (abstractC7133j0.f28708n) {
                    abstractC7133j0.f28709o = c7151u;
                }
                C7147q0 c7147q0 = this.f28802g;
                C7094F c7094f = this.f28806k;
                Objects.requireNonNull(c7094f);
                c7147q0.m12480f(new C7151u(1, c7094f), true);
                countDownLatch.await();
                abstractC7133j0.m12467k(null);
                this.f28802g.m12477c(new C7152v(this, 0));
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                this.f28804i.execute(new RunnableC7150t(this, e3, 1));
            }
        }
    }

    /* renamed from: d */
    public final boolean m12493d(Bitmap bitmap, C5626i c5626i) {
        boolean hasGainmap;
        AbstractC3489c.m6426F(!this.f28818w);
        boolean z8 = false;
        if (!this.f28808m.m9376f() || this.f28819x) {
            return false;
        }
        if (C4689h.m7773g(this.f28814s)) {
            if (Build.VERSION.SDK_INT >= 34) {
                hasGainmap = bitmap.hasGainmap();
                if (hasGainmap) {
                    z8 = true;
                }
            }
            AbstractC3489c.m6488y("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z8);
        }
        C4715u c4715u = this.f28817v;
        c4715u.getClass();
        AbstractC7133j0 abstractC7133j0 = (AbstractC7133j0) this.f28801f.f28575j;
        AbstractC3489c.m6427G(abstractC7133j0);
        abstractC7133j0.mo12458e(bitmap, c4715u, c5626i);
        return true;
    }

    /* renamed from: e */
    public final boolean m12494e() {
        AbstractC3489c.m6426F(!this.f28818w);
        AbstractC3489c.m6428H(this.f28817v, "registerInputStream must be called before registering input frames");
        if (!this.f28808m.m9376f() || this.f28819x) {
            return false;
        }
        AbstractC7133j0 abstractC7133j0 = (AbstractC7133j0) this.f28801f.f28575j;
        AbstractC3489c.m6427G(abstractC7133j0);
        abstractC7133j0.mo12417g(this.f28817v);
        return true;
    }

    /* renamed from: f */
    public final void m12495f(int i8, long j8, C4711s c4711s, List list) {
        C4711s c4711s2;
        if (this.f28819x) {
            return;
        }
        if (i8 != 1 && i8 != 2 && i8 != 3 && i8 != 4) {
            throw new IllegalArgumentException(String.valueOf(i8));
        }
        AbstractC7128h.m12462b();
        float f8 = c4711s.f18535A;
        if (f8 > 1.0f) {
            C4709r m7810a = c4711s.m7810a();
            m7810a.f18487t = (int) (c4711s.f18571u * f8);
            m7810a.f18493z = 1.0f;
            c4711s2 = new C4711s(m7810a);
        } else if (f8 < 1.0f) {
            C4709r m7810a2 = c4711s.m7810a();
            m7810a2.f18488u = (int) (c4711s.f18572v / f8);
            m7810a2.f18493z = 1.0f;
            c4711s2 = new C4711s(m7810a2);
        } else {
            c4711s2 = c4711s;
        }
        this.f28817v = new C4715u(c4711s2, j8);
        try {
            this.f28808m.m9371a();
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            this.f28804i.execute(new RunnableC7150t(this, e3, 0));
        }
        synchronized (this.f28813r) {
            try {
                C7155y c7155y = new C7155y(i8, j8, c4711s, list);
                if (this.f28811p) {
                    this.f28810o = c7155y;
                    this.f28808m.m9375e();
                    AbstractC7133j0 abstractC7133j0 = (AbstractC7133j0) this.f28801f.f28575j;
                    abstractC7133j0.getClass();
                    abstractC7133j0.mo12422n();
                } else {
                    this.f28811p = true;
                    this.f28808m.m9375e();
                    this.f28802g.m12480f(new C7124f(this, 1, c7155y), true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public final void m12496g() {
        this.f28819x = true;
        try {
            this.f28802g.m12479e(new C7152v(this, 1));
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e3);
        }
    }

    /* renamed from: h */
    public final void m12497h(C4694j0 c4694j0) {
        C7094F c7094f = this.f28806k;
        c7094f.getClass();
        try {
            c7094f.f28540h.m12477c(new C7124f(c7094f, 3, c4694j0));
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            c7094f.f28541i.execute(new RunnableC0045N(c7094f, 26, e3));
        }
    }

    /* renamed from: i */
    public final void m12498i() {
        AbstractC7128h.m12463c();
        AbstractC3489c.m6426F(!this.f28818w);
        this.f28818w = true;
        if (this.f28819x) {
            return;
        }
        AbstractC7133j0 abstractC7133j0 = (AbstractC7133j0) this.f28801f.f28575j;
        abstractC7133j0.getClass();
        abstractC7133j0.mo12422n();
    }
}
