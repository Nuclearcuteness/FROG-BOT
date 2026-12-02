package p244c1;

/* renamed from: c1.q */
/* loaded from: classes3.dex */
public final class C6462q {

    /* renamed from: a */
    public final long f26007a;

    public /* synthetic */ C6462q(long j8) {
        this.f26007a = j8;
    }

    /* renamed from: a */
    public static final /* synthetic */ C6462q m11157a(long j8) {
        return new C6462q(j8);
    }

    /* renamed from: b */
    public static long m11158b(long j8, float f8, float f9, int i8) {
        if ((i8 & 1) != 0) {
            f8 = Float.intBitsToFloat((int) (j8 >> 32));
        }
        if ((i8 & 2) != 0) {
            f9 = Float.intBitsToFloat((int) (j8 & 4294967295L));
        }
        return (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(f9) & 4294967295L);
    }

    /* renamed from: c */
    public static final boolean m11159c(long j8) {
        return j8 == 0;
    }

    /* renamed from: d */
    public static final float m11160d(long j8) {
        return Float.intBitsToFloat((int) (j8 >> 32));
    }

    /* renamed from: e */
    public static final float m11161e(long j8) {
        return Float.intBitsToFloat((int) (j8 & 4294967295L));
    }

    /* renamed from: f */
    public static final long m11162f(long j8, long j9) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32)) - Float.intBitsToFloat((int) (j9 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L)) - Float.intBitsToFloat((int) (j9 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    /* renamed from: g */
    public static final long m11163g(long j8, long j9) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32)) + Float.intBitsToFloat((int) (j8 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L)) + Float.intBitsToFloat((int) (j8 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: h */
    public static final long m11164h(float f8, long j8) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32)) * f8;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L)) * f8;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: i */
    public static String m11165i(long j8) {
        return "(" + m11160d(j8) + ", " + m11161e(j8) + ") px/sec";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6462q) {
            return this.f26007a == ((C6462q) obj).f26007a;
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f26007a;
        return (int) (j8 ^ (j8 >>> 32));
    }

    /* renamed from: j */
    public final /* synthetic */ long m11166j() {
        return this.f26007a;
    }

    public final String toString() {
        return m11165i(this.f26007a);
    }
}
