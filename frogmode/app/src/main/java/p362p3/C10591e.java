package p362p3;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Arrays;
import java.util.Collections;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p072I2.C1729a;
import p072I2.C1742n;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p271f3.AbstractC7166j;

/* renamed from: p3.e */
/* loaded from: classes3.dex */
public final class C10591e implements InterfaceC10594h {

    /* renamed from: x */
    public static final byte[] f45008x = {73, 68, 51};

    /* renamed from: a */
    public final boolean f45009a;

    /* renamed from: d */
    public final String f45012d;

    /* renamed from: e */
    public final int f45013e;

    /* renamed from: f */
    public final String f45014f;

    /* renamed from: g */
    public String f45015g;

    /* renamed from: h */
    public InterfaceC1724I f45016h;

    /* renamed from: i */
    public InterfaceC1724I f45017i;

    /* renamed from: m */
    public boolean f45021m;

    /* renamed from: n */
    public boolean f45022n;

    /* renamed from: q */
    public int f45025q;

    /* renamed from: r */
    public boolean f45026r;

    /* renamed from: t */
    public int f45028t;

    /* renamed from: v */
    public InterfaceC1724I f45030v;

    /* renamed from: w */
    public long f45031w;

    /* renamed from: b */
    public final C1726K f45010b = new C1726K(7, new byte[7]);

    /* renamed from: c */
    public final C5642y f45011c = new C5642y(Arrays.copyOf(f45008x, 10));

    /* renamed from: o */
    public int f45023o = -1;

    /* renamed from: p */
    public int f45024p = -1;

    /* renamed from: s */
    public long f45027s = -9223372036854775807L;

    /* renamed from: u */
    public long f45029u = -9223372036854775807L;

    /* renamed from: j */
    public int f45018j = 0;

    /* renamed from: k */
    public int f45019k = 0;

    /* renamed from: l */
    public int f45020l = 256;

