package p359p0;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* renamed from: p0.i */
/* loaded from: classes.dex */
public final class C10533i {

    /* renamed from: a */
    public final Paint f44692a;

    /* renamed from: b */
    public int f44693b = 3;

    /* renamed from: c */
    public Shader f44694c;

    /* renamed from: d */
    public AbstractC10549y f44695d;

    public C10533i(Paint paint) {
        this.f44692a = paint;
    }

    /* renamed from: a */
    public final int m17031a() {
        Paint.Cap strokeCap = this.f44692a.getStrokeCap();
        int i8 = strokeCap == null ? -1 : AbstractC10534j.f44696a[strokeCap.ordinal()];
        if (i8 == 1) {
            return 0;
        }
        if (i8 != 2) {
            return i8 != 3 ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: b */
    public final int m17032b() {
        Paint.Join strokeJoin = this.f44692a.getStrokeJoin();
        int i8 = strokeJoin == null ? -1 : AbstractC10534j.f44697b[strokeJoin.ordinal()];
        if (i8 == 1) {
            return 0;
        }
        if (i8 != 2) {
            return i8 != 3 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: c */
    public final void m17033c(float f8) {
        this.f44692a.setAlpha((int) Math.rint(f8 * 255.0f));
    }

    /* renamed from: d */
    public final void m17034d(int i8) {
        if (this.f44693b == i8) {
            return;
        }
        this.f44693b = i8;
        int i9 = Build.VERSION.SDK_INT;
        Paint paint = this.f44692a;
        if (i9 >= 29) {
            C10531g0.f44690a.m17029a(paint, i8);
        } else {
            paint.setXfermode(new PorterDuffXfermode(AbstractC10513V.m16886G(i8)));
        }
    }

    /* renamed from: e */
    public final void m17035e(long j8) {
        this.f44692a.setColor(AbstractC10513V.m16884E(j8));
    }

    /* renamed from: f */
    public final void m17036f(AbstractC10549y abstractC10549y) {
        this.f44695d = abstractC10549y;
        this.f44692a.setColorFilter(abstractC10549y != null ? abstractC10549y.f44724a : null);
    }

    /* renamed from: g */
    public final void m17037g(int i8) {
        this.f44692a.setFilterBitmap(!(i8 == 0));
    }

    /* renamed from: h */
    public final void m17038h(Shader shader) {
        this.f44694c = shader;
        this.f44692a.setShader(shader);
    }

    /* renamed from: i */
    public final void m17039i(int i8) {
        this.f44692a.setStrokeCap(i8 == 2 ? Paint.Cap.SQUARE : i8 == 1 ? Paint.Cap.ROUND : i8 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    /* renamed from: j */
    public final void m17040j(int i8) {
        this.f44692a.setStrokeJoin(i8 == 0 ? Paint.Join.MITER : i8 == 2 ? Paint.Join.BEVEL : i8 == 1 ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    /* renamed from: k */
    public final void m17041k(float f8) {
        this.f44692a.setStrokeWidth(f8);
    }

    /* renamed from: l */
    public final void m17042l(int i8) {
        this.f44692a.setStyle(i8 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
