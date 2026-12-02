package p072I2;

import p199X1.AbstractC5617G;

/* renamed from: I2.g */
/* loaded from: classes3.dex */
public final class C1735g {

    /* renamed from: a */
    public final long f6203a;

    /* renamed from: b */
    public final long f6204b;

    /* renamed from: c */
    public final long f6205c;

    /* renamed from: d */
    public long f6206d = 0;

    /* renamed from: e */
    public long f6207e;

    /* renamed from: f */
    public long f6208f;

    /* renamed from: g */
    public long f6209g;

    /* renamed from: h */
    public long f6210h;

    public C1735g(long j8, long j9, long j10, long j11, long j12, long j13) {
        this.f6203a = j8;
        this.f6204b = j9;
        this.f6207e = j10;
        this.f6208f = j11;
        this.f6209g = j12;
        this.f6205c = j13;
        this.f6210h = m3818a(j9, 0L, j10, j11, j12, j13);
    }

    /* renamed from: a */
    public static long m3818a(long j8, long j9, long j10, long j11, long j12, long j13) {
        if (j11 + 1 >= j12 || j9 + 1 >= j10) {
            return j11;
        }
        long j14 = (long) ((j8 - j9) * ((j12 - j11) / (j10 - j9)));
        return AbstractC5617G.m9300j(((j14 + j11) - j13) - (j14 / 20), j11, j12 - 1);
    }
}
