package p072I2;

import java.io.Serializable;

/* renamed from: I2.A */
/* loaded from: classes3.dex */
public final class C1716A {

    /* renamed from: a */
    public int f6105a;

    /* renamed from: b */
    public int f6106b;

    /* renamed from: c */
    public int f6107c;

    /* renamed from: d */
    public int f6108d;

    /* renamed from: e */
    public int f6109e;

    /* renamed from: f */
    public int f6110f;

    /* renamed from: g */
    public Serializable f6111g;

    /* renamed from: a */
    public boolean m3762a(int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        if (!((i8 & (-2097152)) == -2097152) || (i9 = (i8 >>> 19) & 3) == 1 || (i10 = (i8 >>> 17) & 3) == 0 || (i11 = (i8 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i8 >>> 10) & 3) == 3) {
            return false;
        }
        this.f6105a = i9;
        this.f6111g = AbstractC1730b.f6165s[3 - i10];
        int i13 = AbstractC1730b.f6166t[i12];
        this.f6107c = i13;
        if (i9 == 2) {
            this.f6107c = i13 / 2;
        } else if (i9 == 0) {
            this.f6107c = i13 / 4;
        }
        int i14 = (i8 >>> 9) & 1;
        int i15 = 1152;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalArgumentException();
                }
                i15 = 384;
            }
        } else if (i9 != 3) {
            i15 = 576;
        }
        this.f6110f = i15;
        if (i10 == 3) {
            int i16 = i9 == 3 ? AbstractC1730b.f6167u[i11 - 1] : AbstractC1730b.f6168v[i11 - 1];
            this.f6109e = i16;
            this.f6106b = (((i16 * 12) / this.f6107c) + i14) * 4;
        } else {
            if (i9 == 3) {
                int i17 = i10 == 2 ? AbstractC1730b.f6169w[i11 - 1] : AbstractC1730b.f6170x[i11 - 1];
                this.f6109e = i17;
                this.f6106b = ((i17 * 144) / this.f6107c) + i14;
            } else {
                int i18 = AbstractC1730b.f6171y[i11 - 1];
                this.f6109e = i18;
                this.f6106b = (((i10 == 1 ? 72 : 144) * i18) / this.f6107c) + i14;
            }
        }
        this.f6108d = ((i8 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
