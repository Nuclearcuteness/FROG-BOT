package p270f2;

import android.content.Context;
import android.graphics.Matrix;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p199X1.C5611A;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;

/* renamed from: f2.e0 */
/* loaded from: classes3.dex */
public final class C7123e0 implements InterfaceC7104P {

    /* renamed from: a */
    public final float f28661a;

    /* renamed from: b */
    public final Matrix f28662b;

    /* renamed from: c */
    public Matrix f28663c;

    public C7123e0(float f8) {
        this.f28661a = f8;
        Matrix matrix = new Matrix();
        this.f28662b = matrix;
        matrix.postScale(1.0f, 1.0f);
        matrix.postRotate(f8);
    }

    @Override // p270f2.InterfaceC7096H
    /* renamed from: a */
    public final InterfaceC7100L mo12437a(Context context, boolean z8) {
        return C7136l.m12468k(context, AbstractC8318Q.m13924t(this), C8354n0.f35980q, z8);
    }

    @Override // p270f2.InterfaceC7104P
    /* renamed from: b */
    public final Matrix mo12442b() {
        Matrix matrix = this.f28663c;
        AbstractC3489c.m6428H(matrix, "configure must be called first");
        return matrix;
    }

    @Override // p270f2.InterfaceC7104P
    /* renamed from: c */
    public final /* synthetic */ float[] mo12443c(long j8) {
        return AbstractC4069E1.m7215a(this, j8);
    }

    @Override // p172U1.InterfaceC4703o
    /* renamed from: d */
    public final long mo7690d(long j8) {
        return j8;
    }

    @Override // p270f2.InterfaceC7104P
    /* renamed from: e */
    public final /* synthetic */ int mo12444e() {
        return 9729;
    }

    @Override // p270f2.InterfaceC7096H
    /* renamed from: f */
    public final boolean mo12438f(int i8, int i9) {
        C5611A mo12445g = mo12445g(i8, i9);
        Matrix matrix = this.f28663c;
        AbstractC3489c.m6427G(matrix);
        return matrix.isIdentity() && i8 == mo12445g.f22433a && i9 == mo12445g.f22434b;
    }

    @Override // p270f2.InterfaceC7104P
    /* renamed from: g */
    public final C5611A mo12445g(int i8, int i9) {
        AbstractC3489c.m6488y("inputWidth must be positive", i8 > 0);
        AbstractC3489c.m6488y("inputHeight must be positive", i9 > 0);
        Matrix matrix = this.f28662b;
        this.f28663c = new Matrix(matrix);
        if (matrix.isIdentity()) {
            return new C5611A(i8, i9);
        }
        float f8 = i8;
        float f9 = i9;
        float f10 = f8 / f9;
        this.f28663c.preScale(f10, 1.0f);
        this.f28663c.postScale(1.0f / f10, 1.0f);
        float[][] fArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}};
        float f11 = Float.MIN_VALUE;
        float f12 = Float.MIN_VALUE;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i10 = 0; i10 < 4; i10++) {
            float[] fArr2 = fArr[i10];
            this.f28663c.mapPoints(fArr2);
            f13 = Math.min(f13, fArr2[0]);
            f11 = Math.max(f11, fArr2[0]);
            f14 = Math.min(f14, fArr2[1]);
            f12 = Math.max(f12, fArr2[1]);
        }
        float f15 = (f11 - f13) / 2.0f;
        float f16 = (f12 - f14) / 2.0f;
        this.f28663c.postScale(1.0f / f15, 1.0f / f16);
        return new C5611A(Math.round(f8 * f15), Math.round(f9 * f16));
    }
}
