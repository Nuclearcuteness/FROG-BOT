package p091K4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: K4.t1 */
/* loaded from: classes3.dex */
public final class C2617t1 {

    /* renamed from: a */
    public final Integer f9389a;

    /* renamed from: b */
    public final List f9390b;

    public C2617t1(Integer num, List list) {
        this.f9389a = num;
        this.f9390b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2617t1)) {
            return false;
        }
        C2617t1 c2617t1 = (C2617t1) obj;
        return AbstractC5444k.m9023c(this.f9389a, c2617t1.f9389a) && AbstractC5444k.m9023c(this.f9390b, c2617t1.f9390b);
    }

    public final int hashCode() {
        Integer num = this.f9389a;
        return this.f9390b.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "Detail(malId=" + this.f9389a + ", episodes=" + this.f9390b + ")";
    }
}
