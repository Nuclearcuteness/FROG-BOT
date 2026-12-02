package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.m */
/* loaded from: classes.dex */
public final class C11434m extends AbstractC11413C {

    /* renamed from: c */
    public final float f48578c;

    public C11434m(float f8) {
        super(3);
        this.f48578c = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11434m) && Float.compare(this.f48578c, ((C11434m) obj).f48578c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48578c);
    }

    public final String toString() {
        return AbstractC10980c.m17933o(new StringBuilder("HorizontalTo(x="), this.f48578c, ')');
    }
}
