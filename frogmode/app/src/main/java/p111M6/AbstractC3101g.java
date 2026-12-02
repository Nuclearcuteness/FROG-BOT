package p111M6;

import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;

/* renamed from: M6.g */
/* loaded from: classes.dex */
public abstract class AbstractC3101g extends AbstractC3095a {
    public AbstractC3101g(InterfaceC2717d interfaceC2717d) {
        super(interfaceC2717d);
        if (interfaceC2717d != null && interfaceC2717d.mo620h() != C2724k.f9706m) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return C2724k.f9706m;
    }
}
