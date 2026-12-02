package p199X1;

import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import android.opengl.Matrix;
import android.os.Build;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.xmlpull.v1.XmlPullParser;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p172U1.C4689h;
import p172U1.C4711s;
import p349o.AbstractC10303E;

/* renamed from: X1.b */
/* loaded from: classes3.dex */
public abstract class AbstractC5619b {

    /* renamed from: a */
    public static ExecutorService f22460a;

    /* renamed from: b */
    public static final int[] f22461b = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* renamed from: c */
    public static final int[] f22462c = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* renamed from: d */
    public static final int[] f22463d = {12445, 13120, 12344, 12344};

    /* renamed from: e */
    public static final int[] f22464e = {12445, 13632, 12344, 12344};

    /* renamed from: f */
    public static final int[] f22465f = {12344};

    /* renamed from: A */
    public static boolean m9321A(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    /* renamed from: B */
    public static void m9322B(MediaFormat mediaFormat, C4689h c4689h) {
        if (c4689h != null) {
            m9323C(mediaFormat, "color-transfer", c4689h.f18349c);
            m9323C(mediaFormat, "color-standard", c4689h.f18347a);
            m9323C(mediaFormat, "color-range", c4689h.f18348b);
            byte[] bArr = c4689h.f18350d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
    }

    /* renamed from: C */
    public static void m9323C(MediaFormat mediaFormat, String str, int i8) {
        if (i8 != -1) {
            mediaFormat.setInteger(str, i8);
        }
    }

    /* renamed from: D */
    public static String m9324D(StringBuilder sb, int i8, int i9) {
        int i10;
        int i11;
        if (i8 >= i9) {
            return sb.toString();
        }
        if (sb.charAt(i8) == '/') {
            i8++;
        }
        int i12 = i8;
        int i13 = i12;
        while (i12 <= i9) {
            if (i12 == i9) {
                i10 = i12;
            } else if (sb.charAt(i12) == '/') {
                i10 = i12 + 1;
            } else {
                i12++;
            }
            int i14 = i13 + 1;
            if (i12 == i14 && sb.charAt(i13) == '.') {
                sb.delete(i13, i10);
                i9 -= i10 - i13;
            } else {
                if (i12 == i13 + 2 && sb.charAt(i13) == '.' && sb.charAt(i14) == '.') {
                    i11 = sb.lastIndexOf("/", i13 - 2) + 1;
                    int i15 = i11 > i8 ? i11 : i8;
                    sb.delete(i15, i10);
                    i9 -= i10 - i15;
                } else {
                    i11 = i12 + 1;
                }
                i13 = i11;
            }
            i12 = i13;
        }
        return sb.toString();
    }

    /* renamed from: E */
    public static String m9325E(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] m9350w = m9350w(str2);
        if (m9350w[0] != -1) {
            sb.append(str2);
            m9324D(sb, m9350w[1], m9350w[2]);
            return sb.toString();
        }
        int[] m9350w2 = m9350w(str);
        if (m9350w[3] == 0) {
            sb.append((CharSequence) str, 0, m9350w2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (m9350w[2] == 0) {
            sb.append((CharSequence) str, 0, m9350w2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i8 = m9350w[1];
        if (i8 != 0) {
            int i9 = m9350w2[0] + 1;
            sb.append((CharSequence) str, 0, i9);
            sb.append(str2);
            return m9324D(sb, m9350w[1] + i9, i9 + m9350w[2]);
        }
        if (str2.charAt(i8) == '/') {
            sb.append((CharSequence) str, 0, m9350w2[1]);
            sb.append(str2);
            int i10 = m9350w2[1];
            return m9324D(sb, i10, m9350w[2] + i10);
        }
        int i11 = m9350w2[0] + 2;
        int i12 = m9350w2[1];
        if (i11 >= i12 || i12 != m9350w2[2]) {
            int lastIndexOf = str.lastIndexOf(47, m9350w2[2] - 1);
            int i13 = lastIndexOf == -1 ? m9350w2[1] : lastIndexOf + 1;
            sb.append((CharSequence) str, 0, i13);
            sb.append(str2);
            return m9324D(sb, m9350w2[1], i13 + m9350w[2]);
        }
        sb.append((CharSequence) str, 0, i12);
        sb.append('/');
        sb.append(str2);
        int i14 = m9350w2[1];
        return m9324D(sb, i14, m9350w[2] + i14 + 1);
    }

    /* renamed from: F */
    public static Uri m9326F(String str, String str2) {
        return Uri.parse(m9325E(str, str2));
    }

    /* renamed from: G */
    public static void m9327G(MediaFormat mediaFormat, List list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            mediaFormat.setByteBuffer(AbstractC10303E.m16467u(i8, "csd-"), ByteBuffer.wrap((byte[]) list.get(i8)));
        }
    }

    /* renamed from: a */
    public static void m9328a(int i8, int i9) {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i10 = iArr[0];
        AbstractC3489c.m6425E("Create a OpenGL context first or run the GL methods on an OpenGL thread.", i10 > 0);
        if (i8 < 0 || i9 < 0) {
            throw new C5632o("width or height is less than 0");
        }
        if (i8 > i10 || i9 > i10) {
            throw new C5632o(AbstractC10303E.m16467u(i10, "width or height is greater than GL_MAX_TEXTURE_SIZE "));
        }
    }

    /* renamed from: b */
    public static void m9329b(int i8, int i9, int i10) {
        GLES20.glBindTexture(i8, i9);
        m9331d();
        GLES20.glTexParameteri(i8, 10240, i10);
        m9331d();
        GLES20.glTexParameteri(i8, 10241, i10);
        m9331d();
        GLES20.glTexParameteri(i8, 10242, 33071);
        m9331d();
        GLES20.glTexParameteri(i8, 10243, 33071);
        m9331d();
    }

    /* renamed from: c */
    public static void m9330c(String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return;
        }
        StringBuilder m518s = AbstractC0203L.m518s(str, ", error code: 0x");
        m518s.append(Integer.toHexString(eglGetError));
        throw new C5632o(m518s.toString());
    }

    /* renamed from: d */
    public static void m9331d() {
        StringBuilder sb = new StringBuilder();
        boolean z8 = false;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z8) {
                sb.append('\n');
            }
            String gluErrorString = GLU.gluErrorString(glGetError);
            if (gluErrorString == null) {
                gluErrorString = "error code: 0x" + Integer.toHexString(glGetError);
            }
            sb.append("glError: ");
            sb.append(gluErrorString);
            z8 = true;
        }
        if (z8) {
            throw new C5632o(sb.toString());
        }
    }

    /* renamed from: e */
    public static void m9332e(String str, boolean z8) {
        if (!z8) {
            throw new C5632o(str);
        }
    }

    /* renamed from: f */
    public static void m9333f() {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClear(16640);
        m9331d();
    }

    /* renamed from: g */
    public static float[] m9334g() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    /* renamed from: h */
    public static FloatBuffer m9335h(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    /* renamed from: i */
    public static EGLContext m9336i(EGLContext eGLContext, EGLDisplay eGLDisplay, int i8, int[] iArr) {
        boolean z8 = true;
        AbstractC3489c.m6489z(Arrays.equals(iArr, f22461b) || Arrays.equals(iArr, f22462c));
        if (i8 != 2 && i8 != 3) {
            z8 = false;
        }
        AbstractC3489c.m6489z(z8);
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, m9348u(eGLDisplay, iArr), eGLContext, new int[]{12440, i8, 12344}, 0);
        if (eglCreateContext == null || eglCreateContext.equals(EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglTerminate(eGLDisplay);
            throw new C5632o(AbstractC10303E.m16467u(i8, "eglCreateContext() failed to create a valid context. The device may not support EGL version "));
        }
        m9331d();
        return eglCreateContext;
    }

    /* renamed from: j */
    public static EGLSurface m9337j(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        EGLSurface eglCreatePbufferSurface;
        int[] iArr = f22461b;
        if (m9353z("EGL_KHR_surfaceless_context")) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, m9348u(eGLDisplay, iArr), new int[]{12375, 1, 12374, 1, 12344}, 0);
            m9330c("Error creating a new EGL Pbuffer surface");
        }
        m9342o(eGLDisplay, eGLContext, eglCreatePbufferSurface, 1, 1);
        return eglCreatePbufferSurface;
    }

