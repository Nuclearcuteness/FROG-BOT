package p407v;

/* renamed from: v.d0 */
/* loaded from: classes.dex */
public final class C11366d0 {

    /* renamed from: a */
    public float f48237a;

    /* renamed from: b */
    public double f48238b;

    /* renamed from: c */
    public boolean f48239c;

    /* renamed from: d */
    public double f48240d;

    /* renamed from: e */
    public double f48241e;

    /* renamed from: f */
    public double f48242f;

    /* renamed from: g */
    public float f48243g;

    /* renamed from: a */
    public final long m18589a(float f8, float f9, long j8) {
        double cos;
        double d8;
        if (!this.f48239c) {
            if (this.f48237a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f10 = this.f48243g;
            double d9 = f10;
            double d10 = d9 * d9;
            if (f10 > 1.0f) {
                double d11 = this.f48238b;
                double d12 = d10 - 1;
                this.f48240d = (Math.sqrt(d12) * d11) + ((-f10) * d11);
                double d13 = -this.f48243g;
                double d14 = this.f48238b;
                this.f48241e = (d13 * d14) - (Math.sqrt(d12) * d14);
            } else if (f10 >= 0.0f && f10 < 1.0f) {
                this.f48242f = Math.sqrt(1 - d10) * this.f48238b;
            }
            this.f48239c = true;
        }
        float f11 = f8 - this.f48237a;
        double d15 = j8 / 1000.0d;
        float f12 = this.f48243g;
        if (f12 > 1.0f) {
            double d16 = f11;
            double d17 = this.f48241e;
            double d18 = ((d17 * d16) - f9) / (d17 - this.f48240d);
            double d19 = d16 - d18;
            d8 = (Math.exp(this.f48240d * d15) * d18) + (Math.exp(d17 * d15) * d19);
            double d20 = this.f48241e;
            double exp = Math.exp(d20 * d15) * d19 * d20;
            double d21 = this.f48240d;
            cos = (Math.exp(d21 * d15) * d18 * d21) + exp;
        } else if (f12 == 1.0f) {
            double d22 = this.f48238b;
            double d23 = f11;
            double d24 = (d22 * d23) + f9;
            double d25 = (d24 * d15) + d23;
            d8 = Math.exp((-d22) * d15) * d25;
            double exp2 = Math.exp((-this.f48238b) * d15) * d25;
            double d26 = -this.f48238b;
            cos = (exp2 * d26) + (Math.exp(d26 * d15) * d24);
        } else {
            double d27 = 1 / this.f48242f;
            double d28 = this.f48238b;
            double d29 = f11;
            double d30 = ((f12 * d28 * d29) + f9) * d27;
            double exp3 = Math.exp((-f12) * d28 * d15) * ((Math.sin(this.f48242f * d15) * d30) + (Math.cos(this.f48242f * d15) * d29));
            double d31 = this.f48238b;
            double d32 = (-d31) * exp3 * this.f48243g;
            double exp4 = Math.exp((-r7) * d31 * d15);
            double d33 = this.f48242f;
            double sin = Math.sin(d33 * d15) * (-d33) * d29;
            double d34 = this.f48242f;
            cos = (((Math.cos(d34 * d15) * d30 * d34) + sin) * exp4) + d32;
            d8 = exp3;
        }
        return (Float.floatToRawIntBits((float) (d8 + this.f48237a)) << 32) | (Float.floatToRawIntBits((float) cos) & 4294967295L);
    }
}
