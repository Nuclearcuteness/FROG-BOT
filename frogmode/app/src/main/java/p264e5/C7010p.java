package p264e5;

import p195W6.AbstractC5444k;

/* renamed from: e5.p */
/* loaded from: classes.dex */
public final class C7010p {

    /* renamed from: a */
    public final String f28247a;

    /* renamed from: b */
    public final Integer f28248b;

    /* renamed from: c */
    public final Integer f28249c;

    public C7010p(String str, Integer num, Integer num2) {
        AbstractC5444k.m9028h(str, "label");
        this.f28247a = str;
        this.f28248b = num;
        this.f28249c = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7010p)) {
            return false;
        }
        C7010p c7010p = (C7010p) obj;
        return AbstractC5444k.m9023c(this.f28247a, c7010p.f28247a) && AbstractC5444k.m9023c(this.f28248b, c7010p.f28248b) && AbstractC5444k.m9023c(this.f28249c, c7010p.f28249c);
    }

    public final int hashCode() {
        int hashCode = this.f28247a.hashCode() * 31;
        Integer num = this.f28248b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f28249c;
        return hashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "RangeChoice(label=" + this.f28247a + ", from=" + this.f28248b + ", to=" + this.f28249c + ")";
    }
}
