package p362p3;

import java.util.Collections;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p072I2.C1729a;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4670V;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.C5642y;

/* renamed from: p3.s */
/* loaded from: classes3.dex */
public final class C10605s implements InterfaceC10594h {

    /* renamed from: a */
    public final String f45182a;

    /* renamed from: b */
    public final int f45183b;

    /* renamed from: c */
    public final C5642y f45184c;

    /* renamed from: d */
    public final C1726K f45185d;

    /* renamed from: e */
    public InterfaceC1724I f45186e;

    /* renamed from: f */
    public String f45187f;

    /* renamed from: g */
    public C4711s f45188g;

    /* renamed from: h */
    public int f45189h;

    /* renamed from: i */
    public int f45190i;

    /* renamed from: j */
    public int f45191j;

    /* renamed from: k */
    public int f45192k;

    /* renamed from: l */
    public long f45193l;

    /* renamed from: m */
    public boolean f45194m;

    /* renamed from: n */
    public int f45195n;

    /* renamed from: o */
    public int f45196o;

    /* renamed from: p */
    public int f45197p;

    /* renamed from: q */
    public boolean f45198q;

    /* renamed from: r */
    public long f45199r;

    /* renamed from: s */
    public int f45200s;

    /* renamed from: t */
    public long f45201t;

    /* renamed from: u */
    public int f45202u;

    /* renamed from: v */
    public String f45203v;

