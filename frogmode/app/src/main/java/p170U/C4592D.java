package p170U;

import p041E6.C0900B;
import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5047h;
import p322k7.C9491N;
import p322k7.C9493P;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;
import p331l7.AbstractC10071c;

/* renamed from: U.D */
/* loaded from: classes3.dex */
public final class C4592D implements InterfaceC9517h {

    /* renamed from: m */
    public final /* synthetic */ int f17822m = 0;

    /* renamed from: n */
    public final /* synthetic */ Object f17823n;

    /* renamed from: o */
    public final /* synthetic */ Object f17824o;

    /* JADX WARN: Multi-variable type inference failed */
    public C4592D(InterfaceC9517h[] interfaceC9517hArr, InterfaceC5047h interfaceC5047h) {
        this.f17823n = interfaceC9517hArr;
        this.f17824o = (AbstractC3103i) interfaceC5047h;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [M6.i, V6.h] */
    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        switch (this.f17822m) {
            case 0:
                Object mo5838b = ((InterfaceC9517h) this.f17823n).mo5838b(new C1862i0(interfaceC9519i, 5, (C4593E) this.f17824o), interfaceC2717d);
                if (mo5838b != EnumC2975a.f10724m) {
                    break;
                }
                break;
            default:
                Object m16025a = AbstractC10071c.m16025a(interfaceC2717d, C9493P.f40062n, new C9491N((InterfaceC2717d) null, (InterfaceC5047h) this.f17824o), interfaceC9519i, (InterfaceC9517h[]) this.f17823n);
                if (m16025a != EnumC2975a.f10724m) {
                    break;
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C4592D(InterfaceC9517h interfaceC9517h, C4593E c4593e) {
        this.f17823n = interfaceC9517h;
        this.f17824o = c4593e;
    }
}
