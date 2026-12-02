package p437y4;

import p195W6.AbstractC5444k;

/* renamed from: y4.w */
/* loaded from: classes3.dex */
public final class C12252w {

    /* renamed from: a */
    public final float f51766a;

    /* renamed from: b */
    public final String f51767b;

    public C12252w(float f8, String str) {
        AbstractC5444k.m9028h(str, "label");
        this.f51766a = f8;
        this.f51767b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12252w)) {
            return false;
        }
        C12252w c12252w = (C12252w) obj;
        return Float.compare(this.f51766a, c12252w.f51766a) == 0 && AbstractC5444k.m9023c(this.f51767b, c12252w.f51767b);
    }

    public final int hashCode() {
        return this.f51767b.hashCode() + (Float.floatToIntBits(this.f51766a) * 31);
    }

    public final String toString() {
        return "Progress(fraction=" + this.f51766a + ", label=" + this.f51767b + ")";
    }
}
