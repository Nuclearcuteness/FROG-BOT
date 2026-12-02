package p331l7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p313j7.C8959q;
import p313j7.InterfaceC8960r;
import p322k7.InterfaceC9519i;

/* renamed from: l7.D */
/* loaded from: classes.dex */
public final class C10065D implements InterfaceC9519i {

    /* renamed from: m */
    public final InterfaceC8960r f43184m;

    public C10065D(InterfaceC8960r interfaceC8960r) {
        this.f43184m = interfaceC8960r;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        Object mo14928a = ((C8959q) this.f43184m).f37523p.mo14928a(interfaceC2717d, obj);
        return mo14928a == EnumC2975a.f10724m ? mo14928a : C0900B.f3255a;
    }
}
