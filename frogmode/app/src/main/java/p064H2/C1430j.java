package p064H2;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p029D2.C0575p;
import p055G2.InterfaceC1198E;
import p140Q3.AbstractC3656a;
import p172U1.C4711s;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5632o;
import p199X1.C5642y;

/* renamed from: H2.j */
/* loaded from: classes3.dex */
public final class C1430j implements InterfaceC1198E, InterfaceC1421a {

    /* renamed from: u */
    public int f4983u;

    /* renamed from: v */
    public SurfaceTexture f4984v;

    /* renamed from: y */
    public byte[] f4987y;

    /* renamed from: m */
    public final AtomicBoolean f4975m = new AtomicBoolean();

    /* renamed from: n */
    public final AtomicBoolean f4976n = new AtomicBoolean(true);

    /* renamed from: o */
    public final C1428h f4977o = new C1428h();

    /* renamed from: p */
    public final C0575p f4978p = new C0575p();

    /* renamed from: q */
    public final C1426f f4979q = new C1426f();

    /* renamed from: r */
    public final C1426f f4980r = new C1426f();

    /* renamed from: s */
    public final float[] f4981s = new float[16];

    /* renamed from: t */
    public final float[] f4982t = new float[16];

    /* renamed from: w */
    public volatile int f4985w = 0;

    /* renamed from: x */
    public int f4986x = -1;

