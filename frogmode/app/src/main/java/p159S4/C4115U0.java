package p159S4;

import android.content.Context;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.chromium.net.C10375b;
import p038E3.C0785n;
import p055G2.C1229n;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5630m;
import p199X1.C5631n;
import p262e2.C6935b;
import p335m2.C10127h;
import p335m2.RunnableC10124e;
import p349o.AbstractC10303E;
import p379r2.C10750b;
import p379r2.C10754f;
import p379r2.InterfaceC10759k;
import p379r2.InterfaceC10760l;
import p384s.C10825e;
import p396t3.C11109r1;
import p396t3.C11124w1;
import p396t3.RunnableC11023J;

/* renamed from: S4.U0 */
/* loaded from: classes3.dex */
public final class C4115U0 implements InterfaceC10759k {

    /* renamed from: m */
    public final /* synthetic */ int f15181m;

    /* renamed from: n */
    public int f15182n;

    /* renamed from: o */
    public boolean f15183o;

    /* renamed from: p */
    public final Object f15184p;

    /* renamed from: q */
    public final Object f15185q;

    /* renamed from: r */
    public Object f15186r;

    /* renamed from: s */
    public Object f15187s;

    public C4115U0() {
        this.f15181m = 3;
        this.f15184p = new Object();
        this.f15185q = new C10825e(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0059, code lost:
    
        if (r6 == false) goto L16;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m7293c(C4115U0 c4115u0, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i8) {
        C10127h c10127h;
        boolean addMediaCodec;
        C10754f c10754f = (C10754f) c4115u0.f15185q;
        AbstractC3489c.m6426F(c10754f.f45734c == null);
        HandlerThread handlerThread = c10754f.f45733b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = (MediaCodec) c4115u0.f15184p;
        mediaCodec.setCallback(c10754f, handler);
        c10754f.f45734c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i8);
        Trace.endSection();
        ((InterfaceC10760l) c4115u0.f15186r).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (c10127h = (C10127h) c4115u0.f15187s) != null) {
            LoudnessCodecController loudnessCodecController = (LoudnessCodecController) c10127h.f43376p;
            if (loudnessCodecController != null) {
                addMediaCodec = loudnessCodecController.addMediaCodec(mediaCodec);
            }
            AbstractC3489c.m6426F(((HashSet) c10127h.f43374n).add(mediaCodec));
        }
        c4115u0.f15182n = 1;
    }

    /* renamed from: i */
    public static void m7294i(int i8, int i9, String str) {
        int glCreateShader = GLES20.glCreateShader(i9);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        AbstractC5619b.m9332e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i8, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        AbstractC5619b.m9331d();
    }

