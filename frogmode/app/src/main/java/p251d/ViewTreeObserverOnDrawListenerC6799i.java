package p251d;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
import p055G2.RunnableC1218c;
import p195W6.AbstractC5444k;

/* renamed from: d.i */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC6799i implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* renamed from: m */
    public final long f27245m = SystemClock.uptimeMillis() + 10000;

    /* renamed from: n */
    public Runnable f27246n;

    /* renamed from: o */
    public boolean f27247o;

    /* renamed from: p */
    public final /* synthetic */ AbstractActivityC6803m f27248p;

    public ViewTreeObserverOnDrawListenerC6799i(AbstractActivityC6803m abstractActivityC6803m) {
        this.f27248p = abstractActivityC6803m;
    }

    /* renamed from: a */
    public final void m12123a(View view) {
        if (this.f27247o) {
            return;
        }
        this.f27247o = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC5444k.m9028h(runnable, "runnable");
        this.f27246n = runnable;
        View decorView = this.f27248p.getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "window.decorView");
        if (!this.f27247o) {
            decorView.postOnAnimation(new RunnableC1218c(11, this));
        } else if (AbstractC5444k.m9023c(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        Runnable runnable = this.f27246n;
        AbstractActivityC6803m abstractActivityC6803m = this.f27248p;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f27245m) {
                this.f27247o = false;
                abstractActivityC6803m.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f27246n = null;
        if (((C6812v) abstractActivityC6803m.f27274s.getValue()).m12136b()) {
            this.f27247o = false;
            abstractActivityC6803m.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27248p.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
