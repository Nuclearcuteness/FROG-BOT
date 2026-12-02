package p339m6;

import sun.misc.Unsafe;

/* renamed from: m6.j */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC10185j {
    /* renamed from: a */
    public static /* synthetic */ boolean m16277a(Unsafe unsafe, AbstractC10190o abstractC10190o, long j8, C10178c c10178c, C10178c c10178c2) {
        while (!unsafe.compareAndSwapObject(abstractC10190o, j8, c10178c, c10178c2)) {
            if (unsafe.getObject(abstractC10190o, j8) != c10178c) {
                return false;
            }
        }
        return true;
    }
}
