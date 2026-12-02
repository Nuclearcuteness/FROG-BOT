package p255d3;

import java.io.EOFException;
import java.io.IOException;
import p072I2.C1740l;
import p072I2.InterfaceC1718C;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: d3.b */
/* loaded from: classes3.dex */
public final class C6825b implements InterfaceC6830g {

    /* renamed from: m */
    public final C6829f f27313m;

    /* renamed from: n */
    public final long f27314n;

    /* renamed from: o */
    public final long f27315o;

    /* renamed from: p */
    public final AbstractC6832i f27316p;

    /* renamed from: q */
    public int f27317q;

    /* renamed from: r */
    public long f27318r;

    /* renamed from: s */
    public long f27319s;

    /* renamed from: t */
    public long f27320t;

    /* renamed from: u */
    public long f27321u;

    /* renamed from: v */
    public long f27322v;

    /* renamed from: w */
    public long f27323w;

    /* renamed from: x */
    public long f27324x;

    public C6825b(AbstractC6832i abstractC6832i, long j8, long j9, long j10, long j11, boolean z8) {
        AbstractC3489c.m6489z(j8 >= 0 && j9 > j8);
        this.f27316p = abstractC6832i;
        this.f27314n = j8;
        this.f27315o = j9;
        if (j10 == j9 - j8 || z8) {
            this.f27318r = j11;
            this.f27317q = 4;
        } else {
            this.f27317q = 0;
        }
        this.f27313m = new C6829f();
    }

    @Override // p255d3.InterfaceC6830g
    /* renamed from: Z */
    public final void mo265Z(long j8) {
        this.f27320t = AbstractC5617G.m9300j(j8, 0L, this.f27318r - 1);
        this.f27317q = 2;
        this.f27321u = this.f27314n;
        this.f27322v = this.f27315o;
        this.f27323w = 0L;
        this.f27324x = this.f27318r;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    @Override // p255d3.InterfaceC6830g
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo266q(C1740l c1740l) {
        C6829f c6829f;
        long j8;
        long j9;
        long j10;
        C6829f c6829f2;
        long m9300j;
        int i8 = this.f27317q;
        long j11 = this.f27315o;
        C6829f c6829f3 = this.f27313m;
        if (i8 == 0) {
            c6829f = c6829f3;
            j8 = 0;
            long j12 = c1740l.f6224p;
            this.f27319s = j12;
            this.f27317q = 1;
            long j13 = j11 - 65307;
            if (j13 > j12) {
                return j13;
            }
        } else if (i8 != 1) {
            if (i8 == 2) {
                j9 = 2;
                long j14 = this.f27321u;
                long j15 = this.f27322v;
                if (j14 != j15) {
                    long j16 = c1740l.f6224p;
                    if (c6829f3.m12151b(c1740l, j15)) {
                        c6829f3.m12150a(c1740l, false);
                        c1740l.f6226r = 0;
                        long j17 = this.f27320t;
                        long j18 = c6829f3.f27336b;
                        long j19 = j17 - j18;
                        int i9 = c6829f3.f27338d + c6829f3.f27339e;
                        if (0 > j19 || j19 >= 72000) {
                            if (j19 < 0) {
                                this.f27322v = j16;
                                this.f27324x = j18;
                            } else {
                                this.f27321u = c1740l.f6224p + i9;
                                this.f27323w = j18;
                            }
                            long j20 = this.f27322v;
                            long j21 = this.f27321u;
                            if (j20 - j21 < 100000) {
                                this.f27322v = j21;
                                j10 = -1;
                                c6829f2 = c6829f3;
                                m9300j = j21;
                            } else {
                                j10 = -1;
                                c6829f2 = c6829f3;
                                m9300j = AbstractC5617G.m9300j((((j20 - j21) * j19) / (this.f27324x - this.f27323w)) + (c1740l.f6224p - (i9 * (j19 <= 0 ? 2L : 1L))), j21, j20 - 1);
                            }
                            if (m9300j != j10) {
                            }
                        }
                    } else {
                        m9300j = this.f27321u;
                        if (m9300j == j16) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j10 = -1;
                        c6829f2 = c6829f3;
                        if (m9300j != j10) {
                            return m9300j;
                        }
                        this.f27317q = 3;
                    }
                }
                m9300j = -1;
                j10 = -1;
                c6829f2 = c6829f3;
                if (m9300j != j10) {
                }
            } else {
                if (i8 != 3) {
                    if (i8 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j10 = -1;
                c6829f2 = c6829f3;
                j9 = 2;
            }
            long j22 = j10;
            while (true) {
                c6829f2.m12151b(c1740l, j22);
                c6829f2.m12150a(c1740l, false);
                if (c6829f2.f27336b > this.f27320t) {
                    c1740l.f6226r = 0;
                    this.f27317q = 4;
                    return -(this.f27323w + j9);
                }
                c1740l.m3824f(c6829f2.f27338d + c6829f2.f27339e, false);
                this.f27321u = c1740l.f6224p;
                this.f27323w = c6829f2.f27336b;
                j22 = -1;
            }
        } else {
            c6829f = c6829f3;
            j8 = 0;
        }
        c6829f.f27335a = 0;
        c6829f.f27336b = j8;
        c6829f.f27337c = 0;
        c6829f.f27338d = 0;
        c6829f.f27339e = 0;
        if (!c6829f.m12151b(c1740l, -1L)) {
            throw new EOFException();
        }
        c6829f.m12150a(c1740l, false);
        c1740l.m3824f(c6829f.f27338d + c6829f.f27339e, false);
        long j23 = c6829f.f27336b;
        while ((c6829f.f27335a & 4) != 4 && c6829f.m12151b(c1740l, -1L) && c1740l.f6224p < j11 && c6829f.m12150a(c1740l, true)) {
            try {
                c1740l.m3824f(c6829f.f27338d + c6829f.f27339e, false);
                j23 = c6829f.f27336b;
            } catch (EOFException unused) {
            }
        }
        this.f27318r = j23;
        this.f27317q = 4;
        return this.f27319s;
    }

    @Override // p255d3.InterfaceC6830g
    /* renamed from: s */
    public final InterfaceC1718C mo267s() {
        if (this.f27318r != 0) {
            return new C6824a(this);
        }
        return null;
    }
}
