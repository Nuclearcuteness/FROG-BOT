package p446z4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: z4.L */
/* loaded from: classes3.dex */
public final class C12416L {

    /* renamed from: a */
    public final String f52401a;

    /* renamed from: b */
    public final String f52402b;

    /* renamed from: c */
    public final String f52403c;

    /* renamed from: d */
    public final String f52404d;

    /* renamed from: e */
    public final long f52405e;

    /* renamed from: f */
    public final int f52406f;

    public C12416L(String str, String str2, String str3, String str4, long j8, int i8) {
        AbstractC5444k.m9028h(str, "userCode");
        AbstractC5444k.m9028h(str2, "verificationUri");
        AbstractC5444k.m9028h(str3, "verificationUriComplete");
        AbstractC5444k.m9028h(str4, "deviceCode");
        this.f52401a = str;
        this.f52402b = str2;
        this.f52403c = str3;
        this.f52404d = str4;
        this.f52405e = j8;
        this.f52406f = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12416L)) {
            return false;
        }
        C12416L c12416l = (C12416L) obj;
        return AbstractC5444k.m9023c(this.f52401a, c12416l.f52401a) && AbstractC5444k.m9023c(this.f52402b, c12416l.f52402b) && AbstractC5444k.m9023c(this.f52403c, c12416l.f52403c) && AbstractC5444k.m9023c(this.f52404d, c12416l.f52404d) && this.f52405e == c12416l.f52405e && this.f52406f == c12416l.f52406f;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f52401a.hashCode() * 31, 31, this.f52402b), 31, this.f52403c), 31, this.f52404d);
        long j8 = this.f52405e;
        return ((m503d + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.f52406f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklDeviceCode(userCode=");
        sb.append(this.f52401a);
        sb.append(", verificationUri=");
        sb.append(this.f52402b);
        sb.append(", verificationUriComplete=");
        sb.append(this.f52403c);
        sb.append(", deviceCode=");
        sb.append(this.f52404d);
        sb.append(", expiresAtMs=");
        sb.append(this.f52405e);
        sb.append(", intervalSeconds=");
        return AbstractC0203L.m514o(sb, this.f52406f, ")");
    }
}
