package p322k7;

import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p313j7.EnumC8943a;
import p331l7.InterfaceC10091w;

/* renamed from: k7.U */
/* loaded from: classes.dex */
public final class C9497U implements InterfaceC9524k0, InterfaceC9517h, InterfaceC10091w {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC9495S f40064m;

    public C9497U(InterfaceC9495S interfaceC9495S) {
        this.f40064m = interfaceC9495S;
    }

    @Override // p331l7.InterfaceC10091w
    /* renamed from: a */
    public final InterfaceC9517h mo15729a(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        return (((i8 < 0 || i8 >= 2) && i8 != -2) || enumC8943a != EnumC8943a.f37469n) ? AbstractC9502Z.m15761o(this, interfaceC2723j, i8, enumC8943a) : this;
    }

    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        ((C9528m0) this.f40064m).mo5838b(interfaceC9519i, interfaceC2717d);
        return EnumC2975a.f10724m;
    }

    @Override // p322k7.InterfaceC9524k0
    public final Object getValue() {
        return ((C9528m0) this.f40064m).getValue();
    }
}
