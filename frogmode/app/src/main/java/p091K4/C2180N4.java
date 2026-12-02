package p091K4;

import p041E6.C0911j;
import p293h7.C7703r;
import p293h7.InterfaceC7701q;
import p304j$.util.concurrent.ConcurrentHashMap;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: K4.N4 */
/* loaded from: classes.dex */
public final class C2180N4 {

    /* renamed from: a */
    public static final C2180N4 f7940a = new C2180N4();

    /* renamed from: b */
    public static final C9528m0 f7941b;

    /* renamed from: c */
    public static final C9497U f7942c;

    /* renamed from: d */
    public static final ConcurrentHashMap f7943d;

    /* renamed from: e */
    public static long f7944e;

    /* renamed from: f */
    public static volatile C0911j f7945f;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(null);
        f7941b = m15748b;
        f7942c = new C9497U(m15748b);
        f7943d = new ConcurrentHashMap();
    }

    /* renamed from: a */
    public final void m4337a(long j8, C2208P4 c2208p4) {
        C0911j c0911j;
        C2166M4 c2166m4;
        synchronized (this) {
            c0911j = f7945f;
        }
        if (c0911j != null && ((C2166M4) c0911j.f3268m).f7885a == j8) {
            synchronized (this) {
                C0911j c0911j2 = f7945f;
                if (c0911j2 != null && (c2166m4 = (C2166M4) c0911j2.f3268m) != null && c2166m4.f7885a == j8) {
                    f7945f = null;
                    f7941b.m15772i(null);
                }
            }
            f7943d.remove(((C2166M4) c0911j.f3268m).f7886b, c0911j.f3269n);
            ((C7703r) ((InterfaceC7701q) c0911j.f3269n)).m13344c0(c2208p4);
        }
    }
}
