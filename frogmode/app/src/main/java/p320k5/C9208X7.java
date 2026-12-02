package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.X7 */
/* loaded from: classes3.dex */
public final class C9208X7 {

    /* renamed from: a */
    public final Integer f38809a;

    /* renamed from: b */
    public final boolean f38810b;

    /* renamed from: d */
    public int f38812d;

    /* renamed from: c */
    public int f38811c = 1;

    /* renamed from: e */
    public int f38813e = 1;

    /* renamed from: f */
    public C9190V7 f38814f = null;

    public C9208X7(int i8, Integer num, boolean z8) {
        this.f38809a = num;
        this.f38810b = z8;
        this.f38812d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9208X7)) {
            return false;
        }
        C9208X7 c9208x7 = (C9208X7) obj;
        return AbstractC5444k.m9023c(this.f38809a, c9208x7.f38809a) && this.f38810b == c9208x7.f38810b && this.f38811c == c9208x7.f38811c && this.f38812d == c9208x7.f38812d && this.f38813e == c9208x7.f38813e && AbstractC5444k.m9023c(this.f38814f, c9208x7.f38814f);
    }

    public final int hashCode() {
        Integer num = this.f38809a;
        int hashCode = (((((((((num == null ? 0 : num.hashCode()) * 31) + (this.f38810b ? 1231 : 1237)) * 31) + this.f38811c) * 31) + this.f38812d) * 31) + this.f38813e) * 31;
        C9190V7 c9190v7 = this.f38814f;
        return hashCode + (c9190v7 != null ? c9190v7.hashCode() : 0);
    }

    public final String toString() {
        int i8 = this.f38811c;
        int i9 = this.f38812d;
        int i10 = this.f38813e;
        C9190V7 c9190v7 = this.f38814f;
        StringBuilder sb = new StringBuilder("YearCursor(total=");
        sb.append(this.f38809a);
        sb.append(", totalIsLowerBound=");
        sb.append(this.f38810b);
        sb.append(", nextVirtualPage=");
        sb.append(i8);
        sb.append(", year=");
        AbstractC5147m.m8424C(sb, i9, ", sourcePage=", i10, ", lastPage=");
        sb.append(c9190v7);
        sb.append(")");
        return sb.toString();
    }
}
