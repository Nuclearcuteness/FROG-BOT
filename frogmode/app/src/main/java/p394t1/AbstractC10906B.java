package p394t1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.frogmode.skeleton.R;

/* renamed from: t1.B */
/* loaded from: classes.dex */
public abstract class AbstractC10906B {
    /* renamed from: a */
    public static void m17737a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* renamed from: b */
    public static C10955m0 m17738b(View view, C10955m0 c10955m0, Rect rect) {
        WindowInsets m17876b = c10955m0.m17876b();
        if (m17876b != null) {
            return C10955m0.m17875c(view, view.computeSystemWindowInsets(m17876b, rect));
        }
        rect.setEmpty();
        return c10955m0;
    }

    /* renamed from: c */
    public static ColorStateList m17739c(View view) {
        return view.getBackgroundTintList();
    }

    /* renamed from: d */
    public static PorterDuff.Mode m17740d(View view) {
        return view.getBackgroundTintMode();
    }

    /* renamed from: e */
    public static C10955m0 m17741e(View view) {
        return AbstractC10929Z.m17795a(view);
    }

    /* renamed from: f */
    public static void m17742f(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    /* renamed from: g */
    public static void m17743g(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    /* renamed from: h */
    public static void m17744h(View view, float f8) {
        view.setElevation(f8);
    }

    /* renamed from: i */
    public static void m17745i(View view, InterfaceC10956n interfaceC10956n) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, interfaceC10956n);
        }
        if (interfaceC10956n == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC10905A(view, interfaceC10956n));
        }
    }

    /* renamed from: j */
    public static void m17746j(View view) {
        view.stopNestedScroll();
    }
}
