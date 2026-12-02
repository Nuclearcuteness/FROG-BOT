package p293h7;

import com.google.android.gms.internal.cast.AbstractC6773z;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p093K6.InterfaceC2723j;
import p339m6.RunnableC10201z;
import p340m7.AbstractC10205c;

/* renamed from: h7.c0 */
/* loaded from: classes.dex */
public final class C7674c0 extends AbstractC7672b0 implements InterfaceC7645K {

    /* renamed from: o */
    public final Executor f31503o;

    public C7674c0(Executor executor) {
        Method method;
        this.f31503o = executor;
        Method method2 = AbstractC10205c.f43577a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = AbstractC10205c.f43577a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // p293h7.InterfaceC7645K
    /* renamed from: J */
    public final void mo13256J(long j8, C7691l c7691l) {
        Executor executor = this.f31503o;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(new RunnableC10201z(this, 13, c7691l), j8, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e3) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e3);
                AbstractC7635F.m13227h(c7691l.f31525q, cancellationException);
            }
        }
        if (scheduledFuture != null) {
            AbstractC6773z.m12089j(c7691l, scheduledFuture);
        } else {
            RunnableC7637G.f31458v.mo13256J(j8, c7691l);
        }
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: Q */
    public final void mo3539Q(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        try {
            this.f31503o.execute(runnable);
        } catch (RejectedExecutionException e3) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e3);
            AbstractC7635F.m13227h(interfaceC2723j, cancellationException);
            AbstractC7655P.f31476b.mo3539Q(interfaceC2723j, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f31503o;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C7674c0) && ((C7674c0) obj).f31503o == this.f31503o;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f31503o);
    }

    @Override // p293h7.InterfaceC7645K
    /* renamed from: l */
    public final InterfaceC7660S mo13251l(long j8, RunnableC7650M0 runnableC7650M0, InterfaceC2723j interfaceC2723j) {
        Executor executor = this.f31503o;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnableC7650M0, j8, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e3) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e3);
                AbstractC7635F.m13227h(interfaceC2723j, cancellationException);
            }
        }
        return scheduledFuture != null ? new C7657Q(scheduledFuture) : RunnableC7637G.f31458v.mo13251l(j8, runnableC7650M0, interfaceC2723j);
    }

    @Override // p293h7.AbstractC7719z
    public final String toString() {
        return this.f31503o.toString();
    }
}
