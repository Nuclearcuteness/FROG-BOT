package p358p;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import p294i.AbstractC7721a;
import p335m2.C10127h;
import p394t1.AbstractC10914J;

/* renamed from: p.w0 */
/* loaded from: classes3.dex */
public abstract class AbstractC10486w0 extends ViewGroup {

    /* renamed from: A */
    public int f44580A;

    /* renamed from: m */
    public boolean f44581m;

    /* renamed from: n */
    public int f44582n;

    /* renamed from: o */
    public int f44583o;

    /* renamed from: p */
    public int f44584p;

    /* renamed from: q */
    public int f44585q;

    /* renamed from: r */
    public int f44586r;

    /* renamed from: s */
    public float f44587s;

    /* renamed from: t */
    public boolean f44588t;

    /* renamed from: u */
    public int[] f44589u;

    /* renamed from: v */
    public int[] f44590v;

    /* renamed from: w */
    public Drawable f44591w;

    /* renamed from: x */
    public int f44592x;

    /* renamed from: y */
    public int f44593y;

    /* renamed from: z */
    public int f44594z;

    public AbstractC10486w0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f44581m = true;
        this.f44582n = -1;
        this.f44583o = 0;
        this.f44585q = 8388659;
        int[] iArr = AbstractC7721a.f31580n;
        C10127h m16219C = C10127h.m16219C(context, attributeSet, iArr, 0);
        AbstractC10914J.m17773g(this, context, iArr, attributeSet, (TypedArray) m16219C.f43375o, 0);
        TypedArray typedArray = (TypedArray) m16219C.f43375o;
        int i8 = typedArray.getInt(1, -1);
        if (i8 >= 0) {
            setOrientation(i8);
        }
        int i9 = typedArray.getInt(0, -1);
        if (i9 >= 0) {
            setGravity(i9);
        }
        boolean z8 = typedArray.getBoolean(2, true);
        if (!z8) {
            setBaselineAligned(z8);
        }
        this.f44587s = typedArray.getFloat(4, -1.0f);
        this.f44582n = typedArray.getInt(3, -1);
        this.f44588t = typedArray.getBoolean(7, false);
        setDividerDrawable(m16219C.m16244w(5));
        this.f44594z = typedArray.getInt(8, 0);
        this.f44580A = typedArray.getDimensionPixelSize(6, 0);
        m16219C.m16223D();
    }

    /* renamed from: c */
    public final void m16799c(Canvas canvas, int i8) {
        this.f44591w.setBounds(getPaddingLeft() + this.f44580A, i8, (getWidth() - getPaddingRight()) - this.f44580A, this.f44593y + i8);
        this.f44591w.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10484v0;
    }

    /* renamed from: d */
    public final void m16800d(Canvas canvas, int i8) {
        this.f44591w.setBounds(i8, getPaddingTop() + this.f44580A, this.f44592x + i8, (getHeight() - getPaddingBottom()) - this.f44580A);
        this.f44591w.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C10484v0 generateDefaultLayoutParams() {
        int i8 = this.f44584p;
        if (i8 == 0) {
            return new C10484v0(-2, -2);
        }
        if (i8 == 1) {
            return new C10484v0(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C10484v0 generateLayoutParams(AttributeSet attributeSet) {
        return new C10484v0(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C10484v0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10484v0 ? new C10484v0((C10484v0) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C10484v0((ViewGroup.MarginLayoutParams) layoutParams) : new C10484v0(layoutParams);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i8;
        if (this.f44582n < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i9 = this.f44582n;
        if (childCount <= i9) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i9);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f44582n == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i10 = this.f44583o;
        if (this.f44584p == 1 && (i8 = this.f44585q & 112) != 48) {
            if (i8 == 16) {
                i10 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f44586r) / 2;
            } else if (i8 == 80) {
                i10 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f44586r;
            }
        }
        return i10 + ((LinearLayout.LayoutParams) ((C10484v0) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f44582n;
    }

    public Drawable getDividerDrawable() {
        return this.f44591w;
    }

    public int getDividerPadding() {
        return this.f44580A;
    }

    public int getDividerWidth() {
        return this.f44592x;
    }

    public int getGravity() {
        return this.f44585q;
    }

    public int getOrientation() {
        return this.f44584p;
    }

    public int getShowDividers() {
        return this.f44594z;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f44587s;
    }

    /* renamed from: h */
    public final boolean m16801h(int i8) {
        if (i8 == 0) {
            return (this.f44594z & 1) != 0;
        }
        if (i8 == getChildCount()) {
            return (this.f44594z & 4) != 0;
        }
        if ((this.f44594z & 2) != 0) {
            for (int i9 = i8 - 1; i9 >= 0; i9--) {
                if (getChildAt(i9).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i8;
        if (this.f44591w == null) {
            return;
        }
        int i9 = 0;
        if (this.f44584p == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i9 < virtualChildCount) {
                View childAt = getChildAt(i9);
                if (childAt != null && childAt.getVisibility() != 8 && m16801h(i9)) {
                    m16799c(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((C10484v0) childAt.getLayoutParams())).topMargin) - this.f44593y);
                }
                i9++;
            }
            if (m16801h(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                m16799c(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f44593y : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((C10484v0) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean z8 = AbstractC10462k1.f44505a;
        boolean z9 = getLayoutDirection() == 1;
        while (i9 < virtualChildCount2) {
            View childAt3 = getChildAt(i9);
            if (childAt3 != null && childAt3.getVisibility() != 8 && m16801h(i9)) {
                C10484v0 c10484v0 = (C10484v0) childAt3.getLayoutParams();
                m16800d(canvas, z9 ? childAt3.getRight() + ((LinearLayout.LayoutParams) c10484v0).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) c10484v0).leftMargin) - this.f44592x);
            }
            i9++;
        }
        if (m16801h(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                C10484v0 c10484v02 = (C10484v0) childAt4.getLayoutParams();
                if (z9) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) c10484v02).leftMargin;
                    i8 = this.f44592x;
                    right = left - i8;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) c10484v02).rightMargin;
                }
            } else if (z9) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i8 = this.f44592x;
                right = left - i8;
            }
            m16800d(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24 = 8;
        if (this.f44584p == 1) {
            int paddingLeft = getPaddingLeft();
            int i25 = i10 - i8;
            int paddingRight = i25 - getPaddingRight();
            int paddingRight2 = (i25 - paddingLeft) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i26 = this.f44585q;
            int i27 = i26 & 112;
            int i28 = 8388615 & i26;
            int paddingTop = i27 != 16 ? i27 != 80 ? getPaddingTop() : ((getPaddingTop() + i11) - i9) - this.f44586r : getPaddingTop() + (((i11 - i9) - this.f44586r) / 2);
            int i29 = 0;
            while (i29 < virtualChildCount) {
                View childAt = getChildAt(i29);
                if (childAt != null && childAt.getVisibility() != i24) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    C10484v0 c10484v0 = (C10484v0) childAt.getLayoutParams();
                    int i30 = ((LinearLayout.LayoutParams) c10484v0).gravity;
                    if (i30 < 0) {
                        i30 = i28;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i30, getLayoutDirection()) & 7;
                    if (absoluteGravity == 1) {
                        i21 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) c10484v0).leftMargin;
                        i22 = ((LinearLayout.LayoutParams) c10484v0).rightMargin;
                    } else if (absoluteGravity != 5) {
                        i23 = ((LinearLayout.LayoutParams) c10484v0).leftMargin + paddingLeft;
                        if (m16801h(i29)) {
                            paddingTop += this.f44593y;
                        }
                        int i31 = paddingTop + ((LinearLayout.LayoutParams) c10484v0).topMargin;
                        childAt.layout(i23, i31, measuredWidth + i23, i31 + measuredHeight);
                        paddingTop = measuredHeight + ((LinearLayout.LayoutParams) c10484v0).bottomMargin + i31;
                    } else {
                        i21 = paddingRight - measuredWidth;
                        i22 = ((LinearLayout.LayoutParams) c10484v0).rightMargin;
                    }
                    i23 = i21 - i22;
                    if (m16801h(i29)) {
                    }
                    int i312 = paddingTop + ((LinearLayout.LayoutParams) c10484v0).topMargin;
                    childAt.layout(i23, i312, measuredWidth + i23, i312 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) c10484v0).bottomMargin + i312;
                }
                i29++;
                i24 = 8;
            }
            return;
        }
        boolean z9 = AbstractC10462k1.f44505a;
        boolean z10 = getLayoutDirection() == 1;
        int paddingTop2 = getPaddingTop();
        int i32 = i11 - i9;
        int paddingBottom = i32 - getPaddingBottom();
        int paddingBottom2 = (i32 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i33 = this.f44585q;
        int i34 = 8388615 & i33;
        int i35 = i33 & 112;
        boolean z11 = this.f44581m;
        int[] iArr = this.f44589u;
        int[] iArr2 = this.f44590v;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i34, getLayoutDirection());
        int paddingLeft2 = absoluteGravity2 != 1 ? absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i10) - i8) - this.f44586r : getPaddingLeft() + (((i10 - i8) - this.f44586r) / 2);
        if (z10) {
            i12 = virtualChildCount2 - 1;
            i13 = -1;
        } else {
            i12 = 0;
            i13 = 1;
        }
        int i36 = 0;
        while (i36 < virtualChildCount2) {
            int i37 = (i13 * i36) + i12;
            View childAt2 = getChildAt(i37);
            if (childAt2 == null) {
                i14 = i12;
            } else {
                i14 = i12;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    C10484v0 c10484v02 = (C10484v0) childAt2.getLayoutParams();
                    int i38 = paddingLeft2;
                    if (z11) {
                        i15 = paddingTop2;
                        if (((LinearLayout.LayoutParams) c10484v02).height != -1) {
                            i16 = childAt2.getBaseline();
                            i17 = ((LinearLayout.LayoutParams) c10484v02).gravity;
                            if (i17 < 0) {
                                i17 = i35;
                            }
                            i18 = i17 & 112;
                            if (i18 == 16) {
                                if (i18 == 48) {
                                    i19 = i15 + ((LinearLayout.LayoutParams) c10484v02).topMargin;
                                    if (i16 != -1) {
                                        i19 = (iArr[1] - i16) + i19;
                                    }
                                } else if (i18 != 80) {
                                    i19 = i15;
                                } else {
                                    i19 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) c10484v02).bottomMargin;
                                    if (i16 != -1) {
                                        i20 = iArr2[2] - (childAt2.getMeasuredHeight() - i16);
                                    }
                                }
                                int i39 = (m16801h(i37) ? i38 + this.f44592x : i38) + ((LinearLayout.LayoutParams) c10484v02).leftMargin;
                                childAt2.layout(i39, i19, i39 + measuredWidth2, i19 + measuredHeight2);
                                paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) c10484v02).rightMargin + i39;
                                i36++;
                                i12 = i14;
                                paddingTop2 = i15;
                            } else {
                                i19 = ((paddingBottom2 - measuredHeight2) / 2) + i15 + ((LinearLayout.LayoutParams) c10484v02).topMargin;
                                i20 = ((LinearLayout.LayoutParams) c10484v02).bottomMargin;
                            }
                            i19 -= i20;
                            int i392 = (m16801h(i37) ? i38 + this.f44592x : i38) + ((LinearLayout.LayoutParams) c10484v02).leftMargin;
                            childAt2.layout(i392, i19, i392 + measuredWidth2, i19 + measuredHeight2);
                            paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) c10484v02).rightMargin + i392;
                            i36++;
                            i12 = i14;
                            paddingTop2 = i15;
                        }
                    } else {
                        i15 = paddingTop2;
                    }
                    i16 = -1;
                    i17 = ((LinearLayout.LayoutParams) c10484v02).gravity;
                    if (i17 < 0) {
                    }
                    i18 = i17 & 112;
                    if (i18 == 16) {
                    }
                    i19 -= i20;
                    int i3922 = (m16801h(i37) ? i38 + this.f44592x : i38) + ((LinearLayout.LayoutParams) c10484v02).leftMargin;
                    childAt2.layout(i3922, i19, i3922 + measuredWidth2, i19 + measuredHeight2);
                    paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) c10484v02).rightMargin + i3922;
                    i36++;
                    i12 = i14;
                    paddingTop2 = i15;
                }
            }
            i15 = paddingTop2;
            i36++;
            i12 = i14;
            paddingTop2 = i15;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0145  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z8;
        int baseline;
        int i15;
        int i16;
        int[] iArr;
        int i17;
        int i18;
        boolean z9;
        boolean z10;
        C10484v0 c10484v0;
        int i19;
        int[] iArr2;
        int i20;
        View view;
        int i21;
        boolean z11;
        boolean z12;
        int max;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        boolean z13;
        int i30;
        int i31;
        int i32;
        View view2;
        boolean z14;
        boolean z15;
        AbstractC10486w0 abstractC10486w0 = this;
        int i33 = -2;
        int i34 = 1073741824;
        int i35 = 8;
        int i36 = 0;
        if (abstractC10486w0.f44584p == 1) {
            abstractC10486w0.f44586r = 0;
            int virtualChildCount = abstractC10486w0.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i8);
            int mode2 = View.MeasureSpec.getMode(i9);
            int i37 = abstractC10486w0.f44582n;
            boolean z16 = abstractC10486w0.f44588t;
            int i38 = 0;
            int i39 = 0;
            int i40 = 0;
            int i41 = 0;
            float f8 = 0.0f;
            boolean z17 = false;
            int i42 = 0;
            boolean z18 = false;
            boolean z19 = true;
            while (i38 < virtualChildCount) {
                int i43 = mode;
                View childAt = abstractC10486w0.getChildAt(i38);
                if (childAt == null) {
                    abstractC10486w0.f44586r = abstractC10486w0.f44586r;
                } else if (childAt.getVisibility() != i35) {
                    if (abstractC10486w0.m16801h(i38)) {
                        abstractC10486w0.f44586r += abstractC10486w0.f44593y;
                    }
                    C10484v0 c10484v02 = (C10484v0) childAt.getLayoutParams();
                    float f9 = ((LinearLayout.LayoutParams) c10484v02).weight;
                    f8 += f9;
                    if (mode2 == i34 && ((LinearLayout.LayoutParams) c10484v02).height == 0 && f9 > 0.0f) {
                        int i44 = abstractC10486w0.f44586r;
                        abstractC10486w0.f44586r = Math.max(i44, ((LinearLayout.LayoutParams) c10484v02).topMargin + i44 + ((LinearLayout.LayoutParams) c10484v02).bottomMargin);
                        view2 = childAt;
                        i29 = mode2;
                        i30 = i37;
                        z13 = z16;
                        i31 = i38;
                        i32 = i43;
                        z17 = true;
                    } else {
                        if (((LinearLayout.LayoutParams) c10484v02).height != 0 || f9 <= 0.0f) {
                            i26 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) c10484v02).height = i33;
                            i26 = 0;
                        }
                        if (f8 == 0.0f) {
                            i27 = i38;
                            i28 = abstractC10486w0.f44586r;
                        } else {
                            i27 = i38;
                            i28 = 0;
                        }
                        i29 = mode2;
                        z13 = z16;
                        i30 = i37;
                        i31 = i27;
                        i32 = i43;
                        abstractC10486w0.measureChildWithMargins(childAt, i8, 0, i9, i28);
                        if (i26 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c10484v02).height = i26;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i45 = abstractC10486w0.f44586r;
                        view2 = childAt;
                        abstractC10486w0.f44586r = Math.max(i45, i45 + measuredHeight + ((LinearLayout.LayoutParams) c10484v02).topMargin + ((LinearLayout.LayoutParams) c10484v02).bottomMargin);
                        if (z13) {
                            i41 = Math.max(measuredHeight, i41);
                        }
                    }
                    if (i30 >= 0 && i30 == i31 + 1) {
                        abstractC10486w0.f44583o = abstractC10486w0.f44586r;
                    }
                    if (i31 < i30 && ((LinearLayout.LayoutParams) c10484v02).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (i32 == 1073741824 || ((LinearLayout.LayoutParams) c10484v02).width != -1) {
                        z14 = false;
                    } else {
                        z14 = true;
                        z18 = true;
                    }
                    int i46 = ((LinearLayout.LayoutParams) c10484v02).leftMargin + ((LinearLayout.LayoutParams) c10484v02).rightMargin;
                    int measuredWidth = view2.getMeasuredWidth() + i46;
                    int max2 = Math.max(i36, measuredWidth);
                    int measuredState = view2.getMeasuredState();
                    boolean z20 = z14;
                    int combineMeasuredStates = View.combineMeasuredStates(i42, measuredState);
                    if (z19) {
                        i42 = combineMeasuredStates;
                        if (((LinearLayout.LayoutParams) c10484v02).width == -1) {
                            z15 = true;
                            if (((LinearLayout.LayoutParams) c10484v02).weight <= 0.0f) {
                                if (!z20) {
                                    i46 = measuredWidth;
                                }
                                i40 = Math.max(i40, i46);
                            } else {
                                if (!z20) {
                                    i46 = measuredWidth;
                                }
                                i39 = Math.max(i39, i46);
                            }
                            z19 = z15;
                            i36 = max2;
                            i38 = i31 + 1;
                            i37 = i30;
                            mode = i32;
                            z16 = z13;
                            mode2 = i29;
                            i33 = -2;
                            i34 = 1073741824;
                            i35 = 8;
                        }
                    } else {
                        i42 = combineMeasuredStates;
                    }
                    z15 = false;
                    if (((LinearLayout.LayoutParams) c10484v02).weight <= 0.0f) {
                    }
                    z19 = z15;
                    i36 = max2;
                    i38 = i31 + 1;
                    i37 = i30;
                    mode = i32;
                    z16 = z13;
                    mode2 = i29;
                    i33 = -2;
                    i34 = 1073741824;
                    i35 = 8;
                }
                i29 = mode2;
                i30 = i37;
                z13 = z16;
                i31 = i38;
                i32 = i43;
                i38 = i31 + 1;
                i37 = i30;
                mode = i32;
                z16 = z13;
                mode2 = i29;
                i33 = -2;
                i34 = 1073741824;
                i35 = 8;
            }
            int i47 = mode;
            int i48 = mode2;
            boolean z21 = z16;
            int i49 = i42;
            int i50 = i9;
            if (abstractC10486w0.f44586r > 0 && abstractC10486w0.m16801h(virtualChildCount)) {
                abstractC10486w0.f44586r += abstractC10486w0.f44593y;
            }
            if (z21 && (i48 == Integer.MIN_VALUE || i48 == 0)) {
                abstractC10486w0.f44586r = 0;
                for (int i51 = 0; i51 < virtualChildCount; i51++) {
                    View childAt2 = abstractC10486w0.getChildAt(i51);
                    if (childAt2 == null) {
                        abstractC10486w0.f44586r = abstractC10486w0.f44586r;
                    } else if (childAt2.getVisibility() != 8) {
                        C10484v0 c10484v03 = (C10484v0) childAt2.getLayoutParams();
                        int i52 = abstractC10486w0.f44586r;
                        abstractC10486w0.f44586r = Math.max(i52, i52 + i41 + ((LinearLayout.LayoutParams) c10484v03).topMargin + ((LinearLayout.LayoutParams) c10484v03).bottomMargin);
                    }
                }
            }
            int paddingBottom = abstractC10486w0.getPaddingBottom() + abstractC10486w0.getPaddingTop() + abstractC10486w0.f44586r;
            abstractC10486w0.f44586r = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, abstractC10486w0.getSuggestedMinimumHeight()), i50, 0);
            int i53 = (resolveSizeAndState & 16777215) - abstractC10486w0.f44586r;
            if (z17 || (i53 != 0 && f8 > 0.0f)) {
                float f10 = abstractC10486w0.f44587s;
                if (f10 > 0.0f) {
                    f8 = f10;
                }
                abstractC10486w0.f44586r = 0;
                int i54 = i49;
                int i55 = 0;
                while (i55 < virtualChildCount) {
                    View childAt3 = abstractC10486w0.getChildAt(i55);
                    if (childAt3.getVisibility() == 8) {
                        i23 = i55;
                    } else {
                        C10484v0 c10484v04 = (C10484v0) childAt3.getLayoutParams();
                        float f11 = ((LinearLayout.LayoutParams) c10484v04).weight;
                        if (f11 > 0.0f) {
                            int i56 = (int) ((i53 * f11) / f8);
                            f8 -= f11;
                            i53 -= i56;
                            i23 = i55;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, abstractC10486w0.getPaddingRight() + abstractC10486w0.getPaddingLeft() + ((LinearLayout.LayoutParams) c10484v04).leftMargin + ((LinearLayout.LayoutParams) c10484v04).rightMargin, ((LinearLayout.LayoutParams) c10484v04).width);
                            if (((LinearLayout.LayoutParams) c10484v04).height == 0) {
                                i25 = 1073741824;
                                if (i48 == 1073741824) {
                                    if (i56 <= 0) {
                                        i56 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i56, 1073741824));
                                    i54 = View.combineMeasuredStates(i54, childAt3.getMeasuredState() & (-256));
                                }
                            } else {
                                i25 = 1073741824;
                            }
                            int measuredHeight2 = childAt3.getMeasuredHeight() + i56;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i25));
                            i54 = View.combineMeasuredStates(i54, childAt3.getMeasuredState() & (-256));
                        } else {
                            i23 = i55;
                        }
                        int i57 = ((LinearLayout.LayoutParams) c10484v04).leftMargin + ((LinearLayout.LayoutParams) c10484v04).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i57;
                        i36 = Math.max(i36, measuredWidth2);
                        if (i47 != 1073741824) {
                            i24 = -1;
                            if (((LinearLayout.LayoutParams) c10484v04).width == -1) {
                                measuredWidth2 = i57;
                            }
                        } else {
                            i24 = -1;
                        }
                        i39 = Math.max(i39, measuredWidth2);
                        boolean z22 = z19 && ((LinearLayout.LayoutParams) c10484v04).width == i24;
                        int i58 = abstractC10486w0.f44586r;
                        abstractC10486w0.f44586r = Math.max(i58, childAt3.getMeasuredHeight() + i58 + ((LinearLayout.LayoutParams) c10484v04).topMargin + ((LinearLayout.LayoutParams) c10484v04).bottomMargin);
                        z19 = z22;
                    }
                    i55 = i23 + 1;
                }
                abstractC10486w0.f44586r = abstractC10486w0.getPaddingBottom() + abstractC10486w0.getPaddingTop() + abstractC10486w0.f44586r;
                i49 = i54;
            } else {
                i39 = Math.max(i39, i40);
                if (z21 && i48 != 1073741824) {
                    for (int i59 = 0; i59 < virtualChildCount; i59++) {
                        View childAt4 = abstractC10486w0.getChildAt(i59);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C10484v0) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i41, 1073741824));
                        }
                    }
                }
            }
            if (z19 || i47 == 1073741824) {
                i39 = i36;
            }
            abstractC10486w0.setMeasuredDimension(View.resolveSizeAndState(Math.max(abstractC10486w0.getPaddingRight() + abstractC10486w0.getPaddingLeft() + i39, abstractC10486w0.getSuggestedMinimumWidth()), i8, i49), resolveSizeAndState);
            if (z18) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(abstractC10486w0.getMeasuredWidth(), 1073741824);
                int i60 = 0;
                while (i60 < virtualChildCount) {
                    View childAt5 = abstractC10486w0.getChildAt(i60);
                    if (childAt5.getVisibility() != 8) {
                        C10484v0 c10484v05 = (C10484v0) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) c10484v05).width == -1) {
                            int i61 = ((LinearLayout.LayoutParams) c10484v05).height;
                            ((LinearLayout.LayoutParams) c10484v05).height = childAt5.getMeasuredHeight();
                            abstractC10486w0.measureChildWithMargins(childAt5, makeMeasureSpec, 0, i50, 0);
                            ((LinearLayout.LayoutParams) c10484v05).height = i61;
                        }
                    }
                    i60++;
                    i50 = i9;
                }
                return;
            }
            return;
        }
        int i62 = i8;
        abstractC10486w0.f44586r = 0;
        int virtualChildCount2 = abstractC10486w0.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i62);
        int mode4 = View.MeasureSpec.getMode(i9);
        if (abstractC10486w0.f44589u == null || abstractC10486w0.f44590v == null) {
            abstractC10486w0.f44589u = new int[4];
            abstractC10486w0.f44590v = new int[4];
        }
        int[] iArr3 = abstractC10486w0.f44589u;
        int[] iArr4 = abstractC10486w0.f44590v;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z23 = abstractC10486w0.f44581m;
        boolean z24 = abstractC10486w0.f44588t;
        boolean z25 = mode3 == 1073741824;
        int i63 = 0;
        int i64 = 0;
        int i65 = 0;
        int i66 = 0;
        int i67 = 0;
        int i68 = 0;
        boolean z26 = false;
        boolean z27 = false;
        float f12 = 0.0f;
        boolean z28 = true;
        while (i63 < virtualChildCount2) {
            View childAt6 = abstractC10486w0.getChildAt(i63);
            if (childAt6 == null) {
                abstractC10486w0.f44586r = abstractC10486w0.f44586r;
                i18 = i63;
                i22 = i65;
                iArr2 = iArr3;
                iArr = iArr4;
                z9 = z23;
                z10 = z24;
            } else {
                int i69 = i64;
                if (childAt6.getVisibility() == 8) {
                    i62 = i8;
                    i18 = i63;
                    i22 = i65;
                    iArr = iArr4;
                    z9 = z23;
                    z10 = z24;
                    i64 = i69;
                    iArr2 = iArr3;
                } else {
                    if (abstractC10486w0.m16801h(i63)) {
                        abstractC10486w0.f44586r += abstractC10486w0.f44592x;
                    }
                    C10484v0 c10484v06 = (C10484v0) childAt6.getLayoutParams();
                    float f13 = ((LinearLayout.LayoutParams) c10484v06).weight;
                    f12 += f13;
                    int i70 = i63;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) c10484v06).width == 0 && f13 > 0.0f) {
                        if (z25) {
                            abstractC10486w0.f44586r = ((LinearLayout.LayoutParams) c10484v06).leftMargin + ((LinearLayout.LayoutParams) c10484v06).rightMargin + abstractC10486w0.f44586r;
                        } else {
                            int i71 = abstractC10486w0.f44586r;
                            abstractC10486w0.f44586r = Math.max(i71, ((LinearLayout.LayoutParams) c10484v06).leftMargin + i71 + ((LinearLayout.LayoutParams) c10484v06).rightMargin);
                        }
                        if (z23) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            view = childAt6;
                            z9 = z23;
                            z10 = z24;
                            i19 = i69;
                            i18 = i70;
                            c10484v0 = c10484v06;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i62 = i8;
                            i20 = i65;
                            i17 = i66;
                        } else {
                            view = childAt6;
                            z9 = z23;
                            z10 = z24;
                            i19 = i69;
                            i18 = i70;
                            i21 = 1073741824;
                            z27 = true;
                            c10484v0 = c10484v06;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i62 = i8;
                            i20 = i65;
                            i17 = i66;
                            if (mode4 == i21 && ((LinearLayout.LayoutParams) c10484v0).height == -1) {
                                z11 = true;
                                z26 = true;
                            } else {
                                z11 = false;
                            }
                            int i72 = ((LinearLayout.LayoutParams) c10484v0).topMargin + ((LinearLayout.LayoutParams) c10484v0).bottomMargin;
                            int measuredHeight3 = view.getMeasuredHeight() + i72;
                            i68 = View.combineMeasuredStates(i68, view.getMeasuredState());
                            if (z9) {
                                z12 = z11;
                            } else {
                                int baseline2 = view.getBaseline();
                                z12 = z11;
                                if (baseline2 != -1) {
                                    int i73 = ((LinearLayout.LayoutParams) c10484v0).gravity;
                                    if (i73 < 0) {
                                        i73 = abstractC10486w0.f44585q;
                                    }
                                    int i74 = (((i73 & 112) >> 4) & (-2)) >> 1;
                                    iArr2[i74] = Math.max(iArr2[i74], baseline2);
                                    iArr[i74] = Math.max(iArr[i74], measuredHeight3 - baseline2);
                                }
                            }
                            int max3 = Math.max(i19, measuredHeight3);
                            boolean z29 = !z28 && ((LinearLayout.LayoutParams) c10484v0).height == -1;
                            if (((LinearLayout.LayoutParams) c10484v0).weight <= 0.0f) {
                                if (!z12) {
                                    i72 = measuredHeight3;
                                }
                                i66 = Math.max(i17, i72);
                                max = i20;
                            } else {
                                if (!z12) {
                                    i72 = measuredHeight3;
                                }
                                max = Math.max(i20, i72);
                                i66 = i17;
                            }
                            int i75 = max;
                            i64 = max3;
                            i22 = i75;
                            z28 = z29;
                        }
                    } else {
                        if (((LinearLayout.LayoutParams) c10484v06).width != 0 || f13 <= 0.0f) {
                            i16 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) c10484v06).width = -2;
                            i16 = 0;
                        }
                        iArr = iArr4;
                        i17 = i66;
                        i18 = i70;
                        z9 = z23;
                        z10 = z24;
                        int i76 = i16;
                        c10484v0 = c10484v06;
                        i19 = i69;
                        i62 = i8;
                        iArr2 = iArr3;
                        i20 = i65;
                        abstractC10486w0.measureChildWithMargins(childAt6, i62, f12 == 0.0f ? abstractC10486w0.f44586r : 0, i9, 0);
                        if (i76 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c10484v0).width = i76;
                        }
                        int measuredWidth3 = childAt6.getMeasuredWidth();
                        if (z25) {
                            view = childAt6;
                            abstractC10486w0.f44586r = ((LinearLayout.LayoutParams) c10484v0).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) c10484v0).rightMargin + abstractC10486w0.f44586r;
                        } else {
                            view = childAt6;
                            int i77 = abstractC10486w0.f44586r;
                            abstractC10486w0.f44586r = Math.max(i77, i77 + measuredWidth3 + ((LinearLayout.LayoutParams) c10484v0).leftMargin + ((LinearLayout.LayoutParams) c10484v0).rightMargin);
                        }
                        if (z10) {
                            i67 = Math.max(measuredWidth3, i67);
                        }
                    }
                    i21 = 1073741824;
                    if (mode4 == i21) {
                    }
                    z11 = false;
                    int i722 = ((LinearLayout.LayoutParams) c10484v0).topMargin + ((LinearLayout.LayoutParams) c10484v0).bottomMargin;
                    int measuredHeight32 = view.getMeasuredHeight() + i722;
                    i68 = View.combineMeasuredStates(i68, view.getMeasuredState());
                    if (z9) {
                    }
                    int max32 = Math.max(i19, measuredHeight32);
                    if (z28) {
                    }
                    if (((LinearLayout.LayoutParams) c10484v0).weight <= 0.0f) {
                    }
                    int i752 = max;
                    i64 = max32;
                    i22 = i752;
                    z28 = z29;
                }
            }
            i65 = i22;
            i63 = i18 + 1;
            iArr3 = iArr2;
            iArr4 = iArr;
            z23 = z9;
            z24 = z10;
        }
        int i78 = i64;
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        boolean z30 = z23;
        boolean z31 = z24;
        int i79 = i65;
        int i80 = i66;
        if (abstractC10486w0.f44586r > 0 && abstractC10486w0.m16801h(virtualChildCount2)) {
            abstractC10486w0.f44586r += abstractC10486w0.f44592x;
        }
        int i81 = iArr5[1];
        int max4 = (i81 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? i78 : Math.max(i78, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i81, iArr5[2]))));
        if (z31 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            abstractC10486w0.f44586r = 0;
            for (int i82 = 0; i82 < virtualChildCount2; i82++) {
                View childAt7 = abstractC10486w0.getChildAt(i82);
                if (childAt7 == null) {
                    abstractC10486w0.f44586r = abstractC10486w0.f44586r;
                } else if (childAt7.getVisibility() != 8) {
                    C10484v0 c10484v07 = (C10484v0) childAt7.getLayoutParams();
                    if (z25) {
                        abstractC10486w0.f44586r = ((LinearLayout.LayoutParams) c10484v07).leftMargin + i67 + ((LinearLayout.LayoutParams) c10484v07).rightMargin + abstractC10486w0.f44586r;
                    } else {
                        int i83 = abstractC10486w0.f44586r;
                        abstractC10486w0.f44586r = Math.max(i83, i83 + i67 + ((LinearLayout.LayoutParams) c10484v07).leftMargin + ((LinearLayout.LayoutParams) c10484v07).rightMargin);
                    }
                }
            }
        }
        int paddingRight = abstractC10486w0.getPaddingRight() + abstractC10486w0.getPaddingLeft() + abstractC10486w0.f44586r;
        abstractC10486w0.f44586r = paddingRight;
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, abstractC10486w0.getSuggestedMinimumWidth()), i62, 0);
        int i84 = (resolveSizeAndState2 & 16777215) - abstractC10486w0.f44586r;
        if (z27 || (i84 != 0 && f12 > 0.0f)) {
            float f14 = abstractC10486w0.f44587s;
            if (f14 > 0.0f) {
                f12 = f14;
            }
            iArr5[3] = -1;
            iArr5[2] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[2] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            abstractC10486w0.f44586r = 0;
            max4 = -1;
            int i85 = 0;
            while (i85 < virtualChildCount2) {
                View childAt8 = abstractC10486w0.getChildAt(i85);
                if (childAt8 == null || childAt8.getVisibility() == 8) {
                    i13 = resolveSizeAndState2;
                } else {
                    C10484v0 c10484v08 = (C10484v0) childAt8.getLayoutParams();
                    float f15 = ((LinearLayout.LayoutParams) c10484v08).weight;
                    if (f15 > 0.0f) {
                        int i86 = (int) ((i84 * f15) / f12);
                        f12 -= f15;
                        i84 -= i86;
                        i13 = resolveSizeAndState2;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i9, abstractC10486w0.getPaddingBottom() + abstractC10486w0.getPaddingTop() + ((LinearLayout.LayoutParams) c10484v08).topMargin + ((LinearLayout.LayoutParams) c10484v08).bottomMargin, ((LinearLayout.LayoutParams) c10484v08).height);
                        if (((LinearLayout.LayoutParams) c10484v08).width == 0) {
                            i15 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i86 <= 0) {
                                    i86 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i86, 1073741824), childMeasureSpec2);
                                i68 = View.combineMeasuredStates(i68, childAt8.getMeasuredState() & (-16777216));
                            }
                        } else {
                            i15 = 1073741824;
                        }
                        int measuredWidth4 = childAt8.getMeasuredWidth() + i86;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i15), childMeasureSpec2);
                        i68 = View.combineMeasuredStates(i68, childAt8.getMeasuredState() & (-16777216));
                    } else {
                        i13 = resolveSizeAndState2;
                    }
                    if (z25) {
                        abstractC10486w0.f44586r = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) c10484v08).leftMargin + ((LinearLayout.LayoutParams) c10484v08).rightMargin + abstractC10486w0.f44586r;
                    } else {
                        int i87 = abstractC10486w0.f44586r;
                        abstractC10486w0.f44586r = Math.max(i87, childAt8.getMeasuredWidth() + i87 + ((LinearLayout.LayoutParams) c10484v08).leftMargin + ((LinearLayout.LayoutParams) c10484v08).rightMargin);
                    }
                    boolean z32 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) c10484v08).height == -1;
                    int i88 = ((LinearLayout.LayoutParams) c10484v08).topMargin + ((LinearLayout.LayoutParams) c10484v08).bottomMargin;
                    int measuredHeight4 = childAt8.getMeasuredHeight() + i88;
                    max4 = Math.max(max4, measuredHeight4);
                    if (!z32) {
                        i88 = measuredHeight4;
                    }
                    int max5 = Math.max(i79, i88);
                    if (z28) {
                        i14 = -1;
                        if (((LinearLayout.LayoutParams) c10484v08).height == -1) {
                            z8 = true;
                            if (!z30 && (baseline = childAt8.getBaseline()) != i14) {
                                int i89 = ((LinearLayout.LayoutParams) c10484v08).gravity;
                                if (i89 < 0) {
                                    i89 = abstractC10486w0.f44585q;
                                }
                                int i90 = (((i89 & 112) >> 4) & (-2)) >> 1;
                                iArr5[i90] = Math.max(iArr5[i90], baseline);
                                iArr6[i90] = Math.max(iArr6[i90], measuredHeight4 - baseline);
                            }
                            z28 = z8;
                            i79 = max5;
                        }
                    } else {
                        i14 = -1;
                    }
                    z8 = false;
                    if (!z30) {
                    }
                    z28 = z8;
                    i79 = max5;
                }
                i85++;
                resolveSizeAndState2 = i13;
            }
            i10 = resolveSizeAndState2;
            i11 = -16777216;
            abstractC10486w0.f44586r = abstractC10486w0.getPaddingRight() + abstractC10486w0.getPaddingLeft() + abstractC10486w0.f44586r;
            int i91 = iArr5[1];
            if (i91 != -1 || iArr5[0] != -1 || iArr5[2] != -1 || iArr5[3] != -1) {
                max4 = Math.max(max4, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i91, iArr5[2]))));
            }
            i12 = i79;
        } else {
            i12 = Math.max(i79, i80);
            if (z31 && mode3 != 1073741824) {
                for (int i92 = 0; i92 < virtualChildCount2; i92++) {
                    View childAt9 = abstractC10486w0.getChildAt(i92);
                    if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C10484v0) childAt9.getLayoutParams())).weight > 0.0f) {
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(i67, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i10 = resolveSizeAndState2;
            i11 = -16777216;
        }
        if (!z28 && mode4 != 1073741824) {
            max4 = i12;
        }
        abstractC10486w0.setMeasuredDimension(i10 | (i68 & i11), View.resolveSizeAndState(Math.max(abstractC10486w0.getPaddingBottom() + abstractC10486w0.getPaddingTop() + max4, abstractC10486w0.getSuggestedMinimumHeight()), i9, i68 << 16));
        if (z26) {
            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(abstractC10486w0.getMeasuredHeight(), 1073741824);
            int i93 = 0;
            while (i93 < virtualChildCount2) {
                View childAt10 = abstractC10486w0.getChildAt(i93);
                if (childAt10.getVisibility() != 8) {
                    C10484v0 c10484v09 = (C10484v0) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) c10484v09).height == -1) {
                        int i94 = ((LinearLayout.LayoutParams) c10484v09).width;
                        ((LinearLayout.LayoutParams) c10484v09).width = childAt10.getMeasuredWidth();
                        abstractC10486w0.measureChildWithMargins(childAt10, i62, 0, makeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) c10484v09).width = i94;
                    }
                }
                i93++;
                abstractC10486w0 = this;
                i62 = i8;
            }
        }
    }

    public void setBaselineAligned(boolean z8) {
        this.f44581m = z8;
    }

    public void setBaselineAlignedChildIndex(int i8) {
        if (i8 >= 0 && i8 < getChildCount()) {
            this.f44582n = i8;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f44591w) {
            return;
        }
        this.f44591w = drawable;
        if (drawable != null) {
            this.f44592x = drawable.getIntrinsicWidth();
            this.f44593y = drawable.getIntrinsicHeight();
        } else {
            this.f44592x = 0;
            this.f44593y = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i8) {
        this.f44580A = i8;
    }

    public void setGravity(int i8) {
        if (this.f44585q != i8) {
            if ((8388615 & i8) == 0) {
                i8 |= 8388611;
            }
            if ((i8 & 112) == 0) {
                i8 |= 48;
            }
            this.f44585q = i8;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i8) {
        int i9 = i8 & 8388615;
        int i10 = this.f44585q;
        if ((8388615 & i10) != i9) {
            this.f44585q = i9 | ((-8388616) & i10);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z8) {
        this.f44588t = z8;
    }

    public void setOrientation(int i8) {
        if (this.f44584p != i8) {
            this.f44584p = i8;
            requestLayout();
        }
    }

    public void setShowDividers(int i8) {
        if (i8 != this.f44594z) {
            requestLayout();
        }
        this.f44594z = i8;
    }

    public void setVerticalGravity(int i8) {
        int i9 = i8 & 112;
        int i10 = this.f44585q;
        if ((i10 & 112) != i9) {
            this.f44585q = i9 | (i10 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f8) {
        this.f44587s = Math.max(0.0f, f8);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
