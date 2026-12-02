package p407v;

/* renamed from: v.H0 */
/* loaded from: classes.dex */
public final class C11338H0 implements InterfaceC11332E0 {

    /* renamed from: m */
    public final InterfaceC11334F0 f48097m;

    /* renamed from: n */
    public final int f48098n;

    /* renamed from: o */
    public final long f48099o;

    /* renamed from: p */
    public final long f48100p;

    public C11338H0(InterfaceC11334F0 interfaceC11334F0, int i8, long j8) {
        this.f48097m = interfaceC11334F0;
        this.f48098n = i8;
        this.f48099o = (interfaceC11334F0.mo3193A() + interfaceC11334F0.mo3194o()) * 1000000;
        this.f48100p = j8 * 1000000;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: B */
    public final AbstractC11393r mo711B(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return mo716H(Long.MAX_VALUE, abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: H */
    public final AbstractC11393r mo716H(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return this.f48097m.mo716H(m18546a(j8), abstractC11393r, abstractC11393r2, m18547c(j8, abstractC11393r, abstractC11393r3, abstractC11393r2));
    }

    /* renamed from: a */
    public final long m18546a(long j8) {
        long j9 = j8 + this.f48100p;
        if (j9 <= 0) {
            return 0L;
        }
        long j10 = this.f48099o;
        long j11 = j9 / j10;
        if (this.f48098n != 1 && j11 % 2 != 0) {
            return ((j11 + 1) * j10) - j9;
        }
        Long.signum(j11);
        return j9 - (j11 * j10);
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: b */
    public final boolean mo726b() {
        return true;
    }

    /* renamed from: c */
    public final AbstractC11393r m18547c(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        long j9 = this.f48100p;
        long j10 = j8 + j9;
        long j11 = this.f48099o;
        return j10 > j11 ? this.f48097m.mo716H(j11 - j9, abstractC11393r, abstractC11393r3, abstractC11393r2) : abstractC11393r2;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: n */
    public final AbstractC11393r mo736n(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return this.f48097m.mo736n(m18546a(j8), abstractC11393r, abstractC11393r2, m18547c(j8, abstractC11393r, abstractC11393r3, abstractC11393r2));
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: y */
    public final long mo746y(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return Long.MAX_VALUE;
    }
}
