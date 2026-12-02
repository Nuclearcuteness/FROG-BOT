package p362p3;

import p055G2.C1228m;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p072I2.C1731c;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.C5642y;
import p304j$.util.Objects;

/* renamed from: p3.b */
/* loaded from: classes3.dex */
public final class C10588b implements InterfaceC10594h {

    /* renamed from: a */
    public final /* synthetic */ int f44981a;

    /* renamed from: b */
    public final C1726K f44982b;

    /* renamed from: c */
    public final C5642y f44983c;

    /* renamed from: d */
    public final String f44984d;

    /* renamed from: e */
    public final int f44985e;

    /* renamed from: f */
    public final String f44986f;

    /* renamed from: g */
    public String f44987g;

    /* renamed from: h */
    public InterfaceC1724I f44988h;

    /* renamed from: i */
    public int f44989i;

    /* renamed from: j */
    public int f44990j;

    /* renamed from: k */
    public boolean f44991k;

    /* renamed from: l */
    public long f44992l;

    /* renamed from: m */
    public C4711s f44993m;

    /* renamed from: n */
    public int f44994n;

    /* renamed from: o */
    public long f44995o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10588b(String str) {
        this(0, 0, null, str);
        this.f44981a = 0;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        switch (this.f44981a) {
            case 0:
                this.f44989i = 0;
                this.f44990j = 0;
                this.f44991k = false;
                this.f44995o = -9223372036854775807L;
                break;
            default:
                this.f44989i = 0;
                this.f44990j = 0;
                this.f44991k = false;
                this.f44995o = -9223372036854775807L;
                break;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    public final void mo17109c(C5642y c5642y) {
        switch (this.f44981a) {
            case 0:
                AbstractC3489c.m6427G(this.f44988h);
                while (c5642y.m9410a() > 0) {
                    int i8 = this.f44989i;
                    C5642y c5642y2 = this.f44983c;
                    if (i8 == 0) {
                        while (true) {
                            if (c5642y.m9410a() <= 0) {
                                break;
                            }
                            if (this.f44991k) {
                                int m9396B = c5642y.m9396B();
                                if (m9396B == 119) {
                                    this.f44991k = false;
                                    this.f44989i = 1;
                                    byte[] bArr = c5642y2.f22535a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.f44990j = 2;
                                } else {
                                    this.f44991k = m9396B == 11;
                                }
                            } else {
                                this.f44991k = c5642y.m9396B() == 11;
                            }
                        }
                    } else if (i8 == 1) {
                        byte[] bArr2 = c5642y2.f22535a;
                        int min = Math.min(c5642y.m9410a(), 128 - this.f44990j);
                        c5642y.m9418l(bArr2, this.f44990j, min);
                        int i9 = this.f44990j + min;
                        this.f44990j = i9;
                        if (i9 == 128) {
                            C1726K c1726k = this.f44982b;
                            c1726k.m3784q(0);
                            C1731c m3806p = AbstractC1730b.m3806p(c1726k);
                            C4711s c4711s = this.f44993m;
                            int i10 = m3806p.f6172a;
                            int i11 = m3806p.f6173b;
                            String str = (String) m3806p.f6177f;
                            if (c4711s == null || i11 != c4711s.f18540F || i10 != c4711s.f18541G || !Objects.equals(str, c4711s.f18564n)) {
                                C4709r c4709r = new C4709r();
                                c4709r.f18468a = this.f44987g;
                                c4709r.f18479l = AbstractC4668T.m7742q(this.f44986f);
                                c4709r.f18480m = AbstractC4668T.m7742q(str);
                                c4709r.f18458E = i11;
                                c4709r.f18459F = i10;
                                c4709r.f18471d = this.f44984d;
                                c4709r.f18473f = this.f44985e;
                                int i12 = m3806p.f6176e;
                                c4709r.f18476i = i12;
                                if ("audio/ac3".equals(str)) {
                                    c4709r.f18475h = i12;
                                }
                                C4711s c4711s2 = new C4711s(c4709r);
                                this.f44993m = c4711s2;
                                this.f44988h.mo298f(c4711s2);
                            }
                            this.f44994n = m3806p.f6174c;
                            this.f44992l = (m3806p.f6175d * 1000000) / this.f44993m.f18541G;
                            c5642y2.m9408N(0);
                            this.f44988h.mo296d(128, c5642y2);
                            this.f44989i = 2;
                        }
                    } else if (i8 == 2) {
                        int min2 = Math.min(c5642y.m9410a(), this.f44994n - this.f44990j);
                        this.f44988h.mo296d(min2, c5642y);
                        int i13 = this.f44990j + min2;
                        this.f44990j = i13;
                        if (i13 == this.f44994n) {
                            AbstractC3489c.m6426F(this.f44995o != -9223372036854775807L);
                            this.f44988h.mo294b(this.f44995o, 1, this.f44994n, 0, null);
                            this.f44995o += this.f44992l;
                            this.f44989i = 0;
                        }
                    }
                }
                break;
            default:
                AbstractC3489c.m6427G(this.f44988h);
                while (c5642y.m9410a() > 0) {
                    int i14 = this.f44989i;
                    C5642y c5642y3 = this.f44983c;
                    if (i14 == 0) {
                        while (c5642y.m9410a() > 0) {
                            if (this.f44991k) {
                                int m9396B2 = c5642y.m9396B();
                                this.f44991k = m9396B2 == 172;
                                if (m9396B2 == 64 || m9396B2 == 65) {
                                    boolean z8 = m9396B2 == 65;
                                    this.f44989i = 1;
                                    byte[] bArr3 = c5642y3.f22535a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (z8 ? 65 : 64);
                                    this.f44990j = 2;
                                }
                            } else {
                                this.f44991k = c5642y.m9396B() == 172;
                            }
                        }
                    } else if (i14 == 1) {
                        byte[] bArr4 = c5642y3.f22535a;
                        int min3 = Math.min(c5642y.m9410a(), 16 - this.f44990j);
                        c5642y.m9418l(bArr4, this.f44990j, min3);
                        int i15 = this.f44990j + min3;
                        this.f44990j = i15;
                        if (i15 == 16) {
                            C1726K c1726k2 = this.f44982b;
                            c1726k2.m3784q(0);
                            C1228m m3807q = AbstractC1730b.m3807q(c1726k2);
                            C4711s c4711s3 = this.f44993m;
                            int i16 = m3807q.f4216a;
                            if (c4711s3 == null || 2 != c4711s3.f18540F || i16 != c4711s3.f18541G || !"audio/ac4".equals(c4711s3.f18564n)) {
                                C4709r c4709r2 = new C4709r();
                                c4709r2.f18468a = this.f44987g;
                                c4709r2.f18479l = AbstractC4668T.m7742q(this.f44986f);
                                c4709r2.f18480m = AbstractC4668T.m7742q("audio/ac4");
                                c4709r2.f18458E = 2;
                                c4709r2.f18459F = i16;
                                c4709r2.f18471d = this.f44984d;
                                c4709r2.f18473f = this.f44985e;
                                C4711s c4711s4 = new C4711s(c4709r2);
                                this.f44993m = c4711s4;
                                this.f44988h.mo298f(c4711s4);
                            }
                            this.f44994n = m3807q.f4217b;
                            this.f44992l = (m3807q.f4218c * 1000000) / this.f44993m.f18541G;
                            c5642y3.m9408N(0);
                            this.f44988h.mo296d(16, c5642y3);
                            this.f44989i = 2;
                        }
                    } else if (i14 == 2) {
                        int min4 = Math.min(c5642y.m9410a(), this.f44994n - this.f44990j);
                        this.f44988h.mo296d(min4, c5642y);
                        int i17 = this.f44990j + min4;
                        this.f44990j = i17;
                        if (i17 == this.f44994n) {
                            AbstractC3489c.m6426F(this.f44995o != -9223372036854775807L);
                            this.f44988h.mo294b(this.f44995o, 1, this.f44994n, 0, null);
                            this.f44995o += this.f44992l;
                            this.f44989i = 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
        int i8 = this.f44981a;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        switch (this.f44981a) {
            case 0:
                this.f44995o = j8;
                break;
            default:
                this.f44995o = j8;
                break;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        switch (this.f44981a) {
            case 0:
                c10585f.m17104a();
                c10585f.m17105b();
                this.f44987g = c10585f.f44977e;
                c10585f.m17105b();
                this.f44988h = interfaceC1745q.mo233B(c10585f.f44976d, 1);
                break;
            default:
                c10585f.m17104a();
                c10585f.m17105b();
                this.f44987g = c10585f.f44977e;
                c10585f.m17105b();
                this.f44988h = interfaceC1745q.mo233B(c10585f.f44976d, 1);
                break;
        }
    }

    public C10588b(int i8, int i9, String str, String str2) {
        this.f44981a = i9;
        switch (i9) {
            case 1:
                C1726K c1726k = new C1726K(16, new byte[16]);
                this.f44982b = c1726k;
                this.f44983c = new C5642y(c1726k.f6136b);
                this.f44989i = 0;
                this.f44990j = 0;
                this.f44991k = false;
                this.f44995o = -9223372036854775807L;
                this.f44984d = str;
                this.f44985e = i8;
                this.f44986f = str2;
                break;
            default:
                C1726K c1726k2 = new C1726K(128, new byte[128]);
                this.f44982b = c1726k2;
                this.f44983c = new C5642y(c1726k2.f6136b);
                this.f44989i = 0;
                this.f44995o = -9223372036854775807L;
                this.f44984d = str;
                this.f44985e = i8;
                this.f44986f = str2;
                break;
        }
    }

    /* renamed from: b */
    private final void m17106b(boolean z8) {
    }

    /* renamed from: g */
    private final void m17107g(boolean z8) {
    }
}
