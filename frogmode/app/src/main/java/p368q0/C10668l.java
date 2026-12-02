package p368q0;

import p129P.AbstractC3489c;
import p359p0.AbstractC10513V;

/* renamed from: q0.l */
/* loaded from: classes.dex */
public final class C10668l extends AbstractC10659c {

    /* renamed from: d */
    public static final float[] f45452d;

    /* renamed from: e */
    public static final float[] f45453e;

    /* renamed from: f */
    public static final float[] f45454f;

    /* renamed from: g */
    public static final float[] f45455g;

    static {
        float[] m17166h = AbstractC10666j.m17166h(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, AbstractC10666j.m17161c(C10657a.f45407b.f45408a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f45452d = m17166h;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f45453e = fArr;
        f45454f = AbstractC10666j.m17165g(m17166h);
        f45455g = AbstractC10666j.m17165g(fArr);
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: a */
    public final float mo17152a(int i8) {
        return i8 == 0 ? 1.0f : 0.5f;
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: b */
    public final float mo17153b(int i8) {
        return i8 == 0 ? 0.0f : -0.5f;
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: d */
    public final long mo17155d(float f8, float f9, float f10) {
        if (f8 < 0.0f) {
            f8 = 0.0f;
        }
        if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        if (f9 < -0.5f) {
            f9 = -0.5f;
        }
        if (f9 > 0.5f) {
            f9 = 0.5f;
        }
        if (f10 < -0.5f) {
            f10 = -0.5f;
        }
        float f11 = f10 <= 0.5f ? f10 : 0.5f;
        float[] fArr = f45455g;
        float f12 = (fArr[6] * f11) + (fArr[3] * f9) + (fArr[0] * f8);
        float f13 = (fArr[7] * f11) + (fArr[4] * f9) + (fArr[1] * f8);
        float f14 = (fArr[8] * f11) + (fArr[5] * f9) + (fArr[2] * f8);
        float f15 = f13 * f13 * f13;
        float f16 = f14 * f14 * f14;
        float[] fArr2 = f45454f;
        float f17 = (fArr2[6] * f16) + (fArr2[3] * f15) + (fArr2[0] * f12 * f12 * f12);
        return (Float.floatToRawIntBits((fArr2[7] * f16) + (fArr2[4] * f15) + (fArr2[1] * r11)) & 4294967295L) | (Float.floatToRawIntBits(f17) << 32);
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: e */
    public final float mo17156e(float f8, float f9, float f10) {
        if (f8 < 0.0f) {
            f8 = 0.0f;
        }
        if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        if (f9 < -0.5f) {
            f9 = -0.5f;
        }
        if (f9 > 0.5f) {
            f9 = 0.5f;
        }
        if (f10 < -0.5f) {
            f10 = -0.5f;
        }
        float f11 = f10 <= 0.5f ? f10 : 0.5f;
        float[] fArr = f45455g;
        float f12 = (fArr[6] * f11) + (fArr[3] * f9) + (fArr[0] * f8);
        float f13 = (fArr[7] * f11) + (fArr[4] * f9) + (fArr[1] * f8);
        float f14 = (fArr[8] * f11) + (fArr[5] * f9) + (fArr[2] * f8);
        float f15 = f12 * f12 * f12;
        float f16 = f13 * f13 * f13;
        float f17 = f14 * f14 * f14;
        float[] fArr2 = f45454f;
        return (fArr2[8] * f17) + (fArr2[5] * f16) + (fArr2[2] * f15);
    }

    @Override // p368q0.AbstractC10659c
    /* renamed from: f */
    public final long mo17157f(float f8, float f9, float f10, float f11, AbstractC10659c abstractC10659c) {
        float[] fArr = f45452d;
        float f12 = (fArr[6] * f10) + (fArr[3] * f9) + (fArr[0] * f8);
        float f13 = (fArr[7] * f10) + (fArr[4] * f9) + (fArr[1] * f8);
        float f14 = (fArr[8] * f10) + (fArr[5] * f9) + (fArr[2] * f8);
        float m6437Q = AbstractC3489c.m6437Q(f12);
        float m6437Q2 = AbstractC3489c.m6437Q(f13);
        float m6437Q3 = AbstractC3489c.m6437Q(f14);
        float[] fArr2 = f45453e;
        return AbstractC10513V.m16892b((fArr2[6] * m6437Q3) + (fArr2[3] * m6437Q2) + (fArr2[0] * m6437Q), (fArr2[7] * m6437Q3) + (fArr2[4] * m6437Q2) + (fArr2[1] * m6437Q), (fArr2[8] * m6437Q3) + (fArr2[5] * m6437Q2) + (fArr2[2] * m6437Q), f11, abstractC10659c);
    }
}
