package p244c1;

import p271f3.AbstractC7166j;

/* renamed from: c1.l */
/* loaded from: classes.dex */
public final class C6457l {

    /* renamed from: a */
    public final long f25998a;

    public /* synthetic */ C6457l(long j8) {
        this.f25998a = j8;
    }

    /* renamed from: a */
    public static final boolean m11147a(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: b */
    public static String m11148b(long j8) {
        return ((int) (j8 >> 32)) + " x " + ((int) (j8 & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6457l) {
            return this.f25998a == ((C6457l) obj).f25998a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f25998a);
    }

    public final String toString() {
        return m11148b(this.f25998a);
    }
}