    public C10605s(String str, int i8) {
        this.f45182a = str;
        this.f45183b = i8;
        C5642y c5642y = new C5642y(1024);
        this.f45184c = c5642y;
        byte[] bArr = c5642y.f22535a;
        this.f45185d = new C1726K(bArr.length, bArr);
        this.f45193l = -9223372036854775807L;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        this.f45189h = 0;
        this.f45193l = -9223372036854775807L;
        this.f45194m = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x01a1, code lost:
    
        if (r23.f45194m == false) goto L89;
     */
    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo17109c(C5642y c5642y) {
        int m3776i;
        boolean m3775h;
        AbstractC3489c.m6427G(this.f45186e);
        while (c5642y.m9410a() > 0) {
            int i8 = this.f45189h;
            if (i8 != 0) {
                if (i8 != 1) {
                    C5642y c5642y2 = this.f45184c;
                    C1726K c1726k = this.f45185d;
                    if (i8 == 2) {
                        int m9396B = ((this.f45192k & (-225)) << 8) | c5642y.m9396B();
                        this.f45191j = m9396B;
                        if (m9396B > c5642y2.f22535a.length) {
                            c5642y2.m9405K(m9396B);
                            byte[] bArr = c5642y2.f22535a;
                            c1726k.getClass();
                            c1726k.m3782o(bArr.length, bArr);
                        }
                        this.f45190i = 0;
                        this.f45189h = 3;
                    } else {
                        if (i8 != 3) {
                            throw new IllegalStateException();
                        }
                        int min = Math.min(c5642y.m9410a(), this.f45191j - this.f45190i);
                        c5642y.m9418l(c1726k.f6136b, this.f45190i, min);
                        int i9 = this.f45190i + min;
                        this.f45190i = i9;
                        if (i9 == this.f45191j) {
                            c1726k.m3784q(0);
                            if (!c1726k.m3775h()) {
                                this.f45194m = true;
                                int m3776i2 = c1726k.m3776i(1);
                                int m3776i3 = m3776i2 == 1 ? c1726k.m3776i(1) : 0;
                                this.f45195n = m3776i3;
                                if (m3776i3 != 0) {
                                    throw C4670V.m7743a(null, null);
                                }
                                if (m3776i2 == 1) {
                                    c1726k.m3776i((c1726k.m3776i(2) + 1) * 8);
                                }
                                if (!c1726k.m3775h()) {
                                    throw C4670V.m7743a(null, null);
                                }
                                this.f45196o = c1726k.m3776i(6);
                                int m3776i4 = c1726k.m3776i(4);
                                int m3776i5 = c1726k.m3776i(3);
                                if (m3776i4 != 0 || m3776i5 != 0) {
                                    throw C4670V.m7743a(null, null);
                                }
                                if (m3776i2 == 0) {
                                    int m3774g = c1726k.m3774g();
                                    int m3769b = c1726k.m3769b();
                                    C1729a m3808r = AbstractC1730b.m3808r(c1726k, true);
                                    this.f45203v = m3808r.f6144a;
                                    this.f45200s = m3808r.f6145b;
                                    this.f45202u = m3808r.f6146c;
                                    int m3769b2 = m3769b - c1726k.m3769b();
                                    c1726k.m3784q(m3774g);
                                    byte[] bArr2 = new byte[(m3769b2 + 7) / 8];
                                    c1726k.m3777j(m3769b2, bArr2);
                                    C4709r c4709r = new C4709r();
                                    c4709r.f18468a = this.f45187f;
                                    c4709r.f18479l = AbstractC4668T.m7742q("video/mp2t");
                                    c4709r.f18480m = AbstractC4668T.m7742q("audio/mp4a-latm");
                                    c4709r.f18477j = this.f45203v;
                                    c4709r.f18458E = this.f45202u;
                                    c4709r.f18459F = this.f45200s;
                                    c4709r.f18483p = Collections.singletonList(bArr2);
                                    c4709r.f18471d = this.f45182a;
                                    c4709r.f18473f = this.f45183b;
                                    C4711s c4711s = new C4711s(c4709r);
                                    if (!c4711s.equals(this.f45188g)) {
                                        this.f45188g = c4711s;
                                        this.f45201t = 1024000000 / c4711s.f18541G;
                                        this.f45186e.mo298f(c4711s);
                                    }
                                } else {
                                    int m3769b3 = c1726k.m3769b();
                                    C1729a m3808r2 = AbstractC1730b.m3808r(c1726k, true);
                                    this.f45203v = m3808r2.f6144a;
                                    this.f45200s = m3808r2.f6145b;
                                    this.f45202u = m3808r2.f6146c;
                                    c1726k.m3787t(c1726k.m3776i((c1726k.m3776i(2) + 1) * 8) - (m3769b3 - c1726k.m3769b()));
                                }
                                int m3776i6 = c1726k.m3776i(3);
                                this.f45197p = m3776i6;
                                if (m3776i6 == 0) {
                                    c1726k.m3787t(8);
                                } else if (m3776i6 == 1) {
                                    c1726k.m3787t(9);
                                } else if (m3776i6 == 3 || m3776i6 == 4 || m3776i6 == 5) {
                                    c1726k.m3787t(6);
                                } else {
                                    if (m3776i6 != 6 && m3776i6 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    c1726k.m3787t(1);
                                }
                                boolean m3775h2 = c1726k.m3775h();
                                this.f45198q = m3775h2;
                                this.f45199r = 0L;
                                if (m3775h2) {
                                    if (m3776i2 == 1) {
                                        this.f45199r = c1726k.m3776i((c1726k.m3776i(2) + 1) * 8);
                                    } else {
                                        do {
                                            m3775h = c1726k.m3775h();
                                            this.f45199r = (this.f45199r << 8) + c1726k.m3776i(8);
                                        } while (m3775h);
                                    }
                                }
                                if (c1726k.m3775h()) {
                                    c1726k.m3787t(8);
                                }
                            }
                            if (this.f45195n != 0) {
                                throw C4670V.m7743a(null, null);
                            }
                            if (this.f45196o != 0) {
                                throw C4670V.m7743a(null, null);
                            }
                            if (this.f45197p != 0) {
                                throw C4670V.m7743a(null, null);
                            }
                            int i10 = 0;
                            do {
                                m3776i = c1726k.m3776i(8);
                                i10 += m3776i;
                            } while (m3776i == 255);
                            int m3774g2 = c1726k.m3774g();
                            if ((m3774g2 & 7) == 0) {
                                c5642y2.m9408N(m3774g2 >> 3);
                            } else {
                                c1726k.m3777j(i10 * 8, c5642y2.f22535a);
                                c5642y2.m9408N(0);
                            }
                            this.f45186e.mo296d(i10, c5642y2);
                            AbstractC3489c.m6426F(this.f45193l != -9223372036854775807L);
                            this.f45186e.mo294b(this.f45193l, 1, i10, 0, null);
                            this.f45193l += this.f45201t;
                            if (this.f45198q) {
                                c1726k.m3787t((int) this.f45199r);
                            }
                            this.f45189h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int m9396B2 = c5642y.m9396B();
                    if ((m9396B2 & 224) == 224) {
                        this.f45192k = m9396B2;
                        this.f45189h = 2;
                    } else if (m9396B2 != 86) {
                        this.f45189h = 0;
                    }
                }
            } else if (c5642y.m9396B() == 86) {
                this.f45189h = 1;
            }
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        this.f45193l = j8;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        c10585f.m17104a();
        c10585f.m17105b();
        this.f45186e = interfaceC1745q.mo233B(c10585f.f44976d, 1);
        c10585f.m17105b();
        this.f45187f = c10585f.f44977e;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
    }
}
