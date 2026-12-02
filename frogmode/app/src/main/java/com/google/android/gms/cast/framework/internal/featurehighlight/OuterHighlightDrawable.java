package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;

/* loaded from: classes3.dex */
class OuterHighlightDrawable extends Drawable {

    /* renamed from: a */
    public float f26676a;

    /* renamed from: b */
    public float f26677b;

    /* renamed from: c */
    public float f26678c;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawCircle(this.f26677b + 0.0f, this.f26678c + 0.0f, 0.0f * this.f26676a, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i8) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw null;
    }

    @Keep
    public void setScale(float f8) {
        this.f26676a = f8;
        invalidateSelf();
    }

    @Keep
    public void setTranslationX(float f8) {
        this.f26677b = f8;
        invalidateSelf();
    }

    @Keep
    public void setTranslationY(float f8) {
        this.f26678c = f8;
        invalidateSelf();
    }
}
