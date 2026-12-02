package p237b3;

import p072I2.C1717B;
import p072I2.C1719D;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: b3.h */
/* loaded from: classes3.dex */
public final class C6345h implements InterfaceC6343f {

    /* renamed from: a */
    public final long f25634a;

    /* renamed from: b */
    public final int f25635b;

    /* renamed from: c */
    public final long f25636c;

    /* renamed from: d */
    public final int f25637d;

    /* renamed from: e */
    public final long f25638e;

    /* renamed from: f */
    public final long f25639f;

    /* renamed from: g */
    public final long[] f25640g;

    public C6345h(long j8, int i8, long j9, int i9, long j10, long[] jArr) {
        this.f25634a = j8;
        this.f25635b = i8;
        this.f25636c = j9;
        this.f25637d = i9;
        this.f25638e = j10;
        this.f25640g = jArr;
        this.f25639f = j10 != -1 ? j8 + j10 : -1L;
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: c */
    public final long mo10937c(long j8) {
        long j9 = j8 - this.f25634a;
        if (!mo3763g() || j9 <= this.f25635b) {
            return 0L;
        }
        long[] jArr = this.f25640g;
        AbstractC3489c.m6427G(jArr);
        double d8 = (j9 * 256.0d) / this.f25638e;
        int m9290e = AbstractC5617G.m9290e(jArr, (long) d8, true);
        long j10 = this.f25636c;
        long j11 = (m9290e * j10) / 100;
        long j12 = jArr[m9290e];
        int i8 = m9290e + 1;
        long j13 = (j10 * i8) / 100;
        return Math.round((j12 == (m9290e == 99 ? 256L : jArr[i8]) ? 0.0d : (d8 - j12) / (r0 - j12)) * (j13 - j11)) + j11;
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: e */
    public final long mo10938e() {
        return this.f25639f;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return this.f25640g != null;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        double d8;
        double d9;
        boolean mo3763g = mo3763g();
        int i8 = this.f25635b;
        long j9 = this.f25634a;
        if (!mo3763g) {
            C1719D c1719d = new C1719D(0L, j9 + i8);
            return new C1717B(c1719d, c1719d);
        }
        long m9300j = AbstractC5617G.m9300j(j8, 0L, this.f25636c);
        double d10 = (m9300j * 100.0d) / this.f25636c;
        double d11 = 0.0d;
        if (d10 <= 0.0d) {
            d8 = 256.0d;
        } else if (d10 >= 100.0d) {
            d8 = 256.0d;
            d11 = 256.0d;
        } else {
            int i9 = (int) d10;
            long[] jArr = this.f25640g;
            AbstractC3489c.m6427G(jArr);
            double d12 = jArr[i9];
            if (i9 == 99) {
                d8 = 256.0d;
                d9 = 256.0d;
            } else {
                d8 = 256.0d;
                d9 = jArr[i9 + 1];
            }
            d11 = ((d9 - d12) * (d10 - i9)) + d12;
        }
        long j10 = this.f25638e;
        C1719D c1719d2 = new C1719D(m9300j, j9 + AbstractC5617G.m9300j(Math.round((d11 / d8) * j10), i8, j10 - 1));
        return new C1717B(c1719d2, c1719d2);
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: k */
    public final int mo10939k() {
        return this.f25637d;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return this.f25636c;
    }
}
