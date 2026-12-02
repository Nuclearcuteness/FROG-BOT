package p031D4;

import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: D4.Y */
/* loaded from: classes3.dex */
public final class C0610Y {

    /* renamed from: a */
    public final String f2163a;

    /* renamed from: b */
    public final String f2164b;

    /* renamed from: c */
    public final String f2165c;

    /* renamed from: d */
    public final Integer f2166d;

    /* renamed from: e */
    public final String f2167e;

    /* renamed from: f */
    public final int f2168f;

    /* renamed from: g */
    public final long f2169g;

    /* renamed from: h */
    public final long f2170h;

    /* renamed from: i */
    public final boolean f2171i;

    public C0610Y(String str, String str2, String str3, Integer num, String str4, int i8, long j8, long j9, boolean z8) {
        AbstractC5444k.m9028h(str, "seriesTitle");
        this.f2163a = str;
        this.f2164b = str2;
        this.f2165c = str3;
        this.f2166d = num;
        this.f2167e = str4;
        this.f2168f = i8;
        this.f2169g = j8;
        this.f2170h = j9;
        this.f2171i = z8;
    }

    /* renamed from: a */
    public static C0610Y m1462a(C0610Y c0610y, boolean z8) {
        String str = c0610y.f2163a;
        AbstractC5444k.m9028h(str, "seriesTitle");
        return new C0610Y(str, c0610y.f2164b, c0610y.f2165c, c0610y.f2166d, c0610y.f2167e, c0610y.f2168f, c0610y.f2169g, c0610y.f2170h, z8);
    }

    /* renamed from: b */
    public final String m1463b() {
        return this.f2167e;
    }

    /* renamed from: c */
    public final String m1464c() {
        return this.f2168f + "/" + this.f2163a + "/" + this.f2164b + "/" + this.f2165c + "/" + this.f2171i;
    }

    /* renamed from: d */
    public final String m1465d() {
        return this.f2164b;
    }

    /* renamed from: e */
    public final boolean m1466e() {
        return this.f2171i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0610Y)) {
            return false;
        }
        C0610Y c0610y = (C0610Y) obj;
        return AbstractC5444k.m9023c(this.f2163a, c0610y.f2163a) && AbstractC5444k.m9023c(this.f2164b, c0610y.f2164b) && AbstractC5444k.m9023c(this.f2165c, c0610y.f2165c) && AbstractC5444k.m9023c(this.f2166d, c0610y.f2166d) && AbstractC5444k.m9023c(this.f2167e, c0610y.f2167e) && this.f2168f == c0610y.f2168f && this.f2169g == c0610y.f2169g && this.f2170h == c0610y.f2170h && this.f2171i == c0610y.f2171i;
    }

    /* renamed from: f */
    public final long m1467f() {
        return this.f2169g;
    }

    public final int hashCode() {
        int hashCode = this.f2163a.hashCode() * 31;
        String str = this.f2164b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f2165c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f2166d;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.f2167e;
        int hashCode5 = (((hashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f2168f) * 31;
        long j8 = this.f2169g;
        int i8 = (hashCode5 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f2170h;
        return ((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f2171i ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscordWatching(seriesTitle=");
        sb.append(this.f2163a);
        sb.append(", episodeNumber=");
        sb.append(this.f2164b);
        sb.append(", episodeTitle=");
        sb.append(this.f2165c);
        sb.append(", totalEpisodes=");
        sb.append(this.f2166d);
        sb.append(", artworkUrl=");
        sb.append(this.f2167e);
        sb.append(", anilistId=");
        sb.append(this.f2168f);
        sb.append(", positionMs=");
        sb.append(this.f2169g);
        sb.append(", durationMs=");
        sb.append(this.f2170h);
        sb.append(", paused=");
        return AbstractC7166j.m12520n(")", sb, this.f2171i);
    }
}
