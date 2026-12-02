package p091K4;

import p008B.AbstractC0203L;

/* renamed from: K4.Ac */
/* loaded from: classes3.dex */
public final class C2006Ac {

    /* renamed from: a */
    public final int f7247a;

    /* renamed from: b */
    public final int f7248b;

    /* renamed from: c */
    public final int f7249c;

    public C2006Ac(int i8, int i9, int i10) {
        this.f7247a = i8;
        this.f7248b = i9;
        this.f7249c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2006Ac)) {
            return false;
        }
        C2006Ac c2006Ac = (C2006Ac) obj;
        return this.f7247a == c2006Ac.f7247a && this.f7248b == c2006Ac.f7248b && this.f7249c == c2006Ac.f7249c;
    }

    public final int hashCode() {
        return (((this.f7247a * 31) + this.f7248b) * 31) + this.f7249c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeHead(start=");
        sb.append(this.f7247a);
        sb.append(", end=");
        sb.append(this.f7248b);
        sb.append(", number=");
        return AbstractC0203L.m514o(sb, this.f7249c, ")");
    }
}
