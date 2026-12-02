package p392t;

import p195W6.AbstractC5444k;

/* renamed from: t.a */
/* loaded from: classes.dex */
public abstract class AbstractC10901a {

    /* renamed from: a */
    public static final int[] f46490a = new int[0];

    /* renamed from: b */
    public static final long[] f46491b = new long[0];

    /* renamed from: c */
    public static final Object[] f46492c = new Object[0];

    /* renamed from: a */
    public static final int m17734a(int i8, int i9, int[] iArr) {
        AbstractC5444k.m9028h(iArr, "array");
        int i10 = i8 - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            int i13 = iArr[i12];
            if (i13 < i9) {
                i11 = i12 + 1;
            } else {
                if (i13 <= i9) {
                    return i12;
                }
                i10 = i12 - 1;
            }
        }
        return ~i11;
    }

    /* renamed from: b */
    public static final int m17735b(long[] jArr, int i8, long j8) {
        AbstractC5444k.m9028h(jArr, "array");
        int i9 = i8 - 1;
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) >>> 1;
            long j9 = jArr[i11];
            if (j9 < j8) {
                i10 = i11 + 1;
            } else {
                if (j9 <= j8) {
                    return i11;
                }
                i9 = i11 - 1;
            }
        }
        return ~i10;
    }
}
