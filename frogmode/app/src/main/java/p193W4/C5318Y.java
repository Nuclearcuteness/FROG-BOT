package p193W4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p414v7.AbstractC11572P;

/* renamed from: W4.Y */
/* loaded from: classes3.dex */
public final class C5318Y {
    public static final C5315X Companion = new C5315X();

    /* renamed from: a */
    public final String f21511a;

    /* renamed from: b */
    public final String f21512b;

    /* renamed from: c */
    public final String f21513c;

    /* renamed from: d */
    public final String f21514d;

    /* renamed from: e */
    public final String f21515e;

    /* renamed from: f */
    public final String f21516f;

    /* renamed from: g */
    public final boolean f21517g;

    /* renamed from: h */
    public final String f21518h;

    /* renamed from: i */
    public final Long f21519i;

    /* renamed from: j */
    public final String f21520j;

    public /* synthetic */ C5318Y(int i8, String str, String str2, String str3, String str4, String str5, String str6, boolean z8, String str7, Long l8, String str8) {
        if (127 != (i8 & 127)) {
            AbstractC11572P.m18854e(i8, 127, C5312W.INSTANCE.getDescriptor());
            throw null;
        }
        this.f21511a = str;
        this.f21512b = str2;
        this.f21513c = str3;
        this.f21514d = str4;
        this.f21515e = str5;
        this.f21516f = str6;
        this.f21517g = z8;
        if ((i8 & 128) == 0) {
            this.f21518h = "";
        } else {
            this.f21518h = str7;
        }
        if ((i8 & 256) == 0) {
            this.f21519i = null;
        } else {
            this.f21519i = l8;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.f21520j = "";
        } else {
            this.f21520j = str8;
        }
    }

    /* renamed from: a */
    public final String m8809a() {
        return this.f21516f;
    }

    /* renamed from: b */
    public final LocalDate m8810b() {
        LocalDate mo14199c;
        Long l8 = this.f21519i;
        if (l8 != null && (mo14199c = Instant.ofEpochSecond(l8.longValue()).atZone(ZoneId.systemDefault()).mo14199c()) != null) {
            return mo14199c;
        }
        LocalDate parse = LocalDate.parse(this.f21515e);
        AbstractC5444k.m9027g(parse, "parse(...)");
        return parse;
    }

    /* renamed from: c */
    public final String m8811c() {
        String str = this.f21513c;
        Long l8 = this.f21519i;
        if (l8 != null) {
            return str + "#" + l8;
        }
        return str + "#" + this.f21515e + "#" + this.f21516f;
    }

    /* renamed from: d */
    public final String m8812d() {
        return this.f21513c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5318Y)) {
            return false;
        }
        C5318Y c5318y = (C5318Y) obj;
        return AbstractC5444k.m9023c(this.f21511a, c5318y.f21511a) && AbstractC5444k.m9023c(this.f21512b, c5318y.f21512b) && AbstractC5444k.m9023c(this.f21513c, c5318y.f21513c) && AbstractC5444k.m9023c(this.f21514d, c5318y.f21514d) && AbstractC5444k.m9023c(this.f21515e, c5318y.f21515e) && AbstractC5444k.m9023c(this.f21516f, c5318y.f21516f) && this.f21517g == c5318y.f21517g && AbstractC5444k.m9023c(this.f21518h, c5318y.f21518h) && AbstractC5444k.m9023c(this.f21519i, c5318y.f21519i) && AbstractC5444k.m9023c(this.f21520j, c5318y.f21520j);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d((AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f21511a.hashCode() * 31, 31, this.f21512b), 31, this.f21513c), 31, this.f21514d), 31, this.f21515e), 31, this.f21516f) + (this.f21517g ? 1231 : 1237)) * 31, 31, this.f21518h);
        Long l8 = this.f21519i;
        return this.f21520j.hashCode() + ((m503d + (l8 == null ? 0 : l8.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MangaRelease(title=");
        sb.append(this.f21511a);
        sb.append(", cover=");
        sb.append(this.f21512b);
        sb.append(", publisherUrl=");
        sb.append(this.f21513c);
        sb.append(", source=");
        sb.append(this.f21514d);
        sb.append(", date=");
        sb.append(this.f21515e);
        sb.append(", chapter=");
        sb.append(this.f21516f);
        sb.append(", upcoming=");
        sb.append(this.f21517g);
        sb.append(", note=");
        sb.append(this.f21518h);
        sb.append(", releaseAt=");
        sb.append(this.f21519i);
        sb.append(", lookupTitle=");
        return AbstractC5147m.m8448s(sb, this.f21520j, ")");
    }

    public C5318Y(String str, String str2, String str3, String str4, String str5, String str6, boolean z8, String str7, Long l8, String str8) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str3, "publisherUrl");
        AbstractC5444k.m9028h(str6, "chapter");
        AbstractC5444k.m9028h(str7, "note");
        AbstractC5444k.m9028h(str8, "lookupTitle");
        this.f21511a = str;
        this.f21512b = str2;
        this.f21513c = str3;
        this.f21514d = str4;
        this.f21515e = str5;
        this.f21516f = str6;
        this.f21517g = z8;
        this.f21518h = str7;
        this.f21519i = l8;
        this.f21520j = str8;
    }

    public /* synthetic */ C5318Y(String str, String str2, String str3, String str4, String str5, String str6, boolean z8, String str7, Long l8, String str8, int i8) {
        this(str, str2, str3, str4, str5, str6, z8, (i8 & 128) != 0 ? "" : str7, (i8 & 256) != 0 ? null : l8, (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? "" : str8);
    }
}
