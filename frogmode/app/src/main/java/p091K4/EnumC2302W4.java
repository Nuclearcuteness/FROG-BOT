package p091K4;

import java.util.List;
import p002A1.C0027a;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: K4.W4 */
/* loaded from: classes.dex */
public final class EnumC2302W4 {

    /* renamed from: r */
    public static final C0027a f8336r;

    /* renamed from: s */
    public static final EnumC2302W4 f8337s;

    /* renamed from: t */
    public static final EnumC2302W4 f8338t;

    /* renamed from: u */
    public static final EnumC2302W4 f8339u;

    /* renamed from: v */
    public static final EnumC2302W4 f8340v;

    /* renamed from: w */
    public static final /* synthetic */ EnumC2302W4[] f8341w;

    /* renamed from: x */
    public static final /* synthetic */ C3208b f8342x;

    /* renamed from: m */
    public final String f8343m;

    /* renamed from: n */
    public final String f8344n;

    /* renamed from: o */
    public final String f8345o;

    /* renamed from: p */
    public final String f8346p;

    /* renamed from: q */
    public final List f8347q;

    static {
        C1157z c1157z = C1157z.f3959m;
        EnumC2302W4 enumC2302W4 = new EnumC2302W4("AUTO", 0, "auto", "Automatic", "Your network's DNS, switching to secure DNS where it blocks a source", null, c1157z);
        f8337s = enumC2302W4;
        EnumC2302W4 enumC2302W42 = new EnumC2302W4("NONE", 1, "none", "None", "Whatever your network hands out", null, c1157z);
        f8338t = enumC2302W42;
        EnumC2302W4 enumC2302W43 = new EnumC2302W4("GOOGLE", 2, "google", "Google", "dns.google · no filtering", "https://dns.google/dns-query", AbstractC1148q.m2345h0("8.8.8.8", "8.8.4.4"));
        f8339u = enumC2302W43;
        EnumC2302W4 enumC2302W44 = new EnumC2302W4("CLOUDFLARE", 3, "cloudflare", "Cloudflare", "cloudflare-dns.com · no filtering", "https://cloudflare-dns.com/dns-query", AbstractC1148q.m2345h0("1.1.1.1", "1.0.0.1"));
        f8340v = enumC2302W44;
        EnumC2302W4[] enumC2302W4Arr = {enumC2302W4, enumC2302W42, enumC2302W43, enumC2302W44, new EnumC2302W4("CLOUDFLARE_SECURITY", 4, "cloudflare_security", "Cloudflare Security", "security.cloudflare-dns.com · blocks hosts it rates malicious", "https://security.cloudflare-dns.com/dns-query", AbstractC1148q.m2345h0("1.1.1.2", "1.0.0.2")), new EnumC2302W4("ADGUARD", 5, "adguard", "AdGuard", "dns.adguard-dns.com · blocks ads and trackers", "https://dns.adguard-dns.com/dns-query", AbstractC1148q.m2345h0("94.140.14.14", "94.140.15.15")), new EnumC2302W4("QUAD9", 6, "quad9", "Quad9", "dns.quad9.net · blocks hosts it rates malicious", "https://dns.quad9.net/dns-query", AbstractC1148q.m2345h0("9.9.9.9", "149.112.112.112")), new EnumC2302W4("DNS_SB", 7, "dns_sb", "DNS.SB", "doh.dns.sb · no filtering", "https://doh.dns.sb/dns-query", AbstractC1148q.m2345h0("185.222.222.222", "45.11.45.11")), new EnumC2302W4("CANADIAN_SHIELD", 8, "canadian_shield", "Canadian Shield", "private.canadianshield.cira.ca · no filtering", "https://private.canadianshield.cira.ca/dns-query", AbstractC1148q.m2345h0("149.112.121.10", "149.112.122.10"))};
        f8341w = enumC2302W4Arr;
        f8342x = AbstractC12295c.m19540q(enumC2302W4Arr);
        f8336r = new C0027a(15);
    }

    public EnumC2302W4(String str, int i8, String str2, String str3, String str4, String str5, List list) {
        this.f8343m = str2;
        this.f8344n = str3;
        this.f8345o = str4;
        this.f8346p = str5;
        this.f8347q = list;
    }

    /* renamed from: a */
    public static C3208b m4443a() {
        return f8342x;
    }

    public static EnumC2302W4 valueOf(String str) {
        return (EnumC2302W4) Enum.valueOf(EnumC2302W4.class, str);
    }

    public static EnumC2302W4[] values() {
        return (EnumC2302W4[]) f8341w.clone();
    }
}
