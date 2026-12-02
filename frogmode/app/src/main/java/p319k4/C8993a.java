package p319k4;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p213Y6.AbstractC5779a;
import p349o.AbstractC10303E;
import p389s4.EnumC10885g;

/* renamed from: k4.a */
/* loaded from: classes3.dex */
public final class C8993a extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: m */
    public final EnumC10885g f37645m;

    /* renamed from: n */
    public final int f37646n;

    /* renamed from: o */
    public final boolean f37647o;

    /* renamed from: p */
    public final ArrayList f37648p = new ArrayList();

    /* renamed from: q */
    public final int f37649q;

    /* renamed from: r */
    public final int f37650r;

    /* renamed from: s */
    public long f37651s;

    /* renamed from: t */
    public int f37652t;

    /* renamed from: u */
    public int f37653u;

    /* renamed from: v */
    public Drawable f37654v;

    /* renamed from: w */
    public final Drawable f37655w;

    public C8993a(Drawable drawable, EnumC10885g enumC10885g, int i8, boolean z8) {
        this.f37645m = enumC10885g;
        this.f37646n = i8;
        this.f37647o = z8;
        this.f37649q = m15095a(null, drawable != null ? Integer.valueOf(drawable.getIntrinsicWidth()) : null);
        this.f37650r = m15095a(null, drawable != null ? Integer.valueOf(drawable.getIntrinsicHeight()) : null);
        this.f37652t = 255;
        this.f37654v = null;
        Drawable mutate = drawable != null ? drawable.mutate() : null;
        this.f37655w = mutate;
        if (i8 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
        Drawable drawable2 = this.f37654v;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        if (mutate != null) {
            mutate.setCallback(this);
        }
    }

    /* renamed from: a */
    public final int m15095a(Integer num, Integer num2) {
        if ((num != null && num.intValue() == -1) || (num2 != null && num2.intValue() == -1)) {
            return -1;
        }
        return Math.max(num != null ? num.intValue() : -1, num2 != null ? num2.intValue() : -1);
    }

    /* renamed from: b */
    public final void m15096b(Drawable drawable, Rect rect) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(rect);
            return;
        }
        int width = rect.width();
        int height = rect.height();
        double m6410u = AbstractC3488b.m6410u(intrinsicWidth, intrinsicHeight, width, height, this.f37645m);
        double d8 = 2;
        int m9569L = AbstractC5779a.m9569L((width - (intrinsicWidth * m6410u)) / d8);
        int m9569L2 = AbstractC5779a.m9569L((height - (m6410u * intrinsicHeight)) / d8);
        drawable.setBounds(rect.left + m9569L, rect.top + m9569L2, rect.right - m9569L, rect.bottom - m9569L2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int save;
        Drawable drawable;
        int i8 = this.f37653u;
        if (i8 == 0) {
            Drawable drawable2 = this.f37654v;
            if (drawable2 != null) {
                drawable2.setAlpha(this.f37652t);
                save = canvas.save();
                try {
                    drawable2.draw(canvas);
                    return;
                } finally {
                }
            }
            return;
        }
        Drawable drawable3 = this.f37655w;
        if (i8 == 2) {
            if (drawable3 != null) {
                drawable3.setAlpha(this.f37652t);
                save = canvas.save();
                try {
                    drawable3.draw(canvas);
                    return;
                } finally {
                }
            }
            return;
        }
        double uptimeMillis = (SystemClock.uptimeMillis() - this.f37651s) / this.f37646n;
        double m6299C = AbstractC3487a.m6299C(uptimeMillis, 0.0d, 1.0d);
        int i9 = this.f37652t;
        int i10 = (int) (m6299C * i9);
        if (this.f37647o) {
            i9 -= i10;
        }
        boolean z8 = uptimeMillis >= 1.0d;
        if (!z8 && (drawable = this.f37654v) != null) {
            drawable.setAlpha(i9);
            save = canvas.save();
            try {
                drawable.draw(canvas);
            } finally {
            }
        }
        if (drawable3 != null) {
            drawable3.setAlpha(i10);
            save = canvas.save();
            try {
                drawable3.draw(canvas);
            } finally {
            }
        }
        if (!z8) {
            invalidateSelf();
            return;
        }
        this.f37653u = 2;
        this.f37654v = null;
        ArrayList arrayList = this.f37648p;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f37652t;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        ColorFilter colorFilter;
        int i8 = this.f37653u;
        if (i8 == 0) {
            Drawable drawable = this.f37654v;
            if (drawable != null) {
                return drawable.getColorFilter();
            }
            return null;
        }
        Drawable drawable2 = this.f37655w;
        if (i8 != 1) {
            if (i8 == 2 && drawable2 != null) {
                return drawable2.getColorFilter();
            }
            return null;
        }
        if (drawable2 != null && (colorFilter = drawable2.getColorFilter()) != null) {
            return colorFilter;
        }
        Drawable drawable3 = this.f37654v;
        if (drawable3 != null) {
            return drawable3.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f37650r;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f37649q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f37654v;
        int i8 = this.f37653u;
        if (i8 == 0) {
            if (drawable != null) {
                return drawable.getOpacity();
            }
            return -2;
        }
        Drawable drawable2 = this.f37655w;
        if (i8 == 2) {
            if (drawable2 != null) {
                return drawable2.getOpacity();
            }
            return -2;
        }
        if (drawable != null && drawable2 != null) {
            return Drawable.resolveOpacity(drawable.getOpacity(), drawable2.getOpacity());
        }
        if (drawable != null) {
            return drawable.getOpacity();
        }
        if (drawable2 != null) {
            return drawable2.getOpacity();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f37653u == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f37654v;
        if (drawable != null) {
            m15096b(drawable, rect);
        }
        Drawable drawable2 = this.f37655w;
        if (drawable2 != null) {
            m15096b(drawable2, rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i8) {
        Drawable drawable = this.f37654v;
        boolean level = drawable != null ? drawable.setLevel(i8) : false;
        Drawable drawable2 = this.f37655w;
        return level || (drawable2 != null ? drawable2.setLevel(i8) : false);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f37654v;
        boolean state = drawable != null ? drawable.setState(iArr) : false;
        Drawable drawable2 = this.f37655w;
        return state || (drawable2 != null ? drawable2.setState(iArr) : false);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        scheduleSelf(runnable, j8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i8) {
        if (i8 < 0 || i8 >= 256) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Invalid alpha: ").toString());
        }
        this.f37652t = i8;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f37654v;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        Drawable drawable2 = this.f37655w;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i8) {
        Drawable drawable = this.f37654v;
        if (drawable != null) {
            drawable.setTint(i8);
        }
        Drawable drawable2 = this.f37655w;
        if (drawable2 != null) {
            drawable2.setTint(i8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintBlendMode(BlendMode blendMode) {
        Drawable drawable = this.f37654v;
        if (drawable != null) {
            drawable.setTintBlendMode(blendMode);
        }
        Drawable drawable2 = this.f37655w;
        if (drawable2 != null) {
            drawable2.setTintBlendMode(blendMode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f37654v;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
        Drawable drawable2 = this.f37655w;
        if (drawable2 != null) {
            drawable2.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f37654v;
        if (drawable != null) {
            drawable.setTintMode(mode);
        }
        Drawable drawable2 = this.f37655w;
        if (drawable2 != null) {
            drawable2.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Object obj = this.f37654v;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.start();
        }
        Object obj2 = this.f37655w;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.start();
        }
        if (this.f37653u != 0) {
            return;
        }
        this.f37653u = 1;
        this.f37651s = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f37648p;
        if (arrayList.size() <= 0) {
            invalidateSelf();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Object obj = this.f37654v;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.stop();
        }
        Object obj2 = this.f37655w;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.stop();
        }
        if (this.f37653u != 2) {
            this.f37653u = 2;
            this.f37654v = null;
            ArrayList arrayList = this.f37648p;
            if (arrayList.size() <= 0) {
                return;
            }
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
