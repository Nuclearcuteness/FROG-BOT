package p146R0;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.text.MeasuredText;

/* renamed from: R0.h */
/* loaded from: classes3.dex */
public final class C3730h {

    /* renamed from: a */
    public static final C3730h f13524a = new C3730h();

    /* renamed from: a */
    public final void m6913a(Canvas canvas) {
        canvas.disableZ();
    }

    /* renamed from: b */
    public final void m6914b(Canvas canvas, int i8, BlendMode blendMode) {
        canvas.drawColor(i8, blendMode);
    }

    /* renamed from: c */
    public final void m6915c(Canvas canvas, long j8) {
        canvas.drawColor(j8);
    }

    /* renamed from: d */
    public final void m6916d(Canvas canvas, long j8, BlendMode blendMode) {
        canvas.drawColor(j8, blendMode);
    }

    /* renamed from: e */
    public final void m6917e(Canvas canvas, RectF rectF, float f8, float f9, RectF rectF2, float f10, float f11, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, f8, f9, rectF2, f10, f11, paint);
    }

    /* renamed from: f */
    public final void m6918f(Canvas canvas, RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    /* renamed from: g */
    public final void m6919g(Canvas canvas, RenderNode renderNode) {
        canvas.drawRenderNode(renderNode);
    }

    /* renamed from: h */
    public final void m6920h(Canvas canvas, MeasuredText measuredText, int i8, int i9, int i10, int i11, float f8, float f9, boolean z8, Paint paint) {
        canvas.drawTextRun(measuredText, i8, i9, i10, i11, f8, f9, z8, paint);
    }

    /* renamed from: i */
    public final void m6921i(Canvas canvas) {
        canvas.enableZ();
    }
}
