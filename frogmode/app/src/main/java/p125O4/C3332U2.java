package p125O4;

import p129P.AbstractC3487a;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: O4.U2 */
/* loaded from: classes3.dex */
public final class C3332U2 {

    /* renamed from: a */
    public static final C9528m0 f11977a;

    /* renamed from: b */
    public static final C9497U f11978b;

    /* renamed from: c */
    public static volatile long f11979c;

    /* renamed from: d */
    public static volatile boolean f11980d;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(0L);
        f11977a = m15748b;
        f11978b = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static C9497U m5899a() {
        return f11978b;
    }

    /* renamed from: b */
    public static void m5900b(long j8, boolean z8) {
        long m6303G = AbstractC3487a.m6303G(j8, -30000L, 30000L);
        f11979c = 1000 * m6303G;
        f11980d = z8 && m6303G != 0;
        C9528m0 c9528m0 = f11977a;
        Long valueOf = Long.valueOf(m6303G);
        c9528m0.getClass();
        c9528m0.m15773k(null, valueOf);
    }
}
