package p072I2;

import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.C5642y;

/* renamed from: I2.K */
/* loaded from: classes3.dex */
public final class C1726K {

    /* renamed from: a */
    public final /* synthetic */ int f6135a;

    /* renamed from: b */
    public byte[] f6136b;

    /* renamed from: c */
    public int f6137c;

    /* renamed from: d */
    public int f6138d;

    /* renamed from: e */
    public int f6139e;

    public C1726K() {
        this.f6135a = 1;
        this.f6136b = AbstractC5617G.f22446b;
    }

    /* renamed from: a */
    public void m3768a() {
        int i8;
        int i9;
        switch (this.f6135a) {
            case 1:
                int i10 = this.f6137c;
                AbstractC3489c.m6426F(i10 >= 0 && (i10 < (i8 = this.f6139e) || (i10 == i8 && this.f6138d == 0)));
                break;
            default:
                int i11 = this.f6138d;
                AbstractC3489c.m6426F(i11 >= 0 && (i11 < (i9 = this.f6137c) || (i11 == i9 && this.f6139e == 0)));
                break;
        }
    }

    /* renamed from: b */
    public int m3769b() {
        return ((this.f6139e - this.f6137c) * 8) - this.f6138d;
    }

    /* renamed from: c */
    public void m3770c() {
        if (this.f6138d == 0) {
            return;
        }
        this.f6138d = 0;
        this.f6137c++;
        m3768a();
    }

    /* renamed from: d */
    public boolean m3771d(int i8) {
        int i9 = this.f6138d;
        int i10 = i8 / 8;
        int i11 = i9 + i10;
        int i12 = (this.f6139e + i8) - (i10 * 8);
        if (i12 > 7) {
            i11++;
            i12 -= 8;
        }
        while (true) {
            i9++;
            if (i9 > i11 || i11 >= this.f6137c) {
                break;
            }
            if (m3785r(i9)) {
                i11++;
                i9 += 2;
            }
        }
        int i13 = this.f6137c;
        if (i11 >= i13) {
            return i11 == i13 && i12 == 0;
        }
        return true;
    }

    /* renamed from: e */
    public boolean m3772e() {
        int i8 = this.f6138d;
        int i9 = this.f6139e;
        int i10 = 0;
        while (this.f6138d < this.f6137c && !m3775h()) {
            i10++;
        }
        boolean z8 = this.f6138d == this.f6137c;
        this.f6138d = i8;
        this.f6139e = i9;
        return !z8 && m3771d((i10 * 2) + 1);
    }

    /* renamed from: f */
    public int m3773f() {
        AbstractC3489c.m6426F(this.f6138d == 0);
        return this.f6137c;
    }

    /* renamed from: g */
    public int m3774g() {
        return (this.f6137c * 8) + this.f6138d;
    }

    /* renamed from: h */
    public boolean m3775h() {
        switch (this.f6135a) {
            case 0:
                boolean z8 = (((this.f6136b[this.f6138d] & 255) >> this.f6139e) & 1) == 1;
                m3787t(1);
                return z8;
            case 1:
                boolean z9 = (this.f6136b[this.f6137c] & (128 >> this.f6138d)) != 0;
                m3786s();
                return z9;
            default:
                boolean z10 = (this.f6136b[this.f6138d] & (128 >> this.f6139e)) != 0;
                m3786s();
                return z10;
        }
    }

