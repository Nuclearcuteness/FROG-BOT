package p357o7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p271f3.AbstractC7166j;
import p340m7.C10225w;

/* renamed from: o7.a */
/* loaded from: classes.dex */
public final class C10359a extends Thread {

    /* renamed from: u */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f44213u = AtomicIntegerFieldUpdater.newUpdater(C10359a.class, "workerCtl$volatile");
    private volatile int indexInArray;

    /* renamed from: m */
    public final C10372n f44214m;

    /* renamed from: n */
    public final C5457x f44215n;
    private volatile Object nextParkedWorker;

    /* renamed from: o */
    public EnumC10360b f44216o;

    /* renamed from: p */
    public long f44217p;

    /* renamed from: q */
    public long f44218q;

    /* renamed from: r */
    public int f44219r;

    /* renamed from: s */
    public boolean f44220s;

    /* renamed from: t */
    public final /* synthetic */ ExecutorC10361c f44221t;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C10359a(ExecutorC10361c executorC10361c, int i8) {
        this.f44221t = executorC10361c;
        setDaemon(true);
        setContextClassLoader(executorC10361c.getClass().getClassLoader());
        this.f44214m = new C10372n();
        this.f44215n = new C5457x();
        this.f44216o = EnumC10360b.f44225p;
        this.nextParkedWorker = ExecutorC10361c.f44231w;
        int nanoTime = (int) System.nanoTime();
        this.f44219r = nanoTime == 0 ? 42 : nanoTime;
        m16591f(i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractRunnableC10367i m16586a(boolean z8) {
        AbstractRunnableC10367i m16590e;
        AbstractRunnableC10367i m16590e2;
        ExecutorC10361c executorC10361c;
        long j8;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AbstractRunnableC10367i abstractRunnableC10367i;
        EnumC10360b enumC10360b = this.f44216o;
        EnumC10360b enumC10360b2 = EnumC10360b.f44222m;
        AbstractRunnableC10367i abstractRunnableC10367i2 = null;
        C10372n c10372n = this.f44214m;
        ExecutorC10361c executorC10361c2 = this.f44221t;
        if (enumC10360b != enumC10360b2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC10361c.f44229u;
            do {
                executorC10361c = this.f44221t;
                j8 = atomicLongFieldUpdater.get(executorC10361c);
                if (((int) ((9223367638808264704L & j8) >> 42)) == 0) {
                    c10372n.getClass();
                    do {
                        atomicReferenceFieldUpdater = C10372n.f44257b;
                        abstractRunnableC10367i = (AbstractRunnableC10367i) atomicReferenceFieldUpdater.get(c10372n);
                        if (abstractRunnableC10367i == null || abstractRunnableC10367i.f44245n.f44246a != 1) {
                            int i8 = C10372n.f44259d.get(c10372n);
                            int i9 = C10372n.f44258c.get(c10372n);
                            while (true) {
                                if (i8 == i9 || C10372n.f44260e.get(c10372n) == 0) {
                                    break;
                                }
                                i9--;
                                AbstractRunnableC10367i m16603c = c10372n.m16603c(i9, true);
                                if (m16603c != null) {
                                    abstractRunnableC10367i2 = m16603c;
                                    break;
                                }
                            }
                        }
                        if (abstractRunnableC10367i2 == null) {
                            return abstractRunnableC10367i2;
                        }
                        AbstractRunnableC10367i abstractRunnableC10367i3 = (AbstractRunnableC10367i) executorC10361c2.f44237r.m16326c();
                        return abstractRunnableC10367i3 == null ? m16594i(1) : abstractRunnableC10367i3;
                    } while (!AbstractC7166j.m12503D(atomicReferenceFieldUpdater, c10372n, abstractRunnableC10367i));
                    abstractRunnableC10367i2 = abstractRunnableC10367i;
                    if (abstractRunnableC10367i2 == null) {
                    }
                }
            } while (!ExecutorC10361c.f44229u.compareAndSet(executorC10361c, j8, j8 - 4398046511104L));
            this.f44216o = EnumC10360b.f44222m;
        }
        if (z8) {
            boolean z9 = m16589d(executorC10361c2.f44232m * 2) == 0;
            if (z9 && (m16590e2 = m16590e()) != null) {
                return m16590e2;
            }
            c10372n.getClass();
            AbstractRunnableC10367i abstractRunnableC10367i4 = (AbstractRunnableC10367i) C10372n.f44257b.getAndSet(c10372n, null);
            if (abstractRunnableC10367i4 == null) {
                abstractRunnableC10367i4 = c10372n.m16602b();
            }
            if (abstractRunnableC10367i4 != null) {
                return abstractRunnableC10367i4;
            }
            if (!z9 && (m16590e = m16590e()) != null) {
                return m16590e;
            }
        } else {
            AbstractRunnableC10367i m16590e3 = m16590e();
            if (m16590e3 != null) {
                return m16590e3;
            }
        }
        return m16594i(3);
    }

    /* renamed from: b */
    public final int m16587b() {
        return this.indexInArray;
    }

    /* renamed from: c */
    public final Object m16588c() {
        return this.nextParkedWorker;
    }

    /* renamed from: d */
    public final int m16589d(int i8) {
        int i9 = this.f44219r;
        int i10 = i9 ^ (i9 << 13);
        int i11 = i10 ^ (i10 >> 17);
        int i12 = i11 ^ (i11 << 5);
        this.f44219r = i12;
        int i13 = i8 - 1;
        return (i13 & i8) == 0 ? i12 & i13 : (i12 & Integer.MAX_VALUE) % i8;
    }

    /* renamed from: e */
    public final AbstractRunnableC10367i m16590e() {
        int m16589d = m16589d(2);
        ExecutorC10361c executorC10361c = this.f44221t;
        if (m16589d == 0) {
            AbstractRunnableC10367i abstractRunnableC10367i = (AbstractRunnableC10367i) executorC10361c.f44236q.m16326c();
            return abstractRunnableC10367i != null ? abstractRunnableC10367i : (AbstractRunnableC10367i) executorC10361c.f44237r.m16326c();
        }
        AbstractRunnableC10367i abstractRunnableC10367i2 = (AbstractRunnableC10367i) executorC10361c.f44237r.m16326c();
        return abstractRunnableC10367i2 != null ? abstractRunnableC10367i2 : (AbstractRunnableC10367i) executorC10361c.f44236q.m16326c();
    }

    /* renamed from: f */
    public final void m16591f(int i8) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f44221t.f44235p);
        sb.append("-worker-");
        sb.append(i8 == 0 ? "TERMINATED" : String.valueOf(i8));
        setName(sb.toString());
        this.indexInArray = i8;
    }

