package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.v */
/* loaded from: classes.dex */
public final class C11443v extends AbstractC11413C {

    /* renamed from: c */
    public final float f48607c;

    /* renamed from: d */
    public final float f48608d;

    public C11443v(float f8, float f9) {
        super(3);
        this.f48607c = f8;
        this.f48608d = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11443v)) {
            return false;
        }
        C11443v c11443v = (C11443v) obj;
        return Float.compare(this.f48607c, c11443v.f48607c) == 0 && Float.compare(this.f48608d, c11443v.f48608d) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48608d) + (Float.floatToIntBits(this.f48607c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.f48607c);
        sb.append(", dy=");
        return AbstractC10980c.m17933o(sb, this.f48608d, ')');
    }
}
