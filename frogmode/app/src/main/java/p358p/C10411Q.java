package p358p;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import p029D2.C0585z;
import p248c5.AbstractC6537b;
import p294i.AbstractC7721a;
import p297i2.AbstractC7771u;
import p335m2.C10127h;
import p341n.C10231c;
import p349o.ViewTreeObserverOnGlobalLayoutListenerC10308d;

/* renamed from: p.Q */
/* loaded from: classes3.dex */
public final class C10411Q extends Spinner {

    /* renamed from: u */
    public static final int[] f44369u = {R.attr.spinnerMode};

    /* renamed from: m */
    public final C0585z f44370m;

    /* renamed from: n */
    public final Context f44371n;

    /* renamed from: o */
    public final C10393H f44372o;

    /* renamed from: p */
    public SpinnerAdapter f44373p;

    /* renamed from: q */
    public final boolean f44374q;

    /* renamed from: r */
    public final InterfaceC10409P f44375r;

    /* renamed from: s */
    public int f44376s;

    /* renamed from: t */
    public final Rect f44377t;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        if (r7 == null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10411Q(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.frogmode.skeleton.R.attr.spinnerStyle);
        TypedArray typedArray;
        this.f44377t = new Rect();
        AbstractC10413R0.m16692a(this, getContext());
        int[] iArr = AbstractC7721a.f31587u;
        C10127h m16219C = C10127h.m16219C(context, attributeSet, iArr, com.frogmode.skeleton.R.attr.spinnerStyle);
        this.f44370m = new C0585z(this);
        TypedArray typedArray2 = (TypedArray) m16219C.f43375o;
        int resourceId = typedArray2.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f44371n = new C10231c(context, resourceId);
        } else {
            this.f44371n = context;
        }
        int i8 = -1;
        TypedArray typedArray3 = null;
        try {
            typedArray = context.obtainStyledAttributes(attributeSet, f44369u, com.frogmode.skeleton.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArray.hasValue(0)) {
                        i8 = typedArray.getInt(0, 0);
                    }
                } catch (Exception e3) {
                    e = e3;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                }
            } catch (Throwable th) {
                th = th;
                typedArray3 = typedArray;
                if (typedArray3 != null) {
                    typedArray3.recycle();
                }
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
            typedArray = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray3 != null) {
            }
            throw th;
        }
        typedArray.recycle();
        if (i8 == 0) {
            DialogInterfaceOnClickListenerC10397J dialogInterfaceOnClickListenerC10397J = new DialogInterfaceOnClickListenerC10397J(this);
            this.f44375r = dialogInterfaceOnClickListenerC10397J;
            dialogInterfaceOnClickListenerC10397J.f44335o = typedArray2.getString(2);
        } else if (i8 == 1) {
            C10405N c10405n = new C10405N(this, this.f44371n, attributeSet);
            C10127h m16219C2 = C10127h.m16219C(this.f44371n, attributeSet, iArr, com.frogmode.skeleton.R.attr.spinnerStyle);
            this.f44376s = ((TypedArray) m16219C2.f43375o).getLayoutDimension(3, -2);
            c10405n.m16651h(m16219C2.m16244w(1));
            c10405n.f44355O = typedArray2.getString(2);
            m16219C2.m16223D();
            this.f44375r = c10405n;
            this.f44372o = new C10393H(this, this, c10405n);
        }
        CharSequence[] textArray = typedArray2.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter.setDropDownViewResource(com.frogmode.skeleton.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        m16219C.m16223D();
        this.f44374q = true;
        SpinnerAdapter spinnerAdapter = this.f44373p;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f44373p = null;
        }
        this.f44370m.m1439f(attributeSet, com.frogmode.skeleton.R.attr.spinnerStyle);
    }

    /* renamed from: a */
    public final int m16691a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i8 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i9 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i8) {
                view = null;
                i8 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i9 = Math.max(i9, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i9;
        }
        Rect rect = this.f44377t;
        drawable.getPadding(rect);
        return rect.left + rect.right + i9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0585z c0585z = this.f44370m;
        if (c0585z != null) {
            c0585z.m1435b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC10409P interfaceC10409P = this.f44375r;
        return interfaceC10409P != null ? interfaceC10409P.mo16665b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC10409P interfaceC10409P = this.f44375r;
        return interfaceC10409P != null ? interfaceC10409P.mo16673m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f44375r != null ? this.f44376s : super.getDropDownWidth();
    }

    public final InterfaceC10409P getInternalPopup() {
        return this.f44375r;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC10409P interfaceC10409P = this.f44375r;
        return interfaceC10409P != null ? interfaceC10409P.mo16666e() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f44371n;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC10409P interfaceC10409P = this.f44375r;
        return interfaceC10409P != null ? interfaceC10409P.mo16674o() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0585z c0585z = this.f44370m;
        if (c0585z != null) {
            return c0585z.m1437d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0585z c0585z = this.f44370m;
        if (c0585z != null) {
            return c0585z.m1438e();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC10409P interfaceC10409P = this.f44375r;
        if (interfaceC10409P == null || !interfaceC10409P.mo16664a()) {
            return;
        }
        interfaceC10409P.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (this.f44375r == null || View.MeasureSpec.getMode(i8) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m16691a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i8)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C10407O c10407o = (C10407O) parcelable;
        super.onRestoreInstanceState(c10407o.getSuperState());
        if (!c10407o.f44360m || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC10308d(2, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C10407O c10407o = new C10407O(super.onSaveInstanceState());
        InterfaceC10409P interfaceC10409P = this.f44375r;
        c10407o.f44360m = interfaceC10409P != null && interfaceC10409P.mo16664a();
        return c10407o;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C10393H c10393h = this.f44372o;
        if (c10393h == null || !c10393h.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC10409P interfaceC10409P = this.f44375r;
        if (interfaceC10409P == null) {
            return super.performClick();
        }
        if (interfaceC10409P.mo16664a()) {
            return true;
        }
        this.f44375r.mo16672l(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0585z c0585z = this.f44370m;
        if (c0585z != null) {
            c0585z.m1441h();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C0585z c0585z = this.f44370m;
        if (c0585z != null) {
            c0585z.m1442i(i8);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i8) {
        InterfaceC10409P interfaceC10409P = this.f44375r;
        if (interfaceC10409P == null) {
            super.setDropDownHorizontalOffset(i8);
        } else {
            interfaceC10409P.mo16670j(i8);
            interfaceC10409P.mo16671k(i8);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i8) {
        InterfaceC10409P interfaceC10409P = this.f44375r;
        if (interfaceC10409P != null) {
            interfaceC10409P.mo16669i(i8);
        } else {
            super.setDropDownVerticalOffset(i8);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i8) {
        if (this.f44375r != null) {
            this.f44376s = i8;
        } else {
            super.setDropDownWidth(i8);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC10409P interfaceC10409P = this.f44375r;
        if (interfaceC10409P != null) {
            interfaceC10409P.mo16668h(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i8) {
        setPopupBackgroundDrawable(AbstractC6537b.m11485D(getPopupContext(), i8));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC10409P interfaceC10409P = this.f44375r;
        if (interfaceC10409P != null) {
            interfaceC10409P.mo16667g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0585z c0585z = this.f44370m;
        if (c0585z != null) {
            c0585z.m1446m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0585z c0585z = this.f44370m;
        if (c0585z != null) {
            c0585z.m1447n(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f44374q) {
            this.f44373p = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        InterfaceC10409P interfaceC10409P = this.f44375r;
        if (interfaceC10409P != null) {
            Context context = this.f44371n;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            C10399K c10399k = new C10399K();
            c10399k.f44339m = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                c10399k.f44340n = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && Build.VERSION.SDK_INT >= 23 && AbstractC7771u.m13422z(spinnerAdapter)) {
                AbstractC10395I.m16663a(AbstractC7771u.m13413q(spinnerAdapter), theme);
            }
            interfaceC10409P.mo16655p(c10399k);
        }
    }
}
