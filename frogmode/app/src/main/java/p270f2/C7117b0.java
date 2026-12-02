package p270f2;

import android.content.Context;
import android.graphics.Matrix;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p199X1.C5611A;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;

/* renamed from: f2.b0 */
/* loaded from: classes3.dex */
public final class C7117b0 implements InterfaceC7104P {

    /* renamed from: a */
    public final int f28638a;

    /* renamed from: b */
    public final int f28639b;

    /* renamed from: c */
    public float f28640c = -1.0f;

    /* renamed from: d */
    public final int f28641d = 9729;

    /* renamed from: e */
    public float f28642e = -1.0f;

    /* renamed from: f */
    public float f28643f = -1.0f;

    /* renamed from: g */
    public Matrix f28644g = new Matrix();

    public C7117b0(int i8, int i9) {
        this.f28638a = i8;
        this.f28639b = i9;
    }

    /* renamed from: h */
    public static C7117b0 m12456h(int i8, int i9) {
        AbstractC3489c.m6488y("width " + i8 + " must be positive", i8 > 0);
        AbstractC3489c.m6488y("height " + i9 + " must be positive", i9 > 0);
        return new C7117b0(i8, i9);
    }

    @Override // p270f2.InterfaceC7096H
    /* renamed from: a */
    public final InterfaceC7100L mo12437a(Context context, boolean z8) {
        return C7136l.m12468k(context, AbstractC8318Q.m13924t(this), C8354n0.f35980q, z8);
    }

    @Override // p270f2.InterfaceC7104P
    /* renamed from: b */
    public final Matrix mo12442b() {
        Matrix matrix = this.f28644g;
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
    public final int mo12444e() {
        return this.f28641d;
    }

    @Override // p270f2.InterfaceC7096H
    /* renamed from: f */
    public final boolean mo12438f(int i8, int i9) {
        mo12445g(i8, i9);
        Matrix matrix = this.f28644g;
        AbstractC3489c.m6427G(matrix);
        return matrix.isIdentity() && i8 == Math.round(this.f28642e) && i9 == Math.round(this.f28643f);
    }

    @Override // p270f2.InterfaceC7104P
    /* renamed from: g */
    public final C5611A mo12445g(int i8, int i9) {
        AbstractC3489c.m6488y("inputWidth must be positive", i8 > 0);
        AbstractC3489c.m6488y("inputHeight must be positive", i9 > 0);
        Matrix matrix = new Matrix();
        this.f28644g = matrix;
        float f8 = i8;
        this.f28642e = f8;
        float f9 = i9;
        this.f28643f = f9;
        int i10 = this.f28639b;
        int i11 = this.f28638a;
        if (i11 != -1 && i10 != -1) {
            this.f28640c = i11 / i10;
        }
        float f10 = this.f28640c;
        if (f10 != -1.0f) {
            float f11 = f8 / f9;
            if (f10 > f11) {
                matrix.setScale(f11 / f10, 1.0f);
                this.f28642e = this.f28643f * this.f28640c;
            } else {
                matrix.setScale(1.0f, f10 / f11);
                this.f28643f = this.f28642e / this.f28640c;
            }
        }
        if (i10 != -1) {
            if (i11 != -1) {
                this.f28642e = i11;
                this.f28643f = i10;
            } else {
                float f12 = i10;
                this.f28642e = (this.f28642e * f12) / this.f28643f;
                this.f28643f = f12;
            }
        }
        return new C5611A(Math.round(this.f28642e), Math.round(this.f28643f));
    }
}
