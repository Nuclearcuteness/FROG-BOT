package p394t1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import p304j$.util.Objects;
import p334m1.C10110b;

/* renamed from: t1.m0 */
/* loaded from: classes.dex */
public final class C10955m0 {

    /* renamed from: b */
    public static final C10955m0 f46589b;

    /* renamed from: a */
    public final C10951k0 f46590a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f46589b = C10949j0.f46581q;
        } else {
            f46589b = C10951k0.f46587b;
        }
    }

    public C10955m0(WindowInsets windowInsets) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 30) {
            this.f46590a = new C10949j0(this, windowInsets);
            return;
        }
        if (i8 >= 29) {
            this.f46590a = new C10947i0(this, windowInsets);
        } else if (i8 >= 28) {
            this.f46590a = new C10945h0(this, windowInsets);
        } else {
            this.f46590a = new C10943g0(this, windowInsets);
        }
    }

    /* renamed from: a */
    public static C10110b m17874a(C10110b c10110b, int i8, int i9, int i10, int i11) {
        int max = Math.max(0, c10110b.f43290a - i8);
        int max2 = Math.max(0, c10110b.f43291b - i9);
        int max3 = Math.max(0, c10110b.f43292c - i10);
        int max4 = Math.max(0, c10110b.f43293d - i11);
        return (max == i8 && max2 == i9 && max3 == i10 && max4 == i11) ? c10110b : C10110b.m16171b(max, max2, max3, max4);
    }

    /* renamed from: c */
    public static C10955m0 m17875c(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        C10955m0 c10955m0 = new C10955m0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            C10955m0 m17770d = AbstractC10914J.m17770d(view);
            C10951k0 c10951k0 = c10955m0.f46590a;
            c10951k0.mo17847r(m17770d);
            c10951k0.mo17839d(view.getRootView());
        }
        return c10955m0;
    }

    /* renamed from: b */
    public final WindowInsets m17876b() {
        C10951k0 c10951k0 = this.f46590a;
        if (c10951k0 instanceof AbstractC10941f0) {
            return ((AbstractC10941f0) c10951k0).f46563c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10955m0)) {
            return false;
        }
        return Objects.equals(this.f46590a, ((C10955m0) obj).f46590a);
    }

    public final int hashCode() {
        C10951k0 c10951k0 = this.f46590a;
        if (c10951k0 == null) {
            return 0;
        }
        return c10951k0.hashCode();
    }

    public C10955m0() {
        this.f46590a = new C10951k0(this);
    }
}
