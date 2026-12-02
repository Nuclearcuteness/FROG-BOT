package p437y4;

import com.anilili.data.model.CoverImage;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaRelationConnection;
import com.anilili.data.model.MediaTitle;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.StudioConnection;
import com.anilili.data.model.Trailer;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p329l5.C9649G6;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: y4.t */
/* loaded from: classes3.dex */
public final class C12243t {
    public static final C12240s Companion = new C12240s();

    /* renamed from: l */
    public static final InterfaceC0908g[] f51728l = {null, null, null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C9649G6(5))};

    /* renamed from: a */
    public final int f51729a;

    /* renamed from: b */
    public final String f51730b;

    /* renamed from: c */
    public final String f51731c;

    /* renamed from: d */
    public final String f51732d;

    /* renamed from: e */
    public final Integer f51733e;

    /* renamed from: f */
    public final String f51734f;

    /* renamed from: g */
    public final String f51735g;

    /* renamed from: h */
    public final Integer f51736h;

    /* renamed from: i */
    public final Integer f51737i;

    /* renamed from: j */
    public final Integer f51738j;

    /* renamed from: k */
    public final List f51739k;

    public /* synthetic */ C12243t(int i8, int i9, String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, Integer num3, Integer num4, List list) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C12237r.INSTANCE.getDescriptor());
            throw null;
        }
        this.f51729a = i9;
        this.f51730b = str;
        if ((i8 & 4) == 0) {
            this.f51731c = null;
        } else {
            this.f51731c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f51732d = null;
        } else {
            this.f51732d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f51733e = null;
        } else {
            this.f51733e = num;
        }
        if ((i8 & 32) == 0) {
            this.f51734f = null;
        } else {
            this.f51734f = str4;
        }
        if ((i8 & 64) == 0) {
            this.f51735g = null;
        } else {
            this.f51735g = str5;
        }
        if ((i8 & 128) == 0) {
            this.f51736h = null;
        } else {
            this.f51736h = num2;
        }
        if ((i8 & 256) == 0) {
            this.f51737i = null;
        } else {
            this.f51737i = num3;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.f51738j = null;
        } else {
            this.f51738j = num4;
        }
        if ((i8 & 1024) == 0) {
            this.f51739k = C1157z.f3959m;
        } else {
            this.f51739k = list;
        }
    }

    /* renamed from: a */
    public final int m19459a() {
        return this.f51729a;
    }

    /* renamed from: b */
    public final Media m19460b() {
        String str = this.f51730b;
        String str2 = null;
        AbstractC5439f abstractC5439f = null;
        MediaTitle mediaTitle = new MediaTitle(str, str, str2, str, 4, abstractC5439f);
        String str3 = this.f51732d;
        return new Media(this.f51729a, (Integer) null, mediaTitle, (String) null, new CoverImage(this.f51731c, str2, str3, 2, abstractC5439f), (String) null, this.f51735g, (String) null, this.f51733e, this.f51736h, (Integer) null, this.f51734f, this.f51737i, (Integer) null, this.f51738j, (Integer) null, this.f51739k.contains("Hentai"), (String) null, this.f51739k, (List) null, (StudioConnection) null, (NextAiringEpisode) null, (FuzzyDate) null, (FuzzyDate) null, (Trailer) null, (MediaRelationConnection) null, (List) null, 133866666, (AbstractC5439f) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12243t)) {
            return false;
        }
        C12243t c12243t = (C12243t) obj;
        return this.f51729a == c12243t.f51729a && AbstractC5444k.m9023c(this.f51730b, c12243t.f51730b) && AbstractC5444k.m9023c(this.f51731c, c12243t.f51731c) && AbstractC5444k.m9023c(this.f51732d, c12243t.f51732d) && AbstractC5444k.m9023c(this.f51733e, c12243t.f51733e) && AbstractC5444k.m9023c(this.f51734f, c12243t.f51734f) && AbstractC5444k.m9023c(this.f51735g, c12243t.f51735g) && AbstractC5444k.m9023c(this.f51736h, c12243t.f51736h) && AbstractC5444k.m9023c(this.f51737i, c12243t.f51737i) && AbstractC5444k.m9023c(this.f51738j, c12243t.f51738j) && AbstractC5444k.m9023c(this.f51739k, c12243t.f51739k);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f51729a * 31, 31, this.f51730b);
        String str = this.f51731c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f51732d;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f51733e;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.f51734f;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f51735g;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.f51736h;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f51737i;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f51738j;
        return this.f51739k.hashCode() + ((hashCode7 + (num4 != null ? num4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalCatalogEntry(id=");
        sb.append(this.f51729a);
        sb.append(", title=");
        sb.append(this.f51730b);
        sb.append(", poster=");
        sb.append(this.f51731c);
        sb.append(", poster_color=");
        sb.append(this.f51732d);
        sb.append(", year=");
        sb.append(this.f51733e);
        sb.append(", status=");
        sb.append(this.f51734f);
        sb.append(", format=");
        sb.append(this.f51735g);
        sb.append(", episodes=");
        sb.append(this.f51736h);
        sb.append(", score=");
        sb.append(this.f51737i);
        sb.append(", popularity=");
        sb.append(this.f51738j);
        sb.append(", genres=");
        return AbstractC0165m.m379B(sb, this.f51739k, ")");
    }
}
