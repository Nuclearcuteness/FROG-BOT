package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.B */
/* loaded from: classes.dex */
public final class C11412B extends AbstractC11413C {

    /* renamed from: c */
    public final float f48432c;

    public C11412B(float f8) {
        super(3);
        this.f48432c = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11412B) && Float.compare(this.f48432c, ((C11412B) obj).f48432c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48432c);
    }

    public final String toString() {
        return AbstractC10980c.m17933o(new StringBuilder("VerticalTo(y="), this.f48432c, ')');
    }
}
