package p393t0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p359p0.AbstractC10526e;
import p359p0.InterfaceC10545u;

/* renamed from: t0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC10902a extends ViewGroup {
    /* renamed from: a */
    public final void m17736a(InterfaceC10545u interfaceC10545u, View view, long j8) {
        super.drawChild(AbstractC10526e.m17021b(interfaceC10545u), view, j8);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
    }
}
