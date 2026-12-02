package p320k5;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Map;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: k5.S6 */
/* loaded from: classes3.dex */
public final class C9162S6 {
    public static final C9153R6 Companion = new C9153R6();

    /* renamed from: l */
    public static final InterfaceC0908g[] f38516l = {null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C9405s3(7)), null, null, null, null, null, null, null};

    /* renamed from: a */
    public final String f38517a;

    /* renamed from: b */
    public final String f38518b;

    /* renamed from: c */
    public final String f38519c;

    /* renamed from: d */
    public final Map f38520d;

    /* renamed from: e */
    public final long f38521e;

    /* renamed from: f */
    public final Long f38522f;

    /* renamed from: g */
    public final String f38523g;

    /* renamed from: h */
    public final String f38524h;

    /* renamed from: i */
    public final long f38525i;

    /* renamed from: j */
    public final String f38526j;

    /* renamed from: k */
    public final String f38527k;

    public /* synthetic */ C9162S6(int i8, String str, String str2, String str3, Map map, long j8, Long l8, String str4, String str5, long j9, String str6, String str7) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C9145Q6.INSTANCE.getDescriptor());
            throw null;
        }
        this.f38517a = str;
        this.f38518b = str2;
        if ((i8 & 4) == 0) {
            this.f38519c = "";
        } else {
            this.f38519c = str3;
        }
        if ((i8 & 8) == 0) {
            this.f38520d = C1119A.f3913m;
        } else {
            this.f38520d = map;
        }
        if ((i8 & 16) == 0) {
            this.f38521e = 0L;
        } else {
            this.f38521e = j8;
        }
        if ((i8 & 32) == 0) {
            this.f38522f = null;
        } else {
            this.f38522f = l8;
        }
        if ((i8 & 64) == 0) {
            this.f38523g = "";
        } else {
            this.f38523g = str4;
        }
        if ((i8 & 128) == 0) {
            this.f38524h = "";
        } else {
            this.f38524h = str5;
        }
        if ((i8 & 256) == 0) {
            this.f38525i = 0L;
        } else {
            this.f38525i = j9;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.f38526j = "";
        } else {
            this.f38526j = str6;
        }
        if ((i8 & 1024) == 0) {
            this.f38527k = "";
        } else {
            this.f38527k = str7;
        }
    }

    /* renamed from: a */
    public final String m15298a() {
        return this.f38526j;
    }

    /* renamed from: b */
    public final String m15299b() {
        return this.f38527k;
    }

    /* renamed from: c */
    public final String m15300c() {
        return this.f38524h;
    }

    /* renamed from: d */
    public final String m15301d() {
        return this.f38523g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9162S6)) {
            return false;
        }
        C9162S6 c9162s6 = (C9162S6) obj;
        return AbstractC5444k.m9023c(this.f38517a, c9162s6.f38517a) && AbstractC5444k.m9023c(this.f38518b, c9162s6.f38518b) && AbstractC5444k.m9023c(this.f38519c, c9162s6.f38519c) && AbstractC5444k.m9023c(this.f38520d, c9162s6.f38520d) && this.f38521e == c9162s6.f38521e && AbstractC5444k.m9023c(this.f38522f, c9162s6.f38522f) && AbstractC5444k.m9023c(this.f38523g, c9162s6.f38523g) && AbstractC5444k.m9023c(this.f38524h, c9162s6.f38524h) && this.f38525i == c9162s6.f38525i && AbstractC5444k.m9023c(this.f38526j, c9162s6.f38526j) && AbstractC5444k.m9023c(this.f38527k, c9162s6.f38527k);
    }

    public final int hashCode() {
        int hashCode = (this.f38520d.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38517a.hashCode() * 31, 31, this.f38518b), 31, this.f38519c)) * 31;
        long j8 = this.f38521e;
        int i8 = (hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Long l8 = this.f38522f;
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d((i8 + (l8 == null ? 0 : l8.hashCode())) * 31, 31, this.f38523g), 31, this.f38524h);
        long j9 = this.f38525i;
        return this.f38527k.hashCode() + AbstractC0203L.m503d((m503d + ((int) (j9 ^ (j9 >>> 32)))) * 31, 31, this.f38526j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfflinePart(kind=");
        sb.append(this.f38517a);
        sb.append(", uri=");
        sb.append(this.f38518b);
        sb.append(", type=");
        sb.append(this.f38519c);
        sb.append(", headers=");
        sb.append(this.f38520d);
        sb.append(", fromMs=");
        sb.append(this.f38521e);
        sb.append(", untilMs=");
        sb.append(this.f38522f);
        sb.append(", language=");
        sb.append(this.f38523g);
        sb.append(", label=");
        sb.append(this.f38524h);
        sb.append(", bytes=");
        sb.append(this.f38525i);
        sb.append(", artist=");
        sb.append(this.f38526j);
        sb.append(", credits=");
        return AbstractC5147m.m8448s(sb, this.f38527k, ")");
    }

    public C9162S6(String str, String str2, String str3, Map map, long j8, Long l8, String str4, String str5, long j9, String str6, String str7) {
        AbstractC5444k.m9028h(str, "kind");
        AbstractC5444k.m9028h(str2, "uri");
        AbstractC5444k.m9028h(str3, "type");
        AbstractC5444k.m9028h(map, "headers");
        AbstractC5444k.m9028h(str4, "language");
        AbstractC5444k.m9028h(str5, "label");
        AbstractC5444k.m9028h(str6, "artist");
        AbstractC5444k.m9028h(str7, "credits");
        this.f38517a = str;
        this.f38518b = str2;
        this.f38519c = str3;
        this.f38520d = map;
        this.f38521e = j8;
        this.f38522f = l8;
        this.f38523g = str4;
        this.f38524h = str5;
        this.f38525i = j9;
        this.f38526j = str6;
        this.f38527k = str7;
    }

    public /* synthetic */ C9162S6(String str, String str2, String str3, Map map, long j8, Long l8, String str4, String str5, long j9, String str6, String str7, int i8) {
        this(str, str2, (i8 & 4) != 0 ? "" : str3, (i8 & 8) != 0 ? C1119A.f3913m : map, (i8 & 16) != 0 ? 0L : j8, (i8 & 32) != 0 ? null : l8, (i8 & 64) != 0 ? "" : str4, (i8 & 128) != 0 ? "" : str5, (i8 & 256) != 0 ? 0L : j9, (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? "" : str6, (i8 & 1024) != 0 ? "" : str7);
    }
}
