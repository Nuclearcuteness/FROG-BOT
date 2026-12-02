package p270f2;

import android.opengl.Matrix;
import java.util.Arrays;
import java.util.List;
import p129P.AbstractC3489c;
import p199X1.C5611A;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;

/* renamed from: f2.Q */
/* loaded from: classes3.dex */
public abstract class AbstractC7105Q {

    /* renamed from: a */
    public static final float[][] f28576a = {new float[]{1.0f, 0.0f, 0.0f, 1.0f}, new float[]{-1.0f, 0.0f, 0.0f, 1.0f}, new float[]{0.0f, 1.0f, 0.0f, 1.0f}, new float[]{0.0f, -1.0f, 0.0f, 1.0f}, new float[]{0.0f, 0.0f, 1.0f, 1.0f}, new float[]{0.0f, 0.0f, -1.0f, 1.0f}};

    /* renamed from: a */
    public static boolean m12446a(float[] fArr) {
        float f8 = fArr[0];
        float f9 = fArr[1];
        return f8 == f9 && f9 == fArr[2];
    }

    /* renamed from: b */
    public static float[] m12447b(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        AbstractC3489c.m6488y("Expecting 4 plane parameters", fArr2.length == 4);
        float f8 = fArr[0];
        float f9 = fArr3[0];
        float f10 = fArr2[0];
        float f11 = fArr[1];
        float f12 = fArr3[1];
        float f13 = fArr2[1];
        float f14 = fArr[2];
        float f15 = fArr3[2];
        float f16 = fArr2[2];
        float f17 = ((f14 - f15) * f16) + ((f11 - f12) * f13) + ((f8 - f9) * f10);
        float f18 = fArr4[0] - f9;
        float f19 = fArr4[1] - f12;
        float f20 = fArr4[2] - f15;
        float f21 = f17 / ((f16 * f20) + ((f13 * f19) + (f10 * f18)));
        return new float[]{(f18 * f21) + f9, (f19 * f21) + f12, (f20 * f21) + f15, 1.0f};
    }

    /* renamed from: c */
    public static C5611A m12448c(int i8, int i9, List list) {
        AbstractC3489c.m6488y("inputWidth must be positive", i8 > 0);
        AbstractC3489c.m6488y("inputHeight must be positive", i9 > 0);
        C5611A c5611a = new C5611A(i8, i9);
        for (int i10 = 0; i10 < list.size(); i10++) {
            c5611a = ((InterfaceC7104P) list.get(i10)).mo12445g(c5611a.f22433a, c5611a.f22434b);
        }
        return c5611a;
    }

    /* renamed from: d */
    public static boolean m12449d(float[] fArr, float[] fArr2) {
        AbstractC3489c.m6488y("Expecting 4 plane parameters", fArr2.length == 4);
        return (fArr2[2] * fArr[2]) + ((fArr2[1] * fArr[1]) + (fArr2[0] * fArr[0])) <= fArr2[3];
    }

    /* renamed from: e */
    public static C8354n0 m12450e(float[] fArr, C8354n0 c8354n0) {
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i8 = 0;
        int i9 = 0;
        while (i8 < c8354n0.f35982p) {
            float[] fArr2 = new float[4];
            float[] fArr3 = fArr;
            Matrix.multiplyMV(fArr2, 0, fArr3, 0, (float[]) c8354n0.get(i8), 0);
            float f8 = fArr2[0];
            float f9 = fArr2[3];
            fArr2[0] = f8 / f9;
            fArr2[1] = fArr2[1] / f9;
            fArr2[2] = fArr2[2] / f9;
            fArr2[3] = 1.0f;
            int i10 = i9 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i10);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i9] = fArr2;
            i8++;
            i9 = i10;
            fArr = fArr3;
        }
        return AbstractC8318Q.m13920n(i9, objArr);
    }
}
