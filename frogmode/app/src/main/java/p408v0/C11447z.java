package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.z */
/* loaded from: classes3.dex */
public final class C11447z extends AbstractC11413C {

    /* renamed from: c */
    public final float f48619c;

    /* renamed from: d */
    public final float f48620d;

    public C11447z(float f8, float f9) {
        super(1);
        this.f48619c = f8;
        this.f48620d = f9;
    }

    /* renamed from: a */
    public final float m18677a() {
        return this.f48619c;
    }

    /* renamed from: b */
    public final float m18678b() {
        return this.f48620d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11447z)) {
            return false;
        }
        C11447z c11447z = (C11447z) obj;
        return Float.compare(this.f48619c, c11447z.f48619c) == 0 && Float.compare(this.f48620d, c11447z.f48620d) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48620d) + (Float.floatToIntBits(this.f48619c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.f48619c);
        sb.append(", dy=");
        return AbstractC10980c.m17933o(sb, this.f48620d, ')');
    }
}
