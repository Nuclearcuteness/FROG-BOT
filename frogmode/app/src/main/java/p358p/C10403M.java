package p358p;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import p349o.ViewTreeObserverOnGlobalLayoutListenerC10308d;

/* renamed from: p.M */
/* loaded from: classes3.dex */
public final class C10403M implements PopupWindow.OnDismissListener {

    /* renamed from: m */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC10308d f44343m;

    /* renamed from: n */
    public final /* synthetic */ C10405N f44344n;

    public C10403M(C10405N c10405n, ViewTreeObserverOnGlobalLayoutListenerC10308d viewTreeObserverOnGlobalLayoutListenerC10308d) {
        this.f44344n = c10405n;
        this.f44343m = viewTreeObserverOnGlobalLayoutListenerC10308d;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f44344n.f44359S.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f44343m);
        }
    }
}
