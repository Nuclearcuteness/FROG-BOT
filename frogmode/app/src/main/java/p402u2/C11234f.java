package p402u2;

import android.os.SystemClock;
import java.util.List;
import org.chromium.net.UrlRequest;
import p003A2.C0034D;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p118N5.C3202v;
import p129P.AbstractC3489c;
import p199X1.C5642y;
import p225a2.C5891o;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p410v2.C11456a;
import p410v2.C11457b;
import p410v2.C11458c;
import p410v2.C11459d;
import p410v2.C11460e;
import p410v2.C11461f;
import p410v2.C11462g;
import p410v2.C11464i;
import p410v2.InterfaceC11463h;

/* renamed from: u2.f */
/* loaded from: classes3.dex */
public final class C11234f implements InterfaceC1743o {

    /* renamed from: a */
    public final InterfaceC11463h f47746a;

    /* renamed from: b */
    public final C5642y f47747b;

    /* renamed from: c */
    public final C5642y f47748c;

    /* renamed from: d */
    public final int f47749d;

    /* renamed from: e */
    public final Object f47750e;

    /* renamed from: f */
    public final C5891o f47751f;

    /* renamed from: g */
    public InterfaceC1745q f47752g;

    /* renamed from: h */
    public boolean f47753h;

    /* renamed from: i */
    public volatile long f47754i;

    /* renamed from: j */
    public volatile int f47755j;

    /* renamed from: k */
    public boolean f47756k;

    /* renamed from: l */
    public long f47757l;