    public C10591e(int i8, String str, String str2, boolean z8) {
        this.f45009a = z8;
        this.f45012d = str;
        this.f45013e = i8;
        this.f45014f = str2;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        this.f45029u = -9223372036854775807L;
        this.f45022n = false;
        this.f45018j = 0;
        this.f45019k = 0;
        this.f45020l = 256;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    public final void mo17109c(C5642y c5642y) {
        int i8;
        byte b8;
        int i9;
        int i10 = 2;
        int i11 = -1;
        boolean z8 = 1;
        this.f45016h.getClass();
        String str = AbstractC5617G.f22445a;
        while (c5642y.m9410a() > 0) {
            int i12 = this.f45018j;
            C1726K c1726k = this.f45010b;
            int i13 = 4;
            int i14 = 0;
            C5642y c5642y2 = this.f45011c;
            if (i12 == 0) {
                byte[] bArr = c5642y.f22535a;
                int i15 = c5642y.f22536b;
                int i16 = c5642y.f22537c;
                int i17 = z8;
                while (true) {
                    if (i15 >= i16) {
                        c5642y.m9408N(i15);
                        break;
                    }
                    i8 = i15 + 1;
                    b8 = bArr[i15];
                    int i18 = b8 & 255;
                    if (this.f45020l == 512 && ((65280 | (((byte) i18) & 255)) & 65526) == 65520) {
                        if (!this.f45022n) {
                            int i19 = i15 - 1;
                            c5642y.m9408N(i15);
                            byte[] bArr2 = c1726k.f6136b;
                            if (c5642y.m9410a() >= i17) {
                                c5642y.m9418l(bArr2, i14, i17);
                                c1726k.m3784q(i13);
                                int m3776i = c1726k.m3776i(i17);
                                int i20 = this.f45023o;
                                if (i20 == -1 || m3776i == i20) {
                                    if (this.f45024p != -1) {
                                        byte[] bArr3 = c1726k.f6136b;
                                        if (c5642y.m9410a() < i17) {
                                            break;
                                        }
                                        c5642y.m9418l(bArr3, i14, i17);
                                        c1726k.m3784q(2);
                                        i9 = 4;
                                        if (c1726k.m3776i(4) == this.f45024p) {
                                            c5642y.m9408N(i8);
                                        }
                                    } else {
                                        i9 = 4;
                                    }
                                    byte[] bArr4 = c1726k.f6136b;
                                    if (c5642y.m9410a() >= i9) {
                                        c5642y.m9418l(bArr4, i14, i9);
                                        c1726k.m3784q(14);
                                        int m3776i2 = c1726k.m3776i(13);
                                        if (m3776i2 >= 7) {
                                            byte[] bArr5 = c5642y.f22535a;
                                            int i21 = c5642y.f22537c;
                                            int i22 = i19 + m3776i2;
                                            if (i22 < i21) {
                                                byte b9 = bArr5[i22];
                                                if (b9 != -1) {
                                                    if (b9 == 73) {
                                                        int i23 = i22 + 1;
                                                        if (i23 != i21) {
                                                            if (bArr5[i23] == 68) {
                                                                int i24 = i22 + 2;
                                                                if (i24 != i21) {
                                                                    if (bArr5[i24] == 51) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i25 = i22 + 1;
                                                    if (i25 != i21) {
                                                        byte b10 = bArr5[i25];
                                                        if (((65280 | (b10 & 255)) & 65526) == 65520 && ((b10 & 8) >> 3) == m3776i) {
                                                            break;
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                        } else {
                            break;
                        }
                    }
                    int i26 = this.f45020l;
                    int i27 = i26 | i18;
                    if (i27 == 329) {
                        this.f45020l = 768;
                    } else if (i27 == 511) {
                        this.f45020l = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    } else if (i27 == 836) {
                        this.f45020l = 1024;
                    } else {
                        if (i27 == 1075) {
                            this.f45018j = 2;
                            this.f45019k = 3;
                            this.f45028t = 0;
                            c5642y2.m9408N(0);
                            c5642y.m9408N(i8);
                            break;
                        }
                        if (i26 != 256) {
                            this.f45020l = 256;
                            i17 = 1;
                            i13 = 4;
                            i14 = 0;
                        }
                    }
                    i15 = i8;
                    i17 = 1;
                    i13 = 4;
                    i14 = 0;
                }
                this.f45025q = (b8 & 8) >> 3;
                this.f45021m = (b8 & 1) == 0;
                if (this.f45022n) {
                    this.f45018j = 3;
                    this.f45019k = 0;
                } else {
                    this.f45018j = 1;
                    this.f45019k = 0;
                }
                c5642y.m9408N(i8);
                i10 = 2;
                i11 = -1;
                z8 = 1;
            } else if (i12 != z8) {
                if (i12 == i10) {
                    byte[] bArr6 = c5642y2.f22535a;
                    int min = Math.min(c5642y.m9410a(), 10 - this.f45019k);
                    c5642y.m9418l(bArr6, this.f45019k, min);
                    int i28 = this.f45019k + min;
                    this.f45019k = i28;
                    if (i28 == 10) {
                        this.f45017i.mo296d(10, c5642y2);
                        c5642y2.m9408N(6);
                        InterfaceC1724I interfaceC1724I = this.f45017i;
                        int m9395A = c5642y2.m9395A() + 10;
                        this.f45018j = 4;
                        this.f45019k = 10;
                        this.f45030v = interfaceC1724I;
                        this.f45031w = 0L;
                        this.f45028t = m9395A;
                    }
                } else if (i12 == 3) {
                    int i29 = this.f45021m ? 7 : 5;
                    byte[] bArr7 = c1726k.f6136b;
                    int min2 = Math.min(c5642y.m9410a(), i29 - this.f45019k);
                    c5642y.m9418l(bArr7, this.f45019k, min2);
                    int i30 = this.f45019k + min2;
                    this.f45019k = i30;
                    if (i30 == i29) {
                        c1726k.m3784q(0);
                        if (this.f45026r) {
                            c1726k.m3787t(10);
                        } else {
                            int m3776i3 = c1726k.m3776i(i10) + (z8 ? 1 : 0);
                            if (m3776i3 != i10) {
                                AbstractC5622e.m9364k("AdtsReader", "Detected audio object type: " + m3776i3 + ", but assuming AAC LC.");
                                m3776i3 = 2;
                            }
                            c1726k.m3787t(5);
                            byte[] m3792b = AbstractC1730b.m3792b(m3776i3, this.f45024p, c1726k.m3776i(3));
                            C1729a m3808r = AbstractC1730b.m3808r(new C1726K(i10, m3792b), false);
                            C4709r c4709r = new C4709r();
                            c4709r.f18468a = this.f45015g;
                            c4709r.f18479l = AbstractC4668T.m7742q(this.f45014f);
                            c4709r.f18480m = AbstractC4668T.m7742q("audio/mp4a-latm");
                            c4709r.f18477j = m3808r.f6144a;
                            c4709r.f18458E = m3808r.f6146c;
                            c4709r.f18459F = m3808r.f6145b;
                            c4709r.f18483p = Collections.singletonList(m3792b);
                            c4709r.f18471d = this.f45012d;
                            c4709r.f18473f = this.f45013e;
                            C4711s c4711s = new C4711s(c4709r);
                            this.f45027s = 1024000000 / c4711s.f18541G;
                            this.f45016h.mo298f(c4711s);
                            this.f45026r = z8;
                        }
                        c1726k.m3787t(4);
                        int m3776i4 = c1726k.m3776i(13);
                        int i31 = m3776i4 - 7;
                        if (this.f45021m) {
                            i31 = m3776i4 - 9;
                        }
                        InterfaceC1724I interfaceC1724I2 = this.f45016h;
                        long j8 = this.f45027s;
                        this.f45018j = 4;
                        this.f45019k = 0;
                        this.f45030v = interfaceC1724I2;
                        this.f45031w = j8;
                        this.f45028t = i31;
                    }
                } else {
                    if (i12 != 4) {
                        throw new IllegalStateException();
                    }
                    int min3 = Math.min(c5642y.m9410a(), this.f45028t - this.f45019k);
                    this.f45030v.mo296d(min3, c5642y);
                    int i32 = this.f45019k + min3;
                    this.f45019k = i32;
                    if (i32 == this.f45028t) {
                        AbstractC3489c.m6426F(this.f45029u != -9223372036854775807L);
                        this.f45030v.mo294b(this.f45029u, 1, this.f45028t, 0, null);
                        this.f45029u += this.f45031w;
                        this.f45018j = 0;
                        this.f45019k = 0;
                        this.f45020l = 256;
                    }
                }
            } else if (c5642y.m9410a() != 0) {
                c1726k.f6136b[0] = c5642y.f22535a[c5642y.f22536b];
                c1726k.m3784q(i10);
                int m3776i5 = c1726k.m3776i(4);
                int i33 = this.f45024p;
                if (i33 == i11 || m3776i5 == i33) {
                    if (!this.f45022n) {
                        this.f45022n = z8;
                        this.f45023o = this.f45025q;
                        this.f45024p = m3776i5;
                    }
                    this.f45018j = 3;
                    this.f45019k = 0;
                } else {
                    this.f45022n = false;
                    this.f45018j = 0;
                    this.f45019k = 0;
                    this.f45020l = 256;
                }
            }
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        this.f45029u = j8;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        c10585f.m17104a();
        c10585f.m17105b();
        this.f45015g = c10585f.f44977e;
        c10585f.m17105b();
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(c10585f.f44976d, 1);
        this.f45016h = mo233B;
        this.f45030v = mo233B;
        if (!this.f45009a) {
            this.f45017i = new C1742n();
            return;
        }
        c10585f.m17104a();
        c10585f.m17105b();
        InterfaceC1724I mo233B2 = interfaceC1745q.mo233B(c10585f.f44976d, 5);
        this.f45017i = mo233B2;
        C4709r c4709r = new C4709r();
        c10585f.m17105b();
        c4709r.f18468a = c10585f.f44977e;
        c4709r.f18479l = AbstractC4668T.m7742q(this.f45014f);
        c4709r.f18480m = AbstractC4668T.m7742q("application/id3");
        AbstractC7166j.m12523q(c4709r, mo233B2);
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
    }
}
