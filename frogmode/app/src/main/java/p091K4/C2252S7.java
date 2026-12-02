package p091K4;

import com.anilili.data.model.Media;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import p005A4.AbstractC0165m;
import p039E4.C0863y;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: K4.S7 */
/* loaded from: classes.dex */
public final class C2252S7 {
    public static final C2238R7 Companion = new C2238R7();

    /* renamed from: r */
    public static final InterfaceC0908g[] f8160r;

    /* renamed from: a */
    public final C2331Y7 f8161a;

    /* renamed from: b */
    public final C2540n8 f8162b;

    /* renamed from: c */
    public final String f8163c;

    /* renamed from: d */
    public final String f8164d;

    /* renamed from: e */
    public final String f8165e;

    /* renamed from: f */
    public final Integer f8166f;

    /* renamed from: g */
    public final Integer f8167g;

    /* renamed from: h */
    public final Integer f8168h;

    /* renamed from: i */
    public final String f8169i;

    /* renamed from: j */
    public final List f8170j;

    /* renamed from: k */
    public final Integer f8171k;

    /* renamed from: l */
    public final Integer f8172l;

    /* renamed from: m */
    public final C2372b8 f8173m;

    /* renamed from: n */
    public final C2665w7 f8174n;

    /* renamed from: o */
    public final Media f8175o;

    /* renamed from: p */
    public final List f8176p;

