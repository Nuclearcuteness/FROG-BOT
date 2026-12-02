package p125O4;

import p271f3.AbstractC7166j;

/* renamed from: O4.m1 */
/* loaded from: classes3.dex */
public final class C3415m1 {

    /* renamed from: a */
    public final long f12329a;

    /* renamed from: b */
    public final long f12330b;

    /* renamed from: c */
    public final boolean f12331c;

    public C3415m1(long j8, long j9, boolean z8) {
        this.f12329a = j8;
        this.f12330b = j9;
        this.f12331c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3415m1)) {
            return false;
        }
        C3415m1 c3415m1 = (C3415m1) obj;
        return this.f12329a == c3415m1.f12329a && this.f12330b == c3415m1.f12330b && this.f12331c == c3415m1.f12331c;
    }

    public final int hashCode() {
        long j8 = this.f12329a;
        long j9 = this.f12330b;
        return (((((int) (j8 ^ (j8 >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f12331c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExternalPlaybackOutcome(positionMs=");
        sb.append(this.f12329a);
        sb.append(", durationMs=");
        sb.append(this.f12330b);
        sb.append(", watched=");
        return AbstractC7166j.m12520n(")", sb, this.f12331c);
    }
}