    /* renamed from: i */
    public int m3776i(int i8) {
        switch (this.f6135a) {
            case 0:
                int i9 = this.f6138d;
                int min = Math.min(i8, 8 - this.f6139e);
                int i10 = i9 + 1;
                byte[] bArr = this.f6136b;
                int i11 = ((bArr[i9] & 255) >> this.f6139e) & (255 >> (8 - min));
                while (min < i8) {
                    i11 |= (bArr[i10] & 255) << min;
                    min += 8;
                    i10++;
                }
                int i12 = i11 & ((-1) >>> (32 - i8));
                m3787t(i8);
                return i12;
            case 1:
                if (i8 == 0) {
                    return 0;
                }
                this.f6138d += i8;
                int i13 = 0;
                while (true) {
                    int i14 = this.f6138d;
                    if (i14 <= 8) {
                        byte[] bArr2 = this.f6136b;
                        int i15 = this.f6137c;
                        int i16 = ((-1) >>> (32 - i8)) & (i13 | ((bArr2[i15] & 255) >> (8 - i14)));
                        if (i14 == 8) {
                            this.f6138d = 0;
                            this.f6137c = i15 + 1;
                        }
                        m3768a();
                        return i16;
                    }
                    int i17 = i14 - 8;
                    this.f6138d = i17;
                    byte[] bArr3 = this.f6136b;
                    int i18 = this.f6137c;
                    this.f6137c = i18 + 1;
                    i13 |= (bArr3[i18] & 255) << i17;
                }
            default:
                this.f6139e += i8;
                int i19 = 0;
                while (true) {
                    int i20 = this.f6139e;
                    if (i20 <= 8) {
                        byte[] bArr4 = this.f6136b;
                        int i21 = this.f6138d;
                        int i22 = ((-1) >>> (32 - i8)) & (i19 | ((bArr4[i21] & 255) >> (8 - i20)));
                        if (i20 == 8) {
                            this.f6139e = 0;
                            this.f6138d = i21 + (m3785r(i21 + 1) ? 2 : 1);
                        }
                        m3768a();
                        return i22;
                    }
                    int i23 = i20 - 8;
                    this.f6139e = i23;
                    byte[] bArr5 = this.f6136b;
                    int i24 = this.f6138d;
                    i19 |= (bArr5[i24] & 255) << i23;
                    if (!m3785r(i24 + 1)) {
                        r3 = 1;
                    }
                    this.f6138d = i24 + r3;
                }
        }
    }

    /* renamed from: j */
    public void m3777j(int i8, byte[] bArr) {
        int i9 = i8 >> 3;
        for (int i10 = 0; i10 < i9; i10++) {
            byte[] bArr2 = this.f6136b;
            int i11 = this.f6137c;
            int i12 = i11 + 1;
            this.f6137c = i12;
            byte b8 = bArr2[i11];
            int i13 = this.f6138d;
            byte b9 = (byte) (b8 << i13);
            bArr[i10] = b9;
            bArr[i10] = (byte) (((255 & bArr2[i12]) >> (8 - i13)) | b9);
        }
        int i14 = i8 & 7;
        if (i14 == 0) {
            return;
        }
        byte b10 = (byte) (bArr[i9] & (255 >> i14));
        bArr[i9] = b10;
        int i15 = this.f6138d;
        if (i15 + i14 > 8) {
            byte[] bArr3 = this.f6136b;
            int i16 = this.f6137c;
            this.f6137c = i16 + 1;
            bArr[i9] = (byte) (b10 | ((bArr3[i16] & 255) << i15));
            this.f6138d = i15 - 8;
        }
        int i17 = this.f6138d + i14;
        this.f6138d = i17;
        byte[] bArr4 = this.f6136b;
        int i18 = this.f6137c;
        bArr[i9] = (byte) (((byte) (((255 & bArr4[i18]) >> (8 - i17)) << (8 - i14))) | bArr[i9]);
        if (i17 == 8) {
            this.f6138d = 0;
            this.f6137c = i18 + 1;
        }
        m3768a();
    }

    /* renamed from: k */
    public long m3778k(int i8) {
        if (i8 <= 32) {
            int m3776i = m3776i(i8);
            String str = AbstractC5617G.f22445a;
            return 4294967295L & m3776i;
        }
        int m3776i2 = m3776i(i8 - 32);
        int m3776i3 = m3776i(32);
        String str2 = AbstractC5617G.f22445a;
        return (4294967295L & m3776i3) | ((m3776i2 & 4294967295L) << 32);
    }

    /* renamed from: l */
    public void m3779l(int i8, byte[] bArr) {
        AbstractC3489c.m6426F(this.f6138d == 0);
        System.arraycopy(this.f6136b, this.f6137c, bArr, 0, i8);
        this.f6137c += i8;
        m3768a();
    }

    /* renamed from: m */
    public int m3780m() {
        int i8 = 0;
        while (!m3775h()) {
            i8++;
        }
        return ((1 << i8) - 1) + (i8 > 0 ? m3776i(i8) : 0);
    }

    /* renamed from: n */
    public int m3781n() {
        int m3780m = m3780m();
        return ((m3780m + 1) / 2) * (m3780m % 2 == 0 ? -1 : 1);
    }

