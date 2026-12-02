package p293h7;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p050F6.C1144m;
import p093K6.InterfaceC2723j;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p340m7.C10216n;
import p340m7.C10225w;
import p340m7.C10228z;

/* renamed from: h7.Z */
/* loaded from: classes.dex */
public abstract class AbstractC7668Z extends AbstractC7670a0 implements InterfaceC7645K {

    /* renamed from: s */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31490s = AtomicReferenceFieldUpdater.newUpdater(AbstractC7668Z.class, Object.class, "_queue$volatile");

    /* renamed from: t */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31491t = AtomicReferenceFieldUpdater.newUpdater(AbstractC7668Z.class, Object.class, "_delayed$volatile");

    /* renamed from: u */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31492u = AtomicIntegerFieldUpdater.newUpdater(AbstractC7668Z.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // p293h7.InterfaceC7645K
    /* renamed from: J */
    public final void mo13256J(long j8, C7691l c7691l) {
        long j9 = j8 > 0 ? j8 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j8 : 0L;
        if (j9 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            C7664V c7664v = new C7664V(this, j9 + nanoTime, c7691l);
            m13278e0(nanoTime, c7664v);
            c7691l.m13313y(new C7685i(1, c7664v));
        }
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: Q */
    public final void mo3539Q(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        mo13249b0(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00cf, code lost:
    
        if ((((int) (1073741823 & r7)) == ((int) ((r7 & 1152921503533105152L) >> 30))) == false) goto L88;
     */
    @Override // p293h7.AbstractC7670a0
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo13275Y() {
        AbstractRunnableC7666X m16338b;
        AbstractRunnableC7666X m16340d;
        if (!m13288Z()) {
            C7667Y c7667y = (C7667Y) f31491t.get(this);
            Runnable runnable = null;
            if (c7667y != null && C10228z.f43620b.get(c7667y) != 0) {
                long nanoTime = System.nanoTime();
                do {
                    synchronized (c7667y) {
                        try {
                            AbstractRunnableC7666X[] abstractRunnableC7666XArr = c7667y.f43621a;
                            AbstractRunnableC7666X abstractRunnableC7666X = abstractRunnableC7666XArr != null ? abstractRunnableC7666XArr[0] : null;
                            if (abstractRunnableC7666X == null) {
                                m16340d = null;
                            } else {
                                m16340d = ((nanoTime - abstractRunnableC7666X.f31487m) > 0L ? 1 : ((nanoTime - abstractRunnableC7666X.f31487m) == 0L ? 0 : -1)) >= 0 ? m13276c0(abstractRunnableC7666X) : false ? c7667y.m16340d(0) : null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (m16340d != null);
            }
            loop1: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31490s;
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj == null) {
                    break;
                }
                if (!(obj instanceof C10216n)) {
                    if (obj != AbstractC7635F.f31450c) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        runnable = (Runnable) obj;
                        break loop1;
                    }
                    break;
                }
                C10216n c10216n = (C10216n) obj;
                Object m16330d = c10216n.m16330d();
                if (m16330d != C10216n.f43602g) {
                    runnable = (Runnable) m16330d;
                    break;
                }
                C10216n m16329c = c10216n.m16329c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, m16329c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            C1144m c1144m = this.f31497q;
            if (((c1144m == null || c1144m.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = f31490s.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof C10216n) {
                        long j8 = C10216n.f43601f.get((C10216n) obj2);
                    } else if (obj2 == AbstractC7635F.f31450c) {
                        return Long.MAX_VALUE;
                    }
                }
                C7667Y c7667y2 = (C7667Y) f31491t.get(this);
                if (c7667y2 != null && (m16338b = c7667y2.m16338b()) != null) {
                    long nanoTime2 = m16338b.f31487m - System.nanoTime();
                    if (nanoTime2 >= 0) {
                        return nanoTime2;
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    /* renamed from: b0 */
    public void mo13249b0(Runnable runnable) {
        if (!m13276c0(runnable)) {
            RunnableC7637G.f31458v.mo13249b0(runnable);
            return;
        }
        Thread mo13247W = mo13247W();
        if (Thread.currentThread() != mo13247W) {
            LockSupport.unpark(mo13247W);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        return true;
     */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m13276c0(Runnable runnable) {
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31490s;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(f31492u.get(this) != 0)) {
                if (obj != null) {
                    if (!(obj instanceof C10216n)) {
                        if (obj != AbstractC7635F.f31450c) {
                            C10216n c10216n = new C10216n(8, true);
                            c10216n.m16327a((Runnable) obj);
                            c10216n.m16327a(runnable);
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c10216n)) {
                                if (atomicReferenceFieldUpdater.get(this) != obj) {
                                    break;
                                }
                            }
                            break loop0;
                        }
                        break;
                    }
                    C10216n c10216n2 = (C10216n) obj;
                    int m16327a = c10216n2.m16327a(runnable);
                    if (m16327a == 0) {
                        break;
                    }
                    if (m16327a == 1) {
                        C10216n m16329c = c10216n2.m16329c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, m16329c) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (m16327a == 2) {
                        break;
                    }
                } else {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                        if (atomicReferenceFieldUpdater.get(this) != null) {
                            break;
                        }
                    }
                    break loop0;
                }
            } else {
                break;
            }
        }
        return false;
    }

    /* renamed from: d0 */
    public final boolean m13277d0() {
        C7667Y c7667y;
        C1144m c1144m = this.f31497q;
        if (!(c1144m != null ? c1144m.isEmpty() : true) || ((c7667y = (C7667Y) f31491t.get(this)) != null && C10228z.f43620b.get(c7667y) != 0)) {
            return false;
        }
        Object obj = f31490s.get(this);
        if (obj != null) {
            if (obj instanceof C10216n) {
                long j8 = C10216n.f43601f.get((C10216n) obj);
                return ((int) (1073741823 & j8)) == ((int) ((j8 & 1152921503533105152L) >> 30));
            }
            if (obj != AbstractC7635F.f31450c) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e0 */
    public final void m13278e0(long j8, AbstractRunnableC7666X abstractRunnableC7666X) {
        int m13273c;
        Thread mo13247W;
        boolean z8 = f31492u.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31491t;
        if (z8) {
            m13273c = 1;
        } else {
            C7667Y c7667y = (C7667Y) atomicReferenceFieldUpdater.get(this);
            if (c7667y == null) {
                C7667Y c7667y2 = new C7667Y();
                c7667y2.f31489c = j8;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c7667y2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                AbstractC5444k.m9025e(obj);
                c7667y = (C7667Y) obj;
            }
            m13273c = abstractRunnableC7666X.m13273c(j8, c7667y, this);
        }
        if (m13273c != 0) {
            if (m13273c == 1) {
                mo13248a0(j8, abstractRunnableC7666X);
                return;
            } else {
                if (m13273c != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        C7667Y c7667y3 = (C7667Y) atomicReferenceFieldUpdater.get(this);
        if ((c7667y3 != null ? c7667y3.m16338b() : null) != abstractRunnableC7666X || Thread.currentThread() == (mo13247W = mo13247W())) {
            return;
        }
        LockSupport.unpark(mo13247W);
    }

    /* renamed from: l */
    public InterfaceC7660S mo13251l(long j8, RunnableC7650M0 runnableC7650M0, InterfaceC2723j interfaceC2723j) {
        return AbstractC6689e.m11947P(j8, runnableC7650M0, interfaceC2723j);
    }

    @Override // p293h7.AbstractC7670a0
    public void shutdown() {
        AbstractRunnableC7666X m16340d;
        AbstractC7644J0.f31461a.set(null);
        f31492u.set(this, 1);
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31490s;
            Object obj = atomicReferenceFieldUpdater.get(this);
            C10225w c10225w = AbstractC7635F.f31450c;
            if (obj == null) {
                if (AbstractC7166j.m12530x(atomicReferenceFieldUpdater, this)) {
                    break;
                }
            } else if (obj instanceof C10216n) {
                ((C10216n) obj).m16328b();
                break;
            } else {
                if (obj == c10225w) {
                    break;
                }
                C10216n c10216n = new C10216n(8, true);
                c10216n.m16327a((Runnable) obj);
                if (AbstractC7166j.m12531y(atomicReferenceFieldUpdater, this, obj, c10216n)) {
                    break;
                }
            }
        }
        while (mo13275Y() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            C7667Y c7667y = (C7667Y) f31491t.get(this);
            if (c7667y == null) {
                return;
            }
            synchronized (c7667y) {
                m16340d = C10228z.f43620b.get(c7667y) > 0 ? c7667y.m16340d(0) : null;
            }
            if (m16340d == null) {
                return;
            } else {
                mo13248a0(nanoTime, m16340d);
            }
        }
    }
}
