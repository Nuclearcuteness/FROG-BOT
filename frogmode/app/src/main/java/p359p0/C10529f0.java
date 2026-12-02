package p359p0;

import p271f3.AbstractC7166j;

/* renamed from: p0.f0 */
/* loaded from: classes.dex */
public final class C10529f0 {

    /* renamed from: b */
    public static final long f44683b = AbstractC10513V.m16900j(0.5f, 0.5f);

    /* renamed from: c */
    public static final /* synthetic */ int f44684c = 0;

    /* renamed from: a */
    public final long f44685a;

    /* renamed from: a */
    public static final boolean m17025a(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: b */
    public static final float m17026b(long j8) {
        return Float.intBitsToFloat((int) (j8 >> 32));
    }

    /* renamed from: c */
    public static final float m17027c(long j8) {
        return Float.intBitsToFloat((int) (j8 & 4294967295L));
    }

    /* renamed from: d */
    public static String m17028d(long j8) {
        return "TransformOrigin(packedValue=" + j8 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10529f0) {
            return this.f44685a == ((C10529f0) obj).f44685a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f44685a);
    }

    public final String toString() {
        return m17028d(this.f44685a);
    }
}
