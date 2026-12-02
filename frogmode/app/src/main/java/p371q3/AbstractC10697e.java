package p371q3;

import p037E2.C0727i;
import p072I2.C1740l;
import p159S4.AbstractC4069E1;
import p172U1.C4670V;
import p199X1.AbstractC5622e;
import p199X1.C5642y;

/* renamed from: q3.e */
/* loaded from: classes3.dex */
public abstract class AbstractC10697e {

    /* renamed from: a */
    public static final byte[] f45573a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};

    /* renamed from: b */
    public static final byte[] f45574b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    /* renamed from: a */
    public static boolean m17184a(C1740l c1740l) {
        C5642y c5642y = new C5642y(8);
        int i8 = C0727i.m1590b(c1740l, c5642y).f2552a;
        if (i8 != 1380533830 && i8 != 1380333108) {
            return false;
        }
        c1740l.mo1735F(c5642y.f22535a, 0, 4, false);
        c5642y.m9408N(0);
        int m9420n = c5642y.m9420n();
        if (m9420n == 1463899717) {
            return true;
        }
        AbstractC5622e.m9357d("WavHeaderReader", "Unsupported form type: " + m9420n);
        return false;
    }

    /* renamed from: b */
    public static C0727i m17185b(int i8, C1740l c1740l, C5642y c5642y) {
        C0727i m1590b = C0727i.m1590b(c1740l, c5642y);
        while (true) {
            int i9 = m1590b.f2552a;
            if (i9 == i8) {
                return m1590b;
            }
            AbstractC4069E1.m7235u("Ignoring unknown WAV chunk: ", i9, "WavHeaderReader");
            long j8 = m1590b.f2553b;
            long j9 = 8 + j8;
            if (j8 % 2 != 0) {
                j9 = 9 + j8;
            }
            if (j9 > 2147483647L) {
                throw C4670V.m7745c("Chunk is too large (~2GB+) to skip; id: " + i9);
            }
            c1740l.m3824f((int) j9, false);
            m1590b = C0727i.m1590b(c1740l, c5642y);
        }
    }
}
