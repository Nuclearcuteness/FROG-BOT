package p199X1;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;

/* renamed from: X1.l */
/* loaded from: classes3.dex */
public final class RunnableC5629l implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: s */
    public static final int[] f22488s = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: m */
    public final Handler f22489m;

    /* renamed from: n */
    public final int[] f22490n = new int[1];

    /* renamed from: o */
    public EGLDisplay f22491o;

    /* renamed from: p */
    public EGLContext f22492p;

    /* renamed from: q */
    public EGLSurface f22493q;

    /* renamed from: r */
    public SurfaceTexture f22494r;

    public RunnableC5629l(Handler handler) {
        this.f22489m = handler;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f22489m.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f22494r;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
