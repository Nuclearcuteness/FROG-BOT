package p322k7;

import p004A3.C0110B;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p195W6.C5457x;
import p331l7.AbstractC10071c;

/* renamed from: k7.g */
/* loaded from: classes.dex */
public final class C9515g implements InterfaceC9517h {

    /* renamed from: m */
    public final InterfaceC9517h f40115m;

    public C9515g(InterfaceC9517h interfaceC9517h) {
        this.f40115m = interfaceC9517h;
    }

    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        C5457x c5457x = new C5457x();
        c5457x.f22113m = AbstractC10071c.f43196b;
        Object mo5838b = this.f40115m.mo5838b(new C0110B(this, c5457x, interfaceC9519i, 1), interfaceC2717d);
        return mo5838b == EnumC2975a.f10724m ? mo5838b : C0900B.f3255a;
    }
}
