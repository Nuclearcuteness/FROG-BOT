package p410v2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p072I2.C1726K;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p301i6.AbstractC8321U;
import p349o.AbstractC10303E;
import p402u2.C11236h;
import p402u2.C11238j;

/* renamed from: v2.f */
/* loaded from: classes3.dex */
public final class C11461f implements InterfaceC11463h {

    /* renamed from: m */
    public final C11238j f48673m;

    /* renamed from: n */
    public final int f48674n;

    /* renamed from: o */
    public InterfaceC1724I f48675o;

    /* renamed from: p */
    public long f48676p;

    /* renamed from: q */
    public int f48677q;

    /* renamed from: r */
    public int f48678r;

    /* renamed from: s */
    public long f48679s;

    /* renamed from: t */
    public long f48680t;

    public C11461f(C11238j c11238j) {
        this.f48673m = c11238j;
        try {
            this.f48674n = m18689c(c11238j.f47777d);
            this.f48676p = -9223372036854775807L;
            this.f48677q = -1;
            this.f48678r = 0;
            this.f48679s = 0L;
            this.f48680t = -9223372036854775807L;
        } catch (C4670V e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    /* renamed from: c */
    public static int m18689c(AbstractC8321U abstractC8321U) {
        String str = (String) abstractC8321U.get("config");
        int i8 = 0;
        i8 = 0;
        if (str != null && str.length() % 2 == 0) {
            byte[] m9317w = AbstractC5617G.m9317w(str);
            C1726K c1726k = new C1726K(m9317w.length, m9317w);
            int m3776i = c1726k.m3776i(1);
            if (m3776i != 0) {
                throw new C4670V(AbstractC10303E.m16467u(m3776i, "unsupported audio mux version: "), null, true, 0);
            }
            AbstractC3489c.m6488y("Only supports allStreamsSameTimeFraming.", c1726k.m3776i(1) == 1);
            int m3776i2 = c1726k.m3776i(6);
            AbstractC3489c.m6488y("Only suppors one program.", c1726k.m3776i(4) == 0);
            AbstractC3489c.m6488y("Only suppors one layer.", c1726k.m3776i(3) == 0);
            i8 = m3776i2;
        }
        return i8 + 1;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public final void mo55a(long j8) {
        AbstractC3489c.m6426F(this.f48676p == -9223372036854775807L);
        this.f48676p = j8;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public final void mo56b(long j8, long j9) {
        this.f48676p = j8;
        this.f48678r = 0;
        this.f48679s = j9;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public final void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 2);
        this.f48675o = mo233B;
        String str = AbstractC5617G.f22445a;
        mo233B.mo298f(this.f48673m.f47776c);
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    public final void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        AbstractC3489c.m6427G(this.f48675o);
        int m18446a = C11236h.m18446a(this.f48677q);
        if (this.f48678r > 0 && m18446a < i8) {
            InterfaceC1724I interfaceC1724I = this.f48675o;
            interfaceC1724I.getClass();
            interfaceC1724I.mo294b(this.f48680t, 1, this.f48678r, 0, null);
            this.f48678r = 0;
            this.f48680t = -9223372036854775807L;
        }
        for (int i9 = 0; i9 < this.f48674n; i9++) {
            int i10 = 0;
            while (c5642y.f22536b < c5642y.f22537c) {
                int m9396B = c5642y.m9396B();
                i10 += m9396B;
                if (m9396B != 255) {
                    break;
                }
            }
            this.f48675o.mo296d(i10, c5642y);
            this.f48678r += i10;
        }
        this.f48680t = AbstractC6581D.m11773A(this.f48679s, j8, this.f48676p, this.f48673m.f47775b);
        if (z8) {
            InterfaceC1724I interfaceC1724I2 = this.f48675o;
            interfaceC1724I2.getClass();
            interfaceC1724I2.mo294b(this.f48680t, 1, this.f48678r, 0, null);
            this.f48678r = 0;
            this.f48680t = -9223372036854775807L;
        }
        this.f48677q = i8;
    }
}
