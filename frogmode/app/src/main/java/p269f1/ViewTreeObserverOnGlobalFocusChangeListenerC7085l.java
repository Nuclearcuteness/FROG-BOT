package p269f1;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.p231ui.focus.C6094b;
import p009B0.C0287d;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.InterfaceC1395m0;
import p070I0.C1660z;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p264e5.C7019t0;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10102f;
import p342n0.C10263v;
import p342n0.InterfaceC10248g;
import p342n0.InterfaceC10251j;
import p342n0.InterfaceC10254m;

/* renamed from: f1.l */
/* loaded from: classes3.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC7085l extends AbstractC7737p implements InterfaceC10254m, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {

    /* renamed from: z */
    public View f28493z;

    @Override // p342n0.InterfaceC10254m
    /* renamed from: o */
    public final void mo2996o(InterfaceC10251j interfaceC10251j) {
        interfaceC10251j.mo3055d(false);
        interfaceC10251j.mo3057f(new C7019t0(1, this, ViewTreeObserverOnGlobalFocusChangeListenerC7085l.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 2));
        interfaceC10251j.mo3059h(new C7019t0(1, this, ViewTreeObserverOnGlobalFocusChangeListenerC7085l.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 3));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (AbstractC1382g.m3016q(this).f4673v == null) {
            return;
        }
        View m12404c = AbstractC7082i.m12404c(this);
        InterfaceC10248g focusOwner = ((C1660z) AbstractC1382g.m3017r(this)).getFocusOwner();
        InterfaceC1395m0 m3017r = AbstractC1382g.m3017r(this);
        boolean z8 = (view == null || view.equals(m3017r) || !AbstractC7082i.m12402a(m12404c, view)) ? false : true;
        boolean z9 = (view2 == null || view2.equals(m3017r) || !AbstractC7082i.m12402a(m12404c, view2)) ? false : true;
        if (z8 && z9) {
            this.f28493z = view2;
            return;
        }
        if (!z9) {
            if (!z8) {
                this.f28493z = null;
                return;
            }
            this.f28493z = null;
            if (m12409y0().m16374z0().m16368b()) {
                ((C6094b) focusOwner).m10259a(8, false, false);
                return;
            }
            return;
        }
        this.f28493z = view2;
        C10263v m12409y0 = m12409y0();
        if (m12409y0.m16374z0().m16367a()) {
            return;
        }
        C0287d c0287d = ((C6094b) focusOwner).f24520h;
        try {
            if (c0287d.f934a) {
                C0287d.m640a(c0287d);
            }
            c0287d.f934a = true;
            AbstractC10102f.m16071s0(m12409y0);
            C0287d.m641b(c0287d);
        } catch (Throwable th) {
            C0287d.m641b(c0287d);
            throw th;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        AbstractC7082i.m12404c(this).addOnAttachStateChangeListener(this);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        AbstractC7082i.m12404c(this).removeOnAttachStateChangeListener(this);
        this.f28493z = null;
    }

    /* renamed from: y0 */
    public final C10263v m12409y0() {
        AbstractC7737p abstractC7737p = this.f31625m;
        if (!abstractC7737p.f31637y) {
            AbstractC5779a.m9577U("visitLocalDescendants called on an unattached node");
            throw null;
        }
        if ((abstractC7737p.f31628p & 1024) != 0) {
            boolean z8 = false;
            for (AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31630r) {
                if ((abstractC7737p2.f31627o & 1024) != 0) {
                    AbstractC7737p abstractC7737p3 = abstractC7737p2;
                    C5707d c5707d = null;
                    while (abstractC7737p3 != null) {
                        if (abstractC7737p3 instanceof C10263v) {
                            C10263v c10263v = (C10263v) abstractC7737p3;
                            if (z8) {
                                return c10263v;
                            }
                            z8 = true;
                        } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                            int i8 = 0;
                            for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                if ((abstractC7737p4.f31627o & 1024) != 0) {
                                    i8++;
                                    if (i8 == 1) {
                                        abstractC7737p3 = abstractC7737p4;
                                    } else {
                                        if (c5707d == null) {
                                            c5707d = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC7737p3 != null) {
                                            c5707d.m9502b(abstractC7737p3);
                                            abstractC7737p3 = null;
                                        }
                                        c5707d.m9502b(abstractC7737p4);
                                    }
                                }
                            }
                            if (i8 == 1) {
                            }
                        }
                        abstractC7737p3 = AbstractC1382g.m3003d(c5707d);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }
}
