package p132P3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: P3.d */
/* loaded from: classes3.dex */
public final class C3496d extends Drawable.ConstantState {

    /* renamed from: a */
    public final Drawable.ConstantState f12694a;

    public C3496d(Drawable.ConstantState constantState) {
        this.f12694a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f12694a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f12694a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C3497e c3497e = new C3497e(null);
        Drawable newDrawable = this.f12694a.newDrawable();
        c3497e.f12700m = newDrawable;
        newDrawable.setCallback(c3497e.f12697p);
        return c3497e;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C3497e c3497e = new C3497e(null);
        Drawable newDrawable = this.f12694a.newDrawable(resources);
        c3497e.f12700m = newDrawable;
        newDrawable.setCallback(c3497e.f12697p);
        return c3497e;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C3497e c3497e = new C3497e(null);
        Drawable newDrawable = this.f12694a.newDrawable(resources, theme);
        c3497e.f12700m = newDrawable;
        newDrawable.setCallback(c3497e.f12697p);
        return c3497e;
    }
}
