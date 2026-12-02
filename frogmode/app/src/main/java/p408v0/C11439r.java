package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.r */
/* loaded from: classes3.dex */
public final class C11439r extends AbstractC11413C {

    /* renamed from: c */
    public final float f48591c;

    /* renamed from: d */
    public final float f48592d;

    public C11439r(float f8, float f9) {
        super(1);
        this.f48591c = f8;
        this.f48592d = f9;
    }

    /* renamed from: a */
    public final float m18664a() {
        return this.f48591c;
    }

    /* renamed from: b */
    public final float m18665b() {
        return this.f48592d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11439r)) {
            return false;
        }
        C11439r c11439r = (C11439r) obj;
        return Float.compare(this.f48591c, c11439r.f48591c) == 0 && Float.compare(this.f48592d, c11439r.f48592d) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48592d) + (Float.floatToIntBits(this.f48591c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.f48591c);
        sb.append(", y=");
        return AbstractC10980c.m17933o(sb, this.f48592d, ')');
    }
}
