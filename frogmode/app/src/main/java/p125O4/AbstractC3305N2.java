package p125O4;

import android.os.SystemClock;
import java.util.List;
import p050F6.AbstractC1148q;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p293h7.C7640H0;
import p322k7.AbstractC9502Z;
import p322k7.C9496T;
import p322k7.C9497U;
import p322k7.C9501Y;
import p322k7.C9528m0;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p357o7.C10363e;

/* renamed from: O4.N2 */
/* loaded from: classes3.dex */
public abstract class AbstractC3305N2 {

    /* renamed from: a */
    public static final List f11882a = AbstractC1148q.m2345h0(15, 30, 45, 60);

    /* renamed from: b */
    public static final C10207e f11883b;

    /* renamed from: c */
    public static C7636F0 f11884c;

    /* renamed from: d */
    public static final C9528m0 f11885d;

    /* renamed from: e */
    public static final C9497U f11886e;

    /* renamed from: f */
    public static final C9528m0 f11887f;

    /* renamed from: g */
    public static final C9497U f11888g;

    /* renamed from: h */
    public static final C9501Y f11889h;

    /* renamed from: i */
    public static final C9496T f11890i;

    static {
        C7640H0 m13223d = AbstractC7635F.m13223d();
        C10363e c10363e = AbstractC7655P.f31475a;
        f11883b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(m13223d, AbstractC10217o.f43607a.f36049r));
        C9528m0 m15748b = AbstractC9502Z.m15748b(C3293K2.f11843a);
        f11885d = m15748b;
        f11886e = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(Float.valueOf(1.0f));
        f11887f = m15748b2;
        f11888g = new C9497U(m15748b2);
        C9501Y m15747a = AbstractC9502Z.m15747a(1, 5, null);
        f11889h = m15747a;
        f11890i = new C9496T(m15747a);
    }

    /* renamed from: a */
    public static void m5860a() {
        C9528m0 c9528m0 = f11885d;
        Object value = c9528m0.getValue();
        C3293K2 c3293k2 = C3293K2.f11843a;
        if (AbstractC5444k.m9023c(value, c3293k2)) {
            return;
        }
        C3057n0.f11008a.m5415e("SleepTimer cancelled");
        m5864e();
        c9528m0.getClass();
        c9528m0.m15773k(null, c3293k2);
    }

    /* renamed from: b */
    public static boolean m5861b() {
        C9528m0 c9528m0 = f11885d;
        if (!AbstractC5444k.m9023c(c9528m0.getValue(), C3289J2.f11838a)) {
            return false;
        }
        C3057n0.f11008a.m5415e("SleepTimer end-of-episode reached; holding the next episode back");
        C3293K2 c3293k2 = C3293K2.f11843a;
        c9528m0.getClass();
        c9528m0.m15773k(null, c3293k2);
        return true;
    }

    /* renamed from: c */
    public static C9497U m5862c() {
        return f11886e;
    }

    /* renamed from: d */
    public static Long m5863d(InterfaceC3297L2 interfaceC3297L2) {
        AbstractC5444k.m9028h(interfaceC3297L2, "state");
        C3285I2 c3285i2 = interfaceC3297L2 instanceof C3285I2 ? (C3285I2) interfaceC3297L2 : null;
        if (c3285i2 == null) {
            return null;
        }
        long elapsedRealtime = c3285i2.f11831b - SystemClock.elapsedRealtime();
        if (elapsedRealtime < 0) {
            elapsedRealtime = 0;
        }
        return Long.valueOf(elapsedRealtime);
    }

    /* renamed from: e */
    public static void m5864e() {
        C7636F0 c7636f0 = f11884c;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        f11884c = null;
        Float valueOf = Float.valueOf(1.0f);
        C9528m0 c9528m0 = f11887f;
        c9528m0.getClass();
        c9528m0.m15773k(null, valueOf);
    }
}
