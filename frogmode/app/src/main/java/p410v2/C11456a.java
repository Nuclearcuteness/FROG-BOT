package p410v2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.math.RoundingMode;
import p072I2.C1726K;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p402u2.C11238j;

/* renamed from: v2.a */
/* loaded from: classes3.dex */
public final class C11456a implements InterfaceC11463h {

    /* renamed from: m */
    public final C11238j f48625m;

    /* renamed from: n */
    public final C1726K f48626n = new C1726K();

    /* renamed from: o */
    public final int f48627o;

    /* renamed from: p */
    public final int f48628p;

    /* renamed from: q */
    public final int f48629q;

    /* renamed from: r */
    public final int f48630r;

    /* renamed from: s */
    public long f48631s;

    /* renamed from: t */
    public InterfaceC1724I f48632t;

    /* renamed from: u */
    public long f48633u;

    public C11456a(C11238j c11238j) {
        this.f48625m = c11238j;
        this.f48627o = c11238j.f47775b;
        String str = (String) c11238j.f47777d.get("mode");
        str.getClass();
        if (AbstractC6581D.m11792q(str, "AAC-hbr")) {
            this.f48628p = 13;
            this.f48629q = 3;
        } else {
            if (!AbstractC6581D.m11792q(str, "AAC-lbr")) {
                throw new UnsupportedOperationException("AAC mode not supported");
            }
            this.f48628p = 6;
            this.f48629q = 2;
        }
        this.f48630r = this.f48629q + this.f48628p;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public final void mo55a(long j8) {
        this.f48631s = j8;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public final void mo56b(long j8, long j9) {
        this.f48631s = j8;
        this.f48633u = j9;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public final void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 1);
        this.f48632t = mo233B;
        mo233B.mo298f(this.f48625m.f47776c);
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    public final void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        this.f48632t.getClass();
        short m9431y = c5642y.m9431y();
        int i9 = m9431y / this.f48630r;
        long m11773A = AbstractC6581D.m11773A(this.f48633u, j8, this.f48631s, this.f48627o);
        C1726K c1726k = this.f48626n;
        c1726k.m3783p(c5642y);
        int i10 = this.f48629q;
        int i11 = this.f48628p;
        if (i9 == 1) {
            int m3776i = c1726k.m3776i(i11);
            c1726k.m3787t(i10);
            this.f48632t.mo296d(c5642y.m9410a(), c5642y);
            if (z8) {
                this.f48632t.mo294b(m11773A, 1, m3776i, 0, null);
                return;
            }
            return;
        }
        c5642y.m9409O((m9431y + 7) / 8);
        long j9 = m11773A;
        for (int i12 = 0; i12 < i9; i12++) {
            int m3776i2 = c1726k.m3776i(i11);
            c1726k.m3787t(i10);
            this.f48632t.mo296d(m3776i2, c5642y);
            this.f48632t.mo294b(j9, 1, m3776i2, 0, null);
            j9 += AbstractC5617G.m9293f0(i9, 1000000L, this.f48627o, RoundingMode.DOWN);
        }
    }
}
