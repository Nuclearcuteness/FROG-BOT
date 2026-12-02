package p199X1;

import java.math.RoundingMode;
import p129P.AbstractC3489c;

/* renamed from: X1.E */
/* loaded from: classes3.dex */
public final class C5615E {

    /* renamed from: a */
    public long f22439a;

    /* renamed from: b */
    public long f22440b;

    /* renamed from: c */
    public long f22441c;

    /* renamed from: d */
    public final ThreadLocal f22442d = new ThreadLocal();

    public C5615E(long j8) {
        m9254g(j8);
    }

    /* renamed from: a */
    public final synchronized long m9248a(long j8) {
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!m9253f()) {
                long j9 = this.f22439a;
                if (j9 == 9223372036854775806L) {
                    Long l8 = (Long) this.f22442d.get();
                    l8.getClass();
                    j9 = l8.longValue();
                }
                this.f22440b = j9 - j8;
                notifyAll();
            }
            this.f22441c = j8;
            return j8 + this.f22440b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public final synchronized long m9249b(long j8) {
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j9 = this.f22441c;
            if (j9 != -9223372036854775807L) {
                String str = AbstractC5617G.f22445a;
                long m9293f0 = AbstractC5617G.m9293f0(j9, 90000L, 1000000L, RoundingMode.DOWN);
                long j10 = (4294967296L + m9293f0) / 8589934592L;
                long j11 = ((j10 - 1) * 8589934592L) + j8;
                long j12 = (j10 * 8589934592L) + j8;
                j8 = Math.abs(j11 - m9293f0) < Math.abs(j12 - m9293f0) ? j11 : j12;
            }
            long j13 = j8;
            String str2 = AbstractC5617G.f22445a;
            return m9248a(AbstractC5617G.m9293f0(j13, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public final synchronized long m9250c(long j8) {
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j9 = this.f22441c;
        if (j9 != -9223372036854775807L) {
            String str = AbstractC5617G.f22445a;
            long m9293f0 = AbstractC5617G.m9293f0(j9, 90000L, 1000000L, RoundingMode.DOWN);
            long j10 = m9293f0 / 8589934592L;
            Long.signum(j10);
            long j11 = (j10 * 8589934592L) + j8;
            j8 = j11 >= m9293f0 ? j11 : ((j10 + 1) * 8589934592L) + j8;
        }
        long j12 = j8;
        String str2 = AbstractC5617G.f22445a;
        return m9248a(AbstractC5617G.m9293f0(j12, 1000000L, 90000L, RoundingMode.DOWN));
    }

    /* renamed from: d */
    public final synchronized long m9251d() {
        long j8;
        j8 = this.f22439a;
        if (j8 == Long.MAX_VALUE || j8 == 9223372036854775806L) {
            j8 = -9223372036854775807L;
        }
        return j8;
    }

    /* renamed from: e */
    public final synchronized long m9252e() {
        return this.f22440b;
    }

    /* renamed from: f */
    public final synchronized boolean m9253f() {
        return this.f22440b != -9223372036854775807L;
    }

    /* renamed from: g */
    public final synchronized void m9254g(long j8) {
        this.f22439a = j8;
        this.f22440b = j8 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f22441c = -9223372036854775807L;
    }

    /* renamed from: h */
    public final synchronized void m9255h(long j8, boolean z8) {
        try {
            AbstractC3489c.m6426F(this.f22439a == 9223372036854775806L);
            if (m9253f()) {
                return;
            }
            if (z8) {
                this.f22442d.set(Long.valueOf(j8));
            } else {
                while (!m9253f()) {
                    wait();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
