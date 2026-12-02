package p446z4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: z4.q */
/* loaded from: classes3.dex */
public final class C12453q {
    public static final C12452p Companion = new C12452p();

    /* renamed from: a */
    public final String f52470a;

    /* renamed from: b */
    public final String f52471b;

    /* renamed from: c */
    public final long f52472c;

    public /* synthetic */ C12453q(int i8, long j8, String str, String str2) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C12451o.INSTANCE.getDescriptor());
            throw null;
        }
        this.f52470a = str;
        this.f52471b = str2;
        this.f52472c = j8;
    }

    /* renamed from: a */
    public final String m19692a() {
        return this.f52470a;
    }

    /* renamed from: b */
    public final long m19693b() {
        return this.f52472c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12453q)) {
            return false;
        }
        C12453q c12453q = (C12453q) obj;
        return AbstractC5444k.m9023c(this.f52470a, c12453q.f52470a) && AbstractC5444k.m9023c(this.f52471b, c12453q.f52471b) && this.f52472c == c12453q.f52472c;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f52470a.hashCode() * 31, 31, this.f52471b);
        long j8 = this.f52472c;
        return m503d + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalTokens(accessToken=");
        sb.append(this.f52470a);
        sb.append(", refreshToken=");
        sb.append(this.f52471b);
        sb.append(", expiresAtMs=");
        return AbstractC4069E1.m7230p(this.f52472c, ")", sb);
    }

    public C12453q(long j8, String str, String str2) {
        AbstractC5444k.m9028h(str, "accessToken");
        AbstractC5444k.m9028h(str2, "refreshToken");
        this.f52470a = str;
        this.f52471b = str2;
        this.f52472c = j8;
    }
}
