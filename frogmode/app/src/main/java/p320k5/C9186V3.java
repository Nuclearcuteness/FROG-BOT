package p320k5;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import p008B.AbstractC0203L;
import p050F6.C1157z;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: k5.V3 */
/* loaded from: classes3.dex */
public final class C9186V3 {

    /* renamed from: a */
    public final String f38675a;

    /* renamed from: b */
    public final String f38676b;

    /* renamed from: c */
    public final String f38677c;

    /* renamed from: d */
    public final String f38678d;

    /* renamed from: e */
    public final String f38679e;

    /* renamed from: f */
    public final String f38680f;

    /* renamed from: g */
    public final String f38681g;

    /* renamed from: h */
    public final String f38682h;

    /* renamed from: i */
    public final List f38683i;

    /* renamed from: j */
    public final String f38684j;

    public /* synthetic */ C9186V3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, int i8) {
        this(str, str2, str3, str4, (i8 & 16) != 0 ? "" : str5, (i8 & 32) != 0 ? "" : str6, (i8 & 64) != 0 ? "Auto" : str7, (i8 & 128) != 0 ? "" : str8, (i8 & 256) != 0 ? C1157z.f3959m : list, "");
    }

    /* renamed from: a */
    public static C9186V3 m15327a(C9186V3 c9186v3, String str, String str2, List list, String str3, int i8) {
        if ((i8 & 1) != 0) {
            str = c9186v3.f38675a;
        }
        String str4 = str;
        String str5 = c9186v3.f38676b;
        String str6 = (i8 & 4) != 0 ? c9186v3.f38677c : "Auto · best live feed";
        String str7 = (i8 & 8) != 0 ? c9186v3.f38678d : str2;
        String str8 = c9186v3.f38679e;
        String str9 = c9186v3.f38680f;
        String str10 = c9186v3.f38681g;
        String str11 = c9186v3.f38682h;
        List list2 = (i8 & 256) != 0 ? c9186v3.f38683i : list;
        String str12 = (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c9186v3.f38684j : str3;
        c9186v3.getClass();
        AbstractC5444k.m9028h(str4, "id");
        AbstractC5444k.m9028h(str5, "sourceId");
        AbstractC5444k.m9028h(str6, "sourceName");
        AbstractC5444k.m9028h(str7, "url");
        AbstractC5444k.m9028h(str8, "referer");
        AbstractC5444k.m9028h(str9, "userAgent");
        AbstractC5444k.m9028h(str10, "quality");
        AbstractC5444k.m9028h(str11, "type");
        AbstractC5444k.m9028h(list2, "resolverUrls");
        AbstractC5444k.m9028h(str12, "audioLanguage");
        return new C9186V3(str4, str5, str6, str7, str8, str9, str10, str11, list2, str12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9186V3)) {
            return false;
        }
        C9186V3 c9186v3 = (C9186V3) obj;
        return AbstractC5444k.m9023c(this.f38675a, c9186v3.f38675a) && AbstractC5444k.m9023c(this.f38676b, c9186v3.f38676b) && AbstractC5444k.m9023c(this.f38677c, c9186v3.f38677c) && AbstractC5444k.m9023c(this.f38678d, c9186v3.f38678d) && AbstractC5444k.m9023c(this.f38679e, c9186v3.f38679e) && AbstractC5444k.m9023c(this.f38680f, c9186v3.f38680f) && AbstractC5444k.m9023c(this.f38681g, c9186v3.f38681g) && AbstractC5444k.m9023c(this.f38682h, c9186v3.f38682h) && AbstractC5444k.m9023c(this.f38683i, c9186v3.f38683i) && AbstractC5444k.m9023c(this.f38684j, c9186v3.f38684j);
    }

    public final int hashCode() {
        return this.f38684j.hashCode() + AbstractC10303E.m16462p(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38675a.hashCode() * 31, 31, this.f38676b), 31, this.f38677c), 31, this.f38678d), 31, this.f38679e), 31, this.f38680f), 31, this.f38681g), 31, this.f38682h), 31, this.f38683i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Variant(id=");
        sb.append(this.f38675a);
        sb.append(", sourceId=");
        sb.append(this.f38676b);
        sb.append(", sourceName=");
        sb.append(this.f38677c);
        sb.append(", url=");
        sb.append(this.f38678d);
        sb.append(", referer=");
        sb.append(this.f38679e);
        sb.append(", userAgent=");
        sb.append(this.f38680f);
        sb.append(", quality=");
        sb.append(this.f38681g);
        sb.append(", type=");
        sb.append(this.f38682h);
        sb.append(", resolverUrls=");
        sb.append(this.f38683i);
        sb.append(", audioLanguage=");
        return AbstractC5147m.m8448s(sb, this.f38684j, ")");
    }

    public C9186V3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, String str9) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "sourceId");
        AbstractC5444k.m9028h(str3, "sourceName");
        AbstractC5444k.m9028h(str4, "url");
        AbstractC5444k.m9028h(str5, "referer");
        AbstractC5444k.m9028h(str6, "userAgent");
        AbstractC5444k.m9028h(str7, "quality");
        AbstractC5444k.m9028h(str8, "type");
        AbstractC5444k.m9028h(list, "resolverUrls");
        this.f38675a = str;
        this.f38676b = str2;
        this.f38677c = str3;
        this.f38678d = str4;
        this.f38679e = str5;
        this.f38680f = str6;
        this.f38681g = str7;
        this.f38682h = str8;
        this.f38683i = list;
        this.f38684j = str9;
    }
}
