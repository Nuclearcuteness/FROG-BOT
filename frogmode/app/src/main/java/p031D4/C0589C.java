package p031D4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: D4.C */
/* loaded from: classes.dex */
public final class C0589C extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ boolean f2108q;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        C0589C c0589c = (C0589C) mo4m((InterfaceC2717d) obj2, bool);
        C0900B c0900b = C0900B.f3255a;
        c0589c.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0589C c0589c = new C0589C(2, interfaceC2717d);
        c0589c.f2108q = ((Boolean) obj).booleanValue();
        return c0589c;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        boolean z8 = this.f2108q;
        C0598L c0598l = C0598L.f2128a;
        C0598L.f2132e = z8;
        if (!z8) {
            C0598L.f2128a.m1453e();
        }
        return C0900B.f3255a;
    }
}
