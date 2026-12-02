package p394t1;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import p334m1.C10110b;

/* renamed from: t1.j0 */
/* loaded from: classes.dex */
public final class C10949j0 extends C10947i0 {

    /* renamed from: q */
    public static final C10955m0 f46581q;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f46581q = C10955m0.m17875c(null, windowInsets);
    }

    public C10949j0(C10955m0 c10955m0, WindowInsets windowInsets) {
        super(c10955m0, windowInsets);
    }

    @Override // p394t1.AbstractC10941f0, p394t1.C10951k0
    /* renamed from: f */
    public C10110b mo17840f(int i8) {
        Insets insets;
        insets = this.f46563c.getInsets(AbstractC10953l0.m17873a(i8));
        return C10110b.m16172c(insets);
    }

    @Override // p394t1.AbstractC10941f0, p394t1.C10951k0
    /* renamed from: g */
    public C10110b mo17841g(int i8) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.f46563c.getInsetsIgnoringVisibility(AbstractC10953l0.m17873a(i8));
        return C10110b.m16172c(insetsIgnoringVisibility);
    }

    @Override // p394t1.AbstractC10941f0, p394t1.C10951k0
    /* renamed from: p */
    public boolean mo17845p(int i8) {
        boolean isVisible;
        isVisible = this.f46563c.isVisible(AbstractC10953l0.m17873a(i8));
        return isVisible;
    }

    @Override // p394t1.AbstractC10941f0, p394t1.C10951k0
    /* renamed from: d */
    public final void mo17839d(View view) {
    }
}
