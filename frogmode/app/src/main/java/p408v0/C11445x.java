package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.x */
/* loaded from: classes3.dex */
public final class C11445x extends AbstractC11413C {

    /* renamed from: c */
    public final float f48611c;

    /* renamed from: d */
    public final float f48612d;

    /* renamed from: e */
    public final float f48613e;

    /* renamed from: f */
    public final float f48614f;

    public C11445x(float f8, float f9, float f10, float f11) {
        super(1);
        this.f48611c = f8;
        this.f48612d = f9;
        this.f48613e = f10;
        this.f48614f = f11;
    }

    /* renamed from: a */
    public final float m18673a() {
        return this.f48611c;
    }

    /* renamed from: b */
    public final float m18674b() {
        return this.f48613e;
    }

    /* renamed from: c */
    public final float m18675c() {
        return this.f48612d;
    }

    /* renamed from: d */
    public final float m18676d() {
        return this.f48614f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11445x)) {
            return false;
        }
        C11445x c11445x = (C11445x) obj;
        return Float.compare(this.f48611c, c11445x.f48611c) == 0 && Float.compare(this.f48612d, c11445x.f48612d) == 0 && Float.compare(this.f48613e, c11445x.f48613e) == 0 && Float.compare(this.f48614f, c11445x.f48614f) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48614f) + AbstractC10980c.m17928j(this.f48613e, AbstractC10980c.m17928j(this.f48612d, Float.floatToIntBits(this.f48611c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
        sb.append(this.f48611c);
        sb.append(", dy1=");
        sb.append(this.f48612d);
        sb.append(", dx2=");
        sb.append(this.f48613e);
        sb.append(", dy2=");
        return AbstractC10980c.m17933o(sb, this.f48614f, ')');
    }
}
