package p304j$.sun.misc;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import p304j$.util.concurrent.C8547k;
import p304j$.util.concurrent.C8552p;
import sun.misc.Unsafe;

/* renamed from: j$.sun.misc.a */
/* loaded from: classes2.dex */
public final class C8386a {

    /* renamed from: b */
    public static final C8386a f36051b;

    /* renamed from: a */
    public final Unsafe f36052a;

    static {
        Field m14066g = m14066g();
        m14066g.setAccessible(true);
        try {
            f36051b = new C8386a((Unsafe) m14066g.get(null));
        } catch (IllegalAccessException e3) {
            throw new AssertionError("Couldn't get the Unsafe", e3);
        }
    }

    public C8386a(Unsafe unsafe) {
        this.f36052a = unsafe;
    }

    /* renamed from: g */
    public static Field m14066g() {
        try {
            return Unsafe.class.getDeclaredField("theUnsafe");
        } catch (NoSuchFieldException e3) {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && Unsafe.class.isAssignableFrom(field.getType())) {
                    return field;
                }
            }
            throw new AssertionError("Couldn't find the Unsafe", e3);
        }
    }

    /* renamed from: e */
    public final int m14071e(C8552p c8552p, long j8) {
        while (true) {
            int intVolatile = this.f36052a.getIntVolatile(c8552p, j8);
            C8552p c8552p2 = c8552p;
            long j9 = j8;
            if (this.f36052a.compareAndSwapInt(c8552p2, j9, intVolatile, intVolatile - 4)) {
                return intVolatile;
            }
            c8552p = c8552p2;
            j8 = j9;
        }
    }

    /* renamed from: i */
    public final long m14074i(Field field) {
        return this.f36052a.objectFieldOffset(field);
    }

    /* renamed from: h */
    public final long m14073h(Class cls, String str) {
        try {
            return m14074i(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e3) {
            throw new AssertionError("Cannot find field:", e3);
        }
    }

    /* renamed from: a */
    public final int m14067a() {
        return this.f36052a.arrayBaseOffset(C8547k[].class);
    }

    /* renamed from: b */
    public final int m14068b() {
        return this.f36052a.arrayIndexScale(C8547k[].class);
    }

    /* renamed from: f */
    public final Object m14072f(Object obj, long j8) {
        return this.f36052a.getObjectVolatile(obj, j8);
    }

    /* renamed from: j */
    public final void m14075j(Object obj, long j8, C8547k c8547k) {
        this.f36052a.putObjectVolatile(obj, j8, c8547k);
    }

    /* renamed from: c */
    public final boolean m14069c(Object obj, long j8, int i8, int i9) {
        return this.f36052a.compareAndSwapInt(obj, j8, i8, i9);
    }

    /* renamed from: d */
    public final boolean m14070d(Object obj, long j8, long j9, long j10) {
        return this.f36052a.compareAndSwapLong(obj, j8, j9, j10);
    }
}
