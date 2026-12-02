package p438y5;

import p008B.AbstractC0203L;

/* renamed from: y5.a */
/* loaded from: classes3.dex */
public final class C12264a {

    /* renamed from: f */
    public static final C12264a f51829f = new C12264a(10485760, 200, 10000, 604800000, 81920);

    /* renamed from: a */
    public final long f51830a;

    /* renamed from: b */
    public final int f51831b;

    /* renamed from: c */
    public final int f51832c;

    /* renamed from: d */
    public final long f51833d;

    /* renamed from: e */
    public final int f51834e;

    public C12264a(long j8, int i8, int i9, long j9, int i10) {
        this.f51830a = j8;
        this.f51831b = i8;
        this.f51832c = i9;
        this.f51833d = j9;
        this.f51834e = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C12264a) {
            C12264a c12264a = (C12264a) obj;
            if (this.f51830a == c12264a.f51830a && this.f51831b == c12264a.f51831b && this.f51832c == c12264a.f51832c && this.f51833d == c12264a.f51833d && this.f51834e == c12264a.f51834e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f51830a;
        int i8 = (((((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ this.f51831b) * 1000003) ^ this.f51832c) * 1000003;
        long j9 = this.f51833d;
        return this.f51834e ^ ((i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f51830a);
        sb.append(", loadBatchSize=");
        sb.append(this.f51831b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f51832c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f51833d);
        sb.append(", maxBlobByteSizePerRow=");
        return AbstractC0203L.m514o(sb, this.f51834e, "}");
    }
}
