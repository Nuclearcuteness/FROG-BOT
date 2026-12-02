package p125O4;

import p195W6.AbstractC5444k;

/* renamed from: O4.B */
/* loaded from: classes3.dex */
public final class C3254B {

    /* renamed from: a */
    public final boolean f11750a;

    /* renamed from: b */
    public final boolean f11751b;

    /* renamed from: c */
    public final long f11752c;

    /* renamed from: d */
    public final long f11753d;

    /* renamed from: e */
    public final Long f11754e;

    public C3254B(boolean z8, boolean z9, long j8, long j9, Long l8) {
        this.f11750a = z8;
        this.f11751b = z9;
        this.f11752c = j8;
        this.f11753d = j9;
        this.f11754e = l8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3254B)) {
            return false;
        }
        C3254B c3254b = (C3254B) obj;
        return this.f11750a == c3254b.f11750a && this.f11751b == c3254b.f11751b && this.f11752c == c3254b.f11752c && this.f11753d == c3254b.f11753d && AbstractC5444k.m9023c(this.f11754e, c3254b.f11754e);
    }

    public final int hashCode() {
        int i8 = (((this.f11750a ? 1231 : 1237) * 31) + (this.f11751b ? 1231 : 1237)) * 31;
        long j8 = this.f11752c;
        int i9 = (i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f11753d;
        int i10 = (i9 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        Long l8 = this.f11754e;
        return i10 + (l8 == null ? 0 : l8.hashCode());
    }

    public final String toString() {
        return "CacheStorage(isTv=" + this.f11750a + ", isLowRamDevice=" + this.f11751b + ", freeBytes=" + this.f11752c + ", cachedBytes=" + this.f11753d + ", systemQuotaBytes=" + this.f11754e + ")";
    }
}
