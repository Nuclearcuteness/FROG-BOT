package p261e0;

/* renamed from: e0.f */
/* loaded from: classes.dex */
public final class C6933f {

    /* renamed from: a */
    public final int f27771a;

    /* renamed from: b */
    public final long[] f27772b;

    /* renamed from: c */
    public final Object[] f27773c;

    public C6933f(int i8, long[] jArr, Object[] objArr) {
        this.f27771a = i8;
        this.f27772b = jArr;
        this.f27773c = objArr;
    }

    /* renamed from: a */
    public final int m12227a(long j8) {
        int i8 = this.f27771a - 1;
        if (i8 != -1) {
            long[] jArr = this.f27772b;
            int i9 = 0;
            if (i8 != 0) {
                while (i9 <= i8) {
                    int i10 = (i9 + i8) >>> 1;
                    long j9 = jArr[i10] - j8;
                    if (j9 < 0) {
                        i9 = i10 + 1;
                    } else {
                        if (j9 <= 0) {
                            return i10;
                        }
                        i8 = i10 - 1;
                    }
                }
                return -(i9 + 1);
            }
            long j10 = jArr[0];
            if (j10 == j8) {
                return 0;
            }
            if (j10 > j8) {
                return -2;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public final C6933f m12228b(long j8, Object obj) {
        long[] jArr;
        int i8;
        Object[] objArr = this.f27773c;
        int i9 = 0;
        int i10 = 0;
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                i10++;
            }
        }
        int i11 = i10 + 1;
        long[] jArr2 = new long[i11];
        Object[] objArr2 = new Object[i11];
        if (i11 > 1) {
            int i12 = 0;
            while (true) {
                jArr = this.f27772b;
                i8 = this.f27771a;
                if (i9 >= i11 || i12 >= i8) {
                    break;
                }
                long j9 = jArr[i12];
                Object obj3 = objArr[i12];
                if (j9 > j8) {
                    jArr2[i9] = j8;
                    objArr2[i9] = obj;
                    i9++;
                    break;
                }
                if (obj3 != null) {
                    jArr2[i9] = j9;
                    objArr2[i9] = obj3;
                    i9++;
                }
                i12++;
            }
            if (i12 == i8) {
                jArr2[i10] = j8;
                objArr2[i10] = obj;
            } else {
                while (i9 < i11) {
                    long j10 = jArr[i12];
                    Object obj4 = objArr[i12];
                    if (obj4 != null) {
                        jArr2[i9] = j10;
                        objArr2[i9] = obj4;
                        i9++;
                    }
                    i12++;
                }
            }
        } else {
            jArr2[0] = j8;
            objArr2[0] = obj;
        }
        return new C6933f(i11, jArr2, objArr2);
    }
}
