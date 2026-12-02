package p313j7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p004A3.C0109A;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p248c5.AbstractC6537b;
import p293h7.AbstractC7669a;
import p293h7.C7694m0;
import p331l7.C10088t;
import p340m7.C10225w;

/* renamed from: j7.q */
/* loaded from: classes.dex */
public final class C8959q extends AbstractC7669a implements InterfaceC8960r, InterfaceC8951i {

    /* renamed from: p */
    public final C8947e f37523p;

    public C8959q(InterfaceC2723j interfaceC2723j, C8947e c8947e) {
        super(interfaceC2723j, true);
        this.f37523p = c8947e;
    }

    @Override // p293h7.C7716x0
    /* renamed from: G */
    public final void mo13331G(CancellationException cancellationException) {
        this.f37523p.m14932h(cancellationException, true);
        m13330D(cancellationException);
    }

    @Override // p313j7.InterfaceC8963u
    /* renamed from: a */
    public final Object mo14928a(InterfaceC2717d interfaceC2717d, Object obj) {
        return this.f37523p.mo14928a(interfaceC2717d, obj);
    }

    @Override // p293h7.C7716x0, p293h7.InterfaceC7692l0
    /* renamed from: c */
    public final void mo13203c(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C7694m0(mo13279J(), null, this);
        }
        mo13331G(cancellationException);
    }

    @Override // p313j7.InterfaceC8962t
    /* renamed from: d */
    public final Object mo14930d(InterfaceC2717d interfaceC2717d) {
        return this.f37523p.mo14930d(interfaceC2717d);
    }

    @Override // p313j7.InterfaceC8962t
    public final C8944b iterator() {
        C8947e c8947e = this.f37523p;
        c8947e.getClass();
        return new C8944b(c8947e);
    }

    @Override // p313j7.InterfaceC8963u
    /* renamed from: j */
    public final boolean mo14934j(Throwable th) {
        return this.f37523p.m14932h(th, false);
    }

    @Override // p313j7.InterfaceC8962t
    /* renamed from: n */
    public final Object mo14938n(C10088t c10088t) {
        C8947e c8947e = this.f37523p;
        c8947e.getClass();
        Object m14914C = C8947e.m14914C(c8947e, c10088t);
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m14914C;
    }

    @Override // p293h7.AbstractC7669a
    /* renamed from: n0 */
    public final void mo13282n0(Throwable th, boolean z8) {
        if (this.f37523p.m14932h(th, false) || z8) {
            return;
        }
        AbstractC6537b.m11487F(this.f31493o, th);
    }

    @Override // p293h7.AbstractC7669a
    /* renamed from: o0 */
    public final void mo13283o0(Object obj) {
        this.f37523p.mo14934j(null);
    }

    @Override // p313j7.InterfaceC8962t
    /* renamed from: p */
    public final Object mo14940p() {
        return this.f37523p.mo14940p();
    }

    /* renamed from: q0 */
    public final void m14960q0(C0109A c0109a) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C8947e c8947e = this.f37523p;
        c8947e.getClass();
        do {
            atomicReferenceFieldUpdater = C8947e.f37489v;
            if (atomicReferenceFieldUpdater.compareAndSet(c8947e, null, c0109a)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(c8947e) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(c8947e);
            C10225w c10225w = AbstractC8949g.f37508q;
            if (obj != c10225w) {
                if (obj == AbstractC8949g.f37509r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            C10225w c10225w2 = AbstractC8949g.f37509r;
            while (!atomicReferenceFieldUpdater.compareAndSet(c8947e, c10225w, c10225w2)) {
                if (atomicReferenceFieldUpdater.get(c8947e) != c10225w) {
                    break;
                }
            }
            c0109a.mo350c(c8947e.m14939o());
            return;
        }
    }

    @Override // p313j7.InterfaceC8963u
    /* renamed from: s */
    public final Object mo14943s(Object obj) {
        return this.f37523p.mo14943s(obj);
    }
}
