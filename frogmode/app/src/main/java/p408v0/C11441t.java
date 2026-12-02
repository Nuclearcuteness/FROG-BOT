package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.t */
/* loaded from: classes.dex */
public final class C11441t extends AbstractC11413C {

    /* renamed from: c */
    public final float f48600c;

    /* renamed from: d */
    public final float f48601d;

    /* renamed from: e */
    public final float f48602e;

    /* renamed from: f */
    public final float f48603f;

    /* renamed from: g */
    public final float f48604g;

    /* renamed from: h */
    public final float f48605h;

    public C11441t(float f8, float f9, float f10, float f11, float f12, float f13) {
        super(2);
        this.f48600c = f8;
        this.f48601d = f9;
        this.f48602e = f10;
        this.f48603f = f11;
        this.f48604g = f12;
        this.f48605h = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11441t)) {
            return false;
        }
        C11441t c11441t = (C11441t) obj;
        return Float.compare(this.f48600c, c11441t.f48600c) == 0 && Float.compare(this.f48601d, c11441t.f48601d) == 0 && Float.compare(this.f48602e, c11441t.f48602e) == 0 && Float.compare(this.f48603f, c11441t.f48603f) == 0 && Float.compare(this.f48604g, c11441t.f48604g) == 0 && Float.compare(this.f48605h, c11441t.f48605h) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48605h) + AbstractC10980c.m17928j(this.f48604g, AbstractC10980c.m17928j(this.f48603f, AbstractC10980c.m17928j(this.f48602e, AbstractC10980c.m17928j(this.f48601d, Float.floatToIntBits(this.f48600c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.f48600c);
        sb.append(", dy1=");
        sb.append(this.f48601d);
        sb.append(", dx2=");
        sb.append(this.f48602e);
        sb.append(", dy2=");
        sb.append(this.f48603f);
        sb.append(", dx3=");
        sb.append(this.f48604g);
        sb.append(", dy3=");
        return AbstractC10980c.m17933o(sb, this.f48605h, ')');
    }
}
