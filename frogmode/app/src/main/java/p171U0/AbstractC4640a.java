package p171U0;

/* renamed from: U0.a */
/* loaded from: classes.dex */
public abstract class AbstractC4640a {

    /* renamed from: a */
    public static final int[] f17998a = new int[0];

    /* renamed from: b */
    public static final Object[] f17999b = new Object[0];

    /* renamed from: a */
    public static final int m7685a(int i8, int i9, int[] iArr) {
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
}
