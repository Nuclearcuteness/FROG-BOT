package p293h7;

import p093K6.InterfaceC2717d;

/* renamed from: h7.q0 */
/* loaded from: classes.dex */
public final class C7702q0 extends C7691l {

    /* renamed from: u */
    public final C7716x0 f31532u;

    public C7702q0(InterfaceC2717d interfaceC2717d, C7716x0 c7716x0) {
        super(1, interfaceC2717d);
        this.f31532u = c7716x0;
    }

    @Override // p293h7.C7691l
    /* renamed from: C */
    public final String mo13298C() {
        return "AwaitContinuation";
    }

    @Override // p293h7.C7691l
    /* renamed from: s */
    public final Throwable mo13308s(C7716x0 c7716x0) {
        Throwable m13321c;
        Object m13339V = this.f31532u.m13339V();
        return (!(m13339V instanceof C7706s0) || (m13321c = ((C7706s0) m13339V).m13321c()) == null) ? m13339V instanceof C7707t ? ((C7707t) m13339V).f31547a : c7716x0.mo13200B() : m13321c;
    }
}
