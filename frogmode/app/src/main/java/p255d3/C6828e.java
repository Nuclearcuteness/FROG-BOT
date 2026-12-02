package p255d3;

import java.io.EOFException;
import p072I2.C1740l;
import p129P.AbstractC3489c;
import p199X1.C5642y;

/* renamed from: d3.e */
/* loaded from: classes3.dex */
public final class C6828e {

    /* renamed from: a */
    public final C6829f f27330a = new C6829f();

    /* renamed from: b */
    public final C5642y f27331b = new C5642y(0, new byte[65025]);

    /* renamed from: c */
    public int f27332c = -1;

    /* renamed from: d */
    public int f27333d;

    /* renamed from: e */
    public boolean f27334e;

    /* renamed from: a */
    public final int m12148a(int i8) {
        int i9;
        int i10 = 0;
        this.f27333d = 0;
        do {
            int i11 = this.f27333d;
            int i12 = i8 + i11;
            C6829f c6829f = this.f27330a;
            if (i12 >= c6829f.f27337c) {
                break;
            }
            int[] iArr = c6829f.f27340f;
            this.f27333d = i11 + 1;
            i9 = iArr[i11 + i8];
            i10 += i9;
        } while (i9 == 255);
        return i10;
    }

    /* renamed from: b */
    public final boolean m12149b(C1740l c1740l) {
        int i8;
        AbstractC3489c.m6426F(c1740l != null);
        boolean z8 = this.f27334e;
        C5642y c5642y = this.f27331b;
        if (z8) {
            this.f27334e = false;
            c5642y.m9405K(0);
        }
        while (!this.f27334e) {
            int i9 = this.f27332c;
            C6829f c6829f = this.f27330a;
            if (i9 < 0) {
                if (c6829f.m12151b(c1740l, -1L) && c6829f.m12150a(c1740l, true)) {
                    int i10 = c6829f.f27338d;
                    if ((c6829f.f27335a & 1) == 1 && c5642y.f22537c == 0) {
                        i10 += m12148a(0);
                        i8 = this.f27333d;
                    } else {
                        i8 = 0;
                    }
                    try {
                        c1740l.m3824f(i10, false);
                        this.f27332c = i8;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int m12148a = m12148a(this.f27332c);
            int i11 = this.f27332c + this.f27333d;
            if (m12148a > 0) {
                c5642y.m9412d(c5642y.f22537c + m12148a);
                c1740l.mo1759m(c5642y.f22535a, c5642y.f22537c, m12148a, false);
                c5642y.m9407M(c5642y.f22537c + m12148a);
                this.f27334e = c6829f.f27340f[i11 + (-1)] != 255;
            }
            if (i11 == c6829f.f27337c) {
                i11 = -1;
            }
            this.f27332c = i11;
        }
        return true;
    }
}
