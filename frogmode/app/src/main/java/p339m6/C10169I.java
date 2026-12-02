package p339m6;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import p300i5.AbstractC8091f0;

/* renamed from: m6.I */
/* loaded from: classes3.dex */
public class C10169I extends AbstractExecutorService implements InterfaceExecutorServiceC10168H, AutoCloseable {

    /* renamed from: m */
    public final ExecutorService f43509m;

    public C10169I(ExecutorService executorService) {
        executorService.getClass();
        this.f43509m = executorService;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j8, TimeUnit timeUnit) {
        return this.f43509m.awaitTermination(j8, timeUnit);
    }

    /* renamed from: b */
    public final InterfaceFutureC10167G m16271b(Callable callable) {
        return (InterfaceFutureC10167G) super.submit(callable);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        AbstractC8091f0.m13749n(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f43509m.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f43509m.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f43509m.isTerminated();
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return new RunnableFutureC10175O(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f43509m.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.f43509m.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        return (InterfaceFutureC10167G) super.submit(runnable);
    }

    public final String toString() {
        return super.toString() + "[" + this.f43509m + "]";
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new RunnableFutureC10175O(Executors.callable(runnable, obj));
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        return (InterfaceFutureC10167G) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        return (InterfaceFutureC10167G) super.submit(callable);
    }
}
