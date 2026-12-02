package p244c1;

import p188W.AbstractC5147m;
import p271f3.AbstractC7166j;

/* renamed from: c1.i */
/* loaded from: classes.dex */
public final class C6454i {

    /* renamed from: a */
    public final long f25992a;

    public /* synthetic */ C6454i(long j8) {
        this.f25992a = j8;
    }

    /* renamed from: a */
    public static long m11107a(int i8, int i9, int i10, long j8) {
        if ((i10 & 1) != 0) {
            i8 = (int) (j8 >> 32);
        }
        if ((i10 & 2) != 0) {
            i9 = (int) (j8 & 4294967295L);
        }
        return (i9 & 4294967295L) | (i8 << 32);
    }

    /* renamed from: b */
    public static final boolean m11108b(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: c */
    public static final long m11109c(long j8, long j9) {
        return ((((int) (j8 & 4294967295L)) - ((int) (j9 & 4294967295L))) & 4294967295L) | ((((int) (j8 >> 32)) - ((int) (j9 >> 32))) << 32);
    }

    /* renamed from: d */
    public static final long m11110d(long j8, long j9) {
        return ((((int) (j8 & 4294967295L)) + ((int) (j9 & 4294967295L))) & 4294967295L) | ((((int) (j8 >> 32)) + ((int) (j9 >> 32))) << 32);
    }

    /* renamed from: e */
    public static String m11111e(long j8) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j8 >> 32));
        sb.append(", ");
        return AbstractC5147m.m8446q(sb, (int) (j8 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6454i) {
            return this.f25992a == ((C6454i) obj).f25992a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f25992a);
    }

    public final String toString() {
        return m11111e(this.f25992a);
    }
}
