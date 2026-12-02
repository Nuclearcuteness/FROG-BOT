package p293h7;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import p093K6.InterfaceC2723j;

/* renamed from: h7.G */
/* loaded from: classes.dex */
public final class RunnableC7637G extends AbstractC7668Z implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: v */
    public static final RunnableC7637G f31458v;

    /* renamed from: w */
    public static final long f31459w;

    static {
        Long l8;
        RunnableC7637G runnableC7637G = new RunnableC7637G();
        f31458v = runnableC7637G;
        runnableC7637G.m13287X(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l8 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l8 = 1000L;
        }
        f31459w = timeUnit.toNanos(l8.longValue());
    }

    @Override // p293h7.AbstractC7670a0
    /* renamed from: W */
    public final Thread mo13247W() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(RunnableC7637G.class.getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // p293h7.AbstractC7670a0
    /* renamed from: a0 */
    public final void mo13248a0(long j8, AbstractRunnableC7666X abstractRunnableC7666X) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p293h7.AbstractC7668Z
    /* renamed from: b0 */
    public final void mo13249b0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo13249b0(runnable);
    }

    /* renamed from: f0 */
    public final synchronized void m13250f0() {
        int i8 = debugStatus;
        if (i8 == 2 || i8 == 3) {
            debugStatus = 3;
            AbstractC7668Z.f31490s.set(this, null);
            AbstractC7668Z.f31491t.set(this, null);
            notifyAll();
        }
    }

    @Override // p293h7.AbstractC7668Z, p293h7.InterfaceC7645K
    /* renamed from: l */
    public final InterfaceC7660S mo13251l(long j8, RunnableC7650M0 runnableC7650M0, InterfaceC2723j interfaceC2723j) {
        long j9 = j8 > 0 ? j8 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j8 : 0L;
        if (j9 >= 4611686018427387903L) {
            return C7630C0.f31442m;
        }
        long nanoTime = System.nanoTime();
        C7665W c7665w = new C7665W(j9 + nanoTime, runnableC7650M0);
        m13278e0(nanoTime, c7665w);
        return c7665w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean m13277d0;
        AbstractC7644J0.f31461a.set(this);
        try {
            synchronized (this) {
                int i8 = debugStatus;
                if (i8 == 2 || i8 == 3) {
                    if (m13277d0) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j8 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long mo13275Y = mo13275Y();
                    if (mo13275Y == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j8 == Long.MAX_VALUE) {
                            j8 = f31459w + nanoTime;
                        }
                        long j9 = j8 - nanoTime;
                        if (j9 <= 0) {
                            _thread = null;
                            m13250f0();
                            if (m13277d0()) {
                                return;
                            }
                            mo13247W();
                            return;
                        }
                        if (mo13275Y > j9) {
                            mo13275Y = j9;
                        }
                    } else {
                        j8 = Long.MAX_VALUE;
                    }
                    if (mo13275Y > 0) {
                        int i9 = debugStatus;
                        if (i9 == 2 || i9 == 3) {
                            _thread = null;
                            m13250f0();
                            if (m13277d0()) {
                                return;
                            }
                            mo13247W();
                            return;
                        }
                        LockSupport.parkNanos(this, mo13275Y);
                    }
                }
            }
        } finally {
            _thread = null;
            m13250f0();
            if (!m13277d0()) {
                mo13247W();
            }
        }
    }

    @Override // p293h7.AbstractC7668Z, p293h7.AbstractC7670a0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
