package p358p;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* renamed from: p.t0 */
/* loaded from: classes3.dex */
public final class RunnableC10480t0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f44560m;

    /* renamed from: n */
    public final /* synthetic */ AbstractViewOnTouchListenerC10482u0 f44561n;

    public /* synthetic */ RunnableC10480t0(AbstractViewOnTouchListenerC10482u0 abstractViewOnTouchListenerC10482u0, int i8) {
        this.f44560m = i8;
        this.f44561n = abstractViewOnTouchListenerC10482u0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44560m) {
            case 0:
                ViewParent parent = this.f44561n.f44566p.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                AbstractViewOnTouchListenerC10482u0 abstractViewOnTouchListenerC10482u0 = this.f44561n;
                abstractViewOnTouchListenerC10482u0.m16794a();
                View view = abstractViewOnTouchListenerC10482u0.f44566p;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC10482u0.mo16485c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    abstractViewOnTouchListenerC10482u0.f44569s = true;
                    break;
                }
                break;
        }
    }
}