    /* renamed from: a */
    public final void m3133a(float[] fArr) {
        Object m3123p;
        GLES20.glClear(16384);
        try {
            AbstractC5619b.m9331d();
        } catch (C5632o e3) {
            AbstractC5622e.m9358e("SceneRenderer", "Failed to draw a frame", e3);
        }
        if (this.f4975m.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = this.f4984v;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            try {
                AbstractC5619b.m9331d();
            } catch (C5632o e8) {
                AbstractC5622e.m9358e("SceneRenderer", "Failed to draw a frame", e8);
            }
            if (this.f4976n.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f4981s, 0);
            }
            long timestamp = this.f4984v.getTimestamp();
            C1426f c1426f = this.f4979q;
            synchronized (c1426f) {
                m3123p = c1426f.m3123p(timestamp, false);
            }
            Long l8 = (Long) m3123p;
            if (l8 != null) {
                C0575p c0575p = this.f4978p;
                float[] fArr2 = this.f4981s;
                float[] fArr3 = (float[]) ((C1426f) c0575p.f2051p).m3125r(l8.longValue());
                if (fArr3 != null) {
                    float f8 = fArr3[0];
                    float f9 = -fArr3[1];
                    float f10 = -fArr3[2];
                    float length = Matrix.length(f8, f9, f10);
                    float[] fArr4 = (float[]) c0575p.f2050o;
                    if (length != 0.0f) {
                        Matrix.setRotateM(fArr4, 0, (float) Math.toDegrees(length), f8 / length, f9 / length, f10 / length);
                    } else {
                        Matrix.setIdentityM(fArr4, 0);
                    }
                    if (!c0575p.f2048m) {
                        C0575p.m1416a((float[]) c0575p.f2049n, (float[]) c0575p.f2050o);
                        c0575p.f2048m = true;
                    }
                    Matrix.multiplyMM(fArr2, 0, (float[]) c0575p.f2049n, 0, (float[]) c0575p.f2050o, 0);
                }
            }
            C1427g c1427g = (C1427g) this.f4980r.m3125r(timestamp);
            if (c1427g != null) {
                C1428h c1428h = this.f4977o;
                c1428h.getClass();
                if (C1428h.m3131b(c1427g)) {
                    c1428h.f4966a = c1427g.f4961c;
                    c1428h.f4967b = new C1426f(c1427g.f4959a.f4953a[0]);
                    if (!c1427g.f4962d) {
                        new C1426f(c1427g.f4960b.f4953a[0]);
                    }
                }
            }
        }
        Matrix.multiplyMM(this.f4982t, 0, fArr, 0, this.f4981s, 0);
        C1428h c1428h2 = this.f4977o;
        int i8 = this.f4983u;
        float[] fArr5 = this.f4982t;
        C1426f c1426f2 = c1428h2.f4967b;
        if (c1426f2 == null) {
            return;
        }
        int i9 = c1428h2.f4966a;
        GLES20.glUniformMatrix3fv(c1428h2.f4970e, 1, false, i9 == 1 ? C1428h.f4964j : i9 == 2 ? C1428h.f4965k : C1428h.f4963i, 0);
        GLES20.glUniformMatrix4fv(c1428h2.f4969d, 1, false, fArr5, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i8);
        GLES20.glUniform1i(c1428h2.f4973h, 0);
        try {
            AbstractC5619b.m9331d();
        } catch (C5632o e9) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e9);
        }
        GLES20.glVertexAttribPointer(c1428h2.f4971f, 3, 5126, false, 12, (Buffer) c1426f2.f4957d);
        try {
            AbstractC5619b.m9331d();
        } catch (C5632o e10) {
            Log.e("ProjectionRenderer", "Failed to load position data", e10);
        }
        GLES20.glVertexAttribPointer(c1428h2.f4972g, 2, 5126, false, 8, (Buffer) c1426f2.f4958e);
        try {
            AbstractC5619b.m9331d();
        } catch (C5632o e11) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e11);
        }
        GLES20.glDrawArrays(c1426f2.f4956c, 0, c1426f2.f4955b);
        try {
            AbstractC5619b.m9331d();
        } catch (C5632o e12) {
            Log.e("ProjectionRenderer", "Failed to render", e12);
        }
    }

    /* renamed from: b */
    public final SurfaceTexture m3134b() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            AbstractC5619b.m9331d();
            this.f4977o.m3132a();
            AbstractC5619b.m9331d();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            AbstractC5619b.m9331d();
            int i8 = iArr[0];
            AbstractC5619b.m9329b(36197, i8, 9729);
            this.f4983u = i8;
        } catch (C5632o e3) {
            AbstractC5622e.m9358e("SceneRenderer", "Failed to initialize the renderer", e3);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f4983u);
        this.f4984v = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: H2.i
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                C1430j.this.f4975m.set(true);
            }
        });
        return this.f4984v;
    }

    @Override // p064H2.InterfaceC1421a
    /* renamed from: g */
    public final void mo3105g(long j8, float[] fArr) {
        ((C1426f) this.f4978p.f2051p).m3109a(j8, fArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0181, code lost:
    
        if (r6 == 1) goto L65;
     */
    @Override // p055G2.InterfaceC1198E
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo2440j(long j8, long j9, C4711s c4711s, MediaFormat mediaFormat) {
        int i8;
        int i9;
        ArrayList arrayList;
        int m9420n;
        int i10 = 0;
        this.f4979q.m3109a(j9, Long.valueOf(j8));
        byte[] bArr = c4711s.f18536B;
        int i11 = c4711s.f18537C;
        byte[] bArr2 = this.f4987y;
        int i12 = this.f4986x;
        this.f4987y = bArr;
        if (i11 == -1) {
            i11 = this.f4985w;
        }
        this.f4986x = i11;
        if (i12 == i11 && Arrays.equals(bArr2, this.f4987y)) {
            return;
        }
        byte[] bArr3 = this.f4987y;
        C1427g c1427g = null;
        if (bArr3 != null) {
            int i13 = this.f4986x;
            C5642y c5642y = new C5642y(bArr3);
            try {
                c5642y.m9409O(4);
                m9420n = c5642y.m9420n();
                c5642y.m9408N(0);
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (m9420n == 1886547818) {
                c5642y.m9409O(8);
                int i14 = c5642y.f22536b;
                int i15 = c5642y.f22537c;
                while (i14 < i15) {
                    int m9420n2 = c5642y.m9420n() + i14;
                    if (m9420n2 <= i14 || m9420n2 > i15) {
                        break;
                    }
                    int m9420n3 = c5642y.m9420n();
                    if (m9420n3 != 2037673328 && m9420n3 != 1836279920) {
                        c5642y.m9408N(m9420n2);
                        i14 = m9420n2;
                    }
                    c5642y.m9407M(m9420n2);
                    arrayList = AbstractC3656a.m6783H(c5642y);
                    break;
                }
                arrayList = null;
            } else {
                arrayList = AbstractC3656a.m6783H(c5642y);
            }
            if (arrayList != null) {
                int size = arrayList.size();
                if (size == 1) {
                    C1425e c1425e = (C1425e) arrayList.get(0);
                    c1427g = new C1427g(c1425e, c1425e, i13);
                } else if (size == 2) {
                    c1427g = new C1427g((C1425e) arrayList.get(0), (C1425e) arrayList.get(1), i13);
                }
            }
        }
        if (c1427g == null || !C1428h.m3131b(c1427g)) {
            int i16 = this.f4986x;
            float radians = (float) Math.toRadians(180.0f);
            float radians2 = (float) Math.toRadians(360.0f);
            float f8 = radians / 36;
            float f9 = radians2 / 72;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i17 = 0;
            int i18 = 0;
            for (int i19 = 36; i10 < i19; i19 = 36) {
                float f10 = radians / 2.0f;
                float f11 = (i10 * f8) - f10;
                int i20 = i10 + 1;
                float f12 = (i20 * f8) - f10;
                int i21 = 0;
                while (i21 < 73) {
                    int i22 = i20;
                    int i23 = i10;
                    float f13 = f12;
                    int i24 = i17;
                    int i25 = i18;
                    int i26 = 0;
                    while (i26 < 2) {
                        float f14 = radians;
                        float f15 = i21 * f9;
                        float f16 = (f15 + 3.1415927f) - (radians2 / 2.0f);
                        float f17 = radians2;
                        float f18 = f11;
                        double d8 = 50.0f;
                        double d9 = f16;
                        double d10 = i26 == 0 ? f11 : f13;
                        fArr[i24] = -((float) (Math.cos(d10) * Math.sin(d9) * d8));
                        fArr[i24 + 1] = (float) (Math.sin(d10) * d8);
                        int i27 = i24 + 3;
                        fArr[i24 + 2] = (float) (Math.cos(d10) * Math.cos(d9) * d8);
                        fArr2[i25] = f15 / f17;
                        int i28 = i25 + 2;
                        fArr2[i25 + 1] = ((i23 + i26) * f8) / f14;
                        if (i21 == 0 && i26 == 0) {
                            i8 = 1;
                            i9 = 3;
                        } else {
                            i8 = 1;
                            if (i21 == 72) {
                                i9 = 3;
                            }
                            i24 = i27;
                            i25 = i28;
                            i26 += i8;
                            radians = f14;
                            radians2 = f17;
                            f11 = f18;
                        }
                        System.arraycopy(fArr, i24, fArr, i27, i9);
                        i24 += 6;
                        System.arraycopy(fArr2, i25, fArr2, i28, 2);
                        i25 += 4;
                        i26 += i8;
                        radians = f14;
                        radians2 = f17;
                        f11 = f18;
                    }
                    i21++;
                    i18 = i25;
                    i17 = i24;
                    i10 = i23;
                    f12 = f13;
                    radians = radians;
                    f11 = f11;
                    i20 = i22;
                }
                i10 = i20;
            }
            C1425e c1425e2 = new C1425e(new C1426f(0, 1, fArr, fArr2));
            c1427g = new C1427g(c1425e2, c1425e2, i16);
        }
        this.f4980r.m3109a(j9, c1427g);
    }

    @Override // p064H2.InterfaceC1421a
    /* renamed from: k */
    public final void mo3106k() {
        this.f4979q.m3114f();
        C0575p c0575p = this.f4978p;
        ((C1426f) c0575p.f2051p).m3114f();
        c0575p.f2048m = false;
        this.f4976n.set(true);
    }
}
