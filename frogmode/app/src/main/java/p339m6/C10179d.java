package p339m6;

import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: m6.d */
/* loaded from: classes3.dex */
public final class C10179d extends AbstractC6773z {

    /* renamed from: b */
    public final AtomicReferenceFieldUpdater f43527b;

    /* renamed from: c */
    public final AtomicReferenceFieldUpdater f43528c;

    /* renamed from: d */
    public final AtomicReferenceFieldUpdater f43529d;

    /* renamed from: e */
    public final AtomicReferenceFieldUpdater f43530e;

    /* renamed from: f */
    public final AtomicReferenceFieldUpdater f43531f;

    public C10179d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f43527b = atomicReferenceFieldUpdater;
        this.f43528c = atomicReferenceFieldUpdater2;
        this.f43529d = atomicReferenceFieldUpdater3;
        this.f43530e = atomicReferenceFieldUpdater4;
        this.f43531f = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: k */
    public final boolean mo12099k(AbstractC10190o abstractC10190o, C10178c c10178c, C10178c c10178c2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f43530e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC10190o, c10178c, c10178c2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC10190o) == c10178c);
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: l */
    public final boolean mo12100l(AbstractC10190o abstractC10190o, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f43531f;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC10190o, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC10190o) == obj);
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: m */
    public final boolean mo12101m(AbstractC10190o abstractC10190o, C10189n c10189n, C10189n c10189n2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f43529d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC10190o, c10189n, c10189n2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC10190o) == c10189n);
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: o */
    public final C10178c mo12102o(AbstractC10190o abstractC10190o) {
        return (C10178c) this.f43530e.getAndSet(abstractC10190o, C10178c.f43523d);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: p */
    public final C10189n mo12103p(AbstractC10190o abstractC10190o) {
        return (C10189n) this.f43529d.getAndSet(abstractC10190o, C10189n.f43540c);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: s */
    public final void mo12104s(C10189n c10189n, C10189n c10189n2) {
        this.f43528c.lazySet(c10189n, c10189n2);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: t */
    public final void mo12105t(C10189n c10189n, Thread thread) {
        this.f43527b.lazySet(c10189n, thread);
    }
}
