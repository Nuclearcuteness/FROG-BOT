package p325l1;

import android.graphics.Color;
import p334m1.AbstractC10109a;

/* renamed from: l1.a */
/* loaded from: classes3.dex */
public final class C9553a {

    /* renamed from: a */
    public final float f40267a;

    /* renamed from: b */
    public final float f40268b;

    /* renamed from: c */
    public final float f40269c;

    /* renamed from: d */
    public final float f40270d;

    /* renamed from: e */
    public final float f40271e;

    /* renamed from: f */
    public final float f40272f;

    public C9553a(float f8, float f9, float f10, float f11, float f12, float f13) {
        this.f40267a = f8;
        this.f40268b = f9;
        this.f40269c = f10;
        this.f40270d = f11;
        this.f40271e = f12;
        this.f40272f = f13;
    }

    /* renamed from: a */
    public static C9553a m15832a(int i8) {
        C9564l c9564l = C9564l.f40298k;
        float m15840f = AbstractC9554b.m15840f(Color.red(i8));
        float m15840f2 = AbstractC9554b.m15840f(Color.green(i8));
        float m15840f3 = AbstractC9554b.m15840f(Color.blue(i8));
        float[][] fArr = AbstractC9554b.f40276d;
        float[] fArr2 = fArr[0];
        float f8 = (fArr2[2] * m15840f3) + (fArr2[1] * m15840f2) + (fArr2[0] * m15840f);
        float[] fArr3 = fArr[1];
        float f9 = (fArr3[2] * m15840f3) + (fArr3[1] * m15840f2) + (fArr3[0] * m15840f);
        float[] fArr4 = fArr[2];
        float f10 = (m15840f3 * fArr4[2]) + (m15840f2 * fArr4[1]) + (m15840f * fArr4[0]);
        float[][] fArr5 = AbstractC9554b.f40273a;
        float[] fArr6 = fArr5[0];
        float f11 = (fArr6[2] * f10) + (fArr6[1] * f9) + (fArr6[0] * f8);
        float[] fArr7 = fArr5[1];
        float f12 = (fArr7[2] * f10) + (fArr7[1] * f9) + (fArr7[0] * f8);
        float[] fArr8 = fArr5[2];
        float f13 = (f10 * fArr8[2]) + (f9 * fArr8[1]) + (f8 * fArr8[0]);
        float[] fArr9 = c9564l.f40305g;
        float f14 = fArr9[0] * f11;
        float f15 = fArr9[1] * f12;
        float f16 = fArr9[2] * f13;
        float abs = Math.abs(f14);
        float f17 = c9564l.f40306h;
        float pow = (float) Math.pow((abs * f17) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((Math.abs(f15) * f17) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((Math.abs(f16) * f17) / 100.0d, 0.42d);
        float signum = ((Math.signum(f14) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f15) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f16) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d8 = signum3;
        float f18 = ((float) (((signum2 * (-12.0d)) + (signum * 11.0d)) + d8)) / 11.0f;
        float f19 = ((float) ((signum + signum2) - (d8 * 2.0d))) / 9.0f;
        float f20 = signum2 * 20.0f;
        float f21 = ((21.0f * signum3) + ((signum * 20.0f) + f20)) / 20.0f;
        float f22 = (((signum * 40.0f) + f20) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f19, f18)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f23 = atan2;
        float f24 = (3.1415927f * f23) / 180.0f;
        float f25 = f22 * c9564l.f40300b;
        float f26 = c9564l.f40299a;
        float f27 = c9564l.f40302d;
        float pow4 = ((float) Math.pow(f25 / f26, c9564l.f40308j * f27)) * 100.0f;
        Math.sqrt(pow4 / 100.0f);
        float f28 = f26 + 4.0f;
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c9564l.f40304f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) f23) < 20.14d ? f23 + 360.0f : f23) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c9564l.f40303e) * c9564l.f40301c) * ((float) Math.sqrt((f19 * f19) + (f18 * f18)))) / (f21 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        float f29 = c9564l.f40307i * pow5;
        Math.sqrt((r3 * f27) / f28);
        float f30 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((f29 * 0.0228f) + 1.0f)) * 43.85965f;
        double d9 = f24;
        return new C9553a(f23, pow5, pow4, f30, log * ((float) Math.cos(d9)), log * ((float) Math.sin(d9)));
    }

    /* renamed from: b */
    public static C9553a m15833b(float f8, float f9, float f10) {
        C9564l c9564l = C9564l.f40298k;
        float f11 = c9564l.f40302d;
        Math.sqrt(f8 / 100.0d);
        float f12 = c9564l.f40299a + 4.0f;
        float f13 = c9564l.f40307i * f9;
        Math.sqrt(((f9 / ((float) Math.sqrt(r1))) * c9564l.f40302d) / f12);
        float f14 = (1.7f * f8) / ((0.007f * f8) + 1.0f);
        float log = ((float) Math.log((f13 * 0.0228d) + 1.0d)) * 43.85965f;
        double d8 = (3.1415927f * f10) / 180.0f;
        return new C9553a(f10, f9, f8, f14, log * ((float) Math.cos(d8)), log * ((float) Math.sin(d8)));
    }

    /* renamed from: c */
    public final int m15834c(C9564l c9564l) {
        float f8;
        float f9 = this.f40268b;
        double d8 = f9;
        float f10 = this.f40269c;
        if (d8 != 0.0d) {
            double d9 = f10;
            if (d9 != 0.0d) {
                f8 = f9 / ((float) Math.sqrt(d9 / 100.0d));
                float pow = (float) Math.pow(f8 / Math.pow(1.64d - Math.pow(0.29d, c9564l.f40304f), 0.73d), 1.1111111111111112d);
                double d10 = (this.f40267a * 3.1415927f) / 180.0f;
                float cos = ((float) (Math.cos(2.0d + d10) + 3.8d)) * 0.25f;
                float pow2 = c9564l.f40299a * ((float) Math.pow(f10 / 100.0d, (1.0d / c9564l.f40302d) / c9564l.f40308j));
                float f11 = cos * 3846.1538f * c9564l.f40303e * c9564l.f40301c;
                float f12 = pow2 / c9564l.f40300b;
                float sin = (float) Math.sin(d10);
                float cos2 = (float) Math.cos(d10);
                float f13 = (((0.305f + f12) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (((11.0f * pow) * cos2) + (f11 * 23.0f)));
                float f14 = cos2 * f13;
                float f15 = f13 * sin;
                float f16 = f12 * 460.0f;
                float f17 = ((288.0f * f15) + ((451.0f * f14) + f16)) / 1403.0f;
                float f18 = ((f16 - (891.0f * f14)) - (261.0f * f15)) / 1403.0f;
                float f19 = ((f16 - (f14 * 220.0f)) - (f15 * 6300.0f)) / 1403.0f;
                float max = (float) Math.max(0.0d, (Math.abs(f17) * 27.13d) / (400.0d - Math.abs(f17)));
                float signum = Math.signum(f17);
                float f20 = 100.0f / c9564l.f40306h;
                float pow3 = signum * f20 * ((float) Math.pow(max, 2.380952380952381d));
                float signum2 = Math.signum(f18) * f20 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f18) * 27.13d) / (400.0d - Math.abs(f18))), 2.380952380952381d));
                float signum3 = Math.signum(f19) * f20 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f19) * 27.13d) / (400.0d - Math.abs(f19))), 2.380952380952381d));
                float[] fArr = c9564l.f40305g;
                float f21 = pow3 / fArr[0];
                float f22 = signum2 / fArr[1];
                float f23 = signum3 / fArr[2];
                float[][] fArr2 = AbstractC9554b.f40274b;
                float[] fArr3 = fArr2[0];
                float f24 = (fArr3[2] * f23) + (fArr3[1] * f22) + (fArr3[0] * f21);
                float[] fArr4 = fArr2[1];
                float f25 = (fArr4[2] * f23) + (fArr4[1] * f22) + (fArr4[0] * f21);
                float[] fArr5 = fArr2[2];
                return AbstractC10109a.m16163b(f24, f25, (f23 * fArr5[2]) + (f22 * fArr5[1]) + (f21 * fArr5[0]));
            }
        }
        f8 = 0.0f;
        float pow4 = (float) Math.pow(f8 / Math.pow(1.64d - Math.pow(0.29d, c9564l.f40304f), 0.73d), 1.1111111111111112d);
        double d102 = (this.f40267a * 3.1415927f) / 180.0f;
        float cos3 = ((float) (Math.cos(2.0d + d102) + 3.8d)) * 0.25f;
        float pow22 = c9564l.f40299a * ((float) Math.pow(f10 / 100.0d, (1.0d / c9564l.f40302d) / c9564l.f40308j));
        float f112 = cos3 * 3846.1538f * c9564l.f40303e * c9564l.f40301c;
        float f122 = pow22 / c9564l.f40300b;
        float sin2 = (float) Math.sin(d102);
        float cos22 = (float) Math.cos(d102);
        float f132 = (((0.305f + f122) * 23.0f) * pow4) / (((pow4 * 108.0f) * sin2) + (((11.0f * pow4) * cos22) + (f112 * 23.0f)));
        float f142 = cos22 * f132;
        float f152 = f132 * sin2;
        float f162 = f122 * 460.0f;
        float f172 = ((288.0f * f152) + ((451.0f * f142) + f162)) / 1403.0f;
        float f182 = ((f162 - (891.0f * f142)) - (261.0f * f152)) / 1403.0f;
        float f192 = ((f162 - (f142 * 220.0f)) - (f152 * 6300.0f)) / 1403.0f;
        float max2 = (float) Math.max(0.0d, (Math.abs(f172) * 27.13d) / (400.0d - Math.abs(f172)));
        float signum4 = Math.signum(f172);
        float f202 = 100.0f / c9564l.f40306h;
        float pow32 = signum4 * f202 * ((float) Math.pow(max2, 2.380952380952381d));
        float signum22 = Math.signum(f182) * f202 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f182) * 27.13d) / (400.0d - Math.abs(f182))), 2.380952380952381d));
        float signum32 = Math.signum(f192) * f202 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f192) * 27.13d) / (400.0d - Math.abs(f192))), 2.380952380952381d));
        float[] fArr6 = c9564l.f40305g;
        float f212 = pow32 / fArr6[0];
        float f222 = signum22 / fArr6[1];
        float f232 = signum32 / fArr6[2];
        float[][] fArr22 = AbstractC9554b.f40274b;
        float[] fArr32 = fArr22[0];
        float f242 = (fArr32[2] * f232) + (fArr32[1] * f222) + (fArr32[0] * f212);
        float[] fArr42 = fArr22[1];
        float f252 = (fArr42[2] * f232) + (fArr42[1] * f222) + (fArr42[0] * f212);
        float[] fArr52 = fArr22[2];
        return AbstractC10109a.m16163b(f242, f252, (f232 * fArr52[2]) + (f222 * fArr52[1]) + (f212 * fArr52[0]));
    }
}
