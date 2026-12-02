package p070I0;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.InterfaceC6230w;
import com.frogmode.skeleton.R;
import java.lang.ref.WeakReference;
import p004A3.C0143q;
import p017C.C0417q;
import p025C7.C0471c;
import p041E6.C0916o;
import p062H0.InterfaceC1395m0;
import p093K6.C2724k;
import p093K6.InterfaceC2723j;
import p106M1.AbstractC2997b;
import p188W.AbstractC5161t;
import p188W.C5112U;
import p188W.C5155q;
import p188W.C5168w0;
import p188W.EnumC5156q0;
import p188W.InterfaceC5114V;
import p195W6.C5457x;
import p213Y6.AbstractC5779a;
import p261e0.C6928a;
import p293h7.AbstractC7635F;
import p293h7.C7676d0;
import p295i0.C7723b;
import p295i0.InterfaceC7740s;
import p302i7.AbstractC8384f;
import p302i7.C8383e;
import p333m0.AbstractC10108l;
import p340m7.C10207e;

/* renamed from: I0.a */
/* loaded from: classes.dex */
public abstract class AbstractC1585a extends ViewGroup {

    /* renamed from: m */
    public WeakReference f5588m;

    /* renamed from: n */
    public IBinder f5589n;

    /* renamed from: o */
    public C1547H1 f5590o;

    /* renamed from: p */
    public AbstractC5161t f5591p;

    /* renamed from: q */
    public C0417q f5592q;

    /* renamed from: r */
    public boolean f5593r;

    /* renamed from: s */
    public boolean f5594s;

    /* renamed from: t */
    public boolean f5595t;

    public AbstractC1585a(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC1530C viewOnAttachStateChangeListenerC1530C = new ViewOnAttachStateChangeListenerC1530C(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1530C);
        C1608h1 c1608h1 = new C1608h1(this);
        AbstractC10108l.m16128g0(this).f50226a.add(c1608h1);
        this.f5592q = new C0417q(this, viewOnAttachStateChangeListenerC1530C, c1608h1, 5);
    }

