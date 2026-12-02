package p125O4;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.SourceVariant;
import java.util.Set;
import p008B.AbstractC0203L;
import p050F6.C1120B;
import p100L4.EnumC2935s;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: O4.d2 */
/* loaded from: classes3.dex */
public final class C3371d2 {

    /* renamed from: a */
    public final int f12153a;

    /* renamed from: b */
    public final String f12154b;

    /* renamed from: c */
    public final String f12155c;

    /* renamed from: d */
    public final Category f12156d;

    /* renamed from: e */
    public final String f12157e;

    /* renamed from: f */
    public final SourceVariant f12158f;

    /* renamed from: g */
    public final EpisodeItem f12159g;

    /* renamed from: h */
    public final EpisodesResult f12160h;

    /* renamed from: i */
    public final EnumC2935s f12161i;

    /* renamed from: j */
    public final boolean f12162j;

    /* renamed from: k */
    public final boolean f12163k;

    /* renamed from: l */
    public final boolean f12164l;

    /* renamed from: m */
    public final Set f12165m;

    /* renamed from: n */
    public final int f12166n;

    /* renamed from: o */
    public final InterfaceC5040a f12167o;

    /* renamed from: p */
    public final InterfaceC5042c f12168p;

    public C3371d2(int i8, String str, String str2, Category category, String str3, SourceVariant sourceVariant, EpisodeItem episodeItem, EpisodesResult episodesResult, EnumC2935s enumC2935s, boolean z8, boolean z9, boolean z10, Set set, int i9, C3466y c3466y, InterfaceC5042c interfaceC5042c, int i10) {
        boolean z11 = (i10 & 2048) != 0 ? false : z10;
        Set set2 = (i10 & 4096) != 0 ? C1120B.f3914m : set;
        int i11 = (i10 & 8192) == 0 ? i9 : 0;
        C3466y c3466y2 = (i10 & 16384) != 0 ? null : c3466y;
        InterfaceC5042c interfaceC5042c2 = (i10 & 32768) == 0 ? interfaceC5042c : null;
        AbstractC5444k.m9028h(str, "seriesTitle");
        AbstractC5444k.m9028h(category, "category");
        AbstractC5444k.m9028h(str3, "preferredProvider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        AbstractC5444k.m9028h(episodeItem, "episode");
        AbstractC5444k.m9028h(episodesResult, "catalog");
        AbstractC5444k.m9028h(enumC2935s, "quality");
        this.f12153a = i8;
        this.f12154b = str;
        this.f12155c = str2;
        this.f12156d = category;
        this.f12157e = str3;
        this.f12158f = sourceVariant;
        this.f12159g = episodeItem;
        this.f12160h = episodesResult;
        this.f12161i = enumC2935s;
        this.f12162j = z8;
        this.f12163k = z9;
        this.f12164l = z11;
        this.f12165m = set2;
        this.f12166n = i11;
        this.f12167o = c3466y2;
        this.f12168p = interfaceC5042c2;
    }

    /* renamed from: a */
    public final int m6024a() {
        return this.f12153a;
    }

    /* renamed from: b */
    public final String m6025b() {
        return this.f12155c;
    }

    /* renamed from: c */
    public final InterfaceC5040a m6026c() {
        return this.f12167o;
    }

    /* renamed from: d */
    public final EpisodesResult m6027d() {
        return this.f12160h;
    }

    /* renamed from: e */
    public final Category m6028e() {
        return this.f12156d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3371d2)) {
            return false;
        }
        C3371d2 c3371d2 = (C3371d2) obj;
        return this.f12153a == c3371d2.f12153a && AbstractC5444k.m9023c(this.f12154b, c3371d2.f12154b) && AbstractC5444k.m9023c(this.f12155c, c3371d2.f12155c) && this.f12156d == c3371d2.f12156d && AbstractC5444k.m9023c(this.f12157e, c3371d2.f12157e) && this.f12158f == c3371d2.f12158f && AbstractC5444k.m9023c(this.f12159g, c3371d2.f12159g) && AbstractC5444k.m9023c(this.f12160h, c3371d2.f12160h) && this.f12161i == c3371d2.f12161i && this.f12162j == c3371d2.f12162j && this.f12163k == c3371d2.f12163k && this.f12164l == c3371d2.f12164l && this.f12165m.equals(c3371d2.f12165m) && this.f12166n == c3371d2.f12166n && AbstractC5444k.m9023c(this.f12167o, c3371d2.f12167o) && AbstractC5444k.m9023c(this.f12168p, c3371d2.f12168p);
    }

    /* renamed from: f */
    public final boolean m6029f() {
        return this.f12162j;
    }

    /* renamed from: g */
    public final String m6030g() {
        C3467y0 c3467y0 = C3467y0.f12539a;
        return C3467y0.m6264o(this.f12156d.getApi(), this.f12153a, this.f12159g.getDisplayNumber());
    }

    /* renamed from: h */
    public final EpisodeItem m6031h() {
        return this.f12159g;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f12153a * 31, 31, this.f12154b);
        String str = this.f12155c;
        int hashCode = (((this.f12165m.hashCode() + ((((((((this.f12161i.hashCode() + ((this.f12160h.hashCode() + ((this.f12159g.hashCode() + ((this.f12158f.hashCode() + AbstractC0203L.m503d((this.f12156d.hashCode() + ((m503d + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.f12157e)) * 31)) * 31)) * 31)) * 31) + (this.f12162j ? 1231 : 1237)) * 31) + (this.f12163k ? 1231 : 1237)) * 31) + (this.f12164l ? 1231 : 1237)) * 31)) * 31) + this.f12166n) * 31;
        InterfaceC5040a interfaceC5040a = this.f12167o;
        int hashCode2 = (hashCode + (interfaceC5040a == null ? 0 : interfaceC5040a.hashCode())) * 31;
        InterfaceC5042c interfaceC5042c = this.f12168p;
        return hashCode2 + (interfaceC5042c != null ? interfaceC5042c.hashCode() : 0);
    }

    /* renamed from: i */
    public final Set m6032i() {
        return this.f12165m;
    }

    /* renamed from: j */
    public final int m6033j() {
        return this.f12166n;
    }

    /* renamed from: k */
    public final boolean m6034k() {
        return this.f12163k;
    }

    /* renamed from: l */
    public final boolean m6035l() {
        return this.f12164l;
    }

    /* renamed from: m */
    public final InterfaceC5042c m6036m() {
        return this.f12168p;
    }

    /* renamed from: n */
    public final String m6037n() {
        return this.f12157e;
    }

    /* renamed from: o */
    public final EnumC2935s m6038o() {
        return this.f12161i;
    }

    /* renamed from: p */
    public final String m6039p() {
        return this.f12154b;
    }

    /* renamed from: q */
    public final SourceVariant m6040q() {
        return this.f12158f;
    }

    public final String toString() {
        return "PendingDownload(anilistId=" + this.f12153a + ", seriesTitle=" + this.f12154b + ", artworkUrl=" + this.f12155c + ", category=" + this.f12156d + ", preferredProvider=" + this.f12157e + ", variant=" + this.f12158f + ", episode=" + this.f12159g + ", catalog=" + this.f12160h + ", quality=" + this.f12161i + ", countsTowardBatch=" + this.f12162j + ", hardSubsOnly=" + this.f12163k + ", matchQuality=" + this.f12164l + ", excludedProviders=" + this.f12165m + ", freshResolves=" + this.f12166n + ", beforeEnqueue=" + this.f12167o + ", onOutcome=" + this.f12168p + ")";
    }
}
