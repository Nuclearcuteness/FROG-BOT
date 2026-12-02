package com.google.android.gms.internal.cast;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.cast.W2 */
/* loaded from: classes3.dex */
public abstract class AbstractC6659W2 {

    /* renamed from: a */
    public static final Unsafe f26915a;

    /* renamed from: b */
    public static final Class f26916b;

    /* renamed from: c */
    public static final AbstractC6655V2 f26917c;

    /* renamed from: d */
    public static final boolean f26918d;

    /* renamed from: e */
    public static final boolean f26919e;

    /* renamed from: f */
    public static final long f26920f;

    /* renamed from: g */
    public static final boolean f26921g;

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|1|(17:(1:65)(1:(1:67))|4|(7:43|44|45|46|47|(4:51|52|(1:54)|57)|(14:50|7|(14:36|37|38|39|10|11|12|(3:26|27|(6:31|(1:18)|19|(1:21)(1:25)|22|23))|14|(2:16|18)|19|(0)(0)|22|23)|9|10|11|12|(0)|14|(0)|19|(0)(0)|22|23))|6|7|(0)|9|10|11|12|(0)|14|(0)|19|(0)(0)|22|23)|3|4|(0)|6|7|(0)|9|10|11|12|(0)|14|(0)|19|(0)(0)|22|23) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x016b, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0079, code lost:
    
        if (r0.getType() == r6) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x016f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004d  */
    static {
        AbstractC6655V2 c6647t2;
        Field field;
        boolean z8;
        AbstractC6655V2 abstractC6655V2;
        boolean z9;
        Field field2;
        Field field3;
        AbstractC6655V2 abstractC6655V22;
        Unsafe m11894h = m11894h();
        f26915a = m11894h;
        int i8 = AbstractC6670Z1.f26932a;
        f26916b = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean m11900n = m11900n(cls);
        Class<?> cls2 = Integer.TYPE;
        boolean m11900n2 = m11900n(cls2);
        if (m11894h != null) {
            if (m11900n) {
                c6647t2 = new C6651U2(m11894h);
            } else if (m11900n2) {
                c6647t2 = new C6647T2(m11894h);
            }
            f26917c = c6647t2;
            if (c6647t2 != null) {
                try {
                    Class<?> cls3 = c6647t2.f26904a.getClass();
                    cls3.getMethod("objectFieldOffset", Field.class);
                    cls3.getMethod("getLong", Object.class, cls);
                    try {
                        field = Buffer.class.getDeclaredField("effectiveDirectAddress");
                    } catch (Throwable unused) {
                        field = null;
                    }
                    if (field == null) {
                        try {
                            field = Buffer.class.getDeclaredField("address");
                        } catch (Throwable unused2) {
                            field = null;
                        }
                        if (field != null) {
                        }
                        field = null;
                    }
                } catch (Throwable th) {
                    Logger.getLogger(AbstractC6659W2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
                }
                if (field != null) {
                    z8 = true;
                    f26918d = z8;
                    abstractC6655V2 = f26917c;
                    if (abstractC6655V2 != null) {
                        try {
                            Class<?> cls4 = abstractC6655V2.f26904a.getClass();
                            cls4.getMethod("objectFieldOffset", Field.class);
                            cls4.getMethod("arrayBaseOffset", Class.class);
                            cls4.getMethod("arrayIndexScale", Class.class);
                            cls4.getMethod("getInt", Object.class, cls);
                            cls4.getMethod("putInt", Object.class, cls, cls2);
                            cls4.getMethod("getLong", Object.class, cls);
                            cls4.getMethod("putLong", Object.class, cls, cls);
                            cls4.getMethod("getObject", Object.class, cls);
                            cls4.getMethod("putObject", Object.class, cls, Object.class);
                            z9 = true;
                        } catch (Throwable th2) {
                            Logger.getLogger(AbstractC6659W2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                        }
                        f26919e = z9;
                        f26920f = m11901o(byte[].class);
                        m11901o(boolean[].class);
                        m11887a(boolean[].class);
                        m11901o(int[].class);
                        m11887a(int[].class);
                        m11901o(long[].class);
                        m11887a(long[].class);
                        m11901o(float[].class);
                        m11887a(float[].class);
                        m11901o(double[].class);
                        m11887a(double[].class);
                        m11901o(Object[].class);
                        m11887a(Object[].class);
                        int i9 = AbstractC6670Z1.f26932a;
                        field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
                        if (field2 == null) {
                            try {
                                field2 = Buffer.class.getDeclaredField("address");
                            } catch (Throwable unused3) {
                                field2 = null;
                            }
                            if (field2 == null || field2.getType() != cls) {
                                field3 = null;
                                if (field3 != null && (abstractC6655V22 = f26917c) != null) {
                                    abstractC6655V22.f26904a.objectFieldOffset(field3);
                                }
                                f26921g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
                            }
                        }
                        field3 = field2;
                        if (field3 != null) {
                            abstractC6655V22.f26904a.objectFieldOffset(field3);
                        }
                        f26921g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
                    }
                    z9 = false;
                    f26919e = z9;
                    f26920f = m11901o(byte[].class);
                    m11901o(boolean[].class);
                    m11887a(boolean[].class);
                    m11901o(int[].class);
                    m11887a(int[].class);
                    m11901o(long[].class);
                    m11887a(long[].class);
                    m11901o(float[].class);
                    m11887a(float[].class);
                    m11901o(double[].class);
                    m11887a(double[].class);
                    m11901o(Object[].class);
                    m11887a(Object[].class);
                    int i92 = AbstractC6670Z1.f26932a;
                    field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
                    if (field2 == null) {
                    }
                    field3 = field2;
                    if (field3 != null) {
                    }
                    f26921g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
                }
            }
            z8 = false;
            f26918d = z8;
            abstractC6655V2 = f26917c;
            if (abstractC6655V2 != null) {
            }
            z9 = false;
            f26919e = z9;
            f26920f = m11901o(byte[].class);
            m11901o(boolean[].class);
            m11887a(boolean[].class);
            m11901o(int[].class);
            m11887a(int[].class);
            m11901o(long[].class);
            m11887a(long[].class);
            m11901o(float[].class);
            m11887a(float[].class);
            m11901o(double[].class);
            m11887a(double[].class);
            m11901o(Object[].class);
            m11887a(Object[].class);
            int i922 = AbstractC6670Z1.f26932a;
            field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            if (field2 == null) {
            }
            field3 = field2;
            if (field3 != null) {
            }
            f26921g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
        }
        c6647t2 = null;
        f26917c = c6647t2;
        if (c6647t2 != null) {
        }
        z8 = false;
        f26918d = z8;
        abstractC6655V2 = f26917c;
        if (abstractC6655V2 != null) {
        }
        z9 = false;
        f26919e = z9;
        f26920f = m11901o(byte[].class);
        m11901o(boolean[].class);
        m11887a(boolean[].class);
        m11901o(int[].class);
        m11887a(int[].class);
        m11901o(long[].class);
        m11887a(long[].class);
        m11901o(float[].class);
        m11887a(float[].class);
        m11901o(double[].class);
        m11887a(double[].class);
        m11901o(Object[].class);
        m11887a(Object[].class);
        int i9222 = AbstractC6670Z1.f26932a;
        field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
        if (field2 == null) {
        }
        field3 = field2;
        if (field3 != null) {
        }
        f26921g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: a */
    public static void m11887a(Class cls) {
        if (f26919e) {
            f26917c.f26904a.arrayIndexScale(cls);
        }
    }

    /* renamed from: b */
    public static void m11888b(Object obj, long j8, byte b8) {
        AbstractC6655V2 abstractC6655V2 = f26917c;
        long j9 = (-4) & j8;
        int i8 = abstractC6655V2.f26904a.getInt(obj, j9);
        int i9 = ((~((int) j8)) & 3) << 3;
        abstractC6655V2.f26904a.putInt(obj, j9, ((255 & b8) << i9) | (i8 & (~(255 << i9))));
    }

    /* renamed from: c */
    public static void m11889c(Object obj, long j8, byte b8) {
        AbstractC6655V2 abstractC6655V2 = f26917c;
        long j9 = (-4) & j8;
        int i8 = (((int) j8) & 3) << 3;
        abstractC6655V2.f26904a.putInt(obj, j9, ((255 & b8) << i8) | (abstractC6655V2.f26904a.getInt(obj, j9) & (~(255 << i8))));
    }

    /* renamed from: d */
    public static int m11890d(long j8, Object obj) {
        return f26917c.f26904a.getInt(obj, j8);
    }

    /* renamed from: e */
    public static long m11891e(long j8, Object obj) {
        return f26917c.f26904a.getLong(obj, j8);
    }

    /* renamed from: f */
    public static Object m11892f(Class cls) {
        try {
            return f26915a.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* renamed from: g */
    public static Object m11893g(long j8, Object obj) {
        return f26917c.f26904a.getObject(obj, j8);
    }

    /* renamed from: h */
    public static Unsafe m11894h() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C6643S2());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static void m11895i(long j8, Object obj, int i8) {
        f26917c.f26904a.putInt(obj, j8, i8);
    }

    /* renamed from: j */
    public static void m11896j(Object obj, long j8, long j9) {
        f26917c.f26904a.putLong(obj, j8, j9);
    }

    /* renamed from: k */
    public static void m11897k(long j8, Object obj, Object obj2) {
        f26917c.f26904a.putObject(obj, j8, obj2);
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ boolean m11898l(long j8, Object obj) {
        return ((byte) ((f26917c.f26904a.getInt(obj, (-4) & j8) >>> ((int) (((~j8) & 3) << 3))) & 255)) != 0;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ boolean m11899m(long j8, Object obj) {
        return ((byte) ((f26917c.f26904a.getInt(obj, (-4) & j8) >>> ((int) ((j8 & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public static boolean m11900n(Class cls) {
        int i8 = AbstractC6670Z1.f26932a;
        try {
            Class cls2 = f26916b;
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

    /* renamed from: o */
    public static int m11901o(Class cls) {
        if (f26919e) {
            return f26917c.f26904a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
