package p437y4;

import p414v7.AbstractC11572P;

/* renamed from: y4.I1 */
/* loaded from: classes3.dex */
public final class C12141I1 {
    public static final C12138H1 Companion = new C12138H1();

    /* renamed from: a */
    public final double f51213a;

    /* renamed from: b */
    public final double f51214b;

    /* renamed from: c */
    public final int f51215c;

    public /* synthetic */ C12141I1(double d8, double d9, int i8, int i9) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C12135G1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f51213a = d8;
        this.f51214b = d9;
        this.f51215c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12141I1)) {
            return false;
        }
        C12141I1 c12141i1 = (C12141I1) obj;
        return Double.compare(this.f51213a, c12141i1.f51213a) == 0 && Double.compare(this.f51214b, c12141i1.f51214b) == 0 && this.f51215c == c12141i1.f51215c;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f51213a);
        int i8 = ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31;
        long doubleToLongBits2 = Double.doubleToLongBits(this.f51214b);
        return ((i8 + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + this.f51215c;
    }

    public final String toString() {
        return "Stats(resolveMs=" + this.f51213a + ", success=" + this.f51214b + ", samples=" + this.f51215c + ")";
    }

    public C12141I1(double d8, double d9, int i8) {
        this.f51213a = d8;
        this.f51214b = d9;
        this.f51215c = i8;
    }
}
