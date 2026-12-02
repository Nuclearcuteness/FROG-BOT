package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.a5 */
/* loaded from: classes3.dex */
public final class C9233a5 {

    /* renamed from: a */
    public final Integer f38911a;

    /* renamed from: b */
    public final boolean f38912b;

    /* renamed from: d */
    public int f38914d;

    /* renamed from: c */
    public int f38913c = 1;

    /* renamed from: e */
    public boolean f38915e = true;

    /* renamed from: f */
    public int f38916f = 0;

    /* renamed from: g */
    public int f38917g = 1;

    /* renamed from: h */
    public C9190V7 f38918h = null;

    public C9233a5(int i8, Integer num, boolean z8) {
        this.f38911a = num;
        this.f38912b = z8;
        this.f38914d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9233a5)) {
            return false;
        }
        C9233a5 c9233a5 = (C9233a5) obj;
        return AbstractC5444k.m9023c(this.f38911a, c9233a5.f38911a) && this.f38912b == c9233a5.f38912b && this.f38913c == c9233a5.f38913c && this.f38914d == c9233a5.f38914d && this.f38915e == c9233a5.f38915e && this.f38916f == c9233a5.f38916f && this.f38917g == c9233a5.f38917g && AbstractC5444k.m9023c(this.f38918h, c9233a5.f38918h);
    }

    public final int hashCode() {
        Integer num = this.f38911a;
        int hashCode = (((((((((((((num == null ? 0 : num.hashCode()) * 31) + (this.f38912b ? 1231 : 1237)) * 31) + this.f38913c) * 31) + this.f38914d) * 31) + (this.f38915e ? 1231 : 1237)) * 31) + this.f38916f) * 31) + this.f38917g) * 31;
        C9190V7 c9190v7 = this.f38918h;
        return hashCode + (c9190v7 != null ? c9190v7.hashCode() : 0);
    }

    public final String toString() {
        int i8 = this.f38913c;
        int i9 = this.f38914d;
        boolean z8 = this.f38915e;
        int i10 = this.f38916f;
        int i11 = this.f38917g;
        C9190V7 c9190v7 = this.f38918h;
        StringBuilder sb = new StringBuilder("DiscoverCursor(total=");
        sb.append(this.f38911a);
        sb.append(", totalIsLowerBound=");
        sb.append(this.f38912b);
        sb.append(", nextVirtualPage=");
        sb.append(i8);
        sb.append(", year=");
        sb.append(i9);
        sb.append(", futureRange=");
        sb.append(z8);
        sb.append(", month=");
        AbstractC5147m.m8424C(sb, i10, ", sourcePage=", i11, ", lastPage=");
        sb.append(c9190v7);
        sb.append(")");
        return sb.toString();
    }
}
