package p362p3;

import java.util.List;
import p072I2.C1726K;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p199X1.C5642y;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: p3.d */
/* loaded from: classes3.dex */
public final class C10590d implements InterfaceC1743o {

    /* renamed from: c */
    public final C5642y f45001c;

    /* renamed from: d */
    public final C1726K f45002d;

    /* renamed from: e */
    public InterfaceC1745q f45003e;

    /* renamed from: f */
    public long f45004f;

    /* renamed from: h */
    public boolean f45006h;

    /* renamed from: i */
    public boolean f45007i;

    /* renamed from: a */
    public final C10591e f44999a = new C10591e(0, null, "audio/mp4a-latm", true);

    /* renamed from: b */
    public final C5642y f45000b = new C5642y(2048);

    /* renamed from: g */
    public long f45005g = -1;

    public C10590d() {
        C5642y c5642y = new C5642y(10);
        this.f45001c = c5642y;
        byte[] bArr = c5642y.f22535a;
        this.f45002d = new C1726K(bArr.length, bArr);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        this.f45006h = false;
        this.f44999a.mo17108a();
        this.f45004f = j9;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        C1740l c1740l = (C1740l) interfaceC1744p;
        int i8 = 0;
        while (true) {
            C5642y c5642y = this.f45001c;
            c1740l.mo1735F(c5642y.f22535a, 0, 10, false);
            c5642y.m9408N(0);
            if (c5642y.m9399E() != 4801587) {
                break;
            }
            c5642y.m9409O(3);
            int m9395A = c5642y.m9395A();
            i8 += m9395A + 10;
            c1740l.m3819a(m9395A, false);
        }
        c1740l.f6226r = 0;
        c1740l.m3819a(i8, false);
        if (this.f45005g == -1) {
            this.f45005g = i8;
        }
        int i9 = i8;
        int i10 = 0;
        int i11 = 0;
        do {
            C5642y c5642y2 = this.f45001c;
            c1740l.mo1735F(c5642y2.f22535a, 0, 2, false);
            c5642y2.m9408N(0);
            if ((c5642y2.m9402H() & 65526) == 65520) {
                i10++;
                if (i10 >= 4 && i11 > 188) {
                    return true;
                }
                c1740l.mo1735F(c5642y2.f22535a, 0, 4, false);
                C1726K c1726k = this.f45002d;
                c1726k.m3784q(14);
                int m3776i = c1726k.m3776i(13);
                if (m3776i <= 6) {
                    i9++;
                    c1740l.f6226r = 0;
                    c1740l.m3819a(i9, false);
                } else {
                    c1740l.m3819a(m3776i - 6, false);
                    i11 += m3776i;
                }
            } else {
                i9++;
                c1740l.f6226r = 0;
                c1740l.m3819a(i9, false);
            }
            i10 = 0;
            i11 = 0;
        } while (i9 - i8 < 8192);
        return false;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        this.f45003e = interfaceC1745q;
        this.f44999a.mo17112f(interfaceC1745q, new C10585F(0, 1));
        interfaceC1745q.mo243i();
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        AbstractC3489c.m6427G(this.f45003e);
        long j8 = ((C1740l) interfaceC1744p).f6223o;
        C5642y c5642y = this.f45000b;
        int mo343N = ((C1740l) interfaceC1744p).mo343N(c5642y.f22535a, 0, 2048);
        boolean z8 = mo343N == -1;
        if (!this.f45007i) {
            this.f45003e.mo239K(new C1748t(-9223372036854775807L));
            this.f45007i = true;
        }
        if (z8) {
            return -1;
        }
        c5642y.m9408N(0);
        c5642y.m9407M(mo343N);
        boolean z9 = this.f45006h;
        C10591e c10591e = this.f44999a;
        if (!z9) {
            c10591e.f45029u = this.f45004f;
            this.f45006h = true;
        }
        c10591e.mo17109c(c5642y);
        return 0;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
