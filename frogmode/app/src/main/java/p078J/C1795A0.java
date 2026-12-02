package p078J;

import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p112N.C3114K;
import p112N.C3124V;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p189W0.C5176B;
import p189W0.C5187a;
import p189W0.C5199m;
import p195W6.AbstractC5445l;
import p195W6.C5453t;
import p403u3.C11272S;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;

/* renamed from: J.A0 */
/* loaded from: classes3.dex */
public final class C1795A0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6389n;

    /* renamed from: o */
    public final /* synthetic */ C1797B0 f6390o;

    /* renamed from: p */
    public final /* synthetic */ C5453t f6391p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1795A0(int i8, C1797B0 c1797b0, C5453t c5453t) {
        super(1);
        this.f6389n = i8;
        this.f6390o = c1797b0;
        this.f6391p = c5453t;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Integer m5493d;
        Integer m5492c;
        Integer m5492c2;
        Integer m5493d2;
        C3613I c3613i;
        C3613I c3613i2;
        C1825P0 c1825p0;
        C1825P0 c1825p02;
        C3613I c3613i3;
        C3613I c3613i4;
        C1825P0 c1825p03;
        C1825P0 c1825p04;
        Integer m5492c3;
        Integer m5493d3;
        Integer m5493d4;
        Integer m5492c4;
        C11272S c11272s;
        C3114K c3114k = (C3114K) obj;
        int m18602c = AbstractC11375i.m18602c(this.f6389n);
        C5176B c5176b = null;
        C1797B0 c1797b0 = this.f6390o;
        switch (m18602c) {
            case 0:
                c3114k.f11151e.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (!C3616L.m6717b(c3114k.f11152f)) {
                        if (!c3114k.m5494e()) {
                            int m6719d = C3616L.m6719d(c3114k.f11152f);
                            c3114k.m5504o(m6719d, m6719d);
                            break;
                        } else {
                            int m6720e = C3616L.m6720e(c3114k.f11152f);
                            c3114k.m5504o(m6720e, m6720e);
                            break;
                        }
                    } else {
                        c3114k.m5497h();
                        break;
                    }
                }
                break;
            case 1:
                c3114k.f11151e.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (!C3616L.m6717b(c3114k.f11152f)) {
                        if (!c3114k.m5494e()) {
                            int m6720e2 = C3616L.m6720e(c3114k.f11152f);
                            c3114k.m5504o(m6720e2, m6720e2);
                            break;
                        } else {
                            int m6719d2 = C3616L.m6719d(c3114k.f11152f);
                            c3114k.m5504o(m6719d2, m6719d2);
                            break;
                        }
                    } else {
                        c3114k.m5500k();
                        break;
                    }
                }
                break;
            case 2:
                C3124V c3124v = c3114k.f11151e;
                c3124v.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (!c3114k.m5494e()) {
                        c3124v.f11196a = null;
                        if (c3114k.f11153g.f13147m.length() > 0 && (m5493d = c3114k.m5493d()) != null) {
                            int intValue = m5493d.intValue();
                            c3114k.m5504o(intValue, intValue);
                            break;
                        }
                    } else {
                        c3124v.f11196a = null;
                        if (c3114k.f11153g.f13147m.length() > 0 && (m5492c = c3114k.m5492c()) != null) {
                            int intValue2 = m5492c.intValue();
                            c3114k.m5504o(intValue2, intValue2);
                            break;
                        }
                    }
                }
                break;
            case 3:
                C3124V c3124v2 = c3114k.f11151e;
                c3124v2.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (!c3114k.m5494e()) {
                        c3124v2.f11196a = null;
                        if (c3114k.f11153g.f13147m.length() > 0 && (m5492c2 = c3114k.m5492c()) != null) {
                            int intValue3 = m5492c2.intValue();
                            c3114k.m5504o(intValue3, intValue3);
                            break;
                        }
                    } else {
                        c3124v2.f11196a = null;
                        if (c3114k.f11153g.f13147m.length() > 0 && (m5493d2 = c3114k.m5493d()) != null) {
                            int intValue4 = m5493d2.intValue();
                            c3114k.m5504o(intValue4, intValue4);
                            break;
                        }
                    }
                }
                break;
            case 4:
                c3114k.m5498i();
                break;
            case 5:
                c3114k.m5499j();
                break;
            case 6:
                c3114k.m5502m();
                break;
            case 7:
                c3114k.m5501l();
                break;
            case 8:
                c3114k.f11151e.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (!c3114k.m5494e()) {
                        c3114k.m5501l();
                        break;
                    } else {
                        c3114k.m5502m();
                        break;
                    }
                }
                break;
            case 9:
                c3114k.f11151e.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (!c3114k.m5494e()) {
                        c3114k.m5502m();
                        break;
                    } else {
                        c3114k.m5501l();
                        break;
                    }
                }
                break;
            case 10:
                if (c3114k.f11153g.f13147m.length() > 0 && (c3613i = c3114k.f11149c) != null) {
                    int m5495f = c3114k.m5495f(c3613i, -1);
                    c3114k.m5504o(m5495f, m5495f);
                    break;
                }
                break;
            case 11:
                if (c3114k.f11153g.f13147m.length() > 0 && (c3613i2 = c3114k.f11149c) != null) {
                    int m5495f2 = c3114k.m5495f(c3613i2, 1);
                    c3114k.m5504o(m5495f2, m5495f2);
                    break;
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                if (c3114k.f11153g.f13147m.length() > 0 && (c1825p0 = c3114k.f11155i) != null) {
                    int m5496g = c3114k.m5496g(c1825p0, -1);
                    c3114k.m5504o(m5496g, m5496g);
                    break;
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                if (c3114k.f11153g.f13147m.length() > 0 && (c1825p02 = c3114k.f11155i) != null) {
                    int m5496g2 = c3114k.m5496g(c1825p02, 1);
                    c3114k.m5504o(m5496g2, m5496g2);
                    break;
                }
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                c3114k.f11151e.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    c3114k.m5504o(0, 0);
                    break;
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                c3114k.f11151e.f11196a = null;
                C3625f c3625f = c3114k.f11153g;
                if (c3625f.f13147m.length() > 0) {
                    int length = c3625f.f13147m.length();
                    c3114k.m5504o(length, length);
                    break;
                }
                break;
            case 16:
                c1797b0.f6410b.m5513b(false);
                break;
            case 17:
                c1797b0.f6410b.m5522l();
                break;
            case 18:
                c1797b0.f6410b.m5514d();
                break;
            case 19:
                List m5490a = c3114k.m5490a(C1859h.f6633r);
                if (m5490a != null) {
                    c1797b0.m3870a(m5490a);
                    break;
                }
                break;
            case 20:
                List m5490a2 = c3114k.m5490a(C1859h.f6634s);
                if (m5490a2 != null) {
                    c1797b0.m3870a(m5490a2);
                    break;
                }
                break;
            case 21:
                List m5490a3 = c3114k.m5490a(C1859h.f6635t);
                if (m5490a3 != null) {
                    c1797b0.m3870a(m5490a3);
                    break;
                }
                break;
            case 22:
                List m5490a4 = c3114k.m5490a(C1859h.f6636u);
                if (m5490a4 != null) {
                    c1797b0.m3870a(m5490a4);
                    break;
                }
                break;
            case 23:
                List m5490a5 = c3114k.m5490a(C1859h.f6637v);
                if (m5490a5 != null) {
                    c1797b0.m3870a(m5490a5);
                    break;
                }
                break;
            case 24:
                List m5490a6 = c3114k.m5490a(C1859h.f6638w);
                if (m5490a6 != null) {
                    c1797b0.m3870a(m5490a6);
                    break;
                }
                break;
            case 25:
                c3114k.f11151e.f11196a = null;
                C3625f c3625f2 = c3114k.f11153g;
                if (c3625f2.f13147m.length() > 0) {
                    c3114k.m5504o(0, c3625f2.f13147m.length());
                    break;
                }
                break;
            case 26:
                c3114k.m5497h();
                c3114k.m5503n();
                break;
            case 27:
                c3114k.m5500k();
                c3114k.m5503n();
                break;
            case 28:
                if (c3114k.f11153g.f13147m.length() > 0 && (c3613i3 = c3114k.f11149c) != null) {
                    int m5495f3 = c3114k.m5495f(c3613i3, -1);
                    c3114k.m5504o(m5495f3, m5495f3);
                }
                c3114k.m5503n();
                break;
            case 29:
                if (c3114k.f11153g.f13147m.length() > 0 && (c3613i4 = c3114k.f11149c) != null) {
                    int m5495f4 = c3114k.m5495f(c3613i4, 1);
                    c3114k.m5504o(m5495f4, m5495f4);
                }
                c3114k.m5503n();
                break;
            case 30:
                if (c3114k.f11153g.f13147m.length() > 0 && (c1825p03 = c3114k.f11155i) != null) {
                    int m5496g3 = c3114k.m5496g(c1825p03, -1);
                    c3114k.m5504o(m5496g3, m5496g3);
                }
                c3114k.m5503n();
                break;
            case 31:
                if (c3114k.f11153g.f13147m.length() > 0 && (c1825p04 = c3114k.f11155i) != null) {
                    int m5496g4 = c3114k.m5496g(c1825p04, 1);
                    c3114k.m5504o(m5496g4, m5496g4);
                }
                c3114k.m5503n();
                break;
            case 32:
                c3114k.f11151e.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    c3114k.m5504o(0, 0);
                }
                c3114k.m5503n();
                break;
            case 33:
                c3114k.f11151e.f11196a = null;
                C3625f c3625f3 = c3114k.f11153g;
                if (c3625f3.f13147m.length() > 0) {
                    int length2 = c3625f3.f13147m.length();
                    c3114k.m5504o(length2, length2);
                }
                c3114k.m5503n();
                break;
            case 34:
                C3124V c3124v3 = c3114k.f11151e;
                c3124v3.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (c3114k.m5494e()) {
                        c3124v3.f11196a = null;
                        if (c3114k.f11153g.f13147m.length() > 0 && (m5493d3 = c3114k.m5493d()) != null) {
                            int intValue5 = m5493d3.intValue();
                            c3114k.m5504o(intValue5, intValue5);
                        }
                    } else {
                        c3124v3.f11196a = null;
                        if (c3114k.f11153g.f13147m.length() > 0 && (m5492c3 = c3114k.m5492c()) != null) {
                            int intValue6 = m5492c3.intValue();
                            c3114k.m5504o(intValue6, intValue6);
                        }
                    }
                }
                c3114k.m5503n();
                break;
            case 35:
                C3124V c3124v4 = c3114k.f11151e;
                c3124v4.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (c3114k.m5494e()) {
                        c3124v4.f11196a = null;
                        if (c3114k.f11153g.f13147m.length() > 0 && (m5492c4 = c3114k.m5492c()) != null) {
                            int intValue7 = m5492c4.intValue();
                            c3114k.m5504o(intValue7, intValue7);
                        }
                    } else {
                        c3124v4.f11196a = null;
                        if (c3114k.f11153g.f13147m.length() > 0 && (m5493d4 = c3114k.m5493d()) != null) {
                            int intValue8 = m5493d4.intValue();
                            c3114k.m5504o(intValue8, intValue8);
                        }
                    }
                }
                c3114k.m5503n();
                break;
            case 36:
                c3114k.m5498i();
                c3114k.m5503n();
                break;
            case 37:
                c3114k.m5499j();
                c3114k.m5503n();
                break;
            case 38:
                c3114k.m5502m();
                c3114k.m5503n();
                break;
            case 39:
                c3114k.m5501l();
                c3114k.m5503n();
                break;
            case 40:
                c3114k.f11151e.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (c3114k.m5494e()) {
                        c3114k.m5502m();
                    } else {
                        c3114k.m5501l();
                    }
                }
                c3114k.m5503n();
                break;
            case 41:
                c3114k.f11151e.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    if (c3114k.m5494e()) {
                        c3114k.m5501l();
                    } else {
                        c3114k.m5502m();
                    }
                }
                c3114k.m5503n();
                break;
            case 42:
                c3114k.f11151e.f11196a = null;
                if (c3114k.f11153g.f13147m.length() > 0) {
                    long j8 = c3114k.f11152f;
                    int i8 = C3616L.f13120c;
                    int i9 = (int) (j8 & 4294967295L);
                    c3114k.m5504o(i9, i9);
                    break;
                }
                break;
            case 43:
                if (!c1797b0.f6413e) {
                    c1797b0.m3870a(AbstractC4759u.m7871M(new C5187a("\n", 1)));
                    break;
                } else {
                    c1797b0.f6409a.f6662u.mo350c(new C5199m(c1797b0.f6420l));
                    break;
                }
            case 44:
                if (!c1797b0.f6413e) {
                    c1797b0.m3870a(AbstractC4759u.m7871M(new C5187a("\t", 1)));
                    break;
                } else {
                    this.f6391p.f22109m = false;
                    break;
                }
            case 45:
                C1840X0 c1840x0 = c1797b0.f6416h;
                if (c1840x0 != null) {
                    c1840x0.m3893a(C5176B.m8653a(c3114k.f11154h, c3114k.f11153g, c3114k.f11152f, 4));
                }
                C1840X0 c1840x02 = c1797b0.f6416h;
                if (c1840x02 != null) {
                    C11272S c11272s2 = c1840x02.f6581a;
                    if (c11272s2 != null && (c11272s = (C11272S) c11272s2.f47926n) != null) {
                        c1840x02.f6581a = c11272s;
                        c1840x02.f6583c -= ((C5176B) c11272s2.f47927o).f20867a.f13147m.length();
                        c1840x02.f6582b = new C11272S(c1840x02.f6582b, 9, (C5176B) c11272s2.f47927o);
                        c5176b = (C5176B) c11272s.f47927o;
                    }
                    if (c5176b != null) {
                        c1797b0.f6419k.mo350c(c5176b);
                        break;
                    }
                }
                break;
            case 46:
                C1840X0 c1840x03 = c1797b0.f6416h;
                if (c1840x03 != null) {
                    C11272S c11272s3 = c1840x03.f6582b;
                    if (c11272s3 != null) {
                        c1840x03.f6582b = (C11272S) c11272s3.f47926n;
                        C5176B c5176b2 = (C5176B) c11272s3.f47927o;
                        c1840x03.f6581a = new C11272S(c1840x03.f6581a, 9, c5176b2);
                        c1840x03.f6583c = c5176b2.f20867a.f13147m.length() + c1840x03.f6583c;
                        c5176b = (C5176B) c11272s3.f47927o;
                    }
                    if (c5176b != null) {
                        c1797b0.f6419k.mo350c(c5176b);
                        break;
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
