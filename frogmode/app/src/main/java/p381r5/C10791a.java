package p381r5;

import p159S4.AbstractC4069E1;
import p407v.AbstractC11375i;

/* renamed from: r5.a */
/* loaded from: classes3.dex */
public final class C10791a {

    /* renamed from: a */
    public final int f45960a;

    /* renamed from: b */
    public final long f45961b;

    public C10791a(int i8, long j8) {
        if (i8 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f45960a = i8;
        this.f45961b = j8;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10791a)) {
            return false;
        }
        C10791a c10791a = (C10791a) obj;
        return AbstractC11375i.m18601b(this.f45960a, c10791a.f45960a) && this.f45961b == c10791a.f45961b;
    }

    public final int hashCode() {
        int m18602c = (AbstractC11375i.m18602c(this.f45960a) ^ 1000003) * 1000003;
        long j8 = this.f45961b;
        return m18602c ^ ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i8 = this.f45960a;
        sb.append(i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        return AbstractC4069E1.m7230p(this.f45961b, "}", sb);
    }
}
