package com.google.android.gms.internal.cast;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p247c4.AbstractC6513v;
import p248c5.AbstractC6537b;

/* renamed from: com.google.android.gms.internal.cast.F1 */
/* loaded from: classes3.dex */
public final class C6591F1 extends AbstractC6513v {

    /* renamed from: a */
    public final AtomicReferenceFieldUpdater f26796a;

    /* renamed from: b */
    public final AtomicReferenceFieldUpdater f26797b;

    /* renamed from: c */
    public final AtomicReferenceFieldUpdater f26798c;

    /* renamed from: d */
    public final AtomicReferenceFieldUpdater f26799d;

    /* renamed from: e */
    public final AtomicReferenceFieldUpdater f26800e;

    public C6591F1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f26796a = atomicReferenceFieldUpdater;
        this.f26797b = atomicReferenceFieldUpdater2;
        this.f26798c = atomicReferenceFieldUpdater3;
        this.f26799d = atomicReferenceFieldUpdater4;
        this.f26800e = atomicReferenceFieldUpdater5;
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: K */
    public final C6587E1 mo11432K(AbstractC6611K1 abstractC6611K1) {
        return (C6587E1) this.f26799d.getAndSet(abstractC6611K1, C6587E1.f26762d);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: L */
    public final C6607J1 mo11433L(AbstractC6611K1 abstractC6611K1) {
        return (C6607J1) this.f26798c.getAndSet(abstractC6611K1, C6607J1.f26834c);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: M */
    public final void mo11434M(C6607J1 c6607j1, C6607J1 c6607j12) {
        this.f26797b.lazySet(c6607j1, c6607j12);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: N */
    public final void mo11435N(C6607J1 c6607j1, Thread thread) {
        this.f26796a.lazySet(c6607j1, thread);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: O */
    public final boolean mo11436O(AbstractC6611K1 abstractC6611K1, C6587E1 c6587e1, C6587E1 c6587e12) {
        return AbstractC6537b.m11495N(this.f26799d, abstractC6611K1, c6587e1, c6587e12);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: P */
    public final boolean mo11437P(AbstractC6611K1 abstractC6611K1, Object obj, Object obj2) {
        return AbstractC6537b.m11495N(this.f26800e, abstractC6611K1, obj, obj2);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: Q */
    public final boolean mo11438Q(AbstractC6611K1 abstractC6611K1, C6607J1 c6607j1, C6607J1 c6607j12) {
        return AbstractC6537b.m11495N(this.f26798c, abstractC6611K1, c6607j1, c6607j12);
    }
}
