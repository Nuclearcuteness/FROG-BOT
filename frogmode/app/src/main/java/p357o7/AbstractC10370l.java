package p357o7;

import java.util.concurrent.TimeUnit;
import p340m7.AbstractC10203a;
import p340m7.AbstractC10226x;

/* renamed from: o7.l */
/* loaded from: classes.dex */
public abstract class AbstractC10370l {

    /* renamed from: a */
    public static final String f44248a;

    /* renamed from: b */
    public static final long f44249b;

    /* renamed from: c */
    public static final int f44250c;

    /* renamed from: d */
    public static final int f44251d;

    /* renamed from: e */
    public static final long f44252e;

    /* renamed from: f */
    public static final C10365g f44253f;

    /* renamed from: g */
    public static final C10368j f44254g;

    /* renamed from: h */
    public static final C10368j f44255h;

    static {
        String str;
        int i8 = AbstractC10226x.f43615a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f44248a = str;
        f44249b = AbstractC10203a.m16308i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i9 = AbstractC10226x.f43615a;
        if (i9 < 2) {
            i9 = 2;
        }
        f44250c = AbstractC10203a.m16309j(i9, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f44251d = AbstractC10203a.m16309j(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f44252e = TimeUnit.SECONDS.toNanos(AbstractC10203a.m16308i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f44253f = C10365g.f44242a;
        f44254g = new C10368j(0);
        f44255h = new C10368j(1);
    }
}
