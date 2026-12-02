package p270f2;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p172U1.C4715u;
import p172U1.C4719w;
import p172U1.C4726z0;
import p172U1.InterfaceC4717v;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5632o;
import p199X1.ThreadFactoryC5616F;

/* renamed from: f2.D */
/* loaded from: classes3.dex */
public final class C7092D extends AbstractC7133j0 {

    /* renamed from: I */
    public static final int[] f28506I = {2, 3, 6, 7, 8, 9, 11, 14};

    /* renamed from: J */
    public static final int[] f28507J = {1920, 1088};

    /* renamed from: K */
    public static final long f28508K;

    /* renamed from: A */
    public boolean f28509A;

    /* renamed from: B */
    public C4715u f28510B;

    /* renamed from: C */
    public C4715u f28511C;

    /* renamed from: D */
    public boolean f28512D;

    /* renamed from: E */
    public ScheduledFuture f28513E;

    /* renamed from: F */
    public CountDownLatch f28514F;

    /* renamed from: G */
    public volatile boolean f28515G;

    /* renamed from: H */
    public volatile RuntimeException f28516H;

    /* renamed from: p */
    public final InterfaceC4717v f28517p;

    /* renamed from: q */
    public C7136l f28518q;

    /* renamed from: r */
    public final int f28519r;

    /* renamed from: s */
    public final Surface f28520s;

    /* renamed from: t */
    public final SurfaceTexture f28521t;

    /* renamed from: u */
    public final float[] f28522u;

    /* renamed from: v */
    public final ConcurrentLinkedQueue f28523v;

    /* renamed from: w */
    public final ScheduledExecutorService f28524w;

    /* renamed from: x */
    public final boolean f28525x;

    /* renamed from: y */
    public int f28526y;

    /* renamed from: z */
    public int f28527z;

    static {
        f28508K = AbstractC5617G.m9273R() ? 20000L : 500L;
    }

