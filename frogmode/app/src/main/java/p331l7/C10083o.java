package p331l7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5045f;
import p293h7.AbstractC7635F;
import p313j7.EnumC8943a;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;

/* renamed from: l7.o */
/* loaded from: classes.dex */
public final class C10083o extends AbstractC10077i {

    /* renamed from: q */
    public final AbstractC3103i f43229q;

    /* JADX WARN: Multi-variable type inference failed */
    public C10083o(InterfaceC5045f interfaceC5045f, InterfaceC9517h interfaceC9517h, InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        super(interfaceC9517h, interfaceC2723j, i8, enumC8943a);
        this.f43229q = (AbstractC3103i) interfaceC5045f;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.f] */
    @Override // p331l7.AbstractC10075g
    /* renamed from: e */
    public final AbstractC10075g mo15766e(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        return new C10083o(this.f43229q, this.f43211p, interfaceC2723j, i8, enumC8943a);
    }

    @Override // p331l7.AbstractC10077i
    /* renamed from: h */
    public final Object mo16027h(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        Object m13230k = AbstractC7635F.m13230k(new C10082n(this, interfaceC9519i, null), interfaceC2717d);
        return m13230k == EnumC2975a.f10724m ? m13230k : C0900B.f3255a;
    }
}
