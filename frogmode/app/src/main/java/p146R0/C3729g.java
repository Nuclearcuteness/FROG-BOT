package p146R0;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: R0.g */
/* loaded from: classes3.dex */
public final class C3729g {

    /* renamed from: a */
    public static final C3729g f13523a = new C3729g();

    /* renamed from: a */
    public final boolean m6908a(Canvas canvas, Path path) {
        boolean clipOutPath;
        clipOutPath = canvas.clipOutPath(path);
        return clipOutPath;
    }

    /* renamed from: b */
    public final boolean m6909b(Canvas canvas, float f8, float f9, float f10, float f11) {
        boolean clipOutRect;
        clipOutRect = canvas.clipOutRect(f8, f9, f10, f11);
        return clipOutRect;
    }

    /* renamed from: c */
    public final boolean m6910c(Canvas canvas, int i8, int i9, int i10, int i11) {
        boolean clipOutRect;
        clipOutRect = canvas.clipOutRect(i8, i9, i10, i11);
        return clipOutRect;
    }

    /* renamed from: d */
    public final boolean m6911d(Canvas canvas, Rect rect) {
        boolean clipOutRect;
        clipOutRect = canvas.clipOutRect(rect);
        return clipOutRect;
    }

    /* renamed from: e */
    public final boolean m6912e(Canvas canvas, RectF rectF) {
        boolean clipOutRect;
        clipOutRect = canvas.clipOutRect(rectF);
        return clipOutRect;
    }
}
