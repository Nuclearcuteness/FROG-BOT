package p091K4;

import java.util.Arrays;
import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.J */
/* loaded from: classes3.dex */
public final class C2119J {

    /* renamed from: a */
    public final byte[] f7676a;

    /* renamed from: b */
    public final long f7677b;

    /* renamed from: c */
    public final String f7678c;

    /* renamed from: d */
    public final long f7679d;

    public C2119J(long j8, long j9, String str, byte[] bArr) {
        AbstractC5444k.m9028h(str, "buildId");
        this.f7676a = bArr;
        this.f7677b = j8;
        this.f7678c = str;
        this.f7679d = j9;
    }

    /* renamed from: a */
    public final String m4259a() {
        return this.f7678c;
    }

    /* renamed from: b */
    public final long m4260b() {
        return this.f7677b;
    }

    /* renamed from: c */
    public final long m4261c() {
        return this.f7679d;
    }

    /* renamed from: d */
    public final byte[] m4262d() {
        return this.f7676a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2119J)) {
            return false;
        }
        C2119J c2119j = (C2119J) obj;
        return AbstractC5444k.m9023c(this.f7676a, c2119j.f7676a) && this.f7677b == c2119j.f7677b && AbstractC5444k.m9023c(this.f7678c, c2119j.f7678c) && this.f7679d == c2119j.f7679d;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f7676a) * 31;
        long j8 = this.f7677b;
        int m503d = AbstractC0203L.m503d((hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31, 31, this.f7678c);
        long j9 = this.f7679d;
        return m503d + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        StringBuilder m8452w = AbstractC5147m.m8452w("Material(key=", Arrays.toString(this.f7676a), ", epoch=");
        m8452w.append(this.f7677b);
        m8452w.append(", buildId=");
        m8452w.append(this.f7678c);
        m8452w.append(", expiresAtMs=");
        return AbstractC4069E1.m7230p(this.f7679d, ")", m8452w);
    }
}
