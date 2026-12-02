package p031D4;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: D4.U */
/* loaded from: classes3.dex */
public final class C0606U {
    public static final C0605T Companion = new C0605T();

    /* renamed from: a */
    public final String f2153a;

    /* renamed from: b */
    public final String f2154b;

    /* renamed from: c */
    public final long f2155c;

    public /* synthetic */ C0606U(int i8, long j8, String str, String str2) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C0604S.INSTANCE.getDescriptor());
            throw null;
        }
        this.f2153a = str;
        this.f2154b = str2;
        this.f2155c = j8;
    }

    /* renamed from: a */
    public static C0606U m1458a(C0606U c0606u, String str) {
        String str2 = c0606u.f2153a;
        AbstractC5444k.m9028h(str2, "accessToken");
        return new C0606U(c0606u.f2155c, str2, str);
    }

    /* renamed from: b */
    public final String m1459b() {
        return this.f2153a;
    }

    /* renamed from: c */
    public final long m1460c() {
        return this.f2155c;
    }

    /* renamed from: d */
    public final String m1461d() {
        return this.f2154b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0606U)) {
            return false;
        }
        C0606U c0606u = (C0606U) obj;
        return AbstractC5444k.m9023c(this.f2153a, c0606u.f2153a) && AbstractC5444k.m9023c(this.f2154b, c0606u.f2154b) && this.f2155c == c0606u.f2155c;
    }

    public final int hashCode() {
        int hashCode = this.f2153a.hashCode() * 31;
        String str = this.f2154b;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j8 = this.f2155c;
        return ((hashCode + hashCode2) * 31) + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscordTokens(accessToken=");
        sb.append(this.f2153a);
        sb.append(", refreshToken=");
        sb.append(this.f2154b);
        sb.append(", expiresAtMs=");
        return AbstractC4069E1.m7230p(this.f2155c, ")", sb);
    }

    public C0606U(long j8, String str, String str2) {
        AbstractC5444k.m9028h(str, "accessToken");
        this.f2153a = str;
        this.f2154b = str2;
        this.f2155c = j8;
    }
}
