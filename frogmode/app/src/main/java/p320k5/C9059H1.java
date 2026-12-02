package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.H1 */
/* loaded from: classes3.dex */
public final class C9059H1 {

    /* renamed from: a */
    public final String f37918a;

    /* renamed from: b */
    public final String f37919b;

    /* renamed from: c */
    public final EnumC9348m0 f37920c;

    /* renamed from: d */
    public final EnumC9257d f37921d;

    public C9059H1(String str, String str2, EnumC9348m0 enumC9348m0, EnumC9257d enumC9257d) {
        AbstractC5444k.m9028h(str, "term");
        this.f37918a = str;
        this.f37919b = str2;
        this.f37920c = enumC9348m0;
        this.f37921d = enumC9257d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9059H1)) {
            return false;
        }
        C9059H1 c9059h1 = (C9059H1) obj;
        return AbstractC5444k.m9023c(this.f37918a, c9059h1.f37918a) && AbstractC5444k.m9023c(this.f37919b, c9059h1.f37919b) && this.f37920c == c9059h1.f37920c && this.f37921d == c9059h1.f37921d;
    }

    public final int hashCode() {
        int hashCode = this.f37918a.hashCode() * 31;
        String str = this.f37919b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        EnumC9348m0 enumC9348m0 = this.f37920c;
        int hashCode3 = (hashCode2 + (enumC9348m0 == null ? 0 : enumC9348m0.hashCode())) * 31;
        EnumC9257d enumC9257d = this.f37921d;
        return hashCode3 + (enumC9257d != null ? enumC9257d.hashCode() : 0);
    }

    public final String toString() {
        return "BrowseRequest(term=" + this.f37918a + ", category=" + this.f37919b + ", adultSection=" + this.f37920c + ", adultHentaiSection=" + this.f37921d + ")";
    }
}
