package p384s;

import p195W6.AbstractC5444k;

/* renamed from: s.F */
/* loaded from: classes.dex */
public abstract class AbstractC10815F {

    /* renamed from: a */
    public static final long[] f46021a = {-9187201950435737345L, -1};

    static {
        new C10846z(0);
    }

    /* renamed from: a */
    public static final void m17362a(long[] jArr, int i8) {
        AbstractC5444k.m9028h(jArr, "metadata");
        int i9 = (i8 + 7) >> 3;
        for (int i10 = 0; i10 < i9; i10++) {
            long j8 = jArr[i10] & (-9187201950435737472L);
            jArr[i10] = (-72340172838076674L) & ((~j8) + (j8 >>> 7));
        }
        int length = jArr.length;
        int i11 = length - 1;
        int i12 = length - 2;
        jArr[i12] = (jArr[i12] & 72057594037927935L) | (-72057594037927936L);
        jArr[i11] = jArr[0];
    }

    /* renamed from: b */
    public static final int m17363b(long[] jArr, int i8, int i9) {
        AbstractC5444k.m9028h(jArr, "metadata");
        while (i8 < i9) {
            if (((jArr[i8 >> 3] >> ((i8 & 7) << 3)) & 255) == 128) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m17364c(int i8) {
        if (i8 == 7) {
            return 6;
        }
        return i8 - (i8 / 8);
    }

    /* renamed from: d */
    public static final int m17365d(int i8) {
        if (i8 == 0) {
            return 6;
        }
        return (i8 * 2) + 1;
    }

    /* renamed from: e */
    public static final int m17366e(int i8) {
        if (i8 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i8);
        }
        return 0;
    }

    /* renamed from: f */
    public static final int m17367f(int i8) {
        if (i8 == 7) {
            return 8;
        }
        return ((i8 - 1) / 7) + i8;
    }
}
