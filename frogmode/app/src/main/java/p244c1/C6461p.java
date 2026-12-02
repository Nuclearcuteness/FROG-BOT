package p244c1;

import p271f3.AbstractC7166j;

/* renamed from: c1.p */
/* loaded from: classes.dex */
public final class C6461p {

    /* renamed from: a */
    public final long f26006a;

    public /* synthetic */ C6461p(long j8) {
        this.f26006a = j8;
    }

    /* renamed from: a */
    public static final boolean m11155a(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: b */
    public static String m11156b(long j8) {
        return m11155a(j8, 0L) ? "Unspecified" : m11155a(j8, 4294967296L) ? "Sp" : m11155a(j8, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6461p) {
            return this.f26006a == ((C6461p) obj).f26006a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f26006a);
    }

    public final String toString() {
        return m11156b(this.f26006a);
    }
}
