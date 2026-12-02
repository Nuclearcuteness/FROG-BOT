package p362p3;

import com.google.android.gms.internal.cast.AbstractC6581D;
import org.chromium.net.UrlRequest;
import p072I2.C1726K;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4670V;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p244c1.AbstractC6456k;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p442z0.AbstractC12295c;

/* renamed from: p3.u */
/* loaded from: classes3.dex */
public final class C10607u implements InterfaceC10594h {

    /* renamed from: e */
    public String f45222e;

    /* renamed from: f */
    public InterfaceC1724I f45223f;

    /* renamed from: i */
    public boolean f45226i;

    /* renamed from: k */
    public int f45228k;

    /* renamed from: l */
    public int f45229l;

    /* renamed from: n */
    public int f45231n;

    /* renamed from: o */
    public int f45232o;

    /* renamed from: s */
    public int f45236s;

    /* renamed from: u */
    public boolean f45238u;

    /* renamed from: d */
    public int f45221d = 0;

    /* renamed from: a */
    public final C5642y f45218a = new C5642y(2, new byte[15]);

    /* renamed from: b */
    public final C1726K f45219b = new C1726K();

    /* renamed from: c */
    public final C5642y f45220c = new C5642y();

    /* renamed from: p */
    public final C10608v f45233p = new C10608v();

    /* renamed from: q */
    public int f45234q = -2147483647;

    /* renamed from: r */
    public int f45235r = -1;

    /* renamed from: t */
    public long f45237t = -1;

    /* renamed from: j */
    public boolean f45227j = true;

    /* renamed from: m */
    public boolean f45230m = true;

    /* renamed from: g */
    public double f45224g = -9.223372036854776E18d;

