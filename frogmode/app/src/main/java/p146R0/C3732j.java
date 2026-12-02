package p146R0;

import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.fonts.Font;

/* renamed from: R0.j */
/* loaded from: classes3.dex */
public final class C3732j {

    /* renamed from: a */
    public static final C3732j f13526a = new C3732j();

    /* renamed from: a */
    public final void m6925a(Canvas canvas, int[] iArr, int i8, float[] fArr, int i9, int i10, Font font, Paint paint) {
        canvas.drawGlyphs(iArr, i8, fArr, i9, i10, font, paint);
    }

    /* renamed from: b */
    public final void m6926b(Canvas canvas, NinePatch ninePatch, Rect rect, Paint paint) {
        canvas.drawPatch(ninePatch, rect, paint);
    }

    /* renamed from: c */
    public final void m6927c(Canvas canvas, NinePatch ninePatch, RectF rectF, Paint paint) {
        canvas.drawPatch(ninePatch, rectF, paint);
    }
}
