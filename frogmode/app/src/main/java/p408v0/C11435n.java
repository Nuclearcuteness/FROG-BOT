package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.n */
/* loaded from: classes.dex */
public final class C11435n extends AbstractC11413C {

    /* renamed from: c */
    public final float f48579c;

    /* renamed from: d */
    public final float f48580d;

    public C11435n(float f8, float f9) {
        super(3);
        this.f48579c = f8;
        this.f48580d = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11435n)) {
            return false;
        }
        C11435n c11435n = (C11435n) obj;
        return Float.compare(this.f48579c, c11435n.f48579c) == 0 && Float.compare(this.f48580d, c11435n.f48580d) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48580d) + (Float.floatToIntBits(this.f48579c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.f48579c);
        sb.append(", y=");
        return AbstractC10980c.m17933o(sb, this.f48580d, ')');
    }
}
