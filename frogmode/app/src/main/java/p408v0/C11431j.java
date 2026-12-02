package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.j */
/* loaded from: classes3.dex */
public final class C11431j extends AbstractC11413C {

    /* renamed from: c */
    public final float f48564c;

    /* renamed from: d */
    public final float f48565d;

    /* renamed from: e */
    public final float f48566e;

    /* renamed from: f */
    public final boolean f48567f;

    /* renamed from: g */
    public final boolean f48568g;

    /* renamed from: h */
    public final float f48569h;

    /* renamed from: i */
    public final float f48570i;

    public C11431j(float f8, float f9, float f10, boolean z8, boolean z9, float f11, float f12) {
        super(3);
        this.f48564c = f8;
        this.f48565d = f9;
        this.f48566e = f10;
        this.f48567f = z8;
        this.f48568g = z9;
        this.f48569h = f11;
        this.f48570i = f12;
    }

    /* renamed from: a */
    public final float m18653a() {
        return this.f48569h;
    }

    /* renamed from: b */
    public final float m18654b() {
        return this.f48570i;
    }

    /* renamed from: c */
    public final float m18655c() {
        return this.f48564c;
    }

    /* renamed from: d */
    public final float m18656d() {
        return this.f48566e;
    }

    /* renamed from: e */
    public final float m18657e() {
        return this.f48565d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11431j)) {
            return false;
        }
        C11431j c11431j = (C11431j) obj;
        return Float.compare(this.f48564c, c11431j.f48564c) == 0 && Float.compare(this.f48565d, c11431j.f48565d) == 0 && Float.compare(this.f48566e, c11431j.f48566e) == 0 && this.f48567f == c11431j.f48567f && this.f48568g == c11431j.f48568g && Float.compare(this.f48569h, c11431j.f48569h) == 0 && Float.compare(this.f48570i, c11431j.f48570i) == 0;
    }

    /* renamed from: f */
    public final boolean m18658f() {
        return this.f48567f;
    }

    /* renamed from: g */
    public final boolean m18659g() {
        return this.f48568g;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48570i) + AbstractC10980c.m17928j(this.f48569h, (((AbstractC10980c.m17928j(this.f48566e, AbstractC10980c.m17928j(this.f48565d, Float.floatToIntBits(this.f48564c) * 31, 31), 31) + (this.f48567f ? 1231 : 1237)) * 31) + (this.f48568g ? 1231 : 1237)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.f48564c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f48565d);
        sb.append(", theta=");
        sb.append(this.f48566e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f48567f);
        sb.append(", isPositiveArc=");
        sb.append(this.f48568g);
        sb.append(", arcStartX=");
        sb.append(this.f48569h);
        sb.append(", arcStartY=");
        return AbstractC10980c.m17933o(sb, this.f48570i, ')');
    }
}
