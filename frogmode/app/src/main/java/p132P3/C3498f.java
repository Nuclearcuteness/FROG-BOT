package p132P3;

import android.animation.TypeEvaluator;
import p248c5.AbstractC6537b;
import p334m1.C10112d;

/* renamed from: P3.f */
/* loaded from: classes3.dex */
public final class C3498f implements TypeEvaluator {

    /* renamed from: a */
    public C10112d[] f12698a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f8, Object obj, Object obj2) {
        C10112d[] c10112dArr = (C10112d[]) obj;
        C10112d[] c10112dArr2 = (C10112d[]) obj2;
        if (!AbstractC6537b.m11514s(c10112dArr, c10112dArr2)) {
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
        if (!AbstractC6537b.m11514s(this.f12698a, c10112dArr)) {
            this.f12698a = AbstractC6537b.m11521z(c10112dArr);
        }
        for (int i8 = 0; i8 < c10112dArr.length; i8++) {
            C10112d c10112d = this.f12698a[i8];
            C10112d c10112d2 = c10112dArr[i8];
            C10112d c10112d3 = c10112dArr2[i8];
            c10112d.getClass();
            c10112d.f43295a = c10112d2.f43295a;
            int i9 = 0;
            while (true) {
                float[] fArr = c10112d2.f43296b;
                if (i9 < fArr.length) {
                    c10112d.f43296b[i9] = (c10112d3.f43296b[i9] * f8) + ((1.0f - f8) * fArr[i9]);
                    i9++;
                }
            }
        }
        return this.f12698a;
    }
}
