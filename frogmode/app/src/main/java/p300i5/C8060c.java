package p300i5;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: i5.c */
/* loaded from: classes3.dex */
public final class C8060c {

    /* renamed from: a */
    public final String f33959a;

    /* renamed from: b */
    public final long f33960b;

    /* renamed from: c */
    public final long f33961c;

    public C8060c(long j8, long j9, String str) {
        this.f33959a = str;
        this.f33960b = j8;
        this.f33961c = j9;
    }

    /* renamed from: a */
    public final String m13707a() {
        return this.f33959a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8060c)) {
            return false;
        }
        C8060c c8060c = (C8060c) obj;
        return AbstractC5444k.m9023c(this.f33959a, c8060c.f33959a) && this.f33960b == c8060c.f33960b && this.f33961c == c8060c.f33961c;
    }

    public final int hashCode() {
        int hashCode = this.f33959a.hashCode() * 31;
        long j8 = this.f33960b;
        int i8 = (hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f33961c;
        return i8 + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AutoSkipCountdown(segment=");
        sb.append(this.f33959a);
        sb.append(", startMs=");
        sb.append(this.f33960b);
        sb.append(", endMs=");
        return AbstractC4069E1.m7230p(this.f33961c, ")", sb);
    }
}
