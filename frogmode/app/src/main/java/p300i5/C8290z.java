package p300i5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: i5.z */
/* loaded from: classes3.dex */
public final class C8290z {

    /* renamed from: a */
    public final EnumC7794A f35804a;

    /* renamed from: b */
    public final EnumC7804B f35805b;

    /* renamed from: c */
    public final long f35806c;

    /* renamed from: d */
    public final long f35807d;

    /* renamed from: e */
    public final String f35808e;

    public C8290z(EnumC7794A enumC7794A, EnumC7804B enumC7804B, long j8, long j9, String str) {
        this.f35804a = enumC7794A;
        this.f35805b = enumC7804B;
        this.f35806c = j8;
        this.f35807d = j9;
        this.f35808e = str;
    }

    /* renamed from: a */
    public final boolean m13880a() {
        return this.f35804a == EnumC7794A.f31926n;
    }

    /* renamed from: b */
    public final String m13881b() {
        return this.f35808e;
    }

    /* renamed from: c */
    public final boolean m13882c() {
        return this.f35804a == EnumC7794A.f31927o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8290z)) {
            return false;
        }
        C8290z c8290z = (C8290z) obj;
        return this.f35804a == c8290z.f35804a && this.f35805b == c8290z.f35805b && this.f35806c == c8290z.f35806c && this.f35807d == c8290z.f35807d && AbstractC5444k.m9023c(this.f35808e, c8290z.f35808e);
    }

    public final int hashCode() {
        int hashCode = (this.f35805b.hashCode() + (this.f35804a.hashCode() * 31)) * 31;
        long j8 = this.f35806c;
        int i8 = (hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f35807d;
        int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        String str = this.f35808e;
        return i9 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadSpacePlan(verdict=");
        sb.append(this.f35804a);
        sb.append(", volume=");
        sb.append(this.f35805b);
        sb.append(", freeBytes=");
        sb.append(this.f35806c);
        sb.append(", neededBytes=");
        sb.append(this.f35807d);
        sb.append(", volumeLabel=");
        return AbstractC5147m.m8448s(sb, this.f35808e, ")");
    }
}
