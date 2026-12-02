package p039E4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: E4.k0 */
/* loaded from: classes3.dex */
public final class C0844k0 {
    public static final C0842j0 Companion = new C0842j0();

    /* renamed from: a */
    public final int f3009a;

    /* renamed from: b */
    public final String f3010b;

    /* renamed from: c */
    public final String f3011c;

    /* renamed from: d */
    public final String f3012d;

    /* renamed from: e */
    public final Integer f3013e;

    /* renamed from: f */
    public final Integer f3014f;

    /* renamed from: g */
    public final long f3015g;

    public /* synthetic */ C0844k0(int i8, int i9, String str, String str2, String str3, Integer num, Integer num2, long j8) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C0840i0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3009a = i9;
        this.f3010b = str;
        this.f3011c = str2;
        if ((i8 & 8) == 0) {
            this.f3012d = null;
        } else {
            this.f3012d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f3013e = null;
        } else {
            this.f3013e = num;
        }
        if ((i8 & 32) == 0) {
            this.f3014f = null;
        } else {
            this.f3014f = num2;
        }
        if ((i8 & 64) == 0) {
            this.f3015g = 0L;
        } else {
            this.f3015g = j8;
        }
    }

    /* renamed from: a */
    public final int m1900a() {
        return this.f3009a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0844k0)) {
            return false;
        }
        C0844k0 c0844k0 = (C0844k0) obj;
        return this.f3009a == c0844k0.f3009a && AbstractC5444k.m9023c(this.f3010b, c0844k0.f3010b) && AbstractC5444k.m9023c(this.f3011c, c0844k0.f3011c) && AbstractC5444k.m9023c(this.f3012d, c0844k0.f3012d) && AbstractC5444k.m9023c(this.f3013e, c0844k0.f3013e) && AbstractC5444k.m9023c(this.f3014f, c0844k0.f3014f) && this.f3015g == c0844k0.f3015g;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f3009a * 31, 31, this.f3010b);
        String str = this.f3011c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3012d;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f3013e;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f3014f;
        int hashCode4 = (hashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31;
        long j8 = this.f3015g;
        return hashCode4 + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchedEntry(anilistId=");
        sb.append(this.f3009a);
        sb.append(", title=");
        sb.append(this.f3010b);
        sb.append(", cover=");
        sb.append(this.f3011c);
        sb.append(", format=");
        sb.append(this.f3012d);
        sb.append(", averageScore=");
        sb.append(this.f3013e);
        sb.append(", episodes=");
        sb.append(this.f3014f);
        sb.append(", watchedAt=");
        return AbstractC4069E1.m7230p(this.f3015g, ")", sb);
    }

    public /* synthetic */ C0844k0(int i8, String str, String str2, String str3, Integer num, Integer num2) {
        this(i8, str, str2, str3, num, num2, 0L);
    }

    public C0844k0(int i8, String str, String str2, String str3, Integer num, Integer num2, long j8) {
        AbstractC5444k.m9028h(str, "title");
        this.f3009a = i8;
        this.f3010b = str;
        this.f3011c = str2;
        this.f3012d = str3;
        this.f3013e = num;
        this.f3014f = num2;
        this.f3015g = j8;
    }
}
