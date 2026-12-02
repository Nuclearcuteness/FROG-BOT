package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.k0 */
/* loaded from: classes3.dex */
public final class C2490k0 {

    /* renamed from: a */
    public final Integer f8993a;

    /* renamed from: b */
    public final Integer f8994b;

    public C2490k0(Integer num, Integer num2) {
        this.f8993a = num;
        this.f8994b = num2;
    }

    /* renamed from: a */
    public final Integer m4711a() {
        return this.f8993a;
    }

    /* renamed from: b */
    public final Integer m4712b() {
        return this.f8994b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2490k0)) {
            return false;
        }
        C2490k0 c2490k0 = (C2490k0) obj;
        return AbstractC5444k.m9023c(this.f8993a, c2490k0.f8993a) && AbstractC5444k.m9023c(this.f8994b, c2490k0.f8994b);
    }

    public final int hashCode() {
        Integer num = this.f8993a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f8994b;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ExternalIds(anilistId=" + this.f8993a + ", malId=" + this.f8994b + ")";
    }
}
