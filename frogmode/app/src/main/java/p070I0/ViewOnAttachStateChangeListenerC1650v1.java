package p070I0;

import android.view.View;
import p188W.C5168w0;

/* renamed from: I0.v1 */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1650v1 implements View.OnAttachStateChangeListener {

    /* renamed from: m */
    public final /* synthetic */ View f5718m;

    /* renamed from: n */
    public final /* synthetic */ C5168w0 f5719n;

    public ViewOnAttachStateChangeListenerC1650v1(View view, C5168w0 c5168w0) {
        this.f5718m = view;
        this.f5719n = c5168w0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f5718m.removeOnAttachStateChangeListener(this);
        this.f5719n.m8648w();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
