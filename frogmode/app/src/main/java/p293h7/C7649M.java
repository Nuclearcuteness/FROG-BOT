package p293h7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p174U3.AbstractC4759u;
import p340m7.AbstractC10203a;
import p340m7.C10222t;

/* renamed from: h7.M */
/* loaded from: classes.dex */
public final class C7649M extends C10222t {

    /* renamed from: q */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31468q = AtomicIntegerFieldUpdater.newUpdater(C7649M.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // p340m7.C10222t, p293h7.C7716x0
    /* renamed from: w */
    public final void mo13260w(Object obj) {
        mo13261y(obj);
    }

    @Override // p340m7.C10222t, p293h7.C7716x0
    /* renamed from: y */
    public final void mo13261y(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f31468q;
            int i8 = atomicIntegerFieldUpdater.get(this);
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                AbstractC10203a.m16306g(AbstractC4759u.m7870L(this.f43609p), AbstractC7635F.m13245z(obj));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