    /* renamed from: g */
    public final void m16592g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* renamed from: h */
    public final boolean m16593h(EnumC10360b enumC10360b) {
        EnumC10360b enumC10360b2 = this.f44216o;
        boolean z8 = enumC10360b2 == EnumC10360b.f44222m;
        if (z8) {
            ExecutorC10361c.f44229u.addAndGet(this.f44221t, 4398046511104L);
        }
        if (enumC10360b2 != enumC10360b) {
            this.f44216o = enumC10360b;
        }
        return z8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
    
        r7 = -2;
        r23 = r6;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractRunnableC10367i m16594i(int i8) {
        int i9;
        long j8;
        AbstractRunnableC10367i abstractRunnableC10367i;
        long j9;
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC10361c.f44229u;
        ExecutorC10361c executorC10361c = this.f44221t;
        int i10 = (int) (atomicLongFieldUpdater.get(executorC10361c) & 2097151);
        AbstractRunnableC10367i abstractRunnableC10367i2 = null;
        if (i10 < 2) {
            return null;
        }
        int m16589d = m16589d(i10);
        int i11 = 0;
        long j11 = Long.MAX_VALUE;
        while (i11 < i10) {
            int i12 = m16589d + 1;
            if (i12 > i10) {
                i12 = 1;
            }
            C10359a c10359a = (C10359a) executorC10361c.f44238s.m16332b(i12);
            if (c10359a == null || c10359a == this) {
                i9 = i12;
            } else {
                C10372n c10372n = c10359a.f44214m;
                if (i8 == 3) {
                    abstractRunnableC10367i = c10372n.m16602b();
                    j8 = 0;
                } else {
                    c10372n.getClass();
                    int i13 = C10372n.f44259d.get(c10372n);
                    int i14 = C10372n.f44258c.get(c10372n);
                    boolean z8 = i8 == 1;
                    while (true) {
                        if (i13 == i14) {
                            j8 = 0;
                            break;
                        }
                        j8 = 0;
                        if (!z8 || C10372n.f44260e.get(c10372n) != 0) {
                            int i15 = i13 + 1;
                            abstractRunnableC10367i = c10372n.m16603c(i13, z8);
                            if (abstractRunnableC10367i != null) {
                                break;
                            }
                            i13 = i15;
                        } else {
                            break;
                        }
                    }
                    abstractRunnableC10367i = abstractRunnableC10367i2;
                }
                C5457x c5457x = this.f44215n;
                if (abstractRunnableC10367i != null) {
                    c5457x.f22113m = abstractRunnableC10367i;
                    i9 = i12;
                    j10 = -1;
                    j9 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10372n.f44257b;
                        AbstractRunnableC10367i abstractRunnableC10367i3 = (AbstractRunnableC10367i) atomicReferenceFieldUpdater.get(c10372n);
                        if (abstractRunnableC10367i3 == null) {
                            j9 = -1;
                            break;
                        }
                        j9 = -1;
                        if (((abstractRunnableC10367i3.f44245n.f44246a == 1 ? 1 : 2) & i8) == 0) {
                            break;
                        }
                        AbstractC10370l.f44253f.getClass();
                        i9 = i12;
                        long nanoTime = System.nanoTime() - abstractRunnableC10367i3.f44244m;
                        long j12 = AbstractC10370l.f44249b;
                        if (nanoTime < j12) {
                            j10 = j12 - nanoTime;
                            abstractRunnableC10367i2 = null;
                            break;
                        }
                        do {
                            abstractRunnableC10367i2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(c10372n, abstractRunnableC10367i3, null)) {
                                c5457x.f22113m = abstractRunnableC10367i3;
                                j10 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(c10372n) == abstractRunnableC10367i3);
                        i12 = i9;
                        abstractRunnableC10367i2 = null;
                    }
                }
                if (j10 == j9) {
                    AbstractRunnableC10367i abstractRunnableC10367i4 = (AbstractRunnableC10367i) c5457x.f22113m;
                    c5457x.f22113m = abstractRunnableC10367i2;
                    return abstractRunnableC10367i4;
                }
                if (j10 > j8) {
                    j11 = Math.min(j11, j10);
                }
            }
            i11++;
            m16589d = i9;
            abstractRunnableC10367i2 = null;
        }
        if (j11 == Long.MAX_VALUE) {
            j11 = 0;
        }
        this.f44218q = j11;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j8;
        int i8;
        long j9;
        loop0: while (true) {
            boolean z8 = false;
            while (true) {
                ExecutorC10361c executorC10361c = this.f44221t;
                executorC10361c.getClass();
                if (ExecutorC10361c.f44230v.get(executorC10361c) == 0) {
                    EnumC10360b enumC10360b = this.f44216o;
                    EnumC10360b enumC10360b2 = EnumC10360b.f44226q;
                    if (enumC10360b == enumC10360b2) {
                        break loop0;
                    }
                    AbstractRunnableC10367i m16586a = m16586a(this.f44220s);
                    if (m16586a != null) {
                        this.f44218q = 0L;
                        int i9 = m16586a.f44245n.f44246a;
                        this.f44217p = 0L;
                        if (this.f44216o == EnumC10360b.f44224o) {
                            this.f44216o = EnumC10360b.f44223n;
                        }
                        ExecutorC10361c executorC10361c2 = this.f44221t;
                        if (i9 != 0 && m16593h(EnumC10360b.f44223n) && !executorC10361c2.m16600m() && !executorC10361c2.m16599l(ExecutorC10361c.f44229u.get(executorC10361c2))) {
                            executorC10361c2.m16600m();
                        }
                        executorC10361c2.getClass();
                        try {
                            m16586a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        if (i9 != 0) {
                            ExecutorC10361c.f44229u.addAndGet(executorC10361c2, -2097152L);
                            if (this.f44216o != enumC10360b2) {
                                this.f44216o = EnumC10360b.f44225p;
                            }
                        }
                    } else {
                        this.f44220s = false;
                        if (this.f44218q == 0) {
                            Object obj = this.nextParkedWorker;
                            C10225w c10225w = ExecutorC10361c.f44231w;
                            long j10 = 2097151;
                            if (obj != c10225w) {
                                f44213u.set(this, -1);
                                while (this.nextParkedWorker != ExecutorC10361c.f44231w) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f44213u;
                                    if (atomicIntegerFieldUpdater.get(this) == -1) {
                                        ExecutorC10361c executorC10361c3 = this.f44221t;
                                        executorC10361c3.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = ExecutorC10361c.f44230v;
                                        if (atomicIntegerFieldUpdater2.get(executorC10361c3) != 0) {
                                            break;
                                        }
                                        EnumC10360b enumC10360b3 = this.f44216o;
                                        EnumC10360b enumC10360b4 = EnumC10360b.f44226q;
                                        if (enumC10360b3 == enumC10360b4) {
                                            break;
                                        }
                                        m16593h(EnumC10360b.f44224o);
                                        Thread.interrupted();
                                        if (this.f44217p == 0) {
                                            j9 = j10;
                                            this.f44217p = System.nanoTime() + this.f44221t.f44234o;
                                        } else {
                                            j9 = j10;
                                        }
                                        LockSupport.parkNanos(this.f44221t.f44234o);
                                        if (System.nanoTime() - this.f44217p >= 0) {
                                            this.f44217p = 0L;
                                            ExecutorC10361c executorC10361c4 = this.f44221t;
                                            synchronized (executorC10361c4.f44238s) {
                                                try {
                                                    if (!(atomicIntegerFieldUpdater2.get(executorC10361c4) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC10361c.f44229u;
                                                        if (((int) (atomicLongFieldUpdater2.get(executorC10361c4) & j9)) > executorC10361c4.f44232m) {
                                                            if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                int i10 = this.indexInArray;
                                                                m16591f(0);
                                                                executorC10361c4.m16598i(this, i10, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(executorC10361c4) & j9);
                                                                if (andDecrement != i10) {
                                                                    Object m16332b = executorC10361c4.f44238s.m16332b(andDecrement);
                                                                    AbstractC5444k.m9025e(m16332b);
                                                                    C10359a c10359a = (C10359a) m16332b;
                                                                    executorC10361c4.f44238s.m16333c(i10, c10359a);
                                                                    c10359a.m16591f(i10);
                                                                    executorC10361c4.m16598i(c10359a, andDecrement, i10);
                                                                }
                                                                executorC10361c4.f44238s.m16333c(andDecrement, null);
                                                                this.f44216o = enumC10360b4;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                        }
                                        j10 = j9;
                                    }
                                }
                            } else {
                                ExecutorC10361c executorC10361c5 = this.f44221t;
                                executorC10361c5.getClass();
                                if (this.nextParkedWorker == c10225w) {
                                    do {
                                        atomicLongFieldUpdater = ExecutorC10361c.f44228t;
                                        j8 = atomicLongFieldUpdater.get(executorC10361c5);
                                        i8 = this.indexInArray;
                                        this.nextParkedWorker = executorC10361c5.f44238s.m16332b((int) (j8 & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(executorC10361c5, j8, ((2097152 + j8) & (-2097152)) | i8));
                                }
                            }
                        } else {
                            if (z8) {
                                m16593h(EnumC10360b.f44224o);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f44218q);
                                this.f44218q = 0L;
                                break;
                            }
                            z8 = true;
                        }
                    }
                } else {
                    break loop0;
                }
            }
        }
        m16593h(EnumC10360b.f44226q);
    }
}
