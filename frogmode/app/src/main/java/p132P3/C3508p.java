package p132P3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* renamed from: P3.p */
/* loaded from: classes3.dex */
public final class C3508p extends Drawable.ConstantState {

    /* renamed from: a */
    public final Drawable.ConstantState f12754a;

    public C3508p(Drawable.ConstantState constantState) {
        this.f12754a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f12754a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f12754a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C3509q c3509q = new C3509q();
        c3509q.f12700m = (VectorDrawable) this.f12754a.newDrawable();
        return c3509q;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C3509q c3509q = new C3509q();
        c3509q.f12700m = (VectorDrawable) this.f12754a.newDrawable(resources);
        return c3509q;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C3509q c3509q = new C3509q();
        c3509q.f12700m = (VectorDrawable) this.f12754a.newDrawable(resources, theme);
        return c3509q;
    }
}
