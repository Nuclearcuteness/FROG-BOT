package p339m6;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p301i6.AbstractC8367u;

/* renamed from: m6.J */
/* loaded from: classes3.dex */
public final class ScheduledFutureC10170J extends AbstractC8367u implements ScheduledFuture, InterfaceFutureC10167G, Future {

    /* renamed from: n */
    public final AbstractC10190o f43510n;

    /* renamed from: o */
    public final ScheduledFuture f43511o;

    public ScheduledFutureC10170J(AbstractC10190o abstractC10190o, ScheduledFuture scheduledFuture) {
        this.f43510n = abstractC10190o;
        this.f43511o = scheduledFuture;
    }

    /* renamed from: G */
    public final boolean m16272G(boolean z8) {
        return this.f43510n.cancel(z8);
    }

    @Override // p339m6.InterfaceFutureC10167G
    /* renamed from: c */
    public final void mo11832c(Runnable runnable, Executor executor) {
        this.f43510n.mo11832c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        boolean m16272G = m16272G(z8);
        if (m16272G) {
            this.f43511o.cancel(z8);
        }
        return m16272G;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f43511o.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f43510n.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f43511o.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f43510n.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f43510n.isDone();
    }

    @Override // p301i6.AbstractC8367u
    /* renamed from: j */
    public final Object mo9762j() {
        return this.f43510n;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j8, TimeUnit timeUnit) {
        return this.f43510n.get(j8, timeUnit);
    }
}
