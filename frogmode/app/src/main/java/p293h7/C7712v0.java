package p293h7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p041E6.C0900B;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5442i;
import p366p7.C10649c;
import p366p7.InterfaceC10650d;

/* renamed from: h7.v0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7712v0 extends AbstractC5442i implements InterfaceC5045f {

    /* renamed from: u */
    public static final C7712v0 f31556u = new C7712v0(3, C7716x0.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C7716x0 c7716x0 = (C7716x0) obj;
        InterfaceC10650d interfaceC10650d = (InterfaceC10650d) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7716x0.f31560m;
        while (true) {
            Object m13339V = c7716x0.m13339V();
            if (!(m13339V instanceof InterfaceC7680f0)) {
                if (!(m13339V instanceof C7707t)) {
                    m13339V = AbstractC7635F.m13214F(m13339V);
                }
                ((C10649c) interfaceC10650d).f45389q = m13339V;
            } else if (c7716x0.m13349k0(m13339V) >= 0) {
                ((C10649c) interfaceC10650d).f45387o = AbstractC7635F.m13240u(c7716x0, false, new C7708t0(c7716x0, interfaceC10650d), 3);
                break;
            }
        }
        return C0900B.f3255a;
    }
}
