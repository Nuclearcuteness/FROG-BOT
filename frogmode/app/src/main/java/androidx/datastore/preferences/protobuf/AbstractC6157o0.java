package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: androidx.datastore.preferences.protobuf.o0 */
/* loaded from: classes.dex */
public abstract class AbstractC6157o0 {

    /* renamed from: a */
    public static final Unsafe f24729a;

    /* renamed from: b */
    public static final Class f24730b;

    /* renamed from: c */
    public static final AbstractC6155n0 f24731c;

    /* renamed from: d */
    public static final boolean f24732d;

    /* renamed from: e */
    public static final boolean f24733e;

    /* renamed from: f */
    public static final long f24734f;

    /* renamed from: g */
    public static final boolean f24735g;

    static {
        Unsafe m10535i = m10535i();
        f24729a = m10535i;
        f24730b = AbstractC6132c.f24672a;
        boolean m10534h = m10534h(Long.TYPE);
        boolean m10534h2 = m10534h(Integer.TYPE);
        AbstractC6155n0 abstractC6155n0 = null;
        if (m10535i != null) {
            if (!AbstractC6132c.m10408a()) {
                abstractC6155n0 = new C6153m0(m10535i);
            } else if (m10534h) {
                abstractC6155n0 = new C6151l0(m10535i);
            } else if (m10534h2) {
                abstractC6155n0 = new C6149k0(m10535i);
            }
        }
        f24731c = abstractC6155n0;
        f24732d = abstractC6155n0 == null ? false : abstractC6155n0.mo10483r();
        f24733e = abstractC6155n0 == null ? false : abstractC6155n0.mo10516q();
        f24734f = m10531e(byte[].class);
        m10531e(boolean[].class);
        m10532f(boolean[].class);
        m10531e(int[].class);
        m10532f(int[].class);
        m10531e(long[].class);
        m10532f(long[].class);
        m10531e(float[].class);
        m10532f(float[].class);
        m10531e(double[].class);
        m10532f(double[].class);
        m10531e(Object[].class);
        m10532f(Object[].class);
        Field m10533g = m10533g();
        if (m10533g != null && abstractC6155n0 != null) {
            abstractC6155n0.m10522i(m10533g);
        }
        f24735g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: a */
    public static void m10527a(Throwable th) {
        Logger.getLogger(AbstractC6157o0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* renamed from: b */
    public static boolean m10528b(long j8, Object obj) {
        return ((byte) ((f24731c.m10519f((-4) & j8, obj) >>> ((int) (((~j8) & 3) << 3))) & 255)) != 0;
    }

    /* renamed from: c */
    public static boolean m10529c(long j8, Object obj) {
        return ((byte) ((f24731c.m10519f((-4) & j8, obj) >>> ((int) ((j8 & 3) << 3))) & 255)) != 0;
    }

    /* renamed from: d */
    public static Object m10530d(Class cls) {
        try {
            return f24729a.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* renamed from: e */
    public static int m10531e(Class cls) {
        if (f24733e) {
            return f24731c.m10517a(cls);
        }
        return -1;
    }

    /* renamed from: f */
    public static void m10532f(Class cls) {
        if (f24733e) {
            f24731c.m10518b(cls);
        }
    }

    /* renamed from: g */
    public static Field m10533g() {
        Field field;
        Field field2;
        if (AbstractC6132c.m10408a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static boolean m10534h(Class cls) {
        if (!AbstractC6132c.m10408a()) {
            return false;
        }
        try {
            Class cls2 = f24730b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: i */
    public static Unsafe m10535i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C6147j0());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static void m10536j(byte[] bArr, long j8, byte b8) {
        f24731c.mo10480k(bArr, f24734f + j8, b8);
    }

    /* renamed from: k */
    public static void m10537k(Object obj, long j8, byte b8) {
        long j9 = (-4) & j8;
        int m10519f = f24731c.m10519f(j9, obj);
        int i8 = ((~((int) j8)) & 3) << 3;
        m10539m(j9, obj, ((255 & b8) << i8) | (m10519f & (~(255 << i8))));
    }

    /* renamed from: l */
    public static void m10538l(Object obj, long j8, byte b8) {
        long j9 = (-4) & j8;
        int i8 = (((int) j8) & 3) << 3;
        m10539m(j9, obj, ((255 & b8) << i8) | (f24731c.m10519f(j9, obj) & (~(255 << i8))));
    }

    /* renamed from: m */
    public static void m10539m(long j8, Object obj, int i8) {
        f24731c.m10523n(j8, obj, i8);
    }

    /* renamed from: n */
    public static void m10540n(Object obj, long j8, long j9) {
        f24731c.m10524o(obj, j8, j9);
    }

    /* renamed from: o */
    public static void m10541o(long j8, Object obj, Object obj2) {
        f24731c.m10525p(j8, obj, obj2);
    }
}
