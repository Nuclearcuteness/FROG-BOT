package p193W4;

import p271f3.AbstractC7166j;

/* renamed from: W4.d0 */
/* loaded from: classes3.dex */
public final class C5337d0 {

    /* renamed from: a */
    public final int f21619a;

    /* renamed from: b */
    public final int f21620b;

    /* renamed from: c */
    public final boolean f21621c;

    public C5337d0(int i8, int i9, boolean z8) {
        this.f21619a = i8;
        this.f21620b = i9;
        this.f21621c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5337d0)) {
            return false;
        }
        C5337d0 c5337d0 = (C5337d0) obj;
        return this.f21619a == c5337d0.f21619a && this.f21620b == c5337d0.f21620b && this.f21621c == c5337d0.f21621c;
    }

    public final int hashCode() {
        return (((this.f21619a * 31) + this.f21620b) * 31) + (this.f21621c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CatalogPageInfo(total=");
        sb.append(this.f21619a);
        sb.append(", currentPage=");
        sb.append(this.f21620b);
        sb.append(", hasNextPage=");
        return AbstractC7166j.m12520n(")", sb, this.f21621c);
    }
}
