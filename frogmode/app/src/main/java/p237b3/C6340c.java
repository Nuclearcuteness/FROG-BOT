package p237b3;

import android.util.Pair;
import p072I2.C1717B;
import p072I2.C1719D;
import p199X1.AbstractC5617G;

/* renamed from: b3.c */
/* loaded from: classes3.dex */
public final class C6340c implements InterfaceC6343f {

    /* renamed from: a */
    public final long[] f25606a;

    /* renamed from: b */
    public final long[] f25607b;

    /* renamed from: c */
    public final long f25608c;

    public C6340c(long j8, long[] jArr, long[] jArr2) {
        this.f25606a = jArr;
        this.f25607b = jArr2;
        this.f25608c = j8 == -9223372036854775807L ? AbstractC5617G.m9277V(jArr2[jArr2.length - 1]) : j8;
    }

    /* renamed from: a */
    public static Pair m10940a(long j8, long[] jArr, long[] jArr2) {
        int m9290e = AbstractC5617G.m9290e(jArr, j8, true);
        long j9 = jArr[m9290e];
        long j10 = jArr2[m9290e];
        int i8 = m9290e + 1;
        if (i8 == jArr.length) {
            return Pair.create(Long.valueOf(j9), Long.valueOf(j10));
        }
        return Pair.create(Long.valueOf(j8), Long.valueOf(((long) ((jArr[i8] == j9 ? 0.0d : (j8 - j9) / (r6 - j9)) * (jArr2[i8] - j10))) + j10));
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: c */
    public final long mo10937c(long j8) {
        return AbstractC5617G.m9277V(((Long) m10940a(j8, this.f25606a, this.f25607b).second).longValue());
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: e */
    public final long mo10938e() {
        return -1L;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return true;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        Pair m10940a = m10940a(AbstractC5617G.m9307m0(AbstractC5617G.m9300j(j8, 0L, this.f25608c)), this.f25607b, this.f25606a);
        C1719D c1719d = new C1719D(AbstractC5617G.m9277V(((Long) m10940a.first).longValue()), ((Long) m10940a.second).longValue());
        return new C1717B(c1719d, c1719d);
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: k */
    public final int mo10939k() {
        return -2147483647;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return this.f25608c;
    }
}
