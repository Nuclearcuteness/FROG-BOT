package p293h7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: h7.k0 */
/* loaded from: classes.dex */
public final class C7690k0 extends AbstractC7696n0 {

    /* renamed from: r */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31519r = AtomicIntegerFieldUpdater.newUpdater(C7690k0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: q */
    public final InterfaceC7686i0 f31520q;

    public C7690k0(InterfaceC7686i0 interfaceC7686i0) {
        this.f31520q = interfaceC7686i0;
    }

    @Override // p293h7.InterfaceC7686i0
    /* renamed from: c */
    public final void mo13259c(Throwable th) {
        if (f31519r.compareAndSet(this, 0, 1)) {
            this.f31520q.mo13259c(th);
        }
    }
}
