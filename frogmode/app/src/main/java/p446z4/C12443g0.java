package p446z4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: z4.g0 */
/* loaded from: classes3.dex */
public final class C12443g0 {
    public static final C12441f0 Companion = new C12441f0();

    /* renamed from: a */
    public final String f52446a;

    /* renamed from: b */
    public final String f52447b;

    /* renamed from: c */
    public final long f52448c;

    /* renamed from: d */
    public final String f52449d;

    public /* synthetic */ C12443g0(int i8, String str, String str2, long j8, String str3) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C12439e0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f52446a = str;
        this.f52447b = str2;
        this.f52448c = j8;
        if ((i8 & 8) == 0) {
            this.f52449d = null;
        } else {
            this.f52449d = str3;
        }
    }

    /* renamed from: a */
    public static C12443g0 m19677a(C12443g0 c12443g0, String str) {
        String str2 = c12443g0.f52446a;
        AbstractC5444k.m9028h(str2, "accessToken");
        String str3 = c12443g0.f52447b;
        AbstractC5444k.m9028h(str3, "refreshToken");
        return new C12443g0(c12443g0.f52448c, str2, str3, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12443g0)) {
            return false;
        }
        C12443g0 c12443g0 = (C12443g0) obj;
        return AbstractC5444k.m9023c(this.f52446a, c12443g0.f52446a) && AbstractC5444k.m9023c(this.f52447b, c12443g0.f52447b) && this.f52448c == c12443g0.f52448c && AbstractC5444k.m9023c(this.f52449d, c12443g0.f52449d);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f52446a.hashCode() * 31, 31, this.f52447b);
        long j8 = this.f52448c;
        int i8 = (m503d + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        String str = this.f52449d;
        return i8 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklTokens(accessToken=");
        sb.append(this.f52446a);
        sb.append(", refreshToken=");
        sb.append(this.f52447b);
        sb.append(", expiresAtMs=");
        sb.append(this.f52448c);
        sb.append(", username=");
        return AbstractC5147m.m8448s(sb, this.f52449d, ")");
    }

    public C12443g0(long j8, String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "accessToken");
        AbstractC5444k.m9028h(str2, "refreshToken");
        this.f52446a = str;
        this.f52447b = str2;
        this.f52448c = j8;
        this.f52449d = str3;
    }
}
