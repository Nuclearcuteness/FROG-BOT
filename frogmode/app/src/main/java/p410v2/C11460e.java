package p410v2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.Locale;
import java.util.TreeMap;
import p008B.AbstractC0203L;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;
import p402u2.C11236h;
import p402u2.C11238j;

/* renamed from: v2.e */
/* loaded from: classes3.dex */
public final class C11460e implements InterfaceC11463h {

    /* renamed from: m */
    public final /* synthetic */ int f48663m;

    /* renamed from: n */
    public final Object f48664n;

    /* renamed from: o */
    public final Object f48665o;

    /* renamed from: p */
    public Object f48666p;

    /* renamed from: q */
    public Object f48667q;

    /* renamed from: r */
    public int f48668r;

    /* renamed from: s */
    public long f48669s;

    /* renamed from: t */
    public int f48670t;

    /* renamed from: u */
    public int f48671u;

    /* renamed from: v */
    public long f48672v;

    public C11460e(String str, String str2, long j8, int i8, int i9, int i10, int[] iArr, TreeMap treeMap) {
        this.f48663m = 2;
        this.f48664n = str;
        this.f48665o = str2;
        this.f48669s = j8;
        this.f48672v = 0L;
        this.f48668r = i8;
        this.f48670t = i9;
        this.f48671u = i10;
        this.f48666p = iArr;
        this.f48667q = treeMap;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public void mo55a(long j8) {
        int i8 = this.f48663m;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public void mo56b(long j8, long j9) {
        switch (this.f48663m) {
            case 0:
                this.f48669s = j8;
                this.f48671u = 0;
                this.f48672v = j9;
                break;
            default:
                this.f48669s = j8;
                this.f48671u = 0;
                this.f48672v = j9;
                break;
        }
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        switch (this.f48663m) {
            case 0:
                InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 2);
                this.f48667q = mo233B;
                String str = AbstractC5617G.f22445a;
                mo233B.mo298f(((C11238j) this.f48666p).f47776c);
                break;
            default:
                InterfaceC1724I mo233B2 = interfaceC1745q.mo233B(i8, 2);
                this.f48667q = mo233B2;
                mo233B2.mo298f(((C11238j) this.f48666p).f47776c);
                break;
        }
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    public void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        Object obj = this.f48664n;
        switch (this.f48663m) {
            case 0:
                try {
                    int i9 = c5642y.f22535a[0] & 31;
                    AbstractC3489c.m6427G((InterfaceC1724I) this.f48667q);
                    if (i9 > 0 && i9 < 24) {
                        int m9410a = c5642y.m9410a();
                        this.f48671u = m18687g() + this.f48671u;
                        ((InterfaceC1724I) this.f48667q).mo296d(m9410a, c5642y);
                        this.f48671u += m9410a;
                        this.f48668r = (c5642y.f22535a[0] & 31) != 5 ? 0 : 1;
                    } else if (i9 == 24) {
                        c5642y.m9396B();
                        while (c5642y.m9410a() > 4) {
                            int m9402H = c5642y.m9402H();
                            this.f48671u = m18687g() + this.f48671u;
                            ((InterfaceC1724I) this.f48667q).mo296d(m9402H, c5642y);
                            this.f48671u += m9402H;
                        }
                        this.f48668r = 0;
                    } else {
                        if (i9 != 28) {
                            throw C4670V.m7744b(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i9)), null);
                        }
                        byte[] bArr = c5642y.f22535a;
                        byte b8 = bArr[0];
                        byte b9 = bArr[1];
                        int i10 = (b8 & 224) | (b9 & 31);
                        boolean z9 = (b9 & 128) > 0;
                        boolean z10 = (b9 & 64) > 0;
                        C5642y c5642y2 = (C5642y) obj;
                        if (z9) {
                            this.f48671u = m18687g() + this.f48671u;
                            byte[] bArr2 = c5642y.f22535a;
                            bArr2[1] = (byte) i10;
                            c5642y2.getClass();
                            c5642y2.m9406L(bArr2.length, bArr2);
                            c5642y2.m9408N(1);
                        } else {
                            int m18446a = C11236h.m18446a(this.f48670t);
                            if (i8 != m18446a) {
                                String str = AbstractC5617G.f22445a;
                                Locale locale = Locale.US;
                                AbstractC5622e.m9364k("RtpH264Reader", AbstractC0203L.m510k(m18446a, i8, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                            } else {
                                byte[] bArr3 = c5642y.f22535a;
                                c5642y2.getClass();
                                c5642y2.m9406L(bArr3.length, bArr3);
                                c5642y2.m9408N(2);
                            }
                        }
                        int m9410a2 = c5642y2.m9410a();
                        ((InterfaceC1724I) this.f48667q).mo296d(m9410a2, c5642y2);
                        this.f48671u += m9410a2;
                        if (z10) {
                            this.f48668r = (i10 & 31) != 5 ? 0 : 1;
                        }
                    }
                    if (z8) {
                        if (this.f48669s == -9223372036854775807L) {
                            this.f48669s = j8;
                        }
                        ((InterfaceC1724I) this.f48667q).mo294b(AbstractC6581D.m11773A(this.f48672v, j8, this.f48669s, 90000), this.f48668r, this.f48671u, 0, null);
                        this.f48671u = 0;
                    }
                    this.f48670t = i8;
                    return;
                } catch (IndexOutOfBoundsException e3) {
                    throw C4670V.m7744b(null, e3);
                }
            default:
                byte[] bArr4 = c5642y.f22535a;
                if (bArr4.length == 0) {
                    throw C4670V.m7744b("Empty RTP data packet.", null);
                }
                int i11 = (bArr4[0] >> 1) & 63;
                AbstractC3489c.m6427G((InterfaceC1724I) this.f48667q);
                if (i11 >= 0 && i11 < 48) {
                    int m9410a3 = c5642y.m9410a();
                    this.f48671u = m18688h() + this.f48671u;
                    ((InterfaceC1724I) this.f48667q).mo296d(m9410a3, c5642y);
                    this.f48671u += m9410a3;
                    int i12 = (c5642y.f22535a[0] >> 1) & 63;
                    if (i12 != 19 && i12 != 20) {
                        r14 = 0;
                    }
                    this.f48668r = r14;
                } else if (i11 == 48) {
                    c5642y.m9408N(2);
                    int i13 = 0;
                    while (c5642y.m9410a() > 2) {
                        int m9402H2 = c5642y.m9402H();
                        int i14 = (c5642y.f22535a[c5642y.f22536b] & 126) >> 1;
                        if (c5642y.m9410a() < m9402H2) {
                            throw C4670V.m7744b("Malformed Aggregation Packet. NAL unit size exceeds packet size.", null);
                        }
                        this.f48671u = m18688h() + this.f48671u;
                        ((InterfaceC1724I) this.f48667q).mo296d(m9402H2, c5642y);
                        this.f48671u += m9402H2;
                        this.f48668r |= (i14 == 19 || i14 == 20) ? 1 : 0;
                        i13++;
                    }
                    if (c5642y.m9410a() > 0) {
                        throw C4670V.m7744b("Malformed Aggregation Packet. Packet size exceeds NAL unit size.", null);
                    }
                    if (i13 < 2) {
                        throw C4670V.m7744b("Aggregation Packet must contain at least 2 NAL units.", null);
                    }
                } else {
                    if (i11 != 49) {
                        throw C4670V.m7744b(String.format("RTP H265 payload type [%d] not supported.", Integer.valueOf(i11)), null);
                    }
                    byte[] bArr5 = c5642y.f22535a;
                    if (bArr5.length < 3) {
                        throw C4670V.m7744b("Malformed FU header.", null);
                    }
                    int i15 = bArr5[1] & 7;
                    byte b10 = bArr5[2];
                    int i16 = b10 & 63;
                    boolean z11 = (b10 & 128) > 0;
                    boolean z12 = (b10 & 64) > 0;
                    C5642y c5642y3 = (C5642y) obj;
                    if (z11) {
                        this.f48671u = m18688h() + this.f48671u;
                        byte[] bArr6 = c5642y.f22535a;
                        bArr6[1] = (byte) ((i16 << 1) & 127);
                        bArr6[2] = (byte) i15;
                        c5642y3.getClass();
                        c5642y3.m9406L(bArr6.length, bArr6);
                        c5642y3.m9408N(1);
                    } else {
                        int i17 = (this.f48670t + 1) % 65535;
                        if (i8 != i17) {
                            String str2 = AbstractC5617G.f22445a;
                            Locale locale2 = Locale.US;
                            AbstractC5622e.m9364k("RtpH265Reader", AbstractC0203L.m510k(i17, i8, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                        } else {
                            c5642y3.getClass();
                            c5642y3.m9406L(bArr5.length, bArr5);
                            c5642y3.m9408N(3);
                        }
                    }
                    int m9410a4 = c5642y3.m9410a();
                    ((InterfaceC1724I) this.f48667q).mo296d(m9410a4, c5642y3);
                    this.f48671u += m9410a4;
                    if (z12) {
                        if (i16 != 19 && i16 != 20) {
                            r14 = 0;
                        }
                        this.f48668r = r14;
                    }
                }
                if (z8) {
                    if (this.f48669s == -9223372036854775807L) {
                        this.f48669s = j8;
                    }
                    ((InterfaceC1724I) this.f48667q).mo294b(AbstractC6581D.m11773A(this.f48672v, j8, this.f48669s, 90000), this.f48668r, this.f48671u, 0, null);
                    this.f48671u = 0;
                }
                this.f48670t = i8;
                return;
        }
    }

    /* renamed from: g */
    public int m18687g() {
        C5642y c5642y = (C5642y) this.f48665o;
        c5642y.m9408N(0);
        int m9410a = c5642y.m9410a();
        InterfaceC1724I interfaceC1724I = (InterfaceC1724I) this.f48667q;
        interfaceC1724I.getClass();
        interfaceC1724I.mo296d(m9410a, c5642y);
        return m9410a;
    }

    /* renamed from: h */
    public int m18688h() {
        C5642y c5642y = (C5642y) this.f48665o;
        c5642y.m9408N(0);
        int m9410a = c5642y.m9410a();
        InterfaceC1724I interfaceC1724I = (InterfaceC1724I) this.f48667q;
        interfaceC1724I.getClass();
        interfaceC1724I.mo296d(m9410a, c5642y);
        return m9410a;
    }

    public C11460e(C11238j c11238j, int i8) {
        this.f48663m = i8;
        switch (i8) {
            case 1:
                this.f48664n = new C5642y();
                this.f48665o = new C5642y(AbstractC5735p.f22740a);
                this.f48666p = c11238j;
                this.f48669s = -9223372036854775807L;
                this.f48670t = -1;
                break;
            default:
                this.f48665o = new C5642y(AbstractC5735p.f22740a);
                this.f48666p = c11238j;
                this.f48664n = new C5642y();
                this.f48669s = -9223372036854775807L;
                this.f48670t = -1;
                break;
        }
    }

    /* renamed from: c */
    private final void m18685c(long j8) {
    }

    /* renamed from: f */
    private final void m18686f(long j8) {
    }
}
