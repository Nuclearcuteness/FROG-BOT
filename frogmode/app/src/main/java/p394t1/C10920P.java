package p394t1;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: t1.P */
/* loaded from: classes3.dex */
public final class C10920P {

    /* renamed from: a */
    public final WeakReference f46515a;

    public C10920P(View view) {
        this.f46515a = new WeakReference(view);
    }

    /* renamed from: a */
    public final void m17779a(float f8) {
        View view = (View) this.f46515a.get();
        if (view != null) {
            view.animate().alpha(f8);
        }
    }

    /* renamed from: b */
    public final void m17780b() {
        View view = (View) this.f46515a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: c */
    public final void m17781c(long j8) {
        View view = (View) this.f46515a.get();
        if (view != null) {
            view.animate().setDuration(j8);
        }
    }

    /* renamed from: d */
    public final void m17782d(InterfaceC10921Q interfaceC10921Q) {
        View view = (View) this.f46515a.get();
        if (view != null) {
            if (interfaceC10921Q != null) {
                view.animate().setListener(new C10919O(interfaceC10921Q, view, 0));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* renamed from: e */
    public final void m17783e(float f8) {
        View view = (View) this.f46515a.get();
        if (view != null) {
            view.animate().translationY(f8);
        }
    }
}