    /* renamed from: m */
    public long f47758m;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C11234f(C11238j c11238j, int i8) {
        char c6;
        InterfaceC11463h c11459d;
        InterfaceC11463h interfaceC11463h;
        this.f47749d = i8;
        String str = c11238j.f47776c.f18564n;
        str.getClass();
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -1606874997:
                if (str.equals("audio/amr-wb")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case 1503095341:
                if (str.equals("audio/3gpp")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c6 = '\n';
                    break;
                }
                c6 = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c6 = 11;
                    break;
                }
                c6 = 65535;
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    c6 = '\f';
                    break;
                }
                c6 = 65535;
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    c6 = '\r';
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                c11459d = new C11459d(c11238j, 0);
                interfaceC11463h = c11459d;
                break;
            case 1:
                c11459d = new C11460e(c11238j, 1);
                interfaceC11463h = c11459d;
                break;
            case 2:
            case '\b':
                c11459d = new C11458c(c11238j);
                interfaceC11463h = c11459d;
                break;
            case 3:
                c11459d = c11238j.f47778e.equals("MP4A-LATM") ? new C11461f(c11238j) : new C11456a(c11238j);
                interfaceC11463h = c11459d;
                break;
            case 4:
                c11459d = new C11457b(c11238j);
                interfaceC11463h = c11459d;
                break;
            case 5:
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                c11459d = new C3202v(c11238j);
                interfaceC11463h = c11459d;
                break;
            case 6:
                c11459d = new C0034D(c11238j);
                interfaceC11463h = c11459d;
                break;
            case 7:
                c11459d = new C11460e(c11238j, 0);
                interfaceC11463h = c11459d;
                break;
            case '\t':
                c11459d = new C11462g(c11238j);
                interfaceC11463h = c11459d;
                break;
            case '\n':
                c11459d = new C11464i(c11238j);
                interfaceC11463h = c11459d;
                break;
            case 11:
                c11459d = new C11459d(c11238j, 1);
                interfaceC11463h = c11459d;
                break;
            default:
                interfaceC11463h = null;
                break;
        }
        interfaceC11463h.getClass();
        this.f47746a = interfaceC11463h;
        this.f47747b = new C5642y(65507);
        this.f47748c = new C5642y();
        this.f47750e = new Object();
        this.f47751f = new C5891o(1);
        this.f47754i = -9223372036854775807L;
        this.f47755j = -1;
        this.f47757l = -9223372036854775807L;
        this.f47758m = -9223372036854775807L;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        synchronized (this.f47750e) {
            try {
                if (!this.f47756k) {
                    this.f47756k = true;
                }
                this.f47757l = j8;
                this.f47758m = j9;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f47746a.mo57d(interfaceC1745q, this.f47749d);
        interfaceC1745q.mo243i();
        interfaceC1745q.mo239K(new C1748t(-9223372036854775807L));
        this.f47752g = interfaceC1745q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        this.f47752g.getClass();
        int mo343N = interfaceC1744p.mo343N(this.f47747b.f22535a, 0, 65507);
        if (mo343N == -1) {
            return -1;
        }
        if (mo343N == 0) {
            return 0;
        }
        this.f47747b.m9408N(0);
        this.f47747b.m9407M(mo343N);
        C5642y c5642y = this.f47747b;
        C11236h c11236h = null;
        if (c5642y.m9410a() >= 12) {
            int m9396B = c5642y.m9396B();
            byte b8 = (byte) (m9396B >> 6);
            byte b9 = (byte) (m9396B & 15);
            boolean z8 = ((m9396B >> 4) & 1) == 1;
            if (b8 == 2) {
                int m9396B2 = c5642y.m9396B();
                boolean z9 = ((m9396B2 >> 7) & 1) == 1;
                byte b10 = (byte) (m9396B2 & 127);
                int m9402H = c5642y.m9402H();
                long m9398D = c5642y.m9398D();
                int m9420n = c5642y.m9420n();
                byte[] bArr = C11236h.f47765g;
                if (b9 > 0) {
                    byte[] bArr2 = new byte[b9 * 4];
                    for (int i8 = 0; i8 < b9; i8++) {
                        c5642y.m9418l(bArr2, i8 * 4, 4);
                    }
                }
                if (z8) {
                    c5642y.m9409O(2);
                    short m9431y = c5642y.m9431y();
                    if (m9431y != 0) {
                        c5642y.m9409O(m9431y * 4);
                    }
                }
                byte[] bArr3 = new byte[c5642y.m9410a()];
                c5642y.m9418l(bArr3, 0, c5642y.m9410a());
                C11235g c11235g = new C11235g();
                c11235g.f47764f = bArr;
                c11235g.f47759a = z9;
                c11235g.f47760b = b10;
                AbstractC3489c.m6489z(m9402H >= 0 && m9402H <= 65535);
                c11235g.f47761c = 65535 & m9402H;
                c11235g.f47762d = m9398D;
                c11235g.f47763e = m9420n;
                c11235g.f47764f = bArr3;
                c11236h = new C11236h(c11235g);
            }
        }
        if (c11236h == null) {
            return 0;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j8 = elapsedRealtime - 30;
        this.f47751f.m9758c(c11236h, elapsedRealtime);
        C11236h m9759e = this.f47751f.m9759e(j8);
        if (m9759e == null) {
            return 0;
        }
        if (!this.f47753h) {
            if (this.f47754i == -9223372036854775807L) {
                this.f47754i = m9759e.f47769d;
            }
            if (this.f47755j == -1) {
                this.f47755j = m9759e.f47768c;
            }
            this.f47746a.mo55a(this.f47754i);
            this.f47753h = true;
        }
        synchronized (this.f47750e) {
            try {
                if (!this.f47756k) {
                    do {
                        C5642y c5642y2 = this.f47748c;
                        byte[] bArr4 = m9759e.f47771f;
                        c5642y2.getClass();
                        c5642y2.m9406L(bArr4.length, bArr4);
                        this.f47746a.mo58e(this.f47748c, m9759e.f47769d, m9759e.f47768c, m9759e.f47766a);
                        m9759e = this.f47751f.m9759e(j8);
                    } while (m9759e != null);
                } else if (this.f47757l != -9223372036854775807L && this.f47758m != -9223372036854775807L) {
                    this.f47751f.m9760f();
                    this.f47746a.mo56b(this.f47757l, this.f47758m);
                    this.f47756k = false;
                    this.f47757l = -9223372036854775807L;
                    this.f47758m = -9223372036854775807L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
