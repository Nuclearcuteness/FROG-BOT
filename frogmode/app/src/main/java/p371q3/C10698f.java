package p371q3;

import java.math.RoundingMode;
import p072I2.C1717B;
import p072I2.C1719D;
import p072I2.InterfaceC1718C;
import p189W0.C5197k;
import p199X1.AbstractC5617G;

/* renamed from: q3.f */
/* loaded from: classes3.dex */
public final class C10698f implements InterfaceC1718C {

    /* renamed from: a */
    public final C5197k f45575a;

    /* renamed from: b */
    public final int f45576b;

    /* renamed from: c */
    public final long f45577c;

    /* renamed from: d */
    public final long f45578d;

    /* renamed from: e */
    public final long f45579e;

    public C10698f(C5197k c5197k, int i8, long j8, long j9) {
        this.f45575a = c5197k;
        this.f45576b = i8;
        this.f45577c = j8;
        long j10 = (j9 - j8) / c5197k.f20936d;
        this.f45578d = j10;
        this.f45579e = m17186a(j10);
    }

    /* renamed from: a */
    public final long m17186a(long j8) {
        long j9 = j8 * this.f45576b;
        long j10 = this.f45575a.f20935c;
        String str = AbstractC5617G.f22445a;
        return AbstractC5617G.m9293f0(j9, 1000000L, j10, RoundingMode.DOWN);
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return true;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        C5197k c5197k = this.f45575a;
        long j9 = this.f45578d;
        long m9300j = AbstractC5617G.m9300j((c5197k.f20935c * j8) / (this.f45576b * 1000000), 0L, j9 - 1);
        long j10 = this.f45577c;
        long m17186a = m17186a(m9300j);
        C1719D c1719d = new C1719D(m17186a, (c5197k.f20936d * m9300j) + j10);
        if (m17186a >= j8 || m9300j == j9 - 1) {
            return new C1717B(c1719d, c1719d);
        }
        long j11 = m9300j + 1;
        return new C1717B(c1719d, new C1719D(m17186a(j11), (c5197k.f20936d * j11) + j10));
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return this.f45579e;
    }
}