    public C7092D(InterfaceC4717v interfaceC4717v, final C7147q0 c7147q0, boolean z8, boolean z9) {
        super(c7147q0);
        this.f28517p = interfaceC4717v;
        this.f28512D = z8;
        this.f28525x = z9;
        try {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            AbstractC5619b.m9331d();
            int i8 = iArr[0];
            AbstractC5619b.m9329b(36197, i8, 9729);
            this.f28519r = i8;
            SurfaceTexture surfaceTexture = new SurfaceTexture(i8);
            this.f28521t = surfaceTexture;
            this.f28522u = new float[16];
            this.f28523v = new ConcurrentLinkedQueue();
            this.f28524w = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC5616F("ExtTexMgr:Timer", 0));
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: f2.C
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    C7092D c7092d = C7092D.this;
                    c7092d.getClass();
                    c7147q0.m12480f(new C7090B(c7092d, 4), false);
                }
            });
            this.f28520s = new Surface(surfaceTexture);
        } catch (C5632o e3) {
            throw new C4726z0(e3);
        }
    }

    /* renamed from: o */
    public static float m12411o(int i8, float f8) {
        int i9 = i8;
        for (int i10 = 2; i10 <= 256; i10 *= 2) {
            int i11 = (((i8 + i10) - 1) / i10) * i10;
            if (m12412r(f8, i11, i8) < m12412r(f8, i9, i8)) {
                i9 = i11;
            }
        }
        int[] iArr = f28507J;
        for (int i12 = 0; i12 < 2; i12++) {
            int i13 = iArr[i12];
            if (i13 >= i8 && m12412r(f8, i13, i8) < m12412r(f8, i9, i8)) {
                i9 = i13;
            }
        }
        return m12412r(f8, i9, i8) > 1.0E-9f ? f8 : i8 / i9;
    }

    /* renamed from: r */
    public static float m12412r(float f8, int i8, int i9) {
        float f9 = 1.0f;
        for (int i10 = 0; i10 <= 2; i10++) {
            float f10 = ((i9 - i10) / i8) - f8;
            if (Math.abs(f10) < f9) {
                f9 = Math.abs(f10);
            }
        }
        return f9;
    }

    @Override // p270f2.AbstractC7133j0, p270f2.InterfaceC7098J
    /* renamed from: A */
    public final void mo808A(C4719w c4719w) {
        this.f28707m.m12480f(new C7090B(this, 5), true);
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: R */
    public final void mo810R() {
        this.f28707m.m12480f(new C7090B(this, 6), true);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: a */
    public final void mo12413a() {
        this.f28515G = true;
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: b */
    public final void mo12414b() {
        this.f28526y = 0;
        this.f28510B = null;
        this.f28523v.clear();
        this.f28511C = null;
        super.mo12414b();
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: c */
    public final Surface mo12415c() {
        return this.f28520s;
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: d */
    public final int mo12416d() {
        return this.f28523v.size();
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: g */
    public final void mo12417g(C4715u c4715u) {
        this.f28511C = c4715u;
        if (!this.f28512D) {
            this.f28523v.add(c4715u);
        }
        this.f28707m.m12480f(new C7090B(this, 1), true);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: h */
    public final void mo12418h() {
        this.f28521t.release();
        this.f28520s.release();
        this.f28524w.shutdownNow();
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: i */
    public final void mo12419i() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f28514F = countDownLatch;
        this.f28707m.m12480f(new C7090B(this, 3), true);
        try {
            if (!countDownLatch.await(f28508K, TimeUnit.MILLISECONDS)) {
                AbstractC5622e.m9364k("ExtTexMgr", "Timeout reached while waiting for latch to be unblocked.");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            AbstractC5622e.m9364k("ExtTexMgr", "Interrupted when waiting for MediaCodec frames to arrive.");
        }
        this.f28514F = null;
        if (this.f28516H != null) {
            throw this.f28516H;
        }
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: j */
    public final void mo12420j(C4715u c4715u, boolean z8) {
        this.f28512D = z8;
        if (z8) {
            this.f28511C = c4715u;
            SurfaceTexture surfaceTexture = this.f28521t;
            C4711s c4711s = c4715u.f18589a;
            surfaceTexture.setDefaultBufferSize(c4711s.f18571u, c4711s.f18572v);
        }
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: m */
    public final void mo12421m(C7136l c7136l) {
        this.f28707m.m12480f(new C7124f(this, 2, c7136l), true);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: n */
    public final void mo12422n() {
        this.f28707m.m12480f(new C7090B(this, 2), true);
    }

    /* renamed from: p */
    public final void m12423p() {
        if (this.f28526y == 0 || this.f28527z == 0 || this.f28510B != null) {
            return;
        }
        this.f28521t.updateTexImage();
        this.f28527z--;
        C4715u c4715u = (C4715u) this.f28523v.element();
        this.f28510B = c4715u;
        this.f28526y--;
        this.f28521t.getTransformMatrix(this.f28522u);
        long timestamp = (this.f28521t.getTimestamp() / 1000) + c4715u.f18590b;
        if (this.f28525x) {
            float[] fArr = this.f28522u;
            C4711s c4711s = c4715u.f18589a;
            int i8 = c4711s.f18571u;
            int i9 = c4711s.f18572v;
            int i10 = fArr.length != 16 ? 1 : 0;
            int[] iArr = f28506I;
            for (int i11 = 0; i11 < 8; i11++) {
                i10 |= Math.abs(fArr[iArr[i11]]) > 1.0E-9f ? 1 : 0;
            }
            int i12 = i10 | (Math.abs(fArr[10] - 1.0f) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[15] - 1.0f) > 1.0E-9f ? 1 : 0);
            char c6 = '\r';
            char c8 = '\f';
            char c9 = 4;
            if (Math.abs(fArr[0]) > 1.0E-9f && Math.abs(fArr[5]) > 1.0E-9f) {
                r1 = (Math.abs(fArr[4]) <= 1.0E-9f ? 0 : 1) | i12 | (Math.abs(fArr[1]) > 1.0E-9f ? 1 : 0);
                c6 = '\f';
                c8 = '\r';
                c9 = 5;
            } else if (Math.abs(fArr[1]) <= 1.0E-9f || Math.abs(fArr[4]) <= 1.0E-9f) {
                r11 = -1;
                c6 = 65535;
                c8 = 65535;
                c9 = 65535;
            } else {
                r1 = i12 | (Math.abs(fArr[0]) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[5]) > 1.0E-9f ? 1 : 0);
                r11 = 1;
            }
            if (r1 != 0) {
                LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
                synchronized (AbstractC7128h.class) {
                }
            } else {
                float f8 = fArr[r11];
                float f9 = fArr[c6];
                if (Math.abs(f8) + 1.0E-9f < 1.0f) {
                    float copySign = Math.copySign(m12411o(i8, Math.abs(f8)), f8);
                    AbstractC7128h.m12462b();
                    fArr[r11] = copySign;
                    fArr[c6] = ((f8 - copySign) * 0.5f) + f9;
                }
                float f10 = fArr[c9];
                float f11 = fArr[c8];
                if (Math.abs(f10) + 1.0E-9f < 1.0f) {
                    float copySign2 = Math.copySign(m12411o(i9, Math.abs(f10)), f10);
                    AbstractC7128h.m12462b();
                    fArr[c9] = copySign2;
                    fArr[c8] = ((f10 - copySign2) * 0.5f) + f11;
                }
            }
        }
        C7136l c7136l = this.f28518q;
        c7136l.getClass();
        c7136l.f28715h.m7297A("uTexTransformationMatrix", this.f28522u);
        C7136l c7136l2 = this.f28518q;
        c7136l2.getClass();
        InterfaceC4717v interfaceC4717v = this.f28517p;
        int i13 = this.f28519r;
        C4711s c4711s2 = c4715u.f18589a;
        c7136l2.mo12431g(interfaceC4717v, new C4719w(i13, -1, c4711s2.f18571u, c4711s2.f18572v), timestamp);
        AbstractC3489c.m6427G((C4715u) this.f28523v.remove());
        AbstractC7128h.m12463c();
    }

    /* renamed from: q */
    public final void m12424q() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        while (true) {
            int i8 = this.f28527z;
            concurrentLinkedQueue = this.f28523v;
            if (i8 <= 0) {
                break;
            }
            this.f28527z = i8 - 1;
            this.f28521t.updateTexImage();
            concurrentLinkedQueue.remove();
        }
        if (this.f28514F == null || !concurrentLinkedQueue.isEmpty()) {
            return;
        }
        this.f28514F.countDown();
    }
}
