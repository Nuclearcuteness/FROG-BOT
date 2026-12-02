package p136P7;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p100L4.C2792A;
import p195W6.AbstractC5444k;

/* renamed from: P7.f */
/* loaded from: classes.dex */
public class C3584f extends C3577M {

    /* renamed from: h */
    public static final ReentrantLock f12974h;

    /* renamed from: i */
    public static final Condition f12975i;

    /* renamed from: j */
    public static final long f12976j;

    /* renamed from: k */
    public static final long f12977k;

    /* renamed from: l */
    public static C3584f f12978l;

    /* renamed from: e */
    public int f12979e;

    /* renamed from: f */
    public C3584f f12980f;

    /* renamed from: g */
    public long f12981g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f12974h = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        AbstractC5444k.m9027g(newCondition, "newCondition(...)");
        f12975i = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f12976j = millis;
        f12977k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* renamed from: i */
    public final void m6636i() {
        long j8 = this.f12960c;
        boolean z8 = this.f12958a;
        if (j8 != 0 || z8) {
            ReentrantLock reentrantLock = f12974h;
            reentrantLock.lock();
            try {
                if (this.f12979e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f12979e = 1;
                C2792A.m5100b(this, j8, z8);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* renamed from: j */
    public final boolean m6637j() {
        ReentrantLock reentrantLock = f12974h;
        reentrantLock.lock();
        try {
            int i8 = this.f12979e;
            this.f12979e = 0;
            if (i8 != 1) {
                return i8 == 2;
            }
            C3584f c3584f = f12978l;
            while (c3584f != null) {
                C3584f c3584f2 = c3584f.f12980f;
                if (c3584f2 == this) {
                    c3584f.f12980f = this.f12980f;
                    this.f12980f = null;
                    return false;
                }
                c3584f = c3584f2;
            }
            throw new IllegalStateException("node was not found in the queue");
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: k */
    public void mo2004k() {
    }
}
