package p089K2;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.math.RoundingMode;
import p072I2.C1717B;
import p072I2.C1719D;
import p072I2.InterfaceC1724I;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: K2.e */
/* loaded from: classes3.dex */
public final class C1980e {

    /* renamed from: a */
    public final C1979d f7152a;

    /* renamed from: b */
    public final InterfaceC1724I f7153b;

    /* renamed from: c */
    public final int f7154c;

    /* renamed from: d */
    public final int f7155d;

    /* renamed from: e */
    public final long f7156e;

    /* renamed from: f */
    public int f7157f;

    /* renamed from: g */
    public int f7158g;

    /* renamed from: h */
    public int f7159h;

    /* renamed from: i */
    public int f7160i;

    /* renamed from: j */
    public int f7161j;

    /* renamed from: k */
    public int f7162k;

    /* renamed from: l */
    public long f7163l;

    /* renamed from: m */
    public long[] f7164m;

    /* renamed from: n */
    public int[] f7165n;

    public C1980e(int i8, C1979d c1979d, InterfaceC1724I interfaceC1724I) {
        this.f7152a = c1979d;
        int m4133a = c1979d.m4133a();
        boolean z8 = true;
        if (m4133a != 1 && m4133a != 2) {
            z8 = false;
        }
        AbstractC3489c.m6489z(z8);
        int i9 = (((i8 % 10) + 48) << 8) | ((i8 / 10) + 48);
        this.f7154c = (m4133a == 2 ? 1667497984 : 1651965952) | i9;
        int i10 = c1979d.f7149d;
        long j8 = c1979d.f7147b * 1000000;
        long j9 = c1979d.f7148c;
        String str = AbstractC5617G.f22445a;
        this.f7156e = AbstractC5617G.m9293f0(i10, j8, j9, RoundingMode.DOWN);
        this.f7153b = interfaceC1724I;
        this.f7155d = m4133a == 2 ? i9 | 1650720768 : -1;
        this.f7163l = -1L;
        this.f7164m = new long[Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN];
        this.f7165n = new int[Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN];
        this.f7157f = i10;
    }

    /* renamed from: a */
    public final C1719D m4134a(int i8) {
        return new C1719D(((this.f7156e * 1) / this.f7157f) * this.f7165n[i8], this.f7164m[i8]);
    }

    /* renamed from: b */
    public final C1717B m4135b(long j8) {
        if (this.f7162k == 0) {
            C1719D c1719d = new C1719D(0L, this.f7163l);
            return new C1717B(c1719d, c1719d);
        }
        int i8 = (int) (j8 / ((this.f7156e * 1) / this.f7157f));
        int m9288d = AbstractC5617G.m9288d(this.f7165n, i8, true, true);
        if (this.f7165n[m9288d] == i8) {
            C1719D m4134a = m4134a(m9288d);
            return new C1717B(m4134a, m4134a);
        }
        C1719D m4134a2 = m4134a(m9288d);
        int i9 = m9288d + 1;
        return i9 < this.f7164m.length ? new C1717B(m4134a2, m4134a(i9)) : new C1717B(m4134a2, m4134a2);
    }
}