    private final void setParentContext(AbstractC5161t abstractC5161t) {
        if (this.f5591p != abstractC5161t) {
            this.f5591p = abstractC5161t;
            if (abstractC5161t != null) {
                this.f5588m = null;
            }
            C1547H1 c1547h1 = this.f5590o;
            if (c1547h1 != null) {
                c1547h1.m3286a();
                this.f5590o = null;
                if (isAttachedToWindow()) {
                    m3503f();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f5589n != iBinder) {
            this.f5589n = iBinder;
            this.f5588m = null;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        m3500c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        m3500c();
        return super.addViewInLayout(view, i8, layoutParams);
    }

    /* renamed from: b */
    public abstract void mo3499b(int i8, C5155q c5155q);

    /* renamed from: c */
    public final void m3500c() {
        if (this.f5594s) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    /* renamed from: d */
    public final void m3501d() {
        if (this.f5591p == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        m3503f();
    }

    /* renamed from: e */
    public final void m3502e() {
        C1547H1 c1547h1 = this.f5590o;
        if (c1547h1 != null) {
            c1547h1.m3286a();
        }
        this.f5590o = null;
        requestLayout();
    }

    /* renamed from: f */
    public final void m3503f() {
        if (this.f5590o == null) {
            try {
                this.f5594s = true;
                this.f5590o = AbstractC1553J1.m3291a(this, m3506i(), new C6928a(new C0143q(6, this), true, -656146368));
            } finally {
                this.f5594s = false;
            }
        }
    }

    /* renamed from: g */
    public void mo3504g(int i8, int i9, int i10, boolean z8, int i11) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i10 - i8) - getPaddingRight(), (i11 - i9) - getPaddingBottom());
        }
    }

    public final boolean getHasComposition() {
        return this.f5590o != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f5593r;
    }

    /* renamed from: h */
    public void mo3505h(int i8, int i9) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i8, i9);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i8) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i8)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i9) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i9)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final AbstractC5161t m3506i() {
        C5168w0 c5168w0;
        InterfaceC2723j interfaceC2723j;
        C1613j0 c1613j0;
        int i8 = 2;
        AbstractC5161t abstractC5161t = this.f5591p;
        if (abstractC5161t == null) {
            abstractC5161t = AbstractC1535D1.m3275b(this);
            if (abstractC5161t == null) {
                for (ViewParent parent = getParent(); abstractC5161t == null && (parent instanceof View); parent = parent.getParent()) {
                    abstractC5161t = AbstractC1535D1.m3275b((View) parent);
                }
            }
            if (abstractC5161t != null) {
                AbstractC5161t abstractC5161t2 = (!(abstractC5161t instanceof C5168w0) || ((EnumC5156q0) ((C5168w0) abstractC5161t).f20853r.getValue()).compareTo(EnumC5156q0.f20768n) > 0) ? abstractC5161t : null;
                if (abstractC5161t2 != null) {
                    this.f5588m = new WeakReference(abstractC5161t2);
                }
            } else {
                abstractC5161t = null;
            }
            if (abstractC5161t == null) {
                WeakReference weakReference = this.f5588m;
                if (weakReference == null || (abstractC5161t = (AbstractC5161t) weakReference.get()) == null || ((abstractC5161t instanceof C5168w0) && ((EnumC5156q0) ((C5168w0) abstractC5161t).f20853r.getValue()).compareTo(EnumC5156q0.f20768n) <= 0)) {
                    abstractC5161t = null;
                }
                if (abstractC5161t == null) {
                    if (!isAttachedToWindow()) {
                        AbstractC5779a.m9577U("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                        throw null;
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    AbstractC5161t m3275b = AbstractC1535D1.m3275b(view);
                    if (m3275b == null) {
                        ((C1641s1) AbstractC1647u1.f5714a.get()).getClass();
                        C2724k c2724k = C2724k.f9706m;
                        C0916o c0916o = C1607h0.f5637y;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            interfaceC2723j = (InterfaceC2723j) C1607h0.f5637y.getValue();
                        } else {
                            interfaceC2723j = (InterfaceC2723j) C1607h0.f5638z.get();
                            if (interfaceC2723j == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        InterfaceC2723j mo3362t = interfaceC2723j.mo3362t(c2724k);
                        InterfaceC5114V interfaceC5114V = (InterfaceC5114V) mo3362t.mo3363z(C5112U.f20647n);
                        if (interfaceC5114V != null) {
                            C1613j0 c1613j02 = new C1613j0(interfaceC5114V);
                            C0471c c0471c = (C0471c) c1613j02.f5655o;
                            synchronized (c0471c.f1651c) {
                                c0471c.f1650b = false;
                                c1613j0 = c1613j02;
                            }
                        } else {
                            c1613j0 = 0;
                        }
                        C5457x c5457x = new C5457x();
                        InterfaceC2723j interfaceC2723j2 = (InterfaceC7740s) mo3362t.mo3363z(C7723b.f31598B);
                        if (interfaceC2723j2 == null) {
                            interfaceC2723j2 = new C1559M0();
                            c5457x.f22113m = interfaceC2723j2;
                        }
                        if (c1613j0 != 0) {
                            c2724k = c1613j0;
                        }
                        InterfaceC2723j mo3362t2 = mo3362t.mo3362t(c2724k).mo3362t(interfaceC2723j2);
                        c5168w0 = new C5168w0(mo3362t2);
                        c5168w0.m8642B();
                        C10207e m13221b = AbstractC7635F.m13221b(mo3362t2);
                        InterfaceC6230w m10577f = AbstractC6195S.m10577f(view);
                        AbstractC2997b mo3697h = m10577f != null ? m10577f.mo3697h() : null;
                        if (mo3697h == null) {
                            AbstractC5779a.m9578V("ViewTreeLifecycleOwner not found from " + view);
                            throw null;
                        }
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1650v1(view, c5168w0));
                        mo3697h.mo5282a(new C1526A1(m13221b, c1613j0, c5168w0, c5457x, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, c5168w0);
                        C7676d0 c7676d0 = C7676d0.f31505m;
                        Handler handler = view.getHandler();
                        int i9 = AbstractC8384f.f36050a;
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1530C(i8, AbstractC7635F.m13243x(c7676d0, new C8383e(handler, "windowRecomposer cleanup", false).f36049r, null, new C1644t1(c5168w0, view, null), 2)));
                    } else {
                        if (!(m3275b instanceof C5168w0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        c5168w0 = (C5168w0) m3275b;
                    }
                    C5168w0 c5168w02 = ((EnumC5156q0) c5168w0.f20853r.getValue()).compareTo(EnumC5156q0.f20768n) > 0 ? c5168w0 : null;
                    if (c5168w02 != null) {
                        this.f5588m = new WeakReference(c5168w02);
                    }
                    return c5168w0;
                }
            }
        }
        return abstractC5161t;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f5595t || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            m3503f();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        mo3504g(i8, i9, i10, z8, i11);
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        m3503f();
        mo3505h(i8, i9);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i8) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i8);
    }

    public final void setParentCompositionContext(AbstractC5161t abstractC5161t) {
        setParentContext(abstractC5161t);
    }

    public final void setShowLayoutBounds(boolean z8) {
        this.f5593r = z8;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C1660z) ((InterfaceC1395m0) childAt)).setShowLayoutBounds(z8);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z8) {
        super.setTransitionGroup(z8);
        this.f5595t = true;
    }

    public final void setViewCompositionStrategy(InterfaceC1611i1 interfaceC1611i1) {
        C0417q c0417q = this.f5592q;
        if (c0417q != null) {
            c0417q.mo15a();
        }
        ((AbstractC1577W) interfaceC1611i1).getClass();
        ViewOnAttachStateChangeListenerC1530C viewOnAttachStateChangeListenerC1530C = new ViewOnAttachStateChangeListenerC1530C(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1530C);
        C1608h1 c1608h1 = new C1608h1(this);
        AbstractC10108l.m16128g0(this).f50226a.add(c1608h1);
        this.f5592q = new C0417q(this, viewOnAttachStateChangeListenerC1530C, c1608h1, 5);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i8) {
        m3500c();
        super.addView(view, i8);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i8, ViewGroup.LayoutParams layoutParams, boolean z8) {
        m3500c();
        return super.addViewInLayout(view, i8, layoutParams, z8);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i8, int i9) {
        m3500c();
        super.addView(view, i8, i9);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m3500c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        m3500c();
        super.addView(view, i8, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
