package p325l1;

import p349o.AbstractC10303E;

/* renamed from: l1.l */
/* loaded from: classes3.dex */
public final class C9564l {

    /* renamed from: k */
    public static final C9564l f40298k;

    /* renamed from: a */
    public final float f40299a;

    /* renamed from: b */
    public final float f40300b;

    /* renamed from: c */
    public final float f40301c;

    /* renamed from: d */
    public final float f40302d;

    /* renamed from: e */
    public final float f40303e;

    /* renamed from: f */
    public final float f40304f;

    /* renamed from: g */
    public final float[] f40305g;

    /* renamed from: h */
    public final float f40306h;

    /* renamed from: i */
    public final float f40307i;

    /* renamed from: j */
    public final float f40308j;

    static {
        float[] fArr = AbstractC9554b.f40275c;
        float m15845k = (float) ((AbstractC9554b.m15845k() * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = AbstractC9554b.f40273a;
        float f8 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f9 = fArr3[0] * f8;
        float f10 = fArr[1];
        float f11 = (fArr3[1] * f10) + f9;
        float f12 = fArr[2];
        float f13 = (fArr3[2] * f12) + f11;
        float[] fArr4 = fArr2[1];
        float f14 = (fArr4[2] * f12) + (fArr4[1] * f10) + (fArr4[0] * f8);
        float[] fArr5 = fArr2[2];
        float f15 = (f12 * fArr5[2]) + (f10 * fArr5[1]) + (f8 * fArr5[0]);
        float f16 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float exp = (1.0f - (((float) Math.exp(((-m15845k) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d8 = exp;
        if (d8 > 1.0d) {
            exp = 1.0f;
        } else if (d8 < 0.0d) {
            exp = 0.0f;
        }
        float f17 = 1.0f / ((5.0f * m15845k) + 1.0f);
        float f18 = f17 * f17 * f17 * f17;
        float f19 = 1.0f - f18;
        float cbrt = (0.1f * f19 * f19 * ((float) Math.cbrt(m15845k * 5.0d))) + (f18 * m15845k);
        float m15845k2 = AbstractC9554b.m15845k() / fArr[1];
        double d9 = m15845k2;
        float sqrt = ((float) Math.sqrt(d9)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d9, 0.2d));
        float[] fArr6 = {(float) Math.pow(((r9[0] * cbrt) * f13) / 100.0d, 0.42d), (float) Math.pow(((r9[1] * cbrt) * f14) / 100.0d, 0.42d), (float) Math.pow(((r9[2] * cbrt) * f15) / 100.0d, 0.42d)};
        float f20 = fArr6[0];
        float f21 = (f20 * 400.0f) / (f20 + 27.13f);
        float f22 = fArr6[1];
        float f23 = (f22 * 400.0f) / (f22 + 27.13f);
        float f24 = fArr6[2];
        float[] fArr7 = {f21, f23, (400.0f * f24) / (f24 + 27.13f)};
        f40298k = new C9564l(m15845k2, AbstractC10303E.m16461o(fArr7[2], 0.05f, (fArr7[0] * 2.0f) + fArr7[1], pow), pow, pow, f16, 1.0f, new float[]{(((100.0f / f13) * exp) + 1.0f) - exp, (((100.0f / f14) * exp) + 1.0f) - exp, (((100.0f / f15) * exp) + 1.0f) - exp}, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    public C9564l(float f8, float f9, float f10, float f11, float f12, float f13, float[] fArr, float f14, float f15, float f16) {
        this.f40304f = f8;
        this.f40299a = f9;
        this.f40300b = f10;
        this.f40301c = f11;
        this.f40302d = f12;
        this.f40303e = f13;
        this.f40305g = fArr;
        this.f40306h = f14;
        this.f40307i = f15;
        this.f40308j = f16;
    }
}
