package p237b3;

import p072I2.C1717B;
import p072I2.C1719D;
import p199X1.AbstractC5617G;

/* renamed from: b3.g */
/* loaded from: classes3.dex */
public final class C6344g implements InterfaceC6343f {

    /* renamed from: a */
    public final long[] f25629a;

    /* renamed from: b */
    public final long[] f25630b;

    /* renamed from: c */
    public final long f25631c;

    /* renamed from: d */
    public final long f25632d;

    /* renamed from: e */
    public final int f25633e;

    public C6344g(long[] jArr, long[] jArr2, long j8, long j9, long j10, int i8) {
        this.f25629a = jArr;
        this.f25630b = jArr2;
        this.f25631c = j8;
        this.f25632d = j10;
        this.f25633e = i8;
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: c */
    public final long mo10937c(long j8) {
        return this.f25629a[AbstractC5617G.m9290e(this.f25630b, j8, true)];
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: e */
    public final long mo10938e() {
        return this.f25632d;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return true;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        long[] jArr = this.f25629a;
        int m9290e = AbstractC5617G.m9290e(jArr, j8, true);
        long j9 = jArr[m9290e];
        long[] jArr2 = this.f25630b;
        C1719D c1719d = new C1719D(j9, jArr2[m9290e]);
        if (j9 >= j8 || m9290e == jArr.length - 1) {
            return new C1717B(c1719d, c1719d);
        }
        int i8 = m9290e + 1;
        return new C1717B(c1719d, new C1719D(jArr[i8], jArr2[i8]));
    }

    @Override // p237b3.InterfaceC6343f
    /* renamed from: k */
    public final int mo10939k() {
        return this.f25633e;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return this.f25631c;
    }
}
