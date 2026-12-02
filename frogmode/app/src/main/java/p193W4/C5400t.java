package p193W4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: W4.t */
/* loaded from: classes3.dex */
public final class C5400t {

    /* renamed from: a */
    public final List f21976a;

    /* renamed from: b */
    public final int f21977b;

    /* renamed from: c */
    public final boolean f21978c;

    /* renamed from: d */
    public final int f21979d;

    public C5400t(List list, boolean z8, int i8, int i9) {
        AbstractC5444k.m9028h(list, "titles");
        this.f21976a = list;
        this.f21977b = i8;
        this.f21978c = z8;
        this.f21979d = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5400t)) {
            return false;
        }
        C5400t c5400t = (C5400t) obj;
        return AbstractC5444k.m9023c(this.f21976a, c5400t.f21976a) && this.f21977b == c5400t.f21977b && this.f21978c == c5400t.f21978c && this.f21979d == c5400t.f21979d;
    }

    public final int hashCode() {
        return (((((this.f21976a.hashCode() * 31) + this.f21977b) * 31) + (this.f21978c ? 1231 : 1237)) * 31) + this.f21979d;
    }

    public final String toString() {
        return "MangaCatalogPage(titles=" + this.f21976a + ", page=" + this.f21977b + ", hasNextPage=" + this.f21978c + ", total=" + this.f21979d + ")";
    }
}
