package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;

/* loaded from: classes3.dex */
class InnerZoneDrawable extends Drawable {

    /* renamed from: a */
    public float f26674a;

    /* renamed from: b */
    public float f26675b;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f26675b > 0.0f) {
            throw null;
        }
        canvas.drawCircle(0.0f, 0.0f, this.f26674a * 0.0f, null);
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
    public void setPulseAlpha(float f8) {
        this.f26675b = f8;
        invalidateSelf();
    }

    @Keep
    public void setPulseScale(float f8) {
        invalidateSelf();
    }

    @Keep
    public void setScale(float f8) {
        this.f26674a = f8;
        invalidateSelf();
    }
}
