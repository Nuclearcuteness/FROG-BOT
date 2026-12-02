package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.y */
/* loaded from: classes.dex */
public final class C11446y extends AbstractC11413C {

    /* renamed from: c */
    public final float f48615c;

    /* renamed from: d */
    public final float f48616d;

    /* renamed from: e */
    public final float f48617e;

    /* renamed from: f */
    public final float f48618f;

    public C11446y(float f8, float f9, float f10, float f11) {
        super(2);
        this.f48615c = f8;
        this.f48616d = f9;
        this.f48617e = f10;
        this.f48618f = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11446y)) {
            return false;
        }
        C11446y c11446y = (C11446y) obj;
        return Float.compare(this.f48615c, c11446y.f48615c) == 0 && Float.compare(this.f48616d, c11446y.f48616d) == 0 && Float.compare(this.f48617e, c11446y.f48617e) == 0 && Float.compare(this.f48618f, c11446y.f48618f) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48618f) + AbstractC10980c.m17928j(this.f48617e, AbstractC10980c.m17928j(this.f48616d, Float.floatToIntBits(this.f48615c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.f48615c);
        sb.append(", dy1=");
        sb.append(this.f48616d);
        sb.append(", dx2=");
        sb.append(this.f48617e);
        sb.append(", dy2=");
        return AbstractC10980c.m17933o(sb, this.f48618f, ')');
    }
}
