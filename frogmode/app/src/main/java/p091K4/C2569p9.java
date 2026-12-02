package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.p9 */
/* loaded from: classes3.dex */
public final class C2569p9 {

    /* renamed from: a */
    public final String f9255a;

    /* renamed from: b */
    public final Integer f9256b;

    /* renamed from: c */
    public final Integer f9257c;

    public C2569p9(String str, Integer num, Integer num2) {
        this.f9255a = str;
        this.f9256b = num;
        this.f9257c = num2;
    }

    /* renamed from: a */
    public final String m4802a() {
        return this.f9255a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2569p9)) {
            return false;
        }
        C2569p9 c2569p9 = (C2569p9) obj;
        return AbstractC5444k.m9023c(this.f9255a, c2569p9.f9255a) && AbstractC5444k.m9023c(this.f9256b, c2569p9.f9256b) && AbstractC5444k.m9023c(this.f9257c, c2569p9.f9257c);
    }

    public final int hashCode() {
        int hashCode = this.f9255a.hashCode() * 31;
        Integer num = this.f9256b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f9257c;
        return hashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Title(id=" + this.f9255a + ", subCount=" + this.f9256b + ", dubCount=" + this.f9257c + ")";
    }
}
