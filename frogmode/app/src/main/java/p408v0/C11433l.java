package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.l */
/* loaded from: classes.dex */
public final class C11433l extends AbstractC11413C {

    /* renamed from: c */
    public final float f48572c;

    /* renamed from: d */
    public final float f48573d;

    /* renamed from: e */
    public final float f48574e;

    /* renamed from: f */
    public final float f48575f;

    /* renamed from: g */
    public final float f48576g;

    /* renamed from: h */
    public final float f48577h;

    public C11433l(float f8, float f9, float f10, float f11, float f12, float f13) {
        super(2);
        this.f48572c = f8;
        this.f48573d = f9;
        this.f48574e = f10;
        this.f48575f = f11;
        this.f48576g = f12;
        this.f48577h = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11433l)) {
            return false;
        }
        C11433l c11433l = (C11433l) obj;
        return Float.compare(this.f48572c, c11433l.f48572c) == 0 && Float.compare(this.f48573d, c11433l.f48573d) == 0 && Float.compare(this.f48574e, c11433l.f48574e) == 0 && Float.compare(this.f48575f, c11433l.f48575f) == 0 && Float.compare(this.f48576g, c11433l.f48576g) == 0 && Float.compare(this.f48577h, c11433l.f48577h) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48577h) + AbstractC10980c.m17928j(this.f48576g, AbstractC10980c.m17928j(this.f48575f, AbstractC10980c.m17928j(this.f48574e, AbstractC10980c.m17928j(this.f48573d, Float.floatToIntBits(this.f48572c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.f48572c);
        sb.append(", y1=");
        sb.append(this.f48573d);
        sb.append(", x2=");
        sb.append(this.f48574e);
        sb.append(", y2=");
        sb.append(this.f48575f);
        sb.append(", x3=");
        sb.append(this.f48576g);
        sb.append(", y3=");
        return AbstractC10980c.m17933o(sb, this.f48577h, ')');
    }
}
