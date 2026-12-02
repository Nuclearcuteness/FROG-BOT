package p320k5;

import java.util.List;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: k5.V7 */
/* loaded from: classes3.dex */
public final class C9190V7 {

    /* renamed from: a */
    public final List f38707a;

    /* renamed from: b */
    public final int f38708b;

    /* renamed from: c */
    public final boolean f38709c;

    /* renamed from: d */
    public final Integer f38710d;

    /* renamed from: e */
    public final boolean f38711e;

    public /* synthetic */ C9190V7(List list, int i8, boolean z8, Integer num, int i9) {
        this(list, i8, z8, (i9 & 8) != 0 ? null : num, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9190V7)) {
            return false;
        }
        C9190V7 c9190v7 = (C9190V7) obj;
        return AbstractC5444k.m9023c(this.f38707a, c9190v7.f38707a) && this.f38708b == c9190v7.f38708b && this.f38709c == c9190v7.f38709c && AbstractC5444k.m9023c(this.f38710d, c9190v7.f38710d) && this.f38711e == c9190v7.f38711e;
    }

    public final int hashCode() {
        int hashCode = ((((this.f38707a.hashCode() * 31) + this.f38708b) * 31) + (this.f38709c ? 1231 : 1237)) * 31;
        Integer num = this.f38710d;
        return ((hashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.f38711e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrowsePage(items=");
        sb.append(this.f38707a);
        sb.append(", page=");
        sb.append(this.f38708b);
        sb.append(", hasMore=");
        sb.append(this.f38709c);
        sb.append(", total=");
        sb.append(this.f38710d);
        sb.append(", totalIsLowerBound=");
        return AbstractC7166j.m12520n(")", sb, this.f38711e);
    }

    public C9190V7(List list, int i8, boolean z8, Integer num, boolean z9) {
        this.f38707a = list;
        this.f38708b = i8;
        this.f38709c = z8;
        this.f38710d = num;
        this.f38711e = z9;
    }
}
