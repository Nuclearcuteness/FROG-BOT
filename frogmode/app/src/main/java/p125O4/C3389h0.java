package p125O4;

import com.anilili.data.model.SkipTimes;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p050F6.C1157z;
import p091K4.C2294V9;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: O4.h0 */
/* loaded from: classes3.dex */
public final class C3389h0 {
    public static final C3384g0 Companion = new C3384g0();

    /* renamed from: v */
    public static final InterfaceC0908g[] f12231v;

    /* renamed from: a */
    public final int f12232a;

    /* renamed from: b */
    public final String f12233b;

    /* renamed from: c */
    public final String f12234c;

    /* renamed from: d */
    public final String f12235d;

    /* renamed from: e */
    public final boolean f12236e;

    /* renamed from: f */
    public final String f12237f;

    /* renamed from: g */
    public final String f12238g;

    /* renamed from: h */
    public final String f12239h;

    /* renamed from: i */
    public final Integer f12240i;

    /* renamed from: j */
    public final String f12241j;

    /* renamed from: k */
    public final boolean f12242k;

    /* renamed from: l */
    public final String f12243l;

    /* renamed from: m */
    public final Map f12244m;

    /* renamed from: n */
    public final String f12245n;

    /* renamed from: o */
    public final List f12246o;

    /* renamed from: p */
    public final String f12247p;

    /* renamed from: q */
    public final String f12248q;

    /* renamed from: r */
    public final String f12249r;

    /* renamed from: s */
    public final List f12250s;

    /* renamed from: t */
    public final int f12251t;

