package p362p3;

import p072I2.C1726K;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p199X1.AbstractC5622e;
import p199X1.C5615E;
import p199X1.C5642y;

/* renamed from: p3.w */
/* loaded from: classes3.dex */
public final class C10609w implements InterfaceC10586G {

    /* renamed from: a */
    public final InterfaceC10594h f45242a;

    /* renamed from: b */
    public final C1726K f45243b = new C1726K(10, new byte[10]);

    /* renamed from: c */
    public int f45244c = 0;

    /* renamed from: d */
    public int f45245d;

    /* renamed from: e */
    public C5615E f45246e;

    /* renamed from: f */
    public boolean f45247f;

    /* renamed from: g */
    public boolean f45248g;

    /* renamed from: h */
    public boolean f45249h;

    /* renamed from: i */
    public int f45250i;

    /* renamed from: j */
    public int f45251j;

    /* renamed from: k */
    public boolean f45252k;

    /* renamed from: l */
    public long f45253l;

    public C10609w(InterfaceC10594h interfaceC10594h) {
        this.f45242a = interfaceC10594h;
    }

    @Override // p362p3.InterfaceC10586G
    /* renamed from: a */
    public final void mo17099a() {
        this.f45244c = 0;
        this.f45245d = 0;
        this.f45249h = false;
        this.f45242a.mo17108a();
    }

    @Override // p362p3.InterfaceC10586G
    /* renamed from: b */
    public final void mo17100b(C5615E c5615e, InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        this.f45246e = c5615e;
        this.f45242a.mo17112f(interfaceC1745q, c10585f);
    }

    @Override // p362p3.InterfaceC10586G
    /* renamed from: c */
    public final void mo17101c(int i8, C5642y c5642y) {
        AbstractC3489c.m6427G(this.f45246e);
        int i9 = i8 & 1;
        InterfaceC10594h interfaceC10594h = this.f45242a;
        int i10 = -1;
        int i11 = 2;
        if (i9 != 0) {
            int i12 = this.f45244c;
            if (i12 != 0 && i12 != 1) {
                if (i12 == 2) {
                    AbstractC5622e.m9364k("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f45251j != -1) {
                        AbstractC5622e.m9364k("PesReader", "Unexpected start indicator: expected " + this.f45251j + " more bytes");
                    }
                    interfaceC10594h.mo17110d(c5642y.f22537c == 0);
                }
            }
            this.f45244c = 1;
            this.f45245d = 0;
        }
        int i13 = i8;
        while (c5642y.m9410a() > 0) {
            int i14 = this.f45244c;
            if (i14 != 0) {
                C1726K c1726k = this.f45243b;
                if (i14 != 1) {
                    if (i14 == i11) {
                        if (m17128d(c5642y, c1726k.f6136b, Math.min(10, this.f45250i)) && m17128d(c5642y, null, this.f45250i)) {
                            c1726k.m3784q(0);
                            this.f45253l = -9223372036854775807L;
                            if (this.f45247f) {
                                c1726k.m3787t(4);
                                c1726k.m3787t(1);
                                c1726k.m3787t(1);
                                long m3776i = (c1726k.m3776i(15) << 15) | (c1726k.m3776i(3) << 30) | c1726k.m3776i(15);
                                c1726k.m3787t(1);
                                if (!this.f45249h && this.f45248g) {
                                    c1726k.m3787t(4);
                                    c1726k.m3787t(1);
                                    c1726k.m3787t(1);
                                    c1726k.m3787t(1);
                                    this.f45246e.m9249b((c1726k.m3776i(3) << 30) | (c1726k.m3776i(15) << 15) | c1726k.m3776i(15));
                                    this.f45249h = true;
                                }
                                this.f45253l = this.f45246e.m9249b(m3776i);
                            }
                            i13 |= this.f45252k ? 4 : 0;
                            interfaceC10594h.mo17111e(i13, this.f45253l);
                            this.f45244c = 3;
                            this.f45245d = 0;
                        }
                    } else {
                        if (i14 != 3) {
                            throw new IllegalStateException();
                        }
                        int m9410a = c5642y.m9410a();
                        int i15 = this.f45251j;
                        int i16 = i15 == i10 ? 0 : m9410a - i15;
                        if (i16 > 0) {
                            m9410a -= i16;
                            c5642y.m9407M(c5642y.f22536b + m9410a);
                        }
                        interfaceC10594h.mo17109c(c5642y);
                        int i17 = this.f45251j;
                        if (i17 != i10) {
                            int i18 = i17 - m9410a;
                            this.f45251j = i18;
                            if (i18 == 0) {
                                interfaceC10594h.mo17110d(false);
                                this.f45244c = 1;
                                this.f45245d = 0;
                            }
                        }
                    }
                } else if (m17128d(c5642y, c1726k.f6136b, 9)) {
                    this.f45244c = m17129e() ? 2 : 0;
                    this.f45245d = 0;
                }
            } else {
                c5642y.m9409O(c5642y.m9410a());
            }
            i10 = -1;
            i11 = 2;
        }
    }

    /* renamed from: d */
    public final boolean m17128d(C5642y c5642y, byte[] bArr, int i8) {
        int min = Math.min(c5642y.m9410a(), i8 - this.f45245d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            c5642y.m9409O(min);
        } else {
            c5642y.m9418l(bArr, this.f45245d, min);
        }
        int i9 = this.f45245d + min;
        this.f45245d = i9;
        return i9 == i8;
    }

    /* renamed from: e */
    public final boolean m17129e() {
        C1726K c1726k = this.f45243b;
        c1726k.m3784q(0);
        int m3776i = c1726k.m3776i(24);
        if (m3776i != 1) {
            AbstractC4069E1.m7235u("Unexpected start code prefix: ", m3776i, "PesReader");
            this.f45251j = -1;
            return false;
        }
        c1726k.m3787t(8);
        int m3776i2 = c1726k.m3776i(16);
        c1726k.m3787t(5);
        this.f45252k = c1726k.m3775h();
        c1726k.m3787t(2);
        this.f45247f = c1726k.m3775h();
        this.f45248g = c1726k.m3775h();
        c1726k.m3787t(6);
        int m3776i3 = c1726k.m3776i(8);
        this.f45250i = m3776i3;
        if (m3776i2 == 0) {
            this.f45251j = -1;
        } else {
            int i8 = (m3776i2 - 3) - m3776i3;
            this.f45251j = i8;
            if (i8 < 0) {
                AbstractC5622e.m9364k("PesReader", "Found negative packet payload size: " + this.f45251j);
                this.f45251j = -1;
            }
        }
        return true;
    }
}
