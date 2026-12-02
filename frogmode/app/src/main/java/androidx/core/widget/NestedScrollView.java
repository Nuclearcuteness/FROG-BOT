package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import org.chromium.net.C10375b;
import p038E3.C0743D;
import p241b7.AbstractC6437i;
import p304j$.util.Objects;
import p360p1.AbstractC10551a;
import p394t1.AbstractC10906B;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10915K;
import p394t1.AbstractC10968t;
import p394t1.AbstractC10969u;
import p394t1.C10942g;
import p394t1.C10950k;
import p394t1.C10970v;
import p394t1.InterfaceC10954m;
import p417w1.AbstractC11712c;
import p417w1.AbstractC11715f;
import p417w1.C11714e;
import p417w1.C11717h;
import p417w1.InterfaceC11716g;

/* loaded from: classes3.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC10954m {

    /* renamed from: N */
    public static final float f24583N = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: O */
    public static final C11714e f24584O = new C11714e();

    /* renamed from: P */
    public static final int[] f24585P = {R.attr.fillViewport};

    /* renamed from: A */
    public final int f24586A;

    /* renamed from: B */
    public final int f24587B;

    /* renamed from: C */
    public final int f24588C;

    /* renamed from: D */
    public int f24589D;

    /* renamed from: E */
    public final int[] f24590E;

    /* renamed from: F */
    public final int[] f24591F;

    /* renamed from: G */
    public int f24592G;

    /* renamed from: H */
    public int f24593H;

    /* renamed from: I */
    public C11717h f24594I;

    /* renamed from: J */
    public final C0743D f24595J;

    /* renamed from: K */
    public final C10950k f24596K;

    /* renamed from: L */
    public float f24597L;

    /* renamed from: M */
    public final C10942g f24598M;

    /* renamed from: m */
    public final float f24599m;

    /* renamed from: n */
    public long f24600n;

    /* renamed from: o */
    public final Rect f24601o;

    /* renamed from: p */
    public final OverScroller f24602p;

    /* renamed from: q */
    public final EdgeEffect f24603q;

    /* renamed from: r */
    public final EdgeEffect f24604r;

    /* renamed from: s */
    public int f24605s;

    /* renamed from: t */
    public boolean f24606t;

    /* renamed from: u */
    public boolean f24607u;

    /* renamed from: v */
    public View f24608v;

    /* renamed from: w */
    public boolean f24609w;

    /* renamed from: x */
    public VelocityTracker f24610x;

    /* renamed from: y */
    public boolean f24611y;

    /* renamed from: z */
    public boolean f24612z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.frogmode.skeleton.R.attr.nestedScrollViewStyle);
        this.f24601o = new Rect();
        this.f24606t = true;
        this.f24607u = false;
        this.f24608v = null;
        this.f24609w = false;
        this.f24612z = true;
        this.f24589D = -1;
        this.f24590E = new int[2];
        this.f24591F = new int[2];
        this.f24598M = new C10942g(getContext(), new C10375b(29, this));
        int i8 = Build.VERSION.SDK_INT;
        this.f24603q = i8 >= 31 ? AbstractC11712c.m18924a(context, attributeSet) : new EdgeEffect(context);
        this.f24604r = i8 >= 31 ? AbstractC11712c.m18924a(context, attributeSet) : new EdgeEffect(context);
        this.f24599m = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f24602p = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f24586A = viewConfiguration.getScaledTouchSlop();
        this.f24587B = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f24588C = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f24585P, com.frogmode.skeleton.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f24595J = new C0743D();
        this.f24596K = new C10950k(this);
        setNestedScrollingEnabled(true);
        AbstractC10914J.m17774h(this, f24584O);
    }

    /* renamed from: l */
    public static boolean m10293l(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m10293l((View) parent, nestedScrollView);
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: a */
    public final void mo10129a(View view, View view2, int i8, int i9) {
        this.f24595J.m1606c(i8, i9);
        m10308v(2, i9);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: b */
    public final void mo10130b(ViewGroup viewGroup, int i8, int i9, int i10, int i11, int i12) {
        m10300n(i11, i12, null);
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: c */
    public final void mo10131c(View view, int i8) {
        this.f24595J.m1607d(i8);
        m10310x(i8);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        int round;
        int i8;
        if (this.f24602p.isFinished()) {
            return;
        }
        this.f24602p.computeScrollOffset();
        int currY = this.f24602p.getCurrY();
        int i9 = currY - this.f24593H;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f24604r;
        EdgeEffect edgeEffect2 = this.f24603q;
        if (i9 <= 0 || AbstractC6437i.m11015E(edgeEffect2) == 0.0f) {
            if (i9 < 0 && AbstractC6437i.m11015E(edgeEffect) != 0.0f) {
                float f8 = height;
                round = Math.round(AbstractC6437i.m11020J(edgeEffect, (i9 * 4.0f) / f8, 0.5f) * (f8 / 4.0f));
                if (round != i9) {
                    edgeEffect.finish();
                }
            }
            int i10 = i9;
            this.f24593H = currY;
            int[] iArr = this.f24591F;
            iArr[1] = 0;
            this.f24596K.m17867c(0, i10, 1, iArr, null);
            i8 = i10 - iArr[1];
            int scrollRange = getScrollRange();
            if (AbstractC10551a.m17070a()) {
                AbstractC11715f.m18932a(this, Math.abs(this.f24602p.getCurrVelocity()));
            }
            if (i8 != 0) {
                int scrollY = getScrollY();
                m10302p(i8, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i11 = i8 - scrollY2;
                iArr[1] = 0;
                this.f24596K.m17868d(0, scrollY2, 0, i11, this.f24590E, 1, iArr);
                i8 = i11 - iArr[1];
            }
            if (i8 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i8 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.f24602p.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f24602p.getCurrVelocity());
                    }
                }
                this.f24602p.abortAnimation();
                m10310x(1);
            }
            if (this.f24602p.isFinished()) {
                postInvalidateOnAnimation();
                return;
            } else {
                m10310x(1);
                return;
            }
        }
        round = Math.round(AbstractC6437i.m11020J(edgeEffect2, ((-i9) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (round != i9) {
            edgeEffect2.finish();
        }
        i9 -= round;
        int i102 = i9;
        this.f24593H = currY;
        int[] iArr2 = this.f24591F;
        iArr2[1] = 0;
        this.f24596K.m17867c(0, i102, 1, iArr2, null);
        i8 = i102 - iArr2[1];
        int scrollRange2 = getScrollRange();
        if (AbstractC10551a.m17070a()) {
        }
        if (i8 != 0) {
        }
        if (i8 != 0) {
        }
        if (this.f24602p.isFinished()) {
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? (scrollY - max) + bottom : bottom;
    }

    /* renamed from: d */
    public final boolean m10294d(int i8) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i8);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m10299m(findNextFocus, maxScrollAmount, getHeight())) {
            if (i8 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i8 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i8 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m10305s(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f24601o;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            m10305s(m10295e(rect), 0, 1, true);
            findNextFocus.requestFocus(i8);
        }
        if (findFocus != null && findFocus.isFocused() && !m10299m(findFocus, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m10296g(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f8, float f9, boolean z8) {
        return this.f24596K.m17865a(f8, f9, z8);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f8, float f9) {
        return this.f24596K.m17866b(f8, f9);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i8, int i9, int[] iArr, int[] iArr2) {
        return this.f24596K.m17867c(i8, i9, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i8, int i9, int i10, int i11, int[] iArr) {
        return this.f24596K.m17868d(i8, i9, i10, i11, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i8;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f24603q;
        int i9 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                i8 = getPaddingLeft();
            } else {
                i8 = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate(i8, min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f24604r;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            i9 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            max -= getPaddingBottom();
        }
        canvas.translate(i9 - width2, max);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(save2);
    }

    /* renamed from: e */
    public final int m10295e(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i8 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i9 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i8 - verticalFadingEdgeLength : i8;
        int i10 = rect.bottom;
        if (i10 > i9 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i9, (childAt.getBottom() + layoutParams.bottomMargin) - i8);
        }
        if (rect.top >= scrollY || i10 >= i9) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i9 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // p394t1.InterfaceC10954m
    /* renamed from: f */
    public final void mo10133f(ViewGroup viewGroup, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        m10300n(i11, i12, iArr);
    }

    /* renamed from: g */
    public final boolean m10296g(KeyEvent keyEvent) {
        this.f24601o.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return keyEvent.isAltPressed() ? m10298k(33) : m10294d(33);
                    }
                    if (keyCode == 20) {
                        return keyEvent.isAltPressed() ? m10298k(130) : m10294d(130);
                    }
                    if (keyCode == 62) {
                        m10303q(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                    if (keyCode == 92) {
                        return m10298k(33);
                    }
                    if (keyCode == 93) {
                        return m10298k(130);
                    }
                    if (keyCode == 122) {
                        m10303q(33);
                        return false;
                    }
                    if (keyCode == 123) {
                        m10303q(130);
                        return false;
                    }
                }
                return false;
            }
        }
        if (isFocused() && keyEvent.getKeyCode() != 4) {
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            if (findNextFocus != null && findNextFocus != this && findNextFocus.requestFocus(130)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f24595J.m1605b();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f24597L == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f24597L = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f24597L;
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: h */
    public final void mo10135h(int i8, int i9, int i10, int[] iArr) {
        this.f24596K.m17867c(i8, i9, i10, iArr, null);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f24596K.m17870f(0);
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: i */
    public final boolean mo10136i(View view, View view2, int i8, int i9) {
        return (i8 & 2) != 0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f24596K.f46585d;
    }

    /* renamed from: j */
    public final void m10297j(int i8) {
        if (getChildCount() > 0) {
            this.f24602p.fling(getScrollX(), getScrollY(), 0, i8, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m10308v(2, 1);
            this.f24593H = getScrollY();
            postInvalidateOnAnimation();
            if (AbstractC10551a.m17070a()) {
                AbstractC11715f.m18932a(this, Math.abs(this.f24602p.getCurrVelocity()));
            }
        }
    }

    /* renamed from: k */
    public final boolean m10298k(int i8) {
        int childCount;
        boolean z8 = i8 == 130;
        int height = getHeight();
        Rect rect = this.f24601o;
        rect.top = 0;
        rect.bottom = height;
        if (z8 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m10304r(i8, rect.top, rect.bottom);
    }

    /* renamed from: m */
    public final boolean m10299m(View view, int i8, int i9) {
        Rect rect = this.f24601o;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i8 >= getScrollY() && rect.top - i8 <= getScrollY() + i9;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i8, int i9) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i8, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* renamed from: n */
    public final void m10300n(int i8, int i9, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i8);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f24596K.m17868d(0, scrollY2, 0, i8 - scrollY2, null, i9, iArr);
    }

    /* renamed from: o */
    public final void m10301o(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f24589D) {
            int i8 = actionIndex == 0 ? 1 : 0;
            this.f24605s = (int) motionEvent.getY(i8);
            this.f24589D = motionEvent.getPointerId(i8);
            VelocityTracker velocityTracker = this.f24610x;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f24607u = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x012c, code lost:
    
        if (r2 >= 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x00d9, code lost:
    
        if (r2 >= 0) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ca  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i8;
        float f8;
        int i9;
        char c6;
        int i10;
        int scaledMaximumFlingVelocity;
        boolean z8;
        VelocityTracker velocityTracker;
        float f9;
        float f10;
        long j8;
        float f11;
        float sqrt;
        VelocityTracker velocityTracker2;
        int i11;
        float f12;
        if (motionEvent.getAction() != 8 || this.f24609w) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            i8 = 9;
            f8 = motionEvent.getAxisValue(9);
            i9 = (int) motionEvent.getX();
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            f8 = motionEvent.getAxisValue(26);
            i9 = getWidth() / 2;
            i8 = 26;
        } else {
            i8 = 0;
            f8 = 0.0f;
            i9 = 0;
        }
        if (f8 == 0.0f) {
            return false;
        }
        m10305s(-((int) (getVerticalScrollFactorCompat() * f8)), i9, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i8 != 0) {
            C10942g c10942g = this.f24598M;
            c10942g.getClass();
            int source = motionEvent.getSource();
            int deviceId = motionEvent.getDeviceId();
            int i12 = c10942g.f46573f;
            int[] iArr = c10942g.f46575h;
            if (i12 == source && c10942g.f46574g == deviceId && c10942g.f46572e == i8) {
                z8 = false;
                c6 = 0;
            } else {
                Context context = c10942g.f46568a;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int deviceId2 = motionEvent.getDeviceId();
                int source2 = motionEvent.getSource();
                c6 = 0;
                int i13 = Build.VERSION.SDK_INT;
                if (i13 >= 34) {
                    Method method = AbstractC10915K.f46505a;
                    i10 = AbstractC10968t.m17890c(viewConfiguration, deviceId2, i8, source2);
                } else {
                    Method method2 = AbstractC10915K.f46505a;
                    InputDevice device = InputDevice.getDevice(deviceId2);
                    if (device != null && device.getMotionRange(i8, source2) != null) {
                        Resources resources = context.getResources();
                        int identifier = (source2 == 4194304 && i8 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier == -1) {
                            i10 = viewConfiguration.getScaledMinimumFlingVelocity();
                        } else if (identifier != 0) {
                            i10 = resources.getDimensionPixelSize(identifier);
                        }
                    }
                    i10 = Integer.MAX_VALUE;
                }
                iArr[0] = i10;
                int deviceId3 = motionEvent.getDeviceId();
                int source3 = motionEvent.getSource();
                if (i13 >= 34) {
                    scaledMaximumFlingVelocity = AbstractC10968t.m17889b(viewConfiguration, deviceId3, i8, source3);
                } else {
                    InputDevice device2 = InputDevice.getDevice(deviceId3);
                    if ((device2 == null || device2.getMotionRange(i8, source3) == null) ? false : true) {
                        Resources resources2 = context.getResources();
                        int identifier2 = (source3 == 4194304 && i8 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier2 == -1) {
                            scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                        } else if (identifier2 != 0) {
                            scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2);
                        }
                    }
                    scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                }
                iArr[1] = scaledMaximumFlingVelocity;
                c10942g.f46573f = source;
                c10942g.f46574g = deviceId;
                c10942g.f46572e = i8;
                z8 = true;
            }
            if (iArr[c6] == Integer.MAX_VALUE) {
                VelocityTracker velocityTracker3 = c10942g.f46570c;
                if (velocityTracker3 == null) {
                    return true;
                }
                velocityTracker3.recycle();
                c10942g.f46570c = null;
                return true;
            }
            if (c10942g.f46570c == null) {
                c10942g.f46570c = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker4 = c10942g.f46570c;
            Map map = AbstractC10969u.f46602a;
            velocityTracker4.addMovement(motionEvent);
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map map2 = AbstractC10969u.f46602a;
                if (!map2.containsKey(velocityTracker4)) {
                    map2.put(velocityTracker4, new C10970v());
                }
                C10970v c10970v = (C10970v) map2.get(velocityTracker4);
                c10970v.getClass();
                long eventTime = motionEvent.getEventTime();
                int i14 = c10970v.f46606d;
                long[] jArr = c10970v.f46604b;
                if (i14 != 0 && eventTime - jArr[c10970v.f46607e] > 40) {
                    c10970v.f46606d = 0;
                    c10970v.f46605c = 0.0f;
                }
                int i15 = (c10970v.f46607e + 1) % 20;
                c10970v.f46607e = i15;
                int i16 = c10970v.f46606d;
                if (i16 != 20) {
                    c10970v.f46606d = i16 + 1;
                }
                c10970v.f46603a[i15] = motionEvent.getAxisValue(26);
                jArr[c10970v.f46607e] = eventTime;
            }
            velocityTracker4.computeCurrentVelocity(1000, Float.MAX_VALUE);
            C10970v c10970v2 = (C10970v) AbstractC10969u.f46602a.get(velocityTracker4);
            if (c10970v2 != null) {
                int i17 = c10970v2.f46606d;
                if (i17 >= 2) {
                    int i18 = c10970v2.f46607e;
                    int i19 = ((i18 + 20) - (i17 - 1)) % 20;
                    long[] jArr2 = c10970v2.f46604b;
                    long j9 = jArr2[i18];
                    while (true) {
                        j8 = jArr2[i19];
                        if (j9 - j8 <= 100) {
                            break;
                        }
                        c10970v2.f46606d--;
                        i19 = (i19 + 1) % 20;
                    }
                    int i20 = c10970v2.f46606d;
                    if (i20 >= 2) {
                        float[] fArr = c10970v2.f46603a;
                        if (i20 == 2) {
                            int i21 = (i19 + 1) % 20;
                            if (j8 != jArr2[i21]) {
                                velocityTracker = velocityTracker4;
                                sqrt = fArr[i21] / (r17 - j8);
                                f11 = Float.MAX_VALUE;
                            }
                        } else {
                            float f13 = 0.0f;
                            int i22 = 0;
                            int i23 = 0;
                            while (true) {
                                if (i22 >= c10970v2.f46606d - 1) {
                                    break;
                                }
                                int i24 = i22 + i19;
                                long j10 = jArr2[i24 % 20];
                                int i25 = (i24 + 1) % 20;
                                if (jArr2[i25] == j10) {
                                    velocityTracker2 = velocityTracker4;
                                    i11 = 1;
                                } else {
                                    i23++;
                                    velocityTracker2 = velocityTracker4;
                                    float sqrt2 = (f13 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f13) * 2.0f));
                                    float f14 = fArr[i25] / (jArr2[i25] - j10);
                                    float abs = (Math.abs(f14) * (f14 - sqrt2)) + f13;
                                    i11 = 1;
                                    if (i23 == 1) {
                                        abs *= 0.5f;
                                    }
                                    f13 = abs;
                                }
                                i22 += i11;
                                velocityTracker4 = velocityTracker2;
                            }
                            velocityTracker = velocityTracker4;
                            f11 = Float.MAX_VALUE;
                            sqrt = ((float) Math.sqrt(Math.abs(f13) * 2.0f)) * (f13 < 0.0f ? -1.0f : 1.0f);
                        }
                        f12 = sqrt * 1000;
                        c10970v2.f46605c = f12;
                        if (f12 >= (-Math.abs(f11))) {
                            c10970v2.f46605c = -Math.abs(f11);
                        } else if (c10970v2.f46605c > Math.abs(f11)) {
                            c10970v2.f46605c = Math.abs(f11);
                        }
                    }
                }
                velocityTracker = velocityTracker4;
                f11 = Float.MAX_VALUE;
                sqrt = 0.0f;
                f12 = sqrt * 1000;
                c10970v2.f46605c = f12;
                if (f12 >= (-Math.abs(f11))) {
                }
            } else {
                velocityTracker = velocityTracker4;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                f9 = AbstractC10968t.m17888a(velocityTracker, i8);
            } else {
                VelocityTracker velocityTracker5 = velocityTracker;
                if (i8 == 0) {
                    f9 = velocityTracker5.getXVelocity();
                } else if (i8 == 1) {
                    f9 = velocityTracker5.getYVelocity();
                } else {
                    C10970v c10970v3 = (C10970v) AbstractC10969u.f46602a.get(velocityTracker5);
                    f9 = (c10970v3 == null || i8 != 26) ? 0.0f : c10970v3.f46605c;
                }
            }
            NestedScrollView nestedScrollView = (NestedScrollView) c10942g.f46569b.f44270n;
            float f15 = f9 * (-nestedScrollView.getVerticalScrollFactorCompat());
            float signum = Math.signum(f15);
            if (z8 || (signum != Math.signum(c10942g.f46571d) && signum != 0.0f)) {
                nestedScrollView.f24602p.abortAnimation();
            }
            if (Math.abs(f15) >= iArr[0]) {
                float max = Math.max(-r3, Math.min(f15, iArr[1]));
                if (max == 0.0f) {
                    f10 = 0.0f;
                } else {
                    nestedScrollView.f24602p.abortAnimation();
                    nestedScrollView.m10297j((int) max);
                    f10 = max;
                }
                c10942g.f46571d = f10;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z8 = true;
        if (action == 2 && this.f24609w) {
            return true;
        }
        int i8 = action & 255;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 == 2) {
                    int i9 = this.f24589D;
                    if (i9 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i9);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i9 + " in onInterceptTouchEvent");
                        } else {
                            int y8 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y8 - this.f24605s) > this.f24586A && (2 & getNestedScrollAxes()) == 0) {
                                this.f24609w = true;
                                this.f24605s = y8;
                                if (this.f24610x == null) {
                                    this.f24610x = VelocityTracker.obtain();
                                }
                                this.f24610x.addMovement(motionEvent);
                                this.f24592G = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i8 != 3) {
                    if (i8 == 6) {
                        m10301o(motionEvent);
                    }
                }
            }
            this.f24609w = false;
            this.f24589D = -1;
            VelocityTracker velocityTracker = this.f24610x;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f24610x = null;
            }
            if (this.f24602p.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m10310x(0);
        } else {
            int y9 = (int) motionEvent.getY();
            int x4 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y9 >= childAt.getTop() - scrollY && y9 < childAt.getBottom() - scrollY && x4 >= childAt.getLeft() && x4 < childAt.getRight()) {
                    this.f24605s = y9;
                    this.f24589D = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f24610x;
                    if (velocityTracker2 == null) {
                        this.f24610x = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f24610x.addMovement(motionEvent);
                    this.f24602p.computeScrollOffset();
                    if (!m10309w(motionEvent) && this.f24602p.isFinished()) {
                        z8 = false;
                    }
                    this.f24609w = z8;
                    m10308v(2, 0);
                }
            }
            if (!m10309w(motionEvent) && this.f24602p.isFinished()) {
                z8 = false;
            }
            this.f24609w = z8;
            VelocityTracker velocityTracker3 = this.f24610x;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f24610x = null;
            }
        }
        return this.f24609w;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int i12;
        super.onLayout(z8, i8, i9, i10, i11);
        int i13 = 0;
        this.f24606t = false;
        View view = this.f24608v;
        if (view != null && m10293l(view, this)) {
            View view2 = this.f24608v;
            Rect rect = this.f24601o;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int m10295e = m10295e(rect);
            if (m10295e != 0) {
                scrollBy(0, m10295e);
            }
        }
        this.f24608v = null;
        if (!this.f24607u) {
            if (this.f24594I != null) {
                scrollTo(getScrollX(), this.f24594I.f49579m);
                this.f24594I = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i12 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i12 = 0;
            }
            int paddingTop = ((i11 - i9) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i12 && scrollY >= 0) {
                i13 = paddingTop + scrollY > i12 ? i12 - paddingTop : scrollY;
            }
            if (i13 != scrollY) {
                scrollTo(getScrollX(), i13);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f24607u = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (this.f24611y && View.MeasureSpec.getMode(i9) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f8, float f9, boolean z8) {
        if (z8) {
            return false;
        }
        dispatchNestedFling(0.0f, f9, true);
        m10297j((int) f9);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f8, float f9) {
        return this.f24596K.m17866b(f8, f9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i8, int i9, int[] iArr) {
        this.f24596K.m17867c(i8, i9, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i8, int i9, int i10, int i11) {
        m10300n(i11, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i8) {
        mo10129a(view, view2, i8, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i8, int i9, boolean z8, boolean z9) {
        super.scrollTo(i8, i9);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i8, Rect rect) {
        if (i8 == 2) {
            i8 = 130;
        } else if (i8 == 1) {
            i8 = 33;
        }
        View findNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i8) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i8);
        if (findNextFocus != null && m10299m(findNextFocus, 0, getHeight())) {
            return findNextFocus.requestFocus(i8, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C11717h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C11717h c11717h = (C11717h) parcelable;
        super.onRestoreInstanceState(c11717h.getSuperState());
        this.f24594I = c11717h;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C11717h c11717h = new C11717h(super.onSaveInstanceState());
        c11717h.f49579m = getScrollY();
        return c11717h;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i8, int i9, int i10, int i11) {
        super.onScrollChanged(i8, i9, i10, i11);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !m10299m(findFocus, 0, i11)) {
            return;
        }
        Rect rect = this.f24601o;
        findFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(findFocus, rect);
        int m10295e = m10295e(rect);
        if (m10295e != 0) {
            if (this.f24612z) {
                m10307u(0, m10295e, false);
            } else {
                scrollBy(0, m10295e);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i8) {
        return mo10136i(view, view2, i8, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        mo10131c(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f24610x == null) {
            this.f24610x = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f24592G = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f8 = 0.0f;
        obtain.offsetLocation(0.0f, this.f24592G);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f24604r;
            EdgeEffect edgeEffect2 = this.f24603q;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f24610x;
                velocityTracker.computeCurrentVelocity(1000, this.f24588C);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f24589D);
                if (Math.abs(yVelocity) >= this.f24587B) {
                    if (AbstractC6437i.m11015E(edgeEffect2) != 0.0f) {
                        if (m10306t(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            m10297j(-yVelocity);
                        }
                    } else if (AbstractC6437i.m11015E(edgeEffect) != 0.0f) {
                        int i8 = -yVelocity;
                        if (m10306t(edgeEffect, i8)) {
                            edgeEffect.onAbsorb(i8);
                        } else {
                            m10297j(i8);
                        }
                    } else {
                        int i9 = -yVelocity;
                        float f9 = i9;
                        if (!this.f24596K.m17866b(0.0f, f9)) {
                            dispatchNestedFling(0.0f, f9, true);
                            m10297j(i9);
                        }
                    }
                } else if (this.f24602p.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f24589D = -1;
                this.f24609w = false;
                VelocityTracker velocityTracker2 = this.f24610x;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f24610x = null;
                }
                m10310x(0);
                this.f24603q.onRelease();
                this.f24604r.onRelease();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f24589D);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f24589D + " in onTouchEvent");
                } else {
                    int y8 = (int) motionEvent.getY(findPointerIndex);
                    int i10 = this.f24605s - y8;
                    float x4 = motionEvent.getX(findPointerIndex) / getWidth();
                    float height = i10 / getHeight();
                    if (AbstractC6437i.m11015E(edgeEffect2) != 0.0f) {
                        float f10 = -AbstractC6437i.m11020J(edgeEffect2, -height, x4);
                        if (AbstractC6437i.m11015E(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f8 = f10;
                    } else if (AbstractC6437i.m11015E(edgeEffect) != 0.0f) {
                        float m11020J = AbstractC6437i.m11020J(edgeEffect, height, 1.0f - x4);
                        if (AbstractC6437i.m11015E(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f8 = m11020J;
                    }
                    int round = Math.round(f8 * getHeight());
                    if (round != 0) {
                        invalidate();
                    }
                    int i11 = i10 - round;
                    if (!this.f24609w && Math.abs(i11) > this.f24586A) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f24609w = true;
                        i11 = i11 > 0 ? i11 - this.f24586A : i11 + this.f24586A;
                    }
                    if (this.f24609w) {
                        int m10305s = m10305s(i11, (int) motionEvent.getX(findPointerIndex), 0, false);
                        this.f24605s = y8 - m10305s;
                        this.f24592G += m10305s;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f24609w && getChildCount() > 0 && this.f24602p.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f24589D = -1;
                this.f24609w = false;
                VelocityTracker velocityTracker3 = this.f24610x;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f24610x = null;
                }
                m10310x(0);
                this.f24603q.onRelease();
                this.f24604r.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f24605s = (int) motionEvent.getY(actionIndex);
                this.f24589D = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m10301o(motionEvent);
                this.f24605s = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f24589D));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f24609w && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f24602p.isFinished()) {
                this.f24602p.abortAnimation();
                m10310x(1);
            }
            int y9 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f24605s = y9;
            this.f24589D = pointerId;
            m10308v(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f24610x;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    /* renamed from: p */
    public final boolean m10302p(int i8, int i9, int i10, int i11) {
        int i12;
        boolean z8;
        int i13;
        boolean z9;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i14 = i10 + i8;
        if (i9 <= 0 && i9 >= 0) {
            i12 = i9;
            z8 = false;
        } else {
            z8 = true;
            i12 = 0;
        }
        if (i14 > i11) {
            i13 = i11;
            z9 = true;
        } else if (i14 < 0) {
            z9 = true;
            i13 = 0;
        } else {
            i13 = i14;
            z9 = false;
        }
        if (z9 && !this.f24596K.m17870f(1)) {
            this.f24602p.springBack(i12, i13, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i12, i13);
        return z8 || z9;
    }

    /* renamed from: q */
    public final void m10303q(int i8) {
        boolean z8 = i8 == 130;
        int height = getHeight();
        Rect rect = this.f24601o;
        if (z8) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i9 = rect.top;
        int i10 = height + i9;
        rect.bottom = i10;
        m10304r(i8, i9, i10);
    }

    /* renamed from: r */
    public final boolean m10304r(int i8, int i9, int i10) {
        boolean z8;
        int height = getHeight();
        int scrollY = getScrollY();
        int i11 = height + scrollY;
        boolean z9 = i8 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z10 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view2 = focusables.get(i12);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i9 < bottom && top < i10) {
                boolean z11 = i9 < top && bottom < i10;
                if (view == null) {
                    view = view2;
                    z10 = z11;
                } else {
                    boolean z12 = (z9 && top < view.getTop()) || (!z9 && bottom > view.getBottom());
                    if (z10) {
                        if (z11) {
                            if (!z12) {
                            }
                            view = view2;
                        }
                    } else if (z11) {
                        view = view2;
                        z10 = true;
                    } else {
                        if (!z12) {
                        }
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i9 < scrollY || i10 > i11) {
            m10305s(z9 ? i9 - scrollY : i10 - i11, 0, 1, true);
            z8 = true;
        } else {
            z8 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i8);
        }
        return z8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f24606t) {
            this.f24608v = view2;
        } else {
            Rect rect = this.f24601o;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int m10295e = m10295e(rect);
            if (m10295e != 0) {
                scrollBy(0, m10295e);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z8) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int m10295e = m10295e(rect);
        boolean z9 = m10295e != 0;
        if (z9) {
            if (z8) {
                scrollBy(0, m10295e);
                return z9;
            }
            m10307u(0, m10295e, false);
        }
        return z9;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z8) {
        VelocityTracker velocityTracker;
        if (z8 && (velocityTracker = this.f24610x) != null) {
            velocityTracker.recycle();
            this.f24610x = null;
        }
        super.requestDisallowInterceptTouchEvent(z8);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f24606t = true;
        super.requestLayout();
    }

    /* renamed from: s */
    public final int m10305s(int i8, int i9, int i10, boolean z8) {
        int i11;
        int i12;
        boolean z9;
        VelocityTracker velocityTracker;
        if (i10 == 1) {
            m10308v(2, i10);
        }
        boolean m17867c = this.f24596K.m17867c(0, i8, i10, this.f24591F, this.f24590E);
        int[] iArr = this.f24591F;
        int[] iArr2 = this.f24590E;
        if (m17867c) {
            i11 = i8 - iArr[1];
            i12 = iArr2[1];
        } else {
            i11 = i8;
            i12 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z10 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z8;
        boolean z11 = m10302p(i11, 0, scrollY, scrollRange) && !this.f24596K.m17870f(i10);
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        this.f24596K.m17868d(0, scrollY2, 0, i11 - scrollY2, this.f24590E, i10, iArr);
        int i13 = i12 + iArr2[1];
        int i14 = i11 - iArr[1];
        int i15 = scrollY + i14;
        EdgeEffect edgeEffect = this.f24604r;
        EdgeEffect edgeEffect2 = this.f24603q;
        if (i15 < 0) {
            if (z10) {
                AbstractC6437i.m11020J(edgeEffect2, (-i14) / getHeight(), i9 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i15 > scrollRange && z10) {
            AbstractC6437i.m11020J(edgeEffect, i14 / getHeight(), 1.0f - (i9 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z9 = z11;
        } else {
            postInvalidateOnAnimation();
            z9 = false;
        }
        if (z9 && i10 == 0 && (velocityTracker = this.f24610x) != null) {
            velocityTracker.clear();
        }
        if (i10 == 1) {
            m10310x(i10);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i13;
    }

    @Override // android.view.View
    public final void scrollTo(int i8, int i9) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i8 < 0) {
                i8 = 0;
            } else if (width + i8 > width2) {
                i8 = width2 - width;
            }
            if (height >= height2 || i9 < 0) {
                i9 = 0;
            } else if (height + i9 > height2) {
                i9 = height2 - height;
            }
            if (i8 == getScrollX() && i9 == getScrollY()) {
                return;
            }
            super.scrollTo(i8, i9);
        }
    }

    public void setFillViewport(boolean z8) {
        if (z8 != this.f24611y) {
            this.f24611y = z8;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z8) {
        C10950k c10950k = this.f24596K;
        if (c10950k.f46585d) {
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            AbstractC10906B.m17746j(c10950k.f46584c);
        }
        c10950k.f46585d = z8;
    }

    public void setSmoothScrollingEnabled(boolean z8) {
        this.f24612z = z8;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i8) {
        return this.f24596K.m17871g(i8, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        m10310x(0);
    }

    /* renamed from: t */
    public final boolean m10306t(EdgeEffect edgeEffect, int i8) {
        if (i8 > 0) {
            return true;
        }
        float m11015E = AbstractC6437i.m11015E(edgeEffect) * getHeight();
        float abs = Math.abs(-i8) * 0.35f;
        float f8 = this.f24599m * 0.015f;
        double log = Math.log(abs / f8);
        double d8 = f24583N;
        return ((float) (Math.exp((d8 / (d8 - 1.0d)) * log) * ((double) f8))) < m11015E;
    }

    /* renamed from: u */
    public final void m10307u(int i8, int i9, boolean z8) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f24600n > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f24602p.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i9 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z8) {
                m10308v(2, 1);
            } else {
                m10310x(1);
            }
            this.f24593H = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f24602p.isFinished()) {
                this.f24602p.abortAnimation();
                m10310x(1);
            }
            scrollBy(i8, i9);
        }
        this.f24600n = AnimationUtils.currentAnimationTimeMillis();
    }

    /* renamed from: v */
    public final void m10308v(int i8, int i9) {
        this.f24596K.m17871g(2, i9);
    }

    /* renamed from: w */
    public final boolean m10309w(MotionEvent motionEvent) {
        boolean z8;
        EdgeEffect edgeEffect = this.f24603q;
        if (AbstractC6437i.m11015E(edgeEffect) != 0.0f) {
            AbstractC6437i.m11020J(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z8 = true;
        } else {
            z8 = false;
        }
        EdgeEffect edgeEffect2 = this.f24604r;
        if (AbstractC6437i.m11015E(edgeEffect2) == 0.0f) {
            return z8;
        }
        AbstractC6437i.m11020J(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* renamed from: x */
    public final void m10310x(int i8) {
        this.f24596K.m17872h(i8);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i8) {
        if (getChildCount() <= 0) {
            super.addView(view, i8);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i8, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(InterfaceC11716g interfaceC11716g) {
    }
}
