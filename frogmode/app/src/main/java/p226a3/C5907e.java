package p226a3;

import p072I2.C1740l;

/* renamed from: a3.e */
/* loaded from: classes3.dex */
public final class C5907e {

    /* renamed from: d */
    public static final long[] f23351d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a */
    public final byte[] f23352a = new byte[8];

    /* renamed from: b */
    public int f23353b;

    /* renamed from: c */
    public int f23354c;

    /* renamed from: a */
    public static long m9780a(int i8, boolean z8, byte[] bArr) {
        long j8 = bArr[0] & 255;
        if (z8) {
            j8 &= ~f23351d[i8 - 1];
        }
        for (int i9 = 1; i9 < i8; i9++) {
            j8 = (j8 << 8) | (bArr[i9] & 255);
        }
        return j8;
    }

    /* renamed from: b */
    public static int m9781b(int i8) {
        for (int i9 = 0; i9 < 8; i9++) {
            if ((f23351d[i9] & i8) != 0) {
                return i9 + 1;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public final long m9782c(C1740l c1740l, boolean z8, boolean z9, int i8) {
        int i9 = this.f23353b;
        byte[] bArr = this.f23352a;
        if (i9 == 0) {
            if (!c1740l.mo1759m(bArr, 0, 1, z8)) {
                return -1L;
            }
            int m9781b = m9781b(bArr[0] & 255);
            this.f23354c = m9781b;
            if (m9781b == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f23353b = 1;
        }
        int i10 = this.f23354c;
        if (i10 > i8) {
            this.f23353b = 0;
            return -2L;
        }
        if (i10 != 1) {
            c1740l.mo1759m(bArr, 1, i10 - 1, false);
        }
        this.f23353b = 0;
        return m9780a(this.f23354c, z9, bArr);
    }
}
