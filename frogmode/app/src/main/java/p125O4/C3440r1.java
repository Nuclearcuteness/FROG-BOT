package p125O4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: O4.r1 */
/* loaded from: classes3.dex */
public final class C3440r1 {
    public static final C3435q1 Companion = new C3435q1();

    /* renamed from: a */
    public final int f12426a;

    /* renamed from: b */
    public final double f12427b;

    /* renamed from: c */
    public final long f12428c;

    /* renamed from: d */
    public final Integer f12429d;

    /* renamed from: e */
    public final Double f12430e;

    /* renamed from: f */
    public final String f12431f;

    public /* synthetic */ C3440r1(int i8, int i9, double d8, long j8, Integer num, Double d9, String str) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C3430p1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f12426a = i9;
        this.f12427b = d8;
        if ((i8 & 4) == 0) {
            this.f12428c = 0L;
        } else {
            this.f12428c = j8;
        }
        if ((i8 & 8) == 0) {
            this.f12429d = null;
        } else {
            this.f12429d = num;
        }
        if ((i8 & 16) == 0) {
            this.f12430e = null;
        } else {
            this.f12430e = d9;
        }
        if ((i8 & 32) == 0) {
            this.f12431f = null;
        } else {
            this.f12431f = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3440r1)) {
            return false;
        }
        C3440r1 c3440r1 = (C3440r1) obj;
        return this.f12426a == c3440r1.f12426a && Double.compare(this.f12427b, c3440r1.f12427b) == 0 && this.f12428c == c3440r1.f12428c && AbstractC5444k.m9023c(this.f12429d, c3440r1.f12429d) && AbstractC5444k.m9023c(this.f12430e, c3440r1.f12430e) && AbstractC5444k.m9023c(this.f12431f, c3440r1.f12431f);
    }

    public final int hashCode() {
        int i8 = this.f12426a * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f12427b);
        int i9 = (i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31;
        long j8 = this.f12428c;
        int i10 = (i9 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Integer num = this.f12429d;
        int hashCode = (i10 + (num == null ? 0 : num.hashCode())) * 31;
        Double d8 = this.f12430e;
        int hashCode2 = (hashCode + (d8 == null ? 0 : d8.hashCode())) * 31;
        String str = this.f12431f;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExternalPlaybackSession(anilistId=");
        sb.append(this.f12426a);
        sb.append(", episodeNumber=");
        sb.append(this.f12427b);
        sb.append(", durationMsHint=");
        sb.append(this.f12428c);
        sb.append(", totalEpisodes=");
        sb.append(this.f12429d);
        sb.append(", nextEpisode=");
        sb.append(this.f12430e);
        sb.append(", nextEpisodeTitle=");
        return AbstractC5147m.m8448s(sb, this.f12431f, ")");
    }

    public C3440r1(int i8, double d8, long j8, Integer num, Double d9, String str) {
        this.f12426a = i8;
        this.f12427b = d8;
        this.f12428c = j8;
        this.f12429d = num;
        this.f12430e = d9;
        this.f12431f = str;
    }
}
