package p072I2;

import p018C0.C0428b;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: I2.z */
/* loaded from: classes3.dex */
public final class C1754z implements InterfaceC1718C {

    /* renamed from: a */
    public final C0428b f6274a;

    /* renamed from: b */
    public final C0428b f6275b;

    /* renamed from: c */
    public long f6276c;

    public C1754z(long j8, long[] jArr, long[] jArr2) {
        AbstractC3489c.m6489z(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f6274a = new C0428b(length);
            this.f6275b = new C0428b(length);
        } else {
            int i8 = length + 1;
            C0428b c0428b = new C0428b(i8);
            this.f6274a = c0428b;
            C0428b c0428b2 = new C0428b(i8);
            this.f6275b = c0428b2;
            c0428b.m1011a(0L);
            c0428b2.m1011a(0L);
        }
        this.f6274a.m1013c(jArr);
        this.f6275b.m1013c(jArr2);
        this.f6276c = j8;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return this.f6275b.f1522a > 0;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        C0428b c0428b = this.f6275b;
        if (c0428b.f1522a == 0) {
            C1719D c1719d = C1719D.f6114c;
            return new C1717B(c1719d, c1719d);
        }
        int m9284b = AbstractC5617G.m9284b(c0428b, j8);
        long m1016f = c0428b.m1016f(m9284b);
        C0428b c0428b2 = this.f6274a;
        C1719D c1719d2 = new C1719D(m1016f, c0428b2.m1016f(m9284b));
        if (m1016f == j8 || m9284b == c0428b.f1522a - 1) {
            return new C1717B(c1719d2, c1719d2);
        }
        int i8 = m9284b + 1;
        return new C1717B(c1719d2, new C1719D(c0428b.m1016f(i8), c0428b2.m1016f(i8)));
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return this.f6276c;
    }
}
