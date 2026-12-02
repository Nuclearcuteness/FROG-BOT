package p287h1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p129P.AbstractC3488b;

/* renamed from: h1.d */
/* loaded from: classes.dex */
public final class C7530d extends AbstractC3488b {

    /* renamed from: e */
    public final AtomicReferenceFieldUpdater f31005e;

    /* renamed from: f */
    public final AtomicReferenceFieldUpdater f31006f;

    /* renamed from: g */
    public final AtomicReferenceFieldUpdater f31007g;

    /* renamed from: h */
    public final AtomicReferenceFieldUpdater f31008h;

    /* renamed from: i */
    public final AtomicReferenceFieldUpdater f31009i;

    public C7530d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f31005e = atomicReferenceFieldUpdater;
        this.f31006f = atomicReferenceFieldUpdater2;
        this.f31007g = atomicReferenceFieldUpdater3;
        this.f31008h = atomicReferenceFieldUpdater4;
        this.f31009i = atomicReferenceFieldUpdater5;
    }

    @Override // p129P.AbstractC3488b
    /* renamed from: W */
    public final void mo6414W(C7532f c7532f, C7532f c7532f2) {
        this.f31006f.lazySet(c7532f, c7532f2);
    }

    @Override // p129P.AbstractC3488b
    /* renamed from: X */
    public final void mo6415X(C7532f c7532f, Thread thread) {
        this.f31005e.lazySet(c7532f, thread);
    }

    @Override // p129P.AbstractC3488b
    /* renamed from: o */
    public final boolean mo6416o(AbstractC7533g abstractC7533g, C7529c c7529c, C7529c c7529c2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f31008h;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC7533g, c7529c, c7529c2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC7533g) == c7529c);
        return false;
    }

    @Override // p129P.AbstractC3488b
    /* renamed from: p */
    public final boolean mo6417p(AbstractC7533g abstractC7533g, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f31009i;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC7533g, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC7533g) == obj);
        return false;
    }

    @Override // p129P.AbstractC3488b
    /* renamed from: q */
    public final boolean mo6418q(AbstractC7533g abstractC7533g, C7532f c7532f, C7532f c7532f2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f31007g;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC7533g, c7532f, c7532f2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC7533g) == c7532f);
        return false;
    }
}
