package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.G */
/* loaded from: classes3.dex */
public final class C2077G {

    /* renamed from: a */
    public final long f7551a;

    /* renamed from: b */
    public final String f7552b;

    /* renamed from: c */
    public final String f7553c;

    public C2077G(long j8, String str, String str2) {
        this.f7551a = j8;
        this.f7552b = str;
        this.f7553c = str2;
    }

    /* renamed from: a */
    public final long m4245a() {
        return this.f7551a;
    }

    /* renamed from: b */
    public final String m4246b() {
        return this.f7553c;
    }

    /* renamed from: c */
    public final String m4247c() {
        return this.f7552b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2077G)) {
            return false;
        }
        C2077G c2077g = (C2077G) obj;
        return this.f7551a == c2077g.f7551a && AbstractC5444k.m9023c(this.f7552b, c2077g.f7552b) && AbstractC5444k.m9023c(this.f7553c, c2077g.f7553c);
    }

    public final int hashCode() {
        long j8 = this.f7551a;
        int m503d = AbstractC0203L.m503d(((int) (j8 ^ (j8 >>> 32))) * 31, 31, this.f7552b);
        String str = this.f7553c;
        return m503d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bootstrap(epoch=");
        sb.append(this.f7551a);
        sb.append(", partB=");
        sb.append(this.f7552b);
        sb.append(", lane=");
        return AbstractC5147m.m8448s(sb, this.f7553c, ")");
    }
}
