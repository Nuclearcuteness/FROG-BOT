package p244c1;

import p129P.AbstractC3488b;
import p271f3.AbstractC7166j;

/* renamed from: c1.o */
/* loaded from: classes.dex */
public final class C6460o {

    /* renamed from: b */
    public static final C6461p[] f26003b = {new C6461p(0), new C6461p(4294967296L), new C6461p(8589934592L)};

    /* renamed from: c */
    public static final long f26004c = AbstractC3488b.m6380U(Float.NaN, 0);

    /* renamed from: a */
    public final long f26005a;

    public /* synthetic */ C6460o(long j8) {
        this.f26005a = j8;
    }

    /* renamed from: a */
    public static final boolean m11151a(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: b */
    public static final long m11152b(long j8) {
        return f26003b[(int) ((j8 & 1095216660480L) >>> 32)].f26006a;
    }

    /* renamed from: c */
    public static final float m11153c(long j8) {
        return Float.intBitsToFloat((int) (j8 & 4294967295L));
    }

    /* renamed from: d */
    public static String m11154d(long j8) {
        long m11152b = m11152b(j8);
        if (C6461p.m11155a(m11152b, 0L)) {
            return "Unspecified";
        }
        if (C6461p.m11155a(m11152b, 4294967296L)) {
            return m11153c(j8) + ".sp";
        }
        if (!C6461p.m11155a(m11152b, 8589934592L)) {
            return "Invalid";
        }
        return m11153c(j8) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6460o) {
            return this.f26005a == ((C6460o) obj).f26005a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f26005a);
    }

    public final String toString() {
        return m11154d(this.f26005a);
    }
}
