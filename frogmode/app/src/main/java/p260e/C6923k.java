package p260e;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p195W6.C5453t;

/* renamed from: e.k */
/* loaded from: classes.dex */
public final class C6923k extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public final /* synthetic */ C5453t f27748q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6923k(C5453t c5453t, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f27748q = c5453t;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C6923k c6923k = new C6923k(this.f27748q, (InterfaceC2717d) obj3);
        C0900B c0900b = C0900B.f3255a;
        c6923k.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f27748q.f22109m = true;
        return C0900B.f3255a;
    }
}
