package p091K4;

import java.util.Map;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.e8 */
/* loaded from: classes3.dex */
public final class C2414e8 {
    public static final C2400d8 Companion = new C2400d8();

    /* renamed from: h */
    public static final InterfaceC0908g[] f8745h = {null, null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(24))};

    /* renamed from: a */
    public final String f8746a;

    /* renamed from: b */
    public final Integer f8747b;

    /* renamed from: c */
    public final String f8748c;

    /* renamed from: d */
    public final String f8749d;

    /* renamed from: e */
    public final String f8750e;

    /* renamed from: f */
    public final String f8751f;

    /* renamed from: g */
    public final Map f8752g;

    public /* synthetic */ C2414e8(int i8, String str, Integer num, String str2, String str3, String str4, String str5, Map map) {
        if ((i8 & 1) == 0) {
            this.f8746a = null;
        } else {
            this.f8746a = str;
        }
        if ((i8 & 2) == 0) {
            this.f8747b = null;
        } else {
            this.f8747b = num;
        }
        if ((i8 & 4) == 0) {
            this.f8748c = null;
        } else {
            this.f8748c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f8749d = null;
        } else {
            this.f8749d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f8750e = null;
        } else {
            this.f8750e = str4;
        }
        if ((i8 & 32) == 0) {
            this.f8751f = "";
        } else {
            this.f8751f = str5;
        }
        if ((i8 & 64) == 0) {
            this.f8752g = C1119A.f3913m;
        } else {
            this.f8752g = map;
        }
    }

    /* renamed from: a */
    public final Map m4602a() {
        return this.f8752g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2414e8)) {
            return false;
        }
        C2414e8 c2414e8 = (C2414e8) obj;
        return AbstractC5444k.m9023c(this.f8746a, c2414e8.f8746a) && AbstractC5444k.m9023c(this.f8747b, c2414e8.f8747b) && AbstractC5444k.m9023c(this.f8748c, c2414e8.f8748c) && AbstractC5444k.m9023c(this.f8749d, c2414e8.f8749d) && AbstractC5444k.m9023c(this.f8750e, c2414e8.f8750e) && AbstractC5444k.m9023c(this.f8751f, c2414e8.f8751f) && AbstractC5444k.m9023c(this.f8752g, c2414e8.f8752g);
    }

    public final int hashCode() {
        String str = this.f8746a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f8747b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f8748c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f8749d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f8750e;
        return this.f8752g.hashCode() + AbstractC0203L.m503d((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.f8751f);
    }

    public final String toString() {
        return "KonohaLiliSources(provider=" + this.f8746a + ", bangumi=" + this.f8747b + ", subject=" + this.f8748c + ", layout=" + this.f8749d + ", crawled=" + this.f8750e + ", base=" + this.f8751f + ", episodes=" + this.f8752g + ")";
    }
}
