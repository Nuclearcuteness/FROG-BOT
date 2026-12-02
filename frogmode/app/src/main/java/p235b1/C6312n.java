package p235b1;

import p395t2.AbstractC10980c;

/* renamed from: b1.n */
/* loaded from: classes.dex */
public final class C6312n {

    /* renamed from: c */
    public static final C6312n f25497c = new C6312n(1.0f, 0.0f);

    /* renamed from: a */
    public final float f25498a;

    /* renamed from: b */
    public final float f25499b;

    public C6312n(float f8, float f9) {
        this.f25498a = f8;
        this.f25499b = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6312n)) {
            return false;
        }
        C6312n c6312n = (C6312n) obj;
        return this.f25498a == c6312n.f25498a && this.f25499b == c6312n.f25499b;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f25499b) + (Float.floatToIntBits(this.f25498a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.f25498a);
        sb.append(", skewX=");
        return AbstractC10980c.m17933o(sb, this.f25499b, ')');
    }
}
