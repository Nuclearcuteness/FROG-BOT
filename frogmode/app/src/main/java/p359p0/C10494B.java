package p359p0;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;

/* renamed from: p0.B */
/* loaded from: classes3.dex */
public final class C10494B {

    /* renamed from: a */
    public static final C10494B f44606a = new C10494B();

    /* renamed from: a */
    public final float[] m16835a(ColorMatrixColorFilter colorMatrixColorFilter) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrixColorFilter.getColorMatrix(colorMatrix);
        return colorMatrix.getArray();
    }
}
