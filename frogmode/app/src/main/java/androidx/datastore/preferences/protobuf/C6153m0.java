package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: androidx.datastore.preferences.protobuf.m0 */
/* loaded from: classes3.dex */
public final class C6153m0 extends AbstractC6155n0 {
    public C6153m0(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: c */
    public final boolean mo10476c(long j8, Object obj) {
        return this.f24726a.getBoolean(obj, j8);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: d */
    public final double mo10477d(long j8, Object obj) {
        return this.f24726a.getDouble(obj, j8);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: e */
    public final float mo10478e(long j8, Object obj) {
        return this.f24726a.getFloat(obj, j8);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: j */
    public final void mo10479j(Object obj, long j8, boolean z8) {
        this.f24726a.putBoolean(obj, j8, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: k */
    public final void mo10480k(Object obj, long j8, byte b8) {
        this.f24726a.putByte(obj, j8, b8);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: l */
    public final void mo10481l(Object obj, long j8, double d8) {
        this.f24726a.putDouble(obj, j8, d8);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: m */
    public final void mo10482m(Object obj, long j8, float f8) {
        this.f24726a.putFloat(obj, j8, f8);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: q */
    public final boolean mo10516q() {
        if (!super.mo10516q()) {
            return false;
        }
        try {
            Class<?> cls = this.f24726a.getClass();
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            AbstractC6157o0.m10527a(th);
            return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: r */
    public final boolean mo10483r() {
        Unsafe unsafe = this.f24726a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC6157o0.m10533g() != null) {
                    try {
                        Class<?> cls3 = this.f24726a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        AbstractC6157o0.m10527a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                AbstractC6157o0.m10527a(th2);
            }
        }
        return false;
    }
}
