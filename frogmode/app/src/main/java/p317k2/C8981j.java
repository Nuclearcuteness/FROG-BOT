package p317k2;

import p159S4.AbstractC4069E1;
import p199X1.AbstractC5619b;

/* renamed from: k2.j */
/* loaded from: classes3.dex */
public final class C8981j {

    /* renamed from: a */
    public final long f37608a;

    /* renamed from: b */
    public final long f37609b;

    /* renamed from: c */
    public final String f37610c;

    /* renamed from: d */
    public int f37611d;

    public C8981j(long j8, long j9, String str) {
        this.f37610c = str == null ? "" : str;
        this.f37608a = j8;
        this.f37609b = j9;
    }

    /* renamed from: a */
    public final C8981j m15073a(C8981j c8981j, String str) {
        C8981j c8981j2;
        long j8;
        String m9325E = AbstractC5619b.m9325E(str, this.f37610c);
        if (c8981j == null || !m9325E.equals(AbstractC5619b.m9325E(str, c8981j.f37610c))) {
            return null;
        }
        long j9 = c8981j.f37609b;
        long j10 = this.f37609b;
        if (j10 != -1) {
            j8 = -1;
            long j11 = this.f37608a;
            c8981j2 = null;
            if (j11 + j10 == c8981j.f37608a) {
                if (j9 != -1) {
                    j8 = j10 + j9;
                }
                return new C8981j(j11, j8, m9325E);
            }
        } else {
            c8981j2 = null;
            j8 = -1;
        }
        if (j9 == j8) {
            return c8981j2;
        }
        long j12 = c8981j.f37608a;
        if (j12 + j9 != this.f37608a) {
            return c8981j2;
        }
        if (j10 != j8) {
            j8 = j9 + j10;
        }
        return new C8981j(j12, j8, m9325E);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8981j.class == obj.getClass()) {
            C8981j c8981j = (C8981j) obj;
            if (this.f37608a == c8981j.f37608a && this.f37609b == c8981j.f37609b && this.f37610c.equals(c8981j.f37610c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f37611d == 0) {
            this.f37611d = this.f37610c.hashCode() + ((((527 + ((int) this.f37608a)) * 31) + ((int) this.f37609b)) * 31);
        }
        return this.f37611d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.f37610c);
        sb.append(", start=");
        sb.append(this.f37608a);
        sb.append(", length=");
        return AbstractC4069E1.m7230p(this.f37609b, ")", sb);
    }
}
