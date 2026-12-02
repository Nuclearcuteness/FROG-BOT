package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.q */
/* loaded from: classes.dex */
public final class C11438q extends AbstractC11413C {

    /* renamed from: c */
    public final float f48587c;

    /* renamed from: d */
    public final float f48588d;

    /* renamed from: e */
    public final float f48589e;

    /* renamed from: f */
    public final float f48590f;

    public C11438q(float f8, float f9, float f10, float f11) {
        super(2);
        this.f48587c = f8;
        this.f48588d = f9;
        this.f48589e = f10;
        this.f48590f = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11438q)) {
            return false;
        }
        C11438q c11438q = (C11438q) obj;
        return Float.compare(this.f48587c, c11438q.f48587c) == 0 && Float.compare(this.f48588d, c11438q.f48588d) == 0 && Float.compare(this.f48589e, c11438q.f48589e) == 0 && Float.compare(this.f48590f, c11438q.f48590f) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48590f) + AbstractC10980c.m17928j(this.f48589e, AbstractC10980c.m17928j(this.f48588d, Float.floatToIntBits(this.f48587c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.f48587c);
        sb.append(", y1=");
        sb.append(this.f48588d);
        sb.append(", x2=");
        sb.append(this.f48589e);
        sb.append(", y2=");
        return AbstractC10980c.m17933o(sb, this.f48590f, ')');
    }
}
