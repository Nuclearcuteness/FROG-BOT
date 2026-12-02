package p159S4;

import p271f3.AbstractC7166j;

/* renamed from: S4.T1 */
/* loaded from: classes3.dex */
public final class C4113T1 {

    /* renamed from: a */
    public final String f15167a;

    /* renamed from: b */
    public final long f15168b;

    /* renamed from: c */
    public final boolean f15169c;

    public C4113T1(long j8, String str, boolean z8) {
        this.f15167a = str;
        this.f15168b = j8;
        this.f15169c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4113T1)) {
            return false;
        }
        C4113T1 c4113t1 = (C4113T1) obj;
        return this.f15167a.equals(c4113t1.f15167a) && this.f15168b == c4113t1.f15168b && this.f15169c == c4113t1.f15169c;
    }

    public final int hashCode() {
        int hashCode = this.f15167a.hashCode() * 31;
        long j8 = this.f15168b;
        return ((hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (this.f15169c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TvEpisodeCountdown(label=");
        sb.append(this.f15167a);
        sb.append(", remaining=");
        sb.append(this.f15168b);
        sb.append(", aired=");
        return AbstractC7166j.m12520n(")", sb, this.f15169c);
    }
}
