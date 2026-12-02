package p323l;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import p037E2.RunnableC0732n;
import p132P3.C3494b;
import p241b7.AbstractC6437i;

/* renamed from: l.f */
/* loaded from: classes3.dex */
public abstract class AbstractC9549f extends Drawable implements Drawable.Callback {

    /* renamed from: y */
    public static final /* synthetic */ int f40252y = 0;

    /* renamed from: m */
    public C9545b f40253m;

    /* renamed from: n */
    public Rect f40254n;

    /* renamed from: o */
    public Drawable f40255o;

    /* renamed from: p */
    public Drawable f40256p;

    /* renamed from: q */
    public int f40257q;

    /* renamed from: r */
    public boolean f40258r;

    /* renamed from: s */
    public int f40259s;

    /* renamed from: t */
    public boolean f40260t;

    /* renamed from: u */
    public RunnableC0732n f40261u;

    /* renamed from: v */
    public long f40262v;

    /* renamed from: w */
    public long f40263w;

    /* renamed from: x */
    public C3494b f40264x;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m15824a(boolean z8) {
        boolean z9;
        Drawable drawable;
        boolean z10 = true;
        this.f40258r = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f40255o;
        if (drawable2 != null) {
            long j8 = this.f40262v;
            if (j8 != 0) {
                if (j8 > uptimeMillis) {
                    drawable2.setAlpha(((255 - (((int) ((j8 - uptimeMillis) * 255)) / this.f40253m.f40238y)) * this.f40257q) / 255);
                    z9 = true;
                    drawable = this.f40256p;
                    if (drawable == null) {
                        long j9 = this.f40263w;
                        if (j9 != 0) {
                            if (j9 > uptimeMillis) {
                                drawable.setAlpha(((((int) ((j9 - uptimeMillis) * 255)) / this.f40253m.f40239z) * this.f40257q) / 255);
                                if (z8 && z10) {
                                    scheduleSelf(this.f40261u, uptimeMillis + 16);
                                    return;
                                }
                                return;
                            }
                            drawable.setVisible(false, false);
                            this.f40256p = null;
                            this.f40263w = 0L;
                        }
                    } else {
                        this.f40263w = 0L;
                    }
                    z10 = z9;
                    if (z8) {
                        return;
                    } else {
                        return;
                    }
                }
                drawable2.setAlpha(this.f40257q);
                this.f40262v = 0L;
            }
        } else {
            this.f40262v = 0L;
        }
        z9 = false;
        drawable = this.f40256p;
        if (drawable == null) {
        }
        z10 = z9;
        if (z8) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        C9545b c9545b = this.f40253m;
        if (theme == null) {
            c9545b.getClass();
            return;
        }
        c9545b.m15817c();
        int i8 = c9545b.f40221h;
        Drawable[] drawableArr = c9545b.f40220g;
        for (int i9 = 0; i9 < i8; i9++) {
            Drawable drawable = drawableArr[i9];
            if (drawable != null && drawable.canApplyTheme()) {
                drawableArr[i9].applyTheme(theme);
                c9545b.f40218e |= drawableArr[i9].getChangingConfigurations();
            }
        }
        Resources resources = theme.getResources();
        if (resources != null) {
            c9545b.f40215b = resources;
            int i10 = resources.getDisplayMetrics().densityDpi;
            if (i10 == 0) {
                i10 = 160;
            }
            int i11 = c9545b.f40216c;
            c9545b.f40216c = i10;
            if (i11 != i10) {
                c9545b.f40226m = false;
                c9545b.f40223j = false;
            }
        }
    }

