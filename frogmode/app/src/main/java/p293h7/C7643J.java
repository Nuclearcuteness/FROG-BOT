package p293h7;

import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;

/* renamed from: h7.J */
/* loaded from: classes.dex */
public class C7643J extends AbstractC7669a implements InterfaceC7641I {
    @Override // p293h7.InterfaceC7641I
    /* renamed from: A */
    public final Object mo13253A(InterfaceC2717d interfaceC2717d) {
        Object m13329C = m13329C(interfaceC2717d);
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13329C;
    }

    @Override // p293h7.InterfaceC7641I
    /* renamed from: e */
    public final Object mo13254e() {
        Object m13339V = m13339V();
        if (m13339V instanceof InterfaceC7680f0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (m13339V instanceof C7707t) {
            throw ((C7707t) m13339V).f31547a;
        }
        return AbstractC7635F.m13214F(m13339V);
    }
}
