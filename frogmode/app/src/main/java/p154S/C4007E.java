package p154S;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import java.lang.reflect.Method;
import p359p0.C10548x;

/* renamed from: S.E */
/* loaded from: classes.dex */
public final class C4007E extends RippleDrawable {

    /* renamed from: q */
    public static Method f14713q;

    /* renamed from: r */
    public static boolean f14714r;

    /* renamed from: m */
    public final boolean f14715m;

    /* renamed from: n */
    public C10548x f14716n;

    /* renamed from: o */
    public Integer f14717o;

    /* renamed from: p */
    public boolean f14718p;

    public C4007E(boolean z8) {
        super(ColorStateList.valueOf(-16777216), null, z8 ? new ColorDrawable(-1) : null);
        this.f14715m = z8;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f14715m) {
            this.f14718p = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f14718p = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f14718p;
    }
}
