package p394t1;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.frogmode.skeleton.R;
import p008B.C0194G0;
import p008B.RunnableC0221b0;
import p088K1.InterpolatorC1975a;

/* renamed from: t1.U */
/* loaded from: classes3.dex */
public final class C10924U extends AbstractC10927X {

    /* renamed from: d */
    public static final PathInterpolator f46523d = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: e */
    public static final InterpolatorC1975a f46524e = new InterpolatorC1975a(InterpolatorC1975a.f7124c);

    /* renamed from: f */
    public static final DecelerateInterpolator f46525f = new DecelerateInterpolator();

    public C10924U(Interpolator interpolator, long j8) {
        super(interpolator, j8);
    }

    /* renamed from: d */
    public static void m17784d(View view, C10928Y c10928y) {
        RunnableC0221b0 m17789i = m17789i(view);
        if (m17789i != null) {
            m17789i.m554b(c10928y);
            if (m17789i.f770n == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                m17784d(viewGroup.getChildAt(i8), c10928y);
            }
        }
    }

    /* renamed from: e */
    public static void m17785e(View view, WindowInsets windowInsets, boolean z8) {
        RunnableC0221b0 m17789i = m17789i(view);
        if (m17789i != null) {
            m17789i.f769m = windowInsets;
            if (!z8) {
                z8 = true;
                m17789i.f772p = true;
                m17789i.f773q = true;
                if (m17789i.f770n != 0) {
                    z8 = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                m17785e(viewGroup.getChildAt(i8), windowInsets, z8);
            }
        }
    }

    /* renamed from: f */
    public static void m17786f(View view, C10955m0 c10955m0) {
        RunnableC0221b0 m17789i = m17789i(view);
        if (m17789i != null) {
            C0194G0 c0194g0 = m17789i.f771o;
            C0194G0.m490a(c0194g0, c10955m0);
            if (c0194g0.f684t) {
                c10955m0 = C10955m0.f46589b;
            }
            if (m17789i.f770n == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                m17786f(viewGroup.getChildAt(i8), c10955m0);
            }
        }
    }

    /* renamed from: g */
    public static void m17787g(View view) {
        RunnableC0221b0 m17789i = m17789i(view);
        if (m17789i != null) {
            m17789i.f772p = false;
            if (m17789i.f770n == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                m17787g(viewGroup.getChildAt(i8));
            }
        }
    }

    /* renamed from: h */
    public static WindowInsets m17788h(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: i */
    public static RunnableC0221b0 m17789i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof ViewOnApplyWindowInsetsListenerC10923T) {
            return ((ViewOnApplyWindowInsetsListenerC10923T) tag).f46521a;
        }
        return null;
    }

    /* renamed from: j */
    public static void m17790j(View view, RunnableC0221b0 runnableC0221b0) {
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (runnableC0221b0 == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            return;
        }
        View.OnApplyWindowInsetsListener viewOnApplyWindowInsetsListenerC10923T = new ViewOnApplyWindowInsetsListenerC10923T(view, runnableC0221b0);
        view.setTag(R.id.tag_window_insets_animation_callback, viewOnApplyWindowInsetsListenerC10923T);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC10923T);
        }
    }
}
