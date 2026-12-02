package p070I0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import p062H0.C1351G;
import p213Y6.AbstractC5779a;
import p269f1.AbstractC7080g;

/* renamed from: I0.n0 */
/* loaded from: classes.dex */
public final class C1625n0 extends ViewGroup {

    /* renamed from: m */
    public final HashMap f5685m;

    /* renamed from: n */
    public final HashMap f5686n;

    public C1625n0(Context context) {
        super(context);
        setClipChildren(false);
        this.f5685m = new HashMap();
        this.f5686n = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<AbstractC7080g, C1351G> getHolderToLayoutNode() {
        return this.f5685m;
    }

    public final HashMap<C1351G, AbstractC7080g> getLayoutNodeToHolder() {
        return this.f5686n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        for (AbstractC7080g abstractC7080g : this.f5685m.keySet()) {
            abstractC7080g.layout(abstractC7080g.getLeft(), abstractC7080g.getTop(), abstractC7080g.getRight(), abstractC7080g.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        int i10;
        if (!(View.MeasureSpec.getMode(i8) == 1073741824)) {
            AbstractC5779a.m9576T("widthMeasureSpec should be EXACTLY");
            throw null;
        }
        if (!(View.MeasureSpec.getMode(i9) == 1073741824)) {
            AbstractC5779a.m9576T("heightMeasureSpec should be EXACTLY");
            throw null;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i8), View.MeasureSpec.getSize(i9));
        for (AbstractC7080g abstractC7080g : this.f5685m.keySet()) {
            int i11 = abstractC7080g.f28459D;
            if (i11 != Integer.MIN_VALUE && (i10 = abstractC7080g.f28460E) != Integer.MIN_VALUE) {
                abstractC7080g.measure(i11, i10);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            C1351G c1351g = (C1351G) this.f5685m.get(childAt);
            if (childAt.isLayoutRequested() && c1351g != null) {
                C1351G.m2839T(c1351g, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }
}
