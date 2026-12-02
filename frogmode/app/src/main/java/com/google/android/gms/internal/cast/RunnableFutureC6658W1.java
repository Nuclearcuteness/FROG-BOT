package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
import p188W.AbstractC5147m;

/* renamed from: com.google.android.gms.internal.cast.W1 */
/* loaded from: classes3.dex */
public final class RunnableFutureC6658W1 extends AbstractC6611K1 implements RunnableFuture {

    /* renamed from: t */
    public volatile RunnableC6654V1 f26914t;

    public RunnableFutureC6658W1(Callable callable) {
        this.f26914t = new RunnableC6654V1(this, callable);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6611K1
    /* renamed from: a0 */
    public final String mo11830a0() {
        RunnableC6654V1 runnableC6654V1 = this.f26914t;
        return runnableC6654V1 != null ? AbstractC5147m.m8443n("task=[", runnableC6654V1.toString(), "]") : super.mo11830a0();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6611K1
    /* renamed from: b0 */
    public final void mo11831b0() {
        RunnableC6654V1 runnableC6654V1;
        Object obj = this.f26846m;
        if ((obj instanceof C6575B1) && ((C6575B1) obj).f26743a && (runnableC6654V1 = this.f26914t) != null) {
            RunnableC6627O1 runnableC6627O1 = RunnableC6654V1.f26901p;
            RunnableC6627O1 runnableC6627O12 = RunnableC6654V1.f26900o;
            Runnable runnable = (Runnable) runnableC6654V1.get();
            if (runnable instanceof Thread) {
                RunnableC6623N1 runnableC6623N1 = new RunnableC6623N1(runnableC6654V1);
                runnableC6623N1.setExclusiveOwnerThread(Thread.currentThread());
                if (runnableC6654V1.compareAndSet(runnable, runnableC6623N1)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) runnableC6654V1.getAndSet(runnableC6627O12)) == runnableC6627O1) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) runnableC6654V1.getAndSet(runnableC6627O12)) == runnableC6627O1) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.f26914t = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        RunnableC6654V1 runnableC6654V1 = this.f26914t;
        if (runnableC6654V1 != null) {
            runnableC6654V1.run();
        }
        this.f26914t = null;
    }
}
