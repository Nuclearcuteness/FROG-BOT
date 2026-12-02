package p228a5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: a5.O0 */
/* loaded from: classes3.dex */
public final class C5949O0 {

    /* renamed from: a */
    public final int f23535a;

    /* renamed from: b */
    public final String f23536b;

    /* renamed from: c */
    public final String f23537c;

    /* renamed from: d */
    public final String f23538d;

    /* renamed from: e */
    public final String f23539e;

    /* renamed from: f */
    public final String f23540f;

    /* renamed from: g */
    public final Double f23541g;

    /* renamed from: h */
    public final Integer f23542h;

    /* renamed from: i */
    public final Integer f23543i;

    /* renamed from: j */
    public final Integer f23544j;

    /* renamed from: k */
    public final long f23545k;

    /* renamed from: l */
    public final Integer f23546l;

    /* renamed from: m */
    public final Long f23547m;

    public C5949O0(int i8, String str, String str2, String str3, String str4, String str5, Double d8, Integer num, Integer num2, Integer num3, long j8, Integer num4, Long l8) {
        AbstractC5444k.m9028h(str, "title");
        this.f23535a = i8;
        this.f23536b = str;
        this.f23537c = str2;
        this.f23538d = str3;
        this.f23539e = str4;
        this.f23540f = str5;
        this.f23541g = d8;
        this.f23542h = num;
        this.f23543i = num2;
        this.f23544j = num3;
        this.f23545k = j8;
        this.f23546l = num4;
        this.f23547m = l8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5949O0)) {
            return false;
        }
        C5949O0 c5949o0 = (C5949O0) obj;
        return this.f23535a == c5949o0.f23535a && AbstractC5444k.m9023c(this.f23536b, c5949o0.f23536b) && AbstractC5444k.m9023c(this.f23537c, c5949o0.f23537c) && AbstractC5444k.m9023c(this.f23538d, c5949o0.f23538d) && AbstractC5444k.m9023c(this.f23539e, c5949o0.f23539e) && AbstractC5444k.m9023c(this.f23540f, c5949o0.f23540f) && AbstractC5444k.m9023c(this.f23541g, c5949o0.f23541g) && AbstractC5444k.m9023c(this.f23542h, c5949o0.f23542h) && AbstractC5444k.m9023c(this.f23543i, c5949o0.f23543i) && AbstractC5444k.m9023c(this.f23544j, c5949o0.f23544j) && this.f23545k == c5949o0.f23545k && AbstractC5444k.m9023c(this.f23546l, c5949o0.f23546l) && AbstractC5444k.m9023c(this.f23547m, c5949o0.f23547m);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f23535a * 31, 31, this.f23536b);
        String str = this.f23537c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f23538d;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f23539e;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f23540f;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d8 = this.f23541g;
        int hashCode5 = (hashCode4 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Integer num = this.f23542h;
        int hashCode6 = (hashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f23543i;
        int hashCode7 = (hashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f23544j;
        int hashCode8 = num3 == null ? 0 : num3.hashCode();
        long j8 = this.f23545k;
        int i8 = (((hashCode7 + hashCode8) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Integer num4 = this.f23546l;
        int hashCode9 = (i8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l8 = this.f23547m;
        return hashCode9 + (l8 != null ? l8.hashCode() : 0);
    }

    public final String toString() {
        return "SavedAnimeCardData(id=" + this.f23535a + ", title=" + this.f23536b + ", cover=" + this.f23537c + ", format=" + this.f23538d + ", airingStatus=" + this.f23539e + ", status=" + this.f23540f + ", userScore=" + this.f23541g + ", averageScore=" + this.f23542h + ", progress=" + this.f23543i + ", totalEpisodes=" + this.f23544j + ", updatedAt=" + this.f23545k + ", nextEpisodeNumber=" + this.f23546l + ", nextEpisodeAiringAt=" + this.f23547m + ")";
    }
}
