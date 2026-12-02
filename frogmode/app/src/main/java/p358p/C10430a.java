package p358p;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: p.a */
/* loaded from: classes3.dex */
public final class C10430a extends Drawable {

    /* renamed from: a */
    public final ActionBarContainer f44408a;

    public C10430a(ActionBarContainer actionBarContainer) {
        this.f44408a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f44408a;
        if (actionBarContainer.f24162s) {
            Drawable drawable = actionBarContainer.f24161r;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f24159p;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f24160q;
        if (drawable3 == null || !actionBarContainer.f24163t) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f44408a;
        if (actionBarContainer.f24162s) {
            if (actionBarContainer.f24161r != null) {
                actionBarContainer.f24159p.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f24159p;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i8) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
