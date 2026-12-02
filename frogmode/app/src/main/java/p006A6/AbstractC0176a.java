package p006A6;

import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;

/* renamed from: A6.a */
/* loaded from: classes.dex */
public abstract class AbstractC0176a {

    /* renamed from: a */
    public static final double[][] f628a = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};

    /* renamed from: b */
    public static final double[] f629b = {95.047d, 100.0d, 108.883d};

    /* renamed from: a */
    public static int m421a(double d8) {
        double d9 = d8 / 100.0d;
        return (int) AbstractC3487a.m6299C(Math.rint((d9 <= 0.0031308d ? d9 * 12.92d : (Math.pow(d9, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d), 0.0d, 255.0d);
    }

    /* renamed from: b */
    public static double m422b(double d8) {
        return d8 > 0.008856451679035631d ? Math.pow(d8, 0.3333333333333333d) : ((d8 * 903.2962962962963d) + 16) / 116;
    }

    /* renamed from: c */
    public static double m423c(int i8) {
        double d8 = i8 / 255.0d;
        return (d8 <= 0.040449936d ? d8 / 12.92d : Math.pow((d8 + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    /* renamed from: d */
    public static double[] m424d(double[] dArr, double[][] dArr2) {
        AbstractC5444k.m9028h(dArr, "row");
        double d8 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d9 = dArr3[0] * d8;
        double d10 = dArr[1];
        double d11 = (dArr3[1] * d10) + d9;
        double d12 = dArr[2];
        double d13 = (dArr3[2] * d12) + d11;
        double[] dArr4 = dArr2[1];
        double d14 = (dArr4[2] * d12) + (dArr4[1] * d10) + (dArr4[0] * d8);
        double[] dArr5 = dArr2[2];
        return new double[]{d13, d14, (d12 * dArr5[2]) + (d10 * dArr5[1]) + (d8 * dArr5[0])};
    }

    /* renamed from: e */
    public static double m425e(double d8) {
        double d9 = (d8 + 16.0d) / 116.0d;
        double d10 = d9 * d9 * d9;
        if (d10 <= 0.008856451679035631d) {
            d10 = ((116 * d9) - 16) / 903.2962962962963d;
        }
        return d10 * 100.0d;
    }
}
