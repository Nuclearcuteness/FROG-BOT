package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.w */
/* loaded from: classes.dex */
public final class C11444w extends AbstractC11413C {

    /* renamed from: c */
    public final float f48609c;

    /* renamed from: d */
    public final float f48610d;

    public C11444w(float f8, float f9) {
        super(3);
        this.f48609c = f8;
        this.f48610d = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11444w)) {
            return false;
        }
        C11444w c11444w = (C11444w) obj;
        return Float.compare(this.f48609c, c11444w.f48609c) == 0 && Float.compare(this.f48610d, c11444w.f48610d) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48610d) + (Float.floatToIntBits(this.f48609c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.f48609c);
        sb.append(", dy=");
        return AbstractC10980c.m17933o(sb, this.f48610d, ')');
    }
}
