package androidx.mediarouter.app;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import p181V1.AbstractC4881d;
import p358p.C10389F;

/* loaded from: classes3.dex */
class MediaRouteVolumeSlider extends C10389F {

    /* renamed from: n */
    public final float f25035n;

    /* renamed from: o */
    public boolean f25036o;

    /* renamed from: p */
    public Drawable f25037p;

    /* renamed from: q */
    public int f25038q;

    /* renamed from: r */
    public int f25039r;

    public MediaRouteVolumeSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25035n = AbstractC4881d.m8119y(context);
    }

    /* renamed from: a */
    public final void m10634a(int i8, int i9) {
        if (this.f25038q != i8) {
            if (Color.alpha(i8) != 255) {
                Log.e("MediaRouteVolumeSlider", "Volume slider progress and thumb color cannot be translucent: #" + Integer.toHexString(i8));
            }
            this.f25038q = i8;
        }
        if (this.f25039r != i9) {
            if (Color.alpha(i9) != 255) {
                Log.e("MediaRouteVolumeSlider", "Volume slider background color cannot be translucent: #" + Integer.toHexString(i9));
            }
            this.f25039r = i9;
        }
    }

    /* renamed from: b */
    public final void m10635b(boolean z8) {
        if (this.f25036o == z8) {
            return;
        }
        this.f25036o = z8;
        super.setThumb(z8 ? null : this.f25037p);
    }

    @Override // p358p.C10389F, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int i8 = isEnabled() ? 255 : (int) (this.f25035n * 255.0f);
        Drawable drawable = this.f25037p;
        int i9 = this.f25038q;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(i9, mode);
        this.f25037p.setAlpha(i8);
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) getProgressDrawable();
            Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
            layerDrawable.findDrawableByLayerId(R.id.background).setColorFilter(this.f25039r, mode);
            progressDrawable = findDrawableByLayerId;
        }
        progressDrawable.setColorFilter(this.f25038q, mode);
        progressDrawable.setAlpha(i8);
    }

    @Override // android.widget.AbsSeekBar
    public final void setThumb(Drawable drawable) {
        this.f25037p = drawable;
        if (this.f25036o) {
            drawable = null;
        }
        super.setThumb(drawable);
    }
}
