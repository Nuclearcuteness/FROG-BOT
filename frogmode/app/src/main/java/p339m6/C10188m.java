package p339m6;

import com.google.android.gms.internal.cast.AbstractC6773z;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* renamed from: m6.m */
/* loaded from: classes3.dex */
public final class C10188m extends AbstractC6773z {

    /* renamed from: b */
    public static final Unsafe f43534b;

    /* renamed from: c */
    public static final long f43535c;

    /* renamed from: d */
    public static final long f43536d;

    /* renamed from: e */
    public static final long f43537e;

    /* renamed from: f */
    public static final long f43538f;

    /* renamed from: g */
    public static final long f43539g;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e3) {
                throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C10187l());
        }
        try {
            f43536d = unsafe.objectFieldOffset(AbstractC10190o.class.getDeclaredField("o"));
            f43535c = unsafe.objectFieldOffset(AbstractC10190o.class.getDeclaredField("n"));
            f43537e = unsafe.objectFieldOffset(AbstractC10190o.class.getDeclaredField("m"));
            f43538f = unsafe.objectFieldOffset(C10189n.class.getDeclaredField("a"));
            f43539g = unsafe.objectFieldOffset(C10189n.class.getDeclaredField("b"));
            f43534b = unsafe;
        } catch (NoSuchFieldException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: k */
    public final boolean mo12099k(AbstractC10190o abstractC10190o, C10178c c10178c, C10178c c10178c2) {
        return AbstractC10185j.m16277a(f43534b, abstractC10190o, f43535c, c10178c, c10178c2);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: l */
    public final boolean mo12100l(AbstractC10190o abstractC10190o, Object obj, Object obj2) {
        return AbstractC10186k.m16278a(f43534b, abstractC10190o, f43537e, obj, obj2);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: m */
    public final boolean mo12101m(AbstractC10190o abstractC10190o, C10189n c10189n, C10189n c10189n2) {
        return AbstractC10184i.m16276a(f43534b, abstractC10190o, f43536d, c10189n, c10189n2);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: o */
    public final C10178c mo12102o(AbstractC10190o abstractC10190o) {
        C10178c c10178c;
        C10178c c10178c2 = C10178c.f43523d;
        do {
            c10178c = abstractC10190o.f43548n;
            if (c10178c2 == c10178c) {
                break;
            }
        } while (!mo12099k(abstractC10190o, c10178c, c10178c2));
        return c10178c;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: p */
    public final C10189n mo12103p(AbstractC10190o abstractC10190o) {
        C10189n c10189n;
        C10189n c10189n2 = C10189n.f43540c;
        do {
            c10189n = abstractC10190o.f43549o;
            if (c10189n2 == c10189n) {
                break;
            }
        } while (!mo12101m(abstractC10190o, c10189n, c10189n2));
        return c10189n;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: s */
    public final void mo12104s(C10189n c10189n, C10189n c10189n2) {
        f43534b.putObject(c10189n, f43539g, c10189n2);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6773z
    /* renamed from: t */
    public final void mo12105t(C10189n c10189n, Thread thread) {
        f43534b.putObject(c10189n, f43538f, thread);
    }
}
