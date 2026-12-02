package p317k2;

import android.support.v4.media.session.C6062z;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import p172U1.C4711s;
import p321k6.AbstractC9473a;

/* renamed from: k2.p */
/* loaded from: classes3.dex */
public final class C8987p extends AbstractC8985n {

    /* renamed from: j */
    public final C6062z f37627j;

    /* renamed from: k */
    public final C6062z f37628k;

    /* renamed from: l */
    public final long f37629l;

    public C8987p(C8981j c8981j, long j8, long j9, long j10, long j11, long j12, List list, long j13, C6062z c6062z, C6062z c6062z2, long j14, long j15) {
        super(c8981j, j8, j9, j10, j12, list, j13, j14, j15);
        this.f37627j = c6062z;
        this.f37628k = c6062z2;
        this.f37629l = j11;
    }

    @Override // p317k2.AbstractC8990s
    /* renamed from: a */
    public final C8981j mo15085a(AbstractC8984m abstractC8984m) {
        C6062z c6062z = this.f37627j;
        if (c6062z == null) {
            return this.f37634a;
        }
        C4711s c4711s = abstractC8984m.f37615m;
        return new C8981j(0L, -1L, c6062z.m10107v(c4711s.f18551a, 0L, c4711s.f18560j, 0L));
    }

    @Override // p317k2.AbstractC8985n
    /* renamed from: d */
    public final long mo15079d(long j8) {
        if (this.f37622f != null) {
            return r0.size();
        }
        long j9 = this.f37629l;
        if (j9 != -1) {
            return (j9 - this.f37620d) + 1;
        }
        if (j8 == -9223372036854775807L) {
            return -1L;
        }
        BigInteger multiply = BigInteger.valueOf(j8).multiply(BigInteger.valueOf(this.f37635b));
        BigInteger multiply2 = BigInteger.valueOf(this.f37621e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i8 = AbstractC9473a.f39998a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // p317k2.AbstractC8985n
    /* renamed from: h */
    public final C8981j mo15083h(C8982k c8982k, long j8) {
        long j9 = this.f37620d;
        List list = this.f37622f;
        long j10 = list != null ? ((C8988q) list.get((int) (j8 - j9))).f37630a : (j8 - j9) * this.f37621e;
        C4711s c4711s = c8982k.f37615m;
        return new C8981j(0L, -1L, this.f37628k.m10107v(c4711s.f18551a, j8, c4711s.f18560j, j10));
    }
}
