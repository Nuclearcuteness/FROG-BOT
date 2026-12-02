package p112N;

import java.util.List;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1148q;
import p078J.AbstractC1852d0;
import p078J.C1825P0;
import p129P.AbstractC3489c;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p137Q0.C3634o;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p189W0.C5175A;
import p189W0.C5176B;
import p189W0.C5187a;
import p189W0.InterfaceC5196j;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p235b1.EnumC6306h;
import p333m0.AbstractC10102f;
import p350o0.C10334d;
import p350o0.C10336f;

/* renamed from: N.K */
/* loaded from: classes3.dex */
public final class C3114K {

    /* renamed from: a */
    public final C3625f f11147a;

    /* renamed from: b */
    public final long f11148b;

    /* renamed from: c */
    public final C3613I f11149c;

    /* renamed from: d */
    public final InterfaceC5207u f11150d;

    /* renamed from: e */
    public final C3124V f11151e;

    /* renamed from: f */
    public long f11152f;

    /* renamed from: g */
    public final C3625f f11153g;

    /* renamed from: h */
    public final C5176B f11154h;

    /* renamed from: i */
    public final C1825P0 f11155i;

    public C3114K(C5176B c5176b, InterfaceC5207u interfaceC5207u, C1825P0 c1825p0, C3124V c3124v) {
        C3625f c3625f = c5176b.f20867a;
        C3613I c3613i = c1825p0 != null ? c1825p0.f6542a : null;
        long j8 = c5176b.f20868b;
        this.f11147a = c3625f;
        this.f11148b = j8;
        this.f11149c = c3613i;
        this.f11150d = interfaceC5207u;
        this.f11151e = c3124v;
        this.f11152f = j8;
        this.f11153g = c3625f;
        this.f11154h = c5176b;
        this.f11155i = c1825p0;
    }

    /* renamed from: a */
    public final List m5490a(InterfaceC5042c interfaceC5042c) {
        if (!C3616L.m6717b(this.f11152f)) {
            return AbstractC1148q.m2345h0(new C5187a("", 0), new C5175A(C3616L.m6720e(this.f11152f), C3616L.m6720e(this.f11152f)));
        }
        InterfaceC5196j interfaceC5196j = (InterfaceC5196j) interfaceC5042c.mo350c(this);
        if (interfaceC5196j != null) {
            return AbstractC4759u.m7871M(interfaceC5196j);
        }
        return null;
    }

    /* renamed from: b */
    public final Integer m5491b() {
        C3613I c3613i = this.f11149c;
        if (c3613i == null) {
            return null;
        }
        int m6719d = C3616L.m6719d(this.f11152f);
        InterfaceC5207u interfaceC5207u = this.f11150d;
        return Integer.valueOf(interfaceC5207u.mo3885d(c3613i.m6702e(c3613i.m6703f(interfaceC5207u.mo3886e(m6719d)), true)));
    }

