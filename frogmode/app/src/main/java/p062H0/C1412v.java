package p062H0;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: H0.v */
/* loaded from: classes.dex */
public final class C1412v {

    /* renamed from: a */
    public int[] f4924a;

    /* renamed from: b */
    public int f4925b;

    public C1412v() {
        this.f4924a = new int[10];
    }

    /* renamed from: a */
    public int m3099a() {
        int[] iArr = this.f4924a;
        int i8 = this.f4925b - 1;
        this.f4925b = i8;
        return iArr[i8];
    }

    /* renamed from: b */
    public void m3100b(int i8) {
        int i9 = this.f4925b;
        int[] iArr = this.f4924a;
        if (i9 >= iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f4924a = copyOf;
        }
        int[] iArr2 = this.f4924a;
        int i10 = this.f4925b;
        this.f4925b = i10 + 1;
        iArr2[i10] = i8;
    }

    /* renamed from: c */
    public void m3101c(int i8, int i9, int i10) {
        int i11 = this.f4925b;
        int i12 = i11 + 3;
        int[] iArr = this.f4924a;
        if (i12 >= iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f4924a = copyOf;
        }
        int[] iArr2 = this.f4924a;
        iArr2[i11] = i8 + i10;
        iArr2[i11 + 1] = i9 + i10;
        iArr2[i11 + 2] = i10;
        this.f4925b = i12;
    }

    /* renamed from: d */
    public void m3102d(int i8, int i9, int i10, int i11) {
        int i12 = this.f4925b;
        int i13 = i12 + 4;
        int[] iArr = this.f4924a;
        if (i13 >= iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f4924a = copyOf;
        }
        int[] iArr2 = this.f4924a;
        iArr2[i12] = i8;
        iArr2[i12 + 1] = i9;
        iArr2[i12 + 2] = i10;
        iArr2[i12 + 3] = i11;
        this.f4925b = i13;
    }

    /* renamed from: e */
    public void m3103e(int i8, int i9) {
        if (i8 < i9) {
            int i10 = i8 - 3;
            for (int i11 = i8; i11 < i9; i11 += 3) {
                int[] iArr = this.f4924a;
                int i12 = iArr[i11];
                int i13 = iArr[i9];
                if (i12 < i13 || (i12 == i13 && iArr[i11 + 1] <= iArr[i9 + 1])) {
                    i10 += 3;
                    m3104f(i10, i11);
                }
            }
            m3104f(i10 + 3, i9);
            m3103e(i8, i10);
            m3103e(i10 + 6, i9);
        }
    }

    /* renamed from: f */
    public void m3104f(int i8, int i9) {
        int[] iArr = this.f4924a;
        int i10 = iArr[i8];
        iArr[i8] = iArr[i9];
        iArr[i9] = i10;
        int i11 = i8 + 1;
        int i12 = i9 + 1;
        int i13 = iArr[i11];
        iArr[i11] = iArr[i12];
        iArr[i12] = i13;
        int i14 = i8 + 2;
        int i15 = i9 + 2;
        int i16 = iArr[i14];
        iArr[i14] = iArr[i15];
        iArr[i15] = i16;
    }

    public C1412v(int i8) {
        this.f4924a = new int[i8];
    }
}
