package p132P3;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import p384s.C10825e;

/* renamed from: P3.c */
/* loaded from: classes3.dex */
public final class C3495c extends Drawable.ConstantState {

    /* renamed from: a */
    public C3509q f12690a;

    /* renamed from: b */
    public AnimatorSet f12691b;

    /* renamed from: c */
    public ArrayList f12692c;

    /* renamed from: d */
    public C10825e f12693d;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
