package p308j2;

import java.util.List;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4654G;
import p172U1.C4662M;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p199X1.AbstractC5617G;
import p317k2.AbstractC8984m;
import p317k2.C8972a;
import p317k2.C8974c;
import p317k2.C8979h;

/* renamed from: j2.e */
/* loaded from: classes3.dex */
public final class C8916e extends AbstractC4706p0 {

    /* renamed from: e */
    public final long f37299e;

    /* renamed from: f */
    public final long f37300f;

    /* renamed from: g */
    public final long f37301g;

    /* renamed from: h */
    public final int f37302h;

    /* renamed from: i */
    public final long f37303i;

    /* renamed from: j */
    public final long f37304j;

    /* renamed from: k */
    public final long f37305k;

    /* renamed from: l */
    public final C8974c f37306l;

    /* renamed from: m */
    public final C4662M f37307m;

    /* renamed from: n */
    public final C4654G f37308n;

    public C8916e(long j8, long j9, long j10, int i8, long j11, long j12, long j13, C8974c c8974c, C4662M c4662m, C4654G c4654g) {
        AbstractC3489c.m6426F(c8974c.f37570d == (c4654g != null));
        this.f37299e = j8;
        this.f37300f = j9;
        this.f37301g = j10;
        this.f37302h = i8;
        this.f37303i = j11;
        this.f37304j = j12;
        this.f37305k = j13;
        this.f37306l = c8974c;
        this.f37307m = c4662m;
        this.f37308n = c4654g;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: b */
    public final int mo37b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f37302h) >= 0 && intValue < mo41h()) {
            return intValue;
        }
        return -1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: f */
    public final C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        AbstractC3489c.m6422B(i8, mo41h());
        C8974c c8974c = this.f37306l;
        c4700m0.m7787i(z8 ? c8974c.m15050b(i8).f37599a : null, z8 ? Integer.valueOf(this.f37302h + i8) : null, 0, c8974c.m15052d(i8), AbstractC5617G.m9277V(c8974c.m15050b(i8).f37600b - c8974c.m15050b(0).f37600b) - this.f37303i);
        return c4700m0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: h */
    public final int mo41h() {
        return this.f37306l.f37579m.size();
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: l */
    public final Object mo39l(int i8) {
        AbstractC3489c.m6422B(i8, mo41h());
        return Integer.valueOf(this.f37302h + i8);
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: m */
    public final C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        long j9;
        long j10;
        InterfaceC8919h mo15075b;
        AbstractC3489c.m6422B(i8, 1);
        C8974c c8974c = this.f37306l;
        boolean z8 = c8974c.f37570d && c8974c.f37571e != -9223372036854775807L && c8974c.f37568b == -9223372036854775807L;
        long j11 = this.f37305k;
        if (z8) {
            long j12 = 0;
            if (j8 > 0) {
                j11 += j8;
                if (j11 > this.f37304j) {
                    j11 = -9223372036854775807L;
                    j9 = -9223372036854775807L;
                }
            }
            long j13 = this.f37303i + j11;
            long m15052d = c8974c.m15052d(0);
            int i9 = 0;
            while (i9 < c8974c.f37579m.size() - 1 && j13 >= m15052d) {
                j13 -= m15052d;
                i9++;
                m15052d = c8974c.m15052d(i9);
            }
            C8979h m15050b = c8974c.m15050b(i9);
            List list = m15050b.f37601c;
            int size = list.size();
            j9 = -9223372036854775807L;
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    j10 = j12;
                    i10 = -1;
                    break;
                }
                j10 = j12;
                if (((C8972a) list.get(i10)).f37558b == 2) {
                    break;
                }
                i10++;
                j12 = j10;
            }
            if (i10 != -1 && (mo15075b = ((AbstractC8984m) ((C8972a) m15050b.f37601c.get(i10)).f37559c.get(0)).mo15075b()) != null && mo15075b.mo1734E(m15052d) != j10) {
                j11 = (mo15075b.mo1754c(mo15075b.mo1755e(j13, m15052d)) + j11) - j13;
            }
            Object obj = C4704o0.f18416q;
            c4704o0.m7791b(obj, this.f37307m, c8974c, this.f37299e, this.f37300f, this.f37301g, true, (c8974c.f37570d || c8974c.f37571e == j9 || c8974c.f37568b != j9) ? false : true, this.f37308n, j11, this.f37304j, 0, mo41h() - 1, this.f37303i);
            return c4704o0;
        }
        j9 = -9223372036854775807L;
        Object obj2 = C4704o0.f18416q;
        if (c8974c.f37570d) {
        }
        c4704o0.m7791b(obj2, this.f37307m, c8974c, this.f37299e, this.f37300f, this.f37301g, true, (c8974c.f37570d || c8974c.f37571e == j9 || c8974c.f37568b != j9) ? false : true, this.f37308n, j11, this.f37304j, 0, mo41h() - 1, this.f37303i);
        return c4704o0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: o */
    public final int mo42o() {
        return 1;
    }
}
