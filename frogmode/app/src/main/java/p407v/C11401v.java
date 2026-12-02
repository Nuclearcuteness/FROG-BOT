package p407v;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p129P.AbstractC3489c;
import p359p0.AbstractC10513V;
import p395t2.AbstractC10980c;

/* renamed from: v.v */
/* loaded from: classes.dex */
public final class C11401v implements InterfaceC11409z {

    /* renamed from: m */
    public final float f48386m;

    /* renamed from: n */
    public final float f48387n;

    /* renamed from: o */
    public final float f48388o;

    /* renamed from: p */
    public final float f48389p;

    /* renamed from: q */
    public final float f48390q;

    /* renamed from: r */
    public final float f48391r;

    public C11401v(float f8, float f9, float f10, float f11) {
        int i8;
        this.f48386m = f8;
        this.f48387n = f9;
        this.f48388o = f10;
        this.f48389p = f11;
        if (!((Float.isNaN(f8) || Float.isNaN(f9) || Float.isNaN(f10) || Float.isNaN(f11)) ? false : true)) {
            AbstractC6577C.m11700M("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f8 + ", " + f9 + ", " + f10 + ", " + f11 + '.');
            throw null;
        }
        float[] fArr = new float[5];
        float f12 = (f9 - 0.0f) * 3.0f;
        float f13 = (f11 - f9) * 3.0f;
        float f14 = (1.0f - f11) * 3.0f;
        double d8 = f12;
        double d9 = f13;
        double d10 = f14;
        double d11 = d9 * 2.0d;
        double d12 = (d8 - d11) + d10;
        if (d12 == 0.0d) {
            i8 = d9 == d10 ? 0 : AbstractC10513V.m16890K((float) ((d11 - d10) / (d11 - (d10 * 2.0d))), fArr, 0);
        } else {
            double d13 = -Math.sqrt((d9 * d9) - (d10 * d8));
            double d14 = (-d8) + d9;
            int m16890K = AbstractC10513V.m16890K((float) ((-(d13 + d14)) / d12), fArr, 0);
            int m16890K2 = AbstractC10513V.m16890K((float) ((d13 - d14) / d12), fArr, m16890K) + m16890K;
            if (m16890K2 > 1) {
                float f15 = fArr[0];
                float f16 = fArr[1];
                if (f15 > f16) {
                    fArr[0] = f16;
                    fArr[1] = f15;
                } else if (f15 == f16) {
                    i8 = m16890K2 - 1;
                }
            }
            i8 = m16890K2;
        }
        float f17 = (f13 - f12) * 2.0f;
        int m16890K3 = AbstractC10513V.m16890K((-f17) / (((f14 - f13) * 2.0f) - f17), fArr, i8) + i8;
        float min = Math.min(0.0f, 1.0f);
        float max = Math.max(0.0f, 1.0f);
        for (int i9 = 0; i9 < m16890K3; i9++) {
            float f18 = fArr[i9];
            float f19 = (((((((((f9 - f11) * 3.0f) + 1.0f) - 0.0f) * f18) + (((f11 - (f9 * 2.0f)) + 0.0f) * 3.0f)) * f18) + f12) * f18) + 0.0f;
            min = Math.min(min, f19);
            max = Math.max(max, f19);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
        this.f48390q = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
        this.f48391r = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01d6, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01e0, code lost:
    
        if (r2 <= 1.0000008f) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01ff, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0209, code lost:
    
        if (r2 <= 1.0000008f) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007e, code lost:
    
        r2 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        if (r2 <= 1.0000008f) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
    
        r2 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ca, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d3, code lost:
    
        if (r2 <= 1.0000008f) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0195, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019f, code lost:
    
        if (r2 <= 1.0000008f) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017f  */
    @Override // p407v.InterfaceC11409z
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float mo926a(float f8) {
        float m6437Q;
        float cos;
        if (f8 <= 0.0f || f8 >= 1.0f) {
            return f8;
        }
        float f9 = this.f48386m;
        float f10 = this.f48388o;
        float f11 = f10 - f8;
        double d8 = 0.0f - f8;
        double d9 = ((d8 - ((f9 - f8) * 2.0d)) + f11) * 3.0d;
        double d10 = (r6 - r4) * 3.0d;
        double d11 = ((r6 - f11) * 3.0d) + (-r4) + (1.0f - f8);
        if (Math.abs(d11 - 0.0d) >= 1.0E-7d) {
            double d12 = d9 / d11;
            double d13 = d10 / d11;
            double d14 = d8 / d11;
            double d15 = ((d13 * 3.0d) - (d12 * d12)) / 9.0d;
            double d16 = ((d14 * 27.0d) + ((((2.0d * d12) * d12) * d12) - ((9.0d * d12) * d13))) / 54.0d;
            double d17 = d15 * d15 * d15;
            double d18 = (d16 * d16) + d17;
            double d19 = d12 / 3.0d;
            if (d18 < 0.0d) {
                double sqrt = Math.sqrt(-d17);
                double d20 = (-d16) / sqrt;
                if (d20 < -1.0d) {
                    d20 = -1.0d;
                }
                if (d20 > 1.0d) {
                    d20 = 1.0d;
                }
                double acos = Math.acos(d20);
                double m6437Q2 = AbstractC3489c.m6437Q((float) sqrt) * 2.0f;
                cos = (float) ((Math.cos(acos / 3.0d) * m6437Q2) - d19);
                if (cos < 0.0f) {
                    if (cos >= -8.34465E-7f) {
                        cos = 0.0f;
                        if (Float.isNaN(cos)) {
                            cos = (float) ((Math.cos((6.283185307179586d + acos) / 3.0d) * m6437Q2) - d19);
                            if (cos < 0.0f) {
                                if (cos >= -8.34465E-7f) {
                                    cos = 0.0f;
                                    if (Float.isNaN(cos)) {
                                        m6437Q = (float) ((Math.cos((acos + 12.566370614359172d) / 3.0d) * m6437Q2) - d19);
                                        if (m6437Q >= 0.0f) {
                                            if (m6437Q > 1.0f) {
                                            }
                                        }
                                        m6437Q = Float.NaN;
                                    }
                                }
                                cos = Float.NaN;
                                if (Float.isNaN(cos)) {
                                }
                            } else {
                                if (cos > 1.0f) {
                                    if (cos <= 1.0000008f) {
                                        cos = 1.0f;
                                    }
                                    cos = Float.NaN;
                                }
                                if (Float.isNaN(cos)) {
                                }
                            }
                        }
                        m6437Q = cos;
                    }
                    cos = Float.NaN;
                    if (Float.isNaN(cos)) {
                    }
                    m6437Q = cos;
                } else {
                    if (cos > 1.0f) {
                        if (cos <= 1.0000008f) {
                            cos = 1.0f;
                        }
                        cos = Float.NaN;
                    }
                    if (Float.isNaN(cos)) {
                    }
                    m6437Q = cos;
                }
            } else if (d18 == 0.0d) {
                float f12 = -AbstractC3489c.m6437Q((float) d16);
                float f13 = (float) d19;
                float f14 = (f12 * 2.0f) - f13;
                if (f14 < 0.0f) {
                    if (f14 >= -8.34465E-7f) {
                        f14 = 0.0f;
                        if (Float.isNaN(f14)) {
                            m6437Q = (-f12) - f13;
                            if (m6437Q >= 0.0f) {
                                if (m6437Q > 1.0f) {
                                }
                            }
                            m6437Q = Float.NaN;
                        } else {
                            m6437Q = f14;
                        }
                    }
                    f14 = Float.NaN;
                    if (Float.isNaN(f14)) {
                    }
                } else {
                    if (f14 > 1.0f) {
                        if (f14 <= 1.0000008f) {
                            f14 = 1.0f;
                        }
                        f14 = Float.NaN;
                    }
                    if (Float.isNaN(f14)) {
                    }
                }
            } else {
                double sqrt2 = Math.sqrt(d18);
                m6437Q = (float) ((AbstractC3489c.m6437Q((float) ((-d16) + sqrt2)) - AbstractC3489c.m6437Q((float) (d16 + sqrt2))) - d19);
                if (m6437Q >= 0.0f) {
                    if (m6437Q > 1.0f) {
                    }
                }
                m6437Q = Float.NaN;
            }
        } else if (Math.abs(d9 - 0.0d) < 1.0E-7d) {
            if (Math.abs(d10 - 0.0d) >= 1.0E-7d) {
                m6437Q = (float) ((-d8) / d10);
                if (m6437Q >= 0.0f) {
                    if (m6437Q > 1.0f) {
                    }
                }
            }
            m6437Q = Float.NaN;
        } else {
            double sqrt3 = Math.sqrt((d10 * d10) - ((4.0d * d9) * d8));
            double d21 = d9 * 2.0d;
            cos = (float) ((sqrt3 - d10) / d21);
            if (cos < 0.0f) {
                if (cos >= -8.34465E-7f) {
                    cos = 0.0f;
                    if (Float.isNaN(cos)) {
                        m6437Q = (float) (((-d10) - sqrt3) / d21);
                        if (m6437Q >= 0.0f) {
                            if (m6437Q > 1.0f) {
                            }
                        }
                        m6437Q = Float.NaN;
                    }
                    m6437Q = cos;
                }
                cos = Float.NaN;
                if (Float.isNaN(cos)) {
                }
                m6437Q = cos;
            } else {
                if (cos > 1.0f) {
                    if (cos <= 1.0000008f) {
                        cos = 1.0f;
                    }
                    cos = Float.NaN;
                }
                if (Float.isNaN(cos)) {
                }
                m6437Q = cos;
            }
        }
        boolean isNaN = Float.isNaN(m6437Q);
        float f15 = this.f48389p;
        float f16 = this.f48387n;
        if (!isNaN) {
            float f17 = ((((((f16 - f15) + 0.33333334f) * m6437Q) + (f15 - (2.0f * f16))) * m6437Q) + f16) * 3.0f * m6437Q;
            float f18 = this.f48390q;
            if (f17 < f18) {
                f17 = f18;
            }
            float f19 = this.f48391r;
            return f17 > f19 ? f19 : f17;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f9 + ", " + f16 + ", " + f10 + ", " + f15 + ") has no solution at " + f8);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11401v)) {
            return false;
        }
        C11401v c11401v = (C11401v) obj;
        return this.f48386m == c11401v.f48386m && this.f48387n == c11401v.f48387n && this.f48388o == c11401v.f48388o && this.f48389p == c11401v.f48389p;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48389p) + AbstractC10980c.m17928j(this.f48388o, AbstractC10980c.m17928j(this.f48387n, Float.floatToIntBits(this.f48386m) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CubicBezierEasing(a=");
        sb.append(this.f48386m);
        sb.append(", b=");
        sb.append(this.f48387n);
        sb.append(", c=");
        sb.append(this.f48388o);
        sb.append(", d=");
        return AbstractC10980c.m17933o(sb, this.f48389p, ')');
    }
}
