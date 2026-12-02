package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* renamed from: androidx.datastore.preferences.protobuf.k0 */
/* loaded from: classes3.dex */
public final class C6149k0 extends AbstractC6155n0 {
    public C6149k0(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: c */
    public final boolean mo10476c(long j8, Object obj) {
        return AbstractC6157o0.f24735g ? AbstractC6157o0.m10528b(j8, obj) : AbstractC6157o0.m10529c(j8, obj);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: d */
    public final double mo10477d(long j8, Object obj) {
        return Double.longBitsToDouble(m10520g(j8, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: e */
    public final float mo10478e(long j8, Object obj) {
        return Float.intBitsToFloat(m10519f(j8, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: j */
    public final void mo10479j(Object obj, long j8, boolean z8) {
        if (AbstractC6157o0.f24735g) {
            AbstractC6157o0.m10537k(obj, j8, z8 ? (byte) 1 : (byte) 0);
        } else {
            AbstractC6157o0.m10538l(obj, j8, z8 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: k */
    public final void mo10480k(Object obj, long j8, byte b8) {
        if (AbstractC6157o0.f24735g) {
            AbstractC6157o0.m10537k(obj, j8, b8);
        } else {
            AbstractC6157o0.m10538l(obj, j8, b8);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: l */
    public final void mo10481l(Object obj, long j8, double d8) {
        m10524o(obj, j8, Double.doubleToLongBits(d8));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: m */
    public final void mo10482m(Object obj, long j8, float f8) {
        m10523n(j8, obj, Float.floatToIntBits(f8));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6155n0
    /* renamed from: r */
    public final boolean mo10483r() {
        return false;
    }
}
