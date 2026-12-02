package p339m6;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p300i5.AbstractC8091f0;

/* renamed from: m6.L */
/* loaded from: classes3.dex */
public final class ScheduledExecutorServiceC10172L extends C10169I implements ScheduledExecutorService {

    /* renamed from: n */
    public final ScheduledExecutorService f43513n;

    public ScheduledExecutorServiceC10172L(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f43513n = scheduledExecutorService;
    }

    @Override // p339m6.C10169I, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        AbstractC8091f0.m13750o(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j8, TimeUnit timeUnit) {
        RunnableFutureC10175O runnableFutureC10175O = new RunnableFutureC10175O(callable);
        return new ScheduledFutureC10170J(runnableFutureC10175O, this.f43513n.schedule(runnableFutureC10175O, j8, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j8, long j9, TimeUnit timeUnit) {
        RunnableC10171K runnableC10171K = new RunnableC10171K(runnable);
        return new ScheduledFutureC10170J(runnableC10171K, this.f43513n.scheduleAtFixedRate(runnableC10171K, j8, j9, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j8, long j9, TimeUnit timeUnit) {
        RunnableC10171K runnableC10171K = new RunnableC10171K(runnable);
        return new ScheduledFutureC10170J(runnableC10171K, this.f43513n.scheduleWithFixedDelay(runnableC10171K, j8, j9, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j8, TimeUnit timeUnit) {
        RunnableFutureC10175O runnableFutureC10175O = new RunnableFutureC10175O(Executors.callable(runnable, null));
        return new ScheduledFutureC10170J(runnableFutureC10175O, this.f43513n.schedule(runnableFutureC10175O, j8, timeUnit));
    }
}
