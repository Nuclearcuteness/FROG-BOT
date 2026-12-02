package p343n1;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.lang.reflect.Method;
import p241b7.AbstractC6437i;

/* renamed from: n1.d */
/* loaded from: classes3.dex */
public final class C10269d extends Drawable implements Drawable.Callback, InterfaceC10268c, InterfaceC10267b {

    /* renamed from: s */
    public static final PorterDuff.Mode f43740s = PorterDuff.Mode.SRC_IN;

    /* renamed from: t */
    public static Method f43741t;

    /* renamed from: m */
    public int f43742m;

    /* renamed from: n */
    public PorterDuff.Mode f43743n;

    /* renamed from: o */
    public boolean f43744o;

    /* renamed from: p */
    public C10270e f43745p;

    /* renamed from: q */
    public boolean f43746q;

    /* renamed from: r */
    public Drawable f43747r;

    /* renamed from: a */
    public static void m16378a() {
        if (f43741t == null) {
            try {
                f43741t = Drawable.class.getDeclaredMethod("isProjected", null);
            } catch (Exception e3) {
                Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e3);
            }
        }
    }

    /* renamed from: b */
    public final C10270e m16379b() {
        C10270e c10270e = this.f43745p;
        C10270e c10270e2 = new C10270e();
        c10270e2.f43750c = null;
        c10270e2.f43751d = f43740s;
        if (c10270e != null) {
            c10270e2.f43748a = c10270e.f43748a;
            c10270e2.f43749b = c10270e.f43749b;
            c10270e2.f43750c = c10270e.f43750c;
            c10270e2.f43751d = c10270e.f43751d;
        }
        return c10270e2;
    }

    /* renamed from: c */
    public final boolean m16380c(int[] iArr) {
        boolean state = this.f43747r.setState(iArr);
        boolean z8 = false;
        if (!(this instanceof C10269d)) {
            C10270e c10270e = this.f43745p;
            ColorStateList colorStateList = c10270e.f43750c;
            PorterDuff.Mode mode = c10270e.f43751d;
            if (colorStateList == null || mode == null) {
                this.f43744o = false;
                clearColorFilter();
            } else {
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (!this.f43744o || colorForState != this.f43742m || mode != this.f43743n) {
                    setColorFilter(colorForState, mode);
                    this.f43742m = colorForState;
                    this.f43743n = mode;
                    z8 = true;
                    this.f43744o = true;
                }
            }
        }
        return z8 || state;
    }

    /* renamed from: d */
    public final void m16381d(Drawable drawable) {
        Drawable drawable2 = this.f43747r;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f43747r = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            C10270e c10270e = this.f43745p;
            if (c10270e != null) {
                c10270e.f43749b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f43747r.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        C10270e c10270e = this.f43745p;
        return changingConfigurations | (c10270e != null ? c10270e.getChangingConfigurations() : 0) | this.f43747r.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        C10270e c10270e = this.f43745p;
        if (c10270e == null || c10270e.f43749b == null) {
            return null;
        }
        c10270e.f43748a = getChangingConfigurations();
        return this.f43745p;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f43747r.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        return this.f43747r.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f43747r.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f43747r.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getLayoutDirection() {
        return AbstractC6437i.m11017G(this.f43747r);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.f43747r.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.f43747r.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f43747r.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.f43747r.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f43747r.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final int[] getState() {
        return this.f43747r.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        return this.f43747r.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f43747r.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isProjected() {
        Method method;
        Drawable drawable = this.f43747r;
        if (drawable == null || (method = f43741t) == null) {
            return false;
        }
        try {
            return ((Boolean) method.invoke(drawable, null)).booleanValue();
        } catch (Exception e3) {
            Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e3);
            return false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        C10270e c10270e;
        ColorStateList colorStateList = ((this instanceof C10269d) || (c10270e = this.f43745p) == null) ? null : c10270e.f43750c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f43747r.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f43747r.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f43746q && super.mutate() == this) {
            this.f43745p = m16379b();
            Drawable drawable = this.f43747r;
            if (drawable != null) {
                drawable.mutate();
            }
            C10270e c10270e = this.f43745p;
            if (c10270e != null) {
                Drawable drawable2 = this.f43747r;
                c10270e.f43749b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f43746q = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f43747r;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i8) {
        return AbstractC6437i.m11023M(this.f43747r, i8);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i8) {
        return this.f43747r.setLevel(i8);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        scheduleSelf(runnable, j8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i8) {
        this.f43747r.setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z8) {
        this.f43747r.setAutoMirrored(z8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setChangingConfigurations(int i8) {
        this.f43747r.setChangingConfigurations(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f43747r.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z8) {
        this.f43747r.setDither(z8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z8) {
        this.f43747r.setFilterBitmap(z8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f8, float f9) {
        this.f43747r.setHotspot(f8, f9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i8, int i9, int i10, int i11) {
        this.f43747r.setHotspotBounds(i8, i9, i10, i11);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        if (!m16380c(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i8) {
        this.f43747r.setTint(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f43747r.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f43747r.setTintMode(mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z8, boolean z9) {
        return super.setVisible(z8, z9) || this.f43747r.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
