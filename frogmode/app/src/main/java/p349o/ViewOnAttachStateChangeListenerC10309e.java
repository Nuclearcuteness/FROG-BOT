package p349o;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: o.e */
/* loaded from: classes3.dex */
public final class ViewOnAttachStateChangeListenerC10309e implements View.OnAttachStateChangeListener {

    /* renamed from: m */
    public final /* synthetic */ int f44003m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC10325u f44004n;

    public /* synthetic */ ViewOnAttachStateChangeListenerC10309e(AbstractC10325u abstractC10325u, int i8) {
        this.f44003m = i8;
        this.f44004n = abstractC10325u;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i8 = this.f44003m;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f44003m) {
            case 0:
                ViewOnKeyListenerC10311g viewOnKeyListenerC10311g = (ViewOnKeyListenerC10311g) this.f44004n;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC10311g.f44017J;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC10311g.f44017J = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC10311g.f44017J.removeGlobalOnLayoutListener(viewOnKeyListenerC10311g.f44027u);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                ViewOnKeyListenerC10302D viewOnKeyListenerC10302D = (ViewOnKeyListenerC10302D) this.f44004n;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC10302D.f43962A;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC10302D.f43962A = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC10302D.f43962A.removeGlobalOnLayoutListener(viewOnKeyListenerC10302D.f43975u);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    /* renamed from: a */
    private final void m16487a(View view) {
    }

    /* renamed from: b */
    private final void m16488b(View view) {
    }
}
