package p068H7;

import p195W6.AbstractC5444k;

/* renamed from: H7.E */
/* loaded from: classes.dex */
public final class C1489E {

    /* renamed from: a */
    public int f5219a;

    /* renamed from: b */
    public final int[] f5220b = new int[10];

    /* renamed from: a */
    public final int m3195a() {
        if ((this.f5219a & 128) != 0) {
            return this.f5220b[7];
        }
        return 65535;
    }

    /* renamed from: b */
    public final void m3196b(C1489E c1489e) {
        AbstractC5444k.m9028h(c1489e, "other");
        for (int i8 = 0; i8 < 10; i8++) {
            if (((1 << i8) & c1489e.f5219a) != 0) {
                m3197c(i8, c1489e.f5220b[i8]);
            }
        }
    }

    /* renamed from: c */
    public final void m3197c(int i8, int i9) {
        if (i8 >= 0) {
            int[] iArr = this.f5220b;
            if (i8 >= iArr.length) {
                return;
            }
            this.f5219a = (1 << i8) | this.f5219a;
            iArr[i8] = i9;
        }
    }
}
