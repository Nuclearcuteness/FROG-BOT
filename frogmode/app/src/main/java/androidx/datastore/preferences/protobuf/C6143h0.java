package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* renamed from: androidx.datastore.preferences.protobuf.h0 */
/* loaded from: classes.dex */
public final class C6143h0 {

    /* renamed from: f */
    public static final C6143h0 f24695f = new C6143h0(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f24696a;

    /* renamed from: b */
    public int[] f24697b;

    /* renamed from: c */
    public Object[] f24698c;

    /* renamed from: d */
    public int f24699d = -1;

    /* renamed from: e */
    public boolean f24700e;

    public C6143h0(int i8, int[] iArr, Object[] objArr, boolean z8) {
        this.f24696a = i8;
        this.f24697b = iArr;
        this.f24698c = objArr;
        this.f24700e = z8;
    }

    /* renamed from: a */
    public final void m10425a(int i8) {
        int[] iArr = this.f24697b;
        if (i8 > iArr.length) {
            int i9 = this.f24696a;
            int i10 = (i9 / 2) + i9;
            if (i10 >= i8) {
                i8 = i10;
            }
            if (i8 < 8) {
                i8 = 8;
            }
            this.f24697b = Arrays.copyOf(iArr, i8);
            this.f24698c = Arrays.copyOf(this.f24698c, i8);
        }
    }

    /* renamed from: b */
    public final int m10426b() {
        int m10487T;
        int m10489V;
        int m10487T2;
        int i8 = this.f24699d;
        if (i8 != -1) {
            return i8;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f24696a; i10++) {
            int i11 = this.f24697b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 == 1) {
                    ((Long) this.f24698c[i10]).getClass();
                    m10487T2 = C6150l.m10487T(i12) + 8;
                } else if (i13 == 2) {
                    m10487T2 = C6150l.m10484Q(i12, (C6140g) this.f24698c[i10]);
                } else if (i13 == 3) {
                    m10487T = C6150l.m10487T(i12) * 2;
                    m10489V = ((C6143h0) this.f24698c[i10]).m10426b();
                } else {
                    if (i13 != 5) {
                        throw new IllegalStateException(C6105C.m10314b());
                    }
                    ((Integer) this.f24698c[i10]).getClass();
                    m10487T2 = C6150l.m10487T(i12) + 4;
                }
                i9 = m10487T2 + i9;
            } else {
                long longValue = ((Long) this.f24698c[i10]).longValue();
                m10487T = C6150l.m10487T(i12);
                m10489V = C6150l.m10489V(longValue);
            }
            i9 = m10489V + m10487T + i9;
        }
        this.f24699d = i9;
        return i9;
    }

    /* renamed from: c */
    public final void m10427c(int i8, Object obj) {
        if (!this.f24700e) {
            throw new UnsupportedOperationException();
        }
        m10425a(this.f24696a + 1);
        int[] iArr = this.f24697b;
        int i9 = this.f24696a;
        iArr[i9] = i8;
        this.f24698c[i9] = obj;
        this.f24696a = i9 + 1;
    }

    /* renamed from: d */
    public final void m10428d(C6112J c6112j) {
        if (this.f24696a == 0) {
            return;
        }
        c6112j.getClass();
        for (int i8 = 0; i8 < this.f24696a; i8++) {
            int i9 = this.f24697b[i8];
            Object obj = this.f24698c[i8];
            int i10 = i9 >>> 3;
            int i11 = i9 & 7;
            C6150l c6150l = (C6150l) c6112j.f24631a;
            if (i11 == 0) {
                c6150l.m10514p0(i10, ((Long) obj).longValue());
            } else if (i11 == 1) {
                c6150l.m10504f0(i10, ((Long) obj).longValue());
            } else if (i11 == 2) {
                c6150l.m10500b0(i10, (C6140g) obj);
            } else if (i11 == 3) {
                c6150l.m10511m0(i10, 3);
                ((C6143h0) obj).m10428d(c6112j);
                c6150l.m10511m0(i10, 4);
            } else {
                if (i11 != 5) {
                    throw new RuntimeException(C6105C.m10314b());
                }
                c6150l.m10502d0(i10, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C6143h0)) {
            return false;
        }
        C6143h0 c6143h0 = (C6143h0) obj;
        int i8 = this.f24696a;
        if (i8 == c6143h0.f24696a) {
            int[] iArr = this.f24697b;
            int[] iArr2 = c6143h0.f24697b;
            int i9 = 0;
            while (true) {
                if (i9 >= i8) {
                    Object[] objArr = this.f24698c;
                    Object[] objArr2 = c6143h0.f24698c;
                    int i10 = this.f24696a;
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (objArr[i11].equals(objArr2[i11])) {
                        }
                    }
                    return true;
                }
                if (iArr[i9] != iArr2[i9]) {
                    break;
                }
                i9++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = this.f24696a;
        int i9 = (527 + i8) * 31;
        int[] iArr = this.f24697b;
        int i10 = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i8; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = (i9 + i11) * 31;
        Object[] objArr = this.f24698c;
        int i14 = this.f24696a;
        for (int i15 = 0; i15 < i14; i15++) {
            i10 = (i10 * 31) + objArr[i15].hashCode();
        }
        return i13 + i10;
    }
}
