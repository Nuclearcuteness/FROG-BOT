package com.google.android.gms.internal.cast;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p241b7.AbstractC6437i;
import p339m6.InterfaceFutureC10167G;

/* renamed from: com.google.android.gms.internal.cast.R1 */
/* loaded from: classes3.dex */
public final class ScheduledFutureC6638R1 extends AbstractC6437i implements ScheduledFuture, InterfaceFutureC10167G, Future {

    /* renamed from: A */
    public final ScheduledFuture f26876A;

    /* renamed from: z */
    public final AbstractC6611K1 f26877z;

    public ScheduledFutureC6638R1(AbstractC6611K1 abstractC6611K1, ScheduledFuture scheduledFuture) {
        super(1);
        this.f26877z = abstractC6611K1;
        this.f26876A = scheduledFuture;
    }

    @Override // p339m6.InterfaceFutureC10167G
    /* renamed from: c */
    public final void mo11832c(Runnable runnable, Executor executor) {
        this.f26877z.mo11832c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        boolean cancel = this.f26877z.cancel(z8);
        if (cancel) {
            this.f26876A.cancel(z8);
        }
        return cancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f26876A.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f26877z.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f26876A.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f26877z.f26846m instanceof C6575B1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f26877z.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j8, TimeUnit timeUnit) {
        return this.f26877z.get(j8, timeUnit);
    }
}
