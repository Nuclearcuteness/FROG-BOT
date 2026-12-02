package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p021C3.AbstractC0449a;

/* renamed from: com.google.android.gms.internal.cast.U1 */
/* loaded from: classes3.dex */
public final class ScheduledExecutorServiceC6650U1 extends C6635Q1 implements ScheduledExecutorService {

    /* renamed from: n */
    public final ScheduledExecutorService f26896n;

    public ScheduledExecutorServiceC6650U1(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f26896n = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.cast.C6635Q1, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        AbstractC0449a.m1100C(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j8, TimeUnit timeUnit) {
        RunnableFutureC6658W1 runnableFutureC6658W1 = new RunnableFutureC6658W1(Executors.callable(runnable, null));
        return new ScheduledFutureC6638R1(runnableFutureC6658W1, this.f26896n.schedule(runnableFutureC6658W1, j8, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j8, long j9, TimeUnit timeUnit) {
        RunnableC6646T1 runnableC6646T1 = new RunnableC6646T1(runnable);
        return new ScheduledFutureC6638R1(runnableC6646T1, this.f26896n.scheduleAtFixedRate(runnableC6646T1, j8, j9, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j8, long j9, TimeUnit timeUnit) {
        RunnableC6646T1 runnableC6646T1 = new RunnableC6646T1(runnable);
        return new ScheduledFutureC6638R1(runnableC6646T1, this.f26896n.scheduleWithFixedDelay(runnableC6646T1, j8, j9, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j8, TimeUnit timeUnit) {
        RunnableFutureC6658W1 runnableFutureC6658W1 = new RunnableFutureC6658W1(callable);
        return new ScheduledFutureC6638R1(runnableFutureC6658W1, this.f26896n.schedule(runnableFutureC6658W1, j8, timeUnit));
    }
}
