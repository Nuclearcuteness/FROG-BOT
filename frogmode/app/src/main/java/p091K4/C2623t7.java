package p091K4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.t7 */
/* loaded from: classes3.dex */
public final class C2623t7 {
    public static final C2609s7 Companion = new C2609s7();

    /* renamed from: a */
    public final int f9412a;

    /* renamed from: b */
    public final int f9413b;

    /* renamed from: c */
    public final long f9414c;

    /* renamed from: d */
    public final String f9415d;

    /* renamed from: e */
    public final String f9416e;

    /* renamed from: f */
    public final String f9417f;

    /* renamed from: g */
    public final String f9418g;

    /* renamed from: h */
    public final String f9419h;

    /* renamed from: i */
    public final Integer f9420i;

    /* renamed from: j */
    public final boolean f9421j;

    public /* synthetic */ C2623t7(int i8, int i9, int i10, long j8, String str, String str2, String str3, String str4, String str5, Integer num, boolean z8) {
        if ((i8 & 1) == 0) {
            this.f9412a = 0;
        } else {
            this.f9412a = i9;
        }
        if ((i8 & 2) == 0) {
            this.f9413b = 0;
        } else {
            this.f9413b = i10;
        }
        if ((i8 & 4) == 0) {
            this.f9414c = 0L;
        } else {
            this.f9414c = j8;
        }
        if ((i8 & 8) == 0) {
            this.f9415d = null;
        } else {
            this.f9415d = str;
        }
        if ((i8 & 16) == 0) {
            this.f9416e = null;
        } else {
            this.f9416e = str2;
        }
        if ((i8 & 32) == 0) {
            this.f9417f = null;
        } else {
            this.f9417f = str3;
        }
        if ((i8 & 64) == 0) {
            this.f9418g = null;
        } else {
            this.f9418g = str4;
        }
        if ((i8 & 128) == 0) {
            this.f9419h = null;
        } else {
            this.f9419h = str5;
        }
        if ((i8 & 256) == 0) {
            this.f9420i = null;
        } else {
            this.f9420i = num;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.f9421j = false;
        } else {
            this.f9421j = z8;
        }
    }

    /* renamed from: a */
    public final boolean m4869a() {
        return this.f9421j;
    }

    /* renamed from: b */
    public final long m4870b() {
        return this.f9414c;
    }

    /* renamed from: c */
    public final int m4871c() {
        return this.f9413b;
    }

    /* renamed from: d */
    public final int m4872d() {
        return this.f9412a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2623t7)) {
            return false;
        }
        C2623t7 c2623t7 = (C2623t7) obj;
        return this.f9412a == c2623t7.f9412a && this.f9413b == c2623t7.f9413b && this.f9414c == c2623t7.f9414c && AbstractC5444k.m9023c(this.f9415d, c2623t7.f9415d) && AbstractC5444k.m9023c(this.f9416e, c2623t7.f9416e) && AbstractC5444k.m9023c(this.f9417f, c2623t7.f9417f) && AbstractC5444k.m9023c(this.f9418g, c2623t7.f9418g) && AbstractC5444k.m9023c(this.f9419h, c2623t7.f9419h) && AbstractC5444k.m9023c(this.f9420i, c2623t7.f9420i) && this.f9421j == c2623t7.f9421j;
    }

    public final int hashCode() {
        int i8 = ((this.f9412a * 31) + this.f9413b) * 31;
        long j8 = this.f9414c;
        int i9 = (i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        String str = this.f9415d;
        int hashCode = (i9 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9416e;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9417f;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f9418g;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f9419h;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f9420i;
        return ((hashCode5 + (num != null ? num.hashCode() : 0)) * 31) + (this.f9421j ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KonohaAiring(id=");
        sb.append(this.f9412a);
        sb.append(", episode=");
        sb.append(this.f9413b);
        sb.append(", airingAt=");
        sb.append(this.f9414c);
        sb.append(", english=");
        sb.append(this.f9415d);
        sb.append(", romaji=");
        sb.append(this.f9416e);
        sb.append(", native=");
        sb.append(this.f9417f);
        sb.append(", cover=");
        sb.append(this.f9418g);
        sb.append(", format=");
        sb.append(this.f9419h);
        sb.append(", year=");
        sb.append(this.f9420i);
        sb.append(", adult=");
        return AbstractC7166j.m12520n(")", sb, this.f9421j);
    }
}
