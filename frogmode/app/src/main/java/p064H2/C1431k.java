package p064H2;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p003A2.RunnableC0045N;

/* renamed from: H2.k */
/* loaded from: classes3.dex */
public final class C1431k implements GLSurfaceView.Renderer, InterfaceC1423c {

    /* renamed from: m */
    public final C1430j f4988m;

    /* renamed from: p */
    public final float[] f4991p;

    /* renamed from: q */
    public final float[] f4992q;

    /* renamed from: r */
    public final float[] f4993r;

    /* renamed from: s */
    public float f4994s;

    /* renamed from: t */
    public float f4995t;

    /* renamed from: w */
    public final /* synthetic */ C1432l f4998w;

    /* renamed from: n */
    public final float[] f4989n = new float[16];

    /* renamed from: o */
    public final float[] f4990o = new float[16];

    /* renamed from: u */
    public final float[] f4996u = new float[16];

    /* renamed from: v */
    public final float[] f4997v = new float[16];

    public C1431k(C1432l c1432l, C1430j c1430j) {
        this.f4998w = c1432l;
        float[] fArr = new float[16];
        this.f4991p = fArr;
        float[] fArr2 = new float[16];
        this.f4992q = fArr2;
        float[] fArr3 = new float[16];
        this.f4993r = fArr3;
        this.f4988m = c1430j;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.f4995t = 3.1415927f;
    }

    @Override // p064H2.InterfaceC1423c
    /* renamed from: a */
    public final synchronized void mo3107a(float f8, float[] fArr) {
        float[] fArr2 = this.f4991p;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f9 = -f8;
        this.f4995t = f9;
        Matrix.setRotateM(this.f4992q, 0, -this.f4994s, (float) Math.cos(f9), (float) Math.sin(this.f4995t), 0.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            Matrix.multiplyMM(this.f4997v, 0, this.f4991p, 0, this.f4993r, 0);
            Matrix.multiplyMM(this.f4996u, 0, this.f4992q, 0, this.f4997v, 0);
        }
        Matrix.multiplyMM(this.f4990o, 0, this.f4989n, 0, this.f4996u, 0);
        this.f4988m.m3133a(this.f4990o);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i8, int i9) {
        GLES20.glViewport(0, 0, i8, i9);
        float f8 = i8 / i9;
        Matrix.perspectiveM(this.f4989n, 0, f8 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f8)) * 2.0d) : 90.0f, f8, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        C1432l c1432l = this.f4998w;
        c1432l.f5003q.post(new RunnableC0045N(c1432l, 8, this.f4988m.m3134b()));
    }
}
