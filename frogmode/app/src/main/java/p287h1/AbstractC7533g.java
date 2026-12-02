package p287h1;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p129P.AbstractC3488b;
import p188W.AbstractC5147m;
import p339m6.InterfaceFutureC10167G;

/* renamed from: h1.g */
/* loaded from: classes.dex */
public abstract class AbstractC7533g implements InterfaceFutureC10167G {

    /* renamed from: p */
    public static final boolean f31013p = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: q */
    public static final Logger f31014q = Logger.getLogger(AbstractC7533g.class.getName());

    /* renamed from: r */
    public static final AbstractC3488b f31015r;

    /* renamed from: s */
    public static final Object f31016s;

    /* renamed from: m */
    public volatile Object f31017m;

    /* renamed from: n */
    public volatile C7529c f31018n;

    /* renamed from: o */
    public volatile C7532f f31019o;

    static {
        AbstractC3488b c7531e;
        try {
            c7531e = new C7530d(AtomicReferenceFieldUpdater.newUpdater(C7532f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C7532f.class, C7532f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC7533g.class, C7532f.class, "o"), AtomicReferenceFieldUpdater.newUpdater(AbstractC7533g.class, C7529c.class, "n"), AtomicReferenceFieldUpdater.newUpdater(AbstractC7533g.class, Object.class, "m"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c7531e = new C7531e();
        }
        f31015r = c7531e;
        if (th != null) {
            f31014q.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f31016s = new Object();
    }

    /* renamed from: b */
    public static void m13041b(AbstractC7533g abstractC7533g) {
        C7532f c7532f;
        C7529c c7529c;
        C7529c c7529c2;
        C7529c c7529c3;
        do {
            c7532f = abstractC7533g.f31019o;
        } while (!f31015r.mo6418q(abstractC7533g, c7532f, C7532f.f31010c));
        while (true) {
            c7529c = null;
            if (c7532f == null) {
                break;
            }
            Thread thread = c7532f.f31011a;
            if (thread != null) {
                c7532f.f31011a = null;
                LockSupport.unpark(thread);
            }
            c7532f = c7532f.f31012b;
        }
        do {
            c7529c2 = abstractC7533g.f31018n;
        } while (!f31015r.mo6416o(abstractC7533g, c7529c2, C7529c.f31001d));
        while (true) {
            c7529c3 = c7529c;
            c7529c = c7529c2;
            if (c7529c == null) {
                break;
            }
            c7529c2 = c7529c.f31004c;
            c7529c.f31004c = c7529c3;
        }
        while (c7529c3 != null) {
            C7529c c7529c4 = c7529c3.f31004c;
            m13042d(c7529c3.f31002a, c7529c3.f31003b);
            c7529c3 = c7529c4;
        }
    }

    /* renamed from: d */
    public static void m13042d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e3) {
            f31014q.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e3);
        }
    }

    /* renamed from: e */
    public static Object m13043e(Object obj) {
        if (obj instanceof C7527a) {
            CancellationException cancellationException = ((C7527a) obj).f30999a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C7528b) {
            throw new ExecutionException(((C7528b) obj).f31000a);
        }
        if (obj == f31016s) {
            return null;
        }
        return obj;
    }

