package p072I2;

import p089K2.C1977b;
import p089K2.C1980e;
import p095L.C2770w;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: I2.t */
/* loaded from: classes3.dex */
public class C1748t implements InterfaceC1718C {

    /* renamed from: a */
    public final /* synthetic */ int f6239a;

    /* renamed from: b */
    public final long f6240b;

    /* renamed from: c */
    public final Object f6241c;

    public /* synthetic */ C1748t(Object obj, long j8, int i8) {
        this.f6239a = i8;
        this.f6241c = obj;
        this.f6240b = j8;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        switch (this.f6239a) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        switch (this.f6239a) {
            case 0:
                C1749u c1749u = (C1749u) this.f6241c;
                AbstractC3489c.m6427G(c1749u.f6252k);
                C2770w c2770w = c1749u.f6252k;
                long[] jArr = (long[]) c2770w.f9798n;
                int m9290e = AbstractC5617G.m9290e(jArr, AbstractC5617G.m9300j((c1749u.f6246e * j8) / 1000000, 0L, c1749u.f6251j - 1), false);
                long j9 = m9290e == -1 ? 0L : jArr[m9290e];
                long[] jArr2 = (long[]) c2770w.f9799o;
                long j10 = m9290e != -1 ? jArr2[m9290e] : 0L;
                int i8 = c1749u.f6246e;
                long j11 = (j9 * 1000000) / i8;
                long j12 = this.f6240b;
                C1719D c1719d = new C1719D(j11, j10 + j12);
                if (j11 == j8 || m9290e == jArr.length - 1) {
                    return new C1717B(c1719d, c1719d);
                }
                int i9 = m9290e + 1;
                return new C1717B(c1719d, new C1719D((jArr[i9] * 1000000) / i8, j12 + jArr2[i9]));
            case 1:
                return (C1717B) this.f6241c;
            default:
                C1977b c1977b = (C1977b) this.f6241c;
                C1717B m4135b = c1977b.f7135i[0].m4135b(j8);
                int i10 = 1;
                while (true) {
                    C1980e[] c1980eArr = c1977b.f7135i;
                    if (i10 >= c1980eArr.length) {
                        return m4135b;
                    }
                    C1717B m4135b2 = c1980eArr[i10].m4135b(j8);
                    if (m4135b2.f6112a.f6116b < m4135b.f6112a.f6116b) {
                        m4135b = m4135b2;
                    }
                    i10++;
                }
        }
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        switch (this.f6239a) {
        }
        return this.f6240b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1748t(long j8) {
        this(j8, 0L);
        this.f6239a = 1;
    }

    public C1748t(long j8, long j9) {
        this.f6239a = 1;
        this.f6240b = j8;
        C1719D c1719d = j9 == 0 ? C1719D.f6114c : new C1719D(0L, j9);
        this.f6241c = new C1717B(c1719d, c1719d);
    }
}
