package p410v2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p072I2.C1731c;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p402u2.C11238j;

/* renamed from: v2.b */
/* loaded from: classes3.dex */
public final class C11457b implements InterfaceC11463h {

    /* renamed from: m */
    public final C11238j f48634m;

    /* renamed from: o */
    public InterfaceC1724I f48636o;

    /* renamed from: p */
    public int f48637p;

    /* renamed from: r */
    public long f48639r;

    /* renamed from: s */
    public long f48640s;

    /* renamed from: n */
    public final C1726K f48635n = new C1726K();

    /* renamed from: q */
    public long f48638q = -9223372036854775807L;

    public C11457b(C11238j c11238j) {
        this.f48634m = c11238j;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public final void mo55a(long j8) {
        AbstractC3489c.m6426F(this.f48638q == -9223372036854775807L);
        this.f48638q = j8;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public final void mo56b(long j8, long j9) {
        this.f48638q = j8;
        this.f48640s = j9;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public final void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 1);
        this.f48636o = mo233B;
        mo233B.mo298f(this.f48634m.f47776c);
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    public final void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        int m9396B = c5642y.m9396B() & 3;
        int m9396B2 = c5642y.m9396B() & 255;
        long m11773A = AbstractC6581D.m11773A(this.f48640s, j8, this.f48638q, this.f48634m.f47775b);
        if (m9396B != 0) {
            if (m9396B == 1 || m9396B == 2) {
                int i9 = this.f48637p;
                if (i9 > 0) {
                    InterfaceC1724I interfaceC1724I = this.f48636o;
                    String str = AbstractC5617G.f22445a;
                    interfaceC1724I.mo294b(this.f48639r, 1, i9, 0, null);
                    this.f48637p = 0;
                }
            } else if (m9396B != 3) {
                throw new IllegalArgumentException(String.valueOf(m9396B));
            }
            int m9410a = c5642y.m9410a();
            InterfaceC1724I interfaceC1724I2 = this.f48636o;
            interfaceC1724I2.getClass();
            interfaceC1724I2.mo296d(m9410a, c5642y);
            int i10 = this.f48637p + m9410a;
            this.f48637p = i10;
            this.f48639r = m11773A;
            if (z8 && m9396B == 3) {
                InterfaceC1724I interfaceC1724I3 = this.f48636o;
                String str2 = AbstractC5617G.f22445a;
                interfaceC1724I3.mo294b(m11773A, 1, i10, 0, null);
                this.f48637p = 0;
                return;
            }
            return;
        }
        int i11 = this.f48637p;
        if (i11 > 0) {
            InterfaceC1724I interfaceC1724I4 = this.f48636o;
            String str3 = AbstractC5617G.f22445a;
            interfaceC1724I4.mo294b(this.f48639r, 1, i11, 0, null);
            this.f48637p = 0;
        }
        if (m9396B2 == 1) {
            int m9410a2 = c5642y.m9410a();
            InterfaceC1724I interfaceC1724I5 = this.f48636o;
            interfaceC1724I5.getClass();
            interfaceC1724I5.mo296d(m9410a2, c5642y);
            InterfaceC1724I interfaceC1724I6 = this.f48636o;
            String str4 = AbstractC5617G.f22445a;
            interfaceC1724I6.mo294b(m11773A, 1, m9410a2, 0, null);
            return;
        }
        byte[] bArr = c5642y.f22535a;
        C1726K c1726k = this.f48635n;
        c1726k.getClass();
        c1726k.m3782o(bArr.length, bArr);
        c1726k.m3788u(2);
        long j9 = m11773A;
        for (int i12 = 0; i12 < m9396B2; i12++) {
            C1731c m3806p = AbstractC1730b.m3806p(c1726k);
            InterfaceC1724I interfaceC1724I7 = this.f48636o;
            interfaceC1724I7.getClass();
            int i13 = m3806p.f6174c;
            interfaceC1724I7.mo296d(i13, c5642y);
            InterfaceC1724I interfaceC1724I8 = this.f48636o;
            String str5 = AbstractC5617G.f22445a;
            interfaceC1724I8.mo294b(j9, 1, m3806p.f6174c, 0, null);
            j9 += (m3806p.f6175d / m3806p.f6172a) * 1000000;
            c1726k.m3788u(i13);
        }
    }
}
