package p277g0;

import java.util.ArrayList;
import java.util.Iterator;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1146o;
import p204X6.InterfaceC5668a;

/* renamed from: g0.k */
/* loaded from: classes.dex */
public final class C7358k implements Iterable, InterfaceC5668a {

    /* renamed from: q */
    public static final C7358k f30174q = new C7358k(0, 0, 0, null);

    /* renamed from: m */
    public final long f30175m;

    /* renamed from: n */
    public final long f30176n;

    /* renamed from: o */
    public final int f30177o;

    /* renamed from: p */
    public final int[] f30178p;

    public C7358k(long j8, long j9, int i8, int[] iArr) {
        this.f30175m = j8;
        this.f30176n = j9;
        this.f30177o = i8;
        this.f30178p = iArr;
    }

    /* renamed from: a */
    public final C7358k m12706a(C7358k c7358k) {
        C7358k c7358k2;
        int[] iArr;
        C7358k c7358k3 = f30174q;
        if (c7358k == c7358k3) {
            return this;
        }
        if (this == c7358k3) {
            return c7358k3;
        }
        int i8 = c7358k.f30177o;
        int[] iArr2 = c7358k.f30178p;
        long j8 = c7358k.f30176n;
        long j9 = c7358k.f30175m;
        int i9 = this.f30177o;
        if (i8 == i9 && iArr2 == (iArr = this.f30178p)) {
            return new C7358k(this.f30175m & (~j9), this.f30176n & (~j8), i9, iArr);
        }
        if (iArr2 != null) {
            c7358k2 = this;
            for (int i10 : iArr2) {
                c7358k2 = c7358k2.m12707h(i10);
            }
        } else {
            c7358k2 = this;
        }
        int i11 = c7358k.f30177o;
        if (j8 != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if (((1 << i12) & j8) != 0) {
                    c7358k2 = c7358k2.m12707h(i12 + i11);
                }
            }
        }
        if (j9 != 0) {
            for (int i13 = 0; i13 < 64; i13++) {
                if (((1 << i13) & j9) != 0) {
                    c7358k2 = c7358k2.m12707h(i13 + 64 + i11);
                }
            }
        }
        return c7358k2;
    }

    /* renamed from: h */
    public final C7358k m12707h(int i8) {
        int[] iArr;
        int m12741b;
        int i9 = this.f30177o;
        int i10 = i8 - i9;
        if (i10 >= 0 && i10 < 64) {
            long j8 = 1 << i10;
            long j9 = this.f30176n;
            if ((j9 & j8) != 0) {
                return new C7358k(this.f30175m, j9 & (~j8), i9, this.f30178p);
            }
        } else if (i10 >= 64 && i10 < 128) {
            long j10 = 1 << (i10 - 64);
            long j11 = this.f30175m;
            if ((j11 & j10) != 0) {
                return new C7358k((~j10) & j11, this.f30176n, i9, this.f30178p);
            }
        } else if (i10 < 0 && (iArr = this.f30178p) != null && (m12741b = AbstractC7366s.m12741b(iArr, i8)) >= 0) {
            int length = iArr.length;
            int i11 = length - 1;
            if (i11 == 0) {
                return new C7358k(this.f30175m, this.f30176n, this.f30177o, null);
            }
            int[] iArr2 = new int[i11];
            if (m12741b > 0) {
                AbstractC1145n.m2265Y(0, 0, m12741b, iArr, iArr2);
            }
            if (m12741b < i11) {
                AbstractC1145n.m2265Y(m12741b, m12741b + 1, length, iArr, iArr2);
            }
            return new C7358k(this.f30175m, this.f30176n, this.f30177o, iArr2);
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1146o(new C7357j(this, null)).iterator();
    }

    /* renamed from: j */
    public final boolean m12708j(int i8) {
        int[] iArr;
        int i9 = i8 - this.f30177o;
        return (i9 < 0 || i9 >= 64) ? (i9 < 64 || i9 >= 128) ? i9 <= 0 && (iArr = this.f30178p) != null && AbstractC7366s.m12741b(iArr, i8) >= 0 : ((1 << (i9 - 64)) & this.f30175m) != 0 : ((1 << i9) & this.f30176n) != 0;
    }

    /* renamed from: k */
    public final C7358k m12709k(C7358k c7358k) {
        C7358k c7358k2;
        int[] iArr;
        C7358k c7358k3 = c7358k;
        C7358k c7358k4 = f30174q;
        if (c7358k3 == c7358k4) {
            return this;
        }
        if (this == c7358k4) {
            return c7358k3;
        }
        int i8 = c7358k3.f30177o;
        long j8 = this.f30176n;
        long j9 = this.f30175m;
        int[] iArr2 = c7358k3.f30178p;
        long j10 = c7358k3.f30176n;
        long j11 = c7358k3.f30175m;
        int i9 = this.f30177o;
        if (i8 == i9 && iArr2 == (iArr = this.f30178p)) {
            return new C7358k(j9 | j11, j8 | j10, i9, iArr);
        }
        int i10 = 0;
        int[] iArr3 = this.f30178p;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i11 : iArr3) {
                    c7358k3 = c7358k3.m12710l(i11);
                }
            }
            int i12 = this.f30177o;
            if (j8 != 0) {
                for (int i13 = 0; i13 < 64; i13++) {
                    if (((1 << i13) & j8) != 0) {
                        c7358k3 = c7358k3.m12710l(i13 + i12);
                    }
                }
            }
            if (j9 != 0) {
                while (i10 < 64) {
                    if (((1 << i10) & j9) != 0) {
                        c7358k3 = c7358k3.m12710l(i10 + 64 + i12);
                    }
                    i10++;
                }
            }
            return c7358k3;
        }
        if (iArr2 != null) {
            c7358k2 = this;
            for (int i14 : iArr2) {
                c7358k2 = c7358k2.m12710l(i14);
            }
        } else {
            c7358k2 = this;
        }
        int i15 = c7358k3.f30177o;
        if (j10 != 0) {
            for (int i16 = 0; i16 < 64; i16++) {
                if (((1 << i16) & j10) != 0) {
                    c7358k2 = c7358k2.m12710l(i16 + i15);
                }
            }
        }
        if (j11 != 0) {
            while (i10 < 64) {
                if (((1 << i10) & j11) != 0) {
                    c7358k2 = c7358k2.m12710l(i10 + 64 + i15);
                }
                i10++;
            }
        }
        return c7358k2;
    }

    /* renamed from: l */
    public final C7358k m12710l(int i8) {
        long j8;
        int i9;
        long j9;
        int i10 = this.f30177o;
        int i11 = i8 - i10;
        long j10 = this.f30176n;
        long j11 = 1;
        if (i11 < 0 || i11 >= 64) {
            long j12 = this.f30175m;
            if (i11 < 64 || i11 >= 128) {
                int[] iArr = this.f30178p;
                if (i11 < 128) {
                    if (iArr == null) {
                        return new C7358k(j12, j10, i10, new int[]{i8});
                    }
                    int m12741b = AbstractC7366s.m12741b(iArr, i8);
                    if (m12741b < 0) {
                        int i12 = -(m12741b + 1);
                        int length = iArr.length;
                        int[] iArr2 = new int[length + 1];
                        AbstractC1145n.m2265Y(0, 0, i12, iArr, iArr2);
                        AbstractC1145n.m2265Y(i12 + 1, i12, length, iArr, iArr2);
                        iArr2[i12] = i8;
                        return new C7358k(this.f30175m, this.f30176n, this.f30177o, iArr2);
                    }
                } else if (!m12708j(i8)) {
                    int i13 = ((i8 + 1) / 64) * 64;
                    int i14 = this.f30177o;
                    ArrayList arrayList = null;
                    long j13 = j12;
                    while (true) {
                        if (i14 >= i13) {
                            j8 = j10;
                            i9 = i14;
                            break;
                        }
                        if (j10 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArr != null) {
                                    int length2 = iArr.length;
                                    int i15 = 0;
                                    while (i15 < length2) {
                                        arrayList.add(Integer.valueOf(iArr[i15]));
                                        i15++;
                                        j11 = j11;
                                    }
                                }
                            }
                            j9 = j11;
                            for (int i16 = 0; i16 < 64; i16++) {
                                if (((j9 << i16) & j10) != 0) {
                                    arrayList.add(Integer.valueOf(i16 + i14));
                                }
                            }
                        } else {
                            j9 = j11;
                        }
                        if (j13 == 0) {
                            i9 = i13;
                            j8 = 0;
                            break;
                        }
                        i14 += 64;
                        j10 = j13;
                        j11 = j9;
                        j13 = 0;
                    }
                    if (arrayList != null) {
                        iArr = AbstractC1147p.m2331q1(arrayList);
                    }
                    return new C7358k(j13, j8, i9, iArr).m12710l(i8);
                }
            } else {
                long j14 = 1 << (i11 - 64);
                if ((j12 & j14) == 0) {
                    return new C7358k(j14 | j12, j10, i10, this.f30178p);
                }
            }
        } else {
            long j15 = 1 << i11;
            if ((j10 & j15) == 0) {
                return new C7358k(this.f30175m, j10 | j15, i10, this.f30178p);
            }
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = arrayList.get(i9);
            i8++;
            if (i8 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
