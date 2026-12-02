package p415w;

import p244c1.C6450e;
import p359p0.C10525d0;

/* renamed from: w.w */
/* loaded from: classes.dex */
public final class C11700w {

    /* renamed from: a */
    public final float f49528a;

    /* renamed from: b */
    public final C10525d0 f49529b;

    public C11700w(float f8, C10525d0 c10525d0) {
        this.f49528a = f8;
        this.f49529b = c10525d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11700w)) {
            return false;
        }
        C11700w c11700w = (C11700w) obj;
        return C6450e.m11067b(this.f49528a, c11700w.f49528a) && this.f49529b.equals(c11700w.f49529b);
    }

    public final int hashCode() {
        return this.f49529b.hashCode() + (Float.floatToIntBits(this.f49528a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) C6450e.m11068c(this.f49528a)) + ", brush=" + this.f49529b + ')';
    }
}
