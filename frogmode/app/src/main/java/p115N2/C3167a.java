package p115N2;

import p072I2.C1734f;
import p072I2.C1735g;
import p072I2.C1737i;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.InterfaceC1736h;
import p072I2.InterfaceC1738j;
import p129P.AbstractC3489c;

/* renamed from: N2.a */
/* loaded from: classes3.dex */
public final class C3167a {

    /* renamed from: a */
    public final C1734f f11340a;

    /* renamed from: b */
    public final InterfaceC1738j f11341b;

    /* renamed from: c */
    public C1735g f11342c;

    /* renamed from: d */
    public final int f11343d;

    public C3167a(InterfaceC1736h interfaceC1736h, InterfaceC1738j interfaceC1738j, long j8, long j9, long j10, long j11, long j12, int i8) {
        this.f11341b = interfaceC1738j;
        this.f11343d = i8;
        this.f11340a = new C1734f(interfaceC1736h, j8, j9, j10, j11, j12);
    }

    /* renamed from: a */
    public static int m5543a(int i8, byte[] bArr) {
        return (bArr[i8 + 3] & 255) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8 + 2] & 255) << 8);
    }

    /* renamed from: c */
    public static int m5544c(C1740l c1740l, long j8, C1747s c1747s) {
        if (j8 == c1740l.f6224p) {
            return 0;
        }
        c1747s.f6238a = j8;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:
    
        return m5544c(r29, r8, r30);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m5545b(C1740l c1740l, C1747s c1747s) {
        while (true) {
            C1735g c1735g = this.f11342c;
            AbstractC3489c.m6427G(c1735g);
            long j8 = c1735g.f6208f;
            long j9 = c1735g.f6209g;
            long j10 = c1735g.f6210h;
            long j11 = j9 - j8;
            long j12 = this.f11343d;
            InterfaceC1738j interfaceC1738j = this.f11341b;
            if (j11 <= j12) {
                this.f11342c = null;
                interfaceC1738j.mo127y();
                return m5544c(c1740l, j8, c1747s);
            }
            long j13 = j10 - c1740l.f6224p;
            if (j13 < 0 || j13 > 262144) {
                break;
            }
            c1740l.m3824f((int) j13, false);
            c1740l.f6226r = 0;
            C1737i mo118p = interfaceC1738j.mo118p(c1740l, c1735g.f6204b);
            int i8 = mo118p.f6212a;
            if (i8 == -3) {
                this.f11342c = null;
                interfaceC1738j.mo127y();
                return m5544c(c1740l, j10, c1747s);
            }
            long j14 = mo118p.f6213b;
            long j15 = mo118p.f6214c;
            if (i8 == -2) {
                c1735g.f6206d = j14;
                c1735g.f6208f = j15;
                c1735g.f6210h = C1735g.m3818a(c1735g.f6204b, j14, c1735g.f6207e, j15, c1735g.f6209g, c1735g.f6205c);
            } else {
                if (i8 != -1) {
                    if (i8 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long j16 = j15 - c1740l.f6224p;
                    if (j16 >= 0 && j16 <= 262144) {
                        c1740l.m3824f((int) j16, false);
                    }
                    this.f11342c = null;
                    interfaceC1738j.mo127y();
                    return m5544c(c1740l, j15, c1747s);
                }
                c1735g.f6207e = j14;
                c1735g.f6209g = j15;
                c1735g.f6210h = C1735g.m3818a(c1735g.f6204b, c1735g.f6206d, j14, c1735g.f6208f, j15, c1735g.f6205c);
            }
        }
    }

    /* renamed from: d */
    public final void m5546d(long j8) {
        C1735g c1735g = this.f11342c;
        if (c1735g == null || c1735g.f6203a != j8) {
            C1734f c1734f = this.f11340a;
            this.f11342c = new C1735g(j8, c1734f.f6197a.mo257g(j8), c1734f.f6199c, c1734f.f6200d, c1734f.f6201e, c1734f.f6202f);
        }
    }
}
