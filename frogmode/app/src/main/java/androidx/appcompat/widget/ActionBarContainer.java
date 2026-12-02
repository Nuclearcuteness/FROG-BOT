package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.frogmode.skeleton.R;
import p294i.AbstractC7721a;
import p358p.AbstractC10410P0;
import p358p.C10430a;

/* loaded from: classes3.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: m */
    public boolean f24156m;

    /* renamed from: n */
    public View f24157n;

    /* renamed from: o */
    public View f24158o;

    /* renamed from: p */
    public Drawable f24159p;

    /* renamed from: q */
    public Drawable f24160q;

    /* renamed from: r */
    public Drawable f24161r;

    /* renamed from: s */
    public final boolean f24162s;

    /* renamed from: t */
    public boolean f24163t;

    /* renamed from: u */
    public final int f24164u;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C10430a(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7721a.f31567a);
        boolean z8 = false;
        this.f24159p = obtainStyledAttributes.getDrawable(0);
        this.f24160q = obtainStyledAttributes.getDrawable(2);
        this.f24164u = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f24162s = true;
            this.f24161r = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f24162s ? !(this.f24159p != null || this.f24160q != null) : this.f24161r == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f24159p;
        if (drawable != null && drawable.isStateful()) {
            this.f24159p.setState(getDrawableState());
        }
        Drawable drawable2 = this.f24160q;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f24160q.setState(getDrawableState());
        }
        Drawable drawable3 = this.f24161r;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f24161r.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f24159p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f24160q;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f24161r;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f24157n = findViewById(R.id.action_bar);
        this.f24158o = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f24156m || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        boolean z9 = true;
        if (this.f24162s) {
            Drawable drawable = this.f24161r;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z9 = false;
            }
        } else {
            if (this.f24159p == null) {
                z9 = false;
            } else if (this.f24157n.getVisibility() == 0) {
                this.f24159p.setBounds(this.f24157n.getLeft(), this.f24157n.getTop(), this.f24157n.getRight(), this.f24157n.getBottom());
            } else {
                View view = this.f24158o;
                if (view == null || view.getVisibility() != 0) {
                    this.f24159p.setBounds(0, 0, 0, 0);
                } else {
                    this.f24159p.setBounds(this.f24158o.getLeft(), this.f24158o.getTop(), this.f24158o.getRight(), this.f24158o.getBottom());
                }
            }
            this.f24163t = false;
        }
        if (z9) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i8, int i9) {
        int i10;
        if (this.f24157n == null && View.MeasureSpec.getMode(i9) == Integer.MIN_VALUE && (i10 = this.f24164u) >= 0) {
            i9 = View.MeasureSpec.makeMeasureSpec(Math.min(i10, View.MeasureSpec.getSize(i9)), Integer.MIN_VALUE);
        }
        super.onMeasure(i8, i9);
        if (this.f24157n == null) {
            return;
        }
        View.MeasureSpec.getMode(i9);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f24159p;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f24159p);
        }
        this.f24159p = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f24157n;
            if (view != null) {
                this.f24159p.setBounds(view.getLeft(), this.f24157n.getTop(), this.f24157n.getRight(), this.f24157n.getBottom());
            }
        }
        boolean z8 = false;
        if (!this.f24162s ? !(this.f24159p != null || this.f24160q != null) : this.f24161r == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f24161r;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f24161r);
        }
        this.f24161r = drawable;
        boolean z8 = this.f24162s;
        boolean z9 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z8 && (drawable2 = this.f24161r) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z8 ? !(this.f24159p != null || this.f24160q != null) : this.f24161r == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f24160q;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f24160q);
        }
        this.f24160q = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f24163t && this.f24160q != null) {
                throw null;
            }
        }
        boolean z8 = false;
        if (!this.f24162s ? !(this.f24159p != null || this.f24160q != null) : this.f24161r == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z8) {
        this.f24156m = z8;
        setDescendantFocusability(z8 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        boolean z8 = i8 == 0;
        Drawable drawable = this.f24159p;
        if (drawable != null) {
            drawable.setVisible(z8, false);
        }
        Drawable drawable2 = this.f24160q;
        if (drawable2 != null) {
            drawable2.setVisible(z8, false);
        }
        Drawable drawable3 = this.f24161r;
        if (drawable3 != null) {
            drawable3.setVisible(z8, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f24159p;
        boolean z8 = this.f24162s;
        if (drawable == drawable2 && !z8) {
            return true;
        }
        if (drawable == this.f24160q && this.f24163t) {
            return true;
        }
        return (drawable == this.f24161r && z8) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i8) {
        if (i8 != 0) {
            return super.startActionModeForChild(view, callback, i8);
        }
        return null;
    }

    public void setTabContainer(AbstractC10410P0 abstractC10410P0) {
    }
}
