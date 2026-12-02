package androidx.media3.p232ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p419w3.AbstractC11730E;
import p419w3.InterfaceC11742a;
import p419w3.RunnableC11743b;

/* loaded from: classes3.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: p */
    public static final /* synthetic */ int f24943p = 0;

    /* renamed from: m */
    public final RunnableC11743b f24944m;

    /* renamed from: n */
    public float f24945n;

    /* renamed from: o */
    public int f24946o;

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24946o = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC11730E.f49632a, 0, 0);
            try {
                this.f24946o = obtainStyledAttributes.getInt(0, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f24944m = new RunnableC11743b(this);
    }

    public int getResizeMode() {
        return this.f24946o;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i8, int i9) {
        float f8;
        float f9;
        super.onMeasure(i8, i9);
        if (this.f24945n <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f10 = measuredWidth;
        float f11 = measuredHeight;
        float f12 = (this.f24945n / (f10 / f11)) - 1.0f;
        float abs = Math.abs(f12);
        RunnableC11743b runnableC11743b = this.f24944m;
        if (abs <= 0.01f) {
            if (runnableC11743b.f49688m) {
                return;
            }
            runnableC11743b.f49688m = true;
            runnableC11743b.f49689n.post(runnableC11743b);
            return;
        }
        int i10 = this.f24946o;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    f8 = this.f24945n;
                } else if (i10 == 4) {
                    if (f12 > 0.0f) {
                        f8 = this.f24945n;
                    } else {
                        f9 = this.f24945n;
                    }
                }
                measuredWidth = (int) (f11 * f8);
            } else {
                f9 = this.f24945n;
            }
            measuredHeight = (int) (f10 / f9);
        } else if (f12 > 0.0f) {
            f9 = this.f24945n;
            measuredHeight = (int) (f10 / f9);
        } else {
            f8 = this.f24945n;
            measuredWidth = (int) (f11 * f8);
        }
        if (!runnableC11743b.f49688m) {
            runnableC11743b.f49688m = true;
            runnableC11743b.f49689n.post(runnableC11743b);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f8) {
        if (this.f24945n != f8) {
            this.f24945n = f8;
            requestLayout();
        }
    }

    public void setResizeMode(int i8) {
        if (this.f24946o != i8) {
            this.f24946o = i8;
            requestLayout();
        }
    }

    public void setAspectRatioListener(InterfaceC11742a interfaceC11742a) {
    }
}
