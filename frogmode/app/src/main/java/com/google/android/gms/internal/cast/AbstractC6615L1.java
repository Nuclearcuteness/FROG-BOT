package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.cast.L1 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC6615L1 {
    /* renamed from: a */
    public static /* synthetic */ boolean m11836a(Unsafe unsafe, AbstractC6611K1 abstractC6611K1, long j8, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC6611K1, j8, obj, obj2)) {
            if (unsafe.getObject(abstractC6611K1, j8) != obj) {
                return false;
            }
        }
        return true;
    }
}
