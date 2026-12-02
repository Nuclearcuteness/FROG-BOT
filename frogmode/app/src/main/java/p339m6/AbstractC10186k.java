package p339m6;

import sun.misc.Unsafe;

/* renamed from: m6.k */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC10186k {
    /* renamed from: a */
    public static /* synthetic */ boolean m16278a(Unsafe unsafe, AbstractC10190o abstractC10190o, long j8, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC10190o, j8, obj, obj2)) {
            if (unsafe.getObject(abstractC10190o, j8) != obj) {
                return false;
            }
        }
        return true;
    }
}
