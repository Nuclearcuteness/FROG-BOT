package p166T3;

import p195W6.AbstractC5444k;

/* renamed from: T3.j */
/* loaded from: classes3.dex */
public abstract class AbstractC4509j {

    /* renamed from: a */
    public static final String f17454a;

    static {
        String m7576g = C4521v.m7576g("Data");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"Data\")");
        f17454a = m7576g;
    }

    /* renamed from: a */
    public static final Boolean[] m7563a(boolean[] zArr) {
        int length = zArr.length;
        Boolean[] boolArr = new Boolean[length];
        for (int i8 = 0; i8 < length; i8++) {
            boolArr[i8] = Boolean.valueOf(zArr[i8]);
        }
        return boolArr;
    }

    /* renamed from: b */
    public static final Byte[] m7564b(byte[] bArr) {
        int length = bArr.length;
        Byte[] bArr2 = new Byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            bArr2[i8] = Byte.valueOf(bArr[i8]);
        }
        return bArr2;
    }

    /* renamed from: c */
    public static final Double[] m7565c(double[] dArr) {
        int length = dArr.length;
        Double[] dArr2 = new Double[length];
        for (int i8 = 0; i8 < length; i8++) {
            dArr2[i8] = Double.valueOf(dArr[i8]);
        }
        return dArr2;
    }

    /* renamed from: d */
    public static final Float[] m7566d(float[] fArr) {
        int length = fArr.length;
        Float[] fArr2 = new Float[length];
        for (int i8 = 0; i8 < length; i8++) {
            fArr2[i8] = Float.valueOf(fArr[i8]);
        }
        return fArr2;
    }

    /* renamed from: e */
    public static final Integer[] m7567e(int[] iArr) {
        int length = iArr.length;
        Integer[] numArr = new Integer[length];
        for (int i8 = 0; i8 < length; i8++) {
            numArr[i8] = Integer.valueOf(iArr[i8]);
        }
        return numArr;
    }

    /* renamed from: f */
    public static final Long[] m7568f(long[] jArr) {
        int length = jArr.length;
        Long[] lArr = new Long[length];
        for (int i8 = 0; i8 < length; i8++) {
            lArr[i8] = Long.valueOf(jArr[i8]);
        }
        return lArr;
    }
}
