package p438y5;

import p373q5.C10711h;
import p373q5.C10712i;

/* renamed from: y5.b */
/* loaded from: classes3.dex */
public final class C12265b {

    /* renamed from: a */
    public final long f51835a;

    /* renamed from: b */
    public final C10712i f51836b;

    /* renamed from: c */
    public final C10711h f51837c;

    public C12265b(long j8, C10712i c10712i, C10711h c10711h) {
        this.f51835a = j8;
        this.f51836b = c10712i;
        this.f51837c = c10711h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C12265b) {
            C12265b c12265b = (C12265b) obj;
            if (this.f51835a == c12265b.f51835a && this.f51836b.equals(c12265b.f51836b) && this.f51837c.equals(c12265b.f51837c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f51835a;
        return ((((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ this.f51836b.hashCode()) * 1000003) ^ this.f51837c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f51835a + ", transportContext=" + this.f51836b + ", event=" + this.f51837c + "}";
    }
}
