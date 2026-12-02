package p317k2;

import java.math.RoundingMode;
import java.util.List;
import p199X1.AbstractC5617G;

/* renamed from: k2.n */
/* loaded from: classes3.dex */
public abstract class AbstractC8985n extends AbstractC8990s {

    /* renamed from: d */
    public final long f37620d;

    /* renamed from: e */
    public final long f37621e;

    /* renamed from: f */
    public final List f37622f;

    /* renamed from: g */
    public final long f37623g;

    /* renamed from: h */
    public final long f37624h;

    /* renamed from: i */
    public final long f37625i;

    public AbstractC8985n(C8981j c8981j, long j8, long j9, long j10, long j11, List list, long j12, long j13, long j14) {
        super(c8981j, j8, j9);
        this.f37620d = j10;
        this.f37621e = j11;
        this.f37622f = list;
        this.f37625i = j12;
        this.f37623g = j13;
        this.f37624h = j14;
    }

    /* renamed from: b */
    public final long m15077b(long j8, long j9) {
        long mo15079d = mo15079d(j8);
        return mo15079d != -1 ? mo15079d : (int) (m15081f((j9 - this.f37624h) + this.f37625i, j8) - m15078c(j8, j9));
    }

    /* renamed from: c */
    public final long m15078c(long j8, long j9) {
        long mo15079d = mo15079d(j8);
        long j10 = this.f37620d;
        if (mo15079d == -1) {
            long j11 = this.f37623g;
            if (j11 != -9223372036854775807L) {
                return Math.max(j10, m15081f((j9 - this.f37624h) - j11, j8));
            }
        }
        return j10;
    }

    /* renamed from: d */
    public abstract long mo15079d(long j8);

    /* renamed from: e */
    public final long m15080e(long j8, long j9) {
        long j10 = this.f37635b;
        long j11 = this.f37620d;
        List list = this.f37622f;
        if (list != null) {
            return (((C8988q) list.get((int) (j8 - j11))).f37631b * 1000000) / j10;
        }
        long mo15079d = mo15079d(j9);
        return (mo15079d == -1 || j8 != (j11 + mo15079d) - 1) ? (this.f37621e * 1000000) / j10 : j9 - m15082g(j8);
    }

    /* renamed from: f */
    public final long m15081f(long j8, long j9) {
        long mo15079d = mo15079d(j9);
        long j10 = this.f37620d;
        if (mo15079d != 0) {
            if (this.f37622f != null) {
                long j11 = (mo15079d + j10) - 1;
                long j12 = j10;
                while (j12 <= j11) {
                    long j13 = ((j11 - j12) / 2) + j12;
                    long m15082g = m15082g(j13);
                    if (m15082g < j8) {
                        j12 = j13 + 1;
                    } else {
                        if (m15082g <= j8) {
                            return j13;
                        }
                        j11 = j13 - 1;
                    }
                }
                return j12 == j10 ? j12 : j11;
            }
            long j14 = (j8 / ((this.f37621e * 1000000) / this.f37635b)) + j10;
            if (j14 >= j10) {
                return mo15079d == -1 ? j14 : Math.min(j14, (j10 + mo15079d) - 1);
            }
        }
        return j10;
    }

    /* renamed from: g */
    public final long m15082g(long j8) {
        long j9 = this.f37620d;
        List list = this.f37622f;
        long j10 = list != null ? ((C8988q) list.get((int) (j8 - j9))).f37630a - this.f37636c : (j8 - j9) * this.f37621e;
        String str = AbstractC5617G.f22445a;
        return AbstractC5617G.m9293f0(j10, 1000000L, this.f37635b, RoundingMode.DOWN);
    }

    /* renamed from: h */
    public abstract C8981j mo15083h(C8982k c8982k, long j8);

    /* renamed from: i */
    public boolean mo15084i() {
        return this.f37622f != null;
    }
}
