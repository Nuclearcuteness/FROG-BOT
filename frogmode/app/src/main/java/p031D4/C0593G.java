package p031D4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: D4.G */
/* loaded from: classes3.dex */
public final class C0593G extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ boolean f2111q;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        C0593G c0593g = (C0593G) mo4m((InterfaceC2717d) obj2, bool);
        C0900B c0900b = C0900B.f3255a;
        c0593g.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0593G c0593g = new C0593G(2, interfaceC2717d);
        c0593g.f2111q = ((Boolean) obj).booleanValue();
        return c0593g;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (!this.f2111q) {
            C0617f c0617f = C0617f.f2191a;
            C0617f.f2192b.clear();
            C0598L.f2128a.m1453e();
        }
        return C0900B.f3255a;
    }
}
