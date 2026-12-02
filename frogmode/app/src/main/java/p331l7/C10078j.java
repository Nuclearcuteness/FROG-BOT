package p331l7;

import p041E6.C0900B;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p293h7.AbstractC7719z;
import p313j7.EnumC8943a;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;

/* renamed from: l7.j */
/* loaded from: classes.dex */
public final class C10078j extends AbstractC10077i {
    public C10078j(InterfaceC9517h interfaceC9517h, AbstractC7719z abstractC7719z, int i8, EnumC8943a enumC8943a, int i9) {
        super(interfaceC9517h, (i9 & 2) != 0 ? C2724k.f9706m : abstractC7719z, (i9 & 4) != 0 ? -3 : i8, (i9 & 8) != 0 ? EnumC8943a.f37468m : enumC8943a);
    }

    @Override // p331l7.AbstractC10075g
    /* renamed from: e */
    public final AbstractC10075g mo15766e(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        return new C10078j(this.f43211p, interfaceC2723j, i8, enumC8943a);
    }

    @Override // p331l7.AbstractC10075g
    /* renamed from: f */
    public final InterfaceC9517h mo15768f() {
        return this.f43211p;
    }

    @Override // p331l7.AbstractC10077i
    /* renamed from: h */
    public final Object mo16027h(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        Object mo5838b = this.f43211p.mo5838b(interfaceC9519i, interfaceC2717d);
        return mo5838b == EnumC2975a.f10724m ? mo5838b : C0900B.f3255a;
    }
}
