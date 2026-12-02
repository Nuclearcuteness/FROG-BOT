package p293h7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p093K6.InterfaceC2717d;
import p195W6.AbstractC5444k;
import p340m7.AbstractC10203a;
import p340m7.C10210h;
import p340m7.C10225w;

/* renamed from: h7.n */
/* loaded from: classes.dex */
public final class C7695n extends AbstractC7696n0 {

    /* renamed from: q */
    public final C7691l f31528q;

    public C7695n(C7691l c7691l) {
        this.f31528q = c7691l;
    }

    @Override // p293h7.InterfaceC7686i0
    /* renamed from: c */
    public final void mo13259c(Throwable th) {
        C7716x0 m13317k = m13317k();
        C7691l c7691l = this.f31528q;
        Throwable mo13308s = c7691l.mo13308s(m13317k);
        if (c7691l.m13297A()) {
            InterfaceC2717d interfaceC2717d = c7691l.f31524p;
            AbstractC5444k.m9026f(interfaceC2717d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            C10210h c10210h = (C10210h) interfaceC2717d;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10210h.f43583t;
                Object obj = atomicReferenceFieldUpdater.get(c10210h);
                C10225w c10225w = AbstractC10203a.f43574d;
                if (!AbstractC5444k.m9023c(obj, c10225w)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(c10210h, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(c10210h) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(c10210h, c10225w, mo13308s)) {
                    if (atomicReferenceFieldUpdater.get(c10210h) != c10225w) {
                        break;
                    }
                }
                return;
            }
        }
        c7691l.mo13292o(mo13308s);
        if (c7691l.m13297A()) {
            return;
        }
        c7691l.m13306p();
    }
}
