package p255d3;

import java.math.BigInteger;
import p072I2.C1717B;
import p072I2.C1719D;
import p072I2.InterfaceC1718C;
import p199X1.AbstractC5617G;

/* renamed from: d3.a */
/* loaded from: classes3.dex */
public final class C6824a implements InterfaceC1718C {

    /* renamed from: a */
    public final /* synthetic */ C6825b f27312a;

    public C6824a(C6825b c6825b) {
        this.f27312a = c6825b;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return true;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        C6825b c6825b = this.f27312a;
        BigInteger valueOf = BigInteger.valueOf((c6825b.f27316p.f27353i * j8) / 1000000);
        long j9 = c6825b.f27315o;
        long j10 = c6825b.f27314n;
        C1719D c1719d = new C1719D(j8, AbstractC5617G.m9300j((valueOf.multiply(BigInteger.valueOf(j9 - j10)).divide(BigInteger.valueOf(c6825b.f27318r)).longValue() + j10) - 30000, c6825b.f27314n, j9 - 1));
        return new C1717B(c1719d, c1719d);
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return (this.f27312a.f27318r * 1000000) / r0.f27316p.f27353i;
    }
}
