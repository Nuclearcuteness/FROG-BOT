package p339m6;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import p129P.AbstractC3487a;

/* renamed from: m6.B */
/* loaded from: classes3.dex */
public final class C10162B implements InterfaceFutureC10167G {

    /* renamed from: n */
    public static final C10162B f43500n = new C10162B(null);

    /* renamed from: o */
    public static final C10166F f43501o = new C10166F(C10162B.class);

    /* renamed from: m */
    public final Object f43502m;

    public C10162B(Object obj) {
        this.f43502m = obj;
    }

    @Override // p339m6.InterfaceFutureC10167G
    /* renamed from: c */
    public final void mo11832c(Runnable runnable, Executor executor) {
        AbstractC3487a.m6352s(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e3) {
            f43501o.m16270a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e3);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f43502m;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f43502m + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j8, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f43502m;
    }
}
