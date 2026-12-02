package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.W0 */
/* loaded from: classes3.dex */
public final class C9192W0 {

    /* renamed from: a */
    public final String f38713a;

    /* renamed from: b */
    public final Integer f38714b;

    /* renamed from: c */
    public final Integer f38715c;

    public C9192W0(String str, Integer num, Integer num2) {
        AbstractC5444k.m9028h(str, "text");
        this.f38713a = str;
        this.f38714b = num;
        this.f38715c = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9192W0)) {
            return false;
        }
        C9192W0 c9192w0 = (C9192W0) obj;
        return AbstractC5444k.m9023c(this.f38713a, c9192w0.f38713a) && AbstractC5444k.m9023c(this.f38714b, c9192w0.f38714b) && AbstractC5444k.m9023c(this.f38715c, c9192w0.f38715c);
    }

    public final int hashCode() {
        int hashCode = this.f38713a.hashCode() * 31;
        Integer num = this.f38714b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f38715c;
        return hashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "CatalogueResponse(text=" + this.f38713a + ", total=" + this.f38714b + ", pages=" + this.f38715c + ")";
    }
}
