package p284g7;

import java.io.Serializable;
import p195W6.AbstractC5444k;
import p248c5.AbstractC6537b;
import p266e7.AbstractC7056w;
import p271f3.AbstractC7166j;

/* renamed from: g7.a */
/* loaded from: classes.dex */
public final class C7519a implements Comparable, Serializable {

    /* renamed from: o */
    public static final C7519a f30989o = new C7519a(0, 0);

    /* renamed from: m */
    public final long f30990m;

    /* renamed from: n */
    public final long f30991n;

    public C7519a(long j8, long j9) {
        this.f30990m = j8;
        this.f30991n = j9;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int compare;
        int compare2;
        C7519a c7519a = (C7519a) obj;
        AbstractC5444k.m9028h(c7519a, "other");
        long j8 = this.f30990m;
        long j9 = c7519a.f30990m;
        if (j8 != j9) {
            compare2 = Long.compare(j8 ^ Long.MIN_VALUE, j9 ^ Long.MIN_VALUE);
            return compare2;
        }
        compare = Long.compare(this.f30991n ^ Long.MIN_VALUE, c7519a.f30991n ^ Long.MIN_VALUE);
        return compare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7519a)) {
            return false;
        }
        C7519a c7519a = (C7519a) obj;
        return this.f30990m == c7519a.f30990m && this.f30991n == c7519a.f30991n;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f30990m ^ this.f30991n);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        AbstractC6537b.m11483B(this.f30990m, bArr, 0, 0, 4);
        bArr[8] = 45;
        AbstractC6537b.m11483B(this.f30990m, bArr, 9, 4, 6);
        bArr[13] = 45;
        AbstractC6537b.m11483B(this.f30990m, bArr, 14, 6, 8);
        bArr[18] = 45;
        AbstractC6537b.m11483B(this.f30991n, bArr, 19, 0, 2);
        bArr[23] = 45;
        AbstractC6537b.m11483B(this.f30991n, bArr, 24, 2, 8);
        return AbstractC7056w.m12397z0(bArr);
    }
}