    /* renamed from: b */
    public final void m15825b(Drawable drawable) {
        if (this.f40264x == null) {
            this.f40264x = new C3494b();
        }
        C3494b c3494b = this.f40264x;
        c3494b.f12689n = drawable.getCallback();
        drawable.setCallback(c3494b);
        try {
            if (this.f40253m.f40238y <= 0 && this.f40258r) {
                drawable.setAlpha(this.f40257q);
            }
            C9545b c9545b = this.f40253m;
            if (c9545b.f40206C) {
                drawable.setColorFilter(c9545b.f40205B);
            } else {
                if (c9545b.f40209F) {
                    drawable.setTintList(c9545b.f40207D);
                }
                C9545b c9545b2 = this.f40253m;
                if (c9545b2.f40210G) {
                    drawable.setTintMode(c9545b2.f40208E);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f40253m.f40236w);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                AbstractC6437i.m11023M(drawable, AbstractC6437i.m11017G(this));
            }
            drawable.setAutoMirrored(this.f40253m.f40204A);
            Rect rect = this.f40254n;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
            C3494b c3494b2 = this.f40264x;
            Drawable.Callback callback = (Drawable.Callback) c3494b2.f12689n;
            c3494b2.f12689n = null;
            drawable.setCallback(callback);
        } catch (Throwable th) {
            C3494b c3494b3 = this.f40264x;
            Drawable.Callback callback2 = (Drawable.Callback) c3494b3.f12689n;
            c3494b3.f12689n = null;
            drawable.setCallback(callback2);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m15826c(int i8) {
        RunnableC0732n runnableC0732n;
        if (i8 == this.f40259s) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f40253m.f40239z > 0) {
            Drawable drawable = this.f40256p;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f40255o;
            if (drawable2 != null) {
                this.f40256p = drawable2;
                this.f40263w = this.f40253m.f40239z + uptimeMillis;
            } else {
                this.f40256p = null;
                this.f40263w = 0L;
            }
        } else {
            Drawable drawable3 = this.f40255o;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i8 >= 0) {
            C9545b c9545b = this.f40253m;
            if (i8 < c9545b.f40221h) {
                Drawable m15818d = c9545b.m15818d(i8);
                this.f40255o = m15818d;
                this.f40259s = i8;
                if (m15818d != null) {
                    int i9 = this.f40253m.f40238y;
                    if (i9 > 0) {
                        this.f40262v = uptimeMillis + i9;
                    }
                    m15825b(m15818d);
                }
                if (this.f40262v == 0 || this.f40263w != 0) {
                    runnableC0732n = this.f40261u;
                    if (runnableC0732n != null) {
                        this.f40261u = new RunnableC0732n(15, (C9548e) this);
                    } else {
                        unscheduleSelf(runnableC0732n);
                    }
                    m15824a(true);
                }
                invalidateSelf();
                return true;
            }
        }
        this.f40255o = null;
        this.f40259s = -1;
        if (this.f40262v == 0) {
        }
        runnableC0732n = this.f40261u;
        if (runnableC0732n != null) {
        }
        m15824a(true);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return this.f40253m.canApplyTheme();
    }

    /* renamed from: d */
    public abstract void mo15822d(C9545b c9545b);

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f40255o;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f40256p;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f40257q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f40253m.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        boolean z8;
        C9545b c9545b = this.f40253m;
        if (!c9545b.f40234u) {
            c9545b.m15817c();
            c9545b.f40234u = true;
            int i8 = c9545b.f40221h;
            Drawable[] drawableArr = c9545b.f40220g;
            int i9 = 0;
            while (true) {
                if (i9 >= i8) {
                    c9545b.f40235v = true;
                    z8 = true;
                    break;
                }
                if (drawableArr[i9].getConstantState() == null) {
                    c9545b.f40235v = false;
                    z8 = false;
                    break;
                }
                i9++;
            }
        } else {
            z8 = c9545b.f40235v;
        }
        if (!z8) {
            return null;
        }
        this.f40253m.f40217d = getChangingConfigurations();
        return this.f40253m;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f40255o;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f40254n;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        C9545b c9545b = this.f40253m;
        if (c9545b.f40225l) {
            if (!c9545b.f40226m) {
                c9545b.m15816b();
            }
            return c9545b.f40228o;
        }
        Drawable drawable = this.f40255o;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        C9545b c9545b = this.f40253m;
        if (c9545b.f40225l) {
            if (!c9545b.f40226m) {
                c9545b.m15816b();
            }
            return c9545b.f40227n;
        }
        Drawable drawable = this.f40255o;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        C9545b c9545b = this.f40253m;
        if (c9545b.f40225l) {
            if (!c9545b.f40226m) {
                c9545b.m15816b();
            }
            return c9545b.f40230q;
        }
        Drawable drawable = this.f40255o;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        C9545b c9545b = this.f40253m;
        if (c9545b.f40225l) {
            if (!c9545b.f40226m) {
                c9545b.m15816b();
            }
            return c9545b.f40229p;
        }
        Drawable drawable = this.f40255o;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f40255o;
        if (drawable != null && drawable.isVisible()) {
            C9545b c9545b = this.f40253m;
            if (c9545b.f40231r) {
                return c9545b.f40232s;
            }
            c9545b.m15817c();
            int i8 = c9545b.f40221h;
            Drawable[] drawableArr = c9545b.f40220g;
            r1 = i8 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i9 = 1; i9 < i8; i9++) {
                r1 = Drawable.resolveOpacity(r1, drawableArr[i9].getOpacity());
            }
            c9545b.f40232s = r1;
            c9545b.f40231r = true;
        }
        return r1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Drawable drawable = this.f40255o;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        C9545b c9545b = this.f40253m;
        boolean z8 = false;
        Rect rect2 = null;
        if (!c9545b.f40222i) {
            Rect rect3 = c9545b.f40224k;
            if (rect3 != null || c9545b.f40223j) {
                rect2 = rect3;
            } else {
                c9545b.m15817c();
                Rect rect4 = new Rect();
                int i8 = c9545b.f40221h;
                Drawable[] drawableArr = c9545b.f40220g;
                for (int i9 = 0; i9 < i8; i9++) {
                    if (drawableArr[i9].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i10 = rect4.left;
                        if (i10 > rect2.left) {
                            rect2.left = i10;
                        }
                        int i11 = rect4.top;
                        if (i11 > rect2.top) {
                            rect2.top = i11;
                        }
                        int i12 = rect4.right;
                        if (i12 > rect2.right) {
                            rect2.right = i12;
                        }
                        int i13 = rect4.bottom;
                        if (i13 > rect2.bottom) {
                            rect2.bottom = i13;
                        }
                    }
                }
                c9545b.f40223j = true;
                c9545b.f40224k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            if ((rect2.left | rect2.top | rect2.bottom | rect2.right) != 0) {
                z8 = true;
            }
        } else {
            Drawable drawable = this.f40255o;
            z8 = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (this.f40253m.f40204A && AbstractC6437i.m11017G(this) == 1) {
            int i14 = rect.left;
            rect.left = rect.right;
            rect.right = i14;
        }
        return z8;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        C9545b c9545b = this.f40253m;
        if (c9545b != null) {
            c9545b.f40231r = false;
            c9545b.f40233t = false;
        }
        if (drawable != this.f40255o || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f40253m.f40204A;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z8;
        Drawable drawable = this.f40256p;
        boolean z9 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f40256p = null;
            z8 = true;
        } else {
            z8 = false;
        }
        Drawable drawable2 = this.f40255o;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f40258r) {
                this.f40255o.setAlpha(this.f40257q);
            }
        }
        if (this.f40263w != 0) {
            this.f40263w = 0L;
            z8 = true;
        }
        if (this.f40262v != 0) {
            this.f40262v = 0L;
        } else {
            z9 = z8;
        }
        if (z9) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f40260t && super.mutate() == this) {
            C9548e c9548e = (C9548e) this;
            C9545b c9545b = new C9545b(c9548e.f40246B, c9548e, null);
            c9545b.f40212I = c9545b.f40212I.clone();
            c9545b.f40213J = c9545b.f40213J.clone();
            mo15822d(c9545b);
            this.f40260t = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f40256p;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f40255o;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i8) {
        C9545b c9545b = this.f40253m;
        int i9 = this.f40259s;
        int i10 = c9545b.f40221h;
        Drawable[] drawableArr = c9545b.f40220g;
        boolean z8 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            Drawable drawable = drawableArr[i11];
            if (drawable != null) {
                boolean m11023M = Build.VERSION.SDK_INT >= 23 ? AbstractC6437i.m11023M(drawable, i8) : false;
                if (i11 == i9) {
                    z8 = m11023M;
                }
            }
        }
        c9545b.f40237x = i8;
        return z8;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i8) {
        Drawable drawable = this.f40256p;
        if (drawable != null) {
            return drawable.setLevel(i8);
        }
        Drawable drawable2 = this.f40255o;
        if (drawable2 != null) {
            return drawable2.setLevel(i8);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        if (drawable != this.f40255o || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i8) {
        if (this.f40258r && this.f40257q == i8) {
            return;
        }
        this.f40258r = true;
        this.f40257q = i8;
        Drawable drawable = this.f40255o;
        if (drawable != null) {
            if (this.f40262v == 0) {
                drawable.setAlpha(i8);
            } else {
                m15824a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z8) {
        C9545b c9545b = this.f40253m;
        if (c9545b.f40204A != z8) {
            c9545b.f40204A = z8;
            Drawable drawable = this.f40255o;
            if (drawable != null) {
                drawable.setAutoMirrored(z8);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        C9545b c9545b = this.f40253m;
        c9545b.f40206C = true;
        if (c9545b.f40205B != colorFilter) {
            c9545b.f40205B = colorFilter;
            Drawable drawable = this.f40255o;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z8) {
        C9545b c9545b = this.f40253m;
        if (c9545b.f40236w != z8) {
            c9545b.f40236w = z8;
            Drawable drawable = this.f40255o;
            if (drawable != null) {
                drawable.setDither(z8);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f8, float f9) {
        Drawable drawable = this.f40255o;
        if (drawable != null) {
            drawable.setHotspot(f8, f9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i8, int i9, int i10, int i11) {
        Rect rect = this.f40254n;
        if (rect == null) {
            this.f40254n = new Rect(i8, i9, i10, i11);
        } else {
            rect.set(i8, i9, i10, i11);
        }
        Drawable drawable = this.f40255o;
        if (drawable != null) {
            drawable.setHotspotBounds(i8, i9, i10, i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i8) {
        setTintList(ColorStateList.valueOf(i8));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        C9545b c9545b = this.f40253m;
        c9545b.f40209F = true;
        if (c9545b.f40207D != colorStateList) {
            c9545b.f40207D = colorStateList;
            this.f40255o.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        C9545b c9545b = this.f40253m;
        c9545b.f40210G = true;
        if (c9545b.f40208E != mode) {
            c9545b.f40208E = mode;
            this.f40255o.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        boolean visible = super.setVisible(z8, z9);
        Drawable drawable = this.f40256p;
        if (drawable != null) {
            drawable.setVisible(z8, z9);
        }
        Drawable drawable2 = this.f40255o;
        if (drawable2 != null) {
            drawable2.setVisible(z8, z9);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f40255o || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
