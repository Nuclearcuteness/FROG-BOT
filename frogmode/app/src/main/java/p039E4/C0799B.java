package p039E4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p050F6.C1120B;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p395t2.AbstractC10980c;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: E4.B */
/* loaded from: classes.dex */
public final class C0799B {
    public static final C0798A Companion = new C0798A();

    /* renamed from: n */
    public static final InterfaceC0908g[] f2860n;

    /* renamed from: a */
    public final int f2861a;

    /* renamed from: b */
    public final String f2862b;

    /* renamed from: c */
    public final String f2863c;

    /* renamed from: d */
    public final double f2864d;

    /* renamed from: e */
    public final String f2865e;

    /* renamed from: f */
    public final String f2866f;

    /* renamed from: g */
    public final String f2867g;

    /* renamed from: h */
    public final long f2868h;

    /* renamed from: i */
    public final long f2869i;

    /* renamed from: j */
    public final long f2870j;

    /* renamed from: k */
    public final Set f2871k;

    /* renamed from: l */
    public final boolean f2872l;

    /* renamed from: m */
    public final Map f2873m;

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        f2860n = new InterfaceC0908g[]{null, null, null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(enumC0909h, new C0863y(0)), null, AbstractC12295c.m19506A(enumC0909h, new C0863y(1))};
    }

    public /* synthetic */ C0799B(int i8, int i9, String str, String str2, double d8, String str3, String str4, String str5, long j8, long j9, long j10, Set set, boolean z8, Map map) {
        if (111 != (i8 & 111)) {
            AbstractC11572P.m18854e(i8, 111, C0864z.INSTANCE.getDescriptor());
            throw null;
        }
        this.f2861a = i9;
        this.f2862b = str;
        this.f2863c = str2;
        this.f2864d = d8;
        if ((i8 & 16) == 0) {
            this.f2865e = null;
        } else {
            this.f2865e = str3;
        }
        this.f2866f = str4;
        this.f2867g = str5;
        if ((i8 & 128) == 0) {
            this.f2868h = 0L;
        } else {
            this.f2868h = j8;
        }
        if ((i8 & 256) == 0) {
            this.f2869i = 0L;
        } else {
            this.f2869i = j9;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.f2870j = 0L;
        } else {
            this.f2870j = j10;
        }
        this.f2871k = (i8 & 1024) == 0 ? C1120B.f3914m : set;
        this.f2872l = (i8 & 2048) == 0 ? false : z8;
        this.f2873m = (i8 & 4096) == 0 ? C1119A.f3913m : map;
    }

    /* renamed from: a */
    public static C0799B m1832a(C0799B c0799b, double d8, String str, long j8, long j9, long j10, Set set, Map map, int i8) {
        double d9 = (i8 & 8) != 0 ? c0799b.f2864d : d8;
        String str2 = (i8 & 16) != 0 ? c0799b.f2865e : str;
        long j11 = (i8 & 128) != 0 ? c0799b.f2868h : j8;
        long j12 = (i8 & 256) != 0 ? c0799b.f2869i : j9;
        long j13 = (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c0799b.f2870j : j10;
        Set set2 = (i8 & 1024) != 0 ? c0799b.f2871k : set;
        boolean z8 = (i8 & 2048) != 0 ? c0799b.f2872l : false;
        Map map2 = (i8 & 4096) != 0 ? c0799b.f2873m : map;
        String str3 = c0799b.f2862b;
        AbstractC5444k.m9028h(str3, "title");
        String str4 = c0799b.f2866f;
        AbstractC5444k.m9028h(str4, "provider");
        String str5 = c0799b.f2867g;
        AbstractC5444k.m9028h(str5, "category");
        AbstractC5444k.m9028h(set2, "watchedEpisodes");
        AbstractC5444k.m9028h(map2, "resumePoints");
        return new C0799B(c0799b.f2861a, str3, c0799b.f2863c, d9, str2, str4, str5, j11, j12, j13, set2, z8, map2);
    }

    /* renamed from: b */
    public final int m1833b() {
        return this.f2861a;
    }

    /* renamed from: c */
    public final float m1834c() {
        long j8 = this.f2869i;
        if (j8 > 0) {
            return AbstractC3487a.m6300D(this.f2868h / j8, 0.0f, 1.0f);
        }
        return 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0799B)) {
            return false;
        }
        C0799B c0799b = (C0799B) obj;
        return this.f2861a == c0799b.f2861a && AbstractC5444k.m9023c(this.f2862b, c0799b.f2862b) && AbstractC5444k.m9023c(this.f2863c, c0799b.f2863c) && Double.compare(this.f2864d, c0799b.f2864d) == 0 && AbstractC5444k.m9023c(this.f2865e, c0799b.f2865e) && AbstractC5444k.m9023c(this.f2866f, c0799b.f2866f) && AbstractC5444k.m9023c(this.f2867g, c0799b.f2867g) && this.f2868h == c0799b.f2868h && this.f2869i == c0799b.f2869i && this.f2870j == c0799b.f2870j && AbstractC5444k.m9023c(this.f2871k, c0799b.f2871k) && this.f2872l == c0799b.f2872l && AbstractC5444k.m9023c(this.f2873m, c0799b.f2873m);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f2861a * 31, 31, this.f2862b);
        String str = this.f2863c;
        int m17927i = (AbstractC10980c.m17927i(this.f2864d) + ((m503d + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f2865e;
        return this.f2873m.hashCode() + ((AbstractC10980c.m17930l(this.f2872l) + ((this.f2871k.hashCode() + ((AbstractC7166j.m12518l(this.f2870j) + ((AbstractC7166j.m12518l(this.f2869i) + ((AbstractC7166j.m12518l(this.f2868h) + AbstractC0203L.m503d(AbstractC0203L.m503d((m17927i + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f2866f), 31, this.f2867g)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "HistoryEntry(anilistId=" + this.f2861a + ", title=" + this.f2862b + ", cover=" + this.f2863c + ", episodeNumber=" + this.f2864d + ", episodeTitle=" + this.f2865e + ", provider=" + this.f2866f + ", category=" + this.f2867g + ", positionMs=" + this.f2868h + ", durationMs=" + this.f2869i + ", updatedAt=" + this.f2870j + ", watchedEpisodes=" + this.f2871k + ", fromRemote=" + this.f2872l + ", resumePoints=" + this.f2873m + ")";
    }

    public C0799B(int i8, String str, String str2, double d8, String str3, String str4, String str5, long j8, long j9, long j10, Set set, boolean z8, Map map) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str4, "provider");
        AbstractC5444k.m9028h(str5, "category");
        AbstractC5444k.m9028h(set, "watchedEpisodes");
        AbstractC5444k.m9028h(map, "resumePoints");
        this.f2861a = i8;
        this.f2862b = str;
        this.f2863c = str2;
        this.f2864d = d8;
        this.f2865e = str3;
        this.f2866f = str4;
        this.f2867g = str5;
        this.f2868h = j8;
        this.f2869i = j9;
        this.f2870j = j10;
        this.f2871k = set;
        this.f2872l = z8;
        this.f2873m = map;
    }

    public /* synthetic */ C0799B(int i8, String str, String str2, double d8, String str3, String str4, String str5, long j8, long j9, long j10, Set set, Map map, int i9) {
        this(i8, str, str2, d8, (i9 & 16) != 0 ? null : str3, str4, str5, (i9 & 128) != 0 ? 0L : j8, (i9 & 256) != 0 ? 0L : j9, (i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? 0L : j10, (i9 & 1024) != 0 ? C1120B.f3914m : set, (i9 & 2048) == 0, (i9 & 4096) != 0 ? C1119A.f3913m : map);
    }
}
