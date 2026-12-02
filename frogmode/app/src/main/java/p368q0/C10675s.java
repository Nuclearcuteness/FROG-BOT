package p368q0;

import p395t2.AbstractC10980c;

/* renamed from: q0.s */
/* loaded from: classes.dex */
public final class C10675s {

    /* renamed from: a */
    public final float f45486a;

    /* renamed from: b */
    public final float f45487b;

    public C10675s(float f8, float f9) {
        this.f45486a = f8;
        this.f45487b = f9;
    }

    /* renamed from: a */
    public final float[] m17168a() {
        float f8 = this.f45486a;
        float f9 = this.f45487b;
        return new float[]{f8 / f9, 1.0f, ((1.0f - f8) - f9) / f9};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10675s)) {
            return false;
        }
        C10675s c10675s = (C10675s) obj;
        return Float.compare(this.f45486a, c10675s.f45486a) == 0 && Float.compare(this.f45487b, c10675s.f45487b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f45487b) + (Float.floatToIntBits(this.f45486a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.f45486a);
        sb.append(", y=");
        return AbstractC10980c.m17933o(sb, this.f45487b, ')');
    }
}
