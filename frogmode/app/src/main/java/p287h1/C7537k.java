package p287h1;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p339m6.InterfaceFutureC10167G;

/* renamed from: h1.k */
/* loaded from: classes.dex */
public final class C7537k implements InterfaceFutureC10167G {

    /* renamed from: m */
    public final WeakReference f31025m;

    /* renamed from: n */
    public final C7536j f31026n = new C7536j(this);

    public C7537k(C7534h c7534h) {
        this.f31025m = new WeakReference(c7534h);
    }

    @Override // p339m6.InterfaceFutureC10167G
    /* renamed from: c */
    public final void mo11832c(Runnable runnable, Executor executor) {
        this.f31026n.mo11832c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        C7534h c7534h = (C7534h) this.f31025m.get();
        boolean cancel = this.f31026n.cancel(z8);
        if (cancel && c7534h != null) {
            c7534h.f31020a = null;
            c7534h.f31021b = null;
            c7534h.f31022c.m13051j(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f31026n.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f31026n.f31017m instanceof C7527a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f31026n.isDone();
    }

    public final String toString() {
        return this.f31026n.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j8, TimeUnit timeUnit) {
        return this.f31026n.get(j8, timeUnit);
    }
}