    /* renamed from: f */
    public static Object m13044f(Future future) {
        Object obj;
        boolean z8 = false;
        while (true) {
            try {
                obj = future.get();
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

    /* renamed from: a */
    public final void m13045a(StringBuilder sb) {
        try {
            Object m13044f = m13044f(this);
            sb.append("SUCCESS, result=[");
            sb.append(m13044f == this ? "this future" : String.valueOf(m13044f));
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

    @Override // p339m6.InterfaceFutureC10167G
    /* renamed from: c */
    public final void mo11832c(Runnable runnable, Executor executor) {
        executor.getClass();
        C7529c c7529c = this.f31018n;
        C7529c c7529c2 = C7529c.f31001d;
        if (c7529c != c7529c2) {
            C7529c c7529c3 = new C7529c(runnable, executor);
            do {
                c7529c3.f31004c = c7529c;
                if (f31015r.mo6416o(this, c7529c, c7529c3)) {
                    return;
                } else {
                    c7529c = this.f31018n;
                }
            } while (c7529c != c7529c2);
        }
        m13042d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        Object obj = this.f31017m;
        if (obj != null) {
            return false;
        }
        if (!f31015r.mo6417p(this, obj, f31013p ? new C7527a(z8, new CancellationException("Future.cancel() was called.")) : z8 ? C7527a.f30997b : C7527a.f30998c)) {
            return false;
        }
        m13041b(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public String mo13046g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j8, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j8);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f31017m;
        if (obj != null) {
            return m13043e(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C7532f c7532f = this.f31019o;
            C7532f c7532f2 = C7532f.f31010c;
            if (c7532f != c7532f2) {
                C7532f c7532f3 = new C7532f();
                do {
                    AbstractC3488b abstractC3488b = f31015r;
                    abstractC3488b.mo6414W(c7532f3, c7532f);
                    if (abstractC3488b.mo6418q(this, c7532f, c7532f3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m13047h(c7532f3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f31017m;
                            if (obj2 != null) {
                                return m13043e(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m13047h(c7532f3);
                    } else {
                        c7532f = this.f31019o;
                    }
                } while (c7532f != c7532f2);
            }
            return m13043e(this.f31017m);
        }
        while (nanos > 0) {
            Object obj3 = this.f31017m;
            if (obj3 != null) {
                return m13043e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String abstractC7533g = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        StringBuilder m8449t = AbstractC5147m.m8449t(j8, "Waited ", " ");
        m8449t.append(timeUnit.toString().toLowerCase(locale));
        String sb = m8449t.toString();
        if (nanos + 1000 < 0) {
            String m8442m = AbstractC5147m.m8442m(sb, " (plus ");
            long j9 = -nanos;
            long convert = timeUnit.convert(j9, TimeUnit.NANOSECONDS);
            long nanos2 = j9 - timeUnit.toNanos(convert);
            boolean z8 = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str = m8442m + convert + " " + lowerCase;
                if (z8) {
                    str = AbstractC5147m.m8442m(str, ",");
                }
                m8442m = AbstractC5147m.m8442m(str, " ");
            }
            if (z8) {
                m8442m = m8442m + nanos2 + " nanoseconds ";
            }
            sb = AbstractC5147m.m8442m(m8442m, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC5147m.m8442m(sb, " but future completed as timeout expired"));
        }
        throw new TimeoutException(AbstractC5147m.m8428G(sb, " for ", abstractC7533g));
    }

    /* renamed from: h */
    public final void m13047h(C7532f c7532f) {
        c7532f.f31011a = null;
        while (true) {
            C7532f c7532f2 = this.f31019o;
            if (c7532f2 == C7532f.f31010c) {
                return;
            }
            C7532f c7532f3 = null;
            while (c7532f2 != null) {
                C7532f c7532f4 = c7532f2.f31012b;
                if (c7532f2.f31011a != null) {
                    c7532f3 = c7532f2;
                } else if (c7532f3 != null) {
                    c7532f3.f31012b = c7532f4;
                    if (c7532f3.f31011a == null) {
                        break;
                    }
                } else if (!f31015r.mo6418q(this, c7532f2, c7532f4)) {
                    break;
                }
                c7532f2 = c7532f4;
            }
            return;
        }
    }

    /* renamed from: i */
    public boolean mo13048i(Throwable th) {
        if (!f31015r.mo6417p(this, null, new C7528b(th))) {
            return false;
        }
        m13041b(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f31017m instanceof C7527a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f31017m != null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f31017m instanceof C7527a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m13045a(sb);
        } else {
            try {
                str = mo13046g();
            } catch (RuntimeException e3) {
                str = "Exception thrown from implementation: " + e3.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                m13045a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f31017m;
            if (obj2 != null) {
                return m13043e(obj2);
            }
            C7532f c7532f = this.f31019o;
            C7532f c7532f2 = C7532f.f31010c;
            if (c7532f != c7532f2) {
                C7532f c7532f3 = new C7532f();
                do {
                    AbstractC3488b abstractC3488b = f31015r;
                    abstractC3488b.mo6414W(c7532f3, c7532f);
                    if (abstractC3488b.mo6418q(this, c7532f, c7532f3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f31017m;
                            } else {
                                m13047h(c7532f3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m13043e(obj);
                    }
                    c7532f = this.f31019o;
                } while (c7532f != c7532f2);
            }
            return m13043e(this.f31017m);
        }
        throw new InterruptedException();
    }
}
