package p074I4;

import java.util.ArrayList;
import p008B.AbstractC0203L;

/* renamed from: I4.p */
/* loaded from: classes3.dex */
public final class C1778p {

    /* renamed from: a */
    public final int f6346a;

    /* renamed from: b */
    public final double f6347b;

    /* renamed from: c */
    public final ArrayList f6348c;

    /* renamed from: d */
    public final int f6349d;

    public C1778p(int i8, double d8, ArrayList arrayList, int i9) {
        this.f6346a = i8;
        this.f6347b = d8;
        this.f6348c = arrayList;
        this.f6349d = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1778p)) {
            return false;
        }
        C1778p c1778p = (C1778p) obj;
        return this.f6346a == c1778p.f6346a && Double.compare(this.f6347b, c1778p.f6347b) == 0 && this.f6348c.equals(c1778p.f6348c) && this.f6349d == c1778p.f6349d;
    }

    public final int hashCode() {
        int i8 = this.f6346a * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f6347b);
        return ((this.f6348c.hashCode() + ((i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31)) * 31) + this.f6349d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Seed(root=");
        sb.append(this.f6346a);
        sb.append(", weight=");
        sb.append(this.f6347b);
        sb.append(", members=");
        sb.append(this.f6348c);
        sb.append(", displayId=");
        return AbstractC0203L.m514o(sb, this.f6349d, ")");
    }
}
