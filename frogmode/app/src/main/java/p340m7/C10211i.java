package p340m7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p093K6.InterfaceC2723j;
import p174U3.RunnableC4750l;
import p293h7.AbstractC7639H;
import p293h7.AbstractC7719z;
import p293h7.C7691l;
import p293h7.InterfaceC7645K;
import p293h7.InterfaceC7660S;
import p293h7.RunnableC7650M0;

/* renamed from: m7.i */
/* loaded from: classes.dex */
public final class C10211i extends AbstractC7719z implements InterfaceC7645K {

    /* renamed from: t */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f43588t = AtomicIntegerFieldUpdater.newUpdater(C10211i.class, "runningWorkers$volatile");

    /* renamed from: o */
    public final AbstractC7719z f43589o;

    /* renamed from: p */
    public final int f43590p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7645K f43591q;

    /* renamed from: r */
    public final C10214l f43592r;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* renamed from: s */
    public final Object f43593s;

    /* JADX WARN: Multi-variable type inference failed */
    public C10211i(AbstractC7719z abstractC7719z, int i8) {
        this.f43589o = abstractC7719z;
        this.f43590p = i8;
        InterfaceC7645K interfaceC7645K = abstractC7719z instanceof InterfaceC7645K ? (InterfaceC7645K) abstractC7719z : null;
        this.f43591q = interfaceC7645K == null ? AbstractC7639H.f31460a : interfaceC7645K;
        this.f43592r = new C10214l();
        this.f43593s = new Object();
    }

    @Override // p293h7.InterfaceC7645K
    /* renamed from: J */
    public final void mo13256J(long j8, C7691l c7691l) {
        this.f43591q.mo13256J(j8, c7691l);
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: Q */
    public final void mo3539Q(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        Runnable m16317U;
        this.f43592r.m16324a(runnable);
        if (f43588t.get(this) >= this.f43590p || !m16318V() || (m16317U = m16317U()) == null) {
            return;
        }
        this.f43589o.mo3539Q(this, new RunnableC4750l(this, 3, m16317U));
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: R */
    public final void mo13352R(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        Runnable m16317U;
        this.f43592r.m16324a(runnable);
        if (f43588t.get(this) >= this.f43590p || !m16318V() || (m16317U = m16317U()) == null) {
            return;
        }
        this.f43589o.mo13352R(this, new RunnableC4750l(this, 3, m16317U));
    }

    /* renamed from: U */
    public final Runnable m16317U() {
        while (true) {
            Runnable runnable = (Runnable) this.f43592r.m16326c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f43593s) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43588t;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f43592r.m16325b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* renamed from: V */
    public final boolean m16318V() {
        synchronized (this.f43593s) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43588t;
            if (atomicIntegerFieldUpdater.get(this) >= this.f43590p) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // p293h7.InterfaceC7645K
    /* renamed from: l */
    public final InterfaceC7660S mo13251l(long j8, RunnableC7650M0 runnableC7650M0, InterfaceC2723j interfaceC2723j) {
        return this.f43591q.mo13251l(j8, runnableC7650M0, interfaceC2723j);
    }
}
