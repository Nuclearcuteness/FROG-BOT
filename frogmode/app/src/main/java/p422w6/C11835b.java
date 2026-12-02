package p422w6;

import p006A6.AbstractC0176a;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: w6.b */
/* loaded from: classes.dex */
public final class C11835b {

    /* renamed from: a */
    public final int f50115a;

    /* renamed from: b */
    public final double f50116b;

    /* renamed from: c */
    public final double f50117c;

    /* renamed from: d */
    public final double f50118d;

    public C11835b(int i8) {
        double d8;
        double d9;
        this.f50115a = i8;
        C11836c c11836c = C11836c.f50119k;
        AbstractC5444k.m9028h(c11836c, "viewingConditions");
        int i9 = i8 & 255;
        double m423c = AbstractC0176a.m423c((16711680 & i8) >> 16);
        double m423c2 = AbstractC0176a.m423c((65280 & i8) >> 8);
        double m423c3 = AbstractC0176a.m423c(i9);
        double d10 = (0.18051042d * m423c3) + (0.35762064d * m423c2) + (0.41233895d * m423c);
        double d11 = (0.0722d * m423c3) + (0.7152d * m423c2) + (0.2126d * m423c);
        double d12 = (m423c3 * 0.95034478d) + (m423c2 * 0.11916382d) + (m423c * 0.01932141d);
        double[][] dArr = AbstractC11834a.f50110a;
        double[] dArr2 = dArr[0];
        double d13 = (dArr2[2] * d12) + (dArr2[1] * d11) + (dArr2[0] * d10);
        double[] dArr3 = dArr[1];
        double d14 = (dArr3[2] * d12) + (dArr3[1] * d11) + (dArr3[0] * d10);
        double[] dArr4 = dArr[2];
        double d15 = (d12 * dArr4[2]) + (d11 * dArr4[1]) + (d10 * dArr4[0]);
        double[] dArr5 = c11836c.f50126g;
        double d16 = dArr5[0] * d13;
        double d17 = dArr5[1] * d14;
        double d18 = dArr5[2] * d15;
        double abs = Math.abs(d16);
        double d19 = c11836c.f50127h;
        double pow = Math.pow((abs * d19) / 100.0d, 0.42d);
        double pow2 = Math.pow((Math.abs(d17) * d19) / 100.0d, 0.42d);
        double pow3 = Math.pow((Math.abs(d18) * d19) / 100.0d, 0.42d);
        double d20 = (((d16 < 0.0d ? -1 : d16 == 0.0d ? 0 : 1) * 400.0d) * pow) / (pow + 27.13d);
        double d21 = (((d17 < 0.0d ? -1 : d17 == 0.0d ? 0 : 1) * 400.0d) * pow2) / (pow2 + 27.13d);
        double d22 = (((d18 >= 0.0d ? d18 == 0.0d ? 0 : 1 : -1) * 400.0d) * pow3) / (pow3 + 27.13d);
        double d23 = ((((-12.0d) * d21) + (d20 * 11.0d)) + d22) / 11.0d;
        double d24 = ((d20 + d21) - (d22 * 2.0d)) / 9.0d;
        double d25 = d21 * 20.0d;
        double d26 = ((21.0d * d22) + ((d20 * 20.0d) + d25)) / 20.0d;
        double d27 = (((d20 * 40.0d) + d25) + d22) / 20.0d;
        double atan2 = Math.atan2(d24, d23) * 57.29577951308232d;
        if (atan2 < 0.0d) {
            atan2 += 360.0d;
        } else if (atan2 >= 360.0d) {
            atan2 -= 360.0d;
        }
        double d28 = atan2 * 0.017453292519943295d;
        double d29 = d27 * c11836c.f50122c;
        double d30 = c11836c.f50121b;
        double d31 = c11836c.f50124e;
        double pow4 = (Math.pow(d29 / d30, c11836c.f50129j * d31) * 100.0d) / 100.0d;
        Math.sqrt(pow4);
        double d32 = d30 + 4.0d;
        if (atan2 < 20.14d) {
            d8 = pow4;
            d9 = 360 + atan2;
        } else {
            d8 = pow4;
            d9 = atan2;
        }
        double pow5 = Math.pow((Math.hypot(d23, d24) * (c11836c.f50123d * (c11836c.f50125f * (((Math.cos((d9 * 0.017453292519943295d) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d)))) / (d26 + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, c11836c.f50120a), 0.73d);
        double sqrt = Math.sqrt(d8) * pow5;
        double d33 = c11836c.f50128i * sqrt;
        Math.sqrt((pow5 * d31) / d32);
        Math.log1p(d33 * 0.0228d);
        Math.cos(d28);
        Math.sin(d28);
        this.f50116b = atan2;
        this.f50117c = sqrt;
        this.f50118d = (AbstractC0176a.m422b(AbstractC0176a.m424d(new double[]{AbstractC0176a.m423c((i8 >> 16) & 255), AbstractC0176a.m423c((i8 >> 8) & 255), AbstractC0176a.m423c(i9)}, AbstractC0176a.f628a)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11835b) && this.f50115a == ((C11835b) obj).f50115a;
    }

    public final int hashCode() {
        return this.f50115a;
    }

    public final String toString() {
        return AbstractC0203L.m514o(new StringBuilder("Hct(argb="), this.f50115a, ")");
    }
}
