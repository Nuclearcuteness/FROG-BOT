package p394t1;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: t1.p */
/* loaded from: classes3.dex */
public final class ViewTreeObserverOnPreDrawListenerC10960p implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: m */
    public final View f46593m;

    /* renamed from: n */
    public ViewTreeObserver f46594n;

    /* renamed from: o */
    public final Runnable f46595o;

    public ViewTreeObserverOnPreDrawListenerC10960p(View view, Runnable runnable) {
        this.f46593m = view;
        this.f46594n = view.getViewTreeObserver();
        this.f46595o = runnable;
    }

    /* renamed from: a */
    public static void m17879a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC10960p viewTreeObserverOnPreDrawListenerC10960p = new ViewTreeObserverOnPreDrawListenerC10960p(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC10960p);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC10960p);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f46594n.isAlive();
        View view = this.f46593m;
        if (isAlive) {
            this.f46594n.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f46595o.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f46594n = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f46594n.isAlive();
        View view2 = this.f46593m;
        if (isAlive) {
            this.f46594n.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
