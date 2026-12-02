package p270f2;

import java.util.ArrayDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p129P.AbstractC3489c;
import p172U1.C4726z0;

/* renamed from: f2.q0 */
/* loaded from: classes3.dex */
public final class C7147q0 {

    /* renamed from: a */
    public final boolean f28743a;

    /* renamed from: b */
    public final ExecutorService f28744b;

    /* renamed from: c */
    public final Future f28745c;

    /* renamed from: d */
    public final InterfaceC7143o0 f28746d;

    /* renamed from: e */
    public final Object f28747e = new Object();

    /* renamed from: f */
    public final ArrayDeque f28748f = new ArrayDeque();

    /* renamed from: g */
    public boolean f28749g;

    public C7147q0(ExecutorService executorService, boolean z8, InterfaceC7143o0 interfaceC7143o0) {
        this.f28744b = executorService;
        this.f28745c = executorService.submit(new CallableC7137l0());
        this.f28743a = z8;
        this.f28746d = interfaceC7143o0;
    }

    /* renamed from: a */
    public final void m12475a() {
        synchronized (this.f28747e) {
            this.f28749g = true;
            this.f28748f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f28744b.submit(new RunnableC7139m0(this, false, new C7124f(this, 6, countDownLatch)));
        countDownLatch.await();
    }

    /* renamed from: b */
    public final void m12476b(Exception exc) {
        synchronized (this.f28747e) {
            try {
                if (this.f28749g) {
                    return;
                }
                this.f28749g = true;
                this.f28746d.mo252a(C4726z0.m7823a(exc));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final void m12477c(InterfaceC7145p0 interfaceC7145p0) {
        if (m12478d()) {
            try {
                interfaceC7145p0.run();
                return;
            } catch (Exception e3) {
                m12476b(e3);
                return;
            }
        }
        try {
            this.f28744b.submit(new RunnableC7125f0(this, 1, interfaceC7145p0)).get(500L, TimeUnit.MILLISECONDS);
        } catch (RuntimeException | ExecutionException | TimeoutException e8) {
            m12476b(e8);
        }
    }

    /* renamed from: d */
    public final boolean m12478d() {
        try {
            return Thread.currentThread() == ((Thread) this.f28745c.get(500L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException e3) {
            throw e3;
        } catch (Exception e8) {
            m12476b(e8);
            return false;
        }
    }

    /* renamed from: e */
    public final void m12479e(InterfaceC7145p0 interfaceC7145p0) {
        AbstractC3489c.m6426F(!m12478d());
        synchronized (this.f28747e) {
            this.f28749g = true;
            this.f28748f.clear();
        }
        this.f28744b.submit(new RunnableC7139m0(this, false, interfaceC7145p0));
        if (this.f28743a) {
            this.f28744b.shutdown();
            if (this.f28744b.awaitTermination(500L, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.f28746d.mo252a(new C4726z0("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    /* renamed from: f */
    public final void m12480f(InterfaceC7145p0 interfaceC7145p0, boolean z8) {
        synchronized (this.f28747e) {
            if (this.f28749g && z8) {
                return;
            }
            try {
                this.f28744b.submit(new RunnableC7139m0(this, z8, interfaceC7145p0));
                e = null;
            } catch (RejectedExecutionException e3) {
                e = e3;
            }
            if (e != null) {
                m12476b(e);
            }
        }
    }

    /* renamed from: g */
    public final void m12481g(InterfaceC7145p0 interfaceC7145p0) {
        synchronized (this.f28747e) {
            try {
                if (this.f28749g) {
                    return;
                }
                this.f28748f.add(interfaceC7145p0);
                m12480f(new C7141n0(), true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: h */
    public final void m12482h() {
        try {
            AbstractC3489c.m6426F(m12478d());
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            m12476b(e3);
        }
    }
}
