package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import p188W.AbstractC5147m;

/* renamed from: com.google.android.gms.internal.cast.V1 */
/* loaded from: classes3.dex */
public final class RunnableC6654V1 extends AtomicReference implements Runnable {

    /* renamed from: o */
    public static final RunnableC6627O1 f26900o = new RunnableC6627O1();

    /* renamed from: p */
    public static final RunnableC6627O1 f26901p = new RunnableC6627O1();

    /* renamed from: m */
    public final Callable f26902m;

    /* renamed from: n */
    public final /* synthetic */ RunnableFutureC6658W1 f26903n;

    public RunnableC6654V1(RunnableFutureC6658W1 runnableFutureC6658W1, Callable callable) {
        this.f26903n = runnableFutureC6658W1;
        callable.getClass();
        this.f26902m = callable;
    }

    /* renamed from: a */
    public final void m11885a(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC6623N1 runnableC6623N1 = null;
        boolean z8 = false;
        int i8 = 0;
        while (true) {
            boolean z9 = runnable instanceof RunnableC6623N1;
            RunnableC6627O1 runnableC6627O1 = f26901p;
            if (!z9) {
                if (runnable != runnableC6627O1) {
                    break;
                }
            } else {
                runnableC6623N1 = (RunnableC6623N1) runnable;
            }
            i8++;
            if (i8 <= 1000) {
                Thread.yield();
            } else if (runnable == runnableC6627O1 || compareAndSet(runnable, runnableC6627O1)) {
                z8 = Thread.interrupted() || z8;
                LockSupport.park(runnableC6623N1);
            }
            runnable = (Runnable) get();
        }
        if (z8) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object call;
        Thread currentThread = Thread.currentThread();
        if (compareAndSet(null, currentThread)) {
            RunnableFutureC6658W1 runnableFutureC6658W1 = this.f26903n;
            boolean isDone = runnableFutureC6658W1.isDone();
            RunnableC6627O1 runnableC6627O1 = f26900o;
            if (isDone) {
                call = null;
            } else {
                try {
                    call = this.f26902m.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, runnableC6627O1)) {
                            m11885a(currentThread);
                        }
                        if (AbstractC6611K1.f26844r.mo11437P(runnableFutureC6658W1, null, new C6583D1(th))) {
                            AbstractC6611K1.m11827e0(runnableFutureC6658W1);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(currentThread, runnableC6627O1)) {
                            m11885a(currentThread);
                        }
                        runnableFutureC6658W1.getClass();
                        if (AbstractC6611K1.f26844r.mo11437P(runnableFutureC6658W1, null, AbstractC6611K1.f26845s)) {
                            AbstractC6611K1.m11827e0(runnableFutureC6658W1);
                        }
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(currentThread, runnableC6627O1)) {
                m11885a(currentThread);
            }
            if (isDone) {
                return;
            }
            runnableFutureC6658W1.getClass();
            if (call == null) {
                call = AbstractC6611K1.f26845s;
            }
            if (AbstractC6611K1.f26844r.mo11437P(runnableFutureC6658W1, null, call)) {
                AbstractC6611K1.m11827e0(runnableFutureC6658W1);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        Runnable runnable = (Runnable) get();
        return AbstractC5147m.m8428G(runnable == f26900o ? "running=[DONE]" : runnable instanceof RunnableC6623N1 ? "running=[INTERRUPTED]" : runnable instanceof Thread ? AbstractC5147m.m8443n("running=[RUNNING ON ", ((Thread) runnable).getName(), "]") : "running=[NOT STARTED YET]", ", ", this.f26902m.toString());
    }
}
