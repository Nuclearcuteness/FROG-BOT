package p055G2;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Locale;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5632o;
import p199X1.RunnableC5629l;

/* renamed from: G2.p */
/* loaded from: classes3.dex */
public final class HandlerThreadC1231p extends HandlerThread implements Handler.Callback {

    /* renamed from: m */
    public RunnableC5629l f4266m;

    /* renamed from: n */
    public Handler f4267n;

    /* renamed from: o */
    public Error f4268o;

    /* renamed from: p */
    public RuntimeException f4269p;

    /* renamed from: q */
    public C1232q f4270q;

    /* renamed from: a */
    public final void m2621a(int i8) {
        EGLSurface eglCreatePbufferSurface;
        this.f4266m.getClass();
        RunnableC5629l runnableC5629l = this.f4266m;
        runnableC5629l.getClass();
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        AbstractC5619b.m9332e("eglGetDisplay failed", eglGetDisplay != null);
        int[] iArr = new int[2];
        AbstractC5619b.m9332e("eglInitialize failed", EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1));
        runnableC5629l.f22491o = eglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eglGetDisplay, RunnableC5629l.f22488s, 0, eGLConfigArr, 0, 1, iArr2, 0);
        boolean z8 = eglChooseConfig && iArr2[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
        String str = AbstractC5617G.f22445a;
        AbstractC5619b.m9332e(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z8);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eglCreateContext = EGL14.eglCreateContext(runnableC5629l.f22491o, eGLConfig, EGL14.EGL_NO_CONTEXT, i8 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        AbstractC5619b.m9332e("eglCreateContext failed", eglCreateContext != null);
        runnableC5629l.f22492p = eglCreateContext;
        EGLDisplay eGLDisplay = runnableC5629l.f22491o;
        if (i8 == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i8 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            AbstractC5619b.m9332e("eglCreatePbufferSurface failed", eglCreatePbufferSurface != null);
        }
        AbstractC5619b.m9332e("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext));
        runnableC5629l.f22493q = eglCreatePbufferSurface;
        int[] iArr3 = runnableC5629l.f22490n;
        GLES20.glGenTextures(1, iArr3, 0);
        AbstractC5619b.m9331d();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
        runnableC5629l.f22494r = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(runnableC5629l);
        SurfaceTexture surfaceTexture2 = this.f4266m.f22494r;
        surfaceTexture2.getClass();
        this.f4270q = new C1232q(this, surfaceTexture2, i8 != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m2622b() {
        this.f4266m.getClass();
        RunnableC5629l runnableC5629l = this.f4266m;
        runnableC5629l.f22489m.removeCallbacks(runnableC5629l);
        try {
            SurfaceTexture surfaceTexture = runnableC5629l.f22494r;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, runnableC5629l.f22490n, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = runnableC5629l.f22491o;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = runnableC5629l.f22491o;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = runnableC5629l.f22493q;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(runnableC5629l.f22491o, runnableC5629l.f22493q);
            }
            EGLContext eGLContext = runnableC5629l.f22492p;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(runnableC5629l.f22491o, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = runnableC5629l.f22491o;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(runnableC5629l.f22491o);
            }
            runnableC5629l.f22491o = null;
            runnableC5629l.f22492p = null;
            runnableC5629l.f22493q = null;
            runnableC5629l.f22494r = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8 = message.what;
        try {
            if (i8 == 1) {
                try {
                    m2621a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (C5632o e3) {
                    AbstractC5622e.m9358e("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.f4269p = new IllegalStateException(e3);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e8) {
                    AbstractC5622e.m9358e("PlaceholderSurface", "Failed to initialize placeholder surface", e8);
                    this.f4268o = e8;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e9) {
                    AbstractC5622e.m9358e("PlaceholderSurface", "Failed to initialize placeholder surface", e9);
                    this.f4269p = e9;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i8 == 2) {
                try {
                    m2622b();
                    return true;
                } catch (Throwable th) {
                    try {
                        AbstractC5622e.m9358e("PlaceholderSurface", "Failed to release placeholder surface", th);
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
