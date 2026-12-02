package p181V1;

import p008B.AbstractC0203L;
import p129P.AbstractC3489c;

/* renamed from: V1.k */
/* loaded from: classes3.dex */
public final class C4888k {

    /* renamed from: a */
    public final int f19525a;

    /* renamed from: b */
    public final int f19526b;

    /* renamed from: c */
    public final float[] f19527c;

    /* renamed from: d */
    public final boolean f19528d;

    /* renamed from: e */
    public final boolean f19529e;

    public C4888k(int i8, int i9, float[] fArr) {
        boolean z8 = false;
        AbstractC3489c.m6488y("Input channel count must be positive.", i8 > 0);
        AbstractC3489c.m6488y("Output channel count must be positive.", i9 > 0);
        AbstractC3489c.m6488y("Coefficient array length is invalid.", fArr.length == i8 * i9);
        this.f19525a = i8;
        this.f19526b = i9;
        for (int i10 = 0; i10 < fArr.length; i10++) {
            if (fArr[i10] < 0.0f) {
                throw new IllegalArgumentException(AbstractC0203L.m513n("Coefficient at index ", i10, " is negative."));
            }
        }
        this.f19527c = fArr;
        int i11 = 0;
        boolean z9 = true;
        boolean z10 = true;
        boolean z11 = true;
        while (i11 < i8) {
            int i12 = 0;
            while (i12 < i9) {
                float f8 = this.f19527c[(this.f19526b * i11) + i12];
                boolean z12 = i11 == i12;
                if (f8 != 1.0f && z12) {
                    z11 = false;
                }
                if (f8 != 0.0f) {
                    z9 = false;
                    if (!z12) {
                        z10 = false;
                    }
                }
                i12++;
            }
            i11++;
        }
        this.f19528d = z9;
        if (this.f19525a == this.f19526b && z10 && z11) {
            z8 = true;
        }
        this.f19529e = z8;
    }

    /* renamed from: a */
    public static C4888k m8145a(int i8, int i9) {
        float[] fArr;
        if (i8 == i9) {
            fArr = new float[i9 * i9];
            for (int i10 = 0; i10 < i9; i10++) {
                fArr[(i9 * i10) + i10] = 1.0f;
            }
        } else if (i8 == 1 && i9 == 2) {
            fArr = new float[]{1.0f, 1.0f};
        } else {
            if (i8 != 2 || i9 != 1) {
                throw new UnsupportedOperationException(AbstractC0203L.m510k(i8, i9, "Default channel mixing coefficients for ", "->", " are not yet implemented."));
            }
            fArr = new float[]{0.5f, 0.5f};
        }
        return new C4888k(i8, i9, fArr);
    }
}
