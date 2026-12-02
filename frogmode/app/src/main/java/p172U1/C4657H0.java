package p172U1;

import p199X1.AbstractC5617G;

/* renamed from: U1.H0 */
/* loaded from: classes3.dex */
public final class C4657H0 {

    /* renamed from: d */
    public static final C4657H0 f18078d = new C4657H0(0, 0);

    /* renamed from: e */
    public static final String f18079e;

    /* renamed from: f */
    public static final String f18080f;

    /* renamed from: g */
    public static final String f18081g;

    /* renamed from: a */
    public final int f18082a;

    /* renamed from: b */
    public final int f18083b;

    /* renamed from: c */
    public final float f18084c;

    static {
        String str = AbstractC5617G.f22445a;
        f18079e = Integer.toString(0, 36);
        f18080f = Integer.toString(1, 36);
        f18081g = Integer.toString(3, 36);
    }

    public C4657H0(int i8, int i9) {
        this(1.0f, i8, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4657H0) {
            C4657H0 c4657h0 = (C4657H0) obj;
            if (this.f18082a == c4657h0.f18082a && this.f18083b == c4657h0.f18083b && this.f18084c == c4657h0.f18084c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f18084c) + ((((217 + this.f18082a) * 31) + this.f18083b) * 31);
    }

    public C4657H0(float f8, int i8, int i9) {
        this.f18082a = i8;
        this.f18083b = i9;
        this.f18084c = f8;
    }
}
