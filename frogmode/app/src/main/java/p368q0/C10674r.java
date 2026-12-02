package p368q0;

import p395t2.AbstractC10980c;

/* renamed from: q0.r */
/* loaded from: classes.dex */
public final class C10674r {

    /* renamed from: a */
    public final double f45479a;

    /* renamed from: b */
    public final double f45480b;

    /* renamed from: c */
    public final double f45481c;

    /* renamed from: d */
    public final double f45482d;

    /* renamed from: e */
    public final double f45483e;

    /* renamed from: f */
    public final double f45484f;

    /* renamed from: g */
    public final double f45485g;

    public /* synthetic */ C10674r(double d8, double d9, double d10, double d11, double d12) {
        this(d8, d9, d10, d11, d12, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10674r)) {
            return false;
        }
        C10674r c10674r = (C10674r) obj;
        return Double.compare(this.f45479a, c10674r.f45479a) == 0 && Double.compare(this.f45480b, c10674r.f45480b) == 0 && Double.compare(this.f45481c, c10674r.f45481c) == 0 && Double.compare(this.f45482d, c10674r.f45482d) == 0 && Double.compare(this.f45483e, c10674r.f45483e) == 0 && Double.compare(this.f45484f, c10674r.f45484f) == 0 && Double.compare(this.f45485g, c10674r.f45485g) == 0;
    }

    public final int hashCode() {
        return AbstractC10980c.m17927i(this.f45485g) + ((AbstractC10980c.m17927i(this.f45484f) + ((AbstractC10980c.m17927i(this.f45483e) + ((AbstractC10980c.m17927i(this.f45482d) + ((AbstractC10980c.m17927i(this.f45481c) + ((AbstractC10980c.m17927i(this.f45480b) + (AbstractC10980c.m17927i(this.f45479a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f45479a + ", a=" + this.f45480b + ", b=" + this.f45481c + ", c=" + this.f45482d + ", d=" + this.f45483e + ", e=" + this.f45484f + ", f=" + this.f45485g + ')';
    }

    public C10674r(double d8, double d9, double d10, double d11, double d12, double d13, double d14) {
        this.f45479a = d8;
        this.f45480b = d9;
        this.f45481c = d10;
        this.f45482d = d11;
        this.f45483e = d12;
        this.f45484f = d13;
        this.f45485g = d14;
        if (Double.isNaN(d9) || Double.isNaN(d10) || Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d8)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d12 < 0.0d || d12 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d12);
        }
        if (d12 == 0.0d && (d9 == 0.0d || d8 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d12 >= 1.0d && d11 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d9 == 0.0d || d8 == 0.0d) && d11 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d11 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d9 < 0.0d || d8 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
