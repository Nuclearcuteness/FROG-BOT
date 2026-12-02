package p070I0;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import p195W6.AbstractC5444k;

/* renamed from: I0.k1 */
/* loaded from: classes.dex */
public final class C1617k1 extends ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        AbstractC5444k.m9026f(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
        Outline m3397b = ((C1623m1) view).f5673q.m3397b();
        AbstractC5444k.m9025e(m3397b);
        outline.set(m3397b);
    }
}
