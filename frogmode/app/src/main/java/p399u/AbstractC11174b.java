package p399u;

import p129P.AbstractC3487a;
import p349o.AbstractC10303E;

/* renamed from: u.b */
/* loaded from: classes3.dex */
public abstract class AbstractC11174b {

    /* renamed from: a */
    public static final float[] f47534a;

    static {
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float[] fArr = new float[101];
        f47534a = fArr;
        float[] fArr2 = new float[101];
        float f16 = 0.0f;
        float f17 = 0.0f;
        int i8 = 0;
        while (true) {
            float f18 = 1.0f;
            if (i8 >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f19 = i8 / 100;
            float f20 = 1.0f;
            while (true) {
                f8 = ((f20 - f16) / 2.0f) + f16;
                f9 = f18 - f8;
                f10 = f8 * 3.0f * f9;
                f11 = f8 * f8 * f8;
                float m16461o = AbstractC10303E.m16461o(f8, 0.35000002f, f9 * 0.175f, f10) + f11;
                if (Math.abs(m16461o - f19) < 1.0E-5d) {
                    break;
                }
                if (m16461o > f19) {
                    f20 = f8;
                } else {
                    f16 = f8;
                }
                f18 = 1.0f;
            }
            float f21 = 0.5f;
            fArr[i8] = (((f9 * 0.5f) + f8) * f10) + f11;
            float f22 = 1.0f;
            while (true) {
                f12 = ((f22 - f17) / 2.0f) + f17;
                f13 = 1.0f - f12;
                f14 = f12 * 3.0f * f13;
                f15 = f12 * f12 * f12;
                float m16461o2 = AbstractC10303E.m16461o(f13, f21, f12, f14) + f15;
                float f23 = f22;
                if (Math.abs(m16461o2 - f19) >= 1.0E-5d) {
                    if (m16461o2 > f19) {
                        f22 = f12;
                    } else {
                        f17 = f12;
                        f22 = f23;
                    }
                    f21 = 0.5f;
                }
            }
            fArr2[i8] = (((f12 * 0.35000002f) + (f13 * 0.175f)) * f14) + f15;
            i8++;
        }
    }

    /* renamed from: a */
    public static double m18409a(float f8, float f9) {
        return Math.log((Math.abs(f8) * 0.35f) / f9);
    }

    /* renamed from: b */
    public static C11172a m18410b(float f8) {
        float f9 = 0.0f;
        float f10 = 1.0f;
        float m6300D = AbstractC3487a.m6300D(f8, 0.0f, 1.0f);
        float f11 = 100;
        int i8 = (int) (f11 * m6300D);
        if (i8 < 100) {
            float f12 = i8 / f11;
            int i9 = i8 + 1;
            float f13 = i9 / f11;
            float[] fArr = f47534a;
            float f14 = fArr[i8];
            float f15 = (fArr[i9] - f14) / (f13 - f12);
            float f16 = ((m6300D - f12) * f15) + f14;
            f9 = f15;
            f10 = f16;
        }
        return new C11172a(f10, f9);
    }
}
