package p358p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import p134P5.C3540c;
import p300i5.C8213r2;

/* renamed from: p.t */
/* loaded from: classes3.dex */
public final class C10479t {

    /* renamed from: b */
    public static final PorterDuff.Mode f44557b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public static C10479t f44558c;

    /* renamed from: a */
    public C10404M0 f44559a;

    /* renamed from: a */
    public static synchronized C10479t m16790a() {
        C10479t c10479t;
        synchronized (C10479t.class) {
            try {
                if (f44558c == null) {
                    m16791c();
                }
                c10479t = f44558c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10479t;
    }

    /* renamed from: c */
    public static synchronized void m16791c() {
        synchronized (C10479t.class) {
            if (f44558c == null) {
                C10479t c10479t = new C10479t();
                f44558c = c10479t;
                c10479t.f44559a = C10404M0.m16676d();
                f44558c.f44559a.m16687l(new C3540c(2));
            }
        }
    }

    /* renamed from: d */
    public static void m16792d(Drawable drawable, C8213r2 c8213r2, int[] iArr) {
        PorterDuff.Mode mode = C10404M0.f44345h;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z8 = c8213r2.f35178c;
        if (z8 || c8213r2.f35177b) {
            PorterDuffColorFilter porterDuffColorFilter = null;
            ColorStateList colorStateList = z8 ? (ColorStateList) c8213r2.f35179d : null;
            PorterDuff.Mode mode2 = c8213r2.f35177b ? (PorterDuff.Mode) c8213r2.f35180e : C10404M0.f44345h;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilter = C10404M0.m16677h(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilter);
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    /* renamed from: b */
    public final synchronized Drawable m16793b(Context context, int i8) {
        return this.f44559a.m16683f(context, i8);
    }
}