    /* renamed from: p */
    public static String m7295p(int i8, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i8 == 1) {
            sb.append("Audio");
        } else if (i8 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i8);
            sb.append(")");
        }
        return sb.toString();
    }

    /* renamed from: v */
    private final void m7296v() {
        C10127h c10127h;
        C10127h c10127h2;
        try {
            if (this.f15182n == 1) {
                ((InterfaceC10760l) this.f15186r).shutdown();
                C10754f c10754f = (C10754f) this.f15185q;
                synchronized (c10754f.f45732a) {
                    c10754f.f45744m = true;
                    c10754f.f45733b.quit();
                    c10754f.m17249a();
                }
            }
            this.f15182n = 2;
            if (this.f15183o) {
                return;
            }
            try {
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 30 && i8 < 33) {
                    ((MediaCodec) this.f15184p).stop();
                }
                if (i8 >= 35 && (c10127h2 = (C10127h) this.f15187s) != null) {
                    c10127h2.m16224E((MediaCodec) this.f15184p);
                }
                ((MediaCodec) this.f15184p).release();
                this.f15183o = true;
            } finally {
            }
        } catch (Throwable th) {
            if (!this.f15183o) {
                try {
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 30 && i9 < 33) {
                        ((MediaCodec) this.f15184p).stop();
                    }
                    if (i9 >= 35 && (c10127h = (C10127h) this.f15187s) != null) {
                        c10127h.m16224E((MediaCodec) this.f15184p);
                    }
                    ((MediaCodec) this.f15184p).release();
                    this.f15183o = true;
                } finally {
                }
            }
            throw th;
        }
    }

    /* renamed from: A */
    public void m7297A(String str, float[] fArr) {
        C5631n c5631n = (C5631n) ((HashMap) this.f15187s).get(str);
        c5631n.getClass();
        System.arraycopy(fArr, 0, c5631n.f22500c, 0, fArr.length);
    }

    /* renamed from: B */
    public void m7298B(int i8, Object obj) {
        synchronized (this.f15184p) {
            try {
                C11109r1 c11109r1 = (C11109r1) ((C10825e) this.f15185q).remove(Integer.valueOf(i8));
                if (c11109r1 != null) {
                    if (c11109r1.f47284u.getClass() == obj.getClass()) {
                        c11109r1.m16290n(obj);
                    } else {
                        AbstractC5622e.m9364k("SequencedFutureManager", "Type mismatch, expected " + c11109r1.f47284u.getClass() + ", but was " + obj.getClass());
                    }
                }
                if (((RunnableC11023J) this.f15186r) != null && ((C10825e) this.f15185q).isEmpty()) {
                    mo7301a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: C */
    public void m7299C(int i8, String str) {
        C5631n c5631n = (C5631n) ((HashMap) this.f15187s).get(str);
        c5631n.getClass();
        c5631n.f22501d[0] = i8;
    }

    /* renamed from: D */
    public void m7300D(int i8, int i9, String str) {
        C5631n c5631n = (C5631n) ((HashMap) this.f15187s).get(str);
        c5631n.getClass();
        c5631n.f22502e = i8;
        c5631n.f22503f = i9;
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: a */
    public void mo7301a() {
        ArrayList arrayList;
        switch (this.f15181m) {
            case 2:
                m7296v();
                return;
            default:
                synchronized (this.f15184p) {
                    try {
                        this.f15183o = true;
                        arrayList = new ArrayList(((C10825e) this.f15185q).values());
                        ((C10825e) this.f15185q).clear();
                        if (((RunnableC11023J) this.f15186r) != null) {
                            Handler handler = (Handler) this.f15187s;
                            handler.getClass();
                            handler.post((RunnableC11023J) this.f15186r);
                            this.f15186r = null;
                            this.f15187s = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((C11109r1) obj).m18365r();
                }
                return;
        }
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: b */
    public void mo7302b(int i8, int i9, int i10, long j8) {
        ((InterfaceC10760l) this.f15186r).mo17246b(i8, i9, i10, j8);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: d */
    public void mo7303d(Bundle bundle) {
        ((InterfaceC10760l) this.f15186r).mo17247d(bundle);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: e */
    public void mo7304e(int i8, C6935b c6935b, long j8, int i9) {
        ((InterfaceC10760l) this.f15186r).mo17248e(i8, c6935b, j8, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0035, B:25:0x0040, B:28:0x0044, B:30:0x0050, B:31:0x0077, B:35:0x006d, B:36:0x0079, B:37:0x007e, B:39:0x007f, B:40:0x0081, B:41:0x0082, B:42:0x0084, B:43:0x0085, B:44:0x0087), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0035, B:25:0x0040, B:28:0x0044, B:30:0x0050, B:31:0x0077, B:35:0x006d, B:36:0x0079, B:37:0x007e, B:39:0x007f, B:40:0x0081, B:41:0x0082, B:42:0x0084, B:43:0x0085, B:44:0x0087), top: B:3:0x000e }] */
    @Override // p379r2.InterfaceC10759k
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo7305f(MediaCodec.BufferInfo bufferInfo) {
        boolean z8;
        ((InterfaceC10760l) this.f15186r).mo17245a();
        C10754f c10754f = (C10754f) this.f15185q;
        synchronized (c10754f.f45732a) {
            try {
                IllegalStateException illegalStateException = c10754f.f45745n;
                if (illegalStateException != null) {
                    c10754f.f45745n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = c10754f.f45741j;
                if (codecException != null) {
                    c10754f.f45741j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = c10754f.f45742k;
                if (cryptoException != null) {
                    c10754f.f45742k = null;
                    throw cryptoException;
                }
                if (c10754f.f45743l <= 0 && !c10754f.f45744m) {
                    z8 = false;
                    if (!z8) {
                        return -1;
                    }
                    C0785n c0785n = c10754f.f45736e;
                    int i8 = c0785n.f2803b;
                    int i9 = c0785n.f2804c;
                    if (i8 == i9) {
                        return -1;
                    }
                    if (i8 == i9) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    int i10 = c0785n.f2802a[i8];
                    c0785n.f2803b = (i8 + 1) & c0785n.f2805d;
                    if (i10 >= 0) {
                        AbstractC3489c.m6427G(c10754f.f45739h);
                        MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) c10754f.f45737f.remove();
                        bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                    } else if (i10 == -2) {
                        c10754f.f45739h = (MediaFormat) c10754f.f45738g.remove();
                    }
                    return i10;
                }
                z8 = true;
                if (!z8) {
                }
            } finally {
            }
        }
    }

    @Override // p379r2.InterfaceC10759k
    public void flush() {
        ((InterfaceC10760l) this.f15186r).flush();
        ((MediaCodec) this.f15184p).flush();
        C10754f c10754f = (C10754f) this.f15185q;
        synchronized (c10754f.f45732a) {
            c10754f.f45743l++;
            Handler handler = c10754f.f45734c;
            String str = AbstractC5617G.f22445a;
            handler.post(new RunnableC10124e(3, c10754f));
        }
        ((MediaCodec) this.f15184p).start();
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: g */
    public void mo7306g(int i8) {
        ((MediaCodec) this.f15184p).releaseOutputBuffer(i8, false);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: h */
    public void mo7307h(int i8) {
        ((MediaCodec) this.f15184p).setVideoScalingMode(i8);
    }

    /* renamed from: j */
    public void m7308j() {
        for (C5630m c5630m : (C5630m[]) this.f15184p) {
            FloatBuffer floatBuffer = c5630m.f22496b;
            AbstractC3489c.m6424D(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(c5630m.f22495a, c5630m.f22497c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(c5630m.f22495a);
            AbstractC5619b.m9331d();
        }
        for (C5631n c5631n : (C5631n[]) this.f15185q) {
            boolean z8 = this.f15183o;
            int[] iArr = c5631n.f22501d;
            int i8 = c5631n.f22498a;
            int i9 = c5631n.f22499b;
            if (i9 != 5124) {
                float[] fArr = c5631n.f22500c;
                if (i9 == 5126) {
                    GLES20.glUniform1fv(i8, 1, fArr, 0);
                    AbstractC5619b.m9331d();
                } else if (i9 == 35678 || i9 == 35815 || i9 == 36198) {
                    if (c5631n.f22502e == 0) {
                        throw new IllegalStateException("No call to setSamplerTexId() before bind.");
                    }
                    GLES20.glActiveTexture(c5631n.f22503f + 33984);
                    AbstractC5619b.m9331d();
                    AbstractC5619b.m9329b(i9 == 35678 ? 3553 : 36197, c5631n.f22502e, (i9 == 35678 || !z8) ? 9729 : 9728);
                    if (i9 == 35678) {
                        if (c5631n.f22504g == 9987) {
                            GLES20.glGenerateMipmap(3553);
                            AbstractC5619b.m9331d();
                        }
                        GLES20.glTexParameteri(3553, 10241, c5631n.f22504g);
                        AbstractC5619b.m9331d();
                    }
                    GLES20.glUniform1i(i8, c5631n.f22503f);
                    AbstractC5619b.m9331d();
                } else {
                    switch (i9) {
                        case 35664:
                            GLES20.glUniform2fv(i8, 1, fArr, 0);
                            AbstractC5619b.m9331d();
                            break;
                        case 35665:
                            GLES20.glUniform3fv(i8, 1, fArr, 0);
                            AbstractC5619b.m9331d();
                            break;
                        case 35666:
                            GLES20.glUniform4fv(i8, 1, fArr, 0);
                            AbstractC5619b.m9331d();
                            break;
                        case 35667:
                            GLES20.glUniform2iv(i8, 1, iArr, 0);
                            AbstractC5619b.m9331d();
                            break;
                        case 35668:
                            GLES20.glUniform3iv(i8, 1, iArr, 0);
                            AbstractC5619b.m9331d();
                            break;
                        case 35669:
                            GLES20.glUniform4iv(i8, 1, iArr, 0);
                            AbstractC5619b.m9331d();
                            break;
                        default:
                            switch (i9) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i8, 1, false, fArr, 0);
                                    AbstractC5619b.m9331d();
                                    break;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i8, 1, false, fArr, 0);
                                    AbstractC5619b.m9331d();
                                    break;
                                default:
                                    throw new IllegalStateException(AbstractC10303E.m16467u(i9, "Unexpected uniform type: "));
                            }
                    }
                }
            } else {
                GLES20.glUniform1iv(i8, 1, iArr, 0);
                AbstractC5619b.m9331d();
            }
        }
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: k */
    public MediaFormat mo7309k() {
        MediaFormat mediaFormat;
        C10754f c10754f = (C10754f) this.f15185q;
        synchronized (c10754f.f45732a) {
            try {
                mediaFormat = c10754f.f45739h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    /* renamed from: l */
    public C11109r1 m7310l(C11124w1 c11124w1) {
        C11109r1 c11109r1;
        synchronized (this.f15184p) {
            try {
                int m7318u = m7318u();
                c11109r1 = new C11109r1(m7318u, c11124w1);
                if (this.f15183o) {
                    c11109r1.m18365r();
                } else {
                    ((C10825e) this.f15185q).put(Integer.valueOf(m7318u), c11109r1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c11109r1;
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: m */
    public void mo7311m(C1229n c1229n, Handler handler) {
        ((MediaCodec) this.f15184p).setOnFrameRenderedListener(new C10750b(this, c1229n, 0), handler);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: n */
    public void mo7312n() {
        ((MediaCodec) this.f15184p).detachOutputSurface();
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: o */
    public ByteBuffer mo7313o(int i8) {
        return ((MediaCodec) this.f15184p).getInputBuffer(i8);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: q */
    public void mo7314q(Surface surface) {
        ((MediaCodec) this.f15184p).setOutputSurface(surface);
    }

    /* renamed from: r */
    public int m7315r(String str) {
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.f15182n, str);
        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
        AbstractC5619b.m9331d();
        return glGetAttribLocation;
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: s */
    public boolean mo7316s(C10375b c10375b) {
        C10754f c10754f = (C10754f) this.f15185q;
        synchronized (c10754f.f45732a) {
            c10754f.f45746o = c10375b;
        }
        return true;
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: t */
    public ByteBuffer mo7317t(int i8) {
        return ((MediaCodec) this.f15184p).getOutputBuffer(i8);
    }

    /* renamed from: u */
    public int m7318u() {
        int i8;
        synchronized (this.f15184p) {
            i8 = this.f15182n;
            this.f15182n = i8 + 1;
        }
        return i8;
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: w */
    public void mo7319w(int i8, long j8) {
        ((MediaCodec) this.f15184p).releaseOutputBuffer(i8, j8);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0034, B:26:0x004c, B:29:0x0042, B:30:0x004e, B:31:0x0053, B:33:0x0054, B:34:0x0056, B:35:0x0057, B:36:0x0059, B:37:0x005a, B:38:0x005c), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0034, B:26:0x004c, B:29:0x0042, B:30:0x004e, B:31:0x0053, B:33:0x0054, B:34:0x0056, B:35:0x0057, B:36:0x0059, B:37:0x005a, B:38:0x005c), top: B:3:0x000e }] */
    @Override // p379r2.InterfaceC10759k
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo7320x() {
        boolean z8;
        ((InterfaceC10760l) this.f15186r).mo17245a();
        C10754f c10754f = (C10754f) this.f15185q;
        synchronized (c10754f.f45732a) {
            try {
                IllegalStateException illegalStateException = c10754f.f45745n;
                if (illegalStateException != null) {
                    c10754f.f45745n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = c10754f.f45741j;
                if (codecException != null) {
                    c10754f.f45741j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = c10754f.f45742k;
                if (cryptoException != null) {
                    c10754f.f45742k = null;
                    throw cryptoException;
                }
                if (c10754f.f45743l <= 0 && !c10754f.f45744m) {
                    z8 = false;
                    int i8 = -1;
                    if (!z8) {
                        return -1;
                    }
                    C0785n c0785n = c10754f.f45735d;
                    int i9 = c0785n.f2803b;
                    int i10 = c0785n.f2804c;
                    if (!(i9 == i10)) {
                        if (i9 == i10) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        i8 = c0785n.f2802a[i9];
                        c0785n.f2803b = (i9 + 1) & c0785n.f2805d;
                    }
                    return i8;
                }
                z8 = true;
                int i82 = -1;
                if (!z8) {
                }
            } finally {
            }
        }
    }

    /* renamed from: y */
    public void m7321y(float[] fArr) {
        C5630m c5630m = (C5630m) ((HashMap) this.f15186r).get("aFramePosition");
        c5630m.getClass();
        c5630m.f22496b = AbstractC5619b.m9335h(fArr);
        c5630m.f22497c = 4;
    }

    /* renamed from: z */
    public void m7322z(float f8, String str) {
        C5631n c5631n = (C5631n) ((HashMap) this.f15187s).get(str);
        c5631n.getClass();
        c5631n.f22500c[0] = f8;
    }

    public C4115U0(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5044e interfaceC5044e, InterfaceC5040a interfaceC5040a, int i8, boolean z8) {
        this.f15181m = 0;
        AbstractC5444k.m9028h(interfaceC5042c, "targetFor");
        AbstractC5444k.m9028h(interfaceC5042c2, "isPending");
        AbstractC5444k.m9028h(interfaceC5044e, "onEpisodeAction");
        AbstractC5444k.m9028h(interfaceC5040a, "openBatch");
        this.f15184p = interfaceC5042c;
        this.f15185q = interfaceC5042c2;
        this.f15186r = interfaceC5044e;
        this.f15187s = interfaceC5040a;
        this.f15182n = i8;
        this.f15183o = z8;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4115U0(Context context, String str, String str2) {
        this(AbstractC5617G.m9275T(context, str), AbstractC5617G.m9275T(context, str2));
        this.f15181m = 1;
    }

    public C4115U0(String str, String str2) {
        this.f15181m = 1;
        int glCreateProgram = GLES20.glCreateProgram();
        this.f15182n = glCreateProgram;
        AbstractC5619b.m9331d();
        m7294i(glCreateProgram, 35633, str);
        m7294i(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        AbstractC5619b.m9332e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.f15186r = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.f15184p = new C5630m[iArr2[0]];
        for (int i8 = 0; i8 < iArr2[0]; i8++) {
            int i9 = this.f15182n;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i9, 35722, iArr3, 0);
            int i10 = iArr3[0];
            byte[] bArr = new byte[i10];
            GLES20.glGetActiveAttrib(i9, i8, i10, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    break;
                }
                if (bArr[i11] == 0) {
                    i10 = i11;
                    break;
                }
                i11++;
            }
            String str3 = new String(bArr, 0, i10);
            C5630m c5630m = new C5630m(str3, GLES20.glGetAttribLocation(i9, str3));
            ((C5630m[]) this.f15184p)[i8] = c5630m;
            ((HashMap) this.f15186r).put(str3, c5630m);
        }
        this.f15187s = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.f15182n, 35718, iArr4, 0);
        this.f15185q = new C5631n[iArr4[0]];
        for (int i12 = 0; i12 < iArr4[0]; i12++) {
            int i13 = this.f15182n;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i13, 35719, iArr5, 0);
            int[] iArr6 = new int[1];
            int i14 = iArr5[0];
            byte[] bArr2 = new byte[i14];
            GLES20.glGetActiveUniform(i13, i12, i14, new int[1], 0, new int[1], 0, iArr6, 0, bArr2, 0);
            int i15 = 0;
            while (true) {
                if (i15 >= i14) {
                    break;
                }
                if (bArr2[i15] == 0) {
                    i14 = i15;
                    break;
                }
                i15++;
            }
            String str4 = new String(bArr2, 0, i14);
            C5631n c5631n = new C5631n(GLES20.glGetUniformLocation(i13, str4), iArr6[0], str4);
            ((C5631n[]) this.f15185q)[i12] = c5631n;
            ((HashMap) this.f15187s).put(str4, c5631n);
        }
        AbstractC5619b.m9331d();
    }

    public C4115U0(MediaCodec mediaCodec, HandlerThread handlerThread, InterfaceC10760l interfaceC10760l, C10127h c10127h) {
        this.f15181m = 2;
        this.f15184p = mediaCodec;
        this.f15185q = new C10754f(handlerThread);
        this.f15186r = interfaceC10760l;
        this.f15187s = c10127h;
        this.f15182n = 0;
    }
}
