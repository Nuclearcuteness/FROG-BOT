package p410v2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Locale;
import p008B.AbstractC0203L;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p271f3.AbstractC7166j;
import p402u2.C11236h;
import p402u2.C11238j;

/* renamed from: v2.d */
/* loaded from: classes3.dex */
public final class C11459d implements InterfaceC11463h {

    /* renamed from: m */
    public final /* synthetic */ int f48650m;

    /* renamed from: n */
    public final C11238j f48651n;

    /* renamed from: o */
    public InterfaceC1724I f48652o;

    /* renamed from: p */
    public long f48653p;

    /* renamed from: q */
    public long f48654q;

    /* renamed from: r */
    public int f48655r;

    /* renamed from: s */
    public int f48656s;

    /* renamed from: t */
    public long f48657t;

    /* renamed from: u */
    public int f48658u;

    /* renamed from: v */
    public int f48659v;

    /* renamed from: w */
    public boolean f48660w;

    /* renamed from: x */
    public boolean f48661x;

    /* renamed from: y */
    public boolean f48662y;

    public C11459d(C11238j c11238j, int i8) {
        this.f48650m = i8;
        switch (i8) {
            case 1:
                this.f48651n = c11238j;
                this.f48653p = -9223372036854775807L;
                this.f48656s = -1;
                this.f48657t = -9223372036854775807L;
                this.f48654q = 0L;
                this.f48655r = -1;
                this.f48658u = -1;
                this.f48659v = -1;
                break;
            default:
                this.f48651n = c11238j;
                this.f48653p = -9223372036854775807L;
                this.f48656s = -1;
                break;
        }
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public final void mo55a(long j8) {
        switch (this.f48650m) {
            case 0:
                AbstractC3489c.m6426F(this.f48653p == -9223372036854775807L);
                this.f48653p = j8;
                break;
            default:
                AbstractC3489c.m6426F(this.f48653p == -9223372036854775807L);
                this.f48653p = j8;
                break;
        }
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public final void mo56b(long j8, long j9) {
        switch (this.f48650m) {
            case 0:
                this.f48653p = j8;
                this.f48655r = 0;
                this.f48654q = j9;
                break;
            default:
                this.f48653p = j8;
                this.f48656s = -1;
                this.f48654q = j9;
                break;
        }
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public final void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        switch (this.f48650m) {
            case 0:
                InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 2);
                this.f48652o = mo233B;
                mo233B.mo298f(this.f48651n.f47776c);
                break;
            default:
                InterfaceC1724I mo233B2 = interfaceC1745q.mo233B(i8, 2);
                this.f48652o = mo233B2;
                mo233B2.mo298f(this.f48651n.f47776c);
                break;
        }
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    public final void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        int i9;
        int i10;
        C11238j c11238j = this.f48651n;
        switch (this.f48650m) {
            case 0:
                AbstractC3489c.m6427G(this.f48652o);
                int i11 = c5642y.f22536b;
                int m9402H = c5642y.m9402H();
                boolean z9 = (m9402H & 1024) > 0;
                if ((m9402H & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 || (m9402H & 504) != 0 || (m9402H & 7) != 0) {
                    AbstractC5622e.m9364k("RtpH263Reader", "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
                    break;
                } else {
                    if (z9) {
                        if (this.f48662y && this.f48655r > 0) {
                            InterfaceC1724I interfaceC1724I = this.f48652o;
                            interfaceC1724I.getClass();
                            interfaceC1724I.mo294b(this.f48657t, this.f48660w ? 1 : 0, this.f48655r, 0, null);
                            this.f48655r = 0;
                            this.f48657t = -9223372036854775807L;
                            this.f48660w = false;
                            this.f48662y = false;
                        }
                        this.f48662y = true;
                        if ((c5642y.m9417k() & 252) < 128) {
                            AbstractC5622e.m9364k("RtpH263Reader", "Picture start Code (PSC) missing, dropping packet.");
                            break;
                        } else {
                            byte[] bArr = c5642y.f22535a;
                            bArr[i11] = 0;
                            bArr[i11 + 1] = 0;
                            c5642y.m9408N(i11);
                        }
                    } else if (this.f48662y) {
                        int m18446a = C11236h.m18446a(this.f48656s);
                        if (i8 < m18446a) {
                            String str = AbstractC5617G.f22445a;
                            Locale locale = Locale.US;
                            AbstractC5622e.m9364k("RtpH263Reader", AbstractC0203L.m510k(m18446a, i8, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                            break;
                        }
                    } else {
                        AbstractC5622e.m9364k("RtpH263Reader", "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                        break;
                    }
                    if (this.f48655r == 0) {
                        boolean z10 = this.f48661x;
                        int i12 = c5642y.f22536b;
                        if (((c5642y.m9398D() >> 10) & 63) == 32) {
                            int m9417k = c5642y.m9417k();
                            int i13 = (m9417k >> 1) & 1;
                            if (!z10 && i13 == 0) {
                                int i14 = (m9417k >> 2) & 7;
                                if (i14 == 1) {
                                    this.f48658u = 128;
                                    this.f48659v = 96;
                                } else {
                                    int i15 = i14 - 2;
                                    this.f48658u = 176 << i15;
                                    this.f48659v = 144 << i15;
                                }
                            }
                            c5642y.m9408N(i12);
                            this.f48660w = i13 == 0;
                        } else {
                            c5642y.m9408N(i12);
                            this.f48660w = false;
                        }
                        if (!this.f48661x && this.f48660w) {
                            int i16 = this.f48658u;
                            C4711s c4711s = c11238j.f47776c;
                            if (i16 != c4711s.f18571u || this.f48659v != c4711s.f18572v) {
                                InterfaceC1724I interfaceC1724I2 = this.f48652o;
                                C4709r m7810a = c4711s.m7810a();
                                m7810a.f18487t = this.f48658u;
                                m7810a.f18488u = this.f48659v;
                                AbstractC7166j.m12523q(m7810a, interfaceC1724I2);
                            }
                            this.f48661x = true;
                        }
                    }
                    int m9410a = c5642y.m9410a();
                    this.f48652o.mo296d(m9410a, c5642y);
                    this.f48655r += m9410a;
                    this.f48657t = AbstractC6581D.m11773A(this.f48654q, j8, this.f48653p, 90000);
                    if (z8) {
                        InterfaceC1724I interfaceC1724I3 = this.f48652o;
                        interfaceC1724I3.getClass();
                        interfaceC1724I3.mo294b(this.f48657t, this.f48660w ? 1 : 0, this.f48655r, 0, null);
                        this.f48655r = 0;
                        this.f48657t = -9223372036854775807L;
                        this.f48660w = false;
                        this.f48662y = false;
                    }
                    this.f48656s = i8;
                    break;
                }
                break;
            default:
                AbstractC3489c.m6427G(this.f48652o);
                int m9396B = c5642y.m9396B();
                if ((m9396B & 8) == 8) {
                    if (this.f48660w && this.f48656s > 0) {
                        InterfaceC1724I interfaceC1724I4 = this.f48652o;
                        interfaceC1724I4.getClass();
                        interfaceC1724I4.mo294b(this.f48657t, this.f48662y ? 1 : 0, this.f48656s, 0, null);
                        this.f48656s = -1;
                        this.f48657t = -9223372036854775807L;
                        this.f48660w = false;
                    }
                    this.f48660w = true;
                } else if (this.f48660w) {
                    int m18446a2 = C11236h.m18446a(this.f48655r);
                    if (i8 < m18446a2) {
                        String str2 = AbstractC5617G.f22445a;
                        Locale locale2 = Locale.US;
                        AbstractC5622e.m9364k("RtpVp9Reader", AbstractC0203L.m510k(m18446a2, i8, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                        break;
                    }
                } else {
                    AbstractC5622e.m9364k("RtpVp9Reader", "First payload octet of the RTP packet is not the beginning of a new VP9 partition, Dropping current packet.");
                    break;
                }
                if ((m9396B & 128) == 0 || (c5642y.m9396B() & 128) == 0 || c5642y.m9410a() >= 1) {
                    int i17 = m9396B & 16;
                    AbstractC3489c.m6488y("VP9 flexible mode is not supported.", i17 == 0);
                    if ((m9396B & 32) != 0) {
                        c5642y.m9409O(1);
                        if (c5642y.m9410a() >= 1) {
                            if (i17 == 0) {
                                c5642y.m9409O(1);
                            }
                        }
                    }
                    if ((m9396B & 2) != 0) {
                        int m9396B2 = c5642y.m9396B();
                        int i18 = (m9396B2 >> 5) & 7;
                        if ((m9396B2 & 16) != 0) {
                            int i19 = i18 + 1;
                            if (c5642y.m9410a() >= i19 * 4) {
                                for (int i20 = 0; i20 < i19; i20++) {
                                    this.f48658u = c5642y.m9402H();
                                    this.f48659v = c5642y.m9402H();
                                }
                            }
                        }
                        if ((m9396B2 & 8) != 0) {
                            int m9396B3 = c5642y.m9396B();
                            if (c5642y.m9410a() >= m9396B3) {
                                for (int i21 = 0; i21 < m9396B3; i21++) {
                                    int m9402H2 = (c5642y.m9402H() & 12) >> 2;
                                    if (c5642y.m9410a() < m9402H2) {
                                        break;
                                    } else {
                                        c5642y.m9409O(m9402H2);
                                    }
                                }
                            }
                        }
                    }
                    if (this.f48656s == -1 && this.f48660w) {
                        this.f48662y = (c5642y.m9417k() & 4) == 0;
                    }
                    if (!this.f48661x && (i9 = this.f48658u) != -1 && (i10 = this.f48659v) != -1) {
                        C4711s c4711s2 = c11238j.f47776c;
                        if (i9 != c4711s2.f18571u || i10 != c4711s2.f18572v) {
                            InterfaceC1724I interfaceC1724I5 = this.f48652o;
                            C4709r m7810a2 = c4711s2.m7810a();
                            m7810a2.f18487t = this.f48658u;
                            m7810a2.f18488u = this.f48659v;
                            AbstractC7166j.m12523q(m7810a2, interfaceC1724I5);
                        }
                        this.f48661x = true;
                    }
                    int m9410a2 = c5642y.m9410a();
                    this.f48652o.mo296d(m9410a2, c5642y);
                    int i22 = this.f48656s;
                    if (i22 == -1) {
                        this.f48656s = m9410a2;
                    } else {
                        this.f48656s = i22 + m9410a2;
                    }
                    this.f48657t = AbstractC6581D.m11773A(this.f48654q, j8, this.f48653p, 90000);
                    if (z8) {
                        InterfaceC1724I interfaceC1724I6 = this.f48652o;
                        interfaceC1724I6.getClass();
                        interfaceC1724I6.mo294b(this.f48657t, this.f48662y ? 1 : 0, this.f48656s, 0, null);
                        this.f48656s = -1;
                        this.f48657t = -9223372036854775807L;
                        this.f48660w = false;
                    }
                    this.f48655r = i8;
                    break;
                }
                break;
        }
    }
}
