package p446z4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: z4.n */
/* loaded from: classes3.dex */
public final class C12450n {
    public static final C12449m Companion = new C12449m();

    /* renamed from: a */
    public final String f52467a;

    /* renamed from: b */
    public final String f52468b;

    /* renamed from: c */
    public final long f52469c;

    public /* synthetic */ C12450n(int i8, long j8, String str, String str2) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C12448l.INSTANCE.getDescriptor());
            throw null;
        }
        this.f52467a = str;
        this.f52468b = str2;
        if ((i8 & 4) == 0) {
            this.f52469c = 3600L;
        } else {
            this.f52469c = j8;
        }
    }

    /* renamed from: a */
    public final String m19689a() {
        return this.f52467a;
    }

    /* renamed from: b */
    public final long m19690b() {
        return this.f52469c;
    }

    /* renamed from: c */
    public final String m19691c() {
        return this.f52468b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12450n)) {
            return false;
        }
        C12450n c12450n = (C12450n) obj;
        return AbstractC5444k.m9023c(this.f52467a, c12450n.f52467a) && AbstractC5444k.m9023c(this.f52468b, c12450n.f52468b) && this.f52469c == c12450n.f52469c;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f52467a.hashCode() * 31, 31, this.f52468b);
        long j8 = this.f52469c;
        return m503d + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalTokenResponse(accessToken=");
        sb.append(this.f52467a);
        sb.append(", refreshToken=");
        sb.append(this.f52468b);
        sb.append(", expiresIn=");
        return AbstractC4069E1.m7230p(this.f52469c, ")", sb);
    }
}
