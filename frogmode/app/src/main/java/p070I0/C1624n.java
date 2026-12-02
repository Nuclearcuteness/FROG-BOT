package p070I0;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p231ui.focus.C6094b;
import com.google.android.gms.internal.cast.AbstractC6577C;
import p004A3.C0109A;
import p008B.C0208P;
import p028D1.RunnableC0550v;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10108l;
import p342n0.C10243b;
import p342n0.InterfaceC10248g;
import p350o0.C10334d;
import p433y0.C12054a;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: I0.n */
/* loaded from: classes.dex */
public final class C1624n extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f5683n;

    /* renamed from: o */
    public final /* synthetic */ C1660z f5684o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1624n(C1660z c1660z, int i8) {
        super(1);
        this.f5683n = i8;
        this.f5684o = c1660z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C10243b c10243b;
        switch (this.f5683n) {
            case 0:
                int i8 = ((C12054a) obj).f50848a;
                C1660z c1660z = this.f5684o;
                boolean z8 = true;
                if (i8 == 1) {
                    z8 = c1660z.isInTouchMode();
                } else if (i8 != 2) {
                    z8 = false;
                } else if (c1660z.isInTouchMode()) {
                    z8 = c1660z.requestFocusFromTouch();
                }
                return Boolean.valueOf(z8);
            case 1:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                C1660z c1660z2 = this.f5684o;
                c1660z2.getClass();
                long m19544u = AbstractC12295c.m19544u(keyEvent);
                if (C12293a.m19504a(m19544u, C12293a.f51945r)) {
                    c10243b = new C10243b(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (C12293a.m19504a(m19544u, C12293a.f51933f)) {
                    c10243b = new C10243b(4);
                } else if (C12293a.m19504a(m19544u, C12293a.f51932e)) {
                    c10243b = new C10243b(3);
                } else {
                    c10243b = C12293a.m19504a(m19544u, C12293a.f51930c) ? true : C12293a.m19504a(m19544u, C12293a.f51950w) ? new C10243b(5) : C12293a.m19504a(m19544u, C12293a.f51931d) ? true : C12293a.m19504a(m19544u, C12293a.f51951x) ? new C10243b(6) : C12293a.m19504a(m19544u, C12293a.f51934g) ? true : C12293a.m19504a(m19544u, C12293a.f51946s) ? true : C12293a.m19504a(m19544u, C12293a.f51927I) ? new C10243b(7) : C12293a.m19504a(m19544u, C12293a.f51929b) ? true : C12293a.m19504a(m19544u, C12293a.f51948u) ? new C10243b(8) : null;
                }
                if (c10243b != null) {
                    if (AbstractC12295c.m19546w(keyEvent) == 2) {
                        C10334d m3574A = c1660z2.m3574A();
                        InterfaceC10248g focusOwner = c1660z2.getFocusOwner();
                        C0109A c0109a = new C0109A(9, c10243b);
                        int i9 = c10243b.f43688a;
                        Boolean m10261c = ((C6094b) focusOwner).m10261c(i9, m3574A, c0109a);
                        if (m10261c != null ? m10261c.booleanValue() : true) {
                            return Boolean.TRUE;
                        }
                        if (!(i9 == 1 || i9 == 2)) {
                            return Boolean.FALSE;
                        }
                        Integer m16144w0 = AbstractC10108l.m16144w0(i9);
                        if (m16144w0 == null) {
                            throw new IllegalStateException("Invalid focus direction");
                        }
                        int intValue = m16144w0.intValue();
                        Rect m11704Q = m3574A != null ? AbstractC6577C.m11704Q(m3574A) : null;
                        if (m11704Q == null) {
                            throw new IllegalStateException("Invalid rect");
                        }
                        View view = c1660z2;
                        while (true) {
                            if (view != null) {
                                FocusFinder focusFinder = FocusFinder.getInstance();
                                View rootView = c1660z2.getRootView();
                                AbstractC5444k.m9026f(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                                view = focusFinder.findNextFocus((ViewGroup) rootView, view, intValue);
                                if (view != null) {
                                    if (!view.equals(c1660z2)) {
                                        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                                            if (parent == c1660z2) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                view = null;
                            }
                        }
                        if (AbstractC5444k.m9023c(view, c1660z2)) {
                            view = null;
                        }
                        if (view != null && AbstractC10108l.m16141t0(view, Integer.valueOf(intValue), m11704Q)) {
                            return Boolean.TRUE;
                        }
                        if (!((C6094b) c1660z2.getFocusOwner()).m10259a(i9, false, false)) {
                            return Boolean.TRUE;
                        }
                        Boolean m10261c2 = ((C6094b) c1660z2.getFocusOwner()).m10261c(i9, null, new C0208P(6, c10243b));
                        return Boolean.valueOf(m10261c2 != null ? m10261c2.booleanValue() : true);
                    }
                }
                return Boolean.FALSE;
            default:
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj;
                C1660z c1660z3 = this.f5684o;
                Handler handler = c1660z3.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC5040a.mo15a();
                } else {
                    Handler handler2 = c1660z3.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0550v(2, interfaceC5040a));
                    }
                }
                return C0900B.f3255a;
        }
    }
}
