package p399u;

import p271f3.AbstractC7166j;
import p359p0.C10529f0;
import p407v.C11326B0;

/* renamed from: u.V */
/* loaded from: classes.dex */
public final class C11167V {

    /* renamed from: a */
    public final float f47512a;

    /* renamed from: b */
    public final long f47513b;

    /* renamed from: c */
    public final C11326B0 f47514c;

    public C11167V(float f8, long j8, C11326B0 c11326b0) {
        this.f47512a = f8;
        this.f47513b = j8;
        this.f47514c = c11326b0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11167V)) {
            return false;
        }
        C11167V c11167v = (C11167V) obj;
        return Float.compare(this.f47512a, c11167v.f47512a) == 0 && C10529f0.m17025a(this.f47513b, c11167v.f47513b) && this.f47514c.equals(c11167v.f47514c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.f47512a) * 31;
        int i8 = C10529f0.f44684c;
        return this.f47514c.hashCode() + ((AbstractC7166j.m12518l(this.f47513b) + floatToIntBits) * 31);
    }

    public final String toString() {
        return "Scale(scale=" + this.f47512a + ", transformOrigin=" + ((Object) C10529f0.m17028d(this.f47513b)) + ", animationSpec=" + this.f47514c + ')';
    }
}
