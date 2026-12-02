package p003A2;

import java.util.Arrays;
import java.util.Random;

/* renamed from: A2.s0 */
/* loaded from: classes3.dex */
public final class C0094s0 {

    /* renamed from: a */
    public final Random f343a;

    /* renamed from: b */
    public final int[] f344b;

    /* renamed from: c */
    public final int[] f345c;

    public C0094s0() {
        this(new Random());
    }

    /* renamed from: a */
    public final C0094s0 m324a(int i8, int i9) {
        int[] iArr;
        Random random;
        int[] iArr2 = new int[i9];
        int[] iArr3 = new int[i9];
        int i10 = 0;
        while (true) {
            iArr = this.f344b;
            random = this.f343a;
            if (i10 >= i9) {
                break;
            }
            iArr2[i10] = random.nextInt(iArr.length + 1);
            int i11 = i10 + 1;
            int nextInt = random.nextInt(i11);
            iArr3[i10] = iArr3[nextInt];
            iArr3[nextInt] = i10 + i8;
            i10 = i11;
        }
        Arrays.sort(iArr2);
        int[] iArr4 = new int[iArr.length + i9];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < iArr.length + i9; i14++) {
            if (i12 >= i9 || i13 != iArr2[i12]) {
                int i15 = i13 + 1;
                int i16 = iArr[i13];
                iArr4[i14] = i16;
                if (i16 >= i8) {
                    iArr4[i14] = i16 + i9;
                }
                i13 = i15;
            } else {
                iArr4[i14] = iArr3[i12];
                i12++;
            }
        }
        return new C0094s0(iArr4, new Random(random.nextLong()));
    }

    public C0094s0(int[] iArr, long j8) {
        this(Arrays.copyOf(iArr, iArr.length), new Random(j8));
    }

    public C0094s0(int[] iArr, Random random) {
        this.f344b = iArr;
        this.f343a = random;
        this.f345c = new int[iArr.length];
        for (int i8 = 0; i8 < iArr.length; i8++) {
            this.f345c[iArr[i8]] = i8;
        }
    }

    public C0094s0(Random random) {
        this(new int[0], random);
    }
}