    /* renamed from: u */
    public final SkipTimes f12252u;

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        f12231v = new InterfaceC0908g[]{null, null, null, null, null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(enumC0909h, new C2294V9(12)), null, AbstractC12295c.m19506A(enumC0909h, new C2294V9(13)), null, null, null, AbstractC12295c.m19506A(enumC0909h, new C2294V9(14)), null, null};
    }

    public /* synthetic */ C3389h0(int i8, int i9, String str, String str2, String str3, boolean z8, String str4, String str5, String str6, Integer num, String str7, boolean z9, String str8, Map map, String str9, List list, String str10, String str11, String str12, List list2, int i10, SkipTimes skipTimes) {
        if (199 != (i8 & 199)) {
            AbstractC11572P.m18854e(i8, 199, C3379f0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f12232a = i9;
        this.f12233b = str;
        this.f12234c = str2;
        if ((i8 & 8) == 0) {
            this.f12235d = null;
        } else {
            this.f12235d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f12236e = false;
        } else {
            this.f12236e = z8;
        }
        if ((i8 & 32) == 0) {
            this.f12237f = null;
        } else {
            this.f12237f = str4;
        }
        this.f12238g = str5;
        this.f12239h = str6;
        if ((i8 & 256) == 0) {
            this.f12240i = null;
        } else {
            this.f12240i = num;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.f12241j = null;
        } else {
            this.f12241j = str7;
        }
        if ((i8 & 1024) == 0) {
            this.f12242k = false;
        } else {
            this.f12242k = z9;
        }
        if ((i8 & 2048) == 0) {
            this.f12243l = null;
        } else {
            this.f12243l = str8;
        }
        this.f12244m = (i8 & 4096) == 0 ? C1119A.f3913m : map;
        if ((i8 & 8192) == 0) {
            this.f12245n = null;
        } else {
            this.f12245n = str9;
        }
        int i11 = i8 & 16384;
        C1157z c1157z = C1157z.f3959m;
        if (i11 == 0) {
            this.f12246o = c1157z;
        } else {
            this.f12246o = list;
        }
        if ((32768 & i8) == 0) {
            this.f12247p = null;
        } else {
            this.f12247p = str10;
        }
        if ((65536 & i8) == 0) {
            this.f12248q = null;
        } else {
            this.f12248q = str11;
        }
        if ((131072 & i8) == 0) {
            this.f12249r = null;
        } else {
            this.f12249r = str12;
        }
        if ((262144 & i8) == 0) {
            this.f12250s = c1157z;
        } else {
            this.f12250s = list2;
        }
        if ((524288 & i8) == 0) {
            this.f12251t = 0;
        } else {
            this.f12251t = i10;
        }
        if ((i8 & 1048576) == 0) {
            this.f12252u = null;
        } else {
            this.f12252u = skipTimes;
        }
    }

    /* renamed from: a */
    public static C3389h0 m6073a(C3389h0 c3389h0, String str, ArrayList arrayList, String str2, String str3, String str4, int i8) {
        int i9 = c3389h0.f12232a;
        String str5 = c3389h0.f12233b;
        String str6 = c3389h0.f12234c;
        String str7 = c3389h0.f12235d;
        boolean z8 = c3389h0.f12236e;
        String str8 = c3389h0.f12237f;
        String str9 = c3389h0.f12238g;
        String str10 = c3389h0.f12239h;
        Integer num = c3389h0.f12240i;
        String str11 = c3389h0.f12241j;
        boolean z9 = c3389h0.f12242k;
        String str12 = c3389h0.f12243l;
        Map map = c3389h0.f12244m;
        String str13 = (i8 & 8192) != 0 ? c3389h0.f12245n : str;
        List list = (i8 & 16384) != 0 ? c3389h0.f12246o : arrayList;
        String str14 = (i8 & 65536) != 0 ? c3389h0.f12248q : str3;
        String str15 = (i8 & 131072) != 0 ? c3389h0.f12249r : str4;
        List list2 = c3389h0.f12250s;
        int i10 = c3389h0.f12251t;
        SkipTimes skipTimes = c3389h0.f12252u;
        c3389h0.getClass();
        AbstractC5444k.m9028h(str5, "seriesTitle");
        AbstractC5444k.m9028h(str6, "episodeNumber");
        AbstractC5444k.m9028h(str9, "provider");
        AbstractC5444k.m9028h(str10, "category");
        AbstractC5444k.m9028h(map, "headers");
        AbstractC5444k.m9028h(list, "subtitles");
        AbstractC5444k.m9028h(list2, "attemptedProviders");
        return new C3389h0(i9, str5, str6, str7, z8, str8, str9, str10, num, str11, z9, str12, map, str13, list, str2, str14, str15, list2, i10, skipTimes);
    }

    /* renamed from: b */
    public final int m6074b() {
        return this.f12232a;
    }

    /* renamed from: c */
    public final String m6075c() {
        return this.f12237f;
    }

    /* renamed from: d */
    public final List m6076d() {
        return this.f12250s;
    }

    /* renamed from: e */
    public final String m6077e() {
        return this.f12239h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3389h0)) {
            return false;
        }
        C3389h0 c3389h0 = (C3389h0) obj;
        return this.f12232a == c3389h0.f12232a && AbstractC5444k.m9023c(this.f12233b, c3389h0.f12233b) && AbstractC5444k.m9023c(this.f12234c, c3389h0.f12234c) && AbstractC5444k.m9023c(this.f12235d, c3389h0.f12235d) && this.f12236e == c3389h0.f12236e && AbstractC5444k.m9023c(this.f12237f, c3389h0.f12237f) && AbstractC5444k.m9023c(this.f12238g, c3389h0.f12238g) && AbstractC5444k.m9023c(this.f12239h, c3389h0.f12239h) && AbstractC5444k.m9023c(this.f12240i, c3389h0.f12240i) && AbstractC5444k.m9023c(this.f12241j, c3389h0.f12241j) && this.f12242k == c3389h0.f12242k && AbstractC5444k.m9023c(this.f12243l, c3389h0.f12243l) && AbstractC5444k.m9023c(this.f12244m, c3389h0.f12244m) && AbstractC5444k.m9023c(this.f12245n, c3389h0.f12245n) && AbstractC5444k.m9023c(this.f12246o, c3389h0.f12246o) && AbstractC5444k.m9023c(this.f12247p, c3389h0.f12247p) && AbstractC5444k.m9023c(this.f12248q, c3389h0.f12248q) && AbstractC5444k.m9023c(this.f12249r, c3389h0.f12249r) && AbstractC5444k.m9023c(this.f12250s, c3389h0.f12250s) && this.f12251t == c3389h0.f12251t && AbstractC5444k.m9023c(this.f12252u, c3389h0.f12252u);
    }

    /* renamed from: f */
    public final String m6078f() {
        return this.f12234c;
    }

    /* renamed from: g */
    public final String m6079g() {
        return this.f12235d;
    }

    /* renamed from: h */
    public final int m6080h() {
        return this.f12251t;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.f12232a * 31, 31, this.f12233b), 31, this.f12234c);
        String str = this.f12235d;
        int hashCode = (((m503d + (str == null ? 0 : str.hashCode())) * 31) + (this.f12236e ? 1231 : 1237)) * 31;
        String str2 = this.f12237f;
        int m503d2 = AbstractC0203L.m503d(AbstractC0203L.m503d((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f12238g), 31, this.f12239h);
        Integer num = this.f12240i;
        int hashCode2 = (m503d2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.f12241j;
        int hashCode3 = (((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.f12242k ? 1231 : 1237)) * 31;
        String str4 = this.f12243l;
        int hashCode4 = (this.f12244m.hashCode() + ((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        String str5 = this.f12245n;
        int m16462p = AbstractC10303E.m16462p((hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f12246o);
        String str6 = this.f12247p;
        int hashCode5 = (m16462p + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f12248q;
        int hashCode6 = (hashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f12249r;
        int m16462p2 = (AbstractC10303E.m16462p((hashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.f12250s) + this.f12251t) * 31;
        SkipTimes skipTimes = this.f12252u;
        return m16462p2 + (skipTimes != null ? skipTimes.hashCode() : 0);
    }

    /* renamed from: i */
    public final Map m6081i() {
        return this.f12244m;
    }

    /* renamed from: j */
    public final String m6082j() {
        return this.f12245n;
    }

    /* renamed from: k */
    public final String m6083k() {
        return this.f12238g;
    }

    /* renamed from: l */
    public final String m6084l() {
        return this.f12247p;
    }

    /* renamed from: m */
    public final String m6085m() {
        return this.f12243l;
    }

    /* renamed from: n */
    public final String m6086n() {
        return this.f12233b;
    }

    /* renamed from: o */
    public final List m6087o() {
        return this.f12246o;
    }

    public final String toString() {
        return "EpisodeDownloadMetadata(anilistId=" + this.f12232a + ", seriesTitle=" + this.f12233b + ", episodeNumber=" + this.f12234c + ", episodeTitle=" + this.f12235d + ", filler=" + this.f12236e + ", artworkUrl=" + this.f12237f + ", provider=" + this.f12238g + ", category=" + this.f12239h + ", frogHead=" + this.f12240i + ", variant=" + this.f12241j + ", hardSubsOnly=" + this.f12242k + ", referer=" + this.f12243l + ", headers=" + this.f12244m + ", playlistKey=" + this.f12245n + ", subtitles=" + this.f12246o + ", quality=" + this.f12247p + ", streamType=" + this.f12248q + ", requestedQuality=" + this.f12249r + ", attemptedProviders=" + this.f12250s + ", freshResolves=" + this.f12251t + ", skip=" + this.f12252u + ")";
    }

    public C3389h0(int i8, String str, String str2, String str3, boolean z8, String str4, String str5, String str6, Integer num, String str7, boolean z9, String str8, Map map, String str9, List list, String str10, String str11, String str12, List list2, int i9, SkipTimes skipTimes) {
        AbstractC5444k.m9028h(str, "seriesTitle");
        AbstractC5444k.m9028h(str2, "episodeNumber");
        AbstractC5444k.m9028h(str5, "provider");
        AbstractC5444k.m9028h(str6, "category");
        AbstractC5444k.m9028h(map, "headers");
        AbstractC5444k.m9028h(list2, "attemptedProviders");
        this.f12232a = i8;
        this.f12233b = str;
        this.f12234c = str2;
        this.f12235d = str3;
        this.f12236e = z8;
        this.f12237f = str4;
        this.f12238g = str5;
        this.f12239h = str6;
        this.f12240i = num;
        this.f12241j = str7;
        this.f12242k = z9;
        this.f12243l = str8;
        this.f12244m = map;
        this.f12245n = str9;
        this.f12246o = list;
        this.f12247p = str10;
        this.f12248q = str11;
        this.f12249r = str12;
        this.f12250s = list2;
        this.f12251t = i9;
        this.f12252u = skipTimes;
    }

    public /* synthetic */ C3389h0(int i8, String str, String str2, String str3, boolean z8, String str4, String str5, String str6, Integer num, String str7, boolean z9, String str8, Map map, ArrayList arrayList, List list, int i9, SkipTimes skipTimes, int i10) {
        this(i8, str, str2, str3, z8, str4, str5, str6, (i10 & 256) != 0 ? null : num, str7, (i10 & 1024) != 0 ? false : z9, str8, map, null, arrayList, null, null, null, (262144 & i10) != 0 ? C1157z.f3959m : list, (i10 & 524288) != 0 ? 0 : i9, skipTimes);
    }
}
