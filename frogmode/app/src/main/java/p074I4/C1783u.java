package p074I4;

import p414v7.AbstractC11572P;

/* renamed from: I4.u */
/* loaded from: classes3.dex */
public final class C1783u {
    public static final C1782t Companion = new C1782t();

    /* renamed from: a */
    public final int f6353a;

    /* renamed from: b */
    public final double f6354b;

    public /* synthetic */ C1783u(double d8, int i8, int i9) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C1781s.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6353a = i9;
        this.f6354b = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1783u)) {
            return false;
        }
        C1783u c1783u = (C1783u) obj;
        return this.f6353a == c1783u.f6353a && Double.compare(this.f6354b, c1783u.f6354b) == 0;
    }

    public final int hashCode() {
        int i8 = this.f6353a * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f6354b);
        return i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final String toString() {
        return "StoredFeedback(id=" + this.f6353a + ", weight=" + this.f6354b + ")";
    }

    public C1783u(double d8, int i8) {
        this.f6353a = i8;
        this.f6354b = d8;
    }
}
