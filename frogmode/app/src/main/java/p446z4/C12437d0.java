package p446z4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: z4.d0 */
/* loaded from: classes3.dex */
public final class C12437d0 {
    public static final C12435c0 Companion = new C12435c0();

    /* renamed from: a */
    public final String f52432a;

    /* renamed from: b */
    public final String f52433b;

    /* renamed from: c */
    public final long f52434c;

    /* renamed from: d */
    public final String f52435d;

    public /* synthetic */ C12437d0(int i8, String str, String str2, long j8, String str3) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C12433b0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f52432a = str;
        this.f52433b = str2;
        if ((i8 & 4) == 0) {
            this.f52434c = 604800L;
        } else {
            this.f52434c = j8;
        }
        if ((i8 & 8) == 0) {
            this.f52435d = null;
        } else {
            this.f52435d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12437d0)) {
            return false;
        }
        C12437d0 c12437d0 = (C12437d0) obj;
        return AbstractC5444k.m9023c(this.f52432a, c12437d0.f52432a) && AbstractC5444k.m9023c(this.f52433b, c12437d0.f52433b) && this.f52434c == c12437d0.f52434c && AbstractC5444k.m9023c(this.f52435d, c12437d0.f52435d);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f52432a.hashCode() * 31, 31, this.f52433b);
        long j8 = this.f52434c;
        int i8 = (m503d + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        String str = this.f52435d;
        return i8 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklTokenResponse(accessToken=");
        sb.append(this.f52432a);
        sb.append(", refreshToken=");
        sb.append(this.f52433b);
        sb.append(", expiresIn=");
        sb.append(this.f52434c);
        sb.append(", scope=");
        return AbstractC5147m.m8448s(sb, this.f52435d, ")");
    }
}
