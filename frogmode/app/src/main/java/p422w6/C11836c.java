package p422w6;

import p006A6.AbstractC0176a;
import p129P.AbstractC3487a;

/* renamed from: w6.c */
/* loaded from: classes.dex */
public final class C11836c {

    /* renamed from: k */
    public static final C11836c f50119k;

    /* renamed from: a */
    public final double f50120a;

    /* renamed from: b */
    public final double f50121b;

    /* renamed from: c */
    public final double f50122c;

    /* renamed from: d */
    public final double f50123d;

    /* renamed from: e */
    public final double f50124e;

    /* renamed from: f */
    public final double f50125f;

    /* renamed from: g */
    public final double[] f50126g;

    /* renamed from: h */
    public final double f50127h;

    /* renamed from: i */
    public final double f50128i;

    /* renamed from: j */
    public final double f50129j;

    static {
        double[] dArr = AbstractC0176a.f629b;
        double d8 = 1172.567794885695d / 100.0f;
        double max = Math.max(0.1d, 50.0d);
        double[][] dArr2 = AbstractC11834a.f50110a;
        double d9 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d10 = dArr3[0] * d9;
        double d11 = dArr[1];
        double d12 = (dArr3[1] * d11) + d10;
        double d13 = dArr[2];
        double d14 = (dArr3[2] * d13) + d12;
        double[] dArr4 = dArr2[1];
        double d15 = (dArr4[2] * d13) + (dArr4[1] * d11) + (dArr4[0] * d9);
        double[] dArr5 = dArr2[2];
        double d16 = (d13 * dArr5[2]) + (d11 * dArr5[1]) + (d9 * dArr5[0]);
        double m6299C = AbstractC3487a.m6299C((1.0d - (Math.exp(((-d8) - 42.0d) / 92.0d) * 0.2777777777777778d)) * 1.0d, 0.0d, 1.0d);
        double[] dArr6 = {(((100.0d / d14) * m6299C) + 1.0d) - m6299C, (((100.0d / d15) * m6299C) + 1.0d) - m6299C, (((100.0d / d16) * m6299C) + 1.0d) - m6299C};
        double d17 = 5.0d * d8;
        double d18 = 1.0d / (d17 + 1.0d);
        double d19 = d18 * d18 * d18 * d18;
        double d20 = 1.0d - d19;
        double cbrt = (Math.cbrt(d17) * 0.1d * d20 * d20) + (d19 * d8);
        double d21 = (max + 16.0d) / 116.0d;
        double d22 = d21 * d21 * d21;
        if (d22 <= 0.008856451679035631d) {
            d22 = ((116 * d21) - 16) / 903.2962962962963d;
        }
        double d23 = (d22 * 100.0d) / dArr[1];
        double sqrt = Math.sqrt(d23) + 1.48d;
        double pow = 0.725d / Math.pow(d23, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * cbrt) * d14) / 100.0d, 0.42d), Math.pow(((dArr6[1] * cbrt) * d15) / 100.0d, 0.42d), Math.pow(((dArr6[2] * cbrt) * d16) / 100.0d, 0.42d)};
        double d24 = dArr7[0];
        double d25 = (d24 * 400.0d) / (d24 + 27.13d);
        double d26 = dArr7[1];
        double d27 = (d26 * 400.0d) / (d26 + 27.13d);
        double d28 = dArr7[2];
        double[] dArr8 = {d25, d27, (400.0d * d28) / (d28 + 27.13d)};
        f50119k = new C11836c(d23, ((dArr8[2] * 0.05d) + (dArr8[0] * 2.0d) + dArr8[1]) * pow, pow, pow, 0.69d, 1.0d, dArr6, cbrt, Math.pow(cbrt, 0.25d), sqrt);
    }

    public C11836c(double d8, double d9, double d10, double d11, double d12, double d13, double[] dArr, double d14, double d15, double d16) {
        this.f50120a = d8;
        this.f50121b = d9;
        this.f50122c = d10;
        this.f50123d = d11;
        this.f50124e = d12;
        this.f50125f = d13;
        this.f50126g = dArr;
        this.f50127h = d14;
        this.f50128i = d15;
        this.f50129j = d16;
    }
}
