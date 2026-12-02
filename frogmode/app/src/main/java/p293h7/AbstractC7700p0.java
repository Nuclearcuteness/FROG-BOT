package p293h7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p340m7.C10213k;
import p340m7.C10220r;

/* renamed from: h7.p0 */
/* loaded from: classes.dex */
public abstract class AbstractC7700p0 extends C10213k implements InterfaceC7686i0, InterfaceC7660S, InterfaceC7680f0 {

    /* renamed from: p */
    public C7716x0 f31531p;

    @Override // p293h7.InterfaceC7660S
    /* renamed from: a */
    public final void mo13207a() {
        Object m13339V;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C7716x0 m13317k = m13317k();
        do {
            m13339V = m13317k.m13339V();
            if (m13339V instanceof AbstractC7700p0) {
                if (m13339V != this) {
                    return;
                }
            } else {
                if (!(m13339V instanceof InterfaceC7680f0) || ((InterfaceC7680f0) m13339V).mo13198e() == null) {
                    return;
                }
                while (true) {
                    Object m16322h = m16322h();
                    if (m16322h instanceof C10220r) {
                        C10213k c10213k = ((C10220r) m16322h).f43608a;
                        return;
                    }
                    if (m16322h == this) {
                        return;
                    }
                    AbstractC5444k.m9026f(m16322h, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    C10213k c10213k2 = (C10213k) m16322h;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C10213k.f43597o;
                    C10220r c10220r = (C10220r) atomicReferenceFieldUpdater2.get(c10213k2);
                    if (c10220r == null) {
                        c10220r = new C10220r(c10213k2);
                        atomicReferenceFieldUpdater2.set(c10213k2, c10220r);
                    }
                    do {
                        atomicReferenceFieldUpdater = C10213k.f43595m;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, m16322h, c10220r)) {
                            c10213k2.m16320f();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == m16322h);
                }
            }
        } while (!AbstractC7166j.m12500A(C7716x0.f31560m, m13317k, (AbstractC7700p0) m13339V));
    }

    @Override // p293h7.InterfaceC7680f0
    /* renamed from: b */
    public final boolean mo13197b() {
        return true;
    }

    @Override // p293h7.InterfaceC7680f0
    /* renamed from: e */
    public final C7626A0 mo13198e() {
        return null;
    }

    public InterfaceC7692l0 getParent() {
        return m13317k();
    }

    /* renamed from: k */
    public final C7716x0 m13317k() {
        C7716x0 c7716x0 = this.f31531p;
        if (c7716x0 != null) {
            return c7716x0;
        }
        AbstractC5444k.m9032l("job");
        throw null;
    }

    @Override // p340m7.C10213k
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC7635F.m13237r(this) + "[job@" + AbstractC7635F.m13237r(m13317k()) + ']';
    }
}