    /* renamed from: q */
    public final List f8177q;

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        f8160r = new InterfaceC0908g[]{null, null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(enumC0909h, new C0863y(19)), null, null, null, null, null, AbstractC12295c.m19506A(enumC0909h, new C0863y(20)), AbstractC12295c.m19506A(enumC0909h, new C0863y(21))};
    }

    public /* synthetic */ C2252S7(int i8, C2331Y7 c2331y7, C2540n8 c2540n8, String str, String str2, String str3, Integer num, Integer num2, Integer num3, String str4, List list, Integer num4, Integer num5, C2372b8 c2372b8, C2665w7 c2665w7, Media media, List list2, List list3) {
        this.f8161a = (i8 & 1) == 0 ? new C2331Y7() : c2331y7;
        if ((i8 & 2) == 0) {
            this.f8162b = new C2540n8();
        } else {
            this.f8162b = c2540n8;
        }
        if ((i8 & 4) == 0) {
            this.f8163c = null;
        } else {
            this.f8163c = str;
        }
        if ((i8 & 8) == 0) {
            this.f8164d = null;
        } else {
            this.f8164d = str2;
        }
        if ((i8 & 16) == 0) {
            this.f8165e = null;
        } else {
            this.f8165e = str3;
        }
        if ((i8 & 32) == 0) {
            this.f8166f = null;
        } else {
            this.f8166f = num;
        }
        if ((i8 & 64) == 0) {
            this.f8167g = null;
        } else {
            this.f8167g = num2;
        }
        if ((i8 & 128) == 0) {
            this.f8168h = null;
        } else {
            this.f8168h = num3;
        }
        if ((i8 & 256) == 0) {
            this.f8169i = null;
        } else {
            this.f8169i = str4;
        }
        int i9 = i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        C1157z c1157z = C1157z.f3959m;
        if (i9 == 0) {
            this.f8170j = c1157z;
        } else {
            this.f8170j = list;
        }
        if ((i8 & 1024) == 0) {
            this.f8171k = null;
        } else {
            this.f8171k = num4;
        }
        if ((i8 & 2048) == 0) {
            this.f8172l = null;
        } else {
            this.f8172l = num5;
        }
        if ((i8 & 4096) == 0) {
            this.f8173m = new C2372b8();
        } else {
            this.f8173m = c2372b8;
        }
        if ((i8 & 8192) == 0) {
            this.f8174n = null;
        } else {
            this.f8174n = c2665w7;
        }
        if ((i8 & 16384) == 0) {
            this.f8175o = null;
        } else {
            this.f8175o = media;
        }
        if ((32768 & i8) == 0) {
            this.f8176p = c1157z;
        } else {
            this.f8176p = list2;
        }
        if ((i8 & 65536) == 0) {
            this.f8177q = c1157z;
        } else {
            this.f8177q = list3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2252S7)) {
            return false;
        }
        C2252S7 c2252s7 = (C2252S7) obj;
        return AbstractC5444k.m9023c(this.f8161a, c2252s7.f8161a) && AbstractC5444k.m9023c(this.f8162b, c2252s7.f8162b) && AbstractC5444k.m9023c(this.f8163c, c2252s7.f8163c) && AbstractC5444k.m9023c(this.f8164d, c2252s7.f8164d) && AbstractC5444k.m9023c(this.f8165e, c2252s7.f8165e) && AbstractC5444k.m9023c(this.f8166f, c2252s7.f8166f) && AbstractC5444k.m9023c(this.f8167g, c2252s7.f8167g) && AbstractC5444k.m9023c(this.f8168h, c2252s7.f8168h) && AbstractC5444k.m9023c(this.f8169i, c2252s7.f8169i) && AbstractC5444k.m9023c(this.f8170j, c2252s7.f8170j) && AbstractC5444k.m9023c(this.f8171k, c2252s7.f8171k) && AbstractC5444k.m9023c(this.f8172l, c2252s7.f8172l) && AbstractC5444k.m9023c(this.f8173m, c2252s7.f8173m) && AbstractC5444k.m9023c(this.f8174n, c2252s7.f8174n) && AbstractC5444k.m9023c(this.f8175o, c2252s7.f8175o) && AbstractC5444k.m9023c(this.f8176p, c2252s7.f8176p) && AbstractC5444k.m9023c(this.f8177q, c2252s7.f8177q);
    }

    public final int hashCode() {
        int hashCode = (this.f8162b.hashCode() + (this.f8161a.hashCode() * 31)) * 31;
        String str = this.f8163c;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f8164d;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f8165e;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f8166f;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f8167g;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f8168h;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.f8169i;
        int m16462p = AbstractC10303E.m16462p((hashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f8170j);
        Integer num4 = this.f8171k;
        int hashCode8 = (m16462p + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.f8172l;
        int hashCode9 = (this.f8173m.hashCode() + ((hashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31)) * 31;
        C2665w7 c2665w7 = this.f8174n;
        int hashCode10 = (hashCode9 + (c2665w7 == null ? 0 : c2665w7.hashCode())) * 31;
        Media media = this.f8175o;
        return this.f8177q.hashCode() + AbstractC10303E.m16462p((hashCode10 + (media != null ? media.hashCode() : 0)) * 31, 31, this.f8176p);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KonohaDetail(ids=");
        sb.append(this.f8161a);
        sb.append(", titles=");
        sb.append(this.f8162b);
        sb.append(", format=");
        sb.append(this.f8163c);
        sb.append(", status=");
        sb.append(this.f8164d);
        sb.append(", season=");
        sb.append(this.f8165e);
        sb.append(", season_year=");
        sb.append(this.f8166f);
        sb.append(", episodes=");
        sb.append(this.f8167g);
        sb.append(", duration=");
        sb.append(this.f8168h);
        sb.append(", description=");
        sb.append(this.f8169i);
        sb.append(", genres=");
        sb.append(this.f8170j);
        sb.append(", score_anilist=");
        sb.append(this.f8171k);
        sb.append(", popularity=");
        sb.append(this.f8172l);
        sb.append(", images=");
        sb.append(this.f8173m);
        sb.append(", bangumi=");
        sb.append(this.f8174n);
        sb.append(", anilist=");
        sb.append(this.f8175o);
        sb.append(", series=");
        sb.append(this.f8176p);
        sb.append(", recommendations=");
        return AbstractC0165m.m379B(sb, this.f8177q, ")");
    }
}
