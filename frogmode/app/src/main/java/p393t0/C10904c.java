package p393t0;

import android.content.Context;
import android.graphics.Canvas;
import com.frogmode.skeleton.R;

/* renamed from: t0.c */
/* loaded from: classes3.dex */
public final class C10904c extends AbstractC10902a {
    public C10904c(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }
}
