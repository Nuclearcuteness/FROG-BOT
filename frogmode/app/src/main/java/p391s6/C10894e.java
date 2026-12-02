package p391s6;

import java.util.Arrays;
import p112N.C3139m;
import p246c3.C6483m;

/* renamed from: s6.e */
/* loaded from: classes3.dex */
public final class C10894e {

    /* renamed from: a */
    public final C10897h f46308a;

    /* renamed from: b */
    public final C3139m f46309b;

    /* renamed from: c */
    public final C6483m f46310c;

    /* renamed from: d */
    public final C6483m f46311d;

    /* renamed from: e */
    public C10893d[] f46312e;

    /* renamed from: f */
    public int f46313f;

    /* renamed from: g */
    public boolean f46314g;

    /* renamed from: h */
    public int[] f46315h;

    /* renamed from: i */
    public int f46316i;

    /* renamed from: j */
    public C10894e f46317j;

    public C10894e(C10897h c10897h) {
        this.f46312e = new C10893d[10];
        C3139m c3139m = c10897h.f46328b;
        this.f46309b = c3139m;
        this.f46308a = c10897h;
        this.f46310c = new C6483m(c3139m.f11241b);
        this.f46311d = new C6483m(c3139m.f11241b);
        int i8 = c3139m.f11243d;
        this.f46315h = new int[i8 < 2 ? 2 : i8];
    }

    /* renamed from: a */
    public final C10893d m17568a(C6483m c6483m, int i8, int i9, int[] iArr, int i10, C10893d c10893d) {
        C10893d c10893d2;
        int[] iArr2;
        C10893d c10893d3;
        if (i8 != 0) {
            int[] iArr3 = (int[]) c6483m.f26162q;
            int i11 = iArr3[i8];
            int i12 = c6483m.f26159n;
            int[] iArr4 = (int[]) c6483m.f26161p;
            if (i11 >= i12 || iArr4[i11] != i8) {
                c6483m.f26159n = i12 + 1;
                iArr3[i8] = i12;
                C10893d[] c10893dArr = (C10893d[]) c6483m.f26160o;
                c10893dArr[i12] = null;
                iArr4[i12] = i8;
                C10892c c10892c = ((C10892c[]) this.f46309b.f11244e)[i8];
                switch (c10892c.f46302a) {
                    case 1:
                    case 2:
                        return m17568a(c6483m, c10892c.f46304c, i9, iArr, i10, m17568a(c6483m, c10892c.f46303b, i9, iArr, i10, c10893d));
                    case 3:
                        int i13 = c10892c.f46304c;
                        if (i13 >= this.f46316i) {
                            return m17568a(c6483m, c10892c.f46303b, i9, iArr, i10, c10893d);
                        }
                        int i14 = iArr[i13];
                        iArr[i13] = i9;
                        m17568a(c6483m, c10892c.f46303b, i9, iArr, i10, null);
                        iArr[c10892c.f46304c] = i14;
                        return c10893d;
                    case 4:
                        return (c10892c.f46304c & (~i10)) == 0 ? m17568a(c6483m, c10892c.f46303b, i9, iArr, i10, c10893d) : c10893d;
                    case 5:
                        break;
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        if (c10893d == null) {
                            int i15 = this.f46313f;
                            if (i15 > 0) {
                                int i16 = i15 - 1;
                                this.f46313f = i16;
                                c10893d3 = this.f46312e[i16];
                            } else {
                                int length = this.f46315h.length;
                                c10893d3 = new C10893d();
                                c10893d3.f46306a = new int[length];
                            }
                            c10893d2 = c10893d3;
                            c10893d2.f46307b = c10892c;
                        } else {
                            c10893d.f46307b = c10892c;
                            c10893d2 = c10893d;
                        }
                        int i17 = this.f46316i;
                        if (i17 > 0 && (iArr2 = c10893d2.f46306a) != iArr) {
                            System.arraycopy(iArr, 0, iArr2, 0, i17);
                        }
                        c10893dArr[i12] = c10893d2;
                        return null;
                    case 7:
                        return m17568a(c6483m, c10892c.f46303b, i9, iArr, i10, c10893d);
                    default:
                        throw new IllegalStateException("unhandled");
                }
            }
        }
        return c10893d;
    }

    /* renamed from: b */
    public final void m17569b(int i8, C6483m c6483m) {
        int i9 = this.f46313f + (c6483m.f26159n - i8);
        C10893d[] c10893dArr = this.f46312e;
        if (c10893dArr.length < i9) {
            this.f46312e = (C10893d[]) Arrays.copyOf(c10893dArr, Math.max(c10893dArr.length * 2, i9));
        }
        while (i8 < c6483m.f26159n) {
            C10893d c10893d = ((C10893d[]) c6483m.f26160o)[i8];
            if (c10893d != null) {
                C10893d[] c10893dArr2 = this.f46312e;
                int i10 = this.f46313f;
                c10893dArr2[i10] = c10893d;
                this.f46313f = i10 + 1;
            }
            i8++;
        }
        c6483m.f26159n = 0;
    }

    /* renamed from: c */
    public final void m17570c(C10893d c10893d) {
        C10893d[] c10893dArr = this.f46312e;
        if (c10893dArr.length <= this.f46313f) {
            this.f46312e = (C10893d[]) Arrays.copyOf(c10893dArr, c10893dArr.length * 2);
        }
        C10893d[] c10893dArr2 = this.f46312e;
        int i8 = this.f46313f;
        c10893dArr2[i8] = c10893d;
        this.f46313f = i8 + 1;
    }

    public C10894e(C10894e c10894e) {
        this.f46312e = new C10893d[10];
        this.f46308a = c10894e.f46308a;
        this.f46309b = c10894e.f46309b;
        this.f46310c = c10894e.f46310c;
        this.f46311d = c10894e.f46311d;
        this.f46312e = c10894e.f46312e;
        this.f46313f = c10894e.f46313f;
        this.f46314g = c10894e.f46314g;
        this.f46315h = c10894e.f46315h;
        this.f46316i = c10894e.f46316i;
    }
}
