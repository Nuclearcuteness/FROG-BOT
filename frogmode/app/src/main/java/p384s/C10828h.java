package p384s;

import p188W.AbstractC5147m;

/* renamed from: s.h */
/* loaded from: classes3.dex */
public final class C10828h {

    /* renamed from: a */
    public final long f46051a;

    /* renamed from: a */
    public static long m17389a(int i8, int i9) {
        return (i9 & 4294967295L) | (i8 << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10828h) {
            return this.f46051a == ((C10828h) obj).f46051a;
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f46051a;
        return (int) (j8 ^ (j8 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j8 = this.f46051a;
        sb.append((int) (j8 >> 32));
        sb.append(", ");
        return AbstractC5147m.m8446q(sb, (int) (j8 & 4294967295L), ')');
    }
}
