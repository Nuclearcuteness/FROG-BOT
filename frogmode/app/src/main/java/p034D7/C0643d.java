package p034D7;

import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import p009B0.C0307x;
import p016B7.AbstractC0387c;
import p016B7.ThreadFactoryC0386b;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: D7.d */
/* loaded from: classes.dex */
public final class C0643d {

    /* renamed from: h */
    public static final C0643d f2275h;

    /* renamed from: i */
    public static final Logger f2276i;

    /* renamed from: a */
    public final C0307x f2277a;

    /* renamed from: c */
    public boolean f2279c;

    /* renamed from: d */
    public long f2280d;

    /* renamed from: b */
    public int f2278b = 10000;

    /* renamed from: e */
    public final ArrayList f2281e = new ArrayList();

    /* renamed from: f */
    public final ArrayList f2282f = new ArrayList();

    /* renamed from: g */
    public final RunnableC0642c f2283g = new RunnableC0642c(0, this);

    static {
        String str = AbstractC0387c.f1320h + " TaskRunner";
        AbstractC5444k.m9028h(str, "name");
        f2275h = new C0643d(new C0307x(new ThreadFactoryC0386b(str, true)));
        Logger logger = Logger.getLogger(C0643d.class.getName());
        AbstractC5444k.m9027g(logger, "getLogger(TaskRunner::class.java.name)");
        f2276i = logger;
    }

    public C0643d(C0307x c0307x) {
        this.f2277a = c0307x;
    }

    /* renamed from: a */
    public static final void m1505a(C0643d c0643d, AbstractC0640a abstractC0640a) {
        c0643d.getClass();
        byte[] bArr = AbstractC0387c.f1313a;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(abstractC0640a.f2263a);
        try {
            long mo1193a = abstractC0640a.mo1193a();
            synchronized (c0643d) {
                c0643d.m1506b(abstractC0640a, mo1193a);
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (c0643d) {
                c0643d.m1506b(abstractC0640a, -1L);
                currentThread.setName(name);
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m1506b(AbstractC0640a abstractC0640a, long j8) {
        byte[] bArr = AbstractC0387c.f1313a;
        C0641b c0641b = abstractC0640a.f2265c;
        AbstractC5444k.m9025e(c0641b);
        if (c0641b.f2270d != abstractC0640a) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z8 = c0641b.f2272f;
        c0641b.f2272f = false;
        c0641b.f2270d = null;
        this.f2281e.remove(c0641b);
        if (j8 != -1 && !z8 && !c0641b.f2269c) {
            c0641b.m1500e(abstractC0640a, j8, true);
        }
        if (c0641b.f2271e.isEmpty()) {
            return;
        }
        this.f2282f.add(c0641b);
    }

    /* renamed from: c */
    public final AbstractC0640a m1507c() {
        ArrayList arrayList;
        AbstractC0640a abstractC0640a;
        boolean z8;
        byte[] bArr = AbstractC0387c.f1313a;
        while (true) {
            ArrayList arrayList2 = this.f2282f;
            if (arrayList2.isEmpty()) {
                return null;
            }
            C0307x c0307x = this.f2277a;
            long nanoTime = System.nanoTime();
            int size = arrayList2.size();
            long j8 = Long.MAX_VALUE;
            AbstractC0640a abstractC0640a2 = null;
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    arrayList = arrayList2;
                    abstractC0640a = null;
                    z8 = false;
                    break;
                }
                Object obj = arrayList2.get(i8);
                i8++;
                abstractC0640a = null;
                AbstractC0640a abstractC0640a3 = (AbstractC0640a) ((C0641b) obj).f2271e.get(0);
                arrayList = arrayList2;
                long max = Math.max(0L, abstractC0640a3.f2266d - nanoTime);
                if (max > 0) {
                    j8 = Math.min(max, j8);
                } else {
                    if (abstractC0640a2 != null) {
                        z8 = true;
                        break;
                    }
                    abstractC0640a2 = abstractC0640a3;
                }
                arrayList2 = arrayList;
            }
            ArrayList arrayList3 = this.f2281e;
            if (abstractC0640a2 != null) {
                byte[] bArr2 = AbstractC0387c.f1313a;
                abstractC0640a2.f2266d = -1L;
                C0641b c0641b = abstractC0640a2.f2265c;
                AbstractC5444k.m9025e(c0641b);
                c0641b.f2271e.remove(abstractC0640a2);
                ArrayList arrayList4 = arrayList;
                arrayList4.remove(c0641b);
                c0641b.f2270d = abstractC0640a2;
                arrayList3.add(c0641b);
                if (z8 || (!this.f2279c && !arrayList4.isEmpty())) {
                    RunnableC0642c runnableC0642c = this.f2283g;
                    AbstractC5444k.m9028h(runnableC0642c, "runnable");
                    ((ThreadPoolExecutor) c0307x.f990n).execute(runnableC0642c);
                }
                return abstractC0640a2;
            }
            ArrayList arrayList5 = arrayList;
            if (this.f2279c) {
                if (j8 >= this.f2280d - nanoTime) {
                    return abstractC0640a;
                }
                notify();
                return abstractC0640a;
            }
            this.f2279c = true;
            this.f2280d = nanoTime + j8;
            try {
                try {
                    long j9 = j8 / 1000000;
                    Long.signum(j9);
                    long j10 = j8 - (1000000 * j9);
                    if (j9 > 0 || j8 > 0) {
                        wait(j9, (int) j10);
                    }
                } catch (InterruptedException unused) {
                    for (int size2 = arrayList3.size() - 1; -1 < size2; size2--) {
                        ((C0641b) arrayList3.get(size2)).m1498b();
                    }
                    for (int size3 = arrayList5.size() - 1; -1 < size3; size3--) {
                        C0641b c0641b2 = (C0641b) arrayList5.get(size3);
                        c0641b2.m1498b();
                        if (c0641b2.f2271e.isEmpty()) {
                            arrayList5.remove(size3);
                        }
                    }
                }
            } finally {
                this.f2279c = false;
            }
        }
    }

    /* renamed from: d */
    public final void m1508d(C0641b c0641b) {
        AbstractC5444k.m9028h(c0641b, "taskQueue");
        byte[] bArr = AbstractC0387c.f1313a;
        if (c0641b.f2270d == null) {
            boolean isEmpty = c0641b.f2271e.isEmpty();
            ArrayList arrayList = this.f2282f;
            if (isEmpty) {
                arrayList.remove(c0641b);
            } else {
                AbstractC5444k.m9028h(arrayList, "<this>");
                if (!arrayList.contains(c0641b)) {
                    arrayList.add(c0641b);
                }
            }
        }
        boolean z8 = this.f2279c;
        C0307x c0307x = this.f2277a;
        if (z8) {
            notify();
            return;
        }
        RunnableC0642c runnableC0642c = this.f2283g;
        AbstractC5444k.m9028h(runnableC0642c, "runnable");
        ((ThreadPoolExecutor) c0307x.f990n).execute(runnableC0642c);
    }

    /* renamed from: e */
    public final C0641b m1509e() {
        int i8;
        synchronized (this) {
            i8 = this.f2278b;
            this.f2278b = i8 + 1;
        }
        return new C0641b(this, AbstractC10303E.m16467u(i8, "Q"));
    }
}
