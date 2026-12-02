package p038E3;

import android.view.animation.Interpolator;

/* renamed from: E3.x */
/* loaded from: classes3.dex */
public final class InterpolatorC0795x implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f8) {
        float f9 = f8 - 1.0f;
        return (f9 * f9 * f9 * f9 * f9) + 1.0f;
    }
}
