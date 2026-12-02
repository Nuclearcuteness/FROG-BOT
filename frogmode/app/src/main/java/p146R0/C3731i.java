package p146R0;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: R0.i */
/* loaded from: classes3.dex */
public final class C3731i {

    /* renamed from: a */
    public static final C3731i f13525a = new C3731i();

    /* renamed from: a */
    public final boolean m6922a(Canvas canvas, float f8, float f9, float f10, float f11) {
        boolean quickReject;
        quickReject = canvas.quickReject(f8, f9, f10, f11);
        return quickReject;
    }

    /* renamed from: b */
    public final boolean m6923b(Canvas canvas, Path path) {
        boolean quickReject;
        quickReject = canvas.quickReject(path);
        return quickReject;
    }

    /* renamed from: c */
    public final boolean m6924c(Canvas canvas, RectF rectF) {
        boolean quickReject;
        quickReject = canvas.quickReject(rectF);
        return quickReject;
    }
}
