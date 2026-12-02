package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: androidx.datastore.preferences.protobuf.n0 */
/* loaded from: classes.dex */
public abstract class AbstractC6155n0 {

    /* renamed from: a */
    public final Unsafe f24726a;

    public AbstractC6155n0(Unsafe unsafe) {
        this.f24726a = unsafe;
    }

    /* renamed from: a */
    public final int m10517a(Class cls) {
        return this.f24726a.arrayBaseOffset(cls);
    }

    /* renamed from: b */
    public final int m10518b(Class cls) {
        return this.f24726a.arrayIndexScale(cls);
    }

    /* renamed from: c */
    public abstract boolean mo10476c(long j8, Object obj);

    /* renamed from: d */
    public abstract double mo10477d(long j8, Object obj);

    /* renamed from: e */
    public abstract float mo10478e(long j8, Object obj);

    /* renamed from: f */
    public final int m10519f(long j8, Object obj) {
        return this.f24726a.getInt(obj, j8);
    }

    /* renamed from: g */
    public final long m10520g(long j8, Object obj) {
        return this.f24726a.getLong(obj, j8);
    }

    /* renamed from: h */
    public final Object m10521h(long j8, Object obj) {
        return this.f24726a.getObject(obj, j8);
    }

    /* renamed from: i */
    public final long m10522i(Field field) {
        return this.f24726a.objectFieldOffset(field);
    }

    /* renamed from: j */
    public abstract void mo10479j(Object obj, long j8, boolean z8);

    /* renamed from: k */
    public abstract void mo10480k(Object obj, long j8, byte b8);

    /* renamed from: l */
    public abstract void mo10481l(Object obj, long j8, double d8);

    /* renamed from: m */
    public abstract void mo10482m(Object obj, long j8, float f8);

    /* renamed from: n */
    public final void m10523n(long j8, Object obj, int i8) {
        this.f24726a.putInt(obj, j8, i8);
    }

    /* renamed from: o */
    public final void m10524o(Object obj, long j8, long j9) {
        this.f24726a.putLong(obj, j8, j9);
    }

    /* renamed from: p */
    public final void m10525p(long j8, Object obj, Object obj2) {
        this.f24726a.putObject(obj, j8, obj2);
    }

    /* renamed from: q */
    public boolean mo10516q() {
        Unsafe unsafe = this.f24726a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            AbstractC6157o0.m10527a(th);
            return false;
        }
    }

    /* renamed from: r */
    public abstract boolean mo10483r();
}
