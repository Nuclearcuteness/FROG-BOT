package p072I2;

import java.util.Arrays;
import p199X1.AbstractC5617G;

/* renamed from: I2.k */
/* loaded from: classes3.dex */
public final class C1739k implements InterfaceC1718C {

    /* renamed from: a */
    public final int f6215a;

    /* renamed from: b */
    public final int[] f6216b;

    /* renamed from: c */
    public final long[] f6217c;

    /* renamed from: d */
    public final long[] f6218d;

    /* renamed from: e */
    public final long[] f6219e;

    /* renamed from: f */
    public final long f6220f;

    public C1739k(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f6216b = iArr;
        this.f6217c = jArr;
        this.f6218d = jArr2;
        this.f6219e = jArr3;
        int length = iArr.length;
        this.f6215a = length;
        if (length > 0) {
            this.f6220f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f6220f = 0L;
        }
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return true;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        long[] jArr = this.f6219e;
        int m9290e = AbstractC5617G.m9290e(jArr, j8, true);
        long j9 = jArr[m9290e];
        long[] jArr2 = this.f6217c;
        C1719D c1719d = new C1719D(j9, jArr2[m9290e]);
        if (j9 >= j8 || m9290e == this.f6215a - 1) {
            return new C1717B(c1719d, c1719d);
        }
        int i8 = m9290e + 1;
        return new C1717B(c1719d, new C1719D(jArr[i8], jArr2[i8]));
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return this.f6220f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f6215a + ", sizes=" + Arrays.toString(this.f6216b) + ", offsets=" + Arrays.toString(this.f6217c) + ", timeUs=" + Arrays.toString(this.f6219e) + ", durationsUs=" + Arrays.toString(this.f6218d) + ")";
    }
}
