package p410v2;

import com.google.android.gms.internal.cast.AbstractC6581D;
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

/* renamed from: v2.i */
/* loaded from: classes3.dex */
public final class C11464i implements InterfaceC11463h {

    /* renamed from: m */
    public final C11238j f48688m;

    /* renamed from: n */
    public InterfaceC1724I f48689n;

    /* renamed from: o */
    public long f48690o = -9223372036854775807L;

    /* renamed from: p */
    public int f48691p = -1;

    /* renamed from: q */
    public int f48692q = -1;

    /* renamed from: r */
    public long f48693r = -9223372036854775807L;

    /* renamed from: s */
    public long f48694s = 0;

    /* renamed from: t */
    public boolean f48695t;

    /* renamed from: u */
    public boolean f48696u;

    /* renamed from: v */
    public boolean f48697v;

    public C11464i(C11238j c11238j) {
        this.f48688m = c11238j;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public final void mo55a(long j8) {
        AbstractC3489c.m6426F(this.f48690o == -9223372036854775807L);
        this.f48690o = j8;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public final void mo56b(long j8, long j9) {
        this.f48690o = j8;
        this.f48692q = -1;
        this.f48694s = j9;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public final void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 2);
        this.f48689n = mo233B;
        mo233B.mo298f(this.f48688m.f47776c);
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    public final void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        AbstractC3489c.m6427G(this.f48689n);
        int m9396B = c5642y.m9396B();
        if ((m9396B & 16) == 16 && (m9396B & 7) == 0) {
            if (this.f48695t && this.f48692q > 0) {
                InterfaceC1724I interfaceC1724I = this.f48689n;
                interfaceC1724I.getClass();
                interfaceC1724I.mo294b(this.f48693r, this.f48696u ? 1 : 0, this.f48692q, 0, null);
                this.f48692q = -1;
                this.f48693r = -9223372036854775807L;
                this.f48695t = false;
            }
            this.f48695t = true;
        } else {
            if (!this.f48695t) {
                AbstractC5622e.m9364k("RtpVP8Reader", "RTP packet is not the start of a new VP8 partition, skipping.");
                return;
            }
            int m18446a = C11236h.m18446a(this.f48691p);
            if (i8 < m18446a) {
                String str = AbstractC5617G.f22445a;
                Locale locale = Locale.US;
                AbstractC5622e.m9364k("RtpVP8Reader", AbstractC0203L.m510k(m18446a, i8, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                return;
            }
        }
        if ((m9396B & 128) != 0) {
            int m9396B2 = c5642y.m9396B();
            if ((m9396B2 & 128) != 0 && (c5642y.m9396B() & 128) != 0) {
                c5642y.m9409O(1);
            }
            if ((m9396B2 & 64) != 0) {
                c5642y.m9409O(1);
            }
            if ((m9396B2 & 32) != 0 || (16 & m9396B2) != 0) {
                c5642y.m9409O(1);
            }
        }
        if (this.f48692q == -1 && this.f48695t) {
            this.f48696u = (c5642y.m9417k() & 1) == 0;
        }
        if (!this.f48697v) {
            int i9 = c5642y.f22536b;
            c5642y.m9408N(i9 + 6);
            int m9427u = c5642y.m9427u() & 16383;
            int m9427u2 = c5642y.m9427u() & 16383;
            c5642y.m9408N(i9);
            C4711s c4711s = this.f48688m.f47776c;
            if (m9427u != c4711s.f18571u || m9427u2 != c4711s.f18572v) {
                InterfaceC1724I interfaceC1724I2 = this.f48689n;
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18487t = m9427u;
                m7810a.f18488u = m9427u2;
                AbstractC7166j.m12523q(m7810a, interfaceC1724I2);
            }
            this.f48697v = true;
        }
        int m9410a = c5642y.m9410a();
        this.f48689n.mo296d(m9410a, c5642y);
        int i10 = this.f48692q;
        if (i10 == -1) {
            this.f48692q = m9410a;
        } else {
            this.f48692q = i10 + m9410a;
        }
        this.f48693r = AbstractC6581D.m11773A(this.f48694s, j8, this.f48690o, 90000);
        if (z8) {
            InterfaceC1724I interfaceC1724I3 = this.f48689n;
            interfaceC1724I3.getClass();
            interfaceC1724I3.mo294b(this.f48693r, this.f48696u ? 1 : 0, this.f48692q, 0, null);
            this.f48692q = -1;
            this.f48693r = -9223372036854775807L;
            this.f48695t = false;
        }
        this.f48691p = i8;
    }
}
