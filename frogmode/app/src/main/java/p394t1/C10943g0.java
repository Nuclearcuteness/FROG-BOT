package p394t1;

import android.view.WindowInsets;
import p334m1.C10110b;

/* renamed from: t1.g0 */
/* loaded from: classes.dex */
public class C10943g0 extends AbstractC10941f0 {

    /* renamed from: m */
    public C10110b f46576m;

    public C10943g0(C10955m0 c10955m0, WindowInsets windowInsets) {
        super(c10955m0, windowInsets);
        this.f46576m = null;
    }

    @Override // p394t1.C10951k0
    /* renamed from: b */
    public C10955m0 mo17851b() {
        return C10955m0.m17875c(null, this.f46563c.consumeStableInsets());
    }

    @Override // p394t1.C10951k0
    /* renamed from: c */
    public C10955m0 mo17852c() {
        return C10955m0.m17875c(null, this.f46563c.consumeSystemWindowInsets());
    }

    @Override // p394t1.C10951k0
    /* renamed from: i */
    public final C10110b mo17853i() {
        if (this.f46576m == null) {
            WindowInsets windowInsets = this.f46563c;
            this.f46576m = C10110b.m16171b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f46576m;
    }

    @Override // p394t1.C10951k0
    /* renamed from: n */
    public boolean mo17854n() {
        return this.f46563c.isConsumed();
    }

    @Override // p394t1.C10951k0
    /* renamed from: s */
    public void mo17855s(C10110b c10110b) {
        this.f46576m = c10110b;
    }
}
