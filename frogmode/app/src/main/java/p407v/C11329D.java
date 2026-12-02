package p407v;

import p247c4.C6502k;
import p395t2.AbstractC10980c;

/* renamed from: v.D */
/* loaded from: classes.dex */
public final class C11329D implements InterfaceC11327C {

    /* renamed from: a */
    public final float f48068a;

    /* renamed from: b */
    public final C11366d0 f48069b;

    public C11329D(float f8, float f9, float f10) {
        this.f48068a = f10;
        C11366d0 c11366d0 = new C11366d0();
        c11366d0.f48237a = 1.0f;
        double sqrt = Math.sqrt(50.0d);
        c11366d0.f48238b = sqrt;
        c11366d0.f48243g = 1.0f;
        if (f8 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        c11366d0.f48243g = f8;
        c11366d0.f48239c = false;
        if (((float) (sqrt * sqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        c11366d0.f48238b = Math.sqrt(f9);
        c11366d0.f48239c = false;
        this.f48069b = c11366d0;
    }

    @Override // p407v.InterfaceC11327C, p407v.InterfaceC11381l
    /* renamed from: a */
    public final /* synthetic */ C6502k mo18541a(C11328C0 c11328c0) {
        return AbstractC10980c.m17924e(this);
    }

    @Override // p407v.InterfaceC11327C
    /* renamed from: b */
    public final float mo18542b(long j8, float f8, float f9, float f10) {
        C11366d0 c11366d0 = this.f48069b;
        c11366d0.f48237a = f9;
        return Float.intBitsToFloat((int) (c11366d0.m18589a(f8, f10, j8 / 1000000) >> 32));
    }

    @Override // p407v.InterfaceC11327C
    /* renamed from: c */
    public final float mo18543c(long j8, float f8, float f9, float f10) {
        C11366d0 c11366d0 = this.f48069b;
        c11366d0.f48237a = f9;
        return Float.intBitsToFloat((int) (c11366d0.m18589a(f8, f10, j8 / 1000000) & 4294967295L));
    }

    @Override // p407v.InterfaceC11327C
    /* renamed from: d */
    public final long mo18544d(float f8, float f9, float f10) {
        double d8;
        double d9;
        C11399u c11399u;
        double d10;
        long j8;
        C11366d0 c11366d0 = this.f48069b;
        double d11 = c11366d0.f48238b;
        float f11 = (float) (d11 * d11);
        float f12 = c11366d0.f48243g;
        float f13 = this.f48068a;
        float f14 = (f8 - f9) / f13;
        float f15 = f10 / f13;
        if (f12 == 0.0f) {
            j8 = 9223372036854L;
        } else {
            double d12 = f11;
            double d13 = f12;
            double d14 = f15;
            double d15 = f14;
            double d16 = 1.0f;
            double sqrt = d13 * 2.0d * Math.sqrt(d12);
            double d17 = (sqrt * sqrt) - (d12 * 4.0d);
            double d18 = -sqrt;
            if (d17 < 0.0d) {
                d9 = 2.0d;
                d8 = d13;
                c11399u = new C11399u(0.0d, Math.sqrt(Math.abs(d17)));
            } else {
                d8 = d13;
                d9 = 2.0d;
                c11399u = new C11399u(Math.sqrt(d17), 0.0d);
            }
            c11399u.f48372a = (c11399u.f48372a + d18) * 0.5d;
            c11399u.f48373b *= 0.5d;
            C11399u c11399u2 = d17 < 0.0d ? new C11399u(0.0d, Math.sqrt(Math.abs(d17))) : new C11399u(Math.sqrt(d17), 0.0d);
            double d19 = -1;
            double d20 = c11399u2.f48372a * d19;
            double d21 = c11399u2.f48373b * d19;
            c11399u2.f48372a = (d20 + d18) * 0.5d;
            c11399u2.f48373b = d21 * 0.5d;
            if (d15 == 0.0d && d14 == 0.0d) {
                j8 = 0;
            } else {
                if (d15 < 0.0d) {
                    d14 = -d14;
                }
                double abs = Math.abs(d15);
                if (d8 > 1.0d) {
                    double d22 = c11399u.f48372a;
                    double d23 = c11399u2.f48372a;
                    double d24 = d22 - d23;
                    double d25 = ((d22 * abs) - d14) / d24;
                    double d26 = abs - d25;
                    d10 = Math.log(Math.abs(d16 / d26)) / d22;
                    double log = Math.log(Math.abs(d16 / d25)) / d23;
                    if (Double.isInfinite(d10) || Double.isNaN(d10)) {
                        d10 = log;
                    } else if (!Double.isInfinite(log) && !Double.isNaN(log)) {
                        d10 = Math.max(d10, log);
                    }
                    double d27 = d26 * d22;
                    double log2 = Math.log(d27 / ((-d25) * d23)) / (d23 - d22);
                    if (Double.isNaN(log2) || log2 <= 0.0d) {
                        d16 = -d16;
                    } else {
                        if (log2 > 0.0d) {
                            if ((-((Math.exp(log2 * d23) * d25) + (Math.exp(d22 * log2) * d26))) < d16) {
                                d16 = -d16;
                                d10 = (d25 <= 0.0d || d26 >= 0.0d) ? d10 : 0.0d;
                            }
                        }
                        d10 = Math.log((-((d25 * d23) * d23)) / (d27 * d22)) / d24;
                    }
                    double d28 = d25 * d23;
                    if (Math.abs((Math.exp(d23 * d10) * d28) + (Math.exp(d22 * d10) * d27)) >= 1.0E-4d) {
                        int i8 = 0;
                        double d29 = Double.MAX_VALUE;
                        while (d29 > 0.001d && i8 < 100) {
                            i8++;
                            double d30 = d22 * d10;
                            double d31 = d23 * d10;
                            double exp = d10 - ((((Math.exp(d31) * d25) + (Math.exp(d30) * d26)) + d16) / ((Math.exp(d31) * d28) + (Math.exp(d30) * d27)));
                            d29 = Math.abs(d10 - exp);
                            d10 = exp;
                        }
                    }
                } else {
                    double d32 = d14;
                    if (d8 < 1.0d) {
                        double d33 = c11399u.f48372a;
                        double d34 = (d32 - (d33 * abs)) / c11399u.f48373b;
                        d10 = Math.log(d16 / Math.sqrt((d34 * d34) + (abs * abs))) / d33;
                    } else {
                        double d35 = c11399u.f48372a;
                        double d36 = d35 * abs;
                        double d37 = d32 - d36;
                        double log3 = Math.log(Math.abs(d16 / abs)) / d35;
                        double log4 = Math.log(Math.abs(d16 / d37));
                        double d38 = log4;
                        for (int i9 = 0; i9 < 6; i9++) {
                            d38 = log4 - Math.log(Math.abs(d38 / d35));
                        }
                        double d39 = d38 / d35;
                        if (Double.isInfinite(log3) || Double.isNaN(log3)) {
                            log3 = d39;
                        } else if (!Double.isInfinite(d39) && !Double.isNaN(d39)) {
                            log3 = Math.max(log3, d39);
                        }
                        double d40 = (-(d36 + d37)) / (d35 * d37);
                        double d41 = d35 * d40;
                        double exp2 = (Math.exp(d41) * d37 * d40) + (Math.exp(d41) * abs);
                        if (Double.isNaN(d40) || d40 <= 0.0d) {
                            d16 = -d16;
                        } else if (d40 <= 0.0d || (-exp2) >= d16) {
                            log3 = (-(d9 / d35)) - (abs / d37);
                        } else {
                            d16 = -d16;
                            log3 = (d37 >= 0.0d || abs <= 0.0d) ? log3 : 0.0d;
                        }
                        int i10 = 0;
                        double d42 = Double.MAX_VALUE;
                        while (d42 > 0.001d && i10 < 100) {
                            i10++;
                            double d43 = d35 * log3;
                            double exp3 = log3 - (((Math.exp(d43) * ((d37 * log3) + abs)) + d16) / (Math.exp(d43) * (((1 + d43) * d37) + d36)));
                            d42 = Math.abs(log3 - exp3);
                            log3 = exp3;
                        }
                        d10 = log3;
                    }
                }
                j8 = (long) (d10 * 1000.0d);
            }
        }
        return j8 * 1000000;
    }

    @Override // p407v.InterfaceC11327C
    /* renamed from: e */
    public final float mo18545e(float f8, float f9, float f10) {
        return 0.0f;
    }

    @Override // p407v.InterfaceC11381l
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC11332E0 mo18541a(C11328C0 c11328c0) {
        C6502k mo18541a;
        mo18541a = mo18541a(c11328c0);
        return mo18541a;
    }
}
