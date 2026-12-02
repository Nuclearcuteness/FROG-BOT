package p394t1;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import p008B.RunnableC0221b0;
import p304j$.util.Objects;
import p317k2.C8991t;
import p334m1.C10110b;
import p339m6.RunnableC10201z;

/* renamed from: t1.T */
/* loaded from: classes3.dex */
public final class ViewOnApplyWindowInsetsListenerC10923T implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public final RunnableC0221b0 f46521a;

    /* renamed from: b */
    public C10955m0 f46522b;

    public ViewOnApplyWindowInsetsListenerC10923T(View view, RunnableC0221b0 runnableC0221b0) {
        C10955m0 c10955m0;
        this.f46521a = runnableC0221b0;
        C10955m0 m17770d = AbstractC10914J.m17770d(view);
        if (m17770d != null) {
            int i8 = Build.VERSION.SDK_INT;
            c10955m0 = (i8 >= 30 ? new C10937d0(m17770d) : i8 >= 29 ? new C10933b0(m17770d) : new C10931a0(m17770d)).mo17797b();
        } else {
            c10955m0 = null;
        }
        this.f46522b = c10955m0;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C10951k0 c10951k0;
        if (!view.isLaidOut()) {
            this.f46522b = C10955m0.m17875c(view, windowInsets);
            return C10924U.m17788h(view, windowInsets);
        }
        C10955m0 m17875c = C10955m0.m17875c(view, windowInsets);
        if (this.f46522b == null) {
            this.f46522b = AbstractC10914J.m17770d(view);
        }
        if (this.f46522b == null) {
            this.f46522b = m17875c;
            return C10924U.m17788h(view, windowInsets);
        }
        RunnableC0221b0 m17789i = C10924U.m17789i(view);
        if (m17789i != null && Objects.equals(m17789i.f769m, windowInsets)) {
            return C10924U.m17788h(view, windowInsets);
        }
        C10955m0 c10955m0 = this.f46522b;
        int i8 = 1;
        int i9 = 0;
        while (true) {
            c10951k0 = m17875c.f46590a;
            if (i8 > 256) {
                break;
            }
            if (!c10951k0.mo17840f(i8).equals(c10955m0.f46590a.mo17840f(i8))) {
                i9 |= i8;
            }
            i8 <<= 1;
        }
        if (i9 == 0) {
            return C10924U.m17788h(view, windowInsets);
        }
        C10955m0 c10955m02 = this.f46522b;
        C10928Y c10928y = new C10928Y(i9, (i9 & 8) != 0 ? c10951k0.mo17840f(8).f43293d > c10955m02.f46590a.mo17840f(8).f43293d ? C10924U.f46523d : C10924U.f46524e : C10924U.f46525f, 160L);
        c10928y.f46533a.mo17794c(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c10928y.f46533a.mo17792a());
        C10110b mo17840f = c10951k0.mo17840f(i9);
        C10110b mo17840f2 = c10955m02.f46590a.mo17840f(i9);
        int min = Math.min(mo17840f.f43290a, mo17840f2.f43290a);
        int i10 = mo17840f.f43291b;
        int i11 = mo17840f2.f43291b;
        int min2 = Math.min(i10, i11);
        int i12 = mo17840f.f43292c;
        int i13 = mo17840f2.f43292c;
        int min3 = Math.min(i12, i13);
        int i14 = mo17840f.f43293d;
        int i15 = mo17840f2.f43293d;
        C8991t c8991t = new C8991t(C10110b.m16171b(min, min2, min3, Math.min(i14, i15)), 7, C10110b.m16171b(Math.max(mo17840f.f43290a, mo17840f2.f43290a), Math.max(i10, i11), Math.max(i12, i13), Math.max(i14, i15)));
        C10924U.m17785e(view, windowInsets, false);
        duration.addUpdateListener(new C10922S(c10928y, m17875c, c10955m02, i9, view));
        duration.addListener(new C10919O(c10928y, view, 1));
        ViewTreeObserverOnPreDrawListenerC10960p.m17879a(view, new RunnableC10201z(view, c10928y, c8991t, duration));
        this.f46522b = m17875c;
        return C10924U.m17788h(view, windowInsets);
    }
}
