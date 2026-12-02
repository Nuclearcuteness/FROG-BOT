package p429x5;

import java.util.Set;

/* renamed from: x5.b */
/* loaded from: classes3.dex */
public final class C11892b {

    /* renamed from: a */
    public final long f50271a;

    /* renamed from: b */
    public final long f50272b;

    /* renamed from: c */
    public final Set f50273c;

    public C11892b(long j8, long j9, Set set) {
        this.f50271a = j8;
        this.f50272b = j9;
        this.f50273c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C11892b) {
            C11892b c11892b = (C11892b) obj;
            if (this.f50271a == c11892b.f50271a && this.f50272b == c11892b.f50272b && this.f50273c.equals(c11892b.f50273c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f50271a;
        int i8 = (((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003;
        long j9 = this.f50272b;
        return this.f50273c.hashCode() ^ ((i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f50271a + ", maxAllowedDelay=" + this.f50272b + ", flags=" + this.f50273c + "}";
    }
}
