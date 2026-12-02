package p255d3;

import java.io.EOFException;
import p072I2.C1740l;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p199X1.C5642y;

/* renamed from: d3.f */
/* loaded from: classes3.dex */
public final class C6829f {

    /* renamed from: a */
    public int f27335a;

    /* renamed from: b */
    public long f27336b;

    /* renamed from: c */
    public int f27337c;

    /* renamed from: d */
    public int f27338d;

    /* renamed from: e */
    public int f27339e;

    /* renamed from: f */
    public final int[] f27340f = new int[255];

    /* renamed from: g */
    public final C5642y f27341g = new C5642y(255);

    /* renamed from: a */
    public final boolean m12150a(C1740l c1740l, boolean z8) {
        boolean z9;
        boolean z10;
        this.f27335a = 0;
        this.f27336b = 0L;
        this.f27337c = 0;
        this.f27338d = 0;
        this.f27339e = 0;
        C5642y c5642y = this.f27341g;
        c5642y.m9405K(27);
        try {
            z9 = c1740l.mo1735F(c5642y.f22535a, 0, 27, z8);
        } catch (EOFException e3) {
            if (!z8) {
                throw e3;
            }
            z9 = false;
        }
        if (z9 && c5642y.m9398D() == 1332176723) {
            if (c5642y.m9396B() == 0) {
                this.f27335a = c5642y.m9396B();
                this.f27336b = c5642y.m9423q();
                c5642y.m9425s();
                c5642y.m9425s();
                c5642y.m9425s();
                int m9396B = c5642y.m9396B();
                this.f27337c = m9396B;
                this.f27338d = m9396B + 27;
                c5642y.m9405K(m9396B);
                try {
                    z10 = c1740l.mo1735F(c5642y.f22535a, 0, this.f27337c, z8);
                } catch (EOFException e8) {
                    if (!z8) {
                        throw e8;
                    }
                    z10 = false;
                }
                if (z10) {
                    for (int i8 = 0; i8 < this.f27337c; i8++) {
                        int m9396B2 = c5642y.m9396B();
                        this.f27340f[i8] = m9396B2;
                        this.f27339e += m9396B2;
                    }
                    return true;
                }
            } else if (!z8) {
                throw C4670V.m7745c("unsupported bit stream revision");
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0047, code lost:
    
        if (r11 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r10.f6224p >= r11) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r10.m3823e(1) == (-1)) goto L33;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m12151b(C1740l c1740l, long j8) {
        boolean z8;
        AbstractC3489c.m6489z(c1740l.f6224p == c1740l.mo1737H());
        C5642y c5642y = this.f27341g;
        c5642y.m9405K(4);
        while (true) {
            if (j8 != -1 && c1740l.f6224p + 4 >= j8) {
                break;
            }
            try {
                z8 = c1740l.mo1735F(c5642y.f22535a, 0, 4, true);
            } catch (EOFException unused) {
                z8 = false;
            }
            if (!z8) {
                break;
            }
            c5642y.m9408N(0);
            if (c5642y.m9398D() == 1332176723) {
                c1740l.f6226r = 0;
                return true;
            }
            c1740l.m3824f(1, false);
        }
    }
}
