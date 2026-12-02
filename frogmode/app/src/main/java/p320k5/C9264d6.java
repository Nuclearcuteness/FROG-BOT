package p320k5;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: k5.d6 */
/* loaded from: classes3.dex */
public final class C9264d6 {

    /* renamed from: a */
    public final List f39046a;

    /* renamed from: b */
    public final Integer f39047b;

    /* renamed from: c */
    public final Integer f39048c;

    public C9264d6(Integer num, Integer num2, List list) {
        this.f39046a = list;
        this.f39047b = num;
        this.f39048c = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9264d6)) {
            return false;
        }
        C9264d6 c9264d6 = (C9264d6) obj;
        return AbstractC5444k.m9023c(this.f39046a, c9264d6.f39046a) && AbstractC5444k.m9023c(this.f39047b, c9264d6.f39047b) && AbstractC5444k.m9023c(this.f39048c, c9264d6.f39048c);
    }

    public final int hashCode() {
        int hashCode = this.f39046a.hashCode() * 31;
        Integer num = this.f39047b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f39048c;
        return hashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Slice(items=" + this.f39046a + ", next=" + this.f39047b + ", total=" + this.f39048c + ")";
    }
}
