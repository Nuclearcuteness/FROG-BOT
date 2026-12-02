package p357o7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p271f3.AbstractC7166j;

/* renamed from: o7.n */
/* loaded from: classes.dex */
public final class C10372n {

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f44257b = AtomicReferenceFieldUpdater.newUpdater(C10372n.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f44258c = AtomicIntegerFieldUpdater.newUpdater(C10372n.class, "producerIndex$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f44259d = AtomicIntegerFieldUpdater.newUpdater(C10372n.class, "consumerIndex$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f44260e = AtomicIntegerFieldUpdater.newUpdater(C10372n.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a */
    public final AtomicReferenceArray f44261a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* renamed from: a */
    public final AbstractRunnableC10367i m16601a(AbstractRunnableC10367i abstractRunnableC10367i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f44258c;
        if (atomicIntegerFieldUpdater.get(this) - f44259d.get(this) == 127) {
            return abstractRunnableC10367i;
        }
        if (abstractRunnableC10367i.f44245n.f44246a == 1) {
            f44260e.incrementAndGet(this);
        }
        int i8 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f44261a;
            if (atomicReferenceArray.get(i8) == null) {
                atomicReferenceArray.lazySet(i8, abstractRunnableC10367i);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* renamed from: b */
    public final AbstractRunnableC10367i m16602b() {
        AbstractRunnableC10367i abstractRunnableC10367i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f44259d;
            int i8 = atomicIntegerFieldUpdater.get(this);
            if (i8 - f44258c.get(this) == 0) {
                return null;
            }
            int i9 = i8 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i8, i8 + 1) && (abstractRunnableC10367i = (AbstractRunnableC10367i) this.f44261a.getAndSet(i9, null)) != null) {
                if (abstractRunnableC10367i.f44245n.f44246a == 1) {
                    f44260e.decrementAndGet(this);
                }
                return abstractRunnableC10367i;
            }
        }
    }

    /* renamed from: c */
    public final AbstractRunnableC10367i m16603c(int i8, boolean z8) {
        int i9 = i8 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f44261a;
        AbstractRunnableC10367i abstractRunnableC10367i = (AbstractRunnableC10367i) atomicReferenceArray.get(i9);
        if (abstractRunnableC10367i == null) {
            return null;
        }
        if ((abstractRunnableC10367i.f44245n.f44246a == 1) != z8 || !AbstractC7166j.m12529w(atomicReferenceArray, i9, abstractRunnableC10367i)) {
            return null;
        }
        if (z8) {
            f44260e.decrementAndGet(this);
        }
        return abstractRunnableC10367i;
    }
}
