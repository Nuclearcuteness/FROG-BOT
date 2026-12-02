package p293h7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p340m7.C10225w;
import p340m7.C10228z;

/* renamed from: h7.X */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC7666X implements Runnable, Comparable, InterfaceC7660S {
    private volatile Object _heap;

    /* renamed from: m */
    public long f31487m;

    /* renamed from: n */
    public int f31488n = -1;

    public AbstractRunnableC7666X(long j8) {
        this.f31487m = j8;
    }

    @Override // p293h7.InterfaceC7660S
    /* renamed from: a */
    public final void mo13207a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                C10225w c10225w = AbstractC7635F.f31449b;
                if (obj == c10225w) {
                    return;
                }
                C7667Y c7667y = obj instanceof C7667Y ? (C7667Y) obj : null;
                if (c7667y != null) {
                    c7667y.m16339c(this);
                }
                this._heap = c10225w;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final C10228z m13272b() {
        Object obj = this._heap;
        if (obj instanceof C10228z) {
            return (C10228z) obj;
        }
        return null;
    }

    /* renamed from: c */
    public final int m13273c(long j8, C7667Y c7667y, AbstractC7668Z abstractC7668Z) {
        synchronized (this) {
            if (this._heap == AbstractC7635F.f31449b) {
                return 2;
            }
            synchronized (c7667y) {
                try {
                    AbstractRunnableC7666X[] abstractRunnableC7666XArr = c7667y.f43621a;
                    AbstractRunnableC7666X abstractRunnableC7666X = abstractRunnableC7666XArr != null ? abstractRunnableC7666XArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC7668Z.f31490s;
                    abstractC7668Z.getClass();
                    if (AbstractC7668Z.f31492u.get(abstractC7668Z) != 0) {
                        return 1;
                    }
                    if (abstractRunnableC7666X == null) {
                        c7667y.f31489c = j8;
                    } else {
                        long j9 = abstractRunnableC7666X.f31487m;
                        if (j9 - j8 < 0) {
                            j8 = j9;
                        }
                        if (j8 - c7667y.f31489c > 0) {
                            c7667y.f31489c = j8;
                        }
                    }
                    long j10 = this.f31487m;
                    long j11 = c7667y.f31489c;
                    if (j10 - j11 < 0) {
                        this.f31487m = j11;
                    }
                    c7667y.m16337a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j8 = this.f31487m - ((AbstractRunnableC7666X) obj).f31487m;
        if (j8 > 0) {
            return 1;
        }
        return j8 < 0 ? -1 : 0;
    }

    /* renamed from: e */
    public final void m13274e(C7667Y c7667y) {
        if (this._heap == AbstractC7635F.f31449b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = c7667y;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f31487m + ']';
    }
}
