package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.session.C6062z;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p007A7.C0178b;
import p020C2.C0445e;
import p026D.C0482E;
import p030D3.AbstractC0586a;
import p037E2.RunnableC0732n;
import p038E3.AbstractC0742C;
import p038E3.AbstractC0744E;
import p038E3.AbstractC0747H;
import p038E3.AbstractC0749J;
import p038E3.AbstractC0750K;
import p038E3.AbstractC0760V;
import p038E3.AbstractC0762X;
import p038E3.AbstractC0797z;
import p038E3.C0743D;
import p038E3.C0748I;
import p038E3.C0751L;
import p038E3.C0752M;
import p038E3.C0753N;
import p038E3.C0755P;
import p038E3.C0757S;
import p038E3.C0758T;
import p038E3.C0759U;
import p038E3.C0764Z;
import p038E3.C0765a;
import p038E3.C0767b;
import p038E3.C0778g0;
import p038E3.C0780i;
import p038E3.C0784m;
import p038E3.C0785n;
import p038E3.C0796y;
import p038E3.InterfaceC0741B;
import p038E3.InterfaceC0754O;
import p038E3.InterpolatorC0795x;
import p038E3.RunnableC0761W;
import p038E3.RunnableC0787p;
import p041E6.C0919r;
import p050F6.AbstractC1148q;
import p070I0.C1608h1;
import p241b7.AbstractC6437i;
import p333m0.AbstractC10108l;
import p360p1.AbstractC10559i;
import p384s.C10817H;
import p384s.C10833m;
import p394t1.AbstractC10906B;
import p394t1.AbstractC10908D;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10915K;
import p394t1.C10950k;
import p403u3.C11272S;
import p407v.AbstractC11375i;

/* loaded from: classes3.dex */
public class RecyclerView extends ViewGroup {

    /* renamed from: I0 */
    public static final int[] f25281I0 = {R.attr.nestedScrollingEnabled};

    /* renamed from: J0 */
    public static final float f25282J0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: K0 */
    public static final boolean f25283K0;

    /* renamed from: L0 */
    public static final boolean f25284L0;

    /* renamed from: M0 */
    public static final Class[] f25285M0;

    /* renamed from: N0 */
    public static final InterpolatorC0795x f25286N0;

    /* renamed from: O0 */
    public static final C0759U f25287O0;

    /* renamed from: A */
    public final ArrayList f25288A;

    /* renamed from: A0 */
    public final int[] f25289A0;

    /* renamed from: B */
    public final ArrayList f25290B;

    /* renamed from: B0 */
    public final int[] f25291B0;

    /* renamed from: C */
    public C0784m f25292C;

    /* renamed from: C0 */
    public final ArrayList f25293C0;

    /* renamed from: D */
    public boolean f25294D;

    /* renamed from: D0 */
    public final RunnableC0732n f25295D0;

    /* renamed from: E */
    public boolean f25296E;

    /* renamed from: E0 */
    public boolean f25297E0;

    /* renamed from: F */
    public boolean f25298F;

    /* renamed from: F0 */
    public int f25299F0;

    /* renamed from: G */
    public int f25300G;

    /* renamed from: G0 */
    public int f25301G0;

    /* renamed from: H */
    public boolean f25302H;

    /* renamed from: H0 */
    public final C0796y f25303H0;

    /* renamed from: I */
    public boolean f25304I;

    /* renamed from: J */
    public boolean f25305J;

    /* renamed from: K */
    public int f25306K;

    /* renamed from: L */
    public final AccessibilityManager f25307L;

    /* renamed from: M */
    public boolean f25308M;

    /* renamed from: N */
    public boolean f25309N;

    /* renamed from: O */
    public int f25310O;

    /* renamed from: P */
    public int f25311P;

    /* renamed from: Q */
    public AbstractC0742C f25312Q;

    /* renamed from: R */
    public EdgeEffect f25313R;

    /* renamed from: S */
    public EdgeEffect f25314S;

    /* renamed from: T */
    public EdgeEffect f25315T;

    /* renamed from: U */
    public EdgeEffect f25316U;

    /* renamed from: V */
    public AbstractC0744E f25317V;

    /* renamed from: W */
    public int f25318W;

    /* renamed from: a0 */
    public int f25319a0;

    /* renamed from: b0 */
    public VelocityTracker f25320b0;

    /* renamed from: c0 */
    public int f25321c0;

    /* renamed from: d0 */
    public int f25322d0;

    /* renamed from: e0 */
    public int f25323e0;

    /* renamed from: f0 */
    public int f25324f0;

    /* renamed from: g0 */
    public int f25325g0;

    /* renamed from: h0 */
    public final int f25326h0;

    /* renamed from: i0 */
    public final int f25327i0;

    /* renamed from: j0 */
    public final float f25328j0;

    /* renamed from: k0 */
    public final float f25329k0;

    /* renamed from: l0 */
    public boolean f25330l0;

    /* renamed from: m */
    public final float f25331m;

    /* renamed from: m0 */
    public final RunnableC0761W f25332m0;

    /* renamed from: n */
    public final C0755P f25333n;

    /* renamed from: n0 */
    public RunnableC0787p f25334n0;

    /* renamed from: o */
    public final C0753N f25335o;

    /* renamed from: o0 */
    public final C0785n f25336o0;

    /* renamed from: p */
    public C0757S f25337p;

    /* renamed from: p0 */
    public final C0758T f25338p0;

    /* renamed from: q */
    public final C0178b f25339q;

    /* renamed from: q0 */
    public AbstractC0750K f25340q0;

    /* renamed from: r */
    public final C6062z f25341r;

    /* renamed from: r0 */
    public ArrayList f25342r0;

    /* renamed from: s */
    public final C11272S f25343s;

    /* renamed from: s0 */
    public boolean f25344s0;

    /* renamed from: t */
    public boolean f25345t;

    /* renamed from: t0 */
    public boolean f25346t0;

    /* renamed from: u */
    public final Rect f25347u;

    /* renamed from: u0 */
    public final C0796y f25348u0;

    /* renamed from: v */
    public final Rect f25349v;

    /* renamed from: v0 */
    public boolean f25350v0;

    /* renamed from: w */
    public final RectF f25351w;

    /* renamed from: w0 */
    public C0764Z f25352w0;

    /* renamed from: x */
    public AbstractC0797z f25353x;

    /* renamed from: x0 */
    public final int[] f25354x0;

    /* renamed from: y */
    public AbstractC0747H f25355y;

    /* renamed from: y0 */
    public C10950k f25356y0;

    /* renamed from: z */
    public final ArrayList f25357z;

    /* renamed from: z0 */
    public final int[] f25358z0;

