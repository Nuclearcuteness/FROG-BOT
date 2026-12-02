package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.y5 */
/* loaded from: classes3.dex */
public final class C9461y5 {

    /* renamed from: a */
    public final C9245b7 f39944a;

    /* renamed from: b */
    public final C9263d5 f39945b;

    public C9461y5(C9263d5 c9263d5, C9245b7 c9245b7) {
        AbstractC5444k.m9028h(c9263d5, "source");
        this.f39944a = c9245b7;
        this.f39945b = c9263d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9461y5)) {
            return false;
        }
        C9461y5 c9461y5 = (C9461y5) obj;
        return AbstractC5444k.m9023c(this.f39944a, c9461y5.f39944a) && AbstractC5444k.m9023c(this.f39945b, c9461y5.f39945b);
    }

    public final int hashCode() {
        C9245b7 c9245b7 = this.f39944a;
        return this.f39945b.hashCode() + ((c9245b7 == null ? 0 : c9245b7.hashCode()) * 31);
    }

    public final String toString() {
        return "Route(entry=" + this.f39944a + ", source=" + this.f39945b + ")";
    }
}
