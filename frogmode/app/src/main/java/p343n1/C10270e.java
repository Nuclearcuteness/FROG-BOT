package p343n1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* renamed from: n1.e */
/* loaded from: classes3.dex */
public final class C10270e extends Drawable.ConstantState {

    /* renamed from: a */
    public int f43748a;

    /* renamed from: b */
    public Drawable.ConstantState f43749b;

    /* renamed from: c */
    public ColorStateList f43750c;

    /* renamed from: d */
    public PorterDuff.Mode f43751d;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        int i8 = this.f43748a;
        Drawable.ConstantState constantState = this.f43749b;
        return i8 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C10269d c10269d = new C10269d();
        c10269d.f43745p = this;
        Drawable.ConstantState constantState = this.f43749b;
        if (constantState != null) {
            c10269d.m16381d(constantState.newDrawable(resources));
        }
        C10269d.m16378a();
        return c10269d;
    }
}
