package p410v2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import p008B.AbstractC0203L;
import p072I2.AbstractC1730b;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.C4709r;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p271f3.AbstractC7166j;
import p402u2.C11236h;
import p402u2.C11238j;

/* renamed from: v2.g */
/* loaded from: classes3.dex */
public final class C11462g implements InterfaceC11463h {

    /* renamed from: m */
    public final C11238j f48681m;

    /* renamed from: n */
    public InterfaceC1724I f48682n;

    /* renamed from: p */
    public long f48684p;

    /* renamed from: r */
    public boolean f48686r;

    /* renamed from: s */
    public boolean f48687s;

    /* renamed from: o */
    public long f48683o = -1;

    /* renamed from: q */
    public int f48685q = -1;

    public C11462g(C11238j c11238j) {
        this.f48681m = c11238j;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public final void mo55a(long j8) {
        this.f48683o = j8;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public final void mo56b(long j8, long j9) {
        this.f48683o = j8;
        this.f48684p = j9;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public final void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 1);
        this.f48682n = mo233B;
        mo233B.mo298f(this.f48681m.f47776c);
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    public final void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        AbstractC3489c.m6427G(this.f48682n);
        if (!this.f48686r) {
            int i9 = c5642y.f22536b;
            AbstractC3489c.m6488y("ID Header has insufficient data", c5642y.f22537c > 18);
            AbstractC3489c.m6488y("ID Header missing", c5642y.m9432z(8, StandardCharsets.UTF_8).equals("OpusHead"));
            AbstractC3489c.m6488y("version number must always be 1", c5642y.m9396B() == 1);
            c5642y.m9408N(i9);
            ArrayList m3793c = AbstractC1730b.m3793c(c5642y.f22535a);
            C4709r m7810a = this.f48681m.f47776c.m7810a();
            m7810a.f18483p = m3793c;
            AbstractC7166j.m12523q(m7810a, this.f48682n);
            this.f48686r = true;
        } else if (this.f48687s) {
            int m18446a = C11236h.m18446a(this.f48685q);
            if (i8 != m18446a) {
                String str = AbstractC5617G.f22445a;
                Locale locale = Locale.US;
                AbstractC5622e.m9364k("RtpOpusReader", AbstractC0203L.m510k(m18446a, i8, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", "."));
            }
            int m9410a = c5642y.m9410a();
            this.f48682n.mo296d(m9410a, c5642y);
            this.f48682n.mo294b(AbstractC6581D.m11773A(this.f48684p, j8, this.f48683o, 48000), 1, m9410a, 0, null);
        } else {
            AbstractC3489c.m6488y("Comment Header has insufficient data", c5642y.f22537c >= 8);
            AbstractC3489c.m6488y("Comment Header should follow ID Header", c5642y.m9432z(8, StandardCharsets.UTF_8).equals("OpusTags"));
            this.f48687s = true;
        }
        this.f48685q = i8;
    }
}
