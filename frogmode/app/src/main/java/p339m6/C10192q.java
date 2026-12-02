package p339m6;

import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: m6.q */
/* loaded from: classes3.dex */
public final class C10192q extends AbstractC6569A {

    /* renamed from: a */
    public final AtomicIntegerFieldUpdater f43552a;

    public C10192q(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f43552a = atomicIntegerFieldUpdater;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6569A
    /* renamed from: K */
    public final int mo11676K(C10197v c10197v) {
        return this.f43552a.decrementAndGet(c10197v);
    }
}
