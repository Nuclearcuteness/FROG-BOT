package p150R4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: R4.p1 */
/* loaded from: classes.dex */
public final class C3934p1 {

    /* renamed from: a */
    public final String f14393a;

    /* renamed from: b */
    public final List f14394b;

    public C3934p1(String str, List list) {
        AbstractC5444k.m9028h(str, "label");
        this.f14393a = str;
        this.f14394b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3934p1)) {
            return false;
        }
        C3934p1 c3934p1 = (C3934p1) obj;
        return AbstractC5444k.m9023c(this.f14393a, c3934p1.f14393a) && AbstractC5444k.m9023c(this.f14394b, c3934p1.f14394b);
    }

    public final int hashCode() {
        return this.f14394b.hashCode() + (this.f14393a.hashCode() * 31);
    }

    public final String toString() {
        return "EpisodeBlock(label=" + this.f14393a + ", episodes=" + this.f14394b + ")";
    }
}
