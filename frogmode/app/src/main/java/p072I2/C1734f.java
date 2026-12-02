package p072I2;

/* renamed from: I2.f */
/* loaded from: classes3.dex */
public final class C1734f implements InterfaceC1718C {

    /* renamed from: a */
    public final InterfaceC1736h f6197a;

    /* renamed from: b */
    public final long f6198b;

    /* renamed from: c */
    public final long f6199c;

    /* renamed from: d */
    public final long f6200d;

    /* renamed from: e */
    public final long f6201e;

    /* renamed from: f */
    public final long f6202f;

    public C1734f(InterfaceC1736h interfaceC1736h, long j8, long j9, long j10, long j11, long j12) {
        this.f6197a = interfaceC1736h;
        this.f6198b = j8;
        this.f6199c = j9;
        this.f6200d = j10;
        this.f6201e = j11;
        this.f6202f = j12;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: g */
    public final boolean mo3763g() {
        return true;
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        C1719D c1719d = new C1719D(j8, C1735g.m3818a(this.f6197a.mo257g(j8), 0L, this.f6199c, this.f6200d, this.f6201e, this.f6202f));
        return new C1717B(c1719d, c1719d);
    }

    @Override // p072I2.InterfaceC1718C
    /* renamed from: l */
    public final long mo163l() {
        return this.f6198b;
    }
}
