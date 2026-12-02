package p350o0;

import p244c1.AbstractC6456k;
import p244c1.AbstractC6463r;
import p271f3.AbstractC7166j;

/* renamed from: o0.f */
/* loaded from: classes.dex */
public final class C10336f {

    /* renamed from: a */
    public final long f44147a;

    public /* synthetic */ C10336f(long j8) {
        this.f44147a = j8;
    }

    /* renamed from: a */
    public static final boolean m16551a(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: b */
    public static final float m16552b(long j8) {
        if (j8 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j8 & 4294967295L));
        }
        AbstractC6463r.m11175I();
        throw null;
    }

    /* renamed from: c */
    public static final float m16553c(long j8) {
        if (j8 != 9205357640488583168L) {
            return Math.max(Float.intBitsToFloat((int) ((j8 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j8 & 2147483647L)));
        }
        AbstractC6463r.m11175I();
        throw null;
    }

    /* renamed from: d */
    public static final float m16554d(long j8) {
        if (j8 != 9205357640488583168L) {
            return Math.min(Float.intBitsToFloat((int) ((j8 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j8 & 2147483647L)));
        }
        AbstractC6463r.m11175I();
        throw null;
    }

    /* renamed from: e */
    public static final float m16555e(long j8) {
        if (j8 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j8 >> 32));
        }
        AbstractC6463r.m11175I();
        throw null;
    }

    /* renamed from: f */
    public static final boolean m16556f(long j8) {
        if (j8 != 9205357640488583168L) {
            long j9 = j8 & (~((((-9223372034707292160L) & j8) >>> 31) * (-1)));
            return ((j9 & 4294967295L) & (j9 >>> 32)) == 0;
        }
        AbstractC6463r.m11175I();
        throw null;
    }

    /* renamed from: g */
    public static final long m16557g(float f8, long j8) {
        if (j8 == 9205357640488583168L) {
            AbstractC6463r.m11175I();
            throw null;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32)) * f8;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L)) * f8;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: h */
    public static String m16558h(long j8) {
        if (j8 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + AbstractC6456k.m11115D(m16555e(j8)) + ", " + AbstractC6456k.m11115D(m16552b(j8)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10336f) {
            return this.f44147a == ((C10336f) obj).f44147a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f44147a);
    }

    public final String toString() {
        return m16558h(this.f44147a);
    }
}