    /* renamed from: k */
    public static long m9338k() {
        if (m9346s() < 3) {
            return 0L;
        }
        long glFenceSync = GLES30.glFenceSync(37143, 0);
        m9331d();
        GLES20.glFlush();
        m9331d();
        return glFenceSync;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        if (r4 != 22) goto L29;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaFormat m9339l(C4711s c4711s) {
        int i8;
        MediaFormat mediaFormat = new MediaFormat();
        m9323C(mediaFormat, "bitrate", c4711s.f18560j);
        m9323C(mediaFormat, "max-bitrate", c4711s.f18559i);
        m9323C(mediaFormat, "channel-count", c4711s.f18540F);
        m9322B(mediaFormat, c4711s.f18538D);
        String str = c4711s.f18564n;
        if (str != null) {
            mediaFormat.setString("mime", str);
        }
        String str2 = c4711s.f18561k;
        if (str2 != null) {
            mediaFormat.setString("codecs-string", str2);
        }
        float f8 = c4711s.f18575y;
        if (f8 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f8);
        }
        m9323C(mediaFormat, "width", c4711s.f18571u);
        m9323C(mediaFormat, "height", c4711s.f18572v);
        m9327G(mediaFormat, c4711s.f18567q);
        int i9 = c4711s.f18542H;
        if (i9 != -1) {
            m9323C(mediaFormat, "exo-pcm-encoding-int", i9);
            if (i9 == 0) {
                i8 = 0;
            } else if (i9 != 2) {
                i8 = 3;
                if (i9 != 3) {
                    i8 = 4;
                    if (i9 != 4) {
                        i8 = 21;
                        if (i9 != 21) {
                            i8 = 22;
                        }
                    }
                }
            } else {
                i8 = 2;
            }
            mediaFormat.setInteger("pcm-encoding", i8);
        }
        String str3 = c4711s.f18554d;
        if (str3 != null) {
            mediaFormat.setString("language", str3);
        }
        m9323C(mediaFormat, "max-input-size", c4711s.f18565o);
        m9323C(mediaFormat, "sample-rate", c4711s.f18541G);
        m9323C(mediaFormat, "caption-service-number", c4711s.f18545K);
        mediaFormat.setInteger("rotation-degrees", c4711s.f18576z);
        int i10 = c4711s.f18555e;
        int i11 = 1;
        mediaFormat.setInteger("is-autoselect", (i10 & 4) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-default", (i10 & 1) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-forced-subtitle", (i10 & 2) != 0 ? 1 : 0);
        mediaFormat.setInteger("encoder-delay", c4711s.f18543I);
        mediaFormat.setInteger("encoder-padding", c4711s.f18544J);
        float f9 = c4711s.f18535A;
        mediaFormat.setFloat("exo-pixel-width-height-ratio-float", f9);
        int i12 = 1073741824;
        if (f9 < 1.0f) {
            i11 = (int) (f9 * 1073741824);
        } else if (f9 > 1.0f) {
            i12 = (int) (1073741824 / f9);
            i11 = 1073741824;
        } else {
            i12 = 1;
        }
        mediaFormat.setInteger("sar-width", i11);
        mediaFormat.setInteger("sar-height", i12);
        String str4 = c4711s.f18551a;
        if (str4 != null) {
            try {
                mediaFormat.setInteger("track-id", Integer.parseInt(str4));
            } catch (NumberFormatException unused) {
            }
        }
        return mediaFormat;
    }

