package p339m6;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import p008B.AbstractC0203L;

/* renamed from: m6.E */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableC10165E extends AtomicReference implements Runnable {

    /* renamed from: m */
    public static final RunnableC10164D f43504m = new RunnableC10164D();

    /* renamed from: n */
    public static final RunnableC10164D f43505n = new RunnableC10164D();

    /* renamed from: a */
    public abstract void mo16263a(Throwable th);

    /* renamed from: b */
    public abstract void mo16264b(Object obj);

    /* renamed from: c */
    public final void m16265c() {
        RunnableC10164D runnableC10164D = f43505n;
        RunnableC10164D runnableC10164D2 = f43504m;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            RunnableC10163C runnableC10163C = new RunnableC10163C(this);
            RunnableC10163C.m16262a(runnableC10163C, Thread.currentThread());
            if (compareAndSet(runnable, runnableC10163C)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(runnableC10164D2)) == runnableC10164D) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public abstract boolean mo16266d();

    /* renamed from: e */
    public abstract Object mo16267e();

    /* renamed from: f */
    public abstract String mo16268f();

    /* renamed from: g */
    public final void m16269g(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC10163C runnableC10163C = null;
        boolean z8 = false;
        int i8 = 0;
        while (true) {
            boolean z9 = runnable instanceof RunnableC10163C;
            RunnableC10164D runnableC10164D = f43505n;
            if (!z9 && runnable != runnableC10164D) {
                break;
            }
            if (z9) {
                runnableC10163C = (RunnableC10163C) runnable;
            }
            i8++;
            if (i8 <= 1000) {
                Thread.yield();
            } else if (runnable == runnableC10164D || compareAndSet(runnable, runnableC10164D)) {
                z8 = Thread.interrupted() || z8;
                LockSupport.park(runnableC10163C);
            }
            runnable = (Runnable) get();
        }
        if (z8) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet(null, currentThread)) {
            boolean mo16266d = mo16266d();
            RunnableC10164D runnableC10164D = f43504m;
            if (!mo16266d) {
                try {
                    obj = mo16267e();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, runnableC10164D)) {
                            m16269g(currentThread);
                        }
                        if (mo16266d) {
                            return;
                        }
                        mo16263a(th);
                        return;
                    } finally {
                        if (!compareAndSet(currentThread, runnableC10164D)) {
                            m16269g(currentThread);
                        }
                        if (!mo16266d) {
                            mo16264b(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f43504m) {
            str = "running=[DONE]";
        } else if (runnable instanceof RunnableC10163C) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder m518s = AbstractC0203L.m518s(str, ", ");
        m518s.append(mo16268f());
        return m518s.toString();
    }
}
