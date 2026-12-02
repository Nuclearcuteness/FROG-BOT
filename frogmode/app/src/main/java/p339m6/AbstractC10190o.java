package p339m6;

import com.google.android.gms.internal.cast.AbstractC6773z;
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
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;
import p304j$.util.Objects;
import p348n6.AbstractC10298a;

/* renamed from: m6.o */
/* loaded from: classes3.dex */
public abstract class AbstractC10190o extends AbstractC10298a implements InterfaceFutureC10167G {

    /* renamed from: p */
    public static final boolean f43543p;

    /* renamed from: q */
    public static final C10166F f43544q;

    /* renamed from: r */
    public static final AbstractC6773z f43545r;

    /* renamed from: s */
    public static final Object f43546s;

    /* renamed from: m */
    public volatile Object f43547m;

    /* renamed from: n */
    public volatile C10178c f43548n;

    /* renamed from: o */
    public volatile C10189n f43549o;

    static {
        boolean z8;
        Throwable th;
        AbstractC6773z c10181f;
        try {
            z8 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z8 = false;
        }
        f43543p = z8;
        f43544q = new C10166F(AbstractC10190o.class);
        Throwable th2 = null;
        try {
            c10181f = new C10188m();
            th = null;
        } catch (Error | Exception e3) {
            th = e3;
            try {
                c10181f = new C10179d(AtomicReferenceFieldUpdater.newUpdater(C10189n.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C10189n.class, C10189n.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC10190o.class, C10189n.class, "o"), AtomicReferenceFieldUpdater.newUpdater(AbstractC10190o.class, C10178c.class, "n"), AtomicReferenceFieldUpdater.newUpdater(AbstractC10190o.class, Object.class, "m"));
            } catch (Error | Exception e8) {
                th2 = e8;
                c10181f = new C10181f();
            }
        }
        f43545r = c10181f;
        if (th2 != null) {
            C10166F c10166f = f43544q;
            Logger m16270a = c10166f.m16270a();
            Level level = Level.SEVERE;
            m16270a.log(level, "UnsafeAtomicHelper is broken!", th);
            c10166f.m16270a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        f43546s = new Object();
    }

    /* renamed from: f */
    public static void m16280f(AbstractC10190o abstractC10190o, boolean z8) {
        C10178c c10178c = null;
        while (true) {
            abstractC10190o.getClass();
            for (C10189n mo12103p = f43545r.mo12103p(abstractC10190o); mo12103p != null; mo12103p = mo12103p.f43542b) {
                Thread thread = mo12103p.f43541a;
                if (thread != null) {
                    mo12103p.f43541a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z8) {
                abstractC10190o.mo16288k();
                z8 = false;
            }
            abstractC10190o.mo16275d();
            C10178c c10178c2 = c10178c;
            C10178c mo12102o = f43545r.mo12102o(abstractC10190o);
            C10178c c10178c3 = c10178c2;
            while (mo12102o != null) {
                C10178c c10178c4 = mo12102o.f43526c;
                mo12102o.f43526c = c10178c3;
                c10178c3 = mo12102o;
                mo12102o = c10178c4;
            }
            while (c10178c3 != null) {
                c10178c = c10178c3.f43526c;
                Runnable runnable = c10178c3.f43524a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC10180e) {
                    RunnableC10180e runnableC10180e = (RunnableC10180e) runnable;
                    abstractC10190o = runnableC10180e.f43532m;
                    if (abstractC10190o.f43547m == runnableC10180e) {
                        if (f43545r.mo12100l(abstractC10190o, runnableC10180e, m16283i(runnableC10180e.f43533n))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c10178c3.f43525b;
                    Objects.requireNonNull(executor);
                    m16281g(runnable, executor);
                }
                c10178c3 = c10178c;
            }
            return;
        }
    }

    /* renamed from: g */
    public static void m16281g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e3) {
            f43544q.m16270a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e3);
        }
    }

