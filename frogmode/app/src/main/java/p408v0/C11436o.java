package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.o */
/* loaded from: classes.dex */
public final class C11436o extends AbstractC11413C {

    /* renamed from: c */
    public final float f48581c;

    /* renamed from: d */
    public final float f48582d;

    public C11436o(float f8, float f9) {
        super(3);
        this.f48581c = f8;
        this.f48582d = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11436o)) {
            return false;
        }
        C11436o c11436o = (C11436o) obj;
        return Float.compare(this.f48581c, c11436o.f48581c) == 0 && Float.compare(this.f48582d, c11436o.f48582d) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48582d) + (Float.floatToIntBits(this.f48581c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.f48581c);
        sb.append(", y=");
        return AbstractC10980c.m17933o(sb, this.f48582d, ')');
    }
}
