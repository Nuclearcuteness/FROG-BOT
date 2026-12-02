package p132P3;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;
import p003A2.C0047P;
import p334m1.C10112d;
import p384s.C10825e;

/* renamed from: P3.n */
/* loaded from: classes3.dex */
public final class C3506n {

    /* renamed from: p */
    public static final Matrix f12726p = new Matrix();

    /* renamed from: a */
    public final Path f12727a;

    /* renamed from: b */
    public final Path f12728b;

    /* renamed from: c */
    public final Matrix f12729c;

    /* renamed from: d */
    public Paint f12730d;

    /* renamed from: e */
    public Paint f12731e;

    /* renamed from: f */
    public PathMeasure f12732f;

    /* renamed from: g */
    public final C3503k f12733g;

    /* renamed from: h */
    public float f12734h;

    /* renamed from: i */
    public float f12735i;

    /* renamed from: j */
    public float f12736j;

    /* renamed from: k */
    public float f12737k;

    /* renamed from: l */
    public int f12738l;

    /* renamed from: m */
    public String f12739m;

    /* renamed from: n */
    public Boolean f12740n;

    /* renamed from: o */
    public final C10825e f12741o;

    public C3506n() {
        this.f12729c = new Matrix();
        this.f12734h = 0.0f;
        this.f12735i = 0.0f;
        this.f12736j = 0.0f;
        this.f12737k = 0.0f;
        this.f12738l = 255;
        this.f12739m = null;
        this.f12740n = null;
        this.f12741o = new C10825e(0);
        this.f12733g = new C3503k();
        this.f12727a = new Path();
        this.f12728b = new Path();
    }

