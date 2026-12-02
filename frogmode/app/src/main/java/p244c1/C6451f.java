package p244c1;

import p271f3.AbstractC7166j;

/* renamed from: c1.f */
/* loaded from: classes.dex */
public final class C6451f {

    /* renamed from: a */
    public final long f25986a;

    public /* synthetic */ C6451f(long j8) {
        this.f25986a = j8;
    }

    /* renamed from: a */
    public static String m11069a(long j8) {
        if (j8 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) C6450e.m11068c(Float.intBitsToFloat((int) (j8 >> 32)))) + ", " + ((Object) C6450e.m11068c(Float.intBitsToFloat((int) (j8 & 4294967295L)))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6451f) {
            return this.f25986a == ((C6451f) obj).f25986a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f25986a);
    }

    public final String toString() {
        return m11069a(this.f25986a);
    }
}
