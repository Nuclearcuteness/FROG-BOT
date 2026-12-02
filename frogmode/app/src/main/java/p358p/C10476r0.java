package p358p;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.frogmode.skeleton.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import p037E2.RunnableC0732n;
import p417w1.ViewOnTouchListenerC11713d;

/* renamed from: p.r0 */
/* loaded from: classes3.dex */
public class C10476r0 extends ListView {

    /* renamed from: m */
    public final Rect f44539m;

    /* renamed from: n */
    public int f44540n;

    /* renamed from: o */
    public int f44541o;

    /* renamed from: p */
    public int f44542p;

    /* renamed from: q */
    public int f44543q;

    /* renamed from: r */
    public int f44544r;

    /* renamed from: s */
    public C10472p0 f44545s;

    /* renamed from: t */
    public boolean f44546t;

    /* renamed from: u */
    public final boolean f44547u;

    /* renamed from: v */
    public boolean f44548v;

    /* renamed from: w */
    public ViewOnTouchListenerC11713d f44549w;

    /* renamed from: x */
    public RunnableC0732n f44550x;

    public C10476r0(Context context, boolean z8) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f44539m = new Rect();
        this.f44540n = 0;
        this.f44541o = 0;
        this.f44542p = 0;
        this.f44543q = 0;
        this.f44547u = z8;
        setCacheColorHint(0);
    }

    /* renamed from: a */
    public final int m16785a(int i8, int i9) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i10 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i11 = 0;
        for (int i12 = 0; i12 < count; i12++) {
            int itemViewType = adapter.getItemViewType(i12);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = adapter.getView(i12, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i13 = layoutParams.height;
            view.measure(i8, i13 > 0 ? View.MeasureSpec.makeMeasureSpec(i13, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i12 > 0) {
                i10 += dividerHeight;
            }
            i10 += view.getMeasuredHeight();
            if (i10 >= i9) {
                return i9;
            }
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0148 A[ADDED_TO_REGION] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m16786b(MotionEvent motionEvent, int i8) {
        boolean z8;
        boolean z9;
        View childAt;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z10 = false;
        if (actionMasked == 1) {
            z8 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z8 = true;
                    if (z8 || z10) {
                        this.f44548v = false;
                        setPressed(false);
                        drawableStateChanged();
                        childAt2 = getChildAt(this.f44544r - getFirstVisiblePosition());
                        if (childAt2 != null) {
                            childAt2.setPressed(false);
                        }
                    }
                    if (z8) {
                        ViewOnTouchListenerC11713d viewOnTouchListenerC11713d = this.f44549w;
                        if (viewOnTouchListenerC11713d != null) {
                            if (viewOnTouchListenerC11713d.f49563B) {
                                viewOnTouchListenerC11713d.m18930d();
                            }
                            viewOnTouchListenerC11713d.f49563B = false;
                        }
                    } else {
                        if (this.f44549w == null) {
                            this.f44549w = new ViewOnTouchListenerC11713d(this);
                        }
                        ViewOnTouchListenerC11713d viewOnTouchListenerC11713d2 = this.f44549w;
                        boolean z11 = viewOnTouchListenerC11713d2.f49563B;
                        viewOnTouchListenerC11713d2.f49563B = true;
                        viewOnTouchListenerC11713d2.onTouch(this, motionEvent);
                    }
                    return z8;
                }
                z8 = false;
                if (z8) {
                }
                this.f44548v = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f44544r - getFirstVisiblePosition());
                if (childAt2 != null) {
                }
                if (z8) {
                }
                return z8;
            }
            z8 = true;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i8);
        if (findPointerIndex >= 0) {
            int x4 = (int) motionEvent.getX(findPointerIndex);
            int y8 = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x4, y8);
            if (pointToPosition == -1) {
                z10 = true;
            } else {
                View childAt3 = getChildAt(pointToPosition - getFirstVisiblePosition());
                float f8 = x4;
                float f9 = y8;
                this.f44548v = true;
                int i9 = Build.VERSION.SDK_INT;
                AbstractC10466m0.m16778a(this, f8, f9);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i10 = this.f44544r;
                if (i10 != -1 && (childAt = getChildAt(i10 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f44544r = pointToPosition;
                AbstractC10466m0.m16778a(childAt3, f8 - childAt3.getLeft(), f9 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z12 = (selector == null || pointToPosition == -1) ? false : true;
                if (z12) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f44539m;
                rect.set(left, top, right, bottom);
                rect.left -= this.f44540n;
                rect.top -= this.f44541o;
                rect.right += this.f44542p;
                rect.bottom += this.f44543q;
                if (i9 >= 33) {
                    z9 = AbstractC10470o0.m16779a(this);
                } else {
                    Field field = AbstractC10474q0.f44534a;
                    if (field != null) {
                        try {
                            z9 = field.getBoolean(this);
                        } catch (IllegalAccessException e3) {
                            e3.printStackTrace();
                        }
                    }
                    z9 = false;
                }
                if (childAt3.isEnabled() != z9) {
                    boolean z13 = !z9;
                    if (Build.VERSION.SDK_INT >= 33) {
                        AbstractC10470o0.m16780b(this, z13);
                    } else {
                        Field field2 = AbstractC10474q0.f44534a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z13));
                            } catch (IllegalAccessException e8) {
                                e8.printStackTrace();
                            }
                        }
                    }
                    if (pointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z12) {
                    float exactCenterX = rect.exactCenterX();
                    float exactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(exactCenterX, exactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && pointToPosition != -1) {
                    selector2.setHotspot(f8, f9);
                }
                C10472p0 c10472p0 = this.f44545s;
                if (c10472p0 != null) {
                    c10472p0.f44529n = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, pointToPosition, getItemIdAtPosition(pointToPosition));
                }
                z8 = true;
                z10 = false;
            }
            if (z8) {
            }
            this.f44548v = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f44544r - getFirstVisiblePosition());
            if (childAt2 != null) {
            }
            if (z8) {
            }
            return z8;
        }
        z8 = false;
        if (z8) {
        }
        this.f44548v = false;
        setPressed(false);
        drawableStateChanged();
        childAt2 = getChildAt(this.f44544r - getFirstVisiblePosition());
        if (childAt2 != null) {
        }
        if (z8) {
        }
        return z8;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f44539m;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f44550x != null) {
            return;
        }
        super.drawableStateChanged();
        C10472p0 c10472p0 = this.f44545s;
        if (c10472p0 != null) {
            c10472p0.f44529n = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f44548v && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f44547u || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f44547u || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f44547u || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f44547u && this.f44546t) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f44550x = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f44550x == null) {
            RunnableC0732n runnableC0732n = new RunnableC0732n(16, this);
            this.f44550x = runnableC0732n;
            post(runnableC0732n);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return onHoverEvent;
        }
        int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i8 < 30 || !AbstractC10468n0.f44520d) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        AbstractC10468n0.f44517a.invoke(this, Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1);
                        AbstractC10468n0.f44518b.invoke(this, Integer.valueOf(pointToPosition));
                        AbstractC10468n0.f44519c.invoke(this, Integer.valueOf(pointToPosition));
                    } catch (IllegalAccessException e3) {
                        e3.printStackTrace();
                    } catch (InvocationTargetException e8) {
                        e8.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f44548v && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f44544r = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0732n runnableC0732n = this.f44550x;
        if (runnableC0732n != null) {
            C10476r0 c10476r0 = (C10476r0) runnableC0732n.f2565n;
            c10476r0.f44550x = null;
            c10476r0.removeCallbacks(runnableC0732n);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z8) {
        this.f44546t = z8;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C10472p0 c10472p0 = null;
        if (drawable != null) {
            C10472p0 c10472p02 = new C10472p0();
            Drawable drawable2 = c10472p02.f44528m;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c10472p02.f44528m = drawable;
            drawable.setCallback(c10472p02);
            c10472p02.f44529n = true;
            c10472p0 = c10472p02;
        }
        this.f44545s = c10472p0;
        super.setSelector(c10472p0);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f44540n = rect.left;
        this.f44541o = rect.top;
        this.f44542p = rect.right;
        this.f44543q = rect.bottom;
    }
}
