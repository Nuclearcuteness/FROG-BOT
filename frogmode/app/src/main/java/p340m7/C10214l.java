package p340m7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: m7.l */
/* loaded from: classes.dex */
public class C10214l {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43598a = AtomicReferenceFieldUpdater.newUpdater(C10214l.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new C10216n(8, false);

    /* renamed from: a */
    public final boolean m16324a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43598a;
            C10216n c10216n = (C10216n) atomicReferenceFieldUpdater.get(this);
            int m16327a = c10216n.m16327a(runnable);
            if (m16327a == 0) {
                return true;
            }
            if (m16327a == 1) {
                C10216n m16329c = c10216n.m16329c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c10216n, m16329c) && atomicReferenceFieldUpdater.get(this) == c10216n) {
                }
            } else if (m16327a == 2) {
                return false;
            }
        }
    }

    /* renamed from: b */
    public final int m16325b() {
        C10216n c10216n = (C10216n) f43598a.get(this);
        c10216n.getClass();
        long j8 = C10216n.f43601f.get(c10216n);
        return 1073741823 & (((int) ((j8 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j8)));
    }

    /* renamed from: c */
    public final Object m16326c() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43598a;
            C10216n c10216n = (C10216n) atomicReferenceFieldUpdater.get(this);
            Object m16330d = c10216n.m16330d();
            if (m16330d != C10216n.f43602g) {
                return m16330d;
            }
            C10216n m16329c = c10216n.m16329c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c10216n, m16329c) && atomicReferenceFieldUpdater.get(this) == c10216n) {
            }
        }
    }
}