    /* renamed from: c */
    public final Integer m5492c() {
        int length;
        C3613I c3613i = this.f11149c;
        if (c3613i == null) {
            return null;
        }
        int m5505p = m5505p();
        while (true) {
            C3625f c3625f = this.f11147a;
            if (m5505p < c3625f.f13147m.length()) {
                int length2 = this.f11153g.f13147m.length() - 1;
                if (m5505p <= length2) {
                    length2 = m5505p;
                }
                long m6709l = c3613i.m6709l(length2);
                int i8 = C3616L.f13120c;
                int i9 = (int) (m6709l & 4294967295L);
                if (i9 > m5505p) {
                    length = this.f11150d.mo3885d(i9);
                    break;
                }
                m5505p++;
            } else {
                length = c3625f.f13147m.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    /* renamed from: d */
    public final Integer m5493d() {
        int i8;
        C3613I c3613i = this.f11149c;
        if (c3613i == null) {
            return null;
        }
        int m5505p = m5505p();
        while (true) {
            if (m5505p <= 0) {
                i8 = 0;
                break;
            }
            int length = this.f11153g.f13147m.length() - 1;
            if (m5505p <= length) {
                length = m5505p;
            }
            long m6709l = c3613i.m6709l(length);
            int i9 = C3616L.f13120c;
            int i10 = (int) (m6709l >> 32);
            if (i10 < m5505p) {
                i8 = this.f11150d.mo3885d(i10);
                break;
            }
            m5505p--;
        }
        return Integer.valueOf(i8);
    }

    /* renamed from: e */
    public final boolean m5494e() {
        C3613I c3613i = this.f11149c;
        return (c3613i != null ? c3613i.m6707j(m5505p()) : null) != EnumC6306h.f25488n;
    }

    /* renamed from: f */
    public final int m5495f(C3613I c3613i, int i8) {
        int m5505p = m5505p();
        C3124V c3124v = this.f11151e;
        if (c3124v.f11196a == null) {
            c3124v.f11196a = Float.valueOf(c3613i.m6700c(m5505p).f44135a);
        }
        int m6703f = c3613i.m6703f(m5505p) + i8;
        if (m6703f < 0) {
            return 0;
        }
        C3634o c3634o = c3613i.f13106b;
        if (m6703f >= c3634o.f13175f) {
            return this.f11153g.f13147m.length();
        }
        float m6755b = c3634o.m6755b(m6703f) - 1;
        Float f8 = c3124v.f11196a;
        AbstractC5444k.m9025e(f8);
        float floatValue = f8.floatValue();
        if ((m5494e() && floatValue >= c3613i.m6705h(m6703f)) || (!m5494e() && floatValue <= c3613i.m6704g(m6703f))) {
            return c3613i.m6702e(m6703f, true);
        }
        return this.f11150d.mo3885d(c3634o.m6758e(AbstractC10102f.m16042I(f8.floatValue(), m6755b)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
    
        if (r0 == null) goto L9;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m5496g(C1825P0 c1825p0, int i8) {
        C10334d c10334d;
        InterfaceC1041r interfaceC1041r = c1825p0.f6543b;
        if (interfaceC1041r != null) {
            InterfaceC1041r interfaceC1041r2 = c1825p0.f6544c;
            c10334d = interfaceC1041r2 != null ? interfaceC1041r2.mo2082A(interfaceC1041r, true) : null;
        }
        c10334d = C10334d.f44134e;
        long j8 = this.f11154h.f20868b;
        int i9 = C3616L.f13120c;
        int i10 = (int) (j8 & 4294967295L);
        InterfaceC5207u interfaceC5207u = this.f11150d;
        int mo3886e = interfaceC5207u.mo3886e(i10);
        C3613I c3613i = c1825p0.f6542a;
        C10334d m6700c = c3613i.m6700c(mo3886e);
        return interfaceC5207u.mo3885d(c3613i.f13106b.m6758e(AbstractC10102f.m16042I(m6700c.f44135a, (C10336f.m16552b(AbstractC10102f.m16043J(c10334d.m16543d(), c10334d.m16542c())) * i8) + m6700c.f44136b)));
    }

    /* renamed from: h */
    public final void m5497h() {
        C3625f c3625f = this.f11153g;
        C3124V c3124v = this.f11151e;
        c3124v.f11196a = null;
        if (c3625f.f13147m.length() > 0) {
            if (m5494e()) {
                c3124v.f11196a = null;
                if (c3625f.f13147m.length() > 0) {
                    String str = c3625f.f13147m;
                    long j8 = this.f11152f;
                    int i8 = C3616L.f13120c;
                    int m3910m = AbstractC1852d0.m3910m((int) (j8 & 4294967295L), str);
                    if (m3910m != -1) {
                        m5504o(m3910m, m3910m);
                        return;
                    }
                    return;
                }
                return;
            }
            c3124v.f11196a = null;
            if (c3625f.f13147m.length() > 0) {
                String str2 = c3625f.f13147m;
                long j9 = this.f11152f;
                int i9 = C3616L.f13120c;
                int m3907j = AbstractC1852d0.m3907j((int) (j9 & 4294967295L), str2);
                if (m3907j != -1) {
                    m5504o(m3907j, m3907j);
                }
            }
        }
    }

    /* renamed from: i */
    public final void m5498i() {
        this.f11151e.f11196a = null;
        C3625f c3625f = this.f11153g;
        if (c3625f.f13147m.length() > 0) {
            int m6719d = C3616L.m6719d(this.f11152f);
            String str = c3625f.f13147m;
            int m3908k = AbstractC1852d0.m3908k(str, m6719d);
            if (m3908k == C3616L.m6719d(this.f11152f) && m3908k != str.length()) {
                m3908k = AbstractC1852d0.m3908k(str, m3908k + 1);
            }
            m5504o(m3908k, m3908k);
        }
    }

    /* renamed from: j */
    public final void m5499j() {
        this.f11151e.f11196a = null;
        C3625f c3625f = this.f11153g;
        if (c3625f.f13147m.length() > 0) {
            int m6720e = C3616L.m6720e(this.f11152f);
            String str = c3625f.f13147m;
            int m3909l = AbstractC1852d0.m3909l(str, m6720e);
            if (m3909l == C3616L.m6720e(this.f11152f) && m3909l != 0) {
                m3909l = AbstractC1852d0.m3909l(str, m3909l - 1);
            }
            m5504o(m3909l, m3909l);
        }
    }

    /* renamed from: k */
    public final void m5500k() {
        C3625f c3625f = this.f11153g;
        C3124V c3124v = this.f11151e;
        c3124v.f11196a = null;
        if (c3625f.f13147m.length() > 0) {
            if (m5494e()) {
                c3124v.f11196a = null;
                if (c3625f.f13147m.length() > 0) {
                    String str = c3625f.f13147m;
                    long j8 = this.f11152f;
                    int i8 = C3616L.f13120c;
                    int m3907j = AbstractC1852d0.m3907j((int) (j8 & 4294967295L), str);
                    if (m3907j != -1) {
                        m5504o(m3907j, m3907j);
                        return;
                    }
                    return;
                }
                return;
            }
            c3124v.f11196a = null;
            if (c3625f.f13147m.length() > 0) {
                String str2 = c3625f.f13147m;
                long j9 = this.f11152f;
                int i9 = C3616L.f13120c;
                int m3910m = AbstractC1852d0.m3910m((int) (j9 & 4294967295L), str2);
                if (m3910m != -1) {
                    m5504o(m3910m, m3910m);
                }
            }
        }
    }

    /* renamed from: l */
    public final void m5501l() {
        Integer m5491b;
        this.f11151e.f11196a = null;
        if (this.f11153g.f13147m.length() <= 0 || (m5491b = m5491b()) == null) {
            return;
        }
        int intValue = m5491b.intValue();
        m5504o(intValue, intValue);
    }

    /* renamed from: m */
    public final void m5502m() {
        Integer num = null;
        this.f11151e.f11196a = null;
        if (this.f11153g.f13147m.length() > 0) {
            C3613I c3613i = this.f11149c;
            if (c3613i != null) {
                int m6720e = C3616L.m6720e(this.f11152f);
                InterfaceC5207u interfaceC5207u = this.f11150d;
                num = Integer.valueOf(interfaceC5207u.mo3885d(c3613i.m6706i(c3613i.m6703f(interfaceC5207u.mo3886e(m6720e)))));
            }
            if (num != null) {
                int intValue = num.intValue();
                m5504o(intValue, intValue);
            }
        }
    }

    /* renamed from: n */
    public final void m5503n() {
        if (this.f11153g.f13147m.length() > 0) {
            int i8 = C3616L.f13120c;
            this.f11152f = AbstractC3489c.m6471m((int) (this.f11148b >> 32), (int) (this.f11152f & 4294967295L));
        }
    }

    /* renamed from: o */
    public final void m5504o(int i8, int i9) {
        this.f11152f = AbstractC3489c.m6471m(i8, i9);
    }

    /* renamed from: p */
    public final int m5505p() {
        long j8 = this.f11152f;
        int i8 = C3616L.f13120c;
        return this.f11150d.mo3886e((int) (j8 & 4294967295L));
    }
}
