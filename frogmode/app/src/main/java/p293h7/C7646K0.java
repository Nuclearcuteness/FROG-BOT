package p293h7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: h7.K0 */
/* loaded from: classes.dex */
public final class C7646K0 implements InterfaceC7686i0 {

    /* renamed from: o */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31462o = AtomicIntegerFieldUpdater.newUpdater(C7646K0.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* renamed from: m */
    public final Thread f31463m = Thread.currentThread();

    /* renamed from: n */
    public InterfaceC7660S f31464n;

    public C7646K0(InterfaceC7692l0 interfaceC7692l0) {
    }

    /* renamed from: b */
    public static void m13257b(int i8) {
        throw new IllegalStateException(("Illegal state " + i8).toString());
    }

    /* renamed from: a */
    public final void m13258a() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f31462o;
            int i8 = atomicIntegerFieldUpdater.get(this);
            if (i8 != 0) {
                if (i8 != 2) {
                    if (i8 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m13257b(i8);
                        throw null;
                    }
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i8, 1)) {
                InterfaceC7660S interfaceC7660S = this.f31464n;
                if (interfaceC7660S != null) {
                    interfaceC7660S.mo13207a();
                    return;
                }
                return;
            }
        }
    }

    @Override // p293h7.InterfaceC7686i0
    /* renamed from: c */
    public final void mo13259c(Throwable th) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i8;
        do {
            atomicIntegerFieldUpdater = f31462o;
            i8 = atomicIntegerFieldUpdater.get(this);
            if (i8 != 0) {
                if (i8 == 1 || i8 == 2 || i8 == 3) {
                    return;
                }
                m13257b(i8);
                throw null;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i8, 2));
        this.f31463m.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }
}