    /* renamed from: h */
    public static Object m16282h(Object obj) {
        if (obj instanceof C10176a) {
            RuntimeException runtimeException = ((C10176a) obj).f43520b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof C10177b) {
            throw new ExecutionException(((C10177b) obj).f43522a);
        }
        if (obj == f43546s) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static Object m16283i(InterfaceFutureC10167G interfaceFutureC10167G) {
        Throwable mo16285a;
        if (interfaceFutureC10167G instanceof InterfaceC10182g) {
            Object obj = ((AbstractC10190o) interfaceFutureC10167G).f43547m;
            if (obj instanceof C10176a) {
                C10176a c10176a = (C10176a) obj;
                if (c10176a.f43519a) {
                    obj = c10176a.f43520b != null ? new C10176a(false, c10176a.f43520b) : C10176a.f43518d;
                }
            }
            Objects.requireNonNull(obj);
            return obj;
        }
        if ((interfaceFutureC10167G instanceof AbstractC10298a) && (mo16285a = ((AbstractC10298a) interfaceFutureC10167G).mo16285a()) != null) {
            return new C10177b(mo16285a);
        }
        boolean isCancelled = interfaceFutureC10167G.isCancelled();
        if ((!f43543p) && isCancelled) {
            C10176a c10176a2 = C10176a.f43518d;
            Objects.requireNonNull(c10176a2);
            return c10176a2;
        }
        try {
            try {
                try {
                    Object m16284j = m16284j(interfaceFutureC10167G);
                    if (!isCancelled) {
                        return m16284j == null ? f43546s : m16284j;
                    }
                    return new C10176a(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + interfaceFutureC10167G));
                } catch (Error | Exception e3) {
                    e = e3;
                    return new C10177b(e);
                }
            } catch (Error e8) {
                e = e8;
                return new C10177b(e);
            }
        } catch (CancellationException e9) {
            if (isCancelled) {
                return new C10176a(false, e9);
            }
            return new C10177b(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC10167G, e9));
        } catch (ExecutionException e10) {
            if (!isCancelled) {
                return new C10177b(e10.getCause());
            }
            return new C10176a(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + interfaceFutureC10167G, e10));
        }
    }

    /* renamed from: j */
    public static Object m16284j(InterfaceFutureC10167G interfaceFutureC10167G) {
        Object obj;
        boolean z8 = false;
        while (true) {
            try {
                obj = interfaceFutureC10167G.get();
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

    @Override // p348n6.AbstractC10298a
    /* renamed from: a */
    public final Throwable mo16285a() {
        if (!(this instanceof InterfaceC10182g)) {
            return null;
        }
        Object obj = this.f43547m;
        if (obj instanceof C10177b) {
            return ((C10177b) obj).f43522a;
        }
        return null;
    }

    /* renamed from: b */
    public final void m16286b(StringBuilder sb) {
        try {
            Object m16284j = m16284j(this);
            sb.append("SUCCESS, result=[");
            m16287e(sb, m16284j);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        } catch (Exception e8) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e8.getClass());
            sb.append(" thrown from get()]");
        }
    }

    @Override // p339m6.InterfaceFutureC10167G
    /* renamed from: c */
    public void mo11832c(Runnable runnable, Executor executor) {
        C10178c c10178c;
        C10178c c10178c2;
        AbstractC3487a.m6352s(executor, "Executor was null.");
        if (!isDone() && (c10178c = this.f43548n) != (c10178c2 = C10178c.f43523d)) {
            C10178c c10178c3 = new C10178c(runnable, executor);
            do {
                c10178c3.f43526c = c10178c;
                if (f43545r.mo12099k(this, c10178c, c10178c3)) {
                    return;
                } else {
                    c10178c = this.f43548n;
                }
            } while (c10178c != c10178c2);
        }
        m16281g(runnable, executor);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean cancel(boolean z8) {
        C10176a c10176a;
        Object obj = this.f43547m;
        if (!(obj == null) && !(obj instanceof RunnableC10180e)) {
            return false;
        }
        if (f43543p) {
            c10176a = new C10176a(z8, new CancellationException("Future.cancel() was called."));
        } else {
            c10176a = z8 ? C10176a.f43517c : C10176a.f43518d;
            Objects.requireNonNull(c10176a);
        }
        boolean z9 = false;
        AbstractC10190o abstractC10190o = this;
        while (true) {
            if (f43545r.mo12100l(abstractC10190o, obj, c10176a)) {
                m16280f(abstractC10190o, z8);
                if (!(obj instanceof RunnableC10180e)) {
                    break;
                }
                InterfaceFutureC10167G interfaceFutureC10167G = ((RunnableC10180e) obj).f43533n;
                if (!(interfaceFutureC10167G instanceof InterfaceC10182g)) {
                    interfaceFutureC10167G.cancel(z8);
                    break;
                }
                abstractC10190o = (AbstractC10190o) interfaceFutureC10167G;
                obj = abstractC10190o.f43547m;
                if (!(obj == null) && !(obj instanceof RunnableC10180e)) {
                    break;
                }
                z9 = true;
            } else {
                obj = abstractC10190o.f43547m;
                if (!(obj instanceof RunnableC10180e)) {
                    return z9;
                }
            }
        }
    }

    /* renamed from: e */
    public final void m16287e(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j8, TimeUnit timeUnit) {
        long j9;
        long nanos = timeUnit.toNanos(j8);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f43547m;
        if ((obj != null) && (!(obj instanceof RunnableC10180e))) {
            return m16282h(obj);
        }
        long j10 = 0;
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C10189n c10189n = this.f43549o;
            C10189n c10189n2 = C10189n.f43540c;
            if (c10189n != c10189n2) {
                C10189n c10189n3 = new C10189n();
                while (true) {
                    AbstractC6773z abstractC6773z = f43545r;
                    abstractC6773z.mo12104s(c10189n3, c10189n);
                    if (abstractC6773z.mo12101m(this, c10189n, c10189n3)) {
                        j9 = j10;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m16289m(c10189n3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f43547m;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC10180e))) {
                                return m16282h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m16289m(c10189n3);
                    } else {
                        long j11 = j10;
                        c10189n = this.f43549o;
                        if (c10189n == c10189n2) {
                            break;
                        }
                        j10 = j11;
                    }
                }
            }
            Object obj3 = this.f43547m;
            Objects.requireNonNull(obj3);
            return m16282h(obj3);
        }
        j9 = 0;
        while (nanos > j9) {
            Object obj4 = this.f43547m;
            if ((obj4 != null) && (!(obj4 instanceof RunnableC10180e))) {
                return m16282h(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String abstractC10190o = toString();
        String obj5 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj5.toLowerCase(locale);
        StringBuilder m8449t = AbstractC5147m.m8449t(j8, "Waited ", " ");
        m8449t.append(timeUnit.toString().toLowerCase(locale));
        String sb = m8449t.toString();
        if (nanos + 1000 < j9) {
            String m8442m = AbstractC5147m.m8442m(sb, " (plus ");
            long j12 = -nanos;
            long convert = timeUnit.convert(j12, TimeUnit.NANOSECONDS);
            long nanos2 = j12 - timeUnit.toNanos(convert);
            boolean z8 = convert == j9 || nanos2 > 1000;
            if (convert > j9) {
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
        throw new TimeoutException(AbstractC5147m.m8428G(sb, " for ", abstractC10190o));
    }

    public boolean isCancelled() {
        return this.f43547m instanceof C10176a;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof RunnableC10180e)) & (this.f43547m != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public String mo16273l() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* renamed from: m */
    public final void m16289m(C10189n c10189n) {
        c10189n.f43541a = null;
        while (true) {
            C10189n c10189n2 = this.f43549o;
            if (c10189n2 == C10189n.f43540c) {
                return;
            }
            C10189n c10189n3 = null;
            while (c10189n2 != null) {
                C10189n c10189n4 = c10189n2.f43542b;
                if (c10189n2.f43541a != null) {
                    c10189n3 = c10189n2;
                } else if (c10189n3 != null) {
                    c10189n3.f43542b = c10189n4;
                    if (c10189n3.f43541a == null) {
                        break;
                    }
                } else if (!f43545r.mo12101m(this, c10189n2, c10189n4)) {
                    break;
                }
                c10189n2 = c10189n4;
            }
            return;
        }
    }

    /* renamed from: n */
    public boolean m16290n(Object obj) {
        if (obj == null) {
            obj = f43546s;
        }
        if (!f43545r.mo12100l(this, null, obj)) {
            return false;
        }
        m16280f(this, false);
        return true;
    }

    /* renamed from: o */
    public boolean m16291o(Throwable th) {
        th.getClass();
        if (!f43545r.mo12100l(this, null, new C10177b(th))) {
            return false;
        }
        m16280f(this, false);
        return true;
    }

    /* renamed from: p */
    public boolean m16292p(InterfaceFutureC10167G interfaceFutureC10167G) {
        C10177b c10177b;
        interfaceFutureC10167G.getClass();
        Object obj = this.f43547m;
        if (obj == null) {
            if (interfaceFutureC10167G.isDone()) {
                if (f43545r.mo12100l(this, null, m16283i(interfaceFutureC10167G))) {
                    m16280f(this, false);
                    return true;
                }
                return false;
            }
            RunnableC10180e runnableC10180e = new RunnableC10180e(this, interfaceFutureC10167G);
            if (f43545r.mo12100l(this, null, runnableC10180e)) {
                try {
                    interfaceFutureC10167G.mo11832c(runnableC10180e, EnumC10198w.f43564m);
                    return true;
                } catch (Throwable th) {
                    try {
                        c10177b = new C10177b(th);
                    } catch (Error | Exception unused) {
                        c10177b = C10177b.f43521b;
                    }
                    f43545r.mo12100l(this, runnableC10180e, c10177b);
                    return true;
                }
            }
            obj = this.f43547m;
        }
        if (obj instanceof C10176a) {
            interfaceFutureC10167G.cancel(((C10176a) obj).f43519a);
        }
        return false;
    }

    /* renamed from: q */
    public final boolean m16293q() {
        Object obj = this.f43547m;
        return (obj instanceof C10176a) && ((C10176a) obj).f43519a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x009d, code lost:
    
        if (r3.isEmpty() != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m16286b(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f43547m;
            if (obj instanceof RunnableC10180e) {
                sb.append(", setFuture=[");
                InterfaceFutureC10167G interfaceFutureC10167G = ((RunnableC10180e) obj).f43533n;
                try {
                    if (interfaceFutureC10167G == this) {
                        sb.append("this future");
                    } else {
                        sb.append(interfaceFutureC10167G);
                    }
                } catch (Exception e3) {
                    e = e3;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                    sb.append("]");
                    if (isDone()) {
                    }
                    sb.append("]");
                    return sb.toString();
                } catch (StackOverflowError e8) {
                    e = e8;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                    sb.append("]");
                    if (isDone()) {
                    }
                    sb.append("]");
                    return sb.toString();
                }
                sb.append("]");
            } else {
                try {
                    str = mo16273l();
                    if (str != null) {
                    }
                    str = null;
                } catch (Exception | StackOverflowError e9) {
                    str = "Exception thrown from implementation: " + e9.getClass();
                }
                if (str != null) {
                    sb.append(", info=[");
                    sb.append(str);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                m16286b(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: d */
    public void mo16275d() {
    }

    /* renamed from: k */
    public void mo16288k() {
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f43547m;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC10180e))) {
                return m16282h(obj2);
            }
            C10189n c10189n = this.f43549o;
            C10189n c10189n2 = C10189n.f43540c;
            if (c10189n != c10189n2) {
                C10189n c10189n3 = new C10189n();
                do {
                    AbstractC6773z abstractC6773z = f43545r;
                    abstractC6773z.mo12104s(c10189n3, c10189n);
                    if (abstractC6773z.mo12101m(this, c10189n, c10189n3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f43547m;
                            } else {
                                m16289m(c10189n3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC10180e))));
                        return m16282h(obj);
                    }
                    c10189n = this.f43549o;
                } while (c10189n != c10189n2);
            }
            Object obj3 = this.f43547m;
            Objects.requireNonNull(obj3);
            return m16282h(obj3);
        }
        throw new InterruptedException();
    }
}
