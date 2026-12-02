package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p037E2.RunnableC0732n;
import p071I1.C1667E;
import p247c4.C6491A;
import p248c5.AbstractC6537b;
import p294i.AbstractC7721a;
import p303j.ViewOnClickListenerC8857a;
import p335m2.C10127h;
import p341n.C10236h;
import p349o.C10319o;
import p349o.MenuC10317m;
import p358p.AbstractC10423W0;
import p358p.AbstractC10462k1;
import p358p.C10408O0;
import p358p.C10421V0;
import p358p.C10425X0;
import p358p.C10427Y0;
import p358p.C10432a1;
import p358p.C10434b0;
import p358p.C10438c1;
import p358p.C10457j;
import p358p.C10487x;
import p358p.C10489y;
import p358p.InterfaceC10429Z0;
import p358p.InterfaceC10461k0;
import p358p.RunnableC10419U0;
import p358p.ViewOnClickListenerC10435b1;
import p394t1.AbstractC10914J;

/* loaded from: classes3.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A */
    public final int f24242A;

    /* renamed from: B */
    public int f24243B;

    /* renamed from: C */
    public int f24244C;

    /* renamed from: D */
    public int f24245D;

    /* renamed from: E */
    public int f24246E;

    /* renamed from: F */
    public C10408O0 f24247F;

    /* renamed from: G */
    public int f24248G;

    /* renamed from: H */
    public int f24249H;

    /* renamed from: I */
    public final int f24250I;

    /* renamed from: J */
    public CharSequence f24251J;

    /* renamed from: K */
    public CharSequence f24252K;

    /* renamed from: L */
    public ColorStateList f24253L;

    /* renamed from: M */
    public ColorStateList f24254M;

    /* renamed from: N */
    public boolean f24255N;

    /* renamed from: O */
    public boolean f24256O;

    /* renamed from: P */
    public final ArrayList f24257P;

    /* renamed from: Q */
    public final ArrayList f24258Q;

    /* renamed from: R */
    public final int[] f24259R;

    /* renamed from: S */
    public final C6491A f24260S;

    /* renamed from: T */
    public ArrayList f24261T;

    /* renamed from: U */
    public final C10421V0 f24262U;

    /* renamed from: V */
    public C10438c1 f24263V;

    /* renamed from: W */
    public C10457j f24264W;

    /* renamed from: a0 */
    public C10425X0 f24265a0;

    /* renamed from: b0 */
    public boolean f24266b0;

    /* renamed from: c0 */
    public OnBackInvokedCallback f24267c0;

    /* renamed from: d0 */
    public OnBackInvokedDispatcher f24268d0;

    /* renamed from: e0 */
    public boolean f24269e0;

    /* renamed from: f0 */
    public final RunnableC0732n f24270f0;

    /* renamed from: m */
    public ActionMenuView f24271m;

    /* renamed from: n */
    public C10434b0 f24272n;

    /* renamed from: o */
    public C10434b0 f24273o;

    /* renamed from: p */
    public C10487x f24274p;

    /* renamed from: q */
    public C10489y f24275q;

    /* renamed from: r */
    public final Drawable f24276r;

    /* renamed from: s */
    public final CharSequence f24277s;

    /* renamed from: t */
    public C10487x f24278t;

    /* renamed from: u */
    public View f24279u;

    /* renamed from: v */
    public Context f24280v;

    /* renamed from: w */
    public int f24281w;

    /* renamed from: x */
    public int f24282x;

    /* renamed from: y */
    public int f24283y;

    /* renamed from: z */
    public final int f24284z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f24250I = 8388627;
        this.f24257P = new ArrayList();
        this.f24258Q = new ArrayList();
        this.f24259R = new int[2];
        this.f24260S = new C6491A(new RunnableC10419U0(this, 1));
        this.f24261T = new ArrayList();
        this.f24262U = new C10421V0(this);
        this.f24270f0 = new RunnableC0732n(18, this);
        Context context2 = getContext();
        int[] iArr = AbstractC7721a.f31589w;
        C10127h m16219C = C10127h.m16219C(context2, attributeSet, iArr, R.attr.toolbarStyle);
        AbstractC10914J.m17773g(this, context, iArr, attributeSet, (TypedArray) m16219C.f43375o, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) m16219C.f43375o;
        this.f24282x = typedArray.getResourceId(28, 0);
        this.f24283y = typedArray.getResourceId(19, 0);
        this.f24250I = typedArray.getInteger(0, 8388627);
        this.f24284z = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f24246E = dimensionPixelOffset;
        this.f24245D = dimensionPixelOffset;
        this.f24244C = dimensionPixelOffset;
        this.f24243B = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f24243B = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f24244C = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f24245D = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f24246E = dimensionPixelOffset5;
        }
        this.f24242A = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        m10154d();
        C10408O0 c10408o0 = this.f24247F;
        c10408o0.f44368h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c10408o0.f44365e = dimensionPixelSize;
            c10408o0.f44361a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c10408o0.f44366f = dimensionPixelSize2;
            c10408o0.f44362b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c10408o0.m16690a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f24248G = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f24249H = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f24276r = m16219C.m16244w(4);
        this.f24277s = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f24280v = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable m16244w = m16219C.m16244w(16);
        if (m16244w != null) {
            setNavigationIcon(m16244w);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable m16244w2 = m16219C.m16244w(11);
        if (m16244w2 != null) {
            setLogo(m16244w2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(m16219C.m16243v(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(m16219C.m16243v(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        m16219C.m16223D();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i8 = 0; i8 < menu.size(); i8++) {
            arrayList.add(menu.getItem(i8));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C10236h(getContext());
    }

    /* renamed from: h */
    public static C10427Y0 m10147h() {
        C10427Y0 c10427y0 = new C10427Y0(-2, -2);
        c10427y0.f44406b = 0;
        c10427y0.f44405a = 8388627;
        return c10427y0;
    }

    /* renamed from: i */
    public static C10427Y0 m10148i(ViewGroup.LayoutParams layoutParams) {
        boolean z8 = layoutParams instanceof C10427Y0;
        if (z8) {
            C10427Y0 c10427y0 = (C10427Y0) layoutParams;
            C10427Y0 c10427y02 = new C10427Y0(c10427y0);
            c10427y02.f44406b = 0;
            c10427y02.f44406b = c10427y0.f44406b;
            return c10427y02;
        }
        if (z8) {
            C10427Y0 c10427y03 = new C10427Y0((C10427Y0) layoutParams);
            c10427y03.f44406b = 0;
            return c10427y03;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C10427Y0 c10427y04 = new C10427Y0(layoutParams);
            c10427y04.f44406b = 0;
            return c10427y04;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C10427Y0 c10427y05 = new C10427Y0(marginLayoutParams);
        c10427y05.f44406b = 0;
        ((ViewGroup.MarginLayoutParams) c10427y05).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c10427y05).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c10427y05).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c10427y05).bottomMargin = marginLayoutParams.bottomMargin;
        return c10427y05;
    }

    /* renamed from: k */
    public static int m10149k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* renamed from: l */
    public static int m10150l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    public final void m10151a(int i8, ArrayList arrayList) {
        boolean z8 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i8, getLayoutDirection());
        arrayList.clear();
        if (!z8) {
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                C10427Y0 c10427y0 = (C10427Y0) childAt.getLayoutParams();
                if (c10427y0.f44406b == 0 && m10165s(childAt)) {
                    int i10 = c10427y0.f44405a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i10, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            View childAt2 = getChildAt(i11);
            C10427Y0 c10427y02 = (C10427Y0) childAt2.getLayoutParams();
            if (c10427y02.f44406b == 0 && m10165s(childAt2)) {
                int i12 = c10427y02.f44405a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i12, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m10152b(View view, boolean z8) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C10427Y0 m10147h = layoutParams == null ? m10147h() : !checkLayoutParams(layoutParams) ? m10148i(layoutParams) : (C10427Y0) layoutParams;
        m10147h.f44406b = 1;
        if (!z8 || this.f24279u == null) {
            addView(view, m10147h);
        } else {
            view.setLayoutParams(m10147h);
            this.f24258Q.add(view);
        }
    }

    /* renamed from: c */
    public final void m10153c() {
        if (this.f24278t == null) {
            C10487x c10487x = new C10487x(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f24278t = c10487x;
            c10487x.setImageDrawable(this.f24276r);
            this.f24278t.setContentDescription(this.f24277s);
            C10427Y0 m10147h = m10147h();
            m10147h.f44405a = (this.f24284z & 112) | 8388611;
            m10147h.f44406b = 2;
            this.f24278t.setLayoutParams(m10147h);
            this.f24278t.setOnClickListener(new ViewOnClickListenerC8857a(2, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C10427Y0);
    }

    /* renamed from: d */
    public final void m10154d() {
        if (this.f24247F == null) {
            C10408O0 c10408o0 = new C10408O0();
            c10408o0.f44361a = 0;
            c10408o0.f44362b = 0;
            c10408o0.f44363c = Integer.MIN_VALUE;
            c10408o0.f44364d = Integer.MIN_VALUE;
            c10408o0.f44365e = 0;
            c10408o0.f44366f = 0;
            c10408o0.f44367g = false;
            c10408o0.f44368h = false;
            this.f24247F = c10408o0;
        }
    }

    /* renamed from: e */
    public final void m10155e() {
        m10156f();
        ActionMenuView actionMenuView = this.f24271m;
        if (actionMenuView.f24216B == null) {
            MenuC10317m menuC10317m = (MenuC10317m) actionMenuView.getMenu();
            if (this.f24265a0 == null) {
                this.f24265a0 = new C10425X0(this);
            }
            this.f24271m.setExpandedActionViewsExclusive(true);
            menuC10317m.m16498b(this.f24265a0, this.f24280v);
            m10166t();
        }
    }

    /* renamed from: f */
    public final void m10156f() {
        if (this.f24271m == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f24271m = actionMenuView;
            actionMenuView.setPopupTheme(this.f24281w);
            this.f24271m.setOnMenuItemClickListener(this.f24262U);
            ActionMenuView actionMenuView2 = this.f24271m;
            C10421V0 c10421v0 = new C10421V0(this);
            actionMenuView2.getClass();
            actionMenuView2.f24221G = c10421v0;
            C10427Y0 m10147h = m10147h();
            m10147h.f44405a = (this.f24284z & 112) | 8388613;
            this.f24271m.setLayoutParams(m10147h);
            m10152b(this.f24271m, false);
        }
    }

    /* renamed from: g */
    public final void m10157g() {
        if (this.f24274p == null) {
            this.f24274p = new C10487x(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            C10427Y0 m10147h = m10147h();
            m10147h.f44405a = (this.f24284z & 112) | 8388611;
            this.f24274p.setLayoutParams(m10147h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m10147h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m10148i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C10487x c10487x = this.f24278t;
        if (c10487x != null) {
            return c10487x.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C10487x c10487x = this.f24278t;
        if (c10487x != null) {
            return c10487x.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C10408O0 c10408o0 = this.f24247F;
        if (c10408o0 != null) {
            return c10408o0.f44367g ? c10408o0.f44361a : c10408o0.f44362b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i8 = this.f24249H;
        return i8 != Integer.MIN_VALUE ? i8 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C10408O0 c10408o0 = this.f24247F;
        if (c10408o0 != null) {
            return c10408o0.f44361a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C10408O0 c10408o0 = this.f24247F;
        if (c10408o0 != null) {
            return c10408o0.f44362b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C10408O0 c10408o0 = this.f24247F;
        if (c10408o0 != null) {
            return c10408o0.f44367g ? c10408o0.f44362b : c10408o0.f44361a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i8 = this.f24248G;
        return i8 != Integer.MIN_VALUE ? i8 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC10317m menuC10317m;
        ActionMenuView actionMenuView = this.f24271m;
        return (actionMenuView == null || (menuC10317m = actionMenuView.f24216B) == null || !menuC10317m.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f24249H, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f24248G, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C10489y c10489y = this.f24275q;
        if (c10489y != null) {
            return c10489y.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C10489y c10489y = this.f24275q;
        if (c10489y != null) {
            return c10489y.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m10155e();
        return this.f24271m.getMenu();
    }

    public View getNavButtonView() {
        return this.f24274p;
    }

    public CharSequence getNavigationContentDescription() {
        C10487x c10487x = this.f24274p;
        if (c10487x != null) {
            return c10487x.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C10487x c10487x = this.f24274p;
        if (c10487x != null) {
            return c10487x.getDrawable();
        }
        return null;
    }

    public C10457j getOuterActionMenuPresenter() {
        return this.f24264W;
    }

    public Drawable getOverflowIcon() {
        m10155e();
        return this.f24271m.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f24280v;
    }

    public int getPopupTheme() {
        return this.f24281w;
    }

    public CharSequence getSubtitle() {
        return this.f24252K;
    }

    public final TextView getSubtitleTextView() {
        return this.f24273o;
    }

    public CharSequence getTitle() {
        return this.f24251J;
    }

    public int getTitleMarginBottom() {
        return this.f24246E;
    }

    public int getTitleMarginEnd() {
        return this.f24244C;
    }

    public int getTitleMarginStart() {
        return this.f24243B;
    }

    public int getTitleMarginTop() {
        return this.f24245D;
    }

    public final TextView getTitleTextView() {
        return this.f24272n;
    }

    public InterfaceC10461k0 getWrapper() {
        Drawable drawable;
        if (this.f24263V == null) {
            C10438c1 c10438c1 = new C10438c1();
            c10438c1.f44436n = 0;
            c10438c1.f44423a = this;
            c10438c1.f44430h = getTitle();
            c10438c1.f44431i = getSubtitle();
            c10438c1.f44429g = c10438c1.f44430h != null;
            c10438c1.f44428f = getNavigationIcon();
            C10127h m16219C = C10127h.m16219C(getContext(), null, AbstractC7721a.f31567a, R.attr.actionBarStyle);
            c10438c1.f44437o = m16219C.m16244w(15);
            TypedArray typedArray = (TypedArray) m16219C.f43375o;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                c10438c1.f44429g = true;
                c10438c1.f44430h = text;
                if ((c10438c1.f44424b & 8) != 0) {
                    Toolbar toolbar = c10438c1.f44423a;
                    toolbar.setTitle(text);
                    if (c10438c1.f44429g) {
                        AbstractC10914J.m17775i(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                c10438c1.f44431i = text2;
                if ((c10438c1.f44424b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable m16244w = m16219C.m16244w(20);
            if (m16244w != null) {
                c10438c1.f44427e = m16244w;
                c10438c1.m16730c();
            }
            Drawable m16244w2 = m16219C.m16244w(17);
            if (m16244w2 != null) {
                c10438c1.f44426d = m16244w2;
                c10438c1.m16730c();
            }
            if (c10438c1.f44428f == null && (drawable = c10438c1.f44437o) != null) {
                c10438c1.f44428f = drawable;
                int i8 = c10438c1.f44424b & 4;
                Toolbar toolbar2 = c10438c1.f44423a;
                if (i8 != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            c10438c1.m16728a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = c10438c1.f44425c;
                if (view != null && (c10438c1.f44424b & 16) != 0) {
                    removeView(view);
                }
                c10438c1.f44425c = inflate;
                if (inflate != null && (c10438c1.f44424b & 16) != 0) {
                    addView(inflate);
                }
                c10438c1.m16728a(c10438c1.f44424b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                m10154d();
                this.f24247F.m16690a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f24282x = resourceId2;
                C10434b0 c10434b0 = this.f24272n;
                if (c10434b0 != null) {
                    c10434b0.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f24283y = resourceId3;
                C10434b0 c10434b02 = this.f24273o;
                if (c10434b02 != null) {
                    c10434b02.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            m16219C.m16223D();
            if (R.string.abc_action_bar_up_description != c10438c1.f44436n) {
                c10438c1.f44436n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i9 = c10438c1.f44436n;
                    c10438c1.f44432j = i9 != 0 ? getContext().getString(i9) : null;
                    c10438c1.m16729b();
                }
            }
            c10438c1.f44432j = getNavigationContentDescription();
            setNavigationOnClickListener(new ViewOnClickListenerC10435b1(c10438c1));
            this.f24263V = c10438c1;
        }
        return this.f24263V;
    }

    /* renamed from: j */
    public final int m10158j(View view, int i8) {
        C10427Y0 c10427y0 = (C10427Y0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i8 > 0 ? (measuredHeight - i8) / 2 : 0;
        int i10 = c10427y0.f44405a & 112;
        if (i10 != 16 && i10 != 48 && i10 != 80) {
            i10 = this.f24250I & 112;
        }
        if (i10 == 48) {
            return getPaddingTop() - i9;
        }
        if (i10 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c10427y0).bottomMargin) - i9;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i11 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) c10427y0).topMargin;
        if (i11 < i12) {
            i11 = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - i11) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) c10427y0).bottomMargin;
            if (i13 < i14) {
                i11 = Math.max(0, i11 - (i14 - i13));
            }
        }
        return paddingTop + i11;
    }

    /* renamed from: m */
    public final void m10159m() {
        ArrayList arrayList = this.f24261T;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f24260S.f26215o).iterator();
        while (it.hasNext()) {
            ((C1667E) it.next()).f5845a.m3650k();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f24261T = currentMenuItems2;
    }

    /* renamed from: n */
    public final boolean m10160n(View view) {
        return view.getParent() == this || this.f24258Q.contains(view);
    }

    /* renamed from: o */
    public final int m10161o(View view, int i8, int i9, int[] iArr) {
        C10427Y0 c10427y0 = (C10427Y0) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) c10427y0).leftMargin - iArr[0];
        int max = Math.max(0, i10) + i8;
        iArr[0] = Math.max(0, -i10);
        int m10158j = m10158j(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, m10158j, max + measuredWidth, view.getMeasuredHeight() + m10158j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c10427y0).rightMargin + max;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m10166t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f24270f0);
        m10166t();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f24256O = false;
        }
        if (!this.f24256O) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f24256O = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f24256O = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x028f A[LOOP:0: B:39:0x028d->B:40:0x028f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a7 A[LOOP:1: B:43:0x02a5->B:44:0x02a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02c7 A[LOOP:2: B:47:0x02c5->B:48:0x02c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0317 A[LOOP:3: B:56:0x0315->B:57:0x0317, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0218  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        int max;
        boolean m10165s;
        boolean m10165s2;
        boolean z9;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int size;
        int i20;
        int i21;
        int size2;
        int i22;
        int size3;
        int i23;
        int i24;
        int i25;
        int size4;
        boolean z10 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.f24259R;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        int minimumHeight = getMinimumHeight();
        int min = minimumHeight >= 0 ? Math.min(minimumHeight, i11 - i9) : 0;
        if (!m10165s(this.f24274p)) {
            i12 = paddingLeft;
        } else {
            if (z10) {
                i13 = m10162p(this.f24274p, i26, min, iArr);
                i12 = paddingLeft;
                if (m10165s(this.f24278t)) {
                    if (z10) {
                        i13 = m10162p(this.f24278t, i13, min, iArr);
                    } else {
                        i12 = m10161o(this.f24278t, i12, min, iArr);
                    }
                }
                if (m10165s(this.f24271m)) {
                    if (z10) {
                        i12 = m10161o(this.f24271m, i12, min, iArr);
                    } else {
                        i13 = m10162p(this.f24271m, i13, min, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i12);
                iArr[1] = Math.max(0, currentContentInsetRight - (i26 - i13));
                max = Math.max(i12, currentContentInsetLeft);
                int min2 = Math.min(i13, i26 - currentContentInsetRight);
                if (m10165s(this.f24279u)) {
                    if (z10) {
                        min2 = m10162p(this.f24279u, min2, min, iArr);
                    } else {
                        max = m10161o(this.f24279u, max, min, iArr);
                    }
                }
                if (m10165s(this.f24275q)) {
                    if (z10) {
                        min2 = m10162p(this.f24275q, min2, min, iArr);
                    } else {
                        max = m10161o(this.f24275q, max, min, iArr);
                    }
                }
                m10165s = m10165s(this.f24272n);
                m10165s2 = m10165s(this.f24273o);
                if (m10165s) {
                    z9 = z10;
                    i14 = 0;
                } else {
                    C10427Y0 c10427y0 = (C10427Y0) this.f24272n.getLayoutParams();
                    z9 = z10;
                    i14 = this.f24272n.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10427y0).topMargin + ((ViewGroup.MarginLayoutParams) c10427y0).bottomMargin;
                }
                if (!m10165s2) {
                    C10427Y0 c10427y02 = (C10427Y0) this.f24273o.getLayoutParams();
                    i14 = this.f24273o.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10427y02).topMargin + ((ViewGroup.MarginLayoutParams) c10427y02).bottomMargin + i14;
                }
                if (!m10165s || m10165s2) {
                    C10434b0 c10434b0 = !m10165s ? this.f24272n : this.f24273o;
                    C10434b0 c10434b02 = !m10165s2 ? this.f24273o : this.f24272n;
                    C10427Y0 c10427y03 = (C10427Y0) c10434b0.getLayoutParams();
                    C10427Y0 c10427y04 = (C10427Y0) c10434b02.getLayoutParams();
                    int i27 = i14;
                    boolean z11 = (!m10165s && this.f24272n.getMeasuredWidth() > 0) || (m10165s2 && this.f24273o.getMeasuredWidth() > 0);
                    i15 = this.f24250I & 112;
                    int i28 = max;
                    if (i15 != 48) {
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c10427y03).topMargin + this.f24245D;
                    } else if (i15 != 80) {
                        int i29 = (((height - paddingTop2) - paddingBottom) - i27) / 2;
                        int i30 = ((ViewGroup.MarginLayoutParams) c10427y03).topMargin + this.f24245D;
                        if (i29 < i30) {
                            i29 = i30;
                        } else {
                            int i31 = (((height - paddingBottom) - i27) - i29) - paddingTop2;
                            int i32 = ((ViewGroup.MarginLayoutParams) c10427y03).bottomMargin;
                            int i33 = this.f24246E;
                            if (i31 < i32 + i33) {
                                i29 = Math.max(0, i29 - ((((ViewGroup.MarginLayoutParams) c10427y04).bottomMargin + i33) - i31));
                            }
                        }
                        paddingTop = paddingTop2 + i29;
                    } else {
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c10427y04).bottomMargin) - this.f24246E) - i27;
                    }
                    if (z9) {
                        int i34 = (z11 ? this.f24243B : 0) - iArr[0];
                        max = Math.max(0, i34) + i28;
                        iArr[0] = Math.max(0, -i34);
                        if (m10165s) {
                            C10427Y0 c10427y05 = (C10427Y0) this.f24272n.getLayoutParams();
                            int measuredWidth = this.f24272n.getMeasuredWidth() + max;
                            int measuredHeight = this.f24272n.getMeasuredHeight() + paddingTop;
                            this.f24272n.layout(max, paddingTop, measuredWidth, measuredHeight);
                            i16 = measuredWidth + this.f24244C;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) c10427y05).bottomMargin;
                        } else {
                            i16 = max;
                        }
                        if (m10165s2) {
                            int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C10427Y0) this.f24273o.getLayoutParams())).topMargin;
                            int measuredWidth2 = this.f24273o.getMeasuredWidth() + max;
                            this.f24273o.layout(max, i35, measuredWidth2, this.f24273o.getMeasuredHeight() + i35);
                            i17 = measuredWidth2 + this.f24244C;
                        } else {
                            i17 = max;
                        }
                        if (z11) {
                            max = Math.max(i16, i17);
                        }
                    } else {
                        int i36 = (z11 ? this.f24243B : 0) - iArr[1];
                        min2 -= Math.max(0, i36);
                        iArr[1] = Math.max(0, -i36);
                        if (m10165s) {
                            C10427Y0 c10427y06 = (C10427Y0) this.f24272n.getLayoutParams();
                            int measuredWidth3 = min2 - this.f24272n.getMeasuredWidth();
                            int measuredHeight2 = this.f24272n.getMeasuredHeight() + paddingTop;
                            this.f24272n.layout(measuredWidth3, paddingTop, min2, measuredHeight2);
                            i18 = measuredWidth3 - this.f24244C;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c10427y06).bottomMargin;
                        } else {
                            i18 = min2;
                        }
                        if (m10165s2) {
                            int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C10427Y0) this.f24273o.getLayoutParams())).topMargin;
                            this.f24273o.layout(min2 - this.f24273o.getMeasuredWidth(), i37, min2, this.f24273o.getMeasuredHeight() + i37);
                            i19 = min2 - this.f24244C;
                        } else {
                            i19 = min2;
                        }
                        if (z11) {
                            min2 = Math.min(i18, i19);
                        }
                        max = i28;
                    }
                }
                ArrayList arrayList = this.f24257P;
                m10151a(3, arrayList);
                size = arrayList.size();
                i20 = max;
                for (i21 = 0; i21 < size; i21++) {
                    i20 = m10161o((View) arrayList.get(i21), i20, min, iArr);
                }
                m10151a(5, arrayList);
                size2 = arrayList.size();
                for (i22 = 0; i22 < size2; i22++) {
                    min2 = m10162p((View) arrayList.get(i22), min2, min, iArr);
                }
                m10151a(1, arrayList);
                int i38 = iArr[0];
                int i39 = iArr[1];
                size3 = arrayList.size();
                int i40 = i39;
                int i41 = i38;
                i23 = 0;
                int i42 = 0;
                while (i23 < size3) {
                    View view = (View) arrayList.get(i23);
                    C10427Y0 c10427y07 = (C10427Y0) view.getLayoutParams();
                    int i43 = i23;
                    int i44 = ((ViewGroup.MarginLayoutParams) c10427y07).leftMargin - i41;
                    int i45 = ((ViewGroup.MarginLayoutParams) c10427y07).rightMargin - i40;
                    int max2 = Math.max(0, i44);
                    int max3 = Math.max(0, i45);
                    int max4 = Math.max(0, -i44);
                    int max5 = Math.max(0, -i45);
                    i42 += view.getMeasuredWidth() + max2 + max3;
                    i40 = max5;
                    i41 = max4;
                    i23 = i43 + 1;
                }
                i25 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i42 / 2);
                int i46 = i42 + i25;
                if (i25 >= i20) {
                    i20 = i46 > min2 ? i25 - (i46 - min2) : i25;
                }
                size4 = arrayList.size();
                for (i24 = 0; i24 < size4; i24++) {
                    i20 = m10161o((View) arrayList.get(i24), i20, min, iArr);
                }
                arrayList.clear();
            }
            i12 = m10161o(this.f24274p, paddingLeft, min, iArr);
        }
        i13 = i26;
        if (m10165s(this.f24278t)) {
        }
        if (m10165s(this.f24271m)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i12);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - i13));
        max = Math.max(i12, currentContentInsetLeft2);
        int min22 = Math.min(i13, i26 - currentContentInsetRight2);
        if (m10165s(this.f24279u)) {
        }
        if (m10165s(this.f24275q)) {
        }
        m10165s = m10165s(this.f24272n);
        m10165s2 = m10165s(this.f24273o);
        if (m10165s) {
        }
        if (!m10165s2) {
        }
        if (!m10165s) {
        }
        if (!m10165s) {
        }
        if (!m10165s2) {
        }
        C10427Y0 c10427y032 = (C10427Y0) c10434b0.getLayoutParams();
        C10427Y0 c10427y042 = (C10427Y0) c10434b02.getLayoutParams();
        int i272 = i14;
        if (m10165s) {
        }
        i15 = this.f24250I & 112;
        int i282 = max;
        if (i15 != 48) {
        }
        if (z9) {
        }
        ArrayList arrayList2 = this.f24257P;
        m10151a(3, arrayList2);
        size = arrayList2.size();
        i20 = max;
        while (i21 < size) {
        }
        m10151a(5, arrayList2);
        size2 = arrayList2.size();
        while (i22 < size2) {
        }
        m10151a(1, arrayList2);
        int i382 = iArr[0];
        int i392 = iArr[1];
        size3 = arrayList2.size();
        int i402 = i392;
        int i412 = i382;
        i23 = 0;
        int i422 = 0;
        while (i23 < size3) {
        }
        i25 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i422 / 2);
        int i462 = i422 + i25;
        if (i25 >= i20) {
        }
        size4 = arrayList2.size();
        while (i24 < size4) {
        }
        arrayList2.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        boolean z8;
        char c6;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z9 = AbstractC10462k1.f44505a;
        int i17 = 0;
        if (getLayoutDirection() == 1) {
            z8 = true;
            c6 = 0;
        } else {
            z8 = false;
            c6 = 1;
        }
        if (m10165s(this.f24274p)) {
            m10164r(this.f24274p, i8, 0, i9, this.f24242A);
            i10 = m10149k(this.f24274p) + this.f24274p.getMeasuredWidth();
            i11 = Math.max(0, m10150l(this.f24274p) + this.f24274p.getMeasuredHeight());
            i12 = View.combineMeasuredStates(0, this.f24274p.getMeasuredState());
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        if (m10165s(this.f24278t)) {
            m10164r(this.f24278t, i8, 0, i9, this.f24242A);
            i10 = m10149k(this.f24278t) + this.f24278t.getMeasuredWidth();
            i11 = Math.max(i11, m10150l(this.f24278t) + this.f24278t.getMeasuredHeight());
            i12 = View.combineMeasuredStates(i12, this.f24278t.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i10);
        int max2 = Math.max(0, currentContentInsetStart - i10);
        boolean z10 = z8;
        int[] iArr = this.f24259R;
        iArr[z10 ? 1 : 0] = max2;
        if (m10165s(this.f24271m)) {
            m10164r(this.f24271m, i8, max, i9, this.f24242A);
            i13 = m10149k(this.f24271m) + this.f24271m.getMeasuredWidth();
            i11 = Math.max(i11, m10150l(this.f24271m) + this.f24271m.getMeasuredHeight());
            i12 = View.combineMeasuredStates(i12, this.f24271m.getMeasuredState());
        } else {
            i13 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i13);
        iArr[c6] = Math.max(0, currentContentInsetEnd - i13);
        if (m10165s(this.f24279u)) {
            max3 += m10163q(this.f24279u, i8, max3, i9, 0, iArr);
            i11 = Math.max(i11, m10150l(this.f24279u) + this.f24279u.getMeasuredHeight());
            i12 = View.combineMeasuredStates(i12, this.f24279u.getMeasuredState());
        }
        if (m10165s(this.f24275q)) {
            max3 += m10163q(this.f24275q, i8, max3, i9, 0, iArr);
            i11 = Math.max(i11, m10150l(this.f24275q) + this.f24275q.getMeasuredHeight());
            i12 = View.combineMeasuredStates(i12, this.f24275q.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (((C10427Y0) childAt.getLayoutParams()).f44406b == 0 && m10165s(childAt)) {
                max3 += m10163q(childAt, i8, max3, i9, 0, iArr);
                int max4 = Math.max(i11, m10150l(childAt) + childAt.getMeasuredHeight());
                i12 = View.combineMeasuredStates(i12, childAt.getMeasuredState());
                i11 = max4;
            } else {
                max3 = max3;
            }
        }
        int i19 = max3;
        int i20 = this.f24245D + this.f24246E;
        int i21 = this.f24243B + this.f24244C;
        if (m10165s(this.f24272n)) {
            m10163q(this.f24272n, i8, i19 + i21, i9, i20, iArr);
            int m10149k = m10149k(this.f24272n) + this.f24272n.getMeasuredWidth();
            i16 = m10150l(this.f24272n) + this.f24272n.getMeasuredHeight();
            i14 = View.combineMeasuredStates(i12, this.f24272n.getMeasuredState());
            i15 = m10149k;
        } else {
            i14 = i12;
            i15 = 0;
            i16 = 0;
        }
        if (m10165s(this.f24273o)) {
            i15 = Math.max(i15, m10163q(this.f24273o, i8, i19 + i21, i9, i20 + i16, iArr));
            i16 += m10150l(this.f24273o) + this.f24273o.getMeasuredHeight();
            i14 = View.combineMeasuredStates(i14, this.f24273o.getMeasuredState());
        }
        int max5 = Math.max(i11, i16);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i19 + i15;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i8, (-16777216) & i14);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i9, i14 << 16);
        if (this.f24266b0) {
            int childCount2 = getChildCount();
            for (int i22 = 0; i22 < childCount2; i22++) {
                View childAt2 = getChildAt(i22);
                if (!m10165s(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i17);
        }
        i17 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i17);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof C10432a1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C10432a1 c10432a1 = (C10432a1) parcelable;
        super.onRestoreInstanceState(c10432a1.f50852m);
        ActionMenuView actionMenuView = this.f24271m;
        MenuC10317m menuC10317m = actionMenuView != null ? actionMenuView.f24216B : null;
        int i8 = c10432a1.f44410o;
        if (i8 != 0 && this.f24265a0 != null && menuC10317m != null && (findItem = menuC10317m.findItem(i8)) != null) {
            findItem.expandActionView();
        }
        if (c10432a1.f44411p) {
            RunnableC0732n runnableC0732n = this.f24270f0;
            removeCallbacks(runnableC0732n);
            post(runnableC0732n);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i8) {
        super.onRtlPropertiesChanged(i8);
        m10154d();
        C10408O0 c10408o0 = this.f24247F;
        boolean z8 = i8 == 1;
        if (z8 == c10408o0.f44367g) {
            return;
        }
        c10408o0.f44367g = z8;
        if (!c10408o0.f44368h) {
            c10408o0.f44361a = c10408o0.f44365e;
            c10408o0.f44362b = c10408o0.f44366f;
            return;
        }
        if (z8) {
            int i9 = c10408o0.f44364d;
            if (i9 == Integer.MIN_VALUE) {
                i9 = c10408o0.f44365e;
            }
            c10408o0.f44361a = i9;
            int i10 = c10408o0.f44363c;
            if (i10 == Integer.MIN_VALUE) {
                i10 = c10408o0.f44366f;
            }
            c10408o0.f44362b = i10;
            return;
        }
        int i11 = c10408o0.f44363c;
        if (i11 == Integer.MIN_VALUE) {
            i11 = c10408o0.f44365e;
        }
        c10408o0.f44361a = i11;
        int i12 = c10408o0.f44364d;
        if (i12 == Integer.MIN_VALUE) {
            i12 = c10408o0.f44366f;
        }
        c10408o0.f44362b = i12;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C10457j c10457j;
        C10319o c10319o;
        C10432a1 c10432a1 = new C10432a1(super.onSaveInstanceState());
        C10425X0 c10425x0 = this.f24265a0;
        if (c10425x0 != null && (c10319o = c10425x0.f44403n) != null) {
            c10432a1.f44410o = c10319o.f44078a;
        }
        ActionMenuView actionMenuView = this.f24271m;
        c10432a1.f44411p = (actionMenuView == null || (c10457j = actionMenuView.f24220F) == null || !c10457j.m16756f()) ? false : true;
        return c10432a1;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f24255N = false;
        }
        if (!this.f24255N) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f24255N = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f24255N = false;
        return true;
    }

    /* renamed from: p */
    public final int m10162p(View view, int i8, int i9, int[] iArr) {
        C10427Y0 c10427y0 = (C10427Y0) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) c10427y0).rightMargin - iArr[1];
        int max = i8 - Math.max(0, i10);
        iArr[1] = Math.max(0, -i10);
        int m10158j = m10158j(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, m10158j, max, view.getMeasuredHeight() + m10158j);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) c10427y0).leftMargin);
    }

    /* renamed from: q */
    public final int m10163q(View view, int i8, int i9, int i10, int i11, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i12 = marginLayoutParams.leftMargin - iArr[0];
        int i13 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i13) + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        iArr[1] = Math.max(0, -i13);
        view.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingRight() + getPaddingLeft() + max + i9, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    /* renamed from: r */
    public final void m10164r(View view, int i8, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i11 >= 0) {
            if (mode != 0) {
                i11 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i11);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* renamed from: s */
    public final boolean m10165s(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setBackInvokedCallbackEnabled(boolean z8) {
        if (this.f24269e0 != z8) {
            this.f24269e0 = z8;
            m10166t();
        }
    }

    public void setCollapseContentDescription(int i8) {
        setCollapseContentDescription(i8 != 0 ? getContext().getText(i8) : null);
    }

    public void setCollapseIcon(int i8) {
        setCollapseIcon(AbstractC6537b.m11485D(getContext(), i8));
    }

    public void setCollapsible(boolean z8) {
        this.f24266b0 = z8;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i8) {
        if (i8 < 0) {
            i8 = Integer.MIN_VALUE;
        }
        if (i8 != this.f24249H) {
            this.f24249H = i8;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i8) {
        if (i8 < 0) {
            i8 = Integer.MIN_VALUE;
        }
        if (i8 != this.f24248G) {
            this.f24248G = i8;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i8) {
        setLogo(AbstractC6537b.m11485D(getContext(), i8));
    }

    public void setLogoDescription(int i8) {
        setLogoDescription(getContext().getText(i8));
    }

    public void setNavigationContentDescription(int i8) {
        setNavigationContentDescription(i8 != 0 ? getContext().getText(i8) : null);
    }

    public void setNavigationIcon(int i8) {
        setNavigationIcon(AbstractC6537b.m11485D(getContext(), i8));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m10157g();
        this.f24274p.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        m10155e();
        this.f24271m.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i8) {
        if (this.f24281w != i8) {
            this.f24281w = i8;
            if (i8 == 0) {
                this.f24280v = getContext();
            } else {
                this.f24280v = new ContextThemeWrapper(getContext(), i8);
            }
        }
    }

    public void setSubtitle(int i8) {
        setSubtitle(getContext().getText(i8));
    }

    public void setSubtitleTextColor(int i8) {
        setSubtitleTextColor(ColorStateList.valueOf(i8));
    }

    public void setTitle(int i8) {
        setTitle(getContext().getText(i8));
    }

    public void setTitleMarginBottom(int i8) {
        this.f24246E = i8;
        requestLayout();
    }

    public void setTitleMarginEnd(int i8) {
        this.f24244C = i8;
        requestLayout();
    }

    public void setTitleMarginStart(int i8) {
        this.f24243B = i8;
        requestLayout();
    }

    public void setTitleMarginTop(int i8) {
        this.f24245D = i8;
        requestLayout();
    }

    public void setTitleTextColor(int i8) {
        setTitleTextColor(ColorStateList.valueOf(i8));
    }

    /* renamed from: t */
    public final void m10166t() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher m16706a = AbstractC10423W0.m16706a(this);
            C10425X0 c10425x0 = this.f24265a0;
            boolean z8 = (c10425x0 == null || c10425x0.f44403n == null || m16706a == null || !isAttachedToWindow() || !this.f24269e0) ? false : true;
            if (z8 && this.f24268d0 == null) {
                if (this.f24267c0 == null) {
                    this.f24267c0 = AbstractC10423W0.m16707b(new RunnableC10419U0(this, 0));
                }
                AbstractC10423W0.m16708c(m16706a, this.f24267c0);
                this.f24268d0 = m16706a;
                return;
            }
            if (z8 || (onBackInvokedDispatcher = this.f24268d0) == null) {
                return;
            }
            AbstractC10423W0.m16709d(onBackInvokedDispatcher, this.f24267c0);
            this.f24268d0 = null;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C10427Y0 c10427y0 = new C10427Y0(context, attributeSet);
        c10427y0.f44405a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7721a.f31568b);
        c10427y0.f44405a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        c10427y0.f44406b = 0;
        return c10427y0;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m10153c();
        }
        C10487x c10487x = this.f24278t;
        if (c10487x != null) {
            c10487x.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m10153c();
            this.f24278t.setImageDrawable(drawable);
        } else {
            C10487x c10487x = this.f24278t;
            if (c10487x != null) {
                c10487x.setImageDrawable(this.f24276r);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f24275q == null) {
                this.f24275q = new C10489y(getContext(), null, 0);
            }
            if (!m10160n(this.f24275q)) {
                m10152b(this.f24275q, true);
            }
        } else {
            C10489y c10489y = this.f24275q;
            if (c10489y != null && m10160n(c10489y)) {
                removeView(this.f24275q);
                this.f24258Q.remove(this.f24275q);
            }
        }
        C10489y c10489y2 = this.f24275q;
        if (c10489y2 != null) {
            c10489y2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f24275q == null) {
            this.f24275q = new C10489y(getContext(), null, 0);
        }
        C10489y c10489y = this.f24275q;
        if (c10489y != null) {
            c10489y.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m10157g();
        }
        C10487x c10487x = this.f24274p;
        if (c10487x != null) {
            c10487x.setContentDescription(charSequence);
            AbstractC6689e.m11953V(this.f24274p, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m10157g();
            if (!m10160n(this.f24274p)) {
                m10152b(this.f24274p, true);
            }
        } else {
            C10487x c10487x = this.f24274p;
            if (c10487x != null && m10160n(c10487x)) {
                removeView(this.f24274p);
                this.f24258Q.remove(this.f24274p);
            }
        }
        C10487x c10487x2 = this.f24274p;
        if (c10487x2 != null) {
            c10487x2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C10434b0 c10434b0 = this.f24273o;
            if (c10434b0 != null && m10160n(c10434b0)) {
                removeView(this.f24273o);
                this.f24258Q.remove(this.f24273o);
            }
        } else {
            if (this.f24273o == null) {
                Context context = getContext();
                C10434b0 c10434b02 = new C10434b0(context, null);
                this.f24273o = c10434b02;
                c10434b02.setSingleLine();
                this.f24273o.setEllipsize(TextUtils.TruncateAt.END);
                int i8 = this.f24283y;
                if (i8 != 0) {
                    this.f24273o.setTextAppearance(context, i8);
                }
                ColorStateList colorStateList = this.f24254M;
                if (colorStateList != null) {
                    this.f24273o.setTextColor(colorStateList);
                }
            }
            if (!m10160n(this.f24273o)) {
                m10152b(this.f24273o, true);
            }
        }
        C10434b0 c10434b03 = this.f24273o;
        if (c10434b03 != null) {
            c10434b03.setText(charSequence);
        }
        this.f24252K = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f24254M = colorStateList;
        C10434b0 c10434b0 = this.f24273o;
        if (c10434b0 != null) {
            c10434b0.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C10434b0 c10434b0 = this.f24272n;
            if (c10434b0 != null && m10160n(c10434b0)) {
                removeView(this.f24272n);
                this.f24258Q.remove(this.f24272n);
            }
        } else {
            if (this.f24272n == null) {
                Context context = getContext();
                C10434b0 c10434b02 = new C10434b0(context, null);
                this.f24272n = c10434b02;
                c10434b02.setSingleLine();
                this.f24272n.setEllipsize(TextUtils.TruncateAt.END);
                int i8 = this.f24282x;
                if (i8 != 0) {
                    this.f24272n.setTextAppearance(context, i8);
                }
                ColorStateList colorStateList = this.f24253L;
                if (colorStateList != null) {
                    this.f24272n.setTextColor(colorStateList);
                }
            }
            if (!m10160n(this.f24272n)) {
                m10152b(this.f24272n, true);
            }
        }
        C10434b0 c10434b03 = this.f24272n;
        if (c10434b03 != null) {
            c10434b03.setText(charSequence);
        }
        this.f24251J = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f24253L = colorStateList;
        C10434b0 c10434b0 = this.f24272n;
        if (c10434b0 != null) {
            c10434b0.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(InterfaceC10429Z0 interfaceC10429Z0) {
    }
}
