package p362p3;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p072I2.C1729a;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4670V;
import p172U1.C4689h;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p241b7.AbstractC6437i;
import p301i6.C8315N;
import p411v3.C11478N;
import p411v3.C11480P;

/* renamed from: p3.f */
/* loaded from: classes3.dex */
public final class C10592f implements InterfaceC10594h {

    /* renamed from: a */
    public long f45032a;

    /* renamed from: c */
    public int f45034c;

    /* renamed from: e */
    public int f45036e;

    /* renamed from: f */
    public String f45037f;

    /* renamed from: h */
    public int f45039h;

    /* renamed from: i */
    public int f45040i;

    /* renamed from: j */
    public int f45041j;

    /* renamed from: l */
    public String f45043l;

    /* renamed from: n */
    public Object f45045n;

    /* renamed from: p */
    public Object f45047p;

    /* renamed from: q */
    public Object f45048q;

    /* renamed from: d */
    public int f45035d = 0;

    /* renamed from: b */
    public long f45033b = -9223372036854775807L;

    /* renamed from: o */
    public Object f45046o = new AtomicInteger();

    /* renamed from: k */
    public int f45042k = -1;

    /* renamed from: m */
    public int f45044m = -1;

    /* renamed from: g */
    public String f45038g = "video/mp2t";

