package p070I0;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.frogmode.skeleton.R;
import p195W6.AbstractC5444k;
import p359p0.AbstractC10526e;
import p359p0.InterfaceC10545u;

/* renamed from: I0.D0 */
/* loaded from: classes3.dex */
public class C1534D0 extends ViewGroup {

    /* renamed from: m */
    public boolean f5386m;

    public C1534D0(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    /* renamed from: a */
    public final void m3273a(InterfaceC10545u interfaceC10545u, C1623m1 c1623m1, long j8) {
        super.drawChild(AbstractC10526e.m17021b(interfaceC10545u), c1623m1, j8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            AbstractC5444k.m9026f(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((C1623m1) childAt).f5676t) {
                this.f5386m = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f5386m = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f5386m) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
    }
}
