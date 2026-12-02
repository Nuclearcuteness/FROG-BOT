package p320k5;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: k5.S2 */
/* loaded from: classes3.dex */
public final class C9158S2 {

    /* renamed from: a */
    public final List f38503a;

    /* renamed from: b */
    public final Integer f38504b;

    public C9158S2(Integer num, List list) {
        this.f38503a = list;
        this.f38504b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9158S2)) {
            return false;
        }
        C9158S2 c9158s2 = (C9158S2) obj;
        return AbstractC5444k.m9023c(this.f38503a, c9158s2.f38503a) && AbstractC5444k.m9023c(this.f38504b, c9158s2.f38504b);
    }

    public final int hashCode() {
        int hashCode = this.f38503a.hashCode() * 31;
        Integer num = this.f38504b;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "LibraryPage(entries=" + this.f38503a + ", next=" + this.f38504b + ")";
    }
}