    public C10592f(int i8, int i9, String str) {
        this.f45045n = new C5642y(new byte[i9]);
        this.f45037f = str;
        this.f45034c = i8;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public void mo17108a() {
        this.f45035d = 0;
        this.f45036e = 0;
        this.f45039h = 0;
        this.f45033b = -9223372036854775807L;
        ((AtomicInteger) this.f45046o).set(0);
    }

    /* renamed from: b */
    public C11480P m17113b() {
        return new C11480P(((C8315N) this.f45045n).m13918i(), this.f45032a, this.f45033b, this.f45034c, this.f45035d, this.f45036e, this.f45037f, this.f45038g, this.f45039h, (C4689h) this.f45046o, this.f45040i, this.f45041j, this.f45042k, this.f45043l, (String) this.f45047p, this.f45044m, (C11478N) this.f45048q);
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    public void mo17109c(C5642y c5642y) {
        int i8;
        boolean z8;
        int i9;
        byte b8;
        int i10;
        byte b9;
        int i11;
        byte b10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j8;
        int i18;
        long j9;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23 = 4;
        AbstractC3489c.m6427G((InterfaceC1724I) this.f45047p);
        while (c5642y.m9410a() > 0) {
            int i24 = this.f45035d;
            C5642y c5642y2 = (C5642y) this.f45045n;
            switch (i24) {
                case 0:
                    while (true) {
                        if (c5642y.m9410a() <= 0) {
                            break;
                        } else {
                            int i25 = this.f45039h << 8;
                            this.f45039h = i25;
                            int m9396B = i25 | c5642y.m9396B();
                            this.f45039h = m9396B;
                            int i26 = (m9396B == 2147385345 || m9396B == -25230976 || m9396B == 536864768 || m9396B == -14745368) ? 1 : (m9396B == 1683496997 || m9396B == 622876772) ? 2 : (m9396B == 1078008818 || m9396B == -233094848) ? 3 : (m9396B == 1908687592 || m9396B == -398277519) ? 4 : 0;
                            this.f45041j = i26;
                            if (i26 != 0) {
                                byte[] bArr = c5642y2.f22535a;
                                bArr[0] = (byte) ((m9396B >> 24) & 255);
                                bArr[1] = (byte) ((m9396B >> 16) & 255);
                                bArr[2] = (byte) ((m9396B >> 8) & 255);
                                bArr[3] = (byte) (m9396B & 255);
                                this.f45036e = 4;
                                this.f45039h = 0;
                                if (i26 != 3 && i26 != 4) {
                                    if (i26 == 1) {
                                        this.f45035d = 1;
                                        break;
                                    } else {
                                        this.f45035d = 2;
                                        break;
                                    }
                                } else {
                                    this.f45035d = 4;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 1:
                    if (!m17114g(c5642y, c5642y2.f22535a, 18)) {
                        break;
                    } else {
                        byte[] bArr2 = c5642y2.f22535a;
                        if (((C4711s) this.f45048q) == null) {
                            String str = this.f45043l;
                            C1726K m3802l = AbstractC1730b.m3802l(bArr2);
                            m3802l.m3787t(60);
                            int i27 = AbstractC1730b.f6156j[m3802l.m3776i(6)];
                            int i28 = AbstractC1730b.f6157k[m3802l.m3776i(4)];
                            int m3776i = m3802l.m3776i(5);
                            int i29 = m3776i >= 29 ? -1 : (AbstractC1730b.f6158l[m3776i] * 1000) / 2;
                            m3802l.m3787t(10);
                            int i30 = i27 + (m3802l.m3776i(2) > 0 ? 1 : 0);
                            C4709r c4709r = new C4709r();
                            c4709r.f18468a = str;
                            c4709r.f18479l = AbstractC4668T.m7742q(this.f45038g);
                            c4709r.f18480m = AbstractC4668T.m7742q("audio/vnd.dts");
                            c4709r.f18475h = i29;
                            c4709r.f18458E = i30;
                            c4709r.f18459F = i28;
                            c4709r.f18484q = null;
                            c4709r.f18471d = this.f45037f;
                            c4709r.f18473f = this.f45034c;
                            C4711s c4711s = new C4711s(c4709r);
                            this.f45048q = c4711s;
                            ((InterfaceC1724I) this.f45047p).mo298f(c4711s);
                        }
                        byte b11 = bArr2[0];
                        if (b11 != -2) {
                            if (b11 == -1) {
                                i11 = ((bArr2[7] & 3) << 12) | ((bArr2[6] & 255) << 4);
                                b10 = bArr2[9];
                            } else if (b11 != 31) {
                                i8 = (((bArr2[5] & 3) << 12) | ((bArr2[6] & 255) << 4) | ((bArr2[7] & 240) >> 4)) + 1;
                                z8 = false;
                            } else {
                                i11 = ((bArr2[6] & 3) << 12) | ((bArr2[7] & 255) << 4);
                                b10 = bArr2[8];
                            }
                            i8 = (i11 | ((b10 & 60) >> 2)) + 1;
                            z8 = true;
                        } else {
                            i8 = (((bArr2[4] & 3) << 12) | ((bArr2[7] & 255) << 4) | ((bArr2[6] & 240) >> 4)) + 1;
                            z8 = false;
                        }
                        if (z8) {
                            i8 = (i8 * 16) / 14;
                        }
                        this.f45040i = i8;
                        if (b11 != -2) {
                            if (b11 == -1) {
                                i9 = (bArr2[4] & 7) << 4;
                                b9 = bArr2[7];
                            } else if (b11 != 31) {
                                i9 = (bArr2[4] & 1) << 6;
                                b8 = bArr2[5];
                            } else {
                                i9 = (bArr2[5] & 7) << 4;
                                b9 = bArr2[6];
                            }
                            i10 = b9 & 60;
                            this.f45032a = AbstractC6437i.m11050z(AbstractC5617G.m9289d0(((C4711s) this.f45048q).f18541G, (((i10 >> 2) | i9) + 1) * 32));
                            c5642y2.m9408N(0);
                            ((InterfaceC1724I) this.f45047p).mo296d(18, c5642y2);
                            this.f45035d = 6;
                            break;
                        } else {
                            i9 = (bArr2[5] & 1) << 6;
                            b8 = bArr2[4];
                        }
                        i10 = b8 & 252;
                        this.f45032a = AbstractC6437i.m11050z(AbstractC5617G.m9289d0(((C4711s) this.f45048q).f18541G, (((i10 >> 2) | i9) + 1) * 32));
                        c5642y2.m9408N(0);
                        ((InterfaceC1724I) this.f45047p).mo296d(18, c5642y2);
                        this.f45035d = 6;
                    }
                case 2:
                    if (m17114g(c5642y, c5642y2.f22535a, 7)) {
                        C1726K m3802l2 = AbstractC1730b.m3802l(c5642y2.f22535a);
                        m3802l2.m3787t(42);
                        this.f45042k = m3802l2.m3776i(m3802l2.m3775h() ? 12 : 8) + 1;
                        this.f45035d = 3;
                        break;
                    }
                    break;
                case 3:
                    if (m17114g(c5642y, c5642y2.f22535a, this.f45042k)) {
                        C1726K m3802l3 = AbstractC1730b.m3802l(c5642y2.f22535a);
                        m3802l3.m3787t(40);
                        int m3776i2 = m3802l3.m3776i(2);
                        if (m3802l3.m3775h()) {
                            i12 = 20;
                            i13 = 12;
                        } else {
                            i12 = 16;
                            i13 = 8;
                        }
                        m3802l3.m3787t(i13);
                        int m3776i3 = m3802l3.m3776i(i12) + 1;
                        boolean m3775h = m3802l3.m3775h();
                        if (m3775h) {
                            i14 = m3802l3.m3776i(2);
                            i15 = (m3802l3.m3776i(3) + 1) * Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                            if (m3802l3.m3775h()) {
                                m3802l3.m3787t(36);
                            }
                            int m3776i4 = m3802l3.m3776i(3) + 1;
                            int m3776i5 = m3802l3.m3776i(3) + 1;
                            if (m3776i4 != 1 || m3776i5 != 1) {
                                throw C4670V.m7745c("Multiple audio presentations or assets not supported");
                            }
                            int i31 = m3776i2 + 1;
                            int m3776i6 = m3802l3.m3776i(i31);
                            for (int i32 = 0; i32 < i31; i32++) {
                                if (((m3776i6 >> i32) & 1) == 1) {
                                    m3802l3.m3787t(8);
                                }
                            }
                            if (m3802l3.m3775h()) {
                                m3802l3.m3787t(2);
                                int m3776i7 = (m3802l3.m3776i(2) + 1) << 2;
                                int m3776i8 = m3802l3.m3776i(2) + 1;
                                for (int i33 = 0; i33 < m3776i8; i33++) {
                                    m3802l3.m3787t(m3776i7);
                                }
                            }
                        } else {
                            i14 = -1;
                            i15 = 0;
                        }
                        m3802l3.m3787t(i12);
                        m3802l3.m3787t(12);
                        if (m3775h) {
                            if (m3802l3.m3775h()) {
                                m3802l3.m3787t(4);
                            }
                            if (m3802l3.m3775h()) {
                                m3802l3.m3787t(24);
                            }
                            if (m3802l3.m3775h()) {
                                m3802l3.m3788u(m3802l3.m3776i(10) + 1);
                            }
                            m3802l3.m3787t(5);
                            int i34 = AbstractC1730b.f6159m[m3802l3.m3776i(4)];
                            i16 = m3802l3.m3776i(8) + 1;
                            i17 = i34;
                        } else {
                            i16 = -1;
                            i17 = -2147483647;
                        }
                        if (m3775h) {
                            if (i14 == 0) {
                                i18 = 32000;
                            } else if (i14 == 1) {
                                i18 = 44100;
                            } else {
                                if (i14 != 2) {
                                    throw C4670V.m7743a(null, "Unsupported reference clock code in DTS HD header: " + i14);
                                }
                                i18 = 48000;
                            }
                            String str2 = AbstractC5617G.f22445a;
                            j8 = AbstractC5617G.m9293f0(i15, 1000000L, i18, RoundingMode.DOWN);
                        } else {
                            j8 = -9223372036854775807L;
                        }
                        m17116i(new C1729a("audio/vnd.dts.hd;profile=lbr", i16, i17, m3776i3, j8));
                        this.f45040i = m3776i3;
                        this.f45032a = j8 == -9223372036854775807L ? 0L : j8;
                        c5642y2.m9408N(0);
                        ((InterfaceC1724I) this.f45047p).mo296d(this.f45042k, c5642y2);
                        this.f45035d = 6;
                        break;
                    }
                    break;
                case 4:
                    if (m17114g(c5642y, c5642y2.f22535a, 6)) {
                        C1726K m3802l4 = AbstractC1730b.m3802l(c5642y2.f22535a);
                        m3802l4.m3787t(32);
                        int m3811u = AbstractC1730b.m3811u(m3802l4, AbstractC1730b.f6164r) + 1;
                        this.f45044m = m3811u;
                        int i35 = this.f45036e;
                        if (i35 > m3811u) {
                            int i36 = i35 - m3811u;
                            this.f45036e = i35 - i36;
                            c5642y.m9408N(c5642y.f22536b - i36);
                        }
                        this.f45035d = 5;
                        break;
                    }
                    break;
                case 5:
                    if (m17114g(c5642y, c5642y2.f22535a, this.f45044m)) {
                        byte[] bArr3 = c5642y2.f22535a;
                        AtomicInteger atomicInteger = (AtomicInteger) this.f45046o;
                        C1726K m3802l5 = AbstractC1730b.m3802l(bArr3);
                        int i37 = m3802l5.m3776i(32) == 1078008818 ? 1 : 0;
                        int m3811u2 = AbstractC1730b.m3811u(m3802l5, AbstractC1730b.f6160n);
                        int i38 = m3811u2 + 1;
                        if (i37 == 0) {
                            j9 = -9223372036854775807L;
                            i19 = -2147483647;
                        } else {
                            if (!m3802l5.m3775h()) {
                                throw C4670V.m7745c("Only supports full channel mask-based audio presentation");
                            }
                            int i39 = m3811u2 - 1;
                            int i40 = ((bArr3[i39] << 8) & 65535) | (bArr3[m3811u2] & 255);
                            String str3 = AbstractC5617G.f22445a;
                            int i41 = 65535;
                            for (int i42 = 0; i42 < i39; i42++) {
                                byte b12 = bArr3[i42];
                                int[] iArr = AbstractC5617G.f22456l;
                                int i43 = (iArr[(((b12 & 255) >> 4) ^ ((i41 >> 12) & 255)) & 255] ^ ((i41 << 4) & 65535)) & 65535;
                                i41 = (((i43 << 4) & 65535) ^ iArr[((b12 & 15) ^ ((i43 >> 12) & 255)) & 255]) & 65535;
                            }
                            if (i40 != i41) {
                                throw C4670V.m7743a(null, "CRC check failed");
                            }
                            int m3776i9 = m3802l5.m3776i(2);
                            if (m3776i9 != 0) {
                                if (m3776i9 == 1) {
                                    i21 = 480;
                                } else {
                                    if (m3776i9 != 2) {
                                        throw C4670V.m7743a(null, "Unsupported base duration index in DTS UHD header: " + m3776i9);
                                    }
                                    i21 = 384;
                                }
                                i20 = 3;
                            } else {
                                i20 = 3;
                                i21 = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                            }
                            int m3776i10 = (m3802l5.m3776i(i20) + 1) * i21;
                            int m3776i11 = m3802l5.m3776i(2);
                            if (m3776i11 == 0) {
                                i22 = 32000;
                            } else if (m3776i11 == 1) {
                                i22 = 44100;
                            } else {
                                if (m3776i11 != 2) {
                                    throw C4670V.m7743a(null, "Unsupported clock rate index in DTS UHD header: " + m3776i11);
                                }
                                i22 = 48000;
                            }
                            if (m3802l5.m3775h()) {
                                m3802l5.m3787t(36);
                            }
                            i19 = i22 * (1 << m3802l5.m3776i(2));
                            j9 = AbstractC5617G.m9293f0(m3776i10, 1000000L, i22, RoundingMode.DOWN);
                        }
                        int i44 = 0;
                        for (int i45 = 0; i45 < i37; i45++) {
                            i44 += AbstractC1730b.m3811u(m3802l5, AbstractC1730b.f6161o);
                        }
                        if (i37 != 0) {
                            atomicInteger.set(AbstractC1730b.m3811u(m3802l5, AbstractC1730b.f6162p));
                        }
                        int m3811u3 = i44 + (atomicInteger.get() != 0 ? AbstractC1730b.m3811u(m3802l5, AbstractC1730b.f6163q) : 0) + i38;
                        C1729a c1729a = new C1729a("audio/vnd.dts.uhd;profile=p2", 2, i19, m3811u3, j9);
                        if (this.f45041j == 3) {
                            m17116i(c1729a);
                        }
                        this.f45040i = m3811u3;
                        this.f45032a = j9 == -9223372036854775807L ? 0L : j9;
                        c5642y2.m9408N(0);
                        ((InterfaceC1724I) this.f45047p).mo296d(this.f45044m, c5642y2);
                        this.f45035d = 6;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    int min = Math.min(c5642y.m9410a(), this.f45040i - this.f45036e);
                    ((InterfaceC1724I) this.f45047p).mo296d(min, c5642y);
                    int i46 = this.f45036e + min;
                    this.f45036e = i46;
                    if (i46 == this.f45040i) {
                        AbstractC3489c.m6426F(this.f45033b != -9223372036854775807L);
                        ((InterfaceC1724I) this.f45047p).mo294b(this.f45033b, this.f45041j == i23 ? 0 : 1, this.f45040i, 0, null);
                        this.f45033b += this.f45032a;
                        this.f45035d = 0;
                    } else {
                        continue;
                    }
                default:
                    throw new IllegalStateException();
            }
            i23 = 4;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public void mo17111e(int i8, long j8) {
        this.f45033b = j8;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        c10585f.m17104a();
        c10585f.m17105b();
        this.f45043l = c10585f.f44977e;
        c10585f.m17105b();
        this.f45047p = interfaceC1745q.mo233B(c10585f.f44976d, 1);
    }

    /* renamed from: g */
    public boolean m17114g(C5642y c5642y, byte[] bArr, int i8) {
        int min = Math.min(c5642y.m9410a(), i8 - this.f45036e);
        c5642y.m9418l(bArr, this.f45036e, min);
        int i9 = this.f45036e + min;
        this.f45036e = i9;
        return i9 == i8;
    }

    /* renamed from: h */
    public void m17115h() {
        this.f45045n = new C8315N(4);
        this.f45032a = -9223372036854775807L;
        this.f45033b = -1L;
        this.f45034c = -2147483647;
        this.f45035d = -1;
        this.f45036e = -2147483647;
        this.f45037f = null;
        this.f45039h = -2147483647;
        this.f45046o = null;
        this.f45040i = -1;
        this.f45041j = -1;
        this.f45042k = 0;
        this.f45043l = null;
        this.f45044m = 0;
        this.f45048q = null;
    }

    /* renamed from: i */
    public void m17116i(C1729a c1729a) {
        int i8;
        int i9 = c1729a.f6145b;
        if (i9 == -2147483647 || (i8 = c1729a.f6146c) == -1) {
            return;
        }
        C4711s c4711s = (C4711s) this.f45048q;
        String str = c1729a.f6144a;
        if (c4711s != null && i8 == c4711s.f18540F && i9 == c4711s.f18541G && str.equals(c4711s.f18564n)) {
            return;
        }
        C4711s c4711s2 = (C4711s) this.f45048q;
        C4709r c4709r = c4711s2 == null ? new C4709r() : c4711s2.m7810a();
        c4709r.f18468a = this.f45043l;
        c4709r.f18479l = AbstractC4668T.m7742q(this.f45038g);
        c4709r.f18480m = AbstractC4668T.m7742q(str);
        c4709r.f18458E = i8;
        c4709r.f18459F = i9;
        c4709r.f18471d = this.f45037f;
        c4709r.f18473f = this.f45034c;
        C4711s c4711s3 = new C4711s(c4709r);
        this.f45048q = c4711s3;
        ((InterfaceC1724I) this.f45047p).mo298f(c4711s3);
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public void mo17110d(boolean z8) {
    }
}
