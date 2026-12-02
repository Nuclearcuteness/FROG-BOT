package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.s */
/* loaded from: classes3.dex */
public final class C11440s extends AbstractC11413C {

    /* renamed from: c */
    public final float f48593c;

    /* renamed from: d */
    public final float f48594d;

    /* renamed from: e */
    public final float f48595e;

    /* renamed from: f */
    public final boolean f48596f;

    /* renamed from: g */
    public final boolean f48597g;

    /* renamed from: h */
    public final float f48598h;

    /* renamed from: i */
    public final float f48599i;

    public C11440s(float f8, float f9, float f10, boolean z8, boolean z9, float f11, float f12) {
        super(3);
        this.f48593c = f8;
        this.f48594d = f9;
        this.f48595e = f10;
        this.f48596f = z8;
        this.f48597g = z9;
        this.f48598h = f11;
        this.f48599i = f12;
    }

    /* renamed from: a */
    public final float m18666a() {
        return this.f48598h;
    }

    /* renamed from: b */
    public final float m18667b() {
        return this.f48599i;
    }

    /* renamed from: c */
    public final float m18668c() {
        return this.f48593c;
    }

    /* renamed from: d */
    public final float m18669d() {
        return this.f48595e;
    }

    /* renamed from: e */
    public final float m18670e() {
        return this.f48594d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11440s)) {
            return false;
        }
        C11440s c11440s = (C11440s) obj;
        return Float.compare(this.f48593c, c11440s.f48593c) == 0 && Float.compare(this.f48594d, c11440s.f48594d) == 0 && Float.compare(this.f48595e, c11440s.f48595e) == 0 && this.f48596f == c11440s.f48596f && this.f48597g == c11440s.f48597g && Float.compare(this.f48598h, c11440s.f48598h) == 0 && Float.compare(this.f48599i, c11440s.f48599i) == 0;
    }

    /* renamed from: f */
    public final boolean m18671f() {
        return this.f48596f;
    }

    /* renamed from: g */
    public final boolean m18672g() {
        return this.f48597g;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48599i) + AbstractC10980c.m17928j(this.f48598h, (((AbstractC10980c.m17928j(this.f48595e, AbstractC10980c.m17928j(this.f48594d, Float.floatToIntBits(this.f48593c) * 31, 31), 31) + (this.f48596f ? 1231 : 1237)) * 31) + (this.f48597g ? 1231 : 1237)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.f48593c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f48594d);
        sb.append(", theta=");
        sb.append(this.f48595e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f48596f);
        sb.append(", isPositiveArc=");
        sb.append(this.f48597g);
        sb.append(", arcStartDx=");
        sb.append(this.f48598h);
        sb.append(", arcStartDy=");
        return AbstractC10980c.m17933o(sb, this.f48599i, ')');
    }
}
