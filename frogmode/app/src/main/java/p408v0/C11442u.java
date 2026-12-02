package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.u */
/* loaded from: classes.dex */
public final class C11442u extends AbstractC11413C {

    /* renamed from: c */
    public final float f48606c;

    public C11442u(float f8) {
        super(3);
        this.f48606c = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11442u) && Float.compare(this.f48606c, ((C11442u) obj).f48606c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48606c);
    }

    public final String toString() {
        return AbstractC10980c.m17933o(new StringBuilder("RelativeHorizontalTo(dx="), this.f48606c, ')');
    }
}
