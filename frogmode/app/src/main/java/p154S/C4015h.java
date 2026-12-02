package p154S;

import p395t2.AbstractC10980c;

/* renamed from: S.h */
/* loaded from: classes.dex */
public final class C4015h {

    /* renamed from: a */
    public final float f14747a;

    /* renamed from: b */
    public final float f14748b;

    /* renamed from: c */
    public final float f14749c;

    /* renamed from: d */
    public final float f14750d;

    public C4015h(float f8, float f9, float f10, float f11) {
        this.f14747a = f8;
        this.f14748b = f9;
        this.f14749c = f10;
        this.f14750d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4015h)) {
            return false;
        }
        C4015h c4015h = (C4015h) obj;
        return this.f14747a == c4015h.f14747a && this.f14748b == c4015h.f14748b && this.f14749c == c4015h.f14749c && this.f14750d == c4015h.f14750d;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f14750d) + AbstractC10980c.m17928j(this.f14749c, AbstractC10980c.m17928j(this.f14748b, Float.floatToIntBits(this.f14747a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.f14747a);
        sb.append(", focusedAlpha=");
        sb.append(this.f14748b);
        sb.append(", hoveredAlpha=");
        sb.append(this.f14749c);
        sb.append(", pressedAlpha=");
        return AbstractC10980c.m17933o(sb, this.f14750d, ')');
    }
}