    /* renamed from: m */
    public static void m9340m(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        if (eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            return;
        }
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        m9330c("Error releasing context");
        if (eGLContext != null && !eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglDestroyContext(eGLDisplay, eGLContext);
            m9330c("Error destroying context");
        }
        EGL14.eglReleaseThread();
        m9330c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        m9330c("Error terminating display");
    }

    /* renamed from: n */
    public static void m9341n(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        if (eGLDisplay == null || eGLDisplay.equals(EGL14.EGL_NO_DISPLAY) || eGLSurface == null || eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
            return;
        }
        EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
        m9330c("Error destroying surface");
    }

    /* renamed from: o */
    public static void m9342o(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i8, int i9) {
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        m9330c("Error making context current");
        m9343p(0, i8, i9);
        if (eGLSurface.equals(EGL14.EGL_NO_SURFACE) || m9346s() < 3) {
            return;
        }
        GLES30.glDrawBuffers(1, new int[]{1029}, 0);
        m9331d();
        GLES30.glReadBuffer(1029);
        m9331d();
    }

    /* renamed from: p */
    public static void m9343p(int i8, int i9, int i10) {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        if (iArr[0] != i8) {
            GLES20.glBindFramebuffer(36160, i8);
        }
        m9331d();
        GLES20.glViewport(0, 0, i9, i10);
        m9331d();
    }

