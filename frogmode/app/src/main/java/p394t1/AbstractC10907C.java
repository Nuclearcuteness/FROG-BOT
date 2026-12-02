package p394t1;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: t1.C */
/* loaded from: classes.dex */
public abstract class AbstractC10907C {
    /* renamed from: a */
    public static C10955m0 m17747a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        C10955m0 m17875c = C10955m0.m17875c(null, rootWindowInsets);
        C10951k0 c10951k0 = m17875c.f46590a;
        c10951k0.mo17847r(m17875c);
        c10951k0.mo17839d(view.getRootView());
        return m17875c;
    }

    /* renamed from: b */
    public static void m17748b(View view, int i8, int i9) {
        view.setScrollIndicators(i8, i9);
    }
}
