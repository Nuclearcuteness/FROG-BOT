package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.frogmode.skeleton.R;
import java.util.WeakHashMap;
import p294i.AbstractC7721a;
import p394t1.AbstractC10914J;

/* loaded from: classes3.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: m */
    public boolean f24228m;

    /* renamed from: n */
    public boolean f24229n;

    /* renamed from: o */
    public int f24230o;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24230o = -1;
        int[] iArr = AbstractC7721a.f31577k;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        AbstractC10914J.m17773g(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        this.f24228m = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f24228m);
        }
    }

    private void setStacked(boolean z8) {
        if (this.f24229n != z8) {
            if (!z8 || this.f24228m) {
                this.f24229n = z8;
                setOrientation(z8 ? 1 : 0);
                setGravity(z8 ? 8388613 : 80);
                View findViewById = findViewById(R.id.spacer);
                if (findViewById != null) {
                    findViewById.setVisibility(z8 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i8, int i9) {
        int i10;
        boolean z8;
        int i11;
        int size = View.MeasureSpec.getSize(i8);
        int i12 = 0;
        if (this.f24228m) {
            if (size > this.f24230o && this.f24229n) {
                setStacked(false);
            }
            this.f24230o = size;
        }
        if (this.f24229n || View.MeasureSpec.getMode(i8) != 1073741824) {
            i10 = i8;
            z8 = false;
        } else {
            i10 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z8 = true;
        }
        super.onMeasure(i10, i9);
        if (this.f24228m && !this.f24229n && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z8 = true;
        }
        if (z8) {
            super.onMeasure(i8, i9);
        }
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            i11 = -1;
            if (i13 >= childCount) {
                i13 = -1;
                break;
            } else if (getChildAt(i13).getVisibility() == 0) {
                break;
            } else {
                i13++;
            }
        }
        if (i13 >= 0) {
            View childAt = getChildAt(i13);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (this.f24229n) {
                int i14 = i13 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i14 >= childCount2) {
                        break;
                    }
                    if (getChildAt(i14).getVisibility() == 0) {
                        i11 = i14;
                        break;
                    }
                    i14++;
                }
                i12 = i11 >= 0 ? getChildAt(i11).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight : measuredHeight;
            } else {
                i12 = getPaddingBottom() + measuredHeight;
            }
        }
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        if (getMinimumHeight() != i12) {
            setMinimumHeight(i12);
            if (i9 == 0) {
                super.onMeasure(i8, i9);
            }
        }
    }

    public void setAllowStacking(boolean z8) {
        if (this.f24228m != z8) {
            this.f24228m = z8;
            if (!z8 && this.f24229n) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
