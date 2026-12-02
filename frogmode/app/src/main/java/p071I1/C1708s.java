package p071I1;

import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6216i;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import java.util.HashMap;

/* renamed from: I1.s */
/* loaded from: classes3.dex */
public final class C1708s implements InterfaceC6228u {

    /* renamed from: m */
    public final /* synthetic */ int f6029m;

    /* renamed from: n */
    public final Object f6030n;

    public /* synthetic */ C1708s(int i8, Object obj) {
        this.f6029m = i8;
        this.f6030n = obj;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        switch (this.f6029m) {
            case 0:
                if (enumC6222o == EnumC6222o.ON_STOP) {
                    ((AbstractComponentCallbacksC1710u) this.f6030n).getClass();
                    return;
                }
                return;
            default:
                new HashMap();
                InterfaceC6216i[] interfaceC6216iArr = (InterfaceC6216i[]) this.f6030n;
                if (interfaceC6216iArr.length > 0) {
                    InterfaceC6216i interfaceC6216i = interfaceC6216iArr[0];
                    throw null;
                }
                if (interfaceC6216iArr.length <= 0) {
                    return;
                }
                InterfaceC6216i interfaceC6216i2 = interfaceC6216iArr[0];
                throw null;
        }
    }
}
