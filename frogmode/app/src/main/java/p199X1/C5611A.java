package p199X1;

import p129P.AbstractC3489c;

/* renamed from: X1.A */
/* loaded from: classes3.dex */
public final class C5611A {

    /* renamed from: c */
    public static final C5611A f22432c = new C5611A(-1, -1);

    /* renamed from: a */
    public final int f22433a;

    /* renamed from: b */
    public final int f22434b;

    static {
        new C5611A(0, 0);
    }

    public C5611A(int i8, int i9) {
        AbstractC3489c.m6489z((i8 == -1 || i8 >= 0) && (i9 == -1 || i9 >= 0));
        this.f22433a = i8;
        this.f22434b = i9;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5611A) {
            C5611A c5611a = (C5611A) obj;
            if (this.f22433a == c5611a.f22433a && this.f22434b == c5611a.f22434b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = this.f22433a;
        return ((i8 >>> 16) | (i8 << 16)) ^ this.f22434b;
    }

    public final String toString() {
        return this.f22433a + "x" + this.f22434b;
    }
}