    /* renamed from: o */
    public void m3782o(int i8, byte[] bArr) {
        this.f6136b = bArr;
        this.f6137c = 0;
        this.f6138d = 0;
        this.f6139e = i8;
    }

    /* renamed from: p */
    public void m3783p(C5642y c5642y) {
        m3782o(c5642y.f22537c, c5642y.f22535a);
        m3784q(c5642y.f22536b * 8);
    }

    /* renamed from: q */
    public void m3784q(int i8) {
        int i9 = i8 / 8;
        this.f6137c = i9;
        this.f6138d = i8 - (i9 * 8);
        m3768a();
    }

    /* renamed from: r */
    public boolean m3785r(int i8) {
        if (2 > i8 || i8 >= this.f6137c) {
            return false;
        }
        byte[] bArr = this.f6136b;
        return bArr[i8] == 3 && bArr[i8 + (-2)] == 0 && bArr[i8 - 1] == 0;
    }

    /* renamed from: s */
    public void m3786s() {
        switch (this.f6135a) {
            case 1:
                int i8 = this.f6138d + 1;
                this.f6138d = i8;
                if (i8 == 8) {
                    this.f6138d = 0;
                    this.f6137c++;
                }
                m3768a();
                break;
            default:
                int i9 = this.f6139e + 1;
                this.f6139e = i9;
                if (i9 == 8) {
                    this.f6139e = 0;
                    int i10 = this.f6138d;
                    this.f6138d = i10 + (m3785r(i10 + 1) ? 2 : 1);
                }
                m3768a();
                break;
        }
    }

    /* renamed from: t */
    public void m3787t(int i8) {
        int i9;
        switch (this.f6135a) {
            case 0:
                int i10 = i8 / 8;
                int i11 = this.f6138d + i10;
                this.f6138d = i11;
                int i12 = (i8 - (i10 * 8)) + this.f6139e;
                this.f6139e = i12;
                boolean z8 = true;
                if (i12 > 7) {
                    this.f6138d = i11 + 1;
                    this.f6139e = i12 - 8;
                }
                int i13 = this.f6138d;
                if (i13 < 0 || (i13 >= (i9 = this.f6137c) && (i13 != i9 || this.f6139e != 0))) {
                    z8 = false;
                }
                AbstractC3489c.m6426F(z8);
                break;
            case 1:
                int i14 = i8 / 8;
                int i15 = this.f6137c + i14;
                this.f6137c = i15;
                int i16 = (i8 - (i14 * 8)) + this.f6138d;
                this.f6138d = i16;
                if (i16 > 7) {
                    this.f6137c = i15 + 1;
                    this.f6138d = i16 - 8;
                }
                m3768a();
                break;
            default:
                int i17 = this.f6138d;
                int i18 = i8 / 8;
                int i19 = i17 + i18;
                this.f6138d = i19;
                int i20 = (i8 - (i18 * 8)) + this.f6139e;
                this.f6139e = i20;
                if (i20 > 7) {
                    this.f6138d = i19 + 1;
                    this.f6139e = i20 - 8;
                }
                while (true) {
                    i17++;
                    if (i17 > this.f6138d) {
                        m3768a();
                        break;
                    } else if (m3785r(i17)) {
                        this.f6138d++;
                        i17 += 2;
                    }
                }
        }
    }

    /* renamed from: u */
    public void m3788u(int i8) {
        AbstractC3489c.m6426F(this.f6138d == 0);
        this.f6137c += i8;
        m3768a();
    }

    public C1726K(byte[] bArr) {
        this.f6135a = 0;
        this.f6136b = bArr;
        this.f6137c = bArr.length;
    }

    public C1726K(byte[] bArr, int i8, int i9) {
        this.f6135a = 2;
        this.f6136b = bArr;
        this.f6138d = i8;
        this.f6137c = i9;
        this.f6139e = 0;
        m3768a();
    }

    public C1726K(int i8, byte[] bArr) {
        this.f6135a = 1;
        this.f6136b = bArr;
        this.f6139e = i8;
    }

    public C1726K(int i8, int i9) {
        this.f6135a = 3;
        this.f6137c = i8;
        this.f6138d = i9;
        this.f6136b = new byte[(i9 * 2) - 1];
        this.f6139e = 0;
    }
}
