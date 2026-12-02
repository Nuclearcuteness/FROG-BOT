package p199X1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X1.z */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableFutureC5643z implements RunnableFuture {

    /* renamed from: m */
    public final C5625h f22538m = new C5625h();

    /* renamed from: n */
    public final C5625h f22539n = new C5625h();

    /* renamed from: o */
    public final Object f22540o = new Object();

    /* renamed from: p */
    public Exception f22541p;

    /* renamed from: q */
    public Object f22542q;

    /* renamed from: r */
    public Thread f22543r;

    /* renamed from: s */
    public boolean f22544s;

    /* renamed from: a */
    public final void m9433a() {
        this.f22539n.m9373c();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        synchronized (this.f22540o) {
            try {
                if (!this.f22544s && !this.f22539n.m9376f()) {
                    this.f22544s = true;
                    mo9434b();
                    Thread thread = this.f22543r;
                    if (thread == null) {
                        this.f22538m.m9377g();
                        this.f22539n.m9377g();
                    } else if (z8) {
                        thread.interrupt();
                    }
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    /* renamed from: d */
    public abstract Object mo9435d();

    @Override // java.util.concurrent.Future
    public final Object get() {
        this.f22539n.m9371a();
        if (this.f22544s) {
            throw new CancellationException();
        }
        if (this.f22541p == null) {
            return this.f22542q;
        }
        throw new ExecutionException(this.f22541p);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f22544s;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f22539n.m9376f();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f22540o) {
            try {
                if (this.f22544s) {
                    return;
                }
                this.f22543r = Thread.currentThread();
                this.f22538m.m9377g();
                try {
                    try {
                        this.f22542q = mo9435d();
                        synchronized (this.f22540o) {
                            this.f22539n.m9377g();
                            this.f22543r = null;
                            Thread.interrupted();
                        }
                    } catch (Throwable th) {
                        synchronized (this.f22540o) {
                            this.f22539n.m9377g();
                            this.f22543r = null;
                            Thread.interrupted();
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    this.f22541p = e3;
                    synchronized (this.f22540o) {
                        this.f22539n.m9377g();
                        this.f22543r = null;
                        Thread.interrupted();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j8, TimeUnit timeUnit) {
        if (this.f22539n.m9372b(TimeUnit.MILLISECONDS.convert(j8, timeUnit))) {
            if (!this.f22544s) {
                if (this.f22541p == null) {
                    return this.f22542q;
                }
                throw new ExecutionException(this.f22541p);
            }
            throw new CancellationException();
        }
        throw new TimeoutException();
    }

    /* renamed from: b */
    public void mo9434b() {
    }
}
