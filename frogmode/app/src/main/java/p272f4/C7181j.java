package p272f4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.C4521v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p210Y3.AbstractC5746c;
import p247c4.C6510s;

/* renamed from: f4.j */
/* loaded from: classes3.dex */
public final class C7181j extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C6510s f28893q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7181j(C6510s c6510s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28893q = c6510s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7181j c7181j = (C7181j) mo4m((InterfaceC2717d) obj2, (AbstractC5746c) obj);
        C0900B c0900b = C0900B.f3255a;
        c7181j.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7181j(this.f28893q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        String str = AbstractC7182k.f28894a;
        C4521v.m7575e().m7577a(str, "Constraints changed for " + this.f28893q);
        return C0900B.f3255a;
    }
}