    static {
        f25283K0 = Build.VERSION.SDK_INT >= 23;
        f25284L0 = true;
        Class cls = Integer.TYPE;
        f25285M0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f25286N0 = new InterpolatorC0795x();
        f25287O0 = new C0759U();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.frogmode.skeleton.R.attr.recyclerViewStyle);
        TypedArray typedArray;
        int i8;
        int i9;
        char c6;
        char c8;
        Constructor constructor;
        int i10 = 2;
        this.f25333n = new C0755P(this);
        this.f25335o = new C0753N(this);
        this.f25343s = new C11272S(3);
        this.f25347u = new Rect();
        this.f25349v = new Rect();
        this.f25351w = new RectF();
        this.f25357z = new ArrayList();
        this.f25288A = new ArrayList();
        this.f25290B = new ArrayList();
        this.f25300G = 0;
        this.f25308M = false;
        this.f25309N = false;
        this.f25310O = 0;
        this.f25311P = 0;
        this.f25312Q = f25287O0;
        C0780i c0780i = new C0780i();
        Object[] objArr = null;
        c0780i.f2591a = null;
        c0780i.f2592b = new ArrayList();
        c0780i.f2593c = 120L;
        c0780i.f2594d = 120L;
        c0780i.f2595e = 250L;
        c0780i.f2596f = 250L;
        c0780i.f2756g = true;
        c0780i.f2757h = new ArrayList();
        c0780i.f2758i = new ArrayList();
        c0780i.f2759j = new ArrayList();
        c0780i.f2760k = new ArrayList();
        c0780i.f2761l = new ArrayList();
        c0780i.f2762m = new ArrayList();
        c0780i.f2763n = new ArrayList();
        c0780i.f2764o = new ArrayList();
        c0780i.f2765p = new ArrayList();
        c0780i.f2766q = new ArrayList();
        c0780i.f2767r = new ArrayList();
        this.f25317V = c0780i;
        this.f25318W = 0;
        this.f25319a0 = -1;
        this.f25328j0 = Float.MIN_VALUE;
        this.f25329k0 = Float.MIN_VALUE;
        this.f25330l0 = true;
        this.f25332m0 = new RunnableC0761W(this);
        this.f25336o0 = f25284L0 ? new C0785n() : null;
        C0758T c0758t = new C0758T();
        c0758t.f2639a = 0;
        c0758t.f2640b = 0;
        c0758t.f2641c = 1;
        c0758t.f2642d = 0;
        c0758t.f2643e = false;
        c0758t.f2644f = false;
        c0758t.f2645g = false;
        c0758t.f2646h = false;
        c0758t.f2647i = false;
        c0758t.f2648j = false;
        this.f25338p0 = c0758t;
        this.f25344s0 = false;
        this.f25346t0 = false;
        C0796y c0796y = new C0796y(this);
        this.f25348u0 = c0796y;
        this.f25350v0 = false;
        this.f25354x0 = new int[2];
        this.f25358z0 = new int[2];
        this.f25289A0 = new int[2];
        this.f25291B0 = new int[2];
        this.f25293C0 = new ArrayList();
        this.f25295D0 = new RunnableC0732n(i10, this);
        this.f25299F0 = 0;
        this.f25301G0 = 0;
        this.f25303H0 = new C0796y(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f25325g0 = viewConfiguration.getScaledTouchSlop();
        this.f25328j0 = AbstractC10915K.m17777b(viewConfiguration, context);
        this.f25329k0 = AbstractC10915K.m17778c(viewConfiguration, context);
        this.f25326h0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f25327i0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f25331m = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f25317V.f2591a = c0796y;
        this.f25339q = new C0178b(new C0796y(this));
        this.f25341r = new C6062z(new C0796y(this));
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        int i11 = Build.VERSION.SDK_INT;
        if ((i11 >= 26 ? AbstractC10908D.m17749a(this) : 0) == 0 && i11 >= 26) {
            AbstractC10908D.m17750b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f25307L = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C0764Z(this));
        int[] iArr = AbstractC0586a.f2101a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, com.frogmode.skeleton.R.attr.recyclerViewStyle, 0);
        AbstractC10914J.m17773g(this, context, iArr, attributeSet, obtainStyledAttributes, com.frogmode.skeleton.R.attr.recyclerViewStyle);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f25345t = obtainStyledAttributes.getBoolean(1, true);
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m10773w());
            }
            Resources resources = getContext().getResources();
            typedArray = obtainStyledAttributes;
            int dimensionPixelSize = resources.getDimensionPixelSize(com.frogmode.skeleton.R.dimen.fastscroll_default_thickness);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(com.frogmode.skeleton.R.dimen.fastscroll_minimum_range);
            c8 = 2;
            int dimensionPixelOffset = resources.getDimensionPixelOffset(com.frogmode.skeleton.R.dimen.fastscroll_margin);
            i8 = com.frogmode.skeleton.R.attr.recyclerViewStyle;
            i9 = 4;
            c6 = 3;
            new C0784m(this, stateListDrawable, drawable, stateListDrawable2, drawable2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelOffset);
        } else {
            typedArray = obtainStyledAttributes;
            i8 = com.frogmode.skeleton.R.attr.recyclerViewStyle;
            i9 = 4;
            c6 = 3;
            c8 = 2;
        }
        typedArray.recycle();
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = context.getPackageName() + trim;
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                String str = trim;
                try {
                    Class<? extends U> asSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC0747H.class);
                    try {
                        constructor = asSubclass.getConstructor(f25285M0);
                        Object[] objArr2 = new Object[i9];
                        objArr2[0] = context;
                        objArr2[1] = attributeSet;
                        objArr2[c8] = Integer.valueOf(i8);
                        objArr2[c6] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e3) {
                        try {
                            constructor = asSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e8) {
                            e8.initCause(e3);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e8);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((AbstractC0747H) constructor.newInstance(objArr));
                } catch (ClassCastException e9) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e9);
                } catch (ClassNotFoundException e10) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e10);
                } catch (IllegalAccessException e11) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e11);
                } catch (InstantiationException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e12);
                } catch (InvocationTargetException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e13);
                }
            }
        }
        int[] iArr2 = f25281I0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i8, 0);
        AbstractC10914J.m17773g(this, context, iArr2, attributeSet, obtainStyledAttributes2, com.frogmode.skeleton.R.attr.recyclerViewStyle);
        boolean z8 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z8);
        setTag(com.frogmode.skeleton.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    /* renamed from: B */
    public static RecyclerView m10723B(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            RecyclerView m10723B = m10723B(viewGroup.getChildAt(i8));
            if (m10723B != null) {
                return m10723B;
            }
        }
        return null;
    }

    /* renamed from: F */
    public static AbstractC0762X m10724F(View view) {
        if (view == null) {
            return null;
        }
        return ((C0748I) view.getLayoutParams()).f2617a;
    }

    /* renamed from: g */
    public static void m10729g(AbstractC0762X abstractC0762X) {
        WeakReference weakReference = abstractC0762X.f2661b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == abstractC0762X.f2660a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            abstractC0762X.f2661b = null;
        }
    }

    private C10950k getScrollingChildHelper() {
        if (this.f25356y0 == null) {
            this.f25356y0 = new C10950k(this);
        }
        return this.f25356y0;
    }

    /* renamed from: j */
    public static int m10730j(int i8, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i9) {
        if (i8 > 0 && edgeEffect != null && AbstractC6437i.m11015E(edgeEffect) != 0.0f) {
            int round = Math.round(AbstractC6437i.m11020J(edgeEffect, ((-i8) * 4.0f) / i9, 0.5f) * ((-i9) / 4.0f));
            if (round != i8) {
                edgeEffect.finish();
            }
            return i8 - round;
        }
        if (i8 >= 0 || edgeEffect2 == null || AbstractC6437i.m11015E(edgeEffect2) == 0.0f) {
            return i8;
        }
        float f8 = i9;
        int round2 = Math.round(AbstractC6437i.m11020J(edgeEffect2, (i8 * 4.0f) / f8, 0.5f) * (f8 / 4.0f));
        if (round2 != i8) {
            edgeEffect2.finish();
        }
        return i8 - round2;
    }

    /* renamed from: A */
    public final void m10731A(int[] iArr) {
        int m10072F = this.f25341r.m10072F();
        if (m10072F == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i8 = Integer.MAX_VALUE;
        int i9 = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < m10072F; i10++) {
            AbstractC0762X m10724F = m10724F(this.f25341r.m10071E(i10));
            if (!m10724F.m1721n()) {
                int m1709b = m10724F.m1709b();
                if (m1709b < i8) {
                    i8 = m1709b;
                }
                if (m1709b > i9) {
                    i9 = m1709b;
                }
            }
        }
        iArr[0] = i8;
        iArr[1] = i9;
    }

    /* renamed from: C */
    public final AbstractC0762X m10732C(int i8) {
        AbstractC0762X abstractC0762X = null;
        if (this.f25308M) {
            return null;
        }
        int m10077K = this.f25341r.m10077K();
        for (int i9 = 0; i9 < m10077K; i9++) {
            AbstractC0762X m10724F = m10724F(this.f25341r.m10076J(i9));
            if (m10724F != null && !m10724F.m1714g() && m10733D(m10724F) == i8) {
                if (!((ArrayList) this.f25341r.f24123p).contains(m10724F.f2660a)) {
                    return m10724F;
                }
                abstractC0762X = m10724F;
            }
        }
        return abstractC0762X;
    }

    /* renamed from: D */
    public final int m10733D(AbstractC0762X abstractC0762X) {
        if (((abstractC0762X.f2668i & 524) != 0) || !abstractC0762X.m1711d()) {
            return -1;
        }
        C0178b c0178b = this.f25339q;
        int i8 = abstractC0762X.f2662c;
        ArrayList arrayList = (ArrayList) c0178b.f632m;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0765a c0765a = (C0765a) arrayList.get(i9);
            int i10 = c0765a.f2682a;
            if (i10 != 1) {
                if (i10 == 2) {
                    int i11 = c0765a.f2683b;
                    if (i11 <= i8) {
                        int i12 = c0765a.f2684c;
                        if (i11 + i12 > i8) {
                            return -1;
                        }
                        i8 -= i12;
                    } else {
                        continue;
                    }
                } else if (i10 == 8) {
                    int i13 = c0765a.f2683b;
                    if (i13 == i8) {
                        i8 = c0765a.f2684c;
                    } else {
                        if (i13 < i8) {
                            i8--;
                        }
                        if (c0765a.f2684c <= i8) {
                            i8++;
                        }
                    }
                }
            } else if (c0765a.f2683b <= i8) {
                i8 += c0765a.f2684c;
            }
        }
        return i8;
    }

    /* renamed from: E */
    public final AbstractC0762X m10734E(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m10724F(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* renamed from: G */
    public final Rect m10735G(View view) {
        C0748I c0748i = (C0748I) view.getLayoutParams();
        boolean z8 = c0748i.f2619c;
        Rect rect = c0748i.f2618b;
        if (!z8 || (this.f25338p0.f2644f && (c0748i.f2617a.m1717j() || c0748i.f2617a.m1712e()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f25288A;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            Rect rect2 = this.f25347u;
            rect2.set(0, 0, 0, 0);
            ((C0784m) arrayList.get(i8)).getClass();
            ((C0748I) view.getLayoutParams()).f2617a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c0748i.f2619c = false;
        return rect;
    }

    /* renamed from: H */
    public final boolean m10736H() {
        return !this.f25298F || this.f25308M || this.f25339q.m447r();
    }

    /* renamed from: I */
    public final boolean m10737I() {
        return this.f25310O > 0;
    }

    /* renamed from: J */
    public final void m10738J() {
        int m10077K = this.f25341r.m10077K();
        for (int i8 = 0; i8 < m10077K; i8++) {
            ((C0748I) this.f25341r.m10076J(i8).getLayoutParams()).f2619c = true;
        }
        ArrayList arrayList = (ArrayList) this.f25335o.f2633f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0748I c0748i = (C0748I) ((AbstractC0762X) arrayList.get(i9)).f2660a.getLayoutParams();
            if (c0748i != null) {
                c0748i.f2619c = true;
            }
        }
    }

    /* renamed from: K */
    public final void m10739K(int i8, int i9, boolean z8) {
        int i10 = i8 + i9;
        int m10077K = this.f25341r.m10077K();
        for (int i11 = 0; i11 < m10077K; i11++) {
            AbstractC0762X m10724F = m10724F(this.f25341r.m10076J(i11));
            if (m10724F != null && !m10724F.m1721n()) {
                int i12 = m10724F.f2662c;
                C0758T c0758t = this.f25338p0;
                if (i12 >= i10) {
                    m10724F.m1718k(-i9, z8);
                    c0758t.f2643e = true;
                } else if (i12 >= i8) {
                    m10724F.m1708a(8);
                    m10724F.m1718k(-i9, z8);
                    m10724F.f2662c = i8 - 1;
                    c0758t.f2643e = true;
                }
            }
        }
        C0753N c0753n = this.f25335o;
        ArrayList arrayList = (ArrayList) c0753n.f2633f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC0762X abstractC0762X = (AbstractC0762X) arrayList.get(size);
            if (abstractC0762X != null) {
                int i13 = abstractC0762X.f2662c;
                if (i13 >= i10) {
                    abstractC0762X.m1718k(-i9, z8);
                } else if (i13 >= i8) {
                    abstractC0762X.m1708a(8);
                    c0753n.m1698g(size);
                }
            }
        }
        requestLayout();
    }

    /* renamed from: L */
    public final void m10740L() {
        this.f25310O++;
    }

    /* renamed from: M */
    public final void m10741M(boolean z8) {
        int i8;
        AccessibilityManager accessibilityManager;
        int i9 = this.f25310O - 1;
        this.f25310O = i9;
        if (i9 < 1) {
            this.f25310O = 0;
            if (z8) {
                int i10 = this.f25306K;
                this.f25306K = 0;
                if (i10 != 0 && (accessibilityManager = this.f25307L) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i10);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.f25293C0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    AbstractC0762X abstractC0762X = (AbstractC0762X) arrayList.get(size);
                    if (abstractC0762X.f2660a.getParent() == this && !abstractC0762X.m1721n() && (i8 = abstractC0762X.f2675p) != -1) {
                        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                        abstractC0762X.f2660a.setImportantForAccessibility(i8);
                        abstractC0762X.f2675p = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    /* renamed from: N */
    public final void m10742N(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f25319a0) {
            int i8 = actionIndex == 0 ? 1 : 0;
            this.f25319a0 = motionEvent.getPointerId(i8);
            int x4 = (int) (motionEvent.getX(i8) + 0.5f);
            this.f25323e0 = x4;
            this.f25321c0 = x4;
            int y8 = (int) (motionEvent.getY(i8) + 0.5f);
            this.f25324f0 = y8;
            this.f25322d0 = y8;
        }
    }

    /* renamed from: O */
    public final void m10743O() {
        if (this.f25350v0 || !this.f25294D) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        postOnAnimation(this.f25295D0);
        this.f25350v0 = true;
    }

    /* renamed from: P */
    public final void m10744P(boolean z8) {
        this.f25309N = z8 | this.f25309N;
        this.f25308M = true;
        int m10077K = this.f25341r.m10077K();
        for (int i8 = 0; i8 < m10077K; i8++) {
            AbstractC0762X m10724F = m10724F(this.f25341r.m10076J(i8));
            if (m10724F != null && !m10724F.m1721n()) {
                m10724F.m1708a(6);
            }
        }
        m10738J();
        C0753N c0753n = this.f25335o;
        ArrayList arrayList = (ArrayList) c0753n.f2633f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            AbstractC0762X abstractC0762X = (AbstractC0762X) arrayList.get(i9);
            if (abstractC0762X != null) {
                abstractC0762X.m1708a(6);
                abstractC0762X.m1708a(1024);
            }
        }
        c0753n.m1697f();
    }

    /* renamed from: Q */
    public final void m10745Q(AbstractC0762X abstractC0762X, C0743D c0743d) {
        abstractC0762X.f2668i &= -8193;
        boolean z8 = this.f25338p0.f2645g;
        C11272S c11272s = this.f25343s;
        if (z8 && abstractC0762X.m1717j() && !abstractC0762X.m1714g() && !abstractC0762X.m1721n()) {
            this.f25353x.getClass();
            ((C10833m) c11272s.f47927o).m17396g(abstractC0762X.f2662c, abstractC0762X);
        }
        C10817H c10817h = (C10817H) c11272s.f47926n;
        C0778g0 c0778g0 = (C0778g0) c10817h.get(abstractC0762X);
        if (c0778g0 == null) {
            c0778g0 = C0778g0.m1777a();
            c10817h.put(abstractC0762X, c0778g0);
        }
        c0778g0.f2748b = c0743d;
        c0778g0.f2747a |= 4;
    }

    /* renamed from: R */
    public final int m10746R(int i8, float f8) {
        float height = f8 / getHeight();
        float width = i8 / getWidth();
        EdgeEffect edgeEffect = this.f25313R;
        float f9 = 0.0f;
        if (edgeEffect == null || AbstractC6437i.m11015E(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f25315T;
            if (edgeEffect2 != null && AbstractC6437i.m11015E(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f25315T.onRelease();
                } else {
                    float m11020J = AbstractC6437i.m11020J(this.f25315T, width, height);
                    if (AbstractC6437i.m11015E(this.f25315T) == 0.0f) {
                        this.f25315T.onRelease();
                    }
                    f9 = m11020J;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f25313R.onRelease();
            } else {
                float f10 = -AbstractC6437i.m11020J(this.f25313R, -width, 1.0f - height);
                if (AbstractC6437i.m11015E(this.f25313R) == 0.0f) {
                    this.f25313R.onRelease();
                }
                f9 = f10;
            }
            invalidate();
        }
        return Math.round(f9 * getWidth());
    }

    /* renamed from: S */
    public final int m10747S(int i8, float f8) {
        float width = f8 / getWidth();
        float height = i8 / getHeight();
        EdgeEffect edgeEffect = this.f25314S;
        float f9 = 0.0f;
        if (edgeEffect == null || AbstractC6437i.m11015E(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f25316U;
            if (edgeEffect2 != null && AbstractC6437i.m11015E(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f25316U.onRelease();
                } else {
                    float m11020J = AbstractC6437i.m11020J(this.f25316U, height, 1.0f - width);
                    if (AbstractC6437i.m11015E(this.f25316U) == 0.0f) {
                        this.f25316U.onRelease();
                    }
                    f9 = m11020J;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f25314S.onRelease();
            } else {
                float f10 = -AbstractC6437i.m11020J(this.f25314S, -height, width);
                if (AbstractC6437i.m11015E(this.f25314S) == 0.0f) {
                    this.f25314S.onRelease();
                }
                f9 = f10;
            }
            invalidate();
        }
        return Math.round(f9 * getHeight());
    }

    /* renamed from: T */
    public final void m10748T(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f25347u;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0748I) {
            C0748I c0748i = (C0748I) layoutParams;
            if (!c0748i.f2619c) {
                int i8 = rect.left;
                Rect rect2 = c0748i.f2618b;
                rect.left = i8 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f25355y.m1660g0(this, view, this.f25347u, !this.f25298F, view2 == null);
    }

    /* renamed from: U */
    public final void m10749U() {
        VelocityTracker velocityTracker = this.f25320b0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z8 = false;
        m10756b0(0);
        EdgeEffect edgeEffect = this.f25313R;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z8 = this.f25313R.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f25314S;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z8 |= this.f25314S.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f25315T;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z8 |= this.f25315T.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f25316U;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z8 |= this.f25316U.isFinished();
        }
        if (z8) {
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10750V(int i8, int i9, MotionEvent motionEvent, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z8;
        boolean z9;
        m10761k();
        AbstractC0797z abstractC0797z = this.f25353x;
        int[] iArr = this.f25291B0;
        if (abstractC0797z != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            m10751W(i8, i9, iArr);
            i11 = iArr[0];
            i12 = iArr[1];
            i13 = i8 - i11;
            i14 = i9 - i12;
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if (!this.f25288A.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        m10767q(i11, i12, i13, i14, this.f25358z0, i10, iArr);
        int i15 = iArr[0];
        int i16 = i13 - i15;
        int i17 = iArr[1];
        int i18 = i14 - i17;
        boolean z10 = (i15 == 0 && i17 == 0) ? false : true;
        int i19 = this.f25323e0;
        int[] iArr2 = this.f25358z0;
        int i20 = iArr2[0];
        this.f25323e0 = i19 - i20;
        int i21 = this.f25324f0;
        int i22 = iArr2[1];
        this.f25324f0 = i21 - i22;
        int[] iArr3 = this.f25289A0;
        iArr3[0] = iArr3[0] + i20;
        iArr3[1] = iArr3[1] + i22;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || (motionEvent.getSource() & 8194) == 8194) {
                z8 = true;
            } else {
                float x4 = motionEvent.getX();
                float f8 = i16;
                float y8 = motionEvent.getY();
                float f9 = i18;
                if (f8 < 0.0f) {
                    m10770t();
                    z8 = true;
                    AbstractC6437i.m11020J(this.f25313R, (-f8) / getWidth(), 1.0f - (y8 / getHeight()));
                } else {
                    z8 = true;
                    if (f8 > 0.0f) {
                        m10771u();
                        AbstractC6437i.m11020J(this.f25315T, f8 / getWidth(), y8 / getHeight());
                    } else {
                        z9 = false;
                        if (f9 >= 0.0f) {
                            m10772v();
                            AbstractC6437i.m11020J(this.f25314S, (-f9) / getHeight(), x4 / getWidth());
                        } else {
                            if (f9 > 0.0f) {
                                m10769s();
                                AbstractC6437i.m11020J(this.f25316U, f9 / getHeight(), 1.0f - (x4 / getWidth()));
                            }
                            if (!z9 || f8 != 0.0f || f9 != 0.0f) {
                                WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z9 = true;
                        if (!z9) {
                        }
                        WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
                        postInvalidateOnAnimation();
                    }
                }
                z9 = true;
                if (f9 >= 0.0f) {
                }
                z9 = true;
                if (!z9) {
                }
                WeakHashMap weakHashMap22 = AbstractC10914J.f46500a;
                postInvalidateOnAnimation();
            }
            m10760i(i8, i9);
        } else {
            z8 = true;
        }
        if (i11 != 0 || i12 != 0) {
            m10768r(i11, i12);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!z10 && i11 == 0 && i12 == 0) {
            return false;
        }
        return z8;
    }

    /* renamed from: W */
    public final void m10751W(int i8, int i9, int[] iArr) {
        AbstractC0762X abstractC0762X;
        C6062z c6062z = this.f25341r;
        m10754Z();
        m10740L();
        int i10 = AbstractC10559i.f44735a;
        Trace.beginSection("RV Scroll");
        C0758T c0758t = this.f25338p0;
        m10774x(c0758t);
        C0753N c0753n = this.f25335o;
        int mo1664i0 = i8 != 0 ? this.f25355y.mo1664i0(i8, c0753n, c0758t) : 0;
        int mo1666j0 = i9 != 0 ? this.f25355y.mo1666j0(i9, c0753n, c0758t) : 0;
        Trace.endSection();
        int m10072F = c6062z.m10072F();
        for (int i11 = 0; i11 < m10072F; i11++) {
            View m10071E = c6062z.m10071E(i11);
            AbstractC0762X m10734E = m10734E(m10071E);
            if (m10734E != null && (abstractC0762X = m10734E.f2667h) != null) {
                int left = m10071E.getLeft();
                int top = m10071E.getTop();
                View view = abstractC0762X.f2660a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        m10741M(true);
        m10755a0(false);
        if (iArr != null) {
            iArr[0] = mo1664i0;
            iArr[1] = mo1666j0;
        }
    }

    /* renamed from: X */
    public final boolean m10752X(EdgeEffect edgeEffect, int i8, int i9) {
        if (i8 > 0) {
            return true;
        }
        float m11015E = AbstractC6437i.m11015E(edgeEffect) * i9;
        float abs = Math.abs(-i8) * 0.35f;
        float f8 = this.f25331m * 0.015f;
        double log = Math.log(abs / f8);
        double d8 = f25282J0;
        return ((float) (Math.exp((d8 / (d8 - 1.0d)) * log) * ((double) f8))) < m11015E;
    }

    /* renamed from: Y */
    public final void m10753Y(int i8, int i9, boolean z8) {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f25304I) {
            return;
        }
        int i10 = !abstractC0747H.mo1652c() ? 0 : i8;
        int i11 = !this.f25355y.mo1654d() ? 0 : i9;
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (z8) {
            int i12 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i12 |= 2;
            }
            getScrollingChildHelper().m17871g(i12, 1);
        }
        RunnableC0761W runnableC0761W = this.f25332m0;
        RecyclerView recyclerView = runnableC0761W.f2658s;
        int abs = Math.abs(i10);
        int abs2 = Math.abs(i11);
        boolean z9 = abs > abs2;
        int width = z9 ? recyclerView.getWidth() : recyclerView.getHeight();
        if (!z9) {
            abs = abs2;
        }
        int min = Math.min((int) (((abs / width) + 1.0f) * 300.0f), 2000);
        Interpolator interpolator = runnableC0761W.f2655p;
        InterpolatorC0795x interpolatorC0795x = f25286N0;
        if (interpolator != interpolatorC0795x) {
            runnableC0761W.f2655p = interpolatorC0795x;
            runnableC0761W.f2654o = new OverScroller(recyclerView.getContext(), interpolatorC0795x);
        }
        runnableC0761W.f2653n = 0;
        runnableC0761W.f2652m = 0;
        recyclerView.setScrollState(2);
        runnableC0761W.f2654o.startScroll(0, 0, i10, i11, min);
        if (Build.VERSION.SDK_INT < 23) {
            runnableC0761W.f2654o.computeScrollOffset();
        }
        if (runnableC0761W.f2656q) {
            runnableC0761W.f2657r = true;
            return;
        }
        RecyclerView recyclerView2 = runnableC0761W.f2658s;
        recyclerView2.removeCallbacks(runnableC0761W);
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        recyclerView2.postOnAnimation(runnableC0761W);
    }

    /* renamed from: Z */
    public final void m10754Z() {
        int i8 = this.f25300G + 1;
        this.f25300G = i8;
        if (i8 != 1 || this.f25304I) {
            return;
        }
        this.f25302H = false;
    }

    /* renamed from: a0 */
    public final void m10755a0(boolean z8) {
        if (this.f25300G < 1) {
            this.f25300G = 1;
        }
        if (!z8 && !this.f25304I) {
            this.f25302H = false;
        }
        if (this.f25300G == 1) {
            if (z8 && this.f25302H && !this.f25304I && this.f25355y != null && this.f25353x != null) {
                m10763m();
            }
            if (!this.f25304I) {
                this.f25302H = false;
            }
        }
        this.f25300G--;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i8, int i9) {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null) {
            abstractC0747H.getClass();
        }
        super.addFocusables(arrayList, i8, i9);
    }

    /* renamed from: b0 */
    public final void m10756b0(int i8) {
        getScrollingChildHelper().m17872h(i8);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0748I) && this.f25355y.mo1656e((C0748I) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null && abstractC0747H.mo1652c()) {
            return this.f25355y.mo1663i(this.f25338p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null && abstractC0747H.mo1652c()) {
            return this.f25355y.mo1665j(this.f25338p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null && abstractC0747H.mo1652c()) {
            return this.f25355y.mo1667k(this.f25338p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null && abstractC0747H.mo1654d()) {
            return this.f25355y.mo1669l(this.f25338p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null && abstractC0747H.mo1654d()) {
            return this.f25355y.mo1671m(this.f25338p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null && abstractC0747H.mo1654d()) {
            return this.f25355y.mo1673n(this.f25338p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f8, float f9, boolean z8) {
        return getScrollingChildHelper().m17865a(f8, f9, z8);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f8, float f9) {
        return getScrollingChildHelper().m17866b(f8, f9);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i8, int i9, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m17867c(i8, i9, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i8, int i9, int i10, int i11, int[] iArr) {
        return getScrollingChildHelper().m17868d(i8, i9, i10, i11, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z8;
        super.draw(canvas);
        ArrayList arrayList = this.f25288A;
        int size = arrayList.size();
        boolean z9 = false;
        for (int i8 = 0; i8 < size; i8++) {
            C0784m c0784m = (C0784m) arrayList.get(i8);
            if (c0784m.f2792q != c0784m.f2794s.getWidth() || c0784m.f2793r != c0784m.f2794s.getHeight()) {
                c0784m.f2792q = c0784m.f2794s.getWidth();
                c0784m.f2793r = c0784m.f2794s.getHeight();
                c0784m.m1787d(0);
            } else if (c0784m.f2774A != 0) {
                if (c0784m.f2795t) {
                    int i9 = c0784m.f2792q;
                    int i10 = c0784m.f2780e;
                    int i11 = i9 - i10;
                    int i12 = c0784m.f2787l;
                    int i13 = c0784m.f2786k;
                    int i14 = i12 - (i13 / 2);
                    StateListDrawable stateListDrawable = c0784m.f2778c;
                    stateListDrawable.setBounds(0, 0, i10, i13);
                    int i15 = c0784m.f2793r;
                    Drawable drawable = c0784m.f2779d;
                    drawable.setBounds(0, 0, c0784m.f2781f, i15);
                    RecyclerView recyclerView = c0784m.f2794s;
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    if (recyclerView.getLayoutDirection() == 1) {
                        drawable.draw(canvas);
                        canvas.translate(i10, i14);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(-1.0f, 1.0f);
                        canvas.translate(-i10, -i14);
                    } else {
                        canvas.translate(i11, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, i14);
                        stateListDrawable.draw(canvas);
                        canvas.translate(-i11, -i14);
                    }
                }
                if (c0784m.f2796u) {
                    int i16 = c0784m.f2793r;
                    int i17 = c0784m.f2784i;
                    int i18 = i16 - i17;
                    int i19 = c0784m.f2790o;
                    int i20 = c0784m.f2789n;
                    int i21 = i19 - (i20 / 2);
                    StateListDrawable stateListDrawable2 = c0784m.f2782g;
                    stateListDrawable2.setBounds(0, 0, i20, i17);
                    int i22 = c0784m.f2792q;
                    Drawable drawable2 = c0784m.f2783h;
                    drawable2.setBounds(0, 0, i22, c0784m.f2785j);
                    canvas.translate(0.0f, i18);
                    drawable2.draw(canvas);
                    canvas.translate(i21, 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-i21, -i18);
                }
            }
        }
        EdgeEffect edgeEffect = this.f25313R;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z8 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f25345t ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f25313R;
            z8 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f25314S;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f25345t) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f25314S;
            z8 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f25315T;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f25345t ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f25315T;
            z8 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f25316U;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f25345t) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f25316U;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z9 = true;
            }
            z8 |= z9;
            canvas.restoreToCount(save4);
        }
        if ((z8 || this.f25317V == null || arrayList.size() <= 0 || !this.f25317V.mo1614f()) ? z8 : true) {
            WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j8) {
        return super.drawChild(canvas, view, j8);
    }

    /* renamed from: e */
    public final void m10757e(AbstractC0762X abstractC0762X) {
        View view = abstractC0762X.f2660a;
        boolean z8 = view.getParent() == this;
        this.f25335o.m1703l(m10734E(view));
        if (abstractC0762X.m1716i()) {
            this.f25341r.m10103q(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z8) {
            this.f25341r.m10101n(view, -1, true);
            return;
        }
        C6062z c6062z = this.f25341r;
        int indexOfChild = ((C0796y) c6062z.f24121n).f2857a.indexOfChild(view);
        if (indexOfChild >= 0) {
            ((C0767b) c6062z.f24122o).m1752Z(indexOfChild);
            c6062z.m10078L(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* renamed from: f */
    public final void m10758f(String str) {
        if (m10737I()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m10773w());
        }
        if (this.f25311P > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m10773w()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x019f, code lost:
    
        if ((r5 * r6) >= 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0169, code lost:
    
        if (r7 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0187, code lost:
    
        if (r5 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x018a, code lost:
    
        if (r7 < 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x018d, code lost:
    
        if (r5 < 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0196, code lost:
    
        if ((r5 * r6) <= 0) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015b  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i8) {
        View view2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        char c6;
        boolean z8;
        this.f25355y.getClass();
        boolean z9 = true;
        boolean z10 = (this.f25353x == null || this.f25355y == null || m10737I() || this.f25304I) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        C0758T c0758t = this.f25338p0;
        C0753N c0753n = this.f25335o;
        if (z10 && (i8 == 2 || i8 == 1)) {
            if (this.f25355y.mo1654d()) {
                if (focusFinder.findNextFocus(this, view, i8 == 2 ? 130 : 33) == null) {
                    z8 = true;
                    if (!z8 && this.f25355y.mo1652c()) {
                        RecyclerView recyclerView = this.f25355y.f2604b;
                        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                        z8 = focusFinder.findNextFocus(this, view, !((recyclerView.getLayoutDirection() != 1) ^ (i8 != 2)) ? 66 : 17) != null;
                    }
                    if (z8) {
                        m10761k();
                        if (m10775y(view) != null) {
                            m10754Z();
                            this.f25355y.mo1635N(view, i8, c0753n, c0758t);
                            m10755a0(false);
                        }
                        return null;
                    }
                    view2 = focusFinder.findNextFocus(this, view, i8);
                    if (view2 == null) {
                    }
                    if (view2 != null) {
                        if (view != null) {
                            int width = view.getWidth();
                            int height = view.getHeight();
                            Rect rect = this.f25347u;
                            rect.set(0, 0, width, height);
                            int width2 = view2.getWidth();
                            int height2 = view2.getHeight();
                            Rect rect2 = this.f25349v;
                            rect2.set(0, 0, width2, height2);
                            offsetDescendantRectToMyCoords(view, rect);
                            offsetDescendantRectToMyCoords(view2, rect2);
                            RecyclerView recyclerView2 = this.f25355y.f2604b;
                            WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
                            if (recyclerView2.getLayoutDirection() != 1) {
                            }
                            i9 = rect.left;
                            i10 = rect2.left;
                            if (i9 >= i10) {
                            }
                            i11 = 1;
                            i12 = rect.top;
                            i13 = rect2.top;
                            if (i12 >= i13) {
                            }
                            c6 = 1;
                            if (i8 == 1) {
                            }
                        }
                        if (z9) {
                        }
                    }
                    z9 = false;
                    if (z9) {
                    }
                }
            }
            z8 = false;
            if (!z8) {
                RecyclerView recyclerView3 = this.f25355y.f2604b;
                WeakHashMap weakHashMap3 = AbstractC10914J.f46500a;
                if (focusFinder.findNextFocus(this, view, !((recyclerView3.getLayoutDirection() != 1) ^ (i8 != 2)) ? 66 : 17) != null) {
                }
            }
            if (z8) {
            }
            view2 = focusFinder.findNextFocus(this, view, i8);
            if (view2 == null) {
            }
            if (view2 != null) {
            }
            z9 = false;
            if (z9) {
            }
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i8);
            if (findNextFocus == null && z10) {
                m10761k();
                if (m10775y(view) != null) {
                    m10754Z();
                    view2 = this.f25355y.mo1635N(view, i8, c0753n, c0758t);
                    m10755a0(false);
                }
                return null;
            }
            view2 = findNextFocus;
            if (view2 == null && !view2.hasFocusable()) {
                if (getFocusedChild() == null) {
                    return super.focusSearch(view, i8);
                }
                m10748T(view2, null);
                return view;
            }
            if (view2 != null && view2 != this && view2 != view && m10775y(view2) != null) {
                if (view != null && m10775y(view) != null) {
                    int width3 = view.getWidth();
                    int height3 = view.getHeight();
                    Rect rect3 = this.f25347u;
                    rect3.set(0, 0, width3, height3);
                    int width22 = view2.getWidth();
                    int height22 = view2.getHeight();
                    Rect rect22 = this.f25349v;
                    rect22.set(0, 0, width22, height22);
                    offsetDescendantRectToMyCoords(view, rect3);
                    offsetDescendantRectToMyCoords(view2, rect22);
                    RecyclerView recyclerView22 = this.f25355y.f2604b;
                    WeakHashMap weakHashMap22 = AbstractC10914J.f46500a;
                    int i14 = recyclerView22.getLayoutDirection() != 1 ? -1 : 1;
                    i9 = rect3.left;
                    i10 = rect22.left;
                    if ((i9 >= i10 || rect3.right <= i10) && rect3.right < rect22.right) {
                        i11 = 1;
                    } else {
                        int i15 = rect3.right;
                        int i16 = rect22.right;
                        i11 = ((i15 > i16 || i9 >= i16) && i9 > i10) ? -1 : 0;
                    }
                    i12 = rect3.top;
                    i13 = rect22.top;
                    if ((i12 >= i13 || rect3.bottom <= i13) && rect3.bottom < rect22.bottom) {
                        c6 = 1;
                    } else {
                        int i17 = rect3.bottom;
                        int i18 = rect22.bottom;
                        c6 = ((i17 > i18 || i12 >= i18) && i12 > i13) ? (char) 65535 : (char) 0;
                    }
                    if (i8 == 1) {
                        if (i8 != 2) {
                            if (i8 != 17) {
                                if (i8 != 33) {
                                    if (i8 != 66) {
                                        if (i8 != 130) {
                                            throw new IllegalArgumentException("Invalid direction: " + i8 + m10773w());
                                        }
                                    }
                                }
                            }
                        } else if (c6 <= 0) {
                            if (c6 == 0) {
                            }
                        }
                    } else if (c6 >= 0) {
                        if (c6 == 0) {
                        }
                    }
                }
                return z9 ? view2 : super.focusSearch(view, i8);
            }
            z9 = false;
            if (z9) {
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null) {
            return abstractC0747H.mo1679q();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m10773w());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null) {
            return abstractC0747H.mo1681r(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m10773w());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC0797z getAdapter() {
        return this.f25353x;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H == null) {
            return super.getBaseline();
        }
        abstractC0747H.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i8, int i9) {
        return super.getChildDrawingOrder(i8, i9);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f25345t;
    }

    public C0764Z getCompatAccessibilityDelegate() {
        return this.f25352w0;
    }

    public AbstractC0742C getEdgeEffectFactory() {
        return this.f25312Q;
    }

    public AbstractC0744E getItemAnimator() {
        return this.f25317V;
    }

    public int getItemDecorationCount() {
        return this.f25288A.size();
    }

    public AbstractC0747H getLayoutManager() {
        return this.f25355y;
    }

    public int getMaxFlingVelocity() {
        return this.f25327i0;
    }

    public int getMinFlingVelocity() {
        return this.f25326h0;
    }

    public long getNanoTime() {
        if (f25284L0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC0749J getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f25330l0;
    }

    public C0752M getRecycledViewPool() {
        return this.f25335o.m1694c();
    }

    public int getScrollState() {
        return this.f25318W;
    }

    /* renamed from: h */
    public final void m10759h() {
        int m10077K = this.f25341r.m10077K();
        for (int i8 = 0; i8 < m10077K; i8++) {
            AbstractC0762X m10724F = m10724F(this.f25341r.m10076J(i8));
            if (!m10724F.m1721n()) {
                m10724F.f2663d = -1;
                m10724F.f2665f = -1;
            }
        }
        C0753N c0753n = this.f25335o;
        ArrayList arrayList = (ArrayList) c0753n.f2633f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            AbstractC0762X abstractC0762X = (AbstractC0762X) arrayList.get(i9);
            abstractC0762X.f2663d = -1;
            abstractC0762X.f2665f = -1;
        }
        ArrayList arrayList2 = (ArrayList) c0753n.f2631d;
        int size2 = arrayList2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            AbstractC0762X abstractC0762X2 = (AbstractC0762X) arrayList2.get(i10);
            abstractC0762X2.f2663d = -1;
            abstractC0762X2.f2665f = -1;
        }
        ArrayList arrayList3 = (ArrayList) c0753n.f2632e;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i11 = 0; i11 < size3; i11++) {
                AbstractC0762X abstractC0762X3 = (AbstractC0762X) ((ArrayList) c0753n.f2632e).get(i11);
                abstractC0762X3.f2663d = -1;
                abstractC0762X3.f2665f = -1;
            }
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m17870f(0);
    }

    /* renamed from: i */
    public final void m10760i(int i8, int i9) {
        boolean z8;
        EdgeEffect edgeEffect = this.f25313R;
        if (edgeEffect == null || edgeEffect.isFinished() || i8 <= 0) {
            z8 = false;
        } else {
            this.f25313R.onRelease();
            z8 = this.f25313R.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f25315T;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i8 < 0) {
            this.f25315T.onRelease();
            z8 |= this.f25315T.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f25314S;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i9 > 0) {
            this.f25314S.onRelease();
            z8 |= this.f25314S.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f25316U;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i9 < 0) {
            this.f25316U.onRelease();
            z8 |= this.f25316U.isFinished();
        }
        if (z8) {
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f25294D;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f25304I;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f46585d;
    }

    /* renamed from: k */
    public final void m10761k() {
        C0178b c0178b = this.f25339q;
        if (!this.f25298F || this.f25308M) {
            int i8 = AbstractC10559i.f44735a;
            Trace.beginSection("RV FullInvalidate");
            m10763m();
            Trace.endSection();
            return;
        }
        if (c0178b.m447r()) {
            c0178b.getClass();
            if (c0178b.m447r()) {
                int i9 = AbstractC10559i.f44735a;
                Trace.beginSection("RV FullInvalidate");
                m10763m();
                Trace.endSection();
            }
        }
    }

    /* renamed from: l */
    public final void m10762l(int i8, int i9) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        setMeasuredDimension(AbstractC0747H.m1623f(i8, paddingRight, getMinimumWidth()), AbstractC0747H.m1623f(i9, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x033b, code lost:
    
        if (((java.util.ArrayList) r20.f25341r.f24123p).contains(getFocusedChild()) == false) goto L195;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10763m() {
        View findViewById;
        C0743D c0743d;
        ?? r3;
        RecyclerView recyclerView;
        boolean m1779g;
        int i8;
        if (this.f25353x == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f25355y == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        C0758T c0758t = this.f25338p0;
        boolean z8 = false;
        c0758t.f2646h = false;
        boolean z9 = this.f25297E0 && !(this.f25299F0 == getWidth() && this.f25301G0 == getHeight());
        this.f25299F0 = 0;
        this.f25301G0 = 0;
        this.f25297E0 = false;
        if (c0758t.f2641c == 1) {
            m10764n();
            this.f25355y.m1668k0(this);
            m10765o();
        } else {
            C0178b c0178b = this.f25339q;
            if ((((ArrayList) c0178b.f633n).isEmpty() || ((ArrayList) c0178b.f632m).isEmpty()) && !z9 && this.f25355y.f2615m == getWidth() && this.f25355y.f2616n == getHeight()) {
                this.f25355y.m1668k0(this);
            } else {
                this.f25355y.m1668k0(this);
                m10765o();
            }
        }
        int i9 = 4;
        c0758t.m1705a(4);
        m10754Z();
        m10740L();
        c0758t.f2641c = 1;
        boolean z10 = c0758t.f2647i;
        C0753N c0753n = this.f25335o;
        C11272S c11272s = this.f25343s;
        if (z10) {
            int m10072F = this.f25341r.m10072F() - 1;
            while (m10072F >= 0) {
                AbstractC0762X m10724F = m10724F(this.f25341r.m10071E(m10072F));
                if (!m10724F.m1721n()) {
                    this.f25353x.getClass();
                    long j8 = m10724F.f2662c;
                    this.f25317V.getClass();
                    C0743D c0743d2 = new C0743D();
                    c0743d2.m1608e(m10724F);
                    AbstractC0762X abstractC0762X = (AbstractC0762X) ((C10833m) c11272s.f47927o).m17393d(j8);
                    if (abstractC0762X == null || abstractC0762X.m1721n()) {
                        c11272s.m18519u(m10724F, c0743d2);
                    } else {
                        C10817H c10817h = (C10817H) c11272s.f47926n;
                        C0778g0 c0778g0 = (C0778g0) c10817h.get(abstractC0762X);
                        boolean z11 = (c0778g0 == null || (c0778g0.f2747a & 1) == 0) ? false : true;
                        C0778g0 c0778g02 = (C0778g0) c10817h.get(m10724F);
                        boolean z12 = (c0778g02 == null || (c0778g02.f2747a & 1) == 0) ? false : true;
                        if (z11 && abstractC0762X == m10724F) {
                            c11272s.m18519u(m10724F, c0743d2);
                        } else {
                            C0743D m18506M = c11272s.m18506M(abstractC0762X, i9);
                            c11272s.m18519u(m10724F, c0743d2);
                            C0743D m18506M2 = c11272s.m18506M(m10724F, 8);
                            if (m18506M == null) {
                                int m10072F2 = this.f25341r.m10072F();
                                int i10 = 0;
                                while (i10 < m10072F2) {
                                    AbstractC0762X m10724F2 = m10724F(this.f25341r.m10071E(i10));
                                    if (m10724F2 == m10724F) {
                                        i8 = m10072F2;
                                    } else {
                                        this.f25353x.getClass();
                                        i8 = m10072F2;
                                        if (m10724F2.f2662c == j8) {
                                            throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + m10724F2 + " \n View Holder 2:" + m10724F + m10773w());
                                        }
                                    }
                                    i10++;
                                    m10072F2 = i8;
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC0762X + " cannot be found but it is necessary for " + m10724F + m10773w());
                            } else {
                                abstractC0762X.m1720m(false);
                                if (z11) {
                                    m10757e(abstractC0762X);
                                }
                                if (abstractC0762X != m10724F) {
                                    if (z12) {
                                        m10757e(m10724F);
                                    }
                                    abstractC0762X.f2666g = m10724F;
                                    m10757e(abstractC0762X);
                                    c0753n.m1703l(abstractC0762X);
                                    m10724F.m1720m(false);
                                    m10724F.f2667h = abstractC0762X;
                                }
                                if (this.f25317V.mo1610a(abstractC0762X, m10724F, m18506M, m18506M2)) {
                                    m10743O();
                                }
                            }
                        }
                    }
                }
                m10072F--;
                i9 = 4;
            }
            C10817H c10817h2 = (C10817H) c11272s.f47926n;
            int i11 = c10817h2.f46025o - 1;
            while (i11 >= 0) {
                AbstractC0762X abstractC0762X2 = (AbstractC0762X) c10817h2.m17372f(i11);
                C0778g0 c0778g03 = (C0778g0) c10817h2.m17373g(i11);
                int i12 = c0778g03.f2747a;
                int i13 = i12 & 3;
                C0796y c0796y = this.f25303H0;
                if (i13 == 3) {
                    RecyclerView recyclerView2 = c0796y.f2857a;
                    recyclerView2.f25355y.m1657e0(abstractC0762X2.f2660a, recyclerView2.f25335o);
                    r3 = z8;
                } else if ((i12 & 1) != 0) {
                    C0743D c0743d3 = c0778g03.f2748b;
                    if (c0743d3 == null) {
                        RecyclerView recyclerView3 = c0796y.f2857a;
                        recyclerView3.f25355y.m1657e0(abstractC0762X2.f2660a, recyclerView3.f25335o);
                        r3 = z8;
                    } else {
                        c0796y.m1825g(abstractC0762X2, c0743d3, c0778g03.f2749c);
                        r3 = z8;
                    }
                } else if ((i12 & 14) == 14) {
                    c0796y.m1824f(abstractC0762X2, c0778g03.f2748b, c0778g03.f2749c);
                    r3 = z8;
                } else if ((i12 & 12) == 12) {
                    C0743D c0743d4 = c0778g03.f2748b;
                    C0743D c0743d5 = c0778g03.f2749c;
                    c0796y.getClass();
                    abstractC0762X2.m1720m(z8);
                    RecyclerView recyclerView4 = c0796y.f2857a;
                    if (!recyclerView4.f25308M) {
                        C0780i c0780i = (C0780i) recyclerView4.f25317V;
                        c0780i.getClass();
                        int i14 = c0743d4.f2589a;
                        int i15 = c0743d5.f2589a;
                        if (i14 == i15 && c0743d4.f2590b == c0743d5.f2590b) {
                            c0780i.m1611c(abstractC0762X2);
                            recyclerView = recyclerView4;
                            m1779g = false;
                        } else {
                            recyclerView = recyclerView4;
                            m1779g = c0780i.m1779g(abstractC0762X2, i14, c0743d4.f2590b, i15, c0743d5.f2590b);
                        }
                        if (m1779g) {
                            recyclerView.m10743O();
                        }
                    } else if (recyclerView4.f25317V.mo1610a(abstractC0762X2, abstractC0762X2, c0743d4, c0743d5)) {
                        recyclerView4.m10743O();
                    }
                    r3 = 0;
                } else {
                    if ((i12 & 4) != 0) {
                        c0743d = null;
                        c0796y.m1825g(abstractC0762X2, c0778g03.f2748b, null);
                    } else {
                        c0743d = null;
                        if ((i12 & 8) != 0) {
                            c0796y.m1824f(abstractC0762X2, c0778g03.f2748b, c0778g03.f2749c);
                        }
                    }
                    r3 = 0;
                    c0778g03.f2747a = r3;
                    c0778g03.f2748b = c0743d;
                    c0778g03.f2749c = c0743d;
                    C0778g0.f2746d.m1230K(c0778g03);
                    i11--;
                    z8 = false;
                }
                c0743d = null;
                c0778g03.f2747a = r3;
                c0778g03.f2748b = c0743d;
                c0778g03.f2749c = c0743d;
                C0778g0.f2746d.m1230K(c0778g03);
                i11--;
                z8 = false;
            }
        }
        View view = null;
        this.f25355y.m1655d0(c0753n);
        c0758t.f2639a = c0758t.f2642d;
        this.f25308M = false;
        this.f25309N = false;
        c0758t.f2647i = false;
        c0758t.f2648j = false;
        this.f25355y.f2607e = false;
        ArrayList arrayList = (ArrayList) c0753n.f2632e;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H.f2612j) {
            abstractC0747H.f2611i = 0;
            abstractC0747H.f2612j = false;
            c0753n.m1704m();
        }
        this.f25355y.mo1646Y(c0758t);
        m10741M(true);
        m10755a0(false);
        ((C10817H) c11272s.f47926n).clear();
        ((C10833m) c11272s.f47927o).m17391b();
        int[] iArr = this.f25354x0;
        int i16 = iArr[0];
        int i17 = iArr[1];
        m10731A(iArr);
        if ((iArr[0] == i16 && iArr[1] == i17) ? false : true) {
            m10768r(0, 0);
        }
        if (this.f25330l0 && this.f25353x != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            if (c0758t.f2650l != -1) {
                this.f25353x.getClass();
            }
            if (this.f25341r.m10072F() > 0) {
                int i18 = c0758t.f2649k;
                int i19 = i18 != -1 ? i18 : 0;
                int m1706b = c0758t.m1706b();
                for (int i20 = i19; i20 < m1706b; i20++) {
                    AbstractC0762X m10732C = m10732C(i20);
                    if (m10732C == null) {
                        break;
                    }
                    View view2 = m10732C.f2660a;
                    if (view2.hasFocusable()) {
                        view = view2;
                        break;
                    }
                }
                int min = Math.min(m1706b, i19) - 1;
                while (true) {
                    if (min < 0) {
                        break;
                    }
                    AbstractC0762X m10732C2 = m10732C(min);
                    if (m10732C2 == null) {
                        break;
                    }
                    View view3 = m10732C2.f2660a;
                    if (view3.hasFocusable()) {
                        view = view3;
                        break;
                    }
                    min--;
                }
            }
            if (view != null) {
                int i21 = c0758t.f2651m;
                if (i21 != -1 && (findViewById = view.findViewById(i21)) != null && findViewById.isFocusable()) {
                    view = findViewById;
                }
                view.requestFocus();
            }
        }
        c0758t.f2650l = -1L;
        c0758t.f2649k = -1;
        c0758t.f2651m = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x03d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10764n() {
        boolean z8;
        AbstractC0762X abstractC0762X;
        View focusedChild;
        int m10733D;
        View view;
        boolean z9;
        C0778g0 c0778g0;
        View m10775y;
        boolean z10;
        int i8;
        int i9;
        boolean z11;
        boolean z12;
        char c6;
        int i10;
        boolean z13;
        boolean z14;
        C0765a m449t;
        int i11;
        int i12;
        C0765a c0765a;
        C0758T c0758t = this.f25338p0;
        c0758t.m1705a(1);
        m10774x(c0758t);
        c0758t.f2646h = false;
        m10754Z();
        C11272S c11272s = this.f25343s;
        ((C10817H) c11272s.f47926n).clear();
        C10833m c10833m = (C10833m) c11272s.f47927o;
        c10833m.m17391b();
        m10740L();
        if (this.f25308M) {
            C0178b c0178b = this.f25339q;
            c0178b.m452w((ArrayList) c0178b.f632m);
            c0178b.m452w((ArrayList) c0178b.f633n);
            if (this.f25309N) {
                this.f25355y.mo1641T();
            }
        }
        if (this.f25317V == null || !this.f25355y.mo1684s0()) {
            this.f25339q.m433d();
        } else {
            C0178b c0178b2 = this.f25339q;
            ArrayList arrayList = (ArrayList) c0178b2.f632m;
            C0445e c0445e = (C0445e) c0178b2.f636q;
            c0445e.getClass();
            while (true) {
                int size = arrayList.size() - 1;
                boolean z15 = false;
                while (true) {
                    i8 = 8;
                    if (size < 0) {
                        size = -1;
                        break;
                    }
                    if (((C0765a) arrayList.get(size)).f2682a == 8) {
                        if (z15) {
                            break;
                        }
                    } else {
                        z15 = true;
                    }
                    size--;
                }
                if (size == -1) {
                    break;
                }
                int i13 = size + 1;
                C0765a c0765a2 = (C0765a) arrayList.get(size);
                C0765a c0765a3 = (C0765a) arrayList.get(i13);
                int i14 = c0765a3.f2682a;
                if (i14 != 1) {
                    C0765a c0765a4 = null;
                    C0178b c0178b3 = (C0178b) c0445e.f1553n;
                    if (i14 == 2) {
                        int i15 = c0765a2.f2683b;
                        int i16 = c0765a2.f2684c;
                        if (i15 < i16) {
                            if (c0765a3.f2683b == i15 && c0765a3.f2684c == i16 - i15) {
                                z13 = false;
                                z14 = true;
                            } else {
                                z13 = false;
                                z14 = false;
                            }
                        } else if (c0765a3.f2683b == i16 + 1 && c0765a3.f2684c == i15 - i16) {
                            z13 = true;
                            z14 = true;
                        } else {
                            z13 = true;
                            z14 = false;
                        }
                        int i17 = c0765a3.f2683b;
                        if (i16 < i17) {
                            c0765a3.f2683b = i17 - 1;
                        } else {
                            int i18 = c0765a3.f2684c;
                            if (i16 < i17 + i18) {
                                c0765a3.f2684c = i18 - 1;
                                c0765a2.f2682a = 2;
                                c0765a2.f2684c = 1;
                                if (c0765a3.f2684c == 0) {
                                    arrayList.remove(i13);
                                    c0178b3.getClass();
                                    ((C0482E) c0178b3.f634o).m1230K(c0765a3);
                                }
                            }
                        }
                        int i19 = c0765a2.f2683b;
                        int i20 = c0765a3.f2683b;
                        if (i19 <= i20) {
                            c0765a3.f2683b = i20 + 1;
                        } else {
                            int i21 = i20 + c0765a3.f2684c;
                            if (i19 < i21) {
                                c0765a4 = c0178b3.m449t(2, i19 + 1, i21 - i19);
                                c0765a3.f2684c = c0765a2.f2683b - c0765a3.f2683b;
                            }
                        }
                        C0765a c0765a5 = c0765a4;
                        if (z14) {
                            arrayList.set(size, c0765a3);
                            arrayList.remove(i13);
                            c0178b3.getClass();
                            ((C0482E) c0178b3.f634o).m1230K(c0765a2);
                        } else {
                            if (z13) {
                                if (c0765a5 != null) {
                                    int i22 = c0765a2.f2683b;
                                    if (i22 > c0765a5.f2683b) {
                                        c0765a2.f2683b = i22 - c0765a5.f2684c;
                                    }
                                    int i23 = c0765a2.f2684c;
                                    if (i23 > c0765a5.f2683b) {
                                        c0765a2.f2684c = i23 - c0765a5.f2684c;
                                    }
                                }
                                int i24 = c0765a2.f2683b;
                                if (i24 > c0765a3.f2683b) {
                                    c0765a2.f2683b = i24 - c0765a3.f2684c;
                                }
                                int i25 = c0765a2.f2684c;
                                if (i25 > c0765a3.f2683b) {
                                    c0765a2.f2684c = i25 - c0765a3.f2684c;
                                }
                            } else {
                                if (c0765a5 != null) {
                                    int i26 = c0765a2.f2683b;
                                    if (i26 >= c0765a5.f2683b) {
                                        c0765a2.f2683b = i26 - c0765a5.f2684c;
                                    }
                                    int i27 = c0765a2.f2684c;
                                    if (i27 >= c0765a5.f2683b) {
                                        c0765a2.f2684c = i27 - c0765a5.f2684c;
                                    }
                                }
                                int i28 = c0765a2.f2683b;
                                if (i28 >= c0765a3.f2683b) {
                                    c0765a2.f2683b = i28 - c0765a3.f2684c;
                                }
                                int i29 = c0765a2.f2684c;
                                if (i29 >= c0765a3.f2683b) {
                                    c0765a2.f2684c = i29 - c0765a3.f2684c;
                                }
                            }
                            arrayList.set(size, c0765a3);
                            if (c0765a2.f2683b != c0765a2.f2684c) {
                                arrayList.set(i13, c0765a2);
                            } else {
                                arrayList.remove(i13);
                            }
                            if (c0765a5 != null) {
                                arrayList.add(size, c0765a5);
                            }
                        }
                    } else if (i14 == 4) {
                        int i30 = c0765a2.f2684c;
                        int i31 = c0765a3.f2683b;
                        if (i30 < i31) {
                            c0765a3.f2683b = i31 - 1;
                        } else {
                            int i32 = c0765a3.f2684c;
                            if (i30 < i31 + i32) {
                                c0765a3.f2684c = i32 - 1;
                                m449t = c0178b3.m449t(4, c0765a2.f2683b, 1);
                                i11 = c0765a2.f2683b;
                                i12 = c0765a3.f2683b;
                                if (i11 > i12) {
                                    c0765a3.f2683b = i12 + 1;
                                } else {
                                    int i33 = i12 + c0765a3.f2684c;
                                    if (i11 < i33) {
                                        int i34 = i33 - i11;
                                        c0765a4 = c0178b3.m449t(4, i11 + 1, i34);
                                        c0765a3.f2684c -= i34;
                                    }
                                }
                                c0765a = c0765a4;
                                arrayList.set(i13, c0765a2);
                                if (c0765a3.f2684c <= 0) {
                                    arrayList.set(size, c0765a3);
                                } else {
                                    arrayList.remove(size);
                                    c0178b3.getClass();
                                    ((C0482E) c0178b3.f634o).m1230K(c0765a3);
                                }
                                if (m449t != null) {
                                    arrayList.add(size, m449t);
                                }
                                if (c0765a == null) {
                                    arrayList.add(size, c0765a);
                                }
                            }
                        }
                        m449t = null;
                        i11 = c0765a2.f2683b;
                        i12 = c0765a3.f2683b;
                        if (i11 > i12) {
                        }
                        c0765a = c0765a4;
                        arrayList.set(i13, c0765a2);
                        if (c0765a3.f2684c <= 0) {
                        }
                        if (m449t != null) {
                        }
                        if (c0765a == null) {
                        }
                    }
                } else {
                    int i35 = c0765a2.f2684c;
                    int i36 = c0765a3.f2683b;
                    int i37 = i35 < i36 ? -1 : 0;
                    int i38 = c0765a2.f2683b;
                    if (i38 < i36) {
                        i37++;
                    }
                    if (i36 <= i38) {
                        c0765a2.f2683b = i38 + c0765a3.f2684c;
                    }
                    int i39 = c0765a3.f2683b;
                    if (i39 <= i35) {
                        c0765a2.f2684c = i35 + c0765a3.f2684c;
                    }
                    c0765a3.f2683b = i39 + i37;
                    arrayList.set(size, c0765a3);
                    arrayList.set(i13, c0765a2);
                }
            }
            int size2 = arrayList.size();
            int i40 = 0;
            while (i40 < size2) {
                C0765a c0765a6 = (C0765a) arrayList.get(i40);
                int i41 = c0765a6.f2682a;
                if (i41 != 1) {
                    C0482E c0482e = (C0482E) c0178b2.f634o;
                    C0796y c0796y = (C0796y) c0178b2.f635p;
                    if (i41 == 2) {
                        i9 = size2;
                        int i42 = c0765a6.f2683b;
                        int i43 = c0765a6.f2684c + i42;
                        int i44 = i42;
                        int i45 = 0;
                        char c8 = 65535;
                        while (i44 < i43) {
                            if (c0796y.m1820b(i44) != null || c0178b2.m432c(i44)) {
                                if (c8 == 0) {
                                    c0178b2.m436g(c0178b2.m449t(2, i42, i45));
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z11;
                                c6 = 1;
                            } else {
                                if (c8 == 1) {
                                    c0178b2.m451v(c0178b2.m449t(2, i42, i45));
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                c6 = 0;
                            }
                            if (z12) {
                                i44 -= i45;
                                i43 -= i45;
                                i45 = 1;
                            } else {
                                i45++;
                            }
                            i44++;
                            c8 = c6;
                        }
                        if (i45 != c0765a6.f2684c) {
                            c0482e.m1230K(c0765a6);
                            c0765a6 = c0178b2.m449t(2, i42, i45);
                        }
                        if (c8 == 0) {
                            c0178b2.m436g(c0765a6);
                        } else {
                            c0178b2.m451v(c0765a6);
                        }
                    } else if (i41 != 4) {
                        if (i41 == i8) {
                            c0178b2.m451v(c0765a6);
                        }
                        i9 = size2;
                    } else {
                        int i46 = c0765a6.f2683b;
                        int i47 = c0765a6.f2684c + i46;
                        int i48 = i46;
                        char c9 = 65535;
                        int i49 = 0;
                        while (i46 < i47) {
                            if (c0796y.m1820b(i46) != null || c0178b2.m432c(i46)) {
                                i10 = size2;
                                if (c9 == 0) {
                                    c0178b2.m436g(c0178b2.m449t(4, i48, i49));
                                    i48 = i46;
                                    i49 = 0;
                                }
                                c9 = 1;
                            } else {
                                i10 = size2;
                                if (c9 == 1) {
                                    c0178b2.m451v(c0178b2.m449t(4, i48, i49));
                                    i48 = i46;
                                    i49 = 0;
                                }
                                c9 = 0;
                            }
                            i49++;
                            i46++;
                            size2 = i10;
                        }
                        i9 = size2;
                        if (i49 != c0765a6.f2684c) {
                            c0482e.m1230K(c0765a6);
                            c0765a6 = c0178b2.m449t(4, i48, i49);
                        }
                        if (c9 == 0) {
                            c0178b2.m436g(c0765a6);
                        } else {
                            c0178b2.m451v(c0765a6);
                        }
                    }
                } else {
                    i9 = size2;
                    c0178b2.m451v(c0765a6);
                }
                i40++;
                size2 = i9;
                i8 = 8;
            }
            arrayList.clear();
        }
        boolean z16 = this.f25344s0 || this.f25346t0;
        if (this.f25298F && this.f25317V != null && ((z10 = this.f25308M) || z16 || this.f25355y.f2607e)) {
            if (!z10) {
                z8 = true;
                C0758T c0758t2 = this.f25338p0;
                c0758t2.f2647i = z8;
                c0758t2.f2648j = (z8 || !z16 || this.f25308M || this.f25317V == null || !this.f25355y.mo1684s0()) ? false : true;
                abstractC0762X = null;
                focusedChild = (this.f25330l0 || !hasFocus() || this.f25353x == null) ? null : getFocusedChild();
                if (focusedChild != null && (m10775y = m10775y(focusedChild)) != null) {
                    abstractC0762X = m10734E(m10775y);
                }
                if (abstractC0762X != null) {
                    c0758t.f2650l = -1L;
                    c0758t.f2649k = -1;
                    c0758t.f2651m = -1;
                } else {
                    this.f25353x.getClass();
                    c0758t.f2650l = -1L;
                    if (!this.f25308M) {
                        if (abstractC0762X.m1714g()) {
                            m10733D = abstractC0762X.f2663d;
                        } else {
                            RecyclerView recyclerView = abstractC0762X.f2676q;
                            if (recyclerView != null) {
                                m10733D = recyclerView.m10733D(abstractC0762X);
                            }
                        }
                        c0758t.f2649k = m10733D;
                        view = abstractC0762X.f2660a;
                        int id = view.getId();
                        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                            view = ((ViewGroup) view).getFocusedChild();
                            if (view.getId() == -1) {
                                id = view.getId();
                            }
                        }
                        c0758t.f2651m = id;
                    }
                    m10733D = -1;
                    c0758t.f2649k = m10733D;
                    view = abstractC0762X.f2660a;
                    int id2 = view.getId();
                    while (!view.isFocused()) {
                        view = ((ViewGroup) view).getFocusedChild();
                        if (view.getId() == -1) {
                        }
                    }
                    c0758t.f2651m = id2;
                }
                c0758t.f2645g = !c0758t.f2647i && this.f25346t0;
                this.f25346t0 = false;
                this.f25344s0 = false;
                c0758t.f2644f = c0758t.f2648j;
                c0758t.f2642d = this.f25353x.mo1827a();
                m10731A(this.f25354x0);
                z9 = c0758t.f2647i;
                C10817H c10817h = (C10817H) c11272s.f47926n;
                if (z9) {
                    int m10072F = this.f25341r.m10072F();
                    for (int i50 = 0; i50 < m10072F; i50++) {
                        AbstractC0762X m10724F = m10724F(this.f25341r.m10071E(i50));
                        if (!m10724F.m1721n()) {
                            if (m10724F.m1712e()) {
                                this.f25353x.getClass();
                            } else {
                                AbstractC0744E abstractC0744E = this.f25317V;
                                AbstractC0744E.m1609b(m10724F);
                                m10724F.m1710c();
                                abstractC0744E.getClass();
                                C0743D c0743d = new C0743D();
                                c0743d.m1608e(m10724F);
                                C0778g0 c0778g02 = (C0778g0) c10817h.get(m10724F);
                                if (c0778g02 == null) {
                                    c0778g02 = C0778g0.m1777a();
                                    c10817h.put(m10724F, c0778g02);
                                }
                                c0778g02.f2748b = c0743d;
                                c0778g02.f2747a |= 4;
                                if (c0758t.f2645g && m10724F.m1717j() && !m10724F.m1714g() && !m10724F.m1721n() && !m10724F.m1712e()) {
                                    this.f25353x.getClass();
                                    c10833m.m17396g(m10724F.f2662c, m10724F);
                                }
                            }
                        }
                    }
                }
                if (c0758t.f2648j) {
                    m10759h();
                } else {
                    int m10077K = this.f25341r.m10077K();
                    for (int i51 = 0; i51 < m10077K; i51++) {
                        AbstractC0762X m10724F2 = m10724F(this.f25341r.m10076J(i51));
                        if (!m10724F2.m1721n() && m10724F2.f2663d == -1) {
                            m10724F2.f2663d = m10724F2.f2662c;
                        }
                    }
                    boolean z17 = c0758t.f2643e;
                    c0758t.f2643e = false;
                    this.f25355y.mo1645X(this.f25335o, c0758t);
                    c0758t.f2643e = z17;
                    for (int i52 = 0; i52 < this.f25341r.m10072F(); i52++) {
                        AbstractC0762X m10724F3 = m10724F(this.f25341r.m10071E(i52));
                        if (!m10724F3.m1721n() && ((c0778g0 = (C0778g0) c10817h.get(m10724F3)) == null || (c0778g0.f2747a & 4) == 0)) {
                            AbstractC0744E.m1609b(m10724F3);
                            boolean z18 = (m10724F3.f2668i & 8192) != 0;
                            AbstractC0744E abstractC0744E2 = this.f25317V;
                            m10724F3.m1710c();
                            abstractC0744E2.getClass();
                            C0743D c0743d2 = new C0743D();
                            c0743d2.m1608e(m10724F3);
                            if (z18) {
                                m10745Q(m10724F3, c0743d2);
                            } else {
                                C0778g0 c0778g03 = (C0778g0) c10817h.get(m10724F3);
                                if (c0778g03 == null) {
                                    c0778g03 = C0778g0.m1777a();
                                    c10817h.put(m10724F3, c0778g03);
                                }
                                c0778g03.f2747a |= 2;
                                c0778g03.f2748b = c0743d2;
                            }
                        }
                    }
                    m10759h();
                }
                m10741M(true);
                m10755a0(false);
                c0758t.f2641c = 2;
            }
            this.f25353x.getClass();
        }
        z8 = false;
        C0758T c0758t22 = this.f25338p0;
        c0758t22.f2647i = z8;
        c0758t22.f2648j = (z8 || !z16 || this.f25308M || this.f25317V == null || !this.f25355y.mo1684s0()) ? false : true;
        abstractC0762X = null;
        if (this.f25330l0) {
        }
        if (focusedChild != null) {
            abstractC0762X = m10734E(m10775y);
        }
        if (abstractC0762X != null) {
        }
        c0758t.f2645g = !c0758t.f2647i && this.f25346t0;
        this.f25346t0 = false;
        this.f25344s0 = false;
        c0758t.f2644f = c0758t.f2648j;
        c0758t.f2642d = this.f25353x.mo1827a();
        m10731A(this.f25354x0);
        z9 = c0758t.f2647i;
        C10817H c10817h2 = (C10817H) c11272s.f47926n;
        if (z9) {
        }
        if (c0758t.f2648j) {
        }
        m10741M(true);
        m10755a0(false);
        c0758t.f2641c = 2;
    }

    /* renamed from: o */
    public final void m10765o() {
        m10754Z();
        m10740L();
        C0758T c0758t = this.f25338p0;
        c0758t.m1705a(6);
        this.f25339q.m433d();
        c0758t.f2642d = this.f25353x.mo1827a();
        c0758t.f2640b = 0;
        if (this.f25337p != null) {
            AbstractC0797z abstractC0797z = this.f25353x;
            int m18602c = AbstractC11375i.m18602c(abstractC0797z.f2859b);
            if (m18602c == 1 ? abstractC0797z.mo1827a() > 0 : m18602c != 2) {
                Parcelable parcelable = this.f25337p.f2638o;
                if (parcelable != null) {
                    this.f25355y.mo1647Z(parcelable);
                }
                this.f25337p = null;
            }
        }
        c0758t.f2644f = false;
        this.f25355y.mo1645X(this.f25335o, c0758t);
        c0758t.f2643e = false;
        c0758t.f2647i = c0758t.f2647i && this.f25317V != null;
        c0758t.f2641c = 4;
        m10741M(true);
        m10755a0(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAttachedToWindow() {
        float f8;
        super.onAttachedToWindow();
        this.f25310O = 0;
        this.f25294D = true;
        this.f25298F = this.f25298F && !isLayoutRequested();
        this.f25335o.m1695d();
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null) {
            abstractC0747H.f2608f = true;
        }
        this.f25350v0 = false;
        if (f25284L0) {
            ThreadLocal threadLocal = RunnableC0787p.f2811q;
            RunnableC0787p runnableC0787p = (RunnableC0787p) threadLocal.get();
            this.f25334n0 = runnableC0787p;
            if (runnableC0787p == null) {
                RunnableC0787p runnableC0787p2 = new RunnableC0787p();
                runnableC0787p2.f2813m = new ArrayList();
                runnableC0787p2.f2816p = new ArrayList();
                this.f25334n0 = runnableC0787p2;
                WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                Display display = getDisplay();
                if (!isInEditMode() && display != null) {
                    f8 = display.getRefreshRate();
                }
                f8 = 60.0f;
                RunnableC0787p runnableC0787p3 = this.f25334n0;
                runnableC0787p3.f2815o = (long) (1.0E9f / f8);
                threadLocal.set(runnableC0787p3);
            }
            this.f25334n0.f2813m.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0753N c0753n;
        RunnableC0787p runnableC0787p;
        super.onDetachedFromWindow();
        AbstractC0744E abstractC0744E = this.f25317V;
        if (abstractC0744E != null) {
            abstractC0744E.mo1613e();
        }
        setScrollState(0);
        RunnableC0761W runnableC0761W = this.f25332m0;
        runnableC0761W.f2658s.removeCallbacks(runnableC0761W);
        runnableC0761W.f2654o.abortAnimation();
        this.f25294D = false;
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null) {
            abstractC0747H.f2608f = false;
            abstractC0747H.mo1634M(this);
        }
        this.f25293C0.clear();
        removeCallbacks(this.f25295D0);
        this.f25343s.getClass();
        while (C0778g0.f2746d.m1238g() != null) {
        }
        int i8 = 0;
        while (true) {
            c0753n = this.f25335o;
            ArrayList arrayList = (ArrayList) c0753n.f2633f;
            if (i8 >= arrayList.size()) {
                break;
            }
            AbstractC10108l.m16115R(((AbstractC0762X) arrayList.get(i8)).f2660a);
            i8++;
        }
        c0753n.m1696e(((RecyclerView) c0753n.f2635h).f25353x, false);
        C0919r c0919r = new C0919r(4, this);
        while (c0919r.hasNext()) {
            ArrayList arrayList2 = AbstractC10108l.m16128g0((View) c0919r.next()).f50226a;
            for (int m2344g0 = AbstractC1148q.m2344g0(arrayList2); -1 < m2344g0; m2344g0--) {
                ((C1608h1) arrayList2.get(m2344g0)).f5649a.m3502e();
            }
        }
        if (!f25284L0 || (runnableC0787p = this.f25334n0) == null) {
            return;
        }
        runnableC0787p.f2813m.remove(this);
        this.f25334n0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f25288A;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C0784m) arrayList.get(i8)).getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f8;
        float f9;
        AbstractC0747H abstractC0747H;
        if (this.f25355y != null && !this.f25304I && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f8 = this.f25355y.mo1654d() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.f25355y.mo1652c()) {
                    f9 = motionEvent.getAxisValue(10);
                    if (f8 == 0.0f || f9 != 0.0f) {
                        int i8 = (int) (f9 * this.f25328j0);
                        int i9 = (int) (f8 * this.f25329k0);
                        abstractC0747H = this.f25355y;
                        if (abstractC0747H == null) {
                            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            return false;
                        }
                        if (!this.f25304I) {
                            int[] iArr = this.f25291B0;
                            iArr[0] = 0;
                            iArr[1] = 0;
                            boolean mo1652c = abstractC0747H.mo1652c();
                            boolean mo1654d = this.f25355y.mo1654d();
                            int i10 = mo1654d ? (mo1652c ? 1 : 0) | 2 : mo1652c ? 1 : 0;
                            float y8 = motionEvent.getY();
                            float x4 = motionEvent.getX();
                            int m10746R = i8 - m10746R(i8, y8);
                            int m10747S = i9 - m10747S(i9, x4);
                            getScrollingChildHelper().m17871g(i10, 1);
                            if (m10766p(mo1652c ? m10746R : 0, mo1654d ? m10747S : 0, 1, this.f25291B0, this.f25358z0)) {
                                m10746R -= iArr[0];
                                m10747S -= iArr[1];
                            }
                            m10750V(mo1652c ? m10746R : 0, mo1654d ? m10747S : 0, motionEvent, 1);
                            RunnableC0787p runnableC0787p = this.f25334n0;
                            if (runnableC0787p != null && (m10746R != 0 || m10747S != 0)) {
                                runnableC0787p.m1793a(this, m10746R, m10747S);
                            }
                            m10756b0(1);
                        }
                    }
                }
                f9 = 0.0f;
                if (f8 == 0.0f) {
                }
                int i82 = (int) (f9 * this.f25328j0);
                int i92 = (int) (f8 * this.f25329k0);
                abstractC0747H = this.f25355y;
                if (abstractC0747H == null) {
                }
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f25355y.mo1654d()) {
                        f8 = -axisValue;
                        f9 = 0.0f;
                        if (f8 == 0.0f) {
                        }
                        int i822 = (int) (f9 * this.f25328j0);
                        int i922 = (int) (f8 * this.f25329k0);
                        abstractC0747H = this.f25355y;
                        if (abstractC0747H == null) {
                        }
                    } else if (this.f25355y.mo1652c()) {
                        f9 = axisValue;
                        f8 = 0.0f;
                        if (f8 == 0.0f) {
                        }
                        int i8222 = (int) (f9 * this.f25328j0);
                        int i9222 = (int) (f8 * this.f25329k0);
                        abstractC0747H = this.f25355y;
                        if (abstractC0747H == null) {
                        }
                    }
                }
                f8 = 0.0f;
                f9 = 0.0f;
                if (f8 == 0.0f) {
                }
                int i82222 = (int) (f9 * this.f25328j0);
                int i92222 = (int) (f8 * this.f25329k0);
                abstractC0747H = this.f25355y;
                if (abstractC0747H == null) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        boolean z9;
        if (!this.f25304I) {
            this.f25292C = null;
            if (m10776z(motionEvent)) {
                m10749U();
                setScrollState(0);
                return true;
            }
            AbstractC0747H abstractC0747H = this.f25355y;
            if (abstractC0747H != null) {
                boolean mo1652c = abstractC0747H.mo1652c();
                boolean mo1654d = this.f25355y.mo1654d();
                if (this.f25320b0 == null) {
                    this.f25320b0 = VelocityTracker.obtain();
                }
                this.f25320b0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f25305J) {
                        this.f25305J = false;
                    }
                    this.f25319a0 = motionEvent.getPointerId(0);
                    int x4 = (int) (motionEvent.getX() + 0.5f);
                    this.f25323e0 = x4;
                    this.f25321c0 = x4;
                    int y8 = (int) (motionEvent.getY() + 0.5f);
                    this.f25324f0 = y8;
                    this.f25322d0 = y8;
                    EdgeEffect edgeEffect = this.f25313R;
                    if (edgeEffect == null || AbstractC6437i.m11015E(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z8 = false;
                    } else {
                        AbstractC6437i.m11020J(this.f25313R, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z8 = true;
                    }
                    EdgeEffect edgeEffect2 = this.f25315T;
                    if (edgeEffect2 != null && AbstractC6437i.m11015E(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
                        AbstractC6437i.m11020J(this.f25315T, 0.0f, motionEvent.getY() / getHeight());
                        z8 = true;
                    }
                    EdgeEffect edgeEffect3 = this.f25314S;
                    if (edgeEffect3 != null && AbstractC6437i.m11015E(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
                        AbstractC6437i.m11020J(this.f25314S, 0.0f, motionEvent.getX() / getWidth());
                        z8 = true;
                    }
                    EdgeEffect edgeEffect4 = this.f25316U;
                    if (edgeEffect4 != null && AbstractC6437i.m11015E(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
                        AbstractC6437i.m11020J(this.f25316U, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                        z8 = true;
                    }
                    if (z8 || this.f25318W == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        m10756b0(1);
                    }
                    int[] iArr = this.f25289A0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i8 = mo1652c;
                    if (mo1654d) {
                        i8 = (mo1652c ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().m17871g(i8, 0);
                } else if (actionMasked == 1) {
                    this.f25320b0.clear();
                    m10756b0(0);
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f25319a0);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f25319a0 + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x8 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y9 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.f25318W != 1) {
                        int i9 = x8 - this.f25321c0;
                        int i10 = y9 - this.f25322d0;
                        if (mo1652c == 0 || Math.abs(i9) <= this.f25325g0) {
                            z9 = false;
                        } else {
                            this.f25323e0 = x8;
                            z9 = true;
                        }
                        if (mo1654d && Math.abs(i10) > this.f25325g0) {
                            this.f25324f0 = y9;
                            z9 = true;
                        }
                        if (z9) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    m10749U();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f25319a0 = motionEvent.getPointerId(actionIndex);
                    int x9 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f25323e0 = x9;
                    this.f25321c0 = x9;
                    int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f25324f0 = y10;
                    this.f25322d0 = y10;
                } else if (actionMasked == 6) {
                    m10742N(motionEvent);
                }
                if (this.f25318W == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int i12 = AbstractC10559i.f44735a;
        Trace.beginSection("RV OnLayout");
        m10763m();
        Trace.endSection();
        this.f25298F = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H == null) {
            m10762l(i8, i9);
            return;
        }
        boolean mo1630G = abstractC0747H.mo1630G();
        boolean z8 = false;
        C0758T c0758t = this.f25338p0;
        if (!mo1630G) {
            if (this.f25296E) {
                this.f25355y.f2604b.m10762l(i8, i9);
                return;
            }
            if (c0758t.f2648j) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            AbstractC0797z abstractC0797z = this.f25353x;
            if (abstractC0797z != null) {
                c0758t.f2642d = abstractC0797z.mo1827a();
            } else {
                c0758t.f2642d = 0;
            }
            m10754Z();
            this.f25355y.f2604b.m10762l(i8, i9);
            m10755a0(false);
            c0758t.f2644f = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i8);
        int mode2 = View.MeasureSpec.getMode(i9);
        this.f25355y.f2604b.m10762l(i8, i9);
        if (mode == 1073741824 && mode2 == 1073741824) {
            z8 = true;
        }
        this.f25297E0 = z8;
        if (z8 || this.f25353x == null) {
            return;
        }
        if (c0758t.f2641c == 1) {
            m10764n();
        }
        this.f25355y.m1670l0(i8, i9);
        c0758t.f2646h = true;
        m10765o();
        this.f25355y.m1674n0(i8, i9);
        if (this.f25355y.mo1680q0()) {
            this.f25355y.m1670l0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            c0758t.f2646h = true;
            m10765o();
            this.f25355y.m1674n0(i8, i9);
        }
        this.f25299F0 = getMeasuredWidth();
        this.f25301G0 = getMeasuredHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i8, Rect rect) {
        if (m10737I()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i8, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0757S)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0757S c0757s = (C0757S) parcelable;
        this.f25337p = c0757s;
        super.onRestoreInstanceState(c0757s.f50852m);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0757S c0757s = new C0757S(super.onSaveInstanceState());
        C0757S c0757s2 = this.f25337p;
        if (c0757s2 != null) {
            c0757s.f2638o = c0757s2.f2638o;
            return c0757s;
        }
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null) {
            c0757s.f2638o = abstractC0747H.mo1649a0();
            return c0757s;
        }
        c0757s.f2638o = null;
        return c0757s;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        if (i8 == i10 && i9 == i11) {
            return;
        }
        this.f25316U = null;
        this.f25314S = null;
        this.f25315T = null;
        this.f25313R = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x03a7, code lost:
    
        if (r3 == 0) goto L218;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x038b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0210  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        int i8;
        int i9;
        RunnableC0761W runnableC0761W;
        float f8;
        float f9;
        boolean z9;
        if (!this.f25304I && !this.f25305J) {
            C0784m c0784m = this.f25292C;
            if (c0784m == null) {
                z8 = motionEvent.getAction() == 0 ? false : m10776z(motionEvent);
            } else {
                if (c0784m.f2797v != 0) {
                    if (motionEvent.getAction() == 0) {
                        boolean m1786b = c0784m.m1786b(motionEvent.getX(), motionEvent.getY());
                        boolean m1785a = c0784m.m1785a(motionEvent.getX(), motionEvent.getY());
                        if (m1786b || m1785a) {
                            if (m1785a) {
                                c0784m.f2798w = 1;
                                c0784m.f2791p = (int) motionEvent.getX();
                            } else if (m1786b) {
                                c0784m.f2798w = 2;
                                c0784m.f2788m = (int) motionEvent.getY();
                            }
                            c0784m.m1787d(2);
                        }
                    } else if (motionEvent.getAction() == 1 && c0784m.f2797v == 2) {
                        c0784m.f2788m = 0.0f;
                        c0784m.f2791p = 0.0f;
                        c0784m.m1787d(1);
                        c0784m.f2798w = 0;
                    } else if (motionEvent.getAction() == 2 && c0784m.f2797v == 2) {
                        c0784m.m1788e();
                        int i10 = c0784m.f2798w;
                        int i11 = c0784m.f2777b;
                        if (i10 == 1) {
                            float x4 = motionEvent.getX();
                            int[] iArr = c0784m.f2800y;
                            iArr[0] = i11;
                            int i12 = c0784m.f2792q - i11;
                            iArr[1] = i12;
                            float max = Math.max(i11, Math.min(i12, x4));
                            if (Math.abs(c0784m.f2790o - max) >= 2.0f) {
                                int m1784c = C0784m.m1784c(c0784m.f2791p, max, iArr, c0784m.f2794s.computeHorizontalScrollRange(), c0784m.f2794s.computeHorizontalScrollOffset(), c0784m.f2792q);
                                if (m1784c != 0) {
                                    c0784m.f2794s.scrollBy(m1784c, 0);
                                }
                                c0784m.f2791p = max;
                            }
                        }
                        if (c0784m.f2798w == 2) {
                            float y8 = motionEvent.getY();
                            int[] iArr2 = c0784m.f2799x;
                            iArr2[0] = i11;
                            int i13 = c0784m.f2793r - i11;
                            iArr2[1] = i13;
                            float max2 = Math.max(i11, Math.min(i13, y8));
                            if (Math.abs(c0784m.f2787l - max2) >= 2.0f) {
                                int m1784c2 = C0784m.m1784c(c0784m.f2788m, max2, iArr2, c0784m.f2794s.computeVerticalScrollRange(), c0784m.f2794s.computeVerticalScrollOffset(), c0784m.f2793r);
                                if (m1784c2 != 0) {
                                    c0784m.f2794s.scrollBy(0, m1784c2);
                                }
                                c0784m.f2788m = max2;
                            }
                        }
                    }
                }
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.f25292C = null;
                }
                z8 = true;
            }
            if (z8) {
                m10749U();
                setScrollState(0);
                return true;
            }
            AbstractC0747H abstractC0747H = this.f25355y;
            if (abstractC0747H != null) {
                boolean mo1652c = abstractC0747H.mo1652c();
                boolean mo1654d = this.f25355y.mo1654d();
                if (this.f25320b0 == null) {
                    this.f25320b0 = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr3 = this.f25289A0;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.offsetLocation(iArr3[0], iArr3[1]);
                if (actionMasked == 0) {
                    this.f25319a0 = motionEvent.getPointerId(0);
                    int x8 = (int) (motionEvent.getX() + 0.5f);
                    this.f25323e0 = x8;
                    this.f25321c0 = x8;
                    int y9 = (int) (motionEvent.getY() + 0.5f);
                    this.f25324f0 = y9;
                    this.f25322d0 = y9;
                    int i14 = mo1652c;
                    if (mo1654d) {
                        i14 = (mo1652c ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().m17871g(i14, 0);
                } else {
                    if (actionMasked == 1) {
                        this.f25320b0.addMovement(obtain);
                        VelocityTracker velocityTracker = this.f25320b0;
                        int i15 = this.f25327i0;
                        velocityTracker.computeCurrentVelocity(1000, i15);
                        float f10 = mo1652c != 0 ? -this.f25320b0.getXVelocity(this.f25319a0) : 0.0f;
                        float f11 = mo1654d ? -this.f25320b0.getYVelocity(this.f25319a0) : 0.0f;
                        if (f10 != 0.0f || f11 != 0.0f) {
                            int i16 = (int) f10;
                            int i17 = (int) f11;
                            AbstractC0747H abstractC0747H2 = this.f25355y;
                            if (abstractC0747H2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.f25304I) {
                                boolean mo1652c2 = abstractC0747H2.mo1652c();
                                boolean mo1654d2 = this.f25355y.mo1654d();
                                int i18 = this.f25326h0;
                                if (mo1652c2 == 0 || Math.abs(i16) < i18) {
                                    i16 = 0;
                                }
                                if (!mo1654d2 || Math.abs(i17) < i18) {
                                    i17 = 0;
                                }
                                if (i16 != 0 || i17 != 0) {
                                    if (i16 != 0) {
                                        EdgeEffect edgeEffect = this.f25313R;
                                        if (edgeEffect == null || AbstractC6437i.m11015E(edgeEffect) == 0.0f) {
                                            EdgeEffect edgeEffect2 = this.f25315T;
                                            if (edgeEffect2 != null && AbstractC6437i.m11015E(edgeEffect2) != 0.0f) {
                                                if (m10752X(this.f25315T, i16, getWidth())) {
                                                    this.f25315T.onAbsorb(i16);
                                                    i16 = 0;
                                                }
                                                i8 = i16;
                                                i16 = 0;
                                            }
                                        } else {
                                            int i19 = -i16;
                                            if (m10752X(this.f25313R, i19, getWidth())) {
                                                this.f25313R.onAbsorb(i19);
                                                i16 = 0;
                                            }
                                            i8 = i16;
                                            i16 = 0;
                                        }
                                        if (i17 != 0) {
                                            EdgeEffect edgeEffect3 = this.f25314S;
                                            if (edgeEffect3 == null || AbstractC6437i.m11015E(edgeEffect3) == 0.0f) {
                                                EdgeEffect edgeEffect4 = this.f25316U;
                                                if (edgeEffect4 != null && AbstractC6437i.m11015E(edgeEffect4) != 0.0f) {
                                                    if (m10752X(this.f25316U, i17, getHeight())) {
                                                        this.f25316U.onAbsorb(i17);
                                                        i17 = 0;
                                                    }
                                                    i9 = 0;
                                                }
                                            } else {
                                                int i20 = -i17;
                                                if (m10752X(this.f25314S, i20, getHeight())) {
                                                    this.f25314S.onAbsorb(i20);
                                                    i17 = 0;
                                                }
                                                i9 = 0;
                                            }
                                            runnableC0761W = this.f25332m0;
                                            if (i8 == 0 || i17 != 0) {
                                                int i21 = -i15;
                                                i8 = Math.max(i21, Math.min(i8, i15));
                                                i17 = Math.max(i21, Math.min(i17, i15));
                                                runnableC0761W.m1707a(i8, i17);
                                            }
                                            if (i16 == 0 || i9 != 0) {
                                                f8 = i16;
                                                f9 = i9;
                                                if (!dispatchNestedPreFling(f8, f9)) {
                                                    boolean z10 = mo1652c2 != 0 || mo1654d2;
                                                    dispatchNestedFling(f8, f9, z10);
                                                    int i22 = mo1652c2;
                                                    if (z10) {
                                                        if (mo1654d2) {
                                                            i22 = (mo1652c2 ? 1 : 0) | 2;
                                                        }
                                                        getScrollingChildHelper().m17871g(i22, 1);
                                                        int i23 = -i15;
                                                        runnableC0761W.m1707a(Math.max(i23, Math.min(i16, i15)), Math.max(i23, Math.min(i9, i15)));
                                                        m10749U();
                                                    }
                                                }
                                            } else {
                                                if (i8 == 0) {
                                                }
                                                m10749U();
                                            }
                                            obtain.recycle();
                                            return true;
                                        }
                                        i9 = i17;
                                        i17 = 0;
                                        runnableC0761W = this.f25332m0;
                                        if (i8 == 0) {
                                        }
                                        int i212 = -i15;
                                        i8 = Math.max(i212, Math.min(i8, i15));
                                        i17 = Math.max(i212, Math.min(i17, i15));
                                        runnableC0761W.m1707a(i8, i17);
                                        if (i16 == 0) {
                                        }
                                        f8 = i16;
                                        f9 = i9;
                                        if (!dispatchNestedPreFling(f8, f9)) {
                                        }
                                    }
                                    i8 = 0;
                                    if (i17 != 0) {
                                    }
                                    i9 = i17;
                                    i17 = 0;
                                    runnableC0761W = this.f25332m0;
                                    if (i8 == 0) {
                                    }
                                    int i2122 = -i15;
                                    i8 = Math.max(i2122, Math.min(i8, i15));
                                    i17 = Math.max(i2122, Math.min(i17, i15));
                                    runnableC0761W.m1707a(i8, i17);
                                    if (i16 == 0) {
                                    }
                                    f8 = i16;
                                    f9 = i9;
                                    if (!dispatchNestedPreFling(f8, f9)) {
                                    }
                                }
                            }
                        }
                        setScrollState(0);
                        m10749U();
                        obtain.recycle();
                        return true;
                    }
                    if (actionMasked == 2) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f25319a0);
                        if (findPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f25319a0 + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x9 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                        int y10 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                        int i24 = this.f25323e0 - x9;
                        int i25 = this.f25324f0 - y10;
                        if (this.f25318W != 1) {
                            if (mo1652c != 0) {
                                i24 = i24 > 0 ? Math.max(0, i24 - this.f25325g0) : Math.min(0, i24 + this.f25325g0);
                                if (i24 != 0) {
                                    z9 = true;
                                    if (mo1654d) {
                                        i25 = i25 > 0 ? Math.max(0, i25 - this.f25325g0) : Math.min(0, i25 + this.f25325g0);
                                        if (i25 != 0) {
                                            z9 = true;
                                        }
                                    }
                                    if (z9) {
                                        setScrollState(1);
                                    }
                                }
                            }
                            z9 = false;
                            if (mo1654d) {
                            }
                            if (z9) {
                            }
                        }
                        if (this.f25318W == 1) {
                            int[] iArr4 = this.f25291B0;
                            iArr4[0] = 0;
                            iArr4[1] = 0;
                            int m10746R = i24 - m10746R(i24, motionEvent.getY());
                            int m10747S = i25 - m10747S(i25, motionEvent.getX());
                            boolean m10766p = m10766p(mo1652c != 0 ? m10746R : 0, mo1654d ? m10747S : 0, 0, this.f25291B0, this.f25358z0);
                            int[] iArr5 = this.f25358z0;
                            if (m10766p) {
                                m10746R -= iArr4[0];
                                m10747S -= iArr4[1];
                                iArr3[0] = iArr3[0] + iArr5[0];
                                iArr3[1] = iArr3[1] + iArr5[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int i26 = m10746R;
                            int i27 = m10747S;
                            this.f25323e0 = x9 - iArr5[0];
                            this.f25324f0 = y10 - iArr5[1];
                            if (m10750V(mo1652c != 0 ? i26 : 0, mo1654d ? i27 : 0, motionEvent, 0)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            RunnableC0787p runnableC0787p = this.f25334n0;
                            if (runnableC0787p != null && (i26 != 0 || i27 != 0)) {
                                runnableC0787p.m1793a(this, i26, i27);
                            }
                        }
                    } else if (actionMasked == 3) {
                        m10749U();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.f25319a0 = motionEvent.getPointerId(actionIndex);
                        int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.f25323e0 = x10;
                        this.f25321c0 = x10;
                        int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.f25324f0 = y11;
                        this.f25322d0 = y11;
                    } else if (actionMasked == 6) {
                        m10742N(motionEvent);
                    }
                }
                this.f25320b0.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public final boolean m10766p(int i8, int i9, int i10, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m17867c(i8, i9, i10, iArr, iArr2);
    }

    /* renamed from: q */
    public final void m10767q(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        getScrollingChildHelper().m17868d(i8, i9, i10, i11, iArr, i12, iArr2);
    }

    /* renamed from: r */
    public final void m10768r(int i8, int i9) {
        this.f25311P++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i8, scrollY - i9);
        AbstractC0750K abstractC0750K = this.f25340q0;
        if (abstractC0750K != null) {
            abstractC0750K.mo1690a(this);
        }
        ArrayList arrayList = this.f25342r0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC0750K) this.f25342r0.get(size)).mo1690a(this);
            }
        }
        this.f25311P--;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z8) {
        AbstractC0762X m10724F = m10724F(view);
        if (m10724F != null) {
            if (m10724F.m1716i()) {
                m10724F.f2668i &= -257;
            } else if (!m10724F.m1721n()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + m10724F + m10773w());
            }
        }
        view.clearAnimation();
        m10724F(view);
        super.removeDetachedView(view, z8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.f25355y.getClass();
        if (!m10737I() && view2 != null) {
            m10748T(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z8) {
        return this.f25355y.m1660g0(this, view, rect, z8, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z8) {
        ArrayList arrayList = this.f25290B;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C0784m) arrayList.get(i8)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z8);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f25300G != 0 || this.f25304I) {
            this.f25302H = true;
        } else {
            super.requestLayout();
        }
    }

    /* renamed from: s */
    public final void m10769s() {
        if (this.f25316U != null) {
            return;
        }
        ((C0759U) this.f25312Q).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f25316U = edgeEffect;
        if (this.f25345t) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i8, int i9) {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f25304I) {
            return;
        }
        boolean mo1652c = abstractC0747H.mo1652c();
        boolean mo1654d = this.f25355y.mo1654d();
        if (mo1652c || mo1654d) {
            if (!mo1652c) {
                i8 = 0;
            }
            if (!mo1654d) {
                i9 = 0;
            }
            m10750V(i8, i9, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i8, int i9) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!m10737I()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f25306K |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(C0764Z c0764z) {
        this.f25352w0 = c0764z;
        AbstractC10914J.m17774h(this, c0764z);
    }

    public void setAdapter(AbstractC0797z abstractC0797z) {
        setLayoutFrozen(false);
        AbstractC0797z abstractC0797z2 = this.f25353x;
        C0755P c0755p = this.f25333n;
        if (abstractC0797z2 != null) {
            abstractC0797z2.f2858a.unregisterObserver(c0755p);
            this.f25353x.getClass();
        }
        AbstractC0744E abstractC0744E = this.f25317V;
        if (abstractC0744E != null) {
            abstractC0744E.mo1613e();
        }
        AbstractC0747H abstractC0747H = this.f25355y;
        C0753N c0753n = this.f25335o;
        if (abstractC0747H != null) {
            abstractC0747H.m1653c0(c0753n);
            this.f25355y.m1655d0(c0753n);
        }
        ((ArrayList) c0753n.f2631d).clear();
        c0753n.m1697f();
        C0178b c0178b = this.f25339q;
        c0178b.m452w((ArrayList) c0178b.f632m);
        c0178b.m452w((ArrayList) c0178b.f633n);
        AbstractC0797z abstractC0797z3 = this.f25353x;
        this.f25353x = abstractC0797z;
        if (abstractC0797z != null) {
            abstractC0797z.f2858a.registerObserver(c0755p);
        }
        AbstractC0747H abstractC0747H2 = this.f25355y;
        if (abstractC0747H2 != null) {
            abstractC0747H2.mo1633L();
        }
        AbstractC0797z abstractC0797z4 = this.f25353x;
        ((ArrayList) c0753n.f2631d).clear();
        c0753n.m1697f();
        c0753n.m1696e(abstractC0797z3, true);
        C0752M m1694c = c0753n.m1694c();
        if (abstractC0797z3 != null) {
            m1694c.f2626b--;
        }
        if (m1694c.f2626b == 0) {
            int i8 = 0;
            while (true) {
                SparseArray sparseArray = m1694c.f2625a;
                if (i8 >= sparseArray.size()) {
                    break;
                }
                C0751L c0751l = (C0751L) sparseArray.valueAt(i8);
                ArrayList arrayList = c0751l.f2621a;
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList.get(i9);
                    i9++;
                    AbstractC10108l.m16115R(((AbstractC0762X) obj).f2660a);
                }
                c0751l.f2621a.clear();
                i8++;
            }
        }
        if (abstractC0797z4 != null) {
            m1694c.f2626b++;
        }
        c0753n.m1695d();
        this.f25338p0.f2643e = true;
        m10744P(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC0741B interfaceC0741B) {
        if (interfaceC0741B == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z8) {
        if (z8 != this.f25345t) {
            this.f25316U = null;
            this.f25314S = null;
            this.f25315T = null;
            this.f25313R = null;
        }
        this.f25345t = z8;
        super.setClipToPadding(z8);
        if (this.f25298F) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(AbstractC0742C abstractC0742C) {
        abstractC0742C.getClass();
        this.f25312Q = abstractC0742C;
        this.f25316U = null;
        this.f25314S = null;
        this.f25315T = null;
        this.f25313R = null;
    }

    public void setHasFixedSize(boolean z8) {
        this.f25296E = z8;
    }

    public void setItemAnimator(AbstractC0744E abstractC0744E) {
        AbstractC0744E abstractC0744E2 = this.f25317V;
        if (abstractC0744E2 != null) {
            abstractC0744E2.mo1613e();
            this.f25317V.f2591a = null;
        }
        this.f25317V = abstractC0744E;
        if (abstractC0744E != null) {
            abstractC0744E.f2591a = this.f25348u0;
        }
    }

    public void setItemViewCacheSize(int i8) {
        C0753N c0753n = this.f25335o;
        c0753n.f2629b = i8;
        c0753n.m1704m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z8) {
        suppressLayout(z8);
    }

    public void setLayoutManager(AbstractC0747H abstractC0747H) {
        RecyclerView recyclerView;
        if (abstractC0747H == this.f25355y) {
            return;
        }
        setScrollState(0);
        RunnableC0761W runnableC0761W = this.f25332m0;
        runnableC0761W.f2658s.removeCallbacks(runnableC0761W);
        runnableC0761W.f2654o.abortAnimation();
        AbstractC0747H abstractC0747H2 = this.f25355y;
        C0753N c0753n = this.f25335o;
        if (abstractC0747H2 != null) {
            AbstractC0744E abstractC0744E = this.f25317V;
            if (abstractC0744E != null) {
                abstractC0744E.mo1613e();
            }
            this.f25355y.m1653c0(c0753n);
            this.f25355y.m1655d0(c0753n);
            ((ArrayList) c0753n.f2631d).clear();
            c0753n.m1697f();
            if (this.f25294D) {
                AbstractC0747H abstractC0747H3 = this.f25355y;
                abstractC0747H3.f2608f = false;
                abstractC0747H3.mo1634M(this);
            }
            this.f25355y.m1676o0(null);
            this.f25355y = null;
        } else {
            ((ArrayList) c0753n.f2631d).clear();
            c0753n.m1697f();
        }
        C6062z c6062z = this.f25341r;
        ((C0767b) c6062z.f24122o).m1751Y();
        ArrayList arrayList = (ArrayList) c6062z.f24123p;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = ((C0796y) c6062z.f24121n).f2857a;
            if (size < 0) {
                break;
            }
            AbstractC0762X m10724F = m10724F((View) arrayList.get(size));
            if (m10724F != null) {
                int i8 = m10724F.f2674o;
                if (recyclerView.m10737I()) {
                    m10724F.f2675p = i8;
                    recyclerView.f25293C0.add(m10724F);
                } else {
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    m10724F.f2660a.setImportantForAccessibility(i8);
                }
                m10724F.f2674o = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = recyclerView.getChildAt(i9);
            m10724F(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f25355y = abstractC0747H;
        if (abstractC0747H != null) {
            if (abstractC0747H.f2604b != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC0747H + " is already attached to a RecyclerView:" + abstractC0747H.f2604b.m10773w());
            }
            abstractC0747H.m1676o0(this);
            if (this.f25294D) {
                this.f25355y.f2608f = true;
            }
        }
        c0753n.m1704m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z8) {
        C10950k scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f46585d) {
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            AbstractC10906B.m17746j(scrollingChildHelper.f46584c);
        }
        scrollingChildHelper.f46585d = z8;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC0750K abstractC0750K) {
        this.f25340q0 = abstractC0750K;
    }

    public void setPreserveFocusAfterLayout(boolean z8) {
        this.f25330l0 = z8;
    }

    public void setRecycledViewPool(C0752M c0752m) {
        C0753N c0753n = this.f25335o;
        RecyclerView recyclerView = (RecyclerView) c0753n.f2635h;
        c0753n.m1696e(recyclerView.f25353x, false);
        if (((C0752M) c0753n.f2634g) != null) {
            r2.f2626b--;
        }
        c0753n.f2634g = c0752m;
        if (c0752m != null && recyclerView.getAdapter() != null) {
            ((C0752M) c0753n.f2634g).f2626b++;
        }
        c0753n.m1695d();
    }

    public void setScrollState(int i8) {
        if (i8 == this.f25318W) {
            return;
        }
        this.f25318W = i8;
        if (i8 != 2) {
            RunnableC0761W runnableC0761W = this.f25332m0;
            runnableC0761W.f2658s.removeCallbacks(runnableC0761W);
            runnableC0761W.f2654o.abortAnimation();
        }
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null) {
            abstractC0747H.mo1651b0(i8);
        }
        ArrayList arrayList = this.f25342r0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC0750K) this.f25342r0.get(size)).getClass();
            }
        }
    }

    public void setScrollingTouchSlop(int i8) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i8 != 0) {
            if (i8 == 1) {
                this.f25325g0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i8 + "; using default value");
        }
        this.f25325g0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC0760V abstractC0760V) {
        this.f25335o.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i8) {
        return getScrollingChildHelper().m17871g(i8, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().m17872h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z8) {
        if (z8 != this.f25304I) {
            m10758f("Do not suppressLayout in layout or scroll");
            if (!z8) {
                this.f25304I = false;
                if (this.f25302H && this.f25355y != null && this.f25353x != null) {
                    requestLayout();
                }
                this.f25302H = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f25304I = true;
            this.f25305J = true;
            setScrollState(0);
            RunnableC0761W runnableC0761W = this.f25332m0;
            runnableC0761W.f2658s.removeCallbacks(runnableC0761W);
            runnableC0761W.f2654o.abortAnimation();
        }
    }

    /* renamed from: t */
    public final void m10770t() {
        if (this.f25313R != null) {
            return;
        }
        ((C0759U) this.f25312Q).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f25313R = edgeEffect;
        if (this.f25345t) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* renamed from: u */
    public final void m10771u() {
        if (this.f25315T != null) {
            return;
        }
        ((C0759U) this.f25312Q).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f25315T = edgeEffect;
        if (this.f25345t) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* renamed from: v */
    public final void m10772v() {
        if (this.f25314S != null) {
            return;
        }
        ((C0759U) this.f25312Q).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f25314S = edgeEffect;
        if (this.f25345t) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* renamed from: w */
    public final String m10773w() {
        return " " + super.toString() + ", adapter:" + this.f25353x + ", layout:" + this.f25355y + ", context:" + getContext();
    }

    /* renamed from: x */
    public final void m10774x(C0758T c0758t) {
        if (getScrollState() != 2) {
            c0758t.getClass();
            return;
        }
        OverScroller overScroller = this.f25332m0.f2654o;
        overScroller.getFinalX();
        overScroller.getCurrX();
        c0758t.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View m10775y(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10776z(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f25290B;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0784m c0784m = (C0784m) arrayList.get(i8);
            int i9 = c0784m.f2797v;
            if (i9 == 1) {
                boolean m1786b = c0784m.m1786b(motionEvent.getX(), motionEvent.getY());
                boolean m1785a = c0784m.m1785a(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (m1786b || m1785a)) {
                    if (m1785a) {
                        c0784m.f2798w = 1;
                        c0784m.f2791p = (int) motionEvent.getX();
                    } else if (m1786b) {
                        c0784m.f2798w = 2;
                        c0784m.f2788m = (int) motionEvent.getY();
                    }
                    c0784m.m1787d(2);
                    if (action == 3) {
                        this.f25292C = c0784m;
                        return true;
                    }
                }
            } else {
                if (i9 != 2) {
                    continue;
                }
                if (action == 3) {
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0747H abstractC0747H = this.f25355y;
        if (abstractC0747H != null) {
            return abstractC0747H.mo1683s(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m10773w());
    }

    public void setOnFlingListener(AbstractC0749J abstractC0749J) {
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC0754O interfaceC0754O) {
    }
}
