package p410v2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.Locale;
import p008B.AbstractC0203L;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p402u2.C11236h;
import p402u2.C11238j;

/* renamed from: v2.c */
/* loaded from: classes3.dex */
public final class C11458c implements InterfaceC11463h {

    /* renamed from: t */
    public static final int[] f48641t = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: u */
    public static final int[] f48642u = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: m */
    public final C11238j f48643m;

    /* renamed from: n */
    public final boolean f48644n;

    /* renamed from: o */
    public final int f48645o;

    /* renamed from: p */
    public InterfaceC1724I f48646p;

    /* renamed from: q */
    public long f48647q;

    /* renamed from: r */
    public long f48648r;

    /* renamed from: s */
    public int f48649s;

    public C11458c(C11238j c11238j) {
        this.f48643m = c11238j;
        String str = c11238j.f47776c.f18564n;
        str.getClass();
        this.f48644n = "audio/amr-wb".equals(str);
        this.f48645o = c11238j.f47775b;
        this.f48647q = -9223372036854775807L;
        this.f48649s = -1;
        this.f48648r = 0L;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public final void mo55a(long j8) {
        this.f48647q = j8;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public final void mo56b(long j8, long j9) {
        this.f48647q = j8;
        this.f48648r = j9;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public final void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 1);
        this.f48646p = mo233B;
        mo233B.mo298f(this.f48643m.f47776c);
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    public final void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        int m18446a;
        AbstractC3489c.m6427G(this.f48646p);
        int i9 = this.f48649s;
        if (i9 != -1 && i8 != (m18446a = C11236h.m18446a(i9))) {
            String str = AbstractC5617G.f22445a;
            Locale locale = Locale.US;
            AbstractC5622e.m9364k("RtpAmrReader", AbstractC0203L.m510k(m18446a, i8, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", "."));
        }
        c5642y.m9409O(1);
        int m9417k = (c5642y.m9417k() >> 3) & 15;
        boolean z9 = (m9417k >= 0 && m9417k <= 8) || m9417k == 15;
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        boolean z10 = this.f48644n;
        sb.append(z10 ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(m9417k);
        AbstractC3489c.m6488y(sb.toString(), z9);
        int i10 = z10 ? f48642u[m9417k] : f48641t[m9417k];
        int m9410a = c5642y.m9410a();
        AbstractC3489c.m6488y("compound payload not supported currently", m9410a == i10);
        this.f48646p.mo296d(m9410a, c5642y);
        this.f48646p.mo294b(AbstractC6581D.m11773A(this.f48648r, j8, this.f48647q, this.f48645o), 1, m9410a, 0, null);
        this.f48649s = i8;
    }
}
