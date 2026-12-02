package p339m6;

import sun.misc.Unsafe;

/* renamed from: m6.i */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC10184i {
    /* renamed from: a */
    public static /* synthetic */ boolean m16276a(Unsafe unsafe, AbstractC10190o abstractC10190o, long j8, C10189n c10189n, C10189n c10189n2) {
        while (!unsafe.compareAndSwapObject(abstractC10190o, j8, c10189n, c10189n2)) {
            if (unsafe.getObject(abstractC10190o, j8) != c10189n) {
                return false;
            }
        }
        return true;
    }
}
