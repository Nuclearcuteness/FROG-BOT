package p071I1;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.anilili.MainActivity;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.WeakHashMap;
import p063H1.AbstractC1420a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p300i5.AbstractC7972S3;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10974z;
import p394t1.C10955m0;

/* renamed from: I1.z */
/* loaded from: classes.dex */
public final class C1715z extends FrameLayout {

    /* renamed from: m */
    public final ArrayList f6101m;

    /* renamed from: n */
    public final ArrayList f6102n;

    /* renamed from: o */
    public View.OnApplyWindowInsetsListener f6103o;

    /* renamed from: p */
    public boolean f6104p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1715z(Context context, AttributeSet attributeSet, AbstractC1675M abstractC1675M) {
        super(context, attributeSet);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(attributeSet, "attrs");
        AbstractC5444k.m9028h(abstractC1675M, "fm");
        this.f6101m = new ArrayList();
        this.f6102n = new ArrayList();
        this.f6104p = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i8 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1420a.f4941b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        AbstractComponentCallbacksC1710u m3617C = abstractC1675M.m3617C(id);
        if (classAttribute != null && m3617C == null) {
            if (id == -1) {
                throw new IllegalStateException(AbstractC5147m.m8443n("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            C1668F m3620G = abstractC1675M.m3620G();
            context.getClassLoader();
            AbstractComponentCallbacksC1710u m3603a = m3620G.m3603a(classAttribute);
            AbstractC5444k.m9027g(m3603a, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            m3603a.f6051J = id;
            m3603a.f6052K = id;
            m3603a.f6053L = string;
            m3603a.f6047F = abstractC1675M;
            C1713x c1713x = abstractC1675M.f5893w;
            m3603a.f6048G = c1713x;
            m3603a.f6058Q = true;
            if ((c1713x == null ? null : c1713x.f6092n) != null) {
                m3603a.f6058Q = true;
            }
            C1688a c1688a = new C1688a(abstractC1675M);
            c1688a.f5968o = true;
            m3603a.f6059R = this;
            m3603a.f6043B = true;
            c1688a.m3710f(getId(), m3603a, string);
            if (c1688a.f5960g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            AbstractC1675M abstractC1675M2 = c1688a.f5970q;
            if (abstractC1675M2.f5893w != null && !abstractC1675M2.f5864J) {
                abstractC1675M2.m3665z(true);
                C1688a c1688a2 = abstractC1675M2.f5878h;
                if (c1688a2 != null) {
                    c1688a2.f5971r = false;
                    c1688a2.m3708d();
                    if (AbstractC1675M.m3610J(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + abstractC1675M2.f5878h + " as part of execSingleAction for action " + c1688a);
                    }
                    abstractC1675M2.f5878h.m3709e(false, false);
                    abstractC1675M2.f5878h.mo3608a(abstractC1675M2.f5866L, abstractC1675M2.f5867M);
                    ArrayList arrayList = abstractC1675M2.f5878h.f5954a;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList.get(i9);
                        i9++;
                        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = ((C1683V) obj).f5935b;
                        if (abstractComponentCallbacksC1710u != null) {
                            abstractComponentCallbacksC1710u.f6086y = false;
                        }
                    }
                    abstractC1675M2.f5878h = null;
                }
                c1688a.mo3608a(abstractC1675M2.f5866L, abstractC1675M2.f5867M);
                abstractC1675M2.f5872b = true;
                try {
                    abstractC1675M2.m3629T(abstractC1675M2.f5866L, abstractC1675M2.f5867M);
                    abstractC1675M2.m3641d();
                    abstractC1675M2.m3644e0();
                    abstractC1675M2.m3661v();
                    ((HashMap) abstractC1675M2.f5873c.f26250b).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    abstractC1675M2.m3641d();
                    throw th;
                }
            }
        }
        ArrayList m11381m = abstractC1675M.f5873c.m11381m();
        int size2 = m11381m.size();
        while (i8 < size2) {
            Object obj2 = m11381m.get(i8);
            i8++;
            int i10 = ((C1682U) obj2).m3682j().f6052K;
            getId();
        }
    }

    /* renamed from: a */
    public final void m3761a(View view) {
        if (this.f6102n.contains(view)) {
            this.f6101m.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        AbstractC5444k.m9028h(view, "child");
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof AbstractComponentCallbacksC1710u ? (AbstractComponentCallbacksC1710u) tag : null) != null) {
            super.addView(view, i8, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        C10955m0 c10955m0;
        AbstractC5444k.m9028h(windowInsets, "insets");
        C10955m0 m17875c = C10955m0.m17875c(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f6103o;
        if (onApplyWindowInsetsListener != null) {
            c10955m0 = C10955m0.m17875c(null, AbstractC7972S3.m13576G(onApplyWindowInsetsListener, this, windowInsets));
        } else {
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            WindowInsets m17876b = m17875c.m17876b();
            if (m17876b != null) {
                WindowInsets m17895b = AbstractC10974z.m17895b(this, m17876b);
                if (!m17895b.equals(m17876b)) {
                    m17875c = C10955m0.m17875c(this, m17895b);
                }
            }
            c10955m0 = m17875c;
        }
        if (!c10955m0.f46590a.mo17854n()) {
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
                WindowInsets m17876b2 = c10955m0.m17876b();
                if (m17876b2 != null) {
                    WindowInsets m17894a = AbstractC10974z.m17894a(childAt, m17876b2);
                    if (!m17894a.equals(m17876b2)) {
                        C10955m0.m17875c(childAt, m17894a);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC5444k.m9028h(canvas, "canvas");
        if (this.f6104p) {
            ArrayList arrayList = this.f6101m;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j8) {
        AbstractC5444k.m9028h(canvas, "canvas");
        AbstractC5444k.m9028h(view, "child");
        if (this.f6104p) {
            ArrayList arrayList = this.f6101m;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j8);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        AbstractC5444k.m9028h(view, "view");
        this.f6102n.remove(view);
        if (this.f6101m.remove(view)) {
            this.f6104p = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends AbstractComponentCallbacksC1710u> F getFragment() {
        MainActivity mainActivity;
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u;
        AbstractC1675M abstractC1675M;
        View view = this;
        while (true) {
            mainActivity = null;
            if (view == null) {
                abstractComponentCallbacksC1710u = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            abstractComponentCallbacksC1710u = tag instanceof AbstractComponentCallbacksC1710u ? (AbstractComponentCallbacksC1710u) tag : null;
            if (abstractComponentCallbacksC1710u != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (abstractComponentCallbacksC1710u == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof MainActivity) {
                    mainActivity = (MainActivity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (mainActivity == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            abstractC1675M = ((C1713x) mainActivity.f26528G.f990n).f6095q;
        } else {
            if (abstractComponentCallbacksC1710u.f6048G == null || !abstractComponentCallbacksC1710u.f6084w) {
                throw new IllegalStateException("The Fragment " + abstractComponentCallbacksC1710u + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            abstractC1675M = abstractComponentCallbacksC1710u.m3749i();
        }
        return (F) abstractC1675M.m3617C(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        AbstractC5444k.m9028h(windowInsets, "insets");
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                AbstractC5444k.m9027g(childAt, "view");
                m3761a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        AbstractC5444k.m9028h(view, "view");
        m3761a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i8) {
        View childAt = getChildAt(i8);
        AbstractC5444k.m9027g(childAt, "view");
        m3761a(childAt);
        super.removeViewAt(i8);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        AbstractC5444k.m9028h(view, "view");
        m3761a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i8, int i9) {
        int i10 = i8 + i9;
        for (int i11 = i8; i11 < i10; i11++) {
            View childAt = getChildAt(i11);
            AbstractC5444k.m9027g(childAt, "view");
            m3761a(childAt);
        }
        super.removeViews(i8, i9);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i8, int i9) {
        int i10 = i8 + i9;
        for (int i11 = i8; i11 < i10; i11++) {
            View childAt = getChildAt(i11);
            AbstractC5444k.m9027g(childAt, "view");
            m3761a(childAt);
        }
        super.removeViewsInLayout(i8, i9);
    }

    public final void setDrawDisappearingViewsLast(boolean z8) {
        this.f6104p = z8;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        AbstractC5444k.m9028h(onApplyWindowInsetsListener, "listener");
        this.f6103o = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        AbstractC5444k.m9028h(view, "view");
        if (view.getParent() == this) {
            this.f6102n.add(view);
        }
        super.startViewTransition(view);
    }
}
