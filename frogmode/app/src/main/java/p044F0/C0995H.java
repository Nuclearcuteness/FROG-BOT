package p044F0;

import p062H0.AbstractC1365V;
import p062H0.AbstractC1383g0;
import p085J7.AbstractC1957d;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6454i;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p350o0.C10334d;

/* renamed from: F0.H */
/* loaded from: classes.dex */
public final class C0995H implements InterfaceC1041r {

    /* renamed from: m */
    public final AbstractC1365V f3629m;

    public C0995H(AbstractC1365V abstractC1365V) {
        this.f3629m = abstractC1365V;
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: A */
    public final C10334d mo2082A(InterfaceC1041r interfaceC1041r, boolean z8) {
        return this.f3629m.f4776x.mo2082A(interfaceC1041r, z8);
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: B */
    public final long mo2083B(InterfaceC1041r interfaceC1041r, long j8) {
        return m2088c(interfaceC1041r, j8);
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: K */
    public final long mo2084K() {
        AbstractC1365V abstractC1365V = this.f3629m;
        return AbstractC3487a.m6332g(abstractC1365V.f3638m, abstractC1365V.f3639n);
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: L */
    public final long mo2085L(long j8) {
        return this.f3629m.f4776x.mo2085L(C10333c.m16537j(j8, m2087b()));
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: a */
    public final long mo2086a(long j8) {
        return this.f3629m.f4776x.mo2086a(C10333c.m16537j(0L, m2087b()));
    }

    /* renamed from: b */
    public final long m2087b() {
        AbstractC1365V abstractC1365V = this.f3629m;
        AbstractC1365V m4086u = AbstractC1957d.m4086u(abstractC1365V);
        return C10333c.m16536i(m2088c(m4086u.f4773A, 0L), abstractC1365V.f4776x.m3037S0(m4086u.f4776x, 0L));
    }

    /* renamed from: c */
    public final long m2088c(InterfaceC1041r interfaceC1041r, long j8) {
        boolean z8 = interfaceC1041r instanceof C0995H;
        AbstractC1365V abstractC1365V = this.f3629m;
        if (!z8) {
            AbstractC1365V m4086u = AbstractC1957d.m4086u(abstractC1365V);
            long m2088c = m2088c(m4086u.f4773A, j8);
            AbstractC1383g0 abstractC1383g0 = m4086u.f4776x;
            abstractC1383g0.getClass();
            return C10333c.m16537j(m2088c, abstractC1383g0.m3037S0(interfaceC1041r, 0L));
        }
        AbstractC1365V abstractC1365V2 = ((C0995H) interfaceC1041r).f3629m;
        abstractC1365V2.f4776x.m3038T0();
        AbstractC1365V mo2824I0 = abstractC1365V.f4776x.m3027G0(abstractC1365V2.f4776x).mo2824I0();
        if (mo2824I0 != null) {
            long m11109c = C6454i.m11109c(C6454i.m11110d(abstractC1365V2.m2953B0(mo2824I0, false), AbstractC3489c.m6476o0(j8)), abstractC1365V.m2953B0(mo2824I0, false));
            return AbstractC10102f.m16042I((int) (m11109c >> 32), (int) (m11109c & 4294967295L));
        }
        AbstractC1365V m4086u2 = AbstractC1957d.m4086u(abstractC1365V2);
        long m11110d = C6454i.m11110d(C6454i.m11110d(abstractC1365V2.m2953B0(m4086u2, false), m4086u2.f4777y), AbstractC3489c.m6476o0(j8));
        AbstractC1365V m4086u3 = AbstractC1957d.m4086u(abstractC1365V);
        long m11109c2 = C6454i.m11109c(m11110d, C6454i.m11110d(abstractC1365V.m2953B0(m4086u3, false), m4086u3.f4777y));
        long m16042I = AbstractC10102f.m16042I((int) (m11109c2 >> 32), (int) (m11109c2 & 4294967295L));
        AbstractC1383g0 abstractC1383g02 = m4086u3.f4776x.f4876z;
        AbstractC5444k.m9025e(abstractC1383g02);
        AbstractC1383g0 abstractC1383g03 = m4086u2.f4776x.f4876z;
        AbstractC5444k.m9025e(abstractC1383g03);
        return abstractC1383g02.m3037S0(abstractC1383g03, m16042I);
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: f */
    public final long mo2089f(long j8) {
        return C10333c.m16537j(this.f3629m.f4776x.mo2089f(j8), m2087b());
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: g */
    public final long mo2090g(long j8) {
        return this.f3629m.f4776x.mo2090g(C10333c.m16537j(j8, m2087b()));
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: i */
    public final InterfaceC1041r mo2091i() {
        AbstractC1365V mo2824I0;
        if (!mo2095u()) {
            AbstractC5779a.m9577U("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        AbstractC1383g0 abstractC1383g0 = ((AbstractC1383g0) this.f3629m.f4776x.f4874x.f4651J.f4809d).f4876z;
        if (abstractC1383g0 == null || (mo2824I0 = abstractC1383g0.mo2824I0()) == null) {
            return null;
        }
        return mo2824I0.f4773A;
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: j */
    public final void mo2092j(InterfaceC1041r interfaceC1041r, float[] fArr) {
        this.f3629m.f4776x.mo2092j(interfaceC1041r, fArr);
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: m */
    public final InterfaceC1041r mo2093m() {
        AbstractC1365V mo2824I0;
        if (!mo2095u()) {
            AbstractC5779a.m9577U("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        AbstractC1383g0 abstractC1383g0 = this.f3629m.f4776x.f4876z;
        if (abstractC1383g0 == null || (mo2824I0 = abstractC1383g0.mo2824I0()) == null) {
            return null;
        }
        return mo2824I0.f4773A;
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: s */
    public final long mo2094s(long j8) {
        return C10333c.m16537j(this.f3629m.f4776x.mo2094s(j8), m2087b());
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: u */
    public final boolean mo2095u() {
        return this.f3629m.f4776x.mo2825K0().f31637y;
    }

    @Override // p044F0.InterfaceC1041r
    /* renamed from: x */
    public final void mo2096x(float[] fArr) {
        this.f3629m.f4776x.mo2096x(fArr);
    }
}
