package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.A */
/* loaded from: classes.dex */
public final class C11411A extends AbstractC11413C {

    /* renamed from: c */
    public final float f48431c;

    public C11411A(float f8) {
        super(3);
        this.f48431c = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11411A) && Float.compare(this.f48431c, ((C11411A) obj).f48431c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48431c);
    }

    public final String toString() {
        return AbstractC10980c.m17933o(new StringBuilder("RelativeVerticalTo(dy="), this.f48431c, ')');
    }
}