    /* renamed from: q */
    public static synchronized Executor m9344q() {
        ExecutorService executorService;
        synchronized (AbstractC5619b.class) {
            try {
                if (f22460a == null) {
                    String str = AbstractC5617G.f22445a;
                    f22460a = Executors.newSingleThreadExecutor(new ThreadFactoryC5616F("ExoPlayer:BackgroundExecutor", 1));
                }
                executorService = f22460a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorService;
    }

    /* renamed from: r */
    public static String m9345r(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i8 = 0; i8 < attributeCount; i8++) {
            if (xmlPullParser.getAttributeName(i8).equals(str)) {
                return xmlPullParser.getAttributeValue(i8);
            }
        }
        return null;
    }

    /* renamed from: s */
    public static long m9346s() {
        EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, new int[1], 0);
        m9331d();
        return r0[0];
    }

    /* renamed from: t */
    public static EGLDisplay m9347t() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        m9332e("No EGL display.", !eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        m9332e("Error in eglInitialize.", EGL14.eglInitialize(eglGetDisplay, new int[1], 0, new int[1], 0));
        m9331d();
        return eglGetDisplay;
    }

    /* renamed from: u */
    public static EGLConfig m9348u(EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return eGLConfigArr[0];
        }
        throw new C5632o("eglChooseConfig failed.");
    }

    /* renamed from: v */
    public static float[] m9349v() {
        return new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    /* renamed from: w */
    public static int[] m9350w(String str) {
        int i8;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int indexOf = str.indexOf(35);
        if (indexOf != -1) {
            length = indexOf;
        }
        int indexOf2 = str.indexOf(63);
        if (indexOf2 == -1 || indexOf2 > length) {
            indexOf2 = length;
        }
        int indexOf3 = str.indexOf(47);
        if (indexOf3 == -1 || indexOf3 > indexOf2) {
            indexOf3 = indexOf2;
        }
        int indexOf4 = str.indexOf(58);
        if (indexOf4 > indexOf3) {
            indexOf4 = -1;
        }
        int i9 = indexOf4 + 2;
        if (i9 < indexOf2 && str.charAt(indexOf4 + 1) == '/' && str.charAt(i9) == '/') {
            i8 = str.indexOf(47, indexOf4 + 3);
            if (i8 == -1 || i8 > indexOf2) {
                i8 = indexOf2;
            }
        } else {
            i8 = indexOf4 + 1;
        }
        iArr[0] = indexOf4;
        iArr[1] = i8;
        iArr[2] = indexOf2;
        iArr[3] = length;
        return iArr;
    }

    /* renamed from: x */
    public static boolean m9351x() {
        return Build.VERSION.SDK_INT >= 33 && m9353z("EGL_EXT_gl_colorspace_bt2020_pq");
    }

    /* renamed from: y */
    public static boolean m9352y(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    /* renamed from: z */
    public static boolean m9353z(String str) {
        String eglQueryString = EGL14.eglQueryString(m9347t(), 12373);
        return eglQueryString != null && eglQueryString.contains(str);
    }
}
