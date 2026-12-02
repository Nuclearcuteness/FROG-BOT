package p340m7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p093K6.InterfaceC2723j;
import p293h7.InterfaceC7632D0;

/* renamed from: m7.u */
/* loaded from: classes.dex */
public abstract class AbstractC10223u extends AbstractC10206d implements InterfaceC7632D0 {

    /* renamed from: p */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f43610p = AtomicIntegerFieldUpdater.newUpdater(AbstractC10223u.class, "cleanedAndPointers$volatile");
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    /* renamed from: o */
    public final long f43611o;

    public AbstractC10223u(long j8, AbstractC10223u abstractC10223u, int i8) {
        super(abstractC10223u);
        this.f43611o = j8;
        this.cleanedAndPointers$volatile = i8 << 16;
    }

    @Override // p340m7.AbstractC10206d
    /* renamed from: d */
    public final boolean mo16315d() {
        return f43610p.get(this) == mo14952g() && m16314b() != null;
    }

    /* renamed from: f */
    public final boolean m16334f() {
        return f43610p.addAndGet(this, -65536) == mo14952g() && m16314b() != null;
    }

    /* renamed from: g */
    public abstract int mo14952g();

    /* renamed from: h */
    public abstract void mo14953h(int i8, InterfaceC2723j interfaceC2723j);

    /* renamed from: i */
    public final void m16335i() {
        if (f43610p.incrementAndGet(this) == mo14952g()) {
            m16316e();
        }
    }

    /* renamed from: j */
    public final boolean m16336j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i8;
        do {
            atomicIntegerFieldUpdater = f43610p;
            i8 = atomicIntegerFieldUpdater.get(this);
            if (i8 == mo14952g() && m16314b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i8, 65536 + i8));
        return true;
    }
}
