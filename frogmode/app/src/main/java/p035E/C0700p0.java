package p035E;

import p050F6.AbstractC1145n;

/* renamed from: E.p0 */
/* loaded from: classes.dex */
public final class C0700p0 {

    /* renamed from: a */
    public int f2462a;

    /* renamed from: b */
    public int f2463b;

    /* renamed from: c */
    public Object f2464c;

    /* renamed from: d */
    public Object f2465d;

    /* renamed from: e */
    public Object f2466e;

    /* renamed from: a */
    public int m1568a(int i8) {
        int i9 = this.f2462a + 1;
        int[] iArr = (int[]) this.f2464c;
        int length = iArr.length;
        if (i9 > length) {
            int i10 = length * 2;
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            AbstractC1145n.m2268b0(0, 0, 14, iArr, iArr2);
            AbstractC1145n.m2268b0(0, 0, 14, (int[]) this.f2465d, iArr3);
            this.f2464c = iArr2;
            this.f2465d = iArr3;
        }
        int i11 = this.f2462a;
        this.f2462a = i11 + 1;
        int length2 = ((int[]) this.f2466e).length;
        if (this.f2463b >= length2) {
            int i12 = length2 * 2;
            int[] iArr4 = new int[i12];
            int i13 = 0;
            while (i13 < i12) {
                int i14 = i13 + 1;
                iArr4[i13] = i14;
                i13 = i14;
            }
            AbstractC1145n.m2268b0(0, 0, 14, (int[]) this.f2466e, iArr4);
            this.f2466e = iArr4;
        }
        int i15 = this.f2463b;
        int[] iArr5 = (int[]) this.f2466e;
        this.f2463b = iArr5[i15];
        int[] iArr6 = (int[]) this.f2464c;
        iArr6[i11] = i8;
        ((int[]) this.f2465d)[i11] = i15;
        iArr5[i15] = i11;
        int i16 = iArr6[i11];
        while (i11 > 0) {
            int i17 = ((i11 + 1) >> 1) - 1;
            if (iArr6[i17] <= i16) {
                break;
            }
            m1569b(i17, i11);
            i11 = i17;
        }
        return i15;
    }

    /* renamed from: b */
    public void m1569b(int i8, int i9) {
        int[] iArr = (int[]) this.f2464c;
        int[] iArr2 = (int[]) this.f2465d;
        int[] iArr3 = (int[]) this.f2466e;
        int i10 = iArr[i8];
        iArr[i8] = iArr[i9];
        iArr[i9] = i10;
        int i11 = iArr2[i8];
        iArr2[i8] = iArr2[i9];
        iArr2[i9] = i11;
        iArr3[iArr2[i8]] = i8;
        iArr3[iArr2[i9]] = i9;
    }
}
