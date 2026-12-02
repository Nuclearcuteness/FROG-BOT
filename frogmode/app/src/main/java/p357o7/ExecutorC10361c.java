package p357o7;

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p293h7.AbstractC7635F;
import p340m7.C10214l;
import p340m7.C10216n;
import p340m7.C10221s;
import p340m7.C10225w;

/* renamed from: o7.c */
/* loaded from: classes.dex */
public final class ExecutorC10361c implements Executor, Closeable, AutoCloseable {

    /* renamed from: t */
    public static final /* synthetic */ AtomicLongFieldUpdater f44228t = AtomicLongFieldUpdater.newUpdater(ExecutorC10361c.class, "parkedWorkersStack$volatile");

    /* renamed from: u */
    public static final /* synthetic */ AtomicLongFieldUpdater f44229u = AtomicLongFieldUpdater.newUpdater(ExecutorC10361c.class, "controlState$volatile");

    /* renamed from: v */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f44230v = AtomicIntegerFieldUpdater.newUpdater(ExecutorC10361c.class, "_isTerminated$volatile");

    /* renamed from: w */
    public static final C10225w f44231w = new C10225w("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: m */
    public final int f44232m;

    /* renamed from: n */
    public final int f44233n;

    /* renamed from: o */
    public final long f44234o;

    /* renamed from: p */
    public final String f44235p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* renamed from: q */
    public final C10364f f44236q;

    /* renamed from: r */
    public final C10364f f44237r;

    /* renamed from: s */
    public final C10221s f44238s;

    public ExecutorC10361c(int i8, int i9, long j8, String str) {
        this.f44232m = i8;
        this.f44233n = i9;
        this.f44234o = j8;
        this.f44235p = str;
        if (i8 < 1) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Core pool size ", i8, " should be at least 1").toString());
        }
        if (i9 < i8) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i9, i8, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i9 > 2097150) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Max pool size ", i9, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j8 <= 0) {
            throw new IllegalArgumentException(AbstractC0203L.m512m(j8, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.f44236q = new C10364f();
        this.f44237r = new C10364f();
        this.f44238s = new C10221s((i8 + 1) * 2);
        this.controlState$volatile = i8 << 42;
        this._isTerminated$volatile = 0;
    }

    /* renamed from: e */
    public static /* synthetic */ void m16595e(ExecutorC10361c executorC10361c, Runnable runnable, int i8) {
        executorC10361c.m16597c(runnable, AbstractC10370l.f44254g, (i8 & 4) == 0);
    }

    /* renamed from: b */
    public final int m16596b() {
        synchronized (this.f44238s) {
            try {
                if (f44230v.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f44229u;
                long j8 = atomicLongFieldUpdater.get(this);
                int i8 = (int) (j8 & 2097151);
                int i9 = i8 - ((int) ((j8 & 4398044413952L) >> 21));
                if (i9 < 0) {
                    i9 = 0;
                }
                if (i9 >= this.f44232m) {
                    return 0;
                }
                if (i8 >= this.f44233n) {
                    return 0;
                }
                int i10 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i10 <= 0 || this.f44238s.m16332b(i10) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C10359a c10359a = new C10359a(this, i10);
                this.f44238s.m16333c(i10, c10359a);
                if (i10 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i11 = i9 + 1;
                c10359a.start();
                return i11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final void m16597c(Runnable runnable, C10368j c10368j, boolean z8) {
        AbstractRunnableC10367i c10369k;
        EnumC10360b enumC10360b;
        AbstractC10370l.f44253f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC10367i) {
            c10369k = (AbstractRunnableC10367i) runnable;
            c10369k.f44244m = nanoTime;
            c10369k.f44245n = c10368j;
        } else {
            c10369k = new C10369k(runnable, nanoTime, c10368j);
        }
        boolean z9 = false;
        boolean z10 = c10369k.f44245n.f44246a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44229u;
        long addAndGet = z10 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        C10359a c10359a = currentThread instanceof C10359a ? (C10359a) currentThread : null;
        if (c10359a == null || !AbstractC5444k.m9023c(c10359a.f44221t, this)) {
            c10359a = null;
        }
        if (c10359a != null && (enumC10360b = c10359a.f44216o) != EnumC10360b.f44226q && (c10369k.f44245n.f44246a != 0 || enumC10360b != EnumC10360b.f44223n)) {
            c10359a.f44220s = true;
            C10372n c10372n = c10359a.f44214m;
            if (z8) {
                c10369k = c10372n.m16601a(c10369k);
            } else {
                c10372n.getClass();
                AbstractRunnableC10367i abstractRunnableC10367i = (AbstractRunnableC10367i) C10372n.f44257b.getAndSet(c10372n, c10369k);
                c10369k = abstractRunnableC10367i == null ? null : c10372n.m16601a(abstractRunnableC10367i);
            }
        }
        if (c10369k != null) {
            if (!(c10369k.f44245n.f44246a == 1 ? this.f44237r.m16324a(c10369k) : this.f44236q.m16324a(c10369k))) {
                throw new RejectedExecutionException(AbstractC5147m.m8448s(new StringBuilder(), this.f44235p, " was terminated"));
            }
        }
        if (z8 && c10359a != null) {
            z9 = true;
        }
        if (z10) {
            if (z9 || m16600m() || m16599l(addAndGet)) {
                return;
            }
            m16600m();
            return;
        }
        if (z9 || m16600m() || m16599l(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m16600m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a4, code lost:
    
        if (r1 == null) goto L44;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i8;
        AbstractRunnableC10367i abstractRunnableC10367i;
        if (f44230v.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            C10359a c10359a = currentThread instanceof C10359a ? (C10359a) currentThread : null;
            if (c10359a == null || !AbstractC5444k.m9023c(c10359a.f44221t, this)) {
                c10359a = null;
            }
            synchronized (this.f44238s) {
                i8 = (int) (f44229u.get(this) & 2097151);
            }
            if (1 <= i8) {
                int i9 = 1;
                while (true) {
                    Object m16332b = this.f44238s.m16332b(i9);
                    AbstractC5444k.m9025e(m16332b);
                    C10359a c10359a2 = (C10359a) m16332b;
                    if (c10359a2 != c10359a) {
                        while (c10359a2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(c10359a2);
                            c10359a2.join(10000L);
                        }
                        C10372n c10372n = c10359a2.f44214m;
                        C10364f c10364f = this.f44237r;
                        c10372n.getClass();
                        AbstractRunnableC10367i abstractRunnableC10367i2 = (AbstractRunnableC10367i) C10372n.f44257b.getAndSet(c10372n, null);
                        if (abstractRunnableC10367i2 != null) {
                            c10364f.m16324a(abstractRunnableC10367i2);
                        }
                        while (true) {
                            AbstractRunnableC10367i m16602b = c10372n.m16602b();
                            if (m16602b == null) {
                                break;
                            } else {
                                c10364f.m16324a(m16602b);
                            }
                        }
                    }
                    if (i9 == i8) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            C10364f c10364f2 = this.f44237r;
            c10364f2.getClass();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10214l.f43598a;
                C10216n c10216n = (C10216n) atomicReferenceFieldUpdater.get(c10364f2);
                if (c10216n.m16328b()) {
                    break;
                } else {
                    AbstractC7166j.m12525s(atomicReferenceFieldUpdater, c10364f2, c10216n, c10216n.m16329c());
                }
            }
            C10364f c10364f3 = this.f44236q;
            c10364f3.getClass();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C10214l.f43598a;
                C10216n c10216n2 = (C10216n) atomicReferenceFieldUpdater2.get(c10364f3);
                if (c10216n2.m16328b()) {
                    break;
                } else {
                    AbstractC7166j.m12525s(atomicReferenceFieldUpdater2, c10364f3, c10216n2, c10216n2.m16329c());
                }
            }
            while (true) {
                if (c10359a != null) {
                    abstractRunnableC10367i = c10359a.m16586a(true);
                }
                abstractRunnableC10367i = (AbstractRunnableC10367i) this.f44236q.m16326c();
                if (abstractRunnableC10367i == null && (abstractRunnableC10367i = (AbstractRunnableC10367i) this.f44237r.m16326c()) == null) {
                    break;
                }
                try {
                    abstractRunnableC10367i.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (c10359a != null) {
                c10359a.m16593h(EnumC10360b.f44226q);
            }
            f44228t.set(this, 0L);
            f44229u.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m16595e(this, runnable, 6);
    }

    /* renamed from: i */
    public final void m16598i(C10359a c10359a, int i8, int i9) {
        while (true) {
            long j8 = f44228t.get(this);
            int i10 = (int) (2097151 & j8);
            long j9 = (2097152 + j8) & (-2097152);
            if (i10 == i8) {
                if (i9 == 0) {
                    Object m16588c = c10359a.m16588c();
                    while (true) {
                        if (m16588c == f44231w) {
                            i10 = -1;
                            break;
                        }
                        if (m16588c == null) {
                            i10 = 0;
                            break;
                        }
                        C10359a c10359a2 = (C10359a) m16588c;
                        i10 = c10359a2.m16587b();
                        if (i10 != 0) {
                            break;
                        } else {
                            m16588c = c10359a2.m16588c();
                        }
                    }
                } else {
                    i10 = i9;
                }
            }
            if (i10 >= 0) {
                if (f44228t.compareAndSet(this, j8, j9 | i10)) {
                    return;
                }
            }
        }
    }

    /* renamed from: l */
    public final boolean m16599l(long j8) {
        int i8 = ((int) (2097151 & j8)) - ((int) ((j8 & 4398044413952L) >> 21));
        if (i8 < 0) {
            i8 = 0;
        }
        int i9 = this.f44232m;
        if (i8 < i9) {
            int m16596b = m16596b();
            if (m16596b == 1 && i9 > 1) {
                m16596b();
            }
            if (m16596b > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public final boolean m16600m() {
        C10225w c10225w;
        int i8;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f44228t;
            long j8 = atomicLongFieldUpdater.get(this);
            C10359a c10359a = (C10359a) this.f44238s.m16332b((int) (2097151 & j8));
            if (c10359a == null) {
                c10359a = null;
            } else {
                long j9 = (2097152 + j8) & (-2097152);
                Object m16588c = c10359a.m16588c();
                while (true) {
                    c10225w = f44231w;
                    if (m16588c == c10225w) {
                        i8 = -1;
                        break;
                    }
                    if (m16588c == null) {
                        i8 = 0;
                        break;
                    }
                    C10359a c10359a2 = (C10359a) m16588c;
                    i8 = c10359a2.m16587b();
                    if (i8 != 0) {
                        break;
                    }
                    m16588c = c10359a2.m16588c();
                }
                if (i8 >= 0 && atomicLongFieldUpdater.compareAndSet(this, j8, j9 | i8)) {
                    c10359a.m16592g(c10225w);
                }
            }
            if (c10359a == null) {
                return false;
            }
            if (C10359a.f44213u.compareAndSet(c10359a, -1, 0)) {
                LockSupport.unpark(c10359a);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C10221s c10221s = this.f44238s;
        int m16331a = c10221s.m16331a();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 1; i13 < m16331a; i13++) {
            C10359a c10359a = (C10359a) c10221s.m16332b(i13);
            if (c10359a != null) {
                C10372n c10372n = c10359a.f44214m;
                c10372n.getClass();
                int i14 = C10372n.f44257b.get(c10372n) != null ? (C10372n.f44258c.get(c10372n) - C10372n.f44259d.get(c10372n)) + 1 : C10372n.f44258c.get(c10372n) - C10372n.f44259d.get(c10372n);
                int ordinal = c10359a.f44216o.ordinal();
                if (ordinal == 0) {
                    i8++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i14);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i9++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i14);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i10++;
                } else if (ordinal == 3) {
                    i11++;
                    if (i14 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i14);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (ordinal == 4) {
                    i12++;
                }
            }
        }
        long j8 = f44229u.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f44235p);
        sb4.append('@');
        sb4.append(AbstractC7635F.m13237r(this));
        sb4.append("[Pool Size {core = ");
        int i15 = this.f44232m;
        sb4.append(i15);
        sb4.append(", max = ");
        AbstractC5147m.m8424C(sb4, this.f44233n, "}, Worker States {CPU = ", i8, ", blocking = ");
        AbstractC5147m.m8424C(sb4, i9, ", parked = ", i10, ", dormant = ");
        AbstractC5147m.m8424C(sb4, i11, ", terminated = ", i12, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f44236q.m16325b());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f44237r.m16325b());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j8));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j8) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i15 - ((int) ((j8 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