    /* renamed from: a */
    public final void m6501a(C3503k c3503k, Matrix matrix, Canvas canvas, int i8, int i9) {
        float f8;
        int i10;
        float f9;
        C3503k c3503k2 = c3503k;
        char c6 = 1;
        c3503k2.f12712a.set(matrix);
        Matrix matrix2 = c3503k2.f12712a;
        matrix2.preConcat(c3503k2.f12721j);
        canvas.save();
        char c8 = 0;
        int i11 = 0;
        while (true) {
            ArrayList arrayList = c3503k2.f12713b;
            if (i11 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            AbstractC3504l abstractC3504l = (AbstractC3504l) arrayList.get(i11);
            if (abstractC3504l instanceof C3503k) {
                m6501a((C3503k) abstractC3504l, matrix2, canvas, i8, i9);
            } else if (abstractC3504l instanceof AbstractC3505m) {
                AbstractC3505m abstractC3505m = (AbstractC3505m) abstractC3504l;
                float f10 = i8 / this.f12736j;
                float f11 = i9 / this.f12737k;
                float min = Math.min(f10, f11);
                Matrix matrix3 = this.f12729c;
                matrix3.set(matrix2);
                matrix3.postScale(f10, f11);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix2.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c8], fArr[c6]);
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f12 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > 0.0f ? Math.abs(f12) / max : 0.0f;
                if (abs != 0.0f) {
                    abstractC3505m.getClass();
                    Path path = this.f12727a;
                    path.reset();
                    C10112d[] c10112dArr = abstractC3505m.f12723a;
                    if (c10112dArr != null) {
                        C10112d.m16176b(c10112dArr, path);
                    }
                    Path path2 = this.f12728b;
                    path2.reset();
                    if (abstractC3505m instanceof C3501i) {
                        path2.setFillType(abstractC3505m.f12725c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix3);
                        canvas.clipPath(path2);
                    } else {
                        C3502j c3502j = (C3502j) abstractC3505m;
                        float f13 = c3502j.f12706i;
                        if (f13 != 0.0f || c3502j.f12707j != 1.0f) {
                            float f14 = c3502j.f12708k;
                            float f15 = (f13 + f14) % 1.0f;
                            float f16 = (c3502j.f12707j + f14) % 1.0f;
                            if (this.f12732f == null) {
                                this.f12732f = new PathMeasure();
                            }
                            this.f12732f.setPath(path, false);
                            float length = this.f12732f.getLength();
                            float f17 = f15 * length;
                            float f18 = f16 * length;
                            path.reset();
                            if (f17 > f18) {
                                this.f12732f.getSegment(f17, length, path, true);
                                f8 = 0.0f;
                                this.f12732f.getSegment(0.0f, f18, path, true);
                            } else {
                                f8 = 0.0f;
                                this.f12732f.getSegment(f17, f18, path, true);
                            }
                            path.rLineTo(f8, f8);
                        }
                        path2.addPath(path, matrix3);
                        C0047P c0047p = c3502j.f12703f;
                        if ((((Shader) c0047p.f106o) == null && c0047p.f105n == 0) ? false : true) {
                            if (this.f12731e == null) {
                                i10 = 16777215;
                                Paint paint = new Paint(1);
                                this.f12731e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            } else {
                                i10 = 16777215;
                            }
                            Paint paint2 = this.f12731e;
                            Shader shader = (Shader) c0047p.f106o;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix3);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(c3502j.f12705h * 255.0f));
                                f9 = 255.0f;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i12 = c0047p.f105n;
                                float f19 = c3502j.f12705h;
                                PorterDuff.Mode mode = C3509q.f12755v;
                                f9 = 255.0f;
                                paint2.setColor((i12 & i10) | (((int) (Color.alpha(i12) * f19)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(c3502j.f12725c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        } else {
                            i10 = 16777215;
                            f9 = 255.0f;
                        }
                        C0047P c0047p2 = c3502j.f12701d;
                        if (((Shader) c0047p2.f106o) != null || c0047p2.f105n != 0) {
                            if (this.f12730d == null) {
                                Paint paint3 = new Paint(1);
                                this.f12730d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.f12730d;
                            Paint.Join join = c3502j.f12710m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = c3502j.f12709l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(c3502j.f12711n);
                            Shader shader2 = (Shader) c0047p2.f106o;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix3);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(c3502j.f12704g * f9));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i13 = c0047p2.f105n;
                                float f20 = c3502j.f12704g;
                                PorterDuff.Mode mode2 = C3509q.f12755v;
                                paint4.setColor((i13 & i10) | (((int) (Color.alpha(i13) * f20)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(c3502j.f12702e * min * abs);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                i11++;
                c3503k2 = c3503k;
                c6 = 1;
                c8 = 0;
            }
            i11++;
            c3503k2 = c3503k;
            c6 = 1;
            c8 = 0;
        }
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f12738l;
    }

    public void setAlpha(float f8) {
        setRootAlpha((int) (f8 * 255.0f));
    }

    public void setRootAlpha(int i8) {
        this.f12738l = i8;
    }

    public C3506n(C3506n c3506n) {
        this.f12729c = new Matrix();
        this.f12734h = 0.0f;
        this.f12735i = 0.0f;
        this.f12736j = 0.0f;
        this.f12737k = 0.0f;
        this.f12738l = 255;
        this.f12739m = null;
        this.f12740n = null;
        C10825e c10825e = new C10825e(0);
        this.f12741o = c10825e;
        this.f12733g = new C3503k(c3506n.f12733g, c10825e);
        this.f12727a = new Path(c3506n.f12727a);
        this.f12728b = new Path(c3506n.f12728b);
        this.f12734h = c3506n.f12734h;
        this.f12735i = c3506n.f12735i;
        this.f12736j = c3506n.f12736j;
        this.f12737k = c3506n.f12737k;
        this.f12738l = c3506n.f12738l;
        this.f12739m = c3506n.f12739m;
        String str = c3506n.f12739m;
        if (str != null) {
            c10825e.put(str, this);
        }
        this.f12740n = c3506n.f12740n;
    }
}
