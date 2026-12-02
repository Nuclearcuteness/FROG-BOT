package com.google.android.gms.internal.cast;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p247c4.AbstractC6513v;
import p339m6.InterfaceFutureC10167G;

/* renamed from: com.google.android.gms.internal.cast.K1 */
/* loaded from: classes3.dex */
public abstract class AbstractC6611K1 extends AbstractC6689e implements InterfaceFutureC10167G {

    /* renamed from: p */
    public static final boolean f26842p;

    /* renamed from: q */
    public static final Logger f26843q;

    /* renamed from: r */
    public static final AbstractC6513v f26844r;

    /* renamed from: s */
    public static final Object f26845s;

    /* renamed from: m */
    public volatile Object f26846m;

    /* renamed from: n */
    public volatile C6587E1 f26847n;

    /* renamed from: o */
    public volatile C6607J1 f26848o;

    static {
        boolean z8;
        AbstractC6513v c6595g1;
        Throwable th;
        Throwable th2;
        try {
            z8 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z8 = false;
        }
        f26842p = z8;
        f26843q = Logger.getLogger(AbstractC6611K1.class.getName());
        try {
            c6595g1 = new C6603I1();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e3) {
            try {
                th = null;
                th2 = e3;
                c6595g1 = new C6591F1(AtomicReferenceFieldUpdater.newUpdater(C6607J1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C6607J1.class, C6607J1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC6611K1.class, C6607J1.class, "o"), AtomicReferenceFieldUpdater.newUpdater(AbstractC6611K1.class, C6587E1.class, "n"), AtomicReferenceFieldUpdater.newUpdater(AbstractC6611K1.class, Object.class, "m"));
            } catch (Error | RuntimeException e8) {
                c6595g1 = new C6595G1();
                th = e8;
                th2 = e3;
            }
        }
        f26844r = c6595g1;
        if (th != null) {
            Logger logger = f26843q;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        f26845s = new Object();
    }

    /* renamed from: c0 */
    public static Object m11826c0(AbstractC6611K1 abstractC6611K1) {
        Object obj;
        boolean z8 = false;
        while (true) {
            try {
                obj = abstractC6611K1.get();
                break;
            } catch (InterruptedException unused) {
                z8 = true;
            } catch (Throwable th) {
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* renamed from: e0 */
    public static void m11827e0(AbstractC6611K1 abstractC6611K1) {
        for (C6607J1 mo11433L = f26844r.mo11433L(abstractC6611K1); mo11433L != null; mo11433L = mo11433L.f26836b) {
            Thread thread = mo11433L.f26835a;
            if (thread != null) {
                mo11433L.f26835a = null;
                LockSupport.unpark(thread);
            }
        }
        abstractC6611K1.mo11831b0();
        C6587E1 mo11432K = f26844r.mo11432K(abstractC6611K1);
        C6587E1 c6587e1 = null;
        while (mo11432K != null) {
            C6587E1 c6587e12 = mo11432K.f26765c;
            mo11432K.f26765c = c6587e1;
            c6587e1 = mo11432K;
            mo11432K = c6587e12;
        }
        while (c6587e1 != null) {
            Runnable runnable = c6587e1.f26763a;
            C6587E1 c6587e13 = c6587e1.f26765c;
            runnable.getClass();
            Executor executor = c6587e1.f26764b;
            executor.getClass();
            m11828f0(runnable, executor);
            c6587e1 = c6587e13;
        }
    }

    /* renamed from: f0 */
    public static void m11828f0(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e3) {
            f26843q.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", AbstractC5147m.m8444o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e3);
        }
    }

    /* renamed from: h0 */
    public static final Object m11829h0(Object obj) {
        if (obj instanceof C6575B1) {
            RuntimeException runtimeException = ((C6575B1) obj).f26744b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof C6583D1) {
            throw new ExecutionException(((C6583D1) obj).f26758a);
        }
        if (obj == f26845s) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a0 */
    public String mo11830a0() {
        if (this instanceof ScheduledFuture) {
            return AbstractC0203L.m512m(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    /* renamed from: b0 */
    public void mo11831b0() {
    }

    @Override // p339m6.InterfaceFutureC10167G
    /* renamed from: c */
    public final void mo11832c(Runnable runnable, Executor executor) {
        C6587E1 c6587e1;
        C6587E1 c6587e12;
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        if (!isDone() && (c6587e1 = this.f26847n) != (c6587e12 = C6587E1.f26762d)) {
            C6587E1 c6587e13 = new C6587E1(runnable, executor);
            do {
                c6587e13.f26765c = c6587e1;
                if (f26844r.mo11436O(this, c6587e1, c6587e13)) {
                    return;
                } else {
                    c6587e1 = this.f26847n;
                }
            } while (c6587e1 != c6587e12);
        }
        m11828f0(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        C6575B1 c6575b1;
        Object obj = this.f26846m;
        if (obj != null) {
            return false;
        }
        if (f26842p) {
            c6575b1 = new C6575B1(z8, new CancellationException("Future.cancel() was called."));
        } else {
            c6575b1 = z8 ? C6575B1.f26741c : C6575B1.f26742d;
            c6575b1.getClass();
        }
        if (!f26844r.mo11437P(this, obj, c6575b1)) {
            return false;
        }
        m11827e0(this);
        return true;
    }

    /* renamed from: d0 */
    public final void m11833d0(StringBuilder sb) {
        try {
            Object m11826c0 = m11826c0(this);
            sb.append("SUCCESS, result=[");
            if (m11826c0 == null) {
                sb.append("null");
            } else if (m11826c0 == this) {
                sb.append("this future");
            } else {
                sb.append(m11826c0.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(m11826c0)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e8) {
            sb.append("FAILURE, cause=[");
            sb.append(e8.getCause());
            sb.append("]");
        }
    }

    /* renamed from: g0 */
    public final void m11834g0(C6607J1 c6607j1) {
        c6607j1.f26835a = null;
        while (true) {
            C6607J1 c6607j12 = this.f26848o;
            if (c6607j12 != C6607J1.f26834c) {
                C6607J1 c6607j13 = null;
                while (c6607j12 != null) {
                    C6607J1 c6607j14 = c6607j12.f26836b;
                    if (c6607j12.f26835a != null) {
                        c6607j13 = c6607j12;
                    } else if (c6607j13 != null) {
                        c6607j13.f26836b = c6607j14;
                        if (c6607j13.f26835a == null) {
                            break;
                        }
                    } else if (!f26844r.mo11438Q(this, c6607j12, c6607j14)) {
                        break;
                    }
                    c6607j12 = c6607j14;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f26846m;
        if (obj2 != null) {
            return m11829h0(obj2);
        }
        C6607J1 c6607j1 = this.f26848o;
        C6607J1 c6607j12 = C6607J1.f26834c;
        if (c6607j1 != c6607j12) {
            C6607J1 c6607j13 = new C6607J1();
            do {
                AbstractC6513v abstractC6513v = f26844r;
                abstractC6513v.mo11434M(c6607j13, c6607j1);
                if (abstractC6513v.mo11438Q(this, c6607j1, c6607j13)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m11834g0(c6607j13);
                            throw new InterruptedException();
                        }
                        obj = this.f26846m;
                    } while (obj == null);
                    return m11829h0(obj);
                }
                c6607j1 = this.f26848o;
            } while (c6607j1 != c6607j12);
        }
        Object obj3 = this.f26846m;
        obj3.getClass();
        return m11829h0(obj3);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f26846m instanceof C6575B1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f26846m != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (r3.isEmpty() != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.f26846m instanceof C6575B1) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m11833d0(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = mo11830a0();
                int i8 = AbstractC6573B.f26740a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e3) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e3.getClass()));
            }
            if (concat != null) {
                sb.append(", info=[");
                sb.append(concat);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                m11833d0(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j8, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j8);
        if (!Thread.interrupted()) {
            Object obj = this.f26846m;
            if (obj != null) {
                return m11829h0(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C6607J1 c6607j1 = this.f26848o;
                C6607J1 c6607j12 = C6607J1.f26834c;
                if (c6607j1 != c6607j12) {
                    C6607J1 c6607j13 = new C6607J1();
                    do {
                        AbstractC6513v abstractC6513v = f26844r;
                        abstractC6513v.mo11434M(c6607j13, c6607j1);
                        if (abstractC6513v.mo11438Q(this, c6607j1, c6607j13)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f26846m;
                                    if (obj2 != null) {
                                        return m11829h0(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    m11834g0(c6607j13);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            m11834g0(c6607j13);
                        } else {
                            c6607j1 = this.f26848o;
                        }
                    } while (c6607j1 != c6607j12);
                }
                Object obj3 = this.f26846m;
                obj3.getClass();
                return m11829h0(obj3);
            }
            while (nanos > 0) {
                Object obj4 = this.f26846m;
                if (obj4 != null) {
                    return m11829h0(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String abstractC6611K1 = toString();
            String obj5 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj5.toLowerCase(locale);
            String str = "Waited " + j8 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String concat = str.concat(" (plus ");
                long j9 = -nanos;
                long convert = timeUnit.convert(j9, TimeUnit.NANOSECONDS);
                long nanos2 = j9 - timeUnit.toNanos(convert);
                boolean z8 = true;
                if (convert != 0 && nanos2 <= 1000) {
                    z8 = false;
                }
                if (convert > 0) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z8) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z8) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(AbstractC5147m.m8428G(str, " for ", abstractC6611K1));
        }
        throw new InterruptedException();
    }
}
