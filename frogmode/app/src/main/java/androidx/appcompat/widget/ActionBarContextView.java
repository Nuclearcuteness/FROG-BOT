package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import p026D.C0493a;
import p248c5.AbstractC6537b;
import p294i.AbstractC7721a;
import p303j.ViewOnClickListenerC8857a;
import p341n.AbstractC10229a;
import p349o.InterfaceC10299A;
import p349o.MenuC10317m;
import p358p.AbstractC10462k1;
import p358p.C10445f;
import p358p.C10457j;
import p394t1.AbstractC10914J;
import p394t1.C10920P;

/* loaded from: classes3.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: A */
    public TextView f24165A;

    /* renamed from: B */
    public TextView f24166B;

    /* renamed from: C */
    public final int f24167C;

    /* renamed from: D */
    public final int f24168D;

    /* renamed from: E */
    public boolean f24169E;

    /* renamed from: F */
    public final int f24170F;

    /* renamed from: m */
    public final C0493a f24171m;

    /* renamed from: n */
    public final Context f24172n;

    /* renamed from: o */
    public ActionMenuView f24173o;

    /* renamed from: p */
    public C10457j f24174p;

    /* renamed from: q */
    public int f24175q;

    /* renamed from: r */
    public C10920P f24176r;

    /* renamed from: s */
    public boolean f24177s;

    /* renamed from: t */
    public boolean f24178t;

    /* renamed from: u */
    public CharSequence f24179u;

    /* renamed from: v */
    public CharSequence f24180v;

    /* renamed from: w */
    public View f24181w;

    /* renamed from: x */
    public View f24182x;

    /* renamed from: y */
    public View f24183y;

    /* renamed from: z */
    public LinearLayout f24184z;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        int resourceId;
        C0493a c0493a = new C0493a();
        c0493a.f1758o = this;
        c0493a.f1757n = false;
        this.f24171m = c0493a;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f24172n = context;
        } else {
            this.f24172n = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7721a.f31570d, R.attr.actionModeStyle, 0);
        setBackground((!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) ? obtainStyledAttributes.getDrawable(0) : AbstractC6537b.m11485D(context, resourceId));
        this.f24167C = obtainStyledAttributes.getResourceId(5, 0);
        this.f24168D = obtainStyledAttributes.getResourceId(4, 0);
        this.f24175q = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f24170F = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: f */
    public static int m10121f(View view, int i8, int i9) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE), i9);
        return Math.max(0, i8 - view.getMeasuredWidth());
    }

    /* renamed from: g */
    public static int m10122g(View view, int i8, int i9, int i10, boolean z8) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = ((i10 - measuredHeight) / 2) + i9;
        if (z8) {
            view.layout(i8 - measuredWidth, i11, i8, measuredHeight + i11);
        } else {
            view.layout(i8, i11, i8 + measuredWidth, measuredHeight + i11);
        }
        return z8 ? -measuredWidth : measuredWidth;
    }

    /* renamed from: c */
    public final void m10123c(AbstractC10229a abstractC10229a) {
        View view = this.f24181w;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f24170F, (ViewGroup) this, false);
            this.f24181w = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f24181w);
        }
        View findViewById = this.f24181w.findViewById(R.id.action_mode_close_button);
        this.f24182x = findViewById;
        findViewById.setOnClickListener(new ViewOnClickListenerC8857a(1, abstractC10229a));
        MenuC10317m mo14679c = abstractC10229a.mo14679c();
        C10457j c10457j = this.f24174p;
        if (c10457j != null) {
            c10457j.m16755c();
            C10445f c10445f = c10457j.f44487F;
            if (c10445f != null && c10445f.m16519b()) {
                c10445f.f44124i.dismiss();
            }
        }
        C10457j c10457j2 = new C10457j(getContext());
        this.f24174p = c10457j2;
        c10457j2.f44502x = true;
        c10457j2.f44503y = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        mo14679c.m16498b(this.f24174p, this.f24172n);
        C10457j c10457j3 = this.f24174p;
        InterfaceC10299A interfaceC10299A = c10457j3.f44498t;
        if (interfaceC10299A == null) {
            InterfaceC10299A interfaceC10299A2 = (InterfaceC10299A) c10457j3.f44494p.inflate(c10457j3.f44496r, (ViewGroup) this, false);
            c10457j3.f44498t = interfaceC10299A2;
            interfaceC10299A2.mo10117a(c10457j3.f44493o);
            c10457j3.mo16424b();
        }
        InterfaceC10299A interfaceC10299A3 = c10457j3.f44498t;
        if (interfaceC10299A != interfaceC10299A3) {
            ((ActionMenuView) interfaceC10299A3).setPresenter(c10457j3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) interfaceC10299A3;
        this.f24173o = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f24173o, layoutParams);
    }

    /* renamed from: d */
    public final void m10124d() {
        if (this.f24184z == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f24184z = linearLayout;
            this.f24165A = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f24166B = (TextView) this.f24184z.findViewById(R.id.action_bar_subtitle);
            int i8 = this.f24167C;
            if (i8 != 0) {
                this.f24165A.setTextAppearance(getContext(), i8);
            }
            int i9 = this.f24168D;
            if (i9 != 0) {
                this.f24166B.setTextAppearance(getContext(), i9);
            }
        }
        this.f24165A.setText(this.f24179u);
        this.f24166B.setText(this.f24180v);
        boolean isEmpty = TextUtils.isEmpty(this.f24179u);
        boolean isEmpty2 = TextUtils.isEmpty(this.f24180v);
        this.f24166B.setVisibility(!isEmpty2 ? 0 : 8);
        this.f24184z.setVisibility((isEmpty && isEmpty2) ? 8 : 0);
        if (this.f24184z.getParent() == null) {
            addView(this.f24184z);
        }
    }

    /* renamed from: e */
    public final void m10125e() {
        removeAllViews();
        this.f24183y = null;
        this.f24173o = null;
        this.f24174p = null;
        View view = this.f24182x;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f24176r != null ? this.f24171m.f1756m : getVisibility();
    }

    public int getContentHeight() {
        return this.f24175q;
    }

    public CharSequence getSubtitle() {
        return this.f24180v;
    }

    public CharSequence getTitle() {
        return this.f24179u;
    }

    @Override // android.view.View
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i8) {
        if (i8 != getVisibility()) {
            C10920P c10920p = this.f24176r;
            if (c10920p != null) {
                c10920p.m17780b();
            }
            super.setVisibility(i8);
        }
    }

    /* renamed from: i */
    public final C10920P m10127i(int i8, long j8) {
        C10920P c10920p = this.f24176r;
        if (c10920p != null) {
            c10920p.m17780b();
        }
        C0493a c0493a = this.f24171m;
        if (i8 != 0) {
            C10920P m17767a = AbstractC10914J.m17767a(this);
            m17767a.m17779a(0.0f);
            m17767a.m17781c(j8);
            ((ActionBarContextView) c0493a.f1758o).f24176r = m17767a;
            c0493a.f1756m = i8;
            m17767a.m17782d(c0493a);
            return m17767a;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C10920P m17767a2 = AbstractC10914J.m17767a(this);
        m17767a2.m17779a(1.0f);
        m17767a2.m17781c(j8);
        ((ActionBarContextView) c0493a.f1758o).f24176r = m17767a2;
        c0493a.f1756m = i8;
        m17767a2.m17782d(c0493a);
        return m17767a2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC7721a.f31567a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        C10457j c10457j = this.f24174p;
        if (c10457j != null) {
            Configuration configuration2 = c10457j.f44492n.getResources().getConfiguration();
            int i8 = configuration2.screenWidthDp;
            int i9 = configuration2.screenHeightDp;
            c10457j.f44483B = (configuration2.smallestScreenWidthDp > 600 || i8 > 600 || (i8 > 960 && i9 > 720) || (i8 > 720 && i9 > 960)) ? 5 : (i8 >= 500 || (i8 > 640 && i9 > 480) || (i8 > 480 && i9 > 640)) ? 4 : i8 >= 360 ? 3 : 2;
            MenuC10317m menuC10317m = c10457j.f44493o;
            if (menuC10317m != null) {
                menuC10317m.m16504p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C10457j c10457j = this.f24174p;
        if (c10457j != null) {
            c10457j.m16755c();
            C10445f c10445f = this.f24174p.f44487F;
            if (c10445f == null || !c10445f.m16519b()) {
                return;
            }
            c10445f.f44124i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f24178t = false;
        }
        if (!this.f24178t) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f24178t = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f24178t = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        boolean z9 = AbstractC10462k1.f44505a;
        boolean z10 = getLayoutDirection() == 1;
        int paddingRight = z10 ? (i10 - i8) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i11 - i9) - getPaddingTop()) - getPaddingBottom();
        View view = this.f24181w;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f24181w.getLayoutParams();
            int i12 = z10 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i13 = z10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i14 = z10 ? paddingRight - i12 : paddingRight + i12;
            int m10122g = m10122g(this.f24181w, i14, paddingTop, paddingTop2, z10) + i14;
            paddingRight = z10 ? m10122g - i13 : m10122g + i13;
        }
        LinearLayout linearLayout = this.f24184z;
        if (linearLayout != null && this.f24183y == null && linearLayout.getVisibility() != 8) {
            paddingRight += m10122g(this.f24184z, paddingRight, paddingTop, paddingTop2, z10);
        }
        View view2 = this.f24183y;
        if (view2 != null) {
            m10122g(view2, paddingRight, paddingTop, paddingTop2, z10);
        }
        int paddingLeft = z10 ? getPaddingLeft() : (i10 - i8) - getPaddingRight();
        ActionMenuView actionMenuView = this.f24173o;
        if (actionMenuView != null) {
            m10122g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z10);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        if (View.MeasureSpec.getMode(i8) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i9) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i8);
        int i10 = this.f24175q;
        if (i10 <= 0) {
            i10 = View.MeasureSpec.getSize(i9);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i11 = i10 - paddingBottom;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
        View view = this.f24181w;
        if (view != null) {
            int m10121f = m10121f(view, paddingLeft, makeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f24181w.getLayoutParams();
            paddingLeft = m10121f - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f24173o;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m10121f(this.f24173o, paddingLeft, makeMeasureSpec);
        }
        LinearLayout linearLayout = this.f24184z;
        if (linearLayout != null && this.f24183y == null) {
            if (this.f24169E) {
                this.f24184z.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f24184z.getMeasuredWidth();
                boolean z8 = measuredWidth <= paddingLeft;
                if (z8) {
                    paddingLeft -= measuredWidth;
                }
                this.f24184z.setVisibility(z8 ? 0 : 8);
            } else {
                paddingLeft = m10121f(linearLayout, paddingLeft, makeMeasureSpec);
            }
        }
        View view2 = this.f24183y;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                i11 = Math.min(i14, i11);
            }
            this.f24183y.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(i11, i15));
        }
        if (this.f24175q > 0) {
            setMeasuredDimension(size, i10);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f24177s = false;
        }
        if (!this.f24177s) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f24177s = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f24177s = false;
        return true;
    }

    public void setContentHeight(int i8) {
        this.f24175q = i8;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f24183y;
        if (view2 != null) {
            removeView(view2);
        }
        this.f24183y = view;
        if (view != null && (linearLayout = this.f24184z) != null) {
            removeView(linearLayout);
            this.f24184z = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f24180v = charSequence;
        m10124d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f24179u = charSequence;
        m10124d();
        AbstractC10914J.m17775i(this, charSequence);
    }

    public void setTitleOptional(boolean z8) {
        if (z8 != this.f24169E) {
            requestLayout();
        }
        this.f24169E = z8;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
