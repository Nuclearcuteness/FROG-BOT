package p394t1;

import android.graphics.Insets;
import android.view.WindowInsets;
import p334m1.C10110b;

/* renamed from: t1.i0 */
/* loaded from: classes.dex */
public class C10947i0 extends C10945h0 {

    /* renamed from: n */
    public C10110b f46578n;

    /* renamed from: o */
    public C10110b f46579o;

    /* renamed from: p */
    public C10110b f46580p;

    public C10947i0(C10955m0 c10955m0, WindowInsets windowInsets) {
        super(c10955m0, windowInsets);
        this.f46578n = null;
        this.f46579o = null;
        this.f46580p = null;
    }

    @Override // p394t1.C10951k0
    /* renamed from: h */
    public C10110b mo17862h() {
        Insets mandatorySystemGestureInsets;
        if (this.f46579o == null) {
            mandatorySystemGestureInsets = this.f46563c.getMandatorySystemGestureInsets();
            this.f46579o = C10110b.m16172c(mandatorySystemGestureInsets);
        }
        return this.f46579o;
    }

    @Override // p394t1.C10951k0
    /* renamed from: j */
    public C10110b mo17863j() {
        Insets systemGestureInsets;
        if (this.f46578n == null) {
            systemGestureInsets = this.f46563c.getSystemGestureInsets();
            this.f46578n = C10110b.m16172c(systemGestureInsets);
        }
        return this.f46578n;
    }

    @Override // p394t1.C10951k0
    /* renamed from: l */
    public C10110b mo17864l() {
        Insets tappableElementInsets;
        if (this.f46580p == null) {
            tappableElementInsets = this.f46563c.getTappableElementInsets();
            this.f46580p = C10110b.m16172c(tappableElementInsets);
        }
        return this.f46580p;
    }

    @Override // p394t1.AbstractC10941f0, p394t1.C10951k0
    /* renamed from: m */
    public C10955m0 mo17843m(int i8, int i9, int i10, int i11) {
        WindowInsets inset;
        inset = this.f46563c.inset(i8, i9, i10, i11);
        return C10955m0.m17875c(null, inset);
    }

    @Override // p394t1.C10943g0, p394t1.C10951k0
    /* renamed from: s */
    public void mo17855s(C10110b c10110b) {
    }
}
