package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.frogmode.skeleton.R;
import java.util.WeakHashMap;
import p038E3.C0743D;
import p248c5.AbstractC6537b;
import p303j.C8856D;
import p334m1.C10110b;
import p341n.C10238j;
import p349o.InterfaceC10328x;
import p349o.MenuC10317m;
import p358p.C10425X0;
import p358p.C10438c1;
import p358p.C10439d;
import p358p.C10442e;
import p358p.C10457j;
import p358p.InterfaceC10436c;
import p358p.InterfaceC10458j0;
import p358p.InterfaceC10461k0;
import p358p.RunnableC10433b;
import p394t1.AbstractC10906B;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10939e0;
import p394t1.AbstractC10974z;
import p394t1.C10931a0;
import p394t1.C10933b0;
import p394t1.C10937d0;
import p394t1.C10951k0;
import p394t1.C10955m0;
import p394t1.InterfaceC10952l;
import p394t1.InterfaceC10954m;
import p419w3.C11763v;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes3.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC10458j0, InterfaceC10952l, InterfaceC10954m {

    /* renamed from: O */
    public static final int[] f24185O = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* renamed from: P */
    public static final C10955m0 f24186P;

    /* renamed from: Q */
    public static final Rect f24187Q;

    /* renamed from: A */
    public final Rect f24188A;

    /* renamed from: B */
    public final Rect f24189B;

    /* renamed from: C */
    public C10955m0 f24190C;

    /* renamed from: D */
    public C10955m0 f24191D;

    /* renamed from: E */
    public C10955m0 f24192E;

    /* renamed from: F */
    public C10955m0 f24193F;

    /* renamed from: G */
    public InterfaceC10436c f24194G;

    /* renamed from: H */
    public OverScroller f24195H;

    /* renamed from: I */
    public ViewPropertyAnimator f24196I;

    /* renamed from: J */
    public final C11763v f24197J;

    /* renamed from: K */
    public final RunnableC10433b f24198K;

    /* renamed from: L */
    public final RunnableC10433b f24199L;

    /* renamed from: M */
    public final C0743D f24200M;

    /* renamed from: N */
    public final C10442e f24201N;

    /* renamed from: m */
    public int f24202m;

    /* renamed from: n */
    public int f24203n;

    /* renamed from: o */
    public ContentFrameLayout f24204o;

    /* renamed from: p */
    public ActionBarContainer f24205p;

    /* renamed from: q */
    public InterfaceC10461k0 f24206q;

    /* renamed from: r */
    public Drawable f24207r;

    /* renamed from: s */
    public boolean f24208s;

    /* renamed from: t */
    public boolean f24209t;

    /* renamed from: u */
    public boolean f24210u;

    /* renamed from: v */
    public boolean f24211v;

    /* renamed from: w */
    public int f24212w;

    /* renamed from: x */
    public int f24213x;

    /* renamed from: y */
    public final Rect f24214y;

    /* renamed from: z */
    public final Rect f24215z;

    static {
        int i8 = Build.VERSION.SDK_INT;
        AbstractC10939e0 c10937d0 = i8 >= 30 ? new C10937d0() : i8 >= 29 ? new C10933b0() : new C10931a0();
        c10937d0.mo17799g(C10110b.m16171b(0, 1, 0, 1));
        f24186P = c10937d0.mo17797b();
        f24187Q = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24203n = 0;
        this.f24214y = new Rect();
        this.f24215z = new Rect();
        this.f24188A = new Rect();
        this.f24189B = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        C10955m0 c10955m0 = C10955m0.f46589b;
        this.f24190C = c10955m0;
        this.f24191D = c10955m0;
        this.f24192E = c10955m0;
        this.f24193F = c10955m0;
        this.f24197J = new C11763v(6, this);
        this.f24198K = new RunnableC10433b(this, 0);
        this.f24199L = new RunnableC10433b(this, 1);
        m10134g(context);
        this.f24200M = new C0743D();
        C10442e c10442e = new C10442e(context);
        c10442e.setWillNotDraw(true);
        this.f24201N = c10442e;
        addView(c10442e);
    }

    /* renamed from: d */
    public static boolean m10128d(View view, Rect rect, boolean z8) {
        boolean z9;
        C10439d c10439d = (C10439d) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) c10439d).leftMargin;
        int i9 = rect.left;
        if (i8 != i9) {
            ((ViewGroup.MarginLayoutParams) c10439d).leftMargin = i9;
            z9 = true;
        } else {
            z9 = false;
        }
        int i10 = ((ViewGroup.MarginLayoutParams) c10439d).topMargin;
        int i11 = rect.top;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) c10439d).topMargin = i11;
            z9 = true;
        }
        int i12 = ((ViewGroup.MarginLayoutParams) c10439d).rightMargin;
        int i13 = rect.right;
        if (i12 != i13) {
            ((ViewGroup.MarginLayoutParams) c10439d).rightMargin = i13;
            z9 = true;
        }
        if (z8) {
            int i14 = ((ViewGroup.MarginLayoutParams) c10439d).bottomMargin;
            int i15 = rect.bottom;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) c10439d).bottomMargin = i15;
                return true;
            }
        }
        return z9;
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: a */
    public final void mo10129a(View view, View view2, int i8, int i9) {
        if (i9 == 0) {
            onNestedScrollAccepted(view, view2, i8);
        }
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: b */
    public final void mo10130b(ViewGroup viewGroup, int i8, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            onNestedScroll(viewGroup, i8, i9, i10, i11);
        }
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: c */
    public final void mo10131c(View view, int i8) {
        if (i8 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10439d;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i8;
        super.draw(canvas);
        if (this.f24207r != null) {
            if (this.f24205p.getVisibility() == 0) {
                i8 = (int) (this.f24205p.getTranslationY() + this.f24205p.getBottom() + 0.5f);
            } else {
                i8 = 0;
            }
            this.f24207r.setBounds(0, i8, getWidth(), this.f24207r.getIntrinsicHeight() + i8);
            this.f24207r.draw(canvas);
        }
    }

    /* renamed from: e */
    public final void m10132e() {
        removeCallbacks(this.f24198K);
        removeCallbacks(this.f24199L);
        ViewPropertyAnimator viewPropertyAnimator = this.f24196I;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // p394t1.InterfaceC10954m
    /* renamed from: f */
    public final void mo10133f(ViewGroup viewGroup, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        mo10130b(viewGroup, i8, i9, i10, i11, i12);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    /* renamed from: g */
    public final void m10134g(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f24185O);
        this.f24202m = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f24207r = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f24195H = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C10439d(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C10439d(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f24205p;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f24200M.m1605b();
    }

    public CharSequence getTitle() {
        m10138k();
        return ((C10438c1) this.f24206q).f44423a.getTitle();
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: i */
    public final boolean mo10136i(View view, View view2, int i8, int i9) {
        return i9 == 0 && onStartNestedScroll(view, view2, i8);
    }

    /* renamed from: j */
    public final void m10137j(int i8) {
        m10138k();
        if (i8 == 2) {
            ((C10438c1) this.f24206q).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i8 == 5) {
            ((C10438c1) this.f24206q).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i8 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    /* renamed from: k */
    public final void m10138k() {
        InterfaceC10461k0 wrapper;
        if (this.f24204o == null) {
            this.f24204o = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f24205p = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof InterfaceC10461k0) {
                wrapper = (InterfaceC10461k0) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.f24206q = wrapper;
        }
    }

    /* renamed from: l */
    public final void m10139l(MenuC10317m menuC10317m, InterfaceC10328x interfaceC10328x) {
        m10138k();
        C10438c1 c10438c1 = (C10438c1) this.f24206q;
        C10457j c10457j = c10438c1.f44435m;
        Toolbar toolbar = c10438c1.f44423a;
        if (c10457j == null) {
            c10438c1.f44435m = new C10457j(toolbar.getContext());
        }
        C10457j c10457j2 = c10438c1.f44435m;
        c10457j2.f44495q = interfaceC10328x;
        if (menuC10317m == null && toolbar.f24271m == null) {
            return;
        }
        toolbar.m10156f();
        MenuC10317m menuC10317m2 = toolbar.f24271m.f24216B;
        if (menuC10317m2 == menuC10317m) {
            return;
        }
        if (menuC10317m2 != null) {
            menuC10317m2.m16506r(toolbar.f24264W);
            menuC10317m2.m16506r(toolbar.f24265a0);
        }
        if (toolbar.f24265a0 == null) {
            toolbar.f24265a0 = new C10425X0(toolbar);
        }
        c10457j2.f44484C = true;
        if (menuC10317m != null) {
            menuC10317m.m16498b(c10457j2, toolbar.f24280v);
            menuC10317m.m16498b(toolbar.f24265a0, toolbar.f24280v);
        } else {
            c10457j2.mo16493h(toolbar.f24280v, null);
            toolbar.f24265a0.mo16493h(toolbar.f24280v, null);
            c10457j2.mo16424b();
            toolbar.f24265a0.mo16424b();
        }
        toolbar.f24271m.setPopupTheme(toolbar.f24281w);
        toolbar.f24271m.setPresenter(c10457j2);
        toolbar.f24264W = c10457j2;
        toolbar.m10166t();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m10138k();
        C10955m0 m17875c = C10955m0.m17875c(this, windowInsets);
        C10951k0 c10951k0 = m17875c.f46590a;
        boolean m10128d = m10128d(this.f24205p, new Rect(c10951k0.mo17842k().f43290a, c10951k0.mo17842k().f43291b, c10951k0.mo17842k().f43292c, c10951k0.mo17842k().f43293d), false);
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        Rect rect = this.f24214y;
        AbstractC10906B.m17738b(this, m17875c, rect);
        C10955m0 mo17843m = c10951k0.mo17843m(rect.left, rect.top, rect.right, rect.bottom);
        this.f24190C = mo17843m;
        boolean z8 = true;
        if (!this.f24191D.equals(mo17843m)) {
            this.f24191D = this.f24190C;
            m10128d = true;
        }
        Rect rect2 = this.f24215z;
        if (rect2.equals(rect)) {
            z8 = m10128d;
        } else {
            rect2.set(rect);
        }
        if (z8) {
            requestLayout();
        }
        return c10951k0.mo17860a().f46590a.mo17852c().f46590a.mo17851b().m17876b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m10134g(getContext());
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        AbstractC10974z.m17896c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m10132e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C10439d c10439d = (C10439d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = ((ViewGroup.MarginLayoutParams) c10439d).leftMargin + paddingLeft;
                int i14 = ((ViewGroup.MarginLayoutParams) c10439d).topMargin + paddingTop;
                childAt.layout(i13, i14, measuredWidth + i13, measuredHeight + i14);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x010c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i8, int i9) {
        int measuredHeight;
        m10138k();
        measureChildWithMargins(this.f24205p, i8, 0, i9, 0);
        C10439d c10439d = (C10439d) this.f24205p.getLayoutParams();
        int max = Math.max(0, this.f24205p.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c10439d).leftMargin + ((ViewGroup.MarginLayoutParams) c10439d).rightMargin);
        int max2 = Math.max(0, this.f24205p.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10439d).topMargin + ((ViewGroup.MarginLayoutParams) c10439d).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f24205p.getMeasuredState());
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        boolean z8 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z8) {
            measuredHeight = this.f24202m;
            if (this.f24209t && this.f24205p.getTabContainer() != null) {
                measuredHeight += this.f24202m;
            }
        } else {
            measuredHeight = this.f24205p.getVisibility() != 8 ? this.f24205p.getMeasuredHeight() : 0;
        }
        Rect rect = this.f24214y;
        Rect rect2 = this.f24188A;
        rect2.set(rect);
        this.f24192E = this.f24190C;
        if (!this.f24208s && !z8) {
            C10442e c10442e = this.f24201N;
            C10955m0 c10955m0 = f24186P;
            Rect rect3 = this.f24189B;
            AbstractC10906B.m17738b(c10442e, c10955m0, rect3);
            if (!rect3.equals(f24187Q)) {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f24192E = this.f24192E.f46590a.mo17843m(0, measuredHeight, 0, 0);
                m10128d(this.f24204o, rect2, true);
                if (!this.f24193F.equals(this.f24192E)) {
                    C10955m0 c10955m02 = this.f24192E;
                    this.f24193F = c10955m02;
                    ContentFrameLayout contentFrameLayout = this.f24204o;
                    WindowInsets m17876b = c10955m02.m17876b();
                    if (m17876b != null) {
                        WindowInsets m17894a = AbstractC10974z.m17894a(contentFrameLayout, m17876b);
                        if (!m17894a.equals(m17876b)) {
                            C10955m0.m17875c(contentFrameLayout, m17894a);
                        }
                    }
                }
                measureChildWithMargins(this.f24204o, i8, 0, i9, 0);
                C10439d c10439d2 = (C10439d) this.f24204o.getLayoutParams();
                int max3 = Math.max(max, this.f24204o.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c10439d2).leftMargin + ((ViewGroup.MarginLayoutParams) c10439d2).rightMargin);
                int max4 = Math.max(max2, this.f24204o.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10439d2).topMargin + ((ViewGroup.MarginLayoutParams) c10439d2).bottomMargin);
                int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f24204o.getMeasuredState());
                setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i8, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i9, combineMeasuredStates2 << 16));
            }
        }
        C10110b m16171b = C10110b.m16171b(this.f24192E.f46590a.mo17842k().f43290a, this.f24192E.f46590a.mo17842k().f43291b + measuredHeight, this.f24192E.f46590a.mo17842k().f43292c, this.f24192E.f46590a.mo17842k().f43293d);
        C10955m0 c10955m03 = this.f24192E;
        int i10 = Build.VERSION.SDK_INT;
        AbstractC10939e0 c10937d0 = i10 >= 30 ? new C10937d0(c10955m03) : i10 >= 29 ? new C10933b0(c10955m03) : new C10931a0(c10955m03);
        c10937d0.mo17799g(m16171b);
        this.f24192E = c10937d0.mo17797b();
        m10128d(this.f24204o, rect2, true);
        if (!this.f24193F.equals(this.f24192E)) {
        }
        measureChildWithMargins(this.f24204o, i8, 0, i9, 0);
        C10439d c10439d22 = (C10439d) this.f24204o.getLayoutParams();
        int max32 = Math.max(max, this.f24204o.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c10439d22).leftMargin + ((ViewGroup.MarginLayoutParams) c10439d22).rightMargin);
        int max42 = Math.max(max2, this.f24204o.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10439d22).topMargin + ((ViewGroup.MarginLayoutParams) c10439d22).bottomMargin);
        int combineMeasuredStates22 = View.combineMeasuredStates(combineMeasuredStates, this.f24204o.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max32, getSuggestedMinimumWidth()), i8, combineMeasuredStates22), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max42, getSuggestedMinimumHeight()), i9, combineMeasuredStates22 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f8, float f9, boolean z8) {
        if (!this.f24210u || !z8) {
            return false;
        }
        this.f24195H.fling(0, 0, 0, (int) f9, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f24195H.getFinalY() > this.f24205p.getHeight()) {
            m10132e();
            this.f24199L.run();
        } else {
            m10132e();
            this.f24198K.run();
        }
        this.f24211v = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f8, float f9) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i8, int i9, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i8, int i9, int i10, int i11) {
        int i12 = this.f24212w + i9;
        this.f24212w = i12;
        setActionBarHideOffset(i12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i8) {
        C8856D c8856d;
        C10238j c10238j;
        this.f24200M.f2589a = i8;
        this.f24212w = getActionBarHideOffset();
        m10132e();
        InterfaceC10436c interfaceC10436c = this.f24194G;
        if (interfaceC10436c == null || (c10238j = (c8856d = (C8856D) interfaceC10436c).f37023s) == null) {
            return;
        }
        c10238j.m16348a();
        c8856d.f37023s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i8) {
        if ((i8 & 2) == 0 || this.f24205p.getVisibility() != 0) {
            return false;
        }
        return this.f24210u;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f24210u || this.f24211v) {
            return;
        }
        if (this.f24212w <= this.f24205p.getHeight()) {
            m10132e();
            postDelayed(this.f24198K, 600L);
        } else {
            m10132e();
            postDelayed(this.f24199L, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i8) {
        super.onWindowSystemUiVisibilityChanged(i8);
        m10138k();
        int i9 = this.f24213x ^ i8;
        this.f24213x = i8;
        boolean z8 = (i8 & 4) == 0;
        boolean z9 = (i8 & 256) != 0;
        InterfaceC10436c interfaceC10436c = this.f24194G;
        if (interfaceC10436c != null) {
            C8856D c8856d = (C8856D) interfaceC10436c;
            c8856d.f37019o = !z9;
            if (z8 || !z9) {
                if (c8856d.f37020p) {
                    c8856d.f37020p = false;
                    c8856d.m14695c0(true);
                }
            } else if (!c8856d.f37020p) {
                c8856d.f37020p = true;
                c8856d.m14695c0(true);
            }
        }
        if ((i9 & 256) == 0 || this.f24194G == null) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        AbstractC10974z.m17896c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i8) {
        super.onWindowVisibilityChanged(i8);
        this.f24203n = i8;
        InterfaceC10436c interfaceC10436c = this.f24194G;
        if (interfaceC10436c != null) {
            ((C8856D) interfaceC10436c).f37018n = i8;
        }
    }

    public void setActionBarHideOffset(int i8) {
        m10132e();
        this.f24205p.setTranslationY(-Math.max(0, Math.min(i8, this.f24205p.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC10436c interfaceC10436c) {
        this.f24194G = interfaceC10436c;
        if (getWindowToken() != null) {
            ((C8856D) this.f24194G).f37018n = this.f24203n;
            int i8 = this.f24213x;
            if (i8 != 0) {
                onWindowSystemUiVisibilityChanged(i8);
                WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                AbstractC10974z.m17896c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z8) {
        this.f24209t = z8;
    }

    public void setHideOnContentScrollEnabled(boolean z8) {
        if (z8 != this.f24210u) {
            this.f24210u = z8;
            if (z8) {
                return;
            }
            m10132e();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i8) {
        m10138k();
        C10438c1 c10438c1 = (C10438c1) this.f24206q;
        c10438c1.f44426d = i8 != 0 ? AbstractC6537b.m11485D(c10438c1.f44423a.getContext(), i8) : null;
        c10438c1.m16730c();
    }

    public void setLogo(int i8) {
        m10138k();
        C10438c1 c10438c1 = (C10438c1) this.f24206q;
        c10438c1.f44427e = i8 != 0 ? AbstractC6537b.m11485D(c10438c1.f44423a.getContext(), i8) : null;
        c10438c1.m16730c();
    }

    public void setOverlayMode(boolean z8) {
        this.f24208s = z8;
    }

    public void setShowingForActionMode(boolean z8) {
    }

    public void setUiOptions(int i8) {
    }

    @Override // p358p.InterfaceC10458j0
    public void setWindowCallback(Window.Callback callback) {
        m10138k();
        ((C10438c1) this.f24206q).f44433k = callback;
    }

    @Override // p358p.InterfaceC10458j0
    public void setWindowTitle(CharSequence charSequence) {
        m10138k();
        C10438c1 c10438c1 = (C10438c1) this.f24206q;
        if (c10438c1.f44429g) {
            return;
        }
        c10438c1.f44430h = charSequence;
        if ((c10438c1.f44424b & 8) != 0) {
            Toolbar toolbar = c10438c1.f44423a;
            toolbar.setTitle(charSequence);
            if (c10438c1.f44429g) {
                AbstractC10914J.m17775i(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C10439d(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m10138k();
        C10438c1 c10438c1 = (C10438c1) this.f24206q;
        c10438c1.f44426d = drawable;
        c10438c1.m16730c();
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: h */
    public final void mo10135h(int i8, int i9, int i10, int[] iArr) {
    }
}
