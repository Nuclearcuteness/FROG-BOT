package p320k5;

import java.math.BigDecimal;
import java.math.BigInteger;
import p193W4.C5411w;
import p195W6.AbstractC5444k;

/* renamed from: k5.w4 */
/* loaded from: classes3.dex */
public final class C9442w4 {

    /* renamed from: a */
    public final int f39868a;

    /* renamed from: b */
    public final C5411w f39869b;

    /* renamed from: c */
    public final BigDecimal f39870c;

    /* renamed from: d */
    public final String f39871d;

    /* renamed from: e */
    public final String f39872e;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C9442w4(int i8, C5411w c5411w, BigDecimal bigDecimal) {
        String str;
        this.f39868a = i8;
        this.f39869b = c5411w;
        this.f39870c = bigDecimal;
        if (bigDecimal != null) {
            BigDecimal bigDecimal2 = bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros();
            if (bigDecimal2 != null) {
                str = bigDecimal2.toPlainString();
                this.f39871d = str == null ? "" : str;
                this.f39872e = AbstractC9202X1.m15361b(c5411w.f22017a);
            }
        }
        str = null;
        this.f39871d = str == null ? "" : str;
        this.f39872e = AbstractC9202X1.m15361b(c5411w.f22017a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9442w4)) {
            return false;
        }
        C9442w4 c9442w4 = (C9442w4) obj;
        return this.f39868a == c9442w4.f39868a && AbstractC5444k.m9023c(this.f39869b, c9442w4.f39869b) && AbstractC5444k.m9023c(this.f39870c, c9442w4.f39870c);
    }

    public final int hashCode() {
        int hashCode = (this.f39869b.hashCode() + (this.f39868a * 31)) * 31;
        BigDecimal bigDecimal = this.f39870c;
        return hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode());
    }

    public final String toString() {
        return "MangaChapterEntry(sourceIndex=" + this.f39868a + ", chapter=" + this.f39869b + ", number=" + this.f39870c + ")";
    }
}
