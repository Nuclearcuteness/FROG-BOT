package p109M4;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicBoolean;
import p041E6.C0911j;
import p050F6.AbstractC1125G;

/* renamed from: M4.l0 */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC3053l0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: m */
    public final /* synthetic */ AtomicBoolean f11002m;

    /* renamed from: n */
    public final /* synthetic */ View f11003n;

    /* renamed from: o */
    public final /* synthetic */ long f11004o;

    public ViewTreeObserverOnPreDrawListenerC3053l0(AtomicBoolean atomicBoolean, View view, long j8) {
        this.f11002m = atomicBoolean;
        this.f11003n = view;
        this.f11004o = j8;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (this.f11002m.compareAndSet(false, true)) {
            View view = this.f11003n;
            if (view.getViewTreeObserver().isAlive()) {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            C3057n0.m5402f(C3057n0.f11008a, "render", "first.pre_draw", AbstractC1125G.m2229h0(C3057n0.m5413u(view), AbstractC1125G.m2226e0(new C0911j("label", "MainActivity"), new C0911j("elapsedMs", Long.valueOf(SystemClock.elapsedRealtime() - this.f11004o)))), 8);
        }
        return true;
    }
}
