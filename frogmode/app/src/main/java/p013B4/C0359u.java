package p013B4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: B4.u */
/* loaded from: classes.dex */
public final class C0359u {

    /* renamed from: a */
    public final String f1235a;

    /* renamed from: b */
    public final String f1236b;

    /* renamed from: c */
    public final long f1237c;

    /* renamed from: d */
    public final long f1238d;

    /* renamed from: e */
    public final long f1239e;

    public C0359u(long j8, long j9, long j10, String str, String str2) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(str2, "payload");
        this.f1235a = str;
        this.f1236b = str2;
        this.f1237c = j8;
        this.f1238d = j9;
        this.f1239e = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0359u)) {
            return false;
        }
        C0359u c0359u = (C0359u) obj;
        return AbstractC5444k.m9023c(this.f1235a, c0359u.f1235a) && AbstractC5444k.m9023c(this.f1236b, c0359u.f1236b) && this.f1237c == c0359u.f1237c && this.f1238d == c0359u.f1238d && this.f1239e == c0359u.f1239e;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f1239e) + ((AbstractC7166j.m12518l(this.f1238d) + ((AbstractC7166j.m12518l(this.f1237c) + AbstractC0203L.m503d(this.f1235a.hashCode() * 31, 31, this.f1236b)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CacheEntry(key=");
        sb.append(this.f1235a);
        sb.append(", payload=");
        sb.append(this.f1236b);
        sb.append(", createdAt=");
        sb.append(this.f1237c);
        sb.append(", expiresAt=");
        sb.append(this.f1238d);
        sb.append(", lastAccessedAt=");
        return AbstractC4069E1.m7230p(this.f1239e, ")", sb);
    }
}
