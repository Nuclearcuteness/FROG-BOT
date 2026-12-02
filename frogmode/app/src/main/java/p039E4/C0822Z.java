package p039E4;

import p414v7.AbstractC11572P;

/* renamed from: E4.Z */
/* loaded from: classes3.dex */
public final class C0822Z {
    public static final C0821Y Companion = new C0821Y();

    /* renamed from: a */
    public final int f2968a;

    /* renamed from: b */
    public final double f2969b;

    public /* synthetic */ C0822Z(double d8, int i8, int i9) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C0820X.INSTANCE.getDescriptor());
            throw null;
        }
        this.f2968a = i9;
        this.f2969b = d8;
    }

    /* renamed from: a */
    public final int m1881a() {
        return this.f2968a;
    }

    /* renamed from: b */
    public final double m1882b() {
        return this.f2969b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0822Z)) {
            return false;
        }
        C0822Z c0822z = (C0822Z) obj;
        return this.f2968a == c0822z.f2968a && Double.compare(this.f2969b, c0822z.f2969b) == 0;
    }

    public final int hashCode() {
        int i8 = this.f2968a * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f2969b);
        return i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final String toString() {
        return "RemoteListScore(anilistId=" + this.f2968a + ", score=" + this.f2969b + ")";
    }

    public C0822Z(double d8, int i8) {
        this.f2968a = i8;
        this.f2969b = d8;
    }
}
