package p371q3;

import java.math.RoundingMode;
import p072I2.C1740l;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p172U1.AbstractC4668T;
import p172U1.C4670V;
import p172U1.C4709r;
import p172U1.C4711s;
import p189W0.C5197k;
import p199X1.AbstractC5617G;

/* renamed from: q3.c */
/* loaded from: classes3.dex */
public final class C10695c implements InterfaceC10694b {

    /* renamed from: a */
    public final InterfaceC1745q f45558a;

    /* renamed from: b */
    public final InterfaceC1724I f45559b;

    /* renamed from: c */
    public final C5197k f45560c;

    /* renamed from: d */
    public final C4711s f45561d;

    /* renamed from: e */
    public final int f45562e;

    /* renamed from: f */
    public long f45563f;

    /* renamed from: g */
    public int f45564g;

    /* renamed from: h */
    public long f45565h;

    public C10695c(InterfaceC1745q interfaceC1745q, InterfaceC1724I interfaceC1724I, C5197k c5197k, String str, int i8) {
        this.f45558a = interfaceC1745q;
        this.f45559b = interfaceC1724I;
        this.f45560c = c5197k;
        int i9 = c5197k.f20937e;
        int i10 = c5197k.f20934b;
        int i11 = (i9 * i10) / 8;
        int i12 = c5197k.f20936d;
        if (i12 != i11) {
            throw C4670V.m7743a(null, "Expected block size: " + i11 + "; got: " + i12);
        }
        int i13 = c5197k.f20935c;
        int i14 = i13 * i11;
        int i15 = i14 * 8;
        int max = Math.max(i11, i14 / 10);
        this.f45562e = max;
        C4709r c4709r = new C4709r();
        c4709r.f18479l = AbstractC4668T.m7742q("audio/wav");
        c4709r.f18480m = AbstractC4668T.m7742q(str);
        c4709r.f18475h = i15;
        c4709r.f18476i = i15;
        c4709r.f18481n = max;
        c4709r.f18458E = i10;
        c4709r.f18459F = i13;
        c4709r.f18460G = i8;
        this.f45561d = new C4711s(c4709r);
    }

    @Override // p371q3.InterfaceC10694b
    /* renamed from: a */
    public final void mo17180a(int i8, long j8) {
        this.f45558a.mo239K(new C10698f(this.f45560c, 1, i8, j8));
        this.f45559b.mo298f(this.f45561d);
    }

    @Override // p371q3.InterfaceC10694b
    /* renamed from: b */
    public final boolean mo17181b(C1740l c1740l, long j8) {
        int i8;
        int i9;
        long j9 = j8;
        while (j9 > 0 && (i8 = this.f45564g) < (i9 = this.f45562e)) {
            int mo293a = this.f45559b.mo293a(c1740l, (int) Math.min(i9 - i8, j9), true);
            if (mo293a == -1) {
                j9 = 0;
            } else {
                this.f45564g += mo293a;
                j9 -= mo293a;
            }
        }
        C5197k c5197k = this.f45560c;
        int i10 = this.f45564g;
        int i11 = c5197k.f20936d;
        int i12 = i10 / i11;
        if (i12 > 0) {
            long j10 = this.f45563f;
            long j11 = this.f45565h;
            long j12 = c5197k.f20935c;
            String str = AbstractC5617G.f22445a;
            long m9293f0 = j10 + AbstractC5617G.m9293f0(j11, 1000000L, j12, RoundingMode.DOWN);
            int i13 = i12 * i11;
            int i14 = this.f45564g - i13;
            this.f45559b.mo294b(m9293f0, 1, i13, i14, null);
            this.f45565h += i12;
            this.f45564g = i14;
        }
        return j9 <= 0;
    }

    @Override // p371q3.InterfaceC10694b
    /* renamed from: c */
    public final void mo17182c(long j8) {
        this.f45563f = j8;
        this.f45564g = 0;
        this.f45565h = 0L;
    }
}
