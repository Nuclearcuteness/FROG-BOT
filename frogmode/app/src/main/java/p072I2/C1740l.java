package p072I2;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p172U1.AbstractC4663N;
import p172U1.InterfaceC4691i;
import p199X1.AbstractC5617G;

/* renamed from: I2.l */
/* loaded from: classes3.dex */
public final class C1740l implements InterfaceC1744p {

    /* renamed from: n */
    public final InterfaceC4691i f6222n;

    /* renamed from: o */
    public final long f6223o;

    /* renamed from: p */
    public long f6224p;

    /* renamed from: r */
    public int f6226r;

    /* renamed from: s */
    public int f6227s;

    /* renamed from: q */
    public byte[] f6225q = new byte[65536];

    /* renamed from: m */
    public final byte[] f6221m = new byte[4096];

    static {
        AbstractC4663N.m7716a("media3.extractor");
    }

    public C1740l(InterfaceC4691i interfaceC4691i, long j8, long j9) {
        this.f6222n = interfaceC4691i;
        this.f6224p = j8;
        this.f6223o = j9;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: F */
    public final boolean mo1735F(byte[] bArr, int i8, int i9, boolean z8) {
        if (!m3819a(i9, z8)) {
            return false;
        }
        System.arraycopy(this.f6225q, this.f6226r - i9, bArr, i8, i9);
        return true;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: H */
    public final long mo1737H() {
        return this.f6224p + this.f6226r;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: L */
    public final void mo1739L(byte[] bArr, int i8, int i9) {
        mo1735F(bArr, i8, i9, false);
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: M */
    public final void mo1740M(int i8) {
        m3819a(i8, false);
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        C1740l c1740l;
        int i10 = this.f6227s;
        int i11 = 0;
        if (i10 != 0) {
            int min = Math.min(i10, i9);
            System.arraycopy(this.f6225q, 0, bArr, i8, min);
            m3825g(min);
            i11 = min;
        }
        if (i11 == 0) {
            c1740l = this;
            i11 = c1740l.m3822d(bArr, i8, i9, 0, true);
        } else {
            c1740l = this;
        }
        if (i11 != -1) {
            c1740l.f6224p += i11;
        }
        return i11;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: O */
    public final long mo1741O() {
        return this.f6224p;
    }

    /* renamed from: a */
    public final boolean m3819a(int i8, boolean z8) {
        m3820b(i8);
        int i9 = this.f6227s - this.f6226r;
        while (i9 < i8) {
            int i10 = i8;
            boolean z9 = z8;
            i9 = m3822d(this.f6225q, this.f6226r, i10, i9, z9);
            if (i9 == -1) {
                return false;
            }
            this.f6227s = this.f6226r + i9;
            i8 = i10;
            z8 = z9;
        }
        this.f6226r += i8;
        return true;
    }

    /* renamed from: b */
    public final void m3820b(int i8) {
        int i9 = this.f6226r + i8;
        byte[] bArr = this.f6225q;
        if (i9 > bArr.length) {
            this.f6225q = Arrays.copyOf(this.f6225q, AbstractC5617G.m9298i(bArr.length * 2, 65536 + i9, i9 + 524288));
        }
    }

    /* renamed from: c */
    public final int m3821c(byte[] bArr, int i8, int i9) {
        C1740l c1740l;
        int min;
        m3820b(i9);
        int i10 = this.f6227s;
        int i11 = this.f6226r;
        int i12 = i10 - i11;
        if (i12 == 0) {
            c1740l = this;
            min = c1740l.m3822d(this.f6225q, i11, i9, 0, true);
            if (min == -1) {
                return -1;
            }
            c1740l.f6227s += min;
        } else {
            c1740l = this;
            min = Math.min(i9, i12);
        }
        System.arraycopy(c1740l.f6225q, c1740l.f6226r, bArr, i8, min);
        c1740l.f6226r += min;
        return min;
    }

    /* renamed from: d */
    public final int m3822d(byte[] bArr, int i8, int i9, int i10, boolean z8) {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int mo343N = this.f6222n.mo343N(bArr, i8 + i10, i9 - i10);
        if (mo343N != -1) {
            return i10 + mo343N;
        }
        if (i10 == 0 && z8) {
            return -1;
        }
        throw new EOFException();
    }

    /* renamed from: e */
    public final int m3823e(int i8) {
        C1740l c1740l;
        int min = Math.min(this.f6227s, i8);
        m3825g(min);
        if (min == 0) {
            byte[] bArr = this.f6221m;
            c1740l = this;
            min = c1740l.m3822d(bArr, 0, Math.min(i8, bArr.length), 0, true);
        } else {
            c1740l = this;
        }
        if (min != -1) {
            c1740l.f6224p += min;
        }
        return min;
    }

    /* renamed from: f */
    public final boolean m3824f(int i8, boolean z8) {
        int min = Math.min(this.f6227s, i8);
        m3825g(min);
        int i9 = min;
        while (i9 < i8 && i9 != -1) {
            byte[] bArr = this.f6221m;
            i9 = m3822d(bArr, -i9, Math.min(i8, bArr.length + i9), i9, z8);
        }
        if (i9 != -1) {
            this.f6224p += i9;
        }
        return i9 != -1;
    }

    /* renamed from: g */
    public final void m3825g(int i8) {
        int i9 = this.f6227s - i8;
        this.f6227s = i9;
        this.f6226r = 0;
        byte[] bArr = this.f6225q;
        byte[] bArr2 = i9 < bArr.length - 524288 ? new byte[65536 + i9] : bArr;
        System.arraycopy(bArr, i8, bArr2, 0, i9);
        this.f6225q = bArr2;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: m */
    public final boolean mo1759m(byte[] bArr, int i8, int i9, boolean z8) {
        int min;
        int i10 = this.f6227s;
        if (i10 == 0) {
            min = 0;
        } else {
            min = Math.min(i10, i9);
            System.arraycopy(this.f6225q, 0, bArr, i8, min);
            m3825g(min);
        }
        int i11 = min;
        while (i11 < i9 && i11 != -1) {
            i11 = m3822d(bArr, i8, i9, i11, z8);
        }
        if (i11 != -1) {
            this.f6224p += i11;
        }
        return i11 != -1;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: o */
    public final long mo1760o() {
        return this.f6223o;
    }

    @Override // p072I2.InterfaceC1744p
    public final void readFully(byte[] bArr, int i8, int i9) {
        mo1759m(bArr, i8, i9, false);
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: x */
    public final void mo1765x() {
        this.f6226r = 0;
    }

    @Override // p072I2.InterfaceC1744p
    /* renamed from: y */
    public final void mo1766y(int i8) {
        m3824f(i8, false);
    }
}
