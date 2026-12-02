package p041E6;

import p271f3.AbstractC7166j;
import p442z0.AbstractC12295c;

/* renamed from: E6.v */
/* loaded from: classes.dex */
public final class C0923v implements Comparable {

    /* renamed from: m */
    public final long f3288m;

    public /* synthetic */ C0923v(long j8) {
        this.f3288m = j8;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j8 = ((C0923v) obj).f3288m;
        long j9 = this.f3288m ^ Long.MIN_VALUE;
        long j10 = j8 ^ Long.MIN_VALUE;
        if (j9 < j10) {
            return -1;
        }
        return j9 == j10 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0923v) {
            return this.f3288m == ((C0923v) obj).f3288m;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f3288m);
    }

    public final String toString() {
        return AbstractC12295c.m19521P(10, this.f3288m);
    }
}
