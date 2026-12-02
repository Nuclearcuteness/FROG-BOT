package p350o0;

import p244c1.AbstractC6456k;
import p271f3.AbstractC7166j;
import p333m0.AbstractC10102f;

/* renamed from: o0.c */
/* loaded from: classes.dex */
public final class C10333c {

    /* renamed from: a */
    public final long f44133a;

    /* renamed from: a */
    public static long m16528a(float f8, int i8, long j8) {
        float intBitsToFloat = (i8 & 1) != 0 ? Float.intBitsToFloat((int) (j8 >> 32)) : 0.0f;
        if ((i8 & 2) != 0) {
            f8 = Float.intBitsToFloat((int) (j8 & 4294967295L));
        }
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L);
    }

    /* renamed from: b */
    public static final long m16529b(float f8, long j8) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32)) / f8;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L)) / f8;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: c */
    public static final boolean m16530c(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: d */
    public static final float m16531d(long j8) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L));
        return (float) Math.sqrt((intBitsToFloat2 * intBitsToFloat2) + (intBitsToFloat * intBitsToFloat));
    }

    /* renamed from: e */
    public static final float m16532e(long j8) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L));
        return (intBitsToFloat2 * intBitsToFloat2) + (intBitsToFloat * intBitsToFloat);
    }

    /* renamed from: f */
    public static final float m16533f(long j8) {
        return Float.intBitsToFloat((int) (j8 >> 32));
    }

    /* renamed from: g */
    public static final float m16534g(long j8) {
        return Float.intBitsToFloat((int) (j8 & 4294967295L));
    }

    /* renamed from: h */
    public static final boolean m16535h(long j8) {
        long j9 = j8 & 9223372034707292159L;
        return (((~j9) & (j9 - 9187343246269874177L)) & (-9223372034707292160L)) == -9223372034707292160L;
    }

    /* renamed from: i */
    public static final long m16536i(long j8, long j9) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32)) - Float.intBitsToFloat((int) (j9 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L)) - Float.intBitsToFloat((int) (j9 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    /* renamed from: j */
    public static final long m16537j(long j8, long j9) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32)) + Float.intBitsToFloat((int) (j8 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L)) + Float.intBitsToFloat((int) (j8 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: k */
    public static final long m16538k(float f8, long j8) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32)) * f8;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L)) * f8;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: l */
    public static String m16539l(long j8) {
        if (!AbstractC10102f.m16064l0(j8)) {
            return "Offset.Unspecified";
        }
        return "Offset(" + AbstractC6456k.m11115D(m16533f(j8)) + ", " + AbstractC6456k.m11115D(m16534g(j8)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10333c) {
            return this.f44133a == ((C10333c) obj).f44133a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f44133a);
    }

    public final String toString() {
        return m16539l(this.f44133a);
    }
}