    /* renamed from: h */
    public double f45225h = -9.223372036854776E18d;

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        this.f45221d = 0;
        this.f45229l = 0;
        this.f45218a.m9405K(2);
        this.f45231n = 0;
        this.f45232o = 0;
        this.f45234q = -2147483647;
        this.f45235r = -1;
        this.f45236s = 0;
        this.f45237t = -1L;
        this.f45238u = false;
        this.f45226i = false;
        this.f45230m = true;
        this.f45227j = true;
        this.f45224g = -9.223372036854776E18d;
        this.f45225h = -9.223372036854776E18d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0426  */
    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo17109c(C5642y c5642y) {
        C10608v c10608v;
        long j8;
        boolean z8;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        char c6;
        byte[] bArr;
        long j9;
        long j10;
        int i13;
        int i14 = 4;
        int i15 = 1;
        AbstractC3489c.m6427G(this.f45223f);
        while (c5642y.m9410a() > 0) {
            int i16 = this.f45221d;
            if (i16 != 0) {
                C10608v c10608v2 = this.f45233p;
                C5642y c5642y2 = this.f45220c;
                if (i16 == i15) {
                    int m9410a = c5642y.m9410a();
                    C5642y c5642y3 = this.f45218a;
                    int min = Math.min(m9410a, c5642y3.m9410a());
                    c5642y.m9418l(c5642y3.f22535a, c5642y3.f22536b, min);
                    c5642y3.m9409O(min);
                    if (c5642y3.m9410a() == 0) {
                        int i17 = c5642y3.f22537c;
                        byte[] bArr2 = c5642y3.f22535a;
                        C1726K c1726k = this.f45219b;
                        c1726k.m3782o(i17, bArr2);
                        c1726k.m3773f();
                        int m11135r = AbstractC6456k.m11135r(c1726k, 3, 8, 8);
                        c10608v2.f45240b = m11135r;
                        if (m11135r == -1) {
                            c10608v = c10608v2;
                        } else {
                            AbstractC3489c.m6489z(Math.max(Math.max(2, 8), 32) <= 63);
                            c10608v = c10608v2;
                            AbstractC6581D.m11789n(AbstractC6581D.m11789n(3L, 255L), 4294967296L);
                            if (c1726k.m3769b() >= 2) {
                                long m3778k = c1726k.m3778k(2);
                                if (m3778k == 3) {
                                    if (c1726k.m3769b() >= 8) {
                                        long m3778k2 = c1726k.m3778k(8);
                                        m3778k += m3778k2;
                                        if (m3778k2 == 255) {
                                            if (c1726k.m3769b() >= 32) {
                                                m3778k = c1726k.m3778k(32) + m3778k;
                                            }
                                        }
                                    }
                                }
                                j8 = m3778k;
                                c10608v.f45239a = j8;
                                if (j8 != -1) {
                                    if (j8 > 16) {
                                        throw C4670V.m7745c("Contains sub-stream with an invalid packet label " + c10608v.f45239a);
                                    }
                                    if (j8 == 0) {
                                        int i18 = c10608v.f45240b;
                                        if (i18 == 1) {
                                            throw C4670V.m7743a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                        }
                                        if (i18 == 2) {
                                            throw C4670V.m7743a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                        }
                                        if (i18 == 17) {
                                            throw C4670V.m7743a(null, "AudioTruncation packet with invalid packet label 0");
                                        }
                                    }
                                    int m11135r2 = AbstractC6456k.m11135r(c1726k, 11, 24, 24);
                                    c10608v.f45241c = m11135r2;
                                    if (m11135r2 != -1) {
                                        z8 = true;
                                        if (z8) {
                                            i8 = 0;
                                        } else {
                                            i8 = 0;
                                            this.f45231n = 0;
                                            this.f45232o = c10608v.f45241c + i17 + this.f45232o;
                                        }
                                        if (z8) {
                                            int i19 = c5642y3.f22537c;
                                            if (i19 < 15) {
                                                c5642y3.m9407M(i19 + 1);
                                                this.f45230m = false;
                                            }
                                        } else {
                                            c5642y3.m9408N(i8);
                                            this.f45223f.mo296d(c5642y3.f22537c, c5642y3);
                                            c5642y3.m9405K(2);
                                            c5642y2.m9405K(c10608v.f45241c);
                                            this.f45230m = true;
                                            this.f45221d = 2;
                                        }
                                    }
                                }
                            }
                            j8 = -1;
                            c10608v.f45239a = j8;
                            if (j8 != -1) {
                            }
                        }
                        z8 = false;
                        if (z8) {
                        }
                        if (z8) {
                        }
                    } else {
                        this.f45230m = false;
                    }
                } else {
                    if (i16 != 2) {
                        throw new IllegalStateException();
                    }
                    int i20 = c10608v2.f45240b;
                    if (i20 == i15 || i20 == 17) {
                        int i21 = c5642y.f22536b;
                        int min2 = Math.min(c5642y.m9410a(), c5642y2.m9410a());
                        c5642y.m9418l(c5642y2.f22535a, c5642y2.f22536b, min2);
                        c5642y2.m9409O(min2);
                        c5642y.m9408N(i21);
                    }
                    int min3 = Math.min(c5642y.m9410a(), c10608v2.f45241c - this.f45231n);
                    this.f45223f.mo296d(min3, c5642y);
                    int i22 = this.f45231n + min3;
                    this.f45231n = i22;
                    if (i22 != c10608v2.f45241c) {
                        continue;
                    } else {
                        int i23 = c10608v2.f45240b;
                        if (i23 == i15) {
                            byte[] bArr3 = c5642y2.f22535a;
                            C1726K c1726k2 = new C1726K(bArr3.length, bArr3);
                            int m3776i = c1726k2.m3776i(8);
                            int m3776i2 = c1726k2.m3776i(5);
                            if (m3776i2 != 31) {
                                switch (m3776i2) {
                                    case 0:
                                        i11 = 96000;
                                        break;
                                    case 1:
                                        i11 = 88200;
                                        break;
                                    case 2:
                                        i11 = 64000;
                                        break;
                                    case 3:
                                        i11 = 48000;
                                        break;
                                    case 4:
                                        i11 = 44100;
                                        break;
                                    case 5:
                                        i11 = 32000;
                                        break;
                                    case 6:
                                        i11 = 24000;
                                        break;
                                    case 7:
                                        i11 = 22050;
                                        break;
                                    case 8:
                                        i11 = 16000;
                                        break;
                                    case 9:
                                        i11 = 12000;
                                        break;
                                    case 10:
                                        i11 = 11025;
                                        break;
                                    case 11:
                                        i11 = 8000;
                                        break;
                                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                        i11 = 7350;
                                        break;
                                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                    default:
                                        throw C4670V.m7745c("Unsupported sampling rate index " + m3776i2);
                                    case AbstractC12295c.f51960e /* 15 */:
                                        i11 = 57600;
                                        break;
                                    case 16:
                                        i11 = 51200;
                                        break;
                                    case 17:
                                        i11 = 40000;
                                        break;
                                    case 18:
                                        i11 = 38400;
                                        break;
                                    case 19:
                                        i11 = 34150;
                                        break;
                                    case 20:
                                        i11 = 28800;
                                        break;
                                    case 21:
                                        i11 = 25600;
                                        break;
                                    case 22:
                                        i11 = 20000;
                                        break;
                                    case 23:
                                        i11 = 19200;
                                        break;
                                    case 24:
                                        i11 = 17075;
                                        break;
                                    case 25:
                                        i11 = 14400;
                                        break;
                                    case 26:
                                        i11 = 12800;
                                        break;
                                    case 27:
                                        i11 = 9600;
                                        break;
                                }
                            } else {
                                i11 = c1726k2.m3776i(24);
                            }
                            int m3776i3 = c1726k2.m3776i(3);
                            if (m3776i3 == 0) {
                                i12 = 768;
                            } else if (m3776i3 == i15) {
                                i12 = 1024;
                            } else if (m3776i3 == 2 || m3776i3 == 3) {
                                i12 = 2048;
                            } else {
                                if (m3776i3 != i14) {
                                    throw C4670V.m7745c("Unsupported coreSbrFrameLengthIndex " + m3776i3);
                                }
                                i12 = 4096;
                            }
                            if (m3776i3 == 0 || m3776i3 == i15) {
                                c6 = 0;
                            } else if (m3776i3 == 2) {
                                c6 = 2;
                            } else if (m3776i3 == 3) {
                                c6 = 3;
                            } else {
                                if (m3776i3 != i14) {
                                    throw C4670V.m7745c("Unsupported coreSbrFrameLengthIndex " + m3776i3);
                                }
                                c6 = 1;
                            }
                            c1726k2.m3787t(2);
                            AbstractC6456k.m11142z(c1726k2);
                            int m3776i4 = c1726k2.m3776i(5);
                            int i24 = 0;
                            int i25 = 0;
                            while (true) {
                                int i26 = 16;
                                if (i24 < m3776i4 + 1) {
                                    int m3776i5 = c1726k2.m3776i(3);
                                    i25 = AbstractC6456k.m11135r(c1726k2, 5, 8, 16) + 1 + i25;
                                    if ((m3776i5 == 0 || m3776i5 == 2) && c1726k2.m3775h()) {
                                        AbstractC6456k.m11142z(c1726k2);
                                    }
                                    i24++;
                                } else {
                                    int m11135r3 = AbstractC6456k.m11135r(c1726k2, i14, 8, 16) + 1;
                                    c1726k2.m3786s();
                                    int i27 = 0;
                                    while (true) {
                                        double d8 = 2.0d;
                                        if (i27 < m11135r3) {
                                            int m3776i6 = c1726k2.m3776i(2);
                                            if (m3776i6 == 0) {
                                                c1726k2.m3787t(3);
                                                if (c1726k2.m3775h()) {
                                                    c1726k2.m3787t(13);
                                                }
                                                if (c6 > 0) {
                                                    AbstractC6456k.m11141y(c1726k2);
                                                }
                                            } else if (m3776i6 == 1) {
                                                c1726k2.m3787t(3);
                                                boolean m3775h = c1726k2.m3775h();
                                                if (m3775h) {
                                                    c1726k2.m3787t(13);
                                                }
                                                if (m3775h) {
                                                    c1726k2.m3786s();
                                                }
                                                if (c6 > 0) {
                                                    AbstractC6456k.m11141y(c1726k2);
                                                    i13 = c1726k2.m3776i(2);
                                                } else {
                                                    i13 = 0;
                                                }
                                                if (i13 > 0) {
                                                    c1726k2.m3787t(6);
                                                    int m3776i7 = c1726k2.m3776i(2);
                                                    c1726k2.m3787t(i14);
                                                    if (c1726k2.m3775h()) {
                                                        c1726k2.m3787t(5);
                                                    }
                                                    if (i13 == 2 || i13 == 3) {
                                                        c1726k2.m3787t(6);
                                                    }
                                                    if (m3776i7 == 2) {
                                                        c1726k2.m3786s();
                                                    }
                                                }
                                                int floor = ((int) Math.floor(Math.log(i25 - 1) / Math.log(2.0d))) + 1;
                                                int m3776i8 = c1726k2.m3776i(2);
                                                if (m3776i8 > 0 && c1726k2.m3775h()) {
                                                    c1726k2.m3787t(floor);
                                                }
                                                if (c1726k2.m3775h()) {
                                                    c1726k2.m3787t(floor);
                                                }
                                                if (c6 == 0 && m3776i8 == 0) {
                                                    c1726k2.m3786s();
                                                }
                                            } else if (m3776i6 == 3) {
                                                AbstractC6456k.m11135r(c1726k2, i14, 8, i26);
                                                int m11135r4 = AbstractC6456k.m11135r(c1726k2, i14, 8, i26);
                                                if (c1726k2.m3775h()) {
                                                    AbstractC6456k.m11135r(c1726k2, 8, i26, 0);
                                                }
                                                c1726k2.m3786s();
                                                if (m11135r4 > 0) {
                                                    c1726k2.m3787t(m11135r4 * 8);
                                                }
                                            }
                                            i27++;
                                            i14 = 4;
                                            i26 = 16;
                                        } else {
                                            if (c1726k2.m3775h()) {
                                                int i28 = 4;
                                                int m11135r5 = AbstractC6456k.m11135r(c1726k2, 2, 4, 8) + 1;
                                                int i29 = 0;
                                                bArr = null;
                                                while (i29 < m11135r5) {
                                                    int m11135r6 = AbstractC6456k.m11135r(c1726k2, i28, 8, 16);
                                                    int m11135r7 = AbstractC6456k.m11135r(c1726k2, i28, 8, 16);
                                                    if (m11135r6 == 7) {
                                                        int m3776i9 = c1726k2.m3776i(i28) + 1;
                                                        c1726k2.m3787t(i28);
                                                        byte[] bArr4 = new byte[m3776i9];
                                                        for (int i30 = 0; i30 < m3776i9; i30++) {
                                                            bArr4[i30] = (byte) c1726k2.m3776i(8);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        c1726k2.m3787t(m11135r7 * 8);
                                                    }
                                                    i29++;
                                                    i28 = 4;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (i11) {
                                                case 14700:
                                                case 16000:
                                                    d8 = 3.0d;
                                                    this.f45234q = (int) (i11 * d8);
                                                    this.f45235r = (int) (i12 * d8);
                                                    j9 = this.f45237t;
                                                    j10 = c10608v2.f45239a;
                                                    if (j9 != j10) {
                                                        this.f45237t = j10;
                                                        String concat = m3776i != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(m3776i))) : "mhm1";
                                                        C8354n0 m13925u = (bArr == null || bArr.length <= 0) ? null : AbstractC8318Q.m13925u(AbstractC5617G.f22446b, bArr);
                                                        C4709r c4709r = new C4709r();
                                                        c4709r.f18468a = this.f45222e;
                                                        c4709r.f18479l = AbstractC4668T.m7742q("video/mp2t");
                                                        c4709r.f18480m = AbstractC4668T.m7742q("audio/mhm1");
                                                        c4709r.f18459F = this.f45234q;
                                                        c4709r.f18477j = concat;
                                                        c4709r.f18483p = m13925u;
                                                        this.f45223f.mo298f(new C4711s(c4709r));
                                                    }
                                                    this.f45238u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.f45234q = (int) (i11 * d8);
                                                    this.f45235r = (int) (i12 * d8);
                                                    j9 = this.f45237t;
                                                    j10 = c10608v2.f45239a;
                                                    if (j9 != j10) {
                                                    }
                                                    this.f45238u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d8 = 1.5d;
                                                    this.f45234q = (int) (i11 * d8);
                                                    this.f45235r = (int) (i12 * d8);
                                                    j9 = this.f45237t;
                                                    j10 = c10608v2.f45239a;
                                                    if (j9 != j10) {
                                                    }
                                                    this.f45238u = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d8 = 1.0d;
                                                    this.f45234q = (int) (i11 * d8);
                                                    this.f45235r = (int) (i12 * d8);
                                                    j9 = this.f45237t;
                                                    j10 = c10608v2.f45239a;
                                                    if (j9 != j10) {
                                                    }
                                                    this.f45238u = true;
                                                    break;
                                                default:
                                                    throw C4670V.m7745c("Unsupported sampling rate " + i11);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (i23 == 17) {
                            byte[] bArr5 = c5642y2.f22535a;
                            C1726K c1726k3 = new C1726K(bArr5.length, bArr5);
                            if (c1726k3.m3775h()) {
                                c1726k3.m3787t(2);
                                i10 = c1726k3.m3776i(13);
                            } else {
                                i10 = 0;
                            }
                            this.f45236s = i10;
                        } else if (i23 == 2) {
                            if (this.f45238u) {
                                this.f45227j = false;
                                i9 = 1;
                            } else {
                                i9 = 0;
                            }
                            double d9 = ((this.f45235r - this.f45236s) * 1000000.0d) / this.f45234q;
                            long round = Math.round(this.f45224g);
                            if (this.f45226i) {
                                this.f45226i = false;
                                this.f45224g = this.f45225h;
                            } else {
                                this.f45224g += d9;
                            }
                            this.f45223f.mo294b(round, i9, this.f45232o, 0, null);
                            this.f45238u = false;
                            this.f45236s = 0;
                            this.f45232o = 0;
                        }
                        this.f45221d = 1;
                    }
                }
            } else {
                int i31 = this.f45228k;
                if ((i31 & 2) == 0) {
                    c5642y.m9408N(c5642y.f22537c);
                } else {
                    if ((i31 & 4) == 0) {
                        while (c5642y.m9410a() > 0) {
                            int i32 = this.f45229l << 8;
                            this.f45229l = i32;
                            int m9396B = i32 | c5642y.m9396B();
                            this.f45229l = m9396B;
                            if ((m9396B & 16777215) == 12583333) {
                                c5642y.m9408N(c5642y.f22536b - 3);
                                this.f45229l = 0;
                            }
                        }
                    }
                    this.f45221d = 1;
                }
            }
            i14 = 4;
            i15 = 1;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        this.f45228k = i8;
        if (!this.f45227j && (this.f45232o != 0 || !this.f45230m)) {
            this.f45226i = true;
        }
        if (j8 != -9223372036854775807L) {
            if (this.f45226i) {
                this.f45225h = j8;
            } else {
                this.f45224g = j8;
            }
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        c10585f.m17104a();
        c10585f.m17105b();
        this.f45222e = c10585f.f44977e;
        c10585f.m17105b();
        this.f45223f = interfaceC1745q.mo233B(c10585f.f44976d, 1);
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
    }
}
