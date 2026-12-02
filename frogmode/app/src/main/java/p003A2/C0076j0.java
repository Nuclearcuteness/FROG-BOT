package p003A2;

import p037E2.C0719a;
import p072I2.C1740l;
import p072I2.C1748t;
import p072I2.C1749u;
import p072I2.InterfaceC1718C;
import p095L.C2770w;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p255d3.InterfaceC6830g;

/* renamed from: A2.j0 */
/* loaded from: classes3.dex */
public final class C0076j0 implements InterfaceC6830g {

    /* renamed from: m */
    public long f265m;

    /* renamed from: n */
    public long f266n;

    /* renamed from: o */
    public Object f267o;

    /* renamed from: p */
    public Object f268p;

    public C0076j0(int i8, long j8) {
        AbstractC3489c.m6426F(((C0719a) this.f267o) == null);
        this.f265m = j8;
        this.f266n = j8 + i8;
    }

    @Override // p255d3.InterfaceC6830g
    /* renamed from: Z */
    public void mo265Z(long j8) {
        long[] jArr = (long[]) ((C2770w) this.f268p).f9798n;
        this.f266n = jArr[AbstractC5617G.m9290e(jArr, j8, true)];
    }

    @Override // p255d3.InterfaceC6830g
    /* renamed from: q */
    public long mo266q(C1740l c1740l) {
        long j8 = this.f266n;
        if (j8 < 0) {
            return -1L;
        }
        long j9 = -(j8 + 2);
        this.f266n = -1L;
        return j9;
    }

    @Override // p255d3.InterfaceC6830g
    /* renamed from: s */
    public InterfaceC1718C mo267s() {
        AbstractC3489c.m6426F(this.f265m != -1);
        return new C1748t((C1749u) this.f267o, this.f265m, 0);
    }

    public C0076j0(long j8, long j9, String str, byte[] bArr) {
        this.f267o = str;
        this.f268p = bArr;
        this.f265m = j8;
        this.f266n = j9;
    }
}
