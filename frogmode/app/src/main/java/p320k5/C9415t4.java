package p320k5;

import java.math.BigDecimal;
import p195W6.AbstractC5444k;

/* renamed from: k5.t4 */
/* loaded from: classes3.dex */
public final class C9415t4 {

    /* renamed from: a */
    public final int f39759a;

    /* renamed from: b */
    public final int f39760b;

    /* renamed from: c */
    public final BigDecimal f39761c;

    public C9415t4(int i8, int i9, BigDecimal bigDecimal) {
        this.f39759a = i8;
        this.f39760b = i9;
        this.f39761c = bigDecimal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9415t4)) {
            return false;
        }
        C9415t4 c9415t4 = (C9415t4) obj;
        return this.f39759a == c9415t4.f39759a && this.f39760b == c9415t4.f39760b && AbstractC5444k.m9023c(this.f39761c, c9415t4.f39761c);
    }

    public final int hashCode() {
        return this.f39761c.hashCode() + (((this.f39759a * 31) + this.f39760b) * 31);
    }

    public final String toString() {
        return "MangaCatalogCoverage(numberedChapters=" + this.f39759a + ", totalEntries=" + this.f39760b + ", latestChapter=" + this.f39761c + ")";
    }
}
